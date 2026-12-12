package com.izofar.takesapillage.init;

import com.izofar.takesapillage.util.ModLists;
import com.izofar.takesapillage.util.random.ModWeightedEntry;
import com.izofar.takesapillage.world.feature.MobFeature;
import com.izofar.takesapillage.world.feature.MountedMobFeature;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.util.random.WeightedRandomList;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.animal.horse.Variant;
import net.minecraft.world.entity.monster.Zombie;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;

public abstract class ModFeatures {

    public static final Holder<Feature<NoneFeatureConfiguration>> MOB_FEATURE_ILLAGER = ModRegistry.register(Registries.FEATURE, "mob_feature_illager", () -> new MobFeature<>(ModLists.PILLAGER_CAMP_MOBS));
    public static final Holder<Feature<NoneFeatureConfiguration>> MOB_FEATURE_RAVAGER = ModRegistry.register(Registries.FEATURE, "mob_feature_ravager", () -> new MobFeature<>(() -> EntityType.RAVAGER));
    public static final Holder<Feature<NoneFeatureConfiguration>> MOB_FEATURE_LIVESTOCK = ModRegistry.register(Registries.FEATURE, "mob_feature_livestock", () -> new MobFeature<>(ModLists.LIVESTOCK_MOBS));
    public static final Holder<Feature<NoneFeatureConfiguration>> MOB_FEATURE_PRISONER = ModRegistry.register(Registries.FEATURE, "mob_feature_prisoner", () -> new MobFeature<>(ModLists.PRISONER_MOBS));
    public static final Holder<Feature<NoneFeatureConfiguration>> MOB_FEATURE_ARCHER = ModRegistry.register(Registries.FEATURE, "mob_feature_archer", () -> new MobFeature<>(ModLists.RANGED_ILLAGER_MOBS));
    public static final Holder<Feature<NoneFeatureConfiguration>> MOB_FEATURE_SOLDIER = ModRegistry.register(Registries.FEATURE, "mob_feature_soldier", () -> new MobFeature<>(ModLists.BASTILLE_MOBS));
    public static final Holder<Feature<NoneFeatureConfiguration>> MOB_FEATURE_CAPTIVE = ModRegistry.register(Registries.FEATURE, "mob_feature_captive", () -> new MobFeature<>(ModLists.CAPTIVE_MOBS));

    public static final Holder<Feature<NoneFeatureConfiguration>> MOB_FEATURE_CAMPSITE_VILLAGER = ModRegistry.register(Registries.FEATURE, "mob_feature_campsite_villager", () -> new MobFeature<>(() -> EntityType.VILLAGER));
    public static final Holder<Feature<NoneFeatureConfiguration>> MOB_FEATURE_CLAY_GOLEM = ModRegistry.register(Registries.FEATURE, "mob_feature_clay_golem", () -> new MobFeature<>(() -> ModEntityTypes.CLAY_GOLEM.value()));
    public static final Holder<Feature<NoneFeatureConfiguration>> MOB_FEATURE_CAMPSITE_PILLAGER = ModRegistry.register(Registries.FEATURE, "mob_feature_campsite_pillager", () -> new MobFeature<>(() -> EntityType.PILLAGER));
    public static final Holder<Feature<NoneFeatureConfiguration>> MOB_FEATURE_CAMPSITE_SKIRMISHER = ModRegistry.register(Registries.FEATURE, "mob_feature_campsite_skirmisher", () -> new MobFeature<>(() -> ModEntityTypes.SKIRMISHER.value()));
    public static final Holder<Feature<NoneFeatureConfiguration>> MOB_FEATURE_MOUNTED_LEGIONER = ModRegistry.register(Registries.FEATURE, "mob_feature_mounted_legioner", () -> new MountedMobFeature<>(() -> ModEntityTypes.LEGIONER.value(), Variant.BLACK));
    public static final Holder<Feature<NoneFeatureConfiguration>> MOB_FEATURE_EVOKER = ModRegistry.register(Registries.FEATURE, "mob_feature_evoker", () -> new MobFeature<>(() -> EntityType.EVOKER));
    public static final Holder<Feature<NoneFeatureConfiguration>> MOB_FEATURE_ZOMBIE_VILLAGER = ModRegistry.register(Registries.FEATURE, "mob_feature_zombie_villager", () -> new MobFeature<>(WeightedRandomList.create(new ModWeightedEntry<>(() -> EntityType.ZOMBIE_VILLAGER, 1)), () -> new Zombie.ZombieGroupData(false, false)));

    public static void register() {}
}
