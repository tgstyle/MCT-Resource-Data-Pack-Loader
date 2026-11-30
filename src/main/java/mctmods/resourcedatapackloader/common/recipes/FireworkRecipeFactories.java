package mctmods.resourcedatapackloader.common.recipes;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonSyntaxException;
import java.util.ArrayList;
import java.util.List;
import mctmods.resourcedatapackloader.common.pack.definitions.items.FireworkDef;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.Ingredient;
import net.minecraft.item.crafting.IRecipe;
import net.minecraft.util.JsonUtils;
import net.minecraftforge.common.crafting.CraftingHelper;
import net.minecraftforge.common.crafting.IRecipeFactory;
import net.minecraftforge.common.crafting.JsonContext;

public final class FireworkRecipeFactories {
    private FireworkRecipeFactories() {}

    public static final class Rocket implements IRecipeFactory {
        @Override
        public IRecipe parse(JsonContext context, JsonObject json) {
            Ingredient paper = ingredient(json, "paper", Items.PAPER, context);
            Ingredient powder = ingredient(json, "powder", Items.GUNPOWDER, context);
            Ingredient star = ingredient(json, "star", Items.FIREWORK_CHARGE, context);
            ItemStack result = json.has("result") ? CraftingHelper.getItemStack(JsonUtils.getJsonObject(json, "result"), context) : new ItemStack(Items.FIREWORKS, 3);
            int maxPowder = JsonUtils.getInt(json, "maxPowder", 3);
            if (maxPowder < 1 || maxPowder > 3) { throw new JsonSyntaxException("maxPowder must be 1 to 3"); }
            return new FireworkRocketRecipe(paper, powder, star, result, maxPowder);
        }
    }

    public static final class Star implements IRecipeFactory {
        @Override
        public IRecipe parse(JsonContext context, JsonObject json) {
            Ingredient powder = ingredient(json, "powder", Items.GUNPOWDER, context);
            List<FireworkStarRecipe.Shape> shapes = json.has("shapes") ? shapes(json, context) : defaultShapes();
            Ingredient flicker = ingredient(json, "flicker", Items.GLOWSTONE_DUST, context);
            Ingredient trail = ingredient(json, "trail", Items.DIAMOND, context);
            ItemStack result = json.has("result") ? CraftingHelper.getItemStack(JsonUtils.getJsonObject(json, "result"), context) : new ItemStack(Items.FIREWORK_CHARGE);
            return new FireworkStarRecipe(powder, shapes, flicker, trail, result);
        }
    }

    private static Ingredient ingredient(JsonObject json, String key, Item fallback, JsonContext context) {
        return json.has(key) ? CraftingHelper.getIngredient(json.get(key), context) : Ingredient.fromItem(fallback);
    }

    private static List<FireworkStarRecipe.Shape> shapes(JsonObject json, JsonContext context) {
        List<FireworkStarRecipe.Shape> shapes = new ArrayList<>();
        for (JsonElement element : JsonUtils.getJsonArray(json, "shapes")) {
            JsonObject entry = JsonUtils.getJsonObject(element, "shapes entry");
            if (!entry.has("ingredient")) { throw new JsonSyntaxException("shapes entry needs an ingredient"); }
            String shape = JsonUtils.getString(entry, "shape");
            if (!FireworkDef.SHAPES.contains(shape)) { throw new JsonSyntaxException("unknown firework shape " + shape); }
            shapes.add(new FireworkStarRecipe.Shape(CraftingHelper.getIngredient(entry.get("ingredient"), context), shape));
        }
        return shapes;
    }

    private static List<FireworkStarRecipe.Shape> defaultShapes() {
        List<FireworkStarRecipe.Shape> shapes = new ArrayList<>();
        shapes.add(new FireworkStarRecipe.Shape(Ingredient.fromItem(Items.FIRE_CHARGE), FireworkDef.SHAPE_LARGE_BALL));
        shapes.add(new FireworkStarRecipe.Shape(Ingredient.fromItem(Items.GOLD_NUGGET), FireworkDef.SHAPE_STAR));
        shapes.add(new FireworkStarRecipe.Shape(Ingredient.fromItem(Items.SKULL), FireworkDef.SHAPE_CREEPER));
        shapes.add(new FireworkStarRecipe.Shape(Ingredient.fromItem(Items.FEATHER), FireworkDef.SHAPE_BURST));
        return shapes;
    }
}
