package mctmods.resourcedatapackloader.common.entities.behavior;

import mctmods.resourcedatapackloader.common.entities.ContentEntities;
import mctmods.resourcedatapackloader.common.entities.ai.ShootGoal;
import mctmods.resourcedatapackloader.common.entities.ai.ClimbLadderGoal;
import mctmods.resourcedatapackloader.common.entities.ai.RideBoatGoal;
import mctmods.resourcedatapackloader.common.entities.ai.VillagerTargetGoal;
import mctmods.resourcedatapackloader.common.pack.definitions.entities.EntityVariantDef;
import mctmods.resourcedatapackloader.common.pack.definitions.entities.ShootDef;
import mctmods.resourcedatapackloader.common.pack.definitions.entities.TaskDef;
import mctmods.resourcedatapackloader.common.util.entity.AiTasks;
import mctmods.resourcedatapackloader.core.config.Settings;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.IdNames;
import mctmods.resourcedatapackloader.core.util.Registries;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.common.base.Predicate;
import com.google.common.base.Predicates;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import javax.annotation.Nullable;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.EntityList;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.IRangedAttackMob;
import net.minecraft.entity.ai.EntityAIAttackMelee;
import net.minecraft.entity.ai.EntityAIAttackRanged;
import net.minecraft.entity.ai.EntityAIAttackRangedBow;
import net.minecraft.entity.ai.EntityAIAvoidEntity;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.ai.EntityAIBeg;
import net.minecraft.entity.ai.EntityAIBreakDoor;
import net.minecraft.entity.ai.EntityAICreeperSwell;
import net.minecraft.entity.ai.EntityAIDefendVillage;
import net.minecraft.entity.ai.EntityAIEatGrass;
import net.minecraft.entity.ai.EntityAIFindEntityNearest;
import net.minecraft.entity.ai.EntityAIFindEntityNearestPlayer;
import net.minecraft.entity.ai.EntityAIFleeSun;
import net.minecraft.entity.ai.EntityAIFollow;
import net.minecraft.entity.ai.EntityAIFollowGolem;
import net.minecraft.entity.ai.EntityAIFollowOwner;
import net.minecraft.entity.ai.EntityAIFollowOwnerFlying;
import net.minecraft.entity.ai.EntityAIFollowParent;
import net.minecraft.entity.ai.EntityAIHarvestFarmland;
import net.minecraft.entity.ai.EntityAIHurtByTarget;
import net.minecraft.entity.ai.EntityAILandOnOwnersShoulder;
import net.minecraft.entity.ai.EntityAILeapAtTarget;
import net.minecraft.entity.ai.EntityAILlamaFollowCaravan;
import net.minecraft.entity.ai.EntityAILookAtTradePlayer;
import net.minecraft.entity.ai.EntityAILookAtVillager;
import net.minecraft.entity.ai.EntityAILookIdle;
import net.minecraft.entity.ai.EntityAIMate;
import net.minecraft.entity.ai.EntityAIMoveIndoors;
import net.minecraft.entity.ai.EntityAIMoveThroughVillage;
import net.minecraft.entity.ai.EntityAIMoveTowardsRestriction;
import net.minecraft.entity.ai.EntityAIMoveTowardsTarget;
import net.minecraft.entity.ai.EntityAINearestAttackableTarget;
import net.minecraft.entity.ai.EntityAIOcelotAttack;
import net.minecraft.entity.ai.EntityAIOcelotSit;
import net.minecraft.entity.ai.EntityAIOpenDoor;
import net.minecraft.entity.ai.EntityAIOwnerHurtByTarget;
import net.minecraft.entity.ai.EntityAIOwnerHurtTarget;
import net.minecraft.entity.ai.EntityAIPanic;
import net.minecraft.entity.ai.EntityAIPlay;
import net.minecraft.entity.ai.EntityAIRestrictOpenDoor;
import net.minecraft.entity.ai.EntityAIRestrictSun;
import net.minecraft.entity.ai.EntityAIRunAroundLikeCrazy;
import net.minecraft.entity.ai.EntityAISit;
import net.minecraft.entity.ai.EntityAISkeletonRiders;
import net.minecraft.entity.ai.EntityAISwimming;
import net.minecraft.entity.ai.EntityAITargetNonTamed;
import net.minecraft.entity.ai.EntityAITasks;
import net.minecraft.entity.ai.EntityAITempt;
import net.minecraft.entity.ai.EntityAITradePlayer;
import net.minecraft.entity.ai.EntityAIVillagerInteract;
import net.minecraft.entity.ai.EntityAIVillagerMate;
import net.minecraft.entity.ai.EntityAIWander;
import net.minecraft.entity.ai.EntityAIWanderAvoidWater;
import net.minecraft.entity.ai.EntityAIWanderAvoidWaterFlying;
import net.minecraft.entity.ai.EntityAIWatchClosest;
import net.minecraft.entity.ai.EntityAIWatchClosest2;
import net.minecraft.entity.ai.EntityAIZombieAttack;
import net.minecraft.entity.monster.EntityCreeper;
import net.minecraft.entity.monster.EntityIronGolem;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.entity.monster.EntityZombie;
import net.minecraft.entity.passive.AbstractHorse;
import net.minecraft.entity.passive.EntityAnimal;
import net.minecraft.entity.passive.EntityLlama;
import net.minecraft.entity.passive.EntityOcelot;
import net.minecraft.entity.passive.EntityShoulderRiding;
import net.minecraft.entity.passive.EntitySkeletonHorse;
import net.minecraft.entity.passive.EntityTameable;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.entity.passive.EntityWolf;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.util.ResourceLocation;

