package mctmods.resourcedatapackloader.common.pack.definitions.effects;

import mctmods.resourcedatapackloader.common.pack.definitions.items.ItemNeed;

import net.minecraft.resources.ResourceLocation;
import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;

public record AnvilDef(ResourceLocation key, List<String> item, int itemCount, List<String> with, int withCount, String result, int resultCount, int levels, Map<String, Integer> enchantments,
                       String grants, boolean locks, @Nullable ItemNeed needs) {}
