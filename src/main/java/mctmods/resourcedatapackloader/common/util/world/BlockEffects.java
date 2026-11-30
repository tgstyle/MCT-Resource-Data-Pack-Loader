package mctmods.resourcedatapackloader.common.util.world;

import mctmods.resourcedatapackloader.common.blocks.ContentSetup;
import mctmods.resourcedatapackloader.common.blocks.IContentBlock;
import mctmods.resourcedatapackloader.common.blocks.IVariantBlock;
import mctmods.resourcedatapackloader.common.pack.definitions.blocks.AmbientParticleDef;
import mctmods.resourcedatapackloader.common.pack.definitions.blocks.BlockDef;
import mctmods.resourcedatapackloader.common.pack.definitions.blocks.BlockVariant;
import mctmods.resourcedatapackloader.common.pack.definitions.blocks.ContactDamageDef;
import mctmods.resourcedatapackloader.common.util.entity.DamageSources;

import java.util.List;
import java.util.Random;
import javax.annotation.Nullable;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public final class BlockEffects {
    private BlockEffects() {}

    public static void hurt(ContactDamageDef contact, Entity entity) {
        if (contact.amount <= 0.0F || !(entity instanceof EntityLivingBase) || entity.ticksExisted % contact.every != 0) { return; }
        if (contact.skipsFireImmune && entity.isImmuneToFire()) { return; }
        entity.attackEntityFrom(DamageSources.source(contact.damageType), contact.amount);
    }

    @Nullable public static ContactDamageDef contact(IBlockState state) {
        Block block = state.getBlock();
        if (!(block instanceof IContentBlock)) { return null; }
        BlockDef def = ((IContentBlock) block).getDef();
        ContactDamageDef own = variant(block, def, state).contactDamage;
        return own != null ? own : def.contactDamage;
    }

    public static void display(IBlockState state, World world, BlockPos pos, Random rand) {
        Block block = state.getBlock();
        if (!(block instanceof IContentBlock)) { return; }
        BlockDef def = ((IContentBlock) block).getDef();
        List<AmbientParticleDef> own = variant(block, def, state).particles;
        List<AmbientParticleDef> list = own != null ? own : def.particles;
        if (list == null || list.isEmpty()) { return; }
        AxisAlignedBB box = state.getBoundingBox(world, pos);
        for (AmbientParticleDef each : list) {
            if (rand.nextFloat() >= each.chance) { continue; }
            for (int made = 0; made < each.count; made++) {
                double x = pos.getX() + 0.5 + (rand.nextDouble() * 2.0 - 1.0) * each.spread;
                double y = pos.getY() + box.maxY + rand.nextDouble() * each.spread;
                double z = pos.getZ() + 0.5 + (rand.nextDouble() * 2.0 - 1.0) * each.spread;
                world.spawnParticle(each.type, x, y, z, 0.0, 0.0, 0.0);
            }
        }
    }

    private static BlockVariant variant(Block block, BlockDef def, IBlockState state) {
        if (block instanceof IVariantBlock) { return ContentSetup.variantOf(def, ((IVariantBlock) block).getVariantProperty(), state); }
        return def.at(0);
    }
}
