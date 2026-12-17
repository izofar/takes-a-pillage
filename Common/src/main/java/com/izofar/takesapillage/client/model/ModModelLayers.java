package com.izofar.takesapillage.client.model;

import com.izofar.takesapillage.TakesAPillage;
import net.minecraft.client.model.monster.illager.IllagerModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.builders.LayerDefinition;

import java.util.function.BiConsumer;
import java.util.function.Supplier;

/**
 * Model layers for every mob in the mod. Baking our own layers, rather than borrowing the vanilla pillager and evoker
 * ones, keeps model-replacing resource packs (Entity Model Features, Fresh Animations) from applying vanilla illager
 * models to these mobs, and lets packs target each mob by its own layer name.
 */
public final class ModModelLayers {

    public static final ModelLayerLocation ARCHER = layer("archer");
    public static final ModelLayerLocation CLAY_GOLEM = layer("clay_golem");
    public static final ModelLayerLocation LEGIONER = layer("legioner");
    public static final ModelLayerLocation SKIRMISHER = layer("skirmisher");

    private ModModelLayers() {}

    public static void registerLayerDefinitions(BiConsumer<ModelLayerLocation, Supplier<LayerDefinition>> registrar) {
        registrar.accept(ARCHER, IllagerModel::createBodyLayer);
        registrar.accept(CLAY_GOLEM, ClayGolemModel::createBodyLayer);
        registrar.accept(LEGIONER, IllagerModel::createBodyLayer);
        registrar.accept(SKIRMISHER, SkirmisherModel::createBodyLayer);
    }

    private static ModelLayerLocation layer(String name) {
        return new ModelLayerLocation(TakesAPillage.id(name), "main");
    }
}
