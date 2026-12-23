[目录](../../HOWTO.md#简体中文) · [← 上一页](08-game-modes.md) · [下一页 →](09-control-2.md)

# 控制

## 脚本

只有当资源包的 JSON 指定了脚本时，脚本才会运行：可以通过 `scriptFile`（资源包中的一个 `.js` 文件）或 `script`（直接写在 JSON 中的内联 JavaScript）指定。没有任何 JSON 指定的 `.js` 文件永远不会运行。脚本为接近 ES6 水平的 JavaScript。RDPL 使用模组内置的 Rhino 引擎以解释方式运行它们。下文先以一个可以正常工作的脚本为例进行讲解，然后给出参考内容：事件、`rdpl` 对象、脚本接收到的值、可用的 JavaScript，以及错误记录在哪里。

### 启用脚本

含有有效条目的 `scripts/events/*.json` 文件的资源包，会在加载时立即运行其脚本，`/rdplserver reload` 会再次加载它们。游戏配置文件中没有任何设置可以关闭事件脚本、物品脚本或 `rdpl`，日志中也不会出现因脚本被关闭或不被允许而跳过的记录。

注册表脚本是唯一的例外。它们在游戏加载时运行，因此需要 `content` 分组的 `load` 为开启（默认值），且 `vanillaClients` 为关闭（默认值）。只要改动其中任何一项，注册表脚本就永远不会运行，也不会有任何记录。在 `load` 开启、`vanillaClients` 关闭的情况下，若某条目所对应的注册表没有任何模组提供，日志会记为 `no mod provides the registry '<name>', ignoring it`。

安装了却什么也不做的脚本永远不会被关闭：应改为检查资源包 JSON 和日志（见[错误记录在哪里](#错误记录在哪里)）。

### 你的第一个脚本

这个资源包放置了一个装有金锭的箱子供使用。玩家破坏箱子时，动作栏会显示该箱子里装有多少个金锭。资源包是放在 `rdploader/` 中的一个 zip 文件，结构如下：

```
ShrineScripts.zip
  pack.mcmeta
  assets/shrine/scripts/events/break_chest.json
  assets/shrine/scripts/chest_broken.js
```

`pack.mcmeta` 是常规写法：

```json
{
  "pack": {
    "pack_format": 3,
    "description": "My first script"
  }
}
```

`assets/shrine/scripts/events/break_chest.json` 指定事件、将其过滤为箱子，并指向脚本文件：

```json
{
  "event": "block_break",
  "filter": { "block": "minecraft:chest" },
  "scriptFile": "scripts/chest_broken.js"
}
```

`assets/shrine/scripts/chest_broken.js`：

```js
var x = pos.getX();
var y = pos.getY();
var z = pos.getZ();
var gold = rdpl.world.scanAt(x, y, z, "minecraft:gold_ingot");
var handler = rdpl.world.capability(x, y, z, "items");
rdpl.actionbar("Chest held " + gold + " gold ingots, item handler: " + (handler !== null));
```

`block_break` 会交给脚本 `pos`（被破坏方块的位置）和 `rdpl`，见事件类型表。`rdpl.world.scanAt` 统计该位置容器中的金锭数量，`rdpl.actionbar` 则将文本显示给破坏方块的玩家。

试一试：

1. 把 zip 文件放入 `rdploader/`，然后启动一个世界，或在已运行的世界中执行 `/rdplserver reload`。
2. 放置一个箱子，在里面放几个金锭，然后破坏它。
3. 动作栏会显示 `Chest held 3 gold ingots, item handler: true`，其中的数字即你的数量。

如果没有任何反应，请打开游戏目录中的 `logs/rdpl.log`。键拼写有误、事件未知，或 `scriptFile` 不以 `scripts/` 开头、不以 `.js` 结尾，都会连同文件名记录在那里，并且该条目会被跳过。运行失败的脚本会记为 `Script shrine:scripts/chest_broken.js failed: ...`，并附带行号。

### 更多示例

除最后两个外，以下示例均位于 RDPLExampleScripts 资源包的 `assets/shrine/` 下。

内联的 `script` 将一段简短的脚本保存在 JSON 中，不需要 `.js` 文件。脚本的最后一个值决定结果：若为文本 `'cancel'`，则取消该事件。下面的条目在玩家手持木棍时拒绝对羊的攻击，并使木棍进入两秒冷却：

```json
{
  "event": "entity_hurt",
  "filter": { "entity": "minecraft:sheep", "item": "minecraft:stick" },
  "script": "rdpl.cooldown('minecraft:stick', 40); rdpl.actionbar('Sheep are sacred at the shrine'); 'cancel';"
}
```

使用 `rdpl.data()` 保存的数据，可以让脚本跨次运行记住信息，因为每次运行都以全新的变量开始。由 `player_login` 条目运行的 `scripts/login.js` 会统计玩家的登录次数：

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
rdpl.actionbar(rdpl.memory().get("greet")(player.getName()));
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

| 键                 | 类型   | 默认值  | 含义                                                                                                                                                                                                                                                                                              |
| ------------------ | ------ | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `replaceInventory` | 布尔值 | `false` | `true`：在发放物品之前清空玩家的物品栏                                                                                                                                                                                                                                                            |
| `items`            | 列表   | 无      | 要发放的物品栈。每项包含一个 `item`（如 `minecraft:bread`，可带 meta 或 NBT，写法与其他地方相同）、一个 `count`（1 或更大，默认为 1），以及可选的 `slot`：0 到 40 之间的数字，或 `head`、`chest`、`legs`、`feet` 或 `offhand`。槽位已被占用时按正常发放处理；值无效时会记录错误，并使用第一个空槽 |
| `once`             | 布尔值 | `true`  | `true`：每位玩家在文件出现后的第一次登录时获得物品，之后不再获得。`false`：每次登录都会发放                                                                                                                                                                                                       |

一次性标记按玩家记录，以资源包和文件名为键，因此之后添加的文件会把物品发给已经加入过的玩家。放不进背包的物品会掉落在玩家脚下。没有 `item` 或物品未知的条目会连同文件名和该条目一起记入日志，并被跳过。

`rdpl.schedule` 可以延后运行一个函数。`scripts/altar_placed.js` 会在玩家于主世界放置金块时运行，使用世界数据、玩家数据和队伍数据，生成一只羊，并在五秒后显示第二条动作栏消息：

```json
{
  "event": "block_place",
  "filter": { "dimension": "overworld", "block": "minecraft:gold_block" },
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
  rdpl.world.placeStructure("minecraft:igloo/igloo_top", pos.getX() + 3, pos.getY(), pos.getZ());
  rdpl.runCommand("playsound minecraft:entity.player.levelup master @s");
  rdpl.card("shrine:altar", "count=" + altars);
  rdpl.schedule(100, function () { rdpl.actionbar("The altar glows"); });
}
```

`loot_drop` 脚本通过 `drops` 改变生物的掉落物。这一例会从僵尸的掉落物中去掉腐肉，并加入一个绿宝石：

```json
{
  "event": "loot_drop",
  "filter": { "entity": "minecraft:zombie" },
  "scriptFile": "scripts/zombie_drops.js"
}
```

```js
for (var i = drops.size() - 1; i >= 0; i--) {
  if (String(drops.stack(i).getItem().getRegistryName()) === "minecraft:rotten_flesh") {
    drops.remove(i);
  }
}
drops.add("minecraft:emerald", 1);
```

循环从后往前计数，这样移除一组堆叠后，不会让尚未检查的堆叠发生位移。

`loot_roll` 脚本作用于任何战利品表的结果，不限于生物。下面这一例会为资源包中箱子战利品表的每次抽取添加一个绿宝石：

```json
{
  "event": "loot_roll",
  "filter": { "table": "shrine:chests/vault" },
  "script": "drops.add('minecraft:emerald', 1);"
}
```

注册表脚本会在游戏加载时添加一个物品。它的条目位于 `scripts/registries/` 中，而非 `scripts/events/`：

```json
{
  "registry": "minecraft:items",
  "scriptFile": "scripts/my_items.js"
}
```

```js
var Food = java("net.minecraft.item.ItemFood");
registry.register("shrine:script_food", new Food(4, 0.3, false));
```

名称必须位于资源包自己的命名空间中，此处为 `shrine`。该物品仍需要模型、纹理和语言条目，游戏中才能正常显示。

### 哪些 JavaScript 可以使用

引擎为 Rhino，设为 ES6 语言级别，以解释模式运行。以下可以使用：

- `var`、`let` 和 `const`，其中 `let` 和 `const` 的作用域限于所在的代码块
- 箭头函数、默认参数，以及展开与剩余参数 `...`
- 模板字符串，例如 `` `Visit ${visits}` ``
- 数组与对象的解构，可用于声明和参数中
- `for...of`、使用 `function*` 的生成器，以及 `Symbol`
- `Map`、`Set`、`WeakMap` 和 `WeakSet`
- `JSON.parse` 和 `JSON.stringify`、`Math`，包括 `**` 运算符
- `??`、`??=` 和 `?.`
- 字符串方法如 `includes`、`startsWith`、`repeat` 和 `at`，数组方法如 `includes`、`at` 和 `flatMap`，以及 `Object.assign` 和 `Object.fromEntries`

以下不能使用：

- `class`。它是解析器拒绝的保留字，因此使用它的脚本无法编译。请改用函数和对象。
- `async` 和 `await`，以及 `import` 和 `export`。
- 所有脚本中的 `Packages`。请改用 `java(className)`（见[脚本可以触及的内容](#脚本可以触及的内容)）。
- 浏览器和 Node 中的名称，如 `console`、`setTimeout` 和 `require`。脚本不会获得它们。等待请使用 `rdpl.schedule`，报告请使用日志。

每次运行都以全新的变量集开始：一次运行中设置的 `var` 在下一次运行中就不存在了。需要保留的内容请放在 `rdpl.data()` 中。一次运行在 50 毫秒后停止，调用栈深度超过 200 则失败。

### 脚本获得的值

每个事件都会把自己的值交给脚本（见事件类型表）。它们是游戏自身的对象，因此脚本调用的是 1.12.2 的 MCP 方法名，例如 `pos.getX()` 和 `player.getName()`。RDPL 会为游戏中经过混淆的成员映射可读名称；下表未列出的方法，只要有可读的 MCP 名称即可使用。以游戏类型作为参数的方法（例如 `DamageSource`）无法从事件脚本中调用，因为脚本无法构造它。

```js
var below = pos.down();
var id = String(state.getBlock().getRegistryName());
if (id === "minecraft:gold_block" && player.isCreative()) { rdpl.actionbar("Creative break at " + below.getY()); }
```

`pos`（方块位置）：

| 成员                                     | 提供的内容             |
| ---------------------------------------- | ---------------------- |
| `getX()`, `getY()`, `getZ()`             | 坐标，为数字           |
| `up()`, `down()`                         | 上方或下方一格的位置   |
| `north()`, `south()`, `east()`, `west()` | 相邻一格的位置         |
| `add(x, y, z)`                           | 按该偏移量移动后的位置 |

`state`（方块状态）：

| 成员                           | 提供的内容                           |
| ------------------------------ | ------------------------------------ |
| `getBlock()`                   | 方块                                 |
| `getBlock().getRegistryName()` | 方块 ID，例如 `minecraft:gold_block` |
| `getMaterial()`                | 方块的材质                           |
| `isFullCube()`                 | 为完整方块时为 true                  |

`entity` 和 `player`（玩家是带有更多内容的实体）：

| 成员                                         | 提供的内容                                  |
| -------------------------------------------- | ------------------------------------------- |
| `getName()`                                  | 名称；玩家的名字或生物的名字                |
| `getEntityId()`, `getUniqueID()`             | 数字 ID，以及 UUID（对其调用 `toString()`） |
| `getPosition()`                              | 其所在的方块位置                            |
| `posX`, `posY`, `posZ`                       | 精确位置，为字段                            |
| `isDead`                                     | 已被移除时为 true                           |
| `isBurning()`, `isSneaking()`, `isInWater()` | 其状态                                      |
| `getHealth()`, `getMaxHealth()`              | 有生命实体（生物或玩家）的生命值            |
| `setHealth(value)`                           | 设置有生命实体的生命值                      |
| `getHeldItemMainhand()`                      | 主手中的物品堆叠                            |
| `getEntityWorld()`                           | 其所在的世界                                |
| `getDisplayName()`（玩家）                   | 聊天中显示的名称                            |
| `getFoodStats().getFoodLevel()`（玩家）      | 玩家的饥饿值                                |
| `isCreative()`（玩家）                       | 创造模式时为 true                           |
| `addExperienceLevel(n)`（玩家）              | 给予等级                                    |
| `getTags()`（玩家）                          | 玩家身上的标签，包括 `addStage` 设置的标签  |

物品堆叠，例如 `player.getHeldItemMainhand()` 或 `drops.stack(0)`：`getCount()` 为数量，`isEmpty()` 在没有物品时为 true，`getItem().getRegistryName()` 为物品 ID，`getDisplayName()` 为名称。

普通值：

| 名称         | 在哪些事件中                                          | 含义                                                                                                                 |
| ------------ | ----------------------------------------------------- | -------------------------------------------------------------------------------------------------------------------- |
| `attacker`   | `entity_hurt`、`loot_drop`                            | 造成伤害的实体；若为坠落、火焰等则为空。使用前需先检查                                                               |
| `damageType` | `entity_hurt`、`loot_drop`                            | 文本，例如 `player`、`mob`、`fall`、`lava` 或 `drown`                                                                |
| `amount`     | `entity_hurt`                                         | 伤害值，为数字                                                                                                       |
| `from`, `to` | `dimension_change`、`entity_travel`、`portway_travel` | 维度编号：`0` 为主世界，`-1` 为下界，`1` 为末地。对于 `portway_travel`，二者为 portway 方块的 ID，物品的 `from` 为空 |
| `from`, `to` | `entity_phase`                                        | 阶段编号：`0` 为基础阶段，`1` 为第一阶段                                                                             |
| `tick`       | `server_tick`、`entity_tick`                          | 世界时间；对 `server_tick` 而言为主世界的时间                                                                        |
| `event`      | `mod_event`                                           | 由 `class` 指定类的事件对象；其可读方法可用                                                                          |
| `drops`      | `loot_drop`、`loot_roll`、`block_break`               | 掉落物列表，见事件类型表之后                                                                                         |
| `hurt`       | `entity_hurt`                                         | 伤害对象，见事件类型表之后                                                                                           |
| `swept`      | `map_reset`                                           | 重置时移除的实体数量                                                                                                 |
| `gate`       | `gate_open`、`gate_unlock`、`gate_refused`            | 闸门的键                                                                                                             |
| `portal`     | `portal_lit`、`portal_travel`                         | 传送门方块的 ID                                                                                                      |
| `portway`    | `portway_activate`、`portway_travel`                  | portway 的方块 ID                                                                                                    |
| `network`    | `portway_activate`、`portway_travel`                  | portway 所属的网络                                                                                                   |
| `container`  | `container_open`                                      | 容器的方块 ID                                                                                                        |
| `board`      | `board_move`、`board_end`                             | 棋盘名称，即 `game board start` 设置的名称                                                                           |
| `game`       | `board_move`、`board_end`                             | 游戏文件名，如 `chess`                                                                                               |
| `side`       | `board_move`                                          | 走子一方的名称                                                                                                       |
| `piece`      | `board_move`                                          | 被移动棋子的名称                                                                                                     |
| `winner`     | `board_end`                                           | 获胜一方的名称，或 `draw`                                                                                            |
| `reason`     | `board_end`                                           | 游戏结束的方式，如 `checkmate`、`resign` 或 `time`                                                                   |
| `table`      | `loot_roll`                                           | 被抽取的战利品表 ID，如 `minecraft:chests/simple_dungeon`                                                            |
| `targetType` | `loot_roll`                                           | 该战利品表的用途：`chest`、`block`、`entity`、`fishing` 或 `other`，取自其路径开头                                   |
| `card`       | `card_show`                                           | 卡牌规则的键                                                                                                         |
| `dimension`  | `entity_tick`                                         | 实体所在的维度编号，主世界为 `0`                                                                                     |
| `shooter`    | `projectile_hit`                                      | 射出弹射物的实体，没有则为 `null`                                                                                    |
| `target`     | `projectile_hit`                                      | 弹射物击中的实体，若击中方块则为 `null`                                                                              |
| `hit`        | `projectile_hit`                                      | `"entity"` 或 `"block"`，即弹射物击中的是什么                                                                        |
| `facing`     | `block_interact`、物品脚本                            | 以文本表示的面：`down`、`up`、`north`、`south`、`west` 或 `east`                                                     |

`rdpl.level` 为服务器世界。`rdpl.level.getBlockState(pos)` 返回方块状态，`rdpl.level.getTotalWorldTime()` 返回世界时间，`rdpl.level.getMoonPhase()` 返回 0 到 7 的月相，`0` 为满月，`4` 为新月，与生成条件中 `moonPhases` 所用的数字相同。

### 错误记录在哪里

每条脚本消息都会记录到游戏目录中的 `logs/rdpl.log`。运行失败的脚本不会使游戏崩溃，也不会停止其他脚本。日志中的名称，文件为 `<namespace>:<path>`，例如 `shrine:scripts/chest_broken.js`；内联脚本则为 `<entry file id>#<number>`。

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
| 计划函数失败                  | `Script scheduled function of <name> took longer than 50 ms, stopped`，或 `Script scheduled function of <name> failed: <message>`                                                                                                                                                                                                                                                                                                                   |
| 计划函数过多                  | `Script scheduler: too many scheduled script functions, dropped`，仅记录一次。此后 `rdpl.schedule` 会丢弃更多函数且不再记录日志，直到队列清空                                                                                                                                                                                                                                                                                                       |
| 单个脚本的计划函数过多        | `Script scheduler: <name> has <N> scheduled functions waiting, dropped one`，每个脚本在队列清空前仅记录一次。`N` 为 `maxScheduledPerScript`，之后的函数会被丢弃且不再记录日志                                                                                                                                                                                                                                                                       |
| 超出游戏刻预算                | `Scripts used the <N> ms budget of this tick, the rest wait for the next tick`，每个游戏刻仅记录一次。`N` 为 `tickBudgetMs`。此后将开始的脚本运行会被跳过，直到下一个游戏刻，到期的计划函数则留在队列中等待                                                                                                                                                                                                                                         |
| 超过 `errorLogLimit`          | `Script <name> has logged <N> errors, its later errors are not logged until the next reload`，每个脚本在超过 `N` 次后的第一个错误处记录一次。`N` 为 `errorLogLimit`                                                                                                                                                                                                                                                                                 |
| `when` 脚本失败或超时         | 配方规则记为 `Entry <id> is held back: its when script <name> failed`，卡片、区域和事件记为 `The when script <name> failed, so the entry it gates is held back`。该条目被跳过，包中其余部分照常运行                                                                                                                                                                                                                                                 |
| 条目无法加载                  | `<file id>: <reason>, ignoring it`，原因列于事件表和注册表表之下                                                                                                                                                                                                                                                                                                                                                                                    |

未能编译的脚本会一直保持失败状态，直到 `/rdplserver reload`；修复文件后重新加载。脚本中的 `Packages` 并不是被拒绝：这个名称根本不存在，日志会记录 `Script <name> failed:` 及相应的引用错误。

### 脚本事件

`<namespace>/scripts/events/*.json`

文件名可自行选择，只读取文件夹，多个文件会叠加生效。每个文件是一个条目：要监听的事件、一个可选的过滤器，以及事件触发时要运行的脚本。

```json
{
  "event": "block_place",
  "filter": { "block": "#ftb:trophies" },
  "scriptFile": "scripts/trophy_altar.js"
}
```

```json
{
  "event": "raid_wave",
  "filter": { "raid": "mypack:night_raid" },
  "script": "rdpl.runCommand('say Wave ' + wave + ' of ' + waves + ' is coming');"
}
```

```json
{
  "event": "board_end",
  "filter": { "game": "chess" },
  "script": "rdpl.runCommand('say ' + board + ' ended, ' + winner + ' won');"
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
| `bus`         | 仅 `mod_event`                | 文本                                                 | `forge`                                     | 类所发布到的事件总线，即 `forge`、`terrain_gen` 或 `ore_gen`。见下文                                                                                                                                                                                                                              |
| `subclasses`  | 仅 `mod_event`                | 布尔值                                               | `false`                                     | `true` 时，也会为每个继承 `class` 的事件类运行该条目                                                                                                                                                                                                                                              |
| `hook`        | 仅 `mod_event`                | 对象                                                 | 无                                          | 通过另一个模组的方法监听，而不是 Forge 事件。它代替 `class`，见下文“加载器总线之外的钩子”                                                                                                                                                                                                         |
| `when`        | 否                            | 对象                                                 | 无                                          | 各类文件通用的条件，写法与对话中的 `when` 相同：`advancement`、`dimension`、带 `objective` 的 `scoreAtLeast`、`team`、`data`、`gate` 等。条件针对事件所涉及的玩家检查；没有玩家的事件永远不会通过 `when`                                                                                          |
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
| `biomes`      | 生物群系名称，或其列表                                         | 事件所在位置的生物群系，名称与卡牌规则中的 `biomes` 相同                                               |
| `raid`        | 袭击 ID，或其列表                                              | 事件所涉及的袭击，用于 `raid_start`、`raid_wave` 和 `raid_end`。不带命名空间的名称使用包文件的命名空间 |
| `caveRegions` | 洞穴区域键，或其列表                                           | 事件所在位置的洞穴区域。不带命名空间的键使用包文件的命名空间                                           |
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
| `gate`        | 闸门键或其列表                                                 | 闸门，用于 `gate_` 事件                                                                                |
| `portal`      | 方块 ID 或其列表                                               | 传送门方块，用于 `portal_lit` 和 `portal_travel`                                                       |
| `portway`     | 方块 ID 或其列表                                               | 通道方块，用于 `portway_` 事件                                                                         |
| `network`     | 网络名称或其列表                                               | 网络，用于 `portway_refused` 和 `portway_arrive`                                                       |
| `container`   | 方块 ID 或其列表                                               | 容器方块，用于 `container_open` 和 `container_close`                                                   |
| `table`       | 战利品表 ID 或其列表                                           | 战利品表，用于 `loot_roll`                                                                             |
| `targetType`  | `chest`、`block`、`entity`、`fishing` 或 `other`，或它们的列表 | 战利品表的类别，用于 `loot_roll`                                                                       |
| `zone`        | 区域名称或其列表                                               | 区域，用于 `zone_denied`                                                                               |
| `lock`        | 锁名称或其列表                                                 | 物品锁，用于 `item_lock_hit`                                                                           |
| `group`       | 回合组名称或其列表                                             | 回合组，用于 `turn_start` 和 `turn_end`                                                                |
| `data`        | 数据键或其列表                                                 | 发生变化的数据，用于 `data_change`                                                                     |

没有方块的事件永远不会匹配 `block` 过滤器，因此带有 `block` 键的 `entity_hurt`、`entity_spawn`、`entity_despawn` 或 `player_login` 条目永远不会运行。

`item` 过滤器会检查以下这些手：

- `entity_hurt`：攻击者的主手，攻击者可以是生物。
- `block_break` 和 `player_login`：玩家的主手。
- `block_place`：玩家放置方块时所用的手。若放置者不是玩家，则为放置者的主手。
- `item_use`、`item_consume`、`item_craft`、`item_pickup`、`item_toss` 和 `trade`：该事件所涉及的物品堆，即被使用、合成、拾取、丢弃或在交易中获得的物品堆。`block_harvest` 和 `weight_tier`：玩家的主手。

除下面列出的值外，每种事件都会提供 `pos`、`entity`、`player` 和 `item`，因此脚本无需判断自己是为哪一种事件运行的。`pos` 为事件的位置（`server_tick` 和 `map_reset` 为世界原点）。`entity` 为事件所涉及的实体，否则为 `null`。`player` 在该实体为玩家时即为该实体；否则为事件背后的玩家，如攻击者或击杀者，若没有则为 `null`。`item` 为 `item` 过滤器所检查的物品堆，没有时为空。下面的值是事件自行添加或命名的。`mod_event` 会从其事件中获得同样的四个值。

事件类型：

| 事件                 | 触发时机                                                                                                                                                                                 | 脚本获得的值                                                                                                          | `"cancel"` 是否有效    |
| -------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | --------------------------------------------------------------------------------------------------------------------- | ---------------------- |
| `block_place`        | 方块被放置                                                                                                                                                                               | `rdpl`、`pos`、`state`、`entity`（放置者）                                                                            | 是                     |
| `block_break`        | 玩家破坏方块                                                                                                                                                                             | `rdpl`、`pos`、`state`、`player`                                                                                      | 是                     |
| `entity_hurt`        | 任何生物（包括玩家）即将受到伤害。对其免疫伤害的实体、已经死亡的实体，或对火焰伤害具有抗性的实体，不会触发                                                                               | `rdpl`、`entity`、`attacker`、`damageType`、`amount`                                                                  | 是                     |
| `entity_spawn`       | 生物第一次进入世界（不含玩家）                                                                                                                                                           | `rdpl`、`entity`                                                                                                      | 是，且该实体不会出现   |
| `entity_despawn`     | 生物消失，或实体变种的计时移除使其消失                                                                                                                                                   | `rdpl`、`entity`                                                                                                      | 是                     |
| `player_login`       | 玩家加入                                                                                                                                                                                 | `rdpl`、`player`                                                                                                      | 否                     |
| `player_tick`        | 每 `every` 刻一次，对每名玩家，在该刻之后                                                                                                                                                | `rdpl`、`player`、`pos`                                                                                               | 否                     |
| `server_tick`        | 每 `every` 刻一次，整体运行一次，在该刻之后                                                                                                                                              | `rdpl`（主世界）、`tick`（世界时间）                                                                                  | 否                     |
| `dimension_change`   | 玩家已到达另一个维度                                                                                                                                                                     | `rdpl`、`player`、`from`、`to`（维度编号）                                                                            | 否                     |
| `loot_drop`          | 生物已死亡，其掉落物即将出现（`"cancel"` 会清空掉落物）                                                                                                                                  | `rdpl`、`entity`、`attacker`、`damageType`、`drops`                                                                   | 是                     |
| `entity_travel`      | 实体即将前往另一个维度                                                                                                                                                                   | `rdpl`、`entity`、`from`、`to`（维度编号）                                                                            | 是，且该实体留在原处   |
| `rocket_launch`      | 火箭（Galacticraft、Extra Planets 或 GalaxySpace）飞向太空：由发射控制器在闸门和等级检查通过后发出（`"cancel"` 会使其返航），或前往星球地图（`to` 为其当前维度，cancel 无效）            | `rdpl`、`entity`（火箭）、`rocket`（同上）、`player`（乘客，无人驾驶的火箭为空）、`from`、`to`                        | 有效，火箭返航         |
| `rocket_land`        | 火箭（Galacticraft、ExtraPlanets 或 GalaxySpace）飞行后降落在着陆台上                                                                                                                    | `rdpl`、`entity`（火箭）、`player`（乘客，无人驾驶时为空）、`to`（降落所在的维度）                                    | 否                     |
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
| `entity_tick`        | 每 `every` 刻（20）一次，对每个已加载的非玩家实体运行。过滤器：`entity`、`dimension`、`biomes`、`caveRegions`                                                                            | `rdpl`、`entity`、`pos`、`tick`、`dimension`                                                                          | 否                     |
| `projectile_hit`     | 箭矢、火球或投掷物击中实体或方块。`entity` 即弹射物，因此 `entity` 过滤器命名的是它，如 `minecraft:arrow`。过滤器：`entity`、`dimension`、`biomes`                                       | `rdpl`、`entity`（弹射物）、`shooter`、`target`、`hit`（`"entity"` 或 `"block"`）、`pos`、`player`（由玩家射出时）    | 是，且撞击即停止       |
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
| `loot_roll`          | 战利品表已被抽取，其掉落物即将出现：箱子、方块、生物或钓鱼收获。`"cancel"` 会清空掉落物                                                                                                  | `rdpl`、`pos`、`entity`、`player`、`drops`、`table`、`targetType`                                                     | 是，并清空掉落物       |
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
| `key_press`          | 玩家按下包中的某个键位，在该键位的 `runs` 开始之后。键位的 `cooldown` 先生效，因此冷却期内的按键不会触发任何内容。见键位文件                                                             | `rdpl`, `player`, `keybind`（键位的 ID）                                                                              | 否                     |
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
| `sleep_start`        | 玩家入睡                                                                                                                                                                                 | `rdpl`、`player`                                                                                                      | 否                     |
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

最终值为文本 `"cancel"` 的脚本会取消事件，适用于表中标明的事件。`item_consume` 和 `item_pickup` 是例外：它们各自触发两次，并通过 `phase` 区分。带有 `cancel` 或 `denyCancels` 的条目在 `start` 或 `before` 时运行，其他条目则在 `finish` 或 `after` 时运行，因此仅返回 `"cancel"` 的脚本无法取消这两个事件。若区域规则或其他模组已取消某个事件，则任何脚本都不会看到它。`entity_despawn` 不会因击杀、区块卸载或 `/kill` 而触发。

每个带有筛选键的事件都会读取 `dimension`、`biomes`、`caveRegions`、`structure`、`season` 和 `claim`；当玩家或实体可能涉及其中时，还会读取 `team` 和 `rank`。有两个例外：

- `level_tick`、`environment_change` 和 `season_change` 只读取 `dimension` 和 `season`。
- `server_tick`、`server_started`、`server_stopping`、`round_start`、`round_end` 以及 `pack:` 事件不读取任何键。

`rank` 接受等级定义的键，或键的列表；事件所涉及的实体带有其中任一等级时即匹配。没有命名空间的键采用筛选器所在包文件的命名空间。实体没有等级的事件永远不会匹配带 `rank` 的筛选器。`rdpl.rank(entity)` 以文本形式给出脚本可用的同一个键，没有等级的实体则返回空字符串。生物的等级在其加入世界时掷定，`entity_spawn` 在此之后运行，因此 `rdpl.rank(entity)` 在 `entity_spawn` 脚本中已能给出答案。

过滤器中若含有事件不读取的键，该条目会被跳过，日志中会写明 `the <event> event does not read the filter key '<key>', skipping the entry`。

关于这些事件的补充：

- `entity` 接受 ID，以及类别 `#monster`、`#creature`、`#ambient`、`#water_creature` 和 `#skeleton`。
- 在 `loot_drop` 中，`entity` 为死亡的生物，`item` 为其击杀者手持的物品。在 `entity_travel` 中，`entity` 为正在旅行的实体。
- `loot_roll` 在战利品表的每次抽取时触发，位于禁用物品的掉落物被移除之后。它对所有战利品表都会触发，包括生物的死亡战利品表，因此生物死亡时 `loot_drop` 和 `loot_roll` 都会触发。`entity` 为该战利品表所属的生物，箱子的抽取则为空。`player` 为击杀生物或打开箱子的玩家；若抽取不是由玩家引起的（如漏斗或命令），则为空。`pos` 取生物的位置，否则取玩家的位置，再否则为世界原点。
- `table` 和 `targetType` 可以是一个值，也可以是列表。`table` 可以匹配完整的 ID（如 `shrine:chests/vault`），也可以匹配去掉命名空间后的 ID（如 `chests/vault`）。`targetType` 对于以 `chests/` 开头的路径为 `chest`，`blocks/` 为 `block`，`entities/` 为 `entity`，`gameplay/fishing` 为 `fishing`，其他路径为 `other`。
- `loot_roll` 脚本不会因为自身的命令引起的抽取而再次触发。
- `player_tick` 和 `server_tick` 默认每 20 刻运行一次，除非 `every` 另有设定。
- `server_tick` 为整个服务器运行一次，使用主世界的时钟，没有玩家。
- `detector_change` 在世界刻结束时触发，位于方块的 `powered` 状态改变之后。`state` 为翻转后检测器的状态，`powered` 为新值。它没有玩家，也无法取消，因此 `runs` 中的卡牌或对话框需要 `runsFor` 为 `everyone`、`dimension` 或 `claim`。紧挨着电源放置的检测器不会因其已有的电源而触发。

新增类型之一的脚本若失败或超过时间限制，会被关闭直到下次重新加载，日志中会写明 `Script <name> is turned off until the next reload`。其他事件的脚本则继续运行。

新增的类型：

```json
{
  "event": "entity_death",
  "filter": { "entity": "#monster", "dimension": "0" },
  "script": "rdpl.actionbar('A monster died at ' + pos.getX() + ' ' + pos.getZ());"
}
```

```json
{
  "event": "rocket_launch",
  "filter": { "dimension": "0", "entity": "galacticraftcore:rocket_t1" },
  "script": "to == 5 ? 'cancel' : 'go';"
}
```

- `map_reset` 在主世界中、地图重置完成时触发一次；`swept` 为重置移除的实体数量。它没有 `entity` 或 `player`。
- `gate_open` 在门为玩家打开时触发，卡牌或命令打开门时也会触发；`gate` 为门的键。`gate_unlock` 在同一时刻触发；`gate_refused` 在门把玩家挡回时触发，无论是来自传送门、portway 还是容器升级。
- `portal_lit` 和 `portal_travel` 在 `portal` 中给出传送门方块，`portway_activate` 和 `portway_travel` 在 `portway` 中给出 portway 方块及其 `network`；`portway_travel` 还会把 `from` 设为离开的 portway（物品则为空），`to` 设为前往的 portway，`container_open` 在 `container` 中给出容器方块。它们各自读取 `dimension`、`entity`、`item`、`rank`、`biomes` 和 `caveRegions` 筛选键，以及其自身名称对应的键：`gate_open`、`gate_unlock` 和 `gate_refused` 为 `gate`，其余分别为 `portal`、`portway` 或 `container`。该值可以是一个 ID、像 `ember_portal` 这样的裸路径，或它们的列表。

```json
{
  "event": "container_open",
  "filter": { "container": "mypack:vault" },
  "script": "if (!rdpl.gate('mypack:ember').open()) { rdpl.actionbar('The vault is sealed'); 'cancel'; }"
}
```

- `firework_burst` 在带有 `firework` 的物品的火箭引爆时触发；`firework` 为物品名称，`pos` 为爆炸的方块位置。它没有 `player`。
- `card_show` 在卡牌规则向玩家展示其卡牌之后触发；`card` 为规则的键。
- `board_move` 在走完一步之后、结束该局之前触发；`from` 和 `to` 为文本形式的格子，如 `e2`；`player` 为走子一方的第一位在线玩家，电脑走子时为空。`board_end` 在结果确定时触发，没有 `player`。两者都把 `pos` 设为棋盘的起始位置。
- `bell_ring` 在包中的钟方块响起之前于服务器上触发，无论是玩家点击、弹射物击中还是红石供能。`pos` 和 `state` 为钟的，`player` 为点击它的玩家，弹射物或红石触发时为空；`"cancel"` 会让钟保持无声。它除 `dimension` 外也读取 `block` 筛选键。
- 被取消的 `projectile_hit` 会让弹射物继续飞行：它不会被移除，不造成伤害，也不会嵌入目标中。该条目会对弹射物穿过的每个实体或方块各运行一次；同一目标内之后的刻会被取消，不会再次运行。厚墙会对弹射物穿过的每个方块各运行一次。

```json
{
  "event": "bell_ring",
  "filter": { "block": "mypack:town_bell" },
  "script": "'cancel';"
}
```

- `hearts_change` 在心数奖励或损失已发放并已应用之后触发；`reward` 为条目的 `id`，`loss` 在损失时为 `true`。它读取 `dimension`、`entity`、`item`、`rank`、`biomes` 和 `caveRegions` 筛选键，`player_downed`、`player_revived` 和 `exposure_level` 同样如此。
- `player_downed` 在倒地玩家的卡牌规则之后触发；`by` 为造成这一击的实体，没有则为空。`player_revived` 在队友复活玩家之后触发；`by` 为复活者。
- `exposure_level` 在玩家某种危害的等级发生变化时、卡牌之后触发；`hazard` 为危害的文件名，`from` 和 `to` 为旧等级和新等级，`0` 表示未暴露。玩家加入后的第一次读数不会触发它。
- `round_start` 在一局开始时于主世界中触发一次，在 `round_start` 卡牌之前。`round_end` 在一局的目标结束时于主世界中触发一次，在 `round_end` 卡牌之前；`objective` 为目标的名称，`winner` 为获胜者的显示名称，本局没有获胜者时为空。两者都没有 `entity` 或 `player`，也都不读取筛选键。
- `team_join` 和 `team_leave` 在 `team_joined` 和 `team_left` 卡牌之后触发，针对在线玩家；`team` 为队伍名称，`teamName` 为其显示名称。从一支队伍转到另一支队伍时，先触发 `team_leave` 再触发 `team_join`。`intro_done` 在玩家看完世界介绍后触发，每次展示一次。这三者都读取 `dimension`、`entity`、`item`、`rank`、`biomes` 和 `caveRegions` 筛选键。

```json
{
  "event": "hearts_change",
  "script": "if (reward == 'brave' && !loss) { rdpl.actionbar('Hearts now ' + rdpl.hearts()); }"
}
```

- `dice_roll` 针对每一次命名了所掷之物的掷骰触发：`coin`、如 `2d6` 的记号、包中的骰子或牌组。`what` 为该名称，记号按 `roll` 卡牌键的读取方式完整写出；`total` 为掷出的数值（牌组则为抽出的牌在牌组中的位置，从 1 开始计）。挑选玩家、队伍或决胜获胜者的掷骰不触发任何事件。它读取 `dimension`、`entity`、`item` 和 `rank`。
- `order_done` 在工单完成时触发，每位获得奖励的玩家各触发一次，在工单自身的奖励之后；`sign` 为工单的 `sign` 词，没有则为空。
- `player_logout` 在玩家离开服务器时触发。`player_respawn` 在玩家重生或从末地返回后触发。
- `player_death` 在玩家死亡时触发，`entity_death` 在其他任何活体实体死亡时触发，二者都在掉落物出现之前。它们与 `entity_hurt` 一样带有 `attacker` 和 `damageType`。`"cancel"` 会阻止 `entity_death`，并由 `saveHealth` 设定实体最终剩余的生命值；对 `player_death` 则不起作用。`entity` 为死亡的那个实体。
- `block_interact` 在玩家右键点击方块时于服务器上触发，每只手各一次。它带有 `state`、`facing`（以文本形式给出被点击的面）和 `hand`，`"cancel"` 会阻止此次点击。除 `dimension`、`entity` 和 `item` 外，它还读取 `block` 筛选键。
- `entity_hurt` 还会获得 `hurt`。`hurt.getAmount()` 为伤害值，`hurt.setAmount(value)` 用一个零或更大的数替换它。两者都是护甲减免前的伤害，因此护甲和附魔仍会减少实体最终承受的伤害；设为零则取消本次攻击的伤害。
- `loot_drop` 在脚本返回 `"cancel"` 时清除该生物的全部掉落物。
- `block_break` 带有 `drops`，这是一个对象，提供 `drops.clear()`（移除该方块的全部掉落物）和 `drops.add(item, count)`（每次破坏添加一组最多 32 个的堆叠）。只有在方块会掉落物品且破坏未被取消时，它才会改变掉落物。

`drops` 在 `loot_drop` 中是该生物掉落物的列表。`drops.size()` 统计数量，`drops.stack(index)` 为某一位置的物品堆叠，`drops.remove(index)` 移除其中一项，`drops.clear()` 全部移除，`drops.add(item, count)` 添加一组堆叠，它会出现在生物死亡的位置。每次死亡，脚本最多可添加 32 组堆叠。超出时脚本会停止，并显示 `A loot_drop script can add at most 32 stacks`；未知物品或数量小于 1 会以 `Unknown item` 停止，与其他脚本错误相同。

在 `loot_roll` 中，`drops` 是该战利品表抽取出的掉落物列表，方法相同。32 个堆叠的上限按每次抽取分别计算，报错信息为 `A loot_roll script can add at most 32 stacks`。

`mod_event` 让脚本可以按类名监听其他模组或游戏本身的事件。将完整类名填入 `class`。出现以下情况时，日志会说明原因并忽略该条目：

- 缺少 `class`：`a mod_event needs a class`。
- 类不存在：`the class <name> was not found`。
- 该类不是可监听的事件类：`the class <name> is not a Forge event`。
- `bus` 不是已知的总线：`the bus <bus> is not known, use one of forge, terrain_gen, ore_gen, ignoring it`。
- 该类是抽象类且 `subclasses` 不为 `true`：`the class <name> is abstract, so Forge never posts it; add "subclasses": true, ignoring it`。

`forge` 是大多数事件所在的总线，也是默认值。`net.minecraftforge.event.terraingen` 包中的一些世界生成事件位于各自的总线上。在 `terrain_gen` 上的有：`InitNoiseGensEvent`、`InitMapGenEvent`、`PopulateChunkEvent$Populate`、`DecorateBiomeEvent$Decorate`、`SaplingGrowTreeEvent`、`WorldTypeEvent$BiomeSize`、`WorldTypeEvent$InitBiomeGens`、`BiomeEvent$GetVillageBlockID` 和 `BiomeEvent$CreateDecorator`。在 `ore_gen` 上的有：`OreGenEvent$Pre`、`OreGenEvent$Post` 和 `OreGenEvent$GenerateMinable`。该包中的其他事件，如 `PopulateChunkEvent$Pre` 和 `DecorateBiomeEvent$Post`，仍在 `forge` 上。若条目的类发布在与其 `bus` 不同的总线上，该条目会被保留，日志会警告 `<name> is posted on the <its bus> bus, never on the <bus> bus, so this entry never runs; set "bus": "<its bus>"`。每个被保留的条目都会记录一行 `mod_event hears <name> on the <bus> bus`，因此日志能显示每个条目所监听的内容。

除非 `subclasses` 为 `true`，否则只有这个确切的类会触发脚本。为 `true` 时，任何继承 `class` 的类的事件也会触发脚本，并且日志行以 `, and every event that extends it` 结尾。脚本只在服务器线程上运行，所用的世界是事件的实体或世界所在的世界；若事件两者都没有，则用主世界。脚本自己引起的同类事件不会再次运行该脚本。脚本获得 `rdpl`、`event`（事件对象）和 `player`（事件所涉及的玩家，或为 `null`）。对于铁砧更新（`net.minecraftforge.event.AnvilUpdateEvent`），该玩家是站在铁砧旁的玩家，脚本在该玩家所在的维度中运行。对于附魔等级事件（`net.minecraftforge.event.enchanting.EnchantmentLevelSetEvent`），脚本在附魔台所在的维度中运行，`pos` 为附魔台，`player` 为距其 8 格以内最近的玩家，没有则为 `null`。`mod_event` 的 `filter` 接受 `dimension`，并接受事件所涉及实体的 `rank`。`every` 及其他键的作用与任何事件相同。当事件可以取消时，返回 `"cancel"` 会取消该事件。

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

`<namespace>/keybinds/*.json`（RDPL 客户端）

文件名由你自行选择，只读取该文件夹，多个文件会叠加生效。每个文件声明一个按键。客户端会将它加入控制界面，归入其 `category` 分组下。

```json
{ "key": "key.keyboard.g", "name": "Open the guild board", "category": "My Pack", "runs": "mypack:board/open", "cooldown": 20, "command": "board" }
```

玩家按下该键时，客户端只向服务器发送键位的 ID。服务器随后为该玩家开始 `runs`（如果有），并触发该键位的所有 `key_press` 脚本条目。两者都要等待 `cooldown`，以刻计算，并同时在客户端和服务器上检查。客户端只能说明按下了哪个已声明的按键，因此键位不需要客户端脚本，也不需要可接受值的列表。

键位的 ID 为其命名空间加文件名（去掉 `.json`），例如 `mypack:board`。`key_press` 条目通过 `keybind` 过滤键来指定它。

`command` 为原版客户端提供同样的动作：通过包命令运行它，效果与按下该键相同，冷却、函数和 `key_press` 条目都一致。

键位是 RDPL 客户端才有的功能，和材质一样，原版客户端上不会出现这个按键。在 1.12.2 上，由资源重载添加的键位无需重启即可出现。

| 键         | 必需 | 值         | 默认值 | 作用                                                                                                                                           |
| ---------- | ---- | ---------- | ------ | ---------------------------------------------------------------------------------------------------------------------------------------------- |
| `key`      | 是   | 按键名称   | 无     | 游戏认识的按键，如 `key.keyboard.g`。未知名称会记入日志，且该键不会被注册                                                                      |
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

`<namespace>/hud/*.json`（RDPL 客户端）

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

| 键         | 必需 | 值                       | 默认值 | 作用                                                                                                         |
| ---------- | ---- | ------------------------ | ------ | ------------------------------------------------------------------------------------------------------------ |
| `synced`   | 否   | 同步值名称               | 无     | 下面各键所检查的同步值。没有 `synced` 时，它们不检查任何内容                                                 |
| `is`       | 否   | 文本、数字或 true/false  | 无     | 与 `synced` 一起使用：该值必须等于此值                                                                       |
| `isNot`    | 否   | 文本、数字或 true/false  | 无     | 与 `synced` 一起使用：该值不得等于此值                                                                       |
| `atLeast`  | 否   | 数字                     | 无     | 与 `synced` 一起使用：该值必须是数字，且等于或高于此值                                                       |
| `atMost`   | 否   | 数字                     | 无     | 与 `synced` 一起使用：该值必须是数字，且等于或低于此值                                                       |
| `above`    | 否   | 数字                     | 无     | 与 `synced` 一起使用：该值必须是数字，且严格高于此值                                                         |
| `below`    | 否   | 数字                     | 无     | 与 `synced` 一起使用：该值必须是数字，且严格低于此值                                                         |
| `set`      | 否   | 布尔值                   | `true` | 与 `synced` 一起使用：`true` 要求该值已设置，包括由默认值设置。`false` 则仅在该值未设置时显示该行            |
| `data`     | 否   | 一项检查或其列表         | 无     | 与同步数据一节中的检查相同，每一项都必须成立                                                                 |
| `stage`    | 否   | 阶段名称，或列表         | 无     | 仅当客户端持有所列的全部阶段时显示                                                                           |
| `notStage` | 否   | 阶段名称，或列表         | 无     | 客户端持有所列任一阶段时隐藏                                                                                 |
| `holds`    | 否   | 物品 ID、`#` 标签或 `*`  | 无     | 仅当主手或副手持有匹配的物品时显示                                                                           |
| `screen`   | 否   | `none`、`any` 或界面类名 | any    | `none` 仅在没有界面打开时显示，`any` 仅在有界面打开时显示。类名（如 `GuiInventory`）则匹配该界面，忽略大小写 |
| `when`     | 否   | 对象                     | 无     | 条件写法与[客户端事件](#客户端事件)相同。仅限服务器的键会记录一条错误并被忽略，其他键仍然有效                |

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

`assets/<namespace>/scripts/client/*.json`（RDPL 客户端）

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
{ "event": "client_event", "class": "net.minecraftforge.client.event.GuiScreenEvent$InitGuiEvent$Post", "script": "rdpl.actionbar('Opened ' + event.getGui().getClass().getSimpleName());" }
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

| 键           | 必需                | 值                                             | 默认值    | 作用                                                                               |
| ------------ | ------------------- | ---------------------------------------------- | --------- | ---------------------------------------------------------------------------------- |
| `requires`   | 否                  | 字符串列表                                     | 无        | 必须存在的模组 ID、包命名空间或 `config:` 选项                                     |
| `event`      | 是                  | 上面十种类型之一                               | 无        | 事件的类型。未知或缺失的类型会记入日志，该条目被忽略                               |
| `every`      | 否                  | 整数刻，至少为 1                               | `20`      | 客户端刻之间的运行间隔，仅对 `client_tick` 有效                                    |
| `filter`     | 否                  | 对象                                           | 全部      | 上面的过滤键                                                                       |
| `when`       | 否                  | 对象                                           | 无        | 客户端能够检查的条件。客户端无法读取的键会使该条目被拒绝，日志会写明该键（见下文） |
| `show`       | 否                  | HUD 文件 ID 列表                               | 无        | 重新显示这些 HUD 元素，如 `mypack:mana`                                            |
| `hide`       | 否                  | HUD 文件 ID 列表                               | 无        | 隐藏这些 HUD 元素，直到同一 ID 的 `show` 运行为止                                  |
| `sound`      | 否                  | 声音事件 ID                                    | 无        | 播放此声音。未注册的 ID 会记入日志一次，且不播放任何内容                           |
| `volume`     | 否                  | 数字                                           | `1.0`     | 声音的音量                                                                         |
| `pitch`      | 否                  | 数字                                           | `1.0`     | 声音的音调                                                                         |
| `line`       | `debug_text` 必需   | 含 `{name}` 占位符的文本                       | 无        | 添加的 F3 行。仅允许用于 `debug_text`，且在那里必需                                |
| `side`       | 否                  | `left` 或 `right`                              | `left`    | 该行所在的 F3 列。仅用于 `debug_text`                                              |
| `color`      | 否                  | 十六进制颜色                                   | `#000000` | 方框的颜色。仅用于 `block_highlight`                                               |
| `alpha`      | 否                  | 0 到 1 之间的数字                              | `0.4`     | 方框的透明度。仅用于 `block_highlight`                                             |
| `script`     | 否                  | 文本                                           | 无        | 要运行的内联 JavaScript，参见[客户端脚本](#客户端脚本)。不可与 `scriptFile` 同用   |
| `scriptFile` | 否                  | 路径                                           | 无        | `scripts/` 下同一命名空间中、以 `.js` 结尾的路径                                   |
| `key`        | `key_press` 必需    | 键位 ID                                        | 无        | 条目所监听的键位，如 `mypack:board`。仅用于 `key_press`                            |
| `class`      | `client_event` 必需 | 文本                                           | 无        | 要监听的事件类的完整名称，与 `mod_event` 中相同。仅用于 `client_event`             |
| `priority`   | 否                  | `highest`、`high`、`normal`、`low` 或 `lowest` | `low`     | 事件监听所使用的优先级。仅用于 `client_event`                                      |
| `bus`        | 否                  | `forge`、`terrain_gen` 或 `ore_gen`            | `forge`   | 该类所发布到的事件总线。仅用于 `client_event`                                      |
| `subclasses` | 否                  | 布尔值                                         | `false`   | `true` 时，条目还会针对继承 `class` 的每个事件类运行。仅用于 `client_event`        |

客户端可以检测 biomes、dimension、时钟键、season、environments、advancement、gameMode、worn、holds、data、阶段标签、team、notTeam、anyTeam 和 dietAtLeast。它无法检测 structures、caveRegions、gate、portway、network、via，以及带有 scoreAtLeast、luckAtLeast 或 luckAtMost 的 objective，使用这些键的条目会被跳过并报错。此类条目会记入日志，内容为 `when keys ... are only testable on the server, so a client event cannot use them; ignoring the entry`。其余的 `when` 键与服务器端用法相同。带有 `script` 的 `when` 同样会被拒绝：`a client event cannot use a when script, ignoring the entry`。

#### 客户端脚本

客户端条目带有 `script` 或 `scriptFile` 时，每次事件触发都会在客户端线程上运行它，且在条目的 `filter` 和 `when` 通过之后。脚本获得客户端的 [客户端 rdpl 对象](#客户端-rdpl-对象)、`player`（注明的情况下可能为 `null`），以及其类型对应的值：

| 类型                                                           | 脚本还会获得                                                                                                                       | `"cancel"` 的结果                          |
| -------------------------------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------- | ------------------------------------------ |
| `client_start`、`client_login`、`client_logout`、`client_tick` | 除此之外没有其他内容。`client_start` 和 `client_logout` 没有玩家，因此 `player` 为 `null`                                          | 跳过该条目自身的 `show`、`hide` 和 `sound` |
| `tooltip`                                                      | `item`（物品堆）、`lines`（提示行，以列表形式提供，脚本可就地编辑），`advanced`（按下 F3+H 时为 true）。`filter.item` 用于选择物品 | 无                                         |
| `screen_open`                                                  | `screen`（新界面的简单类名，如 `GuiInventory`），以及 `title`（容器界面的容器名称，否则为空）                                      | 界面不打开，之后的条目也不再运行           |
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

`<namespace>/scripts/registries/*.json`

文件名可自行选择，只读取文件夹，多个文件会叠加生效。注册表脚本会在游戏加载时向游戏注册表添加对象，这是资源包单靠其他方式无法做到的。它需要 `content` 分组中的 `load` 开启、`vanillaClients` 关闭，与方块和物品相同。

```json
{
  "registry": "minecraft:items",
  "scriptFile": "scripts/my_items.js"
}
```

```js
var Food = java("net.minecraft.item.ItemFood");
registry.register("mypack:script_food", new Food(4, 0.3, false));
```

| 键           | 必需   | 值         | 默认值 | 作用                                                                              |
| ------------ | ------ | ---------- | ------ | --------------------------------------------------------------------------------- |
| `requires`   | 否     | 字符串列表 | 无     | 必须存在的模组 ID、资源包命名空间或 `config:` 选项，与任何定义中的写法相同        |
| `registry`   | 是     | 注册表名称 | 无     | 要添加到的注册表，使用 Forge 的名称，例如 `minecraft:items` 或 `minecraft:blocks` |
| `script`     | 二选一 | 文本       | 无     | 要运行的内联 JavaScript                                                           |
| `scriptFile` | 二选一 | 路径       | 无     | `scripts/` 下同一命名空间中、以 `.js` 结尾的路径                                  |

脚本只运行一次，即该注册表在所有模组完成自身注册之后开始接受注册时运行。它会获得两个值：

- `registry` 只有一个方法 `register(name, object)`，会以 `name` 添加 `object`。
- `java(className)` 按完整类名返回一个 Java 类，使脚本能够构造该对象。每种脚本都能使用它，而不只是注册表脚本。类不存在时会显示 `The class <name> was not found`。

脚本不会获得 `rdpl`，因为此时还不存在世界。

`register` 在以下情况下会记录日志且不注册该对象，脚本则继续运行：

- 对象不是该注册表所持有的类型：`is not a <type>, not registering it`。
- 名称不在资源包自己的命名空间中：`is not in the pack namespace <namespace>, not registering it`。
- 名称已被占用：`is already registered in <registry>, skipping it`。
- 注册表本身拒绝该对象：`could not be registered`。

成功时会记录 `Script <name> registered <id> in <registry>`。

以下情况下，该条目本身会被记入日志并忽略：

- `registry` 缺失：`needs a registry`。
- 没有脚本：`needs script or scriptFile`。
- 没有任何模组提供该注册表：`no mod provides the registry '<name>', ignoring it`。

注册表脚本若失败或超过时间限制，会被关闭，直到下次重新加载。以这种方式注册的对象只拥有脚本赋予它的内容，因此方块或物品仍需自己的模型、纹理和语言条目。

### 任意定义中的脚本

许多定义在其函数键旁接受一个脚本，四个脚本键始终相同：

- `script`：以文本形式内联书写的脚本。
- `scriptFile`：`scripts/` 下 `.js` 文件的路径，例如 `"scriptFile": "scripts/greet.js"`。`script` 与 `scriptFile` 二选一，不能同时给出。
- `args`：一个对象，脚本通过 `args` 读取其中的值。同一个脚本可以服务多个条目，每个条目带有各自的值。
- `include`：一个列表，列出先运行的 `.js` 路径。它们与脚本处于同一作用域，因此其中的函数可供脚本使用。缺失的文件会记录一次 `Script <id> not found`。

这些键有两种形式。在对象形式中，接受函数 ID 的键同时接受一个含 `runs` 与脚本键的对象：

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

在平铺形式中，该对象本身已经带有其函数键，即 `runs`（闸门到期则为 `function`），四个脚本键与它并列放在同一对象中：

```json
{
  "runs": "mypack:greet",
  "scriptFile": "scripts/greet.js",
  "args": { "tier": 2 }
}
```

| 位置                 | 键                                      | 形式 |
| -------------------- | --------------------------------------- | ---- |
| 对话框               | `opens`、`closes`                       | 对象 |
| 工作订单             | `wins`                                  | 对象 |
| 世界模板设置         | `pregenRuns`、`resetRuns`               | 对象 |
| 袭击                 | `starts`、`onWave`、`wins`、`loses`     | 对象 |
| 阵营                 | `leadRuns`                              | 对象 |
| 棋类对局结果         | `wins`、`loses`、`draws`                | 对象 |
| 牌堆，每张牌一个条目 | `runs`                                  | 对象 |
| 暴露                 | `onClear`，以及关卡的 `onEnter`         | 对象 |
| 流体反应             | `function`                              | 对象 |
| 区域规则             | `enter`、`leave`                        | 对象 |
| 烟花                 | `detonate`                              | 对象 |
| 生物等级文件         | `runs`                                  | 平铺 |
| 受伤规则文件         | `runs`                                  | 平铺 |
| 生成替换文件         | `runs`                                  | 平铺 |
| 计划任务文件         | `runs`                                  | 平铺 |
| 食物多样性等级       | `runs`                                  | 平铺 |
| 实体阶段条目         | `runs` 与 `leaveRuns`，两者共用一个脚本 | 平铺 |
| 卡片                 | `runs`                                  | 平铺 |
| 对话回复             | `runs`                                  | 平铺 |
| 方块掉落规则         | `runs`                                  | 平铺 |
| 生物掉落条目         | `runs`                                  | 平铺 |
| 闸门到期             | `onExpire` 中的 `function`              | 平铺 |
| 资源包命令           | `runs`                                  | 平铺 |

当函数与脚本同时给出时，先运行函数，再运行脚本。卡片、对话回复和闸门到期是例外：这些地方脚本先运行，若它返回 `"cancel"`，则函数不再运行。

卡片、闸门、区域、合成规则、对话的开始或回复、方块掉落、生物掉落或玩家战利品的 `when` 同样可以带一个 `script` 成员，与其 JSON 键并列。脚本返回真或假，只有返回真时条件才成立。对于生物掉落，`when` 判断的是生物，脚本通过 `entity` 看到它。

返回 `"cancel"` 的脚本会在其触发器允许取消的地方取消该事件：受伤规则（不造成伤害）、闸门到期（玩家在本次停留的剩余时间内保留）、卡片、对话回复（被拒绝，并重新绘制该节点）、方块或生物掉落脚本（掉落被清除），以及合成规则（合成被拒绝）。

失败的脚本视为没有改变，因此出错的脚本不会破坏其周围的定义。每次失败都会记录一条错误及脚本的堆栈跟踪，直到模组配置中设定的 `errorLogLimit`；超过之后，在下次重新加载之前不再记录该脚本的错误。重新加载会同时清空 `memory`、已安排的函数和已编译的脚本。

### 脚本文件的存放位置

所有脚本都位于资源包的 `scripts/` 文件夹下。事件条目放在 `scripts/events/` 中。`.js` 文件可以放在 `scripts/` 下的任何位置，并由 `scriptFile` 以其资源包路径指定，因此 `"scriptFile": "scripts/trophy_altar.js"` 读取的是 `<namespace>/scripts/trophy_altar.js`。物品同样以 `script` 或 `scriptFile` 指定其脚本（见[物品](03-blocks-and-items-2.md#物品)）。

物品脚本在服务器上于玩家用该物品右键点击时运行。它会获得 `rdpl`、`item`（点击所用手中的物品堆叠）、`hand`（文本 `MAIN_HAND` 或 `OFF_HAND`）、`player`、`pos`（被点击的方块，或空中点击时玩家所站的方块）和 `facing`（被点击的面，或空中点击时玩家的朝向，以文本形式给出，如 `north` 或 `up`）。结果为 `"cancel"` 时只会跳过该物品的 `cooldown`，右键操作依然会发生。

命令脚本会获得 `rdpl`、`sender`（其方法见[资源包命令](11-reference.md#资源包命令)），以及每个参数对应的一个变量。

客户端脚本条目放在 `scripts/client/` 中，其 `.js` 文件与其他脚本一样位于 `scripts/` 下，并以同样的方式由 `scriptFile` 命名。它们由客户端而非服务器读取，是[客户端事件](#客户端事件)的一部分。HUD 文件也可以为某个部件指定脚本，参见[HUD 脚本](#hud-脚本)。F3+T 会重新加载它们：重新扫描资源包，清空已编译的脚本、失败计数、客户端 `memory()` 和已安排的函数，并重新读取文件。

### rdpl 对象

脚本通过 `rdpl` 与游戏交互。它的成员如下：

```js
if (rdpl.score("altar") < 3) { rdpl.setScore("altar", rdpl.score("altar") + 1); rdpl.actionbar("The altar hums"); } else { "cancel"; }
if (rdpl.world.biome(pos.getX(), pos.getY(), pos.getZ()) == "minecraft:desert" && rdpl.season(0) == "summer") { rdpl.actionbar("The sand burns"); }
rdpl.actionbar("Carrying " + rdpl.weight(player) + " of " + rdpl.weightLimit(player));
rdpl.data().set("reward", { name: "Vault", loot: [rdpl.stack("minecraft:diamond", 3)], tries: [1, 2] });
```

| 成员                                                             | 作用                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| ---------------------------------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `player`                                                         | 玩家；事件没有玩家时为空                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `level`                                                          | 世界                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `runCommand(command)`                                            | 以玩家身份运行命令；没有玩家时在世界出生点运行，权限等级为配置中 `scriptLevel` 设定的值（默认为 2）。成功时返回 true                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `give(item, count)`                                              | 给予玩家指定数量的物品                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `actionbar(text)`                                                | 在玩家的动作栏上显示文本；没有玩家时不执行任何操作                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `cooldown(item, time)`                                           | 使该物品对玩家进入冷却，持续指定的时间，可以是刻数，也可以是 `"500ms"` 或 `"1.5s"` 这样的文本（见 `schedule`）。没有玩家时不执行任何操作。未知物品，或时间既不是数字也不是此类文本，都会抛出脚本错误，无论是否有玩家                                                                                                                                                                                                                                                                                                                                                                                              |
| `card(id, "key=value", ...)`                                     | 以给定的参数触发一张卡片。卡片 ID 未知或没有玩家时返回 false，否则返回 true。不是 `key=value` 形式的参数会被忽略                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `schedule(time, function)`                                       | 在指定时间之后运行该函数，且至少为 1 刻。时间可以是刻数，也可以是数字加 `ms` 或 `s` 的文本，例如 `"500ms"` 或 `"0.3s"`，可以带小数。文本按每秒 20 刻计算并向上取整，因此 `"3s"` 为 60 刻，`"500ms"` 为 10 刻，`"0.3s"` 为 6 刻，`"1ms"` 为 1 刻。其他文本，例如 `"junk"`，是脚本错误，记为 `Script <name> failed: A script gives the time "junk", which is neither a number of ticks nor text such as "500ms" or "1.5s", so nothing is done`，且不会安排任何函数。最多可同时等待 1000 个函数，超出的会被丢弃。重新加载或主世界卸载时队列会被清空。由带玩家的事件安排的函数，若到期时该玩家已离线，则会被丢弃      |
| `data()`, `data(player)`, `teamData(name)`                       | 已保存的数据存储，带有 `get`、`set`、`has` 和 `remove`。可存放文本、数字、布尔值、对象、数组、物品堆叠和 NBT 复合标签，并保存在世界存档中。`get` 返回的对象或数组是新的副本，因此修改后需要再次 `set` 才能保存改动；物品堆叠则以物品堆叠的形式返回。若值中包含函数或其他 Java 对象、带有键 `rdpl_type` 的对象、包含自身的对象、嵌套超过 16 层，或保存后超过 64 KB，`set` 会抛出脚本错误，指明该键，并保留旧值。数字按数字保存，绝不会存成字节。`data()` 为世界的，`data(player)` 为玩家的，`teamData(name)` 为队伍的。`data()` 和 `teamData` 在世界没有存储时返回 `null`，`data(player)` 在没有玩家时抛出脚本错误 |
| `stack(item, count)`, `stack(item, count, meta)`, `stack(saved)` | 由 `minecraft:diamond` 这样的物品 ID 和数量创建物品堆叠，第三个参数为元数据值；也可以由 `save()` 返回的复合标签创建。未知物品、数量小于 1 或空的已保存复合标签都会抛出脚本错误。该堆叠具有物品堆叠的全部方法，其自身的 `save()` 返回它的 NBT 复合标签，`stack(saved)` 可将其还原为同一个堆叠                                                                                                                                                                                                                                                                                                                      |
| `clearData(scope)`                                               | 清空一个已保存的数据存储。范围为 `"world"`、脚本所针对玩家的 `"player"`，或 `"team:<name>"`。其他范围会抛出脚本错误                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `sync(name, value)`                                              | 为玩家设置一个同步值；事件没有玩家时则为世界设置。值可以是文本、数字或 true/false。设置成功时返回 true；被规则拒绝时返回 false，日志中会说明。其他类型的值会抛出脚本错误                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `syncTo(player, name, value)`                                    | 与 `sync` 相同，但为另一名玩家设置                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `syncAll(name, value)`                                           | 与 `sync` 相同，但为世界设置                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `unsync(name)`                                                   | 移除玩家的值；事件没有玩家时移除世界的值。存在该值时返回 true                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `unsyncFor(player, name)`                                        | 与 `unsync` 相同，但针对另一名玩家。有值可移除时返回 true                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `unsyncAll(name)`                                                | 与 `unsync` 相同，但针对整个世界                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `syncedFor(player, name)`                                        | 与 `synced` 相同，但针对另一名玩家：依次为其自己的值、其队伍的值、世界的值，最后是默认值。都未设置时返回 `null`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `synced(name)`                                                   | 返回读取时所见的值：依次为玩家自己的值、玩家队伍的值、世界的值，最后是默认值。事件没有玩家时，依次为世界的值和默认值。都未设置时返回 `null`                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `hasStage(tag)`、`addStage(tag)`、`removeStage(tag)`             | 检查、添加或移除阶段：GameStages 阶段，或玩家身上的标签，由资源包的阶段提供者决定（见[资源包选项](02-how-packs-work.md#资源包选项)）。没有玩家时，`hasStage` 返回 false，其余两个不执行任何操作。资源包设置的标签会在死亡后保留（安装了 GameStages 时，由 GameStages 保留其自身的阶段）                                                                                                                                                                                                                                                                                                                           |
| `score(objective)`, `setScore(objective, value)`                 | 读取或设置玩家在某计分板目标上的分数。没有玩家时，`score` 返回 0，`setScore` 不执行任何操作。对未知的计分板目标，`setScore` 会抛出脚本错误，无论是否有玩家                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `team()`                                                         | 玩家所在队伍的名称；玩家没有队伍或没有玩家时为空字符串                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `teamMembers()`                                                  | 玩家队伍中在线玩家的只读列表。没有玩家时为空                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `joinTeam(name)`                                                 | 将玩家加入包中该名称的队伍，与队伍自身的加入方式相同，因此会触发 `team_joined` 和 `team_left` 卡牌以及 `team_join` 和 `team_leave` 事件。包中未定义该名称或没有玩家时返回 false，否则返回 true                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `teamScore(objective)`                                           | 玩家所在队伍在某个计分板目标上的分数。目标未知、玩家没有队伍或没有玩家时返回 0                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `addScore(objective, points)`                                    | 为玩家在包 `scores` 文件中的某个计分目标上增加分数，与击杀或卡牌的方式相同，因此 `individuals`、`teamTotals`、`ends` 和规则的维度都会生效，达到分数的一局会结束。对于没有包计分的目标、一局结束之后，或没有玩家时，不做任何事                                                                                                                                                                                                                                                                                                                                                                                     |
| `roundRunning()`                                                 | 一局进行中且会结束并锁定队伍时为 true；两局之间以及没有此类对局时为 false                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `rank(entity)`                                                   | 实体所掷得的生物等级的键，如 `mypack:elite`；没有等级时为空字符串                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `dialog(id)`                                                     | 为玩家打开具有该 ID 的对话，没有说话者。对话 ID 未知或没有玩家时返回 false，否则返回 true                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `run(kind, id, args)`                                            | 为玩家启动一张卡片、对话、闸门、命令、回合或区域。`args` 是由 `key` 与 `value` 对组成的对象，卡片会取用其中的值；其他类型忽略它。资源包没有该 ID，或需要玩家而玩家缺失时返回 false，并记录原因。其他类型都会记录 `A script runs the kind <kind>, which is not card, dialog, gate, command, round or zone, so nothing is started`                                                                                                                                                                                                                                                                                  |
| `loot(table)`                                                    | 在玩家所在位置（没有玩家时为世界出生点）掷出该 ID 的战利品表，如 `minecraft:chests/simple_dungeon`，并以列表形式返回其中的物品堆                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `def(kind, id)`                                                  | 返回该类型定义的已加载 JSON，类型如 `cards` 或 `dialogs`，只读。该对象已冻结，因此需修改副本。对于未知类型、文件缺失或无效，或没有脚本在运行时，返回 `undefined` 并记录原因                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `emit(name, values)`                                             | 为 `scripts/events` 中指定它的条目触发脚本事件 `pack:<name>`，并以 `values` 作为其绑定。其中有一条取消时返回 true，否则返回 false                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `isDisabled(itemId)`                                             | 脚本运行的维度中，[禁用的方块与物品](04-crafting-loot-and-trade.md#禁用的方块与物品)禁用该物品时为 true。接受如 `minecraft:wool` 或 `minecraft:wool:5` 的 ID；没有任何物品使用的 ID 会被记入日志，并返回 false                                                                                                                                                                                                                                                                                                                                                                                                    |
| `hearts()`                                                       | 玩家按心数规则计算的心数，如 `10`；没有玩家时为 `0`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `grantHearts(id)`                                                | 忽略其 `when`，向玩家发放该 `id` 对应的心数奖励或损失。发放成功时返回 true；没有该条目、它是 `while_met` 条目或已达上限时返回 false                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `gate(name)`                                                     | 键或文件名对应的门；没有时抛出脚本错误。其 `open()` 在门允许事件的玩家通过时为 true；`grant(player)` 为玩家打开门，`revoke(player)` 再将其关闭，与 `/rdplserver gate grant` 和 `revoke` 相同。对于队伍门，玩家没有队伍时 `grant` 返回 false                                                                                                                                                                                                                                                                                                                                                                       |
| `hasAdvancement(id)`                                             | 玩家拥有该进度时为 true                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `weight(player)`                                                 | 玩家按物品重量规则计算的负重，与负重条的显示一致。未定义重量时返回 0；规则不计算的玩家（例如创造模式下的玩家，除非设置了 `creative`）同样返回 0                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `weightLimit(player)`                                            | 玩家的负重上限，包括各项加成。未定义重量时返回 0                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `world.scan(player, match)`                                      | 统计玩家物品栏及其中潜影盒里匹配的物品数量。`match` 为物品 ID、`#` 形式，或一个接收每个堆叠的函数                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `world.scanAt(x, y, z, match)`                                   | 同上，针对该位置的容器方块。开启 `respectClaims` 时，若该位置位于玩家无权建造的领地内，返回 0                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `world.capability(x, y, z, type)`                                | 返回该位置方块针对 `type` 的处理器，`type` 为 `"items"`、`"fluids"` 或 `"energy"`。先不指定面询问方块，然后逐个询问六个面。`"items"` 还接受任何普通的物品栏方块。方块未加载、没有该处理器、开启 `respectClaims` 且位于玩家无权建造的领地内，或 `type` 为其他值时返回 `null`                                                                                                                                                                                                                                                                                                                                       |
| `world.scanAt(who, match)`                                       | 同上，针对实体的物品存储。`who` 为实体或其 UUID 的文本形式。实体未加载或没有存储时返回 0                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `world.capability(who, type)`                                    | 与位置形式相同，针对实体的存储：`who` 为实体或其 UUID 的文本形式，`type` 为 `"items"`、`"fluids"` 或 `"energy"`。实体未加载或没有该类存储时返回 `null`                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `world.biome(x, y, z)`                                           | 该位置的生物群系 ID，例如 `minecraft:plains`。位置未加载时返回 `null`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `world.caveRegion(x, y, z)`                                      | 该位置所在洞穴区域的键，例如 `mypack:crystal`。不在任何洞穴区域内或位置未加载时返回 `null`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `claimAt(pos)`                                                   | 该位置领地所有者的名称，否则为空字符串                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `world.nearest(kind, x, y, z)`                                   | 该类型最近的结构，为带有 `x`、`y` 和 `z` 的对象，或 `null`。`kind` 是 RDPL 已放置的结构名称，与 `/rdpl goto` 接受的名称相同。它只读取 RDPL 已记录的位置，从不搜索世界；原版结构请使用 `/locate` 查找                                                                                                                                                                                                                                                                                                                                                                                                              |
| `world.inStructure(x, y, z, id)`                                 | 位置位于该结构内，或距离某个已放置的结构 32 格以内时返回 true。`id` 为原版结构名或已放置的结构名                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `world.dimension()`                                              | 世界维度特性的只读视图，包含 `beds`、`respawn`、`respawnDimension`、`spawning`、`nether`、`dayLength`、`environments`（生效的环境名称）和 `season`（季节名称，或 `null`）。没有定义的维度返回原版数值                                                                                                                                                                                                                                                                                                                                                                                                             |
| `playIntro()`                                                    | 为玩家播放世界开场动画，使用其 `when` 和 `requires` 条件成立的文件，即使是带有 `once` 且玩家已看过的文件也会播放。开始播放时返回 true。没有玩家、玩家正在阅读另一段开场动画、在原版客户端上，或没有适用的文件时返回 false                                                                                                                                                                                                                                                                                                                                                                                         |
| `environment(dimension)`                                         | 该维度 ID 生效的环境名称，例如 `["default", "storm"]`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `season(dimension)`                                              | 该维度 ID 当前的季节名称；没有季节时返回 `null`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `world.placeStructure(template, x, y, z)`                        | 在该位置放置一个结构模板。没有该模板时返回 false；开启 `respectClaims` 且其任何部分位于玩家无权建造的领地内时，同样返回 false                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `world.summon(id, x, y, z, nbt)`                                 | 在该位置生成一个实体，可带可选的 NBT。NBT 有误时抛出脚本错误（`Bad entity NBT`）；无法创建实体时返回 false，开启 `respectClaims` 且该位置位于玩家无权建造的领地内时同样返回 false。NBT 为空时，生物还会获得与自然生成相同的初始生成设置                                                                                                                                                                                                                                                                                                                                                                           |

#### 客户端 rdpl 对象

客户端脚本获得的 `rdpl` 较小。服务器端的成员 `data`、`runCommand`、`give`、`summon` 和 `sync`，以及上表的其余部分，在客户端上都不存在，调用其中任何一个都会产生脚本错误，并指明该名称。

```js
if (rdpl.keyDown("key.keyboard.left.shift") && rdpl.synced("mana") < 5) { rdpl.actionbar("Low on mana"); }
rdpl.send("mypack:cast", { spell: "fire", power: 3 });
rdpl.schedule(40, function () { rdpl.sound("minecraft:block.note.pling"); });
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

每个脚本都能使用 `java(className)`：事件脚本、物品脚本、命令运行的函数脚本、计划函数、注册表脚本和 `calls` 脚本。它按完整类名返回对应的类，例如 `net.minecraft.item.ItemFood`，使脚本可以调用其静态方法，或用 `new` 构造对象。游戏类路径上的任何类都可以通过这种方式加载，没有白名单，任何类都不会被拒绝，包括 `java.lang.Runtime` 和反射对象。若该类尚未加载，调用会将其加载并初始化。不是类的名称会失败，并显示 `The class <name> was not found`。若某个类需要本侧没有的类，例如服务器使用了一个其方法涉及仅客户端类型的类，则会显示 `The class <name> cannot be used on this side`（并指出缺少的类），服务器继续运行。任何脚本中都不存在 `Packages`。

`rdpl.implement(interfaceName, methods)` 返回一个实现了该全名接口的 Java 对象，使脚本可以把监听器交给需要它的 Java 类。`methods` 是一个对象，其函数属性即为接口的方法，例如 `rdpl.implement("some.mod.Listener", { onDone: function (source) { rdpl.setScore("done", 1); } })`。调用该对象时，对应的函数会在服务器线程上运行，所受的时间限制和刻预算与其他任何脚本运行相同。参数以脚本值的形式交给函数，其结果会转换为该方法的返回类型。对象缺少的方法若接口有默认实现，则运行该默认实现；否则返回其返回类型的零值（0、false 或 null），并记录一行日志。`equals`、`hashCode` 和 `toString` 作用于对象本身。从服务器线程以外的任何线程调用时，脚本不会运行，返回零值，并记录一行日志。抛出异常的函数会像任何脚本失败一样被记录，调用返回零值。

### 限制

- 一次运行在 50 毫秒后停止。日志中的错误会指出该脚本。引擎每 10000 条指令检查一次时钟，因此一次运行可能会略微超出该限制。
- `try`/`catch` 无法让一次运行超过该限制而继续。
- 错误会按脚本的资源包路径记录到日志，绝不会使游戏崩溃。
- `every` 和过滤器会在脚本运行之前检查，从而降低开销。
- 脚本只编译一次，并缓存到 `/rdplserver reload` 为止。
- 客户端脚本每次运行在 5 毫秒后停止。它没有对应的设置，同样使用每 10000 条指令检查一次时钟的机制，因此可能会略微超出该限制。
- 连续三次失败或运行过久的脚本，会被关闭直到下次重新加载。一次正常运行会重新开始计数，且失败计入脚本本身，因此每次悬停都失败的 `tooltip` 脚本会在悬停三次后被关闭。在服务器端，`disableOnError` 决定哪些类别会这样处理。
- 被关闭或失败的客户端脚本，只会记录在客户端运行目录的 `logs/rdpl.log` 中，不会在聊天中通知任何人。
- 用 `rdpl.send` 发送的消息，JSON 最多 2048 字节，名称最多 96 个字符，服务器每个玩家每 `every` 刻接收一条。参见[来自客户端的消息](#来自客户端的消息)。

### 脚本设置

*scripts*

这些设置位于配置的 `scripts` 分类中，`scriptLevel` 位于 `commands` 中。`commandLevels` 不在配置中，它写在[世界模板](06-the-world-1.md#世界模板)的 `settings` 中。

```json
{
  "scripts": {
    "disableOnError": ["player_tick", "item_use"],
    "errorLogLimit": 20,
    "timeLimitMs": 50,
    "tickBudgetMs": 10,
    "maxScheduledPerScript": 200,
    "respectClaims": true
  },
  "commands": {
    "scriptLevel": 2
  }
}
```

| 键                      | 值                      | 默认值  | 作用                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| ----------------------- | ----------------------- | ------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `disableOnError`        | 事件类型列表，或 `none` | 空      | 脚本失败或运行过久时，使其在下次重载前停用的事件类型。留空则保持默认值：除 `block_place`、`block_break`、`entity_hurt`、`entity_spawn`、`entity_despawn` 和 `player_login` 之外的所有类型。`none` 不停用任何脚本。 列表会替换默认集合                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `errorLogLimit`         | 整数，`0` 表示无上限    | `0`     | 日志为一个脚本记录的错误数量。达到上限时，会有一行提示该脚本已记录了这么多错误，之后的错误在下次重载前不再记录                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `timeLimitMs`           | 毫秒，至少 1            | `50`    | 一次脚本运行在被停止前最多可以用的时间                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `tickBudgetMs`          | 毫秒，`0` 表示无上限    | `0`     | 所有脚本在一个服务器刻内合计最多可以用的时间。若某次脚本运行要在此之后才开始，则等到下一刻；到期的计划函数则在队列中等待                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `maxScheduledPerScript` | 整数，`0` 表示无上限    | `0`     | 一个脚本同时等待中的计划函数数量上限。超出的会被丢弃                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `respectClaims`         | `true` 或 `false`       | `false` | `true`：`placeStructure`、`summon`、位置形式的 `capability` 以及 `scanAt` 会拒绝脚本玩家不能建造的声明范围内的位置。没有玩家时，任何声明都会拒绝。`false`：忽略声明                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `stopOnCancel`          | `true` 或 `false`       | `true`  | `true`：`mod_event` 或 hook 条目在第一次取消时停止其事件。`false`：其余条目仍会运行。其他所有事件始终在第一次取消时停止                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `commands.scriptLevel`  | `0` 到 `4`              | `2`     | `rdpl.runCommand` 运行其命令时所用的权限等级。`2` 允许其运行命令方块能运行的内容，`4` 则允许运行任何命令                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `commandLevels`         | `name=level` 的列表     | 空      | 在世界模板的 `settings` 中设置，例如 `["gate=3", "weight own=0", "talk open=2"]`。`/rdplserver` 每个部分的权限等级，每个部分写一条 `name=level` 条目，等级刻度与 `goto` 所用的相同：`4` 对所有人关闭该部分，`3` 仅限管理员，`2` 还包括命令方块，`0` 任何人。未列出的部分保留其自身等级：`card`、`data`、`portway`、`environment`、`season`、`portal` 和 `talk open` 为 `2`；`intro`、`team`、`round`、`game`、`sneak`、`talk` 和 `weight own` 为 `0`（`weight own` 即 `/rdplserver weight`，只读取你自己的负重）；`claim`、`unclaim` 和 `claims` 使用领地的 `commandLevel` 设置中的等级；其余部分为 `3`。`goto` 和 `game` 保留各自的 `gotoLevel` 与 `gameLevels`。补全提示只显示发送者可以运行的部分 |

## 控制层

*控制*

所有会阻止或改变生成的内容都被分组，每个分组在配置的 `control` 类别中有一个键，有三个取值：

| 取值      | 含义                                             |
| --------- | ------------------------------------------------ |
| `default` | 由资源包决定。本模组自身的默认值补足未设置的部分 |
| `global`  | 资源包的相应部分被忽略，使用本模组自身的默认值   |
| `off`     | 该分组被完全禁用，任何资源包都无法启用           |

这些分组是 `ores`、`biomes`、`generators`、`structures`、`spawning`、`bedrock`、`voidWorld`、`recipes`、`terrain`、`replacements`、`villages`、`entities`、`chunks`、`blastPlaster`、`ownership`、`claims`、`commands` 和 `server`。

设置按 **生物群系 → 世界模板 → 默认值** 的顺序解析。配置只决定谁优先，设置本身写在世界模板的 `settings` 块中。旧版本也会从配置中读取它们：配置中留下的值会被忽略，因此请把它移到世界模板中：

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

当分组的控制为 `default` 时，这些设置优先；为 `global` 时它们被忽略，使用本模组自身的默认值；为 `off` 时，无论任何资源包怎么说，整个分组都不起作用。

[目录](../../HOWTO.md#简体中文) · [← 上一页](08-game-modes.md) · [下一页 →](09-control-2.md)
