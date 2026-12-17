package com.izofar.takesapillage.client.renderer;

import com.izofar.takesapillage.TakesAPillage;
import com.izofar.takesapillage.client.model.ModModelLayers;
import com.izofar.takesapillage.client.model.SkirmisherModel;
import com.izofar.takesapillage.entity.Skirmisher;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.layers.CustomHeadLayer;
import net.minecraft.client.renderer.entity.layers.ItemInHandLayer;
import net.minecraft.client.renderer.entity.state.ArmedEntityRenderState;
import net.minecraft.client.renderer.entity.state.IllagerRenderState;
import net.minecraft.resources.Identifier;

/** The skirmisher has its own model, so it extracts the illager state itself rather than extending IllagerRenderer. */
public class SkirmisherRenderer extends MobRenderer<Skirmisher, IllagerRenderState, SkirmisherModel> {

    private static final Identifier SKIRMISHER = TakesAPillage.id("textures/entity/skirmisher.png");

    public SkirmisherRenderer(EntityRendererProvider.Context context) {
        super(context, new SkirmisherModel(context.bakeLayer(ModModelLayers.SKIRMISHER)), 0.5F);
        this.addLayer(new CustomHeadLayer<>(this, context.getModelSet(), context.getPlayerSkinRenderCache()));
        this.addLayer(new ItemInHandLayer<>(this));
    }

    @Override
    public Identifier getTextureLocation(IllagerRenderState state) {
        return SKIRMISHER;
    }

    @Override
    public IllagerRenderState createRenderState() {
        return new IllagerRenderState();
    }

    @Override
    public void extractRenderState(Skirmisher skirmisher, IllagerRenderState state, float partialTick) {
        super.extractRenderState(skirmisher, state, partialTick);
        ArmedEntityRenderState.extractArmedEntityRenderState(skirmisher, state, this.itemModelResolver, partialTick);
        state.isRiding = skirmisher.isPassenger();
        state.mainArm = skirmisher.getMainArm();
        state.armPose = skirmisher.getArmPose();
        state.ticksUsingItem = skirmisher.getTicksUsingItem(partialTick);
        state.attackAnim = skirmisher.getAttackAnim(partialTick);
        state.isAggressive = skirmisher.isAggressive();
    }

    @Override
    protected void scale(IllagerRenderState state, PoseStack stack) {
        stack.scale(0.9375F, 0.9375F, 0.9375F);
    }
}
