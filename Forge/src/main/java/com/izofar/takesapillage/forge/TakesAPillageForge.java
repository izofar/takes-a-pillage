package com.izofar.takesapillage.forge;

import com.izofar.takesapillage.TakesAPillage;
import com.izofar.takesapillage.forge.client.TakesAPillageForgeClient;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.event.brewing.BrewingRecipeRegisterEvent;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.eventbus.api.bus.BusGroup;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.fml.loading.FMLEnvironment;

@Mod(TakesAPillage.MODID)
public class TakesAPillageForge {

    public TakesAPillageForge(FMLJavaModLoadingContext context) {
        BusGroup modBusGroup = context.getModBusGroup();
        TakesAPillage.init();
        ForgePlatform.registerAll(modBusGroup);
        FMLCommonSetupEvent.getBus(modBusGroup).addListener(event -> event.enqueueWork(TakesAPillage::commonSetup));
        EntityAttributeCreationEvent.BUS.addListener(event -> TakesAPillage.onEntityAttributeCreation(event::put));
        BuildCreativeModeTabContentsEvent.BUS.addListener(event -> TakesAPillage.addCreativeTabItems(event.getTabKey(), event::accept));
        BrewingRecipeRegisterEvent.BUS.addListener(event -> TakesAPillage.registerBrewingRecipes(event.getBuilder()));
        if (FMLEnvironment.dist.isClient()) {
            TakesAPillageForgeClient.init(context);
        }
    }
}
