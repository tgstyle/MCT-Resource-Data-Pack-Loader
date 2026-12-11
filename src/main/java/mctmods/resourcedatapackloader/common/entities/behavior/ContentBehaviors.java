package mctmods.resourcedatapackloader.common.entities.behavior;

import mctmods.resourcedatapackloader.common.entities.ContentEntities;
import mctmods.resourcedatapackloader.common.pack.definitions.entities.BrainDef;
import mctmods.resourcedatapackloader.common.pack.definitions.entities.EntityTypeDef;
import mctmods.resourcedatapackloader.common.pack.definitions.entities.TaskDef;
import mctmods.resourcedatapackloader.common.pack.loading.parsers.ContentParser;
import mctmods.resourcedatapackloader.core.config.Settings;
import mctmods.resourcedatapackloader.core.util.Compat;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.WeakHashMap;
import java.util.function.Predicate;
import javax.annotation.Nullable;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.behavior.AnimalMakeLove;
import net.minecraft.world.entity.ai.behavior.AnimalPanic;
import net.minecraft.world.entity.ai.behavior.BabyFollowAdult;
import net.minecraft.world.entity.ai.behavior.BackUpIfTooClose;
import net.minecraft.world.entity.ai.behavior.BehaviorControl;
import net.minecraft.world.entity.ai.behavior.DoNothing;
import net.minecraft.world.entity.ai.behavior.GoToWantedItem;
import net.minecraft.world.entity.ai.behavior.HarvestFarmland;
import net.minecraft.world.entity.ai.behavior.InsideBrownianWalk;
import net.minecraft.world.entity.ai.behavior.InteractWith;
import net.minecraft.world.entity.ai.behavior.InteractWithDoor;
import net.minecraft.world.entity.ai.behavior.JumpOnBed;
import net.minecraft.world.entity.ai.behavior.LocateHidingPlace;
import net.minecraft.world.entity.ai.behavior.LookAtTargetSink;
import net.minecraft.world.entity.ai.behavior.MeleeAttack;
import net.minecraft.world.entity.ai.behavior.MoveToSkySeeingSpot;
import net.minecraft.world.entity.ai.behavior.MoveToTargetSink;
import net.minecraft.world.entity.ai.behavior.PlayTagWithOtherKids;
import net.minecraft.world.entity.ai.behavior.RandomStroll;
import net.minecraft.world.entity.ai.behavior.SetClosestHomeAsWalkTarget;
import net.minecraft.world.entity.ai.behavior.SetEntityLookTarget;
import net.minecraft.world.entity.ai.behavior.SetLookAndInteract;
import net.minecraft.world.entity.ai.behavior.SetWalkTargetFromAttackTargetIfTargetOutOfReach;
import net.minecraft.world.entity.ai.behavior.SetWalkTargetFromLookTarget;
import net.minecraft.world.entity.ai.behavior.ShowTradesToPlayer;
import net.minecraft.world.entity.ai.behavior.SleepInBed;
import net.minecraft.world.entity.ai.behavior.StartAttacking;
import net.minecraft.world.entity.ai.behavior.StopAttackingIfTargetInvalid;
import net.minecraft.world.entity.ai.behavior.StopBeingAngryIfTargetDead;
import net.minecraft.world.entity.ai.behavior.Swim;
import net.minecraft.world.entity.ai.behavior.TradeWithVillager;
import net.minecraft.world.entity.ai.behavior.UpdateActivityFromSchedule;
import net.minecraft.world.entity.ai.behavior.UseBonemeal;
import net.minecraft.world.entity.ai.behavior.VillageBoundRandomStroll;
import net.minecraft.world.entity.ai.behavior.VillagerMakeLove;
import net.minecraft.world.entity.ai.behavior.WakeUp;
import net.minecraft.world.entity.ai.memory.MemoryModuleType;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.npc.villager.Villager;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.schedule.Activity;

public final class ContentBehaviors {
    static final Map<String, Kind> KINDS = new LinkedHashMap<>();
    static final Map<BehaviorControl<?>, Kind> MADE = new WeakHashMap<>();
    static final String SCRIPT = "script";
    static final String SCRIPT_REFUSED = "{} names a script behavior in {}, which this line cannot build yet; the name {} is reserved and the entry is dropped";
    static final List<String> NEW_TYPE_ACTIVITIES = List.of("core", "idle", "fight", "rest");
    private static final String WALKER = "a walking creature";
    private static final String ANY = "any mob";
    private static final String VILLAGER = "a villager";
    private static final List<String> ENTRY_KEYS = List.of("task", "priority", "speed", "distance", "near", "chance", "cooldown", "entity", "items", "runs");
    private static final List<String> BRAIN_KEYS = List.of("memories", "sensors", "activities");

