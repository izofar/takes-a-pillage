package com.izofar.takesapillage.fabric;

import com.izofar.takesapillage.TakesAPillage;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.fabricmc.fabric.api.registry.FabricBrewingRecipeRegistryBuilder;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.world.item.CreativeModeTabs;

public class TakesAPillageFabric implements ModInitializer {

    @Override
    public void onInitialize() {
        TakesAPillage.init();
        TakesAPillage.onEntityAttributeCreation(FabricDefaultAttributeRegistry::register);
        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.SPAWN_EGGS).register(entries -> TakesAPillage.addCreativeTabItems(CreativeModeTabs.SPAWN_EGGS, entries::accept));
        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.TOOLS_AND_UTILITIES).register(entries -> TakesAPillage.addCreativeTabItems(CreativeModeTabs.TOOLS_AND_UTILITIES, entries::accept));
        FabricBrewingRecipeRegistryBuilder.BUILD.register(TakesAPillage::registerBrewingRecipes);
        TakesAPillage.commonSetup();
    }
}
