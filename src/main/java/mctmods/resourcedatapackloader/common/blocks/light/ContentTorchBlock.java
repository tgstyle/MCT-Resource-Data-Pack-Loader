package mctmods.resourcedatapackloader.common.blocks.light;

import mctmods.resourcedatapackloader.common.pack.definitions.blocks.BlockDef;
import mctmods.resourcedatapackloader.common.util.block.EnchantPower;
import mctmods.resourcedatapackloader.common.util.world.BlockEffects;

import javax.annotation.Nonnull;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.TorchBlock;
import net.minecraft.world.level.block.state.BlockState;

public final class ContentTorchBlock extends TorchBlock {
    private final BlockDef def;
    private final ParticleOptions flame;

    public ContentTorchBlock(BlockDef def, Properties properties) {
        super(ParticleTypes.FLAME, properties);
        this.def = def;
        this.flame = flame(def);
    }

    static ParticleOptions flame(BlockDef def) {
        if (!BlockDef.PARTICLE_COLORED.equals(def.torchParticle())) { return ParticleTypes.FLAME; }
        int color = def.torchColor();
        return new DustParticleOptions(color, 1.0F);
    }

    static void spawn(BlockDef def, ParticleOptions flame, Level level, double x, double y, double z) {
        if (def.torchSmoke()) { level.addParticle(ParticleTypes.SMOKE, x, y, z, 0.0D, 0.0D, 0.0D); }
        if (!BlockDef.PARTICLE_NONE.equals(def.torchParticle())) { level.addParticle(flame, x, y, z, 0.0D, 0.0D, 0.0D); }
    }

    @Override public float getEnchantPowerBonus(@Nonnull BlockState state, @Nonnull BlockGetter level, @Nonnull BlockPos pos) { return EnchantPower.of(def); }

    @Override public void animateTick(@Nonnull BlockState state, @Nonnull Level level, @Nonnull BlockPos pos, @Nonnull RandomSource random) {
        BlockEffects.display(state, level, pos, random);
        spawn(def, flame, level, pos.getX() + 0.5D, pos.getY() + 0.7D, pos.getZ() + 0.5D);
    }
}
