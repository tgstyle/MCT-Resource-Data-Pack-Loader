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
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;
import javax.annotation.Nullable;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtUtils;
import net.minecraft.nbt.TagParser;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraftforge.registries.ForgeRegistries;

public final class RecipeSelector {
    private static final String NAMES = "names";
    private static final String NAMESPACES = "namespaces";
    private static final String OUTPUTS = "outputs";
    private static final String INPUTS = "inputs";
    private static final String REGEX = "regex";
    private static final String TYPES = "types";
    private static final String GROUPS = "groups";
    private static final String PATHS = "paths";
    private static final String MATCH = "match";
    public static final List<String> KEYS = List.of(NAMES, NAMESPACES, REGEX, TYPES, INPUTS, OUTPUTS, GROUPS, PATHS, MATCH);
    public static final String BREWING = "minecraft:brewing";
    public static final String ANVIL = "minecraft:anvil";
    private static final List<String> JUDGED = List.of(NAMES, NAMESPACES, REGEX, TYPES, INPUTS, OUTPUTS, GROUPS);
    private static final Set<ResourceLocation> UNREADABLE = new LinkedHashSet<>();

    enum Hit { NONE, TYPE, NAME, OUTPUT, GROUP, INPUT }

    enum Phase { EARLY, LATE, FULL }

    private final Set<String> names = new LinkedHashSet<>();
    private final Set<String> namePrefixes = new LinkedHashSet<>();
    private final Set<String> spacePrefixes = new LinkedHashSet<>();
    private final Set<Pattern> patterns = new LinkedHashSet<>();
    private final RecipeTypeFilter types = new RecipeTypeFilter();
    private final ItemSelection inputs = new ItemSelection("Recipe selector input", "matches");
    @Nullable private Set<ResourceLocation> inputIds;
    private final Set<ResourceLocation> outItems = new LinkedHashSet<>();
    private final Set<ResourceLocation> outTags = new LinkedHashSet<>();
    private final Set<String> groups = new LinkedHashSet<>();
    private final List<String> paths = new ArrayList<>();
    private final Set<String> listed = new LinkedHashSet<>();
    private boolean all;
    private boolean badMatch;
    private int invalid;
    @Nullable private CompoundTag outputNbt;
    @Nullable private RecipeGrid grid;

    int invalid() { return invalid; }

    boolean isAll() { return all; }

    boolean badMatch() { return badMatch; }

    boolean listsTypes() { return listed.contains(TYPES); }

    boolean hitsType(RecipeType<?> type) { return !types.isEmpty() && types.matches(ForgeRegistries.RECIPE_TYPES.getKey(type)); }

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

    boolean selectsNothing() { return baseEmpty() && !filtering(); }

    private boolean baseEmpty() { return names.isEmpty() && namePrefixes.isEmpty() && spacePrefixes.isEmpty() && patterns.isEmpty() && types.isEmpty() && inputs.unnamed() && outItems.isEmpty() && outTags.isEmpty() && groups.isEmpty(); }

    private boolean filtering() { return outputNbt != null || grid != null; }

    boolean deferred() { return !outTags.isEmpty() || !inputs.unnamed() || filtering(); }

