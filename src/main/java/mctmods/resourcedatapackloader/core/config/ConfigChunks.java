package mctmods.resourcedatapackloader.core.config;

import net.neoforged.neoforge.common.ModConfigSpec;
import java.util.List;

public final class ConfigChunks {
    private final ModConfigSpec.BooleanValue saysCard;
    private final ModConfigSpec.ConfigValue<String> saysIcon;
    private final ModConfigSpec.ConfigValue<String> saysColor;
    private final ModConfigSpec.ConfigValue<String> saysImage;
    private final ModConfigSpec.BooleanValue saysBackground;
    private final ModConfigSpec.ConfigValue<String> saysFont;
    private final ModConfigSpec.BooleanValue toasts;
    private final ModConfigSpec.ConfigValue<List<? extends String>> hiddenToasts;
    private final ModConfigSpec.ConfigValue<List<? extends String>> welcomeSays;
    private final ModConfigSpec.IntValue pregenOnNewWorld;
    private final ModConfigSpec.BooleanValue pregenToBorder;
    private final ModConfigSpec.IntValue pregenBorderLimit;
    private final ModConfigSpec.ConfigValue<List<? extends String>> pregenDimensions;
    private final ModConfigSpec.BooleanValue pregenAllDimensions;
    private final ModConfigSpec.ConfigValue<List<? extends String>> pregenDimensionsWhenEntered;
    private final ModConfigSpec.BooleanValue pregenResume;
    private final ModConfigSpec.IntValue pregenChunksInFlight;
    private final ModConfigSpec.ConfigValue<String> pregenRunningSays;
    private final ModConfigSpec.ConfigValue<String> pregenFinishedSays;
    private final ModConfigSpec.ConfigValue<String> pregenStoppedSays;
    private final ModConfigSpec.ConfigValue<String> pregenSpectatingSays;
    private final ModConfigSpec.ConfigValue<String> pregenLogo;
    private final ModConfigSpec.BooleanValue pregenBackup;
    private final ModConfigSpec.ConfigValue<String> pregenBackupSays;
    private final ModConfigSpec.ConfigValue<String> resetSays;
    private final ModConfigSpec.ConfigValue<String> resetSendsTo;
    private final ModConfigSpec.ConfigValue<String> resetRuns;
    private final ModConfigSpec.BooleanValue resetClearsEntities;
    private final ModConfigSpec.BooleanValue resetClearsScores;
    private final ModConfigSpec.BooleanValue resetClearsInventory;
    private final ModConfigSpec.BooleanValue resetClearsExperience;
    private final ModConfigSpec.BooleanValue resetClearsGates;
    private final ModConfigSpec.BooleanValue resetClearsCards;
    private final ModConfigSpec.BooleanValue resetClearsData;
    private final ModConfigSpec.BooleanValue resetClearsClaims;
    private final ModConfigSpec.BooleanValue resetClearsOwnership;
    private final ModConfigSpec.BooleanValue resetClearsEnderChest;
    private final ModConfigSpec.IntValue spawnChunkRadius;
    private final ModConfigSpec.ConfigValue<List<? extends String>> spawnChunkRadii;

