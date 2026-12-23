package mctmods.resourcedatapackloader.common.blocks.container;

import mctmods.resourcedatapackloader.common.blocks.ContentBlock;
import mctmods.resourcedatapackloader.common.blocks.ContentDrops;
import mctmods.resourcedatapackloader.common.blocks.IContentBlock;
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

import com.mojang.serialization.MapCodec;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import java.util.List;
import java.util.Optional;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.Containers;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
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
import net.neoforged.neoforge.common.CommonHooks;
import net.neoforged.neoforge.common.util.FakePlayer;
import net.neoforged.neoforge.common.util.TriState;

public class ContentContainerBlock extends BaseEntityBlock implements IContentBlock, IContentContainer {
    private final ContainerDef container;
    private final BlockDef def;
    @Nullable private final VoxelShape shape;
    private final AmountDef expDrop;

    public ContentContainerBlock(BlockDef def, BlockVariant variant, Properties properties) {
        super(properties);
        ContainerDef base = def.container() == null ? ContentContainers.FALLBACK : def.container();
        this.container = variant.rows() == 0 && variant.columns() == 0 ? base : base.sized(variant.rows() == 0 ? base.rows() : variant.rows(), variant.columns() == 0 ? base.columns() : variant.columns());
        this.def = def;
        this.shape = ContentBlock.shape(def);
        this.expDrop = ContentBlock.expRange(def);
        registerDefaultState(Detectors.initial(stateDefinition.any().setValue(HorizontalDirectionalBlock.FACING, Direction.SOUTH), def));
    }

    @Override @Nonnull protected MapCodec<? extends BaseEntityBlock> codec() { return MapCodec.unit(this); }

    @Override public ContainerDef container() { return container; }

    @Override public BlockDef getDef() { return def; }

