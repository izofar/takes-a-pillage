package com.izofar.takesapillage.init;

import com.izofar.takesapillage.block.StaleWartBlock;
import net.minecraft.core.Holder;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;

public abstract class ModBlocks {

    public static final Holder<Block> STALE_WART = ModRegistry.block("stale_wart", StaleWartBlock::new, () -> Block.Properties.of().mapColor(MapColor.TERRACOTTA_BROWN).noCollision().instabreak().sound(SoundType.NETHER_WART).pushReaction(PushReaction.DESTROY));

    public static void register() {}
}
