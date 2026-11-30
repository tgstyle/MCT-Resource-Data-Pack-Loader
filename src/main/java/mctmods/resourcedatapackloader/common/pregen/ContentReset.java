package mctmods.resourcedatapackloader.common.pregen;

import mctmods.resourcedatapackloader.common.cards.CardStorage;
import mctmods.resourcedatapackloader.common.gates.GateStorage;
import mctmods.resourcedatapackloader.common.generated.ContentFormats;
import mctmods.resourcedatapackloader.common.ownership.OwnerTable;
import mctmods.resourcedatapackloader.common.ownership.claims.ClaimIndex;
import mctmods.resourcedatapackloader.common.pack.definitions.games.ScoreDef;
import mctmods.resourcedatapackloader.common.pack.definitions.games.TeamDef;
import mctmods.resourcedatapackloader.common.pack.loading.ContentControl;
import mctmods.resourcedatapackloader.common.scoring.ContentScoring;
import mctmods.resourcedatapackloader.common.scoring.ContentTeams;
import mctmods.resourcedatapackloader.common.scripts.ScriptData;
import mctmods.resourcedatapackloader.common.scripts.ScriptEventHandlers;
import mctmods.resourcedatapackloader.common.util.entity.Functions;
import mctmods.resourcedatapackloader.common.util.entity.Scores;
import mctmods.resourcedatapackloader.core.config.Config;
import mctmods.resourcedatapackloader.core.util.ContentLog;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import javax.annotation.Nullable;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.scores.Objective;
import net.minecraft.world.scores.Scoreboard;

public final class ContentReset {
    private static final String RESETS = "rdpl:mapresets";

    private ContentReset() {}

    public static int run(MinecraftServer server) {
        String said = ContentPregenProgress.says("resetSays", Config.chunks.resetSays());
        ContentPregenHold.holdEveryone(server, false);
        if (!said.isEmpty()) { ContentPregenHold.tellBar(server, said); }
        int swept = 0;
        if (ContentControl.flag(ContentControl.CHUNKS, "resetClearsEntities", Config.chunks.resetClearsEntities())) { swept = sweep(server); }
        if (ContentControl.flag(ContentControl.CHUNKS, "resetClearsScores", Config.chunks.resetClearsScores())) { wipe(server); }
        boolean inventory = clearsInventory();
        strip(server, inventory, clearsExperience(), clearsEnderChest());
        if (inventory) { ContentTeams.giveAll(server); }
        forgetStores(server);
        String runs = ContentPregenProgress.says("resetRuns", Config.chunks.resetRuns());
        if (!runs.isEmpty()) { Functions.run(server, runs, "The reset"); }
        place(server);
        noted(server);
        ContentPregenHold.releaseEveryone(server, true);
        ContentScoring.starting(server);
        ScriptEventHandlers.mapReset(server, swept);
        ContentLog.LOGGER.info("The map was reset: {} entity(s) swept", swept);
        return swept;
    }

    private static void noted(MinecraftServer server) {
        int count = GateStorage.tallyGlobally(server, RESETS);
        for (ServerPlayer player : server.getPlayerList().getPlayers()) { GateStorage.noteFor(player, RESETS, count); }
    }

    public static void arrived(ServerPlayer player) {
        MinecraftServer server = player.level().getServer();
        int count = GateStorage.countGlobally(server, RESETS);
        if (count <= 0 || GateStorage.notedFor(player, RESETS) >= count) { return; }
        GateStorage.noteFor(player, RESETS, count);
        boolean inventory = clearsInventory();
        strip(player, inventory, clearsExperience(), clearsEnderChest());
        TeamDef side = ContentTeams.defOf(player);
        if (inventory && side != null) { ContentTeams.give(player, side); }
        if (!sendTo(server, player)) { return; }
        ContentLog.LOGGER.info("{} was away when the map was reset, so they arrive where the pack sends players after a reset", player.getGameProfile().name());
    }

    public static int sweep(MinecraftServer server) {
        int swept = 0;
        for (ServerLevel level : server.getAllLevels()) {
            List<Entity> doomed = new ArrayList<>();
            for (Entity held : level.getAllEntities()) { if (!(held instanceof Player)) { doomed.add(held); } }
            for (Entity held : doomed) {
                held.discard();
                swept++;
            }
        }
        return swept;
    }

    private static void wipe(MinecraftServer server) {
        Scoreboard board = Scores.board(server);
        for (ScoreDef def : ContentScoring.all().values()) {
            if (def.carries()) { continue; }
            Objective objective = Scores.objective(board, def.name());
            if (objective != null) { Scores.removeObjective(board, objective); }
        }
        ContentScoring.keep(server.overworld());
    }

