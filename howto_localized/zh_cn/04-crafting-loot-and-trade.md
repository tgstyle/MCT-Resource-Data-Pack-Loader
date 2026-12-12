[目录](../../HOWTO.md#简体中文) · [← 上一页](03-blocks-and-items-2.md) · [下一页 →](05-creatures-and-hazards.md)

# 合成、战利品与交易

## 禁用的方块与物品

*合成、战利品与交易*

`<namespace>/disabled/*.json`

文件名可以自己定，只有文件夹会被读取，多个文件会叠加。

让方块和物品退出游戏，但不注销它们，因此世界保留原有的 id，删除该文件即可恢复一切。原版、模组和资源包的内容一视同仁，资源包自己的方块和物品也包括在内；被禁用的方块会连带禁用它的物品，被禁用的物品同样会连带禁用它的方块。

```json
{
  "requires": ["thermal"],
  "names": ["thermal:tin_ore", "thermal:deepslate_tin_ore", "mekanism:salt*"],
  "namespaces": ["bigreactors"],
  "tags": ["forge:ores/tin"],
  "hideOnly": false,
  "untag": ["minecraft:stick"],
  "fluids": ["minecraft:water"]
}
```

| 键               | 必需 | 值                   | 默认值  | 作用                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| ---------------- | ---- | -------------------- | ------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `names`          | 否   | 方块和物品名称的列表 | 无      | 要禁用的内容。以 `*` 结尾的名称匹配所有以其余部分开头的名称                                                                                                                                                                                                                                                                                                                                                                                          |
| `namespaces`     | 否   | 模组 id 列表         | 无      | 该模组的所有方块和物品                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `tags`           | 否   | 标签名称的列表       | 无      | 该名称的物品标签中的所有物品和方块标签中的所有方块，这两个标签随后都会被清空。允许在前面加 `#`                                                                                                                                                                                                                                                                                                                                                       |
| `hideOnly`       | 否   | `true` 或 `false`    | `false` | 设为 `true` 时，此文件列出的内容只在 JEI 中隐藏。这些方块和物品仍可合成、放置和使用                                                                                                                                                                                                                                                                                                                                                                  |
| `untag`          | 否   | 方块和物品名称列表   | 无      | 加载时将列出的物品从所有物品标签中移除。它们仍保留在游戏中，不同于被禁用的物品。名称写法与 `names` 相同                                                                                                                                                                                                                                                                                                                                              |
| `hideCategories` | 否   | JEI 配方类型 id 列表 | 无      | 要隐藏的 JEI 配方分类，按 JEI 赋予该分类的 id 指定，例如熔炉配方的 `minecraft:smelting`。列出的每个分类及其配方都会从 JEI 和 HEI 中消失。每个文件都会读取，与 `hideOnly` 的值无关，且对游戏本身没有任何影响。不是合法 id、或没有任何已加载插件注册的 id，会记录为错误（"Disabled file hides JEI category"），该分类照常显示。没有 JEI 或 HEI 时不起作用。没有禁用文件而只想隐藏分类的整合包，请在[查看器文件](10-other-mods.md#配方查看器文件)中设置 |
| `fluids`         | 否   | 流体名称列表         | 无      | 加载时将列出的流体从所有流体标签中移除，它们仍保留在游戏中                                                                                                                                                                                                                                                                                                                                                                                           |
| `requires`       | 否   | 模组 id 列表         | 无      | 除非列出的模组全部已加载，否则跳过该文件。`config:` 和 `file:` 条目的作用与其他各处相同                                                                                                                                                                                                                                                                                                                                                              |

被禁用的方块或物品：

- 从所有创造模式标签页和搜索标签页中消失，并在 JEI 中隐藏
- 没有以它为产物或原料的配方：以它为结果的所有类型的配方都会被移除，包括合成、烹饪、切石和锻造，只有它能填入的槽位所在的配方也一并移除。槽位还能放其他东西的配方会保留，而标签槽位则随标签一起失去它
- 从所有物品标签和方块标签中移除，改为列在 `resourcedatapackloader:disabled` 中
- 从所有战利品抽取中剔除，包括箱子、生物和钓鱼，也从方块掉落物以及村民和流浪商人的交易中剔除，掉落出来的该物品堆叠会消失
- 无法放置、使用、挥动或拾取，玩家尝试时，手中的堆叠会被删除
- 无论该物品的堆叠出现在哪里都会被删除：从玩家的物品栏和末影箱中，在登录时以及之后每秒删除一次；从任何容器中，在玩家打开时删除；从箱子和其他物品栏中，在其所在区块加载时删除
- 从放置它的世界中移除：它的每个方块都变成空气，其方块实体也一并消失，在其所在区块加载时发生

若想把已放置的方块换成别的东西而不是直接移除，请在世界模板中给它们写一行 `blockReplacements`，例如 `thermal:tin_ore=minecraft:stone`，参见[替换](09-control-1.md#替换)。被替换流程换掉的方块交由该流程处理。其他模组保存在自己机器内部的配方属于那个模组，这里无法触及。从创造模式标签页和 JEI 中隐藏发生在客户端，因此原版客户端仍会列出该物品。配置中的 `content.disabled` 可以关闭这个文件夹。

若要清空一个标签但让其中的物品继续留在游戏中，请改用带 `"replace": true` 且 `"values": []` 为空的标签文件，参见[标签](03-blocks-and-items-2.md#标签)。

## 物品锁

*合成、战利品与交易*

`<namespace>/item_locks/*.json`

文件名由你自己选择，只读取文件夹，多个文件会叠加。在玩家获得进度之前，从该玩家的创造模式标签页、创造模式搜索和 JEI 中隐藏物品。

```json
{
  "advancement": "mypack:deep_miner",
  "requires": ["thermalfoundation"],
  "names": ["minecraft:diamond_pickaxe", "mekanism:salt*"],
  "namespaces": ["tconstruct"],
  "tags": ["forge:ingots/tin"]
}
```

| 键            | 必需 | 值               | 默认值 | 作用                                                                                                                                             |
| ------------- | ---- | ---------------- | ------ | ------------------------------------------------------------------------------------------------------------------------------------------------ |
| `advancement` | 是   | `namespace:path` | 无     | 玩家必须获得的进度，之后这些物品才会对其显示。没有该进度的文件对所有人保持锁定，指定了没有任何包定义的进度的文件也一样；日志会在服务器启动时注明 |
| `names`       | 否   | 物品名称列表     | 无     | 被锁定的内容。以 `*` 结尾的名称匹配所有以其余部分开头的名称                                                                                      |
| `namespaces`  | 否   | 模组 id 列表     | 无     | 该模组的每个物品                                                                                                                                 |
| `tags`        | 否   | 物品标签列表     | 无     | 该标签内的每个物品                                                                                                                               |
| `requires`    | 否   | 模组 id 列表     | 无     | 除非每一个都已加载，否则跳过该文件。`config:` 和 `file:` 条目的作用与其他任何地方相同                                                            |

被锁定的物品会一直在玩家的创造模式标签页、创造模式搜索和 JEI 中隐藏，直到该玩家获得进度。锁按玩家分别生效，服务器会告诉每个客户端哪些锁对该玩家已经打开。锁只改变列表所显示的内容：使用上的限制由[配方锁](#配方锁)和 `anvils` 负责，而[禁用的方块与物品](#禁用的方块与物品)会让物品对所有人退出游戏。多个文件会叠加，同时匹配两个文件的物品需要两个进度都具备。没有选中任何物品的文件会被跳过，日志会注明。配置中的 `content.itemLocks` 会关闭该文件夹。

## 物品重量

*合成、战利品与交易*

`<namespace>/weights/*.json`

文件名由你自己选择，只读取文件夹，多个文件会叠加。为物品赋予携带重量和负重上限，玩家的负重超过上限后，移动速度会按阶段下降。没有载入任何重量时不计算任何重量。配置中的 `content.weights`：`true` 时计算各整合包载入的重量；`false` 时不计算任何重量，无论整合包载入什么。

```json
{
  "requires": ["thermalfoundation"],
  "unit": "kg",
  "default": 0.5,
  "limit": 120,
  "hardLimit": 1.25,
  "stackBudget": 64,
  "bonuses": [
    { "advancement": "mypack:pack_mule", "add": 40 },
    { "worn": ["mypack:strap_belt"], "add": 25 }
  ],
  "tiers": [
    { "above": 0.75, "speed": -0.10, "color": "FFFF00" },
    { "above": 1.0, "speed": -0.25, "sprint": false, "exhaustion": 0.01, "message": "mypack.weight.heavy",
      "effects": [ { "potion": "minecraft:mining_fatigue", "amplifier": 0 } ] },
    { "above": 1.25, "speed": -0.60, "sprint": false, "jump": false }
  ],
  "containerFactor": 1.0,
  "countContents": "rdpl",
  "wornFactor": 1.0,
  "creative": false,
  "tooltip": true,
  "hud": { "show": "tiers", "anchor": "hotbar", "x": 0, "y": 0, "inventory": true },
  "items": [
    { "names": ["minecraft:iron_ingot", "minecraft:gold_ingot"], "weight": 0.9 },
    { "names": ["minecraft:cobblestone", "minecraft:stone*"], "weight": 1.5 },
    { "tags": ["forge:storage_blocks/iron"], "weight": 8 },
    { "namespaces": ["mypack"], "weight": 1 },
    { "names": ["minecraft:feather"], "weight": 0 }
  ]
}
```

| 键                | 必需 | 值                         | 默认值  | 作用                                                                                                 |
| ----------------- | ---- | -------------------------- | ------- | ---------------------------------------------------------------------------------------------------- |
| `requires`        | 否   | 模组 id 列表               | 无      | 除非每一个都已加载，否则跳过该文件。`config:` 和 `file:` 条目的作用与其他任何地方相同                |
| `unit`            | 否   | 字符串                     | `""`    | 数字的单位标签，例如 `kg`。最后一个设置它的文件生效                                                  |
| `default`         | 否   | 0 或更大的数字             | `0`     | 没有任何条目指定的物品的重量。`0` 会让未指定的物品不计重量                                           |
| `limit`           | 否   | 大于 0 的数字              | 无      | 负重上限。没有时只统计重量，不做限制                                                                 |
| `hardLimit`       | 否   | 大于 0 的数字              | 无      | 以 `limit` 的倍数表示的硬性上限（`1.1` 即 110%）。超过上限后，`hardLimitMode` 指定的获取方式会被拒绝 |
| `hardLimitMode`   | 否   | `pickup`、`take` 或 `both` | `both`  | 硬性上限拒绝哪种获得物品的方式，见下文                                                               |
| `stackBudget`     | 否   | 大于 0 的数字              | 无      | 将每个有重量的物品的堆叠上限降低为此值除以该物品重量的结果，见下文                                   |
| `stackBudgetMin`  | 否   | 1 到 64 的整数             | `1`     | `stackBudget` 设定的最低堆叠上限                                                                     |
| `bonuses`         | 否   | 加成条目列表               | 无      | 每个条目在其条件成立时为上限增加对应数值，见下文                                                     |
| `tiers`           | 否   | 阶段条目列表               | 无      | 负重阶段，见下文                                                                                     |
| `containerFactor` | 否   | 0 或更大的数字             | `1.0`   | 随身容器中内容物计入的比例。容器自身的重量总是完全计入                                               |
| `countContents`   | 否   | `none`、`rdpl` 或 `all`    | `rdpl`  | 哪些随身容器计入其内容物，见下文                                                                     |
| `wornFactor`      | 否   | 0 或更大的数字             | `1.0`   | 盔甲与 Curios 槽位计入的比例                                                                         |
| `creative`        | 否   | 布尔值                     | `false` | `true`：创造模式玩家承受负重。`false`：不承受。旁观者永远不受影响                                    |
| `tooltip`         | 否   | 布尔值                     | `true`  | `true`：物品提示框显示重量，见下文。`false`：不显示                                                  |
| `hud`             | 否   | 对象                       | 见下文  | 重量条与库存行，见下文                                                                               |
| `items`           | 否   | 物品条目列表               | 无      | 每个物品或分组的重量，见下文                                                                         |

`items` 是一个条目列表。每个条目都要有 `weight`（0 或更大的数字，必需；没有它的条目会被跳过，并在日志中留下一行记录），以及至少一种选取物品的方式：`names`（与其他地方相同的形式：`namespace:name`，以及结尾的 `*` 表示所有以其前面部分开头的名称；方块的名称按其物品计重）、`namespaces`（该模组的每个物品）或 `tags`（物品标签中的每个物品，写作 `namespace:path`，不带 `#`）。当多条规则匹配同一个物品时，最具体的规则生效，顺序如下：物品、方块或覆盖文件自身的 `weight` 键；`names` 条目；`tags`；`namespaces` 或结尾 `*` 的前缀；最后是 `default`。条目中的 `oreDict` 键不会被读取，并会在日志中记录一条警告。

`bonuses` 是一个条目列表，每个条目在其条件成立期间为上限加上 `add`。`add` 是必需的数字，可以为负。`advancement`（`namespace:path`）在玩家获得该进度后成立，`worn`（物品名称的列表）则在其中任一物品装备于盔甲、副手或 Curios 槽位时成立。两个条件都没有的条目会被跳过，并在日志中注明。

`tiers` 是按 `above` 排序的阶段列表，`above` 是 `limit` 的倍数（`0.75` 即 75%）。生效的是达到的最高阶段，阶段之间不叠加。每个阶段包括：`above`（大于 0 的数字，必需）、`speed`（-1 到 0，默认 `0`，移动速度的变化，`-0.25` 即慢 25%）、`sprint`（布尔值，默认 `true`，`false` 时禁止疾跑）、`jump`（布尔值，默认 `true`，`false` 时禁止跳跃）、`exhaustion`（0 或更大的数字，默认 `0`，每秒额外增加的饥饿消耗）、`effects`（与食物效果相同的对象列表，玩家处于该阶段期间持续生效，每 2 秒刷新一次，粒子隐藏）、`color`（十六进制颜色，例如 `FF8800`，默认 `FFFFFF`，玩家处于该阶段时重量条的颜色）、`message`（文本或语言键，玩家进入该阶段时显示在动作栏上）。

玩家所见：`tooltip` 为 `true` 时，物品的提示框末尾会有一行灰色文字显示其重量；若一叠有多个，还会显示整叠的重量。携带的容器会额外添加一行，显示其内容物的重量。`hud` 接受 `show`（`never`、`tiers` 或 `always`，默认 `tiers`，即只有到达第一个阶段后才显示重量条）和 `inventory`（布尔值，默认 `true`，在库存界面下方显示一行总重与上限）。`anchor` 决定重量条的位置：`hotbar`（默认，快捷栏右侧）、`top_left`、`top`、`top_right`、`left`、`center`、`right`、`bottom_left`、`bottom` 或 `bottom_right`。`x` 和 `y`（整数，默认 `0`）再以 GUI 像素为单位平移，`x` 向右，`y` 向下；不会做任何限制，移出屏幕的重量条就看不到了。重量条在 `limit` 乘以 `hardLimit` 时满格（没有 `hardLimit` 时以 `limit` 为满格），颜色取当前阶段的 `color`。配置项 `vanillaClients` 为 `true` 时，上述内容都不会绘制。

| 键 | 类型 | 默认值 | 作用 |                                                                                                      |
| --------------- | ------- | ------- | -------------------------------------------------------------------------------------------------------------------------------------- |
| `hud.actionBar` | 布尔值 | `false` | `true`：玩家每进入一个新的阶段，动作栏就会显示其重量、上限、阶段与移动速度 |

`hardLimit` 会拒绝让玩家超过 `limit` 乘以 `hardLimit` 的物品。在 `pickup` 或 `both` 模式下，玩家只能拾取掉落物品堆中放得下的部分，其余留在地上，并且动作栏会提示太重了。在 `take` 或 `both` 模式下，会使玩家超过上限的点击会被拒绝，什么都不会移动：从箱子或其他容器中取出、合成或熔炼的产物，或者打开的随身容器（按 `containerFactor` 比例计算，因此在 `1` 时永远不会发生）。左键或 Shift 点击按整个堆叠计重，右键点击按其一半（向上取整）计重，动作栏会提示太重了。未检查的情况：合成产物上的 Shift 点击只计算第一次合成的重量，以及其他模组覆盖了 `mayPickup` 却没有调用原方法的槽位，例如许多模组存储方块所用的 Forge `SlotItemHandler`。`stackBudget` 会将每个有重量的物品的堆叠上限设为 `stackBudget` 除以其重量的结果（向下取整），但不会低于 `stackBudgetMin`，也不会高于物品自身的堆叠上限。拥有多个元数据重量的物品采用最重的那个；可损耗的物品、本来就只能堆叠为 1 的物品以及重量为 0 的物品保留其原有堆叠上限。之后 `/give` 等命令会拒绝超过新堆叠上限的数量。

计入负重的有：主物品栏和快捷栏、副手、光标上的物品堆、盔甲与 Curios 槽位（乘以 `wornFactor`）、用 RDPL 搬运功能携带的方块，以及 `countContents` 允许的随身容器。打开的箱子、末影箱和地面上的物品不计入。`countContents` 可取 `none`（只计容器物品本身）、`rdpl`（RDPL 袋与容器物品）或 `all`（还包括其他带有物品的随身物品，例如潜影盒或其他模组的背包，通过物品处理器，或物品的方块实体数据中的 `Items` 列表计入，最多嵌套 3 层）。`containerFactor` 决定容器内容物计入的比例。

数值以千分之一为单位保存。总量会在拾取、丢弃、合成、熔炼、使用、放置、打开和关闭容器、登录、重生、切换维度和获得进度时更新，并且每半秒也会检查一次。无效的数值会记录一条指明文件的错误并被忽略。管理员可以用 `/rdplserver weight [player]` 查看玩家的总重量。速度是属性修饰符，不需要客户端模组，因此重量在原版客户端上也能运作。

## 熔炉配方与燃料

*合成、战利品与交易*

`<namespace>/furnace/*.json`

文件名可以自己定，只有文件夹会被读取，多个文件会叠加。

添加和移除熔炉配方。移除时也会一并去掉匹配的高炉、烟熏炉和营火配方，因为 1.12.2 把所有烹饪配方都放在同一个熔炉列表里；添加则只添加熔炉配方。

```json
{
  "remove": [
    "minecraft:iron_ingot",
    { "input": "minecraft:gold_ore" },
    { "input": "minecraft:iron_ore", "result": "minecraft:iron_ingot" }
  ],
  "add": [
    { "input": "mypack:ruby_ore", "output": "mypack:ruby", "count": 2, "experience": 1.0 }
  ]
}
```

`add` 下的条目：

| 键           | 必需 | 值       | 默认值 | 作用                                                                                                             |
| ------------ | ---- | -------- | ------ | ---------------------------------------------------------------------------------------------------------------- |
| `input`      | 是   | 物品名称 | 无     | 放入什么                                                                                                         |
| `output`     | 是   | 物品名称 | 无     | 产出什么                                                                                                         |
| `count`      | 否   | 整数     | `1`    | 产出多少个                                                                                                       |
| `experience` | 否   | 数字     | `0.0`  | 每烧炼一个物品获得的经验，最多一点：1.0 或更高时，每取出一个物品给一点，所以 `count` 为 2 就给两点。铁矿石给 0.7 |

如果某个输入已经有物品可以烧炼，那么针对它的添加会被忽略，日志会指出挡路的那条配方，这与 1.12.2 一致；要替换它，请在同一文件或更早的文件中先把那条配方移除。

`remove` 下的条目可以是一个单独的物品名称，表示移除所有产出该物品的配方，也可以是一个对象，用 `input`、`result` 或两者共同缩小范围。两者都没写的移除会被跳过，日志会说明。

文件按加载顺序生效，每个文件先执行移除再执行添加。因此后面文件中的移除也会去掉更早文件所做的添加，但永远影响不到排在它之后的添加。一个添加的配方算作其产物所属模组的熔炉配方，所以 `blockFurnaceRecipes` 和 `blockedFurnaceMods` 会像对待其他配方一样屏蔽它。

`<namespace>/fuels/*.json`

文件名可以自己定，只有文件夹会被读取，多个文件会叠加。

```json
{
  "fuels": [
    { "item": "mypack:ruby_coal", "burnTime": 2400 },
    { "tag": "forge:gems/ruby", "burnTime": 800 }
  ]
}
```

| 键         | 必需   | 值             | 默认值 | 作用                       |
| ---------- | ------ | -------------- | ------ | -------------------------- |
| `item`     | 二选一 | 物品名称       | 无     | 会燃烧的物品               |
| `tag`      | 二选一 | 标签 id        | 无     | 该标签中的所有物品都会燃烧 |
| `burnTime` | 是     | 整数，单位为刻 | `0`    | 煤炭是 1600，木板是 300    |

## 配方移除

*合成、战利品与交易*

`<namespace>/recipe_removals/*.json`

文件名由你自定，只读取该文件夹，多个文件叠加生效。用于删除配方。配方只要被任一选择条件命中即被删除；若将 `match` 设为 `all`，则需文件列出的每个键都命中才会删除。

```json
{
  "names": ["minecraft:bow", "thermal:*"],
  "namespaces": ["tconstruct"],
  "outputs": ["minecraft:diamond_sword", "#forge:ingots/copper"],
  "inputs": ["minecraft:string", "#minecraft:planks"],
  "regex": ["^minecraft:.*_slab$"],
  "types": ["minecraft:smelting", "create:milling"],
  "includeScripted": true
}
```

将 `match` 设为 `all` 时，文件只删除满足其列出的每个键的配方。下例只移除用线合成的弓：

```json
{
  "match": "all",
  "outputs": ["minecraft:bow"],
  "inputs": ["minecraft:string"]
}
```

将 `match` 设为 `all` 时，列出的 `types` 就是其他键所判断的配方类型。这一条会删除所有类型中指定的配方：

```json
{
  "match": "all",
  "types": ["*"],
  "names": ["minecraft:iron_ingot_from_blasting_iron_ore", "minecraft:iron_ingot_from_smelting_iron_ore"]
}
```

| 键                | 必需 | 值             | 默认值  | 作用                                                                                                                                                                                                                                                           |
| ----------------- | ---- | -------------- | ------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`        | 否   | 字符串列表     | 无      | 必须存在的模组 ID、整合包命名空间或 `config:` 选项，与任何定义中的写法相同                                                                                                                                                                                     |
| `includeScripted` | 否   | 布尔值         | `false` | `true`：此文件还会删除下面提到的被保留的配方，并在每种配方类型上判断每个键；`false`：这些配方保留                                                                                                                                                              |
| `names`           | 否   | 列表           | 无      | 要删除的配方名称。结尾的 `*` 匹配所有以该文本开头的名称                                                                                                                                                                                                        |
| `namespaces`      | 否   | 列表           | 无      | 这些命名空间的所有配方                                                                                                                                                                                                                                         |
| `outputs`         | 否   | 物品名称列表   | 无      | 合成其中任一物品的所有配方。以 `#` 开头的名称是物品标签，匹配产物属于该标签的所有配方                                                                                                                                                                          |
| `inputs`          | 否   | 物品名称列表   | 无      | 含有能匹配其中任一物品的原料的所有配方。以 `#` 开头的名称是物品标签                                                                                                                                                                                            |
| `regex`           | 否   | 文本列表       | 无      | Java 正则表达式，匹配配方名称的任意部分（是查找匹配，不是整体匹配；用 `^` 和 `$` 锚定），例如 `minecraft:oak_.*`                                                                                                                                               |
| `types`           | 否   | 列表           | 无      | 配方类型 id，例如 `minecraft:smelting`，绝不是 `minecraft:crafting_shaped` 这类序列化器 id。无论哪个模组注册了该类型，这些类型的所有配方都会被删除。末尾的 `*` 匹配所有以其前面文本开头的类型：`create:*` 为 Create 的所有类型，单独的 `*` 为所有类型          |
| `groups`          | 否   | 文本列表       | 无      | 配方的 `group` 字符串为其中之一的所有配方                                                                                                                                                                                                                      |
| `paths`           | 否   | 路径列表       | 无      | 用于原料或结果位于不寻常 JSON 键下的配方类型。每个路径都是从配方 JSON 顶层开始的点分路径，例如 `ingredients.0.item` 或 `results.0.id`，在配方没有其他可读内容时，由 `inputs` 和 `outputs` 读取。配方中缺少该路径时会静默跳过。路径中含空段的会被记录日志并跳过 |
| `match`           | 否   | `any` 或 `all` | `any`   | `any`：任一列出的键命中时选中配方。`all`：仅当每个列出的键都命中时才选中；在一个键内，其任一值即可。其他值会记录一条错误日志，且不选中任何配方。每个文件保留自己的 `match`                                                                                     |

`names`、`namespaces`、`regex`、`outputs`、`inputs`、`groups` 和 `paths` 只判断合成配方；`types` 按配方类型 id 判断所有配方类型。带有 `includeScripted` 的文件会在每种类型上判断每个键。当某配方类型没有选择条件能读取的物品、标签或 id 时，日志会记录一次：`Recipe type {} has no item, tag or id a recipe selector can read, so a recipe of it is not selected by inputs or outputs; list paths in the selector to read it`。`inputs` 以及指定物品标签的选择条件会在标签绑定完成后判断，比配方晚一步，因此这类移除会出现在第二行日志 `Removed N more recipe(s) by an item tag or an input, once the tags were bound` 中。由 KubeJS 等脚本生成的配方会被保留。

## 配方替换

*合成、战利品与交易*

`<namespace>/recipe_swaps/*.json`

文件名可以自己定，只有文件夹会被读取，多个文件会叠加。把一种物品替换成另一种，作用于合成配方和烧炼配方，无需逐个修改配方。

```json
{
  "requires": ["thermal"],
  "swaps": [
    {
      "from": { "names": ["minecraft:cobblestone", "thermal:tin_ingot"], "tags": ["forge:ingots/tin"] },
      "to": "minecraft:iron_ingot"
    },
    {
      "from": { "names": ["minecraft:string"] },
      "to": "thermal:cured_rubber",
      "output": true,
      "recipes": { "names": ["minecraft:bow", "thermal:*"], "namespaces": ["tconstruct"] }
    }
  ]
}
```

只设置 remainder 而不设置 swaps 的文件：

```json
{
  "recipes": { "names": ["minecraft:mushroom_stew"] },
  "remainder": [
    { "ingredient": "minecraft:potion", "returns": "minecraft:glass_bottle" }
  ]
}
```

| 键          | 必需                                                                                   | 值           | 默认值 | 作用                                                                                                                                                                                                                                                                                       |
| ----------- | -------------------------------------------------------------------------------------- | ------------ | ------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `requires`  | 否                                                                                     | 模组 id 列表 | 无     | 仅当这些模组全部加载时才读取该文件                                                                                                                                                                                                                                                         |
| `swaps`     | 是，除非文件含有 `remainder`、`transfer`、`template`、`edit`、`script` 或 `scriptFile` | 列表         | 无     | 替换项，按顺序应用                                                                                                                                                                                                                                                                         |
| `remainder` | 否                                                                                     | 列表         | 无     | 同时设置 `recipes` 对象且不设置 `swaps` 的文件，用于指定所选合成配方在合成格中留下的物品：每个条目有 `ingredient`（物品名称或以 `#` 开头的物品标签）和 `returns` 物品。每个被消耗的 `ingredient` 都会留下 `returns`，代替它原先留下的物品。`recipes` 接受[配方移除](#配方移除)中的选择条件 |
| `transfer`  | 否                                                                                     | 对象         | 无     | 同时设置 `recipes` 对象且不设置 `swaps` 的文件，使所选合成配方把数据从合成格转移到结果上，见下文的转移                                                                                                                                                                                     |

`swaps` 下的条目：

| 键         | 必需 | 值                | 默认值   | 作用                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| ---------- | ---- | ----------------- | -------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `from`     | 是   | 对象              | 无       | 被替换的内容：`names`（结尾的 `*` 匹配所有以该文本开头的名称）、`namespaces` 和 `tags`，其键与[禁用的方块与物品](#禁用的方块与物品)相同                                                                                                                                                                                                                                                                                                                   |
| `to`       | 是   | 物品名称或 `#tag` | 无       | 替换后的物品，例如 `minecraft:iron_ingot`，或以 `#` 书写的物品标签，例如 `#c:ingots/iron`。使用标签时，原本含有被替换物品的配方槽位会变为该标签，因此任何成员都会被接受。标签不能作为配方的产物：若 `output` 或结果路径会以标签替换产物，则该产物保持不变，日志会说明。`to` 不是合法的物品或标签名称时会跳过该条目，标签不存在时同样跳过                                                                                                                  |
| `output`   | 否   | 布尔值            | `false`  | `true`：`from` 是配方产物时也会被替换，数量保持不变，旧产物的组件会被丢弃。`false`：`from` 是配方产物时保持不变                                                                                                                                                                                                                                                                                                                                           |
| `recipes`  | 否   | 对象              | 所有配方 | 将替换限定在其选择条件所选的配方内，键与 `match` 和[配方移除](#配方移除)相同。`recipes.types` 是配方类型 id，例如 `minecraft:smelting`。列出 `types` 的范围同样涵盖这些类型的配方，并通过其 JSON 进行搜索。带有 `recipes` 的条目不影响烧炼配方，除非其范围列出了它们的类型                                                                                                                                                                                |
| `types`    | 否   | 配方类型列表      | 无       | 替换还会涉及的配方类型，按类型 id 指定，例如 `minecraft:smoking` 或某个模组自己的类型。末尾的 `*` 匹配所有以其前面文本开头的类型，因此 `create:*` 是 Create 的所有类型，单独的 `*` 是所有类型。`*` 出现在其他位置，或名称不合法，会记录并跳过。列出类型的配方通过其 JSON 进行搜索，而不是按类型解析                                                                                                                                                       |
| `except`   | 否   | 对象              | 无       | 排除所选的配方：键与 `recipes` 相同，`match` 也相同                                                                                                                                                                                                                                                                                                                                                                                                       |
| `to` + NBT | 否   | 字符串            | 无       | `to` 的名称后可带 NBT，如 `mod:sword{Tier:2}`。替换后的格子只接受带有该 NBT 的物品，替换后的产物也带有它。1.12.2 上不改动熔炉的输入。在 1.21.1 和 26.x 上，每个组件必须完全一致                                                                                                                                                                                                                                                                           |
| `paths`    | 否   | 路径列表          | 无       | 需要 `types`。将这些类型的配方中的搜索限定在这些位置，每个位置都是从配方 JSON 顶层开始的点分路径，例如 `ingredients.0.item` 或 `results.0.id`。配方中缺少的路径会悄悄跳过。路径中有空的部分会记录并跳过。没有 `types` 的路径会记录为 `has paths but no types, ignoring its paths`。任一部分含有 `result` 或 `output` 的路径会被视为产物，即使 `output` 为 `false` 也会被替换。省略时搜索配方的每个部分，键中含有 `result` 或 `output` 的部分遵循 `output` |

替换后无法解析的配方会保持原样，日志写着 `Left <recipe> alone, its swapped form does not parse`。替换的 `types` 与改写文件顶层的 `types` 一样，与配方的 JSON `type` 字符串进行匹配；而 `recipes` 或 `except` 内部的 `types` 是配方类型 id。

只接受 `from` 物品的槽位会变为 `to`。同时接受其他物品的槽位会保留这些物品并同时接受 `to`，但会失去其标签，因此之后加入该标签的物品不会在此处被取用。`from` 物品会作用于以包含它的标签书写的槽位，`from` 标签则会作用于指定了其中某个物品的槽位。

写成 `#tag` 的 `to` 是标签替换，而不是物品替换。原本接受被替换物品的每个槽位改为接受该标签；同时接受其他物品的槽位保留这些物品，并加入该标签。本身就写成标签的槽位保持不动，日志会说明。

如果 `to` 也被自身的 `from` 匹配，它会保留：`from` 中的其他物品会被替换，只含 `to` 的槽位保持不变。当 `to` 已经是另一个同类配方的输入时（熔炼、高炉、烟熏或营火），烧炼输入不会被替换，日志会指出该配方。

替换会在加载时改写配方文件，因此每次 `/reload` 都会重新执行。配方移除和配方屏蔽按替换前的产物判断配方，与 1.12.2 一致；[禁用的方块与物品](#禁用的方块与物品)、[熔炉文件](#熔炉配方与燃料)和[配方锁](#配方锁)看到的是替换后的配方。

合成配方和烧炼配方会被改写，`types` 中列出的类型的每个配方也会被改写。其他类型的配方若含有被替换的物品，则保持不变，日志会按类型记录一次，并附上一个示例配方。由脚本模组生成的配方不会被改写，日志会说明。日志随后汇总：`Replaced N ingredient(s) and N result(s) in N recipe(s)`，若有剩余则还会显示 `Left N recipe(s) alone`。

转移：让结果保留某个原料的数据，并从另一个原料取得部分数据的文件：

```json
{
  "recipes": { "names": ["mypack:enchant_armor"] },
  "transfer": { "from": "armor", "take": ["enchantments"], "source": "book" }
}
```

| 键       | 必需 | 值                                         | 默认值 | 作用                                                                                                                                                                                                               |
| -------- | ---- | ------------------------------------------ | ------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `from`   | 是   | `armor`、`tool`、`weapon`、物品或 `#` 标签 | 无     | 结果完整保留其数据（包括耐久损耗）的原料。`armor`、`tool` 和 `weapon` 按物品种类匹配；物品名称或 `#` 物品标签则匹配对应的物品                                                                                      |
| `source` | 是   | `book`、物品或 `#` 标签                    | 无     | `take` 中各部分的来源原料。`book` 指附魔书，其存储的附魔算作它的附魔                                                                                                                                               |
| `take`   | 是   | 列表                                       | 无     | 从 `source` 取得的部分：`enchantments` 合并到结果上，等级较高者胜出；结果无法承受或与已有附魔冲突的附魔会被跳过，与铁砧的处理相同；`name` 设置自定义名称；`damage` 设置损耗；`nbt` 合并物品堆叠根 NBT 标签中的内容 |

网格中第一个匹配的原料用于每一项，且两者必须位于不同的格子。只有普通的有序或无序合成配方可以使用转移；其他任何配方类型都会被跳过，日志会说明。结果槽预览、普通点击和 Shift 点击给出的结果相同，原版客户端也会通过槽位更新看到它。日志汇总为：`Gave N crafting recipe(s) a transfer`。

配方改写：`recipe_swaps` 中的文件若含有 `template`、`edit`、`script` 之一或其中几项，且不需要 `swaps`，则按配方 JSON 改写配方。它覆盖 `recipes` 限制和 `types` 列表所指定的配方；两者都给出时，配方必须同时符合二者。

```json
{
  "types": ["minecraft:smelting", "minecraft:blasting"],
  "recipes": { "namespaces": ["minecraft"], "regex": ["_ore$"] },
  "edit": [
    { "op": "multiply", "path": "cookingtime", "by": 0.5, "round": "down" },
    { "op": "set", "path": "experience", "value": 1.0 }
  ]
}
```

```json
{
  "recipes": { "names": ["mypack:iron_rod"] },
  "template": {
    "type": "minecraft:crafting_shapeless",
    "ingredients": [{ "item": "{result.id}" }],
    "result": { "id": "mypack:rod_bundle", "count": "{result.count}" }
  }
}
```

```json
{
  "recipes": { "names": ["minecraft:stick"] },
  "script": "(function (text) { var recipe = JSON.parse(text); recipe.result.count = 8; return recipe; })"
}
```

| Key            | Required            | Value        | Default | What it does                                                                                                                                                                                                                                                                                                                                                             |
| -------------- | ------------------- | ------------ | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `requires`     | 否                  | 模组 id 列表 | 无      | 只有列出的每个模组都已加载时才读取该文件                                                                                                                                                                                                                                                                                                                                 |
| `recipes`      | 与 `types` 二选一   | 对象         | 无      | 选择哪些配方：键与 `match` 和[配方移除](#配方移除)相同。`regex` 是一组针对整个配方 id（例如 `minecraft:iron_ingot`）测试的表达式，id 中任一位置匹配即算数；`outputs`、`inputs`、`groups` 和 `types` 同样参与选择。`recipes.types` 是配方类型 id，而下方文件顶层的 `types` 是配方的 JSON `type`。不合法的 `regex` 会记录日志，文件被跳过                                  |
| `types`        | 与 `recipes` 二选一 | 列表         | 无      | 配方的 JSON `type` 字符串，末尾可加 `*` 作为前缀匹配，与替换的 `types` 相同                                                                                                                                                                                                                                                                                              |
| `template`     | 否                  | 对象         | 无      | 配方变为该对象。每个字符串中的 `{path}` 会被替换为旧配方在该点分路径上的内容，例如 `{result.id}` 或 `{ingredients.0.item}`。只含一个占位符的字符串按原样取值，可以是数字、文本、对象或列表。较长文本中的占位符必须对应单个值，否则该配方保持不动，日志会说明原因。旧配方缺少的路径会使该配方保持不动。不是对象的模板会记录日志并忽略。模板没有条件时，保留配方原有的条件 |
| `edit`         | 否                  | 列表         | 无      | 按顺序对配方做出的修改，见下文                                                                                                                                                                                                                                                                                                                                           |
| `script`       | 否                  | 文本         | 无      | 修改每个匹配配方的 JavaScript，见下文。不能与 `scriptFile` 同时使用                                                                                                                                                                                                                                                                                                      |
| `scriptFile`   | 否                  | 路径         | 无      | 相同用途，为同一命名空间下 `scripts/` 中以 `.js` 结尾的路径，见[脚本](09-control-1.md#脚本)                                                                                                                                                                                                                                                                              |
| `before_swaps` | 否                  | 布尔值       | `false` | `true`：改写在物品替换之前运行。`false`：在其之后运行                                                                                                                                                                                                                                                                                                                    |

| `edit` 键 | 必需                    | 值        | 默认值    | 作用                                                                                                                                                                 |
| --------- | ----------------------- | --------- | --------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `op`      | 是                      | 文本      | 无        | `set` 把 `value` 放到 `path`，路径缺失时会添加，前提是其上一级已存在。`replace` 把 `value` 放到 `path`，并且要求该路径已存在。`multiply` 把 `path` 处的数字乘以 `by` |
| `path`    | 是                      | 点分路径  | 无        | 配方 JSON 中的位置，例如 `cookingtime`、`result.count` 或 `ingredients.0.item`。路径中有空的部分会记录并跳过该修改                                                   |
| `value`   | `set` 和 `replace` 必填 | 任意 JSON | 无        | 要放入的内容。缺少 `value` 会记录并跳过该修改                                                                                                                        |
| `by`      | `multiply` 必填         | 数字      | 无        | 倍数。缺少或非数字的 `by` 会记录并跳过该修改                                                                                                                         |
| `round`   | 否                      | 文本      | `nearest` | 对整数执行 `multiply` 时：`nearest`、`down` 或 `up`。正数绝不会舍入为 0，而是变为 1。写有小数点的数字保持为小数。其他值会记录日志，并使用 `nearest`                  |

改写脚本对每个匹配的配方运行一次，在文件的 `edit` 列表和 `template` 之后运行。脚本必须求值为一个函数，因此要像示例那样用括号包起来。函数只接收配方 JSON 的文本，别无其他，返回 JSON 文本或对象，该返回值即成为配方。函数返回 null 或什么也不返回、返回的不是 JSON 对象、返回的配方无法解析，或函数失败时，配方保持脚本运行前的样子。脚本失败或运行超过 50 毫秒后，直到下一次重载才会再次调用，因此该文件的其他配方保持原样。每个文件在每次重载时，每种情况只记录一次日志： `The script of recipe rewrite file <file> <why> (first seen on <recipe>), keeping each such recipe as it was before the script`, with `<why>` being `failed: <message>`, `returned null`, `returned text that is not JSON`, `returned JSON that is not an object` or `returned a recipe that does not parse`. A file with both `script` and `scriptFile` is logged as `Recipe rewrite file <file> has more than one of script and scriptFile, ignoring both`; its `edit` list and `template` still apply.

无法应用的修改（因 `replace` 或 `multiply` 的路径缺失，或其值不是数字）会使该配方保持不动，日志会说明是哪一个。改写后无法解析的配方保持原样，日志写着 `Left <recipe> alone, its rewritten form from <file> does not parse`。`op` 不是上述三者之一、或没有 `path` 的修改会记录日志并跳过。日志汇总为 `Edited N recipe(s) and rewrote N recipe(s) from a template`。`recipe_swaps` 中既没有 `swaps`、`template`、`edit`、`remainder`，也没有 `transfer` 的文件，会记录为没有 swaps 数组。在 `recipes` 配置中把 `swaps` 设为 `false`，会同时关闭改写和替换。由脚本模组生成的配方不会被改写，日志会说明这一点。

## 配方锁

*合成、战利品与交易*

`<namespace>/recipe_locks/*.json`

文件名由你自己选择，只读取文件夹，多个文件会叠加。在玩家获得进度之前，让合成配方保持锁定。

```json
{
  "advancement": "mypack:deep_miner",
  "team": "miners",
  "objective": "kills",
  "scoreAtLeast": 5,
  "names": ["minecraft:diamond_pickaxe", "thermalfoundation:*"],
  "namespaces": ["tconstruct"],
  "outputs": ["minecraft:diamond_sword", "#forge:ingots/copper"],
  "regex": ["^tconstruct:.*_pickaxe$"]
}
```

| 键                          | 必需 | 值               | 默认值 | 作用                                                                                                                                                                                                                                                                                                 |
| --------------------------- | ---- | ---------------- | ------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `advancement`               | 否   | `namespace:path` | 无     | 玩家合成这些配方所需的进度。一个锁需要它或一项身份条件（`team`，或 `objective` 加 `scoreAtLeast`）；两者都设置时，玩家需要同时满足。两者都没有的文件会被跳过，日志会注明                                                                                                                             |
| `team`                      | 否   | 文本             | 无     | 玩家必须所在的计分板队伍                                                                                                                                                                                                                                                                             |
| `objective`、`scoreAtLeast` | 否   | 文本，整数       | 无     | 玩家在该计分项上的分数至少要达到此值。两者都需要                                                                                                                                                                                                                                                     |
| `names`                     | 否   | 列表             | 无     | 要拦下的配方名称。末尾的 `*` 匹配所有以该文本开头的名称，例如 `thermalfoundation:*`                                                                                                                                                                                                                  |
| `namespaces`                | 否   | 列表             | 无     | 这些命名空间的所有配方                                                                                                                                                                                                                                                                               |
| `outputs`                   | 否   | 物品名称列表     | 无     | 合成其中任一物品的所有配方。以 `#` 开头的名称是物品标签，匹配产物属于该标签的所有配方                                                                                                                                                                                                                |
| `inputs`                    | 否   | 物品名称列表     | 无     | 含有能被其中任一物品满足的原料的每个配方。以 `#` 开头的名称是物品标签                                                                                                                                                                                                                                |
| `groups`                    | 否   | 文本列表         | 无     | 配方的 `group` 字符串为其中之一的所有配方                                                                                                                                                                                                                                                            |
| `regex`                     | 否   | 文本列表         | 无     | Java 正则表达式，匹配配方名称的任意部分（是查找匹配，不是整体匹配；用 `^` 和 `$` 锚定）                                                                                                                                                                                                              |
| `types`                     | 否   | 列表             | 无     | 配方类型 id，例如 `minecraft:smelting`，末尾可加 `*` 作为前缀匹配，与[配方移除](#配方移除)相同                                                                                                                                                                                                       |
| `paths`                     | 否   | 路径列表         | 无     | 用于原料或结果位于不寻常 JSON 键下的配方类型，与[配方移除](#配方移除)相同                                                                                                                                                                                                                            |
| `match`                     | 否   | `any` 或 `all`   | `any`  | `any`：任一列出的键命中时锁定配方。`all`：仅当每个列出的键都命中时才锁定；在一个键内，其任一值即可。其他值会记录一条错误日志，且不选中任何配方                                                                                                                                                       |
| `tooltip`                   | 否   | 文本             | 无     | 添加到该文件通过 `outputs` 选中的物品提示框中的一行，在玩家未通过该锁时显示。通过 `names`、`namespaces`、`regex`、`types`、`inputs` 或 `groups` 选择的锁不显示提示框，因为提示框只能识别物品，无法识别配方。`match` 设为 `all` 时，同时列出 `outputs` 和其他键的锁同样不显示提示框，但合成仍会被禁止 |

没有该进度的玩家，在匹配的配方上会看到空的结果格，工作台、物品栏的 2x2 合成格以及配方书填充合成格时都是如此；拥有该进度的玩家照常合成。熔炉、铁砧和自动合成器不受影响。多个文件会叠加，同时匹配两个文件的配方需要两个进度都具备。没有选中任何配方的文件会被跳过，日志会注明。

## 合成规则

*合成、战利品与交易*

`<namespace>/craft_rules/*.json`

文件名由你自己选择，只读取文件夹，多个文件会叠加。改变指定的合成配方产出什么、在合成格中留下什么，以及谁可以合成，按玩家逐个生效。

```json
{
  "recipes": { "outputs": ["mypack:rune_blade"] },
  "when": { "tag": "smith", "dimensions": "minecraft:overworld", "advancement": "mypack:forge_found" },
  "result": { "copy": ["damage", "enchantments"], "from": "minecraft:iron_sword", "count": 1, "set": "{RuneMark:1b}" },
  "remainders": { "minecraft:stick": "minecraft:coal" },
  "deny": "Only smiths can craft this",
  "scriptFile": "scripts/rune_craft.js"
}
```

规则本身也可以只运行一个脚本，`when` 同样可以包含脚本。下例中，`when` 的脚本接收一个 `rank` 参数，结果脚本会先加载一个共享文件：

```json
{
  "recipes": { "outputs": ["mypack:rune_blade"] },
  "when": { "scriptFile": "scripts/smith_only.js", "args": { "rank": 2 } },
  "scriptFile": "scripts/rune_craft.js",
  "include": ["scripts/rune_common.js"]
}
```

| 键           | 必需 | 值                           | 默认值 | 作用                                                                                                                                                                                                                                                                           |
| ------------ | ---- | ---------------------------- | ------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `requires`   | 否   | 字符串列表                   | 无     | 必须存在的模组 ID、整合包命名空间或 `config:` 选项，与任何定义中的写法相同                                                                                                                                                                                                     |
| `recipes`    | 是   | 对象                         | 无     | 规则涵盖的合成配方，所用的键与 `match` 都与[配方移除](#配方移除)相同。未选中任何配方的文件会被跳过，日志会注明                                                                                                                                                                 |
| `when`       | 否   | 对象                         | 无     | 合成者必须满足的条件，列出的每一项都要满足：与[配方锁](#配方锁)相同的玩家条件（`tag`、带 `scoreAtLeast` 的 `objective`、`gate` 等），另加 `advancement` 和 `dimensions`（`minecraft:the_nether` 这样的名称，或一个列表，其中任一项即可）                                       |
| `result`     | 否   | 对象                         | 无     | 对结果的修改：`count`（1 或更大，且不超过堆叠上限）、`copy`（`damage`、`enchantments`、`name`、`nbt` 组成的列表）配合 `from`（复制来源的原料：`armor`、`tool`、`weapon`、`book`、某个物品或 `#` 矿物词典名，与转移中的写法相同），以及 `set`（以文本形式写的 NBT，合并进结果） |
| `remainders` | 否   | 对象                         | 无     | 原料在合成格中留下的物品：每个键是物品名称或 `#` 矿物词典名，每个值是留下的物品                                                                                                                                                                                                |
| `deny`       | 否   | 文本                         | 无     | 玩家未满足 `when` 时显示在快捷栏上方，每个玩家和每个文件最多每 2 秒显示一次。`card:<id>` 则改为显示该卡片                                                                                                                                                                      |
| `script`     | 否   | 文本                         | 无     | 代替 `scriptFile` 的内联脚本文本，二者不可同时使用。运行与返回方式与 `scriptFile` 相同                                                                                                                                                                                         |
| `args`       | 否   | 对象                         | 无     | 脚本读取为 `args` 的值。非对象的值会被记录到日志并忽略                                                                                                                                                                                                                         |
| `include`    | 否   | `scripts/<name>.js` 或其列表 | 无     | 先于脚本运行的脚本文件，与脚本处于同一作用域                                                                                                                                                                                                                                   |
| `scriptFile` | 否   | `scripts/<name>.js`          | 无     | 为满足 `when` 的玩家运行的脚本。它可以访问 `rdpl`、`player`、`result`（结果堆叠的副本）和 `inputs`（合成格中堆叠的副本数组）。返回物品堆叠会使其成为结果，返回 `"cancel"` 会使结果槽留空，返回其他值则保留结果并记录一条错误                                                   |

规则可以只包含一个脚本，不带其他键，与 `recipes` 并列。`when` 同样接受相同的脚本键，返回 `"cancel"` 的合成规则脚本会拒绝该次合成。完整的脚本约定见[任意定义中的脚本](09-control-1.md#任意定义中的脚本)。

未满足 `when` 的玩家，在工作台和物品栏 2x2 合成格中，会看到匹配配方的结果槽为空，并显示 `deny`；满足条件的玩家照常合成。普通点击与 shift 点击给出相同的结果，原版客户端也会从槽位更新中看到它。没有任何规则选中的配方保持不变。`result` 只作用于普通的有序或无序合成配方；对于其他配方，日志会写明该配方，结果保持不变，而 `when`、`deny`、`remainders` 和脚本仍然生效。若多条规则选中同一配方，则按文件顺序应用，第一条 `when` 未满足的规则会结束检查。通过其他模组自己的合成界面、JEI 和自动化合成的，会得到修改后的结果和留下的物品，但不适用 `when`、`deny` 或脚本。不使用原版合成格更新方式的模组合成台同样会跳过 `when`、`deny` 和脚本，因此会为任何人合成该配方。规则会在服务器每次加载数据时读取：启动时、`/reload` 时以及 `/rdplserver reload` 时；在 `config` 中把 `recipes.swaps` 设为 `false` 即可关闭该文件夹。日志会汇总为：`Gave N crafting recipe(s) a craft rule`。

## 生成器

*合成、战利品与交易*

`<namespace>/for_each/*.json`

文件名由你自己选择，只读取文件夹，多个文件会叠加。生成器会根据模板，为它匹配到的每个物品、方块、生物、值或配方写出一份资源包文件，因此一整族的锭只需一个文件，而不必写十几个。第一个示例为两种锭各生成一个粉末物品、它的配方和模型。第二个示例则为选择器找到的每个配方生成一个新配方。

```json
{
  "for_each": { "items": ["minecraft:iron_ingot", "minecraft:gold_ingot"], "as": "ingot" },
  "files": {
    "data/mypack/items/{ingot.path}_dust.json": {
      "variants": { "{ingot.path}_dust": {} }
    },
    "data/mypack/recipes/{ingot.path}_to_dust.json": {
      "type": "minecraft:crafting_shapeless",
      "ingredients": [{ "item": "{ingot.id}" }, { "item": "minecraft:redstone" }],
      "result": { "item": "mypack:{ingot.path}_dust" }
    },
    "assets/mypack/models/item/{ingot.path}_dust.json": {
      "parent": "minecraft:item/generated",
      "textures": { "layer0": "{ingot.namespace}:item/{ingot.path}" }
    }
  }
}
```

```json
{
  "for_each": { "recipes": { "names": ["minecraft:iron_ingot_from_iron_block"] }, "as": "r" },
  "files": {
    "data/mypack/recipes/{r.name}_twice.json": {
      "type": "minecraft:crafting_shapeless",
      "ingredients": [
        { "item": "{r.result.id}" },
        { "item": "{r.result.id}" }
      ],
      "result": { "item": "minecraft:diamond" }
    }
  }
}
```

生成器也可以用脚本代替模板来生成文件。脚本每次匹配运行一次，并将其作为 `match` 读取，其中的键与占位符所用的相同，因此 `{ingot.name}` 即 `match.name`。脚本返回路径及其 JSON，`args` 和 `include` 的用法与任何定义中的相同：

```json
{
  "for_each": { "items": ["minecraft:iron_ingot", "minecraft:gold_ingot"], "as": "ingot" },
  "scriptFile": "scripts/ingot_files.js",
  "args": { "prefix": "mypack" },
  "include": ["scripts/names.js"]
}
```

| 键                                       | 必需         | 值                           | 默认值 | 作用                                                                                                                                                                                                                   |
| ---------------------------------------- | ------------ | ---------------------------- | ------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`                               | 否           | 字符串列表                   | 无     | 必须存在的模组 ID、整合包命名空间或 `config:` 选项，与任何定义中的写法相同                                                                                                                                             |
| `for_each`                               | 是           | 对象                         | 无     | 要遍历的对象，在 `items`、`blocks`、`entities`、`values` 或 `recipes` 中恰好选一个，另加 `as`，即占位符的前缀                                                                                                          |
| `for_each.items`、`.blocks`、`.entities` | 否           | 文本列表                     | 无     | 要匹配的 ID。每一项可以是一个 ID、正则表达式、`namespace:*`，或仅用于 `items` 的物品标签 `#namespace:tag`。`blocks` 或 `entities` 下的 `#` 条目会记录一条错误并被跳过                                                  |
| `for_each.values`                        | 否           | 对象列表                     | 无     | 每个对象匹配一次。`{as.<key>}` 读取该对象的某个键，嵌套的键用点号分隔                                                                                                                                                  |
| `for_each.recipes`                       | 否           | 配方选择器                   | 无     | 使用与[配方移除](#配方移除)和[配方锁](#配方锁)相同的键选择配方。选择器永远不会选中生成器产生的配方                                                                                                                     |
| `for_each.as`                            | 是           | 文本                         | 无     | 占位符的前缀，`{ingot.id}` 中的 `ingot`                                                                                                                                                                                |
| `files`                                  | 否，配合脚本 | 对象                         | 无     | 每个键是完整的资源包路径，每个值是写入该路径的 JSON 模板。以 `data/` 开头的键为服务端数据，即 `data/<namespace>/<folder>/<name>.json`；以 `assets/` 开头的键为客户端数据，即 `assets/<namespace>/<folder>/<name>.json` |
| `script`                                 | 否           | 文本                         | 无     | 代替 `scriptFile` 的内联脚本文本，二者不可同时使用。它返回输出路径到 JSON 的对象，写法与上方示例相同                                                                                                                   |
| `args`                                   | 否           | 对象                         | 无     | 脚本读取为 `args` 的值。非对象的值会被记录到日志并忽略                                                                                                                                                                 |
| `include`                                | 否           | `scripts/<name>.js` 或其列表 | 无     | 先于脚本运行的脚本文件，与脚本处于同一作用域                                                                                                                                                                           |
| `scriptFile`                             | 否           | 路径                         | 无     | 代替 `script` 运行的脚本文件，运行方式与 `script` 相同，二者不可同时使用。它返回输出路径到 JSON 的对象，写法与上方示例相同                                                                                             |

占位符会在每个字符串值和每个对象键中填充，因此它们既可用于文件路径，也可用于模板内的名称。

| 占位符                                                         | 可用于           | 含义                                                                                              |
| -------------------------------------------------------------- | ---------------- | ------------------------------------------------------------------------------------------------- |
| `{as.id}`                                                      | 物品、方块、生物 | 完整的 ID，`minecraft:iron_ingot`                                                                 |
| `{as.namespace}`、`{as.path}`                                  | 物品、方块、生物 | ID 的两部分                                                                                       |
| `{as.name}`                                                    | 物品、方块、生物 | ID 中的名称部分                                                                                   |
| `{as.<key>}`                                                   | values           | 该对象的该键，嵌套的键用点号分隔                                                                  |
| `{r.name}`、`{r.id}`、`{r.namespace}`、`{r.path}`、`{r.group}` | recipes          | 配方的名称、ID、ID 的两部分，以及它的 group。此处 `r` 代表你的 `as`                               |
| `{r.result.id}`、`{r.result.count}`                            | recipes          | 配方的结果                                                                                        |
| `{r.ingredient}`、`{r.ingredients.N}`                          | recipes          | 第一个原料，以及编号为 `N` 的原料。原料显示为 `namespace:item`，标签原料则显示为 `#namespace:tag` |

未知的占位符会跳过该匹配项，并在日志中记录一条写明该占位符名称的错误；其他匹配项仍会写出。若配方的原料是一组互不相关的物品，则该字段会被省略，因此使用它的模板会跳过该配方。

生成器分四个阶段运行：

| 阶段     | 何时运行                                          | 运行内容                                                                                                  |
| -------- | ------------------------------------------------- | --------------------------------------------------------------------------------------------------------- |
| registry | 模组构造时                                        | 按 ID、正则表达式或 `values` 匹配的生成器。这是唯一可以写入 `items/`、`blocks/` 或 `entities/` 定义的阶段 |
| tags     | 每次数据重载时，加载配方之时，在 recipes 阶段之前 | 带有任何 `#` 选择器的生成器。它们看到的是本次重载的物品标签，并包含整合包的 `tags/` 文件                  |
| recipes  | 每次数据重载时，加载配方之时，在 tags 阶段之后    | 带有 `for_each.recipes` 的生成器                                                                          |
| assets   | 资源加载时，仅在客户端                            | 所有文件都是模型、贴图、方块状态、语言或声音的生成器。每次客户端重载时都会再次运行                        |

tags 或 recipes 生成器若写入 `items/`、`blocks/` 或 `entities/`，则整体被拒绝：日志会注明该文件，并说明物品定义只在注册事件之前存在。只有 registry 生成器能新增物品、方块或实体。在 1.20.1 上，registry 生成器中的正则表达式或 `namespace:*` 只能看到原版 ID，因为 registry 阶段在模组构造时运行，早于其他模组注册自己的内容，所以请在列表中写出其他模组的 ID。仅含资源的生成器可以看到所有模组的 ID。

本版本的每种配方类型都是 JSON，因此生成器可以写出游戏已知的任何类型的配方，包括其他模组的类型。无人注册的类型会在游戏加载该配方时失败，游戏会像记录其他无法解析的配方那样记录它。

tags 与 recipes 阶段的配方和生成它们的数据重载位于同一次重载中，因此配方移除、替换与锁定都会把它们当作普通的整合包配方。这两个阶段写出的其他文件（例如模型或战利品表）会在下一次重载时生效。生成的文件与整合包的普通文件一样，参与移除、替换、锁定等操作。若整合包在同一路径上手工提供了文件，则以手工文件为准，日志会注明。`/rdplserver dump generated` 会把每个生成的文件写入服务器文件夹中的 `rdpl_generated/`，这是检查模板最快的方法。

处理过程无法写入的脚本路径（因为它不在 `data/<namespace>/<folder>/<name>.json` 或 `assets/<namespace>/<folder>/<name>.json` 下，或其所在文件夹在该次处理中不会被读取）会被记入日志，只跳过该路径，其余路径仍会照常写入。

`/reload` 与 `/rdplserver reload` 会重新运行生成器，客户端重载会再次运行 assets 阶段。`items/`、`blocks/` 或 `entities/` 中的输出若有变化，则需要重启，日志行 `Generators reload: <n> file(s) differ from startup, restart needed` 会说明有多少个文件；若这些文件都没有变化，则该行为 `Generators reload: <n> file(s) differ from startup`。`logs/rdpl.log` 中还有两行记录运行情况：`Generators <pass> pass: <n> file(s) from <m> generator(s), <k> skipped`，以及 `Generators <file id>: for_each.recipes matched <n>`。

## 工具提示

*物品、方块与附魔*

`<namespace>/tooltips/*.json`

文件名由你自己选择，只读取文件夹，多个文件会叠加。如果已加载的语言文件中有该键，每一行就是语言键，否则按纯文本处理。物品的行加在末尾，显示为灰色；附魔的行紧跟在附魔名称下方，附魔书和附魔物品都一样。配置中的 `content.tooltips` 可关闭该文件夹。

```json
{
  "items": [
    { "item": "mypack:relic", "clear": true, "lines": ["Nothing is known about it."] },
    { "item": "minecraft:diamond_sword", "regex": "^Attack Damage", "replace": true, "lines": ["Cuts anything."] },
    { "item": "minecraft:iron_sword", "regex": "Durability" },
    { "item": "mypack:ruby", "lines": ["tooltip.mypack.ruby", "Found deep underground. Stage {data:quest.stage|0}."], "when": { "data": { "name": "quest.stage", "atLeast": 1 } } }
  ],
  "enchantments": [
    { "enchantment": "minecraft:sharpness", "lines": ["Extra damage to every mob."] }
  ]
}
```

| 键             | 必需 | 值       | 默认值 | 作用                   |
| -------------- | ---- | -------- | ------ | ---------------------- |
| `items`        | 否   | 对象列表 | 无     | 添加给物品和方块的行   |
| `enchantments` | 否   | 对象列表 | 无     | 添加在附魔名称下方的行 |

`items` 或 `enchantments` 中的每个条目接受以下键。

| 键            | 必需 | 值             | 默认值  | 作用                                                                                                                                                                                                                                                                                 |
| ------------- | ---- | -------------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `item`        | 是   | 物品名称       | 无      | 物品，或方块对应的物品                                                                                                                                                                                                                                                               |
| `enchantment` | 是   | 附魔名称       | 无      | 获得这些行的附魔                                                                                                                                                                                                                                                                     |
| `lines`       | 是   | 文本列表       | 无      | 语言键或纯文本，按顺序显示                                                                                                                                                                                                                                                           |
| `shift`       | 否   | 布尔值         | `false` | `true`：只有玩家按住 Shift 时才显示这些行，因此物品可以附带简短提示，其余内容按需显示。`false`：始终显示                                                                                                                                                                             |
| `position`    | 否   | 整数，0 或更大 | 无      | 这些行放在哪里。`0` 把它们放在物品名称的正下方，附魔条目则放在附魔名称的正下方；`1` 则再往下一行。数字超出提示末尾时，会添加到末尾。省略时，物品的行放在最后，附魔的行紧跟在名称之后。负数会被记录日志，并跳过该条目                                                                 |
| `replace`     | 否   | 布尔值         | `false` | `true`：条目的第一行替换 `position` 处已有的那一行，其余行加在其后。`false`：添加这些行，不删除任何内容。需要 `position`：没有它时日志会说明，并将这些行添加到末尾。当 `position` 超出提示末尾时不会替换任何内容                                                                     |
| `when`        | 否   | 对象           | 无      | 仅当条件成立时显示这些行。只读取 `data`，可以是一个检查或一个列表，与 [同步数据](05-creatures-and-hazards.md#同步数据) 中一样；其他任何键都会记录日志，并跳过该条目                                                                                                                  |
| `clear`       | 否   | 布尔值         | `false` | 仅用于 `items` 条目。`true`：先去掉提示中除物品名称以外的所有行，然后照常添加该条目的行                                                                                                                                                                                              |
| `regex`       | 否   | 文本           | 无      | 仅用于 `items` 条目。一个正则表达式（Java 语法）。凡是匹配到的行都会被去掉，物品名称则永远保留。`replace` 设为 `true` 时，该条目的行会改为替换第一条匹配的行，没有匹配行时则什么也不添加。使用 `regex` 时不需要 `position`。无效的模式会连同文件、物品和模式一起记入日志，并忽略该键 |

**清除与匹配。** `items` 条目使用 `clear` 或 `regex` 时可以省略 `lines`。已有的行会在去掉格式代码后再匹配，因此 `regex` 看到的是 `Attack Damage`，而不是带颜色的 `+7 Attack Damage`，且模式可以匹配行中的任意位置。列表包含每一行，包括属性行和附魔行。带有 `clear` 或 `regex` 的条目会在客户端上所有普通或更高优先级的其他处理程序运行之后再运行，因此它也会移除其他模组以同样方式添加的行，以及资源包自己的行：重量、饮食、锁定、词缀和插槽行，以及同一物品其他条目的行。该条目自己的行会在移除之后添加。其他条目保持原有位置。以最低优先级添加行的模组可能排在其后运行，它的行会保留。`clear` 和 `regex` 只在客户端安装了资源包时生效，在 `vanillaClients` 开启时不生效。

一行可以用 `{data:name|fallback}` 显示同步值。客户端读取的是服务器发给它的同步值，因此未安装该模组的客户端，或开启了 `vanillaClients` 的服务器，都不会显示带 `when` 的条目，而是在行中显示备用值。

**物品中的值。** 一行可以显示所查看物品中存储的值。`{nbt:path}` 会被替换为该路径在物品自身 NBT 标签中对应的值，`{item:path}` 的作用相同。路径写作由点分隔的名称，若某一部分是整数，则从 0 开始计数，选取列表中对应的位置。这在语言键和普通文本中同样有效。

```json
{
  "items": [
    { "item": "mypack:ruby_ring", "lines": ["Charge {nbt:mypack.charge} of {nbt:mypack.max}", "First gem: {nbt:gems.0.id}"] }
  ]
}
```

数字没有小数部分时显示为整数，文本值显示时不带颜色代码。不存在的内容、超出列表末尾的位置，或某部分包含多个值而非单个数字或文本，都不显示任何内容。没有路径的 `{nbt:}` 和从未以 `}` 闭合的 `{nbt:` 会按原样保留在行中，其中空路径的那个会记录日志。

## 条件语言条目

*取决于条件的语言条目*

`<namespace>/langgates/<name>/*.json`

条件文件夹是一个存放语言条目的文件夹，资源包只在它的条件成立期间才加载这些条目，例如某个资源包选项处于开启状态时。文件夹名由你自己选择。`gate.json` 列出条件，它旁边的每个 `<code>.json` 按 `lang/` 中文件的命名方式命名，例如 `en_us.json`，只包含该文件夹要改动的条目。

`assets/mypack/langgates/stupid_names/gate.json` 通过资源包选项来开启该文件夹。

```json
{
  "requires": ["config:stupidNames"]
}
```

`assets/mypack/langgates/stupid_names/en_us.json` 包含它要改动的条目。

```json
{
  "block.mypack.block_a": "Stupid Block!"
}
```

| 键         | 必需 | 值       | 默认值   | 作用                                                                                                                       |
| ---------- | ---- | -------- | -------- | -------------------------------------------------------------------------------------------------------------------------- |
| `requires` | 否   | 文本列表 | 始终生效 | 任何定义的 `requires` 所接受的内容：模组 id、资源包命名空间、`config:` 选项和 `file:` 路径。只有全部成立时，该文件夹才生效 |

文件夹中的条目会替换语言文件里的同名键，并补上语言文件所缺的键，即使任何语言文件里都没有这个键也一样。没有任何条件文件夹生效时，语言文件原样使用。

条件文件夹在每次加载语言时读取，所以改动文件后按 F3+T 即可生效。在资源包选项界面里切换某个条件文件夹用到的 `config:` 选项，点击“完成”时会重新加载语言，无需重启。

多个条件文件夹会叠加。它们按资源包顺序（由低到高）生效，同一资源包内按文件夹名排序（不区分大小写），最后设置某个键的那个胜出。同一个文件夹的 `requires` 必须全部成立，因此两个条件不同的文件夹相当于“或”。不论语言文件和文件夹由哪个资源包持有，文件夹都叠加在语言文件之上，但处于覆盖层级的资源包（[资源包：谁优先](01-getting-started.md#资源包谁优先)）中的 `lang/` 文件，仍然胜过非覆盖层级资源包中的条件文件夹。

针对原版或其他模组的键的文件夹，放在对应的命名空间下，即 `assets/minecraft/langgates/<name>/`，并叠加在该模组自身的 jar 之上。如果文件夹只应在安装了某个模组时生效，请使用 `file:` 条目或资源包命名空间：`requires` 中写了未安装的模组 id 会让游戏停止，并列出资源包所需的模组。为 1.12.2 编写的资源包把 `<code>.lang` 文件放进同样的文件夹（[为 1.12.2 编写的资源包](02-how-packs-work.md#为-1122-编写的资源包)）。

## 药水、药水类型与酿造

*合成、战利品与交易*

`<namespace>/potions/*.json`

文件的路径就是效果的注册名，因此 `mypack/potions/ruby_sight.json` 注册的是 `mypack:ruby_sight`，随后由药水类型引用它。

```json
{
  "name": "effect.mypack.ruby_sight",
  "color": "C0304A",
  "badEffect": false,
  "beneficial": true,
  "instant": false,
  "effectiveness": 0.5,
  "iconTexture": "mypack:textures/effect/ruby_sight.png",
  "attributes": [
    { "attribute": "minecraft:generic.movement_speed", "uuid": "91AEAA56-376B-4498-935B-2F7F68070635", "amount": 0.2, "operation": 2 }
  ]
}
```

`<namespace>/potions/*.json`

```json
{
  "color": "C0304A",
  "icon": { "x": 2, "y": 1 }
}
```

| 键              | 必需 | 值           | 默认值                            | 作用                                                                                                               |
| --------------- | ---- | ------------ | --------------------------------- | ------------------------------------------------------------------------------------------------------------------ |
| `name`          | 否   | 翻译键       | `effect.<namespace>.<name>`       | 玩家看到的名称                                                                                                     |
| `color`         | 否   | 十六进制颜色 | `FFFFFF`                          | 粒子颜色                                                                                                           |
| `badEffect`     | 否   | 布尔值       | `false`                           | `true`：视为有害效果，因此发酵蜘蛛眼会将其反转。`false`：不视为有害效果                                            |
| `beneficial`    | 否   | 布尔值       | `false`                           | `true`：显示为增益效果。`false`：不显示为增益效果                                                                  |
| `instant`       | 否   | 布尔值       | `false`                           | `true`：一次性生效，而不是随时间持续。`false`：随时间持续生效                                                      |
| `effectiveness` | 否   | 浮点数       | `0.5`                             | 接受它只是为了让 1.12.2 的文件能够加载，在所有版本线上都不起作用：1.12.2 原版同样从不读取它                        |
| `attributes`    | 否   | 对象列表     | 无                                | `attribute`（游戏中的 id，例如 `minecraft:generic.movement_speed`）、`uuid`、`amount`（`0.0`）、`operation`（`0`） |
| `icon`          | 否   | 对象         | 无                                | `x` 和 `y`，即图标在 1.12.2 状态图集中的列和行，不写则各为 `0`。仅在没有 `iconTexture` 时读取                      |
| `iconTexture`   | 否   | 纹理路径     | RDPL 图标，设置了 `icon` 时则为无 | 资源包自带的图片，例如 `mypack:textures/effect/rage.png`，整张绘制为图标                                           |

效果的图标是纹理 `assets/<namespace>/textures/mob_effect/<name>.png`，与游戏自带的一样是 18 x 18，资源包在该处提供的文件永远优先。否则，`iconTexture` 指向资源包自带的图片，会被整张复制到该处；单独写 `icon` 则按图标在 1.12.2 状态图集中的位置挑选原版效果的图标，`x` 向右、`y` 向下，均从 0 起，例如跳跃提升是 `{ "x": 2, "y": 1 }`；两者都没写的效果显示 RDPL 图标。

### 药水行为

*药水*

| 设置 | 类型 | 默认值 | 作用 |                                                                                                                                              |
| --------------------------------- | ---------------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `breakSpeed`                      | 浮点数，0 到 16 | `1.0` | 每级的挖掘速度倍数；`0` 会停止挖掘                                                                                                       |
| `blocksSprint`                    | 布尔值 | `false` | `true`：带有该效果的玩家无法疾跑                                                                                                            |
| `tickDamage`                      | 对象 | 无 | 效果持续期间以固定频率伤害生物，并使用 `amount`（`1.0`）、`every`（`20` 刻）和 `damageType`（`magic`），另有下方列出的各键 |
| `tickDamage.perAmplifier`         | 浮点数，0 到 1000 | `0.0` | 每高于 I 一级增加的伤害                                                                                                                       |
| `tickDamage.halvesPerAmplifier`   | 布尔值 | `false` | `true`：每高于 I 一级，`every` 减半；减到 0 时每刻都造成伤害                                                                                        |
| `tickDamage.fireImmuneMultiplier` | 浮点数，0 到 100 | `1.0` | 对火焰无法伤害的生物所造成伤害的倍率                                                                                                            |
| `tickDamage.ignoresHurtTime`      | 布尔值 | `false` | `true`：每次伤害都完整生效，即使紧跟在另一次伤害之后                                                                                                 |

### 药水类型

*药水、药水类型与酿造*

`<namespace>/potion_types/*.json`

文件的路径就是药水类型的注册名，随后由 `potion_bottle` 物品在 `potionTypes` 中引用它。

```json
{
  "baseName": "ruby_sight",
  "effects": [
    { "potion": "mypack:ruby_sight", "duration": 3600, "amplifier": 0, "ambient": false, "showParticles": true }
  ]
}
```

| 键         | 必需 | 值       | 默认值         | 作用                                                                                                                                                                                                                                           |
| ---------- | ---- | -------- | -------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `baseName` | 否   | 字符串   | 命名空间与名称 | 为药水命名：语言键 `item.minecraft.potion.effect.<baseName>`，其他形态则把 `potion` 换成 `splash_potion`、`lingering_potion` 或 `tipped_arrow`。盛放它的 `potion_bottle` 显示相同的名称，1.12.2 资源包的 `potion.effect.<baseName>` 键会被转换 |
| `effects`  | 是   | 对象列表 |                | 见下文                                                                                                                                                                                                                                         |

每个效果接受 `potion`（必需）、`duration`（`3600`）、`amplifier`（`0`）、`ambient`（`false`）和 `showParticles`（`true`）。

### 酿造

*药水、药水类型与酿造*

`<namespace>/brewing/*.json`

文件名可以自己定，只有文件夹会被读取，多个文件会叠加。

```json
{
  "brewing": [
    { "input": "minecraft:potion", "ingredient": "mypack:ruby", "output": "mypack:ruby_potion", "requires": ["mypack"] },
    { "from": "minecraft:awkward", "ingredient": "mypack:ruby", "to": "mypack:ruby_tonic" }
  ]
}
```

每个条目要么是 `input`、`ingredient` 和 `output`，把一种物品酿成另一种物品；要么是 `from`、`ingredient` 和 `to`，把一种药水类型变成另一种。两种写法都必须有 `ingredient`，条目还可以带 `requires`，这样可以只跳过某一个配方而不必跳过整个文件。

## 附魔

*合成、战利品与交易*

`<namespace>/enchantments/*.json`

文件的路径就是附魔的注册名，所以 `mypack/enchantments/venom_edge.json` 会注册 `mypack:venom_edge`。它可以附在 `category` 所属的物品上，以及 `items` 中列出的每个物品上；和其他附魔一样，附魔台会提供它，战利品会带有它，村民也会拿它交易。[灵魂绑定](#灵魂绑定物品)文件还可以标记任何携带它的物品堆叠。

```json
{
  "name": "enchantment.mypack.venom_edge",
  "maxLevel": 3,
  "rarity": "uncommon",
  "slots": ["mainhand"],
  "category": "weapon",
  "items": ["mypack:ruby_blade"],
  "treasure": false,
  "minCost": { "base": 10, "perLevel": 10 },
  "maxCost": { "base": 60, "perLevel": 10 },
  "effects": [
    { "type": "apply_effect", "on": "attack", "potion": "minecraft:wither", "duration": { "base": 100, "perLevel": 60 }, "amplifier": 0 },
    { "type": "damage", "mob": "undead", "amount": { "base": 1.0, "perLevel": 0.5 } }
  ],
  "requires": ["mypack"]
}
```

| 键             | 必需 | 值                                                                                                                                  | 默认值                                        | 作用                                                                                     |
| -------------- | ---- | ----------------------------------------------------------------------------------------------------------------------------------- | --------------------------------------------- | ---------------------------------------------------------------------------------------- |
| `name`         | 否   | 翻译键                                                                                                                              | `enchantment.<namespace>.<name>`              | 玩家看到的名称                                                                           |
| `maxLevel`     | 否   | 1 到 255 的整数                                                                                                                     | `1`                                           | 最高等级。超出范围的值会被限制在范围内，并输出一行错误                                   |
| `rarity`       | 否   | `common`、`uncommon`、`rare`、`very_rare`                                                                                           | `common`                                      | 附魔台和战利品选中它的频率：权重为 10、5、2 或 1                                         |
| `slots`        | 否   | `mainhand`、`offhand`、`head`、`chest`、`legs`、`feet` 的列表                                                                       | `["mainhand"]`                                | 物品必须手持或穿戴在哪个位置，附魔才会生效                                               |
| `category`     | 否   | `armor`、`armor_head`、`armor_chest`、`armor_legs`、`armor_feet`、`weapon`、`digger`、`fishing_rod`、`breakable`、`bow`、`wearable` | 无                                            | 可以附上它的物品种类。`weapon` 是剑，`digger` 是斧、镐和锹                               |
| `items`        | 否   | 物品 ID 的列表                                                                                                                      | 无                                            | 另外可以附上它的物品；没有 `category` 时，只有这些物品可以                               |
| `treasure`     | 否   | 布尔值                                                                                                                              | `false`                                       | `true`：只能在战利品或交易中找到，附魔台从不提供。`false`：附魔台可以提供它              |
| `minCost`      | 否   | 含 `base` 和 `perLevel` 的对象                                                                                                      | `11` 和 `10`                                  | 该等级所需的附魔强度                                                                     |
| `maxCost`      | 否   | 含 `base` 和 `perLevel` 的对象                                                                                                      | `minCost` 的 `base` 加 5，以及它的 `perLevel` | 该等级仍会出现的最大附魔强度                                                             |
| `incompatible` | 否   | 附魔 ID 列表                                                                                                                        | 无                                            | 在附魔台、铁砧和 `/enchant` 中，不能与此附魔同时存在于同一件物品上的附魔。在一侧列出即可 |
| `effects`      | 否   | 对象列表                                                                                                                            | 无                                            | 附魔的作用，见下文                                                                       |
| `requires`     | 否   | 模组 ID 的列表                                                                                                                      | 无                                            | 列出的模组缺少任何一个时，跳过该文件                                                     |

既没有 `category` 也没有 `items` 的文件会被跳过，并在日志中输出一行错误；没有可用栏位的文件同样如此。`items` 中的 ID 即使没有任何已安装模组提供，也没有影响。费用按 `base + perLevel * (level - 1)` 计算。

`effects` 的每一项都有一个 `type`：

| 类型           | 键                                      | 作用                                                                                                                                                                           |
| -------------- | --------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `protection`   | `from`、`amount`                        | 和原版的保护类附魔一样，按穿戴护甲的保护点数计算。`from` 列出 `all`、`fire`、`fall`、`explosion` 和 `projectile`（省略时为 `all`，不包含无视保护的伤害）                       |
| `damage`       | `mob`、`amount`                         | 武器造成的额外伤害，针对 `any`（默认）、`undead`、`arthropod` 或 `illager` 生物                                                                                                |
| `apply_effect` | `on`、`potion`、`duration`、`amplifier` | 给予药水效果。`on` 为 `attack`（被击中的生物获得，默认）或 `hurt`（穿戴者被击中时，攻击者获得）。`potion` 必需，`duration` 以刻为单位（`100`），`amplifier` 为 0 到 255（`0`） |

`amount` 和 `duration` 使用与费用相同的 `base` 和 `perLevel` 组合，`protection` 会把两者向下取整为整数点数。位于非护甲栏位的 `protection` 效果，以及指向未知药水的 `apply_effect`，都会被跳过并输出一行错误。

附魔注册表会随世界一起保存，和自定义药水一样。移除资源包后，服务器会经过 Forge 的缺失条目提示：它要求确认，并先为世界做一份备份；专用服务器会一直等待，除非用 `-Dfml.queryResult=confirm` 启动。ID 会保持预留，不会被其他附魔占用，物品会在标签中以字符串 ID 保留它，资源包缺失期间原版会忽略它，把资源包放回后它就恢复了。

## 铁砧操作

*合成、战利品与交易*

`<namespace>/anvils/*.json`

文件名可以自己定，只有文件夹会被读取，多个文件会叠加。每个文件是一项操作。

把指定的物品放进铁砧的左槽，把它的 `with` 物品放进右槽，铁砧就会按所写的等级数，把左边的物品附上所列的附魔后交还，或者交出它的 `result`；除非指定了更多的数量，否则每边各消耗一个，两边堆叠中剩下的仍留在铁砧里。取出时还可以获得一项进度，并且可以让该物品在获得这项进度之前无法使用：比如一把必须经过加工才能挥动的剑。

```json
{
  "item": "minecraft:iron_sword",
  "with": "minecraft:wooden_sword",
  "result": "minecraft:golden_sword",
  "levels": 3,
  "enchantments": { "minecraft:sharpness": 2 },
  "grants": "mypack:sword_rite",
  "locks": true
}
```

| 键             | 必需 | 值                                               | 默认值   | 作用                                                                                                                                                                                                |
| -------------- | ---- | ------------------------------------------------ | -------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `item`         | 是   | 物品名称、物品名称列表，或 `{ "item", "count" }` |          | 放入左槽的内容（列表中任意一种物品均可），以及一项操作消耗多少个，默认一个；堆叠中剩下的留给下一次。`{ "item": "minecraft:coal", "count": 8 }` 配上钻石 `result`，就是八个煤炭换一颗钻石            |
| `with`         | 是   | 物品名称、物品名称列表，或 `{ "item", "count" }` |          | 放入右槽的内容（列表中任意一种物品均可），以及消耗多少个，默认一个：`{ "item": "minecraft:coal", "count": 10 }` 要求至少一组十个并消耗十个。铁砧从不为单独一件物品开口，所以每项操作都是一对        |
| `result`       | 否   | 物品名称，或 `{ "item", "count" }`               | 左侧物品 | 取代左侧物品交出的内容及其数量，默认一个，并保留左侧物品的标签，所以一把不可破坏的铁镐加十个煤炭可以换回一把不可破坏的钻石镐。附魔会加在最终交出的那件物品上                                        |
| `levels`       | 否   | 整数                                             | `1`      | 这项操作花费的经验等级，至少为 1                                                                                                                                                                    |
| `enchantments` | 否   | 附魔名称到等级的对象                             | 无       | 物品交还时带有的附魔。已经有同等或更高等级的附魔会保持不变，没有任何可提升之处时铁砧不会给出结果，除非设置了 `grants`                                                                               |
| `grants`       | 否   | `namespace:path`                                 | 无       | 取出成果时获得的进度。请把它放在 `advancements/` 下，并使用 `impossible` 条件，这样其他途径就无法获得它                                                                                             |
| `locks`        | 否   | 布尔值                                           | `false`  | `true`：在玩家获得 `grants` 之前，该物品不能用来攻击任何东西、不能使用，也不能用来挖掘；它进入玩家手中时，会告知玩家它在等待什么。仍然允许把它放进铁砧，这正是解锁它的方式。`false`：该物品从不上锁 |

铁砧本身的修复与合并不受影响：只有当左槽放着指定物品、右槽放着它的 `with` 时，这里才会作出响应。

带有 `collectsExperience` 的生物也会在这里花费自己的等级。当它主手拿着 `item`、副手拿着 `with`，并且有足够的 `levels` 可付时，它会走向水平 16 格、上下 4 格范围内的铁砧、开裂的铁砧或损坏的铁砧，进入 3 格以内后进行一次操作：等级从它自己身上扣除，与玩家被扣除的方式相同，`with` 被消耗，铁砧像玩家使用时那样磨损，成果最终落在它的主手上。当它走过某个铁砧操作在 `with` 中指明的掉落物时，会把它捡起放入副手。`grants` 和 `locks` 只与玩家有关，所以生物不会从 `grants` 中获得任何东西，也不受任何锁定的限制。

### 过于昂贵

含有 `tooExpensive` 的文件会挪动铁砧放弃的那个点。花费达到这么多等级或更多的操作会显示“过于昂贵！”，除创造模式外无法取出；单纯改名的花费仍最多比它少一级。它可以单独放在一个文件里，也可以和某项操作放在一起，最后加载的文件生效。

```json
{
  "tooExpensive": 60
}
```

| 键             | 必需 | 值               | 默认值 | 作用                             |
| -------------- | ---- | ---------------- | ------ | -------------------------------- |
| `tooExpensive` | 是   | 整数，1 到 32767 | `40`   | 铁砧操作变得过于昂贵时的等级花费 |

### 铁砧规则

含有 `match` 的文件会改变铁砧修复和合并所指物品的方式。省略的键保持原版做法，所以只含 `match` 的文件与原版完全一样。改名从不受影响：它的一级花费以及物品携带的累积惩罚，仍会加在这里设定的任何花费之上。

```json
{
  "match": "minecraft:iron_sword",
  "repairWith": "minecraft:iron_ingot",
  "repairPerUnit": 0.5,
  "repairCost": 2,
  "combineCost": { "multiplier": 0.5 },
  "penalty": "none"
}
```

| 键              | 必需 | 值                                          | 默认值             | 作用                                                                                          |
| --------------- | ---- | ------------------------------------------- | ------------------ | --------------------------------------------------------------------------------------------- |
| `match`         | 是   | 物品名称、`#tag` 或 `*`                     |                    | 规则针对的左槽物品。物品名称优先于标签，标签优先于 `*`；同类之间以最后加载的文件为准          |
| `repairWith`    | 否   | 物品名称、`#tag` 或 `*`                     | 物品自身的修复材料 | 从右槽修复它的东西                                                                            |
| `repairPerUnit` | 否   | 大于 0 且不超过 1 的数                      | `0.25`             | 每个修复物品恢复的满耐久比例                                                                  |
| `repairCost`    | 否   | 1 到 32767 的整数，或 `{ "multiplier": n }` | 原版               | 修复花费的等级。数字取代原版价格，大于 0 且不超过 100 的倍率按比例缩放它，四舍五入且至少为 1  |
| `combineCost`   | 否   | 同 `repairCost`                             | 原版               | 合并两件该物品时的同类设定                                                                    |
| `bookCost`      | 否   | 同 `repairCost`                             | 原版               | 右槽为附魔书时的同类设定                                                                      |
| `penalty`       | 否   | `"vanilla"`、`"none"` 或 `{ "factor": n }`  | `"vanilla"`        | 累积惩罚每次使用后如何增长。原版将其翻倍再加一，`none` 保持不变，0 到 16 的系数将其相乘再加一 |
| `repair`        | 否   | 布尔值                                      | `true`             | `true`：铁砧修复它。`false`：铁砧不修复它                                                     |
| `combine`       | 否   | 布尔值                                      | `true`             | `true`：铁砧合并两件它。`false`：铁砧不合并两件它；附魔书仍可使用                             |

## 词缀与插槽

*合成、战利品与交易*

`<namespace>/affixes/*.json`、`<namespace>/gems/*.json`

文件名可自行决定，只读取文件夹，多个文件会叠加。词缀文件指定一个物品及其可随机获得的加成，宝石文件指定一个可嵌入插槽的物品。

匹配的物品在玩家第一次持有时随机一次，并保留随机到的结果。宝石在铁砧中按宝石的等级花费嵌入其插槽。物品不能堆叠。移除数据包后，已随机出的数值仍留在物品堆上。

将带有空插槽的已随机物品放在铁砧左槽、宝石放在右槽时，铁砧会返还物品，宝石嵌入第一个空插槽并加上宝石的加成，同时消耗一颗宝石。没有空插槽的物品不会得到任何结果，宝石也不会再被取出。物品的提示框按 `name` 显示每个词缀，随后显示每个插槽是空的还是嵌有宝石。

```json
{
  "item": "minecraft:diamond_sword",
  "rolls": { "min": 1, "max": 2 },
  "sockets": { "min": 0, "max": 3 },
  "affixes": [
    { "name": "Keen", "attribute": "generic.attackDamage", "min": 1.0, "max": 3.0, "operation": 0, "slot": "mainhand", "weight": 3 }
  ]
}
```

| 键        | 必需 | 值                 | 默认值 | 作用                                                             |
| --------- | ---- | ------------------ | ------ | ---------------------------------------------------------------- |
| `item`    | 是   | 物品名称           |        | 进行随机的物品。它不能堆叠：可堆叠的物品属于错误，该文件会被跳过 |
| `rolls`   | 否   | `{ "min", "max" }` | `1`    | 随机出多少个不同的词缀                                           |
| `sockets` | 否   | `{ "min", "max" }` | `0`    | 随机出多少个宝石插槽                                             |
| `affixes` | 是   | 对象列表           |        | 可随机出的内容，每个条目如下。属性未知的条目会被跳过             |

`affixes` 的每个条目接受：

| 键          | 必需 | 值                                                              | 默认值 | 作用                                                             |
| ----------- | ---- | --------------------------------------------------------------- | ------ | ---------------------------------------------------------------- |
| `name`      | 否   | 文本，或语言键                                                  | 无     | 物品提示框中为它显示的一行                                       |
| `attribute` | 是   | 属性名称                                                        |        | 它改变的内容，例如 `generic.attackDamage` 或 `generic.maxHealth` |
| `min`       | 否   | 数字                                                            | `0`    | 它增加的最小值                                                   |
| `max`       | 否   | 数字                                                            | `min`  | 它增加的最大值。两值相同则得到精确加成，否则在两者之间随机       |
| `operation` | 否   | `0`、`1` 或 `2`                                                 | `0`    | `0` 加到属性上，`1` 乘以其基础值，`2` 乘以总值                   |
| `slot`      | 否   | `mainhand`、`offhand`、`head`、`chest`、`legs`、`feet` 或 `any` | `any`  | 物品必须处于哪个栏位，加成才生效                                 |
| `weight`    | 否   | int                                                             | `1`    | 与其他条目相比的概率。同一物品的词缀互不相同，按权重抽取         |

```json
{
  "item": "minecraft:emerald",
  "name": "Emerald",
  "attribute": "generic.maxHealth",
  "amount": 2.0,
  "operation": 0,
  "slot": "any",
  "levels": 1
}
```

| 键          | 必需 | 值                                                              | 默认值 | 作用                                                             |
| ----------- | ---- | --------------------------------------------------------------- | ------ | ---------------------------------------------------------------- |
| `item`      | 是   | 物品名称                                                        |        | 宝石，放在铁砧的右槽                                             |
| `name`      | 否   | 文本，或语言键                                                  | 该物品 | 宝石嵌入插槽后提示框所显示的内容                                 |
| `attribute` | 是   | 属性名称                                                        |        | 宝石改变的内容                                                   |
| `amount`    | 否   | 数字                                                            | `0`    | 它增加的量                                                       |
| `operation` | 否   | `0`、`1` 或 `2`                                                 | `0`    | 与词缀相同                                                       |
| `slot`      | 否   | `mainhand`、`offhand`、`head`、`chest`、`legs`、`feet` 或 `any` | `any`  | 与词缀相同                                                       |
| `levels`    | 否   | int                                                             | `1`    | 嵌入宝石花费的经验等级，最少为 1，且始终低于铁砧的“过于昂贵”界限 |

## 附魔台

*合成、战利品与交易*

`<namespace>/enchanting/*.json`

文件名随你定，只读取文件夹，多个文件会叠加。含有 `enchantment` 的文件塑造一个附魔，含有 `match` 的文件塑造一种物品，其他文件则设置整张附魔台。省略的键保持原版做法，所以只含 `enchantment` 或 `match` 的文件什么也不改变。配置中 `data` 类别的 `enchanting` 设置会关闭整个文件夹。

### 每个附魔

```json
{
  "enchantment": "minecraft:sharpness",
  "weight": 30,
  "minLevel": 2,
  "maxLevel": 4
}
```

| 键            | 必需 | 值             | 默认值   | 作用                                                                              |
| ------------- | ---- | -------------- | -------- | --------------------------------------------------------------------------------- |
| `enchantment` | 是   | 附魔名称       |          | 文件针对哪个附魔                                                                  |
| `off`         | 否   | 布尔值         | `false`  | `true`：附魔台永远不提供它；战利品、交易和铁砧仍然可以。`false`：附魔台可以提供它 |
| `weight`      | 否   | 整数，1 或以上 | 自身的值 | 相对其他附魔被选中的频率；原版的从最稀有的 1 到 10                                |
| `minLevel`    | 否   | 整数，1 或以上 | 自身的值 | 附魔台提供的最低等级                                                              |
| `maxLevel`    | 否   | 整数，1 或以上 | 自身的值 | 附魔台提供的最高等级，可以超过该附魔自身的最高等级                                |

### 每种物品

```json
{
  "match": "minecraft:shears",
  "enchantable": true,
  "enchantability": 10,
  "enchantments": ["minecraft:efficiency", "minecraft:unbreaking"]
}
```

| 键               | 必需 | 值                      | 默认值           | 作用                                                                                         |
| ---------------- | ---- | ----------------------- | ---------------- | -------------------------------------------------------------------------------------------- |
| `match`          | 是   | 物品名称、`#tag` 或 `*` |                  | 放在附魔台上的物品。物品名称优先于标签，标签优先于 `*`；同类之间以最后加载的文件为准         |
| `enchantable`    | 否   | 布尔值                  | 原版             | `true` 让附魔台接受原版拒绝的物品，`false` 则拒绝原版会接受的物品                            |
| `enchantability` | 否   | 整数，1 或以上          | 物品自身的值     | 它接受附魔的能力：越高，抽到的附魔越强越多。原版的范围是 1 到 25；钻石工具为 10，金工具为 22 |
| `enchantments`   | 否   | 附魔名称列表            | 适合该物品的附魔 | 附魔台可以为它抽取的仅有附魔，不论它们原本是否适合该物品                                     |

被设为可附魔却没有自身附魔能力的物品，还需要 `enchantability`，否则永远抽不到任何附魔。

### 整张附魔台

```json
{
  "enchantLevels": [5, 15, 30],
  "enchantCosts": [1, 2, 3],
  "lapisCosts": [1, 2, 3],
  "shelfCap": 20,
  "shelfPower": 1.5,
  "keepLapis": true
}
```

| 键              | 必需 | 值                       | 默认值      | 作用                                                                                                                                                                                              |
| --------------- | ---- | ------------------------ | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `enchantLevels` | 否   | 3 个整数的列表，1 或以上 | 随机值      | 每个槽位从上到下所要求的等级，取代随机得出的等级；其附魔也按该等级抽取                                                                                                                            |
| `enchantCosts`  | 否   | 3 个整数的列表，0 或以上 | `[1, 2, 3]` | 每个槽位被选中后拿走的等级                                                                                                                                                                        |
| `lapisCosts`    | 否   | 3 个整数的列表，1 或以上 | `[1, 2, 3]` | 每个槽位被选中后拿走的青金石，必须放在附魔台中                                                                                                                                                    |
| `shelfCap`      | 否   | 整数，0 或以上           | `15`        | 最多计入多少个书架                                                                                                                                                                                |
| `shelfPower`    | 否   | 0 到 16 的数             | `1`         | 每个书架算作多少，对总数四舍五入                                                                                                                                                                  |
| `keepLapis`     | 否   | 布尔值                   | `false`     | `true`：放入附魔台的青金石在关闭界面后仍留在台中，显示给下一位打开附魔台的玩家，附魔台被破坏时掉落。另一名玩家在别人已打开时再打开，会发现该槽位是空的。`false`：青金石不会留在台中，与原版相同。 |

界面仍在槽位旁及其提示中绘制原版的一、二、三；附魔台检查和拿走的数量以文件为准。

## 睡眠

`<namespace>/sleeping/*.json` 设定整个服务器上床和跳过夜晚的运作方式。文件名由整合包自定；多个文件会叠加，后面的文件设定的键生效，未填写的键保持原版。

```json
{
  "bedSetsSpawn": false,
  "bedSpawnByDay": true,
  "sleepShare": 50,
  "sleepLeavesOutBelow": 54,
  "sleepSays": "rdpl.sleep.asleep",
  "wakeSays": "rdpl.sleep.awake",
  "morningSays": "rdpl.sleep.morning",
  "sleepSaysIn": "chat"
}
```

| 键                    | 必填 | 值                  | 默认值  | 作用                                                                                                                                                    |
| --------------------- | ---- | ------------------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `bedSetsSpawn`        | 否   | 布尔值              | `true`  | `true`：在床上睡觉会移动玩家已有的重生点。`false`：在床上睡觉不再移动玩家已有的重生点；床的界面改为显示“设置重生点”按钮。没有有效重生点的玩家仍会获得床 |
| `bedSpawnByDay`       | 否   | 布尔值              | `false` | `true`：白天使用床会把重生点设在那里，除非玩家潜行。`false`：白天使用床不会设置重生点。仅当 `bedSetsSpawn` 为 `false` 时读取                            |
| `sleepShare`          | 否   | 0 到 100 之间的整数 | `100`   | 必须入睡才能跳过夜晚的已计入玩家百分比；`0` 表示只要一人入睡即可                                                                                        |
| `sleepLeavesOutBelow` | 否   | 整数 (Y)            | 无      | 站在此 Y 以下的清醒玩家不计入                                                                                                                           |
| `sleepSays`           | 否   | 语言键或文本        | 无      | 有人入睡时发给该维度玩家的文字                                                                                                                          |
| `wakeSays`            | 否   | 语言键或文本        | 无      | 夜晚尚未结束时有人离开床时的文字                                                                                                                        |
| `morningSays`         | 否   | 语言键或文本        | 无      | 睡觉跳过夜晚时的文字                                                                                                                                    |
| `sleepSaysIn`         | 否   | `chat` 或 `bar`     | `chat`  | 三条文字显示的位置：聊天栏或动作栏                                                                                                                      |

文字可使用 `%1$s` 玩家名、`%2$s` 入睡的玩家数、`%3$s` 计入的玩家数、`%4$s` 被排除的玩家数；早晨的文字会指出最后入睡的玩家之一。值可以是 RDPL 的现成键（`rdpl.sleep.asleep`、`rdpl.sleep.awake`、`rdpl.sleep.morning`）之一、整合包自己语言文件中的键，或按原样显示的纯文本。

`bedSetsSpawn` 为 `false` 时，床的界面在床不是玩家的重生点时显示“设置重生点”按钮；是重生点时显示蓝色文字；玩家还没有重生点、而这张床将成为重生点时显示红色文字；按钮移动了重生点之后显示绿色文字。用 `/spawnpoint` 设置的重生点算作玩家已有的重生点。`bedSpawnByDay` 为 `true` 时，原版自己的提示行会说明重生点已设置。客户端没有 RDPL 的玩家没有按钮，重生点仍留在原处。

`sleepShare` 会在服务器启动时为每个维度设置 `playersSleepingPercentage` 游戏规则；如果某个维度自己的 `gamerules` 文件列出了该规则，则保留其值，而管理员用 `/gamerule` 设置的值会在下次启动时被改回，前提是该键已设置。`sleepLeavesOutBelow` 是 RDPL 自己的计数，因此原版动作栏中的入睡人数仍显示原版的数字。

环境中的 `rules.sleep` 设为 `false` 后，该维度完全无法睡觉（[环境](06-the-world-1.md#环境)）。

## 方块掉落物

*合成、战利品与交易*

`<namespace>/block_drops/*.json`

文件名可以自己定，只有文件夹会被读取，多个文件会叠加。

方块的战利品表决定它掉落什么，但提供战利品表会整个接管原有的表，而且战利品表无法给出经验。这里的一条规则指定一个方块，以及破坏它时在常规掉落物之外或取而代之的掉落内容，包括经验，同时不触动该方块自己的战利品表。

```json
{
  "block": "minecraft:stone",
  "replace": false,
  "advancement": "mypack:deep_miner",
  "luckAtLeast": 1,
  "drops": [
    { "item": "minecraft:diamond", "count": "1-2", "chance": 0.05, "fortune": 1, "silkTouch": "never" },
    { "item": "minecraft:emerald", "silkTouch": "only" },
    { "experience": "2-4", "chance": 0.5 }
  ]
}
```

`<namespace>/block_drops/*.json`

```json
{
  "block": "minecraft:wheat",
  "properties": { "age": "7" },
  "drops": [
    { "item": "minecraft:gold_nugget", "chance": 0.1 }
  ]
}
```

规则可以用脚本代替其掉落物，也可以与掉落物并存。此规则运行一个带参数并引用共享 include 文件的脚本，本身不掉落任何物品：

```json
{
  "block": "minecraft:stone",
  "scriptFile": "scripts/deep_stone.js",
  "args": { "tier": 2 },
  "include": ["scripts/common.js"]
}
```

| 键                          | 必需         | 值                           | 默认值  | 作用                                                                                                                                               |
| --------------------------- | ------------ | ---------------------------- | ------- | -------------------------------------------------------------------------------------------------------------------------------------------------- |
| `block`                     | 是           | 方块 id                      |         | 规则所监视的方块                                                                                                                                   |
| `properties`                | 否           | 属性到值的对象               | 无      | 只匹配带有这些值的状态，例如原木上的 `{ "axis": "x" }`；不写则匹配所有状态。1.12.2 的 `meta` 不会被读取                                            |
| `replace`                   | 否           | 布尔值                       | `false` | 在掷出这些掉落物之前，是否先丢弃常规掉落物。`true`：丢弃。`false`：保留                                                                            |
| `advancement`               | 否           | `namespace:path`             | 无      | 该规则只对拥有这项进度的玩家生效，因此同一个方块可以在此之前掉落一种东西，在此之后掉落另一种                                                       |
| `luckAtLeast`, `luckAtMost` | 否           | 浮点数                       | 无      | 玩家的幸运属性必须至少或至多为该值。没有玩家参与的破坏不满足此条件                                                                                 |
| `once`                      | 否           | 对象                         | 无      | 让规则对每位玩家只生效一次。`per` 必须为 `player`，`grant` 为某个进度的 id。规则只对尚未拥有该进度的玩家生效，并在规则运行后立即授予该进度。见下文 |
| `runs`                      | 否           | 函数 ID                      | 无      | 每次规则生效时运行的函数，以破坏方块的玩家身份运行；若没有玩家破坏，则在方块位置运行。没有任何资源包提供的函数会被记录到日志中                     |
| `when`                      | 否           | 对象                         | 无      | 按与卡片 `when` 相同的键判断本次破坏。缺省时不做检查                                                                                               |
| `script`                    | 否           | 文本                         | 无      | 内联脚本文本，代替 `scriptFile` 使用，二者不可同时给出。脚本可读取方块位置 `pos`，并可读取 `drops` 与 `state`。返回 `"cancel"` 会清空掉落物        |
| `scriptFile`                | 否           | `scripts/<name>.js`          | 无      | 运行方式与 `script` 相同的脚本文件，代替它使用                                                                                                     |
| `args`                      | 否           | 对象                         | 无      | 脚本以 `args` 读取的值。不是对象的值会被记入日志并忽略                                                                                             |
| `include`                   | 否           | `scripts/<name>.js` 或其列表 | 无      | 先运行的脚本文件，与脚本处于同一作用域                                                                                                             |
| `drops`                     | 否，配合脚本 | 掉落物列表                   |         | 方块被破坏时，每一项各自单独掷骰                                                                                                                   |

每个掉落物：

| 键           | 必需                    | 值                          | 默认值   | 作用                                                                                                                                                                                                   |
| ------------ | ----------------------- | --------------------------- | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `item`       | 是，除非有 `experience` | 物品 id                     |          | 掉落什么                                                                                                                                                                                               |
| `experience` | 否                      | 数字或 `low-high`           |          | 取代物品，以经验球的形式给出这么多经验，在范围内均匀掷出。`chance` 和 `silkTouch` 的适用方式与物品相同                                                                                                 |
| `count`      | 否                      | 数字或 `low-high`           | `1`      | 数量多少，在范围内均匀掷出                                                                                                                                                                             |
| `chance`     | 否                      | 浮点数                      | `1.0`    | 掉落发生的概率，`0.05` 表示每二十次破坏掉一次                                                                                                                                                          |
| `fortune`    | 否                      | 整数                        | `0`      | 工具上每一级时运，最多额外增加这么多个                                                                                                                                                                 |
| `silkTouch`  | 否                      | `either`、`only` 或 `never` | `either` | 该掉落物是需要精准采集的收获、拒绝精准采集，还是不在意。当玩家用精准采集工具破坏一个按 1.12.2 的判断方式可被精准采集的方块时，即视为精准采集：没有方块实体的完整方块，或玻璃板、铁栏杆、蜘蛛网和末影箱 |

规则会看到每一次会掉落方块战利品的破坏，与 1.12.2 相同：玩家的破坏，以及爆炸、活塞、流动的水、生物，还有正在挖穿该方块的资源包生物，这些情况会掷出每一条没有 `advancement` 的规则。当爆炸削减方块自己的掉落物时，这里每个掷出的物品以相同的概率保留；经验不会被削减。同一个方块的多条规则全部生效，其中任何一条的 `replace` 都会先清除常规掉落物。

`when` 同样可以带一个 `script` 成员。只有脚本而没有掉落物的规则是有效的。脚本在 `runs` 函数之后运行，返回 `"cancel"` 的脚本会清空该次破坏的掉落物。完整的脚本约定见 [任意定义中的脚本](09-control-1.md#任意定义中的脚本)。

**`block` 中的标签。** `block` 也可以是以 `#` 书写的方块标签，例如 `"#minecraft:logs"`。标签规则可选地带有 `properties` 对象，将其限定为具有这些方块状态值的方块，与单个方块的规则相同。标签 id 不合法会记录日志，该文件被忽略。成员在首次需要该规则时确定，并在每次重载后重新确定。

**每位玩家一次。** `once` 使用一个进度来记住谁已经领取过奖励，让每位玩家只能获得一次。`per`（必须为 `player`）和 `grant` 都是必需的，缺少其中任何一项，或 `once` 不是对象时，文件会被忽略，并记录一行日志。规则只对服务器上的真实玩家生效，对爆炸、机器或假玩家不生效，并且只在该玩家尚未拥有 `grant` 进度时生效。规则掉落物品并运行其函数之后，玩家会获得该进度，因此下一次破坏不会产生任何效果。如果没有任何资源包提供该进度，日志会说明此规则已跳过，且永远不会生效。`once` 可以与 `advancement` 组合使用，后者同样必须满足。

```json
{
  "block": "minecraft:dirt",
  "replace": true,
  "once": { "per": "player", "grant": "mypack:first_dirt" },
  "runs": "mypack:first_dirt",
  "drops": [ { "item": "minecraft:diamond" } ]
}
```

## 右键收获

*合成、战利品与交易*

`<namespace>/harvests/*.json`

文件名可自行决定，只读取文件夹，多个文件会叠加。

右键点击成熟的作物通常没有任何效果。这里的文件会让所列作物在成熟时可被玩家右键收获：作物掉落平常的战利品，并立即在原地以年龄 0 重新种下，一次点击就替代了破坏方块再补种的两步操作。没有文件时一切照旧；想把选择权交给玩家的资源包，可以在 `requires` 中加入 `config:` 条目，做法与“资源包选项”一节相同。

```json
{
  "requires": ["config:enableRightClickHarvest"],
  "crops": ["minecraft:wheat", "minecraft:carrots", "minecraft:potatoes", "minecraft:beetroots", "minecraft:nether_wart"],
  "replant": true
}
```

`<namespace>/harvests/*.json`

```json
{
  "crops": ["minecraft:beetroots", "minecraft:nether_wart"],
  "age": 3,
  "replant": true
}
```

| 键         | 必需 | 值           | 默认值                 | 作用                                                                                 |
| ---------- | ---- | ------------ | ---------------------- | ------------------------------------------------------------------------------------ |
| `crops`    | 是   | 方块 ID 列表 |                        | 右键即可收获的作物方块，原版或资源包的均可。没有任何东西注册的方块会被跳过并写入日志 |
| `age`      | 否   | int          | 该方块允许的最大 `age` | 文件内所有作物视为成熟的年龄                                                         |
| `replant`  | 否   | boolean      | `true`                 | `true`：作物原地回到年龄 0。`false`：掉落后被移除                                    |
| `requires` | 否   | 字符串列表   | 无                     | 必须存在的模组 ID、资源包命名空间或 `config:` 选项，与所有定义相同                   |

任何带有整数属性 `age` 的方块都可以列入。未成熟的作物、潜行的玩家和旁观者仍按普通右键处理。掉落与破坏该作物时相同，会计入手持工具的时运以及“方块掉落”一节的所有规则；重新种下时，若掉落物中有一颗该作物的种子，就会从中扣除一颗。村民的 `harvestFarmland` 任务是独立的，不受影响。

## 矿脉连锁挖掘

*合成、战利品与交易*

`<namespace>/veins/*.json`

文件名可自行决定，只读取文件夹，多个文件会叠加。

用镐子挖矿石，通常只会破坏那一个方块。这里的文件会指定一组方块和能一次挖完它们的工具：生存模式下的玩家用主手中的某个工具破坏组内方块时，与它相邻的同类方块也会由近到远一并破坏，直到达到上限。没有文件时一切照旧；想把选择权交给玩家的资源包，可以在 `requires` 中加入 `config:` 条目，做法与“资源包选项”一节相同。

```json
{
  "requires": [],
  "blocks": ["minecraft:coal_ore", { "block": "minecraft:oak_log", "properties": { "axis": "y" } }],
  "tools": ["minecraft:iron_pickaxe", "minecraft:diamond_pickaxe"],
  "limit": 16,
  "hunger": 0.5,
  "advancement": "mypack:found_ore"
}
```

| 键            | 必需 | 值                                                                               | 默认值 | 作用                                                                              |
| ------------- | ---- | -------------------------------------------------------------------------------- | ------ | --------------------------------------------------------------------------------- |
| `blocks`      | 是   | 方块 ID 列表，写法与硬度分组相同：1.12.2 用 `meta`，1.20.1 及以后用 `properties` |        | 方块组。同一条矿脉只含同一种方块，组内两种不同的方块不会连在一起                  |
| `tools`       | 是   | 物品 ID 列表，1.12.2 中为 `modid:item:meta`                                      |        | 第一个方块被破坏时持在主手中的工具。不存在的物品会被跳过并写入日志                |
| `limit`       | 否   | int，1 到 256                                                                    | `16`   | 除第一个方块外最多破坏的方块数                                                    |
| `hunger`      | 否   | float，0 或更大                                                                  | `0.1`  | 每多破坏一个方块消耗的饥饿点数。1 点相当于 4 点消耗度。第一个方块照常消耗原版的量 |
| `advancement` | 否   | 文本                                                                             | 无     | 玩家必须拥有的进度，该组才对其生效。不填则对所有人生效                            |
| `requires`    | 否   | 字符串列表                                                                       | 无     | 必须存在的模组 ID、资源包命名空间或 `config:` 选项，与所有定义相同                |

相邻指面、棱或角相接，所以一个方块有 26 个邻居。只在生存模式下生效：创造和旁观模式的玩家仍只破坏一个方块。工具损坏或玩家饱食度降到 0 时停止。每个额外方块都会掉落平常的战利品，会计入手持工具的时运以及“方块掉落”一节的所有规则，并让工具磨损一次。对硬度分组保留的方块不会生效。这只是服务端的资源包数据，客户端无需任何东西。没有任何有效方块或工具的文件会被忽略并写入一行错误日志。

## 下落方块柱

*合成、战利品与交易*

`<namespace>/columns/*.json`

文件名可自行决定，只读取文件夹，多个文件会叠加。

玩家破坏一个方块时，紧贴其上方的、已列出的下落方块（沙砾、沙子）会连续一并被破坏，直到达到上限。每个方块各自触发一次破坏事件，所以领地保护等插件可以阻止它。无论手持什么，方块柱都不会消耗工具耐久，也不受时运、精准采集、熔炼和饥饿影响。

```json
{
  "blocks": ["minecraft:gravel", {"block": "minecraft:sand"}, "minecraft:red_sand"],
  "limit": 256,
  "includeSelf": false,
  "unlessSneaking": false,
  "alternate": {"item": "minecraft:flint", "chance": 0.1}
}
```

| 键               | 必需 | 值                                                                               | 默认值  | 作用                                                                                                                         |
| ---------------- | ---- | -------------------------------------------------------------------------------- | ------- | ---------------------------------------------------------------------------------------------------------------------------- |
| `requires`       | 否   | 字符串列表                                                                       | 无      | 必须已加载的模组 ID，与其他地方相同。                                                                                        |
| `blocks`         | 是   | 方块 ID 列表，写法与硬度分组相同：1.12.2 用 `meta`，1.20.1 及以后用 `properties` |         | 方块匹配，写法与矿脉连锁挖掘的 `blocks` 相同。                                                                               |
| `limit`          | 否   | int，1 到 256                                                                    | `256`   | 被破坏方块上方最多清除的方块数。                                                                                             |
| `includeSelf`    | 否   | bool                                                                             | `false` | `true`：破坏列表中的方块，也会清除其上方的列表方块。`false`：只清除被破坏的方块。                                            |
| `unlessSneaking` | 否   | bool                                                                             | `false` | `true`：潜行的玩家只破坏这一个方块。`false`：潜行不改变破坏的范围。                                                          |
| `dropRules`      | 否   | 布尔值                                                                           | `false` | `true` 时，每个柱状方块的掉落物都会经过“方块掉落物”下的每条规则，与作物收获时一样。`false`：这些规则不作用于柱状方块的掉落物 |
| `alternate`      | 否   | 含 `item` 与 `chance`（0 到 1）的对象                                            | 无      | 柱中每个方块在掷骰成功时掉落 `item`，失败时掉落其自身的方块物品。不填则每个方块以时运 0 掉落平常的战利品。                   |

假玩家从不触发方块柱，创造模式的玩家不会获得掉落物。文件会叠加，使用第一个其方块包含被破坏方块上方那个方块的文件。加载时日志写入 `Loaded N falling column group(s)`，而指定了未注册方块或 `alternate` 有误的文件会写入一条错误日志。

## 树叶消失

*合成、战利品与交易*

`<namespace>/leaf_decay/*.json`

文件名可自行决定，只读取文件夹，一个文件写一条规则，多个文件会叠加。第一个文件需要重启，因为消失钩子只在启动时、且当时已存在文件的情况下才会注册。

当树叶附近的方块发生变化时，更新所及的每片树叶，只要原版允许其消失，就会在 `minTicks` 与 `maxTicks` 之间的随机延迟后被安排一次消失刻，而不必等待原版的随机刻。树叶是否真的掉落，随后由原版自身的消失判定决定：仍与原木相连的树叶会保留，玩家放置的树叶则永远不会被触碰。

```json
{
  "blocks": ["minecraft:oak_leaves", {"block": "minecraft:birch_leaves"}],
  "tag": ["minecraft:leaves"],
  "except": {"blocks": ["minecraft:azalea_leaves"]},
  "dimensions": ["minecraft:overworld"],
  "minTicks": 10,
  "maxTicks": 60
}
```

| 键           | 必需   | 值                                                                          | 默认值   | 作用                                                                                             |
| ------------ | ------ | --------------------------------------------------------------------------- | -------- | ------------------------------------------------------------------------------------------------ |
| `requires`   | 否     | 字符串列表                                                                  | 无       | 必须已加载的模组 ID，与其他地方相同。                                                            |
| `blocks`     | 三选一 | 方块 ID 列表，或带有 `block` 以及可选 `properties` 映射（状态名到值）的对象 | 无       | 规则涵盖的树叶方块。                                                                             |
| `tag`        | 三选一 | 方块标签 ID 列表                                                            | 无       | 规则涵盖方块所属的方块标签，例如 `minecraft:leaves`。                                            |
| `all`        | 三选一 | bool                                                                        | `false`  | `true`：原版允许消失的每一种树叶方块都会被涵盖。`false`：由 `blocks` 和 `tag` 决定涵盖哪些树叶。 |
| `except`     | 否     | 含 `blocks` 和 `tag` 的对象                                                 | 无       | 即使上面的键列出了，规则也不涵盖的树叶，写法相同。                                               |
| `dimensions` | 否     | 维度 ID 列表，例如 `minecraft:overworld` 或 `minecraft:the_nether`          | 所有维度 | 规则生效的维度。名称与数字互不通用。                                                             |
| `minTicks`   | 否     | int，1 到 1200                                                              | `10`     | 树叶消失刻之前的最短延迟。                                                                       |
| `maxTicks`   | 否     | int，1 到 1200                                                              | `60`     | 最长延迟，不能小于 `minTicks`。                                                                  |

一条规则至少需要 `blocks`、`tag`、`all` 之一；三者都没有的文件会写入一条错误日志并被忽略，`maxTicks` 小于 `minTicks` 的文件同样如此。按文件顺序，第一条涵盖该树叶与维度且未将其排除的规则决定延迟。只涵盖原版允许消失的树叶。Dynamic Trees 的树叶永远不会被触碰，即使文件列出了它。这是服务端的数据包内容，客户端无需任何东西；没有文件时不会有额外开销，树叶的行为与现在一样。加载时日志写入 `Loaded N leaf decay rule(s)`，而既没有指定已注册方块也没有指定标签的文件会写入 `Leaf decay <key> names no registered blocks, ignoring it`。

## 树木生长规则

*合成、战利品与交易*

`<namespace>/tree_growth/*.json`

这条规则把逐步生长的树交给并非你的树苗：原版树苗或其他模组的树苗。它与 [树苗](03-blocks-and-items-1.md#树苗) 中 `sapling` 方块的生长键相同，但不注册任何东西。文件名可自行决定，只读取文件夹，多个文件会叠加。

```json
{
  "saplings": ["minecraft:oak_sapling", { "block": "minecraft:birch_sapling" }, "#minecraft:saplings"],
  "chance": 0.2,
  "light": 9,
  "trees": [
    { "vanilla": "minecraft:birch_sapling", "weight": 2 },
    { "own": true }
  ],
  "growBy": "chance",
  "bonemeal": "step"
}
```

| 键                 | 必需 | 值                 | 默认值                     | 作用                                                                                                                                                                                                     |
| ------------------ | ---- | ------------------ | -------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `saplings`         | 是   | 一个目标或一个列表 |                            | 规则接受的树苗状态。目标写作 `"minecraft:oak_sapling"`、`{ "block": "minecraft:birch_sapling" }`，或方块标签 `"#minecraft:saplings"`。当两条规则匹配同一状态时，先加载的那条生效，另一条会写一条警告日志 |
| `chance`           | 否   | 0 到 1 之间的数字  | 无：由方块自己的随机刻决定 | 随机刻或生长刻计入的几率，`0.2` 即五分之一。给出时，由 RDPL 而非方块决定树苗的随机刻                                                                                                                     |
| `light`            | 否   | 整数，与树苗相同   | 无：由方块自己的随机刻决定 | 给出时，由 RDPL 而非方块决定树苗的随机刻                                                                                                                                                                 |
| 树苗中的其他生长键 | 否   | 与树苗相同         | 与树苗相同                 | `trees`、`steps`、`blocked`、`growBy`、`stepTicks`、`catchUp`、`catchUpLimit`、`bonemeal`、`bonemealTicks`、`bonemealChecks`、`biomes`、`needsSky`、`needsWater` 和 `waterRange` 在这里的作用与树苗相同  |

不带 `trees` 时，规则只改变它的其他键所改变的内容。除 `saplings` 外没有其他键的规则会写一条警告日志，且不起任何作用。

规则从不读取 `stages`、`soil`、`log`、`leaves`、`height`、`structure` 或 `structures`：这些由方块自己的阶段、存活判定及它自己的树决定。命中你的某个 RDPL `sapling` 方块的规则会被跳过并写一条警告，因为该方块自己的 JSON 就是它的规则。命中的方块若既不能施用骨粉又不接受随机刻，则会被跳过并写一条警告，因为 RDPL 无法让它开始生长。

Dynamic Trees 的树苗始终交给 Dynamic Trees 处理。命中其中一个的规则会被跳过，日志会说明这一点。

按几率和按随机刻生长，需要 randomTickSpeed 大于 0；为 0 时，这类生长都不会发生。在 `time` 规则下，由世界生成或结构放置的树苗只从随机刻开始，因此 randomTickSpeed 为 0 时它会等待，而玩家种下的树苗仍会生长。

## 花朵扩散

*合成、战利品与交易*

`<namespace>/flower_spreads/*.json`

文件名可自行决定，只读取文件夹，多个文件会叠加。

在草上使用骨粉会长出高草以及该生物群系自带的花。这里放一个文件，就会在方块周围额外添加你指定的花，可以来自任意模组，无论是玩家还是发射器使用骨粉都生效。原版的生长照常进行，这些花会加在它之上。没有文件则不会有任何变化；若整合包希望由玩家自己选择，就在 `requires` 中加入 `config:` 条目，详见资源包选项。

```json
{
  "on": ["minecraft:grass_block"],
  "flowers": ["minecraft:blue_orchid", {"block": "minecraft:dandelion"}],
  "tag": ["minecraft:small_flowers"],
  "everyMod": false,
  "radius": 3,
  "count": 4
}
```

| 键         | 必需 | 值                                                                               | 默认值                                                                | 作用                                                                                                                                               |
| ---------- | ---- | -------------------------------------------------------------------------------- | --------------------------------------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires` | 否   | 字符串列表                                                                       | 无                                                                    | 必须已加载的模组 ID，或 `config:` 选项，与其他地方相同。                                                                                           |
| `on`       | 否   | 方块 ID 列表，写法与硬度分组相同：1.12.2 用 `meta`，1.20.1 及以后用 `properties` | `minecraft:grass`（1.12.2），`minecraft:grass_block`（1.20.1 及以后） | 使用骨粉的方块。骨粉能催生的任何方块都可以，例如作物。                                                                                             |
| `flowers`  | 否   | 方块 ID 列表，可带 `meta` 或 `properties`                                        | 无                                                                    | 要放置的花。不带 `meta` 或 `properties` 的方块会放置其任一状态。                                                                                   |
| `oreDict`  | 否   | 矿物词典名列表（仅 1.12.2）                                                      | 无                                                                    | 注册在这些矿物词典名下的每个方块都会加入花的列表。                                                                                                 |
| `tag`      | 否   | 方块标签列表（1.20.1 及以后）                                                    | 无                                                                    | 这些标签中的每个方块都会加入花的列表。                                                                                                             |
| `everyMod` | 否   | bool                                                                             | `false`                                                               | `true`：加入每个模组的每种花：1.12.2 为每个花方块，1.20.1 及以后为 `minecraft:small_flowers` 标签，但不含凋零玫瑰。`false`：只加入列表中指定的花。 |
| `radius`   | 否   | int，1 到 8                                                                      | `3`                                                                   | 花可以在方块周围多远的圆形范围内放置。                                                                                                             |
| `count`    | 否   | int，1 到 64                                                                     | `4`                                                                   | 每次使用骨粉最多放置的花数。                                                                                                                       |

花只会放在空气中，位于所用方块地面高度之上一格，或其上下一格的位置，并且只放在该花能够存活的地方，绝不会放在所用方块正上方的方块中。花的列表在每次使用时重新读取，因此其他模组稍后填充的标签和矿物词典名同样生效。文件会叠加，使用第一个 `on` 包含该方块的文件。文件至少需要 `flowers`、`oreDict`、`tag` 或 `everyMod` 之一。加载时日志写入 `Loaded N flower spread rule(s)`；没有注册 `on` 方块或没有花来源的文件会写入错误日志并被忽略。在 1.20.1 及以后，使用 `oreDict` 的文件会写入警告，建议改用 `tag`。这是服务端数据，客户端无需任何内容。

## 搬运

*合成、战利品与交易*

`<namespace>/carries/*.json`

文件名可自行决定，只读取文件夹，多个文件会叠加。

潜行并用空的主手右击，会拿起列表中的方块或生物；潜行时右击方块，会把它放回被点击的那一面。搬运中的方块保留其方块实体数据，搬运中的生物保留其全部实体数据。搬运者以一半速度移动，动作栏会显示正在搬运的东西，所搬之物在死亡和重新连接后仍保存在玩家数据里。

```json
{
  "requires": ["config:enableCarrying"],
  "blocks": ["minecraft:chest", "minecraft:furnace", { "block": "minecraft:barrel", "properties": { "facing": "up" } }],
  "mobs": ["minecraft:cow", "minecraft:sheep"]
}
```

| 键                | 必需 | 值                        | 默认值  | 作用                                                                                                                                                                                     |
| ----------------- | ---- | ------------------------- | ------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `blocks`          | 否   | 方块 ID 或匹配对象的列表  | 无      | 可以搬运的方块，原版或资源包中的都可以。每个条目的写法与矿脉连锁挖掘的 `blocks` 条目相同：一个 ID，或带 `block` 和 `properties` 的对象。没有任何东西注册的方块会被跳过，并在日志中记一行 |
| `mobs`            | 否   | 实体 ID 列表              | 无      | 可以搬运的生物，按实体 ID 指定，原版或资源包中的都可以。没有任何东西注册的 ID 会被跳过，并在日志中记一行                                                                                 |
| `onDeath`         | no   | `keep`、`drop`、`release` | `keep`  | 携带者死亡时，携带物会怎样。`keep`：它保留在玩家数据中。`drop`：方块作为物品掉落，生物则被放走。`release`：方块被放在玩家死亡的位置；如果该位置已被占用，则作为物品掉落；生物同样被放走  |
| `includeVariants` | 否   | 布尔值                    | `false` | `true`：本文件中列出的生物同样涵盖以它们为基础的实体变种。`false`：只携带确切 ID 对应的生物                                                                                              |
| `requires`        | 否   | 字符串列表                | 无      | 必须存在的模组 ID、资源包命名空间或 `config:` 选项，与所有定义相同                                                                                                                       |

只能写 ID，不能用标签。门、高大的植物和床这类两格结构无法搬运，受保护的方块和硬度低于 0 的方块也不能。拿起生物时，骑乘者会被甩下，拴绳不作特殊处理，搬运者身上不会绘制任何东西。搬运的数据在游戏升级时不会经过数据修复，方块或生物已无法解析的搬运状态会被清除，并在日志中记一行错误。带有存储界面的资源包生物，在潜行时会被拿起，而不是打开界面。

## 成对的门

*合成、战利品与交易*

`<namespace>/paired_doors/*.json`

文件名由你自定，只读取该文件夹，多个文件会叠加生效。

紧挨着另一扇门、铰链镜像对称的门会一起移动。玩家使用其中一扇门、红石信号改变它、或生物开关它时，另一扇门会随之开关，使双开门的行为像一扇门。没有文件时不会有任何变化；若资源包希望配对由玩家选择，就在 `requires` 中加入 `config:` 条目，见资源包选项。

```json
{
  "requires": [],
  "blocks": ["minecraft:oak_door", {"block": "mypack:gate_door"}],
  "tag": ["minecraft:wooden_doors"],
  "all": false,
  "unlessSneaking": true,
  "mobs": false
}
```

| 键               | 必需 | 值                                | 默认值  | 作用                                                                                                                                                                     |
| ---------------- | ---- | --------------------------------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `requires`       | 否   | 字符串列表                        | 无      | 必须存在的模组 id、资源包命名空间或 `config:` 选项，与其他地方相同。                                                                                                     |
| `blocks`         | 否   | 方块 ID 列表，或带 `block` 的对象 | 无      | 本规则覆盖的门。只能写 ID：门的方块状态只保存朝向、铰链和开启状态，不保存种类，因此无法借此挑出某一种门。规则需要 `blocks`、`tag` 或 `all`，否则会记录一条错误并被忽略。 |
| `tag`            | 否   | 方块标签 ID 列表                  | 无      | 本规则覆盖的门所属的方块标签。不是有效标签 ID 的标签会记录一条错误并被略过。                                                                                             |
| `all`            | 否   | 布尔值                            | `false` | `true`：所有模组的所有门都计入，无需列表。`false`：只计入列表中的门。                                                                                                    |
| `unlessSneaking` | 否   | 布尔值                            | `true`  | `true`：潜行中的玩家只移动他所使用的那扇门。`false`：潜行不产生影响。                                                                                                    |
| `mobs`           | 否   | 布尔值                            | `false` | `true`：由生物、命令或其他模组代码改变的门也会移动其配对门。`false`：配对门不移动，保持现有行为。                                                                        |

两扇门成对的条件是：配对门紧挨着该门、铰链镜像对称且朝向相同、受同一规则覆盖、处于变化前该门所处的开关状态，并且可以用手以同样方式打开。无法用手打开的门，例如铁门，只与同种门配对，并跟随红石和生物，但手动点击从不移动它。任一门上的红石信号会同时移动两扇门；被红石供电的配对门永远不会被它的配对门关上。除玩家点击和红石之外的变化都视为生物变化，只有 `mobs` 为 true 时配对门才会跟随。点击只有在玩家按照声明规则可以使用两扇门时才会移动配对门；红石或生物变化只有在两扇门的声明所有者相同时才会移动它。假玩家从不移动配对门，活板门和栅栏门不包括在内。加载时会记录 `Loaded N paired door rule(s)`，指向未注册方块且没有有效标签的文件会记录一行错误并被忽略。

## 活塞转换

*合成、战利品与交易*

`<namespace>/piston_conversions/*.json`

文件名由你自定，只读取该文件夹，多个文件会叠加生效。

活塞推动方块时，会将其转换为另一种方块：方块移动一格，并以新方块的形式落下。文件可以是一个对象，也可以是每个方块一个对象的列表。

```json
[
  { "block": "minecraft:cobblestone", "becomes": "minecraft:stone" },
  { "block": { "block": "minecraft:oak_log", "properties": { "axis": "x" } }, "becomes": "minecraft:stripped_oak_log[axis=x]" },
  { "block": "mypack:raw_clay", "becomes": "mypack:pressed_clay", "requires": ["mypack"] }
]
```

| 键         | 必需 | 值                                           | 默认值 | 作用                                                                                                                                                                                                         |
| ---------- | ---- | -------------------------------------------- | ------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `block`    | 是   | 方块 ID，或带 `block` 与 `properties` 的对象 | 无     | 被推动时会转换的方块。ID 涵盖该方块的所有状态；带 `properties` 的对象只涵盖具有这些值的状态。未知方块会记录一行日志并跳过该条目。1.12.2 的 `namespace:name:meta` ID 会记录一条警告，并涵盖该方块的所有状态。 |
| `becomes`  | 是   | 方块 ID，需要时加 `[property=value,...]`     | 无     | 方块落下后的形态；未指定的属性保持方块的默认值。未知方块或未填写时，记录一行日志并跳过该条目。                                                                                                               |
| `requires` | 否   | 字符串列表                                   | 无     | 必须存在的模组 ID、资源包命名空间或 `config:` 选项，与其他地方相同。                                                                                                                                         |

只有推动会触发转换：粘性活塞拉回方块时，方块保持原样。带 `properties` 的规则优先于整个方块的规则；两个条目指定同一方块或状态时，后读取的那个生效。被活塞破坏而非移动的方块（如花朵），以及被推着走的物品，不会被转换。方块在移动时即显示新外观，在推动过程中保存的世界会保留新方块。若服务器上的玩家没有该资源包，他们会看到旧方块移动，落地后才显示新方块。每次重载都从没有规则开始，因此移除文件即停止转换。加载时会记录 `Loaded N piston conversion(s)`，其中 N 按每个完整方块以及每个单独的方块状态计数。

## 世界中的物品转换

*合成、战利品与交易*

`<namespace>/item_in_fluid/*.json`, `<namespace>/burn_conversions/*.json`

文件路径会在日志中给出，除此之外没有其他读取方式，因此多个文件会叠加生效。

掉落物会在流体中停留一段时间后，或一被点燃时，转换为另一种物品。每个文件包含一条转换。

`item_in_fluid` 文件：

```json
{ "item": "minecraft:sand", "fluid": "water", "becomes": { "item": "minecraft:clay_ball", "count": 2 }, "ticks": 40 }
```

`burn_conversions` 文件：

```json
{ "item": "minecraft:oak_log", "becomes": { "item": "minecraft:charcoal" }, "requires": ["mypack"] }
```

| 键         | 类型     | 默认值 | 作用                                                                                                                                                                       |
| ---------- | -------- | ------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `item`     | 物品 ID  | 无     | 发生转换的掉落物，写作 `namespace:name`。未知物品会记录一行日志（包含文件名和 ID），并跳过该文件。                                                                         |
| `fluid`    | 流体名称 | 无     | 仅 `item_in_fluid`，必需。物品必须位于其中的流体：`water`、`lava`、其他模组的流体名称，或其方块的 ID。静止与流动的流体都计入。与任何可放置流体都不匹配的名称会跳过该文件。 |
| `ticks`    | 数字     | `20`   | 仅 `item_in_fluid`。物品必须在流体中停留的游戏刻数（每秒 20 刻）。离开流体会重新计数。                                                                                     |
| `becomes`  | 对象     | 无     | 必需。物品转换成的结果，使用下列键。                                                                                                                                       |
| `requires` | 列表     | 无     | 必须存在的模组 ID、资源包命名空间或 `config:` 选项，与其他地方相同。                                                                                                       |

| `becomes` 的键 | 类型    | 默认值 | 作用                                                                        |
| -------------- | ------- | ------ | --------------------------------------------------------------------------- |
| `item`         | 物品 ID | 无     | 结果，写作 `namespace:name`，需要时可在其后加 NBT，如 `mod:sword{Tier:2}`。 |
| `count`        | 数字    | `1`    | 每个输入物品产生的结果数量。                                                |

掉落物堆中的每件物品都会转换：16 个沙子配合 `count` 为 2，会得到 32 个黏土球。结果会占据掉落物的位置，放不进一组的部分会在旁边作为更多组掉落。若两个文件转换同一物品（在同一种流体中），先读取的那个生效。

燃烧转换会在任何火焰伤害下发生：岩浆、火焰方块、燃烧的流体，或已着火的物品。转换结果不会燃烧，它会在岩浆或火焰中毫发无伤地躺着，直到被拾起或消失；即使存档重新加载，它仍不会受火焰伤害。火焰无法伤害的物品（如下界合金装备这类耐火物品）永远不会进行燃烧转换，因为岩浆和火焰方块都无法伤害它。

岩浆会在几个刻内摧毁物品，因此针对 `lava` 的 `item_in_fluid` 文件需要将 `ticks` 设为 1、使用耐火的输入物品，或改用燃烧转换。

物品在流体中停留的时间会随存档保存。两个文件夹在每次重载时都会重新读取。每个有内容的文件夹，加载时都会记录 `Loaded N item in fluid conversion(s)` 或 `Loaded N burn conversion(s)`。

## 发射器行为

*合成、战利品与交易*

`<namespace>/dispenser_behaviors/*.json`

文件的路径会在日志中标明它，除此之外没有任何地方读取它，因此多个文件会叠加。

决定发射器如何处理一件物品。文件可以是一个对象，也可以是每件物品一个对象的列表。

```json
[
  { "item": "mypack:bomb", "action": "shoot", "entity": "mypack:bomb", "speed": 1.4, "inaccuracy": 2.0 },
  { "item": "mypack:sapling_pod", "action": "place", "block": "minecraft:oak_sapling" },
  { "item": "mypack:dust", "action": "none", "requires": ["mypack"] }
]
```

| 键           | 类型    | 默认值         | 作用                                                                                                             |
| ------------ | ------- | -------------- | ---------------------------------------------------------------------------------------------------------------- |
| `item`       | 物品 ID | 无             | 发射器处理的物品，写作 `namespace:name`。未知物品会记录一行日志（包含文件名和 ID），并跳过该条目。               |
| `action`     | 文本    | 无             | 下列动作之一。未知动作会记录一行日志（包含文件名），并跳过该条目。                                               |
| `block`      | 方块 ID | 物品自身的方块 | 仅 `place`。放在发射器前方的方块，写作 `namespace:name`，需要时加 `[property=value,...]`。未知方块会跳过该条目。 |
| `entity`     | 实体 ID | 无             | 仅 `shoot`，必需。在发射器前方生成的实体。ID 未知或未填写时跳过该条目。                                          |
| `speed`      | 数字    | `1.1`          | 仅 `shoot`。实体离开发射器的速度。                                                                               |
| `inaccuracy` | 数字    | `6.0`          | 仅 `shoot`。射击可以偏离正前方的程度。`0` 为笔直飞行。                                                           |
| `requires`   | 列表    | 无             | 必须存在的模组 ID、资源包命名空间或 `config:` 选项，与其他地方相同。                                             |

| 动作    | 发射器的行为                                                                                                 |
| ------- | ------------------------------------------------------------------------------------------------------------ |
| `drop`  | 吐出一件物品，与原版对没有对应行为的物品的处理相同。                                                         |
| `place` | 若前方位置可被替换（如空气），则在那里放置方块并消耗一件物品。否则掉出该物品。                               |
| `shoot` | 在前方生成实体，沿发射器所面对的方向移动，并消耗一件物品。                                                   |
| `fluid` | 在前方放置物品所装的流体，与装满的桶相同，并将空容器留在槽位中。没有流体，或没有可替换的位置时，掉出该物品。 |
| `none`  | 不做任何事，保留该物品堆。发射器会播放失败的咔嗒声。                                                         |

该条目会替换物品原有的行为，包括资源包物品自带的行为。每次重载都会先恢复游戏原有的行为，因此移除文件即可还原。加载时会记录 `Loaded N dispenser behavior(s)`。

## 爆炸转换

*合成、战利品与交易*

`<namespace>/explosion_conversions/*.json`

文件路径会在日志中给出，除此之外没有其他读取方式，因此多个文件会叠加生效。

爆炸波及方块或掉落物时，将其转换为另一种。文件可以是一个对象，也可以是列表；列表中的每个对象都包含 `block` 或 `item` 之一。

```json
[
  { "block": "minecraft:stone", "becomes": "minecraft:cobblestone" },
  { "block": { "block": "minecraft:oak_log", "properties": { "axis": "x" } }, "becomes": "minecraft:stripped_oak_log[axis=x]" },
  { "item": "minecraft:raw_iron", "becomes": { "item": "minecraft:iron_ingot", "count": 2 }, "requires": ["mypack"] }
]
```

| 键         | 类型                                         | 默认值 | 作用                                                                                                                                                                      |
| ---------- | -------------------------------------------- | ------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `block`    | 方块 ID，或带 `block` 与 `properties` 的对象 | 无     | 爆炸会破坏的方块。ID 涵盖该方块的所有状态；带 `properties` 的对象只涵盖具有这些值的状态。未知方块会记录一行日志并跳过该条目。`block` 与 `item` 只能写一个，不能两者都写。 |
| `item`     | 物品 ID                                      | 无     | 爆炸波及的掉落物，写作 `namespace:name`。未知物品会记录一行日志并跳过该条目。                                                                                             |
| `becomes`  | 方块 ID 或对象                               | 无     | 必需。对于 `block`，即留在原处的方块，写作 `namespace:name`，需要时加 `[property=value,...]`。对于 `item`，为带下列键的对象。                                             |
| `requires` | 列表                                         | 无     | 必须存在的模组 ID、资源包命名空间或 `config:` 选项，与其他地方相同。                                                                                                      |

| `becomes` 的键 | 类型    | 默认值 | 作用                                                    |
| -------------- | ------- | ------ | ------------------------------------------------------- |
| `item`         | 物品 ID | 无     | 结果，写作 `namespace:name`，需要时可在其后加额外数据。 |
| `count`        | 数字    | `1`    | 每个输入物品产生的结果数量。                            |

被转换的方块不会被破坏，也不掉落任何东西：它会直接变成原位置的新方块。带 `properties` 的规则优先于整个方块的规则；两个条目指定同一方块或状态时，后读取的那个生效。被转换的物品会占据掉落物的位置，爆炸不会伤害它。堆叠中的每件物品都会转换，放不进一组的部分会在旁边作为更多组掉落。两个条目指定同一物品时，先读取的那个生效。只有服务端上的爆炸会进行转换。每次重载都从没有规则开始，因此移除文件即停止转换。加载时会记录 `Loaded N explosion conversion(s)`。

## 战利品注入

*合成、战利品与交易*

`data/<namespace>/loot_injections/*.json`

此文件夹中的文件会向已存在的战利品表添加池，无论是原版的还是模组的表；它不会像 `loot_tables/` 中的文件那样替换整张表。文件名由你自定，只读取该文件夹，多个文件会叠加生效。被注入的池会在 [战利品移除](#战利品移除) 执行之后加入，因此移除操作永远不会将其去掉。

```json
{
  "target": ["minecraft:chests/simple_dungeon", "@mymod", "/minecraft:chests/village/.*/"],
  "targetType": "chest",
  "where": { "dimensions": ["overworld"] },
  "pools": [
    {
      "name": "mypack_extra",
      "rolls": 1,
      "entries": [
        { "type": "item", "name": "mypack:turnip", "weight": 3 }
      ]
    }
  ]
}
```

| 键           | 必需                      | 值                 | 默认值 | 作用                                                                                                                                                                                                                                                                                                                                  |
| ------------ | ------------------------- | ------------------ | ------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`   | 否                        | 字符串列表         | 无     | 必须存在的模组 ID、资源包命名空间或 `config:` 选项，与任何定义中的写法相同。                                                                                                                                                                                                                                                          |
| `target`     | 是，除非给出 `targetType` | 字符串或字符串列表 | 无     | 本文件添加到的战利品表。每个词为一个表 ID（仅写名称时补 `minecraft:`）、`@namespace`（该命名空间的所有表），或 `/regex/`，它须与完整的 `namespace:path` 匹配。                                                                                                                                                                        |
| `targetType` | 是，除非给出 `target`     | 字符串             | 无     | 按类型缩小范围：`chest`（`chests/`）、`block`（`blocks/`）、`entity`（`entities/`）、`fishing`（`gameplay/fishing`）、`gift`（`gameplay/hero_of_the_village/` 与 `gameplay/cat_morning_gift`）、`barter`（`gameplay/piglin_bartering`）或 `archaeology`（`archaeology/`）。同时给出 `target` 时，两者都必须匹配。其他值会忽略该文件。 |
| `pools`      | 是                        | 战利品池对象列表   | 无     | 普通的战利品表池，写法与 `data/<namespace>/loot_tables/` 中的文件相同。每个池都会添加到本文件指定的每张表中。为每个注入的池指定独有的 `name`，名称已存在于表中的池会被记录并跳过。                                                                                                                                                    |
| `where`      | 否                        | 对象               | 无     | 可包含 `dimensions`、`environments`、`seasons`、`biomes` 与 `structures`。它会作为条件添加到本文件的每个池中，使池只在该处生效。缺省则处处有效。                                                                                                                                                                                      |

- 在 `data` 配置类别中将 `lootInjections` 设为 `false` 即可关闭该文件夹。战利品表属于服务端数据，只需服务端即可。
- `target` 与 `targetType` 键在 [战利品移除](#战利品移除) 中的作用相同。
- 被注入的池中可以使用 [RDPL 新增的战利品函数与条件](#rdpl-新增的战利品函数与条件)。

## 战利品移除

*合成、战利品与交易*

`data/<namespace>/loot_removals/*.json`

此文件夹中的文件会编辑已存在的战利品表，无论是原版的还是模组的：移除条目、修改其权重、数量或物品、调整某个池，或清空整张表。它不会像 `data/<namespace>/loot_tables/` 中的文件那样替换整张表。一个文件可以用 `target` 与 `targetType`（与 [战利品注入](#战利品注入) 中的键相同）指定多张表，同一张表的多个文件都会生效。

```json
{
  "target": "minecraft:chests/simple_dungeon",
  "entries": [
    { "pool": "main", "entry": "minecraft:saddle" },
    { "pool": "main", "item": "minecraft:golden_apple", "set": { "weight": 1, "quality": 0, "count": { "min": 1, "max": 2 } } }
  ],
  "items": [
    "minecraft:golden_apple",
    { "id": "minecraft:diamond_sword", "enchanted": true, "not": { "nbt": { "display": { "Name": "Keepsake" } } } }
  ],
  "pools": [
    { "pool": "main", "rolls": { "min": 1, "max": 3 }, "bonusRolls": 0, "conditions": [], "functions": [] }
  ],
  "replace": { "minecraft:saddle": "minecraft:lead" }
}
```

```json
{ "targetType": "entity", "target": "@nyx", "clear": true }
```

| 键           | 类型                                                   | 含义                                                                                                                                                                  |
| ------------ | ------------------------------------------------------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`   | 字符串列表                                             | 必须存在的模组 ID、资源包命名空间或 `config:` 选项，与任何定义中的写法相同。                                                                                          |
| `target`     | 字符串或字符串列表                                     | 本文件编辑的表：表 ID（仅写名称时补 `minecraft:`）、`@namespace`（该命名空间的所有表），或与完整 `namespace:path` 匹配的 `/regex/`。除非给出 `targetType`，否则必需。 |
| `targetType` | 字符串                                                 | `chest`、`block`、`entity`、`fishing`、`gift`、`barter` 或 `archaeology`：只匹配该类型的表。同时给出 `target` 时，两者都必须匹配。其他值会忽略该文件。                |
| `clear`      | 布尔值，默认 `false`                                   | `true`：移除每个池。表保留为空，其他键都被忽略。`false`：池按原样保留。                                                                                               |
| `entries`    | `{pool, entry}` 或 `{pool, item 或 entry, set}` 的数组 | `{pool, entry}` 移除名为 `pool` 的池中名为 `entry` 的条目。带 `set` 的对象则改为编辑条目，见下文。                                                                    |
| `items`      | 物品 ID 或物品对象的数组                               | 移除每个池中（包括 alternatives、group 与 sequence 内部）该物品的所有条目。对象可更精确地测试物品，见下文。                                                           |
| `pools`      | 对象数组                                               | 原地修改某个池，见下文。                                                                                                                                              |
| `replace`    | 对象，物品 ID 到物品 ID                                | 第一个物品在每个池中的每个顶层物品条目，都改为给出第二个物品。权重、品质、函数与条件保持不变。                                                                        |

`items` 对象可使用以下键，一个不测试其中任何一项的条目会被忽略：

| 键                     | 值                 | 测试内容                                                                                                           |
| ---------------------- | ------------------ | ------------------------------------------------------------------------------------------------------------------ |
| `id`                   | 物品 ID            | 物品是该物品                                                                                                       |
| `enchanted`、`damaged` | 布尔值             | 堆叠是否（或不是）附魔或受损                                                                                       |
| `nbt` 或 `component`   | 对象或 NBT 字符串  | 堆叠带有这些标签，按部分 NBT 匹配。`component` 是 `nbt` 的别名：在此版本中两个键含义相同，同时给出两者则忽略该条目 |
| `allOf`、`anyOf`       | 非空的物品形式列表 | 全部或至少一个形式匹配。形式为物品 ID，或带这些键的对象                                                            |
| `not`                  | 一个物品形式       | 该形式不匹配                                                                                                       |

带 `set` 的 `entries` 对象会改变它找到的条目，且不移除任何内容。它须恰好包含 `item`（该物品的每个物品条目）或 `entry`（名称为其值的条目）之一，`pool` 可选，省略则指所有池：

| `set` 内的键 | 值                        | 作用                                                                        |
| ------------ | ------------------------- | --------------------------------------------------------------------------- |
| `weight`     | 整数，0 到 1000000        | 条目的权重                                                                  |
| `quality`    | 整数，-1000000 到 1000000 | 条目的品质                                                                  |
| `count`      | 数字或 `{min, max}`       | 在条目自身函数之后添加的 `set_count` 函数。非物品条目会忽略它，并给出警告。 |

`pools` 对象需要 `pool` 以及至少一个其他键：

| 键           | 值                  | 作用                                                   |
| ------------ | ------------------- | ------------------------------------------------------ |
| `pool`       | 池名称              | 要修改的池，查找方式与 `entries` 相同                  |
| `rolls`      | 数字或 `{min, max}` | 替换池的抽取次数                                       |
| `bonusRolls` | 数字或 `{min, max}` | 替换池的额外抽取次数                                   |
| `conditions` | 战利品条件列表      | 替换池的每个条件，因此 `[]` 会使其没有任何条件         |
| `functions`  | 战利品函数列表      | 追加到池自身的函数之后，位于池中每个物品条目的函数之后 |

- `pool` 先匹配池的名称。若没有池使用该名称，则 `main` 指第一个池，`pool<N>` 指索引为 N 的池（从 0 开始计数）。
- 条目没有名称，因此 `entry` 匹配条目所给出的内容：物品 ID、标签 ID 或战利品表 ID。使用自定义 `entryName` 指定条目的资源包必须改用物品 ID。
- 纯 `items` ID 会忽略条目的函数，因此无论条目给出的数量、伤害或 NBT 如何，都会移除该条目。测试 `enchanted`、`damaged` 或 `nbt` 的 `items` 对象只能根据表掷出的堆叠来判断，因此它会移除表所给出的匹配堆叠，而不是移除该条目。会给出该物品的 `tag` 条目会保留，所以请在 `entry` 中写出该标签。
- `replace` 保留每个条目的函数。
- 在一个文件中，顺序为：`entries` 移除、`items`、`replace`、带 `set` 的 `entries`，然后是 `pools`。
- 失去所有子项的 alternatives、group 或 sequence 条目也会被移除。
- 移除会在 `loot_injections` 之前执行，因此被注入的池永远不会被移除。RDPL 之后再向表中添加内容的模组会保留它所添加的部分。
- 没有匹配到任何池、条目或物品时，会在 `rdpl.log` 中给出警告，因此移除某个模组后资源包仍能正常工作。
- 在配置中将 `lootRemovals` 设为 `false` 即可停止它们。战利品表属于服务端数据，只需服务端即可。
- 表无法移除生物从其装备上掉落的东西（骷髅的弓或剑）；[生物掉落](#生物掉落)会按物品移除，无论来源。

## RDPL 新增的战利品函数与条件

*合成、战利品与交易*

除原版自带的战利品函数与条件外，RDPL 另外提供两项，可用于 `data/<namespace>/loot_tables/` 中的表，或 `loot_injections/` 与 `loot_removals/` 文件的池中。

```json
{
  "pools": [
    {
      "name": "mypack_bow_only",
      "rolls": 1,
      "conditions": [
        { "condition": "minecraft:entity_properties", "entity": "this", "predicate": { "slots": { "weapon.mainhand": { "items": ["minecraft:bow"] } } } }
      ],
      "entries": [
        { "type": "minecraft:item", "name": "mypack:turnip",
          "functions": [ { "function": "minecraft:toggle_tooltips", "toggles": { "minecraft:enchantments": false } } ] }
      ]
    }
  ]
}
```

| 名称                        | 键                     | 值                         | 作用                                                                                                                                                                                                                                                                                                                                                                                                                      |
| --------------------------- | ---------------------- | -------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `minecraft:toggle_tooltips` | `toggles`              | 工具提示 ID 到布尔值的对象 | 一个战利品函数。`true` 显示物品工具提示的该部分，`false` 将其隐藏，方式是修改物品的 `HideFlags`。可用的 ID 有 `minecraft:enchantments`、`minecraft:attribute_modifiers`、`minecraft:unbreakable`、`minecraft:can_destroy`、`minecraft:can_place_on`、`minecraft:stored_enchantments`、`minecraft:dyed_color`、`minecraft:potion_contents`、`minecraft:jukebox_playable`，它们共用一个标志位。其他 ID 会被忽略并给出警告。 |
| `slots`                     | 槽位名到物品条件的对象 | 对象                       | `entity_properties` 条件的 `predicate` 中的一项。当给出的每个槽位名中，至少有一个该名称的槽位持有符合条件的物品时即满足。未知或不受支持的槽位名会导致该表读取失败。                                                                                                                                                                                                                                                       |

## 繁殖食物

*生物与危害*

`<namespace>/breeding/*.json`

文件名由你决定，只读取该文件夹，多个文件会叠加。

```json
{
  "breeding": [
    { "entity": "minecraft:pig", "items": ["mypack:turnip"] },
    { "entity": "minecraft:chicken", "items": ["mypack:corn_kernel", "mypack:rye"], "temptSpeed": 1.2 }
  ]
}
```

| 键           | 必需 | 值           | 默认值 | 作用                                 |
| ------------ | ---- | ------------ | ------ | ------------------------------------ |
| `entity`     | 是   | 实体 ID      | 无     | 动物，按其确切 ID 指定。不匹配子类   |
| `items`      | 是   | 物品 ID 列表 | 无     | 食物                                 |
| `temptSpeed` | 否   | 数字         | `1.0`  | 动物跟随手持其中一种物品的玩家的速度 |

这些食物会被添加到动物已接受的食物之中。它们以动物自身食物的方式喂养动物：右键点击会使成年动物进入发情状态，并加快幼崽的成长。马、驴、骡和羊驼必须已被驯服且已成年，与金胡萝卜相同，且食物不会治疗或促进小马成长。已经会跟随其自身食物的动物，也会以 `temptSpeed` 的速度跟随手持这些物品的玩家；其他动物不会开始跟随。模组动物按其 ID 生效，除非其自身的类自行决定食物。

## 生物掉落

*合成、战利品与交易*

`<namespace>/mob_drops/*.json`

此文件夹中的文件会改变具名生物死亡时的掉落。它会从掉落物中移除物品，无论这些物品来自战利品表，还是来自生物穿戴和手持的装备；也可以按击杀者手持的物品或致死伤害的类型添加物品堆。它适用于任何生物，包括原版生物和其他模组的生物，这是实体变种的 `dropChance` 做不到的。多个文件会叠加生效。先执行所有移除，然后按文件顺序执行每次添加，因此 `unlessDropped` 检查能看到其前面的添加。

```json
{
  "entities": ["minecraft:wither_skeleton"],
  "strip": ["minecraft:stone_sword", "minecraft:bow"],
  "stripTagged": false,
  "adds": [
    { "item": "minecraft:wither_skeleton_skull", "killerHolds": ["mypack:blade"], "damageTypes": ["fireworks"], "unlessDropped": ["minecraft:wither_skeleton_skull"] },
    { "item": "mypack:fragment", "count": { "min": 1, "max": 2 }, "chance": 0.5, "unlessDropped": ["minecraft:wither_skeleton_skull"] }
  ]
}
```

文件可以把一种掉落物换成另一种，添加项还可以依赖已有的掉落物、给出经验，或要求击杀者的幸运值：

```json
{
  "entities": ["minecraft:skeleton"],
  "replace": { "minecraft:bone": "mypack:old_bone", "minecraft:arrow": "mypack:flint_arrow" },
  "adds": [
    { "item": "mypack:marrow", "ifDropped": ["mypack:old_bone"], "luckAtLeast": 1 },
    { "experience": "3-6", "playerOnly": true, "luckAtMost": 0 }
  ]
}
```

生物文件可以用一个 `when` 脚本判断生物，添加项也可以运行自己的带参数脚本：

```json
{
  "entities": ["minecraft:zombie"],
  "when": { "dimensions": ["overworld"], "scriptFile": "scripts/night_only.js" },
  "adds": [
    { "item": "mypack:coin", "count": 1, "scriptFile": "scripts/coin.js", "args": { "value": 5 }, "include": ["scripts/common.js"] }
  ]
}
```

| 键                                                                                                             | 必填 | 值                               | 默认值  | 作用                                                                                                                                                                      |
| -------------------------------------------------------------------------------------------------------------- | ---- | -------------------------------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `entities`                                                                                                     | 是   | 实体 ID 或种类列表               |         | 该文件适用的生物，按注册表 ID 或种类匹配（`#monster`、`#creature`、`#ambient`、`#water_creature`）                                                                        |
| `strip`                                                                                                        | 否   | 物品 ID 或 `#标签` 列表          | 无      | 从这些生物的掉落物中移除                                                                                                                                                  |
| `stripTagged`                                                                                                  | 否   | 布尔值                           | `false` | `true`：带有除耐久外 NBT 的物品堆（附魔、命名等）会像 `strip` 一样从掉落物中移除。`false`：会保留                                                                         |
| `except`                                                                                                       | 否   | 实体名称、种类、团队或标签的列表 | 无      | 即使 `entities` 包含也不受此文件影响的生物，写法与 `entities` 相同                                                                                                        |
| `requires`                                                                                                     | 否   | 字符串列表                       | 无      | 必须存在的模组 ID、整合包命名空间或 `config:` 选项，与任何定义一样                                                                                                        |
| `includeVariants`                                                                                              | 否   | 布尔值                           | `false` | `true`：实体变种也算作其所基于的实体，因此 `minecraft:zombie` 的变种会采用为僵尸列出的规则。`false`：只有精确的 ID 才算                                                   |
| `replace`                                                                                                      | 否   | 对象，物品 ID 到物品 ID          | 无      | 第一种物品的每个掉落物都会变成第二种物品，保留数量但不保留旧物品堆的 NBT。在 `strip` 之后、`adds` 之前运行。只有 `replace` 的文件也有效                                   |
| `when`                                                                                                         | 否   | 对象                             | 无      | 在生物所在处判断生物：世界键与 `where` 相同，另加 `script`，它将生物视为 `entity`。需要玩家的键，如 `advancement` 或声望，不对生物检查。未满足的生物会被该文件跳过        |
| `ranks`                                                                                                        | 否   | 等级名称列表                     | 任意    | 文件只适用于这些[等级](05-creatures-and-hazards.md#生物等级)之一的生物。省略则表示所有生物，无论是否有等级                                                                |
| `where`                                                                                                        | 否   | 对象                             | 无      | `dimensions`、`environments`、`seasons`、`biomes` 和 `structures`，在生物处检查。省略则表示所有地方。在添加项中也可使用                                                   |
| `adds`                                                                                                         | 否   | 对象列表                         | 无      | 添加到掉落物中的物品堆                                                                                                                                                    |
| `adds[].item`                                                                                                  | 是   | 物品 ID                          |         | 要添加的物品                                                                                                                                                              |
| `adds[].count`                                                                                                 | 否   | 整数，或 `{min, max}`            | `1`     | 物品堆的数量                                                                                                                                                              |
| `adds[].chance`                                                                                                | 否   | 0 到 1 之间的数                  | `1.0`   | 每次击杀掷一次                                                                                                                                                            |
| `adds[].killerHolds`                                                                                           | 否   | 物品 ID 或 `#标签` 列表          | 无      | 击杀者主手持有其中之一                                                                                                                                                    |
| `adds[].damageTypes`                                                                                           | 否   | 伤害类型 ID 列表                 | 无      | 致死伤害属于其中之一。不带命名空间的名称视为 `minecraft:`，因此 `fireworks` 是烟花伤害，模组的伤害类型也能匹配                                                            |
| `adds[].requireAll`                                                                                            | 否   | 布尔值                           | `false` | `true`：给出的每一项都必须满足。`false`：`killerHolds` 或 `damageTypes` 满足其一即可。两者都未给出时，该添加始终生效                                                      |
| `adds[].unlessDropped`                                                                                         | 否   | 物品 ID 或 `#标签` 列表          | 无      | 若掉落物（包括之前的添加）中已有其中之一，则跳过此添加                                                                                                                    |
| `adds[].killerWears`                                                                                           | 否   | 物品 ID 或 `#标签` 列表          | 无      | 击杀者（玩家）在护甲栏或 Curios 栏位中穿戴其中之一。与 `killerHolds` 叠加：两者都必须满足                                                                                 |
| `adds[].advancement`                                                                                           | 否   | `namespace:path`                 | 无      | 只有玩家击杀了该生物并拥有此进度时，添加项才生效                                                                                                                          |
| `adds[].team`、`notTeam`、`anyTeam`、`tag`、`objective`、`scoreAtLeast`、`scoreOf`、`dietAtLeast`、`dietCount` | 否   | 与配方锁相同                     | 无      | 击杀的玩家需要具备的地位，检查方式与配方锁相同。非玩家的击杀永远不满足此条件                                                                                              |
| `adds[].ifDropped`                                                                                             | 否   | 物品 ID 列表                     | 无      | 只有掉落物（包括之前的添加）中至少有其中一项时，添加项才生效                                                                                                              |
| `adds[].experience`                                                                                            | 否   | 数字或 `low-high`                | 无      | 添加项生效时在生物处生成的经验球，在范围内均匀掷出。没有 `item` 时，该添加项只给出经验。`chance`、击杀条件和 `runs` 的适用方式与物品相同。`count` 和 `looting` 只影响物品 |
| `adds[].luckAtLeast`, `luckAtMost`                                                                             | 否   | 浮点数                           | 无      | 击杀的玩家的幸运属性必须至少或至多为该值。非玩家的击杀永远不满足此条件                                                                                                    |
| `adds[].runs`                                                                                                  | 否   | 函数 ID                          | 无      | 每次添加项生效时运行的函数，以击杀的玩家身份运行；若没有玩家击杀，则在生物处运行                                                                                          |
| `adds[].script`                                                                                                | 否   | 文本                             | 无      | 代替 `adds[].scriptFile` 的内联脚本文本，二者不可同时使用。它将生物视为 `entity`，并同时看到 `drops`。返回 `"cancel"` 会清空该生物的掉落物                                |
| `adds[].scriptFile`                                                                                            | 否   | `scripts/<name>.js`              | 无      | 运行方式与 `adds[].script` 相同的脚本文件，代替它使用                                                                                                                     |
| `adds[].args`                                                                                                  | 否   | 对象                             | 无      | 脚本读取为 `args` 的值。非对象的值会被记录到日志并忽略                                                                                                                    |
| `adds[].include`                                                                                               | 否   | `scripts/<name>.js` 或其列表     | 无      | 先于脚本运行的脚本文件，与脚本处于同一作用域                                                                                                                              |
| `adds[].looting`                                                                                               | 否   | 整数                             | `0`     | 击杀者武器上每一级抢夺附加的额外物品数量                                                                                                                                  |
| `adds[].playerOnly`                                                                                            | 否   | 布尔值                           | `false` | `true`：只有玩家击杀了该生物时添加项才生效，因此由 `/kill`、火焰或其他生物造成的击杀不会添加任何内容                                                                      |

只有玩家击杀生物，或物品的掉落概率大于 1 时，生物才会掉落穿戴和手持的装备，因此移除装备只在这种击杀中可见。配置中 `data` 类别的 `mobDrops` 可关闭此文件夹。掉落物属于服务端数据，只需服务端即可。

文件本身也可以带有 `script` 或 `scriptFile`，它在剔除和添加之后运行。其中返回 `"cancel"` 的脚本会清空该生物的全部掉落物。完整的脚本约定见 [任意定义中的脚本](09-control-1.md#任意定义中的脚本)。

## 玩家战利品

*合成、战利品与交易*

`<namespace>/player_loot/*.json`

文件名可以自己定，只有文件夹会被读取，多个文件会叠加。

游戏没有给玩家提供专属的战利品表：死亡时只掉落物品栏，也没有资源包可以覆盖的表名。RDPL 新增了一张，在玩家死亡时掷出：

```json
{
  "table": "mypack:entities/player",
  "mode": "add",
  "rollOnKeepInventory": false,
  "dropLoose": false
}
```

条目也可以只是一个脚本，没有战利品表，并且与其他脚本一样获得参数和包含文件：

```json
{
  "scriptFile": "scripts/death_toll.js",
  "args": { "toll": 5 },
  "include": ["scripts/common.js"]
}
```

| 键                    | 必需         | 值                           | 默认值  | 作用                                                                                                                                        |
| --------------------- | ------------ | ---------------------------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------- |
| `table`               | 否，配合脚本 | 表名称                       |         | 玩家死亡时掷出的战利品表                                                                                                                    |
| `mode`                | 否           | `add` 或 `replace`           | `add`   | 表中的物品是加入物品栏，还是取代物品栏                                                                                                      |
| `rollOnKeepInventory` | 否           | 布尔值                       | `false` | `true`：在保留了物品栏的死亡中仍然掷这张表。`false`：在这类死亡中不掷                                                                       |
| `script`              | 否           | 文本                         | 无      | 代替 `scriptFile` 的内联脚本文本，二者不可同时使用。它将死亡的玩家视为 `entity`，并同时看到 `drops`。返回 `"cancel"` 会清空该次死亡的掉落物 |
| `scriptFile`          | 否           | `scripts/<name>.js`          | 无      | 运行方式与 `script` 相同的脚本文件，代替它使用                                                                                              |
| `args`                | 否           | 对象                         | 无      | 脚本读取为 `args` 的值。非对象的值会被记录到日志并忽略                                                                                      |
| `include`             | 否           | `scripts/<name>.js` 或其列表 | 无      | 先于脚本运行的脚本文件，与脚本处于同一作用域                                                                                                |
| `when`                | 否           | 对象                         | 无      | 判断死亡的玩家：与卡片的 `when` 使用相同的键，另加 `script`，它将死亡的玩家视为 `player`。未满足时会暂缓该条目                              |
| `dropLoose`           | 否           | 布尔值                       | `false` | 物品是否直接放在地上，而不是加入死亡掉落物。`true`：直接放在地上。`false`：加入死亡掉落物                                                   |

`add` 会把表中的物品与物品栏一起掉落，适合击杀悬赏。`replace` 会丢弃物品栏，只掉落表中掷出的内容，但永远不会丢弃[灵魂绑定](#灵魂绑定物品)物品。

`rollOnKeepInventory` 为 `false` 时，在 `keepInventory` 下的死亡（以及旁观者的死亡，旁观者总是保留物品栏）不会掷出任何东西。打开它则能让保留物品栏的世界里死亡依然有代价。

多个文件会叠加，各自按自己的条件求值。只要有任何一个适用的条目是 `replace`，物品栏就会在掷骰前被清空一次，因此与它并存的 `add` 条目仍然会生效。

这张表就是一张按名称查找的普通战利品表：它可以放在资源包的 `loot_tables/entities/player.json`，可以是任何原版或模组的表，也可以由 `loot_injections` 触及。战利品上下文：死亡的玩家是被掠夺的实体，击杀者（如果有）是击杀的玩家，伤害来源也已设置，所以 `killed_by_player`、`entity_properties`、`random_chance_with_looting` 等等都能正常工作。

有一个战利品函数是 RDPL 自己的，可以在任何有被掠夺实体的表中使用：`rdpl:killed_name` 会以受害者的名字为掉落物命名。`format` 决定显示名称的样式（`%s` 代表受害者，默认只显示名字），而 `tag` 则把纯名字写入一个 NBT 字符串键，供自己读取它的物品使用。

```json
{ "item": "mypack:human_skull", "weight": 1,
  "functions": [ { "function": "rdpl:killed_name", "format": "%s's Skull" } ] }
```

**墓碑模组。** 掷出的物品会在任何墓碑模组读取之前加入普通的死亡掉落物，所以它们会与其他物品一起进入墓碑（`replace` 会让表的内容而不是物品栏进入墓碑）。无需任何设置。

`dropLoose` 完全绕过掉落物列表：物品被直接放进世界，所以墓碑模组永远看不到它们；物品栏进入墓碑，表中的物品则散落在地上留给击杀者。适用于属于击杀者而不是受害者墓碑的战利品。没有墓碑模组时，它几乎没有区别。注意：这些物品在下游任何环节取消掉落之前就已经存在，所以凡是在死亡被取消后不应保留的条目，都应当关闭它。

脚本条目会在其战利品表（如果有）之后运行。返回 `"cancel"` 的脚本会清空该次死亡的掉落物，与生物掉落相同。完整的脚本约定见[任意定义中的脚本](09-control-1.md#任意定义中的脚本)。

在 `data` 配置类别中把 `playerLoot` 设为 `false`，即可完全关闭这个文件夹。

## 灵魂绑定物品

*合成、战利品与交易*

`<namespace>/soulbound/*.json`

文件名由你自己决定，只读取该文件夹，多个文件可以叠加。每个文件设定一种标记：`enchantment`、`items` 和 `nbt` 中必须恰好有一个，没有或超过一个的文件会被记入日志并跳过。被标记的堆叠会在死亡和重生后留在玩家身上，具体受下面各键约束。

```json
{
  "enchantment": "mypack:binding_soul",
  "loseChance": 0.25,
  "rollOnKeepInventory": false,
  "graves": "player",
  "loseFirst": false,
  "keepVanishing": false,
  "tooltip": "Soulbound"
}
```

```json
{ "items": ["minecraft:elytra", "mypack:ruby_blade"], "tooltip": "mypack.tooltip.bound" }
```

```json
{ "nbt": "mypack_soulbound", "loseChance": 0.1 }
```

| 键                    | 必需   | 值                  | 默认值                                       | 作用                                                                                                                                                                                                           |
| --------------------- | ------ | ------------------- | -------------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `enchantment`         | 三选一 | 附魔 ID             |                                              | 任何已注册的附魔：资源包自定义的、原版的或其他模组的。带有该附魔且等级为 1 或以上的堆叠会被标记。未知的 ID 会记录一次日志，并在使用时跳过该文件                                                                |
| `items`               | 三选一 | 物品 ID 列表        |                                              | 无论其标签如何都会标记这些物品。在 1.12.2 上，ID 后面可以写 `:meta` 或 `:*`，与 `tooltips` 相同；现代版本只写裸 ID                                                                                             |
| `nbt`                 | 三选一 | 标签名              |                                              | 堆叠自身的根标签（1.21 及以上版本中即其自定义数据）中该布尔值为 true 时被标记                                                                                                                                  |
| `loseChance`          | 否     | 0 到 1              | `0`                                          | 每次死亡标记消失的几率：对 `enchantment` 而言每次减一级（最后一级会移除附魔），对 `nbt` 而言是那个标志。`items` 的标记无法失去，因此该键在那里会被忽略并记录一行日志。0 表示永不，1 表示必定，中间的值不会取整 |
| `rollOnKeepInventory` | 否     | 布尔值              | `false`                                      | 在保留物品栏的死亡（keepInventory 规则或旁观者）中是否掷这个几率。`true`：掷。`false`：不掷。与 `player_loot` 的名称和默认值相同                                                                               |
| `graves`              | 否     | `player` 或 `grave` | `player`                                     | `player`：物品在死亡开始时就被移出，因此任何墓碑模组或掉落列表都看不到它。`grave`：它随掉落物一起走；取走它的墓碑模组会保留它，否则它在重生时回到玩家身上                                                      |
| `loseFirst`           | 否     | 布尔值              | `false`                                      | `false`：本次死亡时物品返回，并且回到玩家身上时已失去标记。`true`：先掷几率，失去全部标记的物品会像其他物品一样掉落                                                                                            |
| `keepVanishing`       | 否     | 布尔值              | `false`                                      | `false`：带有消失诅咒的物品仍会消失，与原版相同。`true`：标记优先                                                                                                                                              |
| `baubles`             | 否     | 布尔值              | `false`                                      | `true`：装备在 Curios 槽位中的被标记物品同样会被保留，并在重生时若原槽位空闲则回到该槽位。在这一版本中，槽位即 Curios 槽位，1.12.2 称之为 Baubles。需要 Curios，否则此键不起作用                               |
| `tooltip`             | 否     | 语言键或纯文本      | `rdpl.tooltip.soulbound`（显示为“灵魂绑定”） | 显示的那一行。空字符串则不显示。已加载的语言文件中有该语言键时使用语言键，否则使用纯文本，与 `tooltips` 相同                                                                                                   |

符合多个条目的堆叠，只要任何一个符合的条目成立，它就会被标记。只要任何一个符合条目把 `graves` 设为 `player`，它就是 `player`；每个符合的 `enchantment` 或 `nbt` 条目各自掷一次几率；每个不同的非空 `tooltip` 各显示一行。

**死亡时。** 被标记的物品会在死亡开始时移出物品栏，早于任何其他模组或掉落列表读取它。`player` 模式下它不进入掉落物，因此任何墓碑模组都看不到它，并在重生时回到玩家身上。`grave` 模式下它随掉落物一起走：取走它的墓碑模组会保留它，否则它在重生时返回。如果另一个模组取消了这次死亡（例如图腾效果），所有被移出的物品都会放回物品栏。

**keepInventory 与旁观者。** 原版在这类死亡时会保留整个物品栏，因此什么也不会被移出。只有 `rollOnKeepInventory` 为 true 时才掷几率，这与 `player_loot` 遵循的规则相同。

**替换。** `replace` 模式下的 `player_loot` 表永远不会丢弃灵魂绑定物品。

**消失。** 原版会在掉落物产生之前销毁带有消失诅咒的物品，因此带有该诅咒且 `keepVanishing` 为 true 的物品总是采用 `player` 模式。`keepVanishing` 为 false 时，它与原版一样消失。

**未覆盖的范围。** 只读取原版物品栏。Curios 饰品栏和其他模组的栏位中的物品不受影响。

在 `data` 配置类别中把 `soulbound` 设为 `false`，即可关闭该功能：不读取任何文件，不保留任何物品，也不绘制提示。仅在服务端安装、客户端为原版时，标记依然有效。`vanillaClients` 为 `true` 时提示同样关闭，而且提示需要客户端安装该模组。

## 饮食多样性

*合成、战利品与交易*

`<namespace>/diets/*.json`

文件名随意，只读取文件夹，并且只有一个文件生效。如果有多个，使用最先加载的那个，其余的会写入日志并被忽略。

通常一种食物无论吃多少次，饱腹效果都一样。在这里放一个文件后，玩家最近吃过的食物中已有的食物饱腹更少，而多样的饮食饱腹更多。没有这个文件时，什么都不会改变，也不会记录任何内容。

```json
{
  "memory": 8,
  "tooltip": true,
  "repeat": [1.0, 0.5, 0.25],
  "exempt": ["minecraft:rotten_flesh", "minecraft:spider_eye", "#forge:raw_meats"],
  "variety": [ { "distinct": 4, "multiplier": 1.25, "effects": [ { "potion": "minecraft:regeneration", "duration": 200 } ] },
               { "distinct": 7, "multiplier": 1.5, "effects": [ { "potion": "minecraft:resistance" } ], "runs": "mypack:diet/well_fed" } ],
  "keepOnDeath": { "hunger": [4, 20], "saturation": [0, 20] }
}
```

| 键            | 必需 | 值                           | 默认值  | 作用                                                                                                                                                                                                                                                                                |
| ------------- | ---- | ---------------------------- | ------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `memory`      | 否   | int ≥ 1                      | `10`    | 每位玩家记住的餐数，最早的一餐最先被忘掉                                                                                                                                                                                                                                            |
| `repeat`      | 否   | float ≥ 0 的列表             | `[1.0]` | 同一种食物第 1 次、第 2 次、第 3 次出现在记住的餐食中时的倍率，最后一项会一直重复                                                                                                                                                                                                   |
| `variety`     | 否   | 对象列表                     | 无      | 每个对象含有 `distinct`（int ≥ 1）和 `multiplier`（float ≥ 0）：记住的餐食中达到这么多种不同的食物后，恢复量乘以 `multiplier`                                                                                                                                                       |
| `groups`      | 否   | 字符串列表                   | 无      | 物品 ID 或以 `#` 开头的物品标签；匹配的食物按该条目计算，取第一个匹配项                                                                                                                                                                                                             |
| `exempt`      | 否   | 文本列表                     | 无      | 物品 ID 或以 `#` 开头的物品标签；与某一项匹配的食物不受影响：不会被记住，不计入种类，其回复量也不会改变。优先于 `groups`                                                                                                                                                            |
| `effects`     | 否   | 对象列表                     | 无      | 写在 `variety` 对象内：只要该档位是玩家达到的最高档位，每次用餐后给予的药水效果。每项含 `potion`、`duration`（单位为 tick，默认 `1200`）、`amplifier`、`ambient` 和 `showParticles`（默认 `false`）                                                                                 |
| `runs`        | 否   | 函数 ID                      | 无      | 写在 `variety` 对象内：当一餐把玩家从下方提升到该档位时，以该玩家身份运行的函数，每次越过一次                                                                                                                                                                                       |
| `script`      | 否   | 文本                         | 无      | 写在 `variety` 对象内：内联脚本文本，与 `runs` 在同一餐、每次跨越档位时运行一次。同一档位中不可与 `scriptFile` 同用                                                                                                                                                                 |
| `scriptFile`  | 否   | `scripts/<name>.js`          | 无      | 写在 `variety` 对象内：运行方式与 `script` 相同的脚本文件                                                                                                                                                                                                                           |
| `args`        | 否   | 对象                         | 无      | 写在 `variety` 对象内：脚本读取为 `args` 的值。非对象的值会被记录到日志并忽略                                                                                                                                                                                                       |
| `include`     | 否   | `scripts/<name>.js` 或其列表 | 无      | 写在 `variety` 对象内：先于脚本运行的脚本文件，与脚本处于同一作用域                                                                                                                                                                                                                 |
| `keepOnDeath` | 否   | 对象                         | 无      | 死亡后重生时，新玩家继承旧玩家的饥饿值和饱和度，分别限制在 `hunger` 和 `saturation` 的范围内；范围是 0 到 20 之间的 `[最小, 最大]` 数对，默认 `[0, 20]`。没有这个键时仍是原版的重置。只含这个键的文件不算饮食文件：它不设定饮食，也不算作唯一的饮食文件。以第一个设定该键的文件为准 |
| `tooltip`     | 否   | true 或 false                | `false` | `true`：每种食物的提示框会多显示一行：玩家是否吃过它、从未吃过它，或它不计入。客户端也需要装此包。`false`：食物提示框保持原样                                                                                                                                                       |
| `messages`    | 否   | 对象                         | —       | 用餐后动作栏文字：重复倍率低于 1 显示 `repeat`，高于 1 显示 `variety`；文字、语言键或 `""`；默认 `rdpl.diet.*`                                                                                                                                                                      |

出现无效值时，日志中会记录一条带有文件名的错误，并跳过该文件。不存在的药水在给予效果时会被跳过。如果餐食从记忆中移出，玩家跌到该档位以下后又升回，`runs` 会再次运行。`exempt` 中没有匹配任何物品的条目会在日志中记录一条带有文件名和该条目的警告，只跳过这一条，文件的其余部分照常加载。

凡是读取队伍或分数条件的地方，例如卡片的 `when`、闸门或获得红心的奖励，旁边都可以写 `dietAtLeast`（int，至少为 1）：只要玩家记住的餐食中至少有这么多种不同的食物（已应用 `groups`），它就成立。也可以在 `dietAtLeast` 旁边加上 `"dietCount": "lifetime"`，统计玩家吃过的每一种不同食物，而不只是记住的餐食；`"dietCount": "memory"` 是默认值，也就是旧的行为。没有饮食多样性文件时它永远不成立，日志会记录一条错误。

玩家吃完后，食物实际恢复的饥饿值和饱和度（已计入原版自身的上限）会乘以同一个倍率。这个倍率是 `repeat` 中与该食物已在记住的餐食里出现的次数对应的一项（一次也没有时取第 1 项），乘以已达到的最大 `distinct` 所对应的 `variety` 档位，档位在文件中的位置不限。`distinct` 是把列表截到 `memory` 之后，记住的餐食中（包括这一餐）不同食物的种类数。饥饿值的增量按半格四舍五入取整，新的饥饿值保持在 0 到 20 之间。饱和度按同一倍率变化，但不会超过新的饥饿值。在上面的示例中，连续吃的第二个苹果只恢复一半，记住的第四种不同食物则恢复 1.25 倍。

原版、模组和数据包的所有食物都适用，包括在 `overrides` 中定义的食物。能恢复 1 点或以上饥饿值的食物总会被记住，即使玩家已经吃饱、没有恢复任何数值，所以饥饿值已满时吃金苹果也会计入。不恢复饥饿值的食物，只有这一餐提高了饥饿值或饱和度时才计入；药水和牛奶永远不计入。像蛋糕这样不是通过使用物品来吃的不在此列。进食记录按玩家保存，死亡和重启后仍然保留。

除了记住的餐食，每位玩家还有一份终身列表：玩家吃过的每种不同食物，已应用 `groups` 和 `exempt`，且不受 `memory` 裁剪。它在死亡和重启后仍然保留。存档早于该列表的玩家，会在首次读取时用记住的餐食补全一次。只有奖励或 `dietAtLeast` 中写了 `dietCount` 为 `lifetime` 时才读取该列表：即心的奖励或扣除，以及任何 `dietAtLeast`；`repeat` 和 `variety` 始终使用记住的餐食。

## 村民与交易

*合成、战利品与交易*

`<namespace>/villagers/*.json`

文件的路径就是职业的注册名，因此 `mypack/villagers/jeweller.json` 注册的是 `mypack:jeweller`，随后由交易在 `profession` 中引用它。

```json
{
  "jobSite": "mypack:gem_bench",
  "workSound": "minecraft:entity.villager.work_toolsmith"
}
```

| 键          | 必需 | 值       | 默认值 | 作用                                                                                                                                                                                                 |
| ----------- | ---- | -------- | ------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `jobSite`   | 否   | 方块名称 | 无     | 村民认领以担任该职业的方块，就像锻造台让村民成为工具匠那样。不写时，没有任何方块会分配这个职业：与 1.12.2 一样，生成或繁殖出的村民会被随机分配到它，一直保持，而且没有可工作的方块，因此永远不会补货 |
| `workSound` | 否   | 音效名称 | 无     | 它在该方块处工作时播放的声音                                                                                                                                                                         |

职业生涯（career）是 1.12.2 的概念，游戏已不再有：一个职业就是一套交易，所以原先有两个职业生涯的资源包要提供两个村民文件。村民的外观是普通纹理，放在 `assets/<namespace>/textures/entity/villager/profession/<name>.png` 和 `textures/entity/zombie_villager/profession/<name>.png`，与游戏存放自己纹理的位置完全相同。一个交易如果同时写了原版 1.12.2 的职业和它的 `career`，例如 `minecraft:smith` 配 `armor`，就会归入该职业生涯后来变成的职业，这里是 `minecraft:armorer`。1.12.2 文件中的 `texture` 和 `zombieTexture`，即资源包自带的整张皮肤，在资源包于这两个路径上没有内容时会被复制过去，皮肤会绘制在村民自己的外观之上。

### 交易

*村民与交易*

`<namespace>/trades/*.json`

文件名可以自己定，只有文件夹会被读取，多个文件会叠加。

```json
{
  "trades": [
    {
      "profession": "mypack:jeweller",
      "level": 1,
      "maxUses": 12,
      "xp": 2,
      "buy": { "item": "minecraft:emerald", "min": 2, "max": 4 },
      "buySecondary": { "item": "minecraft:paper", "min": 1 },
      "sell": { "item": "mypack:ruby", "min": 1 }
    }
  ]
}
```

| 键             | 必需 | 值       | 默认值 | 作用                                                                         |
| -------------- | ---- | -------- | ------ | ---------------------------------------------------------------------------- |
| `profession`   | 是   | 职业名称 |        | 这是谁的交易。原版 1.12.2 名称连同它的 `career` 也会被读取，见上文           |
| `level`        | 否   | 整数     | `1`    | 它出现在哪个交易等级，1 到 5。更高的等级并入 5 级，即村民所能达到的最高级    |
| `buy`          | 是   | 物品堆   | 无     | 村民收取的物品，按物品堆写法书写（见下文）。没有收购或出售物品的交易会被跳过 |
| `buySecondary` | 否   | 物品堆   | 无     | 村民在 `buy` 之外收取的第二件物品，写法相同                                  |
| `sell`         | 是   | 物品堆   | 无     | 村民给出的物品，按物品堆写法书写（见下文）                                   |
| `maxUses`      | 否   | 整数     | `12`   | 锁定之前可以使用的次数                                                       |
| `xp`           | 否   | 整数     | `2`    | 每次交易村民获得的、用于升级的经验                                           |

文件也可以在添加自己的交易之前移除交易。

```json
{
  "clear": [
    { "profession": "minecraft:farmer", "career": "fisherman", "level": 1 },
    { "profession": "minecraft:librarian", "requires": ["mypack"] },
    { "profession": "minecraft:farmer", "career": "farmer", "sells": "minecraft:bread" },
    { "profession": "minecraft:farmer", "buys": ["minecraft:wheat", "#minecraft:crops"] }
  ]
}
```

| 键                   | 必需 | 值                         | 默认值 | 作用                                                     |
| -------------------- | ---- | -------------------------- | ------ | -------------------------------------------------------- |
| `clear`              | 否   | 列表                       | 无     | 移除交易的条目，可与 `trades` 并用，也可代替它           |
| `clear[].profession` | 是   | 职业名称                   |        | 要移除交易的职业。原版 1.12.2 名称也会被读取             |
| `clear[].career`     | 否   | career 名称                | 全部   | 将 1.12.2 职业限定为一个 career                          |
| `clear[].level`      | 否   | 整数                       | 全部   | 要清空的等级，`1` 到 `5`。其他数字会记录错误并跳过该条目 |
| `clear[].requires`   | 否   | 模组 ID 或包命名空间的列表 | 无     | 除非全部存在，否则跳过该条目                             |
| `clear[].sells`      | 否   | 物品选择器                 | 无     | 只移除结果物品匹配的交易，该职业的其他交易保留           |
| `clear[].buys`       | 否   | 物品选择器                 | 无     | 只移除任一价格栏中有匹配物品的交易，该职业的其他交易保留 |

`sells` 和 `buys` 可以写一个名称或名称列表：`mod:item`、`mod:*`（整个模组）、`#tag` 和 `@tab:Label`。两者同时给出时，交易必须两者都匹配才会被移除。带有 `sells` 或 `buys` 的清空，会在你给出的 `level` 范围内从该职业已有的列表中移除匹配的交易，其余保留。不匹配任何物品的选择器会记录一行日志，写明文件和选择器，该条目不移除任何内容。

清空会在每个模组添加完自己的交易之后、你的包的交易之前，移除原版和其他模组给出的交易。没有 career 的 1.12.2 职业涵盖其 career 变成的所有职业，因此 `minecraft:farmer` 会清空农民、渔夫、牧羊人和制箭师。已经拥有交易的村民会保留它们。只清空 1 级而不添加任何交易，会留下一个无法交易的村民。包的交易现在排在同等级其他模组交易之后。

一个堆叠由 `item` 加上 `min`（`1`）和 `max`（默认为 `min`）构成，所以固定价格只需写 `min`。

交易还可以取决于打开窗口的玩家。不满足条件的玩家看不到该交易，其他玩家不受影响。多个条件必须同时满足，并且每次打开窗口时都会检查。

```json
{
  "trades": [
    {
      "profession": "minecraft:farmer",
      "level": 1,
      "advancement": "mypack:ready",
      "team": "red",
      "objective": "rep",
      "scoreAtLeast": 5,
      "priceScale": { "objective": "rep", "perPoint": -0.1, "min": 0.5, "max": 2.0 },
      "buy": { "item": "minecraft:clay_ball", "min": 10 },
      "sell": { "item": "minecraft:emerald" }
    }
  ]
}
```

| 键                          | 必填 | 值                 | 默认值   | 作用                                                                                                                                                                                               |
| --------------------------- | ---- | ------------------ | -------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `advancement`               | 否   | `namespace:path`   | 无       | 只有获得此进度的玩家能看到该交易                                                                                                                                                                   |
| `notTeam`                   | no   | 文本或列表         | 无       | 对于这些计分板队伍的成员，此交易会被隐藏                                                                                                                                                           |
| `anyTeam`                   | no   | 布尔值             | `false`  | `true`：只有处于某个计分板队伍中的玩家才能看到此交易                                                                                                                                               |
| `team`                      | 否   | 队伍名称           | 无       | 只有此计分板队伍的成员能看到该交易                                                                                                                                                                 |
| `scoreOf`                   | no   | `player` 或 `team` | `player` | `objective` 读取的是谁的行：玩家自己的行，还是玩家所在队伍的行                                                                                                                                     |
| `objective`, `scoreAtLeast` | 否   | 文本，整数         | 无       | 只有在该目标中的分数不低于此值的玩家才能看到该交易。两者都需要，没有分数的玩家不满足条件                                                                                                           |
| `priceScale`                | 否   | 对象               | 无       | 将 `buy` 的数量乘以 `clamp(1 + score * perPoint, min, max)` 并四舍五入，最小为 1，最大为堆叠上限。`objective` 和 `perPoint` 必填，`min` 默认为 `0.0`，`max` 默认为 `10.0`，没有分数的玩家按 0 计算 |

`priceScale` 只改变 `buy`，从不改变 `buySecondary`，缩放后的价格仍会叠加游戏自身的需求和声望调整。游戏通过职业和物品（`buy`、`buySecondary` 和 `sell`）把条件交易与村民的其他交易区分开，所以请为它指定该职业其他交易都没有用过的物品。两个数据包交易使用相同的物品时，后一个会被跳过并写入日志。已经生成交易的村民会保留原有交易。

---

## 流浪商人

*合成、战利品与交易*

`<namespace>/wandering_traders/*.json`

文件名由你自定，只读取该文件夹，多个文件会叠加生效。

流浪商人有两个交易池：普通池与稀有池。文件可以向其中任一池添加交易，也可以像村民交易文件那样，先移除部分交易。

```json
{
  "clear": [
    { "sells": "minecraft:sea_pickle" },
    { "rare": true, "buys": "minecraft:emerald" }
  ],
  "trades": [
    { "sell": { "item": "minecraft:diamond" }, "buy": { "item": "minecraft:emerald", "min": 8, "max": 12 }, "maxUses": 4, "rare": true },
    { "sell": { "item": "minecraft:bread", "min": 2 }, "buy": { "item": "minecraft:wheat", "min": 6 } }
  ]
}
```

| 键                      | 必需 | 值         | 默认值  | 作用                                                            |
| ----------------------- | ---- | ---------- | ------- | --------------------------------------------------------------- |
| `trades`                | 否   | 列表       | 无      | 添加到流浪商人的交易                                            |
| `trades[].sell`         | 是   | 堆叠       |         | 商人给出的物品：`item`、`min`、`max`、`nbt`，写法与村民交易相同 |
| `trades[].buy`          | 是   | 堆叠       |         | 第一个价格物品，写法与 `sell` 相同                              |
| `trades[].buySecondary` | 否   | 堆叠       | 无      | 第二个价格物品，写法与 `sell` 相同                              |
| `trades[].maxUses`      | 否   | 整数       | `12`    | 锁定前可使用的次数                                              |
| `trades[].xp`           | 否   | 整数       | `2`     | 玩家每次交易获得的经验                                          |
| `trades[].rare`         | 否   | 布尔值     | `false` | `true`：交易加入稀有池；`false`：加入普通池                     |
| `trades[].requires`     | 否   | 模组列表   | 无      | 除非所有列出的模组都已加载，否则跳过该交易                      |
| `clear`                 | 否   | 列表       | 无      | 移除交易的条目，可与 `trades` 一起使用，也可代替它              |
| `clear[].rare`          | 否   | 布尔值     | 两者    | `true`：只针对稀有池；`false`：只针对普通池；省略：两者都针对   |
| `clear[].requires`      | 否   | 模组列表   | 无      | 除非所有列出的模组都存在，否则跳过该条目                        |
| `clear[].sells`         | 否   | 物品选择器 | 无      | 只移除结果物品匹配的交易，其余保留                              |
| `clear[].buys`          | 否   | 物品选择器 | 无      | 只移除任一价格槽位中有匹配物品的交易，其余保留                  |

清除会在所有模组添加完自己的交易之后、资源包的交易之前执行，移除原版与其他模组给出的交易。`sells` 与 `buys` 可以是一个名称或名称列表，写法与村民清除相同；匹配不到任何物品的选择器会记录一行日志，该条目不移除任何内容。`advancement`、`team` 等村民条件不适用于流浪商人。游戏无法从空的稀有池中挑选稀有交易，因此若清除会使稀有池变空，而又没有添加稀有交易，稀有交易会保留，并记录一行错误指出相关文件。普通池可以为空。

---

[目录](../../HOWTO.md#简体中文) · [← 上一页](03-blocks-and-items-2.md) · [下一页 →](05-creatures-and-hazards.md)
