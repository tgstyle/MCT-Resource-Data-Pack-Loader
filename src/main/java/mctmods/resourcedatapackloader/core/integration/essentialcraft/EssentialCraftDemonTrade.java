package mctmods.resourcedatapackloader.core.integration.essentialcraft;

import mctmods.resourcedatapackloader.core.util.ReflectionUtil;
import mctmods.resourcedatapackloader.core.util.Registries;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterJson;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterTarget;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.common.registry.EntityEntry;
import net.minecraftforge.fml.common.registry.ForgeRegistries;

final class EssentialCraftDemonTrade implements AdapterTarget {
    private static final String TRADE = "essentialcraft.api.DemonTrade";
    private static final List<String> KEYS = Collections.unmodifiableList(Arrays.asList("item", "entity"));

    private static <T> T table(String field) throws ReflectiveOperationException { return ReflectionUtil.cast(Objects.requireNonNull(AdapterReflect.field(AdapterReflect.type(TRADE), field))); }

    private static List<Object> trades() throws ReflectiveOperationException { return table("TRADES"); }

    private static Set<Object> mobs() throws ReflectiveOperationException { return table("ALL_MOBS"); }

    private static Object entityOf(Object trade) throws ReflectiveOperationException { return AdapterReflect.access(AdapterReflect.type(TRADE), "entityType").get(trade); }

    private static boolean stillTrades(Object entity) throws ReflectiveOperationException {
        for (Object trade : trades()) {
            if (entity.equals(entityOf(trade))) { return true; }
        }
        return false;
    }

    @Override public List<Object> entries() throws ReflectiveOperationException { return new ArrayList<>(trades()); }

    @Override public List<Object> inputs(Object entry) throws ReflectiveOperationException {
        List<Object> found = new ArrayList<>();
        ItemStack wanted = (ItemStack) Objects.requireNonNull(AdapterReflect.access(AdapterReflect.type(TRADE), "desiredItem").get(entry));
        if (!wanted.isEmpty()) { found.add(wanted); }
        EntityEntry entity = (EntityEntry) entityOf(entry);
        if (entity != null) { found.add(String.valueOf(entity.getRegistryName())); }
        return found;
    }

    @Override public List<Object> outputs(Object entry) { return Collections.emptyList(); }

    @Override public int remove(Object entry) throws ReflectiveOperationException {
        int index = trades().indexOf(entry);
        if (index < 0) { return -1; }
        AdapterReflect.invoke(null, AdapterReflect.type(TRADE), "removeTrade", entry);
        Object entity = entityOf(entry);
        if (entity != null && stillTrades(entity)) { mobs().add(entity); }
        return index;
    }

    @Override public void restore(Object entry, int index) throws ReflectiveOperationException {
        List<Object> trades = trades();
        trades.add(Math.min(index, trades.size()), entry);
        Object entity = entityOf(entry);
        if (entity != null) { mobs().add(entity); }
    }

    @Override public void add(JsonObject entry, String where) throws ReflectiveOperationException {
        Json.unknownKeys(entry, where, KEYS);
        if (entry.has("item") == entry.has("entity")) {
            AdapterJson.fail(where, "set exactly one of item or entity");
            return;
        }
        if (entry.has("item")) {
            ItemStack stack = AdapterJson.item(entry, "item", where);
            if (stack != null) { AdapterReflect.create(AdapterReflect.type(TRADE), stack); }
            return;
        }
        String name = Json.text(entry.get("entity"));
        EntityEntry entity = name == null ? null : Registries.find(ForgeRegistries.ENTITIES, name);
        if (entity == null) {
            AdapterJson.fail(where, "entity " + name + " is unknown");
            return;
        }
        AdapterReflect.create(AdapterReflect.type(TRADE), entity);
    }
}
