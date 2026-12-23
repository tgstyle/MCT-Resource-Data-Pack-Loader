package mctmods.resourcedatapackloader.mixin.world.item.crafting;

import mctmods.resourcedatapackloader.common.recipes.FurnaceRecipes;
import mctmods.resourcedatapackloader.common.recipes.IRecipeFilter;
import mctmods.resourcedatapackloader.common.recipes.RecipeLoading;
import mctmods.resourcedatapackloader.common.recipes.RecipeRemainders;
import mctmods.resourcedatapackloader.common.recipes.RecipeSwaps;
import mctmods.resourcedatapackloader.common.stacks.ContentStacks;
import mctmods.resourcedatapackloader.common.util.TabItems;
import mctmods.resourcedatapackloader.mixin.integration.forge.IContextAwareReloadListener;

import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableMultimap;
import com.google.common.collect.Multimap;
import com.google.gson.JsonElement;
import com.google.gson.JsonParseException;
import com.llamalad7.mixinextras.sugar.Local;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.NonNullList;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.util.profiling.ProfilerFiller;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.CookingBookCategory;
import net.minecraft.world.item.crafting.CraftingInput;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.RecipeInput;
import net.minecraft.world.item.crafting.RecipeManager;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.item.crafting.SmeltingRecipe;
import net.minecraft.world.level.Level;
import net.neoforged.neoforge.common.conditions.ConditionalOps;
import net.neoforged.neoforge.common.conditions.ICondition;
import net.neoforged.neoforge.common.conditions.WithConditions;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(RecipeManager.class) public abstract class RecipeManagerMixin implements IRecipeFilter {
    @Shadow @Final private HolderLookup.Provider registries;
    @Shadow private Multimap<RecipeType<?>, RecipeHolder<?>> byType;
    @Shadow private Map<ResourceLocation, RecipeHolder<?>> byName;

    @Inject(method = "apply(Ljava/util/Map;Lnet/minecraft/server/packs/resources/ResourceManager;Lnet/minecraft/util/profiling/ProfilerFiller;)V", at = @At("HEAD")) private void rdpl$beforeRecipes(Map<ResourceLocation, JsonElement> object, ResourceManager resourceManager, ProfilerFiller profiler, CallbackInfo ci) {
        ConditionalOps<JsonElement> ops = ((IContextAwareReloadListener) this).rdpl$makeConditionalOps();
        TabItems.provide(registries);
        ContentStacks.provide(registries);
        RecipeLoading.begin(object, resourceManager, json -> ICondition.conditionsMatched(ops, json), (id, json) -> Recipe.CONDITIONAL_CODEC.parse(ops, json).getOrThrow(JsonParseException::new).map(WithConditions::carrier).orElse(null));
    }

    @Inject(method = "apply(Ljava/util/Map;Lnet/minecraft/server/packs/resources/ResourceManager;Lnet/minecraft/util/profiling/ProfilerFiller;)V", at = @At("RETURN")) private void rdpl$afterRecipes(Map<ResourceLocation, JsonElement> object, ResourceManager resourceManager, ProfilerFiller profiler, CallbackInfo ci) {
        rdpl$rebuild(false);
        RecipeLoading.attach(this);
    }

    @Override public void rdpl$filterLate() { rdpl$rebuild(true); }

    @Override public void rdpl$swapScripted() {
        Map<ResourceLocation, RecipeHolder<?>> swapped = RecipeSwaps.scripted(byName, registries);
        if (swapped == byName) { return; }
        ImmutableMultimap.Builder<RecipeType<?>, RecipeHolder<?>> kept = ImmutableMultimap.builder();
        for (RecipeHolder<?> holder : byType.values()) {
            RecipeHolder<?> next = swapped.getOrDefault(holder.id(), holder);
            kept.put(next.value().getType(), next);
        }
        byType = kept.build();
        byName = ImmutableMap.copyOf(swapped);
    }

    @Override public void rdpl$filterSkipped() {
        rdpl$rebuild(false);
        RecipeLoading.attach(this);
    }

    @Unique private void rdpl$rebuild(boolean late) {
        ImmutableMultimap.Builder<RecipeType<?>, RecipeHolder<?>> kept = ImmutableMultimap.builder();
        Map<ResourceLocation, RecipeHolder<?>> named = new LinkedHashMap<>();
        for (RecipeHolder<?> holder : byType.values()) {
            if (!byName.containsKey(holder.id())) {
                kept.put(holder.value().getType(), holder);
                continue;
            }
            ItemStack result = holder.value().getResultItem(registries);
            if (late ? RecipeLoading.late(holder.id(), holder.value(), result) : RecipeLoading.doomed(holder.id(), holder.value(), result)) { continue; }
            if (late) { RecipeLoading.remaindered(holder, result); }
            kept.put(holder.value().getType(), holder);
            named.put(holder.id(), holder);
        }
        if (late) {
            for (FurnaceRecipes.Addition addition : FurnaceRecipes.settle()) {
                if (named.containsKey(addition.id())) { continue; }
                RecipeHolder<SmeltingRecipe> holder = new RecipeHolder<>(addition.id(), new SmeltingRecipe("", CookingBookCategory.MISC, Ingredient.of(addition.input()), addition.output(), addition.output().getCount() * Math.min(addition.experience(), 1.0F), addition.time()));
                kept.put(RecipeType.SMELTING, holder);
                named.put(addition.id(), holder);
            }
        }
        byType = kept.build();
        byName = ImmutableMap.copyOf(named);
        if (!late) { RecipeLoading.finish(); }
    }

    @Inject(method = "getRemainingItemsFor(Lnet/minecraft/world/item/crafting/RecipeType;Lnet/minecraft/world/item/crafting/RecipeInput;Lnet/minecraft/world/level/Level;)Lnet/minecraft/core/NonNullList;", at = @At("RETURN")) private void rdpl$leaveReturns(RecipeType<?> recipeType, RecipeInput input, Level lvel, CallbackInfoReturnable<NonNullList<ItemStack>> cir, @Local Optional<RecipeHolder<?>> matched) {
        if (lvel.isClientSide || recipeType != RecipeType.CRAFTING || !(input instanceof CraftingInput crafting) || RecipeRemainders.noneMarked()) { return; }
        matched.ifPresent(holder -> RecipeRemainders.leaveReturns(holder.id(), crafting, cir.getReturnValue()));
    }
}
