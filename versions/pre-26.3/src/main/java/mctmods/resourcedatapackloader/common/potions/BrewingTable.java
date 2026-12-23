package mctmods.resourcedatapackloader.common.potions;

import mctmods.resourcedatapackloader.common.pack.definitions.effects.BrewingDef;
import mctmods.resourcedatapackloader.common.potions.BrewingRecipes.Reagent;
import mctmods.resourcedatapackloader.common.recipes.RecipeDisabled;
import mctmods.resourcedatapackloader.common.recipes.RecipeRemovals;
import mctmods.resourcedatapackloader.common.recipes.RecipeSelector;
import mctmods.resourcedatapackloader.common.recipes.SwapEntry;
import mctmods.resourcedatapackloader.common.stacks.ContentStacks;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.MemberNames;
import mctmods.resourcedatapackloader.core.util.Summary;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;
import java.util.stream.Stream;
import javax.annotation.Nullable;
import net.minecraft.core.Holder;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.Potion;
import net.minecraft.world.item.alchemy.PotionBrewing;
import net.minecraft.world.item.crafting.Ingredient;
import net.neoforged.neoforge.common.brewing.BrewingRecipe;
import net.neoforged.neoforge.common.brewing.IBrewingRecipe;
import net.neoforged.neoforge.server.ServerLifecycleHooks;

public final class BrewingTable {
    private BrewingTable() {}

    public static void apply(PotionBrewing.Builder builder) {
        int added = 0;
        int removed = 0;
        for (BrewingDef def : BrewingRecipes.active()) {
            if (def.remove()) { removed += remove(builder, def); }
            else if (add(builder, def)) { added++; }
        }
        if (added > 0) { Summary.info("content_brewing", "Added " + added + " brewing recipe(s) from packs"); }
        if (removed > 0) { Summary.info("content_brewing_removed", "Removed " + removed + " brewing recipe(s) for packs"); }
        RecipeRemovals.reload();
        removeSelected(builder);
        swapSelected(builder);
    }

    private static void removeSelected(PotionBrewing.Builder builder) {
        List<IBrewingRecipe> recipes = builderList(builder, "recipes");
        List<Object> mixes = builderList(builder, "potionMixes");
        if (recipes == null || mixes == null) { return; }
        int before = recipes.size() + mixes.size();
        recipes.removeIf(each -> each instanceof BrewingRecipe recipe && RecipeRemovals.removesNamed(RecipeSelector.BREWING, inputsOf(recipe), List.of(recipe.getOutput())));
        mixes.removeIf(each -> part(each, "ingredient") instanceof Ingredient ingredient && RecipeRemovals.removesNamed(RecipeSelector.BREWING, potionInputs(ingredient), List.of(new ItemStack(Items.POTION))));
        int removed = before - recipes.size() - mixes.size();
        if (removed > 0) { Summary.info("recipes.removed.brewing", "Removed " + removed + " brewing recipe(s)"); }
    }

    private static void swapSelected(PotionBrewing.Builder builder) {
        List<SwapEntry> entries = SwapEntry.naming(RecipeSelector.BREWING);
        List<IBrewingRecipe> recipes = builderList(builder, "recipes");
        if (entries.isEmpty() || recipes == null) { return; }
        int swapped = 0;
        for (SwapEntry entry : entries) {
            for (int i = 0; i < recipes.size(); i++) {
                if (!(recipes.get(i) instanceof BrewingRecipe each) || !entry.reaches(RecipeSelector.BREWING, inputsOf(each), List.of(each.getOutput()))) { continue; }
                Ingredient input = entry.swapped(each.getInput());
                Ingredient reagent = entry.swapped(each.getIngredient());
                ItemStack output = entry.result(each.getOutput());
                if (input == each.getInput() && reagent == each.getIngredient() && output == each.getOutput()) { continue; }
                recipes.set(i, new BrewingRecipe(input, reagent, output));
                swapped++;
            }
        }
        ContentLog.LOGGER.info("Brewing swaps leave the vanilla potion mixes alone: they name potion types, which an item swap cannot name");
        if (swapped > 0) { Summary.info("recipes.swapped.brewing", "Replaced items in " + swapped + " brewing recipe(s)"); }
    }

    private static List<ItemStack> inputsOf(BrewingRecipe recipe) { return Stream.concat(RecipeDisabled.alternatives(recipe.getInput()), RecipeDisabled.alternatives(recipe.getIngredient())).map(ItemStack::new).toList(); }

    private static List<ItemStack> potionInputs(Ingredient reagent) { return Stream.concat(RecipeDisabled.alternatives(reagent).map(ItemStack::new), Stream.of(new ItemStack(Items.POTION))).toList(); }

    public static void rebuild() {
        MinecraftServer server = ServerLifecycleHooks.getCurrentServer();
        Field field = MemberNames.field(MinecraftServer.class, "potionBrewing");
        if (server == null || field == null) { return; }
        try {
            field.setAccessible(true);
            field.set(server, PotionBrewing.bootstrap(server.getWorldData().enabledFeatures(), server.registryAccess()));
        }
        catch (IllegalAccessException e) { ContentLog.LOGGER.error("The server brewing table could not be rebuilt: {}", e.toString()); }
    }

