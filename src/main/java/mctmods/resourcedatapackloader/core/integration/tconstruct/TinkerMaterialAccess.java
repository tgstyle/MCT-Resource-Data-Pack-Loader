package mctmods.resourcedatapackloader.core.integration.tconstruct;

import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.ReflectionUtil;

import java.lang.reflect.Field;
import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;
import slimeknights.tconstruct.library.TinkerRegistry;
import slimeknights.tconstruct.library.materials.Material;
import slimeknights.tconstruct.library.traits.ITrait;

final class TinkerMaterialAccess {
    private static final Field MATERIALS = ReflectionUtil.fieldOrNull(TinkerRegistry.class, "materials");
    private static final Field TRAITS = ReflectionUtil.fieldOrNull(Material.class, "traits");

    private TinkerMaterialAccess() {}

    static boolean removeMaterial(String id) {
        Map<String, Material> materials = read(MATERIALS, null);
        return materials != null && materials.remove(id) != null;
    }

    static int removeTrait(Material material, String traitId) {
        Map<String, List<ITrait>> traits = read(TRAITS, material);
        int removed = 0;
        if (traits == null) { return removed; }
        for (List<ITrait> list : traits.values()) {
            int before = list.size();
            list.removeIf(trait -> trait.getIdentifier().equals(traitId));
            removed += before - list.size();
        }
        return removed;
    }

    @Nullable private static <T> T read(@Nullable Field field, @Nullable Object owner) {
        if (field == null) {
            ContentLog.LOGGER.error("Tinkers changed its material storage, so Tinkers materials cannot be removed or lose traits");
            return null;
        }
        try {
            return ReflectionUtil.cast(field.get(owner));
        } catch (IllegalAccessException e) {
            ContentLog.LOGGER.error("Could not read the Tinkers field {}", field.getName(), e);
            return null;
        }
    }
}
