package mctmods.resourcedatapackloader.core.config;

import net.minecraftforge.common.ForgeConfigSpec;

public final class ConfigWorldgen {
    private final ForgeConfigSpec.BooleanValue load;
    private final ForgeConfigSpec.BooleanValue worldgenDebug;
    private final ForgeConfigSpec.ConfigValue<String> worldTemplate;
    private final ForgeConfigSpec.BooleanValue tellWorldType;
    private final ForgeConfigSpec.IntValue worldBorderLimit;
    private final ForgeConfigSpec.ConfigValue<String> flatBedrockRetrogenKey;
    private final ForgeConfigSpec.ConfigValue<String> retrogenKey;
    private final ForgeConfigSpec.IntValue retrogenChunksPerTick;

    ConfigWorldgen(ForgeConfigSpec.Builder builder) {
        builder.comment("What generates in the world, and what is stopped from generating").push("worldgen");
        load = builder.comment("True generates what the worldgen/*.json entries describe in new chunks; false generates none. Chunks that already exist are not changed [Default=true]").define("load", true);
        worldgenDebug = builder.comment("True writes the debug lines other messages refer to into logs/rdpl.log, such as which pack served a file and what each command did; false writes none. Very verbose [Default=false]").define("worldgenDebug", false);
        worldTemplate = builder.comment("Which world template's settings apply. A pack adds one in worldtemplates/*.json and you name it here as namespace:name. 'auto' picks the template from the highest priority pack. Empty uses none [Default=auto]").define("worldTemplate", "auto");
        tellWorldType = builder.comment("True tells a player in chat, as they join a world made with the generated preset, which template shaped it; false tells none. A pack cannot set this [Default=true]").define("tellWorldType", true);
        worldBorderLimit = builder.comment("The widest border a pack is allowed to ask for through worldBorder. A pack asking for more is refused and the border is left where the game puts it. A pack cannot set this [Default=60000000]").defineInRange("worldBorderLimit", 60000000, 1, 60000000);
        flatBedrockRetrogenKey = builder.comment("Change this to make every chunk eligible for bedrock flattening again [Default=0000]").define("flatBedrockRetrogenKey", "0000");
        retrogenKey = builder.comment("Change this to make every chunk eligible for retrogen again, for every worldgen entry. New veins are added on top of what is already there [Default=0000]").define("retrogenKey", "0000");
        retrogenChunksPerTick = builder.comment("How many already generated chunks to catch up per tick. Higher is faster but stutters more [Default=2]").defineInRange("retrogenChunksPerTick", 2, 1, Integer.MAX_VALUE);
        builder.pop();
    }

    public boolean loadOff() { return !ConfigCore.flag(load); }

    public boolean worldgenDebug() { return ConfigCore.flag(worldgenDebug); }

    public String worldTemplate() { return ConfigCore.text(worldTemplate); }

    public boolean tellWorldType() { return ConfigCore.flag(tellWorldType); }

    public int worldBorderLimit() { return ConfigCore.number(worldBorderLimit); }

    public String flatBedrockRetrogenKey() { return ConfigCore.text(flatBedrockRetrogenKey); }

    public String retrogenKey() { return ConfigCore.text(retrogenKey); }

    public int retrogenChunksPerTick() { return ConfigCore.number(retrogenChunksPerTick); }
}
