package fuzs.stoneworks.common.data.client;

import com.google.common.collect.ImmutableMap;
import fuzs.puzzleslib.common.api.client.data.v3.models.AbstractModelProvider;
import fuzs.puzzleslib.common.api.client.data.v3.models.ModelLocationHelper;
import fuzs.puzzleslib.common.api.data.v3.core.DataProviderContext;
import fuzs.puzzleslib.common.api.init.v3.family.BlockSetFamily;
import fuzs.puzzleslib.common.api.init.v3.family.BlockSetVariant;
import fuzs.stoneworks.common.init.ModBlockFamilies;
import fuzs.stoneworks.common.init.ModBlockVariants;
import fuzs.stoneworks.common.init.ModBlocks;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.client.data.models.model.TextureMapping;
import net.minecraft.client.data.models.model.TextureSlot;
import net.minecraft.client.data.models.model.TexturedModel;
import net.minecraft.core.Holder;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;

import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.function.BiConsumer;

public class ModModelProvider extends AbstractModelProvider {
    private static final TexturedModel BASALT_COLUMN = TexturedModel.COLUMN.get(Blocks.BASALT)
            .updateTextures((TextureMapping mapping) -> {
                mapping.put(TextureSlot.WALL, mapping.get(TextureSlot.SIDE));
            });
    private static final TexturedModel QUARTZ_COLUMN = TexturedModel.COLUMN.get(Blocks.QUARTZ_BLOCK)
            .updateTextures((TextureMapping mapping) -> {
                mapping.put(TextureSlot.WALL, mapping.get(TextureSlot.SIDE));
            });
    private static final TexturedModel CUT_SANDSTONE_COLUMN = createSandstoneColumn(Blocks.CUT_SANDSTONE,
            Blocks.SANDSTONE);
    private static final TexturedModel CUT_RED_SANDSTONE_COLUMN = createSandstoneColumn(Blocks.CUT_RED_SANDSTONE,
            Blocks.RED_SANDSTONE);
    private static final TexturedModel SOUL_SANDSTONE = TexturedModel.TOP_BOTTOM_WITH_WALL.get(ModBlocks.SOUL_SANDSTONE.value());
    private static final TexturedModel POLISHED_SOUL_SANDSTONE_COLUMN = createSandstoneColumn(ModBlockFamilies.SOUL_SANDSTONE.getBlock(
            ModBlockVariants.POLISHED).value(), ModBlocks.SOUL_SANDSTONE.value());
    private static final TexturedModel CHISELED_SOUL_SANDSTONE_COLUMN = createSandstoneColumn(ModBlockFamilies.SOUL_SANDSTONE.getBlock(
            ModBlockVariants.CHISELED).value(), ModBlocks.SOUL_SANDSTONE.value());
    private static final Set<BlockSetFamily> CHISELED_MOTIF_FAMILIES = Set.of(ModBlockFamilies.DIORITE,
            ModBlockFamilies.CALCITE,
            ModBlockFamilies.PRISMARINE,
            ModBlockFamilies.DARK_PRISMARINE);

    public ModModelProvider(DataProviderContext context) {
        super(context);
    }

    private static TexturedModel createSandstoneColumn(Block block, Block baseBlock) {
        return TexturedModel.COLUMN.get(baseBlock).updateTextures((TextureMapping mapping) -> {
            mapping.put(TextureSlot.SIDE, ModelLocationHelper.getBlockTexture(block));
            mapping.put(TextureSlot.WALL, mapping.get(TextureSlot.SIDE));
        });
    }

