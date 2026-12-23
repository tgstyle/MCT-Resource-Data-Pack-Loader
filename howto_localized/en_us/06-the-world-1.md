[Contents](../../HOWTO.md#english) · [← Previous](05-creatures-and-hazards.md) · [Next →](06-the-world-2.md)

# The world

## World templates

*the world*

`<namespace>/worldtemplates/*.json`

The file's path is the template's name, which the `worldTemplate` config option can name to pick it outright.

Gathers a world's shape into one file, so a pack ships a whole world at once.

```json
{
  "name": "Ruby World",
  "default": "void",
  "dimensions": ["minecraft:overworld"],
  "settings": {
    "voidWorld": true,
    "flatBedrock": true,
    "blockBiomes": true
  },
  "structures": {
    "villages": false,
    "mineshafts": false,
    "strongholds": true
  },
  "roles": { "ocean": "mypack:ruby_ocean" },
  "requires": ["mypack"]
}
```

```json
{
  "settings": {
    "pregenRuns": {
      "runs": "mypack:ruby_pregen_done",
      "scriptFile": "scripts/after_pregen.js",
      "args": { "announce": true }
    },
    "resetRuns": "mypack:ruby_reset"
  }
}
```

| Key          | Required | Value                                                              | Default         | What it does                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| ------------ | -------- | ------------------------------------------------------------------ | --------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`       | no       | string                                                             | the file name   | Shown in the log and in reports                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `default`    | no       | biome name or `void`                                               | `void`          | What fills a biome that blocking removed. `void` leaves the void biome there. A biome that is not registered is logged and the void is used. `fallback` is the same key by another name                                                                                                                                                                                                                                                                                                                               |
| `roles`      | no       | object of role to biome                                            | none            | Biomes filling particular roles: `ocean`, `river`, `beach`, `mushroom`, `swamp`, `hills`, `mountain`, `jungle`, `forest`, `savanna`, `sandy`, `mesa`, `snowy`, `wasteland`, `plains` and `water`, looked at in that order whatever order the file writes them in, so a blocked biome that is both ocean and snowy takes the ocean role. A role naming `void` or a biome that is not registered falls through to the next. Roles apply only in the template's `dimensions`; elsewhere a blocked biome becomes the void |
| `structures` | no       | object of [structure name](11-reference.md#value-lists) to boolean | none            | Vanilla structures: `true` keeps each one on, `false` switches it off                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `settings`   | no       | object                                                             | none            | The settings the template gives this mod, such as `oreWhitelist` or `pregenOnNewWorld`. `pregenRuns` runs when a pregen finishes and `resetRuns` when a reset runs. Each takes a function id, or an object with `runs`, `script` or `scriptFile`, `args` and `include`, all optional. The function runs first, then the script, as in [Scripts in any definition](09-control-1.md#scripts-in-any-definition); a failing script is logged and changes nothing                                                          |
| `dimensions` | no       | list of dimension ids                                              | every dimension | Which dimensions it applies to                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `requires`   | no       | list of mod ids or pack namespaces                                 | none            | The template is skipped unless all are present                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |

A setting that goes in `settings` exists only there: the config has no key for it.

Which template is active is decided by the `worldTemplate` config option. Left at `auto`, the highest priority pack that ships one wins, the same order everything else follows; when more than one pack ships a template, the log names them all and the one in force, since the rest do nothing, settings and all. Naming a template there picks it outright. Five are built in and can be named that way: `void`, `vanilla` (oceans, rivers, beaches, mushroom fields, swamps and hills kept as the game's own, plains everywhere else), `ocean` (rivers and beaches kept, ocean everywhere else), `plains` and `desert`. `auto` never picks a built-in one.

**One biome can build differently.** A `biomes` object inside `settings` holds village settings of its own for a named biome, so a desert village lays sandstone streets where a plains one lays concrete without either being a separate pack. Name a biome by its id, `minecraft:desert`, by one of the type words this mod maps onto biome tags (`sandy`, `snowy`, `desert`, `forest`, `jungle`, `mountain`, `ocean`, `swamp`, `hot`, `cold` and the rest), or by a tag written out, `#minecraft:is_forest`; an exact id is looked at before the types, so a general rule can be overridden for one biome. Everything not named inside a section falls back to the plain setting above it.

```json
{
  "settings": {
    "villagePathBlock": "minecraft:black_concrete",
    "villageSubwayTunnelBlock": "minecraft:stone_bricks",
    "biomes": {
      "sandy": {
        "villagePathBlock": "minecraft:cut_sandstone",
        "villageSubwayTunnelBlock": "minecraft:sandstone"
      },
      "minecraft:snowy_plains": {
        "villageSubwayTunnelBlock": "minecraft:packed_ice"
      }
    }
  }
}
```

Every block setting a road, a bridge, a railway, a subway, a station or a sewer takes answers to this, and the weighted-mix syntax works inside a section as it does outside. The biome is read as a piece is built, and the blocks are taken again wherever the ground changes biome, so a road or a railway crossing out of a desert changes material at the border itself. A log line on world load says how many sections a pack shipped and names them, and with debug on each biome says which section it took, or that it took none and what it would have answered to.

## Game rules

*the world*

`<namespace>/gamerules/*.json`

The file name is yours to choose, only the folder is read, and several files stack.

```json
{
  "minecraft:overworld": {
    "doFireTick": "false",
    "keepInventory": "true",
    "randomTickSpeed": "3"
  },
  "minecraft:the_nether": {
    "doFireTick": "true"
  }
}
```

Each key is the id of the world the rules belong to, `minecraft:overworld`, `minecraft:the_nether`, `minecraft:the_end`, a pack's own or whatever a mod uses; the 1.12.2 numbers `0`, `-1` and `1` are still taken as the vanilla three. Values are strings, as they are in the `/gamerule` command, so `"false"` rather than `false`. These are applied to new worlds. A rule a file leaves out plays the game's own default in that world, not the value the rest of the save uses, and a client with the pack reads the same rules. A dimension file carries the same rules in a `gameRules` block instead, which only ever applies to that world. A rule changed in game, by an op's `/gamerule` or by another mod, is saved with the world and kept over the pack's value after a restart; setting it back to the pack's value drops the saved change.

## Biomes

*the world*

`<namespace>/biomes/*.json`

The file's path is the biome's registry name, so `mypack/biomes/ruby_forest.json` registers `mypack:ruby_forest`. `name` is only what the player is shown, and `biome.mypack.ruby_forest` in the lang files says it in every language.

Every key, shown at once. A real file writes only the ones it needs.

```json
{
  "name": "Ruby Forest",
  "types": ["forest", "dense", "wet"],
  "temperature": 0.7,
  "rainfall": 0.8,
  "rain": true,
  "snow": false,
  "topBlock": "mypack:ruby_grass",
  "fillerBlock": "minecraft:dirt",
  "stoneBlock": "mypack:ruby_stone",
  "skyStone": "minecraft:end_stone",
  "skyIslands": 0.5,
  "skyThickness": 2.0,
  "baseBiome": "minecraft:forest",
  "waterColor": "8040A0",
  "grassColor": "6BA33C",
  "foliageColor": "4E8B2A",
  "snowColor": "E8F0FF",
  "decoration": {
    "trees": 10,
    "extratreechance": 10,
    "flowers": 4,
    "grass": 5,
    "deadbush": 0,
    "mushrooms": 1,
    "bigmushrooms": 0,
    "reeds": 10,
    "cacti": 0,
    "sand": 3,
    "gravel": 1,
    "clay": 1,
    "waterlily": 0,
    "falls": 1
  },
  "spawns": [
    { "entity": "minecraft:sheep", "type": "creature", "weight": 12, "min": 2, "max": 4 }
  ],
  "keepDefaultSpawns": false,
  "spawnChance": 0.1,
  "spawnRates": { "surfaceDay": 0.0, "surfaceNight": 0.5, "undergroundDay": 2.0, "undergroundNight": 2.0 },
  "placement": {
    "climate": "warm",
    "weight": 8,
    "villages": true,
    "strongholds": false,
    "playerSpawn": true
  },
  "villageType": "oak",
  "minHeight": 100,
  "maxHeight": 156,
  "replaces": ["minecraft:plains", "minecraft:forest"],
  "craters": { "chance": 0.1, "minRadius": 8, "maxRadius": 16, "depth": 6 },
  "requires": ["mypack"]
}
```

### The biome

*biomes*

| Key         | Required | Value                              | Default            | What it does                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| ----------- | -------- | ---------------------------------- | ------------------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`      | no       | string                             | the file name      | Name shown to the player                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `types`     | no       | list of biome types                | guessed            | Writes the biome into the tags those type words stand for, such as `forest`, `cold`, `wet` or `nether`, so other mods find it. Left out, the types are guessed from the biome the way the game guessed them: `forest` or `jungle` from three trees or more, `plains` otherwise, `hot`, `cold`, `wet` and `dry` from temperature and rainfall, `sparse` or `dense` from the tree count, `snowy` from `snow`, and `sandy`, `mushroom` or `mesa` from sand, mycelium or terracotta ground |
| `baseBiome` | no       | biome name                         | `minecraft:plains` | An existing biome to copy settings from. One that is not a biome the game or a mod ships is logged, and plains is used                                                                                                                                                                                                                                                                                                                                                                 |
| `inherits`  | no       | file name                          | none               | Start from another biome file, then override what differs; a vanilla biome is copied with `baseBiome` instead                                                                                                                                                                                                                                                                                                                                                                          |
| `requires`  | no       | list of mod ids or pack namespaces | none               | The file is skipped unless all are present                                                                                                                                                                                                                                                                                                                                                                                                                                             |

A biome is a data pack entry on this version, written for you under `worldgen/biome/`, and the terrain under it is the noise settings' rather than the biome's, which is why there is no `baseHeight` or `heightVariation`: the shape of the land comes from where the climate places the biome, as it does for the game's own. A 1.12.2 `id` is read and ignored.

### Climate

*biomes*

| Key           | Required | Value         | Default | What it does                                                                                                                                                                                          |
| ------------- | -------- | ------------- | ------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `temperature` | no       | float         | `0.5`   | Below 0.15 snows, above 1.0 is desert-hot                                                                                                                                                             |
| `rainfall`    | no       | float, 0 to 1 | `0.5`   | How wet it is                                                                                                                                                                                         |
| `rain`        | no       | boolean       | `true`  | Whether weather happens at all. `true`: it does. `false`: it does not                                                                                                                                 |
| `snow`        | no       | boolean       | `false` | Whether rain falls as snow. `true`: snow only falls where the temperature is below 0.15, and this does not change the temperature, so a warmer biome still rains. `false`: rain stays rain everywhere |

### Ground and colors

*biomes*

| Key            | Required | Value               | Default          | What it does                                                                                                                     |
| -------------- | -------- | ------------------- | ---------------- | -------------------------------------------------------------------------------------------------------------------------------- |
| `topBlock`     | no       | block name          | grass            | The surface block                                                                                                                |
| `fillerBlock`  | no       | block name          | dirt             | Just below the surface                                                                                                           |
| `stoneBlock`   | no       | block name          | stone            | The bulk of the ground                                                                                                           |
| `skyStone`     | no       | block name          | the world's      | The block of the sky land in this biome, in place of the world's `skyStone`. Only used when the world's `skyStone` names a block |
| `skyIslands`   | no       | number, -1.0 to 1.0 | the world's      | How readily the sky land in this biome gathers into islands, in place of the world's `skyIslands`                                |
| `skyThickness` | no       | number, 0.0 to 8.0  | the world's      | How solid the sky islands in this biome are, in place of the world's `skyThickness`                                              |
| `waterColor`   | no       | hex color           | `FFFFFF`         | Water tint                                                                                                                       |
| `grassColor`   | no       | hex color           | from the climate | Grass tint, in place of the color temperature and rainfall would give                                                            |
| `foliageColor` | no       | hex color           | from the climate | Leaf tint, the same way                                                                                                          |
| `snowColor`    | no       | hex color           | the dimension's  | Tint of snow on the ground, over the dimension's `snowColor`                                                                     |

### Decoration and spawns

*biomes*

| Key                 | Required | Value                                                                                        | Default          | What it does                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| ------------------- | -------- | -------------------------------------------------------------------------------------------- | ---------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `decoration`        | no       | object                                                                                       | the base biome's | Per-chunk counts, changing what the base biome already places. The names it reads are `trees`, `flowers`, `grass`, `deadbush`, `mushrooms`, `bigmushrooms`, `reeds`, `cacti`, `sand`, `gravel`, `clay` and `waterlily`, plus the switches `falls` (lakes and springs), `pumpkins`, `desertwells`, `ice` (ice spikes and ice patches), `fossils` and `rocks` (forest rocks), where any value above zero keeps the base biome's own rate and zero or below takes the feature away, and `extratreechance`, a percentage chance of one tree more, where `0` also takes away the extra tree the base biome rolls for. A count on a kind the base biome does not place adds nothing; write a worldgen entry for that. Any other name is logged and ignored |
| `spawns`            | no       | list of objects                                                                              | vanilla list     | See below                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `keepDefaultSpawns` | no       | boolean                                                                                      | `false`          | `true`: keep vanilla's list alongside yours. `false`: only your list is used                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `spawnChance`       | no       | float, below 1                                                                               | `0.1`            | How likely another herd is placed as the land is first made. The game keeps rolling for as long as it succeeds, so 1 never stops and fills the world until it runs out of room. Anything at or above 0.99 is refused and 0.99 used                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `spawnRates`        | no       | object of `surfaceDay`, `surfaceNight`, `undergroundDay`, `undergroundNight` to a multiplier | none             | How often hostile mobs spawn here, in place of the global settings. See below                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |

A spawn entry takes `entity` (required), `type` (`creature`, one of `monster`, `creature`, `ambient` or `water`, the underscores in a name such as `water_creature` optional), `weight` (`10`), `min` (`1`) and `max` (`min`).

`spawnRates` is about hostile mobs only, and nothing else. It takes four keys and no others: `surfaceDay` and `surfaceNight` for where the sky can be seen, `undergroundDay` and `undergroundNight` for where it cannot. Each is a multiplier on how often a hostile mob is allowed to appear, `1` is the ordinary rate, `0` stops them entirely, below 1 turns some attempts down, and above 1 lets through attempts the game would otherwise have refused, so `2` is twice as many. A key left out means the biome does not decide, and the global setting for that time and place is used instead. Anything else written here is not a key and is ignored, so a rate named after a creature type does nothing at all.

### Editing an existing biome

*biomes*

A biome file named for a biome that already exists, such as `minecraft/biomes/plains.json` for `minecraft:plains`, does not define a new biome. It changes the one that exists. Any existing biome can be edited, another mod's included. A file named for a biome of `minecraft` or of a loaded mod that does not exist is logged and ignored.

```json
{
  "spawns": [
    { "entity": "minecraft:ghast", "type": "monster", "weight": 5, "min": 1, "max": 2 }
  ],
  "decoration": { "trees": 0 }
}
```

| Key          | Required | Value           | Default   | What it does                                                                                                                                                                                                                      |
| ------------ | -------- | --------------- | --------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `spawns`     | no       | list of objects | none      | Entries added to the biome's spawn lists. What the biome already spawns stays, and `keepDefaultSpawns` has no effect here. An entry lands in its entity's own category, whatever `type` says                                      |
| `decoration` | no       | object          | as it was | Only `trees` applies, and only as `0`, which removes the biome's tree features. Every other count has no form on this line and is logged and ignored. `pumpkins`, `desertwells`, `ice`, `fossils` and `rocks` are for a new biome |

Every other key is for a new biome and is logged and ignored here.

### Where it generates

*biomes*

| Key           | Required | Value                                    | Default | What it does                                                                                                                                       |
| ------------- | -------- | ---------------------------------------- | ------- | -------------------------------------------------------------------------------------------------------------------------------------------------- |
| `placement`   | no       | object                                   | none    | Where it generates. See below                                                                                                                      |
| `villageType` | no       | `oak`, `sandstone`, `acacia` or `spruce` | none    | What a village standing here is built from: the plains, desert, savanna or taiga village. Empty builds the plains one, as it would without the key |

| Key           | Required | Value                                       | Default | What it does                                                                                                                                                                                                                                                                            |
| ------------- | -------- | ------------------------------------------- | ------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `climate`     | no       | `icy`, `cool`, `medium`, `warm` or `desert` | none    | Which climate band it joins, the same five the overworld's own biomes are dealt out by. Left out, left at a `weight` of 0 or naming a climate not listed here, the biome is registered but never placed unless a template's `roles`, a dimension's `biome` or a height band asks for it |
| `weight`      | no       | int                                         | `10`    | How often it is chosen against its neighbors in that band                                                                                                                                                                                                                               |
| `villages`    | no       | boolean                                     | `false` | `true`: villages may generate. `false`: they do not                                                                                                                                                                                                                                     |
| `strongholds` | no       | boolean                                     | `false` | `true`: strongholds may generate. `false`: they do not                                                                                                                                                                                                                                  |
| `playerSpawn` | no       | boolean                                     | `false` | `true`: the world spawn may be placed here. `false`: it may not                                                                                                                                                                                                                         |

### Height bands

*biomes*

| Key         | Required | Value               | Default     | What it does                                                                                                                                                                                                                 |
| ----------- | -------- | ------------------- | ----------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `minHeight` | no       | int                 | none        | Lowest y this biome takes over as a 3D biome. Setting either height turns the biome into a band: the column keeps its own biome outside it, and inside it every 4 by 4 by 4 cell of the world reports this one               |
| `maxHeight` | no       | int                 | none        | Highest y of that band                                                                                                                                                                                                       |
| `replaces`  | no       | list of biome names | every biome | Restricts the band to columns whose own biome is named here, so an alpine band can sit over mountains and nothing else. The column's own biome is the one at its surface. Without `minHeight` or `maxHeight` it does nothing |

### Craters

*biomes*

```json
{
  "craters": { "chance": 0.1, "minRadius": 8, "maxRadius": 16, "depth": 6 }
}
```

A `craters` object presses round bowls into the ground wherever this biome is, the way the Moon is cratered. Without it the biome has none. Craters are part of the land as it is first made, placed from the world seed, and land that already exists keeps what it had. A crater is whole or absent, never cut off at a chunk border: whether one near a village forms is settled the first time any of its chunks is made and kept in the save, so every later chunk of it agrees, after a restart too. They work in every dimension the biome appears in, an overworld, nether, End or flat one, a pack's own dimensions and the vanilla ones alike, and need no other mod.

The biome at a crater's middle decides whether it forms and how big it is, so a crater near the biome's edge reaches a little way into the biome beside it. The bowl is dug from the ground's surface down, deepest in the middle and rising steeply to the rim, and the land's own surface pass then runs over the floor, so the floor gets the grass, sand or stone the biome lays there. A flat dimension lays none, so there the floor is the layer beneath. Under water or lava the bowl fills with that liquid. A crater never digs through a column's last solid block.

A crater never forms within 12 blocks of a village, its buildings, city streets, plots and railway links included, the links it has still to lay as well, or of a [structure map](07-generating-the-world.md#structure-maps), so they stand on the ground they were planned for.

| Key         | Required | Value             | Default | What it does                                                                              |
| ----------- | -------- | ----------------- | ------- | ----------------------------------------------------------------------------------------- |
| `chance`    | no       | float, `0` to `1` | `0.1`   | How likely each chunk is to hold a crater's middle. `0` turns craters off                 |
| `minRadius` | no       | int, `2` to `64`  | `8`     | The smallest crater radius, in blocks                                                     |
| `maxRadius` | no       | int, `2` to `64`  | `16`    | The largest, never below `minRadius`. Each crater picks its radius evenly between the two |
| `depth`     | no       | int, `1` to `32`  | `6`     | How many blocks deep the middle of the bowl is. Toward the rim it grows shallower         |

### Temperature by height

*biomes*

**Temperature by height.** A biome cools as it rises, which is what puts snow on mountain tops and stops rain above a line. Three `terrain` keys move that curve, which matters on a dimension whose ground sits far above or below the height the game assumes. Left unset, the game's own curve stays, so a pack that leaves them alone changes nothing.

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "biomeTemperatureCenterY": 80,
    "biomeTemperatureHeightFactor": -0.00125,
    "biomeTemperatureScaleMaxY": 320
  }
}
```

| Key                            | Value | Default    | What it does                                                                                                                                                         |
| ------------------------------ | ----- | ---------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `biomeTemperatureCenterY`      | int   | `80`       | The height the curve is measured from. At or below it a biome reports its own `temperature` untouched                                                                |
| `biomeTemperatureHeightFactor` | float | `-0.00125` | How much the temperature moves per block above that height, the game's own 0.05 across 40 blocks. Negative cools with altitude, positive warms                       |
| `biomeTemperatureScaleMaxY`    | int   | none       | The height the curve stops at, so a world taller than the game's own does not keep cooling all the way to its ceiling. Unset, the curve runs to the top of the world |

## Dimensions

*the world*

`<namespace>/dimensions/*.json`

The file's path is the dimension's id, so `mypack/dimensions/verdant.json` is `mypack:verdant`, which is what a portal, a gate, a game rule file and `/execute in` all name. There is no numeric id on this version, and a 1.12.2 `id` or `suffix` is read and ignored.

Every key, shown at once. A real file writes only the ones it needs.

```json
{
  "requires": ["mypack"],
  "terrain": {
    "type": "overworld",
    "minHeight": -64,
    "maxHeight": 320,
    "generatorOptions": { "seaLevel": 63, "useLavaOceans": false, "oceanFluid": "mypack:molten_ruby" },
    "structures": false
  },
  "biomes": {
    "source": "single",
    "biome": "mypack:ruby_forest",
    "biomeList": ["minecraft:plains", { "biome": "minecraft:forest", "weight": 20 }, "mypack:ruby_forest"]
  },
  "sky": {
    "hasSkyLight": true,
    "surfaceWorld": true,
    "respawn": true,
    "respawnDimension": "minecraft:overworld",
    "spawning": true,
    "nether": false,
    "beds": true,
    "waterVaporizes": false,
    "cloudHeight": 160,
    "cloudColor": "5B3E6A",
    "cloudSpeed": 2.0,
    "cloudLayers": [
      { "height": 140, "speed": 1.0, "color": "#FFFFFF" },
      { "height": 220, "speed": -3.0, "color": "#C0A0FF" }
    ],
    "groundLevel": 63,
    "movementFactor": 4.0,
    "fogColor": "20102A",
    "fogDensity": 0.4,
    "fogGroundWeight": 0.6,
    "showFog": false,
    "skyColor": "3B1E4A",
    "fixedTime": 18000,
    "sunriseColors": true,
    "ambientLight": 0.1,
    "lightSkyColor": "#FFD8A0",
    "lightBlockColor": "#A0C0FF",
    "skyFactor": 0.7,
    "starBrightness": 0.8,
    "sunBrightness": 0.5,
    "moonBrightness": 0.3,
    "heat": { "strength": 0.1, "minTemperature": 1.5, "dayOnly": true, "mode": "world", "startDistance": 32 },
    "renderSky": true,
    "renderClouds": true,
    "renderWeather": true,
    "sun": { "texture": "mypack:textures/environment/red_sun.png", "size": 18 },
    "moon": { "texture": "mypack:textures/environment/pink_moon_phases.png", "size": 20 },
    "bodies": [
      { "texture": "mypack:textures/environment/twin_moon.png", "size": 12, "angle": 150, "tilt": 20 },
      { "texture": "mypack:textures/environment/home.png", "size": 6, "angle": 20, "tilt": 40, "followsTime": false }
    ],
    "stars": { "count": 6000, "size": 0.12 }
  },
  "physics": { "gravity": 0.4, "fallDamage": 0.5, "arrowGravity": 0.3 },
  "darkDamage": { "damage": 2.0, "interval": 100, "brightness": 0.05 },
  "time": { "dayLength": 36000 },
  "weather": {
    "precipitation": true,
    "lightning": true,
    "snow": false,
    "freeze": false,
    "alwaysRain": false,
    "cycle": { "rainTicks": [1000, 4600], "clearTicks": [1000, 3000], "maxStrength": 0.6, "thunderTicks": [3600, 15600], "calmTicks": [12000, 60000], "thunderStrength": 1.0 },
    "rain": { "particle": "minecraft:rain", "sound": "minecraft:weather.rain", "volume": 0.2, "interval": 3, "color": "#88AAFF", "colorMode": "solid", "snowColor": "#FFFFFF", "angle": 30, "heading": 90, "splashUpward": true },
    "wind": { "gust": 15, "every": [200, 600], "swing": 30 }
  },
  "ambience": { "music": "mypack:music.ruby", "musicDelay": [1200, 3600], "loopSound": "mypack:ambient.ruby_wind", "ambientSound": "minecraft:ambient.cave", "soundChance": 0.0111, "particle": "minecraft:dust", "particleChance": 0.00625, "particleColor": "#FF4060" },
  "gameRules": { "doMobSpawning": "false" },
  "portal": { "frames": ["mypack:standing_gate"], "ignitedBy": "minecraft:flint_and_steel" }
}
```

### Top level

*dimensions*

| Key          | Required | Value                              | Default | What it does                                                                                                 |
| ------------ | -------- | ---------------------------------- | ------- | ------------------------------------------------------------------------------------------------------------ |
| `inherits`   | no       | file name                          | none    | Start from another dimension file, then override what differs                                                |
| `gameRules`  | no       | object                             | none    | Rules that apply only here                                                                                   |
| `portal`     | no       | object                             | none    | A frame that opens this dimension. See [Opening a dimension with a frame](#opening-a-dimension-with-a-frame) |
| `darkDamage` | no       | object                             | none    | Hurts a player standing in the dark here. See [Darkness damage](#darkness-damage)                            |
| `skyEvents`  | no       | array of objects                   | none    | Falling stars and meteors. See [Sky events](#sky-events)                                                     |
| `requires`   | no       | list of mod ids or pack namespaces | none    | The file is skipped unless all are present                                                                   |

A dimension is a data pack entry on this version: the dimension type and the noise settings are written for you under the pack's namespace, so a vanilla client is told about it as it joins and travels there like any other. The dimension keeps its own save folder under the world, named after its id, and is loaded while somebody is in it, or while a `forceload` holds a chunk.

### Existing dimensions

*dimensions*

```json
{
  "sky": { "moon": { "texture": "mypack:textures/environment/pink_moon_phases.png" } },
  "weather": { "alwaysRain": true }
}
```

A file at `minecraft/dimensions/overworld.json`, `the_nether.json` or `the_end.json`, or at the id of a dimension another mod or datapack adds, such as `othermod/dimensions/caverns.json`, changes that dimension instead of adding one. Every key the file writes applies there, and every key it leaves out keeps the dimension's own behavior, so its level data and chunks stay as they are and an existing save keeps loading.

`terrain.type` swaps the generator, so chunks generated from then on come from it, and `generatorOptions`, `structures` and the `biomes` block apply along with it; without `terrain.type` those keys are left out and the log says so, since a dimension's biomes belong to its generator on this version. Keys the dimension type holds, such as `hasSkyLight` or `ambientLight`, are written into the dimension's own type. A modded dimension that uses one of the game's shared types, or writes its type inline, keeps its type as it is, and the log says so. The summary's `dimensions.existing` line lists every file applied this way.

A `sun` or `moon` that sets only a `texture` swaps the picture in the dimension's own sky, and the moon keeps its phases. Setting `bodies`, `stars`, `sun.size` or `moon.size` replaces the whole sky with [RDPL's own](#the-sky-renderer).

### The `terrain` block

*dimensions*

```json
{
  "terrain": {
    "type": "cave",
    "fillBlock": "minecraft:stone",
    "seaLevel": 32,
    "seaFluid": "minecraft:water",
    "structures": true
  },
  "biomes": { "source": "single", "biome": "mypack:deep_caves" },
  "sky": {
    "hasSkyLight": false,
    "surfaceWorld": false,
    "renderSky": false,
    "renderClouds": false,
    "renderWeather": false
  },
  "weather": { "precipitation": false }
}
```

| Key                | Required | Value                                                | Default           | What it does                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| ------------------ | -------- | ---------------------------------------------------- | ----------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `type`             | no       | `overworld`, `flat`, `void`, `nether`, `end`, `cave` | `overworld`       | Which of the game's generators builds it, with its noise settings copied and changed by the keys below                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `minHeight`        | no       | int, a multiple of 16                                | the type's own    | The dimension's floor. Lower than the type's own makes a deep world under the terrain, see [The deep world](#the-deep-world)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `maxHeight`        | no       | int, a multiple of 16                                | the type's own    | The block above its top                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `generatorOptions` | no       | object, text or a list                               | none              | For `overworld` and the others an object, or the text of one as 1.12.2 wrote it, of `seaLevel`, `useLavaOceans`, `oceanFluid` (any fluid id, such as `minecraft:lava` or a pack fluid like `mypack:molten_ruby`, whose block is the fill of oceans and rivers below sea level; it wins over `useLavaOceans`, and a fluid that is not loaded is logged and `useLavaOceans` decides instead), and `useCaves`, `useRavines`, `useDungeons`, `useLavaLakes`, `useStrongholds`, `useVillages`, `useMineShafts`, `useTemples`, `useMonuments` and `useMansions` set to false to leave those out of this dimension, and the terrain shape keys `coordinateScale`, `heightScale`, `upperLimitScale`, `lowerLimitScale`, `mainNoiseScaleX`, `mainNoiseScaleY`, `mainNoiseScaleZ`, `depthNoiseScaleX`, `depthNoiseScaleZ`, `depthNoiseScaleExponent`, `baseSize`, `stretchY`, `biomeDepthWeight`, `biomeDepthOffset`, `biomeScaleWeight` and `biomeScaleOffset`, which shape this dimension's land as the overworld's settings describe. The ore keys, `<ore>Size`, `<ore>Count`, `<ore>MinHeight` and `<ore>MaxHeight` for coal, iron, gold, redstone, diamond, dirt, gravel, granite, diorite and andesite and `lapisSize`, `lapisCount`, `lapisCenterHeight` and `lapisSpread`, and `dungeonChance`, `lavaLakeChance`, `waterLakeChance` and `useWaterLakes` place this dimension's ores, dungeons and lakes as the overworld's settings describe, in this dimension alone; `biomeSize` and `riverSize` are world-wide and read from the overworld's settings only. For `flat` the layers, bottom up, as `"minecraft:bedrock"`, `"59*minecraft:stone"`, `"3*minecraft:dirt"`, `"minecraft:grass_block"`, which is also the default ground, or the 1.12.2 superflat text, whose biome number sets the biome and whose `decoration`, `lava_lake` and structure names are read as the overworld's `generatorOptions` reads them |
| `structures`       | no       | boolean                                              | `true`            | Whether vanilla structures generate. `true`: they do. `false`: they do not                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `fillBlock`        | no       | block id                                             | `minecraft:stone` | For `cave`, the rock the world is made of. Vanilla ores only replace stone, so another block gets none                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `seaLevel`         | no       | int, 0 to 255                                        | `32`              | For `cave`, every open space below it is sea. `0` leaves no sea                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `seaFluid`         | no       | fluid id                                             | `minecraft:water` | For `cave`, the fluid the sea is made of                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `dungeonAttempts`  | no       | int, 0 or more                                       | `0`               | For `cave`, how many times per chunk a vanilla dungeon is tried. Most tries find no room and place nothing; the overworld tries `8`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |

`cave` builds a closed world 256 blocks tall: bedrock seals the floor and the roof, each one to five blocks thick at random, and everything between is `fillBlock`, opened by RDPL's own caverns and tunnels. `generatorOptions` does nothing for it, and on this line's modern versions neither do `minHeight` and `maxHeight`. With `structures` set to `true`, mineshafts run through the rock.

### The `biomes` block

*dimensions*

| Key         | Required      | Value                                                | Default            | What it does                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| ----------- | ------------- | ---------------------------------------------------- | ------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `source`    | no            | `inherit`, `single`, `list`                          | `inherit`          | `inherit` uses the overworld's own biome map whatever the terrain type, so a `nether` or `end` dimension gets the overworld's biomes on its own ground; `single` uses one biome everywhere, `list` spreads the biomes of `biomeList` across the dimension on every terrain type, `flat`, `nether` and `end` included. Otherwise a `flat` dimension holds one biome, the `single` one or its superflat text's                                                       |
| `biome`     | when `single` | biome name                                           | `minecraft:plains` | Which biome that is                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `biomeList` | when `list`   | list of biome names or `{"biome", "weight"}` objects | none               | The only biomes `list` uses. Each region is about 256 blocks across with rounded, irregular borders, and takes one of the listed biomes at random from the world seed in proportion to its `weight` (10 for a plain name, as for a biome definition), so equal weights make every biome about as common as the next; any one can border any other. A name that is no registered biome is logged and left out; with none left the dimension uses `minecraft:plains` |

### The `sky` block

*dimensions*

| Key                | Required | Value                 | Default | What it does                                                                                                                                                                                                                                         |
| ------------------ | -------- | --------------------- | ------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `hasSkyLight`      | no       | boolean               | `true`  | Whether daylight reaches it. `true`: it does. `false`: it does not                                                                                                                                                                                   |
| `surfaceWorld`     | no       | boolean               | `true`  | Whether maps and compasses behave as in the overworld. `true`: they do. `false`: they do not                                                                                                                                                         |
| `respawn`          | no       | boolean               | `true`  | Whether players respawn here. `true`: they do. `false`: they do not                                                                                                                                                                                  |
| `respawnDimension` | no       | dimension id          | none    | Where they respawn instead                                                                                                                                                                                                                           |
| `spawning`         | no       | boolean               | `true`  | Whether mobs spawn. `true`: they do. `false` stops every spawn, spawners included, whatever the `spawning` group says                                                                                                                                |
| `nether`           | no       | boolean               | `false` | `true`: treated as the nether for portals and ceilings. `false`: it is not                                                                                                                                                                           |
| `beds`             | no       | boolean               | `true`  | `true`: beds work as normal. `false`: beds explode                                                                                                                                                                                                   |
| `waterVaporizes`   | no       | boolean               | `false` | `true`: placed water vaporizes: buckets and dispensers make steam instead of water, broken or melted ice leaves nothing, and lava flows as in the Nether. Water already in the world or made by the terrain stays. `false`: placed water stays water |
| `cloudHeight`      | no       | int                   | `128`   | Where clouds sit. A `cloudHeight` setting naming this dimension, or a bare one, wins over it                                                                                                                                                         |
| `cloudColor`       | no       | hex color             | none    | Cloud tint                                                                                                                                                                                                                                           |
| `cloudSpeed`       | no       | float                 | `1.0`   | How fast clouds drift. `0` holds them still, a negative value reverses them                                                                                                                                                                          |
| `cloudLayers`      | no       | list of objects       | none    | Several cloud layers. See [Fog, light, clouds and heat](#fog-light-clouds-and-heat)                                                                                                                                                                  |
| `groundLevel`      | no       | int                   | `63`    | Sea level, used for the horizon, for spawn searches and for where a gate arrival or a fall over the void lands                                                                                                                                       |
| `movementFactor`   | no       | float                 | `1.0`   | Distance ratio to the overworld. The nether uses 8                                                                                                                                                                                                   |
| `fogColor`         | no       | hex color or `sample` | none    | Fog tint at noon. It darkens at night as vanilla fog does. `sample` blends the sky with the ground around the player                                                                                                                                 |
| `showFog`          | no       | boolean               | `false` | `true`: thick fog, as in the nether. `false`: no thick fog                                                                                                                                                                                           |
| `fogDensity`       | no       | float, 0 to 1         | `0.0`   | How thick the fog is. `0` keeps the vanilla distance, `1` closes it in to 8 blocks                                                                                                                                                                   |
| `fogGroundWeight`  | no       | float, 0 to 1         | `0.5`   | With `fogColor: sample`, how much the ground counts against the sky                                                                                                                                                                                  |
| `skyColor`         | no       | hex color             | none    | Sky tint at noon. It darkens at night and grays in rain and thunder as the vanilla sky does                                                                                                                                                          |
| `fixedTime`        | no       | int, ticks            | none    | Locks the time of day                                                                                                                                                                                                                                |
| `sunriseColors`    | no       | boolean               | `true`  | Whether sunrise and sunset are tinted. `true`: they are. `false`: they are not                                                                                                                                                                       |
| `ambientLight`     | no       | float, 0 to 1         | `0.0`   | Minimum light everywhere                                                                                                                                                                                                                             |
| `darkness`         | no       | object                | none    | Drops the light floors so unlit places go black. See [True darkness](#true-darkness)                                                                                                                                                                 |
| `nightVisionColor` | no       | hex color             | none    | While the player has Night Vision, the sky and fog take this color, fading out as the effect runs out. Drawn on the client only                                                                                                                      |
| `nightVisionFog`   | no       | boolean               | `true`  | `true`: `nightVisionColor` colors the fog as well as the sky. `false`: only the sky takes it, and the fog brightens under Night Vision the way it does in vanilla. Drawn on the client only                                                          |
| `lightSkyColor`    | no       | hex color             | none    | Tint of daylight on blocks and mobs                                                                                                                                                                                                                  |
| `lightBlockColor`  | no       | hex color             | none    | Tint of torchlight and other block light                                                                                                                                                                                                             |
| `skyFactor`        | no       | float, 0 to 1         | `1.0`   | How bright daylight looks. Drawn on the client only, so mob spawning does not change                                                                                                                                                                 |
| `starBrightness`   | no       | float, 0 to 1         | none    | How bright the stars are                                                                                                                                                                                                                             |
| `sunBrightness`    | no       | float, 0 to 1         | `1.0`   | How bright the sun is drawn                                                                                                                                                                                                                          |
| `moonBrightness`   | no       | float, 0 to 1         | `1.0`   | How bright the moon is drawn, and with `bodies` every body that does not set its own `brightness`                                                                                                                                                    |
| `heat`             | no       | object                | none    | A heat shimmer over the view. See [Fog, light, clouds and heat](#fog-light-clouds-and-heat)                                                                                                                                                          |
| `renderSky`        | no       | boolean               | `true`  | `true`: the sky, sun, moon and stars are drawn. `false`: nothing draws the sky, sun, moon or stars, leaving the fog color                                                                                                                            |
| `renderClouds`     | no       | boolean               | `true`  | `true`: clouds are drawn. `false`: no clouds are drawn                                                                                                                                                                                               |
| `renderWeather`    | no       | boolean               | `true`  | `true`: rain and snow are drawn. `false`: no rain or snow is drawn                                                                                                                                                                                   |
| `sun`              | no       | object                | none    | Your own sun. See [The sky renderer](#the-sky-renderer)                                                                                                                                                                                              |
| `bodies`           | no       | list of objects       | none    | Planets and moons hung in the sky. See [The sky renderer](#the-sky-renderer)                                                                                                                                                                         |
| `stars`            | no       | object                | none    | Your own star field. See [The sky renderer](#the-sky-renderer)                                                                                                                                                                                       |

### The sky renderer

*dimensions*

Setting any of `sun`, `moon`, `bodies` or `stars` swaps the vanilla sky for RDPL's own, which draws the same dome, sunrise glow and void as vanilla but takes the sun, the other bodies and the stars from the pack. It is drawn on the client only, and a dedicated server never loads it. `renderSky: false` still wins and draws nothing, and `renderClouds: false` is how a sky without clouds is made.

Without `bodies` the vanilla moon and its phases stay. With `bodies`, the list is everything besides the sun, so an empty list is a sky with no moon.

```json
{
  "sky": {
    "sun": { "color": "#FFB070", "auraColor": "#FF7A30" }
  }
}
```

`sun.color` tints the sun and `sun.auraColor` lays a soft glow around it, a sun haze. Both fade with rain and `sunBrightness` as the sun does. They work in the vanilla sky of an [existing dimension](#existing-dimensions) as well as in RDPL's own, and a [time window](#the-time-block) can change them for part of the day. A body that is meant as a star takes the same glow and lines as the sun.

```json
{
  "sky": {
    "sun": { "tilt": 10, "roll": 20, "spin": 6, "flip": "horizontal" },
    "bodies": [
      { "texture": "mypack:textures/sky/planet.png", "angle": 60, "tilt": 20, "roll": 30, "spin": -12, "flip": "vertical" },
      { "texture": "mypack:textures/sky/station.png", "angle": 120, "tilt": -10, "gate": "research_mars" }
    ]
  }
}
```

`tilt`, `roll` and `spin` turn the sun, the moon and the bodies. `tilt` offsets the sun or the moon from its path as `bodies[].tilt` does a body. `roll` turns the picture about its own center and `spin` keeps turning it, so the picture rides along its path at that angle. `spin` counts game ticks, 20 to a second, so sleeping and `/time` do not make it jump. Stars stay hidden behind a turned picture. The moon keys are left out when `bodies` is given.

A body or the sun can wait for research. Give it `gate`, the name of a [gate](#gates), and it stays out of a player's sky until that gate is open for them. The gate needs no `dimension`. A list an environment gives replaces the dimension's list, gates and all.

| Key                    | Required | Value                            | Default          | What it does                                                                                                                                                                                                                                                                    |
| ---------------------- | -------- | -------------------------------- | ---------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `sun.texture`          | no       | texture path                     | the vanilla sun  | The sun's picture                                                                                                                                                                                                                                                               |
| `sun.size`             | no       | float                            | `30`             | Half the sun's width at a distance of 100. `0` hides it                                                                                                                                                                                                                         |
| `sun.color`            | no       | hex color                        | white            | Tint of the sun                                                                                                                                                                                                                                                                 |
| `sun.gate`             | no       | gate name                        | none             | Hides the sun from each player until this gate is open for them. A name no gate has shows the sun and logs an error                                                                                                                                                             |
| `sun.auraColor`        | no       | hex color                        | none             | Color of the glow around the sun. Without it there is no glow                                                                                                                                                                                                                   |
| `sun.auraSize`         | no       | float                            | `1.5`            | Radius of the glow as a multiple of the sun's half width, so `8` makes it eight times as wide as the sun. `0` hides the glow                                                                                                                                                    |
| `sun.auraHorizon`      | no       | float, degrees                   | `0`              | `0` keeps the glow at full strength all day. Above `0` the glow fades with the sun's height: full at the horizon, gone this many degrees above it                                                                                                                               |
| `sun.lineCount`        | no       | int, 0 to 64                     | `0`              | Number of thin lines radiating from the sun, evenly spaced from the midpoints of its edges. `8` gives one from each corner and each edge midpoint. `0` draws none                                                                                                               |
| `sun.lineStart`        | no       | float, 0 to 1000                 | `0.25`           | Where the lines begin, as a multiple of `sun.size`, measured to the edge of the square. `0.25` is the visible edge of the vanilla sun texture, `1` the full edge of the texture's quad                                                                                          |
| `sun.lineLength`       | no       | float, 0 to 1000                 | `3`              | How far each line reaches beyond its start, as a multiple of `sun.size`. The line fades to nothing at its end. Lines follow the sun's tilt and spin and fade with rain, but do not fade at the horizon, so long lines can rise above the horizon while the sun is just below it |
| `sun.lineWidth`        | no       | float, 0 to 10                   | `0.02`           | Full line width as a fraction of `sun.size`                                                                                                                                                                                                                                     |
| `sun.lineColor`        | no       | hex color                        | `#40C0C0C0`      | Color of the lines. 8 digits are ARGB, 6 digits mean fully opaque. The alpha sets the strength at the line's start                                                                                                                                                              |
| `sun.tilt`             | no       | float, degrees                   | `0`              | How far the sun sits off its path, north or south, as `bodies[].tilt` does for a body                                                                                                                                                                                           |
| `sun.roll`             | no       | float, degrees                   | `0`              | Turns the sun's picture about its own center, clockwise                                                                                                                                                                                                                         |
| `sun.spin`             | no       | float, degrees per second        | `0`              | Keeps turning the picture, added to `roll`. Negative turns it the other way                                                                                                                                                                                                     |
| `sun.flip`             | no       | `horizontal`, `vertical`, `both` | none             | Mirrors the picture left to right, top to bottom or both. Case does not matter. An unknown value is logged and leaves it unflipped                                                                                                                                              |
| `moon.texture`         | no       | texture path                     | vanilla's moon   | A sheet of the moon's eight phases, four across and two down. Without it the vanilla moon is drawn                                                                                                                                                                              |
| `moon.size`            | no       | float                            | `20`             | Half the moon's width at a distance of 100. `0` hides it. Left out with `bodies`                                                                                                                                                                                                |
| `moon.tilt`            | no       | float, degrees                   | `0`              | How far the vanilla moon sits off its path, as `sun.tilt`. Left out with `bodies`                                                                                                                                                                                               |
| `moon.roll`            | no       | float, degrees                   | `0`              | Turns the moon's picture about its own center, clockwise. Left out with `bodies`                                                                                                                                                                                                |
| `moon.spin`            | no       | float, degrees per second        | `0`              | Keeps turning the moon's picture, as `sun.spin`. Left out with `bodies`                                                                                                                                                                                                         |
| `moon.flip`            | no       | `horizontal`, `vertical`, `both` | none             | Mirrors the picture left to right, top to bottom or both. Case does not matter. An unknown value is logged and leaves it unflipped. Left out with `bodies`                                                                                                                      |
| `bodies[].texture`     | yes      | texture path                     |                  | The body's picture                                                                                                                                                                                                                                                              |
| `bodies[].size`        | no       | float                            | `20`             | Half its width at a distance of 100. The vanilla moon is `20`                                                                                                                                                                                                                   |
| `bodies[].angle`       | no       | float, degrees                   | `180`            | How far along the sun's path it sits behind the sun. `180` is where the vanilla moon is. With `followsTime` `false` it is measured from straight overhead, so `0` is the zenith and `90` the horizon                                                                            |
| `bodies[].tilt`        | no       | float, degrees                   | `0`              | How far it sits off the sun's path, north or south                                                                                                                                                                                                                              |
| `bodies[].followsTime` | no       | boolean                          | `true`           | `true`: it wheels round with the sun. `false`: it hangs still in the sky instead of wheeling round with the sun                                                                                                                                                                 |
| `bodies[].gate`        | no       | gate name                        | none             | Hides the body from each player until this gate is open for them. A name no gate has shows the body and logs an error                                                                                                                                                           |
| `bodies[].roll`        | no       | float, degrees                   | `0`              | Turns its picture about its own center, clockwise. A ring from `body` stays as it is                                                                                                                                                                                            |
| `bodies[].spin`        | no       | float, degrees per second        | `0`              | Keeps turning the picture, added to `roll`. Negative turns it the other way                                                                                                                                                                                                     |
| `bodies[].flip`        | no       | `horizontal`, `vertical`, `both` | none             | Mirrors the picture left to right, top to bottom or both. Case does not matter. An unknown value is logged and leaves it unflipped                                                                                                                                              |
| `bodies[].brightness`  | no       | float, 0 to 1                    | `moonBrightness` | How bright this body is drawn, in place of `moonBrightness` rather than multiplied with it. Left out, the body takes `moonBrightness`                                                                                                                                           |
| `bodies[].auraColor`   | no       | hex color                        | none             | Color of a glow around the body, as [`sun.auraColor`](#the-sky-renderer). Without it there is no glow                                                                                                                                                                           |
| `bodies[].auraSize`    | no       | float                            | `1.5`            | Radius of the glow as a multiple of `bodies[].size`, as `sun.auraSize`. `0` hides it. No effect without `bodies[].auraColor`                                                                                                                                                    |
| `bodies[].auraHorizon` | no       | float, degrees                   | `0`              | When set, the glow fades with the body's height, as `sun.auraHorizon`. `0` keeps the glow constant                                                                                                                                                                              |
| `bodies[].lineCount`   | no       | int, 0 to 64                     | `0`              | Number of thin lines radiating from the body, as `sun.lineCount`. `0` draws none                                                                                                                                                                                                |
| `bodies[].lineStart`   | no       | float, 0 to 1000                 | `0.25`           | Where the lines begin, as a multiple of `bodies[].size`, as `sun.lineStart`                                                                                                                                                                                                     |
| `bodies[].lineLength`  | no       | float, 0 to 1000                 | `3`              | How far each line reaches beyond its start, as a multiple of `bodies[].size`, as `sun.lineLength`. The line fades to nothing at its end                                                                                                                                         |
| `bodies[].lineWidth`   | no       | float, 0 to 10                   | `0.02`           | Full line width as a fraction of `bodies[].size`, as `sun.lineWidth`                                                                                                                                                                                                            |
| `bodies[].lineColor`   | no       | hex color                        | `#40C0C0C0`      | Color of the lines, as `sun.lineColor`. 8 digits are ARGB, 6 digits mean fully opaque                                                                                                                                                                                           |
| `stars.count`          | no       | int                              | `1500`           | How many stars                                                                                                                                                                                                                                                                  |
| `stars.size`           | no       | float                            | `0.15`           | The smallest star; the largest is two thirds bigger again                                                                                                                                                                                                                       |

### Fog, light, clouds and heat

*dimensions*

These keys sit in the `sky` block beside the older ones, which keep working as before. They are all drawn on the client only, so a dedicated server ignores them and no save changes.

```json
{
  "sky": {
    "fogColor": "sample",
    "fogDensity": 0.4,
    "fogGroundWeight": 0.6,
    "lightSkyColor": "#FFD8A0",
    "lightBlockColor": "#A0C0FF",
    "skyFactor": 0.7,
    "cloudSpeed": 2.0,
    "cloudLayers": [
      { "height": 140, "speed": 1.0, "color": "#FFFFFF" },
      { "height": 220, "speed": -3.0, "color": "#C0A0FF" }
    ],
    "sunBrightness": 0.5,
    "moonBrightness": 0.3,
    "heat": { "strength": 0.1, "minTemperature": 1.5, "dayOnly": true, "mode": "world", "startDistance": 32 },
    "fogDimsSky": 0.8
  }
}
```

`fogColor: "sample"` reads the top blocks in a 33 by 33 block square around the player once a second, lights their map colors for the time of day and blends them with the sky color. The fog eases toward each new sample. `fogDensity` works with a sampled fog color, a set one or none. Under water, in lava and while blinded the vanilla fog stays.

`lightSkyColor` and `lightBlockColor` tint the light map, so every lit block and mob takes the tint. `skyFactor` scales how bright daylight looks, while the light level the server counts for spawning and crops stays the same.

Without `cloudLayers`, `cloudSpeed` changes the speed of the one vanilla layer at `cloudHeight`. With `cloudLayers`, each entry is a layer of its own, and `cloudHeight`, `cloudSpeed` and `cloudColor` fill in what an entry leaves out. `renderClouds: false` still draws none.

`sunBrightness` and `moonBrightness` fade the sun and the moon on top of the vanilla rain fade, in the vanilla sky and in your own from [The sky renderer](#the-sky-renderer).

`fogDimsSky` lets thick fog hide the sky. The sun, moon, bodies and stars of [your own sky](#the-sky-renderer), the [skybox and aurora](#skybox-aurora-and-rainbow) fade by `fogDimsSky` times the fog density in force, a [time window's](#the-time-block) included, and the skybox takes on the fog color as it fades. The rainbow does not fade with it.

`heat` lays a wavy shimmer over the view while the player stands in a biome at least as warm as `minTemperature`. A desert is 2.0 and plains are 0.8. The shimmer fades in and out over a few seconds and stays off under water. It needs shader support from the graphics card and stays off while another full-screen shader, such as a spectator view, is on.

`mode` decides where the shimmer lands. `screen` warps a fixed band across the lower part of the screen, wherever the player looks. `world` follows the land instead: terrain closer than `startDistance` blocks stays sharp, the shimmer builds toward the far edge of the render distance where the fog closes in, and the sky never shimmers, whether the player looks down, level or up.

| Key                    | Required | Value         | Default       | What it does                                                                                                  |
| ---------------------- | -------- | ------------- | ------------- | ------------------------------------------------------------------------------------------------------------- |
| `cloudLayers[].height` | no       | float         | `cloudHeight` | Where the layer sits                                                                                          |
| `cloudLayers[].speed`  | no       | float         | `cloudSpeed`  | How fast it drifts. `0` holds it still, a negative value reverses it                                          |
| `cloudLayers[].color`  | no       | hex color     | `cloudColor`  | Its tint                                                                                                      |
| `heat.strength`        | no       | float, 0 to 1 | `0.1`         | How strong the shimmer is                                                                                     |
| `heat.minTemperature`  | no       | float         | `1.5`         | The coolest biome temperature that shimmers                                                                   |
| `heat.dayOnly`         | no       | boolean       | `true`        | `true`: the shimmer fades with the daylight and is gone at night. `false`: it does not fade with the daylight |
| `heat.mode`            | no       | string        | `screen`      | Where the shimmer lands, `screen` or `world`                                                                  |
| `heat.startDistance`   | no       | float         | `32`          | In `world` mode, how many blocks away the shimmer begins                                                      |
| `fogDimsSky`           | no       | float, 0 to 1 | `0`           | How much the fog fades the sky. `0` leaves it alone                                                           |

### True darkness

*dimensions*

```json
{
  "id": 0,
  "sky": {
    "darkness": {
      "mode": "moon",
      "moonLight": [0.0, 0.025, 0.05, 0.075, 0.1],
      "grayNight": false,
      "gamma": 0.0
    }
  }
}
```

`darkness` removes the minimum light the game adds everywhere, so a cave or a room with no torch is black and only block light and skylight show. Leave it out and the dimension looks as it always has. It works in RDPL's own dimensions and, through a file for an [existing dimension](#existing-dimensions), in the overworld, the Nether, the End and other mods' dimensions; a dimension with no such file keeps its usual light. It is drawn on the client only, so the light level the server counts for spawning and crops stays the same.

`mode` decides what happens to night skylight. `full` takes night skylight down to nothing as well. `block` keeps vanilla's night skylight and drops only the floor under block light. `moon` sets night skylight by the moon: `moonLight` holds five values for 0, 25, 50, 75 and 100% of the moon showing, from `0` (black) to `1` (as bright as day), so at `0` the new moon is fully dark.

In the Nether, `darkness` also drops the Nether's own higher light floor, unless the file sets `ambientLight`, which then decides it. In the End it keeps the End's flat glow, which still lights everything a little; set `endGlow` to `false` to remove that too. Night vision still lights the dark.

In `block` and `moon` mode, `grayNight` draws skylit places in gray instead of the slight blue of a vanilla night, and in `block` mode it lifts them a little as well. In `full` mode the same gray shows while the player has night vision. `gamma` locks the brightness setting to that value while the player is in the dimension, and the Video Settings slider shows it and cannot be moved.

| Key                  | Required | Value                    | Default                          | What it does                                                               |
| -------------------- | -------- | ------------------------ | -------------------------------- | -------------------------------------------------------------------------- |
| `darkness.mode`      | no       | string                   | `full`                           | `full`, `block` or `moon`, as above                                        |
| `darkness.moonLight` | no       | list of 5 floats, 0 to 1 | `[0.0, 0.075, 0.15, 0.225, 0.3]` | In `moon` mode, night skylight at 0, 25, 50, 75 and 100% moon              |
| `darkness.grayNight` | no       | boolean                  | `false`                          | `true`: gray night skylight in `block` and `moon` mode. `false`: it is not |
| `darkness.endGlow`   | no       | boolean                  | `true`                           | `true`: in the End, keeps the flat glow. `false`: removes it               |
| `darkness.gamma`     | no       | float, 0 to 1            | none                             | Locks the brightness setting in this dimension                             |

### Snow, fluids, stars and lightning

*dimensions*

These keys sit in the `sky` block as well, and they too are drawn on the client only.

```json
{
  "sky": {
    "snowColor": "#C8E0FF",
    "waterFogColor": "#103040",
    "lavaFogColor": "#802000",
    "starColor": "#FFE0A0",
    "starTwinkle": 0.5,
    "lightningColor": "#A080FF",
    "grassTint": "#A0FF80",
    "foliageTint": "#E0A040",
    "birchTint": "#C0D060"
  }
}
```

`birchTint` multiplies the color of birch leaves on its own. Left out, birch leaves take `foliageTint` like all other leaves.

`grassTint` multiplies the color of grass, tall grass, ferns and sugar cane, and `foliageTint` the color of leaves and vines. The biome's own color still shows through, and both keys work inside an environment's `sky`, which is how a season changes the plants. Items in hand and in menus keep their colors.

`snowColor` tints snow layers and snow blocks on the ground. A biome's own `snowColor` wins over the dimension's, and the colors blend across biome borders the way grass does.

`waterFogColor` and `lavaFogColor` replace the fog color the camera sees under water or in lava. Night, depth and night vision still darken or brighten it as they do the vanilla color.

On this version `waterFogColor` overrides the `water_fog_color` each biome carries in its `effects`, everywhere in the dimension. Where it is not set, a vanilla biome JSON's `water_fog_color` works as usual.

`starColor` tints the stars, in the vanilla sky as in your own from [The sky renderer](#the-sky-renderer). `starTwinkle` sets them twinkling: the stars fall into eight groups that each dim and brighten at their own pace, and the value is how deep they dim, so at `1` a group fades out completely at its lowest point.

`lightningColor` tints lightning bolts.

| Key              | Required | Value                               | Default       | What it does                                                                                |
| ---------------- | -------- | ----------------------------------- | ------------- | ------------------------------------------------------------------------------------------- |
| `snowColor`      | no       | hex color                           | white         | Tint of snow layers and snow blocks                                                         |
| `waterFogColor`  | no       | hex color                           | the biome's   | Fog color under water                                                                       |
| `lavaFogColor`   | no       | hex color                           | `991A00`      | Fog color in lava                                                                           |
| `starColor`      | no       | hex color                           | white         | Star tint                                                                                   |
| `starTwinkle`    | no       | float, 0 to 1                       | `0.0`         | How deep the stars dim as they twinkle. `0` keeps them steady                               |
| `grassTint`      | no       | hex color                           | white         | Multiplies the color of grass, tall grass, ferns and sugar cane                             |
| `foliageTint`    | no       | hex color                           | white         | Multiplies the color of leaves and vines                                                    |
| `birchTint`      | no       | hex color                           | `foliageTint` | Multiplies the color of birch leaves                                                        |
| `tintMode`       | no       | `multiply`, `overlay` or `absolute` | `multiply`    | How the three plant tints meet the plant's own color: multiplied, overlaid, or replacing it |
| `lightningColor` | no       | hex color                           | `737380`      | Lightning bolt tint                                                                         |

### Skybox, aurora and rainbow

*dimensions*

These keys sit in the `sky` block as well, and they too are drawn on the client only.

```json
{
  "sky": {
    "skybox": {
      "flip": "both",
      "up": "mypack:textures/sky/up.png",
      "down": "mypack:textures/sky/down.png",
      "north": "mypack:textures/sky/north.png",
      "east": "mypack:textures/sky/east.png",
      "south": "mypack:textures/sky/south.png",
      "west": "mypack:textures/sky/west.png",
      "yaw": 90
    },
    "aurora": {
      "color": "#40FF90",
      "topColor": "#8040FF",
      "yaw": 90
    },
    "rainbow": true
  }
}
```

`skybox` paints your own images on the sky, behind the sunrise glow, the sun, the moon and the stars. Give all six faces of a cube as full texture paths, laid out as the cube unfolds: `up` meets the top edge of `north`, `down` its bottom edge, `west` sits to its left and `east` to its right, with `south` past `east`. Or give `panorama` alone instead, one 2:1 image wrapped around the whole sky: its left edge faces north and it runs clockwise through east, south and west, its top row is straight up and its bottom row straight down. A skybox with a face missing and no panorama is left out, with an error in the log.

`aurora` hangs glowing curtains low over the northern sky at night. They ripple slowly, fade in as the sun sets, and are gone by day and in rain. `color` is the color at their foot and `topColor` the one they fade into at the top.

`rainbow` shows a rainbow opposite the sun once rain stops in the daytime. It fades out over the two minutes after the rain ends, and a new shower clears it.

The skybox, the aurora and the rainbow can each wait for research, as a [body](#the-sky-renderer) can. Give it `gate`, the name of a [gate](#gates), and it shows only once that gate is open for the player. For the rainbow, write an object in place of `true`.

```json
{
  "sky": {
    "aurora": { "gate": "research_aurora" },
    "rainbow": { "gate": "research_rainbow" }
  }
}
```

No vanilla key gives a dimension its own sky images, an aurora or a rainbow, so these work the same on every version.

`skybox.yaw` turns the skybox clockwise as seen from above, `skybox.pitch` tips it about the east-west axis and `skybox.roll` about the north-south axis, and `skybox.spin` keeps it turning about its own pole, after pitch and roll, in degrees per second of game time; positive turns it clockwise as seen from above, the way yaw does. With `skybox.followsTime` set to `true`, it wheels through the day with the stars. `aurora.yaw` turns the curtains clockwise as seen from above. The rainbow, the sunrise glow and the stars do not turn.

```json
{
  "sky": {
    "skybox": { "panorama": "mypack:textures/sky/panorama.png" }
  }
}
```

| Key                  | Required | Value                            | Default  | What it does                                                                                                                                                            |
| -------------------- | -------- | -------------------------------- | -------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `skybox.<face>`      | no       | texture path                     | none     | One cube face: `up`, `down`, `north`, `east`, `south` or `west`. Give all six                                                                                           |
| `skybox.panorama`    | no       | texture path                     | none     | One image wrapped around the whole sky, used in place of the faces                                                                                                      |
| `skybox.yaw`         | no       | float, degrees                   | `0`      | Turns the skybox clockwise as seen from above                                                                                                                           |
| `skybox.pitch`       | no       | float, degrees                   | `0`      | Tips the skybox about the east-west axis                                                                                                                                |
| `skybox.roll`        | no       | float, degrees                   | `0`      | Tips the skybox about the north-south axis                                                                                                                              |
| `skybox.spin`        | no       | float, degrees per second        | `0`      | Keeps turning the skybox about its own pole, after pitch and roll, in degrees per second of game time; positive turns it clockwise as seen from above, the way yaw does |
| `skybox.flip`        | no       | `horizontal`, `vertical`, `both` | none     | Mirrors every face, or the panorama, left to right, top to bottom or both. Case does not matter. An unknown value is logged and leaves it unflipped                     |
| `skybox.followsTime` | no       | boolean                          | `false`  | `true`: the skybox wheels through the day with the stars. `false`: it does not                                                                                          |
| `aurora.color`       | no       | hex color                        | `40FF90` | Color at the foot of the curtains                                                                                                                                       |
| `aurora.topColor`    | no       | hex color                        | `8040FF` | Color at the top, where the curtains fade out                                                                                                                           |
| `aurora.yaw`         | no       | float, degrees                   | `0`      | Turns the curtains clockwise as seen from above. `0` is north                                                                                                           |
| `rainbow`            | no       | boolean or object                | `false`  | `true` or an object: show a rainbow after rain. `false`: no rainbow                                                                                                     |
| `skybox.gate`        | no       | gate name                        | none     | Hides the skybox from each player until this gate is open for them. A name no gate has shows it and logs an error                                                       |
| `aurora.gate`        | no       | gate name                        | none     | The same for the aurora                                                                                                                                                 |
| `rainbow.gate`       | no       | gate name                        | none     | The same for the rainbow                                                                                                                                                |

### The `physics` block

*dimensions*

| Key            | Required | Value          | Default           | What it does                                                            |
| -------------- | -------- | -------------- | ----------------- | ----------------------------------------------------------------------- |
| `gravity`      | no       | float, above 0 | `1.0`             | Fall acceleration here, as a multiplier of vanilla. `0.17` is moon-like |
| `fallDamage`   | no       | float, above 0 | `1.0`             | Fall damage here, as a multiplier                                       |
| `arrowGravity` | no       | float, above 0 | follows `gravity` | How fast arrows drop here, as a multiplier                              |

These are the same multipliers as the world template keys `worldGravity` and `worldFallDamage`, set on the dimension. A world template's `dimension=value` line for this dimension still wins; a bare world template value covers only dimensions that set nothing of their own.

### Darkness damage

*dimensions*

```json
{
  "darkDamage": { "damage": 2.0, "interval": 100, "brightness": 0.05 }
}
```

A player standing where the light is at or below `brightness` takes `damage` every `interval` ticks. Players in creative or spectator mode are left alone, and so is everyone when the Grue mod is installed. Grue then hunts in the dark instead; add the dimension's id to Grue's own dimension whitelist. `brightness` is the light the player stands in, from 0 to 1: with `ambientLight` at `0`, `0.05` means about light level 2 or lower. The damage ignores armor, and the server alone works it out, so players without the mod still take it.

| Key                      | Required | Value                         | Default | What it does                                                                                                                                           |
| ------------------------ | -------- | ----------------------------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `darkDamage.damage`      | no       | float, above 0                | `2.0`   | Health taken per hit. `2.0` is a heart                                                                                                                 |
| `darkDamage.interval`    | no       | int, ticks, 1 or more         | `100`   | Ticks between hits. `100` is 5 seconds                                                                                                                 |
| `darkDamage.brightness`  | no       | float, 0 to 1                 | `0.05`  | Hurts at this light or darker                                                                                                                          |
| `darkDamage.immunity`    | no       | potion name                   | none    | A player with this effect takes no darkness damage. Same as [exposure](05-creatures-and-hazards.md#exposures) `immunity`                               |
| `darkDamage.immuneItems` | no       | list of item names            | none    | A player wearing or holding any one of these (armor slots, both hands and the Curios slots) takes no darkness damage. A name may also be `#tag` or `*` |
| `darkDamage.immuneTeams` | no       | list of scoreboard team names | none    | Members of these teams take no darkness damage                                                                                                         |

### Sky events

*dimensions*

```json
{
  "skyEvents": [
    { "type": "star", "chance": 0.3, "per": "player_minute", "night": true, "item": "mypack:fallen_star",
      "height": [32, 64], "sound": "mypack:star_fall", "trail": "firework" },
    { "type": "meteor", "chance": { "day": 0.004, "night": 0.007 }, "graceDays": 10, "radius": 1000,
      "keepOff": { "chunks": 14, "ticks": 12000 }, "block": "minecraft:magma_block", "trail": "flame",
      "structures": [ { "template": "mypack:meteor_small", "weight": 3 }, { "template": "mypack:meteor_big", "weight": 1 } ],
      "explosion": 4.0, "summons": [ { "entity": "minecraft:zombie", "min": 1, "max": 3 } ],
      "message": "A meteor has struck the ground!", "sound": "mypack:meteor_impact", "locateAs": "meteor",
      "afterVisit": { "dimension": "mypack:ruby", "chance": { "day": 0.01, "night": 0.02 } } }
  ]
}
```

A star can carry light with `lightBlock`, as in `{ "type": "star", "item": "mypack:fallen_star", "lightBlock": "mypack:star_light" }`: about twice a second, while a dropped star of this event lies or falls in the dimension, that block is set in the air cell it is in, and it is cleared again once the star moves on or is picked up. Make `lightBlock` an invisible block with a `light` level and no collision (`opaque` and `fullCube` false, `lightOpacity` 0, small `bounds`). The cells the game has lit are remembered only while it runs, so after a restart a leftover light block stays until something removes it; give the block a `randomTick` (a block key) that turns it into `minecraft:air` (for example with `chance` `0.5`) so it clears itself. A meteor needs no such key, since its falling `block` can be a block with a `light` level.

`afterVisit` swaps the chance once any player has been in the named dimension, at any time since the world began: the dimension is a name or id as in `dimensions` lists, and its `chance` takes the same two forms as the event's own (a number, or `day` and `night`); left out, the event's own chance stays. Until then the event's own `chance` applies.

Each minute, every player has a `chance` of seeing a star fall: an item of the kind `item` appears 16 to 48 blocks away, `height` blocks above them, and drops to the ground with a trail of particles, where anyone can pick it up. Stars are ordinary dropped items and the trail is ordinary particles, so players without the mod see them too. The roll is made for each player in the dimension, only while the dimension (or its [environment](#environments)) lists the event. The falling star is a normal item, so it is saved with the world like any other drop; after a restart it still lies where it fell but shows no trail.

A meteor is a falling block that streaks down and strikes: it explodes, leaves a structure and can bring creatures with it. It lands within `radius` blocks of the player the roll was made for. If that spot is out of loaded land, the meteor waits and strikes the first time the spot is loaded, so meteors also land where nobody is; `locateAs` makes every meteor findable with `/rdplserver locate <name>`, waiting ones included. `keepOff` stops a second meteor from landing near a recent one. No meteors fall during the world's first `graceDays` days. A meteor in the air when the server stops, or when its area unloads, is saved with the world and carries on falling, with its trail, when the area is loaded again; what it does on impact is decided when it is rolled. Meteors are ordinary falling blocks, particles, explosions and chat text, so players without the mod see them too, as long as `block` is a vanilla block.

| Key                                 | Required | Value                                              | Default                 | What it does                                                                                                                   |
| ----------------------------------- | -------- | -------------------------------------------------- | ----------------------- | ------------------------------------------------------------------------------------------------------------------------------ |
| `skyEvents[].type`                  | yes      | `star`, `meteor`                                   | none                    | The kind of event. Entries of another type are ignored                                                                         |
| `skyEvents[].item`                  | yes      | item id                                            | none                    | The item that falls. Stars only                                                                                                |
| `skyEvents[].chance`                | no       | float, 0 to 1, or { "day": float, "night": float } | `0.3`                   | Chance per player each time. `1` is every time. The object form gives a chance by day and one by night                         |
| `skyEvents[].per`                   | no       | `player_minute`                                    | `player_minute`         | How often the chance is rolled: once a minute for each player                                                                  |
| `skyEvents[].night`                 | no       | boolean                                            | `false`                 | `true` lets the event happen only at night (a day chance of 0)                                                                 |
| `skyEvents[].height`                | no       | `[min, max]`, 1 to 256                             | `[32, 64]`              | Blocks above the player where a star appears, or above the ground where a meteor appears                                       |
| `skyEvents[].sound`                 | no       | sound id                                           | none                    | Sound played near the player when a star falls, or where a meteor strikes                                                      |
| `skyEvents[].trail`                 | no       | particle name                                      | none                    | Particle left along the fall, such as `firework`                                                                               |
| `skyEvents[].lightBlock`            | no       | block id                                           | none                    | Stars only. A block set in the air cell where a dropped star lies or falls, and cleared when it moves on or is gone, for light |
| `skyEvents[].afterVisit.dimension`  | no       | dimension name or id                               | none                    | Once any player has visited this dimension, `afterVisit.chance` replaces `chance`. Required when `afterVisit` is given         |
| `skyEvents[].afterVisit.chance`     | no       | float, 0 to 1, or { "day": float, "night": float } | the event's own         | The chance used after the visit. `night` set to `true` on the event still zeroes the day value                                 |
| `skyEvents[].graceDays`             | no       | whole number, 0 or more                            | `0`                     | Meteors only. Days at the start of the world when no meteor falls                                                              |
| `skyEvents[].radius`                | no       | whole number, 0 to 100000                          | `128`                   | Meteors only. Blocks from the player where the meteor may land                                                                 |
| `skyEvents[].block`                 | no       | block id                                           | `minecraft:magma_block` | Meteors only. The block that falls                                                                                             |
| `skyEvents[].keepOff.chunks`        | no       | whole number                                       | `0`                     | Meteors only. No other meteor lands within this many chunks of this one. `0` is off                                            |
| `skyEvents[].keepOff.ticks`         | no       | whole number                                       | `0`                     | Meteors only. How long `keepOff.chunks` holds, in ticks                                                                        |
| `skyEvents[].structures`            | no       | array of objects                                   | none                    | Meteors only. Structures left at the impact, one picked by weight, centered on the impact point                                |
| `skyEvents[].structures[].template` | yes      | structure template id                              | none                    | The structure                                                                                                                  |
| `skyEvents[].structures[].weight`   | no       | whole number, 1 or more                            | `1`                     | How likely it is picked                                                                                                        |
| `skyEvents[].explosion`             | no       | float, 0 to 16                                     | `0`                     | Meteors only. Strength of the explosion at the impact (TNT is 4). `0` is none                                                  |
| `skyEvents[].summons`               | no       | array of objects                                   | none                    | Meteors only. Creatures that appear at the impact                                                                              |
| `skyEvents[].summons[].entity`      | yes      | entity id                                          | none                    | The creature                                                                                                                   |
| `skyEvents[].summons[].min`         | no       | whole number, 0 to 64                              | `1`                     | Fewest that appear                                                                                                             |
| `skyEvents[].summons[].max`         | no       | whole number, 0 to 64                              | `min`                   | Most that appear                                                                                                               |
| `skyEvents[].message`               | no       | text                                               | none                    | Meteors only. Chat line sent to every player in the dimension at the impact                                                    |
| `skyEvents[].locateAs`              | no       | name                                               | none                    | Meteors only. Name `/rdplserver locate` finds the meteor under                                                                 |

### The `time` block

*dimensions*

```json
{
  "time": {
    "dayLength": 36000,
    "windows": [
      { "from": 13000, "to": 23000, "sky": { "fogDensity": 0.6, "fogColor": "#9AA4B0" } },
      { "from": 23000, "to": 2000, "sky": { "fogDensity": 0.35, "sun": { "color": "#FF9050", "auraColor": "#FF5020" } } },
      { "from": 2000, "to": 13000, "weather": { "precipitation": false } }
    ]
  }
}
```

`windows` changes a few `sky` and `weather` keys for part of each day: here fog at night, a lighter fog and a hazy red sun around dawn, and rain only at night. `from` and `to` are times of day on the usual 24000-tick scale, where 0 is sunrise, 6000 noon, 12000 sunset and 18000 midnight, and they stretch with `dayLength`, so 13000 is always just after sunset. A window whose `from` is larger than its `to` runs past midnight. Where windows overlap, the first one in the list counts. With `fixedTime` the time of day never moves, so a window either always applies or never does.

Fog and sun changes fade in and out over a second or two when a window begins and ends. Outside every window, the dimension's own keys apply.

| Key                               | Required | Value                 | Default         | What it does                                                                                                           |
| --------------------------------- | -------- | --------------------- | --------------- | ---------------------------------------------------------------------------------------------------------------------- |
| `dayLength`                       | no       | int, ticks            | `24000`         | How long one day and night lasts here. The moon phase still turns once every 24000 ticks                               |
| `windows[].from`                  | yes      | int, 0 to 24000       |                 | Time of day the window begins                                                                                          |
| `windows[].to`                    | yes      | int, 0 to 24000       |                 | Time of day it ends                                                                                                    |
| `windows[].sky.fogDensity`        | no       | float, 0 to 1         | the dimension's | [`fogDensity`](#the-sky-block) during the window                                                                       |
| `windows[].sky.fogColor`          | no       | hex color or `sample` | the dimension's | [`fogColor`](#the-sky-block) during the window                                                                         |
| `windows[].sky.sun.color`         | no       | hex color             | the dimension's | [`sun.color`](#the-sky-renderer) during the window                                                                     |
| `windows[].sky.sun.auraColor`     | no       | hex color             | the dimension's | [`sun.auraColor`](#the-sky-renderer) during the window                                                                 |
| `windows[].weather.precipitation` | no       | `false`               | the dimension's | `false`: rain and storms die away and hold off for the window                                                          |
| `windows[].weather.alwaysRain`    | no       | boolean               | the dimension's | `true`: [`alwaysRain`](#the-weather-block) during the window. `false`: it does not rain all the time during the window |

Any other key in a window is ignored with an error in the log, and so is `precipitation: true` or `alwaysRain: true` in a dimension whose `precipitation` is `false`.

### The `weather` block

*dimensions*

| Key                     | Required | Value                  | Default                  | What it does                                                                                                                                                                                                                     |
| ----------------------- | -------- | ---------------------- | ------------------------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `precipitation`         | no       | boolean                | `true`                   | `true`: it rains, snows and storms as normal. `false`: it never rains, snows or storms here                                                                                                                                      |
| `lightning`             | no       | boolean                | `true`                   | `true`: rain and storms come with lightning. `false`: rain and storms come without lightning                                                                                                                                     |
| `snow`                  | no       | boolean                | `true`                   | `true`: snow settles. `false`: snow never settles                                                                                                                                                                                |
| `freeze`                | no       | boolean                | `true`                   | `true`: water freezes over as normal. `false`: water never freezes over                                                                                                                                                          |
| `alwaysRain`            | no       | boolean                | `false`                  | `true`: it rains here all the time with no clear spells, ahead of any `cycle`. Left out when `precipitation` is `false`. `false`: it does not                                                                                    |
| `cycle.rainTicks`       | no       | int or `[min, max]`    | `[1000, 4600]`           | How long a shower lasts                                                                                                                                                                                                          |
| `cycle.clearTicks`      | no       | int or `[min, max]`    | `[1000, 3000]`           | How long the dry spell between showers lasts                                                                                                                                                                                     |
| `cycle.maxStrength`     | no       | float, above 0 up to 1 | `0.6`                    | The heaviest a shower gets. Each shower drifts between a quarter of this and all of it. During a thunderstorm the rain ignores this and builds to full strength                                                                  |
| `cycle.thunderTicks`    | no       | int or `[min, max]`    | none                     | How long a thunderstorm lasts. Without it the cycle never storms                                                                                                                                                                 |
| `cycle.calmTicks`       | no       | int or `[min, max]`    | `[12000, 180000]`        | How long the calm between storms lasts                                                                                                                                                                                           |
| `cycle.thunderStrength` | no       | float, above 0 up to 1 | `1`                      | How dark a storm gets. Lightning strikes only above `0.9`                                                                                                                                                                        |
| `rain.particle`         | no       | particle id            | `minecraft:rain`         | What splashes where rain lands                                                                                                                                                                                                   |
| `rain.sound`            | no       | sound name             | `minecraft:weather.rain` | The sound of the rain                                                                                                                                                                                                            |
| `rain.volume`           | no       | float                  | `0.2`                    | Its loudness, halved when the rain falls above you                                                                                                                                                                               |
| `rain.interval`         | no       | int                    | `3`                      | How rarely the sound plays; higher is sparser, `0` plays it every chance                                                                                                                                                         |
| `rain.color`            | no       | hex color              | `#FFFFFF`                | Tint of the falling rain                                                                                                                                                                                                         |
| `rain.snowColor`        | no       | hex color              | `#FFFFFF`                | Tint of the falling snow                                                                                                                                                                                                         |
| `rain.colorMode`        | no       | `multiply` or `solid`  | `multiply`               | How `rain.color` meets the rain texture: `multiply` tints the gray-blue streaks, so bright colors come out dark; `solid` draws the streaks in `rain.color`, keeping their shape and transparency; night light still darkens them |
| `rain.angle`            | no       | float, 0 to 180        | `0`                      | Degrees from straight down: `90` blows sideways, `180` rises straight up. It is drawn leaning at most 75 degrees                                                                                                                 |
| `rain.heading`          | no       | float, degrees         | `0`                      | Which way it blows: `0` south, `90` west, `180` north, `270` east                                                                                                                                                                |
| `rain.splashColor`      | no       | hex color              | untinted                 | Tint of the splashes where rain lands. Without it they are not tinted                                                                                                                                                            |
| `rain.splashUpward`     | no       | boolean                | `false`                  | `true`: rain that rises (`angle` over `90`) still splashes on the ground and plays its sound. `false`: rain that rises does not splash                                                                                           |
| `wind.gust`             | no       | float, 0 to 90         | `15`                     | Degrees a gust adds to `angle` at its peak, never past level                                                                                                                                                                     |
| `wind.every`            | no       | int or `[min, max]`    | `[200, 600]`             | Ticks from one gust to the next                                                                                                                                                                                                  |
| `wind.swing`            | no       | float, 0 to 180        | `30`                     | Degrees a gust swings `heading` to either side                                                                                                                                                                                   |

A `wind` block makes the rain gusty. Now and then a gust leans it up to `gust` degrees further and swings its heading up to `swing` degrees to one side, rising and dying away within four seconds; the gusts come `every` ticks apart. Rain and snow lean with it, and the dimension's ambient particles drift the way the rain leans, with or without gusts. A `wind` block without a `rain` block gives the rain its defaults.

Other dimensions share the overworld's rain. A `cycle` gives this one weather of its own: showers come and go on the timings above, whatever the overworld is doing. With `thunderTicks` it storms as well, on timings of its own; a storm that meets a shower brings the shower to full strength, darkens the sky and, with `lightning` set to `true`, brings lightning. `weatherCeiling` in a [world template](#world-templates) still caps how high rain reaches. A [time window](#the-time-block) with `precipitation: false` keeps rain to the rest of the day: a shower already falling dies away over a few seconds and the weather waits until the window ends, and one with `alwaysRain` makes it pour for its part of the day.

A `rain` block changes how rain and snow look and sound here, with or without a `cycle`; without one they look and sound as vanilla's.

### The `ambience` block

*dimensions*

| Key              | Required | Value               | Default          | What it does                                                                                                                                                                                          |
| ---------------- | -------- | ------------------- | ---------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `music`          | no       | sound name          | none             | Music played here in place of the usual tracks, in creative too. Arriving cuts the old track short                                                                                                    |
| `musicDelay`     | no       | int or `[min, max]` | `[12000, 24000]` | Ticks of quiet between two tracks                                                                                                                                                                     |
| `loopSound`      | no       | sound name          | none             | A sound that loops for as long as you are here, fading in as you arrive and out as you leave                                                                                                          |
| `ambientSound`   | no       | sound name          | none             | A sound played now and then, a biome's additions sound                                                                                                                                                |
| `soundChance`    | no       | 0.0 to 1.0          | `0.0111`         | The chance each tick that `ambientSound` plays                                                                                                                                                        |
| `particle`       | no       | particle id         | none             | A particle drifting in the air around you, such as `minecraft:ash`, `minecraft:white_ash`, `minecraft:crimson_spore` or `minecraft:dust`                                                              |
| `particleChance` | no       | 0.0 to 1.0          | `0.00625`        | Its density, counted the way modern biomes count it: each tick about 667 spots within 16 blocks and 667 more within 32 are tried, and each that is not a full block shows the particle at this chance |
| `particleColor`  | no       | hex color           | none             | The tint of a particle that takes one: `minecraft:dust` and `minecraft:entity_effect`                                                                                                                 |

An `ambience` block gives the dimension its own music, sounds and drifting particles. The keys feed the game's own biome effects (music, ambient loop, additions sound and ambient particle), so they play and look as a biome's do, and the Particles video setting thins them the same way. A key set here wins over every biome of the dimension; one left out leaves each biome its own, so a vanilla biome JSON with its effects works too.

### Environments

*dimensions*

```json
{
  "environments": {
    "storm": {
      "sky": { "skyColor": "#4A5260", "fogColor": "#5A6070", "fogDensity": 0.5, "cloudColor": "#3A3F48", "lightSkyColor": "#B0B8D0" },
      "ambience": { "loopSound": "minecraft:weather.rain" }
    },
    "aurora": {
      "sky": { "aurora": { "color": "#40FF90" }, "starBrightness": 1.0 }
    },
    "swarm": {
      "spawning": { "surfaceNightMonsterRate": 4.0, "undergroundNightMonsterRate": 4.0, "monsterCap": 210, "weights": { "minecraft:zombie": 10, "minecraft:creeper": 0 } }
    },
    "harvest": {
      "growth": {
        "crops": 2.0, "saplings": 2.0, "animals": 2.0, "breeding": 1.5,
        "byBlock": { "minecraft:wheat": 4.0, "minecraft:melon_stem": 0.0, "#minecraft:saplings": 0.5 },
        "tooltip": "here",
        "waiver": { "blocks": ["minecraft:glass", "#minecraft:impermeable"], "within": 6, "scale": 1.0, "kinds": ["crops", "saplings"], "clear": false },
        "water": { "within": 4, "fluids": ["minecraft:water"], "scale": 0.0, "farmland": true },
        "sneak": { "chance": 0.25, "radius": 3, "height": 1, "blocks": ["minecraft:wheat", "#minecraft:saplings"], "except": ["minecraft:carrots"], "mode": "bonemeal", "ticks": 1, "hunger": 1, "cooldown": 10, "most": 64, "particles": true, "sound": false, "gameModes": ["survival", "adventure"], "items": ["#minecraft:hoes"], "equipment": { "head": "minecraft:leather_helmet" }, "enchantment": "minecraft:unbreaking", "damage": 1, "grass": false, "toggle": true }
      }
    },
    "bloodmoon": {
      "layered": true,
      "fade": 100,
      "sky": { "skyColor": "#5A1010", "fogColor": "#401010" },
      "mobs": { "entities": ["#monster"], "health": 2.0, "damage": 1.5, "speed": 1.2, "effectPool": { "chance": 0.45, "effects": [{ "potion": "minecraft:speed", "weight": 3 }, { "potion": "minecraft:strength", "weight": 3 }, { "potion": "minecraft:invisibility" }] }, "equipment": { "head": { "item": "minecraft:iron_helmet", "dropChance": 0.0 }, "mainhand": { "item": "minecraft:iron_sword" } } }
    },
    "bounty": {
      "loot": { "minecraft:entities/cow": "mypack:entities/rich_cow", "minecraft:chests/simple_dungeon": "mypack:chests/bounty" },
      "trades": [
        { "profession": "minecraft:farmer", "career": "farmer", "level": 1, "buy": { "item": "minecraft:wheat", "min": 10 }, "sell": { "item": "minecraft:emerald" } }
      ]
    },
    "longnight": {
      "rules": { "dayLength": 48000, "weather": "thunder", "difficulty": "hard", "sleep": false, "weatherSpeed": 2.0, "localDifficulty": 3.0, "wakeAt": 1000 }
    },
    "deepwinter": {
      "rules": { "snow": { "place": "any", "freeze": "any", "whenDry": true } }
    },
    "thaw": {
      "rules": { "snow": { "melt": "always", "meltChance": 0.25, "meltBlocks": ["minecraft:snow", "minecraft:ice"] } }
    },
    "siege": {
      "raids": { "every": 72000, "start": "mypack:raid", "waves": 2.0, "points": 2.0 }
    },
    "desertheat": {
      "biomes": ["minecraft:desert"],
      "sky": { "skyColor": "#E0A050", "fogColor": "#D8B070" }
    }
  }
}
```

`environments` gives the dimension other looks to switch to while the game runs. Each one is a set of `sky` and `ambience` keys laid over the dimension's own: a key it leaves out keeps the dimension's value, an object such as `sun` or `aurora` merges with the dimension's, and a list such as `cloudLayers` or `bodies` replaces it. Setting `sun`, `moon`, `bodies` or `stars` brings in the [sky renderer](#the-sky-renderer), and `renderSky`, `renderClouds` and `renderWeather` turn the vanilla ones off and on again. An environment can also give [time `windows`](#the-time-block), which come ahead of the dimension's own where they overlap. It cannot change `dayLength` there: a `time.dayLength` in an environment is ignored with an error in the log, and `rules.dayLength` below is the key for that.

`/rdplserver environment <dimension> <name>` switches the dimension to an environment, and `default` switches it back to its own look; `/rdplserver environment` lists every dimension that has environments and the one each is using. It needs permission level 2, so a function can run it: a [card rule's](08-game-modes.md#cards) `runs`, a scoring turn or round, a raid or a command block can change the sky that way, at a time of day, on a day, after a stretch of play or on any other trigger. The dimension is named by its id, such as `minecraft:overworld` or `mypack:mars`. The environment in use is saved with the world, so a restart keeps it, and the server sends it to each player as they join and to everyone when it changes. [Time windows](#the-time-block) still apply on top of it.

An environment with `layered` set to `true` does not replace the whole-dimension environment in use, such as a season: it is turned on beside it, like one with `biomes`, and covers the whole dimension or its `biomes`. Keys it leaves out fall through to the environment under it, so a blood moon that gives only a `skyColor` keeps the season's tint, and one that gives only `crops` keeps the season's `saplings`. `fade` is a number of ticks over which fog density, fog color and sun color ease in when the environment turns on and ease out when it turns off; the default `0` changes them at once.

An environment with `biomes` covers only those biomes. `/rdplserver environment <dimension> <name>` turns it on alongside whatever the whole dimension uses, and `/rdplserver environment <dimension> <name> off` turns it off again; `off` on the environment the whole dimension uses switches the dimension back to its own look. Several can be on at once, and where their biomes overlap, the one turned on last wins. A player standing in one of its biomes sees it, and everywhere else the dimension looks as before. Every environment in use is listed, saved and sent the same way.

An environment can also carry a `spawning` block, which changes natural spawning in the dimension while the environment is on. Its rate and cap keys have the names and meanings of [Spawning](09-control-1.md#spawning) and replace the world's and the biomes' values. `weights` scales how often a named mob is picked, so `10` makes it ten times as likely and `0` stops it from spawning on its own. With `biomes` the block applies only there, and where several environments overlap, the one turned on last decides, as for the sky. A cap counts the mob kind across the whole dimension, as vanilla does, but holds new spawns back only where the block applies. A key the block leaves out keeps the usual value. Switching the environment off ends all of this at once: mobs that already spawned stay. The rates apply wherever the world's spawn rates apply, spawner mobs included; the caps and weights touch only natural spawning, and eggs and commands are never affected.

An environment can also carry a `growth` block, which speeds up or slows down growth in the dimension while the environment is on. `crops` covers crops, stems, cocoa, nether wart, sugar cane, cactus, chorus flowers and any modded plant that grows through NeoForge's crop event; `saplings` covers saplings growing into trees; `animals` covers how fast baby animals grow up; `breeding` covers how soon animals that have bred are ready to breed again, and at `0` fed animals no longer have young. Each is a multiplier from `0` to `100`: `1` is the usual speed, `0.5` half, `2` twice, and `0` stops it. Above 1 a plant gets extra growth chances each time the game picks it to grow, so light, soil and water still count. Bone meal, feeding and commands are never affected. With `biomes` the block applies only there, and where several environments overlap, the one turned on last decides, as for the sky. A key left out keeps the usual speed. Switching the environment off restores the usual speed at once; what already grew stays.

Inside `growth`, `byBlock` sets the speed for one crop or sapling block, or for a group, in place of the `crops` or `saplings` value: a block id such as `minecraft:wheat`, or `#` and a block tag such as `#minecraft:saplings`, with a number from `0` to `100`. A block id beats a tag, and where two tags match, the one written first wins. `tooltip` shows the speed on a seed, a sapling or a crop's item: `here` gives the speed in the environment the holder stands in, `year` adds a line for every season of the dimension, and `off`, the default, shows nothing. It needs the mod on the client, so with `vanillaClients` set to `true` nothing is shown. `waiver` lifts the speed for plants with a listed block above them, such as glass over a winter crop: while one of its `blocks` lies within `within` blocks straight above the plant, the plant grows at `scale` in place of the environment's speed, for the `kinds` it names. With `clear` set to `true`, no block between the plant and the listed block may be fully opaque, so a roof of stone slabs in between ends the waiver. Animals and breeding never use `byBlock` or `waiver`.

`water` makes plants need a fluid nearby. A plant it covers grows at its usual speed only while a listed fluid lies within `within` blocks sideways of it and up to `height` layers above or below; without one, its speed is multiplied by `scale`, so the default `0` stops it and `0.25` slows it to a quarter. Without `blocks`, it covers crops and stems (anything built on vanilla's crop and stem blocks, pack crops included) and saplings, never cactus, sugar cane, nether wart, chorus, cocoa or another mod's plants unless `blocks` names them; `except` removes blocks again, and `kinds` limits it to crops or saplings. The speed it multiplies is the one the environment already gives that plant, `byBlock` or `waiver` included, so a plant whose speed is already `0` is not searched. `fluids` lists fluid ids such as `minecraft:water`, or `#` and a fluid tag such as `#minecraft:water`, and a flowing fluid counts as its source; with `flowing` set to `false` only source blocks count, and a waterlogged block counts as a source. `shape` picks a square or a diamond for the search. With `farmland` set to `true`, moist farmland under the plant counts as water without a search, and with `rain` set to `true`, a plant that rain falls on counts too. With `waiver` set to `true`, a plant the environment's own `waiver` applies to needs no water. With `bonemeal` set to `true`, bone meal on a covered plant that has no water is refused and not used up; with it `false`, bone meal ignores water, as it ignores every growth key. With `breaks` set to `true`, a covered plant without water pops off and drops its loot at its next growth try instead of only not growing, and `scale` no longer matters for it; a stem loses only the stem, and a plant with water, a plant `waiver` covers and a plant in an unloaded area is never broken. A search that reaches an unloaded area never stops a plant. RDPL never makes vanilla crops waterlogged, so a plant standing in water is not a key: it counts only through the search. Dynamic Trees saplings grow by their own code, so `water` never changes their growth and `breaks` never breaks them; one listed in `blocks` is affected by `bonemeal` only. With `tooltip` set to `true`, a held seed or sapling shows whether water is found, missing or not needed.

Inside `growth`, `sneak` makes a player's crouch grow the plants around them. Each time a player starts crouching on the ground, every plant within `radius` blocks sideways and `height` blocks up or down has `chance` of growing, as many as `most` plants, nearest first. With `mode` `bonemeal` a plant grows as if it had been given bone meal, whatever the light; with `tick` it gets `ticks` random ticks (one by default), which still follow the light and the other growth rules and usually moves it less. With `mode` `auto` a plant that takes bone meal grows that way and any other plant that ticks randomly (sugar cane, cactus, a ripe stem) gets `ticks` random ticks, up to 16, which is also how many random ticks `tick` mode gives. Without `blocks`, the plants are crops, stems, cocoa, nether wart and saplings, plus anything in the `minecraft:crops` and `minecraft:saplings` tags (Dynamic Trees saplings included); `blocks` replaces that with a list of block ids or `#name` (a block tag such as `#minecraft:saplings`), and `except` lists blocks that never grow even when `blocks` or the default would take them. A plant whose growth speed in this environment is `0`, through `crops`, `saplings`, `byBlock` or a `waiver`, does not grow from a crouch; other speeds do not change it. `hunger` makes each crouch that grew something cost that many food points, taken straight off the food level, and a crouch is ignored while the player's food level is below it; creative players pay nothing. `cooldown` is the least number of ticks between two crouches of one player that count, so holding the key or tapping it fast grows nothing extra. `particles` shows the bone meal sparkle on each plant that grew, `sound` adds the bone meal sound, and `gameModes` limits which game modes count; spectators never do. `items` makes a crouch count only while the player holds a matching item in either hand, `equipment` only while every listed slot holds a match, and `enchantment` also needs each of those items to carry that enchantment; `damage` takes that much durability from each of those items for every plant that grew, and a creative player's items take none. `grass` lets a player holding a grass block in the off hand turn dirt in range into grass, at `chance`. `toggle` lets each player switch the effect off and on for themselves with `/rdplserver sneak off` and `/rdplserver sneak on` (no word flips it); the choice is remembered, and the command only reports that it is off where `toggle` is not `true`. `radius` can reach 16, and a larger box costs more, so `most` still caps the plants grown per crouch. It only works on a server or an integrated server, and a fake player (a machine acting as a player) never counts.

An environment can also carry a `mobs` block, which changes mobs in the dimension while it is on, for an event such as a blood moon. `entities` names the mobs it changes by id, or by kind with `#monster`, `#creature`, `#ambient`, `#water_creature` or `#skeleton`, and covers every monster when left out. `except` names mobs the block leaves alone, in the same form, and only a mob that `entities` covers is affected by it. `fireImmune` set to `true` stops the mobs burning, from sunlight, fire or lava, for as long as the environment is on. `mobs` can also be a list of such objects, each with its own `entities`; a mob takes the first object in the list that covers it. `health`, `damage` and `speed` multiply the mob's maximum health, its melee attack damage and its walking speed; a mob's current health scales with its maximum. `equipment` gives each mob an item in a slot it has empty, with the chance it drops on death. Which environment a mob takes is decided where it stands when it spawns or is loaded, and again for every loaded mob whenever an environment is switched, with `biomes` and overlaps as for the sky. A mob keeps the change while that environment stays on, through a restart. When the environment is switched off, its health, damage and speed go back, and gear the environment gave goes away if the mob still holds it. `effects` gives each mob potion effects for as long as the environment is on, each a `potion` id and an `amplifier` (0 is level I), with no particles; a mob that already has that potion keeps its own, and undead mobs take no regeneration or poison. They go away when the environment is switched off. `effectPool` works like `effects`, but each mob gets at most one effect, picked at random from the pool, and its `chance` decides whether the mob gets one at all. With `vanish` set to `true`, the mobs vanish without drops when the environment is switched off, or when one loads after it ended, as a despawn would: a mob that never despawns, such as one named with a name tag or one that picked up an item, stays and goes back to normal instead. `targets` lists entity ids the mobs hunt while the environment is on, `minecraft:player` included, so a wolf with `"targets": ["minecraft:player"]` turns on players with red eyes. Only a walking mob with an attack of its own, such as a wolf, spider or zombie, acts on it, and a tamed one never does. When the environment is switched off the mob gives up the hunt, and a wolf calms down. Arrows, fireballs and explosions keep their damage, and players are never changed.

An environment can also carry a `loot` block, which swaps one loot table for another while the environment is on: mob drops, fishing, advancement rewards and the chests and minecart chests a world generates. A chest is filled the first time it is opened, so the environment on at that moment decides what is in it. Map a table to `minecraft:empty` to drop nothing. A `trades` block lists trades in the form of [Trades](04-crafting-loot-and-trade.md#trades); a villager whose profession it names offers those trades, up to its level, instead of its own while the environment is on, and gets its own back when it is switched off. Each villager keeps both: trades made, sold-out offers and restocks carry on where they were when the environment comes back, through a restart. Give level 1 trades for every profession you list, or a new villager of that profession has nothing to offer. Wandering traders are never changed. With `biomes` and overlaps, as for the sky.

An environment can also carry a `rules` block, which changes how the world runs while it is on. `dayLength` stretches the day as [`time.dayLength`](#the-time-block) does, `weather` holds the weather at `clear`, `rain` or `thunder`, and `weatherSpeed` makes the dimension's weather come and go faster or slower, `0` holding it as it is; without a `weather.cycle` it speeds the overworld's weather, which the other dimensions share. `difficulty` replaces the world's difficulty here, ahead of `worldDifficulty`, and `localDifficulty` sets the local difficulty, from `0` to `6.75`, which decides how often mobs spawn with armor or pick up items. With `sleep` set to `false` nobody can sleep, and anyone asleep wakes up; `wakeAt` sets the time of day a night's sleep ends, which moves the clock only in the overworld, as vanilla's skip does. `sleep`, `localDifficulty` and `snow` follow `biomes` and overlaps as for the sky; the other keys cover the whole dimension, so an environment with `biomes` that gives one is logged and the key ignored. Switching the environment off restores everything at once; the weather fades back over a few seconds.

Inside `rules`, `snow` decides where snow settles and where water freezes over while the environment is on. `place` and `freeze` each take one of four values. `default` keeps the dimension's `weather.snow` or `weather.freeze` and vanilla's cold-biome test. `biome` keeps the cold-biome test but ignores a `false` in the dimension's `weather` block. `any` lets every biome take snow or ice, however warm, and also ignores that `false`. `never` stops it. Snow still settles only while it rains, and water freezes in clear weather too, as in vanilla; open sky, block light under 10 and ground that snow can rest on are still needed. With `whenDry`, snow also settles without rain, around each player, in the area where the game ticks blocks, at about the rate rain would lay it. `melt: always` thaws the blocks in `meltBlocks` at the top of each column in that same area, whatever the light or the biome. A snow layer loses one layer at a time, and ice turns to water, or vanishes where the dimension's `waterVaporizes` is `true`. Any other block in the list, such as `minecraft:snow_block`, is removed. `meltChance` is how likely a checked column thaws: at `1` a column near a player thaws about as often as rain would add a layer to it, and the default is sixteen times slower. With `melt: always`, `whenDry` does nothing. Nothing is saved: when the environment switches off the thaw stops where it is, and whatever has already melted or settled stays.

An environment can also carry a `raids` block, which changes [raids](08-game-modes.md#raids) in the dimension while it is on. With `every`, each player keeps a count of the ticks they spend where the environment is on. Once it reaches `every`, one of the raids named in `start` begins at them, as if they carried its `omen`: in the village they are in, or around them when the raid has `anywhere`. If the raid cannot begin there, the count stays full and the clock tries again every second. Any raid that begins sets the count back to 0 for every player within its `reach`, so `every` is the shortest time between raids. `waves` and `points` multiply the number of waves and the points of every raid that begins under the environment, the omen's and `/rdplserver raid`'s included. Both are rounded, and a raid always has at least one wave; past the end of a raid's own list, its last wave comes again. A raid keeps the waves and points it began with, even when the environment switches off, and they are saved with it. With `biomes`, the clock is judged where the player stands, and waves and points at the raid's center. Where several environments overlap, the one turned on last decides. The count pauses wherever no environment gives `every`, and it is saved with the player, one count per dimension.

| Key                                                    | Required      | Value                                                                                  | Default                               | What it does                                                                                                                                                                                                                                                                                                                                                                                                                           |
| ------------------------------------------------------ | ------------- | -------------------------------------------------------------------------------------- | ------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `environments.<name>`                                  | no            | object                                                                                 | none                                  | One environment. Its name is one word, any but `default`                                                                                                                                                                                                                                                                                                                                                                               |
| `environments.<name>.biomes`                           | no            | list of biome names                                                                    | every biome                           | Biome ids such as `minecraft:desert`, or `#tag` for a biome tag such as `#minecraft:is_ocean`. The environment then covers only these biomes                                                                                                                                                                                                                                                                                           |
| `environments.<name>.layered`                          | no            | true or false                                                                          | `false`                               | `true`: turned on, the environment does not take the place of the season or other whole-dimension environment in use, it lies over it. A key it leaves out, a `sky` or `ambience` key, a `growth` or `spawning` key, or a whole `mobs`, `loot`, `trades` or `raids` block, keeps the lower environment's value. It covers the whole dimension, or its `biomes`. `rules` of a layered environment follow the rules of one with `biomes` |
| `environments.<name>.fade`                             | no            | whole number of ticks, 0 to 1200                                                       | `0`                                   | Ticks the sky takes to ease in when the environment turns on, and out when it turns off (a layered or biome one fades when the player sees it start or end). Fog density, fog color and sun color fade; every other sky key changes at once. `0` changes it at once                                                                                                                                                                    |
| `environments.<name>.sky`                              | no            | object                                                                                 | none                                  | Keys of [the `sky` block](#the-sky-block), all but those the world sets once as it loads: `hasSkyLight`, `surfaceWorld`, `respawn`, `respawnDimension`, `spawning`, `nether`, `beds`, `waterVaporizes`, `groundLevel`, `movementFactor`, `fixedTime` and `ambientLight`                                                                                                                                                                |
| `environments.<name>.ambience`                         | no            | object                                                                                 | none                                  | Keys of [the `ambience` block](#the-ambience-block)                                                                                                                                                                                                                                                                                                                                                                                    |
| `environments.<name>.time.windows`                     | no            | list of objects                                                                        | none                                  | [Time windows](#the-time-block) added ahead of the dimension's own. No other `time` key can be given here                                                                                                                                                                                                                                                                                                                              |
| `environments.<name>.spawning`                         | no            | object                                                                                 | none                                  | The rate and cap keys of [Spawning](09-control-1.md#spawning), plus `weights`                                                                                                                                                                                                                                                                                                                                                          |
| `environments.<name>.spawning.weights`                 | no            | object of entity id to multiplier                                                      | none                                  | Scales that mob's weight in every spawn list it is in; `0` keeps it from spawning naturally                                                                                                                                                                                                                                                                                                                                            |
| `environments.<name>.spawning.minDistance`             | no            | number, 0 to 128                                                                       | vanilla's 24                          | The closest a mob spawned by the world may appear to a player, in blocks                                                                                                                                                                                                                                                                                                                                                               |
| `environments.<name>.growth`                           | no            | object                                                                                 | none                                  | Speeds for `crops`, `saplings`, `animals` and `breeding`                                                                                                                                                                                                                                                                                                                                                                               |
| `environments.<name>.growth.crops`                     | no            | number, 0 to 100                                                                       | `1`                                   | Crop growth speed; `0` stops it                                                                                                                                                                                                                                                                                                                                                                                                        |
| `environments.<name>.growth.saplings`                  | no            | number, 0 to 100                                                                       | `1`                                   | Sapling growth speed; `0` stops it                                                                                                                                                                                                                                                                                                                                                                                                     |
| `environments.<name>.growth.mushrooms`                 | no            | number, 0 to 100                                                                       | `1`                                   | How fast small mushrooms spread; `0` stops it                                                                                                                                                                                                                                                                                                                                                                                          |
| `environments.<name>.growth.animals`                   | no            | number, 0 to 100                                                                       | `1`                                   | How fast baby animals grow up; `0` keeps them young                                                                                                                                                                                                                                                                                                                                                                                    |
| `environments.<name>.growth.breeding`                  | no            | number, 0 to 100                                                                       | `1`                                   | How fast the wait after breeding runs out; `0` stops breeding                                                                                                                                                                                                                                                                                                                                                                          |
| `environments.<name>.growth.byBlock`                   | no            | object of block id or `#tag` to number                                                 | none                                  | Speed for one crop or sapling block, or for a group, instead of `crops` or `saplings`. A block id beats a tag; between two tags the first written wins                                                                                                                                                                                                                                                                                 |
| `environments.<name>.growth.tooltip`                   | no            | `"off"`, `"here"`, `"year"`                                                            | `"off"`                               | Shows the speed on seeds, saplings and crop items: `here` for the environment the holder stands in, `year` also one line per season                                                                                                                                                                                                                                                                                                    |
| `environments.<name>.growth.waiver`                    | no            | object                                                                                 | none                                  | Replaces a plant's growth speed while a listed block lies above it                                                                                                                                                                                                                                                                                                                                                                     |
| `environments.<name>.growth.waiver.blocks`             | with `waiver` | list of block ids or `#tag`                                                            | none                                  | The blocks that count                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `environments.<name>.growth.waiver.within`             | no            | whole number, 1 to 64                                                                  | `8`                                   | How many blocks above the plant are searched                                                                                                                                                                                                                                                                                                                                                                                           |
| `environments.<name>.growth.waiver.scale`              | no            | number, 0 to 100                                                                       | `1`                                   | The speed used instead while the waiver applies                                                                                                                                                                                                                                                                                                                                                                                        |
| `environments.<name>.growth.waiver.kinds`              | no            | list of `crops`, `saplings`                                                            | both                                  | Which kinds the waiver covers                                                                                                                                                                                                                                                                                                                                                                                                          |
| `environments.<name>.growth.waiver.clear`              | no            | `true` or `false`                                                                      | `false`                               | `true`: needs every block between the plant and the listed block to be less than fully opaque. `false`: counts the block whatever lies between                                                                                                                                                                                                                                                                                         |
| `environments.<name>.growth.water`                     | no            | object                                                                                 | none                                  | Plants it covers need a listed fluid nearby to grow at full speed                                                                                                                                                                                                                                                                                                                                                                      |
| `environments.<name>.growth.water.within`              | no            | whole number, 1 to 16                                                                  | `4`                                   | Horizontal reach in blocks; 4 is vanilla farmland's reach                                                                                                                                                                                                                                                                                                                                                                              |
| `environments.<name>.growth.water.fluids`              | no            | list of fluid ids or `#tag`                                                            | water                                 | The fluids that count; a flowing fluid counts as its source. Empty or unusable falls back to water                                                                                                                                                                                                                                                                                                                                     |
| `environments.<name>.growth.water.kinds`               | no            | list of `crops`, `saplings`                                                            | both                                  | Which kinds the water need covers                                                                                                                                                                                                                                                                                                                                                                                                      |
| `environments.<name>.growth.water.blocks`              | no            | list of block ids or `#tag`                                                            | crops and saplings                    | When given, only these blocks need water, in place of the usual set                                                                                                                                                                                                                                                                                                                                                                    |
| `environments.<name>.growth.water.except`              | no            | list of block ids or `#tag`                                                            | none                                  | Blocks that never need water                                                                                                                                                                                                                                                                                                                                                                                                           |
| `environments.<name>.growth.water.scale`               | no            | number, 0 to 1                                                                         | `0`                                   | Multiplier on growth while water is missing; `0` stops it                                                                                                                                                                                                                                                                                                                                                                              |
| `environments.<name>.growth.water.flowing`             | no            | `true` or `false`                                                                      | `true`                                | `true`: flowing water counts too. `false`: counts only source blocks                                                                                                                                                                                                                                                                                                                                                                   |
| `environments.<name>.growth.water.height`              | no            | whole number, 0 to 4                                                                   | `1`                                   | Layers above and below the plant that are searched                                                                                                                                                                                                                                                                                                                                                                                     |
| `environments.<name>.growth.water.shape`               | no            | `"box"`, `"diamond"`                                                                   | `"box"`                               | A square around the plant, or a diamond where the two horizontal distances add up to `within`                                                                                                                                                                                                                                                                                                                                          |
| `environments.<name>.growth.water.farmland`            | no            | `true` or `false`                                                                      | `false`                               | `true`: counts moist farmland under the plant as water, when water is a listed fluid. `false`: farmland does not count                                                                                                                                                                                                                                                                                                                 |
| `environments.<name>.growth.water.rain`                | no            | `true` or `false`                                                                      | `false`                               | `true`: counts rain falling on the plant as water. `false`: rain does not count                                                                                                                                                                                                                                                                                                                                                        |
| `environments.<name>.growth.water.bonemeal`            | no            | `true` or `false`                                                                      | `false`                               | `true`: refuses bone meal on a covered plant without water, and the bone meal is not used up. `false`: bone meal works on it without water, and is used up as usual                                                                                                                                                                                                                                                                    |
| `environments.<name>.growth.water.waiver`              | no            | `true` or `false`                                                                      | `false`                               | `true`: also lifts the water need where the environment's `waiver` applies. `false`: the water need stays                                                                                                                                                                                                                                                                                                                              |
| `environments.<name>.growth.water.breaks`              | no            | `true` or `false`                                                                      | `false`                               | `true`: makes a covered plant without water pop off and drop its loot at its next growth try. `false`: a covered plant without water just does not grow                                                                                                                                                                                                                                                                                |
| `environments.<name>.growth.sneak`                     | no            | object                                                                                 | none                                  | Crouching grows nearby plants; all keys below are optional                                                                                                                                                                                                                                                                                                                                                                             |
| `environments.<name>.growth.sneak.chance`              | no            | number above 0, up to 1                                                                | `0.25`                                | Chance a plant grows per crouch                                                                                                                                                                                                                                                                                                                                                                                                        |
| `environments.<name>.growth.sneak.radius`              | no            | whole number, 1 to 16                                                                  | `3`                                   | Blocks each side of the player                                                                                                                                                                                                                                                                                                                                                                                                         |
| `environments.<name>.growth.sneak.height`              | no            | whole number, 0 to 2                                                                   | `1`                                   | Blocks above and below the player's feet                                                                                                                                                                                                                                                                                                                                                                                               |
| `environments.<name>.growth.sneak.blocks`              | no            | list of block ids or `#name`                                                           | crops and saplings                    | The plants that grow (`#name` is a block tag)                                                                                                                                                                                                                                                                                                                                                                                          |
| `environments.<name>.growth.sneak.except`              | no            | list of block ids or `#name`                                                           | none                                  | Blocks that never grow                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `environments.<name>.growth.sneak.mode`                | no            | `"bonemeal"`, `"tick"`, `"auto"`                                                       | `"bonemeal"`                          | Bone meal growth, random ticks, or bone meal where it works and random ticks elsewhere                                                                                                                                                                                                                                                                                                                                                 |
| `environments.<name>.growth.sneak.ticks`               | no            | whole number, 1 to 16                                                                  | `1`                                   | Random ticks per plant in `tick` and `auto` mode                                                                                                                                                                                                                                                                                                                                                                                       |
| `environments.<name>.growth.sneak.hunger`              | no            | number, 0 to 20                                                                        | `0`                                   | Food points a crouch that grew something costs; below it the crouch is ignored                                                                                                                                                                                                                                                                                                                                                         |
| `environments.<name>.growth.sneak.cooldown`            | no            | whole number, 4 to 600                                                                 | `10`                                  | Ticks between two crouches that count                                                                                                                                                                                                                                                                                                                                                                                                  |
| `environments.<name>.growth.sneak.most`                | no            | whole number, 1 to 256                                                                 | `64`                                  | Most plants grown per crouch                                                                                                                                                                                                                                                                                                                                                                                                           |
| `environments.<name>.growth.sneak.particles`           | no            | `true` or `false`                                                                      | `true`                                | `true`: bone meal sparkle on grown plants. `false`: no sparkle                                                                                                                                                                                                                                                                                                                                                                         |
| `environments.<name>.growth.sneak.sound`               | no            | `true` or `false`                                                                      | `false`                               | `true`: bone meal sound on grown plants. `false`: no sound                                                                                                                                                                                                                                                                                                                                                                             |
| `environments.<name>.growth.sneak.gameModes`           | no            | list of `survival`, `creative`, `adventure`                                            | all three                             | Modes whose crouch counts                                                                                                                                                                                                                                                                                                                                                                                                              |
| `environments.<name>.growth.sneak.items`               | no            | list of item ids or `#name`                                                            | none                                  | The crouch counts only while one is held in either hand (`#name` is an item tag)                                                                                                                                                                                                                                                                                                                                                       |
| `environments.<name>.growth.sneak.equipment`           | no            | object of `head`, `chest`, `legs`, `feet`, `mainhand`, `offhand` to item id or `#name` | none                                  | Every listed slot must hold a match                                                                                                                                                                                                                                                                                                                                                                                                    |
| `environments.<name>.growth.sneak.enchantment`         | no            | enchantment id                                                                         | none                                  | Each matched item must carry it                                                                                                                                                                                                                                                                                                                                                                                                        |
| `environments.<name>.growth.sneak.damage`              | no            | whole number, 0 to 64                                                                  | `0`                                   | Durability taken from each matched item per plant grown                                                                                                                                                                                                                                                                                                                                                                                |
| `environments.<name>.growth.sneak.grass`               | no            | `true` or `false`                                                                      | `false`                               | `true`: with a grass block in the off hand, dirt in range turns to grass. `false`: dirt does not turn                                                                                                                                                                                                                                                                                                                                  |
| `environments.<name>.growth.sneak.toggle`              | no            | `true` or `false`                                                                      | `false`                               | `true`: players may switch the effect off and on for themselves with `/rdplserver sneak`. `false`: players cannot switch it                                                                                                                                                                                                                                                                                                            |
| `environments.<name>.mobs`                             | no            | object                                                                                 | none                                  | Changes mobs while the environment is on                                                                                                                                                                                                                                                                                                                                                                                               |
| `environments.<name>.mobs.entities`                    | no            | list of entity ids or kinds                                                            | `["#monster"]`                        | Ids such as `minecraft:zombie`, or `#monster`, `#creature`, `#ambient`, `#water_creature` or `#skeleton`                                                                                                                                                                                                                                                                                                                               |
| `environments.<name>.mobs.except`                      | no            | list of entity ids or kinds                                                            | none                                  | Mobs the block does not change, even if `entities` covers them                                                                                                                                                                                                                                                                                                                                                                         |
| `environments.<name>.mobs.fireImmune`                  | no            | true or false                                                                          | `false`                               | `true`: the mobs do not catch fire while the environment is on                                                                                                                                                                                                                                                                                                                                                                         |
| `environments.<name>.mobs.health`                      | no            | number above 0                                                                         | `1`                                   | Multiplies maximum health                                                                                                                                                                                                                                                                                                                                                                                                              |
| `environments.<name>.mobs.damage`                      | no            | number 0 or more                                                                       | `1`                                   | Multiplies melee attack damage                                                                                                                                                                                                                                                                                                                                                                                                         |
| `environments.<name>.mobs.speed`                       | no            | number 0 or more                                                                       | `1`                                   | Multiplies walking speed; `0` holds the mob in place                                                                                                                                                                                                                                                                                                                                                                                   |
| `environments.<name>.mobs.equipment`                   | no            | object of slot to item                                                                 | none                                  | Slots `mainhand`, `offhand`, `head`, `chest`, `legs`, `feet`; only an empty slot is filled                                                                                                                                                                                                                                                                                                                                             |
| `environments.<name>.mobs.equipment.<slot>.item`       | yes           | item id                                                                                | none                                  | The item given                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `environments.<name>.mobs.equipment.<slot>.dropChance` | no            | number 0 to 1                                                                          | `0.085`                               | Chance the item drops when the mob dies                                                                                                                                                                                                                                                                                                                                                                                                |
| `environments.<name>.mobs.effects`                     | no            | list of objects                                                                        | none                                  | Potion effects the mobs carry while the environment is on                                                                                                                                                                                                                                                                                                                                                                              |
| `environments.<name>.mobs.vanish`                      | no            | true or false                                                                          | `false`                               | `true`: the mobs vanish when the environment ends, unless they never despawn                                                                                                                                                                                                                                                                                                                                                           |
| `environments.<name>.mobs.targets`                     | no            | list of entity ids                                                                     | none                                  | Mobs, or `minecraft:player`, the mobs hunt while the environment is on                                                                                                                                                                                                                                                                                                                                                                 |
| `environments.<name>.mobs.effectPool`                  | no            | object                                                                                 | none                                  | Gives each mob at most one effect picked at random from `effects`, once, when the environment first reaches it; like `effects`, it lasts as long as the environment and a mob that already has that potion keeps its own                                                                                                                                                                                                               |
| `environments.<name>.mobs.effectPool.chance`           | no            | number 0 to 1                                                                          | `1`                                   | The chance a mob gets an effect from the pool at all. `0.45` leaves 55 percent of mobs with none                                                                                                                                                                                                                                                                                                                                       |
| `environments.<name>.mobs.effectPool.effects`          | yes           | list of objects                                                                        | none                                  | The pool. Each entry takes `potion` (required), `amplifier` (0 to 255, default `0`) and `weight` (whole number 1 or more, default `1`); an entry is picked in proportion to its weight                                                                                                                                                                                                                                                 |
| `environments.<name>.loot`                             | no            | object of table id to table id                                                         | none                                  | Swaps each table named for the one given while the environment is on                                                                                                                                                                                                                                                                                                                                                                   |
| `environments.<name>.trades`                           | no            | list of trades                                                                         | none                                  | Entries as in [Trades](04-crafting-loot-and-trade.md#trades); villagers of a profession listed offer only these, up to their level                                                                                                                                                                                                                                                                                                     |
| `environments.<name>.trades[].profession`              | yes           | profession id                                                                          | none                                  | With `career`, `level`, `buy`, `buySecondary`, `sell` and `maxUses` as in [Trades](04-crafting-loot-and-trade.md#trades)                                                                                                                                                                                                                                                                                                               |
| `environments.<name>.rules`                            | no            | object                                                                                 | none                                  | World rules while the environment is on                                                                                                                                                                                                                                                                                                                                                                                                |
| `environments.<name>.rules.dayLength`                  | no            | whole number above 0                                                                   | its own                               | Length of a day, whole dimension only                                                                                                                                                                                                                                                                                                                                                                                                  |
| `environments.<name>.rules.weather`                    | no            | `clear`, `rain`, `thunder`                                                             | none                                  | Holds the weather, whole dimension only                                                                                                                                                                                                                                                                                                                                                                                                |
| `environments.<name>.rules.weatherSpeed`               | no            | number, 0 to 100                                                                       | `1`                                   | How fast the weather changes, whole dimension only                                                                                                                                                                                                                                                                                                                                                                                     |
| `environments.<name>.rules.thunderSpeed`               | no            | number, 0 to 100                                                                       | `1`                                   | How fast the calm between thunderstorms runs out; `0` starts none; whole dimension only, so per season in a season environment without `biomes`                                                                                                                                                                                                                                                                                        |
| `environments.<name>.rules.difficulty`                 | no            | `peaceful`…`hard`                                                                      | none                                  | Difficulty, whole dimension only                                                                                                                                                                                                                                                                                                                                                                                                       |
| `environments.<name>.rules.localDifficulty`            | no            | number, 0 to 6.75                                                                      | vanilla's                             | Local difficulty                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `environments.<name>.rules.sleep`                      | no            | boolean                                                                                | `true`                                | `true`: players can sleep. `false`: nobody can sleep                                                                                                                                                                                                                                                                                                                                                                                   |
| `environments.<name>.rules.wakeAt`                     | no            | whole number, 0 to 23999                                                               | `0`                                   | Time of day sleep ends, whole dimension only                                                                                                                                                                                                                                                                                                                                                                                           |
| `environments.<name>.rules.gameRules`                  | no            | object of game rule to value                                                           | none                                  | Game rules while the environment is on, whole dimension only; an op's saved `/gamerule` change wins                                                                                                                                                                                                                                                                                                                                    |
| `environments.<name>.rules.daylight`                   | no            | number, 0 to 1                                                                         | `1`                                   | Scales the sun's brightness as the server judges it; `0` makes the day count as night for mobs, beds and sensors, whole dimension only                                                                                                                                                                                                                                                                                                 |
| `environments.<name>.rules.rain`                       | no            | `default`, `never`, `always`                                                           | `default`                             | Where rain falls while the environment is on; follows `biomes`. `never`: no rain falls here. `always`: when it rains in the world it rains here too, in every biome and never as snow. The weather itself does not change                                                                                                                                                                                                              |
| `environments.<name>.rules.snow`                       | no            | object                                                                                 | none                                  | Snow and ice while the environment is on; follows `biomes`                                                                                                                                                                                                                                                                                                                                                                             |
| `environments.<name>.rules.snow.place`                 | no            | `default`, `biome`, `any`, `never`                                                     | `default`                             | Where snow settles: as the dimension says, by the cold-biome test alone, in every biome, or nowhere                                                                                                                                                                                                                                                                                                                                    |
| `environments.<name>.rules.snow.freeze`                | no            | `default`, `biome`, `any`, `never`                                                     | `default`                             | The same for water freezing over                                                                                                                                                                                                                                                                                                                                                                                                       |
| `environments.<name>.rules.snow.whenDry`               | no            | boolean                                                                                | `false`                               | `true`: snow also settles without rain, around players. `false`: snow settles only with rain                                                                                                                                                                                                                                                                                                                                           |
| `environments.<name>.rules.snow.melt`                  | no            | `never`, `always`, `warm`                                                              | `never`                               | `always` thaws the `meltBlocks` around players, whatever the light or biome. `warm` thaws them only where the temperature, with height and `chill` counted, is at least 0.15, so high peaks keep their snow                                                                                                                                                                                                                            |
| `environments.<name>.rules.snow.meltChance`            | no            | number above 0, up to 1                                                                | `0.0625`                              | How likely a checked column thaws                                                                                                                                                                                                                                                                                                                                                                                                      |
| `environments.<name>.rules.snow.meltArea`              | no            | `players`, `loaded`                                                                    | `players`                             | `players` thaws around players; `loaded` thaws in every loaded chunk                                                                                                                                                                                                                                                                                                                                                                   |
| `environments.<name>.rules.snow.meltBlocks`            | no            | list of block ids                                                                      | `["minecraft:snow", "minecraft:ice"]` | What thaws: a snow layer loses one layer, ice turns to water (to nothing with `waterVaporizes`), any other block is removed                                                                                                                                                                                                                                                                                                            |
| `environments.<name>.raids`                            | no            | object                                                                                 | none                                  | Changes raids: `every`, `start`, `waves` and `points`                                                                                                                                                                                                                                                                                                                                                                                  |
| `environments.<name>.raids.every`                      | no            | whole number above 0                                                                   | none                                  | Ticks a player spends here before a raid begins at them. Needs `start`                                                                                                                                                                                                                                                                                                                                                                 |
| `environments.<name>.raids.start`                      | with `every`  | raid id or list of them                                                                | none                                  | The raid the clock starts, or the raids it picks from at random                                                                                                                                                                                                                                                                                                                                                                        |
| `environments.<name>.raids.waves`                      | no            | number above 0, up to 100                                                              | `1`                                   | Multiplies how many waves a raid sends                                                                                                                                                                                                                                                                                                                                                                                                 |
| `environments.<name>.raids.points`                     | no            | number from 0 to 100                                                                   | `1`                                   | Multiplies the points a won raid pays                                                                                                                                                                                                                                                                                                                                                                                                  |

Any other key in an environment, or one of the `sky` keys above, is ignored with an error in the log. A world saved with an environment that the pack no longer names goes back to the dimension's own look.

### Seasons

*dimensions*

A season is an environment, and `seasons` turns the dimension's environments on and off in a yearly cycle.

```json
{
  "seasons": {
    "days": 2,
    "order": ["spring", "summer", ["autumn", "autumnlocal"], "winter"]
  },
  "environments": {
    "spring": { "growth": { "crops": 1.5 } },
    "summer": { "rules": { "weather": "clear" } },
    "autumn": { "sky": { "grassTint": "#E0A040", "foliageTint": "#FF8020" } },
    "autumnlocal": { "biomes": ["minecraft:plains"], "sky": { "grassTint": "#E0A040", "foliageTint": "#FF0000" } },
    "winter": { "growth": { "crops": 0.0 }, "sky": { "snowColor": "#D8E8FF" } }
  }
}
```

Each entry of `order` names one environment, or a list of names to switch together, and the entries take turns, each for `days` days, before the cycle begins again. A list may hold only one environment that covers the whole dimension; the others need `biomes`, as `autumnlocal` has above. The `environments` block must sit in the same dimension file.

A day is 24000 ticks of the overworld's clock, the same day the `day` card trigger counts, whatever dimension the seasons are in. Day 0 begins the first season. The server checks once a second, loaded dimension or not: when the season changes it turns the last season's environments off and the next ones on, and logs `Dimension X enters the season 'name' on day N`, with the first name of the entry. It touches only the names listed in `order`.

A command or a bed that moves the clock moves the season too, and a world loads into the season its day belongs to. An environment switched by hand holds until the next season change. A biome environment is layered onto the dimension's own settings, not onto the season, so it repeats any tint it wants to keep. `rules.weatherSpeed` acts only in the overworld or in a dimension with a `weather.cycle`.

A track gives a group of biomes a cycle of its own, in place of `order`:

```json
{
  "seasons": {
    "days": 2,
    "order": ["spring", "summer", "autumn", "winter"],
    "tracks": [
      { "biomes": ["minecraft:desert", "minecraft:jungle", "minecraft:badlands", "minecraft:savanna"], "days": 4, "order": ["dry", "wet"] }
    ]
  },
  "environments": {
    "dry": { "growth": { "crops": 0.0 } },
    "wet": { "growth": { "crops": 1.5 } }
  }
}
```

`exclude` lists biomes, by name or `#tag` as `biomes` does, where season environments do not apply to plant growth or to grass, foliage and birch tint: no growth speed from a season, whether its own, a track's or a biome environment's, and the plain biome color. The dimension's own tint and an environment you switch by hand still apply, and the sky follows the season as before. So do the season's `rules`, `spawning` and `raids` blocks, unless `excludeRules` is `true`: then the excluded biomes take none of those from a season either. `exclude` wins over a track that names the same biome.

```json
{
  "seasons": { "days": 2, "order": ["spring", "winter"], "exclude": ["#minecraft:is_ocean"], "excludeRules": true }
}
```

| Key                    | Required       | Value                                           | Default     | What it does                                                                                                                                                                                                                                                                                                                 |
| ---------------------- | -------------- | ----------------------------------------------- | ----------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `seasons`              | no             | object                                          | none        | Turns the dimension's environments on and off in a yearly cycle                                                                                                                                                                                                                                                              |
| `seasons.days`         | with `seasons` | whole number above 0                            | none        | Days each season lasts                                                                                                                                                                                                                                                                                                       |
| `seasons.start`        | no             | whole number                                    | 0           | Days the cycle is shifted forward by; negative shifts it back                                                                                                                                                                                                                                                                |
| `seasons.clock`        | no             | `worldTime`, `totalTime`, `ownDay`              | `worldTime` | What the seasons count days on: the overworld's time, the ticks the world has run, or a saved day counter of its own                                                                                                                                                                                                         |
| `seasons.tracks`       | no             | list of track objects                           | none        | Biomes that follow a cycle of their own. Each track has `biomes` (required, a list of biome ids), `days` (above 0, default `seasons.days`) and `order` (required, as in `seasons.order`). An environment a track names cannot also be in `seasons.order` or in another track; a track that breaks this is logged and skipped |
| `seasons.order`        | with `seasons` | list of environment names, or of lists of names | none        | The seasons in turn. A list entry switches its environments together                                                                                                                                                                                                                                                         |
| `seasons.exclude`      | no             | list of biome names                             | none        | Biomes where seasons change no growth speed and no grass, foliage or birch tint                                                                                                                                                                                                                                              |
| `seasons.excludeRules` | no             | boolean                                         | `false`     | `true`: a season's `rules`, `spawning` and `raids` are left out of the excluded biomes as well. `false`: they apply                                                                                                                                                                                                          |

### Season clock

*items*

An item with `seasonClock` is a season clock. Its model reads the season through two predicates, and a right-click tells the holder the season and the day in it.

`<namespace>/items/*.json`

```json
{
  "seasonClock": { "dimension": "minecraft:overworld", "message": true },
  "variants": {
    "season_clock": {
      "maxSize": 1
    }
  }
}
```

And its model, `assets/mypack/models/item/season_clock.json`, with one frame for each of four seasons:

```json
{
  "parent": "item/generated",
  "textures": { "layer0": "mypack:item/clock_spring" },
  "overrides": [
    { "predicate": { "rdpl:year": 0.25 }, "model": "mypack:item/clock_summer" },
    { "predicate": { "rdpl:year": 0.5 }, "model": "mypack:item/clock_autumn" },
    { "predicate": { "rdpl:year": 0.75 }, "model": "mypack:item/clock_winter" }
  ]
}
```

| Key                     | Required | Value            | Default      | What it does                                                                                                   |
| ----------------------- | -------- | ---------------- | ------------ | -------------------------------------------------------------------------------------------------------------- |
| `seasonClock`           | no       | `true` or object | none         | Makes the item a season clock. `true` reads the dimension the holder stands in                                 |
| `seasonClock.dimension` | no       | dimension id     | the holder's | Whose seasons the clock shows                                                                                  |
| `seasonClock.message`   | no       | boolean          | `true`       | `true`: a right-click tells the holder the season and the day in it. `false`: a right-click tells them nothing |

| Predicate     | Value                  | What it does                                                                                                                                        |
| ------------- | ---------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------- |
| `rdpl:year`   | decimal from 0 up to 1 | How far the year has come: the season's number plus the share of its days gone by, over the number of seasons. 0 where the dimension has no seasons |
| `rdpl:season` | whole number from 0    | The season's number, 0 for the first entry of `order`. Pick frames by season instead of by fraction. 0 where the dimension has no seasons           |

An override applies once the predicate reaches its value, and the last one that applies wins, so list them from low to high as the locator compass does with `angle`. Where the dimension has no seasons, the message says so.

### Season sensor

*blocks*

A block of type `seasonSensor` gives redstone power by the season of a dimension, and a comparator reads the same number. It looks at the clock every 100 ticks.

`<namespace>/blocks/*.json`

```json
{
  "type": "seasonSensor",
  "material": "rock",
  "creativeTab": "redstone",
  "seasonSensor": {
    "dimension": "minecraft:overworld",
    "output": { "spring": 3, "summer": 6, "autumn": 9, "winter": 12 }
  },
  "variants": { "season_sensor": { "hardness": 1.0, "resistance": 5 } }
}
```

And its blockstate, `assets/mypack/blockstates/season_sensor.json`, with one entry for each power from 0 to 15:

```json
{
  "variants": {
    "power=0": { "model": "mypack:block/season_sensor_0" },
    "power=1": { "model": "mypack:block/season_sensor_1" },
    "power=15": { "model": "mypack:block/season_sensor_15" }
  }
}
```

| Key                      | Required       | Value                                | Default                         | What it does                                                                                                                     |
| ------------------------ | -------------- | ------------------------------------ | ------------------------------- | -------------------------------------------------------------------------------------------------------------------------------- |
| `seasonSensor`           | with that type | object                               | none                            | A block that gives redstone power for the season                                                                                 |
| `seasonSensor.dimension` | no             | dimension id                         | the block's own                 | Whose seasons it reads                                                                                                           |
| `seasonSensor.output`    | no             | object, season name to power 1 to 15 | an even spread over the seasons | The power for each season. A season left out gets `(index + 1) * 15 / count`, rounded down, so four seasons give 3, 7, 11 and 15 |
| `seasonSensor.others`    | no             | int, 0 to 15                         | the even spread                 | The power for each season that `output` leaves out. `0` gives them none                                                          |

The power is the block state `power`, so the blockstate needs a variant for each of its 16 values. A dimension with no seasons leaves it at 0. A season in `output` is named by the first environment of its `order` entry.

### Ad Astra planets

*dimensions*

`<namespace>/dimensions/*.json`

An `adastra` block in a dimension file makes that dimension a planet or moon on Ad Astra's planet screen, so a rocket can fly there. This needs Ad Astra installed and does nothing without it: the block is skipped and the log says so. Only a dimension the pack makes itself takes the block, not an existing one such as `minecraft:overworld`. Everything outside the block, the sky, physics, time and weather, stays the dimension's own and works the same with or without Ad Astra. `RDPLExampleAdAstra.zip` (namespace `rdplplanets`) holds a working pack.

```json
{
  "physics": { "gravity": 0.4 },
  "adastra": {
    "kind": "planet",
    "parent": "mypack:ember",
    "tier": 2,
    "minTier": 2,
    "reachable": true,
    "launchFrom": ["minecraft:overworld"],
    "atmosphere": {
      "breathable": false,
      "temperature": 0.6,
      "corrosive": true
    },
    "solarEnergy": 1.6,
    "exitHeight": 800,
    "landingHeight": 900,
    "fuelMultiplier": 0.9,
    "name": "cinder",
    "distance": 0.75,
    "orbitTime": 2.5
  }
}
```

| Key              | Required   | Value                       | Default            | What it does                                                                                                                                                                                                         |
| ---------------- | ---------- | --------------------------- | ------------------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `kind`           | no         | `planet`, `moon`, `station` | `planet`           | What the dimension is. A [station](#ad-astra-space-stations) has its own section. `asteroids` is skipped, since Ad Astra has no asteroid dimension                                                                   |
| `parent`         | for a moon | name                        | `sol` for a planet | A planet's star system: `sol` for Ad Astra's own Solar System, or a [pack star system](#ad-astra-star-systems) by id (`mypack:ember`) or by path in the dimension's namespace. A moon's planet, by id or path        |
| `tier`           | no         | int                         | `1`                | The rocket tier the planet needs                                                                                                                                                                                     |
| `minTier`        | no         | int                         | `tier`             | The lowest rocket tier that may land. When both are set this one decides                                                                                                                                             |
| `reachable`      | no         | boolean                     | `true`             | `true`: a planet is written, so it is on the planet screen and a rocket can go there. `false`: no planet is written, so it is not on the planet screen and no rocket goes there. It still takes its place on the map |
| `launchFrom`     | no         | list of dimension ids       | none               | More dimensions a rocket may launch from to reach this planet. An entry that is no id is ignored with an error                                                                                                       |
| `solarEnergy`    | no         | float, 0 or more            | `1.0`              | Solar panel output. `1.0` is the Overworld's                                                                                                                                                                         |
| `exitHeight`     | no         | int, above 0                | see below          | The height at which a rocket leaving this dimension leaves it                                                                                                                                                        |
| `landingHeight`  | no         | int, above 0                | see below          | The height a player arrives at                                                                                                                                                                                       |
| `fuelMultiplier` | no         | float, 0 or more            | `1.0`              | Fuel a rocket burns launching from here                                                                                                                                                                              |

The block also takes the [map keys](#map-keys-ad-astra), which place the body on the star system's map.

| `atmosphere` key | Required | Value          | Default | What it does                                                                                                                                                                                                                      |
| ---------------- | -------- | -------------- | ------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `breathable`     | no       | boolean        | `false` | `true`: players breathe without a suit. `false`: they need a suit                                                                                                                                                                 |
| `temperature`    | no       | float, -1 to 1 | `0`     | `0` is 22 degrees Celsius, `1` is 71 and `-1` is -51, with the values between spread evenly on each side. Beyond that range it is held at the end                                                                                 |
| `corrosive`      | no       | boolean        | `false` | `true`: acid rain falls. The dimension's biomes join Ad Astra's `ad_astra:has_acid_rain` tag, so `biomes.source` must be `single` or `list`; with any other source nothing joins and the log says so. `false`: no acid rain falls |

Gravity is the dimension's own `physics.gravity` times 9.807, and Ad Astra applies it. Each planet or moon also gets an empty orbit dimension, `<namespace>:<path>_orbit`, which a rocket reaches by flying up: no oxygen, no gravity, -270 degrees and a solar power of 32. A body that cannot be written, because its dimension is not one the pack generates or its orbit cannot be made, gets no planet, and the log says why.

**Heights.** Ad Astra uses one fixed height, 600 (its `atmosphereLeave` setting), for leaving a planet, landing, arriving from orbit and falling out of orbit. An `exitHeight` or `landingHeight` left out is the larger of 600 and the dimension's build top plus 280, which keeps a tall dimension's rocket above its build limit. A value of 0 or less is logged and the default used. The hiding is visual only: with an `exitHeight` above 600 the rocket and its rider are not drawn between 600 and the exit height, and with one below 600 they never hide.

**Names.** Ad Astra shows a planet under the lang key `planet.<namespace>.<path>`, and its orbit under `planet.<namespace>.<path>_orbit`. A star system takes `solar_system.<namespace>.<path>`. Put them in the pack's lang file.

### Ad Astra star systems

*dimensions*

`<namespace>/celestial/*.json`

A file here is a star system, or a planet, moon or asteroid belt that sits on a pack star system's map with nowhere to land. This needs Ad Astra installed and does nothing without it: the files are ignored. A body that can be landed on is a dimension with an [`adastra` block](#ad-astra-planets), which places itself with the same map keys. The map additions are drawn only on pack star systems. Around `sol` Ad Astra draws its own Solar System from its planet data, so a map-only body there is not drawn.

```json
{
  "kind": "system",
  "name": "ember",
  "requires": ["mypack"],
  "star": {
    "icon": "ad_astra:textures/environment/sun.png",
    "relativeSize": 1.2
  }
}
```

```json
{
  "kind": "planet",
  "name": "ash",
  "parent": "mypack:ember",
  "icon": "ad_astra:textures/environment/mars.png",
  "relativeSize": 0.5,
  "distance": 1.4,
  "orbitTime": 2.5,
  "ring": "mypack:textures/gui/ash_ring.png",
  "ringSize": 2.5
}
```

```json
{
  "kind": "moon",
  "name": "clinker",
  "parent": "ash"
}
```

```json
{
  "kind": "planet",
  "name": "slag",
  "parent": "mypack:ember",
  "distance": 2.0,
  "beltWidth": 0.15,
  "ringColor": "8A8A8A"
}
```

| Key        | Required | Value                              | Default | What it does                                                                                                                |
| ---------- | -------- | ---------------------------------- | ------- | --------------------------------------------------------------------------------------------------------------------------- |
| `kind`     | yes      | `system`, `planet`, `moon`         |         | What the file makes. `subsystem` and `override` are skipped with a note in the log, and any other value is left off the map |
| `star`     | no       | object                             |         | A system's star, drawn at its center. It takes `icon`, default Ad Astra's sun picture, and `relativeSize`, default `1.0`    |
| `requires` | no       | list of mod ids or pack namespaces | none    | The file is skipped unless all are present                                                                                  |

A `system` also takes `name` and `ringColor`. A planet or moon takes the map keys below. A body whose star system no `celestial/` file defines is left off the map, and the log says so. Keys written for 1.12.2 that this version does not read (`galaxy`, `galaxyImage`, `mapPosition`, `subsystem`, `scaledDistance`, `galaxyspace`, `extraplanets`) are skipped with a note in the log.

### Map keys (Ad Astra)

*dimensions*

Every body, whether a `celestial/` file or a dimension's `adastra` block, places itself on the map with these keys.

| Key            | Required   | Value          | Default                                        | What it does                                                                                                                                                                                |
| -------------- | ---------- | -------------- | ---------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`         | no         | string         | the file or dimension name                     | What a `parent` can name the body by, beside its id and path. An empty name leaves the body off the map                                                                                     |
| `parent`       | for a moon | name           | `sol` for a planet                             | The star system a planet circles, or the planet a moon circles, by id, path or `name`. A moon with no parent is left off the map                                                            |
| `icon`         | no         | texture path   | Ad Astra's mars picture, a moon's moon picture | The picture on the map                                                                                                                                                                      |
| `relativeSize` | no         | float          | `1.0`, a moon `0.2667`                         | Its size on the map                                                                                                                                                                         |
| `distance`     | no         | float          | `1.0`, a moon `13`                             | How far out it circles                                                                                                                                                                      |
| `orbitTime`    | no         | float          | `1.0`, a moon `100`                            | How long one orbit takes on the map. `0` or less holds it still                                                                                                                             |
| `phaseShift`   | no         | float, radians | `0`                                            | Where along its orbit it starts                                                                                                                                                             |
| `ring`         | no         | texture path   | none                                           | A picture of a ring alone, seen at a slant and wider than tall, drawn around the body on the map behind and in front of it                                                                  |
| `ringSize`     | no         | float, 0.1 up  | `2.5`                                          | The ring's width as a multiple of the body's width on the map                                                                                                                               |
| `ringFront`    | no         | text           | `bottom`                                       | Which half of the `ring` picture passes in front of the body: `bottom`, `top`, `left` or `right`. Any other value is logged and `bottom` is used                                            |
| `ringColor`    | no         | hex color      | `19E599`                                       | The orbit line                                                                                                                                                                              |
| `beltWidth`    | no         | float, 0 up    | `0`                                            | Above `0` the body is an asteroid belt: a band that wide, in the units of `distance`, centered on its orbit and edged and filled in `ringColor`, with no body drawn and nothing circling it |

**Asteroid belts.** Ad Astra has no asteroid dimension, so a belt is drawn on the map only. Give a `celestial/` file `beltWidth`, as in the last example above. A dimension whose `adastra` block says `"kind": "asteroids"` is skipped as a planet, and the dimension itself still loads as a plain dimension.

### Ad Astra space stations

*dimensions*

`<namespace>/dimensions/*.json`

A dimension file whose `adastra` block has `kind: "station"` lets players build a space station in orbit around a pack planet or moon, through the "+" button on Ad Astra's planet screen. This needs Ad Astra installed and does nothing without it: the block is skipped and the log says so.

```json
{
  "adastra": {
    "kind": "station",
    "parent": "cinder",
    "tier": 2,
    "recipe": {
      "minecraft:iron_block": 8,
      "#forge:ingots/tin": 24
    },
    "structure": "ad_astra:space_station"
  }
}
```

| Key         | Required | Value                          | Default                                 | What it does                                                                                                 |
| ----------- | -------- | ------------------------------ | --------------------------------------- | ------------------------------------------------------------------------------------------------------------ |
| `kind`      | yes      | `station`                      |                                         | Makes the file a station                                                                                     |
| `parent`    | yes      | name                           |                                         | The planet or moon it orbits: a reachable one a pack dimension makes, by id or path                          |
| `tier`      | no       | int                            | the parent planet's                     | The rocket tier that reaches the station                                                                     |
| `minTier`   | no       | int                            | `tier`                                  | The same, and it decides when both are set                                                                   |
| `recipe`    | no       | object of ingredient and count | Ad Astra's `earth_orbit` station recipe | What building the station costs. An ingredient is `namespace:item` or `#namespace:tag`, a count is 1 or more |
| `structure` | no       | structure id                   | `ad_astra:space_station`                | The structure built in orbit                                                                                 |

The station's world is always an RDPL void orbit world with a build range of -64 to 320, so `terrain` and `biomes` are ignored with an error in the log. The station is an orbit like a planet's: no oxygen, no gravity, -270 degrees and a solar power of 32. The dimension's key is the station's, and its name comes from `planet.<namespace>.<path>`.

**What a station does not do.**

- A station does not appear on Ad Astra's map. Ad Astra lists it on the planet's page.
- An item id in a `recipe` is checked only for its form. If an item is unknown, Ad Astra refuses the whole recipe at reload.
- An ingredient with metadata (`namespace:item:meta`) or a bare ore dictionary name is refused, one key at a time, and the log says so.
- `showName` and `checklist` have no effect.
- A refused station, one with a bad `parent` or a second one on a parent that already has a station, still loads as a plain void dimension with no planet entry.

**Sky.** Left alone, a station gets this sky from Ad Astra:

| Part         | Default                                                                                    |
| ------------ | ------------------------------------------------------------------------------------------ |
| Sun          | Ad Astra's sun, size 9, crossing the sky with the time of day                              |
| Parent body  | The parent's map `icon`, or Ad Astra's moon picture without one, size 80, fixed in the sky |
| Stars        | 13000 of them at brightness 0.6                                                            |
| Clouds       | Drawn                                                                                      |
| Fog, weather | None                                                                                       |

When the dimension sets any sky look key, RDPL's sky is drawn instead and the pack draws the parent body itself through `sky.bodies`.

## Portals and gates

*the world*

`<namespace>/blocks/*.json`

A portal is an ordinary block definition, so the same path rule applies and each variant is a portal block.

A `portal` block carries a `portal` section:

```json
{
  "type": "portal",
  "material": "portal",
  "portal": {
    "dimension": "mypack:ruby_world",
    "returnDimension": "minecraft:overworld",
    "gate": "mypack:ruby_gate",
    "cooldown": 60,
    "platform": true,
    "platformBlock": "mypack:ruby_block",
    "sound": "block.portal.travel",
    "owned": true,
    "walkIn": false
  },
  "variants": { "ruby_portal": { "hardness": -1, "light": 11 } }
}
```

| Key               | Required | Value                                      | Default               | What it does                                                                                                                                                                                                                                                                                    |
| ----------------- | -------- | ------------------------------------------ | --------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `dimension`       | yes      | dimension id                               |                       | Where it sends you                                                                                                                                                                                                                                                                              |
| `returnDimension` | no       | dimension id                               | `minecraft:overworld` | Where it sends you back to, or the fallback when `returnTo` is `origin` and the origin is unknown or gone                                                                                                                                                                                       |
| `returnTo`        | no       | `fixed` or `origin`                        | `fixed`               | `fixed` always sends you back to `returnDimension`. `origin` sends you back to the dimension you came from, the Nether and the End included                                                                                                                                                     |
| `landing`         | no       | `surface` or `same`                        | `surface`             | `surface` arrives on the highest solid block. `same` arrives at the same height you left from, scaled the way the dimensions scale distance, in a room cut out around the portal with a floor under it                                                                                          |
| `torches`         | no       | boolean                                    | `false`               | `true`: sets two torches in the corners of the landing room, when `landing` is `same` and `platform` is `true`. `false`: no torches are set                                                                                                                                                     |
| `useRange`        | no       | int, blocks                                | `0`                   | When above 0, a player must stand at the portal's height and within this many blocks of it to use it. `0` turns the rule off                                                                                                                                                                    |
| `mounted`         | no       | boolean                                    | `true`                | Whether a player riding something may use it. `true`: it may. `false`: it may not                                                                                                                                                                                                               |
| `entities`        | no       | `players`, `all` or a list of entity names | `players`             | What may walk in. `players`: only players. `all`: every entity. A list such as `["minecraft:pig"]`: players and those entities. Entities other than players ignore `allow`, `gate` and the mount message, and wait `cooldown` before passing again                                              |
| `gate`            | no       | gate name                                  | none                  | A gate that must be open to pass                                                                                                                                                                                                                                                                |
| `cooldown`        | no       | int, ticks                                 | `60`                  | Before the same player can use it again                                                                                                                                                                                                                                                         |
| `platform`        | no       | boolean                                    | `true`                | `true`: build a landing platform on arrival. With `landing` `same`, it is the floor of the landing room. `false`: no landing platform is built on arrival                                                                                                                                       |
| `platformBlock`   | no       | block name                                 | stone                 | What that platform is made of                                                                                                                                                                                                                                                                   |
| `sound`           | no       | sound name                                 | none                  | Played on passing. See [sound names](11-reference.md#value-lists)                                                                                                                                                                                                                               |
| `owned`           | no       | boolean                                    | `true`                | `true`: only whoever lit or built it can break it, and it is immune to explosions. `false`: anyone can break it and it is not immune to explosions                                                                                                                                              |
| `walkIn`          | no       | boolean                                    | `false`               | `true`: walking into the block travels, the way a nether portal does. `false`: it is used by hand                                                                                                                                                                                               |
| `allow`           | no       | `owner`, `team` or `everyone`              | `everyone`            | Who may use it. `owner`: only the player who lit or built it. `team`: the owner and players on the owner's scoreboard team. `everyone`: any player. A portal with no recorded owner, such as one lit by a fluid, admits everyone. A refused player gets "This portal belongs to another player" |

### Portal frames

*portals and gates*

`<namespace>/portalframes/*.json`

The file's path is the frame's registry name, which a dimension then names in `frames`.

A frame is a picture of what a player has to build, and nothing else: it says which blocks make the edge and where the hole is, and says nothing about where the portal leads. That is deliberate, because a dimension claims a frame rather than owning it, and two dimensions may claim the same one.

```json
{
  "name": "Standing Gate",
  "axis": "vertical",
  "legend": { "q": "minecraft:quartz_block", "r": "mypack:ruby_block" },
  "rows": [
    "rqqqqr",
    "q....q",
    "*",
    "rqqqqr"
  ],
  "maxWidth": 6,
  "maxHeight": 9
}
```

| Key         | Required | Value                              | Default       | What it does                                                                                |
| ----------- | -------- | ---------------------------------- | ------------- | ------------------------------------------------------------------------------------------- |
| `name`      | no       | string                             | the file name | The name used in the log                                                                    |
| `axis`      | no       | `vertical`, `horizontal` or `both` | `vertical`    | Whether it stands up like a nether portal, lies flat like an end portal, or may do either   |
| `legend`    | yes      | object of one character to a block | none          | The blocks the rows may use. A block name with states is read the same way as anywhere else |
| `rows`      | yes      | list of strings                    | none          | The picture, drawn top row first                                                            |
| `maxWidth`  | no       | int                                | `21`          | Widest hole a `*` may stretch to                                                            |
| `maxHeight` | no       | int                                | `21`          | Tallest hole a `*` may stretch to                                                           |

Three characters are not blocks. `.` is the hole the portal stands in, and a frame without one is refused. A space is a cell the frame does not care about, so an L shaped surround is drawn by leaving the corners blank. `*` repeats: a row that is nothing but `*` repeats the row above it as many times as the player built, and a `*` inside a row repeats the character before it the same way. It may repeat no times at all, so the picture read with every `*` struck out is the smallest thing that will light, and the maxima above are the largest. A picture with no `*` in it is exact, and the player must build that and nothing else.

A vertical frame is found on either horizontal axis and either way round, so it does not matter which way the builder faced. A horizontal one is found in all four turns.

**How big it may be is the pack's to say.** `maxWidth` and `maxHeight` are the largest hole a `*` will stretch to, and anything smaller down to the floor is accepted, so a pack decides whether its gate tops out at vanilla's 21 or at 4. The floor is a player: a standing frame is refused unless its hole can be at least 1 across and 2 up, a flat one at least 1 by 1, and a picture that can never reach that is refused at load with a line in the log rather than being a frame nobody can walk through.

**A frame costs more to look for the more it can stretch.** Both a row `*` and a column `*` means every combination up to the two maxima is tried, so a frame that stretches both ways to 21 is 441 pictures. The search gives up rather than hanging, and says so in the log, which is the sign to lower a maximum or drop one of the stretches.

**Nothing stops a frame being obsidian lit by flint and steel, but it takes precedence.** A frame is looked for before the item does its own work, so such a frame opens the pack's dimension where a nether portal would have stood. Pick another block or another igniter to leave vanilla's portal alone.

### Opening a dimension with a frame

*portals and gates*

`<namespace>/dimensions/*.json`

A dimension opens through a frame by carrying a `portal` section. The frame and what lights it, together, are what choose the dimension, so one frame shape can lead to several places depending on what it was lit with.

```json
{
  "portal": {
    "frames": ["mypack:standing_gate"],
    "ignitedBy": "minecraft:flint_and_steel",
    "color": "#C77DFF",
    "return": "built",
    "gate": "mypack:ruby_gate",
    "cooldown": 60,
    "platform": true,
    "landing": "same",
    "torches": true,
    "returnTo": "origin",
    "sound": "block.portal.travel"
  }
}
```

| Key               | Required | Value                                      | Default                     | What it does                                                                                                                                                                                                                                          |
| ----------------- | -------- | ------------------------------------------ | --------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `frames`          | yes      | list of frame names                        | none                        | The frames that open this dimension                                                                                                                                                                                                                   |
| `ignitedBy`       | no       | item name                                  | `minecraft:flint_and_steel` | What a player holds to light one                                                                                                                                                                                                                      |
| `ignitedByFluid`  | no       | fluid block name                           | none                        | A fluid block that comes to rest in or flows into the frame's opening lights the portal. With `ignitedBy` also set, either lights it. With `ignitedBy` left out, only the fluid does                                                                  |
| `lightGate`       | no       | gate name                                  | none                        | A gate that must be open for the player lighting the frame, or the frame does not light. A dimension with `lightGate` cannot be lit by `ignitedByFluid`, since a fluid has no player to check                                                         |
| `color`           | no       | hex color                                  | white                       | The color the portal is drawn in                                                                                                                                                                                                                      |
| `return`          | no       | `built`, `player` or `none`                | `built`                     | Whether a way back is provided, built by the player, or not at all                                                                                                                                                                                    |
| `gate`            | no       | gate name                                  | none                        | A gate that must be open to pass                                                                                                                                                                                                                      |
| `cooldown`        | no       | int, ticks                                 | `60`                        | Before the same player can pass again                                                                                                                                                                                                                 |
| `returnDimension` | no       | dimension id                               | `minecraft:overworld`       | Where it sends you back to, or the fallback when `returnTo` is `origin` and the origin is unknown or gone                                                                                                                                             |
| `returnTo`        | no       | `fixed` or `origin`                        | `fixed`                     | `fixed` always sends you back to `returnDimension`. `origin` sends you back to the dimension you came from, the Nether and the End included                                                                                                           |
| `landing`         | no       | `surface` or `same`                        | `surface`                   | `surface` arrives on the highest solid block. `same` arrives at the same height you left from, scaled the way the dimensions scale distance, in a room cut out around the portal with a floor under it                                                |
| `sameHeight`      | no       | `absolute` or `window`                     | `absolute`                  | With `landing` `same`: `absolute` keeps the height you left from, held inside the arrival world's floor and ceiling. `window` also adds the arrival world's terrain offset, for a Rubic world whose land sits higher or lower than the world you left |
| `avoidStructures` | no       | boolean                                    | `false`                     | `true`: the arrival moves away from a respawning structure and from a dungeon's site. `false`: it may land inside one. Either way, an arrival never overwrites a chest, a spawner or an unbreakable block, and moves aside when its frame would       |
| `torches`         | no       | boolean                                    | `false`                     | `true`: with `landing` `same` and `platform` `true`, two torches are set in the corners of the landing room. `false`: no torches are set                                                                                                              |
| `useRange`        | no       | int, blocks                                | `0`                         | When above 0, a player must stand at the portal's height and within this many blocks of it to use it. `0` turns the rule off                                                                                                                          |
| `mounted`         | no       | boolean                                    | `true`                      | `true`: a player riding something may use it. `false`: they may not                                                                                                                                                                                   |
| `entities`        | no       | `players`, `all` or a list of entity names | `players`                   | What may walk in. `players`: only players. `all`: every entity. A list such as `["minecraft:pig"]`: players and those entities. Entities other than players ignore `allow` and `gate`                                                                 |
| `platform`        | no       | boolean                                    | `true`                      | `true`: build a landing platform on arrival. With `landing` `same`, it is the floor of the landing room. `false`: no landing platform is built on arrival                                                                                             |
| `platformBlock`   | no       | block name                                 | stone                       | What that platform is made of                                                                                                                                                                                                                         |
| `sound`           | no       | sound name                                 | none                        | Played on passing. See [sound names](11-reference.md#value-lists)                                                                                                                                                                                     |
| `owned`           | no       | boolean                                    | `false`                     | `true`: only whoever lit it can break it, and it is immune to explosions. `false`: anyone can break it                                                                                                                                                |
| `allow`           | no       | `owner`, `team` or `everyone`              | `everyone`                  | Who may use it. `owner`: only the player who lit it. `team`: the owner and players on the owner's scoreboard team. `everyone`: any player. A portal with no recorded owner admits everyone                                                            |

The block that stands in the hole is not written by the pack. A dimension with a `portal` section is given one of its own, drawn in the game's own portal texture under `color`, walked into rather than used by hand, and unbreakable. The color multiplies the texture, the way a `tintindex` does, so `#C77DFF` keeps the nether's violet and `#4CFFB0` turns it poisonous. For a portal that is not the vanilla texture at all, write an ordinary `portal` block of your own with its own texture, drawn as a [pixel map](03-blocks-and-items-1.md#textures-written-as-pixel-maps) if you like, where `tint` can ramp between two colors.

`return` decides what happens on the other side. `built` puts up the same frame, at the size the player built, and lights it, which is the way vanilla behaves. `player` builds nothing but lets the same frame be lit over there, so the way home has to be found and made. `none` refuses to light the frame in that dimension at all, and the trip is one way.

**One frame, several dimensions.** The pair of a frame and the item that lights it is what picks the dimension, so the same `standing_gate` lit with flint and steel and lit with a pack's own igniter opens two different places, each with its own color. Two dimensions claiming the same frame *and* the same item is a mistake in the pack: the second one is refused and says so in the log rather than one of them quietly winning.

Breaking any block of the frame puts the portal out, as it does in vanilla.

### Gates

*portals and gates*

`<namespace>/gates/*.json`

The file's path is the gate's registry name, which a portal then names in `gate`.

A gate with no `dimension` can also hide a sky body, see [The sky renderer](#the-sky-renderer).

Every key, shown at once. A real file writes only the ones it needs.

```json
{
  "dimension": "mypack:ruby_world",
  "name": "The Ruby Gate",
  "scope": "player",
  "teamless": "player",
  "open": false,
  "unlock": {
    "hold": "mypack:ruby_key",
    "consume": "mypack:ruby",
    "consumeCount": 4,
    "craft": "mypack:ruby_pickaxe",
    "advancement": "mypack:story/ruby",
    "killed": "minecraft:wither",
    "killedCount": 2,
    "killedDrops": "mypack:ruby_key",
    "killedTally": "player",
    "team": "red",
    "objective": "quests",
    "scoreAtLeast": 5,
    "teamAndScore": "alone",
    "data": { "name": "quest.stage", "atLeast": 2 }
  },
  "unlockedMessage": "%dim% is now open",
  "blockedMessage": "You need %item% to enter %dim%",
  "safeReturn": true,
  "stayMinutes": 20,
  "stayReset": "day",
  "stayMessage": "%dim%: %time% left",
  "stayWarn": [60, 30, 10, 5],
  "onExpire": { "exit": true, "function": "mypack:time_up", "message": "Your time in %dim% is up" },
  "dropOnLeave": { "keep": ["mypack:ruby_key"], "enderChest": true, "message": "Loot from %dim% stays behind" },
  "portalBlocks": ["mypack:ruby_portal"],
  "requires": ["mypack"]
}
```

| Key               | Required | Value                              | Default                          | What it does                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| ----------------- | -------- | ---------------------------------- | -------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `dimension`       | no       | dimension id                       | none                             | The dimension it guards. A gate without one guards no dimension and only locks the [portways](03-blocks-and-items-1.md#portways) that name it                                                                                                                                                                                                                                                                                                |
| `name`            | no       | string                             | the file name                    | Shown to the player                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `scope`           | no       | `player`, `global`, `team`         | `player`                         | One player at a time, the whole world at once, or the opener's whole team (a team is a side from the pack's `<namespace>/teams` folder; players join it by being listed in its `players`, with `/rdplserver team join <name>` unless it sets `joinable` to false, with `/rdplserver team join` alone onto the smallest `balance` side, or by its `picks` draw, see [Teams](08-game-modes.md#who-joins))                                      |
| `teamless`        | no       | `player`, `refuse`                 | `player`                         | With scope `team`, what a player on no team gets: an unlock of their own, or turned back                                                                                                                                                                                                                                                                                                                                                     |
| `open`            | no       | boolean                            | `false`                          | `true`: it starts open. `false`: it starts closed                                                                                                                                                                                                                                                                                                                                                                                            |
| `unlock`          | no       | object                             |                                  | What opens it. See below                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `unlockedMessage` | no       | string                             | `%dim% is now open`              | Shown when it opens                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `blockedMessage`  | no       | string                             | `You need %item% to enter %dim%` | Shown when it refuses                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `safeReturn`      | no       | boolean                            | `false`                          | `true`: a player turned back is set down somewhere safe in the world they tried to leave: beside their bed or charged respawn anchor there when it still stands, else at that world's spawn. `false`: a player turned back is not moved to a safe spot                                                                                                                                                                                       |
| `requires`        | no       | list of mod ids or pack namespaces | none                             | The gate is skipped unless all are present                                                                                                                                                                                                                                                                                                                                                                                                   |
| `portalBlocks`    | no       | list of block names                | every portal                     | Limits the gate to these portal blocks, so one dimension can have a guarded door and an open one                                                                                                                                                                                                                                                                                                                                             |
| `environments`    | no       | list of environment names          | none                             | The gate refuses unless one of these [environments](#environments) is active where the player stands, read each time the gate is checked. Empty or absent: no check. Read in the dimension the player is in                                                                                                                                                                                                                                  |
| `stayMinutes`     | no       | int                                | none                             | A time budget in minutes for the gate's `dimension`. Time counts down while the player is in that dimension, a second at a time, and is kept with the player across logouts and restarts. When it is used up the player is sent out and a new trip into the dimension is turned back until the budget comes back (see `stayReset`). Needs `dimension`; without one, or with a value of 0 or less, the log says so and the gate has no budget |
| `stayReset`       | no       | `never`, `day`, `visit`            | `never`                          | When used time is given back. `never`: it is not. `day`: at the start of each new day of the overworld. `visit`: each time the player has been out of the dimension, so every visit starts with the full budget. Any other word is logged and `never` is used                                                                                                                                                                                |
| `stayMessage`     | no       | string                             | `%dim%: %time% left`             | Shown on the action bar as the budget runs down. `%dim%` is the gate's `name` and `%time%` the time left as minutes and seconds, such as `0:30`                                                                                                                                                                                                                                                                                              |
| `stayWarn`        | no       | list of ints                       | `[60, 30, 10, 5, 4, 3, 2, 1]`    | The seconds left at which `stayMessage` is shown. An empty list shows it never. An entry that is not a number is skipped                                                                                                                                                                                                                                                                                                                     |
| `onExpire`        | no       | object                             | none                             | What happens when the budget is used up. See below                                                                                                                                                                                                                                                                                                                                                                                           |
| `seasonsIn`       | no       | dimension name                     | the player's dimension           | Only with `seasons`: the pack dimension whose season clock is read, such as `mypack:ruby_realm`. Environments are always read where the player stands                                                                                                                                                                                                                                                                                        |
| `dropOnLeave`     | no       | `true` or object                   | none                             | Marks what a player gets in the dimension and drops it when they leave. `true` takes every default below. Needs `dimension`; without one the log says so and nothing is marked                                                                                                                                                                                                                                                               |
| `when`            | no       | object                             | none                             | A condition as in a card's `when`, checked as the player tries to pass. Its `script` member (`script` or `scriptFile`, with `args` and `include`) refuses the player when the script returns a false value. A failing script refuses nobody                                                                                                                                                                                                  |

`unlock` takes `hold` (an item that must be held), `holdIn` (`inventory`, the default, or `contents`: with `contents` the item also counts when it sits inside a pouch or other container item the player carries, not only loose in the inventory), `consume` with `consumeCount` (`1`), `craft` (an item that must have been crafted), `smelt` (an item taken out of a furnace), `advancement`, and `killed` (an entity name, the gate opens for whoever slays one, so a boss can hold the key to a world) with `killedCount` (`1`) when one is not enough, tallied per player or for the whole world as the scope says. `killedRank` (a mob rank's name) counts only kills of a mob that rolled that rank. Adding `killedDrops` (an item name) makes the counted kills lay that item at the slayer's feet instead of opening the gate, and starts the counting over, so a key can be earned again and handed to somebody who never fought for it; gate on `hold` or `consume` of the same item to make it the key. `%item%`, `%mob%` and `%dim%` are filled in for you. A key a mob drops needs nothing special here: give the mob the drop and gate on `hold` or `consume`. `team`, and `objective` with `scoreAtLeast`, open it for a player on that scoreboard team whose score in that objective is at least that much, the same conditions a card's `when` takes; either one also works alone. They are checked as the player goes through, and the gate then opens in its scope like any other unlock. With scope `team` an unlock belongs to the opener's team: everyone on it gets through, players who join later included, and a player on no team unlocks it for themselves alone. `teamAndScore` decides how those two count: `alone` (the default) lets them open the gate by themselves, while `with` makes them a further condition, so the gate opens only once another unlock key is met and the player is also on that team with that score. `killedTally` set to `team` counts every kill by the slayer's team toward `killedCount` together, rather than each player's own (`player`, the default); a slayer on no team still counts alone. `teamless` set to `refuse` turns back a player on no team at a scope `team` gate, rather than letting them unlock it for themselves (`player`, the default).

| Key            | Type                      | Default     | What it does                                                                                                                      |
| -------------- | ------------------------- | ----------- | --------------------------------------------------------------------------------------------------------------------------------- |
| `hold`         | item id                   | none        | An item the player must be holding                                                                                                |
| `holdIn`       | `inventory` or `contents` | `inventory` | Where `hold` looks: `inventory` only in the player's inventory, `contents` also inside a pouch or other container item they carry |
| `smelt`        | item id                   | none        | An item the player must take out of a furnace                                                                                     |
| `craft`        | item id                   | none        | An item the player must have crafted                                                                                              |
| `consume`      | item id                   | none        | An item taken from the player to open the gate                                                                                    |
| `consumeCount` | int, 1 and up             | `1`         | How many of `consume` are taken                                                                                                   |
| `advancement`  | advancement id            | none        | An advancement the player must have                                                                                               |
| `killed`       | entity id                 | none        | An entity whose kills open the gate                                                                                               |
| `killedCount`  | int, 1 and up             | `1`         | How many kills of `killed` are needed                                                                                             |
| `killedRank`   | mob rank name             | none        | Counts only kills of a mob that rolled this rank                                                                                  |
| `killedDrops`  | item id                   | none        | Makes the counted kills drop this item at the slayer's feet instead of opening the gate                                           |
| `team`         | team name                 | none        | A scoreboard team the player must be on                                                                                           |
| `objective`    | objective name            | none        | The scoreboard objective that `scoreAtLeast` checks                                                                               |
| `scoreAtLeast` | int                       | none        | The least score in `objective` the player may have                                                                                |

`unlock` also takes `worn`, an item name that a player must have on: in the four armor slots, or in a Curios slot when Curios is installed. `worn` takes an item id with no metadata, and an item with changed data counts only when the name is a plain item. While the player wears it the gate is open for them. By default, walking through a portal or portway while wearing the item also unlocks the gate for good in its scope, as any other unlock does. Setting `each` in `unlock` to `true` turns that off: the item must be worn every time, nothing is remembered, and taking it off shuts the gate again. `%item%` in `blockedMessage` shows the item's name when `worn` is the only thing the gate asks for. An item name that does not exist is logged, and the gate then cannot be opened by wearing it. `each` without `worn` is logged and does nothing.

```json
{
  "dimension": "mypack:ruby_world",
  "unlock": { "worn": "minecraft:iron_helmet", "each": true }
}
```

`unlock` also takes `data`, one check or a list of them as in [Synced data](05-creatures-and-hazards.md#synced-data). It does not open the gate: it is a further condition checked each time a player tries to pass, so a gate that is open, or already unlocked for the player, still turns them back, with `blockedMessage`, while a check fails.

**Time budget.** `onExpire` takes these keys. Its script members work as in [Scripts in any definition](09-control-1.md#scripts-in-any-definition).

```json
{
  "onExpire": {
    "exit": true,
    "function": "mypack:time_up",
    "scriptFile": "scripts/time_up.js",
    "args": { "grace": 60 },
    "include": ["scripts/lib/gates.js"]
  }
}
```

| Key          | Required | Value                       | Default                    | What it does                                                                                                                                                                                                                                                                                     |
| ------------ | -------- | --------------------------- | -------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `exit`       | no       | boolean                     | `true`                     | `true`: sends the player to their bed or the world spawn in the overworld. They get off any vehicle first, and the items in a vehicle's chest go with them. `false`: the player is not moved. If the move fails the log warns                                                                    |
| `function`   | no       | function id                 | none                       | Runs this function as the player after the message                                                                                                                                                                                                                                               |
| `script`     | no       | JavaScript text             | none                       | Inline script run as the player when the budget runs out, before the message and `function`. A script that returns `"cancel"` lets the player stay for the rest of that stay: they are not sent out, and neither the message nor `function` runs. A failing script is logged and changes nothing |
| `scriptFile` | no       | `.js` file under `scripts/` | none                       | Runs as `script` does, from a file in the pack. Give one of `script` and `scriptFile`, not both                                                                                                                                                                                                  |
| `args`       | no       | object                      | none                       | Passed to the script as `args`                                                                                                                                                                                                                                                                   |
| `include`    | no       | file or list of files       | none                       | `.js` files under `scripts/` that run first, in the same scope as the script                                                                                                                                                                                                                     |
| `message`    | no       | string                      | `Your time in %dim% is up` | Shown on the action bar when the budget runs out, and again each time a player tries to enter while it is used up. `%dim%` is the gate's `name`. Empty shows nothing                                                                                                                             |

**Loot that stays.** With `dropOnLeave`, an item a player picks up, crafts, smelts or takes out of a container while in the dimension is marked. When the player leaves the dimension, every marked item they carry is dropped where they stood, with a short delay before it can be picked up again, and `message` is shown. A marked item inside a shulker box or another item container counts, and a boat or minecart carrying marked items cannot leave. A marked item carries a tag until it is dropped, so it does not stack with an unmarked one. A player who dies with `keepInventory` on drops the marked items where they died. What the player carries means their inventory, armor and hands, a chest on the vehicle they ride, and the slots Curios wears. `dropOnLeave` takes these keys.

| Key          | Required | Value              | Default                        | What it does                                                                                                                                                             |
| ------------ | -------- | ------------------ | ------------------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `keep`       | no       | list of item names | none                           | Items that are never marked, written `modid:name`, and matching the item whatever its data. A name that is not a known item, or has no `modid:`, is logged and ignored   |
| `enderChest` | no       | boolean            | `true`                         | `true`: marked items in the player's ender chest are dropped as well when they leave. `false`: they stay in it. A death with `keepInventory` never drops the ender chest |
| `message`    | no       | string             | `Loot from %dim% stays behind` | Shown on the action bar when at least one item was dropped. `%dim%` is the gate's `name` and `%count%` the number of items. Empty shows nothing                          |

Gates guard the game's own dimensions too: a gate whose `dimension` is `minecraft:the_nether` stands in front of every nether portal.

**Gates for portways.** A [portway](03-blocks-and-items-1.md#portways) names a gate in `gate` and stays locked to a player until the gate is open for them, with the same scopes, unlock rules and messages as a portal. Give every portway of a network the same gate to lock the network as one. To open a gate by spending an item at a portway, list the portway block in `portalBlocks` and give the gate a `consume` item. This gate has no `dimension`, and a portway block names it with `"gate": "mypack:northgate_network"`:

```json
{
  "name": "Northgate Network",
  "scope": "player",
  "unlock": { "consume": "minecraft:emerald", "consumeCount": 3 },
  "portalBlocks": ["mypack:northgate"]
}
```

`/rdplserver gate list` shows `-` for a gate with no dimension.

**Ad Astra.** On 1.20.1 and 1.21.1, a planet behind a gate is hidden from Ad Astra's planet screen for a player the gate bars, and a landing there is refused. A gated station build is refused by the server, though the station's "+" button stays drawn while its parent is gated. See [Ad Astra planets](#ad-astra-planets).

## The deep world

*the world*

The overworld can be taller or deeper than the game makes it, and the room that opens under the terrain is filled with generation of its own. Four `terrain` keys do it, in a world template's `settings` block like the rest; a pack dimension does the same with `minHeight` and `maxHeight` in its own `terrain`.

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "worldMinHeight": -320,
    "worldMaxHeight": 320,
    "deepStone": "mypack:slate",
    "noiseCaves": "deep"
  }
}
```

| Key              | Value                                                              | Default | What it does                                                                                                                                                                                                                                                                                                                                                                  |
| ---------------- | ------------------------------------------------------------------ | ------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `worldMinHeight` | int, a multiple of 16, down to -2032                               | `-64`   | The lowest block of the overworld. The game's own bottom is -64; lower makes a deep world under the vanilla terrain, solid stone until the worldgen layer carves it or `noiseCaves` carries the game's caves down. Only applied through the generated preset, so a world made before the pack keeps its height                                                                |
| `worldMaxHeight` | int, a multiple of 16, up to 2032 and at most 4064 above the floor | `320`   | The block above the overworld's top. The game's own top is 320; higher leaves open sky above the vanilla terrain                                                                                                                                                                                                                                                              |
| `deepStone`      | block name                                                         | none    | The block the world below the vanilla terrain is made of when the floor goes under -64, such as a pack's own deepslate. It blends into deepslate across the eight layers under -64, the way deepslate blends into stone. Empty keeps stone                                                                                                                                    |
| `noiseCaves`     | `off`, `deep` or `world`                                           | `off`   | Where the game's caves, tunnels, noodles and aquifers carry on when the floor goes under -64: `off` keeps the world under the vanilla terrain solid deep stone for the worldgen layer to carve, `deep` carries them down to the floor with the lava lakes moved to its bottom ten layers, `world` means the same on this version because the vanilla terrain has them already |

The deep world is where a pack's own worldgen entries, cave regions and hardness groups do their work: `minHeight` and `maxHeight` on an entry reach as far down as the floor goes. The game's own placed features keep to the vanilla terrain: one whose height counts from the world's bottom, the game's diamonds and lower redstone among them, still counts from -64, and a placement that would fall under -64 is left out, as it is in a world whose floor is -64. The 1.12.2 keys `deepRavines`, `oreVeins` and the rubic world itself have no twin here, since this engine's own generation already reaches from the floor to the ceiling.

## Sky land

*the world*

With `worldMaxHeight` over 320, the open sky above the vanilla terrain can be filled with land of its own. `skyStone` turns it on, and the game's own cave noise shapes it: what would be a cave below is solid above, so the sky gathers into floating islands. The keys go in a world template's `settings` block; a pack dimension with a `maxHeight` over 320 takes them too.

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "worldMaxHeight": 1024,
    "skyStone": "mypack:cloudstone",
    "skyShape": "islands",
    "skyIslands": 0.4,
    "skyThickness": 3.0,
    "skyHeights": [400, 900],
    "skyAnimals": false
  }
}
```

| Key            | Value                | Default   | What it does                                                                                                                                                                                                                                                                           |
| -------------- | -------------------- | --------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `skyStone`     | block name           | none      | The block the sky above the vanilla terrain is made of when `worldMaxHeight` goes over 320, shaped into floating land by the game's own cave noise, so what is cave below is island above. The top and filler under it come from each biome's surface rule. Empty leaves the sky empty |
| `skyShape`     | `islands` or `caves` | `islands` | What the sky above the vanilla terrain is shaped into: `islands` for floating land, or `caves` for solid rock with caves carved through it. Only used when `skyStone` names a block                                                                                                    |
| `skyIslands`   | number, -1.0 to 1.0  | `0.5`     | How readily the sky gathers into islands, from -1 for nearly unbroken land to 1 for empty sky. Lower spreads land over more of the sky, higher leaves fewer and smaller pieces. Only used when `skyStone` names a block and `skyShape` is `islands`                                    |
| `skyThickness` | number, 0.0 to 8.0   | `2.0`     | How solid a sky island is. Higher fills islands out, lower hollows them and thins their edges away to nothing. Only used when `skyStone` names a block and `skyShape` is `islands`                                                                                                     |
| `skyHeights`   | list of two numbers  | empty     | The lowest and highest block sky land may reach. Empty fills the whole world above the vanilla terrain. Only used when `skyStone` names a block                                                                                                                                        |
| `skyAnimals`   | boolean              | `true`    | `true`: mobs other than monsters spawn naturally on the sky land above the vanilla terrain, the sky islands above all. `false` keeps animals, bats and every other mob that is not a monster on the ground below. Spawners are not affected. A `spawning` group key                    |

`skyStone` and `skyShape` also take a list, where a bare value covers every dimension and an entry written as `dimension=value`, such as `mypack:skylands=caves`, sets that dimension alone. A biome file's `skyStone`, `skyIslands` and `skyThickness` change the sky land over that biome, and a cave region's change it inside the region, over the biome's; a cave region reaches the sky only where its `maxHeight` goes above 320. Sky land never starts under 320, and its top stays clear of the world's ceiling. The game's ground features under an island still find the ground below it, and each island gets the plants, trees and animals of its biome.

[Contents](../../HOWTO.md#english) · [← Previous](05-creatures-and-hazards.md) · [Next →](06-the-world-2.md)
