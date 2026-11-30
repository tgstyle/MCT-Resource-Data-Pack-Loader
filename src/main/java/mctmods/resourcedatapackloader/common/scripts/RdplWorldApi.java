package mctmods.resourcedatapackloader.common.scripts;

import mctmods.resourcedatapackloader.common.cards.CardPlace;
import mctmods.resourcedatapackloader.common.dimension.ContentDimensions;
import mctmods.resourcedatapackloader.common.dimension.ContentEnvironments;
import mctmods.resourcedatapackloader.common.entities.EntityStorage;
import mctmods.resourcedatapackloader.common.environment.ContentSeasons;
import mctmods.resourcedatapackloader.common.environment.SeasonState;
import mctmods.resourcedatapackloader.common.locate.ContentLocate;
import mctmods.resourcedatapackloader.common.pack.definitions.worlds.CaveRegionDef;
import mctmods.resourcedatapackloader.common.pack.definitions.worlds.DimensionDef;
import mctmods.resourcedatapackloader.common.pack.definitions.worlds.DimensionTraitsDef;
import mctmods.resourcedatapackloader.common.util.ItemHandlers;
import mctmods.resourcedatapackloader.common.ownership.claims.ClaimGuard;
import mctmods.resourcedatapackloader.common.util.ItemMatch;
import mctmods.resourcedatapackloader.common.util.world.Coords;
import mctmods.resourcedatapackloader.core.config.Config;
import mctmods.resourcedatapackloader.common.worldgen.carver.ContentCaveRegions;
import mctmods.resourcedatapackloader.core.rhino.Context;
import mctmods.resourcedatapackloader.core.rhino.Function;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import java.util.function.Predicate;
import javax.annotation.Nullable;
import net.minecraft.block.Block;
import net.minecraft.block.BlockShulkerBox;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.IInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.JsonToNBT;
import net.minecraft.nbt.NBTException;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.WorldServer;
import net.minecraft.world.chunk.storage.AnvilChunkLoader;
import net.minecraft.world.gen.structure.template.PlacementSettings;
import net.minecraft.world.gen.structure.template.Template;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.util.Constants;
import net.minecraftforge.energy.CapabilityEnergy;
import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.items.wrapper.InvWrapper;

public final class RdplWorldApi {
    private static final ResourceLocation SCRIPT_KEY = new ResourceLocation("resourcedatapackloader", "script");
    private static final String BLOCK_ENTITY_TAG = "BlockEntityTag";
    private static final String ITEMS = "Items";
    private final WorldServer world;
    @Nullable private final EntityPlayer player;

    public RdplWorldApi(WorldServer world, @Nullable EntityPlayer player) {
        this.world = world;
        this.player = player;
    }

    public int scan(EntityPlayer player, Object match) {
        Predicate<ItemStack> test = predicate(match);
        if (test == null) { return 0; }
        int total = 0;
        for (int slot = 0; slot < player.inventory.getSizeInventory(); slot++) { total += count(player.inventory.getStackInSlot(slot), test); }
        return total;
    }

    public int scanAt(double x, double y, double z, Object match) {
        Predicate<ItemStack> test = predicate(match);
        IItemHandler handler = items(x, y, z);
        if (test == null || handler == null) { return 0; }
        return (int) ItemHandlers.sum(handler, stack -> count(stack, test));
    }

    @Nullable public Object capability(double x, double y, double z, String type) {
        if ("items".equals(type)) { return items(x, y, z); }
        if ("fluids".equals(type)) { return at(x, y, z, CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY); }
        if ("energy".equals(type)) { return at(x, y, z, CapabilityEnergy.ENERGY); }
        return null;
    }

    public int scanAt(Object who, Object match) {
        Predicate<ItemStack> test = predicate(match);
        IItemHandler handler = (IItemHandler) capability(who, "items");
        if (test == null || handler == null) { return 0; }
        return (int) ItemHandlers.sum(handler, stack -> count(stack, test));
    }

