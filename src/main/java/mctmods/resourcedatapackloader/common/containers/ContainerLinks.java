package mctmods.resourcedatapackloader.common.containers;

import mctmods.resourcedatapackloader.common.blocks.container.ContentContainerBlock;
import mctmods.resourcedatapackloader.common.items.ContentContainerItem;
import mctmods.resourcedatapackloader.common.pack.definitions.blocks.BlockVariant;
import mctmods.resourcedatapackloader.common.pack.definitions.containers.ContainerDef;
import mctmods.resourcedatapackloader.common.pack.definitions.items.ItemDef;
import mctmods.resourcedatapackloader.common.pack.loading.ContentRegistry;
import mctmods.resourcedatapackloader.common.pack.loading.Registered;
import mctmods.resourcedatapackloader.core.util.ContentLog;

import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Map;
import java.util.Set;
import java.util.function.Consumer;
import javax.annotation.Nullable;
import net.minecraft.block.Block;
import net.minecraft.block.SoundType;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraftforge.oredict.OreDictionary;

public final class ContainerLinks {
    private static final Map<Item, Block> PLACES = new HashMap<>();
    private static final Map<Block, Item> BACK = new HashMap<>();
    private static final Set<String> TOLD = new HashSet<>();
    private static boolean built;

    private ContainerLinks() {}

    private static ResourceLocation named(String text) {
        int cut = text.indexOf(':', text.indexOf(':') + 1);
        return new ResourceLocation(cut < 0 ? text : text.substring(0, cut));
    }

    private static int metaOf(String text) {
        int cut = text.indexOf(':', text.indexOf(':') + 1);
        if (cut < 0) { return 0; }
        try { return Integer.parseInt(text.substring(cut + 1)); }
        catch (NumberFormatException wrong) { return 0; }
    }

    private static boolean fitsAny(ContainerDef held, ContentContainerBlock block) {
        for (BlockVariant variant : block.getDef().visible) { if (!otherShape(held, block.container(variant.meta))) { return true; } }
        return false;
    }

    private static boolean otherShape(ContainerDef a, ContainerDef b) { return a.rows != b.rows || a.columns != b.columns || a.ender != b.ender; }

    private static void told(String text, String problem) {
        if (TOLD.add(text + problem)) { ContentLog.LOGGER.error("The washesTo {} {}, so nothing is washed", text, problem); }
    }

    public static void reset() {
        built = false;
        PLACES.clear();
        BACK.clear();
        TOLD.clear();
    }

    private static void build() {
        if (built) { return; }
        built = true;
        Set<Item> copies = Collections.newSetFromMap(new IdentityHashMap<>());
        for (Registered<Item, ItemDef> entry : ContentRegistry.definedItems()) {
            if (entry.def.derived != null) { copies.add(entry.getValue()); }
        }
        for (Item item : ForgeRegistries.ITEMS) {
            if (!(item instanceof ContentContainerItem)) { continue; }
            if (copies.contains(item)) {
                ContentLog.LOGGER.warn("The derived container item {} is a copy, so the container link stays with its base", item.getRegistryName());
                continue;
            }
            ContainerDef held = ((ContentContainerItem) item).holds(new ItemStack(item));
            if (held.carry.placesAs.isEmpty()) { continue; }
            Block block = Block.REGISTRY.getObject(named(held.carry.placesAs));
            if (!(block instanceof ContentContainerBlock)) {
                ContentLog.LOGGER.error("The container item {} names placesAs {}, which is no container block, so it cannot be placed", item.getRegistryName(), held.carry.placesAs);
                continue;
            }
            ContainerDef there = ((ContentContainerBlock) block).container();
            if (!fitsAny(held, (ContentContainerBlock) block) || !(there.keepContents || there.ender)) {
                ContentLog.LOGGER.error("The container item {} names placesAs {}, which needs the same rows, columns and ender, and keepContents (or ender) on the block, so it cannot be placed", item.getRegistryName(), held.carry.placesAs);
                continue;
            }
            PLACES.put(item, block);
            BACK.put(block, item);
        }
    }

