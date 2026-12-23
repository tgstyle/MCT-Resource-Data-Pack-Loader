package mctmods.resourcedatapackloader.core.registration;

import mctmods.resourcedatapackloader.ResourceDataPackLoader;
import mctmods.resourcedatapackloader.common.banners.ContentBanners;
import mctmods.resourcedatapackloader.common.bells.ContentBells;
import mctmods.resourcedatapackloader.common.blocks.ContentOverrides;
import mctmods.resourcedatapackloader.common.blocks.IContentSoil;
import mctmods.resourcedatapackloader.common.blocks.compress.CompressedOrder;
import mctmods.resourcedatapackloader.common.blocks.compress.ContentCompressables;
import mctmods.resourcedatapackloader.common.blocks.fluid.ContentFluids;
import mctmods.resourcedatapackloader.common.containers.ContentContainers;
import mctmods.resourcedatapackloader.common.dimension.ContentDimensions;
import mctmods.resourcedatapackloader.common.enchantments.ContentEnchantments;
import mctmods.resourcedatapackloader.common.enchantments.TableLapis;
import mctmods.resourcedatapackloader.common.entities.ContentEntityTypes;
import mctmods.resourcedatapackloader.common.entities.EntityStorage;
import mctmods.resourcedatapackloader.common.entities.spawning.ContentEntityOverrideSpawns;
import mctmods.resourcedatapackloader.common.entities.spawning.ContentEntitySpawns;
import mctmods.resourcedatapackloader.common.exposures.ContentExposures;
import mctmods.resourcedatapackloader.common.generated.ContentGenerated;
import mctmods.resourcedatapackloader.common.items.ContentPotionItem;
import mctmods.resourcedatapackloader.common.items.MovedTabs;
import mctmods.resourcedatapackloader.common.items.derived.DerivedBlocks;
import mctmods.resourcedatapackloader.common.items.derived.DerivedItems;
import mctmods.resourcedatapackloader.common.ownership.OwnedBlocksStore;
import mctmods.resourcedatapackloader.common.pack.definitions.blocks.BlockDef;
import mctmods.resourcedatapackloader.common.pack.definitions.blocks.BlockVariant;
import mctmods.resourcedatapackloader.common.pack.definitions.items.ItemDef;
import mctmods.resourcedatapackloader.common.pack.definitions.items.ItemVariant;
import mctmods.resourcedatapackloader.common.pack.definitions.items.TabDef;
import mctmods.resourcedatapackloader.common.pack.loading.ContentRegistry;
import mctmods.resourcedatapackloader.common.portways.ContentPortways;
import mctmods.resourcedatapackloader.common.potions.ContentPotions;
import mctmods.resourcedatapackloader.common.recipes.FireworkRecipeFactories;
import mctmods.resourcedatapackloader.common.sounds.ContentSounds;
import mctmods.resourcedatapackloader.common.stacks.ContentStacks;
import mctmods.resourcedatapackloader.common.trades.ContentVillagers;
import mctmods.resourcedatapackloader.common.types.ContentBlockTypes;
import mctmods.resourcedatapackloader.common.types.ContentItemTypes;
import mctmods.resourcedatapackloader.common.util.ContentAttributes;
import mctmods.resourcedatapackloader.common.util.ContentMaterials;
import mctmods.resourcedatapackloader.common.util.worldgen.LegacyTerrainShape;
import mctmods.resourcedatapackloader.common.worldgen.biome.ContentBiomeControl;
import mctmods.resourcedatapackloader.common.worldgen.biome.ContentBiomes;
import mctmods.resourcedatapackloader.common.worldgen.biome.ContentListBiomes;
import mctmods.resourcedatapackloader.common.worldgen.carver.ContentCaveRegions;
import mctmods.resourcedatapackloader.common.worldgen.feature.ContentCaveStructureFeature;
import mctmods.resourcedatapackloader.common.worldgen.feature.ContentOptionFeatures;
import mctmods.resourcedatapackloader.common.worldgen.feature.ContentOreControl;
import mctmods.resourcedatapackloader.common.worldgen.feature.ContentSkyStoneFeature;
import mctmods.resourcedatapackloader.common.worldgen.feature.shape.ContentCoverFeature;
import mctmods.resourcedatapackloader.common.worldgen.feature.shape.ContentShapeFeature;
import mctmods.resourcedatapackloader.common.worldgen.feature.tree.ContentTreeStore;
import mctmods.resourcedatapackloader.common.worldgen.placement.ContentChunkTokens;
import mctmods.resourcedatapackloader.common.worldgen.placement.ContentGeneratorControl;
import mctmods.resourcedatapackloader.common.worldgen.placement.ContentSpreadPlacement;
import mctmods.resourcedatapackloader.common.worldgen.placement.SeaLevelFilter;
import mctmods.resourcedatapackloader.common.worldgen.placement.ContentStructureRings;
import mctmods.resourcedatapackloader.common.worldgen.placement.ContentStructureSpread;
import mctmods.resourcedatapackloader.common.worldgen.placement.ContentWorldgen;
import mctmods.resourcedatapackloader.common.worldgen.structure.ContentStructureControl;
import mctmods.resourcedatapackloader.common.worldgen.structure.city.ContentCity;
import mctmods.resourcedatapackloader.common.worldgen.structure.city.ContentCityStructure;
import mctmods.resourcedatapackloader.common.worldgen.structure.city.piece.ContentCityBulbPiece;
import mctmods.resourcedatapackloader.common.worldgen.structure.city.piece.ContentCityCapPiece;
import mctmods.resourcedatapackloader.common.worldgen.structure.city.piece.ContentCityDeckPiece;
import mctmods.resourcedatapackloader.common.worldgen.structure.city.piece.ContentCityDecorPiece;
import mctmods.resourcedatapackloader.common.worldgen.structure.city.piece.ContentCityFarmPiece;
import mctmods.resourcedatapackloader.common.worldgen.structure.city.piece.ContentCityIntersectPiece;
import mctmods.resourcedatapackloader.common.worldgen.structure.city.piece.ContentCityLampPiece;
import mctmods.resourcedatapackloader.common.worldgen.structure.city.piece.ContentCityPiece;
import mctmods.resourcedatapackloader.common.worldgen.structure.city.piece.ContentCityPierPiece;
import mctmods.resourcedatapackloader.common.worldgen.structure.city.piece.ContentCityPlazaPiece;
import mctmods.resourcedatapackloader.common.worldgen.structure.city.piece.ContentCityPlotPiece;
import mctmods.resourcedatapackloader.common.worldgen.structure.city.piece.ContentCityRailPiece;
import mctmods.resourcedatapackloader.common.worldgen.structure.city.piece.ContentCitySewerHatchPiece;
import mctmods.resourcedatapackloader.common.worldgen.structure.city.piece.ContentCitySewerLoopPiece;
import mctmods.resourcedatapackloader.common.worldgen.structure.city.piece.ContentCitySewerPiece;
import mctmods.resourcedatapackloader.common.worldgen.structure.city.piece.ContentCityStairsPiece;
import mctmods.resourcedatapackloader.common.worldgen.structure.city.piece.ContentCityStampPiece;
import mctmods.resourcedatapackloader.common.worldgen.structure.city.piece.ContentCityStationPiece;
import mctmods.resourcedatapackloader.common.worldgen.structure.city.piece.ContentCityWellPiece;
import mctmods.resourcedatapackloader.common.worldgen.structure.city.plot.ContentPlotPoolElement;
import mctmods.resourcedatapackloader.common.worldgen.structure.dungeon.ContentDungeonStructure;
import mctmods.resourcedatapackloader.common.worldgen.structure.dungeon.ContentDungeons;
import mctmods.resourcedatapackloader.common.worldgen.structure.dungeon.DungeonPiece;
import mctmods.resourcedatapackloader.common.worldgen.structure.map.ContentMapPiece;
import mctmods.resourcedatapackloader.common.worldgen.structure.map.ContentMapSignPiece;
import mctmods.resourcedatapackloader.common.worldgen.structure.map.ContentMapStructure;
import mctmods.resourcedatapackloader.common.worldgen.structure.map.ContentStructureMaps;
import mctmods.resourcedatapackloader.common.worldgen.surface.ContentFlatSource;
import mctmods.resourcedatapackloader.common.worldgen.surface.ContentLegacyFactorFunction;
import mctmods.resourcedatapackloader.common.worldgen.surface.ContentLegacyNoiseFunction;
import mctmods.resourcedatapackloader.common.worldgen.surface.ContentLegacyOffsetFunction;
import mctmods.resourcedatapackloader.common.worldgen.surface.ContentSkyLand;
import mctmods.resourcedatapackloader.common.worldgen.surface.ContentSkyLandFunction;
import mctmods.resourcedatapackloader.common.worldgen.surface.ContentWorldShape;
import mctmods.resourcedatapackloader.core.config.Config;
import mctmods.resourcedatapackloader.core.integration.adastra.AdAstraPlanets;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.Summary;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.function.Consumer;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.registries.NeoForgeRegistries;
import net.neoforged.neoforge.registries.RegisterEvent;

