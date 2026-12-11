package mctmods.resourcedatapackloader.common.entities.behavior;

import mctmods.resourcedatapackloader.common.entities.ContentEntities;
import mctmods.resourcedatapackloader.common.entities.made.PackBehavior;
import mctmods.resourcedatapackloader.common.pack.definitions.entities.BrainDef;
import mctmods.resourcedatapackloader.common.pack.definitions.entities.EntityVariantDef;
import mctmods.resourcedatapackloader.common.pack.definitions.entities.TaskDef;
import mctmods.resourcedatapackloader.common.pack.loading.parsers.ContentParser;
import mctmods.resourcedatapackloader.core.util.ContentLog;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import com.mojang.datafixers.util.Pair;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import javax.annotation.Nullable;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.ActivityData;
import net.minecraft.world.entity.ai.Brain;
import net.minecraft.world.entity.ai.behavior.Behavior;
import net.minecraft.world.entity.ai.behavior.BehaviorControl;
import net.minecraft.world.entity.ai.memory.ExpirableValue;
import net.minecraft.world.entity.ai.memory.MemoryModuleType;
import net.minecraft.world.entity.ai.memory.MemorySlot;
import net.minecraft.world.entity.ai.memory.MemoryStatus;
import net.minecraft.world.entity.ai.sensing.Sensor;
import net.minecraft.world.entity.ai.sensing.SensorType;
import net.minecraft.world.entity.schedule.Activity;

public final class ContentBrains {
    private static final Map<EntityType<?>, Built> PROVIDERS = new ConcurrentHashMap<>();
    private static final Set<String> WARNED = ConcurrentHashMap.newKeySet();
    private static int generation;

    private ContentBrains() {}

    public record Kept(Brain<?> brain, int generation) {}

    private record Built(Brain.Provider<LivingEntity> provider, Set<MemoryModuleType<?>> memories) {}

    public static void reload() {
        PROVIDERS.clear();
        generation++;
    }

    public static boolean current(Kept kept, Mob mob) { return kept.brain() == mob.getBrain() && kept.generation() == generation; }

    @Nullable public static Brain<LivingEntity> made(Mob mob, Brain.Packed packed) {
        EntityVariantDef def = ContentEntities.def(mob.getType());
        if (def == null || def.type() == null || !def.type().brain || def.brain() == null) { return null; }
        Built built = PROVIDERS.computeIfAbsent(mob.getType(), _ -> built("Entity type " + def.key(), def.brain()));
        Brain<LivingEntity> brain = built.provider().makeBrain(mob, packed);
        for (MemoryModuleType<?> type : built.memories()) {
            if (brain.memories.putIfAbsent(type, MemorySlot.create()) == null) { restore(brain, packed, type); }
        }
        return brain;
    }

    public static void think(Mob mob, ServerLevel level) {
        if (!PackBehavior.type(mob).brain) { return; }
        Brain<LivingEntity> own = owned(mob.getBrain());
        own.tick(level, mob);
        own.setActiveActivityToFirstValid(level.isDarkOutside() ? List.of(Activity.FIGHT, Activity.REST, Activity.IDLE) : List.of(Activity.FIGHT, Activity.IDLE));
        mob.setAggressive(own.hasMemoryValue(MemoryModuleType.ATTACK_TARGET));
    }

    public static void apply(Mob mob, EntityVariantDef def) {
        Kept kept = ((IBrainKeeper) mob).rdpl$kept();
        if (!(mob.level() instanceof ServerLevel level) || def.brain() == null || def.type() != null || (kept != null && current(kept, mob))) { return; }
        if (byPriority(mob.getBrain()).isEmpty()) {
            ContentLog.LOGGER.error("{} sets brain, but {} thinks with goals, not a brain; use tasks", "Entity variant " + def.key(), EntityType.getKey(mob.getType()));
            return;
        }
        ((IBrainKeeper) mob).rdpl$keep(edit(mob, level, def));
    }

    @Nullable public static Kept refresh(Mob mob, ServerLevel level) {
        EntityVariantDef def = ContentEntities.def(mob);
        if (def == null || def.brain() == null || def.type() != null) {
            strip(mob, level);
            return null;
        }
        return edit(mob, level, def);
    }

