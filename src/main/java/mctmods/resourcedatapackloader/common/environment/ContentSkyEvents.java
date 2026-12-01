package mctmods.resourcedatapackloader.common.environment;

import mctmods.resourcedatapackloader.common.dimension.ContentDimensions;
import mctmods.resourcedatapackloader.common.dimension.ContentEnvironments;
import mctmods.resourcedatapackloader.common.pack.definitions.sky.SkyEventDef;
import mctmods.resourcedatapackloader.common.pack.definitions.worlds.DimensionDef;
import mctmods.resourcedatapackloader.common.util.world.WorldFx;
import mctmods.resourcedatapackloader.core.util.ContentLog;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.event.entity.EntityJoinWorldEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.PlayerEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.registry.ForgeRegistries;

public final class ContentSkyEvents {
    private static final int MINUTE = 1200;
    private static final double NEAR = 16.0D;
    private static final double FAR = 48.0D;
    private static final List<EntityItem> FALLING = new ArrayList<>();
    private static final Set<String> WARNED = new HashSet<>();

    private ContentSkyEvents() {}

    public static boolean enabled() {
        for (DimensionDef def : ContentDimensions.available().values()) { if (!def.traits.skyEvents.isEmpty()) { return true; } }
        return ContentEnvironments.anySet(set -> !set.traits.skyEvents.isEmpty());
    }

    public static void forget() {
        FALLING.clear();
        WARNED.clear();
        ContentMeteors.forget();
        StarLights.forget();
    }

    @SubscribeEvent public static void onPlayerTick(TickEvent.PlayerTickEvent event) {
        if (event.phase != TickEvent.Phase.END || event.side != Side.SERVER) { return; }
        EntityPlayer player = event.player;
        if (player.ticksExisted == 0 || player.ticksExisted % MINUTE != 0) { return; }
        VisitedDimensions.mark(player.world, player.dimension);
        DimensionDef def = ContentDimensions.of(player.world);
        if (def == null) { return; }
        for (SkyEventDef sky : def.traits.skyEvents) { roll(player, sky); }
    }

    @SubscribeEvent public static void onDimension(PlayerEvent.PlayerChangedDimensionEvent event) { VisitedDimensions.mark(event.player.world, event.toDim); }

    @SubscribeEvent public static void onWorldTick(TickEvent.WorldTickEvent event) {
        if (event.phase != TickEvent.Phase.END || event.side != Side.SERVER) { return; }
        ContentMeteors.tick(event.world);
        DimensionDef def = ContentDimensions.of(event.world);
        if (def != null) { StarLights.tick(event.world, def.traits.skyEvents); }
        if (FALLING.isEmpty()) { return; }
        Iterator<EntityItem> each = FALLING.iterator();
        while (each.hasNext()) {
            EntityItem star = each.next();
            if (star.isDead || star.onGround) { each.remove(); }
            else if (star.world == event.world && def != null) { trail(star, def); }
        }
    }

    @SubscribeEvent public static void onJoin(EntityJoinWorldEvent event) {
        if (!event.getWorld().isRemote) { ContentMeteors.joined(event.getEntity()); }
    }

    private static void trail(EntityItem star, DimensionDef def) {
        for (SkyEventDef sky : def.traits.skyEvents) {
            if (sky.trail != null && sky.item != null && sky.item.equals(star.getItem().getItem().getRegistryName())) { WorldFx.particles(star.world, star.posX, star.posY, star.posZ, sky.trail, 3, 0.1D, 0.1D); }
        }
    }

    private static void roll(EntityPlayer player, SkyEventDef sky) {
        World world = player.world;
        boolean visited = sky.afterVisit != null && VisitedDimensions.has(world, sky.afterVisit.dimension);
        if (world.rand.nextFloat() >= sky.chance(world.isDaytime(), visited)) { return; }
        if (sky.meteor != null) { ContentMeteors.roll(player, sky, sky.meteor); }
        else if (sky.item != null) { fall(player, sky, sky.item); }
    }

    private static void fall(EntityPlayer player, SkyEventDef sky, ResourceLocation named) {
        World world = player.world;
        Item item = ForgeRegistries.ITEMS.getValue(named);
        if (item == null || item == Items.AIR) {
            if (WARNED.add(named.toString())) { ContentLog.LOGGER.error("A skyEvents star names the item '{}', which is no item, so it never falls", named); }
            return;
        }
        double angle = world.rand.nextDouble() * Math.PI * 2.0D;
        double reach = NEAR + world.rand.nextDouble() * (FAR - NEAR);
        double x = player.posX + Math.cos(angle) * reach;
        double z = player.posZ + Math.sin(angle) * reach;
        if (!world.isBlockLoaded(new BlockPos(x, 64.0D, z))) { return; }
        double y = Math.min(player.posY + sky.minHeight + world.rand.nextInt(sky.maxHeight - sky.minHeight + 1), world.getHeight() - 1);
        EntityItem star = new EntityItem(world, x, y, z, new ItemStack(item));
        star.motionX = (world.rand.nextDouble() - 0.5D) * 0.6D;
        star.motionY = -0.3D;
        star.motionZ = (world.rand.nextDouble() - 0.5D) * 0.6D;
        world.spawnEntity(star);
        FALLING.add(star);
        WorldFx.play(world, player.posX, player.posY, player.posZ, sky.sound, SoundCategory.AMBIENT);
    }
}
