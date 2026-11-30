package mctmods.resourcedatapackloader.common.blocks;

import mctmods.resourcedatapackloader.common.pack.definitions.blocks.BlockDef;
import mctmods.resourcedatapackloader.common.pack.definitions.blocks.BlockVariant;
import mctmods.resourcedatapackloader.common.pack.definitions.blocks.ContactDamageDef;
import mctmods.resourcedatapackloader.common.pack.loading.ContentRegistry;
import mctmods.resourcedatapackloader.common.pack.loading.Registered;
import mctmods.resourcedatapackloader.common.util.world.BlockEffects;

import net.minecraft.block.Block;
import net.minecraft.block.BlockFence;
import net.minecraft.block.BlockFenceGate;
import net.minecraft.block.BlockWall;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraftforge.event.entity.living.LivingEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

public final class BlockContactEvents {
    private BlockContactEvents() {}

    public static boolean enabled() {
        for (Registered<Block, BlockDef> entry : ContentRegistry.definedBlocks()) {
            if (entry.def.contactDamage != null) { return true; }
            for (BlockVariant variant : entry.def.byMeta) { if (variant != null && variant.contactDamage != null) { return true; } }
        }
        return false;
    }

    @SubscribeEvent public static void onLivingUpdate(LivingEvent.LivingUpdateEvent event) {
        EntityLivingBase entity = event.getEntityLiving();
        if (entity.world.isRemote || !entity.onGround || entity.isRiding() || entity instanceof EntityLiving && ((EntityLiving) entity).isAIDisabled()) { return; }
        EntityPlayer player = entity instanceof EntityPlayer ? (EntityPlayer) entity : null;
        if (player != null && (player.isSpectator() || player.capabilities.isFlying)) { return; }
        BlockPos pos = new BlockPos(MathHelper.floor(entity.posX), MathHelper.floor(entity.posY - 0.2F), MathHelper.floor(entity.posZ));
        IBlockState state = entity.world.getBlockState(pos);
        if (state.getMaterial() == Material.AIR) {
            IBlockState below = entity.world.getBlockState(pos.down());
            Block block = below.getBlock();
            if (block instanceof BlockFence || block instanceof BlockWall || block instanceof BlockFenceGate) { state = below; }
        }
        ContactDamageDef contact = BlockEffects.contact(state);
        if (contact == null || contact.sneakSafe && player != null && player.isSneaking()) { return; }
        BlockEffects.hurt(contact, entity);
    }
}
