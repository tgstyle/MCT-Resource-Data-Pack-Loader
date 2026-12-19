package mctmods.resourcedatapackloader.core.integration.silentgems;

import mctmods.resourcedatapackloader.core.integration.mysticalagriculture.StackListTarget;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterJson;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;

final class SilentGemsChaosAltar extends StackListTarget {
    private static final List<String> KEYS = Collections.unmodifiableList(Arrays.asList("input", "output", "cost", "catalyst"));
    private static final String CATALYST = "catalyst:";
    private static final String RECIPE = "net.silentchaos512.gems.api.recipe.altar.RecipeChaosAltar";

    @Override protected Object registry() throws ReflectiveOperationException { return AdapterReflect.field(AdapterReflect.type(RECIPE), "ALL_RECIPES"); }

    @Override public List<Object> inputs(Object entry) throws ReflectiveOperationException {
        List<Object> found = super.inputs(entry);
        Object catalyst = AdapterReflect.call(entry, "getCatalyst");
        ResourceLocation name = catalyst instanceof ItemStack && !((ItemStack) catalyst).isEmpty() ? ((ItemStack) catalyst).getItem().getRegistryName() : null;
        if (name != null) {
            found.add(CATALYST + name);
            found.add(CATALYST + name + ":" + ((ItemStack) catalyst).getMetadata());
        }
        return found;
    }

    @Override public void add(JsonObject entry, String where) throws ReflectiveOperationException {
        Json.unknownKeys(entry, where, KEYS);
        ItemStack output = AdapterJson.item(entry, "output", where);
        Integer cost = AdapterJson.whole(entry, "cost", where, 1, Integer.MAX_VALUE);
        ItemStack catalyst = entry.has("catalyst") ? AdapterJson.item(entry, "catalyst", where) : ItemStack.EMPTY;
        ItemStack[] inputs = matching(entry, where);
        if (output == null || cost == null || catalyst == null || inputs == null) { return; }
        List<Object> live = live();
        for (ItemStack input : inputs) { live.add(AdapterReflect.create(AdapterReflect.type(RECIPE), output.copy(), input.copy(), cost, catalyst.copy())); }
    }
}
