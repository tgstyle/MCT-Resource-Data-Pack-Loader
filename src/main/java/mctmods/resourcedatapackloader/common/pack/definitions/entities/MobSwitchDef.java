package mctmods.resourcedatapackloader.common.pack.definitions.entities;

import java.util.List;
import java.util.Map;

public record MobSwitchDef(String owner, String name, List<String> entities, List<String> except, float health, float damage, float speed, Map<String, Gear> equipment, boolean fireImmune, Map<String, Integer> effects, Pool pool, boolean vanish, List<String> targets) {
    public static final MobSwitchDef NONE = new MobSwitchDef("", "", List.of(), List.of(), 1.0F, 1.0F, 1.0F, Map.of(), false, Map.of(), Pool.NONE, false, List.of());

    public record Gear(String item, float chance) {}

    public record Pick(String potion, int amplifier, int weight) {}

    public record Pool(float chance, List<Pick> picks) {
        public static final Pool NONE = new Pool(1.0F, List.of());

        public int total() {
            int sum = 0;
            for (Pick pick : picks) { sum += pick.weight(); }
            return sum;
        }
    }
}
