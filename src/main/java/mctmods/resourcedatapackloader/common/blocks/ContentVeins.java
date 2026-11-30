package mctmods.resourcedatapackloader.common.blocks;

import mctmods.resourcedatapackloader.common.carry.ContentCarry;
import mctmods.resourcedatapackloader.common.pack.definitions.blocks.BlockMatchDef;
import mctmods.resourcedatapackloader.common.pack.loading.ContentRegistry;
import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.pack.loading.parsers.ContentParser;
import mctmods.resourcedatapackloader.common.stacks.ContentStacks;
import mctmods.resourcedatapackloader.common.util.entity.Advancements;
import mctmods.resourcedatapackloader.common.util.entity.Standing;
import mctmods.resourcedatapackloader.common.util.worldgen.PackGeneration;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import javax.annotation.Nullable;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.common.util.FakePlayer;
import net.neoforged.neoforge.event.level.BlockEvent;

public final class ContentVeins {
    private static final String BLOCKS = "blocks";
    private static final String TOOLS = "tools";
    private static final float EXHAUSTION_PER_POINT = 4.0F;
    private static final List<String> VEIN_KEYS = List.of("requires", BLOCKS, TOOLS, "limit", "hunger", "advancement", "team", "notTeam", "anyTeam", "tag", "objective", "scoreAtLeast", "scoreOf", "dietAtLeast", "dietCount");
    private static final List<Rule> RULES = new ArrayList<>();
    private static final PackGeneration GENERATION = new PackGeneration();
    private static boolean veining;
    private static ServerPlayer veiner;
    private static BlockPos veinPos;

    private ContentVeins() {}

    private record Rule(BlockGroup group, List<ItemStack> tools, int limit, float hunger, String advancement, Standing standing) {
        boolean holds(ItemStack held) {
            for (ItemStack tool : tools) {
                if (ContentStacks.matches(held, tool)) { return true; }
            }
            return false;
        }
    }

    private static boolean idle() {
        if (GENERATION.stale()) { reload(); }
        return RULES.isEmpty();
    }

    private static void reload() { PackGeneration.reload(RULES, PackManager.VEINS, "vein mining", "content.veins", "vein mining group(s)", ContentVeins::read); }

    private static void read(ResourceLocation key, JsonObject json) {
        Json.unknownKeys(json, "the top level", VEIN_KEYS);
        if (!ContentRegistry.available(Json.strings(json, "requires"), key)) { return; }
        BlockGroup group = new BlockGroup();
        for (BlockMatchDef match : ContentParser.matches(key, json, BLOCKS)) { group.add(match, "Vein mining " + key, BLOCKS); }
        List<ItemStack> tools = new ArrayList<>();
        for (String name : Json.strings(json, TOOLS)) {
            ItemStack stack = ContentStacks.parse(key, name, 1);
            if (!stack.isEmpty()) { tools.add(stack); }
        }
        if (group.isEmpty() || tools.isEmpty()) {
            ContentLog.LOGGER.error("Vein mining {} names no registered blocks or no registered tools, ignoring it", key);
            return;
        }
        Standing standing = Standing.parse(json);
        if (standing.halfScore()) {
            ContentLog.LOGGER.error("Vein mining {} sets only one of objective and scoreAtLeast, so it leaves the score condition out", key);
            standing = standing.withoutScore();
        }
        RULES.add(new Rule(group, tools, Mth.clamp(Json.getInt(json, "limit", 16), 1, 256), Math.max(0.0F, Json.getFloat(json, "hunger", 0.1F)), Json.getString(json, "advancement", "").trim(), standing));
    }

    @Nullable private static Rule ruleFor(ServerPlayer player, BlockState state, ItemStack held) {
        for (Rule rule : RULES) {
            if (!rule.advancement().isEmpty() && !Advancements.has(player, rule.advancement())) { continue; }
            if (!rule.standing().met(player)) { continue; }
            if (rule.group().contains(state) && rule.holds(held)) { return rule; }
        }
        return null;
    }

    public static void onBreak(BlockEvent.BreakEvent event) {
        if (veining || ContentColumns.clearing() || ContentCarry.probing() || !(event.getLevel() instanceof ServerLevel level) || !(event.getPlayer() instanceof ServerPlayer player) || player instanceof FakePlayer) { return; }
        if (player.isCreative() || player.isSpectator()) { return; }
        if (idle()) { return; }
        BlockState state = event.getState();
        Rule rule = ruleFor(player, state, player.getMainHandItem());
        if (rule == null) { return; }
        float speed = player.getMainHandItem().getDestroySpeed(state);
        if (speed < 1.0F) { return; }
        veining = true;
        veiner = player;
        try {
            for (BlockPos pos : connected(level, event.getPos(), state.getBlock(), rule)) {
                ItemStack held = player.getMainHandItem();
                if (!rule.holds(held) || held.getDestroySpeed(state) < speed || player.getFoodData().getFoodLevel() <= 0) { break; }
                veinPos = pos;
                player.gameMode.destroyBlock(pos);
                player.causeFoodExhaustion(rule.hunger() * EXHAUSTION_PER_POINT);
            }
        }
        finally {
            veining = false;
            veiner = null;
            veinPos = null;
        }
    }

    public static boolean nested(Player player, BlockPos pos) { return veining && player == veiner && !pos.equals(veinPos); }

    public static void onNested(BlockEvent.BreakEvent event) {
        if (nested(event.getPlayer(), event.getPos())) { event.setCanceled(true); }
    }

    private static List<BlockPos> connected(ServerLevel level, BlockPos origin, Block block, Rule rule) {
        List<BlockPos> found = new ArrayList<>();
        Set<BlockPos> seen = new HashSet<>();
        ArrayDeque<BlockPos> queue = new ArrayDeque<>();
        seen.add(origin);
        queue.add(origin);
        while (!queue.isEmpty() && found.size() < rule.limit()) {
            BlockPos at = queue.poll();
            for (int step = 0; step < 27 && found.size() < rule.limit(); step++) {
                BlockPos next = at.offset(step % 3 - 1, step / 3 % 3 - 1, step / 9 - 1);
                if (!seen.add(next)) { continue; }
                BlockState neighbor = level.getBlockState(next);
                if (neighbor.getBlock() != block || !rule.group().contains(neighbor)) { continue; }
                found.add(next);
                queue.add(next);
            }
        }
        return found;
    }
}
