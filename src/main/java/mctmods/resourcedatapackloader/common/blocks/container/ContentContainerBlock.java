package mctmods.resourcedatapackloader.common.blocks.container;

import mctmods.resourcedatapackloader.common.blocks.ContentBlock;
import mctmods.resourcedatapackloader.common.blocks.IContentBlock;
import mctmods.resourcedatapackloader.common.blocks.container.logic.ContentContainerBlockEntity;
import mctmods.resourcedatapackloader.common.containers.ContainerLinks;
import mctmods.resourcedatapackloader.common.containers.ContentContainers;
import mctmods.resourcedatapackloader.common.containers.IContentContainer;
import mctmods.resourcedatapackloader.common.gui.ContentContainerMenu;
import mctmods.resourcedatapackloader.common.items.ContentEnderInventory;
import mctmods.resourcedatapackloader.common.pack.definitions.blocks.BlockDef;
import mctmods.resourcedatapackloader.common.pack.definitions.blocks.BlockVariant;
import mctmods.resourcedatapackloader.common.pack.definitions.containers.ContainerDef;
import mctmods.resourcedatapackloader.common.pack.definitions.items.AmountDef;
import mctmods.resourcedatapackloader.common.scripts.ScriptEventHandlers;
import mctmods.resourcedatapackloader.common.util.ExtraMenuProvider;
import mctmods.resourcedatapackloader.common.util.block.Detectors;
import mctmods.resourcedatapackloader.core.util.LineCompat;

import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import java.util.List;
import java.util.Optional;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.TriState;
import net.minecraft.world.Containers;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.WorldlyContainer;
import net.minecraft.world.WorldlyContainerHolder;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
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
import net.minecraft.world.level.redstone.Orientation;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.neoforged.neoforge.common.CommonHooks;
import net.neoforged.neoforge.common.loot.LootTableIdCondition;
import net.neoforged.neoforge.common.util.FakePlayer;

public class ContentContainerBlock extends LineCompat.ContainerBase implements IContentBlock, IContentContainer, WorldlyContainerHolder {
    private final ContainerDef container;
    private final BlockDef def;
    @Nullable private final VoxelShape shape;
    private final AmountDef expDrop;

    public ContentContainerBlock(BlockDef def, BlockVariant variant, Properties properties) {
        super(Detectors.arm(def, properties));
        Detectors.disarm();
        ContainerDef held = def.container() == null ? ContentContainers.FALLBACK : def.container();
        this.container = variant.rows() == 0 && variant.columns() == 0 ? held : held.sized(variant.rows() == 0 ? held.rows() : variant.rows(), variant.columns() == 0 ? held.columns() : variant.columns());
        this.def = def;
        this.shape = ContentBlock.shape(def);
        this.expDrop = ContentBlock.expRange(def);
        registerDefaultState(Detectors.initial(def, stateDefinition.any().setValue(HorizontalDirectionalBlock.FACING, Direction.SOUTH)));
    }

    @Override public ContainerDef container() { return container; }

    @Override public BlockDef getDef() { return def; }

    @Override protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(HorizontalDirectionalBlock.FACING);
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

    @Override @Nonnull public BlockState getStateForPlacement(@Nonnull BlockPlaceContext context) { return defaultBlockState().setValue(HorizontalDirectionalBlock.FACING, context.getHorizontalDirection().getOpposite()); }

    @Override @Nonnull protected BlockState rotate(BlockState state, Rotation rotation) { return state.setValue(HorizontalDirectionalBlock.FACING, rotation.rotate(state.getValue(HorizontalDirectionalBlock.FACING))); }

    @Override @Nonnull protected BlockState mirror(BlockState state, Mirror mirror) { return state.setValue(HorizontalDirectionalBlock.FACING, mirror.getRotation(state.getValue(HorizontalDirectionalBlock.FACING)).rotate(state.getValue(HorizontalDirectionalBlock.FACING))); }

    @Override @Nonnull protected RenderShape getRenderShape(@Nonnull BlockState state) { return container.drawn() ? RenderShape.INVISIBLE : RenderShape.MODEL; }

    @Override @Nonnull protected VoxelShape getShape(@Nonnull BlockState state, @Nonnull BlockGetter level, @Nonnull BlockPos pos, @Nonnull CollisionContext context) { return shape == null ? super.getShape(state, level, pos, context) : shape; }

    @Override @Nonnull public BlockEntity newBlockEntity(@Nonnull BlockPos pos, @Nonnull BlockState state) { return new ContentContainerBlockEntity(pos, state); }

    @Override @Nullable public <T extends BlockEntity> BlockEntityTicker<T> getTicker(@Nonnull Level level, @Nonnull BlockState state, @Nonnull BlockEntityType<T> type) {
        if (!level.isClientSide()) { return container.ender() && container.enderAutomation() ? createTickerHelper(type, ContentContainers.TYPE.get(), ContentContainerBlockEntity::storeTick) : null; }
        if (!container.drawn()) { return null; }
        return createTickerHelper(type, ContentContainers.TYPE.get(), ContentContainerBlockEntity::lidTick);
    }