    ConfigChunks(ModConfigSpec.Builder builder) {
        builder.comment("What this mod says to players and how it shows it, and the land made before anybody plays").push("chunks");
        saysCard = builder.comment("True shows the lines this mod says, the welcome, the land-making note a player joining mid-run gets and the end of the run (the running progress stays on the action bar), and the threat lines, as a card in the lower right corner instead of in chat. The card slides in, stays eight seconds and fades, and shows over an open screen too. False leaves them in chat [Default=false]").define("saysCard", false);
        saysIcon = builder.comment("An item drawn on the card, e.g. minecraft:compass. Empty draws none [Default=]").define("saysIcon", "");
        saysColor = builder.comment("The card's background color as hex, e.g. 1E2630. Empty uses a dark slate [Default=]").define("saysColor", "");
        saysImage = builder.comment("A PNG from the pack's client assets stretched over the card as its background, e.g. rubyworld:textures/gui/card.png, drawn over the color. Empty draws none [Default=]").define("saysImage", "");
        saysBackground = builder.comment("True draws the card's panel, border and color stripe, and the dark backdrop behind the welcome and the hold notes. False leaves only the text, which keeps its shadow, and saysImage if one is set [Default=true]").define("saysBackground", true);
        saysFont = builder.comment("A font for the card's text, named as namespace:name, e.g. rubyworld:runes for the pack's assets/rubyworld/font/runes.json. Empty uses the game's font [Default=]").define("saysFont", "");
        toasts = builder.comment("True shows the game's toasts, the pop-ups in the upper right corner for advancements, unlocked recipes, tutorial hints and system notices, other mods' toasts included. False shows none. Takes effect on the next world or server joined [Default=false]").define("toasts", false);
        hiddenToasts = builder.comment("Toasts never shown, even when toasts shows their kind: a system toast by its id, such as unsecure_server_warning, the warning that a server does not enforce secure chat, or any other toast by its full class name, such as net.minecraft.client.gui.components.toasts.RecipeToast. Takes effect on the next world or server joined [Default=[\"unsecure_server_warning\"]]").defineListAllowEmpty("hiddenToasts", List.of("unsecure_server_warning"), ConfigCore.BLANK, ConfigCore.IS_TEXT);
        welcomeSays = builder.comment("Welcome lines, shown in green on every login and after pregeneration. A bare entry is the line for everywhere; a dimension=message entry overrides it for that dimension and also greets every arrival there, e.g. minecraft:the_nether=Welcome to the Nether!. An empty message after the = mutes that dimension; an empty list shows nothing. Left at this default it speaks each player's language [Default=[Welcome to your World!]]").defineListAllowEmpty("welcomeSays", List.of(Config.WELCOME), ConfigCore.BLANK, ConfigCore.IS_TEXT);
        pregenOnNewWorld = builder.comment("How far around the spawn, in chunks, a world has its land made before anybody plays it. The game makes 12 chunks around the spawn on its own, so 12 is the floor and 0 means that floor rather than nothing: the ground the game was going to make anyway is adopted and lit in one organized pass instead of trickling in. Raise it to reach further than the game does [Default=0]").defineInRange("pregenOnNewWorld", 0, 0, 8192);
        pregenToBorder = builder.comment("True has a new world's land made out to its world border instead of a set number of chunks, centered on the border rather than the spawn. A world whose border was never moved in has no border to reach and is passed over. False uses the set number of chunks around the spawn instead [Default=false]").define("pregenToBorder", false);
        pregenBorderLimit = builder.comment("The furthest a border may reach, in chunks either way, before making land out to it is refused. This is here to stop a mistake running for weeks, not to be turned up, and a pack cannot set it. A square of 8192 holds 268 million chunks [Default=8192]").defineInRange("pregenBorderLimit", 8192, 1, 1875000);
        pregenDimensions = builder.comment("Which dimensions a new world has its land made in, by id, in the order given, one after another [Default=[minecraft:overworld]]").defineListAllowEmpty("pregenDimensions", List.of("minecraft:overworld"), ConfigCore.BLANK, ConfigCore.IS_TEXT);
        pregenAllDimensions = builder.comment("True makes the land of every dimension the server holds, modded ones included, the overworld first and the rest in id order, instead of only those in pregenDimensions. Ones named in pregenDimensionsWhenEntered are still left for their first visitor. False makes only those in pregenDimensions [Default=false]").define("pregenAllDimensions", false);
        pregenDimensionsWhenEntered = builder.comment("Dimensions whose land is made not up front but the first time anybody sets foot in them, to the same reach, holding everybody the same way until it is done. One named here and in pregenDimensions is simply made up front [Default=[]]").defineListAllowEmpty("pregenDimensionsWhenEntered", List.of(), ConfigCore.BLANK, ConfigCore.IS_TEXT);
        pregenResume = builder.comment("True has a run that was stopped or cut short pick up where it left off next time the world is loaded. False has it start again [Default=false]").define("pregenResume", false);
        pregenChunksInFlight = builder.comment("How many chunks a land-making run asks the game for at once. More keeps the generation threads busier and the server less responsive to whoever is held watching [Default=32]").defineInRange("pregenChunksInFlight", 32, 1, 512);
        pregenRunningSays = builder.comment("The progress message players see while the world generates, where %d is the percentage and a second %s the dimension. Empty tells them nothing. Left at this default it speaks each player's language [Default=" + Config.PREGEN_RUNNING + "]").define("pregenRunningSays", Config.PREGEN_RUNNING);
        pregenFinishedSays = builder.comment("The message players see when generation finishes. Empty tells them nothing. Left at this default it speaks each player's language [Default=" + Config.PREGEN_FINISHED + "]").define("pregenFinishedSays", Config.PREGEN_FINISHED);
        pregenStoppedSays = builder.comment("The message players see when generation is stopped early. Empty tells them nothing. Left at this default it speaks each player's language [Default=" + Config.PREGEN_STOPPED + "]").define("pregenStoppedSays", Config.PREGEN_STOPPED);
        pregenSpectatingSays = builder.comment("The mid-screen message players see while held in spectator during world generation. Empty shows nothing. Left at this default it speaks each player's language [Default=" + Config.PREGEN_SPECTATING + "]").define("pregenSpectatingSays", Config.PREGEN_SPECTATING);
        pregenLogo = builder.comment("Where the logo stands when pregeneration finishes: left, center or right, above the mid-screen text. It is always shown; an unknown word is read as center [Default=center]").define("pregenLogo", "center");
        pregenBackup = builder.comment("True copies the world to a pristine backup once pregeneration finishes, while the players are still held. The copy is what a reset would restore, and a copy whose packs no longer match is thrown away and kept afresh. False makes no backup [Default=false]").define("pregenBackup", false);
        pregenBackupSays = builder.comment("The mid-screen message players see while that backup is copied. Empty shows nothing [Default=Pack requested world backup]").define("pregenBackupSays", "Pack requested world backup");
        resetSays = builder.comment("The mid-screen line players are shown while /rdpl reset puts the map back. Empty resets quietly [Default=Pack requested map reset]").define("resetSays", "Pack requested map reset");
        resetSendsTo = builder.comment("Where players are put by a reset: spawn, a position as x,y,z, or dimension:x,y,z to send them into another world [Default=spawn]").define("resetSendsTo", "spawn");
        resetRuns = builder.comment("A function run after a reset has cleared the map, named namespace:path. Empty runs nothing [Default=empty]").define("resetRuns", "");
        resetClearsEntities = builder.comment("True removes every entity that is not a player when the map resets. False leaves entities in place [Default=true]").define("resetClearsEntities", true);
        resetClearsScores = builder.comment("True sets every objective the pack keeps back to nothing when the map resets, so a new match starts from zero. Teams themselves are kept. False leaves the objectives as they were [Default=true]").define("resetClearsScores", true);
        resetClearsInventory = builder.comment("True empties every player's inventory, armor and off hand included, when the map is reset. False leaves inventories as they are [Default=false]").define("resetClearsInventory", false);
        resetClearsExperience = builder.comment("True sets every player's experience back to level zero when the map is reset. False leaves experience as it is [Default=false]").define("resetClearsExperience", false);
        resetClearsGates = builder.comment("True forgets every team's gate unlocks and tallies when the map is reset; false keeps them [Default=false]").define("resetClearsGates", false);
        resetClearsCards = builder.comment("True forgets which once-only cards have fired in the world when the map is reset, so they can fire again; false keeps them [Default=false]").define("resetClearsCards", false);
        resetClearsData = builder.comment("True empties the data scripts keep, the world's, every player's and every team's, when the map is reset; false keeps it [Default=false]").define("resetClearsData", false);
        resetClearsClaims = builder.comment("True releases every claimed chunk when the map is reset; false keeps the claims [Default=false]").define("resetClearsClaims", false);
        resetClearsOwnership = builder.comment("True forgets every claim owner record when the map is reset; false keeps them [Default=false]").define("resetClearsOwnership", false);
        resetClearsEnderChest = builder.comment("True empties every player's ender chest when the map is reset; false leaves ender chests alone [Default=false]").define("resetClearsEnderChest", false);
        spawnChunkRadius = builder.comment("How far from the spawn point, in blocks, chunks are held loaded whether or not a player is there, rounded to whole chunks as (blocks + 8) / 16 each way, so 128 holds 8 chunks each way. As a world starts, the overworld prepares a square 4 chunks wider each way before the server is ready. 0 prepares and holds none, so the spawn area unloads like anywhere else [Default=128]").defineInRange("spawnChunkRadius", 128, 0, 1024);
        spawnChunkRadii = builder.comment("A radius for the overworld written as dimension=blocks, as in minecraft:overworld=64, which overrides spawnChunkRadius. Only the overworld has spawn chunks, so an entry for any other dimension changes nothing [Default=[]]").defineListAllowEmpty("spawnChunkRadii", List.of(), ConfigCore.BLANK, ConfigCore.IS_TEXT);
        builder.pop();
    }

