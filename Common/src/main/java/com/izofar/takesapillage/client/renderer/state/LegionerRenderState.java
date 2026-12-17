package com.izofar.takesapillage.client.renderer.state;

import net.minecraft.client.renderer.entity.state.IllagerRenderState;
import net.minecraft.world.entity.HumanoidArm;
import org.jetbrains.annotations.Nullable;

public class LegionerRenderState extends IllagerRenderState {
    /** The arm raising the shield, or {@code null} while the legioner is not blocking. */
    @Nullable
    public HumanoidArm shieldArm;
}
