package mctmods.resourcedatapackloader.core.integration.betweenlands;

import java.util.List;
import javax.annotation.Nonnull;
import net.minecraft.entity.Entity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import net.minecraft.world.storage.loot.LootContext;
import net.minecraft.world.storage.loot.LootTable;
import thebetweenlands.common.recipe.misc.AnimatorRecipe;

@SuppressWarnings("unused") public final class BetweenlandsAnimatorRecipe extends AnimatorRecipe {
    private final ResourceLocation table;

    public BetweenlandsAnimatorRecipe(ItemStack input, int fuel, int life, ItemStack result) {
        super(input, fuel, life, result);
        this.table = null;
    }

    public BetweenlandsAnimatorRecipe(ItemStack input, int fuel, int life, ResourceLocation lootTable) {
        super(input, fuel, life, lootTable);
        this.table = lootTable;
    }

    public BetweenlandsAnimatorRecipe(ItemStack input, int fuel, int life, Class<? extends Entity> entity) {
        super(input, fuel, life, entity);
        this.table = null;
    }

    public BetweenlandsAnimatorRecipe(ItemStack input, int fuel, int life, Class<? extends Entity> entity, ResourceLocation render) {
        super(input, fuel, life, entity);
        this.table = null;
        setRenderEntity(render);
    }

    @Nonnull @Override public ItemStack onAnimated(World world, BlockPos pos, ItemStack stack) {
        if (table == null || !(world instanceof WorldServer)) { return super.onAnimated(world, pos, stack); }
        LootTable loot = world.getLootTableManager().getLootTableFromLocation(table);
        List<ItemStack> drops = loot.generateLootForPools(world.rand, new LootContext.Builder((WorldServer) world).build());
        return drops.isEmpty() ? ItemStack.EMPTY : drops.get(world.rand.nextInt(drops.size()));
    }
}
