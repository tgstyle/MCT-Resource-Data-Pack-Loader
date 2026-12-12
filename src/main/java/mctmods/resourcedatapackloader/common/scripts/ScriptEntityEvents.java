package mctmods.resourcedatapackloader.common.scripts;

import mctmods.resourcedatapackloader.common.pack.definitions.scripts.ScriptEventDef;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import javax.annotation.Nullable;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.projectile.EntityArrow;
import net.minecraft.entity.projectile.EntityFireball;
import net.minecraft.entity.projectile.EntityThrowable;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.world.World;
import net.minecraftforge.event.entity.ProjectileImpactEvent;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;

public final class ScriptEntityEvents {
    private ScriptEntityEvents() {}

    @SubscribeEvent(priority = EventPriority.LOW) public static void onWorldTick(TickEvent.WorldTickEvent event) {
        World world = event.world;
        if (event.phase != TickEvent.Phase.END || world.isRemote || !ScriptEvents.has(ScriptEventDef.ENTITY_TICK)) { return; }
        long time = world.getTotalWorldTime();
        if (ScriptEvents.idle(ScriptEventDef.ENTITY_TICK, time)) { return; }
        int dimension = world.provider.getDimension();
        for (Entity entity : new ArrayList<>(world.loadedEntityList)) {
            if (entity instanceof EntityPlayer || entity.isDead) { continue; }
            ScriptEventHandlers.fireWith(ScriptEventDef.ENTITY_TICK, world, entity.getPosition(), null, entity, ItemStack.EMPTY, null, ScriptEvents.ENTITY, entity, "tick", time, "dimension", dimension);
        }
    }

    private static final Map<Entity, Set<Object>> CANCELED = new WeakHashMap<>();

    @SubscribeEvent(priority = EventPriority.LOW) public static void onImpact(ProjectileImpactEvent event) {
        Entity projectile = event.getEntity();
        World world = projectile.world;
        if (world.isRemote || !ScriptEvents.has(ScriptEventDef.PROJECTILE_HIT)) { return; }
        RayTraceResult result = event.getRayTraceResult();
        Entity target = result.typeOfHit == RayTraceResult.Type.ENTITY ? result.entityHit : null;
        BlockPos pos = target != null ? target.getPosition() : result.getBlockPos();
        Object key = target != null ? target.getUniqueID() : (Object) pos.toLong();
        Set<Object> seen = CANCELED.get(projectile);
        if (seen != null && seen.contains(key)) {
            event.setCanceled(true);
            return;
        }
        Entity shooter = shooter(projectile);
        EntityPlayer player = shooter instanceof EntityPlayer ? (EntityPlayer) shooter : null;
        if (ScriptEventHandlers.fireWith(ScriptEventDef.PROJECTILE_HIT, world, pos, null, projectile, ItemStack.EMPTY, player, ScriptEvents.ENTITY, projectile, "shooter", shooter, "target", target, "hit", target != null ? "entity" : "block", ScriptEvents.POS, pos)) {
            CANCELED.computeIfAbsent(projectile, p -> new HashSet<>()).add(key);
            event.setCanceled(true);
        }
    }

    @Nullable private static Entity shooter(Entity projectile) {
        if (projectile instanceof EntityArrow) { return ((EntityArrow) projectile).shootingEntity; }
        if (projectile instanceof EntityThrowable) { return ((EntityThrowable) projectile).getThrower(); }
        if (projectile instanceof EntityFireball) { return ((EntityFireball) projectile).shootingEntity; }
        return null;
    }
}
