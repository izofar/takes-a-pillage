package com.izofar.takesapillage.init;

import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Instrument;

public abstract class ModInstruments {

    public static final Holder<Instrument> RAID_HORN = ModRegistry.register(Registries.INSTRUMENT, "raid_horn", () -> new Instrument(SoundEvents.GOAT_HORN_SOUND_VARIANTS.get(2), 140, 256.0F));

    public static final TagKey<Instrument> RAVAGER_HORNS = TagKey.create(Registries.INSTRUMENT, ModRegistry.key(Registries.INSTRUMENT, "ravager_horns").location());

    public static void register() {}
}
