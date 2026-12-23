package mctmods.resourcedatapackloader.common.potions;

import mctmods.resourcedatapackloader.common.pack.definitions.effects.BrewingDef;
import mctmods.resourcedatapackloader.common.pack.loading.ContentOwners;
import mctmods.resourcedatapackloader.common.pack.loading.ContentRegistry;
import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.recipes.RecipeRemovals;
import mctmods.resourcedatapackloader.common.recipes.RecipeSelector;
import mctmods.resourcedatapackloader.common.stacks.ContentStacks;
import mctmods.resourcedatapackloader.common.util.ContentDisabled;
import mctmods.resourcedatapackloader.core.config.Config;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.IdNames;
import mctmods.resourcedatapackloader.core.util.MemberNames;
import mctmods.resourcedatapackloader.core.util.ReflectionUtil;
import mctmods.resourcedatapackloader.core.util.Summary;
import mctmods.resourcedatapackloader.core.util.json.Json;
import static mctmods.resourcedatapackloader.core.util.json.Json.strings;

import com.google.gson.JsonObject;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.Ingredient;
import net.minecraft.potion.PotionHelper;
import net.minecraft.potion.PotionType;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.common.brewing.BrewingOreRecipe;
import net.minecraftforge.common.brewing.BrewingRecipe;
import net.minecraftforge.common.brewing.BrewingRecipeRegistry;
import net.minecraftforge.common.brewing.IBrewingRecipe;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraftforge.oredict.OreDictionary;
import net.minecraftforge.oredict.OreIngredient;
import net.minecraftforge.registries.IRegistryDelegate;

public final class BrewingRecipes {
    private static final List<String> FILE_KEYS = Collections.singletonList("brewing");
    private static final List<String> KEYS = Collections.unmodifiableList(Arrays.asList("from", "to", "ingredient", "input", "output", "requires", "remove"));
    private static final List<BrewingDef> DEFS = new ArrayList<>();
    private static final List<Change> CHANGES = new ArrayList<>();
    private static boolean read;

    private BrewingRecipes() {}

    private static final class Change {
        final List<ItemStack> stacks;
        final Runnable undo;

        Change(List<ItemStack> stacks, Runnable undo) {
            this.stacks = stacks;
            this.undo = undo;
        }
    }

    private static final class Reagent {
        @Nullable final String ore;
        final ItemStack stack;

        Reagent(@Nullable String ore, ItemStack stack) {
            this.ore = ore;
            this.stack = stack;
        }

        Ingredient ingredient() { return ore != null ? new OreIngredient(ore) : Ingredient.fromStacks(stack); }

        boolean accepted(Ingredient ingredient) {
            if (ore == null) { return ingredient.apply(stack); }
            for (ItemStack member : OreDictionary.getOres(ore, false)) {
                if (ingredient.apply(member)) { return true; }
            }
            return false;
        }

        boolean same(ItemStack other) {
            if (ore == null) { return OreDictionary.itemMatches(stack, other, false); }
            return ContentStacks.inOres(OreDictionary.getOres(ore, false), other);
        }
    }

    public static void apply() {
        if (!Config.content.load || !Config.content.brewing) { return; }
        load();
        int added = 0;
        int removed = 0;
        for (BrewingDef def : DEFS) {
            if (!ContentRegistry.available(def.requires, def.key)) { continue; }
            if (def.remove) { removed += remove(def); }
            else if (add(def)) { added++; }
        }
        if (added > 0) { Summary.info("content_brewing", "Added " + added + " brewing recipe(s) from packs"); }
        if (removed > 0) { Summary.info("content_brewing_removed", "Removed " + removed + " brewing recipe(s) for packs"); }
    }

    public static void reload() {
        for (int i = CHANGES.size() - 1; i >= 0; i--) { CHANGES.get(i).undo.run(); }
        CHANGES.clear();
        DEFS.clear();
        read = false;
        apply();
        removeSelected(RecipeRemovals.selectors());
        swapSelected();
    }

    public static void dropDisabled() {
        int dropped = 0;
        for (int i = CHANGES.size() - 1; i >= 0; i--) {
            Change change = CHANGES.get(i);
            if (!anyDisabled(change.stacks)) { continue; }
            change.undo.run();
            CHANGES.remove(i);
            dropped++;
        }
        if (dropped > 0) { Summary.info("disabled.brewing", "Removed " + dropped + " brewing recipe(s) that use disabled items"); }
    }

