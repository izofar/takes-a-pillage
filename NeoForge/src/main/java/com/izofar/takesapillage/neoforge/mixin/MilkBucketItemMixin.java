package com.izofar.takesapillage.neoforge.mixin;

import com.izofar.takesapillage.TakesAPillage;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.MilkBucketItem;
import net.neoforged.neoforge.common.EffectCure;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(MilkBucketItem.class)
public abstract class MilkBucketItemMixin {

    @Redirect(method = "finishUsingItem", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/LivingEntity;removeEffectsCuredBy(Lnet/neoforged/neoforge/common/EffectCure;)Z"), remap = false)
    private boolean takesapillage$keepBadOmen(LivingEntity entity, EffectCure cure) {
        return TakesAPillage.cureMilkEffects(entity, livingEntity -> livingEntity.removeEffectsCuredBy(cure));
    }
}
