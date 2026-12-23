package mctmods.resourcedatapackloader.common.items;

import mctmods.resourcedatapackloader.common.generated.ContentFormats;
import mctmods.resourcedatapackloader.common.types.ContentToolTypes;
import mctmods.resourcedatapackloader.common.util.ContentMaterials;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.event.entity.player.PlayerEvent;

public final class HarvestLevels {
    private static final String KEY = "harvestLevels";
    private static final Map<Item, Map<String, Integer>> LEVELS = new ConcurrentHashMap<>();

    private HarvestLevels() {}

    public static Map<String, Integer> read(ResourceLocation source, JsonObject json) {
        Map<String, Integer> levels = new LinkedHashMap<>();
        if (!json.has(KEY)) { return levels; }
        JsonObject object = Json.getJsonObject(json, KEY);
        for (String tool : object.keySet()) {
            if (ContentToolTypes.HARVEST.contains(tool)) { levels.put(tool, Json.getInt(object, tool, 0)); }
            else { ContentLog.LOGGER.error("Override file {} gives a harvestLevels entry for '{}', which is not one of {}, leaving it out", source, tool, ContentToolTypes.HARVEST); }
        }
        return levels;
    }

    public static String mineable(String tool) { return "sword".equals(tool) ? ContentFormats.MINEABLE_SWORD : "minecraft:mineable/" + tool; }

    public static void put(Item item, Map<String, Integer> levels) {
        if (!levels.isEmpty()) { LEVELS.merge(item, levels, HarvestLevels::layer); }
    }

    private static Map<String, Integer> layer(Map<String, Integer> before, Map<String, Integer> after) {
        Map<String, Integer> merged = new LinkedHashMap<>(before);
        merged.putAll(after);
        return merged;
    }

    public static void clear() { LEVELS.clear(); }

    public static void onHarvestCheck(PlayerEvent.HarvestCheck event) {
        if (LEVELS.isEmpty()) { return; }
        BlockState state = event.getTargetBlock();
        Map<String, Integer> levels = LEVELS.get(event.getEntity().getMainHandItem().getItem());
        if (levels == null || !state.requiresCorrectToolForDrops()) { return; }
        boolean mined = false;
        int best = -1;
        for (Map.Entry<String, Integer> entry : levels.entrySet()) {
            ResourceLocation tag = ResourceLocation.tryParse(mineable(entry.getKey()));
            if (tag == null || !state.is(TagKey.create(Registries.BLOCK, tag))) { continue; }
            mined = true;
            best = Math.max(best, entry.getValue());
        }
        if (mined) { event.setCanHarvest(best >= 0 && best >= ContentMaterials.required(state)); }
    }
}
