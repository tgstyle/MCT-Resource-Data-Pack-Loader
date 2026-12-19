package mctmods.resourcedatapackloader.common.util;

import java.util.function.Consumer;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;

public record ExtraMenuProvider(MenuProvider base, Consumer<RegistryFriendlyByteBuf> writer) implements MenuProvider {
    @Override @Nonnull public Component getDisplayName() { return base.getDisplayName(); }

    @Override @Nullable public AbstractContainerMenu createMenu(int id, @Nonnull Inventory inventory, @Nonnull Player player) { return base.createMenu(id, inventory, player); }

    @Override public boolean shouldTriggerClientSideContainerClosingOnOpen() { return base.shouldTriggerClientSideContainerClosingOnOpen(); }

    @Override public void writeClientSideData(@Nonnull AbstractContainerMenu menu, @Nonnull RegistryFriendlyByteBuf buffer) {
        base.writeClientSideData(menu, buffer);
        writer.accept(buffer);
    }
}
