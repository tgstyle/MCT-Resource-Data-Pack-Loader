package mctmods.resourcedatapackloader.common.entities.behavior;

import mctmods.resourcedatapackloader.ResourceDataPackLoader;
import mctmods.resourcedatapackloader.common.pack.definitions.entities.BossBarDef;
import mctmods.resourcedatapackloader.common.pack.definitions.entities.EntityVariantDef;
import mctmods.resourcedatapackloader.common.pack.definitions.entities.PhaseDef;
import mctmods.resourcedatapackloader.common.scripts.ScriptEventHandlers;
import mctmods.resourcedatapackloader.common.scripts.call.RunSpec;
import mctmods.resourcedatapackloader.common.util.ContentAttributes;
import mctmods.resourcedatapackloader.common.util.entity.Goals;
import mctmods.resourcedatapackloader.core.util.ContentLog;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import javax.annotation.Nullable;
import net.minecraft.core.Holder;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.goal.WrappedGoal;

public final class ContentEntityPhases {
    private static final Map<UUID, State> STATES = new HashMap<>();

    private static final class State {
        int current = -1;
        List<WrappedGoal> goalsAdded = List.of();
        List<WrappedGoal> goalsDropped = List.of();
        List<WrappedGoal> targetsAdded = List.of();
        List<WrappedGoal> targetsDropped = List.of();
    }

    private ContentEntityPhases() {}

    public static void join(Entity entity) { STATES.put(entity.getUUID(), new State()); }

    public static void drop(Entity entity) { STATES.remove(entity.getUUID()); }

    @Nullable static BossBarDef bar(LivingEntity living, EntityVariantDef def) {
        State state = STATES.get(living.getUUID());
        if (state == null || state.current < 0) { return def.bossBar(); }
        BossBarDef phased = def.phases().get(state.current).bossBar();
        return phased == null ? def.bossBar() : phased;
    }

    public static void tick(Mob mob, EntityVariantDef def) {
        State state = STATES.get(mob.getUUID());
        if (state == null) { return; }
        if (!mob.isAlive()) {
            drop(mob);
            return;
        }
        float fraction = MobStats.health(mob);
        int target = -1;
        for (int i = 0; i < def.phases().size(); i++) {
            PhaseDef phase = def.phases().get(i);
            if (fraction < phase.below() && (phase.when() == null || !phase.when().failsForMob(mob))) { target = i; }
        }
        int was = state.current;
        if (target == was) { return; }
        BossBarDef shown = bar(mob, def);
        if (was >= 0) { leave(mob, def, def.phases().get(was), state); }
        if (target >= 0) { enter(mob, def, def.phases().get(target), state); }
        state.current = target;
        if (bar(mob, def) != shown) { ContentEntityBars.drop(mob); }
        report(mob, def, target, was);
        announce(mob, def, was, target);
    }

    private static void announce(Mob mob, EntityVariantDef def, int was, int target) {
        if (was >= 0) { run(mob, def.phases().get(was).leaveRuns(), "Leaving phase " + (was + 1) + " of " + def.key(), was + 1, false); }
        if (target >= 0) { run(mob, def.phases().get(target).runs(), "Entering phase " + (target + 1) + " of " + def.key(), target + 1, true); }
        ScriptEventHandlers.entityPhase(mob, was + 1, target + 1);
    }

    private static void run(Mob mob, RunSpec spec, String label, int phase, boolean entering) {
        if (spec == RunSpec.empty()) { return; }
        Map<String, Object> bindings = new HashMap<>();
        bindings.put("entity", mob);
        bindings.put("phase", phase);
        bindings.put("entering", entering);
        spec.runAs(mob, label, bindings);
    }

    private static Identifier modifierId(Holder<Attribute> attribute) { return ResourceDataPackLoader.id("phase/" + attribute.getRegisteredName().replace(':', '/')); }

    private static void enter(Mob mob, EntityVariantDef def, PhaseDef phase, State state) {
        for (Map.Entry<String, Double> entry : phase.attributes().entrySet()) {
            AttributeInstance instance = ContentAttributes.instance(mob, entry.getKey(), def.key());
            if (instance == null) {
                if (ContentAttributes.lookup(entry.getKey()) != null) { ContentLog.LOGGER.error("Unknown attribute '{}' in a phase of {}, which {} does not carry either, skipping that modifier", entry.getKey(), def.key(), def.base()); }
                continue;
            }
            Identifier id = modifierId(instance.getAttribute());
            instance.removeModifier(id);
            instance.addTransientModifier(new AttributeModifier(id, entry.getValue() - instance.getBaseValue(), AttributeModifier.Operation.ADD_VALUE));
        }
        List<WrappedGoal> goalsBefore = Goals.entries(mob.goalSelector);
        List<WrappedGoal> targetsBefore = Goals.entries(mob.targetSelector);
        ContentTasks.apply(mob, def, phase.tasks());
        if (mob instanceof PathfinderMob creature) { ContentEntityBehavior.special(creature, phase.charges() && !def.combat().charges(), phase.pounces() && !def.combat().pounces(), phase.gusts() && !def.combat().gusts(), phase.gustPower()); }
        List<WrappedGoal> goalsAfter = Goals.entries(mob.goalSelector);
        List<WrappedGoal> targetsAfter = Goals.entries(mob.targetSelector);
        state.goalsAdded = Goals.missing(goalsAfter, goalsBefore);
        state.goalsDropped = Goals.missing(goalsBefore, goalsAfter);
        state.targetsAdded = Goals.missing(targetsAfter, targetsBefore);
        state.targetsDropped = Goals.missing(targetsBefore, targetsAfter);
    }

    private static void leave(Mob mob, EntityVariantDef def, PhaseDef phase, State state) {
        for (String name : phase.attributes().keySet()) {
            AttributeInstance instance = ContentAttributes.instance(mob, name, def.key());
            if (instance != null) { instance.removeModifier(modifierId(instance.getAttribute())); }
        }
        Goals.undo(mob.goalSelector, state.goalsAdded, state.goalsDropped);
        Goals.undo(mob.targetSelector, state.targetsAdded, state.targetsDropped);
        state.goalsAdded = List.of();
        state.goalsDropped = List.of();
        state.targetsAdded = List.of();
        state.targetsDropped = List.of();
    }

    private static void report(Mob mob, EntityVariantDef def, int target, int was) {
        if (!ContentLog.LOGGER.debugEnabled()) { return; }
        StringBuilder values = new StringBuilder();
        for (String name : def.phases().get(Math.max(target, was)).attributes().keySet()) {
            AttributeInstance instance = ContentAttributes.instance(mob, name, def.key());
            if (instance != null) { values.append(' ').append(name).append('=').append(instance.getValue()); }
        }
        ContentLog.LOGGER.debug("Entity variant {} at {}, {}, {} {}:{}, {} tasks, {} targets", def.key(), mob.getBlockX(), mob.getBlockY(), mob.getBlockZ(),
                target >= 0 ? "enters phase " + (target + 1) + " of " + def.phases().size() : "returns to its base", values, mob.goalSelector.getAvailableGoals().size(), mob.targetSelector.getAvailableGoals().size());
    }
}
