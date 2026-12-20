package mctmods.resourcedatapackloader.core.integration.foregoing;

import mctmods.resourcedatapackloader.core.util.ReflectionUtil;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterJson;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;
import mctmods.resourcedatapackloader.core.util.bridge.ListTarget;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.common.base.Predicate;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.JsonToNBT;
import net.minecraft.nbt.NBTException;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTUtil;

final class ForegoingReactor extends ListTarget {
    private static final List<String> KEYS = Collections.unmodifiableList(Arrays.asList("input", "nbt"));
    private final String type;
    private final String listField;

    ForegoingReactor(String type, String listField) {
        this.type = type;
        this.listField = listField;
    }

    @Override protected List<Object> live() throws ReflectiveOperationException {
        List<Object> list = ReflectionUtil.cast(AdapterReflect.field(AdapterReflect.type(type), listField));
        if (list == null) { throw new IllegalStateException("the Industrial Foregoing reactor entries are not loaded yet"); }
        return list;
    }

    @Override public List<Object> inputs(Object entry) throws ReflectiveOperationException { return AdapterReflect.single(entry, "getStack"); }

    @Override public List<Object> outputs(Object entry) { return Collections.emptyList(); }

    @Override public void add(JsonObject entry, String where) throws ReflectiveOperationException {
        Json.unknownKeys(entry, where, KEYS);
        ItemStack stack = AdapterJson.item(entry, "input", where);
        if (stack == null) { return; }
        Class<?> entryType = AdapterReflect.type(type);
        if (!entry.has("nbt")) {
            live().add(AdapterReflect.create(entryType, stack));
            return;
        }
        NBTTagCompound required = required(entry.get("nbt"), where);
        if (required != null) { live().add(AdapterReflect.create(entryType, stack, new Contains(required))); }
    }

    @Nullable private static NBTTagCompound required(JsonElement element, String where) {
        String text = element.isJsonObject() ? element.toString() : Json.text(element);
        if (text == null) { return AdapterJson.fail(where, "nbt must be a compound"); }
        try { return JsonToNBT.getTagFromJson(text); }
        catch (NBTException ex) { return AdapterJson.fail(where, "nbt is not a valid compound: " + ex.getMessage()); }
    }

    private static final class Contains implements Predicate<NBTTagCompound> {
        private final NBTTagCompound required;

        private Contains(NBTTagCompound required) { this.required = required; }

        @Override public boolean apply(@Nullable NBTTagCompound tag) { return tag != null && NBTUtil.areNBTEquals(required, tag, true); }
    }
}
