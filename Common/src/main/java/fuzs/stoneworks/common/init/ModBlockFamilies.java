package fuzs.stoneworks.common.init;

import com.google.common.collect.ImmutableMap;
import fuzs.puzzleslib.common.api.init.v4.family.BlockSetFamily;
import fuzs.puzzleslib.common.api.init.v4.family.BlockSetVariant;
import fuzs.stoneworks.common.Stoneworks;
import fuzs.stoneworks.common.config.CommonConfig;
import net.minecraft.core.Holder;
import net.minecraft.data.BlockFamilies;
import net.minecraft.data.BlockFamily;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import org.jspecify.annotations.Nullable;

import java.util.*;
import java.util.function.BiConsumer;
import java.util.function.UnaryOperator;
import java.util.stream.Stream;

public final class ModBlockFamilies {
    public static final BlockSetFamily.Writable STONE = stoneFamily(Blocks.STONE,
            "stone").provideFor(ModBlockVariants.COBBLED, Blocks.COBBLESTONE)
            .provideFor(ModBlockVariants.MOSSY_COBBLED, Blocks.MOSSY_COBBLESTONE)
            .provideFor(ModBlockVariants.BRICKS, Blocks.STONE_BRICKS)
            .provideFor(ModBlockVariants.MOSSY_BRICKS, Blocks.MOSSY_STONE_BRICKS)
            .provideFor(ModBlockVariants.CRACKED_BRICKS, Blocks.CRACKED_STONE_BRICKS)
            .provideFor(ModBlockVariants.POLISHED, Blocks.SMOOTH_STONE)
            .provideFor(ModBlockVariants.CHISELED, Blocks.CHISELED_STONE_BRICKS);
    public static final BlockSetFamily.Writable ANDESITE = stoneFamily(Blocks.ANDESITE, "andesite").provideFor(
            ModBlockVariants.POLISHED,
            Blocks.POLISHED_ANDESITE);
    public static final BlockSetFamily.Writable GRANITE = stoneFamily(Blocks.GRANITE, "granite").provideFor(
            ModBlockVariants.POLISHED,
            Blocks.POLISHED_GRANITE);
    public static final BlockSetFamily.Writable DIORITE = stoneFamily(Blocks.DIORITE, "diorite").provideFor(
            ModBlockVariants.POLISHED,
            Blocks.POLISHED_DIORITE);
    public static final BlockSetFamily.Writable DEEPSLATE = stoneFamily(Blocks.DEEPSLATE, "deepslate").provideFor(
                    ModBlockVariants.COBBLED,
                    Blocks.COBBLED_DEEPSLATE)
            .provideFor(ModBlockVariants.BRICKS, Blocks.DEEPSLATE_BRICKS)
            .provideFor(ModBlockVariants.CRACKED_BRICKS, Blocks.CRACKED_DEEPSLATE_BRICKS)
            .provideFor(ModBlockVariants.POLISHED, Blocks.POLISHED_DEEPSLATE)
            .provideFor(ModBlockVariants.CHISELED, Blocks.CHISELED_DEEPSLATE)
            .provideFor(ModBlockVariants.TILES, Blocks.DEEPSLATE_TILES)
            .provideFor(ModBlockVariants.CRACKED_TILES, Blocks.CRACKED_DEEPSLATE_TILES);
    public static final BlockSetFamily.Writable CALCITE = stoneFamily(Blocks.CALCITE, "calcite").provideFor(
                    ModBlockVariants.BRICKS,
                    Blocks.POLISHED_CALCITE_BRICKS)
            .provideFor(ModBlockVariants.POLISHED, Blocks.POLISHED_CALCITE)
            .provideFor(ModBlockVariants.PILLAR, Blocks.CALCITE_PILLAR);
    public static final BlockSetFamily.Writable TUFF = stoneFamily(Blocks.TUFF,
            "tuff").provideFor(ModBlockVariants.BRICKS, Blocks.TUFF_BRICKS)
            .provideFor(ModBlockVariants.POLISHED, Blocks.POLISHED_TUFF)
            .provideFor(ModBlockVariants.CHISELED, Blocks.CHISELED_TUFF);
    public static final BlockSetFamily.Writable BASALT = stoneFamily(Blocks.BASALT, "basalt").provideFor(
            ModBlockVariants.POLISHED,
            Blocks.SMOOTH_BASALT).provideFor(ModBlockVariants.PILLAR, Blocks.POLISHED_BASALT);
    public static final BlockSetFamily.Writable BLACKSTONE = stoneFamily(Blocks.BLACKSTONE, "blackstone").provideFor(
                    ModBlockVariants.BRICKS,
                    Blocks.POLISHED_BLACKSTONE_BRICKS)
            .provideFor(ModBlockVariants.CRACKED_BRICKS, Blocks.CRACKED_POLISHED_BLACKSTONE_BRICKS)
            .provideFor(ModBlockVariants.POLISHED, Blocks.POLISHED_BLACKSTONE)
            .provideFor(ModBlockVariants.CHISELED, Blocks.CHISELED_POLISHED_BLACKSTONE);
    public static final BlockSetFamily.Writable NETHERRACK = stoneFamily(Blocks.NETHERRACK, "netherrack");
    public static final BlockSetFamily.Writable NETHER_BRICK = stoneFamily(Blocks.NETHER_BRICKS.builtInRegistryHolder(),
            "nether_brick",
            ModBlockVariants.TILES).provideFor(ModBlockVariants.CHISELED, Blocks.CHISELED_NETHER_BRICKS)
            .provideFor(ModBlockVariants.CRACKED_TILES, Blocks.CRACKED_NETHER_BRICKS);
    public static final BlockSetFamily.Writable RED_NETHER_BRICK = stoneFamily(Blocks.RED_NETHER_BRICKS.builtInRegistryHolder(),
            "red_nether_brick",
            ModBlockVariants.TILES);
    public static final BlockSetFamily.Writable BLUE_NETHER_BRICK = stoneFamily(ModBlocks.BLUE_NETHER_BRICK_TILES,
            "blue_nether_brick",
            ModBlockVariants.TILES);
    public static final BlockSetFamily.Writable END_STONE = stoneFamily(Blocks.END_STONE, "end_stone").provideFor(
            ModBlockVariants.BRICKS,
            Blocks.END_STONE_BRICKS);
    public static final BlockSetFamily.Writable PURPUR = stoneFamily(ModBlocks.RAW_PURPUR,
            "purpur",
            ModBlockVariants.REGULAR).provideFor(ModBlockVariants.PLATES, Blocks.PURPUR_BLOCK)
            .provideFor(ModBlockVariants.PILLAR, Blocks.PURPUR_PILLAR);
    public static final BlockSetFamily.Writable PRISMARINE = stoneFamily(Blocks.PRISMARINE, "prismarine").provideFor(
            ModBlockVariants.SHINGLES,
            Blocks.PRISMARINE_BRICKS);
    public static final BlockSetFamily.Writable DARK_PRISMARINE = stoneFamily(ModBlocks.RAW_DARK_PRISMARINE,
            "dark_prismarine",
            ModBlockVariants.REGULAR).provideFor(ModBlockVariants.PAVERS, Blocks.DARK_PRISMARINE);
    public static final BlockSetFamily.Writable SANDSTONE = stoneFamily(Blocks.SANDSTONE, "sandstone").provideFor(
            ModBlockVariants.POLISHED,
            Blocks.CUT_SANDSTONE).provideFor(ModBlockVariants.CHISELED, Blocks.CHISELED_SANDSTONE);
    public static final BlockSetFamily.Writable RED_SANDSTONE = stoneFamily(Blocks.RED_SANDSTONE,
            "red_sandstone").provideFor(ModBlockVariants.POLISHED, Blocks.CUT_RED_SANDSTONE)
            .provideFor(ModBlockVariants.CHISELED, Blocks.CHISELED_RED_SANDSTONE);
    public static final BlockSetFamily.Writable SOUL_SANDSTONE = stoneFamily(ModBlocks.SOUL_SANDSTONE,
            "soul_sandstone",
            ModBlockVariants.REGULAR);
    public static final BlockSetFamily.Writable QUARTZ = stoneFamily(Blocks.QUARTZ_BLOCK, "quartz").provideFor(
                    ModBlockVariants.BRICKS,
                    Blocks.QUARTZ_BRICKS)
            .provideFor(ModBlockVariants.CHISELED, Blocks.CHISELED_QUARTZ_BLOCK)
            .provideFor(ModBlockVariants.PILLAR, Blocks.QUARTZ_PILLAR);
    public static final BlockSetFamily.Writable DRIPSTONE = stoneFamily(Blocks.DRIPSTONE_BLOCK, "dripstone");
    public static final BlockSetFamily.Writable SULFUR = stoneFamily(Blocks.SULFUR, "sulfur").provideFor(
            ModBlockVariants.BRICKS,
            Blocks.SULFUR_BRICKS);
    public static final BlockSetFamily.Writable CINNABAR = stoneFamily(Blocks.CINNABAR, "cinnabar").provideFor(
            ModBlockVariants.BRICKS,
            Blocks.CINNABAR_BRICKS);
    public static final BlockSetFamily.Writable OBSIDIAN = stoneFamily(Blocks.OBSIDIAN, "obsidian");
    private static final ImmutableMap<BlockSetFamily, Map<BlockSetVariant, BlockSetFamily>> ALL_FAMILIES;

