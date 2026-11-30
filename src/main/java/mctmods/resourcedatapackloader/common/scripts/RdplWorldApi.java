package mctmods.resourcedatapackloader.common.scripts;

import mctmods.resourcedatapackloader.ResourceDataPackLoader;
import mctmods.resourcedatapackloader.common.cards.CardPlace;
import mctmods.resourcedatapackloader.common.dimension.ContentDimensions;
import mctmods.resourcedatapackloader.common.dimension.ContentEnvironments;
import mctmods.resourcedatapackloader.common.entities.EntityStorage;
import mctmods.resourcedatapackloader.common.environment.ContentSeasons;
import mctmods.resourcedatapackloader.common.environment.SeasonState;
import mctmods.resourcedatapackloader.common.locate.ContentLocate;
import mctmods.resourcedatapackloader.common.ownership.claims.ClaimGuard;
import mctmods.resourcedatapackloader.common.pack.definitions.worlds.CaveRegionDef;
import mctmods.resourcedatapackloader.common.pack.definitions.worlds.DimensionDef;
import mctmods.resourcedatapackloader.common.pack.definitions.worlds.DimensionTraitsDef;
import mctmods.resourcedatapackloader.common.util.ItemHandlers;
import mctmods.resourcedatapackloader.common.util.ItemMatch;
import mctmods.resourcedatapackloader.common.worldgen.carver.ContentCaveRegions;
import mctmods.resourcedatapackloader.core.config.Config;
import mctmods.resourcedatapackloader.core.rhino.Context;
import mctmods.resourcedatapackloader.core.rhino.Function;

import com.mojang.brigadier.exceptions.CommandSyntaxException;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.function.Predicate;
import javax.annotation.Nullable;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;
import net.minecraft.nbt.TagParser;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.Container;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.ShulkerBoxBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.ForgeCapabilities;
import net.minecraftforge.event.ForgeEventFactory;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.items.wrapper.InvWrapper;

public final class RdplWorldApi {
    private static final ResourceLocation SCRIPT_KEY = ResourceDataPackLoader.id("script");
    private static final String BLOCK_ENTITY_TAG = "BlockEntityTag";
    private static final String ITEMS = "Items";
    private final ServerLevel world;
    @Nullable private final Player player;

    public RdplWorldApi(ServerLevel world, @Nullable Player player) {
        this.world = world;
        this.player = player;
    }

    public int scan(Player player, Object match) {
        Predicate<ItemStack> test = predicate(match);
        if (test == null) { return 0; }
        int total = 0;
        for (int slot = 0; slot < player.getInventory().getContainerSize(); slot++) { total += count(player.getInventory().getItem(slot), test); }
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
        if ("fluids".equals(type)) { return at(x, y, z, ForgeCapabilities.FLUID_HANDLER); }
        if ("energy".equals(type)) { return at(x, y, z, ForgeCapabilities.ENERGY); }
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
        if ("fluids".equals(type)) { return storage.getCapability(ForgeCapabilities.FLUID_HANDLER, null).resolve().orElse(null); }
        if ("energy".equals(type)) { return storage.getCapability(ForgeCapabilities.ENERGY, null).resolve().orElse(null); }
        return null;
    }

    @Nullable public String biome(double x, double y, double z) {
        BlockPos pos = BlockPos.containing(x, y, z);
        return world.isLoaded(pos) ? world.getBiome(pos).unwrapKey().map(key -> key.location().toString()).orElse(null) : null;
    }

    @Nullable public String caveRegion(double x, double y, double z) {
        BlockPos pos = BlockPos.containing(x, y, z);
        CaveRegionDef region = world.isLoaded(pos) ? ContentCaveRegions.regionAt(world, pos) : null;
        return region == null ? null : region.key().toString();
    }

    @Nullable public Map<String, Integer> nearest(String kind, double x, double y, double z) {
        BlockPos found = ContentLocate.names(world).contains(kind) ? ContentLocate.nearest(world, kind, BlockPos.containing(x, y, z)) : null;
        if (found == null) { return null; }
        Map<String, Integer> position = new LinkedHashMap<>();
        position.put("x", found.getX());
        position.put("y", found.getY());
        position.put("z", found.getZ());
        return Collections.unmodifiableMap(position);
    }

    public boolean inStructure(double x, double y, double z, String id) { return CardPlace.inStructure(world, BlockPos.containing(x, y, z), List.of(id), CardPlace.NEAR); }

    public Map<String, Object> dimension() {
        DimensionDef def = ContentDimensions.def(world);
        ResourceLocation id = world.dimension().location();
        Map<String, Object> view = new LinkedHashMap<>();
        view.put("beds", def == null ? world.dimensionType().bedWorks() : def.beds());
        view.put("respawn", def == null ? world.dimensionType().bedWorks() : def.respawn());
        view.put("respawnDimension", def != null && def.respawnDimension() != null ? def.respawnDimension().toString() : id.toString());
        view.put("spawning", def == null || def.spawning());
        view.put("nether", def == null ? Level.NETHER.equals(world.dimension()) : def.nether());
        view.put("dayLength", def == null ? DimensionTraitsDef.VANILLA_DAY : def.traits().dayLength());
        view.put("environments", List.copyOf(ContentEnvironments.active(id)));
        SeasonState season = ContentSeasons.state(id);
        view.put("season", season == null ? null : season.name());
        return Collections.unmodifiableMap(view);
    }

