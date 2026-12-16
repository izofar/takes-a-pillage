package com.izofar.takesapillage.client.renderer;

import com.izofar.takesapillage.TakesAPillage;
import com.izofar.takesapillage.client.model.ClayGolemModel;
import com.izofar.takesapillage.client.model.ModModelLayers;
import com.izofar.takesapillage.client.renderer.layer.ClayGolemCrackinessLayer;
import com.izofar.takesapillage.client.renderer.layer.ClayGolemFlowerLayer;
import com.izofar.takesapillage.entity.ClayGolem;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class ClayGolemRenderer extends MobRenderer<ClayGolem, ClayGolemModel> {

    private static final ResourceLocation GOLEM_LOCATION = TakesAPillage.id("textures/entity/clay_golem/clay_golem.png");

    public ClayGolemRenderer(EntityRendererProvider.Context context) {
        super(context, new ClayGolemModel(context.bakeLayer(ModModelLayers.CLAY_GOLEM)), 0.7F);
        this.addLayer(new ClayGolemCrackinessLayer(this));
        this.addLayer(new ClayGolemFlowerLayer(this));
    }

    public ResourceLocation getTextureLocation(ClayGolem entity) {
        return GOLEM_LOCATION;
    }

    @Override
    protected void setupRotations(ClayGolem entity, PoseStack stack, float bob, float yBodyRot, float partialTick, float scale) {
        super.setupRotations(entity, stack, bob, yBodyRot, partialTick, scale);
        if (entity.walkAnimation.speed() >= 0.01D) {
            float f1 = entity.walkAnimation.position(partialTick) + 6.0F;
            float f2 = (Math.abs(f1 % 13.0F - 6.5F) - 3.25F) / 3.25F;
            stack.mulPose(Axis.ZP.rotationDegrees(6.5F * f2));
        }
    }
}
