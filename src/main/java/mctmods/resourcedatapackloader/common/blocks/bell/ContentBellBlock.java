package mctmods.resourcedatapackloader.common.blocks.bell;

import mctmods.resourcedatapackloader.common.bells.ContentBells;
import mctmods.resourcedatapackloader.common.bells.IContentBell;
import mctmods.resourcedatapackloader.common.blocks.bell.logic.ContentBellBlockEntity;
import mctmods.resourcedatapackloader.common.pack.definitions.blocks.BellDef;
import mctmods.resourcedatapackloader.common.pack.definitions.blocks.BlockDef;
import mctmods.resourcedatapackloader.common.scripts.ScriptEventHandlers;
import mctmods.resourcedatapackloader.common.sounds.ContentSounds;
import mctmods.resourcedatapackloader.common.util.block.EnchantPower;
import mctmods.resourcedatapackloader.common.util.world.BlockEffects;
import mctmods.resourcedatapackloader.core.util.LineCompat;

import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.stats.Stats;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.level.redstone.Orientation;
import net.minecraft.world.phys.BlockHitResult;

public final class ContentBellBlock extends LineCompat.BellBase implements IContentBell {
    private static final double HIGHEST_HIT = 0.8124F;
    private static final float RING_VOLUME = 2.0F;
    private static final float RESONATE_VOLUME = 1.0F;
    private final BlockDef def;
    private final BellDef bell;

    public ContentBellBlock(BlockDef def, Properties properties) {
        super(properties);
        this.def = def;
        this.bell = def.bell() == null ? BellDef.PLAIN : def.bell();
    }

    @Override public float getEnchantPowerBonus(@Nonnull BlockState state, @Nonnull BlockGetter level, @Nonnull BlockPos pos) { return EnchantPower.of(def); }

    @Override public void animateTick(@Nonnull BlockState state, @Nonnull Level level, @Nonnull BlockPos pos, @Nonnull RandomSource random) {
        super.animateTick(state, level, pos, random);
        BlockEffects.display(state, level, pos, random);
    }

    @Override public boolean swings() { return bell.swing(); }

    @Override @Nonnull public BlockEntity newBlockEntity(@Nonnull BlockPos pos, @Nonnull BlockState state) { return new ContentBellBlockEntity(pos, state); }

    @Override @Nullable public <T extends BlockEntity> BlockEntityTicker<T> getTicker(@Nonnull Level level, @Nonnull BlockState state, @Nonnull BlockEntityType<T> type) {
        BlockEntityType<ContentBellBlockEntity> bells = ContentBells.TYPE.registeredType();
        return bells == null ? null : createTickerHelper(type, bells, ContentBellBlockEntity::tick);
    }

    @Override @Nonnull protected InteractionResult useWithoutItem(@Nonnull BlockState state, @Nonnull Level level, @Nonnull BlockPos pos, @Nonnull Player player, @Nonnull BlockHitResult hit) { return hit(level, state, hit, player) ? InteractionResult.SUCCESS : InteractionResult.PASS; }

    @Override protected void onProjectileHit(@Nonnull Level level, @Nonnull BlockState state, @Nonnull BlockHitResult hit, @Nonnull Projectile projectile) {
        Entity owner = projectile.getOwner();
        hit(level, state, hit, owner instanceof Player player ? player : null);
    }

    @Override protected void neighborChanged(@Nonnull BlockState state, @Nonnull Level level, @Nonnull BlockPos pos, @Nonnull Block from, @Nullable Orientation orientation, boolean moving) {
        boolean powered = level.hasNeighborSignal(pos);
        if (powered == state.getValue(POWERED)) { return; }
        if (powered) { ring(level, pos, null, null); }
        level.setBlock(pos, state.setValue(POWERED, powered), Block.UPDATE_ALL);
    }

    private boolean hit(Level level, BlockState state, BlockHitResult at, @Nullable Player player) {
        BlockPos pos = at.getBlockPos();
        if (properHit(state, at.getDirection(), at.getLocation().y - pos.getY())) {
            ring(level, pos, at.getDirection(), player);
            if (player != null) { player.awardStat(Stats.BELL_RING); }
            level.gameEvent(player, GameEvent.BLOCK_CHANGE, pos);
            return true;
        }
        return false;
    }

    private static boolean properHit(BlockState state, Direction side, double hitY) {
        if (side.getAxis() == Direction.Axis.Y || hitY > HIGHEST_HIT) { return false; }
        Direction.Axis along = state.getValue(FACING).getAxis();
        return switch (state.getValue(ATTACHMENT)) {
            case FLOOR -> along == side.getAxis();
            case SINGLE_WALL, DOUBLE_WALL -> along != side.getAxis();
            default -> true;
        };
    }

    public void ring(Level level, BlockPos pos, @Nullable Direction side, @Nullable Player player) {
        if (level.isClientSide() || !(level.getBlockEntity(pos) instanceof ContentBellBlockEntity held) || ScriptEventHandlers.bellRing(level, pos, level.getBlockState(pos), player)) { return; }
        held.hit(side == null ? level.getBlockState(pos).getValue(FACING) : side);
        play(level, pos, bell.sound(), RING_VOLUME);
    }

    public void resonate(Level level, BlockPos pos) { play(level, pos, bell.resonateSound(), RESONATE_VOLUME); }

    private static void play(Level level, BlockPos pos, String name, float volume) {
        if (name.isEmpty()) { return; }
        SoundEvent sound = ContentSounds.find(name);
        if (sound != null) { level.playSound(null, pos, sound, SoundSource.BLOCKS, volume, 1.0F); }
    }
}