public final class ContentEvents {
    private static final Set<ResourceLocation> OWN_TABS = new HashSet<>();

    private ContentEvents() {}

    private static ResourceLocation id(String path) { return ResourceDataPackLoader.id(path); }

    public static void onRegister(RegisterEvent event) {
        event.register(Registries.FEATURE, helper -> {
            helper.register(id(ContentWorldgen.SHAPE_FEATURE), ContentShapeFeature.INSTANCE);
            helper.register(id(ContentCaveRegions.COVER_FEATURE), ContentCoverFeature.INSTANCE);
            helper.register(id(ContentCaveRegions.STRUCTURE_FEATURE), ContentCaveStructureFeature.INSTANCE);
            helper.register(id(ContentCaveRegions.SKY_FEATURE), ContentSkyStoneFeature.INSTANCE);
        });
        event.register(Registries.DENSITY_FUNCTION_TYPE, helper -> {
            helper.register(id(ContentSkyLand.FUNCTION), ContentSkyLandFunction.CODEC.codec());
            helper.register(id(LegacyTerrainShape.NOISE_FUNCTION), ContentLegacyNoiseFunction.CODEC.codec());
            helper.register(id(LegacyTerrainShape.FACTOR_FUNCTION), ContentLegacyFactorFunction.CODEC.codec());
            helper.register(id(LegacyTerrainShape.OFFSET_FUNCTION), ContentLegacyOffsetFunction.CODEC.codec());
        });
        event.register(NeoForgeRegistries.Keys.BIOME_MODIFIER_SERIALIZERS, helper -> {
            helper.register(id(ContentOreControl.ID), ContentOreControl.CODEC);
            helper.register(id(ContentOptionFeatures.ID), ContentOptionFeatures.CODEC);
            helper.register(id(ContentEntitySpawns.ID), ContentEntitySpawns.CODEC);
            helper.register(id(ContentEntityOverrideSpawns.ID), ContentEntityOverrideSpawns.CODEC);
        });
        event.register(Registries.CHUNK_GENERATOR, helper -> helper.register(id(ContentFlatSource.ID), ContentFlatSource.CODEC));
        event.register(Registries.BIOME_SOURCE, helper -> helper.register(id(ContentListBiomes.ID), ContentListBiomes.CODEC));
        event.register(Registries.STRUCTURE_TYPE, helper -> {
            helper.register(id(ContentStructureMaps.MAP_STRUCTURE), ContentMapStructure.TYPE);
            helper.register(id(ContentCity.STRUCTURE), ContentCityStructure.TYPE);
            helper.register(id(ContentDungeons.DUNGEON_STRUCTURE), ContentDungeonStructure.TYPE);
        });
        event.register(Registries.STRUCTURE_POOL_ELEMENT, helper -> helper.register(id(ContentCity.STRUCTURE + "_plot_element"), ContentPlotPoolElement.TYPE));
        event.register(Registries.STRUCTURE_PIECE, helper -> {
            helper.register(id(ContentStructureMaps.MAP_PIECE), ContentMapPiece.TYPE);
            helper.register(id(ContentStructureMaps.MAP_PIECE + "_sign"), ContentMapSignPiece.TYPE);
            helper.register(id(ContentDungeons.DUNGEON_PIECE), DungeonPiece.TYPE);
            helper.register(id(ContentCity.STRUCTURE + "_piece"), ContentCityPiece.TYPE);
            helper.register(id(ContentCity.STRUCTURE + "_plot"), ContentCityPlotPiece.TYPE);
            helper.register(id(ContentCity.STRUCTURE + "_deck"), ContentCityDeckPiece.TYPE);
            helper.register(id(ContentCity.STRUCTURE + "_lamp"), ContentCityLampPiece.TYPE);
            helper.register(id(ContentCity.STRUCTURE + "_rail"), ContentCityRailPiece.TYPE);
            helper.register(id(ContentCity.STRUCTURE + "_farm"), ContentCityFarmPiece.TYPE);
            helper.register(id(ContentCity.STRUCTURE + "_bulb"), ContentCityBulbPiece.TYPE);
            helper.register(id(ContentCity.STRUCTURE + "_cap"), ContentCityCapPiece.TYPE);
            helper.register(id(ContentCity.STRUCTURE + "_pier"), ContentCityPierPiece.TYPE);
            helper.register(id(ContentCity.STRUCTURE + "_intersect"), ContentCityIntersectPiece.TYPE);
            helper.register(id(ContentCity.STRUCTURE + "_decor"), ContentCityDecorPiece.TYPE);
            helper.register(id(ContentCity.STRUCTURE + "_sewer"), ContentCitySewerPiece.TYPE);
            helper.register(id(ContentCity.STRUCTURE + "_sewer_loop"), ContentCitySewerLoopPiece.TYPE);
            helper.register(id(ContentCity.STRUCTURE + "_sewer_hatch"), ContentCitySewerHatchPiece.TYPE);
            helper.register(id(ContentCity.STRUCTURE + "_plaza"), ContentCityPlazaPiece.TYPE);
            helper.register(id(ContentCity.STRUCTURE + "_well"), ContentCityWellPiece.TYPE);
            helper.register(id(ContentCity.STRUCTURE + "_station"), ContentCityStationPiece.TYPE);
            helper.register(id(ContentCity.STRUCTURE + "_stairs"), ContentCityStairsPiece.TYPE);
            helper.register(id(ContentCity.STRUCTURE + "_stamp"), ContentCityStampPiece.TYPE);
        });
        event.register(Registries.STRUCTURE_PLACEMENT, helper -> {
            helper.register(id(ContentWorldgen.SPREAD_PLACEMENT), ContentStructureSpread.TYPE);
            helper.register(id(ContentWorldgen.RINGS_PLACEMENT), ContentStructureRings.TYPE);
        });
        event.register(Registries.PLACEMENT_MODIFIER_TYPE, helper -> {
            helper.register(id(ContentWorldgen.SPREAD_PLACEMENT), ContentSpreadPlacement.TYPE);
            helper.register(id(SeaLevelFilter.ID), SeaLevelFilter.TYPE);
        });
        event.register(Registries.RECIPE_SERIALIZER, helper -> {
            helper.register(id("firework_rocket"), FireworkRecipeFactories.ROCKET);
            helper.register(id("firework_star"), FireworkRecipeFactories.STAR);
        });
        event.register(NeoForgeRegistries.Keys.ATTACHMENT_TYPES, helper -> {
            helper.register(id(ContentWorldgen.RETROGEN_TOKENS), ContentChunkTokens.type());
            helper.register(id("owned_blocks"), OwnedBlocksStore.type());
            helper.register(EntityStorage.KEY, EntityStorage.TYPE);
            helper.register(id("table_lapis"), TableLapis.TYPE);
            helper.register(id("trees"), ContentTreeStore.TREES);
        });
        if (Config.contentOff()) {
            event.register(Registries.ITEM, helper -> generateData());
            return;
        }
        ContentFluids.prepare();
        event.register(Registries.ARMOR_MATERIAL, helper -> ContentMaterials.registerArmor(helper::register));
        event.register(NeoForgeRegistries.Keys.FLUID_TYPES, helper -> ContentFluids.registerTypes(helper::register));
        event.register(Registries.FLUID, helper -> ContentFluids.registerFluids(helper::register));
        event.register(Registries.BLOCK, ContentEvents::registerBlocks);
        event.register(Registries.ITEM, ContentEvents::registerItems);
        event.register(Registries.CREATIVE_MODE_TAB, ContentEvents::registerTabs);
        event.register(Registries.ATTRIBUTE, ContentAttributes::registerOwn);
        event.register(Registries.ENTITY_TYPE, ContentEntityTypes::registerTypes);
        event.register(Registries.BLOCK_ENTITY_TYPE, ContentBanners::register);
        event.register(Registries.BLOCK_ENTITY_TYPE, ContentContainers::register);
        event.register(Registries.BLOCK_ENTITY_TYPE, ContentBells::register);
        event.register(Registries.BLOCK_ENTITY_TYPE, ContentPortways::register);
        event.register(Registries.MENU, ContentContainers::registerMenu);
        event.register(Registries.SOUND_EVENT, ContentSounds::register);
        event.register(Registries.MOB_EFFECT, ContentPotions::registerPotions);
        event.register(Registries.POTION, ContentPotions::registerTypes);
        event.register(Registries.POINT_OF_INTEREST_TYPE, ContentVillagers::registerJobSites);
        event.register(Registries.VILLAGER_PROFESSION, ContentVillagers::registerProfessions);
    }

