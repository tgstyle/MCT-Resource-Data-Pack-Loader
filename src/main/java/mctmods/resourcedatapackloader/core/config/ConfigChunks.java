package mctmods.resourcedatapackloader.core.config;

import net.minecraftforge.common.ForgeConfigSpec;

public final class ConfigChunks {
    private final ForgeConfigSpec.IntValue pregenBorderLimit;

    ConfigChunks(ForgeConfigSpec.Builder builder) {
        builder.comment("Limits a pack cannot change: how far pregeneration may reach").push("chunks");
        pregenBorderLimit = builder.comment("The furthest a border may reach, in chunks either way, before making land out to it is refused. This is here to stop a mistake running for weeks, not to be turned up, and a pack cannot set it. A square of 8192 holds 268 million chunks [Default=8192]").defineInRange("pregenBorderLimit", 8192, 1, 1875000);
        builder.pop();
    }

    public int pregenBorderLimit() { return ConfigCore.number(pregenBorderLimit); }
}
