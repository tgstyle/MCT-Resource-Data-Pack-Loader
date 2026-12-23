package mctmods.resourcedatapackloader.common.clientevents;

import mctmods.resourcedatapackloader.common.cards.CardWhen;

import java.util.ArrayList;
import java.util.List;

public final class WhenReach {
    private WhenReach() {}

    public static List<String> serverOnly(CardWhen when) {
        List<String> names = new ArrayList<>();
        if (!when.structures.isEmpty()) { names.add("structures"); }
        if (!when.caveRegions.isEmpty()) { names.add("caveRegions"); }
        if (!when.gate.isEmpty()) { names.add("gate"); }
        if (!when.portway.isEmpty()) { names.add("portway"); }
        if (!when.network.isEmpty()) { names.add("network"); }
        if (!when.via.isEmpty()) { names.add("via"); }
        if (when.standing.anyUnsynced()) { names.add("score and luck keys"); }
        return names;
    }
}
