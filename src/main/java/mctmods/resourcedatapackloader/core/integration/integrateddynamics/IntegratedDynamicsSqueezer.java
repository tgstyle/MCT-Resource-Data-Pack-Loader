package mctmods.resourcedatapackloader.core.integration.integrateddynamics;

import mctmods.resourcedatapackloader.core.util.bridge.AdapterIngredients;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterJson;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;
import mctmods.resourcedatapackloader.core.util.bridge.CyclopsRegistryTarget;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.Ingredient;
import net.minecraftforge.fluids.FluidStack;

final class IntegratedDynamicsSqueezer extends CyclopsRegistryTarget {
    private static final String BASIC_BLOCK = "org.cyclops.integrateddynamics.block.BlockSqueezer";
    private static final String MECHANICAL_BLOCK = "org.cyclops.integrateddynamics.block.BlockMechanicalSqueezer";
    private static final String INPUT = "org.cyclops.cyclopscore.recipe.custom.component.IngredientRecipeComponent";
    private static final String OUTPUT = "org.cyclops.cyclopscore.recipe.custom.component.IngredientsAndFluidStackRecipeComponent";
    private static final String DUMMY = "org.cyclops.cyclopscore.recipe.custom.component.DummyPropertiesComponent";
    private static final String DURATION = "org.cyclops.cyclopscore.recipe.custom.component.DurationRecipeProperties";
    private static final int MOST_OUTPUTS = 3;
    private static final List<String> BASIC_KEYS = Collections.unmodifiableList(Arrays.asList("input", "outputs", "fluid", "amount"));
    private static final List<String> MECHANICAL_KEYS = Collections.unmodifiableList(Arrays.asList("input", "outputs", "fluid", "amount", "duration"));
    private static final List<String> OUTPUT_KEYS = Collections.unmodifiableList(Arrays.asList("item", "chance"));
    private final boolean mechanical;

    IntegratedDynamicsSqueezer(boolean mechanical) {
        super(mechanical ? MECHANICAL_BLOCK : BASIC_BLOCK, "Integrated Dynamics");
        this.mechanical = mechanical;
    }

    @Override public List<Object> outputs(Object entry) throws ReflectiveOperationException {
        return new ArrayList<>(Objects.requireNonNull(((Collection<?>) AdapterReflect.call(Objects.requireNonNull(AdapterReflect.call(entry, "getOutput")), "getIngredients"))));
    }

    @Override public void add(JsonObject entry, String where) throws ReflectiveOperationException {
        Json.unknownKeys(entry, where, mechanical ? MECHANICAL_KEYS : BASIC_KEYS);
        String text = Json.text(entry.get("input"));
        Ingredient input = text == null ? AdapterJson.fail(where, "input must be an item or an #ore name") : AdapterIngredients.ingredient(text, where);
        boolean hasFluid = entry.has("fluid");
        FluidStack fluid = hasFluid ? AdapterJson.fluidAmount(entry, "fluid", "amount", where) : null;
        Integer duration = mechanical ? AdapterJson.wholeOr(entry, "duration", where, 0, Integer.MAX_VALUE, 10) : Integer.valueOf(0);
        List<Object> outputs = parseOutputs(entry, where);
        if (input == null || hasFluid && fluid == null || duration == null || outputs == null) { return; }
        if (outputs.isEmpty() && fluid == null) { AdapterJson.fail(where, "needs outputs or a fluid"); return; }
        Object in = AdapterReflect.create(AdapterReflect.type(INPUT), input);
        Object out = AdapterReflect.createExact(AdapterReflect.type(OUTPUT), new Class<?>[] {List.class, FluidStack.class}, outputs, fluid);
        Object properties = mechanical ? AdapterReflect.create(AdapterReflect.type(DURATION), duration) : AdapterReflect.create(AdapterReflect.type(DUMMY));
        register(in, out, properties);
    }

    private static List<Object> parseOutputs(JsonObject entry, String where) throws ReflectiveOperationException {
        JsonElement value = entry.get("outputs");
        if (value == null) { return new ArrayList<>(); }
        if (!value.isJsonArray() || value.getAsJsonArray().size() > MOST_OUTPUTS) { return AdapterJson.fail(where, "outputs must be a list of at most " + MOST_OUTPUTS + " objects"); }
        List<Object> found = new ArrayList<>();
        JsonArray array = value.getAsJsonArray();
        for (int i = 0; i < array.size(); i++) {
            String path = where + " outputs[" + i + "]";
            JsonObject one = Json.object(path, "outputs", array.get(i), "an object with item and chance");
            if (one == null) { return null; }
            Json.unknownKeys(one, path, OUTPUT_KEYS);
            ItemStack stack = AdapterJson.item(one, "item", path);
            Float chance = one.has("chance") ? Json.within(path, "chance", one.get("chance"), false, 0.0F, 1.0F) : Float.valueOf(1.0F);
            if (stack == null || chance == null) { return null; }
            Object component = AdapterReflect.create(AdapterReflect.type(INPUT), stack.copy());
            AdapterReflect.call(component, "setChance", chance);
            found.add(component);
        }
        return found;
    }
}
