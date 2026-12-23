package mctmods.resourcedatapackloader.client.util;

import mctmods.resourcedatapackloader.ResourceDataPackLoader;
import mctmods.resourcedatapackloader.common.recipes.RecipeLocks;
import mctmods.resourcedatapackloader.common.util.loot.Stacks;
import mctmods.resourcedatapackloader.core.network.RecipeLocksMessage;
import mctmods.resourcedatapackloader.core.network.handler.AbstractClientMessageHandler;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import javax.annotation.Nullable;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.IRecipe;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.World;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.network.FMLNetworkEvent;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@Mod.EventBusSubscriber(value = Side.CLIENT, modid = ResourceDataPackLoader.MOD_ID) @SideOnly(Side.CLIENT) public final class ClientRecipeLocks {
    private static Set<String> barred = Collections.emptySet();
    private static final List<String> incoming = new ArrayList<>();
    @Nullable private static Runnable listing;
    private static List<ItemStack> outputs = Collections.emptyList();

    private ClientRecipeLocks() {}

    public static void receive(List<String> ids, boolean more) {
        incoming.addAll(ids);
        if (more) { return; }
        barred = new HashSet<>(incoming);
        incoming.clear();
        refresh();
    }

    public static boolean hides(ResourceLocation id) { return barred.contains(id.toString()); }

    static boolean hidesAnyOutput() { return !outputs.isEmpty(); }

    static boolean hidesOutput(ItemStack stack) {
        for (ItemStack output : outputs) {
            if (Stacks.matches(output, stack)) { return true; }
        }
        return false;
    }

    private static List<ItemStack> outputsOf(Set<String> entries) {
        List<ItemStack> found = new ArrayList<>();
        for (String entry : entries) {
            if (!RecipeLocks.marksOutput(entry)) { continue; }
            IRecipe recipe = ForgeRegistries.RECIPES.getValue(new ResourceLocation(RecipeLocks.marked(entry)));
            if (recipe != null && !recipe.getRecipeOutput().isEmpty()) { found.add(recipe.getRecipeOutput()); }
        }
        return found;
    }

    public static void listing(Runnable apply) { listing = apply; }

    @SubscribeEvent public static void onDisconnect(FMLNetworkEvent.ClientDisconnectionFromServerEvent event) { ClientResets.onDisconnect(ClientRecipeLocks::reset); }

    private static void reset() {
        incoming.clear();
        if (barred.isEmpty()) { return; }
        barred = Collections.emptySet();
        refresh();
    }

    private static void refresh() {
        boolean hid = hidesAnyOutput();
        outputs = outputsOf(barred);
        if (hid || hidesAnyOutput()) { ClientItemLocks.refresh(); }
        if (listing != null) { listing.run(); }
    }

    public static class Handler extends AbstractClientMessageHandler<RecipeLocksMessage> {
        @Override public void handleClientMessage(World world, EntityPlayer player, RecipeLocksMessage message, MessageContext ctx) { receive(message.barred, message.more); }
    }
}
