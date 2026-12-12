package com.izofar.takesapillage.init;

import com.izofar.takesapillage.TakesAPillage;
import com.izofar.takesapillage.platform.Platform;
import java.util.function.Supplier;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.item.Item;

public final class ModRegistry {
    private ModRegistry() {}

    public static void bootstrap() {
        ModSounds.register();
        ModInstruments.register();
        ModEntityTypes.register();
        ModBlocks.register();
        ModItems.register();
        ModFeatures.register();
        ModStructures.register();
    }

    public static <T> ResourceKey<T> key(ResourceKey<? extends Registry<T>> registryKey, String path) {
        return ResourceKey.create(registryKey, TakesAPillage.id(path));
    }

    /**
     * Registers a value and returns a holder typed to the concrete value, e.g. {@code Holder<Feature<NoneFeatureConfiguration>>}
     * for the {@code Feature<?>} registry.
     */
    @SuppressWarnings("unchecked")
    public static <T, R extends T> Holder<R> register(ResourceKey<? extends Registry<T>> registryKey, String path, Supplier<R> factory) {
        return (Holder<R>) Platform.INSTANCE.register(registryKey, path, factory);
    }

    public static Holder<Item> item(String path, Supplier<? extends Item> factory) {
        return Platform.INSTANCE.register(Registries.ITEM, path, factory);
    }

    public static Holder<Item> spawnEgg(Holder<? extends EntityType<? extends Mob>> entityType, int backgroundColor, int highlightColor) {
        String path = entityType.unwrapKey().orElseThrow().location().getPath() + "_spawn_egg";
        return item(path, () -> Platform.INSTANCE.createSpawnEgg(entityType, backgroundColor, highlightColor, new Item.Properties()));
    }

    @SuppressWarnings("unchecked")
    public static <T extends Entity> Holder<EntityType<T>> entityType(String path, Supplier<EntityType.Builder<T>> builder) {
        return (Holder<EntityType<T>>) (Holder<?>) Platform.INSTANCE.register(Registries.ENTITY_TYPE, path, () -> builder.get().build(TakesAPillage.id(path).toString()));
    }

    public static Holder<SoundEvent> soundEvent(String path) {
        return Platform.INSTANCE.register(Registries.SOUND_EVENT, path, () -> SoundEvent.createVariableRangeEvent(TakesAPillage.id(path)));
    }
}
