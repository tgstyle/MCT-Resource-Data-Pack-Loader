package mctmods.resourcedatapackloader.client.renderer;

import mctmods.resourcedatapackloader.common.pack.definitions.entities.EntityTypeDef;
import mctmods.resourcedatapackloader.common.pack.definitions.entities.EntityVariantDef;

import net.minecraftforge.fml.client.registry.IRenderFactory;

public final class PackRenders {
    private PackRenders() {}

    @SuppressWarnings("rawtypes") public static IRenderFactory factory(EntityVariantDef def, EntityTypeDef type) {
        switch (type.kind) {
            case EntityTypeDef.PROJECTILE: return manager -> new RenderPackItem(manager, type.item.isEmpty() ? type.arrowItem : type.item);
            case EntityTypeDef.ARROW: return RenderPackArrow::new;
            case EntityTypeDef.NONLIVING: return RenderPackNone::new;
            default: return manager -> new RenderPackLiving(manager, def);
        }
    }
}
