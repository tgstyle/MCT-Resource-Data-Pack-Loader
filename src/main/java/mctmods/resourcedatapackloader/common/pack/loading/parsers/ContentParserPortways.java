package mctmods.resourcedatapackloader.common.pack.loading.parsers;

import mctmods.resourcedatapackloader.common.pack.definitions.blocks.CarryDef;
import mctmods.resourcedatapackloader.common.pack.definitions.effects.CostPart;
import mctmods.resourcedatapackloader.common.pack.definitions.portals.GateDef;
import mctmods.resourcedatapackloader.common.pack.definitions.portals.PortwayCost;
import mctmods.resourcedatapackloader.common.pack.definitions.portals.PortwayDef;
import mctmods.resourcedatapackloader.common.pack.definitions.portals.PortwayItemDef;
import mctmods.resourcedatapackloader.common.pack.definitions.portals.PortwayMenu;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import javax.annotation.Nullable;

public final class ContentParserPortways {
    private static final String[] BUTTONS = {"previous", "sort", "page", "next", "scope"};
    private static final List<String> PORTWAY_KEYS = Collections.unmodifiableList(Arrays.asList("scope", "global", "activateSound", "travelSound", "names", "allow", "deny", "crossDimension", "gate", "network", "tall", "facing", "activateParticle", "travelParticle", "carry", "cost", "menu"));
    private static final List<String> ITEM_KEYS = Collections.unmodifiableList(Arrays.asList("scope", "global", "activateSound", "travelSound", "names", "allow", "deny", "crossDimension", "gate", "network", "tall", "facing", "activateParticle", "travelParticle", "carry", "cost", "menu", "consume", "bind"));
    private static final List<String> CARRY_KEYS = Collections.unmodifiableList(Arrays.asList("mount", "leashed", "pets", "crossDimension"));
    private static final List<String> COST_KEYS = Collections.unmodifiableList(Arrays.asList("xp", "item", "health", "hunger", "cooldown"));
    private static final List<String> PART_KEYS = Collections.unmodifiableList(Arrays.asList("id", "amount", "perBlocks", "dimension", "max", "points"));
    private static final List<String> COST_ITEM_KEYS = Collections.unmodifiableList(Arrays.asList("id", "amount", "perBlocks", "dimension", "max", "points", "from"));
    private static final List<String> FROM = Collections.unmodifiableList(Arrays.asList(CostPart.INVENTORY, CostPart.ENDER));
    private static final List<String> MENU_KEYS = Collections.unmodifiableList(Arrays.asList("order", "previous", "next", "page", "sort", "locked", "scope", "slots"));
    private static final List<String> SLOT_KEYS = Collections.unmodifiableList(Arrays.asList(BUTTONS));

    private ContentParserPortways() {}

    @Nullable static PortwayDef portway(JsonObject json) {
        JsonObject held = Json.objectOrNull(json, "portway");
        if (held == null) { return null; }
        Json.unknownKeys(held, "portway", PORTWAY_KEYS);
        return settings(held, false);
    }

    @Nullable static PortwayItemDef item(JsonObject json) {
        JsonObject held = Json.objectOrNull(json, "portway");
        if (held == null) { return null; }
        Json.unknownKeys(held, "portway", ITEM_KEYS);
        return new PortwayItemDef(settings(held, true), Json.getBoolean(held, "consume", false), Json.getBoolean(held, "bind", false));
    }

    private static boolean toggleAsked(JsonObject held) {
        JsonElement element = held.get("global");
        return element != null && Json.isString(element) && "toggle".equalsIgnoreCase(element.getAsString().trim());
    }

    private static PortwayDef settings(JsonObject held, boolean item) {
        boolean asked = toggleAsked(held);
        String scope = Json.choice(held, "scope", !asked && Json.getBoolean(held, "global", false) ? GateDef.GLOBAL : GateDef.PLAYER, "Portway", ContentParserWorlds.SCOPES);
        boolean toggle = asked;
        if (asked && item) {
            ContentLog.LOGGER.warn("Portway global toggle ignored: a portway item has no scope to switch");
            toggle = false;
        }
        else if (asked && GateDef.GLOBAL.equals(scope)) {
            ContentLog.LOGGER.warn("Portway global toggle ignored: scope is global");
            toggle = false;
        }
        return new PortwayDef(Json.getString(held, "activateSound", PortwayDef.PLAIN.activateSound).trim(),
                Json.getString(held, "travelSound", PortwayDef.PLAIN.travelSound).trim(),
                Json.names(held, "names"),
                dimensions(held, "allow"),
                dimensions(held, "deny"),
                Json.getBoolean(held, "crossDimension", true),
                Json.getString(held, "gate", "").trim(),
                Json.getString(held, "network", "").trim(),
                scope,
                toggle,
                Json.getBoolean(held, "tall", false),
                Json.getBoolean(held, "facing", false),
                Json.getString(held, "activateParticle", "").trim(),
                Json.getString(held, "travelParticle", "").trim(),
                carry(Json.object(held, "carry")),
                cost(Json.object(held, "cost")), menu(Json.object(held, "menu"), toggle));
    }

