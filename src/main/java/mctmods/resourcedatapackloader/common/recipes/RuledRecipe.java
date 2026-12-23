package mctmods.resourcedatapackloader.common.recipes;

import java.util.List;
import net.minecraft.resources.Identifier;

interface RuledRecipe {
    void rule(Identifier recipe, List<CraftRule> rules);
}
