package mctmods.resourcedatapackloader.common.pack.definitions.effects;

import mctmods.resourcedatapackloader.common.pack.definitions.items.ItemNeed;
import net.minecraft.util.ResourceLocation;
import java.util.Map;
import javax.annotation.Nullable;

public final class AnvilDef {
    public final ResourceLocation registryName;
    public final String item;
    public final int itemCount;
    public final String with;
    public final int withCount;
    public final String result;
    public final int resultCount;
    public final int levels;
    public final Map<String, Integer> enchantments;
    public final String grants;
    public final boolean locks;
    @Nullable public final ItemNeed needs;

    public AnvilDef(ResourceLocation registryName, String item, int itemCount, String with, int withCount, String result, int resultCount, int levels, Map<String, Integer> enchantments, String grants, boolean locks, @Nullable ItemNeed needs) {
        this.registryName = registryName;
        this.item = item;
        this.itemCount = itemCount;
        this.with = with;
        this.withCount = withCount;
        this.result = result;
        this.resultCount = resultCount;
        this.levels = levels;
        this.enchantments = enchantments;
        this.grants = grants;
        this.locks = locks;
        this.needs = needs;
    }
}
