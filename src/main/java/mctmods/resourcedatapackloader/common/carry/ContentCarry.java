package mctmods.resourcedatapackloader.common.carry;

import mctmods.resourcedatapackloader.ResourceDataPackLoader;
import mctmods.resourcedatapackloader.common.blocks.BlockGroup;
import mctmods.resourcedatapackloader.common.cards.CardEvents;
import mctmods.resourcedatapackloader.common.entities.ContentEntities;
import mctmods.resourcedatapackloader.common.pack.definitions.blocks.BlockMatchDef;
import mctmods.resourcedatapackloader.common.pack.loading.ContentRegistry;
import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.pack.loading.parsers.ContentParser;
import mctmods.resourcedatapackloader.common.util.entity.Advancements;
import mctmods.resourcedatapackloader.common.util.entity.PlayerPersisted;
import mctmods.resourcedatapackloader.common.util.entity.Standing;
import mctmods.resourcedatapackloader.common.util.worldgen.PackGeneration;
import mctmods.resourcedatapackloader.core.config.Settings;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.LineCompat;
import mctmods.resourcedatapackloader.core.util.concurrent.Registered;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import javax.annotation.Nullable;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtUtils;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.ProblemReporter;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.storage.TagValueInput;
import net.minecraft.world.level.storage.TagValueOutput;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.neoforged.neoforge.common.CommonHooks;
import net.neoforged.neoforge.common.util.BlockSnapshot;
import net.neoforged.neoforge.event.EventHooks;
import net.neoforged.neoforge.event.entity.living.LivingDeathEvent;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;

public final class ContentCarry {
    private static final String BLOCKS = "blocks";
    private static final String MOBS = "mobs";
    private static final String ON_DEATH = "onDeath";
    private static final String KEEP = "keep";
    private static final String DROP = "drop";
    private static final String RELEASE = "release";
    private static final String INCLUDE_VARIANTS = "includeVariants";
    private static final List<String> DEATH_MODES = List.of(KEEP, DROP, RELEASE);
    private static final List<String> CARRY_KEYS = List.of("requires", BLOCKS, MOBS, INCLUDE_VARIANTS, ON_DEATH, "advancement", "team", "notTeam", "anyTeam", "tag", "objective", "scoreAtLeast", "scoreOf", "dietAtLeast", "dietCount");
    private static final String CARRY = "rdplCarry";
    private static final String KIND = "kind";
    private static final String BLOCK = "block";
    private static final String MOB = "mob";
    private static final String STATE = "state";
    private static final String TILE = "tile";
    private static final String ID = "id";
    public static final String DENIED = "rdpl.carry.denied";
    private static final int EVERY = 10;
    private static final Identifier CARRIED = ResourceDataPackLoader.id("carry");
    private static final List<Entry> ENTRIES = new ArrayList<>();
    private static final PackGeneration GENERATION = new PackGeneration();
    private static boolean breaking;
    private static boolean probing;

    private ContentCarry() {}

    private static final class Entry {
        final BlockGroup blocks = new BlockGroup();
        final Set<EntityType<?>> mobs = new HashSet<>();
        final String advancement;
        final Standing standing;
        final String onDeath;
        final boolean includeVariants;

        Entry(String advancement, Standing standing, String onDeath, boolean includeVariants) {
            this.advancement = advancement;
            this.standing = standing;
            this.onDeath = onDeath;
            this.includeVariants = includeVariants;
        }

        boolean lists(EntityType<?> type) {
            if (mobs.contains(type)) { return true; }
            if (!includeVariants) { return false; }
            for (EntityType<?> base = ContentEntities.base(type); base != null; base = ContentEntities.base(base)) {
                if (mobs.contains(base)) { return true; }
            }
            return false;
        }
    }

    public static boolean breaking() { return breaking; }

    public static boolean probing() { return probing; }

    public static ItemStack carried(Player player) {
        CompoundTag held = PlayerPersisted.read(player, CARRY);
        if (!BLOCK.equals(held.getStringOr(KIND, ""))) { return ItemStack.EMPTY; }
        Block block = Registered.block(LineCompat.stateName(held.getCompoundOrEmpty(STATE)));
        return block == null || block.asItem() == Items.AIR ? ItemStack.EMPTY : new ItemStack(block.asItem());
    }

