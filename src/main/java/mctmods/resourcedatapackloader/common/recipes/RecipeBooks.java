package mctmods.resourcedatapackloader.common.recipes;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.item.crafting.CraftingManager;
import net.minecraft.item.crafting.IRecipe;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.server.MinecraftServer;
import net.minecraft.stats.RecipeBookServer;
import net.minecraft.util.ResourceLocation;

public final class RecipeBooks {
    private static final Map<UUID, NBTTagCompound> SAVED = new HashMap<>();

    private RecipeBooks() {}

    static void save(MinecraftServer server) {
        SAVED.clear();
        for (EntityPlayerMP player : server.getPlayerList().getPlayers()) {
            RecipeBookServer book = player.getRecipeBook();
            NBTTagCompound saved = book.write();
            SAVED.put(player.getUniqueID(), saved);
            List<IRecipe> held = new ArrayList<>();
            NBTTagList names = saved.getTagList("recipes", 8);
            for (int i = 0; i < names.tagCount(); i++) {
                IRecipe recipe = CraftingManager.getRecipe(new ResourceLocation(names.getStringTagAt(i)));
                if (recipe != null) { held.add(recipe); }
            }
            book.remove(held, player);
        }
    }

    static void restore(MinecraftServer server) {
        for (EntityPlayerMP player : server.getPlayerList().getPlayers()) {
            NBTTagCompound saved = SAVED.get(player.getUniqueID());
            if (saved == null) { continue; }
            RecipeBookServer book = player.getRecipeBook();
            book.read(saved);
            book.init(player);
        }
        SAVED.clear();
    }
}