    private static void registerBlocks(RegisterEvent.RegisterHelper<Block> helper) {
        ContentCompressables.generate();
        int count = registerBlocks(helper, false) + registerBlocks(helper, true);
        ContentFluids.registerBlocks((id, block) -> {
            if (registered(BuiltInRegistries.BLOCK.containsKey(id), "A block", id, "fluid block")) { return; }
            helper.register(id, block);
            if (block.getDef().flammability() > 0 || block.getDef().fireSpread() > 0) { ContentOverrides.flammable(block, block.getDef().fireSpread(), block.getDef().flammability()); }
        });
        DerivedBlocks.register(helper);
        if (count > 0) { Summary.info("content.blocks", "Registered " + count + " block(s) from packs"); }
    }

    private static boolean registered(boolean present, String what, ResourceLocation id, String skipped) {
        if (present) { ContentLog.LOGGER.warn("{} named {} is already registered, skipping the pack {}", what, id, skipped); }
        return present;
    }

    private static int registerBlocks(RegisterEvent.RegisterHelper<Block> helper, boolean modeled) {
        int count = 0;
        for (BlockDef def : ContentRegistry.blockDefs()) {
            if (ContentBlockTypes.borrowsModel(def.type()) != modeled || !ContentRegistry.available(def.requires(), def.key())) { continue; }
            for (BlockVariant variant : def.variants()) {
                if (registered(BuiltInRegistries.BLOCK.containsKey(variant.id()), "A block", variant.id(), "definition")) { continue; }
                for (ContentBlockTypes.Created made : ContentBlockTypes.create(def, variant)) {
                    if (registered(BuiltInRegistries.BLOCK.containsKey(made.id()), "A block", made.id(), "definition")) { continue; }
                    helper.register(made.id(), made.block());
                    ContentRegistry.addBlock(made.id(), made.block(), def, variant, made.role());
                    count++;
                }
            }
        }
        return count;
    }

