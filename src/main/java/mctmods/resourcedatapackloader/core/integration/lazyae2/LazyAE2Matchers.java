package mctmods.resourcedatapackloader.core.integration.lazyae2;

import mctmods.resourcedatapackloader.core.util.ReflectionUtil;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.function.Predicate;
import java.util.function.Supplier;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.Ingredient;

final class LazyAE2Matchers {
    private static final String MATCHER = "io.github.phantamanta44.libnine.util.IDisplayableMatcher";

    private LazyAE2Matchers() {}

    static Object of(Ingredient ingredient) throws ReflectiveOperationException {
        Supplier<List<ItemStack>> visible = () -> new ArrayList<>(Arrays.asList(ingredient.getMatchingStacks()));
        Predicate<ItemStack> test = ingredient::apply;
        return AdapterReflect.invoke(null, AdapterReflect.type(MATCHER), "ofMany", visible, test);
    }

    static Object empty() throws ReflectiveOperationException {
        Supplier<List<ItemStack>> visible = () -> Collections.singletonList(ItemStack.EMPTY);
        Predicate<ItemStack> test = ItemStack::isEmpty;
        return AdapterReflect.invoke(null, AdapterReflect.type(MATCHER), "ofMany", visible, test);
    }

    static void visuals(Object matcher, List<Object> into) throws ReflectiveOperationException {
        List<ItemStack> stacks = ReflectionUtil.cast(AdapterReflect.call(matcher, "getVisuals"));
        if (stacks == null) { return; }
        for (ItemStack stack : stacks) {
            if (!stack.isEmpty()) { into.add(stack); }
        }
    }
}
