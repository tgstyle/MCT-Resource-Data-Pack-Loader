package mctmods.resourcedatapackloader.common.pack.definitions;

import mctmods.resourcedatapackloader.common.pack.loading.ModPacks;
import mctmods.resourcedatapackloader.common.pack.loading.PackFolders;
import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.pack.loading.RDPLPack;
import mctmods.resourcedatapackloader.core.config.Config;
import mctmods.resourcedatapackloader.core.util.ContentLog;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.server.packs.PackType;

public final class PackReport {
    private PackReport() {}

    public static void warnAboutDisabledFeatures(List<RDPLPack> packs) {
        for (String folder : PackFolders.listed()) {
            if (!PackFolders.SWITCHABLE.contains(folder)) { ContentLog.LOGGER.warn("content.foldersOff lists '{}', which is not a folder that can be switched off, so it does nothing; the folders are {}", folder, String.join(", ", PackFolders.SWITCHABLE)); }
        }
        if (packs.isEmpty()) { return; }
        List<String[]> off = new ArrayList<>();
        clientSide(off, !Config.content.loadOff(), "content.load", PackManager.BLOCKS, PackManager.ITEMS, PackManager.FLUIDS, PackManager.MATERIALS);
        clientSide(off, Config.content.sounds(), "content.sounds", PackManager.SOUNDS);
        collect(off, Config.content.fuels(), "content.fuels", PackManager.JSON, PackManager.FUELS);
        clientSide(off, Config.content.tooltips(), "content.tooltips", PackManager.TOOLTIPS);
        clientSide(off, Config.content.potions(), "content.potions", PackManager.POTIONS, PackManager.POTION_TYPES);
        clientSide(off, Config.content.enchantments(), "content.enchantments", PackManager.ENCHANTMENTS);
        collect(off, Config.content.brewing(), "content.brewing", PackManager.JSON, PackManager.BREWING);
        collect(off, Config.content.breeding(), "content.breeding", PackManager.JSON, PackManager.BREEDING);
        clientSide(off, Config.content.villagers(), "content.villagers", PackManager.VILLAGERS);
        collect(off, Config.content.villagers(), "content.villagers", PackManager.JSON, PackManager.TRADES);
        collect(off, Config.content.biomes(), "content.biomes", PackManager.JSON, PackManager.BIOMES);
        collect(off, Config.content.dimensions(), "content.dimensions", PackManager.JSON, PackManager.DIMENSIONS);
        collect(off, Config.content.villages(), "content.villages", PackManager.JSON, PackManager.VILLAGES);
        clientSide(off, Config.content.entities(), "content.entities", PackManager.ENTITIES);
        collect(off, Config.content.hardness(), "content.hardness", PackManager.JSON, PackManager.HARDNESS);
        collect(off, Config.content.disabled(), "content.disabled", PackManager.JSON, PackManager.DISABLED);
        collect(off, Config.content.itemLocks(), "content.itemLocks", PackManager.JSON, PackManager.ITEM_LOCKS);
        collect(off, !Config.content.loadOff(), "content.load", PackManager.JSON, PackManager.GATES, PackManager.CARDS, PackManager.DIALOGS, PackManager.WORLDINTRO, PackManager.FLUID_RULES, PackManager.KEYBINDS);
        clientSide(off, !Config.content.loadOff(), "content.load", PackManager.WORLDTEMPLATES, PackManager.SYNCDATA, PackManager.HUD, PackManager.MOD_NAMES, PackManager.VIEWER, PackManager.SCRIPTS + "/client");
        collect(off, Config.content.fluidRules(), "content.fluidRules", PackManager.JSON, PackManager.FLUID_RULES);
        collect(off, Config.recipes.swaps(), "recipes.swaps", PackManager.JSON, PackManager.RECIPE_SWAPS, PackManager.CRAFT_RULES);
        collect(off, Config.content.overrides(), "content.overrides", PackManager.JSON, PackManager.OVERRIDES, PackManager.ENTITY_OVERRIDES);
        collect(off, Config.content.weights(), "content.weights", PackManager.JSON, PackManager.WEIGHTS);
        for (String folder : PackFolders.SWITCHABLE) {
            if (PackFolders.off(folder)) { because(off, false, "content.foldersOff lists " + folder, PackManager.JSON, folder); }
        }
        collect(off, Config.recipes.furnace(), "recipes.furnace", PackManager.JSON, PackManager.FURNACE);
        collect(off, Config.recipes.removals(), "recipes.removals", PackManager.JSON, PackManager.RECIPE_REMOVALS);
        collect(off, !Config.data.lootInjectionsOff(), "data.lootInjections", PackManager.JSON, PackManager.LOOT_INJECTIONS);
        collect(off, !Config.data.lootRemovalsOff(), "data.lootRemovals", PackManager.JSON, PackManager.LOOT_REMOVALS);
        collect(off, !Config.data.blockDropsOff(), "data.blockDrops", PackManager.JSON, PackManager.BLOCK_DROPS);
        collect(off, !Config.data.anvilsOff(), "data.anvils", PackManager.JSON, PackManager.ANVILS);
        collect(off, !Config.data.affixesOff(), "data.affixes", PackManager.JSON, PackManager.AFFIXES, PackManager.GEMS);
        collect(off, !Config.data.enchantingOff(), "data.enchanting", PackManager.JSON, PackManager.ENCHANTING);
        collect(off, !Config.data.playerLootOff(), "data.playerLoot", PackManager.JSON, PackManager.PLAYER_LOOT);
        collect(off, !Config.data.soulboundOff(), "data.soulbound", PackManager.JSON, PackManager.SOULBOUND);
        collect(off, !Config.data.mobDropsOff(), "data.mobDrops", PackManager.JSON, PackManager.MOB_DROPS);
        collect(off, !Config.data.registryRemapsOff(), "data.registryRemaps", PackManager.JSON, PackManager.REGISTRY_REMAP);
        collect(off, !Config.worldgen.loadOff(), "worldgen.load", PackManager.JSON, PackManager.WORLDGEN);
        collect(off, !Config.data.functionsOff(), "data.functions", PackManager.MCFUNCTION, PackManager.FUNCTIONS);
        if (off.isEmpty()) { return; }
        for (RDPLPack pack : packs) {
            for (String[] entry : off) {
                int count = pack.files(PackManager.CONTENT, entry[0], entry[1]).size();
                if (count == 0) { continue; }
                ContentLog.LOGGER.warn("Pack '{}' provides {} {} file(s), but {}, so they do nothing", pack.getName(), count, entry[0], entry[2]);
            }
        }
    }

