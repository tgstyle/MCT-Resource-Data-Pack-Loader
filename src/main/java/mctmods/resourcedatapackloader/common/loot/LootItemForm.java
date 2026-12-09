package mctmods.resourcedatapackloader.common.loot;

import mctmods.resourcedatapackloader.common.pack.loading.parsers.ContentParser;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.mojang.serialization.JsonOps;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;
import javax.annotation.Nullable;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.RegistryOps;
import net.minecraft.world.item.ItemStack;

public final class LootItemForm {
    private static final String ID = "id";
    private static final String ENCHANTED = "enchanted";
    private static final String DAMAGED = "damaged";
    private static final String COMPONENT = "component";
    private static final String ALL_OF = "allOf";
    private static final String ANY_OF = "anyOf";
    private static final String NOT = "not";
    private static final List<String> KEYS = List.of(ID, ENCHANTED, DAMAGED, COMPONENT, ALL_OF, ANY_OF, NOT);
    private final String source;
    @Nullable private String id;
    @Nullable private Boolean enchanted;
    @Nullable private Boolean damaged;
    @Nullable private JsonObject component;
    @Nullable private Predicate<ItemStack> predicate;
    private boolean failed;
    @Nullable private List<LootItemForm> allOf;
    @Nullable private List<LootItemForm> anyOf;
    @Nullable private LootItemForm not;

    private LootItemForm(String source) { this.source = source; }

    @Nullable public static LootItemForm read(JsonElement element, Identifier file) {
        if (element.isJsonObject()) { return readObject(element.getAsJsonObject(), file); }
        String text = Json.text(element);
        Identifier name = text == null ? null : ContentParser.location(text);
        if (name == null) {
            ContentLog.LOGGER.error("Loot removal {} has an items entry {} that is neither an item name nor an object, ignoring it", file, element);
            return null;
        }
        LootItemForm form = new LootItemForm(element.toString());
        form.id = name.toString();
        return form;
    }

    @Nullable private static LootItemForm readObject(JsonObject json, Identifier file) {
        Json.unknownKeys(json, "an items entry", KEYS);
        LootItemForm form = new LootItemForm(json.toString());
        if (json.has(ID)) {
            Identifier name = ContentParser.location(Json.text(json, ID, ""));
            if (name == null) {
                ContentLog.LOGGER.error("Loot removal {} gives an id in {} that is not an item name, ignoring the entry", file, json);
                return null;
            }
            form.id = name.toString();
        }
        if (!readFlags(json, form, file) || !readComponent(json, form, file) || !readNested(json, form, file)) { return null; }
        if (form.id == null && form.enchanted == null && form.damaged == null && form.component == null && form.allOf == null && form.anyOf == null && form.not == null) {
            ContentLog.LOGGER.error("Loot removal {} has an items entry {} that tests nothing, ignoring it", file, json);
            return null;
        }
        return form;
    }

    private static boolean readFlags(JsonObject json, LootItemForm form, Identifier file) {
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

    private static boolean readComponent(JsonObject json, LootItemForm form, Identifier file) {
        if (!json.has(COMPONENT)) { return true; }
        if (!json.get(COMPONENT).isJsonObject()) {
            ContentLog.LOGGER.error("Loot removal {} gives '{}' in {} that is not an object, ignoring the entry", file, COMPONENT, json);
            return false;
        }
        form.component = json.getAsJsonObject(COMPONENT);
        return true;
    }

    private static boolean readNested(JsonObject json, LootItemForm form, Identifier file) {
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

    @Nullable private static List<LootItemForm> readList(JsonObject json, String key, Identifier file) {
        if (!json.has(key) || !json.get(key).isJsonArray() || json.getAsJsonArray(key).isEmpty()) {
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
        if (enchanted != null || damaged != null || component != null || not != null && not.needsStack()) { return true; }
        return anyNeedsStack(allOf) || anyNeedsStack(anyOf);
    }

    private static boolean anyNeedsStack(@Nullable List<LootItemForm> forms) {
        if (forms == null) { return false; }
        for (LootItemForm form : forms) {
            if (form.needsStack()) { return true; }
        }
        return false;
    }

    public boolean matchesId(String itemId) { return test(itemId, ItemStack.EMPTY, null); }

    public boolean matches(HolderLookup.Provider registries, ItemStack stack) { return test(BuiltInRegistries.ITEM.getKey(stack.getItem()).toString(), stack, registries); }

    private boolean test(String itemId, ItemStack stack, @Nullable HolderLookup.Provider registries) {
        if (id != null && !id.equals(itemId)) { return false; }
        if (enchanted != null && enchanted != stack.isEnchanted()) { return false; }
        if (damaged != null && damaged != stack.isDamaged()) { return false; }
        if (component != null && !matchesComponent(stack, registries)) { return false; }
        if (allOf != null) {
            for (LootItemForm form : allOf) {
                if (!form.test(itemId, stack, registries)) { return false; }
            }
        }
        if (anyOf != null && !anyMatch(anyOf, itemId, stack, registries)) { return false; }
        return not == null || !not.test(itemId, stack, registries);
    }

    private boolean matchesComponent(ItemStack stack, @Nullable HolderLookup.Provider registries) {
        if (predicate == null && !failed && registries != null) { decode(registries); }
        return predicate != null && predicate.test(stack);
    }

    private void decode(HolderLookup.Provider registries) {
        JsonObject wrapper = new JsonObject();
        wrapper.add("components", component);
        RegistryOps<JsonElement> ops = RegistryOps.create(JsonOps.INSTANCE, registries);
        predicate = LootItemPredicates.decode(ops, wrapper, message -> ContentLog.LOGGER.error("Loot removal items entry {} has a component that is not valid ({}), it matches nothing", source, message));
        failed = predicate == null;
    }

    private static boolean anyMatch(List<LootItemForm> forms, String itemId, ItemStack stack, @Nullable HolderLookup.Provider registries) {
        for (LootItemForm form : forms) {
            if (form.test(itemId, stack, registries)) { return true; }
        }
        return false;
    }

    @Override public boolean equals(Object other) { return other instanceof LootItemForm form && form.source.equals(source); }

    @Override public int hashCode() { return source.hashCode(); }

    @Override public String toString() { return source; }
}
