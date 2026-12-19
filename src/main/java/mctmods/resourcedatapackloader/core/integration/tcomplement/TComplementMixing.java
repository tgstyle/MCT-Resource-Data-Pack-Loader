package mctmods.resourcedatapackloader.core.integration.tcomplement;

import mctmods.resourcedatapackloader.core.util.ReflectionUtil;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterJson;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterTokens;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fluids.FluidStack;

final class TComplementMixing extends TComplementList {
    private static final Set<Object> OWN = Collections.newSetFromMap(new IdentityHashMap<>());
    private static final String MIX = "knightminer.tcomplement.library.steelworks.MixRecipe";
    private static final String ADDITIVE = "knightminer.tcomplement.library.steelworks.MixAdditive";
    private static final String MATCHES = "slimeknights.mantle.util.RecipeMatchRegistry";
    private static final List<String> ADDITIVES = Collections.unmodifiableList(Arrays.asList("oxidizer", "reducer", "purifier"));
    private static final List<String> KEYS = Collections.unmodifiableList(Arrays.asList("input", "input_amount", "output", "output_amount", "temperature", "time", "oxidizer", "oxidizer_chance", "reducer", "reducer_chance", "purifier", "purifier_chance"));

    TComplementMixing() { super("mixRegistry"); }

    @Override public List<Object> inputs(Object entry) throws ReflectiveOperationException {
        List<Object> found = new ArrayList<>();
        found.add(AdapterReflect.call(entry, "getInput"));
        if (!AdapterReflect.type(MIX).isInstance(entry)) { return found; }
        for (Object additive : AdapterReflect.type(ADDITIVE).getEnumConstants()) {
            String role = ((Enum<?>) additive).name().toLowerCase(Locale.ROOT);
            for (Object stack : ReflectionUtil.<List<Object>>cast(Objects.requireNonNull(AdapterReflect.call(entry, "getAdditives", additive)))) {
                found.add(stack);
                found.addAll(AdapterTokens.stack(role, (ItemStack) stack));
            }
        }
        return found;
    }

    @Override public List<Object> outputs(Object entry) throws ReflectiveOperationException { return AdapterReflect.single(entry, "getOutput"); }

    private static Map<Object, Object> additives(JsonObject entry, String where) throws ReflectiveOperationException {
        Map<Object, Object> found = new LinkedHashMap<>();
        for (String name : ADDITIVES) {
            if (!entry.has(name)) { continue; }
            Integer chance = AdapterJson.wholeOr(entry, name + "_chance", where, 0, 100, 0);
            Object match = chance == null ? null : TComplementValues.match(Json.text(entry.get(name)), chance, where);
            if (match == null) { return Collections.emptyMap(); }
            found.put(AdapterReflect.field(AdapterReflect.type(ADDITIVE), name.toUpperCase(Locale.ROOT)), match);
        }
        if (found.isEmpty()) { AdapterJson.fail(where, "a mix needs at least one of oxidizer, reducer or purifier"); }
        return found;
    }

    @Override public void add(JsonObject entry, String where) throws ReflectiveOperationException {
        Json.unknownKeys(entry, where, KEYS);
        FluidStack input = AdapterJson.fluidAmount(entry, "input", "input_amount", where);
        FluidStack output = AdapterJson.fluidAmount(entry, "output", "output_amount", where);
        if (input == null || output == null) { return; }
        Integer temperature = TComplementValues.temperature(entry, where, Math.max(input.getFluid().getTemperature(), output.getFluid().getTemperature()));
        Map<Object, Object> additives = additives(entry, where);
        if (temperature == null || additives.isEmpty()) { return; }
        Object recipe = AdapterReflect.create(AdapterReflect.type(MIX), input, output, temperature);
        for (Map.Entry<Object, Object> each : additives.entrySet()) { AdapterReflect.call(recipe, "addAdditive", each.getKey(), each.getValue()); }
        store().add(recipe);
        OWN.add(recipe);
    }

    @Override public int remove(Object entry) throws ReflectiveOperationException {
        int index = super.remove(entry);
        if (index >= 0) { pool(entry, false); }
        return index;
    }

    @Override public void restore(Object entry, int index) throws ReflectiveOperationException {
        super.restore(entry, index);
        pool(entry, true);
    }

    private static void pool(Object entry, boolean register) throws ReflectiveOperationException {
        if (!OWN.contains(entry) || !AdapterReflect.type(MIX).isInstance(entry)) { return; }
        Map<?, ?> own = (Map<?, ?>) TComplementValues.read(entry, "additives");
        Map<?, ?> shared = (Map<?, ?>) AdapterReflect.field(AdapterReflect.type(TComplementValues.REGISTRY), "mixAdditives");
        if (own == null || shared == null) { return; }
        for (Map.Entry<?, ?> each : own.entrySet()) {
            Collection<Object> mine = matches(each.getValue());
            Collection<Object> pooled = matches(shared.get(each.getKey()));
            if (register) { pooled.addAll(mine); } else { pooled.removeAll(new ArrayList<>(mine)); }
        }
    }

    private static Collection<Object> matches(Object registry) throws ReflectiveOperationException { return ReflectionUtil.cast(AdapterReflect.access(AdapterReflect.type(MATCHES), "items").get(registry)); }
}
