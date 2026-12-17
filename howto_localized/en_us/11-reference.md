[Contents](../../HOWTO.md#english) · [← Previous](10-other-mods.md)

# Reference

## Value lists

*reference*

These are the names the parser accepts wherever the tables above say "one of the materials", and so on. Anything unrecognized is logged and replaced with the default.

### Accepted names

*value lists*

**Block materials.** `air`, `grass`, `ground`, `wood`, `rock`, `iron`, `anvil`, `water`, `lava`, `leaves`, `plants`, `vine`, `sponge`, `cloth`, `fire`, `sand`, `circuits`, `carpet`, `glass`, `redstone_light`, `tnt`, `coral`, `ice`, `packed_ice`, `snow`, `crafted_snow`, `cactus`, `clay`, `gourd`, `dragon_egg`, `portal`, `cake`, `web`, `piston`, `barrier`, `structure_void`.

**Sound types.** `wood`, `ground`, `plant`, `stone`, `metal`, `glass`, `cloth`, `sand`, `snow`, `ladder`, `anvil`, `slime`.

**Map colors.** `air`, `grass`, `sand`, `cloth`, `tnt`, `ice`, `iron`, `foliage`, `snow`, `clay`, `dirt`, `stone`, `water`, `wood`, `quartz`, `adobe`, `magenta`, `light_blue`, `yellow`, `lime`, `pink`, `gray`, `silver`, `cyan`, `purple`, `blue`, `brown`, `green`, `red`, `black`, `gold`, `diamond`, `lapis`, `emerald`, `obsidian`, `netherrack`.

**Render layers.** `solid`, `cutout`, `cutout_mipped`, `translucent`. Left empty, the block picks one to suit its type.

**Rarities.** `common`, `uncommon`, `rare`, `epic`.

**Torch particles.** `none`, `flame`, `colored`. `colored` uses `particleColor`.

**Tool classes.** `pickaxe`, `axe`, `shovel`, `sword`.

**Armor slots.** `head` or `helmet`, `chest` or `chestplate`, `legs` or `leggings`, `feet` or `boots`.

**Tints.** `biome`, `none`, or a six digit hex color. Colors anywhere in a definition are hex, with or without a leading `#`.

**Item selectors.** Wherever a list takes item names (a disable or lock file, a recipe file's `inputs`, a tooltip list), `"@tab:<label>"` stands for every item in the creative tab with that label, such as `"@tab:buildingBlocks"` or `"@tab:tools"`. The label is case sensitive. An unknown label logs one error that names the selector and the known labels, and selects nothing.

**Behaviors** for `behavesAs`. `till`, `path`, `bush`, `animals`.

**Plant types** for `plantTypes`. `plains`, `desert`, `beach`, `cave`, `water`, `nether`, `crop`.

**Structures** for a world template, and for the `structures` group's own lists. `villages`, `mineshafts`, `strongholds`, `temples`, `monuments`, `mansions`, `netherbridges`, `endcities`, `caves`, `ravines`, and `reccomplex`, which switches off everything Recurrent Complex generates on its own — its natural structures and its decoration stand-ins — leaving what already stands in the world untouched. Eight more name what the populate step places rather than a structure generator: `dungeons`, `waterlakes`, `lavalakes`, `netherlava`, `fire`, `glowstone`, `ice` and `animals`.

**Creature types** for biome spawns and rates. `creature`, `monster`, `ambient`, `water_creature`.

**Roles** for a world template's `roles`. `ocean`, `river`, `beach`, `mushroom`, `swamp`, `hills`, `mountain`, `jungle`, `forest`, `savanna`, `sandy`, `mesa`, `snowy`, `wasteland`, `plains`, `water`. Each names a biome that fills that role once blocking has removed the ones that would have.

**Ore types** for `oreTypes`. `COAL`, `IRON`, `GOLD`, `REDSTONE`, `DIAMOND`, `LAPIS`, `EMERALD`, `QUARTZ`, `DIRT`, `GRAVEL`, `DIORITE`, `GRANITE`, `ANDESITE`, `SILVERFISH`, `CUSTOM`.

### Biome list entries

*value lists*

Every entry of `biomeNames`, `biomeWhitelist` and `flatBedrockBiomes` is a plain name or one of these objects.

```json
["minecraft:mesa", {"regex": ".*ocean.*"}, {"and": [{"regex": ".*ocean.*"}, {"or": ["#COLD", "minecraft:deep_ocean"]}]}]
```

| Form                     | Matches                                                                               |
| ------------------------ | ------------------------------------------------------------------------------------- |
| `"name"`                 | A friendly name, a full registry name, a bare path or a `#` dictionary type           |
| `{"regex": "<pattern>"}` | Biomes whose full registry name, such as `minecraft:ocean`, matches the whole pattern |
| `{"and": [<entries>]}`   | Biomes every entry inside matches                                                     |
| `{"or": [<entries>]}`    | Biomes at least one entry inside matches                                              |

### World settings

*value lists*

The `terrain` keys below, together in a world template's `settings` block:

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "worldName": "Ruby World",
    "worldSpawn": "0,72,0",
    "worldBorder": 4096,
    "worldTime": 6000,
    "weatherCeiling": ["0=128"],
    "cloudHeight": ["0=384"]
  }
}
```

| Setting          | Type                  | Default | What it does                                                                                                                                                                                                          |
| ---------------- | --------------------- | ------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `worldName`      | string                | empty   | Prefills the create-world screen's name box, and the save folder follows from it. It only fills the box while the box still holds the game's default, and unlike the seed and game mode it is not reapplied afterward |
| `worldSpawn`     | `x,z` or `x,y,z`      | empty   | Where every new world spawns, applied at creation only. Without a y the surface at the world type's ground level is used                                                                                              |
| `worldBorder`    | int, blocks           | `0`     | The border diameter every new world is given, the figure `/worldborder set` takes. `0` leaves the border alone                                                                                                        |
| `worldTime`      | int, ticks            | `-1`    | The time of day the overworld is locked to, in ticks, the figure /time set takes, so 18000 is midnight. The clock stops and never moves, in new and existing worlds alike. `-1` leaves time running                   |
| `weatherCeiling` | list of `dimension=y` | none    | The highest y rain and snow reach. A bare number covers every dimension                                                                                                                                               |
| `cloudHeight`    | list of `dimension=y` | none    | The y clouds are drawn at. A bare number covers every dimension, and empty keeps the game's own height                                                                                                                |

**`worldName`** (`terrain` group) prefills the create-world screen's name box; the save folder follows from it as usual. It only fills the box while the box still holds the game's default, so a player-typed name is never overwritten, and unlike the seed and game mode it is not reapplied afterward — whatever is in the box at creation is the name.

**`worldSpawn`** (`terrain` group): `x,z` or `x,y,z`. Applied at creation only. Without a y the surface at the world type's ground level is used. Non-integer entries are reported and ignored. Relevant on superflat in particular: vanilla's spawn search looks for grass at sea level, never finds it on a layer stack, and can wander hundreds of blocks — `worldSpawn` pins it.

**`worldBorder`** (`terrain` group): border diameter in blocks, the figure `/worldborder set` takes. Applied at creation; `0` (default) leaves the border alone; it can still be moved by command afterward. `worldBorderLimit` in the config caps what a pack may request — a pack asking for more is refused and logged, not clamped, so a pack cannot hand a server a border the operator did not agree to.

**`worldTime`** (`terrain` group): a tick value as `/time set` takes (`18000` midnight, `6000` noon). Locks the overworld clock; everything that reads the time of day (mob spawning, sleeping) sees the locked value. `-1` (default) leaves time running. The overworld analog of a custom dimension's `fixedTime`, and independent of `doDaylightCycle`.

**`cloudHeight`** (`terrain` group): the y the clouds are drawn at. A bare number covers every dimension; `dimension=y` lines (`0=384`) override per dimension. It is what a pack with tall buildings sets so the skyline stands under the clouds rather than through them, and on a rubic world it is an absolute y, so a raised ceiling is the place to put the clouds above. Empty (default) keeps the game's own height, 128 in the overworld, shifted up with `terrainOffset` on a rubic world.

**`weatherCeiling`** (`terrain` group): the highest y rain and snow reach. A bare number covers every dimension; `dimension=y` lines (`0=128`) override per dimension. Above it rain does not fall, snow does not settle, cauldrons do not fill, lightning does not strike and no precipitation is drawn; below it weather is unchanged. Empty (default) means no ceiling. Ice is temperature rather than precipitation, so it still forms above the line.

### World physics

*value lists*

**World physics** — four `terrain` keys, each a multiplier of vanilla (`1.0` = unchanged), each taking a bare value for all dimensions or `dimension=value` overrides:

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "worldGravity": ["0.17", "0=1.0"],
    "worldFallDamage": ["0.17"],
    "worldJumpStrength": ["1.0"],
    "worldTerminalVelocity": ["1.0"]
  }
}
```

| Setting                 | Scales                                                                                                      | Notes                                                                                                                                                |
| ----------------------- | ----------------------------------------------------------------------------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------- |
| `worldGravity`          | Fall acceleration of players, mobs, dropped items, falling blocks, arrows, thrown entities, TNT and XP orbs | `0.17` is moon-like; jump arcs and projectile ranges follow automatically                                                                            |
| `worldFallDamage`       | Fall damage                                                                                                 | A low-gravity dimension usually wants this matched                                                                                                   |
| `worldJumpStrength`     | Jump velocity                                                                                               | Scale jump strength the same way. It multiplies the speed of the jump, so height grows faster than the value: 1.5 about doubles how high a jump goes |
| `worldTerminalVelocity` | Maximum fall speed, as a share of the vanilla cap                                                           | Elytra flight is untouched                                                                                                                           |

All four empty (default) keep vanilla physics. On Galacticraft dimensions the gravity key scales Galacticraft's own gravity.

### World seams

*value lists*

**World seams** — stack dimensions vertically: leaving a world through its floor or ceiling delivers the entity into the dimension below or above, at the same x and z.

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "worldBelow": ["0=-1"],
    "worldAbove": ["-1=0"],
    "worldSeamEntities": true,
    "worldSeamBedrock": false
  }
}
```

| Setting             | Value                                                      | Default | What it does                                                                                                 |
| ------------------- | ---------------------------------------------------------- | ------- | ------------------------------------------------------------------------------------------------------------ |
| `worldBelow`        | `dimension=target` lines, or a bare id for every dimension | none    | Dimension entered on falling past the world floor                                                            |
| `worldAbove`        | the same                                                   | none    | Dimension entered on rising past the generated top, meaning the nether's roof rather than its build limit    |
| `worldSeamEntities` | boolean                                                    | `true`  | `true`: items, mobs and other entities cross. `false`: players alone cross                                   |
| `worldSeamBedrock`  | boolean                                                    | `false` | `true`: keep bedrock at a seam boundary. `false`: the boundary generates none, so the way through can be dug |

Both lists empty (the default) keep every world closed. A world's outermost block layer is its doorway: entering the bottom layer carries you down, entering the top layer carries you back up. Arrivals land clear of it, three layers inside when traveling down and one when traveling up, so nothing bounces straight back. Coming down also cuts the layers above the arrival open all the way to the doorway, so the way in stays visible from below and serves as the way back.

Break a block in a doorway layer and the world on the other side shows through it: the sky of the dimension below appears under the floor, and the sky of the one above appears over the ceiling. That is drawn on the client alone, within render distance, and changes nothing about the world itself. Momentum carries across.

A player's crossings are remembered. Going down marks the hole, and coming back up near it lands you where that hole put you last time, so a shaft you use often always returns you to the same known spot instead of somewhere new. The first return works the landing out: that spot if it has ground under it, otherwise the nearest standing room working outward from the seam a height at a time, and otherwise a pocket cut into the rim right beside the hole, since a shaft dug straight down has no ledge of its own yet. Crossing up somewhere with no hole of yours nearby simply makes a new landing there. Arriving from below with nothing standable anywhere near falls back to the surface of that column. Feet and head are carved clear if the spot is inside rock, breaking those blocks properly so they drop, containers included.

Chains stack by giving each dimension its own lines, and riders and mounts cross separately.

Gates apply to players. A player who has not unlocked the target gets the gate's refusal message and is set back on the last ground they stood on, or a ledge near the seam; seams place no blocks, so a locked shaft cannot be farmed by falling down it. Items and mobs carry no gate of their own: with `worldSeamEntities` set to `true` they cross regardless of who lost them, and off they fall past an open floor and are lost as in any hole. `worldSeamBedrock` seals the floor instead, and a pack that keeps its bedrock supplies the passage itself, commonly a [property override](03-blocks-and-items-2.md#property-overrides) giving `minecraft:bedrock` a positive `hardness`. Chunks generated before the seam keep the bedrock they already have.

**Rubic worlds** — `rubicWorld`, `worldMinHeight`, `worldMaxHeight`, `rubicWorldDimensions`, `rubicWorldDimensionsAreBlacklist` and `terrainOffset` are `terrain` keys too: see [Rubic worlds](06-the-world-2.md#rubic-worlds).

## Keybind, HUD and client event keys

*reference*

The keys of the four pack files that run on the client. Each section has its own rules in [Keybind files](09-control-1.md#keybind-files), [HUD files](09-control-1.md#hud-files), [Client events](09-control-1.md#client-events) and [Recipe viewer files](10-other-mods.md#recipe-viewer-files).

### Keybind keys

```json
{ "key": "key.keyboard.g", "name": "Open the guild board", "category": "My Pack", "runs": "mypack:board/open", "cooldown": 20, "command": "board" }
```

| Key        | Required | Value           | Default | What it does                                                   |
| ---------- | -------- | --------------- | ------- | -------------------------------------------------------------- |
| `requires` | no       | list of strings | none    | Mods, namespaces or `config:` options that must be present     |
| `key`      | yes      | key name        | none    | The key pressed, such as `key.keyboard.g`                      |
| `name`     | yes      | text            | none    | The label in the controls screen; a language key is translated |
| `category` | no       | text            | `RDPL`  | The controls screen group                                      |
| `runs`     | no       | text            | none    | Started for the player on a press                              |
| `cooldown` | no       | int ticks       | `0`     | The least time between two presses                             |
| `command`  | no       | lowercase name  | none    | A pack command for the same action; needs a function `runs`    |

### HUD keys

```json
{ "anchor": "top_right", "offset": [-8, 8], "show": { "synced": "mana", "above": 0 }, "parts": [ { "type": "text", "text": "{mana} / {mana_max}" } ] }
```

| Where | Key                                   | Value                                                                                              | Default              | What it does                                               |
| ----- | ------------------------------------- | -------------------------------------------------------------------------------------------------- | -------------------- | ---------------------------------------------------------- |
| file  | `requires`                            | list of strings                                                                                    | none                 | Mods, namespaces or `config:` options that must be present |
| file  | `anchor`                              | `top_left`, `top`, `top_right`, `left`, `center`, `right`, `bottom_left`, `bottom`, `bottom_right` | `top_left`           | Where the row sits                                         |
| file  | `offset`                              | `[x, y]`                                                                                           | `[0, 0]`             | Moves the row from its anchor, in pixels                   |
| file  | `show`                                | object                                                                                             | always               | When the row shows                                         |
| file  | `parts`                               | list                                                                                               | none                 | The parts, drawn left to right                             |
| show  | `synced`                              | synced value name                                                                                  | none                 | The synced value the keys below test                       |
| show  | `is`, `isNot`                         | text, number or true/false                                                                         | none                 | Equal to, or not equal to                                  |
| show  | `atLeast`, `atMost`, `above`, `below` | number                                                                                             | none                 | Numeric bounds; `above` and `below` are strict             |
| show  | `set`                                 | boolean                                                                                            | `true`               | `false` shows only while the value is unset                |
| show  | `data`                                | one check or a list                                                                                | none                 | Checks as in synced data                                   |
| show  | `stage`, `notStage`                   | stage name or list                                                                                 | none                 | Shown with, or without, these stages                       |
| show  | `holds`                               | item id, `#` tag or `*`                                                                            | none                 | Shown while a hand holds a match                           |
| show  | `screen`                              | `none`, `any`, or a screen class name                                                              | any                  | Which screen may be open                                   |
| part  | `type`                                | `text`, `icon`, `bar`, `item`, `rectangle`, `gradient`, `line`                                     | none                 | The part to draw                                           |
| part  | `text`                                | text with `{name}`                                                                                 | empty                | Text of a text part                                        |
| part  | `texture`                             | `namespace:path`                                                                                   | none                 | Picture of an icon, or of a rectangle                      |
| part  | `item`                                | item id                                                                                            | none                 | Item of an item part                                       |
| part  | `value`, `max`                        | number or `{name}`                                                                                 | `0`, `100`           | Bar fill, against `max`                                    |
| part  | `color`                               | hex color                                                                                          | `#FFFFFF`            | Bar fill, rectangle or line color                          |
| part  | `back`                                | hex color                                                                                          | `#000000`            | Background of a bar                                        |
| part  | `from`, `to`                          | hex colors for a gradient                                                                          | `#FFFFFF`, `#000000` | Gradient start and end                                     |
| part  | `to`                                  | `[x, y]` for a line                                                                                | none                 | End point of a line, relative to the part                  |
| part  | `direction`                           | `vertical` or `horizontal`                                                                         | `vertical`           | Way a gradient runs                                        |
| part  | `width`, `height`                     | whole pixels                                                                                       | by type              | Size of the part                                           |
| part  | `x`, `y`, `alpha`                     | whole pixels; 0 to 1                                                                               | `0`, `1`             | Nudge and see-through level                                |

