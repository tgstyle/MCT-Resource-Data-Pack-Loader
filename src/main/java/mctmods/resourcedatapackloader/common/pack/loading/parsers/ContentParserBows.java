package mctmods.resourcedatapackloader.common.pack.loading.parsers;

import mctmods.resourcedatapackloader.common.pack.definitions.items.BowDef;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.IdNames;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.resources.ResourceLocation;

public final class ContentParserBows {
    private static final String TYPE = "bow";
    private static final String TAG = "#";
    private static final List<String> BOW_KEYS = List.of("durability", "repair", "damage", "velocity", "drawTime", "inaccuracy", "ammo");

    private ContentParserBows() {}

    static boolean isBow(String type) { return TYPE.equals(type); }

    @Nullable static BowDef bow(ResourceLocation key, String type, JsonObject json) {
        if (!TYPE.equals(type)) {
            List<String> stray = new ArrayList<>();
            for (String each : BOW_KEYS) {
                if (json.has(each)) { stray.add(each); }
            }
            if (!stray.isEmpty()) { ContentLog.LOGGER.warn("Item {} sets {}, which only a bow item uses, so they are ignored", key, stray); }
            return null;
        }
        List<String> ammo = new ArrayList<>();
        for (String id : Json.strings(json, "ammo")) { ammo.add(IdNames.namespaced(id.trim())); }
        String repair = Json.getString(json, "repair", "").trim();
        boolean tag = repair.startsWith(TAG);
        return new BowDef(Json.atLeast(json, "durability", 384, 0),
                Json.atLeast(json, "damage", 1.0F, 0.0F),
                Json.atLeast(json, "velocity", 1.0F, 0.0F),
                Json.atLeast(json, "drawTime", 1.0F, 0.05F),
                Json.atLeast(json, "inaccuracy", 1.0F, 0.0F),
                Collections.unmodifiableList(ammo),
                tag ? "" : repair,
                tag ? repair.substring(TAG.length()) : "");
    }
}
