package fuzs.stoneworks.common.init;

import net.minecraft.core.Holder;
import net.minecraft.world.item.Item;

public final class ModItems {
    public static final Holder.Reference<Item> BLUE_NETHER_BRICK_TILES = ModRegistry.REGISTRIES.registerBlockItem(
            ModBlocks.BLUE_NETHER_BRICK_TILES);
    public static final Holder.Reference<Item> RAW_PURPUR = ModRegistry.REGISTRIES.registerBlockItem(ModBlocks.RAW_PURPUR);
    public static final Holder.Reference<Item> RAW_DARK_PRISMARINE = ModRegistry.REGISTRIES.registerBlockItem(ModBlocks.RAW_DARK_PRISMARINE);
    public static final Holder.Reference<Item> SOUL_SANDSTONE = ModRegistry.REGISTRIES.registerBlockItem(ModBlocks.SOUL_SANDSTONE);

    private ModItems() {
        // NO-OP
    }

    public static void bootstrap() {
        // NO-OP
    }
}
