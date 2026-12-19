package mctmods.resourcedatapackloader.common.recipes.bridge;

import mctmods.resourcedatapackloader.common.util.ItemSelection;
import mctmods.resourcedatapackloader.core.integration.pyrotech.PyrotechStagesTree;
import mctmods.resourcedatapackloader.core.util.ContentLog;

import com.google.common.collect.ImmutableList;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.Executable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Predicate;
import javax.annotation.Nullable;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.EntityList;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.IRecipe;
import net.minecraft.item.crafting.Ingredient;
import net.minecraft.util.NonNullList;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fluids.Fluid;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.oredict.OreDictionary;
import net.minecraftforge.oredict.OreIngredient;

final class BridgeArgs {
    private static final Map<Class<?>, Class<?>> WRAPPERS = wrappers();
    private static final Map<String, Executable> PICKS = new ConcurrentHashMap<>();

    private BridgeArgs() {}

    private static Map<Class<?>, Class<?>> wrappers() {
        Map<Class<?>, Class<?>> map = new HashMap<>();
        map.put(int.class, Integer.class);
        map.put(long.class, Long.class);
        map.put(float.class, Float.class);
        map.put(double.class, Double.class);
        map.put(boolean.class, Boolean.class);
        map.put(short.class, Short.class);
        map.put(byte.class, Byte.class);
        map.put(char.class, Character.class);
        return map;
    }

    static Class<?> wrap(Class<?> type) { return WRAPPERS.getOrDefault(type, type); }

    static List<ArgSpec> present(CallSpec call, JsonObject entry) {
        List<ArgSpec> present = new ArrayList<>();
        for (ArgSpec spec : call.args()) {
            if (!spec.optional() || spec.fallback() != null || entry.has(spec.name())) { present.add(spec); }
        }
        return present;
    }

    private static int rank(List<ArgSpec> args, Class<?>[] params, boolean varargs) {
        if (merges(args, params, varargs)) { return 0; }
        if (args.size() != params.length) { return -1; }
        int total = 0;
        for (int i = 0; i < params.length; i++) {
            int score = score(args.get(i), params[i]);
            if (score < 0) { return -1; }
            total += score;
        }
        return total;
    }

    private static boolean merges(List<ArgSpec> args, Class<?>[] params, boolean varargs) {
        if (!varargs || params.length != 1 || params[0] != Object[].class || args.size() < 2) { return false; }
        for (ArgSpec spec : args) {
            if (!"list".equals(spec.kind())) { return false; }
        }
        return true;
    }

    private static int score(ArgSpec spec, Class<?> param) {
        switch (spec.kind()) {
            case "stack": return param == ItemStack.class ? 0 : param.isAssignableFrom(ItemStack.class) ? 2 : -1;
            case "ingredient": return param == Ingredient.class ? 0 : param == String.class || param == ItemStack.class || List.class.isAssignableFrom(param) ? 2 : param == Object.class ? 3 : -1;
            case "fluid": return param == FluidStack.class ? 0 : param.isAssignableFrom(FluidStack.class) ? 2 : -1;
            case "blockstate": return param == IBlockState.class ? 0 : param.isAssignableFrom(IBlockState.class) ? 2 : -1;
            case "int": return param == byte.class || param == Byte.class || param == short.class || param == Short.class ? 1 : numeric(param, int.class, Integer.class, long.class, Long.class);
            case "long": return numeric(param, long.class, Long.class, int.class, Integer.class);
            case "float": return numeric(param, float.class, Float.class, double.class, Double.class);
            case "string": return param == String.class ? 0 : param == ResourceLocation.class ? 1 : param.isAssignableFrom(String.class) ? 2 : -1;
            case "block": return param == Block.class ? 0 : param.isAssignableFrom(Block.class) ? 2 : -1;
            case "crafting": return param == IRecipe.class ? 0 : param.isAssignableFrom(IRecipe.class) ? 2 : -1;
            case "registry": return registryScore(spec, param);
            case "boolean": return param == boolean.class ? 0 : param == Boolean.class ? 1 : param == Object.class ? 2 : -1;
            case "enum": return param.isEnum() ? 0 : -1;
            case "list": return listScore(spec, param);
            case "object": return objectScore(spec, param);
            case "lookup": return lookupScore(spec, param);
            case "entity": return param == Class.class ? 0 : param == Object.class ? 2 : -1;
            case "entity_predicate":
            case "predicate": return param == Predicate.class ? 0 : param == Object.class ? 2 : -1;
            case "pattern": return param == Object[].class ? 0 : -1;
            case "each":
            case "field":
            case "null": return param.isPrimitive() ? -1 : 1;
            case "map": return param == Map.class ? 0 : param != Object.class && param.isAssignableFrom(LinkedHashMap.class) ? 1 : -1;
            case "stages": return PyrotechStagesTree.STAGES.equals(param.getName()) ? 0 : param == Object.class ? 2 : -1;
            default: return -1;
        }
    }