    public static boolean asks(ServerPlayer player, BlockPos pos) {
        probing = true;
        try { return permits(player, pos, player.level().getBlockState(pos)); }
        finally { probing = false; }
    }

    public static boolean listsMob(Entity target) {
        rules();
        for (Entry entry : ENTRIES) {
            if (entry.lists(target.getType())) { return true; }
        }
        return false;
    }

    private static boolean listsBlock(BlockState state) {
        for (Entry entry : ENTRIES) {
            if (entry.blocks.contains(state)) { return true; }
        }
        return false;
    }

    @Nullable private static Entry allowing(ServerPlayer player, BlockState state) {
        for (Entry entry : ENTRIES) {
            if (entry.blocks.contains(state) && !Advancements.lacks(player, entry.advancement, entry.standing)) { return entry; }
        }
        return null;
    }

    @Nullable private static Entry allowing(ServerPlayer player, EntityType<?> mob) {
        for (Entry entry : ENTRIES) {
            if (entry.lists(mob) && !Advancements.lacks(player, entry.advancement, entry.standing)) { return entry; }
        }
        return null;
    }

    private static void rules() {
        if (GENERATION.stale()) { reload(); }
    }

    private static void reload() {
        ENTRIES.clear();
        Json.eachObject(PackManager.CARRIES, "carries", ContentCarry::read);
        if (!ENTRIES.isEmpty()) { ContentLog.LOGGER.info("Loaded carrying: {} file(s)", ENTRIES.size()); }
    }

    private static EntityType<?> mob(String name) { return Registered.find(BuiltInRegistries.ENTITY_TYPE, Identifier.tryParse(Settings.lower(name))); }

    private static void read(Identifier key, JsonObject json) {
        Json.unknownKeys(json, "the top level", CARRY_KEYS);
        if (!ContentRegistry.available(Json.strings(json, "requires"), key)) { return; }
        if (!json.has(BLOCKS) && !json.has(MOBS)) {
            ContentLog.LOGGER.error("Carry {} names no blocks and no mobs, ignoring it", key);
            return;
        }
        Standing standing = Standing.parse(json);
        if (standing.halfScore()) {
            ContentLog.LOGGER.error("Carry {} sets only one of objective and scoreAtLeast, so it leaves the score condition out", key);
            standing = standing.withoutScore();
        }
        Entry entry = new Entry(Json.getString(json, "advancement", "").trim(), standing, Json.choice(json, ON_DEATH, KEEP, key, DEATH_MODES), Json.getBoolean(json, INCLUDE_VARIANTS, false));
        if (json.has(BLOCKS)) {
            for (BlockMatchDef match : ContentParser.matches(key, json, BLOCKS)) { entry.blocks.add(match, "Carry " + key, BLOCKS); }
        }
        if (json.has(MOBS)) {
            for (JsonElement element : Json.getJsonArray(json, MOBS)) {
                String name = Json.asString(element, MOBS, "");
                EntityType<?> type = mob(name);
                if (type == null || "minecraft:player".equals(String.valueOf(BuiltInRegistries.ENTITY_TYPE.getKey(type)))) {
                    ContentLog.LOGGER.error("Carry {} names the mob {}, which nothing registers, skipping it", key, name);
                    continue;
                }
                entry.mobs.add(type);
            }
        }
        ENTRIES.add(entry);
    }

    private static boolean carrying(Player player) {
        if (player.level().isClientSide()) {
            AttributeInstance speed = player.getAttribute(Attributes.MOVEMENT_SPEED);
            return speed != null && speed.hasModifier(CARRIED);
        }
        return !PlayerPersisted.read(player, CARRY).isEmpty();
    }

    private static boolean notReady(PlayerInteractEvent event) {
        Player player = event.getEntity();
        return event.getHand() != InteractionHand.MAIN_HAND || !player.isShiftKeyDown() || player.isSpectator() || !player.getMainHandItem().isEmpty();
    }

