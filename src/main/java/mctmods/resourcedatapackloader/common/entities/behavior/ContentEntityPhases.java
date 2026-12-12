package mctmods.resourcedatapackloader.common.entities.behavior;

import mctmods.resourcedatapackloader.common.pack.definitions.entities.BossBarDef;
import mctmods.resourcedatapackloader.common.pack.definitions.entities.EntityVariantDef;
import mctmods.resourcedatapackloader.common.pack.definitions.entities.PhaseDef;
import mctmods.resourcedatapackloader.common.util.ContentAttributes;
import mctmods.resourcedatapackloader.common.scripts.ScriptEventHandlers;
import mctmods.resourcedatapackloader.common.util.entity.AiTasks;
import mctmods.resourcedatapackloader.common.scripts.call.RunSpec;
import mctmods.resourcedatapackloader.core.util.ContentLog;

import java.nio.charset.StandardCharsets;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import javax.annotation.Nullable;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.ai.EntityAITasks;
import net.minecraft.entity.ai.attributes.IAttributeInstance;
import net.minecraft.server.MinecraftServer;

public final class ContentEntityPhases {
    private static final String MODIFIER = "rdpl phase";
    private static final Map<UUID, State> STATES = new HashMap<>();

    private static final class State {
        int current = -1;
        List<EntityAITasks.EntityAITaskEntry> tasksAdded = Collections.emptyList();
        List<EntityAITasks.EntityAITaskEntry> tasksDropped = Collections.emptyList();
        List<EntityAITasks.EntityAITaskEntry> targetsAdded = Collections.emptyList();
        List<EntityAITasks.EntityAITaskEntry> targetsDropped = Collections.emptyList();
    }

    private ContentEntityPhases() {}

    public static void join(Entity entity) { STATES.put(entity.getUniqueID(), new State()); }

    @Nullable static BossBarDef bar(EntityLivingBase living, EntityVariantDef def) {
        State state = STATES.get(living.getUniqueID());
        if (state == null || state.current < 0) { return def.combat.bossBar; }
        BossBarDef phased = def.phases.get(state.current).bossBar;
        return phased == null ? def.combat.bossBar : phased;
    }

    public static void tick(EntityLiving living, EntityVariantDef def) {
        UUID id = living.getUniqueID();
        State state = STATES.get(id);
        if (state == null) { return; }
        if (!living.isEntityAlive()) {
            STATES.remove(id);
            return;
        }
        float fraction = MobStats.health(living);
        int target = -1;
        for (int i = 0; i < def.phases.size(); i++) {
            PhaseDef phase = def.phases.get(i);
            if (fraction < phase.below && (phase.when == null || !phase.when.failsForMob(living))) { target = i; }
        }
        int was = state.current;
        if (target == was) { return; }
        BossBarDef shown = bar(living, def);
        if (was >= 0) { leave(living, def.phases.get(was), state); }
        if (target >= 0) { enter(living, def, def.phases.get(target), state); }
        state.current = target;
        if (bar(living, def) != shown) { ContentEntityBars.drop(id); }
        if (ContentLog.LOGGER.debugEnabled()) { report(living, def, target, was); }
        announce(living, def, was, target);
    }

    private static void announce(EntityLiving living, EntityVariantDef def, int was, int target) {
        if (was >= 0) { run(living, def.phases.get(was).leaveRuns, "Leaving phase " + (was + 1) + " of " + def.registryName, was + 1, false); }
        if (target >= 0) { run(living, def.phases.get(target).runs, "Entering phase " + (target + 1) + " of " + def.registryName, target + 1, true); }
        ScriptEventHandlers.entityPhase(living, was + 1, target + 1);
    }

    private static void run(EntityLiving living, RunSpec spec, String label, int phase, boolean entering) {
        if (spec == RunSpec.empty()) { return; }
        Map<String, Object> bindings = new HashMap<>();
        bindings.put("entity", living);
        bindings.put("phase", phase);
        bindings.put("entering", entering);
        spec.runAs(living, label, bindings);
    }

    public static void sweep(MinecraftServer server) {
        STATES.keySet().removeIf(id -> {
            Entity entity = server.getEntityFromUuid(id);
            return entity == null || entity.isDead;
        });
    }

    private static UUID modifierId(IAttributeInstance instance) { return UUID.nameUUIDFromBytes((MODIFIER + " " + instance.getAttribute().getName()).getBytes(StandardCharsets.UTF_8)); }

    private static void enter(EntityLiving living, EntityVariantDef def, PhaseDef phase, State state) {
        for (Map.Entry<String, Double> entry : phase.attributes.entrySet()) {
            IAttributeInstance instance = ContentAttributes.instance(living.getAttributeMap(), entry.getKey(), "a phase of " + def.registryName + ", which " + def.base + " does not carry either");
            if (instance == null) { continue; }
            ContentAttributes.replace(instance, modifierId(instance), MODIFIER, entry.getValue() - instance.getBaseValue(), 0, false);
        }
        List<EntityAITasks.EntityAITaskEntry> tasksBefore = AiTasks.entries(living.tasks);
        List<EntityAITasks.EntityAITaskEntry> targetsBefore = AiTasks.entries(living.targetTasks);
        ContentTasks.apply(living, def, phase.tasks);
        if (living instanceof EntityCreature) { ContentEntityBehavior.special((EntityCreature) living, phase.charges && !def.combat.charges, phase.pounces && !def.combat.pounces, phase.gusts && !def.combat.gusts, phase.gustPower); }
        List<EntityAITasks.EntityAITaskEntry> tasksAfter = AiTasks.entries(living.tasks);
        List<EntityAITasks.EntityAITaskEntry> targetsAfter = AiTasks.entries(living.targetTasks);
        state.tasksAdded = AiTasks.missing(tasksAfter, tasksBefore);
        state.tasksDropped = AiTasks.missing(tasksBefore, tasksAfter);
        state.targetsAdded = AiTasks.missing(targetsAfter, targetsBefore);
        state.targetsDropped = AiTasks.missing(targetsBefore, targetsAfter);
    }

    private static void leave(EntityLiving living, PhaseDef phase, State state) {
        for (String name : phase.attributes.keySet()) {
            IAttributeInstance instance = ContentAttributes.instance(living.getAttributeMap(), name);
            if (instance != null) { instance.removeModifier(modifierId(instance)); }
        }
        AiTasks.undo(living.tasks, state.tasksAdded, state.tasksDropped);
        AiTasks.undo(living.targetTasks, state.targetsAdded, state.targetsDropped);
        state.tasksAdded = Collections.emptyList();
        state.tasksDropped = Collections.emptyList();
        state.targetsAdded = Collections.emptyList();
        state.targetsDropped = Collections.emptyList();
    }

    private static void report(EntityLiving living, EntityVariantDef def, int target, int was) {
        StringBuilder values = new StringBuilder();
        for (String name : def.phases.get(Math.max(target, was)).attributes.keySet()) {
            IAttributeInstance instance = ContentAttributes.instance(living.getAttributeMap(), name);
            if (instance != null) { values.append(' ').append(name).append('=').append(instance.getAttributeValue()); }
        }
        ContentLog.LOGGER.debug("Entity variant {} at {} {}:{}, {} tasks, {} targets", def.registryName, ContentLog.at(living),
                target >= 0 ? "enters phase " + (target + 1) + " of " + def.phases.size() : "returns to its base", values, living.tasks.taskEntries.size(), living.targetTasks.taskEntries.size());
    }
}