    public static ItemStack washed(ItemStack stack) {
        if (!(stack.getItem() instanceof ContentContainerItem)) { return ItemStack.EMPTY; }
        ContainerDef def = ((ContentContainerItem) stack.getItem()).holds(stack);
        String text = def.carry.washesTo;
        if (text.isEmpty()) { return ItemStack.EMPTY; }
        Item to = Item.REGISTRY.getObject(named(text));
        if (!(to instanceof ContentContainerItem)) {
            told(text, "names no container item");
            return ItemStack.EMPTY;
        }
        ItemStack result = new ItemStack(to, 1, metaOf(text));
        if (otherShape(def, ((ContentContainerItem) to).holds(result))) {
            told(text, "names a container item of other rows, columns or ender");
            return ItemStack.EMPTY;
        }
        NBTTagCompound tag = stack.getTagCompound();
        if (tag != null) { result.setTagCompound(tag.copy()); }
        return result;
    }

    public static Item placedItem(Item item) {
        build();
        Block block = PLACES.get(item);
        return block == null ? Items.AIR : Item.getItemFromBlock(block);
    }

    @Nullable public static Block placedAs(Item item) {
        build();
        return PLACES.get(item);
    }

    public static ItemStack dropFor(ContentContainerBlock block, int meta) {
        build();
        Item item = BACK.get(block);
        return new ItemStack(item == null ? Item.getItemFromBlock(block) : item, 1, meta);
    }

    public static void eachUnlisted(Consumer<ItemStack> sink) {
        build();
        for (Block block : BACK.keySet()) {
            if (((ContentContainerBlock) block).getDef().creativeTab.isEmpty()) { sink.accept(new ItemStack(block, 1, OreDictionary.WILDCARD_VALUE)); }
        }
    }

    @Nullable public static ContainerDef wears(ContentContainerBlock block, int meta) {
        ItemStack back = dropFor(block, meta);
        return back.getItem() instanceof ContentContainerItem ? ((ContentContainerItem) back.getItem()).holds(back) : null;
    }

    public static EnumActionResult place(ContentContainerItem item, EntityPlayer player, World world, BlockPos pos, EnumHand hand, EnumFacing facing, float hitX, float hitY, float hitZ) {
        build();
        Block block = player.isSneaking() ? PLACES.get(item) : null;
        if (block == null) { return EnumActionResult.PASS; }
        ItemStack held = player.getHeldItem(hand);
        ContainerDef def = item.holds(held);
        ContentContainerBlock pack = (ContentContainerBlock) block;
        BlockPos at = world.getBlockState(pos).getBlock().isReplaceable(world, pos) ? pos : pos.offset(facing);
        int meta = held.getMetadata();
        if (otherShape(def, pack.container(meta)) || pack.getDef().at(meta).meta != meta || !player.canPlayerEdit(at, facing, held) || !world.mayPlace(block, at, false, facing, player)) { return EnumActionResult.FAIL; }
        if (world.isRemote) { return EnumActionResult.SUCCESS; }
        IBlockState state = block.getStateForPlacement(world, at, facing, hitX, hitY, hitZ, meta, player, hand);
        if (!world.setBlockState(at, state, 11) || world.getBlockState(at).getBlock() != block) { return EnumActionResult.FAIL; }
        block.onBlockPlacedBy(world, at, state, player, held);
        pack.placedOn(world, at, facing);
        SoundType sound = block.getSoundType(state, world, at, player);
        world.playSound(null, at, sound.getPlaceSound(), SoundCategory.BLOCKS, (sound.getVolume() + 1.0F) / 2.0F, sound.getPitch() * 0.8F);
        if (!player.capabilities.isCreativeMode) { held.shrink(1); }
        return EnumActionResult.SUCCESS;
    }
}
