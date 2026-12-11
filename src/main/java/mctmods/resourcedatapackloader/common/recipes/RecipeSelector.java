package mctmods.resourcedatapackloader.common.recipes;

import mctmods.resourcedatapackloader.common.stacks.ContentStacks;
import mctmods.resourcedatapackloader.common.util.ItemSelection;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.concurrent.Registered;
import mctmods.resourcedatapackloader.core.util.json.Json;
import mctmods.resourcedatapackloader.core.util.json.JsonTree;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;
import javax.annotation.Nullable;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.display.SlotDisplayContext;
import net.minecraft.world.level.Level;

public final class RecipeSelector {
    private static final String NAMES = "names";
    private static final String NAMESPACES = "namespaces";
    static final String OUTPUTS = "outputs";
    private static final String REGEX = "regex";
    static final String TYPES = "types";
    static final String INPUTS = "inputs";
    private static final String GROUPS = "groups";
    private static final String PATHS = "paths";
    private static final String MATCH = "match";
    public static final List<String> KEYS = List.of(NAMES, NAMESPACES, REGEX, TYPES, INPUTS, OUTPUTS, GROUPS, PATHS, MATCH);
    private static final List<String> JUDGED = List.of(TYPES, NAMES, NAMESPACES, REGEX, OUTPUTS, INPUTS, GROUPS);
    private final Set<String> named = new LinkedHashSet<>();
    private final Set<String> prefixes = new LinkedHashSet<>();
    private final Set<String> spaces = new LinkedHashSet<>();
    private final Set<Item> outputItems = new LinkedHashSet<>();
    private final Set<TagKey<Item>> outputTags = new LinkedHashSet<>();
    private final List<Pattern> patterns = new ArrayList<>();
    private final RecipeTypeFilter types = new RecipeTypeFilter();
    private final ItemSelection inputs = new ItemSelection("Recipe selector input", "matches");
    private final Set<String> groups = new LinkedHashSet<>();
    private final List<String> paths = new ArrayList<>();
    private final Set<String> listed = new LinkedHashSet<>();
    private boolean all;
    private boolean badMatch;
    private int invalid;

    int invalid() { return invalid; }

    static boolean lacksRecipes(String kind, Identifier key, JsonObject json) {
        if (json.has("recipes") && json.get("recipes").isJsonObject()) { return false; }
        ContentLog.LOGGER.error("{} file {} needs a recipes object saying which recipes it covers, ignoring it", kind, key);
        return true;
    }

    @Nullable public static RecipeSelector scopeOf(String kind, Identifier key, JsonObject json) {
        RecipeSelector scope = new RecipeSelector();
        scope.read(key, json);
        if (!scope.selectsNothing()) { return scope; }
        ContentLog.LOGGER.error("{} file {} selects no recipes, ignoring it", kind, key);
        return null;
    }

    boolean selectsNothing() { return named.isEmpty() && prefixes.isEmpty() && spaces.isEmpty() && outputItems.isEmpty() && outputTags.isEmpty() && patterns.isEmpty() && groups.isEmpty() && types.isEmpty() && inputs.unnamed(); }

    boolean badMatch() { return badMatch; }

    boolean listsNothing() { return listed.isEmpty(); }

    boolean allListsNothing() { return all && listsNothing(); }

    boolean hitsType(@Nullable String type) { return type != null && types.matches(type); }

    void read(Identifier key, JsonObject json) {
        for (JsonElement element : array(json, NAMES)) {
            String name = element.getAsString();
            if (name.endsWith("*")) { prefixes.add(name.substring(0, name.length() - 1)); }
            else { named.add(name); }
        }
        for (JsonElement element : array(json, NAMESPACES)) { spaces.add(element.getAsString() + ":"); }
        for (JsonElement element : array(json, OUTPUTS)) { readOutput(key, element.getAsString()); }
        for (String regex : Json.strings(json, REGEX)) { readPattern(key, regex); }
        for (String type : Json.strings(json, TYPES)) {
            if (type.indexOf('*') >= 0) { types.readOne(key, type); }
            else { readType(key, type); }
        }
        inputs.readNames(Json.strings(json, INPUTS), key);
        groups.addAll(Json.strings(json, GROUPS));
        for (String path : Json.strings(json, PATHS)) {
            if (JsonTree.badPath(path)) { ContentLog.LOGGER.error("The path '{}' in {} has an empty part, skipping it", path, key); }
            else { paths.add(path); }
        }
        for (String member : JUDGED) {
            if (!Json.strings(json, member).isEmpty()) { listed.add(member); }
        }
        String match = Json.getString(json, MATCH, "any");
        all = "all".equals(match);
        badMatch = !all && !"any".equals(match);
        if (badMatch) { ContentLog.LOGGER.error("{} has match '{}', which is not any or all, so it selects nothing", key, match); }
    }

    private void readOutput(Identifier key, String value) {
        if (value.startsWith("#")) {
            Identifier tag = Registered.tagId(value);
            if (tag == null) { ContentLog.LOGGER.error("Tag '{}' in {} is not a valid name, skipping it", value, key); }
            else { outputTags.add(TagKey.create(Registries.ITEM, tag)); }
            return;
        }
        Item item = ContentStacks.find(key, value);
        if (item != null) { outputItems.add(item); }
    }

    private void readType(Identifier key, String value) {
        Identifier id = Identifier.tryParse(value);
        if (id == null || !BuiltInRegistries.RECIPE_TYPE.containsKey(id)) { ContentLog.LOGGER.error("Recipe type '{}' in {} is not a registered recipe type, skipping it", value, key); }
        else { types.addNamed(id.toString()); }
    }

    boolean selects(RecipeSubject subject, @Nullable ItemStack made) { return judge(subject, made) != null; }

