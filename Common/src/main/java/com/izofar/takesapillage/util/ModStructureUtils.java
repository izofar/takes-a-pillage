package com.izofar.takesapillage.util;

import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.LevelHeightAccessor;
import net.minecraft.world.level.NoiseColumn;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.structure.Structure;

public abstract class ModStructureUtils {

    /**
     * Whether the terrain around the structure's chunk is level enough to build on. Samples the centre of the chunks on
     * a grid {@code chunkSearchRadius} chunks out (the centre, edges and corners), and rejects the spot if the surface
     * heights differ by {@code maxTerrainHeightVariation} or more, if any surface lies below {@code minSurfaceY}, or,
     * when {@code requireDryLand}, if any surface is a fluid.
     * <p>
     * The surface is the top block that {@code surface} counts, so a structure placed on the ocean floor measures the
     * floor rather than the water. Every sample builds a noise column, the costly part of the check, so each point is
     * sampled once and its surface found in that same column.
     */
    public static boolean isLevelGround(Structure.GenerationContext context, int chunkSearchRadius, int maxTerrainHeightVariation, Heightmap.Types surface, boolean requireDryLand, int minSurfaceY) {
        ChunkPos center = context.chunkPos();
        LevelHeightAccessor heightAccessor = context.heightAccessor();
        // A radius of 0 samples the centre only; stepping by 0 would never leave the loop.
        int step = Math.max(chunkSearchRadius, 1);
        int maxTerrainHeight = Integer.MIN_VALUE;
        int minTerrainHeight = Integer.MAX_VALUE;
        for (int chunkX = center.x - chunkSearchRadius; chunkX <= center.x + chunkSearchRadius; chunkX += step) {
            for (int chunkZ = center.z - chunkSearchRadius; chunkZ <= center.z + chunkSearchRadius; chunkZ += step) {
                ChunkPos sample = new ChunkPos(chunkX, chunkZ);
                NoiseColumn column = context.chunkGenerator().getBaseColumn(sample.getMiddleBlockX(), sample.getMiddleBlockZ(), heightAccessor, context.randomState());
                int surfaceY = getSurfaceY(column, heightAccessor, surface);
                if (surfaceY < heightAccessor.getMinBuildHeight() || surfaceY < minSurfaceY || (requireDryLand && !column.getBlock(surfaceY).getFluidState().isEmpty())) {
                    return false;
                }
                maxTerrainHeight = Math.max(maxTerrainHeight, surfaceY);
                minTerrainHeight = Math.min(minTerrainHeight, surfaceY);
                if (maxTerrainHeight - minTerrainHeight >= maxTerrainHeightVariation) {
                    return false;
                }
            }
        }
        return true;
    }

    /** The highest block of the column that the heightmap counts, or below the world if there is none. */
    private static int getSurfaceY(NoiseColumn column, LevelHeightAccessor heightAccessor, Heightmap.Types surface) {
        for (int y = heightAccessor.getMaxBuildHeight() - 1; y >= heightAccessor.getMinBuildHeight(); y--) {
            if (surface.isOpaque().test(column.getBlock(y))) {
                return y;
            }
        }
        return heightAccessor.getMinBuildHeight() - 1;
    }
}
