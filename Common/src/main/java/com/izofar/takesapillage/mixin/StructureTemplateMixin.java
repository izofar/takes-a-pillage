package com.izofar.takesapillage.mixin;

import com.izofar.takesapillage.entity.ClayGolem;
import java.util.Optional;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.util.ProblemReporter;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(StructureTemplate.class)
public abstract class StructureTemplateMixin {

    /**
     * Iron golems saved in structure templates (the ones guarding villages) may generate as clay golems instead. The
     * template places and rotates the returned entity afterwards, so only its type changes here.
     */
    @Inject(method = "createEntityIgnoreException", at = @At("RETURN"), cancellable = true)
    private static void takesapillage$generateClayGolem(ProblemReporter problemReporter, ServerLevelAccessor level, CompoundTag tag, CallbackInfoReturnable<Optional<Entity>> cir) {
        Optional<Entity> entity = cir.getReturnValue();
        if (entity.isPresent() && ClayGolem.replacesIronGolem(entity.get().getType(), level)) {
            Entity clayGolem = ClayGolem.clayGolemType().create(level.getLevel(), EntitySpawnReason.STRUCTURE);
            if (clayGolem != null) {
                cir.setReturnValue(Optional.of(clayGolem));
            }
        }
    }
}
