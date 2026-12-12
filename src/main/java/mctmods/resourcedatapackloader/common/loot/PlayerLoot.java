package mctmods.resourcedatapackloader.common.loot;

import mctmods.resourcedatapackloader.common.cards.CardWhen;
import mctmods.resourcedatapackloader.common.pack.definitions.scripts.ScriptRef;
import mctmods.resourcedatapackloader.common.pack.loading.ContentRegistry;
import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.pack.loading.parsers.CardParser;
import mctmods.resourcedatapackloader.common.rules.ContentLootSwitch;
import mctmods.resourcedatapackloader.common.scripts.ScriptDrops;
import mctmods.resourcedatapackloader.common.scripts.ScriptEvents;
import mctmods.resourcedatapackloader.common.scripts.call.ScriptCall;
import mctmods.resourcedatapackloader.common.soulbound.ContentSoulbound;
import mctmods.resourcedatapackloader.common.util.Lists;
import mctmods.resourcedatapackloader.common.util.dimension.WhereRule;
import mctmods.resourcedatapackloader.common.util.worldgen.PackGeneration;
import mctmods.resourcedatapackloader.core.config.Config;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.Summary;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.item.ItemStack;
import net.minecraft.util.DamageSource;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import net.minecraft.world.storage.loot.LootContext;
import net.minecraft.world.storage.loot.LootTable;
import net.minecraftforge.event.entity.living.LivingDeathEvent;
import net.minecraftforge.event.entity.player.PlayerDropsEvent;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

public final class PlayerLoot {
    private static final String TABLE = "table";
    private static final String MODE = "mode";
    private static final String KEEP_INVENTORY = "rollOnKeepInventory";
    private static final String DROP_LOOSE = "dropLoose";
    private static final String WHERE = "where";
    private static final String ADD = "add";
    private static final String REPLACE = "replace";
    private static final String KEEP_INVENTORY_RULE = "keepInventory";
    private static final String WHEN = "when";
    private static final List<String> LOOT_KEYS = Lists.plus(Arrays.asList("requires", TABLE, MODE, KEEP_INVENTORY, DROP_LOOSE, WHERE, WHEN), ScriptRef.KEYS);
    private static final List<Entry> ENTRIES = new ArrayList<>();
    private static final PackGeneration GENERATION = new PackGeneration();

    private PlayerLoot() {}

    private static void reload() {
        GENERATION.load(Config.data.playerLoot, ENTRIES::clear, PackManager.PLAYER_LOOT, "player loot", PlayerLoot::read, () -> {
            if (!ENTRIES.isEmpty()) { Summary.info("loot.player", "Loaded " + ENTRIES.size() + " player loot table(s)"); }
        });
    }

    private static void read(ResourceLocation key, JsonObject json) {
        Json.unknownKeys(json, "the top level", LOOT_KEYS);
        if (!ContentRegistry.available(json, key)) { return; }
        ScriptRef script = ScriptRef.read(key, json);
        String table = script == null ? Json.required(json, TABLE, key, "Player loot {} has no table, ignoring it") : Json.getString(json, TABLE, "");
        if (table.isEmpty() && script == null) { return; }
        String mode = Json.getString(json, MODE, ADD);
        if (!mode.equals(ADD) && !mode.equals(REPLACE)) {
            ContentLog.LOGGER.error("Player loot {} has mode '{}', which is neither '{}' nor '{}', ignoring it", key, mode, ADD, REPLACE);
            return;
        }
        ENTRIES.add(new Entry(table.isEmpty() ? null : new ResourceLocation(table), mode.equals(REPLACE), Json.getBoolean(json, KEEP_INVENTORY, false), Json.getBoolean(json, DROP_LOOSE, false), WhereRule.parseMember(json, WHERE), script, json.has(WHEN) ? CardParser.when(Json.object(json, WHEN), key, "Player loot") : null));
    }

    @SubscribeEvent(priority = EventPriority.HIGHEST) public static void onPlayerDrops(PlayerDropsEvent event) { roll(event.getEntityPlayer(), event.getSource(), event.isRecentlyHit(), event.getDrops()); }