    public boolean selects(RecipeHolder<?> holder, Level level) { return selects(RecipeSubject.of(holder.id().identifier(), holder.value()), RecipeLoading.result(holder.value(), SlotDisplayContext.fromLevel(level), level.registryAccess())); }

    boolean selectsResultOf(ItemStack stack) {
        if (badMatch) { return false; }
        if (!all) { return outputHit(stack); }
        return listed.size() == 1 && listed.contains(OUTPUTS) && outputHit(stack);
    }

    @Nullable String judge(RecipeSubject subject, @Nullable ItemStack made) {
        if (badMatch) { return null; }
        Look look = new Look(subject, made);
        if (!all) {
            for (String key : JUDGED) {
                if (look.hits(key)) { return key; }
            }
            return null;
        }
        String first = null;
        for (String key : JUDGED) {
            if (!listed.contains(key)) { continue; }
            if (!look.hits(key)) { return null; }
            if (first == null) { first = key; }
        }
        return first;
    }

    private boolean hitsName(String name) {
        if (named.contains(name)) { return true; }
        for (String prefix : prefixes) {
            if (name.startsWith(prefix)) { return true; }
        }
        return false;
    }

    private boolean hitsSpace(String name) {
        for (String prefix : spaces) {
            if (name.startsWith(prefix)) { return true; }
        }
        return false;
    }

    private boolean hitsPattern(String name) {
        for (Pattern pattern : patterns) {
            if (pattern.matcher(name).find()) { return true; }
        }
        return false;
    }

    private boolean outputHit(ItemStack result) {
        if (result.isEmpty()) { return false; }
        if (outputItems.contains(result.getItem())) { return true; }
        for (TagKey<Item> tag : outputTags) {
            if (result.is(tag)) { return true; }
        }
        return false;
    }

    private boolean outputHit(Identifier id, Map<Identifier, List<Identifier>> tags) {
        if (outputItems.contains(BuiltInRegistries.ITEM.getValue(id))) { return true; }
        for (TagKey<Item> tag : outputTags) {
            if (tags.getOrDefault(tag.location(), List.of()).contains(id)) { return true; }
        }
        return false;
    }

    private boolean outputHit(RecipeSwapJson.Walk walk, Map<Identifier, List<Identifier>> tags) {
        for (Identifier id : walk.outputs()) {
            if (outputHit(id, tags)) { return true; }
        }
        for (TagKey<Item> tag : outputTags) {
            if (walk.outputTags().contains(tag.location())) { return true; }
        }
        return false;
    }

    private boolean inputHit(RecipeSwapJson.Walk walk, Map<Identifier, List<Identifier>> tags) {
        if (inputs.matches(walk.inputs(), tags)) { return true; }
        for (Identifier tag : walk.inputTags()) {
            if (inputs.tags().contains(tag)) { return true; }
        }
        return false;
    }

    private final class Look {
        private final RecipeSubject subject;
        @Nullable private final ItemStack made;
        private final Map<Identifier, List<Identifier>> tags = RecipeSwaps.builtTags();
        @Nullable private RecipeSwapJson.Walk base;
        @Nullable private RecipeSwapJson.Walk extra;
        private boolean loaded;

        Look(RecipeSubject subject, @Nullable ItemStack made) {
            this.subject = subject;
            this.made = made;
        }

        boolean hits(String key) {
            String name = subject.id.toString();
            return switch (key) {
                case TYPES -> hitsType();
                case NAMES -> hitsName(name);
                case NAMESPACES -> hitsSpace(name);
                case REGEX -> hitsPattern(name);
                case OUTPUTS -> hitsOutput();
                case INPUTS -> hitsInput();
                default -> !subject.group.isEmpty() && groups.contains(subject.group);
            };
        }

        private boolean hitsType() {
            if (types.isEmpty()) { return false; }
            String type = subject.type();
            return type != null && types.matches(type);
        }

        private boolean hitsOutput() {
            if (outputItems.isEmpty() && outputTags.isEmpty()) { return false; }
            if (made != null) { return outputHit(made); }
            load();
            if (base == null) { return false; }
            if (outputHit(base, tags) || extra != null && outputHit(extra, tags)) { return true; }
            if (!base.outputsFound() && (extra == null || !extra.outputsFound())) { unreadable(); }
            return false;
        }

        private boolean hitsInput() {
            if (inputs.unnamed()) { return false; }
            load();
            if (base == null) { return false; }
            if (inputHit(base, tags) || extra != null && inputHit(extra, tags)) { return true; }
            if (!base.inputsFound() && (extra == null || !extra.inputsFound())) { unreadable(); }
            return false;
        }

        private void load() {
            if (loaded) { return; }
            loaded = true;
            base = subject.walk(tags);
            JsonObject json = subject.json();
            if (json != null && !paths.isEmpty()) { extra = RecipeSwapJson.pathIds(json, paths, tags); }
        }

        private void unreadable() {
            String type = subject.jsonType();
            if (base != null && base.content() && !type.isEmpty() && RecipeSubject.firstUnreadable(type)) {
                ContentLog.LOGGER.error("Recipe type {} has no item, tag or id a recipe selector can read, so a recipe of it is not selected by inputs or outputs; list paths in the selector to read it", type);
            }
        }
    }

    private void readPattern(Identifier key, String regex) {
        try { patterns.add(Pattern.compile(regex)); }
        catch (PatternSyntaxException ex) {
            invalid++;
            ContentLog.LOGGER.error("The regex '{}' in {} is not valid, skipping it: {}", regex, key, ex.getDescription());
        }
    }

    private static JsonArray array(JsonObject json, String member) { return json.has(member) ? Json.getJsonArray(json, member) : new JsonArray(); }
}
