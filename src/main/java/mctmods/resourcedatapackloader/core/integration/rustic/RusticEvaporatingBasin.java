package mctmods.resourcedatapackloader.core.integration.rustic;

import mctmods.resourcedatapackloader.core.util.bridge.AdapterJson;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterTarget;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fluids.Fluid;
import net.minecraftforge.fluids.FluidStack;

final class RusticEvaporatingBasin implements AdapterTarget {
    private static final String RECIPE = "rustic.common.crafting.IEvaporatingBasinRecipe";
    private static final List<String> KEYS = Collections.unmodifiableList(Arrays.asList("fluid", "amount", "output", "time"));

    private static Map<Fluid, Object> map() throws ReflectiveOperationException { return RusticJson.cast(AdapterReflect.field(AdapterReflect.type(RusticJson.RECIPES), "evaporatingRecipesMap")); }

    private static Fluid fluid(Object entry) throws ReflectiveOperationException { return RusticJson.cast(AdapterReflect.call(entry, "getFluid")); }

    private static Object recipe(FluidStack input, ItemStack output, int time) throws ClassNotFoundException {
        Class<?> type = AdapterReflect.type(RECIPE);
        InvocationHandler handler = new Held(input, output, time);
        return Proxy.newProxyInstance(type.getClassLoader(), new Class<?>[] {type}, handler);
    }

    @Override public List<Object> entries() throws ReflectiveOperationException { return new ArrayList<>(map().values()); }

    @Override public List<Object> inputs(Object entry) throws ReflectiveOperationException { return AdapterReflect.single(entry, "getInput"); }

    @Override public List<Object> outputs(Object entry) throws ReflectiveOperationException { return AdapterReflect.single(entry, "getOutput"); }

    @Override public int remove(Object entry) throws ReflectiveOperationException { return map().remove(fluid(entry), entry) ? 0 : -1; }

    @Override public void restore(Object entry, int index) throws ReflectiveOperationException { map().put(fluid(entry), entry); }

    @Override public void add(JsonObject entry, String where) throws ReflectiveOperationException {
        Json.unknownKeys(entry, where, KEYS);
        FluidStack input = RusticJson.fluid(entry, where, null, null);
        ItemStack output = AdapterJson.item(entry, "output", where);
        Integer time = input == null ? null : AdapterJson.wholeOr(entry, "time", where, 1, Integer.MAX_VALUE, input.amount);
        if (input == null || output == null || time == null) { return; }
        map().put(input.getFluid(), recipe(input, output.copy(), time));
    }

    private static final class Held implements InvocationHandler {
        private final FluidStack input;
        private final ItemStack output;
        private final int time;

        Held(FluidStack input, ItemStack output, int time) {
            this.input = input;
            this.output = output;
            this.time = time;
        }

        @Override @Nullable public Object invoke(Object proxy, Method method, Object[] args) {
            switch (method.getName()) {
                case "getFluid": return input.getFluid();
                case "getAmount": return input.amount;
                case "getInput": return input.copy();
                case "getOutput": return output.copy();
                case "getTime": return time;
                case "equals": return proxy == args[0];
                case "hashCode": return System.identityHashCode(proxy);
                default: return "rustic evaporating basin recipe for " + output;
            }
        }
    }
}
