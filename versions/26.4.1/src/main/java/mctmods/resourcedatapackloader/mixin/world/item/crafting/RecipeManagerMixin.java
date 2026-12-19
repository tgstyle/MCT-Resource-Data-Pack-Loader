package mctmods.resourcedatapackloader.mixin.world.item.crafting;

import mctmods.resourcedatapackloader.common.recipes.BrewingRecipes;
import mctmods.resourcedatapackloader.common.recipes.CraftRules;
import mctmods.resourcedatapackloader.common.recipes.FurnaceRecipes;
import mctmods.resourcedatapackloader.common.recipes.IRecipeFilter;
import mctmods.resourcedatapackloader.common.recipes.IRecipeRegistries;
import mctmods.resourcedatapackloader.common.recipes.RecipeLoading;
import mctmods.resourcedatapackloader.common.recipes.RecipeRemainders;
import mctmods.resourcedatapackloader.common.recipes.RecipeSwaps;
import mctmods.resourcedatapackloader.common.recipes.RecipeTransfer;
import mctmods.resourcedatapackloader.common.util.TabItems;
import mctmods.resourcedatapackloader.common.weights.WeightStacks;
import mctmods.resourcedatapackloader.core.util.LineCompat;

import com.mojang.serialization.JsonOps;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.RegistryAccess;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.context.ContextMap;
import net.minecraft.world.flag.FeatureFlagSet;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.AbstractCookingRecipe;
import net.minecraft.world.item.crafting.CookingBookCategory;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.RecipeManager;
import net.minecraft.world.item.crafting.RecipeMap;
import net.minecraft.world.item.crafting.SmeltingRecipe;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(RecipeManager.class) public abstract class RecipeManagerMixin implements IRecipeFilter, IRecipeRegistries {
    @Unique private static final int rdpl$COOKING_TIME = 200;
    @Shadow @Final @Mutable private RecipeMap recipes;
    @Shadow @Final @Mutable private Collection<RecipeHolder<?>> learnableRecipes;
    @Unique private RegistryAccess rdpl$registries;

    @Inject(method = "<init>", at = @At("RETURN")) private void rdpl$afterRecipes(HolderLookup.Provider registries, CallbackInfo ci) { TabItems.provide(registries); WeightStacks.recipeFloors(recipes); RecipeLoading.attach(this); }

    @Inject(method = "finalizeRecipeLoading(Lnet/minecraft/world/flag/FeatureFlagSet;)V", at = @At("HEAD")) private void rdpl$beforeFinalize(FeatureFlagSet enabledFlags, CallbackInfo ci) { if (rdpl$registries != null) { RecipeLoading.componentsBound(this); } }

    @Override public void rdpl$registries(RegistryAccess registries) { rdpl$registries = registries; }

    @Override public void rdpl$filter(boolean late) {
        RecipeRemainders.begin();
        RecipeTransfer.begin();
        CraftRules.begin();
        ContextMap context = LineCompat.displayContext(rdpl$registries);
        List<RecipeHolder<?>> kept = new ArrayList<>();
        Set<Identifier> named = new HashSet<>();
        List<RecipeHolder<?>> candidates = new ArrayList<>(recipes.values());
        if (!late) { candidates = BrewingRecipes.build(RecipeSwaps.scripted(candidates, rdpl$registries.createSerializationContext(JsonOps.INSTANCE), Recipe.DIRECT_CODEC)); }
        for (RecipeHolder<?> holder : candidates) {
            Identifier id = holder.id().identifier();
            ItemStack result = RecipeLoading.result(holder.value(), context, rdpl$registries);
            if (late ? RecipeLoading.late(id, holder.value(), result) : RecipeLoading.doomed(id, holder.value(), result)) { continue; }
            RecipeRemainders.mark(holder, result);
            kept.add(CraftRules.wrap(RecipeTransfer.wrap(holder, result), result));
            named.add(id);
        }
        if (late) {
            for (FurnaceRecipes.Addition addition : FurnaceRecipes.settle()) {
                if (!named.add(addition.id())) { continue; }
                SmeltingRecipe smelting = new SmeltingRecipe(new Recipe.CommonInfo(true), new AbstractCookingRecipe.CookingBookInfo(CookingBookCategory.MISC, ""), Ingredient.of(addition.input()), addition.output(), addition.output().count() * Math.min(addition.experience(), 1.0F), rdpl$COOKING_TIME);
                kept.add(new RecipeHolder<>(ResourceKey.create(Registries.RECIPE, addition.id()), smelting));
            }
        }
        recipes = RecipeMap.createClient(kept);
        learnableRecipes = kept.stream().filter(holder -> !holder.value().isSpecial()).toList();
        if (!late) { RecipeLoading.finish(); }
    }
}
