package mctmods.resourcedatapackloader.common.recipes;

import mctmods.resourcedatapackloader.common.recipes.bridge.BridgeLedger;
import mctmods.resourcedatapackloader.common.recipes.bridge.BridgeMatch;
import mctmods.resourcedatapackloader.common.recipes.bridge.BridgePath;
import mctmods.resourcedatapackloader.common.recipes.bridge.BridgeStore;
import mctmods.resourcedatapackloader.common.recipes.bridge.RecipeBridge;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.ReflectionUtil;
import mctmods.resourcedatapackloader.core.util.Summary;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import net.minecraftforge.oredict.OreDictionary;

public final class BridgeSwaps {
    private static final String MAP = "map";
    private static final String INGREDIENT_STACK = "blusunrize.immersiveengineering.api.crafting.IngredientStack";
    private static final String INPUTS_PACKAGE = "mekanism.common.recipe.inputs.";
    private static final String RECIPE_INPUT = "recipeInput";
    private static final Map<String, String[]> INPUTS = new HashMap<>();
    private final RecipeBridge bridge;
    private final BridgeStore store;
    private final BridgeLedger ledger;
    private final Map<Object, Object> keys = new IdentityHashMap<>();
    private final Set<Object> touched = Collections.newSetFromMap(new IdentityHashMap<>());
    private final Set<Object> left = Collections.newSetFromMap(new IdentityHashMap<>());
    private int replaced;

    static {
        INPUTS.put(INPUTS_PACKAGE + "ItemStackInput", new String[] {"ingredient"});
        INPUTS.put(INPUTS_PACKAGE + "AdvancedMachineInput", new String[] {"itemStack", "gasType"});
        INPUTS.put(INPUTS_PACKAGE + "DoubleMachineInput", new String[] {"itemStack", "extraStack"});
        INPUTS.put(INPUTS_PACKAGE + "InfusionInput", new String[] {"infuse", "inputStack"});
        INPUTS.put(INPUTS_PACKAGE + "PressurizedInput", new String[] {"theSolid", "theFluid", "theGas"});
    }

    private BridgeSwaps(RecipeBridge bridge, BridgeStore store, BridgeLedger ledger) {
        this.bridge = bridge;
        this.store = store;
        this.ledger = ledger;
    }

    public static boolean any() { return !SwapEntry.all().isEmpty(); }

    public static int apply(RecipeBridge bridge, BridgeStore store, BridgeLedger ledger) {
        RecipeBridge.ListSpec list = bridge.list();
        List<SwapEntry> swaps = SwapEntry.all();
        if (list == null || swaps.isEmpty()) { return 0; }
        BridgeSwaps run = new BridgeSwaps(bridge, store, ledger);
        for (SwapEntry swap : swaps) { run.swap(swap, list); }
        run.report();
        return run.replaced;
    }

    public static void undoRekey(BridgeStore store, BridgeLedger.Swapped swapped) {
        Object recipe = swapped.entry();
        Object oldKey = swapped.oldKey();
        Object newKey = swapped.newKey();
        if (!(store.raw() instanceof Map) || recipe == null || oldKey == null || newKey == null) { return; }
        Map<Object, Object> map = ReflectionUtil.cast(store.raw());
        if (map.get(newKey) == recipe) { map.remove(newKey); }
        BridgePath.Slot input = BridgePath.fieldSlot(recipe, RECIPE_INPUT);
        if (input != null) { input.set(oldKey); }
        map.put(oldKey, recipe);
    }

    private void swap(SwapEntry swap, RecipeBridge.ListSpec list) {
        Map<ItemStack, ItemStack> fresh = new IdentityHashMap<>();
        keys.clear();
        if (MAP.equals(store.kind())) {
            for (Map.Entry<?, ?> each : ((Map<?, ?>) store.raw()).entrySet()) { keys.put(each.getValue(), each.getKey()); }
        }
        for (Object entry : store.entries()) {
            if (entry == null || !swap.inBridgeScope(bridge, entry)) { continue; }
            List<BridgePath.Slot> slots = new ArrayList<>(BridgeMatch.slots(entry, list.input()));
            if (swap.output()) { slots.addAll(BridgeMatch.slots(entry, list.output())); }
            entry(swap, entry, slots, fresh);
        }
    }

    private void entry(SwapEntry swap, Object entry, List<BridgePath.Slot> slots, Map<ItemStack, ItemStack> fresh) {
        Object key = keys.get(entry);
        List<BridgePath.Slot> keyed = new ArrayList<>();
        for (BridgePath.Slot slot : slots) {
            Object value = slot.get();
            if (value == null || value == BridgePath.MISSING) { continue; }
            if (value instanceof ItemStack) {
                if (key != null && slot.holder() == key && swap.matches((ItemStack) value) && !swap.special()) { keyed.add(slot); }
                else { stack(swap, entry, slot, (ItemStack) value, fresh); }
            }
            else if (value instanceof String) { leaveOre(swap, entry, (String) value); }
            else if (INGREDIENT_STACK.equals(value.getClass().getName())) { ingredient(swap, entry, value, fresh); }
        }
        if (!keyed.isEmpty()) { rekey(swap, entry, key, keyed, fresh); }
    }

