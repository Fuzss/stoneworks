package fuzs.stoneworks.common.init;

import net.minecraft.core.Holder;
import net.minecraft.world.item.Item;

public final class ModItems {
    public static final Holder.Reference<Item> SOUL_SANDSTONE = ModRegistry.REGISTRIES.registerBlockItem(ModBlocks.SOUL_SANDSTONE);
    public static final Holder.Reference<Item> BLUE_NETHER_BRICKS = ModRegistry.REGISTRIES.registerBlockItem(ModBlocks.BLUE_NETHER_BRICKS);

    private ModItems() {
        // NO-OP
    }

    public static void bootstrap() {
        // NO-OP
    }
}
