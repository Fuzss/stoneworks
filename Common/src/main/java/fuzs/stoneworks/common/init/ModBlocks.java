package fuzs.stoneworks.common.init;

import net.minecraft.core.Holder;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;

// TODO should we do this for the other custom base blocks (dark prismarine + purpur) and fully omit the raw type?
public final class ModBlocks {
    public static final Holder.Reference<Block> SOUL_SANDSTONE = ModRegistry.REGISTRIES.registerBlock("soul_sandstone",
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.SANDSTONE));
    public static final Holder.Reference<Block> BLUE_NETHER_BRICKS = ModRegistry.REGISTRIES.registerBlock(
            "blue_nether_bricks",
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.RED_NETHER_BRICKS));

    private ModBlocks() {
        // NO-OP
    }

    public static void bootstrap() {
        // NO-OP
    }
}