    @Override
    public void addBlockModels(BlockModelGenerators generators) {
        BlockModelGenerators.TEXTURED_MODELS.put(Blocks.BASALT, BASALT_COLUMN);
        BlockModelGenerators.TEXTURED_MODELS.put(Blocks.QUARTZ_BLOCK, QUARTZ_COLUMN);
        BlockModelGenerators.TEXTURED_MODELS.put(Blocks.CUT_SANDSTONE, CUT_SANDSTONE_COLUMN);
        BlockModelGenerators.TEXTURED_MODELS.put(Blocks.CUT_RED_SANDSTONE, CUT_RED_SANDSTONE_COLUMN);
        BlockModelGenerators.TEXTURED_MODELS.put(ModBlocks.SOUL_SANDSTONE.value(), SOUL_SANDSTONE);
        BlockModelGenerators.TEXTURED_MODELS.put(ModBlockFamilies.SOUL_SANDSTONE.getBlock(ModBlockVariants.POLISHED)
                .value(), POLISHED_SOUL_SANDSTONE_COLUMN);
        BlockModelGenerators.TEXTURED_MODELS.put(ModBlockFamilies.SOUL_SANDSTONE.getBlock(ModBlockVariants.CHISELED)
                .value(), CHISELED_SOUL_SANDSTONE_COLUMN);
        generators.createTrivialCube(ModBlocks.BLUE_NETHER_BRICK_TILES.value());
        generators.createTrivialCube(ModBlocks.RAW_PURPUR.value());
        generators.createTrivialCube(ModBlocks.RAW_DARK_PRISMARINE.value());
        this.createTrivialCube(generators, ModBlocks.SOUL_SANDSTONE.value());
        for (BlockSetFamily family : ModBlockFamilies.getBaseFamilies()) {
            Map<BlockSetVariant, BiConsumer<BlockModelGenerators, Block>> variantProviders = this.getVariantProviders(
                    family);
            for (BlockSetVariant variant : ModBlockVariants.VARIANTS) {
                Holder.Reference<Block> holder = family.getGeneratedBlockVariants().get(variant);
                if (holder != null) {
                    Block block = holder.value();
                    variantProviders.getOrDefault(variant, this::createTrivialCube).accept(generators, block);
                }

                BlockSetFamily childFamily = ModBlockFamilies.getChildFamily(family, variant);
                if (childFamily != null && !childFamily.getGeneratedBlockVariants().isEmpty()) {
                    this.generateForBlocks(generators, childFamily);
                }
            }
        }
    }

    /**
     * @see BlockModelGenerators#createTrivialCube(Block)
     */
    private void createTrivialCube(BlockModelGenerators generators, Block block) {
        generators.createTrivialBlock(block, this::getTexturedModel);
    }

    private TexturedModel getTexturedModel(Block block) {
        return BlockModelGenerators.TEXTURED_MODELS.getOrDefault(block, TexturedModel.CUBE.get(block));
    }

    private Map<BlockSetVariant, BiConsumer<BlockModelGenerators, Block>> getVariantProviders(BlockSetFamily family) {
        ImmutableMap.Builder<BlockSetVariant, BiConsumer<BlockModelGenerators, Block>> builder = ImmutableMap.builder();
        builder.put(ModBlockVariants.PILLAR, this::createRotatedPillar);
        if (CHISELED_MOTIF_FAMILIES.contains(family)) {
            Block polishedBlock = Objects.requireNonNull(family.getBlock(ModBlockVariants.POLISHED),
                    "polished block is null").value();
            builder.put(ModBlockVariants.CHISELED, (BlockModelGenerators generators, Block block) -> {
                this.createChiseled(generators, block, polishedBlock);
            });
        }

        return builder.build();
    }

    public final void createRotatedPillar(BlockModelGenerators generators, Block block) {
        generators.createRotatedPillarWithHorizontalVariant(block,
                TexturedModel.COLUMN,
                TexturedModel.COLUMN_HORIZONTAL);
    }

    public final void createChiseled(BlockModelGenerators generators, Block block, Block polishedBlock) {
        TextureMapping textureMapping = TextureMapping.column(ModelLocationHelper.getBlockTexture(block),
                ModelLocationHelper.getBlockTexture(polishedBlock));
        generators.new BlockFamilyProvider(textureMapping).fullBlock(block, ModelTemplates.CUBE_COLUMN);
    }
}
