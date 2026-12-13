package fuzs.stoneworks.common.data.recipes;

import com.google.common.collect.ImmutableMap;
import fuzs.puzzleslib.common.api.data.v3.recipes.AbstractRecipeProvider;
import fuzs.puzzleslib.common.api.init.v3.family.BlockSetFamily;
import fuzs.puzzleslib.common.api.init.v3.family.BlockSetVariant;
import fuzs.stoneworks.common.init.ModBlockFamilies;
import fuzs.stoneworks.common.init.ModBlockVariants;
import fuzs.stoneworks.common.init.ModBlocks;
import net.minecraft.advancements.Advancement;
import net.minecraft.core.Holder;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import org.jspecify.annotations.Nullable;

import java.util.Map;
import java.util.Optional;

public class ModRecipeProvider extends AbstractRecipeProvider {
    private static final Map<BlockSetVariant, FamilyRecipeProvider> CRAFTING_VARIANTS = ImmutableMap.of(ModBlockVariants.SHINGLES,
            (RecipeProvider recipeProvider, ItemLike result, ItemLike input, Optional<String> recipeGroupPrefix, Optional<String> recipeUnlockedBy) -> {
                ((ModRecipeProvider) recipeProvider).twoByTwo(result, input, null);
            },
            ModBlockVariants.PAVERS,
            (RecipeProvider recipeProvider, ItemLike result, ItemLike input, Optional<String> recipeGroupPrefix, Optional<String> recipeUnlockedBy) -> {
                ((ModRecipeProvider) recipeProvider).twoByTwo(result, input, null);
            },
            ModBlockVariants.PLATES,
            (RecipeProvider recipeProvider, ItemLike result, ItemLike input, Optional<String> recipeGroupPrefix, Optional<String> recipeUnlockedBy) -> {
                ((ModRecipeProvider) recipeProvider).twoByTwo(result, input, null);
            });
    private static final Map<BlockSetVariant, FamilyRecipeProvider> STONECUTTING_VARIANTS = ImmutableMap.<BlockSetVariant, FamilyRecipeProvider>builder()
            .put(ModBlockVariants.CHISELED, FamilyRecipeProvider.stonecutting())
            .put(ModBlockVariants.SHINGLES, FamilyRecipeProvider.stonecutting())
            .put(ModBlockVariants.PAVERS, FamilyRecipeProvider.stonecutting())
            .put(ModBlockVariants.PLATES, FamilyRecipeProvider.stonecutting())
            .build();
    private static final Map<BlockSetVariant, BlockSetVariant> MOSSY_VARIANTS = Map.of(ModBlockVariants.MOSSY_COBBLED,
            ModBlockVariants.COBBLED,
            ModBlockVariants.MOSSY_BRICKS,
            ModBlockVariants.BRICKS);
    private static final Map<BlockSetVariant, BlockSetVariant> SMELTING_VARIANTS = Map.of(ModBlockVariants.CRACKED_BRICKS,
            ModBlockVariants.BRICKS,
            ModBlockVariants.CRACKED_TILES,
            ModBlockVariants.TILES);

    public ModRecipeProvider(BootstrapContext<Recipe<?>> recipeOutput, BootstrapContext<Advancement> advancementOutput) {
        super(recipeOutput, advancementOutput);
    }

    public static Map<BlockSetVariant, FamilyRecipeProvider> getCraftingVariants(BlockSetFamily family) {
        ImmutableMap.Builder<BlockSetVariant, FamilyRecipeProvider> builder = ImmutableMap.builder();
        builder.putAll(CRAFTING_VARIANTS);
        MOSSY_VARIANTS.forEach((BlockSetVariant variant, BlockSetVariant baseVariant) -> {
            builder.put(variant,
                    (RecipeProvider recipeProvider, ItemLike result, ItemLike input, Optional<String> recipeGroupPrefix, Optional<String> recipeUnlockedBy) -> {
                        ((ModRecipeProvider) recipeProvider).mossy(result, family.getBlock(baseVariant).value());
                    });
        });

        BlockSetFamily regularFamily = ModBlockFamilies.getChildFamily(family, ModBlockVariants.REGULAR);
        if (regularFamily != null) {
            builder.put(ModBlockVariants.CHISELED,
                    (RecipeProvider recipeProvider, ItemLike result, ItemLike input, Optional<String> recipeGroupPrefix, Optional<String> recipeUnlockedBy) -> {
                        recipeProvider.chiseled(RecipeCategory.BUILDING_BLOCKS,
                                result,
                                regularFamily.getBlock(BlockSetVariant.SLAB).value());
                    });
        }

        return builder.build();
    }

