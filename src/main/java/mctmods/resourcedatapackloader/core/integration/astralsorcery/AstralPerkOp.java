package mctmods.resourcedatapackloader.core.integration.astralsorcery;

interface AstralPerkOp {
    void apply() throws ReflectiveOperationException;

    void revert() throws ReflectiveOperationException;
}
