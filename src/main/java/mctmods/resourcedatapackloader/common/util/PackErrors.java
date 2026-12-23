package mctmods.resourcedatapackloader.common.util;

import mctmods.resourcedatapackloader.common.generators.GeneratorStore;
import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.pack.loading.RDPLPack;
import mctmods.resourcedatapackloader.common.util.messages.Says;
import mctmods.resourcedatapackloader.core.MCTMixin;
import mctmods.resourcedatapackloader.core.config.Config;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.PackMarks;
import mctmods.resourcedatapackloader.core.util.text.Lang;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.function.Consumer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.text.TextFormatting;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;

public final class PackErrors {
    private static final String KEY = "rdpl.pack.errors";
    private static final String WARNING_KEY = "rdpl.pack.warnings";
    private static final int OP_LEVEL = 2;
    private static final int PERIOD = 40;
    private static final Set<String> LOGGED = new HashSet<>();
    private static final Map<UUID, Set<String>> TOLD = new HashMap<>();
    private static int seen;

    private PackErrors() {}

    public static void install() {
        ContentLog.LOGGER.onError(args -> scan(args, PackMarks::mark));
        ContentLog.LOGGER.onWarn(args -> { if (Config.packs.tellOpsWarnings) { scan(args, PackMarks::markWarned); } });
        MinecraftForge.EVENT_BUS.register(PackErrors.class);
    }

    public static void markNamespace(String namespace) {
        for (RDPLPack pack : PackManager.get().getPacks()) {
            if (!GeneratorStore.PACK_NAME.equals(pack.getName()) && pack.getNamespaces().contains(namespace)) { PackMarks.mark(pack.getName()); }
        }
    }

    public static void markScript(String sourceName) {
        int colon = sourceName.indexOf(':');
        if (colon > 0) { markNamespace(sourceName.substring(0, colon)); }
    }

    private static void scan(Object[] args, Consumer<String> sink) {
        String current = PackMarks.current();
        if (current != null) {
            sink.accept(current);
            return;
        }
        for (Object arg : args) {
            if (arg instanceof ResourceLocation) {
                String namespace = ((ResourceLocation) arg).getNamespace();
                for (RDPLPack pack : PackManager.get().getPacks()) {
                    if (pack.getNamespaces().contains(namespace)) { sink.accept(pack.getName()); }
                }
            }
            else if (arg instanceof String) {
                for (RDPLPack pack : PackManager.get().getPacks()) {
                    if (pack.getName().equals(arg)) { sink.accept(pack.getName()); }
                }
            }
        }
    }

    @SubscribeEvent public static void onTick(TickEvent.ServerTickEvent event) {
        if (event.phase != TickEvent.Phase.END) { return; }
        MinecraftServer server = FMLCommonHandler.instance().getMinecraftServerInstance();
        if (server == null || server.getTickCounter() % PERIOD != 0) { return; }
        deliver(server);
    }

    private static synchronized void deliver(MinecraftServer server) {
        if (seen != PackMarks.generation()) {
            seen = PackMarks.generation();
            LOGGED.clear();
            TOLD.clear();
        }
        List<String> marked = PackMarks.marked();
        List<String> warned = new ArrayList<>(PackMarks.warned());
        warned.removeAll(marked);
        for (String pack : marked) {
            if (LOGGED.add(pack)) { MCTMixin.LOGGER.warn(Lang.tr(KEY, pack)); }
        }
        for (String pack : warned) {
            if (LOGGED.add(WARNING_KEY + pack)) { MCTMixin.LOGGER.warn(Lang.tr(WARNING_KEY, pack)); }
        }
        for (EntityPlayerMP player : server.getPlayerList().getPlayers()) {
            if (!player.canUseCommand(OP_LEVEL, "")) { continue; }
            Set<String> told = TOLD.computeIfAbsent(player.getUniqueID(), id -> new HashSet<>());
            for (String pack : marked) {
                if (told.add(pack)) { Says.line(player, TextFormatting.RED, Lang.tr(player, KEY, pack)); }
            }
            for (String pack : warned) {
                if (told.add(WARNING_KEY + pack)) { Says.line(player, TextFormatting.YELLOW, Lang.tr(player, WARNING_KEY, pack)); }
            }
        }
    }
}
