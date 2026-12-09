package mctmods.resourcedatapackloader.common.util;

import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.concurrent.Registered;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import javax.annotation.Nullable;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraftforge.registries.ForgeRegistries;

public final class ContentAttributes {
    private static final Map<String, Attribute> ATTRIBUTES = new HashMap<>();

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

    private static void put(String name, Attribute attribute) {
        ATTRIBUTES.put(key(name), attribute);
        ATTRIBUTES.put(key("generic." + name), attribute);
    }

    @Nullable public static Attribute lookup(String name) {
        Attribute attribute = ATTRIBUTES.get(key(name));
        if (attribute != null) { return attribute; }
        return Registered.find(ForgeRegistries.ATTRIBUTES, ResourceLocation.tryParse(name));
    }

    @Nullable public static Attribute find(String name, Object context) {
        Attribute attribute = lookup(name);
        if (attribute != null) { return attribute; }
        ContentLog.LOGGER.error("Unknown attribute '{}' in {}, skipping that modifier. Known names are {} or a registry id such as minecraft:generic.attack_damage", name, context, ATTRIBUTES.keySet());
        return null;
    }

    @Nullable public static AttributeInstance instance(LivingEntity mob, String name, Object context) {
        Attribute attribute = find(name, context);
        if (attribute == null) { return null; }
        return mob.getAttribute(attribute);
    }

    public static void replace(AttributeInstance instance, UUID id, String name, double amount, AttributeModifier.Operation operation, boolean saved) {
        instance.removeModifier(id);
        AttributeModifier modifier = new AttributeModifier(id, name, amount, operation);
        if (saved) { instance.addPermanentModifier(modifier); }
        else { instance.addTransientModifier(modifier); }
    }

    private static String key(String name) { return name.replace("_", "").toLowerCase(Locale.ROOT); }
}
