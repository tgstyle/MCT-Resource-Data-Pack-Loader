package mctmods.resourcedatapackloader.core.integration.enderio;

import mctmods.resourcedatapackloader.core.util.ReflectionUtil;
import mctmods.resourcedatapackloader.core.util.bridge.TableLists;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentData;
import net.minecraft.item.ItemEnchantedBook;
import net.minecraftforge.fluids.Fluid;

final class EnderIoMachines {
    static final List<String> NAMES = Collections.unmodifiableList(Arrays.asList("alloying", "sagmilling", "enchanting", "slicing", "grinding", "soulbinding", "tanking", "fuel", "coolant", "fermenting"));
    private static final String SAG_MANAGER = "recipe.sagmill.SagMillRecipeManager";
    private static final String ALLOY_MANAGER = "recipe.alloysmelter.AlloyRecipeManager";
    private static final String REGISTRY = "recipe.MachineRecipeRegistry";

    private EnderIoMachines() {}

    @Nullable static EnderIoMachine of(String name) {
        switch (name) {
            case "alloying": return new Alloy();
            case "sagmilling": return new Listed(SAG_MANAGER, "getRecipes");
            case "grinding": return new Balls();
            case "slicing": return new Listed("recipe.slicensplice.SliceAndSpliceRecipeManager", "getRecipes");
            case "enchanting": return new Enchanter();
            case "soulbinding": return new Souls();
            case "tanking": return new Tanks();
            case "fuel": return new FluidRegister("fuels");
            case "coolant": return new FluidRegister("coolants");
            case "fermenting": return new Vat();
            default: return null;
        }
    }

    private abstract static class Recipes implements EnderIoMachine {
        @Override public List<Object> inputs(Object entry) throws ReflectiveOperationException {
            List<Object> out = new ArrayList<>();
            EnderIoReflect.leaves(EnderIoReflect.call(entry, "getInputStackAlternatives"), out);
            return out;
        }

        @Override public List<Object> outputs(Object entry) throws ReflectiveOperationException {
            List<Object> out = new ArrayList<>();
            for (Object output : (Object[]) EnderIoReflect.call(entry, "getOutputs")) {
                if (!Boolean.TRUE.equals(EnderIoReflect.call(output, "isFluid"))) { EnderIoReflect.leaves(EnderIoReflect.call(output, "getOutput"), out); }
            }
            return out;
        }
    }

    private static class Listed extends Recipes {
        private final String manager;
        private final String getter;

        private Listed(String manager, String getter) {
            this.manager = manager;
            this.getter = getter;
        }

        private List<Object> live() throws ReflectiveOperationException { return ReflectionUtil.cast(EnderIoReflect.call(EnderIoReflect.singleton(manager), getter)); }

        @Override public List<Object> entries() throws ReflectiveOperationException { return new ArrayList<>(live()); }

        @Override public int remove(Object entry) throws ReflectiveOperationException { return TableLists.remove(live(), entry); }

        @Override public void restore(Object entry, int index) throws ReflectiveOperationException { TableLists.restore(live(), entry, index); }
    }

    private static final class Balls extends Listed {
        private Balls() { super(SAG_MANAGER, "getBalls"); }

        @Override public List<Object> inputs(Object entry) throws ReflectiveOperationException {
            List<Object> out = new ArrayList<>();
            EnderIoReflect.leaves(Arrays.asList((Object[]) EnderIoReflect.call(EnderIoReflect.read(entry, "ri"), "getEquivelentInputs")), out);
            return out;
        }

        @Override public List<Object> outputs(Object entry) { return Collections.emptyList(); }
    }

    private static final class Vat extends Listed {
        private Vat() { super("recipe.vat.VatRecipeManager", "getRecipes"); }

        @Override public List<Object> inputs(Object entry) throws ReflectiveOperationException {
            List<Object> out = super.inputs(entry);
            out.addAll((Collection<?>) EnderIoReflect.call(entry, "getInputFluidStacks"));
            return out;
        }

        @Override public List<Object> outputs(Object entry) throws ReflectiveOperationException {
            List<Object> out = new ArrayList<>();
            for (Object output : (Object[]) EnderIoReflect.call(entry, "getOutputs")) {
                Object fluid = EnderIoReflect.call(output, "getFluidOutput");
                if (fluid != null) { out.add(fluid); }
            }
            return out;
        }
    }

    private static final class Alloy extends Recipes {
        @Override public List<Object> entries() throws ReflectiveOperationException {
            return new ArrayList<>(ReflectionUtil.<List<Object>>cast(EnderIoReflect.call(EnderIoReflect.singleton(ALLOY_MANAGER), "getRecipes")));
        }

        @Override public int remove(Object entry) throws ReflectiveOperationException {
            List<Object> kept = entries();
            boolean found = false;
            for (int i = 0; i < kept.size() && !found; i++) {
                if (kept.get(i) == entry) {
                    kept.remove(i);
                    found = true;
                }
            }
            if (!found) { return -1; }
            Class<?> type = EnderIoReflect.type(ALLOY_MANAGER);
            Object fresh = EnderIoReflect.type("recipe.lookup.TriItemLookup").newInstance();
            for (Object each : kept) { EnderIoReflect.invoke(null, type, "addRecipeToLookup", fresh, each); }
            EnderIoReflect.lookupField(type).set(EnderIoReflect.singleton(ALLOY_MANAGER), fresh);
            return 0;
        }

