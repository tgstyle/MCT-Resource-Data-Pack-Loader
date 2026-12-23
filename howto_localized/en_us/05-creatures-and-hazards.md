[Contents](../../HOWTO.md#english) · [← Previous](04-crafting-loot-and-trade.md) · [Next →](06-the-world-1.md)

# Creatures and hazards

## Entity variants

*creatures and hazards*

`<namespace>/entities/*.json`

The file's path is the variant's registry name, so `mypack/entities/angry_cow.json` registers `mypack:angry_cow`, which is what `becomes`, a spawn egg and a world save all refer to.

A file here makes a new entity out of one that already exists. It is a real entity in its own right, its own registry name, its own name in the world, its own spawn egg, and a loot table of its own if you give it one, built on another entity's behavior rather than replacing it. Nothing about the entity it copies changes.

Every key, shown at once. A real file writes only the ones it needs.

```json
{
  "entity": "minecraft:cow",
  "name": "Angry Cow",
  "showName": false,
  "texture": "mypack:textures/entity/angry_cow.png",
  "lootTable": "mypack:entities/angry_cow",
  "profession": "mypack:jeweller",
  "baby": 0.05,
  "keepsBaseBaby": false,
  "becomes": [
    { "variant": "mypack:angry_cow", "weight": 95 },
    { "variant": "mypack:little_angry_cow", "weight": 5 }
  ],
  "sounds": { "ambient": "entity.cow.ambient", "hurt": "entity.cow.hurt", "death": "entity.cow.death", "target": "mypack:scream", "targetVaries": 3, "explode": "mypack:boom", "throw": "mypack:whoosh" },
  "soundVolume": 1.0,
  "soundPitch": 1.0,
  "immuneTo": ["fall", "drown", "explosion", "magic", "cactus", "lava", "wither", "starve", "in_wall"],
  "jumpMultiplier": 1.0,
  "fallDamage": 1.0,
  "maxFallHeight": 3,
  "stepHeight": 0.6,
  "climbs": false,
  "teleports": true,
  "walks": false,
  "breathesUnderwater": false,
  "swims": false,
  "amphibious": false,
  "waterSlowdown": 0.8,
  "absorption": 0,
  "hurtResistance": 20,
  "ignoresEffects": ["minecraft:poison"],
  "experience": 3,
  "creatureAttribute": "undefined",
  "effects": [ { "potion": "minecraft:strength", "amplifier": 1 } ],
  "despawns": true,
  "despawnAfter": 600,
  "leash": "delete",
  "noAI": false,
  "leftHanded": false,
  "fireproof": false,
  "invulnerable": false,
  "glowing": false,
  "invisible": false,
  "dropChance": 0.085,
  "scale": 1.0,
  "angryScale": 1.2,
  "leashable": true,
  "steerable": false,
  "width": 0.9,
  "height": 1.4,
  "bright": false,
  "pathPriorities": { "WATER": 0.0, "LAVA": -1.0, "DANGER_FIRE": 8.0, "DOOR_WOOD_CLOSED": 0.0 },
  "egg": { "primary": "AABBCC", "secondary": "112233" },
  "attributes": {
    "maxHealth": 20,
    "movementSpeed": 0.32,
    "attackDamage": 4,
    "knockbackResistance": 0.0,
    "followRange": 32,
    "armor": 4
  },
  "hostile": true,
  "targets": ["minecraft:player"],
  "passive": false,
  "attackReach": 3.0,
  "knockback": 0.4,
  "hitEffects": true,
  "hitFire": true,
  "threatLeast": 1,
  "threatHostile": 2,
  "persistent": false,
  "silent": false,
  "picksUpLoot": false,
  "collectsExperience": false,
  "hideArmor": false,
  "hideHeld": false,
  "tint": "C0304A",
  "tintParts": ["body", "armor", "held"],
  "ignoresSpawnRules": false,
  "throws": true,
  "throwAmmo": 8,
  "throwReload": 3,
  "throwRetreat": 3,
  "throwPower": 1.0,
  "throwArc": 0.35,
  "explodes": false,
  "explosionPower": 3.0,
  "explosionFuse": 30,
  "explosionFire": false,
  "digs": false,
  "throwReturns": false,
  "charges": false,
  "pounces": false,
  "sniffs": 0,
  "fleesWhenHurt": 0.0,
  "sleepsByDay": false,
  "home": 0,
  "patrols": false,
  "swoops": false,
  "gusts": false,
  "gustPower": 1.5,
  "fleesLight": 0,
  "followsPlayers": 0,
  "teleportsWhenHit": 0,
  "pulls": false,
  "pullReload": 5,
  "pullPower": 1.0,
  "pullItem": "minecraft:ender_pearl",
  "equipment": {
    "mainhand": "minecraft:tnt",
    "offhand": "minecraft:shield",
    "head": "minecraft:iron_helmet",
    "chest": "minecraft:iron_chestplate",
    "legs": "minecraft:iron_leggings",
    "feet": "minecraft:iron_boots"
  },
  "spawns": [
    { "creatureType": "creature", "weight": 4, "min": 1, "max": 2 }
  ],
  "biomes": ["minecraft:plains"],
  "biomeTypes": ["plains"],
  "trackingRange": 80,
  "trackVelocity": true,
  "trackingFrequency": 3,
  "tasks": [ "-wander", { "task": "watchClosest", "priority": 6, "entity": "minecraft:player", "distance": 8 } ],
  "requires": ["mypack"]
}
```

### Identity

*entity variants*

| Key               | Required | Value                              | Default                   | What it does                                                                                                                                                                                   |
| ----------------- | -------- | ---------------------------------- | ------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `entity`          | yes      | `namespace:name`                   | none                      | The entity to build on. Any mod's, as long as it takes a plain world constructor                                                                                                               |
| `name`            | no       | string                             | none                      | The name it carries in the world, in death messages and on its egg                                                                                                                             |
| `showName`        | no       | boolean                            | `false`                   | `true`: show the name without looking at it. `false`: it does not                                                                                                                              |
| `profession`      | no       | `namespace:name`                   | random                    | For a villager, the trade it practices                                                                                                                                                         |
| `dialog`          | no       | string                             | none                      | A dialog, as `namespace:name`, that a right-click on the entity opens. [Dialogs](08-game-modes.md#dialogs)                                                                                     |
| `baby`            | no       | boolean or 0.0 to 1.0              | `false`                   | How often one spawns young, and it stays that way. `true` is always, a number is that share of them. `false`: none spawn young                                                                 |
| `becomes`         | no       | list                               | none                      | Other variants this one may turn into as it spawns, by weight. See below                                                                                                                       |
| `egg`             | no       | boolean or object                  | `true`                    | `true`: a spawn egg, colored like the egg of the entity it copies. `{ "primary": "AABBCC", "secondary": "112233" }` picks your own colors, `false` leaves the egg out                          |
| `egg.primary`     | no       | string                             | the copied entity's color | Hex color of the egg's base, such as `AABBCC`. Left out, the egg keeps the base color of the entity the variant copies                                                                         |
| `egg.secondary`   | no       | string                             | the copied entity's color | Hex color of the egg's spots, such as `112233`. Left out, the egg keeps the spot color of the entity the variant copies                                                                        |
| `creativeTab`     | no       | tab name                           | `spawn_eggs`              | The tab the egg is listed in                                                                                                                                                                   |
| `becomes.variant` | yes      | string                             | none                      | In a `becomes` entry written as an object, the variant to turn into, by its registry name. An entry may also be just that name. One that names no variant is skipped                           |
| `keepsBaseBaby`   | no       | boolean                            | `false`                   | Whether the base's own young roll also runs. `true`: it does. `false`: a zombie-based variant spawns young only as `baby` says, with no child from the zombie's own roll and no chicken jockey |
| `requires`        | no       | list of mod ids or pack namespaces | none                      | The variant is left out unless all are present                                                                                                                                                 |

A variant is a class of its own, so a world that contains one depends on the pack that made it, the same way it depends on a mod. Take the file away and the creatures in that world go with it.

**One egg or spawner giving a mix.** A variant is a class of its own, so on its own it always spawns exactly what it says. `becomes` is how a pack breaks that: a list of variants this one may turn into as it spawns, each with a weight, decided per creature.

```json
{
  "becomes": [
    { "variant": "mypack:walker", "weight": 95 },
    { "variant": "mypack:little_walker", "weight": 5 }
  ]
}
```

An entry is a variant name alone, which weighs `1`, or an object with `variant` (required) and `weight` (`1`, at least `1`). Naming itself is how it stays as it is, and the weights are the odds. Put that on `mypack:walker` and one egg and one spawn entry give mostly walkers with the occasional little one, the way a zombie egg gives you the odd baby. It happens as the creature enters the world, so it holds for eggs, `/summon` and natural spawning alike, and the creature that arrives is a real one of the chosen variant with everything that variant says. A spawner is stricter: it rolls only among the kin of the variant it is set to, the ones on the same base mob and the same team. Between entity types, kin must also be the same type or share its `modelBase`. So a zombie spawner gives that team's zombies and their young, and never a creature of another kind or another team, the way a vanilla zombie spawner stays a zombie spawner. A variant reached this way does not turn again, so two variants may name each other without spinning.

**Where `baby` fits.** The game has no baby zombie of its own: there is one zombie that rolls whether it is a child as it spawns. `baby` says how often, so `"baby": 0.05` is the vanilla habit and `"baby": true` is always. A variant does not take the zombie's own roll on top, so no child or chicken jockey turns up that `baby` did not ask for; `keepsBaseBaby` gives that roll back. Between them these are two ways at the same thing, and which to reach for depends on the difference you want: `baby` alone gives one variant that is sometimes young, `becomes` gives several variants that differ in whatever you like, and a mix of both is fine.

### Looks

*entity variants*

| Key          | Required | Value                                  | Default    | What it does                                                                                                                                         |
| ------------ | -------- | -------------------------------------- | ---------- | ---------------------------------------------------------------------------------------------------------------------------------------------------- |
| `texture`    | no       | `namespace:textures/entity/<file>.png` | none       | A skin of its own, laid out the same way the entity it copies is                                                                                     |
| `leftHanded` | no       | boolean                                | `false`    | `true`: holds its weapon in the other hand. `false`: it does not                                                                                     |
| `glowing`    | no       | boolean                                | `false`    | `true`: outlined through walls. `false`: it is not                                                                                                   |
| `invisible`  | no       | boolean                                | `false`    | `true`: not drawn, though its gear still is. `false`: it is drawn                                                                                    |
| `scale`      | no       | float                                  | `1.0`      | How big it is drawn, and how big its hitbox is                                                                                                       |
| `angryScale` | no       | float                                  | `scale`    | The size it swells to while it has something to attack, and for three seconds after it loses one                                                     |
| `width`      | no       | float                                  | the base's | Its hitbox across, before `scale` is applied                                                                                                         |
| `height`     | no       | float                                  | the base's | Its hitbox up, before `scale` is applied                                                                                                             |
| `bright`     | no       | boolean                                | `false`    | `true`: drawn at full light wherever it stands, as if in noon sun, so it is never dimmed by night, shade or a cave. `false`: the usual light applies |
| `hideArmor`  | no       | boolean                                | `false`    | `true`: wears its armor without it being drawn. `false`: its armor is drawn                                                                          |
| `hideHeld`   | no       | boolean                                | `false`    | `true`: the same for whatever it is holding. `false`: it is drawn                                                                                    |
| `tint`       | no       | hex color                              | none       | Colors the entity as it is drawn                                                                                                                     |
| `tintParts`  | no       | list of `body`, `armor`, `held`        | `["body"]` | Which parts the tint reaches                                                                                                                         |

`scale` changes both the model and the hitbox on both sides, so what you see is what you can hit. A creature that changes its own size, an animal growing up or a zombie that is a child, is scaled around whatever size it has chosen, so the two do not fight. `angryScale` swells it while it has a target and returns it to `scale` when it loses one. Since the client is never told what a creature is hunting, the sprinting flag carries that news across, it is set on a variant that uses `angryScale` and on nothing else, so a mod reading sprinting on your variants will see it change. Growing inside a low ceiling is possible, the same way a slime growing is, so keep the difference modest.

A `texture` is bound in place of the one the entity would normally use, whatever renderer it inherits, so it works for modded entities as well as vanilla ones. It has to match the model it is drawn on, since the model is the base entity's, a skin, not a new shape. Layers keep their own textures, so armor still looks like armor on a reskinned zombie.

Armor is only ever drawn on an entity whose renderer has an armor layer, which means the humanoid mobs and villagers. A variant of a cow or a spider can carry armor and gets its protection, but nothing draws it, so `armor` under `attributes` is usually the tidier way to make such a creature tough. `hideArmor` is for the other case: a humanoid that should keep the armor in its slots, for the protection or for a mod that reads them, without it being seen.

### Its sounds

*entity variants*

| Key           | Required | Value   | Default    | What it does                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| ------------- | -------- | ------- | ---------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `sounds`      | no       | object  | the base's | `ambient`, `hurt` and `death`, each a registered sound event, and a 1.12.2 name still reads, see [sound names](11-reference.md#value-lists). Three more it has no base sound for: `target` is played once each time it takes a target, and `explode` is what its blast sounds like, whether it blows itself up with `explodes` or throws TNT with `throws`. `throw` plays as it throws anything with `throws`, in place of the snowball throw, or of the fuse hiss for TNT. `targetVaries` shifts each `target` play up or down by a random amount within that many semitones, so `3` wanders a quarter octave either way; `0` plays it as it is. The blast sound goes out in place of the game's own |
| `soundVolume` | no       | number  | `1.0`      | How loud those sounds are                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `soundPitch`  | no       | number  | `1.0`      | How high they play. Under 1 is deeper, over 1 is squeakier                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `silent`      | no       | boolean | `false`    | `true`: makes no sound. `false`: it makes its usual sounds                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |

### Health, damage and effects

*entity variants*

| Key                 | Required | Value                                           | Default         | What it does                                                                                                                                                                                                                                                                          |
| ------------------- | -------- | ----------------------------------------------- | --------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `immuneTo`          | no       | list of damage types                            | none            | Damage it shrugs off, by the names 1.12.2 used, `fall`, `drown`, `explosion`, `explosion.player`, `magic`, `indirectMagic`, `mob`, `player`, `inWall` and the rest, or by a damage type id. See [damage types](11-reference.md#value-lists)                                           |
| `fallDamage`        | no       | float                                           | `1.0`           | Multiplies the damage a fall does. `0` takes fall damage away                                                                                                                                                                                                                         |
| `absorption`        | no       | float                                           | `0`             | Extra hearts on top of its health                                                                                                                                                                                                                                                     |
| `creatureAttribute` | no       | `undefined`, `undead`, `arthropod` or `illager` | the base's      | What it counts as, so Smite and healing potions treat it accordingly                                                                                                                                                                                                                  |
| `effects`           | no       | list of objects                                 | none            | Effects it always has: `{ "potion": "minecraft:strength", "amplifier": 1 }`                                                                                                                                                                                                           |
| `fireproof`         | no       | boolean                                         | `false`         | `true`: never catches fire at all, so it is never hurt by fire or lava and never burns in daylight. `false`: it can catch fire                                                                                                                                                        |
| `invulnerable`      | no       | boolean                                         | `false`         | `true`: takes no damage from anything but the void and creative. `false`: it takes damage as normal                                                                                                                                                                                   |
| `attributes`        | no       | object                                          | none            | `maxHealth`, `movementSpeed`, `attackDamage`, `attackSpeed`, `knockbackResistance`, `followRange`, `armor`. An attribute the entity does not normally have is given to it. `attackSpeed` is blows a second for a melee fighter, `1` as the game has it, so `2` strikes twice as often |
| `hurtResistance`    | no       | int, ticks                                      | the game's `20` | How long after a hit it cannot be hurt again. Blows faster than half of this are lost, so a fast attacker wants a target with less                                                                                                                                                    |
| `ignoresEffects`    | no       | list of effect names                            | none            | Effects that never take on it, whoever or whatever applies them: a hit, a splash, a beacon, an arrow, `/effect`. `all` refuses every effect, so a variant starts as a blank slate. Its own `effects` are still put on it                                                              |

### Movement

*entity variants*

| Key              | Required | Value         | Default    | What it does                                                                                                                                                                                                                                                                                                                    |
| ---------------- | -------- | ------------- | ---------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `jumpMultiplier` | no       | float         | `1.0`      | Multiplies the speed of its jump. Height grows faster than the value, so `2.0` jumps about three and a half times as high as the entity it copies, and `0.5` about a third as high                                                                                                                                              |
| `maxFallHeight`  | no       | int           | the base's | How far it will drop while pathing                                                                                                                                                                                                                                                                                              |
| `noAI`           | no       | boolean       | `false`    | `true`: stands where it is put and does nothing. `false`: it acts as normal                                                                                                                                                                                                                                                     |
| `leashable`      | no       | boolean       | `false`    | `true`: can be led on a lead, even if the entity it copies never could. `false`: it can be led only if the entity it copies could be                                                                                                                                                                                            |
| `steerable`      | no       | boolean       | `false`    | `true`: can be steered while ridden. `false`: it cannot                                                                                                                                                                                                                                                                         |
| `pathPriorities` | no       | object        | none       | What it will walk through, as `WATER`, `LAVA`, `DANGER_FIRE`, `DOOR_WOOD_CLOSED` and the rest of the game's path types, each a number where a negative means never. The 1.12.2 `DANGER_CACTUS` and `DAMAGE_CACTUS` are read as `DANGER_OTHER` and `DAMAGE_OTHER`, where this version files cactus along with sweet berry bushes |
| `stepHeight`     | no       | float, blocks | the base's | How high a ledge it walks up without jumping                                                                                                                                                                                                                                                                                    |
| `climbs`         | no       | boolean       | the base's | `true`: it climbs any wall it walks into, the way a spider does, whatever its base. `false`: it climbs nothing, not even a ladder, and a spider stays on the ground                                                                                                                                                             |
| `teleports`      | no       | boolean       | `true`     | Whether an enderman or a shulker may teleport. `true`: it may. `false`: it stays where it stands, in daylight and in water too                                                                                                                                                                                                  |
| `walks`          | no       | boolean       | `false`    | `true`: a rabbit walks the way other animals do instead of moving in hops. `false`: it moves in hops. Only a rabbit reads it                                                                                                                                                                                                    |

### Water

*entity variants*

| Key                  | Required | Value   | Default | What it does                                                                                                                                                                                                                                                           |
| -------------------- | -------- | ------- | ------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `breathesUnderwater` | no       | boolean | `false` | `true`: never drowns, and sinks to walk the bottom rather than swimming for the surface. It still finds its way about on the ground, so deep water it cannot walk out of will hold it. `false`: it does not                                                            |
| `swims`              | no       | boolean | `false` | `true`: moves through water the way a squid or a guardian does, and never drowns. It finds its way through water rather than over ground, so it belongs in water and is stranded out of it. `false`: it does not                                                       |
| `amphibious`         | no       | boolean | `false` | `true`: walks on land and swims properly in water, changing how it finds its way as it enters and leaves the water. It never drowns. Whatever it was chasing is forgotten at the water's edge, so it hesitates for a moment each time it crosses. `false`: it does not |
| `waterSlowdown`      | no       | float   | `0.8`   | How much water slows it. Higher is faster                                                                                                                                                                                                                              |

### Fighting

*entity variants*

| Key             | Required | Value                | Default           | What it does                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| --------------- | -------- | -------------------- | ----------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `hostile`       | no       | boolean              | `false`           | `true`: attacks what it can reach, and fights back when hurt. A hostile variant counts as a monster to the game whatever its base, so the monster cap holds it. Peaceful clears it only when its base is a monster; any other base stays, unable to hurt a player there. It drops the animal tasks its base came with, breeding, being tempted, following a parent, an owner or its own kind, sitting. `false`: it does not attack what it can reach |
| `targets`       | no       | list of entity names | the player        | What it goes looking for while hostile. `minecraft:player` is understood even though the player is not a registered entity                                                                                                                                                                                                                                                                                                                           |
| `attackReach`   | no       | float, blocks        | its size          | How far a melee blow reaches. The game reaches twice the width, which is why a scaled-up creature hits from further away; this sets it outright                                                                                                                                                                                                                                                                                                      |
| `knockback`     | no       | float                | the base's, `0.4` | How hard its blows shove. `0` shoves not at all                                                                                                                                                                                                                                                                                                                                                                                                      |
| `hitEffects`    | no       | boolean              | `true`            | Whether it puts on whatever it hits the effect the entity it copies does: a wither skeleton's wither, a cave spider's poison, a husk's hunger. `true`: it does. `false`: it hits for damage alone                                                                                                                                                                                                                                                    |
| `hitFire`       | no       | boolean              | `true`            | Whether it sets alight whatever it hits when the entity it copies would: a burning zombie, a blaze's fireball. `true`: it does. `false`: nothing it does starts a fire on its target                                                                                                                                                                                                                                                                 |
| `passive`       | no       | boolean              | `false`           | `true`: stops it attacking anything, however it normally behaves. `false`: it attacks as it normally does                                                                                                                                                                                                                                                                                                                                            |
| `threatLeast`   | no       | int                  | `0`               | The lowest threat band a player or other carrier within 128 blocks must stand in before the variant spawns naturally. `0` spawns as usual                                                                                                                                                                                                                                                                                                            |
| `threatHostile` | no       | int                  | `0`               | The lowest threat band a player must stand in before the variant goes after them on its own. Below it the variant is docile toward that player, though it still fights back when hit. `0` attacks as usual                                                                                                                                                                                                                                           |

`hostile` also takes away the behavior that made the creature run: an animal that avoided players or panicked when hurt does neither once it is hostile, since otherwise it would flee the thing it is meant to be attacking. It needs an entity that walks the ground, since it uses the same attack behavior vanilla gives its own mobs. A flying or swimming base is logged and left alone. `passive` works more widely, but only reaches behavior built the way vanilla builds it, a mod whose hostility is written into its own tick or damage code is not something a pack can talk out of.

### Gear, drops and experience

*entity variants*

| Key                  | Required | Value                       | Default    | What it does                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| -------------------- | -------- | --------------------------- | ---------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `lootTable`          | no       | `namespace:entities/<name>` | the base's | What it drops. Without this it drops whatever the entity it copies drops                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `experience`         | no       | int                         | the base's | How much experience it drops                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `collectsExperience` | no       | boolean                     | `false`    | `true`: gathers experience the way a player does: orbs within eight blocks drift to it and are taken on touch, Mending on its gear is repaired first, and the points build levels on the player's own curve, kept on the mob through a save. What it kills drops its experience as if a player had made the kill, a block its `digs` task breaks drops the block's own experience, and a `block_drops` experience roll lands for it too. On death it drops seven per level up to a hundred, unless `keepInventory` is `true`. Objectives with the `xp` or `level` criterion carry its total and level on a row named by its UUID, so a function reads them with `execute if score` or a `scores={<objective>=N..}` selector. It spends its levels on anvil work the way a player does, see [Anvil work](04-crafting-loot-and-trade.md#anvil-work). `false`: it does not gather experience |
| `dropChance`         | no       | 0 to 1                      | `0`        | How likely each piece of equipment is to drop                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `picksUpLoot`        | no       | boolean                     | `false`    | `true`: picks up what it walks over. `false`: it does not                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `equipment`          | no       | object                      | none       | `mainhand`, `offhand`, `head`, `chest`, `legs`, `feet`, each an item name                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |

A variant drops whatever the entity it copies drops, because the loot table is fixed in that entity's own code rather than looked up by name. `lootTable` points it at a table of your own, which you then supply at `loot_tables/entities/<name>.json` like any other.

### Special behaviors

*entity variants*

| Key                | Required | Value        | Default                 | What it does                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| ------------------ | -------- | ------------ | ----------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `digs`             | no       | boolean      | `false`                 | `true`: digs through whatever stands between it and its target, with the tool in its hand: a shovel through dirt, sand and gravel, a pickaxe through stone, an axe through wood, and only what that tool's material can break, so a wooden pickaxe never opens iron ore and nothing opens obsidian short of diamond. A block takes as long as it would for a player with that tool, drops what it would, and wears the tool. Give it the tool with `equipment`; bare-handed it digs nothing, and it digs nothing where `mobGriefing` is `false`. It never looks for a way around: with a target it walks straight at it and digs whatever stands in the way, and where the tool cannot open the block it stands and pushes. Needs `hostile`. It takes its targets without needing to see them, since what it digs toward is by nature behind something. `false`: it does not dig |
| `fleesLight`       | no       | 0 to 15      | `0`                     | Runs to a darker spot whenever the light where it stands is at or above this level, daylight included. A torch gives 14 next to it and loses one a block. `0` never flees light. With no darker spot in reach it stays where it is                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `followsPlayers`   | no       | int, blocks  | `0`                     | Walks after the nearest player in survival or adventure within its follow range and stops that many blocks short, watching them. With `fleesLight` it waits at the edge of the light rather than walking in. It stops following once it has a target to fight. `0` never follows                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `teleportsWhenHit` | no       | int, blocks  | `0`                     | Cannot be hurt: every hit, fire, fall or other harm does nothing. When something strikes it, it teleports up to that many blocks away. Only `/kill` and the void remove it. Works whatever `teleports` says. `0` turns it off                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `pulls`            | no       | boolean      | `false`                 | `true`: throws a hand at a player between 4 blocks and its follow range that it can see. A hand that lands pulls the player toward it and does no damage; one that hits a block is gone. It aims at its target, or without one at the player it follows, so it needs `hostile` or `followsPlayers`. `false`: it does not throw hands                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `pullReload`       | no       | int, seconds | `5`                     | Time between hands                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `pullPower`        | no       | float        | `1.0`                   | How hard a hand pulls. At `1.0` a player ten blocks off lands about at its feet; a pull never causes fall damage                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `pullItem`         | no       | item id      | `minecraft:ender_pearl` | The item drawn as the flying hand. Give the pack an item with a hand texture and name it here                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `throws`           | no       | boolean      | `false`                 | `true`: throws what it holds at its target from a distance, and if that is TNT it lights it and backs off. Needs `hostile`. `false`: it does not throw                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `throwAmmo`        | no       | int          | none                    | How many it has to throw. Left out, it never runs short                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `throwReload`      | no       | int, seconds | `explosionFuse` ticks   | How long its hand stays empty before it draws another, in seconds. Unset, it waits as many ticks as `explosionFuse` (30 ticks, 1.5 seconds, unless that is set)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `throwRetreat`     | no       | int, seconds | `explosionFuse` ticks   | How long it keeps away after a throw before turning back, in seconds. Unset, it keeps away as many ticks as `explosionFuse` (30 ticks, 1.5 seconds, unless that is set)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `throwPower`       | no       | float        | `1.0`                   | How hard it throws. Doubling it roughly doubles the reach                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `throwArc`         | no       | float        | `0.35`                  | How high it lobs. Higher hangs longer, near zero is a flat hurl, below zero throws downward                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `throwReturns`     | no       | boolean      | `false`                 | `true`: what it throws flies like a trident: it hits for the variant's `attackDamage`, or 8 on a base without one, then flies back into its hand the way Loyalty brings a trident back. It is never used up and is aimed at the target the way a skeleton aims, faster with `throwPower` and with less spread on harder difficulties, and the thrower stands its ground while it flies, so `throwAmmo`, `throwReload`, `throwRetreat` and `throwArc` do not apply to it. TNT is thrown as ever. `false`: the thrown item is not returned                                                                                                                                                                                                                                                                                                                                         |
| `explodes`         | no       | boolean      | `false`                 | `true`: blows itself up next to its target, like a creeper. Needs `hostile`. `false`: it does not blow up                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `explosionPower`   | no       | number       | `3.0`                   | How big the blast is. A creeper is 3, TNT is 4. On a creeper or ghast base, writing this or `explosionFuse` also sets the base's own blast without `explodes`: a creeper's blast size and fuse, a ghast's fireball, each in whole numbers, so a ghast given only `explosionFuse` blasts at 3 rather than its own 1                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `explosionFuse`    | no       | int, ticks   | `30`                    | How long it hisses before going off, and a creeper base's own fuse                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `explosionFire`    | no       | boolean      | `false`                 | `true`: leaves fires behind. `false`: it does not                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `charges`          | no       | boolean      | `false`                 | `true`: rushes its target from a distance and hits with a heavy knockback on contact, the way a ravager does, then rests before the next run. Needs `hostile`. `false`: it does not charge                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `pounces`          | no       | boolean      | `false`                 | `true`: crouches, then leaps onto its target in an arc and strikes on landing, the way a fox does. Needs `hostile`. `false`: it does not pounce                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `sniffs`           | no       | int, blocks  | `0`                     | Hears players moving within that many blocks, walls or not, and walks to where it heard them; a sneaking or standing player is not heard, and one it then sees becomes its target. `0` does not listen. Needs `hostile`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `fleesWhenHurt`    | no       | 0.0 to 1.0   | `0`                     | Breaks off and runs from whoever it is fighting while its health is under that fraction, and comes back once above it. `0` never flees. Needs `hostile`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `sleepsByDay`      | no       | boolean      | `false`                 | `true`: finds shade by day and stands still there until night or until something attacks it. While it rests it lies on its side. `false`: it does not rest by day                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `home`             | no       | int, blocks  | `0`                     | Keeps to that many blocks around the spot it first stood on, wandering inside it and walking back when it strays. `0` roams freely                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `patrols`          | no       | boolean      | `false`                 | `true`: walks the land in long legs with others of its kind following a leader, the way a pillager patrol does. A group that spawns together picks one leader; the rest keep within a few blocks of it, and when the leader takes a target they all do. A follower that loses its leader takes the lead itself. Needs `hostile`. `false`: it does not patrol                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `swoops`           | no       | boolean      | `false`                 | `true`: circles above its target and dives through it, striking on the pass, the way a phantom does. The variant is given a flying helper, so it flies while it hunts and settles to the ground when idle; it needs a base that is a creature, a parrot for one, and a bat is not. Needs `hostile`. `false`: it does not swoop                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `gusts`            | no       | boolean      | `false`                 | `true`: winds up and lets loose a blast of wind at its target from a distance, throwing everything near the target back and up, the way a breeze's wind charge does. Needs `hostile`. `false`: it does not gust                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `gustPower`        | no       | float        | `1.5`                   | How hard a gust throws. A hit from a mob is 0.4, a strong knockback enchantment about 1                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |

**A shadow.** The four keys together make a creature of the dark: it keeps to unlit ground, stalks the nearest player from a few blocks away, slips off whenever it is struck, and drags a player who strays near the light back into the dark. None of them needs `hostile`; add it, and `attackDamage`, for one that also bites. The `throw` sound in `sounds` plays with each hand.

```json
{
  "base": "minecraft:zombie",
  "name": "Shadow",
  "texture": "examplepack:textures/entity/shadow.png",
  "attributes": { "movementSpeed": 0.3, "followRange": 24.0 },
  "fleesLight": 8,
  "followsPlayers": 6,
  "teleportsWhenHit": 12,
  "pulls": true,
  "pullReload": 6,
  "pullPower": 1.0,
  "pullItem": "examplepack:shadow_hand",
  "sounds": { "throw": "minecraft:entity.ender_dragon.flap" },
  "spawns": [ { "creatureType": "monster", "weight": 20, "min": 1, "max": 1 } ],
  "biomes": [ "minecraft:plains" ]
}
```

**Throwing instead of charging.** `explodes` sends a creature in to blow itself up. `throws` is the other temperament: it keeps its distance, throws whatever is in its main hand at what it is fighting, and if that happens to be TNT it lights it, throws it, and backs away while it burns.

```json
{
  "hostile": true,
  "throws": true,
  "explosionFuse": 50,
  "equipment": { "mainhand": "minecraft:tnt" }
}
```

Throwing empties its hand, because it threw the thing. It then keeps away for `throwRetreat`, draws another after `throwReload`, and turns back to its target: a loop of lob, fall back, reload, close in. Give it a `throwAmmo` and that loop ends when the count runs out, its hand staying empty for good and its ordinary attack taking over. Leave `throwAmmo` out and it never runs short.

The count is written into the creature, so it does not refill because a chunk was unloaded and loaded again. Anything that is not TNT flies as an item and lands, which makes a sapper flinging rocks or rotten flesh as easy as one flinging explosives.

`explosionFuse` remains the fuse on the thrown TNT, and stands in for either timer you leave out, so a variant written before these keys behaves exactly as it did.

How the throw itself flies is `throwPower` and `throwArc`. The first is a multiplier on the shove, and since the shove already grows with distance, raising it lengthens the reach without changing how long the throw hangs in the air. The second is the lift, and it changes the shape: high and it lobs over a wall and takes its time, near zero and it is hurled flat and lands almost at once, below zero and it is thrown down at something beneath. Both leave the fuse alone, so a lobbed charge and a flat one go off the same number of seconds after leaving the hand, which is what decides whether one bursts overhead or lands first and waits. How far it will throw from is its `followRange`, and it closes as usual once you are nearer than three blocks, so it is dangerous at range and ordinary in your face.

#### A shadow hand

`shadowHand` gives the hand its own clock and rules: the creature needs no target and no player to follow, only a player standing in the light near it. Here it throws about twice as often as the default and pins the screen with a hand texture for two seconds.

```json
{
  "entity": "minecraft:zombie",
  "name": "Lurker",
  "texture": "examplepack:textures/entity/lurker.png",
  "fleesLight": 8,
  "pullItem": "examplepack:shadow_hand",
  "shadowHand": { "reload": 100, "overlay": "examplepack:textures/gui/shadow_hand.png", "overlayTicks": 40 }
}
```

| Key                                  | Required | Value                       | Default | What it does                                                                                                                                                                                                                                                                                                                                                                                                                     |
| ------------------------------------ | -------- | --------------------------- | ------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `shadowHand`                         | no       | object                      | none    | A second kind of hand thrower. Once its reload is over, it has `chance` to throw at a player who is not in creative mode, within `search` blocks, who stands in light of at least `light`, is more than `minRange` and less than `maxRange` blocks off and in sight. The hand drops as it flies and yanks the player it hits toward the thrower. It needs neither `hostile` nor `followsPlayers`. `{}` takes every default below |
| `shadowHand.reloadSpread`            | no       | int, ticks                  | `32`    | A random delay of up to this many ticks added to each `reload`, so two of these creatures do not throw in step. `0` adds none                                                                                                                                                                                                                                                                                                    |
| `shadowHand.search`                  | no       | float, blocks               | `16`    | How far from the creature the search for a player reaches, as a box around it. Never below 1                                                                                                                                                                                                                                                                                                                                     |
| `shadowHand.minRange`                | no       | float, blocks               | `3`     | A player closer than this is never thrown at                                                                                                                                                                                                                                                                                                                                                                                     |
| `shadowHand.maxRange`                | no       | float, blocks               | `10`    | Throws only at a player closer than this. Never below `minRange`; past `search`, the search box is the limit                                                                                                                                                                                                                                                                                                                     |
| `shadowHand.inaccuracy`              | no       | float                       | `14`    | How far the hand strays from its aim. Never below 0                                                                                                                                                                                                                                                                                                                                                                              |
| `shadowHand.inaccuracyPerDifficulty` | no       | float                       | `4`     | Taken off `inaccuracy` for each difficulty step (Easy 1, Normal 2, Hard 3), never below 0                                                                                                                                                                                                                                                                                                                                        |
| `shadowHand.pull`                    | no       | float, 0 or more            | `0.31`  | How hard the hit yanks the player toward the thrower. Scales the sideways and forward push                                                                                                                                                                                                                                                                                                                                       |
| `shadowHand.overlay`                 | no       | `namespace:textures/...png` | none    | A hand texture drawn over the screen of the player it hits. Empty draws nothing                                                                                                                                                                                                                                                                                                                                                  |
| `shadowHand.overlayTicks`            | no       | int, ticks, 1 or more       | `60`    | How long `overlay` stays on the screen                                                                                                                                                                                                                                                                                                                                                                                           |

The `overlay` texture is drawn by the client, so a server-side pack that wants it needs the client to have the file.

## Tasks

*entity variants*

| Key     | Required | Value | Default | What it does                                                                                                                                                     |
| ------- | -------- | ----- | ------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `tasks` | no       | list  | none    | Any task the game has, added to the variant by name at a priority of your choosing, or taken away from what its base came with. Each entry takes the keys below. |

**Any task the game has.** The keys above are RDPL's own behaviors. `tasks` reaches past them to every task vanilla itself uses, on any base: an entry is an object naming the `task` and its `priority`, plus whatever that task reads; a name after a `-` drops every task of that kind the base came with. Priorities run 0 first, and vanilla keeps its own between 1 and 8, so a task at 0 wins over everything the base does and one at 9 only runs when nothing else wants to.

```json
{
  "entity": "minecraft:cow",
  "tasks": [
    "-wander",
    { "task": "avoidEntity", "priority": 3, "entity": "minecraft:player", "distance": 8, "speed": 1.0, "nearSpeed": 1.4 },
    { "task": "watchClosest", "priority": 6, "entity": "minecraft:wolf", "distance": 12 },
    { "task": "wanderAvoidWater", "priority": 7, "speed": 0.8 },
    { "task": "wander", "priority": 8, "speed": 1.0, "chance": 120 },
    { "task": "follow", "priority": 5, "speed": 1.0, "near": 3, "distance": 10 },
    { "task": "leapAtTarget", "priority": 1, "leap": 0.5 },
    { "task": "tempt", "priority": 4, "items": ["minecraft:wheat"], "speed": 1.2, "scared": false },
    { "task": "attackMelee", "priority": 2, "speed": 1.2, "memory": true },
    { "task": "openDoor", "priority": 6, "close": true },
    { "task": "moveThroughVillage", "priority": 5, "speed": 1.0, "nocturnal": true },
    { "task": "nearestAttackableTarget", "priority": 2, "entity": "minecraft:zombie", "sight": true, "nearby": false },
    { "task": "hurtByTarget", "priority": 1, "help": true }
  ]
}
```

The list is applied after `hostile`, `passive` and the behaviors above have done their work, so it has the last word. Tasks that move the body lock each other out: one only runs when nothing ahead of it in priority is moving the creature, and the attack a monster comes with sits at 2, so a leap or a flee on a zombie needs priority 1 or it never gets a turn; the spider and the wolf keep their leap ahead of their attack for the same reason. A task the base already runs is added a second time rather than replaced; drop the old one first. Some tasks only make sense on a base that has what they drive: a bow fight needs a base that shoots, sitting needs a base that can be tamed, and trading needs a villager. Ask for one on a base that cannot carry it and the log says which base it needs, and the variant does without it. Plain living entities take tasks too. A villager on this version runs on the game's brain rather than on tasks, so the villager rows below are refused under `tasks`; each points to the brain behavior that does the same job (see Brains below).

```json
{
  "entity": "minecraft:witch",
  "tasks": [
    { "task": "attackRanged", "priority": 2, "speed": 1.0, "cooldown": 30, "distance": 12 }
  ]
}
```

| Key           | Type               | Default          | What it does                                                                                                                                                                                                                                              |
| ------------- | ------------------ | ---------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `priority`    | int                | required         | Where it sits among the base's tasks. Lower runs first                                                                                                                                                                                                    |
| `speed`       | number             | the task's usual | How fast it moves while the task runs, as a multiplier on its walking speed                                                                                                                                                                               |
| `nearSpeed`   | number             | `1.2`            | `avoidEntity`: the multiplier once the thing it avoids is close                                                                                                                                                                                           |
| `distance`    | number, blocks     | the task's usual | How far it looks, follows, shoots or keeps away                                                                                                                                                                                                           |
| `near`        | number, blocks     | the task's usual | `follow`, `followOwner`, `followOwnerFlying`: how close it comes before it stops                                                                                                                                                                          |
| `chance`      | number             | the task's usual | `wander`: one roll in that many ticks; `wanderAvoidWater`: the odds, 0 to 1, that a wander step on land ignores the water rule and may pick a spot in water (`0.001` unless set); `watchClosest`, `watchClosest2`: the odds, 0 to 1, of looking each tick |
| `leap`        | number             | `0.4`            | `leapAtTarget`: how high the leap goes                                                                                                                                                                                                                    |
| `cooldown`    | int, ticks         | `20`             | `attackRanged`, `attackRangedBow`: ticks between shots                                                                                                                                                                                                    |
| `entity`      | entity name        | none             | Which entity the task looks for, avoids, watches or breeds with. `minecraft:player` is understood                                                                                                                                                         |
| `items`       | list of item names | none             | `tempt`: what a player holds out                                                                                                                                                                                                                          |
| `sight`       | boolean            | `true`           | `true`: `nearestAttackableTarget`, `targetNonTamed`: only what it can see. `false`: it may target what it cannot see                                                                                                                                      |
| `nearby`      | boolean            | `false`          | `true`: `nearestAttackableTarget`: only what is within its own follow range. `false`: it is not limited to its follow range                                                                                                                               |
| `help`        | boolean            | `false`          | `true`: `hurtByTarget`: others of its kind nearby join in. `false`: they do not                                                                                                                                                                           |
| `memory`      | boolean            | `false`          | `true`: `attackMelee`, `zombieAttack`: keeps after a target it lost sight of. `false`: it does not                                                                                                                                                        |
| `close`       | boolean            | `false`          | `true`: `openDoor`: closes the door behind it. `false`: it does not                                                                                                                                                                                       |
| `nocturnal`   | boolean            | `false`          | `true`: `moveThroughVillage`: only at night. `false`: it is not limited to night                                                                                                                                                                          |
| `scared`      | boolean            | `false`          | `true`: `tempt`: a player moving too fast breaks the spell. `false`: it does not                                                                                                                                                                          |
| `shoots`      | object             | none             | The shot `attackRanged` fires. Without the key, `attackRanged` shoots what its base shoots; with it and no `attackRanged` task, the log says so and nothing shoots                                                                                        |
| `chargeTicks` | int, ticks         | `0`              | Ticks it stands and charges before each shot, with `particles` at its eyes. `0`: it shoots at once                                                                                                                                                        |

The `List` column says where the task lives. `tasks` is what the creature does; `targets` is how it picks what to go after, and a target task without a matching attack does nothing on its own. `refused` marks a task that `tasks` does not take on this version.

| Task                      | Needs                          | List      | Reads                                      | What it does                                                                                           |
| ------------------------- | ------------------------------ | --------- | ------------------------------------------ | ------------------------------------------------------------------------------------------------------ |
| `attackMelee`             | a walking creature             | `tasks`   | `speed`, `memory`                          | Walks up to its target and hits it                                                                     |
| `attackRanged`            | a base that shoots             | `tasks`   | `speed`, `cooldown`, `distance`            | Keeps its distance and shoots whatever its base shoots                                                 |
| `attackRangedBow`         | a monster that shoots          | `tasks`   | `speed`, `cooldown`, `distance`            | The skeleton's bow fight: strafes, draws and looses                                                    |
| `avoidEntity`             | a walking creature             | `tasks`   | `entity`, `distance`, `speed`, `nearSpeed` | Runs from the named entity when it comes within `distance`                                             |
| `beg`                     | a wolf                         | `tasks`   | `distance`                                 | Begs from a player holding out food                                                                    |
| `breakDoor`               | any base                       | `tasks`   |                                            | Breaks the wooden doors in its way, on hard difficulty                                                 |
| `breathAir`               | a path-finding mob             | `tasks`   |                                            | Heads for air when its breath runs low                                                                 |
| `climbOnPowderedSnow`     | any base                       | `tasks`   |                                            | Climbs onto powdered snow instead of sinking into it                                                   |
| `creeperSwell`            | a creeper                      | `tasks`   |                                            | Hisses and goes off next to its target                                                                 |
| `defendVillage`           | an iron golem                  | `targets` |                                            | Goes after whoever attacked a villager                                                                 |
| `eatGrass`                | any base                       | `tasks`   |                                            | Eats grass, the way a sheep does                                                                       |
| `findEntityNearest`       | any base                       | `targets` | `entity`                                   | Targets the nearest of the named entity, the way a slime or ghast targets                              |
| `findEntityNearestPlayer` | any base                       | `targets` |                                            | Targets the nearest player it can reach                                                                |
| `fleeSun`                 | a walking creature             | `tasks`   | `speed`                                    | Looks for shade when the sun is on it                                                                  |
| `follow`                  | any base                       | `tasks`   | `speed`, `near`, `distance`                | Follows others of its own kind                                                                         |
| `followBoat`              | a path-finding mob             | `tasks`   |                                            | Follows a boat that floats near it                                                                     |
| `followOwner`             | a tameable base                | `tasks`   | `speed`, `near`, `distance`                | Follows its owner, and teleports after them when far behind                                            |
| `followOwnerFlying`       | a tameable base                | `tasks`   | `speed`, `near`, `distance`                | The same, flying                                                                                       |
| `followParent`            | an animal                      | `tasks`   | `speed`                                    | A child keeps close to a grown one of its kind                                                         |
| `harvestFarmland`         | a villager                     | refused   |                                            | Villagers think with brains: use the brain behavior `harvestFarmland`, activity `work`, farmers only   |
| `hurtByTarget`            | a walking creature             | `targets` | `help`                                     | Fights back at whatever hit it                                                                         |
| `landOnOwnersShoulder`    | a parrot                       | `tasks`   |                                            | Rides on its owner's shoulder                                                                          |
| `leapAtTarget`            | any base                       | `tasks`   | `leap`                                     | Leaps at its target from close by                                                                      |
| `llamaFollowCaravan`      | a llama                        | `tasks`   | `speed`                                    | Falls in behind a led llama                                                                            |
| `lookAtTradePlayer`       | a villager                     | `tasks`   |                                            | Faces the player it is trading with                                                                    |
| `lookAtVillager`          | an iron golem                  | `tasks`   |                                            | Now and then holds a poppy out to a villager and looks at it                                           |
| `lookIdle`                | any base                       | `tasks`   |                                            | Looks about now and then                                                                               |
| `mate`                    | an animal                      | `tasks`   | `speed`, `entity`                          | Breeds when in love, with its own kind or the `entity` named                                           |
| `moveBackToVillage`       | any base                       | `tasks`   | `speed`                                    | Walks back into the village when it strays out of it                                                   |
| `moveIndoors`             | a villager                     | refused   |                                            | Villagers think with brains: use the brain behavior `setClosestHomeAsWalkTarget` (alias `moveIndoors`) |
| `moveThroughVillage`      | a walking creature             | `tasks`   | `speed`, `nocturnal`                       | Walks the village paths from door to door                                                              |
| `moveTowardsRestriction`  | a walking creature             | `tasks`   | `speed`                                    | Walks back toward its home spot when it strays                                                         |
| `moveTowardsTarget`       | a walking creature             | `tasks`   | `speed`, `distance`                        | Closes in on a target that is far off                                                                  |
| `nearestAttackableTarget` | a walking creature             | `targets` | `entity`, `sight`, `nearby`                | Targets the nearest of the named entity                                                                |
| `ocelotAttack`            | any base                       | `tasks`   |                                            | The cat's stalk and pounce                                                                             |
| `ocelotSit`               | a cat                          | `tasks`   | `speed`                                    | Sits on chests, beds and lit furnaces. Tamed ocelots became cats, so this takes a cat base             |
| `openDoor`                | any base                       | `tasks`   | `close`                                    | Opens the wooden doors it walks through                                                                |
| `ownerHurtByTarget`       | a tameable base                | `targets` |                                            | Goes after whatever hit its owner                                                                      |
| `ownerHurtTarget`         | a tameable base                | `targets` |                                            | Goes after whatever its owner hit                                                                      |
| `panic`                   | a walking creature             | `tasks`   | `speed`                                    | Runs when hurt or on fire                                                                              |
| `play`                    | a villager                     | refused   |                                            | Villagers think with brains: use the brain behavior `playTagWithOtherKids` (alias `play`)              |
| `randomSwimming`          | any base                       | `tasks`   | `speed`, `chance`                          | Swims to a random spot in the water; `chance` is the interval                                          |
| `removeBlock`             | any base                       | `tasks`   | `speed`, `distance`                        | Breaks turtle eggs nearby; `distance` is the vertical search range                                     |
| `resetUniversalAnger`     | a neutral mob                  | `targets` | `help`                                     | Targets whatever has angered it; `help` alerts others of the same type                                 |
| `restrictSun`             | a walking creature             | `tasks`   |                                            | Keeps to the shade by day                                                                              |
| `runAroundLikeCrazy`      | a horse, donkey, mule or llama | `tasks`   | `speed`                                    | Bucks a rider it does not trust yet                                                                    |
| `sit`                     | a tameable base                | `tasks`   |                                            | Sits when told to                                                                                      |
| `skeletonRiders`          | a skeleton horse               | `tasks`   |                                            | Calls in skeleton riders when a player comes near, the trap horse                                      |
| `strollThroughVillage`    | any base                       | `tasks`   | `speed`                                    | Strolls along the village paths                                                                        |
| `swimming`                | any base                       | `tasks`   |                                            | Keeps its head above water                                                                             |
| `targetNonTamed`          | a tameable base                | `targets` | `entity`, `sight`                          | Targets the named entity while it is not yet tamed                                                     |
| `tempt`                   | a walking creature             | `tasks`   | `items`, `speed`, `scared`                 | Follows a player holding out one of the `items`                                                        |
| `tradePlayer`             | a villager                     | `tasks`   |                                            | Stands still while trading                                                                             |
| `tryFindWater`            | a path-finding mob             | `tasks`   |                                            | Looks for water to return to                                                                           |
| `useItem`                 | any base                       | `tasks`   | `items`, `nocturnal`                       | Uses the first of `items`, at night when `nocturnal` is true, otherwise by day                         |
| `villagerInteract`        | a villager                     | refused   |                                            | Villagers think with brains: use the brain behavior `tradeWithVillager` (alias `villagerInteract`)     |
| `villagerMate`            | a villager                     | refused   |                                            | Villagers think with brains: use the brain behavior `villagerMakeLove` (alias `villagerMate`)          |
| `wander`                  | a walking creature             | `tasks`   | `speed`, `chance`                          | Wanders about                                                                                          |
| `wanderAvoidWater`        | a walking creature             | `tasks`   | `speed`, `chance`                          | Wanders, keeping out of the water                                                                      |
| `wanderAvoidWaterFlying`  | a walking creature             | `tasks`   | `speed`                                    | Wanders in the air and perches in trees                                                                |
| `watchClosest`            | any base                       | `tasks`   | `entity`, `distance`, `chance`             | Looks at the nearest of the named entity, the player if none is named                                  |
| `watchClosest2`           | any base                       | `tasks`   | `entity`, `distance`, `chance`             | The same, kept up while another task runs                                                              |
| `zombieAttack`            | a zombie                       | `tasks`   | `speed`, `memory`                          | The zombie's attack, arms raised                                                                       |

### Brains

*entity variants*

Villagers, piglins, axolotls, frogs and a few other mobs think with the game's brain instead of goals. The `brain` key builds a brain for a new type or edits the brain a mob already has, in a variant or in an entity override. Example:

```json
{
  "entity": "minecraft:villager",
  "brain": {
    "memories": ["minecraft:mobs"],
    "sensors": ["minecraft:nearest_living_entities"],
    "activities": {
      "work": [
        "-harvestFarmland",
        { "task": "randomStroll", "priority": 5, "speed": 0.6 }
      ],
      "idle": [
        "-*",
        { "task": "setEntityLookTarget", "priority": 2, "entity": "minecraft:player", "distance": 6 },
        { "task": "villageBoundRandomStroll", "priority": 4, "speed": 0.5 }
      ]
    }
  }
}
```

A new type that thinks with a brain sets `ai`:

```json
{
  "kind": "mob", "ai": "brain", "hostile": true,
  "brain": {
    "sensors": ["minecraft:nearest_living_entities"],
    "activities": {
      "core": [
        { "task": "swim", "priority": 0 },
        { "task": "lookAtTargetSink", "priority": 1 },
        { "task": "moveToTargetSink", "priority": 2 }
      ],
      "idle": [
        { "task": "startAttacking", "priority": 0 },
        { "task": "randomStroll", "priority": 1, "speed": 0.8 }
      ],
      "fight": [
        { "task": "stopAttackingIfTargetInvalid", "priority": 0 },
        { "task": "setWalkTargetFromAttackTargetIfTargetOutOfReach", "priority": 1, "speed": 1.2 },
        { "task": "meleeAttack", "priority": 2, "cooldown": 20 }
      ]
    }
  }
}
```

| Key                           | Where                          | Value              | What it does                                                                                                                                                |
| ----------------------------- | ------------------------------ | ------------------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `ai`                          | entity type                    | `tasks` or `brain` | Which AI a new type thinks with. `tasks` is the default                                                                                                     |
| `brain`                       | entity type, variant, override | object             | The brain to build for a new type, or to edit on a mob that already has one. An override takes the object as it is, with no `add` and `remove` wrapper      |
| `brain.memories`              | the same                       | list of memory ids | Memories the brain keeps, added to the ones its behaviors and sensors need                                                                                  |
| `brain.sensors`               | the same                       | list of sensor ids | Sensors that fill memories each tick                                                                                                                        |
| `brain.activities`            | the same                       | object of lists    | An activity id and the behaviors it runs. Each entry has the shape of a task entry. On an existing mob, `"-name"` and `"-*"` remove (see below)             |
| `brain.activities.<a>[].task` | the same                       | behavior name      | A name from the behavior table below                                                                                                                        |
| `brain.activities.<a>[].runs` | the same                       | script name        | With `"task": "script"`: reserved. It is refused on this version, because there is no engine API for it yet; the log names the reserved name and its `runs` |

Ids and names without a namespace are taken as `minecraft:`. An entry takes the keys of a task entry: `task` and `priority`, both required, and `speed`, `distance`, `near`, `chance`, `cooldown`, `entity` and `items`, plus `runs`. Each behavior reads only some of them, as the table below shows; the rest are ignored. A name that is not in the table is an error and the entry is dropped.

**Memories and sensors.** A memory id is a registry id, and a few differ from what the game's own names suggest: the nearest living entities memory is `minecraft:mobs`, and the one holding only those it can see is `minecraft:visible_mobs`. The Memories column below uses the same ids, without the `minecraft:`. A behavior that needs a memory no sensor fills does nothing, so list the sensor that fills it. A memory a behavior in the lists reads is added by itself.

**A new type.** The whole brain is built from the lists. `core` is the core activity and `idle` the default one. Each time it picks an activity it takes the first of these that can run: `fight` while an attack target is remembered, then `rest` at night, then `idle`. A new type takes only `core`, `idle`, `fight` and `rest`; any other activity is an error. A type with no `ai` key keeps `tasks`, and a `brain` on it is ignored.

**A variant or an override.** An activity can be any registered activity id: `work`, `play`, `meet`, `panic`, `rest` and so on. If the mob's brain has no requirements for an activity, RDPL adds it with a warning, because the mob never enters it. RDPL edits the live brain in place and never rebuilds it. It applies its edits again whenever the game replaces the brain: when the mob loads, grows up or changes profession.

**Removing.** `"-name"` removes what RDPL itself added under that name, and the game's own top-level behaviors of that class. Behaviors nested inside a group, which is how the game keeps most of a villager's, are reached only by `"-*"`: it clears the activity, and the entries listed with it are then added. A removal that matches nothing logs a warning.

**Goals on a brain mob.** A goal under `tasks` on a mob with a brain still runs, with a warning once for each mob type and task. A goal that only jumps, looks or sets a target works. A goal that moves the mob fights the brain's own walking, so use a behavior from the table instead.

| Behavior                                          | Needs              | Reads                                                              | Memories                                                                                           | What it does                                                                                                                                                            |
| ------------------------------------------------- | ------------------ | ------------------------------------------------------------------ | -------------------------------------------------------------------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `swim`                                            | any mob            | `chance` (`0.8`)                                                   |                                                                                                    | While in water or lava, jumps each tick with that chance                                                                                                                |
| `lookAtTargetSink`                                | any mob            |                                                                    | `look_target`                                                                                      | Turns the head toward the look target for 45 to 90 ticks, and drops the target once it is no longer visible                                                             |
| `moveToTargetSink`                                | any mob            |                                                                    | `walk_target`, `cant_reach_walk_target_since`, `path`                                              | Finds a path to the walk target and follows it; it gives up on a target it cannot reach. Without it nothing in the brain moves the mob                                  |
| `interactWithDoor`                                | any mob            |                                                                    | `path`, `doors_to_close`, `mobs`                                                                   | While following a path, opens the doors on it and closes them again once it is past                                                                                     |
| `wakeUp`                                          | any mob            |                                                                    |                                                                                                    | Gets a sleeping mob out of bed when its brain is not in the rest activity                                                                                               |
| `updateActivityFromSchedule`                      | any mob            |                                                                    |                                                                                                    | Switches the activity to what the mob's schedule says for the time of day                                                                                               |
| `animalPanic`                                     | a walking creature | `speed` (`2.0`)                                                    | `is_panicking`, `hurt_by`, `walk_target`                                                           | Runs for 100 to 120 ticks after damage that causes panic, or while on fire, making for water if it can find some                                                        |
| `stopBeingAngryIfTargetDead`                      | any mob            |                                                                    | `angry_at`                                                                                         | Forgets the one it was angry at once that one is dead (a dead player only when the forgive dead players game rule is on)                                                |
| `randomStroll`                                    | a walking creature | `speed` (`1.0`)                                                    | `walk_target`                                                                                      | With no walk target, strolls to a random spot up to 10 blocks across and 7 up or down                                                                                   |
| `flyingRandomStroll`                              | a walking creature | `speed` (`1.0`)                                                    | `walk_target`                                                                                      | With no walk target, strolls to a random spot ahead of it in the air or water, up to 10 blocks across and 7 up or down                                                  |
| `randomSwim`                                      | a walking creature | `speed` (`1.0`)                                                    | `walk_target`                                                                                      | Swims to a random spot, only while in water                                                                                                                             |
| `villageBoundRandomStroll`                        | a walking creature | `speed` (`0.5`)                                                    | `walk_target`                                                                                      | Strolls up to 10 blocks across and 7 up or down; outside a village it leans toward the nearest one                                                                      |
| `insideBrownianWalk`                              | a walking creature | `speed` (`0.5`)                                                    | `walk_target`                                                                                      | Shuffles to a neighboring block while it cannot see the sky                                                                                                             |
| `tryFindWater`                                    | a walking creature | `distance` (`8`), `speed` (`1.0`)                                  | `attack_target`, `walk_target`, `look_target`                                                      | When out of water with no attack or walk target, walks to water within `distance`, the way an axolotl does                                                              |
| `moveToSkySeeingSpot`                             | a walking creature | `speed` (`0.5`)                                                    | `walk_target`                                                                                      | While it cannot see the sky, walks to a random spot within 10 blocks that can                                                                                           |
| `setEntityLookTarget`                             | any mob            | `entity` (player), `distance` (`8`)                                | `look_target`, `visible_mobs`                                                                      | Looks at the nearest visible entity of that type within `distance`                                                                                                      |
| `setWalkTargetFromLookTarget`                     | any mob            | `speed` (`0.5`), `near` (`2`)                                      | `walk_target`, `look_target`                                                                       | Walks toward whatever it is looking at, to within `near`                                                                                                                |
| `doNothing`                                       | any mob            |                                                                    |                                                                                                    | Does nothing for 30 to 60 ticks                                                                                                                                         |
| `jumpOnBed`                                       | any mob            | `speed` (`0.5`)                                                    | `nearest_bed`, `walk_target`                                                                       | A child walks to the nearest bed and jumps on it 3 to 6 times                                                                                                           |
| `babyFollowAdult`                                 | an ageable mob     | `speed` (`1.25`)                                                   | `nearest_visible_adult`, `look_target`, `walk_target`                                              | A child more than 5 blocks from the nearest visible adult, and within 17, walks to it                                                                                   |
| `animalMakeLove`                                  | an animal          | `entity` (its own type), `speed` (`1.0`)                           | `breed_target`, `visible_mobs`, `walk_target`, `look_target`, `is_panicking`                       | When in love and a partner of that type is too, walks to it and, 60 to 110 ticks later, breeds                                                                          |
| `goToWantedItem`                                  | any mob            | `speed` (`1.0`), `distance` (`9`)                                  | `look_target`, `walk_target`, `nearest_visible_wanted_item`, `item_pickup_cooldown_ticks`          | Walks to a wanted item it sees on the ground within `distance`                                                                                                          |
| `startAttacking`                                  | any mob            | `entity` (players)                                                 | `attack_target`, `cant_reach_walk_target_since`, `visible_mobs`                                    | With no attack target, picks the nearest visible one of that entity it can attack as its attack target                                                                  |
| `stopAttackingIfTargetInvalid`                    | any mob            |                                                                    | `attack_target`, `cant_reach_walk_target_since`                                                    | Drops a target that is dead, in another dimension, no longer attackable, or unreachable for over 200 ticks                                                              |
| `setWalkTargetFromAttackTargetIfTargetOutOfReach` | any mob            | `speed` (`1.0`)                                                    | `walk_target`, `look_target`, `attack_target`, `visible_mobs`                                      | Looks at the attack target and walks toward it; clears the walk target once the target is visible and in attack range                                                   |
| `meleeAttack`                                     | any mob            | `cooldown` (`20`)                                                  | `look_target`, `attack_target`, `attack_cooling_down`, `visible_mobs`                              | Hits a visible attack target in melee range, unless it holds a usable bow or crossbow, then waits `cooldown` ticks                                                      |
| `backUpIfTooClose`                                | any mob            | `distance` (`5`), `speed` (`0.75`)                                 | `walk_target`, `look_target`, `attack_target`, `visible_mobs`                                      | With no walk target, backs away while a visible attack target is closer than `distance`                                                                                 |
| `sleepInBed`                                      | any mob            |                                                                    | `home`, `last_woken`, `doors_to_close`, `mobs`                                                     | Sleeps in the bed its `home` memory names once within 2 blocks of it and the bed is free; it does not walk there, and it holds while the mob is in the rest activity    |
| `setClosestHomeAsWalkTarget`                      | a walking creature | `speed` (`0.5`)                                                    | `walk_target`, `home`                                                                              | With no walk target and no `home` memory, walks to the closest home point of interest within 48 blocks. Alias `moveIndoors`                                             |
| `locateHidingPlace`                               | any mob            | `distance` (`24`), `speed` (`0.7`), `near` (`1`)                   | `walk_target`, `home`, `hiding_place`, `path`, `look_target`, `breed_target`, `interaction_target` | Picks a home point nearby, or one within `distance`, or its `home`, as its hiding place and walks there, dropping its path and other targets                            |
| `interactWith`                                    | any mob            | `entity` (player), `distance` (`8`), `speed` (`0.5`), `near` (`2`) | `interaction_target`, `visible_mobs`, `look_target`, `walk_target`                                 | With no walk target, makes the nearest visible entity of that type within `distance` its interaction target, looks at it and walks to within `near`                     |
| `setLookAndInteract`                              | any mob            | `entity` (player), `distance` (`4`)                                | `look_target`, `interaction_target`, `visible_mobs`                                                | Looks at an entity of that type within `distance` and makes it its interaction target                                                                                   |
| `harvestFarmland`                                 | a villager         |                                                                    | `look_target`, `walk_target`, `secondary_job_site`                                                 | A farmer, when mob griefing is allowed, breaks a ripe crop within one block and plants seeds on bare farmland. Activity `work`, farmers only                            |
| `useBonemeal`                                     | a villager         |                                                                    | `look_target`, `walk_target`                                                                       | With bone meal in its inventory, uses it on an unripe crop within one block                                                                                             |
| `showTradesToPlayer`                              | a villager         |                                                                    | `interaction_target`, `look_target`                                                                | An adult holds up what it sells while facing the player who is its interaction target                                                                                   |
| `playTagWithOtherKids`                            | a walking creature |                                                                    | `visible_villager_babies`, `walk_target`, `look_target`, `interaction_target`                      | With no walk target, a child chases another visible village child, or runs from one chasing it, within the village. Alias `play`                                        |
| `tradeWithVillager`                               | a villager         |                                                                    | `interaction_target`, `visible_mobs`                                                               | Faces another villager that is its interaction target, shares gossip with it and throws it spare food, wheat or items its profession asks for. Alias `villagerInteract` |
| `villagerMakeLove`                                | a villager         |                                                                    | `breed_target`, `visible_mobs`, `home`                                                             | Faces its breed target for about 275 to 325 ticks, then has a child if it can take a vacant bed. Alias `villagerMate`                                                   |
| `script`                                          | any mob            | `runs`                                                             |                                                                                                    | Reserved. Refused on this version: the log names the reserved name and its `runs`, and the entry is dropped                                                             |

A behavior asked for on a mob that is not what its Needs column says is skipped with an error in the log, in the form "asks for the behavior X, which needs a villager; minecraft:cow is not one". The rest of the activity is still applied.

### Spawning and despawning

*entity variants*

| Key                 | Required | Value               | Default     | What it does                                                                                                                                                                                                                                                                                                                        |
| ------------------- | -------- | ------------------- | ----------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `despawns`          | no       | boolean             | `true`      | `true`: it is cleared away as normal. `false`: it stays even when it would normally be cleared away                                                                                                                                                                                                                                 |
| `despawnAfter`      | no       | int, seconds        | none        | It goes quietly once it has been in the world this long, however far away anyone is                                                                                                                                                                                                                                                 |
| `leash`             | no       | `drop` or `delete`  | `drop`      | What happens to a lead on a creature that `despawnAfter` takes away. `drop`: the lead drops as an item. `delete`: the lead is gone with it, no item                                                                                                                                                                                 |
| `persistent`        | no       | boolean             | `false`     | `true`: never despawns. `false`: it despawns as normal                                                                                                                                                                                                                                                                              |
| `ignoresSpawnRules` | no       | boolean             | `false`     | `true`: spawns wherever it is put, ignoring the rules it inherited. `false`: the rules it inherited apply                                                                                                                                                                                                                           |
| `spawns`            | no       | list of objects     | none        | `creatureType`, `weight`, `min` and `max`, the same shape a biome uses; `weight` defaults to 8, `min` to 1 and `max` to 4. `creatureType` is one of the [creature types](11-reference.md#value-lists), `creature` when left out, and picks the spawn list the entry joins; an entry with a type the game does not know adds nothing |
| `biomes`            | no       | list of biome names | every biome | Where those spawns are added, by biome id or by the name 1.12.2 showed for a vanilla biome, such as `Extreme Hills`. With neither this nor `biomeTypes`, every biome takes them, the Nether and the End included, and a biome both lists match takes each spawn once                                                                |
| `biomeTypes`        | no       | list of biome types | none        | The same, by type word                                                                                                                                                                                                                                                                                                              |

**A creature with a shelf life.** `despawnAfter` counts in seconds from the moment a creature first enters the world and takes it away quietly when the time is up: no death, no drops, no sound, exactly as if it had wandered off and been cleared. The clock is written into the creature itself, so it keeps running across a save and reload rather than starting over each time a chunk comes back.

It is its own thing, not a nudge to the rules `despawns` and `persistent` govern. Those two decide whether the game may clear a creature away for being far from anybody; this one is a promise that it goes at a set time regardless. A creature can be `persistent` and still have a shelf life, which is what you want for something summoned for a fight or an event that should not outlive it.

The clock runs on world time, so it pauses when nobody is playing and it does not count the minutes a chunk spent unloaded.

### Spawn conditions

*entity variants*

```json
{
  "dimensions": ["minecraft:the_nether"],
  "structures": ["minecraft:fortress"],
  "radius": 32,
  "timeFrom": 13000,
  "timeTo": 23000,
  "dayAtLeast": 3,
  "advancement": "minecraft:story/mine_stone",
  "team": "miners",
  "objective": "kills",
  "scoreAtLeast": 5
}
```

| Key                         | Required | Value                 | Default         | What it does                                                                                                                                                                                                                                                                                                          |
| --------------------------- | -------- | --------------------- | --------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `dimensions`                | no       | list of dimension ids | every dimension | The dimensions it may spawn in on its own, such as `minecraft:the_nether`; an id with no namespace is read as `minecraft:`                                                                                                                                                                                            |
| `structures`                | no       | list                  | none            | Where it may spawn on its own: structure ids such as `minecraft:fortress`, or `#tag` for a structure tag such as `#minecraft:village`, which count while the spawn point is inside a piece of one; or the name of a structure a pack places through `structures`, which counts within `radius` of where it was placed |
| `radius`                    | no       | int                   | `32`            | How close counts as inside a pack's own structure                                                                                                                                                                                                                                                                     |
| `timeFrom`, `timeTo`        | no       | int, ticks            | none            | The window of the day clock it may spawn in, which may run past midnight, such as `13000` to `1000`. Both are needed                                                                                                                                                                                                  |
| `dayAtLeast`                | no       | int                   | none            | The day number from which it may spawn                                                                                                                                                                                                                                                                                |
| `moonPhases`                | no       | list of ints, 0 to 7  | none            | It spawns only in these moon phases, read from the world time. `0` is the full moon and `4` the new moon, as `rdpl.level.getMoonPhase()` returns                                                                                                                                                                      |
| `advancement`               | no       | `namespace:path`      | none            | It spawns only while a player within 128 blocks has this advancement                                                                                                                                                                                                                                                  |
| `notTeam`                   | no       | text or list          | none            | It spawns only while the player is on none of these scoreboard teams                                                                                                                                                                                                                                                  |
| `anyTeam`                   | no       | boolean               | `false`         | `true`: it spawns only while the player is on some scoreboard team                                                                                                                                                                                                                                                    |
| `team`                      | no       | text                  | none            | It spawns only while a player within 128 blocks is on this scoreboard team                                                                                                                                                                                                                                            |
| `scoreOf`                   | no       | `player` or `team`    | `player`        | Whose row `objective` reads: the player's own, or the row of the player's team                                                                                                                                                                                                                                        |
| `objective`, `scoreAtLeast` | no       | text, int             | none            | It spawns only while a player within 128 blocks has at least this score in the objective. Both are needed                                                                                                                                                                                                             |

A variant that sets none of these spawns as before, and one that sets several spawns only where and when all of them hold. They hold back natural spawns, the ones a chunk makes as it generates included; an egg, `/summon`, a spawner and `becomes` are not held back. `advancement`, `team`, `objective` and `scoreAtLeast` are judged together for each player within 128 blocks of the spawn point, spectators left out, so one player has to meet all of them, and with nobody that near a variant that sets any of them does not spawn.

### Spawn locks

*entity variants*

`<namespace>/spawn_locks/*.json`

The file name is yours to choose, only the folder is read, and several files stack. Holds back the natural spawns of the mobs it names until the same kind of conditions that variants use hold, so any mob can be gated without a variant file.

```json
{
  "entities": ["minecraft:blaze", "mymod:thing"],
  "dimensions": ["minecraft:the_nether"],
  "structures": ["minecraft:fortress"],
  "radius": 32,
  "timeFrom": 13000,
  "timeTo": 23000,
  "dayAtLeast": 3,
  "objective": "kills",
  "scoreAtLeast": 5,
  "advancement": "minecraft:story/enter_the_nether"
}
```

| Key                                                                                                                          | Required | Value                         | Default | What it does                                                                                                                                                                |
| ---------------------------------------------------------------------------------------------------------------------------- | -------- | ----------------------------- | ------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `entities`                                                                                                                   | yes      | list of entity names or kinds | none    | The mobs to hold back: ids such as `minecraft:blaze`, or a kind, `#monster`, `#creature`, `#ambient` or `#water_creature`. A file without it is skipped and the log says so |
| `dimensions`, `structures`, `radius`, `timeFrom`, `timeTo`, `dayAtLeast`, `advancement`, `team`, `objective`, `scoreAtLeast` | no       | as in Spawn conditions        | none    | The same keys with the same meaning as under Spawn conditions. A file that sets none of them is skipped and the log says so                                                 |

A mob named in several files, or in a variant too, spawns only where and when all of them hold. Natural spawns and the ones a chunk makes as it generates are held back; an egg, `/summon` and a spawner are not.

### Spawn swaps

*entity variants*

`<namespace>/spawn_swaps/*.json`

The file name is yours to choose, only the folder is read, and several files stack. Replaces a mob the moment it spawns with another one picked by weight, and can add more beside it. A spawn is a fresh one only: a mob loaded from a save, hatched from an egg, summoned or placed by a structure is never swapped. The first file whose conditions hold decides, and the replacement and the extra mobs are never swapped again.

This pair of files turns nether skeletons and strays into wither skeleton archers with three more beside each, does the same to skeletons in the dark at night everywhere else with a 15 percent chance, and adds three wither skeletons to every wither skeleton that spawns in the Nether. `mypack:wither_skeleton_bow` is a variant of the pack's own.

`mypack/spawn_swaps/skeletons.json`

```json
{
  "entities": ["minecraft:skeleton", "minecraft:stray"],
  "becomes": [{ "entity": "mypack:wither_skeleton_bow", "weight": 1 }],
  "biomeTypes": ["NETHER"],
  "blocks": ["minecraft:nether_bricks"],
  "extra": 3,
  "elsewhere": { "chance": 0.15, "lightBelow": 9, "night": true },
  "fromSpawners": false
}
```

`mypack/spawn_swaps/fortress_extras.json`

```json
{
  "entities": ["minecraft:wither_skeleton"],
  "becomes": ["minecraft:wither_skeleton"],
  "biomeTypes": ["NETHER"],
  "extra": 3
}
```

A file with `runs` and no `becomes` only runs a function when the entity appears, which also works for things that are not mobs:

```json
{
  "entities": ["minecraft:eye_of_ender"],
  "runs": "mypack:eye_spawned"
}
```

A file with a script runs it when a skeleton joins the world, with its own arguments:

```json
{
  "entities": ["minecraft:skeleton"],
  "biomeTypes": ["NETHER"],
  "scriptFile": "scripts/nether_bones.js",
  "args": { "tier": 2 },
  "include": ["scripts/nether_common.js"]
}
```

| Key                                                                                                                          | Required | Value                                                        | Default | What it does                                                                                                                                                                                                                                                                                                                                                               |
| ---------------------------------------------------------------------------------------------------------------------------- | -------- | ------------------------------------------------------------ | ------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `entities`                                                                                                                   | yes      | list of entity names or kinds                                | none    | The mobs replaced, as in Spawn locks. A file without it is skipped and the log says so                                                                                                                                                                                                                                                                                     |
| `becomes`                                                                                                                    | no       | list of ids, or objects with `entity` and `weight`           | none    | What takes their place, picked by weight (`1` when left out). An id may be a vanilla mob, another mod's or a variant of the pack. A file with neither it nor `runs` is skipped and the log says so                                                                                                                                                                         |
| `biomes`, `biomeTypes`                                                                                                       | no       | as on a variant                                              | none    | The biomes where the swap holds                                                                                                                                                                                                                                                                                                                                            |
| `blocks`                                                                                                                     | no       | list of block names, as in Vein mining                       | none    | The swap holds when the block under the spawn spot matches                                                                                                                                                                                                                                                                                                                 |
| `requireAll`                                                                                                                 | no       | boolean                                                      | `false` | With `false` any one of `biomes`, `biomeTypes` and `blocks` is enough; with `true` every one given must hold. A file that gives none of them holds everywhere its other conditions hold                                                                                                                                                                                    |
| `dimensions`, `structures`, `radius`, `timeFrom`, `timeTo`, `dayAtLeast`, `advancement`, `team`, `objective`, `scoreAtLeast` | no       | as in Spawn conditions                                       | none    | The same keys with the same meaning as under Spawn conditions. All of them must hold, `elsewhere` included                                                                                                                                                                                                                                                                 |
| `elsewhere`                                                                                                                  | no       | object                                                       | off     | Where `biomes`, `biomeTypes` and `blocks` do not hold, still swap, with the chance and conditions below                                                                                                                                                                                                                                                                    |
| `elsewhere.chance`                                                                                                           | no       | float, `0` to `1`                                            | `1.0`   | The chance of a swap there; `0.15` is one in about seven                                                                                                                                                                                                                                                                                                                   |
| `elsewhere.lightBelow`                                                                                                       | no       | int, `1` to `16`                                             | none    | Only where the light at the spawn spot is below this                                                                                                                                                                                                                                                                                                                       |
| `elsewhere.night`                                                                                                            | no       | boolean                                                      | `false` | `true`: only from tick `13000` to `23000` of the day. `false`: no time limit                                                                                                                                                                                                                                                                                               |
| `extra`                                                                                                                      | no       | int, `0` to `16`                                             | `0`     | How many more mobs appear at the spot. Each one is its own roll of `becomes`, gets its starting gear like any spawn, and is skipped when it does not fit in the space. They count against the mob cap from the next spawn pass on                                                                                                                                          |
| `fromSpawners`                                                                                                               | no       | boolean                                                      | `false` | Natural spawns, fortress mobs and the ones a chunk makes as it generates are swapped. `true`: adds spawner blocks whose spawn data holds only the mob's id. `false`: no spawner blocks are added                                                                                                                                                                           |
| `runs`                                                                                                                       | no       | function id                                                  | none    | Runs this function when a matching entity joins the world, as and at that entity, for any kind of entity (`minecraft:eye_of_ender` included), once per entity: a chunk reload does not run it again. With no `becomes` the file only runs the function and swaps nothing. It is not run for a spawn the file swaps away. An id no pack provides is logged and nothing runs |
| `script`                                                                                                                     | no       | text, the script's code                                      | none    | Runs as the mob with `runs` when a matching mob joins the world, after the function. A script that fails changes nothing; its logging is in the Control chapter. Use `script` or `scriptFile`, not both. See [Scripts in any definition](09-control-1.md#scripts-in-any-definition) for the whole contract                                                                 |
| `scriptFile`                                                                                                                 | no       | path under `scripts/`, ending in `.js`                       | none    | The same as `script`, read from a file. The path may not hold `..`                                                                                                                                                                                                                                                                                                         |
| `args`                                                                                                                       | no       | object                                                       | none    | Reaches the script as `args`. Anything other than an object is logged and ignored                                                                                                                                                                                                                                                                                          |
| `include`                                                                                                                    | no       | path or list of paths under `scripts/`, each ending in `.js` | none    | `.js` files run first, in the same scope as the script. A bad path is logged and the script is dropped                                                                                                                                                                                                                                                                     |

A pack that has no file here spawns as before, and a variant's own `becomes` is unchanged. The replacement is the mob that then gets a variant's stats and gear, so a swap into a variant works.

### Hurt rules

*entity variants*

`<namespace>/hurt_rules/*.json`

The file name is yours to choose, only the folder is read, and several files stack. Cancels or reacts to one mob hurting another, such as a pack's guards never hurting its own villagers. Players are left out: use the `player_hurt_entity` and `entity_hurt_player` card triggers for those.

```json
{
  "attacker": ["minecraft:skeleton", "#monster", "#minecraft:skeletons"],
  "victim": "minecraft:zombie",
  "cancel": true,
  "runs": "mypack:hurt"
}
```

A file for a tamed pet, which its owner cannot hurt unless the owner sneaks:

```json
{
  "owner": true,
  "unlessSneaking": true,
  "victim": ["minecraft:wolf", "minecraft:cat"],
  "cancel": true
}
```

A file whose script decides each hit. The script returns `"cancel"` to cancel it:

```json
{
  "attacker": "minecraft:villager",
  "victim": "minecraft:iron_golem",
  "scriptFile": "scripts/golem_guard.js",
  "args": { "radius": 16 },
  "include": ["scripts/guard_common.js"]
}
```

| Key              | Required            | Value                                                        | Default | What it does                                                                                                                                                                                                                                                                                                                                      |
| ---------------- | ------------------- | ------------------------------------------------------------ | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `attacker`       | yes, unless `owner` | entity name or list of names, kinds or entity tags           | none    | The mobs that deal the hit: ids, a kind (`#monster`, `#creature`, `#ambient`, `#water_creature`) or an entity tag such as `#mypack:guards`. A shot counts for whoever fired it. A file without it is skipped and the log says so                                                                                                                  |
| `victim`         | yes                 | entity name or list of names, kinds or tags                  | none    | The mobs that are hit, written the same way. A file without it is skipped and the log says so                                                                                                                                                                                                                                                     |
| `owner`          | no                  | boolean                                                      | `false` | `true`: the rule is about a player hitting a tamed animal or horse that player owns (wolves, cats, parrots, horses, llamas), by hand, with a shot or with TNT they lit. `attacker` is then not used, and a file giving both is skipped and the log says so. `runs` still runs as the victim                                                       |
| `unlessSneaking` | no                  | boolean                                                      | `false` | `true`: the rule does not apply while the owner is sneaking, so a sneaking owner can hurt the pet while a standing owner cannot (`cancel` and `runs` are both skipped for that hit). Needs `owner`: a file giving it without `owner` is skipped and the log says so                                                                               |
| `cancel`         | no                  | boolean                                                      | `false` | `true`: the hit does nothing                                                                                                                                                                                                                                                                                                                      |
| `runs`           | no                  | function id                                                  | none    | Runs this function as and at the victim each time the hit is tried, before any damage, so a hit that lands during the victim's invulnerability frames runs it too. A file with neither `cancel` nor `runs` is skipped and the log says so                                                                                                         |
| `script`         | no                  | text, the script's code                                      | none    | Runs as the victim each time the hit is tried, after `runs` and before any damage. Returning `"cancel"` cancels the damage. A script that fails changes nothing; its logging is in the Control chapter. Use `script` or `scriptFile`, not both. See [Scripts in any definition](09-control-1.md#scripts-in-any-definition) for the whole contract |
| `scriptFile`     | no                  | path under `scripts/`, ending in `.js`                       | none    | The same as `script`, read from a file. The path may not hold `..`                                                                                                                                                                                                                                                                                |
| `args`           | no                  | object                                                       | none    | Reaches the script as `args`. Anything other than an object is logged and ignored                                                                                                                                                                                                                                                                 |
| `include`        | no                  | path or list of paths under `scripts/`, each ending in `.js` | none    | `.js` files run first, in the same scope as the script. A bad path is logged and the script is dropped                                                                                                                                                                                                                                            |

### Schedules

`<namespace>/schedules/*.json`

The file name is yours to choose, only the folder is read, and several files stack. Runs a function on a timer, once or over and over, as the server. Nothing is saved: every schedule starts counting again when the server starts and when `/rdplserver reload` is run.

```json
{
  "id": "mypack:airdrop",
  "after": 1200,
  "every": 6000,
  "runs": "mypack:airdrop"
}
```

A schedule that runs a script alone, every ten minutes:

```json
{
  "after": 1200,
  "every": 12000,
  "scriptFile": "scripts/check_wells.js",
  "args": { "radius": 64 },
  "dimensions": ["minecraft:the_nether"]
}
```

| Key                                                                         | Required                 | Value                                                        | Default | What it does                                                                                                                                                                                                                                                                                                                                 |
| --------------------------------------------------------------------------- | ------------------------ | ------------------------------------------------------------ | ------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `id`                                                                        | no                       | text                                                         | none    | A name for your own reference, not read by the mod                                                                                                                                                                                                                                                                                           |
| `at`                                                                        | no                       | int ticks                                                    | none    | A tick of the overworld's day clock, `0` to `23999`: it runs once each day as that tick is reached, instead of `after` and `every`, which it makes the mod ignore. A schedule that starts after this tick waits for the next day                                                                                                             |
| `dimensions`, `timeFrom`, `timeTo`, `dayAtLeast`, `seasons`, `data`, `gate` | no                       | as in Spawn conditions                                       | none    | A run happens only while all of these hold in at least one loaded dimension, read as for Hurt rules. A run that comes due while they fail is skipped, and the next one counts as usual                                                                                                                                                       |
| `after`                                                                     | no                       | int ticks                                                    | `0`     | Ticks after the server starts, or after a reload, before the first run. `0` runs on the first tick                                                                                                                                                                                                                                           |
| `every`                                                                     | no                       | int ticks                                                    | `0`     | Ticks between runs after the first. `0` or left out runs once                                                                                                                                                                                                                                                                                |
| `runs`                                                                      | unless a script is given | function id                                                  | none    | The function to run, as the server. A function no pack provides is logged each time it comes due. A file with neither `runs` nor a script is skipped and the log says so.                                                                                                                                                                    |
| `script`                                                                    | no                       | text, the script's code                                      | none    | Runs as the server on the schedule, after `runs` when both are given. A schedule may give a script in place of `runs`. A script that fails changes nothing; its logging is in the Control chapter. Use `script` or `scriptFile`, not both. See [Scripts in any definition](09-control-1.md#scripts-in-any-definition) for the whole contract |
| `scriptFile`                                                                | no                       | path under `scripts/`, ending in `.js`                       | none    | The same as `script`, read from a file. The path may not hold `..`                                                                                                                                                                                                                                                                           |
| `args`                                                                      | no                       | object                                                       | none    | Reaches the script as `args`. Anything other than an object is logged and ignored                                                                                                                                                                                                                                                            |
| `include`                                                                   | no                       | path or list of paths under `scripts/`, each ending in `.js` | none    | `.js` files run first, in the same scope as the script. A bad path is logged and the script is dropped                                                                                                                                                                                                                                       |

The log prints `Loaded N schedule(s)` when the files load.

### Synced data

`<namespace>/syncdata/*.json`

The file name is yours to choose, only the folder is read, and several files stack. Synced data is a store of named values, each text, a number or true or false, kept on the server for each player and for the whole world. A card, a dialog reply, a command or a script sets a value, and cards, dialogs, gates and tooltips test it or show it in their text. A value needs no file: any valid name can be set. A file declares a name to fix its type, give it a default, limit its length or keep it out of the save. A name is 1 to 64 characters of `a` to `z`, `0` to `9`, `_`, `.`, `:`, `/` and `-`, with no capitals or spaces.

```json
{
  "values": [
    { "name": "quest.stage", "type": "number", "default": 0 },
    { "name": "quest.title", "type": "text", "max": 40, "default": "Newcomer" },
    { "name": "quest.met_smith", "type": "bool" },
    { "name": "event.banner", "type": "text", "persist": false }
  ]
}
```

| Key      | Required | Value           | Default | What it does                                                                    |
| -------- | -------- | --------------- | ------- | ------------------------------------------------------------------------------- |
| `values` | yes      | list of objects | none    | The declarations. An entry that is not an object is skipped and the log says so |

Each declaration takes these keys.

| Key       | Required | Value                      | Default | What it does                                                                                                                                                                           |
| --------- | -------- | -------------------------- | ------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`    | yes      | text                       | none    | The value's name. An entry whose name is not valid is skipped and the log says so. A name already declared in an earlier file keeps the first declaration, and the log names that file |
| `type`    | no       | `text`, `number`, `bool`   | `text`  | What the value holds. Anything else is logged and the entry is skipped                                                                                                                 |
| `default` | no       | text, number or true/false | none    | What a read gives while nothing is set, for a player or the world. It counts as set when a check asks. A default of the wrong type is logged and the value has none                    |
| `max`     | no       | int, 1 to 256              | `256`   | The longest a text value may be. A value outside 1 to 256 is logged and `256` is used                                                                                                  |
| `persist` | no       | boolean                    | `true`  | `true`: the value is saved with the world. `false`: it is never saved, so a world value is gone after a restart and a player's value is gone when that player logs out                 |

A player has their own values and the world has its own: each holds at most 64. A player reads their own value first, then the world's, then the default. A set that breaks a limit is refused and logged and changes nothing: a name that is not valid, a type that differs from the declaration, a text longer than `max` (or 256 for a name with no file), a value that is not text, a number or true or false, or a store that is full. Setting a value to what it already is does nothing. After a reload, a stored value that no longer fits its declaration is removed and the log says so.

#### Checks

A check tests one value. `data` takes one check or a list of them, and every check must hold. It is read in a card's `when`, a reply's `when` in a dialog, a tooltip entry's `when`, and a gate's `unlock`.

```json
{
  "when": {
    "data": [
      { "name": "quest.stage", "atLeast": 2, "atMost": 4 },
      { "name": "quest.title", "isNot": "Newcomer" },
      { "name": "quest.met_smith", "is": true },
      { "name": "event.banner", "set": false }
    ]
  }
}
```

| Key       | Required | Value                      | Default | What it does                                                                                                                                                                |
| --------- | -------- | -------------------------- | ------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`    | yes      | text                       | none    | The value to test. A check with no name is skipped and the log says so                                                                                                      |
| `is`      | no       | text, number or true/false | none    | The value must equal this. Text is compared exactly, capitals included. A value of another type never equals it                                                             |
| `isNot`   | no       | text, number or true/false | none    | The value must not equal this                                                                                                                                               |
| `atLeast` | no       | number                     | none    | The value must be a number, and at least this. A value that is not a number fails                                                                                           |
| `atMost`  | no       | number                     | none    | The value must be a number, and at most this                                                                                                                                |
| `set`     | no       | boolean                    | `true`  | `true`: the value must be set, by a default too, and the other keys then test it. `false`: the check holds only while the value is not set, and the other keys are not used |

A tooltip tests the values the client holds, see below. A card, a dialog or a gate tests the server's values for the player it is for.

#### Setting values

A card, a dialog reply, a command and a script set values. In a card file and in a reply, `sets` holds values for the player and `worldSets` values for the whole world, as `name: value`.

```json
{
  "trigger": "command",
  "lines": ["Stage {data:quest.stage|0}, {data:quest.title|nobody}"],
  "sets": { "quest.stage": 1, "quest.title": "Apprentice" },
  "worldSets": { "event.banner": "A stranger arrived" }
}
```

| Key         | Required | Value  | Default | What it does                                                                                                                                |
| ----------- | -------- | ------ | ------- | ------------------------------------------------------------------------------------------------------------------------------------------- |
| `sets`      | no       | object | none    | Values set for the player. A value that is not text, a number or true/false is logged and skipped, and the rest still apply                 |
| `teamSets`  | no       | object | none    | Values set for the team the player is on when the rule fires, in the same form. A player on no team sets nothing, and the debug log says so |
| `worldSets` | no       | object | none    | Values set for the world, in the same form                                                                                                  |

Only card files and dialog replies read these keys. A set the rules refuse is logged and the others go on.

#### Showing values in text

`{data:name|fallback}` in a text is replaced by the value. Without a value, the text after `|` is used, or nothing when there is no `|`. The fallback ends at the first `}`, so it cannot hold one. The name is trimmed, and a name left empty is logged in a tooltip and the text is kept as written. A number shows without `.0`, and true or false shows as that word. It works in a card's `title` and `lines`, a dialog's `title`, a node's `title` and `lines`, a reply's `text`, and a tooltip's `lines`. A card or a dialog shows the server's value for the player it is shown to.

#### What is kept

Values are saved in the world save, a player's under their id, except the ones declared with `persist` set to `false`. A logout keeps a player's values, apart from those. A client with the mod is sent the world's values, the player's own and every default when it joins, the same again after a reload, and each change as it happens. It forgets them when it disconnects. That is what a tooltip reads. A text value reaches the client with its formatting codes removed. A client without the mod, or any client while `vanillaClients` is on, is sent nothing, so a tooltip with `when` or `{data:}` falls back there; cards, dialogs and gates run on the server and do not depend on it.

`/rdplserver data` reads and sets values, see [Synced data commands](11-reference.md#synced-data-commands), and a script reaches them with `sync` and `synced`, see [The rdpl object](09-control-1.md#the-rdpl-object).

A HUD element shows or hides on a synced value through the `synced` key of its `show` block, see [HUD files](09-control-1.md#hud-files).

### Network

*entity variants*

| Key                 | Required | Value   | Default | What it does                                                                                                                        |
| ------------------- | -------- | ------- | ------- | ----------------------------------------------------------------------------------------------------------------------------------- |
| `trackingRange`     | no       | int     | `80`    | How far away the client is told about it                                                                                            |
| `trackVelocity`     | no       | boolean | `true`  | `true`: sends its speed as well as its position. `false`: only the position is sent, which saves traffic on things that barely move |
| `trackingFrequency` | no       | int     | `3`     | How often, in ticks                                                                                                                 |

### Boss bar

*entity variants*

```json
{
  "entity": "minecraft:zombie",
  "name": "Bar Brute",
  "bossBar": {
    "name": "Bar Brute",
    "color": "red",
    "style": "notched_10",
    "background": { "texture": "mymod:textures/gui/boss_back.png", "width": 182, "height": 19, "x": 0, "y": 0 }
  }
}
```

| Key                  | Required | Value  | Default             | What it does                                                                                                                                                                                                              |
| -------------------- | -------- | ------ | ------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `bossBar`            | no       | object | none                | Shows a boss bar to players near the creature for as long as it lives                                                                                                                                                     |
| `bossBar.name`       | no       | text   | the creature's name | The title on the bar                                                                                                                                                                                                      |
| `bossBar.color`      | no       | text   | `purple`            | `pink`, `blue`, `red`, `green`, `yellow`, `purple` or `white`                                                                                                                                                             |
| `bossBar.style`      | no       | text   | `progress`          | `progress`, `notched_6`, `notched_10`, `notched_12` or `notched_20`                                                                                                                                                       |
| `bossBar.background` | no       | object | none                | A texture drawn behind the bar and its title: `texture` (`namespace:path.png`, required), `width` and `height` (default 182 and the bar's row height), `x` and `y` (offset from the top left of the title row, default 0) |

Each creature has its own bar, shown to every player within its `trackingRange`. The bar tracks the creature's health, so it empties as the creature is hurt, and it goes when the creature dies, is removed or its chunk unloads. Spectators are not shown it. An unknown `color` or `style` is logged and the default is used. Without `bossBar` nothing changes.

### Phases

*entity variants*

```json
{
  "entity": "minecraft:zombie",
  "hostile": true,
  "attributes": { "maxHealth": 200, "movementSpeed": 0.23, "attackDamage": 6 },
  "bossBar": { "name": "Warden", "color": "purple" },
  "phases": [
    {
      "below": 0.66,
      "attributes": { "movementSpeed": 0.30, "attackDamage": 9 },
      "charges": true,
      "tasks": [ { "task": "leapAtTarget", "priority": 3, "leap": 0.5 }, "-wanderAvoidWater" ],
      "bossBar": { "name": "Warden Enraged", "color": "red", "style": "notched_6" }
    },
    {
      "below": 0.33,
      "attributes": { "movementSpeed": 0.36, "attackDamage": 12 },
      "pounces": true,
      "gusts": true,
      "gustPower": 2.0
    }
  ]
}
```

A phase that runs a script each time the creature enters or leaves it:

```json
{
  "entity": "minecraft:zombie",
  "hostile": true,
  "phases": [
    {
      "below": 0.5,
      "scriptFile": "scripts/enrage.js",
      "args": { "speed": 1.4 },
      "include": ["scripts/enrage_common.js"]
    }
  ]
}
```

| Key                                                                            | Required | Value                                                        | Default        | What it does                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| ------------------------------------------------------------------------------ | -------- | ------------------------------------------------------------ | -------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `phases`                                                                       | no       | list                                                         | none           | Health stages of the creature. They are ordered by `below`, and the creature is in a phase while its health fraction is under that phase's `below`                                                                                                                                                                                                                                                                                                        |
| `phases[].below`                                                               | yes      | number, above 0 and under 1                                  | none           | The health fraction under which the phase is on. A hit that crosses several thresholds enters the deepest one only. Two phases with the same `below`: the later one is logged and dropped                                                                                                                                                                                                                                                                 |
| `phases[].attributes`                                                          | no       | object                                                       | none           | Same names as `attributes`. While in the phase, the value replaces the creature's own. `maxHealth` is refused with a logged error, because it would move the threshold itself                                                                                                                                                                                                                                                                             |
| `phases[].tasks`                                                               | no       | list                                                         | none           | Same syntax as `tasks`. Added on entering the phase; what the phase added or dropped is undone on leaving                                                                                                                                                                                                                                                                                                                                                 |
| `phases[].leaveRuns`                                                           | no       | function id                                                  | none           | A function run as the creature when it moves out of this phase into another, such as when healing lifts it back above the phase's `below`                                                                                                                                                                                                                                                                                                                 |
| `phases[].charges`, `phases[].pounces`, `phases[].gusts`, `phases[].gustPower` | no       | as outside `phases`                                          | off            | Attack behaviors that are on only while in the phase. The creature needs `hostile`, as for the same keys outside `phases`. A behavior the creature already has itself is not added a second time                                                                                                                                                                                                                                                          |
| `phases[].bossBar`                                                             | no       | object, as `bossBar`                                         | the creature's | Replaces the bar's name, color, style and background while in the phase. It needs a `bossBar` on the creature itself, otherwise it is logged and dropped                                                                                                                                                                                                                                                                                                  |
| `phases[].when`                                                                | no       | object, as a card's `when`                                   | none           | The phase is on only while the conditions hold at the creature, on top of `below`. Read here: `biomes`, `environments`, `season`, `dimensionIs`, `structures`, `radius`, `caveRegions`, `timeFrom`, `timeTo`, `dayAtLeast`, `tag`, `noTag` and `data`. Keys about a player are ignored                                                                                                                                                                    |
| `phases[].script`                                                              | no       | text, the script's code                                      | none           | Runs as the creature when it enters the phase and when it leaves, after `runs` or `leaveRuns`. One script serves both, and it sees `entering`: `true` when the creature enters the phase, `false` when it leaves. A script that fails changes nothing; its logging is in the Control chapter. Use `phases[].script` or `phases[].scriptFile`, not both. See [Scripts in any definition](09-control-1.md#scripts-in-any-definition) for the whole contract |
| `phases[].scriptFile`                                                          | no       | path under `scripts/`, ending in `.js`                       | none           | The same as `phases[].script`, read from a file. The path may not hold `..`                                                                                                                                                                                                                                                                                                                                                                               |
| `phases[].args`                                                                | no       | object                                                       | none           | Reaches the script as `args`. Anything other than an object is logged and ignored                                                                                                                                                                                                                                                                                                                                                                         |
| `phases[].include`                                                             | no       | path or list of paths under `scripts/`, each ending in `.js` | none           | `.js` files run first, in the same scope as the script. A bad path is logged and the script is dropped                                                                                                                                                                                                                                                                                                                                                    |

Phases follow health both ways: a boss that heals above a threshold returns to the earlier phase, or to its base. Each phase stands alone. Moving from one phase to another undoes the first, so in the example the second phase has neither the charge nor the extra task of the first. Nothing is written into the save; the phase is worked out again from health when the creature loads. Any other key in a phase, such as `swoops`, `digs` or `throws` (they need setup made when the creature appears), is logged and ignored.

### Storage

*entity variants*

```json
{
  "entity": "minecraft:pig",
  "name": "Pack Pig",
  "storage": {
    "items": {
      "filter": [
        { "item": "minecraft:coal", "max": 128 },
        { "tag": "c:ingots/iron" }
      ]
    },
    "fluid": {
      "capacity": 16000,
      "buckets": true,
      "use": 5,
      "filter": [
        { "fluid": "minecraft:water", "max": 8000 }
      ]
    },
    "energy": { "capacity": 100000, "transfer": 1000, "use": 20 },
    "runsDry": "stops",
    "dropsOnDeath": true
  }
}
```

`storage` gives a variant of any entity item slots, a fluid tank and an energy buffer, each one only when its object is written. Each is offered as the entity's item, fluid or energy capability, so anything that moves items, fluid or energy into an entity reaches it. Where the base entity answers that capability itself, as a mob does for its hands and armor and a horse or a chest minecart does for its inventory, the pack storage answers in its place, on every side. A player opens the screen by sneaking and right-clicking the entity. The contents are saved with the entity.

| Key            | Required | Value                       | Default  | What it does                                                                                                                                                                                                                                                                                                                                              |
| -------------- | -------- | --------------------------- | -------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `items`        | no       | object                      | none     | Gives the entity item slots. The area is three rows of 9: each fluid or energy bar takes one row and the slots take the rest, so 1x9 with both bars, 2x9 with one and 3x9 with none. Without `items`, only the bars show                                                                                                                                  |
| `fluid`        | no       | object                      | none     | One fluid tank                                                                                                                                                                                                                                                                                                                                            |
| `energy`       | no       | object                      | none     | One Forge Energy buffer                                                                                                                                                                                                                                                                                                                                   |
| `openedBy`     | no       | `anyone` or `owner`         | `anyone` | `owner` lets only the player the entity is bound to open its storage, by the same bond that gives it orders; anyone else sees a message on the action bar                                                                                                                                                                                                 |
| `nesting`      | no       | boolean                     | `true`   | `false` refuses container items, so a pouch cannot be stored inside the entity's slots                                                                                                                                                                                                                                                                    |
| `dropsOnDeath` | no       | boolean                     | `true`   | `true`: the stored items spill as loose items where the entity dies. `false` loses them. Fluid and energy are lost either way                                                                                                                                                                                                                             |
| `runsDry`      | no       | `stops`, `slows` or `hurts` | `stops`  | What happens while it cannot pay for a full second of `use`. `stops`: it thinks no more and stands where it is, its tasks, targets and behaviors all idle until it is refilled, though it still falls and can be pushed. `slows`: it moves at half speed. `hurts`: it takes 1 damage each second, as from starving, so `immuneTo` with `starve` spares it |

**Running on what it carries.** A `use` on the tank or the buffer is a running cost: once a second the entity takes that much out of it, past `transfer`, `buckets` and the filters alike. When either one holds less than a full second's `use`, the entity has run dry: nothing more is taken, `runsDry` decides what happens, and it is back to normal the moment it is filled again. Only a creature spends; on a base that is not alive, such as a minecart, `use` does nothing.

`items`:

| Key      | Required | Value                  | Default | What it does                                           |
| -------- | -------- | ---------------------- | ------- | ------------------------------------------------------ |
| `filter` | no       | list of filter entries | none    | What the slots accept. Without it they accept anything |

`fluid`:

| Key        | Required | Value                  | Default | What it does                                                                                                                                                                                            |
| ---------- | -------- | ---------------------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `capacity` | yes      | int, mB                | none    | How much the tank holds                                                                                                                                                                                 |
| `filter`   | no       | list of filter entries | none    | Which fluids the tank accepts. Without it it accepts anything                                                                                                                                           |
| `buckets`  | no       | boolean                | `false` | `true`: a right-click with a bucket or other fluid container, not sneaking, empties it into the tank or fills it from the tank. A click that moves no fluid is left to the entity. `false`: it does not |
| `use`      | no       | int, mB per second     | `0`     | How much the entity uses up from the tank each second it is alive. `0` costs nothing                                                                                                                    |

`energy`:

| Key        | Required | Value              | Default  | What it does                                                          |
| ---------- | -------- | ------------------ | -------- | --------------------------------------------------------------------- |
| `capacity` | yes      | int, FE            | none     | How much energy it holds                                              |
| `transfer` | no       | int, FE            | no limit | The most energy moved in or out in one operation                      |
| `use`      | no       | int, FE per second | `0`      | How much energy it uses up each second it is alive. `0` costs nothing |

A filter entry. The first entry that matches decides, and anything no entry matches is refused:

| Key     | Required         | Value       | Default | What it does                                                                               |
| ------- | ---------------- | ----------- | ------- | ------------------------------------------------------------------------------------------ |
| `item`  | one of the three | item id     | none    | An item, as `namespace:name`                                                               |
| `tag`   | one of the three | item tag id | none    | Every item under that tag, such as `c:ingots/iron`                                         |
| `fluid` | one of the three | fluid id    | none    | A fluid by its id, such as `minecraft:water`. Read by a fluid filter only                  |
| `max`   | no               | int         | `0`     | The most of it held at once, counted over all slots, or in mB for a fluid. `0` is no limit |

### Ad Astra rockets

*entity variants*

A variant of an Ad Astra rocket can change its tier, fuel tank, cargo and payload. This needs Ad Astra installed and does nothing without it: the `adastra` object is ignored and an item of type `rocket` is left out, and the log says so. `RDPLExampleAdAstra.zip` (namespace `rdplplanets`) holds a working pack.

```json
{
  "entity": "ad_astra:tier_1_rocket",
  "name": "Supply Rocket",
  "adastra": {
    "tier": 2,
    "fuelTank": 6000,
    "cargo": [
      { "item": "minecraft:iron_ingot", "max": 128 },
      { "tag": "forge:ingots/copper" }
    ],
    "requiredPayload": [
      { "item": "minecraft:iron_ingot", "count": 64 }
    ],
    "payload": [
      { "item": "minecraft:iron_ingot", "count": 64 }
    ]
  }
}
```

The item that places it, at `<namespace>/items/supply_rocket.json`. Its `rocket` names the variant:

```json
{
  "type": "rocket",
  "rocket": "mypack:supply_rocket"
}
```

The rocket can be built on `ad_astra:tier_1_rocket`, `ad_astra:tier_2_rocket`, `ad_astra:tier_3_rocket` or `ad_astra:tier_4_rocket`, or on any rocket another mod adds to Ad Astra's rocket table. On any other entity the object is ignored, and the log says so. The item places the rocket as Ad Astra's own rocket items do, stacks to 1 and does not burn. Its fuel tank holds `fuelTank`.

Give the item a model whose parent is the base rocket's item model, at `assets/<namespace>/models/item/supply_rocket.json`, and it shows the rocket in the hand and the inventory the way Ad Astra's own rocket items do. Without one it shows the missing model.

```json
{
  "parent": "ad_astra:item/tier_1_rocket"
}
```

| Key               | Required | Value                  | Default           | What it does                                                                                                                                                                                             |
| ----------------- | -------- | ---------------------- | ----------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `tier`            | no       | int                    | the base rocket's | The rocket tier, which decides the planets it reaches                                                                                                                                                    |
| `fuelTank`        | no       | int, mB                | the base rocket's | Fuel tank size                                                                                                                                                                                           |
| `cargoSlots`      | no       | int                    | none              | Ignored. Ad Astra's rocket menu is a fixed 2x4 of cargo slots on every tier, so a variant that sets it gets one warning in the log                                                                       |
| `cargo`           | no       | list of filter entries | none              | What the cargo slots accept. Without it they accept anything. The entries are those of [`storage`](#storage) with `item` or `tag` and `max`; an `oreDict` entry is skipped with a warning, so name a tag |
| `requiredPayload` | no       | list                   | none              | What must be in the cargo before the rocket launches. Each entry is an `item` or a `tag` and a `count`, default `1`. Until it is there the rocket stays down and a rider is told what is missing         |
| `payload`         | no       | list                   | none              | What a newly made rocket item carries, loaded into the cargo when it is first placed. Each entry is an `item` and a `count`, default `1`. A rocket picked up and placed again is not loaded again        |

## Breeding foods

*creatures and hazards*

`<namespace>/breeding/*.json`

The file name is yours to choose, only the folder is read, and several files stack.

```json
{
  "breeding": [
    { "entity": "minecraft:pig", "items": ["mypack:turnip"] },
    { "entity": "minecraft:chicken", "items": ["mypack:corn_kernel", "mypack:rye"], "temptSpeed": 1.2 }
  ]
}
```

| Key          | Required | Value            | Default | What it does                                                    |
| ------------ | -------- | ---------------- | ------- | --------------------------------------------------------------- |
| `entity`     | yes      | entity id        | none    | The animal, by its exact id. Subclasses are not matched         |
| `items`      | yes      | list of item ids | none    | The foods                                                       |
| `temptSpeed` | no       | number           | `1.0`   | How fast the animal follows a player holding one of these items |

These are added to what the animal already accepts. They feed the animal the way its own food does: right click puts an adult in love and speeds up a baby. Horses, donkeys, mules and llamas must be tame and grown, as with a golden carrot, and the food does not heal or grow a foal. An animal that already follows its own food follows a player holding these items too, at `temptSpeed`; others do not start following. A modded animal works by its id unless its own class decides its food itself.

## Changing an existing mob

*creatures and hazards*

An entity override changes mobs the game or another mod already has, without making a variant of them. It is a file at `data/<namespace>/entity_overrides/<name>.json`, and `entities` names the mobs it applies to. Example:

```json
{
  "entities": ["minecraft:zombie", "@somemod", "/minecraft:.*skeleton/"],
  "includesPackTypes": true,
  "attributes": { "max_health": 30 },
  "tasks": {
    "remove": ["breakDoor"],
    "add": [ { "task": "avoidEntity", "priority": 3, "entity": "minecraft:wolf", "distance": 8 } ]
  },
  "sounds": { "ambient": "minecraft:entity.cat.ambient" },
  "silent": false,
  "spawns": {
    "add": [ { "biomeTypes": ["FOREST"], "creatureType": "monster", "weight": 20, "min": 1, "max": 3 } ],
    "remove": ["minecraft:desert"]
  }
}
```

| Key                                                                                                                                                                                                                                                                                                                                                                                                     | Required | Value                              | What it does                                                                                                                                                                                                                                                                                            |
| ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | -------- | ---------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `entities`                                                                                                                                                                                                                                                                                                                                                                                              | yes      | list of ids                        | The mobs the override applies to. Each entry is a full id, a bare name taken as `minecraft:`, `@modid` for every mob of a mod, or `/regex/` matched against the full id. A list may mix them. Team, tag and kind selectors are not accepted                                                             |
| `includesPackTypes`                                                                                                                                                                                                                                                                                                                                                                                     | no       | boolean                            | `true`: the override also reaches pack entities that `entities` matches by their own id. `false`, the default: it does not                                                                                                                                                                              |
| `requires`                                                                                                                                                                                                                                                                                                                                                                                              | no       | list of mod ids or pack namespaces | The override is left out unless all are present                                                                                                                                                                                                                                                         |
| `attributes`                                                                                                                                                                                                                                                                                                                                                                                            | no       | object                             | The variant keys that set a mob's attributes, such as `max_health`. `max_health`, `maxHealth` and `generic.maxHealth` all work                                                                                                                                                                          |
| `brain`                                                                                                                                                                                                                                                                                                                                                                                                 | no       | object                             | Edits the brain of a mob that has one, such as a villager or a piglin, in place: `memories`, `sensors` and `activities`, with `"-name"` and `"-*"` to remove inside an activity. It takes the object as it is, with no `add` and `remove` wrapper. See Brains under Tasks                               |
| `tasks`                                                                                                                                                                                                                                                                                                                                                                                                 | no       | object                             | `remove`: a list of task names, where `*` clears every task and target task first. `add`: a list of task objects, as in the tasks table of an entity variant                                                                                                                                            |
| `sounds`                                                                                                                                                                                                                                                                                                                                                                                                | no       | object                             | Sounds by event, as under the sounds of an entity variant                                                                                                                                                                                                                                               |
| `silent`, `glowing`, `invisible`, `fireproof`, `invulnerable`, `noAI`, `leftHanded`, `persistent`, `name`, `showName`, `scale`, `immuneTo`, `ignoresEffects`, `jumpMultiplier`, `fallDamage`, `hitFire`, `teleports`, `leashable`, `steerable`, `effects`, `equipment`, `absorption`, `hurtResistance`, `stepHeight`, `knockback`, `climbs`, `pathPriorities`, `despawns`, `despawnAfter`, `experience` | no       | the same as on a variant           | Each has the meaning it has on an entity variant                                                                                                                                                                                                                                                        |
| `spawns.add`                                                                                                                                                                                                                                                                                                                                                                                            | no       | list of spawn entries              | Added to the mob's spawns. An entry takes the keys of a spawn entry, plus `biomes` and `biomeTypes`. A `#tag` in `biomes` names a biome tag, which is valid here. Adding spawns needs exact entity ids. `seasons` and `dimensions` are not supported: an entry with either logs an error and is skipped |
| `spawns.remove`                                                                                                                                                                                                                                                                                                                                                                                         | no       | list of biome ids or names         | Spawns in these biomes are taken away, before any `add` is applied                                                                                                                                                                                                                                      |

The other variant keys, such as `becomes`, `phases`, `baby`, `texture`, `lootTable` and `picksUpLoot`, are refused with an error, and the file is not applied.

Several files that name one mob apply in file name order. Later attributes and flags win, tasks run in the order they are listed, and spawns from every file add up. A pack's own variants are never changed by an entity override without `includesPackTypes`; change the variant's own file instead. The config switch that turns item and block overrides off turns entity overrides off too.

After a reload, mobs already in the world keep what they were given until they next load. Spawn adds and removes do not change on `/rdplserver reload`: they take effect after a server restart, while the other keys reload as usual.

## Entity types

*creatures and hazards*

An entity type is a new mob, projectile or thing that no mod has. It is a normal file in `<namespace>/entities/`, with `kind` and no `entity`. Example:

```json
{ "kind": "mob", "width": 0.8, "height": 1.2, "hostile": true,
  "modelBase": "minecraft:zombie", "texture": "mypack:textures/entity/gnaw.png",
  "attributes": { "max_health": 30, "attack_damage": 4, "mypack:charm": 2 },
  "tasks": [ { "task": "swimming", "priority": 0 }, { "task": "wander", "priority": 6 } ],
  "sounds": { "step": "minecraft:entity.zombie.step" }, "spawnPlacement": "ground", "minLight": 0, "maxLight": 7,
  "spawns": [ { "biomeTypes": ["FOREST"], "weight": 20, "min": 1, "max": 3 } ] }
```

| Key                                                                            | Required | Value                                                           | Default         | What it does                                                                                                                                                                           |
| ------------------------------------------------------------------------------ | -------- | --------------------------------------------------------------- | --------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `kind`                                                                         | yes      | `living`, `mob`, `animal`, `projectile`, `arrow` or `nonliving` | none            | What the entity is. A file with `kind` and no `entity` makes a new type. `living` has no AI of its own; only `tasks` give it behavior                                                  |
| `modelBase`                                                                    | no       | entity id                                                       | the biped model | The mob whose model it borrows when `model` is not set. Living, mob and animal kinds only. A few vanilla models read their own mob and are not borrowed; the log says which            |
| `model`                                                                        | no       | resource location of a `.geo.json` file                         | none            | A Blockbench model drawn instead of `modelBase`. Living, mob and animal kinds only. See Models and animations from Blockbench below                                                    |
| `animations`                                                                   | no       | resource location of an `.animation.json` file                  | none            | The animations for `model`. Needs `model`                                                                                                                                              |
| `animationStates`                                                              | no       | object                                                          | none            | Which animation plays when: `idle`, `walk`, `attack`, `hurt` and `death`, each the animation's full name in the file. Needs `animations`                                               |
| `heldBone`                                                                     | no       | bone name                                                       | none            | The bone of `model` that carries the held item. Needs `model`                                                                                                                          |
| `headBone`                                                                     | no       | bone name                                                       | none            | The bone of `model` that carries the head item. Needs `model`                                                                                                                          |
| `babyScale`                                                                    | no       | decimal, at least `0.05`                                        | `1.0`           | How much the young are scaled. Needs `model`                                                                                                                                           |
| `creatureType`                                                                 | no       | `monster`, `creature`, `ambient` or `water`                     | unset           | Which spawn kind the entity counts as. Unset, the kind decides: `mob` counts as `monster`, `animal` as `creature`, and `living` as none of the four. Living, mob and animal kinds only |
| `ai`                                                                           | no       | `tasks` or `brain`                                              | `tasks`         | Which AI a new type thinks with. `brain` builds the whole brain from `brain`; see Brains under Tasks. Mob and animal kinds                                                             |
| `width`, `height`                                                              | no       | decimal                                                         | by kind         | Hitbox size                                                                                                                                                                            |
| `lifespan`                                                                     | no       | seconds                                                         | `0`             | Projectile, arrow and nonliving kinds disappear after this                                                                                                                             |
| `damage`                                                                       | no       | decimal                                                         | `2`             | Projectile and arrow damage                                                                                                                                                            |
| `gravity`                                                                      | no       | decimal                                                         | the kind's      | How fast a projectile falls each tick. Projectile kind only                                                                                                                            |
| `item`                                                                         | no       | item                                                            | the `arrowItem` | The item whose picture a projectile is drawn as                                                                                                                                        |
| `arrowItem`                                                                    | no       | item                                                            | none            | What an arrow gives back when picked up                                                                                                                                                |
| `pickup`                                                                       | no       | boolean                                                         | `false`         | Whether the player can pick the arrow up                                                                                                                                               |
| `spawnPlacement`                                                               | no       | `ground`, `water`, `air`, `lava` or `anywhere`                  | by kind         | Where it may spawn                                                                                                                                                                     |
| `minLight`, `maxLight`                                                         | no       | int                                                             | unset           | The light range it may spawn in                                                                                                                                                        |
| `noGravity`                                                                    | no       | boolean                                                         | `false`         | `true`: the entity floats. Works on a type and on a variant, not on an override                                                                                                        |
| `pushable`, `collidable`, `pushedByWater`                                      | no       | boolean                                                         | `true`          | Types only                                                                                                                                                                             |
| `sounds.step`, `sounds.swim`, `sounds.splash`, `sounds.fall`, `sounds.bigFall` | no       | sound                                                           | none            | Types only. The other sound slots work as on a variant                                                                                                                                 |
| `breeding`                                                                     | no       | object                                                          | none            | `items`, what it breeds on, and `child`, an entity id, default itself. Animal kind                                                                                                     |
| `taming`                                                                       | no       | object                                                          | none            | `items` and `chance`. Makes an animal tameable                                                                                                                                         |
| `launchers`                                                                    | no       | list                                                            | none            | Any item, from any mod or vanilla, that shoots it on right click: `item`, `velocity`, `inaccuracy`, `cooldown` in seconds, `consume`, `sound`. Projectile and arrow kinds              |
| `attributes`                                                                   | no       | object                                                          | none            | Any vanilla name, or a name with a colon for an attribute of your own, which starts at 0. Also works on a variant                                                                      |

A type is an `entities/` file like a variant, so `tasks`, `spawns`, `storage` and the other variant keys work on it too. The keys only a type has, such as `modelBase`, `model`, `heldBone` and `creatureType`, are ignored on a variant, which gets a warning. Boats and tridents are not kinds.

RDPL gives a type no name. The game looks up `entity.<namespace>.<path>`, so ship that row in your pack's own `assets/<namespace>/lang/en_us.json`; without it the spawn egg and name tag show the raw key.

If the pack is removed, entities of its types are skipped when their chunk loads, and their data is lost; the log says "Skipping Entity with id ...".

### Models and animations from Blockbench

*creatures and hazards*

A living, mob or animal type can be drawn with a model made in Blockbench. Make it as a Bedrock Entity, then use File > Export > Export Bedrock Geometry for the model, and save the animations from the Animate tab with Export Animations. RDPL reads both files itself; no other mod is needed.

```json
{
  "kind": "mob",
  "texture": "mypack:textures/entity/walker.png",
  "model": "mypack:models/entity/walker.geo.json",
  "animations": "mypack:animations/walker.animation.json",
  "animationStates": {
    "idle": "animation.walker.idle",
    "walk": "animation.walker.walk",
    "attack": "animation.walker.attack",
    "hurt": "animation.walker.hurt",
    "death": "animation.walker.death"
  }
}
```

| File       | Where it goes in the pack                             |
| ---------- | ----------------------------------------------------- |
| Model      | `assets/<namespace>/models/entity/<name>.geo.json`    |
| Animations | `assets/<namespace>/animations/<name>.animation.json` |
| Skin       | `assets/<namespace>/textures/entity/<name>.png`       |

The keys name each file in full, extension included, the way `texture` does. The skin is the PNG Blockbench saved beside the model; its size must match the model's `texture_width` and `texture_height`.

**What is drawn.** Bones with their pivot, rotation, parent and `mirror`; cubes with box uv or per-face uv, their own pivot and rotation, and `inflate`. A file holding several geometries uses the first, and the log names the rest. `poly_mesh` bones, locators and other keys are read and ignored, with one line in the log. Geometry from before format 1.12.0 is refused; export it again.

**Which animation plays.** One state at a time, the first that applies in this order:

| State    | Plays while                     | Its time                                     |
| -------- | ------------------------------- | -------------------------------------------- |
| `death`  | the mob is dying                | stretched over the second before it vanishes |
| `hurt`   | the mob flashes red after a hit | stretched over the flash                     |
| `attack` | the mob swings                  | stretched over the swing                     |
| `walk`   | the mob moves                   | real time, looped as the file says           |
| `idle`   | otherwise                       | real time, looped as the file says           |

A state you leave out falls to the next one down; with none left, the model stands in its rest pose. `death`, `hurt` and `attack` always fit the game's own timing, whatever the animation's length. `loop` may be `true`, `false` or `"hold_on_last_frame"`. Keyframes may be linear or `catmullrom`; any other `lerp_mode` is played as linear and the log says so. The mob's head does not follow its gaze by itself: use `query.head_x_rotation` and `query.head_y_rotation` in the state's animation for that.

**Molang.** A keyframe value may be a Molang expression, from this subset:

| Part    | What is read                                                                                                                                                             |
| ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| Math    | numbers, `+ - * /`, parentheses, `math.pi`, `math.sin`, `math.cos` (in degrees), `math.abs`, `math.min`, `math.max`, `math.clamp`, `math.lerp`, `math.floor`, `math.mod` |
| Queries | `query.anim_time`, `query.life_time`, `query.ground_speed`, `query.head_x_rotation`, `query.head_y_rotation`; `q.` works for `query.`                                    |

Anything else, such as `variable.`, `math.random`, comparisons or `?:`, drops that one animation, and the log names the animation, the bone and the expression. Division by zero gives 0.

**When a file is wrong.** A model that cannot be used (two bones with one name, a parent that is missing or loops, a cube with no size) is refused whole, the log says why once, and the mob keeps its `modelBase` or the biped model. A bad animation is dropped alone and the others still play. An animation that moves a bone the model lacks skips that bone. F3+T reads every model and animation again, so a pack can be edited while the game runs.

## Mob ranks

*creatures and hazards*

`<namespace>/ranks/*.json`

The file's path is the rank's name, and several files stack. A rank is one possible tier for the mobs that spawn. When a mob joins the world for the first time, the game picks one rank from all the ranks that name it, by `weight`, and applies it for good: the rank is saved with the mob and never rolled again. A rank with nothing but `entities` and `weight` is a plain tier, so use one to decide how common ordinary mobs stay. Ranks work on any mob, vanilla ones and entity variants included, and a variant keeps its own name. A rank stacks with an environment's `mobs` block: both multiply the mob's stats.

```json
{
  "entities": ["minecraft:zombie", "#monster"],
  "dimensions": ["minecraft:the_nether"],
  "weight": 10,
  "name": "Brute %s",
  "health": 2.0,
  "damage": 1.5,
  "effects": [{"potion": "minecraft:strength", "amplifier": 1}],
  "loot": 2.0,
  "equipment": {"head": "minecraft:iron_helmet"},
  "dropChance": 0.0,
  "picksUpLoot": true,
  "digs": true,
  "digItem": "minecraft:diamond_pickaxe",
  "digOffhand": true,
  "hostileChance": 0.2,
  "hostileVillagers": true,
  "breaksDoors": true,
  "steals": true,
  "random": {"armor": 0.1, "armorPiece": 0.3, "weapon": 0.05, "offhand": 0.05, "enchant": 0.2, "exclude": ["conarm"]},
  "scaling": {"difficulty": 0.5, "daysPerStep": 10, "distancePerStep": 500, "health": 0.1, "damage": 0.05, "armor": 0.02, "weapon": 0.02, "enchant": 0.02}
}
```

A rank whose script runs as each mob that gets it:

```json
{
  "entities": ["#monster"],
  "weight": 3,
  "scriptFile": "scripts/brute_rank.js",
  "args": { "tier": 2 },
  "include": ["scripts/rank_common.js"]
}
```

| Key                       | Required | Value                                                        | Default         | What it does                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| ------------------------- | -------- | ------------------------------------------------------------ | --------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `entities`                | no       | list of entity ids or kinds                                  | `["#monster"]`  | The mobs the rank can roll on: ids such as `minecraft:zombie`, or `#monster`, `#creature`, `#ambient`, `#water_creature`. An entity variant is named by its own id                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `weight`                  | no       | int, 1 or more                                               | `1`             | How likely the rank is against the other ranks that name the same mob: its weight divided by the total                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `name`                    | no       | string                                                       | none            | A name shown above the mob. `%s` becomes the mob's own name. A mob that already has a custom name keeps it                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `health`                  | no       | number above 0                                               | `1`             | Multiplies the mob's maximum health. The mob spawns with full health                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `damage`                  | no       | number, 0 or more                                            | `1`             | Multiplies the mob's melee attack damage                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `effects`                 | no       | list                                                         | none            | Permanent effects, each an object with a `potion` id and an `amplifier`, default `0`. Their particles are hidden                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `loot`                    | no       | number, 1 or more                                            | `1`             | Multiplies each stackable item the mob drops. The fraction is the chance of one more item per stack                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `dimensions`              | no       | list of ids or names                                         | every dimension | The dimensions the rank can roll in, by id or name, such as `minecraft:the_nether` or `the_nether`. Empty means any dimension                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `equipment`               | no       | map of slot to item id                                       | none            | Fixed gear for the slots `mainhand`, `offhand`, `head`, `chest`, `legs` and `feet`. An item id that nothing registers skips the rank                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `dropChance`              | no       | number, 0 to 1                                               | `0.0`           | Drop chance for every piece the rank gives (fixed, `digItem` and random), the same default as an entity variant                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `picksUpLoot`             | no       | true or false                                                | none            | Sets `canPickUpLoot`: `true` lets the mob pick up dropped items, `false` stops it. Absent leaves the mob alone                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `digs`                    | no       | true or false                                                | `false`         | `true`: digging as an entity variant has it, the dig goal and a player target found without sight. `false`: the mob does not dig                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `digItem`                 | no       | item id                                                      | none            | Given to the mainhand when it is empty after the fixed and random gear. Read only with `digs`. An item id that nothing registers skips the rank                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `layer`                   | no       | true or false                                                | `false`         | `true`: the rank stacks on top of whatever rank the mob rolls, applied to every mob it names. A layer takes no `weight`, so giving one skips the file                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `digBlocks`               | no       | list of text                                                 | empty           | The blocks a digging mob may break; read only with `digs`. An entry is a block id (a bare name means `minecraft:`), a block tag written with `#`, such as `#minecraft:mineable/pickaxe`, or a block class name starting with a capital letter such as `DoorBlock` (it also matches every subclass). A `!` in front excludes: `!minecraft:iron_door` keeps iron doors out of `DoorBlock`. Excludes win. Empty: everything the held tool can harvest. A name that is no block, tag or class skips the rank                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `digTileEntities`         | no       | true or false                                                | `true`          | `false`: blocks with a block entity, such as chests and furnaces, are never dug. Read only with `digs`. Always `false` while `digRepair` is above 0                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `digWhenBlocked`          | no       | true or false                                                | `false`         | `true`: the mob digs only while no ground path reaches its target, and walks the normal path otherwise. Read only with `digs`. The target is still found without line of sight, as with `digs`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `digRepair`               | no       | whole ticks, 0 or more                                       | `0` (off)       | Ticks after which a block the mob broke comes back in the state it had. Read only with `digs`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `uses`                    | no       | list of objects                                              | none            | Items the mob uses against its target. Each mob rolls one entry by `weight` at its first spawn and holds it in its offhand (a bow in its mainhand when that is empty). An occupied slot keeps what it has. Each entry: `item` (required, an item id), `nbt` (text in NBT form, such as a potion type), `weight` (whole number, `1`), `count` (uses in the stack, `1`), `cooldown` (ticks between uses, `60`), `lifetime` (ticks placed lava stays, `200`). The use follows the item: splash and lingering potions are thrown at 4 to 14 blocks; TNT is thrown lit up to 16 blocks, or set down lit at the target's feet inside 4.5 blocks; an ender pearl is thrown at 8 to 32 blocks and carries the mob to where it lands; a lava bucket puts lava at the target's feet within 5 blocks and is removed after `lifetime`; a snowball is thrown at 3 to 16 blocks; a bow shoots arrows at 4 to 20 blocks for free (not for mobs that already shoot, like skeletons); flint and steel sets the target on fire for 8 seconds from up to 3 blocks away, once the target is not burning, and wears one point of durability per use; an enchanted book is read at any range once the mob has a target: its stored enchantments are added to the mob's mainhand item, or to its first worn armor piece when the hand is empty (the higher level wins when both have the same enchantment), and the book is used up. Line of sight is needed for all but lava and the book. TNT set down and lava need the `mobGriefing` game rule. An item that fits none of these skips the rank |
| `digOffhand`              | no       | true or false                                                | `false`         | `true`: the mob digs with the tool in its offhand and `digItem` is given to the offhand when it is empty, so the mainhand is free for a weapon (`equipment`, or `random.weapon`, which `digs` no longer blocks). A `uses` item then goes to the offhand only if `digItem` is not given. Read only with `digs`. `false`: the tool is in the mainhand                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `hostileVillagers`        | no       | true or false                                                | `false`         | `true`: a mob that rolled `hostileChance` also attacks the nearest villager it can see, besides players. `false`: it attacks players only. Does nothing without `hostileChance`. The `targetVillagers` task still applies to the whole rank, not just to the mobs that rolled this                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `hostileChance`           | no       | number, 0 to 1                                               | `0`             | Chance, rolled once at the mob's first spawn, that it attacks the nearest player it can see, whatever its own mood: an enderman or a zombie pigman that would stay calm. The mob keeps its other behavior                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `breaksDoors`             | no       | true or false                                                | `false`         | `true`: the mob gets the `breakDoor` task. `false`: the mob does not break doors                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `random.armor`            | no       | number, 0 to 1                                               | `0`             | Chance the mob gets armor, the head piece first when empty                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `random.armorPiece`       | no       | number, 0 to 1                                               | `0`             | Chance each other empty armor slot is filled, after `armor` succeeded                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `random.weapon`           | no       | number, 0 to 1                                               | `0`             | Chance of a mainhand weapon, only when the hand is empty, not for ranged mobs, not when `digs` is set                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `random.offhand`          | no       | number, 0 to 1                                               | `0`             | Chance of a shield, only when the offhand is empty                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `random.enchant`          | no       | number, 0 to 1                                               | `0`             | Chance each item this rank rolled is enchanted, at a level from `random.enchantLevel`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `random.enchantLevel`     | no       | whole number, 1 to 100, or a list of two, smaller first      | `[5, 29]`       | The level an enchanted item gets: one number for a fixed level, or a list of two for a range. Read with `random.enchant`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `random.exclude`          | no       | list of item ids or mod ids                                  | empty           | Removes items or whole mods from the pool. An item id that nothing registers skips the rank. A bare mod id (no `:`) is fine when that mod is absent                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `steals`                  | no       | true or false                                                | `false`         | `true`: the mob walks to a container a player has opened and drops one item at its feet, see below. `false`: the mob does not steal                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `scaling.difficulty`      | no       | number, 0 or more                                            | `0`             | Steps per world difficulty level (peaceful 0, easy 1, normal 2, hard 3)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `scaling.daysPerStep`     | no       | number, 0 or more                                            | `0` (off)       | One whole step per this many days of the world clock                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `scaling.distancePerStep` | no       | number, 0 or more                                            | `0` (off)       | One whole step per this many blocks from the world spawn point                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `scaling.health`          | no       | number, 0 or more                                            | `0`             | Added per step to the health multiplier, which never goes below 0.1                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `scaling.damage`          | no       | number, 0 or more                                            | `0`             | Added per step to the damage multiplier                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `scaling.armor`           | no       | number, 0 or more                                            | `0`             | Added per step to `random.armor` and `random.armorPiece`, clamped to 1                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `scaling.weapon`          | no       | number, 0 or more                                            | `0`             | Added per step to `random.weapon` and `random.offhand`, clamped to 1                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `scaling.enchant`         | no       | number, 0 or more                                            | `0`             | Added per step to `random.enchant`, clamped to 1                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `script`                  | no       | text, the script's code                                      | none            | Runs as the mob when the rank is applied to it, the first time the mob joins the world. A script that fails changes nothing; its logging is in the Control chapter. Use `script` or `scriptFile`, not both. See [Scripts in any definition](09-control-1.md#scripts-in-any-definition) for the whole contract                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `scriptFile`              | no       | path under `scripts/`, ending in `.js`                       | none            | The same as `script`, read from a file. The path may not hold `..`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `args`                    | no       | object                                                       | none            | Reaches the script as `args`. Anything other than an object is logged and ignored                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `include`                 | no       | path or list of paths under `scripts/`, each ending in `.js` | none            | `.js` files run first, in the same scope as the script. A bad path is logged and the script is dropped                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |

Tools, armor and the gear a mob carried are not multiplied, and mobs that carry an inventory, such as pack animals, are skipped. A mistake in a rank file, such as an unknown key, an entity id that does not exist or a value out of range, is logged and the whole file is skipped. Deleting a rank file leaves the mobs that already rolled it as they are, and a mob that no rank names is left alone. Only the server reads ranks, so vanilla clients can join.

Scaling sets how much harder a rank gets over time and distance. Each spawn rolls a number of steps: the world difficulty times `scaling.difficulty`, plus one step per `daysPerStep` full days on the world clock (the overworld's), plus one step per `distancePerStep` full blocks from the world spawn point. Each step adds its `scaling` value to the matching multiplier or chance. The steps are rolled once, at spawn, and saved with the mob, so it keeps its strength when the clock moves on. Only whole steps count, and a value of zero turns that term off.

A stealing mob walks to a container a player has opened, takes one item from it and drops that item at its own feet, where the player finds it on the ground. Only containers a player has opened count, so a chest nobody has touched is never raided. Setting the `mobGriefing` game rule to false stops the stealing.

New keys on a rank behave exactly like the same key on an entity variant. That is why `digs` needs a held tool and `digItem` exists: without it, a mob that digs with an empty hand has nothing to dig with. A digging mob breaks any block its held tool is the correct tool for, and never an unbreakable one. The `breakDoor` task works on every ground mob with `breaksDoors` set, not only on zombies. To give a mob several traits on one roll, put them all on a single rank: each rank rolls on its own chance.

## Max health rewards

*creatures and hazards*

`<namespace>/hearts/*.json`

A file here lets players earn extra maximum health from sources you name: an advancement, a varied diet from [Food variety](04-crafting-loot-and-trade.md#food-variety), a list of foods eaten, or a team score. What a player has earned is kept with the player. Without a file nothing changes.

The file name is yours to choose, only the folder is read. The `rewards` of all files are used together. For each top-level key the first file that sets it wins, and the others are logged and ignored.

```json
{
  "startHearts": 10,
  "cap": 20,
  "keepOnDeath": true,
  "style": "bar",
  "sound": "minecraft:entity.player.levelup",
  "particle": "minecraft:heart",
  "heartColors": ["#E8C33A", "#3AA8E8", "#5FD35F", "#B05FE8"],
  "rewards": [
    { "id": "nether", "advancement": "minecraft:nether/root", "hearts": 1 },
    { "id": "varied", "diet": 4, "hearts": 1, "repeat": "always", "times": 3 },
    { "id": "taster5", "diet": 5, "dietCount": "lifetime", "hearts": 1 },
    { "id": "fish", "foods": ["minecraft:cod", "minecraft:cooked_cod", "#c:foods/raw_fish", "minecraft:bread"], "count": 3, "hearts": 1 },
    { "id": "champ", "team": "red", "objective": "wins", "scoreAtLeast": 5, "hearts": 2, "requires": ["somepack"], "message": "mypack.hearts.champ" }
  ]
}
```

| Key           | Required | Value                                | Default                                        | What it does                                                                                                                           |
| ------------- | -------- | ------------------------------------ | ---------------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------- |
| `startHearts` | no       | number, 0.5 or more, in steps of 0.5 | `10`                                           | The hearts a player has before earning any; `10` is vanilla                                                                            |
| `cap`         | no       | number, `startHearts` or more        | none                                           | The most hearts in total, the start hearts included                                                                                    |
| `keepOnDeath` | no       | true or false                        | `true`                                         | `true`: earned counts are kept through death. `false`: death sets every earned count back to 0                                         |
| `keepOnRound` | no       | true or false                        | `true`                                         | `true`: earned counts are kept through a round reset and a round start. `false`: both set every online player's earned count back to 0 |
| `style`       | no       | `bar` or `chat`                      | `bar`                                          | Where the grant message shows: the action bar or the chat                                                                              |
| `sound`       | no       | sound id or `""`                     | `""`                                           | Played at the player on a grant                                                                                                        |
| `particle`    | no       | particle id or `""`                  | `""`                                           | Spawned at the player on a grant; simple particles only                                                                                |
| `heartColors` | no       | list of `"#RRGGBB"`                  | `["#E8C33A", "#3AA8E8", "#5FD35F", "#B05FE8"]` | The tint of the 2nd, 3rd, and further layers of hearts, the last color repeating (see On screen)                                       |
| `rewards`     | no       | list of objects                      | none                                           | The rewards, with the keys below                                                                                                       |

Each entry of `rewards`:

| Key                         | Required | Value                              | Default                      | What it does                                                                                                                                                                                                                           |
| --------------------------- | -------- | ---------------------------------- | ---------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `id`                        | yes      | text, unique in the file           | none                         | Names the reward in the save, so keep it when you edit the reward                                                                                                                                                                      |
| `advancement`               | no       | advancement id                     | none                         | Trigger: the advancement is earned                                                                                                                                                                                                     |
| `diet`                      | no       | int                                | none                         | Trigger: a meal lifts the player to this `distinct` count of a `variety` tier in [Food variety](04-crafting-loot-and-trade.md#food-variety); with `dietCount` `lifetime` it is a count of different foods eaten ever and needs no tier |
| `foods`                     | no       | list of item ids or `#tag` names   | none                         | Trigger: foods to eat. Each entry counts once, the first time any food it matches is eaten; a `#tag` entry is one kind of food                                                                                                         |
| `count`                     | no       | int, 1 up to the length of `foods` | the length of `foods`        | With `foods`: how many entries must have been eaten                                                                                                                                                                                    |
| `notTeam`                   | no       | text or list                       | none                         | Trigger: the player is on none of these scoreboard teams                                                                                                                                                                               |
| `anyTeam`                   | no       | boolean                            | `false`                      | Trigger: `true` needs the player on some scoreboard team                                                                                                                                                                               |
| `team`                      | no       | team name                          | none                         | Trigger: the player is on this team                                                                                                                                                                                                    |
| `scoreOf`                   | no       | `player` or `team`                 | `player`                     | Trigger: whose row `objective` reads, the player's own or the player's team's                                                                                                                                                          |
| `objective`, `scoreAtLeast` | no       | text, int                          | none                         | Trigger: the player's score in the objective is at least this. Both are needed; with `team` both must hold                                                                                                                             |
| `dietAtLeast`               | no       | int                                | none                         | Trigger: the remembered meals of the player hold at least this many different foods (see Food variety), or with `dietCount` `lifetime` every food the player has ever eaten. Needs a Food variety file; with `team` both must hold     |
| `dietCount`                 | no       | `memory` or `lifetime`             | `memory`                     | With `diet` or `dietAtLeast`: count the remembered meals, or every different food the player has ever eaten                                                                                                                            |
| `hearts`                    | yes      | number above 0, in steps of 0.5    | none                         | The hearts one grant gives                                                                                                                                                                                                             |
| `repeat`                    | no       | `once_per_player` or `always`      | `once_per_player`            | `always`: each new trigger grants again                                                                                                                                                                                                |
| `times`                     | no       | int, 1 or more                     | `1`, unlimited with `always` | The most grants one player can get from the reward                                                                                                                                                                                     |
| `requires`                  | no       | list of mod ids or pack namespaces | none                         | The reward is skipped unless all are present                                                                                                                                                                                           |
| `message`                   | no       | lang key or `""`                   | `rdpl.hearts.gained`         | Shown on a grant; `""` shows nothing                                                                                                                                                                                                   |

**One trigger per reward.** Set exactly one of `advancement`, `diet`, `foods`, or the condition keys `team`, `objective`, `scoreAtLeast` and `dietAtLeast`. Otherwise the log names the file and the `id`, and the reward is skipped. `advancement` grants when the advancement is earned. `diet` grants when a meal lifts the player from below that `distinct` count to it or above; it needs a Food variety file with a `variety` tier of that `distinct` and never grants without one. With `dietCount` `lifetime` it needs a Food variety file but no tier: it grants when the number of different foods the player has ever eaten reaches `diet`. `foods` grants once, when the entries eaten reach `count`; `repeat` and `times` do not apply to it. A team, score or diet condition grants when it turns from false to true, checked every 5 seconds while such a reward exists.

**Saved with the player.** The grants are counted per reward in the player's own saved data, so earned hearts survive death, logging out and changing dimension. The extra maximum health is saved with the player too, so a player with 24 maximum health who logs out at 23 returns with 23. The maximum is `startHearts` plus the hearts of every grant, never above `cap`; vanilla's ten hearts are `startHearts: 10`.

**Health.** When the maximum rises, current health rises in the same proportion. When it falls, health is cut down to the new maximum. Respawning after a death fills the health bar.

**Death.** With `keepOnDeath` `true` the earned hearts stay. With `false` death sets every count to 0 and forgets the foods eaten, and only a new trigger earns a reward again.

**Catch-up.** On login and after `/rdpl reload` every online player's hearts are worked out again from the saved counts and the current rules. A reward the player has no count for yet, whose condition already holds (the advancement is done, the diet tier is reached, the foods eaten reach `count`, the team or score condition holds), is granted then, without a message. A reward set to 0 by a death is not caught up again. A reward removed from the files keeps its count in the save but gives nothing while it is gone, and counts again if it comes back.

**On screen.** Health above 20 does not make new rows of hearts. Each further 10 hearts is a layer drawn over the same first row: the second layer in the first color of `heartColors`, the third in the second, and so on. A layer in a status look (poison, wither, freezing) shows that vanilla look untinted, and absorption sits above the row as in vanilla. The colors come from the server, sent on login and after a reload; a client that has not received them uses the default list.

### Taking hearts away

A hearts file can also take maximum health away. Without `losses` nothing is ever taken, and `floor`, `floorDebt`, `floorKills`, `lossHealth`, `lossSound` and `lossParticle` do nothing.

```json
{
  "startHearts": 10,
  "floor": 3,
  "floorDebt": false,
  "lossHealth": "keep",
  "lossSound": "minecraft:entity.player.hurt",
  "lossParticle": "minecraft:smoke",
  "losses": [
    { "id": "death", "death": true, "hearts": 1, "times": 5 },
    { "id": "pvp", "death": true, "deathBy": "player", "hearts": 1 },
    { "id": "pact", "advancement": "minecraft:nether/root", "hearts": 2 },
    { "id": "rot", "foods": ["minecraft:rotten_flesh"], "count": 1, "hearts": 0.5, "repeat": "always", "clearOnDeath": true },
    { "id": "traitor", "team": "exiles", "hearts": 3, "repeat": "while_met" },
    { "id": "hungry", "dietAtLeast": 4, "invert": true, "hearts": 1, "repeat": "while_met" },
    { "id": "debt", "objective": "debts", "scoreAtLeast": 1, "hearts": 1, "repeat": "always", "requires": ["somepack"], "message": "mypack.hearts.debt" }
  ]
}
```

| Key            | Required | Value                                | Default | What it does                                                                                                                                                                                                  |
| -------------- | -------- | ------------------------------------ | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `floor`        | no       | number, 0.5 or more, in steps of 0.5 | `0.5`   | The fewest hearts a loss can leave. Never lifts a player who has fewer to begin with. Above `cap` it is logged and `0.5` is used                                                                              |
| `floorDebt`    | no       | true or false                        | `false` | `true`: a loss at the floor still counts, and later gains pay it off first. `false`: a loss stops at the floor and nothing is owed                                                                            |
| `floorKills`   | no       | true or false                        | `false` | `true`: a loss that would take the player below the floor kills them instead, and they respawn at the floor. `false`: the loss stops at the floor and the player lives. Not for `death` or `while_met` losses |
| `lossHealth`   | no       | `keep` or `scale`                    | `keep`  | `keep`: health stays as it is, cut to the new maximum. `scale`: health falls in the same proportion                                                                                                           |
| `lossSound`    | no       | sound id or `""`                     | `""`    | Played at the player on a loss                                                                                                                                                                                |
| `lossParticle` | no       | particle name or `""`                | `""`    | Spawned at the player on a loss; simple particles only                                                                                                                                                        |
| `losses`       | no       | list of objects                      | none    | The ways to lose hearts, with the keys below                                                                                                                                                                  |

Each entry of `losses`:

| Key                                                             | Required | Value                                      | Default                                            | What it does                                                                                                                                                                                                                                                                                               |
| --------------------------------------------------------------- | -------- | ------------------------------------------ | -------------------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `id`                                                            | yes      | text, unique among the file's losses       | none                                               | Names the loss in the save, so keep it when you edit the entry                                                                                                                                                                                                                                             |
| `advancement`                                                   | no       | advancement id                             | none                                               | Trigger: the advancement is earned                                                                                                                                                                                                                                                                         |
| `foods`, `count`                                                | no       | as in a reward                             | none                                               | Trigger: the foods are eaten. With `repeat: always` the list starts over after each loss                                                                                                                                                                                                                   |
| `team`, `objective`, `scoreAtLeast`, `dietAtLeast`, `dietCount` | no       | as in a reward                             | none                                               | Trigger: the condition turns from false to true, checked every 5 seconds                                                                                                                                                                                                                                   |
| `invert`                                                        | no       | true or false                              | `false`                                            | With a condition: `true` reads it upside down, so the trigger is the condition turning from true to false. `false`: the trigger is the condition turning from false to true. `dietAtLeast` with `invert` is how a poor diet penalty is written; it needs a Food variety file, and a loss cannot use `diet` |
| `death`                                                         | no       | true or false                              | `false`                                            | `true`: trigger: the player dies. A totem or a canceled death takes nothing. `false`: death is not a trigger                                                                                                                                                                                               |
| `deathBy`                                                       | no       | `any`, `player`, `mob` or `world`          | `any`                                              | With `death`: who must have caused it. `world` is no killer, or the player's own doing                                                                                                                                                                                                                     |
| `hearts`                                                        | yes      | number above 0, in steps of 0.5            | none                                               | The hearts one loss takes                                                                                                                                                                                                                                                                                  |
| `repeat`                                                        | no       | `once_per_player`, `always` or `while_met` | `always` with `death`, otherwise `once_per_player` | `always`: each new trigger takes again. `while_met`: with a condition, the hearts are gone only while it holds, and nothing is saved                                                                                                                                                                       |
| `times`                                                         | no       | int, 1 or more                             | `1`, unlimited with `always`                       | The most losses one player can get from the entry; `while_met` ignores it                                                                                                                                                                                                                                  |
| `clearFoodsOnDeath`                                             | no       | true or false                              | `false`                                            | `true`: death clears the foods eaten so far, but hearts already lost stay lost. `false`: the foods eaten stay counted after death. Only with `foods`                                                                                                                                                       |
| `clearOnDeath`                                                  | no       | true or false                              | `false`                                            | `true`: death gives back what this entry took. `false`: what this entry took stays taken. Not with `death` or `while_met`                                                                                                                                                                                  |
| `requires`                                                      | no       | list of mod ids or pack namespaces         | none                                               | The entry is skipped unless all are present                                                                                                                                                                                                                                                                |
| `message`                                                       | no       | lang key or `""`                           | `rdpl.hearts.lost`                                 | Shown on a loss; `""` shows nothing                                                                                                                                                                                                                                                                        |

**How the total is worked out.** Rewards are added to `startHearts` and held to `cap`, and then losses are taken off and the result held to `floor`. Because the loss comes after `cap`, it always shows, but hearts earned past `cap` do not win a lost heart back. Earned hearts and losses are counted apart, so `keepOnDeath: false` gives no lost heart back; only `clearOnDeath` does.

**At the floor.** A loss at the floor takes nothing and shows nothing, and a later reward counts in full. A larger loss landing partly past the floor counts whole.

**Conditions and new players.** A rule with `invert` needs a real fall: a new player who has never met the condition loses nothing until they meet it and then stop. `while_met` with `invert` applies at once, as long as every team and objective it names exists; if one is missing it takes nothing. A player who has no score yet in an existing objective counts as not meeting the condition, so `invert` takes hearts from them. A rule with `invert` set to `true` on `dietAtLeast` needs a Food variety file, or the entry is skipped.

**Health.** When a `while_met` loss stops holding, the hearts come back but health stays as it is, so switching it on and off never heals.

**Other mods.** The hearts here are RDPL's own count. A worn item or another mod's modifier still changes the bar on top of it.

**On screen.** Health above 20 does not make new rows of hearts. Each further 10 hearts is a layer drawn over the same first row: the second layer in the first color of `heartColors`, the third in the second, and so on. A layer in a status look (poison, wither, freezing) shows that vanilla look untinted, and absorption sits above the row as in vanilla. The colors come from the server, sent on login and after a reload; a client that has not received them uses the default list.

## Work orders

*creatures and hazards*

`<namespace>/orders/*.json`

The file name is yours to choose, only the folder is read, and several files stack. A file holds an `orders` list and, beside it, three settings for the whole pack; the last file read that sets one decides it, and the highest priority pack is read last.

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
      "blocks": "c:ores/iron",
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
      "blocks": "c:crops/wheat",
      "sign": "Farm",
      "tool": "hoe",
      "standing": 64,
      "area": 16,
      "takers": ["mypack:farmer"]
    },
    {
      "job": "haul",
      "blocks": "minecraft:logs",
      "sign": "Haul",
      "deliver": "chest",
      "takers": ["mypack:porter"]
    }
  ]
}
```

Settings beside `orders`:

| Key         | Required | Value     | Default | What it does                                                                                                                                              |
| ----------- | -------- | --------- | ------- | --------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `stockName` | no       | string    | `Stock` | The name that makes a placed chest a stock chest, matched without regard to case. Empty turns stock chests off                                            |
| `hire`      | no       | item name | none    | Hires a free worker: right-click it with this item, not sneaking, and it is yours and the item is used up. A free worker belongs to no player and no team |
| `spawnCap`  | no       | int       | `1`     | How many workers one order may spawn at its chest when none comes to it. `0` spawns none                                                                  |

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

| Key          | Required              | Value                              | Default | What it does                                                                                                                                                                                                                                                                                                                                  |
| ------------ | --------------------- | ---------------------------------- | ------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `job`        | yes                   | `gather`, `mine`, `farm` or `haul` |         | `gather` and `mine` dig the blocks `blocks` names, as the block itself or as what it drops, wherever one side is open to air or to a block that is not a full cube. `farm` harvests fully grown crops and replants each from its own seeds. `haul` carries the items `blocks` names out of other chests and containers into the order's chest |
| `blocks`     | yes, except on `farm` | item tag id                        | none    | What the order wants, as an item tag such as `c:ores/iron`, `minecraft:logs` or `c:crops/wheat`. On a `mine` order whatever a block in the tag drops counts too, so `c:ores/iron` fills with raw iron. On a `farm` order it limits the crops harvested to those that drop it                                                                  |
| `area`       | no                    | int                                | `16`    | How far from the chest the work reaches, in blocks along each axis                                                                                                                                                                                                                                                                            |
| `areaByTier` | no                    | list of int                        | none    | The reach by the harvest level of the worker's tool: the first entry with no tool or level 0, then one entry per level, and the last entry for every level past the end. Overrides `area`                                                                                                                                                     |
| `deliver`    | no                    | `chest` or `self`                  | `chest` | `chest` brings what is gathered to the order's chest. `self` keeps it in the worker's own storage, and the order counts it as it is gathered                                                                                                                                                                                                  |
| `limit`      | no                    | int                                | `64`    | How many items the order wants before it closes                                                                                                                                                                                                                                                                                               |
| `standing`   | no                    | int                                | `0`     | Above `0` the order never closes: it keeps that many of its items in the chest and works whenever there are fewer. `limit` is then not read                                                                                                                                                                                                   |
| `wins`       | no                    | function id or object              | none    | Runs as each player the order rewards when it is filled: the player who opened it, or every online member of the team it was opened for. Takes a function id or the object form above this table, see [Scripts in any definition](09-control-1.md#scripts-in-any-definition) in the Control chapter                                           |
| `points`     | no                    | int                                | `0`     | Points credited to each rewarded player when the order is filled, in each objective that has `points.order` `true`. An order that never fills pays nothing                                                                                                                                                                                    |
| `loot`       | no                    | loot table                         | none    | A loot table rolled once for each rewarded player when the order is filled. The items go into their inventory, or drop at their feet when it is full                                                                                                                                                                                          |
| `workers`    | no                    | int                                | `1`     | The most workers on the order at once                                                                                                                                                                                                                                                                                                         |
| `priority`   | no                    | int                                | `0`     | An idle worker takes the open order with the highest priority first, then the nearest                                                                                                                                                                                                                                                         |
| `takers`     | yes                   | list                               |         | Who may work it: a variant name, `team:<team>` for any member of a scoreboard team, or `tag:<tag>` for any entity carrying that tag                                                                                                                                                                                                           |
| `sign`       | no                    | string                             | none    | The word on a sign's first line that opens the order, matched without regard to case                                                                                                                                                                                                                                                          |
| `speed`      | no                    | number                             | `1`     | Multiplies the worker's dig speed. `2` digs twice as fast as a player with the same tool                                                                                                                                                                                                                                                      |
| `tool`       | no                    | tool kind                          | none    | The tool kind, such as `pickaxe`, `axe`, `shovel` or `hoe`, that gives a worker this order by right-click. A worker whose tool cannot harvest a block goes back to the chest for one of this kind                                                                                                                                             |

**How a worker works.** A variant a taker names, or every variant when any taker is a team or a tag, looks for work once a second while idle. It takes the best open order whose chest is within its area plus 32 blocks, holds it on a lease that lapses when it stops working, and keeps the lease through a save and reload. Digging takes as long as it would take a player holding the worker's tool, Efficiency included, and Fortune and Silk Touch count toward the drops. What it digs goes into its `storage` items when the variant has them, otherwise into its off hand, never onto the ground. When it can carry no more, it walks to the chest and puts everything in. Each block wears the tool, and a worker whose tool breaks goes back to the chest for another of the same kind, or rests for a minute when there is none. A worker drops its tool and what is in its hands when it dies, and its storage spills once, as storage always does. `mobGriefing` does not stop it, since a player asked for the work.

**Who works for whom.** When the player who opens an order is on a scoreboard team, only that team's workers take it. Otherwise the order belongs to that player, and a worker belongs to the first player who gives it a job, by a tool, by `hire` or by taking that player's order; from then on it works only that player's orders. A free worker hired or handed a tool by a player on a team joins that team.

**Spawning at the chest.** An order that has had no worker for ten seconds spawns one of its variant takers beside its chest, up to `spawnCap` for that order. The worker it spawns belongs to the order's team or player.

## Exposures

*creatures and hazards*

`<namespace>/exposures/*.json`

The file's path is the hazard's name, and its death message comes from the lang key `death.attack.rdpl.<file name>`. Exposures load only while `load` is `true` and `vanillaClients` is `false`.

A pack-defined hazard: named blocks, items, dimensions, biomes, structures, cave regions and heights expose players standing near those blocks, carrying those items or staying in those dimensions, in levels, each level applying effects and periodic damage. A hazard can also be caught from mobs and players nearby, or fall with the rain ([Contagion and weather](#contagion-and-weather)). One file defines one hazard; several run side by side.

```json
{
  "blocks": [ "mypack:nuclear_waste=2", "mypack:uranium_ore" ],
  "items": [ "mypack:nuclear_waste" ],
  "dimensions": [ "minecraft:the_nether" ],
  "biomes": [ "minecraft:desert=2", "#minecraft:is_badlands" ],
  "structures": [ "minecraft:mansion", "#minecraft:village", "mypack:ruin=2" ],
  "caveRegions": [ "mypack:glowcave=2" ],
  "heights": [ "-64:0=2", "200:=1" ],
  "immunity": "mypack:antirad",
  "immuneItems": [ "mypack:hazmat_helmet", "mypack:hazmat_chest" ],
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

| Key                   | Required       | Value                                        | Default          | What it does                                                                                                                                                                                                                                        |
| --------------------- | -------------- | -------------------------------------------- | ---------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `blocks`              | one of the ten | list of `block` or `block=level`             |                  | Blocks that expose a player standing near them. No level means 1                                                                                                                                                                                    |
| `items`               | one of the ten | list of `item` or `item=level`               |                  | Items that expose a player carrying or wearing them                                                                                                                                                                                                 |
| `dimensions`          | one of the ten | list of `dim` or `dim=level`                 |                  | Dimension ids that expose any player in them                                                                                                                                                                                                        |
| `biomes`              | one of the ten | list of `biome` or `biome=level`             |                  | Biomes that expose any player standing in them. `#` names a biome tag                                                                                                                                                                               |
| `environments`        | one of the ten | list of `environment` or `environment=level` |                  | Environments that expose any player in the dimension while they are on, named as the dimension file names them. `default` counts too. No level means 1                                                                                              |
| `structures`          | one of the ten | list of `structure` or `structure=level`     |                  | Structures that expose a player inside them. `#` names a structure tag. A pack structure counts within `range` blocks                                                                                                                               |
| `caveRegions`         | one of the ten | list of `region` or `region=level`           |                  | Cave regions that expose a player in them. A bare name takes this file's namespace                                                                                                                                                                  |
| `heights`             | one of the ten | list of `from:to=level`                      |                  | Y bands that expose a player in them. Leave one side empty for no limit                                                                                                                                                                             |
| `levels`              | yes            | list of levels                               |                  | The severity ladder, first entry is level 1. A player gets the highest level any source reaches                                                                                                                                                     |
| `seasonDimension`     | no             | dimension id or `namespace:name`             | the player's own | The dimension whose season cycle `seasons` reads. Leave it out to read the dimension the player is in                                                                                                                                               |
| `immunity`            | no             | potion name                                  | none             | An effect whose bearer is not exposed at all                                                                                                                                                                                                        |
| `immuneItems`         | no             | list of item names                           | none             | An entity wearing or holding any one of these (armor slots and both hands) is not exposed at all, like `immunity`. Name one piece per suit part; any single piece is enough. An unknown item name is logged as an error and ignored.                |
| `immuneTeams`         | no             | list of scoreboard team names                | none             | Members of these teams (pack team files or `/scoreboard teams`) are not exposed. An unknown team name never matches.                                                                                                                                |
| `onClear`             | no             | function id or object                        | none             | Runs as the player when their level drops to 0, including when they switch to creative. Takes a function id or the object form above this table, see [Scripts in any definition](09-control-1.md#scripts-in-any-definition) in the Control chapter. |
| `scanInterval`        | no             | ticks                                        | `20`             | How often surroundings and inventory are checked                                                                                                                                                                                                    |
| `range`               | no             | blocks                                       | `10`             | How far a block's exposure reaches, as a sphere                                                                                                                                                                                                     |
| `sourcesForNextLevel` | no             | int                                          | `0`              | This many nearby sources of one level push it one level further. `0` turns that off                                                                                                                                                                 |
| `skipsCreative`       | no             | boolean                                      | `true`           | `true`: creative and spectator players are left alone. `false`: they are not                                                                                                                                                                        |

### Levels

*exposures*

| Key              | Required | Value                 | Default | What it does                                                                                                                                                                                                                                     |
| ---------------- | -------- | --------------------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `effect`         | yes      | potion name           |         | The effect that marks the level on the player. Its presence drives the damage, so it should be one the pack defines for this                                                                                                                     |
| `damage`         | no       | half-hearts           | `0`     | Damage dealt every `damageInterval` ticks while the level holds. It ignores armor                                                                                                                                                                |
| `damageInterval` | no       | ticks                 | `160`   | How often that damage lands                                                                                                                                                                                                                      |
| `effects`        | no       | list of effects       | none    | Extra effects applied alongside, the same shape potion types use. Without a `duration` they follow the scan window                                                                                                                               |
| `onEnter`        | no       | function id or object | none    | Runs as the player each time the level changes to this level, up or down. Takes a function id or the object form shown above the level table, see [Scripts in any definition](09-control-1.md#scripts-in-any-definition) in the Control chapter. |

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
  "weatherDimensions": [ "minecraft:overworld" ],
  "levels": [ { "effect": "mypack:sickness_1", "damage": 1.0 }, { "effect": "mypack:sickness_2", "damage": 2.0, "damageInterval": 80 } ]
}
```

| Key                 | Required       | Value                              | Default            | What it does                                                                                                            |
| ------------------- | -------------- | ---------------------------------- | ------------------ | ----------------------------------------------------------------------------------------------------------------------- |
| `carriers`          | one of the ten | list of `entity` or `entity=level` |                    | Mobs, or `minecraft:player`, that always pass the hazard on at that level. No level means 1                             |
| `contagious`        | no             | boolean                            | `false`            | `true`: anyone exposed passes the hazard on at the level they hold. `false`: exposure does not pass it on               |
| `catchers`          | no             | list of entity names               | `minecraft:player` | Who can catch it. A mob catches it only from carriers and bearers, never from blocks, items or weather                  |
| `contagionRange`    | no             | blocks                             | `4`                | How far a carrier or bearer reaches, as a sphere                                                                        |
| `contagionChance`   | no             | `0` to `1`                         | `0.1`              | The chance, at every scan of the carrier or bearer, that each catcher in reach catches it                               |
| `contagionDuration` | no             | ticks                              | `1200`             | How long a caught hazard holds the level caught. Catching it again starts the time over                                 |
| `weather`           | one of the ten | list of `kind` or `kind=level`     |                    | `rain` exposes a player the rain falls on: open sky overhead in a biome where it rains. `thunder` counts during a storm |
| `weatherDimensions` | no             | list of `dim`                      | every dimension    | Dimension ids where the weather exposes                                                                                 |
| `inDimensions`      | no             | list of `dim`                      | every dimension    | Dimension ids or `namespace:name` of a pack dimension file. When set, the file exposes players only in these dimensions |

A caught hazard counts as one more source in the scan, the highest level winning as with any other, and `immunity` protects against it as well. Nothing spreads unless `contagionRange` and `contagionChance` are above `0` and the file names `carriers` or sets `contagious`, and mobs are only looked at when some file does.

---

[Contents](../../HOWTO.md#english) · [← Previous](04-crafting-loot-and-trade.md) · [Next →](06-the-world-1.md)
