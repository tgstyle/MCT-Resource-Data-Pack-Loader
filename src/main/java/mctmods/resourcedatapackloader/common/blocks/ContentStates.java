package mctmods.resourcedatapackloader.common.blocks;

import mctmods.resourcedatapackloader.common.pack.definitions.blocks.BlockMatchDef;
import mctmods.resourcedatapackloader.common.util.world.BlockFlags;
import mctmods.resourcedatapackloader.common.util.world.TileData;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.Registries;

import com.google.common.base.Optional;
import java.util.Arrays;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Consumer;
import javax.annotation.Nullable;
import net.minecraft.block.Block;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import net.minecraft.nbt.JsonToNBT;
import net.minecraft.nbt.NBTException;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.fml.common.registry.ForgeRegistries;

public final class ContentStates {
    private static final Map<String, Optional<IBlockState>> PARSED = new ConcurrentHashMap<>();

    private ContentStates() {}

    public static boolean alike(IBlockState wanted, IBlockState found) {
        if (wanted.getBlock() != found.getBlock()) { return false; }
        for (IProperty<?> property : wanted.getPropertyKeys()) {
            String name = property.getName();
            if (name.equals("axis") || name.equals("decayable") || name.equals("check_decay")) { continue; }
            if (!wanted.getValue(property).equals(found.getValue(property))) { return false; }
        }
        return true;
    }

    @Nullable public static Block block(String name, Object context) {
        if (name == null || name.isEmpty()) {
            ContentLog.LOGGER.error("A block name is missing in {}, the entry is skipped", context);
            return null;
        }
        ResourceLocation location = new ResourceLocation(name);
        Block found = Registries.find(ForgeRegistries.BLOCKS, location);
        if (found == null) {
            ContentLog.LOGGER.error("Unknown block {} in {}, the entry is skipped", location, context);
        }
        return found;
    }

    public static final class Spec {
        public final IBlockState state;
        @Nullable public final NBTTagCompound tag;
        Spec(IBlockState state, @Nullable NBTTagCompound tag) {
            this.state = state;
            this.tag = tag;
        }
    }

    @Nullable public static NBTTagCompound parseTag(String written, @Nullable Set<String> once, String key, String message, Object... args) {
        try { return JsonToNBT.getTagFromJson(written); }
        catch (NBTException bad) {
            Object[] all = Arrays.copyOf(args, args.length + 1);
            all[args.length] = bad.getMessage();
            if (once == null) { ContentLog.LOGGER.error(message, all); }
            else { ContentLog.LOGGER.errorOnce(once, key, message, all); }
            return null;
        }
    }

    @Nullable public static Spec spec(String name, Object context) {
        if (name.isEmpty()) { return null; }
        String named = name;
        NBTTagCompound tag = null;
        int brace = named.indexOf('{');
        if (brace >= 0 && named.trim().endsWith("}")) {
            String written = named.substring(brace).trim();
            tag = parseTag(written, null, written, "Block data {} in {} is not readable NBT, it is ignored: {}", written, context);
            named = named.substring(0, brace).trim();
        }
        IBlockState state = parse(named, context);
        return state == null ? null : new Spec(state, tag);
    }

    public static void place(World world, BlockPos pos, IBlockState state, @Nullable NBTTagCompound tag) {
        world.setBlockState(pos, state, BlockFlags.UPDATE_CLIENTS);
        if (tag == null) { return; }
        TileEntity held = world.getTileEntity(pos);
        if (held == null) { return; }
        NBTTagCompound data = held.writeToNBT(new NBTTagCompound());
        data.merge(tag);
        held.readFromNBT(TileData.at(data, pos));
        held.markDirty();
    }

    @Nullable public static IBlockState parse(String name, Object context) { return PARSED.computeIfAbsent(name, key -> Optional.fromNullable(lookUp(key, context))).orNull(); }

    @Nullable public static IBlockState optional(@Nullable String name, Object context) { return name == null || name.isEmpty() ? null : parse(name, context); }

    public static void forget() { PARSED.clear(); }

    @Nullable private static IBlockState lookUp(String name, Object context) {
        if (name.isEmpty()) { return null; }
        String[] parts = name.split(":");
        Block block = block(parts.length < 3 ? name : parts[0] + ":" + parts[1], context);
        if (block == null) { return null; }
        if (parts.length < 3) { return of(block, 0); }
        try { return of(block, Integer.parseInt(parts[2])); }
        catch (NumberFormatException ex) {
            ContentLog.LOGGER.error("Block metadata '{}' in {} is not a number, using 0", parts[2], context);
            return of(block, 0);
        }
    }

    public static IBlockState of(Block block, int meta, Map<String, String> properties, Object context) {
        if (properties.isEmpty()) { return of(block, meta); }
        IBlockState state = block.getDefaultState();
        for (Map.Entry<String, String> entry : properties.entrySet()) {
            IProperty<?> property = block.getBlockState().getProperty(entry.getKey());
            if (property == null) {
                ContentLog.LOGGER.error("Block {} in {} has no property '{}', ignoring it", block.getRegistryName(), context, entry.getKey());
                continue;
            }
            state = with(state, property, entry.getValue(), context);
        }
        return state;
    }

    private static <T extends Comparable<T>> IBlockState with(IBlockState state, IProperty<T> property, String value, Object context) {
        Optional<T> parsed = property.parseValue(value);
        if (!parsed.isPresent()) {
            ContentLog.LOGGER.error("Property '{}' in {} has no value '{}', leaving it at its default", property.getName(), context, value);
            return state;
        }
        return state.withProperty(property, parsed.get());
    }

    public static void sort(BlockMatchDef match, Block block, Consumer<Block> whole, Consumer<IBlockState> exact, Object owner) {
        if (!match.properties.isEmpty()) { exact.accept(of(block, 0, match.properties, owner)); }
        else if (match.meta >= 0) { exact.accept(of(block, match.meta)); }
        else { whole.accept(block); }
    }

    public static int bind(BlockMatchDef match, Object owner, String part, Consumer<Block> whole, Consumer<IBlockState> exact) {
        Block block = block(match.block.toString(), owner + " " + part);
        if (block == null) { return 0; }
        sort(match, block, whole, exact, owner);
        return 1;
    }

    public static IBlockState of(Block block, int meta) {
        if (meta == 0) { return block.getDefaultState(); }
        for (IBlockState candidate : block.getBlockState().getValidStates()) {
            if (block.getMetaFromState(candidate) == meta) { return candidate; }
        }
        ContentLog.LOGGER.error("Block {} has no state with meta {}, using its default state", block.getRegistryName(), meta);
        return block.getDefaultState();
    }

    public static int variantMeta(IBlockState state) {
        Block block = state.getBlock();
        int meta = block.getMetaFromState(state);
        return block instanceof IContentBlock ? ((IContentBlock) block).getDef().variantMeta(meta) : meta;
    }
}
