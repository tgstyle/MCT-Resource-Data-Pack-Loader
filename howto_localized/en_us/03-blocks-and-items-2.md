[Contents](../../HOWTO.md#english) · [← Previous](03-blocks-and-items-1.md) · [Next →](04-crafting-loot-and-trade.md)

## Fluids

*blocks and items*

`<namespace>/fluids/*.json`

The file's path is the registry name of the fluid's block. `name` names the fluid itself, its bucket and its lang keys, and is the file's path unless the file sets it.

```json
{
  "name": "molten_ruby",
  "still": "mypack:block/molten_ruby_still",
  "flow": "mypack:block/molten_ruby_flow",
  "color": "C0304A",
  "bucket": true,
  "luminosity": 12,
  "density": 2000,
  "temperature": 1500,
  "viscosity": 4000,
  "gaseous": false,
  "creativeTab": "mypack:tab",
  "rarity": "rare",
  "overlay": "mypack:block/molten_ruby_overlay",
  "fillSound": "minecraft:item.bucket.fill_lava",
  "emptySound": "minecraft:item.bucket.empty_lava",
  "requires": ["mypack"],
  "block": {
    "material": "lava",
    "flammability": 0,
    "fireSpread": 0,
    "quantaPerBlock": 8,
    "potions": ["minecraft:wither,200,0"]
  }
}
```

| Key           | Required | Value                                | Default                | What it does                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| ------------- | -------- | ------------------------------------ | ---------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `name`        | no       | string                               | the file name          | The registry name of the fluid and of its bucket (`<name>_bucket`); the block keeps the file's path                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `still`       | no       | texture path                         | vanilla water still    | Texture for the still fluid                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `flow`        | no       | texture path                         | vanilla water flowing  | Texture for the flowing fluid                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `color`       | no       | hex color                            | none                   | Tint applied to those textures. On the default water textures it is multiplied by the blue of 1.12.2's water, so a color picked for 1.12.2 looks the same here                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `bucket`      | no       | boolean                              | `true`                 | `true`: registers a bucket for it. `false`: it does not                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `luminosity`  | no       | 0 to 15                              | `0`                    | Light emitted                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `density`     | no       | int                                  | `1000`                 | Negative floats upward, like a gas                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `temperature` | no       | int, kelvin                          | `300`                  | Water is 300, lava 1300                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `viscosity`   | no       | int                                  | `1000`                 | How slowly it flows: the fluid moves on once every viscosity / 200 ticks. Water is 1000, lava 6000                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `gaseous`     | no       | boolean                              | `false`                | `true`: treated as a gas. `false`: it is not                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `creativeTab` | no       | tab name                             | none                   | The tab the bucket appears in                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `rarity`      | no       | `common`, `uncommon`, `rare`, `epic` | `common`               | The fluid's rarity. A chat color is not taken here: it logs "Unknown rarity" and `common` is used                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `overlay`     | no       | texture path                         | none                   | Texture drawn on a side of the fluid that rests against a solid face, such as glass. RDPL adds no atlas entry for it: keep it under `textures/block/`, or add it to the blocks atlas in the pack                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `fillSound`   | no       | sound name                           | the bucket fill sound  | Played when the fluid is scooped up. A sound that does not exist is logged and the default is used                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `emptySound`  | no       | sound name                           | the bucket empty sound | Played when the fluid is poured out, with the same fallback                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `isFinite`    | no       | boolean                              | none                   | Does nothing on this version and logs a warning                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `block`       | no       | object                               |                        | The fluid block. `material` (`water`): `water` can be swum and drowned in, floats boats, puts out burning creatures, keeps farmland wet and boils away when poured in the Nether; `lava` sets whatever stands in it alight, cannot be swum or drowned in and uses the lava bucket sounds; any other material does none of these. `flammability` (`0`) and `fireSpread` (`0`): how readily fire consumes the block and spreads from it. `quantaPerBlock` (`0`, read as 8): how far it runs from a source, one block less than the number as on 1.12.2; fluids here reach 1, 2, 3 or 7 blocks, so 4 and 5 run 3 blocks and 6 and up run 7. `potions` (none, a list of effects given to whatever stands in it, each written `potion,duration,amplifier` with an optional fourth part `true` for an ambient one) |
| `requires`    | no       | list of mod ids or pack namespaces   | none                   | The file is skipped unless all are present                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |

### Flow

The flow keys sit in `block`, beside `material`. A key left out keeps the fluid's own value, so a fluid with none of them flows as it does today.

```json
{
  "name": "acid",
  "block": {
    "material": "lava",
    "flowTicks": 10,
    "spread": 5,
    "infinite": false,
    "byDimension": [
      { "dimensions": ["minecraft:the_nether"], "flowTicks": 4, "spread": 7, "infinite": true }
    ]
  }
}
```

| Key           | Required | Value          | Default               | What it does                                                                                                                                                              |
| ------------- | -------- | -------------- | --------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `flowTicks`   | no       | int, 1 or more | from `viscosity`      | Ticks between flow steps. Wins over `viscosity` for flow only                                                                                                             |
| `spread`      | no       | int, 1 to 15   | from `quantaPerBlock` | Blocks a source reaches sideways. Wins over `quantaPerBlock`. Modern versions stop at 7 and log a warning                                                                 |
| `infinite`    | no       | boolean        | `false`               | `true`: two sources beside a flowing block, with solid or a source beyond it, make a new source. `false`: this does not happen                                            |
| `infiniteIn`  | no       | object         | none                  | `biomes` and/or `dimensions`: where two sources beside a flowing block make a new source even when `infinite` is `false`. It adds to `infinite`, never removes it         |
| `byDimension` | no       | list of rows   | none                  | The first row whose `dimensions` match wins. Each row needs `dimensions` and may set `flowTicks`, `spread` and `infinite`. A key left out falls back to the fluid's value |

### Creatures

The creature keys sit in `block.creatures` and apply to living entities in the fluid. A key left out keeps what the fluid's material does today.

```json
{
  "block": {
    "creatures": { "damage": 2.0, "damageEvery": 20, "damageType": "magic", "fireSeconds": 0, "drown": true, "swim": true, "push": 0.007, "drag": 0.6 }
  }
}
```

| Key           | Required | Value            | Default                                | What it does                                                                                                                                                                                                                                |
| ------------- | -------- | ---------------- | -------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `damage`      | no       | float            | none, 4 on lava                        | Damage on each `damageEvery` tick. On a lava material, setting `damage` or `fireSeconds` turns the built-in lava burn off, so these keys decide alone                                                                                       |
| `damageEvery` | no       | int, 1 or more   | `20`                                   | Ticks between hits, counted on the entity's own tick count                                                                                                                                                                                  |
| `damageType`  | no       | string           | `generic`                              | `lava`, `in_fire`, `on_fire`, `drown`, `magic`, `wither`, `hot_floor` or `generic`. On 1.12.2 any other name builds a damage source of that name. Modern versions take a damage type id, and an unknown id logs an error and uses `generic` |
| `fireSeconds` | no       | int, 0 or more   | `0`, or 15 on lava                     | Sets the entity on fire for this many seconds. Fire-immune entities skip it                                                                                                                                                                 |
| `drown`       | no       | boolean          | `true` on water, else `false`          | `true`: air runs out with the head in the fluid, and the air bar shows. `false`: it does not                                                                                                                                                |
| `swim`        | no       | boolean          | `true` on water, else `false`          | `true`: swim motion. It also puts out fire and clears fall distance, as water does. `false`: it does not                                                                                                                                    |
| `push`        | no       | float, 0 or more | the water flow push on water, else off | Pushes the entity along the flow at this scale. `0` is off                                                                                                                                                                                  |
| `drag`        | no       | float, 0 to 1    | none                                   | Multiplies the entity's motion each tick. `0.6` gives lava-like slowness on any line                                                                                                                                                        |

### Dropped items

The item keys sit in `block.items` and apply to dropped items lying in the fluid. A key left out keeps what the fluid's material does today.

```json
{
  "block": {
    "items": { "burn": false, "dissolve": 0.02, "immune": ["minecraft:gold_ingot"], "drift": 0.02, "buoyancy": 0.05 }
  }
}
```

| Key        | Required | Value            | Default                      | What it does                                                                      |
| ---------- | -------- | ---------------- | ---------------------------- | --------------------------------------------------------------------------------- |
| `burn`     | no       | boolean          | `true` on lava, else `false` | `true`: burn damage until the item is destroyed. `false`: no burn damage          |
| `dissolve` | no       | float, 0 to 1    | `0`                          | Chance per check that the item is destroyed. One check each tick the item moves   |
| `immune`   | no       | list of item ids | none                         | Items that burn and dissolve leave alone. Drift and buoyancy still move them      |
| `drift`    | no       | float            | none                         | Extra push along the flow. A still fluid has no flow, so drift does nothing there |
| `buoyancy` | no       | float            | none                         | Added to upward motion each tick. `0.05` beats gravity                            |

On 26.1.2, a dropped item sinks in a fluid when no keys are set. See Version notes.

### Reactions

Reactions sit in `block.reactions` as a list of rules. A rule looks for a block or fluid touching the fluid, and changes something when it finds one. The rules are tried in list order, and at most one rule fires per check. A rule that misses its `chance` lets the next rule try.

```json
{
  "block": {
    "reactions": [
      { "touching": "minecraft:water", "source": "minecraft:obsidian", "flowing": "minecraft:cobblestone", "sound": "minecraft:block.lava.extinguish", "particles": "minecraft:large_smoke" },
      { "touching": "minecraft:dirt", "becomes": "minecraft:coarse_dirt" },
      { "touching": "minecraft:tnt", "explosion": { "power": 4, "fire": false, "grief": true, "at": "touching" }, "source": "minecraft:air", "flowing": "minecraft:air" },
      { "touching": ["#minecraft:logs", "minecraft:hay_block"], "becomes": "minecraft:air", "chance": 0.1, "interval": 200, "drops": false }
    ]
  }
}
```

The block ids in these examples are modern names.

```json
{
  "touching": "minecraft:water",
  "becomes": "minecraft:cobblestone",
  "function": {
    "runs": "mypack:steam_puff",
    "scriptFile": "scripts/steam.js",
    "args": { "volume": 0.4 }
  }
}
```

| Key            | Required | Value                                                  | Default | What it does                                                                                                                                                                                                                                                                                                                                                                |
| -------------- | -------- | ------------------------------------------------------ | ------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `touching`     | yes      | block id, fluid id, `#tag`, or a list of these         | none    | The block or fluid the rule looks for. A fluid id matches both its source and its flowing blocks. An entry that names nothing logs one error, and a rule with no usable entry is dropped                                                                                                                                                                                    |
| `faces`        | no       | list of `down`, `up`, `north`, `south`, `west`, `east` | all six | Which sides of the fluid count. The first match in that order is used                                                                                                                                                                                                                                                                                                       |
| `chance`       | no       | float, 0 to 1                                          | `1`     | Rolled each check. A miss lets the next rule try                                                                                                                                                                                                                                                                                                                            |
| `interval`     | no       | int, 20 or more                                        | off     | Rechecks a standing contact every this many ticks. Without it a still pool does not react at all; see the notes below                                                                                                                                                                                                                                                       |
| `becomes`      | no       | block state                                            | none    | What the touched block turns into                                                                                                                                                                                                                                                                                                                                           |
| `drops`        | no       | boolean                                                | `false` | `true`: the touched block drops its items when `becomes` replaces it. `false`: it does not                                                                                                                                                                                                                                                                                  |
| `source`       | no       | block state                                            | none    | What this spot turns into when it is a source. `minecraft:air` consumes the fluid                                                                                                                                                                                                                                                                                           |
| `flowing`      | no       | block state                                            | none    | What this spot turns into when it is flowing                                                                                                                                                                                                                                                                                                                                |
| `explosion`    | no       | object                                                 | none    | An explosion. `power` (a float above 0, required), `fire` (`false`), `grief` (`true`), `at` (`touching` or `self`, default `touching`). With `grief` set to `false` it hurts entities and leaves blocks                                                                                                                                                                     |
| `sound`        | no       | sound id                                               | none    | Played at the spot                                                                                                                                                                                                                                                                                                                                                          |
| `particles`    | no       | particle name                                          | none    | Sent by the server at the spot                                                                                                                                                                                                                                                                                                                                              |
| `function`     | no       | function id or object                                  | none    | Runs at the spot, in its dimension, at permission level 2, with no output. The object form takes `runs`, `script` or `scriptFile`, `args` and `include`, all optional. The function runs first, then the script, with `pos` and `state` bound, as in [Scripts in any definition](09-control-1.md#scripts-in-any-definition). A failing script is logged and changes nothing |
| `dimensions`   | no       | list of dimension names                                | any     | The rule is tried only in these dimensions. Same names as `byDimension`                                                                                                                                                                                                                                                                                                     |
| `environments` | no       | list of environment names                              | any     | The rule is tried only where one of these environments is active at the fluid. When `dimensions` is also set, both must match                                                                                                                                                                                                                                               |

A rule with none of `becomes`, `source`, `flowing`, `explosion`, `sound`, `particles` or `function` is dropped with an error.

A still pool does not react unless a rule sets `interval`. Without it, a rule is checked when the fluid flows, is placed or a neighbor changes, which is enough for a block set against a pool. With `interval`, the server finds standing contacts by random tick and keeps them on a watch list, rechecking each one every `interval` ticks until the contact is gone. A contact already standing when the world loads is found after about 1365 ticks (68 seconds) on average. Random ticks need a player near, and a `randomTickSpeed` of 0 stops the finding. The watch list is not saved, so finding starts again after a restart.

Reactions draw on a budget that resets each tick: 16 points per chunk and 256 per dimension by default, both set in the config. A block change costs 1, a function 4 and an explosion 16. A check over budget is tried again on the next tick. A reaction whose cost is more than the whole budget runs alone in a chunk that has spent nothing yet. When the watch list is full, its default 4096 per dimension, the check is dropped and one warning is logged per session. The config can raise or lower these limits.

Names that start with `#` are tags. On modern versions they match a block tag, such as `#minecraft:logs`. 1.12.2 has no block tags, so there `#` reads an ore dictionary name instead, and a small table maps the vanilla tags that have one, such as `#minecraft:logs` to `logWood`. An unknown `#` logs an error and matches nothing.

### Rules on water and lava

`<namespace>/fluid_rules/*.json`

A file here attaches reactions to vanilla water or lava, with no mixin. Its `fluid` key names the fluid, `minecraft:water` or `minecraft:lava`, and `reactions` takes the same list as the Reactions table above. A rule on a vanilla fluid has no `interval`, since RDPL has no timer it can use on those fluids. A rule fires when a contact is made or changes, and vanilla's own mix of water and lava runs first, which a pack cannot stop.

```json
{
  "fluid": "minecraft:water",
  "reactions": [
    { "touching": "mypack:iron_grate", "becomes": "mypack:rusty_grate", "chance": 0.25 }
  ],
  "infinite": {
    "biomes": ["minecraft:river", "#minecraft:is_ocean"],
    "dimensions": ["minecraft:overworld"]
  },
  "rain": {
    "biomes": ["minecraft:plains", "#minecraft:is_river"],
    "chance": 160,
    "maxLevel": 4,
    "seaLevel": true
  }
}
```

A pack fluid does not need this file for its own contacts. Its own `reactions` already name the vanilla fluid it meets.

With `rain`, rain turns shallow water into sources. Each time vanilla picks a column for snow or a cauldron in a loaded chunk near a player and it is raining there, flowing water at the top of that column, under open sky, may become a source. When several files hold `rain`, the first one that matches the column decides.

These rules work with `vanillaClients`. They are server state only, so a plain client needs nothing from the pack. A rule that names a block the server does not register is dropped with its error.

| Key                   | Required | Value                   | Default        | What it does                                                                                                                                                                                                      |
| --------------------- | -------- | ----------------------- | -------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `infinite`            | no       | object                  | none (vanilla) | `fluid` must be `minecraft:water`. Two sources beside a flowing block make a third only in the listed places; elsewhere they never do. Key left out: vanilla rule everywhere. Lava files ignore it with an error. |
| `infinite.biomes`     | no       | list of text            | any biome      | Biome ids, or `#` followed by a biome tag.                                                                                                                                                                        |
| `infinite.dimensions` | no       | list of text            | any dimension  | Same names as `byDimension`. When both lists are given the place must match both.                                                                                                                                 |
| `rain`                | no       | object                  | none (off)     | `fluid` must be `minecraft:water`. Turns flowing water into a source while it rains on it, as described above. Lava files ignore it with an error, and an unknown key inside it drops the entry with an error.    |
| `rain.biomes`         | no       | list of text            | any biome      | Same as `infinite.biomes`.                                                                                                                                                                                        |
| `rain.dimensions`     | no       | list of text            | any dimension  | Same as `infinite.dimensions`.                                                                                                                                                                                    |
| `rain.chance`         | no       | whole number, 1 or more | 160            | One in this many picked columns converts. Lower is faster; 1 converts every picked column.                                                                                                                        |
| `rain.maxLevel`       | no       | whole number, 1 to 7    | 4              | Flowing water of level 1 up to this level converts. Level 1 sits next to a source and 7 is the thinnest edge. Falling water never converts.                                                                       |
| `rain.minHeight`      | no       | whole number            | none           | Lowest Y the water block may be at.                                                                                                                                                                               |
| `rain.maxHeight`      | no       | whole number            | none           | Highest Y the water block may be at.                                                                                                                                                                              |
| `rain.seaLevel`       | no       | true or false           | false          | `true`: only water at or below the world's sea level converts. `false`: Water converts at any height.                                                                                                             |
| `rain.inClaims`       | no       | true or false           | true           | `true`: Water inside a claim converts like any other. `false`: Water inside a claim never converts.                                                                                                               |

The `water_source_conversion` gamerule still applies where the list allows it. The place is tested at each neighboring source.

### Version notes

- **Reach.** 1.12.2 takes a `spread` up to 15. Modern versions stop at 7 and log one warning, since their fluid level holds only 8 amounts.
- **Items in lava.** On 1.12.2, a dropped item in a lava-material fluid burns and bounces with the burn sound. On modern versions it does not bounce.
- **Sinking items.** On 1.12.2 and 26.1.2, a dropped item sinks in a fluid when no keys are set. On 1.20.1, 1.21.1 and 26.2 it floats slowly. `buoyancy` makes every line the same.
- **Motion keys.** `drag`, `drift` and `buoyancy` are applied by the mod on every line, not by the game's own fluid code. `push` is too on 1.12.2, and sets the fluid's current on modern versions. A client with a different pack rubber-bands, as it would with any mismatched content.
- **Lava fluids and movement.** On 1.12.2 a lava fluid moves creatures with lava physics, or as on land once it has a creature or item key that replaces its burning. On modern versions creatures move through any fluid that is not water with water physics.
- **View in the fluid.** With the head in a fluid, a lava material fogs the view to about a block and any other material to about 20. The underwater overlay draws when `drown` is `true`, or on a water material when `drown` is left out.
- **Fluid values on 26.4.1.** A fluid there holds no temperature, density, viscosity or gaseous value. In a fluid file, a `temperature` or `density` other than the default logs a warning and only the sign of `density` is kept, while `viscosity` still sets the flow speed. In an [override](#fluid-properties), all four do nothing and log a warning.

## Materials, tabs, sounds, tags

*blocks and items*

`<namespace>/materials/*.json`

The file's path is the material's name, which a tool or armor item then names in `material`.

On 26.x, only a material named `minecraft:leather`, `minecraft:chainmail`, `minecraft:iron`, `minecraft:gold`, `minecraft:diamond`, `minecraft:turtle`, `minecraft:netherite` or `minecraft:armadillo` borrows an existing armor material's values; any other name, including one matching another mod's own material, builds a custom material from this file instead.

```json
{
  "harvestLevel": 3,
  "durability": 1200,
  "efficiency": 9.0,
  "damage": 3.5,
  "enchantability": 18,
  "repairItem": "mypack:ruby",
  "reduction": [3, 6, 8, 3],
  "toughness": 2.0,
  "equipSound": "item.armor.equip_diamond",
  "armorTexture": "mypack:ruby"
}
```

| Key              | Required | Value               | Default                 | What it does                                                                                                                                                   |
| ---------------- | -------- | ------------------- | ----------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `harvestLevel`   | no       | 0 to 4              | `1`                     | Tool tier. 0 wood, 1 stone, 2 iron, 3 diamond, 4 netherite                                                                                                     |
| `durability`     | no       | int                 | `250`                   | Uses before it breaks                                                                                                                                          |
| `efficiency`     | no       | float               | `6.0`                   | Mining speed. Diamond is 8                                                                                                                                     |
| `damage`         | no       | float               | `2.0`                   | Attack damage bonus                                                                                                                                            |
| `enchantability` | no       | int                 | `14`                    | How good enchantments are. Gold is 22                                                                                                                          |
| `repairItem`     | no       | item name or `#tag` | none                    | What repairs a tool made from it in an anvil. A `#` value is an item tag, such as `#c:nether_stars`. Armor made from it is not repaired this way, as on 1.12.2 |
| `reduction`      | no       | list of four ints   | `[2, 5, 6, 2]`          | Armor points, in the order feet, legs, chest, head                                                                                                             |
| `toughness`      | no       | float               | `0.0`                   | Armor toughness, as diamond has                                                                                                                                |
| `equipSound`     | no       | sound name          | `item.armor.equip_iron` | Sound when armor is put on                                                                                                                                     |
| `armorTexture`   | no       | texture prefix      | the file name           | The worn armor texture, read from `textures/models/armor/<name>_layer_1.png` and `_layer_2.png` under that namespace                                           |

### Creative tabs

*materials, tabs, sounds, tags*

`<namespace>/tabs/*.json`

Blocks, items and buckets name their tab in `creativeTab`. A full id, such as `mypack:rubypack` or `minecraft:combat`, is used as written. A bare name is read the way 1.12.2 read a tab label: `buildingBlocks` goes to `minecraft:building_blocks`, `decorations` to `minecraft:functional_blocks`, `redstone` to `minecraft:redstone_blocks`, `transportation` and `tools` to `minecraft:tools_and_utilities`, `misc` and `materials` to `minecraft:ingredients`, `food` and `brewing` to `minecraft:food_and_drinks`, and `combat` to `minecraft:combat`, and any other bare name is the tab `<namespace>:<name>` in the namespace of the file that names it. A tab no file declares is made for you, titled from `itemGroup.<namespace>.<name>` and showing the first item in it. A tab file's path is the tab's name unless `label` overrides it.

```json
{ "label": "rubypack", "icon": "mypack:ruby" }
```

| Key        | Required | Value           | Default       | What it does                                                                                                                             |
| ---------- | -------- | --------------- | ------------- | ---------------------------------------------------------------------------------------------------------------------------------------- |
| `label`    | no       | string          | the file name | The tab's id: blocks and items name it in `creativeTab`, and the shown name comes from `itemGroup.<namespace>.<label>` in the lang files |
| `icon`     | no       | item name       | none          | The item shown on the tab                                                                                                                |
| `requires` | no       | list of strings | none          | Mod ids, pack namespaces or `config:` options that must all be present, or the file is skipped                                           |

### Sounds

*materials, tabs, sounds, tags*

`<namespace>/sounds/*.json`

The file name is yours to choose, only the folder is read, and several files stack.

A file here registers a sound event named after the file, and its contents are not read. The audio comes from the pack's own `assets/<namespace>/sounds.json`, in the vanilla format, so ship both, the index under `assets` and the events under `data`.

### Tags

*materials, tabs, sounds, tags*

`<namespace>/tags/<kind>/*.json`

Tags are the game's own format in the game's own folder, and a pack ships them as it would in a data pack: `tags/items/ores/ruby.json` (1.21.1: `tags/item/`) holding `{ "values": ["mypack:ruby_ore"] }` puts the ore in `mypack:ores/ruby`, and a file under `data/forge/tags/items/ores/ruby.json` (1.21.1: `data/c/...`) adds to the shared convention tag every mod reads. A pack's own blocks and items name theirs in the variant's `tags` instead, and the files are written for you; a `harvestTool` and `harvestToolLevel` write the `mineable` and `needs_*_tool` tags the same way.

The 1.12.2 ore dictionary is what tags replaced. Its names map onto the convention tags: `oreRuby` is `forge:ores/ruby` on 1.20.1 and `c:ores/ruby` on 1.21.1, `ingotCopper` is `ingots/copper`, `gemRuby` is `gems/ruby`, `dustX` is `dusts/x`, `nuggetX` is `nuggets/x`, `blockX` is `storage_blocks/x`, and `logWood`, `plankWood` and `stickWood` are the game's own `minecraft:logs`, `minecraft:planks` and the convention `rods/wooden`. A tag file's `"remove": [...]` takes single entries out of a tag, and `"replace": true` with an empty `"values": []` empties it, so a tag from a lower pack or a mod can be cut down or cleared. To take items out of every tag at once, and out of play, use [Disabled blocks and items](04-crafting-loot-and-trade.md#disabled-blocks-and-items).

**Copying by pattern.** A file in `<namespace>/tag_copies/item/*.json` for item tags or `<namespace>/tag_copies/block/*.json` for block tags (a file anywhere else under `tag_copies` is skipped with a log line, and the file name is yours to choose) does not list names. It adds every item or block whose id matches a pattern to one tag, so a pack can fill a tag without listing every member. `tag` and `from` are tag ids, `#` in front is allowed (`#mypack:rubies`), and a `from` that is not a valid id is logged and the file skipped. The log says "Tag copy".

```json
{
  "tag": "mypack:all_logs",
  "matches": "^minecraft:(oak|birch)_log$",
  "from": "minecraft:logs"
}
```

| Key       | Required | Value              | Default | What it does                                                                                                                                                                                                                                                                   |
| --------- | -------- | ------------------ | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `tag`     | yes      | tag id             |         | The tag that receives the items or blocks                                                                                                                                                                                                                                      |
| `matches` | yes      | regular expression |         | A Java pattern tested with a search against the id of each item or block, written `namespace:path`, so it matches anywhere in the id unless it starts with `^` or ends with `$`. A file with no pattern, or one that is not a valid expression, is ignored and the log says so |
| `from`    | no       | tag id             | none    | Copies only from the members already in this tag. Left out, every item or block in the game is tested and each match joins `tag`. A `from` tag that has no members logs an error and copies nothing                                                                            |

The copy runs once, after every mod has registered its items and after the plain files above have been applied. A pattern that matches nothing is logged as a warning and the file does nothing.

## Property overrides

*blocks and items*

`<namespace>/overrides/<target>/<name>.json`

The path names the target: everything after `overrides/` is the namespace and name of the block, item or potion type being changed.

Everywhere else, a pack replaces a file or adds one. An override does neither: it changes the properties of a block, item or potion type that already exists, vanilla or modded, without touching any of its files. The path names the target, so `overrides/minecraft/stone.json` changes `minecraft:stone`, and `overrides/tconstruct/<name>.json` changes that mod's block the same way.

An override file can take a selector in place of a path: `"items": [...]`, `"blocks": [...]` or `"fluids": [...]`. With a selector the path no longer names the target, it only names the file. Item keys then reach every selected item, block keys every selected block and [fluid keys](#fluid-properties) every selected fluid. `items` and `blocks` entries are item or block names, `ns:*`, `#tag` and `@tab:<name>`; `fluids` entries are fluid ids, paths or `*`. `effects` stays path only and is ignored with an error in a selector file. `weight` keys on each item's own id, so it works with selectors too.

```json
{
  "items": ["mypack:*", "minecraft:iron_sword"],
  "fireResistant": true,
  "rarity": "rare"
}
```

Every key, shown at once. A real file writes only the ones it needs.

```json
{
  "requires": ["tconstruct"],
  "hardness": 0.1,
  "resistance": 3.0,
  "slipperiness": 0.98,
  "light": 10,
  "lightOpacity": 0,
  "soundType": "glass",
  "harvestTool": "pickaxe",
  "harvestToolLevel": 2,
  "flammability": 5,
  "fireSpread": 5,
  "randomTick": { "becomes": "minecraft:obsidian", "chance": 0.05 },
  "collision": false,
  "speedFactor": 0.4,
  "jumpFactor": 1.8,
  "maxStackSize": 16,
  "maxDamage": 250,
  "containerItem": "minecraft:bucket",
  "creativeTab": "decorations",
  "harvestLevels": { "pickaxe": 3, "shovel": 2 },
  "rarityWhen": [ { "nbt": "{charged:1b}", "rarity": "epic" } ],
  "glint": true,
  "enchantability": 22,
  "food": {
    "heal": 4,
    "saturation": 0.3,
    "alwaysEdible": true,
    "effects": [
      { "potion": "minecraft:speed", "duration": 200, "amplifier": 1, "ambient": false, "showParticles": true }
    ]
  },
  "effects": [
    { "potion": "minecraft:levitation", "duration": 200, "amplifier": 0, "ambient": false, "showParticles": true }
  ]
}
```

### Block properties

*property overrides*

Every key is optional and a file changes only what it names, so a file at `overrides/minecraft/stone.json` holding `hardness`, `light` and `soundType` alone makes stone mine almost instantly, glow, and sound like glass. One file carries block, item and potion keys together. These apply when the target is a block:

| Key            | Value                                        | What it does                                                                                                                                                                                                                                  |
| -------------- | -------------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `hardness`     | float                                        | Mining time, the same figure a block definition takes. Without `resistance` it also raises the blast resistance to at least the same figure, as 1.12.2 does                                                                                   |
| `resistance`   | float                                        | Blast resistance as 1.12.2 reads it: the block keeps three fifths of the figure, so `10` gives stone's `6`                                                                                                                                    |
| `slipperiness` | float                                        | `0.6` is ordinary ground, `0.98` is ice                                                                                                                                                                                                       |
| `light`        | `0` to `15`                                  | Light given off                                                                                                                                                                                                                               |
| `lightOpacity` | `0` to `15`                                  | How much light the block stops                                                                                                                                                                                                                |
| `soundType`    | one of the sound types                       | Step, place and break sounds                                                                                                                                                                                                                  |
| `harvestTool`  | `pickaxe`, `axe`, `shovel`, `hoe` or `sword` | What mines it fast, written into the tool tags; `harvestToolLevel`, default `0`, sets the tier: 1 stone, 2 iron, 3 diamond, 4 and above netherite. Whether the block drops without the right tool stays as the block has it                   |
| `flammability` | int                                          | How readily it burns away; `fireSpread`, default `5`, how readily fire reaches it                                                                                                                                                             |
| `randomTick`   | object                                       | The block turns into another block on its random tick, with the same `becomes`, `chance` and `sound` as a block definition's [`randomTick`](03-blocks-and-items-1.md#file-keys). The block's own random tick, if it has one, still runs first |
| `collision`    | `false` or six numbers, 0 to 1               | Replaces what entities bump into, written like a block definition's [`collision`](03-blocks-and-items-1.md#file-keys). `false` lets them walk through. Works on blocks that build their own boxes, such as fences, stairs and panes           |
| `speedFactor`  | number, 0 or more                            | Each tick an entity spends on the block, its speed is multiplied by this, as a block definition's [`speedFactor`](03-blocks-and-items-1.md#file-keys). Replaces the block's own, such as soul sand's                                          |
| `jumpFactor`   | number, 0 or more                            | Multiplies the jump of a mob or player jumping off the block, as a block definition's [`jumpFactor`](03-blocks-and-items-1.md#file-keys). Replaces the block's own, such as honey's                                                           |
| `creativeTab`  | tab name                                     | Moves the block to that tab, named as in [Creative tabs](#creative-tabs)                                                                                                                                                                      |

### Item properties

*property overrides*

An item can be given a tool rule with `tool`, so `overrides/minecraft/iron_pickaxe.json` holding the following makes an iron pickaxe also mine everything under the pickaxe tag at speed 6 and drop what it mines, on top of what it already mines:

```json
{
  "tool": { "speed": 6.0, "minesWith": "#minecraft:mineable/pickaxe" }
}
```

| Key              | Value                                                                    | What it does                                                                                                                                                                                                                                                                                                                       |
| ---------------- | ------------------------------------------------------------------------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `tool`           | object                                                                   | Adds a tool rule in front of the item's existing ones: it mines the blocks under the block tag `minesWith` at `speed` and counts as the right tool for their drops. What the item already mined stays as it was, along with its other tool settings (damage per block, default speed). Both keys are needed and the tag must exist |
| `maxStackSize`   | `1` to `64`                                                              | Stack size                                                                                                                                                                                                                                                                                                                         |
| `maxDamage`      | int                                                                      | Durability                                                                                                                                                                                                                                                                                                                         |
| `containerItem`  | item name                                                                | Left behind in the crafting grid, the way a bucket is                                                                                                                                                                                                                                                                              |
| `food`           | object                                                                   | Makes the item edible, see below                                                                                                                                                                                                                                                                                                   |
| `weight`         | number from 0 up                                                         | Carried weight of one of this item (for a block, of its item), in the weights files' unit. Beats every weights file entry. See [Item weights](04-crafting-loot-and-trade.md#item-weights)                                                                                                                                          |
| `fireResistant`  | `true` or `false`                                                        | The dropped item does not burn in fire or lava. `false` removes fire damage resistance. Replaces the item's value for this one key                                                                                                                                                                                                 |
| `rarity`         | `common`, `uncommon`, `rare`, `epic` or a chat color name such as `gold` | Replaces the item's rarity for this one key. It beats every variant's own `rarity`. A chat color also shows over a colored `item_name` the item comes with. An unknown name logs an error and the item becomes `common`                                                                                                            |
| `rarityWhen`     | list of objects                                                          | Rarity by the stack's data or damage. Each entry needs a `rarity` (the same values) and `nbt` (SNBT the stack's custom data must contain), `damage` (the exact damage) or both. The first match wins, and these entries are tried before the pack item's own. A stack with its own rarity component is left alone                  |
| `glint`          | `true` or `false`                                                        | Forces the enchantment glint on or off                                                                                                                                                                                                                                                                                             |
| `full3d`         | `true` or `false`                                                        | Does nothing in an override and logs a warning. In an item file it only picks the parent of the generated model, when the pack has no model of its own for the item                                                                                                                                                                |
| `enchantability` | int, 0 or more                                                           | How good the enchantments a table gives it are, on any item. Gold is 22. `0` removes the enchantability                                                                                                                                                                                                                            |
| `creativeTab`    | tab name                                                                 | Moves the item to that tab, named as in [Creative tabs](#creative-tabs)                                                                                                                                                                                                                                                            |
| `harvestLevels`  | object of tool to level                                                  | The item's harvest level for each tool it names: `pickaxe`, `axe`, `shovel`, `hoe` or `sword`. Levels count as `harvestToolLevel` does                                                                                                                                                                                             |
| `attributes`     | object                                                                   | Replaces the pack item's `attributes` for this one key. Takes the same forms as an item file: `{"attackDamage": 4}`, or the long form with `amount`, `operation` (`0` to `2`) and `slot` (`mainhand`, `offhand`, `feet`, `legs`, `chest` or `head`). With no slot, the item's natural slot is used                                 |
| `repair`         | `false`, or an item id, `#tag` or `*`                                    | Replaces the pack item's `repair` for this one key. `false` removes the repairable component, so anvil repair is refused. Any other item id, `#tag` or `*` sets it. `true` or an empty string logs an error and leaves repair alone                                                                                                |
| `components`     | object                                                                   | Item components by id, written the way a derived item's `components` are, such as `{"minecraft:max_stack_size": 16}`. A `null` value removes the component. It applies after the other item keys, so it wins over them. A component that does not exist or does not decode logs an error and is left out                           |

A name that is both a block and an item, and every placeable block's item is, takes both groups from one file:

```json
{
  "hardness": 0.2,
  "food": {
    "heal": 4,
    "saturation": 0.3,
    "alwaysEdible": true,
    "effects": [
      { "potion": "minecraft:speed", "duration": 200, "amplifier": 1 }
    ]
  }
}
```

At `overrides/minecraft/oak_planks.json` that makes planks break about as fast as dirt and lets them be eaten. `food` takes `heal` (`1`), `saturation` (`0.6`), `alwaysEdible` (`false`; `true` allows eating on a full hunger bar) and `effects`, whose entries are written exactly like a potion type's. An item that is already food takes new `heal`, `saturation` and `alwaysEdible`; `effects` on one of those is not supported, and the log says so. When the edible item places a block, aim at the sky to eat, since aiming at a block places it: that is vanilla's use order, not a bug.

### Fluid properties

*property overrides*

A file with a `fluids` list changes fluids that already exist. The list holds fluid ids, paths or `*` for every fluid, and these keys apply only in such a file:

```json
{
  "fluids": ["water", "lava"],
  "temperature": 400,
  "density": 1200,
  "viscosity": 2000,
  "luminosity": 5,
  "gaseous": false,
  "color": "3366FF",
  "rarity": "uncommon",
  "unlocalizedName": "mypack.brine"
}
```

| Key               | Value                                | What it does                                                                                                                                                                                                                   |
| ----------------- | ------------------------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `temperature`     | int, kelvin                          | The fluid's temperature. Does nothing on 26.4.1 and logs a warning                                                                                                                                                             |
| `density`         | int                                  | The fluid's density, negative for a gas. It does not turn the flow upward. Does nothing on 26.4.1 and logs a warning                                                                                                           |
| `viscosity`       | int                                  | How slowly it flows. The flow speed changes only on another mod's fluid, to once every viscosity / 200 ticks; on a pack fluid, water or lava only the value other mods read changes. Does nothing on 26.4.1 and logs a warning |
| `luminosity`      | 0 to 15                              | Light emitted. The blocks of vanilla water and lava keep their own light                                                                                                                                                       |
| `gaseous`         | `true` or `false`                    | Sets the sign of the density, negative for `true`. Does nothing on 26.4.1 and logs a warning                                                                                                                                   |
| `color`           | hex color                            | Tint of the fluid. It never repaints water or lava in the world                                                                                                                                                                |
| `rarity`          | `common`, `uncommon`, `rare`, `epic` | The fluid's rarity. A chat color logs "Unknown rarity" and `common` is used                                                                                                                                                    |
| `unlocalizedName` | text                                 | The name shown, read from the lang key `fluid.<text>`                                                                                                                                                                          |

### Potion type effects

*property overrides*

`effects` at the top level of the file rewrites a potion type's effect list outright:

```json
{
  "effects": [
    { "potion": "minecraft:levitation", "duration": 200, "amplifier": 0 }
  ]
}
```

At `overrides/minecraft/swiftness.json` the Potion of Swiftness now grants Levitation. Each entry takes `potion` (required), `duration` (`3600`), `amplifier` (`0`), `ambient` (`false`) and `showParticles` (`true`), the same as in `potion_types/`, and the list may not be empty.

### Other mods, reloads and limits

*property overrides*

A target another mod owns should carry that mod in `requires`, so the file is skipped quietly when the mod is not installed instead of being reported as a missing target:

```json
{
  "requires": ["tconstruct"],
  "hardness": 1.0
}
```

Overrides are live. The original values are remembered before the first change, so disabling the pack and running `/rdplserver reload` snaps everything back to what it was, no restart needed; the same happens on every world entry. One file per target: when two packs override the same thing, the later pack's file replaces the earlier one whole, and the log says so.

That includes `randomTick`: a rule added or removed by a reload takes effect at once, in chunks already loaded as well as new ones.

Two limits worth knowing. A block or item whose own code computes a property ignores the field behind it, so the override applies but changes nothing; vanilla only does this for stairs' blast resistance, but mods are free to do it anywhere. And made-edible items only work on items with no right-click behavior of their own: an item that already does something when used keeps doing that.

Overrides need the pack on the client as well as the server, since mining speed, light and eating all happen on the player's screen, so they are not for server-side packs. `overrides` in the `content` config category turns the folder off entirely.

## Hardness groups

*blocks and items*

`<namespace>/hardness/*.json`

The file's path names the group in the log and nothing else reads it, so several files stack.

Gives a group of blocks a mining time multiplier, rolled per block position. The block itself is never changed: nothing is registered, nothing is written into the world, and a world opened without the pack is ordinary vanilla.

```json
{
  "blocks": ["minecraft:stone"],
  "except": [{ "block": "minecraft:oak_log", "properties": { "axis": "y" } }],
  "miningTime": { "min": 1.0, "max": 20.0 },
  "blastResistance": { "min": 1.0, "max": 4.0 },
  "buckets": 10,
  "minHeight": -64,
  "maxHeight": 319,
  "field": { "type": "speckle", "spread": 0.15 },
  "keeps": false,
  "adventure": { "tools": ["minecraft:iron_pickaxe"], "teams": ["red"], "players": [], "entities": ["mypack:digger"] },
  "advancement": "mypack:deep_miner",
  "becomes": { "advancement": "mypack:deep_miner", "block": "mypack:rich_ore" },
  "requires": ["mypack"]
}
```

### Mining and blasting

*hardness groups*

| Key               | Required | Value                                  | Default            | What it does                                                                                                                                                                                                                                   |
| ----------------- | -------- | -------------------------------------- | ------------------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `blocks`          | yes      | list of block names or objects         |                    | The group. Same forms as a worldgen `replace`                                                                                                                                                                                                  |
| `except`          | no       | list of block names or objects         | none               | Taken back out of the group, whatever `blocks` says                                                                                                                                                                                            |
| `miningTime`      | no       | number, or object with `min` and `max` | `1.0`              | How many times longer the block takes to break, for a player and for a `digs` mob alike                                                                                                                                                        |
| `blastResistance` | no       | number, or object with `min` and `max` | `1.0`              | Multiplies the block's blast resistance                                                                                                                                                                                                        |
| `buckets`         | no       | 1 to 256                               | `10`               | How many steps the range is divided into                                                                                                                                                                                                       |
| `minHeight`       | no       | int                                    | the world's bottom | Below this the roll is the hardest step                                                                                                                                                                                                        |
| `maxHeight`       | no       | int                                    | the world's top    | Above this the roll is the hardest step                                                                                                                                                                                                        |
| `unbreakable`     | no       | boolean                                | `false`            | `true`: no player in survival or adventure and no `digs` mob can break the group's blocks, whatever `miningTime` says. Creative still breaks them, and blasts still go by `blastResistance`. `false`: they break at the pace `miningTime` sets |
| `field`           | no       | object                                 | see below          | The shape the roll clumps into                                                                                                                                                                                                                 |
| `requires`        | no       | list of mod ids or pack namespaces     | none               | The file is skipped unless all are present                                                                                                                                                                                                     |

A single number gives every block in the group the same multiplier, and nothing is rolled. A `min` and `max` roll per position: `max` where the field is empty, `min` at the middle of a clump, and the steps between decided by `buckets`.

### Adventure mining and unlocks

*hardness groups*

| Key           | Required | Value            | Default | What it does                                                                                                                                                                                                                                                                                                                                                                                                                |
| ------------- | -------- | ---------------- | ------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `keeps`       | no       | boolean          | `false` | The block stays where it is when it is mined out: the drops, the experience, the tool wear and the break sound all happen and the block is still there to mine again, so the group is an endless seam at whatever pace `miningTime` sets. `true`: the block stays where it is when it is mined out, as described above. `false`: the block is removed when it is mined out, as usual. Creative removes it as ever           |
| `adventure`   | no       | object           | none    | Who may break the group in adventure mode, where nothing breaks otherwise. `tools` lists the items one of which must be in hand, empty for anything held; `teams`, `players` and `entities` say who, a team by its name, a player by name, a mob by its entity id for the `digs` task, and all three empty means anyone with the tool. Survival and creative are untouched                                                  |
| `advancement` | no       | `namespace:path` | none    | The group counts for a player only once they have that advancement. Two groups may name the same block, one with an advancement and one without, and the unlocked one wins; a player without it gets the plain group, or vanilla if there is none. Mobs hold no advancements, so a gated group never reaches a `digs` task, and blast resistance and the texture roll, which belong to no player, come from the plain group |
| `becomes`     | no       | object           | none    | The group's blocks turn into another block, world wide, the moment any player earns `advancement`: `{ "advancement": "mypack:deep_miner", "block": "mypack:rich_ore" }`. Every loaded chunk is swept at once, and a chunk loaded or made later is swept as it comes in, so the old block is gone for good. Give the new block a group of its own to change how it mines                                                     |

### The field

*hardness groups*

The roll is not made for each block entirely on its own, or hard and soft would be pure static with no shape to them. `field` decides what shape it takes, and `type` picks between two ways of getting there.

```json
{
  "field": { "type": "speckle" }
}
```

| Key    | Required | Value                 | Default   | What it does                   |
| ------ | -------- | --------------------- | --------- | ------------------------------ |
| `type` | no       | `speckle` or `seeded` | `speckle` | Which of the two below is used |

#### speckle

*the field*

Every block draws its own step, and a block one face away can pass a weaker step on to it. That gives dense, fine-grained specks, most of them a single block, with the odd larger patch where they meet. It is the closer of the two to how mining feels in the mod this borrows from.

```json
{
  "field": {
    "type": "speckle",
    "chances": [30, 30, 20, 20, 10, 10, 10, 10, 50],
    "spread": 0.15
  }
}
```

| Key       | Required | Value                      | Default                                | What it does                                                                                |
| --------- | -------- | -------------------------- | -------------------------------------- | ------------------------------------------------------------------------------------------- |
| `chances` | no       | list of ints, per thousand | `[30, 30, 20, 20, 10, 10, 10, 10, 50]` | How often a block starts at each step, softest last. Anything left over is the hardest step |
| `spread`  | no       | 0.0 to 1.0                 | `0.15`                                 | How often a step carries to the block next to it, one step weaker or three                  |

The list is read softest-last, so the final entry is the softest step and the first is one above hardest. The default chances sum to 190 per mille, so about eight blocks in ten roll the hardest step on their own, and `spread` softens some of those, which leaves about seven in ten at the hardest step with the rest scattered through it.

#### seeded

*the field*

Seeds sit on a lattice worked out from the world and the position, and a block's step comes from how close it is to the nearest one. That gives fewer, larger, rounder patches that run into one another, and it can grow arms.

```json
{
  "field": {
    "type": "seeded",
    "cell": 8,
    "seeds": 1,
    "reach": 3.0,
    "arms": 0,
    "armReach": 0.0
  }
}
```

| Key        | Required | Value         | Default | What it does                       |
| ---------- | -------- | ------------- | ------- | ---------------------------------- |
| `cell`     | no       | int, blocks   | `8`     | How far apart the seeds are        |
| `seeds`    | no       | 1 to 4        | `1`     | Seeds in each cell                 |
| `reach`    | no       | float, blocks | `3.0`   | How far a seed's influence carries |
| `arms`     | no       | 0 to 6        | `0`     | Arms radiating from each seed      |
| `armReach` | no       | float, blocks | `0.0`   | How far the arms carry             |

With `arms` left out the patches are round. Giving a seed arms turns it into a knot with tendrils, and arms from neighboring knots reach toward each other, which is a vein rather than a blob. Keep `reach` above half of `cell` or the patches cannot touch and you get separate balls with nothing between them.

### Showing it

*hardness groups*

The multiplier is invisible on its own. To let a player see which blocks are tough, give the block a blockstate with one variant per bucket, all of equal weight, listed hardest first:

```json
{
  "variants": {
    "": [
      { "model": "mypack:block/stone_step0", "weight": 1 },
      { "model": "mypack:block/stone_step1", "weight": 1 }
    ]
  }
}
```

Minecraft already picks a variant from a block's position, and a hardness group hands it the bucket instead, so the texture and the multiplier always agree. The example pack does exactly this for its ruby stone.

Three things have to be right, and none of them announce themselves when they are wrong.

**Exactly `buckets` entries, all weighing the same.** The bucket is used as a place in the list, so a list of a different length, or one where the weights differ, quietly points at the wrong texture.

**A model name with `block/` in front.** A blockstate on this version names the model file in full, so `"model": "mypack:block/stone_step0"` reads `models/block/stone_step0.json`; a bare `mypack:stone_step0` looks for `models/stone_step0.json`, which is not there, and the entry is dropped without a word.

**The same key the game asks for.** A block with one state is keyed `""`, and vanilla stone is one of those. A block with properties is keyed by all of them, so an override for a log wants `axis=x`, `axis=y` and `axis=z` each with its own list.

Turn on `worldgenDebug` and every hardness group is checked against its baked model when a world is entered, naming the blockstate, how many variants survived, what texture each one ended up with, and which packs the game merged to get there. That is the quickest way to find any of the three above, and it also warns when overriding a shared blockstate has changed a state the group never named.

### What it does not reach

*hardness groups*

Only a player's own mining is changed. Machines that break blocks read the block's hardness directly and are not affected. Blocks a player places are rolled the same as any other, since the roll belongs to the place rather than to the block, and a block carried elsewhere takes on whatever its new place says.

## Compostables

*blocks and items*

`<namespace>/compostables/*.json`

The file's path names it in the log and nothing else reads it, so several files stack.

Changes which items a composter takes and how likely each one is to raise the level. A pack adds its own items or takes vanilla's out. The loader writes the result as the `neoforge:compostables` data map, so the composter and villagers read it the way they read any data map.

```json
{
  "add": [
    { "item": "mypack:husk", "chance": 0.65 },
    { "item": "#minecraft:flowers", "chance": 0.65 }
  ],
  "remove": ["minecraft:poisonous_potato"],
  "requires": ["mypack"]
}
```

| Key            | Type           | Default | What it does                                                                                                                                           |
| -------------- | -------------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `add`          | list           | none    | Items to make compostable. Each entry is an object with the keys below.                                                                                |
| `add[].item`   | item id or tag | none    | The item as `namespace:name`, or an item tag as `#namespace:name`. An unknown item logs one line naming the file and the id, and the entry is skipped. |
| `add[].chance` | number         | none    | The chance from 0 to 1 that one item raises the composter a level. An entry with no chance, or one outside 0 to 1, logs a line and is skipped.         |
| `remove`       | list of items  | none    | Items or `#` tags to take out of the table, vanilla's included. An unknown item logs a line and is skipped.                                            |
| `requires`     | list           | none    | Pack ids that must all be loaded for the file to apply.                                                                                                |

When two entries name the same item, the one read last wins. A load logs `Loaded N compostable(s) and M compostable removal(s)`. Taking a file out takes its entries out the next time the packs are read.

## Seeds from grass

*blocks and items*

`<namespace>/grass_seeds/*.json`

The file's path names it in the log and nothing else reads it, so several files stack.

Changes the seeds that breaking grass can drop. A pack adds its own seed to the list or takes a vanilla one out. The loader edits the `minecraft:blocks/short_grass` and `minecraft:blocks/tall_grass` loot tables: where a table drops wheat seeds, it now picks one seed from a weighted list, with the table's own chance, fortune bonus and explosion rules still applied to the pick.

```json
{
  "add": [ { "item": "mypack:rice", "weight": 10 } ],
  "remove": ["minecraft:wheat_seeds"],
  "requires": ["mypack"]
}
```

| Key            | Type             | Default | What it does                                                                                                                    |
| -------------- | ---------------- | ------- | ------------------------------------------------------------------------------------------------------------------------------- |
| `add`          | list             | none    | Seeds to add. Each entry is an object with the keys below.                                                                      |
| `add[].item`   | item id          | none    | The seed item, as `namespace:name`. An unknown item logs one line naming the file and the id, and the entry is skipped.         |
| `add[].weight` | number           | `10`    | How likely the seed is against the others in the list. Vanilla wheat seeds weigh 10. Never below 1.                             |
| `remove`       | list of item ids | none    | Seed items to take out of the list. Only wheat seeds are in it to begin with; a `remove` that matches nothing logs that it did. |
| `requires`     | list             | none    | Pack ids that must all be loaded for the file to apply.                                                                         |

Every file's removals run first, then every file's additions, so a seed removed in one file and added in another is present. The tables are rebuilt from the game's own each time they load, so taking a pack out restores wheat seeds. A load logs `Loaded N grass seed(s)`.

---

[Contents](../../HOWTO.md#english) · [← Previous](03-blocks-and-items-1.md) · [Next →](04-crafting-loot-and-trade.md)
