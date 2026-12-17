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
import net.minecraft.client.renderer.entity.state.IronGolemRenderState;
import net.minecraft.resources.Identifier;

/** A clay golem is an iron golem underneath, so it shares the vanilla iron golem render state. */
public class ClayGolemRenderer extends MobRenderer<ClayGolem, IronGolemRenderState, ClayGolemModel> {

    private static final Identifier GOLEM_LOCATION = TakesAPillage.id("textures/entity/clay_golem/clay_golem.png");

    public ClayGolemRenderer(EntityRendererProvider.Context context) {
        super(context, new ClayGolemModel(context.bakeLayer(ModModelLayers.CLAY_GOLEM)), 0.7F);
        this.addLayer(new ClayGolemCrackinessLayer(this));
        this.addLayer(new ClayGolemFlowerLayer(this));
    }

    @Override
    public Identifier getTextureLocation(IronGolemRenderState state) {
        return GOLEM_LOCATION;
    }

    @Override
    public IronGolemRenderState createRenderState() {
        return new IronGolemRenderState();
    }

    @Override
    public void extractRenderState(ClayGolem golem, IronGolemRenderState state, float partialTick) {
        super.extractRenderState(golem, state, partialTick);
        state.attackTicksRemaining = golem.getAttackAnimationTick() > 0.0F ? golem.getAttackAnimationTick() - partialTick : 0.0F;
        state.offerFlowerTick = golem.getOfferFlowerTick();
        state.crackiness = golem.getCrackiness();
    }

    @Override
    protected void setupRotations(IronGolemRenderState state, PoseStack stack, float bodyRot, float scale) {
        super.setupRotations(state, stack, bodyRot, scale);
        if (state.walkAnimationSpeed >= 0.01F) {
            float f1 = state.walkAnimationPos + 6.0F;
            float f2 = (Math.abs(f1 % 13.0F - 6.5F) - 3.25F) / 3.25F;
            stack.mulPose(Axis.ZP.rotationDegrees(6.5F * f2));
        }
    }
}