public final class ContentTasks {
    private static final Map<String, Kind> KINDS = new LinkedHashMap<>();
    private static final Class<?> ANY = EntityLiving.class;
    private static final String ANY_NAME = "any living entity";
    private static final String WALKER = "a walking creature";
    private static final String VILLAGER = "a villager";
    private static final String TAMEABLE = "a tameable base, like a wolf, cat or parrot";
    private static final String GOLEM = "an iron golem";
    private static final String ANIMAL = "an animal";
    private static final List<String> TASK_KEYS = Collections.unmodifiableList(Arrays.asList("task", "priority", "speed", "nearSpeed", "distance", "near", "chance", "leap", "cooldown", "entity", "items",
            "sight", "nearby", "help", "memory", "close", "nocturnal", "scared"));
    private static final String CLEAR = "*";
    private static final Set<String> ABSENT = Collections.unmodifiableSet(new HashSet<>(Arrays.asList("breathAir", "removeBlock", "followBoat", "moveBackToVillage", "randomSwimming", "strollThroughVillage",
            "tryFindWater", "useItem", "climbOnPowderedSnow", "resetUniversalAnger")));
    private static final double RANGED_SPEED = 1.0D;
    private static final int RANGED_COOLDOWN = 20;
    private static final float RANGED_DISTANCE = 15.0F;
    private static final int NEAREST_CHANCE = 10;
    private static final String UNUSED_SHOOTS = "{} has shoots but no attackRanged task to fire it, so it never shoots; add {\"task\": \"attackRanged\", \"priority\": 1}";

    private ContentTasks() {}

    @FunctionalInterface private interface IMaker { @Nullable EntityAIBase make(EntityLiving living, TaskDef task, String owner); }

    private static final class Kind {
        final String name;
        final Class<?> needs;
        final String needsName;
        final boolean targeting;
        final Class<? extends EntityAIBase> type;
        final IMaker maker;

        Kind(String name, Class<?> needs, String needsName, boolean targeting, Class<? extends EntityAIBase> type, IMaker maker) {
            this.name = name;
            this.needs = needs;
            this.needsName = needsName;
            this.targeting = targeting;
            this.type = type;
            this.maker = maker;
        }
    }

