package mctmods.resourcedatapackloader.common.util.loot;

import mctmods.resourcedatapackloader.common.rules.ContentLootSwitch;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.WorldServer;
import net.minecraft.world.storage.loot.LootContext;
import net.minecraft.world.storage.loot.LootTable;
import net.minecraftforge.items.ItemHandlerHelper;

public final class Rewards {
    private Rewards() {}

    public static void loot(WorldServer world, EntityPlayerMP player, String table) {
        if (table.isEmpty()) { return; }
        for (ItemStack stack : roll(world, new BlockPos(player), player, table)) { ItemHandlerHelper.giveItemToPlayer(player, stack); }
    }

    public static List<ItemStack> roll(WorldServer world, BlockPos at, @Nullable EntityPlayer player, String table) {
        LootTable rolled = world.getLootTableManager().getLootTableFromLocation(ContentLootSwitch.swap(world, at, new ResourceLocation(table)));
        LootContext.Builder builder = new LootContext.Builder(world);
        if (player != null) { builder.withLootedEntity(player).withPlayer(player).withLuck(player.getLuck()); }
        List<ItemStack> found = new ArrayList<>();
        for (ItemStack stack : rolled.generateLootForPools(world.rand, builder.build())) {
            if (!stack.isEmpty()) { found.add(stack); }
        }
        return found;
    }
}
