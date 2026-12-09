package mctmods.resourcedatapackloader.common.loot;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.function.Consumer;
import java.util.function.Predicate;
import javax.annotation.Nullable;
import net.minecraft.advancements.predicates.ItemPredicate;
import net.minecraft.resources.RegistryOps;
import net.minecraft.world.item.ItemStack;

final class LootItemPredicates {
    private LootItemPredicates() {}

    @Nullable static Predicate<ItemStack> decode(RegistryOps<JsonElement> ops, JsonObject wrapper, Consumer<String> error) {
        ItemPredicate decoded = ItemPredicate.CODEC.parse(ops, wrapper).resultOrPartial(error).orElse(null);
        return decoded == null ? null : decoded::test;
    }
}
