package mctmods.resourcedatapackloader.common.pack.definitions.blocks;

import mctmods.resourcedatapackloader.common.pack.definitions.items.DerivedDef;

import java.util.List;
import net.minecraft.resources.Identifier;

public record DerivedBlockDef(Identifier key, String creativeTab, List<String> requires, DerivedDef derived) {}
