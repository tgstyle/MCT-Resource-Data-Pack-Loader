package mctmods.resourcedatapackloader.client.renderer;

import mctmods.resourcedatapackloader.common.blocks.wood.ContentLeavesBlock;
import mctmods.resourcedatapackloader.common.items.derived.DerivedBlocks;
import mctmods.resourcedatapackloader.common.pack.loading.ContentRegistry;
import mctmods.resourcedatapackloader.common.types.ContentBlockTypes;

import com.mojang.blaze3d.vertex.PoseStack;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.block.BlockModelShaper;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.client.resources.model.ModelResourceLocation;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.client.ChunkRenderTypeSet;
import net.minecraftforge.client.RenderTypeHelper;
import net.minecraftforge.client.event.ModelEvent;
import net.minecraftforge.client.model.BakedModelWrapper;
import net.minecraftforge.client.model.data.ModelData;
import net.minecraftforge.registries.ForgeRegistries;

public final class ContentRenderLayers {
    private ContentRenderLayers() {}

    @Nullable private static RenderType layer(ContentRegistry.BlockEntry entry) {
        String name = ContentBlockTypes.renderType(entry.def());
        if (entry.block() instanceof ContentLeavesBlock leaves) { return leaves.solidLayer() ? RenderType.solid() : null; }
        if (name == null) { return null; }
        return switch (name) {
            case "minecraft:cutout" -> RenderType.cutout();
            case "minecraft:cutout_mipped" -> RenderType.cutoutMipped();
            case "minecraft:translucent" -> RenderType.translucent();
            default -> null;
        };
    }

    public static void models(ModelEvent.ModifyBakingResult event) {
        Set<ResourceLocation> done = new HashSet<>();
        for (ContentRegistry.BlockEntry entry : ContentRegistry.blocks()) {
            RenderType layer = layer(entry);
            if (layer == null) { continue; }
            for (BlockState state : entry.block().getStateDefinition().getPossibleStates()) {
                ResourceLocation location = BlockModelShaper.stateToModelLocation(state);
                BakedModel model = event.getModels().get(location);
                if (model != null && done.add(location)) { event.getModels().put(location, new Layered(model, layer)); }
            }
        }
        for (ContentRegistry.ItemEntry entry : ContentRegistry.items()) {
            if (entry.block() == null) { continue; }
            RenderType layer = layer(entry.block());
            if (layer == null) { continue; }
            ResourceLocation location = new ModelResourceLocation(entry.id(), "inventory");
            BakedModel model = event.getModels().get(location);
            if (model != null && done.add(location)) { event.getModels().put(location, new Layered(model, layer)); }
        }
        derived(event.getModels(), done);
    }

    private static void derived(Map<ResourceLocation, BakedModel> models, Set<ResourceLocation> done) {
        for (Map.Entry<Block, Block> pair : DerivedBlocks.bases().entrySet()) {
            Block copy = pair.getKey();
            Block base = pair.getValue();
            for (BlockState state : copy.getStateDefinition().getPossibleStates()) {
                ResourceLocation location = BlockModelShaper.stateToModelLocation(state);
                BakedModel model = models.get(location);
                RenderType layer = model == null ? null : borrowed(models, model, state, base.withPropertiesOf(state));
                if (layer != null && done.add(location)) { models.put(location, new Layered(model, layer)); }
            }
            BlockState state = copy.defaultBlockState();
            ResourceLocation location = new ModelResourceLocation(Objects.requireNonNull(ForgeRegistries.BLOCKS.getKey(copy)), "inventory");
            BakedModel item = models.get(location);
            RenderType layer = item == null ? null : borrowed(models, item, state, base.withPropertiesOf(state));
            if (layer != null && done.add(location)) { models.put(location, new Layered(item, layer)); }
        }
    }

    @Nullable private static RenderType borrowed(Map<ResourceLocation, BakedModel> models, BakedModel model, BlockState state, BlockState base) {
        BakedModel from = models.get(BlockModelShaper.stateToModelLocation(base));
        if (from == null) { return null; }
        List<RenderType> wanted = from.getRenderTypes(base, RandomSource.create(42L), ModelData.EMPTY).asList();
        return wanted.size() != 1 || wanted.equals(model.getRenderTypes(state, RandomSource.create(42L), ModelData.EMPTY).asList()) ? null : wanted.get(0);
    }

    private static final class Layered extends BakedModelWrapper<BakedModel> {
        private final RenderType layer;
        private final RenderType from;

        private Layered(BakedModel model, RenderType layer) {
            super(model);
            this.layer = layer;
            this.from = layer == RenderType.solid() ? RenderType.cutoutMipped() : RenderType.solid();
        }

        @Override @Nonnull public ChunkRenderTypeSet getRenderTypes(@Nonnull BlockState state, @Nonnull RandomSource rand, @Nonnull ModelData data) {
            ChunkRenderTypeSet original = super.getRenderTypes(state, rand, data);
            if (!original.contains(from)) { return original; }
            List<RenderType> types = new ArrayList<>();
            for (RenderType type : original) { types.add(type == from ? layer : type); }
            return ChunkRenderTypeSet.of(types);
        }

        @Override @Nonnull public List<BakedQuad> getQuads(@Nullable BlockState state, @Nullable Direction side, @Nonnull RandomSource rand, @Nonnull ModelData extraData, @Nullable RenderType renderType) {
            if (state == null || !layer.equals(renderType)) { return super.getQuads(state, side, rand, extraData, renderType); }
            ChunkRenderTypeSet original = super.getRenderTypes(state, rand, extraData);
            List<BakedQuad> quads = new ArrayList<>();
            if (original.contains(from)) { quads.addAll(super.getQuads(state, side, rand, extraData, from)); }
            if (original.contains(layer)) { quads.addAll(super.getQuads(state, side, rand, extraData, layer)); }
            return quads;
        }

        @Override @Nonnull public BakedModel applyTransform(@Nonnull ItemDisplayContext context, @Nonnull PoseStack pose, boolean leftHand) {
            BakedModel moved = super.applyTransform(context, pose, leftHand);
            return moved == originalModel ? this : moved;
        }

        @Override @Nonnull public List<BakedModel> getRenderPasses(@Nonnull ItemStack stack, boolean fabulous) {
            List<BakedModel> passes = super.getRenderPasses(stack, fabulous);
            return passes.equals(List.of(originalModel)) ? List.of(this) : passes;
        }

        @Override @Nonnull public List<RenderType> getRenderTypes(@Nonnull ItemStack stack, boolean fabulous) {
            List<RenderType> original = super.getRenderTypes(stack, fabulous);
            return original.equals(List.of(RenderTypeHelper.getFallbackItemRenderType(stack, originalModel, fabulous))) ? List.of(RenderTypeHelper.getFallbackItemRenderType(stack, this, fabulous)) : original;
        }
    }
}
