package com.izofar.takesapillage.forge;

import com.izofar.takesapillage.TakesAPillage;
import com.izofar.takesapillage.forge.client.TakesAPillageForgeClient;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.event.brewing.BrewingRecipeRegisterEvent;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.fml.loading.FMLEnvironment;

@Mod(TakesAPillage.MODID)
public class TakesAPillageForge {

    public TakesAPillageForge(FMLJavaModLoadingContext context) {
        IEventBus modEventBus = context.getModEventBus();
        TakesAPillage.init();
        ForgePlatform.registerAll(modEventBus);
        modEventBus.addListener((FMLCommonSetupEvent event) -> event.enqueueWork(TakesAPillage::commonSetup));
        modEventBus.addListener((EntityAttributeCreationEvent event) -> TakesAPillage.onEntityAttributeCreation(event::put));
        modEventBus.addListener((BuildCreativeModeTabContentsEvent event) -> TakesAPillage.addCreativeTabItems(event.getTabKey(), event::accept));
        MinecraftForge.EVENT_BUS.addListener((BrewingRecipeRegisterEvent event) -> TakesAPillage.registerBrewingRecipes(event.getBuilder()));
        if (FMLEnvironment.dist.isClient()) {
            TakesAPillageForgeClient.init(context, modEventBus);
        }
    }
}