    private static boolean anyDisabled(List<ItemStack> stacks) {
        for (ItemStack stack : stacks) {
            if (!stack.isEmpty() && ContentDisabled.disabled(stack)) { return true; }
        }
        return false;
    }

    private static void load() {
        if (read) { return; }
        read = true;
        Json.eachObject(PackManager.BREWING, "brewing file", (key, json) -> {
            if (!ContentOwners.reserved(key)) { readFile(key, json); }
        });
        Summary.loaded("brewing", DEFS.size(), "brewing recipe(s) from packs");
    }

    private static void readFile(ResourceLocation key, JsonObject json) {
        Json.unknownKeys(json, "the top level", FILE_KEYS);
        for (JsonObject entry : Json.objectsOrSkip(Json.getJsonArray(json, "brewing"), "A brewing recipe in {} is not an object, skipping it", key)) {
            Json.unknownKeys(entry, "brewing", KEYS);
            BrewingDef def = new BrewingDef(key,
                    Json.getString(entry, "from", ""),
                    Json.getString(entry, "to", ""),
                    Json.getString(entry, "ingredient", ""),
                    Json.getString(entry, "input", ""),
                    Json.getString(entry, "output", ""),
                    strings(entry, "requires"),
                    Json.getBoolean(entry, "remove", false));
            if (def.ingredient.isEmpty()) {
                ContentLog.LOGGER.error("A brewing recipe in {} has no ingredient, skipping it", key);
                continue;
            }
            if (!def.isMix() && (def.input.isEmpty() || def.output.isEmpty())) {
                ContentLog.LOGGER.error("A brewing recipe in {} needs either from and to, or input and output, skipping it", key);
                continue;
            }
            DEFS.add(def);
        }
    }

    @Nullable private static Reagent reagent(BrewingDef def) {
        String ore = IdNames.tag(def.ingredient);
        if (ore != null) {
            if (!ore.isEmpty()) { return new Reagent(ore, ItemStack.EMPTY); }
            ContentLog.LOGGER.error("A brewing recipe in {} names an empty ore name, skipping it", def.key);
            return null;
        }
        ItemStack stack = ContentStacks.parse(def.key, def.ingredient, 1);
        return stack.isEmpty() ? null : new Reagent(null, stack);
    }

    private static boolean add(BrewingDef def) {
        Reagent reagent = reagent(def);
        if (reagent == null) { return false; }
        if (def.isMix()) { return addMix(def, reagent); }
        ItemStack input = ContentStacks.parse(def.key, def.input, 1);
        ItemStack output = ContentStacks.parse(def.key, def.output, 1);
        if (input.isEmpty() || output.isEmpty()) { return false; }
        List<ItemStack> stacks = Arrays.asList(input, reagent.stack, output);
        if (anyDisabled(stacks)) { return false; }
        IBrewingRecipe recipe = reagent.ore != null ? new BrewingOreRecipe(input, reagent.ore, output) : new BrewingRecipe(input, reagent.stack, output);
        BrewingRecipeRegistry.addRecipe(recipe);
        CHANGES.add(new Change(stacks, () -> recipes().remove(recipe)));
        return true;
    }

    private static boolean addMix(BrewingDef def, Reagent reagent) {
        PotionType from = type(def.key, def.from);
        PotionType to = type(def.key, def.to);
        if (from == null || to == null || anyDisabled(Collections.singletonList(reagent.stack))) { return false; }
        List<Object> mixes = mixes();
        PotionHelper.addMix(from, reagent.ingredient(), to);
        if (mixes == null) {
            ContentLog.LOGGER.warn("The vanilla brewing mix list was not found, so the mix in {} cannot be undone on reload", def.key);
            return true;
        }
        Object mix = mixes.get(mixes.size() - 1);
        CHANGES.add(new Change(Collections.singletonList(reagent.stack), () -> mixes.remove(mix)));
        return true;
    }

    private static int remove(BrewingDef def) {
        Reagent reagent = reagent(def);
        if (reagent == null) { return 0; }
        int removed = def.isMix() ? removeMix(def, reagent) : removeRecipe(def, reagent);
        if (removed == 0) { ContentLog.LOGGER.warn("The brewing recipe to remove in {} matches nothing, ignoring it", def.key); }
        return removed;
    }

