package com.izofar.takesapillage.mixin;

import com.izofar.takesapillage.entity.ClayGolem;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.CarvedPumpkinBlock;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Builds clay golems the way vanilla builds iron and snow golems: whenever a carved pumpkin or jack o'lantern is placed,
 * however it got there. Runs after vanilla's own check, which has already used up the pumpkin if it built a golem.
 */
@Mixin(CarvedPumpkinBlock.class)
public abstract class CarvedPumpkinBlockMixin {

    @Inject(method = "trySpawnGolem", at = @At("TAIL"))
    private void takesapillage$trySpawnClayGolem(Level level, BlockPos pos, CallbackInfo ci) {
        ClayGolem.trySpawnClayGolem(level, pos);
    }
}
