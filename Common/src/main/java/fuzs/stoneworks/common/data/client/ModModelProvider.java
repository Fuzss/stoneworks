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
    private static final TexturedModel CUT_SANDSTONE_COLUMN = TexturedModel.COLUMN.get(Blocks.SANDSTONE)
            .updateTextures((TextureMapping mapping) -> {
                mapping.put(TextureSlot.SIDE, ModelLocationHelper.getBlockTexture(Blocks.CUT_SANDSTONE));
                mapping.put(TextureSlot.WALL, mapping.get(TextureSlot.SIDE));
            });
    private static final TexturedModel CUT_RED_SANDSTONE_COLUMN = TexturedModel.COLUMN.get(Blocks.RED_SANDSTONE)
            .updateTextures((TextureMapping mapping) -> {
                mapping.put(TextureSlot.SIDE, ModelLocationHelper.getBlockTexture(Blocks.CUT_RED_SANDSTONE));
                mapping.put(TextureSlot.WALL, mapping.get(TextureSlot.SIDE));
            });
    private static final Set<BlockSetFamily> CHISELED_MOTIF_FAMILIES = Set.of(ModBlockFamilies.DIORITE,
            ModBlockFamilies.CALCITE,
            ModBlockFamilies.PRISMARINE,
            ModBlockFamilies.DARK_PRISMARINE);

    public ModModelProvider(DataProviderContext context) {
        super(context);
    }

    @Override
    public void addBlockModels(BlockModelGenerators generators) {
        // TODO check model generation
//        generators.createTrivialCube();
        this.createCube(generators, ModBlocks.SOUL_SANDSTONE.value());
        this.createCube(generators, ModBlocks.BLUE_NETHER_BRICKS.value());
        BlockModelGenerators.TEXTURED_MODELS.put(Blocks.BASALT, BASALT_COLUMN);
        BlockModelGenerators.TEXTURED_MODELS.put(Blocks.QUARTZ_BLOCK, QUARTZ_COLUMN);
        BlockModelGenerators.TEXTURED_MODELS.put(Blocks.CUT_SANDSTONE, CUT_SANDSTONE_COLUMN);
        BlockModelGenerators.TEXTURED_MODELS.put(Blocks.CUT_RED_SANDSTONE, CUT_RED_SANDSTONE_COLUMN);
        for (BlockSetFamily family : ModBlockFamilies.getBaseFamilies()) {
            Map<BlockSetVariant, BiConsumer<BlockModelGenerators, Block>> variantProviders = this.getVariantProviders(
                    family);
            for (BlockSetVariant variant : ModBlockVariants.VARIANTS) {
                Holder.Reference<Block> holder = family.getGeneratedBlockVariants().get(variant);
                if (holder != null) {
                    Block block = holder.value();
                    variantProviders.getOrDefault(variant, this::createCube).accept(generators, block);
                }

                BlockSetFamily childFamily = ModBlockFamilies.getChildFamily(family, variant);
                if (childFamily != null && !childFamily.getGeneratedBlockVariants().isEmpty()) {
                    this.generateForBlocks(generators, childFamily);
                }
            }
        }
    }

    private Map<BlockSetVariant, BiConsumer<BlockModelGenerators, Block>> getVariantProviders(BlockSetFamily family) {
        ImmutableMap.Builder<BlockSetVariant, BiConsumer<BlockModelGenerators, Block>> builder = ImmutableMap.builder();
        builder.put(ModBlockVariants.PILLAR, this::createPillar);
        if (CHISELED_MOTIF_FAMILIES.contains(family)) {
            Block polishedBlock = Objects.requireNonNull(family.getBlock(ModBlockVariants.POLISHED),
                    "polished block is null").value();
            builder.put(ModBlockVariants.CHISELED, (BlockModelGenerators generators, Block block) -> {
                this.createChiseled(generators, block, polishedBlock);
            });
        }

        return builder.build();
    }

    public final void createPillar(BlockModelGenerators generators, Block block) {
        generators.createRotatedPillarWithHorizontalVariant(block,
                TexturedModel.COLUMN,
                TexturedModel.COLUMN_HORIZONTAL);
    }

    private void createChiseled(BlockModelGenerators generators, Block block, Block polishedBlock) {
        TextureMapping textureMapping = TextureMapping.column(ModelLocationHelper.getBlockTexture(block),
                ModelLocationHelper.getBlockTexture(polishedBlock));
        generators.new BlockFamilyProvider(textureMapping).fullBlock(block, ModelTemplates.CUBE_COLUMN);
    }

    private void createCube(BlockModelGenerators generators, Block block) {
        generators.new BlockFamilyProvider(TextureMapping.cube(block)).fullBlock(block, ModelTemplates.CUBE_ALL);
    }
}
