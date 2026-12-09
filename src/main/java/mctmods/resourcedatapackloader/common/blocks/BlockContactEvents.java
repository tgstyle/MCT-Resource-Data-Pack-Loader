package mctmods.resourcedatapackloader.common.blocks;

import mctmods.resourcedatapackloader.common.pack.definitions.blocks.BlockDef;
import mctmods.resourcedatapackloader.common.pack.definitions.blocks.BlockVariant;
import mctmods.resourcedatapackloader.common.pack.definitions.blocks.ContactDamageDef;
import mctmods.resourcedatapackloader.common.pack.loading.ContentRegistry;
import mctmods.resourcedatapackloader.common.pack.loading.Registered;
import mctmods.resourcedatapackloader.common.util.entity.Footing;
import mctmods.resourcedatapackloader.common.util.world.BlockEffects;

import net.minecraft.block.Block;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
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
        ContactDamageDef contact = BlockEffects.contact(Footing.under(entity));
        if (contact == null || contact.sneakSafe && player != null && player.isSneaking()) { return; }
        BlockEffects.hurt(contact, entity);
    }
}