    public static Map<BlockSetVariant, FamilyRecipeProvider> getSmeltingVariants(BlockSetFamily family) {
        ImmutableMap.Builder<BlockSetVariant, FamilyRecipeProvider> builder = ImmutableMap.builder();
        SMELTING_VARIANTS.forEach((BlockSetVariant result, BlockSetVariant base) -> {
            builder.put(result,
                    (RecipeProvider recipeProvider, ItemLike item, ItemLike input, Optional<String> recipeGroupPrefix, Optional<String> recipeUnlockedBy) -> {
                        Holder<Block> baseBlock = family.getBlock(base);
                        if (baseBlock != null) {
                            recipeProvider.smeltingResultFromBase(item, baseBlock.value());
                        }
                    });
        });
        return builder.build();
    }

    @Override
    public void buildRecipes() {
        this.shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.BLUE_NETHER_BRICK_TILES.value(), 1)
                .define('N', Items.NETHER_BRICK)
                .define('W', Items.DYE.blue())
                .pattern("NW")
                .pattern("WN")
                .unlockedBy(getHasName(Items.NETHER_BRICK), this.has(Items.NETHER_BRICK))
                .save(this.output);
        this.twoByTwo(ModBlocks.RAW_PURPUR.value(),
                Blocks.PURPUR_BLOCK,
                getConversionRecipeName(ModBlocks.RAW_PURPUR.value(), Blocks.PURPUR_BLOCK));
        this.twoByTwo(ModBlocks.RAW_DARK_PRISMARINE.value(),
                Blocks.DARK_PRISMARINE,
                getConversionRecipeName(ModBlocks.RAW_DARK_PRISMARINE.value(), Blocks.DARK_PRISMARINE));
        this.twoByTwo(ModBlocks.SOUL_SANDSTONE.value(),
                Blocks.SOUL_SAND,
                1,
                getConversionRecipeName(ModBlocks.SOUL_SANDSTONE.value(), Blocks.SOUL_SAND));
        ModBlockFamilies.getAllFamilies().forEach((BlockSetFamily family) -> {
            Map<BlockSetVariant, FamilyRecipeProvider> craftingVariants = getCraftingVariants(family);
            Map<BlockSetVariant, FamilyRecipeProvider> smeltingVariants = getSmeltingVariants(family);
            this.generateFor(family, craftingVariants, STONECUTTING_VARIANTS, smeltingVariants);
        });
    }

    public final void twoByTwo(ItemLike result, ItemLike input, @Nullable String recipeId) {
        this.twoByTwo(result, input, 4, recipeId);
    }

    /**
     * @see net.minecraft.data.recipes.RecipeProvider#twoByTwoPacker(RecipeCategory, ItemLike, ItemLike)
     */
    public final void twoByTwo(ItemLike result, ItemLike input, int count, @Nullable String recipeId) {
        ShapedRecipeBuilder builder = this.shaped(RecipeCategory.BUILDING_BLOCKS, result, count)
                .define('#', input)
                .pattern("##")
                .pattern("##")
                .unlockedBy(getHasName(input), this.has(input));
        if (recipeId != null) {
            builder.save(this.output, recipeId);
        } else {
            builder.save(this.output);
        }
    }

    /**
     * @see net.minecraft.data.recipes.packs.VanillaRecipeProvider#buildRecipes()
     */
    public final void mossy(ItemLike result, ItemLike base) {
        this.shapeless(RecipeCategory.BUILDING_BLOCKS, result)
                .requires(base)
                .requires(Blocks.VINE)
                .group(getItemName(result))
                .unlockedBy(getHasName(Blocks.VINE), this.has(Blocks.VINE))
                .save(this.output, getConversionRecipeName(result, Blocks.VINE));
        this.shapeless(RecipeCategory.BUILDING_BLOCKS, result)
                .requires(base)
                .requires(Blocks.MOSS_BLOCK)
                .group(getItemName(result))
                .unlockedBy(getHasName(Blocks.MOSS_BLOCK), this.has(Blocks.MOSS_BLOCK))
                .save(this.output, getConversionRecipeName(result, Blocks.MOSS_BLOCK));
    }
}
