package mctmods.resourcedatapackloader.common.util;

import mctmods.resourcedatapackloader.ResourceDataPackLoader;
import mctmods.resourcedatapackloader.common.pack.loading.GeneratorPack;
import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.pack.loading.RDPLPack;
import mctmods.resourcedatapackloader.common.util.messages.Says;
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
import net.minecraft.ChatFormatting;
import net.minecraft.resources.Identifier;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.permissions.Permissions;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.tick.ServerTickEvent;

public final class PackErrors {
    private static final String KEY = "rdpl.pack.errors";
    private static final String WARNING_KEY = "rdpl.pack.warnings";
    private static final int PERIOD = 40;
    private static final Set<String> LOGGED = new HashSet<>();
    private static final Map<UUID, Set<String>> TOLD = new HashMap<>();
    private static int seen;

    private PackErrors() {}

    public static void install() {
        ContentLog.LOGGER.onError(args -> scan(args, PackMarks::mark));
        ContentLog.LOGGER.onWarn(args -> { if (Config.packs.tellOpsWarnings()) { scan(args, PackMarks::markWarned); } });
        NeoForge.EVENT_BUS.addListener(PackErrors::onTick);
    }

    public static void markNamespace(String namespace) { namespaced(namespace, PackMarks::mark); }

    private static void namespaced(String namespace, Consumer<String> sink) {
        for (RDPLPack pack : PackManager.get().getPacks()) {
            if (GeneratorPack.NAME.equals(pack.getName())) { continue; }
            for (PackType type : PackType.values()) {
                if (pack.getNamespaces(type).contains(namespace)) {
                    sink.accept(pack.getName());
                    break;
                }
            }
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
            if (arg instanceof Identifier id) { namespaced(id.getNamespace(), sink); }
            else if (arg instanceof String) {
                for (RDPLPack pack : PackManager.get().getPacks()) {
                    if (pack.getName().equals(arg)) { sink.accept(pack.getName()); }
                }
            }
        }
    }

    private static void onTick(ServerTickEvent.Post event) {
        MinecraftServer server = event.getServer();
        if (server.getTickCount() % PERIOD == 0) { deliver(server); }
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
            if (LOGGED.add(pack)) { ResourceDataPackLoader.LOGGER.warn(Lang.tr(KEY, pack)); }
        }
        for (String pack : warned) {
            if (LOGGED.add(WARNING_KEY + pack)) { ResourceDataPackLoader.LOGGER.warn(Lang.tr(WARNING_KEY, pack)); }
        }
        for (ServerPlayer player : server.getPlayerList().getPlayers()) {
            if (!player.permissions().hasPermission(Permissions.COMMANDS_GAMEMASTER)) { continue; }
            Set<String> told = TOLD.computeIfAbsent(player.getUUID(), _ -> new HashSet<>());
            for (String pack : marked) {
                if (told.add(pack)) { Says.line(player, ChatFormatting.RED, Lang.tr(player, KEY, pack)); }
            }
            for (String pack : warned) {
                if (told.add(WARNING_KEY + pack)) { Says.line(player, ChatFormatting.YELLOW, Lang.tr(player, WARNING_KEY, pack)); }
            }
        }
    }
}
