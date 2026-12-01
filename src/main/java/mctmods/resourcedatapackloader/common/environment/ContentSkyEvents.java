package mctmods.resourcedatapackloader.common.environment;

import mctmods.resourcedatapackloader.common.dimension.ContentDimensions;
import mctmods.resourcedatapackloader.common.dimension.ContentEnvironments;
import mctmods.resourcedatapackloader.common.pack.definitions.sky.SkyEventDef;
import mctmods.resourcedatapackloader.common.pack.definitions.worlds.DimensionDef;
import mctmods.resourcedatapackloader.common.util.world.WorldFx;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.concurrent.Registered;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.neoforged.neoforge.event.entity.EntityJoinLevelEvent;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.neoforge.event.tick.LevelTickEvent;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;

public final class ContentSkyEvents {
    private static final int MINUTE = 1200;
    private static final double NEAR = 16.0D;
    private static final double FAR = 48.0D;
    private static final List<ItemEntity> FALLING = new ArrayList<>();
    private static final Set<String> WARNED = new HashSet<>();

    private ContentSkyEvents() {}

    public static boolean enabled() {
        for (DimensionDef def : ContentDimensions.available()) { if (!def.traits().skyEvents().isEmpty()) { return true; } }
        return ContentEnvironments.anySet(set -> !set.traits().skyEvents().isEmpty());
    }

    public static void forget() {
        FALLING.clear();
        WARNED.clear();
        ContentMeteors.forget();
        StarLights.forget();
    }

    public static void onPlayerTick(PlayerTickEvent.Post event) {
        if (!(event.getEntity() instanceof ServerPlayer player)) { return; }
        if (player.tickCount == 0 || player.tickCount % MINUTE != 0) { return; }
        VisitedDimensions.mark(player.level().getServer(), player.level().dimension().identifier());
        for (SkyEventDef sky : ContentWeather.traits(player.level()).skyEvents()) { roll(player, sky); }
    }

    public static void onDimension(PlayerEvent.PlayerChangedDimensionEvent event) {
        if (event.getEntity() instanceof ServerPlayer player) { VisitedDimensions.mark(player.level().getServer(), event.getTo().identifier()); }
    }

    public static void onLevelTick(LevelTickEvent.Post event) {
        if (!(event.getLevel() instanceof ServerLevel level)) { return; }
        ContentMeteors.tick(level);
        List<SkyEventDef> events = ContentWeather.traits(level).skyEvents();
        StarLights.tick(level, events);
        if (FALLING.isEmpty()) { return; }
        Iterator<ItemEntity> each = FALLING.iterator();
        while (each.hasNext()) {
            ItemEntity star = each.next();
            if (star.isRemoved() || star.onGround()) { each.remove(); }
            else if (star.level() == level) { trail(level, star, events); }
        }
    }

    public static void onJoin(EntityJoinLevelEvent event) {
        if (!event.getLevel().isClientSide()) { ContentMeteors.joined(event.getEntity()); }
    }

    private static void trail(ServerLevel level, ItemEntity star, List<SkyEventDef> events) {
        Identifier falling = BuiltInRegistries.ITEM.getKey(star.getItem().getItem());
        for (SkyEventDef sky : events) {
            if (sky.trail() != null && sky.item() != null && sky.item().equals(falling)) { WorldFx.particles(level, star.getX(), star.getY(), star.getZ(), sky.trail(), 3, 0.1D, 0.1D); }
        }
    }

    private static void roll(ServerPlayer player, SkyEventDef sky) {
        ServerLevel level = player.level();
        boolean visited = sky.afterVisit() != null && VisitedDimensions.has(level.getServer(), sky.afterVisit().dimension());
        if (level.getRandom().nextFloat() >= sky.chance(level.isBrightOutside(), visited)) { return; }
        if (sky.meteor() != null) { ContentMeteors.roll(player, sky, sky.meteor()); }
        else if (sky.item() != null) { fall(player, sky, sky.item()); }
    }

    private static void fall(ServerPlayer player, SkyEventDef sky, Identifier named) {
        ServerLevel level = player.level();
        Item item = Registered.find(BuiltInRegistries.ITEM, named);
        if (item == null || item == Items.AIR) {
            if (WARNED.add(named.toString())) { ContentLog.LOGGER.error("A skyEvents star names the item '{}', which is no item, so it never falls", named); }
            return;
        }
        double angle = level.getRandom().nextDouble() * Math.PI * 2.0D;
        double reach = NEAR + level.getRandom().nextDouble() * (FAR - NEAR);
        double x = player.getX() + Math.cos(angle) * reach;
        double z = player.getZ() + Math.sin(angle) * reach;
        if (!level.isLoaded(BlockPos.containing(x, 64.0D, z))) { return; }
        double y = Math.min(player.getY() + sky.minHeight() + level.getRandom().nextInt(sky.maxHeight() - sky.minHeight() + 1), level.getMaxY());
        ItemEntity star = new ItemEntity(level, x, y, z, new ItemStack(item));
        star.setDeltaMovement((level.getRandom().nextDouble() - 0.5D) * 0.6D, -0.3D, (level.getRandom().nextDouble() - 0.5D) * 0.6D);
        level.addFreshEntity(star);
        FALLING.add(star);
        WorldFx.play(level, player.getX(), player.getY(), player.getZ(), sky.sound(), SoundSource.AMBIENT);
    }
}
