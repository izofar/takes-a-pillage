package com.izofar.takesapillage.init;

import net.minecraft.core.Holder;
import net.minecraft.sounds.SoundEvent;

public abstract class ModSounds {

    public static final Holder<SoundEvent> CLAY_GOLEM_ATTACK = register("entity.clay_golem.attack");
    public static final Holder<SoundEvent> CLAY_GOLEM_DAMAGE = register("entity.clay_golem.damage");
    public static final Holder<SoundEvent> CLAY_GOLEM_DEATH = register("entity.clay_golem.death");
    public static final Holder<SoundEvent> CLAY_GOLEM_HURT = register("entity.clay_golem.hurt");
    public static final Holder<SoundEvent> CLAY_GOLEM_REPAIR = register("entity.clay_golem.repair");
    public static final Holder<SoundEvent> CLAY_GOLEM_STEP = register("entity.clay_golem.step");

    public static final Holder<SoundEvent> LEGIONER_AMBIENT = register("entity.legioner.ambient");
    public static final Holder<SoundEvent> LEGIONER_CELEBRATE = register("entity.legioner.celebrate");
    public static final Holder<SoundEvent> LEGIONER_DEATH = register("entity.legioner.death");
    public static final Holder<SoundEvent> LEGIONER_HURT = register("entity.legioner.hurt");

    public static final Holder<SoundEvent> BASTILLE_BLUES = register("bastille_blues");

    private static Holder<SoundEvent> register(String name) {
        return ModRegistry.soundEvent(name);
    }

    public static void register() {}
}
