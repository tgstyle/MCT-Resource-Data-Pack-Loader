package mctmods.resourcedatapackloader.common.pack.definitions.entities;

import javax.annotation.Nullable;
import net.minecraft.nbt.CompoundTag;

public record RankUseDef(String item, @Nullable CompoundTag tag, int weight, int count, int cooldown, int lifetime) {}
