package mctmods.resourcedatapackloader.common.recipes.bridge;

import mctmods.resourcedatapackloader.ResourceDataPackLoader;
import mctmods.resourcedatapackloader.common.recipes.RecipeSelector;
import mctmods.resourcedatapackloader.common.util.ItemSelection;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.BiConsumer;
import java.util.function.Predicate;
import javax.annotation.Nullable;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityList;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.Ingredient;
import net.minecraft.item.crafting.ShapelessRecipes;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.common.crafting.IShapedRecipe;
import net.minecraftforge.fluids.Fluid;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.oredict.OreDictionary;
import net.minecraftforge.oredict.ShapelessOreRecipe;

public final class BridgeMatch {
    private static final String GAS_STACK = "mekanism.api.gas.GasStack";
    private static final String GAS_TYPE = "mekanism.api.gas.Gas";
    private static final String EXACT = "exact";
    private static final String INGREDIENT_STACK = "blusunrize.immersiveengineering.api.crafting.IngredientStack";
    private static final String GAS_PREFIX = "gas:";
    private static final String INPUT = "input";
    private static final String OUTPUT = "output";
    private static final String SHAPE = "shape";
    private static final String VALUE_PREFIX = "value:";
    private static final String ARMOR_PLUS_SHAPELESS = "com.sofodev.armorplus.api.crafting.base.BaseShapelessOreRecipe";
    private static final List<String> REMOVE_KEYS = Collections.unmodifiableList(Arrays.asList(INPUT, OUTPUT, SHAPE, EXACT));
    private static final Object ABSENT = new Object();
    private static final Map<String, Object> MEMBERS = new ConcurrentHashMap<>();
    private static final Set<String> TOLD = new HashSet<>();

    private BridgeMatch() {}

    public static List<Object> leaves(RecipeBridge bridge, Object entry, List<String> paths) {
        List<Object> found = new ArrayList<>();
        eachLeaf(bridge, entry, paths, sideOf(bridge, paths), (path, value) -> found.add(value));
        return found;
    }

    public static List<BridgePath.Slot> slots(Object entry, List<String> paths) {
        List<BridgePath.Slot> found = new ArrayList<>();
        for (String path : paths) { found.addAll(BridgePath.slots(entry, path)); }
        return found;
    }

    public static boolean matches(RecipeBridge bridge, Object entry, RecipeSelector selector) {
        Candidates in = candidates(bridge, entry, INPUT);
        Candidates out = candidates(bridge, entry, OUTPUT);
        return selector.selectsEntry(bridge.id(), in.stacks, in.names, out.stacks, out.names);
    }

    public static boolean uses(RecipeBridge bridge, Object entry, Predicate<ItemStack> doomed) {
        for (Candidates out : slots(bridge, entry, OUTPUT)) {
            if (out.stacks.stream().anyMatch(doomed)) { return true; }
        }
        for (Candidates in : slots(bridge, entry, INPUT)) {
            if (!in.stacks.isEmpty() && in.stacks.stream().allMatch(doomed)) { return true; }
        }
        return false;
    }

    public static boolean matches(RecipeBridge bridge, Object entry, Remove remove) {
        if (remove.shaped != null && !shapeMatches(bridge, entry, remove.shaped)) { return false; }
        if (remove.input != null && !remove.input.hits(bridge, entry, INPUT)) { return false; }
        return remove.output == null || remove.output.hits(bridge, entry, OUTPUT);
    }

