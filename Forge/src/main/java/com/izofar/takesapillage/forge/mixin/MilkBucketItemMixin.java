package com.izofar.takesapillage.forge.mixin;

import com.izofar.takesapillage.TakesAPillage;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.MilkBucketItem;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(MilkBucketItem.class)
public abstract class MilkBucketItemMixin {

    @Redirect(method = "finishUsingItem", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/LivingEntity;curePotionEffects(Lnet/minecraft/world/item/ItemStack;)Z"), remap = false)
    private boolean takesapillage$keepBadOmen(LivingEntity entity, ItemStack curativeItem) {
        return TakesAPillage.cureMilkEffects(entity, livingEntity -> livingEntity.curePotionEffects(curativeItem));
    }
}
