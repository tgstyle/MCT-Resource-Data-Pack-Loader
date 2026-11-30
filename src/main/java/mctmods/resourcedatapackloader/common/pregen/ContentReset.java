package mctmods.resourcedatapackloader.common.pregen;

import mctmods.resourcedatapackloader.common.cards.CardStorage;
import mctmods.resourcedatapackloader.common.gates.GateStorage;
import mctmods.resourcedatapackloader.common.ownership.OwnerTable;
import mctmods.resourcedatapackloader.common.ownership.claims.ClaimIndex;
import mctmods.resourcedatapackloader.common.scripts.ScriptData;
import mctmods.resourcedatapackloader.common.pack.definitions.games.ScoreDef;
import mctmods.resourcedatapackloader.common.pack.definitions.games.TeamDef;
import mctmods.resourcedatapackloader.common.pack.loading.ContentControl;
import mctmods.resourcedatapackloader.common.scoring.ContentScoring;
import mctmods.resourcedatapackloader.common.scripts.ScriptEventHandlers;
import mctmods.resourcedatapackloader.common.scoring.ContentTeams;
import mctmods.resourcedatapackloader.common.util.dimension.Travel;
import mctmods.resourcedatapackloader.common.util.entity.Functions;
import mctmods.resourcedatapackloader.common.worldgen.surface.ContentTerrain;
import mctmods.resourcedatapackloader.core.config.Config;
import mctmods.resourcedatapackloader.core.util.ContentLog;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.item.ItemStack;
import net.minecraft.scoreboard.ScoreObjective;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.WorldServer;

public final class ContentReset {
    private static final String RESETS = "rdpl:mapresets";

    private ContentReset() {}

    public static int run(MinecraftServer server) {
        if (server == null) { return 0; }
        String said = ContentPregenProgress.says(ContentControl.RESET_SAYS, Config.chunks.resetSays).trim();
        ContentPregenHold.holdEveryone(false);
        if (!said.isEmpty()) { ContentPregenHold.tellBar(server, said); }
        int swept = 0;
        if (ContentControl.flag(ContentControl.CHUNKS, ContentControl.RESET_CLEARS_ENTITIES, Config.chunks.resetClearsEntities)) { swept = sweep(server); }
        if (ContentControl.flag(ContentControl.CHUNKS, ContentControl.RESET_CLEARS_SCORES, Config.chunks.resetClearsScores)) { wipe(server); }
        boolean inventory = clearsInventory();
        strip(server, inventory, clearsExperience(), clearsEnderChest());
        if (inventory) { ContentTeams.giveAll(server); }
        forgetStores(server);
        String runs = ContentPregenProgress.says(ContentControl.RESET_RUNS, Config.chunks.resetRuns).trim();
        if (!runs.isEmpty()) { Functions.run(server, runs, "The reset"); }
        place(server);
        noted(server);
        ContentPregenHold.releaseEveryone(true);
        ContentScoring.starting(server);
        ScriptEventHandlers.mapReset(server, swept);
        ContentLog.LOGGER.info("The map was reset: {} entity(s) swept", swept);
        return swept;
    }

    private static void noted(MinecraftServer server) {
        int count = GateStorage.tallyGlobally(server.getWorld(0), RESETS);
        for (EntityPlayerMP player : server.getPlayerList().getPlayers()) { GateStorage.noteFor(player, RESETS, count); }
    }

    public static void arrived(EntityPlayerMP player) {
        MinecraftServer server = player.getServer();
        if (server == null) { return; }
        int count = GateStorage.countGlobally(server.getWorld(0), RESETS);
        if (count <= 0 || GateStorage.notedFor(player, RESETS) >= count) { return; }
        GateStorage.noteFor(player, RESETS, count);
        boolean inventory = clearsInventory();
        strip(player, inventory, clearsExperience(), clearsEnderChest());
        TeamDef side = ContentTeams.defOf(player);
        if (inventory && side != null) { ContentTeams.give(player, side); }
        Landing landing = landingFor(server, ContentPregenProgress.says(ContentControl.RESET_SENDS_TO, Config.chunks.resetSendsTo).trim(), player);
        if (landing == null) { return; }
        send(player, landing);
        ContentLog.LOGGER.info("{} was away when the map was reset, so they arrive where the pack sends players after a reset", player.getName());
    }

    public static int sweep(MinecraftServer server) {
        int swept = 0;
        for (WorldServer world : server.worlds) {
            List<Entity> doomed = new ArrayList<>();
            for (Entity held : world.loadedEntityList) {
                if (!(held instanceof EntityPlayer)) { doomed.add(held); }
            }
            for (Entity held : doomed) { held.setDead(); swept++; }
        }
        return swept;
    }

