package mctmods.resourcedatapackloader.common.items;

import javax.annotation.Nonnull;
import net.minecraft.util.text.TextFormatting;
import net.minecraftforge.common.IRarity;

public final class ColorRarity implements IRarity {
    private final TextFormatting color;

    public ColorRarity(TextFormatting color) { this.color = color; }

    @Override @Nonnull public TextFormatting getColor() { return color; }

    @Override @Nonnull public String getName() { return color.getFriendlyName(); }
}
