package mctmods.resourcedatapackloader.common.loot;

import mctmods.resourcedatapackloader.ResourceDataPackLoader;
import mctmods.resourcedatapackloader.common.scripts.ScriptLootRoll;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import javax.annotation.Nonnull;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.neoforged.neoforge.common.loot.IGlobalLootModifier;
import net.neoforged.neoforge.common.loot.LootModifier;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

public final class RolledLoot extends LootModifier {
    public static final MapCodec<RolledLoot> CODEC = RecordCodecBuilder.mapCodec(instance -> codecStart(instance).apply(instance, RolledLoot::new));
    public static final DeferredRegister<MapCodec<? extends IGlobalLootModifier>> REGISTER = DeferredRegister.create(NeoForgeRegistries.Keys.GLOBAL_LOOT_MODIFIER_SERIALIZERS, ResourceDataPackLoader.MOD_ID);

    static { REGISTER.register("rolled_loot", () -> CODEC); }

    public RolledLoot(LootItemCondition[] conditions) { super(conditions); }

    @Override @Nonnull public MapCodec<? extends IGlobalLootModifier> codec() { return CODEC; }

    @Override @Nonnull protected ObjectArrayList<ItemStack> doApply(@Nonnull ObjectArrayList<ItemStack> generatedLoot, @Nonnull LootContext context) {
        LootRemovals.stripRolled(context.getQueriedLootTableId(), generatedLoot);
        ScriptLootRoll.fire(context.getQueriedLootTableId(), context, generatedLoot);
        return generatedLoot;
    }
}
