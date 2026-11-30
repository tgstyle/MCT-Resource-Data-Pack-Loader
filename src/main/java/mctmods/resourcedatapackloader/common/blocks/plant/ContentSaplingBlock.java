package mctmods.resourcedatapackloader.common.blocks.plant;

import mctmods.resourcedatapackloader.common.blocks.IContentSoil;
import mctmods.resourcedatapackloader.common.pack.definitions.blocks.BlockDef;
import mctmods.resourcedatapackloader.common.pack.definitions.blocks.SaplingDef;
import mctmods.resourcedatapackloader.common.pack.loading.ContentRegistry;
import mctmods.resourcedatapackloader.common.rules.ContentGrowSwitch;
import mctmods.resourcedatapackloader.common.util.block.EnchantPower;
import mctmods.resourcedatapackloader.common.util.world.BlockEffects;
import mctmods.resourcedatapackloader.common.worldgen.feature.tree.ContentTreeGrowth;
import mctmods.resourcedatapackloader.common.worldgen.feature.tree.TreeRecorder;
import mctmods.resourcedatapackloader.core.util.ContentLog;

import java.util.List;
import java.util.Optional;
import javax.annotation.Nonnull;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Vec3i;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.BonemealableBlock;
import net.minecraft.world.level.block.BushBlock;
import net.minecraft.world.level.block.grower.AbstractTreeGrower;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraftforge.registries.ForgeRegistries;

@SuppressWarnings("deprecation") public final class ContentSaplingBlock extends BushBlock implements BonemealableBlock, IContentSoil {
    private static final ThreadLocal<IntegerProperty> PENDING = new ThreadLocal<>();
    private final BlockDef def;
    private final SaplingDef sapling;
    private final IntegerProperty stage;
    private final Grower grower;
    private final ContentSoil soil;

    public static ContentSaplingBlock create(BlockDef def, ResourceLocation id, Properties properties) {
        SaplingDef sapling = def.sapling() == null ? new SaplingDef(List.of(), 2, 7, 9, "", List.of(), "minecraft:oak_log", "minecraft:oak_leaves", 4, false) : def.sapling();
        PENDING.set(IntegerProperty.create("stage", 0, Math.max(1, sapling.stages() - 1)));
        try { return new ContentSaplingBlock(def, sapling, id, properties, PENDING.get()); }
        finally { PENDING.remove(); }
    }

    private ContentSaplingBlock(BlockDef def, SaplingDef sapling, ResourceLocation id, Properties properties, IntegerProperty stage) {
        super(properties);
        this.def = def;
        this.sapling = sapling;
        this.stage = stage;
        this.soil = new ContentSoil(def.key());
        this.grower = new Grower(ResourceKey.create(Registries.CONFIGURED_FEATURE, ResourceLocation.fromNamespaceAndPath(id.getNamespace(), id.getPath() + "_tree")));
        registerDefaultState(stateDefinition.any().setValue(stage, 0));
    }

    @Override protected void createBlockStateDefinition(@Nonnull StateDefinition.Builder<Block, BlockState> builder) { builder.add(PENDING.get()); }

    public SaplingDef sapling() { return sapling; }

    @Override public float getEnchantPowerBonus(@Nonnull BlockState state, @Nonnull LevelReader level, @Nonnull BlockPos pos) { return EnchantPower.of(def); }

    @Override public void animateTick(@Nonnull BlockState state, @Nonnull Level level, @Nonnull BlockPos pos, @Nonnull RandomSource random) {
        super.animateTick(state, level, pos, random);
        BlockEffects.display(state, level, pos, random);
    }

    @Override public void resolveSoil(@Nonnull ContentRegistry.BlockEntry entry) { soil.resolve(sapling.soil()); }

    @Override @Nonnull public VoxelShape getShape(@Nonnull BlockState state, @Nonnull BlockGetter level, @Nonnull BlockPos pos, @Nonnull CollisionContext context) { return ContentBushBlock.SHAPE; }

    @Override public boolean canSurvive(@Nonnull BlockState state, @Nonnull LevelReader level, @Nonnull BlockPos pos) { return soil.sustains(level, pos.below(), this); }

