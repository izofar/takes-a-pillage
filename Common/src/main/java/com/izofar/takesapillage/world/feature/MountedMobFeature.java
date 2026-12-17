package com.izofar.takesapillage.world.feature;

import com.izofar.takesapillage.entity.WarHorses;
import java.util.function.Supplier;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.animal.equine.Horse;
import net.minecraft.world.entity.animal.equine.Variant;
import net.minecraft.world.level.ServerLevelAccessor;
import org.jetbrains.annotations.Nullable;

/** Places one persistent mob on a persistent, armoured war horse with maxed stats. */
public class MountedMobFeature<T extends Mob> extends MobFeature<T> {

    @Nullable
    private final Variant variant;

    public MountedMobFeature(Supplier<EntityType<? extends T>> entityType, @Nullable Variant variant) {
        super(entityType);
        this.variant = variant;
    }

    @Override
    protected Entity prepare(ServerLevelAccessor level, Mob entity) {
        Horse horse = WarHorses.mount(level, entity, EntitySpawnReason.STRUCTURE, this.variant, false);
        return horse != null ? horse : entity;
    }
}