    @Override protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(HorizontalDirectionalBlock.FACING);
        Detectors.addProperty(builder);
    }

    @Override protected void onPlace(@Nonnull BlockState state, @Nonnull Level level, @Nonnull BlockPos pos, @Nonnull BlockState oldState, boolean moving) {
        super.onPlace(state, level, pos, oldState, moving);
        Detectors.placed(level, pos, state, oldState, def);
    }

    @Override protected void neighborChanged(@Nonnull BlockState state, @Nonnull Level level, @Nonnull BlockPos pos, @Nonnull Block neighbor, @Nonnull BlockPos from, boolean moving) {
        super.neighborChanged(state, level, pos, neighbor, from, moving);
        Detectors.neighborChanged(level, pos, state, def);
    }

    @Override @Nonnull public BlockState getStateForPlacement(@Nonnull BlockPlaceContext context) { return defaultBlockState().setValue(HorizontalDirectionalBlock.FACING, context.getHorizontalDirection().getOpposite()); }

    @Override @Nonnull protected BlockState rotate(BlockState state, Rotation rotation) { return state.setValue(HorizontalDirectionalBlock.FACING, rotation.rotate(state.getValue(HorizontalDirectionalBlock.FACING))); }

    @Override @Nonnull protected BlockState mirror(BlockState state, Mirror mirror) { return state.setValue(HorizontalDirectionalBlock.FACING, mirror.getRotation(state.getValue(HorizontalDirectionalBlock.FACING)).rotate(state.getValue(HorizontalDirectionalBlock.FACING))); }

    @Override @Nonnull protected RenderShape getRenderShape(@Nonnull BlockState state) { return container.drawn() ? RenderShape.ENTITYBLOCK_ANIMATED : RenderShape.MODEL; }

    @Override @Nonnull protected VoxelShape getShape(@Nonnull BlockState state, @Nonnull BlockGetter level, @Nonnull BlockPos pos, @Nonnull CollisionContext context) { return shape == null ? super.getShape(state, level, pos, context) : shape; }

    @Override @Nonnull public BlockEntity newBlockEntity(@Nonnull BlockPos pos, @Nonnull BlockState state) { return new ContentContainerBlockEntity(pos, state); }

    @Override @Nullable public <T extends BlockEntity> BlockEntityTicker<T> getTicker(@Nonnull Level level, @Nonnull BlockState state, @Nonnull BlockEntityType<T> type) {
        if (!level.isClientSide()) { return container.ender() && container.enderAutomation() ? createTickerHelper(type, ContentContainers.TYPE.get(), ContentContainerBlockEntity::storeTick) : null; }
        if (!container.drawn()) { return null; }
        return createTickerHelper(type, ContentContainers.TYPE.get(), ContentContainerBlockEntity::lidTick);
    }

    @Override @Nonnull protected InteractionResult useWithoutItem(@Nonnull BlockState state, @Nonnull Level level, @Nonnull BlockPos pos, @Nonnull Player player, @Nonnull BlockHitResult hit) {
        if (level.isClientSide()) { return InteractionResult.SUCCESS; }
        if (!(level.getBlockEntity(pos) instanceof ContentContainerBlockEntity held) || !(player instanceof ServerPlayer server)) { return InteractionResult.PASS; }
        if (!held.opens(server, ContainerLinks.wears(this))) { return InteractionResult.CONSUME; }
        if (ScriptEventHandlers.containerOpen(server, pos, String.valueOf(BuiltInRegistries.BLOCK.getKey(this)))) { return InteractionResult.CONSUME; }
        server.openMenu(held, extra -> ContentContainerMenu.write(extra, held.shape()));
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

    @Override @Nonnull protected List<ItemStack> getDrops(@Nonnull BlockState state, @Nonnull LootParams.Builder params) {
        if (!container.keepContents()) {
            ItemStack back = ContainerLinks.dropFor(this);
            if (back.getItem() == asItem()) { return super.getDrops(state, params); }
            return List.of(params.getOptionalParameter(LootContextParams.BLOCK_ENTITY) instanceof ContentContainerBlockEntity held ? held.worn(back) : back);
        }
        LootParams loot = params.withParameter(LootContextParams.BLOCK_STATE, state).create(LootContextParamSets.BLOCK);
        return CommonHooks.modifyLoot(getLootTable().location(), new ObjectArrayList<>(), new LootContext.Builder(loot).create(Optional.empty()));
    }

    @Override protected void onRemove(@Nonnull BlockState state, @Nonnull Level level, @Nonnull BlockPos pos, @Nonnull BlockState replaced, boolean moving) {
        if (state.is(replaced.getBlock())) { return; }
        if (level.getBlockEntity(pos) instanceof ContentContainerBlockEntity held) {
            if (ContentContainerUpgrades.dropsOnRemove()) {
                if (container.keepContents() && held.keeps()) { popResource(level, pos, held.kept(ContainerLinks.dropFor(this))); }
                else { Containers.dropContents(level, pos, held); }
            }
            level.updateNeighbourForOutputSignal(pos, this);
        }
        if (ContentContainerUpgrades.dropsOnRemove()) { ContentDrops.removed(level, pos, state, replaced); }
        super.onRemove(state, level, pos, replaced, moving);
    }

    @Override public int getExpDrop(@Nonnull BlockState state, @Nonnull LevelAccessor level, @Nonnull BlockPos pos, @Nullable BlockEntity blockEntity, @Nullable Entity breaker, @Nonnull ItemStack tool) { return ContentBlock.experience(def, expDrop, level, breaker); }

    @Override @Nonnull public TriState canSustainPlant(@Nonnull BlockState state, @Nonnull BlockGetter level, @Nonnull BlockPos soilPosition, @Nonnull Direction facing, @Nonnull BlockState plant) { return ContentBlock.sustains(def, facing, plant); }

    @Override protected boolean hasAnalogOutputSignal(@Nonnull BlockState state) { return true; }

    @Override protected int getAnalogOutputSignal(@Nonnull BlockState state, @Nonnull Level level, @Nonnull BlockPos pos) { return ContentContainerBlockEntity.comparatorOutput(level.getBlockEntity(pos)); }

    @Override protected boolean triggerEvent(@Nonnull BlockState state, @Nonnull Level level, @Nonnull BlockPos pos, int id, int value) {
        super.triggerEvent(state, level, pos, id, value);
        BlockEntity held = level.getBlockEntity(pos);
        return held != null && held.triggerEvent(id, value);
    }
}