### Client event keys

```json
{ "event": "block_highlight", "filter": { "dimension": "0" }, "color": "#3366FF", "alpha": 0.5, "sound": "minecraft:block.note.pling" }
```

| Key          | Required                | Value                                                                                                                                                  | Default   | What it does                                                |
| ------------ | ----------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------ | --------- | ----------------------------------------------------------- |
| `requires`   | no                      | list of strings                                                                                                                                        | none      | Mods, namespaces or `config:` options that must be present  |
| `event`      | yes                     | `client_start`, `client_login`, `client_logout`, `client_tick`, `debug_text`, `block_highlight`, `tooltip`, `screen_open`, `key_press`, `client_event` | none      | The kind                                                    |
| `every`      | no                      | int ticks, at least 1                                                                                                                                  | `20`      | Only for `client_tick`                                      |
| `filter`     | no                      | `dimension`; also `item` for `tooltip`, `block` and `item` for `block_highlight`                                                                       | all       | Which events count                                          |
| `when`       | no                      | object                                                                                                                                                 | none      | Conditions the client can test; the others refuse the entry |
| `show`       | no                      | list of HUD file ids                                                                                                                                   | none      | HUD elements to show                                        |
| `hide`       | no                      | list of HUD file ids                                                                                                                                   | none      | HUD elements to hide                                        |
| `sound`      | no                      | sound event id                                                                                                                                         | none      | Sound to play                                               |
| `volume`     | no                      | number                                                                                                                                                 | `1.0`     | Sound volume                                                |
| `pitch`      | no                      | number                                                                                                                                                 | `1.0`     | Sound pitch                                                 |
| `line`       | `debug_text` required   | text with `{name}`                                                                                                                                     | none      | F3 line added                                               |
| `side`       | no                      | `left` or `right`                                                                                                                                      | `left`    | F3 column for the line                                      |
| `color`      | no                      | hex color                                                                                                                                              | `#000000` | Box color for `block_highlight`                             |
| `alpha`      | no                      | 0 to 1                                                                                                                                                 | `0.4`     | Box see-through level for `block_highlight`                 |
| `script`     | no                      | text                                                                                                                                                   | none      | Inline JavaScript, not with `scriptFile`                    |
| `scriptFile` | no                      | path under `scripts/`, ending in `.js`                                                                                                                 | none      | Script file of the same namespace                           |
| `key`        | `key_press` required    | keybind id                                                                                                                                             | none      | Keybind the entry listens to                                |
| `class`      | `client_event` required | full event class name                                                                                                                                  | none      | Event class to listen for                                   |
| `bus`        | no                      | `forge`, `terrain_gen`, `ore_gen`                                                                                                                      | `forge`   | Bus of the class, `client_event` only                       |
| `subclasses` | no                      | boolean                                                                                                                                                | `false`   | Also run for classes that extend `class`                    |

