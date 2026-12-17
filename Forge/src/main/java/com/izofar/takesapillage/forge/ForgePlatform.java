package com.izofar.takesapillage.forge;

import com.izofar.takesapillage.TakesAPillage;
import com.izofar.takesapillage.platform.Platform;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Supplier;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.projectile.arrow.AbstractArrow;
import net.minecraft.world.entity.raid.Raid;
import net.minecraft.world.entity.raid.Raider;
import net.minecraft.world.item.BowItem;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.eventbus.api.bus.BusGroup;
import net.minecraftforge.fml.loading.FMLPaths;
import net.minecraftforge.registries.DeferredRegister;

public final class ForgePlatform implements Platform {
    private static final Map<ResourceKey<? extends Registry<?>>, DeferredRegister<?>> REGISTERS = new LinkedHashMap<>();

    /** Attaches every deferred register created during bootstrap to the mod event bus. */
    static void registerAll(BusGroup modBusGroup) {
        REGISTERS.values().forEach(register -> register.register(modBusGroup));
    }

    @Override
    @SuppressWarnings("unchecked")
    public <T> Holder<T> register(ResourceKey<? extends Registry<T>> registryKey, String path, Supplier<? extends T> factory) {
        DeferredRegister<T> register = (DeferredRegister<T>) REGISTERS.computeIfAbsent(registryKey, key -> DeferredRegister.create((ResourceKey<Registry<T>>) registryKey, TakesAPillage.MODID));
        return new RegistryObjectHolder<>(register.register(path, factory));
    }


    /**
     * Forge patches {@link Raid.RaiderType} into an extensible enum at runtime, but its userdev jar (the one compiled
     * against) lacks the patch, so the {@code create} method is looked up reflectively.
     */
    @Override
    public void registerRaiderType(String name, EntityType<? extends Raider> entityType, int[] spawnsPerWave) {
        try {
            Raid.RaiderType.class.getMethod("create", String.class, EntityType.class, int[].class).invoke(null, name, entityType, spawnsPerWave);
        } catch (ReflectiveOperationException e) {
            throw new IllegalStateException("Could not add raider type " + name, e);
        }
    }


    @Override
    public AbstractArrow customArrow(ItemStack weapon, ItemStack projectile, AbstractArrow arrow) {
        return weapon.getItem() instanceof BowItem bowItem ? bowItem.customArrow(arrow) : arrow;
    }

    @Override
    public Path getConfigDirectory() {
        return FMLPaths.CONFIGDIR.get();
    }
}
