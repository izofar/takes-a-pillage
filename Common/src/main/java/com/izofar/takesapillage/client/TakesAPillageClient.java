package com.izofar.takesapillage.client;

import com.izofar.takesapillage.client.renderer.ArcherRenderer;
import com.izofar.takesapillage.client.renderer.ClayGolemRenderer;
import com.izofar.takesapillage.client.renderer.LegionerRenderer;
import com.izofar.takesapillage.client.renderer.SkirmisherRenderer;
import com.izofar.takesapillage.init.ModBlocks;
import com.izofar.takesapillage.init.ModEntityTypes;
import java.util.List;
import com.izofar.takesapillage.init.ModItems;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.item.ItemProperties;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.block.Block;

/**
 * Loader-independent client entry point. Each loader module calls these hooks from its own client events.
 */
public final class TakesAPillageClient {

    private TakesAPillageClient() {}

    public static void registerEntityRenderers(EntityRendererRegistrar registrar) {
        registrar.register(ModEntityTypes.CLAY_GOLEM.value(), ClayGolemRenderer::new);
        registrar.register(ModEntityTypes.ARCHER.value(), ArcherRenderer::new);
        registrar.register(ModEntityTypes.SKIRMISHER.value(), SkirmisherRenderer::new);
        registrar.register(ModEntityTypes.LEGIONER.value(), LegionerRenderer::new);
    }

    /** Must run on the main thread after items are registered. */
    public static void registerItemProperties() {
        ItemProperties.register(ModItems.RAVAGER_HORN.value(), ResourceLocation.withDefaultNamespace("tooting"), (stack, level, entity, seed) -> entity != null && entity.isUsingItem() && entity.getUseItem() == stack ? 1.0F : 0.0F);
    }

    /** Blocks drawn with the cutout render type. Forge reads this from the block models' render_type instead. */
    public static List<Block> cutoutBlocks() {
        return List.of(ModBlocks.STALE_WART.value());
    }

    public interface EntityRendererRegistrar {
        <T extends Entity> void register(EntityType<? extends T> entityType, EntityRendererProvider<T> provider);
    }
}