    private static boolean add(PotionBrewing.Builder builder, BrewingDef def) {
        Reagent reagent = BrewingRecipes.reagent(def);
        if (reagent == null) { return false; }
        if (def.isMix()) { return addMix(builder, def, reagent); }
        ItemStack input = ContentStacks.parse(def.key(), def.input(), 1);
        ItemStack output = ContentStacks.parse(def.key(), def.output(), 1);
        if (input.isEmpty() || output.isEmpty() || BrewingRecipes.anyDisabled(List.of(input, reagent.stack(), output))) { return false; }
        builder.addRecipe(new BrewingRecipe(Ingredient.of(input.getItem()), reagent.ingredient(), output));
        return true;
    }

    private static boolean addMix(PotionBrewing.Builder builder, BrewingDef def, Reagent reagent) {
        Holder<Potion> from = BrewingRecipes.type(def.key(), def.from());
        Holder<Potion> to = BrewingRecipes.type(def.key(), def.to());
        if (from == null || to == null || BrewingRecipes.anyDisabled(List.of(reagent.stack()))) { return false; }
        List<Object> mixes = builderList(builder, "potionMixes");
        Constructor<?> maker = mixMaker();
        if (mixes == null || maker == null) {
            ContentLog.LOGGER.error("The vanilla brewing mix list was not found, so the mix in {} cannot be added", def.key());
            return false;
        }
        try { mixes.add(maker.newInstance(from, reagent.ingredient(), to)); }
        catch (ReflectiveOperationException e) {
            ContentLog.LOGGER.error("The mix in {} could not be added: {}", def.key(), e.toString());
            return false;
        }
        return true;
    }

    private static int remove(PotionBrewing.Builder builder, BrewingDef def) {
        Reagent reagent = BrewingRecipes.reagent(def);
        if (reagent == null) { return 0; }
        int removed = def.isMix() ? removeMix(builder, def, reagent) : removeRecipe(builder, def, reagent);
        if (removed == 0) { ContentLog.LOGGER.warn("The brewing recipe to remove in {} matches nothing, ignoring it", def.key()); }
        return removed;
    }

    private static int removeMix(PotionBrewing.Builder builder, BrewingDef def, Reagent reagent) {
        Holder<Potion> from = BrewingRecipes.type(def.key(), def.from());
        Holder<Potion> to = BrewingRecipes.type(def.key(), def.to());
        List<Object> mixes = builderList(builder, "potionMixes");
        if (from == null || to == null || mixes == null) { return 0; }
        int removed = 0;
        for (int i = mixes.size() - 1; i >= 0; i--) {
            Object mix = mixes.get(i);
            if (!(part(mix, "from") instanceof Holder<?> mixFrom) || !(part(mix, "to") instanceof Holder<?> mixTo) || !(part(mix, "ingredient") instanceof Ingredient ingredient)) { continue; }
            if (mixFrom.value() != from.value() || mixTo.value() != to.value() || reagent.rejects(ingredient)) { continue; }
            mixes.remove(i);
            removed++;
        }
        return removed;
    }

    private static int removeRecipe(PotionBrewing.Builder builder, BrewingDef def, Reagent reagent) {
        ItemStack input = ContentStacks.parse(def.key(), def.input(), 1);
        ItemStack output = ContentStacks.parse(def.key(), def.output(), 1);
        List<IBrewingRecipe> recipes = builderList(builder, "recipes");
        if (input.isEmpty() || output.isEmpty() || recipes == null) { return 0; }
        int removed = 0;
        for (int i = recipes.size() - 1; i >= 0; i--) {
            if (!(recipes.get(i) instanceof BrewingRecipe each)) { continue; }
            if (!each.getInput().test(input) || !ItemStack.isSameItem(each.getOutput(), output) || reagent.rejects(each.getIngredient())) { continue; }
            recipes.remove(i);
            removed++;
        }
        return removed;
    }

    @SuppressWarnings("unchecked") @Nullable private static <T> List<T> builderList(PotionBrewing.Builder builder, String name) {
        Field field = MemberNames.field(PotionBrewing.Builder.class, name);
        if (field == null) { return null; }
        try {
            field.setAccessible(true);
            return (List<T>) field.get(builder);
        }
        catch (IllegalAccessException e) { return null; }
    }

    @Nullable private static Class<?> mixClass() {
        try { return Class.forName(PotionBrewing.class.getName() + "$Mix"); }
        catch (ClassNotFoundException e) { return null; }
    }

    @Nullable private static Constructor<?> mixMaker() {
        Class<?> mix = mixClass();
        if (mix == null) { return null; }
        try {
            Constructor<?> maker = mix.getDeclaredConstructor(Holder.class, Ingredient.class, Holder.class);
            maker.setAccessible(true);
            return maker;
        }
        catch (NoSuchMethodException e) { return null; }
    }

    @Nullable private static Object part(Object mix, String name) {
        try {
            Method method = mix.getClass().getDeclaredMethod(name);
            method.setAccessible(true);
            return method.invoke(mix);
        }
        catch (ReflectiveOperationException e) { return null; }
    }
}
