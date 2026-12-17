package com.izofar.takesapillage.util;

import com.google.common.collect.ImmutableMap;
import com.izofar.takesapillage.init.ModEntityTypes;
import java.util.function.Supplier;
import net.minecraft.util.random.WeightedList;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.sensing.VillagerHostilesSensor;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.monster.illager.AbstractIllager;
import net.minecraft.world.entity.monster.PatrollingMonster;
import net.minecraft.world.entity.raid.Raider;

public abstract class ModLists {

    public static final WeightedList<Supplier<EntityType<? extends Raider>>> PILLAGER_CAMP_MOBS = WeightedList.<Supplier<EntityType<? extends Raider>>>builder()
            .add(() -> EntityType.PILLAGER, 15)
            .add(() -> ModEntityTypes.SKIRMISHER.value(), 12)
            .add(() -> ModEntityTypes.ARCHER.value(), 8)
            .add(() -> EntityType.VINDICATOR, 5)
            .add(() -> EntityType.WITCH, 3)
            .add(() -> EntityType.EVOKER, 1)
            .build();

    public static final WeightedList<Supplier<EntityType<? extends AbstractIllager>>> PILLAGE_SIEGE_MOBS = WeightedList.<Supplier<EntityType<? extends AbstractIllager>>>builder()
            .add(() -> EntityType.PILLAGER, 8)
            .add(() -> ModEntityTypes.SKIRMISHER.value(), 6)
            .add(() -> ModEntityTypes.ARCHER.value(), 6)
            .add(() -> ModEntityTypes.LEGIONER.value(), 4)
            .add(() -> EntityType.VINDICATOR, 3)
            .build();

    public static final WeightedList<Supplier<EntityType<? extends AbstractIllager>>> RANGED_ILLAGER_MOBS = WeightedList.<Supplier<EntityType<? extends AbstractIllager>>>builder()
            .add(() -> EntityType.PILLAGER, 1)
            .add(() -> ModEntityTypes.ARCHER.value(), 2)
            .build();

    public static final WeightedList<Supplier<EntityType<? extends Animal>>> LIVESTOCK_MOBS = WeightedList.<Supplier<EntityType<? extends Animal>>>builder()
            .add(() -> EntityType.COW, 4)
            .add(() -> EntityType.CHICKEN, 3)
            .add(() -> EntityType.SHEEP, 6)
            .add(() -> EntityType.DONKEY, 1)
            .add(() -> EntityType.HORSE, 2)
            .build();

    public static final WeightedList<Supplier<EntityType<? extends Mob>>> PRISONER_MOBS = WeightedList.<Supplier<EntityType<? extends Mob>>>builder()
            .add(() -> EntityType.IRON_GOLEM, 4)
            .add(() -> EntityType.VILLAGER, 3)
            .add(() -> ModEntityTypes.CLAY_GOLEM.value(), 3)
            .build();

    public static final WeightedList<Supplier<EntityType<? extends Raider>>> BASTILLE_MOBS = WeightedList.<Supplier<EntityType<? extends Raider>>>builder()
            .add(() -> ModEntityTypes.LEGIONER.value(), 15)
            .add(() -> ModEntityTypes.SKIRMISHER.value(), 12)
            .add(() -> ModEntityTypes.ARCHER.value(), 8)
            .add(() -> EntityType.PILLAGER, 7)
            .add(() -> EntityType.VINDICATOR, 5)
            .add(() -> EntityType.WITCH, 4)
            .add(() -> EntityType.EVOKER, 1)
            .build();

    public static final WeightedList<Supplier<EntityType<? extends Mob>>> CAPTIVE_MOBS = WeightedList.<Supplier<EntityType<? extends Mob>>>builder()
            .add(() -> EntityType.VILLAGER, 5)
            .add(() -> ModEntityTypes.CLAY_GOLEM.value(), 3)
            .add(() -> EntityType.IRON_GOLEM, 2)
            .build();

    /** Followers of a warband patrol; its captain is always a mounted legioner. Evokers never patrol. */
    public static final WeightedList<Supplier<EntityType<? extends PatrollingMonster>>> WARBAND_MOBS = WeightedList.<Supplier<EntityType<? extends PatrollingMonster>>>builder()
            .add(() -> ModEntityTypes.LEGIONER.value(), 3)
            .add(() -> ModEntityTypes.SKIRMISHER.value(), 3)
            .add(() -> ModEntityTypes.ARCHER.value(), 3)
            .add(() -> EntityType.PILLAGER, 2)
            .add(() -> EntityType.VINDICATOR, 1)
            .build();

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
