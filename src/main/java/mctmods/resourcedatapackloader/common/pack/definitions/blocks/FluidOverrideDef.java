package mctmods.resourcedatapackloader.common.pack.definitions.blocks;

import javax.annotation.Nullable;
import net.minecraft.item.EnumRarity;

public final class FluidOverrideDef {
    @Nullable public final Integer temperature;
    @Nullable public final Integer density;
    @Nullable public final Integer viscosity;
    @Nullable public final Integer luminosity;
    @Nullable public final Boolean gaseous;
    @Nullable public final Integer color;
    @Nullable public final EnumRarity rarity;
    @Nullable public final String unlocalizedName;

    public FluidOverrideDef(@Nullable Integer temperature, @Nullable Integer density, @Nullable Integer viscosity, @Nullable Integer luminosity, @Nullable Boolean gaseous, @Nullable Integer color, @Nullable EnumRarity rarity, @Nullable String unlocalizedName) {
        this.temperature = temperature;
        this.density = density;
        this.viscosity = viscosity;
        this.luminosity = luminosity;
        this.gaseous = gaseous;
        this.color = color;
        this.rarity = rarity;
        this.unlocalizedName = unlocalizedName;
    }

    public boolean touchesAnything() { return temperature != null || density != null || viscosity != null || luminosity != null || gaseous != null || color != null || rarity != null || unlocalizedName != null; }
}
