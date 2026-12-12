package com.izofar.takesapillage.init;

import com.izofar.takesapillage.world.structure.PillagerStructure;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.levelgen.structure.StructureType;

public abstract class ModStructures {

    public static final Holder<StructureType<PillagerStructure>> PILLAGER_STRUCTURE = ModRegistry.register(Registries.STRUCTURE_TYPE, "pillager_structure", () -> () -> PillagerStructure.CODEC);

    public static void register() {}
}
