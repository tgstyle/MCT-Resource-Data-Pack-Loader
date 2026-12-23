package mctmods.resourcedatapackloader.common.blocks.container;

import mctmods.resourcedatapackloader.common.blocks.ContentBlock;
import mctmods.resourcedatapackloader.common.blocks.ContentDrops;
import mctmods.resourcedatapackloader.common.blocks.container.logic.ContentContainerBlockEntity;
import mctmods.resourcedatapackloader.common.containers.ContainerLinks;
import mctmods.resourcedatapackloader.common.containers.ContentContainerUpgrades;
import mctmods.resourcedatapackloader.common.containers.ContentContainers;
import mctmods.resourcedatapackloader.common.containers.IContentContainer;
import mctmods.resourcedatapackloader.common.gui.ContentContainerMenu;
import mctmods.resourcedatapackloader.common.pack.definitions.blocks.BlockDef;
import mctmods.resourcedatapackloader.common.pack.definitions.blocks.BlockVariant;
import mctmods.resourcedatapackloader.common.pack.definitions.containers.ContainerDef;
import mctmods.resourcedatapackloader.common.pack.definitions.items.AmountDef;
import mctmods.resourcedatapackloader.common.scripts.ScriptEventHandlers;
import mctmods.resourcedatapackloader.common.util.block.Detectors;

import java.util.List;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.RandomSource;
import net.minecraft.world.Containers;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraftforge.common.ForgeHooks;
import net.minecraftforge.common.IPlantable;
import net.minecraftforge.common.util.FakePlayer;
import net.minecraftforge.network.NetworkHooks;
import net.minecraftforge.registries.ForgeRegistries;

@SuppressWarnings("deprecation") public class ContentContainerBlock extends BaseEntityBlock implements IContentContainer {
    private final ContainerDef container;
    private final BlockDef def;
    @Nullable private final VoxelShape shape;
    private final AmountDef expDrop;

    public ContentContainerBlock(BlockDef def, BlockVariant variant, Properties properties) {
        super(properties);
        ContainerDef held = def.container() == null ? ContentContainers.FALLBACK : def.container();
        this.container = variant.rows() == 0 && variant.columns() == 0 ? held : held.sized(variant.rows() == 0 ? held.rows() : variant.rows(), variant.columns() == 0 ? held.columns() : variant.columns());
        this.def = def;
        this.shape = ContentBlock.shape(def);
        this.expDrop = ContentBlock.expRange(def);
        registerDefaultState(Detectors.initial(def, stateDefinition.any().setValue(HorizontalDirectionalBlock.FACING, Direction.SOUTH)));
    }

    @Override public ContainerDef container() { return container; }

