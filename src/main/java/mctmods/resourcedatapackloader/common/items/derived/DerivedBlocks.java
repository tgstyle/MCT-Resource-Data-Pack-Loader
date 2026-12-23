package mctmods.resourcedatapackloader.common.items.derived;

import mctmods.resourcedatapackloader.common.generated.DerivedBlockAssets;
import mctmods.resourcedatapackloader.common.pack.definitions.blocks.DerivedBlockDef;
import mctmods.resourcedatapackloader.common.pack.definitions.items.DerivedDef;
import mctmods.resourcedatapackloader.common.pack.loading.ContentRegistry;
import mctmods.resourcedatapackloader.common.pack.loading.parsers.ContentParserDerived;
import mctmods.resourcedatapackloader.common.util.ItemSelection;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.Summary;
import mctmods.resourcedatapackloader.core.util.concurrent.Registered;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.function.Function;
import java.util.regex.Pattern;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagManager;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegisterEvent;

public final class DerivedBlocks {
    private static final String BLOCK = "block";
    private static final String BLOCK_TAGS = TagManager.getTagDir(Registries.BLOCK);
    private static final Pattern MINING = Pattern.compile("(minecraft|forge):(mineable/.+|needs_[a-z]+_tool)");
    private static final Map<ResourceLocation, DerivedBlockDef> PARSED = new LinkedHashMap<>();
    private static final Map<ResourceLocation, Block> MADE = new LinkedHashMap<>();
    private static final Map<Block, Block> BASES = new LinkedHashMap<>();
    private static final Set<ResourceLocation> ITEMED = new LinkedHashSet<>();
    private static final Map<ResourceLocation, List<ResourceLocation>> BY_BASE = new LinkedHashMap<>();

    private DerivedBlocks() {}

    public static Map<Block, Block> bases() { return Collections.unmodifiableMap(BASES); }

    public static boolean read(ResourceLocation key, String contents) {
        if (!contents.contains("\"" + BLOCK + "\"")) { return false; }
        JsonObject json = Json.object(key, contents, "block definition");
        if (json == null || !json.has(BLOCK)) { return false; }
        DerivedBlockDef def = ContentParserDerived.block(key, json);
        if (def != null) { PARSED.put(key, def); }
        return true;
    }

    public static int register(RegisterEvent.RegisterHelper<Block> helper) {
        int made = 0;
        for (DerivedBlockDef def : PARSED.values()) {
            ResourceLocation key = def.key();
            if (!ContentRegistry.available(def.requires(), key)) { continue; }
            if (ForgeRegistries.BLOCKS.containsKey(key)) {
                ContentLog.LOGGER.warn("A block named {} is already registered, skipping the pack definition", key);
                continue;
            }
            DerivedLog.block(key);
            try { if (build(def, helper)) { made++; } }
            catch (RuntimeException e) { DerivedLog.skip(key, "could not be made", e); }
        }
        if (made > 0) { Summary.info("blocks.derived", "Registered " + made + " derived block(s) from packs"); }
        return made;
    }

    public static int registerItems(RegisterEvent.RegisterHelper<Item> helper) {
        int made = 0;
        for (Map.Entry<ResourceLocation, Block> entry : MADE.entrySet()) {
            ResourceLocation key = entry.getKey();
            if (ForgeRegistries.ITEMS.containsKey(key)) {
                ContentLog.LOGGER.warn("An item named {} is already registered, the derived block keeps no item of its own", key);
                continue;
            }
            try { if (item(key, entry.getValue(), helper)) { made++; } }
            catch (RuntimeException e) { DerivedLog.skip(key, "could not make its item", e); }
        }
        return made;
    }

    public static <T> void tags(String directory, Map<ResourceLocation, Collection<T>> built, Function<ResourceLocation, Optional<? extends T>> lookup) {
        if (BY_BASE.isEmpty() || !BLOCK_TAGS.equals(directory)) { return; }
        for (Map.Entry<ResourceLocation, Collection<T>> tag : built.entrySet()) {
            if (!MINING.matcher(tag.getKey().toString()).matches()) { continue; }
            List<T> members = new ArrayList<>(tag.getValue());
            int before = members.size();
            for (int i = 0; i < members.size(); i++) {
                for (ResourceLocation id : BY_BASE.getOrDefault(ItemSelection.id(members.get(i)), List.of())) {
                    lookup.apply(id).filter(value -> !members.contains(value)).ifPresent(members::add);
                }
            }
            if (members.size() > before) { tag.setValue(List.copyOf(members)); }
        }
    }