    private static void register(boolean targeting, String name, Class<?> needs, String needsName, Class<? extends EntityAIBase> type, IMaker maker) { KINDS.put(name.toLowerCase(Locale.ROOT), new Kind(name, needs, needsName, targeting, type, maker)); }

    private static void task(String name, Class<?> needs, String needsName, Class<? extends EntityAIBase> type, IMaker maker) { register(false, name, needs, needsName, type, maker); }

    private static void target(String name, Class<?> needs, String needsName, Class<? extends EntityAIBase> type, IMaker maker) { register(true, name, needs, needsName, type, maker); }

    static {
        task("attackMelee", EntityCreature.class, WALKER, EntityAIAttackMelee.class, (l, t, d) -> new EntityAIAttackMelee((EntityCreature) l, t.speed(1.0D), t.memory));
        task("attackRanged", IRangedAttackMob.class, "a base that shoots, like a skeleton, witch, snow golem or blaze", EntityAIAttackRanged.class, (l, t, d) -> t.shoots == null ? new EntityAIAttackRanged((IRangedAttackMob) l, t.speed(RANGED_SPEED), t.cooldown(RANGED_COOLDOWN), t.distance(RANGED_DISTANCE)) : new ShootGoal(l, t.shoots, t.speed(RANGED_SPEED)));
        task("attackRangedBow", EntityMob.class, "a monster that shoots, like a skeleton", EntityAIAttackRangedBow.class, ContentTasks::bow);
        task("avoidEntity", EntityCreature.class, WALKER, EntityAIAvoidEntity.class, (l, t, d) -> {
            Class<? extends Entity> avoided = selected(t, d, Entity.class);
            return avoided == null ? null : new EntityAIAvoidEntity<>((EntityCreature) l, avoided, chosen(t), t.distance(6.0F), t.speed(1.0D), t.nearSpeed(1.2D));
        });
        task("beg", EntityWolf.class, "a wolf", EntityAIBeg.class, (l, t, d) -> new EntityAIBeg((EntityWolf) l, t.distance(8.0F)));
        task("breakDoor", ANY, ANY_NAME, EntityAIBreakDoor.class, (l, t, d) -> MobAbilities.breakDoor(l));
        task("climbLadder", EntityCreature.class, WALKER, ClimbLadderGoal.class, (l, t, d) -> new ClimbLadderGoal((EntityCreature) l, t.speed(1.0D), t.distance(8.0F)));
        task("creeperSwell", EntityCreeper.class, "a creeper", EntityAICreeperSwell.class, (l, t, d) -> new EntityAICreeperSwell((EntityCreeper) l));
        target("defendVillage", EntityIronGolem.class, GOLEM, EntityAIDefendVillage.class, (l, t, d) -> new EntityAIDefendVillage((EntityIronGolem) l));
        task("eatGrass", ANY, ANY_NAME, EntityAIEatGrass.class, (l, t, d) -> new EntityAIEatGrass(l));
        target("findEntityNearest", ANY, ANY_NAME, EntityAIFindEntityNearest.class, (l, t, d) -> {
            Class<? extends EntityLivingBase> sought = entity(t, d, EntityLivingBase.class);
            return sought == null ? null : new EntityAIFindEntityNearest(l, sought);
        });
        target("findEntityNearestPlayer", ANY, ANY_NAME, EntityAIFindEntityNearestPlayer.class, (l, t, d) -> new EntityAIFindEntityNearestPlayer(l));
        task("fleeSun", EntityCreature.class, WALKER, EntityAIFleeSun.class, (l, t, d) -> new EntityAIFleeSun((EntityCreature) l, t.speed(1.0D)));
        task("follow", ANY, ANY_NAME, EntityAIFollow.class, (l, t, d) -> new EntityAIFollow(l, t.speed(1.0D), t.near(3.0F), t.distance(7.0F)));
        task("followGolem", EntityVillager.class, VILLAGER, EntityAIFollowGolem.class, (l, t, d) -> new EntityAIFollowGolem((EntityVillager) l));
        task("followOwner", EntityTameable.class, TAMEABLE, EntityAIFollowOwner.class, (l, t, d) -> new EntityAIFollowOwner((EntityTameable) l, t.speed(1.0D), t.near(10.0F), t.distance(2.0F)));
        task("followOwnerFlying", EntityTameable.class, TAMEABLE, EntityAIFollowOwnerFlying.class, (l, t, d) -> new EntityAIFollowOwnerFlying((EntityTameable) l, t.speed(1.0D), t.near(5.0F), t.distance(1.0F)));
        task("followParent", EntityAnimal.class, ANIMAL, EntityAIFollowParent.class, (l, t, d) -> new EntityAIFollowParent((EntityAnimal) l, t.speed(1.1D)));
        task("harvestFarmland", EntityVillager.class, VILLAGER, EntityAIHarvestFarmland.class, (l, t, d) -> new EntityAIHarvestFarmland((EntityVillager) l, t.speed(0.6D)));
        target("hurtByTarget", EntityCreature.class, WALKER, EntityAIHurtByTarget.class, (l, t, d) -> new EntityAIHurtByTarget((EntityCreature) l, t.help));
        task("landOnOwnersShoulder", EntityShoulderRiding.class, "a parrot", EntityAILandOnOwnersShoulder.class, (l, t, d) -> new EntityAILandOnOwnersShoulder((EntityShoulderRiding) l));
        task("leapAtTarget", ANY, ANY_NAME, EntityAILeapAtTarget.class, (l, t, d) -> new EntityAILeapAtTarget(l, t.leap(0.4F)));
        task("llamaFollowCaravan", EntityLlama.class, "a llama", EntityAILlamaFollowCaravan.class, (l, t, d) -> new EntityAILlamaFollowCaravan((EntityLlama) l, t.speed(2.1D)));
        task("lookAtTradePlayer", EntityVillager.class, VILLAGER, EntityAILookAtTradePlayer.class, (l, t, d) -> new EntityAILookAtTradePlayer((EntityVillager) l));
        task("lookAtVillager", EntityIronGolem.class, GOLEM, EntityAILookAtVillager.class, (l, t, d) -> new EntityAILookAtVillager((EntityIronGolem) l));
        task("lookIdle", ANY, ANY_NAME, EntityAILookIdle.class, (l, t, d) -> new EntityAILookIdle(l));
        task("mate", EntityAnimal.class, ANIMAL, EntityAIMate.class, (l, t, d) -> {
            if (t.entity.isEmpty()) { return new EntityAIMate((EntityAnimal) l, t.speed(1.0D)); }
            Class<? extends EntityAnimal> partner = entity(t, d, EntityAnimal.class);
            return partner == null ? null : new EntityAIMate((EntityAnimal) l, t.speed(1.0D), partner);
        });
        task("moveIndoors", EntityCreature.class, WALKER, EntityAIMoveIndoors.class, (l, t, d) -> new EntityAIMoveIndoors((EntityCreature) l));
        task("moveThroughVillage", EntityCreature.class, WALKER, EntityAIMoveThroughVillage.class, (l, t, d) -> new EntityAIMoveThroughVillage((EntityCreature) l, t.speed(1.0D), t.nocturnal));
        task("moveTowardsRestriction", EntityCreature.class, WALKER, EntityAIMoveTowardsRestriction.class, (l, t, d) -> new EntityAIMoveTowardsRestriction((EntityCreature) l, t.speed(1.0D)));
        task("moveTowardsTarget", EntityCreature.class, WALKER, EntityAIMoveTowardsTarget.class, (l, t, d) -> new EntityAIMoveTowardsTarget((EntityCreature) l, t.speed(0.9D), t.distance(32.0F)));
        target("nearestAttackableTarget", EntityCreature.class, WALKER, EntityAINearestAttackableTarget.class, (l, t, d) -> {
            Class<? extends EntityLivingBase> sought = selected(t, d, EntityLivingBase.class);
            return sought == null ? null : new EntityAINearestAttackableTarget<>((EntityCreature) l, sought, NEAREST_CHANCE, t.sight, t.nearby, chosen(t));
        });
        task("ocelotAttack", ANY, ANY_NAME, EntityAIOcelotAttack.class, (l, t, d) -> new EntityAIOcelotAttack(l));
        task("ocelotSit", EntityOcelot.class, "an ocelot", EntityAIOcelotSit.class, (l, t, d) -> new EntityAIOcelotSit((EntityOcelot) l, t.speed(0.8D)));
        task("openDoor", ANY, ANY_NAME, EntityAIOpenDoor.class, (l, t, d) -> new EntityAIOpenDoor(l, t.close));
        target("ownerHurtByTarget", EntityTameable.class, TAMEABLE, EntityAIOwnerHurtByTarget.class, (l, t, d) -> new EntityAIOwnerHurtByTarget((EntityTameable) l));
        target("ownerHurtTarget", EntityTameable.class, TAMEABLE, EntityAIOwnerHurtTarget.class, (l, t, d) -> new EntityAIOwnerHurtTarget((EntityTameable) l));
        task("panic", EntityCreature.class, WALKER, EntityAIPanic.class, (l, t, d) -> new EntityAIPanic((EntityCreature) l, t.speed(1.4D)));
        task("play", EntityVillager.class, VILLAGER, EntityAIPlay.class, (l, t, d) -> new EntityAIPlay((EntityVillager) l, t.speed(0.32D)));
        task("restrictOpenDoor", EntityCreature.class, WALKER, EntityAIRestrictOpenDoor.class, (l, t, d) -> new EntityAIRestrictOpenDoor((EntityCreature) l));
        task("restrictSun", EntityCreature.class, WALKER, EntityAIRestrictSun.class, (l, t, d) -> new EntityAIRestrictSun((EntityCreature) l));
        task("rideBoat", EntityCreature.class, WALKER, RideBoatGoal.class, (l, t, d) -> new RideBoatGoal((EntityCreature) l, t.speed(1.0D), t.distance(12.0F)));
        task("runAroundLikeCrazy", AbstractHorse.class, "a horse, donkey, mule or llama", EntityAIRunAroundLikeCrazy.class, (l, t, d) -> new EntityAIRunAroundLikeCrazy((AbstractHorse) l, t.speed(1.2D)));
        task("sit", EntityTameable.class, TAMEABLE, EntityAISit.class, (l, t, d) -> new EntityAISit((EntityTameable) l));
        task("skeletonRiders", EntitySkeletonHorse.class, "a skeleton horse", EntityAISkeletonRiders.class, (l, t, d) -> new EntityAISkeletonRiders((EntitySkeletonHorse) l));
        task("swimming", ANY, ANY_NAME, EntityAISwimming.class, (l, t, d) -> new EntityAISwimming(l));
        target("targetNonTamed", EntityTameable.class, TAMEABLE, EntityAITargetNonTamed.class, (l, t, d) -> {
            Class<? extends EntityLivingBase> sought = selected(t, d, EntityLivingBase.class);
            return sought == null ? null : new EntityAITargetNonTamed<>((EntityTameable) l, sought, t.sight, chosen(t));
        });
        target("targetVillagers", EntityCreature.class, WALKER, VillagerTargetGoal.class, (l, t, d) -> new VillagerTargetGoal((EntityCreature) l, sees(l, t)));
        task("tempt", EntityCreature.class, WALKER, EntityAITempt.class, (l, t, d) -> {
            Set<Item> wanted = items(t, d);
            return wanted == null ? null : new EntityAITempt((EntityCreature) l, t.speed(1.2D), t.scared, wanted);
        });
        task("tradePlayer", EntityVillager.class, VILLAGER, EntityAITradePlayer.class, (l, t, d) -> new EntityAITradePlayer((EntityVillager) l));
        task("villagerInteract", EntityVillager.class, VILLAGER, EntityAIVillagerInteract.class, (l, t, d) -> new EntityAIVillagerInteract((EntityVillager) l));
        task("villagerMate", EntityVillager.class, VILLAGER, EntityAIVillagerMate.class, (l, t, d) -> new EntityAIVillagerMate((EntityVillager) l));
        task("wander", EntityCreature.class, WALKER, EntityAIWander.class, (l, t, d) -> t.chance == null ? new EntityAIWander((EntityCreature) l, t.speed(1.0D)) : new EntityAIWander((EntityCreature) l, t.speed(1.0D), Math.max(1, Math.round(t.chance))));
        task("wanderAvoidWater", EntityCreature.class, WALKER, EntityAIWanderAvoidWater.class, (l, t, d) -> t.chance == null ? new EntityAIWanderAvoidWater((EntityCreature) l, t.speed(1.0D)) : new EntityAIWanderAvoidWater((EntityCreature) l, t.speed(1.0D), t.chance));
        task("wanderAvoidWaterFlying", EntityCreature.class, WALKER, EntityAIWanderAvoidWaterFlying.class, (l, t, d) -> new EntityAIWanderAvoidWaterFlying((EntityCreature) l, t.speed(1.0D)));
        task("watchClosest", ANY, ANY_NAME, EntityAIWatchClosest.class, (l, t, d) -> {
            Class<? extends Entity> watched = t.entity.isEmpty() ? EntityPlayer.class : entity(t, d, Entity.class);
            if (watched == null) { return null; }
            return t.chance == null ? new EntityAIWatchClosest(l, watched, t.distance(8.0F)) : new EntityAIWatchClosest(l, watched, t.distance(8.0F), t.chance);
        });
        task("watchClosest2", ANY, ANY_NAME, EntityAIWatchClosest2.class, (l, t, d) -> {
            Class<? extends Entity> watched = t.entity.isEmpty() ? EntityPlayer.class : entity(t, d, Entity.class);
            return watched == null ? null : new EntityAIWatchClosest2(l, watched, t.distance(8.0F), t.chance == null ? 0.02F : t.chance);
        });
        task("zombieAttack", EntityZombie.class, "a zombie", EntityAIZombieAttack.class, (l, t, d) -> new EntityAIZombieAttack((EntityZombie) l, t.speed(1.0D), t.memory));
    }

