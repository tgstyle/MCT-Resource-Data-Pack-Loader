[Contents](../../HOWTO.md#english) · [← Previous](00-resource-data-pack-loader.md) · [Next →](02-how-packs-work.md)

# Getting started

## What it is

*getting started*

Resource Data Pack Loader (RDPL) reads a single folder, `rdploader`, and does three jobs:

- **Overrides.** A file in the folder replaces the one the game or a mod would have loaded. No toggle, no per-world setup, nothing for players to enable.
- **New content.** JSON definitions register blocks, items, fluids, biomes, dimensions, potions and villagers. No Java, no jar.
- **Control.** Block ore, biome, structure or recipe generation, flatten bedrock, set spawn rates, void the overworld, set world defaults.

## Where files go

*getting started*

A pack has two roots, the same two a vanilla pack has. `assets/` holds what the client draws and hears: models, blockstates, textures, language files, sounds and the intro's texts. `data/` holds everything else: every definition this mod reads, and the vanilla data files a pack replaces. Every path in this guide is written from the namespace onward, so `<namespace>/blocks/*.json` is `data/mypack/blocks/ruby_ore.json` on disk for a pack whose namespace is `mypack`, and `<namespace>/models/` is `assets/mypack/models/`. Each section repeats its own path under its header.

Under `data/`:

| Path                                         | What it holds                                                                                                                                                                                             |
| -------------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `<namespace>/blocks/*.json`                  | Block definitions. [Blocks](03-blocks-and-items-1.md#blocks)                                                                                                                                              |
| `<namespace>/curioslots/*.json`              | Curios slot types an item can be worn in. [Curios slot types](03-blocks-and-items-1.md#curios-slot-types)                                                                                                 |
| `<namespace>/items/*.json`                   | Item definitions. [Items](03-blocks-and-items-1.md#items)                                                                                                                                                 |
| `<namespace>/fluids/*.json`                  | Fluids, with a block and a bucket. [Fluids](03-blocks-and-items-2.md#fluids)                                                                                                                              |
| `<namespace>/fluid_rules/*.json`             | Reactions on vanilla water and lava. [Rules on water and lava](03-blocks-and-items-2.md#rules-on-water-and-lava)                                                                                          |
| `<namespace>/materials/*.json`               | Tool and armor materials. [Materials, tabs, sounds, tags](03-blocks-and-items-2.md#materials-tabs-sounds-tags)                                                                                            |
| `<namespace>/tabs/*.json`                    | Creative tabs. [Materials, tabs, sounds, tags](03-blocks-and-items-2.md#materials-tabs-sounds-tags)                                                                                                       |
| `<namespace>/sounds/*.json`                  | Sound events. [Materials, tabs, sounds, tags](03-blocks-and-items-2.md#materials-tabs-sounds-tags)                                                                                                        |
| `<namespace>/biomes/*.json`                  | Biome definitions. [Biomes](06-the-world.md#biomes)                                                                                                                                                       |
| `<namespace>/worldgen/*.json`                | What generates, and where. [Worldgen entries](07-generating-the-world.md#worldgen-entries)                                                                                                                |
| `<namespace>/caveregions/*.json`             | Named regions painted over the underground. [Cave regions](06-the-world.md#cave-regions)                                                                                                                  |
| `<namespace>/dimensions/*.json`              | Dimension definitions. [Dimensions](06-the-world.md#dimensions)                                                                                                                                           |
| `<namespace>/worldtemplates/*.json`          | A whole world's settings in one file. [World templates](06-the-world.md#world-templates)                                                                                                                  |
| `<namespace>/worldintro/*.json`              | Pages shown when a player enters the world. [World intro](08-game-modes.md#world-intro)                                                                                                                   |
| `<namespace>/gates/*.json`                   | Conditions on portals and dimensions. [Portals and gates](06-the-world.md#portals-and-gates)                                                                                                              |
| `<namespace>/gamerules/*.json`               | Game rules for new worlds. [Game rules](06-the-world.md#game-rules)                                                                                                                                       |
| `<namespace>/teams/*.json`                   | Sides on the vanilla scoreboard, and what joins them. [Teams](08-game-modes.md#teams)                                                                                                                     |
| `<namespace>/scoring/*.json`                 | Objectives, points and how a match ends. [Scoring](08-game-modes.md#scoring)                                                                                                                              |
| `<namespace>/raids/*.json`                   | Waves that come for a village when a player brings an omen into it. [Raids](08-game-modes.md#raids)                                                                                                       |
| `<namespace>/entities/*.json`                | Entity variants built on entities that already exist. [Entity variants](05-creatures-and-hazards.md#entity-variants)                                                                                      |
| `<namespace>/hardness/*.json`                | Mining time and blast multipliers for groups of blocks. [Hardness groups](03-blocks-and-items-2.md#hardness-groups)                                                                                       |
| `<namespace>/affixes/*.json`                 | Random attribute bonuses and sockets an item rolls the first time a player holds it. [Affixes and sockets](04-crafting-loot-and-trade.md#affixes-and-sockets)                                             |
| `<namespace>/gems/*.json`                    | Items an anvil fits into a socket for an attribute bonus. [Affixes and sockets](04-crafting-loot-and-trade.md#affixes-and-sockets)                                                                        |
| `<namespace>/anvils/*.json`                  | Enchantments an anvil puts on a named item, an advancement it earns, and a lock until then. [Anvil work](04-crafting-loot-and-trade.md#anvil-work)                                                        |
| `<namespace>/enchanting/*.json`              | What the enchanting table offers, asks and takes: per enchantment, per item and in all. [Enchanting table](04-crafting-loot-and-trade.md#enchanting-table)                                                |
| `<namespace>/sleeping/*.json`                | Whether a bed sets the spawn point, how many players must sleep to skip the night, and the lines said when players sleep, wake and the morning comes. [Sleeping](04-crafting-loot-and-trade.md#sleeping)  |
| `<namespace>/cards/*.json`                   | On-screen cards shown on a trigger, and the messages this mod says itself. [Cards](08-game-modes.md#cards)                                                                                                |
| `<namespace>/dialogs/*.json`                 | Branching talk with an entity variant: text nodes and replies that go on, run a function or show a card. [Dialogs](08-game-modes.md#dialogs)                                                              |
| `<namespace>/dice/*.json`                    | Pack dice with weighted faces, decks of cards, who hears a roll, and the wording of the results. [Dice and decks](08-game-modes.md#dice-and-decks)                                                        |
| `<namespace>/games/*.json`                   | Board games played with mobs as pieces: the board, the pieces and how they move, and what a result pays. [Board games](08-game-modes.md#board-games)                                                      |
| `<namespace>/ranks/*.json`                   | Random tiers a mob can roll as it spawns: extra health, damage, effects, loot and a name tag. [Mob ranks](05-creatures-and-hazards.md#mob-ranks)                                                          |
| `<namespace>/hearts/*.json`                  | Extra hearts a player earns from advancements, a varied diet or a team score, kept with the player, and the ways to lose them again. [Max health rewards](05-creatures-and-hazards.md#max-health-rewards) |
| `<namespace>/orders/*.json`                  | Jobs entity variants do for a player at a chest. [Work orders](05-creatures-and-hazards.md#work-orders)                                                                                                   |
| `<namespace>/exposures/*.json`               | Hazards that expose players near named blocks, carrying named items or in named dimensions, biomes, structures, cave regions or heights. [Exposures](05-creatures-and-hazards.md#exposures)               |
| `<namespace>/overrides/<target>/<name>.json` | Properties of existing blocks, items and potion types, changed in place. [Property overrides](03-blocks-and-items-2.md#property-overrides)                                                                |
| `<namespace>/villages/*.json`                | Plots a city or village can build. [Village plots](07-generating-the-world.md#village-plots)                                                                                                              |
| `<namespace>/pathintersects/*.json`          | Designs painted where village roads meet. [Village roads](09-control-1.md#village-roads)                                                                                                                  |
| `<namespace>/structuremaps/*.json`           | Templates composed into one large building on a grid. [Structure maps](07-generating-the-world.md#structure-maps)                                                                                         |
| `<namespace>/citymaps/*.json`                | A drawn street plan a city is laid out from instead of rolling one. [City layout maps](07-generating-the-world.md#city-layout-maps)                                                                       |
| `<namespace>/portalframes/*.json`            | Frames a player can build and light. [Portal frames](06-the-world.md#portal-frames)                                                                                                                       |
| `<namespace>/blastplaster/*.json`            | What Blast Plaster does after an explosion, per dimension. [Blast Plaster integration](10-other-mods.md#blast-plaster-integration)                                                                        |
| `<namespace>/structures/*.nbt`               | Templates, for saplings, `imprint` and mod overrides. [What you can override](02-how-packs-work.md#what-you-can-override)                                                                                 |
| `<namespace>/recipes/*.json`                 | Crafting recipes, added or replaced. [What you can override](02-how-packs-work.md#what-you-can-override)                                                                                                  |
| `<namespace>/recipe_removals/*.json`         | Recipes deleted by name, namespace or output. [What you can override](02-how-packs-work.md#what-you-can-override)                                                                                         |
| `<namespace>/recipe_swaps/*.json`            | One item replaced by another in crafting and cooking recipes. [Recipe swaps](04-crafting-loot-and-trade.md#recipe-swaps)                                                                                  |
| `<namespace>/zones/*.json`                   | Fixed areas where players may not break, place, use, open or fly. [Zone rules](08-game-modes.md#zone-rules)                                                                                               |
| `<namespace>/schedules/*.json`               | A function run on a timer, once or repeating, as the server. [Schedules](05-creatures-and-hazards.md#schedules)                                                                                           |
| `<namespace>/commands/*.json`                | Your own slash commands with typed arguments that run a function or a script. [Pack commands](11-reference.md#pack-commands)                                                                              |
| `<namespace>/syncdata/*.json`                | Named values kept for each player and for the world, set and shown by cards, dialogs, commands and scripts. [Synced data](05-creatures-and-hazards.md#synced-data)                                        |
| `<namespace>/command_guards/*.json`          | Blocks another command for players until a condition holds. [Command guards](11-reference.md#command-guards)                                                                                              |
| `<namespace>/scripts/events/*.json`          | A script run when a game event fires, such as a block placed or a player logging in. [Scripting](09-control-1.md#scripting)                                                                               |
| `<namespace>/scripts/registries/*.json`      | A script run while the game registers things, to add objects to a registry. [Registry scripts](09-control-1.md#registry-scripts)                                                                          |
| `<namespace>/item_locks/*.json`              | Items hidden from a player's lists until they earn an advancement. [Item locks](04-crafting-loot-and-trade.md#item-locks)                                                                                 |
| `<namespace>/weights/*.json`                 | Item weights, a carrying limit and encumbrance tiers. [Item weights](04-crafting-loot-and-trade.md#item-weights)                                                                                          |
| `<namespace>/recipe_locks/*.json`            | Recipes that stay closed until a player earns an advancement. [Recipe locks](04-crafting-loot-and-trade.md#recipe-locks)                                                                                  |
| `<namespace>/craft_rules/*.json`             | What named crafting recipes make and leave behind, and who may craft them. [Craft rules](04-crafting-loot-and-trade.md#craft-rules)                                                                       |
| `<namespace>/for_each/*.json`                | Generators that write pack files from a template, once per match. [Generators](04-crafting-loot-and-trade.md#generators)                                                                                  |
| `<namespace>/spawn_locks/*.json`             | Mobs that do not spawn until conditions hold. [Spawn locks](05-creatures-and-hazards.md#spawn-locks)                                                                                                      |
| `<namespace>/spawn_swaps/*.json`             | Mobs that spawn as something else, and extra copies beside them. [Spawn swaps](05-creatures-and-hazards.md#spawn-swaps)                                                                                   |
| `<namespace>/hurt_rules/*.json`              | Mobs hurting other mobs are canceled or run a function. [Hurt rules](05-creatures-and-hazards.md#hurt-rules)                                                                                              |
| `<namespace>/disabled/*.json`                | Blocks and items taken out of play. [Disabled blocks and items](04-crafting-loot-and-trade.md#disabled-blocks-and-items)                                                                                  |
| `<namespace>/furnace/*.json`                 | Furnace recipes added and removed. [Furnace recipes and fuels](04-crafting-loot-and-trade.md#furnace-recipes-and-fuels)                                                                                   |
| `<namespace>/tooltips/*.json`                | Extra tooltip lines. [Tooltips](04-crafting-loot-and-trade.md#tooltips)                                                                                                                                   |
| `<namespace>/fuels/*.json`                   | Burn times. [Furnace recipes and fuels](04-crafting-loot-and-trade.md#furnace-recipes-and-fuels)                                                                                                          |
| `<namespace>/brewing/*.json`                 | Brewing stand recipes. [Potions, potion types and brewing](04-crafting-loot-and-trade.md#potions-potion-types-and-brewing)                                                                                |
| `<namespace>/potions/*.json`                 | Potion effects. [Potions, potion types and brewing](04-crafting-loot-and-trade.md#potions-potion-types-and-brewing)                                                                                       |
| `<namespace>/potion_types/*.json`            | Bottled potions built from those effects. [Potions, potion types and brewing](04-crafting-loot-and-trade.md#potions-potion-types-and-brewing)                                                             |
| `<namespace>/enchantments/*.json`            | Custom enchantments. [Enchantments](04-crafting-loot-and-trade.md#enchantments)                                                                                                                           |
| `<namespace>/villagers/*.json`               | Villager professions. [Villagers and trades](04-crafting-loot-and-trade.md#villagers-and-trades)                                                                                                          |
| `<namespace>/trades/*.json`                  | What professions buy and sell. [Villagers and trades](04-crafting-loot-and-trade.md#villagers-and-trades)                                                                                                 |
| `<namespace>/loot_tables/*.json`             | Loot tables, replaced. [What you can override](02-how-packs-work.md#what-you-can-override)                                                                                                                |
| `<namespace>/loot_injections/*.json`         | A pool added to a table that already exists. [What you can override](02-how-packs-work.md#what-you-can-override)                                                                                          |
| `<namespace>/loot_removals/*.json`           | Entries taken out of a table that already exists, or the whole table emptied. [What you can override](02-how-packs-work.md#what-you-can-override)                                                         |
| `<namespace>/block_drops/*.json`             | Extra or replacement drops for blocks a pack does not own. [Block drops](04-crafting-loot-and-trade.md#block-drops)                                                                                       |
| `<namespace>/harvests/*.json`                | Crops that harvest and replant on a right click. [Right-click harvest](04-crafting-loot-and-trade.md#right-click-harvest)                                                                                 |
| `<namespace>/veins/*.json`                   | Groups of blocks a tool mines in one go, with a limit and a hunger cost. [Vein mining](04-crafting-loot-and-trade.md#vein-mining)                                                                         |
| `<namespace>/carries/*.json`                 | Blocks and mobs a player picks up and sets down while sneaking. [Carrying](03-blocks-and-items-1.md#carrying)                                                                                             |
| `<namespace>/breeding/*.json`                | Foods that breed and tempt animals. [Breeding foods](05-creatures-and-hazards.md#breeding-foods)                                                                                                          |
| `<namespace>/mob_drops/*.json`               | Items stripped from or added to what named mobs drop. [Mob drops](04-crafting-loot-and-trade.md#mob-drops)                                                                                                |
| `<namespace>/player_loot/*.json`             | A loot table rolled when a player dies. [Player loot](04-crafting-loot-and-trade.md#player-loot)                                                                                                          |
| `<namespace>/soulbound/*.json`               | Items that stay with the player through death. [Soulbound items](04-crafting-loot-and-trade.md#soulbound-items)                                                                                           |
| `<namespace>/diets/*.json`                   | Rules that make a repeated food feed less and a varied diet feed more. [Food variety](04-crafting-loot-and-trade.md#food-variety)                                                                         |
| `<namespace>/columns/*.json`                 | Runs of falling blocks that break together above a block a player breaks. [Falling columns](04-crafting-loot-and-trade.md#falling-columns)                                                                |
| `<namespace>/leaf_decay/*.json`              | Leaves next to a block that changes decay on a short timer. [Leaf decay](04-crafting-loot-and-trade.md#leaf-decay)                                                                                        |
| `<namespace>/tree_growth/*.json`             | Vanilla and other mods' saplings grow their trees a few blocks at a time. [Tree growth rules](04-crafting-loot-and-trade.md#tree-growth-rules)                                                            |
| `<namespace>/flower_spreads/*.json`          | Extra flowers placed around grass or another block when bone meal is used on it. [Flower spreading](04-crafting-loot-and-trade.md#flower-spreading)                                                       |
| `<namespace>/paired_doors/*.json`            | A door's mirrored neighbor opens and closes with it. [Paired doors](04-crafting-loot-and-trade.md#paired-doors)                                                                                           |
| `<namespace>/piston_conversions/*.json`      | Blocks that turn into another block when a piston pushes them. [Piston conversions](04-crafting-loot-and-trade.md#piston-conversions)                                                                     |
| `<namespace>/item_in_fluid/*.json`           | Dropped items that turn into another item after lying in a fluid. [Item conversions in the world](04-crafting-loot-and-trade.md#item-conversions-in-the-world)                                            |
| `<namespace>/burn_conversions/*.json`        | Dropped items that turn into another item when they catch fire. [Item conversions in the world](04-crafting-loot-and-trade.md#item-conversions-in-the-world)                                              |
| `<namespace>/dispenser_behaviors/*.json`     | What a dispenser does with an item. [Dispenser behaviors](04-crafting-loot-and-trade.md#dispenser-behaviors)                                                                                              |
| `<namespace>/explosion_conversions/*.json`   | Blocks and dropped items an explosion turns into something else. [Explosion conversions](04-crafting-loot-and-trade.md#explosion-conversions)                                                             |
| `<namespace>/wandering_traders/*.json`       | Trades added to or removed from the wandering trader. [Wandering trader](04-crafting-loot-and-trade.md#wandering-trader)                                                                                  |
| `<namespace>/compostables/*.json`            | Items a composter takes, and how likely each is to raise its level. [Compostables](03-blocks-and-items-2.md#compostables)                                                                                 |
| `<namespace>/grass_seeds/*.json`             | The seeds that breaking grass can drop. [Seeds from grass](03-blocks-and-items-2.md#seeds-from-grass)                                                                                                     |
| `<namespace>/advancements/*.json`            | Advancements. [What you can override](02-how-packs-work.md#what-you-can-override)                                                                                                                         |
| `<namespace>/functions/*.mcfunction`         | Function files. [What you can override](02-how-packs-work.md#what-you-can-override)                                                                                                                       |
| `<namespace>/tags/<kind>/*.json`             | Tags, the game's own format. [Materials, tabs, sounds, tags](03-blocks-and-items-2.md#materials-tabs-sounds-tags)                                                                                         |
| `<namespace>/registry_remap/*.json`          | Old names mapped to new ones. [Registry renames](02-how-packs-work.md#registry-renames)                                                                                                                   |

Under `assets/`:

| Path                                                                                            | What it holds                                                                                                         |
| ----------------------------------------------------------------------------------------------- | --------------------------------------------------------------------------------------------------------------------- |
| `<namespace>/models/`, `<namespace>/blockstates/`, `<namespace>/textures/`, `<namespace>/lang/` | The usual asset folders. [Models, blockstates and textures](03-blocks-and-items-1.md#models-blockstates-and-textures) |
| `<namespace>/langgates/<name>/`                                                                 | Lang entries loaded only while a condition holds. [Language gates](04-crafting-loot-and-trade.md#language-gates)      |
| `<namespace>/sounds.json`                                                                       | The sound index the game reads, beside the `sounds/` definitions under `data/`                                        |
| `<namespace>/texts/*.txt`                                                                       | Plain text files, used by the world intro. [World intro](08-game-modes.md#world-intro)                                |

**1.21.1** names the vanilla data folders in the singular: `loot_table/`, `recipe/`, `advancement/`, `function/`, `structure/`, `tags/item/`, `tags/block/`. A pack may use either spelling there; the plural names above are read as their singular twins, so one pack serves both builds.

## Reading the tables

*getting started*

Every file is standard JSON. A representative worldgen entry:

```json
{
  "blocks": [
    { "block": "minecraft:magenta_wool", "weight": 80 },
    { "block": "mypack:ruby_ore", "weight": 20 }
  ],
  "size": { "min": 4, "max": 12 },
  "attempts": 12,
  "maxTemperature": 0.5,
  "sparse": true,
  "replace": ["minecraft:stone", "minecraft:andesite"],
  "dimensions": ["minecraft:overworld", "minecraft:the_nether"]
}
```

The key tables in this document state whether a key is required, what it holds, and the default when omitted. Unrecognized values are logged and replaced with the default; they do not crash the game. Value types used throughout:

| When a table says                                   | You write                                                                                                                                                                        |
| --------------------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| int                                                 | `8`                                                                                                                                                                              |
| int, ticks                                          | `100` (20 ticks = 1 second)                                                                                                                                                      |
| int or range                                        | `8`, or `{ "min": 4, "max": 12 }` to roll between them                                                                                                                           |
| 0 to 15, 1 to 100 and such                          | an int inside those bounds                                                                                                                                                       |
| float                                               | `0.5`                                                                                                                                                                            |
| boolean                                             | `true` or `false`                                                                                                                                                                |
| string                                              | `"words in quotes"`                                                                                                                                                              |
| block name, item name                               | `"minecraft:stone"`. A block state is the name with `properties` beside it: `{ "block": "minecraft:oak_log", "properties": { "axis": "x" } }`                                    |
| `namespace:name`                                    | `"mypack:ruby_ore"`                                                                                                                                                              |
| biome name, sound name, tab name                    | the same quoted `namespace:name` form                                                                                                                                            |
| dimension id                                        | `"minecraft:overworld"`, `"minecraft:the_nether"`, `"minecraft:the_end"` or a pack's own `"mypack:verdant"`. The 1.12.2 numbers `0`, `-1` and `1` are still taken as those three |
| hex color                                           | six hex digits, `"A0C8FF"`, `#` optional                                                                                                                                         |
| texture path                                        | `"mypack:block/ruby_ore"`                                                                                                                                                        |
| list of ints                                        | `[4, 12]`                                                                                                                                                                        |
| list of block names                                 | `["minecraft:stone", "minecraft:andesite"]`                                                                                                                                      |
| list of biome names                                 | `["minecraft:windswept_hills", "mypack:ruby_hills"]`                                                                                                                             |
| list of biome types                                 | `["mountain", "forest"]`, the type words listed under [Value lists](11-reference.md#value-lists), each standing for a biome tag                                                  |
| list of mod ids or pack namespaces                  | `["quark", "mypack"]`                                                                                                                                                            |
| list of objects                                     | `[{ "potion": "minecraft:strength", "amplifier": 1 }]`, keys per that object's own table                                                                                         |
| object                                              | `{ "type": "cluster" }`, keys per its own table                                                                                                                                  |
| object of role to biome, of variant name to variant | keys are the first thing, values the second: `{ "ocean": "mypack:ruby_ocean" }`                                                                                                  |

Most definitions also accept `requires`, a list of mod ids or pack namespaces that must be present or the file is skipped.

## The one rule

*getting started*

Open the jar, find the file you want to change, and copy its path from `assets` or `data` onwards:

```
assets/minecraft/textures/block/iron_ore.png                 (in the Minecraft jar)
rdploader/assets/minecraft/textures/block/iron_ore.png       (your override)

data/minecraft/loot_tables/blocks/iron_ore.json              (in the Minecraft jar)
rdploader/data/minecraft/loot_tables/blocks/iron_ore.json    (your override)
```

The path after `assets` or `data` is always identical to the path inside the jar. Nothing is renamed or moved.

## Organizing packs

*getting started*

Loose files work under `rdploader/assets/<namespace>/` and `rdploader/data/<namespace>/`. Grouping works too, as a zip. A folder in `rdploader` is never a pack: it is skipped with a warning in the log, so zip a pack up before it goes there. When zipping, select the contents and zip those, not the folder holding them: a zip whose top level is one folder wrapping `assets` or `data` is skipped, and the log says so.

```
rdploader/assets/minecraft/textures/block/iron_ore.png
rdploader/MyTextures.zip
```

**Packs in the wrong folder.** At startup, before reading `rdploader`, RDPL looks through the game's `resourcepacks` folder and the `datapacks` folder of every world (on a dedicated server, the world `level-name` names) and moves every RDPL pack zip it finds into `rdploader`. A zip is an RDPL pack when it holds RDPL definition files, such as `data/<namespace>/blocks/` or, from a 1.12.2 pack, `assets/<namespace>/blocks/`. A plain resource or data pack stays where it is. A zip whose name `rdploader` already holds is left in place, and so is an RDPL pack in a folder; both get a warning. Every move is written to `logs/rdpl.log`. The game drops a moved pack from the resource pack list or the world's data packs on its own, and RDPL loads it from `rdploader` from then on.

**Priority.** When two packs contain the same file, prefix the names with `RDPL` and a number; higher numbers load later and win:

```
rdploader/RDPL0 BaseTextures.zip
rdploader/RDPL1 SeasonalTextures.zip
rdploader/RDPL9 ModFixes.zip
```

Case-insensitive; a space, dash or underscore after the number is optional; the prefix is hidden from the display name. An unprefixed pack loads first and loses to any numbered pack. Priority also orders worldgen entries, which matters when one pack lays down blocks another replaces.

**Inside one pack.** Namespaces load in alphabetical order; within a namespace, the version folder's files load first, then the rest of the pack's, then the files RDPL converts from a pack made for another game version, each by path. Two files never share a path, so most content cannot clash inside one pack. What is named inside the file can: teams and scoring objectives keep the first definition and log an error, while dice, decks, game rules, harvest rules, Blast Plaster settings and registry remaps keep the last. A game is named by its path alone, so the same path in two namespaces keeps the first.

**Disable a pack** by appending `.disabled` to its name.

**One zip for every version.** A zip may carry a `versions/<version>/` folder for each Minecraft version it serves: `versions/1.12.2/`, `versions/1.20.1/`, `versions/1.21.1/`, and on 26.x the exact version it runs, `versions/26.1.2/`, `versions/26.2/`, `versions/26.3/` or `versions/26.4.1/`. Each is laid out like the root of a pack for that version, `pack.mcmeta` included. A file under the running version's folder is read in place of the root file it stands for, at the path this version reads: on 1.20.1, a 1.12.2 root's `assets/mypack/blocks/ruby_ore.json` is replaced by `versions/1.20.1/data/mypack/blocks/ruby_ore.json`, and its `assets/mypack/textures/blocks/ruby_ore.png` by `versions/1.20.1/assets/mypack/textures/block/ruby_ore.png`; on 1.21.1 and 26.x the vanilla data folders take their singular names, so a root `recipes/` file is replaced by one under `recipe/`. The root is shared by every version, and another version's folder is never read. Once the running version's folder is there, whether the port wrote it or the pack's author did, the root is no longer converted: root files this version reads as they are, such as sounds, still load, and every root file written for another line that would have to be moved or rewritten is skipped, so what replaces it goes in the version folder. Put what every version reads alike at the root and only what differs into a version folder, and one zip loads on all four.

**Packs convert between versions.** Loading a pack written for a different line converts it the first time, the same way, writing what changed into its own `versions/<version>/` folder as above; this happens automatically at load — including the load a `/rdpl reload` or `/rdplserver reload` triggers — never through a command of its own. Every pair of versions converts both ways, so a 1.12.2, 1.20.1, 1.21.1 or 26.x pack loads on any of the others. A 26.3 pack loads on every line too, read through the 26.2 format on the older ones, and an older pack loads on 26.3. A 26.4.1 pack loads on every line as well, read through the 26.3 format on the older ones, and an older pack loads on 26.4.1. What one side has and the other cannot hold is dropped, and the log names each drop: going down from 26.3, among others, debug density functions, a pack's own aquifer exclusion and surface level, and commands 26.2 does not have; going up to 26.3, a spawn target's `depth` and `offset` and the noise router's ore vein keys; going down from 26.4.1, among others, the `saddle` test in an entity predicate, a trunk width and the dispense behavior component; going up to 26.4.1, a fluid's temperature and density size. [Keys that did not carry forward](11-reference.md#keys-that-did-not-carry-forward) lists them all.

A `pack.mcmeta` at the root of the zip is welcome but not needed: the mod presents every pack to the game under one entry of its own, with the pack format the game expects, so a pack never goes stale on a format number. Put a `pack.png` beside it to give the folder's entry an icon. Without one the entry shows the RDPL icon.

### Parenthesized folders

```
assets/mypack/blocks/(ores)/ruby_ore.json    registers mypack:ruby_ore
assets/mypack/textures/(ores)/ruby.png       is found as textures/ruby.png
```

A folder named in parentheses sorts files without changing their ids. It is left out of the id or lookup path, on any path below `assets/` or `data/` and above the namespace too.

| Case                            | What happens                                                                                                                                                                                              |
| ------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `(ores)`                        | Left out of the path                                                                                                                                                                                      |
| `(ores`, `a(b)`, `()`, `(a)(b)` | A normal folder that stays in the path, with one warning in the log; ids that do not allow parentheses drop the file                                                                                      |
| A file named `(ruby).json`      | Only folders count, so the name stays                                                                                                                                                                     |
| Two files that land on one path | An error is logged and the first is kept. Files sort by their written path, and `(` sorts before digits, letters, `_`, `-` and `.`, so `blocks/(ores)/x.json` beats `blocks/x.json` and `(a)` beats `(b)` |
| A pack with no `pack_format`    | Its format is read from its folder names, so keep the folders that show its format outside parentheses                                                                                                    |

## Resource packs: who wins

*getting started*

By default RDPL files sit above the resource packs a player selects, so a resource pack cannot override them. Add `O` or `N` after the `RDPL` prefix to decide per pack:

```
rdploader/RDPLO Branding        always wins; resource packs cannot touch it
rdploader/RDPLN BaseTextures    a resource pack can override it
rdploader/RDPL1O Seasonal       priority and override combined
```

Packs without a letter follow the `overrideResourcePacks` config option. `/rdpl list` marks the packs that override. The letter must end the prefix (followed by a space, dash, underscore, or nothing), so `RDPLOverhaul` is a pack named `Overhaul`, not an `O` flag.

The same tiers cover data packs. A pack marked `N` sits below the data packs a world carries in its own `datapacks` folder, and one marked `O` sits above them.

### The pack list

A file in `assets/<namespace>/packlist/` decides how the game's resource pack list treats any client resource pack, RDPL's own included. Without one the list behaves as it always has.

```json
{
  "defaultPacks": ["Faithful.zip"],
  "reloadFailures": 2,
  "packs": {
    "Faithful.zip": { "title": "Faithful", "description": "Shipped with this pack", "compatible": true, "position": "bottom" },
    "Branding.zip": { "hidden": true },
    "Core.zip": { "required": true, "fixedPosition": true, "position": "top" },
    "RDPL": { "title": "My Pack Content" }
  }
}
```

A pack is named by its id: the file name in `resourcepacks`, with or without `file/`, then `RDPL` and `RDPL (overriding)` for RDPL's own, and `vanilla` for the game's own. Packs merge in pack order, so a later pack wins per key and per id, and a later `defaultPacks` replaces an earlier one whole. Changes apply on the next game start.

| File key         | Type   | Default | What it does                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| ---------------- | ------ | ------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `defaultPacks`   | list   | empty   | Packs turned on the first time the game starts with nothing selected. RDPL remembers it has checked in `rdploader/config/packlist.seen`.                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `reloadFailures` | number | 0       | After this many failed resource reloads in one session, the selection becomes `defaultPacks` instead of nothing. 0 keeps the game's behavior. On 26.1.2 a pack whose core shader fails to compile crashes the client at startup, before any fallback can run; this is a vanilla bug that 26.2 fixed. Picking such a pack in the screen recovers on every version. If the packs kept after a failed reload also fail, the rules that keep packs on stop for that session, and the game ends at the title with no broken pack; the failed reloads repeat at each restart while the pack stays required. |
| `packs`          | object | empty   | Settings per pack id, below.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |

| Pack key        | Type              | Default | What it does                                                                                                                                                                                                         |
| --------------- | ----------------- | ------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `title`         | text or lang key  | -       | Replaces the name the list shows.                                                                                                                                                                                    |
| `description`   | text or lang key  | -       | Replaces the description the list shows.                                                                                                                                                                             |
| `compatible`    | true or false     | `false` | `true`: No incompatible warning, and the game never removes the pack from the selection for its format. `false`: The incompatible warning shows, and the game may remove the pack from the selection for its format. |
| `hidden`        | true or false     | `false` | `true`: The pack stays on and is not listed. This also makes it required. `false`: The pack is listed and can be turned on or off.                                                                                   |
| `required`      | true or false     | `false` | `true`: The pack is always on and cannot be turned off. `false`: The pack can be turned on or off.                                                                                                                   |
| `position`      | `top` or `bottom` | -       | Where the pack lands when it is turned on. With `fixedPosition`, where it stays.                                                                                                                                     |
| `fixedPosition` | true or false     | `false` | `true`: The pack cannot be moved or passed. This also makes it required, since the game saves no fixed pack. `false`: The pack can be moved and passed like any other.                                               |

RDPL's own packs and the game's own always stay on; `required: false` does not deactivate one. On 1.12.2 `vanilla` takes only `title`, `description` and `hidden`, since the game's own pack is not a listed choice there. Where RDPL's own packs sit is decided by the `N` and `O` tiers alone, so `position` on `RDPL` or `RDPL (overriding)` does nothing and is logged as an error.

---

[Contents](../../HOWTO.md#english) · [← Previous](00-resource-data-pack-loader.md) · [Next →](02-how-packs-work.md)
