package mctmods.resourcedatapackloader.client.models;

import mctmods.resourcedatapackloader.ResourceDataPackLoader;
import mctmods.resourcedatapackloader.client.renderer.PackBellRenderer;
import mctmods.resourcedatapackloader.common.blocks.BlockVariants;
import mctmods.resourcedatapackloader.common.blocks.ContentStates;
import mctmods.resourcedatapackloader.common.blocks.IVariantBlock;
import mctmods.resourcedatapackloader.common.blocks.bell.ContentBellBlock;
import mctmods.resourcedatapackloader.common.blocks.shape.ContentDoorBlock;
import mctmods.resourcedatapackloader.common.blocks.shape.ContentFenceGateBlock;
import mctmods.resourcedatapackloader.common.blocks.shape.ContentWallBlock;
import mctmods.resourcedatapackloader.common.blocks.wood.ContentLeavesBlock;
import mctmods.resourcedatapackloader.common.fireworks.ContentFireworks;
import mctmods.resourcedatapackloader.common.items.ContentPotionItem;
import mctmods.resourcedatapackloader.common.pack.definitions.blocks.BlockDef;
import mctmods.resourcedatapackloader.common.pack.definitions.blocks.BlockVariant;
import mctmods.resourcedatapackloader.common.pack.definitions.blocks.FluidDef;
import mctmods.resourcedatapackloader.common.pack.definitions.items.ItemDef;
import mctmods.resourcedatapackloader.common.pack.definitions.items.ItemVariant;
import mctmods.resourcedatapackloader.common.pack.loading.ContentRegistry;
import mctmods.resourcedatapackloader.common.pack.loading.Registered;
import mctmods.resourcedatapackloader.common.portals.ContentPortals;
import mctmods.resourcedatapackloader.common.tints.ContentBiomeTints;
import mctmods.resourcedatapackloader.common.types.PropertyVariant;