    private static List<Candidates> slots(RecipeBridge bridge, Object entry, String side) {
        List<Object> atoms = new ArrayList<>();
        BridgeAdapters.BridgeAdapter handler = bridge.handler();
        if (handler != null) {
            for (Object leaf : INPUT.equals(side) ? handler.inputs(entry) : handler.outputs(entry)) { atoms(leaf, atoms); }
        }
        else {
            eachLeaf(bridge, entry, pathsOf(bridge, side), side, (path, value) -> atoms(value, atoms));
            if (INPUT.equals(side)) { atoms.addAll(BridgeRoles.tokens(bridge, entry)); }
        }
        List<Candidates> slots = new ArrayList<>();
        for (Object atom : atoms) {
            Candidates slot = new Candidates();
            collect(bridge, side, atom, slot);
            if (!slot.isEmpty()) { slots.add(slot); }
        }
        return slots;
    }

    private static void atoms(@Nullable Object value, List<Object> into) {
        if (value == null) { return; }
        if (value instanceof Collection) {
            for (Object each : (Collection<?>) value) { atoms(each, into); }
        }
        else if (value.getClass().isArray() && !value.getClass().getComponentType().isPrimitive()) {
            for (Object each : (Object[]) value) { atoms(each, into); }
        }
        else { into.add(value); }
    }

    private static boolean shapeMatches(RecipeBridge bridge, Object entry, boolean wantShaped) {
        Boolean shaped = shapeOf(entry);
        if (shaped == null) {
            ContentLog.LOGGER.errorOnce("Recipe bridge {}: the remove shape key cannot tell shaped from shapeless on this bridge's entries, so it removes nothing", bridge.id());
            return false;
        }
        return shaped == wantShaped;
    }

    @Nullable private static Boolean shapeOf(Object entry) {
        Object method = member(entry.getClass(), "isShapedRecipe", true);
        if (method instanceof Method && ((Method) method).getReturnType() == boolean.class) {
            try { return (Boolean) ((Method) method).invoke(entry); }
            catch (ReflectiveOperationException | RuntimeException ex) { return null; }
        }
        if (entry instanceof IShapedRecipe) { return Boolean.TRUE; }
        if (entry instanceof ShapelessRecipes || entry instanceof ShapelessOreRecipe) { return Boolean.FALSE; }
        for (Class<?> type = entry.getClass(); type != null; type = type.getSuperclass()) {
            if (ARMOR_PLUS_SHAPELESS.equals(type.getName())) { return Boolean.FALSE; }
        }
        return null;
    }

    private static String sideOf(RecipeBridge bridge, List<String> paths) {
        RecipeBridge.ListSpec list = bridge.list();
        return list != null && paths == list.output() ? OUTPUT : INPUT;
    }

    private static List<String> pathsOf(RecipeBridge bridge, String side) {
        RecipeBridge.ListSpec list = bridge.list();
        if (list == null) { return Collections.emptyList(); }
        return INPUT.equals(side) ? list.input() : list.output();
    }

    private static Candidates candidates(RecipeBridge bridge, Object entry, String side) {
        Candidates found = new Candidates();
        BridgeAdapters.BridgeAdapter handler = bridge.handler();
        if (handler != null) {
            for (Object leaf : INPUT.equals(side) ? handler.inputs(entry) : handler.outputs(entry)) { collect(bridge, side, leaf, found); }
            return found;
        }
        eachLeaf(bridge, entry, pathsOf(bridge, side), side, (path, value) -> collect(bridge, path, value, found));
        if (INPUT.equals(side)) {
            for (String token : BridgeRoles.tokens(bridge, entry)) { found.ores.add(token.toLowerCase(Locale.ROOT)); }
        }
        return found;
    }

    private static void eachLeaf(RecipeBridge bridge, Object entry, List<String> paths, String side, BiConsumer<String, Object> sink) {
        RecipeBridge.ListSpec list = bridge.list();
        if (list != null && list.lacks(entry)) { return; }
        BridgeStore store = list != null && list.keyed() ? RecipeBridges.storeOf(bridge.id()) : null;
        for (String path : paths) {
            boolean fromValue = store != null && path.startsWith(VALUE_PREFIX);
            Object root = fromValue ? store.valueOf(entry) : entry;
            if (root == null) { continue; }
            Object value = BridgePath.walk(root, fromValue ? path.substring(VALUE_PREFIX.length()) : path);
            if (value == null) { continue; }
            if (value == BridgePath.MISSING) {
                String key = bridge.id() + '#' + side;
                boolean first;
                synchronized (TOLD) { first = TOLD.add(key); }
                if (first) { ContentLog.LOGGER.error("Recipe bridge {}: {} path {} does not resolve on {}, so the selector cannot read it", bridge.id(), side, path, root.getClass().getName()); }
                continue;
            }
            sink.accept(path, value);
        }
    }

