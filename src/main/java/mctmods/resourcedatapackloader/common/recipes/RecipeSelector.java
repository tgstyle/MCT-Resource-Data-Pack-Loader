package mctmods.resourcedatapackloader.common.recipes;

import mctmods.resourcedatapackloader.common.pack.io.port.cross.CrossJson;
import mctmods.resourcedatapackloader.common.pack.io.port.cross.CrossStacks;
import mctmods.resourcedatapackloader.common.stacks.ContentStacks;
import mctmods.resourcedatapackloader.common.util.ItemSelection;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.concurrent.Registered;
import mctmods.resourcedatapackloader.core.util.json.Json;
import mctmods.resourcedatapackloader.core.util.json.JsonTree;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.serialization.DynamicOps;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;
import javax.annotation.Nullable;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.component.DataComponentPatch;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtUtils;
import net.minecraft.nbt.Tag;
import net.minecraft.nbt.TagParser;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.RecipeType;

public final class RecipeSelector {
    private static final String NAMES = "names";
    private static final String NAMESPACES = "namespaces";
    private static final String OUTPUTS = "outputs";
    private static final String REGEX = "regex";
    private static final String TYPES = "types";
    private static final String INPUTS = "inputs";
    private static final String GROUPS = "groups";
    private static final String PATHS = "paths";
    private static final String MATCH = "match";
    public static final List<String> KEYS = List.of(NAMES, NAMESPACES, REGEX, TYPES, INPUTS, OUTPUTS, GROUPS, PATHS, MATCH);
    public static final String BREWING = "minecraft:brewing";
    public static final String ANVIL = "minecraft:anvil";
    private static final List<String> JUDGED = List.of(NAMES, NAMESPACES, REGEX, TYPES, INPUTS, OUTPUTS, GROUPS);
    private static final List<String> ANY_ORDER = List.of(TYPES, NAMES, NAMESPACES, REGEX, OUTPUTS, GROUPS, INPUTS);
    private static final Set<ResourceLocation> UNREADABLE = ConcurrentHashMap.newKeySet();
    private final Set<String> named = new LinkedHashSet<>();
    private final Set<String> starred = new LinkedHashSet<>();
    private final Set<String> spaces = new LinkedHashSet<>();
    private final Set<String> groups = new LinkedHashSet<>();
    private final List<String> listed = new ArrayList<>();
    private final List<String> paths = new ArrayList<>();
    private final Set<ResourceLocation> outputIds = new LinkedHashSet<>();
    private final RecipeTypeFilter typeFilter = new RecipeTypeFilter();
    @Nullable private Set<ResourceLocation> inputIds;
    private boolean all;
    private boolean badMatch;
    private final Set<TagKey<Item>> outputTags = new LinkedHashSet<>();
    private final List<Pattern> patterns = new ArrayList<>();
    private final List<String> inputNames = new ArrayList<>();
    private final ItemSelection inputs = new ItemSelection("Recipe selector input", "matches");
    private int invalid;
    @Nullable private CompoundTag outputNbt;
    @Nullable private RecipeGrid grid;

    int invalid() { return invalid; }

    static boolean lacksRecipes(String kind, ResourceLocation key, JsonObject json) {
        if (json.has("recipes") && json.get("recipes").isJsonObject()) { return false; }
        ContentLog.LOGGER.error("{} file {} needs a recipes object saying which recipes it covers, ignoring it", kind, key);
        return true;
    }

    @Nullable public static RecipeSelector scopeOf(String kind, ResourceLocation key, JsonObject json) {
        RecipeSelector scope = new RecipeSelector();
        scope.read(key, json);
        if (!scope.selectsNothing()) { return scope; }
        ContentLog.LOGGER.error("{} file {} selects no recipes, ignoring it", kind, key);
        return null;
    }

    void read(ResourceLocation key, JsonObject json) {
        for (JsonElement element : array(json, NAMES)) {
            String name = element.getAsString();
            if (name.endsWith("*")) { starred.add(name.substring(0, name.length() - 1)); }
            else { named.add(name); }
        }
        for (JsonElement element : array(json, NAMESPACES)) { spaces.add(element.getAsString() + ":"); }
        for (JsonElement element : array(json, OUTPUTS)) { readOutput(key, element.getAsString()); }
        for (String regex : Json.strings(json, REGEX)) { readPattern(key, regex); }
        readTypes(key, json);
        List<String> wanted = Json.strings(json, INPUTS);
        inputNames.addAll(wanted);
        inputs.readNames(wanted, key);
        inputs.unknown();
        groups.addAll(Json.strings(json, GROUPS));
        for (String judgedKey : JUDGED) {
            if (!Json.strings(json, judgedKey).isEmpty()) { listed.add(judgedKey); }
        }
        readPaths(key, json);
        readMatch(key, json);
        readFilters(key, json);
    }

