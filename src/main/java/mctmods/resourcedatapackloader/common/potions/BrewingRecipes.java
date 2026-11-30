package mctmods.resourcedatapackloader.common.potions;

import mctmods.resourcedatapackloader.common.pack.definitions.effects.BrewingDef;
import mctmods.resourcedatapackloader.common.pack.loading.ContentRegistry;
import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.pack.loading.parsers.ContentParser;
import mctmods.resourcedatapackloader.common.stacks.ContentStacks;
import mctmods.resourcedatapackloader.common.util.ContentDisabled;
import mctmods.resourcedatapackloader.core.config.Config;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.MemberNames;
import mctmods.resourcedatapackloader.core.util.Summary;
import mctmods.resourcedatapackloader.core.util.concurrent.Registered;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.alchemy.Potion;
import net.minecraft.world.item.alchemy.PotionBrewing;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraftforge.common.brewing.BrewingRecipe;
import net.minecraftforge.common.brewing.BrewingRecipeRegistry;
import net.minecraftforge.common.brewing.IBrewingRecipe;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.tags.ITagManager;

public final class BrewingRecipes {
    private static final List<String> FILE_KEYS = List.of("brewing");
    private static final List<String> KEYS = List.of("from", "to", "ingredient", "input", "output", "requires", "remove");
    private static final List<BrewingDef> DEFS = new ArrayList<>();
    private static final List<Change> CHANGES = new ArrayList<>();
    private static boolean read;

    private BrewingRecipes() {}

    private record Change(List<ItemStack> stacks, Runnable undo) {}

    private record Reagent(@Nullable TagKey<Item> tag, ItemStack stack) {
        Ingredient ingredient() { return tag != null ? Ingredient.of(tag) : Ingredient.of(stack); }

        boolean rejects(Ingredient ingredient) {
            if (tag == null) { return !ingredient.test(stack); }
            ITagManager<Item> tags = ForgeRegistries.ITEMS.tags();
            if (tags == null) { return true; }
            for (Item member : tags.getTag(tag)) {
                if (ingredient.test(new ItemStack(member))) { return false; }
            }
            return true;
        }
    }

    public static void apply() { run(false); }

    private static void run(boolean tagsBound) {
        if (Config.contentOff() || !Config.content.brewing()) { return; }
        load();
        int added = 0;
        int removed = 0;
        for (BrewingDef def : DEFS) {
            if (!ContentRegistry.available(def.requires(), def.key())) { continue; }
            if (def.remove()) { removed += tagsBound ? remove(def) : 0; }
            else if (add(def)) { added++; }
        }
        if (added > 0) { Summary.info("content_brewing", "Added " + added + " brewing recipe(s) from packs"); }
        if (removed > 0) { Summary.info("content_brewing_removed", "Removed " + removed + " brewing recipe(s) for packs"); }
    }

    public static void reload() {
        for (int i = CHANGES.size() - 1; i >= 0; i--) { CHANGES.get(i).undo().run(); }
        CHANGES.clear();
        DEFS.clear();
        read = false;
        run(true);
    }

