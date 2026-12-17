package com.izofar.takesapillage.mixin;

import com.izofar.takesapillage.entity.WarHorses;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.animal.equine.AbstractHorse;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/** Animals never despawn, but a warband's horse goes with its rider until a player has ridden it. */
@Mixin(Animal.class)
public class AnimalMixin {

    @Inject(method = "removeWhenFarAway", at = @At("HEAD"), cancellable = true)
    private void takesapillage$despawnPatrolMount(double distanceToNearestPlayer, CallbackInfoReturnable<Boolean> cir) {
        if ((Object) this instanceof AbstractHorse horse && horse.getTags().contains(WarHorses.PATROL_MOUNT_TAG)) {
            cir.setReturnValue(WarHorses.patrolMountRemovesWhenFarAway(horse, distanceToNearestPlayer));
        }
    }
}
