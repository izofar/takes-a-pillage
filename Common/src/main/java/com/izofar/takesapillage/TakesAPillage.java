package com.izofar.takesapillage;

import com.izofar.takesapillage.config.ModConfig;
import com.izofar.takesapillage.entity.Archer;
import com.izofar.takesapillage.entity.ClayGolem;
import com.izofar.takesapillage.entity.Legioner;
import com.izofar.takesapillage.entity.Skirmisher;
import com.izofar.takesapillage.init.ModEntityTypes;
import com.izofar.takesapillage.init.ModItems;
import com.izofar.takesapillage.init.ModRegistry;
import com.izofar.takesapillage.platform.Platform;
import com.izofar.takesapillage.util.ModLists;
import com.izofar.takesapillage.world.PillageSiege;
import com.izofar.takesapillage.world.WarbandSpawner;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.Predicate;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.alchemy.PotionBrewing;
import net.minecraft.world.item.alchemy.Potions;
import net.minecraft.world.level.Level;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Shared mod setup. The Fabric and Forge entry points call into this from their own events.
 */
public final class TakesAPillage {
    public static final String MODID = "takesapillage";
    public static final Logger LOGGER = LoggerFactory.getLogger(MODID);

    private static final PillageSiege PILLAGE_SIEGE = new PillageSiege();
    private static final WarbandSpawner WARBAND_SPAWNER = new WarbandSpawner();

    private TakesAPillage() {}

    public static void init() {
        ModConfig.load(Platform.INSTANCE.getConfigDirectory());
        ModRegistry.bootstrap();
    }

    /** How many of each raider join each raid wave (index 0 is unused, as in vanilla). */
    public static final int[] ARCHER_WAVES = {0, 2, 0, 0, 2, 3, 2, 4};
    public static final int[] SKIRMISHER_WAVES = {0, 0, 0, 2, 0, 1, 1, 2};
    public static final int[] LEGIONER_WAVES = {0, 0, 0, 0, 2, 0, 2, 3};

    /** Runs once every registry is filled, before any world loads. */
    public static void commonSetup() {
        ModLists.addVillagerHostiles();
        Platform.INSTANCE.registerRaiderType("ARCHER", ModEntityTypes.ARCHER.value(), ARCHER_WAVES);
        Platform.INSTANCE.registerRaiderType("SKIRMISHER", ModEntityTypes.SKIRMISHER.value(), SKIRMISHER_WAVES);
        Platform.INSTANCE.registerRaiderType("LEGIONER", ModEntityTypes.LEGIONER.value(), LEGIONER_WAVES);
    }

    /** Brewing recipes are rebuilt with each server's registries; every loader calls this from its brewing hook. */
    public static void registerBrewingRecipes(PotionBrewing.Builder builder) {
        builder.addMix(Potions.WATER, ModItems.STALE_WART.value(), Potions.AWKWARD);
    }

    public static void onEntityAttributeCreation(BiConsumer<EntityType<? extends LivingEntity>, AttributeSupplier> event) {
        event.accept(ModEntityTypes.CLAY_GOLEM.value(), ClayGolem.createAttributes().build());
        event.accept(ModEntityTypes.ARCHER.value(), Archer.createAttributes().build());
        event.accept(ModEntityTypes.SKIRMISHER.value(), Skirmisher.createAttributes().build());
        event.accept(ModEntityTypes.LEGIONER.value(), Legioner.createAttributes().build());
    }

    /** The mod has no tab of its own; its few items go into the matching vanilla tabs. */
    public static void addCreativeTabItems(ResourceKey<CreativeModeTab> tab, Consumer<ItemStack> output) {
        if (tab == CreativeModeTabs.SPAWN_EGGS) {
            output.accept(new ItemStack(ModItems.ARCHER_SPAWN_EGG.value()));
            output.accept(new ItemStack(ModItems.SKIRMISHER_SPAWN_EGG.value()));
            output.accept(new ItemStack(ModItems.LEGIONER_SPAWN_EGG.value()));
        } else if (tab == CreativeModeTabs.TOOLS_AND_UTILITIES) {
            output.accept(new ItemStack(ModItems.RAVAGER_HORN.value()));
            output.accept(new ItemStack(ModItems.BASTILLE_BLUES_MUSIC_DISC.value()));
        } else if (tab == CreativeModeTabs.INGREDIENTS) {
            output.accept(new ItemStack(ModItems.STALE_WART.value()));
        }
    }

    /**
     * Called next to the vanilla custom spawners (village sieges, patrols, phantoms), so it only runs while the
     * doMobSpawning game rule is on, and pillagers are never spawned where monsters are not allowed.
     */
    public static void tickCustomSpawners(ServerLevel level, boolean spawnEnemies, boolean spawnFriendlies) {
        if (level.dimension() != Level.OVERWORLD) {
            return;
        }
        if (ModConfig.pillageSieges) {
            PILLAGE_SIEGE.tick(level, spawnEnemies, spawnFriendlies);
        }
        if (ModConfig.warbandPatrols) {
            WARBAND_SPAWNER.tick(level, spawnEnemies, spawnFriendlies);
        }
    }

    /**
     * Runs the effect cure of a milk bucket, sparing Bad Omen unless the config lets milk remove it. Raid Omen, which
     * Bad Omen turns into inside a village, is spared with it. The omens are set aside without an update packet and
     * put back the same way, so clients never see them flicker.
     */
    public static boolean cureMilkEffects(LivingEntity entity, Predicate<LivingEntity> cure) {
        if (ModConfig.milkRemovesBadOmen) {
            return cure.test(entity);
        }
        MobEffectInstance badOmen = entity.removeEffectNoUpdate(MobEffects.BAD_OMEN);
        MobEffectInstance raidOmen = entity.removeEffectNoUpdate(MobEffects.RAID_OMEN);
        boolean cured = cure.test(entity);
        if (badOmen != null) {
            entity.getActiveEffectsMap().put(MobEffects.BAD_OMEN, badOmen);
        }
        if (raidOmen != null) {
            entity.getActiveEffectsMap().put(MobEffects.RAID_OMEN, raidOmen);
        }
        return cured;
    }

    public static ResourceLocation id(String path) {
        return ResourceLocation.fromNamespaceAndPath(MODID, path);
    }
}
