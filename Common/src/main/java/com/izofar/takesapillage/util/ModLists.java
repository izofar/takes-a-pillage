package com.izofar.takesapillage.util;

import com.google.common.collect.ImmutableMap;
import com.izofar.takesapillage.init.ModEntityTypes;
import com.izofar.takesapillage.util.random.ModWeightedEntry;
import java.util.function.Supplier;
import net.minecraft.util.random.WeightedRandomList;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.sensing.VillagerHostilesSensor;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.monster.AbstractIllager;
import net.minecraft.world.entity.monster.PatrollingMonster;
import net.minecraft.world.entity.raid.Raider;

public abstract class ModLists {

    public static final WeightedRandomList<ModWeightedEntry<Supplier<EntityType<? extends Raider>>>> PILLAGER_CAMP_MOBS = WeightedRandomList.create(
            new ModWeightedEntry<>(() -> EntityType.PILLAGER, 15),
            new ModWeightedEntry<>(() -> ModEntityTypes.SKIRMISHER.value(), 12),
            new ModWeightedEntry<>(() -> ModEntityTypes.ARCHER.value(), 8),
            new ModWeightedEntry<>(() -> EntityType.VINDICATOR, 5),
            new ModWeightedEntry<>(() -> EntityType.WITCH, 3),
            new ModWeightedEntry<>(() -> EntityType.EVOKER, 1));

    public static final WeightedRandomList<ModWeightedEntry<Supplier<EntityType<? extends AbstractIllager>>>> PILLAGE_SIEGE_MOBS = WeightedRandomList.create(
            new ModWeightedEntry<>(() -> EntityType.PILLAGER, 8),
            new ModWeightedEntry<>(() -> ModEntityTypes.SKIRMISHER.value(), 6),
            new ModWeightedEntry<>(() -> ModEntityTypes.ARCHER.value(), 6),
            new ModWeightedEntry<>(() -> ModEntityTypes.LEGIONER.value(), 4),
            new ModWeightedEntry<>(() -> EntityType.VINDICATOR, 3));

    public static final WeightedRandomList<ModWeightedEntry<Supplier<EntityType<? extends AbstractIllager>>>> RANGED_ILLAGER_MOBS = WeightedRandomList.create(
            new ModWeightedEntry<>(() -> EntityType.PILLAGER, 1),
            new ModWeightedEntry<>(() -> ModEntityTypes.ARCHER.value(), 2));

    public static final WeightedRandomList<ModWeightedEntry<Supplier<EntityType<? extends Animal>>>> LIVESTOCK_MOBS = WeightedRandomList.create(
            new ModWeightedEntry<>(() -> EntityType.COW, 4),
            new ModWeightedEntry<>(() -> EntityType.CHICKEN, 3),
            new ModWeightedEntry<>(() -> EntityType.SHEEP, 6),
            new ModWeightedEntry<>(() -> EntityType.DONKEY, 1),
            new ModWeightedEntry<>(() -> EntityType.HORSE, 2));

    public static final WeightedRandomList<ModWeightedEntry<Supplier<EntityType<? extends Mob>>>> PRISONER_MOBS = WeightedRandomList.create(
            new ModWeightedEntry<>(() -> EntityType.IRON_GOLEM, 4),
            new ModWeightedEntry<>(() -> EntityType.VILLAGER, 3),
            new ModWeightedEntry<>(() -> ModEntityTypes.CLAY_GOLEM.value(), 3));

    public static final WeightedRandomList<ModWeightedEntry<Supplier<EntityType<? extends Raider>>>> BASTILLE_MOBS = WeightedRandomList.create(
            new ModWeightedEntry<>(() -> ModEntityTypes.LEGIONER.value(), 15),
            new ModWeightedEntry<>(() -> ModEntityTypes.SKIRMISHER.value(), 12),
            new ModWeightedEntry<>(() -> ModEntityTypes.ARCHER.value(), 8),
            new ModWeightedEntry<>(() -> EntityType.PILLAGER, 7),
            new ModWeightedEntry<>(() -> EntityType.VINDICATOR, 5),
            new ModWeightedEntry<>(() -> EntityType.WITCH, 4),
            new ModWeightedEntry<>(() -> EntityType.EVOKER, 1));

    public static final WeightedRandomList<ModWeightedEntry<Supplier<EntityType<? extends Mob>>>> CAPTIVE_MOBS = WeightedRandomList.create(
            new ModWeightedEntry<>(() -> EntityType.VILLAGER, 5),
            new ModWeightedEntry<>(() -> ModEntityTypes.CLAY_GOLEM.value(), 3),
            new ModWeightedEntry<>(() -> EntityType.IRON_GOLEM, 2));

    /** Followers of a warband patrol; its captain is always a mounted legioner. Evokers never patrol. */
    public static final WeightedRandomList<ModWeightedEntry<Supplier<EntityType<? extends PatrollingMonster>>>> WARBAND_MOBS = WeightedRandomList.create(
            new ModWeightedEntry<>(() -> ModEntityTypes.LEGIONER.value(), 3),
            new ModWeightedEntry<>(() -> ModEntityTypes.SKIRMISHER.value(), 3),
            new ModWeightedEntry<>(() -> ModEntityTypes.ARCHER.value(), 3),
            new ModWeightedEntry<>(() -> EntityType.PILLAGER, 2),
            new ModWeightedEntry<>(() -> EntityType.VINDICATOR, 1));

    /**
     * Villagers flee from the new illagers as they do from pillagers. Keeps whatever is already in the map, so other
     * mods adding their own hostiles are not undone.
     */
    public static void addVillagerHostiles() {
        VillagerHostilesSensor.ACCEPTABLE_DISTANCE_FROM_HOSTILES = ImmutableMap.<EntityType<?>, Float>builder()
                .putAll(VillagerHostilesSensor.ACCEPTABLE_DISTANCE_FROM_HOSTILES)
                .put(ModEntityTypes.ARCHER.value(), 15.0F)
                .put(ModEntityTypes.SKIRMISHER.value(), 15.0F)
                .put(ModEntityTypes.LEGIONER.value(), 15.0F)
                .buildKeepingLast();
    }
}
