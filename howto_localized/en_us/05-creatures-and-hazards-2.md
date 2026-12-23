[Contents](../../HOWTO.md#english) · [← Previous](05-creatures-and-hazards-1.md) · [Next →](06-the-world-1.md)

## Work orders

*creatures and hazards*

`<namespace>/orders/*.json`

The file name is yours to choose, only the folder is read, and several files stack. A file holds an `orders` list and, beside it, three settings for the whole pack; the first file that sets one decides it.

An order is a job that the entity variants named as its takers do for a player: they dig the blocks it names within its area, or carry its items over from other chests, and bring what they get to its chest. Every way of opening one works from a vanilla client:

- **A sign.** Place a sign on or beside a chest and write the order's `sign` word on its first line. The order opens at that chest, and the sign's second line shows how many items are still wanted. Breaking the sign, or the chest, cancels it.
- **A tool.** Right-click a worker, not sneaking, with a tool of the order's `tool` kind. The worker takes the tool, any tool it held comes back to you, and it works the order at the nearest chest within its area.
- **A stock chest.** Rename a chest to `stockName` in an anvil and place it. Each item in its first row is kept topped up to a full stack: workers fetch it from other chests within the area of the pack's first `haul` order, under that order's takers, priority and area.
- **A village plot.** A plot that names an `orderSign` stands the sign itself. The chest must be directly below the sign or beside it, and the plot's template must hold it. Any free worker the order's takers name (one no player hired and on no team) may work it, and it spawns free workers like any order. It pays no points, loot or function because no player opened it, so give it `standing` to keep it open. A sign whose word matches no order logs an error when its chunk loads. On a turned structure-map plot the sign sits relative to the whole map's footprint, so a piece smaller than its cell puts it off by the cell size minus the piece width.

```json
{
  "stockName": "Stock",
  "hire": "minecraft:emerald",
  "spawnCap": 1,
  "orders": [
    {
      "job": "mine",
      "blocks": "oreIron",
      "sign": "Mine",
      "tool": "pickaxe",
      "areaByTier": [8, 16, 24, 32],
      "limit": 64,
      "workers": 2,
      "priority": 1,
      "speed": 1.5,
      "wins": "mypack:ore_done",
      "points": 5,
      "loot": "mypack:miner_reward",
      "takers": ["mypack:miner", "team:Red", "tag:digger"]
    },
    {
      "job": "farm",
      "blocks": "cropWheat",
      "sign": "Farm",
      "tool": "hoe",
      "standing": 64,
      "area": 12,
      "takers": ["mypack:farmer"]
    },
    {
      "job": "haul",
      "blocks": "logWood",
      "sign": "Haul",
      "deliver": "chest",
      "takers": ["mypack:porter"]
    }
  ]
}
```

Two more orders. The first keeps its workers out of land the player who opened it may not dig. The second opens only for players who earned an advancement and belong to a team, only in winter and in the overworld. A player who does not qualify sees "You cannot open that order yet" and the order stays closed.

```json
{
  "orders": [
    {
      "job": "mine",
      "blocks": "oreIron",
      "sign": "Mine",
      "tool": "pickaxe",
      "claims": "owner",
      "takers": ["mypack:miner"]
    },
    {
      "job": "gather",
      "blocks": "logWood",
      "sign": "Chop",
      "advancement": "mypack:foresters_guild",
      "anyTeam": true,
      "seasons": ["winter"],
      "dimensions": ["0"],
      "takers": ["mypack:logger"]
    }
  ]
}
```

Settings beside `orders`:

| Key         | Required | Value     | Default | What it does                                                                                                                                                                             |
| ----------- | -------- | --------- | ------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `stockName` | no       | string    | `Stock` | The name that makes a placed chest a stock chest, matched without regard to case. Empty turns stock chests off                                                                           |
| `hire`      | no       | item name | none    | Hires a free worker: right-click it with this item, not sneaking, and it is yours and the item is used up. A free worker belongs to no player and no team. Metadata as `minecraft:dye:4` |
| `spawnCap`  | no       | int       | `1`     | How many workers one order may spawn at its chest when none comes to it. `0` spawns none                                                                                                 |

Order keys:

```json
{
  "job": "gather",
  "blocks": "oreIron",
  "wins": {
    "runs": "mypack:ore_done",
    "scriptFile": "scripts/ore_done.js",
    "args": { "bonus": 2 },
    "include": [ "scripts/lib/common.js" ]
  }
}
```

| Key                                                                                                           | Required              | Value                              | Default  | What it does                                                                                                                                                                                                                                                                                                                                                                     |
| ------------------------------------------------------------------------------------------------------------- | --------------------- | ---------------------------------- | -------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `job`                                                                                                         | yes                   | `gather`, `mine`, `farm` or `haul` |          | `gather` and `mine` dig the blocks `blocks` names, as the block itself or as what it drops, wherever one side is open to air or to a block that is not a full cube. `farm` harvests fully grown crops and replants each from its own seeds. `haul` carries the items `blocks` names out of other chests and containers into the order's chest                                    |
| `blocks`                                                                                                      | yes, except on `farm` | ore dictionary name                | none     | What the order wants, such as `oreIron`, `logWood` or `cropWheat`, matched without regard to case. On a `farm` order it limits the crops harvested to those that drop it                                                                                                                                                                                                         |
| `area`                                                                                                        | no                    | int                                | `16`     | How far from the chest the work reaches, in blocks along each axis                                                                                                                                                                                                                                                                                                               |
| `areaByTier`                                                                                                  | no                    | list of int                        | none     | The reach by the harvest level of the worker's tool: the first entry with no tool or level 0, then one entry per level, and the last entry for every level past the end. Overrides `area`                                                                                                                                                                                        |
| `deliver`                                                                                                     | no                    | `chest` or `self`                  | `chest`  | `chest` brings what is gathered to the order's chest. `self` keeps it in the worker's own storage, and the order counts it as it is gathered                                                                                                                                                                                                                                     |
| `limit`                                                                                                       | no                    | int                                | `64`     | How many items the order wants before it closes                                                                                                                                                                                                                                                                                                                                  |
| `standing`                                                                                                    | no                    | int                                | `0`      | Above `0` the order never closes: it keeps that many of its items in the chest and works whenever there are fewer. `limit` is then not read                                                                                                                                                                                                                                      |
| `wins`                                                                                                        | no                    | function id or object              | none     | Runs as each player the order rewards when it is filled: the player who opened it, or every online member of the team it was opened for. Takes a function id or the object form above this table, see Scripts in any definition in the Control chapter                                                                                                                           |
| `points`                                                                                                      | no                    | int                                | `0`      | Points credited to each rewarded player when the order is filled, in each objective that has `points.order` set to `true`. An order that never fills pays nothing                                                                                                                                                                                                                |
| `loot`                                                                                                        | no                    | loot table                         | none     | A loot table rolled once for each rewarded player when the order is filled. The items go into their inventory, or drop at their feet when it is full                                                                                                                                                                                                                             |
| `workers`                                                                                                     | no                    | int                                | `1`      | The most workers on the order at once                                                                                                                                                                                                                                                                                                                                            |
| `priority`                                                                                                    | no                    | int                                | `0`      | An idle worker takes the open order with the highest priority first, then the nearest                                                                                                                                                                                                                                                                                            |
| `takers`                                                                                                      | yes                   | list                               |          | Who may work it: a variant name, `team:<team>` for any member of a scoreboard team, or `tag:<tag>` for any entity carrying that tag                                                                                                                                                                                                                                              |
| `sign`                                                                                                        | no                    | string                             | none     | The word on a sign's first line that opens the order, matched without regard to case                                                                                                                                                                                                                                                                                             |
| `speed`                                                                                                       | no                    | number                             | `1`      | Multiplies the worker's dig speed. `2` digs twice as fast as a player with the same tool                                                                                                                                                                                                                                                                                         |
| `claims`                                                                                                      | no                    | `ignore` or `owner`                | `ignore` | `owner` makes workers skip every block or chest that the player who opened the order may not break: inside a claim that player is not a member of, or where a zone's `break` rule refuses the block. A claim whose opener is offline counts as closed, and an order a village plot opened has no opener, so it skips every claimed block. `ignore` works wherever the blocks are |
| `advancement`                                                                                                 | no                    | advancement name                   | none     | A player opens the order (sign, tool or stock chest) only once they have this advancement                                                                                                                                                                                                                                                                                        |
| `team`, `objective` and `scoreAtLeast`, `dietAtLeast` and `dietCount`, `tag`, `notTeam`, `anyTeam`, `scoreOf` | no                    | as in a recipe lock                | none     | The standing the opening player needs, checked as for a recipe lock                                                                                                                                                                                                                                                                                                              |
| `gate`                                                                                                        | no                    | gate key                           | none     | The opening player must have unlocked this gate                                                                                                                                                                                                                                                                                                                                  |
| `data`                                                                                                        | no                    | data checks                        | none     | Player data the opening player must meet, written as a spawn gate's `data` is                                                                                                                                                                                                                                                                                                    |
| `seasons` and `dimensions`                                                                                    | no                    | lists                              | none     | The order opens only in these seasons and these dimensions                                                                                                                                                                                                                                                                                                                       |
| `tool`                                                                                                        | no                    | tool kind                          | none     | The tool kind, such as `pickaxe`, `axe`, `shovel` or `hoe`, that gives a worker this order by right-click. A worker whose tool cannot harvest a block goes back to the chest for one of this kind                                                                                                                                                                                |

**How a worker works.** A variant a taker names, or every variant when any taker is a team or a tag, looks for work once a second while idle. It takes the best open order whose chest is within its area plus 32 blocks, holds it on a lease that lapses when it stops working, and keeps the lease through a save and reload. Digging takes as long as it would take a player holding the worker's tool, Efficiency included, and Fortune counts toward the drops; Silk Touch does not. What it digs goes into its `storage` items when the variant has them, otherwise into its off hand, never onto the ground. When it can carry no more, it walks to the chest and puts everything in. Each block wears the tool, and a worker whose tool breaks goes back to the chest for another of the same kind, or rests for a minute when there is none. A worker drops its tool and what is in its hands when it dies, and its storage spills once, as storage always does. `mobGriefing` does not stop it, since a player asked for the work.

**Who works for whom.** When the player who opens an order is on a scoreboard team, only that team's workers take it. Otherwise the order belongs to that player, and a worker belongs to the first player who gives it a job, by a tool, by `hire` or by taking that player's order; from then on it works only that player's orders. A free worker hired or handed a tool by a player on a team joins that team.

**Spawning at the chest.** An order that has had no worker for ten seconds spawns one of its variant takers beside its chest, up to `spawnCap` for that order. The worker it spawns belongs to the order's team or player.

## Exposures

*creatures and hazards*

`<namespace>/exposures/*.json`

The file's path is the hazard's name, and its death message comes from the lang key `death.attack.rdpl.<file name>`.

A pack-defined hazard: named blocks, items, dimensions, biomes, structures, cave regions, heights and seasons expose players standing near those blocks, carrying those items or staying in those dimensions, in levels, each level applying effects and periodic damage. A hazard can also be caught from mobs and players nearby, or fall with the rain ([Contagion and weather](#contagion-and-weather)). One file defines one hazard; several run side by side. The per-key defaults are the numbers Immersive World's radiation uses.

```json
{
  "blocks": [ "mypack:nuclear_waste=2", "mypack:uranium_ore" ],
  "items": [ "mypack:nuclear_waste", "#oreUranium=2" ],
  "dimensions": [ "-1" ],
  "biomes": [ "minecraft:desert=2", "#SANDY" ],
  "structures": [ "Village", "mypack:ruin=2" ],
  "caveRegions": [ "mypack:glowcave=2" ],
  "heights": [ "-64:0=2", "200:=1" ],
  "seasons": [ "summer", "winter=2" ],
  "seasonDimension": "mypack:skylands",
  "immunity": "mypack:antirad",
  "immuneItems": [ "mypack:hazmat_helmet", "#itemHazmat" ],
  "immuneTeams": [ "scientists" ],
  "onClear": "mypack:rad/clear",
  "scanInterval": 20,
  "range": 10,
  "sourcesForNextLevel": 4,
  "skipsCreative": true,
  "levels": [
    { "effect": "mypack:radiation_1", "onEnter": "mypack:rad/low", "damage": 4.0, "damageInterval": 160,
      "effects": [ { "potion": "minecraft:nausea", "duration": 0, "amplifier": 0, "ambient": false, "showParticles": false },
                   { "potion": "minecraft:hunger" } ] },
    { "effect": "mypack:radiation_2", "onEnter": "mypack:rad/high", "damage": 8.0, "damageInterval": 120,
      "effects": [ { "potion": "minecraft:nausea", "amplifier": 1 }, { "potion": "minecraft:hunger", "amplifier": 1 } ] }
  ]
}
```

`onClear` and each level's `onEnter` also take the object form, shown here with both:

```json
{
  "onClear": {
    "runs": "mypack:rad/clear",
    "scriptFile": "scripts/rad_clear.js",
    "args": { "sound": "mypack:geiger_off" }
  },
  "levels": [
    { "effect": "mypack:radiation_1", "onEnter": { "include": [ "scripts/lib/rad.js" ], "scriptFile": "scripts/rad_low.js" } }
  ]
}
```

| Key                   | Required          | Value                                        | Default          | What it does                                                                                                                                                                                                                                                                              |
| --------------------- | ----------------- | -------------------------------------------- | ---------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `blocks`              | one of the eleven | list of `block` or `block=level`             |                  | Blocks that expose a player standing near them. No level means 1                                                                                                                                                                                                                          |
| `items`               | one of the eleven | list of `item` or `item=level`               |                  | Items that expose a player carrying or wearing them, in the inventory, the off hand, the armor slots and the Baubles slots. A name may also be `#ore`, `*` or any form an item name takes elsewhere                                                                                       |
| `dimensions`          | one of the eleven | list of `dim` or `dim=level`                 |                  | Dimension ids or `namespace:name` of a pack dimension file that expose any player in them                                                                                                                                                                                                 |
| `biomes`              | one of the eleven | list of `biome` or `biome=level`             |                  | Biomes that expose any player standing in them. `#` names a BiomeDictionary type                                                                                                                                                                                                          |
| `environments`        | one of the eleven | list of `environment` or `environment=level` |                  | Environments that expose any player in the dimension while they are on, named as the dimension file names them. `default` counts too. No level means 1                                                                                                                                    |
| `structures`          | one of the eleven | list of `structure` or `structure=level`     |                  | Structures that expose a player inside them. A pack structure counts within `range` blocks                                                                                                                                                                                                |
| `caveRegions`         | one of the eleven | list of `region` or `region=level`           |                  | Cave regions that expose a player in them. A bare name takes this file's namespace                                                                                                                                                                                                        |
| `heights`             | one of the eleven | list of `from:to=level`                      |                  | Y bands that expose a player in them. Leave one side empty for no limit                                                                                                                                                                                                                   |
| `seasons`             | one of the eleven | list of `season` or `season=level`           |                  | Seasons of a pack dimension's season cycle that expose any player while they are in force, named as the dimension's `seasons.order` names them. No level means 1. A dimension without seasons never matches                                                                               |
| `seasonDimension`     | no                | dimension id or `namespace:name`             | the player's own | The dimension whose season cycle `seasons` reads. Leave it out to read the dimension the player is in                                                                                                                                                                                     |
| `levels`              | yes               | list of levels                               |                  | The severity ladder, first entry is level 1. A player gets the highest level any source reaches                                                                                                                                                                                           |
| `immunity`            | no                | potion name                                  | none             | An effect whose bearer is not exposed at all                                                                                                                                                                                                                                              |
| `immuneItems`         | no                | list of item names                           | none             | An entity wearing or holding any one of these (armor slots, both hands and the Baubles slots) is not exposed at all, like `immunity`. A name may also be `#ore` or `*`. Name one piece per suit part; any single piece is enough. An unknown item name is logged as an error and ignored. |
| `immuneTeams`         | no                | list of scoreboard team names                | none             | Members of these teams (pack team files or `/scoreboard teams`) are not exposed. An unknown team name never matches.                                                                                                                                                                      |
| `onClear`             | no                | function id or object                        | none             | Runs as the player when their level drops to 0, including when they switch to creative. Takes a function id or the object form above this table, see Scripts in any definition in the Control chapter.                                                                                    |
| `scanInterval`        | no                | ticks                                        | `20`             | How often surroundings and inventory are checked                                                                                                                                                                                                                                          |
| `range`               | no                | blocks                                       | `10`             | How far a block's exposure reaches, as a sphere                                                                                                                                                                                                                                           |
| `sourcesForNextLevel` | no                | int                                          | `0`              | This many nearby sources of one level push it one level further. `0` turns that off                                                                                                                                                                                                       |
| `skipsCreative`       | no                | boolean                                      | `true`           | `true`: creative and spectator players are left alone. `false`: they are affected too                                                                                                                                                                                                     |

### Levels

*exposures*

Each level:

| Key              | Required | Value                 | Default | What it does                                                                                                                                                                                  |
| ---------------- | -------- | --------------------- | ------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `effect`         | yes      | potion name           |         | The effect that marks the level on the player. Its presence drives the damage, so it should be one the pack defines for this                                                                  |
| `damage`         | no       | half-hearts           | `0`     | Damage dealt every `damageInterval` ticks while the level holds. It ignores armor                                                                                                             |
| `damageInterval` | no       | ticks                 | `160`   | How often that damage lands                                                                                                                                                                   |
| `effects`        | no       | list of effects       | none    | Extra effects applied alongside, the same shape potion types use. Without a `duration` they follow the scan window                                                                            |
| `onEnter`        | no       | function id or object | none    | Runs as the player each time the level changes to this level, up or down. Takes a function id or the object form shown under Exposures, see Scripts in any definition in the Control chapter. |

The first check after a player joins shows no cards: a player found at level 0 is left alone, so `onClear` does not run, and one found above 0 runs that level's `onEnter`.

Immunity has three forms, and any of them leaves the bearer unexposed: the `immunity` potion, one of the `immuneItems` worn or held, or membership in one of the `immuneTeams`. A level change runs the new level's `onEnter` (a function id or the object form), or `onClear` when the level falls to 0. The functions run at permission level 2 with @s the player, after the level's marker effect is applied. The first check after joining sets the starting level without firing, so a player who logs in already exposed runs nothing until the level changes, and a respawn keeps the level. The same change also fires the `exposure_level` card trigger.

The level effects last slightly past the next scan, so walking away lets them lapse on their own. Death by exposure damage reads its message from `death.attack.rdpl.<file name>`, which the pack's lang files supply.

A source that holds at the player's feet is checked every scan, so it ends the moment the player leaves it.

### Contagion and weather

*exposures*

Two more sources, written in the same file. Carriers and exposed bearers pass the hazard on to the catchers around them, and rain or thunder exposes players it falls on.

```json
{
  "carriers": [ "minecraft:zombie_villager=2" ],
  "contagious": true,
  "catchers": [ "minecraft:player", "minecraft:villager" ],
  "contagionRange": 4,
  "contagionChance": 0.1,
  "contagionDuration": 1200,
  "weather": [ "rain", "thunder=2" ],
  "weatherDimensions": [ "0" ],
  "levels": [ { "effect": "mypack:sickness_1", "damage": 1.0 }, { "effect": "mypack:sickness_2", "damage": 2.0, "damageInterval": 80 } ]
}
```

| Key                 | Required          | Value                              | Default            | What it does                                                                                                            |
| ------------------- | ----------------- | ---------------------------------- | ------------------ | ----------------------------------------------------------------------------------------------------------------------- |
| `carriers`          | one of the eleven | list of `entity` or `entity=level` |                    | Mobs, or `minecraft:player`, that always pass the hazard on at that level. No level means 1                             |
| `contagious`        | no                | boolean                            | `false`            | `true`: anyone exposed passes the hazard on at the level they hold. `false`: it does not spread                         |
| `catchers`          | no                | list of entity names               | `minecraft:player` | Who can catch it. A mob catches it only from carriers and bearers, never from blocks, items or weather                  |
| `contagionRange`    | no                | blocks                             | `4`                | How far a carrier or bearer reaches, as a sphere                                                                        |
| `contagionChance`   | no                | `0` to `1`                         | `0.1`              | The chance, at every scan of the carrier or bearer, that each catcher in reach catches it                               |
| `contagionDuration` | no                | ticks                              | `1200`             | How long a caught hazard holds the level caught. Catching it again starts the time over                                 |
| `weather`           | one of the eleven | list of `kind` or `kind=level`     |                    | `rain` exposes a player the rain falls on: open sky overhead in a biome where it rains. `thunder` counts during a storm |
| `weatherDimensions` | no                | list of `dim`                      | every dimension    | Dimension ids or `namespace:name` of a pack dimension file where the weather exposes                                    |
| `inDimensions`      | no                | list of `dim`                      | every dimension    | Dimension ids or `namespace:name` of a pack dimension file. When set, the file exposes players only in these dimensions |

A caught hazard counts as one more source in the scan, the highest level winning as with any other, and `immunity` protects against it as well. Nothing spreads unless `contagionRange` and `contagionChance` are above `0` and the file names `carriers` or sets `contagious`, and mobs are only looked at when some file does.

---

[Contents](../../HOWTO.md#english) · [← Previous](05-creatures-and-hazards-1.md) · [Next →](06-the-world-1.md)
