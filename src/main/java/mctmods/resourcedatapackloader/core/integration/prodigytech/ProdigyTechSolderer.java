package mctmods.resourcedatapackloader.core.integration.prodigytech;

import mctmods.resourcedatapackloader.core.util.ReflectionUtil;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterJson;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterTokens;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import net.minecraft.item.ItemStack;

final class ProdigyTechSolderer extends ProdigyTechListTarget {
    private static final String ADDITIVE = "additive";
    private static final String NO_ADDITIVE = "no_additive";
    private static final String MANAGER = ProdigyTechItemMap.PACKAGE + "SoldererManager";
    private static final List<String> KEYS = Collections.unmodifiableList(Arrays.asList("pattern", "input", "output", "gold", "time"));

    @Override protected List<Object> live() throws ReflectiveOperationException { return ReflectionUtil.cast(Objects.requireNonNull(AdapterReflect.field(AdapterReflect.type(MANAGER), "RECIPES"))); }

    @Override public List<Object> inputs(Object entry) throws ReflectiveOperationException {
        List<Object> found = new ArrayList<>();
        found.add(AdapterReflect.call(entry, "getPattern"));
        if (Boolean.TRUE.equals(AdapterReflect.call(entry, "requiresAdditive"))) {
            Object additive = AdapterReflect.call(entry, "getAdditive");
            found.add(additive);
            found.addAll(AdapterTokens.stack(ADDITIVE, (ItemStack) additive));
        }
        else { found.add(NO_ADDITIVE); }
        return found;
    }

    @Override public void add(JsonObject entry, String where) throws ReflectiveOperationException {
        Json.unknownKeys(entry, where, KEYS);
        List<ItemStack> patterns = ProdigyTechIngredients.stacks(entry, "pattern", where);
        List<ItemStack> additives = entry.has("input") ? ProdigyTechIngredients.stacks(entry, "input", where) : Collections.singletonList(ItemStack.EMPTY);
        ItemStack output = AdapterJson.item(entry, "output", where);
        Integer gold = AdapterJson.whole(entry, "gold", where, 1, ProdigyTechItemMap.config("soldererMaxGold"));
        Integer time = AdapterJson.wholeOr(entry, "time", where, 1, Integer.MAX_VALUE, ProdigyTechItemMap.config("soldererProcessTime"));
        if (patterns == null || additives == null || output == null || gold == null || time == null) { return; }
        Class<?> type = AdapterReflect.type(MANAGER + "$SoldererRecipe");
        List<Object> list = live();
        for (ItemStack pattern : patterns) {
            for (ItemStack additive : additives) { list.add(AdapterReflect.create(type, pattern.copy(), additive.copy(), output.copy(), gold, time)); }
        }
    }
}