    private void readFilters(ResourceLocation key, JsonObject json) {
        outputNbt = null;
        grid = null;
        if (json.has("outputNbt")) {
            String written = Json.getString(json, "outputNbt", "");
            try { outputNbt = TagParser.parseTag(written); }
            catch (CommandSyntaxException wrong) {
                ContentLog.LOGGER.error("The outputNbt '{}' in {} is not readable NBT, so it selects nothing: {}", written, key, wrong.getMessage());
                badMatch = true;
            }
        }
        if (json.has("grid")) {
            grid = RecipeGrid.read(key, json.get("grid"));
            if (grid == null) { badMatch = true; }
        }
    }

    private boolean lacksNbt(ItemStack stack) {
        if (outputNbt == null) { return false; }
        if (stack.isEmpty()) { return true; }
        CompoundTag wanted = CrossStacks.up(ContentStacks.id(stack.getItem()), outputNbt.copy()).getCompound(CrossJson.COMPONENTS);
        DynamicOps<Tag> ops = RecipeFacts.tagOps();
        Tag settled = DataComponentPatch.CODEC.parse(ops, wanted).flatMap(patch -> DataComponentPatch.CODEC.encodeStart(ops, patch)).result().orElse(wanted);
        Tag have = DataComponentPatch.CODEC.encodeStart(ops, stack.getComponentsPatch()).result().orElse(null);
        return wanted.isEmpty() || have == null || !NbtUtils.compareNbt(settled, have, true);
    }

    private boolean filtersHit(RecipeSubject subject) {
        Recipe<?> recipe = subject.recipe();
        if (recipe == null || baseEmpty() && recipe.getType() != RecipeType.CRAFTING) { return false; }
        ItemStack made = subject.judged();
        if (outputNbt != null && (made == null || lacksNbt(made))) { return false; }
        return grid == null || grid.matches(recipe);
    }

    private void readTypes(ResourceLocation key, JsonObject json) {
        for (String value : Json.strings(json, TYPES)) {
            if (value.indexOf('*') >= 0) {
                typeFilter.readOne(key, value);
                continue;
            }
            ResourceLocation id = ResourceLocation.tryParse(value);
            if (id == null || !BuiltInRegistries.RECIPE_TYPE.containsKey(id) && !BREWING.equals(id.toString()) && !ANVIL.equals(id.toString())) { ContentLog.LOGGER.error("The recipe type '{}' in {} is not registered, so it matches nothing", value, key); }
            if (id == null) { continue; }
            typeFilter.readOne(key, id.toString());
        }
    }

    private void readPaths(ResourceLocation key, JsonObject json) {
        for (String path : Json.strings(json, PATHS)) {
            if (JsonTree.badPath(path)) { ContentLog.LOGGER.error("The path '{}' in {} has an empty part, skipping it", path, key); }
            else { paths.add(path); }
        }
    }

    private void readMatch(ResourceLocation key, JsonObject json) {
        String value = Json.getString(json, MATCH, "any");
        all = value.equals("all");
        if (all || value.equals("any")) { return; }
        badMatch = true;
        ContentLog.LOGGER.error("{} has match '{}', which is not any or all, so it selects nothing", key, value);
    }

    boolean deferred() { return !outputTags.isEmpty() || !inputNames.isEmpty() || filtering(); }

    boolean selectsNothing() { return baseEmpty() && !filtering(); }

    private boolean baseEmpty() { return named.isEmpty() && starred.isEmpty() && spaces.isEmpty() && outputIds.isEmpty() && outputTags.isEmpty() && patterns.isEmpty() && typeFilter.isEmpty() && inputNames.isEmpty() && groups.isEmpty(); }

    private boolean filtering() { return outputNbt != null || grid != null; }

    boolean namesType(String type) { return !badMatch && typeFilter.names(type); }

    boolean selectsNamedEntry(String type, List<ItemStack> inputStacks, List<ItemStack> outputStacks) {
        if (!namesType(type) || entryFiltered(outputStacks)) { return false; }
        return !all || allEntry(inputStacks, outputStacks);
    }