    private static void registerItems(RegisterEvent.RegisterHelper<Item> helper) {
        int count = 0;
        ContentEntityTypes.registerEggs(helper);
        for (ContentRegistry.BlockEntry entry : new ArrayList<>(ContentRegistry.blocks())) {
            Item item = ContentBlockTypes.item(entry);
            if (item == null || BuiltInRegistries.ITEM.containsKey(entry.id())) { continue; }
            helper.register(entry.id(), item);
            ContentRegistry.addItem(entry.id(), item, null, null, entry, entry.def().creativeTab());
            count++;
        }
        for (ItemDef def : ContentRegistry.itemDefs()) {
            if (!ContentRegistry.available(def.requires(), def.key())) { continue; }
            for (ItemVariant variant : def.variants()) {
                if (registered(BuiltInRegistries.ITEM.containsKey(variant.id()), "An item", variant.id(), "definition")) { continue; }
                Item item = ContentItemTypes.create(def, variant);
                if (item == null) { continue; }
                helper.register(variant.id(), item);
                ContentRegistry.addItem(variant.id(), item, def, variant, null, def.creativeTab());
                count++;
            }
        }
        count += DerivedItems.register(helper);
        DerivedBlocks.registerItems(helper);
        ContentFluids.registerItems((id, item) -> {
            if (registered(BuiltInRegistries.ITEM.containsKey(id), "An item", id, "bucket")) { return; }
            helper.register(id, item);
            for (ContentFluids.Made made : ContentFluids.made()) {
                if (made.bucket == item) { ContentRegistry.addItem(id, item, null, null, null, made.def.creativeTab()); }
            }
        });
        resolveSoils();
        if (count > 0) { Summary.info("content.items", "Registered " + count + " item(s) from packs"); }
        generateData();
    }

