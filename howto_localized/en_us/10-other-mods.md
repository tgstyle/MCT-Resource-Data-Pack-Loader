[Contents](../../HOWTO.md#english) · [← Previous](09-control-2.md) · [Next →](11-reference.md)

# Other mods

## Universal Tweaks

*other mods*

Universal Tweaks overlaps several of this mod's vanilla tweaks. Where they overlap, this mod stands down (logged each time, naming what was skipped) rather than have two mods edit the same method.

| What overlaps        | When this mod steps aside                 |
| -------------------- | ----------------------------------------- |
| `promptLeafDecay`    | Universal Tweaks has `Fast Leaf Decay` on |
| `lenientPaths`       | Universal Tweaks has `Lenient Paths` on   |
| `cactusMaxHeight`    | Universal Tweaks is installed             |
| `caneMaxHeight`      | Universal Tweaks is installed             |
| Nether portal return | Universal Tweaks is installed             |

The first two read Universal Tweaks' own switches out of `config/Universal Tweaks - Tweaks.cfg`, so turning one off there hands that job back here. The height pair has no such switch to read, only `Cactus Size` and `Sugar Cane Size`, so this mod steps aside whenever Universal Tweaks is present at all and you set the height there instead.

**Nether portal return**: this mod records where you entered the nether and returns you there, instead of vanilla's nearest-portal search. Universal Tweaks has its own handling, so this is skipped entirely when it is installed.

**None of it touches a pack.** Everything above is about Minecraft's own cactus, cane, leaves, paths and portals. Blocks your pack defines carry their own behavior, and pack portals under `portals/*.json` are a separate system that Universal Tweaks never sees.

## Mo' Villages

*other mods*

Mo' Villages adds village biomes and swaps village materials — both things packs can also set. Unlike the Universal Tweaks overlaps, here the pack keeps the last word.

| What overlaps                   | What happens                                                                                                                                                            |
| ------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `structureSpacing` for villages | Mo' Villages sets its own spacing from `villageDistance` after this mod has asked. If a pack named a spacing, this mod puts its number back and says so once in the log |
| `villageBlocks`                 | Mo' Villages swaps village materials per biome and marks the swap final. A pack's map is applied after that, so the pack wins                                           |
| `structureBiomes` for villages  | Mo' Villages adds its biomes to the game's own list. A pack whitelist still decides what survives                                                                       |

Nothing here needs turning on. If a pack states no spacing and no block map, Mo' Villages is left alone to do as it likes.

Two things worth knowing when both are installed. Mo' Villages sets `minTownSeparation` as well, which does nothing at all in 1.12: the field is written once and never read, by the game or by this mod. And a village's blocks are decided per biome by Mo' Villages before `villageBlocks` runs, so mapping both the original block and the block Mo' Villages swapped it to catches a village either way, `minecraft:cobblestone=...` and `minecraft:brick_block=...` together.

## CoFH World

*other mods*

Mods that require CoFH World load without it, the requirement is removed automatically, except for mods that genuinely call its API and would crash.

Their own generation then does not happen, because CoFH World is what reads their `assets/<modid>/world/*.json`. A pack is expected to cover it.

Failing that, `readCofhWorldFiles` reads those files straight out of the mod jars and generates them through this mod. It is `false` by default, and it stands down when the real CoFH World is installed, which then generates as normal. Every CoFH generator and distribution that produces anything is converted, mapped onto the shapes and spreads above. The shapes are this mod's own geometry, so a lake or a spire will not look identical. Weighted structure lists, rotation and mirror tables, ignored-block lists and the taper on stalagmites all carry across. The taper is matched by shape rather than by formula, so a spire's outline is close but not identical.

Translating the files into a pack is the supported route, and the only way to change what they generate.

## Lost Cities

*other mods*

Lost Cities replaces the overworld generator with one of its own, so anything wired into the ordinary generator would stop working on its worlds. Compatibility that loads only when Lost Cities is installed carries three things across:

- `generatorOptions` shapes the land between and under the cities. Lost Cities reads only the noise settings, so ground level, water level, caves, lakes and the structure switches come out of its own profiles, and `seaLevel` does nothing on its worlds; the summary in the log says so. `terrainWorldTypes` gates it like any other type, matched as `lostcities`.
- A void world works, the one a fully blocked biome list brings included. Cities and land are both gone, and the platform and spawn behave the same as anywhere.
- A pack biome's `stoneBlock` replaces the stone under it, on every landscape type Lost Cities has, normal, floating, space and cavern.

The cities themselves are not this mod's to change. How big and how common they are, what the buildings are made of, ground and water level, all of it lives in Lost Cities' own profile files under `config/lostcities`, and its building JSON goes through its own `assets` setting in the same place. A pack that ships a Lost Cities world ships those files alongside it, the same way it ships any other mod's config.

`worldType` set to `lostcities` makes every new world a Lost Cities world, the same way it makes one `biomesop` or `realistic`. Forcing a type drops the settings the world would have carried, so the world lands on Lost Cities' default profile, and `defaultProfile` in `config/lostcities/general.cfg` names which one that is. The other way around, a pack that forces a different type takes Lost Cities away from a player who picked it, so a pack that means to leave that choice open adds `lostcities` to `worldTypeExceptions`.

Everything else never went through the generator to begin with and works the same as anywhere: pack worldgen, ore and biome blocking, structure spacing and spawners, flat bedrock, retrogen, pregeneration, and its two chest loot tables override and inject like any others.

## Blast Plaster integration

*other mods*

`<namespace>/blastplaster/*.json`

The file name is yours to choose, only the folder is read, and several files stack.

Blast Plaster (a dependency of this mod) handles post-explosion behavior: healing craters block by block, tree-aware felling, drop control. On its own it reads one global config. Driven from a pack it answers **per dimension**, and the pack ships the decision instead of asking players to edit a config. Village tree felling also reuses its tree geometry, which is why a tree over a new road comes down whole. Without pack files, Blast Plaster behaves exactly as if installed alone.

Keys written at the top of the file apply everywhere; a `dimensions` block overrides them for one dimension by id. Anything a pack never names keeps whatever Blast Plaster's own config says, so a pack sets the handful it cares about and leaves the rest alone.

Every key, shown at once. A real file writes only the ones it needs.

```json
{
  "explosionMode": "EJECT_DROPS",
  "healCreepers": true,
  "healNonPlayerTNT": true,
  "healWither": true,
  "healAll": false,
  "processPlayerIgnitedTNT": false,
  "customEntitiesToHeal": ["icbmclassic:missile"],
  "healFullTrees": true,
  "maxTreeSize": 400,
  "minimumTicksBeforeHeal": 200,
  "randomTickVar": 20,
  "overrideBlocks": false,
  "enableFakeTossedBlocks": true,
  "enableExplosionFlash": true,
  "explosionFlashDuration": 10,
  "explosionFlashLightLevel": 15,
  "explosionFlashParticleCount": 40,
  "explosionFlashPulses": 2,
  "enableExplosionSmoke": true,
  "explosionSmokeDuration": 100,
  "explosionSmokeParticleCount": 30,
  "playerTNTAlwaysDrops": false,
  "playerTNTDropFullBlocks": false,
  "enableDropSuppression": true,
  "dtSpecialDrops": true,
  "preventMobDrops": false,
  "blockConversions": ["minecraft:stone=minecraft:cobblestone@0.75", "#logWood=minecraft:log:0@0.5"],
  "dimensions": {
    "-1": { "explosionMode": "HEAL", "minimumTicksBeforeHeal": 200 },
    "1": { "enableExplosionSmoke": false }
  }
}
```

`explosionMode` is the primary switch: `HEAL` restores the crater over time, `EJECT_DROPS` leaves the hole and drops roughly a third of the blocks (vanilla behavior), `VISUAL_TOSS` leaves the hole and drops nothing. When driven by a pack the default is `EJECT_DROPS` (not Blast Plaster's `HEAL`), so an unconfigured install behaves like vanilla.

| Key                                                                                                         | Value                                | What it does                                                                                                                                                                                                                                                                          |
| ----------------------------------------------------------------------------------------------------------- | ------------------------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `explosionMode`                                                                                             | `HEAL`, `EJECT_DROPS`, `VISUAL_TOSS` | What happens after the bang                                                                                                                                                                                                                                                           |
| `healCreepers`, `healNonPlayerTNT`, `healWither`, `healAll`                                                 | true or false                        | `true`: those explosions are handled. `false`: they are left alone                                                                                                                                                                                                                    |
| `processPlayerIgnitedTNT`                                                                                   | true or false                        | `true`: TNT a player lit is handled with the rest. `false`: it is left alone                                                                                                                                                                                                          |
| `customEntitiesToHeal`                                                                                      | list of entity names                 | Explosions from other mods, named as `modid:entity`                                                                                                                                                                                                                                   |
| `healFullTrees`                                                                                             | true or false                        | `true`: a tree clipped by a blast is taken or restored whole. `false`: it is sheared through                                                                                                                                                                                          |
| `maxTreeSize`                                                                                               | number                               | The most blocks one tree may claim before it is left alone                                                                                                                                                                                                                            |
| `minimumTicksBeforeHeal`, `randomTickVar`                                                                   | numbers                              | How long before mending starts, and how ragged its pace is                                                                                                                                                                                                                            |
| `overrideBlocks`                                                                                            | true or false                        | `true`: mending overwrites what has since been built in the hole. `false`: mending leaves what was built there in place                                                                                                                                                               |
| `enableFakeTossedBlocks`                                                                                    | true or false                        | `true`: the debris that flies out of the blast. `false`: no debris flies out                                                                                                                                                                                                          |
| `enableExplosionFlash`                                                                                      | true or false                        | `true`: the bright flash at the moment of the blast. `false`: no flash                                                                                                                                                                                                                |
| `explosionFlashDuration`, `explosionFlashLightLevel`, `explosionFlashParticleCount`, `explosionFlashPulses` | numbers                              | How long the flash lasts, how bright it burns, how many particles it throws and how many times it pulses                                                                                                                                                                              |
| `enableExplosionSmoke`                                                                                      | true or false                        | `true`: the column of smoke afterwards. `false`: no smoke                                                                                                                                                                                                                             |
| `explosionSmokeDuration`, `explosionSmokeParticleCount`                                                     | numbers                              | How long the smoke lingers and how thick it stands                                                                                                                                                                                                                                    |
| `playerTNTAlwaysDrops`, `playerTNTDropFullBlocks`                                                           | true or false                        | `playerTNTAlwaysDrops` `true`: a player's own TNT always drops real items and removes the blocks, whatever the explosion mode; `false`: it follows the mode. `playerTNTDropFullBlocks` `true`: those drops are the full blocks, as with silk touch; `false`: the blocks' normal drops |
| `enableDropSuppression`, `dtSpecialDrops`                                                                   | true or false                        | `enableDropSuppression` `true`: in the heal and toss modes no stray item (seeds, sticks, vines) spawns from a blast; `false`: they can spawn. `dtSpecialDrops` `true`: Dynamic Trees blocks drop the tree's plain log and sticks; `false`: full Dynamic Trees items                   |
| `preventMobDrops`                                                                                           | true or false                        | `true`: mobs killed by a blast do not drop. `false`: they still drop                                                                                                                                                                                                                  |
| `blockConversions`                                                                                          | list of rules                        | What a blasted block turns into instead of returning as it was, so a build wears down one step per blast                                                                                                                                                                              |

`blockConversions` decides what a blasted block turns into instead of coming back as it was. A rule reads `<source>=<result>[@chance]`: the source is a block id, a block id with a meta (`minecraft:log:1`), or an ore dictionary name with a leading `#`; the result is a block id, a block id with a meta, or `nothing` to leave the space empty; the chance runs 0.0 to 1.0 and defaults to 1.0. The first matching rule wins, so specific rules go above broad ones, and a block that is already some rule's result is never converted again — a wall gives up one step per blast rather than wearing away to nothing.

**Fully vanilla appearance:** `EJECT_DROPS` plus `healFullTrees`, `enableFakeTossedBlocks`, `enableExplosionFlash`, `enableExplosionSmoke`, `preventMobDrops` and `playerTNTAlwaysDrops` all off. Each key is per-dimension-capable.

**Vanilla clients** see nothing unusual. The flash is the only feature that places a block, so with `vanillaClients` set to `true` it is forced off; everything else is particles and items a plain client understands.

Not pack keys: Blast Plaster's debug logging and its log-to-leaves pairing (tree identification must be one answer game-wide). Both stay in Blast Plaster's own config.

## Tinkers' Construct materials

*other mods*

`<namespace>/tinker_materials/*.json`

The file name is yours to choose, only the folder is read, and several files stack. A file adds materials to Tinkers' Construct, or to its Antique build, and is read at start-up before Tinkers finishes loading, so the part casts and the smeltery recipes Tinkers builds from a material's fluid include it. Files with a `requires` that is not met are skipped.

```json
{
  "requires": ["tconstruct"],
  "materials": [
    {
      "id": "ruby",
      "color": "#E0115F",
      "head": { "durability": 300, "speed": 6.0, "attack": 3.0, "level": 2 },
      "handle": { "modifier": 1.1, "durability": 50 },
      "extra": { "durability": 80 },
      "bow": { "drawSpeed": 1.0, "range": 1.0, "damage": 0.0 },
      "traits": ["dense"],
      "ore": "ingotRuby",
      "fluid": "ruby"
    }
  ]
}
```

| Key        | Required | Value               | Default | What it does                                                                                                                                         |
| ---------- | -------- | ------------------- | ------- | ---------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires` | no       | list of text        | none    | Mod ids, pack namespaces or `config:` options that must be present                                                                                   |
| `id`       | yes      | text                | none    | The material's id, lowercase with no spaces. An id Tinkers already has is logged and skipped                                                         |
| `color`    | no       | `#RRGGBB`           | white   | The material's color in tool rendering                                                                                                               |
| `head`     | no       | object              | none    | Head stats: `durability` (default 100), `speed` (1.0), `attack` (1.0) and `level`, the mining level (0). Leave it out and the material makes no head |
| `handle`   | no       | object              | none    | Handle stats: `modifier`, a durability multiplier (1.0), and `durability` (0). Leave it out and the material makes no handle                         |
| `extra`    | no       | object              | none    | Extra part stats: `durability` (0). Leave it out and the material makes no extra part                                                                |
| `bow`      | no       | object              | none    | Bow stats: `drawSpeed` (1.0), `range` (1.0) and `damage` (0.0). Leave it out and the material makes no bow part                                      |
| `traits`   | no       | list of text        | none    | Ids of Tinkers traits the material has by default. An unknown trait is logged and skipped, the rest still apply                                      |
| `ore`      | no       | ore dictionary name | none    | The ingot item of the material and the item shown for it. Give the full name, such as `ingotRuby`                                                    |
| `fluid`    | no       | fluid name          | none    | A registered fluid that makes the material castable. A fluid that is not registered skips the whole material                                         |

The name shown for a material is the lang key `material.<id>`, which the pack's own lang file gives. RDPL adds no smeltery melting recipe for the ingot; Tinkers builds the part casting from the fluid itself. The fluid has to be registered before RDPL reads the file, which a fluid from a pack is, but this has not been checked in a run. With `vanillaClients` set to `true` nothing here is registered, as with any other content that adds to the game.

## Mekanism infusion types

*other mods*

`<namespace>/infusion_types/*.json`

The file name is yours to choose, only the folder is read, and several files stack. A file adds infusion types to Mekanism, the kinds of infusion the Metallurgic Infuser takes, and can make items a source of one. Types are registered at start-up, before the block textures are stitched, so the icon is picked up from the pack with no other step. The mod's own recipe bridges then reach the new type by its name, as `mekanism:metallurgic_infuser` does through `infuse`.

```json
{
  "requires": ["mekanism"],
  "types": [
    {
      "name": "sapphire",
      "texture": "mypack:blocks/infuse/sapphire",
      "items": [ { "item": "mypack:sapphire_dust", "amount": 10 } ]
    }
  ]
}
```

| Key        | Required | Value             | Default | What it does                                                                                                                                                                |
| ---------- | -------- | ----------------- | ------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires` | no       | list of text      | none    | Mod ids, pack namespaces or `config:` options that must be present                                                                                                          |
| `name`     | yes      | text              | none    | The type's name. A name Mekanism already has is logged and skipped                                                                                                          |
| `texture`  | yes      | resource location | none    | The icon, as the path under `textures/`. `mypack:blocks/infuse/sapphire` is `assets/mypack/textures/blocks/infuse/sapphire.png`, a 16 by 16 image. Only the client needs it |
| `items`    | no       | list of objects   | none    | Items that count as this infusion. Each has an `item`, written as in other pack folders, and an `amount` of 1 or more. A bad item or amount is logged and that item skipped |

The type's name in the game is the lang key `infuse.<name>`, which the pack's lang file gives. A server needs the file too, since a saved machine or item names its type and Mekanism looks that name up when it loads. An error in one type is logged and does not stop the others.

## Grave mods

*other mods*

No setup needed. `player_loot` items join the ordinary death drops before any grave mod reads them, so they end up in the grave with the inventory — works with Gravestone, GraveStone Mod, Corail Tombstone and anything else that reads the death's drop list. Per entry, `dropLoose` bypasses the drop list so the items lie on the ground for the killer instead of going into the grave. Keys and the `dropLoose` caveat: [Player loot](04-crafting-loot-and-trade.md#player-loot).

## Recipe viewer files

*other mods*

`<namespace>/viewer/*.json` (RDPL client)

The file name is yours to choose, only the folder is read, and several files stack. A viewer file shapes what JEI shows without changing the game: it adds description pages, hides items, fluids, recipes and whole categories, adds item stacks, tells variants of an item apart and names catalysts. It does nothing without JEI; Had Enough Items takes JEI plugins, so it reads the files too.

```json
{
  "info": [ { "items": ["mypack:rune_blade"], "text": "mypack.info.rune_blade" } ],
  "hide_recipes": { "names": ["minecraft:crafting_table"], "types": ["minecraft.fuel"] },
  "add_items": ["minecraft:diamond_sword{tier:2}"],
  "hide_items": ["minecraft:bedrock", "#ingotCopper"],
  "hide_fluids": ["lava"],
  "subtypes": { "minecraft:diamond_sword": ["tier"] },
  "catalysts": [ { "category": "minecraft.smelting", "items": ["mypack:forge"] } ]
}
```

| Key            | What it does                                                                                                                                                                                                                                                                                                                                                                                                                  |
| -------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`     | Mods, namespaces or `config:` options that must be present, as in every pack file                                                                                                                                                                                                                                                                                                                                             |
| `info`         | Each entry lists `items` and a `text`. The text is a language key, translated from the pack's `assets/<namespace>/lang` when the page is drawn. An item written as `#name` is every item of that ore dictionary name                                                                                                                                                                                                          |
| `hide_recipes` | The keys of a recipe selector (`names`, `namespaces`, `regex`, `inputs`, `outputs`, `groups`, `match`) hide crafting recipes by id; JEI carries the id of crafting recipes only, so other recipes are hidden by their category. `types` lists JEI category ids such as `minecraft.fuel` on this line, and hides each of them with its recipes. An id no loaded plugin registers is logged and the category is shown as before |
| `add_items`    | Item stacks added to the item list, written as an item id with an optional `{nbt}`, such as `minecraft:diamond_sword{tier:2}`. JEI shows one entry per item, so a stack that differs from the plain item only by its NBT shows up only when `subtypes` names those NBT keys for its item. An unknown item is logged and skipped                                                                                               |
| `hide_items`   | Items hidden from the item list. Names are written as in a disabled file's `names`, and `#name` takes an ore dictionary name. The items stay in the game                                                                                                                                                                                                                                                                      |
| `hide_fluids`  | Fluids hidden from JEI, by fluid name such as `lava`. A name that is not a registered fluid is logged and skipped                                                                                                                                                                                                                                                                                                             |
| `subtypes`     | An object from item id to a list of top-level NBT keys. Stacks of that item whose listed values differ get their own entries and their own recipe lookups in JEI                                                                                                                                                                                                                                                              |
| `catalysts`    | Each entry names a JEI `category` id and the `items` shown as its catalysts, so the recipe page of that category shows them and a lookup on them finds the category                                                                                                                                                                                                                                                           |
| `groups`       | JEI has no API for item groups, so a file that lists them is logged once per reload and the groups are not shown                                                                                                                                                                                                                                                                                                              |

The files are read again by `/rdpl reload`, because JEI restarts itself whenever resources reload; F3+T does the same.

---

[Contents](../../HOWTO.md#english) · [← Previous](09-control-2.md) · [Next →](11-reference.md)