    @SuppressWarnings({"unchecked", "rawtypes"}) @Nullable private static EntityAIBase bow(EntityLiving living, TaskDef task, String owner) {
        if (!(living instanceof IRangedAttackMob)) {
            ContentLog.LOGGER.error("{} asks for the task attackRangedBow, which needs a base that shoots, like a skeleton; {} does not", owner, EntityList.getKey(living));
            return null;
        }
        return new EntityAIAttackRangedBow((EntityMob & IRangedAttackMob) living, task.speed(RANGED_SPEED), task.cooldown(RANGED_COOLDOWN), task.distance(RANGED_DISTANCE));
    }

    private static boolean sees(EntityLiving living, TaskDef task) { return task.chance == null ? task.sight : new Random(living.getUniqueID().getLeastSignificantBits()).nextFloat() < task.chance; }

    public static String names() { return String.join(", ", KINDS.values().stream().map(kind -> kind.name).toArray(String[]::new)); }

    public static List<TaskDef> parse(ResourceLocation key, JsonObject json) { return parse("Entity variant " + key, json, null); }

    public static List<TaskDef> parse(ResourceLocation key, JsonObject json, @Nullable ShootDef shoots) { return parse("Entity variant " + key, json, shoots); }

    public static List<TaskDef> parse(String owner, JsonObject json) { return parse(owner, json, null); }

