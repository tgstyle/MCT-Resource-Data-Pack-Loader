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
import java.util.Locale;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.Ingredient;

final class EvilCraftEnvironmentalAccumulator extends EvilCraftRegistryTarget {
    private static final String BLOCK = "org.cyclops.evilcraft.block.EnvironmentalAccumulator";
    private static final String CONFIG = "org.cyclops.evilcraft.block.EnvironmentalAccumulatorConfig";
    private static final String COMPONENT = "org.cyclops.evilcraft.core.recipe.custom.EnvironmentalAccumulatorRecipeComponent";
    private static final String PROPERTIES = "org.cyclops.evilcraft.core.recipe.custom.EnvironmentalAccumulatorRecipeProperties";
    private static final String WEATHER = "org.cyclops.evilcraft.core.weather.WeatherType";
    private static final List<String> WEATHERS = Collections.unmodifiableList(Arrays.asList("any", "clear", "rain", "lightning"));
    private static final List<String> KEYS = Collections.unmodifiableList(Arrays.asList("input", "output", "input_weather", "output_weather", "duration", "cooldown", "speed"));

    EvilCraftEnvironmentalAccumulator() { super(BLOCK); }

    @Override public void add(JsonObject entry, String where) throws ReflectiveOperationException {
        Json.unknownKeys(entry, where, KEYS);
        String text = Json.text(entry.get("input"));
        Ingredient input = text == null ? AdapterJson.fail(where, "input must be an item or an #ore name") : AdapterIngredients.ingredient(text, where);
        ItemStack output = AdapterJson.item(entry, "output", where);
        Object inWeather = weather(entry, "input_weather", where);
        Object outWeather = weather(entry, "output_weather", where);
        Integer duration = AdapterJson.wholeOr(entry, "duration", where, 0, Integer.MAX_VALUE, setting("defaultProcessItemTickCount"));
        Integer cooldown = AdapterJson.wholeOr(entry, "cooldown", where, 0, Integer.MAX_VALUE, setting("defaultTickCooldown"));
        Double speed = speed(entry, where);
        if (input == null || output == null || inWeather == null || outWeather == null || duration == null || cooldown == null || speed == null) { return; }
        Class<?> component = AdapterReflect.type(COMPONENT);
        Object in = AdapterReflect.create(component, input, inWeather);
        Object out = AdapterReflect.create(component, output.copy(), outWeather);
        Object properties = AdapterReflect.createExact(AdapterReflect.type(PROPERTIES), new Class<?>[] {int.class, int.class, double.class}, duration, cooldown, speed);
        register(in, out, properties);
    }

    private static int setting(String name) throws ReflectiveOperationException { return (Integer) AdapterReflect.field(AdapterReflect.type(CONFIG), name); }

    @Nullable private static Object weather(JsonObject entry, String member, String where) throws ReflectiveOperationException {
        String name = Json.text(entry.get(member));
        if (name == null || !WEATHERS.contains(name.trim().toLowerCase(Locale.ROOT))) { return AdapterJson.fail(where, member + " must be one of " + WEATHERS); }
        return AdapterReflect.field(AdapterReflect.type(WEATHER), name.trim().toUpperCase(Locale.ROOT));
    }

    @Nullable private static Double speed(JsonObject entry, String where) throws ReflectiveOperationException {
        JsonElement value = entry.get("speed");
        if (value == null) { return (Double) AdapterReflect.field(AdapterReflect.type(CONFIG), "defaultProcessItemSpeed"); }
        if (value.isJsonPrimitive() && value.getAsJsonPrimitive().isNumber() && value.getAsDouble() >= 0.0D && value.getAsDouble() < Double.POSITIVE_INFINITY) { return value.getAsDouble(); }
        Json.number(where, "speed", value, false);
        return null;
    }
}
