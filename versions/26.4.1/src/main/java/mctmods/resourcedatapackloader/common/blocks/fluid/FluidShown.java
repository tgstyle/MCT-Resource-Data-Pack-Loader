package mctmods.resourcedatapackloader.common.blocks.fluid;

import javax.annotation.Nullable;
import net.minecraft.world.item.Rarity;

public interface FluidShown {
    void rdpl$show(@Nullable Integer light, @Nullable Rarity rarity, @Nullable String description);

    void rdpl$showOwn();
}
