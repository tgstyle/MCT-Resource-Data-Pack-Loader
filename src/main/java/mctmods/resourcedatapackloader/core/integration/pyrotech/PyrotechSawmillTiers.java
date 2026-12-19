package mctmods.resourcedatapackloader.core.integration.pyrotech;

import mctmods.resourcedatapackloader.common.recipes.bridge.BridgeInherit;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.Ingredient;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.oredict.OreDictionary;
import net.minecraftforge.registries.IForgeRegistryEntry;

public final class PyrotechSawmillTiers implements BridgeInherit.NativeStep {
    public static final String STONE = "pyrotech_stone_sawmill_tiers";
    public static final String BRICK = "pyrotech_brick_sawmill_tiers";
    private static final String MACHINE = "com.codetaylor.mc.pyrotech.modules.tech.machine.ModuleTechMachine$";
    private static final String RECIPE = "com.codetaylor.mc.pyrotech.modules.tech.machine.recipe.";
    private static final String TIER = "_tier_";
    private final String registryField;
    private final String recipeClass;
    private final boolean tripleOfDoubled;

    private PyrotechSawmillTiers(String registryField, String recipeClass, boolean tripleOfDoubled) {
        this.registryField = registryField;
        this.recipeClass = recipeClass;
        this.tripleOfDoubled = tripleOfDoubled;
    }

    public static PyrotechSawmillTiers stone() { return new PyrotechSawmillTiers("STONE_SAWMILL_RECIPES", "StoneSawmillRecipe", true); }

    public static PyrotechSawmillTiers brick() { return new PyrotechSawmillTiers("BRICK_SAWMILL_RECIPES", "BrickSawmillRecipe", false); }

    @Override public List<Object> register(Object added, List<Object> previous) throws ReflectiveOperationException {
        Object registry = AdapterReflect.field(AdapterReflect.type(MACHINE + "Registries"), registryField);
        ResourceLocation name = ((IForgeRegistryEntry<?>) added).getRegistryName();
        if (registry == null || name == null) {
            ContentLog.LOGGER.debug("Pyrotech sawmill tiers skipped, the machine module has no {} registry", registryField);
            return Collections.emptyList();
        }
        ItemStack output = (ItemStack) Objects.requireNonNull(AdapterReflect.call(added, "getOutput"));
        Object input = AdapterReflect.call(added, "getInput");
        int time = (Integer) AdapterReflect.call(added, "getTimeTicks");
        int chips = (Integer) AdapterReflect.call(added, "getWoodChips");
        ItemStack doubled = scaled(output, 2);
        ItemStack tripled = scaled(tripleOfDoubled ? doubled : output, 3);
        List<Object> made = new ArrayList<>();
        made.add(make(registry, name, 1, doubled, input, (int) (1.5 * time), chips / 2, blade("FLINT_MILL_BLADE", "BONE_MILL_BLADE")));
        made.add(make(registry, name, 2, doubled, input, (int) (0.5 * time), chips / 4, blade("IRON_MILL_BLADE")));
        made.add(make(registry, name, 3, tripled, input, (int) (1.5 * time), chips / 4, blade("DIAMOND_MILL_BLADE")));
        return made;
    }

    private Object make(Object registry, ResourceLocation name, int tier, ItemStack output, Object input, int time, int chips, Ingredient blade) throws ReflectiveOperationException {
        Object recipe = AdapterReflect.create(AdapterReflect.type(RECIPE + recipeClass), output.copy(), input, time, blade, chips);
        AdapterReflect.call(recipe, "setRegistryName", new ResourceLocation(name.getNamespace(), name.getPath() + TIER + tier));
        AdapterReflect.call(registry, "register", recipe);
        return recipe;
    }

    private static ItemStack scaled(ItemStack stack, int factor) {
        ItemStack copy = stack.copy();
        copy.setCount(Math.min(copy.getMaxStackSize(), copy.getCount() * factor));
        return copy;
    }

    private static Ingredient blade(String... fields) throws ReflectiveOperationException {
        ItemStack[] stacks = new ItemStack[fields.length];
        for (int i = 0; i < fields.length; i++) {
            Item item = (Item) Objects.requireNonNull(AdapterReflect.field(AdapterReflect.type(MACHINE + "Items"), fields[i]));
            stacks[i] = new ItemStack(item, 1, OreDictionary.WILDCARD_VALUE);
        }
        return Ingredient.fromStacks(stacks);
    }
}
