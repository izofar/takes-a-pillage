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
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.entity.raid.Raid;
import net.minecraft.world.entity.raid.Raider;
import net.minecraft.world.item.BowItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.RecordItem;
import net.minecraftforge.common.ForgeSpawnEggItem;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.loading.FMLPaths;
import net.minecraftforge.registries.DeferredRegister;

public final class ForgePlatform implements Platform {
    private static final Map<ResourceKey<? extends Registry<?>>, DeferredRegister<?>> REGISTERS = new LinkedHashMap<>();

    /** Attaches every deferred register created during bootstrap to the mod event bus. */
    static void registerAll(IEventBus modEventBus) {
        REGISTERS.values().forEach(register -> register.register(modEventBus));
    }

    @Override
    @SuppressWarnings("unchecked")
    public <T> Holder<T> register(ResourceKey<? extends Registry<T>> registryKey, String path, Supplier<? extends T> factory) {
        DeferredRegister<T> register = (DeferredRegister<T>) REGISTERS.computeIfAbsent(registryKey, key -> DeferredRegister.create((ResourceKey<Registry<T>>) registryKey, TakesAPillage.MODID));
        return new RegistryObjectHolder<>(register.register(path, factory));
    }

    @Override
    @SuppressWarnings("unchecked")
    public Item createSpawnEgg(Holder<? extends EntityType<? extends Mob>> entityType, int backgroundColor, int highlightColor, Item.Properties properties) {
        return new ForgeSpawnEggItem(() -> (EntityType<? extends Mob>) entityType.value(), backgroundColor, highlightColor, properties);
    }

    @Override
    public Item createRecordItem(int comparatorValue, Holder<SoundEvent> sound, Item.Properties properties, int lengthInSeconds) {
        return new RecordItem(comparatorValue, sound::value, properties, lengthInSeconds);
    }

    @Override
    public void registerRaiderType(String name, EntityType<? extends Raider> entityType, int[] spawnsPerWave) {
        Raid.RaiderType.create(name, entityType, spawnsPerWave);
    }

    @Override
    public boolean canDisableShield(ItemStack weapon, ItemStack shield, LivingEntity defender, LivingEntity attacker) {
        return weapon.canDisableShield(shield, defender, attacker);
    }

    @Override
    public AbstractArrow customArrow(ItemStack weapon, AbstractArrow arrow) {
        return weapon.getItem() instanceof BowItem bowItem ? bowItem.customArrow(arrow) : arrow;
    }

    @Override
    public Path getConfigDirectory() {
        return FMLPaths.CONFIGDIR.get();
    }
}
