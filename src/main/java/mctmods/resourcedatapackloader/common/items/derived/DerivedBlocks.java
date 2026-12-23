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
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.regex.Pattern;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.storage.loot.LootTable;
import net.neoforged.neoforge.event.BlockEntityTypeAddBlocksEvent;
import net.neoforged.neoforge.registries.RegisterEvent;

public final class DerivedBlocks {
    private static final String BLOCK = "block";
    private static final String BLOCK_TAGS = Registries.tagsDirPath(Registries.BLOCK);
    private static final Pattern MINING = Pattern.compile("(minecraft|neoforge):(mineable/.+|needs_[a-z]+_tool|incorrect_for_[a-z]+_tool)");
    private static final String NAME = "getName()";
    private static final Map<Identifier, DerivedBlockDef> PARSED = new LinkedHashMap<>();
    private static final Map<Identifier, Block> MADE = new LinkedHashMap<>();
    private static final Map<Block, Block> BASES = new LinkedHashMap<>();
    private static final Map<Identifier, List<Identifier>> BY_BASE = new LinkedHashMap<>();

    private DerivedBlocks() {}

    public static boolean read(Identifier key, String contents) {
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
            Identifier key = def.key();
            if (!ContentRegistry.available(def.requires(), key)) { continue; }
            if (BuiltInRegistries.BLOCK.containsKey(key)) {
                ContentLog.LOGGER.warn("A block named {} is already registered, skipping the pack definition", key);
                continue;
            }
            DerivedLog.block(key);
            try {
                if (build(def, helper)) { made++; }
            }
            catch (RuntimeException e) { DerivedLog.skip(key, "could not be made", e); }
        }
        if (made > 0) { Summary.info("blocks.derived", "Registered " + made + " derived block(s) from packs"); }
        return made;
    }

    public static Map<Block, Block> bases() { return Collections.unmodifiableMap(BASES); }

    public static ResourceKey<LootTable> lootTable(Identifier key) { return ResourceKey.create(Registries.LOOT_TABLE, key.withPrefix("blocks/")); }

    public static boolean carries(Item item) { return item instanceof BlockItem blockItem && BASES.containsKey(blockItem.getBlock()); }

    public static <T> void tags(String directory, Map<Identifier, List<T>> built, Function<Identifier, Optional<? extends T>> lookup) {
        if (BY_BASE.isEmpty() || !BLOCK_TAGS.equals(directory)) { return; }
        for (Map.Entry<Identifier, List<T>> tag : built.entrySet()) {
            if (!MINING.matcher(tag.getKey().toString()).matches()) { continue; }
            List<T> members = new ArrayList<>(tag.getValue());
            int before = members.size();
            for (int i = 0; i < members.size(); i++) {
                for (Identifier id : BY_BASE.getOrDefault(ItemSelection.id(members.get(i)), List.of())) {
                    lookup.apply(id).filter(value -> !members.contains(value)).ifPresent(members::add);
                }
            }
            if (members.size() > before) { tag.setValue(List.copyOf(members)); }
        }
    }

    public static int registerItems(RegisterEvent.RegisterHelper<Item> helper) {
        int made = 0;
        for (Map.Entry<Identifier, Block> entry : MADE.entrySet()) {
            Identifier key = entry.getKey();
            if (BuiltInRegistries.ITEM.containsKey(key)) {
                ContentLog.LOGGER.warn("An item named {} is already registered, the derived block keeps no item of its own", key);
                continue;
            }
            try {
                if (item(key, entry.getValue(), helper)) { made++; }
            }
            catch (RuntimeException e) { DerivedLog.skip(key, "could not make its item", e); }
        }
        return made;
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

    private static boolean item(Identifier key, Block block, RegisterEvent.RegisterHelper<Item> helper) {
        Block base = BASES.get(block);
        Item item = base == null ? Items.AIR : base.asItem();
        if (item == Items.AIR) {
            DerivedLog.skip(key, "has no item, because its base {} has no block item", base == null ? "nothing" : BuiltInRegistries.BLOCK.getKey(base));
            return false;
        }
        DerivedBlockDef def = PARSED.get(key);
        Item made = BlockCopier.item(item, key, def == null ? "" : def.derived().name());
        FieldCopy.replace(made, base, block);
        for (Map.Entry<Block, Block> pair : BASES.entrySet()) {
            if (pair.getValue() != base) { FieldCopy.replace(made, pair.getValue(), pair.getKey()); }
        }
        helper.register(key, made);
        ContentRegistry.addItem(key, made, null, null, null, def == null ? "" : def.creativeTab());
        return true;
    }

    private static JsonObject returns(JsonObject returns, String name, Identifier key) {
        if (name.isEmpty()) { return returns; }
        String bare = NAME.substring(0, NAME.indexOf('('));
        for (Map.Entry<String, JsonElement> entry : returns.entrySet()) {
            if (entry.getKey().startsWith(bare)) {
                ContentLog.LOGGER.warn("Derived {} {} gives both a name and returns for {}, the returns wins", DerivedLog.kind(key), key, bare);
                return returns;
            }
        }
        JsonObject all = new JsonObject();
        for (Map.Entry<String, JsonElement> entry : returns.entrySet()) { all.add(entry.getKey(), entry.getValue()); }
        all.add(NAME, new JsonPrimitive(name));
        return all;
    }

    private static boolean build(DerivedBlockDef def, RegisterEvent.RegisterHelper<Block> helper) {
        Identifier key = def.key();
        DerivedDef derived = def.derived();
        Block base = BuiltInRegistries.BLOCK.getOptional(derived.base()).orElse(null);
        if (base == null || base == Blocks.AIR) {
            DerivedLog.skip(key, "is based on {}, which nothing registers", derived.base());
            return false;
        }
        if (base instanceof IContentBlock content) {
            BlockDef baseDef = content.getDef();
            if (baseDef.container() != null || baseDef.detector() != null) { ContentLog.LOGGER.warn("Derived block {} is based on {}, a {} block; the copy shares its behavior, but the base keeps the container link and a detector copy fires the base detector name", key, derived.base(), baseDef.container() != null ? "container" : "detector"); }
        }
        List<ItemClassMaker.Override> overrides = ItemOverrides.plan(base.getClass(), key, returns(derived.returns(), derived.name(), key), derived.calls(), base);
        Class<?> type = ItemOverrides.makeStored(base.getClass(), key, overrides);
        if (type == null) { return false; }
        Block block = BlockCopier.copy(base, type, key);
        ObjectPatch.apply(block, derived.set(), derived.addTo(), key, "");
        BlockCopier.attach(base, block);
        BlockCopier.ownLoot(base, block, key);
        helper.register(key, block);
        MADE.put(key, block);
        BASES.put(block, base);
        BY_BASE.computeIfAbsent(BuiltInRegistries.BLOCK.getKey(base), _ -> new ArrayList<>()).add(key);
        return true;
    }
}
