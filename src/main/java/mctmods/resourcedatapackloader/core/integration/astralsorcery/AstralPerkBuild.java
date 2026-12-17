package mctmods.resourcedatapackloader.core.integration.astralsorcery;

import mctmods.resourcedatapackloader.core.util.Enums;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterJson;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.awt.Point;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.common.MinecraftForge;

final class AstralPerkBuild {
    private static final String ATTRIBUTE_PERK = "hellfirepvp.astralsorcery.common.constellation.perk.attribute.AttributeModifierPerk";
    private static final String MODE = "hellfirepvp.astralsorcery.common.constellation.perk.attribute.PerkAttributeModifier$Mode";
    private static final String TYPES = "hellfirepvp.astralsorcery.common.constellation.perk.attribute.AttributeTypeRegistry";
    private static final List<String> KEYS = Collections.unmodifiableList(Arrays.asList("op", "perk", "x", "y", "connect", "modifiers"));
    private static final List<String> MODIFIER_KEYS = Collections.unmodifiableList(Arrays.asList("type", "mode", "value"));

    private AstralPerkBuild() {}

    @Nullable static AstralPerkOp read(JsonObject entry, String where) throws ReflectiveOperationException {
        Json.unknownKeys(entry, where, KEYS);
        String id = Json.text(entry.get("perk"));
        if (id == null || id.indexOf(':') <= 0) { return AdapterJson.fail(where, "perk must be an id with a namespace such as rdpl:swift"); }
        if (AstralPerkTree.perk(id) != null) { return AdapterJson.fail(where, "perk " + id + " already exists, remove it first"); }
        Integer x = AdapterJson.whole(entry, "x", where, -1000, 1000);
        Integer y = AdapterJson.whole(entry, "y", where, -1000, 1000);
        if (x == null || y == null) { return null; }
        Object holder = AstralPerkTree.occupant(new Point(x, y), null);
        if (holder != null) { return AdapterJson.fail(where, "point " + x + "," + y + " is taken by " + AstralPerkTree.id(holder)); }
        List<Object> links = links(entry, where);
        List<Object[]> modifiers = modifiers(entry, where);
        if (links == null || modifiers == null) { return null; }
        Object perk = AdapterReflect.create(AdapterReflect.type(ATTRIBUTE_PERK), new ResourceLocation(id.trim()), x, y);
        for (Object[] each : modifiers) { AdapterReflect.call(perk, "addModifier", each[0], each[1], each[2]); }
        return new Add(perk, links);
    }

    @Nullable private static List<Object> links(JsonObject entry, String where) throws ReflectiveOperationException {
        List<Object> links = new ArrayList<>();
        for (String name : Json.strings(entry, "connect")) {
            Object other = AstralPerkTree.perk(name);
            if (other == null) { return AdapterJson.fail(where, "connect names " + name + ", which is not a perk in the tree"); }
            links.add(other);
        }
        return links.isEmpty() ? AdapterJson.fail(where, "connect must name at least one perk, an unconnected perk can never be unlocked") : links;
    }

    @Nullable private static List<Object[]> modifiers(JsonObject entry, String where) throws ReflectiveOperationException {
        JsonElement held = entry.get("modifiers");
        if (held == null || !held.isJsonArray() || held.getAsJsonArray().size() == 0) { return AdapterJson.fail(where, "modifiers must be an array with at least one modifier"); }
        List<Object[]> out = new ArrayList<>();
        for (JsonElement each : held.getAsJsonArray()) {
            Object[] made = each.isJsonObject() ? modifier(each.getAsJsonObject(), where) : AdapterJson.fail(where, "a modifiers entry must be an object");
            if (made == null) { return null; }
            out.add(made);
        }
        return out;
    }

    @Nullable private static Object[] modifier(JsonObject json, String where) throws ReflectiveOperationException {
        Json.unknownKeys(json, where, MODIFIER_KEYS);
        String type = Json.text(json.get("type"));
        String mode = Json.text(json.get("mode"));
        Class<?> modes = AdapterReflect.type(MODE);
        Object found = mode == null ? null : Enums.byName(Arrays.asList(modes.getEnumConstants()), each -> ((Enum<?>) each).name(), mode);
        Double value = AstralPerkOps.decimal(json, "value", where, -1000.0);
        if (type == null || AdapterReflect.invoke(null, AdapterReflect.type(TYPES), "getType", type.trim()) == null) { return AdapterJson.fail(where, "type " + type + " is not an Astral attribute type such as astralsorcery.movespeed"); }
        if (found == null) { return AdapterJson.fail(where, "mode " + mode + " is unknown, use addition, added_multiply or stacking_multiply"); }
        return value == null ? null : new Object[]{value.floatValue(), found, type.trim()};
    }

    private static final class Add implements AstralPerkOp {
        private final Object perk;
        private final List<Object> others;
        @Nullable private AstralPerkLinks before;

        Add(Object perk, List<Object> others) {
            this.perk = perk;
            this.others = others;
        }

        @Override public void apply() throws ReflectiveOperationException {
            before = new AstralPerkLinks();
            AstralPerkTree.register(perk);
            for (Object other : others) { AstralPerkTree.connect(perk, other); }
        }

        @Override public void revert() throws ReflectiveOperationException {
            if (before == null) { return; }
            MinecraftForge.EVENT_BUS.unregister(perk);
            before.restore();
        }
    }
}
