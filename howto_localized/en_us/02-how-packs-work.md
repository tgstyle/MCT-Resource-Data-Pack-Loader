[Contents](../../HOWTO.md#english) · [← Previous](01-getting-started.md) · [Next →](03-blocks-and-items-1.md)

# How packs work

## How definitions work

*how packs work*

A pack's folders do two things: some describe new things, and the rest replace files the game or a mod already has, covered in [What you can override](#what-you-can-override). For the first kind, the path is the identity: a file at `assets/mypack/blocks/ruby_ore.json` registers a block called `mypack:ruby_ore`.

Registration happens at the lowest priority Forge offers, so if a real mod registers the same name, the mod wins and your file is ignored. Nothing here can replace a mod.

When two packs define the same id, the last pack in load order wins and the log says which one it replaced. Team and scoring objective names are the exception: the first one is kept and the log reports the later one as an error.

**Where the line is.** Anything needing a tile entity, a GUI, an inventory or per-tick logic of its own needs a real mod. Everything short of that is fair game.

### Your namespace is your mod

*how definitions work*

The namespace you choose is, for every practical purpose, a mod id. Nothing is loaded as a mod and it never appears in the mod list, but everything that reads a mod id reads yours:

- Registry names are `mypack:ruby_ore`, exactly as a mod's would be, and they are written into every saved world that contains them.
- The ore, biome, generator and recipe whitelists in a [world template's](06-the-world-1.md#world-templates) `settings` match it, so `"oreWhitelist": ["mypack"]` keeps your ore and blocks everyone else's.
- `/rdpl which`, `/rdplserver oregen` and the reports all group by it.
- JEI, the ore dictionary and other mods' lookups see it the same way.

So pick one name at the start and never change it. Renaming a namespace orphans everything already placed in a world, the same as a mod changing its id, that is what `registry_remap` exists to repair.

This works both ways: `requires` accepts a pack namespace as readily as an installed mod id, so one pack can depend on another and be skipped when it isn't installed.

**A missing mod stops the game, the way a mod's own dependency does.** Every mod id named by a `requires` anywhere in your packs is handed to Forge as a dependency of this mod, before anything loads. If one isn't installed you get the standard Missing Mods screen naming what is needed, on a client or a dedicated server, and nothing generates or registers in the meantime.

A missing *pack* is different. Pack namespaces are not mods, so they never reach that check, the definition is skipped, one line goes to `logs/rdpl.log` naming what was missing, and the game carries on. If a block you expected is not in the creative tab, that log line is the first place to look.

`requires` takes bare ids only. There is no version range syntax, so it can say a mod must be present but not which version.

The mod's own two ids, `resourcedatapackloader` and `resourcedatapackloader_mixin`, are reserved. Defining content under them is ignored and logged, because it would claim ownership of things this mod registers. Overriding this mod's own assets is still fine, only registering content there is not.

Every table below follows the conventions in [Reading the tables](01-getting-started.md#reading-the-tables).

Most definitions also accept `requires`, a list of mod ids or pack namespaces that must be present or the file is skipped.

### Pack options

*how definitions work*

A pack can carry a `config` folder beside its `assets`, holding JSON files of true/false options with their defaults:

    PackA.zip/config/options.json
    { "enableTestingContent": true, "enableLoserBlocks": false }

A file with `"hide": true` at the top level keeps that pack's options out of the options screen and the generated file entirely, while the options still gate content at their defaults. Two things want that: content that is not ready to ship, and template packs, where the options are machinery holding the definitions together rather than a choice anyone should be making. Remove the key to publish them. The same works per option: `"hide": true` inside an option's object hides just that one, so a finished pack can carry a switch for unfinished content, or a template gate, without either showing up:

    { "enablePackB": { "default": false, "hide": true } }

Since a hidden option cannot be flipped, one hidden with its default true is effectively forced to `true`, for content that must stay wired through the option machinery but is not a choice.

An option can also be an object carrying a description, shown under its name in the options screen:

    { "enableTestingContent": { "default": true, "description": "Registers the test blocks and items" } }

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

| Key                       | Required | Value                 | Default                      | What it does                                                                                                                                                                                                                               |
| ------------------------- | -------- | --------------------- | ---------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| an option name            | yes      | boolean, or an object |                              | `true`: the option starts `true` and its content is in from the start. `false`: it starts `false` and its content stays out until the user flips it. An object carries the three keys below                                                |
| `hide` at the top level   | no       | boolean               | `false`                      | `true`: keeps this pack's options out of the options screen and out of the generated file entirely, while they still gate content at their defaults. `false`: the options show on the options screen and are written to the generated file |
| `default`                 | yes      | boolean               |                              | The option's value until the user changes it. An object without a boolean `default` is ignored, with a warning                                                                                                                             |
| `hide` inside an option   | no       | boolean               | `false`                      | `true`: hides that one option, so it cannot be flipped and stays at its default. `false` shows it on the options screen, where it can be flipped                                                                                           |
| `description`             | no       | string                | none                         | Shown under the option's name in the options screen                                                                                                                                                                                        |
| `stages` at the top level | no       | object                | `{"provider": "gamestages"}` | Not an option: it picks where stages live. `provider` is `gamestages` or `tags`; see the paragraph below                                                                                                                                   |

The top-level `stages` object is not read as an option. It decides what the stages are that `hasStage`, `addStage`, `removeStage` and the stage conditions work with. `gamestages`, the default, makes them GameStages stages when GameStages is installed, so GameStages' own commands and other mods' stage checks see them too. `tags`, or a game without GameStages, makes them tags on the player. The first pack that sets `provider` decides: a later pack that names a different one is logged and ignored, and so is an unknown value. The root pack is not read for it.

On launch the pack's option files become one real config file the user owns, named after the pack, `rdploader/config/PackA.json`, created with the pack's defaults and merged on pack updates so new options arrive without touching what the user already set. Changes apply on the next game start, except for an option that only a [language gate](04-crafting-loot-and-trade.md#language-gates) reads, which applies as soon as you press Done. Options belong to named packs only, that is zips, since the generated file is named after the pack; loose files under `rdploader/assets` have no pack name and carry no options, so zip loose content into a named pack if it needs a switch.

If one of these files is not valid JSON, it is rewritten with the pack's defaults and your old file is kept beside it as `<pack>.json.bak`, and the log says so. The mod's own config file is backed up too before keys the mod no longer has are removed from it: the first copy ends in `.bak`, and later ones carry a date and time in the name so the first is not overwritten.

Any definition's `requires` list can then name an option with a `config:` entry: `"requires": ["config:enableTestingContent"]` registers that content only while the option is true, exactly as a missing mod would skip it. A bare name checks every pack's file and every pack defining it must agree; `"config:PackA:enableTestingContent"` names one pack. An option no pack defines counts as false and is warned about once.

A `file:` entry gates on a file or folder existing under the game folder, for coupling content to something outside RDPL's own packs, such as another mod's resource pack: `"requires": ["file:config/StarMaker/resources/0_jackspace2_celestialpack.zip"]` registers the content only while that exact file is installed. The path is relative to the game folder, always with forward slashes, and may not contain `..`.

A `class:` entry gates on a Java class being present, by its full name: `"requires": ["ic2", "class:ic2.core.recipe.MachineRecipeHelper"]` registers the content only while that class can be found. It tells apart two mods that share one mod id, such as IC2 and IC2 Classic, by a class only one of them has. The class is looked up without running it, and the answer is kept for the session.

### Inheriting definitions

*how definitions work*

A block or item definition can start from another in the same kind with `"inherits"`, naming any variant's registry name, then override whatever differs:

    { "inherits": "mypack:ruby_ore",
      "variants": { "sapphire_ore": { "meta": 0, "hardness": 4.0 } } }

The child copies every stat of the parent's file and the named variant, file order never matters, chains resolve parent-first, and a circle or a missing parent is logged and leaves the child as written. Fields the child writes replace the inherited value; nested variant properties override one by one, but lists such as `requires` replace whole, so write the full list wanted. Blocks inherit only from blocks and items only from items.

Dimension and biome files inherit the same way, by file instead of by variant. `"inherits"` names another file of the same kind, as `namespace:path` or a bare path in the same namespace, and the child starts from a copy of it:

    { "inherits": "mypack:ruby_overworld",
      "id": 13,
      "sky": { "fogColor": "112233" } }

Keys the child writes replace the inherited value, except that a top-level object such as `terrain`, `biomes`, `sky` or `placement` merges one level deeper: the child's keys win and the parent's other keys stay. Everything inside those keys, and every list, replaces whole. `id` and `suffix` are never inherited, so a dimension child still needs its own `id`. `requires` is inherited like any list, so write `"requires": []` to clear it. Chains resolve parent-first, file order never matters, and a circle or a missing parent is logged to `rdpl.log` and leaves the child as written. When two packs hold the same file name, the pack that wins it supplies the parent. A biome that builds on a vanilla biome uses `baseBiome`; `inherits` names only RDPL biome files.

### Block and item templates

*how definitions work*

A parent can be a pure template that never enters the game, since inheritance reads the definition files themselves, not what registered. Gate the template behind a hidden option forced to `false`, and it registers nothing while its stats stay inheritable:

`config/options.json`

```json
{
  "templates": { "default": false, "hide": true, "description": "Never on, parents only" }
}
```

`assets/jacksmod/blocks/ore_template.json`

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
    "ore_template": { "meta": 0, "hardness": 3.0, "resistance": 5.0 }
  }
}
```

`assets/jacksmod/blocks/jacks_ore.json`

```json
{
  "inherits": "jacksmod:ore_template",
  "requires": [],
  "variants": {
    "jacks_ore": { "meta": 0, "hardness": 4.0 }
  }
}
```

The template never registers, while `jacks_ore` registers with the template's material, sound, tool, tab, exp drops and resistance, overriding only hardness. The child must write its own `requires`, here cleared to an empty list, because it inherits the parent's otherwise and would vanish with it. A dimension or biome parent can be a template in the same way, gated by the same option forced to `false`; a template dimension still needs an `id`, so give it one no dimension uses.

## What you can override

*how packs work*

- **Anything in a mod's assets folder**, textures, models, blockstates, language files, sounds, fonts, splash texts, guide books, manuals
- **Advancements and loot tables**, server side, so they work on dedicated servers too
- **Recipes**, replace a mod's recipe or add your own
- **Structure templates**, the `.nbt` files mods use for generated buildings, under `<namespace>/structures/`
- **Functions**, the `.mcfunction` files under `<namespace>/functions/`
- **Registry renames**, keep old worlds working when a mod renames a block or item
- **Recipe removals**, delete a crafting recipe by name, namespace or output
- **Recipe swaps**, put one item in place of another in every crafting and furnace recipe that uses it, see [Recipe swaps](04-crafting-loot-and-trade.md#recipe-swaps)
- **Disabled blocks and items**, take any block or item out of play, see [Disabled blocks and items](04-crafting-loot-and-trade.md#disabled-blocks-and-items)
- **Loot injections**, add a pool to a loot table instead of replacing the whole thing; a file may carry `requires`, a list of mod ids, pack namespaces or `config:` options that must be present, and is skipped otherwise
- **Loot removals**, take an entry or an item out of a loot table, or empty it, without replacing the table
- **Player loot**, roll a loot table when a player dies, on top of what they were carrying or instead of it
- **Soulbound items**, keep marked items through death and respawn
- **Block drops**, add to or replace what any block drops when a player breaks it
- **Breeding foods**, add foods an animal breeds on, and for some animals follows, see [Breeding foods](04-crafting-loot-and-trade.md#breeding-foods)
- **Properties of existing blocks, items and potions**, hardness, light, stack sizes, food on anything, a potion's effects, see [Property overrides](03-blocks-and-items-2.md#property-overrides)
- **Existing mobs**, attributes, tasks, sounds, flags and spawns of a mob the game or a mod already has, see [Changing an existing mob](05-creatures-and-hazards-1.md#changing-an-existing-mob)
- **Ore dictionary names, furnace recipes, fuel burn times, creative tabs and sound events**

Each of these folders also has a switch in the config, so a modpack can set one to `false` without touching the packs:

| Option             | Category   | Default | What it does                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| ------------------ | ---------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `load`             | `content`  | `true`  | `true`: registers the blocks and items from `blocks/*.json` and `items/*.json`. `false`: they are not registered, worlds that contain them have missing blocks; needs a restart                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `oreDictionary`    | `content`  | `true`  | `true`: applies `oredict/*.json`. `false`: those files are not applied                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `removals`         | `recipes`  | `true`  | `true`: applies `recipe_removals/*.json`. `false`: those files are not applied                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `swaps`            | `recipes`  | `true`  | `true`: applies `recipe_swaps/*.json` and `craft_rules/*.json`. `false`: those files are not applied                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `disableOverrides` | `recipes`  | `false` | `true`: this mod does not replace or add recipes, only needed if another coremod conflicts over recipe loading. `false`: it does                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `lootInjections`   | `data`     | `true`  | `true`: applies `loot_injections/*.json`. `false`: those files are not applied                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `lootRemovals`     | `data`     | `true`  | `true`: applies `loot_removals/*.json`. `false`: those files are not applied                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `mobDrops`         | `data`     | `true`  | `true`: applies `mob_drops/*.json`. `false`: those files are not applied                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `breeding`         | `data`     | `true`  | `true`: applies `breeding/*.json`. `false`: those files are not applied                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `enchanting`       | `data`     | `true`  | `true`: applies `enchanting/*.json`. `false`: those files are not applied                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `affixes`          | `data`     | `true`  | `true`: applies `affixes/*.json` and `gems/*.json`. `false`: those files are not applied                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `blockDrops`       | `data`     | `true`  | `true`: applies `block_drops/*.json`. `false`: those files are not applied                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `registryRemaps`   | `data`     | `true`  | `true`: apply registry_remap files, which rename a registry entry so worlds saved before the rename keep their blocks and items instead of losing them. `false`: those files are not applied                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `foldersOff`       | `content`  | empty   | Folder names, one per line, whose files are not read: `blastplaster`, `burn_conversions`, `carries`, `caveregions`, `citymaps`, `columns`, `command_guards`, `commands`, `dice`, `diets`, `dispenser_behaviors`, `dungeons`, `dungeonthemes`, `explosion_conversions`, `exposures`, `flower_spreads`, `for_each`, `gamerules`, `games`, `grass_seeds`, `harvests`, `hearts`, `hurt_rules`, `infusion_types`, `item_in_fluid`, `leaf_decay`, `machine_recipes`, `orders`, `packlist`, `paired_doors`, `pathintersects`, `piston_conversions`, `portalframes`, `raids`, `ranks`, `recipe_bridges`, `recipe_locks`, `schedules`, `scoring`, `scripts`, `sleeping`, `spawn_locks`, `spawn_swaps`, `starting_items`, `structuremaps`, `tabs`, `teams`, `tinker_materials`, `tree_growth`, `veins` and `zones`. These are the folders with no switch of their own. A name not in that list is reported in the log and does nothing. Empty reads every folder; each listed folder that a pack fills is reported in the log |
| `load`             | `worldgen` | `true`  | `true`: generates the ore veins from `worldgen/*.json` in new chunks; existing chunks are not changed. `false`: no veins are generated                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |

RDPL is good for replacing one or two recipes, and recipes for your own content should be added in the pack alongside it. For full recipe control across a modpack, CraftTweaker and GroovyScript are the better options, and a file here still replaces the original completely, so to change one ingredient or drop one loot entry, use those.

## Server-side packs

*how packs work*

A pack can live on the server alone, with players on plain vanilla clients, under one constraint: **nothing in it may register anything**. Both mod ids accept any remote; the pack decides. A vanilla client plays with the registries it shipped with, so a pack that adds to them must be on both sides.

| Server alone is enough                                                                                                                                                                                 | Needs the pack on the client too                                                                                                     |
| ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ | ------------------------------------------------------------------------------------------------------------------------------------ |
| `worldgen`, `worldtemplates`, `gamerules`, `structures`, `caveregions`                                                                                                                                 | `blocks`, `items`, `fluids`, `materials`                                                                                             |
| `for_each` (its asset-only generators need the client too), `villages`, `pathintersects`, `structuremaps`, `citymaps`                                                                                  | `potions`, `potion_types`, `enchantments`, `sounds`, `tabs`, `tooltips` (item and enchantment tooltip lines, affix and socket names) |
| `recipes`, `recipe_removals`, `recipe_swaps`, `craft_rules`, `furnace`, `fuels`, `breeding`, `brewing`, `oredict`, `disabled`, `spawn_swaps`, `soulbound`                                              | `biomes`, `dimensions` that add a new dimension, `portalframes`                                                                      |
| `loot_tables`, `loot_injections`, `loot_removals`, `block_drops`, `mob_drops`, `anvils`, `affixes`, `gems`, `enchanting`, `player_loot`, `advancements`, `functions`, `veins`, `weights`, `item_locks` | `villagers`                                                                                                                          |
| `gates`, `cards`, `registry_remap`, `exposures`, `hardness`, `trades` (for professions the client knows: vanilla's, or a both-sided mod's)                                                             | `entities`, `celestial`, `overrides`, `worldintro`, `texts` (the intro is never shown to a vanilla client)                           |
| `teams`, `scoring`, `ranks`, `starting_items`, `grass_seeds`, `dispenser_behaviors`, `piston_conversions`, `item_in_fluid`, `burn_conversions`, `explosion_conversions`                                | `models`, `blockstates`, `textures`, `lang` (client folders — with no client, leave them out)                                        |
| the whole control layer, settings, and pregeneration                                                                                                                                                   |                                                                                                                                      |

The right-hand column is a hard stop: a vanilla client sent to an unknown dimension disconnects, and unknown blocks cannot be described to it. The left-hand column works because everything there either runs entirely server-side or reaches the client through packets vanilla already speaks (server-filled crafting result slot, ordinary advancement packets, status-message gate refusals, and a pregeneration hold made of vanilla game mode/title/teleport packets).

Kept on the server, drawn only by the mod's own client: a boss bar's `background`, `heartColors` in a hearts file, an anvil file's `tooExpensive`, an enchanting file's `enchantCosts` and `lapisCosts`, and the names of affixes and gem sockets, and the soulbound tooltip. The same goes for `hideOnly` in a disabled file, a recipe lock's `tooltip`, a craft rule's `hideInViewer`, `hide` and `tooltip`, an override's `rarity` and a dimension file's sky keys. With `vanillaClients` set to `true`, each one a pack sets is named in the log, and the rest of its file still applies. The soulbound tooltip is not logged, since every soulbound file has one.

Dimension files are read too. One whose `id` is an [existing dimension](06-the-world-1.md#existing-dimensions) applies its server-side keys, such as `keepLoaded`, `physics`, `weather`, `darkDamage`, `skyEvents`, `gameRules`, `environments` and `seasons`. A file that would add a new dimension id is not registered, and a Galacticraft body is skipped, each with a warning in the log.

`worldtemplates` is server-side with one exception: **`rubicWorld` cannot be used with `vanillaClients`**. A rubic world is made of cubes, and a client without the mod cannot be sent them, so it would be turned away at login or see nothing at all. With both set, new worlds are made plain rather than rubic and the log says why, instead of leaving a server that turns every player away. Setting `vanillaClients` to `true` for a world that was *already* made as a rubic world is the one case that stops the game outright: loading such a save as a plain world would ruin it, so it is left untouched for you to decide.

Setup:

1. Set `vanillaClients` to `true` in the config (`content` category, needs a restart). It enforces the right-hand column: those folders are skipped at load and each skipped file is named in the log, so a slipped block file becomes a log line instead of a refused connection.
2. Keep definitions out of the right-hand folders anyway; skipped files are dead weight. Where the pack references items (a gate's `hold`, `killedDrops`, recipe outputs, trades), name only items vanilla or the server's other both-sided mods provide.
3. Leave entity variants out. Each one is registered as an entity of its own, which a vanilla client has no way to spawn, so `vanillaClients` skips them the way it skips blocks and names them in the log; a side's `standIn` or a spawn that names one then has nothing to make.
4. Install on the server as usual. Nothing goes on players' machines; `/rdpl` will not exist for them, so they run the `/rdplserver` forms instead: `/rdplserver team join`, `/rdplserver round start`, `round reset`, `round vote yes`. `opens.leaderSays` and `reset.voteSays` name `/rdpl` by default, so word them with `/rdplserver` in a pack served to vanilla clients.
5. Test with one clean vanilla client join of the same version. Failures are loud — the connection is refused at the door, not quietly broken later.
6. Accepted gaps:
   - Server-added recipes craft but do not appear in the recipe book.
   - The world intro is not shown. A vanilla client is not waited on either: it is welcomed at once, released from a pregeneration hold with everyone else, and never holds back `/rdpl round start`.
   - Anything this mod shows as a card, such as results, the lead notice or `saysCard` lines, arrives as chat lines, and mid-screen notes such as the lobby's arrive as titles.
   - A villager's dialog arrives as chat lines, with each reply as a numbered line to click, which runs `/rdplserver talk <number>`.
   - A hardness group sets how long the server takes to break a block, but the client's crack animation runs at the block's usual pace. An override of a number the client reads too, such as stack size, durability, hardness or light, still shows the old value there.
   - A hardness group's `adventure` mining does not work: a vanilla client in adventure mode never starts digging unless the held item names the block in its own `CanDestroy` tag.
   - A disabled block or item still shows in a vanilla client's creative tabs, which the client builds itself; everything else about disabling works from the server.

## Registry renames

*how packs work*

`<namespace>/registry_remap/*.json`

The file name is yours to choose, only the folder is read, and several files stack.

When a mod renames one of its blocks or items, worlds saved before the rename lose them. Drop a file here to map the old name to the new one:

```json
{
  "registry": "minecraft:items",
  "mapping": { "oldmod:old_name": "newmod:new_name" }
}
```

| Key        | Required | Value         | Default | What it does                                                                             |
| ---------- | -------- | ------------- | ------- | ---------------------------------------------------------------------------------------- |
| `registry` | yes      | registry name |         | The registry the entries belong to, usually `minecraft:items` or `minecraft:blocks`      |
| `mapping`  | yes      | object        |         | Old names to new ones, one `"oldmod:old_name": "newmod:new_name"` pair per renamed entry |

Renames chain, so mapping A to B and later B to C sends A straight to C. An item name a pack writes that is no longer registered follows the `minecraft:items` renames as well.

## Mod API

*how packs work*

A mod can ship RDPL content inside its own jar, so it needs no separate pack. Put a folder named `rdploader` at the root of the jar and lay it out exactly like a pack:

```
thatmod.jar
  mcmod.info
  rdploader/assets/thatmod/blocks/ruby_ore.json
```

What a mod ships is a default, not an override. It loads below every pack in the pack folder, so anything a pack author writes wins over it, and a mod may only supply files under a namespace it declares in its own `mcmod.info`, which is either a plain list of mods or an object holding a `modList` list, each entry carrying a `modid`. Files under any other namespace are ignored with a warning, and so is a nested `rdploader` folder inside a namespace, so a mod cannot quietly redefine another mod's content or a pack author's.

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
| `enabled`  | `true` or `false` | `true`  | `true`: that mod's content is in play. `false`: it is set to `false`, the way `.disabled` turns off a pack                                                       |
| `priority` | `-1` or a number  | `-1`    | `-1` holds the mod under every pack; any other number puts it in the ordinary [priority](01-getting-started.md#organizing-packs) order beside the numbered packs |

A mod pack never joins the resource pack override tier whatever `overrideResourcePacks` says, since only a pack author can ask for that with the `O` letter. The log marks mod packs and lists packs lowest first, so nothing loads unseen.

## Packs written for 1.20.1, 1.21.1 and 26.x

*how packs work*

A pack made for the 1.20.1, 1.21.1 or 26.x line of this mod loads here too. The loader recognizes one by a `pack.mcmeta` format above 3, by a `data/` folder beside `assets/`, or by `.json` lang files and `textures/block/` with no 1.12.2 twin, and carries it back the same way whichever of those lines it was written for. A zip is converted once, inside itself: every file 1.12.2 reads differently is written into the zip's `versions/1.12.2/` folder, and the modern files at the root stay as they were, so the same zip still loads on 1.20.1, 1.21.1 and 26.x, as [one zip for every version](01-getting-started.md#organizing-packs) describes. The port marks the folder it writes with a `port.stamp` file holding RDPL's version. A zip that already has a `versions/1.12.2/` folder is read through it; when its `port.stamp` names another version of RDPL, the port writes the folder anew, replacing every file in it and naming each one in the log, and a folder with no `port.stamp`, such as one the pack's author wrote, is never converted again. Of the root's files only those the port passes through unchanged, such as sounds and textures outside `textures/block/` and `textures/item/`, are still read. The zip is written to a temporary file first and replaces the original only once it is complete. Loose files under `rdploader/assets` and `rdploader/data` are not rewritten; they are read through the same port every time the folder is scanned. The lang, model, blockstate and pixel map files a generator builds for such a pack are converted like the pack's own files; its other generated JSON is written as 1.12.2 files.

A modern block file comes back with a `meta` for each variant, in the order the variants are written, and its tags as ore dictionary names. The part blocks of a tall plant are ported like the base: each gets its blockstate and models the same way.

```json
{
  "type": "ore",
  "creativeTab": "rdpltest",
  "variants": {
    "cluster": { "meta": 0, "hardness": 3.0 },
    "worm": { "meta": 1, "hardness": 3.0, "oreDict": ["oreTestium"] }
  }
}
```

| Modern file                                                                  | 1.12.2 file                                                                   |
| ---------------------------------------------------------------------------- | ----------------------------------------------------------------------------- |
| `data/<ns>/<folder>/` for every definition folder                            | `assets/<ns>/<folder>/`                                                       |
| `recipe/`, `loot_table/`, `advancement/`, `function/`, `structure/` (1.21.1) | `recipes/`, `loot_tables/`, `advancements/`, `functions/`, `structures/`      |
| `data/*/tags/items/` (1.21.1: `tags/item/`)                                  | `assets/<ns>/oredict/converted_tags.json`                                     |
| `data/minecraft/tags/functions/tick.json`                                    | `assets/<ns>/gamerules/converted_tick.json`, the overworld `gameLoopFunction` |
| `minecraft:smelting` recipes                                                 | `assets/<ns>/furnace/converted_smelting.json`                                 |
| `assets/<ns>/lang/<lang>.json`                                               | `assets/<ns>/lang/<lang>.lang`                                                |
| `assets/<ns>/langgates/<name>/<lang>.json`                                   | `assets/<ns>/langgates/<name>/<lang>.lang`, with `gate.json` as it is         |
| `textures/block/`, `textures/item/`                                          | `textures/blocks/`, `textures/items/`                                         |
| `models/item/<variant>.json`                                                 | `models/item/<file>/<variant>.json`                                           |
| no blockstate (generated on the modern line)                                 | a generated Forge blockstate per block file, with the models its type needs   |

- Every modern vanilla id is carried back through a flattening table shipped in the jar, built from the game's own data fixers, so it comes out as the 1.12.2 block or item with its metadata: `minecraft:red_wool` becomes `minecraft:wool:14`, `minecraft:oak_log` with `axis=x` becomes `minecraft:log:4`. Where a key holds a block and a meta apart, such as `block` in worldgen and `modelBlock`, the meta goes into `meta` or `modelMeta`; a `soil` keeps the whole block. The pack's own ids resolve through its own files: `mypack:worm` becomes `mypack:test_ore:1`. Entity, biome, loot table, sound, particle and attribute names are carried back the same way, and a named dimension becomes a number: the pack's own take their `id` or, without one, a stable number from 1000 up that the log names.
- A name is carried back only under a key the converter knows to hold a block, an item or an entity: among them `item`, `output`, `repairWith`, `pullItem`, `digItem`, `keep`, `foods`, `worn`, `inputs` and `match` for items, `block`, `fillBlock`, `spreadsOnto` and `ignitedByFluid` for blocks, and `entity`, `catchers` and `victim` for entities. A vanilla name under any other key stays as written, and the log names the key whenever 1.12.2 calls that name something else.
- Tags become ore dictionary names through the reverse of the convention mapping: `forge:gems/testium` and `c:gems/testium` become `gemTestium`, `minecraft:logs` becomes `logWood`. A recipe ingredient's `tag` becomes a `forge:ore_dict` ingredient and the recipe `forge:ore_shaped` or `forge:ore_shapeless`; a fuel's `tag` becomes `oreDict`. Every recipe item gets a `data`, since 1.12.2 refuses an item with subtypes without one.
- A lang file's `block.mypack.worm` becomes `tile.mypack:test_ore.worm.name`, `item.` the same way under `item.`, `itemGroup.mypack.tab` becomes `itemGroup.tab` and `fluid.mypack.x` becomes both 1.12.2 fluid keys.
- Loot tables lose what 1.12.2 cannot read: an item's variant becomes `set_data`, number providers become `min` and `max`, pools get a `name`, `alternatives` and `group` entries are flattened, and a function, condition or entry type 1.12.2 does not have is left out with a line in the log. An advancement's `items` becomes `item` and `data`, and a `tag` becomes `forge:ore_dict`.
- Functions are rewritten line by line into 1.12.2 syntax: `execute as ... at @s run` becomes `execute <entity> ~ ~ ~`, `execute if block` becomes `detect`, `tag` and `team` become `scoreboard players tag` and `scoreboard teams`, `data merge` becomes `blockdata` and `entitydata`, and selectors trade `distance`, `scores`, `limit` and `gamemode` for `r`, `score_X_min`, `c` and `m`. A spawner's `SpawnData` loses its `entity` wrapper. A line the port cannot carry, such as `bossbar` or a macro line, is turned into a comment and the log names the file, the line and why, so the function still loads.
- A structure `.nbt` above data version 1343 has its palette, its spawners, its item stacks and its entity ids carried back; a block with no 1.12.2 twin is left as written and places air.
- A modern flat world's floor sits at the bottom of the world, and 1.12.2 lays a flat world from y 0, so the port moves heights up by 64 (by the template's `worldMinHeight` when it names one): a flat template's `worldSpawn` and `resetSendsTo`, a team's spawn heights, a flat dimension's `groundLevel`, and every absolute y in the functions when the pack's overworld is flat.
- Left out, each with a line in the log: vanilla's data driven worldgen, dimension types, damage types, enchantments and other registries 1.12.2 does not have; block, entity and fluid tags; function tags other than `tick`; stonecutting, smithing and other recipe types 1.12.2 does not have; item components; the structure keys only modern worlds generate; a `behavesAs` name other than `till`, `path`, `bush` and `animals`; `jobSite`, and a profession with no `careers` gets one named after its file.

The log carries one summary line per converted pack and a line for each file it moved, converted, left out or could not carry, and every key 1.12.2 does not read is still named by the parser that meets it. The port is a best effort, not a finished pack: read those lines and finish by hand what they name, starting with any generated blockstate whose textures it could not find. Make those fixes at the pack root or in a separate zip, never in the `versions/1.12.2/` folder the port wrote: another version of RDPL writes that folder anew.

---

[Contents](../../HOWTO.md#english) · [← Previous](01-getting-started.md) · [Next →](03-blocks-and-items-1.md)