    public static void generate() {
        for (Map.Entry<ResourceLocation, Block> entry : MADE.entrySet()) {
            ResourceLocation key = entry.getKey();
            DerivedBlockAssets.write(key, entry.getValue(), BASES.get(entry.getValue()), ITEMED.contains(key));
        }
    }

    public static void blockEntities() {
        if (BASES.isEmpty()) { return; }
        for (BlockEntityType<?> type : ForgeRegistries.BLOCK_ENTITY_TYPES) {
            Block[] added = sharing(type);
            if (added.length == 0) { continue; }
            Set<Block> all = new HashSet<>(type.validBlocks);
            Collections.addAll(all, added);
            type.validBlocks = all;
        }
    }

    private static Block[] sharing(BlockEntityType<?> type) {
        List<Block> found = new ArrayList<>();
        for (Block made : BASES.keySet()) {
            Block root = made;
            while (BASES.containsKey(root)) { root = BASES.get(root); }
            if (type.isValid(root.defaultBlockState())) { found.add(made); }
        }
        return found.toArray(Block[]::new);
    }

    private static boolean item(ResourceLocation key, Block block, RegisterEvent.RegisterHelper<Item> helper) {
        Block base = BASES.get(block);
        Item item = base == null ? Items.AIR : base.asItem();
        if (item == Items.AIR) {
            DerivedLog.skip(key, "has no item, because its base {} has no block item", base == null ? "nothing" : ForgeRegistries.BLOCKS.getKey(base));
            return false;
        }
        ResourceLocation owner = ResourceLocation.fromNamespaceAndPath(key.getNamespace(), key.getPath() + "_item");
        DerivedLog.block(owner);
        DerivedBlockDef def = PARSED.get(key);
        DerivedDef named = new DerivedDef(def.derived().base(), new JsonObject(), new JsonObject(), new JsonObject(), null, def.derived().name());
        JsonObject returns = DerivedItems.returns(named, owner, DerivedItems.DISPLAY_NAME + "(ItemStack)");
        Class<?> type = ItemOverrides.makeStored(item.getClass(), owner, ItemOverrides.plan(item.getClass(), owner, returns, item));
        if (type == null) { return false; }
        Item made = ItemCopier.copy(item, type, key);
        FieldCopy.replace(made, base, block);
        for (Map.Entry<Block, Block> pair : BASES.entrySet()) {
            if (pair.getValue() != base) { FieldCopy.replace(made, pair.getValue(), pair.getKey()); }
        }
        ItemCopier.attach(made);
        try { helper.register(key, made); }
        catch (RuntimeException e) {
            ItemCopier.release(made);
            throw e;
        }
        ContentRegistry.addItem(key, made, null, null, null, def.creativeTab());
        ITEMED.add(key);
        return true;
    }

    private static boolean build(DerivedBlockDef def, RegisterEvent.RegisterHelper<Block> helper) {
        ResourceLocation key = def.key();
        DerivedDef derived = def.derived();
        Block base = Registered.find(ForgeRegistries.BLOCKS, derived.base());
        if (base == null) {
            DerivedLog.skip(key, "is based on {}, which nothing registers", derived.base());
            return false;
        }
        ContentRegistry.BlockEntry packed = ContentRegistry.entry(base);
        if (packed != null && (packed.def().container() != null || packed.def().detector() != null)) { ContentLog.LOGGER.warn("Derived block {} is based on {}, a {} block; the copy shares its behavior, but the base keeps the container link and a detector copy fires the base detector name", key, derived.base(), packed.def().container() != null ? "container" : "detector"); }
        List<ItemClassMaker.Override> overrides = ItemOverrides.plan(base.getClass(), key, DerivedItems.returns(derived, key, DerivedItems.DISPLAY_NAME + "()"), derived.calls(), base);
        Class<?> type = ItemOverrides.makeStored(base.getClass(), key, overrides);
        if (type == null) { return false; }
        Block block = BlockCopier.copy(base, type, key);
        ObjectPatch.apply(block, derived.set(), derived.addTo(), key, "");
        BlockCopier.attach(block);
        try { helper.register(key, block); }
        catch (RuntimeException e) {
            BlockCopier.release(block);
            throw e;
        }
        MADE.put(key, block);
        BASES.put(block, base);
        BY_BASE.computeIfAbsent(ForgeRegistries.BLOCKS.getKey(base), id -> new ArrayList<>()).add(key);
        return true;
    }
}