Client event `when` keys the client cannot read refuse the entry: `environments`, `season`, `structures`, `caveRegions`, `gate`, `portway`, `network`, `via`, and the team, score and diet keys. A `when` with a `script` is refused too. `hud_draw` is a HUD file part of type `script`, not a kind here, and `screen_close` is refused at load. Scripts: [Client events](09-control-1.md#client-events).

### Viewer keys

```json
{ "info": [ { "items": ["mypack:rune_blade"], "text": "mypack.info.rune_blade" } ], "hide_recipes": { "names": ["minecraft:crafting_table"], "types": ["minecraft.fuel"] }, "add_items": ["minecraft:diamond_sword{tier:2}"], "subtypes": { "minecraft:diamond_sword": ["tier"] } }
```

| Key            | Required | Value                                             | Default | What it does                                                                       |
| -------------- | -------- | ------------------------------------------------- | ------- | ---------------------------------------------------------------------------------- |
| `requires`     | no       | list of strings                                   | none    | Mods, namespaces or `config:` options that must be present                         |
| `info`         | no       | list of objects with `items` and `text`           | none    | A description page in JEI for the listed items; `text` is a language key           |
| `hide_recipes` | no       | recipe selector, plus `types` as JEI category ids | none    | Hides crafting recipes the selector picks, and every category in `types`           |
| `add_items`    | no       | list of item ids, `{nbt}` allowed                 | none    | Item stacks added to the JEI item list; one differing only by NBT needs `subtypes` |
| `hide_items`   | no       | list of block and item names, `#ore` allowed      | none    | Items hidden from the JEI item list                                                |
| `hide_fluids`  | no       | list of fluid names                               | none    | Fluids hidden from the JEI ingredient list                                         |
| `subtypes`     | no       | object, item id to list of NBT keys               | none    | NBT keys that make stacks of an item count as different entries                    |
| `catalysts`    | no       | list of objects with `category` and `items`       | none    | Items shown as the catalyst of a JEI category                                      |
| `groups`       | no       | list of objects                                   | none    | Not supported under JEI: logged once and not shown                                 |

## Recipe bridges

*reference*

The recipe bridges RDPL ships, the arguments each one's `add` call takes, the machines it leaves out and the log lines a bridge can write. How a pack uses a bridge is in [Machine recipes](04-crafting-loot-and-trade.md#machine-recipes).

### Shipped bridges

*recipe bridges*

The bridges for Immersive Engineering, Mekanism and the mods below. Each is named by its id in a `machine_recipes` file, and its argument names are the keys of an `add` entry. A name with `?` is optional.

| Bridge id                                     | Mod                   | Add arguments                                                                                                                                                                              |
| --------------------------------------------- | --------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `ie:alloy_furnace`                            | Immersive Engineering | `output`, `input0`, `input1`, `time`                                                                                                                                                       |
| `ie:arc_furnace`                              | Immersive Engineering | `output`, `input`, `slag`, `time`, `energy`, `additives`                                                                                                                                   |
| `ie:blast_fuel`                               | Immersive Engineering | `fuel`, `burnTime`                                                                                                                                                                         |
| `ie:blast_furnace`                            | Immersive Engineering | `output`, `input`, `time`, `slag`                                                                                                                                                          |
| `ie:blueprint`                                | Immersive Engineering | `category`, `output`, `inputs`                                                                                                                                                             |
| `ie:bottling_machine`                         | Immersive Engineering | `output`, `input`, `fluid`                                                                                                                                                                 |
| `ie:coke_oven`                                | Immersive Engineering | `output`, `input`, `time`, `creosote`                                                                                                                                                      |
| `ie:crusher`                                  | Immersive Engineering | `output`, `input`, `energy`                                                                                                                                                                |
| `ie:excavator`                                | Immersive Engineering | `name`, `weight`, `failChance`, `ores`, `chances`                                                                                                                                          |
| `ie:fermenter`                                | Immersive Engineering | `fluidOutput`, `itemOutput`, `input`, `energy`                                                                                                                                             |
| `ie:metal_press`                              | Immersive Engineering | `output`, `input`, `mold`, `energy`                                                                                                                                                        |
| `ie:mixer`                                    | Immersive Engineering | `fluidOutput`, `fluidInput`, `itemInputs`, `energy`                                                                                                                                        |
| `ie:refinery`                                 | Immersive Engineering | `output`, `input0`, `input1`, `energy`                                                                                                                                                     |
| `ie:squeezer`                                 | Immersive Engineering | `fluidOutput`, `itemOutput`, `input`, `energy`                                                                                                                                             |
| `mekanism:chemical_infuser`                   | Mekanism              | `left`, `right`, `output`                                                                                                                                                                  |
| `mekanism:combiner`                           | Mekanism              | `input`, `extra?`, `output`                                                                                                                                                                |
| `mekanism:crusher`                            | Mekanism              | `input`, `output`                                                                                                                                                                          |
| `mekanism:crystallizer`                       | Mekanism              | `input`, `output`                                                                                                                                                                          |
| `mekanism:dissolution`                        | Mekanism              | `input`, `output`                                                                                                                                                                          |
| `mekanism:enrichment`                         | Mekanism              | `input`, `output`                                                                                                                                                                          |
| `mekanism:injection`                          | Mekanism              | `input`, `gas`, `output`                                                                                                                                                                   |
| `mekanism:metallurgic_infuser`                | Mekanism              | `infuse`, `amount`, `input`, `output`                                                                                                                                                      |
| `mekanism:osmium_compressor`                  | Mekanism              | `input`, `output`                                                                                                                                                                          |
| `mekanism:oxidizer`                           | Mekanism              | `input`, `output`                                                                                                                                                                          |
| `mekanism:prc`                                | Mekanism              | `solid`, `fluid`, `gas`, `outSolid`, `outGas`, `energy`, `ticks`                                                                                                                           |
| `mekanism:purification`                       | Mekanism              | `input`, `output`                                                                                                                                                                          |
| `mekanism:sawmill`                            | Mekanism              | `input`, `primary`, `secondary?`, `chance?`                                                                                                                                                |
| `mekanism:separator`                          | Mekanism              | `fluid`, `energy`, `left`, `right`                                                                                                                                                         |
| `mekanism:solar_neutron`                      | Mekanism              | `input`, `output`                                                                                                                                                                          |
| `mekanism:thermal_evaporation`                | Mekanism              | `input`, `output`                                                                                                                                                                          |
| `mekanism:washer`                             | Mekanism              | `input`, `output`                                                                                                                                                                          |
| `actuallyadditions:atomic_reconstructor`      | Actually Additions    | `input`, `output`, `energyUse`                                                                                                                                                             |
| `actuallyadditions:ball_of_fur`               | Actually Additions    | `output`, `chance`                                                                                                                                                                         |
| `actuallyadditions:compost`                   | Actually Additions    | `input`, `inputDisplay`, `output`, `outputDisplay`                                                                                                                                         |
| `actuallyadditions:crusher`                   | Actually Additions    | `input`, `outputOne`, `outputTwo`, `outputTwoChance`                                                                                                                                       |
| `actuallyadditions:empowerer`                 | Actually Additions    | `input`, `output`, `modifier1`, `modifier2`, `modifier3`, `modifier4`, `energyPerStand`, `time`, `particleColor`                                                                           |
| `actuallyadditions:nether_lens`               | Actually Additions    | `output`, `weight`                                                                                                                                                                         |
| `actuallyadditions:oil_generator`             | Actually Additions    | `fluidName`, `genAmount`, `genTime`                                                                                                                                                        |
| `actuallyadditions:stone_lens`                | Actually Additions    | `output`, `weight`                                                                                                                                                                         |
| `actuallyadditions:treasure_chest`            | Actually Additions    | `output`, `chance`, `minAmount`, `maxAmount`                                                                                                                                               |
| `immersivepetroleum:distillation`             | Immersive Petroleum   | `fluidOutputs`, `itemOutputs`, `input`, `energy`, `time`, `chances`                                                                                                                        |
| `immersivepetroleum:reservoir`                | Immersive Petroleum   | `name`, `fluid`, `minSize`, `maxSize`, `replenishRate`, `weight`                                                                                                                           |
| `immersivetech:boiler_liquid`                 | Immersive Technology  | `fluidInput`, `time`, `heatPerTick`, `targetHeat`                                                                                                                                          |
| `immersivetech:boiler_solid`                  | Immersive Technology  | `itemInput`, `heatPerTick`, `targetHeat`                                                                                                                                                   |
| `immersivetech:boiler_tank`                   | Immersive Technology  | `fluidOutput`, `fluidInput`, `time`, `requiredHeat`                                                                                                                                        |
| `immersivetech:cooling_tower`                 | Immersive Technology  | `fluidOutput0`, `fluidOutput1`, `fluidOutput2`, `fluidInput0`, `fluidInput1`, `time`                                                                                                       |
| `immersivetech:distiller`                     | Immersive Technology  | `fluidOutput`, `fluidInput`, `itemOutput`, `energy`, `time`, `chance`                                                                                                                      |
| `immersivetech:electrolytic_crucible_battery` | Immersive Technology  | `fluidOutput0`, `fluidOutput1`, `fluidOutput2`, `itemOutput`, `fluidInput0`, `energy`, `time`                                                                                              |
| `immersivetech:gas_turbine`                   | Immersive Technology  | `fluidOutput`, `fluidInput`, `time`, `torque?`                                                                                                                                             |
| `immersivetech:heat_exchanger`                | Immersive Technology  | `fluidOutput0`, `fluidOutput1`, `fluidInput0`, `fluidInput1`, `energy`, `time`                                                                                                             |
| `immersivetech:high_pressure_steam_turbine`   | Immersive Technology  | `fluidOutput`, `fluidInput`, `time`, `torque?`                                                                                                                                             |
| `immersivetech:melting_crucible`              | Immersive Technology  | `fluidOutput`, `itemInput`, `time`, `requiredTemp?`                                                                                                                                        |
| `immersivetech:radiator`                      | Immersive Technology  | `fluidOutput`, `fluidInput`, `time`                                                                                                                                                        |
| `immersivetech:solar_tower`                   | Immersive Technology  | `fluidOutput`, `fluidInput`, `time`, `requiredTemp?`                                                                                                                                       |
| `immersivetech:steam_turbine`                 | Immersive Technology  | `fluidOutput`, `fluidInput`, `time`, `torque?`                                                                                                                                             |
| `tconstruct:alloy`                            | Tinkers' Construct    | `result`, `inputs`                                                                                                                                                                         |
| `tconstruct:casting_basin`                    | Tinkers' Construct    | `output`, `cast?`, `fluid`, `amount`, `time?`, `consumesCast?`, `switchOutputs?`                                                                                                           |
| `tconstruct:casting_table`                    | Tinkers' Construct    | `output`, `cast?`, `fluid`, `amount`, `time?`, `consumesCast?`, `switchOutputs?`                                                                                                           |
| `tconstruct:drying`                           | Tinkers' Construct    | `input`, `output`, `time`                                                                                                                                                                  |
| `tconstruct:drying_ore`                       | Tinkers' Construct    | `input`, `output`, `time`                                                                                                                                                                  |
| `tconstruct:entity_melting`                   | Tinkers' Construct    | `entity`, `fluid`                                                                                                                                                                          |
| `tconstruct:melting`                          | Tinkers' Construct    | `input`, `fluid`, `amount`                                                                                                                                                                 |
| `tconstruct:melting_ore`                      | Tinkers' Construct    | `input`, `fluid`, `amount`                                                                                                                                                                 |
| `tconstruct:smeltery_fuel`                    | Tinkers' Construct    | `fluid`, `duration`                                                                                                                                                                        |
| `industrialforegoing:bioreactor`              | Industrial Foregoing  | `input`                                                                                                                                                                                    |
| `industrialforegoing:extractor`               | Industrial Foregoing  | `input`, `output`, `breakChance?`                                                                                                                                                          |
| `industrialforegoing:fluid_dictionary`        | Industrial Foregoing  | `input`, `output`, `ratio`                                                                                                                                                                 |
| `industrialforegoing:ore_fermenter`           | Industrial Foregoing  | `input`, `output`                                                                                                                                                                          |
| `industrialforegoing:ore_sieve`               | Industrial Foregoing  | `input`, `output`, `sieveItem`                                                                                                                                                             |
| `industrialforegoing:ore_washer`              | Industrial Foregoing  | `ore`, `input`, `output`                                                                                                                                                                   |
| `industrialforegoing:protein_reactor`         | Industrial Foregoing  | `input`                                                                                                                                                                                    |
| `industrialforegoing:sludge_refiner`          | Industrial Foregoing  | `output`, `weight`                                                                                                                                                                         |
| `industrialforegoing:straw`                   | Industrial Foregoing  | `fluid`, `name`, `potion`, `duration`, `amplifier`                                                                                                                                         |
| `industrialforegoing:laser_drill`             | Industrial Foregoing  | `output`, `lens`, `weight`, `minY`, `maxY`, `whitelist?`, `blacklist?`                                                                                                                     |
| `chisel:carving`                              | Chisel                | `group`, `output?`, `order?`                                                                                                                                                               |
| `draconicevolution:fusion`                    | Draconic Evolution    | `output`, `catalyst`, `ingredients`, `energy`, `tier?`                                                                                                                                     |
| `appliedenergistics2:charger`                 | Applied Energistics 2 | `item`, `rate`                                                                                                                                                                             |
| `appliedenergistics2:grinder`                 | Applied Energistics 2 | `input`, `output`, `turns?`, `optional?`, `optional_chance?`, `second_optional?`, `second_chance?`                                                                                         |
| `appliedenergistics2:inscriber`               | Applied Energistics 2 | `type`, `input`, `output`, `top?`, `bottom?`                                                                                                                                               |
| `forestry:bronze_engine_fuel`                 | Forestry              | `fluid`, `powerPerCycle`, `burnDuration`, `dissipationMultiplier`                                                                                                                          |
| `forestry:carpenter`                          | Forestry              | `packagingTime`, `liquid?`, `box`, `product`, `materials`                                                                                                                                  |
| `forestry:centrifuge`                         | Forestry              | `timePerItem`, `resource`, `products`                                                                                                                                                      |
| `forestry:copper_engine_fuel`                 | Forestry              | `fuel`, `powerPerCycle`, `burnDuration`                                                                                                                                                    |
| `forestry:fabricator`                         | Forestry              | `plan`, `molten`, `result`, `pattern`                                                                                                                                                      |
| `forestry:fabricator_smelting`                | Forestry              | `resource`, `molten`, `meltingPoint`                                                                                                                                                       |
| `forestry:fermenter`                          | Forestry              | `resource`, `fermentationValue`, `modifier`, `output`, `liquid?`                                                                                                                           |
| `forestry:fermenter_fuel`                     | Forestry              | `item`, `fermentPerCycle`, `burnDuration`                                                                                                                                                  |
| `forestry:generator_fuel`                     | Forestry              | `fuel`, `eu`, `rate`                                                                                                                                                                       |
| `forestry:hygroregulator`                     | Forestry              | `resource`, `transferTime`, `tempChange`, `humidChange`                                                                                                                                    |
| `forestry:moistener`                          | Forestry              | `resource`, `product`, `timePerItem`                                                                                                                                                       |
| `forestry:moistener_resource`                 | Forestry              | `item`, `product`, `stage`, `moistenerValue`                                                                                                                                               |
| `forestry:rain_substrate`                     | Forestry              | `item`, `duration?`, `speed`                                                                                                                                                               |
| `forestry:squeezer`                           | Forestry              | `timePerItem`, `resources`, `liquid`, `remnants?`, `chance?`                                                                                                                               |
| `forestry:squeezer_container`                 | Forestry              | `container`, `time`, `remnants`, `chance`                                                                                                                                                  |
| `forestry:still`                              | Forestry              | `timePerUnit`, `input`, `output`                                                                                                                                                           |
| `ic2:macerator`                               | IndustrialCraft 2     | `input`, `metadata`, `replace`, `outputs`                                                                                                                                                  |
| `ic2:extractor`                               | IndustrialCraft 2     | `input`, `metadata`, `replace`, `outputs`                                                                                                                                                  |
| `ic2:compressor`                              | IndustrialCraft 2     | `input`, `metadata`, `replace`, `outputs`                                                                                                                                                  |
| `ic2:centrifuge`                              | IndustrialCraft 2     | `input`, `metadata`, `replace`, `outputs`                                                                                                                                                  |
| `ic2:block_cutter`                            | IndustrialCraft 2     | `input`, `metadata`, `replace`, `outputs`                                                                                                                                                  |
| `ic2:blast_furnace`                           | IndustrialCraft 2     | `input`, `metadata`, `replace`, `outputs`                                                                                                                                                  |
| `ic2:metal_former_extruding`                  | IndustrialCraft 2     | `input`, `metadata`, `replace`, `outputs`                                                                                                                                                  |
| `ic2:metal_former_cutting`                    | IndustrialCraft 2     | `input`, `metadata`, `replace`, `outputs`                                                                                                                                                  |
| `ic2:metal_former_rolling`                    | IndustrialCraft 2     | `input`, `metadata`, `replace`, `outputs`                                                                                                                                                  |
| `ic2:ore_washing`                             | IndustrialCraft 2     | `input`, `metadata`, `replace`, `outputs`                                                                                                                                                  |
| `ic2:canner_bottle`                           | IndustrialCraft 2     | `container`, `fill`, `output`                                                                                                                                                              |
| `ic2:canner_enrich`                           | IndustrialCraft 2     | `fluid`, `additive`, `output`                                                                                                                                                              |
| `ic2:fermenter`                               | IndustrialCraft 2     | `input`, `inputAmount`, `heat`, `output`, `outputAmount`                                                                                                                                   |
| `ic2:electrolyzer`                            | IndustrialCraft 2     | `input`, `inputAmount`, `euPerTick`, `ticksNeeded`, `outputs`                                                                                                                              |
| `ic2:semi_fluid_generator`                    | IndustrialCraft 2     | `fluidName`, `energyPerMb`, `energyPerTick`                                                                                                                                                |
| `ic2:fluid_heat_generator`                    | IndustrialCraft 2     | `fluidName`, `amount`, `heat`                                                                                                                                                              |
| `ic2:liquid_heatup`                           | IndustrialCraft 2     | `fluidName`, `fluidOutput`, `huPerMB`                                                                                                                                                      |
| `ic2:liquid_cooldown`                         | IndustrialCraft 2     | `fluidName`, `fluidOutput`, `huPerMB`                                                                                                                                                      |
| `ic2:matter_amplifier`                        | IndustrialCraft 2     | `input`, `amplification`, `metadata`, `replace`                                                                                                                                            |
| `ic2:recycler_blacklist`                      | IndustrialCraft 2     | `input`                                                                                                                                                                                    |
| `ic2:recycler_whitelist`                      | IndustrialCraft 2     | `input`                                                                                                                                                                                    |
| `ic2:scrapbox_drops`                          | IndustrialCraft 2     | `drop`, `weight`                                                                                                                                                                           |
| `ic2classic:macerator`                        | IC2 Classic           | `id`, `input`, `output`                                                                                                                                                                    |
| `ic2classic:compressor`                       | IC2 Classic           | `id`, `input`, `output`                                                                                                                                                                    |
| `ic2classic:extractor`                        | IC2 Classic           | `id`, `input`, `output`                                                                                                                                                                    |
| `ic2classic:sawmill`                          | IC2 Classic           | `id`, `input`, `output`                                                                                                                                                                    |
| `ic2classic:massfab_amplifier`                | IC2 Classic           | `input`, `amplification`, `id`                                                                                                                                                             |
| `ic2classic:recycler`                         | IC2 Classic           | `id`, `input`, `output`                                                                                                                                                                    |
| `ic2classic:electrolyzer_charge`              | IC2 Classic           | `id`, `input`, `output`, `energy`                                                                                                                                                          |
| `ic2classic:electrolyzer_discharge`           | IC2 Classic           | `id`, `input`, `output`, `energy`                                                                                                                                                          |
| `ic2classic:fluid_generator`                  | IC2 Classic           | `fluid`, `burnTicks`, `euPerTick`                                                                                                                                                          |
| `ic2classic:rare_earth`                       | IC2 Classic           | `value`, `items`                                                                                                                                                                           |
| `ic2classic:scrapbox`                         | IC2 Classic           | `drop`, `chance`                                                                                                                                                                           |
| `ic2classic:canner`                           | IC2 Classic           | `container`, `input`, `output`, `amount?`                                                                                                                                                  |
| `ic2classic:canner_fuel`                      | IC2 Classic           | `item`, `amount?`, `multiplier?`                                                                                                                                                           |
| `extrautils2:furnace`                         | Extra Utilities 2     | `input`, `output`                                                                                                                                                                          |
| `extrautils2:crusher`                         | Extra Utilities 2     | `input`, `output`, `secondary?`, `chance?`                                                                                                                                                 |
| `extrautils2:enchanter`                       | Extra Utilities 2     | `input`, `output`, `lapis`, `energy`, `gem`                                                                                                                                                |
| `extrautils2:resonator`                       | Extra Utilities 2     | `input`, `output`, `energy`, `ownerTag`                                                                                                                                                    |
| `extrautils2:generator_tnt`                   | Extra Utilities 2     | `input`, `energy`, `rate?`                                                                                                                                                                 |
| `extrautils2:generator_pink`                  | Extra Utilities 2     | `input`, `energy`, `rate?`                                                                                                                                                                 |
| `extrautils2:generator_netherstar`            | Extra Utilities 2     | `input`, `energy`, `rate?`                                                                                                                                                                 |
| `extrautils2:generator_ender`                 | Extra Utilities 2     | `input`, `energy`, `rate?`                                                                                                                                                                 |
| `extrautils2:generator_dragon`                | Extra Utilities 2     | `input`, `energy`, `rate?`                                                                                                                                                                 |
| `extrautils2:generator_ice`                   | Extra Utilities 2     | `input`, `energy`, `rate?`                                                                                                                                                                 |
| `extrautils2:generator_death`                 | Extra Utilities 2     | `input`, `energy`, `rate?`                                                                                                                                                                 |
| `extrautils2:generator_lava`                  | Extra Utilities 2     | `energy`, `rate`, `fluid`, `amount`                                                                                                                                                        |
| `extrautils2:generator_redstone`              | Extra Utilities 2     | `energy`, `rate`, `item`, `count`, `fluid`, `amount`                                                                                                                                       |
| `extrautils2:generator_slime`                 | Extra Utilities 2     | `energy`, `rate`, `item`, `count`, `item2`                                                                                                                                                 |
| `extrautils2:grid_power`                      | Extra Utilities 2     | `generator`, `multiplier`, `scaling`                                                                                                                                                       |
| `botania:apothecary`                          | Botania               | `output`, `inputs`                                                                                                                                                                         |
| `botania:brew`                                | Botania               | `brew`                                                                                                                                                                                     |
| `botania:brew_recipe`                         | Botania               | `brew`, `inputs`                                                                                                                                                                           |
| `botania:elven_trade`                         | Botania               | `outputs`, `inputs`                                                                                                                                                                        |
| `botania:flower_menu`                         | Botania               | `key`                                                                                                                                                                                      |
| `botania:flowers`                             | Botania               | `key`, `class`, `mod?`                                                                                                                                                                     |
| `botania:knowledge`                           | Botania               | `id`, `color`, `autoUnlock`                                                                                                                                                                |
| `botania:lexicon_category`                    | Botania               | `name`, `icon`, `priority`                                                                                                                                                                 |
| `botania:lexicon_entry`                       | Botania               | `name`, `category`, `icon?`, `priority?`, `knowledge?`                                                                                                                                     |
| `botania:lexicon_page`                        | Botania               | `entry`, `type`, `name`, `index?`, `resource?`, `recipe?`, `output?`, `brew?`, `bottom?`                                                                                                   |
| `botania:magnet_block`                        | Botania               | `block`, `meta`                                                                                                                                                                            |
| `botania:magnet_item`                         | Botania               | `item`                                                                                                                                                                                     |
| `botania:mana_alchemy`                        | Botania               | `output`, `input`, `mana`                                                                                                                                                                  |
| `botania:mana_conjuration`                    | Botania               | `output`, `input`, `mana`                                                                                                                                                                  |
| `botania:mana_infusion`                       | Botania               | `output`, `input`, `mana`                                                                                                                                                                  |
| `botania:orechid`                             | Botania               | `ore`, `weight`                                                                                                                                                                            |
| `botania:orechid_ignem`                       | Botania               | `ore`, `weight`                                                                                                                                                                            |
| `botania:pure_daisy`                          | Botania               | `input`, `output`, `time?`                                                                                                                                                                 |
| `botania:rune_altar`                          | Botania               | `output`, `mana`, `inputs`                                                                                                                                                                 |
| `astralsorcery:altar`                         | Astral Sorcery        | `tier`, `id`, `output`, `rows`, `key`, `starlight?`, `constellation?`, `outer?`, `attunement_slots`, `constellation_slots`, `trait_slots`                                                  |
| `astralsorcery:chalice_interaction`           | Astral Sorcery        | `probability`, `fluid1`, `fluid2`, `action`                                                                                                                                                |
| `astralsorcery:fountain`                      | Astral Sorcery        | `fluid`, `rarity`, `guaranteedAmount`, `additionalRandomAmount`                                                                                                                            |
| `astralsorcery:grindstone`                    | Astral Sorcery        | `recipe`                                                                                                                                                                                   |
| `astralsorcery:infusion`                      | Astral Sorcery        | `output`, `input`, `consumptionChance?`, `chalices?`                                                                                                                                       |
| `astralsorcery:infusion_low`                  | Astral Sorcery        | `output`, `input`, `consumptionChance?`, `chalices?`                                                                                                                                       |
| `astralsorcery:light_transmutation`           | Astral Sorcery        | `transmutation`, `constellation?`                                                                                                                                                          |
| `astralsorcery:lightwell`                     | Astral Sorcery        | `catalyst`, `fluid`, `productionMultiplier`, `shatterMultiplier`, `color`                                                                                                                  |
| `astralsorcery:constellation_map_effect`      | Astral Sorcery        | `constellation`, `enchantments`, `potions`                                                                                                                                                 |
| `astralsorcery:aevitas_ore_perk`              | Astral Sorcery        | `ore`, `weight`                                                                                                                                                                            |
| `astralsorcery:mineralis_ritual`              | Astral Sorcery        | `ore`, `weight`                                                                                                                                                                            |
| `astralsorcery:treasure_shrine`               | Astral Sorcery        | `ore`, `weight`                                                                                                                                                                            |
| `astralsorcery:perk_void_trash_replacement`   | Astral Sorcery        | `ore`, `weight`                                                                                                                                                                            |
| `astralsorcery:research`                      | Astral Sorcery        | `op?`, `name`, `tab`, `x`, `z`, `icon?`, `texture?`, `pages`, `connections?`, `from`, `to`                                                                                                 |
| `astralsorcery:constellation`                 | Astral Sorcery        | `type`, `name`, `color?`, `stars?`, `connections`, `phases?`, `signature?`, `constellation`                                                                                                |
| `astralsorcery:perk_tree`                     | Astral Sorcery        | `op`, `perk`, `x`, `y`, `to`, `connect`, `modifiers`, `multiplier`, `cap?`, `xp?`                                                                                                          |
| `armorplus:workbench`                         | ArmorPlus             | `pattern`, `key`, `ingredients`, `output`, `mirrored?`                                                                                                                                     |
| `armorplus:high_tech_bench`                   | ArmorPlus             | `pattern`, `key`, `ingredients`, `output`, `mirrored?`                                                                                                                                     |
| `armorplus:ulti_tech_bench`                   | ArmorPlus             | `pattern`, `key`, `ingredients`, `output`, `mirrored?`                                                                                                                                     |
| `armorplus:champion_bench`                    | ArmorPlus             | `pattern`, `key`, `ingredients`, `output`, `mirrored?`                                                                                                                                     |
| `armorplus:lava_infuser`                      | ArmorPlus             | `input`, `output`, `xp?`                                                                                                                                                                   |
| `avaritia:extreme_crafting`                   | Avaritia              | `pattern`, `key`, `ingredients`, `output`, `mirrored?`                                                                                                                                     |
| `avaritia:compressor`                         | Avaritia              | `name`, `output`, `cost`, `absolute?`, `ingredients`                                                                                                                                       |
| `extendedcrafting:table`                      | Extended Crafting     | `pattern`, `key`, `ingredients`, `output`, `mirrored?`, `tier?`                                                                                                                            |
| `extendedcrafting:ender`                      | Extended Crafting     | `pattern`, `key`, `ingredients`, `output`, `mirrored?`, `time?`                                                                                                                            |
| `extendedcrafting:compression`                | Extended Crafting     | `output`, `input`, `inputCount`, `catalyst`, `consumeCatalyst?`, `powerCost`, `powerRate?`                                                                                                 |
| `extendedcrafting:combination`                | Extended Crafting     | `output`, `cost`, `perTick?`, `input`, `pedestals`                                                                                                                                         |
| `betterwithmods:anvil`                        | Better With Mods      | `pattern`, `key`, `ingredients`, `output`, `mirrored?`                                                                                                                                     |
| `pyrotech:campfire`                           | Pyrotech              | `name`, `output`, `input`, `ticks`                                                                                                                                                         |
| `pyrotech:anvil`                              | Pyrotech              | `name`, `output`, `input`, `hits`, `type`, `tier`, `inherit?`                                                                                                                              |
| `pyrotech:barrel`                             | Pyrotech              | `name`, `output`, `inputs`, `fluid`, `time`                                                                                                                                                |
| `pyrotech:chopping_block`                     | Pyrotech              | `name`, `output`, `input`, `chops?`, `quantities?`, `inherit?`                                                                                                                             |
| `pyrotech:compacting_bin`                     | Pyrotech              | `name`, `output`, `input`, `amount`, `toolUses?`, `inherit?`                                                                                                                               |
| `pyrotech:compost_bin`                        | Pyrotech              | `name`, `output`, `input`, `value?`                                                                                                                                                        |
| `pyrotech:crude_drying_rack`                  | Pyrotech              | `name`, `output`, `input`, `time`, `inherit?`                                                                                                                                              |
| `pyrotech:drying_rack`                        | Pyrotech              | `name`, `output`, `input`, `time`, `inherit?`                                                                                                                                              |
| `pyrotech:pit_kiln`                           | Pyrotech              | `name`, `output`, `input`, `time`, `failureChance`, `failureItems`, `inherit?`                                                                                                             |
| `pyrotech:soaking_pot`                        | Pyrotech              | `name`, `output`, `input`, `fluid`, `campfire`, `time`                                                                                                                                     |
| `pyrotech:tanning_rack`                       | Pyrotech              | `name`, `output`, `input`, `rainFailureItem?`, `time`                                                                                                                                      |
| `pyrotech:stone_kiln`                         | Pyrotech              | `name`, `output`, `input`, `time`, `failureChance`, `failureItems`, `inherit?`                                                                                                             |
| `pyrotech:brick_kiln`                         | Pyrotech              | `name`, `output`, `input`, `time`, `failureChance`, `failureItems`                                                                                                                         |
| `pyrotech:stone_oven`                         | Pyrotech              | `name`, `output`, `input`, `time?`, `inherit?`                                                                                                                                             |
| `pyrotech:brick_oven`                         | Pyrotech              | `name`, `output`, `input`, `time?`                                                                                                                                                         |
| `pyrotech:stone_crucible`                     | Pyrotech              | `name`, `output`, `input`, `time`, `inherit?`                                                                                                                                              |
| `pyrotech:brick_crucible`                     | Pyrotech              | `name`, `output`, `input`, `time`                                                                                                                                                          |
| `pyrotech:stone_sawmill`                      | Pyrotech              | `name`, `output`, `input`, `time`, `blade`, `woodChips`, `inherit?`                                                                                                                        |
| `pyrotech:brick_sawmill`                      | Pyrotech              | `name`, `output`, `input`, `time`, `blade`, `woodChips`                                                                                                                                    |
| `pyrotech:worktable`                          | Pyrotech              | `name`, `recipe`, `tool?`, `toolDamage?`, `stages?`                                                                                                                                        |
| `pyrotech:worktable_blacklist`                | Pyrotech              | `recipe`                                                                                                                                                                                   |
| `pyrotech:worktable_whitelist`                | Pyrotech              | `recipe`                                                                                                                                                                                   |
| `pyrotech:pit_burn`                           | Pyrotech              | `name`, `output`, `inputMatcher`, `burnStages`, `totalBurnTimeTicks`, `fluidProduced?`, `failureChance`, `failureItems`, `requiresRefractoryBlocks`, `fluidLevelAffectsFailureChance`      |
| `pyrotech:bloomery`                           | Pyrotech              | `name`, `output`, `input`, `burnTimeTicks`, `experience`, `failureChance`, `bloomYieldMin`, `bloomYieldMax`, `slagCount`, `slagItem`, `failureItems`, `anvilTiers`, `langKey?`, `inherit?` |
| `pyrotech:wither_forge`                       | Pyrotech              | the same keys as `pyrotech:bloomery`                                                                                                                                                       |
| `pyrotech:bloomery_anvil`                     | Pyrotech              | `name`, `output`, `input`, `hits`, `type`, `tiers`                                                                                                                                         |
| `pyrotech:wither_forge_anvil`                 | Pyrotech              | `name`, `output`, `input`, `hits`, `type`, `tiers`                                                                                                                                         |
| `pyrotech:mechanical_compacting_bin`          | Pyrotech              | `name`, `output`, `input`, `amount`, `toolUses`                                                                                                                                            |
| `pyrotech:stages`                             | Pyrotech              | `target`, a device name; `stages`, a stage name or an `and`, `or` or `not` tree                                                                                                            |
| `pyrotech:lists`                              | Pyrotech              | `target`, one of eight list names; `item`                                                                                                                                                  |
| `pyrotech:biome_speed`                        | Pyrotech              | `target`, `drying_rack` or `crude_drying_rack`; `biome`; `speed`                                                                                                                           |
| `pyrotech:fuel_modifier`                      | Pyrotech              | `target`, `bloomery` or `wither_forge`; `fuel`; `value`                                                                                                                                    |

A bloomery or wither forge recipe needs a second entry in `pyrotech:bloomery_anvil` or `pyrotech:wither_forge_anvil` with the same `name`, or its bloom cannot be hammered. Remove a recipe from both bridges. A bloomery entry with `inherit: true` also adds the wither forge recipe and its anvil recipe; otherwise nothing is copied. `fluidProduced` and `langKey` are always written: a fluid or text, or `null` for none (`langKey` `null` takes the key from the input). The Worktable bridge adds recipes without a tool, and `mirrored: false` keeps a shaped recipe from matching its mirror image.

The `inherit` member, `false` unless set, also adds the recipe to the next tiers, as CraftTweaker's `inherit` does. The copy is named `<namespace>:<source machine>/<name>`, so a drying rack recipe `rdpl:x` is `rdpl:drying_rack/x` in the stone oven and `rdpl:stone_oven/drying_rack/x` in the brick oven. Only a granite anvil recipe is passed on (to ironclad and obsidian), an ironclad one only to obsidian. A bloomery recipe also gets its wither forge anvil recipe, with the hammer hits of the Pyrotech config. A chopping block recipe becomes four stone sawmill recipes, one per blade tier, named `pyrotech:chopping_block/<name>_tier_0` to `_tier_3`, each copied to the brick sawmill; two packs adding a chopping block recipe with the same path collide. A tier whose Pyrotech module is off is skipped.

The `ic2:` bridges load only under the experimental IndustrialCraft 2 and the `ic2classic:` bridges only under IndustrialCraft 2 Classic, since both use the mod id `ic2` and each bridge names a class only its build has (see [Pack options](02-how-packs-work.md#pack-options)). The Scrap Box drops of `ic2:scrapbox_drops` have no refresh: after a removal the remaining drops keep their old chance bounds. The built-in recipes of `extrautils2:furnace` mirror vanilla smelting, so a `remove` on that bridge never matches them; remove them through vanilla smelting, and use the bridge only to add furnace-only recipes.

### Left out

*recipe bridges*

These machines have no bridge, for the reasons given.

| Family                                                 | Why there is no bridge                                                       |
| ------------------------------------------------------ | ---------------------------------------------------------------------------- |
| Immersive Engineering thermoelectric heat sources      | The item is the key of the map, so there is no input and output pair to name |
| Immersive Engineering wires and crafting-table recipes | They live in the vanilla crafting registry, so no bridge is needed           |
| Mekanism ambient gas                                   | The input is a dimension id, so there is no item or gas to name              |
| Mekanism energized smelter                             | The machine has no add method                                                |
| IndustrialCraft 2 Recycler recipes                     | The machine holds no recipes, only the two lists that have a bridge          |
| IndustrialCraft 2 fluid container emptying and filling | IndustrialCraft 2 has no store for them, the machines work them out          |
| IndustrialCraft 2 furnace                              | It reads the vanilla furnace recipes, so no bridge is needed                 |
| IndustrialCraft 2 advanced crafting                    | They are crafting table recipes in the vanilla crafting registry             |
| IndustrialCraft 2 Classic furnace                      | It reads the vanilla furnace recipes, so no bridge is needed                 |
| IndustrialCraft 2 Classic advanced crafting            | They are crafting table recipes in the vanilla crafting registry             |
| IndustrialCraft 2 Classic ore and teleporter registry  | A scanner value table and a list of tile classes, not machine recipes        |
| Extra Utilities 2 furnace, survivalist and overclock   | They burn the vanilla fuel times, which a Forge fuel handler changes         |
| Extra Utilities 2 potion, enchant, culinary generators | Each computes its output from the stack, so there is no list to change       |

### Bridge log lines

*recipe bridges*

Each line names the file or bridge it is about. Most mean RDPL ignored the entry, call or bridge the line names; the lines marked info are for information only.

| Log line                                                                                                                                | Meaning                                                                                                                                                                            |
| --------------------------------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `Recipe bridge <id> needs an id like ie:crusher, ignoring it`                                                                           | A bridge file has no `id`                                                                                                                                                          |
| `<file> needs class, add and list, ignoring it`                                                                                         | A bridge file lacks one of its three required keys                                                                                                                                 |
| `<file> sets machine without an adapter, ignoring it`                                                                                   | A `machine` key was given with no `adapter`                                                                                                                                        |
| `<file> sets adapter with class, add, list or refresh, ignoring it`                                                                     | An `adapter` bridge also gives `class`, `add`, `list` or `refresh`                                                                                                                 |
| `<file> names the adapter <name>, which this RDPL does not have or whose mod is not loaded, ignoring it`                                | The adapter name is unknown, or its mod is missing                                                                                                                                 |
| `<file> names an adapter and needs machine, ignoring it`                                                                                | An `adapter` bridge has no `machine`                                                                                                                                               |
| `The enderio_xml adapter has no machine <machine>, it knows <list>`                                                                     | The `machine` is not one of `alloying`, `sagmilling`, `enchanting` or `slicing`                                                                                                    |
| `Recipe bridge machine <machine> (enderio_xml): could not <what>: <cause>`                                                              | Ender IO refused a list, removal or added recipe; the entry is skipped                                                                                                             |
| `Machine recipes <file>: <reason>, skipping it`                                                                                         | An `enderio_xml` entry has a wrong count, an unknown item or enchantment, an empty ore name or a bad chance                                                                        |
| `Recipe bridge <id>: the class <class> was not found, ignoring it`                                                                      | The `class` is not in the loaded mods                                                                                                                                              |
| `Recipe bridge <id>: the class <class> cannot be used on this side, it needs <mod>`                                                     | The class needs a mod that is not on this side                                                                                                                                     |
| `<file> needs list.field, ignoring it`                                                                                                  | The `list` has no `field`                                                                                                                                                          |
| `<file>: <part> needs exactly one of method and new, ignoring it`                                                                       | A call names both `method` and `new`, or neither                                                                                                                                   |
| `<file>: then needs a method, ignoring the bridge's <part>`                                                                             | A `then` entry has no `method`, or has `new`                                                                                                                                       |
| `<file>: argument <n> '<text>' is not name:kind, ignoring the bridge's <part>`                                                          | An `args` entry is not `name:kind`                                                                                                                                                 |
| `<file>: <arg> is <value>, which is not <kind>, skipping it`                                                                            | A machine entry's value does not fit its argument kind                                                                                                                             |
| `Recipe bridge <id>: adding entry <n> of <file> failed: <message>`                                                                      | The add call threw while adding that entry                                                                                                                                         |
| `Recipe bridge <id>: refresh failed: <message>`                                                                                         | The `refresh` call threw                                                                                                                                                           |
| `Recipe bridge <id>: list path <field> stops at <get> (no such method), ignoring it`                                                    | The `get` method does not exist on the field                                                                                                                                       |
| `Recipe bridge <id>: list.field resolves to <class>, which is not a List, Map, Multimap or array, ignoring it`                          | The field is not a kind of list RDPL can read                                                                                                                                      |
| `Recipe bridge <id>: a map store with new needs list.key, ignoring it`                                                                  | A map store adds through `new` without a `key`                                                                                                                                     |
| `Recipe bridge <id>: an array store cannot grow, ignoring the add`                                                                      | An array store is full, so the add is skipped                                                                                                                                      |
| `Recipe bridge <id>: an array store cannot shrink, ignoring the removal`                                                                | A removal would shrink an array store                                                                                                                                              |
| `Recipe bridge <id>: cannot read <class> at <path>, so it is never matched`                                                             | An entry's input or output path cannot be read, so it never matches                                                                                                                |
| `<file> has a remove object with no usable input or output text, ignoring it`                                                           | A `remove` object names no text that can match                                                                                                                                     |
| `Machine recipes <file> needs a bridge id like ie:crusher, ignoring it`                                                                 | A `machine_recipes` file has no `bridge`                                                                                                                                           |
| `Machine recipes <file> skipped, bridge <id> needs <mod>`                                                                               | Info only: the bridge's `requires` mod is missing                                                                                                                                  |
| `Machine recipes <file> name the bridge <id>, which no pack or loaded mod provides, ignoring it`                                        | No pack or loaded mod provides the bridge                                                                                                                                          |
| `Machine recipes <file>: a remove entry names no input, output or shape, skipping it`                                                   | A `remove` entry names none of `input`, `output` or `shape`                                                                                                                        |
| `Recipe bridge <id> in <file> is already defined by <file>, ignoring it`                                                                | Two packs define the same bridge id                                                                                                                                                |
| `Parsing error in shipped recipe bridge <id>, ignoring it: <message>`                                                                   | A bridge file shipped in RDPL does not parse                                                                                                                                       |
| `Could not read the recipe bridges shipped with RDPL: <message>`                                                                        | The shipped bridges could not be read                                                                                                                                              |
| `Left <n> entry(ies) of bridge <id> alone, they name a replaced item where RDPL cannot rewrite it`                                      | Info only: a swap left ore name entries of the bridge unchanged                                                                                                                    |
| `Recipe bridge <id>: list.by key needs list.field to resolve to a Map, but it resolves to <class>, ignoring it`                         | `list.by` is set on a field that is not a map                                                                                                                                      |
| `Recipe bridge <id>: list.kind forge_registry needs list.field to resolve to a Forge registry, but it resolves to <class>, ignoring it` | `list.kind` is set on a field that is not a Forge registry                                                                                                                         |
| `Recipe bridge <id>: the Forge registry has no names, ids and owners tables this RDPL can edit, ignoring it`                            | The registry's inner tables could not be found, so it cannot be edited                                                                                                             |
| `Recipe bridge <id>: registering <entry> in the Forge registry failed: <message>`                                                       | An added object was refused by the registry                                                                                                                                        |
| `Recipe bridge <id>: putting <name> back into the Forge registry failed: <message>`                                                     | A reload could not restore a removed registry entry                                                                                                                                |
| `Recipe bridge <id>: list.sort needs a List store, ignoring it`                                                                         | `list.sort` is set on a store that is not a list                                                                                                                                   |
| `Recipe bridge <id>: list.sort path <path> does not give a number on <class>, ignoring the sort`                                        | The sort path ends on something that is not a number, so the order stays                                                                                                           |
| `<file> sets list.by with list.kind, ignoring it`                                                                                       | A `list` sets both `by` and `kind`                                                                                                                                                 |
| `<file> sets refresh_with without refresh, ignoring it`                                                                                 | A bridge gives values for a refresh call it does not have                                                                                                                          |
| `Machine recipes <file>: remove all does not work on the adapter bridge <id>, ignoring it`                                              | `{ "all": true }` was used on a bridge with an `adapter`                                                                                                                           |
| `The <adapter> adapter has no machine <machine>, it knows [<list>]`                                                                     | For `appliedenergistics2_native`, `chisel_native`, `draconicevolution_native`, `industrialforegoing_native`, `ic2classic_native` or `extrautils2_native`, the `machine` is unknown |
| `Recipe bridge machine <machine> (<adapter>): could not <what>: <cause>`                                                                | The same line as for `enderio_xml`, written by every adapter when the mod refused or a call failed                                                                                 |
| `<where>: <why>, skipping it`                                                                                                           | An Applied Energistics 2, Chisel, Draconic Evolution or Industrial Foregoing adapter entry was refused, such as a group that exists or a bad height                                |
| `Tinkers material in <file> needs a lowercase id with no spaces, got '<id>', skipping it`                                               | A `tinker_materials` entry has a bad `id`                                                                                                                                          |
| `Tinkers material <id> in <file> already exists, skipping it`                                                                           | Tinkers already has a material of that id                                                                                                                                          |
| `Tinkers material <id> in <file> names the fluid <fluid>, which is not registered, skipping the material`                               | The `fluid` of a material is not a registered fluid                                                                                                                                |
| `Tinkers refused material <id> from <file>, see the Tinkers log`                                                                        | Tinkers did not take the material                                                                                                                                                  |
| `Tinkers material <id> in <file> names the unknown trait <trait>, skipping the trait`                                                   | A name in `traits` is not a Tinkers trait; the other traits still apply                                                                                                            |
| `Mekanism infusion type in <file> needs a name and a texture, skipping it`                                                              | An `infusion_types` entry lacks `name` or `texture`                                                                                                                                |
| `Mekanism infusion type <name> in <file> already exists, skipping it`                                                                   | Mekanism already has a type of that name                                                                                                                                           |
| `Mekanism infusion type <name> in <file>: could not register it: <cause>`                                                               | Mekanism refused the type                                                                                                                                                          |
| `Mekanism infusion type <name> in <file> has an item without a known item or an amount of 1 or more, skipping it`                       | An entry of `items` has an unknown item or a bad `amount`; the type itself is still registered                                                                                     |
| `Mekanism infusion types: Mekanism has no class <class>, so no infusion type is registered`                                             | The Mekanism on this side lacks the infusion API classes                                                                                                                           |

## Folder list

*reference*

Every folder, with its full path and a link to the section that describes it, is in [Where files go](01-getting-started.md#where-files-go).

## Commands

*reference*

### Your own commands

*commands*

`/rdpl` runs on your own machine and needs no permissions, because everything it touches is yours. A reload rescans the folder you own, re-applies your [property overrides](03-blocks-and-items-2.md#property-overrides) to your own copy of the blocks and items, and refreshes your own resources; it reaches no server, so the server's copy is reloaded with `/rdplserver reload` instead. In single player the two are one machine, so `/rdpl reload` also reloads the integrated server's loot tables, advancements and functions, the same as vanilla's own reload. It works on any server, whether or not the server has the mod.

| Command                                                                                       | Level        | What it does                                                                                                                                                                                                     |
| --------------------------------------------------------------------------------------------- | ------------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdpl list`                                                                                  | none         | Every loaded pack, its priority, and what it contains. Click a pack to look up a file in it                                                                                                                      |
| `/rdpl which <namespace:path>`                                                                | none         | Which pack provides a given file, and which packs it shadows                                                                                                                                                     |
| `/rdpl reload`                                                                                | none         | Rescan the folder, re-apply your property overrides and refresh your own resources. It reaches no server, so the server's copy is reloaded with `/rdplserver reload`; recipes need a restart                     |
| `/rdpl reload <group>`                                                                        | none         | Reload just one kind, `textures`, `models`, `languages`, `sounds` or `shaders`                                                                                                                                   |
| `/rdpl unused`                                                                                | none         | Files in your packs that nothing has asked for yet, usually a typo in a path                                                                                                                                     |
| `/rdpl config unused`                                                                         | none         | Option files in `rdploader/config` that no installed pack defines any more                                                                                                                                       |
| `/rdpl config prune`                                                                          | none         | Delete those files                                                                                                                                                                                               |
| `/rdpl pixelmap <namespace:path>`                                                             | none         | What a [pixel map](03-blocks-and-items-1.md#textures-written-as-pixel-maps) came out as, character by character                                                                                                  |
| `/rdpl biome list`                                                                            | none         | Every biome that can generate, and its id                                                                                                                                                                        |
| `/rdpl biome list all`                                                                        | none         | The same, including the biomes nothing can generate                                                                                                                                                              |
| `/rdpl biome here`                                                                            | none         | The biome you are standing in                                                                                                                                                                                    |
| `/rdpl dumpregistry`                                                                          | the server's | Linked. Writes every block and item id, with metas and default NBT, to `rdpl-registry.txt` in the server's folder                                                                                                |
| `/rdpl biome find <name>`                                                                     | the server's | Linked. Passed to `/rdplserver biome find`, the only side that knows the seed                                                                                                                                    |
| `/rdpl team`                                                                                  | none         | The sides a pack has fielded, each in its own color, which one you are on, and who leads each                                                                                                                    |
| `/rdpl team join [name]`                                                                      | none         | Join a side. Only sides a pack leaves open are offered; a side of mobs is not one you can walk into. Leave the name off to be put on the side with the fewest players among those that take players by `balance` |
| `/rdpl team leave`                                                                            | none         | Leave the side you are on                                                                                                                                                                                        |
| `/rdpl team vote <player>`                                                                    | none         | Vote for who leads your side, where the pack chooses its lead by a vote. A tie leaves nobody leading                                                                                                             |
| `/rdpl team claim`                                                                            | none         | Take the lead of your side, where the pack lets it be claimed and nobody on the side holds it                                                                                                                    |
| `/rdpl round start`                                                                           | none         | Start the round, where the pack holds it in a lobby (`opens.by`). For the lead of a side, or an operator                                                                                                         |
| `/rdpl round reset`                                                                           | none         | Reset the running round, or call a vote to, as the pack's `reset` allows. For the lead of a side, a player on a side the pack lets call a vote, or an operator                                                   |
| `/rdpl round vote yes`, `no`                                                                  | none         | Vote in a running vote to reset the round. For a player on a side                                                                                                                                                |
| `/rdpl team members [side]`                                                                   | none         | Linked. The players on each side, or on the one named                                                                                                                                                            |
| `/rdpl team join <side> <player>`                                                             | the server's | Linked. Put a player on a side at once, firing `team_join`. For an operator                                                                                                                                      |
| `/rdpl round end`                                                                             | the server's | Linked. Finish the running round through the normal finish, firing `round_end`. For an operator                                                                                                                  |
| `/rdpl round scores`                                                                          | none         | Linked. Each side's score this round                                                                                                                                                                             |
| `/rdpl intro [player] [now]`                                                                  | none         | Linked. Replay the intro on the next join, or with `now` at once. Another player needs an operator                                                                                                               |
| `/rdpl oregen`, `generators`, `gate`, `dimensions`, `pregen`, `intro`, `goto`, `vein`, `game` | the server's | Linked. Passed word for word to `/rdplserver`, which decides, so see the table below                                                                                                                             |

**Which server subcommands are linked, and why the rest are not.** A server subcommand gets a passthrough exactly when the client has no meaning of its own for that name: `oregen`, `generators`, `gate`, `dimensions`, `pregen`, `intro`, `goto`, `vein`, `team` and `game` can only ever mean the server's, so `/rdpl` hands them over. The six the client also has, `reload`, `list`, `which`, `unused`, `config` and `biome`, keep their own meaning of your packs and your client, and forwarding them would take that away. `biome find` is the one part of a shared name that belongs to the server anyway, since only the server knows the world seed, so that one form is passed on while `biome list` and `biome here` stay with you. That also settles the permission: the server's own operator check decides it, and a client can neither cheat it nor be told a fabricated answer.

**`/rdpl` reaches the server command too.** Anything `/rdpl` does not handle itself, `oregen`, `generators`, `gate`, `dimensions`, `pregen`, `intro`, `goto`, `vein`, `team` and `game`, is passed straight through to `/rdplserver` and offered in tab completion, so there is one command to type in single player. It is passed on word for word and the server decides as it always would, permissions and all, so nothing is opened up by typing the shorter name. The subcommands both have, `reload`, `list`, `which`, `unused`, `biome` and `config`, stay with `/rdpl` and mean the client's own packs. `biome find` is the one exception inside a shared name: only the server knows the world seed, so that form is passed on while `biome list` and `biome here` answer from your own client.

**Day-to-day editing:** `/rdpl reload textures` is much faster than F3+T in a large modpack. F3+T still works and reloads everything. Use plain `/rdpl reload` when you *add* or *delete* a file, since that changes what the folder contains.

### Server commands

*commands*

On a dedicated server, `/rdplserver` does the same for the server's own copy of the folder. The Level column is the permission level a sender needs: `3` is an operator, `2` also admits command blocks, `0` is any player, and `4` is above operator and reaches nobody. Only `intro`, `team`, `card`, `data` and the three `goto` forms are open below operator, and `goto` is the one a pack can move.

#### Packs and files

*server commands*

| Command                                                                       | Level | What it does                                                                                                                                                                                                                                                                                    |
| ----------------------------------------------------------------------------- | ----- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdplserver reload`                                                          | 3     | Rescan the server's folder and reload the folders in the table below                                                                                                                                                                                                                            |
| `/rdplserver list`                                                            | 3     | Every pack the server loaded, its priority, and what it contains                                                                                                                                                                                                                                |
| `/rdplserver which <namespace:path>`                                          | 3     | Which pack provides a given file, and which packs it shadows                                                                                                                                                                                                                                    |
| `/rdplserver unused`                                                          | 3     | Files in the server's packs that nothing has asked for                                                                                                                                                                                                                                          |
| `/rdplserver config unused`                                                   | 3     | Option files in `rdploader/config` that no installed pack defines any more                                                                                                                                                                                                                      |
| `/rdplserver config prune`                                                    | 3     | Delete those files                                                                                                                                                                                                                                                                              |
| `/rdplserver dumpregistry`                                                    | 3     | Writes every block and item id, with metas, variants and default NBT, to `rdpl-registry.txt` in the server's folder, and replies with the path and counts                                                                                                                                       |
| `/rdplserver weight [player]`                                                 | 3     | Prints the player's carried weight, limit, tier and movement speed, or says item weights are off                                                                                                                                                                                                |
| `/rdplserver weight held`                                                     | 3     | Prints the weight of the item in your main hand: each, the whole stack, and the item alone when it is a container that counts its contents                                                                                                                                                      |
| `/rdplserver locks [player]`                                                  | 3     | Prints which [item lock](04-crafting-loot-and-trade.md#item-locks) groups are open for the player and how many recipes the [recipe locks](04-crafting-loot-and-trade.md#recipe-locks) bar from them (the first ten by name). Says so when no locks are defined                                  |
| `/rdplserver ender <player> list`                                             | 3     | Lists the slots in the player's [ender store](03-blocks-and-items-1.md#containers), online or not                                                                                                                                                                                               |
| `/rdplserver ender <player> give`                                             | 3     | Moves the item stack in your main hand into the player's ender store, merging into matching stacks first, and says so when there is no room                                                                                                                                                     |
| `/rdplserver ender <player> take <slot>`                                      | 3     | Moves the stack in that slot (counting from 1) into your inventory; what does not fit stays in the slot                                                                                                                                                                                         |
| `/rdplserver ender <player> clear [slot]`                                     | 3     | Empties that slot, or the whole store without a slot                                                                                                                                                                                                                                            |
| `/rdplserver scriptdata list world`                                           | 3     | Lists the keys of the world's [script data](09-control-1.md#scripting). Says so when it is empty                                                                                                                                                                                                |
| `/rdplserver scriptdata list player <player>`                                 | 3     | Lists the keys of that online player's script data                                                                                                                                                                                                                                              |
| `/rdplserver scriptdata list team <team>`                                     | 3     | Lists the keys of that team's script data. The team must be one a pack defines                                                                                                                                                                                                                  |
| `/rdplserver scriptdata get <world, player <player> or team <team>> <key>`    | 3     | Prints the value of one key: text, a number or true or false. Refused when the key is not set                                                                                                                                                                                                   |
| `/rdplserver scriptdata remove <world, player <player> or team <team>> <key>` | 3     | Removes one key. Refused when the key is not set                                                                                                                                                                                                                                                |
| `/rdplserver scriptdata clear <world, player <player> or team <team>>`        | 3     | Removes every key of that scope                                                                                                                                                                                                                                                                 |
| `/rdplserver diet <player> [get]`                                             | 3     | Prints how many different foods the player has in the diet memory and how many foods they have ever eaten. Refused when no pack defines a [diet](04-crafting-loot-and-trade.md#food-variety)                                                                                                    |
| `/rdplserver diet <player> reset`                                             | 3     | Clears the player's eaten foods back to the starting state, then prints the new counts                                                                                                                                                                                                          |
| `/rdplserver hearts <player> [get]`                                           | 3     | Prints the player's current hearts and maximum health                                                                                                                                                                                                                                           |
| `/rdplserver hearts <player> reset`                                           | 3     | Puts the player's heart counters back to the starting hearts the way a round reset does: loss counters stay, the rest are cleared. Then prints the new hearts                                                                                                                                   |
| `/rdplserver exposure <player> [get]`                                         | 3     | Prints each [exposure](05-creatures-and-hazards-2.md#exposures) with the player's current level and its highest level. Refused when no pack defines an exposure                                                                                                                                 |
| `/rdplserver exposure <player> reset`                                         | 3     | Clears every exposure level and damage timer of the player. A player still standing in the source gets the level back at the next scan                                                                                                                                                          |
| `/rdplserver schedule list`                                                   | 3     | Lists each [schedule](05-creatures-and-hazards-1.md#schedules) with its id, the function it runs and when it runs next: in how many ticks, then daily for an `at` schedule, or never again for a one time schedule that has run. The id is the file's `id`, or the file's name when it has none |
| `/rdplserver schedule run <id>`                                               | 3     | Runs that schedule's function now as the server, whatever its conditions say, and leaves its timer as it was                                                                                                                                                                                    |

`/rdplserver reload` rescans the folder first, then reloads the folders in this table, and it adds, removes and re-levels [pack commands](#pack-commands). Everything else is read once when the server starts, so a change to it needs a restart. The recipe folders are in that second group: `recipes`, `recipe_swaps`, `craft_rules` and `recipe_removals` are applied while the game builds its recipes at startup, and a reload does not run that again. `recipe_locks` is the one recipe folder that reloads.

| Folders                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  | Reloads on `/rdplserver reload`                                                                                                                                                                  |
| -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `advancements`, `loot_tables`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            | Yes, the game reloads its own copies                                                                                                                                                             |
| `config`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 | Yes, read on the rescan                                                                                                                                                                          |
| `teams`, `scoring`, `dice`, `games`, `cards`, `dialogs`, `hearts`, `diets`, `scripts`, `syncdata`, `zones`, `hurt_rules`, `schedules`, `spawn_locks`, `spawn_swaps`, `item_locks`, `recipe_locks`, `recipe_bridges`, `machine_recipes`, `weights`, `overrides`, `entity_overrides`, `brewing`                                                                                                                                                                                                                                                                                                                                                                                                                                                            | Yes, each is loaded again by the reload                                                                                                                                                          |
| `loot_injections`, `loot_removals`, `block_drops`, `player_loot`, `soulbound`, `columns`, `veins`, `paired_doors`, `carries`, `harvests`, `flower_spreads`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               | Yes, each is read again after the rescan                                                                                                                                                         |
| `blocks`, `items`, `fluids`, `fluid_rules`, `materials`, `tabs`, `sounds`, `potions`, `potion_types`, `enchantments`, `recipes`, `recipe_swaps`, `craft_rules`, `recipe_removals`, `furnace`, `fuels`, `functions`, `worldgen`, `worldtemplates`, `gates`, `exposures`, `caveregions`, `dimensions`, `celestial`, `portalframes`, `worldintro`, `structures`, `villages`, `structuremaps`, `citymaps`, `pathintersects`, `dungeons`, `dungeonthemes`, `blastplaster`, `gamerules`, `raids`, `biomes`, `entities`, `villagers`, `trades`, `tooltips`, `oredict`, `langgates`, `registry_remap`, `disabled`, `hardness`, `mob_drops`, `anvils`, `affixes`, `gems`, `enchanting`, `sleeping`, `leaf_decay`, `orders`, `ranks`, `commands`, `command_guards` | No, these are read at startup and need a restart                                                                                                                                                 |
| `for_each`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               | Yes, the generators run again. A change to the `items`, `blocks`, `recipes`, `furnace` or `oredict` files they write needs a restart; see [Generators](04-crafting-loot-and-trade.md#generators) |

#### World and generation

*server commands*

| Command                                   | Level | What it does                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| ----------------------------------------- | ----- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdplserver oregen`                      | 3     | Running totals of ore generation that was blocked, per mod and type                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `/rdplserver generators`                  | 3     | Running totals of world generators that were blocked, per mod and type                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `/rdplserver biome`                       | 3     | Every biome that can generate on the server                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `/rdplserver biome list [all]`            | 3     | The same with each biome's id, and `all` includes the ones nothing can generate                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `/rdplserver biome here`                  | 3     | The biome you are standing in, then the cave region (or `none`) and the structures there. The console is standing nowhere, so from there it asks for a player instead                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `/rdplserver biome here <player>`         | 3     | The biome, cave region and structures at that player, which is the form the console and a script want                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `/rdplserver biome find <name>`           | 3     | The nearest place a biome generates, without generating chunks to look                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `/rdplserver dimensions`                  | 3     | Every dimension, including the ones packs added, each with a second line of its traits (gravity, fall damage, arrow gravity, day length, rain, snow), its environments and the one in use, its season and day, and whether its file overlays an existing dimension or the dimension is the pack's own                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `/rdplserver vein <entry> [radius]`       | 3     | Where a `vein` shaped worldgen entry has its veins seeded within that many chunks (1 to 64, default 8) of where it is run, nearest first, whether or not those chunks exist yet. `/rdpl vein` forwards to it                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `/rdplserver tree <x> <y> <z> [grow [n]]` | 3     | With no `grow`, prints the growing tree at that base or sapling, or at any block that tree placed: its rule or sapling, the picked shape with its turn and mirror, step so far out of the total, height and width of the final shape, phase, mode, progress toward the next step, age, the last reason it did not grow, how many blocks it owns and has lost, and how many logs sit loose from the trunk (0 when it is sound). A felled tree says how many leaves it still has to release. Says `no tree at x y z` when there is none. `grow n` (1 by default, at most 64) runs n steps at once, sapling stages first, with no chance, light or condition test; room is still checked. On a matched sapling with `trees` and no tree yet, the first `grow` starts it |

#### Gate commands

*server commands*

| Command                                   | Level | What it does                      |
| ----------------------------------------- | ----- | --------------------------------- |
| `/rdplserver gate list`                   | 3     | Every gate and whether it is open |
| `/rdplserver gate check <player>`         | 3     | Which gates a player has passed   |
| `/rdplserver gate grant <player> <gate>`  | 3     | Open a gate for a player          |
| `/rdplserver gate revoke <player> <gate>` | 3     | Close one again                   |

#### Synced data commands

*server commands*

`<target>` is `world`, or a player: a name, or a selector that picks one player. `<team>` is a scoreboard team name. `<name>` is the value's name. Each command answers in chat, and a set that the rules refuse says so there and in the log.

| Command                                                  | Level | What it does                                                                                                                                                                |
| -------------------------------------------------------- | ----- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdplserver data set <target> <name> <value>`           | 2     | Sets a declared value, of the type it was declared with. The text can hold spaces                                                                                           |
| `/rdplserver data set <target> <name> <type> <value>`    | 2     | Sets a value naming its type, `text`, `number` or `bool`. A name with no file needs the type, and one with a file needs its own type. A bool is `true`, `false`, `1` or `0` |
| `/rdplserver data add <target> <name> <amount>`          | 2     | Adds a number to a number value, starting from its default or 0. A value that is not a number is refused                                                                    |
| `/rdplserver data remove <target> <name>`                | 2     | Removes the value, so its default, or nothing, shows again                                                                                                                  |
| `/rdplserver data get <target> <name>`                   | 2     | Says what a read gives: for a player their own value, then their team's, then the world's, then the default; for the world its value, then the default                      |
| `/rdplserver data list [target]`                         | 2     | Lists the values set for a target, the world when left out. Defaults are not listed                                                                                         |
| `/rdplserver data team <team> set <name> <value>`        | 2     | Sets a declared value for a team, of the type it was declared with. A team that does not exist is refused                                                                   |
| `/rdplserver data team <team> set <name> <type> <value>` | 2     | Sets a team value naming its type, as for a player                                                                                                                          |
| `/rdplserver data team <team> add <name> <amount>`       | 2     | Adds a number to a team's number value, starting from its default or 0                                                                                                      |
| `/rdplserver data team <team> remove <name>`             | 2     | Removes the team's value, so the world's value, its default, or nothing shows again for its members. Works for a team that no longer exists                                 |
| `/rdplserver data team <team> get <name>`                | 2     | Says the team's own value, then the default                                                                                                                                 |
| `/rdplserver data team <team> list`                      | 2     | Lists the values set for a team. Defaults are not listed                                                                                                                    |

#### Portway commands

*server commands*

| Command                                                          | Level | What it does                                                                                                                                                                                                            |
| ---------------------------------------------------------------- | ----- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdplserver portway list <player>`                              | 2     | The stops on a player's list                                                                                                                                                                                            |
| `/rdplserver portway grant <player> <x> <y> <z> [dimension]`     | 2     | Adds the portway at that position to the list its `scope` names: the global list for a global portway, the player's team list for a `team` one, otherwise the player's own. The dimension is the sender's when left out |
| `/rdplserver portway forget <player> <x> <y> <z> [dimension]`    | 2     | Removes one stop from a player's list                                                                                                                                                                                   |
| `/rdplserver portway forget <player> all`                        | 2     | Empties a player's list                                                                                                                                                                                                 |
| `/rdplserver portway forget <player> network <name>`             | 2     | Removes the stops of one network                                                                                                                                                                                        |
| `/rdplserver portway global list`                                | 2     | The stops every player knows, the portways with `global` set                                                                                                                                                            |
| `/rdplserver portway global forget <x> <y> <z> [dimension]`      | 2     | Removes one stop from the shared global list; `all` and `network <name>` work in place of the position                                                                                                                  |
| `/rdplserver portway team <name> list`                           | 2     | The stops a team shares                                                                                                                                                                                                 |
| `/rdplserver portway team <name> forget <x> <y> <z> [dimension]` | 2     | Removes one stop from a team's list; `all` and `network <name>` work in place of the position                                                                                                                           |
| `/rdplserver portway send <player> <x> <y> <z> [dimension]`      | 2     | Sends a player to the portway there, with carrying, sounds, particles and the arrive card, and without the gate, price or cooldown                                                                                      |
| `/rdplserver portway cooldown <player> <seconds>`                | 2     | Sets how long a player must wait before the next trip. `0` clears it                                                                                                                                                    |

#### Pregeneration commands

*server commands*

| Command                               | Level | What it does                                                                                                               |
| ------------------------------------- | ----- | -------------------------------------------------------------------------------------------------------------------------- |
| `/rdplserver pregen <radius>`         | 3     | Make every chunk within that many chunks of where it is run. See [Pregeneration](07-generating-the-world.md#pregeneration) |
| `/rdplserver pregen <radius> relight` | 3     | Run only the lighting pass over land that already exists                                                                   |
| `/rdplserver pregen status`           | 3     | How far along a run is                                                                                                     |
| `/rdplserver pregen stop`             | 3     | End it                                                                                                                     |

#### Players, teams and rounds

*server commands*

| Command                                                                                  | Level | What it does                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| ---------------------------------------------------------------------------------------- | ----- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdplserver intro [player] [now]`                                                       | 0     | Let the world intro play again on the next join, or with `now` play it at once, the way the script call `rdpl.playIntro()` does. With no player it is you, and any player may run it. Naming another player needs level 3. `now` does nothing for a player on a vanilla client, one already reading the intro, or one with no page for them                                                                                                                                                                                                               |
| `/rdplserver sneak [on\|off]`                                                            | 0     | Switch sneak growth off or on for yourself where the environment has `growth.sneak.toggle` (no word flips it); anywhere else it only says the effect is off. Any player may run it                                                                                                                                                                                                                                                                                                                                                                        |
| `/rdplserver team`, `team join [name]`, `team leave`, `team vote <player>`, `team claim` | 0     | The same as the `/rdpl team` forms above, which are passed to these                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `/rdplserver round start`                                                                | 0     | The same as `/rdpl round start`, which is passed to it                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `/rdplserver round reset`, `round vote yes`, `round vote no`                             | 0     | The same as the `/rdpl round` forms above, which are passed to these                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `/rdplserver card <rule> [players]`                                                      | 2     | Show a [card rule](08-game-modes.md#cards) to the players named, or to yourself, by its id or file name. `when`, `repeat` and `cooldown` are skipped                                                                                                                                                                                                                                                                                                                                                                                                      |
| `/rdplserver card <rule> [players] key=value...`                                         | 2     | As the command above, and each `key=value` replaces `{key}` in the card's title and lines. Words after a pair without `=` belong to its value                                                                                                                                                                                                                                                                                                                                                                                                             |
| `/rdplserver talk <number>`                                                              | 0     | Pick a reply by its number in the dialog that is open. A vanilla client's clickable replies run it. [Dialogs](08-game-modes.md#dialogs)                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `/rdplserver talk open <players> <dialog> <npc>`                                         | 2     | Open a dialog for the players named, with the entity named as the speaker, by the dialog's id or file name. The speaker must be in the player's world and within 8 blocks. [Dialogs](08-game-modes.md#dialogs)                                                                                                                                                                                                                                                                                                                                            |
| `/rdplserver team members [side]`                                                        | 0     | The players on each side, or on the one named, in the side's color. A side with nobody says so. The same as `/rdpl team members`, which is passed to it                                                                                                                                                                                                                                                                                                                                                                                                   |
| `/rdplserver team join <side> <player>`                                                  | 3     | Put that player on the side now, through the same join a player's own `team join` takes, so `team_join` fires. It joins at once even while a round runs. Refused for an unknown side or one a pack leaves closed                                                                                                                                                                                                                                                                                                                                          |
| `/rdplserver team set <player> [side]`                                                   | 3     | Put that player on the side now, through the same join as `team join <side> <player>`, so `team_leave` fires for the side they leave and `team_join` for the new one. Without a side the player goes to the smallest side that balances. Refused for an unknown side or one a pack leaves closed                                                                                                                                                                                                                                                          |
| `/rdplserver team remove <player>`                                                       | 3     | Take that player off their side, so `team_leave` fires. Says so when the player is on no side                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `/rdplserver round end`                                                                  | 3     | Finish the running round through the normal finish, so the scores are awarded, the results show and `round_end` fires. Refused when no round is running, or the lobby holds one                                                                                                                                                                                                                                                                                                                                                                           |
| `/rdplserver round scores`                                                               | 0     | Each side's score this round, one line per side in its color, listing every score objective of the round. The same as `/rdpl round scores`, which is passed to it                                                                                                                                                                                                                                                                                                                                                                                         |
| `/rdplserver raid list`                                                                  | 3     | Every raid underway in any dimension: its raid, target kind, dimension, position and wave                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `/rdplserver raid stop [raid\|player]`                                                   | 3     | Stop the raids underway, with nothing named all of them, with a raid named those of that raid, with a player named the raids on that player or on their base. A stopped raid ends without a victory or a defeat                                                                                                                                                                                                                                                                                                                                           |
| `/rdplserver raid <raid> [player or x y z]`                                              | 3     | Start the named [raid](08-game-modes.md#raids) at a player, at a position or, with neither, at yourself, with no village needed. Refused while another raid is underway within `reach`                                                                                                                                                                                                                                                                                                                                                                    |
| `/rdplserver raid <raid> base [player]`                                                  | 3     | Start the named raid at the base of a player or, with none, your own, found as [Raids on bases and players](08-game-modes.md#raids-on-bases-and-players) describes. Refused when no base qualifies or a raid is already underway on that player's base                                                                                                                                                                                                                                                                                                    |
| `/rdplserver raid <raid> player <player>`                                                | 3     | Start the named raid at that player, wherever they stand. Refused when a raid is already underway on that player                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `/rdplserver environment [<dimension> <name>]`                                           | 2     | Switch a dimension to one of its [environments](06-the-world-1.md#environments), or back to its own look with `default`. Alone, it lists every dimension that has environments and the one each is using                                                                                                                                                                                                                                                                                                                                                  |
| `/rdplserver season <dimension> [name]`                                                  | 2     | Shows the dimension's current [season](06-the-world-1.md#seasons) with its day and its place in the year. With a name it moves the dimension's clock to the first day of that season: a dimension on `ownDay` changes only its own day count, one on `worldTime` moves the overworld's day count and so every dimension on that clock, and one on `totalTime` refuses, since that time cannot be set. `/rdplserver environment` with no arguments also ends each line with the dimension's season and day. The environment change follows within a second |
| `/rdplserver portal list <player>`                                                       | 2     | The portal the player remembers for each dimension, and the portals of each loaded dimension that the player lit                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `/rdplserver portal forget <player> [dimension\|all]`                                    | 2     | Makes the player forget the remembered portal of that dimension, or of every dimension without an argument or with `all`, so the next crossing finds or builds one from scratch. The player has to be online                                                                                                                                                                                                                                                                                                                                              |
| `/rdplserver reset`                                                                      | 3     | Put the map back the way a round's end does: everybody is held, the entities swept, the scores wiped, `resetRuns` run, the players put at `resetSendsTo` and released, and a round opens with the starting count, as the reset settings under [Pregeneration](07-generating-the-world.md#pregeneration) describe. Not passed through from `/rdpl`                                                                                                                                                                                                         |
| `/rdplserver ownership sweep [dimension]`                                                | 3     | Loads every saved chunk, one a tick, so the release or removal of gone sides' blocks reaches chunks nobody visits. With no dimension it goes through every dimension, then recounts how many blocks each owner holds and forgets gone owners that hold none; with a dimension it does that dimension only and recounts nothing. A restart carries on where it stopped                                                                                                                                                                                     |
| `/rdplserver ownership status`                                                           | 3     | How far the sweep has got                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `/rdplserver ownership cancel`                                                           | 3     | Stops the sweep                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `/rdplserver claim`                                                                      | 0     | Claims the chunk you stand in, for your team or for yourself as `claimWho` says. Needs `command` in `methods`; the level is `commandLevel`                                                                                                                                                                                                                                                                                                                                                                                                                |
| `/rdplserver claim <radius>`                                                             | 0     | Claims every free chunk in a square of that many chunks around you, up to `commandRadius`. Taken chunks are skipped and counted in the reply, and the whole command is refused when the square would pass the limit                                                                                                                                                                                                                                                                                                                                       |
| `/rdplserver claim for <team or player>`                                                 | 2     | Claims the chunk you stand in for another team or player, skipping the limit, `mustTouch`, `minDistance` and `spawnRadius`. Needs `opLevel` as well as the command's level                                                                                                                                                                                                                                                                                                                                                                                |
| `/rdplserver unclaim`                                                                    | 0     | Releases the chunk you stand in, if it is yours. Ops may release another owner's chunk this way                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `/rdplserver unclaim <radius>`                                                           | 0     | Releases your chunks in a square of that many chunks around you                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `/rdplserver unclaim all`                                                                | 0     | Releases every chunk your team, or you, hold                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `/rdplserver claims`                                                                     | 0     | Lists your claims by dimension and chunk, grouped into runs, with the count and the limit                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `/rdplserver claims <team or player>`                                                    | 2     | Lists another owner's claims. Needs `opLevel`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |

#### Going to places

*server commands*

| Command                             | Level                | What it does                                                                                                                                                                                                                                 |
| ----------------------------------- | -------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdplserver goto <structure>`      | `gotoLevel`, `3`     | Take you to the nearest one nobody has been to yet, looking without generating the land on the way                                                                                                                                           |
| `/rdplserver goto <structure> next` | `gotoNextLevel`, `3` | Take you onward to the closest one you have not been taken to this session, whether or not it has been visited before                                                                                                                        |
| `/rdplserver goto <structure> back` | `gotoBackLevel`, `3` | Take you to the one before it, stepping back through where this session has sent you                                                                                                                                                         |
| `/rdplserver goto <biome>`          | `gotoLevel`, `3`     | Take you to the nearest place in that biome, named by its id such as `minecraft:river`, landing on its surface; `next` and `back` work as for a structure. A command block or the console may always run any `goto`, whatever the levels say |

#### Games

*server commands*

| Command                                                    | Level       | What it does                                                                                                                            |
| ---------------------------------------------------------- | ----------- | --------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdplserver game coin`                                    | 0           | Flip a coin. Heads counts as 1, tails as 0                                                                                              |
| `/rdplserver game die <sides>`                             | 0           | Roll one die of 2 to 1000 sides                                                                                                         |
| `/rdplserver game die <name>`                              | 0           | Roll a [pack die](08-game-modes.md#dice-and-decks) by its weights                                                                       |
| `/rdplserver game dice <roll>`                             | 0           | Roll up to 100 dice and add them up, such as `2d6`, `d20` or `3d8-2`. Each die is shown                                                 |
| `/rdplserver game advantage [roll]`, `disadvantage [roll]` | 0           | Roll twice and keep the higher, or the lower, total. The roll is `1d20` when left off                                                   |
| `/rdplserver game pick player`                             | 0           | Pick one online player at random                                                                                                        |
| `/rdplserver game pick team [team]`                        | 0           | Pick one scoreboard team at random, or one online member of the team named                                                              |
| `/rdplserver game deck draw <name>`                        | 0           | Draw a card from what is left of a pack deck                                                                                            |
| `/rdplserver game deck left <name>`                        | 0           | How many cards the deck has left                                                                                                        |
| `/rdplserver game deck shuffle <name>`                     | 2           | Put every card back                                                                                                                     |
| `/rdplserver game teamroll [roll]`                         | 0           | Everyone on the sender's side rolls and the highest wins, a tie drawn. With no teams the sender rolls alone                             |
| `/rdplserver game tiebreak [objective]`                    | 2           | Draw one of the sides level at the top of an objective: the one named, else the first scoring objective with `tiebreak`, else the first |
| `/rdplserver game board list`                              | 0           | Every board in the world, with its game, position and state                                                                             |
| `/rdplserver game board start <game> <board> [x y z]`      | 2           | Set a board up where the sender stands, or at the position given, and place its pieces                                                  |
| `/rdplserver game board end <board>`                       | 2           | Remove a board and its pieces                                                                                                           |
| `/rdplserver game board show <board>`                      | 0           | The position as letters, rank by rank, with who holds each side, its time and whose move it is                                          |
| `/rdplserver game board move <board> <from> <to> [piece]`  | 0           | Move a piece by square names, such as `e2 e4`, with the piece a promotion becomes                                                       |
| `/rdplserver game board resign <board>`                    | 0           | Give the game up                                                                                                                        |
| `/rdplserver game board draw <board>`                      | 0           | Offer a draw, or accept the other side's offer                                                                                          |
| `/rdplserver game board takeback <board>`                  | 0           | Ask to undo the last move, or agree to the other side's request                                                                         |
| `/rdplserver game board ai <board> <side> <level>`         | 2           | Have the computer play a side at a level from 1 to 4, or 0 to hand it back                                                              |
| `/rdplserver game last [count]`                            | 0           | The latest rolls, newest first: 10, or the count given up to 50                                                                         |
| `/rdplserver game pass`                                    | 0           | End the sender's side's turn early where a score file takes turns. From a command block or the console it ends whoever's turn it is     |
| `/rdplserver game <roll> store <objective>`                | as the roll | Write the roll's number to the sender's own score on that objective                                                                     |
| `/rdplserver game <roll> audience <who>`                   | as the roll | Override who is told of the roll, as listed below                                                                                       |

Any roll can end with `store <objective>`, which writes its number to the sender's own score on that objective, and `audience <who>`, which overrides the pack's default: `self`, `team` (the sender's side, or the sender alone with no teams), `all`, `radius <blocks>` (players in the same world within that distance) or `silent`, which only stores. `/rdpl game` is passed through to it.

### Who may use goto

*commands*

**Opening `goto` up.** Every part of `/rdplserver` needs an operator, level 3, apart from `intro` and `team`, which are a player's own commands and always level 0, and `card`, which is level 2 so a command block can show a card, and `game`, whose parts carry [levels of their own](#who-may-use-game). The three `goto` forms are the one thing a pack decides: each carries a permission level of its own that a pack may lower, separately from the other two and from the rest of the command.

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

The value is the permission level a sender needs. `3` (operator) is the default. `2` lets a moderator use it, and `0` opens it to any player. A command block or the console may always run `goto`, whatever the levels say, so a pack can put a jump on a button or pressure plate without exposing the rest of `/rdplserver`. The three settings are independent: for example, `next` open to moderators for a village tour while `back` stays operator-only.

Because `intro` is open to everyone, any player reaches `/rdplserver` itself, so every other subcommand checks for operator on its own and refuses with a message. Tab completion matches: a non-operator is offered `intro`, `team` where a pack fields a side, and `goto` as well once a level lets them use it.

`gotoPlaceLevels` overrides the three settings for single places, as `name=level` entries, as in the example above. The name is whatever you would type after `goto`: a vanilla one such as `Village` or `Mansion`, or a name registered with `locateAs` on an imprint entry. Matching ignores case. A level of `4` is above operator and closes that place to everyone — the way to hide one place while the rest of `goto` is open. Portways are not places for `goto`: travel between portways follows the portway's own keys, and `gotoPlaceLevels` does not apply to it.

An entry sets one level for all three forms of that place. An unlisted place falls back to the three settings above, and an unregistered name never matches.

Tab completion follows the same rules, so after `goto` a sender is offered only the places they may actually be carried to.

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

The file name is yours to choose and several files stack. A file adds one slash command that anyone allowed by `permission` can type, with typed arguments, and runs a function when it is used. The function runs as the player who typed the command, with permission level 2 for the commands inside it and no chat output, or as the server when the command comes from the console or a command block. Commands are added when the server starts, and `/rdplserver reload` adds, changes and removes them after that, so a new, changed or deleted file needs only a reload. A command whose file is gone answers `The command /<name> is no longer defined by any pack`.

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
give $(who) mypack:ruby $(count)
say Gave $(count) ruby to $(who): $(note)
```

| Key          | Required                              | Value           | Default       | What it does                                                                                                                                                         |
| ------------ | ------------------------------------- | --------------- | ------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`       | no                                    | text            | the file name | The word typed after the slash: lowercase letters, digits and underscores. Anything else is logged and the file ignored. So is a name another command already uses   |
| `runs`       | one of `runs`, `script`, `scriptFile` | function id     | none          | The function to run. A file with none of the three is ignored and the log says so. A function no pack provides is logged each time the command is used               |
| `permission` | no                                    | int `0` to `4`  | `2`           | The permission level needed. `0` lets every player use it, `2` also admits command blocks, `3` is an operator. A number outside `0` to `4` is logged and `2` is used |
| `args`       | no                                    | list of objects | none          | The arguments, in the order they are typed. See below                                                                                                                |
| `requires`   | no                                    | list of mod ids | none          | The file is skipped unless every one is loaded. `config:` and `file:` entries work as they do everywhere else                                                        |
| `script`     | one of `runs`, `script`, `scriptFile` | text            | none          | Inline JavaScript to run instead of a function                                                                                                                       |
| `scriptFile` | one of `runs`, `script`, `scriptFile` | path            | none          | A path under `scripts/` in the same namespace, ending in `.js`                                                                                                       |

A command file needs exactly one of `runs`, `script` and `scriptFile`. A file with none of them is ignored, and so is one with more than one, and the log says so. A script command gets each argument as a variable of the same name: a whole number for `int`, a decimal number for `number`, text for the rest, and nothing when the argument was left off or is not a number. No argument may be named `rdpl` or `sender`, because the script gets those two as well. `sender.reply(text)` answers whoever used the command, `sender.getName()` is its name, `sender.isPlayer()` tells whether it is a player and `sender.player()` is that player, or nothing. A script that fails, does not compile or runs past the limit makes the command answer `The command /<name> failed; the server log names the script`, and the script is not turned off.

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

Typing too few arguments, or too many when the last one is not `text`, shows the usage line, such as `/giveruby [who] [count] [note]`, with required arguments in angle brackets and optional ones in square brackets. A `string` or `text` value that starts with `@` or holds one of `{ } " \` or a line break is refused with the usage line, so a player cannot slip a selector or extra command text into the function. A `number` is passed on written out in plain digits. Before the function runs, every `$(name)` in it is replaced by the argument's value, line by line, and a line that starts with `$` loses that `$`. A `$(name)` the command has no argument for stays as written, and the log names it when the commands load. A function that no longer parses once the values are in is logged and nothing is run.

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

| Key       | Required | Value            | Default                      | What it does                                                                                                                                                                                                                  |
| --------- | -------- | ---------------- | ---------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `guard`   | yes      | command name     |                              | The command to stop, written without the slash, such as `home` or `tp`. An alias of the command counts too. A file with no name is ignored. `rdpl` and `rdplserver` cannot be guarded and the file is ignored with a log line |
| `when`    | no       | object           | always                       | The guard stops the command only while these conditions hold. The same keys as a card's [When](08-game-modes.md#when)                                                                                                         |
| `unless`  | no       | object           | none                         | The guard lets the command through while these conditions hold, and stops it otherwise. The same keys as `when`                                                                                                               |
| `message` | no       | lang key or text | the vanilla permission error | Shown in red to the player who is stopped. Text with no space that contains a dot is read as a lang key, anything else is shown as it is                                                                                      |

A command is stopped when `when` holds, or is not given, and `unless` does not hold, or is not given. A file with neither key stops the command for everyone, and the log warns about it. An empty `when` or `unless` is logged and ignored. Guards apply to players only: the console and command blocks are never stopped, and the log notes each stop with the file, the command and the player. The first guard that stops a command is the only one that speaks. For `unless`, give the condition the player must meet to use the command, for `when`, the condition under which it is closed.

## Good to know

*reference*

- CraftTweaker and GroovyScript run after RDPL, so their changes still win.
- Recipes only load at startup, so recipe changes need a restart rather than a reload.
- Functions saved in a world's own data folder still beat a function from a pack, and so do that world's own advancements.
- A structure that has already generated stays loaded until you leave the world.
- Filename case matters. If your file's capitalization doesn't match what the game asked for, RDPL still loads it but warns you, because on Linux it wouldn't be found at all. `warnOnCaseMismatch` in the `packs` config category: `false` turns the warning off.
- Put a `pack.png` in `rdploader` to give the pack an icon. Without one it shows the RDPL icon.
- The folder can be moved or renamed with the `rootDirectory` option in `config/mct_resourcedatapackloader_mixin.cfg`. An absolute path works too, and it needs a restart.
- Blockstates naming a bare vanilla model inherit vanilla's textures too. Parent models such as `cube_all` and `cross` take their textures from the blockstate and are fine.
- `forge_marker: 1` does not support multipart, so vine blockstates have to be plain vanilla multipart with the textures baked into the model.
- The Forge loading screen is drawn in dark colors, with this mod's logo in place of Forge's. `darkSplash` in the `client` config category puts Forge's own colors back; colors set by hand in `config/splash.properties` are left alone either way, and it needs a restart.

## When something doesn't work

*reference*

**Check `logs/rdpl.log` first.** Everything RDPL does goes there rather than the main log. Advancements, loot tables, recipes, functions, structures and every piece of content are logged with the pack they came from, and anything malformed is logged with the reason.

**Errors are reported to ops.** When a pack causes an error while loading or running (a file that does not parse, a script that fails, a recipe or loot table that is malformed), every online operator (permission level 2 or higher) gets one chat line, "<pack> had errors, check rdpl.log for more information". An operator who is offline gets it the next time they log in. Each pack is reported once per reload, and the same line goes to `logs/latest.log` shortly after the server has started. The line says which pack to look at; `rdpl.log` says what is wrong.

**Textures and other assets are different.** They're requested far too often to log individually, so instead `/rdpl unused` lists the files in your packs that nothing has asked for. Run it once the game has finished loading. A file with the right path is always requested, so anything listed is usually a typo, but bear in mind some files only load when they're needed, such as languages other than the one you play in.

**A zip without an `assets` directory inside it is skipped,** and so is any folder in `rdploader`, and the log says so.

**`/rdpl which minecraft:textures/blocks/stone.png`** tells you exactly which pack is serving a file and what it's shadowing.

**To see what each pack provides,** set `logContents` to `true` in the `packs` config category. The log then names every pack found and how many files of each type it provides. It is `false` by default.

**A request for a file with a `#` in its name** usually means a texture variable in a model that nothing filled in. `traceUnresolvedVariables` in the same category logs a stack trace the first time one is requested, naming whatever asked for it. It is `false` by default.

**If you suspect the generation speedups,** `disableOptimizations` in the `worldgen` config category stands every pregeneration and generation optimization down, so you can see whether one of them is the cause. It is `false` by default and needs a restart.

## Bonus: vanilla tweaks

*reference*

Small changes to how vanilla behaves, each switched in the `tweaks` config category.

| Option                 | Default | What it does                                                                                                             |
| ---------------------- | ------- | ------------------------------------------------------------------------------------------------------------------------ |
| `promptLeafDecay`      | `true`  | `true`: leaves that lose their tree decay within a second. `false`: leaves wait on random ticks                          |
| `lenientPaths`         | `true`  | `true`: grass paths can be made under a block and stay there when one is placed above. `false`: the vanilla rule applies |
| `unbreakableSpawners`  | `false` | `true`: mob spawners cannot be mined or blown up. `false`: they can be mined and blown up as usual                       |
| `modernChestPlacement` | `true`  | `true`: chests pair up as they do from 1.13 on. `false`: chests keep the 1.12.2 placement                                |

More sit in the `content` category rather than `tweaks`:

| Option                       | Default | What it does                                                                                                                                 |
| ---------------------------- | ------- | -------------------------------------------------------------------------------------------------------------------------------------------- |
| `cactusMaxHeight`            | `3`     | How tall vanilla cactus grows                                                                                                                |
| `caneMaxHeight`              | `3`     | How tall vanilla sugar cane grows                                                                                                            |
| `fluidRules`                 | `true`  | `true`: reads `fluid_rules/*.json`, which attach reactions to vanilla water and lava. `false`: those files are not read                      |
| `fluidReactionsPerChunk`     | `16`    | Reaction points a chunk may spend per tick. A block change costs 1, a function 4 and an explosion 16                                         |
| `fluidReactionsPerDimension` | `256`   | Reaction points a dimension may spend per tick, across all its chunks                                                                        |
| `fluidWatched`               | `4096`  | Most fluid contacts kept on watch per dimension, for reactions held back by the budget or set to recheck on an interval                      |
| `shovelPaths`                | `true`  | `true`: a shovel turns blocks marked `behavesAs` path into a path, and sneaking reverts one. `false`: a shovel does not make paths from them |
| `shovelPathBecomes`          | empty   | What a shovel turns those blocks into, as a block name. Empty uses grass path                                                                |
| `shovelPathReverts`          | empty   | What sneaking with a shovel turns a path back into, as a block name. Empty uses dirt                                                         |
| `hoeTilling`                 | `true`  | `true`: a hoe tills blocks marked `behavesAs` till. `false`: a hoe does not till them                                                        |
| `hoeTillsInto`               | empty   | What a hoe turns those blocks into, as a block name. Empty uses farmland                                                                     |

Two more sit in other categories:

| Option                  | Default | What it does                                                                                                                                                                                                                                                                                                     |
| ----------------------- | ------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `hideRecipeBookButton`  | `false` | In the `client` category. `true` removes the Recipe Book button from the inventory and crafting table screens and keeps the recipe book panel closed there, even if it was left open. `false`: the button stays                                                                                                  |
| `loadingScreenPercent`  | `true`  | In the `client` category. `true` adds the spawn area percentage to the world loading screen, so a slow first load shows progress instead of a motionless "Building terrain". `false`: no percentage is shown                                                                                                     |
| `fixTinkersModelErrors` | `false` | In the `compat` category. `true` silences the "Could not load material model" and "Could not load multimodel" errors Tinkers' Construct and Construct's Armory log for every tool, part and armor piece. It does not change which model is used, and it needs a restart. `false`: the errors are logged as usual |

**These give way to Universal Tweaks**, which changes the same vanilla blocks. See [Universal Tweaks](10-other-mods.md#universal-tweaks) for exactly when.

**None of this reaches a pack.** These options only change Minecraft's own cactus, cane, leaves and paths. A block your pack defines with `"type": "cane"` carries its own `growth` section and grows to whatever height you gave it, whatever else is installed. `lenientPaths` also lifts the same restriction from pack blocks using `behavesAs`, which Universal Tweaks does not touch, so that half stays on either way.

### Unbreakable spawners

*bonus: vanilla tweaks*

`unbreakableSpawners` gives the mob spawner block bedrock's numbers, an unbreakable hardness and an explosion resistance nothing survives. A player cannot mine one however good the pickaxe, and neither creepers, TNT, nor a pack entity that `explodes` will take one out. Creative mode still removes them, exactly as it still removes bedrock, so a pack author is never locked out of their own build. It requires a restart, since the values are set once as the game finishes loading.

**It is the block, not the spawner.** There is no per-spawner switch. The option changes `minecraft:mob_spawner` itself, so it reaches every spawner in the world at once: the four vanilla structures that place one, any a mod places, and any your own packs place.

That last one is the answer for a custom structure. A spawner inside one of your `.nbt` templates, placed by an `imprint` entry, is an ordinary mob spawner block carrying its own tile entity, so it is covered the moment the option is on. Build the structure with a spawner in it the usual way, set what it spawns in the template's tile entity data, set `unbreakableSpawners` to `true`, and the one in your dungeon is as unbreakable as the one in vanilla's. Nothing goes in the pack for this, and there is no way to protect only yours while leaving the rest of the world's breakable.

### Chest placement

*bonus: vanilla tweaks*

`modernChestPlacement` places chests and trapped chests the way 1.13 and later do.

- A chest joins a single chest directly to its left or right, and only when both face the same way. A chest in front of or behind another never joins it.
- Sneaking keeps the new chest single, unless the side of a single chest is clicked: then it joins that chest and turns to face the same way.
- A chest may stand beside a double chest, where it stays single, so a row of chests along a wall is possible.

Each chest remembers its partner, so what was placed stays paired or single after a reload, a hopper or pipe fills only the chest it touches, and breaking one half leaves the other single. Chests placed before the option was set to `true`, or by worldgen and structures, pair up as 1.12 always did. A client without RDPL still draws two single chests that touch as one double chest, though it opens them separately.

## Bonus: JEI plugin conflict fix

*reference*

Some mods query JEI's recipe registry before the mods that provide it have finished initializing, which floods logs with hundreds of harmless-but-noisy errors and can silently break a mod's JEI integration. RDPL detects this automatically and corrects the notification order. It works with Just Enough Items and with Had Enough Items. If neither is installed, nothing happens.

## Bonus: fewer startup errors

*reference*

- Recipes that reference an item no mod actually registered, usually content disabled in a mod's own config, are skipped instead of throwing a parse error. The count is logged once. (`skipMissingItems`)
- Advancements that reward a recipe a script has since removed still load, instead of failing. They just never unlock that recipe, and the whole set is summarized in one line. (`tolerateMissingInAdvancements`)

[Contents](../../HOWTO.md#english) · [← Previous](10-other-mods.md)
