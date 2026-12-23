[目录](../../HOWTO.md#简体中文) · [← 上一页](08-game-modes.md) · [下一页 →](09-control-2.md)

# 控制

## 脚本

资源包的 JSON 通过 `scriptFile`（资源包中的 `.js` 文件）或 `script`（直接写在 JSON 中的内联 JavaScript）指定脚本，脚本才会运行。没有任何 JSON 指定的 `.js` 文件永远不会运行。

脚本使用 ES6 级别的 JavaScript。RDPL 用模组内置的 Rhino 引擎以解释模式运行它们。

下面几节先以一个可用的脚本做演示，再给出参考内容：事件、`rdpl` 对象、脚本接收到的值、可用的 JavaScript 语法，以及错误的去向。

### 开启脚本

资源包中只要有一个 `scripts/events/*.json` 文件且条目有效，其脚本就会在资源包加载时运行，`/rdplserver reload` 会再次加载它们。

没有任何配置选项能关闭事件脚本、物品脚本或 `rdpl`，日志也从不会记录脚本因功能关闭而被跳过。

注册表脚本是唯一的例外。它们在游戏加载期间运行，因此需要 `content` 分组的 `load` 开启（默认开启）、`vanillaClients` 关闭（默认关闭）。两者任一改变，注册表脚本都不会运行，也不会有任何提示。在 `load` 开启、`vanillaClients` 关闭的情况下，如果没有任何模组提供某个注册表，该条目会被记为 `no mod provides the registry '<name>', ignoring it`。

因此，已安装却什么都不做的脚本永远不会被关闭。应检查资源包的 JSON 和日志（见[错误去哪里](#错误去哪里)）。

### 你的第一个脚本

这个资源包会放一个装有金锭的箱子供使用。玩家破坏箱子时，动作栏会显示箱子里有多少个金锭。资源包是 `rdploader/` 中的一个 zip，结构如下：

```
ShrineScripts.zip
  pack.mcmeta
  data/shrine/scripts/events/break_chest.json
  data/shrine/scripts/chest_broken.js
```

`pack.mcmeta` 是常规写法：

```json
{
  "pack": {
    "pack_format": 15,
    "description": "My first script"
  }
}
```

`data/shrine/scripts/events/break_chest.json` 指定事件、把它过滤为箱子，并指向脚本文件：

```json
{
  "event": "block_break",
  "filter": { "block": "minecraft:chest" },
  "scriptFile": "scripts/chest_broken.js"
}
```

`data/shrine/scripts/chest_broken.js`：

```js
var x = pos.getX();
var y = pos.getY();
var z = pos.getZ();
var gold = rdpl.world.scanAt(x, y, z, "minecraft:gold_ingot");
var handler = rdpl.world.capability(x, y, z, "items");
rdpl.actionbar("Chest held " + gold + " gold ingots, item handler: " + (handler !== null));
```

脚本能拿到 `pos`（被破坏方块的位置）和 `rdpl`，因为 `block_break` 会把它们交给脚本，见事件类型表。`rdpl.world.scanAt` 统计该位置容器中的金锭数量，`rdpl.actionbar` 向破坏方块的玩家显示文本。

试用方法：

1. 将 zip 放入 `rdploader/`，然后启动世界；或在已运行的世界中执行 `/rdplserver reload`。
2. 放置一个箱子，在里面放几个金锭，然后破坏它。
3. 动作栏会显示 `Chest held 3 gold ingots, item handler: true`，其中的数字即你放入的数量。

如果没有任何反应，打开游戏目录下的 `logs/rdpl.log`。其中会记录键名拼写错误、未知事件，或 `scriptFile` 不以 `scripts/` 开头、不以 `.js` 结尾的条目，并附上文件名，该条目会被跳过。脚本运行失败时，日志记为 `Script shrine:scripts/chest_broken.js failed: ...`，并附上行号。

### 更多示例

以下示例除最后两个外，都在 RDPLExampleScripts 资源包的 `data/shrine/` 下。

内联 `script` 把短脚本保存在 JSON 中，不需要 `.js` 文件。脚本的最终值决定结果：如果最终值为文本 `'cancel'`，则取消该事件。下面的条目在玩家手持木棍时拒绝对羊的攻击，并让木棍进入两秒冷却：

```json
{
  "event": "entity_hurt",
  "filter": { "entity": "minecraft:sheep", "item": "minecraft:stick" },
  "script": "rdpl.cooldown('minecraft:stick', 40); rdpl.actionbar('Sheep are sacred at the shrine'); 'cancel';"
}
```

每次运行都以全新的变量开始，因此需要记住内容的脚本要用 `rdpl.data()` 保存。`scripts/login.js` 由 `player_login` 条目运行，统计玩家的登录次数：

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

`rdpl.memory()` 是脚本在两次运行之间保存数据的另一处，也是所有脚本共享数据的唯一位置。它返回整个服务器共用的一个映射，每个脚本都用 `get(key)`、`set(key, value)`、`has(key)`、`remove(key)` 和 `keys()` 来读写它。与 `rdpl.data()` 不同，它按原样保存任何值，包括函数，因此一个脚本可以存放一个辅助函数，另一个脚本再调用它。它从不写入存档：`/rdplserver reload` 和服务器停止都会清空它，所以脚本发现某个键不存在时，应当重新设置它。

```js
if (!rdpl.memory().has("greet")) { rdpl.memory().set("greet", function (name) { return "Welcome, " + name; }); }
rdpl.actionbar(rdpl.memory().get("greet")(player.getName().getString()));
```

只想在玩家加入时给他们物品的资源包无需事件条目。`starting_items/` 中的文件会在玩家登录时发放其中的物品：

```json
{
  "items": [
    { "item": "minecraft:bread", "count": 4 }
  ],
  "once": true
}
```

| 键                 | 类型   | 默认值  | 含义                                                                                                                                                                                                                                                                                  |
| ------------------ | ------ | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `replaceInventory` | 布尔值 | `false` | `true`：在发放物品之前清空玩家的物品栏                                                                                                                                                                                                                                                |
| `items`            | 列表   | 无      | 要发放的物品堆。每个条目有一个 `item`（如 `minecraft:bread`，可附带其他数据，写法同其他处）、一个 `count`（1 或更大，默认 1），以及可选的 `slot`：0 到 40 之间的数字，或 `head`、`chest`、`legs`、`feet` 或 `offhand`。槽位已被占用时退回到普通发放，值无效则记录错误并使用第一个空槽 |
| `once`             | 布尔值 | `true`  | `true`：每位玩家在文件出现后的第一次登录时获得物品，之后永不再次获得。`false`：每次登录都会发放                                                                                                                                                                                       |

领取记录按资源包和文件名保存在每位玩家名下，因此之后添加的文件会把物品发给已经加入过的玩家。放不进背包的物品会掉落在玩家脚下。没有物品或物品未知的条目会连同文件名和该条目一起记入日志，并被跳过。

`rdpl.schedule` 可以让函数稍后再运行。`scripts/altar_placed.js` 在玩家于主世界放置金块时运行，会使用世界数据、玩家数据和队伍数据，生成一只羊，并在五秒后再显示一条动作栏消息：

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

`loot_drop` 脚本通过 `drops` 改变生物的掉落物。下面这个例子从僵尸的掉落物中去掉腐肉，并加入一个绿宝石：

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

`loot_roll` 脚本作用于任何战利品表的抽取结果，而不只是生物的掉落物。下面这个例子让资源包的箱子战利品表 `data/shrine/loot_tables/chests/vault.json` 每抽取一次都额外加入一个绿宝石，脚本为 `data/shrine/scripts/vault_roll.js`：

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

循环从后往前计数，这样移除一组堆叠时，不会打乱仍待检查的那些堆叠的位置。

注册表脚本会在游戏加载时添加一个物品。它的条目位于 `scripts/registries/` 而不是 `scripts/events/`：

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

名称必须位于资源包自己的命名空间中，这里是 `shrine`。该物品仍需要模型、材质和语言条目，游戏中才能正常显示。

### 哪些 JavaScript 可以用

引擎为 Rhino，设为 ES6 语言级别，以解释模式运行。以下写法可用：

- `var`、`let` 和 `const`，其中 `let` 与 `const` 的作用域限于其所在的代码块
- 箭头函数、默认参数，以及展开与剩余参数 `...`
- 模板字符串，例如 `` `Visit ${visits}` ``
- 数组与对象的解构，可用于声明和参数中
- `for...of`、使用 `function*` 的生成器，以及 `Symbol`
- `Map`、`Set`、`WeakMap` 和 `WeakSet`
- `JSON.parse` 和 `JSON.stringify`，以及 `Math`（包括 `**` 运算符）
- `??`、`??=` 和 `?.`
- 字符串方法如 `includes`、`startsWith`、`repeat` 和 `at`，数组方法如 `includes`、`at` 和 `flatMap`，以及 `Object.assign` 和 `Object.fromEntries`

以下写法不可用：

- `class`。它是解析器会拒绝的保留字，使用它的脚本无法编译。请改用函数和对象。
- `async` 和 `await`，以及 `import` 和 `export`。
- 所有脚本中的 `Packages`。请改用 `java(className)`（见[脚本可以触及的内容](#脚本可以触及的内容)）。
- 浏览器和 Node 中的名称，如 `console`、`setTimeout` 和 `require`。它们在脚本中并不存在，等待时请改用 `rdpl.schedule`，不要用 `setTimeout`。

每次运行都以一组全新的变量开始：一次运行中设置的 `var` 在下一次运行中就没有了。需要保留的内容应放在 `rdpl.data()` 中。

一次运行约 50 毫秒后停止（见[限制](#限制)），调用栈深于 200 层则失败。

### 脚本获得的值

每个事件都会把自己的值交给脚本（见事件类型表）。这些值是游戏自己的对象，因此脚本调用的是游戏的 Mojang 方法名，例如 `pos.getX()` 和 `player.getScoreboardName()`。RDPL 会把这些名称映射到游戏混淆后的成员上。

下表列出了常用方法，但任何有 Mojang 名称的方法都可用。例外是以游戏类型作为参数的方法，例如 `DamageSource`。事件脚本无法调用它，因为脚本无法构造这种对象。

```js
var below = pos.below();
var id = String(state.getBlock());
if (id === "Block{minecraft:gold_block}" && player.isCreative()) { rdpl.actionbar("Creative break at " + below.getY()); }
```

`pos`（方块位置）：

| 成员                                     | 给出的内容             |
| ---------------------------------------- | ---------------------- |
| `getX()`, `getY()`, `getZ()`             | 坐标，为数字           |
| `above()`, `below()`                     | 上方或下方一格的位置   |
| `north()`, `south()`, `east()`, `west()` | 相邻一格的位置         |
| `offset(x, y, z)`                        | 按该偏移量移动后的位置 |

`state`（方块状态）：

| 成员                            | 给出的内容                                                         |
| ------------------------------- | ------------------------------------------------------------------ |
| `getBlock()`                    | 方块                                                               |
| `String(state.getBlock())`      | 方块的 id，形式为 `Block{...}`，例如 `Block{minecraft:gold_block}` |
| `getBlock().getDescriptionId()` | 方块的翻译键，例如 `block.minecraft.gold_block`                    |
| `isAir()`                       | 为空气方块时为 true                                                |

`entity` 与 `player`（玩家是带有更多成员的实体）：

| 成员                                            | 给出的内容                                            |
| ----------------------------------------------- | ----------------------------------------------------- |
| `getName()`                                     | 名称，为文本组件；对其调用 `getString()` 可得到纯文本 |
| `getScoreboardName()`                           | 玩家名称的纯文本形式，即计分板使用的名称              |
| `getId()`, `getUUID()`                          | 数字 id，以及 UUID（对其调用 `toString()`）           |
| `blockPosition()`                               | 其所在的方块位置                                      |
| `getX()`, `getY()`, `getZ()`                    | 精确位置，为数字                                      |
| `isRemoved()`                                   | 已被移除时为 true                                     |
| `isOnFire()`, `isShiftKeyDown()`, `isInWater()` | 其状态                                                |
| `getHealth()`, `getMaxHealth()`                 | 生物或玩家的生命值                                    |
| `setHealth(value)`                              | 设置生物的生命值                                      |
| `getMainHandItem()`                             | 主手中的物品堆叠                                      |
| `level()`                                       | 其所在的世界                                          |
| `getDisplayName()`                              | 聊天中显示的名称，为文本组件                          |
| `getFoodData().getFoodLevel()`（玩家）          | 玩家的饱食度                                          |
| `isCreative()`（玩家）                          | 创造模式时为 true                                     |
| `giveExperienceLevels(n)`（玩家）               | 给予等级                                              |
| `getTags()`                                     | 实体上的标签，包括 `addStage` 为玩家设置的标签        |

物品堆叠，例如 `player.getMainHandItem()` 或 `drops.stack(0)`，有以下方法：

- `getCount()` 返回堆叠中的物品数量。
- `isEmpty()` 在堆叠中没有物品时返回 true。
- `getItem().getDescriptionId()` 返回物品的翻译键，例如 `item.minecraft.rotten_flesh`。
- `getHoverName()` 以文本组件形式返回堆叠的名称。

普通值：

| 名称         | 事件中                              | 含义                                                                                                                                                                                    |
| ------------ | ----------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `attacker`   | `entity_hurt`、`loot_drop`          | 造成伤害的实体；摔落、火焰等伤害时为空。使用前需先检查                                                                                                                                  |
| `damageType` | `entity_hurt`、`loot_drop`          | 文本，伤害类型的消息 id，例如 `player`、`mob`、`fall`、`lava` 或 `drown`                                                                                                                |
| `amount`     | `entity_hurt`                       | 伤害值，为数字                                                                                                                                                                          |
| `from`, `to` | `dimension_change`、`entity_travel` | 维度名称，例如 `minecraft:overworld` 和 `minecraft:the_nether`                                                                                                                          |
| `tick`       | `server_tick`、`entity_tick`        | 世界时间；对 `server_tick` 而言为主世界的时间                                                                                                                                           |
| `event`      | `mod_event`                         | 名为 `class` 的事件类的事件对象；其可读方法可用                                                                                                                                         |
| `drops`      | `loot_drop`、`loot_roll`            | 掉落物列表，见事件类型表之后的说明                                                                                                                                                      |
| `dimension`  | `entity_tick`                       | 实体所在的维度 ID，如 `minecraft:overworld`                                                                                                                                             |
| `shooter`    | `projectile_hit`                    | 射出弹射物的实体，没有则为 `null`                                                                                                                                                       |
| `target`     | `projectile_hit`                    | 弹射物击中的实体，若击中方块则为 `null`                                                                                                                                                 |
| `hit`        | `projectile_hit`                    | `"entity"` 或 `"block"`，即弹射物击中的是什么                                                                                                                                           |
| `table`      | `loot_roll`                         | 被抽取的战利品表的 id，如 `minecraft:chests/simple_dungeon`                                                                                                                             |
| `targetType` | `loot_roll`                         | 该表用于什么，取自其路径的开头，见下文                                                                                                                                                  |
| `hurt`       | `entity_hurt`                       | 伤害对象。`hurt.getAmount()` 为伤害值，`hurt.setAmount(value)` 用一个零或更大的数替换它。两者都是护甲减免前的伤害，因此护甲和附魔仍会减少实体最终承受的伤害；设为零则取消本次攻击的伤害 |
| `swept`      | `map_reset`                         | 重置时移除的实体数量                                                                                                                                                                    |
| `board`      | `board_move`、`board_end`           | 棋盘名称，即 `game board start` 设置的名称                                                                                                                                              |
| `game`       | `board_move`、`board_end`           | 游戏文件名，如 `chess`                                                                                                                                                                  |
| `side`       | `board_move`                        | 走子一方的名称                                                                                                                                                                          |
| `piece`      | `board_move`                        | 被移动棋子的名称                                                                                                                                                                        |
| `winner`     | `board_end`                         | 获胜一方的名称，或 `draw`                                                                                                                                                               |
| `reason`     | `board_end`                         | 游戏结束的方式，如 `checkmate`、`resign` 或 `time`                                                                                                                                      |
| `card`       | `card_show`                         | 卡牌规则的键                                                                                                                                                                            |
| `facing`     | `block_interact`、物品脚本          | 以文本表示的面：`down`、`up`、`north`、`south`、`west` 或 `east`                                                                                                                        |

`rdpl.level` 是服务端世界。`rdpl.level.getBlockState(pos)` 返回方块状态，`rdpl.level.getGameTime()` 返回游戏时间。

### 错误去哪里

每条脚本消息都会写入游戏目录下的 `logs/rdpl.log`。脚本失败不会使游戏崩溃，也不会使其他脚本停止。日志中的名称为：文件为 `<namespace>:<path>`，例如 `shrine:scripts/chest_broken.js`；内联脚本为 `<entry file id>#<number>`。

| 情况                          | 日志行                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| ----------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| 指定了文件但文件缺失          | `Script <name> not found`                                                                                                                                                                                                                                                                                                                                                                                                                           |
| 编译错误（拼写错误、`class`） | `Script <name> did not compile: <message>`，该脚本在下次重新加载前被跳过                                                                                                                                                                                                                                                                                                                                                                            |
| 运行时错误                    | `Script <name> failed: <message>`，随后是带行号的脚本调用栈                                                                                                                                                                                                                                                                                                                                                                                         |
| 超过时间限制                  | `Script <name> took longer than 50 ms, stopped`，默认 50 毫秒，除非 `timeLimitMs` 另有设置                                                                                                                                                                                                                                                                                                                                                          |
| 被关闭                        | `Script <name> (<side> side) is turned off until the next reload after <n> failures in a row; entry <id>; last error: <text>`，脚本连续三次失败或超时后写入。一次正常运行会重新开始计数。`<side>` 为 `server` 或 `client`。在服务器端，`disableOnError` 设置决定哪些类别会这样处理：留空则为除 `block_place`、`block_break`、`entity_hurt`、`entity_spawn`、`entity_despawn` 和 `player_login` 之外的所有类别。客户端脚本始终如此，且仅记录到日志中 |
| 缺少 Java 类                  | `Script <name> failed: The class <name> was not found`，当 `java(className)` 指定的类不存在时                                                                                                                                                                                                                                                                                                                                                       |
| 该侧无法使用该类              | `Script <name> failed: The class <name> cannot be used on this side, it needs <class>, which is not here`，当该类指定的另一个类在专用服务器上不存在时，例如仅客户端代码                                                                                                                                                                                                                                                                             |
| 不是接口                      | `Script <name> failed: rdpl.implement: <interface> is not an interface`，当 `rdpl.implement` 指定的类不是接口时                                                                                                                                                                                                                                                                                                                                     |
| 缺少接口                      | `Script <name> failed: rdpl.implement: the interface <interface> was not found`，当 `rdpl.implement` 指定的类不存在时                                                                                                                                                                                                                                                                                                                               |
| 已实现的方法没有函数          | `Script <name>: the implemented method <interface>.<method> has no function in the table, so it returns <zero value>`，当调用到表中缺少的方法，且该接口没有默认实现时                                                                                                                                                                                                                                                                               |
| 已实现的方法不在服务器线程上  | `Script <name>: the implemented method <interface>.<method> was called off the server thread, so it did not run`，调用返回零值                                                                                                                                                                                                                                                                                                                      |
| 已实现的方法返回了错误的类型  | `Script <name>: the implemented method <interface>.<method> returned a value that is not a <type>: <message>`，调用返回零值                                                                                                                                                                                                                                                                                                                         |
| 计划函数失败                  | `Script scheduled function took longer than 50 ms, stopped`，或 `Script scheduled function failed: <message>`                                                                                                                                                                                                                                                                                                                                       |
| `when` 脚本失败或超时         | 配方规则记为 `Entry <id> is held back: its when script <name> failed`，卡片、区域和事件记为 `The when script <name> failed, so the entry it gates is held back`。该条目被跳过，包中其余部分照常运行                                                                                                                                                                                                                                                 |
| 条目无法加载                  | `<file id>: <reason>, ignoring it`，原因列在事件表和注册表表下                                                                                                                                                                                                                                                                                                                                                                                      |
| 计划函数过多                  | `Script scheduler: too many scheduled script functions, dropped`，仅记录一次；之后 `rdpl.schedule` 会静默丢弃后续函数，直到重新加载                                                                                                                                                                                                                                                                                                                 |
| 单个脚本的计划函数过多        | `Script scheduler: <name> has <N> scheduled functions waiting, dropped one`，每个脚本在队列清空前仅记录一次。`N` 为 `maxScheduledPerScript`，之后的函数会被丢弃且不再记录日志                                                                                                                                                                                                                                                                       |
| 超出游戏刻预算                | `Scripts used the <N> ms budget of this tick, the rest wait for the next tick`，每个游戏刻仅记录一次。`N` 为 `tickBudgetMs`。此后将开始的脚本运行会被跳过，直到下一个游戏刻，到期的计划函数则留在队列中等待                                                                                                                                                                                                                                         |
| 超过 `errorLogLimit`          | `Script <name> has logged <N> errors, its later errors are not logged until the next reload`，每个脚本在超过 `N` 次后的第一个错误处记录一次。`N` 为 `errorLogLimit`                                                                                                                                                                                                                                                                                 |

编译失败的脚本会一直保持失败状态，直到 `/rdplserver reload`；修改文件后重新加载即可。

在脚本中使用 `Packages` 并不会被拒绝。该名称在那里并不存在，所以日志会显示 `Script <name> failed:` 并附带一个引用错误。

### 脚本事件

`data/<namespace>/scripts/events/*.json`

文件名由你决定。RDPL 会读取文件夹中的每个 JSON 文件，多个文件中的条目都会生效。每个文件是一个条目：要监听的事件、一个可选的过滤器，以及事件触发时要运行的脚本。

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

| 键            | 必需                          | 值                                                   | 默认值                                      | 作用                                                                                                                                                                                                                                                                                              |
| ------------- | ----------------------------- | ---------------------------------------------------- | ------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`    | 否                            | 字符串列表                                           | 无                                          | 必须存在的模组 ID、资源包命名空间或 `config:` 选项，与任何定义中的写法相同                                                                                                                                                                                                                        |
| `event`       | 是                            | 事件类型                                             | 无                                          | 要监听的事件，见下表                                                                                                                                                                                                                                                                              |
| `every`       | 否                            | 整数，刻                                             | `1`；`player_tick` 和 `server_tick` 为 `20` | 只在世界时间为其倍数的刻上运行。在脚本运行之前检查。小于 1 的值会记入日志，并跳过该条目                                                                                                                                                                                                           |
| `filter`      | 否                            | 对象                                                 | 全部                                        | 把事件限定为匹配的事件。在脚本运行之前检查，见下方的过滤键                                                                                                                                                                                                                                        |
| `script`      | 否                            | 文本                                                 | 无                                          | 要运行的内联 JavaScript                                                                                                                                                                                                                                                                           |
| `scriptFile`  | 否                            | 路径                                                 | 无                                          | `scripts/` 下同一命名空间中、以 `.js` 结尾的路径                                                                                                                                                                                                                                                  |
| `class`       | 仅 `mod_event`                | 文本                                                 | 无                                          | `mod_event` 条目所监听的事件类的完整名称。见下文                                                                                                                                                                                                                                                  |
| `bus`         | 仅 `mod_event`                | 文本                                                 | `forge`                                     | 类所发布到的事件总线。此版本只接受 `forge`                                                                                                                                                                                                                                                        |
| `subclasses`  | 仅 `mod_event`                | 布尔值                                               | `false`                                     | `true` 时，也会为每个继承 `class` 的事件类运行该条目                                                                                                                                                                                                                                              |
| `hook`        | 仅 `mod_event`                | 对象                                                 | 无                                          | 通过另一个模组的方法监听，而不是 Forge 事件。它代替 `class`，见下文“加载器总线之外的钩子”                                                                                                                                                                                                         |
| `when`        | 否                            | 对象                                                 | 无                                          | 每个其他文件都接受的条件，与对话中的 `when` 相同：`advancement`、`dimension`、带 `objective` 的 `scoreAtLeast`、`team`、`data`、`gate` 等。针对事件的玩家检查；没有玩家的事件永远不会通过 `when`                                                                                                  |
| `runs`        | 否                            | 文本                                                 | 无                                          | 为玩家启动：`mypack:name` 运行函数，`card:<id>` 显示卡牌，`dialog:<id>` 打开对话框，`command:<line>` 运行命令，包括资源包命令。`runsFor` 和 `runsAs` 用于改变启动的对象。没有玩家时，函数会在事件位置运行；除非 `runsFor` 为 `everyone`、`dimension` 或 `claim`，否则卡牌或对话框会在加载时被拒绝 |
| `runsFor`     | 否                            | `player`、`team`、`dimension`、`everyone` 或 `claim` | `player`                                    | `runs` 为谁启动。需要有效的 `runs`；值无效或缺少 `runs` 时跳过该条目。没有玩家的事件若要显示卡牌或对话框，需要 `everyone`、`dimension` 或 `claim`，绝不能是 `team`。没有队伍的玩家按一人队伍计算                                                                                                  |
| `runsAs`      | 否                            | `player` 或 `entity`                                 | `player`                                    | `runs` 以谁的身份启动。需要有效的 `runs`；值无效或缺少 `runs` 时跳过该条目                                                                                                                                                                                                                        |
| `cancel`      | 否                            | 布尔值                                               | `false`                                     | 在可以阻止事件的地方阻止它。每种事件是否支持见下表；对无法阻止的事件，该值会被记入日志并忽略                                                                                                                                                                                                      |
| `deny`        | 否                            | 文本                                                 | 无                                          | `when` 未通过时显示给玩家，以消息栏中的一行显示，或以 `card:<id>` 形式显示为卡牌。每个条目最多每两秒显示一次                                                                                                                                                                                      |
| `denyCancels` | 否                            | 布尔值                                               | `false`                                     | `when` 未通过时取消该事件。需要 `when` 以及可取消的事件                                                                                                                                                                                                                                           |
| `saveHealth`  | 否                            | 大于 `0` 的数字                                      | 无                                          | 在带有 `cancel` 或 `denyCancels` 的 `entity_death` 中，被保住的实体最终剩余的生命值                                                                                                                                                                                                               |
| `priority`    | 仅限带 `class` 的 `mod_event` | `highest`、`high`、`normal`、`low` 或 `lowest`       | `low`                                       | 事件监听所使用的优先级                                                                                                                                                                                                                                                                            |

同时设置了 `script` 和 `scriptFile` 的条目会被跳过，并作为错误记入日志。条目至少需要 `runs`、`cancel` 和脚本之一，否则会被跳过并记入日志。`when` 未通过时，`runs`、`cancel` 和脚本都会被跳过，而带有 `denyCancels` 的条目会取消该事件。`when` 脚本失败、超时或无法编译时视为未通过，条目同样被跳过，日志会注明是哪一个脚本。

`detector_change` 条目，位于 `assets/<namespace>/scripts/events/` 中：

```json
{
  "event": "detector_change",
  "filter": { "detector": "gate_sensor", "dimension": "overworld" },
  "runs": "function mypack:gate_toggled"
}
```

过滤键：

| 键            | 值                                                             | 匹配                                                                                                   |
| ------------- | -------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------ |
| `dimension`   | 维度 ID，或其列表                                              | 事件发生的维度                                                                                         |
| `block`       | 方块 ID，或 `#` 形式                                           | 被放置或破坏的方块                                                                                     |
| `detector`    | 检测器名称，或其列表                                           | 发生变化的方块的 `detector` 名称                                                                       |
| `entity`      | 实体 ID                                                        | 事件所涉及的实体                                                                                       |
| `item`        | 物品 ID，或 `#` 形式                                           | 玩家、攻击者或放置者主手中的物品，见下文                                                               |
| `biomes`      | 生物群系名称，或其列表                                         | 事件位置处的生物群系，写法与卡牌规则中的 `biomes` 相同                                                 |
| `raid`        | 袭击 ID，或其列表                                              | 事件所涉及的袭击，用于 `raid_start`、`raid_wave` 和 `raid_end`。没有命名空间的名称采用包文件的命名空间 |
| `caveRegions` | 洞穴区域键，或其列表                                           | 事件位置处的洞穴区域。没有命名空间的键采用包文件的命名空间                                             |
| `rank`        | 等级键，或其列表                                               | 事件所涉及的实体所带的等级，见下文。没有命名空间的键采用包文件的命名空间                               |
| `gate`        | 门名称，或其列表                                               | 事件所涉及的门，用于 `gate_` 系列事件                                                                  |
| `portal`      | 传送门名称，或其列表                                           | 事件所涉及的传送门，用于 `portal_lit` 和 `portal_travel`                                               |
| `portway`     | portway 名称，或其列表                                         | 事件所涉及的 portway，用于 `portway_` 系列事件                                                         |
| `container`   | 容器名称，或其列表                                             | 事件所涉及的包容器，用于 `container_open` 和 `container_close`                                         |
| `game`        | 游戏文件名，或其列表                                           | 事件所涉及的棋盘游戏，用于 `board_move` 和 `board_end`，写法与游戏文件名相同，例如 `chess`             |
| `command`     | 命令名                                                         | 命令名，用于 `command_run`                                                                             |
| `advancement` | 进度 ID                                                        | 进度 ID，用于 `advancement`                                                                            |
| `button`      | `left` 或 `right`                                              | 鼠标按键，用于 `block_click`                                                                           |
| `keybind`     | 键位 ID，如 `mypack:board`                                     | 被按下的键位，用于 `key_press`。见键位文件                                                             |
| `stage`       | 阶段名称，或列表                                               | 发生变化的阶段，用于 `stage_change`                                                                    |
| `change`      | `added` 或 `removed`                                           | 阶段是被添加还是被移除，用于 `stage_change`                                                            |
| `food`        | `true`                                                         | 物品为任意食物。可用于 `item` 能用的任何位置                                                           |
| `kinds`       | `living`、`projectile`、`arrow` 或 `nonliving`，或它们的列表   | 实体的类别，仅用于 `entity_spawn`。未设置时只匹配 `living`，资源包中的生物也计为 `living`              |
| `team`        | 队伍名称或其列表                                               | 事件所涉及的玩家或实体所在的队伍                                                                       |
| `claim`       | 玩家或队伍名称，或其列表                                       | 事件位置处领地的所有者                                                                                 |
| `structure`   | 结构名称或其列表                                               | 事件位置处的结构                                                                                       |
| `season`      | 季节名称或其列表                                               | 当前季节                                                                                               |
| `network`     | 网络名称或其列表                                               | 网络，用于 `portway_refused` 和 `portway_arrive`                                                       |
| `table`       | 战利品表 ID 或其列表                                           | 战利品表，用于 `loot_roll`                                                                             |
| `targetType`  | `chest`、`block`、`entity`、`fishing` 或 `other`，或它们的列表 | 战利品表的类别，用于 `loot_roll`                                                                       |
| `zone`        | 区域名称或其列表                                               | 区域，用于 `zone_denied`                                                                               |
| `lock`        | 锁名称或其列表                                                 | 物品锁，用于 `item_lock_hit`                                                                           |
| `group`       | 回合组名称或其列表                                             | 回合组，用于 `turn_start` 和 `turn_end`                                                                |
| `data`        | 数据键或其列表                                                 | 发生变化的数据，用于 `data_change`                                                                     |

没有方块的事件永远不会匹配 `block` 过滤器。因此，带有 `block` 键的 `entity_hurt`、`entity_spawn`、`entity_despawn` 或 `player_login` 条目永远不会运行。

`item` 过滤器检查以下对象的主手：

- `entity_hurt` 和 `loot_drop`：攻击者的主手，攻击者可以是生物。
- `block_break`、`player_login`、`block_harvest` 和 `weight_tier`：玩家的主手。
- `block_place`：玩家放置方块所用的那只手。放置者不是玩家时，为放置者的主手。
- `item_use`、`item_consume`、`item_craft`、`item_pickup`、`item_toss` 和 `trade`：事件所涉及的物品堆叠，即被使用、合成、拾起、丢弃或在交易中获得的那一组。

每种事件都会获得 `pos`、`entity`、`player` 和 `item`，此外还有下面列出的值，因此脚本无需知道自己为哪种事件运行。`pos` 是事件的位置（`server_tick` 和 `map_reset` 为世界原点）。`entity` 是事件所涉及的实体，否则为 `null`。`player` 是该实体（若它是玩家），否则是事件背后的玩家，例如攻击者或击杀者，或为 `null`。`item` 是 `item` 过滤器所检查的堆叠，没有时为空。下面列出的值是各事件自行添加或命名的。`mod_event` 从其事件获得同样的四个值。

事件类型：

| 事件                 | 触发时机                                                                                                                                                                                 | 脚本获得的值                                                                                                          | `"cancel"` 是否有效    |
| -------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | --------------------------------------------------------------------------------------------------------------------- | ---------------------- |
| `block_place`        | 方块被放置                                                                                                                                                                               | `rdpl`、`pos`、`state`、`entity`（放置者）                                                                            | 是                     |
| `block_break`        | 玩家破坏方块                                                                                                                                                                             | `rdpl`、`pos`、`state`、`player`                                                                                      | 是                     |
| `entity_hurt`        | 任何生物（包括玩家）即将受到伤害；不含对该伤害无敌、已死亡或对火焰伤害具有抗性的生物                                                                                                     | `rdpl`、`entity`、`attacker`、`damageType`、`amount`、`hurt`                                                          | 是                     |
| `entity_spawn`       | 生物第一次进入世界（不含玩家）                                                                                                                                                           | `rdpl`、`entity`                                                                                                      | 是，且该实体不会出现   |
| `entity_despawn`     | 生物消失，或实体变种的计时移除使其消失                                                                                                                                                   | `rdpl`、`entity`                                                                                                      | 是                     |
| `entity_tick`        | 每 `every` 刻（20）一次，对每个已加载的非玩家实体运行。过滤器：`entity`、`dimension`、`biomes`、`caveRegions`                                                                            | `rdpl`、`entity`、`pos`、`tick`、`dimension`                                                                          | 否                     |
| `projectile_hit`     | 箭矢、火球或投掷物击中实体或方块。`entity` 即弹射物，因此 `entity` 过滤器命名的是它，如 `minecraft:arrow`。过滤器：`entity`、`dimension`、`biomes`                                       | `rdpl`、`entity`（弹射物）、`shooter`、`target`、`hit`（`"entity"` 或 `"block"`）、`pos`、`player`（由玩家射出时）    | 是，且撞击即停止       |
| `player_login`       | 玩家加入                                                                                                                                                                                 | `rdpl`、`player`                                                                                                      | 否                     |
| `player_tick`        | 每 `every` 刻一次，对每名玩家，在该刻之后                                                                                                                                                | `rdpl`、`player`、`pos`                                                                                               | 否                     |
| `server_tick`        | 每 `every` 刻一次，整体运行一次，在该刻之后                                                                                                                                              | `rdpl`（主世界）、`tick`（世界时间）                                                                                  | 否                     |
| `dimension_change`   | 玩家已抵达另一个维度                                                                                                                                                                     | `rdpl`、`player`、`from`、`to`（维度名称，例如 `minecraft:the_nether`）                                               | 否                     |
| `loot_drop`          | 生物已死亡，其掉落物即将出现（`"cancel"` 会将其清除）                                                                                                                                    | `rdpl`、`entity`、`attacker`、`damageType`（伤害类型的消息 id）、`drops`                                              | 是                     |
| `loot_roll`          | 战利品表被抽取，其掉落物即将出现，适用于箱子、方块、生物、钓鱼、礼物、交易或挖掘。`"cancel"` 会清空这些掉落物                                                                            | `rdpl`、`pos`、`entity`、`player`、`drops`、`table`、`targetType`                                                     | 是，并清空掉落物       |
| `entity_travel`      | 实体即将前往另一个维度                                                                                                                                                                   | `rdpl`、`entity`、`from`、`to`（维度名称，例如 `minecraft:the_nether`）                                               | 是，实体留在原地       |
| `mod_event`          | 由 `class` 指定的事件在服务器上触发                                                                                                                                                      | `rdpl`、`event`、`player`                                                                                             | 是，当该事件可以取消时 |
| `pregen_done`        | 预生成已完成。被停止的预生成不会触发此事件                                                                                                                                               | `rdpl`                                                                                                                | 否                     |
| `map_reset`          | 地图重置已完成                                                                                                                                                                           | `rdpl`、`swept`                                                                                                       | 否                     |
| `firework_burst`     | 带有 `firework` 的物品所发射的烟花火箭引爆                                                                                                                                               | `rdpl`、`firework`、`pos`                                                                                             | 否                     |
| `bell_ring`          | 包中的钟方块即将响起，来源可以是点击、弹射物或红石（`"cancel"` 会使其停止响起）                                                                                                          | `rdpl`、`pos`、`state`、`player`（无玩家敲响时为空）                                                                  | 有效，钟保持静音       |
| `portal_lit`         | 维度传送门框架被点燃，可由点火器或流体点燃                                                                                                                                               | `rdpl`、`pos`（第一个传送门方块）、`player`（流体点燃时为空）、`portal`                                               | 否                     |
| `portal_travel`      | 玩家穿过维度传送门方块                                                                                                                                                                   | `rdpl`、`pos`、`player`、`portal`                                                                                     | 否                     |
| `gate_unlock`        | 闸门为玩家开启，与 `gate_open` 同时发生                                                                                                                                                  | `rdpl`、`player`、`gate`                                                                                              | 否                     |
| `gate_refused`       | 闸门拒绝玩家通过                                                                                                                                                                         | `rdpl`、`player`、`gate`                                                                                              | 否                     |
| `portway_activate`   | 玩家右键点击 portway 以将其激活                                                                                                                                                          | `rdpl`、`pos`、`player`、`portway`、`network`                                                                         | 否                     |
| `portway_travel`     | portway 行程已通过所有检查，即将进行                                                                                                                                                     | `rdpl`、`player`、`from`（离开的 portway，物品时为空）、`to`（目标）、`portway`（目标）、`network`                    | 有效，该次行程被拒绝   |
| `board_move`         | 棋盘游戏中已走出一步，由玩家或电脑走出                                                                                                                                                   | `rdpl`、`pos`、`player`（走子一方在线的第一位持有者，电脑走子时为空）、`board`、`game`、`side`、`from`、`to`、`piece` | 否                     |
| `board_end`          | 棋局结束，原因可以是结果、认输、双方同意或计时结束。用 `game board end` 结束棋局不会触发它                                                                                               | `rdpl`, `pos`, `board`, `game`, `winner`（一方的名称，或 `draw`）, `reason`                                           | 否                     |
| `container_open`     | 玩家打开一个包中的容器方块                                                                                                                                                               | `rdpl`、`pos`、`player`、`container`                                                                                  | 是                     |
| `gate_open`          | 门为玩家打开                                                                                                                                                                             | `rdpl`, `player`, `gate`                                                                                              | 否                     |
| `card_show`          | 卡牌规则已向玩家展示其卡牌                                                                                                                                                               | `rdpl`, `player`, `card`                                                                                              | 否                     |
| `hearts_change`      | 心数奖励或损失已发放给玩家                                                                                                                                                               | `rdpl`, `player`, `reward`（条目的 `id`）, `loss`                                                                     | 否                     |
| `player_downed`      | 玩家倒地而不是死亡，见倒地                                                                                                                                                               | `rdpl`, `player`, `by`（造成这一击的实体，或为空）                                                                    | 否                     |
| `player_revived`     | 倒地的玩家被队友复活                                                                                                                                                                     | `rdpl`, `player`, `by`（复活者）                                                                                      | 否                     |
| `exposure_level`     | 玩家在某种危害中的等级上升或下降                                                                                                                                                         | `rdpl`, `player`, `hazard`, `from`, `to`                                                                              | 否                     |
| `order_done`         | 工单已完成，每个获得奖励的玩家各触发一次                                                                                                                                                 | `rdpl`, `player`, `sign`（工单的 `sign` 词）                                                                          | 否                     |
| `round_start`        | 一局开始，在队伍就位之后                                                                                                                                                                 | `rdpl`                                                                                                                | 否                     |
| `round_end`          | 一局结束，无论是由时间、分数、获胜者还是重置造成                                                                                                                                         | `rdpl`, `objective`（结束的目标）, `winner`（获胜队伍或玩家的显示名称，没有则为空）                                   | 否                     |
| `team_join`          | 玩家通过命令、卡牌、选择或抽取加入队伍                                                                                                                                                   | `rdpl`, `player`, `team`（队伍名称）, `teamName`（其显示名称）                                                        | 否                     |
| `team_leave`         | 玩家离开队伍，包括转入另一队伍                                                                                                                                                           | `rdpl`, `player`, `team`（队伍名称）, `teamName`（其显示名称）                                                        | 否                     |
| `intro_done`         | 玩家已看完世界介绍                                                                                                                                                                       | `rdpl`, `player`                                                                                                      | 否                     |
| `player_logout`      | 玩家离开                                                                                                                                                                                 | `rdpl`, `player`                                                                                                      | 否                     |
| `player_respawn`     | 玩家已重生                                                                                                                                                                               | `rdpl`, `player`                                                                                                      | 否                     |
| `player_death`       | 玩家正在死亡                                                                                                                                                                             | `rdpl`, `entity`, `attacker`, `damageType`                                                                            | 否                     |
| `entity_death`       | 除玩家以外的活体实体正在死亡                                                                                                                                                             | `rdpl`、`entity`、`attacker`、`damageType`                                                                            | 是                     |
| `entity_phase`       | 实体变种进入另一个生命阶段或回到基础，见阶段。不会为玩家触发                                                                                                                             | `rdpl`, `entity`, `from`, `to`（阶段编号，`0` 为基础）                                                                | 否                     |
| `block_interact`     | 玩家右键点击方块                                                                                                                                                                         | `rdpl`, `pos`, `state`, `player`, `facing`, `hand`                                                                    | 是                     |
| `item_use`           | 玩家手持物品在空中或方块上右键。点击方块时，可能先为方块触发一次，再为物品触发一次                                                                                                       | `rdpl`, `pos`（点击空中时为 null）, `player`, `item`, `hand`，点击方块时还有 `state`                                  | 是                     |
| `block_click`        | 玩家左键或右键点击方块（`"cancel"` 会阻止它）                                                                                                                                            | `rdpl`、`pos`、`state`、`player`、`hand`、`button`                                                                    | 是                     |
| `entity_interact`    | 玩家右键点击实体（`"cancel"` 会阻止它）                                                                                                                                                  | `rdpl`、`entity`、`player`、`hand`                                                                                    | 是                     |
| `chat`               | 玩家发送聊天消息。脚本返回文本 `"cancel"` 时取消该消息；返回其他文本则替换该消息                                                                                                         | `rdpl`、`player`、`message`                                                                                           | 是                     |
| `command_run`        | 命令即将运行（`"cancel"` 会阻止它）                                                                                                                                                      | `rdpl`、`command`、`args`、`sender`、`player`（由玩家发送时）                                                         | 是                     |
| `explosion`          | 爆炸即将破坏方块。`"cancel"` 会保留方块；实体仍会受到伤害                                                                                                                                | `rdpl`、`pos`、`blocks`、`entity`                                                                                     | 是                     |
| `advancement`        | 玩家获得一个进度                                                                                                                                                                         | `rdpl`、`player`、`id`                                                                                                | 否                     |
| `container_close`    | 玩家关闭一个包中的容器方块                                                                                                                                                               | `rdpl`、`pos`、`player`、`container`                                                                                  | 否                     |
| `inventory_change`   | 玩家背包的某个格子发生变化。箱子等窗口打开时，变化会在其关闭时报告                                                                                                                       | `rdpl`、`player`、`slot`、`item`                                                                                      | 否                     |
| `server_started`     | 服务器已启动                                                                                                                                                                             | `rdpl`（主世界）                                                                                                      | 否                     |
| `server_stopping`    | 服务器即将停止                                                                                                                                                                           | `rdpl`（主世界）                                                                                                      | 否                     |
| `level_tick`         | 每 `every` 刻（20）一次，在每个维度中                                                                                                                                                    | `rdpl`、`tick`、`dimension`                                                                                           | 否                     |
| `detector_change`    | 带有 `detector` 键的包方块，其红石能量开启或关闭时触发。过滤键：`detector`、`dimension`、`block`、`biomes`、`caveRegions`                                                                | `rdpl`、`pos`、`state`、`detector`、`powered`                                                                         | 否                     |
| `block_random_tick`  | 方块获得一次随机刻                                                                                                                                                                       | `rdpl`、`pos`、`state`                                                                                                | 否                     |
| `block_fall_start`   | 方块开始下落                                                                                                                                                                             | `rdpl`、`pos`、`state`、`entity`                                                                                      | 否                     |
| `block_fall_end`     | 下落的方块落地，并在其落点放置。方块在下落中破碎时不会触发                                                                                                                               | `rdpl`、`pos`、`state`、`entity`                                                                                      | 否                     |
| `block_pick`         | 创造模式玩家用中键拾取方块                                                                                                                                                               | `rdpl`、`pos`、`state`、`item`、`player`                                                                              | 否                     |
| `item_consume`       | 玩家用完一个物品，如进食或饮用                                                                                                                                                           | `rdpl`、`player`、`item`、`phase`（`"start"` 或 `"finish"`）                                                          | 是，在 `start` 时      |
| `item_craft`         | 玩家从合成格或熔炉中取出合成或冶炼的物品                                                                                                                                                 | `rdpl`, `player`, `item`, `source`（`"craft"` 或 `"smelt"`）                                                          | 否                     |
| `item_pickup`        | 玩家拾取掉落的物品                                                                                                                                                                       | `rdpl`、`player`、`item`、`phase`（`"before"` 或 `"after"`）                                                          | 是，在 `before` 时     |
| `item_toss`          | 玩家丢弃一个物品                                                                                                                                                                         | `rdpl`、`player`、`item`                                                                                              | 是                     |
| `block_harvest`      | 玩家通过右键收获成熟的作物，见右键收获                                                                                                                                                   | `rdpl`, `pos`, `state`（收获前的作物）, `player`, `fortune`, `replant`                                                | 否                     |
| `trade`              | 玩家完成一次村民交易                                                                                                                                                                     | `rdpl`, `entity`（村民）, `player`, `item`（玩家得到的物品）, `bought`、`boughtSecond`、`sold`（交易的物品堆叠）      | 否                     |
| `weight_tier`        | 玩家携带的重量进入物品重量规则的另一档，或离开所有档位                                                                                                                                   | `rdpl`, `player`, `from`, `to`（档位编号从 `0` 开始计，`-1` 表示无档位）                                              | 否                     |
| `structure_place`    | 包中的结构被写入世界：结构地图、地牢或村庄地块。每个结构只在其起点所在的区块中触发一次，并在世界生成时运行                                                                               | `rdpl`, `pos`（结构的起点）, `id`（结构的键）, `dimension`                                                            | 否                     |
| `structure_respawn`  | 可重生的结构已被重置（其 `respawn` 规则已运行）                                                                                                                                          | `rdpl`, `pos`（结构的起点）, `id`（结构的键）, `dimension`                                                            | 否                     |
| `raid_start`         | 袭击开始，没有玩家                                                                                                                                                                       | `rdpl`, `raid`（袭击 ID）, `waves`（共有几波）                                                                        | 否                     |
| `raid_wave`          | 袭击的一波到达，没有玩家                                                                                                                                                                 | `rdpl`, `raid`, `wave`（到达的那一波）, `waves`                                                                       | 否                     |
| `raid_end`           | 袭击结束，胜利或失败，没有玩家                                                                                                                                                           | `rdpl`, `raid`, `wave`, `waves`, `won`（胜利时为 `true`）                                                             | 否                     |
| `dialog_pick`        | 玩家选择一个回复，在其 `sets`、`runs`、`card` 和 `loot` 之后，对话进入下一节点之前                                                                                                       | `rdpl`, `dialog`, `node`, `reply`（所选的编号）, `text`（回复的文本）                                                 | 否                     |
| `dialog_end`         | 对话结束，在其 `closes` 函数运行之后                                                                                                                                                     | `rdpl`, `dialog`, `node`                                                                                              | 否                     |
| `environment_change` | 某个维度中的环境由命令或季节开启或关闭。加载已保存的世界从不触发它                                                                                                                       | `rdpl`, `dimension`, `environment`（最先开启的环境，或为空）, `entered` 和 `left`（名称列表）, `pos`（维度的出生点）  | 否                     |
| `dice_roll`          | `/rdplserver game` 的掷骰，或带有 `rolls` 的物品的掷骰，在其卡牌规则之后播报                                                                                                             | `rdpl`, `pos`, `player`（控制台或命令方块时为空）, `what`, `total`                                                    | 否                     |
| `key_press`          | 玩家按下包中的某个键位，在该键位的 `runs` 开始之后。键位的 `cooldown` 先生效，因此冷却期内的按键不会触发任何内容。见键位文件                                                             | `rdpl`、`player`、`keybind`（键位的 ID）                                                                              | 否                     |
| `stage_change`       | 阶段被添加到玩家身上或从玩家身上移除，来源可以是命令、脚本或其他模组，针对包的标签阶段，或在 GameStages 存在时针对其阶段。每次真正的变化只触发一次：添加玩家已持有的阶段不会触发任何内容 | `rdpl`, `player`, `stage`（阶段名称）, `change`（`"added"` 或 `"removed"`）, `added`（添加阶段时为 `true`）           | 否                     |
| `air_click`          | 玩家左键点击空处：手臂挥动，但没有击中方块或实体。只针对主手触发；同一刻击中了实体或方块时不触发，服务器在玩家触及范围内找到方块时不触发，旁观者也永远不触发                             | `rdpl`, `player`, `hand`, `button`（`"left"`）                                                                        | 否                     |
| `claim_enter`        | 玩家进入领地                                                                                                                                                                             | `rdpl`、`player`、`claim`                                                                                             | 否                     |
| `claim_leave`        | 玩家离开领地                                                                                                                                                                             | `rdpl`、`player`、`claim`                                                                                             | 否                     |
| `claim_denied`       | 领地阻止了玩家                                                                                                                                                                           | `rdpl`、`player`、`claim`                                                                                             | 否                     |
| `zone_denied`        | 区域规则阻止了玩家。筛选键：`zone`                                                                                                                                                       | `rdpl`、`player`、`zone`                                                                                              | 否                     |
| `item_lock_hit`      | 物品锁阻止了玩家。筛选键：`lock`                                                                                                                                                         | `rdpl`、`player`、`lock`、`item`（被锁定的物品栈）                                                                    | 否                     |
| `carry_pickup`       | 玩家拾起一个方块以搬运                                                                                                                                                                   | `rdpl`、`player`、`item`（该方块）                                                                                    | 否                     |
| `carry_putdown`      | 玩家放下正在搬运的方块                                                                                                                                                                   | `rdpl`、`player`、`item`（该方块）                                                                                    | 否                     |
| `soulbound_keep`     | 玩家保留了一个灵魂绑定物品                                                                                                                                                               | `rdpl`、`player`、`slot`、`item`                                                                                      | 否                     |
| `sleep_start`        | 玩家尝试使用床，发生在游戏自身检查之前，因此即使游戏随后拒绝入睡，该事件仍会触发                                                                                                         | `rdpl`, `player`                                                                                                      | 否                     |
| `sleep_end`          | 玩家醒来                                                                                                                                                                                 | `rdpl`、`player`                                                                                                      | 否                     |
| `first_join`         | 玩家首次加入                                                                                                                                                                             | `rdpl`、`player`                                                                                                      | 否                     |
| `data_change`        | 数据值发生变化。筛选键：`data`                                                                                                                                                           | `rdpl`、`player`、`data`                                                                                              | 否                     |
| `gate_spent`         | 闸门被消耗。筛选键：`gate`                                                                                                                                                               | `rdpl`、`player`、`gate`                                                                                              | 否                     |
| `biome_enter`        | 玩家进入生物群系                                                                                                                                                                         | `rdpl`、`player`、`biome`                                                                                             | 否                     |
| `structure_enter`    | 玩家进入结构                                                                                                                                                                             | `rdpl`、`player`、`structure`                                                                                         | 否                     |
| `cave_region_enter`  | 玩家进入洞穴区域                                                                                                                                                                         | `rdpl`、`player`、`region`                                                                                            | 否                     |
| `portway_refused`    | 通道传送被拒绝。筛选键：`portway`、`network`                                                                                                                                             | `rdpl`、`player`、`portway`、`network`、`reason`                                                                      | 否                     |
| `portway_arrive`     | 玩家通过通道抵达。筛选键：`portway`、`network`                                                                                                                                           | `rdpl`、`player`、`portway`、`network`、`reason`                                                                      | 否                     |
| `turn_start`         | 回合开始，无玩家。筛选键：`group`                                                                                                                                                        | `rdpl`、`group`                                                                                                       | 否                     |
| `turn_end`           | 回合结束，无玩家。筛选键：`group`                                                                                                                                                        | `rdpl`、`group`                                                                                                       | 否                     |
| `season_change`      | 季节变化，无玩家                                                                                                                                                                         | `rdpl`、`season`、`from`、`to`                                                                                        | 否                     |
| `craft_denied`       | 玩家被阻止合成                                                                                                                                                                           | `rdpl`、`player`、`rule`、`output`                                                                                    | 否                     |

最终值为文本 `"cancel"` 的脚本，会在表中注明 `"cancel"` 有效的事件上取消该事件。`item_consume` 与 `item_pickup` 为例外：每个都会触发两次，通过 `phase` 区分。带有 `cancel` 或 `denyCancels` 的条目在 `start` 或 `before` 时运行，其他条目在 `finish` 或 `after` 时运行，因此只返回 `"cancel"` 的脚本无法取消这两个事件。已被区域规则或其他模组取消的事件永远不会到达脚本。`entity_despawn` 不会因击杀、区块卸载或 `/kill` 而触发，Peaceful 移除生物时也不会。

每个带有筛选键的事件都会读取 `dimension`、`biomes`、`caveRegions`、`structure`、`season` 和 `claim`；当玩家或实体可能涉及其中时，还会读取 `team` 和 `rank`。有两个例外：

- `level_tick`、`environment_change` 和 `season_change` 只读取 `dimension` 和 `season`。
- `server_tick`、`server_started`、`server_stopping`、`round_start`、`round_end` 以及 `pack:` 事件不读取任何键。

新增的类型只读取部分过滤键：

- `player_tick`、`dimension_change`、`chat` 和 `inventory_change` 读取 `dimension`、`item`、`biomes` 和 `caveRegions`。
- `loot_drop`、`entity_travel`、`map_reset`、`pregen_done`、`card_show`、`order_done`、`dialog_pick`、`dialog_end`、`hearts_change`、`player_downed`、`player_revived`、`exposure_level`、`player_logout`、`player_respawn`、`player_death`、`entity_death`、`entity_phase`、`entity_interact`、`item_use`、`item_consume`、`item_craft`、`item_pickup`、`item_toss`、`trade`、`weight_tier`、`team_join`、`team_leave`、`intro_done`、`dice_roll`、`claim_enter`、`claim_leave`、`claim_denied`、`carry_pickup`、`carry_putdown`、`soulbound_keep`、`sleep_start`、`sleep_end`、`biome_enter`、`structure_enter`、`cave_region_enter`、`first_join` 和 `craft_denied` 读取 `dimension`、`entity`、`item`、`rank`、`biomes` 和 `caveRegions`。
- `gate_spent` 读取 `dimension`、`entity`、`item`、`rank`、`biomes`、`caveRegions` 和 `gate`。`zone_denied` 读取相同的键，另加 `zone`；`item_lock_hit` 另加 `lock`，`data_change` 另加 `data`，`portway_refused` 和 `portway_arrive` 另加 `portway` 和 `network`。
- `turn_start` 和 `turn_end` 读取 `dimension` 和 `group`；`season_change` 读取 `dimension` 和 `season`。
- `loot_roll` 读取 `dimension`、`entity`、`table` 和 `targetType`。
- `block_interact`、`block_harvest`、`block_place`、`block_break`、`entity_hurt`、`entity_spawn` 和 `entity_despawn` 读取全部过滤键。
- `block_click` 读取 `dimension`、`block`、`item`、`biomes`、`caveRegions` 和 `button`。
- `block_random_tick`、`block_fall_start` 和 `block_fall_end` 读取 `dimension`、`block`、`biomes` 和 `caveRegions`；`block_pick` 读取 `dimension`、`block`、`item` 和 `biomes`。
- `bell_ring` 读取 `dimension` 和 `block`。
- `entity_tick` 和 `explosion` 读取 `dimension`、`entity`、`biomes` 和 `caveRegions`；`projectile_hit` 读取 `dimension`、`entity` 和 `biomes`，其中 `entity` 指弹射物。
- `structure_place`、`structure_respawn` 和 `firework_burst` 读取 `dimension`、`biomes` 和 `caveRegions`；`environment_change` 和 `level_tick` 读取 `dimension`。
- `raid_start`、`raid_wave` 和 `raid_end` 读取 `dimension` 和 `raid`。
- `gate_open`、`gate_unlock` 和 `gate_refused` 读取 `dimension`、`entity`、`item`、`rank`、`biomes`、`caveRegions` 和 `gate`。`portal_lit` 和 `portal_travel` 读取同样的键，另加 `portal`；`portway_activate` 和 `portway_travel` 另加 `portway`，`container_open` 另加 `container`。`container_close` 只读取 `container`。
- `board_move` 和 `board_end` 读取 `dimension` 和 `game`；`command_run` 读取 `dimension` 和 `command`；`advancement` 读取 `dimension` 和 `advancement`。
- `mod_event` 读取 `dimension` 和 `rank`。
- `server_tick`、`server_started`、`server_stopping`、`round_start`、`round_end` 以及包自己命名的脚本事件不读取任何过滤键。
- `key_press` 读取 `dimension` 和 `keybind`。
- `stage_change` 读取 `dimension`、`entity`、`item`、`rank`、`biomes`、`caveRegions`、`stage` 和 `change`。
- `air_click` 读取 `dimension`、`item`、`biomes` 和 `caveRegions`。

`rank` 接受等级定义的键，或键的列表，当事件所涉及的实体带有其中一个等级时匹配。没有命名空间的键采用过滤器所在包文件的命名空间。没有等级的实体，其事件永远不会匹配带 `rank` 的过滤器。`rdpl.rank(entity)` 以文本形式给出与此相同的键，对没有等级的实体则给出空字符串。

如果过滤器含有事件不读取的键，该条目会被跳过，日志中写着 `the <event> event does not read the filter key '<key>', skipping the entry`。

关于过滤键和时机的说明：

- `entity` 接受实体 ID、类别 `#monster`、`#creature`、`#ambient` 和 `#water_creature`，以及带命名空间的实体类型标签，例如 `#minecraft:skeletons`。
- 在 `loot_drop` 中，`entity` 是死亡的生物，`item` 是击杀者手持的物品。在 `entity_travel` 中，`entity` 是旅行者。
- `loot_roll` 在每次抽取战利品表时触发一次，发生在禁用物品的掉落物和战利品移除所剔除的条目都已去除之后。它会为通过游戏的战利品表调用抽取的每个表触发，包括生物死亡的表，因此生物死亡会同时触发 `loot_drop` 和 `loot_roll`。`entity` 是该表所属的生物，对于箱子则为空。`player` 是击杀生物或打开箱子的玩家，当没有玩家引起这次抽取时为空。`pos` 是生物的位置，否则是玩家的位置，否则是世界原点。
- `table` 和 `targetType` 接受一个值或一个列表。`table` 可匹配完整 id（`shrine:chests/vault`），也可匹配去掉命名空间的 id（`chests/vault`）。
- `loot_roll` 脚本不会为其自身命令引起的抽取再次触发。
- 除非 `every` 另有设定，`player_tick` 和 `server_tick` 每 20 刻运行一次。
- 被取消的 `projectile_hit` 会让弹射物继续飞行：它不会被移除，不造成伤害，也不会嵌入目标中。该条目会对弹射物穿过的每个实体或方块各运行一次；同一目标内之后的刻会被取消，不会再次运行。厚墙会对弹射物穿过的每个方块各运行一次。
- `server_tick` 按主世界的时钟、在每个间隔为整个服务器运行一次，没有玩家。
- `detector_change` 在世界 tick 结束时触发，此时方块的 `powered` 状态已经改变。`state` 是翻转后探测器的状态，`powered` 是新值。它没有玩家，也不能被取消，因此 `runs` 中的卡片或对话需要 `runsFor` 为 `everyone`、`dimension` 或 `claim`。紧邻动力源放置的探测器，不会为它原本就有的动力触发。

新增类型（`player_tick`、`server_tick`、`dimension_change`、`loot_drop`、`entity_travel`、`mod_event`）的脚本若失败或超过时间限制，会被关闭直到下次重新加载，日志中会写明 `Script <name> is turned off until the next reload`。旧类型的脚本则继续运行。

在 `loot_drop` 脚本中，`drops` 是该生物掉落物的列表：

- `drops.size()` 返回堆叠的数量。
- `drops.stack(index)` 返回该位置的物品堆叠。
- `drops.remove(index)` 移除该位置的堆叠。
- `drops.clear()` 移除所有堆叠。
- `drops.add(item, count)` 添加一个堆叠，它会出现在生物死亡的位置。

每次死亡，脚本最多只能添加 32 个堆叠。添加更多会抛出错误，消息为 `A loot_drop script can add at most 32 stacks`。未知物品或数量小于 1 会抛出错误，消息为 `Unknown item`。两者都会像其他脚本错误一样停止脚本。

在 `loot_roll` 中，`drops` 是该表抽取出的列表，其方法相同。32 个堆叠的上限按每次抽取分别计算，错误消息为 `A loot_roll script can add at most 32 stacks`。

`targetType` 取自被抽取的表的路径开头，可以是 `chest`、`block`、`entity`、`fishing`、`gift`、`barter` 或 `archaeology`。路径为其他任何内容的表，其类型为 `other`。

`mod_event` 让脚本按类名监听另一个模组或游戏本身的事件。将完整类名填入 `class`。以下情况下，RDPL 会记录问题并忽略该条目：

- 缺少 `class`：`a mod_event needs a class`
- 类不存在：`the class <name> was not found`
- 该类不是可监听的事件类：`the class <name> is not a Forge event`
- `bus` 不是已知的总线：`the bus <bus> is not known, use one of forge, ignoring it`
- 该类是抽象类且 `subclasses` 不为 `true`：`the class <name> is abstract, so Forge never posts it; add "subclasses": true, ignoring it`

脚本能够监听的每个事件都发布在 `forge` 总线上。实现了 `IModBusEvent` 的类（如 `ModConfigEvent$Loading`）发布在模组总线上，它会在游戏加载时、读取资源包之前触发，因此日志会警告 `<name> is posted on the mod bus, never on the forge bus, so this entry never runs`。每个被保留的条目都会记录一行 `mod_event hears <name> on the forge bus`，因此日志能显示每个条目所监听的内容。

除非 `subclasses` 为 `true`，否则只有这个确切的类会触发脚本。为 `true` 时，任何继承 `class` 的类的事件也会触发脚本，并且日志行以 `, and every event that extends it` 结尾。

脚本只在服务器线程上运行。它在事件实体或世界所在的世界中运行；若事件两者都没有，则在主世界运行。若脚本自身引发了同一类的另一个事件，该事件不会再次运行脚本。

脚本获得 `rdpl`、`event`（事件对象）和 `player`（事件所涉及的玩家，没有则为 `null`）。`every` 及其他键与任何事件的用法相同。当事件可以取消时，结果为 `"cancel"` 会取消该事件。

#### 加载器总线之外的钩子

有些模组保有自己的事件总线，从不向 Forge 发布事件。带有 `hook` 而不是 `class` 的 `mod_event` 条目会通过模组提供的方法，在该总线上注册一个监听器；每当模组调用该监听器时，脚本就运行一次。

```json
{
  "event": "mod_event",
  "hook": { "class": "mymod.api.MyBus", "field": "INSTANCE", "method": "register" },
  "script": "rdpl.runCommand('say ' + args[0]);"
}
```

| 键       | 必填 | 值   | 作用                                                                                               |
| -------- | ---- | ---- | -------------------------------------------------------------------------------------------------- |
| `class`  | 是   | 文本 | 持有该方法的类的完整名称，或持有 `field` 的类                                                      |
| `field`  | 否   | 文本 | `class` 中的一个静态字段，其值是调用方法所用的对象。方法为静态时省略                               |
| `method` | 是   | 文本 | 接收监听器的方法。它必须恰好接受一个参数，且该参数必须是接口。多个重载之一用 `register(Type)` 指定 |

条目只能使用 `hook` 或 `class` 之一，不能同时使用；只有 `mod_event` 会读取 `hook`。`every`、带 `dimension` 和 `rank` 的 `filter`，以及其他键，与任何 `mod_event` 的用法相同。脚本会获得 `args`（模组传给监听器的参数列表）和 `rdpl`；当其中某个参数是玩家时，脚本还会获得 `player`。只有监听器方法返回布尔值时，`"cancel"` 结果才会返回给模组。

模组在服务器线程上调用监听器时，脚本立即运行。从客户端主线程发出的调用会被丢弃。服务器运行期间，从其他任何线程发出的调用会进入一个容量为 256 的队列，由下一个服务器刻开始运行，模组则立即收到零值。队列满后，新的调用被丢弃。没有服务器运行时，调用被丢弃。

类尚未加载，或字段在服务器启动前还没有值，都不算错误：条目会等待，并在服务器启动后再尝试一次。服务器启动后的重载遇到同样的情况会立即被拒绝。重载不会为已有监听器的钩子再注册第二个监听器。

| 情况                        | 日志行                                                                                                         |
| --------------------------- | -------------------------------------------------------------------------------------------------------------- |
| 服务器启动前尚未就绪        | `<id>: mod_event hook <key> is not ready yet, trying again when the server has started`                        |
| 监听器已注册，仅首次        | `<id>: mod_event hook registered one listener through <key>`                                                   |
| 条目每次加载                | `<id>: mod_event hook <key> runs its script when the mod calls the listener`                                   |
| 缺少类                      | `<id>: hook class <class> was not found, ignoring it`                                                          |
| 缺少字段                    | `<id>: hook field <field> was not found in <class>, ignoring it`                                               |
| 字段无法读取                | `<id>: hook field <field> could not be read: <error>, ignoring it`                                             |
| 字段没有值                  | `<id>: hook field <field> of <class> has no value, ignoring it`                                                |
| 缺少方法                    | `<id>: hook method <method> was not found in <class>, ignoring it`                                             |
| 多个重载                    | `<id>: hook method <method> has <n> overloads in <class>, name one as <method>(Type), ignoring it`             |
| 非静态且没有字段            | `<id>: hook method <method> is not static and the hook names no field, ignoring it`                            |
| 参数个数不对                | `<id>: hook method <method> must take exactly one parameter, it takes <n>, ignoring it`                        |
| 参数不是接口                | `<id>: hook refused: <class>.<method> takes <type>, which is not an interface, ignoring it`                    |
| 模组的调用失败              | `<id>: the mod_event hook call <key> failed: <error>`                                                          |
| 在其他事件类型上使用 `hook` | `<id>: hook is only read for a mod_event, ignoring the entry`                                                  |
| `hook` 和 `class` 同时存在  | `<id>: a mod_event takes a class or a hook, not both, ignoring it`                                             |
| 缺少 `class` 或 `method`    | `<id>: a hook needs a class and a method, ignoring it`                                                         |
| 队列已满                    | `Script hooks: 256 calls are already waiting for the server thread, dropping the new ones`，每次突发只记录一次 |

这些日志行中，`<id>` 是包的命名空间加条目文件，`<key>` 是类、字段（如有）和方法，写作 `class.field#method`，例如 `mymod.api.MyBus.INSTANCE#register`。

#### 来自客户端的消息

客户端脚本使用 `rdpl.send(name, values)` 向服务器发送消息，名为 `pack:<name>` 且带有 `"from": "client"` 的脚本事件条目会接收该消息。服务器只监听条目所接受的内容。

```json
{
  "event": "pack:mypack:cast",
  "from": "client",
  "accepts": { "spell": ["fire", "ice"], "power": { "min": 1, "max": 5 }, "note": { "length": 40 } },
  "every": 10,
  "script": "rdpl.actionbar(player.getName() + ' cast ' + message.spell + ' at ' + message.power);"
}
```

在客户端上，`rdpl.send("mypack:cast", { spell: "fire", power: 3, note: "go" })` 即可发送该消息。名称为小写的 `<namespace>:<path>`，条目的 `event` 为 `pack:` 加上该名称。

| 键        | 必填               | 值                   | 默认     | 作用                                                                                                                                                                                                                                                                 |
| --------- | ------------------ | -------------------- | -------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `from`    | 否                 | `server` 或 `client` | `server` | `client` 使条目只接收来自客户端的消息，服务器脚本发出的 `pack:` 事件永远不会到达它。仅对 `pack:` 事件读取。其他值会被记录日志，且该条目被忽略                                                                                                                        |
| `accepts` | `from` 为 `client` | 对象                 | 无       | 消息可以包含的值，每个名称一条规则。列表表示允许的文本或数字。`{ "min": 1, "max": 5 }` 表示该范围内的数字，`{ "length": 40 }` 表示最多该字符数的文本。每个指定的值都必须存在，任何其他值都会丢弃整条消息。仅对 `from` 为 `client` 的条目读取，缺少它时该条目会被忽略 |
| `every`   | 否                 | 整数，游戏刻         | `1`      | 对于 `from` 为 `client` 的条目，同一玩家发送同名消息的最短间隔。短于该间隔的消息会被丢弃，且不记录日志                                                                                                                                                               |

条目的脚本在服务器上为发送消息的玩家运行。它获得 `rdpl`、`player`、`pos`（玩家所在的方块）以及 `message`，即一个包含已检查值的对象。这些值永远不会展开到其他名称中，因此客户端无法覆盖 `rdpl` 或 `player`。条目的 `runs`、`when`、`cancel` 和 `deny` 的作用与任何条目相同。

消息是一个扁平对象，包含文本、数字以及 `true` 或 `false`，JSON 不超过 2048 字节，名称不超过 96 个字符。`rdpl.send` 遇到不合法的名称、嵌套的值或过长的文本时，会作为脚本错误拒绝，且不发送任何内容。服务器会丢弃没有对应条目的消息、未通过 `accepts` 规则的消息，以及格式错误或过大的消息。在下次重新加载前，每个名称和原因的丢弃只记录一次：

`Client message '<name>' from <player> dropped: <reason>`

其中原因为 `no entry`、`not accepted` 或 `malformed` 之一。`from` 为未知值的条目、`from` 为 `client` 却没有 `accepts` 的条目、名称不是 `pack:` 的条目，或者 `accepts` 出现在 `from` 不是 `client` 的条目上，都会被记录日志并忽略。`accepts` 中的错误规则同样会使该条目被忽略。

### 键位文件

`data/<namespace>/keybinds/*.json`（RDPL 客户端）

文件名由你自行选择，只读取该文件夹，多个文件会叠加生效。每个文件声明一个按键。客户端会将它加入控制界面，归入其 `category` 分组下。

```json
{ "key": "key.keyboard.g", "name": "Open the guild board", "category": "My Pack", "runs": "mypack:board/open", "cooldown": 20, "command": "board" }
```

玩家按下该键时，客户端只向服务器发送键位的 ID。服务器随后为该玩家开始 `runs`（如果有），并触发该键位的所有 `key_press` 脚本条目。两者都要等待 `cooldown`，以刻计算，并同时在客户端和服务器上检查。客户端只能说明按下了哪个已声明的按键，因此键位不需要客户端脚本，也不需要可接受值的列表。

键位的 ID 为其命名空间加文件名（去掉 `.json`），例如 `mypack:board`。`key_press` 条目通过 `keybind` 过滤键来指定它。

`command` 通过包命令为原版客户端提供同样的动作：执行它的效果与按下该键相同，冷却、函数和 `key_press` 条目都一致。该命令在 `/reload` 或重启后出现，仅执行 `/rdplserver reload` 不会让它出现。

键位是 RDPL 客户端的功能，与材质一样，原版客户端不会获得该按键。游戏运行期间添加或删除键位文件需要重启。

| 键         | 必需 | 值         | 默认值 | 作用                                                                                                                                           |
| ---------- | ---- | ---------- | ------ | ---------------------------------------------------------------------------------------------------------------------------------------------- |
| `key`      | 是   | 按键名称   | 无     | 原版按键名，如 `key.keyboard.g` 或 `key.mouse.left`；鼠标按键同样可用。未知名称会记入日志，且该键不会被注册                                    |
| `name`     | 是   | 文本       | 无     | 控制界面中的标签。语言键如 `key.mypack.board` 会在此处被翻译，普通文本按原样显示。名称中含冒号，或已被另一个键位使用，会记入日志，该文件被忽略 |
| `category` | 否   | 文本       | `RDPL` | 该键在控制界面中所属的分组                                                                                                                     |
| `runs`     | 否   | 文本       | 无     | 按下时为玩家开始，形式与脚本事件的 `runs` 相同：函数、`card:<id>`、`dialog:<id>` 或 `command:<line>`                                           |
| `cooldown` | 否   | 整数，刻   | `0`    | 同一按键两次按下之间的最短间隔。小于 `0` 的值按 `0` 计                                                                                         |
| `command`  | 否   | 小写名称   | 无     | 具有此名称的包命令，由小写字母、数字和下划线组成。需要 `runs` 为函数，否则该命令会记入日志并被丢弃，键位仍然有效                               |
| `when`     | 否   | 对象       | 无     | 其他文件所采用的条件（与对话框的 `when` 相同），在发送按键之前于客户端检查。也可以接受返回真值的 `script` 或 `scriptFile`                      |
| `requires` | 否   | 字符串列表 | 无     | 必须存在的模组 ID、包命名空间或 `config:` 选项，与任何定义中的写法相同                                                                         |

没有 `key` 或没有 `name` 的文件会记入日志并被忽略。

`when`，或返回假值的 `script`，会在发送按键之前于客户端检查；条件未满足时不发送任何内容。带有仅限服务器键的 `when` 会使整个文件被忽略。重新加载时，若默认按键或类别有改动，玩家自己的重新绑定会被保留。被重命名或移除的键位仍会列出，但在重启之前不会起作用。重复的 `name` 会被拒绝并报错。

### 模组名称文件

`<namespace>/mod_names/*.json`（RDPL 客户端）

文件名由你自行选择，只读取该文件夹，多个文件会叠加生效。每个文件为一个已加载的模组改名：改的是 Forge 模组列表中的名称，以及 JEI 和 HWYLA 在物品提示框中显示的模组名称行，二者读取的是同一个名称。

```json
{ "mod": "immersiveengineering", "name": "Immersive Engineering (Pack Edition)", "description": "Tuned for this pack." }
```

| 键            | 必需   | 值         | 默认值 | 作用                                                                   |
| ------------- | ------ | ---------- | ------ | ---------------------------------------------------------------------- |
| `mod`         | 是     | 模组 ID    | 无     | 要改名的模组。没有 `mod` 的文件会记入日志并被忽略                      |
| `name`        | 二选一 | 文本       | 无     | 模组的新名称                                                           |
| `description` | 二选一 | 文本       | 无     | 模组列表中该模组的新描述                                               |
| `requires`    | 否     | 字符串列表 | 无     | 必须存在的模组 ID、包命名空间或 `config:` 选项，与任何定义中的写法相同 |

文件至少需要 `name` 和 `description` 中的一项。未加载的模组会被忽略并记入日志；当两个文件为同一模组改名时，后面的文件替换前面的。模组名称文件是 RDPL 客户端的功能，因此服务器配置的 `vanillaClients` 选项开启时，它们会被关闭。

### HUD 文件

`data/<namespace>/hud/*.json`（RDPL 客户端）

文件名由你自行选择，只读取该文件夹，多个文件会叠加生效。每个文件在游戏内 HUD 上绘制一行部件。客户端根据服务器发来的同步值进行绘制，因此服务器脚本设置某个同步值即可让进度条变化。客户端不会为它运行任何脚本，除非某个部件的类型为 `script`，参见 [HUD 脚本](#hud-脚本)。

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

部件在一行中从左到右排列，部件之间留有小间距。`line` 不占用这一行的空间。每个部件的 `x` 和 `y` 可以让它偏离原位，文件的 `offset` 则让整行偏离其锚点。不可用的部件会记入日志并被跳过，没有任何可用部件的文件会记入日志并被忽略。

在 `value` 和 `max` 中，整个值为 `{name}` 时，读取该名称对应的同步数字。在 `text` 中，`{name}` 会被替换为同步值，`{name|fallback}` 则在未设置任何值时显示备用文本。

RDPL 内置了五个值，部件可以像同步值一样在 `value`、`max` 和 `text` 中按名称读取它们。文件的 `show` 检查看不到这些值：

| 名称            | 值                                                                                  |
| --------------- | ----------------------------------------------------------------------------------- |
| `weight`        | 按物品重量规则计算的携带重量，与重量条的计算方式相同                                |
| `weight_max`    | 玩家的重量上限，包括加成                                                            |
| `season`        | 当前季节名称，以文本形式给出                                                        |
| `day`           | 世界的天数                                                                          |
| `hunger`        | 玩家的饱食度，从 0 到 20                                                            |
| `screen_width`  | 界面的宽度，以 GUI 缩放后的像素计                                                   |
| `screen_height` | 界面的高度，以 GUI 缩放后的像素计                                                   |
| `mouse_x`       | 鼠标的水平位置，以 GUI 缩放后的像素计。没有界面打开时，鼠标读取为屏幕中心           |
| `mouse_y`       | 鼠标的垂直位置，以 GUI 缩放后的像素计，从顶部起算。没有界面打开时，它读取为屏幕中心 |

同名的同步值永远不会显示：内置值优先。

文件键：

| 键         | 必需 | 值                                                                                                   | 默认值     | 作用                                                               |
| ---------- | ---- | ---------------------------------------------------------------------------------------------------- | ---------- | ------------------------------------------------------------------ |
| `requires` | 否   | 字符串列表                                                                                           | 无         | 必须存在的模组 ID、包命名空间或 `config:` 选项                     |
| `anchor`   | 否   | `top_left`、`top`、`top_right`、`left`、`center`、`right`、`bottom_left`、`bottom` 或 `bottom_right` | `top_left` | 该行在屏幕上的位置。其他值会记入日志，且该文件被忽略               |
| `offset`   | 否   | `[x, y]`，两个整数                                                                                   | `[0, 0]`   | 将该行从其锚点移动，单位为像素。其他个数会记入日志，且该文件被忽略 |
| `show`     | 否   | 对象                                                                                                 | 始终显示   | 该行何时显示，由下面的显示键决定                                   |
| `parts`    | 是   | 对象列表                                                                                             | 无         | 部件，从左到右绘制。见下面的部件键                                 |

显示键。没有 `show` 时该行始终显示，且每次绘制该行时都会检查所有键：

| 键         | 必需 | 值                       | 默认值 | 作用                                                                                                            |
| ---------- | ---- | ------------------------ | ------ | --------------------------------------------------------------------------------------------------------------- |
| `synced`   | 否   | 同步值名称               | 无     | 下面各键所检查的同步值。没有 `synced` 时，它们不检查任何内容                                                    |
| `is`       | 否   | 文本、数字或 true/false  | 无     | 与 `synced` 一起使用：该值必须等于此值                                                                          |
| `isNot`    | 否   | 文本、数字或 true/false  | 无     | 与 `synced` 一起使用：该值不得等于此值                                                                          |
| `atLeast`  | 否   | 数字                     | 无     | 与 `synced` 一起使用：该值必须是数字，且等于或高于此值                                                          |
| `atMost`   | 否   | 数字                     | 无     | 与 `synced` 一起使用：该值必须是数字，且等于或低于此值                                                          |
| `above`    | 否   | 数字                     | 无     | 与 `synced` 一起使用：该值必须是数字，且严格高于此值                                                            |
| `below`    | 否   | 数字                     | 无     | 与 `synced` 一起使用：该值必须是数字，且严格低于此值                                                            |
| `set`      | 否   | 布尔值                   | `true` | 与 `synced` 一起使用：`true` 要求该值已设置，包括由默认值设置。`false` 则仅在该值未设置时显示该行               |
| `data`     | 否   | 一项检查或其列表         | 无     | 与同步数据一节中的检查相同，每一项都必须成立                                                                    |
| `stage`    | 否   | 阶段名称，或列表         | 无     | 仅当客户端持有所列的全部阶段时显示                                                                              |
| `notStage` | 否   | 阶段名称，或列表         | 无     | 客户端持有所列任一阶段时隐藏                                                                                    |
| `holds`    | 否   | 物品 ID、`#` 标签或 `*`  | 无     | 仅当主手或副手持有匹配的物品时显示                                                                              |
| `screen`   | 否   | `none`、`any` 或界面类名 | `any`  | `none` 仅在没有界面打开时显示，`any` 仅在有界面打开时显示。类名（如 `InventoryScreen`）则匹配该界面，忽略大小写 |
| `when`     | 否   | 对象                     | 无     | 条件写法与[客户端事件](#客户端事件)相同。仅限服务器的键会记录一条错误并被忽略，其他键仍然有效                   |

部件键。每个部件都接受 `type`（必需）、`x`、`y`（整数，默认 `0`）和 `alpha`（0 到 1，默认 `1`）：

| 键          | 适用于                        | 值                                                                         | 默认值                                                            | 作用                                                                                       |
| ----------- | ----------------------------- | -------------------------------------------------------------------------- | ----------------------------------------------------------------- | ------------------------------------------------------------------------------------------ |
| `type`      | 每个部件                      | `text`、`icon`、`bar`、`item`、`rectangle`、`gradient`、`line` 或 `script` | 无                                                                | 绘制哪种部件。其他值会记入日志，该部件被跳过。`script` 部件还接受 `script` 或 `scriptFile` |
| `text`      | `text`                        | 含 `{name}` 或 `{name\|fallback}` 的文本                                   | 空                                                                | 绘制的文本。其宽度依据文本测量                                                             |
| `texture`   | `icon` 必需，`rectangle` 可选 | 材质路径，`namespace:path`                                                 | 无                                                                | 绘制的图片。没有材质的 icon 会记入日志并被跳过。rectangle 带有材质时，绘制图片而非其颜色   |
| `item`      | `item` 必需                   | 物品 ID                                                                    | 无                                                                | 绘制的物品。没有物品的 item 会记入日志并被跳过                                             |
| `value`     | `bar`                         | 数字，或表示同步数字的 `{name}`                                            | `0`                                                               | 进度条的填充程度，相对于 `max`                                                             |
| `max`       | `bar`                         | 数字，或表示同步数字的 `{name}`                                            | `100`                                                             | 填满进度条所需的值                                                                         |
| `color`     | `bar`、`rectangle`、`line`    | 十六进制颜色                                                               | `#FFFFFF`                                                         | 进度条的填充色、矩形的颜色或线条的颜色                                                     |
| `back`      | `bar`                         | 十六进制颜色                                                               | `#000000`                                                         | 进度条后方的背景色                                                                         |
| `from`      | `gradient`                    | 十六进制颜色                                                               | `#FFFFFF`                                                         | 渐变的起始颜色                                                                             |
| `to`        | `gradient`；`line` 必需       | 渐变为十六进制颜色；线条为 `[x, y]`                                        | 渐变为 `#000000`                                                  | 对线条而言为终点，相对于该部件的位置                                                       |
| `direction` | `gradient`                    | `vertical` 或 `horizontal`                                                 | `vertical`                                                        | 渐变的走向。其他值按 `vertical` 处理                                                       |
| `width`     | 除 text 外的每个部件          | 整数像素                                                                   | 进度条 `80`；icon、item、rectangle、gradient 为 `16`；line 为 `1` | 部件的宽度                                                                                 |
| `height`    | 除 text 和 line 外的每个部件  | 整数像素                                                                   | 进度条 `8`；其余为 `16`                                           | 部件的高度                                                                                 |

十六进制颜色的写法与定义中其他地方相同，可以带或不带前导 `#`。

### 客户端事件

`data/<namespace>/scripts/client/*.json`（RDPL 客户端）

文件名由你自行选择，只读取该文件夹，多个文件会叠加生效。客户端事件在客户端上运行。每个条目指定一种事件类型和至少一项动作：显示或隐藏 HUD 元素、播放声音、添加一行调试信息、设置方块高亮的颜色，或运行脚本。没有任何动作的条目会记入日志并被忽略。客户端事件不向服务器发送任何内容，也没有 `runs` 和 `cooldown`；如需按键，请使用键位；如需发送消息，请使用客户端脚本中的 `rdpl.send`。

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

| 类型              | 触发时机                                                                                         |
| ----------------- | ------------------------------------------------------------------------------------------------ |
| `client_start`    | 游戏启动后的第一个客户端刻触发一次。它没有玩家，因此带有 `when` 的条目永远不会运行               |
| `client_login`    | 每当客户端加入一个世界时触发                                                                     |
| `client_logout`   | 客户端离开世界时触发。它没有玩家，因此带有 `when` 的条目永远不会运行                             |
| `client_tick`     | 每隔 `every` 个客户端刻，针对该玩家触发。`every` 默认为 `20`，且至少为 `1`                       |
| `debug_text`      | 每次构建 F3 界面时触发，前提是调试信息正在显示。其 `line` 添加在左侧，若指定 `side` 则添加在右侧 |
| `block_highlight` | 每次将要绘制方块轮廓时触发。该条目以其 `color` 和 `alpha` 绘制一个方框，代替原版轮廓             |
| `tooltip`         | 每次构建物品提示框时触发，位于包自身的提示行之后。仅运行其脚本                                   |
| `screen_open`     | 界面打开之前触发，界面关闭时不触发。`"cancel"` 可阻止界面打开                                    |
| `key_press`       | 当键位文件中的按键被按下时触发，即服务器接收到该按键时。条目在 `key` 中指定键位                  |
| `client_event`    | 当客户端上发布了 `class` 中所指定类的 Forge 事件，且存在玩家时触发                               |

`hud_draw` 不是独立的类型：它是 HUD 文件中的脚本部件，参见 [HUD 脚本](#hud-脚本)。`screen_close` 加载时会被拒绝，并提示 `not available on this version yet`。

客户端事件接受带有 `dimension` 的 `filter`。`tooltip` 事件另外接受 `item` 和 `food`，`block_highlight` 另外接受 `block`、`item` 和 `food`。`every` 只在 `client_tick` 上计数；用于其他类型时会记入日志并被忽略。

客户端事件键：

| 键           | 必需                | 值                                             | 默认值    | 作用                                                                                            |
| ------------ | ------------------- | ---------------------------------------------- | --------- | ----------------------------------------------------------------------------------------------- |
| `requires`   | 否                  | 字符串列表                                     | 无        | 必须存在的模组 ID、包命名空间或 `config:` 选项                                                  |
| `event`      | 是                  | 上面十种类型之一                               | 无        | 事件的类型。未知或缺失的类型会记入日志，该条目被忽略                                            |
| `every`      | 否                  | 整数刻，至少为 1                               | `20`      | 客户端刻之间的运行间隔，仅对 `client_tick` 有效                                                 |
| `filter`     | 否                  | 对象                                           | 全部      | 上面的过滤键                                                                                    |
| `when`       | 否                  | 对象                                           | 无        | 客户端能够检查的条件。客户端无法读取的键会使该条目被拒绝，日志会写明该键（见下文）              |
| `show`       | 否                  | HUD 文件 ID 列表                               | 无        | 重新显示这些 HUD 元素，如 `mypack:mana`                                                         |
| `hide`       | 否                  | HUD 文件 ID 列表                               | 无        | 隐藏这些 HUD 元素，直到同一 ID 的 `show` 运行为止                                               |
| `sound`      | 否                  | 声音事件 ID                                    | 无        | 以 UI 分类播放此声音，不带位置。未注册的 ID 会记入日志一次，且不播放任何内容                    |
| `volume`     | 否                  | 数字                                           | `1.0`     | 声音的音量                                                                                      |
| `pitch`      | 否                  | 数字                                           | `1.0`     | 声音的音调                                                                                      |
| `line`       | `debug_text` 必需   | 含 `{name}` 占位符的文本                       | 无        | 添加的 F3 行。仅允许用于 `debug_text`，且在那里必需                                             |
| `side`       | 否                  | `left` 或 `right`                              | `left`    | 该行所在的 F3 列。仅用于 `debug_text`                                                           |
| `color`      | 否                  | 十六进制颜色                                   | `#000000` | 方框的颜色。仅用于 `block_highlight`                                                            |
| `alpha`      | 否                  | 0 到 1 之间的数字                              | `0.4`     | 方框的透明度。仅用于 `block_highlight`                                                          |
| `script`     | 否                  | 文本                                           | 无        | 要运行的内联 JavaScript，参见[客户端脚本](#客户端脚本)。不可与 `scriptFile` 同用                |
| `scriptFile` | 否                  | 路径                                           | 无        | `scripts/` 下同一命名空间中、以 `.js` 结尾的路径                                                |
| `key`        | `key_press` 必需    | 键位 ID                                        | 无        | 条目所监听的键位，如 `mypack:board`。仅用于 `key_press`                                         |
| `class`      | `client_event` 必需 | 文本                                           | 无        | 要监听的事件类的完整名称，与 `mod_event` 中相同。仅用于 `client_event`                          |
| `priority`   | 否                  | `highest`、`high`、`normal`、`low` 或 `lowest` | `low`     | 事件监听所使用的优先级。仅用于 `client_event`                                                   |
| `bus`        | 否                  | `forge`                                        | `forge`   | 该类所发布到的事件总线，仅接受 `forge`，其他总线会记入日志且该条目被忽略。仅用于 `client_event` |
| `subclasses` | 否                  | 布尔值                                         | `false`   | `true` 时，条目还会针对继承 `class` 的每个事件类运行。仅用于 `client_event`                     |

客户端可以检测 biomes、dimension、时钟键、season、environments、advancement、gameMode、worn、holds、data、阶段标签、team、notTeam、anyTeam 和 dietAtLeast。它无法检测 structures、caveRegions、gate、portway、network、via，以及带有 scoreAtLeast、luckAtLeast 或 luckAtMost 的 objective，使用这些键的条目会被跳过并报错。此类条目会记入日志，内容为 `when keys ... are only testable on the server, so a client event cannot use them; ignoring the entry`。其余的 `when` 键与服务器端用法相同。带有 `script` 的 `when` 同样会被拒绝：`a client event cannot use a when script, ignoring the entry`。

#### 客户端脚本

客户端条目带有 `script` 或 `scriptFile` 时，每次事件触发都会在客户端线程上运行它，且在条目的 `filter` 和 `when` 通过之后。脚本获得客户端的 [客户端 rdpl 对象](#客户端-rdpl-对象)、`player`（注明的情况下可能为 `null`），以及其类型对应的值：

| 类型                                                           | 脚本还会获得                                                                                                                       | `"cancel"` 的结果                          |
| -------------------------------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------- | ------------------------------------------ |
| `client_start`、`client_login`、`client_logout`、`client_tick` | 除此之外没有其他内容。`client_start` 和 `client_logout` 没有玩家，因此 `player` 为 `null`                                          | 跳过该条目自身的 `show`、`hide` 和 `sound` |
| `tooltip`                                                      | `item`（物品堆）、`lines`（提示行，以列表形式提供，脚本可就地编辑），`advanced`（按下 F3+H 时为 true）。`filter.item` 用于选择物品 | 无                                         |
| `screen_open`                                                  | `screen`（新界面的简单类名，如 `InventoryScreen`），以及 `title`（界面 `getTitle()` 返回的标题文本，可能为空）                     | 界面不打开，之后的条目也不再运行           |
| `key_press`                                                    | `key`（键位 ID）                                                                                                                   | 跳过该条目自身的 `show`、`hide` 和 `sound` |
| `debug_text`                                                   | `left` 和 `right`，即包添加到 F3 两列中的行列表。它们只包含包自身的行，`line` 行排在前面，在 BetterF3 下同样如此                   | 无                                         |
| `block_highlight`                                              | 所看方块的 `pos` 和 `state`                                                                                                        | 隐藏方框。否则条目原本要绘制的方框会保留   |
| `client_event`                                                 | `event`，即事件对象。没有玩家时该条目会被跳过                                                                                      | 在可取消时取消该事件                       |

带有条目 `show`、`hide` 或 `sound` 的脚本会先运行，除非它返回了 `"cancel"`，否则这些动作随后执行。

#### HUD 脚本

类型为 `script` 的 HUD 文件部件使用代码绘制。该行的 `show` 仍决定它是否被绘制，且 `script` 部件不占用该行的空间。

```json
{
  "anchor": "top_left",
  "show": { "synced": "mana", "above": 0 },
  "parts": [
    { "type": "script", "script": "draw.bar(4, 4, width, 6, rdpl.synced('mana'), rdpl.synced('mana_max'), '#3366FF', '#000000'); draw.text('Mana', 4, 14, '#FFFFFF');" }
  ]
}
```

类型为 `script` 的部件接受 `script` 或 `scriptFile`。`scripts/client` 中的 `hud_draw` 条目在加载时会被拒绝。脚本获得 `width` 和 `height`（屏幕的尺寸）以及 `draw`，`draw` 仅在该次运行期间有效，运行结束后再调用即为脚本错误：

| 调用                                                     | 绘制内容                                                              |
| -------------------------------------------------------- | --------------------------------------------------------------------- |
| `draw.text(text, x, y, color)`                           | 在该位置以十六进制颜色绘制的文本                                      |
| `draw.bar(x, y, width, height, value, max, color, back)` | 以 `color` 颜色填充 `value`（占 `max`）的进度条，位于 `back` 背景之上 |
| `draw.icon(texture, x, y, width, height)`                | 材质路径 `namespace:path` 对应的图片                                  |
| `draw.item(item, x, y)`                                  | 该 ID 的物品，16 像素                                                 |
| `draw.rect(x, y, width, height, color, alpha)`           | 填充的矩形，`alpha` 取值 0 到 1                                       |

调用按顺序执行，因此后面的调用会覆盖前面的内容。`x` 和 `y` 是距屏幕左上角的像素，而非距文件 `anchor` 的像素。

### 注册表脚本

`data/<namespace>/scripts/registries/*.json`

文件名由你决定。RDPL 会读取文件夹中的每个 JSON 文件，多个文件中的条目都会生效。注册表脚本会在游戏加载时向游戏内置的注册表添加对象，这是资源包在其他情况下无法做到的。与方块和物品一样，它需要 `content` 分组中的 `load` 开启、`vanillaClients` 关闭。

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

| 键           | 必需   | 值         | 默认值 | 作用                                                                                           |
| ------------ | ------ | ---------- | ------ | ---------------------------------------------------------------------------------------------- |
| `registry`   | 是     | 注册表名称 | 无     | 要添加到的注册表，例如 `minecraft:item` 或 `minecraft:block`。只能添加到游戏自带的内置注册表中 |
| `script`     | 二选一 | 文本       | 无     | 要运行的内联 JavaScript                                                                        |
| `scriptFile` | 二选一 | 路径       | 无     | `scripts/` 下同一命名空间中、以 `.js` 结尾的路径                                               |

脚本在该注册表于所有模组完成自身注册之后开始接受注册时运行，且只运行一次。它获得两样东西：

- `registry` 只有一个方法 `register(name, object)`，会以 `name` 添加 `object`。
- `java(className)` 按完整类名返回一个 Java 类，使脚本能够构造该对象。每种脚本都能使用它，而不只是注册表脚本。类不存在时会以 `The class <name> was not found` 失败。

脚本拿不到 `rdpl`，因为此时还不存在世界。

以下情况下，`register` 会记录日志并跳过该对象，脚本继续运行：

- 对象不是该注册表所持有的类型：`is not a <type>, not registering it`
- 名称不是合法 id：`could not be registered: not a valid name`
- 名称不在资源包自己的命名空间中：`is not in the pack namespace <namespace>, not registering it`
- 名称已被占用：`is already registered in <registry>, skipping it`
- 注册表自身拒绝该对象：`could not be registered`

成功时记录 `Script <name> registered <id> in <registry>`。

以下情况下，RDPL 会记录条目并忽略它：

- 缺少 `registry`：`needs a registry`
- 条目没有脚本：`needs script or scriptFile`
- 脚本无法添加到该注册表：`the registry '<name>' is not a registry that scripts can add to, ignoring it`
- 没有任何模组提供该注册表：`no mod provides the registry '<name>', ignoring it`

脚本失败或超过时间限制后，会被关闭直到下次重新加载。

以这种方式注册的对象只拥有脚本赋予它的内容。方块或物品仍需要自己的模型、材质和语言条目。

### 任意定义中的脚本

许多定义在其函数键旁边可以带一个脚本，并且每次都使用同样的四个脚本键：

- `script`：直接写在 JSON 中的脚本文本。
- `scriptFile`：`scripts/` 下 `.js` 文件的路径，例如 `"scriptFile": "scripts/greet.js"`。`script` 与 `scriptFile` 二选一，不可同时给出。
- `args`：一个对象，其中的值由脚本以 `args` 读取。一个脚本可以服务于多个条目，每个条目使用各自的值。
- `include`：先运行的 `.js` 路径列表，与脚本处于同一作用域，因此它们的函数可供脚本使用。缺失的路径会记录一次 `Script <id> not found`。

这些键有两种形式。在对象形式中，接受函数 ID 的键同时也接受一个带有 `runs` 和脚本键的对象：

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

在扁平形式中，对象本身已经有它的函数键 `runs`（闸门到期则为 `function`），四个脚本键与它并列放在同一个对象中：

```json
{
  "runs": "mypack:greet",
  "scriptFile": "scripts/greet.js",
  "args": { "tier": 2 }
}
```

| 位置             | 键                                      | 形式 |
| ---------------- | --------------------------------------- | ---- |
| 对话             | `opens`、`closes`                       | 对象 |
| 工作订单         | `wins`                                  | 对象 |
| 世界模板设置     | `pregenRuns`、`resetRuns`               | 对象 |
| 袭击             | `starts`、`onWave`、`wins`、`loses`     | 对象 |
| 队伍             | `leadRuns`                              | 对象 |
| 棋类游戏结果     | `wins`、`loses`、`draws`                | 对象 |
| 牌组，每张牌一项 | `runs`                                  | 对象 |
| 暴露             | `onClear`，以及等级的 `onEnter`         | 对象 |
| 流体反应         | `function`                              | 对象 |
| 区域规则         | `enter`、`leave`                        | 对象 |
| 烟花             | `detonate`                              | 对象 |
| 生物等级文件     | `runs`                                  | 扁平 |
| 受伤规则文件     | `runs`                                  | 扁平 |
| 生成替换文件     | `runs`                                  | 扁平 |
| 时间表文件       | `runs`                                  | 扁平 |
| 食物多样性等级   | `runs`                                  | 扁平 |
| 实体阶段入口     | `runs` 和 `leaveRuns`，两者共用一个脚本 | 扁平 |
| 卡牌             | `runs`                                  | 扁平 |
| 对话回复         | `runs`                                  | 扁平 |
| 方块掉落规则     | `runs`                                  | 扁平 |
| 生物掉落条目     | `runs`                                  | 扁平 |
| 闸门到期         | `function`，位于 `onExpire` 内          | 扁平 |
| 包命令           | `runs`                                  | 扁平 |

当同时给出函数和脚本时，先运行函数，再运行脚本。卡牌、对话回复和闸门到期是例外：这里先运行脚本，而脚本返回 `"cancel"` 时函数不会运行。

卡牌、闸门、区域、合成规则、对话开始或回复、方块掉落、生物掉落或玩家战利品的 `when` 同样带有 `script` 成员，与其 JSON 键并列。脚本返回 true 或 false，只有返回 true 时条件才成立。对于生物掉落，`when` 判断的是生物，脚本将其作为 `entity` 读取。

返回 `"cancel"` 的脚本会在其触发器可以取消的事件中取消该事件：受伤规则（不造成伤害）、闸门到期（玩家在该次停留的剩余时间内保持原状）、卡牌、对话回复（被拒绝，并重新绘制该节点）、方块或生物掉落脚本（清空掉落物），以及合成规则（拒绝该次合成）。

脚本失败时视为没有变化，因此出错的脚本不会破坏其所在的定义。每次失败都会记录一条错误，包括脚本的堆栈跟踪，直到模组配置中设置的 `errorLogLimit`；之后该脚本的错误在下次重新加载前不再记录。重新加载会同时清空 `memory`、计划函数和已编译的脚本。

### 脚本文件的存放位置

所有脚本文件都位于资源包的 `scripts/` 文件夹下。事件条目放在 `scripts/events/` 中。`.js` 文件可以放在 `scripts/` 下的任何位置，`scriptFile` 的值是其在命名空间文件夹内的路径：`"scriptFile": "scripts/trophy_altar.js"` 读取的是 `<namespace>/scripts/trophy_altar.js`。

同样以 `script` 或 `scriptFile` 指定脚本的还有：

- 物品（见[物品](03-blocks-and-items-1.md#物品)）
- 配方替换文件（见[配方替换](04-crafting-loot-and-trade.md#配方替换)）
- 资源包命令（见[资源包命令](11-reference.md#资源包命令)）

物品脚本在玩家手持该物品右键时于服务器上运行。它获得 `rdpl`、`item`（该手中的物品堆叠）和 `hand`（字符串 `MAIN_HAND` 或 `OFF_HAND`）。结果为 `"cancel"` 时只会跳过该物品的 `cooldown`，右键动作本身不会被取消。

命令脚本获得 `rdpl`、`sender`（其方法见[资源包命令](11-reference.md#资源包命令)），以及每个参数对应的一个变量。

客户端脚本条目放在 `scripts/client/` 中，其 `.js` 文件与其他脚本一样位于 `scripts/` 下，并以同样的方式由 `scriptFile` 命名。它们由客户端而非服务器读取，是[客户端事件](#客户端事件)的一部分。HUD 文件也可以为某个部件指定脚本，参见[HUD 脚本](#hud-脚本)。F3+T 会重新加载它们：重新扫描资源包，清空已编译的脚本、失败计数、客户端 `memory()` 和已安排的函数，并重新读取文件。

### rdpl 对象

脚本通过 `rdpl` 与游戏交互。它的成员如下：

```js
if (rdpl.score("altar") < 3) { rdpl.setScore("altar", rdpl.score("altar") + 1); rdpl.actionbar("The altar hums"); } else { "cancel"; }
rdpl.data().set("reward", { name: "Vault", loot: [rdpl.stack("minecraft:diamond", 3)], tries: [1, 2] });
```

| 成员                                                 | 作用                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| ---------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `player`                                             | 玩家；事件没有玩家时为空                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `level`                                              | 世界                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `runCommand(command)`                                | 以玩家身份运行命令；没有玩家时，在世界出生点运行，权限等级为 2。成功时返回 true                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `give(item, count)`                                  | 给予玩家指定数量的物品                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `actionbar(text)`                                    | 在玩家的动作栏上显示文本。没有玩家时不做任何事                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `cooldown(item, time)`                               | 使该物品对玩家进入冷却，持续指定的时间，可以是刻数，也可以是 `"500ms"` 或 `"1.5s"` 这样的文本（见 `schedule`）。没有玩家时不做任何事。未知物品，或时间既不是数字也不是此类文本，都会抛出脚本错误，无论是否有玩家                                                                                                                                                                                                                                                                                                                                                                                             |
| `card(id, "key=value", ...)`                         | 以其参数向玩家显示一张卡片。卡片 ID 未知或没有玩家时返回 false，否则返回 true。不是 `key=value` 形式的参数会被忽略                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `schedule(time, function)`                           | 在指定时间之后运行该函数，且至少晚 1 刻。时间可以是刻数，也可以是数字加 `ms` 或 `s` 的文本，例如 `"500ms"` 或 `"0.3s"`，可以带小数。文本按每秒 20 刻计算并向上取整，因此 `"3s"` 为 60 刻，`"500ms"` 为 10 刻，`"0.3s"` 为 6 刻，`"1ms"` 为 1 刻。其他文本（如 `"junk"`）是脚本错误，记为 `Script <name> failed: A script gives the time "junk", which is neither a number of ticks nor text such as "500ms" or "1.5s", so nothing is done`，且不安排任何函数。最多同时等待 1000 个，超出的会被丢弃。重新加载或服务器停止时队列会被清空。由带玩家的事件安排的函数，若到期时该玩家已离线，则会被丢弃           |
| `data()`, `data(player)`, `teamData(name)`           | 带有 `get`、`set`、`has` 和 `remove` 的已保存数据存储。可存放文本、数字、true/false、对象、数组、物品堆叠和 NBT 复合标签，保存在世界存档中。`get` 返回的对象或数组是新的副本，修改后需再次 `set` 才能保存改动；物品堆叠取回时仍为物品堆叠。若值包含函数或其他 Java 对象、带有键 `rdpl_type` 的对象、自引用的对象、超过 16 层的嵌套，或保存后超过 64 KB，`set` 会抛出脚本错误，指明该键，并保留原值。数字保存为数字，不会变成字节。`data()` 为世界的存储，`data(player)` 为玩家的，`teamData(name)` 为队伍的。当世界没有存储时，`data()` 和 `teamData` 返回 `null`。没有玩家时，`data(player)` 会抛出脚本错误 |
| `stack(item, count)`, `stack(saved)`                 | 由 `minecraft:diamond` 这样的物品 ID 和数量创建物品堆叠，或由 `data()` 中保存的 NBT 复合标签等已保存的物品堆叠复合标签创建。未知物品、数量小于 1 或空的已保存复合标签会抛出脚本错误。本版本没有 `stack(item, count, meta)`，因为物品没有元数据：请直接写出物品本身，例如 `minecraft:white_wool`。该堆叠拥有物品堆叠的全部方法                                                                                                                                                                                                                                                                                |
| `clearData(scope)`                                   | 清空一个已保存的数据存储。范围为 `"world"`、脚本所针对玩家的 `"player"`，或 `"team:<name>"`。其他范围会抛出脚本错误                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `sync(name, value)`                                  | 为玩家设置同步值；事件没有玩家时则为世界设置。值必须是文本、数字或 true/false，其他值会抛出脚本错误。设置成功时返回 true；同步规则拒绝时返回 false（日志会说明原因）                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `syncTo(player, name, value)`                        | 同上，但为另一名玩家设置                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `syncAll(name, value)`                               | 同上，但为世界设置                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `unsync(name)`                                       | 移除玩家的值；事件没有玩家时移除世界的值。移除了值时返回 true                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `synced(name)`                                       | 读取同步值：依次为玩家自己的值、世界的值、默认值；事件没有玩家时，只检查世界的值，然后是默认值。都未设置时返回 `null`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `hasStage(tag)`, `addStage(tag)`, `removeStage(tag)` | 检查、添加或移除一个阶段：GameStages 阶段，或玩家身上的标签，取决于资源包的阶段提供者（见[资源包选项](02-how-packs-work.md#资源包选项)）。没有玩家时，`hasStage` 返回 false，另外两个不做任何事。资源包设置的标签在死亡后保留                                                                                                                                                                                                                                                                                                                                                                                |
| `teamMembers()`                                      | 玩家队伍中在线玩家的只读列表。没有玩家时为空                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `score(objective)`, `setScore(objective, value)`     | 读取或设置玩家在某计分板目标上的分数。没有玩家时，`score` 返回 0，`setScore` 不做任何事。对未知目标，`setScore` 会抛出脚本错误，无论是否有玩家                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `addScore(objective, points)`                        | 为玩家在包 `scores` 文件中的某个计分目标上增加分数，与击杀或卡牌的方式相同，因此 `individuals`、`teamTotals`、`ends` 和规则的维度都会生效，达到分数的一局会结束。对于没有包计分的目标、一局结束之后，或没有玩家时，不做任何事                                                                                                                                                                                                                                                                                                                                                                                |
| `hasAdvancement(id)`                                 | 玩家拥有该进度时为 true                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `rank(entity)`                                       | 实体所掷得的生物等级的键，如 `mypack:elite`；没有等级时为空字符串                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `hearts()`                                           | 玩家按心数规则计算的心数，如 `10`；没有玩家时为 `0`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `weight(player)`                                     | 玩家按物品重量规则计算的负重，与负重条的显示一致。未定义重量时返回 0；规则不计算的玩家（例如创造模式下的玩家，除非设置了 `creative`）同样返回 0                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `world.scan(player, match)`                          | 统计玩家物品栏及其中潜影盒里匹配的物品数量。`match` 为物品 ID、`#` 形式，或一个接收每个堆叠的函数                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `world.scanAt(x, y, z, match)`                       | 同上，针对该位置的容器方块                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `world.scanAt(who, match)`                           | 同上，针对实体的物品存储。`who` 为实体或其 UUID 的文本形式。实体未加载或没有存储时返回 0                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `world.capability(x, y, z, type)`                    | 该位置方块对 `"items"`、`"fluids"` 或 `"energy"` 的处理器。先以无面的方式询问方块，然后依次询问六个面。`"items"` 对任何普通库存方块同样有效。区块未加载、方块没有该处理器，或 `type` 为其他值时，返回 `null`                                                                                                                                                                                                                                                                                                                                                                                                 |
| `world.biome(x, y, z)`                               | 该位置的生物群系 ID，例如 `minecraft:plains`。位置未加载时返回 `null`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `world.nearest(kind, x, y, z)`                       | 该类型最近的结构，为带有 `x`、`y` 和 `z` 的对象，或 `null`。`kind` 是 RDPL 已放置的结构名称，与 `/rdpl goto` 接受的名称相同。它只读取 RDPL 已记录的位置，从不搜索世界；原版结构请使用 `/locate` 查找                                                                                                                                                                                                                                                                                                                                                                                                         |
| `world.dimension()`                                  | 世界维度特性的只读视图，包含 `beds`、`respawn`、`respawnDimension`、`spawning`、`nether`、`dayLength`、`environments`（生效的环境名称）和 `season`（季节名称，或 `null`）。没有定义的维度返回原版数值                                                                                                                                                                                                                                                                                                                                                                                                        |
| `environment(dimension)`                             | 该维度 ID 生效的环境名称，例如 `["default", "storm"]`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `season(dimension)`                                  | 该维度 ID 当前的季节名称；没有季节时返回 `null`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `claimAt(pos)`                                       | 该位置领地所有者的名称，否则为空字符串                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `world.placeStructure(template, x, y, z)`            | 在该位置放置一个结构模板。没有该模板时返回 false                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `world.summon(id, x, y, z, nbt)`                     | 在该位置生成一个实体，可带可选的 NBT。NBT 有误会抛出脚本错误（`Bad entity NBT`）。实体无法创建时返回 false。NBT 为空时，生物还会获得与 `/summon` 命令相同的生成设置                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `run(kind, id, args)`                                | 为玩家启动一张卡片、对话、闸门、命令、回合或区域。`args` 是由 `key` 和 `value` 配对组成的对象，卡片会接收它；其他类型忽略它。资源包中没有该 ID，或需要玩家而没有玩家时，返回 false 并记录原因。其他类型会记录 `A script runs the kind <kind>, which is not card, dialog, gate, command, round or zone, so nothing is started`，且不启动任何内容                                                                                                                                                                                                                                                              |
| `loot(table)`                                        | 在玩家的位置掷出该 ID 的战利品表，例如 `minecraft:chests/simple_dungeon`（没有玩家时在世界出生点），并以列表形式返回其中的物品堆叠                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `def(kind, id)`                                      | 返回该类定义已加载的 JSON，例如 `cards` 或 `dialogs`，仅供读取。对象已被冻结，因此请修改副本。对于未知类型、缺失或无效的文件，或没有脚本正在运行时，返回 `undefined` 并记录原因                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `emit(name, values)`                                 | 为 `scripts/events` 中指定了它的条目触发脚本事件 `pack:<name>`，并以 `values` 作为其绑定。其中任一条目取消该事件时返回 true，否则返回 false                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |

#### 客户端 rdpl 对象

客户端脚本获得的 `rdpl` 较小。服务器端的成员 `data`、`runCommand`、`give`、`summon` 和 `sync`，以及上表的其余部分，在客户端上都不存在，调用其中任何一个都会产生脚本错误，并指明该名称。

```js
if (rdpl.keyDown("key.keyboard.left.shift") && rdpl.synced("mana") < 5) { rdpl.actionbar("Low on mana"); }
rdpl.send("mypack:cast", { spell: "fire", power: 3 });
rdpl.schedule(40, function () { rdpl.sound("minecraft:block.note_block.pling"); });
```

| 成员                                | 作用                                                                                                              |
| ----------------------------------- | ----------------------------------------------------------------------------------------------------------------- |
| `player`, `level`                   | 客户端自身的玩家和世界，仅供读取。对于 `client_start` 和 `client_logout`，`player` 为 `null`                      |
| `synced(name)`                      | 服务器发送给该客户端的同步值，未设置时为 `null`                                                                   |
| `memory()`                          | 为整个客户端保留的一份映射，所有客户端脚本共享。重新加载以及离开世界时会将其清空                                  |
| `chat(text)`                        | 在聊天栏中打印一行，仅该玩家可见                                                                                  |
| `stage(tag)`                        | 客户端拥有该阶段时为 true，否则为 false                                                                           |
| `season()`                          | 服务器最后发送给该客户端的季节名称                                                                                |
| `weight()`                          | 服务器最后发送给该客户端的携带重量                                                                                |
| `keyDown(key)`                      | 该键被按住时为 true，名称与键位文件所用的相同，如 `key.keyboard.left.shift`。未知名称返回 false                   |
| `actionbar(text)`                   | 在动作栏上显示文本                                                                                                |
| `toast(title, text)`                | 显示带有该标题和文本的提示框                                                                                      |
| `sound(id)`                         | 以最大音量和正常音调播放该声音事件。未注册的 ID 会被记入日志，且不播放任何内容                                    |
| `send(name, values)`                | 向服务器发送消息，参见[来自客户端的消息](#来自客户端的消息)                                                       |
| `schedule(ticks, function)`         | 在该数量的客户端刻之后运行函数，且至少为 1 刻。接受与服务器 `schedule` 相同的时间。重新加载以及离开世界会清空队列 |
| `implement(interfaceName, methods)` | 与服务器端相同，用于需要监听器的 Java 类。调用在客户端线程上运行，受 5 毫秒限制                                   |

`java(className)` 与服务器端一样也可用。绘制相关的调用不在 `rdpl` 上：HUD 脚本通过 `draw` 获得它们，参见 [HUD 脚本](#hud-脚本)。

### 脚本可以触及的内容

事件脚本、物品脚本和计划函数可以使用 `java`，此外只能获得以下内容：

- `rdpl` 对象
- 事件交给它们的值（见事件类型表）
- 这些对象的方法所返回的内容

每个脚本都能使用 `java(className)`，无论其种类如何。它按完整类名返回对应的类，例如 `net.minecraft.world.item.Item`，使脚本可以调用其静态方法，或用 `new` 构造对象。游戏类路径上的任何类都可以通过这种方式加载，没有白名单，任何类都不会被拒绝，包括 `java.lang.Runtime` 和反射对象。若类尚未加载，调用会加载并初始化它。不是类的名称会失败，并提示 `The class <name> was not found`。若某个类依赖本侧不存在的类（例如在专用服务器上加载含有仅客户端类型的类），则会失败并提示 `The class <name> cannot be used on this side`，同时指出缺少的类，服务器照常运行。`Packages` 在任何脚本中都不存在。

`rdpl.implement(interfaceName, methods)` 返回一个实现了该全名接口的 Java 对象，使脚本可以把监听器交给需要它的 Java 类。`methods` 是一个对象，其函数属性即为接口的方法，例如 `rdpl.implement("some.mod.Listener", { onDone: function (source) { rdpl.setScore("done", 1); } })`。对该对象的调用会在服务器线程上运行对应的函数，并受与其他脚本运行相同的时间限制和刻预算约束。参数以脚本值的形式传给函数，函数的结果会转换为方法的返回类型。对象缺少的方法若接口有默认方法则运行默认方法，否则返回其返回类型的零值（0、false 或 null），并记录一行日志。`equals`、`hashCode` 和 `toString` 作用于对象本身。若调用来自服务器线程以外的任何线程，则不会运行脚本，返回零值，并记录一行日志。抛出错误的函数会像其他脚本失败一样被记录，调用返回零值。

### 限制

- 一次运行在 50 毫秒后停止，日志中的错误会指出该脚本。引擎每 10000 条指令检查一次时钟，因此一次运行可能会略微超出该限制。
- `try`/`catch` 无法让一次运行超过该限制而继续。
- 错误会按脚本的资源包路径记录到日志，绝不会使游戏崩溃。
- `every` 和过滤器会在脚本运行之前检查，因此不匹配的条目几乎没有开销。
- 脚本只编译一次，并缓存到 `/rdplserver reload` 为止。
- 客户端脚本每次运行在 5 毫秒后停止。它没有对应的设置，同样使用每 10000 条指令检查一次时钟的机制，因此可能会略微超出该限制。
- 连续三次失败或运行过久的脚本，会被关闭直到下次重新加载。一次正常运行会重新开始计数，且失败计入脚本本身，因此每次悬停都失败的 `tooltip` 脚本会在悬停三次后被关闭。在服务器端，`disableOnError` 决定哪些类别会这样处理。
- 被关闭或失败的客户端脚本，只会记录在客户端运行目录的 `logs/rdpl.log` 中，不会在聊天中通知任何人。
- 用 `rdpl.send` 发送的消息，JSON 最多 2048 字节，名称最多 96 个字符，服务器每个玩家每 `every` 刻接收一条。参见[来自客户端的消息](#来自客户端的消息)。

这些限制在配置的 `scripts` 类别中设置：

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

| 设置                    | 类型                      | 默认值  | 作用                                                                                                                                                                                                                                  |
| ----------------------- | ------------------------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `disableOnError`        | 事件类型的列表，或 `none` | 空      | 脚本失败或运行过久时，使其在下次重载前停用的事件类型。留空则保持默认值：除 `block_place`、`block_break`、`entity_hurt`、`entity_spawn`、`entity_despawn` 和 `player_login` 之外的所有类型。`none` 不停用任何脚本。 列表会替换默认集合 |
| `errorLogLimit`         | 整数，`0` 表示无上限      | `0`     | 日志为一个脚本记录的错误数量。达到上限时，会有一行提示该脚本已记录了这么多错误，之后的错误在下次重载前不再记录                                                                                                                        |
| `timeLimitMs`           | 毫秒，至少 1              | `50`    | 一次脚本运行在被停止前最多可以用的时间                                                                                                                                                                                                |
| `tickBudgetMs`          | 毫秒，`0` 表示无上限      | `0`     | 所有脚本在一个服务器刻内合计最多可以用的时间。若某次脚本运行要在此之后才开始，则等到下一刻；到期的计划函数则在队列中等待                                                                                                              |
| `maxScheduledPerScript` | 整数，`0` 表示无上限      | `0`     | 一个脚本同时等待中的计划函数数量上限。超出的会被丢弃                                                                                                                                                                                  |
| `respectClaims`         | `true` 或 `false`         | `false` | `true`：`placeStructure`、`summon`、位置形式的 `capability` 以及 `scanAt` 会拒绝脚本玩家不能建造的声明范围内的位置。没有玩家时，任何声明都会拒绝。`false`：忽略声明                                                                   |
| `stopOnCancel`          | `true` 或 `false`         | `true`  | `true`：`mod_event` 或 hook 条目在第一次取消时停止其事件。`false`：其余条目仍会运行。其他所有事件始终在第一次取消时停止                                                                                                               |

## 控制层

*控制*

所有会阻止或改变生成的内容都被分成组，每组在配置的 `control` 类别中有一个键，可取三个值：

| 值        | 含义                                             |
| --------- | ------------------------------------------------ |
| `default` | 由资源包决定。本模组自身的默认值补足未设置的部分 |
| `global`  | 资源包的相应部分被忽略，使用本模组自身的默认值   |
| `off`     | 该组被完全禁用，任何资源包都无法启用它           |

这些组是 `ores`、`generators`、`biomes`、`structures`、`spawning`、`bedrock`、`voidWorld`、`recipes`、`terrain`、`replacements`、`villages`、`entities`、`chunks`、`blastPlaster`、`ownership`、`claims`、`commands` 和 `server`。

设置按 **生物群系部分 → 世界模板 → 默认值** 的顺序解析。配置只决定谁优先，设置本身写在世界模板的 `settings` 块中。旧版本也会从配置中读取它们：配置中留下的值会被忽略，因此请把它移到世界模板中：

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

某组的 control 为 `default` 时，这些设置生效；为 `global` 时被忽略，并使用默认值；为 `off` 时，无论任何资源包怎么写，整个组都不起作用。模板中写了但没有任何东西读取的键，会在日志中警告一次，`biomes` 部分中不属于村庄设置的键也一样。

配置文件是 `config/resourcedatapackloader-common.toml`。下面每个标注为 **仅限配置** 的键在其中都使用相同的名称，位于各自的类别下，列表写成游戏配置格式所用的 TOML 列表。

## 各分组的作用

*控制*

下面的每项设置都通过其所在的组读取，因此该组的 `control` 键决定是否读取资源包的值。资源包可以设置的项，会以相同的名称出现在世界模板的 `settings` 块中；标注为 **仅限配置** 的项只从配置中读取，资源包写了会被警告并忽略。

### 矿石

*各分组的作用*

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

`control.ores` 决定这一组。按模组和矿石类型阻止矿石生成。

| 设置                             | 类型            | 默认值          | 作用                                                                                                                                                                                                                                                                                                                                |
| -------------------------------- | --------------- | --------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `blockOres`                      | 布尔值          | `false`         | `true`：阻止所有模组以及 Minecraft 本身生成矿石。只有 oreWhitelist 中的模组仍会生成。矿石是指基于游戏的矿石或散布矿石特征构建的放置特征，也就是 1.12.2 为其触发矿石事件的那些，涵盖 Minecraft 和大多数模组的矿石、泥土、沙砾和各种石头。资源包自己的世界生成条目绝不会被阻止，无论是 blockOres 还是 oreTypes。`false`：矿石照常生成 |
| `logBlockedOres`                 | 布尔值          | `true`          | `true`：每个模组和矿石类型第一次被拒之门外时记入日志。`false`：不记录任何内容                                                                                                                                                                                                                                                       |
| `oreWhitelist`                   | 模组 id 列表    | `["minecraft"]` | `blockOres` 为 `true` 时仍允许生成矿石的模组                                                                                                                                                                                                                                                                                        |
| `prospectItems`                  | 列表            | 空              | 用来勘探矿脉状世界生成条目的物品，潜行的玩家用其破坏方块时触发，写作 item=entry\|entry[,以区块计的半径] 或 item=*[,半径]，例如 minecraft:compass=iron_vein\|coal_seam 或 mypack:rod=*,12。读数会给出矿石名称和一个罗盘方位                                                                                                          |
| `prospectItemsAreBlacklist`      | 布尔值          | `false`         | `true`：每个物品的列表是它不读取的条目。`false`：每个物品的列表是它读取的条目                                                                                                                                                                                                                                                       |
| `prospectDrops`                  | 布尔值          | `false`         | `true`：在勘探模式下破坏的方块仍会掉落并给予经验。`false`：样本被消耗掉                                                                                                                                                                                                                                                             |
| `prospectSlow`                   | 整数，1 到 100  | `2`             | 手持带标记物品的潜行玩家破坏一个方块要花多少倍的时间。`1` 为正常速度                                                                                                                                                                                                                                                                |
| `prospectWear`                   | 整数，2 到 1000 | `2`             | 一次勘探破坏对工具造成正常磨损的多少倍。`2`，即两倍，是允许的最小值，没有耐久度的物品不付出代价                                                                                                                                                                                                                                     |
| `oreTypes`                       | 列表            | 空              | 本设置适用的矿石类型，无论由谁生成、白名单如何规定。已知类型：COAL、IRON、COPPER、GOLD、REDSTONE、DIAMOND、LAPIS、EMERALD、QUARTZ、DIRT、GRAVEL、DIORITE、GRANITE、ANDESITE、TUFF、CLAY、SILVERFISH，其他任何矿石用 CUSTOM                                                                                                          |
| `oreTypesAreBlacklist`           | 布尔值          | `true`          | `true`：`oreTypes` 中的类型被阻止。`false`：只有这些类型会生成                                                                                                                                                                                                                                                                      |
| `blockOreDimensions`             | 列表            | 空              | 矿石阻止适用的维度，留空表示每一个。范围之外的维度完全不受影响，因此主世界仍被阻止时，其他模组的矿石仍会在那里生成                                                                                                                                                                                                                  |
| `blockOreDimensionsAreBlacklist` | 布尔值          | `false`         | `true`：所列维度是被放过的那些。`false`：阻止只适用于所列维度                                                                                                                                                                                                                                                                       |

### 生物群系

*各分组的作用*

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

`control.biomes` 决定这一组。按模组和名称阻止生物群系，以及用什么来替代它们。

| 设置                               | 类型         | 默认值                    | 作用                                                                                                                                                                                                                                                                             |
| ---------------------------------- | ------------ | ------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `logBlockedBiomes`                 | 布尔值       | `true`                    | `true`：按模组统计并记录哪些生物群系被阻止。`false`：不记录此类统计                                                                                                                                                                                                              |
| `blockBiomes`                      | 布尔值       | `false`                   | `true`：阻止除 biomeWhitelist 中的模组之外的所有生物群系生成。被阻止的生物群系变成虚空生物群系，或世界模板的 roles 和 fallback 所指定的生物群系。当世界模板为虚空、没有 roles 且默认为虚空时，阻止所有生物群系会使 voidWorldDimensions 成为虚空世界。`false`：不阻止任何生物群系 |
| `biomeWhitelist`                   | 模组 id 列表 | `["minecraft"]`           | `blockBiomes` 为 `true` 时，其生物群系仍会生成的模组。资源包的生物群系使用该资源包的命名空间                                                                                                                                                                                     |
| `biomeNames`                       | 列表         | 空                        | 本设置适用的生物群系，按 id（如 minecraft:birch_forest）或按游戏显示的名称（如 Birch Forest）。作为黑名单时，无论归谁所有都会被阻止。作为白名单时，所列生物群系在 `blockBiomes` 为 `true` 时仍需要它的模组位于 biomeWhitelist 中                                                 |
| `biomeNamesAreBlacklist`           | 布尔值       | `true`                    | `true`：`biomeNames` 中的名称被阻止。`false`：只有这些名称会生成                                                                                                                                                                                                                 |
| `blockBiomeDimensions`             | 列表         | `["minecraft:overworld"]` | 生物群系阻止适用的维度。留空表示每一个                                                                                                                                                                                                                                           |
| `blockBiomeDimensionsAreBlacklist` | 布尔值       | `false`                   | `true`：阻止会跳过所列维度。`false`：只对它们生效                                                                                                                                                                                                                                |

`biomeNames`、`biomeWhitelist` 和 `flatBedrockBiomes` 除普通名称外，还接受模式条目和组合条目。下面的例子阻止恶地，以及注册名以 `ocean` 结尾的每个生物群系，还有名称中含 `ocean` 且为深海或冷海的每个生物群系：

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

| 条目                     | 匹配                                                                                                                                   |
| ------------------------ | -------------------------------------------------------------------------------------------------------------------------------------- |
| `"name"`                 | 友好名称或完整的注册名，不区分大小写                                                                                                   |
| `"#tag"`                 | 位于生物群系标签中的生物群系，如 `#minecraft:is_ocean`，或生物群系类型词，如 `#ocean`。不适用于 `biomeWhitelist`                       |
| `{"regex": "<pattern>"}` | 完整注册名（如 `minecraft:deep_ocean`）与整个模式相匹配的生物群系。在 `biomeWhitelist` 中，该条目测试的是生物群系本身，而不是其模组 id |
| `{"and": [<entries>]}`   | 内部每个条目都匹配的生物群系                                                                                                           |
| `{"or": [<entries>]}`    | 内部至少一个条目匹配的生物群系                                                                                                         |

`and` 或 `or` 内部的条目可以是普通名称，也可以是另一个对象。无效的正则表达式会连同文件、列表和模式一起记入日志，并忽略其条目。不匹配任何已注册生物群系的模式同样会被记入日志。完整的表格见参考页。

#### 按生物群系的地物与湖泊

*各分组的作用*

**生物群系条目可以移除世界地物并添加湖泊。** `settings` 内的 `biomes` 对象为每个生物群系接受一个条目，以其 id 或友好名称指定。`remove_features` 列出在该条目所指定的生物群系中不再生成的地物。`lakes` 会在其中添加由所选方块构成的湖泊。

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

| 键                | 类型    | 默认值 | 作用                                                                                                                                                  |
| ----------------- | ------- | ------ | ----------------------------------------------------------------------------------------------------------------------------------------------------- |
| `remove_features` | id 列表 | 无     | 在该条目所指定的生物群系中不再生成的放置特征，按 id 指定，如 `minecraft:trees_plains`。游戏、模组或资源包中没有对应放置特征的 id 会记入日志一次并忽略 |
| `lakes`           | 对象    | 无     | 在该条目所指定的生物群系中，作为其自身的放置特征添加由 `block` 构成的湖泊。岩浆湖位于地下，其他任何方块的湖位于地表                                   |
| `lakes.block`     | 方块 id | 无     | 湖泊所填充的方块，`minecraft:water`、`minecraft:lava` 或其他任何方块。必填                                                                            |
| `lakes.chance`    | 整数    | `4`    | 每这么多个区块中有一个会生成湖泊。`1` 表示每个区块都生成。不是 1 或更大整数的值会记入日志，并改用 `4`                                                 |

### 生成器

*各分组的作用*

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

`control.generators` 决定这一组。按模组及其生成的内容，阻止其他模组的世界生成。生成器是一个放置特征，归其 id 的命名空间所有；Minecraft 自己的特征、本模组的特征以及资源包的世界生成条目绝不会被阻止。

| 设置                                   | 类型                     | 默认值                    | 作用                                                                                                                                                                                                                               |
| -------------------------------------- | ------------------------ | ------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `blockWorldGenerators`                 | 布尔值                   | `false`                   | `true`：阻止所有模组通过其自己的放置特征进行生成，模组就是这样添加史莱姆岛、洞穴水晶之类的东西。只有 generatorWhitelist 中的模组仍会生成。`false`：不阻止任何生成器                                                                |
| `generatorWhitelist`                   | 模组 id 列表             | `["minecraft"]`           | `blockWorldGenerators` 为 `true` 时仍允许生成的模组                                                                                                                                                                                |
| `blockedGenerators`                    | 模组 id 或 id 片段的列表 | 空                        | 直接被阻止的个别生成器，无论白名单如何规定，按模组 id 或放置特征 id 的一部分指定                                                                                                                                                   |
| `blockGeneratorDimensions`             | 列表                     | `["minecraft:overworld"]` | 生成器阻止适用的维度。留空表示每一个                                                                                                                                                                                               |
| `blockGeneratorDimensionsAreBlacklist` | 布尔值                   | `false`                   | `true`：阻止会跳过所列维度。`false`：只对它们生效                                                                                                                                                                                  |
| `generatorTypes`                       | 列表                     | 空                        | 本设置适用的类型，无论生成器归谁所有、白名单如何规定：`ores`、`structures`、`flora`、`lakes`、`terrain`，或 `unknown` 表示没有任何词匹配的生成器。类型取自特征 id 中的词，因此 `crystal_ore` 是 ores，`slime_island` 是 structures |
| `generatorTypesAreBlacklist`           | 布尔值                   | `true`                    | `true`：`generatorTypes` 中的类型被阻止。`false`：只有这些类型会生成                                                                                                                                                               |
| `generatorTypeMap`                     | `pattern=type` 的列表    | 空                        | 为 id 无法说明其类型的生成器指定类型，pattern 是模组 id 或特征 id 的一部分，例如 mymod=ores。映射条目先于内置的词检查，因此它们也能纠正内置词语判断错误的生成器                                                                    |
| `logBlockedGenerators`                 | 布尔值                   | `true`                    | `true`：每个生成器第一次被阻止时，连同赋予它的类型一起记入日志。`/rdplserver generators` 按模组和类型显示累计总数。`false`：不为它写入日志行                                                                                       |

### 替换

*各分组的作用*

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

`control.replacements` 决定这一组。对已经存在的区块进行方块替换。

| 设置                                     | 类型                | 默认值  | 作用                                                                                                                                                                                                    |
| ---------------------------------------- | ------------------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `blockReplacements`                      | 列表                | 空      | 区块加载时被换出的方块，写作 block=block，两侧都可带可选的状态，例如 minecraft:andesite=minecraft:stone 或 minecraft:oak_log[axis=y]=minecraft:spruce_log[axis=y]。每个区块只处理一次，新区块也包括在内 |
| `blockReplacementDimensions`             | 列表                | 空      | 本设置适用的维度。留空表示每一个                                                                                                                                                                        |
| `blockReplacementDimensionsAreBlacklist` | 布尔值              | `false` | `true`：替换会跳过所列维度。`false`：只对它们生效                                                                                                                                                       |
| `blockReplacementMinHeight`              | 整数，-2032 到 2031 | `-64`   | 查找的最低 y                                                                                                                                                                                            |
| `blockReplacementMaxHeight`              | 整数，-2032 到 2031 | `319`   | 查找的最高 y                                                                                                                                                                                            |
| `blockReplacementKey`                    | 字符串              | `0000`  | 更改它，每个区块都会重新经历一次替换                                                                                                                                                                    |
| `logBlockReplacements`                   | 布尔值              | `true`  | `true`：每次替换第一次发生时记入日志，世界追赶完成时再记一个总数。`false`：不为它记录任何内容                                                                                                           |

### 村庄与城市

*各分组的作用*

`control.villages` 决定这一组。资源包所铺设的城市和村庄街道：它们的形状、装饰、桥梁、隧道、铁轨、地块和广场。

#### 村庄道路

*村庄与城市*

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

**混合方块。** 有些方块设置接受一个混合，而不是单个方块：方块之间用逗号隔开，每个方块后面跟一个空格和一个权重，如 `"minecraft:stone_bricks 3, minecraft:cobblestone 1"`。没有权重的方块计一次。每放置一个方块，都会根据世界种子和它所在的位置对混合进行抽取，因此同一个世界总会建出相同的图案。接受混合的设置有 `villagePathVergeBlock`、`villagePathVergeWaterBlock`、`villagePathTunnelBlock`、`villagePathBridgeFrameBlock`、`villagePathBridgeFrameTopBlock`、`villageRailTunnelBlock`、`villageRailDeckBlock`、`villageRailSupportBlock`、`villageRailBarrierBlock`、`villageRailBridgeFrameBlock`、`villageRailBridgeFrameTopBlock`、`villageSubwayTunnelBlock`、`villageSubwayPlatformBlock`、`villageSubwayRailingBlock`、`villageSubwayBenchEndBlock` 和 `villageSewerMossBlock`。其他所有方块设置在各处都只使用混合中的第一个方块。

| 设置                       | 类型                 | 默认值                 | 作用                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| -------------------------- | -------------------- | ---------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villagePathBlock`         | 文本                 | 空                     | terrainAdaptation 铺设城市道路时的路面。留空则保留生物群系本来会使用的方块：沙子上用砂岩，恶地上用陶瓦，泥土上用土径                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `villagePathExtraWidth`    | 整数，0 或更大       | `0`                    | terrainAdaptation 铺设道路时，每侧在通常的 3 格之外额外增加的道路宽度。这会加宽街道本身，因此街道之间的街区会从宽路旁退后                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `villageBlockSizes`        | `size=weight` 的列表 | 空                     | 城市平行街道之间的街区有多深，根据广场位置为每个街区群抽取一次。留空则把每个街区都设为资源包所带最大地块的大小                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `villageCitySpacing`       | 整数，0 到 256       | `16`                   | 城市街区群之间的播种间隔，以街区群为单位，街区群的大小由地块决定（最大地块的两倍，加上一个广场和两侧各一条街道，向上取整到 16 格，至少 96）：每个这么多街区群组成的方格中有一个携带城市，为 1 时每个街区群都是城市，即一个中心有井的广场，以及从中伸出、与下一个街区群的街道相接的街道。0 表示不播种任何城市。资源包没有设置它时，由 `structureSpacing` 的 villages=chunks 来设置，至少 9 个区块。每个方格把城市建在它最平坦的街区群上，高低差不超过 10 格，位于村庄生物群系中（由 `structureBiomes` 的 villages= 选择），且不在林地府邸可能起始之处；`structureSeparation`、`structureMinDistanceFromSpawn` 和 `structureMost` 的 villages= 让城市彼此保持距离，就像它们对村庄所做的那样，`structureAt` 的 villages=x,z 则只在它所固定的位置建立城市。城市只会向其第一口井附近范围内、地面起伏不超过 6 格且高于水位线的街区群扩展，地块和井合计不超过两个的城市不会被建造 |
| `villagePathAlleyBlock`    | 方块                 | 空                     | 小巷的路面，小巷是窄到无法容纳线条和人行道的道路。小巷穿行于其所连接街道的人行道之间，自身没有人行道，且在与街道相接处不会画出人行横道。留空则用道路方块铺设小巷                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `villagePathAlleyChance`   | 整数，0 或更大       | `0`                    | 一条街道被铺成小巷而不是全宽的百分比概率。0 表示不铺设小巷                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `villagePathMinimumWidth`  | 整数，0 或更大       | `0`                    | 允许的最窄街道。会被铺得比这更窄的街道根本不铺，街区群围绕这个缺口布局。0 表示从不拒绝                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `villagePathFlatRun`       | 整数，0 或更大       | `6`                    | 街道每保持一个坡度至少这么多格才升降一级，以世界坐标为锚，使各段之间保持一致。0 或 1 允许街道每格升降一次                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `villagePlotsLeast`        | 整数，0 或更大       | `0`                    | 城市要扩展到多少个地块：围绕其中心一圈一圈地添加街区群，直到它们至少容纳这么多个，但绝不超过 villagePlotsMost。0 表示只铺设中心街区群                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `villagePlotsMost`         | 整数，0 或更大       | `0`                    | 城市最多可以容纳多少个地块：扩展会在将超过它的那个街区群之前停止，任何街区群都不会再安置更多，而达到该数目的街区群会省去没有地块正对着的小巷。0 表示不设上限                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `villagePlotsBackRow`      | 布尔值               | `true`                 | `true`：村庄扩展完成后，第二轮会在每个正对着街道的地块正后方安置一个地块，朝向它，使用相同的抽取和相同的空间测试，这样两条街道之间街区的内部会被建满，而不是空着。`false`：两条街道之间街区的内部保持空着                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `villageTieStreets`        | 布尔值               | `true`                 | `true`：无法把街道扩展到既有村庄的街区群，会铺设一条笔直的连接街道，通向与它对齐的最近的街道。`false`：这样的街区群会被拆回                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `villageLayout`            | 文本                 | 空                     | 取代街区群规划而铺设的城市地图，命名形如 mypack:downtown，从该资源包的 citymaps 文件夹读取。留空则照常规划街区群                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `villagePathCenterBlock`   | 方块                 | 空                     | 道路正中的一条中线。留空则不画                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `villagePathCenterDash`    | 整数，0 或更大       | `0`                    | 让该线呈虚线：N 格线，然后 1 格路面。以世界坐标为锚，因此一段道路的虚线会延续到下一段。`0` 表示保持实线                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `villagePathLineBlock`     | 方块                 | 空                     | 道路与人行道之间的边线。留空则不画                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `villagePathSidewalkBlock` | 方块                 | 空                     | 人行道，与道路齐平，铺在边线之外。留空则不铺                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `villagePathSidewalkWidth` | 整数，0 或更大       | `2`                    | 每条人行道多宽，在设置了 `villagePathSidewalkBlock` 之后生效                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `villagePathLampBlock`     | 文本                 | `minecraft:oak_fence`  | 街边灯柱所用的方块，在路缘上堆叠 villagePathLampHeight 高。街道或小巷的每一端各立一根，另一条街道与之相接处立一根，其间每隔 7 到 12 格立一根，立在较低的一侧，只有较低一侧没有空间时才立在另一侧，死胡同的边缘则围成一圈。桥上、隧道中以及距门两格以内都不立。留空则不立灯柱                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `villagePathLampHeight`    | 整数，1 或更大       | `3`                    | 灯柱在灯头之前有几格高                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `villagePathLampTopBlock`  | 方块                 | `minecraft:black_wool` | 柱顶的灯头。留空则让它光秃秃的                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `villagePathLampSideBlock` | 方块                 | `minecraft:torch`      | 挂在灯头两侧、朝外的光源。留空则不挂                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `villagePathLampStructure` | 文本                 | 空                     | 作为整根灯柱放置的结构文件，取代堆叠那三种灯柱方块，命名形如 `mypack:street_lamp`，从该资源包的 `structures` 文件夹读取。它以灯位为中心，最低一层位于路缘上，它所放置的方块被锁定，不会被其他东西覆盖。留空则堆叠方块                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `villageWellStructure`     | 列表                 | 空                     | 作为每个广场中心装饰放置的结构文件，每行一个带权重的条目，写作 name=weight，如 mypack:plaza_spire=3，每个广场抽取一次。它以一个六格见方、清理并以 villagePathBlock 铺平的区域为中心，其最低一层位于该地面上。留空、空份额，或结构无法加载时，会在那里建造游戏自己的井。不是 name=weight 写法的条目会被忽略                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `villagePathDeadEnds`      | 列表                 | 空                     | 断头街道如何封口，每行一个条目，按每个尽头分别抽取：sidewalk 用人行道方块铺满尽头那一排，barrier 沿它立起 villagePathBridgeBarrierBlock，高 villagePathBridgeBarrierHeight；其他任何条目都被忽略。它们只封没有长出死胡同的尽头，没有设置方块的样式会退出抽取，小巷的尽头只采用 barrier。留空则让这类尽头敞开                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `villagePathIntersects`    | 列表                 | 空                     | 画在路口的设计，按注册表键命名，取自资源包的 `<namespace>/pathintersects/`。一个条目让每个路口都画得一样；多个条目则按权重为每个路口挑选                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |

**路口设计。** `villagePathIntersects` 指定资源包附带的文件，每个文件都是一幅小图，描绘道路相交处要画什么，以单个字符组成的行来绘制，一个字符对应一个方块。

`<namespace>/pathintersects/*.json`

文件的路径就是该设计的注册键，`villagePathIntersects` 随后用它来指定设计。

```json
{
  "name": "Crosswalk",
  "weight": 3,
  "legend": { "w": "minecraft:quartz_block", "y": "minecraft:yellow_wool" },
  "mouth": ["wwww", "....", "wwww"],
  "corner": ["yy.", "y..", "..."]
}
```

| 键       | 值                   | 默认值 | 作用                                                                                                                               |
| -------- | -------------------- | ------ | ---------------------------------------------------------------------------------------------------------------------------------- |
| `name`   | 字符串               | 文件名 | 设计的标签，不影响它的绘制方式                                                                                                     |
| `weight` | 整数，1 及以上       | `1`    | 列出多个设计时，该设计在路口中所占的份额                                                                                           |
| `legend` | 单个字符到方块的对象 | 无     | 行中除下列角色字符之外还可使用的字符。已经是角色字符的字符会被拒绝，并记入一行日志                                                 |
| `mouth`  | 字符串列表           | 无     | 画在每个入口上的行，位于相交道路之外。第一行最靠近路口，其余的向外延伸。字符沿道路横向排列，若某行比道路宽度短则重复               |
| `corner` | 字符串列表           | 无     | 画在路口内部的行。第一行最靠近相交道路的边缘，而在一行之中，第一个字符最靠近道路自身的边缘，向内依次排列。图案未覆盖的格子保持不变 |

有五个字符是角色而不是方块，因此它们会跟随道路已有的装饰：`r` 是路面，`l` 是边线，`s` 是人行道，`.` 让方块完全保持原样，`c` 为保留字符，画成路面。资源包从未设置其方块的角色会回退为路面，而任何其他字符都会在 `legend` 中查找，同样回退为路面。既没有 `mouth` 也没有 `corner` 的设计会被丢弃，并记入一行日志。

路口采用哪个设计，由世界种子和路口自身的位置算出，因此同一个世界总是画出同样的路口。设计只在三条或更多街道相交处绘制，即路口或水井广场；两条街道相交只会呈现为一个普通的弯角。

#### 村庄桥梁与码头

*村庄与城市*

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

| 设置                             | 类型           | 默认值                                     | 作用                                                                                                                                                                                                                                                               |
| -------------------------------- | -------------- | ------------------------------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `villagePathSupportBlock`        | 文本           | 空                                         | 地面为裸露岩石之处的路面本身，以及水上街道之下的桥墩和桥腿。留空则保留原版的沙砾，沙漠城市用砂岩                                                                                                                                                                   |
| `villagePathBridgeBlock`         | 文本           | 空                                         | 街道或码头跨水所用的方块。留空则用村庄木材的木板铺面：热带草原村庄用金合欢，针叶林村庄用云杉，其他地方用橡木                                                                                                                                                       |
| `villagePathBridgeSidewalkBlock` | 方块           | 空                                         | 道路跨水处人行道的铺面。留空则让正常的人行道方块延伸过去                                                                                                                                                                                                           |
| `villagePathBridgeBarrierBlock`  | 方块           | 空                                         | 沿桥面两侧边缘堆叠的护栏。桥面落在地面上之处不设。留空则不建                                                                                                                                                                                                       |
| `villagePathBridgeBarrierHeight` | 整数，1 或更大 | `1`                                        | 这些护栏有几格高                                                                                                                                                                                                                                                   |
| `villagePathBridgeDrop`          | 整数，0 或更大 | `0`                                        | 道路的坡面必须离地多高，其下的落差才会被架桥跨过，而不是被填实。`0` 让道路贴着地面：它们只跨水，别的不跨。`3` 是铁路栈桥所遵循的规则。这会改变坡面，而不只是装饰                                                                                                   |
| `villagePathVergeBlock`          | 文本           | 空                                         | 城市必须造地之处，街道旁和地块下的地面所填的方块：地块之间的沟槽，以及跨越缺口通向街道的填土，该处的街道若是桥，则改用 villagePathBridgeBlock 铺面。留空则跟随其所在的地面：沙子、陶瓦、沙砾，或在本来会是泥土之处用顶部带草的泥土                                 |
| `villagePathVergeWaterBlock`     | 方块           | `minecraft:oak_planks`                     | 该填土位于水上时变成什么，这样延伸到湖上的路肩就不会是一根泥土柱。它也会装饰留在水上的石质门阶                                                                                                                                                                     |
| `villagePathBridgeFrameBlock`    | 方块           | 空                                         | 长桥上方的框架：桥面每侧一根立柱，顶上一根横梁。每个框架都带有一个向下通到桥面下地面的桥墩，其所在那一排不竖灯柱。留空则不建                                                                                                                                       |
| `villagePathBridgeFrameTopBlock` | 方块           | 空                                         | 该框架顶上的横梁。留空则使用 `villagePathBridgeFrameBlock`                                                                                                                                                                                                         |
| `villagePathBridgeFrameHeight`   | 整数，1 或更大 | `4`                                        | 框架在桥面上方留出多少格净空，横梁位于其上一格                                                                                                                                                                                                                     |
| `villagePathBridgeFrameRun`      | 整数，1 或更大 | `24`                                       | 桥长到足以容纳多个框架时，框架间隔多少排。它们围绕桥跨段的中点对称分布                                                                                                                                                                                             |
| `villagePathBridgeFrameLeast`    | 整数，1 或更大 | `24`                                       | 能得到框架的最短桥跨段。更短的桥保持朴素                                                                                                                                                                                                                           |
| `villagePathPiers`               | 列表           | 空                                         | 在水上断头的街道所用的码头样式：架桥的尾段变成码头，而不是一座通向虚无的桥。样式有 railed、pilings 和 boardwalk；多个条目则每个码头抽取一个。留空则让这样的尾段保持为普通桥                                                                                        |
| `villagePathPierCargo`           | 列表           | 空                                         | 摆在码头栏杆内侧的货物，写作 block=weight 条目，block=weight,height 表示堆叠，或 empty=weight 表示留空的份额。方块可以在方括号中带上状态，带朝向的方块会转向码头的中间。不在 1 到 8 之间的高度按一格堆放。其余每一排在每一侧都对列表进行抽取。留空则让码头光秃秃的 |
| `villagePathPierLoot`            | 文本           | `resourcedatapackloader:chests/pier_cargo` | 有物品栏的货物方块用来填充的战利品表，在第一次被打开时抽取。资源包可以在该名称下提供自己的战利品表来替换内置的那张。留空则让它们保持为空                                                                                                                           |

#### 村庄隧道

*村庄与城市*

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

| 设置                          | 类型           | 默认值 | 作用                                                                                                                                                                                                                 |
| ----------------------------- | -------------- | ------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villagePathTunnelBlock`      | 文本           | 空     | 街道穿山而过、而不是把山劈开之处，用来衬砌街道的方块：隧道两侧的墙以及其上的顶。留空则不凿隧道，让街道爬上山去                                                                                                       |
| `villagePathTunnelDepth`      | 整数，1 或更大 | `10`   | 路面之上要有多厚的土层，一段路才会被凿穿而不是劈开。埋得这么深、持续十二排或更多的隆起会被保持水平并凿穿，其较浅的引道则被劈开；较短的土包仍像以前一样被劈开。只有在 `villagePathTunnelBlock` 指定了方块之后才起作用 |
| `villagePathTunnelLightBlock` | 方块           | 空     | 沿隧道顶部中线嵌入的光源。留空则不设光                                                                                                                                                                               |
| `villagePathTunnelLightRun`   | 整数，1 或更大 | `8`    | 这些光源相隔多少格。以世界坐标为锚，因此一段道路的光源会延续到下一段；短得够不到其中某个位置的隧道，只在正中点亮一次                                                                                                 |

#### 村庄下水道

*村庄与城市*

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

| 设置                       | 类型           | 默认值            | 作用                                                                                                                                                                                                                                                        |
| -------------------------- | -------------- | ----------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villageSewerBlock`        | 方块名称       | 空                | 村庄街道和小巷之下的下水道所用的衬砌方块：它的地面、两侧的墙和顶。留空则不挖下水道                                                                                                                                                                          |
| `villageSewerDepth`        | 整数，4 或更大 | `8`               | 下水道地面位于街道自身路面之下多深。下水道跟随它所在的街道，因此爬升的街道带着爬升的下水道。需要 `villageSewerBlock`                                                                                                                                        |
| `villageSewerHeight`       | 整数，2 或更大 | `3`               | 步道上方有多少格净空                                                                                                                                                                                                                                        |
| `villageSewerWidth`        | 整数，3 或更大 | `5`               | 下水道有多宽，横向计算，包括两侧的墙。偶数会被向上取整，使水道保持居中                                                                                                                                                                                      |
| `villageSewerWaterBlock`   | 方块名称       | `minecraft:water` | 填满中间水道的东西。留空则让水道保持干燥                                                                                                                                                                                                                    |
| `villageSewerWalkBlock`    | 方块名称       | 空                | 水道两侧步道的铺面。留空则在衬砌方块上行走                                                                                                                                                                                                                  |
| `villageSewerLightBlock`   | 方块名称       | 空                | 作为光源嵌入水道上方顶部的方块。留空则不设光                                                                                                                                                                                                                |
| `villageSewerLightRun`     | 整数，1 或更大 | `8`               | 这些光源相隔多少格。以世界坐标为锚，因此一段道路的光源会延续到下一段                                                                                                                                                                                        |
| `villageSewerLadderBlock`  | 文本           | 空                | 检修井竖井用来攀爬的方块，从街道沿竖井一路设置到下水道顶部。留空则让竖井敞开                                                                                                                                                                                |
| `villageSewerCoverBlock`   | 方块名称       | 空                | 盖住检修井的方块，与东西向街道的路面齐平设置，设在街道或小巷与之相接之处，以及该街道穿过下水道环路的广场上。通常选用木活板门：铁活板门接受红石信号而玩家无法徒手打开，这会把下水道对他们关闭。留空则让井口敞开                                              |
| `villageSewerMossBlock`    | 方块名称       | 空                | 在衬砌中这里那里混入的第二种方块，例如在普通石头中混入苔石。留空则全程只用一种方块衬砌下水道                                                                                                                                                                |
| `villageSewerMossChance`   | 0 到 100       | `25`              | 衬砌方块中有百分之几会变成那第二种方块。根据世界种子对每个方块位置抽取，因此同一条下水道总会得到相同的结果                                                                                                                                                  |
| `villageSewerVineBlock`    | 方块名称       | 空                | 这里那里挂在下水道墙壁内侧的方块，例如藤蔓。它会附着在它所靠的那面墙上。留空则什么也不挂                                                                                                                                                                    |
| `villageSewerVineChance`   | 0 到 100       | `20`              | 墙边的格子中有百分之几挂有它。根据世界种子对每个方块位置抽取，因此同一条下水道总会挂出相同的样子                                                                                                                                                            |
| `villageSewerWellEntrance` | 布尔值         | `true`            | `true`：在井周围的广场环下方建一圈下水道环路，每条街道的下水道都穿过它，并在东西向街道穿过环路的每一侧，于广场上各设一个检修井通向环路，这样各条下水道便成为一个相连的系统，并在城镇中心有一个入口。`false`：每条街道的下水道止于井处，广场上没有下去的通道 |

**下水道。** 指定 `villageSewerBlock` 后，会在每条街道和小巷之下挖一条下水道，位于该街道自身路面之下 `villageSewerDepth` 格。它不是独立的网络：它跟随街道，街道通向哪里它就通向哪里，街道爬升它也爬升，十字路口下的两条下水道相遇，因为它们上方的街道相遇；街道或小巷在另一条街道处终止时，它的下水道会继续延伸到那条街道之下与之相接。死胡同和架在桥上的路段没有下水道。其截面为衬砌的地面，中间一条填满 `villageSewerWaterBlock` 的水道，两侧各一条以 `villageSewerWalkBlock` 铺面的步道，`villageSewerHeight` 格的净空和衬砌的顶，宽 `villageSewerWidth`（包括两侧的墙），并且 `villageSewerLightBlock` 每隔 `villageSewerLightRun` 格在水道上方的顶部嵌入一个光源。地铁隧道从下水道的深度范围穿过时，无论在街道之下还是它旁边，下水道会在那里整面封死，那里的任何轨道则保持不动。`villageSewerWellEntrance` 为 `true` 时，街道的下水道止于井周围的环路，为 `false` 时则止于井本身。下水道绝不会上升到干扰其上街道的程度，街道与世界底部之间没有空间的路段会被跳过，而不是被硬挤进去。

#### 村庄铁路

*村庄与城市*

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

| 设置                             | 类型                 | 默认值 | 作用                                                                                                                                                                                                                            |
| -------------------------------- | -------------------- | ------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villageRailLines`               | 整数，0 或更大       | `0`    | 一座城市有多少条铁路线穿过，在任何街道之前铺设，让城镇围绕它们生长，每条都贯穿整座城市的长度。villageCitySpacing 为 1 时每个街区群都是一座城市，各自带有自己的铁路线。0 表示不铺设                                              |
| `villageRailSpacing`             | 整数，1 或更大       | `48`   | 同一座城市中，一条铁路线的路基与下一条之间至少要有多少格空地。1 让它们相隔一格，资源包就是这样建出平行线路的编组场的                                                                                                            |
| `villageRailDirection`           | 文本                 | `any`  | 线路的走向：`ew` 为东西向，`ns` 为南北向，`any` 为每座城市随机抽取。`e`、`w`、`n` 和 `s` 的读法相同                                                                                                                             |
| `villageRailWidth`               | 整数，3 或更大       | `3`    | 路基的最小宽度。`3` 在正中承载一条轨道，`5` 承载两条；要求的轨道数超过其容量的路基，会加宽以容纳它们                                                                                                                            |
| `villageRailBlock`               | 方块                 | 空     | 轨道。留空则铺设原版铁轨，矿车可以在上面行驶；其他任何方块都按原样铺设                                                                                                                                                          |
| `villageRailTrackSeat`           | `auto`、`on` 或 `in` | `auto` | 轨道所处的位置。`auto` 把铁轨方块放在路基上，把任何其他方块与路基表面齐平嵌入；`on` 总是把它铺在路基上；`in` 总是把它嵌入路基。嵌入路基的轨道，是资源包用铁块或台阶而非矿车铁轨铺出铁轨外观的方式，此时平交道口会齐平地穿过路面 |
| `villageRailBedBlock`            | 方块                 | 空     | 轨道下的路基。留空则铺沙砾                                                                                                                                                                                                      |
| `villageRailTieBlock`            | 文本                 | 空     | 每隔 villageRailTieRun 排横铺在路基上的枕木。留空则铺橡木木板                                                                                                                                                                   |
| `villageRailTieRun`              | 整数，1 或更大       | `2`    | 枕木相隔多少排                                                                                                                                                                                                                  |
| `villageRailTracks`              | 整数，0 或更大       | `0`    | 同一个路基承载多少条轨道，并排且相距 `villageRailTrackGap`。**路基会加宽以容纳它们全部**，因此三条轨道共用一个路基，而不是变成三条线路。`0` 在不足五格宽的路基上铺一条轨道，在更宽的路基上铺两条                                |
| `villageRailTrackGap`            | 整数，2 或更大       | `2`    | 一个路基上的轨道相隔多少格，中心到中心。`2` 是允许的最小值，在它们之间留一格路基，这能防止它们像相邻铁轨那样彼此弯向对方                                                                                                        |
| `villageRailShoulderBlock`       | 方块                 | 空     | 装饰路基最外侧的几列，即轨道旁的一条养护小路，相当于铁路对道路人行道的回应。留空则不铺                                                                                                                                          |
| `villageRailShoulderWidth`       | 整数，0 或更大       | `1`    | 该路肩每侧有多少列宽，加在 `villageRailWidth` 之外。需要 `villageRailShoulderBlock`                                                                                                                                             |
| `villageRailPowerBlock`          | 方块                 | 空     | 每隔 `villageRailPowerRun` 排嵌入线路的充能铁轨。留空则使用原版充能铁轨；不是铁轨的方块只是被直接铺在那里                                                                                                                       |
| `villageRailPowerBase`           | 方块                 | 空     | 充能铁轨下用来给它供能的东西。留空则使用红石块                                                                                                                                                                                  |
| `villageRailPowerRun`            | 整数，0 或更大       | `0`    | 每隔这么多排，在原版铁轨线路中嵌入一根位于红石块之上的充能铁轨，让矿车保持滚动。`0` 表示不供能，除原版铁轨之外的任何轨道都会忽略它                                                                                              |
| `villageRailClimb`               | 整数，1 或更大       | `8`    | 线路每爬升或下降一格，要保持水平行进多少排。`1` 让它的坡度和道路一样陡                                                                                                                                                          |
| `villageRailTail`                | 整数，0 或更大       | `48`   | 铁路线越过城市最后一个街区群，向两端继续延伸多远                                                                                                                                                                                |
| `villageRailSupportBlock`        | 文本                 | 空     | 线路跨越水面或落差处，栈桥下的立柱方块。留空则使用橡木原木                                                                                                                                                                      |
| `villageRailDeckBlock`           | 文本                 | 空     | 栈桥承载路基的桥面。留空则使用橡木木板                                                                                                                                                                                          |
| `villageRailBarrierBlock`        | 方块                 | 空     | 沿栈桥桥面两侧边缘的护栏。留空则不设                                                                                                                                                                                            |
| `villageRailBridgeFrameBlock`    | 方块                 | 空     | 长栈桥上方的框架：桥面每侧一根立柱，顶上一根横梁。每个带有框架的那一排，也把它的支撑立柱一直向下立到路基。留空则不建                                                                                                            |
| `villageRailBridgeFrameTopBlock` | 方块                 | 空     | 该框架顶上的横梁。留空则使用 `villageRailBridgeFrameBlock`                                                                                                                                                                      |
| `villageRailBridgeFrameHeight`   | 整数，2 或更大       | `4`    | 框架在桥面上方留出多少格净空，横梁位于其上一格                                                                                                                                                                                  |
| `villageRailBridgeFrameRun`      | 整数，2 或更大       | `24`   | 栈桥长到足以容纳多个框架时，框架间隔多少排                                                                                                                                                                                      |
| `villageRailBridgeFrameLeast`    | 整数，2 或更大       | `24`   | 能得到框架的最短栈桥。更短的栈桥保持朴素                                                                                                                                                                                        |
| `villageRailTunnelBlock`         | 文本                 | 空     | 铁路线穿山而过、而不是爬上山去之处，用来衬砌线路的方块。留空则不凿隧道                                                                                                                                                          |
| `villageRailTunnelDepth`         | 整数，1 或更大       | `6`    | 路基之上要有多厚的土层，一段路才会被凿穿而不是劈开。需要 `villageRailTunnelBlock`                                                                                                                                               |
| `villageRailTunnelLightBlock`    | 方块                 | 空     | 沿铁路隧道顶部中线嵌入的光源。留空则不设光                                                                                                                                                                                      |
| `villageRailTunnelLightRun`      | 整数，1 或更大       | `8`    | 这些隧道光源相隔多少格，以世界坐标为锚，使各段保持一致                                                                                                                                                                          |

**线路的走向。** 线路相互平行，沿 `villageRailDirection` 指定的轴，从城市的第一口井开始依次向外分布，先一侧再另一侧，每条的路基与下一条之间至少保留 `villageRailSpacing` 格的地面。铁路起点避开广场及其周围的地块，凡是会顺着街道铺设之处就滑向一旁；地铁则从井所在的那一排起步，滑向 `villageSubwaySpacing` 之内最近的街道，因此它从道路之下穿行。线路在地块之前铺设，因此没有地块立在露天轨道上，它贯穿整座城市，并在两端越过最后一个街区群再延伸 `villageRailTail`，在距离挡路的其他任何城市还有七格处停下。它所经过的每个街区群都铺设自己的那一段，无论城市是否在那里生长。

**坡度。** 铁路不像街道那样爬坡。它的路基跟随被长距离抹平的地面，且每隔至少 `villageRailClimb` 排才变化一格高度；地铁跟随其下方 `villageSubwayDepth` 处的地面，若某条线路沿线任何地方都无法保持这个深度，在其衬砌所需的、位于世界底部之上的六格空间之内，则根本不铺设。地面落差超过三格或被水覆盖之处，线路走在栈桥上：一个以 `villageRailDeckBlock` 铺成的桥面，轨道在其上或嵌入其中，没有枕木或路肩，桥面两侧边缘之下每四排立 `villageRailSupportBlock` 立柱，每根立柱向下抵达坚实地面，最多 24 格。地面抬升之处，线路被劈开，或者一旦路基之上的土层连续十二排或更多达到 `villageRailTunnelDepth` 深，就用 `villageRailTunnelBlock` 凿穿；只要仍有一格土层作顶，凿穿就继续进行。水在三格之内的露天劈开路段，会用隧道衬砌砌墙，一直砌到水面，路基旁边的地面则在塌落处被垫起。整条线路沿线在路基之上保持四格净空。栈桥从头到尾处于同一高度，其两侧的路基以坡道与该高度相接；在保持栈桥水平与爬升速率相冲突之处，以水平为准，其旁边的坡道可能比 `villageRailClimb` 所说的更早一级一级变化。长度达到 `villageRailBridgeFrameLeast` 排或更多的栈桥，一旦 `villageRailBridgeFrameBlock` 指定了方块，就带有顶部框架，相隔 `villageRailBridgeFrameRun` 排，围绕栈桥中点对称分布，每个带有框架的那一排也带有其支撑立柱。街道与线路交叉的那一排不设框架。

**交叉口。** 街道笔直穿过线路。在交叉口，线路在街道上以及两侧各多一排的范围内保持水平，街道向线路看齐地调整坡度，绝不会反过来，并以其自身的坡度升降到那个高度。路面保持原貌，轨道则高出一格横穿过去，或者在 `villageRailTrackSeat` 把轨道设在路基里时与路面齐平，这样矿车可以穿过街道，村民可以穿过轨道。在高出六格或更多的街道之下凿穿的线路根本不交叉：街道保持它自己的坡度，从隧道上方经过。该高度是依据街道的地面读取的，这个地面被抹平成每排最多爬升一格，先于任何交叉口、井或铁路对它的约束。

**门阶。** 地面塌落处，每个地块的每扇门前的台阶会被用土垫起，而留在水上的石质台阶则用 `villagePathVergeWaterBlock` 装饰。

**轨道。** `villageRailBlock` 为空时，轨道是顺着线路方向转好的原版铁轨，`villageRailPowerRun` 每隔若干排在一个红石块之上设置一根已通电的充能铁轨，让矿车能一路行驶完整条线路；嵌入路基的轨道不带充能铁轨。想要铁块、铁栏杆或其他任何东西的资源包，直接指定它们即可：带轴的方块，例如原木，会顺着线路方向转向，其他方块则按原样铺设。每个铁路、地铁、车站和下水道方块都可以在方括号中携带其状态，上面的“混合方块”列出了按方块逐个抽取加权混合的那些设置。

#### 村庄地铁

*村庄与城市*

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

| 设置                            | 类型           | 默认值 | 作用                                                                                                                                                                                                                     |
| ------------------------------- | -------------- | ------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `villageSubwayLines`            | 整数，0 或更大 | `0`    | 一座城市挖多少条地下铁路线。0 表示不挖，也不抽取任何东西，因此城市的布局与没有它们时完全一样                                                                                                                             |
| `villageSubwayDepth`            | 整数，6 或更大 | `24`   | 路基位于地表之下多深。线路依据其上方的地面确定坡度，因此它在该深度跟随地势起伏，而不是水平延伸                                                                                                                           |
| `villageSubwaySpacing`          | 整数，1 或更大 | `64`   | 一座城市的地铁线路彼此保持多远                                                                                                                                                                                           |
| `villageSubwayDirection`        | 文本           | `any`  | 地铁线路的走向：ew 为东西向，ns 为南北向，any 为每座城市随机抽取                                                                                                                                                         |
| `villageSubwayWidth`            | 整数，3 或更大 | `3`    | 路基有多宽，不含路肩                                                                                                                                                                                                     |
| `villageSubwayBlock`            | 方块           | 空     | 轨道方块。留空则铺原版铁轨                                                                                                                                                                                               |
| `villageSubwayTrackSeat`        | 字符串         | `auto` | 轨道是放在路基上、嵌入路基中，还是用 `auto` 由方块自己决定                                                                                                                                                               |
| `villageSubwayBedBlock`         | 方块           | 空     | 路基所用的方块。留空则使用沙砾                                                                                                                                                                                           |
| `villageSubwayTieBlock`         | 方块           | 空     | 横铺在路基上作为枕木的方块。留空则使用木板                                                                                                                                                                               |
| `villageSubwayTieRun`           | 整数，1 或更大 | `2`    | 枕木相隔多少格                                                                                                                                                                                                           |
| `villageSubwayTracks`           | 整数，0 或更大 | `0`    | 路基承载多少条平行轨道。0 表示在宽度允许的范围内尽可能多                                                                                                                                                                 |
| `villageSubwayTrackGap`         | 整数，2 或更大 | `2`    | 平行轨道相距多远                                                                                                                                                                                                         |
| `villageSubwayShoulderBlock`    | 方块           | 空     | 路基两侧的方块。留空则没有路肩                                                                                                                                                                                           |
| `villageSubwayShoulderWidth`    | 整数，0 或更大 | `1`    | 该路肩有多宽                                                                                                                                                                                                             |
| `villageSubwayPowerBlock`       | 方块           | 空     | 充能铁轨方块。留空则使用原版充能铁轨                                                                                                                                                                                     |
| `villageSubwayPowerBase`        | 方块           | 空     | 放在充能铁轨下用来驱动它的方块。留空则使用红石块                                                                                                                                                                         |
| `villageSubwayPowerRun`         | 整数，0 或更大 | `0`    | 充能铁轨相隔多少格。0 表示不铺                                                                                                                                                                                           |
| `villageSubwayTunnelBlock`      | 文本           | 空     | 衬砌隧道的方块：两侧的墙和其上的顶。留空则挖出隧道及其车站而不衬砌                                                                                                                                                       |
| `villageSubwayTunnelLightBlock` | 方块           | 空     | 作为光源嵌入隧道顶部的方块。留空则不设光                                                                                                                                                                                 |
| `villageSubwayTunnelLightRun`   | 整数，1 或更大 | `8`    | 这些光源相隔多少格，以世界坐标为锚，使各段保持一致                                                                                                                                                                       |
| `villageSubwayClimb`            | 整数，1 或更大 | `8`    | 线路行进多少格后才可以升降一格                                                                                                                                                                                           |
| `villageSubwayTail`             | 整数，0 或更大 | `48`   | 线路越过城市自身的部件后再延伸多远才停止                                                                                                                                                                                 |
| `villageSubwaySurfaces`         | 整数，0 到 100 | `25`   | 一条地铁线路在某一端爬升到地表，并从那里作为普通铁路继续延伸的百分之几概率，身后是隧道，前方是露天轨道。爬升每升一格需要 villageSubwayClimb 排，所以深处的线路要花很长一段才能升上来。0 让每条地铁在整个长度上都埋在地下 |

**爬出地面。** `villageSubwaySurfaces` 是一条线路不从头到尾保持埋于地下，而是在某一端爬升到地表并从那里作为普通铁路继续延伸的百分之几概率：身后是隧道，前方是露天轨道。爬升遵循 `villageSubwayClimb`，每隔那么多排升一格，因此深 `villageSubwayDepth` 的线路仅坡道就要花 depth 乘以 climb 排，且在它之外还需要相当长的一段，才配得上这个名称；没有空间容纳两者的线路则只是留在地下。爬升的起点不会比线路所穿行街道的远端更近，因此它是从城市街道的另一头冒出来，而不是从街道中间穿出，在升起的那一段上的地块会为它让路。车站在爬升确定之后才被占用，并避开坡道。`villageSubwayTunnelBlock` 为空时，隧道及其车站和楼梯都不衬砌地开挖。

#### 地铁站

*村庄与城市*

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

| 设置                         | 类型           | 默认值                 | 作用                                                                                                                                                                                                                                                                                                   |
| ---------------------------- | -------------- | ---------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `villageSubwayStationLength` | 整数，0 或更大 | `0`                    | 车站站厅有多少格长，以线路最靠近井的那一排为中心。0 表示完全不建车站                                                                                                                                                                                                                                   |
| `villageSubwayStationRun`    | 整数，0 或更大 | `0`                    | 沿线路，除了最靠近城市第一口井的那座之外，其余车站相隔多少格。0 表示只在井处建那一座                                                                                                                                                                                                                   |
| `villageSubwayPlatformWidth` | 整数，0 或更大 | `3`                    | 站厅在路基两侧各向外扩开多远，用来做站台                                                                                                                                                                                                                                                               |
| `villageSubwayPlatformBlock` | 方块           | 空                     | 站台所铺的地面方块。留空则用隧道衬砌铺地                                                                                                                                                                                                                                                               |
| `villageSubwayRailingBlock`  | 方块           | `minecraft:iron_bars`  | 围在车站楼梯口、通向街道处的栏杆方块，免得有人走进井里。留空则让楼梯口不设栏杆                                                                                                                                                                                                                         |
| `villageSubwayBenchBlock`    | 方块           | `minecraft:oak_stairs` | 设在车站站台上和楼梯口旁的长椅座面。楼梯方块转向背离线路，看上去就是长椅；任何方块都行。留空则不设长椅                                                                                                                                                                                                 |
| `villageSubwayBenchEndBlock` | 方块           | `minecraft:oak_log`    | 车站长椅两端的扶手。留空则让座面两头光秃秃的                                                                                                                                                                                                                                                           |
| `villageSubwayBenchLength`   | 整数，0 到 32  | `5`                    | 车站长椅有多长，包括扶手。`0` 表示不设长椅                                                                                                                                                                                                                                                             |
| `villageSubwayStation`       | 文本           | 空                     | 取自资源包 structures 文件夹、用作车站的结构：它的竖井、楼梯以及从街道进入的通道。在世界中手工建造一个，用结构方块保存，再把文件复制到资源包中：其实心格会被铺设，其空气格会被挖空，因此形状就是建筑本身，而不是对它的描述。留空则完全不建车站，无法加载的名称会在日志中记录一条错误，并且不建任何车站 |
| `villageSubwayStationFoot`   | 整数，0 到 64  | `4`                    | 车站建筑底部有多少层只铺一次，在重复的部分之前。地面和通向站台的门洞位于这里                                                                                                                                                                                                                           |
| `villageSubwayStationRepeat` | 整数，0 到 64  | `12`                   | 车站建筑有多少层会重复，这样一座建筑就能适用于任何深度：竖井以这一段的整份副本增长，走廊吸收剩下的部分。它必须恰好是楼梯的整整一圈，否则各段楼梯无法衔接。`0` 表示建筑绝不增长                                                                                                                         |

**车站。** 只有当 `villageSubwayStation` 指定了一个能加载的建筑时，地铁线路才会有车站：留空时没有站厅、没有楼梯，也没有入口，无法加载的名称会在日志中记录一条错误，并且不建任何车站。指定了建筑之后，一旦设置了 `villageSubwayStationLength` 和 `villageSubwayPlatformWidth`，线路会在城市第一口井所在的那一排设一座车站，并沿线每隔 `villageSubwayStationRun` 格再设一座。每座车站最多向两侧各移动 48 格，为其建筑寻找一处位置：紧邻一条在该位置的整个长度上都与线路并行的街道，避开所有街道、井和广场，且与已占用的车站至少相距车站长度再加七格；站在该位置上的地块会让路，找不到这样位置的车站会被舍去。不设车站的线路不开站厅，因此绝不会有一个没有入口的站厅。站厅沿其长度保持水平：路基向两侧各扩开 `villageSubwayPlatformWidth`，以 `villageSubwayPlatformBlock` 铺地，以隧道衬砌砌墙并加顶，由隧道自己的 `villageSubwayTunnelLightBlock` 和 `villageSubwayTunnelLightRun` 照明，并在两端把隧道横向封死。从站台起有一条走廊通向车站建筑，建筑爬升到道路旁边的街道，绝不在它下面；建筑升到八格内最近街道的坡度上，也就是该街道在地面上保持的坡度，而不是架在其上的任何桥面或坡道，在没有街道的地方则升到地面的高度，当城市建造时该高度比站台高出不到三格、建筑即使增长也无法完成爬升、或通往站台的走廊会延伸超过 32 格时，它被舍去；日志会说明原因。那条街道与建筑之间的地面被调整到同一高度，塌落处被填平，头顶被清空，这样人们就能从道路走进车站。一张以 `villageSubwayBenchEndBlock` 为扶手、长 `villageSubwayBenchLength` 的 `villageSubwayBenchBlock` 长椅立在站台上。

**手工建造车站。** `villageSubwayStation` 指定一个用作车站的结构文件，资源包就是这样提供某人亲手建造的形状，而不是在设置中描述出来的形状。在世界中建好它，用结构方块保存（大小要覆盖整座车站，包括其中的空气，并勾选“包括实体”），把文件从世界的 `generated/<namespace>/structures/` 文件夹复制到资源包的 `<namespace>/structures/` 文件夹，并随资源包放置。车站敞开之处请使用空气，不要用结构空位：其方块按所建的样子铺设，海绵格变成隧道衬砌，其空气格被挖空，站在其中的任何东西，如矿车或盔甲架，也会随之而来。它从车站所占位置的角上安置。一座建筑能适用于任何深度，是因为它的中间部分会重复：底部先铺一次 `villageSubwayStationFoot` 层，带有地面和通向站台的门洞，然后接下来 `villageSubwayStationRepeat` 层的整份副本向上堆叠，直到建筑到达街道。那一段必须恰好是楼梯的整整一圈，否则两份副本相接之处，各段楼梯无法衔接。一条两格高的走廊从门洞通向站台，在落差太长、无法直行之处沿站厅折返；建筑头顶的地面向上清空八格，街道层的开口周围围一圈 `villageSubwayRailingBlock` 的栏杆，旁边立一张长椅。无法加载的建筑会让任何地方都不建车站，并在日志中记录一条错误；其建筑无法升到街道的车站，在城市规划时被舍去，没有站厅，并记录原因。建筑自带通向街道的出口。

#### 铁路连接

*村庄与城市*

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

| 设置                           | 类型           | 默认值  | 作用                                                                                                                                                                              |
| ------------------------------ | -------------- | ------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villageRailLinks`             | true/false     | `false` | `true`：连接相邻的城市，这些城市的第一条线路隔着一道接缝彼此相对。需要 `villageRailLines`，或在没有地面线路的资源包中需要 `villageSubwayLines`。`false`：不在接缝之间建立任何连接 |
| `villageRailLinkLeast`         | 整数，0 或更大 | `128`   | 铺设的最短连接，支线加干线再加支线，以格计                                                                                                                                        |
| `villageRailLinkMost`          | 整数，0 或更大 | `1024`  | 铺设的最长连接，支线加干线再加支线，以格计                                                                                                                                        |
| `villageRailLinkBridgeMost`    | 整数，0 或更大 | `96`    | 一条连接可能需要的最长桥梁。需要跨越更宽的水面或更深的落差的连接不会被铺设                                                                                                        |
| `villageRailLinkTunnelMost`    | 整数，0 或更大 | `192`   | 在 `villageRailTunnelBlock` 凿隧道之处，一条连接可能需要的最长隧道。需要凿得更长的连接不会被铺设                                                                                  |
| `villageRailLinkStation`       | 文本           | `both`  | 每条支线在接入干线之前的车站：`both` 在线路两侧各铺一个站台，`one` 在驶向干线的列车左侧铺单个站台，`none` 则不建                                                                  |
| `villageRailLinkStationLength` | 整数，0 或更大 | `16`    | 车站站台有多少排长。`0` 表示不建车站                                                                                                                                              |
| `villageRailLinkPlatformWidth` | 整数，0 或更大 | `3`     | 每个站台有多少格宽                                                                                                                                                                |
| `villageRailLinkPlatformBlock` | 方块           | 空      | 站台所用的建材方块。留空则使用石砖                                                                                                                                                |

**什么是连接。** 铁路连接把相邻的城市连成一个网络。城市按城市网格（`villageCitySpacing`）每格一座地建立，连接沿着两个格子之间的接缝延伸：每座城市的第一条线路越过其尾段，作为支线笔直伸向接缝，并与沿接缝垂直铺设的干线相接。干线从一条支线延伸到另一条，绝不越过任何一条。它需要 `villageRailLines`，或在没有地面线路的资源包中需要 `villageSubwayLines`，并且默认为 `false`。

**哪些城市会连接。** 两座城市只有在位于相邻的格子中、其第一条线路沿跨越它们之间接缝的轴线延伸，且整条连接沿轨道从井到井测得的长度介于 `villageRailLinkLeast` 和 `villageRailLinkMost` 格之间时才会连接。决定的每个环节都由种子和两座城市的选址算出，因此无论先生成哪座城市或哪个区块，结果都相同。无法完整建成的连接根本不铺设，绝不会只建一半：包括需要比设置所允许的更长的桥或隧道、越过世界边界、撞上林地府邸、让两座城市靠得比 `structureSeparation` 所允许的更近，或使接合处离格子的角太近的那些。干线只会朝着真正建立起来的城市铺设：当 `structureMost` 之类的上限拦住了邻居，或它长得太小而保不住时，干线的两半和越过该城市自身尾段的支线都不会建造。固定的城市以同样的方式连接，每格一座；含有两个固定点的格子则两边都不连。其他城市在生长时会避开连接的支线和干线，就像它们彼此避开一样。

**坡度。** 支线和干线都是铁路线，其坡度、架桥、凿隧道和交叉的处理与城市线路完全相同，用的是 `villageRailClimb` 以及上面的栈桥和隧道设置。支线与干线相接之处，两者都保持水平，旁边的车站也是如此。

**路口。** 支线只接入干线的近侧轨道。该轨道在支线中线与之相遇之处被截断，支线的左轨向左弯入其中，右轨向右弯入，远侧的轨道则笔直穿过。以两条轨道为例，干线在上方，支线从下方而来：

```
xxxxxxx
ooooooo
xxxxxxx
oooxooo
xxoxoxx
 xoxox
```

`x` 是路基，`o` 是轨道。两条支线会在几格之内相继到达之处，第二座城市的第一条线路会移过去与第一条对齐，两者改在一个十字路口相会：每条支线只汇入它自己的近侧轨道，与上述完全相同，干线的两条轨道都在支线中心被截断，且没有任何铁轨穿越另一条：

```
 xoxox
xxoxoxx
oooxooo
xxxxxxx
oooxooo
xxoxoxx
 xoxox
```

单轨干线没有第二条轨道可以交给另一条支线，因此两条支线会在单轨上迎头相遇的连接不会被铺设。在单轨的情况下，支线的轨道向左弯入干线轨道，该弯道之外的干线轨道则止于它。这些弯道的形状是固定设置的，因此原版铁轨只在路口所画之处转弯，别处不转。

**车站。** 支线在路口之前的最后几排是一座车站：由 `villageRailLinkPlatformBlock` 铺成、与铁轨齐平的站台，外侧边缘以 `villageSubwayRailingBlock` 设栏杆，每个站台的中途有一张 `villageSubwayBenchBlock` 的长椅。

**地铁。** 在只有地铁线路的资源包中，连接承载的是城市的第一条地铁线路。线路从地下爬向干线，坡道长 `villageSubwayDepth` 乘以 `villageSubwayClimb` 排，在地表到达车站和路口；这种城市只在一侧连接，即连接较短的那一侧，干线是依据 `villageRail` 设置建成的地面铁路。支线没有空间容纳那段坡道及其车站之处，干线改为下到地铁：整条连接，支线和干线，都留在 `villageSubwayDepth` 的地下，依据 `villageSubway` 设置建成，并在同样的路口相会，不设车站。

#### 村庄装饰

*村庄与城市*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "villageDecor": ["mypack:street_flowers=2", "mypack:street_tree=1", "empty=3"],
    "villageDecorSpacing": 3
  }
}
```

| 设置                  | 类型          | 默认值 | 作用                                                                                                                                                                                                                                                                                                                                                 |
| --------------------- | ------------- | ------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villageDecor`        | 列表          | 空     | 散布在城市街道旁的装饰，写作 name=weight 对，名称指向资源包提供的世界生成，如 mypack:street_flowers=2。名称 empty 表示留空的位置所占份额，不是 name=weight 写法的条目会被忽略。街道每侧路肩上每隔 villageDecorSpacing 格（默认三格）就对列表抽取一次，落在那里的地面上，无论它多高，但不在隧道中、地块下、广场上，或距门两格以内。留空则什么也不散布 |
| `villageDecorSpacing` | 整数，1 到 16 | `3`    | 沿街道每一侧的装饰位置之间的间隔，单位为方块。限制在 1 到 16 之间。比间距更宽的模板可能会挤到相邻的模板                                                                                                                                                                                                                                              |

### 结构

*各分组的作用*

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

`control.structures` 决定这一组。关闭原版结构，以及设置它们的间距、间隔、出生点距离、生物群系、生成物、固定位置和地形适配。

| 设置                            | 类型                                       | 默认值                                           | 作用                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| ------------------------------- | ------------------------------------------ | ------------------------------------------------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `structureSpacing`              | 列表                                       | 空                                               | 原版结构的播种间距（以区块为单位），写成 structure=chunks 条目：可用 1.12.2 的名称 temples、monuments、mansions、mineshafts、strongholds、netherbridges、endcities 和 villages，也可用任意结构集 id，例如 pillager_outposts。对于 mineshafts，该数值表示每这么多个区块出现一个；对于 strongholds，则是环的间距。下界要塞沿用自己的网格，netherbridges 间距对其无效                                                                                                                                                                                         |
| `structureSeparation`           | 列表                                       | 空                                               | 同一种结构两个实例之间允许的最小距离（以区块为单位），写成 structure=chunks 条目；对于 strongholds，则是环的分布范围。Temples、mineshafts 和 netherbridges 沿用自己的间隔，此项对其无效。对于 monuments，若间隔大到等于间距，会被降为间距减一，日志中会注明                                                                                                                                                                                                                                                                                                |
| `structureMost`                 | 列表                                       | 空                                               | 一个维度最多可容纳的村庄数量，写成 villages=count（例如 villages=100）；其他结构不设上限：一旦已建立这么多个，就不会再有区块建立新的，用 structureAt 固定的区块除外。0 或没有该条目表示不设上限                                                                                                                                                                                                                                                                                                                                                            |
| `structureSpawners`             | `structure=entity` 列表                    | 空                                               | 原版结构内部的刷怪笼生成什么，用逗号分隔则每个刷怪笼随机选一个。会放置刷怪笼的有四种：dungeons、mineshafts、下界要塞和 strongholds                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `structureMinDistanceFromSpawn` | 列表                                       | 空                                               | 结构的起点距世界出生点至少多远（以方块为单位），写成 structure=blocks 条目。从世界出生点测量；新世界仍在选择出生点时，若资源包设置了 worldSpawn 则从它测量，否则从世界原点测量                                                                                                                                                                                                                                                                                                                                                                             |
| `structureBiomes`               | 列表                                       | 空                                               | 结构可以在哪里生成，写成 structure=biome,biome 条目，可填生物群系 id、游戏中显示的名称（如 Birch Forest）、不带命名空间的原版名称（如 desert），或生物群系类型（如 SANDY）                                                                                                                                                                                                                                                                                                                                                                                 |
| `structureBiomesAreBlacklist`   | `structure=true` 或 `structure=false` 列表 | 空                                               | 每个结构的生物群系列表的方向                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `structureSpawns`               | 列表                                       | 空                                               | 无论生物群系如何规定，结构都会生成的生物，写成 structure=namespace:entity:weight:least:most 条目，用逗号分隔。该列表会整体替换结构自带的生物列表，不论其中每种生物属于哪一类；= 后面为空列表则什么都不生成                                                                                                                                                                                                                                                                                                                                                 |
| `structureAt`                   | `structure=x,z` 列表                       | 空                                               | 将结构固定在精确的位置。参见[位于精确位置的结构](07-generating-the-world.md#位于精确位置的结构)                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `structureAdaptation`           | 列表                                       | mansions 为 `beard_thin`；其他结构保持其原版适配 | 地形如何适配结构，写成 structure=mode 条目，模式有 none、bury、beard_thin、beard_box 和 encapsulate                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `terrainAdaptation`             | 布尔值                                     | `false`                                          | `true`：铺设 RDPL 自己的城市街道，使其嵌入地形，而不是在每处凹陷上方架在支柱上，并同时读取 villagePath 和 villageRail 选项。这会改变地形，因此设为 `true` 时创建的世界与设为 `false` 时不同。城市按 villageCitySpacing 的设定播种，设为 0 则没有城市。`false`：RDPL 不铺设自己的城市街道                                                                                                                                                                                                                                                                   |
| `villagePieces`                 | 列表                                       | 空                                               | 在此处指定的村庄地块，每行一个，可写 villages 文件的完整 id（如 mypack:smithy）、其简名，或模板地块所建造的结构的名称。当 `villagePiecesAreBlacklist` 为 `true` 时，此处列出的结构在游戏加载它的任何地方也会被留空，包括游戏自带的村庄房屋，例如 minecraft:village/plains/houses/plains_small_house_1                                                                                                                                                                                                                                                      |
| `villagePiecesAreBlacklist`     | 布尔值                                     | `true`                                           | `true`：villagePieces 中的地块被禁止建造。`false`：只建造这些地块                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `villageBlocks`                 | 列表                                       | 空                                               | 建造村庄地块所用的方块，写成 original=replacement 对，如 minecraft:cobblestone=mypack:ruby_brick。两侧都可以带方括号中的状态，此时原方块必须与之完全匹配。一对还可以添加百分之几的几率，如 minecraft:cobblestone=minecraft:mossy_cobblestone,20，几率在放置该方块处依据世界种子计算；at=block 表示仅在该方块所在处生效，under=block 表示仅在其上方生效。没有几率或条件的对最先应用，因此带条件的对可以对它们的结果做风化处理。它作用于农田和城市所建造的游戏自带村庄房屋；街道、水井、灯和你的模板地块中的结构永远不受影响。留空则每个方块保持放置时的样子 |

### 生成

*各分组的作用*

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

`control.spawning` 决定这一组。生物生成上限、敌对生物的生成速率和光照上限。

| 设置                          | 类型                | 默认值 | 作用                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| ----------------------------- | ------------------- | ------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `surfaceDayMonsterRate`       | 数字，0.0 到 4.0    | `1.0`  | 白天地表敌对生物生成的倍率，`1.0` 即原版，因此可以关闭白天地表的生成而不影响洞穴                                                                                                                                                                                                                                                                                                                                                                                                    |
| `surfaceNightMonsterRate`     | 数字，0.0 到 4.0    | `1.0`  | 同上，针对夜晚的地表                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `undergroundDayMonsterRate`   | 数字，0.0 到 4.0    | `1.0`  | 同上，针对白天的地下                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `undergroundNightMonsterRate` | 数字，0.0 到 4.0    | `1.0`  | 同上，针对夜晚的地下                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `monsterCap`                  | 整数，-1 到 1000    | `-1`   | 同时可加载的敌对生物数量。原版为 70，`-1` 表示不改动                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `creatureCap`                 | 整数，-1 到 1000    | `-1`   | 同上，针对被动动物。原版为 10                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `ambientCap`                  | 整数，-1 到 1000    | `-1`   | 同上，针对蝙蝠之类。原版为 15                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `waterCreatureCap`            | 整数，-1 到 1000    | `-1`   | 同上，针对鱿鱼。原版为 5                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `monsterSpawnLight`           | 整数，-1 到 15      | `-1`   | 在原版检查之外，敌对生物仍可生成的最高方块亮度。-1 表示只保留原版规则。刷怪笼不受影响                                                                                                                                                                                                                                                                                                                                                                                               |
| `skyAnimals`                  | 布尔值              | `true` | `true`：怪物以外的生物会在原版地形上方的天空陆地上自然生成，尤其是天空岛屿。`false`：动物、蝙蝠以及其他所有非怪物生物留在下方的地面。刷怪笼不受影响                                                                                                                                                                                                                                                                                                                                 |
| `threatItems`                 | 列表                | 空     | 会提高玩家威胁等级的物品，写成 item=level,count 条目，末尾可选加 ,each 或 ,batch，例如 minecraft:diamond_sword=5,1 或 minecraft:diamond=1,16,batch。默认的 each 对持有的每一个都加上该等级，最多计入 count 个；batch 则每持有 count 个加一次该等级。超过物品堆叠上限的 count 会被截为堆叠上限。每个持有物品的已加载实体都是携带者：玩家的主物品栏、盔甲和副手，掉落的物品堆，任何带有物品栏的实体（如驮箱骡或运输箱矿车），以及其他生物手持的物品和穿戴的盔甲。留空则关闭威胁等级。 |
| `threatLevels`                | 列表                | 空     | 进入各个等级带所需的分数，递增排列，因此 `10, 25, 50` 构成三个等级带。留空则关闭威胁等级                                                                                                                                                                                                                                                                                                                                                                                            |
| `threatMost`                  | 整数，-1 到 100000  | `-1`   | 为分数设上限。`-1` 表示不设上限                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `threatSpawnRate`             | 数字，0.0 到 8.0    | `1.0`  | 在处于最高等级带的携带者 128 格范围内，在其他倍率之外再缩放敌对生物的生成，较低的等级带按比例获得一部分                                                                                                                                                                                                                                                                                                                                                                             |
| `threatNotice`                | 数字，0.0 到 64.0   | `0.0`  | 敌对生物（包括原版生物）能在多远的额外距离外发现处于最高等级带的携带者，同样按比例分配给较低的等级带                                                                                                                                                                                                                                                                                                                                                                                |
| `threatSays`                  | `band=message` 列表 | 空     | 当玩家自己所在的等级带变化时以黄色显示的文字，等级带 `0` 是回落到第一个等级带以下时的文字                                                                                                                                                                                                                                                                                                                                                                                           |

### 基岩

*各分组的作用*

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

`control.bedrock` 决定这一组。平坦基岩及其维度和生物群系列表。

| 设置                                | 类型                   | 默认值                                                                                   | 作用                                                                                                                                                                         |
| ----------------------------------- | ---------------------- | ---------------------------------------------------------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `flatBedrock`                       | 布尔值                 | `false`                                                                                  | `true`：将世界底部参差不齐的基岩替换为平坦的层。仅对新区块生效，除非 `flatBedrockRetrogen` 为 `true`。`false`：基岩保持参差不齐                                              |
| `flatBedrockDimensions`             | 列表                   | `["minecraft:overworld"]`                                                                | 要平整的维度，按 id。留空表示所有维度。其他模组在维度文件中定义的维度同样按 id 生效；在代码中创建的维度会记录一条警告，保持原样                                              |
| `flatBedrockDimensionsAreBlacklist` | 布尔值                 | `false`                                                                                  | `true`：平整会跳过列出的维度。`false`：只对它们生效                                                                                                                          |
| `bedrockLayers`                     | 整数，1 到 5           | `1`                                                                                      | 保留多少层基岩                                                                                                                                                               |
| `flatBedrockBiomes`                 | 生物群系名称列表       | 空                                                                                       | 要平整的生物群系，可用显示名称或注册名称。留空表示所有生物群系                                                                                                               |
| `flatBedrockBiomesAreBlacklist`     | 布尔值                 | `false`                                                                                  | `true`：平整会跳过列出的生物群系。`false`：只对它们生效                                                                                                                      |
| `flatBedrockRoof`                   | 布尔值                 | `false`                                                                                  | `true`：在维度有基岩顶盖的地方（如下界顶部）也将其平整。`false`：基岩顶盖保持参差不齐                                                                                        |
| `flatBedrockFiller`                 | 方块                   | 空                                                                                       | 替换被移除基岩的方块。留空则按维度选择：石头、下界岩、末地石                                                                                                                 |
| `flatBedrockFillers`                | `dimension=block` 列表 | `["minecraft:the_nether=minecraft:netherrack", "minecraft:the_end=minecraft:end_stone"]` | 按维度指定的填充方块，对所列维度覆盖 `flatBedrockFiller`                                                                                                                     |
| `flatBedrockBiomeTypes`             | 列表                   | 空                                                                                       | 要平整基岩的生物群系类型，与 flatBedrockBiomes 并用，可用生物群系标签（如 minecraft:is_ocean）或 1.12.2 的类型名称（如 OCEAN）。flatBedrockBiomesAreBlacklist 同样适用于它们 |
| `flatBedrockRetrogen`               | 布尔值                 | `false`                                                                                  | `true`：也平整已存在区块中的基岩。每个区块只处理一次并记住这一点，且无法撤销：原来的形态没有记录在任何地方。`false`：已存在的区块保留其基岩                                  |
| `flatBedrockRetrogenKey`            | 文本                   | `0000`                                                                                   | 修改它可使每个区块再次有资格进行基岩平整                                                                                                                                     |

### 远处缓慢刻更新

*各分组的作用*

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

`control.entities` 决定这一组。远离所有玩家的实体以较慢的节奏更新。

| 设置                  | 类型             | 默认值                    | 作用                                                                                                                                                                                                                                                       |
| --------------------- | ---------------- | ------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `slowDistantEntities` | 布尔值           | `true`                    | `true`：对远离所有玩家的实体减少刻更新的频率。任何东西都不会完全停止更新，只是节奏变慢。`false`：每个实体都以全速更新                                                                                                                                      |
| `slowedKinds`         | 列表             | `["items", "experience"]` | 哪些种类会被减少刻更新：items、experience、projectiles，最后一项指箭、三叉戟、投掷的雪球、鸡蛋、药水、附魔之瓶和末影珍珠，以及羊驼的唾沫。凡是能自行思考的实体总是会被减慢，无需在此列出：它们选择下一步行动的频率降低，但仍然每刻移动。机器永远不会被减慢 |
| `slowDistance`        | 整数，64 到 4096 | `192`                     | 区块距最近玩家多远（以方块为单位）才会被减慢。游戏在 64 格以外就不再向玩家通报大多数实体，因此不要低于这个值                                                                                                                                               |
| `slowRate`            | 整数，1 到 20    | `4`                       | 被减慢的区块每这么多刻获得一刻更新。1 表示完全不减慢，20 表示每秒一次                                                                                                                                                                                      |
| `neverSlowed`         | 列表             | 空                        | 无论多远都不受影响的实体，写成 namespace:name                                                                                                                                                                                                              |
| `slowRecheck`         | 整数，1 到 100   | `20`                      | 每隔多少刻重新计算一次到最近玩家的距离。每位玩家各自独立计算，因此独自待在远处的人周围依然有属于自己的安静空间                                                                                                                                             |

### 造陆、停留与模组的提示

*各分组的作用*

`control.chunks` 决定这一组。出生点区块半径、预生成、回溯生成与重置、欢迎文字、提示卡片以及游戏的 弹出通知。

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

| 设置                          | 类型               | 默认值                                   | 作用                                                                                                                                                                                                                                                                                                                                                                                                                     |
| ----------------------------- | ------------------ | ---------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `retrogen`                    | 布尔值             | `false`                                  | `true`：让已存在的区块补上带有 \"retrogen\": true 的世界生成条目。`false`：已存在的区块保持不变。无论取值如何，区块在生成时都会被标记，因此之后设为 `true` 只会影响比资源包更早的区块                                                                                                                                                                                                                                    |
| `adoptExistingChunks`         | 布尔值             | `false`                                  | `true`：将已存在的区块视作由此资源包生成，对其做标记，而不是留给回溯生成处理。替换一个已生成同样矿石的模组时设为 `true`，这样回溯生成就不会让矿石翻倍。之后新增的世界生成条目仍会回溯生成到这些区块中。`false`：已存在的区块留给回溯生成处理                                                                                                                                                                             |
| `saysCard`                    | 布尔值             | `false`                                  | `true`：将此模组说的话，即欢迎语、中途加入的玩家收到的造陆说明、运行结束的提示（运行进度仍显示在动作栏），以及威胁提示，显示为右下角的卡片，而不是聊天消息。卡片滑入，停留八秒后淡出，打开界面时也会显示在其上方。`false`：这些话显示在聊天中                                                                                                                                                                            |
| `saysIcon`                    | 文本               | 空                                       | 绘制在卡片上的物品，例如 minecraft:compass。留空则不绘制                                                                                                                                                                                                                                                                                                                                                                 |
| `saysColor`                   | 文本               | 空                                       | 卡片的背景颜色，十六进制，例如 1E2630。留空则使用深石板色                                                                                                                                                                                                                                                                                                                                                                |
| `saysImage`                   | 文本               | 空                                       | 来自资源包客户端资源的 PNG，拉伸后作为卡片背景，例如 rubyworld:textures/gui/card.png，绘制在颜色之上。留空则不绘制                                                                                                                                                                                                                                                                                                       |
| `saysBackground`              | 布尔值             | `true`                                   | `true`：绘制卡片的面板、边框和彩色条纹，以及欢迎与停留提示后方的深色背景。`false`：只保留文字（保留其阴影），若设置了 saysImage 则还有该图像                                                                                                                                                                                                                                                                             |
| `saysFont`                    | 文本               | 空                                       | 卡片文字所用的字体，写成 namespace:name，例如 rubyworld:runes 对应资源包的 assets/rubyworld/font/runes.json。留空则使用 RDPL 字体                                                                                                                                                                                                                                                                                        |
| `toasts`                      | 布尔值             | `false`                                  | `true`：显示游戏的 弹出通知，即右上角用于进度、解锁配方、教程提示和系统通知的弹窗，其他模组的弹出通知也包括在内。`false`：一律不显示。在下一次加入世界或服务器时生效。世界模板可以改为列出要显示的种类                                                                                                                                                                                                                   |
| `hiddenToasts`                | 列表               | `["unsecure_server_warning"]`            | 始终不显示的弹出通知，即使 `toasts` 显示了该种类。系统通知以其小写的 id 命名，其他弹出通知则以完整类名命名，包括其他模组的。服务器的列表会在每位玩家加入时送达，而 `unsecure_server_warning` 会在列表送达之前出现，因此由每位玩家自己的列表决定它。在下一次加入世界或服务器时生效。世界模板可以用同样的列表设置 `hiddenToasts`                                                                                           |
| `pregenOnNewWorld`            | 整数，0 到 8192    | `0`                                      | 在任何人开始游玩之前，新世界在出生点周围多大范围内（以区块为单位）完成造陆。游戏自己会在出生点周围生成 12 个区块，因此 12 是下限，0 表示这个下限而不是什么都不做：游戏本来就要生成的地面会在一次有组织的流程中被接管并完成光照，而不是零零散散地陆续出现。调高它可以比游戏覆盖得更远                                                                                                                                     |
| `pregenToBorder`              | 布尔值             | `false`                                  | `true`：新世界的陆地一直生成到其世界边界，而不是固定的区块数，并以边界为中心而不是出生点。边界从未向内收缩过的世界没有可到达的边界，会被跳过。`false`：陆地以出生点为中心，生成固定数量的区块                                                                                                                                                                                                                            |
| `pregenAllDimensions`         | 布尔值             | `false`                                  | `true`：为服务器拥有的每个维度（包括模组维度）造陆，先主世界，其余按 id 顺序，而不是只处理 pregenDimensions 中的维度。在 pregenDimensionsWhenEntered 中列出的维度仍留给第一位到访者。`false`：只为 pregenDimensions 中的维度造陆                                                                                                                                                                                         |
| `pregenResume`                | 布尔值             | `false`                                  | `true`：被停止或中途中断的运行，下次加载世界时从中断处继续，而不是重新开始。`false`：重新开始                                                                                                                                                                                                                                                                                                                            |
| `pregenChunksInFlight`        | 整数，1 到 512     | `32`                                     | 一次造陆运行同时向游戏请求多少个区块。更多会让生成线程更忙，而服务器对被留在原地观看的人响应更慢                                                                                                                                                                                                                                                                                                                         |
| `pregenBackup`                | 布尔值             | `false`                                  | `true`：预生成完成后、玩家仍被留在原地时，将世界复制为一份原始备份。重置时恢复的就是这份副本；资源包已不匹配的副本会被丢弃并重新保留。`false`：不做备份                                                                                                                                                                                                                                                                  |
| `resetClearsEntities`         | 布尔值             | `true`                                   | `true`：地图重置时移除所有非玩家的实体。`false`：实体保留在原处                                                                                                                                                                                                                                                                                                                                                          |
| `resetClearsScores`           | 布尔值             | `true`                                   | `true`：地图重置时将资源包保存的每个目标归零，让新的比赛从零开始。队伍本身会保留。`false`：分数保持不变                                                                                                                                                                                                                                                                                                                  |
| `resetClearsInventory`        | 布尔值             | `false`                                  | `true`：地图重置时清空每位玩家的物品栏，包括盔甲和副手。`false`：物品栏保持不变                                                                                                                                                                                                                                                                                                                                          |
| `resetClearsExperience`       | 布尔值             | `false`                                  | `true`：地图重置时将每位玩家的经验设回零级。`false`：经验保持不变                                                                                                                                                                                                                                                                                                                                                        |
| `spawnChunkRadius`            | 整数，0 到 1024    | `128`                                    | 距出生点多远（以方块为单位）的区块会一直保持加载，无论玩家是否在那里，按每个方向 (方块数 + 8) / 16 取整到整区块，因此 128 表示每个方向保持 8 个区块。世界启动时，主世界会在服务器就绪之前向每个方向多准备 4 个区块的方形范围，128 时即 25 乘 25 个区块。0 表示不准备也不保持任何区块，出生点区域会像其他地方一样卸载。RDPL 用自己的票据保持这些区块，因此在 1.21.1 上，只要此键生效，spawnChunkRadius 游戏规则就不起作用 |
| `spawnChunkRadii`             | 列表               | 空                                       | 为主世界写成 dimension=blocks 的半径，如 minecraft:overworld=64，覆盖 spawnChunkRadius。只有主世界有出生点区块，因此其他维度的条目不会改变任何东西                                                                                                                                                                                                                                                                       |
| `welcomeSays`                 | 列表               | `[WELCOME]`                              | 欢迎语，每次登录和预生成之后以绿色显示。单独写的条目是适用于所有地方的文字；dimension=message 条目会为该维度覆盖它，并且在每次抵达该维度时也问候玩家，例如 minecraft:the_nether=Welcome to the Nether!。= 后面的消息为空会让该维度静音；空列表则什么都不显示。保持此默认值时，会使用每位玩家各自的语言                                                                                                                   |
| `pregenBorderLimit`           | 整数，1 到 1875000 | `8192`                                   | 在拒绝向边界造陆之前，边界允许延伸的最远距离，每个方向以区块计。它的作用是防止一个失误运行数周，而不是用来调高的，资源包也无法设置它。边长 8192 的正方形含有 2.68 亿个区块 **仅限配置。**                                                                                                                                                                                                                                |
| `pregenDimensions`            | 列表               | `["minecraft:overworld"]`                | 新世界在哪些维度中造陆，按 id，依给定顺序逐个进行                                                                                                                                                                                                                                                                                                                                                                        |
| `pregenDimensionsWhenEntered` | 列表               | 空                                       | 不在一开始、而是在有人首次踏入时才造陆的维度，范围相同，同样会留住所有人直到完成。同时列在这里和 pregenDimensions 中的维度，直接在一开始完成                                                                                                                                                                                                                                                                             |
| `pregenRunningSays`           | 文本               | `World pregeneration running, %d%% done` | 世界生成期间玩家看到的进度消息，其中 %d 是百分比，第二个 %s 是维度。留空则不告知玩家任何内容。保持此默认值时，会使用每位玩家各自的语言                                                                                                                                                                                                                                                                                   |
| `pregenFinishedSays`          | 文本               | `World pregeneration finished`           | 生成完成时玩家看到的消息。留空则不告知玩家任何内容。保持此默认值时，会使用每位玩家各自的语言                                                                                                                                                                                                                                                                                                                             |
| `pregenStoppedSays`           | 文本               | `World pregeneration stopped`            | 生成被提前停止时玩家看到的消息。留空则不告知玩家任何内容。保持此默认值时，会使用每位玩家各自的语言                                                                                                                                                                                                                                                                                                                       |
| `pregenSpectatingSays`        | 文本               | `Spectating until the world is ready`    | 世界生成期间玩家被留在旁观模式时看到的屏幕中央消息。留空则不显示。保持此默认值时，会使用每位玩家各自的语言                                                                                                                                                                                                                                                                                                               |
| `pregenLogo`                  | 文本               | `center`                                 | 预生成完成时徽标所在的位置：left、center 或 right，位于屏幕中央文字上方。它总是会显示；未知的词按 center 处理                                                                                                                                                                                                                                                                                                            |
| `pregenBackupSays`            | 文本               | `Pack requested world backup`            | 复制该备份期间玩家看到的屏幕中央消息。留空则不显示                                                                                                                                                                                                                                                                                                                                                                       |
| `resetSays`                   | 文本               | `Pack requested map reset`               | /rdpl reset 还原地图期间向玩家显示的屏幕中央文字。留空则静默重置                                                                                                                                                                                                                                                                                                                                                         |
| `resetSendsTo`                | 文本               | `spawn`                                  | 重置后玩家被送到哪里：spawn、形如 x,y,z 的坐标，或用 dimension:x,y,z 将他们送入另一个世界                                                                                                                                                                                                                                                                                                                                |
| `resetRuns`                   | 文本               | 空                                       | 重置清空地图之后运行的函数，写成 namespace:path。留空则不运行任何内容                                                                                                                                                                                                                                                                                                                                                    |

### 虚空世界

*各分组的作用*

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

`control.voidWorld` 决定这一组。虚空世界的生成及其平台。

| 设置                              | 类型                | 默认值                    | 作用                                                                                                                                                                                                                                                                                                   |
| --------------------------------- | ------------------- | ------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `voidWorld`                       | 布尔值              | `false`                   | `true`：将列出的维度生成为空无一物的空间，出生点处有一个平台，且没有任何生物，原版三个维度通过生成的预设实现，资源包自己的维度文件则通过其文件实现；列出的任何其他维度会在造陆时被清空。该选择在世界创建时随世界保存，因此之后设为 `true` 或 `false` 都不会改变已有的世界。`false`：列出的维度正常生成 |
| `voidWorldDimensions`             | 列表                | `["minecraft:overworld"]` | 哪些维度变为虚空，按 id。留空表示没有，或者在 `voidWorldDimensionsAreBlacklist` 为 `true` 时表示所有维度。其他模组在维度文件中定义的维度同样按 id 生效，通过为该文件生成的覆盖实现；在代码中创建的维度会记录一条警告，保持原样                                                                         |
| `voidWorldDimensionsAreBlacklist` | 布尔值              | `false`                   | `true`：列出的维度是不受影响的那些。`false`：只有列出的维度受影响                                                                                                                                                                                                                                      |
| `voidPlatformBlock`               | 方块                | `minecraft:stone`         | 平台所用的材料                                                                                                                                                                                                                                                                                         |
| `voidPlatformHeight`              | 整数，-2032 到 2031 | `64`                      | 虚空世界平台所在的 y 坐标                                                                                                                                                                                                                                                                              |
| `voidPlatformSize`                | 整数，1 或更大      | `9`                       | 平台的宽度，向下取整为奇数，以便居中位于出生点                                                                                                                                                                                                                                                         |
| `voidWorld`                       | 文本                | `default`                 | 虚空世界的生成及其平台 [default\|global\|off]                                                                                                                                                                                                                                                          |

### 龙

*各分组的作用*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "dragonFight": true
  }
}
```

| 设置          | 类型   | 默认值 | 作用                                                                                                                                      |
| ------------- | ------ | ------ | ----------------------------------------------------------------------------------------------------------------------------------------- |
| `dragonFight` | 布尔值 | `true` | `true`：整场战斗会发生：龙、它的血条、水晶、它所站立的喷泉，以及玩家用末影水晶发起的重生。`false`：这些都不会发生。属于 `structures` 分组 |

`dragonFight` 属于 `structures` 分组，决定整场战斗是否发生：龙、它的血条、水晶、它所站立的喷泉，以及玩家用末影水晶发起的重生。被清空的末地默认不含它，除非资源包要求；普通的末地默认有它，除非资源包另有设定，因此无论哪种情况，都值得设置 `dragonFight`。

[目录](../../HOWTO.md#简体中文) · [← 上一页](08-game-modes.md) · [下一页 →](09-control-2.md)
