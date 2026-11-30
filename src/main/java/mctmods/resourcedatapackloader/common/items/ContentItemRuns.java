package mctmods.resourcedatapackloader.common.items;

import mctmods.resourcedatapackloader.common.pack.definitions.items.ItemDef;
import mctmods.resourcedatapackloader.common.scripts.RdplApi;
import mctmods.resourcedatapackloader.common.scripts.engine.ScriptEngine;
import mctmods.resourcedatapackloader.common.util.ContentEffects;
import mctmods.resourcedatapackloader.common.util.entity.Functions;
import mctmods.resourcedatapackloader.core.util.LineCompat;

import java.util.HashMap;
import java.util.Map;
import javax.annotation.Nullable;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public final class ContentItemRuns {
    private ContentItemRuns() {}

    public static void finish(Level level, Player player, InteractionHand hand, Item item, ItemDef def) { finish(level, player, hand, item, def, player.blockPosition(), player.getDirection()); }

    public static void finish(Level level, Player player, InteractionHand hand, Item item, ItemDef def, BlockPos pos, Direction facing) {
        if (allowed(level, player, player.getItemInHand(hand), hand, def, pos, facing)) { ContentEffects.cooldown(player, new ItemStack(item), def.cooldown()); }
    }

    public static void used(Item item, ItemDef def, Level level, LivingEntity entity, ItemStack stack) {
        if (!(entity instanceof Player player)) { return; }
        if (allowed(level, player, stack, player.getUsedItemHand(), def, player.blockPosition(), player.getDirection())) { ContentEffects.cooldown(player, new ItemStack(item), def.cooldown()); }
    }

    public static ItemStack withContainer(@Nullable Item container, ItemStack stack, LivingEntity entity) {
        if (container == null) { return stack; }
        ItemStack left = new ItemStack(container);
        if (stack.isEmpty()) { return left; }
        if (entity instanceof Player player && !player.getInventory().add(left)) { LineCompat.drop(player, left); }
        return stack;
    }

    public static boolean allowed(Level level, Player player, ItemStack stack, InteractionHand hand, ItemDef def, BlockPos pos, Direction facing) {
        if (!level.isClientSide() && !def.runs().isEmpty() && player instanceof ServerPlayer server) { Functions.runAs(server, def.runs(), "The item " + def.key()); }
        if (def.script() == null || !(level instanceof ServerLevel server)) { return true; }
        Map<String, Object> bindings = new HashMap<>();
        bindings.put("rdpl", new RdplApi(server, player));
        bindings.put("item", stack);
        bindings.put("hand", hand.name());
        bindings.put("player", player);
        bindings.put("pos", pos);
        bindings.put("facing", facing.getName());
        return !"cancel".equals(ScriptEngine.run(def.script(), bindings));
    }
}
