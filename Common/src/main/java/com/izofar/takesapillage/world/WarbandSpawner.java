package com.izofar.takesapillage.world;

import com.izofar.takesapillage.entity.WarHorses;
import com.izofar.takesapillage.init.ModEntityTypes;
import com.izofar.takesapillage.util.ModLists;
import com.izofar.takesapillage.util.random.ModWeightedEntry;
import java.util.function.Supplier;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.BiomeTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.monster.PatrollingMonster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.GameRules;
import net.minecraft.world.level.NaturalSpawner;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.Heightmap;

/**
 * Warbands: patrols made of the mod's illagers, led by a captain on horseback. Spawns on the same schedule and terms
 * as vanilla pillager patrols (doPatrolSpawning, daytime from day five, away from villages, not in mushroom fields),
 * but on its own timer. Every legioner rides an armoured horse.
 */
public class WarbandSpawner {

    private int nextTick;

    @SuppressWarnings("deprecation")
    public int tick(ServerLevel level, boolean spawnEnemies, boolean spawnFriendlies) {
        if (!spawnEnemies || !level.getGameRules().getBoolean(GameRules.RULE_DO_PATROL_SPAWNING)) {
            return 0;
        }
        RandomSource random = level.random;
        if (--this.nextTick > 0) {
            return 0;
        }
        this.nextTick += 12000 + random.nextInt(1200);
        if (level.getDayTime() / 24000L < 5L || !level.isDay() || random.nextInt(5) != 0 || level.players().isEmpty()) {
            return 0;
        }
        Player player = level.players().get(random.nextInt(level.players().size()));
        if (player.isSpectator() || level.isCloseToVillage(player.blockPosition(), 2)) {
            return 0;
        }
        int dx = (24 + random.nextInt(24)) * (random.nextBoolean() ? -1 : 1);
        int dz = (24 + random.nextInt(24)) * (random.nextBoolean() ? -1 : 1);
        BlockPos.MutableBlockPos pos = player.blockPosition().mutable().move(dx, 0, dz);
        if (!level.hasChunksAt(pos.getX() - 10, pos.getZ() - 10, pos.getX() + 10, pos.getZ() + 10) || level.getBiome(pos).is(BiomeTags.WITHOUT_PATROL_SPAWNS)) {
            return 0;
        }
        int size = (int) Math.ceil(level.getCurrentDifficultyAt(pos).getEffectiveDifficulty()) + 2;
        int spawned = 0;
        for (int i = 0; i < size; i++) {
            pos.setY(level.getHeightmapPos(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, pos).getY());
            boolean leader = i == 0;
            EntityType<? extends PatrollingMonster> type = leader ? ModEntityTypes.LEGIONER.value() : pick(random);
            if (spawnMember(level, pos, random, type, leader)) {
                spawned++;
            } else if (leader) {
                break;
            }
            pos.setX(pos.getX() + random.nextInt(5) - random.nextInt(5));
            pos.setZ(pos.getZ() + random.nextInt(5) - random.nextInt(5));
        }
        return spawned;
    }

    private static EntityType<? extends PatrollingMonster> pick(RandomSource random) {
        return ModLists.WARBAND_MOBS.getRandom(random).map(ModWeightedEntry::getData).map(Supplier::get).orElseGet(ModEntityTypes.SKIRMISHER::value);
    }

    private static boolean spawnMember(ServerLevel level, BlockPos pos, RandomSource random, EntityType<? extends PatrollingMonster> type, boolean leader) {
        BlockState state = level.getBlockState(pos);
        if (!NaturalSpawner.isValidEmptySpawnBlock(level, pos, state, state.getFluidState(), type) || !PatrollingMonster.checkPatrollingMonsterSpawnRules(type, level, MobSpawnType.PATROL, pos, random)) {
            return false;
        }
        PatrollingMonster member = type.create(level);
        if (member == null) {
            return false;
        }
        if (leader) {
            member.setPatrolLeader(true);
            member.findPatrolTarget();
        }
        member.setPos(pos.getX() + 0.5D, pos.getY(), pos.getZ() + 0.5D);
        member.finalizeSpawn(level, level.getCurrentDifficultyAt(pos), MobSpawnType.PATROL, null, null);
        if (type == ModEntityTypes.LEGIONER.value()) {
            var horse = WarHorses.mount(level, member, MobSpawnType.PATROL, null, true);
            if (horse != null) {
                level.addFreshEntityWithPassengers(horse);
                return true;
            }
        }
        level.addFreshEntityWithPassengers(member);
        return true;
    }
}