    @Nullable private static Kept edit(Mob mob, ServerLevel level, EntityVariantDef def) {
        String owner = "Entity variant " + def.key();
        BrainDef wanted = def.brain();
        if (wanted == null) { return null; }
        Brain<?> brain = mob.getBrain();
        strip(mob, level);
        for (String name : wanted.memories()) { memory(owner, name).ifPresent(type -> brain.memories.putIfAbsent(type, MemorySlot.create())); }
        for (String name : wanted.sensors()) { sensor(owner, name).ifPresent(type -> sense(brain, type, mob)); }
        for (Map.Entry<String, List<TaskDef>> entry : wanted.activities().entrySet()) {
            Activity activity = ContentBehaviors.activity(entry.getKey()).orElseThrow();
            if (!brain.activityRequirements.containsKey(activity) && WARNED.add(owner + entry.getKey())) { ContentLog.LOGGER.warn("{} adds to the activity {}, which {} never enters, so those behaviors never run", owner, entry.getKey(), EntityType.getKey(mob.getType())); }
            for (TaskDef task : entry.getValue()) {
                if (task.remove()) { remove(brain, activity, task.name(), owner); }
            }
            for (Pair<Integer, BehaviorControl<LivingEntity>> pair : pairs(mob, owner, entry.getValue())) {
                register(brain, ContentBehaviors.MADE.get(pair.getSecond()).memories());
                register(brain, pair.getSecond().getRequiredMemories());
                byPriority(brain).computeIfAbsent(pair.getFirst(), _ -> new HashMap<>()).computeIfAbsent(activity, _ -> new LinkedHashSet<>()).add(pair.getSecond());
            }
        }
        ContentLog.LOGGER.debug("{} at {}, {}, {} edits its brain: {}", owner, mob.getBlockX(), mob.getBlockY(), mob.getBlockZ(), wanted.activities().keySet());
        return new Kept(brain, generation);
    }

    private static void strip(Mob mob, ServerLevel level) {
        long now = level.getGameTime();
        for (Map<Activity, Set<BehaviorControl<?>>> byActivity : byPriority(mob.getBrain()).values()) {
            for (Set<BehaviorControl<?>> held : byActivity.values()) {
                for (BehaviorControl<?> control : held) {
                    if (ContentBehaviors.MADE.containsKey(control) && control.getStatus() == Behavior.Status.RUNNING) { control(control).doStop(level, mob, now); }
                }
                held.removeIf(ContentBehaviors.MADE::containsKey);
            }
        }
    }

    public static void besideBrain(Mob mob, String owner) {
        if (byPriority(mob.getBrain()).isEmpty() || !WARNED.add(owner + "#tasks")) { return; }
        ContentLog.LOGGER.warn("{} adds tasks to {}, which thinks with a brain: the goals tick before the brain each tick and share its path and look, so a goal that walks and a brain walk overwrite each other", owner, EntityType.getKey(mob.getType()));
    }

    private static List<ActivityData<LivingEntity>> activities(Mob mob, String owner, BrainDef def) {
        List<ActivityData<LivingEntity>> activities = new ArrayList<>();
        for (Map.Entry<String, List<TaskDef>> entry : def.activities().entrySet()) {
            Activity activity = ContentBehaviors.activity(entry.getKey()).orElseThrow();
            ImmutableList<Pair<Integer, BehaviorControl<LivingEntity>>> pairs = pairs(mob, owner, entry.getValue());
            if (activity == Activity.FIGHT) {
                Set<Pair<MemoryModuleType<?>, MemoryStatus>> conditions = ImmutableSet.of(Pair.of(MemoryModuleType.ATTACK_TARGET, MemoryStatus.VALUE_PRESENT));
                Set<MemoryModuleType<?>> erase = ImmutableSet.of(MemoryModuleType.ATTACK_TARGET);
                activities.add(ActivityData.create(activity, pairs, conditions, erase));
            }
            else { activities.add(ActivityData.create(activity, pairs)); }
        }
        return activities;
    }

    private static ImmutableList<Pair<Integer, BehaviorControl<LivingEntity>>> pairs(Mob mob, String owner, List<TaskDef> tasks) {
        ImmutableList.Builder<Pair<Integer, BehaviorControl<LivingEntity>>> pairs = ImmutableList.builder();
        for (TaskDef task : tasks) {
            if (task.remove()) { continue; }
            ContentBehaviors.Kind kind = ContentBehaviors.KINDS.get(task.name().toLowerCase(Locale.ROOT));
            if (kind == null) { continue; }
            if (!kind.needs().isInstance(mob)) {
                ContentLog.LOGGER.error("{} asks for the behavior {}, which needs {}; {} is not one", owner, kind.name(), kind.needsName(), EntityType.getKey(mob.getType()));
                continue;
            }
            BehaviorControl<?> made = kind.maker().make(mob, task, owner);
            if (made == null) { continue; }
            ContentBehaviors.MADE.put(made, kind);
            pairs.add(Pair.of(task.priority(), control(made)));
        }
        return pairs.build();
    }

