package mctmods.resourcedatapackloader.common.carry;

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
import mctmods.resourcedatapackloader.common.util.messages.Says;
import mctmods.resourcedatapackloader.common.util.world.BlockFlags;
import mctmods.resourcedatapackloader.common.util.world.TileData;
import mctmods.resourcedatapackloader.common.util.worldgen.PackGeneration;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.json.Json;
import mctmods.resourcedatapackloader.core.util.text.Lang;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import javax.annotation.Nullable;
import net.minecraft.block.Block;
import net.minecraft.block.BlockBed;
import net.minecraft.block.BlockDoor;
import net.minecraft.block.BlockDoublePlant;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityList;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import net.minecraft.entity.ai.attributes.IAttributeInstance;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.world.World;
import net.minecraftforge.common.ForgeHooks;
import net.minecraftforge.common.util.BlockSnapshot;
import net.minecraftforge.common.util.Constants;
import net.minecraftforge.event.ForgeEventFactory;
import net.minecraftforge.event.entity.living.LivingDeathEvent;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.fml.common.registry.ForgeRegistries;

public final class ContentCarry {
    private static final String MOBS = "mobs";
    private static final String CARRY = "rdplCarry";
    private static final String KIND = "kind";
    private static final String BLOCK = "block";
    private static final String MOB = "mob";
    private static final String META = "meta";
    private static final String TILE = "tile";
    private static final String ID = "id";
    public static final String DENIED = "rdpl.carry.denied";
    private static final int EVERY = 10;
    private static final String ON_DEATH = "onDeath";
    private static final String KEEP = "keep";
    private static final String DROP = "drop";
    private static final String RELEASE = "release";
    private static final String INCLUDE_VARIANTS = "includeVariants";
    private static final List<String> DEATH_MODES = Collections.unmodifiableList(Arrays.asList(KEEP, DROP, RELEASE));
    private static final List<String> CARRY_KEYS = Collections.unmodifiableList(Arrays.asList("requires", ContentParser.BLOCKS, MOBS, INCLUDE_VARIANTS, ON_DEATH, "advancement", "team", "notTeam", "anyTeam", "tag", "objective", "scoreAtLeast", "scoreOf", "dietAtLeast", "dietCount"));
    private static final UUID CARRIED = UUID.fromString("6d1f3a52-94c7-4e08-b3a1-7f2c5e9d0b46");
    private static final List<Entry> ENTRIES = new ArrayList<>();
    private static final PackGeneration GENERATION = new PackGeneration();
    private static boolean breaking;
    private static boolean probing;

    private ContentCarry() {}

    private static final class Entry {
        final BlockGroup blocks = new BlockGroup();
        final Set<ResourceLocation> mobs = new HashSet<>();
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

        boolean lists(ResourceLocation id) {
            if (mobs.contains(id)) { return true; }
            if (!includeVariants) { return false; }
            for (ResourceLocation base = ContentEntities.baseOf(id); base != null; base = ContentEntities.baseOf(base)) {
                if (mobs.contains(base)) { return true; }
            }
            return false;
        }
    }

    public static boolean breaking() { return breaking; }

    public static boolean probing() { return probing; }

    @SuppressWarnings("deprecation") public static ItemStack carried(EntityPlayer player) {
        NBTTagCompound held = PlayerPersisted.read(player, CARRY);
        if (!BLOCK.equals(held.getString(KIND))) { return ItemStack.EMPTY; }
        Block block = blockOf(held);
        Item item = block == null ? Items.AIR : Item.getItemFromBlock(block);
        return item == Items.AIR ? ItemStack.EMPTY : new ItemStack(item, 1, block.damageDropped(block.getStateFromMeta(held.getInteger(META))));
    }

    public static boolean listsMob(Entity target) {
        rules();
        ResourceLocation id = EntityList.getKey(target);
        if (id == null) { return false; }
        for (Entry entry : ENTRIES) {
            if (entry.lists(id)) { return true; }
        }
        return false;
    }