    private static PortwayMenu menu(JsonObject json, boolean scoped) {
        PortwayMenu plain = PortwayMenu.PLAIN;
        Json.unknownKeys(json, "portway.menu", MENU_KEYS);
        JsonObject slots = Json.object(json, "slots");
        Json.unknownKeys(slots, "portway.menu.slots", SLOT_KEYS);
        int[] at = columns(slots, scoped);
        return new PortwayMenu(Json.choice(json, "order", plain.order, "Portway menu", PortwayMenu.ORDERS),
                icon(json, "previous", plain.previous), icon(json, "next", plain.next), icon(json, "page", plain.page),
                icon(json, "sort", plain.sort), icon(json, "locked", plain.locked), icon(json, "scope", plain.scope),
                PortwayMenu.BOTTOM + at[0], PortwayMenu.BOTTOM + at[1], PortwayMenu.BOTTOM + at[2], PortwayMenu.BOTTOM + at[3], PortwayMenu.BOTTOM + at[4]);
    }

    private static int[] columns(JsonObject slots, boolean scoped) {
        int[] defaults = {PortwayMenu.PREVIOUS_COLUMN, PortwayMenu.SORT_COLUMN, PortwayMenu.PAGE_COLUMN, PortwayMenu.NEXT_COLUMN, PortwayMenu.SCOPE_COLUMN};
        int[] at = new int[BUTTONS.length];
        String[] taken = new String[PortwayMenu.WIDTH];
        for (int button = 0; button < (scoped ? BUTTONS.length : BUTTONS.length - 1); button++) {
            String name = BUTTONS[button];
            int column = column(slots, name, defaults[button]);
            if (taken[column] != null) {
                int free = taken[defaults[button]] == null ? defaults[button] : 0;
                while (taken[free] != null) { free++; }
                ContentLog.LOGGER.warn("Portway menu slots.{} column {} is taken by {}, using {}", name, column, taken[column], free);
                column = free;
            }
            taken[column] = name;
            at[button] = column;
        }
        if (!scoped) { at[BUTTONS.length - 1] = defaults[BUTTONS.length - 1]; }
        return at;
    }

    private static int column(JsonObject slots, String name, int fallback) {
        if (!slots.has(name)) { return fallback; }
        JsonElement element = slots.get(name);
        if (element.isJsonPrimitive() && element.getAsJsonPrimitive().isNumber()) {
            double value = element.getAsDouble();
            if (value == Math.rint(value) && value >= 0 && value < PortwayMenu.WIDTH) { return (int) value; }
        }
        ContentLog.LOGGER.warn("Portway menu slots.{}={} is not 0 to 8, using {}", name, element, fallback);
        return fallback;
    }

    private static String icon(JsonObject json, String key, String fallback) {
        String id = Json.getString(json, key, fallback).trim();
        return id.isEmpty() ? fallback : id;
    }

    private static CarryDef carry(JsonObject json) {
        Json.unknownKeys(json, "portway.carry", CARRY_KEYS);
        return new CarryDef(Json.getBoolean(json, "mount", false), Json.getBoolean(json, "leashed", false), Json.getBoolean(json, "pets", false), Json.getBoolean(json, "crossDimension", true));
    }

    private static List<Integer> dimensions(JsonObject held, String key) {
        if (!held.has(key)) { return Collections.emptyList(); }
        return Collections.unmodifiableList(Json.ints(Json.getJsonArray(held, key, new JsonArray()), key));
    }

    private static PortwayCost cost(JsonObject json) {
        Json.unknownKeys(json, "portway.cost", COST_KEYS);
        return new PortwayCost(part(Json.object(json, "xp"), "xp"), part(Json.object(json, "item"), "item"), part(Json.object(json, "health"), "health"), part(Json.object(json, "hunger"), "hunger"), Json.atLeast(json, "cooldown", 0, 0));
    }

    private static CostPart part(JsonObject json, String member) {
        boolean item = "item".equals(member);
        Json.unknownKeys(json, "portway.cost." + member, item ? COST_ITEM_KEYS : PART_KEYS);
        boolean fromEnder = item && CostPart.ENDER.equals(Json.choice(json, "from", CostPart.INVENTORY, "portway.cost.item", FROM));
        return new CostPart(Json.getString(json, "id", "").trim(), Json.atLeast(json, "amount", 0, 0), Json.atLeast(json, "perBlocks", 0, 0),
                Json.atLeast(json, "dimension", 0, 0), Json.atLeast(json, "max", 0, 0), Json.getBoolean(json, "points", false), fromEnder);
    }
}
