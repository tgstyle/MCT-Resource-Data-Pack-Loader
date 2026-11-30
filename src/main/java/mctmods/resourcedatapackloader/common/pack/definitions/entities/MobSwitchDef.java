package mctmods.resourcedatapackloader.common.pack.definitions.entities;

import java.util.List;
import java.util.Map;

public record MobSwitchDef(String owner, String name, List<String> entities, List<String> except, float health, float damage, float speed, Map<String, Gear> equipment, boolean fireImmune, Map<String, Integer> effects, boolean vanish, List<String> targets) {
    public static final MobSwitchDef NONE = new MobSwitchDef("", "", List.of(), List.of(), 1.0F, 1.0F, 1.0F, Map.of(), false, Map.of(), false, List.of());

    public record Gear(String item, float chance) {}
}
