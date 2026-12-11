package mctmods.resourcedatapackloader.client.renderer;

import mctmods.resourcedatapackloader.common.entities.made.PackBehavior;

import javax.annotation.Nonnull;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.entity.RenderSnowball;
import net.minecraft.entity.Entity;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;

public final class RenderPackItem extends RenderSnowball<Entity> {
    private final String name;
    private ItemStack stack;

    public RenderPackItem(RenderManager manager, String name) {
        super(manager, Items.SNOWBALL, Minecraft.getMinecraft().getRenderItem());
        this.name = name;
    }

    @Override @Nonnull public ItemStack getStackToRender(@Nonnull Entity entity) {
        if (stack == null) { stack = PackBehavior.stack(name); }
        return stack;
    }
}