    static {
        ImmutableMap.Builder<BlockSetFamily, Map<BlockSetVariant, BlockSetFamily>> allFamilies = ImmutableMap.builder();
        BiConsumer<BlockSetFamily, Map<BlockSetVariant, BlockSetFamily>> registrar = allFamilies::put;
        setupFamily(STONE, ModBlockVariants.VARIANTS, registrar);
        setupFamily(ANDESITE, ModBlockVariants.VARIANTS, registrar);
        setupFamily(GRANITE, ModBlockVariants.VARIANTS, registrar);
        setupFamily(DIORITE, ModBlockVariants.VARIANTS, registrar);
        setupFamily(DEEPSLATE, ModBlockVariants.VARIANTS, registrar);
        setupFamily(CALCITE, ModBlockVariants.VARIANTS, registrar);
        setupFamily(TUFF, ModBlockVariants.VARIANTS, registrar);
        setupFamily(BASALT, ModBlockVariants.VARIANTS, registrar);
        setupFamily(BLACKSTONE, ModBlockVariants.VARIANTS, registrar);
        setupFamily(NETHERRACK, ModBlockVariants.NETHERRACK_VARIANTS, registrar);
        setupFamily(NETHER_BRICK, ModBlockVariants.NETHER_BRICK_VARIANTS, registrar);
        setupFamily(RED_NETHER_BRICK, ModBlockVariants.NETHER_BRICK_VARIANTS, registrar);
        setupFamily(BLUE_NETHER_BRICK, ModBlockVariants.NETHER_BRICK_VARIANTS, registrar);
        setupFamily(END_STONE, ModBlockVariants.VARIANTS, registrar);
        setupFamily(PURPUR, ModBlockVariants.RAW_VARIANTS, registrar);
        setupFamily(PRISMARINE, ModBlockVariants.VARIANTS, registrar);
        setupFamily(DARK_PRISMARINE, ModBlockVariants.RAW_VARIANTS, registrar);
        setupFamily(SANDSTONE, ModBlockVariants.VARIANTS, registrar);
        setupFamily(RED_SANDSTONE, ModBlockVariants.VARIANTS, registrar);
        setupFamily(SOUL_SANDSTONE, ModBlockVariants.VARIANTS, registrar);
        setupFamily(QUARTZ, ModBlockVariants.VARIANTS, registrar);
        setupFamily(DRIPSTONE, ModBlockVariants.VARIANTS, registrar);
        setupFamily(SULFUR, ModBlockVariants.VARIANTS, registrar);
        setupFamily(CINNABAR, ModBlockVariants.VARIANTS, registrar);
        setupFamily(OBSIDIAN, ModBlockVariants.VARIANTS, registrar);
        ALL_FAMILIES = allFamilies.build();
    }

