package mctmods.resourcedatapackloader.common.items;

import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.stacks.ContentStacks;
import mctmods.resourcedatapackloader.common.util.entity.PlayerPersisted;
import mctmods.resourcedatapackloader.common.util.worldgen.PackGeneration;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.items.ItemHandlerHelper;

public final class StartingItems {
    private static final String KIND = "starting items file";
    private static final String SECTION = "rdpl_starting_items";
    private static final String ITEMS = "items";
    private static final String ONCE = "once";
    private static final String REPLACE = "replaceInventory";
    private static final List<String> KEYS = Collections.unmodifiableList(Arrays.asList(ITEMS, ONCE, REPLACE));
    private static final List<String> ENTRY_KEYS = Collections.unmodifiableList(Arrays.asList("item", "count", "slot"));
    private static final PackGeneration GENERATION = new PackGeneration();
    private static final Map<String, Rule> RULES = new LinkedHashMap<>();

    private StartingItems() {}

    public static void give(EntityPlayer player) {
        if (GENERATION.stale()) { reload(); }
        if (RULES.isEmpty()) { return; }
        NBTTagCompound given = PlayerPersisted.section(player, SECTION);
        boolean changed = false;
        for (Map.Entry<String, Rule> each : RULES.entrySet()) {
            Rule rule = each.getValue();
            if (rule.once && given.getBoolean(each.getKey())) { continue; }
            if (rule.replace) { player.inventory.clear(); }
            for (int i = 0; i < rule.stacks.size(); i++) {
                ItemStack stack = rule.stacks.get(i).copy();
                int slot = rule.slots.get(i);
                if (slot >= 0 && player.inventory.getStackInSlot(slot).isEmpty()) { player.inventory.setInventorySlotContents(slot, stack); }
                else { ItemHandlerHelper.giveItemToPlayer(player, stack); }
            }
            if (rule.once) { given.setBoolean(each.getKey(), true); }
            changed = true;
        }
        if (changed) { player.inventoryContainer.detectAndSendChanges(); }
    }

    private static void reload() {
        RULES.clear();
        Json.eachObject(PackManager.STARTING_ITEMS, KIND, StartingItems::read);
    }

    private static void read(ResourceLocation key, JsonObject json) {
        Json.unknown(KIND + " " + key, json, KEYS);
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
        String pack = PackManager.get().getPackName(key.getNamespace(), PackManager.STARTING_ITEMS + "/" + key.getPath() + PackManager.JSON_SUFFIX);
        RULES.put((pack == null ? key.getNamespace() : pack) + "/" + key, new Rule(stacks, slots, Json.getBoolean(json, ONCE, true), Json.getBoolean(json, REPLACE, false)));
    }

    private static int slot(ResourceLocation key, int index, JsonObject entry) {
        if (!entry.has("slot")) { return -1; }
        JsonElement raw = entry.get("slot");
        int slot = -1;
        if (raw.isJsonPrimitive() && raw.getAsJsonPrimitive().isNumber()) { slot = raw.getAsInt(); }
        else if (raw.isJsonPrimitive()) {
            String name = raw.getAsString().trim().toLowerCase(Locale.ROOT);
            slot = "head".equals(name) ? 39 : "chest".equals(name) ? 38 : "legs".equals(name) ? 37 : "feet".equals(name) ? 36 : "offhand".equals(name) ? 40 : -1;
        }
        if (slot < 0 || slot > 40) { ContentLog.LOGGER.error("Starting items file {} entry {} has an unusable slot {}, using the first free slot", key, index, raw); return -1; }
        return slot;
    }

    private static ItemStack stack(ResourceLocation key, int index, JsonElement held) {
        if (!held.isJsonObject()) {
            ContentLog.LOGGER.error("Starting items file {} entry {} is not an object, skipping it", key, index);
            return ItemStack.EMPTY;
        }
        JsonObject entry = held.getAsJsonObject();
        Json.unknown(KIND + " " + key + " entry " + index, entry, ENTRY_KEYS);
        String item = Json.getString(entry, "item", "").trim();
        if (item.isEmpty()) {
            ContentLog.LOGGER.error("Starting items file {} entry {} has no item, skipping it", key, index);
            return ItemStack.EMPTY;
        }
        ItemStack stack = ContentStacks.parse(key, item, Json.atLeast(entry, "count", 1, 1));
        if (stack.isEmpty()) { ContentLog.LOGGER.error("Starting items file {} entry {} ('{}') is not an item, skipping it", key, index, item); }
        return stack;
    }

    private static final class Rule {
        final List<ItemStack> stacks;
        final List<Integer> slots;
        final boolean once;
        final boolean replace;

        Rule(List<ItemStack> stacks, List<Integer> slots, boolean once, boolean replace) {
            this.stacks = stacks;
            this.slots = slots;
            this.once = once;
            this.replace = replace;
        }
    }
}
