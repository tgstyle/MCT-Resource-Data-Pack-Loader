package mctmods.resourcedatapackloader.client.util;

import mctmods.resourcedatapackloader.common.cards.CardPlace;
import mctmods.resourcedatapackloader.common.environment.ContentSeasons;
import mctmods.resourcedatapackloader.common.environment.SeasonState;

import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;

public final class ClientFacts {
    private ClientFacts() {}

    public static double weight() { return ClientWeights.total() / 1000.0D; }

    public static double weightMax() { return ClientWeights.limit() / 1000.0D; }

    public static String season() {
        ClientLevel level = Minecraft.getInstance().level;
        SeasonState state = level == null ? null : ContentSeasons.state(level.dimension().identifier());
        return state == null ? "" : state.name();
    }

    public static double day() {
        ClientLevel level = Minecraft.getInstance().level;
        return level == null ? 0.0D : CardPlace.day(level);
    }

    public static double hunger() {
        LocalPlayer player = Minecraft.getInstance().player;
        return player == null ? 0.0D : player.getFoodData().getFoodLevel();
    }
}
