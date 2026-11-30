package mctmods.resourcedatapackloader.common.pack.loading.parsers;

import mctmods.resourcedatapackloader.common.pack.definitions.items.ItemNeed;
import mctmods.resourcedatapackloader.common.util.entity.Standing;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.util.ResourceLocation;

public final class ContentParserItemNeeds {
    public static final List<String> GATE_KEYS = gateKeys();

    private ContentParserItemNeeds() {}

    private static List<String> gateKeys() {
        List<String> keys = new ArrayList<>(Arrays.asList("advancement", "team", "objective", "scoreAtLeast"));
        keys.addAll(Standing.KEYS);
        return Collections.unmodifiableList(keys);
    }

    @Nullable static ItemNeed needs(ResourceLocation key, JsonObject json) {
        if (!json.has("needs")) { return null; }
        if (!json.get("needs").isJsonObject()) {
            ContentLog.LOGGER.error("Item {} has a 'needs' that is not an object, ignoring it", key);
            return null;
        }
        JsonObject held = json.getAsJsonObject("needs");
        Json.unknownKeys(held, "needs", GATE_KEYS);
        ItemNeed need = gate("Item " + key, held);
        if (need == null) { ContentLog.LOGGER.error("Item {} has a 'needs' that names no advancement or standing, ignoring it", key); }
        return need;
    }

    @Nullable public static ItemNeed gate(String owner, JsonObject json) {
        Standing standing = Standing.parse(json);
        if (standing.halfScore()) {
            ContentLog.LOGGER.error("{} needs only one of objective and scoreAtLeast, so it leaves the score condition out", owner);
            standing = standing.withoutScore();
        }
        String advancement = Json.trimmed(json, "advancement", "");
        return advancement.isEmpty() && !standing.any() ? null : new ItemNeed(advancement, standing);
    }
}
