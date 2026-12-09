package mctmods.resourcedatapackloader.common.pack.definitions.items;

import javax.annotation.Nullable;
import net.minecraft.resources.Identifier;

public record WearDef(boolean fallImmune, float explosionResistance, float knockbackResistance, double attractRadius, double attractStrength, @Nullable Identifier heldSound) {
    public boolean attracts() { return attractStrength > 0.0D; }
}