    void read(ResourceLocation key, JsonObject json) {
        for (JsonElement element : array(json, NAMES)) {
            String name = element.getAsString();
            if (name.endsWith("*")) { namePrefixes.add(name.substring(0, name.length() - 1)); }
            else { names.add(name); }
        }
        for (JsonElement element : array(json, NAMESPACES)) { spacePrefixes.add(element.getAsString() + ":"); }
        for (String regex : Json.strings(json, REGEX)) { readPattern(key, regex); }
        types.read(key, json);
        readItems(key, Json.strings(json, OUTPUTS), outItems, outTags);
        inputs.readNames(Json.strings(json, INPUTS), key);
        inputs.unknown();
        groups.addAll(Json.strings(json, GROUPS));
        for (String judged : JUDGED) {
            if (!Json.strings(json, judged).isEmpty()) { listed.add(judged); }
        }
        String match = Json.getString(json, MATCH, "any");
        all = "all".equals(match);
        badMatch = !all && !"any".equals(match);
        if (badMatch) { ContentLog.LOGGER.error("{} has match '{}', which is not any or all, so it selects nothing", key, match); }
        for (String path : Json.strings(json, PATHS)) {
            if (JsonTree.badPath(path)) { ContentLog.LOGGER.error("The path '{}' in {} has an empty part, skipping it", path, key); }
            else { paths.add(path); }
        }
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

    private boolean lacksNbt(ItemStack stack) { return outputNbt != null && (stack.isEmpty() || stack.getTag() == null || !NbtUtils.compareNbt(outputNbt, stack.getTag(), true)); }

    private boolean filtersHit(ResourceLocation id, RecipeFacts facts) {
        Recipe<?> recipe = facts.recipe();
        if (recipe == null || baseEmpty() && recipe.getType() != RecipeType.CRAFTING) { return false; }
        try {
            ItemStack made = facts.judged();
            if (outputNbt != null && (made == null || lacksNbt(made))) { return false; }
            return grid == null || grid.matches(recipe);
        } catch (RuntimeException ex) {
            unreadable(id, ex);
            return false;
        }
    }

    private static void unreadable(ResourceLocation id, RuntimeException ex) { ContentLog.LOGGER.errorOnce(UNREADABLE, id, "Recipe {} cannot be read by a recipe selector, skipping it: {}", id, ex.toString()); }

    boolean matchesName(ResourceLocation id) { return nameHit(id) || spaceHit(id) || regexHit(id); }

    boolean namesType(String type) { return !badMatch && types.names(type); }

    boolean selectsNamedEntry(String type, List<ItemStack> inputStacks, List<ItemStack> outputStacks) {
        if (!namesType(type) || entryFiltered(outputStacks)) { return false; }
        return !all || allEntry(inputStacks, outputStacks);
    }

    public boolean selectsAnyEntry(List<ItemStack> inputStacks, List<ItemStack> outputStacks) {
        boolean byInput = listed.contains(INPUTS);
        boolean byOutput = listed.contains(OUTPUTS);
        if (badMatch || !byInput && !byOutput || entryFiltered(outputStacks)) { return false; }
        if (all) { return allEntry(inputStacks, outputStacks); }
        return byInput && inputStacks.stream().anyMatch(inputs::matches) || byOutput && outputStacks.stream().anyMatch(this::makes);
    }

    private boolean allEntry(List<ItemStack> inputStacks, List<ItemStack> outputStacks) {
        if (listed.contains(NAMES) || listed.contains(NAMESPACES) || listed.contains(REGEX) || listed.contains(GROUPS)) { return false; }
        if (listed.contains(INPUTS) && inputStacks.stream().noneMatch(inputs::matches)) { return false; }
        return !listed.contains(OUTPUTS) || outputStacks.stream().anyMatch(this::makes);
    }

    private boolean entryFiltered(List<ItemStack> outputStacks) { return grid != null || outputNbt != null && outputStacks.stream().allMatch(this::lacksNbt); }

    private boolean nameHit(ResourceLocation id) {
        String name = id.toString();
        if (names.contains(name)) { return true; }
        for (String prefix : namePrefixes) {
            if (name.startsWith(prefix)) { return true; }
        }
        return false;
    }

    private boolean spaceHit(ResourceLocation id) {
        String name = id.toString();
        for (String prefix : spacePrefixes) {
            if (name.startsWith(prefix)) { return true; }
        }
        return false;
    }

    private boolean regexHit(ResourceLocation id) {
        String name = id.toString();
        for (Pattern pattern : patterns) {
            if (pattern.matcher(name).find()) { return true; }
        }
        return false;
    }

    boolean selects(ResourceLocation id, RecipeFacts facts) { return judge(id, facts, Phase.FULL) != Hit.NONE; }

    public boolean selects(Recipe<?> recipe, ItemStack result) { return selects(recipe.getId(), RecipeFacts.of(recipe.getId(), recipe, result)); }

    boolean selectsResultOf(ItemStack stack) {
        if (badMatch || grid != null || lacksNbt(stack)) { return false; }
        if (!all) { return makes(stack); }
        return !selectsNothing() && listed.size() == 1 && listed.contains(OUTPUTS) && makes(stack);
    }

    private boolean makes(ItemStack stack) {
        if (stack.isEmpty()) { return false; }
        if (outItems.contains(ForgeRegistries.ITEMS.getKey(stack.getItem()))) { return true; }
        for (ResourceLocation tag : outTags) {
            if (stack.is(TagKey.create(Registries.ITEM, tag))) { return true; }
        }
        return false;
    }

    Hit judge(ResourceLocation id, RecipeFacts facts, Phase phase) {
        if (badMatch) { return Hit.NONE; }
        if (filtering()) {
            if (phase == Phase.EARLY || RecipeFacts.unbound() || !filtersHit(id, facts)) { return Hit.NONE; }
            if (baseEmpty()) { return outputNbt != null ? Hit.OUTPUT : Hit.INPUT; }
            phase = Phase.FULL;
        }
        return all ? judgeAll(id, facts, phase) : judgeAny(id, facts, phase);
    }

    private Hit judgeAny(ResourceLocation id, RecipeFacts facts, Phase phase) {
        if (phase != Phase.LATE && test(TYPES, id, facts)) { return Hit.TYPE; }
        if (phase != Phase.LATE && matchesName(id)) { return Hit.NAME; }
        if (test(OUTPUTS, id, facts)) { return Hit.OUTPUT; }
        if (phase != Phase.LATE && test(GROUPS, id, facts)) { return Hit.GROUP; }
        if (phase != Phase.EARLY && test(INPUTS, id, facts)) { return Hit.INPUT; }
        return Hit.NONE;
    }

    private Hit judgeAll(ResourceLocation id, RecipeFacts facts, Phase phase) {
        if (selectsNothing() || listed.isEmpty()) { return Hit.NONE; }
        boolean deferred = deferred();
        if (phase == Phase.EARLY && deferred || phase == Phase.LATE && !deferred) { return Hit.NONE; }
        Hit first = Hit.NONE;
        for (String key : JUDGED) {
            if (!listed.contains(key)) { continue; }
            if (!test(key, id, facts)) { return Hit.NONE; }
            if (first == Hit.NONE) { first = hitOf(key); }
        }
        return first;
    }

    private static Hit hitOf(String key) {
        return switch (key) {
            case TYPES -> Hit.TYPE;
            case OUTPUTS -> Hit.OUTPUT;
            case GROUPS -> Hit.GROUP;
            case INPUTS -> Hit.INPUT;
            default -> Hit.NAME;
        };
    }

    private boolean test(String key, ResourceLocation id, RecipeFacts facts) {
        try {
            return switch (key) {
                case NAMES -> nameHit(id);
                case NAMESPACES -> spaceHit(id);
                case REGEX -> regexHit(id);
                case TYPES -> facts.typeHits(types);
                case INPUTS -> inputHits(facts);
                case OUTPUTS -> outputHits(facts);
                default -> grouped(facts);
            };
        } catch (RuntimeException ex) {
            unreadable(id, ex);
            return false;
        }
    }

    private boolean grouped(RecipeFacts facts) {
        String group = facts.group();
        return group != null && !group.isEmpty() && groups.contains(group);
    }

    private boolean inputHits(RecipeFacts facts) {
        if (inputs.unnamed()) { return false; }
        if (inputIds == null) { inputIds = inputs.items(); }
        return sideHits(true, facts, inputIds, inputs.tags());
    }

    private boolean outputHits(RecipeFacts facts) { return sideHits(false, facts, outItems, outTags); }

    private boolean sideHits(boolean input, RecipeFacts facts, Set<ResourceLocation> wantItems, Set<ResourceLocation> wantTags) {
        if (wantItems.isEmpty() && wantTags.isEmpty()) { return false; }
        RecipeFacts read = facts;
        if (unreadable(input, read)) {
            if (!paths.isEmpty()) { read = facts.withPaths(paths); }
            if (unreadable(input, read)) {
                if (read.hasContent()) { ContentLog.LOGGER.onceWarn("Recipe type {} has no item, tag or id a recipe selector can read, so a recipe of it is not selected by inputs or outputs; list paths in the selector to read it", read.typeLabel()); }
                return false;
            }
        }
        return overlaps(read, input ? read.inItems() : read.outItems(), input ? read.inTags() : read.outTags(), wantItems, wantTags);
    }

    private static boolean unreadable(boolean input, RecipeFacts facts) { return input ? facts.inUnreadable() : facts.outUnreadable(); }

    private static boolean overlaps(RecipeFacts facts, Set<ResourceLocation> items, Set<ResourceLocation> tags, Set<ResourceLocation> wantItems, Set<ResourceLocation> wantTags) {
        for (ResourceLocation item : items) {
            if (wantItems.contains(item)) { return true; }
            for (ResourceLocation tag : wantTags) {
                if (facts.inTag(tag, item)) { return true; }
            }
        }
        for (ResourceLocation tag : tags) {
            if (wantTags.contains(tag)) { return true; }
            for (ResourceLocation item : wantItems) {
                if (facts.inTag(tag, item)) { return true; }
            }
            for (ResourceLocation wanted : wantTags) {
                if (facts.tagsOverlap(tag, wanted)) { return true; }
            }
        }
        return false;
    }

    private static void readItems(ResourceLocation key, Iterable<String> values, Set<ResourceLocation> items, Set<ResourceLocation> tags) {
        for (String value : values) {
            if (!value.startsWith("#")) {
                Item item = ContentStacks.find(key, value);
                ResourceLocation name = item == null ? null : ForgeRegistries.ITEMS.getKey(item);
                if (name != null) { items.add(name); }
                continue;
            }
            ResourceLocation tag = Registered.tagId(value);
            if (tag == null) { ContentLog.LOGGER.error("Tag '{}' in {} is not a valid name, skipping it", value, key); }
            else { tags.add(tag); }
        }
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