    private ModBlockFamilies() {
        // NO-OP
    }

    public static void bootstrap() {
        // NO-OP
    }

    private static BlockSetFamily.Writable stoneFamily(Block baseBlock, String baseName) {
        return stoneFamily(baseBlock.builtInRegistryHolder(), baseName, ModBlockVariants.REGULAR);
    }

    private static BlockSetFamily.Writable stoneFamily(Holder.Reference<Block> baseBlock, String baseName, @Nullable BlockSetVariant baseVariant) {
        BlockSetFamily.Writable writable = BlockSetFamily.base(ModRegistry.REGISTRIES,
                baseBlock,
                baseName,
                BlockSetType.STONE).configureBlockFamily(BlockFamily.Builder::generateStonecutterRecipe);
        return baseVariant != null ? writable.provideBlock(baseVariant, baseBlock) : writable;
    }

    private static void setupFamily(BlockSetFamily.Writable family, List<BlockSetVariant> variants, BiConsumer<BlockSetFamily, Map<BlockSetVariant, BlockSetFamily>> registrar) {
        ImmutableMap.Builder<BlockSetVariant, BlockSetFamily> childFamilies = ImmutableMap.builder();
        for (BlockSetVariant variant : variants) {
            if (!family.getAllBlockVariants().containsKey(variant)) {
                family.generateFor(variant);
            }

            if (ModBlockVariants.PROVIDES_SHAPE_BLOCKS.contains(variant)) {
                childFamilies.put(variant, createChildFamily(family, variant));
            }
        }

        registrar.accept(family, childFamilies.build());
    }

