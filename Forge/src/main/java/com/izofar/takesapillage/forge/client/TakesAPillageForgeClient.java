package com.izofar.takesapillage.forge.client;

import com.izofar.takesapillage.client.TakesAPillageClient;
import com.izofar.takesapillage.client.gui.ConfigScreen;
import com.izofar.takesapillage.client.model.ModModelLayers;
import net.minecraftforge.client.ConfigScreenHandler;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

public final class TakesAPillageForgeClient {

    private TakesAPillageForgeClient() {}

    public static void init(FMLJavaModLoadingContext context) {
        context.registerExtensionPoint(ConfigScreenHandler.ConfigScreenFactory.class, () -> new ConfigScreenHandler.ConfigScreenFactory((minecraft, parent) -> new ConfigScreen(parent)));
        EntityRenderersEvent.RegisterLayerDefinitions.BUS.addListener(event -> ModModelLayers.registerLayerDefinitions(event::registerLayerDefinition));
        EntityRenderersEvent.RegisterRenderers.BUS.addListener(event -> TakesAPillageClient.registerEntityRenderers(event::registerEntityRenderer));
    }
}
