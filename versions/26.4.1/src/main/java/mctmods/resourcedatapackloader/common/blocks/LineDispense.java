package mctmods.resourcedatapackloader.common.blocks;

import mctmods.resourcedatapackloader.common.blocks.dispense.FluidDispense;
import mctmods.resourcedatapackloader.common.blocks.dispense.NoneDispense;
import mctmods.resourcedatapackloader.common.blocks.dispense.PlaceDispense;
import mctmods.resourcedatapackloader.common.blocks.dispense.RuleDispense;
import mctmods.resourcedatapackloader.common.blocks.dispense.ShootDispense;
import mctmods.resourcedatapackloader.common.fireworks.LaunchDispense;
import mctmods.resourcedatapackloader.common.util.ItemHolders;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.function.UnaryOperator;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponentMap;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.dispenser.DispenseBehavior;
import net.minecraft.core.dispenser.DropItemDispenseBehavior;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.event.DefaultDataComponentsBoundEvent;
import net.neoforged.neoforge.transfer.fluid.DispenseFluidContainer;

public final class LineDispense {
    private static final Map<Item, List<DispenseBehavior>> BASE = new LinkedHashMap<>();
    private static final Map<Item, UnaryOperator<DispenseAction>> CHOSEN = new LinkedHashMap<>();
    private static final Map<Item, Optional<Holder<List<DispenseBehavior>>>> ORIGINAL = new HashMap<>();

    private LineDispense() {}

    public static void restore() {
        List<Item> touched = new ArrayList<>(CHOSEN.keySet());
        CHOSEN.clear();
        touched.forEach(LineDispense::bind);
    }

    public static DispenseAction action(DispenseSpec spec) { return run(behaviors(spec)); }

    public static void install(Item item, UnaryOperator<DispenseAction> over) {
        CHOSEN.put(item, over);
        bind(item);
    }

    private static DispenseAction run(List<DispenseBehavior> behaviors) { return (source, stack) -> DispenseBehavior.dispense(behaviors, source, stack); }

    public static void launch(Item item) {
        BASE.put(item, List.of(new LaunchDispense(item)));
        bind(item);
    }

    public static void container(Item item) {
        BASE.put(item, List.of(DispenseFluidContainer.getInstance()));
        bind(item);
    }

    public static void componentsBound(DefaultDataComponentsBoundEvent event) {
        if (!event.shouldUpdateStaticData()) { return; }
        ORIGINAL.clear();
        Set<Item> held = new LinkedHashSet<>(BASE.keySet());
        held.addAll(CHOSEN.keySet());
        held.forEach(LineDispense::bind);
    }

    private static List<DispenseBehavior> behaviors(DispenseSpec spec) {
        DispenseBehavior drop = DropItemDispenseBehavior.INSTANCE;
        return switch (spec.action()) {
            case "place" -> List.of(new PlaceDispense(Optional.ofNullable(spec.state())), drop);
            case "shoot" -> List.of(new ShootDispense(Objects.requireNonNull(spec.entity()), spec.speed(), spec.inaccuracy()), drop);
            case "fluid" -> List.of(FluidDispense.INSTANCE, drop);
            case "none" -> List.of(NoneDispense.INSTANCE);
            default -> List.of(drop);
        };
    }

    private static void bind(Item item) {
        Holder.Reference<Item> holder = ItemHolders.of(item);
        if (!holder.areComponentsBound()) { return; }
        Optional<Holder<List<DispenseBehavior>>> original = ORIGINAL.computeIfAbsent(item, ignored -> Optional.ofNullable(item.components().get(DataComponents.DISPENSE_BEHAVIOR)));
        List<DispenseBehavior> wanted = BASE.get(item);
        UnaryOperator<DispenseAction> over = CHOSEN.get(item);
        if (over != null) {
            List<DispenseBehavior> earlier = wanted != null ? wanted : original.map(Holder::value).orElse(List.of());
            wanted = List.of(new RuleDispense(over.apply(run(earlier))));
        }
        DataComponentMap.Builder builder = DataComponentMap.builder().addAll(item.components());
        builder.set(DataComponents.DISPENSE_BEHAVIOR, wanted == null ? original.orElse(null) : Holder.direct(wanted));
        holder.bindComponents(builder.build());
    }
}
