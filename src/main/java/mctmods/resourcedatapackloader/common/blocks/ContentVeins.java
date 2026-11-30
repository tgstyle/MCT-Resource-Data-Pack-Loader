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
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import javax.annotation.Nullable;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.World;
import net.minecraftforge.common.util.FakePlayer;
import net.minecraftforge.event.world.BlockEvent;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

public final class ContentVeins {
    private static final String TOOLS = "tools";
    private static final float EXHAUSTION_PER_POINT = 4.0F;
    private static final List<String> VEIN_KEYS = Collections.unmodifiableList(Arrays.asList("requires", ContentParser.BLOCKS, TOOLS, "limit", "hunger", "advancement", "team", "notTeam", "anyTeam", "tag", "objective", "scoreAtLeast", "scoreOf", "dietAtLeast", "dietCount"));
    private static final List<Rule> RULES = new ArrayList<>();
    private static final PackGeneration GENERATION = new PackGeneration();
    private static boolean veining;
    private static EntityPlayerMP veiner;
    private static BlockPos veinPos;

    private ContentVeins() {}

    private static final class Rule {
        final BlockGroup group;
        final List<ItemStack> tools;
        final int limit;
        final float hunger;
        final String advancement;
        final Standing standing;

        Rule(BlockGroup group, List<ItemStack> tools, int limit, float hunger, String advancement, Standing standing) {
            this.group = group;
            this.tools = tools;
            this.limit = limit;
            this.hunger = hunger;
            this.advancement = advancement;
            this.standing = standing;
        }

        boolean holds(ItemStack held) {
            for (ItemStack tool : tools) {
                if (ContentStacks.matches(held, tool.getItem(), tool.getMetadata())) { return true; }
            }
            return false;
        }
    }

    private static void reload() { PackGeneration.reload(RULES, PackManager.VEINS, "vein mining", "content.veins", "vein mining group(s)", ContentVeins::read); }

    private static void read(ResourceLocation key, JsonObject json) {
        Json.unknownKeys(json, "the top level", VEIN_KEYS);
        if (!ContentRegistry.available(json, key)) { return; }
        BlockGroup group = new BlockGroup();
        for (BlockMatchDef match : ContentParser.matches(key, json, ContentParser.BLOCKS)) { group.add(match, key, ContentParser.BLOCKS); }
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
        RULES.add(new Rule(group, tools, MathHelper.clamp(Json.getInt(json, "limit", 16), 1, 256), Math.max(0.0F, Json.getFloat(json, "hunger", 0.1F)), Json.getString(json, "advancement", "").trim(), standing));
    }

    @Nullable private static Rule ruleFor(EntityPlayerMP player, IBlockState state, ItemStack held) {
        for (Rule rule : RULES) {
            if (!rule.advancement.isEmpty() && !Advancements.has(player, rule.advancement)) { continue; }
            if (!rule.standing.met(player)) { continue; }
            if (rule.group.contains(state) && rule.holds(held)) { return rule; }
        }
        return null;
    }

    @SubscribeEvent(priority = EventPriority.LOWEST) public static void onBreak(BlockEvent.BreakEvent event) {
        if (veining || ContentColumns.clearing() || ContentCarry.probing() || event.getWorld().isRemote || !(event.getPlayer() instanceof EntityPlayerMP) || event.getPlayer() instanceof FakePlayer) { return; }
        EntityPlayerMP player = (EntityPlayerMP) event.getPlayer();
        if (player.isCreative() || player.isSpectator() || idle()) { return; }
        IBlockState state = event.getState();
        Rule rule = ruleFor(player, state, player.getHeldItemMainhand());
        if (rule == null) { return; }
        ItemStack tool = player.getHeldItemMainhand();
        float speed = tool.getDestroySpeed(state);
        if (worn(tool, state, 1.0F)) { return; }
        veining = true;
        veiner = player;
        try {
            for (BlockPos pos : connected(event.getWorld(), event.getPos(), state.getBlock(), rule)) {
                ItemStack held = player.getHeldItemMainhand();
                if (!rule.holds(held) || worn(held, state, speed) || player.getFoodStats().getFoodLevel() <= 0) { break; }
                veinPos = pos;
                player.interactionManager.tryHarvestBlock(pos);
                player.addExhaustion(rule.hunger * EXHAUSTION_PER_POINT);
            }
        }
        finally {
            veining = false;
            veiner = null;
            veinPos = null;
        }
    }

    private static boolean idle() {
        if (GENERATION.stale()) { reload(); }
        return RULES.isEmpty();
    }

    public static boolean veining(EntityPlayer player) { return veining && player == veiner; }

    private static boolean worn(ItemStack held, IBlockState state, float speed) { return held.getDestroySpeed(state) < speed || (held.getMaxDamage() > 0 && held.getItemDamage() >= held.getMaxDamage()); }

    public static boolean nested(EntityPlayer player, BlockPos pos) { return veining(player) && !pos.equals(veinPos); }

    @SubscribeEvent(priority = EventPriority.HIGHEST) public static void onNested(BlockEvent.BreakEvent event) {
        if (nested(event.getPlayer(), event.getPos())) { event.setCanceled(true); }
    }

    private static List<BlockPos> connected(World world, BlockPos origin, Block block, Rule rule) {
        List<BlockPos> found = new ArrayList<>();
        Set<BlockPos> seen = new HashSet<>();
        ArrayDeque<BlockPos> queue = new ArrayDeque<>();
        seen.add(origin);
        queue.add(origin);
        while (!queue.isEmpty() && found.size() < rule.limit) {
            BlockPos at = queue.poll();
            for (int step = 0; step < 27 && found.size() < rule.limit; step++) {
                BlockPos next = at.add(step % 3 - 1, step / 3 % 3 - 1, step / 9 - 1);
                if (!seen.add(next)) { continue; }
                IBlockState neighbor = world.getBlockState(next);
                if (neighbor.getBlock() != block || !rule.group.contains(neighbor)) { continue; }
                found.add(next);
                queue.add(next);
            }
        }
        return found;
    }
}
