package mctmods.resourcedatapackloader.core.integration.woot;

import mctmods.resourcedatapackloader.core.util.ReflectionUtil;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterEntry;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterIssued;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterJson;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterTarget;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fluids.FluidStack;

final class WootSpawning implements AdapterTarget {
    private static final List<String> KEYS = Collections.unmodifiableList(Arrays.asList("name", "tag", "default", "items", "fluids"));
    private static final WootRecords DEFAULT = new WootRecords();
    private static final String RECIPE = "ipsis.woot.farming.SpawnRecipe";
    private static final int MOST = 6;
    private final AdapterIssued issued = new AdapterIssued();

    private static Map<Object, Object> recipes() throws ReflectiveOperationException { return ReflectionUtil.cast(WootNames.held(WootNames.woot("spawnRecipeRepository"), "recipes")); }

    @Override public List<Object> entries() throws ReflectiveOperationException {
        List<AdapterEntry> fresh = new ArrayList<>();
        for (Map.Entry<Object, Object> each : recipes().entrySet()) { fresh.add(new AdapterEntry(each.getKey(), each.getValue())); }
        List<Object> found = issued.stable(fresh);
        found.addAll(DEFAULT.all());
        return found;
    }

    @Override public List<Object> inputs(Object entry) throws ReflectiveOperationException {
        if (DEFAULT.holds(entry)) { return Collections.emptyList(); }
        AdapterEntry held = (AdapterEntry) entry;
        List<Object> found = new ArrayList<>();
        found.add(String.valueOf(held.key));
        found.addAll(ReflectionUtil.<List<ItemStack>>cast(Objects.requireNonNull(AdapterReflect.call(held.values[0], "getItems"))));
        found.addAll(ReflectionUtil.<List<FluidStack>>cast(Objects.requireNonNull(AdapterReflect.call(held.values[0], "getFluids"))));
        return found;
    }

    @Override public List<Object> outputs(Object entry) { return Collections.emptyList(); }

    @Override public int remove(Object entry) throws ReflectiveOperationException {
        if (DEFAULT.holds(entry)) {
            DEFAULT.revert(entry);
            return 0;
        }
        return recipes().remove(((AdapterEntry) entry).key) == null ? -1 : 0;
    }

    @Override public void restore(Object entry, int index) throws ReflectiveOperationException {
        if (DEFAULT.holds(entry)) { return; }
        AdapterEntry held = (AdapterEntry) entry;
        recipes().put(held.key, held.values[0]);
    }

    @Override public void add(JsonObject entry, String where) throws ReflectiveOperationException {
        Json.unknownKeys(entry, where, KEYS);
        JsonElement flag = entry.get("default");
        if (flag != null && !Json.isBoolean(flag)) {
            AdapterJson.fail(where, "default must be true or false");
            return;
        }
        boolean base = flag != null && flag.getAsBoolean();
        if (base && (entry.has("name") || entry.has("tag"))) {
            AdapterJson.fail(where, "default stands without name and tag");
            return;
        }
        Object name = base ? null : WootNames.mob(entry, where);
        List<String> items = Json.strings(entry, "items");
        List<String> fluids = Json.strings(entry, "fluids");
        if (name == null && !base) { return; }
        if (items.size() > MOST || fluids.size() > MOST) {
            AdapterJson.fail(where, "items and fluids hold at most " + MOST + " entries each");
            return;
        }
        List<Object> ingredients = new ArrayList<>();
        for (String text : items) {
            ItemStack stack = WootNames.firstStack(text, where);
            if (stack == null) { return; }
            ingredients.add(stack);
        }
        for (String text : fluids) {
            FluidStack fluid = WootNames.fluid(text, where);
            if (fluid == null) { return; }
            ingredients.add(fluid);
        }
        Object recipe = base ? defaultRecipe() : AdapterReflect.create(AdapterReflect.type(RECIPE));
        if (base) { keepDefault(recipe); }
        for (Object each : ingredients) { AdapterReflect.call(recipe, "addIngredient", each); }
        if (!base) { recipes().put(name, recipe); }
    }

    private static Object defaultRecipe() throws ReflectiveOperationException { return Objects.requireNonNull(WootNames.held(WootNames.woot("spawnRecipeRepository"), "defaultSpawnRecipe")); }

    private static void keepDefault(Object recipe) throws ReflectiveOperationException {
        List<ItemStack> items = new ArrayList<>(ReflectionUtil.<List<ItemStack>>cast(Objects.requireNonNull(AdapterReflect.call(recipe, "getItems"))));
        List<FluidStack> fluids = new ArrayList<>(ReflectionUtil.<List<FluidStack>>cast(Objects.requireNonNull(AdapterReflect.call(recipe, "getFluids"))));
        DEFAULT.keep("spawning/default", () -> {
            Object held = defaultRecipe();
            List<ItemStack> nowItems = ReflectionUtil.cast(Objects.requireNonNull(AdapterReflect.call(held, "getItems")));
            List<FluidStack> nowFluids = ReflectionUtil.cast(Objects.requireNonNull(AdapterReflect.call(held, "getFluids")));
            nowItems.clear();
            nowItems.addAll(items);
            nowFluids.clear();
            nowFluids.addAll(fluids);
        });
    }
}
