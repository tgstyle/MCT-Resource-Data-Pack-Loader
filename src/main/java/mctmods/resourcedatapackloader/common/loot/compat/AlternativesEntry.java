package mctmods.resourcedatapackloader.common.loot.compat;

import java.util.List;
import java.util.Random;
import javax.annotation.Nonnull;
import net.minecraft.world.storage.loot.LootContext;
import net.minecraft.world.storage.loot.LootEntry;
import net.minecraft.world.storage.loot.conditions.LootCondition;

public class AlternativesEntry extends CompositeEntry {
    public AlternativesEntry(LootEntry[] children, int weight, int quality, LootCondition[] conditions, String entryName) { super(children, weight, quality, conditions, entryName); }

    @Override protected boolean expandChildren(@Nonnull Random rand, @Nonnull LootContext context, @Nonnull List<LootEntry> into) {
        for (LootEntry child : children) {
            if (expandEntry(child, rand, context, into)) { return true; }
        }
        return false;
    }
}
