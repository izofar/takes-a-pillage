package com.izofar.takesapillage.init;

import com.izofar.takesapillage.item.RavagerHornItem;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.JukeboxSong;
import net.minecraft.world.item.EitherHolder;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.component.InstrumentComponent;

public abstract class ModItems {

    public static final Holder<Item> ARCHER_SPAWN_EGG = ModRegistry.spawnEgg(ModEntityTypes.ARCHER);
    public static final Holder<Item> SKIRMISHER_SPAWN_EGG = ModRegistry.spawnEgg(ModEntityTypes.SKIRMISHER);
    public static final Holder<Item> LEGIONER_SPAWN_EGG = ModRegistry.spawnEgg(ModEntityTypes.LEGIONER);

    public static final Holder<Item> RAVAGER_HORN = ModRegistry.item("ravager_horn", RavagerHornItem::new, () -> new Item.Properties().durability(1).component(DataComponents.INSTRUMENT, new InstrumentComponent(new EitherHolder<>(ModInstruments.RAID_HORN))));
    /** Sound, length and comparator output live in data/takesapillage/jukebox_song/bastille_blues.json. */
    public static final ResourceKey<JukeboxSong> BASTILLE_BLUES = ModRegistry.key(Registries.JUKEBOX_SONG, "bastille_blues");
    public static final Holder<Item> BASTILLE_BLUES_MUSIC_DISC = ModRegistry.item("bastille_blues_music_disc", () -> new Item.Properties().stacksTo(1).rarity(Rarity.RARE).jukeboxPlayable(BASTILLE_BLUES));

    /** Not a block item: the wart brews like nether wart but cannot be planted. */
    public static final Holder<Item> STALE_WART = ModRegistry.item("stale_wart", Item.Properties::new);

    public static void register() {}
}
