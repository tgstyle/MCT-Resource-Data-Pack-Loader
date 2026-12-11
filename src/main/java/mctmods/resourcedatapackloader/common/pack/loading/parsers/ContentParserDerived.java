package mctmods.resourcedatapackloader.common.pack.loading.parsers;

import mctmods.resourcedatapackloader.common.pack.definitions.blocks.DerivedBlockDef;
import mctmods.resourcedatapackloader.common.pack.definitions.items.DerivedDef;
import mctmods.resourcedatapackloader.common.pack.definitions.items.ItemDef;
import mctmods.resourcedatapackloader.common.pack.definitions.scripts.ScriptRef;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.resources.ResourceLocation;

public final class ContentParserDerived {
    private static final List<String> BLOCK_KEYS = List.of("block", "set", "returns", "calls", "addTo", "name", "creativeTab", "requires", "inherits");
    private static final List<String> NEEDS_RDPL_CLASS = Arrays.asList("type", "variants", "rolls", "rollStore", "locator", "locates", "sleepingBag", "seasonClock", "record", "container", "containerItem", "upgrade", "portway", "eat", "alwaysEdible", "useDuration", "material", "toolClass", "slot", "crop", "soil", "potionTypes", "attackSpeed", "rocket", "passesTurn", "chargeLeap", "holds");

    private ContentParserDerived() {}

    @Nullable public static DerivedBlockDef block(ResourceLocation key, JsonObject json) {
        Json.unknownKeys(json, "the top level", BLOCK_KEYS);
        DerivedDef derived = derived(key, json, "block");
        if (derived == null) { return null; }
        return new DerivedBlockDef(key, Json.getString(json, "creativeTab", "").trim(), Json.strings(json, "requires"), derived);
    }

    @Nullable static ItemDef item(ResourceLocation key, JsonObject json) {
        DerivedDef derived = derived(key, json, "item");
        if (derived == null) { return null; }
        for (String ignored : NEEDS_RDPL_CLASS) {
            if (json.has(ignored)) { ContentLog.LOGGER.warn("The derived item {} sets {}, which needs an RDPL item class, so the key is ignored", key, ignored); }
        }
        return ItemDef.derived(key,
                Json.getString(json, "creativeTab", "").trim(),
                Json.strings(json, "requires"),
                ContentParserContainers.curioSlot(key, json),
                Collections.unmodifiableList(ContentParser.effects(key, Json.getJsonArray(json, "wornEffects", new JsonArray()), 0, false)),
                Collections.unmodifiableList(ContentParserContainers.wornAttributes(key, json)),
                ContentParserWeapons.weapon(key, json),
                ContentParserWeights.weight(json, key),
                Json.atLeast(json, "cooldown", 0, 0),
                ContentParserFireworks.firework(key, json),
                Json.getString(json, Json.RUNS, "").trim(),
                ScriptRef.read(key, json),
                ContentParserItemNeeds.needs(key, json),
                derived);
    }

    @Nullable static DerivedDef derived(ResourceLocation key, JsonObject json, String kind) {
        String named = Json.getString(json, kind, "").trim();
        ResourceLocation base = named.isEmpty() || named.indexOf(':') == named.length() - 1 ? null : ResourceLocation.tryParse(named);
        if (base == null) {
            ContentLog.LOGGER.error("Derived {} {} names no {} to copy, ignoring it", kind, key, kind);
            return null;
        }
        String addTo = Json.getString(json, "addTo", "").trim();
        return new DerivedDef(base, object(key, json, "set", kind), object(key, json, "returns", kind), object(key, json, "calls", kind), addTo.isEmpty() ? null : addTo, Json.getString(json, "name", "").trim(), object(key, json, "components", kind));
    }

    private static JsonObject object(ResourceLocation key, JsonObject json, String member, String kind) {
        if (!json.has(member)) { return new JsonObject(); }
        if (!json.get(member).isJsonObject()) {
            ContentLog.LOGGER.error("The {} of derived {} {} is not an object, so it is treated as empty", member, kind, key);
            return new JsonObject();
        }
        return json.getAsJsonObject(member);
    }
}
