package mctmods.resourcedatapackloader.common.pack.definitions.entities;

import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.EquipmentSlot;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public final class MobSwitchDef {
    public static final MobSwitchDef NONE = new MobSwitchDef("", "");
    public final String owner;
    public final String name;
    public final Set<Identifier> ids = new LinkedHashSet<>();
    public final Set<String> kinds = new LinkedHashSet<>();
    public final Set<Identifier> exceptIds = new LinkedHashSet<>();
    public final Set<String> exceptKinds = new LinkedHashSet<>();
    public final Map<EquipmentSlot, Gear> equipment = new LinkedHashMap<>();
    public final Map<String, Integer> effects = new LinkedHashMap<>();
    public Pool pool = Pool.NONE;
    public final Set<String> targets = new LinkedHashSet<>();
    public boolean fireImmune;
    public boolean vanish;
    public float health = 1.0F;
    public float damage = 1.0F;
    public float speed = 1.0F;

    public MobSwitchDef(String owner, String name) {
        this.owner = owner;
        this.name = name;
    }

    public record Gear(Identifier item, float chance) {}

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
