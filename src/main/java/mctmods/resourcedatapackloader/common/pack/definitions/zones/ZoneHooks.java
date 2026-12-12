package mctmods.resourcedatapackloader.common.pack.definitions.zones;

import mctmods.resourcedatapackloader.common.cards.CardWhen;
import mctmods.resourcedatapackloader.common.scripts.call.RunSpec;

import javax.annotation.Nullable;

public final class ZoneHooks {
    @Nullable public final CardWhen when;
    @Nullable public final RunSpec enter;
    @Nullable public final RunSpec leave;

    public ZoneHooks(@Nullable CardWhen when, @Nullable RunSpec enter, @Nullable RunSpec leave) {
        this.when = when;
        this.enter = enter;
        this.leave = leave;
    }

    public boolean watches() { return enter != null || leave != null; }
}