    public static void dropDisabled() {
        int dropped = 0;
        for (int i = CHANGES.size() - 1; i >= 0; i--) {
            Change change = CHANGES.get(i);
            if (!anyDisabled(change.stacks())) { continue; }
            change.undo().run();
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
        Json.eachFile(PackManager.BREWING, "brewing file", (key, contents) -> {
            if (!ContentRegistry.reserved(key)) { readFile(key, contents); }
        });
        if (!DEFS.isEmpty()) { Summary.info("brewing", "Loaded " + DEFS.size() + " brewing recipe(s) from packs"); }
    }

    private static void readFile(ResourceLocation key, String contents) {
        JsonObject json = Json.object(key, contents, "brewing file");
        if (json == null) { return; }
        Json.unknownKeys(json, "the top level", FILE_KEYS);
        for (JsonObject entry : Json.objectsOrSkip(Json.getJsonArray(json, "brewing"), "A brewing recipe in {} is not an object, skipping it", key)) {
            Json.unknownKeys(entry, "brewing", KEYS);
            BrewingDef def = new BrewingDef(key,
                    Json.getString(entry, "from", ""),
                    Json.getString(entry, "to", ""),
                    Json.getString(entry, "ingredient", ""),
                    Json.getString(entry, "input", ""),
                    Json.getString(entry, "output", ""),
                    Json.strings(entry, "requires"),
                    Json.getBoolean(entry, "remove", false));
            if (def.ingredient().isEmpty()) {
                ContentLog.LOGGER.error("A brewing recipe in {} has no ingredient, skipping it", key);
                continue;
            }
            if (!def.isMix() && (def.input().isEmpty() || def.output().isEmpty())) {
                ContentLog.LOGGER.error("A brewing recipe in {} needs either from and to, or input and output, skipping it", key);
                continue;
            }
            DEFS.add(def);
        }
    }

    @Nullable private static Reagent reagent(BrewingDef def) {
        String held = def.ingredient().trim();
        if (held.startsWith("#")) {
            ResourceLocation tag = ContentParser.location(held.substring(1).trim());
            if (tag != null) { return new Reagent(TagKey.create(Registries.ITEM, tag), ItemStack.EMPTY); }
            ContentLog.LOGGER.error("A brewing recipe in {} names an unusable item tag '{}', skipping it", def.key(), held);
            return null;
        }
        ItemStack stack = ContentStacks.parse(def.key(), held, 1);
        return stack.isEmpty() ? null : new Reagent(null, stack);
    }

    private static boolean add(BrewingDef def) {
        Reagent reagent = reagent(def);
        if (reagent == null) { return false; }
        if (def.isMix()) { return addMix(def, reagent); }
        ItemStack input = ContentStacks.parse(def.key(), def.input(), 1);
        ItemStack output = ContentStacks.parse(def.key(), def.output(), 1);
        if (input.isEmpty() || output.isEmpty()) { return false; }
        List<ItemStack> stacks = List.of(input, reagent.stack(), output);
        if (anyDisabled(stacks)) { return false; }
        IBrewingRecipe recipe = new BrewingRecipe(Ingredient.of(input), reagent.ingredient(), output);
        BrewingRecipeRegistry.addRecipe(recipe);
        CHANGES.add(new Change(stacks, () -> recipes().remove(recipe)));
        return true;
    }

    private static boolean addMix(BrewingDef def, Reagent reagent) {
        Potion from = type(def.key(), def.from());
        Potion to = type(def.key(), def.to());
        if (from == null || to == null || anyDisabled(List.of(reagent.stack()))) { return false; }
        List<PotionBrewing.Mix<Potion>> mixes = mixes();
        if (mixes == null) {
            ContentLog.LOGGER.error("The vanilla brewing mix list was not found, so the mix in {} cannot be added", def.key());
            return false;
        }
        PotionBrewing.Mix<Potion> mix = new PotionBrewing.Mix<>(ForgeRegistries.POTIONS, from, reagent.ingredient(), to);
        mixes.add(mix);
        CHANGES.add(new Change(List.of(reagent.stack()), () -> mixes.remove(mix)));
        return true;
    }

    private static int remove(BrewingDef def) {
        Reagent reagent = reagent(def);
        if (reagent == null) { return 0; }
        int removed = def.isMix() ? removeMix(def, reagent) : removeRecipe(def, reagent);
        if (removed == 0) { ContentLog.LOGGER.warn("The brewing recipe to remove in {} matches nothing, ignoring it", def.key()); }
        return removed;
    }

    private static int removeMix(BrewingDef def, Reagent reagent) {
        Potion from = type(def.key(), def.from());
        Potion to = type(def.key(), def.to());
        List<PotionBrewing.Mix<Potion>> mixes = mixes();
        if (from == null || to == null || mixes == null) { return 0; }
        int removed = 0;
        for (int i = mixes.size() - 1; i >= 0; i--) {
            PotionBrewing.Mix<Potion> mix = mixes.get(i);
            if (mix.from.get() != from || mix.to.get() != to || reagent.rejects(mix.ingredient)) { continue; }
            mixes.remove(i);
            int at = i;
            CHANGES.add(new Change(Collections.emptyList(), () -> mixes.add(Math.min(at, mixes.size()), mix)));
            removed++;
        }
        return removed;
    }

    private static int removeRecipe(BrewingDef def, Reagent reagent) {
        ItemStack input = ContentStacks.parse(def.key(), def.input(), 1);
        ItemStack output = ContentStacks.parse(def.key(), def.output(), 1);
        List<IBrewingRecipe> recipes = recipes();
        if (input.isEmpty() || output.isEmpty()) { return 0; }
        int removed = 0;
        for (int i = recipes.size() - 1; i >= 0; i--) {
            IBrewingRecipe recipe = recipes.get(i);
            if (!(recipe instanceof BrewingRecipe each)) { continue; }
            if (!each.getInput().test(input) || !ItemStack.isSameItem(each.getOutput(), output) || reagent.rejects(each.getIngredient())) { continue; }
            recipes.remove(i);
            int at = i;
            CHANGES.add(new Change(Collections.emptyList(), () -> recipes.add(Math.min(at, recipes.size()), recipe)));
            removed++;
        }
        return removed;
    }

    @SuppressWarnings("unchecked") @Nullable private static List<PotionBrewing.Mix<Potion>> mixes() {
        Field field = MemberNames.field(PotionBrewing.class, "POTION_MIXES");
        if (field == null) { return null; }
        try {
            field.setAccessible(true);
            return (List<PotionBrewing.Mix<Potion>>) field.get(null);
        }
        catch (IllegalAccessException e) { return null; }
    }

    @SuppressWarnings("unchecked") private static List<IBrewingRecipe> recipes() {
        Field field = MemberNames.field(BrewingRecipeRegistry.class, "recipes");
        if (field == null) { return new ArrayList<>(); }
        try {
            field.setAccessible(true);
            return (List<IBrewingRecipe>) field.get(null);
        }
        catch (IllegalAccessException e) { return new ArrayList<>(); }
    }

    @Nullable private static Potion type(ResourceLocation key, String name) {
        Potion potion = Registered.find(ForgeRegistries.POTIONS, ResourceLocation.tryParse(name));
        if (potion == null) { ContentLog.LOGGER.error("Brewing recipe in {} names potion type '{}', which is not registered, skipping it", key, name); }
        return potion;
    }
}
