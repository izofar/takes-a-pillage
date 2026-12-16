package com.izofar.takesapillage.client.renderer.layer;

import com.google.common.collect.ImmutableMap;
import com.izofar.takesapillage.TakesAPillage;
import com.izofar.takesapillage.client.model.ClayGolemModel;
import com.izofar.takesapillage.entity.ClayGolem;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Crackiness;

import java.util.Map;

public class ClayGolemCrackinessLayer extends RenderLayer<ClayGolem, ClayGolemModel> {

    private static final Map<Crackiness.Level, ResourceLocation> resourceLocations = ImmutableMap.of(Crackiness.Level.LOW, TakesAPillage.id("textures/entity/clay_golem/clay_golem_crackiness_low.png"), Crackiness.Level.MEDIUM, TakesAPillage.id("textures/entity/clay_golem/clay_golem_crackiness_medium.png"), Crackiness.Level.HIGH, TakesAPillage.id("textures/entity/clay_golem/clay_golem_crackiness_high.png"));

    public ClayGolemCrackinessLayer(RenderLayerParent<ClayGolem, ClayGolemModel> layer) { super(layer); }

    public void render(PoseStack stack, MultiBufferSource buffersource, int i, ClayGolem entity, float f0, float f1, float f2, float f3, float f4, float f5) {
        if (!entity.isInvisible()) {
            Crackiness.Level claygolem$crackiness = entity.getCrackiness();
            if (claygolem$crackiness != Crackiness.Level.NONE) {
                ResourceLocation resourcelocation = resourceLocations.get(claygolem$crackiness);
                renderColoredCutoutModel(this.getParentModel(), resourcelocation, stack, buffersource, i, entity, -1);
            }
        }
    }
}
