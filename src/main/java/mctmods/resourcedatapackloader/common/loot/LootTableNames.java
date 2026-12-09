package mctmods.resourcedatapackloader.common.loot;

import net.minecraft.world.storage.loot.LootTable;
import net.minecraftforge.event.LootTableLoadEvent;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

public final class LootTableNames {
    @SubscribeEvent(priority = EventPriority.LOWEST) public static void onLootTableLoad(LootTableLoadEvent event) {
        LootTable table = event.getTable();
        if (table == null || table == LootTable.EMPTY_LOOT_TABLE) { return; }
        ((NamedLootTable) table).rdpl$setName(event.getName());
    }
}
