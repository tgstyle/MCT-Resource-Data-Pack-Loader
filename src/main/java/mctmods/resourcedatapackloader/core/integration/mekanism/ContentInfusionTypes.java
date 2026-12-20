package mctmods.resourcedatapackloader.core.integration.mekanism;

import mctmods.resourcedatapackloader.common.pack.loading.ContentRegistry;
import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.stacks.ContentStacks;
import mctmods.resourcedatapackloader.core.config.Config;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.Summary;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;

public final class ContentInfusionTypes {
    private static final List<String> FILE_KEYS = Collections.unmodifiableList(Arrays.asList("requires", "remove", "types"));
    private static final List<String> TYPE_KEYS = Collections.unmodifiableList(Arrays.asList("name", "texture", "items"));
    private static final List<String> ITEM_KEYS = Collections.unmodifiableList(Arrays.asList("item", "amount"));
    private static int registered;
    private static Class<?> typeClass;
    private static Class<?> objectClass;
    private static Class<?> registry;

    private ContentInfusionTypes() {}

    public static void register() {
        if (!Config.registersToClients()) { return; }
        registered = 0;
        try {
            typeClass = Class.forName("mekanism.api.infuse.InfuseType");
            objectClass = Class.forName("mekanism.api.infuse.InfuseObject");
            registry = Class.forName("mekanism.api.infuse.InfuseRegistry");
        }
        catch (ClassNotFoundException ex) {
            ContentLog.LOGGER.error("Mekanism infusion types: Mekanism has no class {}, so no infusion type is registered", ex.getMessage());
            return;
        }
        Json.eachObject(PackManager.INFUSION_TYPES, "infusion type file", ContentInfusionTypes::read);
        Summary.loaded("infusion_types", registered, "Mekanism infusion type(s)");
    }

    private static void read(ResourceLocation key, JsonObject json) {
        Json.unknownKeys(json, "the top level", FILE_KEYS);
        if (!ContentRegistry.available(json, key)) { return; }
        for (String name : Json.strings(json, "remove")) {
            try { remove(key, name); }
            catch (ReflectiveOperationException | RuntimeException ex) {
                Throwable cause = ex instanceof InvocationTargetException && ex.getCause() != null ? ex.getCause() : ex;
                ContentLog.LOGGER.error("Mekanism infusion type {} in {}: could not remove it: {}", name, key, cause.toString());
            }
        }
        for (JsonObject entry : Json.objectsOrSkip(Json.getJsonArray(json, "types"), "An infusion type in {} is not an object, skipping it", key)) {
            Json.unknownKeys(entry, "types", TYPE_KEYS);
            String name = Json.getString(entry, "name", "");
            String texture = Json.getString(entry, "texture", "");
            if (name.isEmpty() || texture.isEmpty()) {
                ContentLog.LOGGER.error("Mekanism infusion type in {} needs a name and a texture, skipping it", key);
                continue;
            }
            try { add(key, name, texture, entry); }
            catch (ReflectiveOperationException | RuntimeException ex) {
                Throwable cause = ex instanceof InvocationTargetException && ex.getCause() != null ? ex.getCause() : ex;
                ContentLog.LOGGER.error("Mekanism infusion type {} in {}: could not register it: {}", name, key, cause.toString());
            }
        }
    }

    private static void remove(ResourceLocation key, String name) throws ReflectiveOperationException {
        Map<?, ?> types = (Map<?, ?>) registry.getMethod("getInfuseMap").invoke(null);
        Object type = types.remove(name);
        if (type == null) {
            ContentLog.LOGGER.error("Mekanism infusion type {} in {} cannot be removed because no such type exists, skipping it", name, key);
            return;
        }
        Map<?, ?> objects = (Map<?, ?>) registry.getMethod("getObjectMap").invoke(null);
        Field typeField = objectClass.getField("type");
        for (Iterator<?> it = objects.values().iterator(); it.hasNext(); ) {
            if (typeField.get(it.next()) == type) { it.remove(); }
        }
    }

    private static void add(ResourceLocation key, String name, String texture, JsonObject entry) throws ReflectiveOperationException {
        Method contains = registry.getMethod("contains", String.class);
        if ((Boolean) contains.invoke(null, name)) {
            ContentLog.LOGGER.error("Mekanism infusion type {} in {} already exists, skipping it", name, key);
            return;
        }
        Object type = typeClass.getConstructor(String.class, ResourceLocation.class).newInstance(name, new ResourceLocation(texture));
        MethodHandle setKey = MethodHandles.publicLookup().findVirtual(typeClass, "setTranslationKey", MethodType.methodType(typeClass, String.class));
        try { setKey.invoke(type, name); }
        catch (RuntimeException | Error ex) { throw ex; }
        catch (Throwable ex) { throw new InvocationTargetException(ex); }
        registry.getMethod("registerInfuseType", typeClass).invoke(null, type);
        registered++;
        Method register = registry.getMethod("registerInfuseObject", ItemStack.class, objectClass);
        for (JsonObject item : Json.objectsOrSkip(Json.getJsonArray(entry, "items", new JsonArray()), "An item of an infusion type in {} is not an object, skipping it", key)) {
            Json.unknownKeys(item, "items", ITEM_KEYS);
            int amount = Json.getInt(item, "amount", 0);
            ItemStack stack = ContentStacks.parse(key, Json.getString(item, "item", ""), 1);
            if (stack.isEmpty() || amount <= 0) {
                ContentLog.LOGGER.error("Mekanism infusion type {} in {} has an item without a known item or an amount of 1 or more, skipping it", name, key);
                continue;
            }
            register.invoke(null, stack, objectClass.getConstructor(typeClass, int.class).newInstance(type, amount));
        }
    }
}
