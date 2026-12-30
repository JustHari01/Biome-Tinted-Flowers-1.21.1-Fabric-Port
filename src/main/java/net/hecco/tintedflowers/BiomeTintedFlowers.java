package net.hecco.tintedflowers;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.ColorProviderRegistry;
import net.minecraft.block.Blocks;
import net.minecraft.client.color.world.BiomeColors;
import net.minecraft.world.biome.FoliageColors;

public class BiomeTintedFlowers implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ColorProviderRegistry.BLOCK.register(((state, world, pos, tintIndex) -> world != null && pos != null ? BiomeColors.getFoliageColor(world, pos) : FoliageColors.getDefaultColor()),
                Blocks.DANDELION, Blocks.POPPY, Blocks.BLUE_ORCHID, Blocks.ALLIUM, Blocks.AZURE_BLUET,
                Blocks.RED_TULIP, Blocks.ORANGE_TULIP, Blocks.WHITE_TULIP, Blocks.PINK_TULIP,
                Blocks.OXEYE_DAISY, Blocks.CORNFLOWER, Blocks.LILY_OF_THE_VALLEY,
                Blocks.SUNFLOWER, Blocks.LILAC, Blocks.ROSE_BUSH, Blocks.PEONY, Blocks.TORCHFLOWER,
                Blocks.POTTED_ALLIUM,
                Blocks.POTTED_AZURE_BLUET,
                Blocks.POTTED_BLUE_ORCHID,
                Blocks.POTTED_CORNFLOWER,
                Blocks.POTTED_DANDELION,
                Blocks.POTTED_LILY_OF_THE_VALLEY,
                Blocks.POTTED_ORANGE_TULIP,
                Blocks.POTTED_OXEYE_DAISY,
                Blocks.POTTED_PINK_TULIP,
                Blocks.POTTED_POPPY,
                Blocks.POTTED_RED_TULIP,
                Blocks.POTTED_TORCHFLOWER,
                Blocks.POTTED_WHITE_TULIP
        );
    }
}
