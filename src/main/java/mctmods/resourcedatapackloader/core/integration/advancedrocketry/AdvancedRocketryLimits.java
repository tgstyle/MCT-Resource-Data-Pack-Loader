package mctmods.resourcedatapackloader.core.integration.advancedrocketry;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;

final class AdvancedRocketryLimits {
    private static final int ANY = Integer.MAX_VALUE;
    private static final int[] NONE = {0, 0, 0, 0};
    private static final int[] FREE = {0, ANY, 0, ANY};
    private static final Map<String, Rule> RULES = rules();

    private AdvancedRocketryLimits() {}

    private static final class Rule {
        private final int[] items;
        private final int[] fluids;
        private final int hatches;
        private final boolean blocksOnly;

        private Rule(int[] items, int[] fluids, int hatches, boolean blocksOnly) {
            this.items = items;
            this.fluids = fluids;
            this.hatches = hatches;
            this.blocksOnly = blocksOnly;
        }
    }

    private static Map<String, Rule> rules() {
        Map<String, Rule> found = new HashMap<>();
        found.put("centrifuge", new Rule(new int[] {0, 0, 0, 12}, new int[] {1, 1, 0, 4}, ANY, false));
        found.put("chemical_reactor", new Rule(new int[] {0, 8, 0, 4}, new int[] {0, 2, 0, 1}, ANY, false));
        found.put("crystallizer", new Rule(new int[] {0, 4, 0, 4}, new int[] {0, 1, 0, 1}, ANY, false));
        found.put("cutting_machine", new Rule(new int[] {1, 4, 1, 4}, NONE, ANY, false));
        found.put("arc_furnace", new Rule(FREE, FREE, 11, false));
        found.put("electrolyser", new Rule(NONE, new int[] {1, 1, 1, 2}, ANY, false));
        found.put("lathe", new Rule(new int[] {1, 4, 1, 4}, NONE, ANY, false));
        found.put("precision_assembler", new Rule(FREE, FREE, 6, false));
        found.put("laser_etcher", new Rule(new int[] {1, 4, 1, 4}, NONE, ANY, false));
        found.put("rolling_machine", new Rule(new int[] {0, 4, 1, 4}, new int[] {0, 1, 0, 0}, ANY, false));
        found.put("plate_press", new Rule(new int[] {1, 1, 1, 1}, NONE, ANY, true));
        return Collections.unmodifiableMap(found);
    }

    @Nullable static String problem(String machine, List<List<ItemStack>> inputs, int outputs, int fluidInputs, int fluidOutputs) {
        Rule rule = RULES.get(machine);
        if (rule == null) { return null; }
        String wrong = outside("item inputs", inputs.size(), rule.items[0], rule.items[1]);
        if (wrong == null) { wrong = outside("item outputs", outputs, rule.items[2], rule.items[3]); }
        if (wrong == null) { wrong = outside("fluid inputs", fluidInputs, rule.fluids[0], rule.fluids[1]); }
        if (wrong == null) { wrong = outside("fluid outputs", fluidOutputs, rule.fluids[2], rule.fluids[3]); }
        if (wrong != null) { return wrong; }
        int needed = (int) (Math.ceil(inputs.size() / 4.0) + Math.ceil(outputs / 4.0) + fluidInputs + fluidOutputs);
        if (needed > rule.hatches) { return machine + " accepts " + rule.hatches + " hatches, this recipe needs " + needed; }
        if (rule.blocksOnly && !blocks(inputs)) { return machine + " inputs must be blocks"; }
        return null;
    }

    @Nullable private static String outside(String what, int count, int least, int most) {
        if (count >= least && count <= most) { return null; }
        return what + " must number " + least + (most == ANY ? " or more" : " to " + most) + ", got " + count;
    }

    private static boolean blocks(List<List<ItemStack>> inputs) {
        for (List<ItemStack> slot : inputs) {
            for (ItemStack stack : slot) {
                if (!(stack.getItem() instanceof ItemBlock)) { return false; }
            }
        }
        return true;
    }
}