    @Nullable public Object capability(Object who, String type) {
        EntityStorage storage = EntityStorage.of(entityOf(who));
        if (storage == null) { return null; }
        if ("items".equals(type)) { return storage.items(); }
        if ("fluids".equals(type)) { return storage.tank(); }
        if ("energy".equals(type)) { return storage.energy(); }
        return null;
    }

    @Nullable public String biome(double x, double y, double z) {
        BlockPos pos = new BlockPos(x, y, z);
        if (!world.isBlockLoaded(pos)) { return null; }
        ResourceLocation name = world.getBiome(pos).getRegistryName();
        return name == null ? null : name.toString();
    }

    @Nullable public String caveRegion(double x, double y, double z) {
        BlockPos pos = new BlockPos(x, y, z);
        CaveRegionDef region = world.isBlockLoaded(pos) ? ContentCaveRegions.regionAt(world, pos.getX(), pos.getY(), pos.getZ()) : null;
        return region == null ? null : region.key.toString();
    }

    @Nullable public Map<String, Integer> nearest(String kind, double x, double y, double z) {
        BlockPos from = new BlockPos(x, y, z);
        BlockPos found = ContentLocate.names(world).contains(kind) ? ContentLocate.nearest(world, kind, from) : null;
        if (found == null) { return null; }
        Map<String, Integer> position = new LinkedHashMap<>();
        position.put("x", found.getX());
        position.put("y", found.getY());
        position.put("z", found.getZ());
        return Collections.unmodifiableMap(position);
    }

    public boolean inStructure(double x, double y, double z, String id) { return CardPlace.inStructure(world, new BlockPos(x, y, z), Collections.singletonList(id), CardPlace.NEAR); }

    public Map<String, Object> dimension() {
        DimensionDef def = ContentDimensions.of(world);
        int id = world.provider.getDimension();
        Map<String, Object> view = new LinkedHashMap<>();
        view.put("beds", def == null ? world.provider.canRespawnHere() : def.beds);
        view.put("respawn", def == null ? world.provider.canRespawnHere() : def.respawn);
        view.put("respawnDimension", def != null && def.hasRespawnDimension() ? def.respawnDimension : id);
        view.put("spawning", def == null || def.spawning);
        view.put("nether", def == null ? world.provider.isNether() : def.nether);
        view.put("dayLength", def == null ? DimensionTraitsDef.VANILLA_DAY : def.traits.dayLength);
        view.put("environments", Collections.unmodifiableList(new ArrayList<>(ContentEnvironments.active(id))));
        SeasonState season = ContentSeasons.state(id);
        view.put("season", season == null ? null : season.name());
        return Collections.unmodifiableMap(view);
    }

    @Nullable private Entity entityOf(Object who) {
        if (who instanceof Entity) { return (Entity) who; }
        if (!(who instanceof CharSequence)) { return null; }
        try { return world.getEntityFromUuid(UUID.fromString(who.toString())); }
        catch (IllegalArgumentException e) { return null; }
    }

    private boolean claimed(BlockPos from, BlockPos to) {
        if (!Config.scripts.respectClaims) { return false; }
        for (int cx = Coords.blockToCube(from.getX()); cx <= Coords.blockToCube(to.getX()); cx++) {
            for (int cz = Coords.blockToCube(from.getZ()); cz <= Coords.blockToCube(to.getZ()); cz++) {
                BlockPos pos = new BlockPos(cx << 4, 0, cz << 4);
                if (player == null ? ClaimGuard.covers(world, pos) != 0 : !ClaimGuard.passes(player, world, pos)) { return true; }
            }
        }
        return false;
    }

    private boolean claimed(double x, double y, double z) {
        BlockPos pos = new BlockPos(x, y, z);
        return claimed(pos, pos);
    }