    private static void remove(Brain<?> brain, Activity activity, String name, String owner) {
        int removed = 0;
        for (Map<Activity, Set<BehaviorControl<?>>> byActivity : byPriority(brain).values()) {
            Set<BehaviorControl<?>> held = byActivity.get(activity);
            if (held == null) { continue; }
            int before = held.size();
            if ("*".equals(name)) { held.clear(); }
            else { held.removeIf(made -> named(made, name)); }
            removed += before - held.size();
        }
        if (removed == 0) { ContentLog.LOGGER.warn("{} removes {} from {}, which matched no behavior there; vanilla behaviors built inside a RunOne or declaratively are reached only by -*", owner, name, activity.getName()); }
    }

    private static boolean named(BehaviorControl<?> made, String name) {
        ContentBehaviors.Kind ours = ContentBehaviors.MADE.get(made);
        if (ours != null) { return ours.name().equals(name); }
        ContentBehaviors.Kind kind = ContentBehaviors.KINDS.get(name.toLowerCase(Locale.ROOT));
        return kind != null && kind.type() == made.getClass();
    }

    private static Built built(String owner, BrainDef def) {
        Set<MemoryModuleType<?>> memories = new LinkedHashSet<>();
        for (String name : def.memories()) { memory(owner, name).ifPresent(memories::add); }
        for (List<TaskDef> tasks : def.activities().values()) {
            for (TaskDef task : tasks) {
                ContentBehaviors.Kind kind = task.remove() ? null : ContentBehaviors.KINDS.get(task.name().toLowerCase(Locale.ROOT));
                if (kind != null) { memories.addAll(kind.memories()); }
            }
        }
        memories.add(MemoryModuleType.ATTACK_TARGET);
        List<SensorType<? extends Sensor<? super LivingEntity>>> sensors = new ArrayList<>();
        for (String name : def.sensors()) { sensor(owner, name).ifPresent(type -> sensors.add(sensing(type))); }
        return new Built(Brain.provider(sensors, body -> activities((Mob) body, owner, def)), Set.copyOf(memories));
    }

    private static <U> void restore(Brain<LivingEntity> brain, Brain.Packed packed, MemoryModuleType<U> type) {
        ExpirableValue<U> value = packed.memories().get(type);
        if (value == null) { return; }
        value.timeToLive().ifPresentOrElse(ttl -> brain.setMemoryWithExpiry(type, value.value(), ttl), () -> brain.setMemory(type, value.value()));
    }

    private static Optional<MemoryModuleType<?>> memory(String owner, String name) {
        Identifier id = ContentParser.location(name);
        Optional<MemoryModuleType<?>> found = id == null ? Optional.empty() : BuiltInRegistries.MEMORY_MODULE_TYPE.getOptional(id);
        if (found.isEmpty()) { ContentLog.LOGGER.error("{} names the memory '{}', which is not registered, ignoring it", owner, name); }
        return found;
    }

    private static Optional<SensorType<?>> sensor(String owner, String name) {
        Identifier id = ContentParser.location(name);
        Optional<SensorType<?>> found = id == null ? Optional.empty() : BuiltInRegistries.SENSOR_TYPE.getOptional(id);
        if (found.isEmpty()) { ContentLog.LOGGER.error("{} names the sensor '{}', which is not registered, ignoring it", owner, name); }
        return found;
    }

    private static void sense(Brain<?> brain, SensorType<?> type, Mob mob) {
        Map<SensorType<?>, Sensor<?>> sensors = sensors(brain);
        if (sensors.containsKey(type)) { return; }
        Sensor<?> made = type.create();
        made.randomlyDelayStart(mob.getRandom());
        sensors.put(type, made);
        register(brain, made.requires());
    }

    private static void register(Brain<?> brain, Collection<? extends MemoryModuleType<?>> types) {
        for (MemoryModuleType<?> type : types) { brain.memories.putIfAbsent(type, MemorySlot.create()); }
    }

    @SuppressWarnings("unchecked") private static Map<Integer, Map<Activity, Set<BehaviorControl<?>>>> byPriority(Brain<?> brain) { return (Map<Integer, Map<Activity, Set<BehaviorControl<?>>>>) brain.availableBehaviorsByPriority; }

    @SuppressWarnings("unchecked") private static Map<SensorType<?>, Sensor<?>> sensors(Brain<?> brain) { return (Map<SensorType<?>, Sensor<?>>) (Map<?, ?>) brain.sensors; }

    @SuppressWarnings("unchecked") private static Brain<LivingEntity> owned(Brain<?> brain) { return (Brain<LivingEntity>) brain; }

    @SuppressWarnings("unchecked") private static BehaviorControl<LivingEntity> control(BehaviorControl<?> made) { return (BehaviorControl<LivingEntity>) made; }

    @SuppressWarnings("unchecked") private static SensorType<? extends Sensor<? super LivingEntity>> sensing(SensorType<?> type) { return (SensorType<? extends Sensor<? super LivingEntity>>) type; }
}
