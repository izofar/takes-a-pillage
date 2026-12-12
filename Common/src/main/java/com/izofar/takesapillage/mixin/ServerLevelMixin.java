package com.izofar.takesapillage.mixin;

import com.izofar.takesapillage.TakesAPillage;
import net.minecraft.server.level.ServerLevel;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ServerLevel.class)
public abstract class ServerLevelMixin {

    @Inject(method = "tickCustomSpawners", at = @At("TAIL"))
    private void takesapillage$tickPillageSiege(boolean spawnEnemies, boolean spawnFriendlies, CallbackInfo ci) {
        TakesAPillage.tickCustomSpawners((ServerLevel) (Object) this, spawnEnemies, spawnFriendlies);
    }
}
