package com.izofar.takesapillage.init;

import com.izofar.takesapillage.item.RavagerHornItem;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.JukeboxSong;
import net.minecraft.world.item.Rarity;

public abstract class ModItems {

    public static final Holder<Item> ARCHER_SPAWN_EGG = ModRegistry.spawnEgg(ModEntityTypes.ARCHER, 0x243c38, 0x916751);
    public static final Holder<Item> SKIRMISHER_SPAWN_EGG = ModRegistry.spawnEgg(ModEntityTypes.SKIRMISHER, 0x421b1e, 0x916751);
    public static final Holder<Item> LEGIONER_SPAWN_EGG = ModRegistry.spawnEgg(ModEntityTypes.LEGIONER, 0x2b1a33, 0x916751);

    public static final Holder<Item> RAVAGER_HORN = ModRegistry.item("ravager_horn", () -> new RavagerHornItem(new Item.Properties().stacksTo(1).durability(1), ModInstruments.RAVAGER_HORNS));
    /** Sound, length and comparator output live in data/takesapillage/jukebox_song/bastille_blues.json. */
    public static final ResourceKey<JukeboxSong> BASTILLE_BLUES = ModRegistry.key(Registries.JUKEBOX_SONG, "bastille_blues");
    public static final Holder<Item> BASTILLE_BLUES_MUSIC_DISC = ModRegistry.item("bastille_blues_music_disc", () -> new Item(new Item.Properties().stacksTo(1).rarity(Rarity.RARE).jukeboxPlayable(BASTILLE_BLUES)));

    /** Not a block item: the wart brews like nether wart but cannot be planted. */
    public static final Holder<Item> STALE_WART = ModRegistry.item("stale_wart", () -> new Item(new Item.Properties()));

    public static void register() {}
}