    public static List<TaskDef> parse(String owner, JsonObject json, @Nullable ShootDef shoots) {
        if (!json.has("tasks")) {
            if (shoots != null) { ContentLog.LOGGER.error(UNUSED_SHOOTS, owner); }
            return Collections.emptyList();
        }
        List<TaskDef> tasks = new ArrayList<>();
        for (JsonElement element : Json.getJsonArray(json, "tasks")) {
            if (element.isJsonPrimitive()) {
                String text = element.getAsString().trim();
                if (!text.startsWith("-")) {
                    ContentLog.LOGGER.error("{} lists the task '{}' as a bare name; a task to add is an object with \"task\" and \"priority\", a task to drop is its name after a '-'", owner, text);
                    continue;
                }
                String removed = text.substring(1);
                if (CLEAR.equals(removed)) {
                    tasks.add(0, removal(CLEAR));
                    continue;
                }
                Kind kind = known(owner, removed);
                if (kind != null) { tasks.add(removal(kind.name)); }
                continue;
            }
            if (!element.isJsonObject()) {
                ContentLog.LOGGER.error("{} has a tasks entry that is neither an object nor a name, ignoring it", owner);
                continue;
            }
            JsonObject entry = element.getAsJsonObject();
            Json.unknownKeys(entry, "tasks", TASK_KEYS);
            Kind kind = known(owner, Json.getString(entry, "task", ""));
            if (kind == null) { continue; }
            if (!entry.has("priority")) {
                ContentLog.LOGGER.error("{} adds the task {} without a priority, so it is dropped; vanilla runs 0 first and its own tasks sit between 1 and 8", owner, kind.name);
                continue;
            }
            if (shoots != null && kind.name.equals("attackRanged") && (entry.has("cooldown") || entry.has("distance"))) { ContentLog.LOGGER.warn("{} gives attackRanged a cooldown or distance next to shoots, which has its own cooldown and range, ignoring them", owner); }
            tasks.add(new TaskDef(kind.name, false, Math.max(0, Json.getInt(entry, "priority")),
                    number(entry, "speed"), number(entry, "nearSpeed"),
                    decimal(entry, "distance"), decimal(entry, "near"), decimal(entry, "chance"), decimal(entry, "leap"),
                    entry.has("cooldown") ? Math.max(1, Json.getInt(entry, "cooldown")) : null,
                    entities(owner, entry), Json.strings(entry, "items"),
                    Json.getBoolean(entry, "sight", true), Json.getBoolean(entry, "nearby", false), Json.getBoolean(entry, "help", false),
                    Json.getBoolean(entry, "memory", false), Json.getBoolean(entry, "close", false), Json.getBoolean(entry, "nocturnal", false),
                    Json.getBoolean(entry, "scared", false), kind.name.equals("attackRanged") ? shoots : null));
        }
        if (shoots != null && tasks.stream().noneMatch(task -> task.shoots != null)) { ContentLog.LOGGER.error(UNUSED_SHOOTS, owner); }
        return tasks;
    }

