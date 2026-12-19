package mctmods.resourcedatapackloader.core.integration.pneumaticcraft;

import mctmods.resourcedatapackloader.core.util.ReflectionUtil;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterIngredients;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterJson;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterTarget;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.Ingredient;
import net.minecraftforge.fluids.FluidStack;

final class PneumaticCraftAmadron implements AdapterTarget {
    private static final String MANAGER = "me.desht.pneumaticcraft.common.recipes.AmadronOfferManager";
    private static final String OFFER = "me.desht.pneumaticcraft.common.recipes.AmadronOffer";
    private static final List<String> KEYS = Collections.unmodifiableList(Arrays.asList("input", "fluid_input", "output", "fluid_output"));
    private final boolean periodic;

    PneumaticCraftAmadron(boolean periodic) { this.periodic = periodic; }

    private static Object manager() throws ReflectiveOperationException { return Objects.requireNonNull(AdapterReflect.invoke(null, AdapterReflect.type(MANAGER), "getInstance")); }

    private Collection<Object> live() throws ReflectiveOperationException { return ReflectionUtil.cast(Objects.requireNonNull(AdapterReflect.call(manager(), periodic ? "getPeriodicOffers" : "getStaticOffers"))); }

    private void changed() throws ReflectiveOperationException { AdapterReflect.call(manager(), periodic ? "shufflePeriodicOffers" : "recompileOffers"); }

    @Nullable private static Object side(JsonObject entry, String item, String fluid, String where, boolean expand) {
        if (!expand && entry.has(fluid)) { return AdapterJson.fluidText(entry, fluid, where); }
        if (entry.has(item)) { return expand ? ingredient(entry, item, where) : AdapterJson.item(entry, item, where); }
        if (entry.has(fluid)) { return AdapterJson.fluidText(entry, fluid, where); }
        return AdapterJson.fail(where, item + " or " + fluid + " is missing");
    }

    @Nullable private static Ingredient ingredient(JsonObject entry, String member, String where) {
        String text = Json.text(entry.get(member));
        return text == null ? AdapterJson.fail(where, member + " must be an item or an #ore name") : AdapterIngredients.ingredient(text, where);
    }

    @Override public List<Object> entries() throws ReflectiveOperationException { return new ArrayList<>(live()); }

    @Override public List<Object> inputs(Object entry) throws ReflectiveOperationException { return AdapterReflect.single(entry, "getInput"); }

    @Override public List<Object> outputs(Object entry) throws ReflectiveOperationException { return AdapterReflect.single(entry, "getOutput"); }

    @Override public int remove(Object entry) throws ReflectiveOperationException {
        int index = 0;
        for (Iterator<Object> each = live().iterator(); each.hasNext(); index++) {
            if (each.next() != entry) { continue; }
            each.remove();
            changed();
            return index;
        }
        return -1;
    }

    @Override public void restore(Object entry, int index) throws ReflectiveOperationException {
        Collection<Object> live = live();
        List<Object> ordered = new ArrayList<>(live);
        ordered.add(Math.min(index, ordered.size()), entry);
        live.clear();
        live.addAll(ordered);
        changed();
    }

    @Override public void add(JsonObject entry, String where) throws ReflectiveOperationException {
        Json.unknownKeys(entry, where, KEYS);
        Object input = side(entry, "input", "fluid_input", where, true);
        Object output = side(entry, "output", "fluid_output", where, false);
        if (input == null || output == null) { return; }
        List<Object> given = new ArrayList<>();
        if (input instanceof FluidStack) { given.add(input); }
        else { for (ItemStack stack : ((Ingredient) input).getMatchingStacks()) { given.add(stack.copy()); } }
        Collection<Object> live = live();
        for (Object each : given) {
            Object offer = AdapterReflect.create(AdapterReflect.type(OFFER), each, output);
            if (!periodic || !live.contains(offer)) { live.add(offer); }
        }
        changed();
    }
}
