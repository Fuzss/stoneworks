package fuzs.stoneworks.common.init;

import net.minecraft.core.Holder;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;

public final class ModBlocks {
    public static final Holder.Reference<Block> BLUE_NETHER_BRICK_TILES = ModRegistry.REGISTRIES.registerBlock(
            "blue_nether_brick_tiles",
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.RED_NETHER_BRICKS).mapColor(MapColor.WARPED_WART_BLOCK));
    public static final Holder.Reference<Block> RAW_PURPUR = ModRegistry.REGISTRIES.registerBlock("raw_purpur",
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.PURPUR_BLOCK));
    public static final Holder.Reference<Block> RAW_DARK_PRISMARINE = ModRegistry.REGISTRIES.registerBlock(
            "raw_dark_prismarine",
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.DARK_PRISMARINE));
    public static final Holder.Reference<Block> SOUL_SANDSTONE = ModRegistry.REGISTRIES.registerBlock("soul_sandstone",
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.SANDSTONE).mapColor(MapColor.COLOR_BROWN));

    private ModBlocks() {
        // NO-OP
    }

    public static void bootstrap() {
        // NO-OP
    }
}
