package mctmods.resourcedatapackloader.common.pack.definitions.entities;

import mctmods.resourcedatapackloader.common.cards.CardWhen;
import mctmods.resourcedatapackloader.common.pack.definitions.items.AmountDef;
import mctmods.resourcedatapackloader.common.pack.definitions.scripts.ScriptRef;
import mctmods.resourcedatapackloader.common.scripts.call.RunSpec;
import mctmods.resourcedatapackloader.common.stacks.ContentStacks;
import mctmods.resourcedatapackloader.common.util.ItemSelection;
import mctmods.resourcedatapackloader.common.util.dimension.WhereRule;
import mctmods.resourcedatapackloader.common.util.entity.Standing;

import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

public record MobDropsDef(Identifier key, List<Identifier> ids, List<String> kinds, List<String> except, ItemSelection strip, boolean stripTagged, Map<ItemSelection, Swap> replace, List<Add> adds, List<String> ranks, WhereRule where, boolean includeVariants, @Nullable ScriptRef script, @Nullable CardWhen when) {
    public static final class Swap {
        private final Identifier owner;
        private final String item;
        @Nullable private Item found;
        private boolean looked;

        public Swap(Identifier owner, String item) {
            this.owner = owner;
            this.item = item;
        }

        @Nullable public Item item() {
            if (!looked) {
                looked = true;
                found = ContentStacks.find(owner, item);
            }
            return found;
        }
    }

    public static final class Add {
        private final Identifier owner;
        private final String item;
        private final AmountDef count;
        private final float chance;
        private final ItemSelection killerHolds;
        private final List<Identifier> damageTypes;
        private final boolean requireAll;
        private final ItemSelection unlessDropped;
        private final ItemSelection ifDropped;
        private final ItemSelection killerWears;
        private final String advancement;
        private final Standing standing;
        private final RunSpec runs;
        private final int looting;
        private final boolean playerOnly;
        private final WhereRule where;
        @Nullable private final AmountDef experience;
        @Nullable private Item found;
        private boolean looked;

        public Add(Identifier owner, String item, AmountDef count, float chance, ItemSelection killerHolds, List<Identifier> damageTypes, boolean requireAll, ItemSelection unlessDropped, ItemSelection ifDropped,
                   ItemSelection killerWears, String advancement, Standing standing, RunSpec runs, int looting, boolean playerOnly, WhereRule where, @Nullable AmountDef experience) {
            this.ifDropped = ifDropped;
            this.experience = experience;
            this.owner = owner;
            this.item = item;
            this.count = count;
            this.chance = chance;
            this.killerHolds = killerHolds;
            this.damageTypes = damageTypes;
            this.requireAll = requireAll;
            this.unlessDropped = unlessDropped;
            this.killerWears = killerWears;
            this.advancement = advancement;
            this.standing = standing;
            this.runs = runs;
            this.looting = looting;
            this.playerOnly = playerOnly;
            this.where = where;
        }

        public float chance() { return chance; }

        public ItemSelection killerWears() { return killerWears; }

        public String advancement() { return advancement; }

        public Standing standing() { return standing; }

        public RunSpec runs() { return runs; }

        public int looting() { return looting; }

        public boolean playerOnly() { return playerOnly; }

        public WhereRule where() { return where; }

        public AmountDef count() { return count; }

        public ItemSelection unlessDropped() { return unlessDropped; }

        public ItemSelection ifDropped() { return ifDropped; }

        @Nullable public AmountDef experience() { return experience; }

        public boolean hasItem() { return !item.isEmpty(); }

        public boolean holds(ItemStack killerStack, @Nullable Identifier damageType) {
            int given = 0;
            int met = 0;
            if (!killerHolds.unnamed()) {
                given++;
                if (killerHolds.matches(killerStack)) { met++; }
            }
            if (!damageTypes.isEmpty()) {
                given++;
                if (damageType != null && damageTypes.contains(damageType)) { met++; }
            }
            return given == 0 || (requireAll ? met == given : met > 0);
        }

        @Nullable public Item item() {
            if (!looked) {
                looked = true;
                found = ContentStacks.find(owner, item);
            }
            return found;
        }
    }
}
