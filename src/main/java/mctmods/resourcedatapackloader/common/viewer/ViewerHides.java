package mctmods.resourcedatapackloader.common.viewer;

import mctmods.resourcedatapackloader.common.recipes.RecipeSelector;
import mctmods.resourcedatapackloader.core.network.RDPLNetwork;
import mctmods.resourcedatapackloader.core.network.ViewerHidesMessage;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import javax.annotation.Nullable;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.RecipeManager;
import net.minecraft.world.level.Level;
import net.neoforged.neoforge.event.OnDatapackSyncEvent;

public final class ViewerHides {
    private ViewerHides() {}

    private record Hide(Set<Identifier> types, @Nullable RecipeSelector selector) {
        boolean hides(RecipeHolder<?> holder, Level level) { return types.contains(BuiltInRegistries.RECIPE_TYPE.getKey(holder.value().getType())) || selector != null && selector.selects(holder, level); }
    }

    public static void onDatapackSync(OnDatapackSyncEvent event) {
        MinecraftServer server = event.getPlayerList().getServer();
        ViewerHidesMessage hides = hidden(server.getRecipeManager(), server.overworld());
        event.getRelevantPlayers().forEach(player -> RDPLNetwork.sendViewerHides(player, hides));
    }

    private static ViewerHidesMessage hidden(RecipeManager manager, Level level) {
        List<Hide> rules = new ArrayList<>();
        for (ViewerDef def : ViewerFiles.all()) {
            if (!def.categories().isEmpty() || def.recipes() != null) { rules.add(new Hide(ViewerResolve.types(def), def.recipes())); }
        }
        List<Identifier> recipes = new ArrayList<>();
        List<Integer> displays = new ArrayList<>();
        for (RecipeHolder<?> holder : manager.getRecipes()) {
            if (rules.stream().noneMatch(rule -> rule.hides(holder, level))) { continue; }
            recipes.add(holder.id().identifier());
            manager.listDisplaysForRecipe(holder.id(), entry -> displays.add(entry.id().index()));
        }
        return new ViewerHidesMessage(recipes, displays);
    }
}