    private static void collect(List<String[]> off, boolean enabled, String setting, String ext, String... folders) { because(off, enabled, setting + " is off in the config", ext, folders); }

    private static void clientSide(List<String[]> off, boolean enabled, String setting, String... folders) {
        if (Config.content.vanillaClients()) { return; }
        collect(off, enabled, setting, PackManager.JSON, folders);
    }

    private static void because(List<String[]> off, boolean enabled, String reason, String ext, String... folders) {
        if (enabled) { return; }
        for (String folder : folders) { off.add(new String[] { folder, ext, reason }); }
    }

    private static void skipped(RDPLPack pack, String folder, String why) {
        List<String> skipped = pack.files(PackManager.CONTENT, folder, PackManager.JSON);
        if (!skipped.isEmpty()) { ContentLog.LOGGER.warn("Pack '{}' provides {} {} file(s), skipped because content.vanillaClients is on{}: {}", pack.getName(), skipped.size(), folder, why, String.join(", ", skipped)); }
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
                fromMods == 0 ? "" : ", " + fromMods + " of them shipped inside a mod jar and listed in " + PackManager.CONFIG + "/" + ModPacks.CONTROL_FILE);
        if (Config.content.vanillaClients()) {
            ContentLog.LOGGER.info("vanillaClients is on: nothing a client would have to know is registered from any pack, so clients without the mod can join. Pack blocks, items, fluids, materials, creative tabs, sounds, potion effects and types, enchantments, villager professions, entity variants, exposures, tooltips and curio slots are skipped and named below; everything that lives on the server alone still applies");
            for (RDPLPack pack : packs) {
                for (String folder : List.of(PackManager.BLOCKS, PackManager.ITEMS, PackManager.FLUIDS, PackManager.MATERIALS, PackManager.TABS, PackManager.SOUNDS, PackManager.POTIONS, PackManager.POTION_TYPES, PackManager.ENCHANTMENTS, PackManager.VILLAGERS, PackManager.ENTITIES, PackManager.EXPOSURES, PackManager.TOOLTIPS, PackManager.HUD, PackManager.MOD_NAMES, PackManager.VIEWER, PackManager.SCRIPTS + "/client")) { skipped(pack, folder, ""); }
                skipped(pack, PackManager.CURIOSLOTS, " and Curios refuses vanilla clients");
            }
        }
        if (!Config.packs.logContents()) { return; }
        for (RDPLPack pack : packs) {
            String priority = pack.getPriority() >= 0 ? " priority=" + pack.getPriority() : "";
            String tier = (pack.isOverriding() ? " overriding" : "") + (pack.isFromMod() ? " from a mod jar" : "");
            ContentLog.LOGGER.debug("  '{}'{}{}: files={} assets={} {} data={} {}", pack.getName(), priority, tier, pack.getFileCount(),
                    pack.getFileCount(PackType.CLIENT_RESOURCES), pack.getNamespaces(PackType.CLIENT_RESOURCES), pack.getFileCount(PackType.SERVER_DATA), pack.getNamespaces(PackType.SERVER_DATA));
        }
    }
}
