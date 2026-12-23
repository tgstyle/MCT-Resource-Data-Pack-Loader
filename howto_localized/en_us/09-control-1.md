[Contents](../../HOWTO.md#english) · [← Previous](08-game-modes.md) · [Next →](09-control-2.md)

# Control

## Scripting

A script runs only when a pack JSON names it. Use `scriptFile` for a `.js` file in the pack, or `script` for JavaScript written inline in the JSON. A `.js` file that no JSON names never runs.

Scripts are ES6 JavaScript. RDPL runs them in interpreted mode on the Rhino engine built into the mod.

This section starts with a walkthrough of one working script. The reference follows: the events, the `rdpl` object, the values a script receives, which JavaScript works, and where errors go.

### Switching scripts on

A pack with a `scripts/events/*.json` file holding a valid entry runs its scripts as soon as the pack loads. `/rdplserver reload` loads them again.

No config option turns off event scripts, item scripts or `rdpl`, and the log never says a script was skipped because scripting is off.

Registry scripts are the one exception. They run while the game loads, so the `content` category needs `load` on (the default) and `vanillaClients` off (the default). If you change either one, registry scripts never run, and the log says nothing. With both at their defaults, an entry whose registry no mod provides is logged as `no mod provides the registry '<name>', ignoring it`.

So a script that is installed but does nothing was never switched off. Check the pack JSON and the log (see [Where errors go](#where-errors-go)).

### Your first script

This pack reports what a chest held. When a player breaks a chest, the action bar shows how many gold ingots were inside. The pack is a zip in `rdploader/`, with this layout:

```
ShrineScripts.zip
  pack.mcmeta
  data/shrine/scripts/events/break_chest.json
  data/shrine/scripts/chest_broken.js
```

`pack.mcmeta` is the usual one:

```json
{
  "pack": {
    "pack_format": 15,
    "description": "My first script"
  }
}
```

`data/shrine/scripts/events/break_chest.json` names the event, filters it to chests, and points at the script file:

```json
{
  "event": "block_break",
  "filter": { "block": "minecraft:chest" },
  "scriptFile": "scripts/chest_broken.js"
}
```

`data/shrine/scripts/chest_broken.js`:

```js
var x = pos.getX();
var y = pos.getY();
var z = pos.getZ();
var gold = rdpl.world.scanAt(x, y, z, "minecraft:gold_ingot");
var handler = rdpl.world.capability(x, y, z, "items");
rdpl.actionbar("Chest held " + gold + " gold ingots, item handler: " + (handler !== null));
```

The script has `pos` (the position of the broken block) and `rdpl` because `block_break` provides them, as the event kinds table lists. `rdpl.world.scanAt` counts the gold ingots in the container at that position. `rdpl.actionbar` shows text to the player who broke the block.

To try it:

1. Put the zip in `rdploader/` and start a world, or run `/rdplserver reload` in a world that is already running.
2. Place a chest, put a few gold ingots in it, and break it.
3. The action bar shows `Chest held 3 gold ingots, item handler: true`, with your count.

If nothing happens, open `logs/rdpl.log` in the game folder. The log names the file and skips the entry when it has a typo in a key, an unknown event, or a `scriptFile` that does not start with `scripts/` and end in `.js`. A script that throws an error is logged as `Script shrine:scripts/chest_broken.js failed: ...` with the line number.

### More examples

All of these are in the RDPLExampleScripts pack, under `data/shrine/`, except the last two.

An inline `script` keeps a short script in the JSON, with no `.js` file. If the script's last value is the string `'cancel'`, the event is canceled. This entry cancels a hit on a sheep when the player holds a stick, and puts the stick on a two second cooldown:

```json
{
  "event": "entity_hurt",
  "filter": { "entity": "minecraft:sheep", "item": "minecraft:stick" },
  "script": "rdpl.cooldown('minecraft:stick', 40); rdpl.actionbar('Sheep are sacred at the shrine'); 'cancel';"
}
```

Every run starts with fresh variables, so a script that must remember something saves it with `rdpl.data()`. `scripts/login.js`, run by a `player_login` entry, counts a player's visits:

```json
{
  "event": "player_login",
  "scriptFile": "scripts/login.js"
}
```

```js
rdpl.runCommand("scoreboard objectives add shrine dummy");
var seen = rdpl.data(rdpl.player);
var visits = (seen.has("visits") ? seen.get("visits") : 0) + 1;
seen.set("visits", visits);
rdpl.actionbar("Shrine pack: visit " + visits + (rdpl.hasStage("shrine_blessed") ? ", blessed" : ", not blessed"));
```

`rdpl.memory()` is the other place to keep something between runs, and the one place scripts share. It returns one map for the whole server that every script reads and writes with `get(key)`, `set(key, value)`, `has(key)`, `remove(key)` and `keys()`. Unlike `rdpl.data()` it holds any value as given, a function included, so one script can store a helper and another call it. It is never saved: `/rdplserver reload` and a server stop both empty it, so a script that finds a key missing sets it again.

```js
if (!rdpl.memory().has("greet")) { rdpl.memory().set("greet", function (name) { return "Welcome, " + name; }); }
rdpl.actionbar(rdpl.memory().get("greet")(player.getName().getString()));
```

A pack that only wants to hand a player items on joining needs no event entry. A file in `starting_items/` gives its items when a player logs in:

```json
{
  "items": [
    { "item": "minecraft:bread", "count": 4 }
  ],
  "once": true
}
```

| Key                | Type    | Default | Meaning                                                                                                                                                                                                                                                                                                                                             |
| ------------------ | ------- | ------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `replaceInventory` | boolean | `false` | `true`: the player's inventory is cleared before the items are given                                                                                                                                                                                                                                                                                |
| `items`            | list    | none    | The stacks to give. Each entry has an `item` (such as `minecraft:bread`, with extra data as elsewhere), a `count` of 1 or more, default 1, and an optional `slot`: a number from 0 to 40, or `head`, `chest`, `legs`, `feet` or `offhand`. An occupied slot falls back to normal giving, and a bad value logs an error and uses the first free slot |
| `once`             | boolean | `true`  | `true`: each player gets the items on the first login after the file appears, and never again. `false`: every login gives them                                                                                                                                                                                                                      |

The once flag is kept per player under the pack and file name, so a file added later gives its items to players who already joined. What does not fit in the inventory drops at the player's feet. An entry with no item or an unknown item is logged with the file name and the entry, and skipped.

`rdpl.schedule` runs a function later. `scripts/altar_placed.js` runs when a player places a gold block in the overworld. It uses the world's data, the player's data and a team's data, spawns a sheep, and shows a second action bar message five seconds later:

```json
{
  "event": "block_place",
  "filter": { "dimension": "minecraft:overworld", "block": "minecraft:gold_block" },
  "scriptFile": "scripts/altar_placed.js"
}
```

```js
if (rdpl.player) {
  var store = rdpl.data();
  var altars = (store.has("altars") ? store.get("altars") : 0) + 1;
  store.set("altars", altars);
  rdpl.data(rdpl.player).set("last_altar", pos.getX() + "," + pos.getY() + "," + pos.getZ());
  rdpl.teamData("shrine").set("founded", true);
  rdpl.addStage("shrine_builder");
  rdpl.world.summon("minecraft:sheep", pos.getX() + 0.5, pos.getY() + 1, pos.getZ() + 0.5, "{Color:11b}");
  rdpl.world.placeStructure("minecraft:igloo/top", pos.getX() + 3, pos.getY(), pos.getZ());
  rdpl.runCommand("playsound minecraft:entity.player.levelup master @s");
  rdpl.card("shrine:altar", "count=" + altars);
  rdpl.schedule(100, function () { rdpl.actionbar("The altar glows"); });
}
```

A `loot_drop` script changes what a mob drops through `drops`. This one removes the rotten flesh from a zombie's drops and adds an emerald:

```json
{
  "event": "loot_drop",
  "filter": { "entity": "minecraft:zombie" },
  "scriptFile": "scripts/zombie_drops.js"
}
```

```js
for (var i = drops.size() - 1; i >= 0; i--) {
  if (drops.stack(i).getItem().getDescriptionId() === "item.minecraft.rotten_flesh") {
    drops.remove(i);
  }
}
drops.add("minecraft:emerald", 1);
```

A `loot_roll` script works on any loot table's result, not only a mob's. This one adds an emerald to every roll of the pack's chest table, `data/shrine/loot_tables/chests/vault.json`, from the script `data/shrine/scripts/vault_roll.js`:

```json
{
  "event": "loot_roll",
  "filter": { "table": "shrine:chests/vault" },
  "scriptFile": "scripts/vault_roll.js"
}
```

```js
drops.add("minecraft:emerald", 1);
```

The loop counts down so that removing a stack does not shift the stacks it has not checked yet.

A registry script adds an item while the game loads. Its entry is in `scripts/registries/`, not `scripts/events/`:

```json
{
  "registry": "minecraft:item",
  "scriptFile": "scripts/my_items.js"
}
```

```js
var Item = java("net.minecraft.world.item.Item");
var Properties = java("net.minecraft.world.item.Item$Properties");
var Food = java("net.minecraft.world.food.FoodProperties$Builder");
var food = new Food().nutrition(4).saturationMod(0.3).build();
registry.register("shrine:script_food", new Item(new Properties().food(food)));
```

The registered name must use the pack's own namespace, here `shrine`. The item still needs a model, a texture and a lang entry to display correctly in game.

### Which JavaScript works

The engine is Rhino at the ES6 language level, in interpreted mode. These work:

- `var`, `let` and `const`, with `let` and `const` scoped to their block
- arrow functions, default parameters, and the spread and rest `...`
- template literals, such as `` `Visit ${visits}` ``
- destructuring of arrays and objects, in declarations and in parameters
- `for...of`, generators with `function*`, and `Symbol`
- `Map`, `Set`, `WeakMap` and `WeakSet`
- `JSON.parse` and `JSON.stringify`, and `Math`, including the `**` operator
- `??`, `??=` and `?.`
- string methods such as `includes`, `startsWith`, `repeat` and `at`, array methods such as `includes`, `at` and `flatMap`, and `Object.assign` and `Object.fromEntries`

These do not work:

- `class`. The parser rejects it as a reserved word, so a script that uses it does not compile. Use a function and an object instead.
- `async` and `await`, and `import` and `export`.
- `Packages` in any script. Use `java(className)` instead (see [What a script can reach](#what-a-script-can-reach)).
- Browser and Node names such as `console`, `setTimeout` and `require`. They do not exist in a script. Use `rdpl.schedule` to wait instead of `setTimeout`.

Every run starts with fresh variables: a `var` set in one run is gone in the next. Keep anything that must last in `rdpl.data()`.

A run stops after about 50 ms (see [Limits](#limits)). A call stack deeper than 200 fails.

### The values a script gets

Each event gives a script its own values (see the event kinds table). They are the game's own objects, so a script calls them by their Mojang method names, such as `pos.getX()` and `player.getScoreboardName()`. RDPL maps those names onto the game's obfuscated members.

The tables below list the common methods, but any method with a Mojang name works. The exception is a method that takes a game type as an argument, such as a `DamageSource`. An event script cannot call it, because a script cannot build one.

```js
var below = pos.below();
var id = String(state.getBlock());
if (id === "Block{minecraft:gold_block}" && player.isCreative()) { rdpl.actionbar("Creative break at " + below.getY()); }
```

`pos` (a block position):

| Member                                   | What it gives                         |
| ---------------------------------------- | ------------------------------------- |
| `getX()`, `getY()`, `getZ()`             | The coordinates, as numbers           |
| `above()`, `below()`                     | The position one block above or below |
| `north()`, `south()`, `east()`, `west()` | The position one block over           |
| `offset(x, y, z)`                        | The position moved by that much       |

`state` (a block state):

| Member                          | What it gives                                                             |
| ------------------------------- | ------------------------------------------------------------------------- |
| `getBlock()`                    | The block                                                                 |
| `String(state.getBlock())`      | The block's id inside `Block{...}`, such as `Block{minecraft:gold_block}` |
| `getBlock().getDescriptionId()` | The block's translation key, such as `block.minecraft.gold_block`         |
| `isAir()`                       | True for an air block                                                     |

`entity` and `player` (a player is an entity with more):

| Member                                          | What it gives                                                         |
| ----------------------------------------------- | --------------------------------------------------------------------- |
| `getName()`                                     | The name as a text component; call `getString()` on it for plain text |
| `getScoreboardName()`                           | A player's name as plain text, the name scoreboards use               |
| `getId()`, `getUUID()`                          | The numeric id, and the UUID (call `toString()` on it)                |
| `blockPosition()`                               | The block position it stands in                                       |
| `getX()`, `getY()`, `getZ()`                    | Its exact position, as numbers                                        |
| `isRemoved()`                                   | True when it has been removed                                         |
| `isOnFire()`, `isShiftKeyDown()`, `isInWater()` | Its state                                                             |
| `getHealth()`, `getMaxHealth()`                 | Health of a living entity, a mob or a player                          |
| `setHealth(value)`                              | Sets the health of a living entity                                    |
| `getMainHandItem()`                             | The stack in its main hand                                            |
| `level()`                                       | The world it is in                                                    |
| `getDisplayName()`                              | The name as shown in chat, as a text component                        |
| `getFoodData().getFoodLevel()` (player)         | The player's hunger value                                             |
| `isCreative()` (player)                         | True in creative mode                                                 |
| `giveExperienceLevels(n)` (player)              | Gives levels                                                          |
| `getTags()`                                     | The tags on the entity, including those `addStage` sets on a player   |

An item stack, such as `player.getMainHandItem()` or `drops.stack(0)`, has these methods:

- `getCount()` returns the number of items in the stack.
- `isEmpty()` returns true when the stack holds no item.
- `getItem().getDescriptionId()` returns the item's translation key, such as `item.minecraft.rotten_flesh`.
- `getHoverName()` returns the stack's name as a text component.

Plain values:

| Name         | In events                           | What it is                                                                                                                                                                                                                                                       |
| ------------ | ----------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `attacker`   | `entity_hurt`, `loot_drop`          | The attacking entity, or `null` for fall, fire and similar damage. Check it before use                                                                                                                                                                           |
| `damageType` | `entity_hurt`, `loot_drop`          | Text, the damage type's message id, such as `player`, `mob`, `fall`, `lava` or `drown`                                                                                                                                                                           |
| `amount`     | `entity_hurt`                       | The damage, as a number                                                                                                                                                                                                                                          |
| `from`, `to` | `dimension_change`, `entity_travel` | Dimension names, such as `minecraft:overworld` and `minecraft:the_nether`                                                                                                                                                                                        |
| `tick`       | `server_tick`, `entity_tick`        | The world time: the overworld's for `server_tick`                                                                                                                                                                                                                |
| `event`      | `mod_event`                         | The event object of the class named in `class`; its readable methods work                                                                                                                                                                                        |
| `drops`      | `loot_drop`, `loot_roll`            | The drop list, see below the event kinds table                                                                                                                                                                                                                   |
| `hurt`       | `entity_hurt`                       | The damage object. `hurt.getAmount()` is the damage and `hurt.setAmount(value)` replaces it with a number of zero or more. Both are the damage before armor, so armor and enchantments still reduce what the entity finally takes; zero cancels the hit's damage |
| `swept`      | `map_reset`                         | The number of entities the reset removed                                                                                                                                                                                                                         |
| `dimension`  | `entity_tick`                       | The dimension id the entity is in, such as `minecraft:overworld`                                                                                                                                                                                                 |
| `shooter`    | `projectile_hit`                    | The entity that shot the projectile, or `null` when it has none                                                                                                                                                                                                  |
| `target`     | `projectile_hit`                    | The entity the projectile hit, or `null` when it hit a block                                                                                                                                                                                                     |
| `hit`        | `projectile_hit`                    | `"entity"` or `"block"`, what the projectile hit                                                                                                                                                                                                                 |
| `facing`     | `block_interact`, item scripts      | The face as text: `down`, `up`, `north`, `south`, `west` or `east`                                                                                                                                                                                               |
| `table`      | `loot_roll`                         | The id of the loot table that was rolled, such as `minecraft:chests/simple_dungeon`                                                                                                                                                                              |
| `targetType` | `loot_roll`                         | What the table is for, taken from the start of its path, see below                                                                                                                                                                                               |
| `board`      | `board_move`, `board_end`           | The name of the board, as `game board start` set it                                                                                                                                                                                                              |
| `game`       | `board_move`, `board_end`           | The game file name, such as `chess`                                                                                                                                                                                                                              |
| `side`       | `board_move`                        | The name of the side that moved                                                                                                                                                                                                                                  |
| `piece`      | `board_move`                        | The name of the piece that moved                                                                                                                                                                                                                                 |
| `winner`     | `board_end`                         | The name of the winning side, or `draw`                                                                                                                                                                                                                          |
| `reason`     | `board_end`                         | How the game ended, such as `checkmate`, `resign` or `time`                                                                                                                                                                                                      |
| `card`       | `card_show`                         | The card rule key                                                                                                                                                                                                                                                |

`rdpl.level` is the server world. `rdpl.level.getBlockState(pos)` gives a block state, and `rdpl.level.getGameTime()` gives the game time.

### Where errors go

Every script message goes to `logs/rdpl.log` in the game folder. A failing script never crashes the game and never stops other scripts. A log line names a script file as `<namespace>:<path>`, such as `shrine:scripts/chest_broken.js`, and an inline script as `<entry file id>#<number>`.

| Case                                        | Line                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| ------------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| File named but missing                      | `Script <name> not found`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| Compile error (a typo, `class`)             | `Script <name> did not compile: <message>`, and the script is skipped until the next reload                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| Runtime error                               | `Script <name> failed: <message>`, then the script stack with line numbers                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| Past the time limit                         | `Script <name> took longer than 50 ms, stopped`, with 50 ms unless `timeLimitMs` says otherwise, and 5 ms for a client script                                                                                                                                                                                                                                                                                                                                                                                                 |
| Turned off                                  | `Script <name> (<side> side) is turned off until the next reload after <n> failures in a row; entry <id>; last error: <text>`, written when a script fails or runs too long three times in a row. A clean run starts the count again. `<side>` is `server` or `client`. On the server, the `disableOnError` setting says which kinds do this: empty means every kind except `block_place`, `block_break`, `entity_hurt`, `entity_spawn`, `entity_despawn` and `player_login`. A client script always does, and is only logged |
| Missing Java class                          | `Script <name> failed: The class <name> was not found`, when `java(className)` names a class that does not exist                                                                                                                                                                                                                                                                                                                                                                                                              |
| Class not usable on this side               | `Script <name> failed: The class <name> cannot be used on this side, it needs <class>, which is not here`, when the class needs another class that a dedicated server does not have                                                                                                                                                                                                                                                                                                                                           |
| Not an interface                            | `Script <name> failed: rdpl.implement: <interface> is not an interface`, when `rdpl.implement` names a class that is not an interface                                                                                                                                                                                                                                                                                                                                                                                         |
| Missing interface                           | `Script <name> failed: rdpl.implement: the interface <interface> was not found`, when `rdpl.implement` names a class that does not exist                                                                                                                                                                                                                                                                                                                                                                                      |
| Method without a function                   | `Script <name>: the implemented method <interface>.<method> has no function in the table, so it returns <zero value>`, when a call reaches a method the table lacks and the interface has no default for it                                                                                                                                                                                                                                                                                                                   |
| Method off the server thread                | `Script <name>: the implemented method <interface>.<method> was called off the server thread, so it did not run`, and the call returns the zero value                                                                                                                                                                                                                                                                                                                                                                         |
| Method returns the wrong type               | `Script <name>: the implemented method <interface>.<method> returned a value that is not a <type>: <message>`, and the call returns the zero value                                                                                                                                                                                                                                                                                                                                                                            |
| A scheduled function fails                  | `Script scheduled function took longer than 50 ms, stopped`, or `Script scheduled function failed: <message>`                                                                                                                                                                                                                                                                                                                                                                                                                 |
| A `when` script fails or times out          | `Entry <id> is held back: its when script <name> failed` for recipe rules, or `The when script <name> failed, so the entry it gates is held back` for cards, zones and events. The entry is skipped and the rest of the pack runs                                                                                                                                                                                                                                                                                             |
| Entry does not load                         | `<file id>: <reason>, ignoring it`, with the reasons listed under the event and registry tables                                                                                                                                                                                                                                                                                                                                                                                                                               |
| Too many scheduled functions                | `Script scheduler: too many scheduled script functions, dropped`, once; after that `rdpl.schedule` drops further functions without a line, until a reload                                                                                                                                                                                                                                                                                                                                                                     |
| One script has too many scheduled functions | `Script scheduler: <name> has <N> scheduled functions waiting, dropped one`, logged once per script until the queue empties. `N` is `maxScheduledPerScript`, and further ones are dropped with no log line                                                                                                                                                                                                                                                                                                                    |
| Over the tick budget                        | `Scripts used the <N> ms budget of this tick, the rest wait for the next tick`, logged once per tick. `N` is `tickBudgetMs`. A script run that would start after that is skipped until the next tick, and due scheduled functions wait in the queue                                                                                                                                                                                                                                                                           |
| Past `errorLogLimit`                        | `Script <name> has logged <N> errors, its later errors are not logged until the next reload`, once per script, at the first error after `N`. `N` is `errorLogLimit`                                                                                                                                                                                                                                                                                                                                                           |

A script that did not compile stays failed until `/rdplserver reload`. Fix the file, then reload.

Using `Packages` in a script is not a refusal. The name does not exist there, so the log shows `Script <name> failed:` with a reference error for it.

### Script events

`data/<namespace>/scripts/events/*.json`

The file name is up to you. RDPL reads every JSON file in the folder, and entries from several files all apply. Each file is one entry: the event to listen for, an optional filter, and the script to run when the event fires.

```json
{
  "event": "block_place",
  "filter": { "block": "#ftb:trophies" },
  "scriptFile": "scripts/trophy_altar.js"
}
```

```json
{
  "event": "item_use",
  "filter": { "item": "minecraft:clock" },
  "when": { "advancement": "mypack:timekeeper", "dimension": "minecraft:overworld" },
  "runs": "mypack:clock/tell_time",
  "cancel": true,
  "deny": "You do not know how to read this yet"
}
```

| Key           | Required                      | Value                                                | Default                                       | What it does                                                                                                                                                                                                                                                                                                                                                                      |
| ------------- | ----------------------------- | ---------------------------------------------------- | --------------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`    | no                            | list of strings                                      | none                                          | Mod ids, pack namespaces or `config:` options that must be present, as in any definition                                                                                                                                                                                                                                                                                          |
| `event`       | yes                           | an event kind                                        | none                                          | The event to listen for, from the table below                                                                                                                                                                                                                                                                                                                                     |
| `every`       | no                            | int ticks                                            | `1`; `20` for `player_tick` and `server_tick` | Runs only on ticks where the world time is a multiple of this. Checked before the script runs. Below 1 is logged and the entry skipped                                                                                                                                                                                                                                            |
| `filter`      | no                            | object                                               | all                                           | Narrows the event to matching ones. Checked before the script runs, see the filter keys below                                                                                                                                                                                                                                                                                     |
| `script`      | no                            | text                                                 | none                                          | Inline JavaScript to run                                                                                                                                                                                                                                                                                                                                                          |
| `scriptFile`  | no                            | path                                                 | none                                          | A path under `scripts/` in the same namespace, ending in `.js`                                                                                                                                                                                                                                                                                                                    |
| `class`       | `mod_event` only              | text                                                 | none                                          | The full name of the event class a `mod_event` entry listens for. See below                                                                                                                                                                                                                                                                                                       |
| `bus`         | `mod_event` only              | text                                                 | `forge`                                       | The event bus the class is posted on. Only `forge` is accepted on this version                                                                                                                                                                                                                                                                                                    |
| `subclasses`  | `mod_event` only              | boolean                                              | `false`                                       | `true` also runs the entry for every event class that extends `class`                                                                                                                                                                                                                                                                                                             |
| `hook`        | `mod_event` only              | object                                               | none                                          | Listens through a method of another mod instead of a Forge event. Takes the place of `class`; see Hooks outside the loader bus below                                                                                                                                                                                                                                              |
| `when`        | no                            | object                                               | none                                          | The conditions every other file takes, as in a dialog's `when`: `advancement`, `dimension`, `scoreAtLeast` with `objective`, `team`, `data`, `gate` and the rest. Checked for the player of the event; an event with no player never passes a `when`                                                                                                                              |
| `runs`        | no                            | text                                                 | none                                          | Started for the player: `mypack:name` runs a function, `card:<id>` shows a card, `dialog:<id>` opens a dialog, `command:<line>` runs a command, a pack command included. `runsFor` and `runsAs` change who it is started for. Without a player, a function runs at the event position; a card or dialog is refused at load unless `runsFor` is `everyone`, `dimension` or `claim` |
| `runsFor`     | no                            | `player`, `team`, `dimension`, `everyone` or `claim` | `player`                                      | Who `runs` is started for. Needs a valid `runs`; a bad value or a missing `runs` skips the entry. An event with no player needs `everyone`, `dimension` or `claim` to show a card or dialog, never `team`. A player without a team counts as a team of one                                                                                                                        |
| `runsAs`      | no                            | `player` or `entity`                                 | `player`                                      | What `runs` is started as. Needs a valid `runs`; a bad value or a missing `runs` skips the entry                                                                                                                                                                                                                                                                                  |
| `cancel`      | no                            | bool                                                 | `false`                                       | Stops the event where it can be stopped. Listed per event below; on one that cannot be stopped it is logged and ignored                                                                                                                                                                                                                                                           |
| `deny`        | no                            | text                                                 | none                                          | Shown to the player when `when` fails, as a message bar line, or a card as `card:<id>`. Shown at most every two seconds per entry                                                                                                                                                                                                                                                 |
| `denyCancels` | no                            | bool                                                 | `false`                                       | A failed `when` cancels the event. Needs `when` and an event that can be canceled                                                                                                                                                                                                                                                                                                 |
| `saveHealth`  | no                            | number above `0`                                     | none                                          | On `entity_death` with `cancel` or `denyCancels`, the health the saved entity is left with                                                                                                                                                                                                                                                                                        |
| `priority`    | `mod_event` with `class` only | `highest`, `high`, `normal`, `low` or `lowest`       | `low`                                         | The priority the event is listened for at                                                                                                                                                                                                                                                                                                                                         |

An entry with both `script` and `scriptFile` is skipped and logged as an error. An entry needs at least one of `runs`, `cancel` and a script, otherwise it is skipped and logged. When `when` fails, `runs`, `cancel` and the script are all skipped, and an entry with `denyCancels` cancels the event. A `when` script that fails, times out or does not compile counts as false, so the entry is skipped the same way and the log names it.

A `detector_change` entry, in `assets/<namespace>/scripts/events/`:

```json
{
  "event": "detector_change",
  "filter": { "detector": "gate_sensor", "dimension": "overworld" },
  "runs": "function mypack:gate_toggled"
}
```

Filter keys:

| Key           | Value                                                               | Matches                                                                                                                                  |
| ------------- | ------------------------------------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------- |
| `dimension`   | dimension id, or a list of them                                     | The dimension the event happens in                                                                                                       |
| `block`       | block id, or a `#` form                                             | The block placed or broken                                                                                                               |
| `detector`    | detector name, or a list of them                                    | The `detector` name of the block that changed                                                                                            |
| `entity`      | entity id                                                           | The entity the event is about                                                                                                            |
| `item`        | item id, or a `#` form                                              | The item in the main hand of the player, attacker or placer, see below                                                                   |
| `biomes`      | biome name, or a list of them                                       | The biome at the position of the event, named as in a card rule's `biomes`                                                               |
| `raid`        | raid id, or a list of them                                          | The raid the event is about, for `raid_start`, `raid_wave` and `raid_end`. A name with no namespace takes the namespace of the pack file |
| `caveRegions` | cave region key, or a list of them                                  | The cave region at the position of the event. A key without a namespace takes the namespace of the pack file                             |
| `rank`        | rank key, or a list of them                                         | The rank the entity of the event carries, see below. A key without a namespace takes the namespace of the pack file                      |
| `gate`        | gate name, or a list of them                                        | The gate the event is about, for the `gate_` events                                                                                      |
| `portal`      | portal name, or a list of them                                      | The portal the event is about, for `portal_lit` and `portal_travel`                                                                      |
| `portway`     | portway name, or a list of them                                     | The portway the event is about, for the `portway_` events                                                                                |
| `container`   | container name, or a list of them                                   | The pack container the event is about, for `container_open` and `container_close`                                                        |
| `game`        | game file name, or a list of them                                   | The board game the event is about, for `board_move` and `board_end`, named as the game file is, such as `chess`                          |
| `command`     | command name                                                        | The command name, for `command_run`                                                                                                      |
| `advancement` | advancement id                                                      | The advancement id, for `advancement`                                                                                                    |
| `button`      | `left` or `right`                                                   | The mouse button, for `block_click`                                                                                                      |
| `keybind`     | keybind id, such as `mypack:board`                                  | The keybind pressed, for `key_press`. See Keybind files                                                                                  |
| `stage`       | stage name, or a list of them                                       | The stage that changed, for `stage_change`                                                                                               |
| `change`      | `added` or `removed`                                                | Whether the stage was added or removed, for `stage_change`                                                                               |
| `food`        | `true`                                                              | The item is any food. Works wherever `item` does                                                                                         |
| `kinds`       | `living`, `projectile`, `arrow` or `nonliving`, or a list of them   | The kind of entity, for `entity_spawn` only. Without it only `living` matches, and pack mobs count as living                             |
| `team`        | team name, or a list of them                                        | The team of the player or entity the event is about                                                                                      |
| `claim`       | player or team name, or a list of them                              | The owner of the claim at the position of the event                                                                                      |
| `structure`   | structure name, or a list of them                                   | The structure at the position of the event                                                                                               |
| `season`      | season name, or a list of them                                      | The current season                                                                                                                       |
| `network`     | network name, or a list of them                                     | The network, for `portway_refused` and `portway_arrive`                                                                                  |
| `table`       | loot table id, or a list of them                                    | The loot table, for `loot_roll`                                                                                                          |
| `targetType`  | `chest`, `block`, `entity`, `fishing` or `other`, or a list of them | The kind of loot table, for `loot_roll`                                                                                                  |
| `zone`        | zone name, or a list of them                                        | The zone, for `zone_denied`                                                                                                              |
| `lock`        | lock name, or a list of them                                        | The item lock, for `item_lock_hit`                                                                                                       |
| `group`       | group name, or a list of them                                       | The turn group, for `turn_start` and `turn_end`                                                                                          |
| `data`        | data key, or a list of them                                         | The data that changed, for `data_change`                                                                                                 |

An event with no block never matches a `block` filter. An `entity_hurt`, `entity_spawn`, `entity_despawn` or `player_login` entry with a `block` key therefore never runs.

The `item` filter checks these hands:

- `entity_hurt` and `loot_drop`: the main hand of the attacker, which can be a mob.
- `block_break`, `player_login`, `block_harvest` and `weight_tier`: the main hand of the player.
- `block_place`: the hand the player placed the block with. When the placer is not a player, the main hand of the placer.
- `item_use`, `item_consume`, `item_craft`, `item_pickup`, `item_toss` and `trade`: the stack the event is about, the one used, crafted, picked up, dropped or received in the trade.

Every event kind gets `pos`, `entity`, `player` and `item` besides the values below, so a script never needs to know which event it runs for. `pos` is the position of the event (the world origin for `server_tick` and `map_reset`). `entity` is the entity the event is about, or `null`. `player` is that entity when it is a player, otherwise the player behind the event, such as the attacker or the killer, or `null`. `item` is the stack the `item` filter checks, which is empty when there is none. The values below are the ones an event adds or names for itself. A `mod_event` gets the same four from its event.

Event kinds:

| Event                | When it fires                                                                                                                                                                                                                                             | Values the script gets                                                                                                                                          | `"cancel"` works                      |
| -------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------- | ------------------------------------- |
| `block_place`        | A block is placed                                                                                                                                                                                                                                         | `rdpl`, `pos`, `state`, `entity` (the placer)                                                                                                                   | Yes                                   |
| `block_break`        | A player breaks a block                                                                                                                                                                                                                                   | `rdpl`, `pos`, `state`, `player`                                                                                                                                | Yes                                   |
| `entity_hurt`        | A living entity, players included, is about to take damage; not one that is invulnerable to it, already dead, or fire resistant against fire damage                                                                                                       | `rdpl`, `entity`, `attacker`, `damageType`, `amount`, `hurt`                                                                                                    | Yes                                   |
| `entity_spawn`       | A mob enters the world for the first time (not players)                                                                                                                                                                                                   | `rdpl`, `entity`                                                                                                                                                | Yes, and the entity never appears     |
| `entity_despawn`     | A mob despawns, or an entity variant's timed removal ends it                                                                                                                                                                                              | `rdpl`, `entity`                                                                                                                                                | Yes                                   |
| `entity_tick`        | Every `every` ticks (20) for each loaded entity that is not a player. Filters: `entity`, `dimension`, `biomes`, `caveRegions`                                                                                                                             | `rdpl`, `entity`, `pos`, `tick`, `dimension`                                                                                                                    | No                                    |
| `projectile_hit`     | An arrow, fireball or thrown item hits an entity or a block. `entity` is the projectile, so the `entity` filter names it, such as `minecraft:arrow`. Filters: `entity`, `dimension`, `biomes`                                                             | `rdpl`, `entity` (the projectile), `shooter`, `target`, `hit` (`"entity"` or `"block"`), `pos`, `player` (when a player shot it)                                | Yes, and the impact stops             |
| `player_login`       | A player joins                                                                                                                                                                                                                                            | `rdpl`, `player`                                                                                                                                                | No                                    |
| `player_tick`        | Every `every` ticks, for each player, after the tick                                                                                                                                                                                                      | `rdpl`, `player`, `pos`                                                                                                                                         | No                                    |
| `server_tick`        | Every `every` ticks, once, after the tick                                                                                                                                                                                                                 | `rdpl` (the overworld), `tick` (the world time)                                                                                                                 | No                                    |
| `dimension_change`   | A player has arrived in another dimension                                                                                                                                                                                                                 | `rdpl`, `player`, `from`, `to` (dimension names such as `minecraft:the_nether`)                                                                                 | No                                    |
| `loot_drop`          | A mob has died and its drops are about to appear (`"cancel"` clears them)                                                                                                                                                                                 | `rdpl`, `entity`, `attacker`, `damageType` (the damage type's message id), `drops`                                                                              | Yes                                   |
| `loot_roll`          | A loot table is rolled and its drops are about to appear, for a chest, block, mob, fishing catch, gift, barter or dig. `"cancel"` clears them                                                                                                             | `rdpl`, `pos`, `entity`, `player`, `drops`, `table`, `targetType`                                                                                               | Yes, and it clears the drops          |
| `entity_travel`      | An entity is about to go to another dimension                                                                                                                                                                                                             | `rdpl`, `entity`, `from`, `to` (dimension names such as `minecraft:the_nether`)                                                                                 | Yes, and the entity stays where it is |
| `mod_event`          | The event named by `class` fires on the server                                                                                                                                                                                                            | `rdpl`, `event`, `player`                                                                                                                                       | Yes, when that event can be canceled  |
| `pregen_done`        | A pregeneration has finished. A stopped one does not fire it                                                                                                                                                                                              | `rdpl`                                                                                                                                                          | No                                    |
| `map_reset`          | A map reset has finished                                                                                                                                                                                                                                  | `rdpl`, `swept`                                                                                                                                                 | No                                    |
| `firework_burst`     | A rocket of an item with a `firework` detonates                                                                                                                                                                                                           | `rdpl`, `firework`, `pos`                                                                                                                                       | No                                    |
| `bell_ring`          | A bell block of a pack is about to ring, from a click, a projectile or redstone (`"cancel"` stops the ring)                                                                                                                                               | `rdpl`, `pos`, `state`, `player` (none when no player rang it)                                                                                                  | Yes, and the bell stays silent        |
| `portal_lit`         | A dimension portal frame is lit, by its igniter or by a fluid                                                                                                                                                                                             | `rdpl`, `pos` (the first portal block), `player` (none for a fluid), `portal`                                                                                   | No                                    |
| `portal_travel`      | A player travels through a dimension portal block                                                                                                                                                                                                         | `rdpl`, `pos`, `player`, `portal`                                                                                                                               | No                                    |
| `gate_unlock`        | A gate opens for a player, at the same moment as `gate_open`                                                                                                                                                                                              | `rdpl`, `player`, `gate`                                                                                                                                        | No                                    |
| `gate_refused`       | A gate turns a player back                                                                                                                                                                                                                                | `rdpl`, `player`, `gate`                                                                                                                                        | No                                    |
| `portway_activate`   | A player activates a portway by right-clicking it                                                                                                                                                                                                         | `rdpl`, `pos`, `player`, `portway`, `network`                                                                                                                   | No                                    |
| `portway_travel`     | A portway trip has passed every check and is about to happen                                                                                                                                                                                              | `rdpl`, `player`, `from` (the portway it leaves, empty for an item), `to` (the target), `portway` (the target), `network`                                       | Yes, the trip is refused              |
| `board_move`         | A move has been played on a board game, by a player or the computer                                                                                                                                                                                       | `rdpl`, `pos`, `player` (the first online holder of the side that moved, empty when the computer moved), `board`, `game`, `side`, `from`, `to`, `piece`         | No                                    |
| `board_end`          | A board game has ended, by a result, a resignation, an agreement or the clock. Ending a board with `game board end` does not fire it                                                                                                                      | `rdpl`, `pos`, `board`, `game`, `winner` (a side name, or `draw`), `reason`                                                                                     | No                                    |
| `container_open`     | A player opens a pack container block                                                                                                                                                                                                                     | `rdpl`, `pos`, `player`, `container`                                                                                                                            | Yes                                   |
| `gate_open`          | A gate opens for a player                                                                                                                                                                                                                                 | `rdpl`, `player`, `gate`                                                                                                                                        | No                                    |
| `card_show`          | A card rule has shown its card to a player                                                                                                                                                                                                                | `rdpl`, `player`, `card`                                                                                                                                        | No                                    |
| `hearts_change`      | A hearts reward or loss was granted to a player                                                                                                                                                                                                           | `rdpl`, `player`, `reward` (the entry's `id`), `loss`                                                                                                           | No                                    |
| `player_downed`      | A player goes down instead of dying, see Going down                                                                                                                                                                                                       | `rdpl`, `player`, `by` (the entity that dealt the blow, or empty)                                                                                               | No                                    |
| `player_revived`     | A downed player is revived by a teammate                                                                                                                                                                                                                  | `rdpl`, `player`, `by` (the reviver)                                                                                                                            | No                                    |
| `exposure_level`     | A player's level in a hazard changes, up or down                                                                                                                                                                                                          | `rdpl`, `player`, `hazard`, `from`, `to`                                                                                                                        | No                                    |
| `order_done`         | A work order has been filled, once for each player it rewards                                                                                                                                                                                             | `rdpl`, `player`, `sign` (the order's `sign` word)                                                                                                              | No                                    |
| `round_start`        | A round opens, after the teams are placed                                                                                                                                                                                                                 | `rdpl`                                                                                                                                                          | No                                    |
| `round_end`          | A round ends, whether by time, score, a winner or a reset                                                                                                                                                                                                 | `rdpl`, `objective` (the ended objective), `winner` (the winning team or player's shown name, empty when there is none)                                         | No                                    |
| `team_join`          | A player joins a team, by a command, a card, a pick or a draw                                                                                                                                                                                             | `rdpl`, `player`, `team` (the team's name), `teamName` (its shown name)                                                                                         | No                                    |
| `team_leave`         | A player leaves a team, including by moving to another                                                                                                                                                                                                    | `rdpl`, `player`, `team` (the team's name), `teamName` (its shown name)                                                                                         | No                                    |
| `intro_done`         | A player has finished the world intro                                                                                                                                                                                                                     | `rdpl`, `player`                                                                                                                                                | No                                    |
| `player_logout`      | A player leaves                                                                                                                                                                                                                                           | `rdpl`, `player`                                                                                                                                                | No                                    |
| `player_respawn`     | A player has respawned                                                                                                                                                                                                                                    | `rdpl`, `player`                                                                                                                                                | No                                    |
| `player_death`       | A player is dying                                                                                                                                                                                                                                         | `rdpl`, `entity`, `attacker`, `damageType`                                                                                                                      | No                                    |
| `entity_death`       | A living entity other than a player is dying                                                                                                                                                                                                              | `rdpl`, `entity`, `attacker`, `damageType`                                                                                                                      | Yes                                   |
| `entity_phase`       | An entity variant moves into another health phase or back to its base, see Phases. Does not fire for a player                                                                                                                                             | `rdpl`, `entity`, `from`, `to` (phase numbers, `0` for the base)                                                                                                | No                                    |
| `block_interact`     | A player right clicks a block                                                                                                                                                                                                                             | `rdpl`, `pos`, `state`, `player`, `facing`, `hand`                                                                                                              | Yes                                   |
| `item_use`           | A player right-clicks with an item, in the air or on a block. A click on a block can fire it for the block and again for the item                                                                                                                         | `rdpl`, `pos` (null for a click in the air), `player`, `item`, `hand`, and `state` when a block was clicked                                                     | Yes                                   |
| `block_click`        | A player left or right clicks a block (`"cancel"` stops it)                                                                                                                                                                                               | `rdpl`, `pos`, `state`, `player`, `hand`, `button`                                                                                                              | Yes                                   |
| `entity_interact`    | A player right clicks an entity (`"cancel"` stops it)                                                                                                                                                                                                     | `rdpl`, `entity`, `player`, `hand`                                                                                                                              | Yes                                   |
| `chat`               | A player sends a chat message. A script that returns the text `"cancel"` cancels the message; any other text it returns replaces the message                                                                                                              | `rdpl`, `player`, `message`                                                                                                                                     | Yes                                   |
| `command_run`        | A command is about to run (`"cancel"` stops it)                                                                                                                                                                                                           | `rdpl`, `command`, `args`, `sender`, `player` (when a player sent it)                                                                                           | Yes                                   |
| `explosion`          | An explosion is about to break blocks. `"cancel"` keeps the blocks; entities are still hurt                                                                                                                                                               | `rdpl`, `pos`, `blocks`, `entity`                                                                                                                               | Yes                                   |
| `advancement`        | A player earns an advancement                                                                                                                                                                                                                             | `rdpl`, `player`, `id`                                                                                                                                          | No                                    |
| `container_close`    | A player closes a pack container block                                                                                                                                                                                                                    | `rdpl`, `pos`, `player`, `container`                                                                                                                            | No                                    |
| `inventory_change`   | A slot of a player's inventory changes. While a window such as a chest is open the change is reported when it closes                                                                                                                                      | `rdpl`, `player`, `slot`, `item`                                                                                                                                | No                                    |
| `server_started`     | The server has started                                                                                                                                                                                                                                    | `rdpl` (the overworld)                                                                                                                                          | No                                    |
| `server_stopping`    | The server is about to stop                                                                                                                                                                                                                               | `rdpl` (the overworld)                                                                                                                                          | No                                    |
| `level_tick`         | Every `every` ticks (20), in each dimension                                                                                                                                                                                                               | `rdpl`, `tick`, `dimension`                                                                                                                                     | No                                    |
| `block_random_tick`  | A block gets a random tick                                                                                                                                                                                                                                | `rdpl`, `pos`, `state`                                                                                                                                          | No                                    |
| `detector_change`    | A pack block with a `detector` key sees its redstone power turn on or off. Filters: `detector`, `dimension`, `block`, `biomes`, `caveRegions`                                                                                                             | `rdpl`, `pos`, `state`, `detector`, `powered`                                                                                                                   | No                                    |
| `block_fall_start`   | A block starts to fall                                                                                                                                                                                                                                    | `rdpl`, `pos`, `state`, `entity`                                                                                                                                | No                                    |
| `block_fall_end`     | A falling block lands and is placed at its landing spot. It does not fire when the block breaks instead                                                                                                                                                   | `rdpl`, `pos`, `state`, `entity`                                                                                                                                | No                                    |
| `block_pick`         | A creative player picks a block with the middle button                                                                                                                                                                                                    | `rdpl`, `pos`, `state`, `item`, `player`                                                                                                                        | No                                    |
| `item_consume`       | A player finishes using an item, such as eating or drinking                                                                                                                                                                                               | `rdpl`, `player`, `item`, `phase` (`"start"` or `"finish"`)                                                                                                     | Yes, at `start`                       |
| `item_craft`         | A player takes a crafted or smelted item out of a crafting grid or a furnace                                                                                                                                                                              | `rdpl`, `player`, `item`, `source` (`"craft"` or `"smelt"`)                                                                                                     | No                                    |
| `item_pickup`        | A player picks up a dropped item                                                                                                                                                                                                                          | `rdpl`, `player`, `item`, `phase` (`"before"` or `"after"`)                                                                                                     | Yes, at `before`                      |
| `item_toss`          | A player drops an item                                                                                                                                                                                                                                    | `rdpl`, `player`, `item`                                                                                                                                        | Yes                                   |
| `block_harvest`      | A player harvests a ripe crop by right-click, see Right-click harvest                                                                                                                                                                                     | `rdpl`, `pos`, `state` (the crop before it was harvested), `player`, `fortune`, `replant`                                                                       | No                                    |
| `trade`              | A player completes a villager trade                                                                                                                                                                                                                       | `rdpl`, `entity` (the villager), `player`, `item` (what the player got), `bought`, `boughtSecond`, `sold` (item stacks of the trade)                            | No                                    |
| `weight_tier`        | A player's carried weight moves into another tier of the item weights rule, or out of every tier                                                                                                                                                          | `rdpl`, `player`, `from`, `to` (tier numbers counted from `0`, `-1` for no tier)                                                                                | No                                    |
| `structure_place`    | A structure from a pack is written into the world: a structure map, a dungeon or a village plot. It fires once for each structure, in the chunk that holds its origin, and runs while the world generates                                                 | `rdpl`, `pos` (the structure's origin), `id` (the structure's key), `dimension`                                                                                 | No                                    |
| `structure_respawn`  | A respawning structure has been reset (its `respawn` rule ran)                                                                                                                                                                                            | `rdpl`, `pos` (the structure's origin), `id` (the structure's key), `dimension`                                                                                 | No                                    |
| `raid_start`         | A raid starts, with no player                                                                                                                                                                                                                             | `rdpl`, `raid` (the raid id), `waves` (how many waves it has)                                                                                                   | No                                    |
| `raid_wave`          | A wave of a raid arrives, with no player                                                                                                                                                                                                                  | `rdpl`, `raid`, `wave` (the wave that arrived), `waves`                                                                                                         | No                                    |
| `raid_end`           | A raid ends, won or lost, with no player                                                                                                                                                                                                                  | `rdpl`, `raid`, `wave`, `waves`, `won` (`true` for a win)                                                                                                       | No                                    |
| `dialog_pick`        | A player picks a reply, after its `sets`, `runs`, `card` and `loot`, before the talk moves to its next node                                                                                                                                               | `rdpl`, `dialog`, `node`, `reply` (the number picked), `text` (the reply's text)                                                                                | No                                    |
| `dialog_end`         | A talk ends, after its `closes` function runs                                                                                                                                                                                                             | `rdpl`, `dialog`, `node`                                                                                                                                        | No                                    |
| `environment_change` | An environment turns on or off in a dimension, by a command or a season. Loading a saved world never fires it                                                                                                                                             | `rdpl`, `dimension`, `environment` (the first environment that turned on, or empty), `entered` and `left` (lists of names), `pos` (the dimension's spawn point) | No                                    |
| `dice_roll`          | A roll of `/rdplserver game` or of an item that `rolls` is announced, after its card rules                                                                                                                                                                | `rdpl`, `pos`, `player` (none for the console or a command block), `what`, `total`                                                                              | No                                    |
| `key_press`          | A player presses a keybind of a pack, after the keybind's `runs` has started. The keybind's `cooldown` applies first, so a press inside it fires nothing. See Keybind files                                                                               | `rdpl`, `player`, `keybind` (the keybind's id)                                                                                                                  | No                                    |
| `stage_change`       | A stage is added to or removed from a player, by a command, a script or another mod, on a pack's tag stages or on GameStages when it is present. It fires once for each real change: adding a stage the player already holds fires nothing                | `rdpl`, `player`, `stage` (the stage name), `change` (`"added"` or `"removed"`), `added` (`true` for an added stage)                                            | No                                    |
| `air_click`          | A player left clicks at nothing: the arm swings with no block and no entity hit. It fires for the main hand only, never when the same tick hit an entity or a block, never when the server finds a block in the player's reach, and never for a spectator | `rdpl`, `player`, `hand`, `button` (`"left"`)                                                                                                                   | No                                    |
| `claim_enter`        | A player enters a claim                                                                                                                                                                                                                                   | `rdpl`, `player`, `claim`                                                                                                                                       | No                                    |
| `claim_leave`        | A player leaves a claim                                                                                                                                                                                                                                   | `rdpl`, `player`, `claim`                                                                                                                                       | No                                    |
| `claim_denied`       | A claim stops a player                                                                                                                                                                                                                                    | `rdpl`, `player`, `claim`                                                                                                                                       | No                                    |
| `zone_denied`        | A zone rule stops a player. Filters: `zone`                                                                                                                                                                                                               | `rdpl`, `player`, `zone`                                                                                                                                        | No                                    |
| `item_lock_hit`      | An item lock stops a player. Filters: `lock`                                                                                                                                                                                                              | `rdpl`, `player`, `lock`, `item` (the locked stack)                                                                                                             | No                                    |
| `carry_pickup`       | A player picks up a block to carry it                                                                                                                                                                                                                     | `rdpl`, `player`, `item` (the block)                                                                                                                            | No                                    |
| `carry_putdown`      | A player puts a carried block down                                                                                                                                                                                                                        | `rdpl`, `player`, `item` (the block)                                                                                                                            | No                                    |
| `soulbound_keep`     | A player keeps a soulbound item                                                                                                                                                                                                                           | `rdpl`, `player`, `slot`, `item`                                                                                                                                | No                                    |
| `sleep_start`        | A player tries to use a bed, before the game's own checks, so it also fires when the game then refuses the sleep                                                                                                                                          | `rdpl`, `player`                                                                                                                                                | No                                    |
| `sleep_end`          | A player wakes up                                                                                                                                                                                                                                         | `rdpl`, `player`                                                                                                                                                | No                                    |
| `first_join`         | A player joins for the first time                                                                                                                                                                                                                         | `rdpl`, `player`                                                                                                                                                | No                                    |
| `data_change`        | A data value changes. Filters: `data`                                                                                                                                                                                                                     | `rdpl`, `player`, `data`                                                                                                                                        | No                                    |
| `gate_spent`         | A gate is spent. Filters: `gate`                                                                                                                                                                                                                          | `rdpl`, `player`, `gate`                                                                                                                                        | No                                    |
| `biome_enter`        | A player enters a biome                                                                                                                                                                                                                                   | `rdpl`, `player`, `biome`                                                                                                                                       | No                                    |
| `structure_enter`    | A player enters a structure                                                                                                                                                                                                                               | `rdpl`, `player`, `structure`                                                                                                                                   | No                                    |
| `cave_region_enter`  | A player enters a cave region                                                                                                                                                                                                                             | `rdpl`, `player`, `region`                                                                                                                                      | No                                    |
| `portway_refused`    | A portway trip is refused. Filters: `portway`, `network`                                                                                                                                                                                                  | `rdpl`, `player`, `portway`, `network`, `reason`                                                                                                                | No                                    |
| `portway_arrive`     | A player arrives by a portway. Filters: `portway`, `network`                                                                                                                                                                                              | `rdpl`, `player`, `portway`, `network`, `reason`                                                                                                                | No                                    |
| `turn_start`         | A turn starts, with no player. Filters: `group`                                                                                                                                                                                                           | `rdpl`, `group`                                                                                                                                                 | No                                    |
| `turn_end`           | A turn ends, with no player. Filters: `group`                                                                                                                                                                                                             | `rdpl`, `group`                                                                                                                                                 | No                                    |
| `season_change`      | The season changes, with no player                                                                                                                                                                                                                        | `rdpl`, `season`, `from`, `to`                                                                                                                                  | No                                    |
| `craft_denied`       | A player is stopped from crafting                                                                                                                                                                                                                         | `rdpl`, `player`, `rule`, `output`                                                                                                                              | No                                    |

A script whose final value is the string `"cancel"` cancels the event, where the table says `"cancel"` works. `item_consume` and `item_pickup` are the exception: each fires twice, told apart by `phase`. An entry with `cancel` or `denyCancels` runs at `start` or `before`, every other entry at `finish` or `after`, so a script that only returns `"cancel"` does not cancel these two. An event that a zone rule or another mod already canceled never reaches a script. `entity_despawn` does not fire for kills, chunk unloads or `/kill`, nor when Peaceful removes a mob.

Every event that has filter keys reads `dimension`, `biomes`, `caveRegions`, `structure`, `season` and `claim`, and also `team` and `rank` when a player or entity can be involved. There are two exceptions:

- `level_tick`, `environment_change` and `season_change` read `dimension` and `season` only.
- `server_tick`, `server_started`, `server_stopping`, `round_start`, `round_end` and the `pack:` events read none.

The newer kinds read only some filter keys:

- `player_tick`, `dimension_change`, `chat` and `inventory_change` read `dimension`, `item`, `biomes` and `caveRegions`.
- `loot_drop`, `entity_travel`, `map_reset`, `pregen_done`, `card_show`, `order_done`, `dialog_pick`, `dialog_end`, `hearts_change`, `player_downed`, `player_revived`, `exposure_level`, `player_logout`, `player_respawn`, `player_death`, `entity_death`, `entity_phase`, `entity_interact`, `item_use`, `item_consume`, `item_craft`, `item_pickup`, `item_toss`, `trade`, `weight_tier`, `team_join`, `team_leave`, `intro_done`, `dice_roll`, `claim_enter`, `claim_leave`, `claim_denied`, `carry_pickup`, `carry_putdown`, `soulbound_keep`, `sleep_start`, `sleep_end`, `biome_enter`, `structure_enter`, `cave_region_enter`, `first_join` and `craft_denied` read `dimension`, `entity`, `item`, `rank`, `biomes` and `caveRegions`.
- `gate_spent` reads `dimension`, `entity`, `item`, `rank`, `biomes`, `caveRegions` and `gate`. `zone_denied` reads the same with `zone`, `item_lock_hit` with `lock`, `data_change` with `data`, and `portway_refused` and `portway_arrive` with `portway` and `network`.
- `turn_start` and `turn_end` read `dimension` and `group`; `season_change` reads `dimension` and `season`.
- `loot_roll` reads `dimension`, `entity`, `table` and `targetType`.
- `block_interact`, `block_harvest`, `block_place`, `block_break`, `entity_hurt`, `entity_spawn` and `entity_despawn` read every key.
- `block_click` reads `dimension`, `block`, `item`, `biomes`, `caveRegions` and `button`.
- `block_random_tick`, `block_fall_start` and `block_fall_end` read `dimension`, `block`, `biomes` and `caveRegions`; `block_pick` reads `dimension`, `block`, `item` and `biomes`.
- `bell_ring` reads `dimension` and `block`.
- `entity_tick` and `explosion` read `dimension`, `entity`, `biomes` and `caveRegions`; `projectile_hit` reads `dimension`, `entity` and `biomes`, where `entity` names the projectile.
- `structure_place`, `structure_respawn` and `firework_burst` read `dimension`, `biomes` and `caveRegions`; `environment_change` and `level_tick` read `dimension`.
- `raid_start`, `raid_wave` and `raid_end` read `dimension` and `raid`.
- `gate_open`, `gate_unlock` and `gate_refused` read `dimension`, `entity`, `item`, `rank`, `biomes`, `caveRegions` and `gate`. `portal_lit` and `portal_travel` read the same with `portal`, `portway_activate` and `portway_travel` with `portway`, and `container_open` with `container`. `container_close` reads `container` only.
- `board_move` and `board_end` read `dimension` and `game`; `command_run` reads `dimension` and `command`; `advancement` reads `dimension` and `advancement`.
- `mod_event` reads `dimension` and `rank`.
- `server_tick`, `server_started`, `server_stopping`, `round_start`, `round_end` and the script events a pack names itself read no filter keys.
- `key_press` reads `dimension` and `keybind`.
- `stage_change` reads `dimension`, `entity`, `item`, `rank`, `biomes`, `caveRegions`, `stage` and `change`.
- `air_click` reads `dimension`, `item`, `biomes` and `caveRegions`.

`rank` takes a rank definition's key, or a list of keys, and matches when the entity the event is about carries one of those ranks. A key without a namespace takes the namespace of the pack file the filter is in. Events whose entity has no rank never match a filter with `rank`. `rdpl.rank(entity)` gives a script the same key as text, or an empty string for an entity without a rank.

If the filter has a key the event does not read, the entry is skipped and the log says `the <event> event does not read the filter key '<key>', skipping the entry`.

Notes on the filter keys and timing:

- `entity` takes entity ids, the kinds `#monster`, `#creature`, `#ambient` and `#water_creature`, and entity type tags with a namespace, such as `#minecraft:skeletons`.
- In `loot_drop`, `entity` is the mob that died and `item` is what its killer holds. In `entity_travel`, `entity` is the traveler.
- `loot_roll` fires once for each roll of a loot table, after the drops of disabled items and the entries a loot removal strips are gone. It fires for every table rolled through the game's loot table call, a mob's death table included, so a mob death fires both `loot_drop` and `loot_roll`. `entity` is the mob the table belongs to, and is empty for a chest. `player` is the player who killed the mob or opened the chest, and is empty when no player caused the roll. `pos` is the mob's position, else the player's, else the world origin.
- `table` and `targetType` take one value or a list. `table` matches the full id (`shrine:chests/vault`) or the id without its namespace (`chests/vault`).
- A `loot_roll` script does not fire again for a roll its own commands cause.
- `player_tick` and `server_tick` run every 20 ticks unless `every` says otherwise.
- A cancelled `projectile_hit` leaves the projectile flying on: it is not removed, does no damage and does not stick. The entry runs once for each entity or block the projectile passes through, and later ticks inside the same target are cancelled without running it again. A thick wall runs it once for each block the projectile crosses.
- `server_tick` runs once per interval for the whole server, on the overworld's clock, and has no player.
- `detector_change` fires at the end of the world tick, after the block's `powered` state has changed. `state` is the detector's state after the flip and `powered` is the new value. It has no player and cannot be cancelled, so a card or dialog in `runs` needs a `runsFor` of `everyone`, `dimension` or `claim`. A detector placed beside power does not fire for the power it already had.

If a script of a newer kind (`player_tick`, `server_tick`, `dimension_change`, `loot_drop`, `entity_travel`, `mod_event`) fails or runs past the time limit, it is turned off until the next reload. The log says `Script <name> is turned off until the next reload`. Scripts of the older kinds keep running.

In a `loot_drop` script, `drops` is the list of what the mob drops:

- `drops.size()` returns the number of stacks.
- `drops.stack(index)` returns the item stack at that index.
- `drops.remove(index)` removes the stack at that index.
- `drops.clear()` removes all stacks.
- `drops.add(item, count)` adds a stack that appears where the mob died.

A script can add at most 32 stacks per death. Adding more throws an error with the message `A loot_drop script can add at most 32 stacks`. An unknown item or a count below 1 throws an error with the message `Unknown item`. Both stop the script like any other script error.

`drops`, in `loot_roll`, is the list the table rolled, and it has the same methods. The 32 stack limit is per roll, and the error reads `A loot_roll script can add at most 32 stacks`.

`targetType` is `chest`, `block`, `entity`, `fishing`, `gift`, `barter` or `archaeology`, taken from the start of the rolled table's path. A table with any other path has the type `other`.

`mod_event` lets a script listen to an event of another mod, or one of the game's own, by its class name. Put the full class name in `class`. RDPL logs the problem and ignores the entry in these cases:

- `class` is missing: `a mod_event needs a class`
- no such class exists: `the class <name> was not found`
- the class is not an event class that can be listened for: `the class <name> is not a Forge event`
- `bus` names no known bus: `the bus <bus> is not known, use one of forge, ignoring it`.
- The class is abstract and `subclasses` is not `true`: `the class <name> is abstract, so Forge never posts it; add "subclasses": true, ignoring it`.

Every event a script can hear is posted on the `forge` bus. A class posted on the mod bus (one that implements `IModBusEvent`, such as `ModConfigEvent$Loading`) fires while the game loads, before packs are read, so the log warns `<name> is posted on the mod bus, never on the forge bus, so this entry never runs`. Every entry that is kept logs the line `mod_event hears <name> on the forge bus`, so the log shows what each entry listens to.

Only that exact class counts unless `subclasses` is `true`. With it, an event of any class that extends `class` fires the script too, and the log line ends with `, and every event that extends it`.

The script runs on the server thread only. It runs in the world of the event's entity or world, or in the overworld when the event has neither. If the script itself causes another event of the same class, that event does not run the script again.

The script gets `rdpl`, `event` (the event object) and `player` (the player the event is about, or `null`). `every` and the other keys work as for any event. A `"cancel"` result cancels the event when the event can be canceled.

#### Hooks outside the loader bus

Some mods keep their own event bus and never post to Forge. A `mod_event` entry with a `hook` instead of a `class` registers one listener on that bus, through a method the mod offers for it, and runs the script each time the mod calls the listener.

```json
{
  "event": "mod_event",
  "hook": { "class": "mymod.api.MyBus", "field": "INSTANCE", "method": "register" },
  "script": "rdpl.runCommand('say ' + args[0]);"
}
```

| Key      | Required | Value | What it does                                                                                                                                                       |
| -------- | -------- | ----- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `class`  | yes      | text  | The full name of the class that holds the method, or the class that holds `field`                                                                                  |
| `field`  | no       | text  | A static field of `class` whose value is the object to call the method on. Leave it out when the method is static                                                  |
| `method` | yes      | text  | The method that takes the listener. It must take exactly one parameter, and that parameter must be an interface. Name one of several overloads as `register(Type)` |

The entry takes `hook` or `class`, never both, and `hook` is read only for a `mod_event`. `every`, `filter` with `dimension` and `rank`, and the other keys work as for any `mod_event`. The script gets `args`, the list of the arguments the mod passed to the listener, and `rdpl`. It also gets `player` when one of the arguments is a player. A `"cancel"` result is returned to the mod only when the listener method returns a boolean.

When the mod calls the listener on the server thread, the script runs at once. A call from the client main thread is dropped. A call from any other thread while a server runs is put in a queue of 256, which the next server tick starts by running, and the mod gets the zero value back at once. Once the queue is full, new calls are dropped. With no server running, the call is dropped.

A class that is not loaded yet, or a field that has no value yet before the server starts, is not an error: the entry waits and is tried once more when the server has started. On a reload after the server has started, the same case is refused at once. A reload registers no second listener for a hook that already has one.

| Case                                 | Line                                                                                                       |
| ------------------------------------ | ---------------------------------------------------------------------------------------------------------- |
| Not ready before the server starts   | `<id>: mod_event hook <key> is not ready yet, trying again when the server has started`                    |
| Listener registered, first time only | `<id>: mod_event hook registered one listener through <key>`                                               |
| Entry loaded, each load              | `<id>: mod_event hook <key> runs its script when the mod calls the listener`                               |
| Class missing                        | `<id>: hook class <class> was not found, ignoring it`                                                      |
| Field missing                        | `<id>: hook field <field> was not found in <class>, ignoring it`                                           |
| Field unreadable                     | `<id>: hook field <field> could not be read: <error>, ignoring it`                                         |
| Field empty                          | `<id>: hook field <field> of <class> has no value, ignoring it`                                            |
| Method missing                       | `<id>: hook method <method> was not found in <class>, ignoring it`                                         |
| Several overloads                    | `<id>: hook method <method> has <n> overloads in <class>, name one as <method>(Type), ignoring it`         |
| Not static, no field                 | `<id>: hook method <method> is not static and the hook names no field, ignoring it`                        |
| Wrong parameter count                | `<id>: hook method <method> must take exactly one parameter, it takes <n>, ignoring it`                    |
| Parameter is not an interface        | `<id>: hook refused: <class>.<method> takes <type>, which is not an interface, ignoring it`                |
| The mod's call failed                | `<id>: the mod_event hook call <key> failed: <error>`                                                      |
| `hook` on another event kind         | `<id>: hook is only read for a mod_event, ignoring the entry`                                              |
| `hook` and `class` together          | `<id>: a mod_event takes a class or a hook, not both, ignoring it`                                         |
| `class` or `method` missing          | `<id>: a hook needs a class and a method, ignoring it`                                                     |
| Queue full                           | `Script hooks: 256 calls are already waiting for the server thread, dropping the new ones`, once per burst |

In these lines `<id>` is the pack namespace and the entry file, and `<key>` is the class, the field if any, and the method written as `class.field#method`, such as `mymod.api.MyBus.INSTANCE#register`.

#### Messages from a client

A client script sends the server a message with `rdpl.send(name, values)`, and a script event entry named `pack:<name>` with `"from": "client"` receives it. The server only listens to what the entry accepts.

```json
{
  "event": "pack:mypack:cast",
  "from": "client",
  "accepts": { "spell": ["fire", "ice"], "power": { "min": 1, "max": 5 }, "note": { "length": 40 } },
  "every": 10,
  "script": "rdpl.actionbar(player.getName() + ' cast ' + message.spell + ' at ' + message.power);"
}
```

On the client, `rdpl.send("mypack:cast", { spell: "fire", power: 3, note: "go" })` sends it. The name is `<namespace>:<path>` in lower case, and the entry's `event` is `pack:` and that name.

| Key       | Required        | Value                | Default  | What it does                                                                                                                                                                                                                                                                                                                                                         |
| --------- | --------------- | -------------------- | -------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `from`    | no              | `server` or `client` | `server` | `client` makes the entry hear messages from clients, and only those: a `pack:` event a server script emits never reaches it. Only read for a `pack:` event. Any other value is logged and the entry ignored                                                                                                                                                          |
| `accepts` | `from` `client` | object               | none     | The values the message may hold, one rule per name. A list is the allowed texts or numbers. `{ "min": 1, "max": 5 }` is a number in that range. `{ "length": 40 }` is text of at most that many characters. Every named value must be there, and any other value drops the whole message. Only read for a `from` `client` entry, and the entry is ignored without it |
| `every`   | no              | int ticks            | `1`      | For a `from` `client` entry, the least time between two messages of that name from one player. A message sooner than that is dropped, and nothing is logged                                                                                                                                                                                                          |

The entry's script runs on the server for the sending player. It gets `rdpl`, `player`, `pos` (the block the player stands in) and `message`, an object holding the checked values. They are never spread into the other names, so a client cannot overwrite `rdpl` or `player`. The entry's `runs`, `when`, `cancel` and `deny` work as for any entry.

A message holds a flat object of text, numbers and `true` or `false`, at most 2048 bytes of JSON, under a name of at most 96 characters. `rdpl.send` refuses a bad name, a nested value or too much text as a script error and sends nothing. The server drops a message with no matching entry, one the `accepts` rules do not pass, or one that is malformed or too big. A drop is logged once per name and reason until the next reload:

`Client message '<name>' from <player> dropped: <reason>`

where the reason is `no entry`, `not accepted` or `malformed`. An entry with an unknown `from`, a `from` `client` with no `accepts` or a name that is not `pack:`, or an `accepts` on an entry that is not `from` `client`, is logged and ignored. A bad rule in `accepts` ignores the entry too.

### Keybind files

`data/<namespace>/keybinds/*.json` (RDPL client)

The file name is yours to choose, only the folder is read, and several files stack. Each file declares one key. The client adds it to the controls screen under its `category`.

```json
{ "key": "key.keyboard.g", "name": "Open the guild board", "category": "My Pack", "runs": "mypack:board/open", "cooldown": 20, "command": "board" }
```

When the player presses the key, the client sends only the keybind's id to the server. The server then starts `runs` for that player, if there is one, and fires any `key_press` script entry for the keybind. Both wait for `cooldown`, counted in ticks and checked on the client and on the server. The client can only say which declared key was pressed, so a keybind needs no client script and no list of accepted values.

The keybind's id is its namespace and file name without `.json`, such as `mypack:board`. A `key_press` entry names it with the `keybind` filter key.

`command` gives vanilla clients the same action through a pack command: running it does what a press does, with the same cooldown, the same function and the same `key_press` entry. The command appears after `/reload` or a restart, not after `/rdplserver reload` alone.

A keybind is an RDPL client feature, like a texture, so a vanilla client does not get the key. A keybind file added or removed while the game runs needs a restart.

| Key        | Required | Value           | Default | What it does                                                                                                                                                                                                              |
| ---------- | -------- | --------------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `key`      | yes      | key name        | none    | A vanilla key name, such as `key.keyboard.g` or `key.mouse.left`; mouse buttons work too. An unknown name is logged and the key is not registered                                                                         |
| `name`     | yes      | text            | none    | The label in the controls screen. A language key such as `key.mypack.board` is translated there, plain text shows as written. A name with a colon, or one another keybind already uses, is logged and the file is ignored |
| `category` | no       | text            | `RDPL`  | The group the key sits under in the controls screen                                                                                                                                                                       |
| `runs`     | no       | text            | none    | Started for the player on a press, in the forms a script event's `runs` takes: a function, `card:<id>`, `dialog:<id>` or `command:<line>`                                                                                 |
| `cooldown` | no       | int ticks       | `0`     | The least time between two presses of this key. A value below `0` counts as `0`                                                                                                                                           |
| `command`  | no       | lowercase name  | none    | A pack command with this name, made of lowercase letters, digits and underscores. It needs a `runs` that is a function. Otherwise the command is logged and dropped, and the keybind still works                          |
| `when`     | no       | object          | none    | The conditions every other file takes, as in a dialog's `when`, checked on the client before the press is sent. Also takes `script` or `scriptFile` with a truthy result                                                  |
| `requires` | no       | list of strings | none    | Mod ids, pack namespaces or `config:` options that must be present, as in any definition                                                                                                                                  |

A file with no `key` or no `name` is logged and ignored.

A `when`, or a `script` that returns a falsy result, is checked on the client before the press is sent, and an unmet one sends nothing. A `when` with a server-only key makes the whole file ignored. A reload with a changed default key or category keeps the player's own rebind. A renamed or removed keybind stays listed but does nothing until a restart. A duplicate `name` is refused with an error.

### Mod name files

`<namespace>/mod_names/*.json` (RDPL client)

The file name is yours to choose, only the folder is read, and several files stack. Each file renames one loaded mod: its entry in the Forge mod list, and the mod-name line that JEI and HWYLA show in item tooltips, which reads the same name.

```json
{ "mod": "immersiveengineering", "name": "Immersive Engineering (Pack Edition)", "description": "Tuned for this pack." }
```

| Key           | Required       | Value           | Default | What it does                                                                             |
| ------------- | -------------- | --------------- | ------- | ---------------------------------------------------------------------------------------- |
| `mod`         | yes            | mod id          | none    | The mod to rename. A file with no `mod` is logged and ignored                            |
| `name`        | one of the two | text            | none    | The new name of the mod                                                                  |
| `description` | one of the two | text            | none    | The new description of the mod in the mod list                                           |
| `requires`    | no             | list of strings | none    | Mod ids, pack namespaces or `config:` options that must be present, as in any definition |

A file needs at least one of `name` and `description`. A mod that is not loaded is ignored with a log line, and when two files name the same mod, the later one replaces the earlier. Mod name files are an RDPL client feature, so they are off when the `vanillaClients` option of the server config is on.

### HUD files

`data/<namespace>/hud/*.json` (RDPL client)

The file name is yours to choose, only the folder is read, and several files stack. Each file draws one row of parts on the in-game HUD. The client draws it from synced values the server sends, so a server script that sets a synced value moves the bar. No script runs on the client for it, unless a part is of type `script`, see [HUD scripts](#hud-scripts).

```json
{
  "anchor": "top_right", "offset": [-8, 8],
  "show": { "synced": "mana", "above": 0 },
  "parts": [
    { "type": "icon", "texture": "mypack:textures/gui/mana.png" },
    { "type": "bar", "value": "{mana}", "max": "{mana_max}", "color": "#3366FF", "width": 80 },
    { "type": "text", "text": "{mana} / {mana_max}" }
  ]
}
```

The parts sit in one row, left to right, with a small gap between them. A `line` takes no room in the row. Each part's `x` and `y` move it from its place. The file's `offset` moves the whole row from its anchor. A part that is not usable is logged and skipped, and a file with no usable part is logged and ignored.

In `value` and `max`, a `{name}` that is the whole value reads the synced number of that name. In `text`, `{name}` is replaced by the synced value, and `{name|fallback}` shows the fallback while nothing is set.

These values are built in, and a part reads them by name in `value`, `max` and `text` like a synced value. The file's `show` checks do not see them:

| Name            | Value                                                                                                                        |
| --------------- | ---------------------------------------------------------------------------------------------------------------------------- |
| `weight`        | The carried weight, under the item weights rule, as the weight bar counts it                                                 |
| `weight_max`    | The player's weight limit, bonuses included                                                                                  |
| `season`        | The current season name, as text                                                                                             |
| `day`           | The day count of the world                                                                                                   |
| `hunger`        | The player's food level, from 0 to 20                                                                                        |
| `screen_width`  | The width of the screen in GUI-scaled pixels                                                                                 |
| `screen_height` | The height of the screen in GUI-scaled pixels                                                                                |
| `mouse_x`       | The mouse's horizontal place in GUI-scaled pixels. With no screen open the mouse reads the center of the screen              |
| `mouse_y`       | The mouse's vertical place in GUI-scaled pixels, counted from the top. With no screen open it reads the center of the screen |

A synced value of the same name never shows through: the built-in wins.

File keys:

| Key        | Required | Value                                                                                                | Default      | What it does                                                                                |
| ---------- | -------- | ---------------------------------------------------------------------------------------------------- | ------------ | ------------------------------------------------------------------------------------------- |
| `requires` | no       | list of strings                                                                                      | none         | Mod ids, pack namespaces or `config:` options that must be present                          |
| `anchor`   | no       | `top_left`, `top`, `top_right`, `left`, `center`, `right`, `bottom_left`, `bottom` or `bottom_right` | `top_left`   | Where the row sits on the screen. Any other value is logged and the file is ignored         |
| `offset`   | no       | `[x, y]`, two whole numbers                                                                          | `[0, 0]`     | Moves the row from its anchor, in pixels. Any other count is logged and the file is ignored |
| `show`     | no       | object                                                                                               | always shown | When the row shows, with the show keys below                                                |
| `parts`    | yes      | list of objects                                                                                      | none         | The parts, drawn left to right. See the part keys below                                     |

Show keys. Without a `show` the row is always shown, and every key is tested when the row is drawn:

| Key        | Required | Value                                 | Default | What it does                                                                                                                                     |
| ---------- | -------- | ------------------------------------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------ |
| `synced`   | no       | synced value name                     | none    | The synced value the keys below test. Without `synced` they test nothing                                                                         |
| `is`       | no       | text, number or true/false            | none    | With `synced`: the value must equal this                                                                                                         |
| `isNot`    | no       | text, number or true/false            | none    | With `synced`: the value must not equal this                                                                                                     |
| `atLeast`  | no       | number                                | none    | With `synced`: the value must be a number, equal to or above this                                                                                |
| `atMost`   | no       | number                                | none    | With `synced`: the value must be a number, equal to or below this                                                                                |
| `above`    | no       | number                                | none    | With `synced`: the value must be a number strictly above this                                                                                    |
| `below`    | no       | number                                | none    | With `synced`: the value must be a number strictly below this                                                                                    |
| `set`      | no       | boolean                               | `true`  | With `synced`: `true` needs the value set, by a default too. `false` shows the row only while the value is not set                               |
| `data`     | no       | one check or a list of them           | none    | Checks as in the synced data section, every one must hold                                                                                        |
| `stage`    | no       | stage name, or a list                 | none    | Shown only while the client holds every listed stage                                                                                             |
| `notStage` | no       | stage name, or a list                 | none    | Hidden while the client holds any listed stage                                                                                                   |
| `holds`    | no       | item id, `#` tag, or `*`              | none    | Shown only while the main or the off hand holds a matching item                                                                                  |
| `screen`   | no       | `none`, `any`, or a screen class name | any     | `none` shows only with no screen open, `any` only while one is open. A class name, such as `InventoryScreen`, matches that screen, ignoring case |
| `when`     | no       | object                                | none    | Conditions as in [Client events](#client-events). A server-only key logs one error and is ignored, and the other keys still count                |

Part keys. Every part takes `type` (required), `x`, `y` (whole numbers, default `0`) and `alpha` (0 to 1, default `1`):

| Key         | Used by                               | Value                                                                      | Default                                                  | What it does                                                                                                                  |
| ----------- | ------------------------------------- | -------------------------------------------------------------------------- | -------------------------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------- |
| `type`      | every part                            | `text`, `icon`, `bar`, `item`, `rectangle`, `gradient`, `line` or `script` | none                                                     | Which part to draw. Any other value is logged and the part skipped. A `script` part also takes `script` or `scriptFile`       |
| `text`      | `text`                                | text with `{name}` or `{name\|fallback}`                                   | empty                                                    | The text drawn. Its width is measured from the text                                                                           |
| `texture`   | `icon` required, `rectangle` optional | texture path, `namespace:path`                                             | none                                                     | The picture drawn. An icon with no texture is logged and skipped. A rectangle with one draws the picture instead of its color |
| `item`      | `item` required                       | item id                                                                    | none                                                     | The item drawn. An item with no item is logged and skipped                                                                    |
| `value`     | `bar`                                 | number, or `{name}` for a synced number                                    | `0`                                                      | How full the bar is, against `max`                                                                                            |
| `max`       | `bar`                                 | number, or `{name}` for a synced number                                    | `100`                                                    | The value that fills the bar                                                                                                  |
| `color`     | `bar`, `rectangle`, `line`            | hex color                                                                  | `#FFFFFF`                                                | The fill of a bar, the color of a rectangle or of a line                                                                      |
| `back`      | `bar`                                 | hex color                                                                  | `#000000`                                                | The background behind a bar                                                                                                   |
| `from`      | `gradient`                            | hex color                                                                  | `#FFFFFF`                                                | The start color of a gradient                                                                                                 |
| `to`        | `gradient`; `line` required           | hex color for a gradient; `[x, y]` for a line                              | `#000000` for a gradient                                 | For a line, the end point, relative to the part's place                                                                       |
| `direction` | `gradient`                            | `vertical` or `horizontal`                                                 | `vertical`                                               | The way the gradient runs. Any other value reads as `vertical`                                                                |
| `width`     | every part but text                   | whole number of pixels                                                     | bar `80`; icon, item, rectangle, gradient `16`; line `1` | The width of the part                                                                                                         |
| `height`    | every part but text and line          | whole number of pixels                                                     | bar `8`; others `16`                                     | The height of the part                                                                                                        |

A hex color takes the same form as anywhere else in a definition, with or without a leading `#`.

### Client events

`data/<namespace>/scripts/client/*.json` (RDPL client)

The file name is yours to choose, only the folder is read, and several files stack. A client event runs on the client. Each entry names an event kind and at least one action: show or hide HUD elements, play a sound, add a debug line, set a block highlight color, or run a script. An entry with none of those is logged and ignored. A client event has no `runs` or `cooldown`, and sends nothing to the server by itself; for a press use a keybind, and for a message a script's `rdpl.send`.

```json
{ "event": "client_tick", "every": 10, "when": { "dimension": "minecraft:overworld" }, "hide": ["mypack:mana"] }
```

```json
{ "event": "debug_text", "line": "Mana {mana} / {mana_max}", "side": "right" }
```

```json
{ "event": "tooltip", "filter": { "item": "minecraft:clock" }, "scriptFile": "scripts/clock_tip.js" }
```

```json
{ "event": "client_event", "class": "net.minecraftforge.client.event.ScreenEvent$Init$Post", "script": "rdpl.actionbar('Opened ' + event.getScreen().getClass().getSimpleName());" }
```

| Kind              | Fires                                                                                                                                      |
| ----------------- | ------------------------------------------------------------------------------------------------------------------------------------------ |
| `client_start`    | Once, on the first client tick after the game starts. It has no player, so an entry with `when` never runs                                 |
| `client_login`    | Each time the client joins a world                                                                                                         |
| `client_logout`   | When the client leaves a world. It has no player, so an entry with `when` never runs                                                       |
| `client_tick`     | Every `every` client ticks, for the player. `every` defaults to `20` and must be at least `1`                                              |
| `debug_text`      | Each time the F3 screen is built, while debug info shows. Its `line` is added to the left, or the right with `side`                        |
| `block_highlight` | Each time the outline of a block is about to be drawn. The entry draws a box in its `color` at its `alpha` in place of the vanilla outline |
| `tooltip`         | Each time an item tooltip is built, after the pack's own tooltip rows. Only its script runs                                                |
| `screen_open`     | Before a screen opens, never for a screen closing. `"cancel"` keeps the screen from opening                                                |
| `key_press`       | When the key of a keybind file is pressed, as the server hears it. The entry names the keybind in `key`                                    |
| `client_event`    | When a Forge event of the class in `class` is posted on the client, while there is a player                                                |

`hud_draw` is not a kind of its own: it is a script part of a HUD file, see [HUD scripts](#hud-scripts). `screen_close` is refused at load with `not available on this version yet`.

A client event takes a `filter` with `dimension`. The `tooltip` event adds `item` and `food`, and `block_highlight` adds `block`, `item` and `food`. `every` counts only on `client_tick`; on any other kind it is logged and ignored.

Client event keys:

| Key          | Required                | Value                                          | Default   | What it does                                                                                                                           |
| ------------ | ----------------------- | ---------------------------------------------- | --------- | -------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`   | no                      | list of strings                                | none      | Mod ids, pack namespaces or `config:` options that must be present                                                                     |
| `event`      | yes                     | one of the kinds above                         | none      | The kind of event. An unknown or missing kind is logged and the entry ignored                                                          |
| `every`      | no                      | int ticks, at least 1                          | `20`      | Client ticks between runs, for `client_tick` only                                                                                      |
| `filter`     | no                      | object                                         | all       | The filter keys above                                                                                                                  |
| `when`       | no                      | object                                         | none      | Conditions the client can test. A key it cannot read refuses the entry and the log names the key (see below)                           |
| `show`       | no                      | list of HUD file ids                           | none      | Shows these HUD elements again, such as `mypack:mana`                                                                                  |
| `hide`       | no                      | list of HUD file ids                           | none      | Hides these HUD elements until a `show` for the same id runs                                                                           |
| `sound`      | no                      | sound event id                                 | none      | Plays this sound in the UI category, without a position. An unregistered id is logged once and plays nothing                           |
| `volume`     | no                      | number                                         | `1.0`     | The volume of the sound                                                                                                                |
| `pitch`      | no                      | number                                         | `1.0`     | The pitch of the sound                                                                                                                 |
| `line`       | `debug_text` required   | text with `{name}` placeholders                | none      | The F3 line added. Only allowed on `debug_text`, and required there                                                                    |
| `side`       | no                      | `left` or `right`                              | `left`    | Which F3 column the line goes in. Only for `debug_text`                                                                                |
| `color`      | no                      | hex color                                      | `#000000` | The color of the box. Only for `block_highlight`                                                                                       |
| `alpha`      | no                      | number from 0 to 1                             | `0.4`     | The see-through level of the box. Only for `block_highlight`                                                                           |
| `script`     | no                      | text                                           | none      | Inline JavaScript to run, see [Client scripts](#client-scripts). Not with `scriptFile`                                                 |
| `scriptFile` | no                      | path                                           | none      | A path under `scripts/` in the same namespace, ending in `.js`                                                                         |
| `key`        | `key_press` required    | keybind id                                     | none      | The keybind the entry listens to, such as `mypack:board`. Only for `key_press`                                                         |
| `class`      | `client_event` required | text                                           | none      | The full name of the event class to listen for, as in a `mod_event`. Only for `client_event`                                           |
| `priority`   | no                      | `highest`, `high`, `normal`, `low` or `lowest` | `low`     | The priority the event is listened for at. Only for `client_event`                                                                     |
| `bus`        | no                      | `forge`                                        | `forge`   | The event bus the class is posted on. Only `forge` is accepted, any other bus is logged and the entry ignored. Only for `client_event` |
| `subclasses` | no                      | boolean                                        | `false`   | `true` also runs the entry for every event class that extends `class`. Only for `client_event`                                         |

The client can test biomes, dimension, the clock keys, season, environments, advancement, gameMode, worn, holds, data, stage tags, team, notTeam, anyTeam and dietAtLeast. It cannot test structures, caveRegions, gate, portway, network, via, or objective with scoreAtLeast, luckAtLeast or luckAtMost, and an entry using one is skipped with an error. Such an entry is logged as `when keys ... are only testable on the server, so a client event cannot use them; ignoring the entry`. Use the rest of the `when` keys as on the server. A `when` with a `script` is refused too: `a client event cannot use a when script, ignoring the entry`.

#### Client scripts

A client entry with `script` or `scriptFile` runs it on the client thread each time the event fires, after the entry's `filter` and `when` pass. The script gets the client [rdpl object](#the-client-rdpl-object), `player` (also `null` where noted) and the values of its kind:

| Kind                                                           | The script also gets                                                                                                                                    | A `"cancel"` result                                                 |
| -------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------- |
| `client_start`, `client_login`, `client_logout`, `client_tick` | Nothing more. `client_start` and `client_logout` have no player, so `player` is `null`                                                                  | Skips the entry's own `show`, `hide` and `sound`                    |
| `tooltip`                                                      | `item` (the stack), `lines` (the tooltip rows as a list that the script edits in place), `advanced` (true with F3+H on). `filter.item` picks the item   | Nothing                                                             |
| `screen_open`                                                  | `screen` (the simple class name of the new screen, such as `InventoryScreen`) and `title` (the screen's title text, which may be empty)                 | The screen does not open, and later entries do not run              |
| `key_press`                                                    | `key` (the keybind id)                                                                                                                                  | Skips the entry's own `show`, `hide` and `sound`                    |
| `debug_text`                                                   | `left` and `right`, the lists of lines the pack adds to the F3 columns. They hold only the pack's own lines, the `line` rows first, also under BetterF3 | Nothing                                                             |
| `block_highlight`                                              | `pos` and `state` of the block looked at                                                                                                                | Hides the box. Without it the box the entry would draw anyway stays |
| `client_event`                                                 | `event`, the event object. The entry is skipped while there is no player                                                                                | Cancels the event when it can be canceled                           |

A script with an entry's `show`, `hide` or `sound` runs first, and those actions follow unless it returned `"cancel"`.

#### HUD scripts

A HUD file part of type `script` draws with code. The row's `show` still decides whether it is drawn, and a `script` part takes no room in the row.

```json
{
  "anchor": "top_left",
  "show": { "synced": "mana", "above": 0 },
  "parts": [
    { "type": "script", "script": "draw.bar(4, 4, width, 6, rdpl.synced('mana'), rdpl.synced('mana_max'), '#3366FF', '#000000'); draw.text('Mana', 4, 14, '#FFFFFF');" }
  ]
}
```

A `script` part takes `script` or `scriptFile`. A `hud_draw` entry in `scripts/client` is refused at load. The script gets `width` and `height` (the size of the screen) and `draw`, which works only during that run and is a script error after it:

| Call                                                     | What it draws                                                          |
| -------------------------------------------------------- | ---------------------------------------------------------------------- |
| `draw.text(text, x, y, color)`                           | The text at that place, in a hex color                                 |
| `draw.bar(x, y, width, height, value, max, color, back)` | A bar filled `value` out of `max` in `color`, over a `back` background |
| `draw.icon(texture, x, y, width, height)`                | The picture of a texture path, `namespace:path`                        |
| `draw.item(item, x, y)`                                  | The item of that id, 16 pixels                                         |
| `draw.rect(x, y, width, height, color, alpha)`           | A filled rectangle, with `alpha` from 0 to 1                           |

Calls are in order, so a later one draws over an earlier one. `x` and `y` are pixels from the top left of the screen, not from the file's `anchor`.

### Registry scripts

`data/<namespace>/scripts/registries/*.json`

The file name is up to you. RDPL reads every JSON file in the folder, and entries from several files all apply. A registry script adds objects to one of the game's built in registries while the game is loading, which a pack otherwise cannot do. Like blocks and items, it needs the `content` category to have `load` on and `vanillaClients` off.

```json
{
  "registry": "minecraft:item",
  "scriptFile": "scripts/my_items.js"
}
```

```js
var Item = java("net.minecraft.world.item.Item");
var Properties = java("net.minecraft.world.item.Item$Properties");
var Food = java("net.minecraft.world.food.FoodProperties$Builder");
var food = new Food().nutrition(4).saturationMod(0.3).build();
registry.register("mypack:script_food", new Item(new Properties().food(food)));
```

| Key          | Required       | Value         | Default | What it does                                                                                                                   |
| ------------ | -------------- | ------------- | ------- | ------------------------------------------------------------------------------------------------------------------------------ |
| `registry`   | yes            | registry name | none    | The registry to add to, such as `minecraft:item` or `minecraft:block`. Only the game's own built in registries can be added to |
| `script`     | one of the two | text          | none    | Inline JavaScript to run                                                                                                       |
| `scriptFile` | one of the two | path          | none    | A path under `scripts/` in the same namespace, ending in `.js`                                                                 |

The script runs once, when that registry opens for registration, after every mod has registered its own. It gets two things:

- `registry` has one method, `register(name, object)`, which adds `object` under `name`.
- `java(className)` returns a Java class by its full name, so the script can build the object. Every script kind gets it, not only registry scripts. A class that does not exist fails with `The class <name> was not found`.

The script does not get `rdpl`, because no world exists yet.

`register` logs a message and skips the object, and the script keeps running, in these cases:

- the object is not the kind the registry holds: `is not a <type>, not registering it`
- the name is not a valid id: `could not be registered: not a valid name`
- the name is not in the pack's own namespace: `is not in the pack namespace <namespace>, not registering it`
- the name is already taken: `is already registered in <registry>, skipping it`
- the registry itself rejects the object: `could not be registered`

A success logs `Script <name> registered <id> in <registry>`.

RDPL logs the entry and ignores it in these cases:

- `registry` is missing: `needs a registry`
- the entry has no script: `needs script or scriptFile`
- scripts cannot add to that registry: `the registry '<name>' is not a registry that scripts can add to, ignoring it`
- no mod provides the registry: `no mod provides the registry '<name>', ignoring it`

A script that fails or runs past the time limit is turned off until the next reload.

An object registered this way has only what the script gave it. A block or item still needs its own model, texture and lang entries.

### Scripts in any definition

Many definitions take a script beside their function key, with the same four script keys every time:

- `script`: the script as text, written inline.
- `scriptFile`: the path of a `.js` file under `scripts/`, such as `"scriptFile": "scripts/greet.js"`. Give `script` or `scriptFile`, not both.
- `args`: an object of values the script reads as `args`. One script can serve many entries, each with its own values.
- `include`: a list of `.js` paths run first, in the same scope, so their functions are there for the script. A missing one logs `Script <id> not found` once.

The keys come in two forms. In the object form, a key that takes a function id also takes an object with `runs` and the script keys:

```json
{
  "wins": {
    "runs": "mypack:give_reward",
    "scriptFile": "scripts/reward.js",
    "args": { "tier": 2 },
    "include": ["scripts/common.js"]
  }
}
```

In the flat form, the object already has its function key, `runs` (for a gate expiry, `function`), and the four script keys sit beside it in that same object:

```json
{
  "runs": "mypack:greet",
  "scriptFile": "scripts/greet.js",
  "args": { "tier": 2 }
}
```

| Place                    | Keys                                        | Form   |
| ------------------------ | ------------------------------------------- | ------ |
| Dialog                   | `opens`, `closes`                           | Object |
| Work order               | `wins`                                      | Object |
| World template settings  | `pregenRuns`, `resetRuns`                   | Object |
| Raid                     | `starts`, `onWave`, `wins`, `loses`         | Object |
| Team                     | `leadRuns`                                  | Object |
| Board game result        | `wins`, `loses`, `draws`                    | Object |
| Deck, one entry per card | `runs`                                      | Object |
| Exposure                 | `onClear`, and a level's `onEnter`          | Object |
| Fluid reaction           | `function`                                  | Object |
| Zone rule                | `enter`, `leave`                            | Object |
| Firework                 | `detonate`                                  | Object |
| Mob rank file            | `runs`                                      | Flat   |
| Hurt rule file           | `runs`                                      | Flat   |
| Spawn swap file          | `runs`                                      | Flat   |
| Schedule file            | `runs`                                      | Flat   |
| Food variety tier        | `runs`                                      | Flat   |
| Entity phase entry       | `runs` and `leaveRuns`, one script for both | Flat   |
| Card                     | `runs`                                      | Flat   |
| Dialog reply             | `runs`                                      | Flat   |
| Block drop rule          | `runs`                                      | Flat   |
| Mob drop entry           | `runs`                                      | Flat   |
| Gate expiry              | `function`, inside `onExpire`               | Flat   |
| Pack command             | `runs`                                      | Flat   |

When a function and a script are both given, the function runs first, then the script. A card, a dialog reply and a gate expiry are the exception: there the script runs first, and when it returns `"cancel"` the function does not run.

A `when` of a card, gate, zone, craft rule, dialog start or reply, block drop, mob drop or player loot takes a `script` member too, beside its JSON keys. The script returns true or false, and the condition holds only when it returns true. For a mob drop, `when` judges the mob, which the script sees as `entity`.

A script that returns `"cancel"` cancels the event where its trigger can be canceled: a hurt rule (no damage), a gate expiry (the player stays for the rest of that stay), a card, a dialog reply (refused, and the node is drawn again), a block or mob drop script (the drops are cleared), and a craft rule (the craft is refused).

A script that fails counts as no change, so a broken script never breaks the definition around it. Each failure logs an error with the script's stack trace, up to the `errorLogLimit` set in the mod config; after that, the script's errors are not logged until the next reload. A reload clears `memory`, the scheduled functions and the compiled scripts together.

### Where script files go

All scripting files live under the pack's `scripts/` folder. Event entries go in `scripts/events/`. A `.js` file can go anywhere under `scripts/`, and a `scriptFile` value is its path inside the namespace folder: `"scriptFile": "scripts/trophy_altar.js"` reads `<namespace>/scripts/trophy_altar.js`.

These also name a script with `script` or `scriptFile`, the same way:

- an item (see [Items](03-blocks-and-items-1.md#items))
- a recipe rewrite file (see [Recipe swaps](04-crafting-loot-and-trade.md#recipe-swaps))
- a pack command (see [Pack commands](11-reference.md#pack-commands))

An item script runs on the server when a player right clicks with the item. It gets `rdpl`, `item` (the stack in that hand) and `hand` (the string `MAIN_HAND` or `OFF_HAND`). A result of `"cancel"` only skips the item's `cooldown`. The right click itself is not canceled.

A command script gets `rdpl`, `sender` (see [Pack commands](11-reference.md#pack-commands) for its methods) and one variable for each argument.

Client script entries go in `scripts/client/`, and their `.js` files live under `scripts/` like the others, named by `scriptFile` the same way. They are read by the client, not the server, and are part of [Client events](#client-events). A HUD file can also name a script for a part, see [HUD scripts](#hud-scripts). F3+T reloads them: it rescans the packs, clears the compiled scripts, the failure counts, the client `memory()` and the scheduled functions, and reads the files again.

### The rdpl object

A script talks to the game through `rdpl`. Its members:

```js
if (rdpl.score("altar") < 3) { rdpl.setScore("altar", rdpl.score("altar") + 1); rdpl.actionbar("The altar hums"); } else { "cancel"; }
rdpl.data().set("reward", { name: "Vault", loot: [rdpl.stack("minecraft:diamond", 3)], tries: [1, 2] });
```

| Member                                               | What it does                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| ---------------------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `player`                                             | The player, or `null` when the event has none                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `level`                                              | The world                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `runCommand(command)`                                | Runs a command as the player, or at the world spawn when there is no player, at permission level 2. Returns true on success                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `give(item, count)`                                  | Gives the player a count of an item                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `actionbar(text)`                                    | Shows text on the player's action bar. Does nothing when there is no player                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `cooldown(item, time)`                               | Puts the item on cooldown for the player for that time, a number of ticks or text such as `"500ms"` or `"1.5s"` (see `schedule`). Does nothing when there is no player. An unknown item or a time that is not a number or such text throws a script error, with or without a player                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `card(id, "key=value", ...)`                         | Shows a card to the player, with its arguments. Returns false for an unknown card id or when there is no player, true otherwise. An argument that is not `key=value` is ignored                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `schedule(time, function)`                           | Runs the function after that time, and at least 1 tick later. The time is a number of ticks, or text of a number and `ms` or `s`, such as `"500ms"` or `"0.3s"`, which may be a decimal. Text counts 20 ticks to the second and rounds up, so `"3s"` is 60 ticks, `"500ms"` is 10, `"0.3s"` is 6 and `"1ms"` is 1. Any other text, such as `"junk"`, is a script error, `Script <name> failed: A script gives the time "junk", which is neither a number of ticks nor text such as "500ms" or "1.5s", so nothing is done`, and nothing is scheduled. At most 1000 functions can wait at once; further ones are dropped. A reload or a server stop clears the queue. A function scheduled by an event with a player is dropped if that player is offline when it is due                                                                                                 |
| `data()`, `data(player)`, `teamData(name)`           | A saved store with `get`, `set`, `has` and `remove`. It holds text, numbers, `true`/`false`, objects, arrays, item stacks and NBT compounds, and is kept in the world save. `get` returns an object or an array as a fresh copy, so change it and `set` it again to keep the change; a stack comes back as an item stack. `set` throws a script error, names the key and keeps the old value when the value holds a function or any other Java object, an object with the key `rdpl_type`, an object that contains itself, more than 16 levels of nesting, or more than 64 KB once saved. A number is saved as a number, never as a byte. `data()` is the world's store, `data(player)` the player's, and `teamData(name)` a team's. `data()` and `teamData` return `null` when the world has no storage. `data(player)` throws a script error when there is no player |
| `clearData(scope)`                                   | Empties a saved store. The scope is `"world"`, `"player"` for the player the script runs for, or `"team:<name>"`. Any other scope throws a script error                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `stack(item, count)`, `stack(saved)`                 | Makes an item stack from an id such as `minecraft:diamond` and a count, or from a saved item stack compound, such as an NBT compound stored with `data()`. An unknown item, a count below 1 or an empty saved compound throws a script error. There is no `stack(item, count, meta)` on this version, since items have no metadata: name the item itself, such as `minecraft:white_wool`. The stack has every method of an item stack                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `sync(name, value)`                                  | Sets a synced value for the player, or for the world when the event has no player. The value must be text, a number or true/false; any other value throws a script error. Returns true when the value is set, and false when the sync rules refuse it (the log says why)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `syncTo(player, name, value)`                        | The same, for another player                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `syncAll(name, value)`                               | The same, for the world                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `unsync(name)`                                       | Removes the player's value, or the world's when the event has no player. Returns true when a value was removed                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `synced(name)`                                       | Reads a synced value: the player's own, then the world's, then the default. When the event has no player, it checks only the world's value, then the default. Returns `null` when none is set                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `hasStage(tag)`, `addStage(tag)`, `removeStage(tag)` | Checks, adds or removes a stage: a GameStages stage or a tag on the player, as the pack's stages provider picks (see [Pack options](02-how-packs-work.md#pack-options)). Without a player, `hasStage` returns false and the other two do nothing. Tags a pack sets carry over death                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `teamMembers()`                                      | A read-only list of the online players on the player's team. Empty without a player                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `score(objective)`, `setScore(objective, value)`     | Reads or sets the player's score on a scoreboard objective. Without a player, `score` returns 0 and `setScore` does nothing. `setScore` throws a script error for an unknown objective, with or without a player                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `addScore(objective, points)`                        | Credits points to the player on a score objective of a pack's `scores` file, the way a kill or a card does, so `individuals`, `teamTotals`, `ends` and the rule's dimensions apply and a round that reaches its score ends. Does nothing for an objective no pack scores, once the round is over, or without a player                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `hasAdvancement(id)`                                 | True when the player has the advancement                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `rank(entity)`                                       | The key of the mob rank the entity rolled, such as `mypack:elite`, or an empty string when it has none                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `hearts()`                                           | The player's hearts under the hearts rules, such as `10`, `0` without a player                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `weight(player)`                                     | The player's carried weight under the item weights rule, as the weight bar counts it. 0 when no weights are defined, or for a player the rule does not count, such as one in creative mode unless `creative` is set                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `world.scan(player, match)`                          | Counts matching items in the player's inventory and in the shulker boxes in it. `match` is an item id, a `#` form, or a function that gets each stack                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `world.scanAt(x, y, z, match)`                       | The same, for a container block at that position                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `world.scanAt(who, match)`                           | The same count, for the item storage of an entity. `who` is the entity or its UUID as text. Returns 0 when the entity is not loaded or has no storage                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `world.capability(x, y, z, type)`                    | The block's handler at that position for `"items"`, `"fluids"` or `"energy"`. It asks the block with no side first, then each of the six sides. `"items"` also works for any plain inventory block. Returns `null` when the chunk is not loaded, the block has no such handler, or `type` is anything else                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `world.biome(x, y, z)`                               | The biome id at the position, such as `minecraft:plains`. Returns `null` when the position is not loaded                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `world.nearest(kind, x, y, z)`                       | The nearest structure of that kind, as an object with `x`, `y` and `z`, or `null`. `kind` is the name of a structure RDPL has placed, the same names `/rdpl goto` accepts. It only reads the places RDPL already recorded, so it never searches the world; vanilla structures are found with `/locate`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `world.dimension()`                                  | A read-only view of the world's dimension traits with `beds`, `respawn`, `respawnDimension`, `spawning`, `nether`, `dayLength`, `environments` (the active environment names) and `season` (the season name, or `null`). A dimension with no definition reports the vanilla values                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `environment(dimension)`                             | The active environment names of the dimension id, such as `["default", "storm"]`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `season(dimension)`                                  | The current season name of the dimension id, or `null` when it has no seasons                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `claimAt(pos)`                                       | The name of the claim owner at that position, or an empty string                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `world.placeStructure(template, x, y, z)`            | Places a structure template at the position. Returns false when there is no such template                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `world.summon(id, x, y, z, nbt)`                     | Spawns an entity at the position, with optional NBT. Bad NBT throws a script error (`Bad entity NBT`). Returns false when the entity could not be created. With empty NBT, a mob also gets the same spawn setup as the `/summon` command                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `run(kind, id, args)`                                | Starts a card, dialog, gate, command, round or zone for the player. `args` is an object of `key` and `value` pairs that a card gets; the other kinds ignore it. Returns false, and logs why, when the pack keeps no such id or a player is needed and missing. Any other kind logs `A script runs the kind <kind>, which is not card, dialog, gate, command, round or zone, so nothing is started`                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `loot(table)`                                        | Rolls the loot table with that id, such as `minecraft:chests/simple_dungeon`, at the player's position (the world spawn with no player), and returns the stacks as a list                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `def(kind, id)`                                      | The loaded JSON of a definition of that kind, such as `cards` or `dialogs`, read only. The object is frozen, so change a copy. Gives `undefined`, and logs why, for an unknown kind, a missing or invalid file, or when no script is running                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `emit(name, values)`                                 | Fires the script event `pack:<name>` for the entries in `scripts/events` that name it, with `values` as their bindings. Returns true when one of them cancels, false otherwise                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |

#### The client rdpl object

A client script gets a smaller `rdpl`. The server members `data`, `runCommand`, `give`, `summon` and `sync`, and the rest of the table above, do not exist there, and calling one is a script error that names it.

```js
if (rdpl.keyDown("key.keyboard.left.shift") && rdpl.synced("mana") < 5) { rdpl.actionbar("Low on mana"); }
rdpl.send("mypack:cast", { spell: "fire", power: 3 });
rdpl.schedule(40, function () { rdpl.sound("minecraft:block.note_block.pling"); });
```

| Member                              | What it does                                                                                                                                                         |
| ----------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `player`, `level`                   | The client's own player and world, to read only. `player` is `null` for `client_start` and `client_logout`                                                           |
| `synced(name)`                      | The synced value the server sent this client, or `null` when none is set                                                                                             |
| `memory()`                          | One map kept for the whole client, shared by every client script. A reload, and leaving a world, empty it                                                            |
| `chat(text)`                        | Prints a line in the chat that only this player sees                                                                                                                 |
| `stage(tag)`                        | True when the client holds that stage, otherwise false                                                                                                               |
| `season()`                          | The season name the server last sent this client                                                                                                                     |
| `weight()`                          | The carried weight the server last sent this client                                                                                                                  |
| `keyDown(key)`                      | True while that key is held, by the name a keybind file uses, such as `key.keyboard.left.shift`. An unknown name gives false                                         |
| `actionbar(text)`                   | Shows text on the action bar                                                                                                                                         |
| `toast(title, text)`                | Shows a toast with that title and text                                                                                                                               |
| `sound(id)`                         | Plays the sound event at full volume and normal pitch. An unregistered id is logged and plays nothing                                                                |
| `send(name, values)`                | Sends a message to the server, see [Messages from a client](#messages-from-a-client)                                                                                 |
| `schedule(ticks, function)`         | Runs the function after that many client ticks, and never sooner than 1. Takes the same times as the server `schedule`. A reload and leaving a world clear the queue |
| `implement(interfaceName, methods)` | The same as on the server, for a Java class that expects a listener. The call runs on the client thread, under the 5 ms limit                                        |

`java(className)` is there too, as on the server. The drawing calls are not on `rdpl`: a HUD script gets them as `draw`, see [HUD scripts](#hud-scripts).

### What a script can reach

An event script, an item script and a scheduled function get these, besides `java`:

- the `rdpl` object
- the values the event provides (see the event kinds table)
- whatever the methods of those objects return

Every script gets `java(className)`, whatever its kind. It returns the class with that full name, such as `net.minecraft.world.item.Item`, so the script can call its static methods or build an object with `new`. It can load any class on the game's classpath, with no allowlist, and no class is refused, `java.lang.Runtime` and reflection objects included. If the class is not loaded yet, the call loads and initializes it. A name that is not a class fails with `The class <name> was not found`. A class that needs a class this side does not have, such as a server using a class whose methods name client only types, fails with `The class <name> cannot be used on this side`, naming the missing class, and the server keeps running. `Packages` does not exist in any script.

`rdpl.implement(interfaceName, methods)` returns a Java object that implements the interface with that full name, so a script can hand a listener to a Java class that expects one. `methods` is an object whose function properties are the interface's methods, such as `rdpl.implement("some.mod.Listener", { onDone: function (source) { rdpl.setScore("done", 1); } })`. A call into the object runs the matching function on the server thread, under the same time limit and tick budget as any other script run. The arguments reach the function as script values, and its result is converted to the method's return type. A method the object lacks runs the interface's default method when it has one, and otherwise returns the zero value of its return type (0, false or null) and logs one line. `equals`, `hashCode` and `toString` act on the object itself. A call from any thread other than the server thread does not run the script, returns the zero value and logs one line. A function that throws is logged like any script failure and the call returns the zero value.

### Limits

- A run stops after 50 ms, and the log error names the script. The engine checks the clock every 10000 instructions, so a run can overshoot the limit a little.
- A `try`/`catch` cannot keep a run alive past that limit.
- Errors are logged with the script's pack path. They never crash the game.
- `every` and the filters are checked before a script runs, so an entry that does not match costs almost nothing.
- Scripts are compiled once and cached until `/rdplserver reload`.
- A client script stops after 5 ms per run. There is no setting for it, and the same 10000 instruction clock check applies, so it can overshoot a little.
- A script that fails or runs too long three times in a row is turned off until the next reload. A clean run starts the count again, and the failures count against the script, so a `tooltip` script that fails on every hover is off after three hovers. On the server, `disableOnError` decides which kinds do this.
- A client script that is turned off, or fails, is only logged in `logs/rdpl.log` of the client's run folder. Nobody is told in chat.
- A message sent with `rdpl.send` is at most 2048 bytes of JSON under a name of at most 96 characters, and the server takes one per player per `every` ticks. See [Messages from a client](#messages-from-a-client).

These limits are set in the config's `scripts` category:

```json
{
  "scripts": {
    "disableOnError": ["player_tick", "item_use"],
    "errorLogLimit": 20,
    "timeLimitMs": 50,
    "tickBudgetMs": 10,
    "maxScheduledPerScript": 200,
    "respectClaims": true
  }
}
```

| Setting                 | Type                           | Default | What it does                                                                                                                                                                                                                                                                                    |
| ----------------------- | ------------------------------ | ------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `disableOnError`        | list of event kinds, or `none` | empty   | The kinds that turn a script off until the next reload when it fails or runs too long. Empty keeps the default: every kind except `block_place`, `block_break`, `entity_hurt`, `entity_spawn`, `entity_despawn` and `player_login`. `none` turns off no script. A list replaces the default set |
| `errorLogLimit`         | whole number, `0` for no limit | `0`     | How many errors the log names for one script. At the limit one line says the script has logged that many, and its later errors are not logged until the next reload                                                                                                                             |
| `timeLimitMs`           | milliseconds, at least 1       | `50`    | How long one script run may take before it is stopped                                                                                                                                                                                                                                           |
| `tickBudgetMs`          | milliseconds, `0` for no limit | `0`     | The most all scripts together may use in one server tick. A script run that would start after that waits for the next tick, and due scheduled functions wait in the queue for it                                                                                                                |
| `maxScheduledPerScript` | whole number, `0` for no limit | `0`     | How many scheduled functions one script may have waiting at once. More are dropped                                                                                                                                                                                                              |
| `respectClaims`         | `true` or `false`              | `false` | `true`: `placeStructure`, `summon`, the position form of `capability` and of `scanAt` refuse a spot inside a claim the script's player may not build in. With no player, any claim refuses. `false` ignores claims                                                                              |
| `stopOnCancel`          | `true` or `false`              | `true`  | `true`: a `mod_event` or hook entry stops its event at the first cancel. `false`: the rest of its entries still run. Every other event always stops at the first cancel                                                                                                                         |

## The control layer

*control*

Everything that stops or changes generation is grouped, and each group has one key in the config's `control` category with three values:

| Value     | What it means                                                        |
| --------- | -------------------------------------------------------------------- |
| `default` | The pack decides. This mod's own defaults fill what it leaves out    |
| `global`  | The pack's settings are ignored and this mod's own defaults are used |
| `off`     | The group is disabled entirely and no pack can enable it             |

The groups are `ores`, `generators`, `biomes`, `structures`, `spawning`, `bedrock`, `voidWorld`, `recipes`, `terrain`, `replacements`, `villages`, `entities`, `chunks`, `blastPlaster`, `ownership`, `claims`, `commands` and `server`.

Settings resolve **biome section → world template → default**. The config decides only who wins; the settings themselves go in a world template's `settings` block. Older versions also read them from the config: a value left there is ignored, so move it to a world template:

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "monsterCap": 40,
    "flatBedrock": true,
    "worldGameMode": "creative",
    "oreWhitelist": ["minecraft", "mypack"],
    "pregenOnNewWorld": 63
  }
}
```

With a group's control at `default` these win, at `global` they are ignored and the defaults are used, and at `off` the whole group does nothing no matter what any pack says. A key a template names that nothing reads is warned about once in the log, and so is a key in a `biomes` section that is not a village setting.

The config file is `config/resourcedatapackloader-common.toml`. Every key below marked **config only** carries the same name there, under its category, and a list is written as the TOML list the game's config format uses.

## What each group does

*control*

Every setting below is read through its group, so the group's `control` key decides whether a pack's value is read. A setting goes in a world template's `settings` block under its name; one marked **config only** is read from the config alone, and a pack writing it is warned and ignored.

### Ores

*what each group does*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "blockOres": true,
    "logBlockedOres": true,
    "oreWhitelist": ["minecraft", "mypack"],
    "prospectItems": ["minecraft:compass=iron_vein|coal_seam", "mypack:dowsing_rod=*,12"],
    "prospectItemsAreBlacklist": false,
    "prospectDrops": false,
    "prospectSlow": 2,
    "prospectWear": 2,
    "oreTypes": ["COAL", "IRON"],
    "oreTypesAreBlacklist": true,
    "blockOreDimensions": ["minecraft:overworld", "minecraft:the_nether"],
    "blockOreDimensionsAreBlacklist": false
  }
}
```

`control.ores` decides this group. Blocking ore generation by mod and by ore type.

| Setting                          | Type            | Default         | What it does                                                                                                                                                                                                                                                                                                                                                                                                                   |
| -------------------------------- | --------------- | --------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `blockOres`                      | boolean         | `false`         | `true`: stop every mod, and Minecraft itself, from generating ores. Only the mods in oreWhitelist still generate. An ore is a placed feature built on the game's ore or scattered ore feature, the ones 1.12.2 raised its ore event for, which covers Minecraft's and most mods' ores, dirt, gravel and the stone kinds. A pack's own worldgen entries are never blocked, by this or by oreTypes. `false`: no ores are blocked |
| `logBlockedOres`                 | boolean         | `true`          | `true`: logs the first time each mod and ore type is turned away. `false`: nothing is logged                                                                                                                                                                                                                                                                                                                                   |
| `oreWhitelist`                   | list of mod ids | `["minecraft"]` | The mods still allowed to generate ore while `blockOres` is `true`                                                                                                                                                                                                                                                                                                                                                             |
| `prospectItems`                  | list            | empty           | Items that prospect for vein shaped worldgen entries when a sneaking player breaks a block with one, as item=entry\|entry[,radius in chunks] or item=*[,radius], e.g. minecraft:compass=iron_vein\|coal_seam or mypack:rod=*,12. The reading names the ore and a compass direction                                                                                                                                             |
| `prospectItemsAreBlacklist`      | boolean         | `false`         | `true`: each item's list is the entries it does not read. `false`: each item's list is the entries it reads                                                                                                                                                                                                                                                                                                                    |
| `prospectDrops`                  | boolean         | `false`         | `true`: a block broken in prospecting mode still drops and gives experience. `false`: the sample is spent                                                                                                                                                                                                                                                                                                                      |
| `prospectSlow`                   | int, 1 to 100   | `2`             | How many times longer a sneaking player with a tagged item takes to break a block. `1` is normal speed                                                                                                                                                                                                                                                                                                                         |
| `prospectWear`                   | int, 2 to 1000  | `2`             | How many times the normal wear a prospecting break costs the tool. `2`, double, is the least allowed, and an item with no durability pays nothing                                                                                                                                                                                                                                                                              |
| `oreTypes`                       | list            | empty           | Ore types this applies to, whoever generates them and whatever the whitelist says. Known types: COAL, IRON, COPPER, GOLD, REDSTONE, DIAMOND, LAPIS, EMERALD, QUARTZ, DIRT, GRAVEL, DIORITE, GRANITE, ANDESITE, TUFF, CLAY, SILVERFISH, CUSTOM for any other ore                                                                                                                                                                |
| `oreTypesAreBlacklist`           | boolean         | `true`          | `true`: the types in `oreTypes` are the ones blocked. `false`: only those types generate                                                                                                                                                                                                                                                                                                                                       |
| `blockOreDimensions`             | list            | empty           | The dimensions ore blocking applies to, empty meaning every one. A dimension outside the scope is not touched at all, so another mod's ores generate there while the overworld stays blocked                                                                                                                                                                                                                                   |
| `blockOreDimensionsAreBlacklist` | boolean         | `false`         | `true`: the dimensions listed are the ones left alone. `false`: only the dimensions listed are affected                                                                                                                                                                                                                                                                                                                        |

### Biomes

*what each group does*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "logBlockedBiomes": true,
    "blockBiomes": true,
    "biomeWhitelist": ["minecraft", "mypack"],
    "biomeNames": ["minecraft:badlands", "minecraft:wooded_badlands"],
    "biomeNamesAreBlacklist": true,
    "blockBiomeDimensions": ["minecraft:overworld"],
    "blockBiomeDimensionsAreBlacklist": false
  }
}
```

`control.biomes` decides this group. Blocking biomes by mod and by name, and what replaces them.

| Setting                            | Type            | Default                   | What it does                                                                                                                                                                                                                                                                                                                              |
| ---------------------------------- | --------------- | ------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `logBlockedBiomes`                 | boolean         | `true`                    | `true`: logs a per-mod count of which biomes were blocked. `false`: nothing is logged                                                                                                                                                                                                                                                     |
| `blockBiomes`                      | boolean         | `false`                   | `true`: stop every biome from generating except the mods in biomeWhitelist. Blocked biomes become the void biome, or what the world template's roles and fallback name. Blocking every biome while the world template is void, with no roles and a void default, makes the voidWorldDimensions a void world. `false`: no biome is blocked |
| `biomeWhitelist`                   | list of mod ids | `["minecraft"]`           | The mods whose biomes still generate while `blockBiomes` is `true`. A pack biome uses the pack's namespace                                                                                                                                                                                                                                |
| `biomeNames`                       | list            | empty                     | Biomes this applies to, by id such as minecraft:birch_forest or by the name the game shows, such as Birch Forest. As a blacklist they are blocked whoever owns them. As a whitelist, a listed biome still needs its mod in biomeWhitelist while blockBiomes is `true`                                                                     |
| `biomeNamesAreBlacklist`           | boolean         | `true`                    | `true`: the names in `biomeNames` are blocked. `false`: only those names generate                                                                                                                                                                                                                                                         |
| `blockBiomeDimensions`             | list            | `["minecraft:overworld"]` | The dimensions biome blocking applies to. Empty means every one                                                                                                                                                                                                                                                                           |
| `blockBiomeDimensionsAreBlacklist` | boolean         | `false`                   | `true`: blocking skips the dimensions listed. `false`: it applies only to them                                                                                                                                                                                                                                                            |

`biomeNames`, `biomeWhitelist` and `flatBedrockBiomes` also take pattern and combined entries beside plain names. This blocks the badlands and every biome whose registry name ends in `ocean`, and every biome with `ocean` in its name that is either the deep ocean or the cold ocean:

```json
{
  "settings": {
    "biomeNames": [
      "minecraft:badlands",
      {"regex": "minecraft:.*ocean"},
      {"and": [{"regex": ".*ocean.*"}, {"or": ["minecraft:deep_ocean", "minecraft:cold_ocean"]}]}
    ],
    "biomeNamesAreBlacklist": true
  }
}
```

| Entry                    | Matches                                                                                                                                                   |
| ------------------------ | --------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `"name"`                 | A friendly name or a full registry name, in any letter case                                                                                               |
| `"#tag"`                 | Biomes in a biome tag such as `#minecraft:is_ocean`, or a biome type word such as `#ocean`. Not in `biomeWhitelist`                                       |
| `{"regex": "<pattern>"}` | Biomes whose full registry name, such as `minecraft:deep_ocean`, matches the whole pattern. In `biomeWhitelist` the entry tests the biome, not its mod id |
| `{"and": [<entries>]}`   | Biomes that every entry inside matches                                                                                                                    |
| `{"or": [<entries>]}`    | Biomes that at least one entry inside matches                                                                                                             |

An entry inside `and` or `or` is a plain name or another object. A pattern that is not valid regex is logged with the file, the list and the pattern, and its entry is ignored. A pattern that matches no registered biome is logged too. See the reference page for the whole table.

#### Features and lakes by biome

*what each group does*

**A biome entry can drop world features and add a lake.** The `biomes` object inside `settings` takes an entry per biome, named by its id or a friendly name. `remove_features` lists features that stop generating in the biomes the entry names. `lakes` adds a lake of a chosen block in them.

```json
{
  "settings": {
    "biomes": {
      "minecraft:plains": {
        "remove_features": ["minecraft:trees_plains", "minecraft:flower_plains"],
        "lakes": { "block": "minecraft:lava", "chance": 6 }
      }
    }
  }
}
```

| Key               | Type         | Default | What it does                                                                                                                                                                                           |
| ----------------- | ------------ | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `remove_features` | list of ids  | none    | Placed features that stop generating in the biomes the entry names, by id such as `minecraft:trees_plains`. An id no placed feature of the game, a mod or a pack answers to is logged once and ignored |
| `lakes`           | object       | none    | Adds a lake of `block` in the biomes the entry names, as a placed feature of its own. A lava lake sits underground, a lake of any other block on the surface                                           |
| `lakes.block`     | block id     | none    | The block the lake is filled with, `minecraft:water`, `minecraft:lava` or any other block. Required                                                                                                    |
| `lakes.chance`    | whole number | `4`     | One chunk in this many gets a lake. `1` is every chunk. A value that is not a whole number of 1 or more is logged and `4` is used                                                                      |

### Generators

*what each group does*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "blockWorldGenerators": true,
    "generatorWhitelist": ["minecraft", "mypack"],
    "blockedGenerators": ["tconstruct"],
    "blockGeneratorDimensions": ["minecraft:overworld"],
    "blockGeneratorDimensionsAreBlacklist": false,
    "generatorTypes": ["ores", "lakes"],
    "generatorTypesAreBlacklist": true,
    "generatorTypeMap": ["mymod=ores", "sky_island=structures"],
    "logBlockedGenerators": true
  }
}
```

`control.generators` decides this group. Blocking other mods' world generation by mod and by what it makes. A generator is a placed feature, owned by its id's namespace; Minecraft's own features, this mod's and a pack's worldgen entries are never blocked.

| Setting                                | Type                        | Default                   | What it does                                                                                                                                                                                                                                                                              |
| -------------------------------------- | --------------------------- | ------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `blockWorldGenerators`                 | boolean                     | `false`                   | `true`: stop every mod generating through its own placed features, which is how mods add slime islands, cave crystals and the like. Only the mods in generatorWhitelist still generate. `false`: no generator is blocked                                                                  |
| `generatorWhitelist`                   | list of mod ids             | `["minecraft"]`           | The mods still allowed to generate while `blockWorldGenerators` is `true`                                                                                                                                                                                                                 |
| `blockedGenerators`                    | list of mod ids or id parts | empty                     | Individual generators blocked outright, whatever the whitelist says, by mod id or by part of a placed feature id                                                                                                                                                                          |
| `blockGeneratorDimensions`             | list                        | `["minecraft:overworld"]` | The dimensions generator blocking applies to. Empty means every one                                                                                                                                                                                                                       |
| `blockGeneratorDimensionsAreBlacklist` | boolean                     | `false`                   | `true`: blocking skips the dimensions listed. `false`: it applies only to them                                                                                                                                                                                                            |
| `generatorTypes`                       | list                        | empty                     | Types this applies to, whoever owns the generator and whatever the whitelist says: `ores`, `structures`, `flora`, `lakes`, `terrain`, or `unknown` for the ones nothing matched. The type comes from words in the feature's id, so `crystal_ore` is ores and `slime_island` is structures |
| `generatorTypesAreBlacklist`           | boolean                     | `true`                    | `true`: the types in `generatorTypes` are the ones blocked. `false`: only those types generate                                                                                                                                                                                            |
| `generatorTypeMap`                     | list of `pattern=type`      | empty                     | Types for generators the id does not describe, the pattern being a mod id or part of a feature id, e.g. mymod=ores. Mapped entries are checked before the built-in words, so they also correct one the words read the wrong way                                                           |
| `logBlockedGenerators`                 | boolean                     | `true`                    | `true`: logs each generator with the type it was given the first time it is blocked. `/rdplserver generators` shows the running totals by mod and type. `false`: nothing is logged                                                                                                        |

### Replacements

*what each group does*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "blockReplacements": ["minecraft:andesite=minecraft:stone", "minecraft:oak_log[axis=y]=minecraft:spruce_log[axis=y]"],
    "blockReplacementDimensions": ["minecraft:overworld"],
    "blockReplacementDimensionsAreBlacklist": false,
    "blockReplacementMinHeight": -64,
    "blockReplacementMaxHeight": 128,
    "blockReplacementKey": "cleanup_v1",
    "logBlockReplacements": true
  }
}
```

`control.replacements` decides this group. Block replacement in chunks that already exist.

| Setting                                  | Type               | Default | What it does                                                                                                                                                                                                                                               |
| ---------------------------------------- | ------------------ | ------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `blockReplacements`                      | list               | empty   | Blocks swapped out of chunks as they load, written as block=block with an optional state on either side, such as minecraft:andesite=minecraft:stone or minecraft:oak_log[axis=y]=minecraft:spruce_log[axis=y]. Every chunk is done once, new ones included |
| `blockReplacementDimensions`             | list               | empty   | The dimensions this applies to. Empty means every one                                                                                                                                                                                                      |
| `blockReplacementDimensionsAreBlacklist` | boolean            | `false` | `true`: replacement skips the dimensions listed. `false`: it applies only to them                                                                                                                                                                          |
| `blockReplacementMinHeight`              | int, -2032 to 2031 | `-64`   | The lowest y it looks at                                                                                                                                                                                                                                   |
| `blockReplacementMaxHeight`              | int, -2032 to 2031 | `319`   | The highest y it looks at                                                                                                                                                                                                                                  |
| `blockReplacementKey`                    | string             | `0000`  | Change it and every chunk goes through replacement again                                                                                                                                                                                                   |
| `logBlockReplacements`                   | boolean            | `true`  | `true`: logs the first time each replacement is made, and a total when a world catches up. `false`: nothing is logged                                                                                                                                      |

### Villages and cities

*what each group does*

`control.villages` decides this group. The city and village streets a pack lays: their shape, dress, bridges, tunnels, rails, plots and plaza.

#### Village roads

*villages and cities*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "villagePathBlock": "minecraft:stone_bricks",
    "villagePathExtraWidth": 1,
    "villageBlockSizes": ["32=3", "64=1"],
    "villageCitySpacing": 4,
    "villagePathAlleyBlock": "minecraft:gravel",
    "villagePathAlleyChance": 25,
    "villagePathMinimumWidth": 0,
    "villagePathFlatRun": 6,
    "villagePlotsLeast": 12,
    "villagePlotsMost": 30,
    "villagePlotsBackRow": true,
    "villageTieStreets": true,
    "villageLayout": "mypack:downtown",
    "villagePathCenterBlock": "minecraft:quartz_block",
    "villagePathCenterDash": 2,
    "villagePathLineBlock": "minecraft:smooth_stone_slab",
    "villagePathSidewalkBlock": "minecraft:stone_bricks",
    "villagePathSidewalkWidth": 2,
    "villagePathLampBlock": "minecraft:iron_bars",
    "villagePathLampHeight": 3,
    "villagePathLampTopBlock": "minecraft:player_head",
    "villagePathLampSideBlock": "",
    "villagePathLampStructure": "",
    "villageWellStructure": ["mypack:plaza_spire=3", "mypack:fountain=1", "empty=1"],
    "villagePathDeadEnds": ["barrier", "sidewalk"],
    "villagePathIntersects": ["mypack:crosswalk"]
  }
}
```

**Mixing blocks.** Some block settings take a mix instead of one block: blocks separated by commas, each followed by a space and a weight, as in `"minecraft:stone_bricks 3, minecraft:cobblestone 1"`. A block with no weight counts once. Each block placed rolls the mix from the world seed and its spot, so the same world always builds the same pattern. The settings that take a mix are `villagePathVergeBlock`, `villagePathVergeWaterBlock`, `villagePathTunnelBlock`, `villagePathBridgeFrameBlock`, `villagePathBridgeFrameTopBlock`, `villageRailTunnelBlock`, `villageRailDeckBlock`, `villageRailSupportBlock`, `villageRailBarrierBlock`, `villageRailBridgeFrameBlock`, `villageRailBridgeFrameTopBlock`, `villageSubwayTunnelBlock`, `villageSubwayPlatformBlock`, `villageSubwayRailingBlock`, `villageSubwayBenchEndBlock` and `villageSewerMossBlock`. Every other block setting uses the first block of a mix throughout.

| Setting                    | Type                  | Default                | What it does                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| -------------------------- | --------------------- | ---------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villagePathBlock`         | text                  | empty                  | The road surface when terrainAdaptation lays city roads. Empty keeps the block the biome would use, sandstone over sand, terracotta over badlands, dirt path over earth                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `villagePathExtraWidth`    | int, 0 or more        | `0`                    | Extra blocks of road width on each side beyond the usual 3, when terrainAdaptation lays the roads. Widens the streets themselves, so the blocks between them stand back from wide roads                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `villageBlockSizes`        | list of `size=weight` | empty                  | How deep the blocks between a city's parallel streets are, rolled once per district from its plaza position. Empty sizes every block to the largest plot the pack ships                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `villageCitySpacing`       | int, 0 to 256         | `16`                   | How far apart city districts are seeded, in districts sized from the plots (twice the largest plot, plus a plaza and a street each side, rounded up to 16 blocks, at least 96): one district in every square of this many carries a city, and at 1 every district is one, a plaza with the well at its center and streets out of it that join the next district's. 0 seeds none. When the pack does not set it, `structureSpacing` villages=chunks sets it, at least 9 chunks. A square founds its city on its flattest district, no more than 10 blocks from high to low, in a village biome (`structureBiomes` villages= chooses those), and not where a woodland mansion could start; `structureSeparation`, `structureMinDistanceFromSpawn` and `structureMost` villages= hold cities apart as they held villages, and `structureAt` villages=x,z founds cities only where it pins them. A city grows only onto districts within reach of its first well whose ground rises no more than 6 blocks and stays above the water line, and a city of two or fewer plots and wells is not built |
| `villagePathAlleyBlock`    | block                 | empty                  | The surface of an alley, a road too narrow to carry lines and sidewalks. An alley runs between the sidewalks of the streets it meets and carries none of its own, and no crossing is painted where it meets a street. Empty lays alleys with the road block                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `villagePathAlleyChance`   | int, 0 or more        | `0`                    | The percent chance a street is laid as an alley rather than at its full width. 0 lays no alleys                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `villagePathMinimumWidth`  | int, 0 or more        | `0`                    | The narrowest street allowed. A street that would be laid narrower than this is not laid at all, and the district lays out around the gap. 0 never refuses                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `villagePathFlatRun`       | int, 0 or more        | `6`                    | Streets hold each grade for at least this many blocks before stepping, anchored to world coordinates so segments agree across pieces. 0 or 1 lets a street step every block                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `villagePlotsLeast`        | int, 0 or more        | `0`                    | How many plots a city grows to: districts are added ring by ring around its center until they hold at least this many, never more than villagePlotsMost. 0 lays the center district alone                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `villagePlotsMost`         | int, 0 or more        | `0`                    | The most plots a city may hold: growth stops before the district that would pass it and no district seats more, and a district that reaches it leaves out the alleys no plot fronts. 0 sets no ceiling                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `villagePlotsBackRow`      | boolean               | `true`                 | `true`: once the village has grown, a second pass seats a plot directly behind every plot that fronts a street, turned to face it, with the same roll and the same room test, so the inside of a block between two streets is built rather than left bare. `false`: the inside of a block between two streets is left bare                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `villageTieStreets`        | boolean               | `true`                 | `true`: a district that cannot grow its streets to the standing village gets a straight tie street laid to the nearest street it lines up with. `false`: such a district is taken back down                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `villageLayout`            | text                  | empty                  | Names a [city layout map](07-generating-the-world.md#city-layout-maps), or a weighted list of them, that lays the village out from a drawn street plan instead of growing it                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `villagePathCenterBlock`   | block                 | empty                  | A center line down the middle of the road. Empty draws none                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `villagePathCenterDash`    | int, 0 or more        | `0`                    | Dashes that line: N blocks of line, then one of road. Anchored to world coordinates, so the dashes of one road piece continue into the next. `0` keeps it solid                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `villagePathLineBlock`     | block                 | empty                  | Edge lines between road and sidewalk. Empty draws none                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `villagePathSidewalkBlock` | block                 | empty                  | Sidewalks, laid level with the road outside the edge lines. Empty lays none                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `villagePathSidewalkWidth` | int, 0 or more        | `2`                    | How wide each sidewalk is, once `villagePathSidewalkBlock` is set                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `villagePathLampBlock`     | text                  | `minecraft:oak_fence`  | The block a lamp post along a street is built from, stacked villagePathLampHeight tall on the curb. A street or alley stands one at each end, one where another street meets it and one every 7 to 12 blocks between, on its lower side and on the other only where that has no room, and a cul-de-sac rings its rim with them. None stands on a bridge, in a tunnel or within two blocks of a door. Empty stands no lamp posts                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `villagePathLampHeight`    | int, 1 or more        | `3`                    | How many blocks tall the post stands before its head                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `villagePathLampTopBlock`  | block                 | `minecraft:black_wool` | The head on top of the post. Empty leaves it bare                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `villagePathLampSideBlock` | block                 | `minecraft:torch`      | The light hung on each side of the head, facing outward. Empty hangs none                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `villagePathLampStructure` | text                  | empty                  | A structure file placed as the whole lamp instead of stacking the three lamp blocks, named `mypack:street_lamp` and read from that pack's `structures` folder. It is centered on the lamp spot with its lowest layer on the curb, and the blocks it lays are held so nothing else overwrites them. Empty stacks the blocks                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `villageWellStructure`     | list                  | empty                  | Structure files placed as the centerpiece of every plaza, one weighted entry per line written name=weight like mypack:plaza_spire=3, rolled once per plaza. It is centered on a six block square cleared and floored with villagePathBlock, its lowest layer on that floor. Empty, the empty share, or a structure that cannot be loaded builds the game's own well there instead. An entry not written name=weight is left out                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `villagePathDeadEnds`      | list                  | empty                  | How a street that dead ends is closed off, one entry per line, rolled per end: sidewalk paves the end row with the sidewalk block and barrier stands villagePathBridgeBarrierBlock along it villagePathBridgeBarrierHeight tall; any other entry is ignored. They close only an end that grew no cul-de-sac, a style whose block is not set drops out of the roll, and an alley end takes only barrier. Empty leaves such ends open                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `villagePathIntersects`    | list                  | empty                  | Designs painted at junctions, named by registry key from a pack's `<namespace>/pathintersects/`. One entry paints every junction alike; several are picked per junction by weight                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |

**Junction designs.** `villagePathIntersects` names files a pack ships, each one a small picture of what to paint where roads meet, drawn as rows of single characters, one character to a block.

`<namespace>/pathintersects/*.json`

The file's path is the design's registry key, which `villagePathIntersects` then names.

```json
{
  "name": "Crosswalk",
  "weight": 3,
  "legend": { "w": "minecraft:quartz_block", "y": "minecraft:yellow_wool" },
  "mouth": ["wwww", "....", "wwww"],
  "corner": ["yy.", "y..", "..."]
}
```

| Key      | Value                              | Default       | What it does                                                                                                                                                                                                                                     |
| -------- | ---------------------------------- | ------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `name`   | string                             | the file name | A label for the design. It does not change how the design is painted                                                                                                                                                                             |
| `weight` | int, 1 and up                      | `1`           | Share of junctions this design wins when several are listed                                                                                                                                                                                      |
| `legend` | object of one character to a block | none          | The characters the rows may use beyond the roles below. A character that is already a role is refused with a log line                                                                                                                            |
| `mouth`  | list of strings                    | none          | Rows painted on each approach, outside the crossing road. The first row is the one nearest the junction and the rest work outward. Characters run across the road and repeat where a row is shorter than the road is wide                        |
| `corner` | list of strings                    | none          | Rows painted inside the junction itself. The first row is the one nearest the crossing road's edge, and within a row the first character is the one nearest the road's own edge, working inward. A cell the picture does not reach is left alone |

Five characters are roles rather than blocks, so they follow whatever the road is already dressed in: `r` is the road surface, `l` the edge line, `s` the sidewalk, `.` leaves the block exactly as it was, and `c` is reserved and paints the road surface. A role whose block the pack never set falls back to the road surface, and any other character is looked up in the `legend`, falling back to the road surface as well. A design with neither `mouth` nor `corner` is dropped with a log line.

Which design a junction gets is worked out from the world seed and the junction's own position, so the same world always paints the same junctions. A design is painted only where three or more streets meet, at a junction or at a well's plaza; two streets meeting render as a plain elbow.

#### Village bridges and piers

*villages and cities*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "villagePathSupportBlock": "minecraft:gravel",
    "villagePathBridgeBlock": "minecraft:oak_planks",
    "villagePathBridgeSidewalkBlock": "minecraft:oak_planks",
    "villagePathBridgeBarrierBlock": "minecraft:oak_fence",
    "villagePathBridgeBarrierHeight": 1,
    "villagePathBridgeDrop": 3,
    "villagePathVergeBlock": "",
    "villagePathVergeWaterBlock": "minecraft:oak_planks",
    "villagePathBridgeFrameBlock": "minecraft:stone_bricks",
    "villagePathBridgeFrameTopBlock": "minecraft:smooth_stone_slab",
    "villagePathBridgeFrameHeight": 4,
    "villagePathBridgeFrameRun": 24,
    "villagePathBridgeFrameLeast": 24,
    "villagePathPiers": ["railed", "pilings", "boardwalk"],
    "villagePathPierCargo": ["minecraft:chest=3", "mypack:crate=2,3", "empty=4"],
    "villagePathPierLoot": "resourcedatapackloader:chests/pier_cargo"
  }
}
```

| Setting                          | Type           | Default                                    | What it does                                                                                                                                                                                                                                                                                                                                                                       |
| -------------------------------- | -------------- | ------------------------------------------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villagePathSupportBlock`        | text           | empty                                      | The surface itself where the ground is bare rock, and the piers and legs under a street over water. Empty keeps vanilla gravel, sandstone in desert cities                                                                                                                                                                                                                         |
| `villagePathBridgeBlock`         | text           | empty                                      | The block a street or pier crosses water with. Empty decks it in planks of the village wood: acacia in a savanna village, spruce in a taiga village, oak elsewhere                                                                                                                                                                                                                 |
| `villagePathBridgeSidewalkBlock` | block          | empty                                      | Decks the sidewalk where a road crosses water. Empty carries the normal sidewalk block across                                                                                                                                                                                                                                                                                      |
| `villagePathBridgeBarrierBlock`  | block          | empty                                      | Barriers stacked along both edges of a bridge deck. None stands where the deck rests on ground. Empty builds none                                                                                                                                                                                                                                                                  |
| `villagePathBridgeBarrierHeight` | int, 1 or more | `1`                                        | How many blocks tall those barriers stand                                                                                                                                                                                                                                                                                                                                          |
| `villagePathBridgeDrop`          | int, 0 or more | `0`                                        | How far a road's grade must stand clear of the ground before the drop under it is bridged rather than filled solid. `0` keeps roads on the ground: they bridge water and nothing else. `3` is the rule a railway trestle follows. This moves the grade, not only the dress                                                                                                         |
| `villagePathVergeBlock`          | text           | empty                                      | The block the ground beside a street and under a plot is filled with where the city has to make land: the grooves between plots and the fill down to a street across a gap, which is decked in villagePathBridgeBlock instead where the street there is a bridge. Empty follows the ground it stands on, sand, terracotta, gravel or dirt with grass on top where it would be dirt |
| `villagePathVergeWaterBlock`     | block          | `minecraft:oak_planks`                     | What that fill becomes where it stands over water, so a verge carried out onto a lake is not a column of dirt. It dresses a stone doorstep left over water too                                                                                                                                                                                                                     |
| `villagePathBridgeFrameBlock`    | block          | empty                                      | An overhead frame over a long bridge: a post up each side of the deck and a beam across the top. Each frame carries a pier down to the ground under the deck, and no lamp post is raised on the row it stands on. Empty builds none                                                                                                                                                |
| `villagePathBridgeFrameTopBlock` | block          | empty                                      | The beam across the top of that frame. Empty uses `villagePathBridgeFrameBlock`                                                                                                                                                                                                                                                                                                    |
| `villagePathBridgeFrameHeight`   | int, 1 or more | `4`                                        | How many blocks of clear headroom the frame leaves over the deck, the beam lying one block above that                                                                                                                                                                                                                                                                              |
| `villagePathBridgeFrameRun`      | int, 1 or more | `24`                                       | How many rows apart the frames stand when a bridge is long enough for several. They are spread symmetrically about the middle of the bridged run                                                                                                                                                                                                                                   |
| `villagePathBridgeFrameLeast`    | int, 1 or more | `24`                                       | The shortest bridged run that gets a frame at all. A shorter bridge is left plain                                                                                                                                                                                                                                                                                                  |
| `villagePathPiers`               | list           | empty                                      | Pier styles for a street that dead ends over water: the bridged tail becomes a pier instead of a bridge to nowhere. The styles are railed, pilings and boardwalk; several entries roll one per pier. Empty leaves such a tail a plain bridge                                                                                                                                       |
| `villagePathPierCargo`           | list           | empty                                      | Cargo stood along the inside of a pier's rails, as block=weight entries, block=weight,height to stack it, or empty=weight for the share left clear. A block may carry its state in brackets, and one with a facing turns toward the pier's middle. A height that is not 1 to 8 stands one block. Every other row rolls the list on each side. Empty leaves piers bare              |
| `villagePathPierLoot`            | text           | `resourcedatapackloader:chests/pier_cargo` | The loot table cargo blocks with an inventory are filled from, rolled the first time one is opened. A pack may replace the built-in table by shipping its own loot table at that name. Empty leaves them empty                                                                                                                                                                     |

#### Village tunnels

*villages and cities*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "villagePathTunnelBlock": "minecraft:stone_bricks",
    "villagePathTunnelDepth": 10,
    "villagePathTunnelLightBlock": "minecraft:sea_lantern",
    "villagePathTunnelLightRun": 8
  }
}
```

| Setting                       | Type           | Default | What it does                                                                                                                                                                                                                                                                                               |
| ----------------------------- | -------------- | ------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villagePathTunnelBlock`      | text           | empty   | The block a street is lined with where it bores through a hill instead of cutting it open: the walls either side of the bore and the roof over it. Empty bores no tunnels and lets a street climb the hill                                                                                                 |
| `villagePathTunnelDepth`      | int, 1 or more | `10`    | How much ground has to stand over the road surface before a stretch is bored rather than cut. A rise buried that deep for twelve rows or more is held level and bored through, its shallower approaches cut open; a shorter bump is cut as before. Only counts once `villagePathTunnelBlock` names a block |
| `villagePathTunnelLightBlock` | block          | empty   | A light set into the tunnel roof down its center line. Empty lights none                                                                                                                                                                                                                                   |
| `villagePathTunnelLightRun`   | int, 1 or more | `8`     | How many blocks apart those lights sit. Anchored to world coordinates, so the lights of one road piece continue into the next; a tunnel too short to reach one of those spots is lit once, in its middle                                                                                                   |

#### Village sewers

*villages and cities*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "villageSewerBlock": "minecraft:stone_bricks",
    "villageSewerDepth": 8,
    "villageSewerHeight": 3,
    "villageSewerWidth": 5,
    "villageSewerWaterBlock": "minecraft:water",
    "villageSewerWalkBlock": "minecraft:chiseled_stone_bricks",
    "villageSewerLightBlock": "minecraft:glowstone",
    "villageSewerLightRun": 8,
    "villageSewerLadderBlock": "minecraft:ladder",
    "villageSewerCoverBlock": "minecraft:iron_trapdoor",
    "villageSewerMossBlock": "minecraft:mossy_cobblestone",
    "villageSewerMossChance": 30,
    "villageSewerVineBlock": "minecraft:vine",
    "villageSewerVineChance": 20,
    "villageSewerWellEntrance": true
  }
}
```

| Setting                    | Type           | Default           | What it does                                                                                                                                                                                                                                                                                                                                                 |
| -------------------------- | -------------- | ----------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `villageSewerBlock`        | block name     | empty             | The block a sewer is lined with under a village's streets and alleys: its floor, its two walls and its roof. Empty digs no sewers                                                                                                                                                                                                                            |
| `villageSewerDepth`        | int, 4 or more | `8`               | How far under a street's own surface the sewer floor sits. The sewer follows the street it runs under, so a climbing street carries a climbing sewer. Needs `villageSewerBlock`                                                                                                                                                                              |
| `villageSewerHeight`       | int, 2 or more | `3`               | How many blocks of headroom stand over the walkway                                                                                                                                                                                                                                                                                                           |
| `villageSewerWidth`        | int, 3 or more | `5`               | How wide the sewer runs, counted across including its two walls. An even number is rounded up so the channel keeps the middle                                                                                                                                                                                                                                |
| `villageSewerWaterBlock`   | block name     | `minecraft:water` | What fills the channel down the middle. Empty leaves the channel dry                                                                                                                                                                                                                                                                                         |
| `villageSewerWalkBlock`    | block name     | empty             | What the walkways either side of the channel are surfaced with. Empty walks on the lining block                                                                                                                                                                                                                                                              |
| `villageSewerLightBlock`   | block name     | empty             | The block set into the roof over the channel as a light. Empty lights none                                                                                                                                                                                                                                                                                   |
| `villageSewerLightRun`     | int, 1 or more | `8`               | How many blocks apart those lights sit. Anchored to world coordinates, so the lights of one road piece continue into the next                                                                                                                                                                                                                                |
| `villageSewerLadderBlock`  | text           | empty             | The block a manhole shaft is climbed by, set down the shaft from the street to the sewer roof. Empty leaves the shaft open                                                                                                                                                                                                                                   |
| `villageSewerCoverBlock`   | block name     | empty             | The block covering a manhole, set flush in an east-west street wherever a street or alley meets it, and on the plaza where that street crosses the sewer loop. A wooden trapdoor is the usual choice: an iron one takes a redstone signal and no player can open it by hand, which shuts the sewer to them. Empty leaves the shaft mouth open                |
| `villageSewerMossBlock`    | block name     | empty             | A second block mixed into the lining here and there, mossy stone among plain for instance. Empty lines the sewer with one block throughout                                                                                                                                                                                                                   |
| `villageSewerMossChance`   | 0 to 100       | `25`              | What percentage of lining blocks come out as that second block. Rolled per block position from the world seed, so the same sewer always comes out the same                                                                                                                                                                                                   |
| `villageSewerVineBlock`    | block name     | empty             | A block hung on the inside of the sewer walls here and there, vines for instance. It is clung to whichever wall it stands against. Empty hangs nothing                                                                                                                                                                                                       |
| `villageSewerVineChance`   | 0 to 100       | `20`              | What percentage of the cells beside a wall carry it. Rolled per block position from the world seed, so the same sewer always hangs the same                                                                                                                                                                                                                  |
| `villageSewerWellEntrance` | boolean        | `true`            | `true`: a loop of sewer under the plaza ring around the well, every street's sewer running through it, and a manhole on the plaza down onto the loop on each side where an east-west street crosses it, so the sewers are one connected system with a way in at the town center. `false`: each street's sewer ends at the well and the plaza has no way down |

**Sewers.** Naming `villageSewerBlock` digs a sewer under every street and alley, `villageSewerDepth` blocks beneath that street's own surface. It is not a network of its own: it follows the streets, so wherever they go the sewer goes, it climbs where they climb, and two sewers meet under a crossroads because the streets above them meet; where a street or alley ends against another, its sewer runs on under that one to join it. A cul-de-sac and a stretch carried on a bridge carry none. The section is a lined floor, a channel down the middle filled with `villageSewerWaterBlock`, a walkway either side surfaced with `villageSewerWalkBlock`, `villageSewerHeight` blocks of headroom and a lined roof, `villageSewerWidth` wide across including its two walls, and `villageSewerLightBlock` sets a light into the roof over the channel every `villageSewerLightRun` blocks. Where a subway bore passes through the sewer's depth, under the street or beside it, the sewer is walled solid across it and any track there is left alone. A street's sewer stops at the loop around the well when `villageSewerWellEntrance` is `true`, and at the well itself when it is `false`. A sewer never rises far enough to disturb the street over it, and a stretch with no room between the street and the world floor is skipped rather than squeezed.

#### Village railways

*villages and cities*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "villageRailLines": 1,
    "villageRailSpacing": 48,
    "villageRailDirection": "ew",
    "villageRailWidth": 3,
    "villageRailBlock": "minecraft:rail",
    "villageRailTrackSeat": "auto",
    "villageRailBedBlock": "minecraft:gravel",
    "villageRailTieBlock": "minecraft:spruce_planks",
    "villageRailTieRun": 2,
    "villageRailTracks": 2,
    "villageRailTrackGap": 2,
    "villageRailShoulderBlock": "minecraft:gravel",
    "villageRailShoulderWidth": 1,
    "villageRailPowerBlock": "minecraft:powered_rail",
    "villageRailPowerBase": "minecraft:redstone_block",
    "villageRailPowerRun": 16,
    "villageRailClimb": 8,
    "villageRailTail": 48,
    "villageRailSupportBlock": "minecraft:oak_log",
    "villageRailDeckBlock": "minecraft:oak_planks",
    "villageRailBarrierBlock": "minecraft:oak_fence",
    "villageRailBridgeFrameBlock": "minecraft:stone_bricks",
    "villageRailBridgeFrameTopBlock": "minecraft:smooth_stone_slab",
    "villageRailBridgeFrameHeight": 4,
    "villageRailBridgeFrameRun": 24,
    "villageRailBridgeFrameLeast": 24,
    "villageRailTunnelBlock": "minecraft:stone_bricks",
    "villageRailTunnelDepth": 6,
    "villageRailTunnelLightBlock": "minecraft:glowstone",
    "villageRailTunnelLightRun": 8
  }
}
```

| Setting                          | Type                 | Default | What it does                                                                                                                                                                                                                                                                                                                                                |
| -------------------------------- | -------------------- | ------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villageRailLines`               | int, 0 or more       | `0`     | How many railway lines run through a city, laid before any street so the town grows around them, each running the length of the city. At villageCitySpacing 1 every district is a city and carries its own. 0 lays none                                                                                                                                     |
| `villageRailSpacing`             | int, 1 or more       | `48`    | The fewest blocks of clear ground between one railway line's bed and the next of the same city. 1 lays them a block apart, which is how a pack builds a yard of parallel lines                                                                                                                                                                              |
| `villageRailDirection`           | text                 | `any`   | Which way the lines run: `ew` east to west, `ns` north to south, `any` rolls it per city. `e`, `w`, `n` and `s` are read the same way                                                                                                                                                                                                                       |
| `villageRailWidth`               | int, 3 or more       | `3`     | The least the railbed is. `3` carries one track down the middle and `5` carries two; a bed asked for more tracks than that fits widens to hold them                                                                                                                                                                                                         |
| `villageRailBlock`               | block                | empty   | The track. Empty lays vanilla rails, which minecarts ride; any other block is laid as it stands                                                                                                                                                                                                                                                             |
| `villageRailTrackSeat`           | `auto`, `on` or `in` | `auto`  | Where the track sits. `auto` seats a rail block on the bed and sets any other block flush into the bed surface; `on` always lays it on the bed; `in` always sets it into the bed. A track set into the bed is how a pack lays a rail look out of iron blocks or slabs rather than minecart rails, and a level crossing then runs flush through the pavement |
| `villageRailBedBlock`            | block                | empty   | The bed under the track. Empty lays gravel                                                                                                                                                                                                                                                                                                                  |
| `villageRailTieBlock`            | text                 | empty   | The sleeper laid across the bed every villageRailTieRun rows. Empty lays oak planks                                                                                                                                                                                                                                                                         |
| `villageRailTieRun`              | int, 1 or more       | `2`     | How many rows apart the sleepers lie                                                                                                                                                                                                                                                                                                                        |
| `villageRailTracks`              | int, 0 or more       | `0`     | How many tracks the one bed carries, side by side and `villageRailTrackGap` apart. **The bed widens to hold them all**, so three tracks share one railbed rather than becoming three lines. `0` lays one track on a bed under five wide and two on a wider one                                                                                              |
| `villageRailTrackGap`            | int, 2 or more       | `2`     | How many blocks apart the tracks on a bed sit, center to center. `2`, the least allowed, leaves one block of bed between them, which is what keeps them from curving into one another the way touching rails do                                                                                                                                             |
| `villageRailShoulderBlock`       | block                | empty   | Dresses the outermost columns of the bed, a maintenance path beside the track and the railway's answer to a road sidewalk. Empty lays none                                                                                                                                                                                                                  |
| `villageRailShoulderWidth`       | int, 0 or more       | `1`     | How many columns wide that shoulder is on each side, added outside `villageRailWidth`. Needs `villageRailShoulderBlock`                                                                                                                                                                                                                                     |
| `villageRailPowerBlock`          | block                | empty   | The powered track set into the line every `villageRailPowerRun` rows. Empty uses a vanilla powered rail; a block that is not a rail is simply laid there                                                                                                                                                                                                    |
| `villageRailPowerBase`           | block                | empty   | What sits under a powered track to feed it. Empty uses a redstone block                                                                                                                                                                                                                                                                                     |
| `villageRailPowerRun`            | int, 0 or more       | `0`     | Every so many rows a powered rail over a redstone block is set into a vanilla rail track, so a cart keeps rolling. `0` powers none, and any track but vanilla rails ignores it                                                                                                                                                                              |
| `villageRailClimb`               | int, 1 or more       | `8`     | How many rows the line runs level for every block it climbs or falls. `1` grades it as steep as a road                                                                                                                                                                                                                                                      |
| `villageRailTail`                | int, 0 or more       | `48`    | How far a railway line runs on past the last district of the city at either end                                                                                                                                                                                                                                                                             |
| `villageRailSupportBlock`        | text                 | empty   | The post block under a trestle, where the line runs over water or a drop. Empty uses oak logs                                                                                                                                                                                                                                                               |
| `villageRailDeckBlock`           | text                 | empty   | The deck a trestle carries the bed on. Empty uses oak planks                                                                                                                                                                                                                                                                                                |
| `villageRailBarrierBlock`        | block                | empty   | Barriers along both edges of a trestle deck. Empty stands none                                                                                                                                                                                                                                                                                              |
| `villageRailBridgeFrameBlock`    | block                | empty   | An overhead frame over a long trestle: a post up each side of the deck and a beam across the top. Every row that carries one also carries its support posts down to the bed. Empty builds none                                                                                                                                                              |
| `villageRailBridgeFrameTopBlock` | block                | empty   | The beam across the top of that frame. Empty uses `villageRailBridgeFrameBlock`                                                                                                                                                                                                                                                                             |
| `villageRailBridgeFrameHeight`   | int, 2 or more       | `4`     | How many blocks of clear headroom the frame leaves over the deck, the beam lying one block above that                                                                                                                                                                                                                                                       |
| `villageRailBridgeFrameRun`      | int, 2 or more       | `24`    | How many rows apart the frames stand when a trestle is long enough for several                                                                                                                                                                                                                                                                              |
| `villageRailBridgeFrameLeast`    | int, 2 or more       | `24`    | The shortest trestle that gets a frame at all. A shorter trestle is left plain                                                                                                                                                                                                                                                                              |
| `villageRailTunnelBlock`         | text                 | empty   | The block a railway line is lined with where it bores through a hill instead of climbing it. Empty bores no tunnels                                                                                                                                                                                                                                         |
| `villageRailTunnelDepth`         | int, 1 or more       | `6`     | How much ground must stand over the bed before a stretch is bored rather than cut. Needs `villageRailTunnelBlock`                                                                                                                                                                                                                                           |
| `villageRailTunnelLightBlock`    | block                | empty   | A light set into a railway tunnel's roof down its center line. Empty lights none                                                                                                                                                                                                                                                                            |
| `villageRailTunnelLightRun`      | int, 1 or more       | `8`     | How many blocks apart those tunnel lights sit, anchored to world coordinates so pieces agree                                                                                                                                                                                                                                                                |

**Where a line goes.** The lines run parallel, on the axis `villageRailDirection` names, and are spaced out from the city's first well in turn, first one side then the other, each keeping at least `villageRailSpacing` blocks of ground between its bed and the next line's. A railway starts clear of the plaza and the plots around it and slides aside wherever it would lie along a street; a subway starts on the well's row and slides onto the nearest street within `villageSubwaySpacing`, so it runs under a road. A line is laid before the plots, so no plot stands on open track, and it runs the length of the city and on `villageRailTail` past its last district at either end, stopping seven blocks short of any other city in its way. Every district it passes lays its own stretch, whether the city grew there or not.

**Grade.** A railway does not climb like a street. Its bed follows the ground smoothed out over a long run and changes level by one block at most every `villageRailClimb` rows; a subway follows the ground `villageSubwayDepth` below it, and a line that cannot hold that depth anywhere along it, over the six blocks of room its lining needs above the world floor, is not laid at all. Where the ground drops away by more than three blocks, or water covers it, the line runs on a trestle: a deck of `villageRailDeckBlock` with the track on it or in it and no sleepers or shoulder, on `villageRailSupportBlock` posts under both edges every four rows, each post going down to solid ground at most 24 blocks. Where the ground rises the line is cut open, or bored through with `villageRailTunnelBlock` once the ground over the bed stands `villageRailTunnelDepth` deep for twelve rows or more; the bore carries on for as long as a block of ground still roofs it. An open cut with water within three blocks of it is walled in the tunnel lining up to the water, and the ground beside the bed is made up where it falls away. Four blocks are kept clear over the bed along the whole line. A trestle lies at one height from end to end, and the bed either side of it ramps to meet that height; where holding a trestle level and the climb rate disagree, the level wins and the ramp beside it may step sooner than `villageRailClimb` says. A trestle of `villageRailBridgeFrameLeast` rows or more carries overhead frames once `villageRailBridgeFrameBlock` names a block, `villageRailBridgeFrameRun` rows apart and spread symmetrically about the middle of the trestle, and every row that carries one carries its support posts too. A row where a street crosses the line is left without a frame.

**Crossings.** A street crosses a line straight through. At a crossing the line is held level across the street and a row beyond it on either side, and the street is graded to the line, never the other way around, ramping to that level at its own slope. The pavement keeps the surface and the track runs across it one block up, or flush in it when `villageRailTrackSeat` sets the track in the bed, so a cart crosses the street and a villager crosses the track. A line bored under a street that stands six blocks or more over it is not crossed at all: the street keeps its own grade and passes over the tunnel. That height is read from the street's ground smoothed to climb at most a block a row, before any crossing, well or railway holds it.

**Doorsteps.** The step before every door of a plot is made up with ground where the ground falls away, and a stone step left standing over water is dressed in `villagePathVergeWaterBlock`.

**Track.** With `villageRailBlock` empty the track is vanilla rail turned along the line, and `villageRailPowerRun` sets a powered rail, switched on, over a redstone block every so many rows so a cart rides the whole line; a track set into the bed carries no powered rails. A pack that wants iron blocks, bars or anything else names them instead: a block with an axis, a log for instance, is turned along the line, and any other is laid as it stands. Every rail, subway, station and sewer block may carry its state in brackets, and Mixing blocks above names the settings a weighted mix is drawn from block by block.

#### Village subways

*villages and cities*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "villageSubwayLines": 0,
    "villageSubwayDepth": 24,
    "villageSubwaySpacing": 64,
    "villageSubwayDirection": "any",
    "villageSubwayWidth": 5,
    "villageSubwayBlock": "",
    "villageSubwayTrackSeat": "auto",
    "villageSubwayBedBlock": "minecraft:gravel",
    "villageSubwayTieBlock": "minecraft:spruce_planks",
    "villageSubwayTieRun": 2,
    "villageSubwayTracks": 2,
    "villageSubwayTrackGap": 2,
    "villageSubwayShoulderBlock": "",
    "villageSubwayShoulderWidth": 1,
    "villageSubwayPowerBlock": "",
    "villageSubwayPowerBase": "minecraft:redstone_block",
    "villageSubwayPowerRun": 16,
    "villageSubwayTunnelBlock": "minecraft:stone_bricks",
    "villageSubwayTunnelLightBlock": "minecraft:glowstone",
    "villageSubwayTunnelLightRun": 8,
    "villageSubwayClimb": 8,
    "villageSubwayTail": 48,
    "villageSubwaySurfaces": 25
  }
}
```

| Setting                         | Type           | Default | What it does                                                                                                                                                                                                                                                                                                         |
| ------------------------------- | -------------- | ------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villageSubwayLines`            | int, 0 or more | `0`     | How many underground railway lines a city digs. 0 digs none and rolls nothing, so the city is laid exactly as it would be without them                                                                                                                                                                               |
| `villageSubwayDepth`            | int, 6 or more | `24`    | How far under the surface the bed sits. The line is graded from the ground above it, so it follows the land at that depth rather than running level                                                                                                                                                                  |
| `villageSubwaySpacing`          | int, 1 or more | `64`    | How far apart a city's subway lines are kept from one another                                                                                                                                                                                                                                                        |
| `villageSubwayDirection`        | text           | `any`   | Which way subway lines run: ew for east to west, ns for north to south, or any to roll per city                                                                                                                                                                                                                      |
| `villageSubwayWidth`            | int, 3 or more | `3`     | How wide the bed is, before shoulders                                                                                                                                                                                                                                                                                |
| `villageSubwayBlock`            | block          | empty   | The track block. Empty lays vanilla rail                                                                                                                                                                                                                                                                             |
| `villageSubwayTrackSeat`        | string         | `auto`  | Whether the track sits on the bed, in it, or `auto` to let the block decide                                                                                                                                                                                                                                          |
| `villageSubwayBedBlock`         | block          | empty   | The block the bed is made of. Empty uses gravel                                                                                                                                                                                                                                                                      |
| `villageSubwayTieBlock`         | block          | empty   | The block laid across the bed as sleepers. Empty uses planks                                                                                                                                                                                                                                                         |
| `villageSubwayTieRun`           | int, 1 or more | `2`     | How many blocks apart the sleepers sit                                                                                                                                                                                                                                                                               |
| `villageSubwayTracks`           | int, 0 or more | `0`     | How many parallel tracks the bed carries. 0 takes as many as the width allows                                                                                                                                                                                                                                        |
| `villageSubwayTrackGap`         | int, 2 or more | `2`     | How far apart parallel tracks sit                                                                                                                                                                                                                                                                                    |
| `villageSubwayShoulderBlock`    | block          | empty   | The block either side of the bed. Empty leaves no shoulder                                                                                                                                                                                                                                                           |
| `villageSubwayShoulderWidth`    | int, 0 or more | `1`     | How wide that shoulder is                                                                                                                                                                                                                                                                                            |
| `villageSubwayPowerBlock`       | block          | empty   | The powered track block. Empty uses vanilla powered rail                                                                                                                                                                                                                                                             |
| `villageSubwayPowerBase`        | block          | empty   | The block set under a powered track to drive it. Empty uses a redstone block                                                                                                                                                                                                                                         |
| `villageSubwayPowerRun`         | int, 0 or more | `0`     | How many blocks apart the powered tracks sit. 0 lays none                                                                                                                                                                                                                                                            |
| `villageSubwayTunnelBlock`      | text           | empty   | The block the bore is lined with: the walls either side and the roof over it. Empty digs the bore and its stations unlined                                                                                                                                                                                           |
| `villageSubwayTunnelLightBlock` | block          | empty   | The block set into the tunnel roof as a light. Empty lights none                                                                                                                                                                                                                                                     |
| `villageSubwayTunnelLightRun`   | int, 1 or more | `8`     | How many blocks apart those lights sit, anchored to world coordinates so pieces agree                                                                                                                                                                                                                                |
| `villageSubwayClimb`            | int, 1 or more | `8`     | How many blocks a line runs before it may step one block up or down                                                                                                                                                                                                                                                  |
| `villageSubwayTail`             | int, 0 or more | `48`    | How far past the city's own pieces a line runs before it stops                                                                                                                                                                                                                                                       |
| `villageSubwaySurfaces`         | int, 0 to 100  | `25`    | The chance in a hundred that a subway line climbs to the surface at one end and carries on from there as an ordinary railway, tunnel behind it and open track ahead. The climb takes villageSubwayClimb rows per block, so a deep line spends a long run coming up. 0 keeps every subway buried for its whole length |

**Climbing out.** `villageSubwaySurfaces` is the chance in a hundred that a line, instead of staying buried end to end, climbs to the surface at one end and carries on from there as an ordinary railway: tunnel behind it, open track ahead. The climb obeys `villageSubwayClimb`, one block per that many rows, so a line `villageSubwayDepth` deep spends depth times climb rows on the ramp alone and needs a good stretch beyond it to be worth the name; a line with no room for both simply stays underground. The climb starts no nearer than the far end of the streets the line runs under, so it comes up past the city's streets rather than through them, and a plot standing on the stretch that comes up makes way for it. Stations are claimed once the climb is decided and keep off the ramp. With `villageSubwayTunnelBlock` empty the bore, its stations and its stairs are dug unlined.

#### Subway stations

*villages and cities*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "villageSubwayStationLength": 16,
    "villageSubwayStationRun": 0,
    "villageSubwayPlatformWidth": 3,
    "villageSubwayPlatformBlock": "minecraft:mossy_stone_bricks",
    "villageSubwayRailingBlock": "minecraft:iron_bars",
    "villageSubwayBenchBlock": "minecraft:oak_stairs",
    "villageSubwayBenchEndBlock": "minecraft:oak_log",
    "villageSubwayBenchLength": 5,
    "villageSubwayStation": "mypack:subway_station",
    "villageSubwayStationFoot": 4,
    "villageSubwayStationRepeat": 12
  }
}
```

| Setting                      | Type           | Default                | What it does                                                                                                                                                                                                                                                                                                                                                                                                                        |
| ---------------------------- | -------------- | ---------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villageSubwayStationLength` | int, 0 or more | `0`                    | How many blocks long a station chamber is, centered on the row where the line passes nearest the well. 0 builds no stations at all                                                                                                                                                                                                                                                                                                  |
| `villageSubwayStationRun`    | int, 0 or more | `0`                    | How many blocks apart further stations sit along a line, past the one nearest the city's first well. 0 builds only the one at the well                                                                                                                                                                                                                                                                                              |
| `villageSubwayPlatformWidth` | int, 0 or more | `3`                    | How far the chamber is opened out either side of the bed to make a platform                                                                                                                                                                                                                                                                                                                                                         |
| `villageSubwayPlatformBlock` | block          | empty                  | The block the platform is floored with. Empty floors it with the tunnel lining                                                                                                                                                                                                                                                                                                                                                      |
| `villageSubwayRailingBlock`  | block          | `minecraft:iron_bars`  | The block railed around the head of a station's stairs where they open on the street, so nobody walks into the well. Empty leaves the head unrailed                                                                                                                                                                                                                                                                                 |
| `villageSubwayBenchBlock`    | block          | `minecraft:oak_stairs` | The seat of the benches set on a station's platform and beside its stair head. A stairs block is turned to face away from the line and reads as a bench; any block works. Empty leaves the benches out                                                                                                                                                                                                                              |
| `villageSubwayBenchEndBlock` | block          | `minecraft:oak_log`    | The arms at each end of a station bench. Empty leaves the seat bare at both ends                                                                                                                                                                                                                                                                                                                                                    |
| `villageSubwayBenchLength`   | int, 0 to 32   | `5`                    | How long a station bench is, arms included. `0` leaves the benches out                                                                                                                                                                                                                                                                                                                                                              |
| `villageSubwayStation`       | text           | empty                  | A structure from a pack's structures folder used as the station: its shaft, its stairs and its way in from the street. Build one by hand in a world, save it with a structure block and copy the file into the pack: its solid cells are laid and its air cells are carved, so the shape is the build and not a description of it. Empty builds no stations at all, and a name that cannot be loaded logs one error and builds none |
| `villageSubwayStationFoot`   | int, 0 to 64   | `4`                    | How many layers at the foot of a station build are laid once, before the part that repeats. The floor and the doorway out to the platform live here                                                                                                                                                                                                                                                                                 |
| `villageSubwayStationRepeat` | int, 0 to 64   | `12`                   | How many layers of a station build repeat, so one build serves any depth: the shaft grows by whole copies of this band and the corridor absorbs what is left over. It must be a whole turn of the stairs or the flights will not join. `0` never grows the build                                                                                                                                                                    |

**Stations.** A subway line gets stations only when `villageSubwayStation` names a build that loads: with it empty there is no chamber, no stairs and no way in, and a name that cannot be loaded logs one error and builds none. With a build named, a line gets a station at the row of the city's first well once `villageSubwayStationLength` and `villageSubwayPlatformWidth` are set, and further ones every `villageSubwayStationRun` blocks along it. Each slides up to 48 blocks either way to find a spot for its build beside a street that runs along the line for the whole length of that spot, off every street, well and plaza, and at least the station's length and seven more from a station already claimed; a plot standing on that spot makes way, and a station with no such spot is left out. A line that keeps no station opens no chamber, so it never carries one with no way into it. The chamber is held level along its length: the bed opened out `villageSubwayPlatformWidth` either side, floored with `villageSubwayPlatformBlock`, walled and roofed in the tunnel lining, lit from the tunnel's own `villageSubwayTunnelLightBlock` and `villageSubwayTunnelLightRun`, and walled across the bore at both ends. From the platform a corridor runs to the station build, which climbs to the street beside the road, never under it; the build comes up at the grade of the nearest street within eight blocks, the grade that street keeps on the ground rather than any deck or ramp raised over it, or at the height of the ground where there is no street, and is left out when the city is built where that is less than three blocks over the platform, where the build cannot make the climb even grown, or where its corridor to the platform would run past 32 blocks; the log says which. The ground between that street and the build is brought to the same height, filled in where it falls away and cleared overhead, so the station is walked into from the road. A bench of `villageSubwayBenchBlock` with `villageSubwayBenchEndBlock` arms, `villageSubwayBenchLength` long, stands on the platform.

**Building the station by hand.** `villageSubwayStation` names a structure file used as the station, which is how a pack ships a shape somebody built rather than one described in settings. Build it in a world, save it with a structure block (a size that covers the whole station, its air included, with Include entities on), copy the file from the world's `generated/<namespace>/structures/` folder into the pack's `<namespace>/structures/` folder and place it with the pack. Use air, not structure void, where the station is open: its blocks are laid as built, sponge cells become the tunnel lining, its air cells are carved out, and anything standing in it, a minecart or an armor stand, comes with it. It is seated from the corner of the station's spot. One build serves any depth because the middle of it repeats: `villageSubwayStationFoot` layers are laid once at the bottom, carrying the floor and the doorway to the platform, then whole copies of the next `villageSubwayStationRepeat` layers stack up until the build reaches the street. That band must be a whole turn of the stairs or the flights will not meet where two copies join. A corridor two blocks high runs from the doorway down to the platform, turning back along the chamber where the drop is too long to go straight; the ground over the build's head is cleared eight blocks up, a railing of `villageSubwayRailingBlock` rings the opening at street level and a bench stands beside it. A build that cannot be loaded builds no station anywhere and logs one error; a station its build cannot bring up to the street is left out when the city is planned, with no chamber, and logs why. The build carries its own opening onto the street.

#### Railway links

*villages and cities*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "villageRailLines": 1,
    "villageRailLinks": true,
    "villageRailLinkLeast": 128,
    "villageRailLinkMost": 1024,
    "villageRailLinkBridgeMost": 96,
    "villageRailLinkTunnelMost": 192,
    "villageRailLinkStation": "both",
    "villageRailLinkStationLength": 16,
    "villageRailLinkPlatformWidth": 3,
    "villageRailLinkPlatformBlock": "minecraft:stone_bricks"
  }
}
```

| Setting                        | Type           | Default | What it does                                                                                                                                                                                                  |
| ------------------------------ | -------------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villageRailLinks`             | true/false     | `false` | `true`: links neighboring cities whose first lines face each other across a seam. Needs `villageRailLines`, or `villageSubwayLines` on a pack with no surface lines. `false`: no links are made across a seam |
| `villageRailLinkLeast`         | int, 0 or more | `128`   | The shortest link laid, spur plus trunk plus spur, in blocks                                                                                                                                                  |
| `villageRailLinkMost`          | int, 0 or more | `1024`  | The longest link laid, spur plus trunk plus spur, in blocks                                                                                                                                                   |
| `villageRailLinkBridgeMost`    | int, 0 or more | `96`    | The longest bridge a link may need. A link over wider water or a deeper drop is not laid                                                                                                                      |
| `villageRailLinkTunnelMost`    | int, 0 or more | `192`   | The longest tunnel a link may need where `villageRailTunnelBlock` bores tunnels. A link that would bore further is not laid                                                                                   |
| `villageRailLinkStation`       | text           | `both`  | The station on each spur just before the trunk: `both` lays a platform either side of the line, `one` a single platform on the left of a train arriving at the trunk, `none` builds none                      |
| `villageRailLinkStationLength` | int, 0 or more | `16`    | How many rows long the station platforms are. `0` builds no stations                                                                                                                                          |
| `villageRailLinkPlatformWidth` | int, 0 or more | `3`     | How many blocks wide each platform is                                                                                                                                                                         |
| `villageRailLinkPlatformBlock` | block          | empty   | The block the platforms are built of. Empty uses stone bricks                                                                                                                                                 |

**What a link is.** Railway links join neighboring cities into one network. Cities are founded one to a cell of the city grid (`villageCitySpacing`), and a link runs along the seam between two cells: each city's first line carries on past its tail as a spur, straight out to the seam, and meets a trunk laid along the seam at right angles. The trunk runs from one spur to the other and never past either. It needs `villageRailLines`, or `villageSubwayLines` on a pack with no surface lines, and it is `false` by default.

**Which cities link.** Two cities link only when they stand in neighboring cells, their first lines run on the axis that crosses the seam between them, and the whole link, measured from well to well along the track, is between `villageRailLinkLeast` and `villageRailLinkMost` blocks. Every part of the decision is worked out from the seed and the two city sites, so it comes out the same whichever city or chunk is made first. A link that cannot be built whole is not laid at all, never half built: one that would need a longer bridge or tunnel than the settings allow, reach past the world border, run into a woodland mansion, stand two cities closer than `structureSeparation` allows, or bring a join too close to a corner of the cells. A trunk is only laid toward a city that was actually founded: when a cap such as `structureMost` stops the neighbor, or it grows too small to keep, neither half of the trunk nor the spur past the city's own tail is built. Pinned cities link the same way, one per cell; a cell holding two pins links neither. Other cities keep clear of a link's spur and trunk as they grow, the way they keep clear of each other.

**Grade.** Spurs and trunks are railway lines and are graded, bridged, tunneled and crossed exactly like a city line, with the `villageRailClimb` and the trestle and tunnel settings above. Where a spur meets the trunk both lie level, and so does the station beside it.

**The junction.** A spur joins only the trunk's near track. That track is broken where the spur's middle meets it, the spur's left track curves left into it and its right track curves right, and the far track runs straight through. With two tracks, the trunk along the top and the spur coming up from below:

```
xxxxxxx
ooooooo
xxxxxxx
oooxooo
xxoxoxx
 xoxox
```

`x` is railbed and `o` is track. Where the two spurs would arrive within a few blocks of each other, the second city's first line moves over to line up with the first, and the two meet in a crossroad instead: each spur merges only into its own near track exactly as above, both trunk tracks are broken at the spur center, and no rail crosses another:

```
 xoxox
xxoxoxx
oooxooo
xxxxxxx
oooxooo
xxoxoxx
 xoxox
```

A single-track trunk has no second track to give the other spur, so a link whose spurs would meet head on over a single track is not laid. With a single track the spur's track curves into the trunk track toward the left, and the trunk track beyond that curve ends against it. The curves are set with their shapes fixed, so vanilla rail turns where the junction is drawn and nowhere else.

**Stations.** The last rows of a spur before the junction are a station: platforms of `villageRailLinkPlatformBlock` level with the rail, railed along the outer edge with `villageSubwayRailingBlock`, with a bench of `villageSubwayBenchBlock` halfway along each platform.

**Subways.** On a pack with subway lines only, the link carries a city's first subway line. The line climbs out of the ground toward the trunk, with the ramp `villageSubwayDepth` times `villageSubwayClimb` rows long, and reaches the station and the junction at the surface; a city of this kind links on one side only, the one with the shorter link, and the trunk is a surface railway built from the `villageRail` settings. Where a spur has no room for that ramp and its station, the trunk goes down to the subway instead: the whole link, spurs and trunk, stays underground at `villageSubwayDepth`, is built from the `villageSubway` settings, and meets in the same junction with no station.

#### Village decoration

*villages and cities*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "villageDecor": ["mypack:street_flowers=2", "mypack:street_tree=1", "empty=3"],
    "villageDecorSpacing": 3
  }
}
```

| Setting               | Type         | Default | What it does                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| --------------------- | ------------ | ------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villageDecor`        | list         | empty   | Decoration scattered along city streets, as name=weight pairs naming worldgen from a pack, mypack:street_flowers=2. The name empty is the share of spots left bare, and an entry not written name=weight is left out. Every villageDecorSpacing blocks of verge on each side of a street, three by default, rolls the list, on the ground there however high it stands, but not in a tunnel, under a plot, on a plaza or within two blocks of a door. Empty scatters nothing |
| `villageDecorSpacing` | int, 1 to 16 | `3`     | The step between decoration spots along each side of a street, in blocks. Clamped to 1 through 16. A template wider than the spacing can crowd its neighbor                                                                                                                                                                                                                                                                                                                  |

### Structures

*what each group does*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "structureSpacing": ["temples=24", "monuments=40", "mineshafts=200"],
    "structureSeparation": ["monuments=12"],
    "structureMost": ["villages=100"],
    "structureSpawners": ["dungeons=minecraft:zombie,minecraft:husk"],
    "structureMinDistanceFromSpawn": ["strongholds=1000"],
    "structureBiomes": ["temples=minecraft:desert,SANDY"],
    "structureBiomesAreBlacklist": ["temples=false"],
    "structureSpawns": ["temples=minecraft:witch:1:1:1", "monuments="],
    "structureAt": ["villages=1000,-500"],
    "structureAdaptation": ["villages=beard_thin", "mansions=bury", "monuments=none"],
    "terrainAdaptation": true,
    "villagePieces": ["mypack:smithy", "minecraft:village/plains/houses/plains_small_house_1"],
    "villagePiecesAreBlacklist": true,
    "villageBlocks": ["minecraft:cobblestone=mypack:ruby_brick", "minecraft:cobblestone=minecraft:mossy_cobblestone,20", "minecraft:oak_planks=minecraft:sandstone,100,under=minecraft:sand"]
  }
}
```

`control.structures` decides this group. Vanilla structures switched off, their spacing, separation, spawn distance, biomes, spawns, pins and terrain adaptation.

| Setting                         | Type                                          | Default                                                                   | What it does                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| ------------------------------- | --------------------------------------------- | ------------------------------------------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `structureSpacing`              | list                                          | empty                                                                     | How far apart vanilla structures are seeded, in chunks, as structure=chunks entries: the 1.12.2 names temples, monuments, mansions, mineshafts, strongholds, netherbridges, endcities and villages, or any structure set id such as pillager_outposts. For mineshafts the number is one chunk in that many; for strongholds it is the ring distance. Nether fortresses keep their own grid, which netherbridges spacing does not reach                                                                                                                                                                                                                                                                                     |
| `structureSeparation`           | list                                          | empty                                                                     | The closest two of a structure may be, in chunks, as structure=chunks entries; for strongholds it is the ring spread. Temples, mineshafts and netherbridges keep their own separation, which this does not reach. For monuments, a separation as large as the spacing is brought down to one less than the spacing, and the log says so                                                                                                                                                                                                                                                                                                                                                                                    |
| `structureMost`                 | list                                          | empty                                                                     | The most villages a dimension may hold, as villages=count (for example villages=100); other structures are not capped: once that many have been founded no chunk founds another, chunks pinned with structureAt aside. 0 or an absent entry sets no ceiling                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `structureSpawners`             | list of `structure=entity`                    | empty                                                                     | What the mob spawner inside a vanilla structure spawns, comma separated for a random pick per spawner. The four that place one are dungeons, mineshafts, nether fortresses and strongholds                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `structureMinDistanceFromSpawn` | list                                          | empty                                                                     | How far from the world spawn a structure starts, in blocks, as structure=blocks entries. Measured from the world's spawn point; while a new world is still choosing one, from the pack's worldSpawn when one is set, else from the world origin                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `structureBiomes`               | list                                          | empty                                                                     | Where a structure may generate, as structure=biome,biome entries naming biome ids, the names the game shows such as Birch Forest, bare vanilla names such as desert, or biome types such as SANDY                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `structureBiomesAreBlacklist`   | list of `structure=true` or `structure=false` | empty                                                                     | The direction of each structure's biome list                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `structureSpawns`               | list                                          | empty                                                                     | The mobs a structure spawns whatever the biome says, as structure=namespace:entity:weight:least:most entries, comma separated. The list replaces the structure's own list of mobs whole, whatever kind each mob is; an empty list after the = spawns nothing                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `structureAt`                   | list of `structure=x,z`                       | empty                                                                     | Pins a structure to an exact spot. See [Structures at exact places](07-generating-the-world.md#structures-at-exact-places)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `structureAdaptation`           | list                                          | mansions `beard_thin`; every other structure keeps its vanilla adaptation | How the terrain adapts to a structure, as structure=mode entries with the modes none, bury, beard_thin, beard_box and encapsulate                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `terrainAdaptation`             | boolean                                       | `false`                                                                   | `true`: lay RDPL's own city streets, seated into the terrain instead of standing on stilts over every dip, and read the villagePath and villageRail options with them. Changes the terrain, so a world made with it `true` differs from one made without. Cities are seeded as villageCitySpacing sets out, and at 0 none are. `false`: RDPL does not lay its own city streets                                                                                                                                                                                                                                                                                                                                             |
| `villagePieces`                 | list                                          | empty                                                                     | Village plots named here, one per line, by the full id of a villages file such as mypack:smithy, by its bare name, or by the name of the structure a template plot builds. While villagePiecesAreBlacklist is `true`, a structure named here is also left empty wherever the game loads it, the game's own village houses included, such as minecraft:village/plains/houses/plains_small_house_1                                                                                                                                                                                                                                                                                                                           |
| `villagePiecesAreBlacklist`     | boolean                                       | `true`                                                                    | `true`: the plots in villagePieces are blocked. `false`: only those plots are built                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `villageBlocks`                 | list                                          | empty                                                                     | Blocks village plots are built from, as original=replacement pairs, minecraft:cobblestone=mypack:ruby_brick. Either side may carry a state in brackets, which the original must then match exactly. A pair may add a chance out of 100, minecraft:cobblestone=minecraft:mossy_cobblestone,20, weighed from the world seed where the block is laid, at=block to rule only where that block stands, and under=block only over it. Pairs without a chance or a condition apply first, so a conditional pair can weather their result. It rules farms and the game's own village houses a city builds; streets, wells, lamps and the structures of your template plots are never ruled. Empty leaves every block as it is laid |

### Spawning

*what each group does*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "surfaceDayMonsterRate": 0.0,
    "surfaceNightMonsterRate": 1.0,
    "undergroundDayMonsterRate": 1.0,
    "undergroundNightMonsterRate": 1.0,
    "monsterCap": 40,
    "creatureCap": 10,
    "ambientCap": 15,
    "waterCreatureCap": 5,
    "monsterSpawnLight": 0,
    "skyAnimals": true,
    "threatItems": ["minecraft:diamond_sword=5,1", "minecraft:diamond=1,16,batch"],
    "threatLevels": [10, 25, 50],
    "threatMost": -1,
    "threatSpawnRate": 2.0,
    "threatNotice": 16.0,
    "threatSays": ["1=Something out there has taken notice of you.", "0=The world loses interest in you."]
  }
}
```

`control.spawning` decides this group. Mob spawn caps, hostile spawn rates and the light cap.

| Setting                       | Type                   | Default | What it does                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| ----------------------------- | ---------------------- | ------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `surfaceDayMonsterRate`       | number, 0.0 to 4.0     | `1.0`   | Multiplier on hostile spawning on the surface by day, `1.0` being vanilla, so daylight surface spawning can be turned off without touching the caves                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `surfaceNightMonsterRate`     | number, 0.0 to 4.0     | `1.0`   | The same for the surface at night                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `undergroundDayMonsterRate`   | number, 0.0 to 4.0     | `1.0`   | The same underground by day                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `undergroundNightMonsterRate` | number, 0.0 to 4.0     | `1.0`   | The same underground at night                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `monsterCap`                  | int, -1 to 1000        | `-1`    | How many hostiles may be loaded at once. Vanilla is 70, and `-1` leaves it alone                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `creatureCap`                 | int, -1 to 1000        | `-1`    | The same for passive animals. Vanilla is 10                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `ambientCap`                  | int, -1 to 1000        | `-1`    | The same for bats and the like. Vanilla is 15                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `waterCreatureCap`            | int, -1 to 1000        | `-1`    | The same for squid. Vanilla is 5                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `monsterSpawnLight`           | int, -1 to 15          | `-1`    | The brightest block light a hostile mob may still spawn in, on top of the vanilla checks. -1 keeps the vanilla rule alone. Spawners are not affected                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `skyAnimals`                  | boolean                | `true`  | `true`: mobs other than monsters spawn naturally on the sky land above the vanilla terrain, the sky islands above all. `false`: keeps animals, bats and every other mob that is not a monster on the ground below. Spawners are not affected                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `threatItems`                 | list                   | empty   | Items that raise a player's threat level, as item=level,count entries with an optional ,each or ,batch at the end, e.g. minecraft:diamond_sword=5,1 or minecraft:diamond=1,16,batch. Each, the default, adds the level for every one held, counting no more than count of them; batch adds the level once for every count held. A count above the item's stack size is cut to the stack size. Every loaded entity holding items is a carrier: a player's main inventory, armor and off hand, a dropped stack, anything with an item inventory such as a chest mule or a chest minecart, and the held items and armor of other mobs. Empty turns the threat level off |
| `threatLevels`                | list                   | empty   | The scores that enter each band, rising, so `10, 25, 50` makes three bands. Empty turns the threat level off                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `threatMost`                  | int, -1 to 100000      | `-1`    | Caps the score. `-1` leaves it uncapped                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `threatSpawnRate`             | number, 0.0 to 8.0     | `1.0`   | Scales hostile spawning within 128 blocks of a carrier in the top band, on top of the other rates, with lower bands taking a proportional share                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `threatNotice`                | number, 0.0 to 64.0    | `0.0`   | How many blocks farther hostile mobs, vanilla ones included, see a carrier in the top band, again shared out over the lower bands                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `threatSays`                  | list of `band=message` | empty   | The lines shown in yellow when a player's own band changes, band `0` being the line for dropping back below the first band                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |

### Bedrock

*what each group does*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "flatBedrock": true,
    "flatBedrockDimensions": ["minecraft:overworld", "minecraft:the_nether"],
    "flatBedrockDimensionsAreBlacklist": false,
    "bedrockLayers": 1,
    "flatBedrockBiomes": ["minecraft:plains"],
    "flatBedrockBiomesAreBlacklist": true,
    "flatBedrockRoof": true,
    "flatBedrockFiller": "minecraft:cobblestone",
    "flatBedrockFillers": ["minecraft:the_nether=minecraft:netherrack", "minecraft:the_end=minecraft:end_stone"],
    "flatBedrockBiomeTypes": ["minecraft:is_ocean"],
    "flatBedrockRetrogen": true,
    "flatBedrockRetrogenKey": "0001"
  }
}
```

`control.bedrock` decides this group. Flat bedrock and its dimension and biome lists.

| Setting                             | Type                      | Default                                                                                  | What it does                                                                                                                                                                                                                           |
| ----------------------------------- | ------------------------- | ---------------------------------------------------------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `flatBedrock`                       | boolean                   | `false`                                                                                  | `true`: replaces the jagged bedrock at the bottom of the world with flat layers. New chunks only, unless `flatBedrockRetrogen` is `true`. `false`: the bedrock is left jagged                                                          |
| `flatBedrockDimensions`             | list                      | `["minecraft:overworld"]`                                                                | The dimensions to flatten in, by id. Empty means every one. A dimension another mod defines in a dimension file works by id too; one made in code logs a warning and is left alone                                                     |
| `flatBedrockDimensionsAreBlacklist` | boolean                   | `false`                                                                                  | `true`: flattening skips the dimensions listed. `false`: it applies only to them                                                                                                                                                       |
| `bedrockLayers`                     | int, 1 to 5               | `1`                                                                                      | How many layers of bedrock are left                                                                                                                                                                                                    |
| `flatBedrockBiomes`                 | list of biome names       | empty                                                                                    | The biomes to flatten in, by friendly or registry name, or a pattern or combined entry (see Biome list entries in the reference). Empty means every biome                                                                              |
| `flatBedrockBiomesAreBlacklist`     | boolean                   | `false`                                                                                  | `true`: flattening skips the biomes listed. `false`: it applies only to them                                                                                                                                                           |
| `flatBedrockRoof`                   | boolean                   | `false`                                                                                  | `true`: flattens the bedrock ceiling too, where a dimension has one, such as the Nether roof. `false`: the ceiling is left as it is                                                                                                    |
| `flatBedrockFiller`                 | block                     | empty                                                                                    | What replaces the bedrock that is taken away. Empty picks per dimension: stone, netherrack, end stone                                                                                                                                  |
| `flatBedrockFillers`                | list of `dimension=block` | `["minecraft:the_nether=minecraft:netherrack", "minecraft:the_end=minecraft:end_stone"]` | A filler per dimension, which overrides `flatBedrockFiller` for the dimensions named                                                                                                                                                   |
| `flatBedrockBiomeTypes`             | list                      | empty                                                                                    | Biome types to flatten bedrock in, alongside flatBedrockBiomes, by biome tag such as minecraft:is_ocean or by 1.12.2 type name such as OCEAN. flatBedrockBiomesAreBlacklist covers them too                                            |
| `flatBedrockRetrogen`               | boolean                   | `false`                                                                                  | `true`: flattens the bedrock in chunks that already exist too. Each chunk is done once and remembers it, and it cannot be undone: the original pattern is not recorded anywhere. `false`: chunks that already exist keep their bedrock |
| `flatBedrockRetrogenKey`            | text                      | `0000`                                                                                   | Change it to make every chunk eligible for bedrock flattening again                                                                                                                                                                    |

### Slow ticking far away

*what each group does*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "slowDistantEntities": true,
    "slowedKinds": ["items", "experience", "projectiles"],
    "slowDistance": 192,
    "slowRate": 4,
    "neverSlowed": ["minecraft:armor_stand"],
    "slowRecheck": 20
  }
}
```

`control.entities` decides this group. The slower pace of entities far from every player.

| Setting               | Type            | Default                   | What it does                                                                                                                                                                                                                                                                                                                                                                  |
| --------------------- | --------------- | ------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `slowDistantEntities` | boolean         | `true`                    | `true`: tick entities far from every player less often. Nothing is ever left unticked, only ticked at a slower pace. `false`: every entity ticks at full pace                                                                                                                                                                                                                 |
| `slowedKinds`         | list            | `["items", "experience"]` | Which kinds are given fewer ticks: items, experience, projectiles, the last being arrows, tridents, thrown snowballs, eggs, potions, bottles o' enchanting and ender pearls, and llama spit. Anything that thinks for itself is always slowed instead, without being named here: it chooses what to do next less often, and still moves every tick. Machines are never slowed |
| `slowDistance`        | int, 64 to 4096 | `192`                     | How far from the nearest player, in blocks, before a chunk is slowed. The game stops telling a player about most entities beyond 64, so nothing below that                                                                                                                                                                                                                    |
| `slowRate`            | int, 1 to 20    | `4`                       | One tick in this many is given to a slowed chunk. 1 is no slowing at all, 20 is once a second                                                                                                                                                                                                                                                                                 |
| `neverSlowed`         | list            | empty                     | Entities left alone however far away they are, as namespace:name                                                                                                                                                                                                                                                                                                              |
| `slowRecheck`         | int, 1 to 100   | `20`                      | How often, in ticks, the distance to the nearest player is worked out again. Every player counts for themselves, so someone alone far away still has their own quiet space around them                                                                                                                                                                                        |

### Land, holds and what the mod says

*what each group does*

`control.chunks` decides this group. The spawn chunk radius, pregeneration, retrogen and the reset, the welcome lines, the says card and the game's toasts.

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "retrogen": false,
    "adoptExistingChunks": false,
    "saysCard": true,
    "saysIcon": "minecraft:compass",
    "saysColor": "1E2630",
    "saysImage": "rubyworld:textures/gui/card.png",
    "saysBackground": true,
    "saysFont": "rubyworld:runes",
    "toasts": true,
    "hiddenToasts": ["periodic_notification"],
    "pregenOnNewWorld": 63,
    "pregenToBorder": false,
    "pregenAllDimensions": false,
    "pregenResume": true,
    "pregenChunksInFlight": 32,
    "pregenBackup": false,
    "resetClearsEntities": true,
    "resetClearsScores": true,
    "resetClearsInventory": false,
    "resetClearsExperience": false,
    "spawnChunkRadius": 128,
    "spawnChunkRadii": ["minecraft:overworld=64"],
    "welcomeSays": ["Welcome to Ruby World!", "minecraft:the_nether=Welcome to the Nether!"],
    "pregenDimensions": ["minecraft:overworld", "minecraft:the_nether"],
    "pregenDimensionsWhenEntered": ["minecraft:the_end"],
    "pregenRunningSays": "Building your world, %d%% done",
    "pregenFinishedSays": "Your world is ready",
    "pregenStoppedSays": "World building stopped",
    "pregenSpectatingSays": "Spectating until the world is ready",
    "pregenLogo": "center",
    "pregenBackupSays": "Pack requested world backup",
    "resetSays": "Pack requested map reset",
    "resetSendsTo": "spawn",
    "resetRuns": "rubyworld:rebuild_arena"
  }
}
```

`config/resourcedatapackloader-common.toml`

```toml
[worldgen]
retrogen = false
adoptExistingChunks = false

[chunks]
saysCard = true
saysIcon = "minecraft:compass"
saysColor = "1E2630"
saysImage = "rubyworld:textures/gui/card.png"
saysBackground = true
saysFont = "rubyworld:runes"
toasts = true
hiddenToasts = ["periodic_notification"]
pregenOnNewWorld = 63
pregenToBorder = false
pregenAllDimensions = false
pregenResume = true
pregenChunksInFlight = 32
pregenBackup = false
resetClearsEntities = true
resetClearsScores = true
resetClearsInventory = false
resetClearsExperience = false
spawnChunkRadius = 128
spawnChunkRadii = ["minecraft:overworld=64"]
welcomeSays = ["Welcome to Ruby World!", "minecraft:the_nether=Welcome to the Nether!"]
pregenBorderLimit = 8192
pregenDimensions = ["minecraft:overworld", "minecraft:the_nether"]
pregenDimensionsWhenEntered = ["minecraft:the_end"]
pregenRunningSays = "Building your world, %d%% done"
pregenFinishedSays = "Your world is ready"
pregenStoppedSays = "World building stopped"
pregenSpectatingSays = "Spectating until the world is ready"
pregenLogo = "center"
pregenBackupSays = "Pack requested world backup"
resetSays = "Pack requested map reset"
resetSendsTo = "spawn"
resetRuns = "rubyworld:rebuild_arena"
```

| Setting                       | Type              | Default                                  | What it does                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| ----------------------------- | ----------------- | ---------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `retrogen`                    | boolean           | `false`                                  | `true`: catch existing chunks up on worldgen entries with \"retrogen\": true. `false`: chunks that already exist are left alone. Chunks are marked as they generate either way, so setting this to `true` later only touches chunks older than the pack                                                                                                                                                                                                                                                                           |
| `adoptExistingChunks`         | boolean           | `false`                                  | `true`: treat chunks that already exist as if this pack generated them, marking them instead of leaving them for retrogen. Set this to `true` when replacing a mod that already generated the same ore, so retrogen never doubles it. Worldgen entries added later still retrogen into them. `false`: chunks that already exist are left for retrogen                                                                                                                                                                             |
| `saysCard`                    | boolean           | `false`                                  | `true`: show the lines this mod says, the welcome, the land-making note a player joining mid-run gets and the end of the run (the running progress stays on the action bar), and the threat lines, as a card in the lower right corner instead of in chat. The card slides in, stays eight seconds and fades, and shows over an open screen too. `false`: the lines are shown in chat                                                                                                                                             |
| `saysIcon`                    | text              | empty                                    | An item drawn on the card, e.g. minecraft:compass. Empty draws none                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `saysColor`                   | text              | empty                                    | The card's background color as hex, e.g. 1E2630. Empty uses a dark slate                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `saysImage`                   | text              | empty                                    | A PNG from the pack's client assets stretched over the card as its background, e.g. rubyworld:textures/gui/card.png, drawn over the color. Empty draws none                                                                                                                                                                                                                                                                                                                                                                       |
| `saysBackground`              | boolean           | `true`                                   | `true`: draw the card's panel, border and color stripe, and the dark backdrop behind the welcome and the hold notes. `false`: leaves only the text, which keeps its shadow, and saysImage if one is set                                                                                                                                                                                                                                                                                                                           |
| `saysFont`                    | text              | empty                                    | A font for the card's text, named as namespace:name, e.g. rubyworld:runes for the pack's assets/rubyworld/font/runes.json. Empty uses the RDPL font                                                                                                                                                                                                                                                                                                                                                                               |
| `toasts`                      | boolean           | `false`                                  | `true`: show the game's toasts, the pop-ups in the upper right corner for advancements, unlocked recipes, tutorial hints and system notices, other mods' toasts included. `false`: shows none. Takes effect on the next world or server joined. A world template can list the kinds to show instead                                                                                                                                                                                                                               |
| `hiddenToasts`                | list              | `["unsecure_server_warning"]`            | Toasts that never show, even when `toasts` shows their kind. A system toast is named by its lowercased id and any other toast by its full class name, modded ones included. The server's list reaches each player as they join, and `unsecure_server_warning` appears before it arrives, so each player's own list decides that one. Takes effect on the next world or server joined. A world template sets the same list as `hiddenToasts`                                                                                       |
| `pregenOnNewWorld`            | int, 0 to 8192    | `0`                                      | How far around the spawn, in chunks, a world has its land made before anybody plays it. The game makes 12 chunks around the spawn on its own, so 12 is the floor and 0 means that floor rather than nothing: the ground the game was going to make anyway is adopted and lit in one organized pass instead of trickling in. Raise it to reach further than the game does                                                                                                                                                          |
| `pregenToBorder`              | boolean           | `false`                                  | `true`: a new world has its land made out to its world border instead of a set number of chunks, centered on the border rather than the spawn. A world whose border was never moved in has no border to reach and is passed over. `false`: the land is made a set number of chunks around the spawn                                                                                                                                                                                                                               |
| `pregenAllDimensions`         | boolean           | `false`                                  | `true`: make the land of every dimension the server holds, modded ones included, the overworld first and the rest in id order, instead of only those in pregenDimensions. Ones named in pregenDimensionsWhenEntered are still left for their first visitor. `false`: only the dimensions in pregenDimensions are made                                                                                                                                                                                                             |
| `pregenResume`                | boolean           | `false`                                  | `true`: a run that was stopped or cut short picks up where it left off next time the world is loaded, rather than starting again. `false`: it starts again                                                                                                                                                                                                                                                                                                                                                                        |
| `pregenChunksInFlight`        | int, 1 to 512     | `32`                                     | How many chunks a land-making run asks the game for at once. More keeps the generation threads busier and the server less responsive to whoever is held watching                                                                                                                                                                                                                                                                                                                                                                  |
| `pregenBackup`                | boolean           | `false`                                  | `true`: copy the world to a pristine backup once pregeneration finishes, while the players are still held. The copy is what a reset would restore, and a copy whose packs no longer match is thrown away and kept afresh. `false`: no backup is copied                                                                                                                                                                                                                                                                            |
| `resetClearsEntities`         | boolean           | `true`                                   | `true`: remove every entity that is not a player when the map resets. `false`: entities are left in place                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `resetClearsScores`           | boolean           | `true`                                   | `true`: set every objective the pack keeps back to nothing when the map resets, so a new match starts from zero. Teams themselves are kept. `false`: scores are left as they are                                                                                                                                                                                                                                                                                                                                                  |
| `resetClearsInventory`        | boolean           | `false`                                  | `true`: empty every player's inventory, armor and off hand included, when the map is reset. `false`: inventories are kept                                                                                                                                                                                                                                                                                                                                                                                                         |
| `resetClearsExperience`       | boolean           | `false`                                  | `true`: set every player's experience back to level zero when the map is reset. `false`: experience is kept                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `spawnChunkRadius`            | int, 0 to 1024    | `128`                                    | How far from the spawn point, in blocks, chunks are held loaded whether or not a player is there, rounded to whole chunks as (blocks + 8) / 16 each way, so 128 holds 8 chunks each way. As a world starts, the overworld prepares a square 4 chunks wider each way before the server is ready, 25 by 25 chunks at 128. 0 prepares and holds none, so the spawn area unloads like anywhere else. RDPL holds the chunks with its own tickets, so on 1.21.1 the spawnChunkRadius game rule does nothing while this key is in effect |
| `spawnChunkRadii`             | list              | empty                                    | A radius for the overworld written as dimension=blocks, as in minecraft:overworld=64, which overrides spawnChunkRadius. Only the overworld has spawn chunks, so an entry for any other dimension changes nothing                                                                                                                                                                                                                                                                                                                  |
| `welcomeSays`                 | list              | `[WELCOME]`                              | Welcome lines, shown in green on every login and after pregeneration. A bare entry is the line for everywhere; a dimension=message entry overrides it for that dimension and also greets every arrival there, e.g. minecraft:the_nether=Welcome to the Nether!. An empty message after the = mutes that dimension; an empty list shows nothing. Left at this default it speaks each player's language                                                                                                                             |
| `pregenBorderLimit`           | int, 1 to 1875000 | `8192`                                   | The furthest a border may reach, in chunks either way, before making land out to it is refused. This is here to stop a mistake running for weeks, not to be turned up, and a pack cannot set it. A square of 8192 holds 268 million chunks **Config only.**                                                                                                                                                                                                                                                                       |
| `pregenDimensions`            | list              | `["minecraft:overworld"]`                | Which dimensions a new world has its land made in, by id, in the order given, one after another                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `pregenDimensionsWhenEntered` | list              | empty                                    | Dimensions whose land is made not up front but the first time anybody sets foot in them, to the same reach, holding everybody the same way until it is done. One named here and in pregenDimensions is simply made up front                                                                                                                                                                                                                                                                                                       |
| `pregenRunningSays`           | text              | `World pregeneration running, %d%% done` | The progress message players see while the world generates, where %d is the percentage and a second %s the dimension. Empty tells them nothing. Left at this default it speaks each player's language                                                                                                                                                                                                                                                                                                                             |
| `pregenFinishedSays`          | text              | `World pregeneration finished`           | The message players see when generation finishes. Empty tells them nothing. Left at this default it speaks each player's language                                                                                                                                                                                                                                                                                                                                                                                                 |
| `pregenStoppedSays`           | text              | `World pregeneration stopped`            | The message players see when generation is stopped early. Empty tells them nothing. Left at this default it speaks each player's language                                                                                                                                                                                                                                                                                                                                                                                         |
| `pregenSpectatingSays`        | text              | `Spectating until the world is ready`    | The mid-screen message players see while held in spectator during world generation. Empty shows nothing. Left at this default it speaks each player's language                                                                                                                                                                                                                                                                                                                                                                    |
| `pregenLogo`                  | text              | `center`                                 | Where the logo stands when pregeneration finishes: left, center or right, above the mid-screen text. It is always shown; an unknown word is read as center                                                                                                                                                                                                                                                                                                                                                                        |
| `pregenBackupSays`            | text              | `Pack requested world backup`            | The mid-screen message players see while that backup is copied. Empty shows nothing                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `resetSays`                   | text              | `Pack requested map reset`               | The mid-screen line players are shown while /rdpl reset puts the map back. Empty resets quietly                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `resetSendsTo`                | text              | `spawn`                                  | Where players are put by a reset: spawn, a position as x,y,z, or dimension:x,y,z to send them into another world                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `resetRuns`                   | text              | empty                                    | A function run after a reset has cleared the map, named namespace:path. Empty runs nothing                                                                                                                                                                                                                                                                                                                                                                                                                                        |

### Void world

*what each group does*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "voidWorld": true,
    "voidWorldDimensions": ["minecraft:overworld"],
    "voidWorldDimensionsAreBlacklist": false,
    "voidPlatformBlock": "minecraft:stone",
    "voidPlatformHeight": 64,
    "voidPlatformSize": 5
  }
}
```

`control.voidWorld` decides this group. Void world generation and its platform.

| Setting                           | Type               | Default                   | What it does                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| --------------------------------- | ------------------ | ------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `voidWorld`                       | boolean            | `false`                   | `true`: generate the listed dimensions as empty space with a platform at the spawn point and nothing living, through the generated preset for the vanilla three and through a pack's own dimension files; any other dimension listed is emptied as its land is made. The choice is kept with the world when it is made, so setting it to `true` or `false` later leaves an existing world as it was. `false`: the listed dimensions are generated as normal |
| `voidWorldDimensions`             | list               | `["minecraft:overworld"]` | Which dimensions are made void, by id. Empty means none, or every dimension when `voidWorldDimensionsAreBlacklist` is `true`. A dimension another mod defines in a dimension file works by id too, through a generated override of that file; one made in code logs a warning and is left alone                                                                                                                                                             |
| `voidWorldDimensionsAreBlacklist` | boolean            | `false`                   | `true`: the dimensions listed are the ones left alone. `false`: only the dimensions listed are affected                                                                                                                                                                                                                                                                                                                                                     |
| `voidPlatformBlock`               | block              | `minecraft:stone`         | What the platform is made of                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `voidPlatformHeight`              | int, -2032 to 2031 | `64`                      | The y the void world platform sits at                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `voidPlatformSize`                | int, 1 or more     | `9`                       | How wide the platform is, rounded down to an odd number so it sits centered on spawn                                                                                                                                                                                                                                                                                                                                                                        |
| `voidWorld`                       | text               | `default`                 | Void world generation and its platform [default\|global\|off]                                                                                                                                                                                                                                                                                                                                                                                               |

### The dragon

*what each group does*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "dragonFight": true
  }
}
```

| Setting       | Type    | Default | What it does                                                                                                                                                                                                                 |
| ------------- | ------- | ------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `dragonFight` | boolean | `true`  | `true`: the whole thing happens at all: the dragon, its bar, the crystals, the fountain it stands on, and the respawn a player would start with end crystals. `false`: none of it happens. Belongs to the `structures` group |

`dragonFight` belongs to the `structures` group and decides whether the whole thing happens at all: the dragon, its bar, the crystals, the fountain it stands on, and the respawn a player would start with end crystals. An emptied end leaves it out unless a pack asks for it, and an ordinary end has it unless a pack says otherwise, so `dragonFight` is worth setting either way round.

[Contents](../../HOWTO.md#english) · [← Previous](08-game-modes.md) · [Next →](09-control-2.md)
