package mctmods.resourcedatapackloader.core.integration.appliedenergistics2;

import mctmods.resourcedatapackloader.core.util.bridge.AdapterEntry;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterIssued;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterJson;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterTarget;
import mctmods.resourcedatapackloader.core.util.bridge.BridgeExpand;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.CapabilityManager;

final class Ae2Attunement implements AdapterTarget {
    private static final String TUNNEL_TYPE = "appeng.api.config.TunnelType";
    private static final List<String> KEYS = Collections.unmodifiableList(Arrays.asList("item", "mod", "capability", "tunnel"));
    private static final List<String> TRIGGERS = KEYS.subList(0, 3);
    private static final List<String> MAPS = Collections.unmodifiableList(Arrays.asList("tunnels", "modIdTunnels", "capTunnels"));
    private final AdapterIssued issued = new AdapterIssued();

    private static Object registry() throws ReflectiveOperationException { return Ae2Access.registry("p2pTunnel", "appeng.api.features.IP2PTunnelRegistry"); }

    private static Map<Object, Object> tunnels(Object registry, Object key) throws ReflectiveOperationException {
        return Ae2Access.map(registry, MAPS.get(key instanceof ItemStack ? 0 : key instanceof String ? 1 : 2));
    }

    @Override public List<Object> entries() throws ReflectiveOperationException {
        Object registry = registry();
        List<AdapterEntry> fresh = new ArrayList<>();
        for (String field : MAPS) {
            Map<Object, Object> held = Ae2Access.map(registry, field);
            for (Map.Entry<Object, Object> each : held.entrySet()) { fresh.add(new AdapterEntry(each.getKey(), each.getValue())); }
        }
        return issued.stable(fresh);
    }

    @Override public List<Object> inputs(Object entry) {
        Object key = ((AdapterEntry) entry).key;
        return Collections.singletonList(key instanceof Capability ? ((Capability<?>) key).getName() : key);
    }

    @Override public List<Object> outputs(Object entry) { return Collections.singletonList(((Enum<?>) ((AdapterEntry) entry).values[0]).name()); }

    @Override public int remove(Object entry) throws ReflectiveOperationException {
        Object key = ((AdapterEntry) entry).key;
        return tunnels(registry(), key).remove(key) == null ? -1 : 0;
    }

    @Override public void restore(Object entry, int index) throws ReflectiveOperationException {
        AdapterEntry held = (AdapterEntry) entry;
        tunnels(registry(), held.key).put(held.key, held.values[0]);
    }

    @Override public void add(JsonObject entry, String where) throws ReflectiveOperationException {
        Json.unknownKeys(entry, where, KEYS);
        Object type = tunnel(entry, where);
        if (type == null || !single(entry, where)) { return; }
        Object registry = registry();
        if (entry.has("mod")) {
            String mod = Json.text(entry.get("mod"));
            if (mod == null || mod.trim().isEmpty()) { AdapterJson.fail(where, "mod must be a mod id"); }
            else { AdapterReflect.call(registry, "addNewAttunement", mod.trim(), type); }
        }
        else if (entry.has("capability")) {
            Capability<?> capability = capability(entry, where);
            if (capability != null) { AdapterReflect.call(registry, "addNewAttunement", capability, type); }
        }
        else { addItems(registry, entry, where, type); }
    }

    private static void addItems(Object registry, JsonObject entry, String where, Object type) throws ReflectiveOperationException {
        String text = Json.text(entry.get("item"));
        List<ItemStack> stacks = text == null ? AdapterJson.fail(where, "item must be an item or an ore name") : BridgeExpand.stacks(text, where);
        if (stacks == null) { return; }
        Map<Object, Object> held = Ae2Access.map(registry, MAPS.get(0));
        for (ItemStack stack : stacks) {
            held.keySet().removeIf(old -> ItemStack.areItemsEqual((ItemStack) old, stack));
            AdapterReflect.call(registry, "addNewAttunement", stack, type);
        }
    }

    private static boolean single(JsonObject entry, String where) {
        int given = 0;
        for (String key : TRIGGERS) { given += entry.has(key) ? 1 : 0; }
        if (given != 1) { AdapterJson.fail(where, "give exactly one of " + TRIGGERS); }
        return given == 1;
    }

    @Nullable private static Object tunnel(JsonObject entry, String where) throws ReflectiveOperationException {
        String name = Json.text(entry.get("tunnel"));
        if (name != null) {
            for (Object constant : AdapterReflect.type(TUNNEL_TYPE).getEnumConstants()) {
                if (((Enum<?>) constant).name().equals(name.trim().toUpperCase(Locale.ROOT))) { return constant; }
            }
        }
        return AdapterJson.fail(where, "tunnel must be one of the AE2 tunnel types");
    }

    @Nullable private static Capability<?> capability(JsonObject entry, String where) throws ReflectiveOperationException {
        String name = Json.text(entry.get("capability"));
        Map<String, Capability<?>> known = Ae2Access.held(CapabilityManager.INSTANCE, "providers");
        for (Capability<?> each : known.values()) {
            if (each.getName().equals(name == null ? null : name.trim())) { return each; }
        }
        return AdapterJson.fail(where, "capability " + name + " is not registered");
    }
}
