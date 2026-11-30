package mctmods.resourcedatapackloader.common.items.derived;

import mctmods.resourcedatapackloader.common.items.ContentItemRuns;
import mctmods.resourcedatapackloader.common.pack.definitions.items.ItemDef;
import mctmods.resourcedatapackloader.common.pack.loading.ContentRegistry;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.registries.ForgeRegistries;

public final class DerivedUse {
    private DerivedUse() {}

    public static void onUse(PlayerInteractEvent.RightClickItem event) {
        Player player = event.getEntity();
        ItemStack held = event.getItemStack();
        Item item = held.getItem();
        ResourceLocation name = ForgeRegistries.ITEMS.getKey(item);
        if (held.isEmpty() || name == null || player.level().isClientSide || player.getCooldowns().isOnCooldown(item)) { return; }
        ItemDef def = ContentRegistry.itemDef(name);
        if (def == null || def.derived() == null || def.firework() != null || def.runs().isEmpty() && def.script() == null && def.cooldown() <= 0) { return; }
        ContentItemRuns.finish(player.level(), player, event.getHand(), item, def);
    }
}
