package mctmods.resourcedatapackloader.common.scripts;

public final class ScriptHurt {
    private float amount;
    private boolean changed;

    ScriptHurt(float amount) { this.amount = amount; }

    public float getAmount() { return amount; }

    public void setAmount(float value) {
        if (Float.isNaN(value) || value < 0.0F) { throw new IllegalArgumentException("The hurt amount must be zero or more"); }
        amount = value;
        changed = true;
    }

    boolean changed() { return changed; }
}
