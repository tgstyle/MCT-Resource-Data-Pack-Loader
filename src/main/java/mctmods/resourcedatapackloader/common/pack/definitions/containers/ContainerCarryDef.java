package mctmods.resourcedatapackloader.common.pack.definitions.containers;

public record ContainerCarryDef(String washesTo, String placesAs, boolean rename, boolean wornModel, boolean enderChest) {
    public static final ContainerCarryDef NONE = new ContainerCarryDef("", "", false, false);

    public ContainerCarryDef(String washesTo, String placesAs, boolean rename, boolean wornModel) { this(washesTo, placesAs, rename, wornModel, false); }

    public boolean any() { return !washesTo.isEmpty() || !placesAs.isEmpty() || rename || wornModel; }
}
