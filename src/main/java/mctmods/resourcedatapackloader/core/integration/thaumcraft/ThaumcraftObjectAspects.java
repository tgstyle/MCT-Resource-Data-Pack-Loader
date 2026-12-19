package mctmods.resourcedatapackloader.core.integration.thaumcraft;

import mctmods.resourcedatapackloader.core.util.ContentLog;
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
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.Ingredient;
import net.minecraft.util.NonNullList;
import net.minecraftforge.fml.common.registry.ForgeRegistries;

final class ThaumcraftObjectAspects implements AdapterTarget {
    private static final String INTERNALS = "thaumcraft.api.internal.CommonInternals";
    private static final List<String> KEYS = Collections.unmodifiableList(Arrays.asList("object", "strip", "aspects"));
    private final AdapterIssued issued = new AdapterIssued();
    private final Map<Integer, ItemStack> known = new HashMap<>();
    private boolean indexed;

    private static Map<Integer, Object> tags() throws ReflectiveOperationException { return ThaumcraftAspects.internal("objectTags"); }

    private static int idOf(ItemStack stack) throws ReflectiveOperationException { return (Integer) AdapterReflect.invoke(null, AdapterReflect.type(INTERNALS), "generateUniqueItemstackId", stack); }

    private void index() throws ReflectiveOperationException {
        indexed = true;
        for (Item item : ForgeRegistries.ITEMS.getValuesCollection()) {
            NonNullList<ItemStack> stacks = NonNullList.create();
            try { item.getSubItems(CreativeTabs.SEARCH, stacks); }
            catch (RuntimeException ex) { ContentLog.LOGGER.error("Could not list the sub items of {} for Thaumcraft object aspects: {}", item.getRegistryName(), ex.toString()); }
            if (stacks.isEmpty()) { stacks.add(new ItemStack(item)); }
            for (ItemStack stack : stacks) { known.putIfAbsent(idOf(stack), stack.copy()); }
        }
    }

    @Override public List<Object> entries() throws ReflectiveOperationException {
        List<AdapterEntry> fresh = new ArrayList<>();
        for (Map.Entry<Integer, Object> each : tags().entrySet()) { fresh.add(new AdapterEntry(each.getKey(), each.getValue())); }
        return issued.stable(fresh);
    }

    @Override public List<Object> inputs(Object entry) throws ReflectiveOperationException {
        if (!indexed) { index(); }
        ItemStack stack = known.get((Integer) ((AdapterEntry) entry).key);
        return stack == null ? Collections.emptyList() : Collections.singletonList(stack);
    }

    @Override public List<Object> outputs(Object entry) { return Collections.emptyList(); }

    @Override public int remove(Object entry) throws ReflectiveOperationException {
        tags().remove((Integer) ((AdapterEntry) entry).key);
        return 0;
    }

    @Override public void restore(Object entry, int index) throws ReflectiveOperationException {
        AdapterEntry held = (AdapterEntry) entry;
        tags().put((Integer) held.key, held.values[0]);
    }

    @Override public void add(JsonObject entry, String where) throws ReflectiveOperationException {
        Json.unknownKeys(entry, where, KEYS);
        String text = Json.text(entry.get("object"));
        Ingredient object = text == null ? AdapterJson.fail(where, "object must be an item or an ore name") : AdapterIngredients.ingredient(text, where);
        if (object == null) { return; }
        ItemStack[] matching = object.getMatchingStacks();
        if (matching.length == 0) { AdapterJson.fail(where, "object matches no items"); return; }
        for (ItemStack stack : matching) {
            ItemStack single = stack.copy();
            single.setCount(1);
            int id = idOf(single);
            Object merged = ThaumcraftAspects.merged(tags().get(id), entry, where);
            if (merged == null) { return; }
            if (!tags().containsKey(id) && ThaumcraftAspects.blank(merged)) { continue; }
            known.putIfAbsent(id, single);
            tags().put(id, merged);
        }
    }
}