    private void stack(SwapEntry swap, Object entry, BridgePath.Slot slot, ItemStack old, Map<ItemStack, ItemStack> fresh) {
        if (!swap.matches(old)) { return; }
        if (swap.special()) { left.add(entry); }
        else { write(entry, slot, old, made(swap, old, fresh), 1); }
    }

    private void ingredient(SwapEntry swap, Object entry, Object ingredient, Map<ItemStack, ItemStack> fresh) {
        BridgePath.Slot single = BridgePath.fieldSlot(ingredient, "stack");
        Object stack = read(single);
        if (stack instanceof ItemStack) { stack(swap, entry, single, (ItemStack) stack, fresh); }
        BridgePath.Slot many = BridgePath.fieldSlot(ingredient, "stackList");
        Object members = read(many);
        if (members instanceof List) { members(swap, entry, many, (List<?>) members, fresh); }
        Object ore = read(BridgePath.fieldSlot(ingredient, "oreName"));
        if (ore instanceof String) { leaveOre(swap, entry, (String) ore); }
    }

    @Nullable private static Object read(@Nullable BridgePath.Slot slot) { return slot == null ? null : slot.get(); }

    private void members(SwapEntry swap, Object entry, BridgePath.Slot slot, List<?> old, Map<ItemStack, ItemStack> fresh) {
        List<ItemStack> next = new ArrayList<>();
        int hits = 0;
        for (Object member : old) {
            if (!(member instanceof ItemStack)) { return; }
            ItemStack stack = (ItemStack) member;
            if (swap.matches(stack)) {
                hits++;
                RecipeSwaps.include(next, made(swap, stack, fresh));
            }
            else { RecipeSwaps.include(next, stack); }
        }
        if (hits == 0) { return; }
        if (swap.special()) { left.add(entry); }
        else { write(entry, slot, old, next, hits); }
    }

    private void leaveOre(SwapEntry swap, Object entry, String ore) {
        for (ItemStack member : OreDictionary.getOres(ore, false)) {
            if (swap.matches(member)) {
                left.add(entry);
                return;
            }
        }
    }

    private void write(Object entry, BridgePath.Slot slot, Object before, Object after, int stacks) {
        if (!slot.set(after)) {
            left.add(entry);
            return;
        }
        ledger.record(new BridgeLedger.Swapped(slot, before, entry, null, null));
        replaced += stacks;
        touched.add(entry);
    }

    private void rekey(SwapEntry swap, Object entry, Object oldKey, List<BridgePath.Slot> keyed, Map<ItemStack, ItemStack> fresh) {
        Map<Object, Object> map = ReflectionUtil.cast(store.raw());
        Object newKey = rebuilt(swap, oldKey, fresh);
        BridgePath.Slot input = BridgePath.fieldSlot(entry, RECIPE_INPUT);
        Object clash = newKey == null ? null : map.get(newKey);
        if (newKey == null || input == null || input.get() != oldKey || clash != null && clash != entry) {
            left.add(entry);
            return;
        }
        map.remove(oldKey);
        if (!input.set(newKey)) {
            map.put(oldKey, entry);
            left.add(entry);
            return;
        }
        map.put(newKey, entry);
        keys.put(entry, newKey);
        for (BridgePath.Slot slot : keyed) { ledger.record(new BridgeLedger.Swapped(slot, slot.get(), entry, oldKey, newKey)); }
        replaced += keyed.size();
        touched.add(entry);
    }

    @Nullable private static Object rebuilt(SwapEntry swap, Object input, Map<ItemStack, ItemStack> fresh) {
        Class<?> type = input.getClass();
        String[] names = INPUTS.get(type.getName());
        if (names == null) { return null; }
        Class<?>[] types = new Class<?>[names.length];
        Object[] args = new Object[names.length];
        try {
            for (int i = 0; i < names.length; i++) {
                Field field = ReflectionUtil.fieldOrNull(type, names[i]);
                if (field == null) { return null; }
                types[i] = field.getType();
                Object value = field.get(input);
                args[i] = value instanceof ItemStack && swap.matches((ItemStack) value) ? made(swap, (ItemStack) value, fresh) : value;
            }
            Constructor<?> constructor = type.getDeclaredConstructor(types);
            constructor.setAccessible(true);
            return constructor.newInstance(args);
        }
        catch (ReflectiveOperationException | RuntimeException ex) { return null; }
    }

    private static ItemStack made(SwapEntry swap, ItemStack old, Map<ItemStack, ItemStack> fresh) { return fresh.computeIfAbsent(old, stack -> swap.result(stack.getCount())); }

    private void report() {
        if (replaced > 0) { Summary.info("recipes.swapped.bridge." + bridge.id(), "Replaced " + replaced + " item(s) in " + touched.size() + " entry(ies) of bridge " + bridge.id()); }
        if (!left.isEmpty()) { ContentLog.LOGGER.info("Left {} entry(ies) of bridge {} alone, they name a replaced item where RDPL cannot rewrite it", left.size(), bridge.id()); }
    }
}