    @SubscribeEvent(priority = EventPriority.LOWEST) public static void onKeptDeath(LivingDeathEvent event) {
        if (!(event.getEntityLiving() instanceof EntityPlayerMP)) { return; }
        EntityPlayerMP player = (EntityPlayerMP) event.getEntityLiving();
        if (!keeping(player)) { return; }
        List<EntityItem> drops = new ArrayList<>();
        roll(player, event.getSource(), player.recentlyHit > 0, drops);
        for (EntityItem drop : drops) { player.world.spawnEntity(drop); }
    }

    public static boolean keepInventory(World world) { return world.getGameRules().getBoolean(KEEP_INVENTORY_RULE); }

    public static boolean keeping(EntityPlayer player) { return keepInventory(player.world) || player.isSpectator(); }

    private static void roll(EntityPlayer player, DamageSource source, boolean recentlyHit, List<EntityItem> drops) {
        if (!Config.data.playerLoot) { return; }
        if (GENERATION.stale()) { reload(); }
        if (ENTRIES.isEmpty()) { return; }
        if (player == null || !(player.world instanceof WorldServer)) { return; }
        WorldServer world = (WorldServer) player.world;
        boolean keeping = keeping(player);
        List<Entry> rolling = new ArrayList<>();
        boolean replacing = false;
        for (Entry entry : ENTRIES) {
            if (keeping && !entry.keepInventory || !entry.where.met(world, player.getPosition()) || entry.when != null && whenFails(entry.when, player)) { continue; }
            rolling.add(entry);
            replacing |= entry.replace;
        }
        if (rolling.isEmpty()) { return; }
        if (replacing) { drops.removeIf(drop -> !ContentSoulbound.marked(drop.getItem(), player)); }
        EntityPlayer killer = killer(source, recentlyHit);
        for (Entry entry : rolling) {
            if (entry.table != null) { rollTable(world, player, source, killer, entry, entry.table, drops); }
            if (entry.script != null && ScriptCall.cancels(entry.script, world, player, player.getPosition(), values(player, source, drops))) { drops.clear(); }
        }
    }

    private static void rollTable(WorldServer world, EntityPlayer player, DamageSource source, @Nullable EntityPlayer killer, Entry entry, ResourceLocation name, List<EntityItem> drops) {
        LootTable table = world.getLootTableManager().getLootTableFromLocation(ContentLootSwitch.swap(world, new BlockPos(player), name));
        LootContext.Builder builder = new LootContext.Builder(world).withLootedEntity(player).withDamageSource(source);
        if (killer != null) { builder.withPlayer(killer).withLuck(killer.getLuck()); }
        for (ItemStack stack : table.generateLootForPools(world.rand, builder.build())) {
            if (stack.isEmpty()) { continue; }
            EntityItem drop = new EntityItem(world, player.posX, player.posY, player.posZ, stack);
            drop.setDefaultPickupDelay();
            if (entry.loose) { world.spawnEntity(drop); }
            else { drops.add(drop); }
        }
    }

    private static boolean whenFails(CardWhen when, EntityPlayer player) { return player instanceof EntityPlayerMP ? when.fails((EntityPlayerMP) player) : when.failsAt(player.world, player.getPosition()); }

    private static Map<String, Object> values(EntityPlayer player, DamageSource source, List<EntityItem> drops) {
        Map<String, Object> values = new HashMap<>();
        values.put(ScriptEvents.DROPS, new ScriptDrops(drops, player));
        values.put(ScriptEvents.ENTITY, player);
        values.put(ScriptEvents.ATTACKER, source.getTrueSource());
        values.put(ScriptEvents.DAMAGE_TYPE, source.getDamageType());
        return values;
    }

    private static EntityPlayer killer(DamageSource source, boolean recentlyHit) {
        if (!recentlyHit) { return null; }
        Entity by = source.getTrueSource();
        return by instanceof EntityPlayer ? (EntityPlayer) by : null;
    }

    private static final class Entry {
        @Nullable final ResourceLocation table;
        final boolean replace;
        final boolean keepInventory;
        final boolean loose;
        final WhereRule where;
        @Nullable final ScriptRef script;
        @Nullable final CardWhen when;

        Entry(@Nullable ResourceLocation table, boolean replace, boolean keepInventory, boolean loose, WhereRule where, @Nullable ScriptRef script, @Nullable CardWhen when) {
            this.script = script;
            this.when = when;
            this.where = where;
            this.table = table;
            this.replace = replace;
            this.keepInventory = keepInventory;
            this.loose = loose;
        }
    }
}
