package mctmods.resourcedatapackloader.common.recipes;

import mctmods.resourcedatapackloader.ResourceDataPackLoader;
import mctmods.resourcedatapackloader.common.pack.definitions.effects.BrewingDef;
import mctmods.resourcedatapackloader.common.potions.BrewingRecipes.Reagent;
import mctmods.resourcedatapackloader.common.potions.ContentPotions;
import mctmods.resourcedatapackloader.common.stacks.ContentStacks;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.Summary;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponentPatch;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.component.predicates.PotionsPredicate;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.Potion;
import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraft.world.item.crafting.BrewingRecipe;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.PotionIngredient;
import net.minecraft.world.item.crafting.RecipeHolder;
import org.jspecify.annotations.NullMarked;

@NullMarked public final class BrewingRecipes {
    private final List<Item> containers = new ArrayList<>();
    private final List<BrewingRecipe> mixes = new ArrayList<>();
    private final List<BrewingRecipe> recipes = new ArrayList<>();
    private int next;

    private BrewingRecipes() {}

    public static List<RecipeHolder<?>> build(Collection<RecipeHolder<?>> loaded) {
        BrewingRecipes brewing = new BrewingRecipes();
        List<RecipeHolder<?>> out = new ArrayList<>(loaded);
        int added = 0;
        int removed = 0;
        for (BrewingDef def : mctmods.resourcedatapackloader.common.potions.BrewingRecipes.active()) {
            if (def.remove()) { removed += brewing.remove(out, def); }
            else if (brewing.add(def)) { added++; }
        }
        if (added > 0) { Summary.info("content_brewing", "Added " + added + " brewing recipe(s) from packs"); }
        if (removed > 0) { Summary.info("content_brewing_removed", "Removed " + removed + " brewing recipe(s) for packs"); }
        brewing.removeSelected();
        brewing.swapSelected();
        ContentPotions.registerContainers(brewing.containers::add);
        List<RecipeHolder<?>> remaining = new ArrayList<>(out);
        for (BrewingRecipe recipe : brewing.recipes) { out.add(brewing.holder(recipe)); }
        List<Item> all = new ArrayList<>(List.of(Items.POTION, Items.SPLASH_POTION, Items.LINGERING_POTION));
        all.addAll(brewing.containers);
        for (BrewingRecipe mix : brewing.mixes) {
            for (Item container : all) { out.add(brewing.holder(onto(mix, container))); }
        }
        if (brewing.containers.isEmpty()) { return out; }
        for (RecipeHolder<?> holder : remaining) {
            if (!(holder.value() instanceof BrewingRecipe recipe) || !potionMix(recipe)) { continue; }
            for (Item container : brewing.containers) { out.add(brewing.holder(onto(recipe, container))); }
        }
        return out;
    }

    private void removeSelected() {
        RecipeRemovals.reload();
        int before = mixes.size() + recipes.size();
        mixes.removeIf(each -> RecipeRemovals.removesNamed(RecipeSelector.BREWING, inputsOf(each), outputsOf(each)));
        recipes.removeIf(each -> RecipeRemovals.removesNamed(RecipeSelector.BREWING, inputsOf(each), outputsOf(each)));
        int removed = before - mixes.size() - recipes.size();
        if (removed > 0) { Summary.info("recipes.removed.brewing", "Removed " + removed + " brewing recipe(s)"); }
    }

    private void swapSelected() {
        int swapped = 0;
        for (SwapEntry entry : SwapEntry.naming(RecipeSelector.BREWING)) {
            for (int i = 0; i < recipes.size(); i++) {
                BrewingRecipe each = recipes.get(i);
                if (!entry.reaches(RecipeSelector.BREWING, inputsOf(each), outputsOf(each))) { continue; }
                Ingredient input = entry.swapped(each.getInput().ingredient());
                Ingredient reagent = entry.swapped(each.getReagent().ingredient());
                ItemStack made = each.getOutput().create();
                ItemStack output = entry.result(made);
                if (input == each.getInput().ingredient() && reagent == each.getReagent().ingredient() && output == made) { continue; }
                recipes.set(i, new BrewingRecipe(new PotionIngredient(input, each.getInput().potions()), new PotionIngredient(reagent, each.getReagent().potions()), output == made ? each.getOutput() : ItemStackTemplate.fromNonEmptyStack(output)));
                swapped++;
            }
        }
        if (swapped > 0) { Summary.info("recipes.swapped.brewing", "Replaced items in " + swapped + " brewing recipe(s)"); }
    }

    private static List<ItemStack> inputsOf(BrewingRecipe recipe) { return Stream.concat(RecipeDisabled.alternatives(recipe.getInput().ingredient()), RecipeDisabled.alternatives(recipe.getReagent().ingredient())).map(ItemStack::new).toList(); }

    private static List<ItemStack> outputsOf(BrewingRecipe recipe) { return List.of(recipe.getOutput().create()); }

    private static boolean potionMix(BrewingRecipe recipe) {
        if (recipe.getInput().potions().isEmpty() || recipe.getOutput().typeHolder().value() != Items.POTION) { return false; }
        return recipe.getInput().ingredient().getSingleItem().filter(item -> item.value() == Items.POTION).isPresent();
    }

