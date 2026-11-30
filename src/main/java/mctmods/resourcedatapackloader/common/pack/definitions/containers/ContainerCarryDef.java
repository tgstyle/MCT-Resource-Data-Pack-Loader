package mctmods.resourcedatapackloader.common.pack.definitions.containers;

public final class ContainerCarryDef {
    public static final ContainerCarryDef NONE = new ContainerCarryDef("", "", false, false);
    public final String washesTo;
    public final String placesAs;
    public final boolean rename;
    public final boolean wornModel;
    public final boolean enderChest;

    public ContainerCarryDef(String washesTo, String placesAs, boolean rename, boolean wornModel) { this(washesTo, placesAs, rename, wornModel, false); }

    public ContainerCarryDef(String washesTo, String placesAs, boolean rename, boolean wornModel, boolean enderChest) {
        this.enderChest = enderChest;
        this.washesTo = washesTo;
        this.placesAs = placesAs;
        this.rename = rename;
        this.wornModel = wornModel;
    }

    public boolean any() { return !washesTo.isEmpty() || !placesAs.isEmpty() || rename || wornModel; }
}
