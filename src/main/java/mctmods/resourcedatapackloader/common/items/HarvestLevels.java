package mctmods.resourcedatapackloader.common.items;

import mctmods.resourcedatapackloader.common.generated.ContentFormats;
import mctmods.resourcedatapackloader.common.types.ContentToolTypes;
import mctmods.resourcedatapackloader.common.util.ContentMaterials;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderSet;
import net.minecraft.core.component.DataComponentMap;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.component.Tool;
import net.minecraft.world.level.block.Block;

public final class HarvestLevels {
    private static final String KEY = "harvestLevels";

    private HarvestLevels() {}

    public static Map<String, Integer> read(Identifier source, JsonObject json) {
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

    public static void apply(DataComponentMap.Builder builder, Map<String, Integer> levels) {
        if (levels.isEmpty()) { return; }
        Tool held = builder.build().get(DataComponents.TOOL);
        List<Tool.Rule> rules = new ArrayList<>();
        levels.forEach((tool, level) -> rules(rules, tool, level));
        if (held != null) { rules.addAll(held.rules()); }
        builder.set(DataComponents.TOOL, new Tool(List.copyOf(rules), held == null ? 1.0F : held.defaultMiningSpeed(), held == null ? 0 : held.damagePerBlock(), held == null || held.canDestroyBlocksInCreative()));
    }

    private static void rules(List<Tool.Rule> rules, String tool, int level) {
        Optional<HolderSet.Named<Block>> mined = BuiltInRegistries.BLOCK.get(TagKey.create(Registries.BLOCK, Identifier.parse(mineable(tool))));
        if (mined.isEmpty()) { return; }
        TagKey<Block> incorrect = level < 0 ? null : ContentMaterials.incorrect(level);
        List<Holder<Block>> allowed = new ArrayList<>();
        List<Holder<Block>> denied = new ArrayList<>();
        for (Holder<Block> block : mined.get()) { (incorrect == null || block.is(incorrect) ? denied : allowed).add(block); }
        rules.add(Tool.Rule.deniesDrops(HolderSet.direct(denied)));
        rules.add(new Tool.Rule(HolderSet.direct(allowed), Optional.empty(), Optional.of(true)));
    }
}
