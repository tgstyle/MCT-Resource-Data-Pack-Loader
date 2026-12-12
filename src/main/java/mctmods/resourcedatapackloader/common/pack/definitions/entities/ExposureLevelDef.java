package mctmods.resourcedatapackloader.common.pack.definitions.entities;

import mctmods.resourcedatapackloader.common.pack.definitions.effects.PotionEffectDef;
import mctmods.resourcedatapackloader.common.scripts.call.RunSpec;

import java.util.List;

public final class ExposureLevelDef {
    public final String effect;
    public final float damage;
    public final int damageInterval;
    public final List<PotionEffectDef> extras;
    public final RunSpec onEnter;

    public ExposureLevelDef(String effect, float damage, int damageInterval, List<PotionEffectDef> extras, RunSpec onEnter) {
        this.effect = effect;
        this.damage = damage;
        this.damageInterval = damageInterval;
        this.extras = extras;
        this.onEnter = onEnter;
    }
}
