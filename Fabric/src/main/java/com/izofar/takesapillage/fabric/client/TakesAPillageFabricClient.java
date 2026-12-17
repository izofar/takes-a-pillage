package com.izofar.takesapillage.fabric.client;

import com.izofar.takesapillage.client.TakesAPillageClient;
import com.izofar.takesapillage.client.model.ModModelLayers;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.BlockRenderLayerMap;
import net.fabricmc.fabric.api.client.rendering.v1.EntityModelLayerRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.minecraft.client.renderer.chunk.ChunkSectionLayer;

public class TakesAPillageFabricClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        ModModelLayers.registerLayerDefinitions((layer, definition) -> EntityModelLayerRegistry.registerModelLayer(layer, definition::get));
        TakesAPillageClient.registerEntityRenderers(EntityRendererRegistry::register);
        TakesAPillageClient.cutoutBlocks().forEach(block -> BlockRenderLayerMap.putBlock(block, ChunkSectionLayer.CUTOUT));
    }
}
