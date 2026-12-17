package com.izofar.takesapillage.world;

import com.izofar.takesapillage.TakesAPillage;
import com.izofar.takesapillage.util.ModLists;
import net.minecraft.core.registries.Registries;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.BiomeTags;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.monster.illager.AbstractIllager;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.raid.Raid;
import net.minecraft.world.level.CustomSpawner;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.phys.Vec3;

import org.jetbrains.annotations.Nullable;

/**
 * A night-time raid on a village, modelled on the vanilla zombie siege: on one night in ten, a band of illagers spawns
 * just outside a village a player is in.
 */
public class PillageSiege implements CustomSpawner {
    private boolean hasSetupSiege;
    private State siegeState = State.SIEGE_DONE;
    private int pillagersToSpawn;
    private int nextSpawnTime;
    private int spawnX;
    private int spawnY;
    private int spawnZ;

    @Override
    public void tick(ServerLevel serverlevel, boolean spawnEnemies) {
        if (!serverlevel.isBrightOutside() && spawnEnemies) {
            if (serverlevel.getDayTime() % 24000L == 18000L) {
                this.siegeState = serverlevel.random.nextInt(10) == 0 ? State.SIEGE_TONIGHT : State.SIEGE_DONE;
            }
            if (this.siegeState == State.SIEGE_DONE) {
                return;
            } else {
                if (!this.hasSetupSiege) {
                    if (!this.tryToSetupSiege(serverlevel)) {
                        return;
                    }
                    this.hasSetupSiege = true;
                }
                if (this.nextSpawnTime > 0) {
                    --this.nextSpawnTime;
                    return;
                } else {
                    this.nextSpawnTime = 2;
                    if (this.pillagersToSpawn > 0) {
                        this.trySpawn(serverlevel);
                        --this.pillagersToSpawn;
                    } else {
                        this.siegeState = State.SIEGE_DONE;
                    }
                    return;
                }
            }
        } else {
            this.siegeState = State.SIEGE_DONE;
            this.hasSetupSiege = false;
            return;
        }
    }

    private boolean tryToSetupSiege(ServerLevel serverLevel) {
        for (Player player : serverLevel.players()) {
            if (!player.isSpectator()) {
                BlockPos blockpos = player.blockPosition();
                if (serverLevel.isVillage(blockpos) && !serverLevel.getBiome(blockpos).is(BiomeTags.WITHOUT_ZOMBIE_SIEGES)) {
                    for (int i = 0; i < 10; ++i) {
                        float f = serverLevel.random.nextFloat() * ((float)Math.PI * 2F);
                        this.spawnX = blockpos.getX() + Mth.floor(Mth.cos(f) * 32.0F);
                        this.spawnY = blockpos.getY();
                        this.spawnZ = blockpos.getZ() + Mth.floor(Mth.sin(f) * 32.0F);
                        Vec3 siegeLocation = this.findRandomSpawnPos(serverLevel, new BlockPos(this.spawnX, this.spawnY, this.spawnZ));
                        if (siegeLocation != null) {
                            this.nextSpawnTime = 0;
                            this.pillagersToSpawn = serverLevel.random.nextInt(6) + 4;
                            break;
                        }
                    }
                    if (timeOfDay(serverLevel.getDayTime()) > Mth.frac(11.0D / 24.0D)) {
                        serverLevel.playSound(null, blockpos.getX(), blockpos.getY(), blockpos.getZ(), SoundEvents.RAID_HORN.value(), SoundSource.NEUTRAL, 64.0F, 1.0F);
                        serverLevel.playSound(null, blockpos.getX(), blockpos.getY(), blockpos.getZ(), SoundEvents.BELL_BLOCK, SoundSource.BLOCKS, 2.0F, 1.0F);
                        serverLevel.gameEvent(null, GameEvent.BLOCK_CHANGE, blockpos);
                    }
                    return true;
                }
            }
        }
        return false;
    }

    private void trySpawn(ServerLevel serverLevel) {
        Vec3 vec3 = findRandomSpawnPos(serverLevel, new BlockPos(this.spawnX, this.spawnY, this.spawnZ));
        if (vec3 != null) {
            AbstractIllager pillager = ModLists.PILLAGE_SIEGE_MOBS.getRandomOrThrow(serverLevel.random).get().create(serverLevel, EntitySpawnReason.EVENT);
            if (pillager == null) {
                TakesAPillage.LOGGER.warn("Failed to create pillager for pillage siege at {}", vec3);
                return;
            }
            // positioned first, so the difficulty used to equip it is the one at the village rather than at 0, 0, 0
            pillager.snapTo(vec3.x, vec3.y, vec3.z, serverLevel.random.nextFloat() * 360.0F, 0.0F);
            pillager.setPersistenceRequired();
            pillager.finalizeSpawn(serverLevel, serverLevel.getCurrentDifficultyAt(pillager.blockPosition()), EntitySpawnReason.EVENT, null);
            if (serverLevel.random.nextInt(6) < 1) {
                pillager.setItemSlot(EquipmentSlot.HEAD, Raid.getOminousBannerInstance(serverLevel.registryAccess().lookupOrThrow(Registries.BANNER_PATTERN)));
                pillager.setDropChance(EquipmentSlot.HEAD, 2.0F);
            }
            serverLevel.addFreshEntityWithPassengers(pillager);
        }
    }

    @Nullable
    private Vec3 findRandomSpawnPos(ServerLevel serverLevel, BlockPos blockPos) {
        for (int i = 0; i < 10; i++) {
            int j = blockPos.getX() + serverLevel.random.nextInt(16) - 8;
            int k = blockPos.getZ() + serverLevel.random.nextInt(16) - 8;
            int l = serverLevel.getHeight(Heightmap.Types.WORLD_SURFACE, j, k);
            BlockPos blockpos = new BlockPos(j, l, k);
            if (serverLevel.isVillage(blockpos) && Monster.checkMonsterSpawnRules(EntityType.PILLAGER, serverLevel, EntitySpawnReason.EVENT, blockpos, serverLevel.random))
                return Vec3.atBottomCenterOf(blockpos);
        }
        return null;
    }

    /** The overworld sun position, 0 at noon and 0.5 at midnight, as Minecraft computed it before 1.21.11. */
    private static float timeOfDay(long dayTime) {
        double d = Mth.frac(dayTime / 24000.0D - 0.25D);
        double e = 0.5D - Math.cos(d * Math.PI) / 2.0D;
        return (float) (d * 2.0D + e) / 3.0F;
    }

    enum State {
        SIEGE_TONIGHT, SIEGE_DONE
    }
}
