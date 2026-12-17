package com.izofar.takesapillage.client.model;

import com.izofar.takesapillage.client.renderer.state.LegionerRenderState;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.monster.illager.IllagerModel;
import net.minecraft.world.entity.HumanoidArm;

public class LegionerModel extends IllagerModel<LegionerRenderState> {

    private final ModelPart rightArm;
    private final ModelPart leftArm;

    public LegionerModel(ModelPart root) {
        super(root);
        this.leftArm = root.getChild("left_arm");
        this.rightArm = root.getChild("right_arm");
    }

    @Override
    public void setupAnim(LegionerRenderState state) {
        super.setupAnim(state);
        if (state.shieldArm == HumanoidArm.RIGHT) {
            this.poseRightArmShield();
        } else if (state.shieldArm == HumanoidArm.LEFT) {
            this.poseLeftArmShield();
        }
    }

    private void poseRightArmShield(){
        this.rightArm.xRot = this.rightArm.xRot * 0.5F - 0.9424779F;
        this.rightArm.yRot = (-(float)Math.PI / 6F);
    }

    private void poseLeftArmShield(){
        this.leftArm.xRot = this.leftArm.xRot * 0.5F - 0.9424779F;
        this.leftArm.yRot = ((float)Math.PI / 6F);
    }

}