    private static void generateData() {
        ContentGenerated.generate();
        ContentEntityTypes.generate();
        ContentExposures.generate();
        ContentBiomes.generate();
        ContentBiomeControl.generate();
        ContentCaveRegions.generate();
        ContentEnchantments.generate();
        ContentOreControl.generate();
        ContentGeneratorControl.load();
        ContentStructureControl.generate();
        ContentStructureMaps.generate();
        ContentDungeons.generate();
        ContentCity.generate();
        ContentWorldShape.generate();
        ContentDimensions.generate();
        AdAstraPlanets.generate();
        ContentWorldgen.generate();
    }

    private static void resolveSoils() {
        for (ContentRegistry.BlockEntry entry : ContentRegistry.blocks()) {
            if (entry.block() instanceof IContentSoil soil) { soil.resolveSoil(entry); }
        }
    }

    private static void registerTabs(RegisterEvent.RegisterHelper<CreativeModeTab> helper) {
        int count = 0;
        for (TabDef def : ContentRegistry.tabDefs()) {
            if (!ContentRegistry.available(def.requires(), def.key())) { continue; }
            helper.register(ResourceKey.create(Registries.CREATIVE_MODE_TAB, def.id()), tab(def.id(), def.key(), def.icon()));
            count++;
        }
        Set<ResourceLocation> undeclared = new LinkedHashSet<>();
        for (ContentRegistry.ItemEntry entry : ContentRegistry.items()) { undeclared(undeclared, entry.tab()); }
        for (String label : ContentEntityTypes.eggTabs().values()) { undeclared(undeclared, label); }
        for (ResourceLocation moved : MovedTabs.named()) { undeclared(undeclared, moved.toString()); }
        for (ResourceLocation named : undeclared) {
            helper.register(ResourceKey.create(Registries.CREATIVE_MODE_TAB, named), tab(named, named, ""));
            count++;
        }
        if (count > 0) { Summary.info("content.tabs", "Registered " + count + " creative tab(s) from packs"); }
    }

