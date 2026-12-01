package mctmods.resourcedatapackloader.common.entities.behavior;

import mctmods.resourcedatapackloader.common.pack.definitions.entities.RankBehaviorDef;
import mctmods.resourcedatapackloader.common.pack.definitions.entities.RankUseDef;
import mctmods.resourcedatapackloader.common.pack.definitions.entities.TaskDef;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.TagParser;

final class ContentRankBehaviorParser {
    static final List<String> KEYS = List.of("digBlocks", "digTileEntities", "digWhenBlocked", "digRepair", "uses", "tasks", "hostileChance", "hostileVillagers", "digOffhand");
    private static final List<String> USE_KEYS = List.of("item", "nbt", "weight", "count", "cooldown", "lifetime");

    private ContentRankBehaviorParser() {}

    @Nullable static RankBehaviorDef parse(String owner, JsonObject json) {
        if (!hasAny(json)) { return RankBehaviorDef.NONE; }
        if (json.has("digBlocks") && !json.get("digBlocks").isJsonArray()) { return bad(owner, "digBlocks", json, "a list of block ids, class names or ore names"); }
        if (json.has("tasks") && !json.get("tasks").isJsonArray()) { return bad(owner, "tasks", json, "a list of tasks"); }
        List<String> blocks = Json.strings(json, "digBlocks");
        Boolean tiles = json.has("digTileEntities") ? ContentRankParser.flag(owner, json, "digTileEntities") : Boolean.TRUE;
        Boolean blocked = ContentRankParser.flag(owner, json, "digWhenBlocked");
        Float repair = ContentRankParser.number(owner, json, "digRepair", 0.0F, 0.0F, Float.POSITIVE_INFINITY, true, "a whole number of 0 or more");
        Float hostile = ContentRankParser.number(owner, json, "hostileChance", 0.0F, 0.0F, 1.0F, false, "a number from 0 to 1");
        Boolean villagers = ContentRankParser.flag(owner, json, "hostileVillagers");
        Boolean offhand = ContentRankParser.flag(owner, json, "digOffhand");
        if (tiles == null || blocked == null || repair == null || hostile == null || villagers == null || offhand == null) { return null; }
        List<RankUseDef> uses = uses(owner, json);
        if (uses == null) { return null; }
        List<TaskDef> tasks = ContentTasks.parse(owner, json);
        return new RankBehaviorDef(List.copyOf(blocks), tiles, blocked, repair.intValue(), List.copyOf(uses), List.copyOf(tasks), hostile, villagers, offhand);
    }

    private static boolean hasAny(JsonObject json) {
        for (String key : KEYS) {
            if (json.has(key)) { return true; }
        }
        return false;
    }

    @Nullable private static List<RankUseDef> uses(String owner, JsonObject json) {
        if (!json.has("uses")) { return List.of(); }
        if (!json.get("uses").isJsonArray()) { return bad(owner, "uses", json, "a list of objects"); }
        List<RankUseDef> found = new ArrayList<>();
        for (JsonElement element : json.getAsJsonArray("uses")) {
            if (!element.isJsonObject() || !element.getAsJsonObject().has("item") || !Json.isString(element.getAsJsonObject().get("item"))) {
                ContentLog.LOGGER.error("{} gives uses entry {}, which is not an object with an item id as text, ignoring the rank", owner, element);
                return null;
            }
            JsonObject entry = element.getAsJsonObject();
            Json.unknownKeys(entry, "uses", USE_KEYS);
            Float weight = ContentRankParser.number(owner, entry, "weight", 1.0F, 1.0F, Float.POSITIVE_INFINITY, true, "a whole number of 1 or more");
            Float count = ContentRankParser.number(owner, entry, "count", 1.0F, 1.0F, Float.POSITIVE_INFINITY, true, "a whole number of 1 or more");
            Float cooldown = ContentRankParser.number(owner, entry, "cooldown", 60.0F, 1.0F, Float.POSITIVE_INFINITY, true, "a whole number of 1 or more");
            Float lifetime = ContentRankParser.number(owner, entry, "lifetime", 200.0F, 1.0F, Float.POSITIVE_INFINITY, true, "a whole number of 1 or more");
            if (weight == null || count == null || cooldown == null || lifetime == null) { return null; }
            CompoundTag tag = null;
            if (entry.has("nbt")) {
                try {
                    tag = TagParser.parseCompoundFully(entry.get("nbt").getAsString());
                }
                catch (CommandSyntaxException error) {
                    ContentLog.LOGGER.error("{} gives uses.nbt '{}', which is not valid NBT: {}, ignoring the rank", owner, entry.get("nbt"), error.getMessage());
                    return null;
                }
            }
            found.add(new RankUseDef(entry.get("item").getAsString(), tag, weight.intValue(), count.intValue(), cooldown.intValue(), lifetime.intValue()));
        }
        return found;
    }

    @Nullable private static <T> T bad(String owner, String key, JsonObject json, String need) {
        ContentLog.LOGGER.error("{} gives {} as {}, which is not {}, ignoring the rank", owner, key, json.get(key), need);
        return null;
    }
}