import java.util.Collections;
import java.util.Map;
import java.util.Set;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import net.minecraft.block.Block;
import net.minecraft.block.BlockDoor;
import net.minecraft.block.BlockFenceGate;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.client.renderer.block.model.ModelBakery;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.client.renderer.block.statemap.StateMap;
import net.minecraft.client.renderer.block.statemap.StateMapperBase;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.potion.PotionUtils;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.client.event.ColorHandlerEvent;
import net.minecraftforge.client.event.ModelBakeEvent;
import net.minecraftforge.client.event.ModelRegistryEvent;
import net.minecraftforge.client.event.TextureStitchEvent;
import net.minecraftforge.client.model.Attributes;
import net.minecraftforge.client.model.ModelFluid;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraftforge.common.model.TRSRTransformation;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fluids.BlockFluidBase;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT) public final class ContentModels {
    private static final String PORTAL_MODEL = ResourceDataPackLoader.MOD_ID + ":portal_tinted";
    private static final ModelResourceLocation PORTAL_ITEM = new ModelResourceLocation(PORTAL_MODEL, "axis=x");
    private static final String INVENTORY = "inventory";
    private static final String FLUID = "fluid";

    private ContentModels() {}

    @SubscribeEvent public static void registerModels(ModelRegistryEvent event) {
        DerivedBlockModels.register();
        for (Registered<Block, BlockDef> entry : ContentRegistry.definedBlocks()) {
            Block block = entry.getValue();
            BlockDef def = entry.def;
            Item item = Item.getItemFromBlock(block);
            PropertyVariant property = property(block);
            if (block instanceof ContentDoorBlock) {
                ModelLoader.setCustomStateMapper(block, new StateMap.Builder().ignore(BlockDoor.POWERED).build());
                Item doorItem = ((ContentDoorBlock) block).getDoorItem();
                if (doorItem != null) { ModelLoader.setCustomModelResourceLocation(doorItem, 0, new ModelResourceLocation(entry.getKey(), INVENTORY)); }
                continue;
            }
            if (block instanceof ContentFenceGateBlock) { ModelLoader.setCustomStateMapper(block, new StateMap.Builder().ignore(BlockFenceGate.POWERED).build()); }
            if (ContentPortals.isMade(entry.getKey())) {
                ModelLoader.setCustomStateMapper(block, new StateMapperBase() {
                    @Override @Nonnull protected ModelResourceLocation getModelResourceLocation(@Nonnull IBlockState state) {
                        int meta = state.getBlock().getMetaFromState(state);
                        String axis = meta == ContentPortals.FLAT ? "flat" : meta == ContentPortals.ALONG_Z ? "z" : "x";
                        return new ModelResourceLocation(PORTAL_MODEL, "axis=" + axis);
                    }
                });
                if (item != Items.AIR) { ModelLoader.setCustomModelResourceLocation(item, 0, PORTAL_ITEM); }
                continue;
            }
            if (property == null) {
                if (item != Items.AIR) { ModelLoader.setCustomModelResourceLocation(item, 0, new ModelResourceLocation(entry.getKey(), INVENTORY)); }
                if (item != Items.AIR && block instanceof ContentBellBlock && ((ContentBellBlock) block).swings()) { ModelBakery.registerItemVariants(item, PackBellRenderer.body(entry.getKey())); }
                continue;
            }
            ContentStateMapper mapper = new ContentStateMapper(def, property, entry.getKey(), hidden(block, def));
            ModelLoader.setCustomStateMapper(block, mapper);
            if (item == Items.AIR) { continue; }
            for (BlockVariant variant : def.visible) {
                ModelResourceLocation model = def.itemModelFromFile
                        ? new ModelResourceLocation(entry.getKey() + "/" + variant.name, INVENTORY)
                        : new ModelResourceLocation(entry.getKey(), mapper.variantFor(ContentStates.of(block, variant.meta)));
                ModelLoader.setCustomModelResourceLocation(item, variant.meta, model);
            }
        }
        for (Map.Entry<ResourceLocation, BlockFluidBase> entry : ContentRegistry.registeredFluidBlocks()) {
            ModelResourceLocation location = fluidLocation(entry.getKey());
            ModelLoader.setCustomStateMapper(entry.getValue(), new StateMapperBase() {
                @Override @Nonnull protected ModelResourceLocation getModelResourceLocation(@Nonnull IBlockState state) { return location; }
            });
        }
        for (Registered<Item, ItemDef> entry : ContentRegistry.definedItems()) {
            ItemDef def = entry.def;
            Item item = entry.getValue();
            if (def.derived != null) {
                ModelLoader.setCustomModelResourceLocation(item, 0, new ModelResourceLocation(entry.getKey(), INVENTORY));
                continue;
            }
            if (!item.getHasSubtypes()) {
                ModelLoader.setCustomModelResourceLocation(item, 0, new ModelResourceLocation(entry.getKey(), INVENTORY));
                continue;
            }
            for (ItemVariant variant : def.visible) { ModelLoader.setCustomModelResourceLocation(item, variant.meta, new ModelResourceLocation(def.registryName + "/" + variant.name, INVENTORY)); }
        }
    }

    @SubscribeEvent(priority = EventPriority.LOWEST) public static void registerDerivedBlockColors(ColorHandlerEvent.Block event) { DerivedBlockModels.blockColors(event.getBlockColors()); }

    @SubscribeEvent(priority = EventPriority.LOWEST) public static void registerDerivedItemColors(ColorHandlerEvent.Item event) { DerivedBlockModels.itemColors(event.getItemColors()); }

    @SubscribeEvent public static void registerItemColors(ColorHandlerEvent.Item event) {
        for (Map.Entry<ResourceLocation, Item> entry : ContentRegistry.registeredItems()) {
            if (!(entry.getValue() instanceof ContentPotionItem)) { continue; }
            event.getItemColors().registerItemColorHandler((stack, layer) -> layer > 0 ? -1 : PotionUtils.getColor(stack), entry.getValue());
        }
        for (Registered<Block, BlockDef> entry : ContentRegistry.definedBlocks()) {
            BlockDef def = entry.def;
            if (def.tint.isEmpty()) { continue; }
            Item item = Item.getItemFromBlock(entry.getValue());
            if (item == Items.AIR) { continue; }
            int fixed = ContentBiomeTints.fixed(def.tint, entry.getKey());
            String mode = ContentBiomeTints.mode(def.tint);
            event.getItemColors().registerItemColorHandler((stack, layer) -> ContentBiomeTints.color(fixed, mode, null, null), item);
        }
    }

    @SubscribeEvent public static void registerFluidSprites(TextureStitchEvent.Pre event) {
        for (Registered<BlockFluidBase, FluidDef> entry : ContentRegistry.definedFluidBlocks()) {
            FluidDef def = entry.def;
            event.getMap().registerSprite(def.still);
            event.getMap().registerSprite(def.flowing);
        }
        for (ResourceLocation texture : ContentFireworks.textures()) { event.getMap().registerSprite(texture); }
    }

    @SubscribeEvent public static void bakeFluidModels(ModelBakeEvent event) {
        for (Registered<BlockFluidBase, FluidDef> entry : ContentRegistry.definedFluidBlocks()) {
            FluidDef def = entry.def;
            if (def.getResolved() == null) { continue; }
            IBakedModel baked = new ModelFluid(def.getResolved()).bake(TRSRTransformation.identity(), Attributes.DEFAULT_BAKED_FORMAT, ModelLoader.defaultTextureGetter());
            event.getModelRegistry().putObject(fluidLocation(entry.getKey()), baked);
        }
    }

    private static ModelResourceLocation fluidLocation(ResourceLocation key) { return new ModelResourceLocation(key, FLUID); }

    private static Set<String> hidden(Block block, BlockDef def) {
        if (def.detector != null) { return Collections.singleton(BlockVariants.POWERED.getName()); }
        if (block instanceof ContentWallBlock) { return ContentWallBlock.HIDDEN; }
        if (block instanceof ContentLeavesBlock) { return ContentLeavesBlock.HIDDEN; }
        return Collections.emptySet();
    }

    @SubscribeEvent public static void registerBlockColors(ColorHandlerEvent.Block event) {
        for (Registered<Block, BlockDef> entry : ContentRegistry.definedBlocks()) {
            BlockDef def = entry.def;
            if (def.tint.isEmpty()) { continue; }
            int fixed = ContentBiomeTints.fixed(def.tint, entry.getKey());
            String mode = ContentBiomeTints.mode(def.tint);
            event.getBlockColors().registerBlockColorHandler(
                    (state, world, pos, layer) -> ContentBiomeTints.color(fixed, mode, world, pos), entry.getValue());
        }
    }

    @Nullable private static PropertyVariant property(Block block) { return block instanceof IVariantBlock ? ((IVariantBlock) block).getVariantProperty() : null; }
}
