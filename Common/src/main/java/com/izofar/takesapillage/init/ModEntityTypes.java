package com.izofar.takesapillage.init;

import com.izofar.takesapillage.entity.Archer;
import com.izofar.takesapillage.entity.ClayGolem;
import com.izofar.takesapillage.entity.Legioner;
import com.izofar.takesapillage.entity.Skirmisher;
import net.minecraft.core.Holder;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;

public abstract class ModEntityTypes {

    // 1.20.5+ declares riding offsets on the builder; the illagers copy the vanilla pillager's so they sit on ravagers
    // and horses the same way

    public static final Holder<EntityType<ClayGolem>> CLAY_GOLEM = ModRegistry.entityType("clay_golem", () -> EntityType.Builder.of(ClayGolem::new, MobCategory.MISC)
            .sized(1.4F, 2.7F)
            .clientTrackingRange(10));
    public static final Holder<EntityType<Archer>> ARCHER = ModRegistry.entityType("archer", () -> EntityType.Builder.of(Archer::new, MobCategory.MONSTER)
            .canSpawnFarFromPlayer()
            .sized(0.6F, 1.95F)
            .passengerAttachments(2.0F)
            .ridingOffset(-0.6F)
            .clientTrackingRange(8));
    public static final Holder<EntityType<Skirmisher>> SKIRMISHER = ModRegistry.entityType("skirmisher", () -> EntityType.Builder.of(Skirmisher::new, MobCategory.MONSTER)
            .canSpawnFarFromPlayer()
            .sized(0.6F, 1.95F)
            .passengerAttachments(2.0F)
            .ridingOffset(-0.6F)
            .clientTrackingRange(8));
    public static final Holder<EntityType<Legioner>> LEGIONER = ModRegistry.entityType("legioner", () -> EntityType.Builder.of(Legioner::new, MobCategory.MONSTER)
            .canSpawnFarFromPlayer()
            .sized(0.6F, 1.95F)
            .passengerAttachments(2.0F)
            .ridingOffset(-0.6F)
            .clientTrackingRange(8));

    public static void register() {}
}
