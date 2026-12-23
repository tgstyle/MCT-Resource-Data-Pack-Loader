package mctmods.resourcedatapackloader.common.util;

import mctmods.resourcedatapackloader.common.containers.ContainerLinks;
import mctmods.resourcedatapackloader.common.tabs.ContentTabs;
import mctmods.resourcedatapackloader.core.config.Settings;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Consumer;
import javax.annotation.Nullable;
import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.FluidUtil;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraftforge.oredict.OreDictionary;

public final class ItemSelection {
    private static final String TAB_PREFIX = "@tab:";
    private final String kind;
    private final String verb;
    private final Set<String> names = new LinkedHashSet<>();
    private final Set<String> tabs = new LinkedHashSet<>();
    private final Set<String> prefixes = new LinkedHashSet<>();
    private final Map<String, Set<Integer>> namedMetas = new LinkedHashMap<>();
    private final Set<String> oreNames = new LinkedHashSet<>();
    private final Set<String> fluidNames = new LinkedHashSet<>();
    private final Set<String> fluids = new HashSet<>();
    private final Set<Item> items = Collections.newSetFromMap(new IdentityHashMap<>());
    private final Map<Item, Set<Integer>> metas = new IdentityHashMap<>();
    private final Set<Block> blocks = Collections.newSetFromMap(new IdentityHashMap<>());
    private final List<ItemSelection> placedFiles = new ArrayList<>();
    private boolean withPlacedForm;

    public ItemSelection(String kind, String verb) {
        this.kind = kind;
        this.verb = verb;
    }

    public void clear() {
        names.clear();
        tabs.clear();
        prefixes.clear();
        namedMetas.clear();
        oreNames.clear();
        fluidNames.clear();
        fluids.clear();
        items.clear();
        metas.clear();
        blocks.clear();
        placedFiles.clear();
    }

    public void read(JsonObject json, ResourceLocation key) {
        if (Json.getBoolean(json, "withPlacedForm", false)) {
            ItemSelection file = new ItemSelection(kind, verb);
            file.withPlacedForm = true;
            file.readOwn(json, key);
            placedFiles.add(file);
            return;
        }
        readOwn(json, key);
    }

    private void readOwn(JsonObject json, ResourceLocation key) {
        readNames(Json.strings(json, "names"), key);
        for (String namespace : Json.strings(json, "namespaces")) { prefixes.add(Settings.lower(namespace) + ":"); }
        oreNames.addAll(Json.strings(json, "oreDict"));
        for (String fluid : Json.strings(json, "fluids")) { fluidNames.add(Settings.lower(fluid)); }
    }

    public static ItemSelection fromText(String kind, ResourceLocation key, Iterable<String> texts) { return fromText(kind, key, texts, false); }

    public static ItemSelection fromText(String kind, ResourceLocation key, Iterable<String> texts, boolean withPlacedForm) {
        ItemSelection selection = new ItemSelection(kind, "matches");
        selection.withPlacedForm = withPlacedForm;
        List<String> raw = new ArrayList<>();
        for (String text : texts) {
            String ore = oreName(text);
            if (ore != null) {
                if (!ore.isEmpty()) { selection.oreNames.add(ore); }
            }
            else { raw.add(text); }
        }
        selection.readNames(raw, key);
        selection.resolve();
        return selection;
    }

    public void readNames(Iterable<String> raw, ResourceLocation key) {
        for (String each : raw) {
            if (each.startsWith(TAB_PREFIX)) {
                String label = each.substring(TAB_PREFIX.length()).trim();
                if (!label.isEmpty()) { tabs.add(label); }
                continue;
            }
            String name = Settings.lower(each);
            if (!name.isEmpty()) { name(key, name); }
        }
    }

    public static boolean isMetaName(String name) {
        String[] parts = Settings.lower(name).split(":");
        return parts.length == 3 && !"*".equals(parts[2]);
    }

    @Nullable public static String oreName(String text) { return text.startsWith("#") ? text.substring(1) : null; }

    public static boolean isPrefixName(String name) { return Settings.lower(name).endsWith("*") && Settings.lower(name).split(":").length == 2; }

    public boolean unnamed() { return placedFiles.isEmpty() && names.isEmpty() && tabs.isEmpty() && prefixes.isEmpty() && namedMetas.isEmpty() && oreNames.isEmpty() && fluidNames.isEmpty(); }

    public boolean any() { return !items.isEmpty() || !metas.isEmpty() || !blocks.isEmpty() || !fluids.isEmpty(); }

    public Set<String> oreNames() {
        if (placedFiles.isEmpty()) { return Collections.unmodifiableSet(oreNames); }
        Set<String> all = new LinkedHashSet<>(oreNames);
        for (ItemSelection file : placedFiles) { all.addAll(file.oreNames); }
        return all;
    }

    public int itemCount() { return items.size(); }

    public int blockCount() { return blocks.size(); }

    public int variantCount() {
        int variants = 0;
        for (Set<Integer> held : metas.values()) { variants += held.size(); }
        return variants;
    }

    public boolean matches(ItemStack stack) {
        if (stack.isEmpty()) { return false; }
        Item item = stack.getItem();
        if (items.contains(item)) { return true; }
        Set<Integer> held = metas.get(item);
        if (held != null && held.contains(stack.getMetadata())) { return true; }
        if (fluids.isEmpty()) { return false; }
        FluidStack contained = FluidUtil.getFluidContained(stack);
        return contained != null && fluids.contains(contained.getFluid().getName());
    }

    public boolean matches(Block block) { return blocks.contains(block); }

