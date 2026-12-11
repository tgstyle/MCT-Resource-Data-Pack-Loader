package mctmods.resourcedatapackloader.common.pack.definitions.blocks;

import mctmods.resourcedatapackloader.common.pack.definitions.items.DerivedDef;

import java.util.List;
import net.minecraft.resources.ResourceLocation;

public record DerivedBlockDef(ResourceLocation key, String creativeTab, List<String> requires, DerivedDef derived) {}