    @Override protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(HorizontalDirectionalBlock.FACING);
        Detectors.declare(builder);
    }

    @Override public void onPlace(@Nonnull BlockState state, @Nonnull Level level, @Nonnull BlockPos pos, @Nonnull BlockState oldState, boolean moving) {
        super.onPlace(state, level, pos, oldState, moving);
        Detectors.placed(def, level, pos, state, oldState);
    }

    @Override public void neighborChanged(@Nonnull BlockState state, @Nonnull Level level, @Nonnull BlockPos pos, @Nonnull Block block, @Nonnull BlockPos from, boolean moving) {
        super.neighborChanged(state, level, pos, block, from, moving);
        Detectors.neighborChanged(def, level, pos, state);
    }

    @Override @Nonnull public BlockState getStateForPlacement(@Nonnull BlockPlaceContext context) { return defaultBlockState().setValue(HorizontalDirectionalBlock.FACING, context.getHorizontalDirection().getOpposite()); }

    @Override @Nonnull public BlockState rotate(BlockState state, Rotation rotation) { return state.setValue(HorizontalDirectionalBlock.FACING, rotation.rotate(state.getValue(HorizontalDirectionalBlock.FACING))); }

    @Override @Nonnull public BlockState mirror(BlockState state, Mirror mirror) { return state.setValue(HorizontalDirectionalBlock.FACING, mirror.getRotation(state.getValue(HorizontalDirectionalBlock.FACING)).rotate(state.getValue(HorizontalDirectionalBlock.FACING))); }

    @Override @Nonnull public RenderShape getRenderShape(@Nonnull BlockState state) { return container.drawn() ? RenderShape.ENTITYBLOCK_ANIMATED : RenderShape.MODEL; }

    @Override @Nonnull public VoxelShape getShape(@Nonnull BlockState state, @Nonnull BlockGetter level, @Nonnull BlockPos pos, @Nonnull CollisionContext context) { return shape == null ? super.getShape(state, level, pos, context) : shape; }

    @Override @Nonnull public BlockEntity newBlockEntity(@Nonnull BlockPos pos, @Nonnull BlockState state) { return new ContentContainerBlockEntity(pos, state); }

    @Override @Nullable public <T extends BlockEntity> BlockEntityTicker<T> getTicker(@Nonnull Level level, @Nonnull BlockState state, @Nonnull BlockEntityType<T> type) {
        if (!level.isClientSide()) { return container.ender() && container.enderAutomation() ? createTickerHelper(type, ContentContainers.TYPE.get(), ContentContainerBlockEntity::storeTick) : null; }
        if (!container.drawn()) { return null; }
        return createTickerHelper(type, ContentContainers.TYPE.get(), ContentContainerBlockEntity::lidTick);
    }

    @Override @Nonnull public InteractionResult use(@Nonnull BlockState state, @Nonnull Level level, @Nonnull BlockPos pos, @Nonnull Player player, @Nonnull InteractionHand hand, @Nonnull BlockHitResult hit) {
        if (level.isClientSide()) { return InteractionResult.SUCCESS; }
        if (!(level.getBlockEntity(pos) instanceof ContentContainerBlockEntity held) || !(player instanceof ServerPlayer server)) { return InteractionResult.PASS; }
        if (!held.opens(server, ContainerLinks.wears(this))) { return InteractionResult.CONSUME; }
        if (ScriptEventHandlers.containerOpen(server, pos, String.valueOf(ForgeRegistries.BLOCKS.getKey(this)))) { return InteractionResult.CONSUME; }
        NetworkHooks.openScreen(server, held, extra -> ContentContainerMenu.write(extra, held.shape()));
        return InteractionResult.CONSUME;
    }

    @Override public void setPlacedBy(@Nonnull Level level, @Nonnull BlockPos pos, @Nonnull BlockState state, @Nullable LivingEntity placer, @Nonnull ItemStack stack) {
        super.setPlacedBy(level, pos, state, placer, stack);
        if (level.getBlockEntity(pos) instanceof ContentContainerBlockEntity held) {
            if (placer != null) { held.placed(); }
            if (container.ender() && placer instanceof Player player && !(player instanceof FakePlayer)) { held.own(player.getUUID()); }
            held.restore(stack);
            if (stack.hasCustomHoverName()) { held.setCustomName(stack.getHoverName()); }
        }
    }

    public void placedOn(@Nonnull Level level, @Nonnull BlockPos pos, @Nonnull Direction side) {
        if (!container.shulkerModel() || !(level.getBlockEntity(pos) instanceof ContentContainerBlockEntity held)) { return; }
        held.face(side);
        held.setChanged();
        BlockState state = level.getBlockState(pos);
        level.sendBlockUpdated(pos, state, state, Block.UPDATE_ALL);
    }

    @Override public void playerWillDestroy(@Nonnull Level level, @Nonnull BlockPos pos, @Nonnull BlockState state, @Nonnull Player player) {
        if (!level.isClientSide() && container.keepContents() && level.getBlockEntity(pos) instanceof ContentContainerBlockEntity held) { held.brokenBy(player); }
        super.playerWillDestroy(level, pos, state, player);
    }

    @Override @Nonnull public List<ItemStack> getDrops(@Nonnull BlockState state, @Nonnull LootParams.Builder builder) {
        if (!container.keepContents()) {
            ItemStack back = ContainerLinks.dropFor(this);
            if (back.getItem() == asItem()) { return super.getDrops(state, builder); }
            return List.of(builder.getOptionalParameter(LootContextParams.BLOCK_ENTITY) instanceof ContentContainerBlockEntity held ? held.worn(back) : back);
        }
        LootParams params = builder.withParameter(LootContextParams.BLOCK_STATE, state).create(LootContextParamSets.BLOCK);
        return ForgeHooks.modifyLoot(getLootTable(), new ObjectArrayList<>(), new LootContext.Builder(params).create(null));
    }

    @Override public void onRemove(@Nonnull BlockState state, @Nonnull Level level, @Nonnull BlockPos pos, @Nonnull BlockState replaced, boolean moving) {
        if (state.is(replaced.getBlock())) { return; }
        if (level.getBlockEntity(pos) instanceof ContentContainerBlockEntity held && ContentContainerUpgrades.idle()) {
            if (container.keepContents() && held.keeps()) { popResource(level, pos, held.kept(level, ContainerLinks.dropFor(this))); }
            else { Containers.dropContents(level, pos, held); }
            level.updateNeighbourForOutputSignal(pos, this);
        }
        ContentDrops.removed(level, pos, state, replaced);
        super.onRemove(state, level, pos, replaced, moving);
    }

    @Override public int getExpDrop(@Nonnull BlockState state, @Nonnull LevelReader level, @Nonnull RandomSource random, @Nonnull BlockPos pos, int fortune, int silkTouch) { return ContentBlock.experience(def, expDrop, random, silkTouch); }

    @Override public void spawnAfterBreak(@Nonnull BlockState state, @Nonnull ServerLevel level, @Nonnull BlockPos pos, @Nonnull ItemStack stack, boolean dropExperience) { super.spawnAfterBreak(state, level, pos, stack, false); }

    @Override public boolean canSustainPlant(@Nonnull BlockState state, @Nonnull BlockGetter level, @Nonnull BlockPos pos, @Nonnull Direction facing, @Nonnull IPlantable plantable) { return ContentBlock.sustains(def, level, pos, facing, plantable) || super.canSustainPlant(state, level, pos, facing, plantable); }

    @Override public boolean hasAnalogOutputSignal(@Nonnull BlockState state) { return true; }

    @Override public int getAnalogOutputSignal(@Nonnull BlockState state, @Nonnull Level level, @Nonnull BlockPos pos) { return ContentContainerBlockEntity.comparatorOutput(level.getBlockEntity(pos)); }

    @Override public boolean triggerEvent(@Nonnull BlockState state, @Nonnull Level level, @Nonnull BlockPos pos, int id, int value) {
        super.triggerEvent(state, level, pos, id, value);
        BlockEntity held = level.getBlockEntity(pos);
        return held != null && held.triggerEvent(id, value);
    }
}
