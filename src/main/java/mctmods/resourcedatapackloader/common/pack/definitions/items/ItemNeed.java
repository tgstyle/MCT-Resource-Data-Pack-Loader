package mctmods.resourcedatapackloader.common.pack.definitions.items;

import mctmods.resourcedatapackloader.common.util.entity.Advancements;
import mctmods.resourcedatapackloader.common.util.entity.Standing;

import net.minecraft.entity.player.EntityPlayer;

public final class ItemNeed {
    public final String advancement;
    public final Standing standing;

    public ItemNeed(String advancement, Standing standing) {
        this.advancement = advancement;
        this.standing = standing;
    }

    public boolean met(EntityPlayer player) { return (advancement.isEmpty() || Advancements.has(player, advancement)) && standing.met(player); }
}
