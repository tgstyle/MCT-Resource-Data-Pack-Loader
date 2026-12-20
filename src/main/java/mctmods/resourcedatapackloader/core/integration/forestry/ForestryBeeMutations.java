package mctmods.resourcedatapackloader.core.integration.forestry;

import mctmods.resourcedatapackloader.core.util.ReflectionUtil;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterJson;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;
import mctmods.resourcedatapackloader.core.util.bridge.ListTarget;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

final class ForestryBeeMutations extends ListTarget {
    private static final String MUTATION = "forestry.apiculture.genetics.BeeMutation";
    private static final int PERCENT = 100;

    @Override protected List<Object> live() throws ReflectiveOperationException { return ReflectionUtil.cast(AdapterReflect.call(ForestryBees.root(), "getMutations", false)); }

    @Override public List<Object> inputs(Object entry) throws ReflectiveOperationException {
        return Arrays.asList(ForestryBees.uid(AdapterReflect.call(entry, "getAllele0")), ForestryBees.uid(AdapterReflect.call(entry, "getAllele1")));
    }

    @Override public List<Object> outputs(Object entry) throws ReflectiveOperationException {
        Object[] template = (Object[]) Objects.requireNonNull(AdapterReflect.call(entry, "getTemplate"));
        return Collections.singletonList(ForestryBees.uid(Objects.requireNonNull(template[0])));
    }

    @Override public void add(JsonObject entry, String where) throws ReflectiveOperationException {
        Json.unknownKeys(entry, where, ForestryMutationConditions.KEYS);
        Object output = ForestryBees.species(entry, "output", where);
        Object first = ForestryBees.species(entry, "first", where);
        Object second = ForestryBees.species(entry, "second", where);
        JsonElement chanceValue = entry.get("chance");
        Float chance = chanceValue == null ? AdapterJson.<Float>fail(where, "chance must be a number above 0 and up to 1") : Json.within(where, "chance", chanceValue, false, Float.MIN_VALUE, 1.0F);
        if (output == null || first == null || second == null || chance == null) { return; }
        Object template = AdapterReflect.call(ForestryBees.root(), "getTemplate", output);
        Object mutation = AdapterReflect.create(AdapterReflect.type(MUTATION), first, second, template, Math.round(PERCENT * chance));
        String problem = ForestryMutationConditions.apply(entry, mutation);
        if (problem == null) { live().add(mutation); }
        else { AdapterJson.fail(where, problem); }
    }
}