    private static int numeric(Class<?> param, Class<?> first, Class<?> second, Class<?> third, Class<?> fourth) {
        if (param == first) { return 0; }
        if (param == second || param == third || param == fourth) { return 1; }
        return param == Object.class ? 2 : -1;
    }

    private static int listScore(ArgSpec spec, Class<?> param) {
        ArgSpec element = spec.element();
        if (param.isArray()) {
            int each = element == null ? -1 : score(element, param.getComponentType());
            return each < 0 ? -1 : each + 1;
        }
        if (param == List.class) { return 0; }
        return param.isAssignableFrom(ArrayList.class) || param.isAssignableFrom(ImmutableList.class) || param.isAssignableFrom(NonNullList.class) ? 1 : -1;
    }

    private static int objectScore(ArgSpec spec, Class<?> param) {
        CallSpec call = spec.object();
        Class<?> type = call == null ? null : load(call.target());
        if (type == null || !wrap(param).isAssignableFrom(type)) { return -1; }
        return param == type ? 0 : 1;
    }

    private static int lookupScore(ArgSpec spec, Class<?> param) {
        Method method = lookupMethod(spec.lookup());
        if (method == null || param.isPrimitive() && method.getReturnType() != param) { return -1; }
        Class<?> returned = method.getReturnType();
        if (!wrap(param).isAssignableFrom(wrap(returned))) { return -1; }
        return param == returned ? 0 : 1;
    }

    private static int registryScore(ArgSpec spec, Class<?> param) {
        String target = spec.lookup();
        Class<?> type = target == null ? null : load(target);
        if (type == null || !param.isAssignableFrom(type)) { return -1; }
        return param == type ? 0 : 1;
    }

    @Nullable static Class<?> load(String name) {
        try { return Class.forName(name, true, RecipeBridge.class.getClassLoader()); }
        catch (ClassNotFoundException | LinkageError ex) { return null; }
    }

    @Nullable private static Method lookupMethod(@Nullable String reference) {
        if (reference == null) { return null; }
        int dot = reference.lastIndexOf('.');
        Class<?> type = load(reference.substring(0, dot));
        if (type == null) { return null; }
        try { return lookupIn(type, reference.substring(dot + 1)); }
        catch (NoSuchMethodException ex) { return null; }
    }

    private static Method lookupIn(Class<?> type, String names) throws NoSuchMethodException {
        for (Method method : type.getMethods()) {
            if (Arrays.asList(names.split("\\|")).contains(method.getName()) && Arrays.equals(method.getParameterTypes(), new Class<?>[] {String.class})) { return method; }
        }
        throw new NoSuchMethodException(type.getName() + "." + names);
    }