    private static int removeMix(BrewingDef def, Reagent reagent) {
        PotionType from = type(def.key, def.from);
        PotionType to = type(def.key, def.to);
        List<Object> mixes = mixes();
        if (from == null || to == null || mixes == null) { return 0; }
        int removed = 0;
        for (int i = mixes.size() - 1; i >= 0; i--) {
            Object mix = mixes.get(i);
            if (!sameMix(mix, from, to, reagent)) { continue; }
            mixes.remove(i);
            int at = i;
            CHANGES.add(new Change(Collections.emptyList(), () -> mixes.add(Math.min(at, mixes.size()), mix)));
            removed++;
        }
        return removed;
    }

    private static int removeRecipe(BrewingDef def, Reagent reagent) {
        ItemStack input = ContentStacks.parse(def.key, def.input, 1);
        ItemStack output = ContentStacks.parse(def.key, def.output, 1);
        List<IBrewingRecipe> recipes = recipes();
        if (input.isEmpty() || output.isEmpty()) { return 0; }
        int removed = 0;
        for (int i = recipes.size() - 1; i >= 0; i--) {
            IBrewingRecipe recipe = recipes.get(i);
            if (!(recipe instanceof BrewingRecipe)) { continue; }
            BrewingRecipe each = (BrewingRecipe) recipe;
            if (!OreDictionary.itemMatches(each.getInput(), input, true) || !OreDictionary.itemMatches(each.getOutput(), output, true) || !reagent.same(each.getIngredient())) { continue; }
            recipes.remove(i);
            int at = i;
            CHANGES.add(new Change(Collections.emptyList(), () -> recipes.add(Math.min(at, recipes.size()), recipe)));
            removed++;
        }
        return removed;
    }

    static final class Mix {
        final IRegistryDelegate<?> input;
        final IRegistryDelegate<?> output;
        final Ingredient reagent;

        private Mix(IRegistryDelegate<?> input, IRegistryDelegate<?> output, Ingredient reagent) {
            this.input = input;
            this.output = output;
            this.reagent = reagent;
        }
    }

    @Nullable static Mix mixOf(Object mix) {
        IRegistryDelegate<?> input = null;
        IRegistryDelegate<?> output = null;
        Ingredient held = null;
        try {
            for (Field field : mix.getClass().getDeclaredFields()) {
                field.setAccessible(true);
                Object value = field.get(mix);
                if (value instanceof Ingredient) { held = (Ingredient) value; }
                else if (value instanceof IRegistryDelegate) {
                    if (input == null) { input = (IRegistryDelegate<?>) value; }
                    else { output = (IRegistryDelegate<?>) value; }
                }
            }
        }
        catch (IllegalAccessException e) { return null; }
        return input == null || output == null || held == null ? null : new Mix(input, output, held);
    }

    static void changed(Runnable undo) { CHANGES.add(new Change(Collections.emptyList(), undo)); }

    public static int removeSelected(List<RecipeSelector> selectors) { return BrewingSelected.remove(selectors); }

    public static void swapSelected() { BrewingSwaps.apply(); }

    private static boolean sameMix(Object mix, PotionType from, PotionType to, Reagent reagent) {
        Mix parts = mixOf(mix);
        return parts != null && parts.input.get() == from && parts.output.get() == to && reagent.accepted(parts.reagent);
    }

    @SuppressWarnings("unchecked") @Nullable static List<Object> mixes() {
        Field field = MemberNames.field(PotionHelper.class, "POTION_TYPE_CONVERSIONS");
        if (field == null) { return null; }
        try {
            field.setAccessible(true);
            return (List<Object>) field.get(null);
        }
        catch (IllegalAccessException e) { return null; }
    }

    @SuppressWarnings("unchecked") static List<IBrewingRecipe> recipes() {
        Field field = ReflectionUtil.fieldOrNull(BrewingRecipeRegistry.class, "recipes");
        if (field == null) { return new ArrayList<>(); }
        try { return (List<IBrewingRecipe>) field.get(null); }
        catch (IllegalAccessException e) { return new ArrayList<>(); }
    }

    @Nullable private static PotionType type(ResourceLocation key, String name) {
        ResourceLocation location = new ResourceLocation(name);
        if (!ForgeRegistries.POTION_TYPES.containsKey(location)) {
            ContentLog.LOGGER.error("Brewing recipe in {} names potion type '{}', which is not registered, skipping it", key, name);
            return null;
        }
        return ForgeRegistries.POTION_TYPES.getValue(location);
    }
}
