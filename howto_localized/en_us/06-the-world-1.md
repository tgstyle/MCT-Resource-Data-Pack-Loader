[Contents](../../HOWTO.md#english) · [← Previous](05-creatures-and-hazards-2.md) · [Next →](06-the-world-2.md)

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
  "dimensions": [0],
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
  "roles": { "ocean": "mypack:ruby_ocean" }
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

| Key          | Required | Value                                                              | Default         | What it does                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| ------------ | -------- | ------------------------------------------------------------------ | --------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `name`       | no       | string                                                             | the file name   | Shown in the log and in reports                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `default`    | no       | biome name or `void`                                               | `void`          | What fills a biome that blocking removed                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `roles`      | no       | object of role to biome                                            | none            | Biomes filling particular roles, such as ocean or river                                                                                                                                                                                                                                                                                                                                                                                                      |
| `structures` | no       | object of [structure name](11-reference.md#value-lists) to boolean | none            | Vanilla structures set to `true` or `false`                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `settings`   | no       | object                                                             | none            | The settings the template gives this mod, such as `oreWhitelist` or `pregenOnNewWorld`. `pregenRuns` runs when a pregen finishes and `resetRuns` when a reset runs. Each takes a function id, or an object with `runs`, `script` or `scriptFile`, `args` and `include`, all optional. The function runs first, then the script, as in [Scripts in any definition](09-control-1.md#scripts-in-any-definition); a failing script is logged and changes nothing |
| `dimensions` | no       | list of ids or names                                               | every dimension | Which dimensions it applies to, by id or `namespace:name` of a pack dimension file                                                                                                                                                                                                                                                                                                                                                                           |
| `gameRules`  | no       | object of dimension id to rules                                    | none            | Game rules per dimension id, as in [Game rules](#game-rules), laid under the `gamerules` files. Only the dimensions the template's `dimensions` list covers count                                                                                                                                                                                                                                                                                            |

A setting that goes in `settings` exists only there: the config has no key for it. A key at the top level that is not in the table, and a name in `settings` that is not a setting, are logged as a warning, for every template a pack ships and not just the active one, so a misspelling shows up at once. When a `control` group is `global` or `off`, the log says that the active template's settings are not read for it.

Which template is active is decided by the `worldTemplate` config option. Left at `auto`, the highest priority pack that ships one wins, the same order everything else follows. Naming a template there picks it outright.

## Game rules

*the world*

`<namespace>/gamerules/*.json`

The file name is yours to choose, only the folder is read, and several files stack.

```json
{
  "0": {
    "doWeatherCycle": "false",
    "keepInventory": "true",
    "randomTickSpeed": "3"
  },
  "-1": {
    "doMobSpawning": "true"
  }
}
```

Each key is the id of the world the rules belong to, `0` for the overworld, `-1` for the nether, `1` for the end, and whatever a mod uses for its own. Values are strings, as they are in the `/gamerule` command, so `"false"` rather than `false`. These are applied to new worlds. A dimension file carries the same rules in a `gameRules` block instead, which only ever applies to that world. A rule changed in game, by an op's `/gamerule` or by another mod, is saved with the world and kept over the pack's value after a restart; setting it back to the pack's value drops the saved change. A world template's `gameRules` sits under these files, and a dimension file's `gameRules` above them. An environment's `rules.gameRules` is laid over all of them while it is on; an op's `/gamerule` change wins over every pack value and stays through environment switches, even when set back to the pack value, until the pack stops laying that rule over the dimension.

## Biomes

*the world*

`<namespace>/biomes/*.json`

The file's path is the biome's registry name, so `mypack/biomes/ruby_forest.json` registers `mypack:ruby_forest`. `name` is only what the player is shown.

Every key, shown at once. A real file writes only the ones it needs.

```json
{
  "name": "Ruby Forest",
  "id": 200,
  "types": ["FOREST", "DENSE", "WET"],
  "temperature": 0.7,
  "rainfall": 0.8,
  "rain": true,
  "snow": false,
  "baseHeight": 0.15,
  "heightVariation": 0.25,
  "topBlock": "mypack:ruby_grass",
  "fillerBlock": "minecraft:dirt",
  "stoneBlock": "mypack:ruby_stone",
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
    "villageSpawn": true,
    "strongholds": false,
    "playerSpawn": true
  },
  "villageType": "oak",
  "minHeight": 100,
  "maxHeight": 156,
  "replaces": ["minecraft:plains", "minecraft:forest"],
  "skyStone": "minecraft:end_stone",
  "skyIslands": 0.2,
  "skyThickness": 2.0,
  "craters": { "chance": 0.1, "minRadius": 8, "maxRadius": 16, "depth": 6 },
  "requires": ["mypack"]
}
```

### The biome

*biomes*

| Key         | Required | Value                              | Default          | What it does                                                                                                                                                                                                       |
| ----------- | -------- | ---------------------------------- | ---------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `name`      | no       | string                             | the file name    | Name shown to the player                                                                                                                                                                                           |
| `id`        | no       | int                                | assigned for you | Fixed biome id. Only set this if you need it stable                                                                                                                                                                |
| `inherits`  | no       | file name (`ns:path` or `path`)    | none             | Start from another biome file, then override what differs. Vanilla biomes are named with `baseBiome` instead                                                                                                       |
| `types`     | no       | list of dictionary types           | guessed          | Registers the biome under these, such as `FOREST`, `COLD`, `WET` or `NETHER`, so other mods find it. Left out, Forge best-guesses them from the biome's tree count, height, temperature, rainfall and ground block |
| `baseBiome` | no       | biome name                         | none             | An existing biome to copy settings from                                                                                                                                                                            |
| `requires`  | no       | list of mod ids or pack namespaces | none             | The file is skipped unless all are present                                                                                                                                                                         |

### Climate

*biomes*

| Key           | Required | Value         | Default | What it does                                                                   |
| ------------- | -------- | ------------- | ------- | ------------------------------------------------------------------------------ |
| `temperature` | no       | float         | `0.5`   | Below 0.15 snows, above 1.0 is desert-hot                                      |
| `rainfall`    | no       | float, 0 to 1 | `0.5`   | How wet it is                                                                  |
| `rain`        | no       | boolean       | `true`  | Whether weather happens at all: `true` it does, `false` there is never weather |
| `snow`        | no       | boolean       | `false` | `true`: rain falls as snow. `false`: it does not                               |

### Ground and colors

*biomes*

| Key               | Required | Value      | Default          | What it does                                                          |
| ----------------- | -------- | ---------- | ---------------- | --------------------------------------------------------------------- |
| `baseHeight`      | no       | float      | `0.1`            | Terrain height. Sea level is 0, plains 0.125                          |
| `heightVariation` | no       | float      | `0.2`            | How hilly it is                                                       |
| `topBlock`        | no       | block name | grass            | The surface block                                                     |
| `fillerBlock`     | no       | block name | dirt             | Just below the surface                                                |
| `stoneBlock`      | no       | block name | stone            | The bulk of the ground                                                |
| `waterColor`      | no       | hex color  | `FFFFFF`         | Water tint                                                            |
| `grassColor`      | no       | hex color  | from the climate | Grass tint, in place of the color temperature and rainfall would give |
| `foliageColor`    | no       | hex color  | from the climate | Leaf tint, the same way                                               |
| `snowColor`       | no       | hex color  | the dimension's  | Tint of snow on the ground, over the dimension's `snowColor`          |

### Decoration and spawns

*biomes*

| Key                 | Required | Value                                                                                        | Default        | What it does                                                                                                                                                                                                                                                                                                                                  |
| ------------------- | -------- | -------------------------------------------------------------------------------------------- | -------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `decoration`        | no       | object                                                                                       | vanilla counts | Per-chunk counts. The names it reads are `trees`, `flowers`, `grass`, `deadbush`, `mushrooms`, `bigmushrooms`, `reeds`, `cacti`, `sand`, `gravel`, `clay` and `waterlily`, plus `falls`, where above zero means lakes and springs generate, and `extratreechance`, a percentage chance of one tree more. Any other name is logged and ignored |
| `spawns`            | no       | list of objects                                                                              | vanilla list   | See below                                                                                                                                                                                                                                                                                                                                     |
| `keepDefaultSpawns` | no       | boolean                                                                                      | `false`        | `true`: keep vanilla's list alongside yours. `false`: only your list is used                                                                                                                                                                                                                                                                  |
| `spawnChance`       | no       | float, below 1                                                                               | `0.1`          | How likely another herd is placed as the land is first made. The game keeps rolling for as long as it succeeds, so 1 never stops and fills the world until it runs out of room. Anything at or above 0.99 is refused and 0.99 used                                                                                                            |
| `spawnRates`        | no       | object of `surfaceDay`, `surfaceNight`, `undergroundDay`, `undergroundNight` to a multiplier | none           | How often hostile mobs spawn here, in place of the global settings. See below                                                                                                                                                                                                                                                                 |

A spawn entry takes `entity` (required), `type` (`creature`, one of the [creature types](11-reference.md#value-lists)), `weight` (`10`), `min` (`1`) and `max` (`min`).

`spawnRates` is about hostile mobs only, and nothing else. It takes four keys and no others: `surfaceDay` and `surfaceNight` for where the sky can be seen, `undergroundDay` and `undergroundNight` for where it cannot. Each is a multiplier on how often a hostile mob is allowed to appear, `1` is the ordinary rate, `0` stops them entirely, below 1 turns some attempts down, and above 1 lets through attempts the game would otherwise have refused, so `2` is twice as many. A key left out means the biome does not decide, and the global setting for that time and place is used instead. Anything else written here is not a key and is ignored, so a rate named after a creature type does nothing at all.

### Editing an existing biome

*biomes*

A biome file named for a biome that is already registered, such as `minecraft/biomes/plains.json` for `minecraft:plains`, does not define a new biome. It changes the one that exists. Any registered biome can be edited, another mod's included. A file named for an unregistered biome of `minecraft` or of a loaded mod is logged and ignored.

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
| `spawns`     | no       | list of objects | none      | Entries added to the biome's spawn lists. What the biome already spawns stays, and `keepDefaultSpawns` has no effect here                                                                                                         |
| `decoration` | no       | object          | as it was | Sets the per-chunk counts it names, with the same names as for a new biome. A count it does not name keeps its value. `pumpkins`, `desertwells`, `ice`, `fossils` and `rocks` are for a new biome and are logged and ignored here |

Every other key is for a new biome and is logged and ignored here.

### Where it generates

*biomes*

| Key           | Required | Value                                    | Default | What it does                                                                                   |
| ------------- | -------- | ---------------------------------------- | ------- | ---------------------------------------------------------------------------------------------- |
| `placement`   | no       | object                                   | none    | Where it generates. See below                                                                  |
| `villageType` | no       | `oak`, `sandstone`, `acacia` or `spruce` | none    | What a village standing here is built from. Empty builds with oak, as it would without the key |

`placement`:

| Key            | Required | Value   | Default | What it does                                                    |
| -------------- | -------- | ------- | ------- | --------------------------------------------------------------- |
| `climate`      | no       | string  | none    | Which vanilla climate group it joins                            |
| `weight`       | no       | int     | `10`    | How often it is chosen against its neighbors                    |
| `villages`     | no       | boolean | `false` | `true`: villages may generate. `false`: they do not             |
| `villageSpawn` | no       | boolean | `true`  | `true`: villagers may spawn in them. `false`: they do not       |
| `strongholds`  | no       | boolean | `false` | `true`: strongholds may generate. `false`: they do not          |
| `playerSpawn`  | no       | boolean | `false` | `true`: the world spawn may be placed here. `false`: it may not |

### Height bands and sky islands

*biomes*

| Key            | Required | Value               | Default           | What it does                                                                                                                                                                                                                                                                                       |
| -------------- | -------- | ------------------- | ----------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `minHeight`    | no       | int                 | none              | Lowest y this biome takes over as a 3D biome. Setting either height turns the biome into a band: the column keeps its own biome outside it, and inside it every 4 by 4 by 4 cell of the world reports this one. Rubic worlds only, and applied as land is made, so existing land keeps what it had |
| `maxHeight`    | no       | int                 | none              | Highest y of that band                                                                                                                                                                                                                                                                             |
| `replaces`     | no       | list of biome names | every biome       | Restricts the band to columns whose own biome is named here, so an alpine band can sit over mountains and nothing else                                                                                                                                                                             |
| `skyStone`     | no       | block name          | the world setting | The block sky islands are made of under their surface where this biome applies. On a band, `topBlock` and `fillerBlock` paint the island surface with it, so a band is how one stretch of sky gets islands of its own                                                                              |
| `skyIslands`   | no       | float, `-1` to `1`  | the world setting | The island threshold where this biome applies. Lower gathers more land                                                                                                                                                                                                                             |
| `skyThickness` | no       | float, `0` to `8`   | the world setting | How solid the islands are where this biome applies                                                                                                                                                                                                                                                 |

### Craters

*biomes*

```json
{
  "craters": { "chance": 0.1, "minRadius": 8, "maxRadius": 16, "depth": 6 }
}
```

A `craters` object presses round bowls into the ground wherever this biome is, the way the Moon is cratered. Without it the biome has none. Craters are part of the land as it is first made, placed from the world seed, and land that already exists keeps what it had. A crater is whole or absent, never cut off at a chunk border: whether one near a village forms is settled the first time any of its chunks is made and kept in the save, so every later chunk of it agrees, after a restart too. They work in every dimension the biome appears in, an overworld, nether, End or flat one, a pack's own dimensions and the vanilla ones alike, and need no other mod.

The biome at a crater's middle decides whether it forms and how big it is, so a crater near the biome's edge reaches a little way into the biome beside it. The bowl is dug from the ground's surface down, deepest in the middle and rising steeply to the rim, and the land's own surface pass then runs over the floor. Where that pass lays biome ground, as an overworld does, the biome's `topBlock` and `fillerBlock` cover it; the nether, the End and a flat dimension lay none, so there the floor is the stone or layer beneath. Under water or lava the bowl fills with that liquid. A crater never digs through a column's last solid block.

A crater never forms within 12 blocks of a village, its roads, city streets and railway links included, the links it has still to lay as well, or of a [structure map](07-generating-the-world.md#structure-maps), so they stand on the ground they were planned for. That holds for the villages of the vanilla, Biomes O' Plenty and Realistic Terrain Generation generators.

| Key         | Required | Value             | Default | What it does                                                                              |
| ----------- | -------- | ----------------- | ------- | ----------------------------------------------------------------------------------------- |
| `chance`    | no       | float, `0` to `1` | `0.1`   | How likely each chunk is to hold a crater's middle. `0` turns craters off                 |
| `minRadius` | no       | int, `2` to `64`  | `8`     | The smallest crater radius, in blocks                                                     |
| `maxRadius` | no       | int, `2` to `64`  | `16`    | The largest, never below `minRadius`. Each crater picks its radius evenly between the two |
| `depth`     | no       | int, `1` to `32`  | `6`     | How many blocks deep the middle of the bowl is. Toward the rim it grows shallower         |

### Temperature by height

*biomes*

**Temperature by height.** A biome cools as it rises, which is what puts snow on mountain tops and stops rain above a line. Three `terrain` keys move that curve, which matters on a rubic world where the ground can sit far above or below the height the game assumes. The defaults are what the game does, so a pack that leaves them alone changes nothing.

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "biomeTemperatureCenterY": 64,
    "biomeTemperatureHeightFactor": -0.001667,
    "biomeTemperatureScaleMaxY": 256
  }
}
```

| Key                            | Value | Default     | What it does                                                                                                                                   |
| ------------------------------ | ----- | ----------- | ---------------------------------------------------------------------------------------------------------------------------------------------- |
| `biomeTemperatureCenterY`      | int   | `64`        | The height the curve is measured from. At or below it a biome reports its own `temperature` untouched                                          |
| `biomeTemperatureHeightFactor` | float | `-0.001667` | How much the temperature moves per block above that height, the game's own 0.05 across 30 blocks. Negative cools with altitude, positive warms |
| `biomeTemperatureScaleMaxY`    | int   | `256`       | The height the curve stops at, so a world taller than the game's own does not keep cooling all the way to its ceiling                          |

## Dimensions

*the world*

`<namespace>/dimensions/*.json`

The file's path names the dimension for `suffix`, whose default is `DIM_<name>`. The dimension itself is found by its `id`, so that is the number everything else refers to.

Every key, shown at once. A real file writes only the ones it needs.

```json
{
  "id": 12,
  "suffix": "DIM_ruby",
  "keepLoaded": false,
  "requires": ["mypack"],
  "terrain": {
    "type": "overworld",
    "generatorOptions": "",
    "structures": false
  },
  "biomes": {
    "source": "single",
    "biome": "mypack:ruby_forest",
    "biomeList": ["minecraft:plains", "minecraft:forest", "mypack:ruby_forest"]
  },
  "sky": {
    "hasSkyLight": true,
    "surfaceWorld": true,
    "respawn": true,
    "respawnDimension": 0,
    "spawning": true,
    "nether": false,
    "beds": true,
    "waterVaporizes": false,
    "cloudHeight": 160,
    "cloudColor": "5B3E6A",
    "groundLevel": 63,
    "movementFactor": 4.0,
    "fogColor": "20102A",
    "showFog": false,
    "skyColor": "3B1E4A",
    "fixedTime": 18000,
    "sunriseColors": true,
    "ambientLight": 0.1,
    "starBrightness": 0.8,
    "renderSky": true,
    "renderClouds": true,
    "renderWeather": true,
    "sun": { "texture": "mypack:textures/environment/red_sun.png", "size": 18 },
    "moon": { "texture": "mypack:textures/environment/pink_moon_phases.png", "size": 20 },
    "bodies": [
      { "texture": "mypack:textures/environment/twin_moon.png", "size": 12, "angle": 150, "tilt": 20, "body": "ash" },
      { "texture": "mypack:textures/environment/home.png", "size": 6, "angle": 20, "tilt": 40, "followsTime": false }
    ],
    "stars": { "count": 6000, "size": 0.12 },
    "cloudSpeed": 2.0,
    "cloudLayers": [
      { "height": 140, "speed": 1.0, "color": "#FFFFFF" },
      { "height": 220, "speed": -3.0, "color": "#C0A0FF" }
    ],
    "fogDensity": 0.4,
    "fogGroundWeight": 0.6,
    "lightSkyColor": "#FFD8A0",
    "lightBlockColor": "#A0C0FF",
    "skyFactor": 0.7,
    "sunBrightness": 0.5,
    "moonBrightness": 0.3,
    "heat": { "strength": 0.1, "minTemperature": 1.5, "dayOnly": true, "mode": "world", "startDistance": 32 }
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
    "rain": { "particle": "droplet", "sound": "minecraft:weather.rain", "volume": 0.2, "interval": 3, "color": "#88AAFF", "colorMode": "solid", "snowColor": "#FFFFFF", "angle": 30, "heading": 90, "splashUpward": false },
    "wind": { "gust": 15, "every": [200, 600], "swing": 30 }
  },
  "ambience": { "music": "mypack:music.ruby", "musicDelay": [1200, 3600], "loopSound": "mypack:ambient.ruby_wind", "ambientSound": "minecraft:ambient.cave", "soundChance": 0.0111, "particle": "reddust", "particleChance": 0.00625, "particleColor": "#FF4060" },
  "gameRules": { "doMobSpawning": "false" }
}
```

### Top level

*dimensions*

| Key          | Required | Value                              | Default      | What it does                                                                |
| ------------ | -------- | ---------------------------------- | ------------ | --------------------------------------------------------------------------- |
| `id`         | yes      | int                                |              | The dimension id. Must not clash with another mod                           |
| `suffix`     | no       | string                             | `DIM_<name>` | The save folder                                                             |
| `inherits`   | no       | file name (`ns:path` or `path`)    | none         | Start from another dimension file, then override what differs               |
| `keepLoaded` | no       | boolean                            | `false`      | `true`: keep it loaded when nobody is in it. `false`: it is not kept loaded |
| `gameRules`  | no       | object                             | none         | Rules that apply only here                                                  |
| `darkDamage` | no       | object                             | none         | Hurts players standing in the dark. See [Darkness damage](#darkness-damage) |
| `skyEvents`  | no       | array of objects                   | none         | Falling stars and meteors. See [Sky events](#sky-events)                    |
| `requires`   | no       | list of mod ids or pack namespaces | none         | The file is skipped unless all are present                                  |

### Existing dimensions

*dimensions*

```json
{
  "id": 0,
  "sky": { "moon": { "texture": "mypack:textures/environment/pink_moon_phases.png" } },
  "weather": { "alwaysRain": true }
}
```

A file whose `id` is a dimension that already exists, such as `0` for the overworld, `-1` for the nether, `1` for the End or a dimension another mod registers, changes that dimension instead of adding one. Every key the file writes applies there, and every key it leaves out keeps the dimension's own behavior, so its level data and chunks stay as they are and an existing save keeps loading.

With Galacticraft loaded, the planets and moons it and its addons put on the map count as existing too, even though Galacticraft registers them only when the world starts, so `-28` changes the Moon. A space station's dimension type changes every station of that type and no other: `-27` covers Overworld stations, and stations kept loaded are `-26`, which takes a file of its own. A single station's own id is picked per world, so it cannot be named, and `keepLoaded` in a station-type file does nothing.

`terrain.type` swaps the generator, so chunks generated from then on come from it, and `generatorOptions` and `structures` apply along with it (for `overworld`, `generatorOptions` is the JSON object of [the generatorOptions keys](09-control-2.md#the-generatoroptions-keys); a superflat preset keeps its own format); without `terrain.type` those two are left out and the log says so. A `biomes` block changes the biomes of chunks generated from then on. `suffix` is ignored, since the save folder stays the dimension's own. The summary's `dimensions.existing` line lists every file applied this way.

A `sun` or `moon` that sets only a `texture` swaps the picture in the dimension's own sky, and the moon keeps its phases. Setting `bodies`, `stars`, `sun.size`, `moon.size` or `moon.phases` to `false` replaces the whole sky with [RDPL's own](#the-sky-renderer).

### The `terrain` block

*dimensions*

```json
{
  "id": 14,
  "terrain": {
    "type": "cave",
    "fillBlock": "minecraft:stone",
    "seaLevel": 32,
    "seaFluid": "minecraft:water",
    "waterLakeChance": 10,
    "lavaLakeChance": 10,
    "dungeonAttempts": 8,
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

| Key                | Required | Value                                                | Default           | What it does                                                                                                                             |
| ------------------ | -------- | ---------------------------------------------------- | ----------------- | ---------------------------------------------------------------------------------------------------------------------------------------- |
| `type`             | no       | `overworld`, `flat`, `void`, `nether`, `end`, `cave` | `overworld`       | Which generator builds it                                                                                                                |
| `generatorOptions` | no       | string                                               | none              | The generator string: for `overworld` the JSON of [these keys](09-control-2.md#the-generatoroptions-keys), for `flat` a superflat preset |
| `structures`       | no       | boolean                                              | `true`            | Whether vanilla structures generate: `true` they do, `false` they do not                                                                 |
| `fillBlock`        | no       | block id                                             | `minecraft:stone` | For `cave`, the rock the world is made of. Vanilla ores only replace stone, so another block gets none                                   |
| `seaLevel`         | no       | int, 0 to 255                                        | `32`              | For `cave`, every open space below it is sea. `0` leaves no sea                                                                          |
| `seaFluid`         | no       | fluid id                                             | `minecraft:water` | For `cave`, the fluid the sea is made of                                                                                                 |
| `waterLakeChance`  | no       | int, 0 or more                                       | `0`               | For `cave`, the odds of a water lake in each chunk: `10` is 1 in 10, `1` is one in every chunk. `0` makes none                           |
| `lavaLakeChance`   | no       | int, 0 or more                                       | `0`               | For `cave`, the same for a lava lake. A plain 1 in N, unlike the `lavaLakeChance` of `generatorOptions`                                  |
| `dungeonAttempts`  | no       | int, 0 or more                                       | `0`               | For `cave`, how many times per chunk a vanilla dungeon is tried. Most tries find no room and place nothing; the overworld tries `8`      |

`cave` builds a closed world 256 blocks tall: bedrock seals the floor and the roof, each one to five blocks thick at random, and everything between is `fillBlock`, opened by RDPL's own caverns and tunnels. `generatorOptions` does nothing for it. With `structures` set to `true`, mineshafts run through the rock.

Lakes and dungeons are placed before the biome's own decoration, and a world template's `waterlakes`, `lavalakes` and `dungeons` [structure settings](#world-templates) still switch them off. Stalactites and stalagmites need no terrain key: two `spire` [worldgen entries](07-generating-the-world.md#worldgen-entries) whose `dimensions` name the cave, one with `"snap": "ceiling"` and `"hanging": true`, one with `"snap": "floor"`, both with `"replace": ["minecraft:air"]` and `attempts` as the count per chunk, as in [the dripstone example](06-the-world-2.md#cave-regions).

### The `biomes` block

*dimensions*

| Key         | Required      | Value                       | Default            | What it does                                                                                                                                                             |
| ----------- | ------------- | --------------------------- | ------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `source`    | no            | `inherit`, `single`, `list` | `inherit`          | `inherit` uses the normal biome map, `single` uses one biome everywhere, `list` spreads the biomes of `biomeList` across the dimension the way the normal biome map does |
| `biome`     | when `single` | biome name                  | `minecraft:plains` | Which biome that is                                                                                                                                                      |
| `biomeList` | when `list`   | list of biome names         | none               | The only biomes `list` uses, in regions of comparable size and variety to the normal map                                                                                 |

### The `sky` block

*dimensions*

| Key                | Required | Value                 | Default | What it does                                                                                                                                                                                                                                         |
| ------------------ | -------- | --------------------- | ------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `hasSkyLight`      | no       | boolean               | `true`  | Whether daylight reaches it: `true` it does, `false` it does not                                                                                                                                                                                     |
| `surfaceWorld`     | no       | boolean               | `true`  | Whether maps and compasses behave as in the overworld: `true` they do, `false` they do not                                                                                                                                                           |
| `respawn`          | no       | boolean               | `true`  | Whether players respawn here: `true` they do, `false` they do not                                                                                                                                                                                    |
| `respawnDimension` | no       | int                   | none    | Where they respawn instead                                                                                                                                                                                                                           |
| `spawning`         | no       | boolean               | `true`  | `true`: mobs spawn. `false`: they do not                                                                                                                                                                                                             |
| `nether`           | no       | boolean               | `false` | `true`: treated as the nether for portals and ceilings. `false`: it is not                                                                                                                                                                           |
| `beds`             | no       | boolean               | `true`  | `true`: beds work as usual. `false`: beds explode                                                                                                                                                                                                    |
| `waterVaporizes`   | no       | boolean               | `false` | `true`: placed water vaporizes: buckets and dispensers make steam instead of water, broken or melted ice leaves nothing, and lava flows as in the Nether. Water already in the world or made by the terrain stays. `false`: placed water stays water |
| `cloudHeight`      | no       | int                   | `128`   | Where clouds sit                                                                                                                                                                                                                                     |
| `cloudColor`       | no       | hex color             | none    | Cloud tint                                                                                                                                                                                                                                           |
| `cloudSpeed`       | no       | float                 | `1.0`   | How fast clouds drift. `0` holds them still, a negative value reverses them                                                                                                                                                                          |
| `cloudLayers`      | no       | list of objects       | none    | Several cloud layers. See [Fog, light, clouds and heat](#fog-light-clouds-and-heat)                                                                                                                                                                  |
| `groundLevel`      | no       | int                   | `63`    | Sea level, used for the horizon and spawn searches                                                                                                                                                                                                   |
| `movementFactor`   | no       | float                 | `1.0`   | Distance ratio to the overworld. The nether uses 8                                                                                                                                                                                                   |
| `fogColor`         | no       | hex color or `sample` | none    | Fog tint at noon. It darkens at night as vanilla fog does. `sample` blends the sky with the ground around the player                                                                                                                                 |
| `showFog`          | no       | boolean               | `false` | `true`: thick fog, as in the nether. `false`: no thick fog                                                                                                                                                                                           |
| `fogDensity`       | no       | float, 0 to 1         | `0.0`   | How thick the fog is. `0` keeps the vanilla distance, `1` closes it in to 8 blocks                                                                                                                                                                   |
| `fogGroundWeight`  | no       | float, 0 to 1         | `0.5`   | With `fogColor: sample`, how much the ground counts against the sky                                                                                                                                                                                  |
| `skyColor`         | no       | hex color             | none    | Sky tint at noon. It darkens at night and grays in rain and thunder as the vanilla sky does                                                                                                                                                          |
| `fixedTime`        | no       | int, ticks            | none    | Locks the time of day                                                                                                                                                                                                                                |
| `sunriseColors`    | no       | boolean               | `true`  | Whether sunrise and sunset are tinted: `true` they are, `false` they are not                                                                                                                                                                         |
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

A body or the sun can wait for research. Give it `gate`, the name of a [gate](06-the-world-2.md#gates), and it stays out of a player's sky until that gate is open for them. The gate needs no `dimension`. A list an environment gives replaces the dimension's list, gates and all.

```json
{
  "sky": {
    "sun": { "color": "#FFB070", "auraColor": "#FF7A30", "tilt": 10, "roll": 20, "spin": 6, "flip": "horizontal" },
    "bodies": [
      { "texture": "mypack:textures/environment/mars.png", "gate": "research_mars" }
    ]
  }
}
```

`roll` turns the sun, the moon or a body about the center of its own picture, clockwise as you look at it, and `spin` keeps it turning at that many degrees per second of game time, added to `roll`. The picture keeps its angle to the path it travels. `tilt` moves the sun or the vanilla moon off the sun's path, north for a positive value, as `bodies[].tilt` does for a body. The ring of a body does not turn with its picture, and the sun of AsmodeusCore's own sky is not turned. The `moon` keys are ignored when `bodies` is set.

`sun.color` tints the sun and `sun.auraColor` lays a soft glow around it, a sun haze. Both fade with rain and `sunBrightness` as the sun does. They work in the vanilla sky of an [existing dimension](#existing-dimensions), in AsmodeusCore's overworld sky and on a [Galacticraft body](#galacticraft-bodies) as well as in RDPL's own, and a [time window](#the-time-block) can change them for part of the day. A body that is meant as a star takes the same glow and lines as the sun.

| Key                    | Required | Value                              | Default          | What it does                                                                                                                                                                                                                                                                    |
| ---------------------- | -------- | ---------------------------------- | ---------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `sun.texture`          | no       | texture path                       | the vanilla sun  | The sun's picture                                                                                                                                                                                                                                                               |
| `sun.size`             | no       | float                              | `30`             | Half the sun's width at a distance of 100. `0` hides it                                                                                                                                                                                                                         |
| `sun.color`            | no       | hex color                          | white            | Tint of the sun                                                                                                                                                                                                                                                                 |
| `sun.gate`             | no       | gate name                          | none             | Hides the sun from each player until this gate is open for them. A name no gate has shows the sun and logs an error                                                                                                                                                             |
| `sun.auraColor`        | no       | hex color                          | none             | Color of the glow around the sun. Without it there is no glow                                                                                                                                                                                                                   |
| `sun.auraSize`         | no       | float                              | `1.5`            | Radius of the glow as a multiple of `sun.size`. `0` hides it. No effect without `sun.auraColor`                                                                                                                                                                                 |
| `sun.auraHorizon`      | no       | float, degrees                     | `0`              | When set, the glow fades with the sun's height: full at the horizon, gone at this many degrees above it. `0` keeps the glow constant                                                                                                                                            |
| `sun.lineCount`        | no       | int, 0 to 64                       | `0`              | Number of thin lines radiating from the sun, evenly spaced from the midpoints of its edges. `8` gives one from each corner and each edge midpoint. `0` draws none                                                                                                               |
| `sun.lineStart`        | no       | float, 0 to 1000                   | `0.25`           | Where the lines begin, as a multiple of `sun.size`, measured to the edge of the square. `0.25` is the visible edge of the vanilla sun texture, `1` the full edge of the texture's quad                                                                                          |
| `sun.lineLength`       | no       | float, 0 to 1000                   | `3`              | How far each line reaches beyond its start, as a multiple of `sun.size`. The line fades to nothing at its end. Lines follow the sun's tilt and spin and fade with rain, but do not fade at the horizon, so long lines can rise above the horizon while the sun is just below it |
| `sun.lineWidth`        | no       | float, 0 to 10                     | `0.02`           | Full line width as a fraction of `sun.size`                                                                                                                                                                                                                                     |
| `sun.lineColor`        | no       | hex color                          | `#40C0C0C0`      | Color of the lines. 8 digits are ARGB, 6 digits mean fully opaque. The alpha sets the strength at the line's start                                                                                                                                                              |
| `moon.texture`         | no       | texture path                       | vanilla's moon   | The moon's picture: a sheet of its eight phases, four across and two down, as vanilla's `moon_phases.png`, unless `moon.phases` is `false`                                                                                                                                      |
| `moon.phases`          | no       | boolean                            | `true`           | `true` reads the moon's picture as a sheet of eight phases, four across and two down. `false` draws the whole picture as one moon every night, and moves the dimension to RDPL's own sky                                                                                        |
| `moon.size`            | no       | float                              | `20`             | Half the moon's width at a distance of 100. `0` hides it. Left out with `bodies`                                                                                                                                                                                                |
| `bodies[].texture`     | yes      | texture path                       |                  | The body's picture                                                                                                                                                                                                                                                              |
| `bodies[].size`        | no       | float                              | `20`             | Half its width at a distance of 100. The vanilla moon is `20`                                                                                                                                                                                                                   |
| `bodies[].angle`       | no       | float, degrees                     | `180`            | How far along the sun's path it sits behind the sun. `180` is where the vanilla moon is. With `followsTime` set to `false` it is measured from straight overhead, so `0` is the zenith and `90` the horizon                                                                     |
| `bodies[].tilt`        | no       | float, degrees                     | `0`              | How far it sits off the sun's path, north or south. `angle` runs along the path, `tilt` across it                                                                                                                                                                               |
| `bodies[].body`        | no       | name                               | none             | A pack celestial body, by name or file name. If it sets a `ring`, the same ring is drawn around this body, behind and in front of it                                                                                                                                            |
| `sun.tilt`             | no       | float, degrees                     | `0`              | How far the sun sits off its path, north or south, as `bodies[].tilt` does for a body                                                                                                                                                                                           |
| `sun.roll`             | no       | float, degrees                     | `0`              | Turns the sun's picture about its own center, clockwise                                                                                                                                                                                                                         |
| `sun.spin`             | no       | float, degrees per second          | `0`              | Keeps turning the picture, added to `roll`. Negative turns it the other way                                                                                                                                                                                                     |
| `sun.flip`             | no       | `horizontal`, `vertical` or `both` | none             | Mirrors the picture: `horizontal` left to right, `vertical` top to bottom, `both` both ways. Case does not matter. Any other value logs a warning and draws no mirror                                                                                                           |
| `moon.tilt`            | no       | float, degrees                     | `0`              | How far the vanilla moon sits off its path, as `sun.tilt`. Left out with `bodies`                                                                                                                                                                                               |
| `moon.roll`            | no       | float, degrees                     | `0`              | Turns the moon's picture about its own center, clockwise. Left out with `bodies`                                                                                                                                                                                                |
| `moon.spin`            | no       | float, degrees per second          | `0`              | Keeps turning the moon's picture, as `sun.spin`. Left out with `bodies`                                                                                                                                                                                                         |
| `moon.flip`            | no       | `horizontal`, `vertical` or `both` | none             | Mirrors the moon's picture, as `sun.flip`. Left out with `bodies`                                                                                                                                                                                                               |
| `bodies[].roll`        | no       | float, degrees                     | `0`              | Turns its picture about its own center, clockwise. A ring from `body` stays as it is                                                                                                                                                                                            |
| `bodies[].spin`        | no       | float, degrees per second          | `0`              | Keeps turning the picture, added to `roll`. Negative turns it the other way                                                                                                                                                                                                     |
| `bodies[].flip`        | no       | `horizontal`, `vertical` or `both` | none             | Mirrors its picture, as `sun.flip`. A ring from `body` stays as it is                                                                                                                                                                                                           |
| `bodies[].followsTime` | no       | boolean                            | `true`           | `true`: it wheels round with the sun. `false`: it hangs still in the sky instead of wheeling round with the sun                                                                                                                                                                 |
| `bodies[].gate`        | no       | gate name                          | none             | Hides the body from each player until this gate is open for them. A name no gate has shows the body and logs an error                                                                                                                                                           |
| `bodies[].brightness`  | no       | float, 0 to 1                      | `moonBrightness` | How bright this body is drawn, in place of `moonBrightness` rather than multiplied with it. Left out, the body takes `moonBrightness`                                                                                                                                           |
| `bodies[].auraColor`   | no       | hex color                          | none             | Color of a glow around the body, as [`sun.auraColor`](#the-sky-renderer). Without it there is no glow                                                                                                                                                                           |
| `bodies[].auraSize`    | no       | float                              | `1.5`            | Radius of the glow as a multiple of `bodies[].size`, as `sun.auraSize`. `0` hides it. No effect without `bodies[].auraColor`                                                                                                                                                    |
| `bodies[].auraHorizon` | no       | float, degrees                     | `0`              | When set, the glow fades with the body's height, as `sun.auraHorizon`. `0` keeps the glow constant                                                                                                                                                                              |
| `bodies[].lineCount`   | no       | int, 0 to 64                       | `0`              | Number of thin lines radiating from the body, as `sun.lineCount`. `0` draws none                                                                                                                                                                                                |
| `bodies[].lineStart`   | no       | float, 0 to 1000                   | `0.25`           | Where the lines begin, as a multiple of `bodies[].size`, as `sun.lineStart`                                                                                                                                                                                                     |
| `bodies[].lineLength`  | no       | float, 0 to 1000                   | `3`              | How far each line reaches beyond its start, as a multiple of `bodies[].size`, as `sun.lineLength`. The line fades to nothing at its end                                                                                                                                         |
| `bodies[].lineWidth`   | no       | float, 0 to 10                     | `0.02`           | Full line width as a fraction of `bodies[].size`, as `sun.lineWidth`                                                                                                                                                                                                            |
| `bodies[].lineColor`   | no       | hex color                          | `#40C0C0C0`      | Color of the lines, as `sun.lineColor`. 8 digits are ARGB, 6 digits mean fully opaque                                                                                                                                                                                           |
| `stars.count`          | no       | int                                | `1500`           | How many stars                                                                                                                                                                                                                                                                  |
| `stars.size`           | no       | float                              | `0.15`           | The smallest star; the largest is two thirds bigger again                                                                                                                                                                                                                       |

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

| Key                  | Required | Value                    | Default                          | What it does                                                                                       |
| -------------------- | -------- | ------------------------ | -------------------------------- | -------------------------------------------------------------------------------------------------- |
| `darkness.mode`      | no       | string                   | `full`                           | `full`, `block` or `moon`, as above                                                                |
| `darkness.moonLight` | no       | list of 5 floats, 0 to 1 | `[0.0, 0.075, 0.15, 0.225, 0.3]` | In `moon` mode, night skylight at 0, 25, 50, 75 and 100% moon                                      |
| `darkness.grayNight` | no       | boolean                  | `false`                          | `true`: gray night skylight in `block` and `moon` mode. `false`: the skylight is not gray at night |
| `darkness.endGlow`   | no       | boolean                  | `true`                           | `true`: in the End, keeps the flat glow. `false`: removes it                                       |
| `darkness.gamma`     | no       | float, 0 to 1            | none                             | Locks the brightness setting in this dimension                                                     |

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
    "birchTint": "#C0D060",
    "tintMode": "multiply"
  }
}
```

`birchTint` tints birch leaves on its own. Left out, birch leaves take `foliageTint` like all other leaves.

`grassTint` tints the color of grass, tall grass, ferns and sugar cane, and `foliageTint` the color of leaves and vines. With the default `tintMode` the biome's own color still shows through, and both keys work inside an environment's `sky`, which is how a season changes the plants. Items in hand and in menus keep their colors.

`tintMode` sets how `grassTint`, `foliageTint` and `birchTint` meet the plant's own color. `multiply`, the default, multiplies them, so the biome's color still shows through. `overlay` keeps the biome's light and dark but pulls it toward the tint, and a mid gray `#808080` leaves it about as it was. `absolute` paints the tint color itself in every biome, the texture's shading aside; birch and spruce leaves, which vanilla draws in one fixed color, take it too, so an absolute `birchTint` gives birch its own color. A tint left out keeps the plant's own color in every mode.

`snowColor` tints snow layers and snow blocks on the ground. A biome's own `snowColor` wins over the dimension's, and the colors blend across biome borders the way grass does.

`waterFogColor` and `lavaFogColor` replace the fog color the camera sees under water or in lava. Night, depth and night vision still darken or brighten it as they do the vanilla color.

`starColor` tints the stars, in the vanilla sky as in your own from [The sky renderer](#the-sky-renderer). `starTwinkle` sets them twinkling: the stars fall into eight groups that each dim and brighten at their own pace, and the value is how deep they dim, so at `1` a group fades out completely at its lowest point.

`lightningColor` tints lightning bolts.

| Key              | Required | Value                               | Default       | What it does                                                                                |
| ---------------- | -------- | ----------------------------------- | ------------- | ------------------------------------------------------------------------------------------- |
| `snowColor`      | no       | hex color                           | white         | Tint of snow layers and snow blocks                                                         |
| `waterFogColor`  | no       | hex color                           | `050533`      | Fog color under water                                                                       |
| `lavaFogColor`   | no       | hex color                           | `991A00`      | Fog color in lava                                                                           |
| `starColor`      | no       | hex color                           | white         | Star tint                                                                                   |
| `starTwinkle`    | no       | float, 0 to 1                       | `0.0`         | How deep the stars dim as they twinkle. `0` keeps them steady                               |
| `grassTint`      | no       | hex color                           | white         | Tints grass, tall grass, ferns and sugar cane, by `tintMode`                                |
| `foliageTint`    | no       | hex color                           | white         | Tints leaves and vines, by `tintMode`                                                       |
| `birchTint`      | no       | hex color                           | `foliageTint` | Tints birch leaves, by `tintMode`                                                           |
| `tintMode`       | no       | `multiply`, `overlay` or `absolute` | `multiply`    | How the three plant tints meet the plant's own color: multiplied, overlaid, or replacing it |
| `lightningColor` | no       | hex color                           | `737380`      | Lightning bolt tint                                                                         |

### Skybox, aurora and rainbow

*dimensions*

These keys sit in the `sky` block as well, and they too are drawn on the client only.

```json
{
  "sky": {
    "skybox": {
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

`skybox.yaw` turns the skybox clockwise as seen from above, `skybox.pitch` tips it about the east-west axis and `skybox.roll` about the north-south axis, and `skybox.spin` keeps it turning about its own pole, after pitch and roll, in degrees per second of game time; positive turns it clockwise as seen from above, the way yaw does. With `skybox.followsTime` set to `true`, it wheels through the day with the stars. `aurora.yaw` turns the curtains clockwise as seen from above. The rainbow, the sunrise glow and the stars do not turn.

One image wrapped around the whole sky instead of the six faces:

```json
{
  "sky": {
    "skybox": {
      "panorama": "mypack:textures/sky/panorama.png"
    }
  }
}
```

`skybox` paints your own images on the sky, behind the sunrise glow, the sun, the moon and the stars. Give all six faces of a cube as full texture paths, laid out as the cube unfolds: `up` meets the top edge of `north`, `down` its bottom edge, `west` sits to its left and `east` to its right, with `south` past `east`. Or give `panorama` alone instead, one 2:1 image wrapped around the whole sky: its left edge faces north and it runs clockwise through east, south and west, its top row is straight up and its bottom row straight down. A skybox with a face missing and no panorama is left out, with an error in the log.

`aurora` hangs glowing curtains low over the northern sky at night. They ripple slowly, fade in as the sun sets, and are gone by day and in rain. `color` is the color at their foot and `topColor` the one they fade into at the top.

`rainbow` shows a rainbow opposite the sun once rain stops in the daytime. It fades out over the two minutes after the rain ends, and a new shower clears it.

The skybox, the aurora and the rainbow can each wait for research, as a [body](#the-sky-renderer) can. Give it `gate`, the name of a [gate](06-the-world-2.md#gates), and it shows only once that gate is open for the player. For the rainbow, write an object in place of `true`.

```json
{
  "sky": {
    "aurora": { "gate": "research_aurora" },
    "rainbow": { "gate": "research_rainbow" }
  }
}
```

No vanilla key gives a dimension its own sky images, an aurora or a rainbow, so these work the same on every version.

| Key                  | Required | Value                              | Default  | What it does                                                                                                                                                      |
| -------------------- | -------- | ---------------------------------- | -------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `skybox.<face>`      | no       | texture path                       | none     | One cube face: `up`, `down`, `north`, `east`, `south` or `west`. Give all six                                                                                     |
| `skybox.panorama`    | no       | texture path                       | none     | One image wrapped around the whole sky, used in place of the faces                                                                                                |
| `skybox.yaw`         | no       | float, degrees                     | `0`      | Turns the skybox clockwise as seen from above                                                                                                                     |
| `skybox.pitch`       | no       | float, degrees                     | `0`      | Tips the skybox about the east-west axis                                                                                                                          |
| `skybox.roll`        | no       | float, degrees                     | `0`      | Tips the skybox about the north-south axis                                                                                                                        |
| `skybox.spin`        | no       | float, degrees per second          | `0`      | Keeps turning the skybox about its own pole, after pitch and roll                                                                                                 |
| `skybox.flip`        | no       | `horizontal`, `vertical` or `both` | none     | Mirrors the whole skybox the same way: `horizontal` left to right, `vertical` top to bottom, `both` both ways. Any other value logs a warning and draws no mirror |
| `skybox.followsTime` | no       | boolean                            | `false`  | `true`: the skybox wheels through the day with the stars. `false`: it does not                                                                                    |
| `aurora.color`       | no       | hex color                          | `40FF90` | Color at the foot of the curtains                                                                                                                                 |
| `aurora.topColor`    | no       | hex color                          | `8040FF` | Color at the top, where the curtains fade out                                                                                                                     |
| `aurora.yaw`         | no       | float, degrees                     | `0`      | Turns the curtains clockwise as seen from above. `0` is north                                                                                                     |
| `rainbow`            | no       | boolean or object                  | `false`  | `true` or an object: show a rainbow after rain. `false`: no rainbow                                                                                               |
| `skybox.gate`        | no       | gate name                          | none     | Hides the skybox from each player until this gate is open for them. A name no gate has shows it and logs an error                                                 |
| `aurora.gate`        | no       | gate name                          | none     | The same for the aurora                                                                                                                                           |
| `rainbow.gate`       | no       | gate name                          | none     | The same for the rainbow                                                                                                                                          |

### The `physics` block

*dimensions*

| Key            | Required | Value          | Default           | What it does                                                            |
| -------------- | -------- | -------------- | ----------------- | ----------------------------------------------------------------------- |
| `gravity`      | no       | float, above 0 | `1.0`             | Fall acceleration here, as a multiplier of vanilla. `0.17` is moon-like |
| `fallDamage`   | no       | float, above 0 | `1.0`             | Fall damage here, as a multiplier                                       |
| `arrowGravity` | no       | float, above 0 | follows `gravity` | How fast arrows drop here, as a multiplier                              |

These are the same multipliers as [World physics](11-reference.md#world-physics), set on the dimension. A world template's `dimension=value` line for this dimension still wins; a bare world template value covers only dimensions that set nothing of their own. On a [Galacticraft body](#galacticraft-bodies) Galacticraft applies them.

### Darkness damage

*dimensions*

```json
{
  "darkDamage": { "damage": 2.0, "interval": 100, "brightness": 0.05, "immunity": "minecraft:night_vision", "immuneItems": [ "mypack:miner_helmet", "#itemLamp" ], "immuneTeams": [ "miners" ] }
}
```

A player standing where the light is at or below `brightness` takes `damage` every `interval` ticks. Players in creative or spectator mode are left alone, and so is everyone when the Grue mod is installed. Grue then hunts in the dark instead; add the dimension's id to Grue's own dimension whitelist. `brightness` is the light the player stands in, from 0 to 1: with `ambientLight` at `0`, `0.05` means about light level 2 or lower. The damage ignores armor, and the server alone works it out, so players without the mod still take it.

| Key                      | Required | Value                         | Default | What it does                                                                                                                                            |
| ------------------------ | -------- | ----------------------------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `darkDamage.damage`      | no       | float, above 0                | `2.0`   | Health taken per hit. `2.0` is a heart                                                                                                                  |
| `darkDamage.interval`    | no       | int, ticks, 1 or more         | `100`   | Ticks between hits. `100` is 5 seconds                                                                                                                  |
| `darkDamage.brightness`  | no       | float, 0 to 1                 | `0.05`  | Hurts at this light or darker                                                                                                                           |
| `darkDamage.immunity`    | no       | potion name                   | none    | A player with this effect takes no darkness damage. Same as [exposure](05-creatures-and-hazards-2.md#exposures) `immunity`                              |
| `darkDamage.immuneItems` | no       | list of item names            | none    | A player wearing or holding any one of these (armor slots, both hands and the Baubles slots) takes no darkness damage. A name may also be `#ore` or `*` |
| `darkDamage.immuneTeams` | no       | list of scoreboard team names | none    | Members of these teams take no darkness damage                                                                                                          |

### Sky events

*dimensions*

```json
{
  "skyEvents": [
    { "type": "star", "chance": 0.3, "per": "player_minute", "night": true, "item": "mypack:fallen_star",
      "height": [32, 64], "sound": "mypack:star_fall", "trail": "fireworksSpark" },
    { "type": "meteor", "chance": { "day": 0.004, "night": 0.007 }, "graceDays": 10, "radius": 1000,
      "keepOff": { "chunks": 14, "ticks": 12000 }, "block": "minecraft:magma", "trail": "flame",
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

A meteor is a falling block that streaks down and strikes: it explodes, leaves a structure and can bring creatures with it. It lands within `radius` blocks of the player the roll was made for. If that spot is out of loaded land, the meteor waits and strikes the first time the spot is loaded, so meteors also land where nobody is; `locateAs` makes every meteor findable with `/locate <name>`, waiting ones included. `keepOff` stops a second meteor from landing near a recent one. No meteors fall during the world's first `graceDays` days. A meteor in the air when the server stops, or when its area unloads, is saved with the world and carries on falling, with its trail, when the area is loaded again; what it does on impact is decided when it is rolled. Meteors are ordinary falling blocks, particles, explosions and chat text, so players without the mod see them too, as long as `block` is a vanilla block.

| Key                                 | Required | Value                                              | Default           | What it does                                                                                                                   |
| ----------------------------------- | -------- | -------------------------------------------------- | ----------------- | ------------------------------------------------------------------------------------------------------------------------------ |
| `skyEvents[].type`                  | yes      | `star`, `meteor`                                   | none              | The kind of event. Entries of another type are ignored                                                                         |
| `skyEvents[].item`                  | yes      | item id                                            | none              | The item that falls. Stars only                                                                                                |
| `skyEvents[].chance`                | no       | float, 0 to 1, or { "day": float, "night": float } | `0.3`             | Chance per player each time. `1` is every time. The object form gives a chance by day and one by night                         |
| `skyEvents[].per`                   | no       | `player_minute`                                    | `player_minute`   | How often the chance is rolled: once a minute for each player                                                                  |
| `skyEvents[].night`                 | no       | boolean                                            | `false`           | `true` lets the event happen only at night (a day chance of 0)                                                                 |
| `skyEvents[].height`                | no       | `[min, max]`, 1 to 256                             | `[32, 64]`        | Blocks above the player where a star appears, or above the ground where a meteor appears                                       |
| `skyEvents[].sound`                 | no       | sound id                                           | none              | Sound played near the player when a star falls, or where a meteor strikes                                                      |
| `skyEvents[].trail`                 | no       | particle name                                      | none              | Particle left along the fall, such as `fireworksSpark`                                                                         |
| `skyEvents[].lightBlock`            | no       | block id                                           | none              | Stars only. A block set in the air cell where a dropped star lies or falls, and cleared when it moves on or is gone, for light |
| `skyEvents[].afterVisit.dimension`  | no       | dimension name or id                               | none              | Once any player has visited this dimension, `afterVisit.chance` replaces `chance`. Required when `afterVisit` is given         |
| `skyEvents[].afterVisit.chance`     | no       | float, 0 to 1, or { "day": float, "night": float } | the event's own   | The chance used after the visit. `night` set to `true` on the event still zeroes the day value                                 |
| `skyEvents[].graceDays`             | no       | whole number, 0 or more                            | `0`               | Meteors only. Days at the start of the world when no meteor falls                                                              |
| `skyEvents[].radius`                | no       | whole number, 0 to 100000                          | `128`             | Meteors only. Blocks from the player where the meteor may land                                                                 |
| `skyEvents[].block`                 | no       | block id                                           | `minecraft:magma` | Meteors only. The block that falls                                                                                             |
| `skyEvents[].keepOff.chunks`        | no       | whole number                                       | `0`               | Meteors only. No other meteor lands within this many chunks of this one. `0` is off                                            |
| `skyEvents[].keepOff.ticks`         | no       | whole number                                       | `0`               | Meteors only. How long `keepOff.chunks` holds, in ticks                                                                        |
| `skyEvents[].structures`            | no       | array of objects                                   | none              | Meteors only. Structures left at the impact, one picked by weight, centered on the impact point                                |
| `skyEvents[].structures[].template` | yes      | structure template id                              | none              | The structure                                                                                                                  |
| `skyEvents[].structures[].weight`   | no       | whole number, 1 or more                            | `1`               | How likely it is picked                                                                                                        |
| `skyEvents[].explosion`             | no       | float, 0 to 16                                     | `0`               | Meteors only. Strength of the explosion at the impact (TNT is 4). `0` is none                                                  |
| `skyEvents[].summons`               | no       | array of objects                                   | none              | Meteors only. Creatures that appear at the impact                                                                              |
| `skyEvents[].summons[].entity`      | yes      | entity id                                          | none              | The creature                                                                                                                   |
| `skyEvents[].summons[].min`         | no       | whole number, 0 to 64                              | `1`               | Fewest that appear                                                                                                             |
| `skyEvents[].summons[].max`         | no       | whole number, 0 to 64                              | `min`             | Most that appear                                                                                                               |
| `skyEvents[].message`               | no       | text                                               | none              | Meteors only. Chat line sent to every player in the dimension at the impact                                                    |
| `skyEvents[].locateAs`              | no       | name                                               | none              | Meteors only. Name `/locate` finds the meteor under                                                                            |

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

| Key                               | Required | Value                 | Default         | What it does                                                                                                                                     |
| --------------------------------- | -------- | --------------------- | --------------- | ------------------------------------------------------------------------------------------------------------------------------------------------ |
| `dayLength`                       | no       | int, ticks            | `24000`         | How long one day and night lasts here. The moon phase still turns once every 24000 ticks                                                         |
| `windows[].from`                  | yes      | int, 0 to 24000       |                 | Time of day the window begins                                                                                                                    |
| `windows[].to`                    | yes      | int, 0 to 24000       |                 | Time of day it ends                                                                                                                              |
| `windows[].sky.fogDensity`        | no       | float, 0 to 1         | the dimension's | [`fogDensity`](#the-sky-block) during the window                                                                                                 |
| `windows[].sky.fogColor`          | no       | hex color or `sample` | the dimension's | [`fogColor`](#the-sky-block) during the window                                                                                                   |
| `windows[].sky.sun.color`         | no       | hex color             | the dimension's | [`sun.color`](#the-sky-renderer) during the window                                                                                               |
| `windows[].sky.sun.auraColor`     | no       | hex color             | the dimension's | [`sun.auraColor`](#the-sky-renderer) during the window                                                                                           |
| `windows[].weather.precipitation` | no       | `false`               | the dimension's | `false`: rain and storms die away and hold off for the window                                                                                    |
| `windows[].weather.alwaysRain`    | no       | boolean               | the dimension's | `true`: [`alwaysRain`](#the-weather-block) is `true` during the window. `false`: [`alwaysRain`](#the-weather-block) is `false` during the window |

Any other key in a window is ignored with an error in the log, and so is `precipitation: true` or `alwaysRain: true` in a dimension whose `precipitation` is `false`.

### The `weather` block

*dimensions*

| Key                     | Required | Value                  | Default                  | What it does                                                                                                                                                                                                                     |
| ----------------------- | -------- | ---------------------- | ------------------------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `precipitation`         | no       | boolean                | `true`                   | `true`: weather runs as the cycle sets it. `false`: it never rains, snows or storms here                                                                                                                                         |
| `lightning`             | no       | boolean                | `true`                   | `true`: rain and storms come with lightning. `false`: rain and storms come without lightning                                                                                                                                     |
| `snow`                  | no       | boolean                | `true`                   | `true`: snow settles. `false`: snow never settles                                                                                                                                                                                |
| `freeze`                | no       | boolean                | `true`                   | `true`: water freezes over in cold places. `false`: water never freezes over                                                                                                                                                     |
| `alwaysRain`            | no       | boolean                | `false`                  | `true`: it rains here all the time with no clear spells, ahead of any `cycle`. `false`: the `cycle` sets the weather as usual. Left out when `precipitation` is `false`                                                          |
| `cycle.rainTicks`       | no       | int or `[min, max]`    | `[1000, 4600]`           | How long a shower lasts                                                                                                                                                                                                          |
| `cycle.clearTicks`      | no       | int or `[min, max]`    | `[1000, 3000]`           | How long the dry spell between showers lasts                                                                                                                                                                                     |
| `cycle.maxStrength`     | no       | float, above 0 up to 1 | `0.6`                    | The heaviest a shower gets. Each shower drifts between a quarter of this and all of it. During a thunderstorm the rain ignores this and builds to full strength                                                                  |
| `cycle.thunderTicks`    | no       | int or `[min, max]`    | none                     | How long a thunderstorm lasts. Without it the cycle never storms                                                                                                                                                                 |
| `cycle.calmTicks`       | no       | int or `[min, max]`    | `[12000, 180000]`        | How long the calm between storms lasts                                                                                                                                                                                           |
| `cycle.thunderStrength` | no       | float, above 0 up to 1 | `1`                      | How dark a storm gets. Lightning strikes only above `0.9`                                                                                                                                                                        |
| `rain.particle`         | no       | particle name          | `droplet`                | What splashes where rain lands                                                                                                                                                                                                   |
| `rain.sound`            | no       | sound name             | `minecraft:weather.rain` | The sound of the rain                                                                                                                                                                                                            |
| `rain.volume`           | no       | float                  | `0.2`                    | Its loudness, halved when the rain falls above you                                                                                                                                                                               |
| `rain.interval`         | no       | int                    | `3`                      | How rarely the sound plays; higher is sparser, `0` plays it every chance                                                                                                                                                         |
| `rain.color`            | no       | hex color              | `#FFFFFF`                | Tint of the falling rain                                                                                                                                                                                                         |
| `rain.snowColor`        | no       | hex color              | `#FFFFFF`                | Tint of the falling snow                                                                                                                                                                                                         |
| `rain.colorMode`        | no       | `multiply` or `solid`  | `multiply`               | How `rain.color` meets the rain texture: `multiply` tints the gray-blue streaks, so bright colors come out dark; `solid` draws the streaks in `rain.color`, keeping their shape and transparency; night light still darkens them |
| `rain.angle`            | no       | float, 0 to 180        | `0`                      | Degrees from straight down: `90` blows sideways, `180` rises straight up. It is drawn leaning at most 75 degrees                                                                                                                 |
| `rain.heading`          | no       | float, degrees         | `0`                      | Which way it blows: `0` south, `90` west, `180` north, `270` east                                                                                                                                                                |
| `rain.splashColor`      | no       | hex color              | untinted                 | Tint of the splashes where rain lands. Without it they are not tinted                                                                                                                                                            |
| `rain.splashUpward`     | no       | boolean                | `false`                  | `true`: rain that rises (`angle` over `90`) still splashes on the ground and plays its sound. `false`: rising rain does not splash or play its sound                                                                             |
| `wind.gust`             | no       | float, 0 to 90         | `15`                     | Degrees a gust adds to `angle` at its peak, never past level                                                                                                                                                                     |
| `wind.every`            | no       | int or `[min, max]`    | `[200, 600]`             | Ticks from one gust to the next                                                                                                                                                                                                  |
| `wind.swing`            | no       | float, 0 to 180        | `30`                     | Degrees a gust swings `heading` to either side                                                                                                                                                                                   |

A `wind` block makes the rain gusty. Now and then a gust leans it up to `gust` degrees further and swings its heading up to `swing` degrees to one side, rising and dying away within four seconds; the gusts come `every` ticks apart. Rain and snow lean with it, and the dimension's ambient particles drift the way the rain leans, with or without gusts. A `wind` block without a `rain` block gives the rain its defaults.

Other dimensions share the overworld's rain. A `cycle` gives this one weather of its own: showers come and go on the timings above, whatever the overworld is doing. With `thunderTicks` it storms as well, on timings of its own; a storm that meets a shower brings the shower to full strength, darkens the sky and, with `lightning` set to `true`, brings lightning. `weatherCeiling` in a [world template](#world-templates) still caps how high rain reaches. A [time window](#the-time-block) with `precipitation: false` keeps rain to the rest of the day: a shower already falling dies away over a few seconds and the weather waits until the window ends, and one with `alwaysRain` makes it pour for its part of the day.

A `rain` block changes how rain and snow look and sound here, with or without a `cycle`; without one they look and sound as vanilla's. It works the same on a Galacticraft planet or moon.

### The `ambience` block

*dimensions*

| Key              | Required | Value               | Default          | What it does                                                                                                                                                                                          |
| ---------------- | -------- | ------------------- | ---------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `music`          | no       | sound name          | none             | Music played here in place of the usual tracks, in creative too. Arriving cuts the old track short                                                                                                    |
| `musicDelay`     | no       | int or `[min, max]` | `[12000, 24000]` | Ticks of quiet between two tracks                                                                                                                                                                     |
| `loopSound`      | no       | sound name          | none             | A sound that loops for as long as you are here, fading in as you arrive and out as you leave                                                                                                          |
| `ambientSound`   | no       | sound name          | none             | A sound played now and then, the way modern biomes add their own. Sent by the server to that player alone                                                                                             |
| `soundChance`    | no       | 0.0 to 1.0          | `0.0111`         | The chance each tick that `ambientSound` plays                                                                                                                                                        |
| `particle`       | no       | particle name       | none             | A particle drifting in the air around you, one of the game's particle names such as `depthsuspend`, `townaura`, `reddust` or `mobSpellAmbient`                                                        |
| `particleChance` | no       | 0.0 to 1.0          | `0.00625`        | Its density, counted the way modern biomes count it: each tick about 667 spots within 16 blocks and 667 more within 32 are tried, and each that is not a full block shows the particle at this chance |
| `particleColor`  | no       | hex color           | none             | The tint of a particle that takes one: `reddust`, `mobSpell` and `mobSpellAmbient`                                                                                                                    |

An `ambience` block gives the dimension its own music, sounds and drifting particles, the way a modern biome has them. The Particles video setting thins the particles as it does vanilla's, and the game's cave sounds still play.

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
        "crops": 2.0, "saplings": 2.0, "mushrooms": 2.0, "grass": 2.0, "animals": 2.0, "breeding": 2.0,
        "byBlock": { "minecraft:wheat": 4.0, "minecraft:melon_stem": 0.0, "#treeSapling": 0.5 },
        "tooltip": "here",
        "waiver": { "blocks": ["minecraft:glass", "#blockGlass"], "within": 6, "scale": 1.0, "kinds": ["crops", "saplings"], "clear": false },
        "water": { "within": 4, "fluids": ["minecraft:water"], "scale": 0.0, "farmland": true },
        "sneak": { "chance": 0.25, "radius": 3, "height": 1, "blocks": ["minecraft:wheat", "#treeSapling"], "except": ["minecraft:carrots"], "mode": "bonemeal", "ticks": 1, "hunger": 1, "cooldown": 10, "most": 64, "particles": true, "sound": false, "gameModes": ["survival", "adventure"], "items": ["minecraft:wooden_hoe"], "equipment": { "head": "minecraft:leather_helmet" }, "enchantment": "minecraft:unbreaking", "damage": 1, "grass": false, "toggle": true }
      }
    },
    "bloodmoon": {
      "layered": true,
      "fade": 100,
      "sky": { "skyColor": "#5A1010", "fogColor": "#401010" },
      "mobs": [
        { "entities": ["minecraft:skeleton"], "effectPool": { "chance": 0.45, "effects": [{ "potion": "minecraft:speed", "weight": 3 }, { "potion": "minecraft:strength", "weight": 3 }, { "potion": "minecraft:regeneration", "weight": 2 }, { "potion": "minecraft:invisibility" }] } },
        { "entities": ["#monster", "minecraft:zombie"], "except": ["minecraft:husk"], "health": 2.0, "damage": 1.5, "speed": 1.2, "fireImmune": true, "vanish": true, "effects": [{ "potion": "minecraft:resistance", "amplifier": 1 }], "equipment": { "head": { "item": "minecraft:iron_helmet", "dropChance": 0.0 }, "mainhand": { "item": "minecraft:iron_sword" } } },
        { "entities": ["minecraft:wolf"], "targets": ["minecraft:player"] }
      ]
    },
    "bounty": {
      "loot": { "minecraft:entities/cow": "mypack:entities/rich_cow", "minecraft:chests/simple_dungeon": "mypack:chests/bounty" },
      "trades": [{ "profession": "minecraft:farmer", "career": "farmer", "level": 1, "buy": { "item": "minecraft:wheat", "min": 10 }, "sell": { "item": "minecraft:emerald" } }]
    },
    "longnight": {
      "rules": { "dayLength": 48000, "weather": "thunder", "difficulty": "hard", "sleep": false, "weatherSpeed": 2.0, "localDifficulty": 4.0, "wakeAt": 1000 }
    },
    "eclipse": {
      "rules": { "daylight": 0.0 },
      "spawning": { "minDistance": 16 }
    },
    "deepwinter": {
      "rules": { "snow": { "place": "any", "freeze": "any", "whenDry": true } }
    },
    "thaw": {
      "rules": { "snow": { "melt": "always", "meltChance": 0.25, "meltBlocks": ["minecraft:snow_layer", "minecraft:ice"] } }
    },
    "spring": {
      "rules": { "snow": { "chill": 0.7, "melt": "always", "meltArea": "loaded", "meltChance": 4 }, "thunderSpeed": 2.0 }
    },
    "siege": {
      "raids": { "every": 72000, "start": "mypack:raid", "waves": 2.0, "points": 2.0 }
    },
    "desertheat": {
      "biomes": ["minecraft:desert"],
      "sky": { "skyColor": "#E0A050", "fogColor": "#D8B070" }
    },
    "market": {
      "structures": ["Village", "plot:mypack:smithy"],
      "spawning": { "monsterCap": 0 }
    }
  }
}
```

`environments` gives the dimension other looks to switch to while the game runs. Each one is a set of `sky` and `ambience` keys laid over the dimension's own: a key it leaves out keeps the dimension's value, an object such as `sun` or `aurora` merges with the dimension's, and a list such as `cloudLayers` or `bodies` replaces it. Setting `sun`, `moon`, `bodies` or `stars` brings in the [sky renderer](#the-sky-renderer), and `renderSky`, `renderClouds` and `renderWeather` turn the vanilla ones off and on again. An environment can also give [time `windows`](#the-time-block), which come ahead of the dimension's own where they overlap. It cannot change `dayLength` there: a `time.dayLength` in an environment is ignored with an error in the log, and `rules.dayLength` below is the key for that.

`/rdplserver environment <dimension> <name>` switches the dimension to an environment, and `default` switches it back to its own look; `/rdplserver environment` lists every dimension that has environments and the one each is using. It needs permission level 2, so a function can run it: a [card rule's](08-game-modes.md#cards) `runs`, a scoring turn or round, a raid or a command block can change the sky that way, at a time of day, on a day, after a stretch of play or on any other trigger. The dimension is the number in its `id`. The environment in use is saved with the world, so a restart keeps it, and the server sends it to each player as they join and to everyone when it changes. [Time windows](#the-time-block) still apply on top of it.

An environment with `layered` set to `true` does not replace the whole-dimension environment in use, such as a season: it is turned on beside it, like one with `biomes`, and covers the whole dimension or its `biomes`. Keys it leaves out fall through to the environment under it, so a blood moon that gives only a `skyColor` keeps the season's tint, and one that gives only `crops` keeps the season's `saplings`. `fade` is a number of ticks over which fog density, fog color and sun color ease in when the environment turns on and ease out when it turns off; the default `0` changes them at once.

An environment with `biomes` covers only those biomes. `/rdplserver environment <dimension> <name>` turns it on alongside whatever the whole dimension uses, and `/rdplserver environment <dimension> <name> off` turns it off again; `off` on the environment the whole dimension uses switches the dimension back to its own look. Several can be on at once, and where their biomes overlap, the one turned on last wins. A player standing in one of its biomes sees it, and everywhere else the dimension looks as before. Every environment in use is listed, saved and sent the same way.

An environment can also name `structures`, beside or instead of `biomes`, with the same entries as a [card rule's](08-game-modes.md#cards) `structures`: `Village`, `Temple` and the other game structures, a pack's own structure name, or `plot:<id>` for a village plot of a pack. It then covers only the places inside one of those structures, and with both `biomes` and `structures` only the places that meet both. The answer for a block is worked out once and kept until the world's villages change or the server restarts. Only the server keys (`spawning`, `growth`, `mobs`, `loot`, `trades`, `rules` and `raids`) follow `structures`; `sky` and `ambience` of such an environment are not shown by place, since the client does not know the structures.

An environment can also carry a `spawning` block, which changes natural spawning in the dimension while the environment is on. Its rate and cap keys have the names and meanings of [Spawning](09-control-2.md#spawning) and replace the world's and the biomes' values. `weights` scales how often a named mob is picked, so `10` makes it ten times as likely and `0` stops it from spawning on its own. With `biomes` the block applies only there, and where several environments overlap, the one turned on last decides, as for the sky. A cap counts the mob kind across the whole dimension, as vanilla does, but holds new spawns back only where the block applies. A key the block leaves out keeps the usual value. Switching the environment off ends all of this at once: mobs that already spawned stay. The rates apply wherever the world's spawn rates apply, spawner mobs included; the caps and weights touch only natural spawning, and eggs and commands are never affected.

An environment can also carry a `growth` block, which speeds up or slows down growth in the dimension while the environment is on. `crops` covers crops, stems, cocoa, nether wart, sugar cane, cactus, chorus flowers and any modded plant that grows through Forge's crop event; `saplings` covers saplings growing into trees; `animals` covers how fast baby animals grow up; `breeding` covers how soon animals that have bred are ready to breed again, and at `0` fed animals no longer have young. Each is a multiplier from `0` to `100`: `1` is the usual speed, `0.5` half, `2` twice, and `0` stops it. Above 1 a plant gets extra growth chances each time the game picks it to grow, so light, soil and water still count. Bone meal, feeding and commands are never affected. With `biomes` the block applies only there, and where several environments overlap, the one turned on last decides, as for the sky. A key left out keeps the usual speed. Switching the environment off restores the usual speed at once; what already grew stays.

Inside `growth`, `byBlock` sets the speed for one crop or sapling block, or for a group, in place of the `crops` or `saplings` value: a block id such as `minecraft:wheat`, or `#name` for an ore dictionary name such as `#treeSapling`, with a number from `0` to `100`. A block id beats a `#name`, and where two `#name` entries match, the one written first wins. A `#name` is looked up the first time it is needed and matches the blocks of the items in that ore dictionary entry; a seed's ore name, such as `#cropWheat`, reaches the crop it plants. `tooltip` shows the speed on a seed, a sapling or a crop's item: `here` gives the speed in the environment the holder stands in, `year` adds a line for every season of the dimension, and `off`, the default, shows nothing. `waiver` lifts the speed for plants with a listed block above them, such as glass over a winter crop: while one of its `blocks` lies within `within` blocks straight above the plant, the plant grows at `scale` in place of the environment's speed, for the `kinds` it names. With `clear` set to `true`, no block between the plant and the listed block may be fully opaque, so a roof of stone slabs in between ends the waiver. Animals and breeding never use `byBlock` or `waiver`.

`water` makes the plants it covers need a listed fluid nearby. Without `blocks`, it covers every crop and stem block, pack crops included, and every sapling block, pack saplings included; cactus, sugar cane, nether wart, chorus, cocoa and other mods' plants are covered only when `blocks` names them, and `except` takes blocks out again. A plant counts as watered when a block of one of the `fluids` lies within `within` blocks sideways and `height` layers above or below it, found by Forge fluid name, so `mymod:molten` looks up the fluid `molten`; flowing water counts as its source, and `flowing: false` counts only source blocks. `shape` is `box` or `diamond`. While no water is found, the plant's speed, from the environment, `byBlock` or `waiver`, is multiplied by `scale`: `0`, the default, stops it and `0.25` grows it at a quarter. `farmland` counts a hydrated farmland block under the plant as water, and `rain` counts rain falling on the plant; with `waiver` set to `true`, a plant under the environment's own `waiver` needs no water. With `bonemeal` set to `true`, bone meal on a covered plant without water is refused and not used up. With `breaks` set to `true`, a covered plant without water pops off and drops its loot the next time the game picks it to grow, in place of only not growing. Plants in chunks that are not loaded are never held back or broken. RDPL never makes vanilla crops waterlogged, so a plant standing in water is no key. Dynamic Trees saplings grow by their own code, so `water` never changes their growth and never breaks them; one listed in `blocks` is affected by `bonemeal` only. With `tooltip` set to `true`, a seed or sapling shows whether water is found where the holder stands.

Inside `growth`, `sneak` makes a player's crouch grow the plants around them. Each time a player starts crouching on the ground, every plant within `radius` blocks sideways and `height` blocks up or down has `chance` of growing, as many as `most` plants, nearest first. With `mode` `bonemeal` a plant grows as if it had been given bone meal, whatever the light; with `tick` it gets `ticks` random ticks (one by default), which still follow the light and the other growth rules and usually moves it less. With `mode` `auto` a plant that takes bone meal grows that way and any other plant that ticks randomly (sugar cane, cactus, a ripe stem) gets `ticks` random ticks, up to 16, which is also how many random ticks `tick` mode gives. Without `blocks`, the plants are crops, stems, cocoa, nether wart and saplings (Dynamic Trees saplings included); `blocks` replaces that with a list of block ids or `#name` (an ore dictionary name such as `#treeSapling`), and `except` lists blocks that never grow even when `blocks` or the default would take them. A plant whose growth speed in this environment is `0`, through `crops`, `saplings`, `byBlock` or a `waiver`, does not grow from a crouch; other speeds do not change it. `hunger` makes each crouch that grew something cost that many food points, taken straight off the food level, and a crouch is ignored while the player's food level is below it; creative players pay nothing. `cooldown` is the least number of ticks between two crouches of one player that count, so holding the key or tapping it fast grows nothing extra. `particles` shows the bone meal sparkle on each plant that grew, `sound` adds a grass sound (1.12.2 has no bone meal sound), and `gameModes` limits which game modes count; spectators never do. `items` makes a crouch count only while the player holds a matching item in either hand, `equipment` only while every listed slot holds a match, and `enchantment` also needs each of those items to carry that enchantment; `damage` takes that much durability from each of those items for every plant that grew, and a creative player's items take none. `grass` lets a player holding a grass block in the off hand turn dirt in range into grass, at `chance`. `toggle` lets each player switch the effect off and on for themselves with `/rdplserver sneak off` and `/rdplserver sneak on` (no word flips it); the choice is remembered, and the command only reports that it is off where `toggle` is not `true`. `radius` can reach 16, and a larger box costs more, so `most` still caps the plants grown per crouch. It only works on a server or an integrated server, and a fake player (a machine acting as a player) never counts.

An environment can also carry a `mobs` block, which changes mobs in the dimension while it is on, for an event such as a blood moon. `entities` names the mobs it changes by id, or by kind with `#monster`, `#creature`, `#ambient`, `#water_creature` or `#skeleton`, and covers every monster when left out. `except` names mobs the block leaves alone, in the same form, and only a mob that `entities` covers is affected by it. `fireImmune` set to `true` stops the mobs burning, from sunlight, fire or lava, for as long as the environment is on. `mobs` can also be a list of such objects, each with its own `entities`; a mob takes the first object in the list that covers it. `health`, `damage` and `speed` multiply the mob's maximum health, its melee attack damage and its walking speed; a mob's current health scales with its maximum. `equipment` gives each mob an item in a slot it has empty, with the chance it drops on death. Which environment a mob takes is decided where it stands when it spawns or is loaded, and again for every loaded mob whenever an environment is switched, with `biomes` and overlaps as for the sky. A mob keeps the change while that environment stays on, through a restart. When the environment is switched off, its health, damage and speed go back, and gear the environment gave goes away if the mob still holds it. `effects` gives each mob potion effects for as long as the environment is on, each a `potion` id and an `amplifier` (0 is level I), with no particles; a mob that already has that potion keeps its own, and undead mobs take no regeneration or poison. They go away when the environment is switched off. `effectPool` works like `effects`, but each mob gets at most one effect, picked at random from the pool, and its `chance` decides whether the mob gets one at all. With `vanish` set to `true`, the mobs vanish without drops when the environment is switched off, or when one loads after it ended, as a despawn would: a mob that never despawns, such as one named with a name tag or one that picked up an item, stays and goes back to normal instead. `targets` lists entity ids the mobs hunt while the environment is on, `minecraft:player` included, so a wolf with `"targets": ["minecraft:player"]` turns on players with red eyes. Only a walking mob with an attack of its own, such as a wolf, spider or zombie, acts on it, and a tamed one never does. When the environment is switched off the mob gives up the hunt, and a wolf calms down. Arrows, fireballs and explosions keep their damage, and players are never changed.

An environment can also carry a `loot` block, which swaps one loot table for another while the environment is on: mob drops, fishing, advancement rewards and the chests and minecart chests a world generates. A chest is filled the first time it is opened, so the environment on at that moment decides what is in it. Map a table to `minecraft:empty` to drop nothing. A `trades` block lists trades in the form of [Trades](04-crafting-loot-and-trade.md#trades); a villager whose profession it names offers those trades, up to its level, instead of its own while the environment is on, and gets its own back when it is switched off. Each villager keeps both: trades made, sold-out offers and restocks carry on where they were when the environment comes back, through a restart. Give level 1 trades for every profession you list, or a new villager of that profession has nothing to offer. Wandering traders are never changed. With `biomes` and overlaps, as for the sky.

An environment can also carry a `rules` block, which changes how the world runs while it is on. `dayLength` stretches the day as [`time.dayLength`](#the-time-block) does, `weather` holds the weather at `clear`, `rain` or `thunder`, and `weatherSpeed` makes the dimension's weather come and go faster or slower, `0` holding it as it is; `thunderSpeed` does the same for the calm between thunderstorms alone, so `2` brings storms about twice as often and `0` lets none begin, while a storm already on runs its course. Put it in each season's environment to give every season its own thunder: a season environment that covers the whole dimension sets it for that season, while one limited by `biomes` cannot hold it; without a `weather.cycle` it speeds the overworld's weather, which the other dimensions share. `difficulty` replaces the world's difficulty here, ahead of `worldDifficulty`, and `localDifficulty` sets the local difficulty, from `0` to `6.75`, which decides how often mobs spawn with armor or pick up items. With `sleep` set to `false` nobody can sleep, and anyone asleep wakes up; `wakeAt` sets the time of day a night's sleep ends, which moves the clock only in the overworld, as vanilla's skip does. `daylight` scales how bright the server takes the sun to be, from `0` to `1`: at `0` the server treats the day as night, so undead stop burning, monsters spawn on the surface, beds can be used and daylight sensors fall to their night output. Set `sleep` to `false` in the same `rules` to keep beds closed. The sky players see is unchanged; darken it with the environment's `sky` keys. `sleep`, `localDifficulty` and `snow` follow `biomes` and overlaps as for the sky; the other keys cover the whole dimension, so an environment with `biomes` that gives one is logged and the key ignored. A `weather` of `rain` or `thunder` in a dimension whose `precipitation` is `false` is logged and ignored too. Switching the environment off restores everything at once; the weather fades back over a few seconds.

Inside `rules`, `snow` decides where snow settles and where water freezes over while the environment is on. `place` and `freeze` each take one of four values. `default` keeps the dimension's `weather.snow` or `weather.freeze` and vanilla's cold-biome test. `biome` keeps the cold-biome test but ignores a `false` in the dimension's `weather` block. `any` lets every biome take snow or ice, however warm, and also ignores that `false`. `never` stops it. `chill` lowers the temperature of every biome by that much for snow and ice, after the height has lowered it as in vanilla, so a modded biome snows in winter without being listed. Vanilla snows below 0.15: plains are 0.8, a forest 0.7, a taiga 0.25, so a `chill` of 0.7 snows on plains while 0.5 snows only on high ground there. Snowflakes then fall in place of rain. A large `chill` snows on deserts and other dry biomes as well. Snow still settles only while it rains, and water freezes in clear weather too, as in vanilla; open sky, block light under 10 and ground that snow can rest on are still needed. With `whenDry`, snow also settles without rain, around each player, in the area where the game ticks blocks, at about the rate rain would lay it. `melt: always` thaws the blocks in `meltBlocks` at the top of each column in that same area, whatever the light or the biome. A snow layer loses one layer at a time, and ice turns to water, or vanishes where the dimension's `waterVaporizes` is `true`. Any other block in the list, such as `minecraft:snow`, is removed. With `meltArea: loaded` the thaw covers every loaded chunk of the dimension, with or without a player near, in place of the area around players; it never thaws a column next to a chunk that is not loaded. `meltChance` is how fast a column thaws: at `1` about as often as rain would add a layer to it, up to `16` for sixteen times that, and the default is sixteen times slower. With `melt: always`, `whenDry` does nothing. Nothing is saved: when the environment switches off the thaw stops where it is, and whatever has already melted or settled stays.

An environment can also carry a `skyEvents` list, which replaces the dimension's [sky events](#sky-events) while the environment is on; an empty list turns them off.

An environment can also carry a `raids` block, which changes [raids](08-game-modes.md#raids) in the dimension while it is on. With `every`, each player keeps a count of the ticks they spend where the environment is on. Once it reaches `every`, one of the raids named in `start` begins at them, as if they carried its `omen`: in the village they are in, or around them when the raid has `anywhere`. If the raid cannot begin there, the count stays full and the clock tries again every second. Any raid that begins sets the count back to 0 for every player within its `reach`, so `every` is the shortest time between raids. `waves` and `points` multiply the number of waves and the points of every raid that begins under the environment, the omen's and `/rdplserver raid`'s included. Both are rounded, and a raid always has at least one wave; past the end of a raid's own list, its last wave comes again. A raid keeps the waves and points it began with, even when the environment switches off, and they are saved with it. With `biomes`, the clock is judged where the player stands, and waves and points at the raid's center. Where several environments overlap, the one turned on last decides. The count pauses wherever no environment gives `every`, and it is saved with the player, one count per dimension.

| Key                                                    | Required      | Value                                       | Default                                     | What it does                                                                                                                                                                                                                                                                                                                                                                                                                           |
| ------------------------------------------------------ | ------------- | ------------------------------------------- | ------------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `environments.<name>`                                  | no            | object                                      | none                                        | One environment. Its name is one word, any but `default`                                                                                                                                                                                                                                                                                                                                                                               |
| `environments.<name>.biomes`                           | no            | list of biome names                         | every biome                                 | Biome names such as `minecraft:desert`, or `#TYPE` for a Forge biome type such as `#SNOWY`. The environment then covers only these biomes                                                                                                                                                                                                                                                                                              |
| `environments.<name>.layered`                          | no            | true or false                               | `false`                                     | `true`: turned on, the environment does not take the place of the season or other whole-dimension environment in use, it lies over it. A key it leaves out, a `sky` or `ambience` key, a `growth` or `spawning` key, or a whole `mobs`, `loot`, `trades` or `raids` block, keeps the lower environment's value. It covers the whole dimension, or its `biomes`. `rules` of a layered environment follow the rules of one with `biomes` |
| `environments.<name>.fade`                             | no            | whole number of ticks, 0 to 1200            | `0`                                         | Ticks the sky takes to ease in when the environment turns on, and out when it turns off (a layered or biome one fades when the player sees it start or end). Fog density, fog color and sun color fade; every other sky key changes at once. `0` changes it at once                                                                                                                                                                    |
| `environments.<name>.sky`                              | no            | object                                      | none                                        | Keys of [the `sky` block](#the-sky-block), all but those the world sets once as it loads: `hasSkyLight`, `surfaceWorld`, `respawn`, `respawnDimension`, `spawning`, `nether`, `beds`, `waterVaporizes`, `groundLevel`, `movementFactor`, `fixedTime` and `ambientLight`                                                                                                                                                                |
| `environments.<name>.ambience`                         | no            | object                                      | none                                        | Keys of [the `ambience` block](#the-ambience-block)                                                                                                                                                                                                                                                                                                                                                                                    |
| `environments.<name>.time.windows`                     | no            | list of objects                             | none                                        | [Time windows](#the-time-block) added ahead of the dimension's own. No other `time` key can be given here                                                                                                                                                                                                                                                                                                                              |
| `environments.<name>.spawning`                         | no            | object                                      | none                                        | The rate and cap keys of [Spawning](09-control-2.md#spawning), plus `weights` and `minDistance`                                                                                                                                                                                                                                                                                                                                        |
| `environments.<name>.spawning.weights`                 | no            | object of entity id to multiplier           | none                                        | Scales that mob's weight in every spawn list it is in; `0` keeps it from spawning naturally                                                                                                                                                                                                                                                                                                                                            |
| `environments.<name>.spawning.minDistance`             | no            | number, 0 to 128                            | vanilla's 24                                | The closest a mob spawned by the world may appear to a player, in blocks                                                                                                                                                                                                                                                                                                                                                               |
| `environments.<name>.growth`                           | no            | object                                      | none                                        | Speeds for `crops`, `saplings`, `mushrooms`, `grass`, `animals` and `breeding`                                                                                                                                                                                                                                                                                                                                                         |
| `environments.<name>.growth.crops`                     | no            | number, 0 to 100                            | `1`                                         | Crop growth speed; `0` stops it                                                                                                                                                                                                                                                                                                                                                                                                        |
| `environments.<name>.growth.saplings`                  | no            | number, 0 to 100                            | `1`                                         | Sapling growth speed; `0` stops it                                                                                                                                                                                                                                                                                                                                                                                                     |
| `environments.<name>.growth.mushrooms`                 | no            | number, 0 to 100                            | `1`                                         | How fast small mushrooms spread; `0` stops it                                                                                                                                                                                                                                                                                                                                                                                          |
| `environments.<name>.growth.grass`                     | no            | number, 0 to 100                            | `1`                                         | How fast grass blocks spread onto dirt; `0` stops it. Grass in the dark still turns to dirt. Tall grass has no growth of its own: it spreads only by bone meal, so `grass` covers it                                                                                                                                                                                                                                                   |
| `environments.<name>.growth.animals`                   | no            | number, 0 to 100                            | `1`                                         | How fast baby animals grow up; `0` keeps them young                                                                                                                                                                                                                                                                                                                                                                                    |
| `environments.<name>.growth.breeding`                  | no            | number, 0 to 100                            | `1`                                         | How fast the wait after breeding runs out; `0` stops breeding                                                                                                                                                                                                                                                                                                                                                                          |
| `environments.<name>.growth.byBlock`                   | no            | object of block id or `#name` to number     | none                                        | Speed for one crop or sapling block, or for a group, instead of `crops` or `saplings`. A block id beats a `#name`; between two `#name` entries the first written wins; `#name` is an ore dictionary name                                                                                                                                                                                                                               |
| `environments.<name>.growth.tooltip`                   | no            | `"off"`, `"here"`, `"year"`                 | `"off"`                                     | Shows the speed on seeds, saplings and crop items: `here` for the environment the holder stands in, `year` also one line per season                                                                                                                                                                                                                                                                                                    |
| `environments.<name>.growth.waiver`                    | no            | object                                      | none                                        | Replaces a plant's growth speed while a listed block lies above it                                                                                                                                                                                                                                                                                                                                                                     |
| `environments.<name>.growth.waiver.blocks`             | with `waiver` | list of block ids or `#name`                | none                                        | The blocks that count                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `environments.<name>.growth.waiver.within`             | no            | whole number, 1 to 64                       | `8`                                         | How many blocks above the plant are searched                                                                                                                                                                                                                                                                                                                                                                                           |
| `environments.<name>.growth.waiver.scale`              | no            | number, 0 to 100                            | `1`                                         | The speed used instead while the waiver applies                                                                                                                                                                                                                                                                                                                                                                                        |
| `environments.<name>.growth.waiver.kinds`              | no            | list of `crops`, `saplings`                 | both                                        | Which kinds the waiver covers                                                                                                                                                                                                                                                                                                                                                                                                          |
| `environments.<name>.growth.waiver.clear`              | no            | `true` or `false`                           | `false`                                     | `true` needs every block between the plant and the listed block to be less than fully opaque; `false` counts the block whatever lies between                                                                                                                                                                                                                                                                                           |
| `environments.<name>.growth.sneak`                     | no            | object                                      | none                                        | Crouching grows nearby plants; all keys below are optional                                                                                                                                                                                                                                                                                                                                                                             |
| `environments.<name>.growth.sneak.chance`              | no            | number above 0, up to 1                     | `0.25`                                      | Chance a plant grows per crouch                                                                                                                                                                                                                                                                                                                                                                                                        |
| `environments.<name>.growth.sneak.radius`              | no            | whole number, 1 to 16                       | `3`                                         | Blocks each side of the player                                                                                                                                                                                                                                                                                                                                                                                                         |
| `environments.<name>.growth.sneak.height`              | no            | whole number, 0 to 2                        | `1`                                         | Blocks above and below the player's feet                                                                                                                                                                                                                                                                                                                                                                                               |
| `environments.<name>.growth.sneak.blocks`              | no            | list of block ids or `#name`                | crops and saplings                          | The plants that grow (`#name` is an ore dictionary name)                                                                                                                                                                                                                                                                                                                                                                               |
| `environments.<name>.growth.sneak.except`              | no            | list of block ids or `#name`                | none                                        | Blocks that never grow                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `environments.<name>.growth.sneak.mode`                | no            | `"bonemeal"`, `"tick"`, `"auto"`            | `"bonemeal"`                                | Bone meal growth, random ticks, or bone meal where it works and random ticks elsewhere                                                                                                                                                                                                                                                                                                                                                 |
| `environments.<name>.growth.sneak.ticks`               | no            | whole number, 1 to 16                       | `1`                                         | Random ticks per plant in `tick` and `auto` mode                                                                                                                                                                                                                                                                                                                                                                                       |
| `environments.<name>.growth.sneak.hunger`              | no            | number, 0 to 20                             | `0`                                         | Food points a crouch that grew something costs; below it the crouch is ignored                                                                                                                                                                                                                                                                                                                                                         |
| `environments.<name>.growth.sneak.cooldown`            | no            | whole number, 4 to 600                      | `10`                                        | Ticks between two crouches that count                                                                                                                                                                                                                                                                                                                                                                                                  |
| `environments.<name>.growth.sneak.most`                | no            | whole number, 1 to 256                      | `64`                                        | Most plants grown per crouch                                                                                                                                                                                                                                                                                                                                                                                                           |
| `environments.<name>.growth.sneak.particles`           | no            | `true` or `false`                           | `true`                                      | `true`: bone meal sparkle on grown plants. `false`: no sparkle                                                                                                                                                                                                                                                                                                                                                                         |
| `environments.<name>.growth.sneak.sound`               | no            | `true` or `false`                           | `false`                                     | `true`: a grass sound on grown plants (1.12.2 has no bone meal sound). `false`: no sound                                                                                                                                                                                                                                                                                                                                               |
| `environments.<name>.growth.sneak.gameModes`           | no            | list of `survival`, `creative`, `adventure` | all three                                   | Game modes whose crouch counts                                                                                                                                                                                                                                                                                                                                                                                                         |
| `environments.<name>.growth.sneak.items`               | no            | list of item ids or `#name`                 | none                                        | The crouch counts only while one is held in either hand (`#name` is an ore dictionary name)                                                                                                                                                                                                                                                                                                                                            |
| `environments.<name>.growth.sneak.equipment`           | no            | object of slot to item id or `#name`        | none                                        | Every listed slot (`head`, `chest`, `legs`, `feet`, `mainhand`, `offhand`) must hold a match                                                                                                                                                                                                                                                                                                                                           |
| `environments.<name>.growth.sneak.enchantment`         | no            | enchantment id                              | none                                        | Each matched item must carry it                                                                                                                                                                                                                                                                                                                                                                                                        |
| `environments.<name>.growth.sneak.damage`              | no            | whole number, 0 to 64                       | `0`                                         | Durability taken from each matched item per plant grown                                                                                                                                                                                                                                                                                                                                                                                |
| `environments.<name>.growth.sneak.grass`               | no            | `true` or `false`                           | `false`                                     | `true`: with a grass block in the off hand, dirt in range turns to grass. `false`: it does not                                                                                                                                                                                                                                                                                                                                         |
| `environments.<name>.growth.sneak.toggle`              | no            | `true` or `false`                           | `false`                                     | `true`: players may switch the effect off and on for themselves with `/rdplserver sneak`. `false`: players cannot switch it                                                                                                                                                                                                                                                                                                            |
| `environments.<name>.growth.water`                     | no            | object                                      | none                                        | Makes crops and saplings need a listed fluid nearby; without it, nothing changes                                                                                                                                                                                                                                                                                                                                                       |
| `environments.<name>.growth.water.within`              | no            | whole number, 1 to 16                       | `4`                                         | How many blocks sideways the fluid is searched for                                                                                                                                                                                                                                                                                                                                                                                     |
| `environments.<name>.growth.water.fluids`              | no            | list of fluid ids                           | `["minecraft:water"]`                       | The fluids that count, by Forge fluid name; flowing water counts as its source. No usable fluid falls back to water                                                                                                                                                                                                                                                                                                                    |
| `environments.<name>.growth.water.kinds`               | no            | list of `crops`, `saplings`                 | both                                        | Which kinds need water                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `environments.<name>.growth.water.blocks`              | no            | list of block ids or `#name`                | crops, stems and saplings                   | When given, only these blocks need water, in place of the usual crops, stems and saplings                                                                                                                                                                                                                                                                                                                                              |
| `environments.<name>.growth.water.except`              | no            | list of block ids or `#name`                | none                                        | Blocks that never need water                                                                                                                                                                                                                                                                                                                                                                                                           |
| `environments.<name>.growth.water.scale`               | no            | number, 0 to 1                              | `0`                                         | Multiplies the speed while no water is found; `0` stops growth                                                                                                                                                                                                                                                                                                                                                                         |
| `environments.<name>.growth.water.flowing`             | no            | `true` or `false`                           | `true`                                      | `true`: flowing blocks of the fluid count as well. `false` counts only source blocks of the fluid                                                                                                                                                                                                                                                                                                                                      |
| `environments.<name>.growth.water.height`              | no            | whole number, 0 to 4                        | `1`                                         | How many layers above and below the plant are searched                                                                                                                                                                                                                                                                                                                                                                                 |
| `environments.<name>.growth.water.shape`               | no            | `"box"`, `"diamond"`                        | `"box"`                                     | `box` searches a square around the plant, `diamond` a diamond                                                                                                                                                                                                                                                                                                                                                                          |
| `environments.<name>.growth.water.farmland`            | no            | `true` or `false`                           | `false`                                     | `true` counts hydrated farmland under the plant as water, when water is one of the `fluids`. `false`: hydrated farmland does not count                                                                                                                                                                                                                                                                                                 |
| `environments.<name>.growth.water.rain`                | no            | `true` or `false`                           | `false`                                     | `true` counts rain falling on the plant as water. `false`: rain does not count                                                                                                                                                                                                                                                                                                                                                         |
| `environments.<name>.growth.water.bonemeal`            | no            | `true` or `false`                           | `false`                                     | `true` refuses bone meal on a covered plant that has no water, and the bone meal is not used up. `false`: bone meal is used on it as usual                                                                                                                                                                                                                                                                                             |
| `environments.<name>.growth.water.waiver`              | no            | `true` or `false`                           | `false`                                     | `true` lifts the water need while the environment's `waiver` applies to the plant. `false`: the water need stays in place                                                                                                                                                                                                                                                                                                              |
| `environments.<name>.growth.water.breaks`              | no            | `true` or `false`                           | `false`                                     | `true` pops a covered plant without water off, with its loot, when the game next picks it to grow. `false`: a covered plant without water is left alone                                                                                                                                                                                                                                                                                |
| `environments.<name>.mobs`                             | no            | object or list of objects                   | none                                        | Changes mobs while the environment is on                                                                                                                                                                                                                                                                                                                                                                                               |
| `environments.<name>.mobs.entities`                    | no            | list of entity ids or kinds                 | `["#monster"]`                              | Ids such as `minecraft:zombie`, or `#monster`, `#creature`, `#ambient`, `#water_creature` or `#skeleton`                                                                                                                                                                                                                                                                                                                               |
| `environments.<name>.mobs.except`                      | no            | list of entity ids or kinds                 | none                                        | Mobs the block does not change, even if `entities` covers them                                                                                                                                                                                                                                                                                                                                                                         |
| `environments.<name>.mobs.fireImmune`                  | no            | true or false                               | `false`                                     | `true`: the mobs do not catch fire while the environment is on                                                                                                                                                                                                                                                                                                                                                                         |
| `environments.<name>.mobs.health`                      | no            | number above 0                              | `1`                                         | Multiplies maximum health                                                                                                                                                                                                                                                                                                                                                                                                              |
| `environments.<name>.mobs.damage`                      | no            | number 0 or more                            | `1`                                         | Multiplies melee attack damage                                                                                                                                                                                                                                                                                                                                                                                                         |
| `environments.<name>.mobs.speed`                       | no            | number 0 or more                            | `1`                                         | Multiplies walking speed; `0` holds the mob in place                                                                                                                                                                                                                                                                                                                                                                                   |
| `environments.<name>.mobs.equipment`                   | no            | object of slot to item                      | none                                        | Slots `mainhand`, `offhand`, `head`, `chest`, `legs`, `feet`; only an empty slot is filled                                                                                                                                                                                                                                                                                                                                             |
| `environments.<name>.mobs.equipment.<slot>.item`       | yes           | item id                                     | none                                        | The item given                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `environments.<name>.mobs.equipment.<slot>.dropChance` | no            | number 0 to 1                               | `0.085`                                     | Chance the item drops when the mob dies                                                                                                                                                                                                                                                                                                                                                                                                |
| `environments.<name>.mobs.effects`                     | no            | list of objects                             | none                                        | Potion effects the mobs carry while the environment is on                                                                                                                                                                                                                                                                                                                                                                              |
| `environments.<name>.mobs.effects[].potion`            | yes           | potion id                                   | none                                        | The effect, such as `minecraft:resistance`                                                                                                                                                                                                                                                                                                                                                                                             |
| `environments.<name>.mobs.effects[].amplifier`         | no            | whole number 0 to 255                       | `0`                                         | The effect's level less one                                                                                                                                                                                                                                                                                                                                                                                                            |
| `environments.<name>.mobs.effectPool`                  | no            | object                                      | none                                        | Gives each mob at most one effect picked at random from `effects`, once, when the environment first reaches it; like `effects`, it lasts as long as the environment and a mob that already has that potion keeps its own                                                                                                                                                                                                               |
| `environments.<name>.mobs.effectPool.chance`           | no            | number 0 to 1                               | `1`                                         | The chance a mob gets an effect from the pool at all. `0.45` leaves 55 percent of mobs with none                                                                                                                                                                                                                                                                                                                                       |
| `environments.<name>.mobs.effectPool.effects`          | yes           | list of objects                             | none                                        | The pool. Each entry takes `potion` (required), `amplifier` (0 to 255, default `0`) and `weight` (whole number 1 or more, default `1`); an entry is picked in proportion to its weight                                                                                                                                                                                                                                                 |
| `environments.<name>.mobs.vanish`                      | no            | true or false                               | `false`                                     | `true`: the mobs vanish when the environment ends, unless they never despawn                                                                                                                                                                                                                                                                                                                                                           |
| `environments.<name>.mobs.targets`                     | no            | list of entity ids                          | none                                        | Mobs, or `minecraft:player`, the mobs hunt while the environment is on                                                                                                                                                                                                                                                                                                                                                                 |
| `environments.<name>.loot`                             | no            | object of table id to table id              | none                                        | Swaps each table named for the one given while the environment is on                                                                                                                                                                                                                                                                                                                                                                   |
| `environments.<name>.trades`                           | no            | list of trades                              | none                                        | Entries as in [Trades](04-crafting-loot-and-trade.md#trades); villagers of a profession listed offer only these, up to their level                                                                                                                                                                                                                                                                                                     |
| `environments.<name>.trades[].profession`              | yes           | profession id                               | none                                        | With `career`, `level`, `buy`, `buySecondary`, `sell` and `maxUses` as in [Trades](04-crafting-loot-and-trade.md#trades)                                                                                                                                                                                                                                                                                                               |
| `environments.<name>.rules`                            | no            | object                                      | none                                        | World rules while the environment is on                                                                                                                                                                                                                                                                                                                                                                                                |
| `environments.<name>.rules.dayLength`                  | no            | whole number above 0                        | its own                                     | Length of a day, whole dimension only                                                                                                                                                                                                                                                                                                                                                                                                  |
| `environments.<name>.rules.weather`                    | no            | `clear`, `rain`, `thunder`                  | none                                        | Holds the weather, whole dimension only                                                                                                                                                                                                                                                                                                                                                                                                |
| `environments.<name>.rules.weatherSpeed`               | no            | number, 0 to 100                            | `1`                                         | How fast the weather changes, whole dimension only                                                                                                                                                                                                                                                                                                                                                                                     |
| `environments.<name>.rules.thunderSpeed`               | no            | number, 0 to 100                            | `1`                                         | How fast the calm between thunderstorms runs out; `0` starts none; whole dimension only, so per season in a season environment without `biomes`                                                                                                                                                                                                                                                                                        |
| `environments.<name>.rules.difficulty`                 | no            | `peaceful`…`hard`                           | none                                        | Difficulty, whole dimension only                                                                                                                                                                                                                                                                                                                                                                                                       |
| `environments.<name>.rules.localDifficulty`            | no            | number, 0 to 6.75                           | vanilla's                                   | Local difficulty                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `environments.<name>.rules.sleep`                      | no            | boolean                                     | `true`                                      | `true`: players can sleep. `false`: nobody can sleep                                                                                                                                                                                                                                                                                                                                                                                   |
| `environments.<name>.rules.wakeAt`                     | no            | whole number, 0 to 23999                    | `0`                                         | Time of day sleep ends, whole dimension only                                                                                                                                                                                                                                                                                                                                                                                           |
| `environments.<name>.rules.gameRules`                  | no            | object of game rule to value                | none                                        | Game rules while the environment is on, whole dimension only; an op's saved `/gamerule` change wins                                                                                                                                                                                                                                                                                                                                    |
| `environments.<name>.rules.daylight`                   | no            | number, 0 to 1                              | `1`                                         | Scales the sun's brightness as the server judges it; `0` makes the day count as night for mobs, beds and sensors, whole dimension only                                                                                                                                                                                                                                                                                                 |
| `environments.<name>.rules.rain`                       | no            | `default`, `never`, `always`                | `default`                                   | Where rain falls while the environment is on; follows `biomes`. `never`: no rain falls here. `always`: when it rains in the world it rains here too, in every biome and never as snow. The weather itself does not change                                                                                                                                                                                                              |
| `environments.<name>.rules.snow`                       | no            | object                                      | none                                        | Snow and ice while the environment is on; follows `biomes`                                                                                                                                                                                                                                                                                                                                                                             |
| `environments.<name>.rules.snow.place`                 | no            | `default`, `biome`, `any`, `never`          | `default`                                   | Where snow settles: as the dimension says, by the cold-biome test alone, in every biome, or nowhere                                                                                                                                                                                                                                                                                                                                    |
| `environments.<name>.rules.snow.freeze`                | no            | `default`, `biome`, `any`, `never`          | `default`                                   | The same for water freezing over                                                                                                                                                                                                                                                                                                                                                                                                       |
| `environments.<name>.rules.snow.whenDry`               | no            | boolean                                     | `false`                                     | `true`: snow also settles without rain, around players. `false`: snow settles only with rain                                                                                                                                                                                                                                                                                                                                           |
| `environments.<name>.rules.snow.melt`                  | no            | `never`, `always`, `warm`                   | `never`                                     | `always` thaws the `meltBlocks` around players, whatever the light or biome. `warm` thaws them only where the temperature, with height and `chill` counted, is at least 0.15, so high peaks keep their snow                                                                                                                                                                                                                            |
| `environments.<name>.rules.snow.meltChance`            | no            | number above 0, up to 16                    | `0.0625`                                    | How fast a column thaws; `1` is the rate rain lays snow                                                                                                                                                                                                                                                                                                                                                                                |
| `environments.<name>.rules.snow.meltArea`              | no            | `players`, `loaded`                         | `players`                                   | `players` thaws around players; `loaded` thaws in every loaded chunk                                                                                                                                                                                                                                                                                                                                                                   |
| `environments.<name>.rules.snow.chill`                 | no            | number, 0 to 2.5                            | `0`                                         | Lowers every biome's temperature for snow and ice, height counted as in vanilla                                                                                                                                                                                                                                                                                                                                                        |
| `environments.<name>.rules.snow.meltBlocks`            | no            | list of block ids                           | `["minecraft:snow_layer", "minecraft:ice"]` | What thaws: a snow layer loses one layer, ice turns to water (to nothing with `waterVaporizes`), any other block is removed                                                                                                                                                                                                                                                                                                            |
| `environments.<name>.raids`                            | no            | object                                      | none                                        | Changes raids: `every`, `start`, `waves` and `points`                                                                                                                                                                                                                                                                                                                                                                                  |
| `environments.<name>.raids.every`                      | no            | whole number above 0                        | none                                        | Ticks a player spends here before a raid begins at them. Needs `start`                                                                                                                                                                                                                                                                                                                                                                 |
| `environments.<name>.raids.start`                      | with `every`  | raid id or list of them                     | none                                        | The raid the clock starts, or the raids it picks from at random                                                                                                                                                                                                                                                                                                                                                                        |
| `environments.<name>.raids.waves`                      | no            | number above 0, up to 100                   | `1`                                         | Multiplies how many waves a raid sends                                                                                                                                                                                                                                                                                                                                                                                                 |
| `environments.<name>.raids.points`                     | no            | number from 0 to 100                        | `1`                                         | Multiplies the points a won raid pays                                                                                                                                                                                                                                                                                                                                                                                                  |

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
    "autumnlocal": { "biomes": ["plains"], "sky": { "grassTint": "#E0A040", "foliageTint": "#FF0000" } },
    "winter": { "growth": { "crops": 0.0 }, "sky": { "snowColor": "#D8E8FF" } }
  }
}
```

Biomes can follow a cycle of their own with `tracks`, and `exclude` keeps the seasons out of some biomes:

```json
{
  "seasons": {
    "days": 2,
    "order": ["spring", "summer", "autumn", "winter"],
    "tracks": [
      { "biomes": ["#SANDY", "#JUNGLE", "#MESA", "#SAVANNA"], "days": 4, "order": ["dry", "wet"] }
    ],
    "exclude": ["#OCEAN", "#RIVER", "#MUSHROOM"]
  },
  "environments": {
    "dry": { "growth": { "crops": 0.0, "byBlock": { "minecraft:wheat": 1.0, "minecraft:melon_stem": 1.0 } } },
    "wet": { "growth": { "crops": 1.5 } }
  }
}
```

Each entry of `order` names one environment, or a list of names to switch together, and the entries take turns, each for `days` days, before the cycle begins again. A list may hold only one environment that covers the whole dimension; the others need `biomes`, as `autumnlocal` has above. The `environments` block must sit in the same dimension file.

`start` is a whole number of days, `0` by default, that the cycle is shifted forward by: with `"start": 2` and `"days": 2` the world's day 0 already lies in the second entry of `order`, and the year progress shifts with it. A negative number shifts it back.

```json
{
  "seasons": { "days": 2, "start": 2, "order": ["spring", "summer"] }
}
```

`clock` chooses what the seasons count days on. `worldTime`, the default, is the overworld's clock, so a command or a bed that moves the time moves the season. `totalTime` counts the ticks the world has run, which `/time set` and sleeping never change. `ownDay` counts days with a counter of its own that RDPL saves with the world, one per dimension: it advances by one each time the overworld's day rolls over, and a jump of `/time set` or `/time add` over several days does not move it, while a night slept through counts one day. A world that has no counter yet starts it on the current day.

```json
{
  "seasons": { "days": 2, "clock": "ownDay", "order": ["spring", "summer", "autumn", "winter"] }
}
```

A day is 24000 ticks of the overworld's clock, the same day the `day` card trigger counts, whatever dimension the seasons are in. Day 0 begins the first season. The server checks once a second, loaded dimension or not: when the season changes it turns the last season's environments off and the next ones on, and logs `Dimension X enters the season 'name' on day N`, with the first name of the entry. It touches only the names listed in `order`.

With the default clock, a command or a bed that moves the time moves the season too, and a world loads into the season its day belongs to. With ownDay, the season is where the saved counter says, and a world loads into it. An environment switched by hand holds until the next season change. A biome environment is layered onto the dimension's own settings, not onto the season, so it repeats any tint it wants to keep. `rules.weatherSpeed` acts only in the overworld or in a dimension with a `weather.cycle`.

| Key                       | Required       | Value                                           | Default        | What it does                                                                                                         |
| ------------------------- | -------------- | ----------------------------------------------- | -------------- | -------------------------------------------------------------------------------------------------------------------- |
| `seasons`                 | no             | object                                          | none           | Turns the dimension's environments on and off in a yearly cycle                                                      |
| `seasons.days`            | with `seasons` | whole number above 0                            | none           | Days each season lasts                                                                                               |
| `seasons.start`           | no             | whole number                                    | 0              | Days the cycle is shifted forward by; negative shifts it back                                                        |
| `seasons.clock`           | no             | `worldTime`, `totalTime`, `ownDay`              | `worldTime`    | What the seasons count days on: the overworld's time, the ticks the world has run, or a saved day counter of its own |
| `seasons.order`           | with `seasons` | list of environment names, or of lists of names | none           | The seasons in turn. A list entry switches its environments together                                                 |
| `seasons.tracks`          | no             | list of objects                                 | none           | Biomes with a cycle of their own, in place of `order`                                                                |
| `seasons.tracks[].biomes` | with a track   | list of biome names                             | none           | Biome names such as `minecraft:desert`, or `#TYPE` for a Forge biome type. The track covers only these biomes        |
| `seasons.tracks[].days`   | no             | whole number above 0                            | `seasons.days` | Days each season of the track lasts                                                                                  |
| `seasons.tracks[].order`  | with a track   | list of environment names, or of lists of names | none           | The track's seasons in turn. Each name is an environment without `biomes` that no other order or track names         |
| `seasons.exclude`         | no             | list of biome names                             | none           | Biomes where seasons change no growth speed and no grass, foliage or birch tint                                      |
| `seasons.excludeRules`    | no             | boolean                                         | `false`        | `true`: a season's `rules`, `spawning` and `raids` are left out of the excluded biomes as well. `false`: they apply  |

A track gives the biomes it names a cycle of their own, in place of the main `order`: the track's entries take turns, each for the track's `days`, whatever the main cycle does, and a track environment covers only the track's biomes. Its names must be environments of the same dimension file without `biomes` of their own, and no name may be in the main `order` or in another track. A track environment leaves the dimension's other environment blocks alone only where it has none of its own: in its biomes it replaces the season's `growth`, `rules`, `sky` and the rest as a whole, so a track environment with no `rules` brings no seasonal snow there, and one with `growth` limits crops to the plants it lists, as `byBlock` does above. Where two environments cover the same biome, the one turned on last wins, as for the sky. Tracks follow the same clock as `order`; the season clock, the sensor, the `year` tooltip and the `season` card setting read `order` only.

`exclude` lists biomes, by name or `#TYPE` as `biomes` does, where season environments do not apply to plant growth or to grass, foliage and birch tint: no growth speed from a season, whether its own, a track's or a biome environment's, and the plain biome color. The dimension's own tint and an environment you switch by hand still apply, and the sky follows the season as before. So do the season's `rules`, `spawning` and `raids` blocks, unless `excludeRules` is `true`: then the excluded biomes take none of those from a season either. `exclude` wins over a track that names the same biome.

```json
{
  "seasons": { "days": 2, "order": ["spring", "winter"], "exclude": ["#OCEAN"], "excludeRules": true }
}
```

### Season clock

*items*

An item with `seasonClock` is a season clock. Its model reads the season through two predicates, and a right-click tells the holder the season and the day in it.

`<namespace>/items/*.json`

```json
{
  "seasonClock": { "dimension": "rdpl:overworldlike", "message": true },
  "variants": {
    "clock": {
      "meta": 0,
      "maxSize": 1
    }
  }
}
```

And its model, `assets/mypack/models/item/season_clock.json`, with one frame for each of four seasons:

```json
{
  "parent": "item/generated",
  "textures": { "layer0": "mypack:items/clock_spring" },
  "overrides": [
    { "predicate": { "rdpl:year": 0.25 }, "model": "mypack:item/clock_summer" },
    { "predicate": { "rdpl:year": 0.5 }, "model": "mypack:item/clock_autumn" },
    { "predicate": { "rdpl:year": 0.75 }, "model": "mypack:item/clock_winter" }
  ]
}
```

| Key                     | Required | Value                   | Default      | What it does                                                                                                   |
| ----------------------- | -------- | ----------------------- | ------------ | -------------------------------------------------------------------------------------------------------------- |
| `seasonClock`           | no       | `true` or object        | none         | Makes the item a season clock. `true` reads the dimension the holder stands in                                 |
| `seasonClock.dimension` | no       | dimension registry name | the holder's | Whose seasons the clock shows                                                                                  |
| `seasonClock.message`   | no       | boolean                 | `true`       | `true`: a right-click tells the holder the season and the day in it. `false`: a right-click tells them nothing |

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
    "dimension": "rdpl:overworldlike",
    "output": { "spring": 3, "summer": 6, "autumn": 9, "winter": 12 }
  },
  "variants": { "season_sensor": { "meta": 0, "hardness": 1.0, "resistance": 5 } }
}
```

A sensor that gives 15 in winter and 0 in every other season, one of four a pack can build for the four seasons:

```json
{ "seasonSensor": { "output": { "winter": 15 }, "others": 0 } }
```

And its blockstate, `assets/mypack/blockstates/season_sensor.json`, with one entry for each power from 0 to 15:

```json
{
  "variants": {
    "power=0": { "model": "mypack:season_sensor_0" },
    "power=1": { "model": "mypack:season_sensor_1" },
    "power=15": { "model": "mypack:season_sensor_15" }
  }
}
```

| Key                      | Required       | Value                                | Default                         | What it does                                                                                                                                             |
| ------------------------ | -------------- | ------------------------------------ | ------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `seasonSensor`           | with that type | object                               | none                            | A block that gives redstone power for the season                                                                                                         |
| `seasonSensor.dimension` | no             | dimension registry name              | the block's own                 | Whose seasons it reads                                                                                                                                   |
| `seasonSensor.output`    | no             | object, season name to power 1 to 15 | an even spread over the seasons | The power for each season. A season left out gets `others`, or without it `(index + 1) * 15 / count`, rounded down, so four seasons give 3, 7, 11 and 15 |
| `seasonSensor.others`    | no             | number, 0 to 15                      | an even spread over the seasons | The power for every season `output` leaves out. `0` makes a sensor that is on only in the seasons it lists                                               |

The power is the block state `power`, so the blockstate needs a variant for each of its 16 values. The variant names are exactly `power=0` to `power=15`: the block has no other property, so there is no `blocks=` or `variant=` part. A dimension with no seasons leaves it at 0. A season in `output` is named by the first environment of its `order` entry.

## Galacticraft bodies

*the world*

`<namespace>/celestial/*.json` and the `galacticraft` block of `<namespace>/dimensions/*.json`

With Galacticraft installed, a pack can put its own star systems, planets, moons, asteroid belts and space stations on the Galacticraft star map, and make a pack dimension a place a rocket flies to. Without Galacticraft all of it is skipped: the `celestial/` files are ignored and a dimension with a `galacticraft` block is not registered, and the log says so.

A body's name on the map comes from the pack's lang file, under the key Galacticraft uses: `solarsystem.<name>`, `star.<name>`, `planet.<name>`, `moon.<name>` or, for a station, `satellite.<name>`. A subsystem takes `planet.<name>`, and an asteroid belt takes `planet.<name>` around a star and `moon.<name>` around a planet, subsystem or moon. A galaxy takes `galaxy.<name>`, shown on the galaxy list and above its systems.

### Star systems and map-only bodies

*galacticraft bodies*

`<namespace>/celestial/*.json`

A file here is a star system, a subsystem, or a planet or moon that sits on the map with nowhere to land.

```json
{
  "kind": "system",
  "name": "ember",
  "galaxy": "milky_way",
  "galaxyImage": "mypack:textures/gui/ember_galaxy.png",
  "requires": ["mypack"],
  "mapPosition": [0.9, -0.5],
  "star": {
    "name": "ember",
    "icon": "galacticraftcore:textures/gui/celestialbodies/sun.png",
    "relativeSize": 1.2
  }
}
```

```json
{
  "kind": "planet",
  "name": "ash",
  "parent": "ember",
  "icon": "galacticraftcore:textures/gui/celestialbodies/mercury.png",
  "relativeSize": 0.5,
  "distance": 1.4,
  "orbitTime": 2.5,
  "ring": "mypack:textures/gui/ash_ring.png",
  "ringSize": 2.5,
  "tier": 3
}
```

```json
{
  "kind": "subsystem",
  "name": "kindle",
  "parent": "ember",
  "relativeSize": 0.6,
  "distance": 2.2,
  "orbitTime": 6,
  "galaxyspace": { "starType": "dwarf", "starColor": "red" }
}
```

```json
{
  "kind": "moon",
  "name": "clinker",
  "parent": "kindle"
}
```

| Key           | Required     | Value                                   | Default                 | What it does                                                                                                                                                         |
| ------------- | ------------ | --------------------------------------- | ----------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `kind`        | yes          | `system`, `planet`, `subsystem`, `moon` |                         | What the file makes                                                                                                                                                  |
| `galaxy`      | no           | string, `a-z`, `0-9` and `_`            | `milky_way`             | A system's galaxy. A name no system has used yet starts a new galaxy, with its own map                                                                               |
| `galaxyImage` | no           | texture path                            | the Milky Way's picture | The galaxy's tile on the galaxy list. The first system of a galaxy sets it; read with GalaxySpace only                                                               |
| `mapPosition` | for a system | `[x, y]` or `[x, y, z]`                 |                         | Where the system sits on the galaxy map. Galacticraft multiplies the value by 500, and Sol's outer orbit reaches about 0.33, so a nearby system uses values under 1. |
| `star`        | no           | object of [map keys](#map-keys)         |                         | The system's star, drawn at its center                                                                                                                               |
| `requires`    | no           | list of mod ids or pack namespaces      | none                    | The file is skipped unless all are present                                                                                                                           |

A planet, subsystem or moon here takes the [map keys](#map-keys) with a `tier` default of `0`. They go on the map after every system, subsystems first, then planets, then moons, so each may circle a body from the same pack.

With GalaxySpace, AsmodeusCore's galaxy map lists every galaxy that holds a system and switches between them, drawing one galaxy at a time, so a `mapPosition` counts within its own galaxy. A body in a galaxy other than the one its rocket leaves from needs the top rocket tier. Galacticraft's own map has no galaxy switch: it draws every system together whatever its galaxy, and the galaxy shows only as the name above the system.

A moon, or an asteroid belt, may name another moon as `parent`. It circles that moon on the galaxy map, its orbit ring centered on the moon, and shows when that moon is selected, as a planet's moons show when the planet is selected. The moon it names may come from any `celestial/` file or dimension, in any order.

A subsystem is a second star circling the system's star. Galacticraft holds it as a planet, so it orbits like one, but the map draws it with the Sun icon, its tier is always `-1`, and it has no dimension, so no rocket flies there. Only a moon or an asteroid belt may name it as `parent`; a planet or space station that does is left off the map, and the log says why. With GalaxySpace, AsmodeusCore's map treats it as a star and draws the glow of its `galaxyspace` `starColor` around it.

### Map keys

*galacticraft bodies*

Every body, whether a `celestial/` file, a system's `star` or a dimension's `galacticraft` block, places itself on the map with these keys.

`<namespace>/celestial/*.json`

```json
{
  "kind": "planet",
  "name": "ash",
  "parent": "ember",
  "icon": "galacticraftcore:textures/gui/celestialbodies/mercury.png",
  "relativeSize": 0.5,
  "distance": 1.4,
  "scaledDistance": 1.4,
  "orbitTime": 2.5,
  "phaseShift": 1.2,
  "ring": "mypack:textures/gui/ash_ring.png",
  "ringSize": 2.5,
  "ringColor": "19E599",
  "tier": 3
}
```

| Key              | Required              | Value                     | Default                                                        | What it does                                                                                                                                                                                                                                                                                                                             |
| ---------------- | --------------------- | ------------------------- | -------------------------------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`           | no                    | string                    | the file name                                                  | The body's name, which its lang key and every `parent` use                                                                                                                                                                                                                                                                               |
| `parent`         | for a moon or station | name                      | `sol` for a planet, subsystem or belt                          | The system a planet or subsystem circles, the planet, subsystem or moon a moon circles, the planet or moon a station circles, or a system, planet, subsystem or moon for an asteroid belt                                                                                                                                                |
| `icon`           | no                    | texture path              | Galacticraft's Mars, Moon, Sun, asteroid or station icon       | The picture on the map                                                                                                                                                                                                                                                                                                                   |
| `relativeSize`   | no                    | float                     | `1.0`, a moon or station `0.2667`                              | Its size on the map                                                                                                                                                                                                                                                                                                                      |
| `distance`       | no                    | float                     | `1.0`, a moon `13`, a station `9`                              | How far out it circles                                                                                                                                                                                                                                                                                                                   |
| `scaledDistance` | no                    | float                     | `distance`                                                     | Changes nothing you can see on RDPL bodies. Galacticraft's map places and orders bodies by `distance` alone. The only reader is AsmodeusCore, which uses the gap between the two to draw a band of rings around a body whose ring color is one of its own marker values, and a hex `ringColor` can never be one of those                 |
| `orbitTime`      | no                    | float, years              | `1.0`, a moon `100`, a station `20`                            | How long one orbit takes on the map. Negative runs backward                                                                                                                                                                                                                                                                              |
| `phaseShift`     | no                    | float, radians            | `0`, a station spaced apart                                    | Where along its orbit it starts. A station without one starts 2.4 radians past the last station around the same planet, its moons' stations included, so no two share a spot                                                                                                                                                             |
| `spin`           | no                    | float, degrees per second | `0`                                                            | Keeps the icon turning about its center on the map, clockwise, as a sky body's `spin` does. Negative turns it the other way. The `ring` does not turn with it                                                                                                                                                                            |
| `ring`           | no                    | texture path              | none                                                           | A planet or moon only. A picture of the ring alone, seen at a slant and wider than tall, drawn around the body on the map behind and in front of it, as GalaxySpace does Saturn's. A ring baked into `icon` would squeeze the planet into the icon's square. A [sky body](#the-sky-block) that names this body shows the same ring       |
| `ringSize`       | no                    | float                     | `2.5`                                                          | The ring's width as a multiple of the body's width on the map                                                                                                                                                                                                                                                                            |
| `ringFront`      | no                    | text                      | `bottom`                                                       | Which half of the `ring` picture passes in front of the body: `bottom`, `top`, `left` or `right`. The opposite half is drawn behind it. The default suits a slanted ring wider than tall; a near vertical ring, taller than wide, takes `left` or `right`, so the picture is drawn whole. Any other value is logged and `bottom` is used |
| `ringColor`      | no                    | hex color                 | `19E599`                                                       | The orbit line, where the map draws one                                                                                                                                                                                                                                                                                                  |
| `tier`           | no                    | int                       | `1` for a dimension, its parent's for a station, `0` otherwise | The rocket tier the map shows it needs. With GalaxySpace, AsmodeusCore's map works the tier out from distance instead, and a body around another star needs the top tier, unless `enableNewTierSystem` is `false` in `config/AsmodeusCore/core.conf`                                                                                     |

### The `galacticraft` block

*galacticraft bodies*

`<namespace>/dimensions/*.json`

A `galacticraft` block in a dimension file makes that dimension a planet or moon of its own, or an [asteroid belt](#asteroid-belts) or a [space station](#space-stations). Everything outside the block, the sky, physics, time and weather, stays the dimension's and works the same with or without Galacticraft; the block holds only what Galacticraft reads.

```json
{
  "id": 71,
  "sky": { "skyColor": "3A1A10", "sun": { "size": 18 } },
  "physics": { "gravity": 0.4, "fallDamage": 0.5 },
  "weather": {
    "cycle": { "maxStrength": 0.5 },
    "rain": { "particle": "smoke", "sound": "minecraft:block.lava.extinguish", "volume": 0.04, "interval": 20 }
  },
  "galacticraft": {
    "kind": "planet",
    "name": "cinder",
    "parent": "ember",
    "distance": 0.75,
    "tier": 2,
    "minTier": 2,
    "reachable": true,
    "landing": "balloons",
    "landingHeight": 700,
    "arrival": "departure",
    "exitHeight": 1000,
    "rocketGui": "mypack:textures/gui/cinder_rocket_gui.png",
    "checklist": ["equip_oxygen_suit", "thermal_padding"],
    "atmosphere": {
      "gases": ["CO2", "NITROGEN"],
      "breathable": false,
      "corrosive": true,
      "temperature": 3.0,
      "wind": 0.3,
      "density": 0.4
    },
    "meteorFrequency": 10,
    "fuelMultiplier": 0.9,
    "soundReduction": 2.5,
    "solarEnergy": 1.6,
    "netherPortals": false,
    "dungeon": { "spacing": 704, "chest": "mypack:chests/cinder_dungeon" }
  }
}
```

The block takes the [map keys](#map-keys), plus:

| Key               | Required | Value                                    | Default                      | What it does                                                                                                                                                       |
| ----------------- | -------- | ---------------------------------------- | ---------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `kind`            | no       | `planet`, `moon`, `asteroids`, `station` | `planet`                     | What the dimension is                                                                                                                                              |
| `reachable`       | no       | boolean                                  | `true`                       | `true`: rockets can reach it. `false`: it is on the map but no rocket goes there                                                                                   |
| `minTier`         | no       | int                                      | `tier`                       | The lowest rocket tier that may land                                                                                                                               |
| `landing`         | no       | `lander`, `parachute`, `balloons`        | `lander`                     | How a player comes down. `balloons` needs Galacticraft Planets and is a lander without it. Galacticraft's `disableLander` forces `parachute`                       |
| `landingHeight`   | no       | float                                    | `900`, a parachute `250`     | The height a player arrives at                                                                                                                                     |
| `arrival`         | no       | `departure`, `spawn`                     | `departure`                  | Land above where the rocket took off, or above this dimension's spawn                                                                                              |
| `exitHeight`      | no       | float                                    | `-1`                         | The height at which a rocket leaving this dimension leaves it. Above `0` it sets the height; `-1` keeps the standard `1200`, or a rubic world's ceiling plus `944` |
| `rocketGui`       | no       | texture path                             | Galacticraft's overworld one | The flight screen                                                                                                                                                  |
| `checklist`       | no       | list of strings                          | none                         | Galacticraft checklist keys shown before launch                                                                                                                    |
| `meteorFrequency` | no       | float                                    | from `density`               | How rarely meteors fall, near each player about once in this many times 750 ticks. `0` stops them                                                                  |
| `fuelMultiplier`  | no       | float                                    | `1.0`                        | Fuel a rocket burns leaving from here                                                                                                                              |
| `soundReduction`  | no       | float                                    | from `density`               | How much quieter sound is in this air                                                                                                                              |
| `solarEnergy`     | no       | float                                    | `1.0`                        | Solar panel output here                                                                                                                                            |
| `netherPortals`   | no       | boolean                                  | `false`                      | `true`: nether portals light here. `false`: they do not light here                                                                                                 |

| `atmosphere` key | Required | Value                                                                                  | Default                       | What it does                                                                               |
| ---------------- | -------- | -------------------------------------------------------------------------------------- | ----------------------------- | ------------------------------------------------------------------------------------------ |
| `gases`          | no       | list of `NITROGEN`, `OXYGEN`, `CO2`, `WATER`, `METHANE`, `HYDROGEN`, `HELIUM`, `ARGON` | none                          | The air. None is a vacuum, and fire needs `OXYGEN`                                         |
| `breathable`     | no       | boolean                                                                                | oxygen and no CO2             | `true`: players breathe without a suit. `false`: they need a suit                          |
| `corrosive`      | no       | boolean                                                                                | `false`                       | `true`: eats armor without a shield controller. `false`: it does not eat armor             |
| `temperature`    | no       | float                                                                                  | `0`                           | Galacticraft's thermal level. Below 0 is cold and above is hot; thermal padding answers it |
| `wind`           | no       | float                                                                                  | `1.0` with gases, `0` without | Moves flags and drives wind power                                                          |
| `density`        | no       | float                                                                                  | `1.0`                         | How thick the air is. It sets the meteor and sound defaults                                |

| `dungeon` key | Required | Value       | Default | What it does                                        |
| ------------- | -------- | ----------- | ------- | --------------------------------------------------- |
| `spacing`     | no       | int, blocks | `0`     | Distance between Galacticraft dungeons. `0` is none |
| `chest`       | no       | loot table  | none    | The loot in their chests                            |

Galacticraft only builds its dungeons in its own terrain, so `dungeon` matters only where something runs Galacticraft's dungeon generator; RDPL terrain does not.

How rain looks and sounds on a planet is the dimension's own [`weather.rain`](#the-weather-block) block, as in the example above.

**Who registers the dimension.** A reachable body's dimension is registered by Galacticraft, so rockets and multiplayer clients see it; one with `reachable: false` is registered by RDPL. If the body cannot be placed, because its parent is unknown or its name is taken, the dimension is not registered, and the log says why.

### Asteroid belts

*galacticraft bodies*

`<namespace>/dimensions/*.json`

A dimension whose `galacticraft` block has `kind: "asteroids"` is an asteroid belt: Galacticraft's own asteroid field, generated in an empty void. It needs Galacticraft Planets and a `terrain` of type `void`; without either the dimension is not registered, and the log says why.

```json
{
  "id": 73,
  "terrain": { "type": "void" },
  "sky": {
    "skyColor": "000000",
    "fogColor": "000000",
    "starBrightness": 1.0,
    "renderClouds": false,
    "sunriseColors": false,
    "sun": { "size": 6 }
  },
  "physics": { "gravity": 0.1 },
  "time": { "dayLength": 24000 },
  "galacticraft": {
    "kind": "asteroids",
    "name": "slag",
    "parent": "ember",
    "distance": 1.75,
    "tier": 3,
    "landing": "lander",
    "landingHeight": 500,
    "arrival": "spawn",
    "dungeon": { "spacing": 704, "chest": "mypack:chests/slag_dungeon" },
    "beltWidth": 0.15
  }
}
```

A belt's `parent` is a star system, a planet, a subsystem or a moon. Around a system it sits on the map as a planet does, and around a planet, subsystem or moon as a moon does. It takes every key of [the `galacticraft` block](#the-galacticraft-block) except these, which a belt ignores:

| Key             | In a belt                                                                               |
| --------------- | --------------------------------------------------------------------------------------- |
| `landing`       | A player arrives in an entry pod on the nearest asteroid, as in Galacticraft's own belt |
| `landingHeight` | The entry pod sets its own height                                                       |
| `arrival`       | The entry pod picks the asteroid                                                        |
| `dungeon`       | A pack belt has no abandoned bases                                                      |

A belt also takes one key of its own, which Galacticraft's map and AsmodeusCore's both draw:

| Key         | Required | Value | Default | What it does                                                                                                                                                                                                                                                                                               |
| ----------- | -------- | ----- | ------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `beltWidth` | no       | float | `0`     | How wide the belt's zone is drawn on the map, in the units of `distance` and centered on its orbit, edged and filled in `ringColor`. `0` draws the plain orbit line. Galacticraft's own belt is drawn 0.08 times its distance wide. AsmodeusCore's map shows the zone only while its zones are switched on |

The sky, gravity, time and weather are the dimension's own keys, as on any pack planet. Five of them default differently in a belt, to match Galacticraft's own:

| Key                                  | Without it                                                                                  |
| ------------------------------------ | ------------------------------------------------------------------------------------------- |
| `sky.fogColor`                       | `000000`, so fog and horizon are black                                                      |
| `sky.renderClouds`                   | `false`                                                                                     |
| `sky.sunriseColors`                  | `false`, a belt has no sunset                                                               |
| `sky.sun`, `sky.bodies`, `sky.stars` | Galacticraft's own asteroid sky is drawn: a small white sun, no moon and a dense star field |
| `time.dayLength`                     | No day: the sun stands still on the horizon and it is always day                            |

Setting any of `sun`, `bodies` or `stars` draws the pack's sky instead, and `sky.renderSky` set to `false` still draws none. Setting `time.dayLength`, even to `24000`, or `sky.fixedTime` gives the belt a day of its own.

### Space stations

*galacticraft bodies*

`<namespace>/dimensions/*.json`

A dimension file whose `galacticraft` block has `kind: "station"` lets players build a space station in orbit around any planet or moon a rocket reaches, another mod's included, unless it already has a space station of its own, through Galacticraft's own map button and its own orbit dimension. The file is the kind of station, not one station: each station a player builds is a dimension of its own, which Galacticraft creates and keeps.

```json
{
  "id": 80,
  "sky": {
    "skyColor": "000000",
    "starBrightness": 1.0,
    "renderSky": true,
    "renderClouds": true,
    "renderWeather": true,
    "sun": { "size": 12 }
  },
  "time": { "dayLength": 12000 },
  "galacticraft": {
    "kind": "station",
    "name": "cinder_station",
    "parent": "cinder",
    "tier": 2,
    "checklist": ["equip_oxygen_suit", "equip_parachute"],
    "showName": true,
    "recipe": {
      "ingotTin": 32,
      "ingotIron": 24,
      "minecraft:wool:14": 8
    }
  }
}
```

| Key         | Required | Value                          | Default                           | What it does                                                                                                                                                                                                                                                                       |
| ----------- | -------- | ------------------------------ | --------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `kind`      | yes      | `station`                      |                                   | Makes the file a station                                                                                                                                                                                                                                                           |
| `parent`    | yes      | name                           |                                   | The planet or moon it orbits: any reachable one, another mod's included, that has no space station of its own. A moon's station circles the moon on the map and shows when the moon is selected                                                                                    |
| `tier`      | no       | int                            | the parent's                      | The rocket tier that reaches the station                                                                                                                                                                                                                                           |
| `showName`  | no       | boolean                        | `false`                           | `true`: the map lists each station under this file's `name` where Galacticraft writes `Station: <owner>`; the owner line stays. A station its owner renamed keeps the owner's name. `false`: the map shows Galacticraft's `Station: <owner>` line only, without this file's `name` |
| `recipe`    | no       | object of ingredient and count | Galacticraft's own station recipe | What building one costs. An ingredient is an ore dictionary name, `modid:item` or `modid:item:meta`                                                                                                                                                                                |
| `checklist` | no       | list of strings                | none                              | Galacticraft checklist keys shown before launch                                                                                                                                                                                                                                    |

The other [map keys](#map-keys) place the station on the map. Nothing else in the `galacticraft` block applies: a station has Galacticraft's own station air, gravity and arrival.

Outside the block a station reads these dimension keys and no others, except `physics`:

| Key                                                             | Without it                                              |
| --------------------------------------------------------------- | ------------------------------------------------------- |
| `id`                                                            | Required. The station takes this id and the next one up |
| `sky.skyColor`, `sky.fogColor`                                  | Galacticraft's orbit colors                             |
| `sky.starBrightness`                                            | Galacticraft's orbit stars                              |
| `sky.sun`, `sky.bodies`, `sky.stars`                            | Galacticraft's orbit sky, with its parent below         |
| `sky.renderSky`, `sky.renderClouds`, `sky.renderWeather`        | `true`                                                  |
| `time.dayLength`                                                | `24000`                                                 |
| `physics.gravity`, `physics.fallDamage`, `physics.arrowGravity` | Applied to every station of the file, see below         |

The `physics` row is the one exception to "no others": the physics code looks a station's dimension up through the station's file, so every station built from the file gets its `physics` values.

**Ids.** `id` and `id + 1` are dimension type ids, not the station's dimension; both must be free. Each built station gets the next free dimension id at the moment it is built, and Galacticraft keeps that id, the owner and the station's name in the world save, so the station comes back at the same id after a restart. Its save folder is Galacticraft's, `DIM_SPACESTATION<id>`.

**One station kind per body.** A planet or moon that already has a station, from another pack or another mod, keeps it: the second one is not registered, and the log says so.

### GalaxySpace and ExtraPlanets

*galacticraft bodies*

`<namespace>/celestial/*.json` and the `galacticraft` block of `<namespace>/dimensions/*.json`

Two Galacticraft add-ons read more about a body than Galacticraft does. A `galaxyspace` object, in a `celestial/` planet or moon, a system's `star` or a dimension's `galacticraft` block, takes effect when GalaxySpace is installed. An `extraplanets` object, in a dimension's `galacticraft` block only, takes effect when ExtraPlanets is installed. Without the add-on its object does nothing and the log says so once for the body, which is still made as a plain Galacticraft body. A planet may circle a GalaxySpace system, such as `tauceti`, `barnards`, `acentauri` or `proxima`, with or without these objects.

```json
{
  "id": 72,
  "physics": { "gravity": 0.7 },
  "time": { "dayLength": 48000 },
  "galacticraft": {
    "name": "frost",
    "parent": "tauceti",
    "distance": 1.4,
    "tier": 5,
    "atmosphere": { "gases": ["NITROGEN", "METHANE"], "temperature": -2.5 },
    "galaxyspace": {
      "pressure": 30,
      "radiation": true,
      "class": "iceworld",
      "orbitEccentricity": [1.2, 0.9],
      "orbitOffset": [0.5, 0],
      "thermalVariation": 0.4,
      "solarWind": 0.8,
      "weather": "frozen_storm",
      "weatherFrequency": 2.0,
      "freezeBlocks": false
    },
    "extraplanets": {
      "pressure": 40,
      "radiation": 12,
      "temperatureDay": -60,
      "temperatureNight": -80,
      "lander": "general"
    }
  }
}
```

```json
{
  "kind": "system",
  "name": "ember",
  "mapPosition": [0.9, -0.5],
  "star": {
    "name": "ember",
    "galaxyspace": { "starType": "subgiant", "starColor": "orange", "auraColor": "#FF7A30", "habitableZone": [1.2, 0.6] }
  }
}
```

A dimension's `gravity` and `dayLength` are also what GalaxySpace shows for the body and uses for it; they need no key of their own.

| `galaxyspace` key   | Required | Value                                                                                            | Default                 | What it does                                                                                                                                                                                           |
| ------------------- | -------- | ------------------------------------------------------------------------------------------------ | ----------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `pressure`          | no       | float                                                                                            | `0`                     | Air pressure. Above `10` it brings nausea, above `25` slowness, above `35` blindness and above `45` damage, unless GalaxySpace armor or its config stops it                                            |
| `radiation`         | no       | boolean                                                                                          | `false`                 | `true`: solar radiation builds up in a player standing in daylight under open sky unless their armor shields it. `false`: no solar radiation builds up                                                 |
| `class`             | no       | `selena`, `desert`, `terra`, `oceanide`, `gasgiant`, `icegiant`, `asteroid`, `titan`, `iceworld` | none                    | The planet class the GalaxySpace map and guide book show                                                                                                                                               |
| `orbitEccentricity` | no       | `[x, y]`                                                                                         | `[0, 0]`                | Stretches the orbit the GalaxySpace map draws along each axis. `0` or less leaves that axis round                                                                                                      |
| `orbitOffset`       | no       | `[x, y]`                                                                                         | `[0, 0]`                | Moves the center of that orbit                                                                                                                                                                         |
| `freezeBlocks`      | no       | boolean                                                                                          | `true`                  | `true`: GalaxySpace's liquid methane and helium-hydrogen placed outside sealed air turn to fire in strong heat or vanish in strong cold; water is never changed. `false`: those fluids are not changed |
| `thermalVariation`  | no       | float                                                                                            | `0`                     | How far the thermal level swings between noon and midnight, as a share of `atmosphere.temperature`, or by this much when that is `0`. Needs GalaxySpace's advanced thermal system                      |
| `solarWind`         | no       | float                                                                                            | the star's size squared | Output of GalaxySpace solar wind panels here                                                                                                                                                           |
| `weather`           | no       | `dust_storm`, `frozen_storm`, `lightning_storm`, `meteoric_rain`                                 | none                    | A storm that comes and goes. A dust storm hurts whoever stands under open sky, meteoric rain drops meteors, a lightning storm strikes lightning                                                        |
| `weatherFrequency`  | no       | float                                                                                            | `1`                     | Lightning storm rarity: about one strike per (value × 100) checks, so higher means rarer; below 0.01 means none. Only with `weather` `LIGHTNING_STORM`                                                 |
| `starType`          | no       | `subdwarf`, `dwarf`, `subgiant`, `giant`, `supergiant`, `hypergiant`, `blackhole`                | none                    | A star's type, shown on the GalaxySpace map                                                                                                                                                            |
| `starColor`         | no       | `brown`, `red`, `orange`, `yellow`, `white`, `lightblue`, `blue`, or a class `M1` to `O3`        | none                    | A star's color class, shown on the GalaxySpace map                                                                                                                                                     |
| `auraColor`         | no       | hex color                                                                                        | `starColor`'s color     | The color of the glow around a star on the GalaxySpace map, in place of the `starColor` color                                                                                                          |
| `habitableZone`     | no       | `[distance, width]`                                                                              | `[0, 0]`                | The band around a star the GalaxySpace map marks as habitable                                                                                                                                          |

`starType`, `starColor`, `auraColor` and `habitableZone` are read only in a system's `star` or a subsystem, and `orbitEccentricity` and `orbitOffset` in a subsystem as well; the rest only in a planet or moon. GalaxySpace draws its storms per planet, so a pack's storm acts but shows no sky of its own.

| `extraplanets` key | Required | Value                                                          | Default                                 | What it does                                                                                                                                     |
| ------------------ | -------- | -------------------------------------------------------------- | --------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------ |
| `pressure`         | no       | int, `0` to `100`                                              | none                                    | ExtraPlanets pressure. Above `0` it hurts a player without an ExtraPlanets space suit, and shows on its HUD                                      |
| `radiation`        | no       | int, `0` to `100`                                              | ExtraPlanets' default for other add-ons | ExtraPlanets radiation, which builds up in a player whose suit tier does not cover it                                                            |
| `temperatureDay`   | no       | float                                                          | `atmosphere.temperature`                | The thermal level by day, on ExtraPlanets' scale, which runs from about `-140` to `100`. Needs ExtraPlanets' tier 3 and 4 thermal padding option |
| `temperatureNight` | no       | float                                                          | `temperatureDay`                        | The thermal level by night                                                                                                                       |
| `lander`           | no       | `general`, `jupiter`, `saturn`, `mercury`, `neptune`, `uranus` | Galacticraft's lander                   | The ExtraPlanets lander a player comes down in, where `landing` is `lander`                                                                      |

### Changing another mod's bodies

*galacticraft bodies*

`<namespace>/celestial/*.json`

A file with `kind` `override` changes how a body that Galacticraft or another mod already registered looks on the map, instead of adding one. It applies once every mod has loaded, so it also reaches Galacticraft's own planets, which finish their setup late. Without Galacticraft the file is skipped.

```json
{
  "kind": "override",
  "body": "star.sol",
  "requires": ["galaxyspace"],
  "icon": "mypack:textures/gui/celestialbodies/sun.png",
  "galaxyspace": { "starType": "giant", "starColor": "orange", "auraColor": "#FF7A30" }
}
```

```json
{
  "kind": "override",
  "body": "planet.saturn",
  "ring": "mypack:textures/gui/saturn_ring.png",
  "ringSize": 3
}
```

| Key           | Required | Value                              | Default                | What it does                                                                                                                                    |
| ------------- | -------- | ---------------------------------- | ---------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------- |
| `kind`        | yes      | `override`                         |                        | Makes the file a change to a body that already exists                                                                                           |
| `body`        | yes      | translation key                    |                        | The body to change, in Galacticraft's key form, such as `star.sol` or `planet.saturn`                                                           |
| `icon`        | no       | texture path                       | the body's own         | The picture on the map                                                                                                                          |
| `ring`        | no       | texture path                       | the body's own, if any | A planet or moon only. A picture of the ring alone, in the form the `ring` map key takes. It is drawn in place of any ring the body already has |
| `ringSize`    | no       | float                              | `2.5`                  | The ring's width as a multiple of the body's width on the map                                                                                   |
| `ringFront`   | no       | text                               | `bottom`               | Which half of the `ring` picture passes in front of the body, as in the `ringFront` map key                                                     |
| `galaxyspace` | no       | object                             |                        | `starType`, `starColor` and `auraColor`, read as in [GalaxySpace and ExtraPlanets](#galaxyspace-and-extraplanets). They need GalaxySpace        |
| `requires`    | no       | list of mod ids or pack namespaces | none                   | The file is skipped unless all are present                                                                                                      |

The `body` is the key of the body's name: `star.<name>` for a system's main star, `planet.<name>`, `moon.<name>` or `satellite.<name>`. Galacticraft's own bodies are `star.sol`, `planet.overworld`, `planet.mercury`, `planet.venus`, `planet.mars`, `planet.jupiter`, `planet.saturn`, `planet.uranus`, `planet.neptune`, `planet.asteroids` (Asteroids module), `moon.moon` and `satellite.spacestation.overworld`. Case does not matter, so `planet.saturn` also finds ExtraPlanets' `Saturn`. Every body with that key is changed, and a key that matches none is logged as an error. A star's `starType` and `starColor` replace only those values and keep the rest of what GalaxySpace holds for it, such as its habitable zone.

A body's name and the text of its info panel are not set here. They come from the lang keys `<type>.<name>` and `gui.message.<name>.<line>.<0 or 1>.name`, where the line is `daynightcycle`, `surfacegravity`, `surfacecomposition`, `atmosphere` or `meansurfacetemp`. A lang file in the pack overrides them as it does any other. Unlike `body`, a lang key keeps the case the mod registered the body with: ExtraPlanets' Mercury is `planet.Mercury`.

What shows where:

| Change | Galacticraft map | GalaxySpace map                                     | ExtraPlanets map                             |
| ------ | ---------------- | --------------------------------------------------- | -------------------------------------------- |
| `icon` | yes              | yes, and the galaxy list reads the main star's icon | yes                                          |
| aura   | no               | yes                                                 | no                                           |
| ring   | yes              | yes, in place of the ring GalaxySpace draws         | yes, in place of the ring ExtraPlanets draws |

An override leaves a few things as they are: the description of a body on the GalaxySpace and ExtraPlanets maps, which they work out from their own data, a black hole's aura, which stays invisible, and the color of the orbit line. A ring cannot be taken away, only replaced. The sky a player sees inside another mod's dimension is drawn by that mod, so only a pack file at the same asset path as the mod's own texture reaches it.

[Contents](../../HOWTO.md#english) · [← Previous](05-creatures-and-hazards-2.md) · [Next →](06-the-world-2.md)