    private static String signature(ArgSpec spec) {
        CallSpec call = spec.object();
        ArgSpec element = spec.element();
        ArgSpec key = spec.key();
        if (key != null && element != null) { return "map:" + signature(key) + ":" + signature(element); }
        if (element != null) { return "list:" + signature(element); }
        if (call != null) { return "object:" + call.target(); }
        return spec.lookup() != null ? spec.kind() + ":" + spec.lookup() : spec.kind();
    }

    @Nullable static Executable pick(List<? extends Executable> candidates, String name, List<ArgSpec> args, String where) {
        String owner = candidates.isEmpty() ? "?" : candidates.get(0).getDeclaringClass().getName();
        StringBuilder key = new StringBuilder(owner).append('#').append(name);
        for (ArgSpec spec : args) { key.append('#').append(signature(spec)); }
        Executable cached = PICKS.get(key.toString());
        if (cached != null) { return cached; }
        Executable best = null;
        int bestRank = Integer.MAX_VALUE;
        int tied = 0;
        for (Executable candidate : candidates) {
            if (candidate instanceof Method && !candidate.getName().equals(name)) { continue; }
            int rank = rank(args, candidate.getParameterTypes(), candidate.isVarArgs());
            if (rank < 0) { continue; }
            if (rank < bestRank) {
                best = candidate;
                bestRank = rank;
                tied = 1;
            } else if (rank == bestRank) {
                tied++;
            }
        }
        if (best == null) {
            ContentLog.LOGGER.error("{}: no method {} taking {} arguments in {}, ignoring it", where, name, args.size(), owner);
            return null;
        }
        if (tied > 1) {
            ContentLog.LOGGER.error("{}: {} overloads fit, use args that tell them apart", where, tied);
            return null;
        }
        PICKS.put(key.toString(), best);
        return best;
    }

    @Nullable static Object[] buildAll(List<ArgSpec> args, JsonObject entry, Executable target, String where) {
        Class<?>[] params = target.getParameterTypes();
        Type[] generics = target.getGenericParameterTypes();
        for (ArgSpec spec : args) {
            if (!entry.has(spec.name()) && spec.fallback() == null) {
                ContentLog.LOGGER.error("{} has no {}, skipping it", where, spec.name());
                return null;
            }
        }
        if (merges(args, params, target.isVarArgs()) && rank(args, params, false) < 0) {
            Object[] merged = merge(args, entry, where);
            return merged == null ? null : new Object[] {merged};
        }
        Object[] built = new Object[args.size()];
        for (int i = 0; i < built.length; i++) {
            ArgSpec spec = args.get(i);
            JsonElement given = entry.has(spec.name()) ? entry.get(spec.name()) : spec.fallback();
            if (given == null) { return null; }
            if (spec.optional() && given.isJsonNull() && !params[i].isPrimitive() && !params[i].isArray()) { continue; }
            Type generic = i < generics.length ? generics[i] : params[i];
            built[i] = collectionParam(spec, params[i], generic) ? collection(spec, given, params[i], generic, where) : build(spec, given, params[i], where);
            if (built[i] == null) { return null; }
        }
        return built;
    }

    @Nullable private static Object[] merge(List<ArgSpec> args, JsonObject entry, String where) {
        int size = -1;
        List<Object[]> columns = new ArrayList<>();
        for (ArgSpec spec : args) {
            JsonElement value = entry.get(spec.name());
            if (!value.isJsonArray() || size >= 0 && value.getAsJsonArray().size() != size) { return bad(where, spec, value, "list as long as " + args.get(0).name(), null); }
            size = value.getAsJsonArray().size();
            Object built = build(spec, value, Object[].class, where);
            if (built == null) { return null; }
            columns.add((Object[]) built);
        }
        Object[] merged = new Object[size * columns.size()];
        for (int row = 0; row < size; row++) {
            for (int column = 0; column < columns.size(); column++) { merged[row * columns.size() + column] = columns.get(column)[row]; }
        }
        return merged;
    }

