package mctmods.resourcedatapackloader.common.blocks;

import mctmods.resourcedatapackloader.common.blocks.container.ContentContainerBlock;
import mctmods.resourcedatapackloader.common.blocks.plant.ContentBushBlock;
import mctmods.resourcedatapackloader.common.blocks.plant.ContentSaplingBlock;
import mctmods.resourcedatapackloader.common.containers.ContentContainerUpgrades;
import mctmods.resourcedatapackloader.common.pack.definitions.blocks.BlockDef;
import mctmods.resourcedatapackloader.common.pack.definitions.items.AmountDef;
import mctmods.resourcedatapackloader.common.pack.loading.ContentRegistry;
import mctmods.resourcedatapackloader.common.sounds.ContentSounds;
import mctmods.resourcedatapackloader.common.stacks.ContentStacks;
import mctmods.resourcedatapackloader.common.util.block.Detectors;
import mctmods.resourcedatapackloader.common.util.block.EnchantPower;
import mctmods.resourcedatapackloader.common.util.dimension.GrassSpread;
import mctmods.resourcedatapackloader.common.util.ticks.RandomBecomes;
import mctmods.resourcedatapackloader.common.util.world.BlockEffects;
import mctmods.resourcedatapackloader.core.util.LineCompat;
import mctmods.resourcedatapackloader.core.util.LineSounds;

import java.util.Optional;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.util.TriState;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.FlowerBlock;
import net.minecraft.world.level.block.SaplingBlock;
import net.minecraft.world.level.block.TallFlowerBlock;
import net.minecraft.world.level.block.TallGrassBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.redstone.Orientation;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.neoforged.neoforge.event.level.BlockDropsEvent;

public class ContentBlock extends Block implements IContentBlock, LineCompat.ITreeSoil {
    public static final String BUSH = "bush";
    private final BlockDef def;
    @Nullable private final VoxelShape shape;
    private final AmountDef expDrop;

    public ContentBlock(BlockDef def, Properties properties) {
        super(Detectors.arm(def, properties));
        Detectors.disarm();
        this.def = def;
        this.shape = shape(def);
        this.expDrop = expRange(def);
        registerDefaultState(Detectors.initial(def, defaultBlockState()));
    }

    @Override protected void createBlockStateDefinition(@Nonnull StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        Detectors.declare(builder);
    }

    @Override protected void onPlace(@Nonnull BlockState state, @Nonnull Level level, @Nonnull BlockPos pos, @Nonnull BlockState old, boolean moving) {
        super.onPlace(state, level, pos, old, moving);
        if (!old.is(this)) { Detectors.placed(def, level, pos, state); }
    }

    @Override protected void neighborChanged(@Nonnull BlockState state, @Nonnull Level level, @Nonnull BlockPos pos, @Nonnull Block from, @Nullable Orientation orientation, boolean moving) {
        super.neighborChanged(state, level, pos, from, orientation, moving);
        Detectors.neighborChanged(def, level, pos, state);
    }

    @Nullable public static VoxelShape shape(BlockDef def) {
        double[] bounds = def.bounds();
        return bounds == null ? null : Block.box(bounds[0] * 16.0D, bounds[1] * 16.0D, bounds[2] * 16.0D, bounds[3] * 16.0D, bounds[4] * 16.0D, bounds[5] * 16.0D);
    }

    public static AmountDef expRange(BlockDef def) { return def.expDropMax() <= def.expDropMin() ? AmountDef.of(def.expDropMin()) : new AmountDef(def.expDropMin(), def.expDropMax()); }

    @Override public BlockDef getDef() { return def; }

    @Override public float getEnchantPowerBonus(@Nonnull BlockState state, @Nonnull BlockGetter level, @Nonnull BlockPos pos) { return EnchantPower.of(def); }

    @Override public void animateTick(@Nonnull BlockState state, @Nonnull Level level, @Nonnull BlockPos pos, @Nonnull RandomSource random) {
        super.animateTick(state, level, pos, random);
        BlockEffects.display(state, level, pos, random);
    }

    @Override protected boolean isRandomlyTicking(@Nonnull BlockState state) { return !def.spreadsOnto().isEmpty() || def.randomTick() != null; }

    @Override protected void randomTick(@Nonnull BlockState state, @Nonnull ServerLevel level, @Nonnull BlockPos pos, @Nonnull RandomSource random) {
        GrassSpread.tick(level, pos, state, random, def.spreadsOnto(), def.key());
        RandomBecomes.tick(level, pos, random, def.randomTick(), def.key());
    }

    @Override @Nonnull protected VoxelShape getShape(@Nonnull BlockState state, @Nonnull BlockGetter level, @Nonnull BlockPos pos, @Nonnull CollisionContext context) { return shape == null ? super.getShape(state, level, pos, context) : shape; }

    @Override public int getExpDrop(@Nonnull BlockState state, @Nonnull LevelAccessor level, @Nonnull BlockPos pos, @Nullable BlockEntity blockEntity, @Nullable Entity breaker, @Nonnull ItemStack tool) { return experience(def, expDrop, level, breaker); }