    private static BrewingRecipe onto(BrewingRecipe mix, Item container) {
        PotionIngredient input = mix.getInput().potions().map(potions -> PotionIngredient.of(container, potions)).orElseGet(() -> PotionIngredient.of(container));
        return new BrewingRecipe(input, mix.getReagent(), new ItemStackTemplate(container, mix.getOutput().components()));
    }

    private RecipeHolder<?> holder(BrewingRecipe recipe) { return new RecipeHolder<>(ResourceKey.create(Registries.RECIPE, ResourceDataPackLoader.id("brewing/" + next++)), recipe); }

    private boolean add(BrewingDef def) {
        Reagent reagent = mctmods.resourcedatapackloader.common.potions.BrewingRecipes.reagent(def);
        if (reagent == null) { return false; }
        PotionIngredient catalyst = new PotionIngredient(reagent.ingredient(), Optional.empty());
        if (def.isMix()) {
            Holder<Potion> from = mctmods.resourcedatapackloader.common.potions.BrewingRecipes.type(def.key(), def.from());
            Holder<Potion> to = mctmods.resourcedatapackloader.common.potions.BrewingRecipes.type(def.key(), def.to());
            if (from == null || to == null || mctmods.resourcedatapackloader.common.potions.BrewingRecipes.anyDisabled(List.of(reagent.stack()))) { return false; }
            DataComponentPatch output = DataComponentPatch.builder().set(DataComponents.POTION_CONTENTS, new PotionContents(to)).build();
            mixes.add(new BrewingRecipe(PotionIngredient.of(Items.POTION, PotionsPredicate.ofPotion(from)), catalyst, new ItemStackTemplate(Items.POTION, output)));
            return true;
        }
        ItemStack input = ContentStacks.parse(def.key(), def.input(), 1);
        ItemStack output = ContentStacks.parse(def.key(), def.output(), 1);
        if (input.isEmpty() || output.isEmpty() || mctmods.resourcedatapackloader.common.potions.BrewingRecipes.anyDisabled(List.of(input, reagent.stack(), output))) { return false; }
        recipes.add(new BrewingRecipe(PotionIngredient.of(input.getItem()), catalyst, ItemStackTemplate.fromNonEmptyStack(output)));
        return true;
    }

    private int remove(List<RecipeHolder<?>> loaded, BrewingDef def) {
        Reagent reagent = mctmods.resourcedatapackloader.common.potions.BrewingRecipes.reagent(def);
        if (reagent == null) { return 0; }
        int removed = def.isMix() ? removeMix(loaded, def, reagent) : removeRecipe(loaded, def, reagent);
        if (removed == 0) { ContentLog.LOGGER.warn("The brewing recipe to remove in {} matches nothing, ignoring it", def.key()); }
        return removed;
    }

    private int removeMix(List<RecipeHolder<?>> loaded, BrewingDef def, Reagent reagent) {
        Holder<Potion> from = mctmods.resourcedatapackloader.common.potions.BrewingRecipes.type(def.key(), def.from());
        Holder<Potion> to = mctmods.resourcedatapackloader.common.potions.BrewingRecipes.type(def.key(), def.to());
        if (from == null || to == null) { return 0; }
        int removed = 0;
        for (int i = loaded.size() - 1; i >= 0; i--) {
            if (!(loaded.get(i).value() instanceof BrewingRecipe each) || !matchesMix(each, from, to, reagent)) { continue; }
            loaded.remove(i);
            removed++;
        }
        int before = mixes.size();
        mixes.removeIf(each -> matchesMix(each, from, to, reagent));
        return removed + before - mixes.size();
    }

    private static boolean matchesMix(BrewingRecipe each, Holder<Potion> from, Holder<Potion> to, Reagent reagent) {
        boolean fromMatches = each.getInput().potions().flatMap(PotionsPredicate::potions).filter(set -> set.contains(from)).isPresent();
        PotionContents result = each.getOutput().create().get(DataComponents.POTION_CONTENTS);
        return fromMatches && result != null && result.is(to) && !reagent.rejects(each.getReagent().ingredient());
    }

    private static boolean matchesRecipe(BrewingRecipe each, ItemStack input, ItemStack output, Reagent reagent) {
        return each.getInput().test(input) && ItemStack.isSameItem(each.getOutput().create(), output) && !reagent.rejects(each.getReagent().ingredient());
    }

    private int removeRecipe(List<RecipeHolder<?>> loaded, BrewingDef def, Reagent reagent) {
        ItemStack input = ContentStacks.parse(def.key(), def.input(), 1);
        ItemStack output = ContentStacks.parse(def.key(), def.output(), 1);
        if (input.isEmpty() || output.isEmpty()) { return 0; }
        int removed = 0;
        for (int i = loaded.size() - 1; i >= 0; i--) {
            if (!(loaded.get(i).value() instanceof BrewingRecipe each) || !matchesRecipe(each, input, output, reagent)) { continue; }
            loaded.remove(i);
            removed++;
        }
        int before = recipes.size();
        recipes.removeIf(each -> matchesRecipe(each, input, output, reagent));
        return removed + before - recipes.size();
    }
}
