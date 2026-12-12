package com.izofar.takesapillage.init;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.damagesource.DamageType;

/** Damage types are data driven (data/takesapillage/damage_type); these keys only point at them. */
public abstract class ModDamageTypes {

    public static final ResourceKey<DamageType> ARCHER_SNIPE = ModRegistry.key(Registries.DAMAGE_TYPE, "archer_snipe");
    public static final ResourceKey<DamageType> LEGIONER_SLAY = ModRegistry.key(Registries.DAMAGE_TYPE, "legioner_slay");
    public static final ResourceKey<DamageType> SKIRMISHER_HACK = ModRegistry.key(Registries.DAMAGE_TYPE, "skirmisher_hack");
}
