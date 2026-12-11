package mctmods.resourcedatapackloader.common.entities.behavior;

import javax.annotation.Nullable;

public interface IBrainKeeper {
    @Nullable ContentBrains.Kept rdpl$kept();

    void rdpl$keep(@Nullable ContentBrains.Kept kept);
}
