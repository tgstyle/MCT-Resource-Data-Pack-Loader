package mctmods.resourcedatapackloader.common.blocks.banner;

import mctmods.resourcedatapackloader.common.banners.IContentBanner;
import mctmods.resourcedatapackloader.common.blocks.banner.logic.ContentBannerBlockEntity;
import mctmods.resourcedatapackloader.common.pack.loading.ContentRegistry;
import mctmods.resourcedatapackloader.common.util.block.EnchantPower;
import mctmods.resourcedatapackloader.common.util.world.BlockEffects;

import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

@SuppressWarnings("deprecation") abstract class ContentBannerBase extends Block implements EntityBlock, IContentBanner {
    private final ResourceLocation texture;
    private final boolean modeled;

    ContentBannerBase(ResourceLocation id, String statePath, Properties properties) {
        super(properties);
        this.texture = IContentBanner.textureOf(id);
        this.modeled = IContentBanner.shipsBlockstate(id.getNamespace(), statePath);
    }

    @Override public float getEnchantPowerBonus(@Nonnull BlockState state, @Nonnull LevelReader level, @Nonnull BlockPos pos) {
        ContentRegistry.BlockEntry entry = ContentRegistry.entry(this);
        return entry == null ? 0.0F : EnchantPower.of(entry.def());
    }

    @Override public void animateTick(@Nonnull BlockState state, @Nonnull Level level, @Nonnull BlockPos pos, @Nonnull RandomSource random) {
        super.animateTick(state, level, pos, random);
        BlockEffects.display(state, level, pos, random);
    }

    @Override public ResourceLocation texture() { return texture; }

    @Override public boolean modeled() { return modeled; }

    @Override @Nonnull public RenderShape getRenderShape(@Nonnull BlockState state) { return modeled ? RenderShape.MODEL : RenderShape.INVISIBLE; }

    @Override public boolean isPossibleToRespawnInThis(@Nonnull BlockState state) { return true; }

    @Override @Nullable public BlockEntity newBlockEntity(@Nonnull BlockPos pos, @Nonnull BlockState state) { return modeled ? null : new ContentBannerBlockEntity(pos, state); }
}
