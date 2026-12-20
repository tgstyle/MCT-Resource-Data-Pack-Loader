package mctmods.resourcedatapackloader.core.integration.tconstruct;

import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import slimeknights.tconstruct.library.TinkerRegistry;
import slimeknights.tconstruct.library.materials.ArrowShaftMaterialStats;
import slimeknights.tconstruct.library.materials.BowMaterialStats;
import slimeknights.tconstruct.library.materials.BowStringMaterialStats;
import slimeknights.tconstruct.library.materials.ExtraMaterialStats;
import slimeknights.tconstruct.library.materials.FletchingMaterialStats;
import slimeknights.tconstruct.library.materials.HandleMaterialStats;
import slimeknights.tconstruct.library.materials.HeadMaterialStats;
import slimeknights.tconstruct.library.materials.IMaterialStats;
import slimeknights.tconstruct.library.materials.Material;
import slimeknights.tconstruct.library.materials.MaterialTypes;
import slimeknights.tconstruct.library.materials.ProjectileMaterialStats;

final class TinkerMaterialStats {
    static final List<String> KEYS = Collections.unmodifiableList(Arrays.asList("head", "handle", "extra", "bow", "bowString", "projectile", "arrowShaft", "fletching", "core", "plates", "trim"));

    private TinkerMaterialStats() {}

    static void apply(Material material, JsonObject entry, Object owner) {
        if (entry.has("head")) { head(material, Json.object(entry, "head")); }
        if (entry.has("handle")) { handle(material, Json.object(entry, "handle")); }
        if (entry.has("extra")) { extra(material, Json.object(entry, "extra")); }
        if (entry.has("bow")) { bow(material, Json.object(entry, "bow")); }
        if (entry.has("bowString")) { bowString(material, Json.object(entry, "bowString")); }
        if (entry.has("projectile")) { set(material, new ProjectileMaterialStats()); }
        if (entry.has("arrowShaft")) { arrowShaft(material, Json.object(entry, "arrowShaft")); }
        if (entry.has("fletching")) { fletching(material, Json.object(entry, "fletching")); }
        TinkerArmorStats.apply(material, entry, owner);
    }

    static void set(Material material, IMaterialStats stat) {
        if (material.hasStats(stat.getIdentifier())) { material.addStats(stat); }
        else { TinkerRegistry.addMaterialStats(material, stat); }
    }

    private static void head(Material material, JsonObject json) {
        HeadMaterialStats old = material.getStats(MaterialTypes.HEAD);
        int durability = Json.getInt(json, "durability", old == null ? 100 : old.durability);
        float speed = Json.getFloat(json, "speed", old == null ? 1.0F : old.miningspeed);
        float attack = Json.getFloat(json, "attack", old == null ? 1.0F : old.attack);
        int level = Json.getInt(json, "level", old == null ? 0 : old.harvestLevel);
        set(material, new HeadMaterialStats(durability, speed, attack, level));
    }

    private static void handle(Material material, JsonObject json) {
        HandleMaterialStats old = material.getStats(MaterialTypes.HANDLE);
        float modifier = Json.getFloat(json, "modifier", old == null ? 1.0F : old.modifier);
        int durability = Json.getInt(json, "durability", old == null ? 0 : old.durability);
        set(material, new HandleMaterialStats(modifier, durability));
    }

    private static void extra(Material material, JsonObject json) {
        ExtraMaterialStats old = material.getStats(MaterialTypes.EXTRA);
        set(material, new ExtraMaterialStats(Json.getInt(json, "durability", old == null ? 0 : old.extraDurability)));
    }

    private static void bow(Material material, JsonObject json) {
        BowMaterialStats old = material.getStats(MaterialTypes.BOW);
        float drawSpeed = Json.getFloat(json, "drawSpeed", old == null ? 1.0F : old.drawspeed);
        float range = Json.getFloat(json, "range", old == null ? 1.0F : old.range);
        float damage = Json.getFloat(json, "damage", old == null ? 0.0F : old.bonusDamage);
        set(material, new BowMaterialStats(drawSpeed, range, damage));
    }

    private static void bowString(Material material, JsonObject json) {
        BowStringMaterialStats old = material.getStats(MaterialTypes.BOWSTRING);
        set(material, new BowStringMaterialStats(Json.getFloat(json, "modifier", old == null ? 1.0F : old.modifier)));
    }

    private static void arrowShaft(Material material, JsonObject json) {
        ArrowShaftMaterialStats old = material.getStats(MaterialTypes.SHAFT);
        float modifier = Json.getFloat(json, "modifier", old == null ? 1.0F : old.modifier);
        int bonusAmmo = Json.getInt(json, "bonusAmmo", old == null ? 0 : old.bonusAmmo);
        set(material, new ArrowShaftMaterialStats(modifier, bonusAmmo));
    }

    private static void fletching(Material material, JsonObject json) {
        FletchingMaterialStats old = material.getStats(MaterialTypes.FLETCHING);
        float accuracy = Json.getFloat(json, "accuracy", old == null ? 1.0F : old.accuracy);
        float modifier = Json.getFloat(json, "modifier", old == null ? 1.0F : old.modifier);
        set(material, new FletchingMaterialStats(accuracy, modifier));
    }
}
