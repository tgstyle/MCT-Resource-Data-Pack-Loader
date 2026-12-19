package mctmods.resourcedatapackloader.core.integration.rustic;

import mctmods.resourcedatapackloader.core.util.bridge.AdapterIngredients;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterJson;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.Ingredient;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fml.common.registry.ForgeRegistries;

final class RusticAlchemy extends RusticListTarget {
    private static final String ELIXIR_UTILS = "rustic.common.util.ElixirUtils";
    private static final List<String> KEYS = Collections.unmodifiableList(Arrays.asList("inputs", "output", "effect", "modifier", "bottle", "fluid", "amount", "time", "advanced"));

    RusticAlchemy() { super("condenserRecipes"); }

    @Nullable private static Ingredient optional(JsonObject entry, String member, String where) {
        String text = Json.text(entry.get(member));
        return text == null ? AdapterJson.fail(where, member + " must be an item or an ore name") : AdapterIngredients.ingredient(text, where);
    }

    @Nullable private static List<Ingredient> inputs(JsonObject entry, String where) {
        List<Ingredient> found = new ArrayList<>();
        for (String text : Json.strings(entry, "inputs")) {
            Ingredient each = AdapterIngredients.ingredient(text, where);
            if (each == null) { return null; }
            found.add(each);
        }
        return found.isEmpty() ? AdapterJson.fail(where, "inputs must be a list of one or more items") : found;
    }

    private static List<Integer> amounts(JsonObject entry, String where) {
        List<Integer> found = new ArrayList<>();
        for (String text : Json.strings(entry, "inputs")) {
            ItemStack stack = text.trim().startsWith("#") ? null : AdapterJson.itemText(text, where);
            found.add(stack == null ? 1 : stack.getCount());
        }
        return found;
    }

    @Nullable private static ItemStack output(JsonObject entry, String where) throws ReflectiveOperationException {
        if (entry.has("output") == entry.has("effect")) { return AdapterJson.fail(where, "exactly one of output and effect is required"); }
        if (!entry.has("effect")) { return AdapterJson.item(entry, "output", where); }
        if (!entry.get("effect").isJsonObject()) { return AdapterJson.fail(where, "effect must be an object with id, duration and amplifier"); }
        JsonObject effect = entry.getAsJsonObject("effect");
        Json.unknownKeys(effect, where + " effect", Arrays.asList("id", "duration", "amplifier"));
        String id = Json.text(effect.get("id"));
        Potion potion = id == null ? null : ForgeRegistries.POTIONS.getValue(new ResourceLocation(id));
        Item elixir = ForgeRegistries.ITEMS.getValue(new ResourceLocation("rustic", "elixir"));
        Integer duration = AdapterJson.whole(effect, "duration", where, Integer.MIN_VALUE, Integer.MAX_VALUE);
        Integer amplifier = AdapterJson.whole(effect, "amplifier", where, Integer.MIN_VALUE, Integer.MAX_VALUE);
        if (potion == null || elixir == null || duration == null || amplifier == null) { return AdapterJson.fail(where, "effect needs a registered potion id, a duration and an amplifier"); }
        ItemStack stack = new ItemStack(elixir);
        AdapterReflect.invoke(null, AdapterReflect.type(ELIXIR_UTILS), "addEffect", new PotionEffect(potion, duration, amplifier), stack);
        return stack;
    }

    @Override public List<Object> inputs(Object entry) throws ReflectiveOperationException {
        List<Object> found = new ArrayList<>();
        found.add(AdapterReflect.call(entry, "getInputs"));
        found.add(AdapterReflect.call(entry, "getModifiers"));
        found.add(AdapterReflect.call(entry, "getBottles"));
        found.add(AdapterReflect.call(entry, "getFluid"));
        return found;
    }

    @Override public void add(JsonObject entry, String where) throws ReflectiveOperationException {
        Json.unknownKeys(entry, where, KEYS);
        List<Ingredient> inputs = inputs(entry, where);
        ItemStack output = output(entry, where);
        FluidStack fluid = RusticJson.fluid(entry, where, "water", 125);
        Integer time = AdapterJson.wholeOr(entry, "time", where, 1, Integer.MAX_VALUE, 400);
        boolean advanced = Json.flag(entry, "advanced");
        Ingredient modifier = entry.has("modifier") ? optional(entry, "modifier", where) : null;
        Ingredient bottle = entry.has("bottle") ? optional(entry, "bottle", where) : Ingredient.EMPTY;
        if (inputs == null || output == null || fluid == null || time == null || bottle == null || entry.has("modifier") && modifier == null) { return; }
        if (inputs.size() > (advanced ? 3 : 2)) { AdapterJson.fail(where, "advanced takes at most 3 inputs and basic at most 2"); return; }
        if (modifier != null && !advanced) { AdapterJson.fail(where, "modifier needs advanced to be true"); return; }
        append(RusticCondenser.create(output.copy(), inputs, amounts(entry, where), modifier, bottle, fluid, time, advanced));
    }
}
