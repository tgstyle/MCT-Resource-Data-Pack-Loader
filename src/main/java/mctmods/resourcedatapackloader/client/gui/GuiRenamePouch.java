package mctmods.resourcedatapackloader.client.gui;

import mctmods.resourcedatapackloader.core.network.PouchRenameMessage;
import mctmods.resourcedatapackloader.core.network.RDPLNetwork;

import java.io.IOException;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiTextField;
import net.minecraft.client.resources.I18n;
import net.minecraft.item.ItemStack;
import org.lwjgl.input.Keyboard;

public class GuiRenamePouch extends GuiScreen {
    private static final int DONE = 0;
    private static final int CANCEL = 1;
    private final GuiScreen parent;
    private final ItemStack stack;
    private GuiTextField field;
    private GuiButton done;

    public GuiRenamePouch(GuiScreen parent, ItemStack stack) {
        this.parent = parent;
        this.stack = stack;
    }

    @Override public void initGui() {
        Keyboard.enableRepeatEvents(true);
        field = new GuiTextField(2, fontRenderer, width / 2 - 100, height / 2 - 10, 200, 20);
        field.setMaxStringLength(PouchRenameMessage.MAX_NAME);
        field.setFocused(true);
        field.setText(stack.hasDisplayName() ? stack.getDisplayName() : "");
        done = new GuiButton(DONE, width / 2 - 100, height / 2 + 16, 98, 20, I18n.format("gui.done"));
        buttonList.add(done);
        buttonList.add(new GuiButton(CANCEL, width / 2 + 2, height / 2 + 16, 98, 20, I18n.format("gui.cancel")));
    }

    @Override protected void actionPerformed(GuiButton button) {
        if (button.id != DONE) {
            mc.displayGuiScreen(parent);
            return;
        }
        String name = PouchRenameMessage.clean(field.getText());
        PouchRenameMessage.rename(stack, name);
        RDPLNetwork.renamePouch(name);
        mc.displayGuiScreen(parent);
    }

    @Override protected void keyTyped(char typed, int code) {
        if (code == Keyboard.KEY_ESCAPE) { mc.displayGuiScreen(parent); }
        else if (code == Keyboard.KEY_RETURN || code == Keyboard.KEY_NUMPADENTER) { actionPerformed(done); }
        else { field.textboxKeyTyped(typed, code); }
    }

    @Override protected void mouseClicked(int mouseX, int mouseY, int button) throws IOException {
        super.mouseClicked(mouseX, mouseY, button);
        field.mouseClicked(mouseX, mouseY, button);
    }

    @Override public void updateScreen() { field.updateCursorCounter(); }

    @Override public void drawScreen(int mouseX, int mouseY, float partial) {
        drawDefaultBackground();
        drawCenteredString(fontRenderer, I18n.format("rdpl.container.rename"), width / 2, height / 2 - 26, 0xFFFFFF);
        field.drawTextBox();
        super.drawScreen(mouseX, mouseY, partial);
    }

    @Override public void onGuiClosed() { Keyboard.enableRepeatEvents(false); }
}
