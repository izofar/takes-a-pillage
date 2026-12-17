package com.izofar.takesapillage.world.feature;

import java.util.function.Supplier;
import net.minecraft.core.BlockPos;
import net.minecraft.util.random.WeightedList;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.SpawnGroupData;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;

/** Places one persistent mob, picked from a weighted list, where a structure's feature pool element sits. */
public class MobFeature<T extends Mob> extends Feature<NoneFeatureConfiguration> {

    private final WeightedList<Supplier<EntityType<? extends T>>> entityTypes;
    private final Supplier<SpawnGroupData> spawnData;

    /** @param spawnData the group data the mob is finalized with, for example to keep zombies adult and unmounted */
    public MobFeature(WeightedList<Supplier<EntityType<? extends T>>> entityTypes, Supplier<SpawnGroupData> spawnData) {
        super(NoneFeatureConfiguration.CODEC);
        this.entityTypes = entityTypes;
        this.spawnData = spawnData;
    }

    public MobFeature(WeightedList<Supplier<EntityType<? extends T>>> entityTypes) {
        this(entityTypes, () -> null);
    }

    public MobFeature(Supplier<EntityType<? extends T>> entityType) {
        this(WeightedList.of(entityType));
    }

    @Override
    public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> context) {
        BlockPos position = context.origin().below();
        Mob entity = this.entityTypes.getRandomOrThrow(context.random()).get().create(context.level().getLevel(), EntitySpawnReason.STRUCTURE);
        if (entity == null) {
            return false;
        }

        entity.snapTo(position.getX() + 0.5D, position.getY(), position.getZ() + 0.5D, 0.0F, 0.0F);
        entity.finalizeSpawn(context.level(), context.level().getCurrentDifficultyAt(position), EntitySpawnReason.STRUCTURE, this.spawnData.get());
        entity.setPersistenceRequired();
        context.level().addFreshEntityWithPassengers(this.prepare(context.level(), entity));
        return true;
    }

    /** Last changes before the mob is added; returns the entity to add, which may be a mount carrying the mob. */
    protected Entity prepare(ServerLevelAccessor level, Mob entity) {
        return entity;
    }
}