    @Override @Nonnull public WorldlyContainer getContainer(@Nonnull BlockState state, @Nonnull LevelAccessor level, @Nonnull BlockPos pos) { return level.getBlockEntity(pos) instanceof ContentContainerBlockEntity held ? held.automation() : ContentEnderInventory.NONE; }

    @Override @Nonnull protected InteractionResult useWithoutItem(@Nonnull BlockState state, @Nonnull Level level, @Nonnull BlockPos pos, @Nonnull Player player, @Nonnull BlockHitResult hit) {
        if (level.isClientSide()) { return InteractionResult.SUCCESS; }
        if (!(level.getBlockEntity(pos) instanceof ContentContainerBlockEntity held) || !(player instanceof ServerPlayer server)) { return InteractionResult.PASS; }
        if (!held.opens(server, ContainerLinks.wears(this))) { return InteractionResult.CONSUME; }
        if (ScriptEventHandlers.containerOpen(server, pos, String.valueOf(BuiltInRegistries.BLOCK.getKey(this)))) { return InteractionResult.CONSUME; }
        server.openMenu(new ExtraMenuProvider(held, extra -> ContentContainerMenu.write(extra, held.shape())));
        return InteractionResult.CONSUME;
    }

    @Override public void setPlacedBy(@Nonnull Level level, @Nonnull BlockPos pos, @Nonnull BlockState state, @Nullable LivingEntity placer, @Nonnull ItemStack stack) {
        super.setPlacedBy(level, pos, state, placer, stack);
        if (!(level.getBlockEntity(pos) instanceof ContentContainerBlockEntity held)) { return; }
        held.wear(stack);
        if (placer != null) { held.placed(); }
        if (container.ender() && placer instanceof Player player && !(player instanceof FakePlayer)) { held.own(player.getUUID()); }
    }

    public void placedOn(@Nonnull Level level, @Nonnull BlockPos pos, @Nonnull Direction side) {
        if (!container.shulkerModel() || !(level.getBlockEntity(pos) instanceof ContentContainerBlockEntity held)) { return; }
        held.face(side);
        held.setChanged();
        BlockState state = level.getBlockState(pos);
        level.sendBlockUpdated(pos, state, state, Block.UPDATE_ALL);
    }

    @Override @Nonnull public BlockState playerWillDestroy(@Nonnull Level level, @Nonnull BlockPos pos, @Nonnull BlockState state, @Nonnull Player player) {
        if (!level.isClientSide() && container.keepContents() && level.getBlockEntity(pos) instanceof ContentContainerBlockEntity held) { held.brokenBy(player); }
        return super.playerWillDestroy(level, pos, state, player);
    }

    @Override @Nonnull protected List<ItemStack> getDrops(@Nonnull BlockState state, @Nonnull LootParams.Builder builder) {
        if (!container.keepContents()) {
            ItemStack back = ContainerLinks.dropFor(this);
            if (back.getItem() == asItem()) { return super.getDrops(state, builder); }
            return List.of(builder.getOptionalParameter(LootContextParams.BLOCK_ENTITY) instanceof ContentContainerBlockEntity held ? held.worn(back) : back);
        }
        LootParams params = builder.withParameter(LootContextParams.BLOCK_STATE, state).create(LootContextParamSets.BLOCK);
        return CommonHooks.modifyLoot(getLootTable().map(ResourceKey::identifier).orElse(LootTableIdCondition.UNKNOWN_LOOT_TABLE), new ObjectArrayList<>(), new LootContext.Builder(params).create(Optional.empty()));
    }

    @Override protected void affectNeighborsAfterRemoval(@Nonnull BlockState state, @Nonnull ServerLevel level, @Nonnull BlockPos pos, boolean movedByPiston) {
        Containers.updateNeighboursAfterDestroy(state, level, pos);
        super.affectNeighborsAfterRemoval(state, level, pos, movedByPiston);
    }

    @Override public int getExpDrop(@Nonnull BlockState state, @Nonnull LevelAccessor level, @Nonnull BlockPos pos, @Nullable BlockEntity blockEntity, @Nullable Entity breaker, @Nonnull ItemStack tool) { return ContentBlock.experience(def, expDrop, level, breaker); }

    @Override @Nonnull public TriState canSustainPlant(@Nonnull BlockState state, @Nonnull BlockGetter level, @Nonnull BlockPos soilPosition, @Nonnull Direction facing, @Nonnull BlockState plant) { return ContentBlock.sustains(def, facing, plant); }

    @Override protected boolean hasAnalogOutputSignal(@Nonnull BlockState state) { return true; }

    @Override protected int getAnalogOutputSignal(@Nonnull BlockState state, @Nonnull Level level, @Nonnull BlockPos pos, @Nonnull Direction direction) { return ContentContainerBlockEntity.comparatorOutput(level.getBlockEntity(pos)); }

    @Override protected boolean triggerEvent(@Nonnull BlockState state, @Nonnull Level level, @Nonnull BlockPos pos, int id, int value) {
        super.triggerEvent(state, level, pos, id, value);
        BlockEntity held = level.getBlockEntity(pos);
        return held != null && held.triggerEvent(id, value);
    }
}
