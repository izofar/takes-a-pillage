package com.izofar.takesapillage.init;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Instrument;

public abstract class ModInstruments {

    /** Sound, use time and range live in data/takesapillage/instrument/raid_horn.json. */
    public static final ResourceKey<Instrument> RAID_HORN = ModRegistry.key(Registries.INSTRUMENT, "raid_horn");

    public static void register() {}
}