    @Nullable static Object build(ArgSpec spec, JsonElement value, Class<?> wanted, String where) {
        Object built;
        try { built = convert(spec, value, wanted, where); }
        catch (InvocationTargetException ex) { return bad(where, spec, value, kindText(spec), ex.getCause() == null ? ex : ex.getCause()); }
        catch (ReflectiveOperationException | RuntimeException | LinkageError ex) { return bad(where, spec, value, kindText(spec), ex); }
        if (built == null) { return null; }
        if (!wrap(wanted).isInstance(built)) { return bad(where, spec, value, kindText(spec), null); }
        return built;
    }

    @Nullable static <T> T bad(String where, ArgSpec spec, JsonElement value, String kind, @Nullable Throwable cause) {
        String article = kind.matches("[aeiou].*") ? "an " : "a ";
        String tail = cause == null ? "" : ": " + cause;
        ContentLog.LOGGER.error("{}: {} is {}, which is not {}{}, skipping it{}", where, spec.name(), value, article, kind, tail);
        return null;
    }

    static String kindText(ArgSpec spec) {
        ArgSpec element = spec.element();
        ArgSpec key = spec.key();
        if (key != null && element != null) { return "map:" + kindText(key) + ":" + kindText(element); }
        return element == null ? spec.kind() : "list:" + kindText(element);
    }

    @Nullable private static Object convert(ArgSpec spec, JsonElement value, Class<?> wanted, String where) throws ReflectiveOperationException {
        switch (spec.kind()) {
            case "stack": return stack(spec, value, where);
            case "ingredient": return ingredient(spec, value, wanted, where);
            case "fluid": return fluid(spec, value, where);
            case "blockstate": return blockState(spec, value, wanted, where);
            case "int": return BridgeNumbers.integer(spec, value, wanted, where);
            case "long": return BridgeNumbers.whole(spec, value, wanted, where);
            case "float": return BridgeNumbers.decimal(spec, value, wanted, where);
            case "field": return BridgeRefs.field(spec, value, where);
            case "string": return isText(value) ? text(value, wanted) : bad(where, spec, value, "string", null);
            case "block": return BridgeRefs.block(spec, value, where);
            case "crafting": return BridgeRefs.crafting(spec, value, where);
            case "registry": return BridgeRefs.registered(spec, value, where);
            case "boolean": return value.isJsonPrimitive() && value.getAsJsonPrimitive().isBoolean() ? (Object) value.getAsBoolean() : bad(where, spec, value, "boolean", null);
            case "enum": return constant(spec, value, wanted, where);
            case "list": return list(spec, value, wanted, where);
            case "object": return object(spec, value, where);
            case "lookup": return lookup(spec, value, where);
            case "entity": return entity(spec, value, where);
            case "entity_predicate": return BridgeEntityPredicate.build(spec, value, where);
            case "predicate": return predicate(spec, value, where);
            case "pattern": return BridgeCollections.pattern(spec, value, where);
            case "map": return BridgeCollections.map(spec, value, where);
            case "stages": return PyrotechStagesTree.build(value, where);
            default: return bad(where, spec, value, spec.kind(), null);
        }
    }

    private static Object text(JsonElement value, Class<?> wanted) { return wanted == ResourceLocation.class ? new ResourceLocation(value.getAsString().trim()) : value.getAsString(); }

    static boolean isText(JsonElement value) { return value.isJsonPrimitive() && value.getAsJsonPrimitive().isString(); }

    @Nullable private static Object constant(ArgSpec spec, JsonElement value, Class<?> wanted, String where) {
        Object[] constants = wanted.getEnumConstants();
        if (!isText(value) || constants == null) { return bad(where, spec, value, "enum", null); }
        for (Object constant : constants) {
            if (((Enum<?>) constant).name().equalsIgnoreCase(value.getAsString().trim())) { return constant; }
        }
        return bad(where, spec, value, "enum", null);
    }

