package com.izofar.takesapillage.mixin;

import com.izofar.takesapillage.TakesAPillage;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.consume_effects.ClearAllStatusEffectsConsumeEffect;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

/**
 * Milk clears effects through the clear_all_effects consume effect (its only vanilla user), which calls the vanilla
 * removeAllEffects on Fabric, NeoForge and Forge alike.
 */
@Mixin(ClearAllStatusEffectsConsumeEffect.class)
public abstract class ClearAllStatusEffectsConsumeEffectMixin {

    @Redirect(method = "apply", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/LivingEntity;removeAllEffects()Z"))
    private boolean takesapillage$keepBadOmen(LivingEntity entity) {
        return TakesAPillage.cureMilkEffects(entity, LivingEntity::removeAllEffects);
    }
}
