package mctmods.resourcedatapackloader.core.integration.tconstruct;

import slimeknights.tconstruct.library.materials.Material;

final class PackMaterial extends Material {
    private final String displayName;

    PackMaterial(String identifier, int color, String displayName) {
        super(identifier, color);
        this.displayName = displayName;
    }

    @Override
    public String getLocalizedName() { return displayName; }
}
