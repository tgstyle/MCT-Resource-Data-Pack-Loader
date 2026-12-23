package mctmods.resourcedatapackloader.common.pack.definitions.entities;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;
import net.minecraft.entity.EnumCreatureType;
import net.minecraft.util.ResourceLocation;

public final class EntityTypeDef {
    public static final String LIVING = "living";
    public static final String MOB = "mob";
    public static final String ANIMAL = "animal";
    public static final String PROJECTILE = "projectile";
    public static final String ARROW = "arrow";
    public static final String NONLIVING = "nonliving";
    public static final String GROUND = "ground";
    public static final String WATER = "water";
    public static final String AIR = "air";
    public static final String LAVA = "lava";
    public static final String ANYWHERE = "anywhere";
    public static final List<String> KINDS = Collections.unmodifiableList(Arrays.asList(LIVING, MOB, ANIMAL, PROJECTILE, ARROW, NONLIVING));
    public static final List<String> PLACEMENTS = Collections.unmodifiableList(Arrays.asList(GROUND, WATER, AIR, LAVA, ANYWHERE));
    public static final EntityTypeDef NONE = new EntityTypeDef(NONLIVING);
    public final String kind;
    @Nullable public ResourceLocation modelBase;
    @Nullable public ResourceLocation model;
    @Nullable public ResourceLocation animations;
    public Map<String, String> animationStates = Collections.emptyMap();
    public String heldBone = "";
    public String headBone = "";
    public float babyScale = 1.0F;
    public String item = "";
    public int lifespan;
    public float damage = 2.0F;
    public float gravity = -1.0F;
    public String spawnPlacement = "";
    public int minLight = -1;
    public int maxLight = -1;
    public boolean pushable = true;
    public boolean collidable = true;
    public boolean pushedByWater = true;
    public String stepSound = "";
    public String swimSound = "";
    public String splashSound = "";
    public String fallSound = "";
    public String bigFallSound = "";
    public List<String> breedingItems = Collections.emptyList();
    public String breedingChild = "";
    public List<String> tamingItems = Collections.emptyList();
    public float tamingChance = 0.33F;
    public List<LauncherDef> launchers = Collections.emptyList();
    public String arrowItem = "";
    public boolean pickup;
    @Nullable public EnumCreatureType creatureType;

    public EntityTypeDef(String kind) { this.kind = kind; }

    public ResourceLocation base() { return modelBase != null ? modelBase : new ResourceLocation("rdpl", kind); }

    public boolean sharesModelBase(EntityTypeDef other) { return modelBase != null && modelBase.equals(other.modelBase); }

    public boolean living() { return LIVING.equals(kind) || MOB.equals(kind) || ANIMAL.equals(kind); }

    public boolean tamed() { return !tamingItems.isEmpty(); }

    public float defaultWidth() { return PROJECTILE.equals(kind) ? 0.25F : ARROW.equals(kind) || NONLIVING.equals(kind) ? 0.5F : 0.6F; }

    public float defaultHeight() { return PROJECTILE.equals(kind) ? 0.25F : ARROW.equals(kind) || NONLIVING.equals(kind) ? 0.5F : 1.8F; }
}