    public int pregenOnNewWorld() { return ConfigCore.number(pregenOnNewWorld); }

    public boolean pregenToBorder() { return ConfigCore.flag(pregenToBorder); }

    public int pregenBorderLimit() { return ConfigCore.number(pregenBorderLimit); }

    public List<String> pregenDimensions() { return ConfigCore.strings(pregenDimensions); }

    public boolean pregenAllDimensions() { return ConfigCore.flag(pregenAllDimensions); }

    public List<String> pregenDimensionsWhenEntered() { return ConfigCore.strings(pregenDimensionsWhenEntered); }

    public boolean pregenResume() { return ConfigCore.flag(pregenResume); }

    public int pregenChunksInFlight() { return ConfigCore.number(pregenChunksInFlight); }

    public String pregenRunningSays() { return ConfigCore.text(pregenRunningSays); }

    public String pregenFinishedSays() { return ConfigCore.text(pregenFinishedSays); }

    public String pregenStoppedSays() { return ConfigCore.text(pregenStoppedSays); }

    public String pregenSpectatingSays() { return ConfigCore.text(pregenSpectatingSays); }

    public String pregenLogo() { return ConfigCore.text(pregenLogo); }

    public boolean pregenBackup() { return ConfigCore.flag(pregenBackup); }

    public String pregenBackupSays() { return ConfigCore.text(pregenBackupSays); }