    private static TaskDef removal(String name) { return new TaskDef(name, true, 0, null, null, null, null, null, null, null, Collections.emptyList(), Collections.emptyList(), true, false, false, false, false, false, false, null); }

    private static List<String> entities(String owner, JsonObject entry) {
        List<String> found = entry.has("entity") ? MobStats.list(owner, "entity", entry.get("entity")) : null;
        return found == null ? Collections.emptyList() : found;
    }

    @Nullable private static Kind known(String owner, String name) {
        Kind kind = KINDS.get(Settings.lower(name));
        if (kind == null && ABSENT.contains(name)) {
            ContentLog.LOGGER.onceWarn("Task {} has no goal in 1.12.2, skipping it", name);
            return null;
        }
        if (kind == null) { ContentLog.LOGGER.error("{} names the task '{}', which is not one of {}", owner, name, names()); }
        return kind;
    }

    @Nullable private static Double number(JsonObject json, String name) {
        Float value = decimal(json, name);
        return value == null ? null : (Double) (double) value;
    }

    @Nullable private static Float decimal(JsonObject json, String name) { return json.has(name) ? (Float) Json.getFloat(json, name) : null; }

    public static void apply(EntityLiving living, EntityVariantDef def) { apply(living, def, def.combat.tasks); }

    static void apply(EntityLiving living, EntityVariantDef def, List<TaskDef> asked) { apply(living, "Entity variant " + def.registryName, asked); }

