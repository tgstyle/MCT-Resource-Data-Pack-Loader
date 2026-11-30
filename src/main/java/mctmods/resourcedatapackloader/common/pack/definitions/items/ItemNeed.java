package mctmods.resourcedatapackloader.common.pack.definitions.items;

import mctmods.resourcedatapackloader.common.util.entity.Advancements;
import mctmods.resourcedatapackloader.common.util.entity.Standing;

import net.minecraft.server.level.ServerPlayer;

public record ItemNeed(String advancement, Standing standing) {
    public boolean met(ServerPlayer player) { return (advancement.isEmpty() || Advancements.has(player, advancement)) && standing.met(player); }
}
