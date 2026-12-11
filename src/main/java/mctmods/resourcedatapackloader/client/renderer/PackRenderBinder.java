package mctmods.resourcedatapackloader.client.renderer;

import mctmods.resourcedatapackloader.ResourceDataPackLoader;
import mctmods.resourcedatapackloader.common.blocks.bell.logic.TileEntityPackBell;
import mctmods.resourcedatapackloader.common.blocks.container.logic.TileEntityPackContainer;
import mctmods.resourcedatapackloader.common.entities.ContentEntities;
import mctmods.resourcedatapackloader.common.entities.PullingHand;
import mctmods.resourcedatapackloader.common.entities.ReturningThrow;
import mctmods.resourcedatapackloader.common.pack.definitions.entities.EntityVariantDef;
import mctmods.resourcedatapackloader.core.util.Registries;

import net.minecraftforge.client.event.ModelRegistryEvent;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import net.minecraftforge.fml.client.registry.RenderingRegistry;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.registry.EntityEntry;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraftforge.fml.relauncher.Side;

@Mod.EventBusSubscriber(value = Side.CLIENT, modid = ResourceDataPackLoader.MOD_ID) public final class PackRenderBinder {
    private PackRenderBinder() {}

    @SuppressWarnings("unchecked") @SubscribeEvent public static void bind(ModelRegistryEvent event) {
        ClientRegistry.bindTileEntitySpecialRenderer(TileEntityPackContainer.class, new PackContainerRenderer());
        ClientRegistry.bindTileEntitySpecialRenderer(TileEntityPackBell.class, new PackBellRenderer());
        RenderingRegistry.registerEntityRenderingHandler(ReturningThrow.class, RenderReturningThrow::new);
        RenderingRegistry.registerEntityRenderingHandler(PullingHand.class, RenderPullingHand::new);
        for (EntityVariantDef def : ContentEntities.variants()) {
            if (def.type == null) { continue; }
            EntityEntry entry = Registries.find(ForgeRegistries.ENTITIES, def.registryName);
            if (entry == null) { continue; }
            RenderingRegistry.registerEntityRenderingHandler(entry.getEntityClass(), PackRenders.factory(def, def.type));
        }
    }
}
