package mctmods.resourcedatapackloader.common.loot;

import mctmods.resourcedatapackloader.common.cards.CardWhen;
import mctmods.resourcedatapackloader.common.pack.definitions.scripts.ScriptRef;
import mctmods.resourcedatapackloader.common.pack.loading.ContentRegistry;
import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.pack.loading.parsers.CardParser;
import mctmods.resourcedatapackloader.common.pack.loading.parsers.ContentParser;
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
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.GameRules;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.neoforged.neoforge.event.entity.living.LivingDropsEvent;

public final class PlayerLoot {
    private static final String TABLE = "table";
    private static final String MODE = "mode";
    private static final String KEEP_INVENTORY = "rollOnKeepInventory";
    private static final String DROP_LOOSE = "dropLoose";
    private static final String ADD = "add";
    private static final String REPLACE = "replace";
    private static final String WHERE = "where";
    private static final String WHEN = "when";
    private static final List<String> LOOT_KEYS = Lists.plus(List.of("requires", TABLE, MODE, KEEP_INVENTORY, DROP_LOOSE, WHERE, WHEN), ScriptRef.KEYS);
    private static final List<Entry> ENTRIES = new ArrayList<>();
    private static final PackGeneration GENERATION = new PackGeneration();

    private PlayerLoot() {}

    private static void reload() {
        GENERATION.load(!Config.data.playerLootOff(), ENTRIES::clear, PackManager.PLAYER_LOOT, "player loot", PlayerLoot::read, () -> {
            if (!ENTRIES.isEmpty()) { Summary.info("loot.player", "Loaded " + ENTRIES.size() + " player loot table(s)"); }
        });
    }

    private static void read(ResourceLocation key, JsonObject json) {
        Json.unknownKeys(json, "the top level", LOOT_KEYS);
        if (!ContentRegistry.available(json, key)) { return; }
        ScriptRef script = ScriptRef.read(key, json);
        String table = script == null ? Json.required(json, TABLE, key, "Player loot {} has no table, ignoring it") : Json.getString(json, TABLE, "");
        if (table.isEmpty() && script == null) { return; }
        ResourceLocation named = table.isEmpty() ? null : ContentParser.location(table);
        if (named == null && !table.isEmpty()) {
            ContentLog.LOGGER.error("Player loot {} names the table '{}', which is not a valid id, ignoring it", key, table);
            return;
        }
        String mode = Json.getString(json, MODE, ADD);
        if (!mode.equals(ADD) && !mode.equals(REPLACE)) {
            ContentLog.LOGGER.error("Player loot {} has mode '{}', which is neither '{}' nor '{}', ignoring it", key, mode, ADD, REPLACE);
            return;
        }
        ENTRIES.add(new Entry(named == null ? null : ResourceKey.create(Registries.LOOT_TABLE, named), mode.equals(REPLACE), Json.getBoolean(json, KEEP_INVENTORY, false), Json.getBoolean(json, DROP_LOOSE, false), WhereRule.parseMember(json, WHERE), script, json.has(WHEN) ? CardParser.when(Json.object(json, WHEN), key, "Player loot") : null));
    }

    public static void onDrops(LivingDropsEvent event) {
        if (Config.data.playerLootOff()) { return; }
        if (GENERATION.stale()) { reload(); }
        if (ENTRIES.isEmpty() || !(event.getEntity() instanceof ServerPlayer player)) { return; }
        ServerLevel level = player.serverLevel();
        boolean keeping = keeping(player);
        List<Entry> rolling = new ArrayList<>();
        boolean replacing = false;
        for (Entry entry : ENTRIES) {
            if (keeping && !entry.keepInventory() || !entry.where().met(level, player.blockPosition()) || entry.when() != null && entry.when().fails(player)) { continue; }
            rolling.add(entry);
            replacing |= entry.replace();
        }
        if (rolling.isEmpty()) { return; }
        Collection<ItemEntity> drops = event.getDrops();
        if (replacing) { drops.removeIf(drop -> !ContentSoulbound.marked(level.registryAccess(), drop.getItem(), player)); }
        DamageSource source = event.getSource();
        Player killer = killer(event);
        for (Entry entry : rolling) {
            if (entry.table() != null) { rollTable(level, player, source, killer, entry, entry.table(), drops); }
            if (entry.script() != null && ScriptCall.cancels(entry.script(), level, player, player.blockPosition(), values(player, source, drops))) { drops.clear(); }
        }
    }

    private static void rollTable(ServerLevel level, ServerPlayer player, DamageSource source, @Nullable Player killer, Entry entry, ResourceKey<LootTable> name, Collection<ItemEntity> drops) {
        LootTable table = level.getServer().reloadableRegistries().getLootTable(name);
        LootParams.Builder builder = new LootParams.Builder(level)
                .withParameter(LootContextParams.THIS_ENTITY, player)
                .withParameter(LootContextParams.ORIGIN, player.position())
                .withParameter(LootContextParams.DAMAGE_SOURCE, source)
                .withOptionalParameter(LootContextParams.ATTACKING_ENTITY, source.getEntity())
                .withOptionalParameter(LootContextParams.DIRECT_ATTACKING_ENTITY, source.getDirectEntity());
        if (killer != null) { builder = builder.withParameter(LootContextParams.LAST_DAMAGE_PLAYER, killer).withLuck(killer.getLuck()); }
        for (ItemStack stack : table.getRandomItems(builder.create(LootContextParamSets.ENTITY))) {
            if (stack.isEmpty()) { continue; }
            ItemEntity drop = new ItemEntity(level, player.getX(), player.getY(), player.getZ(), stack);
            drop.setDefaultPickUpDelay();
            if (entry.loose()) { level.addFreshEntity(drop); }
            else { drops.add(drop); }
        }
    }

    private static Map<String, Object> values(ServerPlayer player, DamageSource source, Collection<ItemEntity> drops) {
        Map<String, Object> values = new HashMap<>();
        values.put(ScriptEvents.DROPS, new ScriptDrops(drops, player));
        values.put(ScriptEvents.ENTITY, player);
        values.put(ScriptEvents.ATTACKER, source.getEntity());
        values.put(ScriptEvents.DAMAGE_TYPE, source.getMsgId());
        return values;
    }

    public static boolean keepInventory(Level level) { return level.getGameRules().getBoolean(GameRules.RULE_KEEPINVENTORY); }

    public static boolean keeping(Player player) { return keepInventory(player.level()) || player.isSpectator(); }

    @Nullable private static Player killer(LivingDropsEvent event) {
        if (!event.isRecentlyHit()) { return null; }
        return event.getSource().getEntity() instanceof Player player ? player : null;
    }

    private record Entry(@Nullable ResourceKey<LootTable> table, boolean replace, boolean keepInventory, boolean loose, WhereRule where, @Nullable ScriptRef script, @Nullable CardWhen when) {}
}
