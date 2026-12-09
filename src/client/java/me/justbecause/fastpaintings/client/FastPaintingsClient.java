package me.justbecause.fastpaintings.client;

import me.justbecause.fastpaintings.block.entity.PaintingBlockEntity;
import me.justbecause.fastpaintings.client.render.PaintingBlockRenderState;
import me.justbecause.fastpaintings.client.render.PaintingBlockRenderer;
import me.justbecause.fastpaintings.init.ModRegistry;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.core.Registry;

@Environment(EnvType.CLIENT)
public class FastPaintingsClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        Registry.register(
                BuiltInClientRegistries.BLOCK_ENTITY_RENDERER,
                ModRegistry.PAINTING_BLOCK_ID,
                (BlockEntityRendererProvider<PaintingBlockEntity, PaintingBlockRenderState>) PaintingBlockRenderer::new
        );

        if (net.fabricmc.loader.api.FabricLoader.getInstance().isModLoaded("distantdecorations")) {
            me.justbecause.fastpaintings.client.compat.distantdecorations.FastPaintingDistantDecorationRenderer.init();
        }
    }
}