    public static void apply(EntityLiving living, String owner, List<TaskDef> asked) {
        if (asked.isEmpty()) { return; }
        StringBuilder taken = ContentLog.LOGGER.debugEnabled() ? new StringBuilder() : null;
        for (TaskDef task : asked) {
            if (task.remove && CLEAR.equals(task.name)) {
                AiTasks.clear(living.tasks);
                AiTasks.clear(living.targetTasks);
                if (taken != null) { taken.append(" -").append(CLEAR); }
            }
        }
        for (TaskDef task : asked) {
            Kind kind = KINDS.get(task.name.toLowerCase(Locale.ROOT));
            if (kind == null) { continue; }
            if (task.remove) {
                drop(living.tasks, kind.type);
                drop(living.targetTasks, kind.type);
                if (taken != null) { taken.append(" -").append(kind.name); }
                continue;
            }
            if (task.shoots == null && !kind.needs.isInstance(living)) {
                ContentLog.LOGGER.error("{} asks for the task {}, which needs {}; {} is not one", owner, kind.name, kind.needsName, EntityList.getKey(living));
                continue;
            }
            EntityAIBase made = kind.maker.make(living, task, owner);
            if (made == null) { continue; }
            (kind.targeting ? living.targetTasks : living.tasks).addTask(task.priority, made);
            if (taken != null) { taken.append(' ').append(kind.name).append('@').append(task.priority); }
        }
        if (taken != null) { ContentLog.LOGGER.debug("{} at {} takes its tasks:{}", owner, ContentLog.at(living), taken); }
    }

