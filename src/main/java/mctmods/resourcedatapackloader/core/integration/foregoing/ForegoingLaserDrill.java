package mctmods.resourcedatapackloader.core.integration.foregoing;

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
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.biome.Biome;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraftforge.oredict.OreDictionary;

final class ForegoingLaserDrill implements AdapterTarget {
    private static final String ENTRY = "com.buuz135.industrial.api.recipe.LaserDrillEntry";
    private static final String EXTENDED = ENTRY + "$LaserDrillEntryExtended";
    private static final String RARITY = ENTRY + "$OreRarity";
    private static final int LEVELS = 256;
    private static final List<String> KEYS = Collections.unmodifiableList(Arrays.asList("output", "lens", "weight", "minY", "maxY", "whitelist", "blacklist"));
    private static final List<String> REMOVE_KEYS = Collections.unmodifiableList(Arrays.asList("lens", "whitelist", "blacklist"));
    private static final String REMOVE_WHERE = "A laser drill remove entry";
    private final AdapterIssued issued = new AdapterIssued();

    private static List<Object> uniques() throws ReflectiveOperationException {
        List<Object> uniques = ReflectionUtil.cast(AdapterReflect.field(AdapterReflect.type(ENTRY), "LASER_DRILL_UNIQUE_VALUES"));
        if (uniques == null) { throw new IllegalStateException("the Industrial Foregoing laser drill ores are not loaded yet"); }
        return uniques;
    }

    private static List<Object> rarities(Object unique) throws ReflectiveOperationException { return ReflectionUtil.cast(AdapterReflect.call(unique, "getRarities")); }

    private static ItemStack stackOf(Object unique) throws ReflectiveOperationException { return (ItemStack) AdapterReflect.call(unique, "getStack"); }

    private static int number(Object source, String getter) throws ReflectiveOperationException { return (Integer) AdapterReflect.call(source, getter); }

    @Override public List<Object> entries() throws ReflectiveOperationException {
        List<AdapterEntry> fresh = new ArrayList<>();
        for (Object unique : uniques()) {
            for (Object rarity : rarities(unique)) { fresh.add(new AdapterEntry(rarity, unique)); }
        }
        return issued.stable(fresh);
    }

    @Override public List<Object> inputs(Object entry) { return Collections.emptyList(); }

    @Override public List<Object> outputs(Object entry) throws ReflectiveOperationException { return Collections.singletonList(stackOf(((AdapterEntry) entry).values[0])); }

    @Override public int remove(Object entry) throws ReflectiveOperationException {
        AdapterEntry held = (AdapterEntry) entry;
        List<Object> rarities = rarities(held.values[0]);
        int index = rarities.indexOf(held.key);
        if (index < 0) { return -1; }
        rarities.remove(index);
        rebuild();
        return index;
    }

    @Override public void restore(Object entry, int index) throws ReflectiveOperationException {
        AdapterEntry held = (AdapterEntry) entry;
        Object unique = AdapterReflect.invoke(null, AdapterReflect.type(ENTRY), "findForOre", stackOf(held.values[0]), held.values[0]);
        List<Object> rarities = rarities(unique);
        rarities.add(Math.max(0, Math.min(index, rarities.size())), held.key);
        rebuild();
    }

    @Override public void add(JsonObject entry, String where) throws ReflectiveOperationException {
        Json.unknownKeys(entry, where, KEYS);
        List<ItemStack> stacks = output(entry, where);
        Integer lens = AdapterJson.whole(entry, "lens", where, 0, Short.MAX_VALUE);
        Integer weight = AdapterJson.whole(entry, "weight", where, 1, Integer.MAX_VALUE);
        Integer minY = AdapterJson.whole(entry, "minY", where, 0, LEVELS - 1);
        Integer maxY = AdapterJson.whole(entry, "maxY", where, 0, LEVELS - 1);
        List<Biome> whitelist = biomes(entry, "whitelist", where);
        List<Biome> blacklist = biomes(entry, "blacklist", where);
        if (stacks == null || lens == null || weight == null || minY == null || maxY == null || whitelist == null || blacklist == null) { return; }
        if (minY > maxY) {
            AdapterJson.fail(where, "minY is above maxY");
            return;
        }
        for (ItemStack stack : stacks) {
            Object unique = AdapterReflect.invoke(null, AdapterReflect.type(ENTRY), "findForOre", stack, AdapterReflect.create(AdapterReflect.type(EXTENDED), lens, stack));
            rarities(unique).add(AdapterReflect.create(AdapterReflect.type(RARITY), weight, whitelist, blacklist, maxY, minY));
        }
        rebuild();
    }

