package mctmods.resourcedatapackloader.core.integration.lazyae2;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import javax.annotation.Nullable;

enum LazyAE2Machine {
    AGGREGATOR("aggregator", "AggRecipe", "inputs", "output"),
    CENTRIFUGE("centrifuge", "PurifyRecipe", "input", "output"),
    ENERGIZER("energizer", "EnergizeRecipe", "input", "output", "energy"),
    ETCHER("etcher", "EtchRecipe", "input", "top", "bottom", "output");

    final String machine;
    final String recipe;
    final List<String> keys;

    LazyAE2Machine(String machine, String recipe, String... keys) {
        this.machine = machine;
        this.recipe = recipe;
        this.keys = Collections.unmodifiableList(Arrays.asList(keys));
    }

    @Nullable static LazyAE2Machine named(String machine) {
        for (LazyAE2Machine each : values()) {
            if (each.machine.equals(machine)) { return each; }
        }
        return null;
    }
}