    @Nullable private static ItemStack stackText(String text, ArgSpec spec, JsonElement value, String where) {
        try {
            ItemStack stack = BridgeText.stack(text);
            return stack.isEmpty() ? bad(where, spec, value, "stack", null) : stack;
        } catch (NumberFormatException ex) {
            return bad(where, spec, value, "stack", null);
        }
    }

    @Nullable private static ItemStack oreStack(String ore) {
        NonNullList<ItemStack> entries = OreDictionary.getOres(ore);
        return entries.isEmpty() ? null : entries.get(0).copy();
    }

    @Nullable private static Object stack(ArgSpec spec, JsonElement value, String where) {
        if (!isText(value)) { return bad(where, spec, value, "stack", null); }
        String text = value.getAsString();
        if ("empty".equalsIgnoreCase(text.trim())) { return ItemStack.EMPTY; }
        String ore = ItemSelection.oreName(text.trim());
        if (ore == null) { return stackText(text, spec, value, where); }
        ItemStack found = oreStack(ore);
        return found == null ? bad(where, spec, value, "stack", null) : found;
    }

    @Nullable private static Object ingredient(ArgSpec spec, JsonElement value, Class<?> wanted, String where) {
        if (!isText(value)) { return bad(where, spec, value, "ingredient", null); }
        String text = value.getAsString().trim();
        String ore = ItemSelection.oreName(text);
        if (ore != null) {
            if (wanted == Ingredient.class) { return OreDictionary.doesOreNameExist(ore) ? new OreIngredient(ore) : bad(where, spec, value, "ingredient", null); }
            return wanted == String.class || wanted == Object.class ? ore : bad(where, spec, value, "ingredient", null);
        }
        if (text.indexOf('|') < 0 && wanted != Ingredient.class) { return stackText(text, spec, value, where); }
        List<ItemStack> stacks = new ArrayList<>();
        for (String part : text.split("\\|")) {
            ItemStack stack = stackText(part, spec, value, where);
            if (stack == null) { return null; }
            stacks.add(stack);
        }
        if (wanted == Ingredient.class) { return Ingredient.fromStacks(stacks.toArray(new ItemStack[0])); }
        return wanted.isAssignableFrom(ArrayList.class) ? stacks : bad(where, spec, value, "ingredient", null);
    }

    @Nullable private static Object predicate(ArgSpec spec, JsonElement value, String where) {
        Object found = ingredient(spec, value, Ingredient.class, where);
        if (!(found instanceof Ingredient)) { return null; }
        Ingredient ingredient = (Ingredient) found;
        return (Predicate<ItemStack>) ingredient::apply;
    }

    @Nullable private static Object fluid(ArgSpec spec, JsonElement value, String where) {
        if (!isText(value)) { return bad(where, spec, value, "fluid", null); }
        String[] parts = value.getAsString().trim().split("\\s+");
        Fluid fluid = FluidRegistry.getFluid(parts[0]);
        if (fluid == null && parts[0].indexOf(':') >= 0) { fluid = FluidRegistry.getFluid(parts[0].substring(parts[0].indexOf(':') + 1)); }
        if (fluid == null || parts.length > 2) { return bad(where, spec, value, "fluid", null); }
        try { return new FluidStack(fluid, parts.length == 2 ? Integer.parseInt(parts[1]) : 1000); }
        catch (NumberFormatException ex) { return bad(where, spec, value, "fluid", null); }
    }

    @Nullable private static Object blockState(ArgSpec spec, JsonElement value, Class<?> wanted, String where) {
        if (!isText(value)) { return bad(where, spec, value, "blockstate", null); }
        String ore = ItemSelection.oreName(value.getAsString().trim());
        if (ore != null && wanted == Object.class) { return ore; }
        try { return BridgeStates.parse(value.getAsString()); }
        catch (IllegalArgumentException ex) { return bad(where, spec, value, "blockstate", ex); }
    }

