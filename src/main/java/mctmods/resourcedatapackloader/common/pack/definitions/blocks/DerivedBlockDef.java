package mctmods.resourcedatapackloader.common.pack.definitions.blocks;

import mctmods.resourcedatapackloader.common.pack.definitions.items.DerivedDef;

import java.util.List;
import net.minecraft.util.ResourceLocation;

public final class DerivedBlockDef {
    public final ResourceLocation key;
    public final String creativeTab;
    public final List<String> requires;
    public final DerivedDef derived;

    public DerivedBlockDef(ResourceLocation key, String creativeTab, List<String> requires, DerivedDef derived) {
        this.key = key;
        this.creativeTab = creativeTab;
        this.requires = requires;
        this.derived = derived;
    }
}