    private static void collect(RecipeBridge bridge, String path, @Nullable Object value, Candidates into) {
        if (value == null) { return; }
        if (value instanceof ItemStack) {
            if (!((ItemStack) value).isEmpty()) { into.stacks.add((ItemStack) value); }
        }
        else if (value instanceof Item) { into.stacks.add(new ItemStack((Item) value)); }
        else if (value instanceof String) { into.ore((String) value); }
        else if (value instanceof FluidStack) { fluid(((FluidStack) value).getFluid(), into); }
        else if (value instanceof Fluid) { fluid((Fluid) value, into); }
        else if (value instanceof Enum) { into.names.add(((Enum<?>) value).name()); }
        else if (value instanceof IBlockState) { block((IBlockState) value, into); }
        else if (value instanceof Block) { block(((Block) value).getDefaultState(), into); }
        else if (value instanceof Ingredient) { collect(bridge, path, ((Ingredient) value).getMatchingStacks(), into); }
        else if (value instanceof Collection) {
            for (Object each : (Collection<?>) value) { collect(bridge, path, each, into); }
        }
        else if (value.getClass().isArray()) {
            int length = Array.getLength(value);
            for (int i = 0; i < length; i++) { collect(bridge, path, Array.get(value, i), into); }
        }
        else if (value instanceof Map.Entry) { collect(bridge, path, ((Map.Entry<?, ?>) value).getKey(), into); }
        else if (value instanceof Class && Entity.class.isAssignableFrom((Class<?>) value)) { entityClass(((Class<?>) value).asSubclass(Entity.class), into); }
        else if (GAS_STACK.equals(value.getClass().getName()) || gasClass(value.getClass()) != null) { gas(bridge, path, value, into); }
        else if (INGREDIENT_STACK.equals(value.getClass().getName())) { ingredient(bridge, path, value, into); }
        else { unreadable(bridge, path, value); }
    }

    private static void fluid(@Nullable Fluid fluid, Candidates into) {
        if (fluid != null) { into.names.add(fluid.getName()); }
    }

    private static void entityClass(Class<? extends Entity> type, Candidates into) {
        ResourceLocation key = EntityList.getKey(type);
        String name = key == null ? type.getName() : key.toString();
        into.names.add(name);
        into.ores.add(name.toLowerCase(Locale.ROOT));
    }

    private static void block(IBlockState state, Candidates into) {
        Block block = state.getBlock();
        Item item = Item.getItemFromBlock(block);
        if (item != Items.AIR) {
            into.stacks.add(new ItemStack(item, 1, block.damageDropped(state)));
            return;
        }
        fluid(FluidRegistry.lookupFluidForBlock(block), into);
    }

    private static void gas(RecipeBridge bridge, String path, Object stack, Candidates into) {
        Object name = gasName(stack);
        if (name instanceof String) {
            into.names.add(GAS_PREFIX + name);
            into.ores.add(((String) name).toLowerCase(Locale.ROOT));
        }
        else { unreadable(bridge, path, stack); }
    }

    @Nullable private static Class<?> gasClass(Class<?> type) {
        for (Class<?> each = type; each != null; each = each.getSuperclass()) {
            if (GAS_TYPE.equals(each.getName())) { return each; }
        }
        return null;
    }

