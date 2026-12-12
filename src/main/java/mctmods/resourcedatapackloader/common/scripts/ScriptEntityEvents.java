package mctmods.resourcedatapackloader.common.scripts;

import mctmods.resourcedatapackloader.common.pack.definitions.scripts.ScriptEventDef;
import mctmods.resourcedatapackloader.common.util.Lists;

import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.entity.ProjectileImpactEvent;
import net.neoforged.neoforge.event.tick.LevelTickEvent;

public final class ScriptEntityEvents {
    private static final Map<Entity, Set<Object>> CANCELED = new WeakHashMap<>();
    private ScriptEntityEvents() {}

    @SubscribeEvent(priority = EventPriority.LOW) public static void onLevelTick(LevelTickEvent.Post event) {
        if (!(event.getLevel() instanceof ServerLevel level) || !ScriptEvents.has(ScriptEventDef.ENTITY_TICK)) { return; }
        long time = level.getGameTime();
        if (ScriptEvents.idle(ScriptEventDef.ENTITY_TICK, time)) { return; }
        String dimension = level.dimension().location().toString();
        for (Entity entity : Lists.collect(level.getAllEntities(), candidate -> !(candidate instanceof Player), candidate -> candidate)) {
            if (entity.isRemoved()) { continue; }
            ScriptEventHandlers.fireWith(ScriptEventDef.ENTITY_TICK, level, entity.blockPosition(), null, entity, ItemStack.EMPTY, null, ScriptEvents.ENTITY, entity, "tick", time, "dimension", dimension);
        }
    }

    @SubscribeEvent(priority = EventPriority.LOW) public static void onImpact(ProjectileImpactEvent event) {
        Projectile projectile = event.getProjectile();
        if (!(projectile.level() instanceof ServerLevel level) || !ScriptEvents.has(ScriptEventDef.PROJECTILE_HIT)) { return; }
        HitResult result = event.getRayTraceResult();
        Entity target = result instanceof EntityHitResult hit ? hit.getEntity() : null;
        BlockPos pos = target != null ? target.blockPosition() : result instanceof BlockHitResult hit ? hit.getBlockPos() : BlockPos.containing(result.getLocation());
        Object key = target != null ? target.getUUID() : (Object) pos.asLong();
        Set<Object> seen = CANCELED.get(projectile);
        if (seen != null && seen.contains(key)) {
            event.setCanceled(true);
            return;
        }
        Entity shooter = projectile.getOwner();
        Player player = shooter instanceof Player owner ? owner : null;
        if (ScriptEventHandlers.fireWith(ScriptEventDef.PROJECTILE_HIT, level, pos, null, projectile, ItemStack.EMPTY, player, ScriptEvents.ENTITY, projectile, "shooter", shooter, "target", target, "hit", target != null ? "entity" : "block", ScriptEvents.POS, pos)) {
            CANCELED.computeIfAbsent(projectile, p -> new HashSet<>()).add(key);
            event.setCanceled(true);
        }
    }

    public static boolean passingThrough(Entity projectile) {
        Set<Object> seen = projectile.level() instanceof ServerLevel ? CANCELED.get(projectile) : null;
        return seen != null && !seen.isEmpty();
    }
}
