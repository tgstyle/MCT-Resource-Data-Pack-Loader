package mctmods.resourcedatapackloader.common.items.derived;

import mctmods.resourcedatapackloader.ResourceDataPackLoader;
import mctmods.resourcedatapackloader.common.items.ItemVariants;
import mctmods.resourcedatapackloader.common.pack.definitions.items.ItemDef;
import mctmods.resourcedatapackloader.common.pack.loading.ContentRegistry;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

@Mod.EventBusSubscriber(modid = ResourceDataPackLoader.MOD_ID) public final class DerivedUse {
    private DerivedUse() {}

    @SubscribeEvent(priority = EventPriority.LOW) public static void onUse(PlayerInteractEvent.RightClickItem event) {
        EntityPlayer player = event.getEntityPlayer();
        ItemStack held = event.getItemStack();
        Item item = held.getItem();
        ResourceLocation name = item.getRegistryName();
        if (held.isEmpty() || name == null || player.world.isRemote || player.getCooldownTracker().hasCooldown(item)) { return; }
        ItemDef def = ContentRegistry.itemDef(name);
        if (def == null || def.derived == null || def.firework != null || def.runs.isEmpty() && def.script == null && def.cooldown <= 0) { return; }
        if (ItemVariants.usedToCooldown(def, player.world, player, held, event.getHand(), player.getPosition(), player.getHorizontalFacing())) { ItemVariants.cooldown(player, item, def.cooldown); }
    }
}
