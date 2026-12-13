package mctmods.resourcedatapackloader.core.integration.ic2classic;

import mctmods.resourcedatapackloader.core.util.ReflectionUtil;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterEntry;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterIssued;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterJson;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterTarget;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Tuple;
import net.minecraftforge.oredict.OreDictionary;

final class Ic2ClassicCanner implements AdapterTarget {
    private static final String REGISTRY = "ic2.core.block.machine.recipes.managers.CanningMachineRegistry";
    private static final String RECIPES = "ic2.api.recipe.Recipes";
    private static final List<String> KEYS = Collections.unmodifiableList(Arrays.asList("container", "input", "output", "amount"));
    private final AdapterIssued issued = new AdapterIssued();

    private static Map<Object, List<Object>> canning(Object registry) throws ReflectiveOperationException { return ReflectionUtil.cast(AdapterReflect.access(AdapterReflect.type(REGISTRY), "canning").get(registry)); }

    private static void clearVisible(Object registry) throws ReflectiveOperationException {
        Map<?, ?> visible = ReflectionUtil.cast(AdapterReflect.access(AdapterReflect.type(REGISTRY), "canningVisible").get(registry));
        visible.clear();
    }

    @Override public List<Object> entries() throws ReflectiveOperationException {
        List<AdapterEntry> fresh = new ArrayList<>();
        for (Map.Entry<Object, List<Object>> container : canning(Ic2ClassicNativeAdapter.registry()).entrySet()) {
            for (Object tuple : container.getValue()) { fresh.add(new AdapterEntry(tuple, container.getKey())); }
        }
        return issued.stable(fresh);
    }

    @Override public List<Object> inputs(Object entry) throws ReflectiveOperationException {
        AdapterEntry held = (AdapterEntry) entry;
        List<Object> found = new ArrayList<>();
        found.add(AdapterReflect.call(held.values[0], "toStack"));
        List<Object> options = ReflectionUtil.cast(Objects.requireNonNull(AdapterReflect.call(((Tuple<?, ?>) held.key).getFirst(), "getInputs")));
        found.addAll(options);
        return found;
    }

    @Override public List<Object> outputs(Object entry) {
        return Collections.singletonList(((Tuple<?, ?>) ((AdapterEntry) entry).key).getSecond());
    }

    @Override public int remove(Object entry) throws ReflectiveOperationException {
        AdapterEntry held = (AdapterEntry) entry;
        Object registry = Ic2ClassicNativeAdapter.registry();
        Map<Object, List<Object>> map = canning(registry);
        List<Object> list = map.get(held.values[0]);
        int index = list == null ? -1 : list.indexOf(held.key);
        if (index < 0) { return -1; }
        list.remove(index);
        if (list.isEmpty()) { map.remove(held.values[0]); }
        clearVisible(registry);
        return index;
    }

    @Override public void restore(Object entry, int index) throws ReflectiveOperationException {
        AdapterEntry held = (AdapterEntry) entry;
        Object registry = Ic2ClassicNativeAdapter.registry();
        List<Object> list = canning(registry).computeIfAbsent(held.values[0], key -> new ArrayList<>());
        list.add(Math.min(index, list.size()), held.key);
        clearVisible(registry);
    }

    @Override public void add(JsonObject entry, String where) throws ReflectiveOperationException {
        Json.unknownKeys(entry, where, KEYS);
        ItemStack container = AdapterJson.item(entry, "container", where);
        ItemStack output = AdapterJson.item(entry, "output", where);
        Object input = input(entry, where);
        if (container == null || output == null || input == null) { return; }
        AdapterReflect.call(Ic2ClassicNativeAdapter.registry(), "registerCannerItem", container, input, output);
    }

    @Nullable private static Object input(JsonObject entry, String where) throws ReflectiveOperationException {
        String text = Json.text(entry.get("input"));
        if (text == null || text.trim().isEmpty()) { return AdapterJson.fail(where, "input must be an item or an ore name"); }
        String trimmed = text.trim();
        Object factory = AdapterReflect.field(AdapterReflect.type(RECIPES), "inputFactory");
        if (factory == null) { throw new IllegalStateException("the IC2 recipe input factory is not built yet"); }
        if (trimmed.startsWith("#")) {
            String ore = trimmed.substring(1);
            if (OreDictionary.getOres(ore, false).isEmpty()) { return AdapterJson.fail(where, "ore name " + ore + " has no items"); }
            Integer amount = AdapterJson.wholeOr(entry, "amount", where, 1, 64, 1);
            return amount == null ? null : AdapterReflect.call(factory, "forOreDict", ore, amount);
        }
        ItemStack stack = AdapterJson.itemText(trimmed, where);
        if (stack == null) { return null; }
        Integer amount = AdapterJson.wholeOr(entry, "amount", where, 1, 64, stack.getCount());
        return amount == null ? null : AdapterReflect.call(factory, "forStack", stack, amount);
    }
}
