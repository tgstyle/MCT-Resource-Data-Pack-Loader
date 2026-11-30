package mctmods.resourcedatapackloader.common.pack.definitions.items;

import java.util.List;
import net.minecraft.world.item.ItemStack;

public final class BowDef {
    public final int durability;
    public final float damage;
    public final float velocity;
    public final float drawTime;
    public final float inaccuracy;
    public final List<String> ammo;
    public final String repairItem;
    public final String repairOre;
    private ItemStack repair = ItemStack.EMPTY;

    public BowDef(int durability, float damage, float velocity, float drawTime, float inaccuracy, List<String> ammo, String repairItem, String repairOre) {
        this.durability = durability;
        this.damage = damage;
        this.velocity = velocity;
        this.drawTime = drawTime;
        this.inaccuracy = inaccuracy;
        this.ammo = ammo;
        this.repairItem = repairItem;
        this.repairOre = repairOre;
    }

    public void resolveRepair(ItemStack stack) { this.repair = stack; }

    public ItemStack getRepair() { return repair; }
}
