package fuzs.stoneworks.common.data.client;

import com.google.common.collect.ImmutableMap;
import fuzs.puzzleslib.common.api.client.data.v3.language.AbstractLanguageProvider;
import fuzs.puzzleslib.common.api.data.v3.core.DataProviderContext;
import fuzs.puzzleslib.common.api.init.v4.family.BlockSetFamily;
import fuzs.puzzleslib.common.api.init.v4.family.BlockSetVariant;
import fuzs.stoneworks.common.Stoneworks;
import fuzs.stoneworks.common.init.ModBlockFamilies;
import fuzs.stoneworks.common.init.ModBlockVariants;
import fuzs.stoneworks.common.init.ModBlocks;
import fuzs.stoneworks.common.init.ModRegistry;
import net.minecraft.core.Holder;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;

import java.util.Map;
import java.util.function.UnaryOperator;

public class ModLanguageProvider extends AbstractLanguageProvider {
    public static final Map<BlockSetVariant, UnaryOperator<String>> VARIANT_BLOCK_NAMES = ImmutableMap.<BlockSetVariant, UnaryOperator<String>>builder()
            .putAll(AbstractLanguageProvider.VARIANT_BLOCK_NAMES)
            .put(ModBlockVariants.MOSSY_COBBLED, (String name) -> "Mossy Cobbled " + name)
            .put(ModBlockVariants.MOSSY_BRICKS, (String name) -> "Mossy " + name + " Bricks")
            .put(ModBlockVariants.CRACKED_BRICKS, (String name) -> "Cracked " + name + " Bricks")
            .put(ModBlockVariants.CRACKED_TILES, (String name) -> "Cracked " + name + " Tiles")
            .put(ModBlockVariants.SHINGLES, (String name) -> name + " Shingles")
            .put(ModBlockVariants.PAVERS, (String name) -> name + " Pavers")
            .put(ModBlockVariants.PLATES, (String name) -> name + " Plates")
            .build();
    public static final Map<BlockSetVariant, UnaryOperator<String>> VARIANT_SHAPE_NAMES = ImmutableMap.<BlockSetVariant, UnaryOperator<String>>builder()
            .put(ModBlockVariants.REGULAR, UnaryOperator.identity())
            .put(ModBlockVariants.COBBLED, (String name) -> "Cobbled " + name)
            .put(ModBlockVariants.MOSSY_COBBLED, (String name) -> "Mossy Cobbled " + name)
            .put(ModBlockVariants.BRICKS, (String name) -> name + " Brick")
            .put(ModBlockVariants.MOSSY_BRICKS, (String name) -> "Mossy " + name + " Brick")
            .put(ModBlockVariants.POLISHED, (String name) -> "Polished " + name)
            .put(ModBlockVariants.TILES, (String name) -> name + " Tile")
            .put(ModBlockVariants.SHINGLES, (String name) -> name + " Shingle")
            .put(ModBlockVariants.PAVERS, (String name) -> name + " Paver")
            .put(ModBlockVariants.PLATES, (String name) -> name + " Plate")
            .build();
    public static final Map<Block, String> BLOCK_NAME_OVERRIDES = ImmutableMap.<Block, String>builder()
            .put(Blocks.COBBLESTONE, "Cobblestone")
            .put(Blocks.MOSSY_COBBLESTONE, "Mossy Cobblestone")
            .put(Blocks.POLISHED_BLACKSTONE_BRICKS, "Polished Blackstone Brick")
            .put(Blocks.SMOOTH_STONE, "Smooth Stone")
            .put(Blocks.SMOOTH_BASALT, "Smooth Basalt")
            .put(Blocks.CUT_SANDSTONE, "Cut Sandstone")
            .put(Blocks.CUT_RED_SANDSTONE, "Cut Red Sandstone")
            .put(Blocks.PRISMARINE_BRICKS, "Prismarine Brick")
            .put(Blocks.PURPUR_BLOCK, "Purpur Block")
            .put(Blocks.DARK_PRISMARINE, "Dark Prismarine")
            .put(Blocks.DRIPSTONE_BLOCK, "Dripstone Block")
            .put(Blocks.QUARTZ_BLOCK, "Quartz Block")
            .put(ModBlocks.RAW_PURPUR.value(), "Raw Purpur")
            .put(ModBlocks.RAW_DARK_PRISMARINE.value(), "Raw Dark Prismarine")
            .put(ModBlocks.BLUE_NETHER_BRICK_TILES.value(), "Blue Nether Brick")
            .build();

