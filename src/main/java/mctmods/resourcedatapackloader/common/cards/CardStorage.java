package mctmods.resourcedatapackloader.common.cards;

import mctmods.resourcedatapackloader.common.util.Nbts;
import mctmods.resourcedatapackloader.common.util.entity.PlayerPersisted;
import mctmods.resourcedatapackloader.common.util.entity.Scores;

import javax.annotation.Nonnull;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.saveddata.SavedData;
import net.minecraft.world.scores.PlayerTeam;

public final class CardStorage extends SavedData {
    private static final String NAME = "rdpl_cards";
    private static final String OLD_FIRED = "Fired";
    private static final String PERSISTED = "rdplCards";
    private static final String PERSISTED_KILLS = "rdplCardKills";
    private static final String PERSISTED_TEAMS = "rdplCardTeams";
    private CompoundTag fired = new CompoundTag();
    private CompoundTag teams = new CompoundTag();
    private static final Factory<CardStorage> FACTORY = new Factory<>(CardStorage::new, (tag, lookup) -> read(tag));

    private static CardStorage get(MinecraftServer server) { return server.overworld().getDataStorage().computeIfAbsent(FACTORY, NAME); }

    private static CardStorage read(CompoundTag tag) {
        CardStorage held = new CardStorage();
        held.fired = tag.getCompound(tag.contains(PERSISTED) ? PERSISTED : OLD_FIRED).copy();
        held.teams = tag.getCompound(PERSISTED_TEAMS).copy();
        return held;
    }

    @Override @Nonnull public CompoundTag save(@Nonnull CompoundTag tag, @Nonnull HolderLookup.Provider lookup) {
        tag.put(PERSISTED, fired.copy());
        tag.put(PERSISTED_TEAMS, teams.copy());
        return tag;
    }

    static boolean firedFor(Player player, String key) { return PlayerPersisted.read(player, PERSISTED).contains(key); }

    static long lastFor(Player player, String key) { return PlayerPersisted.read(player, PERSISTED).getLong(key); }

    static void stampFor(Player player, String key, long now) { PlayerPersisted.section(player, PERSISTED).putLong(key, now); }

    static int tallyFor(Player player, String key) { return PlayerPersisted.tally(player, PERSISTED_KILLS, key); }

    static void clearTallyFor(Player player, String key) { PlayerPersisted.clearTally(player, PERSISTED_KILLS, key); }

    static boolean firedInWorld(MinecraftServer server, String key) { return get(server).fired.contains(key); }

    static void stampWorld(MinecraftServer server, String key, long now) {
        CardStorage data = get(server);
        data.fired.putLong(key, now);
        data.setDirty();
    }

    static boolean firedForTeam(ServerPlayer player, String key) {
        PlayerTeam side = Scores.teamOf(player);
        if (side == null) { return firedFor(player, key); }
        return get(player.server).teams.getCompound(key).contains(side.getName());
    }

    static void stampTeam(ServerPlayer player, String key, long now) {
        PlayerTeam side = Scores.teamOf(player);
        if (side == null) {
            stampFor(player, key, now);
            return;
        }
        CardStorage data = get(player.server);
        Nbts.child(data.teams, key).putLong(side.getName(), now);
        data.setDirty();
    }

    public static void clearWorld(MinecraftServer server) {
        CardStorage data = get(server);
        data.fired = new CompoundTag();
        data.teams = new CompoundTag();
        data.setDirty();
    }
}
