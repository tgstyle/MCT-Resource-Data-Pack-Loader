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
import mctmods.resourcedatapackloader.core.util.concurrent.Registered;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;

public final class ContentHarvests {
    private static final String CROPS = "crops";
    private static final String AGE = "age";
    private static final String REPLANT = "replant";
    private static final String ADVANCEMENT = "advancement";
    private static final List<String> HARVEST_KEYS = List.of(CROPS, AGE, REPLANT, "requires", ADVANCEMENT, "team", "notTeam", "anyTeam", "tag", "objective", "scoreAtLeast", "scoreOf", "dietAtLeast", "dietCount");
    private static final Map<Block, Rule> BY_BLOCK = new HashMap<>();
    private static final PackGeneration GENERATION = new PackGeneration();

    private ContentHarvests() {}

    private record Rule(int age, boolean replant, String advancement, Standing standing) {}

    private static void reload() {
        BY_BLOCK.clear();
        GENERATION.stale();
        Json.eachObject(PackManager.HARVESTS, "crop harvests", ContentHarvests::read);
        if (!BY_BLOCK.isEmpty()) { Summary.info("content.harvests", "Loaded right-click harvest for " + BY_BLOCK.size() + " crop block(s)"); }
    }

    private static void read(ResourceLocation key, JsonObject json) {
        if (!ContentRegistry.available(Json.strings(json, "requires"), key)) { return; }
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
            String name = Json.asString(element, CROPS, "");
            Block block = Registered.block(name);
            if (block == null) {
                ContentLog.LOGGER.error("Crop harvest {} names the block {}, which nothing registers, skipping it", key, name);
                continue;
            }
            BY_BLOCK.put(block, rule);
        }
    }

    public static void onRightClick(PlayerInteractEvent.RightClickBlock event) {
        Player player = event.getEntity();
        if (event.getHand() != InteractionHand.MAIN_HAND || player.isShiftKeyDown() || player.isSpectator()) { return; }
        if (GENERATION.stale()) { reload(); }
        if (BY_BLOCK.isEmpty()) { return; }
        Level level = event.getLevel();
        BlockPos pos = event.getPos();
        BlockState state = level.getBlockState(pos);
        Rule rule = BY_BLOCK.get(state.getBlock());
        if (rule == null || !CropHarvest.ripe(state, rule.age()) || !level.mayInteract(player, pos)) { return; }
        if (player instanceof ServerPlayer holder && Advancements.lacks(holder, rule.advancement(), rule.standing())) { return; }
        event.setCanceled(true);
        event.setCancellationResult(InteractionResult.SUCCESS);
        if (!(level instanceof ServerLevel server) || !(player instanceof ServerPlayer holder) || !ContentCarry.asks(holder, pos)) { return; }
        CropHarvest.harvest(server, pos, state, player, rule.replant());
    }
}
