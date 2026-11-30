package mctmods.resourcedatapackloader.client.gui;

import mctmods.resourcedatapackloader.core.network.PouchRenameMessage;
import mctmods.resourcedatapackloader.core.network.RDPLNetwork;

import javax.annotation.Nonnull;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import org.lwjgl.glfw.GLFW;

public final class RenamePouchScreen extends Screen {
    private final Screen parent;
    private final ItemStack stack;
    private EditBox field;

    public RenamePouchScreen(Screen parent, ItemStack stack) {
        super(Component.translatable("rdpl.container.rename"));
        this.parent = parent;
        this.stack = stack;
    }

    @Override protected void init() {
        field = new EditBox(font, width / 2 - 100, height / 2 - 10, 200, 20, title);
        field.setMaxLength(PouchRenameMessage.MAX_NAME);
        field.setValue(stack.has(DataComponents.CUSTOM_NAME) ? stack.getHoverName().getString() : "");
        addRenderableWidget(field);
        setInitialFocus(field);
        addRenderableWidget(Button.builder(CommonComponents.GUI_DONE, button -> done()).bounds(width / 2 - 100, height / 2 + 16, 98, 20).build());
        addRenderableWidget(Button.builder(CommonComponents.GUI_CANCEL, button -> onClose()).bounds(width / 2 + 2, height / 2 + 16, 98, 20).build());
    }

    private void done() {
        String name = PouchRenameMessage.clean(field.getValue());
        PouchRenameMessage.rename(stack, name);
        RDPLNetwork.renamePouch(name);
        onClose();
    }

    @Override public boolean keyPressed(int key, int scan, int modifiers) {
        if (key == GLFW.GLFW_KEY_ENTER || key == GLFW.GLFW_KEY_KP_ENTER) {
            done();
            return true;
        }
        return super.keyPressed(key, scan, modifiers);
    }

    @Override public void onClose() {
        if (minecraft != null) { minecraft.setScreen(parent); }
    }

    @Override public void render(@Nonnull GuiGraphics graphics, int mouseX, int mouseY, float partial) {
        renderBackground(graphics, mouseX, mouseY, partial);
        graphics.drawCenteredString(font, title, width / 2, height / 2 - 26, 0xFFFFFF);
        super.render(graphics, mouseX, mouseY, partial);
    }
}