    public boolean selectsAnyEntry(List<ItemStack> inputStacks, List<ItemStack> outputStacks) {
        boolean byInput = listed.contains(INPUTS);
        boolean byOutput = listed.contains(OUTPUTS);
        if (badMatch || !byInput && !byOutput || entryFiltered(outputStacks)) { return false; }
        if (all) { return allEntry(inputStacks, outputStacks); }
        return byInput && inputStacks.stream().anyMatch(inputs::matches) || byOutput && outputStacks.stream().anyMatch(this::outputHit);
    }

    private boolean allEntry(List<ItemStack> inputStacks, List<ItemStack> outputStacks) {
        if (listed.contains(NAMES) || listed.contains(NAMESPACES) || listed.contains(REGEX) || listed.contains(GROUPS)) { return false; }
        if (listed.contains(INPUTS) && inputStacks.stream().noneMatch(inputs::matches)) { return false; }
        return !listed.contains(OUTPUTS) || outputStacks.stream().anyMatch(this::outputHit);
    }

    private boolean entryFiltered(List<ItemStack> outputStacks) { return grid != null || outputNbt != null && outputStacks.stream().allMatch(this::lacksNbt); }

    boolean selects(RecipeSubject subject) { return hit(subject, true) != null; }

    public boolean selects(RecipeHolder<?> holder, HolderLookup.Provider lookup) { return selects(RecipeSubject.ofRecipe(holder.id(), holder.value(), holder.value().getResultItem(lookup), lookup)); }

    @Nullable String hit(RecipeSubject subject, boolean everyType) { return judge(subject, everyType, true); }

    @Nullable String earlyHit(RecipeSubject subject, boolean everyType) {
        if (all && deferred()) { return null; }
        return judge(subject, everyType, false);
    }

    @Nullable private String judge(RecipeSubject subject, boolean everyType, boolean bound) {
        if (badMatch) { return null; }
        if (filtering()) {
            if (!bound || !filtersHit(subject)) { return null; }
            if (baseEmpty()) { return outputNbt != null ? OUTPUTS : INPUTS; }
        }
        if (!everyType) {
            if (!all) { return hits(TYPES, subject, bound) ? TYPES : null; }
            if (!listed.contains(TYPES)) { return null; }
        }
        if (all) { return !listed.isEmpty() && !selectsNothing() && allHit(subject, bound) ? MATCH : null; }
        for (String each : ANY_ORDER) {
            if (hits(each, subject, bound)) { return each; }
        }
        return null;
    }

    String firstListed() { return listed.isEmpty() ? "" : listed.getFirst(); }

    boolean isAll() { return all; }

    boolean badMatch() { return badMatch; }

    boolean typeListed(@Nullable String typeId) { return !badMatch && typeId != null && typeFilter.matches(typeId); }

    boolean selectsResultOf(ItemStack stack) {
        if (badMatch || selectsNothing() || grid != null || lacksNbt(stack)) { return false; }
        if (all && !(listed.size() == 1 && listed.contains(OUTPUTS))) { return false; }
        return outputHit(stack);
    }

    private boolean outputHit(ItemStack stack) {
        if (stack.isEmpty()) { return false; }
        if (outputIds.contains(BuiltInRegistries.ITEM.getKey(stack.getItem()))) { return true; }
        for (TagKey<Item> tag : outputTags) {
            if (stack.is(tag)) { return true; }
        }
        return false;
    }

    private boolean allHit(RecipeSubject subject, boolean bound) {
        for (String each : listed) {
            if (!hits(each, subject, bound)) { return false; }
        }
        return true;
    }

    private boolean hits(String key, RecipeSubject subject, boolean bound) {
        try {
            return switch (key) {
                case NAMES -> hitsNames(subject.id());
                case NAMESPACES -> startsWith(spaces, subject.id().toString());
                case REGEX -> hitsRegex(subject.id());
                case TYPES -> hitsType(subject);
                case OUTPUTS -> hitsOutput(subject, bound);
                case GROUPS -> hitsGroup(subject);
                case INPUTS -> bound && hitsInput(subject);
                default -> false;
            };
        } catch (RuntimeException ex) {
            ContentLog.LOGGER.errorOnce(UNREADABLE, subject.id(), "Recipe {} cannot be read by a recipe selector, skipping it: {}", subject.id(), ex.toString());
            return false;
        }
    }

