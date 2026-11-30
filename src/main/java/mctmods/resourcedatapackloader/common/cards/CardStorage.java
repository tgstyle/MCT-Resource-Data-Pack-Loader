package mctmods.resourcedatapackloader.common.cards;

import mctmods.resourcedatapackloader.common.util.Nbts;
import mctmods.resourcedatapackloader.common.util.entity.PlayerPersisted;
import mctmods.resourcedatapackloader.common.util.entity.Standing;
import mctmods.resourcedatapackloader.common.util.world.SavedData;

import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.scoreboard.ScorePlayerTeam;
import net.minecraft.world.World;
import net.minecraft.world.storage.MapStorage;
import net.minecraft.world.storage.WorldSavedData;
import net.minecraftforge.common.DimensionManager;

public final class CardStorage extends WorldSavedData {
    private static final String NAME = "rdpl_cards";
    private static final String TAG = "rdplCards";
    private static final String KILLS = "rdplCardKills";
    private static final String TEAMS = "rdplCardTeams";
    private NBTTagCompound fired = new NBTTagCompound();
    private NBTTagCompound teams = new NBTTagCompound();

    public CardStorage(String name) { super(name); }

    static boolean firedFor(EntityPlayer player, String key) { return PlayerPersisted.read(player, TAG).hasKey(key); }

    static long lastFor(EntityPlayer player, String key) { return PlayerPersisted.read(player, TAG).getLong(key); }

    static void stampFor(EntityPlayer player, String key, long now) { PlayerPersisted.section(player, TAG).setLong(key, now); }

    static int tallyFor(EntityPlayer player, String key) { return PlayerPersisted.tally(player, KILLS, key); }

    static void clearTallyFor(EntityPlayer player, String key) { PlayerPersisted.clearTally(player, KILLS, key); }

    static boolean firedInWorld(World world, String key) {
        CardStorage data = get(world);
        return data != null && data.fired.hasKey(key);
    }

    static void stampWorld(World world, String key, long now) {
        CardStorage data = get(world);
        if (data == null) { return; }
        data.fired.setLong(key, now);
        data.markDirty();
    }

    static boolean firedForTeam(EntityPlayer player, String key) {
        ScorePlayerTeam side = Standing.team(player);
        if (side == null) { return firedFor(player, key); }
        CardStorage data = get(player.world);
        return data != null && data.teams.getCompoundTag(key).hasKey(side.getName());
    }

    static void stampTeam(EntityPlayer player, String key, long now) {
        ScorePlayerTeam side = Standing.team(player);
        if (side == null) {
            stampFor(player, key, now);
            return;
        }
        CardStorage data = get(player.world);
        if (data == null) { return; }
        Nbts.child(data.teams, key).setLong(side.getName(), now);
        data.markDirty();
    }

    public static void clearWorld(World world) {
        CardStorage data = get(world);
        if (data == null) { return; }
        data.fired = new NBTTagCompound();
        data.teams = new NBTTagCompound();
        data.markDirty();
    }

    @Nullable private static CardStorage get(World world) {
        World overworld = DimensionManager.getWorld(0);
        MapStorage storage = overworld == null ? world.getMapStorage() : overworld.getMapStorage();
        return SavedData.of(storage, CardStorage.class, NAME, CardStorage::new);
    }

    @Override public void readFromNBT(@Nonnull NBTTagCompound compound) {
        fired = compound.getCompoundTag(TAG);
        teams = compound.getCompoundTag(TEAMS);
    }

    @Override @Nonnull public NBTTagCompound writeToNBT(@Nonnull NBTTagCompound compound) {
        compound.setTag(TAG, fired);
        compound.setTag(TEAMS, teams);
        return compound;
    }
}
