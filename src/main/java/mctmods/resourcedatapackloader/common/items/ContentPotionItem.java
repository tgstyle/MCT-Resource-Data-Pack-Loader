package mctmods.resourcedatapackloader.common.items;

import mctmods.resourcedatapackloader.common.pack.definitions.items.ItemDef;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.concurrent.Registered;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.PotionItem;
import net.minecraft.world.item.alchemy.Potion;
import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraft.world.level.Level;

public final class ContentPotionItem extends PotionItem {
    private final ItemDef def;
    private final Identifier id;
    @Nullable private List<ItemStack> stacks;

    public ContentPotionItem(ItemDef def, Identifier id, Properties properties) {
        super(properties);
        this.def = def;
        this.id = id;
    }

    @Override @Nonnull public Component getName(@Nonnull ItemStack stack) { return stack.getOrDefault(DataComponents.POTION_CONTENTS, PotionContents.EMPTY).getName(Items.POTION.getDescriptionId() + ".effect."); }

    @Override @Nonnull public ItemStack finishUsingItem(@Nonnull ItemStack stack, @Nonnull Level level, @Nonnull LivingEntity entity) {
        ItemStack copy = stack.copy();
        ItemStack left = super.finishUsingItem(stack, level, entity);
        ContentItemRuns.used(this, def, level, entity, copy);
        return left;
    }

    public List<ItemStack> stacks() {
        if (stacks == null) { stacks = resolve(); }
        return stacks;
    }

    private List<ItemStack> resolve() {
        List<ItemStack> found = new ArrayList<>();
        if (def.potionTypes().isEmpty()) {
            for (Holder<Potion> potion : BuiltInRegistries.POTION.listElements().toList()) {
                if (potion.unwrapKey().map(key -> key.identifier().getNamespace().equals(id.getNamespace())).orElse(false)) { found.add(filled(potion)); }
            }
            return found;
        }
        for (String name : def.potionTypes()) {
            Identifier key = Identifier.tryParse(name);
            Holder<Potion> potion = Registered.holder(BuiltInRegistries.POTION, key);
            if (potion == null) {
                ContentLog.LOGGER.warn("Potion bottle {} names potion type '{}', which is not registered, so it is left out. If the pack does define it, check whether content.potions is off", id, name);
                continue;
            }
            found.add(filled(potion));
        }
        return found;
    }

    private ItemStack filled(Holder<Potion> potion) {
        ItemStack stack = new ItemStack(this);
        stack.set(DataComponents.POTION_CONTENTS, new PotionContents(potion));
        return stack;
    }
}
