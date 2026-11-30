package mctmods.resourcedatapackloader.common.pack.definitions.entities;

import javax.annotation.Nullable;
import net.minecraft.nbt.NBTTagCompound;

public final class RankUseDef {
    public final String item;
    @Nullable public final NBTTagCompound tag;
    public final int weight;
    public final int count;
    public final int cooldown;
    public final int lifetime;

    public RankUseDef(String item, @Nullable NBTTagCompound tag, int weight, int count, int cooldown, int lifetime) {
        this.item = item;
        this.tag = tag;
        this.weight = weight;
        this.count = count;
        this.cooldown = cooldown;
        this.lifetime = lifetime;
    }
}
