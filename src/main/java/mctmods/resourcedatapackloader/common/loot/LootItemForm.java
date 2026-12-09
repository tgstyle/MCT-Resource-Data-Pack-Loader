package mctmods.resourcedatapackloader.common.loot;

import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.JsonToNBT;
import net.minecraft.nbt.NBTException;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTUtil;
import net.minecraft.util.JsonUtils;
import net.minecraft.util.ResourceLocation;

public final class LootItemForm {
    private static final String ID = "id";
    private static final String ENCHANTED = "enchanted";
    private static final String DAMAGED = "damaged";
    private static final String NBT = "nbt";
    private static final String COMPONENT = "component";
    private static final String ALL_OF = "allOf";
    private static final String ANY_OF = "anyOf";
    private static final String NOT = "not";
    private static final List<String> KEYS = Collections.unmodifiableList(Arrays.asList(ID, ENCHANTED, DAMAGED, NBT, COMPONENT, ALL_OF, ANY_OF, NOT));
    private final String source;
    @Nullable private String id;
    @Nullable private Boolean enchanted;
    @Nullable private Boolean damaged;
    @Nullable private NBTTagCompound nbt;
    @Nullable private List<LootItemForm> allOf;
    @Nullable private List<LootItemForm> anyOf;
    @Nullable private LootItemForm not;

    private LootItemForm(String source) { this.source = source; }

    @Nullable public static LootItemForm read(JsonElement element, ResourceLocation file) {
        if (element.isJsonObject()) { return readObject(element.getAsJsonObject(), file); }
        String text = Json.text(element);
        if (text == null || text.trim().isEmpty()) {
            ContentLog.LOGGER.error("Loot removal {} has an items entry {} that is neither an item name nor an object, ignoring it", file, element);
            return null;
        }
        LootItemForm form = new LootItemForm(element.toString());
        form.id = new ResourceLocation(text.trim()).toString();
        return form;
    }

    @Nullable private static LootItemForm readObject(JsonObject json, ResourceLocation file) {
        Json.unknownKeys(json, "an items entry", KEYS);
        LootItemForm form = new LootItemForm(json.toString());
        if (json.has(ID)) { form.id = new ResourceLocation(Json.text(json, ID, "")).toString(); }
        if (!readFlags(json, form, file) || !readNbt(json, form, file) || !readNested(json, form, file)) { return null; }
        if (form.id == null && form.enchanted == null && form.damaged == null && form.nbt == null && form.allOf == null && form.anyOf == null && form.not == null) {
            ContentLog.LOGGER.error("Loot removal {} has an items entry {} that tests nothing, ignoring it", file, json);
            return null;
        }
        return form;
    }

    private static boolean readFlags(JsonObject json, LootItemForm form, ResourceLocation file) {
        for (String key : Arrays.asList(ENCHANTED, DAMAGED)) {
            if (json.has(key) && !(JsonUtils.isJsonPrimitive(json, key) && json.getAsJsonPrimitive(key).isBoolean())) {
                ContentLog.LOGGER.error("Loot removal {} gives '{}' in {} that is not true or false, ignoring the entry", file, key, json);
                return false;
            }
        }
        if (json.has(ENCHANTED)) { form.enchanted = json.get(ENCHANTED).getAsBoolean(); }
        if (json.has(DAMAGED)) { form.damaged = json.get(DAMAGED).getAsBoolean(); }
        return true;
    }

    private static boolean readNbt(JsonObject json, LootItemForm form, ResourceLocation file) {
        if (json.has(NBT) && json.has(COMPONENT)) {
            ContentLog.LOGGER.error("Loot removal {} sets both nbt and component in {}, ignoring the entry", file, json);
            return false;
        }
        String key = json.has(NBT) ? NBT : COMPONENT;
        if (!json.has(key)) { return true; }
        JsonElement value = json.get(key);
        String text = value.isJsonObject() ? value.toString() : Json.text(value);
        if (text == null) {
            ContentLog.LOGGER.error("Loot removal {} gives '{}' in {} that is neither an object nor a string, ignoring the entry", file, key, json);
            return false;
        }
        try {
            form.nbt = JsonToNBT.getTagFromJson(text);
            return true;
        }
        catch (NBTException ex) {
            ContentLog.LOGGER.error("Loot removal {} gives '{}' in {} that is not valid nbt ({}), ignoring the entry", file, key, json, ex.getMessage());
            return false;
        }
    }

    private static boolean readNested(JsonObject json, LootItemForm form, ResourceLocation file) {
        if (json.has(ALL_OF)) {
            form.allOf = readList(json, ALL_OF, file);
            if (form.allOf == null) { return false; }
        }
        if (json.has(ANY_OF)) {
            form.anyOf = readList(json, ANY_OF, file);
            if (form.anyOf == null) { return false; }
        }
        if (json.has(NOT)) {
            form.not = read(json.get(NOT), file);
            return form.not != null;
        }
        return true;
    }

    @Nullable private static List<LootItemForm> readList(JsonObject json, String key, ResourceLocation file) {
        if (!JsonUtils.isJsonArray(json, key) || json.getAsJsonArray(key).size() == 0) {
            ContentLog.LOGGER.error("Loot removal {} gives '{}' in {} that is not a list with entries, ignoring the entry", file, key, json);
            return null;
        }
        List<LootItemForm> forms = new ArrayList<>();
        for (JsonElement element : json.getAsJsonArray(key)) {
            LootItemForm form = read(element, file);
            if (form == null) { return null; }
            forms.add(form);
        }
        return forms;
    }

    public boolean needsStack() {
        if (enchanted != null || damaged != null || nbt != null || not != null && not.needsStack()) { return true; }
        return anyNeedsStack(allOf) || anyNeedsStack(anyOf);
    }

    private static boolean anyNeedsStack(@Nullable List<LootItemForm> forms) {
        if (forms == null) { return false; }
        for (LootItemForm form : forms) {
            if (form.needsStack()) { return true; }
        }
        return false;
    }

    public boolean matchesId(String itemId) { return test(itemId, ItemStack.EMPTY); }

    public boolean matches(ItemStack stack) {
        ResourceLocation name = stack.getItem().getRegistryName();
        return test(name == null ? "" : name.toString(), stack);
    }

    private boolean test(String itemId, ItemStack stack) {
        if (id != null && !id.equals(itemId)) { return false; }
        if (enchanted != null && enchanted != stack.isItemEnchanted()) { return false; }
        if (damaged != null && damaged != stack.isItemDamaged()) { return false; }
        if (nbt != null && !hasNbt(nbt, stack)) { return false; }
        if (allOf != null) {
            for (LootItemForm form : allOf) {
                if (!form.test(itemId, stack)) { return false; }
            }
        }
        if (anyOf != null && !anyMatch(anyOf, itemId, stack)) { return false; }
        return not == null || !not.test(itemId, stack);
    }

    private static boolean anyMatch(List<LootItemForm> forms, String itemId, ItemStack stack) {
        for (LootItemForm form : forms) {
            if (form.test(itemId, stack)) { return true; }
        }
        return false;
    }

    private static boolean hasNbt(NBTTagCompound wanted, ItemStack stack) {
        NBTTagCompound have = stack.getTagCompound();
        return have != null && NBTUtil.areNBTEquals(wanted, have, true);
    }

    @Override public boolean equals(Object other) { return other instanceof LootItemForm && ((LootItemForm) other).source.equals(source); }

    @Override public int hashCode() { return source.hashCode(); }

    @Override public String toString() { return source; }
}
