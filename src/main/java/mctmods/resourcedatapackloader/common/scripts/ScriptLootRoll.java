package mctmods.resourcedatapackloader.common.scripts;

import mctmods.resourcedatapackloader.common.entities.EntityLootTables;
import mctmods.resourcedatapackloader.common.pack.definitions.scripts.EventFilter;
import mctmods.resourcedatapackloader.common.pack.definitions.scripts.ScriptEventDef;

import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.storage.loot.LootContext;

public final class ScriptLootRoll {
    private static final int MAX_ADDS = 32;
    private static boolean firing;
    private final List<ItemStack> drops;
    private int added;

    private ScriptLootRoll(List<ItemStack> drops) { this.drops = drops; }

    public static ScriptLootRoll over(List<ItemStack> drops) { return new ScriptLootRoll(drops); }

    public static void fire(@Nullable ResourceLocation name, LootContext context, List<ItemStack> drops) {
        if (firing || name == null || !ScriptEvents.has(ScriptEventDef.LOOT_ROLL)) { return; }
        Entity looted = context.getLootedEntity();
        Entity killer = context.getKillerPlayer();
        EntityPlayer player = killer instanceof EntityPlayer ? (EntityPlayer) killer : null;
        BlockPos pos = looted != null ? looted.getPosition() : player != null ? player.getPosition() : BlockPos.ORIGIN;
        firing = true;
        try {
            if (ScriptEventHandlers.fireWith(ScriptEventDef.LOOT_ROLL, context.getWorld(), pos, null, looted, ScriptEventHandlers.held(player), player, ScriptEvents.DROPS, new ScriptLootRoll(drops), EventFilter.TABLE, name.toString(), EventFilter.TARGET_TYPE, targetType(name))) { drops.clear(); }
        } finally {
            firing = false;
        }
    }

    private static String targetType(ResourceLocation name) {
        String path = name.getPath();
        if (path.startsWith("chests/")) { return "chest"; }
        if (path.startsWith("blocks/")) { return "block"; }
        if (path.startsWith("entities/") || EntityLootTables.owns(name)) { return "entity"; }
        return path.startsWith("gameplay/fishing") ? "fishing" : "other";
    }

    public int size() { return drops.size(); }

    public ItemStack stack(int index) { return drops.get(index); }

    public void remove(int index) { drops.remove(index); }

    public void clear() { drops.clear(); }

    public void add(String item, int count) {
        Item found = item == null ? null : Item.getByNameOrId(item);
        if (found == null || count < 1) { throw new IllegalArgumentException("Unknown item: " + item); }
        if (added >= MAX_ADDS) { throw new IllegalArgumentException("A loot_roll script can add at most 32 stacks"); }
        added++;
        drops.add(new ItemStack(found, count));
    }
}
