package mctmods.resourcedatapackloader.common.pack.definitions.entities;

import mctmods.resourcedatapackloader.common.util.ItemMatch;
import mctmods.resourcedatapackloader.common.util.dimension.WhereRule;
import mctmods.resourcedatapackloader.common.util.entity.Standing;

import java.util.List;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;

public record MobDropsDef(ResourceLocation key, List<String> entities, List<String> except, List<ItemMatch> strip, boolean stripTagged, List<Add> adds, List<String> ranks, WhereRule where, boolean includeVariants) {
    public record Add(Item item, int min, int max, float chance, List<ItemMatch> killerHolds, List<String> damageTypes, boolean requireAll, List<ItemMatch> unlessDropped, List<ItemMatch> killerWears, String advancement, Standing standing, String runs, int looting, boolean playerOnly, WhereRule where) {}
}