    private boolean hitsNames(ResourceLocation id) {
        String name = id.toString();
        return named.contains(name) || startsWith(starred, name);
    }

    private boolean hitsRegex(ResourceLocation id) {
        String name = id.toString();
        for (Pattern pattern : patterns) {
            if (pattern.matcher(name).find()) { return true; }
        }
        return false;
    }

    private boolean hitsType(RecipeSubject subject) {
        if (typeFilter.isEmpty()) { return false; }
        String type = subject.typeId();
        return type != null && typeFilter.matches(type);
    }

    private boolean hitsGroup(RecipeSubject subject) {
        if (groups.isEmpty()) { return false; }
        String group = subject.group();
        return !group.isEmpty() && groups.contains(group);
    }

    private boolean hitsOutput(RecipeSubject subject, boolean bound) {
        if (outputIds.isEmpty() && (!bound || outputTags.isEmpty())) { return false; }
        ItemStack judged = subject.judged();
        Set<ResourceLocation> found;
        if (judged != null) {
            if (judged.isEmpty()) { return false; }
            found = Set.of(BuiltInRegistries.ITEM.getKey(judged.getItem()));
        }
        else {
            RecipeWalk.Read read = subject.read();
            if (!paths.isEmpty()) { read = read.plus(RecipeWalk.readPaths(subject.json(), paths)); }
            if (!read.outputsFound()) {
                if (read.content()) { unreadable(subject); }
                return false;
            }
            found = read.outItems();
        }
        for (ResourceLocation id : found) {
            if (outputIds.contains(id)) { return true; }
        }
        if (!bound) { return false; }
        for (TagKey<Item> tag : outputTags) {
            if (anyIn(subject.members(tag.location()), found)) { return true; }
        }
        return false;
    }

    private boolean hitsInput(RecipeSubject subject) {
        if (inputs.unnamed()) { return false; }
        RecipeWalk.Read read = subject.read();
        if (!paths.isEmpty()) { read = read.plus(RecipeWalk.readPaths(subject.json(), paths)); }
        if (!read.inputsFound()) {
            if (read.content()) { unreadable(subject); }
            return false;
        }
        if (inputIds == null) { inputIds = inputs.items(); }
        Set<ResourceLocation> found = new LinkedHashSet<>(read.inItems());
        for (ResourceLocation tag : read.inTags()) {
            if (inputs.tags().contains(tag)) { return true; }
            found.addAll(subject.members(tag));
        }
        if (anyIn(inputIds, found)) { return true; }
        for (ResourceLocation tag : inputs.tags()) {
            if (anyIn(subject.members(tag), found)) { return true; }
        }
        return false;
    }

    private static void unreadable(RecipeSubject subject) {
        ContentLog.LOGGER.onceWarn("Recipe type {} has no item, tag or id a recipe selector can read, so a recipe of it is not selected by inputs or outputs; list paths in the selector to read it", subject.typeName());
    }

    private static boolean anyIn(Set<ResourceLocation> first, Set<ResourceLocation> second) {
        for (ResourceLocation id : second) {
            if (first.contains(id)) { return true; }
        }
        return false;
    }

    private static boolean startsWith(Set<String> starts, String name) {
        for (String start : starts) {
            if (name.startsWith(start)) { return true; }
        }
        return false;
    }

    private void readOutput(ResourceLocation key, String value) {
        if (value.startsWith("#")) {
            ResourceLocation tag = Registered.tagId(value);
            if (tag == null) { ContentLog.LOGGER.error("Tag '{}' in {} is not a valid name, skipping it", value, key); }
            else { outputTags.add(TagKey.create(Registries.ITEM, tag)); }
            return;
        }
        Item item = ContentStacks.find(key, value);
        if (item == null) { return; }
        outputIds.add(BuiltInRegistries.ITEM.getKey(item));
    }

    private void readPattern(ResourceLocation key, String regex) {
        try { patterns.add(Pattern.compile(regex)); }
        catch (PatternSyntaxException ex) {
            invalid++;
            ContentLog.LOGGER.error("The regex '{}' in {} is not valid, skipping it: {}", regex, key, ex.getDescription());
        }
    }

    private static JsonArray array(JsonObject json, String member) { return json.has(member) ? Json.getJsonArray(json, member) : new JsonArray(); }
}