    @Nullable private static Object gasName(Object value) {
        try {
            MethodHandles.Lookup lookup = MethodHandles.publicLookup();
            Class<?> gasType = gasClass(value.getClass());
            Object gas = value;
            if (gasType == null) {
                gasType = Class.forName(GAS_TYPE, false, value.getClass().getClassLoader());
                gas = lookup.findVirtual(value.getClass(), "getGas", MethodType.methodType(gasType)).invoke(value);
            }
            if (gas == null) { return null; }
            return lookup.findVirtual(gasType, "getName", MethodType.methodType(String.class)).invoke(gas);
        }
        catch (Throwable ex) { return null; }
    }

    private static void ingredient(RecipeBridge bridge, String path, Object stack, Candidates into) {
        Object stacks = sizedStacks(stack);
        Object fluid = read(stack, "fluid");
        Object ore = read(stack, "oreName");
        if (stacks == null && fluid == ABSENT && ore == ABSENT) {
            unreadable(bridge, path, stack);
            return;
        }
        collect(bridge, path, stacks, into);
        if (fluid != ABSENT) { collect(bridge, path, fluid, into); }
        if (ore != ABSENT) { collect(bridge, path, ore, into); }
    }

    private static void unreadable(RecipeBridge bridge, String path, Object value) { ContentLog.LOGGER.errorOnce("Recipe bridge {}: cannot read {} at {}, so it is never matched", bridge.id(), value.getClass().getName(), path); }

    @Nullable private static Object sizedStacks(Object target) {
        Object method = member(target.getClass(), "getSizedStackList", true);
        if (!(method instanceof Method)) { return null; }
        try { return ((Method) method).invoke(target); }
        catch (ReflectiveOperationException | RuntimeException ex) { return null; }
    }

    @Nullable private static Object read(Object target, String name) {
        Object field = member(target.getClass(), name, false);
        if (!(field instanceof Field)) { return ABSENT; }
        try { return ((Field) field).get(target); }
        catch (ReflectiveOperationException | RuntimeException ex) { return ABSENT; }
    }

    private static Object member(Class<?> type, String name, boolean method) {
        String key = type.getName() + (method ? "()" : "#") + name;
        Object hit = MEMBERS.get(key);
        if (hit == null) {
            hit = lookup(type, name, method);
            MEMBERS.put(key, hit);
        }
        return hit;
    }

    private static Object lookup(Class<?> type, String name, boolean method) {
        try { return method ? type.getMethod(name) : type.getField(name); }
        catch (NoSuchMethodException | NoSuchFieldException | RuntimeException | LinkageError ex) { return ABSENT; }
    }

    private static final class Candidates {
        private final List<ItemStack> stacks = new ArrayList<>();
        private final List<String> names = new ArrayList<>();
        private final Set<String> ores = new LinkedHashSet<>();

        private boolean isEmpty() { return stacks.isEmpty() && names.isEmpty() && ores.isEmpty(); }

        private void ore(String name) {
            ores.add(name.toLowerCase(Locale.ROOT));
            if (OreDictionary.doesOreNameExist(name)) { stacks.addAll(OreDictionary.getOres(name, false)); }
        }
    }

    public static final class Remove {
        @Nullable private final Side input;
        @Nullable private final Side output;
        @Nullable private final Boolean shaped;

        private Remove(@Nullable Side input, @Nullable Side output, @Nullable Boolean shaped) {
            this.input = input;
            this.output = output;
            this.shaped = shaped;
        }

        @Nullable public static Remove read(JsonObject remove, String where) { return read(remove, where, Collections.emptyList()); }

        @Nullable public static Remove read(JsonObject remove, String where, List<String> extra) {
            List<String> known = new ArrayList<>(REMOVE_KEYS);
            known.addAll(extra);
            Json.unknownKeys(remove, where, known);
            Side input = side(remove, INPUT, where);
            Side output = side(remove, OUTPUT, where);
            Boolean shaped = shape(remove, where);
            if (input == null && output == null && shaped == null && Json.present(remove, extra).isEmpty()) {
                ContentLog.LOGGER.error("{} has a remove object with no usable input, output or shape, ignoring it", where);
                return null;
            }
            return new Remove(input, output, shaped);
        }

