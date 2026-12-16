package com.izofar.takesapillage.neoforge;

import com.izofar.takesapillage.TakesAPillage;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.event.brewing.RegisterBrewingRecipesEvent;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;

@Mod(TakesAPillage.MODID)
public class TakesAPillageNeoForge {

    public TakesAPillageNeoForge(IEventBus modEventBus) {
        TakesAPillage.init();
        NeoForgePlatform.registerAll(modEventBus);
        modEventBus.addListener((FMLCommonSetupEvent event) -> event.enqueueWork(TakesAPillage::commonSetup));
        modEventBus.addListener((EntityAttributeCreationEvent event) -> TakesAPillage.onEntityAttributeCreation(event::put));
        modEventBus.addListener((BuildCreativeModeTabContentsEvent event) -> TakesAPillage.addCreativeTabItems(event.getTabKey(), event::accept));
        NeoForge.EVENT_BUS.addListener((RegisterBrewingRecipesEvent event) -> TakesAPillage.registerBrewingRecipes(event.getBuilder()));
    }
}
