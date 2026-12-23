package mctmods.resourcedatapackloader.client.util;

import java.util.ArrayList;
import mctmods.resourcedatapackloader.common.recipes.RecipeLocks;
import mctmods.resourcedatapackloader.common.util.loot.Stacks;

import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import javax.annotation.Nullable;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;

public final class ClientRecipeLocks {
    private static Set<String> barred = Collections.emptySet();
    private static final List<String> incoming = new ArrayList<>();
    private static List<ItemStack> outputs = Collections.emptyList();
    @Nullable private static Runnable listing;

    private ClientRecipeLocks() {}

    public static void receive(List<String> ids, boolean more) {
        incoming.addAll(ids);
        if (more) { return; }
        barred = new HashSet<>(incoming);
        incoming.clear();
        refresh();
    }

    public static boolean hides(ResourceLocation id) { return barred.contains(id.toString()); }

    static boolean hidesOutput(ItemStack stack) {
        ClientPacketListener connection = Minecraft.getInstance().getConnection();
        if (connection == null) { return false; }
        for (ItemStack output : outputs) {
            if (Stacks.matches(connection.registryAccess(), output, stack)) { return true; }
        }
        return false;
    }

    private static List<ItemStack> outputsOf(Set<String> entries) {
        List<ItemStack> found = new ArrayList<>();
        ClientPacketListener connection = Minecraft.getInstance().getConnection();
        if (connection == null) { return found; }
        for (String entry : entries) {
            if (!RecipeLocks.marksOutput(entry)) { continue; }
            connection.getRecipeManager().byKey(ResourceLocation.parse(RecipeLocks.marked(entry))).ifPresent(recipe -> {
                ItemStack output = recipe.value().getResultItem(connection.registryAccess());
                if (!output.isEmpty()) { found.add(output); }
            });
        }
        return found;
    }

    public static void listing(Runnable apply) { listing = apply; }

    public static void clear() {
        incoming.clear();
        if (barred.isEmpty()) { return; }
        barred = Collections.emptySet();
        refresh();
    }

    private static void refresh() {
        boolean hid = !outputs.isEmpty();
        outputs = outputsOf(barred);
        if (hid || !outputs.isEmpty()) { ClientItemLocks.refresh(); }
        if (listing != null) { listing.run(); }
    }
}
