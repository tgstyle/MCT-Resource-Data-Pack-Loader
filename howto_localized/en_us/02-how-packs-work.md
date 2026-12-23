[Contents](../../HOWTO.md#english) · [← Previous](01-getting-started.md) · [Next →](03-blocks-and-items-1.md)

# How packs work

## How definitions work

*how packs work*

Alongside the folders that override files, there are folders that describe new things. A definition file groups one or more things of a kind under `variants`, and each key inside `variants` is a registry name: `data/mypack/blocks/ore.json` holding a variant called `ruby_ore` registers `mypack:ruby_ore`. The file's own name is a grouping and nothing more; one file can hold one block or a dozen that share their settings.

Registration happens at the lowest priority the loader offers, so if a real mod registers the same name, the mod wins and your file is ignored. Nothing here can replace a mod.

When two packs define the same id, the last pack in load order wins and the log says which one it replaced. Team and scoring objective names are the exception: the first one is kept and the log reports the later one as an error.

**Where the line is.** Anything needing a block entity of its own, a screen, an inventory or per-tick logic of its own needs a real mod, with one exception: the [container](03-blocks-and-items-1.md#containers) type, which carries an inventory and a screen of its own. Everything short of that is fair game.

### Your namespace is your mod

*how definitions work*

The namespace you choose is, for every practical purpose, a mod id. Nothing is loaded as a mod and it never appears in the mod list, but everything that reads a mod id reads yours:

- Registry names are `mypack:ruby_ore`, exactly as a mod's would be, and they are written into every saved world that contains them.
- The ore, biome and recipe whitelists in a [world template's](06-the-world-1.md#world-templates) `settings` match it, so `"oreWhitelist": ["mypack"]` keeps your ore and blocks everyone else's.
- `/rdpl which`, `/rdplserver oregen` and the reports all group by it.
- JEI, tags and other mods' lookups see it the same way.

So pick one name at the start and never change it. Renaming a namespace orphans everything already placed in a world, the same as a mod changing its id, that is what `registry_remap` exists to repair.

This works both ways: `requires` accepts a pack namespace as readily as an installed mod id, so one pack can depend on another and be skipped when it isn't installed.

A mod or a pack named in `requires` that is not installed skips the definition: one line goes to `logs/rdpl.log` naming what was missing, and the game carries on. If a block you expected is not in the creative tab, that log line is the first place to look.

`requires` takes bare ids only. There is no version range syntax, so it can say a mod must be present but not which version.

The mod's own id, `resourcedatapackloader`, is reserved. Defining content under it is ignored and logged, because it would claim ownership of things this mod registers. Overriding this mod's own assets is still fine, only registering content there is not.

Every table below follows the conventions in [Reading the tables](01-getting-started.md#reading-the-tables).

Most definitions also accept `requires`, a list of mod ids or pack namespaces that must be present or the file is skipped.

### Pack options

*how definitions work*

Every key an option file accepts:

```json
{
  "hide": false,
  "enableTestingContent": true,
  "enableLoserBlocks": {
    "default": false,
    "hide": true,
    "description": "Registers the loser blocks"
  },
  "stages": {
    "provider": "tags"
  }
}
```

| Key                       | Required | Value                 | Default                      | What it does                                                                                                                                                                                          |
| ------------------------- | -------- | --------------------- | ---------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| an option name            | yes      | boolean, or an object |                              | `true` or `false` is the option's default: `true` starts it enabled, `false` starts it disabled. An object carries the three keys below                                                               |
| `hide` at the top level   | no       | boolean               | `false`                      | `true` keeps this pack's options out of the options screen and out of the generated file entirely, while they still gate content at their defaults. `false` shows them on the options screen as usual |
| `default`                 | yes      | boolean               |                              | The option's value until the user changes it: `true` starts it enabled, `false` starts it disabled. An object without a boolean `default` is ignored, with a warning                                  |
| `hide` inside an option   | no       | boolean               | `false`                      | `true` hides that one option, so it cannot be flipped and stays at its default. `false` shows it on the options screen, where it can be flipped                                                       |
| `description`             | no       | string                | none                         | Shown under the option's name in the options screen                                                                                                                                                   |
| `stages` at the top level | no       | object                | `{"provider": "gamestages"}` | Not an option: it picks where stages live. `provider` is `gamestages` or `tags`; see the paragraph below                                                                                              |

A pack can carry a `config` folder beside its `assets` and `data`, holding JSON files of true/false options with their defaults:

    PackA.zip/config/options.json
    { "enableTestingContent": true, "enableLoserBlocks": false }

A file with `"hide": true` at the top level keeps that pack's options out of the options screen and the generated file entirely, while the options still gate content at their defaults. Two things want that: content that is not ready to ship, and template packs, where the options are machinery holding the definitions together rather than a choice anyone should be making. Remove the key to publish them. The same works per option: `"hide": true` inside an option's object hides just that one, so a finished pack can carry a switch for unfinished content, or a template gate, without either showing up:

    { "enablePackB": { "default": false, "hide": true } }

Since a hidden option cannot be flipped, one hidden with its default true is effectively forced to `true`, for content that must stay wired through the option machinery but is not a choice.

An option can also be an object carrying a description, shown under its name in the options screen:

    { "enableTestingContent": { "default": true, "description": "Registers the test blocks and items" } }

The top-level `stages` object is not read as an option. It decides what the stages are that `hasStage`, `addStage`, `removeStage` and the stage conditions work with. `gamestages`, the default, makes them GameStages stages when GameStages is installed, so GameStages' own commands and other mods' stage checks see them too. `tags`, or a game without GameStages, makes them tags on the player. The first pack that sets `provider` decides: a later pack that names a different one is logged and ignored, and so is an unknown value. The root pack is not read for it.

On launch the pack's option files become one real config file the user owns, named after the pack, `rdploader/config/PackA.json`, created with the pack's defaults and merged on pack updates so new options arrive without touching what the user already set. Changes apply on the next game start, except that an option only [language gates](04-crafting-loot-and-trade.md#language-gates) read applies when you press Done, and the Pack Options button on the world selection and create world screens is where a player flips them. Options belong to named packs only, that is zips, since the generated file is named after the pack; loose files under `rdploader/assets` and `rdploader/data` have no pack name and carry no options, so zip loose content into a named pack if it needs a switch.

If one of these files is not valid JSON, it is rewritten with the pack's defaults and your old file is kept beside it as `<pack>.json.bak`, and the log says so.

Any definition's `requires` list can then name an option with a `config:` entry: `"requires": ["config:enableTestingContent"]` registers that content only while the option is true, exactly as a missing mod would skip it. A bare name checks every pack's file and every pack defining it must agree; `"config:PackA:enableTestingContent"` names one pack. An option no pack defines counts as false and is warned about once.

An option that gates something a world was made with is remembered by that world, recorded again every time the world saves. Change it and open the world again, and when the change leaves content the world holds unregistered, the world is backed up first, to the game's own `backups` folder, exactly as the Edit World screen does; if that backup fails, the world is not opened. The first player into the overworld is told which options changed, and that the copy was made when one was.

A `file:` entry gates on a file or folder existing under the game folder, for coupling content to something outside RDPL's own packs, such as another mod's resource pack: `"requires": ["file:config/StarMaker/resources/0_jackspace2_celestialpack.zip"]` registers the content only while that exact file is installed. The path is relative to the game folder, always with forward slashes, and may not contain `..`.

### Inheriting definitions

*how definitions work*

A block or item definition can start from another in the same kind with `"inherits"`, naming any variant's registry name, then override whatever differs:

    { "inherits": "mypack:ruby_ore",
      "variants": { "sapphire_ore": { "hardness": 4.0 } } }

The child copies every stat of the parent's file and the named variant, file order never matters, chains resolve parent-first, and a circle or a missing parent is logged and leaves the child as written. Fields the child writes replace the inherited value; nested variant properties override one by one, but lists such as `requires` replace whole, so write the full list wanted. Blocks inherit only from blocks and items only from items.

A dimension or biome file can inherit too, naming another file of the same kind as `namespace:path`, or as a plain path for a file in its own namespace. Dimensions inherit only from dimensions and biomes only from biomes:

    { "inherits": "mypack:ruby_overworld",
      "sky": { "fogColor": "112233" } }

The child keeps everything the parent's file wrote and overrides only what it writes itself. A single value or a list replaces the inherited one whole, while an object at the top level, such as `sky`, `terrain` or `weather`, merges one level down: the keys the child writes win, the keys it leaves out stay from the parent, and anything nested deeper is replaced whole. `requires` is inherited like any other list, so a child of a gated template writes `"requires": []`. Chains, circles and a missing parent are handled as for blocks, and the parent is the copy of that file from the pack that wins the file name. A vanilla dimension or biome that has no file of yours cannot be a parent; a biome takes vanilla settings from `baseBiome` instead.

### Block and item templates

*how definitions work*

A parent can be a pure template that never enters the game, since inheritance reads the definition files themselves, not what registered. Gate the template behind a hidden option forced to `false`, and it registers nothing while its stats stay inheritable:

`config/options.json`

```json
{
  "templates": { "default": false, "hide": true, "description": "Never on, parents only" }
}
```

`data/jacksmod/blocks/ore_template.json`

```json
{
  "type": "ore",
  "material": "rock",
  "soundType": "stone",
  "harvestTool": "pickaxe",
  "harvestToolLevel": 2,
  "creativeTab": "jacksmod:tab",
  "expDrop": { "min": 2, "max": 5 },
  "requires": ["config:templates"],
  "variants": {
    "ore_template": { "hardness": 3.0, "resistance": 5.0 }
  }
}
```

`data/jacksmod/blocks/jacks_ore.json`

```json
{
  "inherits": "jacksmod:ore_template",
  "requires": [],
  "variants": {
    "jacks_ore": { "hardness": 4.0 }
  }
}
```

The template never registers, while `jacks_ore` registers with the template's material, sound, tool, tab, exp drops and resistance, overriding only hardness. The child must write its own `requires`, here cleared to an empty list, because it inherits the parent's otherwise and would vanish with it.

A dimension or biome parent can be a template in the same way, gated behind the same option forced to `false`.

## What you can override

*how packs work*

- **Anything in a mod's assets folder**, textures, models, blockstates, language files, sounds, fonts, splash texts, guide books, manuals
- **Advancements, loot tables, tags and functions**, server side, so they work on dedicated servers too
- **Recipes**, replace a mod's recipe or add your own
- **Structure templates**, the `.nbt` files mods use for generated buildings, under `<namespace>/structures/`
- **Registry renames**, keep old worlds working when a mod renames a block or item
- **Recipe removals**, delete a crafting recipe by name, namespace or output
- **Recipe swaps**, put one item in place of another in every crafting and cooking recipe that uses it, see [Recipe swaps](04-crafting-loot-and-trade.md#recipe-swaps)
- **Disabled blocks and items**, take any block or item out of play, see [Disabled blocks and items](04-crafting-loot-and-trade.md#disabled-blocks-and-items)
- **Loot injections**, add a pool to a loot table instead of replacing the whole thing
- **Loot removals**, take an entry or an item out of a loot table, or empty it, without replacing the table
- **Block drops**, add to or replace what any block drops when it is broken, experience included
- **Player loot**, roll a loot table when a player dies, on top of what they were carrying or instead of it
- **Soulbound items**, keep marked items through death and respawn
- **Properties of existing blocks, items and potions**, hardness, light, stack sizes, food on anything, a potion's effects, see [Property overrides](03-blocks-and-items-2.md#property-overrides)
- **Existing mobs**, attributes, tasks, brains, sounds, flags and spawns of a mob the game or a mod already has, see [Changing an existing mob](05-creatures-and-hazards.md#changing-an-existing-mob)
- **Furnace recipes, fuel burn times, creative tabs and sound events**

What a block drops is its loot table on this version: to change what stone drops, ship `data/minecraft/loot_tables/blocks/stone.json`, and to add to it without replacing it, a loot injection or a [block drops](04-crafting-loot-and-trade.md#block-drops) rule, which can also give experience.

RDPL is good for replacing one or two recipes, and recipes for your own content should be added in the pack alongside it. For full recipe control across a modpack, KubeJS and CraftTweaker are the better options, and a file here still replaces the original completely, so to change one ingredient or drop one loot entry, use those.

## Server-side packs

*how packs work*

A pack can live on the server alone, with players on plain vanilla clients, under one constraint: **nothing in it may register anything**. The mod accepts any remote; the pack decides. A vanilla client plays with the registries it shipped with, so a pack that adds to them must be on both sides.

| Server alone is enough                                                                                                                                                                                                                                                         | Needs the pack on the client too                                                                                                            |
| ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ | ------------------------------------------------------------------------------------------------------------------------------------------- |
| `worldgen`, `worldtemplates`, `gamerules`, `structures`, `structuremaps`, `citymaps`, `villages`, `for_each` (its asset-only generators, and any it writes `items`, `blocks` or `entities` with, need the client too), `pathintersects`, `caveregions`, `biomes`, `dimensions` | `blocks`, `items`, `fluids`, `materials`, `containers`                                                                                      |
| `recipes`, `recipe_removals`, `recipe_swaps`, `craft_rules`, `furnace`, `fuels`, `brewing`, `anvils`, `affixes`, `gems`, `enchanting`, `tags`, `disabled`                                                                                                                      | `potions`, `potion_types`, `enchantments`, `sounds`, `tabs`, `exposures`, `tooltips`                                                        |
| `loot_tables`, `loot_injections`, `loot_removals`, `mob_drops`, `player_loot`, `soulbound`, `advancements`, `functions`, `veins`, `weights`, `spawn_swaps`                                                                                                                     | `entities`, `villagers`, `portalframes`, `curioslots`                                                                                       |
| `gates`, `cards`, `trades`, `registry_remap`, `teams`, `scoring`, `ranks`, `starting_items`, `raids`, `hardness`, `blastplaster`                                                                                                                                               | `models`, `blockstates`, `textures`, `lang`, `worldintro`, `overrides`, `entity_overrides` (client folders: with no client, leave them out) |
| the whole control layer, settings, and pregeneration                                                                                                                                                                                                                           |                                                                                                                                             |

The right-hand column is a hard stop: blocks, items, entity types, sounds and potion effects a vanilla client does not have cannot be described to it, and a dimension's own portal is one of the pack's blocks; exposures load only alongside that content. The left-hand column works because everything there either runs entirely server-side, reaches the client as data pack entries vanilla already reads (biomes, cave regions, dimension types), or reaches it through packets vanilla already speaks (server-filled crafting result slot, ordinary advancement packets, status-message gate refusals, and a pregeneration hold made of vanilla game mode/title/teleport packets).

Kept on the server, drawn only by the mod's own client: a boss bar's `background`, `heartColors` in a hearts file, an anvil file's `tooExpensive`, an enchanting file's `enchantCosts` and `lapisCosts`, the names of affixes and gem sockets, the soulbound tooltip, a recipe lock's `tooltip`, a craft rule's `hideInViewer`, `hide` and `tooltip`, an override's `rarity`, a dimension's `sky` keys other than the ones set once when the world loads, its `ambience` and its weather `rain` and `wind`, and every `sky` and `ambience` change an environment makes, a season's tints included. With `vanillaClients` set to `true`, each one a pack sets is named in the log, and the rest of its file still applies. The soulbound tooltip is not logged, since every soulbound file has one.

Setup:

1. Set `vanillaClients` to `true` in the config (`content` category, needs a restart). It enforces the right-hand column: those folders are skipped at load and each skipped file is named in the log, so a slipped block file becomes a log line instead of a refused connection.
2. Keep definitions out of the right-hand folders anyway; skipped files are dead weight. Where the pack references items (a gate's `hold`, `killedDrops`, recipe outputs, trades), name only items vanilla or the server's other both-sided mods provide. A biome that names the pack's own ground blocks keeps the base biome's ground, and a dimension opened by its own portal needs that portal block, so send players there by command.
3. Entity variants are entity types of their own on this version, so they belong to the right-hand column: with `vanillaClients` set to `true` they are skipped, their spawns with them, and the log names them.
4. Install on the server as usual, with Blast Plaster, which the mod requires and which registers nothing either. Nothing goes on players' machines; `/rdpl` will not exist for them.
5. Test with one clean vanilla client join of the same version. Failures are loud: the connection is refused at the door, not quietly broken later.
6. Three accepted cosmetic gaps: server-added recipes craft but do not appear in the recipe book; the hold while land is made is a plain spectator hold with the progress on the action bar, without the fog and the logo the mod's own client draws; and a villager's dialog arrives as chat lines, with each reply as a numbered line to click, which runs `/rdplserver talk <number>`.

## Registry renames

*how packs work*

`<namespace>/registry_remap/*.json`

The file name is yours to choose, only the folder is read, and several files stack.

When a mod renames one of its blocks or items, worlds saved before the rename lose them. Drop a file here to map the old name to the new one:

```json
{
  "registry": "minecraft:item",
  "mapping": { "oldmod:old_name": "newmod:new_name" }
}
```

| Key        | Required | Value                          | Default | What it does                                                                                                                                                                                                                                                                                                |
| ---------- | -------- | ------------------------------ | ------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `registry` | yes      | registry name                  | none    | The registry the names belong to. The 1.12.2 names `minecraft:blocks`, `minecraft:items`, `minecraft:biomes`, `minecraft:enchantments`, `minecraft:potions`, `minecraft:potiontypes`, `minecraft:soundevents`, `minecraft:entities` and `minecraft:villagerprofessions` are read as their modern registries |
| `mapping`  | yes      | object of old name to new name | none    | Each old name and the name it now has                                                                                                                                                                                                                                                                       |

The registry is the one the entry belongs to, named as the game names it: `minecraft:item`, `minecraft:block`, `minecraft:entity_type` and so on. Renames chain, so mapping A to B and later B to C sends A straight to C.

## Mod API

*how packs work*

A mod can ship RDPL content inside its own jar, so it needs no separate pack. Put a folder named `rdploader` at the root of the jar and lay it out exactly like a pack:

```
thatmod.jar
  META-INF/mods.toml                (1.21.1: META-INF/neoforge.mods.toml)
  rdploader/data/thatmod/blocks/ruby_ore.json
  rdploader/assets/thatmod/textures/block/ruby_ore.png
```

What a mod ships is a default, not an override. It loads below every pack in the pack folder, so anything a pack author writes wins over it, and a mod may only supply files under a namespace it declares in its own mods file. Files under any other namespace are ignored with a warning, and so is a nested `rdploader` folder inside a namespace, so a mod cannot quietly redefine another mod's content or a pack author's.

Every mod that ships one gets an entry in `rdploader/config/mods.json` the first time it is seen:

```json
{
  "thatmod": {
    "enabled": true,
    "priority": -1
  }
}
```

| Field      | Values            | Default | What it does                                                                                                                                                     |
| ---------- | ----------------- | ------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `enabled`  | `true` or `false` | `true`  | `true`: that mod's content is on. `false`: it is turned off, the way `.disabled` turns off a pack                                                                |
| `priority` | `-1` or a number  | `-1`    | `-1` holds the mod under every pack; any other number puts it in the ordinary [priority](01-getting-started.md#organizing-packs) order beside the numbered packs |

A mod pack never joins the resource pack override tier whatever `overrideResourcePacks` says, since only a pack author can ask for that with the `O` letter. The log marks mod packs and lists packs lowest first, so nothing loads unseen.

## Packs written for 1.12.2

*how packs work*

A pack made for the 1.12.2 line loads as it is. The loader recognizes one by its `pack.mcmeta` format, by definition folders under `assets/` with no `data/` beside them, or by a `.lang` file, and carries it forward. A zip is converted once, inside itself: every file this version reads differently is written into the zip's `versions/1.20.1/` folder (1.21.1: `versions/1.21.1/`) with everything below already done, and the 1.12.2 files at the root stay as they were, so the same zip still loads on 1.12.2, as [one zip for every version](01-getting-started.md#organizing-packs) describes. The port marks the folder it writes with a `port.stamp` file holding RDPL's version. A zip that already has this version's folder is read through it; when its `port.stamp` names another version of RDPL, the port writes the folder anew, replacing every file in it and naming each one in the log, and a folder with no `port.stamp`, such as one the pack's author wrote, is never converted again. The root's 1.12.2 files the port replaced, such as definitions under `assets/`, `.lang` files, 1.12.2 blockstates and models, and textures under `textures/blocks/` and `textures/items/`, are not read on this version; only root files the port passes through unchanged, such as sounds, still are. The zip is written to a temporary file first and replaces the original only once it is complete. Loose files under `rdploader/assets` are not rewritten; they are read through the same port every time the folder is scanned. The files a generator builds for such a pack are converted like the pack's own files, and one that has no form on this version, such as an ore dictionary file, is dropped with a warning.

- Definition folders move from `assets/<namespace>/` to `data/<namespace>/`, and the vanilla data folders with them: recipes, loot tables, loot injections, advancements, functions and structures.
- `textures/blocks/` and `textures/items/` are served as `textures/block/` and `textures/item/`, in models, in pixel maps and in the files themselves. An item model at `models/item/<file>/<variant>.json` is served as `models/item/<variant>.json`.
- Every id with metadata, `minecraft:wool:14` or `minecraft:dye:4`, is run through the game's own data fixers, the same code that upgrades a 1.12.2 world, so it comes out as the block or item it became: `minecraft:red_wool`, `minecraft:lapis_lazuli`. A block state that survived the flattening as a property, `minecraft:log:1` to `minecraft:oak_log` with `axis=y`, comes out as a `properties` object. The pack's own ids resolve through its own definitions: `mypack:materials:5` becomes the variant whose `meta` was 5, and `mypack:ruby_ore` the file's first variant, since each variant is a block of its own here. Entity and biome names are fixed the same way, and dimension numbers become ids.
- `variants` keep their keys; `meta` is dropped and `oreDict` becomes `tags` through the ore dictionary's mapping onto the convention tags. An `oredict/*.json` file becomes one item tag file per name it adds to or removes from: a `-name` removal lands in the tag's `remove` list, and removing `*` replaces the tag. A bare `creativeTab` takes the pack's namespace, and a 1.12.2 vanilla tab label such as `misc` becomes the nearest vanilla tab.
- A `.lang` file is served as the `.json` the game reads, with `tile.mypack:file.variant.name` as `block.mypack.variant`, `item.` the same way, `itemGroup.x` as `itemGroup.mypack.x`, `fluid.x` as both fluid keys, and everything else as written.
- A `.lang` file in a `langgates/<name>/` folder is served the same way, so a language gate written for 1.12.2 needs no change.
- A 1.12.2 blockstate is not served at all. Its textures are read instead and served under the names the generator looks for, `textures/block/<variant>.png` with `_top` and `_bottom` where the blockstate had `end`, `top` or `bottom`, so the blockstate and the models are generated for each variant as they would be for a pack written here.
- Recipes lose their `data` and gain flattened ids, `forge:ore_shaped` becomes `minecraft:crafting_shaped` with `ore` ingredients as `tag`, loot tables lose `set_data` the same way, and an advancement's `item` with `data` becomes `items`. An advancement's `background` moves from `textures/blocks/` to `textures/block/`.
- A recipe's 1.12.2 Forge vocabulary is carried too: a `forge:ore_dict` or `minecraft:item` ingredient type is dropped, a `minecraft:item_nbt` ingredient becomes `forge:nbt` (1.21.1: `neoforge:components`) with its nbt run through the data fixers, `minecraft:item_exists` becomes `forge:item_exists` (1.21.1: every condition takes its `neoforge` name, under `neoforge:conditions`), an item without a namespace takes the recipe's, and `data` 32767 becomes a list of every variant. A `#CONSTANT` from a mod's `_constants.json` cannot come along, and the log names it. Wherever a list names items, `name:*` becomes every variant the item had, and a single value takes the first; that reaches `recipe_removals` outputs and `furnace` removals, which are carried as items too. An anvil's `item` or `with` written as `name:*` becomes a list of every variant, and any of them answers.
- Loot tables renamed since 1.12.2 are renamed wherever a pack names one: a `loot_injections` target, a `loot_removals` target and its item ids, a `player_loot` table and a `loot_table` entry (1.21.1: its `value`), so `minecraft:entities/zombie_pigman` becomes `minecraft:entities/zombified_piglin`. `killed_by_player` with `inverse` becomes an `inverted` condition, `entity_properties` with `on_fire` becomes a `flags` predicate, and `set_attributes` names such as `generic.maxHealth` become `generic.max_health` (1.21.1: the operation takes its new name, and the modifier's `name` becomes its `id`).
- An override of a 1.12.2 block the flattening split, such as `overrides/minecraft/wool.json`, is read as an override of every block it became, all sixteen wools, since 1.12.2 changed every variant at once.
- A game rules file's `gameLoopFunction` becomes the `#minecraft:tick` function tag, written as `data/minecraft/tags/functions/tick.json`, since the game rule is gone. The pack's own dimension numbers are read through its `dimensions` files, so `"id": 7` in `dimensions/verdant.json` makes 7 `mypack:verdant` wherever the pack names it. Both sides of a `villageBlocks` pair are fixed, the chance kept, and a `registry_remap` file may keep 1.12.2's plural `minecraft:blocks` and `minecraft:items`.
- A world template that turns off every structure 1.12.2 had in a dimension turns off the structures only this version has there too: `ancient_cities`, `buried_treasures`, `ocean_ruins`, `pillager_outposts`, `ruined_portals`, `shipwrecks` and `trail_ruins` in the overworld and `nether_fossils` in the Nether. Leave one of the 1.12.2 names on and they are left alone. The generator control keys, `blockWorldGenerators` and its companions, are left out of a converted template with one line in the log, since nothing here reads them. A flat template's `generatorOptions` layers have their block names fixed the same way, so `minecraft:grass` becomes `minecraft:grass_block`.
- Functions are rewritten line by line into this version's command syntax. Ids with data values go through the same data fixers, so `give @p minecraft:wool 1 14` becomes `give @p minecraft:red_wool 1` and `give @p mypack:materials 1 5` gives the variant whose `meta` was 5, and item, entity and block nbt is fixed as a world's would be (1.21.1: an item's nbt becomes its components). `testforblock`, `testfor` and `scoreboard players test` become `execute if`, `execute <entity> <x> <y> <z> [detect ...]` becomes `execute as ... at @s [positioned ...] [if block ...] run`, `effect` takes `give` and `clear`, `blockdata`, `entitydata` and `replaceitem` become `data merge` and `item replace`, and `scoreboard teams` and `scoreboard players tag` become `team` and `tag`. Selectors trade `score_X_min` and `score_X` for `scores`, `r` and `rm` for `distance`, `l` and `lm` for `level`, `m` for `gamemode`, `c` for `limit` and `sort`, and `rx` and `ry` for `x_rotation` and `y_rotation`. Enchantment and effect numbers, particle and sound names, game mode and difficulty numbers, a `weather` duration in seconds and a relative `tp` of another entity are carried too. A line the port cannot carry is turned into a comment (a `# ` in front of the line) and the log names the file, the line and why; the function still loads, without that line, until it is restored by hand. `block_drops` is carried as it is, its `meta` folded into the block name or its `properties`.
- A 1.12.2 flat world's floor sat at y 0, and this version lays a flat world from its bottom at y -64, so the port moves heights down with it. Where a world template's `worldType` is `flat` or `superflat`, its `worldSpawn` and `resetSendsTo` move down 64 (to its `worldMinHeight` when it names one), and so do a team's `spawn`, `standIn` `at` and `spawnBox` heights and a score file's `opens.lobby` when every world template the pack ships is flat. A pack dimension with `flat` terrain moves its `groundLevel`, and any position that names that dimension, the same way (by its `minHeight` when it has one). Functions do not say where they run, so when the pack's overworld is flat every absolute y in its functions moves down 64, a selector's `y` included, and the log says so once; `~` and `^` heights are left alone. A world on normal terrain keeps every coordinate, since its surface stays at sea level.
- A derived item names fields and methods in Mojang names on this version, so `toolMaterial` becomes `tier`, `efficiency` becomes `speed`, `hasEffect` becomes `isFoil` and `getItemStackDisplayName` becomes `getName`. See [Derived items](03-blocks-and-items-1.md#derived-items).
- `soulbound` files: `items` takes the bare id on this version, since the `:meta` and `:*` forms exist on 1.12.2 only. The `nbt` key reads the stack's own root tag, which is its custom data on 1.21 and up.

The log carries one summary line per ported pack and a line for each file it moved, left out or could not carry, and every key this version no longer reads is still named by the parser that meets it. The port is a best effort, not a finished pack: read those lines and finish by hand what they name, starting with any command line it turned into a comment and any texture it could not find a name for. Make those fixes at the pack root or in a separate zip, never in the `versions/` folder the port wrote: another version of RDPL writes that folder anew.

---

[Contents](../../HOWTO.md#english) · [← Previous](01-getting-started.md) · [Next →](03-blocks-and-items-1.md)
