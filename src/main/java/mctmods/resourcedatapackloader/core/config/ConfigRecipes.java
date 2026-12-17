package mctmods.resourcedatapackloader.core.config;

import net.minecraftforge.common.ForgeConfigSpec;

public final class ConfigRecipes {
    private final ForgeConfigSpec.BooleanValue furnace;
    private final ForgeConfigSpec.BooleanValue swaps;
    private final ForgeConfigSpec.BooleanValue removals;
    private final ForgeConfigSpec.BooleanValue skipMissingItems;

    ConfigRecipes(ForgeConfigSpec.Builder builder) {
        builder.comment("Recipe files and removals").push("recipes");
        furnace = builder.comment("True applies furnace/*.json files, which add and remove furnace smelting recipes; false applies none [Default=true]").define("furnace", true);
        swaps = builder.comment("True applies recipe_swaps/*.json and craft_rules/*.json files, which replace an item with another in the ingredients and results of crafting and furnace recipes, and which change what a crafting recipe makes and who may craft it; false applies none [Default=true]").define("swaps", true);
        removals = builder.comment("True applies recipe_removals/*.json files, which delete crafting recipes by name, namespace or output; false applies none [Default=true]").define("removals", true);
        skipMissingItems = builder.comment("True skips recipes that use an item which is not registered, instead of letting them fail; false lets them fail. The count is logged once [Default=true]").define("skipMissingItems", true);
        builder.pop();
    }

    public boolean furnace() { return ConfigCore.flag(furnace); }

    public boolean swaps() { return ConfigCore.flag(swaps); }

    public boolean removals() { return ConfigCore.flag(removals); }

    public boolean skipMissingItems() { return ConfigCore.flag(skipMissingItems); }
}
