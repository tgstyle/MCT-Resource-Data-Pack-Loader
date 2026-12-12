package mctmods.resourcedatapackloader.common.scripts;

import mctmods.resourcedatapackloader.common.loot.LootTargets;
import mctmods.resourcedatapackloader.common.pack.definitions.scripts.EventFilter;
import mctmods.resourcedatapackloader.common.pack.definitions.scripts.ScriptEventDef;
import mctmods.resourcedatapackloader.core.util.LineCompat;

import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.phys.Vec3;

public final class ScriptLootRoll {
    private static final int MAX_ADDS = 32;
    private static boolean firing;
    private final List<ItemStack> drops;
    private int added;

    private ScriptLootRoll(List<ItemStack> drops) { this.drops = drops; }

    public static ScriptLootRoll over(List<ItemStack> drops) { return new ScriptLootRoll(drops); }

    public static void fire(Identifier table, LootContext context, List<ItemStack> drops) {
        if (firing || !ScriptEvents.has(ScriptEventDef.LOOT_ROLL)) { return; }
        Entity looted = LineCompat.param(context, LootContextParams.THIS_ENTITY);
        Entity killer = LineCompat.param(context, LootContextParams.LAST_DAMAGE_PLAYER);
        if (killer == null) { killer = LineCompat.param(context, LootContextParams.ATTACKING_ENTITY); }
        Player player = killer instanceof Player found ? found : null;
        Vec3 origin = LineCompat.param(context, LootContextParams.ORIGIN);
        BlockPos pos = origin != null ? BlockPos.containing(origin) : looted != null ? looted.blockPosition() : killer != null ? killer.blockPosition() : BlockPos.ZERO;
        firing = true;
        try {
            if (ScriptEventHandlers.fireWith(ScriptEventDef.LOOT_ROLL, context.getLevel(), pos, null, looted, ScriptEventHandlers.held(player), player, ScriptEvents.DROPS, new ScriptLootRoll(drops), EventFilter.TABLE, table.toString(), EventFilter.TARGET_TYPE, LootTargets.typeOf(table))) { drops.clear(); }
        } finally {
            firing = false;
        }
    }

    public int size() { return drops.size(); }

    public ItemStack stack(int index) { return drops.get(index); }

    public void remove(int index) { drops.remove(index); }

    public void clear() { drops.clear(); }

    public void add(String item, int count) {
        Identifier id = item == null ? null : Identifier.tryParse(item);
        Item found = id == null ? null : BuiltInRegistries.ITEM.getOptional(id).orElse(null);
        if (found == null || count < 1) { throw new IllegalArgumentException("Unknown item: " + item); }
        if (added >= MAX_ADDS) { throw new IllegalArgumentException("A loot_roll script can add at most 32 stacks"); }
        added++;
        drops.add(new ItemStack(found, count));
    }
}