    private ContentBehaviors() {}

    @FunctionalInterface interface IMaker { @Nullable BehaviorControl<?> make(Mob mob, TaskDef task, String owner); }

    record Kind(String name, Class<?> needs, String needsName, @Nullable Class<?> type, List<MemoryModuleType<?>> memories, IMaker maker) {}

    private static void add(String name, Class<?> needs, String needsName, @Nullable Class<?> type, List<MemoryModuleType<?>> memories, IMaker maker) { KINDS.put(name.toLowerCase(Locale.ROOT), new Kind(name, needs, needsName, type, memories, maker)); }

    private static void alias(String old, String name) { KINDS.put(old.toLowerCase(Locale.ROOT), KINDS.get(name.toLowerCase(Locale.ROOT))); }

    static {
        add("swim", Mob.class, ANY, Swim.class, List.of(), (_, t, _) -> new Swim<>(t.chance() == null ? 0.8F : t.chance()));
        add("lookAtTargetSink", Mob.class, ANY, LookAtTargetSink.class, List.of(MemoryModuleType.LOOK_TARGET), (_, _, _) -> new LookAtTargetSink(45, 90));
        add("moveToTargetSink", Mob.class, ANY, MoveToTargetSink.class, List.of(MemoryModuleType.WALK_TARGET, MemoryModuleType.CANT_REACH_WALK_TARGET_SINCE, MemoryModuleType.PATH), (_, _, _) -> new MoveToTargetSink());
        add("interactWithDoor", Mob.class, ANY, null, List.of(MemoryModuleType.PATH, MemoryModuleType.DOORS_TO_CLOSE, MemoryModuleType.NEAREST_LIVING_ENTITIES), (_, _, _) -> InteractWithDoor.create());
        add("wakeUp", Mob.class, ANY, null, List.of(), (_, _, _) -> WakeUp.create());
        add("updateActivityFromSchedule", Mob.class, ANY, null, List.of(), (_, _, _) -> UpdateActivityFromSchedule.create());
        add("animalPanic", PathfinderMob.class, WALKER, AnimalPanic.class, List.of(MemoryModuleType.IS_PANICKING, MemoryModuleType.HURT_BY, MemoryModuleType.WALK_TARGET), (_, t, _) -> new AnimalPanic<>((float) t.speed(2.0D)));
        add("stopBeingAngryIfTargetDead", Mob.class, ANY, null, List.of(MemoryModuleType.ANGRY_AT), (_, _, _) -> StopBeingAngryIfTargetDead.create());
        add("randomStroll", PathfinderMob.class, WALKER, null, List.of(MemoryModuleType.WALK_TARGET), (_, t, _) -> RandomStroll.stroll((float) t.speed(1.0D)));
        add("flyingRandomStroll", PathfinderMob.class, WALKER, null, List.of(MemoryModuleType.WALK_TARGET), (_, t, _) -> RandomStroll.fly((float) t.speed(1.0D)));
        add("randomSwim", PathfinderMob.class, WALKER, null, List.of(MemoryModuleType.WALK_TARGET), (_, t, _) -> RandomStroll.swim((float) t.speed(1.0D)));
        add("villageBoundRandomStroll", PathfinderMob.class, WALKER, null, List.of(MemoryModuleType.WALK_TARGET), (_, t, _) -> VillageBoundRandomStroll.create((float) t.speed(0.5D)));
        add("insideBrownianWalk", PathfinderMob.class, WALKER, null, List.of(MemoryModuleType.WALK_TARGET), (_, t, _) -> InsideBrownianWalk.create((float) t.speed(0.5D)));
        add("tryFindWater", PathfinderMob.class, WALKER, null, List.of(MemoryModuleType.ATTACK_TARGET, MemoryModuleType.WALK_TARGET, MemoryModuleType.LOOK_TARGET), (_, t, d) -> Compat.tryFindWaterBehavior(Math.round(t.distance(8.0F)), (float) t.speed(1.0D)).orElseGet(() -> refused(d)));
        add("moveToSkySeeingSpot", PathfinderMob.class, WALKER, null, List.of(MemoryModuleType.WALK_TARGET), (_, t, _) -> MoveToSkySeeingSpot.create((float) t.speed(0.5D)));
        add("setEntityLookTarget", Mob.class, ANY, null, List.of(MemoryModuleType.LOOK_TARGET, MemoryModuleType.NEAREST_VISIBLE_LIVING_ENTITIES), (_, t, d) -> {
            EntityType<?> seen = t.entity().isEmpty() ? Compat.player() : type(t, d);
            return seen == null ? null : SetEntityLookTarget.create(seen, t.distance(8.0F));
        });
        add("setWalkTargetFromLookTarget", Mob.class, ANY, null, List.of(MemoryModuleType.WALK_TARGET, MemoryModuleType.LOOK_TARGET), (_, t, _) -> SetWalkTargetFromLookTarget.create((float) t.speed(0.5D), Math.round(t.near(2.0F))));
        add("doNothing", Mob.class, ANY, DoNothing.class, List.of(), (_, _, _) -> new DoNothing(30, 60));
        add("jumpOnBed", Mob.class, ANY, JumpOnBed.class, List.of(MemoryModuleType.NEAREST_BED, MemoryModuleType.WALK_TARGET), (_, t, _) -> new JumpOnBed((float) t.speed(0.5D)));
        add("babyFollowAdult", AgeableMob.class, "an ageable mob", null, List.of(MemoryModuleType.NEAREST_VISIBLE_ADULT, MemoryModuleType.LOOK_TARGET, MemoryModuleType.WALK_TARGET), (_, t, _) -> BabyFollowAdult.create(UniformInt.of(5, 16), (float) t.speed(1.25D)));
        add("animalMakeLove", Animal.class, "an animal", AnimalMakeLove.class, List.of(MemoryModuleType.BREED_TARGET, MemoryModuleType.NEAREST_VISIBLE_LIVING_ENTITIES, MemoryModuleType.WALK_TARGET, MemoryModuleType.LOOK_TARGET, MemoryModuleType.IS_PANICKING), ContentBehaviors::makeLove);
        add("goToWantedItem", Mob.class, ANY, null, List.of(MemoryModuleType.LOOK_TARGET, MemoryModuleType.WALK_TARGET, MemoryModuleType.NEAREST_VISIBLE_WANTED_ITEM, MemoryModuleType.ITEM_PICKUP_COOLDOWN_TICKS), (_, t, _) -> GoToWantedItem.create((float) t.speed(1.0D), false, Math.round(t.distance(9.0F))));
        add("startAttacking", Mob.class, ANY, null, List.of(MemoryModuleType.ATTACK_TARGET, MemoryModuleType.CANT_REACH_WALK_TARGET_SINCE, MemoryModuleType.NEAREST_VISIBLE_LIVING_ENTITIES), ContentBehaviors::startAttacking);
        add("stopAttackingIfTargetInvalid", Mob.class, ANY, null, List.of(MemoryModuleType.ATTACK_TARGET, MemoryModuleType.CANT_REACH_WALK_TARGET_SINCE), (_, _, _) -> StopAttackingIfTargetInvalid.create());
        add("setWalkTargetFromAttackTargetIfTargetOutOfReach", Mob.class, ANY, null, List.of(MemoryModuleType.WALK_TARGET, MemoryModuleType.LOOK_TARGET, MemoryModuleType.ATTACK_TARGET, MemoryModuleType.NEAREST_VISIBLE_LIVING_ENTITIES), (_, t, _) -> SetWalkTargetFromAttackTargetIfTargetOutOfReach.create((float) t.speed(1.0D)));
        add("meleeAttack", Mob.class, ANY, null, List.of(MemoryModuleType.LOOK_TARGET, MemoryModuleType.ATTACK_TARGET, MemoryModuleType.ATTACK_COOLING_DOWN, MemoryModuleType.NEAREST_VISIBLE_LIVING_ENTITIES), (_, t, _) -> MeleeAttack.create(t.cooldown(20)));
        add("backUpIfTooClose", Mob.class, ANY, null, List.of(MemoryModuleType.WALK_TARGET, MemoryModuleType.LOOK_TARGET, MemoryModuleType.ATTACK_TARGET, MemoryModuleType.NEAREST_VISIBLE_LIVING_ENTITIES), (_, t, _) -> BackUpIfTooClose.create(Math.round(t.distance(5.0F)), (float) t.speed(0.75D)));
        add("sleepInBed", Mob.class, ANY, SleepInBed.class, List.of(MemoryModuleType.HOME, MemoryModuleType.LAST_WOKEN, MemoryModuleType.LAST_SLEPT, MemoryModuleType.WALK_TARGET, MemoryModuleType.CANT_REACH_WALK_TARGET_SINCE, MemoryModuleType.DOORS_TO_CLOSE, MemoryModuleType.NEAREST_LIVING_ENTITIES), (_, _, _) -> new SleepInBed());
        add("setClosestHomeAsWalkTarget", PathfinderMob.class, WALKER, null, List.of(MemoryModuleType.WALK_TARGET, MemoryModuleType.HOME), (_, t, _) -> SetClosestHomeAsWalkTarget.create((float) t.speed(0.5D)));
        add("locateHidingPlace", Mob.class, ANY, null, List.of(MemoryModuleType.WALK_TARGET, MemoryModuleType.HOME, MemoryModuleType.HIDING_PLACE, MemoryModuleType.PATH, MemoryModuleType.LOOK_TARGET, MemoryModuleType.BREED_TARGET, MemoryModuleType.INTERACTION_TARGET), (_, t, _) -> LocateHidingPlace.create(Math.round(t.distance(24.0F)), (float) t.speed(0.7D), Math.round(t.near(1.0F))));
        add("interactWith", Mob.class, ANY, null, List.of(MemoryModuleType.INTERACTION_TARGET, MemoryModuleType.NEAREST_VISIBLE_LIVING_ENTITIES, MemoryModuleType.LOOK_TARGET, MemoryModuleType.WALK_TARGET), ContentBehaviors::interactWith);
        add("setLookAndInteract", Mob.class, ANY, null, List.of(MemoryModuleType.LOOK_TARGET, MemoryModuleType.INTERACTION_TARGET, MemoryModuleType.NEAREST_VISIBLE_LIVING_ENTITIES), (_, t, d) -> {
            EntityType<?> seen = t.entity().isEmpty() ? Compat.player() : type(t, d);
            return seen == null ? null : SetLookAndInteract.create(seen, Math.round(t.distance(4.0F)));
        });
        add("harvestFarmland", Villager.class, VILLAGER, HarvestFarmland.class, List.of(MemoryModuleType.LOOK_TARGET, MemoryModuleType.WALK_TARGET, MemoryModuleType.SECONDARY_JOB_SITE), (_, _, _) -> new HarvestFarmland());
        add("useBonemeal", Villager.class, VILLAGER, UseBonemeal.class, List.of(MemoryModuleType.LOOK_TARGET, MemoryModuleType.WALK_TARGET), (_, _, _) -> new UseBonemeal());
        add("showTradesToPlayer", Villager.class, VILLAGER, ShowTradesToPlayer.class, List.of(MemoryModuleType.INTERACTION_TARGET, MemoryModuleType.LOOK_TARGET), (_, _, _) -> new ShowTradesToPlayer(400, 1600));
        add("playTagWithOtherKids", PathfinderMob.class, WALKER, null, List.of(MemoryModuleType.VISIBLE_VILLAGER_BABIES, MemoryModuleType.WALK_TARGET, MemoryModuleType.LOOK_TARGET, MemoryModuleType.INTERACTION_TARGET), (_, _, _) -> PlayTagWithOtherKids.create());
        add("tradeWithVillager", Villager.class, VILLAGER, TradeWithVillager.class, List.of(MemoryModuleType.INTERACTION_TARGET, MemoryModuleType.NEAREST_VISIBLE_LIVING_ENTITIES), (_, _, _) -> new TradeWithVillager());
        add("villagerMakeLove", Villager.class, VILLAGER, VillagerMakeLove.class, List.of(MemoryModuleType.BREED_TARGET, MemoryModuleType.NEAREST_VISIBLE_LIVING_ENTITIES, MemoryModuleType.HOME), (_, _, _) -> new VillagerMakeLove());
        add(SCRIPT, Mob.class, ANY, null, List.of(), (_, _, _) -> null);
        alias("play", "playTagWithOtherKids");
        alias("villagerInteract", "tradeWithVillager");
        alias("villagerMate", "villagerMakeLove");
        alias("moveIndoors", "setClosestHomeAsWalkTarget");
    }

