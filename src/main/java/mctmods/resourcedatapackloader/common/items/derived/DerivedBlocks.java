package mctmods.resourcedatapackloader.common.items.derived;

import mctmods.resourcedatapackloader.common.blocks.ContentSetup;
import mctmods.resourcedatapackloader.common.blocks.IContentBlock;
import mctmods.resourcedatapackloader.common.pack.definitions.blocks.BlockDef;
import mctmods.resourcedatapackloader.common.pack.definitions.blocks.DerivedBlockDef;
import mctmods.resourcedatapackloader.common.pack.definitions.items.DerivedDef;
import mctmods.resourcedatapackloader.common.pack.loading.ContentOwners;
import mctmods.resourcedatapackloader.common.pack.loading.ContentRegistry;
import mctmods.resourcedatapackloader.common.pack.loading.parsers.ContentParserDerived;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.Registries;
import mctmods.resourcedatapackloader.core.util.Summary;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.block.Block;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraftforge.registries.IForgeRegistry;

public final class DerivedBlocks {
    private static final String BLOCK = "block";
    private static final String LOCALIZED_NAME = "getLocalizedName()";
    private static final Map<ResourceLocation, DerivedBlockDef> PARSED = new LinkedHashMap<>();
    private static final Map<ResourceLocation, Block> MADE = new LinkedHashMap<>();
    private static final Map<Block, Block> BASES = new LinkedHashMap<>();

    private DerivedBlocks() {}

    public static boolean read(ResourceLocation key, String contents) {
        if (!contents.contains("\"" + BLOCK + "\"")) { return false; }
        JsonObject json = Json.object(key, contents, "block definition");
        if (json == null || !json.has(BLOCK)) { return false; }
        DerivedBlockDef def = ContentParserDerived.block(key, json);
        if (def != null) { PARSED.put(key, def); }
        return true;
    }

    public static Map<ResourceLocation, Block> register(IForgeRegistry<Block> registry) {
        for (DerivedBlockDef def : PARSED.values()) {
            ResourceLocation key = def.key;
            if (!ContentRegistry.available(def.requires, key)) { continue; }
            if (ForgeRegistries.BLOCKS.containsKey(key)) {
                ContentLog.LOGGER.warn("A block named {} is already registered, skipping the pack definition", key);
                continue;
            }
            DerivedLog.block(key);
            ContentOwners.as(key.getNamespace(), () -> {
                try { build(def, registry); }
                catch (RuntimeException e) { DerivedLog.skip(key, "could not be made", e); }
            });
        }
        if (!MADE.isEmpty()) { Summary.info("blocks.derived", "Registered " + MADE.size() + " derived block(s) from packs"); }
        return Collections.unmodifiableMap(MADE);
    }

    public static Map<Block, Block> bases() { return Collections.unmodifiableMap(BASES); }

    static void registerItems(IForgeRegistry<Item> registry) {
        for (Map.Entry<ResourceLocation, Block> entry : MADE.entrySet()) {
            ResourceLocation key = entry.getKey();
            if (ForgeRegistries.ITEMS.containsKey(key)) {
                ContentLog.LOGGER.warn("An item named {} is already registered, the derived block keeps no item of its own", key);
                continue;
            }
            ContentOwners.as(key.getNamespace(), () -> {
                try { item(key, entry.getValue(), registry); }
                catch (RuntimeException e) { DerivedLog.skip(key, "could not make its item", e); }
            });
        }
    }

    private static void build(DerivedBlockDef def, IForgeRegistry<Block> registry) {
        ResourceLocation key = def.key;
        DerivedDef derived = def.derived;
        Block base = Registries.find(ForgeRegistries.BLOCKS, derived.base);
        if (base == null) {
            DerivedLog.skip(key, "is based on {}, which nothing registers", derived.base);
            return;
        }
        if (base instanceof IContentBlock) {
            BlockDef baseDef = ((IContentBlock) base).getDef();
            if (baseDef.container != null || baseDef.detector != null) { ContentLog.LOGGER.warn("Derived block {} is based on {}, a {} block; the copy shares its behavior, but the base keeps the container link and a detector copy fires the base detector name", key, derived.base, baseDef.container != null ? "container" : "detector"); }
        }
        List<ItemClassMaker.Override> overrides = ItemOverrides.plan(base.getClass(), key, DerivedItems.returns(derived.returns, derived.name, LOCALIZED_NAME, key), derived.calls, base);
        Class<?> type = ItemOverrides.makeStored(base.getClass(), key, overrides);
        if (type == null) { return; }
        Block block = BlockCopier.copy(base, type, key);
        ObjectPatch.apply(block, derived.set, derived.addTo, key, "");
        ContentSetup.apply(block, def.creativeTab);
        registry.register(block);
        MADE.put(key, block);
        BASES.put(block, base);
    }

    private static void item(ResourceLocation key, Block block, IForgeRegistry<Item> registry) {
        Block base = BASES.get(block);
        Item item = base == null ? Items.AIR : Item.getItemFromBlock(base);
        if (item == Items.AIR) {
            DerivedLog.skip(key, "has no item, because its base {} has no block item", base == null ? "nothing" : base.getRegistryName());
            return;
        }
        ResourceLocation owner = new ResourceLocation(key.getNamespace(), key.getPath() + "_item");
        DerivedLog.block(owner);
        DerivedBlockDef def = PARSED.get(key);
        JsonObject returns = DerivedItems.returns(new JsonObject(), def == null ? "" : def.derived.name, DerivedItems.DISPLAY_NAME, owner);
        Class<?> type = ItemOverrides.makeStored(item.getClass(), owner, ItemOverrides.plan(item.getClass(), owner, returns, item));
        if (type == null) { return; }
        Item made = ItemCopier.copy(item, type, key);
        FieldCopy.replace(made, base, block);
        for (Map.Entry<Block, Block> pair : BASES.entrySet()) {
            if (pair.getValue() != base) { FieldCopy.replace(made, pair.getValue(), pair.getKey()); }
        }
        registry.register(made);
    }
}
