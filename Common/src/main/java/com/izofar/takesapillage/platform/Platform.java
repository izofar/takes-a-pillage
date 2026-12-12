package com.izofar.takesapillage.platform;

import java.nio.file.Path;
import java.util.function.Supplier;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.entity.raid.Raider;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

/**
 * Everything Common needs from the mod loader. Implemented once per loader module.
 */
public interface Platform {
    Platform INSTANCE = Services.load(Platform.class);

    /**
     * Registers a value. On Fabric this happens immediately; on Forge the supplier runs during the registry event,
     * so it must stay lazy.
     */
    <T> Holder<T> register(ResourceKey<? extends Registry<T>> registryKey, String path, Supplier<? extends T> factory);

    Item createSpawnEgg(Holder<? extends EntityType<? extends Mob>> entityType, int backgroundColor, int highlightColor, Item.Properties properties);

    /** The sound event may not be registered yet when the item is created (Forge registers items first). */
    Item createRecordItem(int comparatorValue, Holder<SoundEvent> sound, Item.Properties properties, int lengthInSeconds);

    /** Adds a raider to every raid wave. Must run after the entity type is registered. */
    void registerRaiderType(String name, EntityType<? extends Raider> entityType, int[] spawnsPerWave);

    boolean canDisableShield(ItemStack weapon, ItemStack shield, LivingEntity defender, LivingEntity attacker);

    /** Lets the bow swap the arrow for its own kind (Forge bows can do this; vanilla and Fabric bows cannot). */
    AbstractArrow customArrow(ItemStack weapon, AbstractArrow arrow);

    Path getConfigDirectory();
}
