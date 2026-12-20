package mctmods.resourcedatapackloader.core.integration.jei;

import mctmods.resourcedatapackloader.common.util.ItemSelection;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import mezz.jei.api.gui.builder.IIngredientAcceptor;
import mezz.jei.api.ingredients.IIngredientType;
import mezz.jei.api.ingredients.ITypedIngredient;
import net.minecraft.core.component.DataComponentPatch;
import net.minecraft.util.context.ContextMap;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.display.SlotDisplay;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.material.Fluid;
import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;

@NullMarked @SuppressWarnings("NonExtendableApiUsage") final class JEICatalystFilter implements IIngredientAcceptor<JEICatalystFilter> {
    private final IIngredientAcceptor<?> target;
    private final ItemSelection removed;

    JEICatalystFilter(IIngredientAcceptor<?> target, ItemSelection removed) {
        this.target = target;
        this.removed = removed;
    }

    private boolean removes(@Nullable Object ingredient) {
        if (ingredient instanceof ItemStack stack) { return removed.matches(stack); }
        if (ingredient instanceof ITypedIngredient<?> typed) { return typed.getItemStack().map(removed::matches).orElse(false); }
        return false;
    }

    private boolean survives(SlotDisplay display) {
        List<ItemStack> stacks = display.resolveForStacks(target.getContextMap());
        return stacks.isEmpty() || !stacks.stream().allMatch(removed::matches);
    }

    private List<Object> kept(List<?> ingredients) {
        List<Object> kept = new ArrayList<>(ingredients.size());
        for (Object each : ingredients) {
            if (removes(each)) { continue; }
            kept.add(each);
        }
        return kept;
    }

    @Override public JEICatalystFilter add(SlotDisplay slotDisplay) {
        if (survives(slotDisplay)) { target.add(slotDisplay); }
        return this;
    }

    @Override public <I> JEICatalystFilter add(IIngredientType<I> ingredientType, SlotDisplay slotDisplay) {
        if (survives(slotDisplay)) { target.add(ingredientType, slotDisplay); }
        return this;
    }

    @Override public JEICatalystFilter add(ItemStack itemStack) {
        if (!removes(itemStack)) { target.add(itemStack); }
        return this;
    }

    @Override public JEICatalystFilter add(ItemLike itemLike) {
        if (!removes(new ItemStack(itemLike))) { target.add(itemLike); }
        return this;
    }

    @Override public JEICatalystFilter add(ItemStackTemplate itemStackTemplate) {
        if (!removes(itemStackTemplate.create())) { target.add(itemStackTemplate); }
        return this;
    }

    @Override public JEICatalystFilter add(Fluid fluid) {
        target.add(fluid);
        return this;
    }

    @Override public JEICatalystFilter add(Fluid fluid, long amount) {
        target.add(fluid, amount);
        return this;
    }

    @Override public JEICatalystFilter add(Fluid fluid, long amount, DataComponentPatch component) {
        target.add(fluid, amount, component);
        return this;
    }

    @Override public JEICatalystFilter add(Ingredient ingredient) {
        target.add(ingredient);
        return this;
    }

    @Override public <I> JEICatalystFilter add(IIngredientType<I> ingredientType, Ingredient ingredient) {
        target.add(ingredientType, ingredient);
        return this;
    }

    @Override public <I> JEICatalystFilter add(ITypedIngredient<I> typedIngredient) {
        if (!removes(typedIngredient)) { target.add(typedIngredient); }
        return this;
    }

    @Override public <I> JEICatalystFilter add(IIngredientType<I> ingredientType, I ingredient) {
        if (!removes(ingredient)) { target.add(ingredientType, ingredient); }
        return this;
    }

    @Override public <I> JEICatalystFilter addIngredients(IIngredientType<I> ingredientType, List<@Nullable I> ingredients) {
        target.addIngredients(ingredientType, ingredients.stream().filter(each -> !removes(each)).toList());
        return this;
    }

    @Override public JEICatalystFilter addIngredientsUnsafe(List<?> ingredients) {
        target.addIngredientsUnsafe(kept(ingredients));
        return this;
    }

    @Override public JEICatalystFilter addTypedIngredients(List<ITypedIngredient<?>> ingredients) {
        for (ITypedIngredient<?> each : ingredients) { add(each); }
        return this;
    }

    @Override public JEICatalystFilter addOptionalTypedIngredients(List<Optional<ITypedIngredient<?>>> ingredients) {
        List<Optional<ITypedIngredient<?>>> kept = new ArrayList<>();
        for (Optional<ITypedIngredient<?>> each : ingredients) {
            if (each.isEmpty() || !removes(each.get())) { kept.add(each); }
        }
        target.addOptionalTypedIngredients(kept);
        return this;
    }

    @Override public JEICatalystFilter addItemStacks(List<ItemStack> itemStacks) {
        List<ItemStack> keep = new ArrayList<>(itemStacks.size());
        for (ItemStack each : itemStacks) {
            if (removes(each)) { continue; }
            keep.add(each);
        }
        target.addItemStacks(keep);
        return this;
    }

    @Override public ContextMap getContextMap() { return target.getContextMap(); }
}
