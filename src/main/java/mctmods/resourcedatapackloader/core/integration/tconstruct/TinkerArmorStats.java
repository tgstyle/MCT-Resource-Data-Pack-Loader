package mctmods.resourcedatapackloader.core.integration.tconstruct;

import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import javax.annotation.Nullable;
import net.minecraftforge.fml.common.Loader;
import slimeknights.tconstruct.library.materials.IMaterialStats;
import slimeknights.tconstruct.library.materials.Material;

final class TinkerArmorStats {
    private static final String PACKAGE = "c4.conarm.lib.materials.";

    private TinkerArmorStats() {}

    static void apply(Material material, JsonObject entry, Object owner) {
        if (!entry.has("core") && !entry.has("plates") && !entry.has("trim")) { return; }
        if (!Loader.isModLoaded("conarm")) {
            ContentLog.LOGGER.error("Tinkers material {} in {} has armor stats, which need Construct's Armory, skipping them", material.identifier, owner);
            return;
        }
        try {
            if (entry.has("core")) { core(material, Json.object(entry, "core")); }
            if (entry.has("plates")) { plates(material, Json.object(entry, "plates")); }
            if (entry.has("trim")) { trim(material, Json.object(entry, "trim")); }
        } catch (ReflectiveOperationException e) {
            ContentLog.LOGGER.error("Could not set the Construct's Armory stats of Tinkers material {} from {}", material.identifier, owner, e);
        }
    }

    private static void core(Material material, JsonObject json) throws ReflectiveOperationException {
        IMaterialStats old = material.getStats("core");
        float durability = Json.getFloat(json, "durability", value(old, "durability", 1.0F));
        float defense = Json.getFloat(json, "defense", value(old, "defense", 0.0F));
        TinkerMaterialStats.set(material, (IMaterialStats) AdapterReflect.create(AdapterReflect.type(PACKAGE + "CoreMaterialStats"), durability, defense));
    }

    private static void plates(Material material, JsonObject json) throws ReflectiveOperationException {
        IMaterialStats old = material.getStats("plates");
        float modifier = Json.getFloat(json, "modifier", value(old, "modifier", 1.0F));
        float durability = Json.getFloat(json, "durability", value(old, "durability", 0.0F));
        float toughness = Json.getFloat(json, "toughness", value(old, "toughness", 0.0F));
        TinkerMaterialStats.set(material, (IMaterialStats) AdapterReflect.create(AdapterReflect.type(PACKAGE + "PlatesMaterialStats"), modifier, durability, toughness));
    }

    private static void trim(Material material, JsonObject json) throws ReflectiveOperationException {
        IMaterialStats old = material.getStats("trim");
        float durability = Json.getFloat(json, "durability", value(old, "extraDurability", 0.0F));
        TinkerMaterialStats.set(material, (IMaterialStats) AdapterReflect.create(AdapterReflect.type(PACKAGE + "TrimMaterialStats"), durability));
    }

    private static float value(@Nullable IMaterialStats old, String field, float fallback) throws ReflectiveOperationException {
        return old == null ? fallback : old.getClass().getField(field).getFloat(old);
    }
}
