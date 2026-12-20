package mctmods.resourcedatapackloader.core.integration.botania;

import mctmods.resourcedatapackloader.core.util.ContentLog;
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
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;

final class BotaniaFlowers implements AdapterTarget {
    private static final String SUBTILE = "vazkii.botania.api.subtile.SubTileEntity";
    private static final String MINI = "vazkii.botania.api.recipe.RecipeMiniFlower";
    private static final String SIGNATURE = "vazkii.botania.api.subtile.signature.BasicSignature";
    private static final List<String> KEYS = Collections.unmodifiableList(Arrays.asList("key", "class", "mod", "mini"));
    private static final String CHIBI = "Chibi";
    private static final int MINI_MANA = 2500;
    private static final List<String> RECIPE_LISTS = Collections.unmodifiableList(Arrays.asList("manaInfusionRecipes", "miniFlowerRecipes"));
    private final AdapterIssued issued = new AdapterIssued();
    private final Map<Object, Removed> removed = new IdentityHashMap<>();
    private final Map<String, String> addedMinis = new HashMap<>();
    private final Set<Class<?>> added = new HashSet<>();

    private static final class Removed {
        private Class<?> type;
        private Object signature;
        private String mod;
        private boolean menu;
        private final List<String[]> pairs = new ArrayList<>();
        private final List<Object[]> recipes = new ArrayList<>();
    }

    private static Map<String, Class<?>> subTiles() throws ReflectiveOperationException { return ReflectionUtil.cast(BotaniaNativeAdapter.store("subTiles")); }

    private static Map<Class<?>, Object> signatures() throws ReflectiveOperationException { return ReflectionUtil.cast(BotaniaNativeAdapter.store("subTileSignatures")); }

    private static Map<String, String> mods() throws ReflectiveOperationException { return ReflectionUtil.cast(BotaniaNativeAdapter.store("subTileMods")); }

    private static Set<String> menu() throws ReflectiveOperationException { return ReflectionUtil.cast(BotaniaNativeAdapter.store("subtilesForCreativeMenu")); }

    private static Map<String, String> miniFlowers() throws ReflectiveOperationException { return ReflectionUtil.cast(BotaniaNativeAdapter.store("miniFlowers")); }

    private static String keyOf(@Nullable Object stackOrKey) {
        if (!(stackOrKey instanceof ItemStack)) { return String.valueOf(stackOrKey); }
        NBTTagCompound tag = ((ItemStack) stackOrKey).getTagCompound();
        return tag == null ? "" : tag.getString("type");
    }

    private static boolean miniOf(Object recipe, String key) throws ReflectiveOperationException {
        if (!AdapterReflect.type(MINI).isInstance(recipe)) { return false; }
        return key.equals(keyOf(AdapterReflect.call(recipe, "getInput"))) || key.equals(keyOf(AdapterReflect.call(recipe, "getOutput")));
    }

    @Override public List<Object> entries() throws ReflectiveOperationException {
        List<AdapterEntry> fresh = new ArrayList<>();
        for (String key : subTiles().keySet()) { fresh.add(new AdapterEntry(key)); }
        return issued.stable(fresh);
    }

    @Override public List<Object> inputs(Object entry) { return AdapterEntry.keyList(entry); }

    @Override public List<Object> outputs(Object entry) throws ReflectiveOperationException {
        Class<?> type = subTiles().get((String) ((AdapterEntry) entry).key);
        return type == null ? Collections.emptyList() : Collections.singletonList(type.getName());
    }

    @Override public int remove(Object entry) throws ReflectiveOperationException {
        String key = (String) ((AdapterEntry) entry).key;
        if (key.isEmpty()) {
            ContentLog.LOGGER.error("Botania flower \"\" is the dummy every unknown flower runs as, refusing to remove it");
            return -1;
        }
        Map<String, Class<?>> subTiles = subTiles();
        if (!subTiles.containsKey(key)) { return -1; }
        Removed saved = new Removed();
        saved.type = subTiles.remove(key);
        saved.signature = signatures().remove(saved.type);
        saved.mod = mods().remove(key);
        saved.menu = menu().remove(key);
        Map<String, String> minis = miniFlowers();
        for (Map.Entry<String, String> pair : new ArrayList<>(minis.entrySet())) {
            if (!key.equals(pair.getKey()) && !key.equals(pair.getValue())) { continue; }
            saved.pairs.add(new String[] {pair.getKey(), pair.getValue()});
            minis.remove(pair.getKey());
        }
        for (String field : RECIPE_LISTS) {
            List<Object> recipes = BotaniaNativeAdapter.list(field);
            for (int i = recipes.size() - 1; i >= 0; i--) {
                if (!miniOf(recipes.get(i), key)) { continue; }
                saved.recipes.add(new Object[] {field, i, recipes.remove(i)});
            }
        }
        if (!added.remove(saved.type)) { removed.put(entry, saved); }
        String chibi = addedMinis.remove(key);
        if (chibi != null) { dropTile(chibi); }
        ContentLog.LOGGER.warn("Removed Botania flower {}: flowers of that key already placed in a world run as DummySubTile and keep their name until the key is back", key);
        return 0;
    }

