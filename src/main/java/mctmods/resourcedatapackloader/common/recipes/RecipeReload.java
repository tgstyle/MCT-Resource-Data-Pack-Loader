package mctmods.resourcedatapackloader.common.recipes;

import mctmods.resourcedatapackloader.common.blocks.compress.CompressedRecipes;
import mctmods.resourcedatapackloader.common.generators.Generators;
import mctmods.resourcedatapackloader.common.itemlocks.ContentItemLocks;
import mctmods.resourcedatapackloader.common.recipes.bridge.RecipeBridges;
import mctmods.resourcedatapackloader.common.util.ContentOreDict;
import mctmods.resourcedatapackloader.common.weights.ContentWeights;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.Summary;
import mctmods.resourcedatapackloader.mixin.integration.forge.IForgeRegistryIds;

import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.ContainerPlayer;
import net.minecraft.inventory.ContainerWorkbench;
import net.minecraft.item.crafting.IRecipe;
import net.minecraft.server.MinecraftServer;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraftforge.registries.ForgeRegistry;

public final class RecipeReload {
    private RecipeReload() {}

    public static void run(MinecraftServer server) {
        ForgeRegistry<IRecipe> forge = (ForgeRegistry<IRecipe>) ForgeRegistries.RECIPES;
        boolean wasFrozen = forge.isLocked();
        if (!(forge instanceof IForgeRegistryIds)) { ContentLog.LOGGER.warn("Recipe ids may have shifted, clients must relog after a recipe reload"); }
        RecipeOverrides.warnChanged(forge);
        RecipeBooks.save(server);
        forge.unfreeze();
        try {
            int undone = RecipeJournal.size() + SmeltJournal.size();
            RecipeBridges.restore();
            RecipeJournal.undo(forge);
            SmeltJournal.undo();
            ContentOreDict.undo();
            RecipeOverrides.registerAdditions(forge);
            CompressedRecipes.register(forge);
            Generators.recipes(forge);
            RecipeRewrites.apply(forge);
            RecipeRemovals.apply(forge);
            RecipeLocks.reload();
            ContentItemLocks.load();
            ContentWeights.load();
            RecipeBlocking.apply(forge);
            RecipeRemainders.apply(forge);
            RecipeTransfer.apply(forge);
            CraftRules.apply(forge);
            RecipeBridges.load();
            RecipeBridges.apply();
            ContentOreDict.apply();
            ContentOreDict.copyMatching();
            RecipeSwaps.apply();
            RecipeRemovals.applyLate();
            RecipeLate.apply();
            RecipeDisabled.apply();
            FurnaceRecipes.reload(true);
            FurnaceBlocking.apply();
            FurnaceSwaps.apply();
            RecipeDisabled.furnace();
            RecipeIds.clearFreed();
            Summary.info("recipes.reloaded", "Recipes reloaded: " + undone + " undone, " + (RecipeJournal.size() + SmeltJournal.size()) + " re-applied");
        }
        finally {
            if (wasFrozen) { forge.freeze(); }
            RecipeBooks.restore(server);
            refreshContainers(server);
        }
    }

    private static void refreshContainers(MinecraftServer server) {
        for (EntityPlayerMP player : server.getPlayerList().getPlayers()) {
            Container open = player.openContainer;
            if (open instanceof ContainerWorkbench) { open.onCraftMatrixChanged(((ContainerWorkbench) open).craftMatrix); }
            if (player.inventoryContainer instanceof ContainerPlayer) { player.inventoryContainer.onCraftMatrixChanged(((ContainerPlayer) player.inventoryContainer).craftMatrix); }
            open.detectAndSendChanges();
        }
    }
}
