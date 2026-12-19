package mctmods.resourcedatapackloader.core.integration.roots;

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
import net.minecraft.block.state.IBlockState;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;

final class RootsMoss implements AdapterTarget {
    private static final String CONFIG = "epicsquid.roots.config.MossConfig";
    private static final List<String> KEYS = Collections.unmodifiableList(Arrays.asList("input", "output"));
    private final AdapterIssued issued = new AdapterIssued();

    private static Map<ItemStack, ItemStack> map() throws ReflectiveOperationException { return ReflectionUtil.cast(Objects.requireNonNull(AdapterReflect.invoke(null, AdapterReflect.type(CONFIG), "getMossyCobblestones"))); }

    private static void rebuild() throws ReflectiveOperationException {
        Class<?> type = AdapterReflect.type(CONFIG);
        Map<Object, Object> blocks = ReflectionUtil.cast(Objects.requireNonNull(AdapterReflect.field(type, "mossyBlocks")));
        Map<Object, Object> states = ReflectionUtil.cast(Objects.requireNonNull(AdapterReflect.field(type, "mossyStates")));
        blocks.clear();
        states.clear();
        for (Map.Entry<ItemStack, ItemStack> pair : map().entrySet()) {
            ItemStack in = pair.getKey();
            ItemStack out = pair.getValue();
            if (!(in.getItem() instanceof ItemBlock) || !(out.getItem() instanceof ItemBlock)) { continue; }
            ItemBlock blockIn = (ItemBlock) in.getItem();
            ItemBlock blockOut = (ItemBlock) out.getItem();
            if (in.getMetadata() == 0 && out.getMetadata() == 0) { blocks.put(blockIn.getBlock(), blockOut.getBlock()); }
            else { states.put(state(blockIn, in), state(blockOut, out)); }
        }
    }

    @SuppressWarnings("deprecation") private static IBlockState state(ItemBlock item, ItemStack stack) { return item.getBlock().getStateFromMeta(stack.getMetadata()); }

    @Override public List<Object> entries() throws ReflectiveOperationException {
        List<AdapterEntry> fresh = new ArrayList<>();
        for (Map.Entry<ItemStack, ItemStack> pair : map().entrySet()) { fresh.add(new AdapterEntry(pair.getKey(), pair.getValue())); }
        return issued.stable(fresh);
    }

    @Override public List<Object> inputs(Object entry) { return AdapterEntry.keyList(entry); }

    @Override public List<Object> outputs(Object entry) { return AdapterEntry.valueList(entry); }

    @Override public int remove(Object entry) throws ReflectiveOperationException {
        AdapterEntry pair = (AdapterEntry) entry;
        if (!map().remove((ItemStack) pair.key, (ItemStack) pair.values[0])) { return -1; }
        rebuild();
        return 0;
    }

    @Override public void restore(Object entry, int index) throws ReflectiveOperationException {
        AdapterEntry pair = (AdapterEntry) entry;
        map().put((ItemStack) pair.key, (ItemStack) pair.values[0]);
        rebuild();
    }

    @Override public void add(JsonObject entry, String where) throws ReflectiveOperationException {
        Json.unknownKeys(entry, where, KEYS);
        ItemStack input = AdapterJson.item(entry, "input", where);
        ItemStack output = AdapterJson.item(entry, "output", where);
        if (input == null || output == null) { return; }
        if (!(input.getItem() instanceof ItemBlock) || !(output.getItem() instanceof ItemBlock)) { AdapterJson.fail(where, "input and output must be block items"); return; }
        map().put(input.copy(), output.copy());
        rebuild();
    }
}