        @Nullable private static Boolean shape(JsonObject remove, String where) {
            JsonElement element = remove.get(SHAPE);
            if (element == null) { return null; }
            String text = Json.text(element);
            if (text != null && "shaped".equalsIgnoreCase(text.trim())) { return Boolean.TRUE; }
            if (text != null && "shapeless".equalsIgnoreCase(text.trim())) { return Boolean.FALSE; }
            Json.bad(where, SHAPE, element, "shaped or shapeless");
            return null;
        }

        @Nullable private static Side side(JsonObject remove, String member, String where) {
            JsonElement element = remove.get(member);
            if (element == null) { return null; }
            List<One> ones = new ArrayList<>();
            List<JsonElement> parts = new ArrayList<>();
            if (element.isJsonArray()) {
                for (JsonElement each : element.getAsJsonArray()) { parts.add(each); }
            }
            else { parts.add(element); }
            for (JsonElement part : parts) {
                String text = Json.text(part);
                if (text == null || text.trim().isEmpty()) {
                    Json.bad(where, member, element, "a text or a list of texts");
                    return null;
                }
                ones.add(new One(text.trim(), where));
            }
            if (ones.isEmpty()) {
                Json.bad(where, member, element, "a text or a list of texts");
                return null;
            }
            return new Side(ones, Json.flag(remove, EXACT));
        }
    }

    private static final class Side {
        private final List<One> ones;
        private final boolean exact;

        private Side(List<One> ones, boolean exact) {
            this.ones = ones;
            this.exact = exact;
        }

        private boolean hits(RecipeBridge bridge, Object entry, String side) {
            if (!exact) {
                Candidates found = candidates(bridge, entry, side);
                for (One one : ones) {
                    if (!one.hits(found)) { return false; }
                }
                return true;
            }
            List<Candidates> slots = slots(bridge, entry, side);
            if (slots.isEmpty()) { return false; }
            for (One one : ones) {
                if (!anySlot(one, slots)) { return false; }
            }
            for (Candidates slot : slots) {
                if (!anyOne(slot)) { return false; }
            }
            return true;
        }

        private static boolean anySlot(One one, List<Candidates> slots) {
            for (Candidates slot : slots) {
                if (one.hits(slot)) { return true; }
            }
            return false;
        }

        private boolean anyOne(Candidates slot) {
            for (One one : ones) {
                if (one.hits(slot)) { return true; }
            }
            return false;
        }
    }

    private static final class One {
        @Nullable private final String name;
        @Nullable private final String ore;
        @Nullable private final ItemSelection items;
        private final String literal;

        private One(String text, String where) {
            literal = text.toLowerCase(Locale.ROOT);
            String oreText = ItemSelection.oreName(text);
            name = RecipeSelector.isNameText(text) ? text.toLowerCase(Locale.ROOT) : null;
            ore = oreText == null ? null : oreText.toLowerCase(Locale.ROOT);
            items = name == null ? ItemSelection.fromText(where, ResourceDataPackLoader.rdpl("recipe_bridge"), Collections.singletonList(text)) : null;
        }

        private boolean hits(Candidates found) {
            if (name != null) {
                if (found.ores.contains(name)) { return true; }
                for (String each : found.names) {
                    if (name.equalsIgnoreCase(each)) { return true; }
                }
                return false;
            }
            if (ore != null && found.ores.contains(ore)) { return true; }
            if (found.ores.contains(literal)) { return true; }
            if (items == null) { return false; }
            for (ItemStack stack : found.stacks) {
                if (items.matches(stack)) { return true; }
            }
            return false;
        }
    }
}
