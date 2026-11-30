package mctmods.resourcedatapackloader.common.blocks.portal;

import mctmods.resourcedatapackloader.common.blocks.ContentBlock;
import mctmods.resourcedatapackloader.common.cards.CardEvents;
import mctmods.resourcedatapackloader.common.cards.CardRule;
import mctmods.resourcedatapackloader.common.gates.ContentGates;
import mctmods.resourcedatapackloader.common.gates.ContentTeleporter;
import mctmods.resourcedatapackloader.common.gates.PortalStorage;
import mctmods.resourcedatapackloader.common.pack.definitions.blocks.BlockDef;
import mctmods.resourcedatapackloader.common.pack.definitions.portals.GateDef;
import mctmods.resourcedatapackloader.common.pack.definitions.portals.PortalDef;
import mctmods.resourcedatapackloader.common.portals.ContentPortals;
import mctmods.resourcedatapackloader.common.portals.PortalAccess;
import mctmods.resourcedatapackloader.common.portals.PortalFit;
import mctmods.resourcedatapackloader.common.scripts.ScriptEventHandlers;
import mctmods.resourcedatapackloader.common.sounds.ContentSounds;
import mctmods.resourcedatapackloader.common.util.PlayerLogout;
import mctmods.resourcedatapackloader.core.util.ContentLog;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Explosion;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

@SuppressWarnings("deprecation") public final class ContentPortalBlock extends ContentBlock {
    public static final EnumProperty<Direction.Axis> AXIS = BlockStateProperties.AXIS;
    private static final VoxelShape ALONG_X = Block.box(0.0D, 0.0D, 6.0D, 16.0D, 16.0D, 10.0D);
    private static final VoxelShape ALONG_Z = Block.box(6.0D, 0.0D, 0.0D, 10.0D, 16.0D, 16.0D);
    private static final VoxelShape FLAT = Block.box(0.0D, 6.0D, 0.0D, 16.0D, 10.0D, 16.0D);
    private static final Map<UUID, Long> RECENT = PlayerLogout.track(new HashMap<>());
    private final PortalDef portal;

    public ContentPortalBlock(BlockDef def, PortalDef portal, Properties properties) {
        super(def, properties);
        this.portal = portal;
        registerDefaultState(stateDefinition.any().setValue(AXIS, Direction.Axis.X));
    }

    public BlockState oriented(PortalFit fit) { return defaultBlockState().setValue(AXIS, fit.flat() ? Direction.Axis.Y : fit.alongX() ? Direction.Axis.X : Direction.Axis.Z); }

    @Override protected void createBlockStateDefinition(@Nonnull StateDefinition.Builder<Block, BlockState> builder) { builder.add(AXIS); }

    @Override @Nonnull public VoxelShape getShape(@Nonnull BlockState state, @Nonnull BlockGetter level, @Nonnull BlockPos pos, @Nonnull CollisionContext context) {
        if (getDef().bounds() != null) { return super.getShape(state, level, pos, context); }
        if (getDef().fullCube()) { return Shapes.block(); }
        return switch (state.getValue(AXIS)) {
            case Y -> FLAT;
            case Z -> ALONG_Z;
            default -> ALONG_X;
        };
    }

    @Override @Nonnull public VoxelShape getCollisionShape(@Nonnull BlockState state, @Nonnull BlockGetter level, @Nonnull BlockPos pos, @Nonnull CollisionContext context) { return portal.walkIn() ? Shapes.empty() : getShape(state, level, pos, context); }

    @Override public void onPlace(@Nonnull BlockState state, @Nonnull Level level, @Nonnull BlockPos pos, @Nonnull BlockState old, boolean moving) { if (level instanceof ServerLevel server && !old.is(this)) { PortalStorage.add(server, pos, null); } }

    @Override public void setPlacedBy(@Nonnull Level level, @Nonnull BlockPos pos, @Nonnull BlockState state, @Nullable LivingEntity placer, @Nonnull ItemStack stack) { if (level instanceof ServerLevel server) { PortalStorage.add(server, pos, placer instanceof Player ? placer.getUUID() : null); } }

    @Override public void onRemove(@Nonnull BlockState state, @Nonnull Level level, @Nonnull BlockPos pos, @Nonnull BlockState replaced, boolean moving) {
        if (level instanceof ServerLevel server && !replaced.is(this)) { PortalStorage.remove(server, pos); }
        super.onRemove(state, level, pos, replaced, moving);
    }

    @Override public boolean onDestroyedByPlayer(@Nonnull BlockState state, @Nonnull Level level, @Nonnull BlockPos pos, @Nonnull Player player, boolean willHarvest, @Nonnull FluidState fluid) {
        if (level instanceof ServerLevel server && !mayBreak(server, pos, player)) {
            player.displayClientMessage(Component.translatable("rdpl.portal.owned"), true);
            return false;
        }
        return super.onDestroyedByPlayer(state, level, pos, player, willHarvest, fluid);
    }

    @Override public boolean canDropFromExplosion(@Nonnull BlockState state, @Nonnull BlockGetter level, @Nonnull BlockPos pos, @Nonnull Explosion explosion) { return !portal.owned(); }

    @Override public void onBlockExploded(@Nonnull BlockState state, @Nonnull Level level, @Nonnull BlockPos pos, @Nonnull Explosion explosion) {
        if (level instanceof ServerLevel server && owned(server, pos)) { return; }
        super.onBlockExploded(state, level, pos, explosion);
    }

