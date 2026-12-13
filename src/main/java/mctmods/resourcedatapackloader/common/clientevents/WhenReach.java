package mctmods.resourcedatapackloader.common.clientevents;

import mctmods.resourcedatapackloader.common.cards.CardWhen;

import java.util.ArrayList;
import java.util.List;

public final class WhenReach {
    private WhenReach() {}

    public static List<String> serverOnly(CardWhen when) {
        List<String> names = new ArrayList<>();
        if (!when.environments.isEmpty()) { names.add("environments"); }
        if (!when.seasons.isEmpty()) { names.add("season"); }
        if (!when.structures.isEmpty()) { names.add("structures"); }
        if (!when.caveRegions.isEmpty()) { names.add("caveRegions"); }
        if (!when.gate.isEmpty()) { names.add("gate"); }
        if (!when.portway.isEmpty()) { names.add("portway"); }
        if (!when.network.isEmpty()) { names.add("network"); }
        if (!when.via.isEmpty()) { names.add("via"); }
        if (when.standing.any()) { names.add("team, score and diet keys"); }
        return names;
    }
}
