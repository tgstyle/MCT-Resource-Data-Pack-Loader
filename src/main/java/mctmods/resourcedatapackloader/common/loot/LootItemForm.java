package mctmods.resourcedatapackloader.common.loot;

import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.IdNames;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.core.component.DataComponentPredicate;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.RegistryOps;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.GsonHelper;
import net.minecraft.world.item.ItemStack;

public final class LootItemForm {
    private static final String ID = "id";
    private static final String ENCHANTED = "enchanted";
    private static final String DAMAGED = "damaged";
    private static final String NBT = "nbt";
    private static final String COMPONENT = "component";
    private static final String ALL_OF = "allOf";
    private static final String ANY_OF = "anyOf";
    private static final String NOT = "not";
    private static final List<String> KEYS = List.of(ID, ENCHANTED, DAMAGED, NBT, COMPONENT, ALL_OF, ANY_OF, NOT);
    private final String source;
    @Nullable private String id;
    @Nullable private Boolean enchanted;
    @Nullable private Boolean damaged;
    @Nullable private JsonObject componentJson;
    @Nullable private DataComponentPredicate component;
    @Nullable private List<LootItemForm> allOf;
    @Nullable private List<LootItemForm> anyOf;
    @Nullable private LootItemForm not;

    private LootItemForm(String source) { this.source = source; }

    @Nullable public static LootItemForm read(JsonElement element, ResourceLocation file) {
        if (element.isJsonObject()) { return readObject(element.getAsJsonObject(), file); }
        String text = element.isJsonPrimitive() ? element.getAsString().trim() : "";
        if (text.isEmpty()) {
            ContentLog.LOGGER.error("Loot removal {} has an items entry {} that is neither an item name nor an object, ignoring it", file, element);
            return null;
        }
        LootItemForm form = new LootItemForm(element.toString());
        form.id = IdNames.namespaced(text);
        return form;
    }

    @Nullable private static LootItemForm readObject(JsonObject json, ResourceLocation file) {
        Json.unknownKeys(json, "an items entry", KEYS);
        LootItemForm form = new LootItemForm(json.toString());
        if (json.has(ID)) { form.id = IdNames.namespaced(Json.text(json, ID, "")); }
        if (!readFlags(json, form, file) || !readComponent(json, form, file) || !readNested(json, form, file)) { return null; }
        if (form.id == null && form.enchanted == null && form.damaged == null && form.componentJson == null && form.allOf == null && form.anyOf == null && form.not == null) {
            ContentLog.LOGGER.error("Loot removal {} has an items entry {} that tests nothing, ignoring it", file, json);
            return null;
        }
        return form;
    }

    private static boolean readFlags(JsonObject json, LootItemForm form, ResourceLocation file) {
        for (String key : List.of(ENCHANTED, DAMAGED)) {
            if (json.has(key) && !Json.isBoolean(json.get(key))) {
                ContentLog.LOGGER.error("Loot removal {} gives '{}' in {} that is not true or false, ignoring the entry", file, key, json);
                return false;
            }
        }
        if (json.has(ENCHANTED)) { form.enchanted = json.get(ENCHANTED).getAsBoolean(); }
        if (json.has(DAMAGED)) { form.damaged = json.get(DAMAGED).getAsBoolean(); }
        return true;
    }

    private static boolean readComponent(JsonObject json, LootItemForm form, ResourceLocation file) {
        if (json.has(NBT)) {
            ContentLog.LOGGER.error("Loot removal {} gives 'nbt' in {}; this version has no item nbt, use 'component' instead, ignoring the entry", file, json);
            return false;
        }
        if (!json.has(COMPONENT)) { return true; }
        if (!json.get(COMPONENT).isJsonObject()) {
            ContentLog.LOGGER.error("Loot removal {} gives 'component' in {} that is not an object of component ids to values, ignoring the entry", file, json);
            return false;
        }
        form.componentJson = json.getAsJsonObject(COMPONENT);
        return true;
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
        if (!GsonHelper.isArrayNode(json, key) || json.getAsJsonArray(key).isEmpty()) {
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

    public boolean bind(RegistryOps<JsonElement> ops, ResourceLocation file) {
        if (componentJson != null && component == null) {
            try { component = DataComponentPredicate.CODEC.parse(ops, componentJson).getOrThrow(JsonParseException::new); }
            catch (RuntimeException ex) {
                ContentLog.LOGGER.error("Loot removal {} gives 'component' in {} that is not valid ({}), ignoring the entry", file, source, ex.getMessage());
                return false;
            }
        }
        for (LootItemForm form : nested()) {
            if (!form.bind(ops, file)) { return false; }
        }
        return true;
    }

    private List<LootItemForm> nested() {
        List<LootItemForm> forms = new ArrayList<>();
        if (allOf != null) { forms.addAll(allOf); }
        if (anyOf != null) { forms.addAll(anyOf); }
        if (not != null) { forms.add(not); }
        return forms;
    }

    public boolean needsStack() {
        if (enchanted != null || damaged != null || componentJson != null) { return true; }
        for (LootItemForm form : nested()) {
            if (form.needsStack()) { return true; }
        }
        return false;
    }

    public boolean matchesId(String itemId) { return test(itemId, ItemStack.EMPTY); }

    public boolean matches(ItemStack stack) { return test(BuiltInRegistries.ITEM.getKey(stack.getItem()).toString(), stack); }

    private boolean test(String itemId, ItemStack stack) {
        if (id != null && !id.equals(itemId)) { return false; }
        if (enchanted != null && enchanted != stack.isEnchanted()) { return false; }
        if (damaged != null && damaged != stack.isDamaged()) { return false; }
        if (componentJson != null && (component == null || !component.test(stack))) { return false; }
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

    @Override public boolean equals(Object other) { return other instanceof LootItemForm form && form.source.equals(source); }

    @Override public int hashCode() { return source.hashCode(); }

    @Override public String toString() { return source; }
}