    @Nullable private Entity entityOf(Object who) {
        if (who instanceof Entity entity) { return entity; }
        if (!(who instanceof CharSequence)) { return null; }
        try { return world.getEntity(UUID.fromString(who.toString())); }
        catch (IllegalArgumentException e) { return null; }
    }

    private boolean claimed(BlockPos from, BlockPos to) {
        if (!Config.scripts.respectClaims()) { return false; }
        for (int cx = from.getX() >> 4; cx <= to.getX() >> 4; cx++) {
            for (int cz = from.getZ() >> 4; cz <= to.getZ() >> 4; cz++) {
                BlockPos pos = new BlockPos(cx << 4, 0, cz << 4);
                if (player == null ? ClaimGuard.covers(world, pos) != 0 : !ClaimGuard.passes(player, pos)) { return true; }
            }
        }
        return false;
    }

    private boolean claimed(double x, double y, double z) {
        BlockPos pos = BlockPos.containing(x, y, z);
        return claimed(pos, pos);
    }

    public boolean placeStructure(String template, double x, double y, double z) {
        ResourceLocation named = ResourceLocation.tryParse(template);
        Optional<StructureTemplate> loaded = named == null ? Optional.empty() : world.getStructureManager().get(named);
        if (loaded.isEmpty()) { return false; }
        BlockPos origin = BlockPos.containing(x, y, z);
        if (claimed(origin, origin.offset(loaded.get().getSize().getX() - 1, 0, loaded.get().getSize().getZ() - 1))) { return false; }
        loaded.get().placeInWorld(world, origin, origin, new StructurePlaceSettings(), world.getRandom(), Block.UPDATE_ALL);
        return true;
    }

    public boolean summon(String id, double x, double y, double z, String nbt) {
        if (claimed(x, y, z)) { return false; }
        CompoundTag tag;
        try { tag = nbt.trim().isEmpty() ? new CompoundTag() : TagParser.parseTag(nbt); }
        catch (CommandSyntaxException e) { throw new IllegalArgumentException("Bad entity NBT: " + e.getMessage()); }
        boolean given = !nbt.trim().isEmpty();
        tag.putString("id", id);
        Entity entity = EntityType.loadEntityRecursive(tag, world, created -> {
            created.moveTo(x, y, z, created.getYRot(), created.getXRot());
            return created;
        });
        if (entity == null) { return false; }
        if (!given && entity instanceof Mob mob) { ForgeEventFactory.onFinalizeSpawn(mob, world, world.getCurrentDifficultyAt(entity.blockPosition()), MobSpawnType.COMMAND, null, null); }
        return world.tryAddFreshEntityWithPassengers(entity);
    }

    @Nullable private BlockEntity entity(double x, double y, double z) {
        BlockPos pos = BlockPos.containing(x, y, z);
        return world.isLoaded(pos) && !claimed(x, y, z) ? world.getBlockEntity(pos) : null;
    }

    @Nullable private <T> T at(double x, double y, double z, Capability<T> capability) {
        BlockEntity entity = entity(x, y, z);
        if (entity == null) { return null; }
        T found = entity.getCapability(capability, null).resolve().orElse(null);
        for (Direction side : Direction.values()) {
            if (found != null) { break; }
            found = entity.getCapability(capability, side).resolve().orElse(null);
        }
        return found;
    }

    @Nullable private IItemHandler items(double x, double y, double z) {
        BlockEntity entity = entity(x, y, z);
        if (entity == null) { return null; }
        IItemHandler handler = at(x, y, z, ForgeCapabilities.ITEM_HANDLER);
        return handler == null && entity instanceof Container container ? new InvWrapper(container) : handler;
    }

    @Nullable private static Predicate<ItemStack> predicate(Object match) {
        if (match instanceof Function function) {
            return stack -> Context.toBoolean(function.call(Context.getCurrentContext(), function.getParentScope(), function.getParentScope(), new Object[] {stack}));
        }
        if (!(match instanceof CharSequence)) { throw new IllegalArgumentException("match must be an item string or a function"); }
        ItemMatch parsed = ItemMatch.parse(SCRIPT_KEY, match.toString());
        return parsed == null ? null : parsed::matches;
    }

    private static int count(ItemStack stack, Predicate<ItemStack> test) {
        if (stack.isEmpty()) { return 0; }
        int total = test.test(stack) ? stack.getCount() : 0;
        if (!(Block.byItem(stack.getItem()) instanceof ShulkerBoxBlock) || !stack.hasTag()) { return total; }
        CompoundTag tag = stack.getTag();
        if (tag == null || !tag.contains(BLOCK_ENTITY_TAG, Tag.TAG_COMPOUND)) { return total; }
        CompoundTag entity = tag.getCompound(BLOCK_ENTITY_TAG);
        if (!entity.contains(ITEMS, Tag.TAG_LIST)) { return total; }
        ListTag items = entity.getList(ITEMS, Tag.TAG_COMPOUND);
        for (int i = 0; i < items.size(); i++) {
            ItemStack inside = ItemStack.of(items.getCompound(i));
            if (!inside.isEmpty() && test.test(inside)) { total += inside.getCount(); }
        }
        return total;
    }
}