    public static int experience(BlockDef def, AmountDef range, LevelAccessor level, @Nullable Entity breaker) { return breaker instanceof Player ? rolled(def, range, level) : 0; }

    public static int dug(BlockState state, LevelAccessor level) {
        BlockDef def = defOf(state);
        return def == null ? 0 : rolled(def, expRange(def), level);
    }

    private static int rolled(BlockDef def, AmountDef range, LevelAccessor level) { return def.dropsExperience() ? Math.max(0, range.pick(level.getRandom())) : 0; }

    @Nullable private static BlockDef defOf(BlockState state) { return state.getBlock() instanceof IContentBlock block ? block.getDef() : null; }

    public static void onDrops(BlockDropsEvent event) {
        BlockDef def = defOf(event.getState());
        if (def == null || def.silkHarvest() || event.getDroppedExperience() > 0 || event.getTool().isEmpty()) { return; }
        Holder<Enchantment> silk = event.getLevel().registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.SILK_TOUCH);
        if (event.getTool().getEnchantmentLevel(silk) <= 0) { return; }
        event.setDroppedExperience(event.getState().getExpDrop(event.getLevel(), event.getPos(), event.getBlockEntity(), event.getBreaker(), event.getTool()));
    }

    public static void changed(ServerLevel level, BlockPos pos, BlockState state, BlockState replaced) {
        if (ContentContainerUpgrades.swapping()) { return; }
        if (state.getBlock() instanceof ContentBlock block) { block.removed(level, pos, state, replaced); }
        else if (state.getBlock() instanceof ContentContainerBlock) { ContentDrops.removed(level, pos, state, replaced); }
    }

    protected void removed(ServerLevel level, BlockPos pos, BlockState state, BlockState replaced) { ContentDrops.removed(level, pos, state, replaced); }

    @Override public boolean keepsUnderTree() { return def.behavesAs().contains(BUSH); }

    @Override @Nonnull public TriState canSustainPlant(@Nonnull BlockState state, @Nonnull BlockGetter level, @Nonnull BlockPos soilPosition, @Nonnull Direction facing, @Nonnull BlockState plant) { return sustains(def, facing, plant); }

    public static TriState sustains(BlockDef def, Direction facing, BlockState plant) {
        if (facing != Direction.UP || !def.behavesAs().contains(BUSH)) { return TriState.DEFAULT; }
        Block block = plant.getBlock();
        boolean dirtPlant = block instanceof FlowerBlock || block instanceof TallFlowerBlock || block instanceof TallGrassBlock || block instanceof SaplingBlock || block instanceof ContentSaplingBlock || block instanceof ContentBushBlock || block == Blocks.TALL_GRASS || block == Blocks.LARGE_FERN;
        return dirtPlant ? TriState.TRUE : TriState.DEFAULT;
    }

    @Override @Nonnull protected InteractionResult useItemOn(@Nonnull ItemStack held, @Nonnull BlockState state, @Nonnull Level level, @Nonnull BlockPos pos, @Nonnull Player player, @Nonnull InteractionHand hand, @Nonnull BlockHitResult hit) {
        if (def.opensWith() == null) { return super.useItemOn(held, state, level, pos, player, hand, hit); }
        Item key = ContentStacks.item(def.opensWith());
        if (key == null || !held.is(key)) { return InteractionResult.TRY_WITH_EMPTY_HAND; }
        if (level instanceof ServerLevel server) { open(server, pos, state, player, held); }
        return InteractionResult.SUCCESS;
    }

    @Override @Nonnull protected InteractionResult useWithoutItem(@Nonnull BlockState state, @Nonnull Level level, @Nonnull BlockPos pos, @Nonnull Player player, @Nonnull BlockHitResult hit) {
        if (def.opensWith() == null) { return super.useWithoutItem(state, level, pos, player, hit); }
        if (!level.isClientSide()) { player.sendOverlayMessage(Component.translatable(getDescriptionId() + ".locked")); }
        return InteractionResult.SUCCESS;
    }

    private void open(ServerLevel level, BlockPos pos, BlockState state, Player player, ItemStack held) {
        Optional<SoundEvent> opening = Optional.ofNullable(ContentSounds.find(def.openSound())).or(() -> LineSounds.breakSound(state, level, pos, player));
        opening.ifPresent(sound -> level.playSound(null, pos, sound, SoundSource.BLOCKS, 1.0F, 0.9F + level.getRandom().nextFloat() * 0.2F));
        ContentRegistry.BlockEntry entry = ContentRegistry.entry(this);
        if (entry != null) {
            for (ItemStack stack : ContentDrops.roll(entry.variant(), level.getRandom(), 0)) { popResource(level, pos, stack); }
            ContentDrops.release(level, pos, entry.variant());
        }
        if (!player.getAbilities().instabuild) { held.shrink(1); }
        level.levelEvent(2001, pos, Block.getId(state));
        level.removeBlock(pos, false);
    }
}
