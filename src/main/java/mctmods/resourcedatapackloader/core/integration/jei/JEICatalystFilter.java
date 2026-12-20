package mctmods.resourcedatapackloader.core.integration.jei;

import mctmods.resourcedatapackloader.common.util.ItemSelection;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import javax.annotation.ParametersAreNonnullByDefault;
import mezz.jei.api.gui.builder.IIngredientAcceptor;
import mezz.jei.api.ingredients.IIngredientType;
import mezz.jei.api.ingredients.ITypedIngredient;
import net.minecraft.MethodsReturnNonnullByDefault;
import net.minecraft.core.component.DataComponentPatch;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.material.Fluid;

@MethodsReturnNonnullByDefault @ParametersAreNonnullByDefault @SuppressWarnings("NonExtendableApiUsage") final class JEICatalystFilter implements IIngredientAcceptor<JEICatalystFilter> {
    private final IIngredientAcceptor<?> target;
    private final ItemSelection removed;

    JEICatalystFilter(IIngredientAcceptor<?> target, ItemSelection removed) {
        this.target = target;
        this.removed = removed;
    }

    private boolean removes(Object ingredient) {
        if (ingredient instanceof ItemStack stack) { return removed.matches(stack); }
        if (ingredient instanceof ITypedIngredient<?> typed) { return typed.getItemStack().map(removed::matches).orElse(false); }
        return false;
    }

    private List<Object> kept(List<?> ingredients) {
        List<Object> kept = new ArrayList<>(ingredients.size());
        for (Object each : ingredients) {
            if (removes(each)) { continue; }
            kept.add(each);
        }
        return kept;
    }

    @Override public <I> JEICatalystFilter addIngredients(IIngredientType<I> type, List<I> ingredients) {
        List<I> keep = new ArrayList<>(ingredients.size());
        for (I each : ingredients) {
            if (removes(each)) { continue; }
            keep.add(each);
        }
        target.addIngredients(type, keep);
        return this;
    }

    @Override public <I> JEICatalystFilter addIngredient(IIngredientType<I> type, I ingredient) {
        if (!removes(ingredient)) { target.addIngredient(type, ingredient); }
        return this;
    }

    @Override public JEICatalystFilter addIngredientsUnsafe(List<?> ingredients) {
        target.addIngredientsUnsafe(kept(ingredients));
        return this;
    }

    @Override public <I> JEICatalystFilter addTypedIngredient(ITypedIngredient<I> typed) {
        if (!removes(typed)) { target.addTypedIngredient(typed); }
        return this;
    }

    @Override public JEICatalystFilter addTypedIngredients(List<ITypedIngredient<?>> ingredients) {
        List<ITypedIngredient<?>> keep = new ArrayList<>(ingredients.size());
        for (ITypedIngredient<?> each : ingredients) {
            if (removes(each)) { continue; }
            keep.add(each);
        }
        target.addTypedIngredients(keep);
        return this;
    }

    @Override public JEICatalystFilter addOptionalTypedIngredients(List<Optional<ITypedIngredient<?>>> ingredients) {
        List<Optional<ITypedIngredient<?>>> keep = new ArrayList<>(ingredients.size());
        for (Optional<ITypedIngredient<?>> each : ingredients) {
            if (each.isPresent() && removes(each.get())) { continue; }
            keep.add(each);
        }
        target.addOptionalTypedIngredients(keep);
        return this;
    }

    @Override public JEICatalystFilter addFluidStack(Fluid fluid) {
        target.addFluidStack(fluid);
        return this;
    }

    @Override public JEICatalystFilter addFluidStack(Fluid fluid, long amount) {
        target.addFluidStack(fluid, amount);
        return this;
    }

    @Override public JEICatalystFilter addFluidStack(Fluid fluid, long amount, DataComponentPatch tag) {
        target.addFluidStack(fluid, amount, tag);
        return this;
    }
}
