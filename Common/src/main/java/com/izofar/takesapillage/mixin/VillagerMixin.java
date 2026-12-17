package com.izofar.takesapillage.mixin;

import com.izofar.takesapillage.entity.ClayGolem;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.npc.villager.Villager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(Villager.class)
public abstract class VillagerMixin {

    /** Villagers that gather to summon an iron golem may summon a clay golem instead. */
    @ModifyArg(
            method = "spawnGolemIfNeeded",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/util/SpawnUtil;trySpawnMob(Lnet/minecraft/world/entity/EntityType;Lnet/minecraft/world/entity/EntitySpawnReason;Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/core/BlockPos;IIILnet/minecraft/util/SpawnUtil$Strategy;Z)Ljava/util/Optional;"),
            index = 0)
    private EntityType<?> takesapillage$summonClayGolem(EntityType<?> entityType) {
        return ClayGolem.replacesIronGolem(entityType, ((Villager) (Object) this).level()) ? ClayGolem.clayGolemType() : entityType;
    }
}