    @Nullable public static BrainDef parse(String owner, JsonObject json, @Nullable EntityTypeDef type) {
        JsonObject brain = Json.objectOrNull(json, "brain");
        if (brain == null) {
            if (json.has("brain")) { ContentLog.LOGGER.error("{} sets brain to something that is not an object, ignoring it", owner); }
            return null;
        }
        if (type != null && !type.brain) { return null; }
        Json.unknownKeys(brain, "brain", BRAIN_KEYS);
        Map<String, List<TaskDef>> activities = new LinkedHashMap<>();
        for (Map.Entry<String, JsonElement> entry : Json.getJsonObject(brain, "activities", new JsonObject()).entrySet()) {
            Identifier id = ContentParser.location(entry.getKey());
            if (id == null || BuiltInRegistries.ACTIVITY.getOptional(id).isEmpty()) {
                ContentLog.LOGGER.error("{} names the activity '{}', which is not a registered activity, ignoring it", owner, entry.getKey());
                continue;
            }
            if (type != null && !NEW_TYPE_ACTIVITIES.contains(id.getPath())) {
                ContentLog.LOGGER.error("{} gives its own brain the activity '{}'; a new type switches only between {}, ignoring it", owner, entry.getKey(), NEW_TYPE_ACTIVITIES);
                continue;
            }
            if (!entry.getValue().isJsonArray()) {
                ContentLog.LOGGER.error("{} sets the activity '{}' to something that is not a list, ignoring it", owner, entry.getKey());
                continue;
            }
            activities.put(id.toString(), ContentTasks.entries(owner, entry.getValue().getAsJsonArray(), ENTRY_KEYS, name -> known(owner, name, entry.getKey()), null));
        }
        return new BrainDef(Json.strings(brain, "memories"), Json.strings(brain, "sensors"), Map.copyOf(activities));
    }