    private static void undeclared(Set<ResourceLocation> found, String label) {
        ResourceLocation named = label.isEmpty() ? null : ResourceLocation.tryParse(label);
        if (named == null || "minecraft".equals(named.getNamespace()) || declared(label) || BuiltInRegistries.CREATIVE_MODE_TAB.containsKey(named)) { return; }
        found.add(named);
    }

    private static void eggs(ResourceLocation tab, Consumer<ItemStack> out) {
        ContentEntityTypes.eggTabs().forEach((egg, label) -> {
            if (tab.equals(ResourceLocation.tryParse(label))) { out.accept(new ItemStack(egg)); }
        });
    }

    private static boolean declared(String label) {
        TabDef def = ContentRegistry.tab(label);
        return def != null && ContentRegistry.available(def.requires(), def.key());
    }

    private static CreativeModeTab tab(ResourceLocation id, ResourceLocation source, String declared) {
        OWN_TABS.add(id);
        return CreativeModeTab.builder()
                .title(Component.translatable("itemGroup." + id.getNamespace() + "." + id.getPath().replace('/', '.')))
                .icon(() -> icon(id, source, declared))
                .displayItems((parameters, out) -> {
                    for (ContentRegistry.ItemEntry entry : ContentRegistry.items()) {
                        if (id.equals(ResourceLocation.tryParse(entry.tab()))) {
                            show(entry.item(), out::accept);
                            CompressedOrder.layers(entry.item(), out::accept);
                        }
                    }
                    eggs(id, out::accept);
                })
                .build();
    }

    private static void show(Item item, Consumer<ItemStack> out) {
        if (!(item instanceof ContentPotionItem bottle)) {
            out.accept(new ItemStack(item));
            return;
        }
        for (ItemStack stack : bottle.stacks()) { out.accept(stack.copy()); }
    }

    private static ItemStack icon(ResourceLocation id, ResourceLocation source, String named) {
        ItemStack declared = ContentStacks.parse(source, named, 1);
        if (!declared.isEmpty()) { return declared; }
        for (ContentRegistry.ItemEntry entry : ContentRegistry.items()) {
            if (id.equals(ResourceLocation.tryParse(entry.tab()))) { return new ItemStack(entry.item()); }
        }
        for (Map.Entry<Item, String> egg : ContentEntityTypes.eggTabs().entrySet()) {
            if (id.equals(ResourceLocation.tryParse(egg.getValue()))) { return new ItemStack(egg.getKey()); }
        }
        Item moved = MovedTabs.first(id);
        return new ItemStack(moved == null ? Blocks.STONE.asItem() : moved);
    }

    public static void onBuildTab(BuildCreativeModeTabContentsEvent event) {
        ResourceLocation tab = event.getTabKey().location();
        if (!OWN_TABS.contains(tab)) {
            for (ContentRegistry.ItemEntry entry : ContentRegistry.items()) {
                if (tab.equals(ResourceLocation.tryParse(entry.tab()))) { show(entry.item(), event::accept); }
            }
            eggs(tab, event::accept);
            CompressedOrder.arrange(event);
        }
        MovedTabs.onBuildTab(event);
    }
}
