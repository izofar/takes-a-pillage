package com.izofar.takesapillage.neoforge;

import com.izofar.takesapillage.TakesAPillage;
import com.izofar.takesapillage.init.ModEntityTypes;
import java.util.function.Supplier;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.raid.Raid;
import net.minecraft.world.entity.raid.Raider;
import net.neoforged.fml.common.asm.enumextension.EnumProxy;

/**
 * Constructor arguments for the raider types NeoForge appends to {@link Raid.RaiderType} (see
 * META-INF/enumextensions.json). The entity types are suppliers because the enum is extended before they register.
 */
public final class NeoForgeRaiderTypes {
    public static final EnumProxy<Raid.RaiderType> ARCHER = new EnumProxy<>(Raid.RaiderType.class, (Supplier<EntityType<? extends Raider>>) () -> ModEntityTypes.ARCHER.value(), TakesAPillage.ARCHER_WAVES);
    public static final EnumProxy<Raid.RaiderType> SKIRMISHER = new EnumProxy<>(Raid.RaiderType.class, (Supplier<EntityType<? extends Raider>>) () -> ModEntityTypes.SKIRMISHER.value(), TakesAPillage.SKIRMISHER_WAVES);
    public static final EnumProxy<Raid.RaiderType> LEGIONER = new EnumProxy<>(Raid.RaiderType.class, (Supplier<EntityType<? extends Raider>>) () -> ModEntityTypes.LEGIONER.value(), TakesAPillage.LEGIONER_WAVES);

    private NeoForgeRaiderTypes() {}
}
