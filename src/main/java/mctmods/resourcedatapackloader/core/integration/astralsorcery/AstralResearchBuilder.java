package mctmods.resourcedatapackloader.core.integration.astralsorcery;

import mctmods.resourcedatapackloader.core.util.bridge.AdapterEntry;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterJson;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;

final class AstralResearchBuilder {
    private static final String PAGE = "hellfirepvp.astralsorcery.client.gui.journal.page.JournalPage";
    private static final String QUERY = "hellfirepvp.astralsorcery.client.util.resource.TextureQuery";
    private static final String SPRITE = "hellfirepvp.astralsorcery.client.util.resource.SpriteQuery";
    private static final String LOCATION = "hellfirepvp.astralsorcery.client.util.resource.AssetLoader$TextureLocation";
    private static final int LIMIT = 100;
    private static final List<String> OPS = Collections.unmodifiableList(Arrays.asList("node", "move", "connect", "disconnect"));
    private static final List<String> NODE_KEYS = Collections.unmodifiableList(Arrays.asList("op", "name", "tab", "x", "z", "icon", "texture", "pages", "connections"));
    private static final List<String> MOVE_KEYS = Collections.unmodifiableList(Arrays.asList("op", "name", "x", "z"));
    private static final List<String> LINK_KEYS = Collections.unmodifiableList(Arrays.asList("op", "from", "to"));
    private static final List<String> TEXTURE_KEYS = Collections.unmodifiableList(Arrays.asList("location", "name", "rows", "columns"));
    private static final List<String> PAGE_KEYS = Collections.unmodifiableList(Arrays.asList("type", "key", "output"));
    private static final List<String> TABS = Collections.unmodifiableList(Arrays.asList("discovery", "exploration", "attunement", "constellation", "radiance", "brilliance"));
    private static final List<String> TAB_NAMES = Collections.unmodifiableList(Arrays.asList("DISCOVERY", "BASIC_CRAFT", "ATTUNEMENT", "CONSTELLATION", "RADIANCE", "BRILLIANCE"));
    private static final List<String> RECIPES = Collections.unmodifiableList(Arrays.asList("discovery", "attunement", "constellation", "trait"));
    private static final List<String> LEVELS = Collections.unmodifiableList(Arrays.asList("DISCOVERY", "ATTUNEMENT", "CONSTELLATION_CRAFT", "TRAIT_CRAFT"));
    private static final List<String> PAGE_CLASSES = Collections.unmodifiableList(Arrays.asList("DiscoveryRecipe", "AttunementRecipe", "ConstellationRecipe", "TraitRecipe"));

    private AstralResearchBuilder() {}

    @Nullable static AdapterEntry node(JsonObject entry, String where) throws ReflectiveOperationException {
        Json.unknownKeys(entry, where, NODE_KEYS);
        String name = Json.text(entry, "name", "");
        int tab = TABS.indexOf(Json.text(entry, "tab", "").toLowerCase(Locale.ROOT));
        Integer x = AdapterJson.whole(entry, "x", where, -LIMIT, LIMIT);
        Integer z = AdapterJson.whole(entry, "z", where, -LIMIT, LIMIT);
        if (x == null || z == null) { return null; }
        if (name.isEmpty()) { return AdapterJson.fail(where, "name must name the new node"); }
        if (tab < 0) { return AdapterJson.fail(where, "tab must be one of " + TABS); }
        if (AstralResearchNodes.find(name) != null) { return AdapterJson.fail(where, "node " + name + " already exists"); }
        Object progression = Objects.requireNonNull(AstralResearchNodes.constant(AstralResearchNodes.PROGRESSION, TAB_NAMES.get(tab)));
        Object taken = AstralResearchNodes.occupant(progression, x, z, null);
        if (taken != null) { return AdapterJson.fail(where, "position " + x + ", " + z + " in " + TABS.get(tab) + " is held by " + AstralResearchNodes.nameOf(taken)); }
        List<Object> sources = sources(entry, where);
        List<Object> pages = pages(entry, where);
        Object node = sources == null || pages == null ? null : create(entry, where, name, x, z);
        if (node == null) { return null; }
        for (Object page : pages) { AdapterReflect.call(node, "addPage", page); }
        AstralResearchNodes.links(node).addAll(sources);
        return new AdapterEntry(node, progression);
    }

    @Nullable static AstralResearchChange change(String op, JsonObject entry, String where) throws ReflectiveOperationException {
        if ("move".equals(op)) { return move(entry, where); }
        if ("connect".equals(op)) {
            Object[] ends = ends(entry, where);
            if (ends == null) { return null; }
            return AstralResearchNodes.linked(ends[0], ends[1]) ? AdapterJson.fail(where, "the nodes are already connected") : new AstralResearchChange.Link(ends[0], ends[1], true);
        }
        if ("disconnect".equals(op)) {
            Object[] ends = ends(entry, where);
            if (ends == null) { return null; }
            return AstralResearchNodes.linked(ends[0], ends[1]) ? new AstralResearchChange.Link(ends[0], ends[1], false) : AdapterJson.fail(where, "the nodes are not connected");
        }
        return AdapterJson.fail(where, "op must be one of " + OPS);
    }

