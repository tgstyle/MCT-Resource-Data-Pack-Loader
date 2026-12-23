package mctmods.resourcedatapackloader.common.recipes;

import mctmods.resourcedatapackloader.common.stacks.ContentStacks;
import mctmods.resourcedatapackloader.core.util.json.JsonTree;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Stream;
import net.minecraft.resources.ResourceLocation;

final class RecipeWalk {
    private static final Set<String> SKIPPED = Set.of("type", "group", "category", "pattern", "conditions", "neoforge:conditions", "components", "nbt", "count", "subtracted");
    private static final Set<String> NOT_CONTENT = Set.of("type", "group", "category", "conditions", "neoforge:conditions");

    private RecipeWalk() {}

    record Read(Set<ResourceLocation> inItems, Set<ResourceLocation> inTags, Set<ResourceLocation> outItems, Set<ResourceLocation> outTags, boolean content, boolean pathIn, boolean pathOut) {
        boolean inputsFound() { return pathIn || !inItems.isEmpty() || !inTags.isEmpty(); }

        boolean outputsFound() { return pathOut || !outItems.isEmpty() || !outTags.isEmpty(); }

        Read plus(Read other) {
            return new Read(union(inItems, other.inItems), union(inTags, other.inTags), union(outItems, other.outItems), union(outTags, other.outTags), content || other.content, pathIn || other.pathIn, pathOut || other.pathOut);
        }
    }

    private static final class Found {
        final Set<ResourceLocation> inItems = new LinkedHashSet<>();
        final Set<ResourceLocation> inTags = new LinkedHashSet<>();
        final Set<ResourceLocation> outItems = new LinkedHashSet<>();
        final Set<ResourceLocation> outTags = new LinkedHashSet<>();

        Read done(boolean content, boolean pathIn, boolean pathOut) { return new Read(inItems, inTags, outItems, outTags, content, pathIn, pathOut); }
    }

    static Read read(JsonObject recipe) {
        Found found = new Found();
        boolean content = false;
        for (Map.Entry<String, JsonElement> member : recipe.entrySet()) {
            if (!NOT_CONTENT.contains(member.getKey())) { content = true; }
        }
        walk(recipe, false, found);
        return found.done(content, false, false);
    }

    static Read readPaths(JsonObject recipe, List<String> paths) {
        Found found = new Found();
        boolean pathIn = false;
        boolean pathOut = false;
        for (String path : paths) {
            JsonElement value = JsonTree.get(recipe, path);
            if (value == null) { continue; }
            boolean output = resultPath(path);
            if (output) { pathOut = true; }
            else { pathIn = true; }
            if (value.isJsonPrimitive()) { bare(value.getAsJsonPrimitive(), output, found); }
            else { walk(value, output, found); }
        }
        return found.done(false, pathIn, pathOut);
    }

    static List<Read> slots(JsonObject recipe) {
        List<Read> slots = new ArrayList<>();
        members(recipe, slots);
        return slots;
    }

    private static void members(JsonObject object, List<Read> into) {
        for (Map.Entry<String, JsonElement> member : object.entrySet()) {
            String name = member.getKey();
            if (!SKIPPED.contains(name) && !RecipeSwapJson.resultKey(name)) { slot(name, member.getValue(), into); }
        }
    }

    private static void slot(String name, JsonElement element, List<Read> into) {
        if (element.isJsonArray() && name.endsWith("s")) {
            for (JsonElement child : element.getAsJsonArray()) { slot("", child, into); }
            return;
        }
        if (element.isJsonObject() && container(element.getAsJsonObject())) {
            members(element.getAsJsonObject(), into);
            return;
        }
        Found found = new Found();
        if (element.isJsonPrimitive()) { bare(element.getAsJsonPrimitive(), false, found); }
        else { walk(element, false, found); }
        if (!found.inItems.isEmpty() || !found.inTags.isEmpty()) { into.add(found.done(false, false, false)); }
    }

    private static boolean container(JsonObject object) { return Stream.of("type", "neoforge:ingredient_type", "item", "id", "tag").noneMatch(object::has); }

    static boolean resultPath(String path) {
        for (String part : path.split("\\.", -1)) {
            if (RecipeSwapJson.resultKey(part)) { return true; }
        }
        return false;
    }

    private static void walk(JsonElement element, boolean output, Found found) {
        if (element.isJsonObject()) {
            for (Map.Entry<String, JsonElement> member : element.getAsJsonObject().entrySet()) {
                String name = member.getKey();
                if (SKIPPED.contains(name)) { continue; }
                boolean side = output || RecipeSwapJson.resultKey(name);
                JsonElement value = member.getValue();
                if (name.equals("tag") && value.isJsonPrimitive() && value.getAsJsonPrimitive().isString()) { tag(value.getAsString(), side, found); }
                else if (value.isJsonPrimitive()) { bare(value.getAsJsonPrimitive(), side, found); }
                else { walk(value, side, found); }
            }
        }
        else if (element.isJsonArray()) {
            JsonArray array = element.getAsJsonArray();
            for (JsonElement value : array) {
                if (value.isJsonPrimitive()) { bare(value.getAsJsonPrimitive(), output, found); }
                else { walk(value, output, found); }
            }
        }
    }

    private static void bare(JsonPrimitive value, boolean output, Found found) {
        if (!value.isString()) { return; }
        String text = value.getAsString();
        if (text.startsWith("#")) { tag(text.substring(1), output, found); }
        else { item(text, output, found); }
    }

    private static void item(String text, boolean output, Found found) {
        ResourceLocation id = ResourceLocation.tryParse(text);
        if (id == null || !ContentStacks.registered(id)) { return; }
        (output ? found.outItems : found.inItems).add(id);
    }

    private static void tag(String text, boolean output, Found found) {
        ResourceLocation id = ResourceLocation.tryParse(text);
        if (id == null) { return; }
        (output ? found.outTags : found.inTags).add(id);
    }

    private static Set<ResourceLocation> union(Set<ResourceLocation> first, Set<ResourceLocation> second) {
        Set<ResourceLocation> both = new LinkedHashSet<>(first);
        both.addAll(second);
        return both;
    }
}
