package mctmods.resourcedatapackloader.common.pack.definitions.blocks;

public final class ContactDamageDef {
    public final float amount;
    public final String damageType;
    public final int every;
    public final boolean skipsFireImmune;
    public final boolean sneakSafe;

    public ContactDamageDef(float amount, String damageType, int every, boolean skipsFireImmune, boolean sneakSafe) {
        this.amount = amount;
        this.damageType = damageType;
        this.every = every;
        this.skipsFireImmune = skipsFireImmune;
        this.sneakSafe = sneakSafe;
    }
}
