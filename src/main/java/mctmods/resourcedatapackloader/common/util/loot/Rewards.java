package mctmods.resourcedatapackloader.common.util.loot;

import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.LineCompat;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.phys.Vec3;

public final class Rewards {
    private Rewards() {}

    public static void loot(ServerLevel level, ServerPlayer player, String table, String asking) {
        if (table.isEmpty()) { return; }
        Identifier id = Identifier.tryParse(table);
        if (id == null) {
            ContentLog.LOGGER.error("{} names the loot table '{}', which is not a valid id, so nobody is handed loot", asking, table);
            return;
        }
        for (ItemStack stack : roll(level, player, id)) {
            if (!player.getInventory().add(stack)) { LineCompat.drop(player, stack); }
        }
    }

    public static List<ItemStack> roll(ServerLevel level, ServerPlayer player, Identifier id) {
        return drawn(level, id, new LootParams.Builder(level).withParameter(LootContextParams.THIS_ENTITY, player).withParameter(LootContextParams.ORIGIN, player.position()).withLuck(player.getLuck()).create(LootContextParamSets.GIFT));
    }

    public static List<ItemStack> roll(ServerLevel level, Identifier id) {
        return drawn(level, id, new LootParams.Builder(level).withParameter(LootContextParams.ORIGIN, Vec3.atCenterOf(level.getRespawnData().pos())).create(LootContextParamSets.CHEST));
    }

    private static List<ItemStack> drawn(ServerLevel level, Identifier id, LootParams params) {
        List<ItemStack> found = new ArrayList<>();
        for (ItemStack stack : level.getServer().reloadableRegistries().getLootTable(ResourceKey.create(Registries.LOOT_TABLE, id)).getRandomItems(params)) {
            if (!stack.isEmpty()) { found.add(stack); }
        }
        return found;
    }
}
