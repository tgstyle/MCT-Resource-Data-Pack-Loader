package mctmods.resourcedatapackloader.common.pack.definitions;

import mctmods.resourcedatapackloader.common.pack.loading.PackFolders;
import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.pack.loading.RDPLPack;
import mctmods.resourcedatapackloader.core.config.Config;
import mctmods.resourcedatapackloader.core.util.ContentLog;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import javax.annotation.Nullable;

public final class PackReport {
    private PackReport() {}

    public static void warnAboutDisabledFeatures(List<RDPLPack> packs) {
        for (String folder : PackFolders.listed()) {
            if (!PackFolders.SWITCHABLE.contains(folder)) { ContentLog.LOGGER.warn("content.foldersOff lists '{}', which is not a folder that can be switched off, so it does nothing; the folders are {}", folder, String.join(", ", PackFolders.SWITCHABLE)); }
        }
        if (packs.isEmpty()) { return; }
        List<String[]> off = new ArrayList<>();
        clientSide(off, Config.content.load, "content.load", PackManager.BLOCKS, PackManager.ITEMS, PackManager.FLUIDS, PackManager.MATERIALS);
        clientSide(off, Config.content.sounds, "content.sounds", PackManager.SOUNDS);
        collect(off, Config.content.fuels, "content.fuels", PackManager.JSON, PackManager.FUELS);
        collect(off, Config.content.breeding, "content.breeding", PackManager.JSON, PackManager.BREEDING);
        clientSide(off, Config.content.tooltips, "content.tooltips", PackManager.TOOLTIPS);
        collect(off, Config.content.oreDictionary, "content.oreDictionary", PackManager.JSON, PackManager.OREDICT);
        collect(off, Config.content.disabled, "content.disabled", PackManager.JSON, PackManager.DISABLED);
        collect(off, Config.content.itemLocks, "content.itemLocks", PackManager.JSON, PackManager.ITEM_LOCKS);
        collect(off, Config.content.load, "content.load", PackManager.JSON, PackManager.GATES, PackManager.CARDS, PackManager.DIALOGS, PackManager.WORLDINTRO, PackManager.FLUID_RULES, PackManager.KEYBINDS);
        clientSide(off, Config.content.load, "content.load", PackManager.WORLDTEMPLATES, PackManager.SYNCDATA, PackManager.HUD, PackManager.MOD_NAMES, PackManager.VIEWER, PackManager.SCRIPTS + "/client");
        collect(off, Config.content.fluidRules, "content.fluidRules", PackManager.JSON, PackManager.FLUID_RULES);
        collect(off, Config.recipes.swaps, "recipes.swaps", PackManager.JSON, PackManager.RECIPE_SWAPS, PackManager.CRAFT_RULES);
        collect(off, Config.content.overrides, "content.overrides", PackManager.JSON, PackManager.OVERRIDES, PackManager.ENTITY_OVERRIDES);
        collect(off, Config.content.weights, "content.weights", PackManager.JSON, PackManager.WEIGHTS);
        for (String folder : PackFolders.SWITCHABLE) {
            if (PackFolders.off(folder)) { because(off, false, "content.foldersOff lists " + folder, PackManager.JSON, folder); }
        }
        clientSide(off, Config.content.potions, "content.potions", PackManager.POTIONS, PackManager.POTION_TYPES);
        clientSide(off, Config.content.enchantments, "content.enchantments", PackManager.ENCHANTMENTS);
        collect(off, Config.content.brewing, "content.brewing", PackManager.JSON, PackManager.BREWING);
        clientSide(off, Config.content.villagers, "content.villagers", PackManager.VILLAGERS);
        collect(off, Config.content.villagers, "content.villagers", PackManager.JSON, PackManager.TRADES);
        clientSide(off, Config.content.biomes, "content.biomes", PackManager.BIOMES);
        clientSide(off, Config.content.dimensions, "content.dimensions", PackManager.DIMENSIONS, PackManager.CELESTIAL);
        collect(off, Config.content.villages, "content.villages", PackManager.JSON, PackManager.VILLAGES);
        clientSide(off, Config.content.entities, "content.entities", PackManager.ENTITIES);
        collect(off, Config.content.hardness, "content.hardness", PackManager.JSON, PackManager.HARDNESS);
        collect(off, Config.recipes.furnace, "recipes.furnace", PackManager.JSON, PackManager.FURNACE);
        collect(off, Config.recipes.removals, "recipes.removals", PackManager.JSON, PackManager.RECIPE_REMOVALS);
        collect(off, Config.data.lootInjections, "data.lootInjections", PackManager.JSON, PackManager.LOOT_INJECTIONS);
        collect(off, Config.data.lootRemovals, "data.lootRemovals", PackManager.JSON, PackManager.LOOT_REMOVALS);
        collect(off, Config.data.mobDrops, "data.mobDrops", PackManager.JSON, PackManager.MOB_DROPS);
        collect(off, Config.data.blockDrops, "data.blockDrops", PackManager.JSON, PackManager.BLOCK_DROPS);
        collect(off, Config.data.anvils, "data.anvils", PackManager.JSON, PackManager.ANVILS);
        collect(off, Config.data.affixes, "data.affixes", PackManager.JSON, PackManager.AFFIXES, PackManager.GEMS);
        collect(off, Config.data.enchanting, "data.enchanting", PackManager.JSON, PackManager.ENCHANTING);
        collect(off, Config.data.playerLoot, "data.playerLoot", PackManager.JSON, PackManager.PLAYER_LOOT);
        collect(off, Config.data.soulbound, "data.soulbound", PackManager.JSON, PackManager.SOULBOUND);
        collect(off, Config.data.registryRemaps, "data.registryRemaps", PackManager.JSON, PackManager.REGISTRY_REMAP);
        collect(off, Config.worldgen.load, "worldgen.load", PackManager.JSON, PackManager.WORLDGEN);
        collect(off, Config.data.functions, "data.functions", PackManager.MCFUNCTION, PackManager.FUNCTIONS);
        if (off.isEmpty()) { return; }
        for (RDPLPack pack : packs) {
            for (String[] entry : off) {
                int count = pack.count(entry[0], entry[1]);
                if (count == 0) { continue; }
                ContentLog.LOGGER.warn("Pack '{}' provides {} {} file(s), but {}, so they do nothing", pack.getName(), count, entry[0], entry[2]);
            }
        }
    }

