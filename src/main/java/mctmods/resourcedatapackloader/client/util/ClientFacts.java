package mctmods.resourcedatapackloader.client.util;

import mctmods.resourcedatapackloader.common.cards.CardPlace;
import mctmods.resourcedatapackloader.common.environment.ContentSeasons;
import mctmods.resourcedatapackloader.common.environment.SeasonState;

import javax.annotation.Nullable;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT) public final class ClientFacts {
    private ClientFacts() {}

    public static double weight() { return ClientWeights.total() / 1000.0D; }

    public static double weightMax() { return ClientWeights.limit() / 1000.0D; }

    public static String season() {
        World world = Minecraft.getMinecraft().world;
        SeasonState state = world == null ? null : ContentSeasons.state(world.provider.getDimension());
        return state == null ? "" : state.name();
    }

    public static double day() {
        World world = Minecraft.getMinecraft().world;
        return world == null ? 0.0D : CardPlace.day(world);
    }

    public static double hunger() {
        @Nullable EntityPlayerSP player = Minecraft.getMinecraft().player;
        return player == null ? 0.0D : player.getFoodStats().getFoodLevel();
    }
}