    @Override public void restore(Object entry, int index) throws ReflectiveOperationException {
        Removed saved = removed.remove(entry);
        if (saved == null) { return; }
        String key = (String) ((AdapterEntry) entry).key;
        subTiles().put(key, saved.type);
        if (saved.signature != null) { signatures().put(saved.type, saved.signature); }
        if (saved.mod != null) { mods().put(key, saved.mod); }
        if (saved.menu) { menu().add(key); }
        for (String[] pair : saved.pairs) { miniFlowers().put(pair[0], pair[1]); }
        for (int i = saved.recipes.size() - 1; i >= 0; i--) {
            Object[] recipe = saved.recipes.get(i);
            List<Object> recipes = BotaniaNativeAdapter.list((String) recipe[0]);
            recipes.add(Math.min((Integer) recipe[1], recipes.size()), recipe[2]);
        }
    }

    @Override public void add(JsonObject entry, String where) throws ReflectiveOperationException {
        Json.unknownKeys(entry, where, KEYS);
        String key = Json.text(entry.get("key"));
        String name = Json.text(entry.get("class"));
        if (key == null || key.trim().isEmpty() || name == null) { AdapterJson.fail(where, "key and class must be text, and key not empty"); return; }
        Class<?> type = loadType(name, where);
        if (type == null) { return; }
        Map<String, Class<?>> subTiles = subTiles();
        if (subTiles.containsKey(key)) { AdapterJson.fail(where, "flower " + key + " already exists"); return; }
        if (subTiles.containsValue(type)) { AdapterJson.fail(where, "class " + name + " already belongs to another flower key"); return; }
        Class<?> mini = null;
        if (entry.has("mini")) {
            String miniName = Json.text(entry.get("mini"));
            if (miniName == null) { AdapterJson.fail(where, "mini must be the class name of the mini flower"); return; }
            mini = loadType(miniName, where);
            if (mini == null) { return; }
            if (mini == type || subTiles.containsValue(mini) || subTiles.containsKey(key + CHIBI)) { AdapterJson.fail(where, "mini " + miniName + " must be a class and a key " + key + CHIBI + " no other flower has"); return; }
        }
        String modText = Json.text(entry.get("mod"));
        String mod = modText == null || modText.trim().isEmpty() ? "botania" : modText.trim();
        subTiles.put(key, type);
        added.add(type);
        mods().put(key, mod);
        signatures().put(type, AdapterReflect.create(AdapterReflect.type(SIGNATURE), key));
        menu().add(key);
        if (mini != null) { addMini(key, mini, mod); }
    }

    private void addMini(String key, Class<?> mini, String mod) throws ReflectiveOperationException {
        String miniKey = key + CHIBI;
        subTiles().put(miniKey, mini);
        added.add(mini);
        mods().put(miniKey, mod);
        signatures().put(mini, AdapterReflect.create(AdapterReflect.type(SIGNATURE), miniKey));
        miniFlowers().put(key, miniKey);
        Object recipe = AdapterReflect.create(AdapterReflect.type(MINI), miniKey, key, MINI_MANA);
        for (String field : RECIPE_LISTS) { BotaniaNativeAdapter.list(field).add(recipe); }
        addedMinis.put(key, miniKey);
    }

    private static void dropTile(String key) throws ReflectiveOperationException {
        Class<?> type = subTiles().remove(key);
        if (type != null) { signatures().remove(type); }
        mods().remove(key);
        menu().remove(key);
    }

    private static Class<?> loadType(String name, String where) throws ReflectiveOperationException {
        Class<?> type;
        try { type = AdapterReflect.type(name); }
        catch (ClassNotFoundException ex) { return AdapterJson.fail(where, "class " + name + " is not on the classpath"); }
        if (!AdapterReflect.type(SUBTILE).isAssignableFrom(type)) { return AdapterJson.fail(where, "class " + name + " is not a SubTileEntity"); }
        return type;
    }
}
