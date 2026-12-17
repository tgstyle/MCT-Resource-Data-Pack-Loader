package mctmods.resourcedatapackloader.core.integration.astralsorcery;

import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;

import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.server.MinecraftServer;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.relauncher.Side;

final class AstralPerkPlayers {
    private static final String HELPER = "hellfirepvp.astralsorcery.common.constellation.perk.PerkEffectHelper";

    private AstralPerkPlayers() {}

    static void around(AstralPerkTree.Edit change) throws ReflectiveOperationException {
        List<EntityPlayerMP> players = online();
        try {
            for (EntityPlayerMP player : players) { refresh(player, true); }
            change.run();
        }
        finally {
            for (EntityPlayerMP player : players) { refresh(player, false); }
        }
    }

    private static List<EntityPlayerMP> online() {
        MinecraftServer server = FMLCommonHandler.instance().getMinecraftServerInstance();
        if (server == null || !server.isCallingFromMinecraftThread()) { return Collections.emptyList(); }
        return new ArrayList<>(server.getPlayerList().getPlayers());
    }

    private static void refresh(EntityPlayerMP player, boolean remove) {
        try {
            Object helper = Objects.requireNonNull(AdapterReflect.field(AdapterReflect.type(HELPER), "EVENT_INSTANCE"));
            AdapterReflect.call(helper, "handlePerkModification", player, Side.SERVER, remove);
        }
        catch (ReflectiveOperationException | RuntimeException ex) {
            Throwable cause = ex instanceof InvocationTargetException && ex.getCause() != null ? ex.getCause() : ex;
            ContentLog.LOGGER.error("Could not {} the Astral perks of {}: {}", remove ? "take off" : "put back", player.getName(), cause.toString());
        }
    }
}
