package mctmods.resourcedatapackloader.common.pack.definitions.containers;

public record ContainerCarryDef(String washesTo, String placesAs, boolean rename, boolean wornModel) {
    public static final ContainerCarryDef NONE = new ContainerCarryDef("", "", false, false);

    public boolean any() { return !washesTo.isEmpty() || !placesAs.isEmpty() || rename || wornModel; }
}
