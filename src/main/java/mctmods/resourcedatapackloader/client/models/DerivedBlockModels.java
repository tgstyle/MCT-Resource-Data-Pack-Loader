package mctmods.resourcedatapackloader.client.models;

import mctmods.resourcedatapackloader.common.items.derived.DerivedBlocks;
import mctmods.resourcedatapackloader.core.util.MemberNames;

import java.util.LinkedHashMap;
import java.util.Map;
import javax.annotation.Nonnull;
import net.minecraft.block.Block;
import net.minecraft.block.BlockLeaves;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.block.model.ModelBakery;
import net.minecraft.client.renderer.color.BlockColors;
import net.minecraft.client.renderer.color.IBlockColor;
import net.minecraft.client.renderer.color.IItemColor;
import net.minecraft.client.renderer.color.ItemColors;
import net.minecraft.client.renderer.block.model.ModelManager;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.client.renderer.block.statemap.IStateMapper;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.BlockRenderLayer;
import net.minecraftforge.client.ItemModelMesherForge;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.registries.IRegistryDelegate;

@SideOnly(Side.CLIENT) public final class DerivedBlockModels {
    private static final Map<BlockLeaves, BlockLeaves> LEAVES = new LinkedHashMap<>();

    private DerivedBlockModels() {}

    @SubscribeEvent public static void onTick(TickEvent.ClientTickEvent event) {
        if (event.phase != TickEvent.Phase.END) { return; }
        boolean changed = false;
        for (Map.Entry<BlockLeaves, BlockLeaves> entry : LEAVES.entrySet()) {
            BlockLeaves copy = entry.getKey();
            BlockRenderLayer layer = entry.getValue().getRenderLayer();
            BlockRenderLayer before = copy.getRenderLayer();
            if (before == layer) { continue; }
            copy.setGraphicsLevel(layer != BlockRenderLayer.SOLID);
            changed |= copy.getRenderLayer() != before;
        }
        if (changed) { Minecraft.getMinecraft().renderGlobal.loadRenderers(); }
    }

    public static void register() {
        for (Map.Entry<Block, Block> entry : DerivedBlocks.bases().entrySet()) {
            Block copy = entry.getKey();
            Block base = entry.getValue();
            if (copy instanceof BlockLeaves && base instanceof BlockLeaves) { LEAVES.put((BlockLeaves) copy, (BlockLeaves) base); }
            ModelLoader.setCustomStateMapper(copy, mapper(base));
            Item item = Item.getItemFromBlock(copy);
            Item baseItem = Item.getItemFromBlock(base);
            if (item == Items.AIR || baseItem == Items.AIR) { continue; }
            ModelLoader.setCustomMeshDefinition(item, stack -> baseModel(baseItem, stack));
            ModelBakery.registerItemVariants(item);
        }
        if (!LEAVES.isEmpty()) { MinecraftForge.EVENT_BUS.register(DerivedBlockModels.class); }
    }

    public static void blockColors(BlockColors colors) {
        Map<IRegistryDelegate<Block>, IBlockColor> handlers = handlers(colors, "blockColorMap");
        for (Map.Entry<Block, Block> entry : DerivedBlocks.bases().entrySet()) {
            IBlockColor handler = handlers.get(entry.getValue().delegate);
            if (handler != null) { colors.registerBlockColorHandler(handler, entry.getKey()); }
        }
    }

    public static void itemColors(ItemColors colors) {
        Map<IRegistryDelegate<Item>, IItemColor> handlers = handlers(colors, "itemColorMap");
        for (Map.Entry<Block, Block> entry : DerivedBlocks.bases().entrySet()) {
            Item item = Item.getItemFromBlock(entry.getKey());
            Item baseItem = Item.getItemFromBlock(entry.getValue());
            if (item == Items.AIR || baseItem == Items.AIR) { continue; }
            IItemColor handler = handlers.get(baseItem.delegate);
            if (handler != null) { colors.registerItemColorHandler(handler, item); }
        }
    }

    @SuppressWarnings("unchecked") private static <K, V> Map<K, V> handlers(Object colors, String field) {
        try { return (Map<K, V>) MemberNames.accessibleField(colors.getClass(), field).get(colors); }
        catch (IllegalAccessException e) { throw new IllegalStateException("Could not read the color handlers: " + e, e); }
    }

    private static ModelResourceLocation baseModel(Item baseItem, ItemStack stack) {
        ItemStack lent = new ItemStack(baseItem, stack.getCount(), stack.getMetadata());
        lent.setTagCompound(stack.getTagCompound());
        return ((ItemModelMesherForge) Minecraft.getMinecraft().getRenderItem().getItemModelMesher()).getLocation(lent);
    }

    private static IStateMapper mapper(Block base) {
        return block -> {
            Map<IBlockState, ModelResourceLocation> variants = models().getBlockModelShapes().getBlockStateMapper().getVariants(base);
            Map<IBlockState, ModelResourceLocation> mapped = new LinkedHashMap<>();
            for (IBlockState state : block.getBlockState().getValidStates()) {
                ModelResourceLocation location = variants.get(match(base, state));
                if (location != null) { mapped.put(state, location); }
            }
            return mapped;
        };
    }

    private static ModelManager models() {
        try { return (ModelManager) MemberNames.accessibleField(Minecraft.class, "modelManager").get(Minecraft.getMinecraft()); }
        catch (IllegalAccessException e) { throw new IllegalStateException("Could not read the model manager: " + e, e); }
    }

    @Nonnull private static IBlockState match(Block base, IBlockState state) {
        for (IBlockState candidate : base.getBlockState().getValidStates()) {
            if (same(candidate, state)) { return candidate; }
        }
        return base.getDefaultState();
    }

    private static boolean same(IBlockState candidate, IBlockState state) {
        for (Map.Entry<IProperty<?>, Comparable<?>> entry : state.getProperties().entrySet()) {
            IProperty<?> property = entry.getKey();
            boolean found = false;
            for (Map.Entry<IProperty<?>, Comparable<?>> other : candidate.getProperties().entrySet()) {
                if (other.getKey().getName().equals(property.getName())) {
                    found = true;
                    if (!other.getValue().toString().equals(entry.getValue().toString())) { return false; }
                }
            }
            if (!found) { return false; }
        }
        return true;
    }
}
