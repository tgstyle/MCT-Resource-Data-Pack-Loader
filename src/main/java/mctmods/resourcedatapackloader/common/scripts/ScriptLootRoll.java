package mctmods.resourcedatapackloader.common.scripts;

import mctmods.resourcedatapackloader.common.loot.LootTargets;
import mctmods.resourcedatapackloader.common.pack.definitions.scripts.EventFilter;
import mctmods.resourcedatapackloader.common.pack.definitions.scripts.ScriptEventDef;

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
import net.minecraftforge.registries.ForgeRegistries;

public final class ScriptLootRoll {
    private static final int MAX_ADDS = 32;
    private static boolean firing;
    private final List<ItemStack> drops;
    private int added;

    private ScriptLootRoll(List<ItemStack> drops) { this.drops = drops; }

    public static ScriptLootRoll over(List<ItemStack> drops) { return new ScriptLootRoll(drops); }

    public static void fire(@Nullable ResourceLocation name, LootContext context, List<ItemStack> drops) {
        if (firing || name == null || !ScriptEvents.has(ScriptEventDef.LOOT_ROLL)) { return; }
        Entity looted = context.getParamOrNull(LootContextParams.THIS_ENTITY);
        Entity killer = context.getParamOrNull(LootContextParams.KILLER_ENTITY);
        Player player = context.getParamOrNull(LootContextParams.LAST_DAMAGE_PLAYER);
        if (player == null && killer instanceof Player found) { player = found; }
        Vec3 origin = context.getParamOrNull(LootContextParams.ORIGIN);
        BlockPos pos = origin != null ? BlockPos.containing(origin) : BlockPos.ZERO;
        firing = true;
        try {
            if (ScriptEventHandlers.fireWith(ScriptEventDef.LOOT_ROLL, context.getLevel(), pos, null, looted, ScriptEventHandlers.held(player), player, ScriptEvents.DROPS, new ScriptLootRoll(drops), EventFilter.TABLE, name.toString(), EventFilter.TARGET_TYPE, LootTargets.typeOf(name))) { drops.clear(); }
        } finally {
            firing = false;
        }
    }

    public int size() { return drops.size(); }

    public ItemStack stack(int index) { return drops.get(index); }

    public void remove(int index) { drops.remove(index); }

    public void clear() { drops.clear(); }

    public void add(String item, int count) {
        ResourceLocation id = item == null ? null : ResourceLocation.tryParse(item);
        Item found = id == null ? null : ForgeRegistries.ITEMS.getValue(id);
        if (found == null || !ForgeRegistries.ITEMS.containsKey(id) || count < 1) { throw new IllegalArgumentException("Unknown item: " + item); }
        if (added >= MAX_ADDS) { throw new IllegalArgumentException("A loot_roll script can add at most 32 stacks"); }
        added++;
        drops.add(new ItemStack(found, count));
    }
}