    @Override public float getExplosionResistance(@Nonnull BlockState state, @Nonnull BlockGetter level, @Nonnull BlockPos pos, @Nonnull Explosion explosion) {
        if (level instanceof ServerLevel server && owned(server, pos)) { return Float.MAX_VALUE; }
        return super.getExplosionResistance(state, level, pos, explosion);
    }

    private boolean owned(ServerLevel level, BlockPos pos) { return portal.owned() && PortalStorage.owner(level, pos) != null; }

    private boolean mayBreak(ServerLevel level, BlockPos pos, Player player) {
        if (!portal.owned() || player.isCreative()) { return true; }
        UUID owner = PortalStorage.owner(level, pos);
        return owner == null || owner.equals(player.getUUID());
    }

    @Override public void entityInside(@Nonnull BlockState state, @Nonnull Level level, @Nonnull BlockPos pos, @Nonnull Entity entity) {
        if (level.isClientSide() || !portal.walkIn() || !portal.entities().admits(entity)) { return; }
        travel(entity, state, pos);
    }

    @Override @Nonnull public InteractionResult use(@Nonnull BlockState state, @Nonnull Level level, @Nonnull BlockPos pos, @Nonnull Player player, @Nonnull InteractionHand hand, @Nonnull BlockHitResult hit) {
        if (player instanceof ServerPlayer server) { travel(server, state, pos); }
        return InteractionResult.SUCCESS;
    }

    @Override public void neighborChanged(@Nonnull BlockState state, @Nonnull Level level, @Nonnull BlockPos pos, @Nonnull Block block, @Nonnull BlockPos from, boolean moving) {
        super.neighborChanged(state, level, pos, block, from, moving);
        if (level.isClientSide()) { return; }
        ContentPortals.Binding binding = ContentPortals.forBlock(this);
        if (binding == null || ContentPortals.standing(level, pos, binding)) { return; }
        ContentLog.LOGGER.debug("The frame around the portal at {} no longer holds, so it goes out", pos);
        level.removeBlock(pos, false);
    }

    private void travel(Entity entity, BlockState state, BlockPos pos) {
        ServerPlayer player = entity instanceof ServerPlayer server ? server : null;
        if (entity instanceof Player && player == null || entity.isRemoved()) { return; }
        if (recently(entity)) { return; }
        ContentPortals.Binding binding = ContentPortals.forBlock(this);
        PortalFit fit = binding == null ? null : ContentPortals.fitAt(entity.level(), pos, binding);
        if (entity.isVehicle() && player == null || entity.isPassenger() && (player == null || !portal.mounted())) {
            if (player != null) { player.displayClientMessage(Component.translatable("rdpl.portal.mounted"), true); }
            return;
        }
        if (portal.useRange() > 0 && !near(entity, pos, fit, state.getValue(AXIS) == Direction.Axis.Y)) {
            if (player != null) { player.displayClientMessage(Component.translatable("rdpl.portal.far"), true); }
            return;
        }
        if (player != null && !PortalAccess.admits(player.serverLevel(), pos, portal, player)) {
            player.displayClientMessage(Component.translatable("rdpl.portal.owned"), true);
            return;
        }
        GateDef gate = portal.gate().isEmpty() || player == null ? null : ContentGates.find(portal.gate());
        if (gate != null && !ContentGates.admits(player, gate)) {
            ContentGates.refuse(player, gate);
            return;
        }
        ResourceLocation here = entity.level().dimension().location();
        ResourceLocation target = ContentTeleporter.target(entity, portal);
        if (target.equals(here)) { return; }
        if (player != null) {
            String id = getDef().key().toString();
            ScriptEventHandlers.portalTravel(player, pos, id);
            CardEvents.portal(player, CardRule.PORTAL_TRAVEL, id);
        }
        sound(entity);
        stamp(entity);
        ContentTeleporter.travel(entity, portal, state, pos, binding == null || binding.portal().noReturn() ? null : fit);
    }

    private void stamp(Entity entity) {
        if (entity instanceof Player) { RECENT.put(entity.getUUID(), entity.level().getGameTime()); }
        else { entity.setPortalCooldown(portal.cooldown()); }
    }

    private boolean near(Entity entity, BlockPos pos, @Nullable PortalFit fit, boolean flat) {
        List<BlockPos> holes = fit == null || fit.holes().isEmpty() ? List.of(pos) : fit.holes();
        int low = Integer.MAX_VALUE;
        int high = Integer.MIN_VALUE;
        for (BlockPos hole : holes) {
            low = Math.min(low, hole.getY());
            high = Math.max(high, hole.getY());
        }
        if (flat) { high++; }
        int feet = entity.blockPosition().getY();
        if (feet < low || feet > high) { return false; }
        double reach = (double) portal.useRange() * portal.useRange();
        for (BlockPos hole : holes) {
            double dx = entity.getX() - (hole.getX() + 0.5D);
            double dz = entity.getZ() - (hole.getZ() + 0.5D);
            if (dx * dx + dz * dz <= reach) { return true; }
        }
        return false;
    }

    private boolean recently(Entity entity) {
        if (!(entity instanceof Player)) { return entity.isOnPortalCooldown(); }
        Long last = RECENT.get(entity.getUUID());
        if (last == null) { return false; }
        long since = entity.level().getGameTime() - last;
        return since >= 0L && since < portal.cooldown();
    }

    private void sound(Entity entity) {
        if (portal.sound().isEmpty()) { return; }
        SoundEvent event = ContentSounds.find(portal.sound());
        if (event == null) { return; }
        entity.level().playSound(null, entity.blockPosition(), event, SoundSource.BLOCKS, 1.0F, 1.0F);
    }
}