    public boolean placeStructure(String template, double x, double y, double z) {
        Template loaded = world.getStructureTemplateManager().get(world.getMinecraftServer(), new ResourceLocation(template));
        if (loaded == null) { return false; }
        BlockPos origin = new BlockPos(x, y, z);
        if (claimed(origin, origin.add(loaded.getSize().getX() - 1, 0, loaded.getSize().getZ() - 1))) { return false; }
        loaded.addBlocksToWorld(world, origin, new PlacementSettings());
        return true;
    }

    public boolean summon(String id, double x, double y, double z, String nbt) {
        if (claimed(x, y, z)) { return false; }
        NBTTagCompound tag;
        try { tag = nbt.trim().isEmpty() ? new NBTTagCompound() : JsonToNBT.getTagFromJson(nbt); }
        catch (NBTException e) { throw new IllegalArgumentException("Bad entity NBT: " + e.getMessage()); }
        boolean given = !nbt.trim().isEmpty();
        tag.setString("id", id);
        Entity entity = AnvilChunkLoader.readWorldEntityPos(tag, world, x, y, z, true);
        if (entity == null) { return false; }
        entity.setLocationAndAngles(x, y, z, entity.rotationYaw, entity.rotationPitch);
        if (!given && entity instanceof EntityLiving) { ((EntityLiving) entity).onInitialSpawn(world.getDifficultyForLocation(new BlockPos(entity)), null); }
        return true;
    }

    @Nullable private TileEntity entity(double x, double y, double z) {
        BlockPos pos = new BlockPos(x, y, z);
        return world.isBlockLoaded(pos) && !claimed(x, y, z) ? world.getTileEntity(pos) : null;
    }

    @Nullable private <T> T at(double x, double y, double z, Capability<T> capability) {
        TileEntity entity = entity(x, y, z);
        if (entity == null) { return null; }
        T handler = entity.getCapability(capability, null);
        if (handler != null) { return handler; }
        for (EnumFacing side : EnumFacing.values()) {
            handler = entity.getCapability(capability, side);
            if (handler != null) { return handler; }
        }
        return null;
    }

    @Nullable private IItemHandler items(double x, double y, double z) {
        IItemHandler handler = at(x, y, z, CapabilityItemHandler.ITEM_HANDLER_CAPABILITY);
        TileEntity entity = entity(x, y, z);
        return handler == null && entity instanceof IInventory ? new InvWrapper((IInventory) entity) : handler;
    }

    @Nullable private static Predicate<ItemStack> predicate(Object match) {
        if (match instanceof Function) {
            Function function = (Function) match;
            return stack -> Context.toBoolean(function.call(Context.getCurrentContext(), function.getParentScope(), function.getParentScope(), new Object[] {stack}));
        }
        if (!(match instanceof CharSequence)) { throw new IllegalArgumentException("match must be an item string or a function"); }
        ItemMatch parsed = ItemMatch.parse(SCRIPT_KEY, match.toString());
        return parsed == null ? null : parsed::matches;
    }

    private static int count(ItemStack stack, Predicate<ItemStack> test) {
        if (stack.isEmpty()) { return 0; }
        int total = test.test(stack) ? stack.getCount() : 0;
        if (!(Block.getBlockFromItem(stack.getItem()) instanceof BlockShulkerBox) || !stack.hasTagCompound()) { return total; }
        NBTTagCompound tag = stack.getTagCompound();
        if (tag == null || !tag.hasKey(BLOCK_ENTITY_TAG, Constants.NBT.TAG_COMPOUND)) { return total; }
        NBTTagCompound entity = tag.getCompoundTag(BLOCK_ENTITY_TAG);
        if (!entity.hasKey(ITEMS, Constants.NBT.TAG_LIST)) { return total; }
        NBTTagList items = entity.getTagList(ITEMS, Constants.NBT.TAG_COMPOUND);
        for (int i = 0; i < items.tagCount(); i++) {
            ItemStack inside = new ItemStack(items.getCompoundTagAt(i));
            if (!inside.isEmpty() && test.test(inside)) { total += inside.getCount(); }
        }
        return total;
    }
}