    private static void drop(EntityAITasks tasks, Class<? extends EntityAIBase> type) { AiTasks.remove(tasks, action -> action.getClass() == type); }

    @Nullable private static <T extends Entity> Class<? extends T> entity(TaskDef task, String owner, Class<T> least) {
        if (task.entity.isEmpty()) {
            ContentLog.LOGGER.error("{} asks for the task {} without saying which entity, add \"entity\"", owner, task.name);
            return null;
        }
        if (!exact(task)) {
            ContentLog.LOGGER.error("{} asks for the task {} on several entities, kinds, teams or tags, which it takes one entity id only", owner, task.name);
            return null;
        }
        Class<? extends EntityLivingBase> found = ContentEntities.living(task.entity.get(0), owner);
        if (found == null) { return null; }
        if (!least.isAssignableFrom(found)) {
            ContentLog.LOGGER.error("{} asks for the task {} on '{}', which is not {}", owner, task.name, task.entity.get(0), least.getSimpleName());
            return null;
        }
        return found.asSubclass(least);
    }

    @Nullable private static <T extends Entity> Class<? extends T> selected(TaskDef task, String owner, Class<T> least) { return !task.entity.isEmpty() && !exact(task) ? least : entity(task, owner, least); }

    private static boolean exact(TaskDef task) { return task.entity.size() == 1 && !IdNames.isTag(task.entity.get(0)) && !MobStats.selector(task.entity.get(0)); }

    private static Predicate<Entity> chosen(TaskDef task) { return exact(task) ? Predicates.alwaysTrue() : mob -> MobStats.targets(task.entity, mob, true); }

    @Nullable private static Set<Item> items(TaskDef task, String owner) {
        if (task.items.isEmpty()) {
            ContentLog.LOGGER.error("{} asks to be tempted without saying by what, add \"items\"", owner);
            return null;
        }
        Set<Item> wanted = new HashSet<>();
        for (String name : task.items) {
            Item item = Registries.itemNamed(name);
            if (item == null) { ContentLog.LOGGER.error("{} would be tempted by '{}', which is not a registered item", owner, name); }
            else { wanted.add(item); }
        }
        return wanted.isEmpty() ? null : wanted;
    }
}