    private static void collect(List<String[]> off, boolean enabled, String setting, String ext, String... types) { because(off, enabled, setting + " is off in the config", ext, types); }

    private static void clientSide(List<String[]> off, boolean enabled, String setting, String... types) {
        if (Config.content.vanillaClients) { return; }
        collect(off, enabled, setting, PackManager.JSON, types);
    }

    private static void because(List<String[]> off, boolean enabled, String reason, String ext, String... types) {
        if (enabled) { return; }
        for (String type : types) { off.add(new String[] { type, ext, reason }); }
    }

    public static void report(List<RDPLPack> packs, @Nullable Path root) {
        if (packs.isEmpty()) {
            ContentLog.LOGGER.info("No packs found in {}", root);
            return;
        }
        int fromMods = 0;
        for (RDPLPack pack : packs) {
            if (pack.isFromMod()) { fromMods++; }
        }
        ContentLog.LOGGER.info("Loaded {} pack(s) from {}, lowest priority first{}", packs.size(), root,
                fromMods == 0 ? "" : ", " + fromMods + " of them shipped inside a mod jar and listed in config/mods.json");
        if (Config.content.vanillaClients) {
            for (RDPLPack pack : packs) {
                for (String folder : Arrays.asList(PackManager.BLOCKS, PackManager.ITEMS, PackManager.FLUIDS, PackManager.MATERIALS, PackManager.TABS, PackManager.SOUNDS, PackManager.POTIONS, PackManager.POTION_TYPES, PackManager.ENCHANTMENTS, PackManager.VILLAGERS, PackManager.BIOMES, PackManager.DIMENSIONS, PackManager.CELESTIAL, PackManager.ENTITIES, PackManager.TOOLTIPS, PackManager.HUD, PackManager.MOD_NAMES, PackManager.VIEWER, PackManager.SCRIPTS + "/client")) {
                    List<String> skipped = pack.files(folder, PackManager.JSON);
                    if (skipped.isEmpty()) { continue; }
                    ContentLog.LOGGER.warn("Pack '{}' provides {} {} file(s), skipped because content.vanillaClients is on: {}", pack.getName(), skipped.size(), folder, String.join(", ", skipped));
                }
            }
        }
        if (!Config.packs.logContents) { return; }
        for (RDPLPack pack : packs) {
            String priority = pack.getPriority() >= 0 ? " priority=" + pack.getPriority() : "";
            String tier = (pack.isOverriding() ? " overriding" : "") + (pack.isFromMod() ? " from a mod jar" : "");
            ContentLog.LOGGER.debug("  '{}'{}{}: files={} namespaces={} advancements={} loot_tables={} recipes={} functions={} remaps={} blocks={} items={} fluids={} furnace={} worldgen={} fuels={} oredict={} sounds={} recipe_removals={} materials={} loot_injections={} player_loot={} tabs={} potions={} potion_types={} brewing={} villagers={} trades={} biomes={} villages={} entities={} hardness={}",
                    pack.getName(), priority, tier, pack.getFileCount(), pack.getNamespaces(), pack.count(PackManager.ADVANCEMENTS, PackManager.JSON), pack.count(PackManager.LOOT_TABLES, PackManager.JSON), pack.count(PackManager.RECIPES, PackManager.JSON), pack.count(PackManager.FUNCTIONS, PackManager.MCFUNCTION), pack.count(PackManager.REGISTRY_REMAP, PackManager.JSON), pack.count(PackManager.BLOCKS, PackManager.JSON), pack.count(PackManager.ITEMS, PackManager.JSON), pack.count(PackManager.FLUIDS, PackManager.JSON), pack.count(PackManager.FURNACE, PackManager.JSON), pack.count(PackManager.WORLDGEN, PackManager.JSON), pack.count(PackManager.FUELS, PackManager.JSON), pack.count(PackManager.OREDICT, PackManager.JSON), pack.count(PackManager.SOUNDS, PackManager.JSON), pack.count(PackManager.RECIPE_REMOVALS, PackManager.JSON), pack.count(PackManager.MATERIALS, PackManager.JSON), pack.count(PackManager.LOOT_INJECTIONS, PackManager.JSON), pack.count(PackManager.PLAYER_LOOT, PackManager.JSON), pack.count(PackManager.TABS, PackManager.JSON), pack.count(PackManager.POTIONS, PackManager.JSON), pack.count(PackManager.POTION_TYPES, PackManager.JSON), pack.count(PackManager.BREWING, PackManager.JSON), pack.count(PackManager.VILLAGERS, PackManager.JSON), pack.count(PackManager.TRADES, PackManager.JSON), pack.count(PackManager.BIOMES, PackManager.JSON), pack.count(PackManager.VILLAGES, PackManager.JSON), pack.count(PackManager.ENTITIES, PackManager.JSON), pack.count(PackManager.HARDNESS, PackManager.JSON));
        }
    }
}
