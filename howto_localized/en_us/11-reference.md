[Contents](../../HOWTO.md#english) · [← Previous](10-other-mods.md)

# Reference

## Value lists

*reference*

### Accepted names

*value lists*

These are the names the parser accepts wherever the tables above say "one of the materials", and so on. Anything unrecognized is logged and replaced with the default.

**Block materials.** `air`, `grass`, `ground`, `wood`, `rock`, `iron`, `anvil`, `water`, `lava`, `leaves`, `plants`, `vine`, `sponge`, `cloth`, `fire`, `sand`, `circuits`, `carpet`, `glass`, `redstone_light`, `tnt`, `coral`, `ice`, `packed_ice`, `snow`, `crafted_snow`, `cactus`, `clay`, `gourd`, `dragon_egg`, `portal`, `cake`, `web`, `piston`, `barrier`, `structure_void`. The game itself no longer has materials; each name does what that material did on 1.12.2: it sets the map color, whether the block needs a tool to drop anything, how pistons treat it, whether lava sets it alight, whether flowing liquid washes it away and whether a placed block replaces it.

**Sound types.** `wood`, `ground`, `plant`, `stone`, `metal`, `glass`, `cloth`, `sand`, `snow`, `ladder`, `anvil`, `slime`.

**Map colors.** `air`, `grass`, `sand`, `cloth`, `tnt`, `ice`, `iron`, `foliage`, `snow`, `clay`, `dirt`, `stone`, `water`, `wood`, `quartz`, `adobe`, `magenta`, `light_blue`, `yellow`, `lime`, `pink`, `gray`, `silver`, `cyan`, `purple`, `blue`, `brown`, `green`, `red`, `black`, `gold`, `diamond`, `lapis`, `emerald`, `obsidian`, `netherrack`.

**Render layers.** `solid`, `cutout`, `cutout_mipped`, `translucent`. Left empty, the block picks one to suit its type.

**Rarities.** `common`, `uncommon`, `rare`, `epic`.

**Torch particles.** `none`, `flame`, `colored`. `colored` uses `particleColor`.

**Tool classes.** `pickaxe`, `axe`, `shovel`, `hoe`, `sword`.

**Armor slots.** `head` or `helmet`, `chest` or `chestplate`, `legs` or `leggings`, `feet` or `boots`.

**Tints.** `biome`, `none`, or a six digit hex color. Colors anywhere in a definition are hex, with or without a leading `#`.

**Item selectors.** Wherever a list takes item names (a disable or lock file, a recipe file's `inputs`, a tooltip list), `"@tab:<id>"` stands for every item in the creative tab with that id, such as `"@tab:building_blocks"` or `"@tab:minecraft:tools_and_utilities"`. No namespace means `minecraft`. An unknown tab logs one error that names the selector and the known tabs, and selects nothing.

**Behaviors** for `behavesAs`. `till`, `path`, `bush`, `animals`.

**Plant types** for `plantTypes`. `plains`, `desert`, `beach`, `cave`, `water`, `nether`, `crop`. 1.20.1 only; 1.21.1 reads the key and ignores it.

**Biome types**, the words that stand for a biome tag wherever a table says "list of biome types", in `biomeTypes`, a biome's `types`, a template's `roles` and a `biomes` section: `ocean`, `deepocean`, `beach`, `river`, `mountain`, `mesa`, `hills`, `coniferous`, `jungle`, `forest`, `savanna`, `overworld`, `nether`, `end`, `hot`, `cold`, `sparse`, `dense`, `wet`, `dry`, `spooky`, `dead`, `lush`, `mushroom`, `magical`, `rare`, `plateau`, `modified`, `water`, `desert`, `plains`, `swamp`, `sandy`, `snowy`, `wasteland`, `void`. The vanilla words map onto `minecraft:is_*` tags and the rest onto the convention tags, `forge:is_*` on 1.20.1 and `c:is_*` on 1.21.1. A tag written out, `minecraft:is_forest` or `#minecraft:is_forest`, is taken as it is. Case does not matter, so the 1.12.2 `FOREST` still reads.

**Roles** for a world template's `roles`. Any biome type word above: each names a biome that fills the biomes carrying that tag once blocking has removed them, so `"ocean": "mypack:ruby_ocean"` puts the ruby ocean wherever an ocean was blocked.

**Structures** for a world template's `structures` and for the `structures` group's own lists: the 1.12.2 names `villages`, `mineshafts`, `strongholds`, `temples`, `monuments`, `mansions`, `netherbridges` and `endcities`, or any structure set the game or a mod ships, such as `pillager_outposts`, `ancient_cities`, `trail_ruins`, `shipwrecks`, `ocean_ruins`, `ruined_portals`, `nether_fossils`, `buried_treasures`, `desert_pyramids`, `jungle_temples`, `igloos`, `swamp_huts`, `woodland_mansions`, `ocean_monuments`, `nether_complexes`, `end_cities`. A 1.12.2 name is read as the sets it stood for, so `temples` is the pyramids, the jungle temples, the igloos and the swamp huts together. The 1.12.2 populate names are read too, as the parts of this version's world they stand for: `caves` the cave carvers (the noise caves are `noiseCaves`), `ravines` the canyons, `dungeons` the monster rooms, `lavalakes` the lava lakes, `netherlava` the Nether's open lava springs, `fire` the Nether's fire patches, `glowstone` its glowstone, `ice` the frozen top layer and `animals` the animals placed as a chunk is made. `waterlakes` is accepted and does nothing, since this version has no water lakes.

**Creature types** for biome spawns and rates. `creature`, `monster`, `ambient`, `water`. An entity variant's spawn also takes this version's other lists by name, such as `water_ambient` or `underground_water_creature`.

**Ore types** for `oreTypes`. `COAL`, `IRON`, `COPPER`, `GOLD`, `REDSTONE`, `DIAMOND`, `LAPIS`, `EMERALD`, `QUARTZ`, `DIRT`, `GRAVEL`, `DIORITE`, `GRANITE`, `ANDESITE`, `TUFF`, `CLAY`, `SILVERFISH`, `CUSTOM` for any other ore.

**Damage types** for an entity variant's `immuneTo`, in any case and with or without underscores. The 1.12.2 names, each covering what it covered there: `inFire` (a campfire too), `onFire` (a fireball nobody shot too), `lava`, `hotFloor`, `inWall` (the world border too), `cramming`, `drown`, `starve`, `cactus`, `fall`, `flyIntoWall`, `outOfWorld` (`/kill` too), `generic`, `magic`, `indirectMagic`, `wither`, `anvil`, `fallingBlock`, `dragonBreath`, `fireworks`, `lightningBolt`, `thorns`, `arrow`, `fireball`, `thrown`, `mob` for a creature's blow, a llama's spit, a shulker's bullet or a wither's skull, `player` for a player's blow, `explosion` for a blast nobody set off, such as a bed, and `explosion.player` for a blast a creature or a player set off, a creeper or lit TNT. This version's own damage has names as well: `fire` for either kind of burning, `lightning`, `void`, `freeze`, `dryOut` and `sweetBerry`. Anything else is read as a damage type id, `minecraft:sonic_boom` or a mod's own.

**Sound names** for an entity variant's `sounds`, a lockbox's `openSound` and a portal's `sound`: any registered sound event, the game's, a mod's or one a pack adds through `sounds`. A 1.12.2 name is read as the name that sound has now, so `entity.endermen.scream` plays `entity.enderman.scream`, `block.cloth.step` plays `block.wool.step`, `entity.small_slime.squish` plays `entity.slime.squish_small` and `record.cat` plays `music_disc.cat`. The four parrot imitations this version dropped, of the enderman, polar bear, wolf and zombie pigman, play nothing.

### Biome list entries

*value lists*

Every entry of `biomeNames`, `biomeWhitelist` and `flatBedrockBiomes` is a plain name or one of these objects.

```json
["minecraft:badlands", "#minecraft:is_ocean", {"regex": ".*ocean.*"}, {"and": [{"regex": ".*ocean.*"}, {"or": ["#minecraft:is_deep_ocean", "minecraft:cold_ocean"]}]}]
```

| Form                     | Matches                                                                               |
| ------------------------ | ------------------------------------------------------------------------------------- |
| `"name"`                 | A friendly name or a full registry name                                               |
| `"#tag"`                 | Biomes in a biome tag, such as `#minecraft:is_ocean`, or a biome type word, `#ocean`  |
| `{"regex": "<pattern>"}` | Biomes whose full registry name, such as `minecraft:ocean`, matches the whole pattern |
| `{"and": [<entries>]}`   | Biomes every entry inside matches                                                     |
| `{"or": [<entries>]}`    | Biomes at least one entry inside matches                                              |

## Keybind, HUD and client event keys

*reference*

The keys of the five pack files that run on the client. Each section has its own rules in [Keybind files](09-control-1.md#keybind-files), [Mod name files](09-control-1.md#mod-name-files), [HUD files](09-control-1.md#hud-files), [Client events](09-control-1.md#client-events) and [Recipe viewer files](10-other-mods.md#recipe-viewer-files).

### Keybind keys

```json
{ "key": "key.keyboard.g", "name": "Open the guild board", "category": "My Pack", "runs": "mypack:board/open", "cooldown": 20, "command": "board" }
```

| Key        | Required | Value           | Default | What it does                                                                                                                                                                           |
| ---------- | -------- | --------------- | ------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires` | no       | list of strings | none    | Mods, namespaces or `config:` options that must be present                                                                                                                             |
| `key`      | yes      | key name        | none    | The key pressed, such as `key.keyboard.g` or `key.mouse.left`                                                                                                                          |
| `name`     | yes      | text            | none    | The label in the controls screen; a language key is translated                                                                                                                         |
| `category` | no       | text            | `RDPL`  | The controls screen group                                                                                                                                                              |
| `runs`     | no       | text            | none    | Started for the player on a press                                                                                                                                                      |
| `cooldown` | no       | int ticks       | `0`     | The least time between two presses                                                                                                                                                     |
| `command`  | no       | lowercase name  | none    | A pack command for the same action; needs a function `runs`. It appears after `/reload` or a restart                                                                                   |
| `when`     | no       | object          | none    | Conditions the client can test; while unmet a press sends nothing. A key only the server can test gets the whole file ignored. The same keys as a card's [When](08-game-modes.md#when) |

A reload applies a changed key or category and keeps a key the player has rebound. A new or renamed keybind needs a restart. A removed or renamed one stays in the controls screen until the game restarts and does nothing, and the log says so once.

### Mod name keys

```json
{ "mod": "immersiveengineering", "name": "Immersive Engineering (Pack Edition)", "description": "Tuned for this pack." }
```

| Key           | Required       | Value           | Default | What it does                                                       |
| ------------- | -------------- | --------------- | ------- | ------------------------------------------------------------------ |
| `requires`    | no             | list of strings | none    | Mods, namespaces or `config:` options that must be present         |
| `mod`         | yes            | mod id          | none    | The loaded mod to rename; a mod that is not loaded is ignored      |
| `name`        | one of the two | text            | none    | The new name in the mod list and in the JEI and HWYLA tooltip line |
| `description` | one of the two | text            | none    | The new description in the mod list                                |

### HUD keys

```json
{ "anchor": "top_right", "offset": [-8, 8], "show": { "synced": "mana", "above": 0 }, "parts": [ { "type": "text", "text": "{mana} / {mana_max}" } ] }
```

| Where | Key                                   | Value                                                                                              | Default              | What it does                                                                                             |
| ----- | ------------------------------------- | -------------------------------------------------------------------------------------------------- | -------------------- | -------------------------------------------------------------------------------------------------------- |
| file  | `requires`                            | list of strings                                                                                    | none                 | Mods, namespaces or `config:` options that must be present                                               |
| file  | `anchor`                              | `top_left`, `top`, `top_right`, `left`, `center`, `right`, `bottom_left`, `bottom`, `bottom_right` | `top_left`           | Where the row sits                                                                                       |
| file  | `offset`                              | `[x, y]`                                                                                           | `[0, 0]`             | Moves the row from its anchor, in pixels                                                                 |
| file  | `show`                                | object                                                                                             | always               | When the row shows                                                                                       |
| file  | `parts`                               | list                                                                                               | none                 | The parts, drawn left to right                                                                           |
| show  | `synced`                              | synced value name                                                                                  | none                 | The synced value the keys below test                                                                     |
| show  | `is`, `isNot`                         | text, number or true/false                                                                         | none                 | Equal to, or not equal to                                                                                |
| show  | `atLeast`, `atMost`, `above`, `below` | number                                                                                             | none                 | Numeric bounds; `above` and `below` are strict                                                           |
| show  | `set`                                 | boolean                                                                                            | `true`               | `false` shows only while the value is unset                                                              |
| show  | `data`                                | one check or a list                                                                                | none                 | Checks as in synced data                                                                                 |
| show  | `stage`, `notStage`                   | stage name or list                                                                                 | none                 | Shown with, or without, these stages                                                                     |
| show  | `holds`                               | item id, `#` tag or `*`                                                                            | none                 | Shown while a hand holds a match                                                                         |
| show  | `screen`                              | `none`, `any`, or a screen class name                                                              | any                  | Which screen may be open                                                                                 |
| show  | `when`                                | object                                                                                             | none                 | A card's [When](08-game-modes.md#when) keys the client can test; a server-only key is logged and ignored |
| part  | `type`                                | `text`, `icon`, `bar`, `item`, `rectangle`, `gradient`, `line`, `script`                           | none                 | The part to draw                                                                                         |
| part  | `script`, `scriptFile`                | JavaScript, or a path under `scripts/`                                                             | none                 | What a `script` part runs, see [HUD scripts](09-control-1.md#hud-scripts)                                |
| part  | `text`                                | text with `{name}`                                                                                 | empty                | Text of a text part                                                                                      |
| part  | `texture`                             | `namespace:path`                                                                                   | none                 | Picture of an icon, or of a rectangle                                                                    |
| part  | `item`                                | item id                                                                                            | none                 | Item of an item part                                                                                     |
| part  | `value`, `max`                        | number or `{name}`                                                                                 | `0`, `100`           | Bar fill, against `max`                                                                                  |
| part  | `color`                               | hex color                                                                                          | `#FFFFFF`            | Bar fill, rectangle or line color                                                                        |
| part  | `back`                                | hex color                                                                                          | `#000000`            | Background of a bar                                                                                      |
| part  | `from`, `to`                          | hex colors for a gradient                                                                          | `#FFFFFF`, `#000000` | Gradient start and end                                                                                   |
| part  | `to`                                  | `[x, y]` for a line                                                                                | none                 | End point of a line, relative to the part                                                                |
| part  | `direction`                           | `vertical` or `horizontal`                                                                         | `vertical`           | Way a gradient runs                                                                                      |
| part  | `width`, `height`                     | whole pixels                                                                                       | by type              | Size of the part                                                                                         |
| part  | `x`, `y`, `alpha`                     | whole pixels; 0 to 1                                                                               | `0`, `1`             | Nudge and see-through level                                                                              |

A part reads these built-in names like synced values: `screen_width`, `screen_height`, `mouse_x`, `mouse_y`, `weight` (what you carry), `weight_max`, `season` (text), `day` and `hunger`. A synced value of the same name never shows through, and the `synced` and `data` checks of `show` do not see the built-ins.

### Client event keys

```json
{ "event": "block_highlight", "filter": { "dimension": "0" }, "color": "#3366FF", "alpha": 0.5, "sound": "minecraft:block.note_block.pling" }
```

| Key          | Required                | Value                                                                                                                                                  | Default   | What it does                                                    |
| ------------ | ----------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------ | --------- | --------------------------------------------------------------- |
| `requires`   | no                      | list of strings                                                                                                                                        | none      | Mods, namespaces or `config:` options that must be present      |
| `event`      | yes                     | `client_start`, `client_login`, `client_logout`, `client_tick`, `debug_text`, `block_highlight`, `tooltip`, `screen_open`, `key_press`, `client_event` | none      | The kind                                                        |
| `every`      | no                      | int ticks, at least 1                                                                                                                                  | `20`      | Only for `client_tick`                                          |
| `filter`     | no                      | `dimension`; also `item` for `tooltip`, `block` and `item` for `block_highlight`                                                                       | all       | Which events count                                              |
| `when`       | no                      | object                                                                                                                                                 | none      | Conditions the client can test; the others refuse the entry     |
| `show`       | no                      | list of HUD file ids                                                                                                                                   | none      | HUD elements to show                                            |
| `hide`       | no                      | list of HUD file ids                                                                                                                                   | none      | HUD elements to hide                                            |
| `sound`      | no                      | sound event id                                                                                                                                         | none      | Sound to play, in the UI category, without a position           |
| `volume`     | no                      | number                                                                                                                                                 | `1.0`     | Sound volume                                                    |
| `pitch`      | no                      | number                                                                                                                                                 | `1.0`     | Sound pitch                                                     |
| `line`       | `debug_text` required   | text with `{name}`                                                                                                                                     | none      | F3 line added                                                   |
| `side`       | no                      | `left` or `right`                                                                                                                                      | `left`    | F3 column for the line                                          |
| `color`      | no                      | hex color                                                                                                                                              | `#000000` | Box color for `block_highlight`                                 |
| `alpha`      | no                      | 0 to 1                                                                                                                                                 | `0.4`     | Box see-through level for `block_highlight`                     |
| `script`     | no                      | text                                                                                                                                                   | none      | Inline JavaScript, not with `scriptFile`                        |
| `scriptFile` | no                      | path under `scripts/`, ending in `.js`                                                                                                                 | none      | Script file of the same namespace                               |
| `key`        | `key_press` required    | keybind id                                                                                                                                             | none      | Keybind the entry listens to                                    |
| `class`      | `client_event` required | full event class name                                                                                                                                  | none      | Event class to listen for                                       |
| `bus`        | no                      | `forge`                                                                                                                                                | `forge`   | Bus of the class, `client_event` only. Only `forge` is accepted |
| `subclasses` | no                      | boolean                                                                                                                                                | `false`   | Also run for classes that extend `class`                        |
| `priority`   | no                      | `highest`, `high`, `normal`, `low`, `lowest`                                                                                                           | `low`     | Where the listener sits on the bus, `client_event` only         |

Client event `when` keys the client cannot read refuse the entry: `structures`, `caveRegions`, `gate`, `portway`, `network`, `via`, and the score and luck keys. A `when` with a `script` is refused too. `hud_draw` is a HUD file part of type `script`, not a kind here, and `screen_close` is refused at load. Scripts: [Client events](09-control-1.md#client-events).

### Viewer keys

```json
{ "info": [ { "items": ["mypack:rune_blade"], "text": "mypack.info.rune_blade" } ], "hide_recipes": { "names": ["minecraft:crafting_table"], "types": ["minecraft:fuel"], "anyCategory": false }, "add_items": ["minecraft:diamond_sword{tier:2}"], "subtypes": { "minecraft:diamond_sword": ["tier"] } }
```

| Key              | Required | Value                                                               | Default | What it does                                                                                                                                                                                                                                                                |
| ---------------- | -------- | ------------------------------------------------------------------- | ------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`       | no       | list of strings                                                     | none    | Mods, namespaces or `config:` options that must be present                                                                                                                                                                                                                  |
| `info`           | no       | list of objects with `items` and `text`                             | none    | A description page in JEI for the listed items; `text` is a language key. `*` is not accepted in `items`                                                                                                                                                                    |
| `hide_recipes`   | no       | recipe selector, plus `types` as JEI category ids and `anyCategory` | none    | Hides crafting recipes the selector picks, and every category in `types`. `anyCategory`: `true` applies `inputs` and `outputs` to the recipes of every JEI category, judging item stacks only; `names`, `regex`, `namespaces` and `groups` still pick crafting recipes only |
| `anyCategory`    | no       | `true` or `false`, inside `hide_recipes`                            | `false` | See `hide_recipes`                                                                                                                                                                                                                                                          |
| `add_items`      | no       | list of item ids, `{nbt}` allowed                                   | none    | Item stacks added to the JEI item list; one differing only by custom data needs `subtypes`                                                                                                                                                                                  |
| `hide_items`     | no       | list of block and item names, `#tag` or `*` allowed                 | none    | Items hidden from the JEI item list; `*` is every item                                                                                                                                                                                                                      |
| `withPlacedForm` | no       | `true` or `false`                                                   | `false` | `true` also hides, for each item in `hide_items`, the item it is placed as                                                                                                                                                                                                  |
| `hide_fluids`    | no       | list of fluid ids                                                   | none    | Fluids hidden from the JEI ingredient list                                                                                                                                                                                                                                  |
| `subtypes`       | no       | object, item id to list of custom data keys                         | none    | Custom data keys that make stacks of an item count as different entries                                                                                                                                                                                                     |
| `catalysts`      | no       | list of objects with `category` and `items`                         | none    | Items shown as the catalyst of a JEI category                                                                                                                                                                                                                               |
| `groups`         | no       | list of objects                                                     | none    | Not supported under JEI: logged once and not shown                                                                                                                                                                                                                          |
| `drops`          | no       | `true` or `false`                                                   | `false` | `true` adds a JEI info page to each item that `mob_drops` or `block_drops` files give, listing where it drops. A dedicated server's player sees the pages from the client's own packs                                                                                       |
| `categories`     | no       | list of category objects                                            | none    | Adds JEI categories of your own, see below                                                                                                                                                                                                                                  |

A category of your own:

```json
{ "categories": [ { "id": "ritual", "title": "mypack.jei.ritual", "icon": "minecraft:torch", "rows": [ { "inputs": ["minecraft:iron_ingot", "minecraft:redstone"], "outputs": ["mypack:rune_blade"], "text": "mypack.jei.ritual.night" } ], "catalysts": ["minecraft:crafting_table"] } ] }
```

| Where    | Key         | Required | Value                | Default | What it does                                                                                                      |
| -------- | ----------- | -------- | -------------------- | ------- | ----------------------------------------------------------------------------------------------------------------- |
| category | `id`        | yes      | text                 | none    | Names the category, `resourcedatapackloader:viewer_<id>` in JEI; lowercase letters, digits, `/`, `.`, `_` and `-` |
| category | `title`     | no       | language key or text | the id  | The tab's title                                                                                                   |
| category | `icon`      | no       | item id              | none    | The tab's picture                                                                                                 |
| category | `rows`      | yes      | list of row objects  | none    | One recipe each                                                                                                   |
| category | `catalysts` | no       | list of item ids     | none    | Items shown as the catalyst of the category                                                                       |
| row      | `inputs`    | yes      | 1 to 9 item ids      | none    | What goes in                                                                                                      |
| row      | `outputs`   | yes      | 1 to 9 item ids      | none    | What comes out                                                                                                    |
| row      | `text`      | no       | language key or text | none    | A line shown with the recipe                                                                                      |

A category without an `id` or a usable row is skipped, and so is a row without inputs and outputs or with more than 9 of either; the log says why. JEI also gets a category for each kind of in-world conversion a pack has, `resourcedatapackloader:item_in_fluid`, `resourcedatapackloader:burn`, `resourcedatapackloader:explosion` and `resourcedatapackloader:piston`, with no viewer file needed. A conversion with a `when` or a script is marked Conditional.

## Folder list

*reference*

Every folder, with its full path and a link to the section that describes it, is in [Where files go](01-getting-started.md#where-files-go).

## Commands

*reference*

### Your own commands

*commands*

`/rdpl` runs on your own machine and needs no permissions, because everything it touches is yours. A reload rescans the folder you own and refreshes your own resources; it reaches no server, so the server's copy is reloaded with `/rdplserver reload` instead. In single player the two are one machine, so `/rdpl reload` is also what re-applies your [property overrides](03-blocks-and-items-2.md#property-overrides) and re-fields your teams.

| Command                                                                                                    | Level        | What it does                                                                                                                                                                                                     |
| ---------------------------------------------------------------------------------------------------------- | ------------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdpl list`                                                                                               | none         | Every loaded pack, its priority, and what it contains. Click a pack to look up a file in it                                                                                                                      |
| `/rdpl which <namespace:path>`                                                                             | none         | Which pack provides a given file, and which packs it shadows                                                                                                                                                     |
| `/rdpl reload`                                                                                             | none         | Rescan the folder and reload everything, the game's own resource reload included                                                                                                                                 |
| `/rdpl reload <group>`                                                                                     | none         | Reload just one kind, `textures`, `models`, `languages`, `sounds` or `shaders`                                                                                                                                   |
| `/rdpl unused`                                                                                             | none         | Files in your packs that nothing has asked for yet, usually a typo in a path                                                                                                                                     |
| `/rdpl config unused`                                                                                      | none         | Option files in `rdploader/config` that no installed pack defines any more                                                                                                                                       |
| `/rdpl config prune`                                                                                       | none         | Delete those files                                                                                                                                                                                               |
| `/rdpl pixelmap <namespace:path>`                                                                          | none         | What a [pixel map](03-blocks-and-items-1.md#textures-written-as-pixel-maps) came out as, character by character                                                                                                  |
| `/rdpl biome`, `biome list`, `biome list all`                                                              | none         | Every biome that can generate, and its id; `all` includes the ones nothing can generate                                                                                                                          |
| `/rdpl biome here`                                                                                         | none         | The biome you are standing in: its name, id and number                                                                                                                                                           |
| `/rdpl biome find <name>`                                                                                  | the server's | Linked. Passed word for word to `/rdplserver`, which decides, so see the table below                                                                                                                             |
| `/rdpl dumpregistry`                                                                                       | the server's | Linked. Writes every block and item id, with block states and default components, to `rdpl-registry.txt` in the server's folder                                                                                  |
| `/rdpl team`                                                                                               | none         | The sides a pack has fielded, each in its own color, which one you are on, and who leads each                                                                                                                    |
| `/rdpl team join [name]`                                                                                   | none         | Join a side. Only sides a pack leaves open are offered; a side of mobs is not one you can walk into. Leave the name off to be put on the side with the fewest players among those that take players by `balance` |
| `/rdpl team leave`                                                                                         | none         | Leave the side you are on                                                                                                                                                                                        |
| `/rdpl team vote <player>`                                                                                 | none         | Vote for who leads your side, where the pack chooses its lead by a vote. A tie leaves nobody leading                                                                                                             |
| `/rdpl team claim`                                                                                         | none         | Take the lead of your side, where the pack lets it be claimed and nobody on the side holds it                                                                                                                    |
| `/rdpl team members [side]`                                                                                | the server's | Linked. The players on each side, or on the one named                                                                                                                                                            |
| `/rdpl round end`                                                                                          | the server's | Linked. Finish the running round through the normal finish, firing `round_end`. For an operator                                                                                                                  |
| `/rdpl round scores`                                                                                       | the server's | Linked. Each side's score this round                                                                                                                                                                             |
| `/rdpl intro [player] [now]`                                                                               | the server's | Linked. Replay the intro on the next join, or with `now` at once. Another player needs an operator                                                                                                               |
| `/rdpl locate`, `goto`, `vein`, `gate`, `pregen`, `intro`, `team`, `round`, `dimensions`, `oregen`, `game` | the server's | Linked. Passed word for word to `/rdplserver`, which decides, so see the table below                                                                                                                             |

**Which server subcommands are linked, and why the rest are not.** `locate`, `goto`, `vein`, `gate`, `pregen`, `intro`, `team`, `round`, `dimensions`, `oregen` and `game` can only ever mean the server's, since only the server knows the world, its players and its rounds, so `/rdpl` hands them over. In single player, tab completion after one of them offers what `/rdplserver` would; on a server, `goto` offers the vanilla structure names. The rest, `reload`, `list`, `which`, `unused`, `config`, `pixelmap` and `biome`, keep their own meaning of your packs and your client. The server's own permission check decides a linked command, so a client can neither cheat it nor be told a fabricated answer.

**Day-to-day editing:** F3+T reloads textures, models and language files, and `/reload` the server's data. Use `/rdpl reload` when you *add* or *delete* a file, since that changes what the folder contains.

### Server commands

*commands*

On a dedicated server, `/rdplserver` does the same for the server's own copy of the folder. The Level column is the permission level a sender needs: `3` is an operator, `2` also admits command blocks, `0` is any player, and `4` is above operator and reaches nobody.

#### Packs and files

*server commands*

| Command                                 | Level | What it does                                                                                                                                                  |
| --------------------------------------- | ----- | ------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdplserver reload`                    | 3     | Rescan the server's folder and reload everything, then field the teams and objectives again                                                                   |
| `/rdplserver list`                      | 3     | Every pack the server loaded, its priority, and what it contains                                                                                              |
| `/rdplserver which <namespace:path>`    | 3     | Which pack provides a given file, and which packs it shadows                                                                                                  |
| `/rdplserver unused`                    | 3     | Files in the server's packs that nothing has asked for                                                                                                        |
| `/rdplserver config unused`             | 3     | Option files in `rdploader/config` that no installed pack defines any more                                                                                    |
| `/rdplserver config prune`              | 3     | Delete those files                                                                                                                                            |
| `/rdplserver dumpregistry`              | 3     | Writes every block and item id, with block states and default components, to `rdpl-registry.txt` in the server's folder, and replies with the path and counts |
| `/rdplserver pixelmap <namespace:path>` | 3     | What a pixel map came out as                                                                                                                                  |

`/rdplserver reload` now also reloads spawn locks and recipe locks.

#### World and generation

*server commands*

| Command                                   | Level | What it does                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| ----------------------------------------- | ----- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdplserver oregen`                      | 3     | Running totals of ore generation that was blocked, per mod and type                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `/rdplserver generators`                  | 3     | Running totals of world generators that were blocked, per mod and type                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `/rdplserver biome list [all]`            | 3     | Every biome that can generate on the server, with its number, id and name; `all` includes the ones nothing can generate                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `/rdplserver biome`                       | 3     | The biome you are standing in and what the pack does with it: its id, number and name, whether `blockBiomes` is `true` and which world template is active, and the ground, the block under it and the stone at y 40                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `/rdplserver biome here [player]`         | 3     | The biome you, or the player named, are standing in: its name, id and number. The console names a player                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `/rdplserver biome find <name>`           | 3     | The nearest place within 6400 blocks where a biome matching that id or shown name generates: its coordinates and the distance from where it is run. Says so when none is that close, or when the name matches no biome. `/rdpl biome find` forwards to it                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `/rdplserver dimensions`                  | 3     | Every dimension, including the ones packs added                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `/rdplserver vein <entry> [radius]`       | 3     | Where a `vein` shaped worldgen entry has its veins seeded within that many chunks (1 to 64, default 8) of where it is run, nearest first, whether or not those chunks exist yet. `/rdpl vein` forwards to it                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `/rdplserver tree <x> <y> <z> [grow [n]]` | 3     | With no `grow`, prints the growing tree at that base or sapling, or at any block that tree placed: its rule or sapling, the picked shape with its turn and mirror, step so far out of the total, height and width of the final shape, phase, mode, progress toward the next step, age, the last reason it did not grow, how many blocks it owns and has lost, and how many logs sit loose from the trunk (0 when it is sound). A felled tree says how many leaves it still has to release. Says `no tree at x y z` when there is none. `grow n` (1 by default, at most 64) runs n steps at once, sapling stages first, with no chance, light or condition test; room is still checked. On a matched sapling with `trees` and no tree yet, the first `grow` starts it |

#### Gate commands

*server commands*

| Command                                   | Level | What it does                                                |
| ----------------------------------------- | ----- | ----------------------------------------------------------- |
| `/rdplserver gate`, `gate list`           | 3     | Every gate, its dimension, its scope and whether it is open |
| `/rdplserver gate check <player>`         | 3     | Which gates a player has passed                             |
| `/rdplserver gate grant <player> <gate>`  | 3     | Open a gate for a player                                    |
| `/rdplserver gate revoke <player> <gate>` | 3     | Close one again                                             |

#### Synced data commands

*server commands*

`<target>` is `world`, or a player: a name, or a selector that picks one player. `<name>` is the value's name. Each command answers in chat, and a set that the rules refuse says so there and in the log.

| Command                                               | Level | What it does                                                                                                                                                                |
| ----------------------------------------------------- | ----- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdplserver data set <target> <name> <value>`        | 2     | Sets a declared value, of the type it was declared with. The text can hold spaces                                                                                           |
| `/rdplserver data set <target> <name> <type> <value>` | 2     | Sets a value naming its type, `text`, `number` or `bool`. A name with no file needs the type, and one with a file needs its own type. A bool is `true`, `false`, `1` or `0` |
| `/rdplserver data add <target> <name> <amount>`       | 2     | Adds a number to a number value, starting from its default or 0. A value that is not a number is refused                                                                    |
| `/rdplserver data remove <target> <name>`             | 2     | Removes the value, so its default, or nothing, shows again                                                                                                                  |
| `/rdplserver data get <target> <name>`                | 2     | Says what a read gives: for a player their own value, then the world's, then the default; for the world its value, then the default                                         |
| `/rdplserver data list [target]`                      | 2     | Lists the values set for a target, the world when left out. Defaults are not listed                                                                                         |
| `/rdplserver data team <team> set <name> <value>`     | 2     | Sets a declared value for a team, of the type it was declared with. A team that does not exist is refused                                                                   |

#### Portway commands

*server commands*

| Command                                                       | Level | What it does                                                                                                                       |
| ------------------------------------------------------------- | ----- | ---------------------------------------------------------------------------------------------------------------------------------- |
| `/rdplserver portway list <player>`                           | 2     | The stops on a player's list                                                                                                       |
| `/rdplserver portway grant <player> <x> <y> <z> [dimension]`  | 2     | Adds the portway at that position to a player's list. The dimension is the sender's when left out                                  |
| `/rdplserver portway forget <player> <x> <y> <z> [dimension]` | 2     | Removes one stop from a player's list                                                                                              |
| `/rdplserver portway forget <player> all`                     | 2     | Empties a player's list                                                                                                            |
| `/rdplserver portway forget <player> network <name>`          | 2     | Removes the stops of one network                                                                                                   |
| `/rdplserver portway send <player> <x> <y> <z> [dimension]`   | 2     | Sends a player to the portway there, with carrying, sounds, particles and the arrive card, and without the gate, price or cooldown |
| `/rdplserver portway cooldown <player> <seconds>`             | 2     | Sets how long a player must wait before the next trip. `0` clears it                                                               |

#### Pregeneration commands

*server commands*

| Command                       | Level | What it does                                                                                                               |
| ----------------------------- | ----- | -------------------------------------------------------------------------------------------------------------------------- |
| `/rdplserver pregen <radius>` | 3     | Make every chunk within that many chunks of where it is run. See [Pregeneration](07-generating-the-world.md#pregeneration) |
| `/rdplserver pregen status`   | 3     | How far along a run is                                                                                                     |
| `/rdplserver pregen stop`     | 3     | End it                                                                                                                     |

#### Players, teams and rounds

*server commands*

| Command                                                                                  | Level | What it does                                                                                                                                                                                                                                                                                                                                                                                          |
| ---------------------------------------------------------------------------------------- | ----- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdplserver intro [player]`, `intro now`, `intro <player> now`                          | 0     | Let the world intro play again on the next join, or with `now` play it at once, the way the script call `rdpl.playIntro()` does. With no player it is you, and any player may run it. Naming another player needs level 3. `now` does nothing for a player on a vanilla client, one already reading the intro, or one with no page for them. It is refused when no pack has an intro                  |
| `/rdplserver sneak [on\|off]`                                                            | 0     | Switch sneak growth off or on for yourself where the environment has `growth.sneak.toggle` (no word flips it); anywhere else it only says the effect is off. Any player may run it                                                                                                                                                                                                                    |
| `/rdplserver team`, `team join [name]`, `team leave`, `team vote <player>`, `team claim` | 0     | The sides a pack has fielded and the ways onto and off them, offered only while a pack fields sides, see [Teams](08-game-modes.md#teams)                                                                                                                                                                                                                                                              |
| `/rdplserver round start`, `round reset`, `round vote yes`, `round vote no`              | 0     | Start a round the pack holds in a lobby, reset a running round or call a vote to, and vote in one, as the pack's scoring allows, and only a player starts one; offered to players only while a pack keeps score, see [Scoring](08-game-modes.md#scoring)                                                                                                                                              |
| `/rdplserver card <rule> [players]`                                                      | 2     | Show a [card rule](08-game-modes.md#cards) to the players named, or to yourself, by its id or file name. `when`, `repeat` and `cooldown` are skipped                                                                                                                                                                                                                                                  |
| `/rdplserver card <rule> [players] key=value...`                                         | 2     | As the command above, and each `key=value` replaces `{key}` in the card's title and lines. Words after a pair without `=` belong to its value                                                                                                                                                                                                                                                         |
| `/rdplserver talk <number>`                                                              | 0     | Pick a reply by its number in the dialog that is open. A vanilla client's clickable replies run it. [Dialogs](08-game-modes.md#dialogs)                                                                                                                                                                                                                                                               |
| `/rdplserver talk open <targets> <dialog> <npc>`                                         | 2     | Open a dialog for the players named, with the entity named as the speaker, by the dialog's id or file name. The speaker must be in the player's world and within 8 blocks. [Dialogs](08-game-modes.md#dialogs)                                                                                                                                                                                        |
| `/rdplserver raid <raid> [player or x y z]`                                              | 3     | Start the named [raid](08-game-modes.md#raids) at a player, at a position or, with neither, at yourself, with no village needed. Refused while another raid is underway within `reach`                                                                                                                                                                                                                |
| `/rdplserver raid <raid> base [player]`                                                  | 3     | Start the named raid at the base of a player or, with none, your own, found as [Raids on bases and players](08-game-modes.md#raids-on-bases-and-players) describes. Refused when no base qualifies or a raid is already underway on that player's base                                                                                                                                                |
| `/rdplserver raid <raid> player <player>`                                                | 3     | Start the named raid at that player, wherever they stand. Refused when a raid is already underway on that player                                                                                                                                                                                                                                                                                      |
| `/rdplserver season <dimension> [name]`                                                  | 2     | Shows the dimension's current [season](06-the-world.md#seasons) with its day and its place in the year. With a name it moves the dimension's clock to the first day of that season: a dimension on `ownDay` changes only its own day count, one on `worldTime` moves the overworld's day count and so every dimension on that clock, and one on `totalTime` refuses, since that clock cannot be moved |
| `/rdplserver team members [side]`                                                        | 0     | The players on each side, or on the one named, in the side's color. A side with nobody says so                                                                                                                                                                                                                                                                                                        |
| `/rdplserver round scores`                                                               | 0     | Each side's score this round, one line per side in its color, listing every score objective of the round                                                                                                                                                                                                                                                                                              |
| `/rdplserver locks [player]`                                                             | 3     | Prints which [item lock](04-crafting-loot-and-trade.md#item-locks) groups are open for the player and how many recipes the [recipe locks](04-crafting-loot-and-trade.md#recipe-locks) bar from them (the first ten by name). Says so when no locks are defined                                                                                                                                        |
| `/rdplserver weight [player]`                                                            | 3     | Prints the player's carried weight, limit, tier and movement speed, or says item weights are off                                                                                                                                                                                                                                                                                                      |
| `/rdplserver weight held`                                                                | 3     | Prints the weight of the item in your main hand: each, the whole stack, and the item alone when it is a container that counts its contents                                                                                                                                                                                                                                                            |
| `/rdplserver scriptdata list world`                                                      | 3     | Lists the keys of the world's [script data](09-control-1.md#scripting). Says so when it is empty                                                                                                                                                                                                                                                                                                      |
| `/rdplserver scriptdata list player <player>`                                            | 3     | Lists the keys of that online player's script data                                                                                                                                                                                                                                                                                                                                                    |
| `/rdplserver scriptdata list team <team>`                                                | 3     | Lists the keys of that team's script data. The team must be one a pack defines                                                                                                                                                                                                                                                                                                                        |
| `/rdplserver scriptdata get <world, player <player> or team <team>> <key>`               | 3     | Prints the value of one key: text, a number or true or false. Refused when the key is not set                                                                                                                                                                                                                                                                                                         |
| `/rdplserver scriptdata remove <world, player <player> or team <team>> <key>`            | 3     | Removes one key. Refused when the key is not set                                                                                                                                                                                                                                                                                                                                                      |
| `/rdplserver scriptdata clear <world, player <player> or team <team>>`                   | 3     | Removes every key of that scope                                                                                                                                                                                                                                                                                                                                                                       |
| `/rdplserver diet <player> [get]`                                                        | 3     | Prints how many different foods the player has in the diet memory and how many foods they have ever eaten. Refused when no pack defines a [diet](04-crafting-loot-and-trade.md#food-variety)                                                                                                                                                                                                          |
| `/rdplserver diet <player> reset`                                                        | 3     | Clears the player's eaten foods back to the starting state, then prints the new counts                                                                                                                                                                                                                                                                                                                |
| `/rdplserver hearts <player> [get]`                                                      | 3     | Prints the player's current hearts and maximum health                                                                                                                                                                                                                                                                                                                                                 |
| `/rdplserver hearts <player> reset`                                                      | 3     | Puts the player's heart counters back to the starting hearts the way a round reset does: loss counters stay, the rest are cleared. Then prints the new hearts                                                                                                                                                                                                                                         |
| `/rdplserver exposure <player> [get]`                                                    | 3     | Prints each [exposure](05-creatures-and-hazards.md#exposures) with the player's current level and its highest level. Refused when no pack defines an exposure                                                                                                                                                                                                                                         |
| `/rdplserver exposure <player> reset`                                                    | 3     | Clears every exposure level and damage timer of the player. A player still standing in the source gets the level back at the next scan                                                                                                                                                                                                                                                                |
| `/rdplserver schedule list`                                                              | 3     | Lists each [schedule](05-creatures-and-hazards.md#schedules) with its id, the function it runs and when it runs next: in how many ticks, then daily for an `at` schedule, or never again for a one time schedule that has run. The id is the file's `id`, or the file's name when it has none                                                                                                         |
| `/rdplserver schedule run <id>`                                                          | 3     | Runs that schedule's function now as the server, whatever its conditions say, and leaves its timer as it was                                                                                                                                                                                                                                                                                          |
| `/rdplserver portal list <player>`                                                       | 2     | The portal the player remembers for each dimension, and the portals of each loaded dimension that the player lit                                                                                                                                                                                                                                                                                      |
| `/rdplserver portal forget <player> [dimension\|all]`                                    | 2     | Makes the player forget the remembered portal of that dimension, or of every dimension without an argument or with `all`, so the next crossing finds or builds one from scratch. The player has to be online                                                                                                                                                                                          |
| `/rdplserver portway global list`                                                        | 2     | The stops every player knows, the portways with `global` set                                                                                                                                                                                                                                                                                                                                          |
| `/rdplserver portway global forget <x> <y> <z> [dimension]`                              | 2     | Removes one stop from the shared global list; `all` and `network <name>` work in place of the position                                                                                                                                                                                                                                                                                                |
| `/rdplserver portway team <name> list`                                                   | 2     | The stops a team shares                                                                                                                                                                                                                                                                                                                                                                               |
| `/rdplserver environment [<dimension> <name>]`                                           | 2     | Switch a dimension to one of its [environments](06-the-world.md#environments), or back to its own look with `default`. On its own, it lists every dimension that has environments and the one each is using                                                                                                                                                                                           |
| `/rdplserver reset`                                                                      | 3     | Put the map back the way a round's end does: everybody is held, the entities swept, the scores wiped, `resetRuns` run, the players put at `resetSendsTo` and released, and a round opens with the starting count, as the reset settings under [Pregeneration](07-generating-the-world.md#pregeneration) describe. Not passed through from `/rdpl`                                                     |
| `/rdplserver ownership sweep [dimension]`                                                | 3     | Loads every saved chunk, one a tick, so the release or removal of gone sides' blocks reaches chunks nobody visits. With no dimension it goes through every dimension, then recounts how many blocks each owner holds and forgets gone owners that hold none; with a dimension it does that dimension only and recounts nothing. A restart carries on where it stopped                                 |
| `/rdplserver ownership status`                                                           | 3     | How far the sweep has got                                                                                                                                                                                                                                                                                                                                                                             |
| `/rdplserver ownership cancel`                                                           | 3     | Stops the sweep                                                                                                                                                                                                                                                                                                                                                                                       |
| `/rdplserver claim`                                                                      | 0     | Claims the chunk you stand in, for your team or for yourself as `claimWho` says. Needs `command` in `methods`; the level is `commandLevel`                                                                                                                                                                                                                                                            |
| `/rdplserver claim <radius>`                                                             | 0     | Claims every free chunk in a square of that many chunks around you, up to `commandRadius`. Taken chunks are skipped and counted in the reply, and the whole command is refused when the square would pass the limit                                                                                                                                                                                   |
| `/rdplserver claim for <team or player>`                                                 | 2     | Claims the chunk you stand in for another team or player, skipping the limit, `mustTouch`, `minDistance` and `spawnRadius`. Needs `opLevel` as well as the command's level                                                                                                                                                                                                                            |
| `/rdplserver unclaim`                                                                    | 0     | Releases the chunk you stand in, if it is yours. Ops may release another owner's chunk this way                                                                                                                                                                                                                                                                                                       |
| `/rdplserver unclaim <radius>`                                                           | 0     | Releases your chunks in a square of that many chunks around you                                                                                                                                                                                                                                                                                                                                       |
| `/rdplserver unclaim all`                                                                | 0     | Releases every chunk your team, or you, hold                                                                                                                                                                                                                                                                                                                                                          |
| `/rdplserver claims`                                                                     | 0     | Lists your claims by dimension and chunk, grouped into runs, with the count and the limit                                                                                                                                                                                                                                                                                                             |
| `/rdplserver claims <team or player>`                                                    | 2     | Lists another owner's claims. Needs `opLevel`                                                                                                                                                                                                                                                                                                                                                         |

#### Going to places

*server commands*

| Command                             | Level                | What it does                                                                                                                                                                                                                                                                                                        |
| ----------------------------------- | -------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdplserver locate <name>`         | 3                    | The nearest structure a pack placed under that `locateAs` name                                                                                                                                                                                                                                                      |
| `/rdplserver goto <structure>`      | `gotoLevel`, `3`     | Take you to the nearest one nobody has been to yet, looking without generating the land on the way. A place a pack registered with `locateAs` is the nearest one placed, visited or not. `temple` means every scattered feature: desert and jungle temples, witch huts and igloos. Refused while land is being made |
| `/rdplserver goto <structure> next` | `gotoNextLevel`, `3` | Take you onward to the closest one you have not been taken to this session, whether or not it has been visited before. One within eight chunks of you is passed over; for a pack's place it is the nearest more than 128 blocks away                                                                                |
| `/rdplserver goto <structure> back` | `gotoBackLevel`, `3` | Take you to the one before it, stepping back through where this session has sent you                                                                                                                                                                                                                                |
| `/rdplserver goto <biome>`          | `gotoLevel`, `3`     | Take you to the nearest place in that biome, named by its id such as `minecraft:river`, landing on its surface; `next` and `back` work as for a structure. A function or command block may run any `goto` at level 2                                                                                                |

#### Games

*server commands*

| Command                                                    | Level      | What it does                                                                                                                                |
| ---------------------------------------------------------- | ---------- | ------------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdplserver game coin`                                    | 0          | Flip a coin. Heads counts as 1, tails as 0                                                                                                  |
| `/rdplserver game die <sides>`                             | 0          | Roll one die of 2 to 1000 sides                                                                                                             |
| `/rdplserver game die <name>`                              | 0          | Roll a [pack die](08-game-modes.md#dice-and-decks) by its weights                                                                           |
| `/rdplserver game dice <roll>`                             | 0          | Roll up to 100 dice and add them up, such as `2d6`, `d20` or `3d8-2`. Each die is shown                                                     |
| `/rdplserver game advantage [roll]`, `disadvantage [roll]` | 0          | Roll twice and keep the higher, or the lower, total. The roll is `1d20` when left off                                                       |
| `/rdplserver game pick player`                             | 0          | Pick one online player at random                                                                                                            |
| `/rdplserver game pick team [team]`                        | 0          | Pick one scoreboard team at random, or one online member of the team named                                                                  |
| `/rdplserver game deck draw <name>`                        | 0          | Draw a card from what is left of a pack deck                                                                                                |
| `/rdplserver game deck left <name>`                        | 0          | How many cards the deck has left                                                                                                            |
| `/rdplserver game deck shuffle <name>`                     | 2          | Put every card back                                                                                                                         |
| `/rdplserver game teamroll [roll]`                         | 0          | Everyone on the sender's side rolls and the highest wins, a tie drawn. With no teams the sender rolls alone                                 |
| `/rdplserver game tiebreak [objective]`                    | 2          | Draw one of the sides level at the top of an objective: the one named, else the first scoring objective with `tiebreak`, else the first     |
| `/rdplserver game board list`                              | 0          | Every board in the world, with its game, position and state                                                                                 |
| `/rdplserver game board start <game> <board> [x y z]`      | 2          | Set a board up where the sender stands, or at the position given, and place its pieces                                                      |
| `/rdplserver game board end <board>`                       | 2          | Remove a board and its pieces                                                                                                               |
| `/rdplserver game board show <board>`                      | 0          | The position as letters, rank by rank, with who holds each side, its time and whose move it is                                              |
| `/rdplserver game board move <board> <from> <to> [piece]`  | 0          | Move a piece by square names, such as `e2 e4`, with the piece a promotion becomes                                                           |
| `/rdplserver game board resign <board>`                    | 0          | Give the game up                                                                                                                            |
| `/rdplserver game board draw <board>`                      | 0          | Offer a draw, or accept the other side's offer                                                                                              |
| `/rdplserver game board takeback <board>`                  | 0          | Ask to undo the last move, or agree to the other side's request                                                                             |
| `/rdplserver game board ai <board> <side> <level>`         | 2          | Have the computer play a side at a level from 1 to 4, or 0 to hand it back                                                                  |
| `/rdplserver game <roll> store <objective>`                | the roll's | Writes the roll's number to the sender's own score on that objective                                                                        |
| `/rdplserver game <roll> audience <who>`                   | the roll's | Overrides the pack's default audience for that roll, as described below the table                                                           |
| `/rdplserver game last [count]`                            | 0          | The latest rolls, newest first: 10, or the count given up to 50                                                                             |
| `/rdplserver ender <player> list`                          | 3          | Lists the slots in the player's [ender store](03-blocks-and-items-1.md#containers), online or not                                           |
| `/rdplserver ender <player> give`                          | 3          | Moves the item stack in your main hand into the player's ender store, merging into matching stacks first, and says so when there is no room |
| `/rdplserver ender <player> take <slot>`                   | 3          | Moves the stack in that slot (counting from 1) into your inventory; what does not fit stays in the slot                                     |
| `/rdplserver ender <player> clear [slot]`                  | 3          | Empties that slot, or the whole store without a slot                                                                                        |
| `/rdplserver game pass`                                    | 0          | End the sender's side's turn early where a score file takes turns. From a command block or the console it ends whoever's turn it is         |

Any roll can end with `store <objective>`, which writes its number to the sender's own score on that objective, and `audience <who>`, which overrides the pack's default: `self`, `team` (the sender's side, or the sender alone with no teams), `all`, `radius <blocks>` (players in the same world within that distance) or `silent`, which only stores. `/rdpl game` is passed through to it.

### Who may use goto

*commands*

**Opening `goto` up.** Every part of `/rdplserver` needs an operator, level 3, except `intro`, `team` and `round`, which any player may run, as 1.12.2 has them, and `game`, whose parts carry [levels of their own](#who-may-use-game). The three `goto` forms are the one thing a pack decides: each carries a permission level of its own that a pack may lower, separately from the other two and from the rest of the command. A pack that wants `reset` reachable by players puts it on a command block or in a function, which runs at level 3.

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "gotoLevel": 3,
    "gotoNextLevel": 2,
    "gotoBackLevel": 3,
    "gotoPlaceLevels": ["Crypt=2", "Stronghold=0", "Mansion=4"],
    "locateLevel": 3
  }
}
```

`locateLevel` sits in the same group and decides who may run the vanilla `/locate`. The default `2` is vanilla's own, so nothing changes until a pack sets it. `0` lets any player run it, `3` leaves it to operators, and `4` limits it to operators of level 4.

| Setting           | What it governs                     |
| ----------------- | ----------------------------------- |
| `locateLevel`     | The vanilla `/locate`               |
| `gotoLevel`       | `goto <structure>`                  |
| `gotoNextLevel`   | `goto <structure> next`             |
| `gotoBackLevel`   | `goto <structure> back`             |
| `gotoPlaceLevels` | One named place, in all three forms |

The value is the permission level a sender needs. `3` (operator) is the default. `2` also admits command blocks, so a pack can put a jump on a button or pressure plate without exposing the rest of `/rdplserver`. `0` opens it to any player. The three settings are independent: for example, `next` open to command blocks for a village tour while `back` stays operator-only. A value below 0 counts as 0 and one above 4 as 4, and an operator is always offered `goto` itself, whatever the settings say.

`gotoPlaceLevels` overrides the three settings for single places, as `name=level` entries, as in the example above. The name is whatever you would type after `goto`: a vanilla one such as `village` or `mansion`, or a name registered with `locateAs` on an imprint entry. Matching ignores case. A level of `4` is above operator and closes that place to everyone, the way to hide one place while the rest of `goto` is open. Portways are not places for `goto`: travel between portways follows the portway's own keys, and `gotoPlaceLevels` does not apply to it.

An entry sets one level for all three forms of that place. An unlisted place falls back to the three settings above, and an unregistered name never matches. Tab completion follows the same rules, so after `goto` a sender is offered only the places they may actually be carried to.

These sit in the `commands` group, so `control.commands` in the config decides whether a pack may set them at all, and `off` there keeps everything at operator whatever a pack asks for.

### Who may use game

*commands*

Each part of `game` carries a level of its own: 0 for every roll, and 2 for `deck shuffle`, `tiebreak`, `board start`, `board end` and `board ai`. `gameLevels` changes any of them, as `part=level` entries where the part is what follows `game`.

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "gameLevels": ["coin=0", "deck draw=0", "deck shuffle=3", "tiebreak=4"]
  }
}
```

| Setting      | What it governs                                                                                                                                                                                                  |
| ------------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `gameLevels` | One part of `game`: `coin`, `die`, `dice`, `advantage`, `disadvantage`, `pick`, `deck draw`, `deck shuffle`, `deck left`, `teamroll`, `tiebreak`, `last`, `pass` or `board` and its action, such as `board move` |

The scale is the one `goto` uses, and `4` closes a part to everyone. Tab completion offers only the parts a sender may run. `gameLevels` sits in the `commands` group with the `goto` settings.

### Pack commands

*commands*

`<namespace>/commands/*.json`

The file name is yours to choose and several files stack. A file adds one slash command that anyone allowed by `permission` can type, with typed arguments, and runs a function when it is used. The function runs as the player who typed the command, with permission level 2 for the commands inside it and no chat output, or as the server when the command comes from the console or a command block. Commands are added when the server registers its commands.

```json
{
  "name": "giveruby",
  "permission": 2,
  "args": [
    { "name": "who", "type": "player", "optional": true },
    { "name": "count", "type": "int", "optional": true, "default": "1" },
    { "name": "note", "type": "text", "optional": true }
  ],
  "runs": "mypack:giveruby"
}
```

and the function `mypack/functions/giveruby.mcfunction`:

```
$give $(who) mypack:ruby $(count)
$say Gave $(count) ruby to $(who): $(note)
```

| Key               | Required                              | Value                | Default       | What it does                                                                                                                                                         |
| ----------------- | ------------------------------------- | -------------------- | ------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`            | no                                    | text                 | the file name | The word typed after the slash: lowercase letters, digits and underscores. Anything else is logged and the file ignored. So is a name another command already uses   |
| `runs`            | one of `runs`, `script`, `scriptFile` | function id          | none          | The function to run. A file with none of the three is ignored and the log says so. A function no pack provides is logged each time the command is used               |
| `permission`      | no                                    | int `0` to `4`       | `2`           | The permission level needed. `0` lets every player use it, `2` also admits command blocks, `3` is an operator. A number outside `0` to `4` is logged and `2` is used |
| `args`            | no                                    | list of objects      | none          | The arguments, in the order they are typed. See below                                                                                                                |
| `requires`        | no                                    | list of mod ids      | none          | The file is skipped unless every one is loaded. `config:` and `file:` entries work as they do everywhere else                                                        |
| `script`          | one of `runs`, `script`, `scriptFile` | text                 | none          | Inline JavaScript to run instead of a function                                                                                                                       |
| `scriptFile`      | one of `runs`, `script`, `scriptFile` | path                 | none          | A path under `scripts/` in the same namespace, ending in `.js`                                                                                                       |
| `side`            | no                                    | `server` or `client` | `server`      | `client` makes a command that runs on the player's own game, see below                                                                                               |
| `show`, `hide`    | no                                    | list of HUD file ids | none          | `side` `client` only: HUD elements to show or hide                                                                                                                   |
| `sound`           | no                                    | sound event id       | none          | `side` `client` only: sound to play                                                                                                                                  |
| `volume`, `pitch` | no                                    | number               | `1.0`         | `side` `client` only: how the sound plays                                                                                                                            |

A command file needs exactly one of `runs`, `script` and `scriptFile`, except a client command with `show`, `hide` or `sound`, which needs none. A file with none of them is otherwise ignored, and so is one with more than one, and the log says so. A script command gets each argument as a variable of the same name: a whole number for `int`, a decimal number for `number`, text for the rest, and nothing when the argument was left off or is not a number. No argument may be named `rdpl` or `sender`, because the script gets those two as well. `sender.reply(text)` answers whoever used the command, `sender.getName()` is its name, `sender.isPlayer()` tells whether it is a player and `sender.player()` is that player, or nothing. A script that fails, does not compile or runs past the limit makes the command answer `The command /<name> failed; the server log names the script`, and the script is not turned off.

```json
{
  "name": "greet",
  "permission": 0,
  "args": [{ "name": "who", "type": "player", "optional": true }],
  "scriptFile": "scripts/greet.js"
}
```

```js
sender.reply("Hello " + who);
```

Each argument:

| Key        | Required | Value                                       | Default  | What it does                                                                                                                                                                                                                                                                                                             |
| ---------- | -------- | ------------------------------------------- | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `name`     | yes      | text                                        |          | The name the function uses, `$(name)`, in lowercase letters, digits and underscores. An argument without a usable name, or a second one with the same name, is logged and left out                                                                                                                                       |
| `type`     | no       | `player`, `int`, `number`, `string`, `text` | `string` | `player` is the name of a player who is online, tab completed. `int` is a whole number and `number` any number. `string` is one word. `text` is the rest of the line, spaces included, and can only be the last argument, otherwise the log says so and it is a `string`. An unknown type is logged and `string` is used |
| `optional` | no       | boolean                                     | `false`  | `true`: the player may leave it off. A required argument written after an optional one is logged and made optional too                                                                                                                                                                                                   |
| `default`  | no       | text                                        | empty    | What the function gets when an optional argument is left off. A `player` argument left off is the player who typed the command, or a wrong usage message for the console, and ignores `default`                                                                                                                          |

Typing too few arguments, or too many when the last one is not `text`, shows the usage line, such as `/giveruby [who] [count] [note]`, with required arguments in angle brackets and optional ones in square brackets. A `string` or `text` value that starts with `@` or holds one of `{ } " \` or a line break is refused with the usage line, so a player cannot slip a selector or extra command text into the function. A `number` is passed on written out in plain digits. Arguments are real command arguments, so the player sees them while typing and a value that does not fit is refused before the function runs. The function receives them as macros: write each line that uses one with a `$` at the start, such as `$say Welcome $(who)`, and `$(who)` is replaced by the value. A line without `$` is run as it is, and `$(name)` stays as written. A function that no longer parses once the values are in is logged and nothing is run.

A client command runs on the player's own game, so anyone may use it and `permission` does not limit it. It cannot use `runs`. One that shares a server command's name drops out of tab completion after a reload until the server sends its commands again.

```json
{ "name": "bars", "side": "client", "hide": ["mypack:mana"], "sound": "minecraft:block.note_block.pling" }
```

With a script, the script runs first, in the client's script object `rdpl` with `player` and the arguments, so it can use `rdpl.chat(text)`, `rdpl.stage(tag)`, `rdpl.season()` and `rdpl.weight()`. A `"cancel"` result skips the `show`, `hide` and `sound` of the file. A server command that uses any of `show`, `hide`, `sound`, `volume` or `pitch` is logged and ignored. Under `vanillaClients` there are no client commands.

### Command guards

*commands*

`<namespace>/command_guards/*.json`

The file name is yours to choose, only the folder is read, and several files stack. A guard stops a player from using a command, from the game or from another mod, while a condition holds. It is read at startup and again by `/rdplserver reload`.

```json
{
  "guard": "home",
  "unless": { "advancement": "mypack:first_camp" },
  "message": "Build a camp before you use /home"
}
```

| Key       | Required | Value            | Default                        | What it does                                                                                                                                                                                                                  |
| --------- | -------- | ---------------- | ------------------------------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `guard`   | yes      | command name     |                                | The command to stop, written without the slash, such as `home` or `tp`. An alias of the command counts too. A file with no name is ignored. `rdpl` and `rdplserver` cannot be guarded and the file is ignored with a log line |
| `when`    | no       | object           | always                         | The guard stops the command only while these conditions hold. The same keys as a card's [When](08-game-modes.md#when)                                                                                                         |
| `unless`  | no       | object           | none                           | The guard lets the command through while these conditions hold, and stops it otherwise. The same keys as `when`                                                                                                               |
| `message` | no       | lang key or text | vanilla's unknown command text | Shown in red to the player who is stopped. Text with no space that contains a dot is read as a lang key, anything else is shown as it is                                                                                      |

A command is stopped when `when` holds, or is not given, and `unless` does not hold, or is not given. A file with neither key stops the command for everyone, and the log warns about it. An empty `when` or `unless` is logged and ignored. Guards apply to players only: the console and command blocks are never stopped, and the log notes each stop with the file, the command and the player. The first guard that stops a command is the only one that speaks. For `unless`, give the condition the player must meet to use the command, for `when`, the condition under which it is closed.

## Good to know

*reference*

- KubeJS and CraftTweaker run after RDPL, so their changes still win.
- Recipes, loot tables, advancements and functions are the game's own data files here, so `/reload` picks up an edit and `/rdpl reload` a new file. Recipe swaps and craft rules are read with the recipes, so `/reload` picks up a change to them too.
- When two packs use the same name for something, the last pack wins, and the log says `<kind> '<name>' from <later> replaces the one from <earlier>, the last pack wins`.
- A `mod_event` or `hook` script entry that cancels stops the entries after it, as every other script event does. `stopOnCancel` in the `scripts` config category: `false` runs them all and cancels when any of them cancelled.
- A structure that has already generated stays loaded until you leave the world.
- Filename case matters. If your file's capitalization doesn't match what the game asked for, RDPL still loads it but warns you, because on Linux it wouldn't be found at all.
- Put a `pack.png` in `rdploader` to give the pack an icon. Without one it shows the RDPL icon.
- The folder can be moved or renamed with the `rootDirectory` option in `config/resourcedatapackloader-common.toml`. An absolute path works too, and it needs a restart.
- A model naming a finished vanilla model inherits vanilla's textures too. Parent models such as `cube_all` and `cross` take their textures from the model that names them and are fine.
- The game's telemetry is off while `privacy` in the `tweaks` category is `true`, which it is by default: no telemetry event is sent or logged. With `privacy` at `false`, the game sends telemetry as it normally does.
- The secure-chat warning toast is hidden by default through `hiddenToasts`, so joining a server that does not enforce secure chat shows nothing. Its id, `unsecure_server_warning`, shows before a server's list arrives, so each player's own `hiddenToasts` setting decides it.
- A changed pack option is remembered by the world it changes; when the change leaves content the world holds unregistered, the world is backed up to the game's `backups` folder before it is opened again, and stays closed if that backup fails.

## When something doesn't work

*reference*

**Check `logs/rdpl.log` first.** Everything RDPL does goes there rather than the main log. Advancements, loot tables, recipes, functions, structures and every piece of content are logged with the pack they came from, and anything malformed is logged with the reason.

**Errors are reported to ops.** When a pack causes an error while loading or running (a file that does not parse, a script that fails, a recipe or loot table that is malformed), every online operator (permission level 2 or higher) gets one chat line, "<pack> had errors, check rdpl.log for more information". An operator who is offline gets it the next time they log in. Each pack is reported once per reload, and the same line goes to `logs/latest.log` shortly after the server has started. The line says which pack to look at; `rdpl.log` says what is wrong.

**Textures and other assets are different.** They're requested far too often to log individually, so instead `/rdpl unused` lists the files in your packs that nothing has asked for. Run it once the game has finished loading. A file with the right path is always requested, so anything listed is usually a typo, but bear in mind some files only load when they're needed, such as languages other than the one you play in.

**A zip without an `assets` or `data` directory inside it is skipped,** and so is any folder in `rdploader`, and the log says so. A zip whose top level is one folder wrapping them is skipped the same way.

**`/rdpl which minecraft:textures/block/stone.png`** tells you exactly which pack is serving a file and what it's shadowing.

**A pack written for 1.12.2 is read through the forward port.** See [Packs written for 1.12.2](02-how-packs-work.md#packs-written-for-1122); the log names every file it moved, left out or could not carry.

## Bonus: vanilla tweaks

*reference*

Small changes to how vanilla behaves, each switched in the `tweaks` config category.

| Option                 | Default | What it does                                                                                                                                                                   |
| ---------------------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `promptLeafDecay`      | `true`  | `true`: Leaves that lose their tree decay within a second instead of waiting on random ticks. `false`: Leaves wait on random ticks, as vanilla does                            |
| `lenientPaths`         | `true`  | `true`: Paths can be made under a block and stay there when one is placed above. `false`: A path turns to dirt when a block is placed above it, as vanilla does                |
| `unbreakableSpawners`  | `false` | `true`: Mob spawners cannot be mined or blown up. Creative mode still removes them. Needs a restart. `false`: Spawners can be mined and blown up, as in vanilla                |
| `experimentalWarning`  | `false` | `true`: Shows the game's experimental settings warning when a world is made or opened. `false`: The warning is answered as if you had clicked proceed                          |
| `privacy`              | `true`  | `true`: Disables the game's telemetry; see [Good to know](#good-to-know). `false`: Telemetry is left as the game has it                                                        |
| `hideRecipeBookButton` | `false` | `true`: Removes the Recipe Book button from the inventory and crafting table screens and keeps the panel closed there. `false`: The button and panel stay as the game has them |
| `darkSplash`           | `true`  | `true`: Dark loading screen with the pack loader's logo; the game's Monochrome Logo option is turned on for the next start. `false`: The loading screen is the game's own      |

Eight more sit in the `content` category rather than `tweaks`:

| Option                       | Default | What it does                                                                                                                                                                  |
| ---------------------------- | ------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `cactusMaxHeight`            | `3`     | How tall vanilla cactus grows                                                                                                                                                 |
| `caneMaxHeight`              | `3`     | How tall vanilla sugar cane grows                                                                                                                                             |
| `fluidRules`                 | `true`  | `true`: Reads `fluid_rules/*.json`, which attach reactions to vanilla water and lava. `false`: Those files are not read, and no reaction is attached to vanilla water or lava |
| `fluidReactionsPerChunk`     | `16`    | Reaction points a chunk may spend per tick. A block change costs 1, a function 4 and an explosion 16                                                                          |
| `fluidReactionsPerDimension` | `256`   | Reaction points a dimension may spend per tick, across all its chunks                                                                                                         |
| `fluidWatched`               | `4096`  | Most fluid contacts kept on watch per dimension, for reactions held back by the budget or set to recheck on an interval                                                       |
| `shovelPaths`                | `true`  | `true`: A shovel turns blocks marked `behavesAs` path into a path, and sneaking reverts one. `false`: A shovel does not make paths                                            |
| `hoeTilling`                 | `true`  | `true`: A hoe tills blocks marked `behavesAs` till. `false`: A hoe does not till them                                                                                         |

**None of this reaches a pack.** These options only change Minecraft's own cactus, cane, leaves and paths. A block your pack defines with `"type": "cane"` carries its own `growth` section and grows to whatever height you gave it, whatever else is installed.

### Unbreakable spawners

*bonus: vanilla tweaks*

`unbreakableSpawners` gives the mob spawner block bedrock's numbers, an unbreakable hardness and an explosion resistance nothing survives. A player cannot mine one however good the pickaxe, and neither creepers, TNT, nor a pack entity that `explodes` will take one out. Creative mode still removes them, exactly as it still removes bedrock, so a pack author is never locked out of their own build. It requires a restart, since the block's numbers are set as it registers.

**It is the block, not the spawner.** There is no per-spawner switch. The option changes `minecraft:spawner` itself, so it reaches every spawner in the world at once: the vanilla structures that place one, any a mod places, and any your own packs place. A spawner inside one of your `.nbt` templates, placed by an `imprint` entry, is an ordinary spawner block carrying its own block entity, so it is covered the moment `unbreakableSpawners` is `true`.

## Keys that did not carry forward

*reference*

What a 1.12.2 pack can write that this version does not read, and why. A pack that writes one still loads; the key does nothing. A row that says *not carried yet* was added to 1.12.2 after that part was ported and is still to come forward. Every other row cannot, or need not, come forward on this engine. A row marked *from 26.3* is what a 26.3 pack can write that the older format cannot hold, one marked *to 26.3* is what an older pack can write that 26.3 cannot, and one marked *from 26.4.1* is what a 26.4.1 pack can write that 26.3 and older cannot hold, and one marked *to 26.4.1* is what an older pack can write that 26.4.1 cannot; the log names each one as it is dropped. The table is kept current as the lines move.

`<namespace>/blocks/*.json`

```json
{
  "type": "basic",
  "meta": 0,
  "oreDict": "oreRuby",
  "modelMeta": 0,
  "variants": { "ruby_ore": { "hardness": 3.0 } }
}
```

`<namespace>/biomes/*.json`

```json
{
  "id": 5,
  "baseHeight": 0.2,
  "heightVariation": 0.1
}
```

`<namespace>/dimensions/*.json`

```json
{
  "id": 7,
  "suffix": "_ruby",
  "keepLoaded": true
}
```

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "rubicWorld": true,
    "rubicHeightLimit": 512,
    "regionCacheLimit": 64,
    "deepRavines": true,
    "oreVeins": true,
    "readCofhWorldFiles": true,
    "loadingScreenPercent": true,
    "disableOptimizations": true,
    "fixTinkersModelErrors": true,
    "modernChestPlacement": false
  }
}
```

`<namespace>/entities/*.json`

```json
{
  "entity": "minecraft:cow",
  "galacticraft": true
}
```

`<namespace>/overrides/<target>/<name>.json`

```json
{
  "harvestTool": "shears"
}
```

`<namespace>/villagers/*.json`

```json
{
  "careers": ["farmer"]
}
```

`<namespace>/trades/*.json`

```json
{
  "trades": [
    { "profession": "minecraft:farmer", "career": "farmer", "buy": { "item": "minecraft:wheat" }, "sell": { "item": "minecraft:emerald" } }
  ]
}
```

`<namespace>/gamerules/*.json`

```json
{
  "minecraft:overworld": { "gameLoopFunction": "mypack:tick" }
}
```

`<namespace>/biomes/*.json`

```json
{
  "placement": { "villageSpawn": true }
}
```

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "oreDictionary": true,
    "disableOverrides": false,
    "tolerateMissingInAdvancements": true,
    "terrainWorldTypes": ["default"],
    "terrainWorldTypesAreBlacklist": false,
    "pregenKeepLoaded": true,
    "pregenPauseAbove": 90,
    "pregenMillisPerRound": 50,
    "pregenRelightSays": "Relighting",
    "hurryWritesAbove": 100,
    "rubicWorldDimensions": ["minecraft:overworld"],
    "rubicWorldDimensionsAreBlacklist": false,
    "verticalCubeLoadDistance": 8,
    "cubeGCInterval": 20,
    "cubeGenMillisPerRound": 20,
    "cubesSentPerTick": 25
  }
}
```

| Key                                                                                                                                                                              | Where                                                                                              | Why                                                                                                                                                                                                                                                                                                                                              |
| -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | -------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `meta`                                                                                                                                                                           | blocks, items, worldgen, block drops                                                               | Ids carry no metadata since the flattening. The port runs every `name:meta` through the game's data fixers and drops the key                                                                                                                                                                                                                     |
| `oreDict`                                                                                                                                                                        | blocks, items, furnace, fuels, entity storage filters                                              | The ore dictionary is gone. The port turns it into `tags` on the convention tags, and a fuel's or a storage filter entry's into `tag`                                                                                                                                                                                                            |
| `galacticraft`                                                                                                                                                                   | entity variants                                                                                    | There is no Galacticraft for this version, so a variant has no rocket tier, fuel tank, cargo or payload to set                                                                                                                                                                                                                                   |
| `oreDictionary`                                                                                                                                                                  | settings                                                                                           | The ore dictionary is gone, so there are no ore dictionary files left to switch off. Tags do its job, and the port writes them from a pack's `oreDict`                                                                                                                                                                                           |
| `modelMeta`                                                                                                                                                                      | blocks                                                                                             | Models are generated per variant, so there is no metadata to map them by                                                                                                                                                                                                                                                                         |
| `disableOverrides`, `tolerateMissingInAdvancements`                                                                                                                              | settings                                                                                           | A data pack replaces a vanilla recipe or advancement by shipping one under the same name                                                                                                                                                                                                                                                         |
| `#CONSTANT` item names                                                                                                                                                           | recipes                                                                                            | Recipe constants lived in a 1.12.2 mod's `_constants.json`, which no pack carries and no mod of this version has. Name the item or tag the constant stood for                                                                                                                                                                                    |
| `harvestTool` other than `pickaxe`, `axe`, `shovel`, `hoe` and `sword`                                                                                                           | property overrides                                                                                 | Tools mine by block tags here, and only those five have one. A tool class a 1.12.2 mod made up has no tag to write, so the block's tools are left alone and the log says so                                                                                                                                                                      |
| `careers`                                                                                                                                                                        | villagers                                                                                          | There have been no careers since 1.14, so each career becomes a villager file of its own                                                                                                                                                                                                                                                         |
| `career`                                                                                                                                                                         | trades, entities                                                                                   | No careers; name the profession itself. A trade naming a vanilla 1.12.2 profession with its career goes to the profession that career became                                                                                                                                                                                                     |
| `gameLoopFunction`                                                                                                                                                               | game rules                                                                                         | The game rule is gone; the `#minecraft:tick` function tag runs a function every tick, and the port writes one                                                                                                                                                                                                                                    |
| `id`                                                                                                                                                                             | biomes, dimensions                                                                                 | Biomes and dimensions are known by their resource location, never by a number                                                                                                                                                                                                                                                                    |
| `suffix`, `keepLoaded`                                                                                                                                                           | dimensions                                                                                         | The save folder follows the dimension's name. Only the overworld has spawn chunks, so a dimension that must stay loaded takes a `forceload`                                                                                                                                                                                                      |
| `baseHeight`, `heightVariation`                                                                                                                                                  | biomes                                                                                             | Terrain height belongs to the noise settings, not to the biome                                                                                                                                                                                                                                                                                   |
| `placement.villageSpawn`                                                                                                                                                         | biomes                                                                                             | Villagers come with the village structure itself                                                                                                                                                                                                                                                                                                 |
| `rubicWorld`, `rubicWorldDimensions`, `rubicWorldDimensionsAreBlacklist`, `verticalCubeLoadDistance`, `cubeGCInterval`, `cubeGenMillisPerRound`, `cubesSentPerTick`              | rubic worlds                                                                                       | The rubic world was the 1.12.2 way past a 256-block world. Here a dimension's `minHeight` and `maxHeight` set its size and the chunk system streams it                                                                                                                                                                                           |
| `rubicHeightLimit`                                                                                                                                                               | rubic worlds                                                                                       | The rubic world's height ceiling went with it; a dimension's `minHeight` and `maxHeight` set its size instead, with no separate ceiling to raise                                                                                                                                                                                                 |
| `regionCacheLimit`                                                                                                                                                               | rubic worlds                                                                                       | Its cache of a rubic world's own open region files went with the rubic world; the chunk system here manages its own files                                                                                                                                                                                                                        |
| `deepRavines`, `oreVeins`                                                                                                                                                        | the deep world                                                                                     | The engine's own terrain already runs below y 0, with ravines and large ore veins of its own                                                                                                                                                                                                                                                     |
| a `fixedBiome` numbered above 39 in a customized `generatorOptions`                                                                                                              | settings                                                                                           | It names a biome this version cannot map                                                                                                                                                                                                                                                                                                         |
| `terrainWorldTypes`, `terrainWorldTypesAreBlacklist`                                                                                                                             | settings                                                                                           | World types are world presets here, and a world template names its own                                                                                                                                                                                                                                                                           |
| `lake` and `dungeon` in a superflat text                                                                                                                                         | settings, dimensions                                                                               | The game has had no water lakes since 1.18, and only the overworld's waterLakeChance brings them back. Dungeons on a flat world come with `decoration` and not on their own                                                                                                                                                                      |
| `inherit` as the `biomes` source of a `flat` or `void` dimension                                                                                                                 | dimensions                                                                                         | A flat generator holds a single biome, so such a dimension takes the one its superflat text names, or plains                                                                                                                                                                                                                                     |
| another mod's code-defined dimension in `flatBedrockDimensions` or `voidWorldDimensions`                                                                                         | settings                                                                                           | Bedrock and void are written into the generated world preset, a pack's own dimension files and, for a dimension another mod defines in a dimension file under `data/<namespace>/dimension`, a generated override of that file. A dimension another mod makes in code is out of reach: RDPL logs a warning naming it and leaves its terrain alone |
| a mod's world type, or `debug_all_block_states`, as `worldType`                                                                                                                  | settings                                                                                           | World types are world presets now, and the shaped world is built on the game's own default, large biomes, amplified or flat noise. A debug world has no terrain to shape                                                                                                                                                                         |
| `pregenKeepLoaded`, `pregenPauseAbove`, `pregenMillisPerRound`, `pregenRelightSays`, `hurryWritesAbove`                                                                          | pregeneration                                                                                      | They tuned the 1.12.2 chunk writer and relight pass. The chunk system here lights land as it makes it and writes on its own schedule                                                                                                                                                                                                             |
| `readCofhWorldFiles`                                                                                                                                                             | settings                                                                                           | CoFH World and its own file format do not exist on this engine. Translating those files into a pack, as 1.12.2 already recommended, is still the way across                                                                                                                                                                                      |
| `name:meta` in `villagePathLamp*`                                                                                                                                                | villages                                                                                           | Ids carry no metadata, so a lamp block is written with its state in brackets, and block data in braces still reads                                                                                                                                                                                                                               |
| `harvestTool` naming `shears` or a modded tool class                                                                                                                             | blocks                                                                                             | A tool here reads block tags, not a class name, so nothing answers to one. Name the modded tool's own block tag under the variant's `tags`                                                                                                                                                                                                       |
| another mod's tab label in `creativeTab`                                                                                                                                         | blocks, items, fluids                                                                              | A tab is known by its id now, so a bare label is read as a tab of the pack's own. Name the mod's tab by its id, such as `modid:main`                                                                                                                                                                                                             |
| `modernChestPlacement`                                                                                                                                                           | vanilla tweaks                                                                                     | The game has paired chests this way since 1.13: a chest joins a single chest beside it only when both face the same way, and sneaking keeps it single                                                                                                                                                                                            |
| `loadingScreenPercent`                                                                                                                                                           | settings                                                                                           | The game's own world loading screen already shows how much of the spawn area is ready                                                                                                                                                                                                                                                            |
| `disableOptimizations`                                                                                                                                                           | settings                                                                                           | It stood down the 1.12.2 pregeneration and generation optimizations, which were written for that engine and have no counterpart here                                                                                                                                                                                                             |
| `fixTinkersModelErrors`                                                                                                                                                          | settings                                                                                           | It silenced the model errors the 1.12.2 releases of Tinkers' Construct and Construct's Armory logged for every tool, part and armor piece. The fix reached into those releases, so there is nothing for it to act on here                                                                                                                        |
| `achievement.` criteria                                                                                                                                                          | scoring, functions                                                                                 | Achievements became advancements, which keep no score to count. A `stat.` criterion is read as the statistic it became                                                                                                                                                                                                                           |
| `toggledownfall`, `stats`                                                                                                                                                        | functions                                                                                          | The commands are gone. `weather` names the weather to set, and `execute store` keeps a command's result                                                                                                                                                                                                                                          |
| `gamerule gameLoopFunction`, and a game rule a pack made up                                                                                                                      | functions                                                                                          | The game decides which game rules exist. The port turns a game rules file's `gameLoopFunction` into the `#minecraft:tick` tag, but a command line setting it is kept for you to remove                                                                                                                                                           |
| a name with the data value `-1` or `*` that became several blocks or items                                                                                                       | functions: `clear`, `testforblock`, `execute ... detect`, `fill ... replace`, `clone ... filtered` | One test names one block or item now. Name the one meant, or a tag such as `#minecraft:wool`                                                                                                                                                                                                                                                     |
| a block state written as `name=value` pairs that is not the block's whole 1.12.2 state, and a data value on another mod's block or item                                          | functions                                                                                          | The data fixers know only whole 1.12.2 states, and another mod's metadata has no flattened name to go to                                                                                                                                                                                                                                         |
| the `footstep` and `take` particles, `locate Temple`, `spreadplayers` with more than one target                                                                                  | functions                                                                                          | The particles are gone, a temple is four structures now, and `spreadplayers` takes one target argument                                                                                                                                                                                                                                           |
| `debug_functions`                                                                                                                                                                | noise settings, *from 26.3*                                                                        | 26.2 and older have no debug density functions, so the list is dropped                                                                                                                                                                                                                                                                           |
| `exclusion` and `surface_level` in `aquifers`                                                                                                                                    | noise settings, *from 26.3*                                                                        | 26.2 and older build both in, so the pack's own are dropped                                                                                                                                                                                                                                                                                      |
| a `spawn_target` entry naming anything but a climate axis of the `noise_router`                                                                                                  | noise settings, *from 26.3*                                                                        | An older spawn target covers only the five climate axes, so that entry is dropped                                                                                                                                                                                                                                                                |
| ore veins placed through `material_rule`                                                                                                                                         | noise settings, *from 26.3*                                                                        | 26.2 cannot place ore veins through a material rule, so they are dropped                                                                                                                                                                                                                                                                         |
| a cave carver's own `count`, `thickness`, `weird_thickness_bias` or `start_vertical_radius_multiplier`                                                                           | carvers, *from 26.3*                                                                               | 26.2 cannot set them, so the vanilla overworld or nether cave shape is used                                                                                                                                                                                                                                                                      |
| `creature_world_gen_spawn_probability` as a modifier, and an attribute that appends to its dimension's value                                                                     | biomes, *from 26.3*                                                                                | 26.2 takes a plain value: the default spawn chance is kept, and the biome's own value replaces the dimension's                                                                                                                                                                                                                                   |
| x and z offsets that differ, and `normalize` set to false                                                                                                                        | placed features, noises, *from 26.3*                                                               | 26.2 spreads both axes by one amount, so both use the x offset, and it always normalizes a noise                                                                                                                                                                                                                                                 |
| a feature type 26.2 does not have, or a 26.3 feature built from blocks it does not have                                                                                          | features, biomes, *from 26.3*                                                                      | Such a feature places nothing, and a biome leaves out a 26.3 placed feature with no 26.2 counterpart                                                                                                                                                                                                                                             |
| `straw_bed_rule`, and `destroy_on_leave` in a bed rule                                                                                                                           | environment attributes, *from 26.3*                                                                | 26.2 has neither rule, so both are dropped                                                                                                                                                                                                                                                                                                       |
| a counted or component item among pot decorations                                                                                                                                | data files, functions, *from 26.3*                                                                 | 26.2 reads a plain item, so the count and components are dropped                                                                                                                                                                                                                                                                                 |
| `compute`, `posteffect`, `item fill`, `item override` and `execute if slots`, and the animation of `swing`                                                                       | functions, *from 26.3*                                                                             | 26.2 has none of these commands, so the line is dropped; a `swing` line is kept and swings plainly                                                                                                                                                                                                                                               |
| `shade_direction_override` other than `up`, and `trim_overrides`                                                                                                                 | models, equipment assets, *from 26.3*                                                              | 26.2 shades such an element normally, and reads per-equipment trim palettes from the trim material's `override_armor_assets`                                                                                                                                                                                                                     |
| components on a brewed item, and a tag or list of items to brew from                                                                                                             | brewing recipes, *from 26.3*                                                                       | A 26.2 brewing recipe can name neither: the components are dropped, and a recipe brewing from a tag or list is dropped whole                                                                                                                                                                                                                     |
| a number provider 26.2 has no form for, and a fallback other than 0                                                                                                              | loot tables, predicates, item modifiers, *from 26.3*                                               | The provider becomes 0, and a missing score or stored number falls back to 0                                                                                                                                                                                                                                                                     |
| a block condition test other than `blocks` and `state`, a set of ids where 26.2 reads one, a tag of predicates or item modifiers, an explorer map to named structures            | loot tables, predicates, item modifiers, *from 26.3*                                               | The test is dropped, only the first id is kept, a tag is read as the one id it names, and the map leads to treasure structures                                                                                                                                                                                                                   |
| `saddle` in an entity equipment predicate                                                                                                                                        | predicates, advancements, *from 26.4.1*                                                            | 26.3 has no saddle slot test, so the key is dropped and the log names the file                                                                                                                                                                                                                                                                   |
| `split_lines` set to false in `minecraft:tooltip_display`                                                                                                                        | item components, *from 26.4.1*                                                                     | 26.3 always splits lines, so the key is dropped and the log names it                                                                                                                                                                                                                                                                             |
| `state` in a `minecraft:matching_fluids` block predicate, when it names a fluid state                                                                                            | placed features, predicates, *from 26.4.1*                                                         | 26.3 matches the fluid alone, so the state is dropped and the log names it                                                                                                                                                                                                                                                                       |
| a `minecraft:gradient` whose `from_coordinate` or `to_coordinate` is an anchor object, not a plain number                                                                        | density functions, *from 26.4.1*                                                                   | 26.3 reads only a number, so the anchor is resolved against the overworld bounds (lowest block -64, 384 high, sea level 63) and the log names the file and the anchor                                                                                                                                                                            |
| `trunk_width` other than 1 in `minecraft:straight_trunk_placer`                                                                                                                  | features, *from 26.4.1*                                                                            | 26.3 trunks are always one block wide, so the key is dropped and the log names it                                                                                                                                                                                                                                                                |
| `corner_constraint` in a single, feature or list pool element                                                                                                                    | jigsaw pools, *from 26.4.1*                                                                        | 26.3 has no corner constraint, so the key is dropped and the log names it                                                                                                                                                                                                                                                                        |
| a particle or sound left out of an explosion effect, a sound left out of a sound variant, a sulfur cube's `hit_sound` or `push_sound`                                            | enchantments, mob sound variants, *from 26.4.1*                                                    | 26.3 needs them written: a missing explosion particle becomes the vanilla explosion particles and a missing sound is silent, and the log names each                                                                                                                                                                                              |
| the `minecraft:dispense_behavior` component, and the `block_sound_set/` and `dispense_behavior/` data folders                                                                    | item components, data files, *from 26.4.1*                                                         | 26.3 does not have them, so the component is dropped and the log names each folder; the folders stay in the pack and 26.3 never reads them                                                                                                                                                                                                       |
| `minecraft:large_speleothem` with a `base_block` other than dripstone, `placement_options` in `minecraft:speleothem_cluster` that are not the defaults, and `minecraft:crevasse` | features, *from 26.4.1*                                                                            | 26.3 builds only dripstone and the defaults, so the extras are dropped; a crevasse feature becomes one that places nothing, and the log names each                                                                                                                                                                                               |
| a `swimmable` fluid tag                                                                                                                                                          | tags, *from 26.4.1*                                                                                | 26.3 does not read it, so the file has no effect there and the log names it                                                                                                                                                                                                                                                                      |
| `location_based_effects` in a sulfur cube archetype                                                                                                                              | mobs, *from 26.4.1*                                                                                | 26.3 has no such list, so it is dropped when it is not empty                                                                                                                                                                                                                                                                                     |
| `depth` and `offset` in `spawn_target`, and a spawn target aimed at a `noise_router` axis written inline                                                                         | noise settings, *to 26.3*                                                                          | A 26.3 spawn target can hold neither, so they are dropped                                                                                                                                                                                                                                                                                        |
| `ore_veins_enabled`, and `vein_toggle`, `vein_ridged` and `vein_gap` in `noise_router`                                                                                           | noise settings, *to 26.3*                                                                          | 26.3 makes no ore veins through the noise router, so they are dropped                                                                                                                                                                                                                                                                            |
| `replaceable` and `lava_level`                                                                                                                                                   | carvers, *to 26.3*                                                                                 | 26.3 leaves both to the noise settings, so the carver's own are dropped                                                                                                                                                                                                                                                                          |
| a noise's shift along y, and a negative octave amplitude                                                                                                                         | density functions, noises, *to 26.3*                                                               | 26.3 noise cannot shift along y, and it uses the amplitude's size instead                                                                                                                                                                                                                                                                        |
| `override_armor_assets`, and a `map_color` tint                                                                                                                                  | trim materials, item models, *to 26.3*                                                             | 26.3 reads per-equipment trim palettes from each equipment asset's `trim_overrides`, and it removed `map_color`, so that tint uses its default color                                                                                                                                                                                             |
| `temperature`                                                                                                                                                                    | fluids, *to 26.4.1*                                                                                | 26.4.1 fluids have no temperature, so the key is dropped with one warning per fluid                                                                                                                                                                                                                                                              |
| `default_block` in a noise settings file, when it is not stone                                                                                                                   | noise settings, *to 26.4.1*                                                                        | 26.4.1 has no default block, so the key is removed and the material rule decides what fills solid ground; the log names the block                                                                                                                                                                                                                |
| `viscosity`                                                                                                                                                                      | fluids, *to 26.4.1*                                                                                | 26.4.1 fluids have no viscosity of their own; it still sets how fast the fluid spreads and nothing else reads it                                                                                                                                                                                                                                 |
| `isWaterLike`                                                                                                                                                                    | fluids, *to 26.4.1*                                                                                | 26.4.1 fluids have no such property, so the key does nothing                                                                                                                                                                                                                                                                                     |
| the size of `density`                                                                                                                                                            | fluids, *to 26.4.1*                                                                                | 26.4.1 fluids have no density; only its sign is kept, and a negative density still makes the fluid rise                                                                                                                                                                                                                                          |

[Contents](../../HOWTO.md#english) · [← Previous](10-other-mods.md)
