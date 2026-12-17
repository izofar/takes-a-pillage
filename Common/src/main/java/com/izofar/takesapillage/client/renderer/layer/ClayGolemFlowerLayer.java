package com.izofar.takesapillage.client.renderer.layer;

import com.izofar.takesapillage.client.model.ClayGolemModel;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.entity.state.IronGolemRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.world.level.block.Blocks;

public class ClayGolemFlowerLayer extends RenderLayer<IronGolemRenderState, ClayGolemModel> {

    public ClayGolemFlowerLayer(RenderLayerParent<IronGolemRenderState, ClayGolemModel> layer) {
        super(layer);
    }

    @Override
    public void submit(PoseStack stack, SubmitNodeCollector collector, int packedLight, IronGolemRenderState state, float yRot, float xRot) {
        if (state.offerFlowerTick == 0) return;
        stack.pushPose();
        ModelPart modelpart = this.getParentModel().getFlowerHoldingArm();
        modelpart.translateAndRotate(stack);
        stack.translate(-1.0185D, 0.78D, -0.9375D);
        stack.translate(0.5D, 0.5D, 0.5D);
        stack.scale(0.5F, 0.5F, 0.5F);
        stack.mulPose(Axis.XP.rotationDegrees(-90.0F));
        stack.translate(-0.5D, -0.5D, -0.5D);
        collector.submitBlock(stack, Blocks.POPPY.defaultBlockState(), packedLight, OverlayTexture.NO_OVERLAY, state.outlineColor);
        stack.popPose();
    }
}
