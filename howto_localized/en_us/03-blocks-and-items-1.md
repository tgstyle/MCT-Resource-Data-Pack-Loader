[Contents](../../HOWTO.md#english) · [← Previous](02-how-packs-work.md) · [Next →](03-blocks-and-items-2.md)

# Blocks and items

## Blocks

*blocks and items*

`<namespace>/blocks/*.json`

The file's path is the block's registry name, so `mypack/blocks/ruby_ore.json` registers `mypack:ruby_ore`. The keys inside `variants` name that one block's metadata values; they are not blocks of their own.

Every key, shown at once. A real file writes only the ones it needs. A key marked for one type is read only by that type.

```json
{
  "inherits": "mypack:ore_template",
  "type": "ore",
  "material": "rock",
  "soundType": "stone",
  "mapColor": "red",
  "harvestTool": "pickaxe",
  "harvestToolLevel": 2,
  "silkHarvest": true,
  "opensWith": "mypack:ruby_key",
  "openSound": "block.chest.open",
  "expDrop": { "min": 3, "max": 7 },
  "creativeTab": "mypack:tab",
  "renderLayer": "solid",
  "opaque": true,
  "fullCube": true,
  "lightOpacity": 255,
  "slipperiness": 0.6,
  "flammability": 0,
  "fireSpread": 0,
  "enchantPower": 0.0,
  "explosionResistanceDivisor": 1.0,
  "modelBlock": "minecraft:stone",
  "modelMeta": 0,
  "itemModel": "state",
  "tint": "biome",
  "plantTypes": ["plains", "crop"],
  "behavesAs": ["till", "path"],
  "bounds": [0.0, 0.0, 0.0, 1.0, 1.0, 1.0],
  "collision": [0.0, 0.0, 0.0, 1.0, 0.875, 1.0],
  "speedFactor": 1.0,
  "jumpFactor": 1.0,
  "requires": ["mypack"],
  "particle": "colored",
  "particleColor": "C0304A",
  "smoke": true,
  "leafSapling": "mypack:ruby_sapling",
  "leafSaplingChance": 5,
  "seed": "mypack:ruby_seed",
  "produce": "mypack:ruby_fruit",
  "maxAge": 7,
  "growth": { "stages": 8 },
  "sapling": { "log": "mypack:ruby_log", "leaves": "mypack:ruby_leaves" },
  "portal": { "dimension": 12 },
  "needsOxygen": true,
  "container": { "rows": 3, "columns": 9 },
  "bell": { "swing": true, "sound": "minecraft:block.note.bell", "resonateSound": "minecraft:block.note.chime" },
  "contactDamage": { "amount": 1.0, "damageType": "hot_floor", "every": 20, "skipsFireImmune": true, "sneakSafe": false },
  "particles": [ { "type": "flame", "chance": 0.2, "count": 1, "spread": 0.5 } ],
  "randomTick": { "becomes": "mypack:cooled_rock", "chance": 0.05, "sound": "minecraft:block.fire.extinguish" },
  "detector": "gate_sensor",
  "detectorOnPlace": true,
  "variants": {
    "ruby_ore": {
      "meta": 0,
      "hardness": 3.0,
      "resistance": 5.0,
      "light": 0,
      "harvestLevel": 2,
      "rarity": "rare",
      "maxSize": 64,
      "oreDict": ["oreRuby"],
      "drops": [
        { "block": "mypack:ruby", "amount": { "min": 1, "max": 2 }, "bonusChance": [1, 2] }
      ]
    },
    "deep_ruby_ore": {
      "meta": 1,
      "hardness": 4.5,
      "resistance": 8.0,
      "light": 3,
      "contactDamage": { "amount": 0 }
    }
  }
}
```

### Types

*blocks*

| Type         | What you get                                                                                                                                                                                                                                |
| ------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `basic`      | A plain block. Used when `type` is missing                                                                                                                                                                                                  |
| `ore`        | Drops something other than itself, with fortune and silk touch                                                                                                                                                                              |
| `falling`    | Falls like sand or gravel                                                                                                                                                                                                                   |
| `slab`       | Bottom, top and double, and two of them merge in hand                                                                                                                                                                                       |
| `stairs`     | Corners and slopes handled for you                                                                                                                                                                                                          |
| `fence`      | Connects to its neighbors, and to fences from other mods                                                                                                                                                                                    |
| `pane`       | Connects like glass panes                                                                                                                                                                                                                   |
| `wall`       | Connects like cobblestone walls, with the post shape                                                                                                                                                                                        |
| `door`       | Two blocks tall, opens by hand and answers to redstone. Uses one variant, since the rest of the metadata carries the hinge, the facing and whether it is open                                                                               |
| `trapdoor`   | A hinged flap on the top or bottom of a block, opened by hand or by redstone. One variant, the metadata carries the facing, the half and whether it is open                                                                                 |
| `fence_gate` | A gate in a fence line, opened by hand or by redstone, and lowered where it meets a wall. One variant                                                                                                                                       |
| `banner`     | A banner on a post or against a wall, sixteen standing rotations, carrying your own design. Registers a second block named `<name>_wall` for the hanging one                                                                                |
| `ladder`     | Climbable, placed against a wall                                                                                                                                                                                                            |
| `torch`      | Wall and floor placement, with a particle                                                                                                                                                                                                   |
| `portway`    | Adds itself to the list of stops of whoever uses it and opens a menu to travel to any of them, across dimensions. Its block entity holds only a name                                                                                        |
| `bell`       | A bell like the one villages have from 1.14 on: rings when used on its side, by redstone or when a projectile strikes it, swings in its frame, and makes nearby raiders glow. One variant, the metadata carries the facing and how it hangs |
| `log`        | Rotates to the face you place it against, and is registered as `logWood` in the ore dictionary so tree felling and Blast Plaster treat it as a trunk                                                                                        |
| `pillar`     | Rotates to the face you place it against like `log`, but is not registered in the ore dictionary, so tree felling and Blast Plaster leave it alone                                                                                          |
| `carpet`     | A thin layer one sixteenth of a block tall, like vanilla carpet. It cannot be placed over air, and breaks and drops when the block under it goes                                                                                            |
| `leaves`     | Decays, shears, tints and drops a sapling, and is registered as `treeLeaves` in the ore dictionary                                                                                                                                          |
| `sapling`    | Grows into a tree or into one of your structures                                                                                                                                                                                            |
| `crop`       | Grows through stages, drops a seed and a produce item; with `tall`, several blocks tall                                                                                                                                                     |
| `flower`     | A one-block plant standing on soil; with `tall`, several blocks tall, placed whole                                                                                                                                                          |
| `cane`       | Grows upward in a column, like reeds or cactus                                                                                                                                                                                              |
| `vine`       | Climbs and hangs on the sides of blocks                                                                                                                                                                                                     |
| `portal`     | Sends whatever walks in to another dimension                                                                                                                                                                                                |
| `container`  | Holds an inventory a player can open, of any size, and can fill itself from a loot table the first time it is opened. Draws as an ordinary block or as a chest, whichever the pack asks for                                                 |

### File keys

*blocks*

| Key                          | Required                              | Value                                                     | Default                                                                                                      | What it does                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| ---------------------------- | ------------------------------------- | --------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `variants`                   | yes, unless `compressable` names `of` | object of variant name to variant                         |                                                                                                              | One entry per metadata value. The key names that value in the blockstate, the model path and the lang key. The registry name comes from the file's own path                                                                                                                                                                                                                                                                                               |
| `type`                       | no                                    | one of the types above                                    | `basic`                                                                                                      | Which shape the block takes                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `material`                   | no                                    | one of the [block materials](11-reference.md#value-lists) | `rock`; `banner`: `wood`                                                                                     | Mining behavior, pistons, fire and liquids                                                                                                                                                                                                                                                                                                                                                                                                                |
| `soundType`                  | no                                    | one of the [sound types](11-reference.md#value-lists)     | `stone`; `wood` for a `log`, `plant` for `leaves` and a `crop`, the `modelBlock`'s for `stairs` and a `wall` | Footsteps, breaking and placing                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `mapColor`                   | no                                    | one of the [map colors](11-reference.md#value-lists)      | from the material                                                                                            | How it looks on a map                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `harvestTool`                | no                                    | `pickaxe`, `axe`, `shovel`                                | `pickaxe`                                                                                                    | Which tool harvests it                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `harvestToolLevel`           | no                                    | int, 0 or more                                            | `0`                                                                                                          | 0 wood, 1 stone, 2 iron, 3 diamond, and higher for tools of a higher material `harvestLevel`                                                                                                                                                                                                                                                                                                                                                              |
| `silkHarvest`                | no                                    | boolean                                                   | `true`                                                                                                       | `true`: silk touch returns the block itself. `false`: it does not                                                                                                                                                                                                                                                                                                                                                                                         |
| `opensWith`                  | no                                    | item id                                                   | none                                                                                                         | Makes the block a lockbox: breaking it drops the block itself, and right-clicking with the named item consumes one, plays the block's break sound, pays out the variant's `drops` list and removes the block. Any other click shows the action-bar line `tile.<pack>:<block>.<variant>.locked` from the lang files                                                                                                                                        |
| `openSound`                  | no                                    | sound name                                                | the break sound                                                                                              | What a lockbox plays when opened instead of its break sound                                                                                                                                                                                                                                                                                                                                                                                               |
| `expDrop`                    | no                                    | object with `min` and `max`                               | none                                                                                                         | Experience dropped when broken without silk touch                                                                                                                                                                                                                                                                                                                                                                                                         |
| `creativeTab`                | no                                    | tab name                                                  | none                                                                                                         | The tab it appears in                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `renderLayer`                | no                                    | `solid`, `cutout`, `cutout_mipped`, `translucent`         | to suit the type                                                                                             | How it is drawn. By default `cutout_mipped` for `pane` and `leaves`, `cutout` for `sapling`, `flower`, `cane`, `vine`, `ladder`, `torch`, `door`, `trapdoor` and `bell`, `translucent` for `portal`, otherwise `solid` (or `cutout` when `opaque` is false). This also applies to a model you supply yourself; a value you set wins                                                                                                                       |
| `opaque`                     | no                                    | boolean                                                   | `true`                                                                                                       | `true`: it blocks sight and light entirely. `false`: sight and light pass through it; the default is `false` for `sapling`, `flower`, `crop`, `cane` and `vine`                                                                                                                                                                                                                                                                                           |
| `fullCube`                   | no                                    | boolean                                                   | same as `opaque`                                                                                             | `true`: it fills its whole space. `false`: it does not                                                                                                                                                                                                                                                                                                                                                                                                    |
| `lightOpacity`               | no                                    | 0 to 255                                                  | `255` when opaque, else `0`                                                                                  | How much light it absorbs                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `slipperiness`               | no                                    | float                                                     | `0.6`                                                                                                        | Ice is `0.98`                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `flammability`               | no                                    | int                                                       | `0`                                                                                                          | How readily fire consumes it                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `fireSpread`                 | no                                    | int                                                       | `0`                                                                                                          | How readily fire spreads from it                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `enchantPower`               | no                                    | number, 0 to 15                                           | `0`                                                                                                          | How much this block adds to an enchanting table's power when it stands in the ring around the table, as bookshelves do. A bookshelf is `1`; the table reads at most 15 power in all                                                                                                                                                                                                                                                                       |
| `explosionResistanceDivisor` | no                                    | float                                                     | `1.0`                                                                                                        | Divides each variant's `resistance` against explosions                                                                                                                                                                                                                                                                                                                                                                                                    |
| `modelBlock`                 | no                                    | block name                                                | `minecraft:stone`                                                                                            | Block whose model is borrowed when yours has none                                                                                                                                                                                                                                                                                                                                                                                                         |
| `modelMeta`                  | no                                    | int                                                       | `0`                                                                                                          | Which variant of that model                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `itemModel`                  | no                                    | `state`, `item`                                           | `state`                                                                                                      | `state` follows the blockstate, `item` looks for its own file                                                                                                                                                                                                                                                                                                                                                                                             |
| `tint`                       | no                                    | `biome`, `none`, or a hex color                           | none                                                                                                         | Needs a `tintindex` in the model to show                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `plantTypes`                 | no                                    | list of [plant types](11-reference.md#value-lists)        | none                                                                                                         | What can be planted on it                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `behavesAs`                  | no                                    | list of `till`, `path`, `bush`, `animals`                 | none                                                                                                         | Vanilla behaviors to take on                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `blocksSpawns`               | no                                    | object with `radius`, `mobs`, `entities`                  | none                                                                                                         | Natural mob spawns within `radius` of this block are stopped. See [Spawn and weather shields](#spawn-and-weather-shields)                                                                                                                                                                                                                                                                                                                                 |
| `blocksWeather`              | no                                    | object with `radius`                                      | none                                                                                                         | Rain and snow stop in the columns within `radius` of this block. See [Spawn and weather shields](#spawn-and-weather-shields)                                                                                                                                                                                                                                                                                                                              |
| `bounds`                     | no                                    | list of six numbers, 0 to 1                               | full block                                                                                                   | The outline you aim at, as `[x1, y1, z1, x2, y2, z2]`, and the collision box too unless `collision` sets its own                                                                                                                                                                                                                                                                                                                                          |
| `collision`                  | no                                    | `false`, or a list of six numbers, 0 to 1                 | the block's own                                                                                              | What entities bump into and stand on, as `[x1, y1, z1, x2, y2, z2]`. `false`: they pass straight through. A box or value that is not valid is logged and ignored                                                                                                                                                                                                                                                                                          |
| `speedFactor`                | no                                    | number, 0 or more                                         | `1`                                                                                                          | Each tick an entity spends on the block, its speed is multiplied by this. Below `1` slows it, above `1` speeds it up                                                                                                                                                                                                                                                                                                                                      |
| `jumpFactor`                 | no                                    | number, 0 or more                                         | `1`                                                                                                          | Multiplies the jump of a mob or player jumping off the block. `0` stops jumping. Slimes and ridden horses ignore it                                                                                                                                                                                                                                                                                                                                       |
| `requires`                   | no                                    | list of mod ids or pack namespaces                        | none                                                                                                         | The file is skipped unless all are present                                                                                                                                                                                                                                                                                                                                                                                                                |
| `particle`                   | torch only                            | `none`, `flame`, `colored`                                | `flame`                                                                                                      | The particle above a torch; for particles on any block see `particles`                                                                                                                                                                                                                                                                                                                                                                                    |
| `particleColor`              | torch only                            | hex color                                                 | `FFFFFF`                                                                                                     | Used when `particle` is `colored`                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `smoke`                      | torch only                            | boolean                                                   | `true`                                                                                                       | `true`: it smokes. `false`: it does not                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `contactDamage`              | no                                    | object                                                    | none                                                                                                         | Hurts what stands on the block. See [Contact damage and particles](#contact-damage-and-particles)                                                                                                                                                                                                                                                                                                                                                         |
| `particles`                  | no                                    | list of objects                                           | none                                                                                                         | Particles the block gives off by itself, for any type. See [Contact damage and particles](#contact-damage-and-particles)                                                                                                                                                                                                                                                                                                                                  |
| `randomTick`                 | no                                    | object                                                    | none                                                                                                         | The block turns into another block on its own random tick. `becomes` is the block state it turns into (required), `chance` is the odds per random tick (`0` to `1`, default `1`), `sound` is a sound played at the block when it turns (default none). Needs the world's `randomTickSpeed` above 0. Plain blocks and the types built on them, not plants, fluids or other types with their own tick. A block with `spreadsOnto` keeps spreading as before |
| `detector`                   | no                                    | name, such as `gate_sensor`                               | none                                                                                                         | Makes the block report redstone changes. It gets a `powered` block state, which turns on and off as redstone power reaches and leaves it, and fires a `detector_change` event. Works on `basic`, `ore` and `container` blocks only, with at most 8 variants (meta 0 to 7). Otherwise RDPL logs an error and ignores `detector`, and keeps the variants                                                                                                    |
| `detectorOnPlace`            | no                                    | boolean                                                   | `false`                                                                                                      | Only with `detector`. `true`: placing the block also fires `detector_change`, whether it is powered or not. `false`: it fires only when its power changes later                                                                                                                                                                                                                                                                                           |
| `leafSapling`                | leaves only                           | block name                                                | none                                                                                                         | The sapling they drop                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `leafSaplingChance`          | leaves only                           | int                                                       | `5`                                                                                                          | Percent chance, 0 to 100, that a broken leaf drops the sapling. Higher drops it more often, and each Fortune level adds 2                                                                                                                                                                                                                                                                                                                                 |
| `seed`                       | crop only                             | item name                                                 | `minecraft:wheat_seeds`                                                                                      | The item that plants it, and what an unripe crop drops                                                                                                                                                                                                                                                                                                                                                                                                    |
| `produce`                    | crop only                             | item name                                                 | `minecraft:wheat`                                                                                            | What harvesting yields                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `maxAge`                     | crop only                             | int                                                       | `7`                                                                                                          | How many growth stages                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `growth`                     | plants only                           | object                                                    | none                                                                                                         | See [Growth](#growth)                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `tall`                       | crop, flower                          | object                                                    | none                                                                                                         | Several blocks tall. See [Tall plants](#tall-plants)                                                                                                                                                                                                                                                                                                                                                                                                      |
| `sapling`                    | sapling only                          | object                                                    | none                                                                                                         | See [Saplings](#saplings)                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `needsOxygen`                | crop, flower, sapling, leaves         | boolean                                                   | `true`                                                                                                       | `true`: with GalaxySpace, a `crop`, `flower`, `sapling` or `leaves` withers where there is no oxygen. `false`: it does not wither for want of oxygen. See [Oxygen](#oxygen)                                                                                                                                                                                                                                                                               |
| `portal`                     | portal only                           | object                                                    | none                                                                                                         | See [Portals and gates](06-the-world-2.md#portals-and-gates)                                                                                                                                                                                                                                                                                                                                                                                              |
| `container`                  | container only                        | object                                                    | none                                                                                                         | See [Containers](#containers)                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `portway`                    | portway only                          | object                                                    | none                                                                                                         | See [Portways](#portways)                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `bell`                       | bell only                             | object                                                    | none                                                                                                         | See [Bells](#bells)                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `tagged`                     | no                                    | `true` or `false`                                         | `true`                                                                                                       | Only for `log`: `false` leaves the block out of the `logWood` ore dictionary name, which is what `pillar` does                                                                                                                                                                                                                                                                                                                                            |
| `weight`                     | no                                    | number from 0 up                                          | none                                                                                                         | Carried weight of the block's item, in the weights files' unit. Beats every weights file entry. See [Item weights](04-crafting-loot-and-trade.md#item-weights)                                                                                                                                                                                                                                                                                            |

A block with `detector` reports redstone changes to scripts, as a [`detector_change` event](09-control-1.md#script-events). Its `powered` state is saved with the world, so a restart loses nothing. Both states draw with the variant the blockstate file already names, and the model is the same for each, so the blockstate needs no `powered` variants. A detector placed beside power records it as powered without firing, unless `detectorOnPlace` is `true`. Adding `detector` to blocks already placed loads them unpowered, and they report at their next neighbor update. Removing `detector` from a pack while a detector is powered loads that block as an unnamed placeholder variant, so unpower the detectors before you remove the key.

### Contact damage and particles

*blocks*

```json
{
  "type": "basic",
  "material": "rock",
  "contactDamage": { "amount": 2.0, "damageType": "hot_floor", "every": 20, "skipsFireImmune": true, "sneakSafe": false },
  "particles": [
    { "type": "flame", "chance": 0.2, "count": 1, "spread": 0.5 },
    { "type": "smoke", "chance": 0.1, "count": 1, "spread": 0.4 }
  ],
  "variants": {
    "ember": { "meta": 0 },
    "cinder": { "meta": 1, "contactDamage": { "amount": 0 }, "particles": [] }
  }
}
```

Any block type takes both keys, except fluids (use their `creatures` keys). `contactDamage` hurts living creatures standing on the block, like vanilla magma does: every `every` ticks each takes `amount` of `damageType`. A sneaking player is hurt too unless `sneakSafe` is `true`, which is how magma behaves. Items and other non-living entities are not hurt. `particles` draws each entry on every client near the block, a few times a second: with the given `chance`, `count` particles of `type` at a random spot within `spread` blocks of the block's center, over its top face. A variant's own `contactDamage` or `particles` replaces the file's. Compressed layers copy neither.

| Key                             | Required | Values               | Default     | Meaning                                                                                                                |
| ------------------------------- | -------- | -------------------- | ----------- | ---------------------------------------------------------------------------------------------------------------------- |
| `contactDamage.amount`          | no       | float, 0 to 1000     | `1.0`       | Damage per hit; `0` means none                                                                                         |
| `contactDamage.damageType`      | no       | text                 | `hot_floor` | Damage source: `hot_floor`, `in_fire`, `on_fire`, `lava`, `drown`, `magic`, `wither`, `generic`, or a name of your own |
| `contactDamage.every`           | no       | int ticks, 1 or more | `20`        | Ticks between hits                                                                                                     |
| `contactDamage.skipsFireImmune` | no       | `true` or `false`    | `true`      | `true`: fire immune creatures are not hurt                                                                             |
| `contactDamage.sneakSafe`       | no       | `true` or `false`    | `false`     | `true`: a sneaking player is not hurt                                                                                  |
| `particles[].type`              | yes      | particle name        |             | The particle, by the names the `particle` key of a heart style takes; one that needs arguments is skipped              |
| `particles[].chance`            | no       | float, 0 to 1        | `0.2`       | Chance of a puff each time the game animates the block                                                                 |
| `particles[].count`             | no       | int, 1 to 16         | `1`         | Particles per puff                                                                                                     |
| `particles[].spread`            | no       | float, 0 to 4        | `0.5`       | How far from the center, and how far above the top, they appear                                                        |

### Compressed layers

*blocks*

`compressable` stacks layers on the lowest-meta variant of a block file. That variant is layer 0, and only one set of layers is made per file. Layers 1 to 16 take metas 0 to 15 of `<name>_compressed`, and layers 17 to 20 take metas of `<name>_compressed_2`. Hardness and resistance grow with each layer, each layer drops itself, and tool and sound come from the base.

Each layer also gets an ore dictionary name, `compressed<Name><n>x`, and a texture that is darker than the one below with a growing frame. A base that burns gives each layer ten times the burn time of the layer below.

A `container` block or a block with a `detector` cannot be the base, since the layers are plain blocks without either. RDPL logs an error and makes no layers for it.

A file with no block of its own can compress an item instead, with `item`. Layer 0 is then a block RDPL makes: nine of the item craft it, and it crafts back into nine. It takes meta 0 of `<name>_compressed`, so that block holds layers 0 to 15 and `<name>_compressed_2` holds the rest. Its texture is the item's own on a backdrop of the item's color, darkened. As in Additional Compression, layer 0 has hardness 6 and burns ten times as long as one item, and ore names start at `compressed<Name>1x` for layer 0, so a file named after the item gets the same names Additional Compression uses.

To draw the layers yourself, ship a PNG where RDPL would draw one: `assets/<namespace>/textures/blocks/<name>_compressed_<n>.png`, where `<namespace>` is the file's namespace and `<n>` is the layer number. RDPL draws only the layers your packs don't ship, so you can replace one layer or all of them. To keep RDPL's darkening and frame but start from a different picture, give the file a `texture` instead, and every layer is built from it.

```json
{
  "compressable": { "of": "minecraft:cobblestone", "layers": 9 }
}
```

```json
{
  "compressable": { "item": "minecraft:flint", "layers": 3 }
}
```

```json
{
  "type": "basic",
  "variants": {
    "slate": { "meta": 0 }
  },
  "compressable": { "layers": 9 }
}
```

```json
{
  "compressable": { "of": "minecraft:cobblestone", "layers": 3, "weight": "scaled" }
}
```

| Key       | Required                           | Value                              | Default          | What it does                                                                                                                                                                                                                                                                                                                                                                                    |
| --------- | ---------------------------------- | ---------------------------------- | ---------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `layers`  | yes, optional with `item`          | 1 to 20                            |                  | How many layers to build on top of layer 0. With `item`, leaving it out gives the Block of X alone. Lowering it later keeps placed blocks; their metas shrink to the highest layer left                                                                                                                                                                                                         |
| `of`      | only without `variants` and `item` | `id` or `id:meta`, meta 0 to 15    | none             | The block to compress in a file with no `variants`: another mod's block, a vanilla one or a block a pack defines                                                                                                                                                                                                                                                                                |
| `item`    | only without `variants` and `of`   | `id` or `id:meta`, meta 0 to 32766 | none             | The item to compress in a file with no `variants`: another mod's item or a vanilla one. Layer 0, the Block of X, is a plain block RDPL makes from nine of it, the base the compressed layers build on as cobblestone is for `of`, and it is not counted in `layers`                                                                                                                             |
| `texture` | no                                 | texture path                       | the base's model | The base texture the layers are built from, used in place of the one RDPL reads from the base's or the item's model. Needed for an `item` with a meta other than 0                                                                                                                                                                                                                              |
| `recipes` | no                                 | boolean                            | `true`           | `true` adds the recipes `<name>_compress_<n>` and `<name>_decompress_<n>`: nine of layer n-1 shaped 3x3 into one of layer n, and one back into nine. For an `item`, `_compress_0` and `_decompress_0` turn nine items into layer 0 and back. `false` adds neither                                                                                                                               |
| `weight`  | no                                 | `none` or `scaled`                 | `none`           | `scaled` gives each layer the weight of the base times nine for every level of compression, which is the weight of the nine items it stands for, then nine times that for the next layer. The base weight is whatever the [weight system](04-crafting-loot-and-trade.md#item-weights) gives the base block or item, the default weight included. `none` leaves the layers at the default weight |

### Variant keys

*blocks*

| Key             | Required | Value                                | Default      | What it does                                                                                                      |
| --------------- | -------- | ------------------------------------ | ------------ | ----------------------------------------------------------------------------------------------------------------- |
| `meta`          | yes      | 0 to 15                              |              | The metadata value this variant claims                                                                            |
| `hardness`      | no       | float                                | `1.0`        | How long it takes to break. Obsidian is `50`, `-1` is unbreakable                                                 |
| `resistance`    | no       | float                                | `5.0`        | Blast resistance                                                                                                  |
| `light`         | no       | 0 to 15                              | `0`          | Light emitted                                                                                                     |
| `harvestLevel`  | no       | int, 0 or more                       | `0`          | Overrides the tool tier for this variant. Above 3 only a tool whose material's `harvestLevel` is as high mines it |
| `rarity`        | no       | `common`, `uncommon`, `rare`, `epic` | `common`     | Name color in the tooltip                                                                                         |
| `maxSize`       | no       | 1 to 64                              | `64`         | Stack size                                                                                                        |
| `oreDict`       | no       | list of ore dictionary names         | none         | Ore dictionary names this variant is registered under                                                             |
| `drops`         | no       | list of drops                        | drops itself | What breaking it yields                                                                                           |
| `contactDamage` | no       | object                               | the file's   | Replaces the file's `contactDamage` for this variant; `{ "amount": 0 }` turns it off                              |
| `particles`     | no       | list of objects                      | the file's   | Replaces the file's `particles` for this variant; `[]` turns them off                                             |
| `container`     | no       | object with `rows` and `columns`     | the file's   | On a container block, this variant's own size. See [Containers](#containers)                                      |

**Metadata is permanent.** The number a variant claims is written into every saved world that contains it. Renumbering or reordering variants later turns placed blocks into something else. Add new variants at the end and never reuse a number.

A `basic` block can hold sixteen variants; a `slab` eight; `log` and `leaves` four, because the axis and decay flags need bits of their own; the single-state types hold one.

### Drops

*blocks*

```json
{
  "drops": [
    { "block": "mypack:ruby", "meta": 0, "amount": { "min": 1, "max": 3 }, "chance": 100, "guaranteed": true, "bonusChance": [1, 2, 3] },
    { "block": "minecraft:coal", "amount": 1, "chance": 25 },
    { "block": "minecraft:diamond", "weight": 1 },
    { "block": "minecraft:emerald", "weight": 4 },
    { "entity": "minecraft:silverfish", "amount": { "min": 1, "max": 2 }, "chance": 15 }
  ]
}
```

| Key           | Required       | Value              | Default                                    | What it does                                                                                                                                                                                                                                                                 |
| ------------- | -------------- | ------------------ | ------------------------------------------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `block`       | one of the two | block or item name |                                            | What is dropped                                                                                                                                                                                                                                                              |
| `entity`      | one of the two | entity name        |                                            | An entity let out when the block breaks, instead of an item                                                                                                                                                                                                                  |
| `meta`        | no             | int                | `0`                                        | Which variant of it                                                                                                                                                                                                                                                          |
| `amount`      | no             | int or range       | `1`                                        | How many                                                                                                                                                                                                                                                                     |
| `chance`      | no             | 0 to 100           | `100`, or `0` when `guaranteed` is `false` | How often the drop happens at all                                                                                                                                                                                                                                            |
| `weight`      | no             | int                | `0`                                        | Above zero, the entry joins a pool that yields exactly one drop. See below                                                                                                                                                                                                   |
| `bonusChance` | no             | list of ints       | none                                       | List of percent chances, one per Fortune level starting with no Fortune. Each is the chance the drop comes out once more, the same amount again, rolled on the same dice as `chance`, so it never adds more than one extra. The last entry also covers higher Fortune levels |
| `guaranteed`  | no             | boolean            | `true`                                     | Legacy shorthand for `chance`. `true` is `100`, `false` is `0`                                                                                                                                                                                                               |

Every entry with no `weight` is decided on its own, so a block with three of them can drop all three, or none. Give entries a `weight` and they stop being independent: they form one pool, exactly one of which is chosen each time the block breaks, the odds in proportion to the weights. Above, diamond and emerald share a pool at one to four, so one of the two always comes out and it is emerald four times in five, while the ruby and the coal are decided separately and the silverfish is its own thing again. Items and entities pool separately, so a weighted item and a weighted entity do not compete.

An entry naming an `entity` lets one out where the block stood, facing a random way, and a mob is given its usual spawn treatment for the local difficulty, so it arrives with the equipment and the effects it would have had. `amount` decides how many, `chance` how often, `weight` puts it in the entity pool. It happens as the block breaks, however it broke, so an explosion or a piston sets them loose the same as a pickaxe does. `meta`, `bonusChance` and fortune mean nothing to an entity and are ignored.

A drop naming both a `block` and an `entity` uses the entity and says so in the log.

### Growth

*blocks*

For `crop`, `flower`, `cane` and `vine`.

```json
{
  "growth": {
    "stages": 8,
    "spread": 1,
    "maxHeight": 3,
    "drop": "mypack:reed",
    "dropCount": 1,
    "chance": 4,
    "produceCount": { "min": 0, "max": 2 },
    "needsSky": false,
    "needsWater": true,
    "waterRange": 2,
    "damage": false,
    "damageAmount": 1.0,
    "breaksNeighbors": false
  }
}
```

| Key               | Required | Value                            | Default | What it does                                                                                                                                                                                                                                                                                                         |
| ----------------- | -------- | -------------------------------- | ------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `stages`          | no       | int                              | `16`    | Growth stages before it is done                                                                                                                                                                                                                                                                                      |
| `spread`          | no       | int                              | `0`     | Vine only. `0` or `1` turns sideways spreading off. Above that, a vine spreads one block sideways only while fewer than this many of the same vine, itself included, stand within two blocks sideways and one up or down of it, so a higher number lets it grow denser. It never reaches further than the next block |
| `maxHeight`       | no       | int                              | `3`     | Cane only. How tall the column grows                                                                                                                                                                                                                                                                                 |
| `drop`            | no       | item name                        | none    | What it drops when broken                                                                                                                                                                                                                                                                                            |
| `dropCount`       | no       | int                              | `1`     | How many                                                                                                                                                                                                                                                                                                             |
| `chance`          | no       | int, 1 or more                   | `1`     | Crop only. A random tick goes on to vanilla's own growth roll only one time in this many, so it multiplies that roll, it does not replace it. `4` grows the crop about a quarter as fast as with no key. Values below 1 count as 1. Bone meal ignores it                                                             |
| `produceCount`    | no       | int, or `{ "min": 0, "max": 2 }` | `1`     | Crop only. How many crop items a fully grown crop drops, rolled on each harvest. A `min` of 0 can drop nothing. Seeds are unchanged. With `tall` and `produceFrom: all`, each ripe part rolls it too                                                                                                                 |
| `needsSky`        | no       | boolean                          | `false` | `true`: only grows where the sky is visible. `false`: it does not need the sky                                                                                                                                                                                                                                       |
| `needsWater`      | no       | boolean                          | `false` | `true`: only grows near water. `false`: water does not matter                                                                                                                                                                                                                                                        |
| `waterRange`      | no       | int                              | `1`     | How far that water may be                                                                                                                                                                                                                                                                                            |
| `damage`          | no       | boolean                          | `false` | `true`: hurts whatever touches it. `false`: it does not                                                                                                                                                                                                                                                              |
| `damageAmount`    | no       | float, half hearts               | `1.0`   | How much it hurts                                                                                                                                                                                                                                                                                                    |
| `breaksNeighbors` | no       | boolean                          | `false` | `true`: breaks blocks placed beside it, like cactus. `false`: it does not                                                                                                                                                                                                                                            |

### Tall plants

*blocks*

A `tall` object makes a crop or a flower several blocks tall. A crop grows up through its parts as it ages, and a flower is placed whole, like a vanilla double plant.

```json
{
  "type": "crop",
  "seed": "mypack:corn_seed",
  "produce": "mypack:corn_cob",
  "maxAge": 7,
  "opaque": false,
  "tall": {
    "parts": 3,
    "rise": [3, 5],
    "produceFrom": "all",
    "regrow": true
  }
}
```

| Key           | Required | Value                                                               | Default                                 | What it does                                                                                                                                                                                                                                                                                |
| ------------- | -------- | ------------------------------------------------------------------- | --------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `tall`        | no       | object                                                              | none                                    | Present: the plant is `parts` blocks tall when grown. Absent: it is one block                                                                                                                                                                                                               |
| `parts`       | no       | int `2` to `4`                                                      | `3`                                     | Blocks tall. Registers `<name>_part1` up to `<name>_part<parts - 1>` beside the base. A value outside the range is cut to it                                                                                                                                                                |
| `rise`        | no       | list of `parts - 1` ints, each `1` to `maxAge`, strictly increasing | `ceil(maxAge * n / parts)` for part `n` | Crop only. The base age at which part `n` appears. A bad list is an error in the log and the default is used                                                                                                                                                                                |
| `produceFrom` | no       | `base` or `all`                                                     | `base`                                  | Crop only. `base`: only the base drops produce and seeds, and the parts drop nothing. `all`: every part that is fully grown also drops one produce                                                                                                                                          |
| `regrow`      | no       | boolean                                                             | `false`                                 | Crop only. `false`: breaking any part destroys the whole plant. `true`: breaking part `n` above the base removes parts `n` and up and sets the base age to `rise[n-1] - 1`, so they grow again. A cut never breaks the base, so pair it with `produceFrom: all` or the cut gives no produce |

`opaque: false` is required, since a content crop without it pops off on its own, and the parts read the same block file. `seed` and `produce` keep their meaning, and `growth.soil` and the seed item's `soil` still decide what the base stands on. The parts need no soil and no light.

**Each type reacts to `tall` in its own way.**

| Type                      | With `tall`                                                                                                                                                                                                                  |
| ------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `crop`                    | The parts rise with the base's age, at the ages in `rise`                                                                                                                                                                    |
| `flower`                  | Every part is placed at once, and `rise`, `regrow` and `produceFrom` are ignored with a warning in the log. Placing needs free blocks above, as for a vanilla double plant, or the placing fails. The base's item drops once |
| `cane`, `vine`, `sapling` | Not supported: `tall` is ignored with a warning. A cane and a vine already grow a column to `growth.maxHeight`, and a sapling grows into its tree                                                                            |

**How a crop grows.** Only the base ticks and takes light, soil and growth from the environment as it does without `tall`. When its age changes, from a tick or from bone meal, it stops below the first part whose block above is taken, and tries again on later ticks. Each part is then set or placed with the base's age once the base reaches its `rise` age. A part lost to a chunk edge or a command returns on the base's next tick. A base placed by worldgen or a command at a grown age gets its parts the same way.

**How it breaks.** A part stands only on the base or on the part below it. Breaking anything under a part drops it, for any cause, and each part drops by its own rule once. With `regrow` set to `false`, a player breaking a part also breaks the base; a part lost any other way is grown back by the base. Creative breaking drops nothing. Bone meal used on any part works the base.

**Box and look.** No part has collision. The base keeps vanilla's crop box by age until its first `rise` age, then it is a full block, and a part is a full block inset by two pixels each side. Pick block on a part gives the seed, or the base's item on a flower. Every part has its own blockstate and models, see [Blockstates by type](#blockstates-by-type); draw the stalk on the base and the middle parts and the ear on the top.

### Spreading

*blocks*

For `basic` and `ore` blocks. A block that names the blocks it spreads onto behaves like grass spreading onto dirt.

```json
{
  "spreadsOnto": ["minecraft:dirt", "minecraft:dirt:1"]
}
```

| Key           | Required | Value               | Default | What it does                                                     |
| ------------- | -------- | ------------------- | ------- | ---------------------------------------------------------------- |
| `spreadsOnto` | no       | list of block names | none    | Blocks it spreads onto. The first one is what it turns back into |

The block takes random ticks and follows vanilla grass. Where the light above it is 9 or more, it makes four tries per tick at a random spot up to one block to each side and from three blocks below to one above. The spot turns into this block if it is a listed block, the light above the spot is 4 or more and the block above it blocks no more than 2 light. Where the light above it is under 4 and the block above it blocks more than 2 light, it turns back into the first listed block. `minecraft:dirt` is plain dirt only; metadata goes in a third part, so `minecraft:dirt:1` is coarse dirt.

### Saplings

*blocks*

Every key, shown at once. A real file writes only the ones it needs.

```json
{
  "sapling": {
    "soil": ["minecraft:grass", "minecraft:dirt"],
    "stages": 3,
    "chance": 5,
    "light": 9,
    "log": "mypack:ruby_log",
    "leaves": "mypack:ruby_leaves",
    "height": 5,
    "structure": "mypack:ruby_tree"
  }
}
```

A `structure` replaces the generated tree with one of your templates, which is the way to build something a generator cannot, and nothing else in the block needs writing. Name several under `structures` instead and the sapling picks one every time it grows, so a wood is not the same tree over and over:

```json
{
  "sapling": {
    "structures": [
      { "structure": "mypack:ruby_tree", "weight": 3 },
      "mypack:tall_ruby_tree"
    ]
  }
}
```

| Key          | Required | Value               | Default            | What it does                                                                                                                                                                        |
| ------------ | -------- | ------------------- | ------------------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `soil`       | no       | list of block names | none               | What it will grow on                                                                                                                                                                |
| `stages`     | no       | int                 | `2`                | Growth stages before it becomes a tree                                                                                                                                              |
| `chance`     | no       | int                 | `7`                | One in N per random tick                                                                                                                                                            |
| `light`      | no       | 0 to 15             | `9`                | Light level needed                                                                                                                                                                  |
| `log`        | no       | block name          | `minecraft:log`    | Trunk block                                                                                                                                                                         |
| `leaves`     | no       | block name          | `minecraft:leaves` | Leaf block                                                                                                                                                                          |
| `height`     | no       | int                 | `4`                | Trunk height                                                                                                                                                                        |
| `structure`  | no       | `namespace:name`    | none               | Grow into this template instead of a generated tree                                                                                                                                 |
| `structures` | no       | list                | none               | Several templates to grow into, one chosen each time it grows. Each entry is `{ "structure": "namespace:name", "weight": 3 }`, or a bare name for equal odds. Overrides `structure` |

**Growing trees.** Give the sapling a `trees` list and it no longer drops its tree in one piece. After its own stages it starts a tree that grows a few blocks at a time, up to the final shape you list. Every key below is optional, and without `trees` none of them is read, so the sapling works as above. With `trees` present, `structure` and `structures` are ignored and the load logs one warning.

```json
{
  "sapling": {
    "stages": 2,
    "chance": 5,
    "light": 9,
    "trees": [
      { "structure": "mypack:oak_tall", "weight": 3, "turns": ["none", "half"], "mirrors": ["none", "leftright"] },
      { "vanilla": "minecraft:sapling:2", "weight": 1 },
      { "own": true, "weight": 1, "inSteps": true }
    ],
    "steps": 0,
    "blocked": "wait",
    "growBy": "time",
    "stepTicks": 1200,
    "catchUp": "world",
    "catchUpLimit": 0,
    "bonemeal": "step",
    "bonemealTicks": 600,
    "bonemealChecks": false,
    "biomes": ["minecraft:forest"],
    "needsSky": false,
    "needsWater": false,
    "waterRange": 1
  }
}
```

| Key              | Required             | Value                   | Default                                                    | What it does                                                                                                                                                                                                                                                                                                 |
| ---------------- | -------------------- | ----------------------- | ---------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `trees`          | no                   | list of tree entries    | none                                                       | The final shapes the sapling can grow into, each with an optional `weight` (a whole number, 1 or more, default 1). One is picked when the tree starts. See Tree entries below                                                                                                                                |
| `steps`          | no                   | `0`, or 4 to 64         | `0`                                                        | How many steps the tree takes from start to full size. `0` works it out from the picked shape's height and width, within 4 to 64. Another value outside 4 to 64 is clamped and logs one warning. `stages` are the sapling's own stages before the tree starts; `steps` are the growth of the tree after that |
| `blocked`        | no                   | `wait`, `reset`, `drop` | `wait`                                                     | What happens when a step has no room for its logs. `wait` tries again at the next chance. `reset` takes away everything the tree placed and sets the sapling back to stage 0. `drop` takes everything away and drops the sapling as an item                                                                  |
| `growBy`         | no                   | `chance`, `time`        | `chance`                                                   | `chance` makes one step each time a growth tick passes `chance` and the conditions. `time` makes a step every `stepTicks` ticks of game time while the conditions hold                                                                                                                                       |
| `stepTicks`      | with `growBy` `time` | int, 1 or more          | none                                                       | Ticks per step in timed mode. The sapling's own stages count too, so planting to full tree takes `stepTicks` times the stages plus `steps`. Missing with `growBy` `time`, the sapling grows by chance and the load logs one error                                                                            |
| `catchUp`        | no                   | `world`, `pause`        | `world`                                                    | Timed mode while the chunk is unloaded. `world` credits that time when the chunk loads again, judged by the conditions as they are at load time. `pause` does not                                                                                                                                            |
| `catchUpLimit`   | no                   | int, 0 or more          | `0` (no limit)                                             | The most steps one chunk load may catch up. The rest of the earned time is dropped                                                                                                                                                                                                                           |
| `bonemeal`       | no                   | `step`, `time`, `off`   | sapling: one stage per use as before; growing tree: `step` | `step` gives one step per use, a sapling stage or a growth step, with no chance roll. `time` adds `bonemealTicks` to the clock; in chance mode it acts as `step`. `off` makes bone meal do nothing and not be used up, on the sapling and on the tree. Sneak grow's bone meal mode follows this key          |
| `bonemealTicks`  | no                   | int, 0 or more          | `0`                                                        | Ticks one use adds with `bonemeal` `time`                                                                                                                                                                                                                                                                    |
| `bonemealChecks` | no                   | boolean                 | `false`                                                    | Whether a bone meal step also needs the conditions: `true` it does, `false` it does not. Room is always checked                                                                                                                                                                                              |
| `biomes`         | no                   | list of biome ids       | any biome                                                  | The tree grows only in these biomes                                                                                                                                                                                                                                                                          |
| `needsSky`       | no                   | boolean                 | `false`                                                    | `true`: as for plants, the growing tip must see the sky. `false`: it need not                                                                                                                                                                                                                                |
| `needsWater`     | no                   | boolean                 | `false`                                                    | `true`: as for plants, water must be near the base. `false`: it need not                                                                                                                                                                                                                                     |
| `waterRange`     | no                   | int                     | `1`                                                        | How far from the base to look for water                                                                                                                                                                                                                                                                      |

`light`, `biomes`, `needsSky` and `needsWater` are the conditions, in both modes. `chance` is read only when `growBy` is `chance`; on a sapling it keeps its one in N meaning, and each growth step passes at the same one in N odds as a stage. Water and biome are checked at the base of the tree. Light and sky are read at the growing tip, so the tree's own canopy never shades it. The water rules a sapling block already has still apply while it is a sapling.

In timed mode a tree that has been unloaded is credited with the time it missed when its chunk loads, judged by the conditions as they are at that moment. A night or a dry spell that fell in the unloaded time is not subtracted separately. A tree that grew in `time` mode keeps growing at randomTickSpeed 0, but a sapling that worldgen or a structure placed starts only from a random tick, so at randomTickSpeed 0 it waits.

The trunk of a `structure` template must stand on its center column, which is the middle of the template's width and depth, rounded down. The tree turns and mirrors about that column, so the trunk stays where the sapling was at every turn. A template with no log within one block of the column is placed whole at once, and so is one with no logs at all.

Bone meal works on any log of the trunk, on every column of a 2x2 trunk and every log up it, not only the base. It follows `bonemeal`, and the tree grows a step.

A 2x2 of timed saplings makes one tree: the first sapling of the square to reach its time grows the mega tree, and the other three are used up by it.

If you edit a template or the `trees` list, or remove the sapling, the trees already growing from it stop growing; the blocks stay where they are and the log says why. A block of the tree's own kind that a command such as `/setblock` puts in a tree's place between two checks counts as part of the tree.

A shape over 4096 blocks, or outside a box 48 blocks wide, 64 high and 48 deep around the start, grows whole at once with one log line. That box reaches 24 blocks each way sideways, 16 below and 47 above.

Each tree entry is one of `structure`, `vanilla` or `own`:

```json
{
  "trees": [
    { "structure": "mypack:oak_tall", "weight": 3, "turns": [{ "turn": "half", "weight": 2 }, "none"], "mirrors": ["none", "frontback"] },
    { "vanilla": "minecraft:sapling:5" },
    { "own": true, "inSteps": true }
  ]
}
```

| Field              | Value                                            | Default                                                                                                               | What it does                                                                                                                                                                    |
| ------------------ | ------------------------------------------------ | --------------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `structure`        | `namespace:name` of a template                   | none                                                                                                                  | The final shape is the template, centered on the sapling like a `structure` above, then mirrored and turned about its center column. The trunk must stand on that column        |
| `turns`, `mirrors` | lists, as for an imprint's `turns` and `mirrors` | `none` only                                                                                                           | Picked once when the tree starts. Only a `structure` entry reads them; elsewhere they log one warning                                                                           |
| `vanilla`          | `minecraft:sapling:<meta>`                       | none                                                                                                                  | The final shape is the tree that vanilla sapling would grow at this spot, with vanilla's own odds and its 2x2 rule. An id from another mod is an error and the entry is dropped |
| `own`              | `true`                                           | none                                                                                                                  | The final shape is the tree the matched sapling grows itself. A block of yours uses its generated tree; a vanilla sapling uses its own, as with `vanilla`                       |
| `inSteps`          | boolean                                          | `true` for `structure`, `vanilla`, and `own` on a vanilla or RDPL sapling; `false` for `own` on another mod's sapling | `true` grows the tree in steps. `false` places the shape whole when the tree starts, so a modded tree grows as its mod drew it unless you opt in                                |
| `weight`           | int, 1 or more                                   | `1`                                                                                                                   | Its share in the pick                                                                                                                                                           |

### Oxygen

*blocks*

```json
{
  "type": "flower",
  "needsOxygen": false
}
```

With GalaxySpace's `enableOxygenForPlantsAndFoods` set to `true`, a `crop`, `flower` or `sapling` on a world without oxygen withers to a dead bush or vanishes, and `leaves` dry out, wherever no sealed room or oxygen bubble holds air around them, and on a very hot or cold world also wherever there is no thermal control; `"needsOxygen": false` spares the block, so it lives there as it would on the Overworld.

## Containers

*blocks and items*

`<namespace>/blocks/*.json`

```json
{
  "type": "container",
  "material": "wood",
  "creativeTab": "decorations",
  "container": {
    "rows": 6,
    "columns": 9,
    "lootTable": "minecraft:chests/simple_dungeon",
    "chestModel": true,
    "guiTexture": "mypack:textures/gui/crate.png",
    "guiWidth": 176,
    "guiHeight": 222,
    "bauble": "body"
  },
  "variants": [ { "name": "crate", "hardness": 2.5 } ]
}
```

A carried container item can change size by its variant, with the variant's own `container` object:

```json
{
  "container": { "rows": 3, "columns": 9, "bauble": "body" },
  "variants": {
    "small":  { "meta": 0 },
    "medium": { "meta": 1, "container": { "rows": 4 } },
    "large":  { "meta": 2, "container": { "rows": 6, "columns": 11 } }
  }
}
```

A pack can keep items out of a container with `blacklist`, and set how many times a carried one opens with `uses`:

```json
{
  "container": { "rows": 3, "blacklist": ["minecraft:tnt", "minecraft:shulker_box", "#oreDiamond"] }
}
```

```json
{
  "container": { "rows": 3, "ender": true, "enderOwner": "team", "tooltip": true, "uses": 100, "wornOut": "break" }
}
```

| Setting           | Type            | Default  | What it does                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| ----------------- | --------------- | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `rows`            | int             | `3`      | How many rows of slots, 1 to 9                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `columns`         | int             | `9`      | How many slots in a row, 1 to 12                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `lootTable`       | text            | empty    | A loot table rolled into the block the first time anything reaches its contents, a player opening it, a hopper, a comparator or breaking it, exactly as a dungeon chest fills. A container a player places never rolls it. Empty leaves it starting empty                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `chestModel`      | boolean or text | `false`  | `true`: draws as a chest with a lid that opens, with the vanilla chest artwork; a texture name such as `mypack:blocks/strongbox_chest` uses your own chest sheet instead, for the placed block and for the item alike. Give the blockstate the model `resourcedatapackloader:pack_chest`, with the same name under `texture`, so the item in your hand is chest-shaped too. A chest-model block also defaults `opaque` to `false`, the way a vanilla chest is, so light is not cut off at the block and the chest is not drawn dark. `false`: draws as an ordinary block from your own model.                                                                                                                                                                                                                                                                                                                                                           |
| `facing`          | boolean         | `false`  | `true`: the placed block turns its front, the model's north side, toward the player. On 1.12.2 your blockstate file must name the variants, such as `"facing": {"north": {}, "east": {"y": 90}, "south": {"y": 180}, "west": {"y": 270}}`; on later versions the generated blockstate turns the model, and your own blockstate file may name `facing` too. Structures turn it as well. Block only, and an error is logged if it is set on an item or together with `chestModel` or `shulkerModel`                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `shulkerModel`    | boolean or text | `false`  | `true`: draws as a shulker box whose lid lifts and turns as it opens, with the vanilla shulker box's opening and closing sounds and the purple vanilla artwork; a texture name such as `minecraft:entity/shulker/shulker_red`, or your own sheet laid out like the vanilla one, draws that instead, for the placed block and for the item alike. The box faces the side of the block it was placed against, as a vanilla shulker box does, so it stands up on a floor, hangs upside down from a ceiling and lies on its side against a wall; one put down any other way, by a command or a structure, stands up. Give the blockstate the model `resourcedatapackloader:pack_shulker`, with the same name under `texture`, so the item in your hand is box-shaped too. It defaults `opaque` to `false`, as `chestModel` does. Setting both draws a chest and ignores `shulkerModel`, with an error line saying so. `false`: draws as set by `chestModel` |
| `guiTexture`      | text            | empty    | Your own background image for the screen. Empty draws one from the vanilla chest screen at whatever size the rows and columns need                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `guiWidth`        | int             | none     | How wide that image is, required with `guiTexture`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `guiHeight`       | int             | none     | How tall that image is, required with `guiTexture`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `keepContents`    | boolean         | `false`  | `true`: breaking the block drops it as one item that still holds everything inside, the way a shulker box does, and placing that item puts it all back. It drops as itself in place of any `drops` list, whatever the tool and in an explosion, keeps its anvil name and does not stack; a creative player breaking an empty one gets nothing. The item's tooltip says how many stacks it holds. It cannot go into another pack container or a carried one, and a hopper cannot feed it into a `keepContents` block, so nothing nests; a container item already inside falls out when the block breaks. A block only. `false`: the contents spill as before                                                                                                                                                                                                                                                                                             |
| `ender`           | boolean         | `false`  | `true`: opens the player's own store in place of the container's own slots, the way an ender chest does. Every container with `ender` set, block or item, held or worn in a Baubles slot, opens that same store, and what each player puts in is theirs alone, unless `enderOwner` picks another store. The store is saved with the world, one per player across every dimension, and kept through death; it holds up to 108 slots, and a container shows the first `rows` × `columns` of them, so a smaller one leaves the rest out of sight without losing them. `lootTable` and `keepContents` are ignored on it, with an error line saying so. A hopper or pipe cannot put items into it unless `enderAutomation` is `true`. `false`: the container uses its own slots                                                                                                                                                                              |
| `contentsLine`    | boolean         | `false`  | An item only: `true` adds a tooltip line to the item, `Holds 3 stacks`, counting the stacks it holds, the way a block with `keepContents` already does. `false` shows no such line on the item                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `enderChest`      | boolean         | `false`  | `true`, on an `ender` container with at most 27 slots, `enderOwner` `player` and no `enderAutomation`: opens the owner's vanilla ender chest in place of the player's own store, while the owner is online. On any other container it is logged and ignored. `false`: opens the player's own store                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `enderAutomation` | boolean         | `false`  | `true`, on a block with `ender` only: hoppers, pipes and comparators work on the store of the player who placed the block, whether that player is online or not: they put items in, take them out and read how full it is, over the first `rows` × `columns` slots. Anyone who opens the block still sees their own store. A block placed by anything but a player, or placed before this was `true` in an older version, has no owner and stays closed to automation until it is broken and placed again. With no `ender`, `true` is ignored with an error line. `false`: hoppers, pipes and comparators do not reach the store                                                                                                                                                                                                                                                                                                                        |
| `enderOwner`      | text            | `player` | On an `ender` container, whose store opens. `player`: the one of whoever opens it. `team`: one store shared by the opener's team. `placer`: the store of the player who placed the block, for everyone. With no team, or no placer such as a carried item, the opener's own store opens. On a container without `ender` it is logged and ignored                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `tooltip`         | boolean         | `false`  | `true`: the item gets gray tooltip lines about the container: whose ender store it opens, what it places as or washes to, the uses left and the Baubles slot, each only where it applies. `false`: no such lines                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `bauble`          | text            | empty    | An item only: the Baubles slot it can be worn in — `amulet`, `ring`, `belt`, `trinket`, `head`, `body` or `charm`. A backpack usually takes `body` or `charm`. Ignored, with everything else about the item still working, when Baubles is not installed. Each name is one square in the Baubles tab, so an item asking for `body` fits that square and no other; `ring` is the two ring squares and `trinket` fits every square. Baubles is a soft dependency: this mod loads after it when it is there and runs without it when it is not, so a pack naming a slot is safe on a server that has never heard of Baubles.                                                                                                                                                                                                                                                                                                                               |
| `blacklist`       | list of text    | none     | Items that cannot be put in, as item names with an optional meta or `#` ore names. Clicks, shift clicks and hoppers refuse them. Container items and shulker style boxes that keep their contents are always refused already.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `uses`            | int             | `0`      | On a carried container item, how many times it can be opened. Each open uses one; at the limit it stays in the inventory and refuses to open. A bar shows what is left. `0` is unlimited. A block ignores it, with an error line saying so                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `wornOut`         | text            | `keep`   | What a carried container does when its `uses` run out: `keep` stays and refuses to open, `break` is used up on its last open. The ender store's contents are never lost                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |

On an item, a variant can carry its own `container` object. The variant's keys replace the item's; anything it leaves out stays as the item sets it. The size, models, `ender` and the rest are read per stack from its variant, so one item can be sold in several sizes. A variant with no `container` uses the item's. Stored items live in the stack's data by slot number, so a stack changed to a larger variant keeps its contents.

A placed container block can change size by its variant. Here the block is 3 by 9, the `big` variant is 6 by 9 and the `wide` variant is 3 by 12:

```json
{
  "container": { "rows": 3, "columns": 9 },
  "variants": {
    "small": { "meta": 0 },
    "big":   { "meta": 1, "container": { "rows": 6 } },
    "wide":  { "meta": 2, "container": { "columns": 12 } }
  }
}
```

| Key       | Type | Default     | What it does                                                                 |
| --------- | ---- | ----------- | ---------------------------------------------------------------------------- |
| `rows`    | int  | the block's | Rows of this variant when placed, 1 to 9, cut to that with an error line     |
| `columns` | int  | the block's | Columns of this variant when placed, 1 to 12, cut to that with an error line |

Only the size can change on a block variant; any other key in it is reported as unknown. A variant with no `container` keeps the block's size, and a block with no `container` ignores it with an error line. The size is read when the container is placed, opened, upgraded or set down from a carried item, so a carried container's `placesAs` needs the same size as at least one variant of the block, and a variant is placed with that item only when its size matches. An upgrade to a variant refuses when it is smaller than the container being upgraded.

**Nine rows by twelve is the ceiling**, which is the largest Iron Chest offers and the most a screen can carry. A pack asking for more is cut to it with an error line saying so. One warning about the tallest: a nine-row screen is 276 pixels, and a 1080 display at GUI scale `auto` gives 270, so the top and bottom clip by three pixels each — scale 3 shows it whole. Iron Chest fits nine rows because it ships its own tighter artwork; a pack that wants the same can set `guiTexture` and draw its own.

**The screen is drawn, not shipped.** A container of nine columns or fewer and six rows or fewer uses the vanilla chest screen as it stands, so it looks exactly like a chest of that size. Anything larger is assembled from the same image at draw time -- the top edge, a row of slots repeated to fit, and the bottom with the player's own inventory -- so a pack can ask for sizes no vanilla screen covers without shipping an image of its own. `guiTexture` overrides all of that where a pack wants its own look, and then `guiWidth` and `guiHeight` must say how big it is or the drawn one is used and an error line says so.

**What the block does.** It keeps its contents through a save and a reload, drops them when broken, answers a comparator by how full it is, and can be renamed in an anvil like a chest. `chestModel` also gives it the chest's opening sound and the lid animation, and `shulkerModel` the shulker box's sounds and its lifting lid; with both left off, the block draws from whatever model your own `modelBlock` names, so a crate, a barrel or a cabinet all work.

**An ender container is one store per player.** Setting `ender` to `true` for a container that already holds things leaves those things where they were: an item keeps them out of sight, and they show again if `ender` is `false`, and a block drops them when broken. Nothing in the store rides in the item, so an ender backpack can be dropped, lost or traded without its contents going with it. Without `enderAutomation`, a hopper can still pull out what the block held before `ender` was set to `true`, and a comparator reads those leftovers, not the store. With it, the block remembers who placed it, and everything a hopper or pipe moves goes in or out of that player's store, the same store their pouches and other ender blocks open.

**Coloring a chest.** The chest sheet is an ordinary texture, so a pixel map can recolor the vanilla one without drawing a pixel: `extends` it and give it a `tint`, then name that map in `chestModel` and as the model's `texture`.

```json
{
  "extends": "minecraft:textures/entity/chest/normal",
  "tint": {
    "from": "#241A12",
    "to": "#D8BC80"
  }
}
```

The placed block and the item in your hand read that one name, so they match. Naming it in only one of the two leaves the other vanilla brown.

**Coloring a shulker box.** Each vanilla color is already a sheet, `minecraft:entity/shulker/shulker_<color>` with the sixteen dye names (`light_blue`, `silver` for light gray), so sixteen colors are sixteen container files, each naming its sheet in `shulkerModel` and as the model's `texture`. A color vanilla lacks is a pixel map that `extends` `minecraft:textures/entity/shulker/shulker_white` with a `tint`, the same way a chest is recolored. The sheet belongs to the whole block, not to one of its `variants`. A shulker box keeps the side it faces through a save, a reload and a container upgrade; breaking it and placing it again faces it the new way, as in vanilla.

**A container item can be worn.** Give it `bauble` and, where Baubles is installed, it goes in that slot and a key opens it without taking it off — `V` by default, rebindable under Resource Data Pack Loader in the controls. `B` is what Baubles binds for its own tab, so the two do not share a key. Pressing it again, with a worn container already open, moves to the next one you are wearing and wraps around, so several worn at once are all reachable. The key only appears when Baubles is there, and everything else about the item, the right-click and its inventory, works whether it is or not. Baubles has no backpack slot of its own; `body` and `charm` are the two a backpack usually takes.

**Carried item extras.** An item with a `container` can also be washed, set down as a block, renamed and drawn on the wearer. Every setting is optional and an item without them behaves as before. All four are for items; on a block they are ignored with an error line.

```json
{
  "bauble": "body",
  "container": {
    "rows": 3,
    "columns": 9,
    "washesTo": "mypack:backpack",
    "placesAs": "mypack:backpack_block",
    "rename": true,
    "wornModel": true
  },
  "variants": { "backpack_red": { "meta": 1, "maxSize": 1 } }
}
```

| Setting     | Type    | Default | What it does                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| ----------- | ------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `washesTo`  | text    | empty   | Right-click a cauldron that holds water with this item and it turns into the item named here, `modid:item` or `modid:item:meta`, keeping its contents, name and everything else saved on it. The cauldron's water drops by one level, as it does for a leather armor, in creative too. Both items need the same `rows`, `columns` and `ender`, else an error line says so and nothing is washed. Sneaking skips it. Empty: a cauldron does nothing                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `placesAs`  | text    | empty   | Sneak and right-click a block with this item and it is set down as the container block named here, `modid:block`, with everything inside and its name, and the item is used up. The stack's own meta picks the block variant of the same number. The block needs `keepContents` (or `ender`, then the item needs `ender` too) and the same `rows` and `columns`, else an error line says so and the item is not placed. Breaking that block drops this item again with the contents, in place of the block's own item. The item's wear (`uses`) stays with the placed block and returns with the dropped item: each opening of the block spends one use, none in creative, and at the limit `wornOut` applies, where `break` removes the block and drops no item, only the contents it held. Without sneaking the item opens as before. Empty: the item cannot be placed |
| `rename`    | boolean | `false` | `true`: the item's screen gets a small `Aa` button in the title bar. It opens a text screen; Done names the item (up to 35 characters, as an anvil does) and reopens the screen with the new name in the title, and an empty name clears it. Works for an item held, worn in a Baubles slot or `ender`. Needs this mod on the client; a client without it never sees a button. `false`: no button                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `wornModel` | boolean | `false` | `true`, with `bauble` set: while the item is worn in a Baubles slot it is drawn on the wearer's back with its own item model, for every player, yourself in third person included. Only the first such item worn is drawn, and nothing is drawn while the wearer is invisible. Needs this mod on the client; a client without it sees nothing on the back and nothing else changes. `false`: nothing is drawn                                                                                                                                                                                                                                                                                                                                                                                                                                                            |

**The loot table fills on first use**, not when the block is placed, which is what makes it useful in a structure: whoever opens it first gets the roll, and a hopper or a comparator reaching it first rolls it just the same. The same table can be used by `lootTable` on an imprint shape or a village plot, so a pack can place these through worldgen and stock them the same way.

**Any item can be worn.** `bauble` is an item key as well as a container one, so a ring, an amulet or a charm needs no container. The item goes in that Baubles slot, and while it is there `wornEffects` and `wornAttributes` apply to whoever wears it. An armor item needs no `bauble` at all: the same two keys apply while it is worn in its own armor slot, and that works without Baubles installed.

```json
{
  "bauble": "ring",
  "wornEffects": [
    { "potion": "minecraft:speed", "amplifier": 1, "ambient": true }
  ],
  "wornAttributes": [
    { "attribute": "maxHealth", "amount": 10.0, "operation": 0 }
  ],
  "variants": { "ring": { "meta": 0, "maxSize": 1 } }
}
```

An entry in `wornEffects` takes `potion`, `amplifier`, `ambient` and `showParticles`, which is `false` here. It has no `duration`: the effect is kept up for as long as the item is worn and fades one to two seconds after it comes off. An entry in `wornAttributes` takes `attribute`, `amount` and `operation`, where `0` adds, `1` multiplies the base and `2` multiplies the total, and the change is taken off with the item. There is no `uuid`: the change is named after the item, so two of the same item worn at once share one change and do not stack. Effects are read once a second and attributes from a Baubles slot too; an attribute on an `armor` item is applied the moment it is put on and taken off the moment it comes off, and shows in its tooltip like any armor attribute. Neither is saved with the player. An armor item held in the hand or put in the wrong slot with a command does nothing. A mob wearing the armor gets the attributes but not the effects. Taking off a health bonus brings the wearer's health down to the new maximum. The Curios slot types a modern pack can add have no counterpart here, because the Baubles slots are fixed, so the `curioslots` folder is not read on this version.

### Upgrading a container

*items*

`<namespace>/items/*.json`

```json
{
  "type": "container_upgrade",
  "creativeTab": "tools",
  "upgrade": {
    "paths": [
      { "fromBlock": "mypack:wood_chest", "toBlock": "mypack:iron_chest" },
      { "fromBlock": "mypack:copper_chest", "toBlock": "mypack:iron_chest" },
      { "fromBlock": "othermod:crate", "toBlock": "mypack:iron_chest:2", "contents": "slots", "linked": "half", "fewerSlots": "fit", "state": "named" },
      { "fromBlock": "mypack:big_barrel", "toBlock": "mypack:steel_barrel", "contents": "nbt", "advancement": "mypack:story/smith", "gate": "mypack:forge_access" }
    ],
    "consume": true,
    "unopenedLoot": "refuse"
  },
  "variants": [ { "name": "iron_chest_kit" } ]
}
```

A carried container item upgrades with a path of item names:

```json
{ "fromItem": "mypack:backpack:0", "toItem": "mypack:backpack:1" }
```

| Setting        | Type            | Default  | What it does                                                                                                                                                                                         |
| -------------- | --------------- | -------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `paths`        | list of objects | none     | The changes this item can make, each one a `fromBlock` and a `toBlock`. The first entry whose `fromBlock` matches is used                                                                            |
| `fromBlock`    | text            | none     | The container block the item works on                                                                                                                                                                |
| `toBlock`      | text            | none     | The container block it becomes. It must have at least as many slots                                                                                                                                  |
| `fromItem`     | text            | none     | The carried container item the path works on, as an item name with an optional meta, such as `mypack:backpack:0`. Use it with `toItem`, instead of `fromBlock` and `toBlock`                         |
| `toItem`       | text            | none     | The container item it becomes, written the same way. It must hold at least as many slots                                                                                                             |
| `consume`      | boolean         | `true`   | `true` uses one item per upgrade, and `false` uses none. A player in creative mode never uses one up                                                                                                 |
| `unopenedLoot` | text            | `refuse` | What to do with a container whose loot has not rolled. `refuse` asks the player to open it first; `carry` moves the waiting loot table across, so it rolls the first time the larger container opens |

Each entry of `paths` can also set these, which decide how the contents move.

| Path setting  | Type      | Default     | What it does                                                                                                                                                                                                                                                                                                                                                      |
| ------------- | --------- | ----------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `advancement` | text      | empty       | An advancement the player must have earned to use this path. Without it the action bar says so and the item is kept                                                                                                                                                                                                                                               |
| `gate`        | gate name | empty       | A [gate](06-the-world-2.md#gates) that must be open for the player to use this path. A closed gate turns it away and keeps the item                                                                                                                                                                                                                               |
| `contents`    | text      | `container` | What the path moves. `container` is the change between two containers of this loader; `slots` moves the items through the inventory, so it works with any storage block of any mod; `nbt` keeps the block entity's saved data whole, for two blocks that save alike. The slot rule of `toBlock` holds on `container`, and on `slots` unless `fewerSlots` is `fit` |
| `linked`      | text      | `refuse`    | On a `slots` path, what to do with a double chest or any block that shares its storage with another. `refuse` turns it away; `half` upgrades only the block that was clicked. An `nbt` path always refuses it                                                                                                                                                     |
| `fewerSlots`  | text      | `refuse`    | On a `slots` path, whether a target with fewer slots than the old block shows is allowed. `refuse` turns it away; `fit` packs the items into the slots there are, and still refuses when they do not all fit                                                                                                                                                      |
| `strict`      | boolean   | `true`      | On a `slots` path, `true` refuses what it cannot move exactly: a fluid, fuel a block keeps only in its saved data included, and a block whose slots show other items than it saves. `false` moves whatever the slots show                                                                                                                                         |
| `state`       | text      | `carry`     | On a `slots` or `nbt` path, the state of the new block. `carry` keeps the facing, axis, rotation and waterlogging of the old one where the new block has them; `named` gives it the state written in `toBlock`, where a number after the name is the metadata, as in `mypack:iron_chest:2`. A `toBlock` with a number is always taken as written                  |

**What moves.** Every item stays in its slot number, along with the facing, the custom name and the lock. A target with more columns shows the same items in a different arrangement, because slots count left to right and top to bottom. A loot table set on the target is ignored for a container that already has contents.

**Holding it.** Hold the item in your main hand and right-click the container. An item in the off hand only works when sneaking with an empty main hand.

**Upgrading a carried container.** `fromItem` and `toItem` make a path for a carried container item instead of a placed block, written as item name and an optional meta, for example `mypack:backpack:1`. Hold the upgrade in your main hand and the container item in your off hand, or wear it in a Baubles slot, and right-click. Aim away from any container block, which takes the click for itself. While the upgrade is cooling down, the container in the off hand opens instead. The item changes in place and keeps its contents, name and enchantments. It refuses when the target holds fewer slots or the container is open. A path sets either `fromBlock` and `toBlock`, or `fromItem` and `toItem`.

A crafting grid can make the same upgrade with no code: a shaped recipe of the old container and the kit gives the new one, and a transfer on that recipe keeps the old stack's data, its contents included, on the result:

```json
{
  "recipes": { "names": ["mypack:backpack_upgrade"] },
  "transfer": { "from": "mypack:backpack:0", "source": "mypack:kit", "take": ["name"] }
}
```

**When it refuses.** The item is kept and the action bar says why: the wrong container, a smaller target, someone else has it open, loot not rolled yet, or ground the player may not change. Vanilla chests and other mods' storage open as usual.

**Other storage.** A `slots` path takes the items out through the inventory and puts them into the new block, so the old block can be a vanilla chest, a barrel or storage from another mod, and the new one can be too. An `nbt` path carries the saved data across as it is. That is only safe between two blocks that save alike, so the upgrade first tries the new block and refuses when it would not keep what it was given. Keys that do nothing on a path are named in the log: `linked`, `fewerSlots`, `strict` and `state` on a `container` path, `linked` and `fewerSlots` on an `nbt` path.

**What the player sees.** A refusal shows on the action bar and the item is kept: "Someone has that container open", "Two blocks share this storage" for a double chest without `linked: half`, and "Something in there cannot be moved". The last one covers a strict path meeting a fluid, a block whose contents cannot all be taken out or put back, and a target that cannot hold what was in it. A container whose loot has not rolled is refused on every path unless `unopenedLoot` is `carry`. Carrying a waiting table over needs a target that keeps a loot table too, and on a `slots` path a block that holds no items yet.

**What the log says.** When the items load, a path that can never work is named in the log: a `fromBlock` or `toBlock` that is not a container (on a `container` path), a block that changes into itself, a `toBlock` with fewer slots (between this loader's containers), a block that holds nothing, a block that is two blocks and so never works, and an unknown block, which skips the entry. A path with no `fromBlock` or no `toBlock` is skipped.

## Bells

*blocks*

`<namespace>/blocks/*.json`

```json
{
  "type": "bell",
  "material": "iron",
  "soundType": "metal",
  "renderLayer": "cutout",
  "creativeTab": "decorations",
  "bell": {
    "swing": true,
    "sound": "minecraft:block.note.bell",
    "resonateSound": "minecraft:block.note.chime"
  },
  "variants": { "village_bell": { "meta": 0, "hardness": 5.0, "resistance": 30 } }
}
```

And its blockstate, `assets/mypack/blockstates/village_bell.json`:

```json
{
  "forge_marker": 1,
  "defaults": { "model": "mypack:bell_floor" },
  "variants": {
    "inventory": [{ "model": "mypack:bell_item" }],
    "body": [{ "model": "mypack:bell_body" }],
    "facing": { "north": { "y": 0 }, "east": { "y": 90 }, "south": { "y": 180 }, "west": { "y": 270 } },
    "attachment": {
      "floor": { "model": "mypack:bell_floor" },
      "ceiling": { "model": "mypack:bell_ceiling" },
      "single_wall": { "model": "mypack:bell_wall" },
      "double_wall": { "model": "mypack:bell_between_walls" }
    }
  }
}
```

| Setting         | Type       | Default                      | What it does                                                                                                                                                                    |
| --------------- | ---------- | ---------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `swing`         | boolean    | `true`                       | `true` draws the swinging part from a model file of its own and swings it when the bell rings. `false` draws the whole bell from the blockstate's models, with nothing animated |
| `sound`         | sound name | `minecraft:block.note.bell`  | Played when the bell rings. Empty rings silently                                                                                                                                |
| `resonateSound` | sound name | `minecraft:block.note.chime` | Played when the bell resonates because raiders are near. Empty resonates silently                                                                                               |

**It hangs the way the game's own bell does from 1.14 on.** Placed on top of a block it stands on the floor, turned the way you face; under a block it hangs from the ceiling; against a wall it hangs from that wall, and between two walls when the far side is solid too. It drops when whatever holds it is gone, and a bell between two walls becomes a single-wall bell when one of them goes. Its hit box follows vanilla's for each of the four, so `bounds` is not read.

**What rings it.** Using the side of the body, below the beam: a floor bell on the two faces its beam runs across, a wall bell on the two faces beside the wall, a ceiling bell on any side. The top, the bottom and anything above the body do nothing. A redstone signal rings it once as it switches on, and an arrow, a snowball or any other projectile rings it when it strikes a side that a hand could. The body swings away from the side it was struck on for two and a half seconds; redstone swings it along the way the bell faces.

**What a ring does.** Villagers within 32 blocks hear it and go indoors for fifteen seconds, to the nearest door their village knows. When a raider is within 32 blocks, the bell resonates a quarter second after the ring, and two seconds later every raider within 48 blocks glows for three seconds, with colored particles beside the bell on the side each one stands. A raider is anything a [raid](08-game-modes.md#raids) sent, and the game's own illagers and witches. A bell of this type is a village bell to every raid: it rings as each wave arrives without being named in the raid's `bell`.

**The models.** A bell has no `blocks` property, so its blockstate is keyed by `facing` and `attachment`. With `swing` set to `true`, those models draw the frame only, and the swinging part is one more entry named `body`, modeled in block space where it rests; it tilts around the point half a block in and three quarters of a block up, as vanilla's does. The `inventory` entry is the item, frame and body together. With `swing` set to `false` there is no `body` entry, and the four frame models draw the bell too.

**The swing is drawn by the client.** A ring reaches players as a block event, so a dedicated server swings the bell for everyone who has this mod, and a player without it only hears the bell. Sounds, resonance and glowing all happen on the server.

## Portways

*blocks*

`<namespace>/blocks/*.json`

```json
{
  "type": "portway",
  "material": "rock",
  "soundType": "stone",
  "creativeTab": "decorations",
  "portway": {
    "activateSound": "minecraft:block.beacon.activate",
    "travelSound": "minecraft:block.portal.travel",
    "names": ["Northgate", "Old Mill", "Fern Hollow"],
    "allow": [],
    "deny": [-1],
    "crossDimension": true,
    "gate": "",
    "network": "",
    "global": false,
    "tall": false,
    "facing": false,
    "activateParticle": "minecraft:portal",
    "travelParticle": "minecraft:portal",
    "carry": { "mount": false, "leashed": false, "pets": false, "crossDimension": true },
    "cost": {
      "xp": { "amount": 0, "perBlocks": 500, "dimension": 3, "max": 3, "points": false },
      "item": { "id": "minecraft:emerald", "amount": 1, "perBlocks": 0, "dimension": 0, "max": 0 },
      "health": { "amount": 0, "perBlocks": 0, "dimension": 0, "max": 0 },
      "hunger": { "amount": 0, "perBlocks": 0, "dimension": 0, "max": 0 },
      "cooldown": 30
    },
    "menu": { "order": "nearest", "previous": "minecraft:arrow", "next": "minecraft:arrow", "page": "minecraft:paper", "sort": "minecraft:compass", "locked": "minecraft:barrier" }
  },
  "variants": { "portway": { "meta": 0, "hardness": 5.0, "resistance": 30 } }
}
```

| Setting            | Type                  | Default                           | What it does                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| ------------------ | --------------------- | --------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `activateSound`    | sound name            | `minecraft:block.beacon.activate` | Played at the portway when a player adds it to their list. Empty plays nothing                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `travelSound`      | sound name            | `minecraft:block.portal.travel`   | Played at both ends when a player travels. Empty plays nothing                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `names`            | list of text          | empty                             | Names for placed portways. Each one takes a name from the list by its position, the same one every time, unless it was named another way. A list of one names them all                                                                                                                                                                                                                                                                                                                                  |
| `allow`            | list of dimension ids | empty                             | The only dimensions where this portway works and whose portways it lists. Empty allows every dimension                                                                                                                                                                                                                                                                                                                                                                                                  |
| `deny`             | list of dimension ids | empty                             | Dimensions where this portway does not work and whose portways it does not list. Beats `allow`                                                                                                                                                                                                                                                                                                                                                                                                          |
| `crossDimension`   | true or false         | `true`                            | `true`: the menu lists portways in every dimension. `false`: the menu lists only portways in the same dimension                                                                                                                                                                                                                                                                                                                                                                                         |
| `gate`             | gate name             | empty                             | A [gate](06-the-world-2.md#gates) the player must have opened to activate this portway, open its menu and travel to it. Without it the stop shows as locked. Name the same gate on every portway of a network to lock the whole network. Empty asks for none                                                                                                                                                                                                                                            |
| `network`          | text                  | empty                             | The group this portway belongs to. A portway lists and travels to portways of its own network only, and the menu leaves out the rest. Empty is the shared default network                                                                                                                                                                                                                                                                                                                               |
| `global`           | true, false or text   | `false`                           | With `true` every player sees this portway in the menu without activating it. With `"toggle"` it keeps its own `scope` and its placer or an operator can switch it to global and back from the menu, see Switching the scope. Otherwise a player sees only the ones they activated                                                                                                                                                                                                                      |
| `scope`            | text                  | `player`                          | Who shares the stops: `player` keeps a list per player, `team` shares what any member activates with the whole team (a team is a side from the pack's `<namespace>/teams` folder; players join it by being listed in its `players`, with `/rdpl team join <name>` unless it sets `joinable` to false, with `/rdpl team join` alone onto the smallest `balance` side, or by its `picks` draw, see [Teams](08-game-modes.md#who-joins)), `global` as above. Without a team a player keeps a personal list |
| `tall`             | true or false         | `false`                           | `true`: two blocks high, like a door. `false`: one block high. See [Tall and facing](#tall-and-facing)                                                                                                                                                                                                                                                                                                                                                                                                  |
| `facing`           | true or false         | `false`                           | `true`: faces the player who places it, and travelers arrive on that side. `false`: it does not turn, and travelers arrive without regard to its side. See [Tall and facing](#tall-and-facing)                                                                                                                                                                                                                                                                                                          |
| `activateParticle` | particle name         | empty                             | Particles shown at the portway when a player adds it to their list, such as `minecraft:portal`. Empty shows none                                                                                                                                                                                                                                                                                                                                                                                        |
| `travelParticle`   | particle name         | empty                             | Particles shown where the player leaves and where they arrive. Empty shows none                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `carry`            | object                | none                              | What goes along with the player. See [Carrying](#carrying)                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `cost`             | object                | free                              | What a trip costs, see the tables below                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `menu`             | object                | see [Menu](#menu)                 | The travel menu's starting order and its button icons, see the menu table below                                                                                                                                                                                                                                                                                                                                                                                                                         |

### Costs

```json
{
  "cost": {
    "xp": { "amount": 1, "perBlocks": 250, "dimension": 3, "max": 5 },
    "item": { "id": "minecraft:emerald", "amount": 1, "from": "ender" },
    "cooldown": 30
  }
}
```

The `cost` object holds one entry per kind of price, each optional. Leave them all out and a trip is free.

| Part       | Takes                                               | When the player is short                      |
| ---------- | --------------------------------------------------- | --------------------------------------------- |
| `xp`       | Experience levels, or points with `points`          | The trip is refused                           |
| `item`     | Items named by `id`, from the main inventory        | The trip is refused                           |
| `health`   | Half hearts, never taking the player below one      | Takes what is left, never refuses             |
| `hunger`   | Food points                                         | Takes what is left, never refuses             |
| `cooldown` | A plain number of seconds between trips, per player | The trip is refused until the time has passed |

| Key         | Type          | Default     | What it does                                                                                                                                        |
| ----------- | ------------- | ----------- | --------------------------------------------------------------------------------------------------------------------------------------------------- |
| `amount`    | whole number  | `0`         | Flat price of every trip                                                                                                                            |
| `perBlocks` | whole number  | `0`         | Adds one for every started `perBlocks` blocks of distance. `0` adds nothing. A trip between dimensions counts its distance as `0`                   |
| `dimension` | whole number  | `0`         | Added when the trip crosses dimensions                                                                                                              |
| `max`       | whole number  | `0`         | Highest price of the part. `0` means no limit                                                                                                       |
| `points`    | true or false | `false`     | `xp` only. `true`: prices in experience points. `false`: prices in levels                                                                           |
| `id`        | item name     | empty       | `item` only. Registry name of the item to pay with                                                                                                  |
| `from`      | text          | `inventory` | `item` only. `inventory` takes from the main inventory. `ender` also takes from the player's ender chest and from the ender storage blocks they own |

**Cooldown.** The wait starts when the player arrives. It is saved on the player as the game time at which the next trip is allowed, so it survives a restart, and each stop's tooltip shows the seconds left. `/rdplserver portway cooldown` sets or clears it.

### Using a portway

**Using it.** Right-clicking a portway adds the stop, its dimension and position, to that player's own list, which is saved on the player. A stop already in the list says so. Then the travel menu opens. A player who has not opened the portway's `gate`, or stands in a dimension the portway bars, is told so and the menu stays shut.

**Switching the scope.** On a portway with `"global": "toggle"` the scope button at the bottom of the menu switches that one portway between its own `scope` (`player` or `team`) and global. Only the player who placed it and operators see the button; a portway no player placed, such as one from world generation, a structure template or `/setblock`, answers to operators alone. The server checks every click. The switch is free and has no cooldown. Lists keep what they have learned and are neither copied nor cleared, and switching back removes the portway from the global list. The `allow`, `deny` and `crossDimension` limits, the `network`, the gate and the cost apply to the stop as before. The choice is saved with the portway's block entity and is not carried by its dropped item. `"toggle"` is ignored with a warning on a portway item and on a portway whose `scope` is already `global`.

### Stop names

**Names.** A portway shows the first of these that it has: a name of its own, a name from `names`, or its dimension and position. It has a name of its own when the item was named in an anvil before it was placed, or when a structure template or `/setblock` gives its block entity the string `Name`. A name taken from `names` is never saved, so editing the list renames portways that are already placed. There is no rename screen.

**Tokens and twins.** A name from `names` may hold `{biome}`, which becomes the name of the biome the portway stands in, such as `Dark Forest`. When two stops in a player's menu share a name, each shows its position after it, as in `Northgate (12, 64, -30)`, and its dimension too when they are in different dimensions.

### Menu

**The menu.** It lists the player's stops, the player's own, the global and the team stops as one list, in the order the player picked with the sort button: nearest (the current dimension first, nearest first, then the other dimensions by id), name A to Z (unnamed stops last, by position) or newest found (stops found before this version last). Stops that `allow`, `deny` or `crossDimension` bar are left out, and so are stops of another `network`. A stop whose `gate`, or whose dimension's [gate](06-the-world-2.md#gates), the player has not opened shows as a barrier marked locked, and choosing it gives the refusal. Each stop's tooltip lists what the trip would cost that player and the cooldown seconds left.

**Pages and forgetting.** Each page shows 45 stops. The bottom row holds the previous page arrow, the sort button, the page number, the next page arrow and, on a portway with `"global": "toggle"`, the scope button, in the columns `slots` gives them. Clicking the sort button switches to the next order; its tooltip shows the current order and the one a click picks. The player's choice is saved on the player and kept through relogging, death and dimension changes; until they pick one, the menu's `order` decides. Shift-clicking one of the player's own stops makes them forget it. Global stops and the portway the player stands at ignore it. There is no limit on the number of stops; the menu adds pages as needed.

**Search.** The box at the top right of the menu filters the list as the player types, by the stop's name or, for an unnamed stop, its dimension and position, ignoring case. An empty box shows every stop. A new search goes back to the first page and keeps the chosen order. Right-clicking the box clears it. The search is not saved.

```json
{ "menu": { "order": "name", "previous": "minecraft:spectral_arrow", "next": "minecraft:spectral_arrow", "page": "minecraft:book", "sort": "minecraft:clock", "locked": "mypack:sealed_rune", "scope": "minecraft:ender_pearl", "slots": { "previous": 1, "sort": 3, "page": 4, "next": 7, "scope": 5 } } }
```

| Setting  | Type    | Default               | What it does                                                                                                                                 |
| -------- | ------- | --------------------- | -------------------------------------------------------------------------------------------------------------------------------------------- |
| order    | text    | `nearest`             | The order a player sees until they pick one: `nearest`, `name` or `newest`                                                                   |
| previous | item id | `minecraft:arrow`     | Icon of the previous page button                                                                                                             |
| next     | item id | `minecraft:arrow`     | Icon of the next page button                                                                                                                 |
| page     | item id | `minecraft:paper`     | Icon of the page number                                                                                                                      |
| sort     | item id | `minecraft:compass`   | Icon of the sort button                                                                                                                      |
| locked   | item id | `minecraft:barrier`   | Icon of a stop the player has not unlocked                                                                                                   |
| scope    | item id | `minecraft:ender_eye` | Icon of the scope button, shown only on a portway with `"global": "toggle"`                                                                  |
| slots    | object  | see below             | The bottom row column, 0 to 8, of each button, by the keys `previous`, `sort`, `page`, `next` and `scope`. The defaults are 0, 2, 4, 8 and 6 |

Any item works, the pack's own included. An id that is no item is logged once and the default is shown. The menu takes these from the portway or travel item that opened it.

**Slots.** Each button keeps its column on every page, and one that is unusable at the moment, such as the previous arrow on the first page, leaves its column empty. A column that is not a whole number from 0 to 8 is logged and the button's default is used. Buttons claim columns in the order previous, sort, page, next, scope. When a button's column is already taken, it moves to its own default column if that is free, otherwise to the first free column from the left, and the move is logged. The scope button counts only on a portway with `"global": "toggle"`.

**Traveling.** Choosing a stop teleports the player to a free two-high space beside the target portway: the side it faces first when it has `facing`, then the other sides, then on top (two blocks above for a `tall` one), then the nearest open spot. A rider is dismounted, and the player arrives with no fall distance or momentum. The travel sound and `travelParticle` play at both ends. The price is checked before the trip and taken only once the player has arrived. Players in creative or spectator mode pay nothing and wait for nothing. If the target block is gone or is no longer a portway, or its dimension no longer exists, the stop is removed from the list and the player is told.

**In structures.** A portway has a block entity that holds its name and, for a `"toggle"` portway, its switched scope (`Global`) and its placer (`Placer`), so one saved inside a structure `.nbt` template (structure maps, village pieces, placed structures) works the same as one a player places. One placed from a template keeps its saved scope but not its placer, so only operators can switch it. A global portway joins the shared list when it loads or is activated and leaves it when it is broken.

### Carrying

```json
{ "carry": { "mount": true, "leashed": true, "pets": true, "crossDimension": false } }
```

| Key              | Type          | Default | What it does                                                                                                                   |
| ---------------- | ------------- | ------- | ------------------------------------------------------------------------------------------------------------------------------ |
| `mount`          | true or false | `false` | `true`: the mount the player controls goes along, and the player is put back on it. `false`: the mount stays behind            |
| `leashed`        | true or false | `false` | `true`: mobs within 10 blocks that are leashed to the player go along and are leashed again. `false`: leashed mobs stay behind |
| `pets`           | true or false | `false` | `true`: the player's tamed pets that are not sitting or leashed go along. `false`: pets stay behind                            |
| `crossDimension` | true or false | `true`  | `true`: what is carried goes along across dimensions too. `false`: nothing is carried between dimensions                       |

A trip always dismounts the player, and anything else riding them stays behind.

### Tall and facing

```json
{
  "type": "portway",
  "portway": { "tall": true, "facing": true },
  "variants": { "portway": { "meta": 0 } }
}
```

`tall` makes the portway two blocks high, like a door. Placing it needs room above, it places both halves, and breaking either one removes both and drops a single portway. The stop is the lower half, and using the upper half is the same as using the lower. `facing` turns it to face the player who places it, rotates and mirrors it with a structure template, and makes travelers arrive on the side it faces, looking the way it faces.

The block keeps its facing and half in its metadata, so with either set it takes one variant, and any others in `variants` are ignored. Its blockstate is keyed by `blocks` as usual, plus `facing` (`north`, `east`, `south`, `west`) where it faces and `half` (`lower`, `upper`) where it is tall. A structure template holds both halves of a tall portway, just as it does for a door. A pack that ships its own blockstate for a tall portway also needs an `inventory` variant in it for the item, since the item uses that variant and RDPL derives no item model from a pack blockstate.

### Travel items

*items*

`<namespace>/items/*.json`

```json
{
  "type": "portway",
  "creativeTab": "tools",
  "portway": {
    "network": "",
    "allow": [],
    "deny": [],
    "crossDimension": true,
    "cost": { "cooldown": 60 },
    "carry": { "pets": true },
    "travelSound": "minecraft:block.portal.travel",
    "travelParticle": "minecraft:portal",
    "consume": true,
    "bind": true
  }
}
```

| Key       | Type          | Default | What it does                                                                                                |
| --------- | ------------- | ------- | ----------------------------------------------------------------------------------------------------------- |
| `consume` | true or false | `false` | `true`: one item is used up after the player has arrived. Creative mode keeps it. `false`: the item is kept |
| `bind`    | true or false | `false` | `true`: the item is bound to one portway instead of opening the menu. `false`: the item opens the menu      |

The `portway` object also takes the keys of a portway block that apply to a trip: `network`, `crossDimension`, `allow`, `deny`, `gate`, `cost`, `menu`, `carry`, `travelSound` and `travelParticle`. Without `bind`, using the item opens the menu with every stop of its network. There is no portway to stand at, so nothing shows as here, and distances count from the player. The menu closes if the item leaves that hand. With `bind`, sneak-using the item on a portway of its network that the player knows, or a global one, and whose `gate` they have opened, binds it, and the tooltip shows its name. Using the item in the air then travels to the bound portway with every check the menu makes. An unbound item says so. If the bound portway is gone, the binding is cleared and the stop is forgotten.

## Models, blockstates and textures

*blocks and items*

Defining a block or item registers it. What it *looks* like is still an ordinary set of asset files, in the same folders and the same format Minecraft already uses, under your own namespace.

```
assets/mypack/blockstates/ruby_ore.json
assets/mypack/models/block/ruby_ore.json
assets/mypack/models/item/ruby/ruby.json
assets/mypack/textures/blocks/ruby_ore.png
assets/mypack/lang/en_us.lang
```

### Naming the variants

*models, blockstates and textures*

Every block with more than one variant gets a property called `blocks`, and its values are the variant names from the definition. So a block file registering `ruby_ore` and `deep_ruby_ore` needs a blockstate with those two variants:

```json
{
  "variants": {
    "blocks=ruby_ore": { "model": "mypack:ruby_ore" },
    "blocks=deep_ruby_ore": { "model": "mypack:deep_ruby_ore" }
  }
}
```

A block with a single variant keeps the `blocks` property too, so its key is still `blocks=<name>`, but only on the types that have that property at all. Twelve types spend their whole metadata on their shape, hold one variant and carry no `blocks` property, so they key on their own properties alone. [Blockstates by type](#blockstates-by-type) says which is which.

Where the block has properties of its own, they are joined with commas in the order the state lists them, `blocks=ruby_log,axis=y`, `blocks=ruby_slab,half=bottom`, `blocks=ruby_wall,up=true,north=true`. A stairs block has no `blocks` property, so it is keyed by `facing=east,half=bottom,shape=straight` and nothing else. Two properties are left out on purpose: a wall's own variant property, and a leaf block's `check_decay` and `decayable`, so leaves need only `blocks=ruby_leaves`. A banner has no variant property at all, and is keyed by `rotation=0` through `15` standing or `facing=north` on a wall, which [Banners](#banners) covers.

### Blockstates by type

*models, blockstates and textures*

Two things decide what a blockstate file has to hold: whether the type carries the `blocks` property, and what properties it has of its own.

| Type                      | Registers                                            | Blockstate properties                                                                                                             | Variants |
| ------------------------- | ---------------------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------- | -------- |
| `basic`, `ore`, `falling` | one block                                            | `blocks`                                                                                                                          | 16       |
| `container`               | one block                                            | `blocks`                                                                                                                          | 16       |
| `flower`                  | one block                                            | `blocks`                                                                                                                          | 16       |
| `portal`                  | one block                                            | `blocks`                                                                                                                          | 16       |
| `portway`                 | one block                                            | `blocks`, plus `facing` when the block sets `facing`, and `half`, which is `lower` or `upper`, when it sets `tall`                | 1        |
| `fence`, `pane`           | one block                                            | `blocks`, `north`, `east`, `south`, `west`                                                                                        | 16       |
| `wall`                    | one block                                            | `blocks`, `up`, `north`, `east`, `south`, `west`                                                                                  | 16       |
| `slab`                    | two, `<name>` and `<name>_double`                    | the half slab `blocks` and `half`; the double `blocks` alone                                                                      | 8        |
| `log`, `pillar`           | one block                                            | `blocks`, `axis`, which is `x`, `y`, `z` or `none`                                                                                | 4        |
| `carpet`                  | one block                                            | `blocks`; the model is the vanilla `block/carpet`, with the texture as `wool`                                                     | 16       |
| `leaves`                  | one block                                            | `blocks`                                                                                                                          | 4        |
| `stairs`                  | one block                                            | `facing`, `half`, `shape`                                                                                                         | 1        |
| `door`                    | one block                                            | `facing`, `half`, `hinge`, `open`                                                                                                 | 1        |
| `trapdoor`                | one block                                            | `facing`, `half`, `open`                                                                                                          | 1        |
| `fence_gate`              | one block                                            | `facing`, `in_wall`, `open`                                                                                                       | 1        |
| `banner`                  | two, `<name>` and `<name>_wall`                      | standing `rotation`, `0` to `15`; the wall one `facing`                                                                           | 1        |
| `ladder`, `torch`         | one block                                            | `facing`, and a torch adds `up` to the four walls                                                                                 | 1        |
| `bell`                    | one block                                            | `facing` and `attachment`, which is `floor`, `ceiling`, `single_wall` or `double_wall`, plus a `body` entry for the swinging part | 1        |
| `crop`                    | one block                                            | `age`, always `0` to `7`, whatever `maxAge` says                                                                                  | 1        |
| `crop` with `tall`        | `<name>` and `<name>_part1` up to `_part<parts - 1>` | `age`, always `0` to `7`, on every block                                                                                          | 1        |
| `flower` with `tall`      | `<name>` and `<name>_part1` up to `_part<parts - 1>` | `blocks` on every block                                                                                                           | 16       |
| `cane`                    | one block                                            | `age`, `0` to `15`                                                                                                                | 1        |
| `sapling`                 | one block                                            | `stage`, `0` to one less than `stages`                                                                                            | 1        |
| `vine`                    | one block                                            | `up`, `north`, `east`, `south`, `west`, and multipart only                                                                        | 1        |

Four properties are dropped for you, so write the keys without them: `powered` on doors and gates, `variant` on walls, and `check_decay` and `decayable` on leaves.

A crop keeps vanilla's eight `age` values whatever `maxAge` is, since `maxAge` only decides how far it grows, so its blockstate always writes `age=0` through `age=7`. The part blocks of a tall crop follow the same rule: each `<name>_part1`, `<name>_part2` and so on has a blockstate of its own, with `age=0` through `age=7`, and models named `<name>_part<n>_stage<age>`. See [Tall plants](#tall-plants).

Two types register a second block. A slab's `<name>_double` needs a blockstate of its own, keyed on `blocks` with no `half`, and it never gets an item of its own. A banner's `<name>_wall` is covered under [Banners](#banners).

**Vine is the one type that cannot use the Forge format**, since `forge_marker` does not support multipart, so its blockstate is a plain vanilla `multipart` list with the texture baked into the model.

**The Forge format is shorter, and it is what the example pack uses.** A vanilla blockstate spells out every combination as its own key, which for stairs is forty of them. With `"forge_marker": 1` the file lists each property once and the game combines them, so the same forty states are eleven entries:

```json
{
  "forge_marker": 1,
  "defaults": {
    "model": "stairs",
    "textures": {
      "bottom": "mypack:blocks/ruby_brick",
      "top": "mypack:blocks/ruby_brick",
      "side": "mypack:blocks/ruby_brick"
    },
    "uvlock": true
  },
  "variants": {
    "inventory": [{}],
    "facing": { "east": { "y": 0 }, "south": { "y": 90 }, "west": { "y": 180 }, "north": { "y": 270 } },
    "half": { "bottom": {}, "top": { "x": 180 } },
    "shape": {
      "straight": {},
      "inner_left": { "model": "inner_stairs" },
      "inner_right": { "model": "inner_stairs" },
      "outer_left": { "model": "outer_stairs" },
      "outer_right": { "model": "outer_stairs" }
    }
  }
}
```

`defaults` is merged into every entry, a bare model name such as `stairs` means `minecraft:block/stairs`, and `inventory` is the model the item in your hand uses. The three stairs parents, `stairs`, `inner_stairs` and `outer_stairs`, take `bottom`, `top` and `side` textures.

**The connecting types add a submodel per side.** A fence, pane or wall has one boolean per direction, and a `true` glues another model onto the post rather than replacing it:

```json
{
  "forge_marker": 1,
  "defaults": {
    "model": "fence_post",
    "textures": { "texture": "mypack:blocks/ruby_planks" },
    "uvlock": true
  },
  "variants": {
    "blocks": {
      "oak": { "textures": { "texture": "mypack:blocks/ruby_planks" } },
      "birch": { "textures": { "texture": "mypack:blocks/pale_planks" } }
    },
    "north": { "true": { "submodel": { "north": { "model": "fence_side", "uvlock": true } } }, "false": {} },
    "east": { "true": { "submodel": { "east": { "model": "fence_side", "y": 90, "uvlock": true } } }, "false": {} },
    "south": { "true": { "submodel": { "south": { "model": "fence_side", "y": 180, "uvlock": true } } }, "false": {} },
    "west": { "true": { "submodel": { "west": { "model": "fence_side", "y": 270, "uvlock": true } } }, "false": {} }
  }
}
```

The parents are `fence_post` and `fence_side` with a `texture`; `wall_post` and `wall_side` with a `wall`, plus `block` for the no-post case; and `pane_post`, `pane_side`, `pane_side_alt`, `pane_noside` and `pane_noside_alt` with a `pane` and an `edge`. Every one of them wants `"uvlock": true`.

The rest take a single parent. `cube_all` takes an `all`, and is what a `basic`, `ore`, `falling` or `leaves` block wants. `cube_column` takes an `end` and a `side`, which is a `log`, turned by `axis`. `cross` takes a `cross` and is what a `flower`, `cane` or `sapling` wants; a `crop` uses its own per-stage models. A slab needs two models of its own, a bottom half and a top half, since it is drawn as a shape rather than a cube.

**The example pack is the worked reference.** [RDPLExamplePack.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExamplePack.zip) ships a definition, a blockstate and models for every type in the table above, in both the vanilla and the Forge format, so a shape that is not obvious is quicker to copy than to work out.

### Item models

*models, blockstates and textures*

By default the item uses whatever the blockstate gives that variant, so nothing more is needed. Setting `"itemModel": "item"` on the block makes it look for its own file instead, at `models/item/<block>/<variant>.json`.

Items are always that second way round, because every pack item has subtypes:

```
assets/mypack/models/item/ruby/ruby.json
assets/mypack/models/item/ruby/polished_ruby.json
```

The path is the item's registry name, then the variant name.

Fluids need no model at all, one is generated from the `still` and `flow` textures.

### Doors, trapdoors and fence gates

*models, blockstates and textures*

All three spend their whole metadata on the shape they take, so each is a single variant, and each has a few things worth knowing before you write the files.

**They carry no `blocks` property**, so their blockstates are keyed by the shape alone: `facing=east,half=lower,hinge=left,open=false` for a door, `facing=north,half=bottom,open=false` for a trapdoor, `facing=south,in_wall=false,open=false` for a gate. That is 32 keys, 16 and 16.

**`powered` is left out of doors and gates.** Both really have it, and both would otherwise double their blockstates for an axis that changes nothing you can see. It is dropped for you, exactly as the game drops it from its own doors and gates, so write the keys without it. Trapdoors never had it.

**Point the models at the parents that take textures**, not at the finished vanilla ones:

| Type         | Parents                                                                                              |
| ------------ | ---------------------------------------------------------------------------------------------------- |
| `door`       | `block/door_bottom`, `block/door_bottom_rh`, `block/door_top`, `block/door_top_rh`                   |
| `trapdoor`   | `block/trapdoor_bottom`, `block/trapdoor_top`, `block/trapdoor_open`                                 |
| `fence_gate` | `block/fence_gate_closed`, `block/fence_gate_open`, `block/wall_gate_closed`, `block/wall_gate_open` |

A door takes two textures, `bottom` and `top`; the other two take one, `texture`. Both door top models reach for `bottom` to face their upper edge, so declare both in all four files even though the top ones seem to need only one. Gate variants want `"uvlock": true`, as the game's own do.

**Their textures use every pixel, and this is the one that catches people.** A door's wide faces are mapped `[0, 0, 16, 16]`, the whole image, and its narrow edges and its top and bottom come out of the same square: columns 0 to 3 for the sides, 13 to 16 for the top and bottom. A trapdoor is the same, its flat faces the whole image and its four rims taken from rows 13 to 16.

So leave no empty margin. Clear a few columns at one edge, thinking the shape is narrower than the file, and you cut a slit clean through the middle of the face and lose the top and bottom entirely. Draw the frame or the stiles into those edge pixels instead, and they read as trim on the block's own edges.

**Their items differ by type.** A door's is a flat sprite, `item/generated` over its own `textures/items/<name>.png`, since a door in the hand is drawn as a picture rather than a shape. A trapdoor's and a gate's parent a block model instead, the bottom half and the closed gate, which is what the game does with its own.

All three take whatever `material` you give them. A gate is built on a block that fixes itself to wood, so this mod sets the material back to yours as it registers, and a stone gate is mined with a pickaxe like the stone it says it is.

### Banners

*models, blockstates and textures*

A banner is the one type where the shape of the block and the shape of the model part ways, so it is worth setting out in full.

**It registers two blocks.** One definition gives you the standing banner under your own name and a second block named `<name>_wall` for the hanging one. Both need a blockstate; only the standing one gets an item, and that item decides which of the two it places, standing when you click the top of a block and wall when you click a side. You never place the wall block directly and it needs no item of its own.

**The standing one needs a Forge blockstate.** Its property is `rotation`, running `0` to `15`, because a banner turns in sixteenths rather than quarters. A vanilla blockstate cannot express that: its `y` goes through `ModelRotation`, which only accepts 0, 90, 180 and 270 and throws on anything else. Forge's format takes any angle, so the sixteen entries are written as a transform:

```json
{
  "forge_marker": 1,
  "defaults": { "model": "mypack:my_banner" },
  "variants": {
    "rotation": {
      "0": { "transform": { "rotation": { "y": 0 } } },
      "1": { "transform": { "rotation": { "y": -22.5 } } }
    }
  }
}
```

…and so on to `15`, each one `-22.5` degrees further round. The sign matches the game's own banners, which turn by minus the rotation. Build the model facing south, since that is where a banner placed by a player looking south ends up pointing. The wall block is an ordinary vanilla blockstate with the usual four `facing` entries at 0, 90, 180 and 270, since there is nothing fractional about it.

**A pack ported from the modern line gets these written for it.** When a banner on the modern line has no 1.12.2 blockstate, the port generates the standing one with the sixteen `rotation` entries shown above, a `<name>_wall` blockstate with the four `facing` entries, and a flat item model from the banner's texture, and notes it in the port log. A blockstate you ship yourself is left as it is.

**The model is nearly two blocks tall.** A banner occupies one block for placement and collision, but it is drawn far outside it, and a model that stops at the top of its own block looks stunted. Vanilla's proportions, in sixteenths of a block, are worth copying exactly:

| Part        | From   | To      |
| ----------- | ------ | ------- |
| Post        | `0`    | `28`    |
| Crossbar    | `28`   | `29.33` |
| Cloth       | `2.67` | `29.33` |
| Cloth width | `1.33` | `14.67` |
| Wall cloth  | `-13`  | `13.67` |

So a standing banner reaches to `29.33`, most of two blocks, and a wall banner hangs thirteen sixteenths *below* the block holding it. Model elements may run from `-16` to `32`, so both fit. The wall form has no post or crossbar, only cloth.

**The cloth is twice as tall as it is wide, and your texture has to be too.** That face is `13.33` by `26.67`. Map a square texture onto it and the design is squeezed to half its height. Block textures cannot themselves be twice as tall as they are wide, since anything non-square is read as an animation, so the way round it is a larger square sheet with the cloth in part of it: a 32×32 file holding the cloth as a 16×32 region, addressed as `"uv": [0, 0, 8, 16]`, with the post and crossbar strips in the space beside it. UV coordinates always run 0 to 16 whatever the file's resolution, so the same numbers work at any size.

**Its item wants a model of its own.** An item that inherits a model this tall will burst out of its slot at the usual block scale, so give `models/item/<name>.json` a `display` block of its own with the scale brought down and the whole thing translated back into the frame.

**There are no colors or patterns on it.** A pack banner has no tile entity, so nothing carries the layer list vanilla banners keep in theirs. The design is the texture, the same way a door's look is its texture, and one definition is one banner. Dyeing it and stacking patterns on it is not something a pack can reach.

**It takes the `material` you give it.** The block it is built on fixes itself to wood, so this mod sets the material back to yours as it registers, and a stone banner is mined with a pickaxe like the stone it says it is.

### Textures written as pixel maps

*models, blockstates and textures*

A texture can be a JSON file instead of a PNG. Put it where the PNG would have gone with `.json` on the end of the whole name, so `textures/blocks/panel.png.json` answers every request for `textures/blocks/panel.png`. Nothing else changes: models point at `mypack:blocks/panel` as they always did, and the atlas, mipmaps and an animation `.mcmeta` all work, because what the game receives is still a PNG. Compressed layers are pixel maps RDPL builds in memory from the base texture, and a pack PNG at the layer's texture path replaces the generated one.

```json
{
  "extends": "mypack:textures/blocks/panel_template",
  "size": "16x16",
  "palette": { "s": "#EDE9E2", "d": "#C6C1B5", "e": "#9E988C", "p": "#F6F4EF" },
  "tint": { "from": "#626669", "to": "#DBDFE2" },
  "notes": {
    "s": "the flat surface",
    "d": "shadow inside the border",
    "e": "the outer edge",
    "p": "the raised panel"
  },
  "rows": [
    "eeeeeeeeeeeeeeee",
    "edddddddddddddde",
    "edssssssssssssde",
    "edspppppppppssde",
    "edspppppppppssde",
    "edspppppppppssde",
    "edspppppppppssde",
    "edssssssssssssde",
    "edssssssssssssde",
    "edspppppppppssde",
    "edspppppppppssde",
    "edspppppppppssde",
    "edspppppppppssde",
    "edssssssssssssde",
    "edddddddddddddde",
    "eeeeeeeeeeeeeeee"
  ]
}
```

| Key       | Required          | Value                       | Default | What it does                                                             |
| --------- | ----------------- | --------------------------- | ------- | ------------------------------------------------------------------------ |
| `size`    | yes, or inherited | `widthxheight`              |         | How many pixels across and down                                          |
| `rows`    | yes, or inherited | list of text                |         | One string per row of pixels, one character per pixel, from the top down |
| `palette` | yes, or inherited | object                      |         | A character to a color, `#RRGGBB` or `#AARRGGBB`                         |
| `extends` | no                | another pixel map           |         | The map this one starts from                                             |
| `tint`    | no                | object with `from` and `to` |         | Recolors everything inherited along a ramp between two colors            |
| `notes`   | no                | object                      |         | A character to a line saying what it is for, inherited and never drawn   |

**There is no name to declare.** The file's own path is its name, exactly as a PNG's is, so a map at `assets/mypack/textures/blocks/panel.png.json` is `mypack:blocks/panel` in a model and a map at `assets/mypack/textures/items/gem.png.json` is `mypack:items/gem` in an item model. Nothing points at a pixel map specially; a block or an item names its texture the way it always did and never learns which of the two it got. That also means the block and item folders stay apart, as they do for PNGs: `textures/blocks/gem.png.json` and `textures/items/gem.png.json` are two different textures and are cached as two different files.

**Any size you like**, up to 4096 a side, and the two sides need not match. `16x16` is an ordinary block face, `16x32` is the sort of tall strip a door half or an animation wants. The size is checked rather than guessed: give one row per line of pixels and one character per pixel across, or the map is refused and the log names the row and what it found. A character with no color in the palette is left clear, so `.` or a space is a hole.

**Templates are the point of it.** `extends` names another pixel map, as `namespace:path` or a bare path in the same pack, and the file that extends it inherits its `size`, its `rows` and its `palette`. Anything it names itself wins, and it need not name everything, so a whole variant can be a handful of colors:

```json
{
  "extends": "mypack:textures/blocks/panel.png",
  "palette": { "s": "#AA7EB1", "d": "#8B6292", "e": "#6B4A72", "p": "#C5A1CB" }
}
```

That is a complete second texture: the same shape in purpur, and if the shape is ever redrawn in the template every variant follows. A variant may instead give its own `rows` and keep the template's palette, which is the other way round, the same colors in a different pattern. Inheritance runs up to eight deep, a loop is caught and reported, and a map naming a template nothing provides is reported rather than drawn blank.

**Which of two textures is the template** is settled by which one holds more distinctions, not by which was drawn first. A variant gives each character one color, so every pixel the template calls the same character comes out the same color in the variant. An ore drawn on stone therefore cannot inherit the stone's `rows`: the stone calls the speck positions plain stone, and nothing a variant can write splits one character into two. Turn it round and it works. Let the ore be the template, so the stone tones and the ore tones each hold characters of their own, and a second ore is four colors:

```json
{
  "extends": "mypack:textures/blocks/ore_template",
  "palette": { "4": "#768291", "5": "#5E6977", "6": "#66717F", "7": "#848F9D" }
}
```

A variant that really does want a different pattern gives its own `rows`, as above, and then inherits only the palette. That is worth doing when the colors are the point and the shape is incidental; when the shape is the point, put the shape in the template and let the variants name colors.

**A template need not be a texture at all.** A map is only served to the game when its path ends in `.png`, so a template at `textures/blocks/ore_template.json` is invisible to the game and exists purely to be extended, while one at `textures/blocks/ore_template.png.json` would also answer requests for `ore_template.png`. Name a shared shape without the `.png` and nothing can ask for it by accident.

**A template can be a real image instead of a map.** Point `extends` at a PNG that any pack or the game itself provides and the palette changes meaning: keys become the colors already in that image, values the colors to put in their place. Nothing is traced and no `rows` are written, so a pack can recolor a vanilla or mod texture where it stands:

```json
{
  "extends": "minecraft:textures/blocks/coal_ore.png",
  "palette": {
    "#3F3F3F": "#C4353F",
    "#343434": "#8E2029",
    "#373737": "#A32A33",
    "#454545": "#DE5F68"
  }
}
```

That is a ruby ore in vanilla's own stone: the four speck tones are swapped and every other pixel is left as it was. A color the image does not contain simply never matches, and the size comes from the image unless you name one, which must then agree.

`extends` prefers a pixel map: it looks for the map at that path first and only falls back to the image when no pack provides one. A name that is neither is reported rather than drawn blank. Building on an image is client-side work, since it is the game's own resources being read, so a dedicated server never does it.

**A template can be tinted instead of repainted.** `tint` names two colors and recolors everything the map inherits along the ramp between them. Each inherited color's brightness is its place on that ramp, so black lands on `from`, white lands on `to`, and every tone between is mixed in proportion. Transparency is left alone. That makes a grayscale template plus two colors a complete variant:

```json
{
  "extends": "mypack:textures/items/materials/ingot.png",
  "tint": { "from": "#626669", "to": "#DBDFE2" }
}
```

`from` may be left out, in which case it is black and the tint becomes an ordinary multiply, the same shape as a `tintindex` at render time. The difference is that this one is drawn into the PNG once and cached, so it costs nothing per frame and reaches a texture nothing tints, but it also cannot follow a biome the way `grass` or `foliage` can.

The template stays an ordinary map: open it, look at it, and it draws as the gray it is. Both colors take `#RRGGBB`, `#AARRGGBB` or a leading `0x`, and a value that is neither leaves the map undrawn rather than drawing it in the wrong color. A tint is inherited like everything else and the first one down the chain wins, so a variant's own tint beats the one it extends. It works on an image template too, where it runs after the palette's color swaps.

**A tint is a ramp between two colors**, so it only suits a texture whose tones sit on one. A shape with two unrelated regions, an ore's stone against its specks, is not that, and wants its palette written out instead.

**Knowing what a template's characters mean** is the awkward part of extending one, which is what the `notes` block above is for: a character to a short line, inherited the same way the palette is and never drawn. Label a template's characters and whoever extends it knows which to override.

`/rdpl pixelmap <namespace:path>` then reports what a map actually came out as, which is the reliable way to write a variant without opening every file up the chain:

```
oretest:textures/blocks/ruby_ore.png is 16x16
  built from oretest:textures/blocks/ruby_ore.png.json
  built from oretest:textures/blocks/gem_ore.png.json
  rows come from oretest:textures/blocks/gem_ore.png.json
  1  #C4353F  17 pixel(s)  set by ruby_ore.png.json  ore body, most of every lump
  2  #8E2029   8 pixel(s)  set by ruby_ore.png.json  ore shadow, the darkest tone
  a  #747474  86 pixel(s)  set by gem_ore.png.json   stone, the commonest tone
```

Every character is listed with its color, how many pixels it covers, which file in the chain set it and what that file says it is for. The path may be given the short way, `mypack:blocks/panel`, or in full. A character showing 0 pixels is one the palette names and the rows never use, which is usually a typo in a row.

**Drawn images are kept on disk** in `rdploader/pixelmap-cache`, under a folder per namespace and named after the texture with a hash of its source on the end. The hash covers the whole chain, the map itself and every template above it, so editing a template changes the stamp of every variant that inherits from it and they are all redrawn. When a map is redrawn its older files are swept away.

The folder is also gone over every time the packs are scanned, and any image whose map no pack provides any more is deleted, along with any folder left empty. Rename a texture, drop a pack, delete a map, and its cached image goes with it rather than sitting there for good. Deleting the whole folder costs nothing but the time to draw them again, and it is skipped when packs are scanned, so it is never mistaken for a pack.

A PNG always wins. If both `panel.png` and `panel.png.json` exist, the PNG is served and the map is never drawn, so a generated texture can be replaced by a painted one later without changing anything that points at it.

**Nobody has to write these files by hand.** The repository ships scripts for the whole round trip in [`pixelmap/`](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/tree/1.12.2-1.0-Release/pixelmap): `png_to_pixelmap.py` turns one PNG into a map, `convert_pack.py` does it for every texture a pack holds, and `verify_pack.py` draws a converted pack's maps and compares them to the PNGs they came from, so a conversion can be trusted before the originals are put aside.

### Traps worth knowing

*models, blockstates and textures*

**A blockstate naming a bare vanilla model inherits vanilla's textures too.** `normal_torch`, `ladder`, `wooden_door_*` and `wheat_stage*` all carry their own textures, so a block pointing at one gets vanilla's look no matter what you put in the blockstate. Parent models such as `cube_all`, `cross` and `block/crop` take their textures from the blockstate and behave, as do the door, trapdoor and gate parents listed under [Doors, trapdoors and fence gates](#doors-trapdoors-and-fence-gates).

**`forge_marker: 1` does not support multipart.** A vine blockstate has to be plain vanilla multipart, with the textures baked into the model rather than passed in.

**Names come from the language file, and a block wants TWO of them.** A block or item shows a raw key until `lang/en_us.lang` gives it one. The item you hold and place is keyed by the block's registry name with the variant after it, `tile.mypack:ruby_ore.ruby_ore.name=Ruby Ore`, and that is the one most packs remember. The BLOCK itself is keyed by the registry name alone, `tile.mypack:ruby_ore.name=Ruby Ore`, and that is what anything asking the placed block for its name reads — the title bar of a container's screen among them. Write both, or the item reads correctly in your hand while the screen it opens has a blank title.

**Single-variant types name themselves twice.** A block that can hold several variants is keyed by its registry name alone, as above. A block whose whole metadata goes on its shape adds the variant name after it, so a door defined in `blocks/my_door.json` with one variant called `my_door` is `tile.mypack:my_door.my_door.name=My Door`. That covers `door`, `trapdoor`, `fence_gate`, `banner`, `stairs`, `ladder`, `torch`, `crop`, `cane`, `sapling` and `vine`. Where such a type has an item of its own, as a door and a banner do, it wants the same key again under `item.` rather than `tile.`.

## Making vanilla treat your block properly

*blocks and items*

Vanilla checks for its own blocks by identity in a dozen places, so a pack block that should obviously work often doesn't. Two keys cover it.

```json
{
  "material": "ground",
  "plantTypes": ["plains", "crop"],
  "behavesAs": ["till", "path"],
  "variants": { "ruby_grass": { "meta": 0, "hardness": 0.6 } }
}
```

**`plantTypes`** lists the Forge plant types your block supports, so saplings, crops and flowers can be planted on it.

**`behavesAs`** makes vanilla treat your block like one of its own:

| Value     | What it does                                                                                                      |
| --------- | ----------------------------------------------------------------------------------------------------------------- |
| `till`    | A hoe turns it into farmland                                                                                      |
| `path`    | A shovel turns it into a grass path                                                                               |
| `bush`    | Flowers, grass and saplings can be planted on it and stay on it, as on dirt. The same as `plains` in `plantTypes` |
| `animals` | Animals spawn on it in the light, as they do on grass                                                             |

### Spawn and weather shields

A block can keep mobs from spawning around it, keep the weather off the ground around it, or both.

```json
{
  "blocksSpawns": { "radius": 48, "mobs": "hostile", "entities": ["minecraft:zombie", "minecraft:skeleton"] },
  "blocksWeather": { "radius": 32 },
  "variants": { "ward_stone": { "meta": 0, "hardness": 2.0 } }
}
```

**`blocksSpawns`** stops natural spawning in a cube around the block, `radius` blocks out in every direction, up and down included. Spawners, spawn eggs, commands and breeding still work. It works as soon as the block is placed and stops when it is broken.

| Key        | Value                       | Default   | What it does                                                                |
| ---------- | --------------------------- | --------- | --------------------------------------------------------------------------- |
| `radius`   | 1 to 128                    | 32        | How far the block reaches                                                   |
| `mobs`     | `hostile`, `passive`, `all` | `hostile` | Which mobs are stopped: monsters, everything else, or both                  |
| `entities` | list of entity ids          | none      | Stops only these, still within `mobs`. An unknown id is logged and left out |

**`blocksWeather`** keeps rain and snow off every column within `radius` blocks across, at any height. No snow settles there, seasonal snow included, water does not freeze, cauldrons do not fill and lightning does not strike. Players with RDPL see no rain or snow falling there, and hear no rain. Snow already on the ground still melts. A dimension with its own weather renderer still draws its rain there.

| Key      | Value    | Default | What it does                      |
| -------- | -------- | ------- | --------------------------------- |
| `radius` | 1 to 128 | 32      | How many blocks across it reaches |

[Contents](../../HOWTO.md#english) · [← Previous](02-how-packs-work.md) · [Next →](03-blocks-and-items-2.md)