    public ModLanguageProvider(DataProviderContext context) {
        super(context);
    }

    @Override
    public void addTranslations() {
        this.addCreativeModeTab(ModRegistry.CREATIVE_MODE_TAB, Stoneworks.MOD_NAME);
        this.addBlock(ModBlocks.BLUE_NETHER_BRICK_TILES, "Blue Nether Bricks");
        this.addBlock(ModBlocks.RAW_PURPUR, "Raw Purpur");
        this.addBlock(ModBlocks.RAW_DARK_PRISMARINE, "Raw Dark Prismarine");
        this.addBlock(ModBlocks.SOUL_SANDSTONE, "Soul Sandstone");
        this.generateFor(ModBlockFamilies.STONE, "Stone");
        this.generateFor(ModBlockFamilies.ANDESITE, "Andesite");
        this.generateFor(ModBlockFamilies.GRANITE, "Granite");
        this.generateFor(ModBlockFamilies.DIORITE, "Diorite");
        this.generateFor(ModBlockFamilies.DEEPSLATE, "Deepslate");
        this.generateFor(ModBlockFamilies.CALCITE, "Calcite");
        this.generateFor(ModBlockFamilies.TUFF, "Tuff");
        this.generateFor(ModBlockFamilies.BASALT, "Basalt");
        this.generateFor(ModBlockFamilies.BLACKSTONE, "Blackstone");
        this.generateFor(ModBlockFamilies.NETHERRACK, "Netherrack");
        this.generateFor(ModBlockFamilies.NETHER_BRICK, "Nether Brick");
        this.generateFor(ModBlockFamilies.RED_NETHER_BRICK, "Red Nether Brick");
        this.generateFor(ModBlockFamilies.BLUE_NETHER_BRICK, "Blue Nether Brick");
        this.generateFor(ModBlockFamilies.END_STONE, "End Stone");
        this.generateFor(ModBlockFamilies.PURPUR, "Purpur");
        this.generateFor(ModBlockFamilies.PRISMARINE, "Prismarine");
        this.generateFor(ModBlockFamilies.DARK_PRISMARINE, "Dark Prismarine");
        this.generateFor(ModBlockFamilies.SANDSTONE, "Sandstone");
        this.generateFor(ModBlockFamilies.RED_SANDSTONE, "Red Sandstone");
        this.generateFor(ModBlockFamilies.SOUL_SANDSTONE, "Soul Sandstone");
        this.generateFor(ModBlockFamilies.QUARTZ, "Quartz");
        this.generateFor(ModBlockFamilies.DRIPSTONE, "Dripstone");
        this.generateFor(ModBlockFamilies.SULFUR, "Sulfur");
        this.generateFor(ModBlockFamilies.CINNABAR, "Cinnabar");
        this.generateFor(ModBlockFamilies.OBSIDIAN, "Obsidian");
    }

    @Override
    public void generateFor(BlockSetFamily blockSetFamily, String baseName) {
        this.generateFor(this::add, blockSetFamily.getGeneratedBlockVariants(), VARIANT_BLOCK_NAMES, baseName);
        this.generateFor(this::add, blockSetFamily.getGeneratedItemVariants(), VARIANT_ITEM_NAMES, baseName);
        this.generateFor(this::add, blockSetFamily.getGeneratedEntityVariants(), VARIANT_ENTITY_NAMES, baseName);
        blockSetFamily.getAllBlockVariants().forEach((BlockSetVariant variant, Holder.Reference<Block> holder) -> {
            BlockSetFamily childFamily = ModBlockFamilies.getChildFamily(blockSetFamily, variant);
            if (childFamily != null) {
                String childName = BLOCK_NAME_OVERRIDES.getOrDefault(holder.value(),
                        VARIANT_SHAPE_NAMES.get(variant).apply(baseName));
                this.generateFor(this::add, childFamily.getGeneratedBlockVariants(), VARIANT_BLOCK_NAMES, childName);
            }
        });
    }
}
