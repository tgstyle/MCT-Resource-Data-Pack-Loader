package mctmods.resourcedatapackloader.core.integration.rustic;

import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.Ingredient;
import net.minecraftforge.fluids.Fluid;
import net.minecraftforge.fluids.FluidStack;

final class RusticCondenser implements InvocationHandler {
    static final String RECIPE = "rustic.common.crafting.ICondenserRecipe";

    private final ItemStack output;
    private final List<Ingredient> inputs;
    private final List<Integer> amounts;
    @Nullable private final Ingredient modifier;
    private final Ingredient bottle;
    private final FluidStack fluid;
    private final int time;
    private final boolean advanced;

    private RusticCondenser(ItemStack output, List<Ingredient> inputs, List<Integer> amounts, @Nullable Ingredient modifier, Ingredient bottle, FluidStack fluid, int time, boolean advanced) {
        this.output = output;
        this.inputs = inputs;
        this.amounts = amounts;
        this.modifier = modifier;
        this.bottle = bottle;
        this.fluid = fluid;
        this.time = time;
        this.advanced = advanced;
    }

    static Object create(ItemStack output, List<Ingredient> inputs, List<Integer> amounts, @Nullable Ingredient modifier, Ingredient bottle, FluidStack fluid, int time, boolean advanced) throws ClassNotFoundException {
        Class<?> type = AdapterReflect.type(RECIPE);
        return Proxy.newProxyInstance(type.getClassLoader(), new Class<?>[] {type}, new RusticCondenser(output, inputs, amounts, modifier, bottle, fluid, time, advanced));
    }

    private static List<ItemStack> stacks(@Nullable Ingredient ingredient) {
        if (ingredient == null || ingredient.getMatchingStacks().length == 0) { return Collections.singletonList(ItemStack.EMPTY); }
        return Arrays.asList(ingredient.getMatchingStacks());
    }

    private static int consumption(@Nullable Ingredient ingredient, ItemStack stack) { return ingredient != null && ingredient.apply(stack) ? stack.getCount() : 0; }

    private boolean matches(Fluid given, ItemStack mod, ItemStack bottled, ItemStack[] stacks) {
        if (given != fluid.getFluid() || !(modifier == null ? mod.isEmpty() : modifier.apply(mod)) || !bottle.apply(bottled)) { return false; }
        List<Ingredient> left = new ArrayList<>(inputs);
        for (ItemStack stack : stacks) {
            if (stack == null || stack.isEmpty()) { continue; }
            Ingredient found = null;
            for (Ingredient each : left) {
                if (each.apply(stack)) {
                    found = each;
                    break;
                }
            }
            if (found == null) { return false; }
            left.remove(found);
        }
        return left.isEmpty();
    }

    private int[] consumed(ItemStack[] stacks) {
        int[] found = new int[stacks.length];
        for (int i = 0; i < stacks.length; i++) {
            if (stacks[i] == null) { continue; }
            for (int j = 0; j < inputs.size(); j++) {
                if (!inputs.get(j).apply(stacks[i])) { continue; }
                found[i] = amounts.get(j);
                break;
            }
        }
        return found;
    }

    private List<List<ItemStack>> inputStacks() {
        List<List<ItemStack>> found = new ArrayList<>();
        for (Ingredient each : inputs) { found.add(stacks(each)); }
        return found;
    }

    @Override @Nullable public Object invoke(Object proxy, Method method, Object[] args) {
        switch (method.getName()) {
            case "matches": return matches((Fluid) args[0], (ItemStack) args[1], (ItemStack) args[2], (ItemStack[]) args[3]);
            case "isBasic": return !advanced;
            case "isAdvanced": return advanced;
            case "getFluid": return fluid;
            case "getModifiers": return stacks(modifier);
            case "getBottles": return stacks(bottle);
            case "getInputs": return inputStacks();
            case "getTime": return time;
            case "getModifierConsumption": return consumption(modifier, (ItemStack) args[0]);
            case "getBottleConsumption": return consumption(bottle, (ItemStack) args[0]);
            case "getInputConsumption": return consumed((ItemStack[]) args[0]);
            case "getResult": return output.copy();
            case "equals": return proxy == args[0];
            case "hashCode": return System.identityHashCode(proxy);
            default: return "rustic condenser recipe for " + output;
        }
    }
}
