package mctmods.resourcedatapackloader.core.integration.pneumaticcraft;

import mctmods.resourcedatapackloader.core.util.ReflectionUtil;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterJson;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import javax.annotation.Nullable;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fluids.FluidStack;

final class PneumaticCraftPlasticMixer extends PneumaticCraftListTarget {
    private static final String REGISTRY = "me.desht.pneumaticcraft.common.recipes.PlasticMixerRegistry";
    private static final String RECIPE = REGISTRY + "$PlasticMixerRecipe";
    private static final List<String> KEYS = Collections.unmodifiableList(Arrays.asList("fluid_input", "output", "meta", "required_temperature", "allow_melting", "allow_solidifying", "use_dye"));

    PneumaticCraftPlasticMixer() { super(REGISTRY, "recipes"); }

    @Override @Nullable Object holder() throws ReflectiveOperationException { return AdapterReflect.field(AdapterReflect.type(REGISTRY), "INSTANCE"); }

    private static boolean flag(JsonObject entry, String member, String where) {
        JsonElement value = entry.get(member);
        return value != null && Json.flag(where, member, value, false);
    }

    @Override protected void changed() throws ReflectiveOperationException {
        Object registry = holder();
        Set<String> fluids = ReflectionUtil.cast(AdapterReflect.access(AdapterReflect.type(REGISTRY), "validFluids").get(registry));
        Map<Item, Boolean> items = ReflectionUtil.cast(AdapterReflect.access(AdapterReflect.type(REGISTRY), "validItems").get(registry));
        fluids.clear();
        items.clear();
        for (Object recipe : entries()) {
            FluidStack fluid = (FluidStack) Objects.requireNonNull(AdapterReflect.call(recipe, "getFluidStack"));
            ItemStack stack = (ItemStack) Objects.requireNonNull(AdapterReflect.call(recipe, "getItemStack"));
            fluids.add(Objects.requireNonNull(fluid.getFluid()).getName());
            items.put(Objects.requireNonNull(stack.getItem()), (Boolean) AdapterReflect.call(recipe, "allowMelting"));
        }
    }

    @Override @Nullable List<Object> build(JsonObject entry, String where) throws ReflectiveOperationException {
        Json.unknownKeys(entry, where, KEYS);
        FluidStack fluid = AdapterJson.fluidText(entry, "fluid_input", where);
        ItemStack output = AdapterJson.item(entry, "output", where);
        Integer meta = AdapterJson.wholeOr(entry, "meta", where, -1, Short.MAX_VALUE, 0);
        Integer temperature = AdapterJson.wholeOr(entry, "required_temperature", where, Integer.MIN_VALUE, Integer.MAX_VALUE, 0);
        boolean melting = flag(entry, "allow_melting", where);
        boolean solidifying = flag(entry, "allow_solidifying", where);
        if (fluid == null || output == null || meta == null || temperature == null) { return null; }
        if (!melting && !solidifying) { return AdapterJson.fail(where, "allow_melting or allow_solidifying must be true"); }
        Class<?>[] params = {FluidStack.class, ItemStack.class, int.class, boolean.class, boolean.class, boolean.class, int.class};
        return Collections.singletonList(AdapterReflect.createExact(AdapterReflect.type(RECIPE), params, fluid, output.copy(), temperature, melting, solidifying, flag(entry, "use_dye", where), meta));
    }

    @Override public List<Object> inputs(Object entry) throws ReflectiveOperationException { return AdapterReflect.single(entry, "getFluidStack"); }

    @Override public List<Object> outputs(Object entry) throws ReflectiveOperationException { return stacks((ItemStack) AdapterReflect.call(entry, "getItemStack")); }
}