    @SuppressWarnings({"ConstantConditions", "ConstantValue"}) private static void wipe(MinecraftServer server) {
        WorldServer world = server.getWorld(0);
        if (world == null) { return; }
        Scoreboard board = world.getScoreboard();
        for (ScoreDef def : ContentScoring.all().values()) {
            if (def.carries) { continue; }
            ScoreObjective objective = board.getObjective(def.name);
            if (objective != null) { board.removeObjective(objective); }
        }
        ContentScoring.keep(world);
    }

    private static boolean clearsInventory() { return ContentControl.flag(ContentControl.CHUNKS, ContentControl.RESET_CLEARS_INVENTORY, Config.chunks.resetClearsInventory); }

    private static boolean clearsExperience() { return ContentControl.flag(ContentControl.CHUNKS, ContentControl.RESET_CLEARS_EXPERIENCE, Config.chunks.resetClearsExperience); }

    private static boolean clearsEnderChest() { return ContentControl.flag(ContentControl.CHUNKS, ContentControl.RESET_CLEARS_ENDER_CHEST, Config.chunks.resetClearsEnderChest); }

    private static void strip(MinecraftServer server, boolean inventory, boolean experience, boolean enderChest) {
        for (EntityPlayerMP player : server.getPlayerList().getPlayers()) { strip(player, inventory, experience, enderChest); }
    }

    private static void strip(EntityPlayerMP player, boolean inventory, boolean experience, boolean enderChest) {
        if (inventory) {
            player.inventory.clear();
            player.inventory.setItemStack(ItemStack.EMPTY);
        }
        if (experience) { player.addExperienceLevel(-(player.experienceLevel + 1)); }
        if (enderChest) { player.getInventoryEnderChest().clear(); }
    }

    @SuppressWarnings({"ConstantConditions", "ConstantValue"}) private static void forgetStores(MinecraftServer server) {
        WorldServer world = server.getWorld(0);
        if (world == null) { return; }
        if (ContentControl.flag(ContentControl.CHUNKS, ContentControl.RESET_CLEARS_GATES, Config.chunks.resetClearsGates)) { GateStorage.clearTeams(world); }
        if (ContentControl.flag(ContentControl.CHUNKS, ContentControl.RESET_CLEARS_CARDS, Config.chunks.resetClearsCards)) { CardStorage.clearWorld(world); }
        if (ContentControl.flag(ContentControl.CHUNKS, ContentControl.RESET_CLEARS_DATA, Config.chunks.resetClearsData)) {
            ScriptData data = ScriptData.get(world);
            if (data != null) { data.clearAll(); }
        }
        if (ContentControl.flag(ContentControl.CHUNKS, ContentControl.RESET_CLEARS_CLAIMS, Config.chunks.resetClearsClaims)) { ClaimIndex.clearAll(); }
        if (ContentControl.flag(ContentControl.CHUNKS, ContentControl.RESET_CLEARS_OWNERSHIP, Config.chunks.resetClearsOwnership)) { OwnerTable.clearAll(server); }
    }

    private static void place(MinecraftServer server) {
        String asked = ContentPregenProgress.says(ContentControl.RESET_SENDS_TO, Config.chunks.resetSendsTo).trim();
        for (EntityPlayerMP player : server.getPlayerList().getPlayers()) {
            Landing landing = landingFor(server, asked, player);
            if (landing == null) { continue; }
            send(player, landing);
        }
    }

    private static void send(EntityPlayerMP player, Landing landing) { Travel.to(player, landing.dimension, landing.x + 0.5D, landing.y, landing.z + 0.5D, player.rotationYaw, player.rotationPitch); }

    @SuppressWarnings({"ConstantConditions", "ConstantValue"}) @Nullable private static Landing landingFor(MinecraftServer server, String asked, EntityPlayerMP player) {
        if (asked.isEmpty() || "spawn".equalsIgnoreCase(asked)) {
            WorldServer world = server.getWorld(player.dimension);
            if (world == null) { return null; }
            BlockPos spawn = world.getSpawnPoint();
            return new Landing(player.dimension, spawn.getX(), spawn.getY(), spawn.getZ());
        }
        int dimension = player.dimension;
        String where = asked;
        int colon = asked.indexOf(':');
        if (colon > 0) {
            try { dimension = Integer.parseInt(asked.substring(0, colon).trim()); }
            catch (NumberFormatException notADimension) { return null; }
            where = asked.substring(colon + 1);
        }
        WorldServer world = server.getWorld(dimension);
        BlockPos at = ContentTerrain.spawnFrom(where, world == null ? 64 : world.getSeaLevel() + 1);
        return at == null ? null : new Landing(dimension, at.getX(), at.getY(), at.getZ());
    }

    private static final class Landing {
        private final int dimension;
        private final int x;
        private final int y;
        private final int z;

        private Landing(int dimension, int x, int y, int z) {
            this.dimension = dimension;
            this.x = x;
            this.y = y;
            this.z = z;
        }
    }
}
