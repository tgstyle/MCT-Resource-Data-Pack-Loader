package mctmods.resourcedatapackloader.common.util;

import mctmods.resourcedatapackloader.common.entities.ContentEntities;
import mctmods.resourcedatapackloader.common.pack.definitions.entities.EntityVariantDef;
import mctmods.resourcedatapackloader.common.pack.definitions.entities.PhaseDef;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.concurrent.Registered;

import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import javax.annotation.Nullable;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.attributes.RangedAttribute;
import net.neoforged.neoforge.registries.RegisterEvent;

public final class ContentAttributes {
    private static final Map<String, Holder<Attribute>> ATTRIBUTES = new HashMap<>();
    static Map<String, Holder<Attribute>> OWN = new HashMap<>();

    private ContentAttributes() {}

    static {
        put("maxHealth", Attributes.MAX_HEALTH);
        put("followRange", Attributes.FOLLOW_RANGE);
        put("knockbackResistance", Attributes.KNOCKBACK_RESISTANCE);
        put("movementSpeed", Attributes.MOVEMENT_SPEED);
        put("flyingSpeed", Attributes.FLYING_SPEED);
        put("attackDamage", Attributes.ATTACK_DAMAGE);
        put("attackSpeed", Attributes.ATTACK_SPEED);
        put("attackKnockback", Attributes.ATTACK_KNOCKBACK);
        put("armor", Attributes.ARMOR);
        put("armorToughness", Attributes.ARMOR_TOUGHNESS);
        put("luck", Attributes.LUCK);
    }

    private static void put(String name, Holder<Attribute> attribute) {
        ATTRIBUTES.put(key(name), attribute);
        ATTRIBUTES.put(key("generic." + name), attribute);
    }

    public static void registerOwn(RegisterEvent.RegisterHelper<Attribute> helper) {
        Set<String> names = new LinkedHashSet<>();
        for (EntityVariantDef def : ContentEntities.variants()) {
            names.addAll(def.attributes().keySet());
            for (PhaseDef phase : def.phases()) { names.addAll(phase.attributes().keySet()); }
        }
        for (String name : names) {
            ResourceLocation id = name.indexOf(':') > 0 ? ResourceLocation.tryParse(name) : null;
            if (id == null || BuiltInRegistries.ATTRIBUTE.containsKey(id)) { continue; }
            helper.register(id, new RangedAttribute("attribute.name." + id.getNamespace() + "." + id.getPath(), 0.0, -Double.MAX_VALUE, Double.MAX_VALUE));
            Holder<Attribute> holder = Registered.holder(BuiltInRegistries.ATTRIBUTE, id);
            if (holder != null) { OWN.put(name, holder); }
        }
    }

    @Nullable public static Holder<Attribute> lookup(String name) {
        Holder<Attribute> attribute = ATTRIBUTES.get(key(name));
        if (attribute != null) { return attribute; }
        attribute = OWN.get(name);
        if (attribute != null) { return attribute; }
        return Registered.holder(BuiltInRegistries.ATTRIBUTE, ResourceLocation.tryParse(name));
    }

    @Nullable public static Holder<Attribute> find(String name, Object context) {
        Holder<Attribute> attribute = lookup(name);
        if (attribute != null) { return attribute; }
        ContentLog.LOGGER.error("Unknown attribute '{}' in {}, skipping that modifier. Known names are {} or a registry id such as minecraft:generic.attack_damage", name, context, ATTRIBUTES.keySet());
        return null;
    }

    @Nullable public static AttributeInstance instance(LivingEntity mob, String name, Object context) {
        Holder<Attribute> attribute = find(name, context);
        if (attribute == null) { return null; }
        return mob.getAttribute(attribute);
    }

    public static void replace(AttributeInstance instance, ResourceLocation id, double amount, AttributeModifier.Operation operation, boolean saved) {
        instance.removeModifier(id);
        AttributeModifier modifier = new AttributeModifier(id, amount, operation);
        if (saved) { instance.addPermanentModifier(modifier); }
        else { instance.addTransientModifier(modifier); }
    }

    private static String key(String name) { return name.replace("_", "").toLowerCase(Locale.ROOT); }
}
