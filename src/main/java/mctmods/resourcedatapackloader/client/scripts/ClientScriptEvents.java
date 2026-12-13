package mctmods.resourcedatapackloader.client.scripts;

import mctmods.resourcedatapackloader.client.events.ClientActions;
import mctmods.resourcedatapackloader.client.events.ClientEventRunner;
import mctmods.resourcedatapackloader.common.clientevents.ClientEventDef;
import mctmods.resourcedatapackloader.common.clientevents.ClientEvents;
import mctmods.resourcedatapackloader.common.scripts.engine.ScriptEngine;
import mctmods.resourcedatapackloader.core.util.IdNames;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;
import net.minecraft.item.ItemStack;
import net.minecraftforge.client.event.GuiOpenEvent;
import net.minecraftforge.event.entity.player.ItemTooltipEvent;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT) public final class ClientScriptEvents {
    private ClientScriptEvents() {}

    @SubscribeEvent(priority = EventPriority.LOWEST) public static void onTooltip(ItemTooltipEvent event) {
        List<ClientEventDef> defs = ClientEvents.of(ClientEventDef.TOOLTIP);
        EntityPlayer player = event.getEntityPlayer();
        if (defs.isEmpty() || player == null) { return; }
        ItemStack stack = event.getItemStack();
        Map<String, Object> bindings = new HashMap<>();
        bindings.put("item", stack.copy());
        bindings.put("lines", event.getToolTip());
        bindings.put("advanced", event.getFlags().isAdvanced());
        for (ClientEventDef def : defs) {
            if (def.script != null && ClientEventRunner.passes(def, player, player.getPosition(), null, stack)) { ClientScripts.run(def, player, bindings); }
        }
    }

    @SubscribeEvent public static void onOpen(GuiOpenEvent event) {
        GuiScreen gui = event.getGui();
        List<ClientEventDef> defs = ClientEvents.of(ClientEventDef.SCREEN_OPEN);
        if (gui == null || defs.isEmpty()) { return; }
        EntityPlayer player = Minecraft.getMinecraft().player;
        Map<String, Object> bindings = new HashMap<>();
        bindings.put("screen", gui.getClass().getSimpleName());
        bindings.put("title", title(gui));
        for (ClientEventDef def : defs) {
            if (!ready(def, player)) { continue; }
            if (ScriptEngine.CANCEL.equals(ClientScripts.run(def, player, bindings))) {
                event.setCanceled(true);
                return;
            }
            ClientActions.run(def);
        }
    }

    public static void onKey(String id) {
        List<ClientEventDef> defs = ClientEvents.of(ClientEventDef.KEY_PRESS);
        if (defs.isEmpty()) { return; }
        EntityPlayer player = Minecraft.getMinecraft().player;
        Map<String, Object> bindings = new HashMap<>();
        bindings.put("key", id);
        for (ClientEventDef def : defs) {
            if ((def.key.equals(id) || def.key.equals(IdNames.path(id))) && ready(def, player) && !ScriptEngine.CANCEL.equals(ClientScripts.run(def, player, bindings))) { ClientActions.run(def); }
        }
    }

    private static boolean ready(ClientEventDef def, @Nullable EntityPlayer player) { return player == null ? def.when == null : ClientEventRunner.passes(def, player, player.getPosition(), null, player.getHeldItemMainhand()); }

    private static String title(GuiScreen gui) {
        if (!(gui instanceof GuiContainer)) { return ""; }
        for (Slot slot : ((GuiContainer) gui).inventorySlots.inventorySlots) {
            IInventory inventory = slot.inventory;
            if (!(inventory instanceof InventoryPlayer)) { return inventory.getDisplayName().getUnformattedText(); }
        }
        return "";
    }
}
