package com.izofar.takesapillage.client.renderer;

import com.izofar.takesapillage.TakesAPillage;
import com.izofar.takesapillage.client.model.LegionerModel;
import com.izofar.takesapillage.client.model.ModModelLayers;
import com.izofar.takesapillage.client.renderer.state.LegionerRenderState;
import com.izofar.takesapillage.entity.Legioner;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.IllagerRenderer;
import net.minecraft.client.renderer.entity.layers.ItemInHandLayer;
import net.minecraft.resources.Identifier;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.HumanoidArm;

public class LegionerRenderer extends IllagerRenderer<Legioner, LegionerRenderState> {

    private static final Identifier LEGIONER = TakesAPillage.id("textures/entity/legioner.png");

    public LegionerRenderer(EntityRendererProvider.Context context) {
        super(context, new LegionerModel(context.bakeLayer(ModModelLayers.LEGIONER)), 0.5F);
        this.addLayer(new ItemInHandLayer<>(this));
        this.model.getHat().visible = true;
    }

    @Override
    public Identifier getTextureLocation(LegionerRenderState state) {
        return LEGIONER;
    }

    @Override
    public LegionerRenderState createRenderState() {
        return new LegionerRenderState();
    }

    @Override
    public void extractRenderState(Legioner legioner, LegionerRenderState state, float partialTick) {
        super.extractRenderState(legioner, state, partialTick);
        InteractionHand shieldHand = legioner.isAlive() ? legioner.getShieldHand() : null;
        if (shieldHand == null) {
            state.shieldArm = null;
        } else {
            boolean rightHanded = legioner.getMainArm() == HumanoidArm.RIGHT;
            state.shieldArm = (shieldHand == InteractionHand.MAIN_HAND) == rightHanded ? HumanoidArm.RIGHT : HumanoidArm.LEFT;
        }
    }
}
