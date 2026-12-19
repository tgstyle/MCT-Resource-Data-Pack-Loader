package mctmods.resourcedatapackloader.core.integration.woot;

import mctmods.resourcedatapackloader.core.util.ReflectionUtil;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterJson;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterTarget;
import mctmods.resourcedatapackloader.core.util.bridge.TableLists;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import net.minecraft.item.ItemStack;

final class WootDrops implements AdapterTarget {
    private static final List<String> KEYS = Collections.unmodifiableList(Arrays.asList("name", "tag", "output", "chance", "size"));

    private static Object repository() throws ReflectiveOperationException { return WootNames.woot("customDropsRepository"); }

    private static List<Object> drops() throws ReflectiveOperationException { return ReflectionUtil.cast(WootNames.held(repository(), "drops")); }

    @Override public List<Object> entries() throws ReflectiveOperationException { return new ArrayList<>(drops()); }

    @Override public List<Object> inputs(Object entry) throws ReflectiveOperationException { return Collections.singletonList(String.valueOf(WootNames.held(entry, "wootMobName"))); }

    @Override public List<Object> outputs(Object entry) throws ReflectiveOperationException { return Collections.singletonList(WootNames.held(entry, "itemStack")); }

    @Override public int remove(Object entry) throws ReflectiveOperationException {
        int index = drops().indexOf(entry);
        if (index < 0) { return -1; }
        drops().remove(index);
        return index;
    }

    @Override public void restore(Object entry, int index) throws ReflectiveOperationException { TableLists.restore(drops(), entry, index); }

    @Override public void add(JsonObject entry, String where) throws ReflectiveOperationException {
        Json.unknownKeys(entry, where, KEYS);
        Object name = WootNames.mob(entry, where);
        ItemStack output = AdapterJson.item(entry, "output", where);
        List<Integer> chance = WootNames.ints(entry, "chance", where);
        List<Integer> size = WootNames.ints(entry, "size", where);
        if (name == null || output == null || chance == null || size == null) { return; }
        AdapterReflect.call(repository(), "addDrop", name, output, chance, size);
    }
}
