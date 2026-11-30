package mctmods.resourcedatapackloader.common.blocks;

import mctmods.resourcedatapackloader.common.pack.definitions.blocks.BlockDef;
import mctmods.resourcedatapackloader.common.pack.definitions.blocks.BlockVariant;
import mctmods.resourcedatapackloader.common.pack.definitions.blocks.ContactDamageDef;
import mctmods.resourcedatapackloader.common.pack.loading.ContentRegistry;
import mctmods.resourcedatapackloader.common.util.world.BlockEffects;

import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.FenceBlock;
import net.minecraft.world.level.block.FenceGateBlock;
import net.minecraft.world.level.block.WallBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.event.entity.living.LivingEvent;

public final class BlockContactEvents {
    private BlockContactEvents() {}

    public static boolean enabled() {
        for (BlockDef def : ContentRegistry.blockDefs()) {
            if (def.contactDamage() != null) { return true; }
            for (BlockVariant variant : def.variants()) {
                if (variant != null && variant.contactDamage() != null) { return true; }
            }
        }
        return false;
    }

    public static void onLivingTick(LivingEvent.LivingTickEvent event) {
        LivingEntity entity = event.getEntity();
        if (entity.level().isClientSide() || !entity.onGround() || entity.isPassenger() || entity instanceof Mob mob && mob.isNoAi()) { return; }
        Player player = entity instanceof Player found ? found : null;
        if (player != null && (player.isSpectator() || player.getAbilities().flying)) { return; }
        BlockPos pos = BlockPos.containing(entity.getX(), Mth.floor(entity.getY() - 0.2F), entity.getZ());
        BlockState state = entity.level().getBlockState(pos);
        if (state.isAir()) {
            BlockState below = entity.level().getBlockState(pos.below());
            Block block = below.getBlock();
            if (block instanceof FenceBlock || block instanceof WallBlock || block instanceof FenceGateBlock) { state = below; }
        }
        ContactDamageDef contact = BlockEffects.contact(state);
        if (contact == null || contact.sneakSafe() && player != null && player.isShiftKeyDown()) { return; }
        BlockEffects.hurt(contact, entity);
    }
}
