package com.izofar.takesapillage.entity;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.animal.horse.AbstractHorse;
import net.minecraft.world.entity.animal.horse.Horse;
import net.minecraft.world.entity.animal.horse.Markings;
import net.minecraft.world.entity.animal.horse.Variant;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ServerLevelAccessor;
import org.jetbrains.annotations.Nullable;

/**
 * Armoured horses with the best possible stats, ridden by illagers. A mob riding a horse steers it (the vanilla jockey
 * rules), so the rider's AI paths and charges on horseback.
 */
public final class WarHorses {

    /**
     * Marks a mount that leaves with its rider: it despawns like the patrol it carries until a player rides it, and
     * stays for good after that.
     */
    public static final String PATROL_MOUNT_TAG = "takesapillage.patrol_mount";

    private static final int SADDLE_SLOT = 400;
    private static final int ARMOR_SLOT = 401;
    private static final double MAX_HEALTH = 30.0D;
    private static final double MAX_SPEED = 0.3375D;
    private static final double MAX_JUMP_STRENGTH = 1.0D;

    private WarHorses() {}

    /**
     * Puts {@code rider} on a new saddled, iron-armoured horse with maxed stats, positioned where the rider stands. The
     * rider must already be finalized; add the horse (not the rider) to the level with
     * {@link ServerLevelAccessor#addFreshEntityWithPassengers(Entity)}.
     *
     * @param variant the coat, or {@code null} for a random one
     * @param patrolMount whether the horse despawns with a patrol (see {@link #PATROL_MOUNT_TAG})
     */
    @Nullable
    public static Horse mount(ServerLevelAccessor level, Mob rider, MobSpawnType spawnType, @Nullable Variant variant, boolean patrolMount) {
        Horse horse = EntityType.HORSE.create(level.getLevel());
        if (horse == null) {
            return null;
        }
        horse.moveTo(rider.getX(), rider.getY(), rider.getZ(), rider.getYRot(), 0.0F);
        horse.finalizeSpawn(level, level.getCurrentDifficultyAt(rider.blockPosition()), spawnType, null, null);
        if (variant != null) {
            horse.setVariantAndMarkings(variant, Markings.NONE);
        }
        setBase(horse, Attributes.MAX_HEALTH, MAX_HEALTH);
        setBase(horse, Attributes.MOVEMENT_SPEED, MAX_SPEED);
        setBase(horse, Attributes.JUMP_STRENGTH, MAX_JUMP_STRENGTH);
        horse.setHealth(horse.getMaxHealth());
        horse.setTamed(true);
        horse.getSlot(SADDLE_SLOT).set(new ItemStack(Items.SADDLE));
        horse.getSlot(ARMOR_SLOT).set(new ItemStack(Items.IRON_HORSE_ARMOR));
        if (patrolMount) {
            horse.addTag(PATROL_MOUNT_TAG);
        } else {
            horse.setPersistenceRequired();
        }
        rider.startRiding(horse, true);
        return horse;
    }

    /**
     * Whether a patrol mount may despawn at this distance from the nearest player: while carrying a mob it follows its
     * rider's rule, and once riderless it goes as soon as no player is near.
     */
    public static boolean patrolMountRemovesWhenFarAway(AbstractHorse horse, double distanceToNearestPlayer) {
        return !(horse.getFirstPassenger() instanceof Mob rider) || rider.removeWhenFarAway(distanceToNearestPlayer);
    }

    private static void setBase(Horse horse, Attribute attribute, double value) {
        AttributeInstance instance = horse.getAttribute(attribute);
        if (instance != null) {
            instance.setBaseValue(value);
        }
    }
}
