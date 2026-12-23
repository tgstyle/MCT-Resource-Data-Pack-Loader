package mctmods.resourcedatapackloader.common.recipes;

import mctmods.resourcedatapackloader.common.recipes.bridge.BridgeLedger;
import mctmods.resourcedatapackloader.common.recipes.bridge.BridgeMatch;
import mctmods.resourcedatapackloader.common.recipes.bridge.BridgePath;
import mctmods.resourcedatapackloader.common.recipes.bridge.BridgeStore;
import mctmods.resourcedatapackloader.common.recipes.bridge.RecipeBridge;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.Summary;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;

public final class BridgeRewrites {
    private static final String MAP = "map";

    private BridgeRewrites() {}

    public static boolean any(RecipeBridge bridge) { return !jobs(bridge).isEmpty(); }

    public static int apply(RecipeBridge bridge, BridgeStore store, BridgeLedger ledger) {
        List<RecipeRewrites.Rewrite> jobs = jobs(bridge);
        if (jobs.isEmpty()) { return 0; }
        Map<Object, Object> keys = new IdentityHashMap<>();
        if (MAP.equals(store.kind())) {
            for (Map.Entry<?, ?> each : ((Map<?, ?>) store.raw()).entrySet()) { keys.put(each.getValue(), each.getKey()); }
        }
        int changed = 0;
        for (Object entry : store.entries()) {
            if (entry == null) { continue; }
            for (RecipeRewrites.Rewrite job : jobs) {
                if (BridgeMatch.matches(bridge, entry, job.scope)) { changed += edit(job, entry, keys.get(entry), ledger); }
            }
        }
        if (changed > 0) { Summary.info("recipes.rewritten.bridge." + bridge.id(), "Edited " + changed + " value(s) in the recipes of bridge " + bridge.id()); }
        return changed;
    }

    private static List<RecipeRewrites.Rewrite> jobs(RecipeBridge bridge) {
        List<RecipeRewrites.Rewrite> found = new ArrayList<>();
        for (RecipeRewrites.Rewrite file : RecipeRewrites.bridged()) {
            if (!file.scope.selectsType(bridge.id())) { continue; }
            if (file.wholesale()) { ContentLog.LOGGER.errorOnce("Recipe rewrite file {} names the machine recipes of {}, which only edit reaches, ignoring its template or script", file.key, bridge.id()); }
            if (!file.edits.isEmpty()) { found.add(file); }
        }
        return found;
    }

    private static int edit(RecipeRewrites.Rewrite job, Object entry, @Nullable Object key, BridgeLedger ledger) {
        int changed = 0;
        for (RecipeRewrites.Edit edit : job.edits) {
            for (BridgePath.Slot slot : BridgeMatch.slots(entry, Collections.singletonList(edit.path))) {
                if (key != null && slot.holder() == key) { continue; }
                Object before = slot.get();
                if (before == null || before == BridgePath.MISSING) { continue; }
                Object after = changed(edit, before);
                if (after == null) {
                    ContentLog.LOGGER.errorOnce("Recipe rewrite file {}: the edit of {} cannot change a {} in a machine recipe, leaving it alone", job.key, edit.path, before.getClass().getSimpleName());
                    continue;
                }
                if (!same(before, after) && slot.set(after)) {
                    ledger.record(new BridgeLedger.Swapped(slot, before, entry, null, null));
                    changed++;
                }
            }
        }
        return changed;
    }

    private static boolean same(Object before, Object after) {
        if (before instanceof ItemStack) { return after instanceof ItemStack && ((ItemStack) before).getCount() == ((ItemStack) after).getCount(); }
        return before.equals(after);
    }

    @Nullable private static Object changed(RecipeRewrites.Edit edit, Object before) {
        if ("multiply".equals(edit.op)) { return multiplied(edit, before); }
        JsonElement value = edit.value;
        if (!value.isJsonPrimitive()) { return null; }
        JsonPrimitive primitive = value.getAsJsonPrimitive();
        if (before instanceof Boolean) { return primitive.isBoolean() ? (Object) primitive.getAsBoolean() : null; }
        if (before instanceof String) { return primitive.isString() ? primitive.getAsString() : null; }
        return before instanceof Number && primitive.isNumber() ? number(primitive, (Number) before) : null;
    }

    @Nullable private static Object multiplied(RecipeRewrites.Edit edit, Object before) {
        if (before instanceof ItemStack) {
            ItemStack stack = (ItemStack) before;
            if (stack.isEmpty()) { return null; }
            ItemStack copy = stack.copy();
            copy.setCount(Math.max(1, RecipeRewrites.multiplied(new JsonPrimitive(stack.getCount()), edit.by, edit.round).getAsInt()));
            return copy;
        }
        return before instanceof Number ? number(RecipeRewrites.multiplied(new JsonPrimitive((Number) before), edit.by, edit.round), (Number) before) : null;
    }

    @Nullable private static Object number(JsonPrimitive value, Number like) {
        double number = value.getAsDouble();
        if (like instanceof Double) { return number; }
        if (like instanceof Float) { return (float) number; }
        if (number != Math.rint(number)) { return null; }
        long whole = (long) number;
        if (like instanceof Long) { return whole; }
        if (like instanceof Integer) { return whole < Integer.MIN_VALUE || whole > Integer.MAX_VALUE ? null : (Object) (int) whole; }
        if (like instanceof Short) { return whole < Short.MIN_VALUE || whole > Short.MAX_VALUE ? null : (Object) (short) whole; }
        if (like instanceof Byte) { return whole < Byte.MIN_VALUE || whole > Byte.MAX_VALUE ? null : (Object) (byte) whole; }
        return null;
    }
}
