package mctmods.resourcedatapackloader.common.clientevents;

import mctmods.resourcedatapackloader.common.cards.CardWhen;
import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.util.worldgen.PackGeneration;
import mctmods.resourcedatapackloader.core.config.Config;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Predicate;
import net.minecraft.util.ResourceLocation;

public final class ClientEvents {
    private static final List<ClientEventDef> DEFS = new ArrayList<>();
    private static final Map<String, List<ClientEventDef>> BY_KIND = new HashMap<>();
    private static final PackGeneration GENERATION = new PackGeneration();

    private ClientEvents() {}

    private static synchronized void load() {
        if (GENERATION.stale()) {
            if (Config.content.vanillaClients) { DEFS.clear(); }
            else { PackGeneration.reload(DEFS, PackManager.SCRIPTS + "/client", "client event file", "clientevents", "client event(s)", ClientEvents::read); }
            BY_KIND.clear();
            for (ClientEventDef def : DEFS) { BY_KIND.computeIfAbsent(def.kind, ignored -> new ArrayList<>()).add(def); }
        }
    }

    public static List<ClientEventDef> of(String kind) {
        load();
        return BY_KIND.getOrDefault(kind, Collections.emptyList());
    }

    public static boolean anyWhen(Predicate<CardWhen> test) {
        load();
        for (ClientEventDef def : DEFS) {
            if (def.when != null && test.test(def.when)) { return true; }
        }
        return false;
    }

    public static boolean needsStages() {
        load();
        for (ClientEventDef def : DEFS) {
            if (def.when != null && (!def.when.tag.isEmpty() || !def.when.noTag.isEmpty())) { return true; }
        }
        return false;
    }

    private static void read(ResourceLocation key, JsonObject json) {
        ClientEventDef def = ClientEventDef.read(key, json);
        if (def != null) { DEFS.add(def); }
    }
}