    @Nullable private static List<Object> elements(ArgSpec spec, JsonElement value, Class<?> component, String where) {
        ArgSpec element = spec.element();
        if (!value.isJsonArray() || element == null) { return bad(where, spec, value, kindText(spec), null); }
        List<Object> built = new ArrayList<>();
        for (JsonElement item : value.getAsJsonArray()) {
            Object one = build(element, item, component, where);
            if (one == null) { return null; }
            built.add(one);
        }
        return built;
    }

    private static Class<?> elementClass(Class<?> param, Type generic) {
        Type argument = generic instanceof ParameterizedType ? ((ParameterizedType) generic).getActualTypeArguments()[0] : null;
        if (argument == Ingredient.class) { return Ingredient.class; }
        return argument instanceof Class && param != List.class ? (Class<?>) argument : Object.class;
    }

    private static boolean collectionParam(ArgSpec spec, Class<?> param, Type generic) {
        if (!"list".equals(spec.kind()) || param.isArray()) { return false; }
        if (!param.isAssignableFrom(ArrayList.class)) { return true; }
        ArgSpec element = spec.element();
        return param == List.class && element != null && "ingredient".equals(element.kind()) && elementClass(param, generic) == Ingredient.class;
    }

    @Nullable private static Object collection(ArgSpec spec, JsonElement value, Class<?> param, Type generic, String where) {
        List<Object> built = elements(spec, value, elementClass(param, generic), where);
        if (built == null || param.isAssignableFrom(ArrayList.class)) { return built; }
        if (param.isAssignableFrom(ImmutableList.class)) { return ImmutableList.copyOf(built); }
        NonNullList<Object> result = NonNullList.create();
        result.addAll(built);
        return result;
    }

    @Nullable private static Object list(ArgSpec spec, JsonElement value, Class<?> wanted, String where) {
        Class<?> component = wanted.isArray() ? wanted.getComponentType() : Object.class;
        List<Object> built = elements(spec, value, component, where);
        if (built == null || !wanted.isArray()) { return built; }
        Object result = Array.newInstance(component, built.size());
        for (int i = 0; i < built.size(); i++) { Array.set(result, i, built.get(i)); }
        return result;
    }

    @Nullable private static Object object(ArgSpec spec, JsonElement value, String where) throws ReflectiveOperationException {
        CallSpec call = spec.object();
        if (!value.isJsonObject() || call == null) { return bad(where, spec, value, "object", null); }
        Class<?> type = Class.forName(call.target(), true, RecipeBridge.class.getClassLoader());
        JsonObject json = value.getAsJsonObject();
        List<ArgSpec> args = present(call, json);
        List<Constructor<?>> constructors = Arrays.asList(type.getDeclaredConstructors());
        Executable constructor = pick(constructors, type.getName(), args, where + ": " + spec.name());
        if (constructor == null) { return null; }
        Object[] built = buildAll(args, json, constructor, where + ": " + spec.name());
        if (built == null) { return null; }
        constructor.setAccessible(true);
        return ((Constructor<?>) constructor).newInstance(built);
    }

    @Nullable private static Object entity(ArgSpec spec, JsonElement value, String where) {
        if (!isText(value)) { return bad(where, spec, value, "entity", null); }
        Class<?> found = EntityList.getClass(new ResourceLocation(value.getAsString().trim()));
        return found == null ? bad(where, spec, value, "entity", null) : found;
    }

    @Nullable private static Object lookup(ArgSpec spec, JsonElement value, String where) throws ReflectiveOperationException {
        String reference = spec.lookup();
        if (!isText(value) || reference == null) { return bad(where, spec, value, "lookup", null); }
        int dot = reference.lastIndexOf('.');
        Class<?> type = Class.forName(reference.substring(0, dot), true, RecipeBridge.class.getClassLoader());
        Object found = lookupIn(type, reference.substring(dot + 1)).invoke(null, value.getAsString());
        return found == null ? bad(where, spec, value, "lookup", null) : found;
    }
}
