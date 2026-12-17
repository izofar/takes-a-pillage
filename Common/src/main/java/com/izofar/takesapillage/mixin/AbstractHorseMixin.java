package com.izofar.takesapillage.mixin;

import com.izofar.takesapillage.entity.WarHorses;
import net.minecraft.world.entity.animal.equine.AbstractHorse;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** A warband's horse that a player rides is theirs to keep: it no longer despawns with the patrol. */
@Mixin(AbstractHorse.class)
public class AbstractHorseMixin {

    @Inject(method = "doPlayerRide", at = @At("HEAD"))
    private void takesapillage$claimPatrolMount(Player player, CallbackInfo ci) {
        ((AbstractHorse) (Object) this).removeTag(WarHorses.PATROL_MOUNT_TAG);
    }
}
