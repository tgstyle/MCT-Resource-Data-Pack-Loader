package mctmods.resourcedatapackloader.common.items;

import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.pack.loading.RDPLPack;
import mctmods.resourcedatapackloader.common.stacks.ContentStacks;
import mctmods.resourcedatapackloader.common.util.entity.PlayerPersisted;
import mctmods.resourcedatapackloader.common.util.worldgen.PackGeneration;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.LineCompat;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;

public final class StartingItems {
    private static final String KIND = "starting items file";
    private static final String SECTION = "rdpl_starting_items";
    private static final String ITEMS = "items";
    private static final String ONCE = "once";
    private static final String REPLACE = "replaceInventory";
    private static final List<String> KEYS = List.of(ITEMS, ONCE, REPLACE);
    private static final List<String> ENTRY_KEYS = List.of("item", "count", "slot");
    private static final PackGeneration GENERATION = new PackGeneration();
    private static final Map<String, Rule> RULES = new LinkedHashMap<>();

    private StartingItems() {}

    public static void load() {
        if (!GENERATION.stale()) { return; }
        RULES.clear();
        Json.eachObject(PackManager.STARTING_ITEMS, KIND, StartingItems::read);
    }

    public static void onLogin(PlayerEvent.PlayerLoggedInEvent event) {
        if (event.getEntity() instanceof ServerPlayer player) { give(player); }
    }

    private static void give(ServerPlayer player) {
        load();
        if (RULES.isEmpty()) { return; }
        CompoundTag given = PlayerPersisted.section(player, SECTION);
        boolean changed = false;
        for (Map.Entry<String, Rule> each : RULES.entrySet()) {
            Rule rule = each.getValue();
            if (rule.once() && given.getBooleanOr(each.getKey(), false)) { continue; }
            if (rule.replace()) { player.getInventory().clearContent(); }
            for (int i = 0; i < rule.stacks().size(); i++) {
                ItemStack handed = rule.stacks().get(i).copy();
                int slot = rule.slots().get(i);
                if (slot >= 0 && player.getInventory().getItem(slot).isEmpty()) { player.getInventory().setItem(slot, handed); }
                else if (!player.getInventory().add(handed)) { LineCompat.drop(player, handed); }
            }
            if (rule.once()) { given.putBoolean(each.getKey(), true); }
            changed = true;
        }
        if (changed) { player.inventoryMenu.broadcastChanges(); }
    }

    private static void read(Identifier key, JsonObject json) {
        Json.unknownKeys(json, KIND + " " + key, KEYS);
        List<ItemStack> stacks = new ArrayList<>();
        List<Integer> slots = new ArrayList<>();
        int index = 0;
        for (JsonElement held : Json.getJsonArray(json, ITEMS, new JsonArray())) {
            index++;
            ItemStack stack = stack(key, index, held);
            if (stack.isEmpty()) { continue; }
            stacks.add(stack);
            slots.add(slot(key, index, held.getAsJsonObject()));
        }
        if (stacks.isEmpty()) {
            ContentLog.LOGGER.error("Starting items file {} gives no usable item, skipping it", key);
            return;
        }
        List<RDPLPack> holders = PackManager.get().holders(PackManager.CONTENT, key.getNamespace(), PackManager.STARTING_ITEMS + "/" + key.getPath() + PackManager.JSON_SUFFIX);
        String pack = holders.isEmpty() ? key.getNamespace() : holders.getLast().getName();
        RULES.put(pack + "/" + key, new Rule(stacks, slots, Json.getBoolean(json, ONCE, true), Json.getBoolean(json, REPLACE, false)));
    }

    private static int slot(Identifier key, int index, JsonObject entry) {
        if (!entry.has("slot")) { return -1; }
        JsonElement raw = entry.get("slot");
        int slot = -1;
        if (raw.isJsonPrimitive() && raw.getAsJsonPrimitive().isNumber()) { slot = raw.getAsInt(); }
        else if (raw.isJsonPrimitive()) {
            slot = switch (raw.getAsString().trim().toLowerCase(Locale.ROOT)) {
                case "head" -> 39;
                case "chest" -> 38;
                case "legs" -> 37;
                case "feet" -> 36;
                case "offhand" -> 40;
                default -> -1;
            };
        }
        if (slot < 0 || slot > 40) {
            ContentLog.LOGGER.error("Starting items file {} entry {} has an unusable slot {}, using the first free slot", key, index, raw);
            return -1;
        }
        return slot;
    }

    private static ItemStack stack(Identifier key, int index, JsonElement held) {
        if (!held.isJsonObject()) {
            ContentLog.LOGGER.error("Starting items file {} entry {} is not an object, skipping it", key, index);
            return ItemStack.EMPTY;
        }
        JsonObject entry = held.getAsJsonObject();
        Json.unknownKeys(entry, KIND + " " + key + " entry " + index, ENTRY_KEYS);
        String item = Json.getString(entry, "item", "").trim();
        if (item.isEmpty()) {
            ContentLog.LOGGER.error("Starting items file {} entry {} has no item, skipping it", key, index);
            return ItemStack.EMPTY;
        }
        ItemStack stack = ContentStacks.parse(key, item, Json.atLeast(entry, "count", 1, 1));
        if (stack.isEmpty()) { ContentLog.LOGGER.error("Starting items file {} entry {} ('{}') is not an item, skipping it", key, index, item); }
        return stack;
    }

    private record Rule(List<ItemStack> stacks, List<Integer> slots, boolean once, boolean replace) {}
}