        @Override public void restore(Object entry, int index) throws ReflectiveOperationException {
            Class<?> type = EnderIoReflect.type(ALLOY_MANAGER);
            Object lookup = EnderIoReflect.lookupField(type).get(EnderIoReflect.singleton(ALLOY_MANAGER));
            EnderIoReflect.invoke(null, type, "addRecipeToLookup", lookup, entry);
        }
    }

    private abstract static class Registered implements EnderIoMachine {
        private final List<String> groups;

        private Registered(String... groups) { this.groups = Arrays.asList(groups); }

        private static Object registry() throws ReflectiveOperationException { return EnderIoReflect.type(REGISTRY).getField("instance").get(null); }

        @Override public List<Object> entries() throws ReflectiveOperationException {
            List<Object> out = new ArrayList<>();
            for (String group : groups) {
                Map<String, Object> live = ReflectionUtil.cast(EnderIoReflect.call(registry(), "getRecipesForMachine", group));
                out.addAll(live.values());
            }
            return out;
        }

        @Override public int remove(Object entry) throws ReflectiveOperationException {
            return Boolean.TRUE.equals(EnderIoReflect.call(registry(), "removeRecipe", entry)) ? 0 : -1;
        }

        @Override public void restore(Object entry, int index) throws ReflectiveOperationException { EnderIoReflect.call(registry(), "registerRecipe", entry); }

        List<Object> itemsOf(Object things) throws ReflectiveOperationException {
            List<Object> out = new ArrayList<>();
            EnderIoReflect.leaves(EnderIoReflect.call(things, "getItemStacks"), out);
            return out;
        }
    }

    private static final class Enchanter extends Registered {
        private Enchanter() { super("enchanter"); }

        @Override public List<Object> inputs(Object entry) throws ReflectiveOperationException { return itemsOf(EnderIoReflect.call(entry, "getInput")); }

        @Override public List<Object> outputs(Object entry) throws ReflectiveOperationException {
            Enchantment enchantment = (Enchantment) EnderIoReflect.call(entry, "getEnchantment");
            return Collections.singletonList(ItemEnchantedBook.getEnchantedItemStack(new EnchantmentData(enchantment, 1)));
        }
    }

    private static final class Souls extends Registered {
        private Souls() { super("soulbinder"); }

        @Override public List<Object> inputs(Object entry) throws ReflectiveOperationException { return Collections.singletonList(EnderIoReflect.call(entry, "getInputStack")); }

        @Override public List<Object> outputs(Object entry) throws ReflectiveOperationException { return Collections.singletonList(EnderIoReflect.call(entry, "getOutputStack")); }
    }

    private static final class Tanks extends Registered {
        private Tanks() { super("tankfill", "tankempty"); }

        @Override public List<Object> inputs(Object entry) throws ReflectiveOperationException {
            List<Object> out = itemsOf(EnderIoReflect.call(entry, "getInput"));
            if (Boolean.TRUE.equals(EnderIoReflect.call(entry, "isFilling"))) { out.add(EnderIoReflect.call(entry, "getFluid")); }
            return out;
        }

        @Override public List<Object> outputs(Object entry) throws ReflectiveOperationException {
            List<Object> out = itemsOf(EnderIoReflect.call(entry, "getOutput"));
            if (!Boolean.TRUE.equals(EnderIoReflect.call(entry, "isFilling"))) { out.add(EnderIoReflect.call(entry, "getFluid")); }
            return out;
        }
    }

    private static final class FluidRegister implements EnderIoMachine {
        private final String member;

        private FluidRegister(String member) { this.member = member; }

        private Map<String, Object> live() throws ReflectiveOperationException {
            Object register = EnderIoReflect.type("fluid.FluidFuelRegister").getField("instance").get(null);
            return ReflectionUtil.cast(EnderIoReflect.read(register, member));
        }

        private static String key(Object entry) throws ReflectiveOperationException { return ((Fluid) EnderIoReflect.call(entry, "getFluid")).getName(); }

        @Override public List<Object> entries() throws ReflectiveOperationException {
            List<Object> out = new ArrayList<>();
            for (Object each : live().values()) {
                if (each != null) { out.add(each); }
            }
            return out;
        }

        @Override public List<Object> inputs(Object entry) throws ReflectiveOperationException { return Collections.singletonList(EnderIoReflect.call(entry, "getFluid")); }

        @Override public List<Object> outputs(Object entry) { return Collections.emptyList(); }

        @Override public int remove(Object entry) throws ReflectiveOperationException {
            Map<String, Object> live = live();
            String key = key(entry);
            if (live.get(key) != entry) { return -1; }
            live.remove(key);
            return 0;
        }

        @Override public void restore(Object entry, int index) throws ReflectiveOperationException { live().put(key(entry), entry); }
    }
}
