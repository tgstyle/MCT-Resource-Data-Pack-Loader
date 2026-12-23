package mctmods.resourcedatapackloader.common.pack.definitions.blocks;

import javax.annotation.Nullable;
import net.minecraft.world.item.Rarity;

public record FluidOverrideDef(@Nullable Integer temperature, @Nullable Integer density, @Nullable Integer viscosity, @Nullable Integer luminosity, @Nullable Boolean gaseous, @Nullable Integer color, @Nullable Rarity rarity, @Nullable String unlocalizedName) {
    public boolean touchesAnything() { return temperature != null || density != null || viscosity != null || luminosity != null || gaseous != null || color != null || rarity != null || unlocalizedName != null; }
}
