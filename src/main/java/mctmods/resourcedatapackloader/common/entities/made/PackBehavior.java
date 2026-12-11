package mctmods.resourcedatapackloader.common.entities.made;

import mctmods.resourcedatapackloader.common.entities.ContentEntities;
import mctmods.resourcedatapackloader.common.pack.definitions.entities.EntityTypeDef;
import mctmods.resourcedatapackloader.common.pack.definitions.entities.EntityVariantDef;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.concurrent.Registered;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import javax.annotation.Nullable;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.LevelReader;

public final class PackBehavior {
    private static final Map<String, Item> ITEMS = new ConcurrentHashMap<>();

    private PackBehavior() {}

    public static EntityTypeDef type(Entity entity) {
        EntityVariantDef def = ContentEntities.def(entity);
        return def == null || def.type() == null ? EntityTypeDef.NONE : def.type();
    }

    public static float width(EntityVariantDef def) { return def.width() > 0.0F ? def.width() : defaultsOf(def).defaultWidth(); }

    public static float height(EntityVariantDef def) { return def.height() > 0.0F ? def.height() : defaultsOf(def).defaultHeight(); }

    private static EntityTypeDef defaultsOf(EntityVariantDef def) { return def.type() == null ? EntityTypeDef.NONE : def.type(); }

    public static AttributeSupplier.Builder defaults(EntityTypeDef type) {
        if (EntityTypeDef.MOB.equals(type.kind)) { return Monster.createMonsterAttributes(); }
        return Mob.createMobAttributes().add(Attributes.ATTACK_DAMAGE, 2.0D);
    }

    public static boolean canSpawn(EntityTypeDef type, LevelReader level, BlockPos pos, boolean vanilla) {
        int light = level.getMaxLocalRawBrightness(pos);
        if ((type.minLight >= 0 && light < type.minLight) || (type.maxLight >= 0 && light > type.maxLight)) { return false; }
        return vanilla;
    }

    public static Item item(String name) {
        if (name.isEmpty()) { return Items.AIR; }
        Item known = ITEMS.get(name);
        if (known != null) { return known; }
        Item found = Registered.find(BuiltInRegistries.ITEM, Identifier.tryParse(name));
        if (found == null) { ContentLog.LOGGER.error("An entity type names item {}, which nothing registers", name); }
        Item kept = found == null ? Items.AIR : found;
        ITEMS.put(name, kept);
        return kept;
    }

    public static ItemStack stack(String name) {
        Item item = item(name);
        return item == Items.AIR ? ItemStack.EMPTY : new ItemStack(item);
    }

    public static boolean holds(List<String> names, ItemStack stack) {
        if (stack.isEmpty()) { return false; }
        for (String name : names) {
            if (stack.getItem() == item(name)) { return true; }
        }
        return false;
    }

    @Nullable public static AgeableMob child(ServerLevel level, AgeableMob parent) {
        EntityTypeDef type = type(parent);
        Identifier own = BuiltInRegistries.ENTITY_TYPE.getKey(parent.getType());
        Identifier id = type.breedingChild.isEmpty() ? own : Identifier.tryParse(type.breedingChild);
        EntityType<?> kind = Registered.find(BuiltInRegistries.ENTITY_TYPE, id);
        Entity made = kind == null ? null : kind.create(level, EntitySpawnReason.BREEDING);
        if (!(made instanceof AgeableMob baby)) {
            ContentLog.LOGGER.error("Entity type {} breeds into {}, which is not an animal, so no child is born", own, id);
            return null;
        }
        baby.setBaby(true);
        return baby;
    }

    public static boolean expired(Entity entity, int life) {
        int span = type(entity).lifespan;
        return span > 0 && life >= span;
    }
}