    @Override public List<String> removeKeys() { return REMOVE_KEYS; }

    @Override public boolean removeMatches(Object entry, JsonObject remove) throws ReflectiveOperationException {
        AdapterEntry held = (AdapterEntry) entry;
        if (remove.has("lens")) {
            Integer lens = AdapterJson.whole(remove, "lens", REMOVE_WHERE, 0, Short.MAX_VALUE);
            if (lens == null || lens != number(held.values[0], "getLaserMeta")) { return false; }
        }
        return listed(remove, "whitelist", held.key, "getWhitelist") && listed(remove, "blacklist", held.key, "getBlacklist");
    }

    private static boolean listed(JsonObject remove, String member, Object rarity, String getter) throws ReflectiveOperationException {
        if (!remove.has(member)) { return true; }
        List<Object> held = AdapterReflect.copyOf(rarity, getter);
        List<Biome> wanted = biomes(remove, member, REMOVE_WHERE);
        if (wanted == null) { return false; }
        for (Biome biome : wanted) {
            if (held.contains(biome)) { return true; }
        }
        return false;
    }

    private static void rebuild() throws ReflectiveOperationException {
        Class<?> type = AdapterReflect.type(ENTRY);
        List<Object> uniques = uniques();
        for (int i = uniques.size() - 1; i >= 0; i--) {
            if (rarities(uniques.get(i)).isEmpty()) { uniques.remove(i); }
        }
        List<Object>[] levels = ReflectionUtil.cast(AdapterReflect.field(type, "LASER_DRILL_ENTRIES"));
        if (levels == null) { throw new IllegalStateException("the Industrial Foregoing laser drill ores are not loaded yet"); }
        for (List<Object> level : levels) { level.clear(); }
        for (Object unique : uniques) {
            for (Object rarity : rarities(unique)) {
                for (int y = number(rarity, "getMinY"); y <= number(rarity, "getMaxY"); y++) {
                    levels[y].add(AdapterReflect.create(type, number(unique, "getLaserMeta"), stackOf(unique), number(rarity, "getWeight"), AdapterReflect.call(rarity, "getWhitelist"), AdapterReflect.call(rarity, "getBlacklist")));
                }
            }
        }
    }

    @Nullable private static List<ItemStack> output(JsonObject entry, String where) {
        String text = Json.text(entry.get("output"));
        if (text == null || !text.trim().startsWith("#")) {
            ItemStack single = AdapterJson.item(entry, "output", where);
            return single == null ? null : Collections.singletonList(single);
        }
        String ore = text.trim().substring(1);
        List<ItemStack> found = OreDictionary.doesOreNameExist(ore) ? OreDictionary.getOres(ore, false) : Collections.emptyList();
        if (found.isEmpty()) { return AdapterJson.fail(where, "ore name " + ore + " has no items"); }
        List<ItemStack> copies = new ArrayList<>();
        for (ItemStack each : found) { copies.add(each.copy()); }
        return copies;
    }

    @Nullable private static List<Biome> biomes(JsonObject entry, String member, String where) {
        List<Biome> found = new ArrayList<>();
        String single = Json.text(entry.get(member));
        for (String id : single != null ? Collections.singletonList(single) : Json.strings(entry, member)) {
            Biome biome = ForgeRegistries.BIOMES.getValue(new ResourceLocation(id.trim()));
            if (biome == null) { return AdapterJson.fail(where, member + " names the unknown biome " + id); }
            found.add(biome);
        }
        return found;
    }
}