    private static boolean listsBlock(IBlockState state) {
        for (Entry entry : ENTRIES) {
            if (entry.blocks.contains(state)) { return true; }
        }
        return false;
    }

    @Nullable private static Entry allowing(EntityPlayer player, IBlockState state) {
        for (Entry entry : ENTRIES) {
            if (entry.blocks.contains(state) && !Advancements.lacks(player, entry.advancement, entry.standing)) { return entry; }
        }
        return null;
    }

    @Nullable private static Entry allowing(EntityPlayer player, ResourceLocation mob) {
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

    private static void read(ResourceLocation key, JsonObject json) {
        Json.unknownKeys(json, "the top level", CARRY_KEYS);
        if (!ContentRegistry.available(json, key)) { return; }
        if (!json.has(ContentParser.BLOCKS) && !json.has(MOBS)) {
            ContentLog.LOGGER.error("Carry {} names no blocks and no mobs, ignoring it", key);
            return;
        }
        Standing standing = Standing.parse(json);
        if (standing.halfScore()) {
            ContentLog.LOGGER.error("Carry {} sets only one of objective and scoreAtLeast, so it leaves the score condition out", key);
            standing = standing.withoutScore();
        }
        Entry entry = new Entry(Json.getString(json, "advancement", "").trim(), standing, Json.choice(json, ON_DEATH, KEEP, key, DEATH_MODES), Json.getBoolean(json, INCLUDE_VARIANTS, false));
        if (json.has(ContentParser.BLOCKS)) {
            for (BlockMatchDef match : ContentParser.matches(key, json, ContentParser.BLOCKS)) { entry.blocks.add(match, key, ContentParser.BLOCKS); }
        }
        if (json.has(MOBS)) {
            for (JsonElement element : Json.getJsonArray(json, MOBS)) {
                ResourceLocation name = new ResourceLocation(Json.getString(element, MOBS));
                if (!EntityList.isRegistered(name)) {
                    ContentLog.LOGGER.error("Carry {} names the mob {}, which nothing registers, skipping it", key, name);
                    continue;
                }
                entry.mobs.add(name);
            }
        }
        ENTRIES.add(entry);
    }

    private static boolean carrying(EntityPlayer player) {
        if (player.world.isRemote) { return player.getEntityAttribute(SharedMonsterAttributes.MOVEMENT_SPEED).getModifier(CARRIED) != null; }
        return !PlayerPersisted.read(player, CARRY).isEmpty();
    }

    private static boolean notReady(PlayerInteractEvent event) {
        EntityPlayer player = event.getEntityPlayer();
        return event.getHand() != EnumHand.MAIN_HAND || !player.isSneaking() || player.isSpectator() || !player.getHeldItemMainhand().isEmpty();
    }

    private static void consume(PlayerInteractEvent event) {
        event.setCanceled(true);
        event.setCancellationResult(EnumActionResult.SUCCESS);
    }

    @SubscribeEvent public static void onRightClickBlock(PlayerInteractEvent.RightClickBlock event) {
        if (notReady(event)) { return; }
        rules();
        EntityPlayer player = event.getEntityPlayer();
        World world = event.getWorld();
        BlockPos pos = event.getPos();
        if (world.isRemote) {
            if (carrying(player) || listsBlock(world.getBlockState(pos))) { consume(event); }
            return;
        }
        EntityPlayerMP mover = (EntityPlayerMP) player;
        NBTTagCompound held = PlayerPersisted.read(player, CARRY);
        if (!held.isEmpty()) {
            consume(event);
            setDown(mover, held, pos, event.getFace() == null ? EnumFacing.UP : event.getFace());
            return;
        }
        IBlockState state = world.getBlockState(pos);
        if (!listsBlock(state)) { return; }
        consume(event);
        Entry entry = allowing(player, state);
        if (entry == null) { refuse(player, state.getBlock().getRegistryName(), "not earned", DENIED); return; }
        pickUp(mover, pos, state, entry.onDeath);
    }

    @SubscribeEvent public static void onEntityInteract(PlayerInteractEvent.EntityInteract event) {
        if (notReady(event) || !listsMob(event.getTarget())) { return; }
        consume(event);
        EntityPlayer player = event.getEntityPlayer();
        if (player.world.isRemote) { return; }
        Entity target = event.getTarget();
        if (carrying(player)) {
            refuse(player, EntityList.getKey(target), "already carrying", "rdpl.carry.full");
            return;
        }
        ResourceLocation id = EntityList.getKey(target);
        Entry entry = id == null ? null : allowing(player, id);
        if (entry == null) { refuse(player, id, "not earned", DENIED); return; }
        pickUp((EntityPlayerMP) player, target, entry.onDeath);
    }

    @SubscribeEvent(priority = EventPriority.LOWEST) public static void onDeath(LivingDeathEvent event) {
        if (!(event.getEntityLiving() instanceof EntityPlayerMP)) { return; }
        EntityPlayerMP player = (EntityPlayerMP) event.getEntityLiving();
        NBTTagCompound held = PlayerPersisted.read(player, CARRY);
        String mode = held.getString(ON_DEATH);
        if (held.isEmpty() || !DROP.equals(mode) && !RELEASE.equals(mode)) { return; }
        if (!unresolved(held)) { shed(player, held, RELEASE.equals(mode)); }
        PlayerPersisted.of(player).removeTag(CARRY);
        slow(player, false);
        ContentLog.LOGGER.info("Carry: {} died carrying something, onDeath {}", player.getName(), mode);
    }

    @SuppressWarnings("deprecation") private static void shed(EntityPlayerMP player, NBTTagCompound held, boolean place) {
        World world = player.world;
        BlockPos pos = player.getPosition();
        if (!BLOCK.equals(held.getString(KIND))) {
            Entity entity = mobAt(world, held, player.posX, player.posY, player.posZ);
            if (entity != null) { world.spawnEntity(entity); }
            return;
        }
        Block block = blockOf(held);
        if (place && world.isAirBlock(pos)) {
            world.setBlockState(pos, block.getStateFromMeta(held.getInteger(META)), BlockFlags.UPDATE_ALL);
            restoreTile(world, pos, held);
        }
        else { Block.spawnAsEntity(world, pos, carried(player)); }
    }

    @SubscribeEvent public static void onPlayerTick(TickEvent.PlayerTickEvent event) {
        EntityPlayer player = event.player;
        if (event.phase != TickEvent.Phase.END || player.world.isRemote || player.ticksExisted % EVERY != 0) { return; }
        NBTTagCompound held = PlayerPersisted.read(player, CARRY);
        boolean carrying = !held.isEmpty();
        if (carrying && unresolved(held)) {
            ContentLog.LOGGER.error("Carry: {} was carrying something that nothing registers any more, so the carry is cleared: {}", player.getName(), held);
            PlayerPersisted.of(player).removeTag(CARRY);
            carrying = false;
        }
        slow(player, carrying);
    }

    private static ResourceLocation blockId(NBTTagCompound held) { return new ResourceLocation(held.getString(BLOCK)); }

    private static Block blockOf(NBTTagCompound held) { return ForgeRegistries.BLOCKS.getValue(blockId(held)); }

    private static ResourceLocation mobId(NBTTagCompound held) { return new ResourceLocation(held.getCompoundTag(MOB).getString(ID)); }

    private static boolean unresolved(NBTTagCompound held) {
        String kind = held.getString(KIND);
        if (BLOCK.equals(kind)) { return !ForgeRegistries.BLOCKS.containsKey(blockId(held)); }
        return !MOB.equals(kind) || !EntityList.isRegistered(mobId(held));
    }

    private static void slow(EntityPlayer player, boolean carrying) {
        IAttributeInstance speed = player.getEntityAttribute(SharedMonsterAttributes.MOVEMENT_SPEED);
        if (carrying == (speed.getModifier(CARRIED) != null)) { return; }
        if (carrying) { speed.applyModifier(new AttributeModifier(CARRIED, "rdpl carry", -0.5D, 2).setSaved(false)); }
        else { speed.removeModifier(CARRIED); }
    }

    private static void refuse(EntityPlayer player, Object what, String why, String key) {
        ContentLog.LOGGER.info("Carry: {} was refused {} ({})", player.getName(), what, why);
        Says.bar(player, "", TextFormatting.WHITE, Lang.tr(player, key));
    }

    private static void taken(EntityPlayerMP player, NBTTagCompound saved, Object what, ITextComponent name, String key) {
        PlayerPersisted.of(player).setTag(CARRY, saved);
        slow(player, true);
        ContentLog.LOGGER.info("Carry: {} picked up {}", player.getName(), what);
        Says.bar(player, "", TextFormatting.WHITE, Lang.tr(player, key, name.getUnformattedText()));
        CardEvents.carried(player, carried(player), true);
    }

    private static void given(EntityPlayerMP player, Object what, ITextComponent name) {
        ItemStack block = carried(player);
        PlayerPersisted.of(player).removeTag(CARRY);
        slow(player, false);
        ContentLog.LOGGER.info("Carry: {} set down {}", player.getName(), what);
        Says.bar(player, "", TextFormatting.WHITE, Lang.tr(player, "rdpl.carry.down", name.getUnformattedText()));
        CardEvents.carried(player, block, false);
    }

    public static boolean twoBlock(IBlockState state) { return state.getPropertyKeys().contains(BlockDoor.HALF) || state.getPropertyKeys().contains(BlockDoublePlant.HALF) || state.getPropertyKeys().contains(BlockBed.PART); }

    private static boolean permits(EntityPlayerMP player, BlockPos pos) {
        breaking = true;
        try { return ForgeHooks.onBlockBreakEvent(player.world, player.interactionManager.getGameType(), player, pos) >= 0; }
        finally { breaking = false; }
    }

    public static boolean asks(EntityPlayerMP player, BlockPos pos) {
        probing = true;
        try { return permits(player, pos); }
        finally { probing = false; }
    }

    private static ITextComponent called(Block block) { return new TextComponentTranslation(Lang.nameKey(block.getTranslationKey())); }

    private static void pickUp(EntityPlayerMP player, BlockPos pos, IBlockState state, String onDeath) {
        World world = player.world;
        Block block = state.getBlock();
        ResourceLocation name = block.getRegistryName();
        if (state.getBlockHardness(world, pos) < 0.0F) { refuse(player, name, "unbreakable", DENIED); return; }
        if (twoBlock(state)) { refuse(player, name, "two blocks", DENIED); return; }
        if (!permits(player, pos)) { refuse(player, name, "not allowed to break it", DENIED); return; }
        NBTTagCompound saved = new NBTTagCompound();
        saved.setString(KIND, BLOCK);
        saved.setString(ON_DEATH, onDeath);
        saved.setString(BLOCK, String.valueOf(name));
        saved.setInteger(META, block.getMetaFromState(state));
        TileEntity tile = world.getTileEntity(pos);
        if (tile != null) {
            saved.setTag(TILE, tile.writeToNBT(new NBTTagCompound()));
            world.removeTileEntity(pos);
        }
        world.setBlockState(pos, Blocks.AIR.getDefaultState(), BlockFlags.UPDATE_ALL);
        taken(player, saved, name, called(block), "rdpl.carry.block");
    }

    private static void pickUp(EntityPlayerMP player, Entity target, String onDeath) {
        ResourceLocation name = EntityList.getKey(target);
        if (!target.isEntityAlive()) { refuse(player, name, "not alive", DENIED); return; }
        target.removePassengers();
        target.dismountRidingEntity();
        NBTTagCompound data = new NBTTagCompound();
        if (!target.writeToNBTOptional(data)) { refuse(player, name, "cannot be saved", DENIED); return; }
        ITextComponent label = target.getDisplayName();
        target.setDead();
        NBTTagCompound saved = new NBTTagCompound();
        saved.setString(KIND, MOB);
        saved.setString(ON_DEATH, onDeath);
        saved.setTag(MOB, data);
        taken(player, saved, name, label, "rdpl.carry.mob");
    }

    private static void setDown(EntityPlayerMP player, NBTTagCompound held, BlockPos pos, EnumFacing side) {
        World world = player.world;
        BlockPos target = world.getBlockState(pos).getBlock().isReplaceable(world, pos) ? pos : pos.offset(side);
        if (unresolved(held)) { refuse(player, held.getString(KIND), "nothing registers it", DENIED); return; }
        if (BLOCK.equals(held.getString(KIND))) { setDownBlock(player, held, target, side); }
        else { setDownMob(player, held, target, side); }
    }

    @SuppressWarnings({"deprecation", "ConstantConditions"}) private static void setDownBlock(EntityPlayerMP player, NBTTagCompound held, BlockPos target, EnumFacing side) {
        World world = player.world;
        Block block = blockOf(held);
        IBlockState state = block.getStateFromMeta(held.getInteger(META));
        if (!player.canPlayerEdit(target, side, ItemStack.EMPTY) || !world.mayPlace(block, target, false, side, null)) { refuse(player, block.getRegistryName(), "no room", DENIED); return; }
        BlockSnapshot snapshot = BlockSnapshot.getBlockSnapshot(world, target);
        if (!world.setBlockState(target, state, BlockFlags.UPDATE_ALL) || ForgeEventFactory.onPlayerBlockPlace(player, snapshot, side, EnumHand.MAIN_HAND).isCanceled()) {
            snapshot.restore(true);
            refuse(player, block.getRegistryName(), "placement canceled", DENIED);
            return;
        }
        restoreTile(world, target, held);
        given(player, block.getRegistryName(), called(block));
    }

    private static void restoreTile(World world, BlockPos target, NBTTagCompound held) {
        if (!held.hasKey(TILE, Constants.NBT.TAG_COMPOUND)) { return; }
        TileEntity tile = world.getTileEntity(target);
        if (tile == null) { return; }
        tile.readFromNBT(TileData.at(held.getCompoundTag(TILE), target));
        tile.markDirty();
        IBlockState placed = world.getBlockState(target);
        world.notifyBlockUpdate(target, placed, placed, 3);
    }

    @Nullable private static Entity mobAt(World world, NBTTagCompound held, double x, double y, double z) {
        Entity entity = EntityList.createEntityFromNBT(held.getCompoundTag(MOB).copy(), world);
        if (entity == null) { return null; }
        entity.setLocationAndAngles(x, y, z, entity.rotationYaw, entity.rotationPitch);
        entity.motionX = 0.0D;
        entity.motionY = 0.0D;
        entity.motionZ = 0.0D;
        return entity;
    }

    private static void setDownMob(EntityPlayerMP player, NBTTagCompound held, BlockPos target, EnumFacing side) {
        World world = player.world;
        Entity entity = mobAt(world, held, target.getX() + 0.5D, target.getY(), target.getZ() + 0.5D);
        ResourceLocation name = mobId(held);
        if (entity == null) { refuse(player, name, "cannot be created", DENIED); return; }
        if (!player.canPlayerEdit(target, side, ItemStack.EMPTY) || !world.getCollisionBoxes(entity, entity.getEntityBoundingBox()).isEmpty() || !world.checkNoEntityCollision(entity.getEntityBoundingBox(), entity) || !world.spawnEntity(entity)) {
            refuse(player, name, "no room", DENIED);
            return;
        }
        given(player, name, entity.getDisplayName());
    }
}
