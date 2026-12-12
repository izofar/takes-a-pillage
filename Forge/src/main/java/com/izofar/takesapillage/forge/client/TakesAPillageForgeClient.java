package com.izofar.takesapillage.forge.client;

import com.izofar.takesapillage.client.TakesAPillageClient;
import com.izofar.takesapillage.client.gui.ConfigScreen;
import com.izofar.takesapillage.client.model.ModModelLayers;
import net.minecraftforge.client.ConfigScreenHandler;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

public final class TakesAPillageForgeClient {

    private TakesAPillageForgeClient() {}

    public static void init(FMLJavaModLoadingContext context, IEventBus modEventBus) {
        context.registerExtensionPoint(ConfigScreenHandler.ConfigScreenFactory.class, () -> new ConfigScreenHandler.ConfigScreenFactory((minecraft, parent) -> new ConfigScreen(parent)));
        modEventBus.addListener((EntityRenderersEvent.RegisterLayerDefinitions event) -> ModModelLayers.registerLayerDefinitions(event::registerLayerDefinition));
        modEventBus.addListener((EntityRenderersEvent.RegisterRenderers event) -> TakesAPillageClient.registerEntityRenderers(event::registerEntityRenderer));
        modEventBus.addListener((FMLClientSetupEvent event) -> event.enqueueWork(TakesAPillageClient::registerItemProperties));
    }
}
