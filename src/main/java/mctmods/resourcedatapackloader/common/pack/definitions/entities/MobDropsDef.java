package mctmods.resourcedatapackloader.common.pack.definitions.entities;

import mctmods.resourcedatapackloader.common.cards.CardWhen;
import mctmods.resourcedatapackloader.common.pack.definitions.containers.FilterDef;
import mctmods.resourcedatapackloader.common.pack.definitions.items.AmountDef;
import mctmods.resourcedatapackloader.common.pack.definitions.scripts.ScriptRef;
import mctmods.resourcedatapackloader.common.scripts.call.RunSpec;
import mctmods.resourcedatapackloader.common.util.dimension.WhereRule;
import mctmods.resourcedatapackloader.common.util.entity.Standing;

import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;

public final class MobDropsDef {
    public final List<String> entities;
    public final List<String> except;
    public final List<FilterDef.Entry> strip;
    public final boolean stripTagged;
    public final Map<FilterDef.Entry, ItemStack> replace;
    public final List<Add> adds;
    public final List<String> ranks;
    public final WhereRule where;
    public final boolean includeVariants;
    @Nullable public final ScriptRef script;
    @Nullable public final CardWhen when;

    public MobDropsDef(List<String> entities, List<String> except, List<FilterDef.Entry> strip, boolean stripTagged, Map<FilterDef.Entry, ItemStack> replace, List<Add> adds, List<String> ranks, WhereRule where, boolean includeVariants, @Nullable ScriptRef script, @Nullable CardWhen when) {
        this.script = script;
        this.when = when;
        this.replace = replace;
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
        public final List<FilterDef.Entry> ifDropped;
        public final List<FilterDef.Entry> killerWears;
        public final String advancement;
        public final Standing standing;
        public final RunSpec runs;
        public final int looting;
        public final boolean playerOnly;
        public final WhereRule where;
        @Nullable public final AmountDef experience;

        public Add(ItemStack item, AmountDef count, float chance, List<FilterDef.Entry> killerHolds, List<String> damageTypes, boolean requireAll, List<FilterDef.Entry> unlessDropped, List<FilterDef.Entry> ifDropped, List<FilterDef.Entry> killerWears, String advancement, Standing standing, RunSpec runs, int looting, boolean playerOnly, WhereRule where, @Nullable AmountDef experience) {
            this.experience = experience;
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
            this.ifDropped = ifDropped;
        }
    }
}