    @Override public void randomTick(@Nonnull BlockState state, @Nonnull ServerLevel level, @Nonnull BlockPos pos, @Nonnull RandomSource random) {
        if (ContentGrowSwitch.skips(level, pos, this, random)) { return; }
        if (clocked()) {
            ContentTreeGrowth.plant(level, pos, state, id());
            return;
        }
        if (!level.isAreaLoaded(pos, 1)) { return; }
        if (level.getMaxLocalRawBrightness(pos.above()) < sapling.light()) { return; }
        if (sapling.growth().growing() && ContentTreeGrowth.conditions(level, pos, sapling.growth()) != null) { return; }
        if (random.nextInt(Math.max(1, sapling.chance())) != 0) { return; }
        advance(level, pos, state, random);
    }

    @Override public void onPlace(@Nonnull BlockState state, @Nonnull Level level, @Nonnull BlockPos pos, @Nonnull BlockState old, boolean moved) {
        super.onPlace(state, level, pos, old, moved);
        if (level instanceof ServerLevel server && clocked() && !TreeRecorder.recording()) { ContentTreeGrowth.plant(server, pos, state, id()); }
    }

    private boolean clocked() { return sapling.growth().growing() && sapling.growth().timed(); }

    private String id() { return String.valueOf(ForgeRegistries.BLOCKS.getKey(this)); }

    @Override public boolean isValidBonemealTarget(@Nonnull LevelReader level, @Nonnull BlockPos pos, @Nonnull BlockState state, boolean client) { return true; }

    @Override public boolean isBonemealSuccess(@Nonnull Level level, @Nonnull RandomSource random, @Nonnull BlockPos pos, @Nonnull BlockState state) { return true; }

    @Override public void performBonemeal(@Nonnull ServerLevel level, @Nonnull RandomSource random, @Nonnull BlockPos pos, @Nonnull BlockState state) { advance(level, pos, state, random); }

    private void advance(ServerLevel level, BlockPos pos, BlockState state, RandomSource random) {
        int current = state.getValue(stage);
        if (current < Math.max(1, sapling.stages()) - 1) {
            level.setBlock(pos, state.setValue(stage, current + 1), Block.UPDATE_INVISIBLE);
            return;
        }
        generate(level, pos, state, random);
    }

    private void generate(ServerLevel level, BlockPos pos, BlockState state, RandomSource random) {
        if (sapling.growth().growing() && !TreeRecorder.recording()) {
            ContentTreeGrowth.start(level, pos, state, id(), sapling.growth(), picked -> place(level, pos, state, picked));
            return;
        }
        place(level, pos, state, random);
    }

    private void place(ServerLevel level, BlockPos pos, BlockState state, RandomSource random) {
        if (!sapling.growsVanilla()) { placeStructure(level, pos, random); }
        else if (soil.sustains(level, pos.below(), this)) { grower.growTree(level, level.getChunkSource().getGenerator(), pos, state, random); }
    }

    private void placeStructure(ServerLevel level, BlockPos pos, RandomSource random) {
        String grown = sapling.growsInto(random);
        ResourceLocation named = ResourceLocation.tryParse(grown);
        Optional<StructureTemplate> held = named == null ? Optional.empty() : level.getStructureManager().get(named);
        if (held.isEmpty()) {
            ContentLog.LOGGER.error("Sapling {} grows into structure '{}', which could not be loaded, so it stays a sapling", def.key(), grown);
            return;
        }
        Vec3i size = held.get().getSize();
        BlockPos origin = pos.offset(-(size.getX() / 2), 0, -(size.getZ() / 2));
        level.removeBlock(pos, false);
        held.get().placeInWorld(level, origin, origin, new StructurePlaceSettings(), random, Block.UPDATE_ALL);
    }

    private static final class Grower extends AbstractTreeGrower {
        private final ResourceKey<ConfiguredFeature<?, ?>> feature;

        Grower(ResourceKey<ConfiguredFeature<?, ?>> feature) { this.feature = feature; }

        @Override @Nonnull protected ResourceKey<ConfiguredFeature<?, ?>> getConfiguredFeature(@Nonnull RandomSource random, boolean flowers) { return feature; }
    }
}
