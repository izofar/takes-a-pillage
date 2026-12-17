package com.izofar.takesapillage.client.renderer;

import com.izofar.takesapillage.TakesAPillage;
import com.izofar.takesapillage.client.model.ModModelLayers;
import com.izofar.takesapillage.entity.Archer;
import net.minecraft.client.model.monster.illager.IllagerModel;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.IllagerRenderer;
import net.minecraft.client.renderer.entity.layers.ItemInHandLayer;
import net.minecraft.client.renderer.entity.state.IllagerRenderState;
import net.minecraft.resources.Identifier;

public class ArcherRenderer extends IllagerRenderer<Archer, IllagerRenderState> {

    private static final Identifier ARCHER = TakesAPillage.id("textures/entity/archer.png");

    public ArcherRenderer(EntityRendererProvider.Context context) {
        super(context, new IllagerModel<>(context.bakeLayer(ModModelLayers.ARCHER)), 0.5F);
        this.addLayer(new ItemInHandLayer<>(this));
        this.model.getHat().visible = true;
    }

    @Override
    public Identifier getTextureLocation(IllagerRenderState state) {
        return ARCHER;
    }

    @Override
    public IllagerRenderState createRenderState() {
        return new IllagerRenderState();
    }
}
