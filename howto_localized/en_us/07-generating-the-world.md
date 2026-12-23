[Contents](../../HOWTO.md#english) · [← Previous](06-the-world-2.md) · [Next →](08-game-modes.md)

# Generating the world

## Worldgen entries

*generating the world*

`<namespace>/worldgen/*.json`

The file's path names the entry, and the `belt`, `field` and `vein` shapes seed their noise from it, so renaming a file moves what it generates.

Describes something that generates. Every entry is a **shape** placed by a **spread**, filtered by where it is allowed.

```json
{
  "block": "mypack:ruby_ore",
  "blocks": [
    { "block": "mypack:ruby_ore", "weight": 80 },
    { "block": "minecraft:magenta_wool", "weight": 20 }
  ],
  "size": 8,
  "attempts": 12,
  "replace": ["minecraft:stone"],
  "adjacent": ["minecraft:air"],
  "minHeight": 8,
  "maxHeight": 48,
  "dimensions": ["minecraft:overworld"],
  "dimensionsAreBlacklist": false,
  "biomes": ["minecraft:windswept_hills"],
  "biomeTypes": ["mountain"],
  "biomesAreBlacklist": false,
  "minTemperature": -100.0,
  "maxTemperature": 100.0,
  "minRainfall": -100.0,
  "maxRainfall": 100.0,
  "minDistanceFromSpawn": 0,
  "sparse": false,
  "retrogen": false,
  "retrogenKey": "ruby_v1",
  "caveRegions": ["dripstone"],
  "snap": "floor",
  "snapDepth": 0,
  "indicators": ["mypack:iron_rock=3", "minecraft:gravel=1", "empty=4"],
  "indicatorCount": { "min": 1, "max": 3 },
  "indicatorSpread": 2,
  "then": ["mypack:quartz_halo=2", "empty=1", { "name": "mypack:side_branch", "weight": 1, "spread": 4, "depth": 0 }],
  "thenCount": 1,
  "thenSpread": 6,
  "thenDepth": { "min": -8, "max": -2 },
  "prospectAs": "Ruby",
  "requires": ["quark"],
  "shape": { "type": "cluster" },
  "spread": { "type": "even" }
}
```

Only `block` is required; everything else may be left out and takes its default. `blocks` replaces `block` when one is not enough and has its own example below.

### What it places

*worldgen entries*

| Key        | Required | Value                          | Default                 | What it does                                                                                    |
| ---------- | -------- | ------------------------------ | ----------------------- | ----------------------------------------------------------------------------------------------- |
| `block`    | yes      | block name                     |                         | What is placed                                                                                  |
| `blocks`   | no       | list of objects                | none                    | A weighted list, used instead of one block. See below                                           |
| `size`     | no       | int or range                   | `8`                     | How many blocks one attempt places, or how large a shape with a radius is                       |
| `attempts` | no       | int or range                   | `8`                     | How many times per chunk it tries                                                               |
| `replace`  | no       | list of block names or objects | `["minecraft:stone"]`   | What it may replace. See below                                                                  |
| `adjacent` | no       | list of block names or objects | none                    | Only place where one of these is among the 26 blocks touching the spot. Same forms as `replace` |
| `sparse`   | no       | boolean                        | `false`                 | `true`: scatters the blocks instead of packing them together. `false`: they are packed together |
| `shape`    | no       | object                         | `{ "type": "cluster" }` | The form it takes. See [Shapes](#shapes)                                                        |
| `spread`   | no       | object                         | `{ "type": "even" }`    | Where it is put. See [Spreads](#spreads)                                                        |

### Where it may generate

*worldgen entries*

| Key                      | Required | Value                 | Default         | What it does                                                                                                                                                                                                                                                                                                                           |
| ------------------------ | -------- | --------------------- | --------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `minHeight`              | no       | int                   | `0`             | Lowest y it will place at                                                                                                                                                                                                                                                                                                              |
| `maxHeight`              | no       | int                   | `64`            | Highest y it will place at                                                                                                                                                                                                                                                                                                             |
| `dimensions`             | no       | list of dimension ids | every dimension | Which dimensions it runs in                                                                                                                                                                                                                                                                                                            |
| `dimensionsAreBlacklist` | no       | boolean               | `false`         | `true`: turn that list into the ones to avoid. `false`: that list is the ones to allow                                                                                                                                                                                                                                                 |
| `biomes`                 | no       | list of biome names   | every biome     | Which biomes it runs in. A bare name is read in the pack's own namespace first, then as `minecraft`                                                                                                                                                                                                                                    |
| `biomeTypes`             | no       | list of biome types   | none            | Biomes by type word, such as `forest` or `nether`                                                                                                                                                                                                                                                                                      |
| `biomesAreBlacklist`     | no       | boolean               | `false`         | `true`: turn those lists into the ones to avoid. `false`: those lists are the ones to allow                                                                                                                                                                                                                                            |
| `minTemperature`         | no       | float                 | `-100.0`        | Coldest biome it will generate in                                                                                                                                                                                                                                                                                                      |
| `maxTemperature`         | no       | float                 | `100.0`         | Warmest biome it will generate in                                                                                                                                                                                                                                                                                                      |
| `minRainfall`            | no       | float                 | `-100.0`        | Driest biome it will generate in                                                                                                                                                                                                                                                                                                       |
| `maxRainfall`            | no       | float                 | `100.0`         | Wettest biome it will generate in                                                                                                                                                                                                                                                                                                      |
| `minDistanceFromSpawn`   | no       | int, blocks           | `0`             | How far from world spawn before it starts                                                                                                                                                                                                                                                                                              |
| `caveRegions`            | no       | list of region names  | none            | Only generate inside these [cave regions](06-the-world-2.md#cave-regions)                                                                                                                                                                                                                                                              |
| `snap`                   | no       | `floor` or `ceiling`  | none            | Move each attempt vertically to the nearest cave floor or ceiling first                                                                                                                                                                                                                                                                |
| `snapDepth`              | no       | int                   | `0`             | How far past the surface `snap` then moves, down from a floor and up from a ceiling. `0` stays in the open space against the surface, `1` is the surface block itself, `2` the one behind it. What it may overwrite is still governed by `replace`, so this is how a pack bands a block just under the ground rather than on top of it |

### Surface signs and followers

*worldgen entries*

| Key               | Required | Value                            | Default            | What it does                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| ----------------- | -------- | -------------------------------- | ------------------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `indicators`      | no       | list of `block=weight`           | none               | Blocks left scattered on the surface over a vein that generated, so a player can tell what lies under the ground; pick them to match the vein's contents. `empty=weight` leaves a spot bare. An entry with no weight, or a weight below 1, is logged and left out, and none is left on a village's or a city's streets and buildings                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `indicatorCount`  | no       | int or range                     | `1`                | How many surface spots each generated vein gets                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `indicatorSpread` | no       | int, blocks                      | `0`                | How far past the vein's footprint an indicator may land                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `then`            | no       | list of `name=weight` or objects | none               | Worldgen entries that grow out of this one right after it generates, attached to it: the follower's origin is set just outside this vein's edge, in the direction `thenSpread` and `thenDepth` give, so the two touch. An entry is `name=weight`, or an object with `name`, `weight` and its own `spread` and `depth` (int or range) that override the vein's for that follower alone, so one list can send a diamond tip down and a branch sideways. A bare name is read in this pack's namespace, `empty=weight` queues nothing. A follower keeps its own shape, blocks, size and `replace` but skips its own attempts, chance, height band and biome gates, and may carry `then` itself, as deep as the pack wants; an entry that already generated in the same chain stops it |
| `thenCount`       | no       | int or range                     | `1`                | How many different followers are picked from that list per generated vein, each entry at most once, so a count equal to the list's length grows every one of them                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `thenSpread`      | no       | int, blocks                      | the shape's radius | How far sideways the direction a follower grows in may lean, rolled from minus this to plus this                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `thenDepth`       | no       | int or range                     | `0`                | How far down (negative) or up the direction leans. `0` with no sideways lean hangs the follower straight down                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `prospectAs`      | no       | string                           | the file name      | How a prospecting item names this entry in its reading, e.g. `Hematite`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |

### Retrogen and requirements

*worldgen entries*

| Key           | Required | Value                              | Default          | What it does                                                                                  |
| ------------- | -------- | ---------------------------------- | ---------------- | --------------------------------------------------------------------------------------------- |
| `retrogen`    | no       | boolean                            | `false`          | `true`: also generate into chunks that already exist. `false`: existing chunks are left alone |
| `retrogenKey` | no       | string                             | the config's key | Overrides the retrogen key for this entry alone                                               |
| `requires`    | no       | list of mod ids or pack namespaces | none             | The entry is skipped unless all are present                                                   |

### Weighted blocks

*worldgen entries*

`blocks` replaces `block` when one entry is not enough. Weights are relative, so 80 and 20 is four to one.

```json
{
  "blocks": [
    { "block": "minecraft:magenta_wool", "weight": 80 },
    { "block": "minecraft:oak_log", "weight": 20, "properties": { "axis": "x" } }
  ]
}
```

| Key          | Required | Value                       | Default | What it does                                                               |
| ------------ | -------- | --------------------------- | ------- | -------------------------------------------------------------------------- |
| `block`      | yes      | block name                  |         | What is placed                                                             |
| `weight`     | no       | int                         | `1`     | How often this one is chosen against the others                            |
| `properties` | no       | object of property to value | none    | Block state properties by name, for a state other than the block's default |

`block` is still required at the top level of the file even when `blocks` is used; the first entry is a good value to put there.

### Replace targets

*worldgen entries*

`replace` is a list, and each entry takes one of two forms.

```json
{
  "replace": [
    "minecraft:stone",
    { "block": "minecraft:oak_log", "properties": { "axis": "y" } }
  ]
}
```

| Form   | Example                                                           | What it matches           |
| ------ | ----------------------------------------------------------------- | ------------------------- |
| Name   | `"minecraft:stone"`                                               | Every state of that block |
| Object | `{ "block": "minecraft:oak_log", "properties": { "axis": "y" } }` | Only that state           |

A 1.12.2 name with metadata on the end, `minecraft:stone:3`, matches every state of the block and says so in the log, since the blocks that carried metadata are separate blocks now: write `minecraft:diorite`. Use `"minecraft:air"` to generate in open space.

### Adjacent blocks

*worldgen entries*

`adjacent` takes the same forms as `replace` and adds a second condition on top of it: the spot is only used when at least one of the 26 blocks touching it, faces, edges and corners, matches the list. Left out, nothing is checked.

```json
{
  "block": "mypack:sulfur_ore",
  "replace": ["minecraft:sandstone"],
  "adjacent": ["minecraft:air"]
}
```

That places sulfur in sandstone only where it is already open to a cave or the surface, and leaves buried sandstone alone. Neighbors in chunks that do not exist yet are treated as not matching rather than being read, so the check never causes a chunk to generate.

Every shape honors it, since it is part of deciding whether a single block may be taken. A `geode` names its crust and filling separately, and those two are placed without the check.

An entry naming only blocks that are not registered is skipped with an error rather than generating everywhere.

### Follower entries

*worldgen entries*

An entry in a worldgen entry's `then` list is a name with a weight, or an object when that follower needs a direction of its own.

```json
{
  "then": [
    "mypack:quartz_halo=2",
    "empty=1",
    { "name": "mypack:side_branch", "weight": 1, "spread": 4, "depth": 0 }
  ]
}
```

| Key      | Required | Value        | Default                  | What it does                                                                                |
| -------- | -------- | ------------ | ------------------------ | ------------------------------------------------------------------------------------------- |
| `name`   | yes      | entry name   |                          | The worldgen entry that grows out of this one. A bare name is read in this pack's namespace |
| `weight` | no       | int          | `1`                      | How often this follower is picked against the others in the list                            |
| `spread` | no       | int, blocks  | the entry's `thenSpread` | How far sideways this follower's direction may lean, for this entry alone                   |
| `depth`  | no       | int or range | the entry's `thenDepth`  | How far down, negative, or up this follower's direction leans, for this entry alone         |

`name=weight` is the short form of an object with only those two, and `empty=weight` queues nothing. Because `spread` and `depth` are per entry, one list can send a diamond tip straight down and a branch sideways off the same vein.

## Shapes

*generating the world*

A `shape` block with a `type`. Keys not listed for a type are ignored by it.

Every key, shown at once. A real file writes only the ones it needs. A key marked for one type is read only by that type.

```json
{
  "shape": {
    "type": "geode",
    "radius": 6,
    "height": 8,
    "width": 12,
    "plane": "circle",
    "slim": false,
    "hanging": false,
    "taper": "needle",
    "outline": "minecraft:obsidian",
    "fill": "minecraft:glowstone",
    "middle": "minecraft:calcite",
    "budding": "minecraft:budding_amethyst",
    "buddingChance": 0.083,
    "crystal": "minecraft:amethyst_cluster",
    "crystalChance": 0.35,
    "crack": 0.2,
    "surface": ["minecraft:grass_block"],
    "seeSky": true,
    "checkStay": true,
    "stackHeight": 1,
    "scatterX": 8,
    "scatterY": 4,
    "scatterZ": 8,
    "log": "mypack:ruby_log",
    "leaves": "mypack:ruby_leaves",
    "vines": false,
    "structure": "mypack:crypt",
    "structures": [
      { "structure": "mypack:crypt", "weight": 3 },
      "mypack:shrine"
    ],
    "integrity": 100,
    "lootTable": "minecraft:chests/simple_dungeon",
    "turns": ["none", { "turn": "half", "weight": 2 }],
    "mirrors": ["none", { "mirror": "leftright", "weight": 2 }],
    "at": [1000, -500],
    "locateAs": "Crypt",
    "field": { "type": "speckle", "spread": 0.15 },
    "threshold": 0.5,
    "fade": 0,
    "pattern": "banded",
    "density": 0.8,
    "rich": "mypack:rich_ruby_ore",
    "poor": "mypack:poor_ruby_ore",
    "richAt": 0.88,
    "poorAt": 0.4,
    "rarity": 400,
    "rarityIsPerChunk": false
  }
}
```

```json
{
  "shape": { "type": "tree", "log": "mypack:ruby_log", "leaves": "mypack:ruby_leaves", "height": { "min": 4, "max": 7 }, "surface": ["minecraft:grass_block"] }
}
```

| Type         | What it makes                                                                                                                                                                                                                                                                                                                                                        |
| ------------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `cluster`    | The default blob, an ore vein. Uses `size`                                                                                                                                                                                                                                                                                                                           |
| `largevein`  | A long wandering vein with branches. Uses `size`                                                                                                                                                                                                                                                                                                                     |
| `plate`      | A flat disc                                                                                                                                                                                                                                                                                                                                                          |
| `geode`      | A hollow pocket with a crust                                                                                                                                                                                                                                                                                                                                         |
| `decoration` | Surface scatter, such as flowers or mushrooms. Uses `size`                                                                                                                                                                                                                                                                                                           |
| `tree`       | A whole tree                                                                                                                                                                                                                                                                                                                                                         |
| `vines`      | Vines on what is already there. Uses `size`                                                                                                                                                                                                                                                                                                                          |
| `basin`      | A bowl that deepens toward the middle                                                                                                                                                                                                                                                                                                                                |
| `spire`      | A tapering column                                                                                                                                                                                                                                                                                                                                                    |
| `nodule`     | A rough ball                                                                                                                                                                                                                                                                                                                                                         |
| `vent`       | A narrow column that stops when it hits something                                                                                                                                                                                                                                                                                                                    |
| `imprint`    | One of your `.nbt` templates. One that fits inside a chunk is nudged so it lands whole in the chunk being built rather than reaching into a neighbor that has not been made yet, whichever way it is turned; one larger than a chunk is placed only where the ground around it already exists                                                                        |
| `belt`       | A cluster spanning several chunks, for stone regions                                                                                                                                                                                                                                                                                                                 |
| `field`      | Veins worked out for every block at once, sharing their shape with hardness groups                                                                                                                                                                                                                                                                                   |
| `vein`       | A deposit worked out as a seeded noise field around an origin, the way Immersive Geology does it: every chunk writes its own slice of every vein whose 24-block reach touches it, so nothing cascades, and `/rdplserver vein` can tell where a vein will be before the land is made. Uses `size`, `attempts`, `rarity` and the height band; `pattern` picks the look |
| `spring`     | A fluid leaking out of a cave wall: placed where rock stands above, below and on three sides with one side open, and set flowing                                                                                                                                                                                                                                     |

### Size and form

*shapes*

| Key             | Used by                                        | Value                        | Default                          | What it does                                                                                                                                                                              |
| --------------- | ---------------------------------------------- | ---------------------------- | -------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `type`          | all                                            | one of the shapes above      | `cluster`                        | Which shape                                                                                                                                                                               |
| `radius`        | plate, geode, basin, spire, nodule, vent, belt | int or range                 | `6`, `32` for belt               | How wide it is                                                                                                                                                                            |
| `height`        | plate, geode, basin, spire, vent, tree         | int or range                 | `1`, `8` for geode, `5` for tree | How tall or thick it is                                                                                                                                                                   |
| `width`         | geode                                          | int or range                 | `12`                             | The overall span of the pocket                                                                                                                                                            |
| `plane`         | plate, basin, spire, vent                      | `circle`, `square`           | `circle`                         | Its footprint                                                                                                                                                                             |
| `slim`          | plate, largevein, nodule                       | boolean                      | `false`                          | `true`: plate: one layer thinner. Largevein: single block branches. Nodule: hollow shell. `false`: plates are full thickness, largeveins have their usual branches, and nodules are solid |
| `hanging`       | spire, vent                                    | boolean                      | `false`                          | `true`: grow downward from a ceiling instead of up from a floor. `false`: grow up from a floor                                                                                            |
| `taper`         | spire                                          | `straight`, `bell`, `needle` | `straight`                       | How the width falls away toward the tip. `straight` narrows evenly, `bell` keeps its width low down then drops, `needle` thins at once into a long point                                  |
| `outline`       | geode                                          | block name                   | none                             | The crust block                                                                                                                                                                           |
| `fill`          | geode                                          | block name                   | none                             | What fills the middle. Left out, the middle is hollow                                                                                                                                     |
| `middle`        | geode                                          | block name                   | none                             | A shell between the body and `outline`, the calcite of the game's amethyst geode                                                                                                          |
| `budding`       | geode                                          | block name                   | none                             | Swapped in for body blocks that face the hollow middle, as budding amethyst is. Needs `fill`                                                                                              |
| `buddingChance` | geode                                          | 0.0 to 1.0                   | `0.083`                          | How many of those body blocks bud                                                                                                                                                         |
| `crystal`       | geode                                          | block name                   | none                             | Grown into the hollow beside a `budding` block, as an amethyst cluster is                                                                                                                 |
| `crystalChance` | geode                                          | 0.0 to 1.0                   | `0.35`                           | How many of those spots grow one                                                                                                                                                          |
| `crack`         | geode                                          | 0.0 to 1.0                   | `0`                              | The chance a geode is cracked open: a tube from the middle out through every layer on one side, filled with `fill`. The game's amethyst geodes use `0.95`                                 |

### Placement

*shapes*

| Key                | Used by                 | Value          | Default               | What it does                                                                                                                                                                                        |
| ------------------ | ----------------------- | -------------- | --------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `surface`          | decoration, tree, spire | list of blocks | none                  | What it will sit on. Spire: the block its base must stand on, or hang from when `hanging` is `true`. An entry names a block or a state, in the forms of a [replace target](#replace-targets)        |
| `whole`            | spire, vent             | boolean        | `false`               | `true`: place it only where every one of its blocks fits. `false`: place the blocks that fit and skip the rest                                                                                      |
| `seeSky`           | decoration              | boolean        | `true`                | `true`: only place where the sky is visible. `false`: placed wherever it fits, sky or not                                                                                                           |
| `checkStay`        | decoration              | boolean        | `true`                | `true`: only place where the block would survive. `false`: placed without that check                                                                                                                |
| `stackHeight`      | decoration              | int or range   | `1`                   | How many to stack on top of each other                                                                                                                                                              |
| `scatterX`         | decoration, tree        | int            | `8`                   | How far it wanders sideways                                                                                                                                                                         |
| `scatterY`         | decoration, tree        | int            | `4`                   | How far it wanders vertically                                                                                                                                                                       |
| `scatterZ`         | decoration, tree        | int            | `8`                   | How far it wanders sideways                                                                                                                                                                         |
| `rarity`           | any                     | int            | none (`400` for belt) | One placement per this many chunks. On a belt this spaces the belts out; on any other shape it gates the whole entry so only one chunk in this many rolls its `attempts` at all. `field` ignores it |
| `rarityIsPerChunk` | any                     | boolean        | `false`               | `true`: turn `rarity` into how many placements each chunk gets instead. `false`: `rarity` stays the usual chance                                                                                    |

### Trees

*shapes*

| Key      | Used by | Value      | Default | What it does                                          |
| -------- | ------- | ---------- | ------- | ----------------------------------------------------- |
| `log`    | tree    | block name | none    | The trunk block                                       |
| `leaves` | tree    | block name | none    | The leaf block                                        |
| `vines`  | tree    | boolean    | `false` | `true`: hang vines from the leaves. `false`: no vines |

A `tree` with no `log` or `leaves` generates nothing, and says so in the log. Naming a `structure`, or several under `structures`, plants that template at each spot instead of growing one, and then no `log` or `leaves` is needed; a templated tree reads `turns`, `mirrors`, `integrity`, `lootTable` and `locateAs` exactly as an `imprint` does.

### Placing templates

*shapes*

| Key                | Used by       | Value                                     | Default | What it does                                                                                                                                                                                                                                                           |
| ------------------ | ------------- | ----------------------------------------- | ------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `structure`        | imprint, tree | `namespace:name`                          | none    | The template to place                                                                                                                                                                                                                                                  |
| `integrity`        | imprint, tree | 1 to 100                                  | `100`   | Percentage of the template's blocks that actually appear                                                                                                                                                                                                               |
| `lootTable`        | imprint, tree | `namespace:path`                          | none    | The loot table every chest inside the placed template is filled from the first time it is opened, and any other container that takes one, a shulker box or a mod's crate among them. Covers `structure` and every entry of `structures`; each chest rolls its own seed |
| `respawn`          | imprint       | object                                    | none    | Brings the placed template back after players clear it. [Respawning structures](#respawning-structures)                                                                                                                                                                |
| `structures`       | imprint, tree | list                                      | none    | Several templates to choose between, one placed each time. Each entry is `{ "structure": "namespace:name", "weight": 3 }`, or a bare name for equal odds. Overrides `structure`                                                                                        |
| `turns`            | imprint, tree | list                                      | any     | Which way round it may be placed: `none`, `quarter`, `half`, `threequarter`. Entries may carry a `weight`. Left out, all four are equally likely                                                                                                                       |
| `turns[].turn`     | imprint, tree | `none`, `quarter`, `half`, `threequarter` | none    | The turn an object entry of `turns` names, as in `{ "turn": "half", "weight": 2 }`                                                                                                                                                                                     |
| `mirrors[].mirror` | imprint, tree | `none`, `leftright`, `frontback`          | none    | The flip an object entry of `mirrors` names, as in `{ "mirror": "leftright", "weight": 2 }`                                                                                                                                                                            |
| `mirrors`          | imprint, tree | list                                      | none    | Flip it as well: `none`, `leftright`, `frontback`, with optional `weight`. An entry naming its own weight is written `{ "mirror": "leftright", "weight": 2 }`, and a `turns` entry the same with `turn`                                                                |
| `at`               | imprint       | two ints, x and z                         | none    | Place exactly once at those block coordinates on the surface, when that chunk generates, instead of by chance. See [Structures at exact places](#structures-at-exact-places)                                                                                           |
| `locateAs`         | imprint, tree | string                                    | none    | Register every structure this entry places under that name, so `/rdplserver locate <name>` finds the nearest. See [Finding placed structures](#finding-placed-structures)                                                                                              |

For a shape no built-in type covers, `imprint` is the way: build it as an `.nbt` template and place that, with `structures` to vary it, `turns` and `mirrors` to turn it about, and `integrity` to dissolve it into something rougher than the file you drew.

### Structures at exact places

*shapes*

Vanilla structures pin to exact spots with `structureAt` in the `terrain` settings, as `structure=x,z` entries, one per line: `"structureAt": ["villages=1000,-500"]`. **The x and z are block coordinates, not chunk coordinates**, and the structure generates in the chunk that holds that block. With `terrainAdaptation` laying villages as city streets, a pinned village's well stands on that block itself, or as near to it as its district allows when the block lies within a few blocks of the district's edge; other structures, and villages laid without it, start where the game would start them in that chunk. One entry per wanted instance. Its spacing, separation, minimum spawn distance and flat-ground checks all stand aside, so the spot is the pack's responsibility, and two pins closer than a chunk apart put two structures in the same chunk. The structure seats to the ground at its chunk by the usual rules once founded.

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "structureAt": ["villages=1000,-500"]
  }
}
```

| Setting       | Type                    | Default | What it does                                                                                                                                                                                                                                                        |
| ------------- | ----------------------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `structureAt` | list of `structure=x,z` | none    | Pins a vanilla structure to an exact spot, one entry per wanted instance. The x and z are block coordinates, and the structure generates in the chunk that holds that block; its spacing, separation, minimum spawn distance and flat-ground checks all stand aside |

An `imprint` entry pins the same way with `"at": [x, z]` in its shape, placing exactly once at those coordinates on the surface when that chunk generates, instead of by chance. It composes with `locateAs`, so a pinned structure can also be found.

### Finding placed structures

*shapes*

An `imprint` entry with `"locateAs": "Crypt"` registers every structure it places under that name, and `/rdplserver locate Crypt` then points at the nearest one, with the name offered in tab completion; `/rdplserver goto Crypt` carries you there. Only structures that have already generated can be found, since pack structures are placed by chance as chunks are made rather than on a grid the game could predict. The names live in the world's save, so they survive restarts and work on servers. A name registered this way can also be given its own permission with `gotoPlaceLevels`, so a pack decides who may be carried to its own structures separately from the vanilla ones.

### Field and vein keys

*shapes*

| Key         | Used by     | Value                         | Default                 | What it does                                                                                                                                                                                                                                   |
| ----------- | ----------- | ----------------------------- | ----------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `field`     | field       | object                        | `{ "type": "speckle" }` | How the field is worked out. Same keys as a hardness group's `field`, described under [The field](03-blocks-and-items-2.md#the-field): `speckle` with `chances` and `spread`, or `seeded` with `cell`, `seeds`, `reach`, `arms` and `armReach` |
| `threshold` | field, vein | 0.0 to 1.0                    | `0.5` (`0.4` for vein)  | How strong the field must be at a block before it is placed. Lower fills more                                                                                                                                                                  |
| `fade`      | field       | int                           | `0`                     | Speckle out the top of the band instead of ending it flat: over the top this many blocks of the height range, each block's odds of placing thin out step by step, the same look the engine gives `deepStone` where it meets the world above    |
| `pattern`   | vein        | `default`, `banded` or `tube` | `default`               | The deposit's look: a warped blob, layers stacked every few blocks, or hollow tubes winding through the rock                                                                                                                                   |
| `density`   | vein        | 0.0 to 1.0                    | `1.0`                   | The share of qualifying blocks that are actually placed, a per-block coin                                                                                                                                                                      |
| `rich`      | vein        | block name                    | none                    | Placed from `richAt` up in the field's range above `threshold`, the heart of the deposit, instead of the entry's blocks                                                                                                                        |
| `poor`      | vein        | block name                    | none                    | Placed in the bottom two fifths of that range, the fringe, instead of the entry's blocks; the middle is the entry's own blocks. Either tier left out places the entry's blocks there                                                           |
| `richAt`    | vein        | 0.0 to 1.0                    | `0.88`                  | Where the rich tier starts in that range: `0.88` keeps the rich block to the strongest eighth of the deposit, a lower number makes the rich core fatter, `1.0` leaves no rich block at all                                                     |
| `poorAt`    | vein        | 0.0 to 1.0                    | `0.4`                   | Where the entry's own blocks start: below this the `poor` block is placed, so `0.4` gives a fringe of the bottom two fifths and `0.0` leaves no poor fringe. Clamped to `richAt`                                                               |

A `field` vein is the one shape you describe rather than pick. It runs the same lattice the hardness groups use, so `seeded` with a few arms gives knots with tendrils reaching toward their neighbors, which is a vein rather than a blob, and `threshold` decides how much of it is solid enough to place:

```json
{
  "shape": {
    "type": "field",
    "threshold": 0.4,
    "field": { "type": "seeded", "cell": 10, "reach": 6.0, "arms": 3, "armReach": 5.0 }
  }
}
```

The keys go in a `field` object of their own, not beside `type`, since `type` on the shape already says `field`.

### Belts

*shapes*

A `belt` is a ball far bigger than one chunk, used for stone regions rather than ore veins. Its `radius` is the ball's size (default 32), and every chunk works out for itself where the balls near it start, from the world seed and the entry's own name, so a belt comes out whole however the chunks are generated and nothing is ever written into a neighboring chunk.

```json
{
  "shape": { "type": "belt", "radius": 32, "rarity": 400 }
}
```

A belt ignores `attempts` and `spread`, since it is placed per chunk rather than per attempt. `minHeight` and `maxHeight` are the band the centers sit in, and the ball reaches `radius` beyond that band. `replace` decides what it eats, `biomes` and the temperature and rainfall limits are checked at the center, so a belt either appears in full or not at all rather than being cut off at a biome edge.

Cost grows with the cube of `radius`, and a low `rarity` multiplies it, so start at the defaults and raise the radius slowly.

### Fields

*shapes*

A `field` places nothing at a point and everything at once. Instead of picking a spot and building a shape around it, it asks a question of every block in the chunk, within `minHeight` and `maxHeight`, and places where the answer is at least `threshold`. The question is the same one hardness groups ask, so the two describe the same veins, and a pack can make a group and an entry that agree.

```json
{
  "block": "mypack:sulfur_ore",
  "replace": ["minecraft:stone"],
  "minHeight": 8,
  "maxHeight": 48,
  "shape": {
    "type": "field",
    "threshold": 0.6,
    "field": { "type": "speckle", "spread": 0.15 }
  }
}
```

| Key         | Required | Value      | Default | What it does                                                                       |
| ----------- | -------- | ---------- | ------- | ---------------------------------------------------------------------------------- |
| `threshold` | no       | 0.0 to 1.0 | `0.5`   | How strong the field has to be before a block is placed                            |
| `field`     | yes      | object     | none    | The same object a hardness group takes, with the same `speckle` and `seeded` types |

A low `threshold` takes most of the field and gives broad seams, a high one takes only the middle of each clump and gives small scattered pockets. With `speckle` you get many tiny specks, with `seeded` you get rounder patches or, once it has arms, knots with tendrils reaching between them.

Like a belt, a field ignores `attempts` and `spread`, since it is asked per chunk rather than per attempt, and it never writes into a neighboring chunk. It is worked out from the world seed and the entry's own name, so the same seed always gives the same veins, and two entries with different names never line up. `replace`, `adjacent`, `biomes` and the climate limits all apply as usual.

## Spreads

*generating the world*

A `spread` block with a `type`.

Every key, shown at once. A real file writes only the ones it needs. A key marked for one type is read only by that type.

```json
{
  "spread": {
    "type": "centered",
    "center": 32,
    "range": 12,
    "smoothness": 3,
    "veinHeight": 24,
    "veinDiameter": 12,
    "verticalDensity": 16,
    "horizontalDensity": 32,
    "offsetMin": 0,
    "offsetMax": 2,
    "ceiling": false
  }
}
```

| Type        | Where it puts things                                   |
| ----------- | ------------------------------------------------------ |
| `even`      | Anywhere between the heights, evenly. The default      |
| `centered`  | Weighted toward one height, thinning out with distance |
| `sprawl`    | Fractal veins spanning a height range                  |
| `terrain`   | Following the surface                                  |
| `cavern`    | On cave floors, or roofs                               |
| `submerged` | Under water or another fluid                           |

| Key                 | Used by  | Value                    | Default                      | What it does                                                                                                                                                                                                                                            |
| ------------------- | -------- | ------------------------ | ---------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `type`              | all      | one of the spreads above | `even`                       | Which spread                                                                                                                                                                                                                                            |
| `center`            | centered | int                      | midpoint of the height range | The height it clusters around                                                                                                                                                                                                                           |
| `range`             | centered | int                      | half the height range        | How far from that height it reaches                                                                                                                                                                                                                     |
| `smoothness`        | centered | 1 to 8                   | `2`                          | How many rolls of `range` are added together. The band reaches about `range` times half this number from `center`, so each roll widens it, and more of the veins gather near `center` inside it. At the default `2` the band reaches `range` either way |
| `veinHeight`        | sprawl   | int                      | the height range             | How tall one vein is                                                                                                                                                                                                                                    |
| `veinDiameter`      | sprawl   | int                      | `12`                         | How wide one vein is                                                                                                                                                                                                                                    |
| `verticalDensity`   | sprawl   | 1 to 100                 | `16`                         | How solid it is vertically                                                                                                                                                                                                                              |
| `horizontalDensity` | sprawl   | 1 to 100                 | `32`                         | How solid it is horizontally                                                                                                                                                                                                                            |
| `offsetMin`         | terrain  | int                      | `0`                          | Lowest offset from the surface                                                                                                                                                                                                                          |
| `offsetMax`         | terrain  | int                      | `offsetMin`                  | Highest offset from the surface                                                                                                                                                                                                                         |
| `ceiling`           | cavern   | boolean                  | `false`                      | `true`: attach to the cave roof instead of the floor. `false`: attach to the cave floor                                                                                                                                                                 |

## Structure maps

*generating the world*

A structure map composes templates into one named building on a grid, far past the 48 block limit of a single `.nbt` file. Each layer is drawn as rows of single characters, one character to a cell, and stacks one cell height above the layer before it. At most 8 layers of 8 by 8 cells, which at the default cell of 32 is 256 blocks a side.

`<namespace>/structuremaps/*.json`

```json
{
  "cell": 32,
  "ground": 0,
  "spacing": 64,
  "chance": 25,
  "dimensions": ["minecraft:overworld"],
  "layers": [
    {
      "palette": { "a": "mypack:keep_base", "b": ["mypack:wall=3", "mypack:wall_broken=1"] },
      "map": ["aba",
              "b.b",
              "aba"]
    },
    {
      "palette": { "a": "mypack:keep_top" },
      "map": [".a.",
              "...",
              ".a."]
    }
  ]
}
```

```json
{
  "cell": 32,
  "at": [1000, -500],
  "layers": [
    { "palette": { "a": "mypack:keep_base" }, "map": ["a"] }
  ]
}
```

A map can also sink under the terrain and fill the spawners and chests its templates hold:

```json
{
  "cell": 24,
  "depth": [8, 20],
  "spacing": 48,
  "chance": 30,
  "spawners": ["minecraft:zombie=3", "minecraft:skeleton=2", "mypack:angry_cow"],
  "loot": "minecraft:chests/simple_dungeon",
  "layers": [
    {
      "palette": { "a": "mypack:dungeon_rooms" },
      "map": ["aa",
              "aa"]
    }
  ]
}
```

| Setting                  | Type                   | Default | What it does                                                                                                                                                                                                                                                                                                                                              |
| ------------------------ | ---------------------- | ------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `cell`                   | number                 | `32`    | The grid pitch in blocks, up to 48. A template smaller than the cell sits at the cell's corner, so full-size pieces butt together seamlessly                                                                                                                                                                                                              |
| `ground`                 | number                 | `0`     | Which layer floors at the terrain surface. Layers before it dig down, which is how a building gets basements                                                                                                                                                                                                                                              |
| `at`                     | two numbers            | none    | Pins one copy at exact block coordinates, the way `structureAt` pins a village                                                                                                                                                                                                                                                                            |
| `spacing`                | number                 | `0`     | Scatters copies on a grid this many chunks apart, jittered from the world seed. `0` scatters none, so a map with only `at` builds exactly once                                                                                                                                                                                                            |
| `chance`                 | number                 | `100`   | The percent of grid spots that build a copy                                                                                                                                                                                                                                                                                                               |
| `depth`                  | number, or two numbers | none    | Sinks the building under the terrain: the ground layer's floor sits this many blocks below the sampled surface instead of at it. Two numbers are a least and a most, and each copy rolls its own from the world seed. Applies to copies the map scatters or pins with `at`; a map a village or city places still floors its `ground` layer at the surface |
| `spawners`               | list of entity ids     | none    | The mob for every spawner in the map's templates that was saved with none, or with only a pig. An entry may carry a weight, as `id=2`; a spawner saved with a mob other than a pig keeps it. An id nothing registers (a pack's entity variant while `vanillaClients` is `true`) is left out of the roll                                                   |
| `loot`                   | loot table id          | none    | The loot table for every chest and trapped chest in the map's templates that was saved with no loot table and no items; a chest saved with either keeps it                                                                                                                                                                                                |
| `respawn`                | object                 | none    | Brings the building back after players clear it. [Respawning structures](#respawning-structures)                                                                                                                                                                                                                                                          |
| `dimensions`             | list of dimension ids  | all     | Where the map may build, a pack's own dimensions included                                                                                                                                                                                                                                                                                                 |
| `dimensionsAreBlacklist` | true/false             | `false` | `true`: `dimensions` names the dimensions to skip. `false`: it names the only ones to build in                                                                                                                                                                                                                                                            |
| `biomes`                 | list of biome ids      | all     | Biomes the map may build in, checked at the middle of its footprint. A name without a namespace matches the biome of that name in any namespace, and `#` names a biome tag                                                                                                                                                                                |
| `biomeTypes`             | list of text           | all     | Biome types (`FOREST`, `SANDY`, `OCEAN`) the map may build in, added to `biomes`                                                                                                                                                                                                                                                                          |
| `biomesAreBlacklist`     | true/false             | `false` | `true`: `biomes` and `biomeTypes` are the ones to avoid. `false`: they are the ones to use                                                                                                                                                                                                                                                                |
| `minDistanceFromSpawn`   | number                 | `0`     | No copy builds closer than this many blocks to the world spawn                                                                                                                                                                                                                                                                                            |
| `noOceans`               | true/false             | `false` | `true`: no copy builds where the footprint's middle is an ocean biome                                                                                                                                                                                                                                                                                     |
| `layers`                 | list                   | none    | The layers, bottom up, each a `palette` and a `map`                                                                                                                                                                                                                                                                                                       |

A palette names templates by registry key from a pack's `<namespace>/structures/`.

| Value                                       | What it does                                                                                                                                                        |
| ------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `"a": "mypack:keep"`                        | Every `a` cell of that layer places this template                                                                                                                   |
| `"a": ["mypack:wall=3", "mypack:broken=1"]` | Each `a` cell rolls the list by weight, from the world seed and the cell's spot, so two copies of the building differ but the same world always builds the same one |
| `.`                                         | An empty cell, nothing placed                                                                                                                                       |

Every copy rolls one of the four facings from the world seed and the whole building turns together, templates included, so walls that meet across cells still meet; a map turns but never mirrors. The ground layer floors at the sampled terrain surface under the building's middle, and the whole map shares that one height. A scattered map is a structure of its own to the game, placed through a structure set written for you, so each chunk builds only its own slice of the grid and a building spanning many chunks arrives without cascading generation, whatever order the chunks load in. A [village plot](#village-plots) of type `template` may also name a map as its `structure`, which makes the composite a city building.

A map carves into the terrain: every block a template holds, air included, replaces what was there, while an empty cell or the space around a smaller template stays solid, so give each room its air in the template and a shaft its cells up to the surface.

## Respawning structures

*generating the world*

A structure can come back after players have cleared it: its chests refill, its spawners reset, its mobs return, and broken walls can be rebuilt. Add a `respawn` object to a structure map, a cave region, a village plot, or the `shape` of an `imprint` worldgen entry.

```json
{
  "cell": 24,
  "at": [128, -64],
  "loot": "minecraft:chests/simple_dungeon",
  "respawn": { "after": 1200, "playerDistance": 48, "loot": "emptied", "rebuild": "broken" },
  "layers": [
    {
      "palette": { "a": "mypack:crypt" },
      "map": ["a"]
    }
  ]
}
```

| Setting          | Type       | Default   | What it does                                                                                                                                                                                                |
| ---------------- | ---------- | --------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `after`          | number     | none      | Seconds from one reset to the next, counted from when the structure was built. At least `10`; `0` turns respawning off. Required                                                                            |
| `playerDistance` | number     | `64`      | No reset happens while a player is within this many blocks of the structure, up to `256`; it tries again 15 seconds later                                                                                   |
| `loot`           | text       | `emptied` | Which chests refill from the loot table they were built with, as listed below                                                                                                                               |
| `spawners`       | true/false | `true`    | `true`: puts every spawner back as it was built, mob and timings included. `false`: spawners are not put back                                                                                               |
| `mobs`           | true/false | `true`    | `true`: puts back the mobs the template holds. Imprints and cave regions only. `false`: no mobs are put back                                                                                                |
| `mobCap`         | number     | `0`       | The most of the template's mob types alive in the structure after a reset, up to `64`. `0` is as many as the template holds                                                                                 |
| `rebuild`        | text       | `none`    | Which blocks are put back, as listed below                                                                                                                                                                  |
| `keepPortals`    | true/false | `false`   | `true`: a rebuild leaves every portal block and portway block that stands in the structure alone, so a gate placed in it survives. Applies to structure maps, villages, imprints, cave regions and dungeons |
| `skipClaimed`    | true/false | `false`   | `true`: no reset happens while any chunk the structure covers is claimed by a player or team; it tries again 15 seconds later                                                                               |

| Value               | What it does                                                                                          |
| ------------------- | ----------------------------------------------------------------------------------------------------- |
| `loot: "none"`      | Chests are left alone                                                                                 |
| `loot: "emptied"`   | Only a chest with nothing left in it refills; one still holding items keeps them                      |
| `loot: "all"`       | Every chest is emptied and refilled                                                                   |
| `rebuild: "none"`   | No blocks are put back                                                                                |
| `rebuild: "broken"` | A template block is put back only where it is now air or something replaceable, so player builds stay |
| `rebuild: "full"`   | Every template block is placed again, over whatever stands there                                      |

Only the chests that had a loot table when the structure was built refill. A reset waits until every chunk the structure covers is loaded and never loads or generates one; a structure in unloaded land resets when a player next brings it in. Structures built before the pack added `respawn` are not tracked. Everything runs on the server, so players need nothing installed.

## Procedural dungeons

*generating the world*

A dungeon is a buried, multi-level building of rooms, corridors and shafts. The mod plans it from the world seed rather than stamping it from templates, so the same seed gives the same dungeon. Each chunk writes only its own part of the dungeon, and a chunk never loads or generates a neighbor to finish its share. RDPL ships no dungeon theme, so a pack has to give at least one, or its dungeons place nothing. The look, mobs and loot of a dungeon all come from its theme.

`<namespace>/dungeons/*.json` for dungeons, `<namespace>/dungeonthemes/*.json` for themes

### Dungeon file

```json
{
  "name": "Old Crypt",
  "themes": ["mypack:stone_crypt=3", "mypack:mossy_crypt=2", "mypack:sand_tomb"],
  "dimensions": ["minecraft:overworld"],
  "chance": 75,
  "minDistance": 600,
  "minDistanceFromSpawn": 200,
  "noOceans": true,
  "biomeTypes": ["ocean", "river"],
  "biomesAreBlacklist": true,
  "locateAs": "Crypt",
  "sizes": [
    { "name": "small", "weight": 30, "footprint": 80, "levels": [2, 5], "rooms": [10, 20] },
    { "name": "large", "weight": 25, "footprint": 144, "levels": [6, 9], "rooms": [20, 40] }
  ],
  "surfaceBuffer": 7,
  "levelHeight": [5, 8],
  "roomSize": [5, 15],
  "corridor": { "width": 3, "height": 3 },
  "loops": 25,
  "rolls": { "pillars": "some", "liquids": { "none": 5, "few": 30, "some": 50, "plenty": 20 }, "naturals": "few" },
  "roomKinds": [
    { "kind": "hall", "weight": 10 },
    { "kind": "library", "weight": 2, "maxPerDungeon": 3, "minSize": [7, 7], "height": [5, 7],
      "decor": ["shelves", "carpet", "cobweb"], "loot": "library", "mobs": "weak" }
  ],
  "entrance": { "types": ["simple=2", "spiral=2", "toproom=3"], "topRoomTemplates": ["mypack:crypt_ruin=2"], "extra": "few" },
  "boss": { "templates": ["mypack:boss_hall"], "size": [12, 12], "height": [8, 10], "mob": "boss", "loot": "boss" },
  "shafts": ["ladder=2", "spiral=2", "stairs=1"],
  "difficulty": "norm",
  "support": { "depth": 12 },
  "decay": { "base": 20, "perDepth": 25 },
  "levelRules": [
    { "fromDepth": 0.5, "theme": "mypack:deep_crypt", "lootBonus": 1 }
  ],
  "respawn": { "after": 3600, "playerDistance": 64, "loot": "emptied", "spawners": true, "rebuild": "broken" }
}
```

| Key                      | Type                            | Default                          | What it does                                                                                                                                                                                                                      |
| ------------------------ | ------------------------------- | -------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `retrogen`               | true/false                      | `false`                          | `true`: the dungeon is also built into chunks saved before it existed, when the `retrogen` setting is on. Each chunk records it with a token of its own, and a chunk a structure map claims is skipped. See [Retrogen](#retrogen) |
| `name`                   | text                            | the file name                    | Name in logs                                                                                                                                                                                                                      |
| `themes`                 | list of `id` or `id=weight`     | none, required                   | The theme pool. Each site draws one theme from it. A theme the site's biome, dimension or height refuses is left out. If none is left, the site gets no dungeon                                                                   |
| `dimensions`             | list of dimension ids           | the Overworld                    | Dimensions the dungeon may generate in                                                                                                                                                                                            |
| `dimensionsAreBlacklist` | true/false                      | `false`                          | `true`: turns `dimensions` into the list of dimensions to avoid. `false`: `dimensions` lists the only dimensions it may generate in                                                                                               |
| `chance`                 | 1 to 100                        | `75`                             | Percent of sites that hold a dungeon, rolled once per site from the world seed                                                                                                                                                    |
| `minDistance`            | 0 to 100000 blocks              | `600`                            | Least distance between two sites of this dungeon, or of its `group`, taken on whichever of x and z is larger                                                                                                                      |
| `group`                  | text                            | the dungeon's own id             | Dungeons in one group keep their sites apart by the largest `minDistance` in the group                                                                                                                                            |
| `minDistanceFromSpawn`   | 0 to 100000 blocks              | `0`                              | A site this close to the world spawn is refused                                                                                                                                                                                   |
| `noOceans`               | true/false                      | `true`                           | `true`: refuses a site whose center biome is an ocean. `false`: ocean sites are allowed                                                                                                                                           |
| `biomes`                 | list of biome ids               | none                             | Biome filter, as for worldgen entries                                                                                                                                                                                             |
| `biomeTypes`             | list of biome types             | none                             | Biome filter by type word, such as `ocean` or `river`. Themes add their own filters                                                                                                                                               |
| `biomesAreBlacklist`     | true/false                      | `false`                          | `true`: turns `biomes` and `biomeTypes` into the biomes to avoid. `false`: they are the biomes the dungeon may use                                                                                                                |
| `at`                     | `[x, z]`, or a list of them     | none                             | Pins a dungeon at exact block coordinates. Skips `chance`, `minDistance` and the biome filter, the way `at` pins a structure map                                                                                                  |
| `locateAs`               | text                            | none                             | Registers every site under this name, so `/locate <name>` finds one. It works before the chunk has generated                                                                                                                      |
| `sizes`                  | list of size objects            | the four built in sizes          | The size roll for each site. See the size table                                                                                                                                                                                   |
| `shrink`                 | 0 to 100 percent                | `0`                              | Each level's field is this much narrower than the one above, down to a floor of half the footprint                                                                                                                                |
| `surfaceBuffer`          | 0 to 64 blocks                  | `7`                              | Solid cover between the top level's ceiling and the surface                                                                                                                                                                       |
| `minY`                   | block y                         | the world floor                  | The lowest floor a level may take. Levels that no longer fit are not built                                                                                                                                                        |
| `levelHeight`            | `[min, max]`, 4 to 64           | `[5, 8]`                         | Block height of one level, from floor to ceiling. The rolled height is per level. Rooms are clamped to it minus 2                                                                                                                 |
| `roomSize`               | `[min, max]`, 3 to 64           | `[5, 15]`                        | Room width and depth range. A minimum below the corridor width plus 2 is raised to that, and the log says so                                                                                                                      |
| `corridor`               | `{ "width", "height" }`         | `{ 3, 3 }`                       | Size of the links between rooms. Width is 1 to 5. Height is 2 up to the lowest `levelHeight` minus 2                                                                                                                              |
| `loops`                  | 0 to 100 percent                | `25`                             | Extra links between rooms beyond the spanning tree, as a share of the possible neighbor pairs                                                                                                                                     |
| `rolls`                  | object of element to degree     | none                             | Degrees for the 13 rolls, as listed below. Rolled once per dungeon. A roll left out is `none`                                                                                                                                     |
| `roomKinds`              | list of room kind objects       | one `hall`                       | The typed rooms and their weights. See Room kinds                                                                                                                                                                                 |
| `entrance`               | object                          | `{ "types": ["simple"] }`        | How the dungeon reaches the surface. See Entrance, boss and shafts                                                                                                                                                                |
| `boss`                   | object                          | none                             | The boss room. See Entrance, boss and shafts                                                                                                                                                                                      |
| `shafts`                 | list of `type` or `type=weight` | `ladder`                         | The link types between levels: `ladder`, `spiral` and `stairs`                                                                                                                                                                    |
| `difficulty`             | preset name or object           | `"norm"`                         | How many rooms get mobs, how tiers climb and how often spawners appear. See the preset table                                                                                                                                      |
| `support`                | object, `true` or `false`       | `{ "depth": 8 }`                 | How far a column is filled down from a floor over air or liquid. `false` turns the pass off                                                                                                                                       |
| `decay`                  | object                          | `{ "base": 15, "perDepth": 20 }` | Strength of the decay blocks: `base` is the start and `perDepth` is added with depth. Each is 0 to 100                                                                                                                            |
| `levelRules`             | list                            | none                             | Overrides by depth. See Depth rules                                                                                                                                                                                               |
| `respawn`                | object                          | none                             | The same object as in Respawning structures. It applies to the whole dungeon                                                                                                                                                      |

The size objects set the shape of each size. A size's keys are:

```json
{ "sizes": [
  { "name": "small", "weight": 30, "footprint": 80, "levels": [2, 5], "rooms": [10, 20] },
  { "name": "medium", "weight": 25, "footprint": 112, "levels": [4, 7], "rooms": [15, 30] },
  { "name": "large", "weight": 25, "footprint": 144, "levels": [6, 9], "rooms": [20, 40] },
  { "name": "vast", "weight": 20, "footprint": 176, "levels": [8, 11], "rooms": [25, 50] }
] }
```

| Key           | Type                   | Default                          | What it does                                                                                                                                                                                                                                            |
| ------------- | ---------------------- | -------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`        | text                   | `size` and its position          | Name in logs                                                                                                                                                                                                                                            |
| `weight`      | 1 to 1000000           | `1`                              | The size's share in the size roll                                                                                                                                                                                                                       |
| `footprint`   | 48 to 176 blocks       | `112`                            | Side of the square field the levels sit in                                                                                                                                                                                                              |
| `levels`      | `[min, max]`, 1 to 64  | `[4, 7]`                         | Level count, rolled uniformly                                                                                                                                                                                                                           |
| `rooms`       | `[min, max]`, 1 to 400 | `[15, 30]`                       | Rooms per level, rolled uniformly                                                                                                                                                                                                                       |
| `maxRoomSize` | 3 to 64                | the dungeon's `roomSize` maximum | Largest width or depth of a plain room in this size. It cannot exceed the dungeon's `roomSize` maximum; below its minimum it is ignored. Template rooms and a boss `size` keep their own size, and a room kind whose `minSize` is larger becomes a hall |

A difficulty preset sets the defaults for the mob side of a dungeon. An object may name a `preset` as its base and then change any of the keys below it.

```json
{ "difficulty": { "preset": "hard", "spawners": 40, "entranceMobs": false } }
```

| Preset or key | Spawners | Promote | Max tier | Node tier | Boss tier | Blocks per spawner | Entrance mobs |
| ------------- | -------- | ------- | -------- | --------- | --------- | ------------------ | ------------- |
| `baby`        | 30       | 0       | 0        | 0         | 0         | 371                | `false`       |
| `noob`        | 40       | 10      | 1        | 1         | 1         | 248                | `false`       |
| `norm`        | 50       | 20      | 1        | 1         | 2         | 180                | `false`       |
| `hard`        | 60       | 30      | 2        | 2         | 3         | 136                | `true`        |
| `nuts`        | 70       | 50      | 2        | 2         | 4         | 50                 | `true`        |

Each key an object leaves out comes from its preset, and from `norm` when it names none. Tiers run from 0 for `common` up to 4 for `boss`.

| Key                | Type          | Default         | What it does                                                                                                                                                    |
| ------------------ | ------------- | --------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `preset`           | preset name   | `norm`          | The preset the other keys change                                                                                                                                |
| `spawners`         | 0 to 100      | from the preset | Percent of rooms that get mobs                                                                                                                                  |
| `promote`          | 0 to 100      | from the preset | Percent chance per step that a room's mob tier goes up one                                                                                                      |
| `maxTier`          | 0 to 4        | from the preset | Highest tier promotion lifts an ordinary room to; no room on the deepest level is below half of it, rounded down, and the levels above rise toward that in step |
| `nodeTier`         | 0 to 4        | from the preset | Lowest tier of rooms where several paths meet                                                                                                                   |
| `bossTier`         | 0 to 4        | from the preset | Highest tier promotion lifts those meeting rooms to; the boss room takes its tier from the boss mob instead                                                     |
| `blocksPerSpawner` | 1 to 100000   | from the preset | Spawner density, in blocks of dungeon per spawner                                                                                                               |
| `entranceMobs`     | true or false | from the preset | `true`: the entrance room gets mobs when its room kind sets no spawner count. `false`: it gets none in that case                                                |

The 13 rolls each name one feature. A degree sets the chance that the feature appears, as the next table shows.

```json
{ "rolls": { "pillars": "some", "liquids": { "none": 5, "few": 30, "some": 50, "plenty": 20 }, "naturals": "few" } }
```

| Roll          | What it drives                                                                                                |
| ------------- | ------------------------------------------------------------------------------------------------------------- |
| `outside`     | A room may open a sinkhole to the surface                                                                     |
| `liquids`     | Pools in pits and in some rooms                                                                               |
| `subrooms`    | Partition walls that split a room in two                                                                      |
| `islands`     | Islands standing in pits                                                                                      |
| `pillars`     | Pillars in rooms                                                                                              |
| `symmetry`    | A mirrored twin of a pillar or pool                                                                           |
| `variability` | A room may pick another block variant from its theme                                                          |
| `degeneracy`  | How much decay the room's blocks take                                                                         |
| `complexity`  | How many features each room tries to get                                                                      |
| `vertical`    | How much room heights vary within a level, and how often a room sinks one or two blocks below the level floor |
| `entrances`   | Extra shafts from other top level rooms to the surface, used when `entrance.extra` is not set                 |
| `fences`      | Fences around pits and sinkholes                                                                              |
| `naturals`    | A plain box hall becomes a cave room                                                                          |

| Degree   | Chance |
| -------- | ------ |
| `none`   | 0      |
| `few`    | 10     |
| `some`   | 30     |
| `plenty` | 50     |
| `heaps`  | 90     |
| `always` | 100    |

A degree is also written as an object of weights, such as `{ "none": 5, "few": 30 }`, which rolls one degree per dungeon by weight. An object of all zeros is an error and is ignored.

### Room kinds

The room kinds set what each room holds. A dungeon with no `roomKinds` gets one plain `hall` kind.

```json
{ "roomKinds": [
  { "kind": "hall", "weight": 10 },
  { "kind": "library", "weight": 2, "maxPerDungeon": 3, "minSize": [7, 7], "height": [5, 7],
    "decor": ["shelves", "carpet", "cobweb"], "loot": "library", "mobs": "weak" },
  { "kind": "shrine", "weight": 2, "templates": ["mypack:shrine_a=2", "mypack:shrine_b"], "maxPerLevel": 1 }
] }
```

| Key                    | Type                                              | Default                  | What it does                                                                                                                                                  |
| ---------------------- | ------------------------------------------------- | ------------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `kind`                 | text                                              | required                 | The name in logs. `hall` is the plain room                                                                                                                    |
| `weight`               | 1 to 1000000                                      | `1`                      | The kind's share in the roll for each room                                                                                                                    |
| `minLevel`, `maxLevel` | 0 to 64                                           | any level                | The levels it may appear on, counting from the top at 0                                                                                                       |
| `maxPerDungeon`        | 0 to 100000                                       | none                     | The most rooms of this kind in one dungeon. Applied while planning, so the cap holds exactly                                                                  |
| `maxPerLevel`          | 0 to 100000                                       | none                     | The most rooms of this kind on one level                                                                                                                      |
| `minSize`              | `[x, z]`                                          | the room size minimum    | The smallest footprint the kind needs. A room in a slot too small falls back to `hall`                                                                        |
| `height`               | `[min, max]`, 3 to 64                             | the level height minus 2 | Interior height of the room                                                                                                                                   |
| `shapes`               | list of `type` or `type=weight`                   | `box`                    | The room's shape: `box`, `pillared`, `ring`, `pit`, `cross` or `cave`                                                                                         |
| `templates`            | list of `id` or `id=weight`                       | none                     | Structure templates for this kind. Each room of the kind rolls one. See Templates in dungeons                                                                 |
| `yOffset`              | -64 to 64                                         | `0`                      | How far above the level floor the template's row 0 sits                                                                                                       |
| `turns`                | list of `none`, `quarter`, `half`, `threequarter` | any                      | The turns a template may take, as in an imprint                                                                                                               |
| `decor`                | list of decorator names                           | none                     | The theme's decorators to run in the room. See Theme decorators                                                                                               |
| `mobs`                 | text                                              | `common`                 | The mob tier or spawn group of the theme for the room's spawners                                                                                              |
| `loot`                 | text                                              | `basic`                  | The loot set of the theme for the room's chests                                                                                                               |
| `spawners`             | 0 to 100 percent, or `[min, max]`                 | from `difficulty`        | Spawners per room. A number is a chance, and a pair is a count range                                                                                          |
| `chests`               | 0 to 100 percent, or `[min, max]`                 | from `difficulty`        | Chests per room, in the same forms as `spawners`                                                                                                              |
| `rolls`                | object                                            | the dungeon's rolls      | Degree overrides for this kind only                                                                                                                           |
| `decay`                | 0 to 100 percent, or true/false                   | `0`                      | Percent added to the decay strength in this kind's rooms. On a template kind, `true` lets decay touch the template's own blocks, which it does not by default |
| `node`                 | true/false                                        | `false`                  | `true`: marks the room as a hub, which gets a higher mob tier and an extra chest. `false`: an ordinary room                                                   |

### Entrance, boss and shafts

```json
{ "entrance": { "types": ["simple=2", "spiral=2", "toproom=3"], "topRoomTemplates": ["mypack:crypt_ruin=2", "mypack:crypt_gate"], "extra": "few" },
"boss": { "templates": ["mypack:boss_hall"], "size": [12, 12], "height": [8, 10], "mob": "boss", "loot": "boss", "count": 2, "decor": ["carpet", "lamps"] },
"shafts": ["ladder=2", "spiral=2", "stairs=1"] }
```

| Key                         | Type                                                    | Default                             | What it does                                                                                                                 |
| --------------------------- | ------------------------------------------------------- | ----------------------------------- | ---------------------------------------------------------------------------------------------------------------------------- |
| `entrance.types`            | list of `simple`, `spiral` or `toproom`, with `=weight` | `simple`                            | How the top of the dungeon reaches the surface                                                                               |
| `entrance.topRoomTemplates` | list of `id` or `id=weight`                             | none, a procedural building or ruin | Templates for a top room. Used with `toproom`                                                                                |
| `entrance.extra`            | degree (see the rolls table)                            | the `entrances` roll                | The chance of a second shaft from other top level rooms to the surface                                                       |
| `boss.templates`            | list of `id` or `id=weight`                             | none                                | Templates for the boss room                                                                                                  |
| `boss.size`                 | `[min, max]`, 3 to 64                                   | none                                | Footprint of the boss room                                                                                                   |
| `boss.height`               | `[min, max]`, 3 to 64                                   | none                                | Interior height of the boss room                                                                                             |
| `boss.mob`                  | tier or spawn group name                                | `boss`                              | The mobs of the boss room's spawner                                                                                          |
| `boss.loot`                 | loot set name                                           | `boss`                              | The loot set of the boss room's one chest                                                                                    |
| `boss.decor`                | list of decorator names                                 | none                                | The theme's decorators to run in the boss room, as `decor` does in a room kind. Not run in a boss room built from a template |
| `boss.count`                | 1 to 16                                                 | `1`                                 | Spawners in the boss room                                                                                                    |
| `shafts`                    | list of `type` or `type=weight`                         | `ladder`                            | The link type between two levels: `ladder`, `spiral` or `stairs`                                                             |

A dungeon with no `boss` has no boss room: every room on the bottom level is an ordinary room.

### Depth rules

A level rule changes some keys for the levels from a given depth down. `fromDepth` runs from 0.0 at the top level to 1.0 at the bottom level. The last rule at or above a level's depth wins, one key at a time.

```json
{ "levelRules": [
  { "fromDepth": 0.5, "theme": "mypack:deep_crypt", "difficulty": { "spawners": 70 }, "decay": { "base": 35, "perDepth": 25 }, "lootBonus": 1 }
] }
```

| Key          | Type                      | Default             | What it does                                                                            |
| ------------ | ------------------------- | ------------------- | --------------------------------------------------------------------------------------- |
| `fromDepth`  | 0.0 to 1.0                | required            | The depth where the rule starts. A rule without it, or outside the range, is left out   |
| `theme`      | theme id                  | the dungeon's theme | The theme for these levels                                                              |
| `rolls`      | object                    | none                | Degree overrides for these levels                                                       |
| `difficulty` | preset name or object     | none                | A difficulty for these levels                                                           |
| `decay`      | object                    | none                | A decay object for these levels                                                         |
| `lootBonus`  | number                    | none                | Added to every chest level on these levels                                              |
| `roomKinds`  | list of room kind objects | none                | Room kinds for these levels. A rule with this key does not add the plain `hall` default |

### Themes

A theme is a look: the blocks of each part of the dungeon, the mobs, the loot and the decorators. The theme file is one object.

```json
{
  "name": "Stone Crypt",
  "weight": 1,
  "dimensions": ["minecraft:overworld"],
  "biomeTypes": ["forest=3", "plains", "hills"],
  "notBiomeTypes": ["sandy"],
  "biomes": [],
  "notBiomes": ["minecraft:mushroom_fields"],
  "minY": 10,
  "maxY": 60,
  "blocks": {
    "walls": [ { "block": "minecraft:stone_bricks", "weight": 5 },
               { "block": "minecraft:mossy_stone_bricks", "weight": 2 } ],
    "floors": [ { "block": "minecraft:stone_bricks" } ],
    "ceilings": [ { "block": "minecraft:stone_bricks" } ],
    "pillars": [ { "block": "minecraft:stone_brick_slab" } ],
    "fencing": [ { "block": "minecraft:iron_bars" } ],
    "liquid": [ { "block": "minecraft:water" } ],
    "cave": [ { "block": "minecraft:cobblestone" } ],
    "air": [ { "block": "minecraft:air" } ],
    "support": [ { "block": "minecraft:cobblestone" } ],
    "decay": [ { "block": "minecraft:cracked_stone_bricks" }, { "block": "minecraft:cobblestone" },
               { "block": "minecraft:gravel" }, { "block": "minecraft:air" } ]
  },
  "mobs": {
    "common": ["minecraft:zombie=3", "minecraft:skeleton=3"],
    "hard": ["minecraft:cave_spider"],
    "brute": ["minecraft:creeper"],
    "elite": ["minecraft:witch"],
    "boss": ["mypack:crypt_lord"]
  },
  "spawnGroups": [
    { "name": "weak", "mobs": ["minecraft:silverfish"], "weight": 2, "minDepth": 0.0, "maxDepth": 0.4, "kinds": ["library"] }
  ],
  "loot": {
    "weak": [ { "table": "minecraft:chests/simple_dungeon", "weight": 1, "minLevel": 0, "maxLevel": 2 } ],
    "basic": [ { "table": "minecraft:chests/simple_dungeon", "minLevel": 0, "maxLevel": 6 } ],
    "treasure": [ { "table": "minecraft:chests/stronghold_corridor", "minLevel": 2, "maxLevel": 6 } ],
    "boss": [ { "table": "mypack:chests/crypt_boss" } ],
    "library": [ { "table": "mypack:chests/books" } ]
  },
  "decorators": {
    "shelves": { "type": "wallLine", "block": ["minecraft:bookshelf"], "height": 3, "gap": 4 },
    "carpet": { "type": "floorPatch", "block": ["minecraft:red_carpet"], "percent": 60 },
    "cobweb": { "type": "scatter", "block": ["minecraft:cobweb"], "on": "ceiling", "per100": 4 }
  },
  "rolls": { "degeneracy": { "none": 50, "few": 5, "some": 15, "plenty": 50, "heaps": 10 } },
  "difficulty": "norm",
  "lootLevels": 6,
  "lootBonus": 0
}
```

| Key                                                  | Type                                | Default              | What it does                                                                                                                                                                                                                                                                                  |
| ---------------------------------------------------- | ----------------------------------- | -------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`                                               | text                                | the file name        | Name in logs                                                                                                                                                                                                                                                                                  |
| `weight`                                             | number                              | `1`                  | The theme's share in a dungeon's theme roll                                                                                                                                                                                                                                                   |
| `dimensions`, `dimensionsAreBlacklist`               | list of ids, true/false             | all dimensions       | Dimension filter, as for a dungeon                                                                                                                                                                                                                                                            |
| `biomes`, `biomeTypes`, `notBiomes`, `notBiomeTypes` | lists, entries may be `name=weight` | all biomes           | Biome filter by name, by type, and the two exclusions. A weight is that biome's share, so a pool per biome can be built from several themes                                                                                                                                                   |
| `minY`, `maxY`                                       | block y                             | the dungeon's limits | The band the dungeon's top and bottom floors must sit in. A site that has no room in it loses the theme                                                                                                                                                                                       |
| `blocks`                                             | object of lists                     | `walls` required     | The block families, as the next table shows. Each entry is a block object                                                                                                                                                                                                                     |
| `mobs`                                               | object of tier to list              | none                 | The mobs of each tier. See Mob tiers                                                                                                                                                                                                                                                          |
| `spawnGroups`                                        | list                                | none                 | Named groups of mobs with a depth range and the room kinds they go in                                                                                                                                                                                                                         |
| `loot`                                               | object of set to list               | none                 | The chest entries of each loot set. See Loot sets                                                                                                                                                                                                                                             |
| `lootLevels`                                         | 1 to 12                             | `6`                  | The top chest level. The chest level comes from depth, scaled to this, plus `lootBonus`                                                                                                                                                                                                       |
| `lootBonus`                                          | number                              | `0`                  | Added to every chest level in the theme                                                                                                                                                                                                                                                       |
| `swampy`                                             | true/false                          | `false`              | `true`: the floor of every ordinary room (not the entrance, boss, cave or pit rooms, and not a room built from a template) is the theme's `liquid` block, level with the walking surface. Door steps, shafts and pillars stay dry. `false`: floors are dry                                    |
| `swampPercent`                                       | 1 to 100                            | `100`                | Used with `swampy`. The share of the floor that is liquid. `100`: the whole floor, as `swampy` alone does. Less: separate round pools about five blocks across, one block deep, with dry floor between them, placed by a seed of the room. Door steps, shafts and pillars stay dry either way |
| `decorators`                                         | object of name to decorator         | none                 | Decorators that room kinds, and the dungeon's `boss`, may name in `decor`. See Theme decorators                                                                                                                                                                                               |
| `rolls`, `difficulty`, `decay`                       | as in a dungeon                     | none                 | Theme defaults. The dungeon's own value wins, then the depth rules                                                                                                                                                                                                                            |
| `append`                                             | text or list of theme ids           | none                 | Makes the file an append to those themes. See Theme appends                                                                                                                                                                                                                                   |

A block object takes `block`, which is the block id, and optionally `weight`, which defaults to 1 and is at least 1, and `properties`, which is a map of block state names to values. Each dungeon picks one block per family, and the `variability` roll lets a room pick another.

The block families and their fallbacks:

| Family     | Used for                                                         | If the theme leaves it out    |
| ---------- | ---------------------------------------------------------------- | ----------------------------- |
| `walls`    | Room walls. Required in every theme                              | none, the file is ignored     |
| `floors`   | Room floors                                                      | the walls block               |
| `ceilings` | Room ceilings                                                    | the walls block               |
| `pillars`  | Pillars, and the rooms' pillar pieces                            | the walls block               |
| `fencing`  | Fences around pits and sinkholes                                 | the walls block               |
| `liquid`   | Pools                                                            | water                         |
| `cave`     | Cave rooms                                                       | the walls block               |
| `air`      | Open space inside rooms and corridors                            | air                           |
| `support`  | Columns under a floor over air or liquid, and under the entrance | the floors block              |
| `stairs`   | Stair shafts                                                     | stone brick stairs            |
| `slabs`    | Spiral and stair shafts, where the stairs need a slab            | a smooth stone brick slab     |
| `decay`    | The worn blocks, mild to worst                                   | none, so decay places nothing |

```json
{ "blocks": {
  "walls": [ { "block": "minecraft:stone_bricks", "weight": 5 }, { "block": "minecraft:mossy_stone_bricks", "weight": 2 } ],
  "decay": [ { "block": "minecraft:cracked_stone_bricks" }, { "block": "minecraft:cobblestone" }, { "block": "minecraft:air" } ]
} }
```

#### Mob tiers

The mob tiers run in this order, from 0 to 4: `common`, `hard`, `brute`, `elite` and `boss`. A tier with no mobs falls down to the next lower tier that has some. If none is left, the spawner is not placed. A room kind's `mobs` names a tier or a spawn group, and `difficulty` sets how far up the tiers the rooms climb.

```json
{ "mobs": { "common": ["minecraft:zombie=3", "minecraft:skeleton=3"], "hard": ["minecraft:cave_spider"] } }
```

A mob entry is an entity id, with an optional `=weight` and an optional `{nbt}` suffix written after the id. An id that nothing registers is left out of the roll.

```json
{ "spawnGroups": [ { "name": "weak", "mobs": ["minecraft:silverfish"], "weight": 2, "minDepth": 0.0, "maxDepth": 0.4, "tier": "common", "kinds": ["library"] } ] }
```

| Key                    | Type                       | Default      | What it does                                                                            |
| ---------------------- | -------------------------- | ------------ | --------------------------------------------------------------------------------------- |
| `name`                 | text                       | required     | The name a room kind's `mobs` uses to pick this group                                   |
| `mobs`                 | list of entity ids         | none         | The mobs in the group, as in a tier                                                     |
| `weight`               | number, at least 1         | `1`          | The group's share in the roll                                                           |
| `minDepth`, `maxDepth` | 0.0 to 1.0                 | `0.0`, `1.0` | The depth range the group spawns in. The two are swapped if written the wrong way round |
| `kinds`                | list of room kind names    | any          | The room kinds the group may spawn in                                                   |
| `tier`                 | one of the five tier names | none         | A tier the group's mobs belong to. An unknown tier is dropped                           |

#### Loot sets

Each loot set is a list of entries. A chest takes its entries from the set its room names, which is `basic` by default for a room and `boss` for the boss room. Sets `weak`, `basic`, `treasure` and `boss` are the built in ones, and a pack may add its own.

```json
{ "loot": { "treasure": [ { "table": "minecraft:chests/stronghold_corridor", "weight": 2, "minLevel": 2, "maxLevel": 6 } ] } }
```

| Key        | Type               | Default   | What it does                                                               |
| ---------- | ------------------ | --------- | -------------------------------------------------------------------------- |
| `table`    | loot table id      | required  | The vanilla or pack loot table the chest rolls                             |
| `weight`   | number, at least 1 | `1`       | The entry's share among the entries the chest's level allows               |
| `minLevel` | 0 or more          | `0`       | The lowest chest level the entry is used at                                |
| `maxLevel` | number             | any level | The highest chest level the entry is used at. Must not be below `minLevel` |

#### Theme decorators

A decorator is an object with a `type`, a `block` (one id, or a list of ids), and the numbers its type reads. A room kind runs the decorators it names in `decor`.

```json
{ "decorators": {
  "shelves": { "type": "wallLine", "block": ["minecraft:bookshelf"], "height": 3, "gap": 4 },
  "lamps": { "type": "torchLine", "block": ["minecraft:torch"], "gap": 6, "height": 2 },
  "carpet": { "type": "floorPatch", "block": ["minecraft:red_carpet", "minecraft:blue_carpet", "minecraft:lime_carpet"], "percent": 100, "pick": "room" },
  "gallery": { "type": "painting", "art": ["minecraft:pool", "minecraft:sea", "minecraft:sunset"], "gap": 5 },
  "loot": { "type": "fill", "loot": "treasure", "per100": 3 }
} }
```

| Key    | Value            | Default | What it does                                                                                                                                                                                                                                    |
| ------ | ---------------- | ------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `pick` | `cell` or `room` | `cell`  | How a `block` list with several entries is used. `cell`: each placed block picks its own entry, so the entries mix. `room`: each room picks one entry and every block of this decorator in that room uses it, such as one carpet color per room |

| Type         | Numbers it reads (default)     | What it places                                                                                                                                                                                                                                                                                                |
| ------------ | ------------------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `wallLine`   | `height` (1), `gap` (1)        | Runs of four blocks along the walls, each run `height` tall, with `gap` blocks between runs                                                                                                                                                                                                                   |
| `floorPatch` | `percent` (10)                 | Blocks on the floor at that percent of the floor cells                                                                                                                                                                                                                                                        |
| `scatter`    | `per100` (3), `on` (floor)     | Blocks at random on the floor, the ceiling or the walls, `per100` in 100 chance per cell                                                                                                                                                                                                                      |
| `pillarsRow` | `height` (3), `gap` (2)        | A row of pillars down the middle of the room, `height` tall, spaced by `gap`                                                                                                                                                                                                                                  |
| `bannerLine` | `gap` (4), `height` (2)        | Blocks hung on the walls every `gap` blocks, `height` above the floor                                                                                                                                                                                                                                         |
| `torchLine`  | `gap` (4), `height` (2)        | Torches hung on the walls the same way as a banner line                                                                                                                                                                                                                                                       |
| `painting`   | `gap` (4), `height` (2), `art` | Paintings hung on the walls every `gap` blocks, `height` above the floor. It needs no `block`. `art` is one painting id or a list of them, and each spot takes one that fits the wall there. Without `art`, every painting a player can place is used. With `pick` set to `room`, each room uses one painting |
| `fill`       | `per100` (3), `loot` required  | Chests on the wall cells, `per100` in 100 chance per cell, filled from the named loot set                                                                                                                                                                                                                     |

A `fill` with no `loot` set is left out, and a `scatter` `on` that is not `floor`, `ceiling` or `wall` is dropped, so the scatter lands on the floor.

### Theme appends

An append adds to one or more themes without replacing them. Its file has an `append` key, and the keys it writes are merged into each named theme.

```json
{
  "append": ["mypack:stone_crypt", "mypack:mossy_crypt"],
  "blocks": {
    "walls": [ { "block": "minecraft:mossy_stone_bricks", "weight": 4 } ],
    "remove:decay": [ { "block": "minecraft:air" } ]
  },
  "mobs": { "boss": ["mypack:crypt_lord_2"] },
  "lootBonus": 1
}
```

- Appends are applied after every base theme of every pack loads, in order of their resource keys, so the result does not depend on file order.
- In an append, the list keys are added to: `blocks` families, `mobs` tiers, `loot` sets, `decorators`, `biomes`, `biomeTypes`, `notBiomes`, `notBiomeTypes` and `spawnGroups`.
- A list key named `remove:` followed by its key takes entries out instead. `"remove:walls"` takes out a walls entry by its block id, and `"remove:decorators"` takes out a decorator by name.
- Scalar keys replace the base value only when the append writes them: `weight`, `minY`, `maxY`, `lootLevels` and `lootBonus`. The `rolls`, `difficulty` and `decay` keys replace too, when written.
- `name`, `dimensions` and `dimensionsAreBlacklist` stay as the base theme has them.
- An append whose target names no theme of any pack is skipped with a logged error. An append that would leave a theme with no walls is not applied.

### Placing dungeons

Sites are chosen from the world seed. A site is refused when a filter fails, and a refused site is skipped rather than retried. The biome, dimension and height filters are the dungeon's own, and a theme adds its own in the theme's `dimensions`, biome lists and `minY` and `maxY`.

- `dimensions` and `biomes` filter where the dungeon may generate, as the worldgen entries do.
- `noOceans` refuses a site whose center biome is an ocean. It is `true` by default.
- `minDistance` keeps the sites of one dungeon apart. `group` lets several dungeons share that spacing, and each keeps the largest `minDistance` of the group.
- `at` pins copies at exact coordinates and skips `chance`, `minDistance` and the biome filter.
- `locateAs` registers every site under a name for `/locate`. It finds a site even before the chunk has generated.

A dungeon claims only its entrance footprint, so villages keep off it. For how a placed structure is found and how the map is laid out, see [Where it may generate](#where-it-may-generate) and [Finding placed structures](#finding-placed-structures).

### Templates in dungeons

A room kind may name `.nbt` templates from the pack's `<namespace>/structures/`. Each room of that kind rolls one template by weight. The room takes the template's size, turned by the room's turn, and the turns it may take are listed in `turns`. Template row 0 sits `yOffset` blocks above the level floor. For how templates are written and placed, see [Placing templates](#placing-templates).

```json
{ "kind": "shrine", "weight": 2, "templates": ["mypack:shrine_a=2", "mypack:shrine_b"], "turns": ["none", "half"], "yOffset": 1, "maxPerLevel": 1 }
```

### Respawning dungeons

A dungeon takes the same `respawn` object as a structure, and the reset applies to the whole dungeon. Each chunk slice of the dungeon is recorded as its own rebuild, so a reset waits until each chunk is loaded, as for any structure. See [Respawning structures](#respawning-structures) for what each key does.

### Notes

- A dungeon is written one chunk at a time, and no chunk loads or generates its neighbors to finish its part.
- The same seed gives the same dungeon, and a site's theme and size come from the world seed.
- A `depth` in a level rule or a spawn group is a fraction from 0.0 at the top level to 1.0 at the bottom level, not a block count.
- A theme's `biomeTypes` are type words in any case, such as `ocean`, `forest` and `plains`, or a biome tag id such as `minecraft:is_forest`.

## Village plots

*generating the world*

`<namespace>/villages/*.json`

The file's path is the plot's name, which `villagePieces` can then name to keep or drop it.

A file here adds a piece the pack's cities and villages can build. Two kinds, chosen with `type`.

Every key, shown at once. A real file writes only the ones it needs. A key marked for one type is read only by that type.

```json
{
  "type": "farm",
  "weight": 3,
  "leastCount": 1,
  "mostCount": 4,
  "width": 7,
  "height": 4,
  "depth": 9,
  "apron": 2,
  "crops": ["simplecorn:corn", "minecraft:wheat"],
  "edge": "minecraft:oak_log",
  "soil": "minecraft:farmland",
  "water": true,
  "rowWidth": 2,
  "structure": "mypack:blacksmith_shed",
  "integrity": 100,
  "lootTable": "minecraft:chests/village/village_toolsmith",
  "villagers": 2,
  "villagerEntity": "mypack:jeweller",
  "villagerX": 1,
  "villagerY": 1,
  "villagerZ": 1,
  "ground": "minecraft:dirt",
  "requires": ["mypack"]
}
```

### Every plot

*village plots*

| Key          | Used by | Value                              | Default          | What it does                                                                                                                                                                                                                                                                                                                                                                      |
| ------------ | ------- | ---------------------------------- | ---------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `type`       | all     | `farm` or `template`               | `farm`           | Which kind of plot                                                                                                                                                                                                                                                                                                                                                                |
| `weight`     | all     | int                                | `3`              | How often this plot is picked against the pack's others                                                                                                                                                                                                                                                                                                                           |
| `leastCount` | all     | int                                | `1`              | Fewest per district: a district seats plots along its streets up to a cap rolled between the lowest `leastCount` and the highest `mostCount` of the plots it may build, both raised by 16, or by a thirty-second of `villagePlotsLeast` when that is more, while a city grows. Plots behind other plots do not count                                                              |
| `mostCount`  | all     | int                                | `4`              | The top of that roll                                                                                                                                                                                                                                                                                                                                                              |
| `width`      | all     | int                                | `7`              | Size across the street                                                                                                                                                                                                                                                                                                                                                            |
| `height`     | all     | int                                | `4`              | Height cleared above the ground                                                                                                                                                                                                                                                                                                                                                   |
| `depth`      | all     | int                                | `9`              | Size away from the street                                                                                                                                                                                                                                                                                                                                                         |
| `apron`      | all     | int                                | `2`              | How far the ground may be off the street's level under the plot before it is refused or slid along its street: that many blocks of fill under it, or of cut into a rise above it, and no more than that between its highest and lowest corner. A wide plot in hills needs more. Set it high and the plot terraces straight into a slope, which in the wrong place eats a mountain |
| `ground`     | all     | block name                         | `minecraft:dirt` | What is packed underneath on a slope                                                                                                                                                                                                                                                                                                                                              |
| `requires`   | all     | list of mod ids or pack namespaces | none             | The plot is left out unless all are present                                                                                                                                                                                                                                                                                                                                       |

Plots are what the pack's own cities build along their streets, and every template plot also joins the game's own villages as one of their houses, entered at the middle of its front. With no plot files at all, a city builds the game's own village houses for the village type of each district's biome. `weight` decides which of your plots is chosen once a street asks for one, and `villagePieces` in the `villages` settings names the plots a template keeps, as `mypack:smithy`, `smithy` or the structure the plot builds. How the streets themselves are laid, dressed, bridged, tunneled and railed is the `village*` settings under [What each group does](09-control-1.md#what-each-group-does).

### Farms

*village plots*

A `farm` is a field described rather than coded: a plot of the size you ask for, edged with a block, filled with rows of soil separated by water channels, planted with a crop picked per block from your list.

```json
{
  "type": "farm",
  "weight": 3,
  "width": 7,
  "depth": 9,
  "crops": ["simplecorn:corn"],
  "edge": "minecraft:oak_log",
  "water": true,
  "rowWidth": 2
}
```

| Key        | Used by | Value               | Default              | What it does                                                            |
| ---------- | ------- | ------------------- | -------------------- | ----------------------------------------------------------------------- |
| `crops`    | farm    | list of block names | wheat                | Planted one per block, at a random growth stage                         |
| `edge`     | farm    | block name          | `minecraft:oak_log`  | The frame around the plot                                               |
| `soil`     | farm    | block name          | `minecraft:farmland` | What the rows are made of                                               |
| `water`    | farm    | boolean             | `true`               | `true`: put a water channel between the rows. `false`: no water channel |
| `rowWidth` | farm    | int                 | `2`                  | How wide each row of soil is                                            |

### Built from templates

*village plots*

A `template` places one of your `.nbt` structures instead, turned to face the street.

```json
{
  "type": "template",
  "weight": 2,
  "width": 9,
  "height": 6,
  "depth": 9,
  "structure": "mypack:blacksmith_shed",
  "orderSign": "Mine",
  "orderX": 3,
  "orderY": 1,
  "orderZ": 2
}
```

A `template` whose `structure` names one of your [structure maps](#structure-maps) places the whole composite as the plot. The plot's size then comes from the map, its footprint and stacked layers times the cell, so `width`, `height`, `depth` and `integrity` are not read. Layers before the map's `ground` dig down as basements, and weighted palette cells still roll per building, so two towers from the same map can differ.

```json
{
  "type": "template",
  "weight": 2,
  "structure": "mypack:castle",
  "villagers": 4
}
```

| Key              | Used by  | Value            | Default    | What it does                                                                                                                                      |
| ---------------- | -------- | ---------------- | ---------- | ------------------------------------------------------------------------------------------------------------------------------------------------- |
| `structure`      | template | `namespace:name` | none       | The template to place, or one of your structure maps, which then sets the plot's size                                                             |
| `integrity`      | template | 1 to 100         | `100`      | Percentage of the template's blocks that appear                                                                                                   |
| `lootTable`      | template | `namespace:path` | none       | The loot table every chest inside the placed template is filled from the first time it is opened. A plot that names a structure map is left alone |
| `respawn`        | template | object           | none       | Brings the plot back after players clear it. [Respawning structures](#respawning-structures)                                                      |
| `villagers`      | all      | int              | `0`        | How many people the plot spawns                                                                                                                   |
| `villagerEntity` | all      | `namespace:name` | a villager | Who lives there, such as an entity variant of your own                                                                                            |
| `villagerX`      | all      | int              | `1`        | Where they appear, across the plot                                                                                                                |
| `villagerY`      | all      | int              | `1`        | Where they appear, above the floor                                                                                                                |
| `villagerZ`      | all      | int              | `1`        | Where they appear, into the plot                                                                                                                  |
| `profession`     | all      | `namespace:name` | random     | The profession every villager of the plot takes. A plot that names one spawns plain villagers when `villagerEntity` is empty                      |
| `orderSign`      | template | string           | none       | The `sign` word of a work order, in any case. The plot stands that sign, and the order opens at the chest beside it, for free workers only        |
| `orderX`         | template | int              | `1`        | Where the sign stands, across the plot                                                                                                            |
| `orderY`         | template | int              | `1`        | Where the sign stands, above the floor                                                                                                            |
| `orderZ`         | template | int              | `1`        | Where the sign stands, into the plot                                                                                                              |

## City layout maps

*generating the world*

A city map draws a city's street plan on a grid, one character to a cell, and the city is laid out from the drawing instead of rolling one. Streets, plazas and plots come out as the same pieces a rolled city uses, so every street option, bridge, tunnel, subway, sewer, lamp post and plaza centerpiece applies unchanged. `villageLayout` names a [city layout map](#city-layout-maps) that lays the village out from a drawn street plan instead of growing it; empty grows as usual. A weighted list such as `mypack:downtown=3,mypack:harbor` picks one map per village, an entry without a weight weighing 1, rolled from the village's position and the world seed so the same world always gets the same map in the same place.

`<namespace>/citymaps/*.json`

```json
{
  "cell": 48,
  "settings": { "villagePathCenterBlock": "minecraft:red_concrete" },
  "palette": {
    "#": "street",
    "+": "plaza",
    "a": "alley",
    "T": ["mypack:tower_blue=1", "mypack:tower_gray=1"],
    "B": "mypack:block",
    "s": ["mypack:shop_blue=2", "mypack:shop_gray=1"],
    "g": "grow",
    "J": "junction",
    "b": "bulb",
    "E": { "kind": "elevated", "height": 8 },
    "W": { "kind": "street", "settings": { "villagePathExtraWidth": 8, "villagePathSidewalkWidth": 3 } }
  },
  "map": [
    "sss#BBB#sss",
    "sgs#BgB#sgs",
    "###+###+###",
    "BBB#TTT#BBB",
    "BgB#TgT#BgB",
    "###+###+###",
    "sss#BBB#sss"
  ]
}
```

| Setting    | Type   | Default | What it does                                                                                                                                                                                              |
| ---------- | ------ | ------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `cell`     | number | `48`    | The grid pitch in blocks, 8 to 128. Streets run down the middle of their cells at the pack's street width and plots are centered in theirs, so a cell wants the widest plot plus room to front the street |
| `palette`  | object | none    | What each character lays, listed below                                                                                                                                                                    |
| `map`      | list   | none    | The rows, up to 64 by 64 cells. A row shorter than the widest is open past its end                                                                                                                        |
| `settings` | object | none    | City settings for this map alone, under the names a world template uses, such as `villagePathCenterBlock`. They win over the template's, and a biome's own settings still win over them                   |

| Value                                                                   | What it does                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| ----------------------------------------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `"#": "street"`                                                         | A run of street cells along a row or column becomes one street at the pack's width. Where a row run crosses a column run the junction is painted like any other. A lone street cell with no run in either axis is laid as a short stub along the row                                                                                                                                                                                                                   |
| `"+": "plaza"`                                                          | A plaza with its centerpiece. Runs pass through plaza cells, so streets meet at the plaza, and a plaza on a crossing stands its `villageWellStructure` centerpiece in the middle of the crossroads like a roundabout. The first plaza in the file is the city's own center, which pins the map to where the city founds; a map without one is centered there                                                                                                           |
| `"a": "alley"`                                                          | A narrow run. Buildings front it, but it connects nothing, the alley rule as usual                                                                                                                                                                                                                                                                                                                                                                                     |
| `"J": "junction"`                                                       | A street cell laid in both directions, so a crossing stands there even where the drawing runs only one way through it. The arm across it is one cell long                                                                                                                                                                                                                                                                                                              |
| `"b": "bulb"`                                                           | A street cell that ends in a cul-de-sac. Once a map has a bulb cell, only street ends lying in bulb cells get one; a map without any gives three dead ends in four a cul-de-sac, rolled from the world seed. A cul-de-sac is seated only where no plot, other street, railway or plaza centerpiece stands within its reach: it shrinks to fit, down to a little wider than the street, and an end with no room at any size stays a plain end                           |
| `"E": { "kind": "elevated", "height": 8 }`                              | A street cell raised onto a deck `height` blocks, 2 to 64, above the highest ground under its stretch of joined elevated cells, with a ramp of one block a row at each end. A street crossing inside the stretch rises with it, and the plots along it stay on the ground. A stretch whose deck or ramps would reach a railway or the plaza centerpiece stays at grade, with a line in the log. Any value can be written as an object this way, `kind` naming the word |
| `"W": { "kind": "street", "settings": { "villagePathExtraWidth": 8 } }` | A street laid and paved with its own street keys, which win over the map's and the template's. Its width follows its own `villagePathExtraWidth`, `villagePathSidewalkWidth` and line, and its surface, lines and sidewalks follow its own block keys, so an avenue or a lane is drawn with a mark of its own. A run takes the keys of its first cell that sets any. However wide or narrow, a drawn street stays a street: it is never taken for an alley             |
| `"T": "mypack:tower"`                                                   | A plot cell, laid from that plot definition, centered in the cell and facing the nearest street                                                                                                                                                                                                                                                                                                                                                                        |
| `"T": ["mypack:a=3", "mypack:b=1"]`                                     | The same, rolled by weight from the world seed and the cell's spot, so the same world always lays the same plot there                                                                                                                                                                                                                                                                                                                                                  |
| `"g": "grow"`                                                           | Left to the rolled layout, which fills such cells and spreads outward from the map                                                                                                                                                                                                                                                                                                                                                                                     |
| `.` or `open`                                                           | Open ground, nothing laid                                                                                                                                                                                                                                                                                                                                                                                                                                              |

Every map rolls one of the four facings from the world seed and turns whole, so a plan reads the same from any side. Streets are laid first, so a plot that would overlap a street or another plot is left open with a line in the log, and a plot name no pack provides leaves its cell open the same way. The map does not change how the pieces dress: the street keys, `villageBlocks`, the lamps and the plaza centerpiece all read as they do for a rolled city.

## Continuous city

*generating the world*

A continuous city has no edge. With `villageCitySpacing` at `1`, every district of the world is a town of its own: a plaza with the well at its center and streets out of it that meet the streets of the districts around it. The city keeps generating wherever players go, with no open country between towns.

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "terrainAdaptation": true,
    "villageCitySpacing": 1,
    "villageBlockSizes": ["32=3", "64=1"],
    "villagePlotsMost": 0,
    "villagePlotsBackRow": true
  }
}
```

| Setting               | Type                  | Default | What it does                                                                                                                                      |
| --------------------- | --------------------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------- |
| `terrainAdaptation`   | boolean               | `false` | `true`: lays RDPL's own city streets. A continuous city needs it `true`. `false`: no RDPL city streets are laid                                   |
| `villageCitySpacing`  | int, 0 to 256         | `16`    | `1` makes every district a town, which is what makes the city continuous. A larger number seeds separate cities that end at their edge            |
| `villageBlockSizes`   | list of `size=weight` | empty   | How deep the blocks between parallel streets are, rolled once per district, so the city mixes fine and coarse grids                               |
| `villagePlotsMost`    | int, 0 or more        | `0`     | The most plots one district seats. 0 sets no ceiling                                                                                              |
| `villagePlotsBackRow` | boolean               | `true`  | `true`: seats a plot behind every plot that fronts a street, so the inside of each block is built. `false`: the inside of each block is left bare |

Every other street setting, from the road blocks to lamps, bridges, tunnels and sewers, dresses a continuous city as it dresses any other. `villagePlotsLeast` has no effect, since every district is already a whole town. A district whose plan holds two or fewer plots and wells is left empty, as any city that small is.

**How the streets meet.** Every district lays its main cross, the two streets that cross at its well, at the same place inside the district. The cross streets of neighboring districts therefore line up into straight avenues that run on across the world, and the streets out of each plaza join the next district's. A district's well never moves, however its neighbors are laid out.

**What it costs.** Every chunk of a continuous city is built up, so new ground costs everywhere what the middle of a large city costs: placing the buildings and lighting them. A player flying fast outruns generation, and the tick rate drops while new districts generate. Pregenerating the ground players start on, with `pregenOnNewWorld` or `/rdplserver pregen`, and a moderate view distance keep that in hand, but TPS stays lower than in an ordinary world while players explore new ground. The save grows with the ground explored, like any built-up land. The game keeps at most 1024 district plans in memory and makes a plan it let go again from the seed, exactly as before, when it next needs it.

## Retrogen

*generating the world*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "retrogen": true,
    "adoptExistingChunks": false
  }
}
```

| Setting               | Type    | Default | What it does                                                                                                                                                                                                                                                                       |
| --------------------- | ------- | ------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `retrogen`            | boolean | `false` | `true`: catches chunks saved before an entry existed up on every worldgen entry marked `"retrogen": true`. `false`: chunks that already exist are left alone. Chunks are marked as they generate either way, so setting it to `true` later only touches chunks older than the pack |
| `adoptExistingChunks` | boolean | `false` | What happens the first time an old chunk is seen: `true`: it is stamped as though this pack had already generated it and is never caught up; `false`: it is caught up like any other. To fill an existing world, set `retrogen` `true` and this `false`                            |

An entry with `"retrogen": true` is generated into chunks that were saved before you added it. Each chunk records what it has had, so nothing is done twice.

The entry flag only marks an entry as eligible. Catching up is applied when the `retrogen` setting is `true`, which a pack sets in its `settings` block, and it is `false` by default. Alongside it, `adoptExistingChunks` decides what happens the first time an old chunk is seen: `true`, the chunk is stamped as though this pack had already generated it and is never caught up; `false`, it is caught up like any other. Setting `retrogen` to `true` while `adoptExistingChunks` is also `true` does nothing, because every old chunk is written off before it can be queued. To fill an existing world, set `retrogen` to `true` and `adoptExistingChunks` to `false` together. `retrogenChunksPerTick` in the config, default `2`, is how many old chunks are caught up each tick.

```json
{
  "block": "mypack:ruby_ore",
  "size": 8,
  "attempts": 12,
  "minHeight": 8,
  "maxHeight": 48,
  "retrogen": true,
  "retrogenKey": "ruby_v1"
}
```

Changing `retrogenKey` in the config makes every chunk eligible again, which adds the new veins on top of the old ones, so density doubles. That is deliberate, and it is why the key is manual.

## Pregeneration

*generating the world*

Making a world's land ahead of time, so nobody generates chunks while playing: no chunk lag, a known size on disk, and one wait up front instead of a stuttering first hour.

The first 12 chunks around the spawn are always taken in hand, whatever a pack says, because the game makes exactly that much itself before anyone joins. `pregenOnNewWorld` sets how much further to reach, and the command runs one by hand.

`/rdplserver pregen <radius>` makes every chunk within that many chunks of where it is run. `status` says how far along it is and `stop` ends it. The land is asked of the game's own chunk system, `pregenChunksInFlight` chunks at a time, one region file of 32 by 32 chunks at a time, the regions taken in rings from the middle and the chunks of a whole region along a Hilbert curve, with each region finished before the next is begun, and comes back lit and finished, so there is no lighting pass to run afterward.

While a run is going everybody is held: made a spectator, kept in place, shown a pulsing line mid-screen with the progress on the action bar, the sky held still around them, every creature and machine in every dimension frozen, and the time and weather of the dimension being made held where they were. The mode each player arrived in is written onto the player as they are held, so a save taken mid-run, a crash, or a rejoin never strands anyone as a spectator; the run's finish gives back exactly the mode it took, or the pack's `worldGameMode` when one is set, survival for `hardcore`. A client with the mod sees the view fogged while held and the logo fade in afterward; a vanilla client sees the plain hold. How far each dimension was made is saved in the world, so a finished world never runs again. The finish is told to everybody before the world's backup is taken, and a run started from the console or a command block reports its counts back there.

In a pack these go in a [world template's](06-the-world-1.md#world-templates) `settings` block, like every other `chunks` key. Every one of them shown, with `pregenBorderLimit` the one absence since the config alone holds it:

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "pregenOnNewWorld": 63,
    "pregenDimensions": ["minecraft:overworld", "minecraft:the_nether"],
    "pregenAllDimensions": false,
    "pregenDimensionsWhenEntered": ["minecraft:the_end"],
    "pregenToBorder": false,
    "pregenResume": true,
    "pregenChunksInFlight": 32,
    "pregenRunningSays": "Building your world, %d%% done",
    "pregenFinishedSays": "Your world is ready",
    "pregenStoppedSays": "World building stopped",
    "pregenSpectatingSays": "Spectating until the world is ready",
    "pregenLogo": "center",
    "pregenBackup": true,
    "pregenBackupSays": "Pack requested world backup",
    "resetSays": "Pack requested map reset",
    "resetSendsTo": "spawn",
    "resetRuns": "",
    "resetClearsEntities": true,
    "resetClearsScores": true,
    "resetClearsInventory": true,
    "resetClearsExperience": true,
    "spawnChunkRadius": 128,
    "spawnChunkRadii": ["minecraft:overworld=64"],
    "welcomeSays": ["Welcome to Ruby World!", "minecraft:the_nether=Welcome to the Nether!"],
    "saysCard": true,
    "saysIcon": "minecraft:compass",
    "saysColor": "1E2630",
    "saysImage": "rubyworld:textures/gui/card.png",
    "saysBackground": true,
    "saysFont": "rubyworld:runes",
    "toasts": ["advancements"],
    "hiddenToasts": ["periodic_notification"]
  }
}
```

### What is made

*pregeneration*

`config/resourcedatapackloader-common.toml`

```toml
[chunks]
pregenBorderLimit = 8192
```

| Key                           | What it does                                                                                                                                                                                                                             | Why you would set it                                                             |
| ----------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | -------------------------------------------------------------------------------- |
| `pregenOnNewWorld`            | Radius in chunks made around the spawn before anybody plays. 12 is the floor and 0 means that floor rather than nothing, since the game makes 12 chunks around the spawn on its own anyway. Raise it to reach further than the game does | Sets how far a pack reaches past the ground the game already makes               |
| `pregenDimensions`            | Which dimensions are made, by id, in order, each around its own spawn                                                                                                                                                                    | Add the nether, the end, or your own dimensions                                  |
| `pregenAllDimensions`         | `true`: every dimension the server holds, overworld first and the rest in id order, instead of a list. `false`: only the dimensions in `pregenDimensions` are made                                                                       | Packs with many dimensions. Every mod's dimensions count, so mind the size       |
| `pregenDimensionsWhenEntered` | These are made the first time somebody sets foot in them, holding everyone again until done                                                                                                                                              | Dimensions most players never visit; the ones who never go pay nothing           |
| `pregenToBorder`              | `true`: fill each dimension out to its world border instead of a radius, centered on the border. `false`: fill out to the radius `pregenOnNewWorld` sets, around the spawn                                                               | Bounded worlds                                                                   |
| `pregenBorderLimit`           | How far a border may reach, in chunks either way, before the run is refused. Config only, never a pack key                                                                                                                               | A guard against a runaway run; raise it only knowing the time and disk it allows |

Run it yourself before shipping, at the radius being shipped, start to finish. Chunks grow with the square of the radius, 63 either way is sixteen thousand chunks, 500 is over a million, so your test world's region folder and wall clock are the honest numbers to put in front of players. Do not ship a radius that was never run.

### How a run behaves

*pregeneration*

| Key                    | What it does                                                                                                                                                                                                                                                                                                                                                                                                                                 | Why you would set it                                             |
| ---------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------------------- |
| `pregenResume`         | `true`: a stopped or interrupted run picks up where it left off. The run's dimension, center and radius are written into the save when it starts, and the count so far every ten seconds, so a crash, a power cut or a quit mid-run all resume within about ten seconds of where they died on the next load. A run stopped on purpose, by command or by the stall watchdog, stays stopped. `false`: the run starts again from the beginning. | Long runs on servers; small runs restart cheaply without it      |
| `pregenChunksInFlight` | How many chunks the run asks the game for at once. More keeps the generation threads busier and the server less responsive to whoever is held watching                                                                                                                                                                                                                                                                                       | Turn it up on an empty server, down on one people are playing on |

### What players are shown

*pregeneration*

| Key                                                            | What it does                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      | Why you would set it                                                                                                  |
| -------------------------------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | --------------------------------------------------------------------------------------------------------------------- |
| `pregenRunningSays`, `pregenFinishedSays`, `pregenStoppedSays` | The messages for each stage. The first may hold `%d` for the percent and, after it, `%s` for the dimension's name, or `%1$d` and `%2$s` to put them in any order. Left at their defaults they speak each player's language                                                                                                                                                                                                                                                                                                        | Reword them in your pack's voice, name the dimension when several are made, or silence them                           |
| `pregenSpectatingSays`                                         | The mid-screen hold line while land is being made. Left at its default it speaks each player's language; empty shows nothing                                                                                                                                                                                                                                                                                                                                                                                                      | Keep it under about thirty-five characters or small windows clip it                                                   |
| `pregenLogo`                                                   | Where the logo stands when pregeneration finishes: `left`, `center` or `right`, above the mid-screen text, shown for a few seconds and then fading out with the fog                                                                                                                                                                                                                                                                                                                                                               | It is always shown; an unknown word is read as `center`                                                               |
| `welcomeSays`                                                  | The green greeting, shown on every login and after pregeneration. A bare entry is the line for everywhere; a `dimension=message` entry overrides it for that dimension and also greets every arrival there, e.g. `"minecraft:the_nether=Welcome to the Nether!"`. The dimension may also be written as 1.12.2's `0`, `-1` or `1`, and nobody arriving while land is being made is greeted. An empty message after the `=` mutes that dimension; an empty list shows nothing. Left at its default it speaks each player's language | One bare line names your pack; add dimension lines to theme each world. Keep lines under about thirty-five characters |
| `saysCard`                                                     | `true`: shows the lines this mod says, the welcome, the land-making note a player joining mid-run gets and the end of the run (the running progress stays on the action bar), and the threat lines, as a card in the lower right corner instead of in chat. The card slides in, stays eight seconds and fades, and shows over an open screen too. `false`: the lines go to chat.                                                                                                                                                  | Turn it on when chat is busy or the lines should read as part of the world rather than as chatter                     |
| `saysIcon`                                                     | An item drawn on the card, e.g. `minecraft:compass`. Empty draws none                                                                                                                                                                                                                                                                                                                                                                                                                                                             | Give the card your pack's emblem                                                                                      |
| `saysColor`                                                    | The card's background color as hex, e.g. `1E2630`. Empty uses a dark slate                                                                                                                                                                                                                                                                                                                                                                                                                                                        | Match your pack's palette                                                                                             |
| `saysImage`                                                    | A PNG from the pack's client assets, e.g. `rubyworld:textures/gui/card.png`, stretched over the card as its background and drawn over the color. Empty draws none                                                                                                                                                                                                                                                                                                                                                                 | Give the card a painted panel; keep the image wide and short, it is stretched to whatever the text needs              |
| `saysBackground`                                               | `true`: draws the card's panel, its border and the color stripe, and the dark backdrop behind the welcome and the notes in the middle of the screen while a player is held. `false`: leaves only the text, which keeps its shadow, and `saysImage` if one is set                                                                                                                                                                                                                                                                  | Let the lines float over the world, or let a painted `saysImage` stand on its own                                     |
| `saysFont`                                                     | The font the card's text is drawn in, named as `namespace:name`, e.g. `rubyworld:runes`. Empty uses the RDPL font, `resourcedatapackloader:rdpl`. The file it names is described under Cards                                                                                                                                                                                                                                                                                                                                      | Give the card your pack's own lettering                                                                               |
| `toasts`                                                       | Which of the game's toasts, the pop-ups in the upper right corner, are shown. `true` shows them all and `false` none; a list shows only the kinds it names: `advancements`, `recipes` for unlocked recipes, `tutorial` for the how-to hints, `system` for the game's own notices, and `other` for every toast the rest do not cover, such as other mods'. The default shows none. A player's client takes the value as they join                                                                                                  | Keep `["advancements"]` when your pack guides players with advancements and the rest get in the way                   |
| `hiddenToasts`                                                 | Toasts that never show, even when `toasts` shows their kind. A system toast is named by its lowercased id, such as `periodic_notification`, and any other toast by its full class name, modded ones included, such as `net.minecraft.client.gui.components.toasts.TutorialToast`. The server sends the list to each player as they join. The vanilla names are listed under this table. An unknown system id is logged as an error in `logs/rdpl.log`, so a typo shows up there.                                                  | Silence the notices your pack does not want, such as the periodic ones                                                |

Vanilla toast names for `hiddenToasts`. On 1.21.1 the system ids are `narrator_toggle`, `world_backup`, `pack_load_failure`, `world_access_failure`, `pack_copy_failure`, `file_drop_failure`, `periodic_notification`, `low_disk_space`, `chunk_load_failure`, `chunk_save_failure` and `unsecure_server_warning`. The other toasts are `AdvancementToast`, `RecipeToast` and `TutorialToast`.

### Backup and map reset

*pregeneration*

| Key                     | What it does                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            | Why you would set it                                                             |
| ----------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | -------------------------------------------------------------------------------- |
| `pregenBackup`          | `true`: copy the world to a pristine backup once pregeneration finishes, while the players are still held. Generation is then paid once: a later reset, or a new world on the same pack and seed, restores the copy instead of generating again, which is far faster than pregenerating twice. The copy is kept outside the save, at `rdpl-pristine/<world>` beside it, so another mod's backups do not sweep it up and it does not appear in a folder they manage. A copy whose packs no longer match the ones loaded is thrown away and kept again from the world in hand, so a pack change never resets to someone else's map. `false`: no copy is made, and a reset or a new world generates again. | `false`                                                                          |
| `pregenBackupSays`      | The mid-screen line players are shown while that copy is made, with the percentage after it. Empty shows nothing and the copy is made quietly                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           | `Pack requested world backup`                                                    |
| `resetSays`             | The mid-screen line players are shown while `/rdplserver reset` or a round's end puts the map back. Empty resets quietly                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                | `Pack requested map reset`                                                       |
| `resetSendsTo`          | Where players are put by a reset: `spawn`, a position as `x,y,z` or `x,z`, where the height is one above sea level, or either behind `dimension:` to send them into another world, the dimension by id or as 1.12.2's `0`, `-1` or `1`, which is how a reset drops everyone in a lobby rather than back in the arena                                                                                                                                                                                                                                                                                                                                                                                    | `spawn`                                                                          |
| `resetRuns`             | A function run after a reset has cleared the map, named `namespace:path`. This is what builds the arena again, since a pack that made its map from a function can simply run it a second time. Empty runs nothing                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       | empty                                                                            |
| `resetClearsEntities`   | `true`: remove every entity that is not a player. Mobs, dropped items and experience all go, which is what leaves the map as it started. `false`: entities are left in place.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           | `true`                                                                           |
| `resetClearsScores`     | `true`: set every objective the pack keeps back to nothing, so a new match starts from zero. Teams themselves are kept. `false`: objectives keep their scores.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          | `true`                                                                           |
| `resetClearsInventory`  | `true`: empty every player's inventory, armor and off hand included, so a round starts with what the map hands out and not what the last one left. A side's `gives` is handed out again right after. `false`: inventories are kept.                                                                                                                                                                                                                                                                                                                                                                                                                                                                     | `false`                                                                          |
| `resetClearsExperience` | `true`: set every player's experience back to level zero. `false`: experience is kept                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   | `false`                                                                          |
| `resetClearsGates`      | Forget every team's gate unlocks and tallies, so team gates start locked again. Gates kept for a single player or the whole world are left alone. `false`: gates are kept.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              | `false`                                                                          |
| `resetClearsCards`      | Forget which once-per-world cards have fired, so they can fire again in the next round. `false`: cards stay spent.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      | `false`                                                                          |
| `resetClearsData`       | Empty the data scripts keep, the world's, every player's and every team's, as `data()`, `data(player)` and `teamData(name)` store it. `false`: data is kept.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            | `false`                                                                          |
| `resetClearsClaims`     | Release every claimed chunk, anchor and queued claim in every dimension. `false`: claims are kept.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      | `false`                                                                          |
| `resetClearsOwnership`  | Forget every owner record. Use it with `resetClearsClaims`, since claims without their owners are left pointing at nobody. `false`: owners are kept.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    | `false`                                                                          |
| `resetClearsEnderChest` | Empty every player's ender chest. A player who was offline for the reset has whichever of their inventory, experience and ender chest is set to clear emptied on their next login, so nobody keeps what the last round left. `false`: ender chests are kept.                                                                                                                                                                                                                                                                                                                                                                                                                                            | `false`                                                                          |
| `spawnChunkRadius`      | How far from the spawn point, in blocks, chunks are held loaded whether or not a player is there, rounded to whole chunks: `(blocks + 8) / 16` each way, so the default `128` holds 8. As a world starts, the overworld prepares a square 4 chunks wider each way than that before the server is ready. `0` prepares and holds none. RDPL holds them with its own chunk tickets, so on 1.21.1 the `spawnChunkRadius` game rule does nothing while this key is in effect                                                                                                                                                                                                                                 | Hold a machine or a farm at spawn running, or turn the spawn chunks off with `0` |
| `spawnChunkRadii`       | A radius for the overworld written as `dimension=blocks`, as in `minecraft:overworld=64`, which overrides `spawnChunkRadius`. Only the overworld has spawn chunks, so an entry for any other dimension changes nothing                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  | Size the spawn area in a pack that sets its radii by dimension                   |

---

[Contents](../../HOWTO.md#english) · [← Previous](06-the-world-2.md) · [Next →](08-game-modes.md)
