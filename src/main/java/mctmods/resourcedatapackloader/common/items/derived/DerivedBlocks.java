package mctmods.resourcedatapackloader.common.items.derived;

import mctmods.resourcedatapackloader.common.blocks.IContentBlock;
import mctmods.resourcedatapackloader.common.pack.definitions.blocks.BlockDef;
import mctmods.resourcedatapackloader.common.pack.definitions.blocks.DerivedBlockDef;
import mctmods.resourcedatapackloader.common.pack.definitions.items.DerivedDef;
import mctmods.resourcedatapackloader.common.pack.loading.ContentRegistry;
import mctmods.resourcedatapackloader.common.pack.loading.parsers.ContentParserDerived;
import mctmods.resourcedatapackloader.common.util.ItemSelection;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.Summary;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.regex.Pattern;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.neoforge.event.BlockEntityTypeAddBlocksEvent;
import net.neoforged.neoforge.registries.RegisterEvent;

public final class DerivedBlocks {
    private static final String BLOCK = "block";
    private static final String BLOCK_TAGS = Registries.tagsDirPath(Registries.BLOCK);
    private static final Pattern MINING = Pattern.compile("(minecraft|neoforge):(mineable/.+|needs_[a-z]+_tool|incorrect_for_[a-z]+_tool)");
    private static final Map<ResourceLocation, DerivedBlockDef> PARSED = new LinkedHashMap<>();
    private static final String NAME = "getName()";
    private static final Map<ResourceLocation, Block> MADE = new LinkedHashMap<>();
    private static final Map<Block, Block> BASES = new LinkedHashMap<>();
    private static final Map<ResourceLocation, List<ResourceLocation>> BY_BASE = new LinkedHashMap<>();

    private DerivedBlocks() {}

    public static boolean read(ResourceLocation key, String contents) {
        if (!contents.contains("\"" + BLOCK + "\"")) { return false; }
        JsonObject json = Json.object(key, contents, "block definition");
        if (json == null || !json.has(BLOCK)) { return false; }
        DerivedBlockDef def = ContentParserDerived.block(key, json);
        if (def != null) { PARSED.put(key, def); }
        return true;
    }

    public static void register(RegisterEvent.RegisterHelper<Block> helper) {
        for (DerivedBlockDef def : PARSED.values()) {
            ResourceLocation key = def.key();
            if (!ContentRegistry.available(def.requires(), key)) { continue; }
            if (BuiltInRegistries.BLOCK.containsKey(key)) {
                ContentLog.LOGGER.warn("A block named {} is already registered, skipping the pack definition", key);
                continue;
            }
            DerivedLog.block(key);
            try { build(def, helper); }
            catch (RuntimeException e) { DerivedLog.skip(key, "could not be made", e); }
        }
        if (!MADE.isEmpty()) { Summary.info("blocks.derived", "Registered " + MADE.size() + " derived block(s) from packs"); }
    }

    public static Map<ResourceLocation, Block> made() { return Collections.unmodifiableMap(MADE); }

    public static Map<Block, Block> bases() { return Collections.unmodifiableMap(BASES); }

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

    public static void registerItems(RegisterEvent.RegisterHelper<Item> helper) {
        for (Map.Entry<ResourceLocation, Block> entry : MADE.entrySet()) {
            ResourceLocation key = entry.getKey();
            if (BuiltInRegistries.ITEM.containsKey(key)) {
                ContentLog.LOGGER.warn("An item named {} is already registered, the derived block keeps no item of its own", key);
                continue;
            }
            try { item(key, entry.getValue(), helper); }
            catch (RuntimeException e) { DerivedLog.skip(key, "could not make its item", e); }
        }
    }

    public static void blockEntities(BlockEntityTypeAddBlocksEvent event) {
        if (BASES.isEmpty()) { return; }
        for (BlockEntityType<?> type : BuiltInRegistries.BLOCK_ENTITY_TYPE) { event.modify(type, sharing(type)); }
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

    private static void item(ResourceLocation key, Block block, RegisterEvent.RegisterHelper<Item> helper) {
        Block base = BASES.get(block);
        Item baseItem = base == null ? Items.AIR : base.asItem();
        if (baseItem == Items.AIR) {
            DerivedLog.skip(key, "has no item, because its base {} has no block item", base == null ? "nothing" : BuiltInRegistries.BLOCK.getKey(base));
            return;
        }
        Item made = ItemCopier.copy(baseItem, baseItem.getClass());
        FieldCopy.replace(made, base, block);
        for (Map.Entry<Block, Block> pair : BASES.entrySet()) {
            if (pair.getValue() != base) { FieldCopy.replace(made, pair.getValue(), pair.getKey()); }
        }
        ItemCopier.holder(made);
        helper.register(key, made);
        DerivedBlockDef def = PARSED.get(key);
        ComponentPatch.remember(made, key, new JsonObject(), def == null ? "" : def.derived().name(), false);
        ContentRegistry.addItem(key, made, null, null, null, def == null ? "" : def.creativeTab());
    }

    private static JsonObject returns(DerivedDef derived, ResourceLocation key) {
        if (derived.name().isEmpty()) { return derived.returns(); }
        String bare = NAME.substring(0, NAME.indexOf('('));
        for (Map.Entry<String, JsonElement> entry : derived.returns().entrySet()) {
            if (entry.getKey().startsWith(bare)) {
                ContentLog.LOGGER.warn("Derived {} {} gives both a name and returns for {}, the returns wins", DerivedLog.kind(key), key, bare);
                return derived.returns();
            }
        }
        JsonObject all = new JsonObject();
        for (Map.Entry<String, JsonElement> entry : derived.returns().entrySet()) { all.add(entry.getKey(), entry.getValue()); }
        all.add(NAME, new JsonPrimitive(derived.name()));
        return all;
    }

    private static void build(DerivedBlockDef def, RegisterEvent.RegisterHelper<Block> helper) {
        ResourceLocation key = def.key();
        DerivedDef derived = def.derived();
        Block base = BuiltInRegistries.BLOCK.getOptional(derived.base()).orElse(null);
        if (base == null || base == Blocks.AIR) {
            DerivedLog.skip(key, "is based on {}, which nothing registers", derived.base());
            return;
        }
        if (base instanceof IContentBlock content) {
            BlockDef baseDef = content.getDef();
            if (baseDef.container() != null || baseDef.detector() != null) { ContentLog.LOGGER.warn("Derived block {} is based on {}, a {} block; the copy shares its behavior, but the base keeps the container link and a detector copy fires the base detector name", key, derived.base(), baseDef.container() != null ? "container" : "detector"); }
        }
        List<ItemClassMaker.Override> overrides = ItemOverrides.plan(base.getClass(), key, returns(derived, key), derived.calls(), base);
        Class<?> type = ItemOverrides.makeStored(base.getClass(), key, overrides);
        if (type == null) { return; }
        Block block = BlockCopier.copy(base, type, key);
        ObjectPatch.apply(block, derived.set(), derived.addTo(), key, "");
        BlockCopier.states(base, block);
        BlockCopier.holder(block);
        helper.register(key, block);
        MADE.put(key, block);
        BASES.put(block, base);
        BY_BASE.computeIfAbsent(BuiltInRegistries.BLOCK.getKey(base), id -> new ArrayList<>()).add(key);
    }
}
