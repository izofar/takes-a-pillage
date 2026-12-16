package com.izofar.takesapillage.neoforge.client;

import com.izofar.takesapillage.TakesAPillage;
import com.izofar.takesapillage.client.TakesAPillageClient;
import com.izofar.takesapillage.client.gui.ConfigScreen;
import com.izofar.takesapillage.client.model.ModModelLayers;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;

@Mod(value = TakesAPillage.MODID, dist = Dist.CLIENT)
public class TakesAPillageNeoForgeClient {

    public TakesAPillageNeoForgeClient(IEventBus modEventBus, ModContainer container) {
        container.registerExtensionPoint(IConfigScreenFactory.class, (modContainer, parent) -> new ConfigScreen(parent));
        modEventBus.addListener((EntityRenderersEvent.RegisterLayerDefinitions event) -> ModModelLayers.registerLayerDefinitions(event::registerLayerDefinition));
        modEventBus.addListener((EntityRenderersEvent.RegisterRenderers event) -> TakesAPillageClient.registerEntityRenderers(event::registerEntityRenderer));
        modEventBus.addListener((FMLClientSetupEvent event) -> event.enqueueWork(TakesAPillageClient::registerItemProperties));
    }
}