    @Nullable private static String known(String owner, String name, String activity) {
        Kind kind = KINDS.get(Settings.lower(name));
        if (kind == null) {
            ContentLog.LOGGER.error("{} names the behavior '{}' in {}, which is not one of {}", owner, name, activity, names());
            return null;
        }
        if (SCRIPT.equals(kind.name())) {
            ContentLog.LOGGER.error(SCRIPT_REFUSED, owner, activity, SCRIPT);
            return null;
        }
        return kind.name();
    }

    public static String names() {
        List<String> names = new ArrayList<>();
        for (Map.Entry<String, Kind> entry : KINDS.entrySet()) { if (entry.getKey().equals(entry.getValue().name().toLowerCase(Locale.ROOT)) && !SCRIPT.equals(entry.getKey())) { names.add(entry.getValue().name()); } }
        return String.join(", ", names);
    }

    @Nullable private static <E extends LivingEntity> BehaviorControl<E> refused(String owner) {
        ContentLog.LOGGER.error("{} asks for the behavior tryFindWater, which this line does not have: this version has no such behavior", owner);
        return null;
    }

    @Nullable private static EntityType<?> type(TaskDef task, String owner) {
        EntityType<?> found = Compat.entityType(ContentParser.location(task.entity().getFirst()));
        if (found == null) { ContentLog.LOGGER.error("{} names '{}', which is not a registered entity", owner, task.entity().getFirst()); }
        return found;
    }

