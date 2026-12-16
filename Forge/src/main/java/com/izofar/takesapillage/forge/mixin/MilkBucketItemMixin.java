package com.izofar.takesapillage.forge.mixin;

import com.izofar.takesapillage.TakesAPillage;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.MilkBucketItem;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(MilkBucketItem.class)
public abstract class MilkBucketItemMixin {

    // Forge 52 dropped curative items; milk calls the vanilla removeAllEffects again
    @Redirect(method = "finishUsingItem", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/LivingEntity;removeAllEffects()Z"))
    private boolean takesapillage$keepBadOmen(LivingEntity entity) {
        return TakesAPillage.cureMilkEffects(entity, LivingEntity::removeAllEffects);
    }
}
