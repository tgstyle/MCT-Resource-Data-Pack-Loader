package mctmods.resourcedatapackloader.client.events;

import mctmods.resourcedatapackloader.client.util.ClientAdvancements;
import mctmods.resourcedatapackloader.client.util.ClientDiet;
import mctmods.resourcedatapackloader.client.util.ClientStages;
import mctmods.resourcedatapackloader.client.util.ClientStructureEnvironments;
import mctmods.resourcedatapackloader.common.cards.CardWhen;
import mctmods.resourcedatapackloader.common.syncdata.DataCheck;
import mctmods.resourcedatapackloader.common.syncdata.DataReader;
import mctmods.resourcedatapackloader.common.util.dimension.WorldWhere;

import net.minecraft.client.Minecraft;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT) public final class ClientWhen {
    private ClientWhen() {}

    public static boolean met(CardWhen when, EntityPlayer player) {
        World world = player.world;
        BlockPos place = player.getPosition();
        if (!when.biomes.isEmpty() && WorldWhere.outsideBiomes(world, place, when.biomes)) { return false; }
        if (!when.dimensionIs.isEmpty() && !WorldWhere.inDimensions(world, when.dimensionIs)) { return false; }
        if (!when.environments.isEmpty() && WorldWhere.outsideEnvironments(world, place, when.environments) && !ClientStructureEnvironments.holdsAny(when.environments)) { return false; }
        if (!when.seasons.isEmpty() && WorldWhere.outsideSeasons(world, when.dimension, when.seasons)) { return false; }
        if (when.clockFails(world) || !when.standing.metClient(player, ClientDiet.kinds(), ClientDiet.recent())) { return false; }
        if (!when.advancement.isEmpty() && !ClientAdvancements.has(when.advancement)) { return false; }
        if (!when.gameMode.isEmpty() && !when.gameMode.equalsIgnoreCase(Minecraft.getMinecraft().playerController.getCurrentGameType().getName())) { return false; }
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