    @Nullable private static AstralResearchChange move(JsonObject entry, String where) throws ReflectiveOperationException {
        Json.unknownKeys(entry, where, MOVE_KEYS);
        String name = Json.text(entry, "name", "");
        Object node = AstralResearchNodes.find(name);
        Integer x = AdapterJson.whole(entry, "x", where, -LIMIT, LIMIT);
        Integer z = AdapterJson.whole(entry, "z", where, -LIMIT, LIMIT);
        if (x == null || z == null) { return null; }
        if (node == null) { return AdapterJson.fail(where, "node " + name + " does not exist"); }
        Object taken = AstralResearchNodes.occupant(AstralResearchNodes.progressionOf(node), x, z, node);
        if (taken != null) { return AdapterJson.fail(where, "position " + x + ", " + z + " is held by " + AstralResearchNodes.nameOf(taken)); }
        return new AstralResearchChange.Move(node, AstralResearchNodes.xOf(node), AstralResearchNodes.zOf(node), x, z);
    }

    @Nullable private static Object[] ends(JsonObject entry, String where) throws ReflectiveOperationException {
        Json.unknownKeys(entry, where, LINK_KEYS);
        Object from = AstralResearchNodes.find(Json.text(entry, "from", ""));
        Object to = AstralResearchNodes.find(Json.text(entry, "to", ""));
        if (from == null || to == null) { return AdapterJson.fail(where, "from and to must each name an existing node"); }
        if (from.equals(to)) { return AdapterJson.fail(where, "from and to name the same node"); }
        return new Object[] {from, to};
    }

    @Nullable private static List<Object> sources(JsonObject entry, String where) throws ReflectiveOperationException {
        List<Object> found = new ArrayList<>();
        if (!entry.has("connections")) { return found; }
        JsonElement held = entry.get("connections");
        if (!held.isJsonArray()) { return AdapterJson.fail(where, "connections must be a list of node names"); }
        for (JsonElement each : held.getAsJsonArray()) {
            String text = Json.text(each);
            Object source = text == null ? null : AstralResearchNodes.find(text);
            if (source == null) { return AdapterJson.fail(where, "connections names " + each + ", which is no node"); }
            if (found.contains(source)) { return AdapterJson.fail(where, "connections names " + text + " twice"); }
            found.add(source);
        }
        return found;
    }

    @Nullable private static List<Object> pages(JsonObject entry, String where) throws ReflectiveOperationException {
        List<Object> found = new ArrayList<>();
        if (!entry.has("pages")) { return found; }
        JsonElement held = entry.get("pages");
        if (!held.isJsonArray()) { return AdapterJson.fail(where, "pages must be a list of page objects"); }
        for (JsonElement each : held.getAsJsonArray()) {
            Object page = each.isJsonObject() ? page(each.getAsJsonObject(), where) : AdapterJson.fail(where, "a page must be an object");
            if (page == null) { return null; }
            found.add(page);
        }
        return found;
    }

    @Nullable private static Object page(JsonObject page, String where) throws ReflectiveOperationException {
        Json.unknownKeys(page, where + " page", PAGE_KEYS);
        String type = Json.text(page, "type", "");
        if ("empty".equals(type)) { return AdapterReflect.create(AdapterReflect.type(PAGE + "Empty")); }
        if ("text".equals(type)) {
            String key = Json.text(page, "key", "");
            return key.isEmpty() ? AdapterJson.fail(where, "a text page needs its lang key in key") : AdapterReflect.create(AdapterReflect.type(PAGE + "Text"), key);
        }
        int recipe = RECIPES.indexOf(type);
        if (recipe < 0) { return AdapterJson.fail(where, "a page type is text, empty or one of " + RECIPES); }
        ItemStack output = AdapterJson.item(page, "output", where);
        if (output == null) { return null; }
        Object found = recipe(recipe, output);
        return found == null ? AdapterJson.fail(where, "no " + type + " altar recipe makes " + output.getDisplayName()) : AdapterReflect.create(AdapterReflect.type(PAGE + PAGE_CLASSES.get(recipe)), found);
    }

    @Nullable private static Object recipe(int index, ItemStack output) throws ReflectiveOperationException {
        List<Object> held = AstralAltar.recipes().get(AstralResearchNodes.constant(AstralAltar.LEVEL, LEVELS.get(index)));
        if (held == null) { return null; }
        Object found = null;
        for (Object each : held) {
            if (output.isItemEqual((ItemStack) AdapterReflect.call(each, "getOutputForMatching"))) { found = each; }
        }
        return found;
    }

    @Nullable private static Object create(JsonObject entry, String where, String name, int x, int z) throws ReflectiveOperationException {
        if (entry.has("icon") == entry.has("texture")) { return AdapterJson.fail(where, "give exactly one of icon (an item) and texture"); }
        Object icon = entry.has("icon") ? AdapterJson.item(entry, "icon", where) : texture(Json.object(entry, "texture"), where);
        if (icon == null) { return null; }
        return AdapterReflect.createExact(AdapterReflect.type(AstralResearchNodes.NODE), new Class<?>[] {icon.getClass(), String.class, int.class, int.class}, icon, name, x, z);
    }

    @Nullable private static Object texture(JsonObject texture, String where) throws ReflectiveOperationException {
        Json.unknownKeys(texture, where + " texture", TEXTURE_KEYS);
        Object location = AstralResearchNodes.constant(LOCATION, Json.text(texture, "location", ""));
        String file = Json.text(texture, "name", "");
        if (location == null || file.isEmpty() || file.endsWith(".png")) { return AdapterJson.fail(where, "texture needs a location (items, blocks, gui, misc, models, effect or environment) and a name without .png"); }
        if (!texture.has("rows") && !texture.has("columns")) { return AdapterReflect.create(AdapterReflect.type(QUERY), location, file); }
        Integer rows = AdapterJson.whole(texture, "rows", where, 1, 64);
        Integer columns = AdapterJson.whole(texture, "columns", where, 1, 64);
        return rows == null || columns == null ? null : AdapterReflect.create(AdapterReflect.type(SPRITE), location, file, rows, columns);
    }
}
