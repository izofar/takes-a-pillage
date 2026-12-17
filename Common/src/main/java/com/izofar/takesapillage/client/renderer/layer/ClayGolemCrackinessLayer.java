package com.izofar.takesapillage.client.renderer.layer;

import com.google.common.collect.ImmutableMap;
import com.izofar.takesapillage.TakesAPillage;
import com.izofar.takesapillage.client.model.ClayGolemModel;
import com.mojang.blaze3d.vertex.PoseStack;
import java.util.Map;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.entity.state.IronGolemRenderState;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.Crackiness;

public class ClayGolemCrackinessLayer extends RenderLayer<IronGolemRenderState, ClayGolemModel> {

    private static final Map<Crackiness.Level, Identifier> TEXTURES = ImmutableMap.of(
            Crackiness.Level.LOW, TakesAPillage.id("textures/entity/clay_golem/clay_golem_crackiness_low.png"),
            Crackiness.Level.MEDIUM, TakesAPillage.id("textures/entity/clay_golem/clay_golem_crackiness_medium.png"),
            Crackiness.Level.HIGH, TakesAPillage.id("textures/entity/clay_golem/clay_golem_crackiness_high.png"));

    public ClayGolemCrackinessLayer(RenderLayerParent<IronGolemRenderState, ClayGolemModel> layer) {
        super(layer);
    }

    @Override
    public void submit(PoseStack stack, SubmitNodeCollector collector, int packedLight, IronGolemRenderState state, float yRot, float xRot) {
        if (!state.isInvisible && state.crackiness != Crackiness.Level.NONE) {
            renderColoredCutoutModel(this.getParentModel(), TEXTURES.get(state.crackiness), stack, collector, packedLight, state, -1, 1);
        }
    }
}
