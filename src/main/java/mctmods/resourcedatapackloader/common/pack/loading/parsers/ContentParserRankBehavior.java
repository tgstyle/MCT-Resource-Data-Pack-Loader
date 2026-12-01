package mctmods.resourcedatapackloader.common.pack.loading.parsers;

import mctmods.resourcedatapackloader.common.entities.behavior.ContentTasks;
import mctmods.resourcedatapackloader.common.pack.definitions.entities.RankBehaviorDef;
import mctmods.resourcedatapackloader.common.pack.definitions.entities.RankUseDef;
import mctmods.resourcedatapackloader.common.pack.definitions.entities.TaskDef;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.nbt.JsonToNBT;
import net.minecraft.nbt.NBTException;
import net.minecraft.nbt.NBTTagCompound;

public final class ContentParserRankBehavior {
    public static final List<String> KEYS = Collections.unmodifiableList(Arrays.asList("digBlocks", "digTileEntities", "digWhenBlocked", "digRepair", "uses", "tasks", "hostileChance", "hostileVillagers", "digOffhand"));
    private static final List<String> USE_KEYS = Arrays.asList("item", "nbt", "weight", "count", "cooldown", "lifetime");

    private ContentParserRankBehavior() {}

    @Nullable public static RankBehaviorDef parse(String owner, JsonObject json) {
        if (!hasAny(json)) { return RankBehaviorDef.NONE; }
        if (json.has("digBlocks") && !json.get("digBlocks").isJsonArray()) { return bad(owner, "digBlocks", json, "a list of block ids, class names or ore names"); }
        if (json.has("tasks") && !json.get("tasks").isJsonArray()) { return bad(owner, "tasks", json, "a list of tasks"); }
        List<String> blocks = Json.strings(json, "digBlocks");
        Boolean tiles = json.has("digTileEntities") ? ContentParserRanks.flag(owner, json, "digTileEntities") : Boolean.TRUE;
        Boolean blocked = ContentParserRanks.flag(owner, json, "digWhenBlocked");
        Float repair = ContentParserRanks.number(owner, json, "digRepair", 0.0F, 0.0F, Float.POSITIVE_INFINITY, true, "a whole number of 0 or more");
        Float hostile = ContentParserRanks.number(owner, json, "hostileChance", 0.0F, 0.0F, 1.0F, false, "a number from 0 to 1");
        Boolean villagers = ContentParserRanks.flag(owner, json, "hostileVillagers");
        Boolean offhand = ContentParserRanks.flag(owner, json, "digOffhand");
        if (tiles == null || blocked == null || repair == null || hostile == null || villagers == null || offhand == null) { return null; }
        List<RankUseDef> uses = uses(owner, json);
        if (uses == null) { return null; }
        List<TaskDef> tasks = ContentTasks.parse(owner, json);
        return new RankBehaviorDef(blocks, tiles, blocked, repair.intValue(), uses, tasks, hostile, villagers, offhand);
    }

    private static boolean hasAny(JsonObject json) {
        for (String key : KEYS) {
            if (json.has(key)) { return true; }
        }
        return false;
    }

    @Nullable private static List<RankUseDef> uses(String owner, JsonObject json) {
        if (!json.has("uses")) { return Collections.emptyList(); }
        if (!json.get("uses").isJsonArray()) { return bad(owner, "uses", json, "a list of objects"); }
        List<RankUseDef> found = new ArrayList<>();
        for (JsonElement element : json.getAsJsonArray("uses")) {
            if (!element.isJsonObject() || !element.getAsJsonObject().has("item") || !Json.isString(element.getAsJsonObject().get("item"))) {
                ContentLog.LOGGER.error("{} gives uses entry {}, which is not an object with an item id as text, ignoring the rank", owner, element);
                return null;
            }
            JsonObject entry = element.getAsJsonObject();
            Json.unknownKeys(entry, "uses", USE_KEYS);
            Float weight = ContentParserRanks.number(owner, entry, "weight", 1.0F, 1.0F, Float.POSITIVE_INFINITY, true, "a whole number of 1 or more");
            Float count = ContentParserRanks.number(owner, entry, "count", 1.0F, 1.0F, Float.POSITIVE_INFINITY, true, "a whole number of 1 or more");
            Float cooldown = ContentParserRanks.number(owner, entry, "cooldown", 60.0F, 1.0F, Float.POSITIVE_INFINITY, true, "a whole number of 1 or more");
            Float lifetime = ContentParserRanks.number(owner, entry, "lifetime", 200.0F, 1.0F, Float.POSITIVE_INFINITY, true, "a whole number of 1 or more");
            if (weight == null || count == null || cooldown == null || lifetime == null) { return null; }
            NBTTagCompound tag = null;
            if (entry.has("nbt")) {
                try {
                    tag = JsonToNBT.getTagFromJson(entry.get("nbt").getAsString());
                }
                catch (NBTException error) {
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
