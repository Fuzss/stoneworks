package fuzs.stoneworks.common.init;

import fuzs.puzzleslib.common.api.init.v3.family.BlockSetFamily;
import fuzs.puzzleslib.common.api.init.v3.family.BlockSetVariant;
import fuzs.puzzleslib.common.api.init.v3.family.StandaloneBlockSetVariant;
import net.minecraft.world.level.block.state.BlockBehaviour;
import org.jspecify.annotations.Nullable;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.UnaryOperator;
import java.util.stream.Stream;

public final class ModBlockVariants {
    public static final BlockSetVariant REGULAR = new SimpleStandaloneVariant("regular") {
        @Override
        public void generateFor(BlockSetFamily.Context context, @Nullable String baseNameOverride) {
            throw new UnsupportedOperationException();
        }

        @Override
        public String getName(BlockSetFamily.Context context, @Nullable String baseNameOverride) {
            return context.getName(UnaryOperator.identity(), baseNameOverride);
        }
    };
    public static final BlockSetVariant RAW_REGULAR = new SimpleStandaloneVariant("regular") {
        @Override
        public void generateFor(BlockSetFamily.Context context, @Nullable String baseNameOverride) {
            throw new UnsupportedOperationException();
        }

        @Override
        public String getName(BlockSetFamily.Context context, @Nullable String baseNameOverride) {
            return context.getNameWithPrefix("raw", baseNameOverride);
        }
    };
    public static final BlockSetVariant COBBLED = BlockSetVariant.COBBLED;
    public static final BlockSetVariant MOSSY_COBBLED = new SimpleStandaloneVariant("mossy_cobbled") {
        @Override
        public String getName(BlockSetFamily.Context context, @Nullable String baseNameOverride) {
            return context.getNameWithPrefix(this.getSerializedName(), baseNameOverride);
        }
    };
    public static final BlockSetVariant BRICKS = BlockSetVariant.BRICKS;
    public static final BlockSetVariant MOSSY_BRICKS = new SimpleStandaloneVariant("mossy_bricks") {
        @Override
        public String getName(BlockSetFamily.Context context, @Nullable String baseNameOverride) {
            return context.getName((String name) -> "mossy_" + name + "_bricks", baseNameOverride);
        }
    };
    public static final BlockSetVariant CRACKED_BRICKS = new SimpleStandaloneVariant("cracked_bricks") {
        @Override
        public String getName(BlockSetFamily.Context context, @Nullable String baseNameOverride) {
            return context.getName((String name) -> "cracked_" + name + "_bricks", baseNameOverride);
        }
    };
    public static final BlockSetVariant POLISHED = BlockSetVariant.POLISHED;
    public static final BlockSetVariant CHISELED = new SimpleStandaloneVariant("chiseled") {
        @Override
        public String getName(BlockSetFamily.Context context, @Nullable String baseNameOverride) {
            return context.getNameWithPrefix(this.getSerializedName(), baseNameOverride);
        }
    };
    public static final BlockSetVariant TILES = BlockSetVariant.TILES;
    public static final BlockSetVariant CRACKED_TILES = new SimpleStandaloneVariant("cracked_tiles") {
        @Override
        public String getName(BlockSetFamily.Context context, @Nullable String baseNameOverride) {
            return context.getName((String name) -> "cracked_" + name + "_tiles", baseNameOverride);
        }
    };
    public static final BlockSetVariant PILLAR = BlockSetVariant.PILLAR;
    public static final BlockSetVariant SHINGLES = new SimpleStandaloneVariant("shingles");
    public static final BlockSetVariant PAVERS = new SimpleStandaloneVariant("pavers");
    public static final BlockSetVariant PLATES = new SimpleStandaloneVariant("plates");
    public static final Map<BlockSetVariant, UnaryOperator<String>> CHILD_FAMILY_NAMES = Map.of(BRICKS,
            (String name) -> {
                return name + "_brick";
            },
            MOSSY_BRICKS,
            (String name) -> {
                return "mossy_" + name + "_brick";
            },
            TILES,
            (String name) -> {
                return name + "_tile";
            },
            SHINGLES,
            (String name) -> {
                return name + "_shingle";
            },
            PAVERS,
            (String name) -> {
                return name + "_paver";
            },
            PLATES,
            (String name) -> {
                return name + "_plate";
            });
    public static final List<BlockSetVariant> VARIANTS = List.of(REGULAR,
            COBBLED,
            MOSSY_COBBLED,
            BRICKS,
            MOSSY_BRICKS,
            CRACKED_BRICKS,
            POLISHED,
            CHISELED,
            TILES,
            CRACKED_TILES,
            PILLAR,
            SHINGLES,
            PAVERS,
            PLATES);
    public static final List<BlockSetVariant> RAW_VARIANTS = Stream.concat(Stream.of(RAW_REGULAR),
            VARIANTS.subList(1, VARIANTS.size()).stream()).toList();
    public static final List<BlockSetVariant> NETHERRACK_VARIANTS = List.copyOf(VARIANTS.subList(0, 7));
    public static final List<BlockSetVariant> NETHER_BRICK_VARIANTS = List.copyOf(VARIANTS.subList(7, VARIANTS.size()));
    public static final Set<BlockSetVariant> PROVIDES_SHAPE_BLOCKS = Set.of(REGULAR,
            COBBLED,
            MOSSY_COBBLED,
            BRICKS,
            MOSSY_BRICKS,
            POLISHED,
            TILES,
            SHINGLES,
            PAVERS,
            PLATES);

    private ModBlockVariants() {
        // NO-OP
    }

    private static class SimpleStandaloneVariant extends StandaloneBlockSetVariant {

        public SimpleStandaloneVariant(String name) {
            super(name);
        }

        @Override
        public void generateFor(BlockSetFamily.Context context, @Nullable String baseNameOverride) {
            context.registerBlock(this,
                    context.getRegistries().registerBlock(this.getName(context, baseNameOverride), () -> {
                        return BlockBehaviour.Properties.ofFullCopy(context.getBaseBlock().value());
                    }));
            context.registerItem(this, context.getRegistries().registerBlockItem(context.getBlock(this)));
        }
    }
}
