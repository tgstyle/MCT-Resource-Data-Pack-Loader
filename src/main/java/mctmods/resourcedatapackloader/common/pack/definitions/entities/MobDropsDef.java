package mctmods.resourcedatapackloader.common.pack.definitions.entities;

import mctmods.resourcedatapackloader.common.pack.definitions.containers.FilterDef;
import mctmods.resourcedatapackloader.common.pack.definitions.items.AmountDef;

import mctmods.resourcedatapackloader.common.util.dimension.WhereRule;
import mctmods.resourcedatapackloader.common.util.entity.Standing;

import java.util.List;
import net.minecraft.item.ItemStack;

public final class MobDropsDef {
    public final List<String> entities;
    public final List<String> except;
    public final List<FilterDef.Entry> strip;
    public final boolean stripTagged;
    public final List<Add> adds;
    public final List<String> ranks;
    public final WhereRule where;
    public final boolean includeVariants;

    public MobDropsDef(List<String> entities, List<String> except, List<FilterDef.Entry> strip, boolean stripTagged, List<Add> adds, List<String> ranks, WhereRule where, boolean includeVariants) {
        this.includeVariants = includeVariants;
        this.entities = entities;
        this.except = except;
        this.strip = strip;
        this.stripTagged = stripTagged;
        this.adds = adds;
        this.ranks = ranks;
        this.where = where;
    }

    public static final class Add {
        public final ItemStack item;
        public final AmountDef count;
        public final float chance;
        public final List<FilterDef.Entry> killerHolds;
        public final List<String> damageTypes;
        public final boolean requireAll;
        public final List<FilterDef.Entry> unlessDropped;
        public final List<FilterDef.Entry> killerWears;
        public final String advancement;
        public final Standing standing;
        public final String runs;
        public final int looting;
        public final boolean playerOnly;
        public final WhereRule where;

        public Add(ItemStack item, AmountDef count, float chance, List<FilterDef.Entry> killerHolds, List<String> damageTypes, boolean requireAll, List<FilterDef.Entry> unlessDropped, List<FilterDef.Entry> killerWears, String advancement, Standing standing, String runs, int looting, boolean playerOnly, WhereRule where) {
            this.killerWears = killerWears;
            this.advancement = advancement;
            this.standing = standing;
            this.runs = runs;
            this.looting = looting;
            this.playerOnly = playerOnly;
            this.where = where;
            this.item = item;
            this.count = count;
            this.chance = chance;
            this.killerHolds = killerHolds;
            this.damageTypes = damageTypes;
            this.requireAll = requireAll;
            this.unlessDropped = unlessDropped;
        }
    }
}
