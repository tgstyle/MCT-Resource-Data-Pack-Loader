package mctmods.resourcedatapackloader.core.integration.woot;

import mctmods.resourcedatapackloader.core.util.ReflectionUtil;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterIngredients;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterJson;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.Ingredient;
import net.minecraftforge.fluids.Fluid;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraftforge.fluids.FluidStack;

final class WootNames {
    static final String MOB = "ipsis.woot.util.WootMobName";
    private static final String WOOT = "ipsis.Woot";

    private WootNames() {}

    static Object woot(String field) throws ReflectiveOperationException { return ReflectionUtil.cast(AdapterReflect.field(AdapterReflect.type(WOOT), field)); }

    static Object held(Object owner, String field) throws ReflectiveOperationException { return ReflectionUtil.cast(AdapterReflect.access(owner.getClass(), field).get(owner)); }

    @Nullable static Object mob(JsonObject entry, String where) throws ReflectiveOperationException {
        String name = Json.text(entry, "name", "");
        if (name.isEmpty()) { return AdapterJson.fail(where, "name must be an entity registry name"); }
        String tag = Json.text(entry, "tag", "");
        Class<?> type = AdapterReflect.type(MOB);
        return tag.isEmpty() ? AdapterReflect.create(type, name) : AdapterReflect.create(type, name, tag);
    }

    @Nullable static ItemStack firstStack(String text, String where) {
        Ingredient ingredient = AdapterIngredients.ingredient(text, where);
        if (ingredient == null) { return null; }
        ItemStack[] stacks = ingredient.getMatchingStacks();
        return stacks.length == 0 ? AdapterJson.fail(where, "ingredient " + text + " matches no item") : stacks[0];
    }

    @Nullable static FluidStack fluid(String text, String where) {
        String[] parts = text.trim().split("\\s+");
        Fluid fluid = FluidRegistry.getFluid(parts[0]);
        if (fluid == null) { return AdapterJson.fail(where, "fluid " + parts[0] + " is unknown"); }
        try { return new FluidStack(fluid, parts.length == 2 ? Integer.parseInt(parts[1]) : 1000); }
        catch (NumberFormatException ex) { return AdapterJson.fail(where, "fluid " + text + " has an amount that is not a number"); }
    }

    @Nullable static List<Integer> ints(JsonObject entry, String member, String where) {
        JsonElement held = entry.get(member);
        if (held == null || !held.isJsonArray() || held.getAsJsonArray().size() != 4) { return AdapterJson.fail(where, member + " must be a list of exactly 4 whole numbers"); }
        JsonArray array = held.getAsJsonArray();
        List<Integer> found = new ArrayList<>();
        for (JsonElement each : array) {
            Integer value = Json.whole(each, 0, Integer.MAX_VALUE);
            if (value == null) { return AdapterJson.fail(where, member + " must hold only whole numbers of zero or more"); }
            found.add(value);
        }
        return found;
    }
}
