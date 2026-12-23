package mctmods.resourcedatapackloader.client.events;

import mctmods.resourcedatapackloader.client.util.ClientDiet;
import mctmods.resourcedatapackloader.client.util.ClientStages;
import mctmods.resourcedatapackloader.client.util.ClientStructureEnvironments;
import mctmods.resourcedatapackloader.common.cards.CardWhen;
import mctmods.resourcedatapackloader.common.syncdata.DataCheck;
import mctmods.resourcedatapackloader.common.syncdata.DataReader;
import mctmods.resourcedatapackloader.common.util.dimension.WorldWhere;
import mctmods.resourcedatapackloader.common.util.entity.Advancements;

import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

public final class ClientWhen {
    private ClientWhen() {}

    public static boolean met(CardWhen when, Player player) {
        Level level = player.level();
        BlockPos place = player.blockPosition();
        if (!when.biomes.isEmpty() && WorldWhere.outsideBiomes(level, place, when.biomes)) { return false; }
        if (!when.dimensionIs.isEmpty() && WorldWhere.outsideDimensions(level, when.dimensionIs)) { return false; }
        if (!when.environments.isEmpty() && WorldWhere.outsideEnvironments(level, place, when.environments) && !ClientStructureEnvironments.holdsAny(when.environments)) { return false; }
        if (!when.seasons.isEmpty() && (!Minecraft.getInstance().isSameThread() || WorldWhere.outsideSeasons(level, when.dimension, when.seasons))) { return false; }
        if (when.clockFails(level) || !when.standing.metClient(player, ClientDiet.kinds(), ClientDiet.recent())) { return false; }
        if (!when.advancement.isEmpty() && !Advancements.has(player, when.advancement)) { return false; }
        MultiPlayerGameMode mode = Minecraft.getInstance().gameMode;
        if (!when.gameMode.isEmpty() && (mode == null || !when.gameMode.equalsIgnoreCase(mode.getPlayerMode().getName()))) { return false; }
        if (!when.worn.met(player) || !DataCheck.met(when.data, DataReader.client())) { return false; }
        for (String tag : when.tag) {
            if (!ClientStages.has(tag)) { return false; }
        }
        for (String tag : when.noTag) {
            if (ClientStages.has(tag)) { return false; }
        }
        return when.holds.isEmpty() || when.holding(player);
    }
}