    public void eachStack(Consumer<ItemStack> sink) {
        for (Item item : items) { sink.accept(new ItemStack(item, 1, OreDictionary.WILDCARD_VALUE)); }
        for (Map.Entry<Item, Set<Integer>> entry : metas.entrySet()) {
            for (int meta : entry.getValue()) { sink.accept(new ItemStack(entry.getKey(), 1, meta)); }
        }
    }

    public void resolve() {
        Set<String> found = new HashSet<>();
        for (Item item : ForgeRegistries.ITEMS) {
            ResourceLocation id = item.getRegistryName();
            if (id == null || item == Items.AIR) { continue; }
            String name = id.toString();
            if (named(name, found) || inTab(item)) { item(item); }
            Set<Integer> named = namedMetas.get(name);
            if (named == null) { continue; }
            found.add(name);
            metas.computeIfAbsent(item, k -> new LinkedHashSet<>()).addAll(named);
        }
        for (Block block : ForgeRegistries.BLOCKS) {
            ResourceLocation id = block.getRegistryName();
            if (id == null || block == Blocks.AIR || !named(id.toString(), found)) { continue; }
            blocks.add(block);
            Item item = Item.getItemFromBlock(block);
            if (item != Items.AIR) { items.add(item); }
        }
        for (String ore : oreNames) {
            if (!OreDictionary.doesOreNameExist(ore)) {
                ContentLog.LOGGER.error("{} ore dictionary name '{}' does not exist, so it {} nothing", kind, ore, verb);
                continue;
            }
            for (ItemStack stack : OreDictionary.getOres(ore, false)) {
                if (stack.getMetadata() == OreDictionary.WILDCARD_VALUE) { item(stack.getItem()); }
                else { metas.computeIfAbsent(stack.getItem(), k -> new LinkedHashSet<>()).add(stack.getMetadata()); }
            }
        }
        if (withPlacedForm) { addPlacedForms(); }
        metas.keySet().removeAll(items);
        for (String fluid : fluidNames) {
            if (FluidRegistry.isFluidRegistered(fluid)) { fluids.add(fluid); }
            else { ContentLog.LOGGER.error("{} fluid '{}' is not a registered fluid, so it {} nothing", kind, fluid, verb); }
        }
        if (!tabs.isEmpty()) {
            Set<String> known = ContentTabs.knownLabels();
            for (String tab : tabs) {
                if (!known.contains(tab)) { ContentLog.LOGGER.error("{} selector @tab:{} names no known creative tab (known tabs: {}), so it {} nothing", kind, tab, known, verb); }
            }
        }
        for (String name : names) {
            if (!found.contains(name) && !ForgeRegistries.ENTITIES.containsKey(new ResourceLocation(name))) { ContentLog.LOGGER.error("{} name {} is no registered block, item or entity, so it {} nothing", kind, name, verb); }
        }
        for (String name : namedMetas.keySet()) {
            if (!found.contains(name)) { ContentLog.LOGGER.error("{} name {} is no registered item, so it {} nothing", kind, name, verb); }
        }
        for (ItemSelection file : placedFiles) { merge(file); }
    }

    private void merge(ItemSelection file) {
        file.resolve();
        items.addAll(file.items);
        blocks.addAll(file.blocks);
        fluids.addAll(file.fluids);
        for (Map.Entry<Item, Set<Integer>> entry : file.metas.entrySet()) { metas.computeIfAbsent(entry.getKey(), k -> new LinkedHashSet<>()).addAll(entry.getValue()); }
        metas.keySet().removeAll(items);
    }

    private void addPlacedForms() {
        for (Item item : new ArrayList<>(items)) {
            Item placed = ContainerLinks.placedItem(item);
            if (placed != Items.AIR) { item(placed); }
        }
        for (Map.Entry<Item, Set<Integer>> entry : new ArrayList<>(metas.entrySet())) {
            Item placed = ContainerLinks.placedItem(entry.getKey());
            if (placed != Items.AIR) { metas.computeIfAbsent(placed, k -> new LinkedHashSet<>()).addAll(entry.getValue()); }
        }
    }

    private void name(ResourceLocation key, String name) {
        if ("*".equals(name)) {
            prefixes.add("");
            return;
        }
        String[] parts = name.split(":");
        if (parts.length == 3) {
            String id = parts[0] + ":" + parts[1];
            if ("*".equals(parts[2])) {
                names.add(id);
                return;
            }
            try { namedMetas.computeIfAbsent(id, k -> new LinkedHashSet<>()).add(Integer.parseInt(parts[2])); }
            catch (NumberFormatException ex) { ContentLog.LOGGER.error("Metadata '{}' of {} in {} is not a number, skipping it", parts[2], id, key); }
            return;
        }
        if (parts.length != 2) {
            ContentLog.LOGGER.error("Name '{}' in {} needs a namespace, such as minecraft:iron_ingot, skipping it", name, key);
            return;
        }
        if (name.endsWith("*")) { prefixes.add(name.substring(0, name.length() - 1)); }
        else { names.add(name); }
    }

    private boolean inTab(Item item) {
        if (tabs.isEmpty()) { return false; }
        for (String label : ContentTabs.labels(item)) {
            if (tabs.contains(label)) { return true; }
        }
        return false;
    }

    private boolean named(String name, Set<String> found) {
        if (names.contains(name)) {
            found.add(name);
            return true;
        }
        for (String prefix : prefixes) {
            if (name.startsWith(prefix)) { return true; }
        }
        return false;
    }

    private void item(Item item) {
        items.add(item);
        if (item instanceof ItemBlock) { blocks.add(((ItemBlock) item).getBlock()); }
    }
}
