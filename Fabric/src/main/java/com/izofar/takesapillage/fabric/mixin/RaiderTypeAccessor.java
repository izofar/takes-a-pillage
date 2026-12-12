package com.izofar.takesapillage.fabric.mixin;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.raid.Raid;
import net.minecraft.world.entity.raid.Raider;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

/** Lets {@link com.izofar.takesapillage.fabric.FabricPlatform} append raiders to the raider enum. */
@Mixin(Raid.RaiderType.class)
public interface RaiderTypeAccessor {

    @Invoker("<init>")
    static Raid.RaiderType takesapillage$create(String name, int ordinal, EntityType<? extends Raider> entityType, int[] spawnsPerWave) {
        throw new AssertionError();
    }

    @Accessor("$VALUES")
    static Raid.RaiderType[] takesapillage$getValues() {
        throw new AssertionError();
    }

    @Mutable
    @Accessor("$VALUES")
    static void takesapillage$setValues(Raid.RaiderType[] values) {
        throw new AssertionError();
    }

    @Mutable
    @Accessor("VALUES")
    static void takesapillage$setRaidValues(Raid.RaiderType[] values) {
        throw new AssertionError();
    }
}
