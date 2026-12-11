package mctmods.resourcedatapackloader.common.entities;

import mctmods.resourcedatapackloader.common.entities.made.PackBehavior;
import mctmods.resourcedatapackloader.common.entities.made.PackSounds;
import mctmods.resourcedatapackloader.common.pack.definitions.entities.EntityVariantDef;
import mctmods.resourcedatapackloader.common.pack.definitions.entities.LauncherDef;

import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;

public final class ProjectileLaunchers {
    private ProjectileLaunchers() {}

    public static boolean any() {
        for (EntityVariantDef def : ContentEntities.variants()) {
            if (def.type() != null && !def.type().launchers.isEmpty()) { return true; }
        }
        return false;
    }

    public static void onUse(PlayerInteractEvent.RightClickItem event) {
        if (event.getLevel().isClientSide()) { return; }
        ItemStack held = event.getItemStack();
        if (held.isEmpty()) { return; }
        for (EntityVariantDef def : ContentEntities.variants()) {
            if (def.type() == null) { continue; }
            for (LauncherDef launcher : def.type().launchers) {
                if (PackBehavior.item(launcher.item()) != held.getItem()) { continue; }
                fire(event, def, launcher, held);
                return;
            }
        }
    }

    private static void fire(PlayerInteractEvent.RightClickItem event, EntityVariantDef def, LauncherDef launcher, ItemStack held) {
        Player player = event.getEntity();
        event.setCanceled(true);
        if (player.getCooldowns().isOnCooldown(held)) {
            event.setCancellationResult(InteractionResult.FAIL);
            return;
        }
        event.setCancellationResult(InteractionResult.SUCCESS);
        Level level = event.getLevel();
        EntityType<?> type = ContentEntities.types().get(def.key());
        Entity shot = type == null ? null : type.create(level, EntitySpawnReason.SPAWN_ITEM_USE);
        if (!(shot instanceof Projectile projectile)) { return; }
        projectile.setPos(player.getX(), player.getEyeY() - 0.1D, player.getZ());
        projectile.setOwner(player);
        projectile.shootFromRotation(player, player.getXRot(), player.getYRot(), 0.0F, launcher.velocity(), launcher.inaccuracy());
        level.addFreshEntity(projectile);
        if (launcher.cooldown() > 0) { player.getCooldowns().addCooldown(held, launcher.cooldown()); }
        if (launcher.consume() && !player.getAbilities().instabuild) { held.shrink(1); }
        SoundEvent sound = launcher.sound().isEmpty() ? null : PackSounds.find(launcher.sound(), def.key());
        if (sound != null) { level.playSound(null, player.getX(), player.getY(), player.getZ(), sound, SoundSource.PLAYERS, 1.0F, 1.0F); }
    }
}
