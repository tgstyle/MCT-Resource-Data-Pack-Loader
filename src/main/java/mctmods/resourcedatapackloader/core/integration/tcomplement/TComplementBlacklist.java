package mctmods.resourcedatapackloader.core.integration.tcomplement;

import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.util.Collections;
import java.util.List;

final class TComplementBlacklist extends TComplementList {
    private static final String BLACKLIST = "knightminer.tcomplement.library.RecipeMatchBlacklist";

    TComplementBlacklist() { super("meltingBlacklist"); }

    @Override public List<Object> inputs(Object entry) throws ReflectiveOperationException {
        return AdapterReflect.type(BLACKLIST).isInstance(entry) ? TComplementValues.stacks(TComplementValues.read(entry, "match")) : Collections.emptyList();
    }

    @Override public List<Object> outputs(Object entry) { return Collections.emptyList(); }

    @Override public void add(JsonObject entry, String where) throws ReflectiveOperationException {
        Json.unknownKeys(entry, where, Collections.singletonList("input"));
        Object match = TComplementValues.match(Json.text(entry.get("input")), 1, where);
        if (match == null) { return; }
        store().add(AdapterReflect.create(AdapterReflect.type(BLACKLIST), match));
    }
}
