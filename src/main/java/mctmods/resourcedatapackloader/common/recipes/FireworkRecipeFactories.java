package mctmods.resourcedatapackloader.common.recipes;

import mctmods.resourcedatapackloader.common.pack.definitions.items.FireworkDef;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonSyntaxException;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Nonnull;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.GsonHelper;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.CraftingBookCategory;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.ShapedRecipe;

public final class FireworkRecipeFactories {
    public static final Rocket ROCKET = new Rocket();
    public static final Star STAR = new Star();

    private FireworkRecipeFactories() {}

    public static final class Rocket implements RecipeSerializer<FireworkRocketRecipe> {
        @Override @Nonnull public FireworkRocketRecipe fromJson(@Nonnull ResourceLocation id, @Nonnull JsonObject json) {
            Ingredient paper = ingredient(json, "paper", Items.PAPER);
            Ingredient powder = ingredient(json, "powder", Items.GUNPOWDER);
            Ingredient star = ingredient(json, "star", Items.FIREWORK_STAR);
            ItemStack result = json.has("result") ? ShapedRecipe.itemStackFromJson(GsonHelper.getAsJsonObject(json, "result")) : new ItemStack(Items.FIREWORK_ROCKET, 3);
            int maxPowder = GsonHelper.getAsInt(json, "maxPowder", 3);
            if (maxPowder < 1 || maxPowder > 3) { throw new JsonSyntaxException("maxPowder must be 1 to 3"); }
            return new FireworkRocketRecipe(id, category(json), paper, powder, star, result, maxPowder);
        }

        @Override @Nonnull public FireworkRocketRecipe fromNetwork(@Nonnull ResourceLocation id, @Nonnull FriendlyByteBuf buffer) {
            CraftingBookCategory category = buffer.readEnum(CraftingBookCategory.class);
            Ingredient paper = Ingredient.fromNetwork(buffer);
            Ingredient powder = Ingredient.fromNetwork(buffer);
            Ingredient star = Ingredient.fromNetwork(buffer);
            ItemStack result = buffer.readItem();
            return new FireworkRocketRecipe(id, category, paper, powder, star, result, buffer.readVarInt());
        }

        @Override public void toNetwork(@Nonnull FriendlyByteBuf buffer, @Nonnull FireworkRocketRecipe recipe) {
            buffer.writeEnum(recipe.category());
            recipe.paper.toNetwork(buffer);
            recipe.powder.toNetwork(buffer);
            recipe.star.toNetwork(buffer);
            buffer.writeItem(recipe.result);
            buffer.writeVarInt(recipe.maxPowder);
        }
    }

    public static final class Star implements RecipeSerializer<FireworkStarRecipe> {
        @Override @Nonnull public FireworkStarRecipe fromJson(@Nonnull ResourceLocation id, @Nonnull JsonObject json) {
            Ingredient powder = ingredient(json, "powder", Items.GUNPOWDER);
            List<FireworkStarRecipe.Shape> shapes = json.has("shapes") ? shapes(json) : defaultShapes();
            Ingredient flicker = ingredient(json, "flicker", Items.GLOWSTONE_DUST);
            Ingredient trail = ingredient(json, "trail", Items.DIAMOND);
            ItemStack result = json.has("result") ? ShapedRecipe.itemStackFromJson(GsonHelper.getAsJsonObject(json, "result")) : new ItemStack(Items.FIREWORK_STAR);
            return new FireworkStarRecipe(id, category(json), powder, shapes, flicker, trail, result);
        }

        @Override @Nonnull public FireworkStarRecipe fromNetwork(@Nonnull ResourceLocation id, @Nonnull FriendlyByteBuf buffer) {
            CraftingBookCategory category = buffer.readEnum(CraftingBookCategory.class);
            Ingredient powder = Ingredient.fromNetwork(buffer);
            List<FireworkStarRecipe.Shape> shapes = new ArrayList<>();
            int count = buffer.readVarInt();
            for (int i = 0; i < count; i++) { shapes.add(new FireworkStarRecipe.Shape(Ingredient.fromNetwork(buffer), buffer.readUtf())); }
            Ingredient flicker = Ingredient.fromNetwork(buffer);
            Ingredient trail = Ingredient.fromNetwork(buffer);
            return new FireworkStarRecipe(id, category, powder, shapes, flicker, trail, buffer.readItem());
        }

        @Override public void toNetwork(@Nonnull FriendlyByteBuf buffer, @Nonnull FireworkStarRecipe recipe) {
            buffer.writeEnum(recipe.category());
            recipe.powder.toNetwork(buffer);
            buffer.writeVarInt(recipe.shapes.size());
            for (FireworkStarRecipe.Shape shape : recipe.shapes) {
                shape.ingredient.toNetwork(buffer);
                buffer.writeUtf(shape.name);
            }
            recipe.flicker.toNetwork(buffer);
            recipe.trail.toNetwork(buffer);
            buffer.writeItem(recipe.result);
        }
    }

    private static CraftingBookCategory category(JsonObject json) {
        return CraftingBookCategory.CODEC.byName(GsonHelper.getAsString(json, "category", null), CraftingBookCategory.MISC);
    }

    private static Ingredient ingredient(JsonObject json, String key, Item fallback) {
        return json.has(key) ? Ingredient.fromJson(json.get(key)) : Ingredient.of(fallback);
    }

    private static List<FireworkStarRecipe.Shape> shapes(JsonObject json) {
        List<FireworkStarRecipe.Shape> shapes = new ArrayList<>();
        for (JsonElement element : GsonHelper.getAsJsonArray(json, "shapes")) {
            JsonObject entry = GsonHelper.convertToJsonObject(element, "shapes entry");
            if (!entry.has("ingredient")) { throw new JsonSyntaxException("shapes entry needs an ingredient"); }
            String shape = GsonHelper.getAsString(entry, "shape");
            if (!FireworkDef.SHAPES.contains(shape)) { throw new JsonSyntaxException("unknown firework shape " + shape); }
            shapes.add(new FireworkStarRecipe.Shape(Ingredient.fromJson(entry.get("ingredient")), shape));
        }
        return shapes;
    }

    private static List<FireworkStarRecipe.Shape> defaultShapes() {
        List<FireworkStarRecipe.Shape> shapes = new ArrayList<>();
        shapes.add(new FireworkStarRecipe.Shape(Ingredient.of(Items.FIRE_CHARGE), FireworkDef.SHAPE_LARGE_BALL));
        shapes.add(new FireworkStarRecipe.Shape(Ingredient.of(Items.GOLD_NUGGET), FireworkDef.SHAPE_STAR));
        shapes.add(new FireworkStarRecipe.Shape(Ingredient.of(Items.SKELETON_SKULL, Items.WITHER_SKELETON_SKULL, Items.CREEPER_HEAD, Items.PLAYER_HEAD, Items.DRAGON_HEAD, Items.ZOMBIE_HEAD, Items.PIGLIN_HEAD), FireworkDef.SHAPE_CREEPER));
        shapes.add(new FireworkStarRecipe.Shape(Ingredient.of(Items.FEATHER), FireworkDef.SHAPE_BURST));
        return shapes;
    }
}