    public String resetSays() { return ConfigCore.text(resetSays); }

    public String resetSendsTo() { return ConfigCore.text(resetSendsTo); }

    public String resetRuns() { return ConfigCore.text(resetRuns); }

    public boolean resetClearsEntities() { return ConfigCore.flag(resetClearsEntities); }

    public boolean resetClearsScores() { return ConfigCore.flag(resetClearsScores); }

    public boolean resetClearsInventory() { return ConfigCore.flag(resetClearsInventory); }

    public boolean resetClearsExperience() { return ConfigCore.flag(resetClearsExperience); }

    public boolean resetClearsGates() { return ConfigCore.flag(resetClearsGates); }

    public boolean resetClearsCards() { return ConfigCore.flag(resetClearsCards); }

    public boolean resetClearsData() { return ConfigCore.flag(resetClearsData); }

    public boolean resetClearsClaims() { return ConfigCore.flag(resetClearsClaims); }

    public boolean resetClearsOwnership() { return ConfigCore.flag(resetClearsOwnership); }

    public boolean resetClearsEnderChest() { return ConfigCore.flag(resetClearsEnderChest); }

    public int spawnChunkRadius() { return ConfigCore.number(spawnChunkRadius); }

    public List<String> spawnChunkRadii() { return ConfigCore.strings(spawnChunkRadii); }

    public boolean saysCard() { return ConfigCore.flag(saysCard); }

    public String saysIcon() { return ConfigCore.text(saysIcon); }

    public String saysColor() { return ConfigCore.text(saysColor); }

    public String saysImage() { return ConfigCore.text(saysImage); }

    public boolean saysBackground() { return ConfigCore.flag(saysBackground); }

    public String saysFont() { return ConfigCore.text(saysFont); }

    public boolean toasts() { return ConfigCore.flag(toasts); }

    public List<String> hiddenToasts() { return ConfigCore.strings(hiddenToasts); }

    public List<String> welcomeSays() { return ConfigCore.strings(welcomeSays); }
}