    private static void consume(PlayerInteractEvent.RightClickBlock event) {
        event.setCanceled(true);
        event.setCancellationResult(InteractionResult.SUCCESS);
    }

    private static void consume(PlayerInteractEvent.EntityInteract event) {
        event.setCanceled(true);
        event.setCancellationResult(InteractionResult.SUCCESS);
    }

    public static void onRightClickBlock(PlayerInteractEvent.RightClickBlock event) {
        if (notReady(event)) { return; }
        rules();
        Player player = event.getEntity();
        Level level = event.getLevel();
        BlockPos pos = event.getPos();
        if (level.isClientSide()) {
            if (carrying(player) || listsBlock(level.getBlockState(pos))) { consume(event); }
            return;
        }
        ServerPlayer mover = (ServerPlayer) player;
        CompoundTag held = PlayerPersisted.read(player, CARRY);
        if (!held.isEmpty()) {
            consume(event);
            setDown(mover, held, pos, event.getFace() == null ? Direction.UP : event.getFace());
            return;
        }
        BlockState state = level.getBlockState(pos);
        if (!listsBlock(state)) { return; }
        consume(event);
        if (allowing(mover, state) == null) {
            refuse(player, BuiltInRegistries.BLOCK.getKey(state.getBlock()), "not earned", DENIED);
            return;
        }
        pickUp(mover, pos, state);
    }

    public static void onEntityInteract(PlayerInteractEvent.EntityInteract event) {
        if (notReady(event) || !listsMob(event.getTarget())) { return; }
        consume(event);
        Player player = event.getEntity();
        if (player.level().isClientSide()) { return; }
        Entity target = event.getTarget();
        if (carrying(player)) {
            refuse(player, EntityType.getKey(target.getType()), "already carrying", "rdpl.carry.full");
            return;
        }
        if (allowing((ServerPlayer) player, target.getType()) == null) {
            refuse(player, EntityType.getKey(target.getType()), "not earned", DENIED);
            return;
        }
        pickUp((ServerPlayer) player, target);
    }

    public static void onDeath(LivingDeathEvent event) {
        if (!(event.getEntity() instanceof ServerPlayer player)) { return; }
        CompoundTag held = PlayerPersisted.read(player, CARRY);
        if (held.isEmpty()) { return; }
        Entry entry = owning(player, held);
        String mode = entry == null ? KEEP : entry.onDeath;
        if (!DROP.equals(mode) && !RELEASE.equals(mode)) { return; }
        if (!unresolved(held)) { shed(player, held, RELEASE.equals(mode)); }
        PlayerPersisted.of(player, CARRY).remove(CARRY);
        slow(player, false);
        ContentLog.LOGGER.info("Carry: {} died carrying something, onDeath {}", name(player), mode);
    }

    @Nullable private static Entry owning(ServerPlayer player, CompoundTag held) {
        if (unresolved(held)) { return null; }
        if (BLOCK.equals(held.getStringOr(KIND, ""))) { return allowing(player, NbtUtils.readBlockState(player.level().holderLookup(Registries.BLOCK), held.getCompoundOrEmpty(STATE))); }
        return allowing(player, mob(held.getCompoundOrEmpty(MOB).getStringOr(ID, "")));
    }

    private static void shed(ServerPlayer player, CompoundTag held, boolean place) {
        ServerLevel level = player.level();
        BlockPos pos = player.blockPosition();
        if (!BLOCK.equals(held.getStringOr(KIND, ""))) {
            Entity entity = mobAt(level, held, player.getX(), player.getY(), player.getZ());
            if (entity != null) { level.addFreshEntity(entity); }
            return;
        }
        BlockState state = NbtUtils.readBlockState(level.holderLookup(Registries.BLOCK), held.getCompoundOrEmpty(STATE));
        if (place && level.isEmptyBlock(pos)) {
            level.setBlock(pos, state, Block.UPDATE_ALL);
            restoreTile(level, pos, state, held);
        }
        else { Block.popResource(level, pos, carried(player)); }
    }

