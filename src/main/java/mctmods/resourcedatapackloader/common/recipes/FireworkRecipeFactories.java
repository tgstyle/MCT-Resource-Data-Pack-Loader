package mctmods.resourcedatapackloader.common.recipes;

import mctmods.resourcedatapackloader.common.pack.definitions.items.FireworkDef;

import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Nonnull;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.CraftingBookCategory;
import net.minecraft.world.item.crafting.CraftingRecipe;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeSerializer;

public final class FireworkRecipeFactories {
    public static final Rocket ROCKET = new Rocket();
    public static final Star STAR = new Star();

    private FireworkRecipeFactories() {}

    public static final class Rocket implements RecipeSerializer<FireworkRocketRecipe> {
        private static final MapCodec<FireworkRocketRecipe> CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
            category().forGetter(CraftingRecipe::category),
            ingredient("paper", Items.PAPER).forGetter(recipe -> recipe.paper),
            ingredient("powder", Items.GUNPOWDER).forGetter(recipe -> recipe.powder),
            ingredient("star", Items.FIREWORK_STAR).forGetter(recipe -> recipe.star),
            ItemStack.STRICT_CODEC.optionalFieldOf("result", new ItemStack(Items.FIREWORK_ROCKET, 3)).forGetter(recipe -> recipe.result),
            Codec.intRange(1, 3).optionalFieldOf("maxPowder", 3).forGetter(recipe -> recipe.maxPowder)
        ).apply(instance, FireworkRocketRecipe::new));
        private static final StreamCodec<RegistryFriendlyByteBuf, FireworkRocketRecipe> STREAM_CODEC = StreamCodec.of(Rocket::toNetwork, Rocket::fromNetwork);

        @Override @Nonnull public MapCodec<FireworkRocketRecipe> codec() { return CODEC; }

        @Override @Nonnull public StreamCodec<RegistryFriendlyByteBuf, FireworkRocketRecipe> streamCodec() { return STREAM_CODEC; }

        private static FireworkRocketRecipe fromNetwork(RegistryFriendlyByteBuf buffer) {
            CraftingBookCategory category = CraftingBookCategory.STREAM_CODEC.decode(buffer);
            Ingredient paper = Ingredient.CONTENTS_STREAM_CODEC.decode(buffer);
            Ingredient powder = Ingredient.CONTENTS_STREAM_CODEC.decode(buffer);
            Ingredient star = Ingredient.CONTENTS_STREAM_CODEC.decode(buffer);
            ItemStack result = ItemStack.STREAM_CODEC.decode(buffer);
            return new FireworkRocketRecipe(category, paper, powder, star, result, buffer.readVarInt());
        }

        private static void toNetwork(RegistryFriendlyByteBuf buffer, FireworkRocketRecipe recipe) {
            CraftingBookCategory.STREAM_CODEC.encode(buffer, recipe.category());
            Ingredient.CONTENTS_STREAM_CODEC.encode(buffer, recipe.paper);
            Ingredient.CONTENTS_STREAM_CODEC.encode(buffer, recipe.powder);
            Ingredient.CONTENTS_STREAM_CODEC.encode(buffer, recipe.star);
            ItemStack.STREAM_CODEC.encode(buffer, recipe.result);
            buffer.writeVarInt(recipe.maxPowder);
        }
    }

    public static final class Star implements RecipeSerializer<FireworkStarRecipe> {
        private static final Codec<FireworkStarRecipe.Shape> SHAPE_CODEC = RecordCodecBuilder.create(instance -> instance.group(
            Ingredient.CODEC.fieldOf("ingredient").forGetter(shape -> shape.ingredient),
            Codec.STRING.validate(Star::checkShape).fieldOf("shape").forGetter(shape -> shape.name)
        ).apply(instance, FireworkStarRecipe.Shape::new));
        private static final MapCodec<FireworkStarRecipe> CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
            category().forGetter(CraftingRecipe::category),
            ingredient("powder", Items.GUNPOWDER).forGetter(recipe -> recipe.powder),
            SHAPE_CODEC.listOf().optionalFieldOf("shapes", defaultShapes()).forGetter(recipe -> recipe.shapes),
            ingredient("flicker", Items.GLOWSTONE_DUST).forGetter(recipe -> recipe.flicker),
            ingredient("trail", Items.DIAMOND).forGetter(recipe -> recipe.trail),
            ItemStack.STRICT_CODEC.optionalFieldOf("result", new ItemStack(Items.FIREWORK_STAR)).forGetter(recipe -> recipe.result)
        ).apply(instance, FireworkStarRecipe::new));
        private static final StreamCodec<RegistryFriendlyByteBuf, FireworkStarRecipe> STREAM_CODEC = StreamCodec.of(Star::toNetwork, Star::fromNetwork);

        @Override @Nonnull public MapCodec<FireworkStarRecipe> codec() { return CODEC; }

        @Override @Nonnull public StreamCodec<RegistryFriendlyByteBuf, FireworkStarRecipe> streamCodec() { return STREAM_CODEC; }

        private static DataResult<String> checkShape(String shape) {
            return FireworkDef.SHAPES.contains(shape) ? DataResult.success(shape) : DataResult.error(() -> "unknown firework shape " + shape);
        }

        private static FireworkStarRecipe fromNetwork(RegistryFriendlyByteBuf buffer) {
            CraftingBookCategory category = CraftingBookCategory.STREAM_CODEC.decode(buffer);
            Ingredient powder = Ingredient.CONTENTS_STREAM_CODEC.decode(buffer);
            List<FireworkStarRecipe.Shape> shapes = new ArrayList<>();
            int count = buffer.readVarInt();
            for (int i = 0; i < count; i++) { shapes.add(new FireworkStarRecipe.Shape(Ingredient.CONTENTS_STREAM_CODEC.decode(buffer), buffer.readUtf())); }
            Ingredient flicker = Ingredient.CONTENTS_STREAM_CODEC.decode(buffer);
            Ingredient trail = Ingredient.CONTENTS_STREAM_CODEC.decode(buffer);
            return new FireworkStarRecipe(category, powder, shapes, flicker, trail, ItemStack.STREAM_CODEC.decode(buffer));
        }

        private static void toNetwork(RegistryFriendlyByteBuf buffer, FireworkStarRecipe recipe) {
            CraftingBookCategory.STREAM_CODEC.encode(buffer, recipe.category());
            Ingredient.CONTENTS_STREAM_CODEC.encode(buffer, recipe.powder);
            buffer.writeVarInt(recipe.shapes.size());
            for (FireworkStarRecipe.Shape shape : recipe.shapes) {
                Ingredient.CONTENTS_STREAM_CODEC.encode(buffer, shape.ingredient);
                buffer.writeUtf(shape.name);
            }
            Ingredient.CONTENTS_STREAM_CODEC.encode(buffer, recipe.flicker);
            Ingredient.CONTENTS_STREAM_CODEC.encode(buffer, recipe.trail);
            ItemStack.STREAM_CODEC.encode(buffer, recipe.result);
        }
    }

    private static MapCodec<CraftingBookCategory> category() {
        return Codec.STRING.xmap(FireworkRecipeFactories::categoryByName, CraftingBookCategory::getSerializedName).optionalFieldOf("category", CraftingBookCategory.MISC);
    }

    private static CraftingBookCategory categoryByName(String name) {
        for (CraftingBookCategory category : CraftingBookCategory.values()) {
            if (category.getSerializedName().equals(name)) { return category; }
        }
        return CraftingBookCategory.MISC;
    }

    private static MapCodec<Ingredient> ingredient(String key, Item fallback) {
        return Ingredient.CODEC.optionalFieldOf(key, Ingredient.of(fallback));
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
