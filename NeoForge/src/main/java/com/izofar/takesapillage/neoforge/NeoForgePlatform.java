package com.izofar.takesapillage.neoforge;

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
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.entity.raid.Raider;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ProjectileWeaponItem;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.loading.FMLPaths;
import net.neoforged.neoforge.common.DeferredSpawnEggItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class NeoForgePlatform implements Platform {
    private static final Map<ResourceKey<? extends Registry<?>>, DeferredRegister<?>> REGISTERS = new LinkedHashMap<>();

    /** Attaches every deferred register created during bootstrap to the mod event bus. */
    static void registerAll(IEventBus modEventBus) {
        REGISTERS.values().forEach(register -> register.register(modEventBus));
    }

    @Override
    @SuppressWarnings("unchecked")
    public <T> Holder<T> register(ResourceKey<? extends Registry<T>> registryKey, String path, Supplier<? extends T> factory) {
        DeferredRegister<T> register = (DeferredRegister<T>) REGISTERS.computeIfAbsent(registryKey, key -> DeferredRegister.create(registryKey, TakesAPillage.MODID));
        return register.register(path, factory);
    }

    @Override
    @SuppressWarnings("unchecked")
    public Item createSpawnEgg(Holder<? extends EntityType<? extends Mob>> entityType, int backgroundColor, int highlightColor, Item.Properties properties) {
        return new DeferredSpawnEggItem(() -> (EntityType<? extends Mob>) entityType.value(), backgroundColor, highlightColor, properties);
    }

    /** The raiders are added through META-INF/enumextensions.json, which points at {@link NeoForgeRaiderTypes}. */
    @Override
    public void registerRaiderType(String name, EntityType<? extends Raider> entityType, int[] spawnsPerWave) {}

    @Override
    public boolean canDisableShield(ItemStack weapon, ItemStack shield, LivingEntity defender, LivingEntity attacker) {
        return weapon.canDisableShield(shield, defender, attacker);
    }

    @Override
    public AbstractArrow customArrow(ItemStack weapon, ItemStack projectile, AbstractArrow arrow) {
        return weapon.getItem() instanceof ProjectileWeaponItem weaponItem ? weaponItem.customArrow(arrow, projectile, weapon) : arrow;
    }

    @Override
    public Path getConfigDirectory() {
        return FMLPaths.CONFIGDIR.get();
    }
}