    public static void onPlayerTick(PlayerTickEvent.Post event) {
        if (!(event.getEntity() instanceof ServerPlayer player) || player.tickCount % EVERY != 0) { return; }
        CompoundTag held = PlayerPersisted.read(player, CARRY);
        boolean carrying = !held.isEmpty();
        if (carrying && unresolved(held)) {
            ContentLog.LOGGER.error("Carry: {} was carrying something that nothing registers any more, so the carry is cleared: {}", name(player), held);
            PlayerPersisted.of(player, CARRY).remove(CARRY);
            carrying = false;
        }
        slow(player, carrying);
    }

    private static boolean unresolved(CompoundTag held) {
        String kind = held.getStringOr(KIND, "");
        if (BLOCK.equals(kind)) { return Registered.block(LineCompat.stateName(held.getCompoundOrEmpty(STATE))) == null; }
        return !MOB.equals(kind) || mob(held.getCompoundOrEmpty(MOB).getStringOr(ID, "")) == null;
    }

    private static String name(Player player) { return player.getGameProfile().name(); }

    private static void slow(Player player, boolean carrying) {
        AttributeInstance speed = player.getAttribute(Attributes.MOVEMENT_SPEED);
        if (speed == null || carrying == speed.hasModifier(CARRIED)) { return; }
        if (carrying) { speed.addTransientModifier(new AttributeModifier(CARRIED, -0.5D, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL)); }
        else { speed.removeModifier(CARRIED); }
    }

    private static void refuse(Player player, Object what, String why, String key) {
        ContentLog.LOGGER.info("Carry: {} was refused {} ({})", name(player), what, why);
        player.sendOverlayMessage(Component.translatable(key));
    }

    private static void taken(ServerPlayer player, CompoundTag saved, Object what, Component label, String key) {
        PlayerPersisted.of(player, CARRY).put(CARRY, saved);
        slow(player, true);
        ContentLog.LOGGER.info("Carry: {} picked up {}", name(player), what);
        player.sendOverlayMessage(Component.translatable(key, label));
        CardEvents.carried(player, carried(player), true);
    }

    private static void given(ServerPlayer player, Object what, Component label) {
        ItemStack block = carried(player);
        PlayerPersisted.of(player, CARRY).remove(CARRY);
        slow(player, false);
        ContentLog.LOGGER.info("Carry: {} set down {}", name(player), what);
        player.sendOverlayMessage(Component.translatable("rdpl.carry.down", label));
        CardEvents.carried(player, block, false);
    }

    public static boolean twoBlock(BlockState state) { return state.hasProperty(BlockStateProperties.DOUBLE_BLOCK_HALF) || state.hasProperty(BlockStateProperties.BED_PART); }

    private static boolean permits(ServerPlayer player, BlockPos pos, BlockState state) {
        breaking = true;
        try { return !CommonHooks.fireBlockBreak(player.level(), player.gameMode.getGameModeForPlayer(), player, pos, state).isCanceled(); }
        finally { breaking = false; }
    }

    private static void pickUp(ServerPlayer player, BlockPos pos, BlockState state) {
        ServerLevel level = player.level();
        Identifier name = BuiltInRegistries.BLOCK.getKey(state.getBlock());
        if (state.getDestroySpeed(level, pos) < 0.0F) { refuse(player, name, "unbreakable", DENIED); return; }
        if (twoBlock(state)) { refuse(player, name, "two blocks", DENIED); return; }
        if (!permits(player, pos, state)) { refuse(player, name, "not allowed to break it", DENIED); return; }
        CompoundTag saved = new CompoundTag();
        saved.putString(KIND, BLOCK);
        saved.put(STATE, NbtUtils.writeBlockState(state));
        BlockEntity entity = level.getBlockEntity(pos);
        if (entity != null) {
            saved.put(TILE, entity.saveWithFullMetadata(level.registryAccess()));
            level.removeBlockEntity(pos);
        }
        level.setBlock(pos, Blocks.AIR.defaultBlockState(), Block.UPDATE_ALL);
        taken(player, saved, name, state.getBlock().getName(), "rdpl.carry.block");
    }