    @Nullable private static BehaviorControl<?> makeLove(Mob mob, TaskDef task, String owner) {
        EntityType<?> partner = task.entity().isEmpty() ? mob.getType() : type(task, owner);
        return partner == null ? null : new AnimalMakeLove(asAnimal(partner), (float) task.speed(1.0D), 2);
    }

    @SuppressWarnings("unchecked") private static EntityType<? extends Animal> asAnimal(EntityType<?> type) { return (EntityType<? extends Animal>) type; }

    @Nullable private static BehaviorControl<?> interactWith(Mob mob, TaskDef task, String owner) {
        EntityType<?> with = task.entity().isEmpty() ? Compat.player() : type(task, owner);
        return with == null ? null : InteractWith.of(asLiving(with), Math.round(task.distance(8.0F)), MemoryModuleType.INTERACTION_TARGET, (float) task.speed(0.5D), Math.round(task.near(2.0F)));
    }

    @SuppressWarnings("unchecked") private static EntityType<? extends LivingEntity> asLiving(EntityType<?> type) { return (EntityType<? extends LivingEntity>) type; }

    private static BehaviorControl<?> startAttacking(Mob mob, TaskDef task, String owner) {
        Predicate<LivingEntity> picked = task.entity().isEmpty() ? found -> found instanceof Player : found -> MobStats.targets(task.entity(), found, true);
        return StartAttacking.create((level, self) -> self.getBrain().getMemory(MemoryModuleType.NEAREST_VISIBLE_LIVING_ENTITIES).flatMap(seen -> seen.findClosest(found -> picked.test(found) && ContentEntities.fairGame(found, level))));
    }

    static Optional<Activity> activity(String id) { return BuiltInRegistries.ACTIVITY.getOptional(Identifier.parse(id)); }
}
