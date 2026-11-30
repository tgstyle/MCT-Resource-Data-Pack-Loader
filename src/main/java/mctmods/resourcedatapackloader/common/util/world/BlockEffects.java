package mctmods.resourcedatapackloader.common.util.world;

import mctmods.resourcedatapackloader.common.pack.definitions.blocks.AmbientParticleDef;
import mctmods.resourcedatapackloader.common.pack.definitions.blocks.ContactDamageDef;
import mctmods.resourcedatapackloader.common.pack.loading.ContentRegistry;
import mctmods.resourcedatapackloader.common.util.entity.DamageSources;

import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.VoxelShape;

public final class BlockEffects {
    private BlockEffects() {}

    public static void hurt(ContactDamageDef contact, Entity entity) {
        if (contact.amount() <= 0.0F || !(entity instanceof LivingEntity) || entity.tickCount % contact.every() != 0) { return; }
        if (contact.skipsFireImmune() && entity.fireImmune()) { return; }
        if (entity.level() instanceof ServerLevel level) { entity.hurtServer(level, DamageSources.source(level, contact.damageType(), "A block contact damage"), contact.amount()); }
    }

    @Nullable public static ContactDamageDef contact(BlockState state) {
        ContentRegistry.BlockEntry entry = ContentRegistry.entry(state.getBlock());
        if (entry == null) { return null; }
        ContactDamageDef own = entry.variant().contactDamage();
        return own != null ? own : entry.def().contactDamage();
    }

    public static void display(BlockState state, Level level, BlockPos pos, RandomSource random) {
        ContentRegistry.BlockEntry entry = ContentRegistry.entry(state.getBlock());
        if (entry == null) { return; }
        List<AmbientParticleDef> own = entry.variant().particles();
        List<AmbientParticleDef> list = own != null ? own : entry.def().particles();
        if (list == null || list.isEmpty()) { return; }
        VoxelShape shape = state.getShape(level, pos);
        double top = shape.isEmpty() ? 1.0D : shape.max(Direction.Axis.Y);
        for (AmbientParticleDef each : list) {
            if (random.nextFloat() >= each.chance()) { continue; }
            for (int made = 0; made < each.count(); made++) {
                double x = pos.getX() + 0.5D + (random.nextDouble() * 2.0D - 1.0D) * each.spread();
                double y = pos.getY() + top + random.nextDouble() * each.spread();
                double z = pos.getZ() + 0.5D + (random.nextDouble() * 2.0D - 1.0D) * each.spread();
                level.addParticle(each.type(), x, y, z, 0.0D, 0.0D, 0.0D);
            }
        }
    }
}
