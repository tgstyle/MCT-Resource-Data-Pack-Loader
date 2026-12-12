package mctmods.resourcedatapackloader.common.scripts;

import mctmods.resourcedatapackloader.common.loot.LootTargets;
import mctmods.resourcedatapackloader.common.pack.definitions.scripts.EventFilter;
import mctmods.resourcedatapackloader.common.pack.definitions.scripts.ScriptEventDef;
import mctmods.resourcedatapackloader.common.stacks.ContentStacks;

import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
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

    public static void fire(@Nullable ResourceLocation name, LootContext context, ObjectArrayList<ItemStack> drops) {
        if (firing || name == null || !ScriptEvents.has(ScriptEventDef.LOOT_ROLL)) { return; }
        Entity looted = context.getParamOrNull(LootContextParams.THIS_ENTITY);
        Entity attacker = context.getParamOrNull(LootContextParams.ATTACKING_ENTITY);
        Player player = player(context, attacker, looted);
        Vec3 origin = context.getParamOrNull(LootContextParams.ORIGIN);
        BlockPos pos = origin != null ? BlockPos.containing(origin) : player != null ? player.blockPosition() : BlockPos.ZERO;
        Entity entity = name.getPath().startsWith("entities/") ? looted : null;
        firing = true;
        try {
            if (ScriptEventHandlers.fireWith(ScriptEventDef.LOOT_ROLL, context.getLevel(), pos, null, entity, ScriptEventHandlers.held(player), player, ScriptEvents.DROPS, new ScriptLootRoll(drops), ScriptEvents.ENTITY, entity, EventFilter.TABLE, name.toString(), EventFilter.TARGET_TYPE, LootTargets.typeOf(name))) { drops.clear(); }
        }
        finally {
            firing = false;
        }
    }

    @Nullable private static Player player(LootContext context, @Nullable Entity attacker, @Nullable Entity looted) {
        if (context.getParamOrNull(LootContextParams.LAST_DAMAGE_PLAYER) != null) { return context.getParamOrNull(LootContextParams.LAST_DAMAGE_PLAYER); }
        if (attacker instanceof Player player) { return player; }
        return looted instanceof Player player ? player : null;
    }

    public int size() { return drops.size(); }

    public ItemStack stack(int index) { return drops.get(index); }

    public void remove(int index) { drops.remove(index); }

    public void clear() { drops.clear(); }

    public void add(String item, int count) {
        Item found = item == null ? null : ContentStacks.item(ResourceLocation.tryParse(item));
        if (found == null || count < 1) { throw new IllegalArgumentException("Unknown item: " + item); }
        if (added >= MAX_ADDS) { throw new IllegalArgumentException("A loot_roll script can add at most 32 stacks"); }
        added++;
        drops.add(new ItemStack(found, count));
    }
}
