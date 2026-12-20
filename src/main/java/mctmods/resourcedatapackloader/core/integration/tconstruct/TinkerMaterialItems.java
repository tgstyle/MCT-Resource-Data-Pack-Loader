package mctmods.resourcedatapackloader.core.integration.tconstruct;

import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.Registries;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import slimeknights.tconstruct.library.materials.Material;

final class TinkerMaterialItems {
    private static final List<String> REPAIR_KEYS = Collections.unmodifiableList(Arrays.asList("item", "meta", "ore", "needed", "matched"));
    private static final List<String> SHARD_KEYS = Collections.unmodifiableList(Arrays.asList("item", "meta"));

    private static final Map<Material, ItemStack> SHARDS = new LinkedHashMap<>();

    private TinkerMaterialItems() {}

    static void apply(Material material, JsonObject entry, ResourceLocation key) {
        for (JsonObject repair : Json.objectsOrSkip(Json.array(entry, "repair"), "A repair item of a Tinkers material in {} is not an object, skipping it", key)) {
            Json.unknownKeys(repair, "repair", REPAIR_KEYS);
            addRepair(material, repair, key);
        }
        JsonObject shard = Json.optionalObject(entry, "shard");
        if (shard != null) {
            Json.unknownKeys(shard, "shard", SHARD_KEYS);
            addShard(material, shard, key);
        }
    }

    private static void addRepair(Material material, JsonObject repair, ResourceLocation key) {
        int needed = Json.atLeast(repair, "needed", 1, 1);
        int matched = Json.atLeast(repair, "matched", 1, 1) * Material.VALUE_Ingot;
        String ore = Json.getString(repair, "ore", "");
        if (!ore.isEmpty()) {
            material.addItem(ore, needed, matched);
            return;
        }
        ItemStack stack = stack(repair);
        if (stack == null) { ContentLog.LOGGER.error("Tinkers material {} in {} has a repair item with no ore and no registered item '{}', skipping it", material.identifier, key, Json.getString(repair, "item", "")); }
        else { material.addItem(stack, needed, matched); }
    }

    private static void addShard(Material material, JsonObject shard, ResourceLocation key) {
        ItemStack stack = stack(shard);
        if (stack == null) {
            ContentLog.LOGGER.error("Tinkers material {} in {} names the shard item '{}', which is not registered, skipping the shard", material.identifier, key, Json.getString(shard, "item", ""));
            return;
        }
        material.addItem(stack, 1, Material.VALUE_Shard);
        SHARDS.put(material, stack);
    }

    static void clearShards() { SHARDS.clear(); }

    static void applyShards() {
        for (Map.Entry<Material, ItemStack> shard : SHARDS.entrySet()) { shard.getKey().setShard(shard.getValue()); }
    }

    @Nullable private static ItemStack stack(JsonObject json) {
        Item item = Registries.item(Json.getString(json, "item", ""));
        return item == null ? null : new ItemStack(item, 1, Json.getInt(json, "meta", 0));
    }
}
