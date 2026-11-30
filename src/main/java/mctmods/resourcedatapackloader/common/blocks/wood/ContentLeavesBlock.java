package mctmods.resourcedatapackloader.common.blocks.wood;

import mctmods.resourcedatapackloader.common.pack.definitions.blocks.BlockDef;
import mctmods.resourcedatapackloader.common.util.block.EnchantPower;
import mctmods.resourcedatapackloader.common.util.world.BlockEffects;
import mctmods.resourcedatapackloader.core.util.LineCompat;

import javax.annotation.Nonnull;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;

public final class ContentLeavesBlock extends LineCompat.LeavesBase {
    private final BlockDef def;

    public ContentLeavesBlock(BlockDef def, Properties properties) {
        super(properties);
        this.def = def;
    }

    public boolean solidLayer() { return "solid".equals(def.renderLayer()); }

    @Override public float getEnchantPowerBonus(@Nonnull BlockState state, @Nonnull BlockGetter level, @Nonnull BlockPos pos) { return EnchantPower.of(def); }

    @Override public void animateTick(@Nonnull BlockState state, @Nonnull Level level, @Nonnull BlockPos pos, @Nonnull RandomSource random) {
        super.animateTick(state, level, pos, random);
        BlockEffects.display(state, level, pos, random);
    }

    @Override protected boolean skipRendering(@Nonnull BlockState state, @Nonnull BlockState adjacent, @Nonnull Direction direction) { return def.opaque() && adjacent.is(this) || super.skipRendering(state, adjacent, direction); }
}
