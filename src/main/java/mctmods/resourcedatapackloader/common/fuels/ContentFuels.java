package mctmods.resourcedatapackloader.common.fuels;

import mctmods.resourcedatapackloader.common.pack.loading.ContentRegistry;
import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.stacks.ContentStacks;
import mctmods.resourcedatapackloader.common.util.LastWins;
import mctmods.resourcedatapackloader.common.util.loot.Stacks;
import mctmods.resourcedatapackloader.common.util.worldgen.PackGeneration;
import mctmods.resourcedatapackloader.core.config.Config;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.Summary;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.event.furnace.FurnaceFuelBurnTimeEvent;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.oredict.OreDictionary;

public final class ContentFuels {
    private static final List<String> FILE_KEYS = Collections.unmodifiableList(Arrays.asList("requires", "fuels"));
    private static final List<String> FUEL_KEYS = Collections.unmodifiableList(Arrays.asList("burnTime", "oreDict", "item"));
    private static final List<Entry> ENTRIES = new ArrayList<>();
    private static final Map<String, ResourceLocation> OWNERS = new HashMap<>();
    private static final PackGeneration GENERATION = new PackGeneration();

    private ContentFuels() {}

    public static boolean load() {
        if (!GENERATION.stale()) { return !ENTRIES.isEmpty(); }
        ENTRIES.clear();
        OWNERS.clear();
        if (!Config.content.fuels) { return false; }
        Json.eachObject(PackManager.FUELS, "fuel file", ContentFuels::read);
        Summary.loaded("fuels", ENTRIES.size(), "fuel entry/entries");
        return !ENTRIES.isEmpty();
    }

    private static void read(ResourceLocation key, JsonObject json) {
        Json.unknownKeys(json, "the top level", FILE_KEYS);
        if (!ContentRegistry.available(json, key)) { return; }
        for (JsonObject entry : Json.objectsOrSkip(Json.getJsonArray(json, "fuels"), "A fuel in {} is not an object, skipping it", key)) {
            Json.unknownKeys(entry, "fuels", FUEL_KEYS);
            int burnTime = Json.getInt(entry, "burnTime", -1);
            if (burnTime < 0) {
                ContentLog.LOGGER.error("A fuel in {} has no burnTime of 0 or more, skipping it", key);
                continue;
            }
            String oreDict = Json.getString(entry, "oreDict", "");
            if (!oreDict.isEmpty()) {
                LastWins.claim(OWNERS, "Fuel oreDict", oreDict, key);
                ENTRIES.add(new Entry(ItemStack.EMPTY, oreDict, burnTime));
                continue;
            }
            String item = Json.getString(entry, "item", "");
            ItemStack stack = ContentStacks.parse(key, item, 1);
            if (stack.isEmpty()) { continue; }
            LastWins.claim(OWNERS, "Fuel", item, key);
            ENTRIES.add(new Entry(stack, "", burnTime));
        }
    }

    @SubscribeEvent(priority = EventPriority.LOWEST) public static void onFuelBurnTime(FurnaceFuelBurnTimeEvent event) {
        ItemStack fuel = event.getItemStack();
        if (fuel.isEmpty()) { return; }
        for (int i = ENTRIES.size() - 1; i >= 0; i--) {
            Entry entry = ENTRIES.get(i);
            if (entry.matches(fuel)) {
                event.setBurnTime(entry.burnTime);
                return;
            }
        }
    }

    private static final class Entry {
        private final ItemStack stack;
        @Nullable private final NonNullList<ItemStack> ores;
        private final int burnTime;

        private Entry(ItemStack stack, String oreDict, int burnTime) {
            this.stack = stack;
            this.ores = oreDict.isEmpty() ? null : OreDictionary.getOres(oreDict);
            this.burnTime = burnTime;
        }

        private boolean matches(ItemStack fuel) {
            if (ores != null) { return ContentStacks.inOres(ores, fuel); }
            return Stacks.matches(stack, fuel);
        }
    }
}