    private static void pickUp(ServerPlayer player, Entity target) {
        Identifier name = EntityType.getKey(target.getType());
        if (!target.isAlive()) { refuse(player, name, "not alive", DENIED); return; }
        target.ejectPassengers();
        target.stopRiding();
        TagValueOutput output = TagValueOutput.createWithContext(ProblemReporter.DISCARDING, player.level().registryAccess());
        if (!target.save(output)) { refuse(player, name, "cannot be saved", DENIED); return; }
        Component label = target.getDisplayName();
        target.discard();
        CompoundTag saved = new CompoundTag();
        saved.putString(KIND, MOB);
        saved.put(MOB, output.buildResult());
        taken(player, saved, name, label, "rdpl.carry.mob");
    }

    private static void setDown(ServerPlayer player, CompoundTag held, BlockPos pos, Direction side) {
        BlockPos target = player.level().getBlockState(pos).canBeReplaced() ? pos : pos.relative(side);
        if (unresolved(held)) { refuse(player, held.getStringOr(KIND, ""), "nothing registers it", DENIED); return; }
        if (BLOCK.equals(held.getStringOr(KIND, ""))) { setDownBlock(player, held, target, side); }
        else { setDownMob(player, held, target); }
    }

    private static void setDownBlock(ServerPlayer player, CompoundTag held, BlockPos target, Direction side) {
        ServerLevel level = player.level();
        BlockState state = NbtUtils.readBlockState(level.holderLookup(Registries.BLOCK), held.getCompoundOrEmpty(STATE));
        Identifier name = BuiltInRegistries.BLOCK.getKey(state.getBlock());
        if (!player.mayBuild() || !level.mayInteract(player, target) || !level.getBlockState(target).canBeReplaced() || !state.canSurvive(level, target) || !level.isUnobstructed(state, target, CollisionContext.empty())) { refuse(player, name, "no room", DENIED); return; }
        BlockState placed = Block.updateFromNeighbourShapes(state, level, target);
        BlockSnapshot snapshot = BlockSnapshot.create(level.dimension(), level, target);
        if (!level.setBlock(target, placed, Block.UPDATE_ALL) || EventHooks.onBlockPlace(player, snapshot, side)) {
            snapshot.restore(Block.UPDATE_ALL);
            refuse(player, name, "placement canceled", DENIED);
            return;
        }
        restoreTile(level, target, placed, held);
        given(player, name, state.getBlock().getName());
    }

    private static void restoreTile(ServerLevel level, BlockPos target, BlockState placed, CompoundTag held) {
        BlockEntity entity = level.getBlockEntity(target);
        if (entity == null || !held.contains(TILE)) { return; }
        entity.loadWithComponents(TagValueInput.create(ProblemReporter.DISCARDING, level.registryAccess(), held.getCompoundOrEmpty(TILE).copy()));
        entity.setChanged();
        level.sendBlockUpdated(target, placed, placed, Block.UPDATE_ALL);
    }

    @Nullable private static Entity mobAt(ServerLevel level, CompoundTag held, double x, double y, double z) {
        Entity entity = EntityType.loadEntityRecursive(TagValueInput.create(ProblemReporter.DISCARDING, level.registryAccess(), held.getCompoundOrEmpty(MOB).copy()), level, EntitySpawnReason.LOAD, created -> created);
        if (entity == null) { return null; }
        entity.snapTo(x, y, z, entity.getYRot(), entity.getXRot());
        entity.setDeltaMovement(Vec3.ZERO);
        return entity;
    }

    private static void setDownMob(ServerPlayer player, CompoundTag held, BlockPos target) {
        ServerLevel level = player.level();
        Identifier name = Identifier.tryParse(held.getCompoundOrEmpty(MOB).getStringOr(ID, ""));
        Entity entity = mobAt(level, held, target.getX() + 0.5D, target.getY(), target.getZ() + 0.5D);
        if (entity == null) { refuse(player, name, "cannot be created", DENIED); return; }
        if (!player.mayBuild() || !level.mayInteract(player, target) || !level.noCollision(entity) || !level.addFreshEntity(entity)) {
            refuse(player, name, "no room", DENIED);
            return;
        }
        given(player, name, entity.getDisplayName());
    }
}
