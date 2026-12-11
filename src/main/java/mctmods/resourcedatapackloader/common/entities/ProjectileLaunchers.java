package mctmods.resourcedatapackloader.common.entities;

import mctmods.resourcedatapackloader.common.entities.made.PackArrow;
import mctmods.resourcedatapackloader.common.entities.made.PackBehavior;
import mctmods.resourcedatapackloader.common.entities.made.PackSounds;
import mctmods.resourcedatapackloader.common.entities.made.PackThrown;
import mctmods.resourcedatapackloader.common.pack.definitions.entities.EntityVariantDef;
import mctmods.resourcedatapackloader.common.pack.definitions.entities.LauncherDef;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityList;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.SoundEvent;
import net.minecraft.world.World;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

public final class ProjectileLaunchers {
    private ProjectileLaunchers() {}

    public static boolean any() {
        for (EntityVariantDef def : ContentEntities.variants()) {
            if (def.type != null && !def.type.launchers.isEmpty()) { return true; }
        }
        return false;
    }

    @SubscribeEvent public static void onUse(PlayerInteractEvent.RightClickItem event) {
        ItemStack held = event.getItemStack();
        if (held.isEmpty()) { return; }
        for (EntityVariantDef def : ContentEntities.variants()) {
            if (def.type == null) { continue; }
            for (LauncherDef launcher : def.type.launchers) {
                if (PackBehavior.item(launcher.item) != held.getItem()) { continue; }
                fire(event, def, launcher, held);
                return;
            }
        }
    }

    private static void fire(PlayerInteractEvent.RightClickItem event, EntityVariantDef def, LauncherDef launcher, ItemStack held) {
        EntityPlayer player = event.getEntityPlayer();
        event.setCanceled(true);
        if (player.getCooldownTracker().hasCooldown(held.getItem())) {
            event.setCancellationResult(EnumActionResult.FAIL);
            return;
        }
        event.setCancellationResult(EnumActionResult.SUCCESS);
        World world = event.getWorld();
        if (world.isRemote) { return; }
        Entity shot = EntityList.createEntityByIDFromName(def.registryName, world);
        if (shot == null) { return; }
        shot.setPosition(player.posX, player.posY + player.getEyeHeight() - 0.1D, player.posZ);
        if (shot instanceof PackThrown) {
            PackThrown thrown = (PackThrown) shot;
            thrown.setThrower(player);
            thrown.shoot(player, player.rotationPitch, player.rotationYaw, 0.0F, launcher.velocity, launcher.inaccuracy);
        }
        else if (shot instanceof PackArrow) {
            PackArrow arrow = (PackArrow) shot;
            arrow.shootingEntity = player;
            arrow.shoot(player, player.rotationPitch, player.rotationYaw, 0.0F, launcher.velocity, launcher.inaccuracy);
        }
        else { return; }
        world.spawnEntity(shot);
        if (launcher.cooldown > 0) { player.getCooldownTracker().setCooldown(held.getItem(), launcher.cooldown); }
        if (launcher.consume && !player.capabilities.isCreativeMode) { held.shrink(1); }
        SoundEvent sound = launcher.sound.isEmpty() ? null : PackSounds.find(launcher.sound, def.registryName);
        if (sound != null) { world.playSound(null, player.posX, player.posY, player.posZ, sound, SoundCategory.PLAYERS, 1.0F, 1.0F); }
    }
}
