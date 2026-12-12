package mctmods.resourcedatapackloader.common.pack.definitions.entities;

import mctmods.resourcedatapackloader.common.cards.CardWhen;
import mctmods.resourcedatapackloader.common.pack.definitions.items.AmountDef;
import mctmods.resourcedatapackloader.common.pack.definitions.scripts.ScriptRef;
import mctmods.resourcedatapackloader.common.scripts.call.RunSpec;
import mctmods.resourcedatapackloader.common.util.ItemMatch;
import mctmods.resourcedatapackloader.common.util.dimension.WhereRule;
import mctmods.resourcedatapackloader.common.util.entity.Standing;

import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;

public record MobDropsDef(ResourceLocation key, List<String> entities, List<String> except, List<ItemMatch> strip, boolean stripTagged, Map<ItemMatch, Item> replace, List<Add> adds, List<String> ranks, WhereRule where, boolean includeVariants, @Nullable ScriptRef script, @Nullable CardWhen when) {
    public record Add(@Nullable Item item, int min, int max, float chance, List<ItemMatch> killerHolds, List<String> damageTypes, boolean requireAll, List<ItemMatch> unlessDropped, List<ItemMatch> ifDropped, List<ItemMatch> killerWears, String advancement, Standing standing, RunSpec runs, int looting, boolean playerOnly, WhereRule where, @Nullable AmountDef experience) {}
}