    private static boolean clearsInventory() { return ContentControl.flag(ContentControl.CHUNKS, "resetClearsInventory", Config.chunks.resetClearsInventory()); }

    private static boolean clearsExperience() { return ContentControl.flag(ContentControl.CHUNKS, "resetClearsExperience", Config.chunks.resetClearsExperience()); }

    private static boolean clearsEnderChest() { return ContentControl.flag(ContentControl.CHUNKS, "resetClearsEnderChest", Config.chunks.resetClearsEnderChest()); }

    private static void strip(MinecraftServer server, boolean inventory, boolean experience, boolean enderChest) {
        for (ServerPlayer player : server.getPlayerList().getPlayers()) { strip(player, inventory, experience, enderChest); }
    }

    private static void strip(ServerPlayer player, boolean inventory, boolean experience, boolean enderChest) {
        if (inventory) {
            player.getInventory().clearContent();
            player.containerMenu.setCarried(ItemStack.EMPTY);
        }
        if (experience) { player.giveExperienceLevels(-(player.experienceLevel + 1)); }
        if (enderChest) { player.getEnderChestInventory().clearContent(); }
    }

    private static void forgetStores(MinecraftServer server) {
        if (ContentControl.flag(ContentControl.CHUNKS, "resetClearsGates", Config.chunks.resetClearsGates())) { GateStorage.clearTeams(server); }
        if (ContentControl.flag(ContentControl.CHUNKS, "resetClearsCards", Config.chunks.resetClearsCards())) { CardStorage.clearWorld(server); }
        if (ContentControl.flag(ContentControl.CHUNKS, "resetClearsData", Config.chunks.resetClearsData())) {
            ScriptData.get(server.overworld()).clearAll();
        }
        if (ContentControl.flag(ContentControl.CHUNKS, "resetClearsClaims", Config.chunks.resetClearsClaims())) { ClaimIndex.clearAll(server); }
        if (ContentControl.flag(ContentControl.CHUNKS, "resetClearsOwnership", Config.chunks.resetClearsOwnership())) { OwnerTable.clearAll(server); }
    }

    private static void place(MinecraftServer server) { for (ServerPlayer player : server.getPlayerList().getPlayers()) { sendTo(server, player); } }

    private static boolean sendTo(MinecraftServer server, ServerPlayer player) {
        Landing landing = landingFor(server, ContentPregenProgress.says("resetSendsTo", Config.chunks.resetSendsTo()), player);
        if (landing == null) { return false; }
        send(player, landing);
        return true;
    }

    private static void send(ServerPlayer player, Landing landing) {
        player.stopRiding();
        player.teleportTo(landing.level(), landing.x() + 0.5D, landing.y(), landing.z() + 0.5D, Set.of(), player.getYRot(), player.getXRot(), true);
    }

    @Nullable private static Landing landingFor(MinecraftServer server, String asked, ServerPlayer player) {
        ServerLevel level = player.level();
        if (asked.isEmpty() || "spawn".equalsIgnoreCase(asked)) {
            BlockPos spawn = level.getRespawnData().pos();
            return new Landing(level, spawn.getX(), spawn.getY(), spawn.getZ());
        }
        String where = asked;
        int comma = asked.indexOf(',');
        int colon = comma < 0 ? -1 : asked.lastIndexOf(':', comma);
        if (colon > 0) {
            Identifier id = Identifier.tryParse(ContentFormats.dimensionId(asked.substring(0, colon)));
            ServerLevel named = id == null ? null : server.getLevel(ResourceKey.create(Registries.DIMENSION, id));
            if (named == null) {
                ContentLog.LOGGER.error("resetSendsTo names the dimension '{}', which is not loaded, so players stay where they are", asked.substring(0, colon));
                return null;
            }
            level = named;
            where = asked.substring(colon + 1);
        }
        String[] parts = where.split(",");
        if (parts.length != 2 && parts.length != 3) {
            ContentLog.LOGGER.error("resetSendsTo is '{}', which is not spawn, x,z, x,y,z, dimension:x,z or dimension:x,y,z, so players stay where they are", asked);
            return null;
        }
        try { return new Landing(level, Integer.parseInt(parts[0].trim()), parts.length == 3 ? Integer.parseInt(parts[1].trim()) : level.getSeaLevel() + 1, Integer.parseInt(parts[parts.length - 1].trim())); }
        catch (NumberFormatException notNumbers) {
            ContentLog.LOGGER.error("resetSendsTo is '{}', whose position is not three whole numbers, so players stay where they are", asked);
            return null;
        }
    }

    private record Landing(ServerLevel level, int x, int y, int z) {}
}
