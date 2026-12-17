package com.izofar.takesapillage.fabric;

import com.izofar.takesapillage.TakesAPillage;
import com.izofar.takesapillage.fabric.mixin.RaiderTypeAccessor;
import com.izofar.takesapillage.platform.Platform;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.function.Supplier;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.projectile.arrow.AbstractArrow;
import net.minecraft.world.entity.raid.Raid;
import net.minecraft.world.entity.raid.Raider;
import net.minecraft.world.item.ItemStack;

public final class FabricPlatform implements Platform {

    @Override
    @SuppressWarnings("unchecked")
    public <T> Holder<T> register(ResourceKey<? extends Registry<T>> registryKey, String path, Supplier<? extends T> factory) {
        Registry<T> registry = (Registry<T>) BuiltInRegistries.REGISTRY.getValue(registryKey.identifier());
        if (registry == null) {
            throw new IllegalArgumentException("Unknown registry " + registryKey.identifier());
        }
        return Registry.registerForHolder(registry, TakesAPillage.id(path), factory.get());
    }


    /**
     * Vanilla has no way to add raiders, so the enum is extended by hand: a new constant is appended to both the
     * enum's own values array and the copy {@link Raid} iterates over each wave.
     */
    @Override
    public void registerRaiderType(String name, EntityType<? extends Raider> entityType, int[] spawnsPerWave) {
        Raid.RaiderType[] values = RaiderTypeAccessor.takesapillage$getValues();
        Raid.RaiderType raiderType = RaiderTypeAccessor.takesapillage$create(name, values.length, entityType, spawnsPerWave);
        Raid.RaiderType[] extended = Arrays.copyOf(values, values.length + 1);
        extended[values.length] = raiderType;
        RaiderTypeAccessor.takesapillage$setValues(extended);
        RaiderTypeAccessor.takesapillage$setRaidValues(extended.clone());
    }


    @Override
    public AbstractArrow customArrow(ItemStack weapon, ItemStack projectile, AbstractArrow arrow) {
        return arrow;
    }

    @Override
    public Path getConfigDirectory() {
        return FabricLoader.getInstance().getConfigDir();
    }
}
