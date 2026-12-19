package mctmods.resourcedatapackloader.core.integration.evilcraft;

import mctmods.resourcedatapackloader.core.util.bridge.AdapterIngredients;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterJson;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.Ingredient;
import net.minecraftforge.fluids.Fluid;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraftforge.fluids.FluidStack;

final class EvilCraftBloodInfuser extends EvilCraftRegistryTarget {
    private static final String BLOCK = "org.cyclops.evilcraft.block.BloodInfuser";
    private static final String INPUT = "org.cyclops.evilcraft.core.recipe.custom.IngredientFluidStackAndTierRecipeComponent";
    private static final String OUTPUT = "org.cyclops.cyclopscore.recipe.custom.component.IngredientRecipeComponent";
    private static final String PROPERTIES = "org.cyclops.evilcraft.core.recipe.custom.DurationXpRecipeProperties";
    private static final int MOST_TIER = 3;
    private static final List<String> KEYS = Collections.unmodifiableList(Arrays.asList("input", "output", "fluid", "amount", "tier", "duration", "xp"));

    EvilCraftBloodInfuser() { super(BLOCK); }

    @Override public void add(JsonObject entry, String where) throws ReflectiveOperationException {
        Json.unknownKeys(entry, where, KEYS);
        String text = Json.text(entry.get("input"));
        Ingredient input = text == null ? AdapterJson.fail(where, "input must be an item or an #ore name") : AdapterIngredients.ingredient(text, where);
        ItemStack output = AdapterJson.item(entry, "output", where);
        FluidStack fluid = fluid(entry, where);
        Integer tier = AdapterJson.wholeOr(entry, "tier", where, 0, MOST_TIER, 0);
        Integer duration = AdapterJson.wholeOr(entry, "duration", where, 0, Integer.MAX_VALUE, 0);
        Float xp = xp(entry, where);
        if (input == null || output == null || fluid == null || tier == null || duration == null || xp == null) { return; }
        Object in = AdapterReflect.create(AdapterReflect.type(INPUT), input, fluid, tier);
        Object out = AdapterReflect.create(AdapterReflect.type(OUTPUT), output.copy());
        register(in, out, AdapterReflect.create(AdapterReflect.type(PROPERTIES), duration, xp));
    }

    private static FluidStack fluid(JsonObject entry, String where) {
        String name = Json.text(entry.get("fluid"));
        Integer amount = AdapterJson.whole(entry, "amount", where, 1, Integer.MAX_VALUE);
        if (name == null) { return AdapterJson.fail(where, "fluid must be a fluid name"); }
        Fluid fluid = FluidRegistry.getFluid(name);
        if (fluid == null) { return AdapterJson.fail(where, "fluid " + name + " is unknown"); }
        return amount == null ? null : new FluidStack(fluid, amount);
    }

    private static Float xp(JsonObject entry, String where) {
        JsonElement value = entry.get("xp");
        return value == null ? Float.valueOf(0.0F) : Json.within(where, "xp", value, false, 0.0F, Float.MAX_VALUE);
    }
}
