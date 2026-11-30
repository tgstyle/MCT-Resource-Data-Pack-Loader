package mctmods.resourcedatapackloader.client.renderer;

import mctmods.resourcedatapackloader.ResourceDataPackLoader;
import mctmods.resourcedatapackloader.common.items.ContentWornContainers;

import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.ClientAvatarEntity;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.entity.player.AvatarRenderer;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.util.context.ContextKey;
import net.minecraft.world.entity.Avatar;
import net.minecraft.world.entity.player.PlayerModelType;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.renderstate.AvatarRenderStateModifier;
import net.neoforged.neoforge.client.renderstate.RegisterRenderStateModifiersEvent;

public final class WornContainers {
    private static final ContextKey<ItemStackRenderState> KEY = new ContextKey<>(ResourceDataPackLoader.id("worn_container"));

    private WornContainers() {}

    public static void onLayers(EntityRenderersEvent.AddLayers event) {
        for (PlayerModelType skin : event.getSkins()) {
            AvatarRenderer<AbstractClientPlayer> renderer = event.getPlayerRenderer(skin);
            if (renderer != null) { renderer.addLayer(new LayerWornContainer(renderer)); }
        }
    }

    public static void register(RegisterRenderStateModifiersEvent event) {
        event.registerAvatarEntityModifier(new AvatarRenderStateModifier() {
            @Override public <T extends Avatar & ClientAvatarEntity> void accept(@Nonnull T avatar, @Nonnull AvatarRenderState state) { extract(avatar, state); }
        });
    }

    private static void extract(Avatar avatar, AvatarRenderState state) {
        ItemStack stack = avatar.isInvisible() ? ItemStack.EMPTY : ContentWornContainers.backStack(avatar);
        if (stack.isEmpty()) {
            state.setRenderData(KEY, null);
            return;
        }
        ItemStackRenderState item = new ItemStackRenderState();
        Minecraft.getInstance().getItemModelResolver().updateForLiving(item, stack, ItemDisplayContext.FIXED, avatar);
        state.setRenderData(KEY, item);
    }

    @Nullable static ItemStackRenderState backItem(AvatarRenderState state) { return state.getRenderData(KEY); }
}
