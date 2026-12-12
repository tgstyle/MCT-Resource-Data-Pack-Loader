package mctmods.resourcedatapackloader.common.pack.definitions.zones;

import mctmods.resourcedatapackloader.common.cards.CardWhen;
import mctmods.resourcedatapackloader.common.scripts.call.RunSpec;

import javax.annotation.Nullable;

public record ZoneHooks(@Nullable CardWhen when, @Nullable RunSpec enter, @Nullable RunSpec leave) {
    public boolean watches() { return enter != null || leave != null; }
}
