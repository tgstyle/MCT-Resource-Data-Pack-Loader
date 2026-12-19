package mctmods.resourcedatapackloader.core.integration.naturesaura;

import mctmods.resourcedatapackloader.ResourceDataPackLoader;
import mctmods.resourcedatapackloader.core.util.ReflectionUtil;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterEntry;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterIngredients;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterIssued;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterJson;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterTarget;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.Ingredient;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.oredict.OreDictionary;

abstract class NaturesAuraMapTarget implements AdapterTarget {
    private static final String API = "de.ellpeck.naturesaura.api.NaturesAuraAPI";
    private final AdapterIssued issued = new AdapterIssued();
    private static final int FIRST_NAME = 0xFFFF;
    private final String machine;
    private final String field;
    private final String type;
    private final List<String> keys;

    NaturesAuraMapTarget(String machine, String field, String type, List<String> keys) {
        this.machine = machine;
        this.field = field;
        this.type = type;
        this.keys = keys;
    }

    NaturesAuraMapTarget(String machine, String field, String type, String... keys) { this(machine, field, type, Collections.unmodifiableList(Arrays.asList(keys))); }

    abstract List<Object> inputsOf(Object recipe) throws ReflectiveOperationException;

    abstract List<Object> outputsOf(Object recipe) throws ReflectiveOperationException;

    @Nullable abstract Object build(JsonObject entry, ResourceLocation id, String where) throws ReflectiveOperationException;

    final List<Object> inputWithCatalyst(Object recipe, String catalyst) throws ReflectiveOperationException {
        List<Object> found = new ArrayList<>();
        found.add(member(recipe, "input"));
        found.addAll(tokens("catalyst", member(recipe, catalyst)));
        return found;
    }

    final Class<?> recipeType() throws ClassNotFoundException { return AdapterReflect.type(type); }

    final Object member(Object recipe, String name) throws ReflectiveOperationException { return AdapterReflect.access(recipeType(), name).get(recipe); }

    final List<Object> tokens(String prefix, Object ingredient) {
        Set<Object> found = new LinkedHashSet<>();
        for (ItemStack stack : ((Ingredient) ingredient).getMatchingStacks()) {
            ResourceLocation name = stack.getItem().getRegistryName();
            if (name == null) { continue; }
            found.add(prefix + ':' + name);
            if (stack.getMetadata() != OreDictionary.WILDCARD_VALUE) { found.add(prefix + ':' + name + ':' + stack.getMetadata()); }
        }
        return new ArrayList<>(found);
    }

    @Nullable final Ingredient[] ingredients(JsonObject entry, String where, int cap) {
        List<String> texts = Json.strings(entry, "input");
        if (texts.isEmpty()) { return AdapterJson.fail(where, "input must list at least one ingredient"); }
        if (texts.size() > cap) { return AdapterJson.fail(where, "input must list at most " + cap + " ingredients"); }
        Ingredient[] found = new Ingredient[texts.size()];
        for (int i = 0; i < found.length; i++) {
            found[i] = AdapterIngredients.ingredient(texts.get(i), where);
            if (found[i] == null) { return null; }
        }
        return found;
    }

    private Map<ResourceLocation, Object> recipes() throws ReflectiveOperationException { return ReflectionUtil.cast(AdapterReflect.field(AdapterReflect.type(API), field)); }

    private ResourceLocation freshId() throws ReflectiveOperationException {
        Map<ResourceLocation, Object> held = recipes();
        int counter = FIRST_NAME;
        ResourceLocation id = ResourceDataPackLoader.rdpl(machine + '_' + Integer.toHexString(counter));
        while (held.containsKey(id)) { id = ResourceDataPackLoader.rdpl(machine + '_' + Integer.toHexString(--counter)); }
        return id;
    }

    @Override public List<Object> entries() throws ReflectiveOperationException {
        List<AdapterEntry> fresh = new ArrayList<>();
        for (Map.Entry<ResourceLocation, Object> each : recipes().entrySet()) { fresh.add(new AdapterEntry(each.getKey(), each.getValue())); }
        return issued.stable(fresh);
    }

    @Override public List<Object> inputs(Object entry) throws ReflectiveOperationException { return inputsOf(((AdapterEntry) entry).values[0]); }

    @Override public List<Object> outputs(Object entry) throws ReflectiveOperationException {
        AdapterEntry held = (AdapterEntry) entry;
        List<Object> found = new ArrayList<>(outputsOf(held.values[0]));
        found.add(held.key.toString());
        return found;
    }

    @Override public int remove(Object entry) throws ReflectiveOperationException {
        recipes().remove((ResourceLocation) ((AdapterEntry) entry).key);
        return 0;
    }

    @Override public void restore(Object entry, int index) throws ReflectiveOperationException {
        AdapterEntry held = (AdapterEntry) entry;
        recipes().put((ResourceLocation) held.key, held.values[0]);
    }

    @Override public void add(JsonObject entry, String where) throws ReflectiveOperationException {
        Json.unknownKeys(entry, where, keys);
        String name = entry.has("name") ? Json.text(entry.get("name")) : "";
        if (name == null) { AdapterJson.fail(where, "name must be text"); return; }
        ResourceLocation id = name.trim().isEmpty() ? freshId() : new ResourceLocation(name.trim());
        Object recipe = build(entry, id, where);
        if (recipe == null) { return; }
        recipes().put(id, recipe);
    }
}
