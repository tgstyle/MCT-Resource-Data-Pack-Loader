package mctmods.resourcedatapackloader.client.gui;

import mctmods.resourcedatapackloader.client.util.ClientCompat;
import mctmods.resourcedatapackloader.core.network.PouchRenameMessage;
import mctmods.resourcedatapackloader.core.network.RDPLNetwork;

import com.mojang.blaze3d.platform.InputConstants;
import javax.annotation.Nonnull;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;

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
        addRenderableWidget(Button.builder(CommonComponents.GUI_DONE, _ -> done()).bounds(width / 2 - 100, height / 2 + 16, 98, 20).build());
        addRenderableWidget(Button.builder(CommonComponents.GUI_CANCEL, _ -> onClose()).bounds(width / 2 + 2, height / 2 + 16, 98, 20).build());
    }

    private void done() {
        String name = PouchRenameMessage.clean(field.getValue());
        PouchRenameMessage.rename(stack, name);
        RDPLNetwork.renamePouch(name);
        onClose();
    }

    @Override public boolean keyPressed(@Nonnull KeyEvent event) {
        if (event.key() == InputConstants.KEY_RETURN || event.key() == InputConstants.KEY_NUMPADENTER) {
            done();
            return true;
        }
        return super.keyPressed(event);
    }

    @Override public void onClose() {
        ClientCompat.setScreen(minecraft, parent);
    }

    @Override public void extractRenderState(@Nonnull GuiGraphicsExtractor graphics, int mouseX, int mouseY, float partial) {
        super.extractRenderState(graphics, mouseX, mouseY, partial);
        graphics.centeredText(font, title, width / 2, height / 2 - 26, 0xFFFFFFFF);
    }
}
