package mctmods.resourcedatapackloader.common.pack.definitions.items;

import javax.annotation.Nullable;
import net.minecraft.potion.PotionEffect;

public final class VariantPotion {
    public final String potion;
    public final int duration;
    public final int amplifier;
    public final int chance;
    @Nullable private PotionEffect resolved;

    public VariantPotion(String potion, int duration, int amplifier, int chance) {
        this.potion = potion;
        this.duration = duration;
        this.amplifier = amplifier;
        this.chance = chance;
    }

    public void resolve(@Nullable PotionEffect effect) { this.resolved = effect; }

    @Nullable public PotionEffect getResolved() { return resolved; }
}
