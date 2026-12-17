package mctmods.resourcedatapackloader.core.integration.astralsorcery;

import mctmods.resourcedatapackloader.core.util.ReflectionUtil;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;

final class AstralPerkState {
    private static final String MODIFIER = "hellfirepvp.astralsorcery.common.constellation.perk.attribute.PerkAttributeModifier";
    private static final String OWNER = "hellfirepvp.astralsorcery.common.constellation.perk.attribute.AttributeModifierPerk";

    private static final class Saved {
        final Field field;
        final Object owner;
        final Object value;

        Saved(Field field, Object owner, Object value) {
            this.field = field;
            this.owner = owner;
            this.value = value;
        }
    }

    private final List<Saved> saved = new ArrayList<>();

    private AstralPerkState() {}

    static AstralPerkState of(Object perk) throws ReflectiveOperationException {
        AstralPerkState state = new AstralPerkState();
        state.take(perk, AdapterReflect.type(AstralPerkTree.PERK));
        return state;
    }

    static void scale(Object perk, double factor) throws ReflectiveOperationException {
        Method method = AdapterReflect.type(AstralPerkTree.PERK).getDeclaredMethod("applyEffectMultiplier", double.class);
        method.setAccessible(true);
        method.invoke(perk, factor);
    }

    static void forgetConverted(Object perk) throws ReflectiveOperationException {
        Class<?> owner = AdapterReflect.type(OWNER);
        if (!owner.isInstance(perk)) { return; }
        Field cache = AdapterReflect.access(AdapterReflect.type(MODIFIER), "cachedConverters");
        Collection<Object> modifiers = ReflectionUtil.cast(AdapterReflect.access(owner, "typeModifierList").get(perk));
        for (Object modifier : modifiers) { ((Map<?, ?>) cache.get(modifier)).clear(); }
    }

    void restore() throws ReflectiveOperationException {
        for (Saved each : saved) { each.field.set(each.owner, each.value); }
    }

    private void take(Object owner, Class<?> stop) throws ReflectiveOperationException {
        for (Class<?> level = owner.getClass(); level != null && level != stop && level != Object.class; level = level.getSuperclass()) {
            for (Field field : level.getDeclaredFields()) {
                if (Modifier.isStatic(field.getModifiers()) || Modifier.isFinal(field.getModifiers())) { continue; }
                field.setAccessible(true);
                if (field.getType().isPrimitive()) { saved.add(new Saved(field, owner, field.get(owner))); }
                else { nested(field.get(owner)); }
            }
        }
    }

    private void nested(@Nullable Object value) throws ReflectiveOperationException {
        if (value instanceof Collection) {
            for (Object each : (Collection<?>) value) { modifier(each); }
        }
        else { modifier(value); }
    }

    private void modifier(@Nullable Object value) throws ReflectiveOperationException {
        if (value != null && AdapterReflect.type(MODIFIER).isInstance(value)) { take(value, Object.class); }
    }
}
