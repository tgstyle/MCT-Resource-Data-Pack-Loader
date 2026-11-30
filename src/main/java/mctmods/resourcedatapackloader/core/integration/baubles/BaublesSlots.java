package mctmods.resourcedatapackloader.core.integration.baubles;

import mctmods.resourcedatapackloader.ResourceDataPackLoader;
import mctmods.resourcedatapackloader.common.items.IContentItem;
import mctmods.resourcedatapackloader.common.pack.definitions.items.ItemDef;
import mctmods.resourcedatapackloader.common.pack.loading.ContentRegistry;

import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import net.minecraftforge.event.AttachCapabilitiesEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

public final class BaublesSlots {
    private static final ResourceLocation KEY = ResourceDataPackLoader.rdpl("worn");

    private BaublesSlots() {}

    public static void register() { MinecraftForge.EVENT_BUS.register(BaublesSlots.class); }

    @SubscribeEvent public static void onAttach(AttachCapabilitiesEvent<ItemStack> event) {
        Item item = event.getObject().getItem();
        if (!(item instanceof IContentItem)) { return; }
        ItemDef def = ContentRegistry.itemDef(item);
        if (def == null || def.bauble.isEmpty()) { return; }
        ICapabilityProvider provider = BaublesPouch.provider(def.bauble);
        if (provider != null) { event.addCapability(KEY, provider); }
    }
}
