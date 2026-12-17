package mctmods.resourcedatapackloader.core.config;

import mctmods.resourcedatapackloader.common.pack.loading.ContentControl;

import net.minecraftforge.common.ForgeConfigSpec;

public final class ConfigControl {
    private final ForgeConfigSpec.ConfigValue<String> terrain;
    private final ForgeConfigSpec.ConfigValue<String> replacements;
    private final ForgeConfigSpec.ConfigValue<String> entities;
    private final ForgeConfigSpec.ConfigValue<String> chunks;
    private final ForgeConfigSpec.ConfigValue<String> bedrock;
    private final ForgeConfigSpec.ConfigValue<String> voidWorld;
    private final ForgeConfigSpec.ConfigValue<String> ores;
    private final ForgeConfigSpec.ConfigValue<String> generators;
    private final ForgeConfigSpec.ConfigValue<String> biomes;
    private final ForgeConfigSpec.ConfigValue<String> spawning;
    private final ForgeConfigSpec.ConfigValue<String> structures;
    private final ForgeConfigSpec.ConfigValue<String> villages;
    private final ForgeConfigSpec.ConfigValue<String> commands;
    private final ForgeConfigSpec.ConfigValue<String> recipes;
    private final ForgeConfigSpec.ConfigValue<String> blastPlaster;
    private final ForgeConfigSpec.ConfigValue<String> ownership;
    private final ForgeConfigSpec.ConfigValue<String> claims;
    private final ForgeConfigSpec.ConfigValue<String> server;

    ConfigControl(ForgeConfigSpec.Builder builder) {
        builder.comment("Who decides each group of settings. 'default' lets the pack decide and uses this mod's own defaults for what it leaves out, 'global' ignores the pack's settings and uses those defaults for all of the group, 'off' disables the group entirely and no pack can turn it back on").push("control");
        terrain = builder.comment("The world's name and seed at creation, generatorOptions, the cave regions, the cloud height and the seams between worlds [default|global|off]").define("terrain", ContentControl.DEFAULT);
        chunks = builder.comment("The spawn chunk radius, pregeneration, retrogen and the reset, the welcome lines and the says card [default|global|off]").define("chunks", ContentControl.DEFAULT);
        bedrock = builder.comment("Flat bedrock and its dimension and biome lists [default|global|off]").define("bedrock", ContentControl.DEFAULT);
        voidWorld = builder.comment("Void world generation and its platform [default|global|off]").define("voidWorld", ContentControl.DEFAULT);
        ores = builder.comment("Blocking ore generation by mod and by ore type [default|global|off]").define("ores", ContentControl.DEFAULT);
        generators = builder.comment("Blocking other mods' world generation by mod, by type and by dimension [default|global|off]").define("generators", ContentControl.DEFAULT);
        biomes = builder.comment("Blocking biomes by mod and by name, and what replaces them [default|global|off]").define("biomes", ContentControl.DEFAULT);
        spawning = builder.comment("Mob spawn caps, hostile spawn rates and the light cap [default|global|off]").define("spawning", ContentControl.DEFAULT);
        replacements = builder.comment("Block replacement in chunks that already exist [default|global|off]").define("replacements", ContentControl.DEFAULT);
        entities = builder.comment("The slower pace of entities far from every player [default|global|off]").define("entities", ContentControl.DEFAULT);
        structures = builder.comment("Vanilla structures switched off, their spacing, separation, spawn distance, biomes, spawns, pins and terrain adaptation [default|global|off]").define("structures", ContentControl.DEFAULT);
        villages = builder.comment("The city and village streets a pack lays: their shape, dress, bridges, tunnels, rails, plots and plaza [default|global|off]").define("villages", ContentControl.DEFAULT);
        commands = builder.comment("Who may run the mod's own commands: the goto permission levels [default|global|off]").define("commands", ContentControl.DEFAULT);
        recipes = builder.comment("Recipe and furnace blocking and their whitelists [default|global|off]").define("recipes", ContentControl.DEFAULT);
        blastPlaster = builder.comment("Blast Plaster explosion handling driven from packs, with per dimension settings [default|global|off]").define("blastPlaster", ContentControl.DEFAULT);
        ownership = builder.comment("Which blocks are owned and what happens to them when a team changes, from packs [default|global|off]").define("ownership", ContentControl.DEFAULT);
        claims = builder.comment("Claims settings from packs: who may claim, how, and what is protected [default|global|off]").define("claims", ContentControl.DEFAULT);
        server = builder.comment("The server.properties lines a pack may set, written into server.properties on a dedicated server: the game mode, the difficulty, pvp, flight, spawn protection, the Nether, command blocks, the idle timeout, the motd, the world size, structures, mob spawning, the view and simulation distances, and commands on a world opened to LAN [default|global|off]").define("server", ContentControl.DEFAULT);
        builder.pop();
    }

    public String terrain() { return ConfigCore.text(terrain); }

    public String chunks() { return ConfigCore.text(chunks); }

    public String bedrock() { return ConfigCore.text(bedrock); }

    public String voidWorld() { return ConfigCore.text(voidWorld); }

    public String ores() { return ConfigCore.text(ores); }

    public String generators() { return ConfigCore.text(generators); }

    public String biomes() { return ConfigCore.text(biomes); }

    public String spawning() { return ConfigCore.text(spawning); }

    public String structures() { return ConfigCore.text(structures); }

    public String villages() { return ConfigCore.text(villages); }

    public String commands() { return ConfigCore.text(commands); }

    public String recipes() { return ConfigCore.text(recipes); }

    public String blastPlaster() { return ConfigCore.text(blastPlaster); }

    public String ownership() { return ConfigCore.text(ownership); }

    public String claims() { return ConfigCore.text(claims); }

    public String replacements() { return ConfigCore.text(replacements); }

    public String entities() { return ConfigCore.text(entities); }

    public String server() { return ConfigCore.text(server); }
}
