package mctmods.resourcedatapackloader.common.pack.definitions.entities;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import net.minecraft.inventory.EntityEquipmentSlot;

public final class MobSwitchDef {
    public static final MobSwitchDef NONE = new MobSwitchDef("", "", Collections.emptyList(), Collections.emptyList(), 1.0F, 1.0F, 1.0F, Collections.emptyMap(), false, Collections.emptyMap(), false, Collections.emptyList());
    public final String owner;
    public final String name;
    public final List<String> entities;
    public final List<String> except;
    public final float health;
    public final float damage;
    public final float speed;
    public final Map<EntityEquipmentSlot, Gear> equipment;
    public final boolean fireImmune;
    public final Map<String, Integer> effects;
    public final boolean vanish;
    public final List<String> targets;

    public MobSwitchDef(String owner, String name, List<String> entities, List<String> except, float health, float damage, float speed, Map<EntityEquipmentSlot, Gear> equipment, boolean fireImmune, Map<String, Integer> effects, boolean vanish, List<String> targets) {
        this.owner = owner;
        this.name = name;
        this.entities = Collections.unmodifiableList(entities);
        this.except = Collections.unmodifiableList(except);
        this.health = health;
        this.damage = damage;
        this.speed = speed;
        this.equipment = Collections.unmodifiableMap(equipment);
        this.fireImmune = fireImmune;
        this.effects = Collections.unmodifiableMap(effects);
        this.vanish = vanish;
        this.targets = Collections.unmodifiableList(targets);
    }

    public static final class Gear {
        public final String item;
        public final float chance;

        public Gear(String item, float chance) {
            this.item = item;
            this.chance = chance;
        }
    }
}
