[Contents](../../HOWTO.md#english) · [← Previous](03-blocks-and-items-1.md) · [Next →](04-crafting-loot-and-trade.md)

## Items

*blocks and items*

`<namespace>/items/*.json`

The file's path is the item's registry name, so `mypack/items/ruby.json` registers `mypack:ruby`. The keys inside `variants` name that one item's metadata values, and each one's model goes at `models/item/ruby/<key>.json`.

Every key, shown at once. A real file writes only the ones it needs. A key marked for one type is read only by that type.

```json
{
  "inherits": "mypack:food_template",
  "type": "food",
  "creativeTab": "mypack:tab",
  "material": "mypack:ruby",
  "toolClass": "pickaxe",
  "slot": "head",
  "eat": true,
  "alwaysEdible": false,
  "useDuration": 32,
  "attackSpeed": -2.4,
  "cooldown": 40,
  "rolls": "d6",
  "sleepingBag": true,
  "container": "minecraft:glass_bottle",
  "crop": "mypack:ruby_crop",
  "soil": "minecraft:farmland",
  "potionTypes": ["mypack:ruby_tonic"],
  "rocket": "mypack:supply_rocket",
  "attackReach": 5.0,
  "sweep": { "shape": "arc", "reach": 4.0, "angle": 90.0, "damage": 0.5 },
  "combo": { "window": 40, "steps": [{ "damage": 1.0 }, { "damage": 1.5 }] },
  "fireSeconds": 10,
  "finisher": { "targets": ["minecraft:skeleton"], "health": 1.0, "damage": 150.0, "damageType": "fireworks", "push": { "horizontal": 2.0, "vertical": 4.0 } },
  "chargeLeap": { "minTicks": 10, "maxTicks": 40, "upward": 1.25, "forward": 1.0, "cooldown": 40, "onGround": true },
  "landingSlam": { "radius": 6, "damage": 32, "minAirTicks": 5, "fullAirTicks": 35, "potion": "mypack:astral_erosion", "duration": 160, "amplifier": 0, "knockback": 3.0, "lift": 0.5, "particles": "explosion_large", "sound": "entity.generic.explode" },
  "fallImmune": true,
  "explosionResistance": 0.1,
  "knockbackResistance": 0.6,
  "attractItems": { "radius": 6.0, "strength": 0.004 },
  "heldSound": "mypack:beam_hum",
  "onHit": [{ "potion": "minecraft:slowness", "duration": 160, "amplifier": 0, "chance": 1.0, "radius": 1.5, "extraDamage": 4.0, "swept": true, "particles": "snowball", "sound": "block.glass.break" }],
  "unbreakable": false,
  "noBlockBreak": false,
  "rollStore": "dice_total",
  "locates": "Village",
  "passesTurn": false,
  "bauble": "ring",
  "wornEffects": [{ "potion": "minecraft:night_vision", "amplifier": 0, "ambient": false, "showParticles": false }],
  "wornAttributes": [{ "attribute": "generic.maxHealth", "amount": 2.0, "operation": 0 }],
  "needs": { "advancement": "mypack:story/ruby", "team": "miners" },
  "requires": ["mypack"],
  "variants": {
    "ruby_apple": {
      "meta": 0,
      "maxSize": 64,
      "rarity": "rare",
      "healAmount": 6,
      "saturation": 0.8,
      "oreDict": ["foodRuby"],
      "potion": "minecraft:speed,600,1",
      "potions": [{ "potion": "minecraft:regeneration", "duration": 100, "amplifier": 0, "chance": 50 }]
    },
    "dried_ruby_apple": { "meta": 1, "healAmount": 3, "saturation": 0.4 }
  }
}
```

### Item types

*items*

| Type                | What you get                                                                                                                                   |
| ------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------- |
| `basic`             | A plain item. Used when `type` is missing                                                                                                      |
| `food`              | Eaten, with hunger and saturation                                                                                                              |
| `drink`             | Drunk rather than eaten, returning an empty container                                                                                          |
| `tool`              | Pickaxe, axe, shovel or sword from a material                                                                                                  |
| `armor`             | Helmet, chestplate, leggings or boots from a material                                                                                          |
| `seed`              | Plants one of your crops                                                                                                                       |
| `potion`            | Applies your potion effects when used                                                                                                          |
| `portway`           | Travels to a portway: opens the menu of every stop, or goes to the one it is bound to. See [Portways](03-blocks-and-items-1.md#portways)       |
| `potion_bottle`     | Holds your potion types, and shows them in a creative tab                                                                                      |
| `container_upgrade` | Turns a placed container into a larger one, keeping what is in it. See [Upgrading a container](03-blocks-and-items-1.md#upgrading-a-container) |
| `rocket`            | Places one of your Galacticraft rocket variants on a launch pad                                                                                |
| `record`            | A music disc that plays in a jukebox. Its `jukebox` keys are written below                                                                     |
| `bow`               | A bow with its own durability, repair item, arrow damage, arrow speed, draw time and spread. Its keys are written below                        |

A `potion_bottle` lists what it can hold with `potionTypes`, an array of potion type names such as `["mypack:ruby_tonic"]`. One with an empty list registers nothing, and the log says so.

```json
{
  "type": "potion_bottle",
  "potionTypes": ["mypack:ruby_tonic"],
  "splash": "mypack:splash_bottle",
  "lingering": "mypack:lingering_bottle"
}
```

| Key         | Meaning                                                                                                                                            |
| ----------- | -------------------------------------------------------------------------------------------------------------------------------------------------- |
| `splash`    | An item name, such as another `potion_bottle` or `minecraft:splash_potion`. Gunpowder in the brewing stand turns this bottle into it. Default none |
| `lingering` | An item name that dragon's breath turns the `splash` form into, so it needs `splash`. Default none                                                 |

A `rocket` names the entity variant it places with `rocket`. It needs Galacticraft, and without it or without `rocket` it registers nothing, and the log says so. See Galacticraft rockets under Entity variants.

A `record` is a music disc. Its `jukebox` object names the song and how it behaves in a jukebox.

```json
{
  "type": "record",
  "jukebox": {
    "sound": "mypack:song_one",
    "ticks": 2400,
    "comparator": 7
  }
}
```

| Key                  | Required | Value          | Default                       | What it does                                                                                                                                                                                  |
| -------------------- | -------- | -------------- | ----------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `jukebox.sound`      | yes      | sound id       | none                          | The song the jukebox plays. Without it an error is logged and the item does not register                                                                                                      |
| `jukebox.ticks`      | no       | int, 1 or more | the song never ends by itself | The length of the song in ticks. 1.12.2 ignores it, since a 1.12.2 jukebox never ends a song                                                                                                  |
| `jukebox.comparator` | no       | 0 to 15        | see below                     | The level a comparator reads from a jukebox holding the disc. Left out, 1.12.2 keeps the vanilla level and 1.20.1 and later give 1. A value outside 0 to 15 is logged and treated as left out |

A `bow` is a bow of your own. Every key is optional, and a bow with none of them is the vanilla bow.

```json
{
  "type": "bow",
  "durability": 2500,
  "repair": "mypack:tektite_gem_cluster",
  "damage": 1.35,
  "velocity": 1.5,
  "drawTime": 0.3,
  "inaccuracy": 0.5,
  "ammo": ["minecraft:arrow"]
}
```

| Key          | Required | Value                           | Default   | What it does                                                                                                                                 |
| ------------ | -------- | ------------------------------- | --------- | -------------------------------------------------------------------------------------------------------------------------------------------- |
| `durability` | no       | int, 0 or more                  | `384`     | Shots before it breaks. `0` never wears                                                                                                      |
| `repair`     | no       | item id, or `#` and an ore name | none      | What mends it in an anvil. An ore name such as `#gemRuby` takes any item with that ore dictionary name                                       |
| `damage`     | no       | float, 0 or more                | `1.0`     | Multiplies the arrow's base damage. Power adds on top, as in vanilla                                                                         |
| `velocity`   | no       | float, 0 or more                | `1.0`     | Multiplies the arrow's speed. A faster arrow also hits harder, as in vanilla                                                                 |
| `drawTime`   | no       | float, 0.05 or more             | `1.0`     | Scales the 20 ticks a full draw takes. `0.5` draws in 10 ticks. The pull animation follows it, so the model's `pull` values still run 0 to 1 |
| `inaccuracy` | no       | float, 0 or more                | `1.0`     | How far arrows stray. `0` flies straight                                                                                                     |
| `ammo`       | no       | list of item ids                | any arrow | Only these items load the bow. One that is not an arrow item fires a plain arrow, and is picked up as a plain arrow                          |

The bow keys on an item of another type are logged and ignored. The model is yours: give it the usual `pull` and `pulling` overrides, as the vanilla bow's model does.

A plain item with `locates` is a locator compass. A right-click searches for the nearest place of that name and points the item at it, and the holder is told where the needle settled. The name is a vanilla structure such as `Village`, a biome id such as `minecraft:river`, or a name registered with `locateAs`. The item stacks to 1, and `cooldown` sets how long it refuses another search.

`<namespace>/items/*.json`

```json
{
  "locates": "Village",
  "cooldown": 100,
  "variants": {
    "seeker": {
      "meta": 0,
      "maxSize": 1
    }
  }
}
```

The target is kept in the stack, so the item keeps pointing at it until the next right-click, and it spins in any other dimension. The needle is drawn by the item's own model, which takes the same `angle` override as the vanilla compass, one entry per frame:

`assets/mypack/models/item/seeker/seeker.json`

```json
{
  "parent": "item/generated",
  "textures": {
    "layer0": "mypack:items/seeker_16"
  },
  "overrides": [
    { "predicate": { "angle": 0.0 }, "model": "mypack:item/seeker_16" },
    { "predicate": { "angle": 0.03125 }, "model": "mypack:item/seeker_17" },
    { "predicate": { "angle": 0.0625 }, "model": "mypack:item/seeker_18" }
  ]
}
```

A plain item with `sleepingBag` is a sleeping bag. Right-click the top of a solid block at night and the holder lies down on the block above. It needs the same conditions as a bed: night, a dimension that allows sleeping, and no hostile creature within eight blocks. The night is skipped when every player is asleep, as with beds. Waking up does not change the spawn point, and the bag stays in the inventory. `cooldown` keeps it from being used again straight away.

### Item file keys

*items*

`<namespace>/items/*.json`

```json
{
  "runs": "mypack:ping",
  "cooldown": 100,
  "glint": true,
  "full3d": true,
  "rarity": "gold",
  "rarityWhen": [
    { "nbt": "{charged:1b}", "rarity": "epic" },
    { "damage": 2, "rarity": "dark_purple" }
  ]
}
```

```json
{
  "locates": "Village",
  "locatesEye": true,
  "locatesSound": "minecraft:entity.endereye.launch",
  "locatesRange": 2000,
  "variants": {
    "seeker": { "meta": 0, "maxSize": 1 }
  }
}
```

A `locates` name that starts with `#` is a tag, which this version has no structure tags for: the item is registered without `locates` and the log says so.

| Key                   | Required          | Value                                                        | Default                | What it does                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| --------------------- | ----------------- | ------------------------------------------------------------ | ---------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `variants`            | yes               | object of variant name to variant                            |                        | One entry per metadata value. The key names that value in the blockstate, the model path and the lang key. The registry name comes from the file's own path                                                                                                                                                                                                                                                                                                                                                                     |
| `type`                | no                | one of the types above                                       | `basic`                | Which type the item takes                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `creativeTab`         | no                | tab name                                                     | none                   | The tab it appears in                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `material`            | tool, armor       | material name                                                | none                   | Which of your materials it is made from                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `toolClass`           | tool              | `pickaxe`, `axe`, `shovel`, `sword`, `hoe`                   | none                   | Which tool it is. A `hoe` is a vanilla hoe made from the material: it tills as the game's hoe does, and `attackSpeed` does not apply to it                                                                                                                                                                                                                                                                                                                                                                                      |
| `durability`          | bow               | int, 0 or more                                               | `384`                  | Shots before a bow breaks. See [Item types](#item-types)                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `repair`              | bow               | item id or `#` ore name                                      | none                   | What mends a bow. See [Item types](#item-types)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `damage`              | bow               | float                                                        | `1.0`                  | Multiplies an arrow's damage. See [Item types](#item-types)                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `velocity`            | bow               | float                                                        | `1.0`                  | Multiplies an arrow's speed. See [Item types](#item-types)                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `drawTime`            | bow               | float                                                        | `1.0`                  | Scales the full draw time. See [Item types](#item-types)                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `inaccuracy`          | bow               | float                                                        | `1.0`                  | How far arrows stray. See [Item types](#item-types)                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `ammo`                | bow               | list of item ids                                             | any arrow              | What loads the bow. See [Item types](#item-types)                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `slot`                | armor             | `head`, `chest`, `legs`, `feet`                              | none                   | Where it is worn. `helmet`, `chestplate`, `leggings` and `boots` also work                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `eat`                 | food              | boolean                                                      | `false`                | `true`: uses the eating animation. `false`: it does not                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `alwaysEdible`        | food              | boolean                                                      | `false`                | `true`: can be eaten on a full hunger bar. `false`: only when hungry, as vanilla                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `useDuration`         | drink, potion     | int, ticks                                                   | `32`                   | For `drink` and `potion`: how long drinking it takes, in ticks (20 ticks = 1 second). Other types ignore it                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `attackReach`         | no                | float, blocks                                                | `3.0`                  | How far a blow with the item in the main hand reaches. It also holds for right-clicking creatures. See [Weapons](#weapons)                                                                                                                                                                                                                                                                                                                                                                                                      |
| `sweep`               | no                | object                                                       | none                   | Also hurts other creatures around a full-strength blow. See [Weapons](#weapons)                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `combo`               | no                | object                                                       | none                   | Blows struck within `window` ticks of each other step through `steps`. See [Weapons](#weapons)                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `fireSeconds`         | no                | int, 0 or more                                               | `0`                    | A landed blow sets the target on fire for this many seconds. See [Weapons](#weapons)                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `fireSkips`           | no                | list of entity ids or kinds                                  | none                   | Mobs a landed blow never sets on fire, such as the ones `finisher` already handles. See [Weapons](#weapons)                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `finisher`            | no                | object                                                       | none                   | A finishing blow against the listed mobs, dealt after the blow at the end of the tick. See [Weapons](#weapons)                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `chargeLeap`          | no                | object                                                       | none                   | Hold use and release to launch the player. See [Weapons](#weapons)                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `landingSlam`         | no                | object                                                       | none                   | Landing after enough air time hurts and affects everything nearby. See [Weapons](#weapons)                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `fallImmune`          | no                | boolean                                                      | `false`                | Armor only. `true` on a `feet` piece: whoever wears it takes no fall damage. Another slot or another type logs an error and the key is ignored                                                                                                                                                                                                                                                                                                                                                                                  |
| `explosionResistance` | no                | float, 0 to 1                                                | `0`                    | Armor only. The share of explosion damage taken off, `0.1` is ten percent. Summed over the worn pieces and capped at `1`. It comes off before armor points count                                                                                                                                                                                                                                                                                                                                                                |
| `knockbackResistance` | no                | float, 0 to 1                                                | `0`                    | Armor only. Knockback resistance added while the piece is worn in its own slot, `0.6` is sixty percent, and `1` is none at all. It adds to the generic knockback resistance of the wearer and is gone when the piece comes off                                                                                                                                                                                                                                                                                                  |
| `attractItems`        | no                | object                                                       | none                   | Pulls dropped items toward the holder every tick: on armor while it is worn, on any other item while it is in the main hand. See below                                                                                                                                                                                                                                                                                                                                                                                          |
| `heldSound`           | no                | sound name                                                   | none                   | A sound that loops for the player holding the item in either hand, such as the hum of a beam sword, and stops the moment it is swapped out or put away. Only the holder hears it, and it plays at full volume with no direction. The sound needs no `sounds.json` entry of its own beyond the one that names the file                                                                                                                                                                                                           |
| `onHit`               | no                | array of objects                                             | none                   | Each entry applies a potion effect and/or area damage when a blow lands. See [Weapons](#weapons)                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `unbreakable`         | no                | `true` or `false`                                            | `false`                | The item takes no wear and shows no damage bar                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `noBlockBreak`        | no                | `true` or `false`                                            | `false`                | A swing with the item in the main hand breaks no block, as a creative sword does                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `attackSpeed`         | no                | float                                                        | to suit the tool class | For `tool`, the attack speed attribute, the way a sword is `-2.4`                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `cooldown`            | no                | int, ticks                                                   | `0`                    | For `food`, `drink` and `potion`, how long the item refuses re-use after being consumed, and `runs` and `script` run once it is; for an item that `rolls`, how long between rolls; for an item that `runs`, how long before the next right-click, shown as the vanilla item cooldown sweep                                                                                                                                                                                                                                      |
| `container`           | food, drink       | item name                                                    | none                   | What is left behind, such as a bottle or a bowl, handed back when the last item of a stack is consumed                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `crop`                | seed              | block name                                                   | none                   | The crop it plants                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `soil`                | seed              | block name                                                   | `minecraft:farmland`   | What it can be planted on                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `portway`             | portway           | object                                                       | none                   | The settings of a travel item: the [portway keys](03-blocks-and-items-1.md#portways) that apply to a trip, plus `consume` and `bind`. See [Travel items](03-blocks-and-items-1.md#travel-items)                                                                                                                                                                                                                                                                                                                                 |
| `upgrade`             | container_upgrade | object                                                       | none                   | The settings of a container upgrade item: `paths`, `consume` and `unopenedLoot`. See [Upgrading a container](03-blocks-and-items-1.md#upgrading-a-container)                                                                                                                                                                                                                                                                                                                                                                    |
| `rocket`              | rocket            | `namespace:name`                                             | none                   | The entity variant it places                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `rolls`               | no                | `coin`, `d6`, `2d6+1`, a die or deck                         | none                   | For a plain item, a right-click rolls it as `/rdplserver game` would and tells the pack's default audience. See [Dice and decks](08-game-modes.md#dice-and-decks)                                                                                                                                                                                                                                                                                                                                                               |
| `rollStore`           | no                | objective name                                               | none                   | For an item that `rolls`, the scoreboard objective that takes the roll's total as the holder's score each time it is used. An objective that does not exist refuses the roll with a chat line                                                                                                                                                                                                                                                                                                                                   |
| `locates`             | no                | `Village`, `minecraft:river`                                 | none                   | For a plain item, a right-click finds the nearest place of that name and points the item at it, as a compass does. The name is a vanilla structure or biome, or one registered with `locateAs`. The item stacks to 1. See the locator compass paragraph above                                                                                                                                                                                                                                                                   |
| `locatesEye`          | no                | boolean                                                      | `false`                | `true`: for an item that `locates`, a right-click that finds the place also throws an ender eye from the holder toward it, flying as a vanilla eye of ender does                                                                                                                                                                                                                                                                                                                                                                |
| `locatesSound`        | no                | sound event id                                               | none                   | For an item that `locates`, a sound played to the holder on each right-click, such as `minecraft:entity.endereye.launch`                                                                                                                                                                                                                                                                                                                                                                                                        |
| `locatesRange`        | no                | int, blocks                                                  | `0`                    | For an item that `locates`, how far away the place may be, measured flat from the holder. A place farther off counts as not found. `0` sets no limit                                                                                                                                                                                                                                                                                                                                                                            |
| `passesTurn`          | no                | boolean                                                      | `false`                | `true`: for a plain item, a right-click passes the holder's turn as `/rdplserver game pass` does. `false`: it does not. See [Taking turns](08-game-modes.md#taking-turns)                                                                                                                                                                                                                                                                                                                                                       |
| `bauble`              | no                | `amulet`, `ring`, `belt`, `trinket`, `head`, `body`, `charm` | none                   | The Baubles slot the item can be worn in, for any type of item. Ignored when Baubles is not installed                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `wornEffects`         | no                | list of effects                                              | none                   | Potion effects held on the wearer while the item is in its Baubles slot or, for an armor item, worn in its armor slot, as `potion`, `amplifier`, `ambient` and `showParticles`                                                                                                                                                                                                                                                                                                                                                  |
| `wornAttributes`      | no                | list of attribute changes                                    | none                   | Attribute changes held on the wearer while the item is in its Baubles slot or, for an armor item, worn in its armor slot, as `attribute`, `amount` and `operation`                                                                                                                                                                                                                                                                                                                                                              |
| `sleepingBag`         | no                | boolean                                                      | `false`                | `true`: for a plain item, a right-click on top of a block lays the holder down to sleep, skipping the night as a bed does. It never sets the spawn point and is not used up. Works only where sleeping is allowed. Ignored with `locates`, `rolls` or `passesTurn`. `false`: a right-click does not lay the holder down                                                                                                                                                                                                         |
| `firework`            | no                | object                                                       | none                   | A right-click launches or bursts a firework, for any type of item. See [Fireworks](#fireworks)                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `runs`                | no                | function id                                                  | none                   | A right-click, in the air or on a block, runs the function as and at the holder, on the server. It works on plain items, and runs after the fixed use of `rolls`, `locates`, `passesTurn` or `sleepingBag` when the item has one; tool, armor and container items keep their own right-click. A food, drink or potion item runs it once the item is consumed, and a script that returns `"cancel"` skips the cooldown. A function no pack provides is logged and nothing runs. Without it a right-click does what it did before |
| `script`              | no                | text                                                         | none                   | A script to run on right-click, see [Scripting](09-control-1.md#scripting). It may be set together with `runs`. A script whose result is `"cancel"` skips the item's cooldown                                                                                                                                                                                                                                                                                                                                                   |
| `needs`               | no                | object                                                       | none                   | What a player must meet to use the item at all. A player who does not meet it cannot right-click or strike with the item, and is told they cannot use it yet. The keys are `advancement` and the standing keys of a gate's `unlock`: `team`, `notTeam`, `anyTeam`, `tag`, `objective` with `scoreAtLeast`, and `scoreOf`. See the example above                                                                                                                                                                                 |
| `scriptFile`          | no                | path                                                         | none                   | The same, as a path under `scripts/` ending in `.js`, see [Scripting](09-control-1.md#scripting)                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `requires`            | no                | list of mod ids or pack namespaces                           | none                   | The file is skipped unless all are present                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `weight`              | no                | number from 0 up                                             | none                   | Carried weight of one of this item (for a block, of its item), in the weights files' unit. Beats every weights file entry. See [Item weights](04-crafting-loot-and-trade.md#item-weights)                                                                                                                                                                                                                                                                                                                                       |
| `fireResistant`       | no                | boolean                                                      | `false`                | `true`: the dropped item does not burn in fire or lava                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `rarity`              | no                | `common`, `uncommon`, `rare`, `epic` or a chat color         | `common`               | Sets the item's rarity, which colors its name. A color such as `gold` or `dark_purple` works too. It beats every variant's own `rarity`. An unknown name logs an error and the item becomes `common`                                                                                                                                                                                                                                                                                                                            |
| `rarityWhen`          | no                | list of objects                                              | none                   | A rarity that depends on the stack. Each entry has a `rarity`, written as above, and `nbt` (SNBT the stack's data must contain), `damage` (the stack's metadata), or both. The first entry that matches wins, over `rarity`                                                                                                                                                                                                                                                                                                     |
| `glint`               | no                | boolean                                                      | unchanged              | `true`: the item always shows the enchantment glint. `false`: it never does, even when enchanted                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `enchantability`      | no                | int, 0 or more                                               | unchanged              | How good the enchantments a table gives the item are, on any kind of item. Gold is 22                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `full3d`              | no                | boolean                                                      | unchanged              | `true`: held like a tool or sword. `false`: held like a plain item                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `attributes`          | no                | object                                                       | none                   | Attribute modifiers added to the item's own, such as `{"generic.attackDamage": 4}`. The long form, `{"attackDamage": {"amount": 4, "operation": 0, "slot": "mainhand"}}`, also sets the `operation` (`0` to `2`) and the `slot`: `mainhand`, `offhand`, `feet`, `legs`, `chest` or `head`. With no slot, the item's natural slot is used: its armor slot for armor, offhand for a shield, mainhand otherwise. The modifiers add to the item's own, so an iron sword with `+4` attack damage shows `1 + 5 + 4 = 10`              |
| `repair`              | no                | `false`, or an item id, `ns:id:meta`, `#ore` or `*`          | none                   | `false` refuses anvil repair, though two of the same item still combine. A string is what repairs the item, at vanilla cost. `true` or an empty string logs an error and leaves repair alone. The item's own `repair` wins over any anvil rule file and works with the anvils switch off. On a `bow` a string stays the bow's own repair material, as before                                                                                                                                                                    |

`attractItems` takes `radius`, in blocks (`4.0`, 0.5 to 32), and `strength`, how hard each tick pushes an item toward you, in blocks per tick squared (`0.004`, 0.0001 to 0.2; gravity is 0.04). Items that cannot be picked up yet are left alone. Two pieces with `attractItems` each pull, so they add up. A key set to a value outside its range logs an error and uses the default.

### Fireworks

*items*

A `firework` object on any item, whatever its `type`, makes a right-click launch a rocket. The rocket is a vanilla one, so its flight, its vanilla burst and its damage work as usual, and the item's own particle bursts come on top.

```json
{
  "type": "basic",
  "cooldown": 20,
  "firework": {
    "mode": "launch",
    "on": "both",
    "flight": 2,
    "consume": true,
    "explosions": [
      { "shape": "large_ball", "colors": ["FFD060", "FFFFFF"], "fade": ["806040"], "trail": false, "twinkle": true }
    ],
    "dispense": true,
    "detonate": "mypack:popcorn_burst",
    "burst": [
      { "particle": "mypack:popcorn", "count": 60, "speed": 0.35, "pattern": "fountain", "sound": "minecraft:entity.firework.blast" },
      { "texture": "mypack:particle/popcorn", "count": 20, "pattern": "sphere" },
      { "particle": "mypack:kernel", "speed": 0.3, "delay": 4, "pattern": "points", "points": [[0, 1, 0], [0.7, 0.7, 0], [-0.7, 0.7, 0]] }
    ]
  }
}
```

```json
{
  "firework": {
    "mode": "launch",
    "explosions": [],
    "detonate": {
      "runs": "mypack:popcorn_burst",
      "scriptFile": "scripts/popcorn.js",
      "args": { "kernels": 12 },
      "include": ["scripts/lib/popcorn.js"]
    }
  }
}
```

| Key          | Required | Value                     | Default  | What it does                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| ------------ | -------- | ------------------------- | -------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `firework`   | no       | object                    | none     | A right-click with the item launches or bursts a firework                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `replaceUse` | no       | boolean                   | `false`  | `false`: an item with a right-click of its own (food, drink, a tool, `rolls`, `locates` and so on) keeps it, and the firework fires only while sneaking. An item with no use of its own fires on a plain click. `true`: a plain click always fires and the item's own use is lost                                                                                                                                                                                                       |
| `mode`       | no       | `launch` or `burst`       | `launch` | `launch`: a rocket rises for `flight` and bursts. `burst`: the rocket bursts at once at the target                                                                                                                                                                                                                                                                                                                                                                                      |
| `on`         | no       | `block`, `air` or `both`  | `block`  | `block`: right-click a block, and the rocket stands on the clicked face like a vanilla one. `air`: right-click in the air, and it starts 2 blocks along the look. `both`: either                                                                                                                                                                                                                                                                                                        |
| `flight`     | no       | int `0` to `3`            | `1`      | Flight time as in vanilla, where `1` is about a second                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `consume`    | no       | boolean                   | `true`   | `true`: one item is used per launch. Creative never uses one. `false`: no item is used up                                                                                                                                                                                                                                                                                                                                                                                               |
| `dispense`   | no       | boolean                   | `true`   | `true`: a dispenser fires the item as a rocket: `launch` from the side it faces, `burst` at the block in front. `false`: the dispenser drops the item as it does without `firework`                                                                                                                                                                                                                                                                                                     |
| `explosions` | no       | list                      | none     | The vanilla bursts, each with the keys below. An empty list means no vanilla burst and no vanilla damage                                                                                                                                                                                                                                                                                                                                                                                |
| `detonate`   | no       | function id or object     | none     | A function run at the rocket's position each time it detonates, on the server. The `firework_burst` script event fires at the same moment. A function no pack provides is logged and nothing runs. The object form takes `runs`, `script` or `scriptFile`, `args` and `include`, all optional, as in [Scripts in any definition](09-control-1.md#scripts-in-any-definition). The function runs first, then the script, with `pos` bound. A failing script is logged and changes nothing |
| `burst`      | no       | object or list of objects | none     | The item's own bursts: item particles thrown from the rocket's position when it detonates. A single object counts as a list of one                                                                                                                                                                                                                                                                                                                                                      |

**Keys of an `explosions` entry**

| Key                | Required | Value                                                    | Default                     | What it does                                                   |
| ------------------ | -------- | -------------------------------------------------------- | --------------------------- | -------------------------------------------------------------- |
| `shape`            | no       | `small_ball`, `large_ball`, `star`, `creeper` or `burst` | `small_ball`                | The vanilla shape of that burst                                |
| `colors`, `fade`   | no       | list of hex colors                                       | `colors` white, `fade` none | The colors and the colors it fades to, as vanilla dyes         |
| `trail`, `twinkle` | no       | boolean                                                  | `false`                     | `true`: vanilla's trail and flicker. `false`: neither is added |

**Keys of a `burst` entry**

| Key        | Required               | Value                                    | Default                                         | What it does                                                                                                                                                                                                                                                          |
| ---------- | ---------------------- | ---------------------------------------- | ----------------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `particle` | with no `texture`      | item name                                | none                                            | The item whose icon the particles show. Required unless `texture` is set, else the entry is left out with an error in the log                                                                                                                                         |
| `texture`  | no                     | texture path                             | none                                            | A particle drawn from a texture instead of an item: `mypack:particle/popcorn` is `assets/mypack/textures/particle/popcorn.png`. Needs RDPL on the client, a client without it sees no particle from this entry. With both `particle` and `texture`, `texture` is used |
| `count`    | no                     | int `1` to `200`                         | `40`                                            | How many particles                                                                                                                                                                                                                                                    |
| `speed`    | no                     | float                                    | `0.3`                                           | Particle speed, in blocks per tick                                                                                                                                                                                                                                    |
| `pattern`  | no                     | `sphere`, `ring`, `fountain` or `points` | `sphere`                                        | `sphere`: every direction. `ring`: a flat horizontal circle. `fountain`: an upward cone. `points`: the `points` list                                                                                                                                                  |
| `points`   | with `pattern: points` | list of `[x, y, z]`                      | none                                            | One particle per point, thrown along that direction scaled to `speed`. `count` is ignored. Without a usable point the entry is left out                                                                                                                               |
| `spread`   | no                     | float `0` to `1`                         | `0`                                             | Random jitter added to each direction                                                                                                                                                                                                                                 |
| `delay`    | no                     | int `0` to `40`                          | `0`                                             | Ticks after the detonation that this entry fires, from where the rocket burst                                                                                                                                                                                         |
| `sound`    | no                     | sound name                               | the blast when `explosions` is empty, else none | A sound the server plays at the detonation. The vanilla burst plays its own                                                                                                                                                                                           |

**Any shape is data.** A `points` pattern takes the directions you write, so a heart, a letter or a ring of kernels needs no code. Give it as many entries as the shape needs, and use `delay` to draw one after another.

```json
{
  "type": "basic",
  "firework": {
    "mode": "launch",
    "on": "block",
    "explosions": [],
    "burst": [
      { "particle": "mypack:kernel", "count": 30, "speed": 0.25, "pattern": "sphere" },
      {
        "particle": "mypack:corn_cob",
        "speed": 0.3,
        "delay": 10,
        "pattern": "points",
        "points": [[0, 0.6, 0], [0.35, 0.95, 0], [0.7, 0.85, 0], [0.85, 0.5, 0], [0.6, 0.05, 0], [0.3, -0.3, 0], [0, -0.6, 0], [-0.3, -0.3, 0], [-0.6, 0.05, 0], [-0.85, 0.5, 0], [-0.7, 0.85, 0], [-0.35, 0.95, 0]]
      }
    ]
  }
}
```

**Crafting a firework**

A pack can craft a rocket and a star as recipes of their own. The recipes are dynamic, so neither is in the recipe book or JEI. A crafted rocket launches with the flight and the vanilla bursts from its grid, not the `flight` and `explosions` of the item's `firework` object, and its own `burst` entries still come from that object. A crafted rocket with no star has no vanilla bursts, and the `explosions` are not added, as in vanilla.

```json
{
  "type": "resourcedatapackloader:firework_rocket",
  "result": { "item": "mypack:popcorn_rocket", "count": 3 },
  "paper": { "item": "minecraft:paper" },
  "powder": { "item": "minecraft:gunpowder" },
  "star": { "item": "mypack:popcorn_star" },
  "maxPowder": 3
}
```

```json
{
  "type": "resourcedatapackloader:firework_star",
  "result": { "item": "mypack:popcorn_star" },
  "powder": { "item": "minecraft:gunpowder" },
  "shapes": [
    { "ingredient": { "item": "mypack:kernel" }, "shape": "large_ball" },
    { "ingredient": { "item": "mypack:corn_cob" }, "shape": "star" }
  ],
  "flicker": { "item": "minecraft:glowstone_dust" },
  "trail": { "item": "minecraft:diamond" }
}
```

**Keys of a firework rocket recipe**

| Key         | Required | Value                                    | Default                          | What it does                                                                                                           |
| ----------- | -------- | ---------------------------------------- | -------------------------------- | ---------------------------------------------------------------------------------------------------------------------- |
| `type`      | yes      | `resourcedatapackloader:firework_rocket` | none                             | The recipe type                                                                                                        |
| `result`    | no       | item object with `item` and `count`      | `minecraft:fireworks`, count `3` | The crafted rocket                                                                                                     |
| `paper`     | no       | item object                              | `minecraft:paper`                | The one paper the grid takes                                                                                           |
| `powder`    | no       | item object                              | `minecraft:gunpowder`            | The flight: the number of powder in the grid, from `1` to `maxPowder`                                                  |
| `star`      | no       | item object                              | `minecraft:firework_charge`      | Each star in the grid adds its vanilla burst, from its `Explosion`. A star with none adds nothing. Any number of stars |
| `maxPowder` | no       | int `1` to `3`                           | `3`                              | The most powder the grid takes                                                                                         |

**Keys of a firework star recipe**

| Key                   | Required | Value                                                    | Default                                                                       | What it does                                                                                                                     |
| --------------------- | -------- | -------------------------------------------------------- | ----------------------------------------------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------- |
| `type`                | yes      | `resourcedatapackloader:firework_star`                   | none                                                                          | The recipe type                                                                                                                  |
| `result`              | no       | item object with `item` and `count`                      | `minecraft:firework_charge`, count `1`                                        | The crafted star                                                                                                                 |
| `powder`              | no       | item object                                              | `minecraft:gunpowder`                                                         | Exactly one in the grid makes a new star. With none, the grid fades one star of the result item: its dyes become the fade colors |
| `shapes`              | no       | list of objects with `ingredient` and `shape`            | fire charge `large_ball`, gold nugget `star`, head `creeper`, feather `burst` | The shapes. A listed `shapes` replaces the vanilla list. At most one shape item in the grid                                      |
| `shapes[].ingredient` | yes      | item object                                              | none                                                                          | The item that gives the shape                                                                                                    |
| `shapes[].shape`      | yes      | `small_ball`, `large_ball`, `star`, `creeper` or `burst` | none                                                                          | The vanilla shape it gives                                                                                                       |
| `flicker`             | no       | item object                                              | `minecraft:glowstone_dust`                                                    | Adds the vanilla flicker. At most one in the grid                                                                                |
| `trail`               | no       | item object                                              | `minecraft:diamond`                                                           | Adds the vanilla trail. At most one in the grid                                                                                  |

The dyes in the grid give the colors, as in vanilla. A pack star item shows the same colors and shape tooltip as a vanilla star. An ingredient that matches two keys, such as a powder that is also a star, matches the first key checked, so overlapping powder and star ingredients are not supported.

**The trigger is a right-click.** Throwing and hitting are not triggers, since no item key models them. `cooldown` is the ordinary item key and is applied after a launch. A rocket with `explosions` hurts nearby creatures exactly like a vanilla rocket, and with an empty list it does no damage. The elytra boost is not covered.

### Derived items

*items*

`<namespace>/items/*.json`

A derived item is a real item of its own that runs on another item's behavior. Name the base with `item`, the way an entity variant names its `entity`, and the file gets a copy of that item's class and fields under its own registry name. The base item is left unchanged. From there you change fields with `set`, make methods return fixed values with `returns`, and list the item in a mod's collection with `addTo`. A block item as the base is logged and left out: copy its block with a derived block, see below. The item takes its model from `assets/<ns>/models/item/<name>.json` like any other item.

```json
{
  "item": "minecraft:iron_pickaxe",
  "name": "Tempered Pickaxe",
  "set": {
    "maxDamage": 2000,
    "efficiency": 9.0,
    "toolMaterial": { "set": { "enchantability": 30 } }
  },
  "returns": {
    "hasEffect": true,
    "getRarity": "EPIC"
  }
}
```

| Key           | Required | Value                                | Default | What it does                                                                                                             |
| ------------- | -------- | ------------------------------------ | ------- | ------------------------------------------------------------------------------------------------------------------------ |
| `item`        | yes      | `<mod>:<item>`                       |         | The item to copy. It must be registered when the derived item loads, so use `requires` for a mod that provides it        |
| `set`         | no       | object of dotted field path to value | none    | Writes fields of the copy. See `set` below                                                                               |
| `returns`     | no       | object of method name to constant    | none    | Makes methods of the copy return a constant. See `returns` below                                                         |
| `calls`       | no       | object of method name to script      | none    | Runs a script when a method is called. See `calls` below                                                                 |
| `addTo`       | no       | `<fully.qualified.Class>.<member>`   | none    | Adds the new item to a static collection of another class. See `addTo` below                                             |
| `name`        | no       | text                                 | none    | The display name, as on entity variants. A `returns` entry for `getItemStackDisplayName` wins over it, and the log warns |
| `creativeTab` | no       | tab name                             | none    | The tab it appears in                                                                                                    |
| `requires`    | no       | array of mod ids                     | none    | Leaves the item out when a listed mod is not loaded                                                                      |
| `inherits`    | no       | the parent item file                 | none    | Takes the parent's keys. A child `set` replaces the parent's whole, it is not merged                                     |

These keys keep their usual meaning on a derived item: `bauble`, `wornEffects`, `wornAttributes`, `attackReach`, `sweep`, `combo`, `fireSeconds`, `fireSkips`, `onHit`, `unbreakable`, `noBlockBreak`, `finisher`, `landingSlam`, `cooldown`, `firework`, `runs`, `script`, `scriptFile` and `needs`. A derived item with `cooldown`, `firework`, `runs`, `script`, `scriptFile` or `needs` runs them on a right-click, in the air or on a block, after the base item's own use, and a script that returns `"cancel"` skips the cooldown.

These keys do nothing on a derived item, since they belong to an RDPL item class that the copy does not have. Each one that is present is logged once and ignored: `type`, `variants`, `rolls`, `rollStore`, `locates`, `sleepingBag`, `container`, `containerItem`, `upgrade`, `portway`, `eat`, `alwaysEdible`, `useDuration`, `material`, `toolClass`, `slot`, `crop`, `soil`, `potionTypes`, `attackSpeed`, `rocket` and `passesTurn`. Their effect, where there is one, is already in the base item, or you write it with `set` and `returns`.

#### Naming fields and methods

Fields and methods are written with the readable vanilla names, not the obfuscated ones: `maxDamage`, `efficiency`, `getRarity`. The name is looked up on the base item's class first, then on each superclass above it, and the first match is used.

A method that exists with several parameter lists must be named with its parameter types in parentheses, using the simple class names and no spaces: `getItemStackDisplayName(ItemStack)`, or `name(type,type)` for two parameters. A plain name is enough when only one method has it. If the name is ambiguous, the log lists the choices. A name that matches nothing is logged and that entry is skipped.

#### `set`

`set` is an object of dotted field paths to values. `"maxDamage": 2000` writes the field `maxDamage` on the copy. `"toolMaterial.enchantability": 30` walks into the object held by `toolMaterial` and writes there. Static fields are never written, because every item would share the change.

| JSON value           | Field type                                         | Notes                                                                                 |
| -------------------- | -------------------------------------------------- | ------------------------------------------------------------------------------------- |
| number               | `int`, `long`, `short`, `byte`, `float`, `double`  | Whole numbers only for the integer types, and the value must fit the type             |
| `true`, `false`      | `boolean`                                          |                                                                                       |
| string               | `String`, `char`                                   | A `char` takes a string of one character                                              |
| string               | an enum                                            | A constant name, upper or lower case                                                  |
| string               | `ResourceLocation`                                 | `mod:name`                                                                            |
| string               | `ItemStack`                                        | A stack written the way pack files write stacks elsewhere. It must not come out empty |
| string               | a registry entry such as `Item`, `Block`, `Potion` | The registry name. It must be registered                                              |
| array                | an array, or a `List`, `Set` or `Collection`       | Each element follows this table. A collection field is replaced whole, never added to |
| object               | any other object                                   | A nested object, see below                                                            |
| string `<ns>:<item>` | any other object                                   | Reuses the object that derived item built at the same path, see below                 |

**Nested objects.** A JSON object under `set` has the same three keys as the file: `set`, `returns` and `addTo`. It changes a copy of the object the field holds, so the base item and everything else that shares that object keep the original. This is copy on write: only the objects along a path you write are copied, and every other field keeps pointing at the same object as the base.

A tool material or an armor material is copied as a new enum constant, with the repair item kept. Any other enum as a nested object is refused, as is an object from a `java.` package. Arrays and collections are not walked into: a path cannot go through one, and a collection field is replaced whole from a JSON array.

A string `"<ns>:<item>"` in the place of an object reuses the object of that derived item at the same path. Two derived items can share one material that way, and the one named is built first.

**What the constructors already copied.** `ItemTool`, `ItemSword` and `ItemArmor` read their material once in the constructor and keep the numbers in their own fields. Changing the nested material does not change those. Set them on the item: `maxDamage`, `efficiency`, `attackDamage`, `damageReduceAmount`, `toughness`, and the harvest level inside `toolClasses`. A nested material changes only what is read from it later: the enchantability, the repair item and the tool material name.

#### `returns`

`returns` is an object of method name to the constant the method now returns. The copy overrides the method and hands back that value. Numbers, booleans and strings are written directly. An enum takes its constant name, an item stack or a registry entry takes its name as a string, and they are looked up after every item has registered, so they can name an item that loads later. A name that is still not registered at the end is logged and the base behavior stays.

A method is refused, and the entry left out, when it is static, final, private, package-private outside the base's package, or has no return value. A constant of the wrong type is refused too. A nested object under `returns` works for methods without arguments only: it is a copy of what the method returns, patched like a nested `set` object, and the copy is what the method hands back.

#### `calls`

`calls` runs a script when the game calls a method, instead of returning a constant. The keys name methods the way `returns` does, with the parameter types when the name is overloaded. Each value is a script written like any other RDPL script: `script` for inline code or `scriptFile` for a file under `scripts/`.

```json
{
  "item": "minecraft:iron_pickaxe",
  "name": "Script Pick",
  "calls": {
    "onItemRightClick": { "scriptFile": "scripts/items/pick_use.js" },
    "getDestroySpeed(ItemStack,IBlockState)": { "script": "args[0].getCount() > 0 ? 12.5 : 1" }
  }
}
```

| Name   | What the script gets                                                                                                                         |
| ------ | -------------------------------------------------------------------------------------------------------------------------------------------- |
| `self` | The item itself                                                                                                                              |
| `args` | A JavaScript array of the method's arguments, in order                                                                                       |
| `rdpl` | The script API. Its world is the world among the arguments if there is one, otherwise the overworld, and its player is the player among them |

The value the script ends with becomes the method's result, converted to the return type: a number for a number type, `true` or `false` for a boolean, an object of the right class, or a string for an item stack, an enum or a registry entry, the way `returns` reads them. A script that ends with no value (`undefined`), fails, or returns a value of the wrong type leaves the base method to run, and the log says so once per method. A method with no return value is allowed here: the script runs in its place, and the base method runs only if the script fails.

The script runs on the logical server only. Where a method is called on a client, the base method runs. A method is refused, and the entry left out, when it is static, final, private, or package-private outside the base's package. When one method is named in both `returns` and `calls`, `calls` wins and the log says so.

#### `addTo`

`addTo` is `<fully.qualified.Class>.<member>`. The member is a static `Collection` field, or a static getter without arguments written with the empty parentheses, such as `com.example.Registry.items()`. Once everything has registered, the new item is added to that collection if it is not already in it, and only when the collection's element type accepts the item. Use it for a mod that keeps its own list of items, so the copy is treated like the original.

#### What a copy does not get

A copy is a separate object with the base's fields copied, so the following do not carry over:

- Identity checks such as `== ModItems.X`, and `getClass` comparisons. Code that tests for the base item does not recognize the copy.
- Registrations keyed by the base item: its model, its color handler, its ore dictionary entries, its JEI subtypes and its recipes. Give the copy its own.
- Constructor side effects, such as a registration the base's constructor made.
- Fields that are not named in `set`. Mutable ones stay shared with the base, so a list or map in one is the same list or map in the other.

A base with subtypes keeps them, with one model at metadata 0. Set `"hasSubtypes": false` in `set` if the copy is a single item.

#### Order and requires

A derived item whose base is another derived item, or that reuses another one's object, is built after it. If derived items depend on each other in a loop, all of them are logged and left out. A derived item whose `requires` is not met is skipped, so a base from another mod needs the same `requires`. An item name that is already registered is skipped.

Three things leave the whole item out: the base is missing, the base is a block item (use a derived block for that), or the base class is final. A class that was loaded by a class loader that cannot see RDPL is left out too.

#### Example: a mod item that keeps its stats in fields

Some mods keep an item's numbers in plain fields, or in a material the item holds. A derived item copies the item with those fields, so a variant needs no code. Copy the item and `set` the fields you want. The names below are an example: `othermod`, `power_blade` and the field names stand in for a real mod's.

`data/mypack/items/power_blade_plus.json`

```json
{
  "item": "othermod:power_blade",
  "requires": ["othermod"],
  "name": "Power Blade+",
  "set": {
    "maxDamage": 3000,
    "attackDamage": 9.0,
    "toolMaterial": "DIAMOND",
    "repairStack": "othermod:steel_ingot:0"
  }
}
```

| Entry          | What it changes                                                               |
| -------------- | ----------------------------------------------------------------------------- |
| `maxDamage`    | A whole number field                                                          |
| `attackDamage` | A decimal field                                                               |
| `toolMaterial` | A field that holds a tool material. An enum, so the string is a constant name |
| `repairStack`  | An `ItemStack` field, written as `mod:item` or `mod:item:meta`                |

The base item keeps its own numbers. Put the copy's icon in `assets/mypack/textures/items/power_blade_plus.png` and its model in `assets/mypack/models/item/power_blade_plus.json`. A copy gets none of the base's recipes or ore dictionary entries, so give it its own.

#### Derived blocks

`<namespace>/blocks/*.json`

A derived block is a real block of its own that runs on another block's behavior. It works like a derived item, with `block` in place of `item`: the file gets a copy of the base block's class and fields under its own registry name, and the base block is left unchanged. A file in `blocks/` with a `block` key is read as a derived block. The block draws with the base block's blockstate and models, and the item of a derived block is a copy of the base's block item under the same registry name and shows the base item's model. A base with no item gives a derived block with no item.

```json
{
  "block": "minecraft:stone",
  "name": "Hard Stone",
  "set": { "blockHardness": 12.0, "blockResistance": 60.0, "lightValue": 4 }
}
```

| Key           | Required | Value                                | Default | What it does                                                                                                        |
| ------------- | -------- | ------------------------------------ | ------- | ------------------------------------------------------------------------------------------------------------------- |
| `block`       | yes      | `<mod>:<block>`                      |         | The block to copy. It must be registered when the derived block loads, so use `requires` for a mod that provides it |
| `set`         | no       | object of dotted field path to value | none    | Writes fields of the copy, written like `set` on a derived item                                                     |
| `returns`     | no       | object of method name to constant    | none    | Makes methods of the copy return a constant, written like `returns` on a derived item                               |
| `calls`       | no       | object of method name to script      | none    | Runs a script when the game calls a method of the copy, written like `calls` on a derived item                      |
| `addTo`       | no       | `<fully.qualified.Class>.<member>`   | none    | Adds the new block to a static collection of another class, written like `addTo` on a derived item                  |
| `name`        | no       | text                                 | none    | The display name. A `returns` entry for `getLocalizedName()` wins over it                                           |
| `creativeTab` | no       | tab name                             | none    | The tab it appears in                                                                                               |
| `requires`    | no       | array of mod ids                     | none    | Leaves the block out when a listed mod is not loaded                                                                |
| `inherits`    | no       | the parent block file                | none    | Takes the parent's keys. A child `set` replaces the parent's whole, it is not merged                                |

Field and method names, nested objects and the rules for what a copy does not get are the ones of a derived item above. A block name that is already registered is skipped. A derived block needs no model files of its own, and a recipe or ore dictionary entry of the base is not copied.

A copy of a pack `container` or detector block behaves like its base, but container links are not carried over: they stay with the base. A detector copy fires the base's detector name. The log warns about both.

`calls` on a derived block names methods of the block class by their runtime names, with the parameter types when the name is overloaded, and each value is a script, exactly as on a derived item. The block below answers a right click and sets its own hardness from a script.

```json
{
  "block": "minecraft:stone",
  "name": "Script Stone",
  "calls": {
    "onBlockActivated": { "script": "rdpl.actionbar('Clicked'); true" },
    "getBlockHardness(IBlockState,World,BlockPos)": { "script": "4.5" }
  }
}
```

| Name   | What the script gets                                                                                                                                                                           |
| ------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `self` | The derived block                                                                                                                                                                              |
| `args` | A JavaScript array of the method's arguments, in order                                                                                                                                         |
| `rdpl` | The script API. Its world is the world among the arguments (a `World`, or an `IBlockAccess` that is a world) if there is one, otherwise the overworld, and its player is the player among them |

The result is converted to the method's return type, and a script that returns `undefined`, fails or returns the wrong type leaves the base method to run, as on a derived item. The script runs on the logical server only; a call made on a client runs the base method.

#### Log messages

`{}` stands for a name or value the log fills in. For a derived block the rows that say `Derived item {}` read `Derived block {}` instead.

| Message                                                                                                                   | What it means                                                                            |
| ------------------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------------------------------------------- |
| `Derived item {} names no item to copy, ignoring it`                                                                      | `item` is missing or not an item name                                                    |
| `The {} of derived item {} is not an object, so it is treated as empty`                                                   | `set` or `returns` is not an object                                                      |
| `The derived item {} sets {}, which needs an RDPL item class, so the key is ignored`                                      | A key from the list above is on a derived item                                           |
| `An item named {} is already registered, skipping the pack definition`                                                    | The registry name is taken                                                               |
| `Derived item {} is based on {}, which nothing registers, leaving it out`                                                 | The base item does not exist, add `requires` for its mod                                 |
| `Derived item {} is based on {}, a block item; make a derived block from its block instead, leaving it out`               | The base is a block item                                                                 |
| `Derived item {} is based on {}, a final class, so it cannot be copied`                                                   | The base class is final                                                                  |
| `Derived item {} is based on {}, which is loaded by a class loader that cannot see RDPL, so it cannot be copied`          | The base class comes from a loader RDPL cannot reach                                     |
| `Could not make a class for derived item {}`                                                                              | The copy's class failed to define, the stack trace follows                               |
| `Derived item {} could not be made, leaving it out`                                                                       | Another error stopped the item, the stack trace follows                                  |
| `Derived items depend on each other in a loop, {}{}, leaving them out`                                                    | A loop through bases or reused objects, every item in it is left out                     |
| `Derived item {} gives both a name and returns for {}, the returns wins`                                                  | `name` and a `getItemStackDisplayName` entry in `returns` are both set                   |
| `{} has no field named {}`                                                                                                | A path in `set` names no field                                                           |
| `{} has no method named {}`                                                                                               | A name in `returns` or `calls` matches no method                                         |
| `{} has several methods named {} ({}), name one with its parameter types`                                                 | An overloaded method needs `name(type,type)`                                             |
| `Derived item {} returns a constant for {} twice, leaving the second out`                                                 | Two `returns` keys name the same method                                                  |
| `Derived item {} returns a constant for {}, which {}, leaving it out`                                                     | The method is refused: it is static, final, private, package-private, or returns nothing |
| `Derived item {} returns {} for {}, which is {}, leaving it out`                                                          | The constant is the wrong type for the method                                            |
| `Derived item {} returns {}, which is not registered, the base behavior stays`                                            | A stack or registry entry in `returns` names something that never registered             |
| `Derived item {} returns an object for {}, which takes arguments, and only methods without arguments can, leaving it out` | A nested object on a method with parameters                                              |
| `Derived item {} returns an object for {}, which has no object to copy, leaving it out`                                   | There is no source object to copy from                                                   |
| `Derived item {} calls a script for {}, which {}, leaving it out`                                                         | The method is refused: it is static, final, private or package-private                   |
| `Derived item {} calls {} without a valid script or scriptFile, leaving it out`                                           | The `calls` value is not an object with one `script` or `scriptFile`                     |
| `Derived item {} gives {} in both returns and calls, the calls wins`                                                      | One method is named in both keys, and only the script runs                               |
| `Derived item {} calls a script for {} twice, leaving the second out`                                                     | Two `calls` keys name the same method                                                    |
| `Derived item {} calls a script for {}, but its script failed, so the base behavior runs`                                 | The script did not compile or threw an error, logged once per method                     |
| `Derived item {} calls a script for {}, but its script returned {}, which is not a {}, so the base behavior runs`         | The value cannot be turned into the method's return type, logged once per method         |
| `Derived item {} returns an object for {}, which returns nothing to copy, leaving it out`                                 | The method returned null on the base                                                     |
| `Derived item {} could not read {} to copy it, leaving it out: {}`                                                        | Calling the method on the base failed                                                    |
| `Derived item {} could not set {}, leaving it out: {}`                                                                    | Writing a field failed, the cause follows                                                |
| `Derived item {} sets below {}, which holds nothing, leaving it out`                                                      | A path goes through a field that is null                                                 |
| `Derived item {} sets {}, but static fields are shared by every item, not written, leaving it out`                        | The path ends on a static field                                                          |
| `Derived item {} sets {} to an object, but it holds nothing to copy, leaving it out`                                      | A nested object on a field that is null                                                  |
| `{} sets {} to {}, which is {}, leaving it out`                                                                           | The value does not fit the field's type, see the value table                             |
| `Derived item {} sets {} to the object of {}, which is no derived item that built a {} there, leaving it out`             | A reused object does not exist at that path                                              |
| `Derived item {} reaches {} through an array or collection, but paths do not go through arrays, leaving it out`           | A path or nested object goes into an array or collection                                 |
| `Derived item {} changes {}, a {}, which cannot be copied, leaving it out`                                                | An enum other than a material, or a `java.` object, as a nested object                   |
| `Derived item {} has an unknown key {} under {}, ignoring it`                                                             | A nested object has a key other than `set`, `returns` and `addTo`                        |
| `The {} of {} in derived item {} is not an object, so it is treated as empty`                                             | A nested `set` or `returns` is not an object                                             |
| `Could not make a material named {} for derived item {}`                                                                  | The tool or armor material copy failed                                                   |
| `Derived item {} adds itself to {}, which is not written <Class>.<member>, leaving it out`                                | `addTo` has no class and member                                                          |
| `Derived item {} adds itself to {}, which is no static field or static getter without arguments, leaving it out`          | The member was not found                                                                 |
| `Derived item {} adds itself to {}, which holds no collection, leaving it out`                                            | The member is not a collection                                                           |
| `Derived item {} adds itself to {}, which holds {}, not {}, leaving it out`                                               | The collection's element type does not accept the item                                   |
| `Derived item {} could not be added to {}: {}`                                                                            | `addTo` failed, for example the class does not exist                                     |
| `Registered {} derived item(s) from packs`                                                                                | The summary line, with the count of items made                                           |
| `Derived block {} is based on {}, which nothing registers, leaving it out`                                                | The base block does not exist, add `requires` for its mod                                |
| `A block named {} is already registered, skipping the pack definition`                                                    | The block's registry name is taken                                                       |
| `An item named {} is already registered, the derived block keeps no item of its own`                                      | A derived block's registry name is taken by an item                                      |
| `Derived block {} has no item, because its base {} has no block item, leaving it out`                                     | The base block has no item, so the derived block gets none                               |
| `Registered {} derived block(s) from packs`                                                                               | The summary line, with the count of blocks made                                          |

### Item variant keys

*items*

| Key          | Required    | Value                                | Default  | What it does                                                                                                                                                                                             |
| ------------ | ----------- | ------------------------------------ | -------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `meta`       | yes         | 0 to 15                              |          | The metadata value this variant claims                                                                                                                                                                   |
| `maxSize`    | no          | 1 to 64                              | `64`     | Stack size                                                                                                                                                                                               |
| `rarity`     | no          | `common`, `uncommon`, `rare`, `epic` | `common` | Name color in the tooltip                                                                                                                                                                                |
| `healAmount` | food, drink | int, half drumsticks                 | `0`      | Hunger restored                                                                                                                                                                                          |
| `saturation` | food, drink | float                                | `0.0`    | Saturation restored                                                                                                                                                                                      |
| `oreDict`    | no          | list of ore dictionary names         | none     | Ore dictionary names this variant is registered under                                                                                                                                                    |
| `potion`     | food, drink | `potion,duration,amplifier`          | none     | An effect applied when the variant is eaten or drunk. A fourth part, `true`, makes it ambient. A beneficial effect is named in the tooltip                                                               |
| `potions`    | food, drink | list of objects                      | none     | Several effects applied when the variant is eaten or drunk, each with `potion` (an effect name), `duration` (ticks, `200`), `amplifier` (`0`) and `chance` (percent, `100`; each entry rolls on its own) |

### Weapons

*items*

An item can reach farther than the game's `3.0` blocks, hurt the creatures around its target, or step through a chain of blows. The keys go in the item file, beside `attackSpeed`. The example leaves out the other keys.

```json
{
  "attackReach": 8.0,
  "sweep": { "shape": "arc", "reach": 4.0, "angle": 90.0, "damage": 0.5 },
  "combo": {
    "window": 40,
    "steps": [
      { "damage": 1.0 },
      { "damage": 1.5 },
      { "damage": 3.0, "sweep": { "shape": "circle", "reach": 3.0 } },
      { "damage": 2.0, "sweep": { "shape": "line", "reach": 6.0, "width": 1.5 } }
    ]
  }
}
```

`attackReach` is how far a blow with the item in the main hand reaches, in blocks, above `0` and at most `64`. It also holds for right-clicking creatures. Creative mode keeps its extra reach on top, and a block is still reached only as far as the game allows.

`sweep` hurts the other creatures around the target when a blow lands at full strength, which means above 90% of the attack cooldown. It takes these keys:

| Key      | Required | Value                          | Default | What it does                                            |
| -------- | -------- | ------------------------------ | ------- | ------------------------------------------------------- |
| `shape`  | no       | `box`, `arc`, `line`, `circle` | `box`   | The shape that picks the creatures. See below           |
| `reach`  | no       | float, 0.1 to 64               | `3.0`   | How far the shape reaches, in blocks                    |
| `angle`  | no       | float, 1 to 360                | `90.0`  | For `arc`, how wide the fan is, in degrees              |
| `width`  | no       | float, 0.1 to 64               | `1.0`   | For `line`, how wide the line is, in blocks             |
| `damage` | no       | float, 0 to 10                 | `0.5`   | The share of the blow's damage that each creature takes |

- `box` is the game's own sweep: creatures beside the target, within the item's `attackReach` of the player (`3.0` without one). The other keys are ignored.
- `arc` is a fan in front of the player, `angle` degrees wide and `reach` blocks long, for creatures at about the player's height.
- `line` is a strip `width` blocks wide along the player's line of sight, `reach` blocks long.
- `circle` is every creature within `reach` blocks of the player, at about the player's height, in front or behind.

`combo` makes blows struck within `window` ticks of each other step through `steps`, one step per blow, and start over after the last one:

| Key      | Required | Value                  | Default | What it does                                                   |
| -------- | -------- | ---------------------- | ------- | -------------------------------------------------------------- |
| `window` | no       | int, ticks, at least 1 | `30`    | The longest gap between two blows that still counts as a chain |
| `steps`  | yes      | list of steps          |         | One step per blow. At least one                                |

Each step takes these keys:

| Key      | Required | Value           | Default            | What it does                                                           |
| -------- | -------- | --------------- | ------------------ | ---------------------------------------------------------------------- |
| `damage` | no       | float, 0 to 100 | `1.0`              | Multiplies the blow's damage before armor                              |
| `sweep`  | no       | object          | the item's `sweep` | Replaces the item's `sweep` for this blow, with the same keys as above |

Only a blow at full strength moves a combo on or sweeps. A weaker blow resets the combo and gets neither the step's damage nor a sweep. Progress is kept per player in memory and is never saved. Logging out, switching to another item, or letting `window` run out resets it. A sweep never hurts the player, the target, allies, spectators or marker armor stands, and each creature takes `damage` times the blow after the step's multiplier. A blow whose base damage is not above the target's last damage is dropped by the hurt resistance before the step's multiplier applies, so a step cannot raise it; this matters only at an attack speed of 2 or more.

`fireSeconds` sets the target on fire for that many seconds on every blow of the item that lands, in whole seconds, `0` or more. `fireSkips` lists the mobs it never sets alight, by id or kind (`"fireSkips": ["#skeleton"]` with a finisher on skeletons), written as `finisher.targets`; without `fireSeconds` it does nothing and the log says so.

```json
{
  "onHit": [
    { "potion": "minecraft:slowness", "duration": 160, "amplifier": 0, "chance": 1.0, "radius": 1.5, "extraDamage": 4.0, "swept": true, "particles": "snowball", "sound": "block.glass.break" }
  ]
}
```

`onHit` lists effects that are rolled on every landed blow. Each entry rolls its own `chance` once per blow. The potion goes to the target; with a `radius` above 0 it also goes to every creature within that many blocks of the target, never the player, teammates, spectators or marker armor stands. `extraDamage` is added to the blow on the target and dealt separately to each of those creatures, so the target is never hit twice. Area damage does not trigger the item again. `swept` also gives the potion to every creature a `sweep` hurt.

| Key           | Required | Values                | Default | Meaning                                                                                                        |
| ------------- | -------- | --------------------- | ------- | -------------------------------------------------------------------------------------------------------------- |
| `potion`      | no       | potion id             | none    | The effect to apply. Leave it out for damage only; an entry with neither `potion` nor `extraDamage` is skipped |
| `duration`    | no       | int, ticks, 1 or more | `100`   | How long the effect lasts                                                                                      |
| `amplifier`   | no       | int, 0 or more        | `0`     | The effect level minus one                                                                                     |
| `chance`      | no       | float, 0 to 1         | `1.0`   | Chance per landed blow                                                                                         |
| `radius`      | no       | float, 0 to 16        | `0`     | `0` means the target only                                                                                      |
| `extraDamage` | no       | float, 0 to 100       | `0`     | Added to the blow, and dealt to each creature in the radius                                                    |
| `swept`       | no       | `true` or `false`     | `false` | Also applies the potion to the creatures a `sweep` hurt                                                        |
| `particles`   | no       | particle name         | none    | Particles on each affected creature, seen by every client                                                      |
| `sound`       | no       | sound id              | none    | Played once at the target                                                                                      |

`unbreakable` removes the item's durability, so it never wears and shows no bar. `noBlockBreak` stops a block from breaking while the item is held in the main hand, in survival and creative. Both work on RDPL items and derived items.

`finisher` adds a finishing blow after the game's own blow lands. The game's blow stays whole: its knockback, sweep and durability wear, and the kill still credits the player, so experience and player-kill drops come as usual. At the end of the server tick each target that is still alive has its hurt cooldown cleared, takes the finisher's health and damage, and is pushed. A target that died, unloaded or was removed by then is skipped.

```json
{
  "finisher": {
    "targets": ["minecraft:skeleton", "minecraft:stray", "minecraft:wither_skeleton"],
    "health": 1.0,
    "damage": 150.0,
    "damageType": "fireworks",
    "push": { "horizontal": 2.0, "vertical": 4.0 }
  }
}
```

| Key          | Required | Value                                    | Default   | What it does                                                                                                                                               |
| ------------ | -------- | ---------------------------------------- | --------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `targets`    | yes      | list of entity ids                       |           | The mobs that get the finishing blow. List each skeleton by id; the kinds `#monster`, `#creature`, `#ambient`, `#water_creature` and `#skeleton` also work |
| `health`     | no       | float above 0                            | none      | Sets the target's health to this value first                                                                                                               |
| `damage`     | no       | float above 0                            | none      | Then deals this fixed damage with no attacker                                                                                                              |
| `damageType` | no       | damage source name                       | `generic` | The source of that damage: `lava`, `in_fire`, `on_fire`, `drown`, `magic`, `wither`, `hot_floor`, `generic`, `fireworks`, or any other name                |
| `push`       | no       | `{ "horizontal": 0.0, "vertical": 0.0 }` | `0`, `0`  | A random sideways impulse up to `horizontal` either way and an upward impulse up to `vertical`, each from 0 to 64                                          |

```json
{
  "chargeLeap": { "minTicks": 10, "maxTicks": 40, "upward": 1.25, "forward": 1.0, "cooldown": 40, "onGround": true },
  "landingSlam": { "radius": 6, "damage": 32, "minAirTicks": 5, "fullAirTicks": 35, "potion": "mypack:astral_erosion", "duration": 160, "amplifier": 0, "knockback": 3.0, "lift": 0.5, "particles": "explosion_large", "sound": "entity.generic.explode" }
}
```

`chargeLeap` works on `tool` items. Holding use charges, and releasing launches the player along the way they face, scaled by how long they held (up to `maxTicks`); releasing before `minTicks` does nothing. Charging slows walking, as drawing a bow does. `landingSlam` works on any item with weapon keys: while the item is held in the main hand, the time spent airborne is counted, and on landing after at least `minAirTicks` every creature within `radius` blocks, except the player, teammates, spectators and marker armor stands, is hurt for `damage` times the air time over `fullAirTicks` (at most 1), gets the potion, is pushed away and lifted. A plain jump is about 12 ticks of air, so keep `minAirTicks` above that unless every jump should slam. The two keys are independent.

| Key                        | Required | Values               | Default | Meaning                                                                           |
| -------------------------- | -------- | -------------------- | ------- | --------------------------------------------------------------------------------- |
| `chargeLeap.minTicks`      | no       | int, 0 or more       | `10`    | Ticks of holding before a release launches                                        |
| `chargeLeap.maxTicks`      | no       | int, 1 or more       | `40`    | Ticks of holding for the full launch; below `minTicks` it is raised to `minTicks` |
| `chargeLeap.upward`        | no       | float, 0 to 8        | `1.25`  | Upward speed at full charge                                                       |
| `chargeLeap.forward`       | no       | float, 0 to 8        | `1.0`   | Forward speed at full charge                                                      |
| `chargeLeap.cooldown`      | no       | int ticks, 0 or more | `0`     | Cooldown on the item after a launch                                               |
| `chargeLeap.onGround`      | no       | `true` or `false`    | `true`  | The charge starts and launches only while standing on the ground                  |
| `landingSlam.radius`       | no       | float, 0.5 to 32     | `6`     | Blocks around the player                                                          |
| `landingSlam.damage`       | no       | float, 0 to 1000     | `0`     | Damage at full air time                                                           |
| `landingSlam.minAirTicks`  | no       | int, 1 or more       | `5`     | Air time needed for a slam                                                        |
| `landingSlam.fullAirTicks` | no       | int, 1 or more       | `35`    | Air time for full damage; below `minAirTicks` it is raised to it                  |
| `landingSlam.potion`       | no       | potion id            | none    | Effect given to each creature hit                                                 |
| `landingSlam.duration`     | no       | int ticks, 1 or more | `100`   | Length of the effect                                                              |
| `landingSlam.amplifier`    | no       | int, 0 or more       | `0`     | The effect level minus one                                                        |
| `landingSlam.knockback`    | no       | float, 0 to 16       | `0`     | Push away from the player; knockback resistance reduces it                        |
| `landingSlam.lift`         | no       | float, 0 to 4        | `0`     | Upward push on each creature                                                      |
| `landingSlam.particles`    | no       | particle name        | none    | Particles at the player's feet, seen by every client                              |
| `landingSlam.sound`        | no       | sound id             | none    | Played once at the player's feet                                                  |

## Fluids

*blocks and items*

`<namespace>/fluids/*.json`

The file's path is the fluid's registry name unless `name` overrides it.

```json
{
  "name": "molten_ruby",
  "still": "mypack:blocks/molten_ruby_still",
  "flow": "mypack:blocks/molten_ruby_flow",
  "color": "C0304A",
  "bucket": true,
  "luminosity": 12,
  "density": 2000,
  "temperature": 1500,
  "viscosity": 4000,
  "gaseous": false,
  "creativeTab": "mypack:tab",
  "rarity": "rare",
  "overlay": "mypack:blocks/molten_ruby_overlay",
  "fillSound": "minecraft:item.bucket.fill_lava",
  "emptySound": "minecraft:item.bucket.empty_lava",
  "isFinite": false,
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

| Key           | Required | Value                                | Default                | What it does                                                                                                                                                                                                                                                                                                                                                             |
| ------------- | -------- | ------------------------------------ | ---------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `name`        | no       | string                               | the file name          | The fluid's registry name                                                                                                                                                                                                                                                                                                                                                |
| `still`       | no       | texture path                         | vanilla water still    | Texture for the still fluid                                                                                                                                                                                                                                                                                                                                              |
| `flow`        | no       | texture path                         | vanilla water flowing  | Texture for the flowing fluid                                                                                                                                                                                                                                                                                                                                            |
| `color`       | no       | hex color                            | none                   | Tint applied to those textures                                                                                                                                                                                                                                                                                                                                           |
| `bucket`      | no       | boolean                              | `true`                 | `true`: registers a bucket for it. `false`: no bucket is registered                                                                                                                                                                                                                                                                                                      |
| `luminosity`  | no       | 0 to 15                              | `0`                    | Light emitted                                                                                                                                                                                                                                                                                                                                                            |
| `density`     | no       | int                                  | `1000`                 | Negative floats upward, like a gas                                                                                                                                                                                                                                                                                                                                       |
| `temperature` | no       | int, kelvin                          | `300`                  | Water is 300, lava 1300                                                                                                                                                                                                                                                                                                                                                  |
| `viscosity`   | no       | int                                  | `1000`                 | How slowly it flows. Water is 1000, lava 6000                                                                                                                                                                                                                                                                                                                            |
| `gaseous`     | no       | boolean                              | `false`                | `true`: treated as a gas. `false`: it is not                                                                                                                                                                                                                                                                                                                             |
| `creativeTab` | no       | tab name                             | none                   | The tab the bucket appears in. The fluid's block goes in the same tab; a tab named here that no file defines is created                                                                                                                                                                                                                                                  |
| `rarity`      | no       | `common`, `uncommon`, `rare`, `epic` | `common`               | The fluid's rarity                                                                                                                                                                                                                                                                                                                                                       |
| `overlay`     | no       | texture path                         | none                   | Texture drawn on a side of the fluid that rests against a solid face, such as glass                                                                                                                                                                                                                                                                                      |
| `fillSound`   | no       | sound name                           | the bucket fill sound  | Played when the fluid is scooped up. A sound that does not exist is logged and the default is used                                                                                                                                                                                                                                                                       |
| `emptySound`  | no       | sound name                           | the bucket empty sound | Played when the fluid is poured out, with the same fallback                                                                                                                                                                                                                                                                                                              |
| `isFinite`    | no       | boolean                              | `false`                | `true`: the fluid in the world has a fixed amount that spreads out and thins rather than flowing from a source. Of the `block` settings, `potions`, `quantaPerBlock` and the flow speed apply, but the other rules under [Flow](#flow), [Creatures](#creatures), [Dropped items](#dropped-items) and [Reactions](#reactions) do not reach it. `false`: an ordinary fluid |
| `block`       | no       | object or `false`                    |                        | `false`: the fluid gets no block in the world, see below. An object: the fluid block. `material` (`water`), `flammability` (`0`), `fireSpread` (`0`), `quantaPerBlock` (`0`), `potions` (none, a list of effects given to whatever stands in it, each written `potion,duration,amplifier` with an optional fourth part `true` for an ambient one)                        |
| `requires`    | no       | list of mod ids or pack namespaces   | none                   | The file is skipped unless all are present                                                                                                                                                                                                                                                                                                                               |

A fluid with `"block": false` has no block in the world. It exists for tanks, recipes and buckets, and its bucket cannot be poured. Leaving `block` out, or writing an object, behaves as before.

```json
{
  "name": "mist",
  "block": false,
  "still": "mypack:blocks/mist_still",
  "flow": "mypack:blocks/mist_flow"
}
```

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
      { "dimensions": ["minecraft:the_nether"], "flowTicks": 4, "spread": 7, "infinite": true },
      { "dimensions": ["overworld"], "environments": ["storm"], "flowTicks": 20 }
    ]
  }
}
```

| Key           | Required | Value          | Default               | What it does                                                                                                                                                                                                                                                                                                                             |
| ------------- | -------- | -------------- | --------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `flowTicks`   | no       | int, 1 or more | from `viscosity`      | Ticks between flow steps. Wins over `viscosity` for flow only                                                                                                                                                                                                                                                                            |
| `spread`      | no       | int, 1 to 15   | from `quantaPerBlock` | Blocks a source reaches sideways. Wins over `quantaPerBlock`. Modern versions stop at 7 and log a warning                                                                                                                                                                                                                                |
| `infinite`    | no       | boolean        | `false`               | `true`: two sources beside a flowing block, with solid or a source beyond it, make a new source. `false`: it never makes one                                                                                                                                                                                                             |
| `byDimension` | no       | list of rows   | none                  | The first row whose `dimensions` match, and whose `environments` match when it sets them, wins. Each row needs `dimensions` and may set `environments`, `flowTicks`, `spread` and `infinite`. A key left out falls back to the fluid's value                                                                                             |
| `rain`        | no       | object         | none (off)            | Turns a flowing block of this fluid into a source while it rains on it, under open sky, in a biome that rains. Same members as `rain` in a fluid rule file (`biomes`, `dimensions`, `chance`, `maxLevel`, `minHeight`, `maxHeight`, `seaLevel`, `inClaims`), `maxLevel` up to 15. Works for fluids whose `material` is `water` or `lava` |
| `infiniteIn`  | no       | object         | none                  | `biomes` and/or `dimensions`: where two sources beside a flowing block make a new source even when `infinite` is `false`. It adds to `infinite`, never removes it                                                                                                                                                                        |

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
| `drown`       | no       | boolean          | `true` on water, else `false`          | `true`: air runs out with the head in the fluid. The air bar shows. `false`: air does not run out                                                                                                                                           |
| `swim`        | no       | boolean          | `true` on water, else `false`          | `true`: swim motion. Also puts out fire and clears fall distance, as water does. `false`: none of these                                                                                                                                     |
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
      { "touching": "minecraft:dirt", "becomes": "minecraft:coarse_dirt", "dimensions": ["the_nether"], "environments": ["storm"] },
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

| Key              | Required | Value                                                  | Default | What it does                                                                                                                                                                                                                                                                                                                                                                |
| ---------------- | -------- | ------------------------------------------------------ | ------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `touching`       | yes      | block id, fluid id, `#tag`, or a list of these         | none    | The block or fluid the rule looks for. A fluid id matches both its source and its flowing blocks. An entry that names nothing logs one error, and a rule with no usable entry is dropped                                                                                                                                                                                    |
| `faces`          | no       | list of `down`, `up`, `north`, `south`, `west`, `east` | all six | Which sides of the fluid count. The first match in that order is used                                                                                                                                                                                                                                                                                                       |
| `chance`         | no       | float, 0 to 1                                          | `1`     | Rolled each check. A miss lets the next rule try                                                                                                                                                                                                                                                                                                                            |
| `interval`       | no       | int, 20 or more                                        | off     | Rechecks a standing contact every this many ticks. Without it a still pool does not react at all; see the notes below                                                                                                                                                                                                                                                       |
| `becomes`        | no       | block state                                            | none    | What the touched block turns into                                                                                                                                                                                                                                                                                                                                           |
| `drops`          | no       | boolean                                                | `false` | `true`: the touched block drops its items when `becomes` replaces it. `false`: it drops nothing                                                                                                                                                                                                                                                                             |
| `source`         | no       | block state                                            | none    | What this spot turns into when it is a source. `minecraft:air` consumes the fluid                                                                                                                                                                                                                                                                                           |
| `flowing`        | no       | block state                                            | none    | What this spot turns into when it is flowing                                                                                                                                                                                                                                                                                                                                |
| `explosion`      | no       | object                                                 | none    | An explosion. `power` (a float above 0, required), `fire` (`false`), `grief` (`true`), `at` (`touching` or `self`, default `touching`). With `grief` set to `false` it hurts entities and leaves blocks                                                                                                                                                                     |
| `sound`          | no       | sound id                                               | none    | Played at the spot                                                                                                                                                                                                                                                                                                                                                          |
| `particles`      | no       | particle name                                          | none    | Sent by the server at the spot                                                                                                                                                                                                                                                                                                                                              |
| `function`       | no       | function id or object                                  | none    | Runs at the spot, in its dimension, at permission level 2, with no output. The object form takes `runs`, `script` or `scriptFile`, `args` and `include`, all optional. The function runs first, then the script, with `pos` and `state` bound, as in [Scripts in any definition](09-control-1.md#scripts-in-any-definition). A failing script is logged and changes nothing |
| `dimensions`     | no       | list of dimension names                                | any     | The rule is tried only in these dimensions. Same names as `byDimension`                                                                                                                                                                                                                                                                                                     |
| `environments`   | no       | list of environment names                              | any     | The rule is tried only where one of these environments is active at the fluid. When `dimensions` is also set, both must match                                                                                                                                                                                                                                               |
| `respectsClaims` | no       | boolean                                                | `false` | `true`: the reaction places nothing in a claimed chunk                                                                                                                                                                                                                                                                                                                      |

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
    "biomes": ["minecraft:ocean", "#RIVER"],
    "dimensions": ["overworld"]
  },
  "rain": {
    "biomes": ["minecraft:plains", "#RIVER"],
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
| `infinite.biomes`     | no       | list of text            | any biome      | Biome ids, or `#` followed by a BiomeDictionary type such as `#OCEAN`.                                                                                                                                            |
| `infinite.dimensions` | no       | list of text            | any dimension  | Same names as `byDimension`. When both lists are given the place must match both.                                                                                                                                 |
| `rain`                | no       | object                  | none (off)     | `fluid` must be `minecraft:water`. Turns flowing water into a source while it rains on it, as described above. Lava files ignore it with an error, and an unknown key inside it drops the entry with an error.    |
| `rain.biomes`         | no       | list of text            | any biome      | Same as `infinite.biomes`.                                                                                                                                                                                        |
| `rain.dimensions`     | no       | list of text            | any dimension  | Same as `infinite.dimensions`.                                                                                                                                                                                    |
| `rain.chance`         | no       | whole number, 1 or more | 160            | One in this many picked columns converts. Lower is faster; 1 converts every picked column.                                                                                                                        |
| `rain.maxLevel`       | no       | whole number, 1 to 7    | 4              | Flowing water of level 1 up to this level converts. Level 1 sits next to a source and 7 is the thinnest edge. Falling water never converts.                                                                       |
| `rain.minHeight`      | no       | whole number            | none           | Lowest Y the water block may be at.                                                                                                                                                                               |
| `rain.maxHeight`      | no       | whole number            | none           | Highest Y the water block may be at.                                                                                                                                                                              |
| `rain.seaLevel`       | no       | true or false           | `false`        | `true`: only water at or below the world's sea level converts. `false`: water at any height converts.                                                                                                             |
| `rain.inClaims`       | no       | true or false           | `true`         | `true`: water inside a claim converts like any other. `false`: water inside a claim never converts.                                                                                                               |

### Version notes

- **Reach.** 1.12.2 takes a `spread` up to 15. Modern versions stop at 7 and log one warning, since their fluid level holds only 8 amounts.
- **Items in lava.** On 1.12.2, a dropped item in a lava-material fluid burns and bounces with the burn sound. On modern versions it does not bounce.
- **Sinking items.** On 1.12.2 and 26.1.2, a dropped item sinks in a fluid when no keys are set. On 1.20.1, 1.21.1 and 26.2 it floats slowly. `buoyancy` makes every line the same.
- **Motion keys.** `drag`, `drift` and `buoyancy` are applied by the mod on every line, not by the game's own fluid code. `push` is too on 1.12.2, and sets the fluid's current on modern versions. A client with a different pack rubber-bands, as it would with any mismatched content.
- **Lava fluids and movement.** On 1.12.2 a lava fluid moves creatures with lava physics, or as on land once it has a creature or item key that replaces its burning. On modern versions creatures move through any fluid that is not water with water physics.
- **View in the fluid.** With the head in a fluid, a lava material fogs the view to about a block and any other material to about 20. The underwater overlay draws when `drown` is `true`, or on a water material when `drown` is left out.

## Materials, tabs, sounds, ore dictionary

*blocks and items*

`<namespace>/materials/*.json`

The file's path is the material's name, which a tool or armor item then names in `material`.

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

| Key              | Required | Value                    | Default                 | What it does                                                                                                                              |
| ---------------- | -------- | ------------------------ | ----------------------- | ----------------------------------------------------------------------------------------------------------------------------------------- |
| `harvestLevel`   | no       | int, 0 or more           | `1`                     | Tool tier. 0 wood, 1 stone, 2 iron, 3 diamond; higher tiers mine blocks from mods, or pack blocks, that ask for more                      |
| `durability`     | no       | int                      | `250`                   | Uses before it breaks                                                                                                                     |
| `efficiency`     | no       | float                    | `6.0`                   | Mining speed. Diamond is 8                                                                                                                |
| `damage`         | no       | float                    | `2.0`                   | Attack damage bonus                                                                                                                       |
| `enchantability` | no       | int                      | `14`                    | How good enchantments are. Gold is 22                                                                                                     |
| `repairItem`     | no       | item name, or `#oreName` | none                    | What repairs it in an anvil. A value starting with `#` is an ore dictionary name, so any item registered under it repairs (`#netherStar`) |
| `reduction`      | no       | list of four ints        |                         | Armor points, in the order feet, legs, chest, head                                                                                        |
| `toughness`      | no       | float                    | `0.0`                   | Armor toughness, as diamond has                                                                                                           |
| `equipSound`     | no       | sound name               | `item.armor.equip_iron` | Sound when armor is put on                                                                                                                |
| `armorTexture`   | no       | texture prefix           | the file name           | The worn armor texture                                                                                                                    |
| `requires`       | no       | list of strings          | none                    | Mod ids, pack namespaces or `config:` options that must all be present, or the file is skipped                                            |

### Creative tabs

*materials, tabs, sounds, ore dictionary*

`<namespace>/tabs/*.json`

The file's path is the tab's name unless `label` overrides it, and blocks, items and fluids name it in `creativeTab`.

```json
{ "label": "rubypack", "icon": "mypack:ruby" }
```

| Key        | Required | Value           | Default       | What it does                                                                                                                 |
| ---------- | -------- | --------------- | ------------- | ---------------------------------------------------------------------------------------------------------------------------- |
| `label`    | no       | string          | the file name | The tab's id: blocks and items name it in `creativeTab`, and the shown name comes from `itemGroup.<label>` in the lang files |
| `icon`     | no       | item name       | none          | The item shown on the tab                                                                                                    |
| `requires` | no       | list of strings | none          | Mod ids, pack namespaces or `config:` options that must all be present, or the file is skipped                               |

The tabs are read once when the server starts, so a change needs a restart. Neither `/rdpl reload` nor `/rdplserver reload` re-reads them.

### Sounds

*materials, tabs, sounds, ore dictionary*

`<namespace>/sounds/*.json`

The file name is yours to choose, only the folder is read, and several files stack.

A file here registers a sound event named after the file, and its contents are not read. The audio comes from the pack's own `assets/<namespace>/sounds.json`, in the vanilla format, so ship both.

The sounds are read once when the server starts, so a change needs a restart. Neither `/rdpl reload` nor `/rdplserver reload` re-reads them.

### Ore dictionary

*materials, tabs, sounds, ore dictionary*

`<namespace>/oredict/*.json`

The file name is yours to choose, only the folder is read, and several files stack.

Adds ore dictionary names to items that already exist. Every key is an ore dictionary name and its value the items registered under it, so a file has no fixed keys of its own. A pack's own blocks and items name theirs in the variant's `oreDict` instead.

A key starting with `-` removes instead: `"-ingotCopper": ["thermalfoundation:material:128"]` takes that item off the name, and `["*"]` empties the name. Recipes that used the name stop matching the item at once, which is the point. A name nothing registers is refused with an error, and so is an item the name does not carry. An entry registered for every metadata, as vanilla registers `plankWood`, is removed whole whichever metadata you name, and the log says so; name it with `:*` to say the same plainly.

**Copying by pattern.** A file with a `tag` key does not list names. It adds every item whose registry name matches a pattern to one ore dictionary name, so a pack can fill a name without listing every member. The other keys of that file are not read as ore dictionary names.

```json
{
  "tag": "logWoodAll",
  "matches": "^minecraft:log2?$",
  "from": "logWood"
}
```

| Key        | Required | Value               | Default | What it does                                                                                                                                                                                                                                                                 |
| ---------- | -------- | ------------------- | ------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `tag`      | yes      | ore dictionary name |         | The name that receives the items. A name with a colon, such as `forge:ingots/copper`, is turned into its ore dictionary name where one exists. Otherwise the log says it has no ore dictionary name on this version and the file is ignored                                  |
| `matches`  | yes      | regular expression  |         | A Java pattern tested with a search against each item's registry name written `namespace:path`, so it matches anywhere in the name unless it starts with `^` or ends with `$`. A file with no pattern, or one that is not a valid expression, is ignored and the log says so |
| `from`     | no       | ore dictionary name | none    | Copies only from the items already registered under this name, with the metadata they carry there. Left out, every item in the game is tested and each match joins `tag` for every metadata. A `from` name that has no members logs an error and copies nothing              |
| `requires` | no       | list of strings     | none    | Mod ids, pack namespaces or `config:` options that must all be present, or the file is skipped                                                                                                                                                                               |

The copy runs once, after every mod has registered its items and after the plain files above have been applied. A pattern that matches nothing is logged as a warning and the file does nothing. `content.oreDictionary` in the config turns the whole folder off.

```json
{
  "_note": "ruby equivalents",
  "gemRuby": ["mypack:ruby", "mypack:polished_ruby:1"],
  "oreRuby": ["mypack:ruby_ore", "minecraft:redstone_ore"]
}
```

| Key                      | Required | Value              | Default | What it does                                                               |
| ------------------------ | -------- | ------------------ | ------- | -------------------------------------------------------------------------- |
| an ore dictionary name   | yes      | list of item names |         | The items registered under it. Metadata as a third part, `"mypack:ruby:1"` |
| a name starting with `_` | no       | anything           |         | Skipped, so a file can carry a note to itself                              |

The ore dictionary is read once when the server starts, so a change needs a restart. Neither `/rdpl reload` nor `/rdplserver reload` re-reads it.

## Property overrides

*blocks and items*

`<namespace>/overrides/<target>/<name>.json`

The path names the target: everything after `overrides/` is the namespace and name of the block, item or potion type being changed.

Everywhere else, a pack replaces a file or adds one. An override does neither: it changes the properties of a block, item or potion type that already exists, vanilla or modded, without touching any of its files. The path names the target, so `overrides/minecraft/stone.json` changes `minecraft:stone`, and `overrides/tconstruct/<name>.json` changes that mod's block the same way.

An override file can take a selector in place of a path: `"items": [...]`, `"blocks": [...]` or `"fluids": [...]`. With a selector the path no longer names the target, it only names the file. Item keys then reach every selected item, block keys every selected block and [fluid keys](#fluid-properties) every selected fluid. Item and block entries use the item selector forms: ids, `ns:*`, `ns:id:meta`, `#ore` and `@tab:<name>`. `effects` stays path only and is ignored with an error in a selector file. `weight` keys on each item's own id, so it works with selectors too.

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
  "blocksSpawns": { "radius": 48, "mobs": "hostile" },
  "blocksWeather": { "radius": 32 },
  "randomTick": { "becomes": "minecraft:obsidian", "chance": 0.05 },
  "collision": false,
  "speedFactor": 0.4,
  "jumpFactor": 1.8,
  "creativeTab": "decorations",
  "harvestLevels": { "pickaxe": 3, "shovel": 2 },
  "rarityWhen": [ { "nbt": "{charged:1b}", "rarity": "epic" } ],
  "glint": true,
  "full3d": true,
  "maxStackSize": 16,
  "maxDamage": 250,
  "containerItem": "minecraft:bucket",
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

| Key             | Value                          | What it does                                                                                                                                                                                                                                                |
| --------------- | ------------------------------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `hardness`      | float                          | Mining time, the same figure a block definition takes                                                                                                                                                                                                       |
| `resistance`    | float                          | Blast resistance                                                                                                                                                                                                                                            |
| `slipperiness`  | float                          | `0.6` is ordinary ground, `0.98` is ice                                                                                                                                                                                                                     |
| `light`         | `0` to `15`                    | Light given off                                                                                                                                                                                                                                             |
| `lightOpacity`  | `0` to `255`                   | How much light the block stops                                                                                                                                                                                                                              |
| `soundType`     | one of the sound types         | Step, place and break sounds                                                                                                                                                                                                                                |
| `harvestTool`   | tool class                     | What mines it; `harvestToolLevel`, default `0`, sets the tier                                                                                                                                                                                               |
| `flammability`  | int                            | How readily it burns away; `fireSpread`, default `5`, how readily fire reaches it                                                                                                                                                                           |
| `blocksSpawns`  | object                         | Makes the block stop natural spawning around it, with the same `radius`, `mobs` and `entities` as a block definition's [spawn shield](03-blocks-and-items-1.md#spawn-and-weather-shields). A shield the block's own definition sets is replaced by this one |
| `blocksWeather` | object                         | Makes the block hold off rain and snow around it, with the same `radius` as a block definition's [weather shield](03-blocks-and-items-1.md#spawn-and-weather-shields). A shield the block's own definition sets is replaced by this one                     |
| `randomTick`    | object                         | The block turns into another block on its random tick, with the same `becomes`, `chance` and `sound` as a block definition's [`randomTick`](03-blocks-and-items-1.md#file-keys). The block's own random tick, if it has one, still runs first               |
| `collision`     | `false` or six numbers, 0 to 1 | Replaces what entities bump into, written like a block definition's [`collision`](03-blocks-and-items-1.md#file-keys). `false` lets them walk through. Works on blocks that build their own boxes, such as fences, stairs and panes                         |
| `speedFactor`   | number, 0 or more              | Each tick an entity spends on the block, its speed is multiplied by this, as a block definition's [`speedFactor`](03-blocks-and-items-1.md#file-keys)                                                                                                       |
| `jumpFactor`    | number, 0 or more              | Multiplies the jump of a mob or player jumping off the block, as a block definition's [`jumpFactor`](03-blocks-and-items-1.md#file-keys)                                                                                                                    |
| `creativeTab`   | tab name                       | Moves the block to that tab                                                                                                                                                                                                                                 |

### Item properties

*property overrides*

And these when the target is an item:

| Key              | Value                                                | What it does                                                                                                                                                                                                                                                                                               |
| ---------------- | ---------------------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `maxStackSize`   | `1` to `64`                                          | Stack size                                                                                                                                                                                                                                                                                                 |
| `maxDamage`      | int                                                  | Durability                                                                                                                                                                                                                                                                                                 |
| `containerItem`  | item name                                            | Left behind in the crafting grid, the way a bucket is                                                                                                                                                                                                                                                      |
| `food`           | object                                               | Makes the item edible, see below                                                                                                                                                                                                                                                                           |
| `weight`         | number from 0 up                                     | Carried weight of one of this item (for a block, of its item), in the weights files' unit. Beats every weights file entry. See [Item weights](04-crafting-loot-and-trade.md#item-weights)                                                                                                                  |
| `fireResistant`  | `true` or `false`                                    | The dropped item does not burn in fire or lava. Replaces the pack item's value for this one key                                                                                                                                                                                                            |
| `rarity`         | `common`, `uncommon`, `rare`, `epic` or a chat color | Replaces the pack item's `rarity` for this one key. It beats every variant's own `rarity`. An unknown name logs an error and the item becomes `common`                                                                                                                                                     |
| `rarityWhen`     | list of objects                                      | Rarity by the stack's data or metadata, written as an [item file's](#item-file-keys). These entries are tried before the pack item's own                                                                                                                                                                   |
| `glint`          | `true` or `false`                                    | Forces the enchantment glint on or off                                                                                                                                                                                                                                                                     |
| `full3d`         | `true` or `false`                                    | Held like a tool (`true`) or like a plain item (`false`)                                                                                                                                                                                                                                                   |
| `enchantability` | int, 0 or more                                       | How good the enchantments a table gives it are, on any item. Gold is 22                                                                                                                                                                                                                                    |
| `creativeTab`    | tab name                                             | Moves the item to that tab                                                                                                                                                                                                                                                                                 |
| `harvestLevels`  | object of tool class to level                        | Sets the item's harvest level for each tool class it names, such as `pickaxe`                                                                                                                                                                                                                              |
| `attributes`     | object                                               | Replaces the pack item's `attributes` for this one key. Takes the same forms as an item file: `{"generic.attackDamage": 4}`, or the long form with `amount`, `operation` (`0` to `2`) and `slot` (`mainhand`, `offhand`, `feet`, `legs`, `chest` or `head`). With no slot, the item's natural slot is used |
| `repair`         | `false`, or an item id, `ns:id:meta`, `#ore` or `*`  | Replaces the pack item's `repair` for this one key. `false` refuses anvil repair. `true` or an empty string logs an error and leaves repair alone                                                                                                                                                          |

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

At `overrides/minecraft/planks.json` that makes planks break about as fast as dirt and lets them be eaten. `food` takes `heal` (`1`), `saturation` (`0.6`), `alwaysEdible` (`false`; `true` allows eating on a full hunger bar) and `effects`, whose entries are written exactly like a potion type's. An item that is already food takes new `heal`, `saturation` and `alwaysEdible`; `effects` on one of those is not supported, and the log says so. When the edible item places a block, aim at the sky to eat, since aiming at a block places it: that is vanilla's use order, not a bug.

### Fluid properties

*property overrides*

A file with a `fluids` list changes fluids that already exist. The list holds fluid names, or `*` for every fluid, and these keys apply only in such a file:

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

| Key               | Value                                  | What it does                                                          |
| ----------------- | -------------------------------------- | --------------------------------------------------------------------- |
| `temperature`     | int, kelvin                            | The fluid's temperature                                               |
| `density`         | int                                    | Negative floats upward                                                |
| `viscosity`       | int                                    | How slowly it flows                                                   |
| `luminosity`      | `0` to `15`                            | Light emitted                                                         |
| `gaseous`         | `true` or `false`                      | Whether it is treated as a gas                                        |
| `color`           | hex color                              | Tint of the fluid                                                     |
| `rarity`          | `common`, `uncommon`, `rare` or `epic` | The fluid's rarity                                                    |
| `unlocalizedName` | text                                   | The name the fluid is shown by, read from the lang key `fluid.<text>` |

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

Overrides are live. The original values are remembered before the first change, so disabling the pack and running `/rdpl reload` snaps everything back to what it was, no restart needed; the same happens on every world entry. One file per target: when two packs override the same thing, the later pack's file replaces the earlier one whole, and the log says so.

That includes `randomTick`: a rule added or removed by a reload takes effect at once, in chunks already loaded as well as new ones.

Two limits worth knowing. A block or item whose own code computes a property ignores the field behind it, so the override applies but changes nothing; vanilla only does this for stairs' blast resistance, but mods are free to do it anywhere. And made-edible items only work on items with no right-click behavior of their own: an item that already does something when used keeps doing that.

Overrides need the pack on the client as well as the server, since mining speed, light and eating all happen on the player's screen, so they are not for server-side packs. `overrides` in the `content` config category turns the folder off entirely.

**What `/rdplserver reload` reloads.** These folders are read again in a running world: `anvils`, `affixes`, `enchanting`, `sleeping`, `hardness` (the groups, not the world generator pass that swaps blocks), `raids`, `ranks`, `fluids` (the vanilla fluid rules), `orders`, `disabled` (which items and blocks are hidden or blocked, not recipes already removed), `dungeons`, `dungeonthemes`, `structuremaps`, `exposures`, `gates`, `intro`, `weights` and the mob drops. A handler whose condition only becomes true through a pack change is registered at the end of the reload. Emptying `weights` clears the weight display on every client at once.

**What still needs a restart.** `materials`, `tabs`, `sounds`, `oredict`, the container, portway and upgrade block and item files, `entities` (entity variants), the data of trade gates, the hardness block swaps in world generation, recipes that disabled files already stripped and the populated generator, everything under `worldgen`, and the `celestial`, `dimensions` and station files. Changing one of these and reloading does nothing until the server starts again.

## Hardness groups

*blocks and items*

`<namespace>/hardness/*.json`

The file's path names the group in the log and nothing else reads it, so several files stack.

Gives a group of blocks a mining time multiplier, rolled per block position. The block itself is never changed: nothing is registered, nothing is written into the world, and a world opened without the pack is ordinary vanilla.

```json
{
  "blocks": ["minecraft:stone:0"],
  "except": [{ "block": "minecraft:stone", "properties": { "variant": "andesite" } }],
  "miningTime": { "min": 1.0, "max": 20.0 },
  "blastResistance": { "min": 1.0, "max": 4.0 },
  "buckets": 10,
  "minHeight": 0,
  "maxHeight": 255,
  "unbreakable": false,
  "field": { "type": "speckle", "spread": 0.15 },
  "keeps": false,
  "adventure": { "tools": ["minecraft:iron_pickaxe"], "teams": ["red"], "players": [], "entities": ["mypack:digger"] },
  "advancement": "mypack:deep_miner",
  "team": "red",
  "dimensions": ["overworld"], "dimensionsAreBlacklist": false,
  "environments": ["storm"],
  "becomes": { "advancement": "mypack:deep_miner", "block": "mypack:rich_ore" },
  "requires": ["mypack"]
}
```

### Mining and blasting

*hardness groups*

| Key               | Required | Value                                  | Default   | What it does                                                                                                                                                                                                                                   |
| ----------------- | -------- | -------------------------------------- | --------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `blocks`          | yes      | list of block names or objects         |           | The group. Same three forms as a worldgen `replace`                                                                                                                                                                                            |
| `except`          | no       | list of block names or objects         | none      | Taken back out of the group, whatever `blocks` says                                                                                                                                                                                            |
| `miningTime`      | no       | number, or object with `min` and `max` | `1.0`     | How many times longer the block takes to break, for a player and for a `digs` mob alike                                                                                                                                                        |
| `blastResistance` | no       | number, or object with `min` and `max` | `1.0`     | Multiplies the block's blast resistance                                                                                                                                                                                                        |
| `buckets`         | no       | 1 to 256                               | `10`      | How many steps the range is divided into                                                                                                                                                                                                       |
| `minHeight`       | no       | int                                    | `0`       | Below this the roll is the hardest step                                                                                                                                                                                                        |
| `maxHeight`       | no       | int                                    | `255`     | Above this the roll is the hardest step                                                                                                                                                                                                        |
| `unbreakable`     | no       | boolean                                | `false`   | `true`: no player in survival or adventure and no `digs` mob can break the group's blocks, whatever `miningTime` says. Creative still breaks them, and blasts still go by `blastResistance`. `false`: they break at the pace `miningTime` sets |
| `field`           | no       | object                                 | see below | The shape the roll clumps into                                                                                                                                                                                                                 |
| `requires`        | no       | list of mod ids or pack namespaces     | none      | The file is skipped unless all are present                                                                                                                                                                                                     |

A single number gives every block in the group the same multiplier, and nothing is rolled. A `min` and `max` roll per position: `max` where the field is empty, `min` at the middle of a clump, and the steps between decided by `buckets`.

### Adventure mining and unlocks

*hardness groups*

| Key           | Required | Value            | Default | What it does                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| ------------- | -------- | ---------------- | ------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `keeps`       | no       | boolean          | `false` | `true`: the block stays where it is when it is mined out: the drops, the experience, the tool wear and the break sound all happen and the block is still there to mine again, so the group is an endless seam at whatever pace `miningTime` sets. The `block_break` script event fires first, before any drop, and a script that cancels it stops the mining with nothing dropped. Creative removes it as ever. `false`: the block is mined out as usual |
| `adventure`   | no       | object           | none    | Who may break the group in adventure mode, where nothing breaks otherwise. `tools` lists the items one of which must be in hand, empty for anything held; `teams`, `players` and `entities` say who, a team by its name, a player by name, a mob by its entity id for the `digs` task, and all three empty means anyone with the tool. Survival and creative are untouched                                                                               |
| `advancement` | no       | `namespace:path` | none    | The group counts for a player only once they have that advancement. Two groups may name the same block, one with an advancement and one without, and the unlocked one wins; a player without it gets the plain group, or vanilla if there is none. Mobs hold no advancements, so a gated group never reaches a `digs` task, and blast resistance and the texture roll, which belong to no player, come from the plain group                              |
| `becomes`     | no       | object           | none    | The group's blocks turn into another block, world wide, the moment any player earns `advancement`: `{ "advancement": "mypack:deep_miner", "block": "mypack:rich_ore" }`. Every loaded chunk is swept at once, a chunk loaded later is swept as it comes in, and a chunk made later is swept right after its ore is placed, so the old block is gone for good. Give the new block a group of its own to change how it mines                               |

### Who and where

*hardness groups*

| Key                                                                                                     | Required | Value                          | Default | What it does                                                                                                                                                                                                                                                                                   |
| ------------------------------------------------------------------------------------------------------- | -------- | ------------------------------ | ------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf`, `dietAtLeast`, `dietCount` | no       | as in a recipe lock            | none    | The standing a player needs for the group to count for them, checked as for a recipe lock and together with `advancement` when both are set. Mobs have no standing, so such a group never reaches a `digs` task                                                                                |
| `dimensions`                                                                                            | no       | list of dimension names or ids | any     | The group counts only in these dimensions, or everywhere but them when `dimensionsAreBlacklist` is `true`. Same names as a fluid's `byDimension`, and numeric ids work too. Mining speed, blast resistance and the texture roll all follow it, and elsewhere `becomes` leaves the blocks alone |
| `dimensionsAreBlacklist`                                                                                | no       | boolean                        | `false` | `true`: `dimensions` names the dimensions to avoid. `false`: it names the only dimensions to use                                                                                                                                                                                               |
| `environments`                                                                                          | no       | list of environment names      | any     | The group counts only where one of these environments is active at the block. When `dimensions` is also set, both must match. Mining speed, blast resistance and the texture roll all follow it                                                                                                |

Blast resistance and the texture roll belong to no player, so a group with a standing never gives them.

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

The list is read softest-last, so the final entry is the softest step and the first is one above hardest. The numbers above add up to 190 per mille, so about eight blocks in ten draw no step of their own and start as the hardest step. `spread` then lifts some of those, which leaves a little over seven in ten at the hardest step, and the rest are scattered through the softer ones.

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
    "normal": [
      { "model": "mypack:stone_step0", "weight": 1 },
      { "model": "mypack:stone_step1", "weight": 1 }
    ]
  }
}
```

Minecraft already picks a variant from a block's position, and a hardness group hands it the bucket instead, so the texture and the multiplier always agree.

Three things have to be right, and none of them announce themselves when they are wrong.

**Exactly `buckets` entries, all weighing the same.** The bucket is used as a place in the list, so a list of a different length, or one where the weights differ, quietly points at the wrong texture.

**A model name without `block/` in front.** A blockstate adds `block/` itself, so `"model": "mypack:step_stone"` reads the file at `models/block/step_stone.json`. Writing `mypack:block/step_stone` looks for `models/block/block/step_stone.json`, which is not there, and the entry is dropped without a word.

**The same key the game asks for.** Not every block is keyed the way its properties read. Vanilla stone keys everything under `normal`, not `variant=stone`, so an override that only writes `variant=stone` is merged in and then never looked at. Writing both keys is safe, since the merge is per key and a pack outranks what came before it.

Set `worldgenDebug` to `true` and every hardness group is checked against its baked model when a world is entered, naming the blockstate, how many variants survived, what texture each one ended up with, and which packs the game merged to get there. That is the quickest way to find any of the three above, and it also warns when overriding a shared blockstate has changed a state the group never named.

### What it does not reach

*hardness groups*

Only a player's own mining is changed. Machines that break blocks read the block's hardness directly and are not affected. Blocks a player places are rolled the same as any other, since the roll belongs to the place rather than to the block, and a block carried elsewhere takes on whatever its new place says.

## Grass seeds

*blocks and items*

`<namespace>/grass_seeds/*.json`

The file's path names it in the log and nothing else reads it, so several files stack.

Changes the seeds that breaking tall grass can drop. A pack adds its own seed to the list or takes a vanilla one out.

```json
{
  "add": [ { "item": "mypack:rice", "weight": 10 } ],
  "remove": ["minecraft:wheat_seeds"],
  "requires": ["mypack"]
}
```

| Key            | Type             | Default | What it does                                                                                                                                     |
| -------------- | ---------------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------ |
| `add`          | list             | none    | Seeds to add. Each entry is an object with the keys below.                                                                                       |
| `add[].item`   | item id          | none    | The seed item, as `namespace:name` or `namespace:name:meta`. An unknown item logs one line naming the file and the id, and the entry is skipped. |
| `add[].weight` | number           | `10`    | How likely the seed is against the others in the list. Vanilla wheat seeds weigh 10. Never below 1.                                              |
| `remove`       | list of item ids | none    | Seed items to take out of the list, vanilla's included. A `remove` that matches no entry logs that it matched nothing.                           |
| `requires`     | list             | none    | Pack ids that must all be loaded for the file to apply.                                                                                          |

Every file's removals run first, then every file's additions, so a seed removed in one file and added in another is present. The list is put back to the game's own before each reload, so taking a pack out restores wheat seeds.

---

[Contents](../../HOWTO.md#english) · [← Previous](03-blocks-and-items-1.md) · [Next →](04-crafting-loot-and-trade.md)
