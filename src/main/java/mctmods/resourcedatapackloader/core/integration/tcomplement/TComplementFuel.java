package mctmods.resourcedatapackloader.core.integration.tcomplement;

import mctmods.resourcedatapackloader.core.util.bridge.AdapterJson;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

final class TComplementFuel extends TComplementList {
    private static final String FUEL = "knightminer.tcomplement.library.steelworks.HighOvenFuel";
    private static final List<String> KEYS = Collections.unmodifiableList(Arrays.asList("input", "time", "rate"));

    TComplementFuel() { super("highOvenFuels"); }

    @Override public List<Object> inputs(Object entry) throws ReflectiveOperationException { return new ArrayList<>((List<?>) AdapterReflect.call(entry, "getFuels")); }

    @Override public List<Object> outputs(Object entry) { return Collections.emptyList(); }

    @Override public void add(JsonObject entry, String where) throws ReflectiveOperationException {
        Json.unknownKeys(entry, where, KEYS);
        Integer time = AdapterJson.wholeOr(entry, "time", where, 1, Integer.MAX_VALUE, 1);
        Integer rate = AdapterJson.wholeOr(entry, "rate", where, 1, Integer.MAX_VALUE, 1);
        if (time == null || rate == null) { return; }
        Object match = TComplementValues.match(Json.text(entry.get("input")), 1, where);
        if (match == null) { return; }
        store().add(AdapterReflect.create(AdapterReflect.type(FUEL), match, time, rate));
    }
}
