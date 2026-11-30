package mctmods.resourcedatapackloader.common.hardness;

import mctmods.resourcedatapackloader.common.carry.ContentCarry;
import mctmods.resourcedatapackloader.common.pack.loading.ContentRegistry;
import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.util.entity.Advancements;
import mctmods.resourcedatapackloader.common.util.entity.Standing;
import mctmods.resourcedatapackloader.common.util.loot.CropHarvest;
import mctmods.resourcedatapackloader.common.util.worldgen.PackGeneration;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.Summary;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.init.Enchantments;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.registry.ForgeRegistries;

public final class ContentHarvests {
    private static final String CROPS = "crops";
    private static final String AGE = "age";
    private static final String REPLANT = "replant";
    private static final String ADVANCEMENT = "advancement";
    private static final List<String> HARVEST_KEYS = Collections.unmodifiableList(Arrays.asList(CROPS, AGE, REPLANT, "requires", ADVANCEMENT, "team", "notTeam", "anyTeam", "tag", "objective", "scoreAtLeast", "scoreOf", "dietAtLeast", "dietCount"));
    private static final Map<Block, Rule> BY_BLOCK = new HashMap<>();
    private static final PackGeneration GENERATION = new PackGeneration();

    private ContentHarvests() {}

    private static final class Rule {
        final int age;
        final boolean replant;
        final String advancement;
        final Standing standing;

        Rule(int age, boolean replant, String advancement, Standing standing) {
            this.age = age;
            this.replant = replant;
            this.advancement = advancement;
            this.standing = standing;
        }
    }

    private static void reload() {
        BY_BLOCK.clear();
        GENERATION.stale();
        Json.eachObject(PackManager.HARVESTS, "crop harvests", ContentHarvests::read);
        if (!BY_BLOCK.isEmpty()) { Summary.info("content.harvests", "Loaded right-click harvest for " + BY_BLOCK.size() + " crop block(s)"); }
    }

    private static void read(ResourceLocation key, JsonObject json) {
        if (!ContentRegistry.available(json, key)) { return; }
        Json.unknownKeys(json, "the top level", HARVEST_KEYS);
        if (!json.has(CROPS)) {
            ContentLog.LOGGER.error("Crop harvest {} names no crops, ignoring it", key);
            return;
        }
        Standing standing = Standing.parse(json);
        if (standing.halfScore()) {
            ContentLog.LOGGER.error("Crop harvest {} sets only one of objective and scoreAtLeast, so it leaves the score condition out", key);
            standing = standing.withoutScore();
        }
        Rule rule = new Rule(Json.getInt(json, AGE, -1), Json.getBoolean(json, REPLANT, true), Json.getString(json, ADVANCEMENT, "").trim(), standing);
        for (JsonElement element : Json.getJsonArray(json, CROPS)) {
            ResourceLocation name = new ResourceLocation(Json.getString(element, CROPS));
            if (!ForgeRegistries.BLOCKS.containsKey(name)) {
                ContentLog.LOGGER.error("Crop harvest {} names the block {}, which nothing registers, skipping it", key, name);
                continue;
            }
            BY_BLOCK.put(ForgeRegistries.BLOCKS.getValue(name), rule);
        }
    }

    @SuppressWarnings("ConstantConditions") @SubscribeEvent public static void onRightClick(PlayerInteractEvent.RightClickBlock event) {
        EntityPlayer player = event.getEntityPlayer();
        if (event.getHand() != EnumHand.MAIN_HAND || player.isSneaking() || player.isSpectator()) { return; }
        if (GENERATION.stale()) { reload(); }
        if (BY_BLOCK.isEmpty()) { return; }
        World world = event.getWorld();
        BlockPos pos = event.getPos();
        IBlockState state = world.getBlockState(pos);
        Rule rule = BY_BLOCK.get(state.getBlock());
        if (rule == null || !CropHarvest.ripe(state, rule.age) || !world.isBlockModifiable(player, pos)) { return; }
        if (!world.isRemote && Advancements.lacks(player, rule.advancement, rule.standing)) { return; }
        event.setCanceled(true);
        event.setCancellationResult(EnumActionResult.SUCCESS);
        if (world.isRemote || !ContentCarry.asks((EntityPlayerMP) player, pos)) { return; }
        CropHarvest.harvest(world, pos, state, player, EnchantmentHelper.getEnchantmentLevel(Enchantments.FORTUNE, player.getHeldItemMainhand()), rule.replant);
    }
}