    private static BlockSetFamily createChildFamily(BlockSetFamily family, BlockSetVariant variant) {
        Holder.Reference<Block> mainBlock = family.getBlock(variant);
        boolean generated = family.getGeneratedBlockVariants().containsKey(variant);
        boolean provideVanilla = mainBlock.key().identifier().getNamespace().equals(Identifier.DEFAULT_NAMESPACE);
        BlockSetFamily.Context context = (BlockSetFamily.Context) family;
        UnaryOperator<String> familyNameGetter = ModBlockVariants.CHILD_FAMILY_NAMES.get(variant);
        String childFamilyName =
                familyNameGetter != null ? context.getName(familyNameGetter, null) : variant.getName(context);
        BlockSetFamily.Writable childFamily = stoneFamily(mainBlock, childFamilyName, null);
        Block vanillaStairs = null;
        Block vanillaSlab = null;
        Block vanillaWall = null;
        if (!generated && provideVanilla) {
            BlockFamily vanillaFamily = BlockFamilies.getFamily(mainBlock.value());
            if (vanillaFamily != null) {
                vanillaStairs = vanillaFamily.get(BlockFamily.Variant.STAIRS);
                vanillaSlab = vanillaFamily.get(BlockFamily.Variant.SLAB);
                vanillaWall = vanillaFamily.get(BlockFamily.Variant.WALL);
            }

            if (vanillaSlab == null && mainBlock.value() == Blocks.SMOOTH_STONE) {
                vanillaSlab = Blocks.SMOOTH_STONE_SLAB;
            }

            if (vanillaSlab == null && mainBlock.value() == Blocks.POLISHED_CALCITE) {
                vanillaSlab = Blocks.POLISHED_CALCITE_SLAB;
            }
        }

        provideOrGenerate(childFamily, BlockSetVariant.STAIRS, vanillaStairs);
        provideOrGenerate(childFamily, BlockSetVariant.SLAB, vanillaSlab);
        provideOrGenerate(childFamily, BlockSetVariant.WALL, vanillaWall);
        return childFamily;
    }

    private static void provideOrGenerate(BlockSetFamily.Writable family, BlockSetVariant variant, @Nullable Block block) {
        if (block != null) {
            family.provideFor(variant, block);
        } else {
            family.generateFor(variant);
        }
    }

    public static Stream<BlockSetFamily> getAllFamilies() {
        return Stream.concat(getBaseFamilies().stream(), getChildFamilies());
    }

    public static Collection<BlockSetFamily> getBaseFamilies() {
        return ALL_FAMILIES.keySet();
    }

    private static Stream<BlockSetFamily> getChildFamilies() {
        return ALL_FAMILIES.values().stream().flatMap((Map<BlockSetVariant, BlockSetFamily> map) -> {
            return map.values().stream();
        });
    }

    @Nullable
    public static BlockSetFamily getChildFamily(BlockSetFamily family, BlockSetVariant variant) {
        Map<BlockSetVariant, BlockSetFamily> childFamilies = ALL_FAMILIES.get(family);
        return childFamilies != null ? childFamilies.get(variant) : null;
    }

    public static Stream<? extends ItemLike> getSortedVariantItems() {
        boolean includeVanilla = Stoneworks.CONFIG.getHolder(CommonConfig.class).isAvailable() && Stoneworks.CONFIG.get(
                CommonConfig.class).creativeTabHasAllVariants;
        return getBaseFamilies().stream().flatMap((BlockSetFamily family) -> {
            return getVariantItems(family, includeVanilla);
        });
    }

    private static Stream<? extends ItemLike> getVariantItems(BlockSetFamily family, boolean includeVanilla) {
        Set<ItemLike> variantItems = new LinkedHashSet<>();
        for (BlockSetVariant variant : ModBlockVariants.VARIANTS) {
            Holder.Reference<Block> block = family.getBlock(variant);
            if (block == null) {
                continue;
            }

            boolean generated = block.key().identifier().getNamespace().equals(Stoneworks.MOD_ID);
            BlockSetFamily childFamily = getChildFamily(family, variant);
            if (!generated && childFamily == null && !includeVanilla) {
                continue;
            }

            if (generated || includeVanilla) {
                variantItems.add(block.value());
            }

            if (childFamily != null) {
                Collection<Holder.Reference<Block>> childBlocks =
                        includeVanilla ? childFamily.getAllBlockVariants().values() :
                                childFamily.getGeneratedBlockVariants().values();
                childBlocks.forEach((Holder.Reference<Block> holder) -> {
                    variantItems.add(holder.value());
                });
            }
        }

        return variantItems.stream();
    }
}
