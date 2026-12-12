[目录](../../HOWTO.md#简体中文) · [← 上一页](03-blocks-and-items-2.md) · [下一页 →](05-creatures-and-hazards-1.md)

# 合成、战利品与交易

## 禁用的方块与物品

*合成、战利品与交易*

`<namespace>/disabled/*.json`

文件名由你自己选择，只读取文件夹，多个文件会叠加。

让方块和物品退出游戏，但不注销它们，所以世界保留其 id，删除该文件就能让一切恢复。原版、模组和资源包的内容一视同仁，资源包自己的方块和物品也包括在内，被禁用的方块会禁用它的物品，被禁用的物品也会禁用它的方块。

```json
{
  "requires": ["thermalfoundation"],
  "names": ["thermalfoundation:ore", "thermalfoundation:material:128", "mekanism:salt*"],
  "namespaces": ["bigreactors"],
  "oreDict": ["oreTin"],
  "fluids": ["lava"],
  "dimensions": ["the_nether"],
  "hideOnly": false,
  "untag": ["minecraft:stick"]
}
```

| 键               | 必需 | 值                   | 默认值  | 作用                                                                                                                                                                                                                                                                                                                                                                                                        |
| ---------------- | ---- | -------------------- | ------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `names`          | 否   | 方块和物品名称的列表 | 无      | 被禁用的内容。元数据作为第三部分，`"thermalfoundation:material:128"`，禁用的是那一个物品，`:*` 则是所有元数据。以 `*` 结尾的名称匹配所有以其余部分开头的名称。`"@tab:buildingBlocks"` 匹配该创造模式标签页中的每个物品，写法为在 `@tab:` 之后加上标签页的标签文字（区分大小写）；未知标签会输出一条列出已知标签的错误，且不匹配任何内容                                                                     |
| `namespaces`     | 否   | 模组 id 列表         | 无      | 该模组的每个方块和物品                                                                                                                                                                                                                                                                                                                                                                                      |
| `oreDict`        | 否   | 矿物词典名称列表     | 无      | 注册在该名称下的每个物品，并且该名称会被清空                                                                                                                                                                                                                                                                                                                                                                |
| `hideOnly`       | 否   | `true` 或 `false`    | `false` | 设为 `true` 时，该文件列出的内容只在 JEI 和 HEI 中隐藏，这些方块和物品仍可合成、放置和使用                                                                                                                                                                                                                                                                                                                  |
| `untag`          | 否   | 方块和物品名称的列表 | 无      | 一次性把列出的物品从所有矿物词典名称中移除。与被禁用的不同，它们仍留在游戏中。名称的写法与 `names` 相同                                                                                                                                                                                                                                                                                                     |
| `hideCategories` | 否   | JEI 类别 id 列表     | 无      | 要隐藏的 JEI 配方类别，按 JEI 为该类别指定的 id，例如熔炉配方的 `minecraft.smelting`。列出的每个类别都会连同其配方一起从 JEI 和 HEI 中消失。无论 `hideOnly` 如何设置，都会从每个文件中读取，且不改变游戏本身。没有任何已加载插件注册的 id 会记录为错误，该类别仍照常显示。没有 JEI 或 HEI 时它不起作用。不通过禁用文件而只隐藏类别的资源包，会在[查看器文件](10-other-mods.md#配方查看器文件)中完成这一设置 |
| `fluids`         | 否   | 流体名称列表         | 无      | 持有这些流体之一的每个物品，如装满的桶、储罐物品或罐子，都会像列出的物品一样被禁用，因此无法使用、放置或拾取，流体也无法从中倒出。名称为 1.12.2 的流体名称，例如 `lava`；未注册的流体会在日志中记为错误                                                                                                                                                                                                     |
| `dimensions`     | 否   | 维度列表             | 无      | 将该文件的禁用范围（使用、放置、拾取和清扫）限定在这些维度内，可以用 ID（如 `-1`）或名称（如 `the_nether`）指定。配方、战利品和交易在所有地方都保持禁用。没有该项的文件在所有地方都生效                                                                                                                                                                                                                     |
| `requires`       | 否   | 模组 id 列表         | 无      | 除非每一个都已加载，否则跳过该文件。`config:` 和 `file:` 条目的作用与其他任何地方相同                                                                                                                                                                                                                                                                                                                       |

被禁用的方块或物品：

- 从每个创造模式标签页和搜索标签页中消失，并在 JEI 和 HEI 中被隐藏
- 没有制作或使用它的配方：以它为产物的每个合成配方都会被移除，每个含有只有它才能填入的槽位的合成配方也会被移除，每个熔炼它或熔炼出它的熔炉配方同样如此。若槽位还接受其他物品，则保留该配方；矿物词典槽位则会随该物品从矿物词典名称中移除而失去它
- 被从每个矿物词典名称中移除
- 从每一次战利品掷取中剔除，包括箱子、生物和钓鱼，也包括方块掉落物和村民交易，掉落的该物品堆叠会消失
- 无法被放置、使用、挥动或拾取，玩家尝试时手中的堆叠会被删除
- 无论该物品的堆叠出现在哪里都会被删除：登录时以及此后每秒从玩家的物品栏和末影箱中删除；玩家打开任何容器时从该容器中删除；箱子和其他物品栏在其区块加载时删除；整合包末影存储在登录时、被打开时或被自动化设备访问时删除。清扫还涵盖生物和实体所持有的物品，在它们加入世界或其区块加载时检查：物品展示框、盔甲架和生物装备、矿车箱子、马和村民的物品栏，以及整合包实体存储；后者也会拒绝接收来自自动化的被禁用堆叠
- 从被放置的世界中移除：随其区块加载，它的每个方块都会变为空气，其方块实体也一并消失，并在该区块及其相邻区块生成完毕后再次清扫，因此世界生成时装饰进去的方块也会被清扫
- 不会被流体反应或硬度 `becomes` 替换放置：会放置被禁用方块的反应或替换不放置任何东西，日志会在启动时注明此事

若要把已放置的方块替换成别的东西而不是移除，请在世界模板中给它们一行 `blockReplacements`，例如 `thermalfoundation:ore=minecraft:stone`，参见[替换](09-control-2.md#替换)。替换过程所交换的方块由它负责处理。其他模组保留在自己机器内部的配方属于该模组，不会被涉及。这些文件在启动时只读取一次，配置中的 `content.disabled` 会关闭该文件夹，这需要重启。

若要清空某个矿物词典名称而让它的物品仍然留在游戏中，请改在[矿物词典](03-blocks-and-items-2.md#矿物词典)文件中使用 `"-name": ["*"]`。

## 物品锁

*合成、战利品与交易*

`<namespace>/item_locks/*.json`

文件名由你自己选择，只读取文件夹，多个文件会叠加。在玩家获得进度之前，从该玩家的创造模式标签页、创造模式搜索和 JEI 中隐藏物品。

```json
{
  "advancement": "mypack:deep_miner",
  "team": "miners",
  "data": { "name": "quest.stage", "atLeast": 2 },
  "worn": "mypack:miner_helmet",
  "gate": "mypack:deep_mine",
  "requires": ["thermalfoundation"],
  "names": ["minecraft:diamond_pickaxe", "thermalfoundation:material:128", "mekanism:salt*"],
  "namespaces": ["tconstruct"],
  "oreDict": ["oreTin"],
  "fluids": ["lava"],
  "recipes": true,
  "tooltip": "Reserved for the miners team"
}
```

| 键                                                                                                      | 必需 | 值                | 默认值  | 作用                                                                                                                                                                                                                                     |
| ------------------------------------------------------------------------------------------------------- | ---- | ----------------- | ------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `advancement`                                                                                           | 否   | `namespace:path`  | 无      | 玩家必须获得的进度，之后这些物品才会对其显示。既没有它也没有下列任一条件键的文件会对所有人保持锁定，指定了未被任何整合包定义的进度的文件也一样；服务器启动时日志会注明此事                                                               |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf`, `dietAtLeast`, `dietCount` | 否   | 同配方锁          | 无      | 玩家需要具备的身份条件，检查方式与配方锁相同。设置了 `advancement` 时，玩家两者都需要具备                                                                                                                                                |
| `data`                                                                                                  | 否   | 对象或对象列表    | 无      | 玩家必须满足的同步数据检查，写法与生成条件的 `data` 相同。每项检查都必须成立                                                                                                                                                             |
| `worn`                                                                                                  | 否   | 物品名称          | 无      | 玩家必须穿在盔甲槽位中的物品；若安装了 Baubles，则为饰品槽位中的物品                                                                                                                                                                     |
| `gate`                                                                                                  | 否   | 门 ID             | 无      | 玩家必须已解锁的 [门](06-the-world-2.md#闸门)。没有任何定义的门永远不会打开                                                                                                                                                              |
| `names`                                                                                                 | 否   | 物品名称列表      | 无      | 被锁定的内容。元数据作为第三部分，`"thermalfoundation:material:128"`，锁定的是那一个物品，`:*` 则是所有元数据。以 `*` 结尾的名称匹配所有以其余部分开头的名称。`"@tab:buildingBlocks"` 匹配该创造模式标签页中的每个物品，与禁用文件相同   |
| `namespaces`                                                                                            | 否   | 模组 id 列表      | 无      | 该模组的每个物品                                                                                                                                                                                                                         |
| `oreDict`                                                                                               | 否   | 矿物词典名称列表  | 无      | 注册在该名称下的每个物品                                                                                                                                                                                                                 |
| `fluids`                                                                                                | 否   | 流体名称列表      | 无      | 持有这些流体之一的每个物品，如装满的桶或储罐物品。名称为 1.12.2 的流体名称，例如 `lava`                                                                                                                                                  |
| `recipes`                                                                                               | 否   | `true` 或 `false` | `false` | `true` 同时禁止合成：以这些物品为结果的合成配方，在锁对该玩家关闭时结果格会显示为空，与[配方锁](#配方锁)的做法相同。已满足该锁的玩家照常合成                                                                                             |
| `tooltip`                                                                                               | 否   | 文本              | 无      | 当玩家的 `team`、`notTeam`、`anyTeam` 或分数条件未满足时，添加到被锁定物品提示框中的一行。客户端始终能看到队伍，分数则只有在计分板已发送该目标时才能看到，因此等待 `tag`、`dietAtLeast`、`data`、`worn`、`gate` 或进度的锁不会显示任何行 |
| `requires`                                                                                              | 否   | 模组 id 列表      | 无      | 除非每一个都已加载，否则跳过该文件。`config:` 和 `file:` 条目的作用与其他任何地方相同                                                                                                                                                    |

被锁定的物品会一直在该玩家的创造模式标签页、创造模式搜索和 JEI 中隐藏，直到该玩家获得进度并满足该文件设置的全部条件。只有条件而没有进度的文件，会在条件成立时立即打开。锁按玩家分别生效，服务器会告诉每个客户端哪些锁对该玩家已经打开。已打开的 JEI 列表会在下一次切换界面时更新。锁只改变列表所显示的内容：使用上的限制由[配方锁](#配方锁)和 `anvils` 负责，而[禁用的方块与物品](#禁用的方块与物品)会让物品对所有人退出游戏。多个文件会叠加，同时匹配两个文件的物品需要两个进度都具备。未选中任何物品的文件会被跳过，日志会注明。配置中的 `content.itemLocks` 会关闭该文件夹。提示框会显示物品可见的位置，例如玩家的物品栏；被关闭的物品仍会在创造模式标签页、搜索和 JEI 中保持隐藏。

## 物品重量

*搬运与移动*

`<namespace>/weights/*.json`

文件名由你自己选择，只读取文件夹，多个文件会叠加。为物品赋予携带重量和负重上限，玩家的负重超过上限后，移动速度会按阶段下降。没有载入任何重量时该功能关闭，配置中的 `content.weights` 设为 `false` 时也会将其关闭。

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
    { "worn": ["mypack:strap_belt", "mypack:pack_frame:*", "#itemBelt"], "add": 25 },
    { "team": "porters", "data": { "name": "quest.stage", "atLeast": 2 }, "add": 10 }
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
  "hud": { "show": "tiers", "inventory": true, "anchor": "hotbar", "x": 0, "y": 0, "actionBar": false },
  "items": [
    { "names": ["minecraft:iron_ingot", "minecraft:gold_ingot"], "weight": 0.9 },
    { "names": ["minecraft:cobblestone", "minecraft:stone:*"], "weight": 1.5 },
    { "oreDict": ["blockIron"], "weight": 8 },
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
| `wornFactor`      | 否   | 0 或更大的数字             | `1.0`   | 盔甲与 Baubles 槽位计入的比例                                                                        |
| `creative`        | 否   | 布尔值                     | `false` | `true`：创造模式玩家承受负重。`false`：不承受。旁观者永远不受影响                                    |
| `tooltip`         | 否   | 布尔值                     | `true`  | `true`：物品提示框显示重量，见下文。`false`：不显示                                                  |
| `hud`             | 否   | 对象                       | 见下文  | 重量条与库存行，见下文                                                                               |
| `items`           | 否   | 物品条目列表               | 无      | 每个物品或分组的重量，见下文                                                                         |

`items` 是一个条目列表。每个条目都要有 `weight`（0 或更大的数字，必需；没有它的条目会被跳过，并在日志中留下一行记录），以及至少一种选取物品的方式：`names`（与其他地方相同的形式：`namespace:name`、`namespace:name:meta`、表示所有元数据的 `namespace:name:*`，以及结尾的 `*` 表示所有以其前面部分开头的名称；方块的名称按其物品计重）、`namespaces`（该模组的每个物品）或 `oreDict`（注册在该名称下的每个物品）。当多条规则匹配同一个物品时，最具体的规则生效，顺序如下：物品、方块或覆盖文件自身的 `weight` 键；带元数据的 `names` 条目；`names` 条目；`oreDict`；`namespaces` 或结尾 `*` 的前缀；最后是 `default`。

`bonuses` 是一个条目列表，每个条目在条件成立时为上限加上 `add`。`add` 是必需的数字，可以为负。`advancement`（`namespace:path`）在玩家获得该进度后成立；`worn`（物品名称列表）在其中任一物品穿戴于盔甲、副手或 Baubles 槽位时成立，写法与 `items` 下的 `names` 相同：`namespace:name:meta`、`namespace:name:*`、结尾的 `*`，以及表示矿物词典名称的 `#oreName`。同时设置了 `advancement` 和 `worn` 的条目，只要其中一项成立即计入。`data`（同步数据检查，写法与生成条件的 `data` 相同）以及身份条件键 `team`、`notTeam`、`anyTeam`、`tag`、`objective`、`scoreAtLeast`、`scoreOf`、`dietAtLeast` 和 `dietCount`（与配方锁相同）也必须成立，只设置这些键的条目在它们成立时计入。没有以上任何条件的条目会被跳过，日志会注明。整合包未定义的 `advancement` 会在服务器启动时以及每次 refield 后记入日志，该加成永远不会生效。

`tiers` 是按 `above` 排序的阶段列表，`above` 是 `limit` 的倍数（`0.75` 即 75%）。生效的是达到的最高阶段，阶段之间不叠加。每个阶段包括：`above`（大于 0 的数字，必需）、`speed`（-1 到 0，默认 `0`，移动速度的变化，`-0.25` 即慢 25%）、`sprint`（布尔值，默认 `true`，`false` 时禁止疾跑）、`jump`（布尔值，默认 `true`，`false` 时禁止跳跃）、`exhaustion`（0 或更大的数字，默认 `0`，每秒额外增加的饥饿消耗）、`effects`（与食物效果相同的对象列表，玩家处于该阶段期间持续生效，每 2 秒刷新一次，粒子隐藏）、`color`（十六进制颜色，例如 `FF8800`，默认 `FFFFFF`，玩家处于该阶段时重量条的颜色）、`message`（文本或语言键，玩家进入该阶段时显示在动作栏上）。

玩家所见：`tooltip` 为 `true` 时，物品的提示框末尾会有一行灰色文字，显示其重量；若一叠多于一个，还会加上整叠的重量。携带的容器还会增加一行，显示其内容物的重量。`hud` 接受 `show`（`never`、`tiers` 或 `always`，默认 `tiers`，即只有达到第一阶段后才显示重量条）和 `inventory`（布尔值，默认 `true`，在物品栏界面下方显示一行总重和上限）。`anchor` 决定重量条的位置：`hotbar`（默认，位于快捷栏右侧）、`top_left`、`top`、`top_right`、`left`、`center`、`right`、`bottom_left`、`bottom` 或 `bottom_right`。`x` 和 `y`（整数，默认 `0`）随后以 GUI 像素移动它，`x` 向右、`y` 向下；不做任何限制，因此被移出屏幕的重量条将看不到。重量条在 `limit` 乘以 `hardLimit` 时满格（没有 `hardLimit` 时则以 `limit` 为满格），颜色取当前阶段的 `color`。配置项 `vanillaClients` 为 `true` 时，以上内容都不会绘制。`actionBar`（布尔值，默认 `false`）是 `hud` 中唯一原版客户端能看到的键：设为 `true` 后，每当玩家的阶段改变，服务器就会在动作栏上显示一行，例如 Steve carries 62.500 of 50.000, tier 2, speed 0.0750，这正是 `/rdplserver weight` 打印的那一行。

`hardLimit` 会拒绝让玩家超过 `limit` 乘以 `hardLimit` 的物品。在 `pickup` 或 `both` 模式下，玩家只能拾取掉落物品堆中放得下的部分，其余留在地上，并且动作栏会提示太重了。在 `take` 或 `both` 模式下，会使玩家超过上限的点击会被拒绝，什么都不会移动：从箱子或其他容器中取出、合成或熔炼的产物，或者打开的随身容器（按 `containerFactor` 比例计算，因此在 `1` 时永远不会发生）。左键或 Shift 点击按整个堆叠计重，右键点击按其一半（向上取整）计重，动作栏会提示太重了。未检查的情况：合成产物上的 Shift 点击只计算第一次合成的重量，以及其他模组覆盖了 `canTakeStack` 却没有调用原方法的槽位，例如许多模组存储方块所用的 Forge `SlotItemHandler`，或 Baubles 槽位。`stackBudget` 会将每个有重量的物品的堆叠上限设为 `stackBudget` 除以其重量的结果（向下取整），但不会低于 `stackBudgetMin`，也不会高于物品自身的堆叠上限。拥有多个元数据重量的物品采用最重的那个；可损耗的物品、本来就只能堆叠为 1 的物品以及重量为 0 的物品保留其原有堆叠上限。之后 `/give` 等命令会拒绝超过新堆叠上限的数量。

计入负重的有：主物品栏和快捷栏、副手、光标上的物品堆、盔甲与 Baubles 槽位（乘以 `wornFactor`）、用 RDPL 搬运功能携带的方块，以及 `countContents` 允许的随身容器。打开的箱子、末影箱和地面上的物品不计入。`countContents` 可取 `none`（只计容器物品本身）、`rdpl`（RDPL 袋与容器物品）或 `all`（还包括其他带有物品的随身物品，例如潜影盒或其他模组的背包，通过物品处理器或带有 `Items` 列表的 `BlockEntityTag` 计入，最多嵌套 3 层）。`containerFactor` 决定容器内容物计入的比例。

数值以千分之一为单位保存。总量会在拾取、丢弃、合成、熔炼、使用、放置、打开和关闭容器、登录、重生、切换维度和获得进度时更新，并且每半秒也会检查一次。无效的数值会记录一条指明文件的错误并被忽略。管理员可以用 `/rdplserver weight [player]` 查看玩家的总重量。速度是属性修饰符，不需要客户端模组，因此重量在原版客户端上也能运作。

## 熔炉配方与燃料

*合成、战利品与交易*

`<namespace>/furnace/*.json`

文件名由你自己选择，只读取文件夹，多个文件会叠加。

添加和移除熔炼配方。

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

文件可以包含 `requires`，即必须存在的模组 ID、整合包命名空间或 `config:` 选项的列表；否则该文件会被跳过。

`add` 下的条目：

| 键           | 必需 | 值       | 默认值 | 作用                                                                          |
| ------------ | ---- | -------- | ------ | ----------------------------------------------------------------------------- |
| `input`      | 是   | 物品名称 | 无     | 放入的物品。以 `#` 开头的名称是矿物词典名称，会为其下的每个物品各添加一条配方 |
| `output`     | 是   | 物品名称 | 无     | 产出什么                                                                      |
| `count`      | 否   | 整数     | `1`    | 产出多少个                                                                    |
| `experience` | 否   | 数字     | `0.0`  | 每次熔炼的经验。铁矿石给 0.7                                                  |

如果某个添加项的输入已经能被熔炼，则会被忽略，日志会指出该输入现在熔炼成什么；要替换它，请在同一个文件中移除那个配方。

`remove` 下的条目可以是一个裸物品名称，表示移除所有产出它的配方；也可以是一个对象，指明 `input`、`result` 或两者，以缩小范围。以 `#` 开头的 `input` 是矿物词典名称，会移除其下每个物品的配方。两者都没有指明的移除项会被跳过，日志会注明。

`<namespace>/fuels/*.json`

文件名由你自己选择，只读取文件夹，多个文件会叠加。

```json
{
  "fuels": [
    { "item": "mypack:ruby_coal", "burnTime": 2400 },
    { "oreDict": "gemRuby", "burnTime": 800 }
  ]
}
```

| 键         | 必需   | 值             | 默认值 | 作用                   |
| ---------- | ------ | -------------- | ------ | ---------------------- |
| `item`     | 二选一 | 物品名称       | 无     | 会燃烧的物品           |
| `oreDict`  | 二选一 | 矿物词典名称   | 无     | 该名称下的一切都会燃烧 |
| `burnTime` | 是     | 整数，单位为刻 | `0`    | 煤是 1600，木板是 300  |

## 配方移除

*合成、战利品与交易*

`<namespace>/recipe_removals/*.json`

文件名可以自己定，只有文件夹会被读取，多个文件会叠加。删除合成配方。配方只要被任一选择条件匹配就会被删除；若 `match` 设为 `all`，则只有文件列出的每个键都匹配时才会删除。

```json
{
  "names": ["minecraft:bow", "thermalfoundation:*"],
  "namespaces": ["tconstruct"],
  "outputs": ["minecraft:diamond_sword", "#ingotCopper"],
  "inputs": ["minecraft:string", "#plankWood"],
  "regex": ["^minecraft:.*_slab$"],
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

`inputs` 中的物品名称也可以写成 `@tab:` 加创造模式标签页的标签，代表该标签页中的每个物品（`outputs` 不接受此写法）。下例会移除所有使用建筑方块物品的配方：

```json
{
  "inputs": ["@tab:buildingBlocks"]
}
```

| 键                | 必需 | 值             | 默认值  | 作用                                                                                                                                                                       |
| ----------------- | ---- | -------------- | ------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`        | 否   | 字符串列表     | 无      | 必须存在的模组 ID、整合包命名空间或 `config:` 选项，与任何定义中的写法相同                                                                                                 |
| `includeScripted` | 否   | 布尔值         | `false` | `true`：本文件也会移除下方列出的保留配方；`false`：这些配方保持不变                                                                                                        |
| `names`           | 否   | 列表           | 无      | 要删除的配方名称。结尾的 `*` 匹配所有以该文本开头的名称                                                                                                                    |
| `namespaces`      | 否   | 列表           | 无      | 这些命名空间的所有配方                                                                                                                                                     |
| `outputs`         | 否   | 物品名称列表   | 无      | 合成其中任一物品的所有配方。以 `#` 开头的名称为矿物词典名，匹配产物属于该词典的所有配方                                                                                    |
| `inputs`          | 否   | 物品名称列表   | 无      | 含有能匹配其中任一物品的原料的所有配方。以 `#` 开头的名称为矿物词典名                                                                                                      |
| `regex`           | 否   | 文本列表       | 无      | Java 正则表达式，匹配配方名称的任意部分（是查找匹配，不是整体匹配；用 `^` 和 `$` 锚定），例如 `minecraft:oak_.*`                                                           |
| `types`           | 否   | 列表           | 无      | 1.12.2 没有配方类型，此键不可用。日志会对每个文件说明一次，该键被忽略。将 `match` 设为 `all` 时，列出 `types` 的文件不选中任何配方，日志也会说明                           |
| `paths`           | 否   | 列表           | 无      | 1.12.2 不可用，它从配方对象读取原料。日志会对每个文件说明一次，该键被忽略                                                                                                  |
| `groups`          | 否   | 文本列表       | 无      | 配方的 `group` 字符串为其中之一的所有配方                                                                                                                                  |
| `match`           | 否   | `any` 或 `all` | `any`   | `any`：任一列出的键匹配时，配方即被选中。`all`：只有每个列出的键都匹配时才选中；同一键内任一值匹配即可。其他值会记录一行日志，且不选中任何配方。每个文件各自保留其 `match` |

在本模组之后由其他模组注册的配方，以及 CraftTweaker、KubeJS 和 GroovyScript 的配方，都会在移除和配方阻断中被保留。将 `includeScripted` 设为 `true` 的文件也会移除这些配方；配方阻断仍会保留它们。选择条件无法读取的配方，例如另一模组在被读取时抛出异常的配方，会被跳过并记录一行日志，且不会被选中。

## 配方替换

*合成、战利品与交易*

`<namespace>/recipe_swaps/*.json`

文件名可以自己定，只有文件夹会被读取，多个文件会叠加。把一种物品替换成另一种，作用于合成配方和烧炼配方，无需逐个修改配方。

```json
{
  "requires": ["thermalfoundation"],
  "swaps": [
    {
      "from": { "names": ["minecraft:cobblestone", "thermalfoundation:material:128"], "oreDict": ["ingotTin"] },
      "to": "minecraft:iron_ingot"
    },
    {
      "from": { "names": ["minecraft:string"] },
      "to": "thermalfoundation:material:801",
      "output": true,
      "recipes": { "names": ["minecraft:bow", "thermalfoundation:*"], "namespaces": ["tconstruct"], "regex": ["^minecraft:.*_bow$"], "inputs": ["#plankWood"] }
    }
  ]
}
```

只设置 remainder 而不设置 swaps 的文件：

```json
{
  "recipes": { "names": ["minecraft:mushroom_stew"] },
  "remainder": [
    { "ingredient": "minecraft:potion", "returns": "minecraft:glass_bottle", "slot": 2 }
  ]
}
```

| 键          | 必需                                                                                   | 值           | 默认值 | 作用                                                                                                                                                                                                                                                                                                                                                                                     |
| ----------- | -------------------------------------------------------------------------------------- | ------------ | ------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`  | 否                                                                                     | 模组 id 列表 | 无     | 仅当这些模组全部加载时才读取该文件                                                                                                                                                                                                                                                                                                                                                       |
| `swaps`     | 是，除非文件含有 `remainder`、`transfer`、`template`、`edit`、`script` 或 `scriptFile` | 列表         | 无     | 替换项，按顺序应用                                                                                                                                                                                                                                                                                                                                                                       |
| `transfer`  | 否                                                                                     | 对象         | 无     | 同时设置 `transfer` 与 `recipes` 对象、且不设置 `swaps` 的文件，使所选合成配方把数据从合成格保留到结果上，见下文的转移                                                                                                                                                                                                                                                                   |
| `remainder` | 否                                                                                     | 列表         | 无     | 同时设置 `recipes` 对象且不设置 `swaps` 的文件，用于指定所选合成配方在合成格中留下的物品：每个条目有 `ingredient`（物品名称或以 `#` 开头的矿物词典名）和 `returns` 物品，还可以有可选的 `slot`（从 0 开始的合成格序号，与合成规则中的写法相同；省略时每个格子都算）。每个被消耗的 `ingredient` 都会留下 `returns`，代替它原先留下的物品。`recipes` 接受[配方移除](#配方移除)中的选择条件 |

`swaps` 下的条目：

| 键         | 必需 | 值       | 默认值   | 作用                                                                                                                                                                                  |
| ---------- | ---- | -------- | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `from`     | 是   | 对象     | 无       | 被替换的内容：`names`（可在第三段写元数据值，`:*` 匹配所有元数据，结尾的 `*` 匹配所有以该文本开头的名称）、`namespaces` 和 `oreDict`，其键与[禁用的方块与物品](#禁用的方块与物品)相同 |
| `to`       | 是   | 物品名称 | 无       | 替换后的物品，可以带元数据值，例如 `thermalfoundation:material:128`。通配符或未知物品会跳过该条目，日志会说明                                                                         |
| `output`   | 否   | 布尔值   | `false`  | `true`：当 `from` 是配方的产物时，也将其替换，数量保持不变。`false`：产物保持不变                                                                                                     |
| `recipes`  | 否   | 对象     | 所有配方 | 将替换限制在其选择条件所选的合成配方内，所用的键与 `match` 都与[配方移除](#配方移除)相同。带有 `recipes` 的条目不影响熔炉配方，因为它们没有名称。                                     |
| `types`    | 否   | 列表     | 无       | 1.12.2 不读取，因为它没有配方类型。该条目对合成配方和熔炉配方仍然有效，日志会记录 `A swap in <file> has types, which 1.12.2 does not read, ignoring it`                               |
| `except`   | 否   | 对象     | 无       | 排除所选的配方：可用 `recipes` 的各个键，另有 `outputs`，即配方产物的物品名或 `#` 名称                                                                                                |
| `to` + NBT | 否   | 字符串   | 无       | `to` 的名称后可带 NBT，如 `mod:sword{Tier:2}`。替换后的格子只接受带有该 NBT 的物品，替换后的产物也带有它。1.12.2 上不改动熔炉的输入。在 1.21.1 和 26.x 上，每个组件必须完全一致       |
| `paths`    | 否   | 列表     | 无       | 1.12.2 不读取。该条目对合成配方和熔炉配方仍然有效，日志会记录 `A swap in <file> has paths, which 1.12.2 does not read, ignoring it`                                                   |

只接受 `from` 物品的槽位会变为 `to`。同时接受其他物品的槽位会保留这些物品并同时接受 `to`，但会失去矿物词典关联，因此之后加入该名称的物品不会在此处被取用。在创造模式物品栏中隐藏的物品也会从此类槽位中移除。

在 1.12.2 上，以 `#` 开头的 `to` 是矿物词典名称，替换后的格子接受该名称下的任何物品。熔炉的输入不变，此时 `output` 会记入日志并忽略。1.12.2 只作用于合成配方和熔炉配方，它没有配方类型，因此不会改写其他任何配方。

如果 `to` 也被自身的 `from` 匹配，它会保留：`from` 中的其他物品会被替换，只含 `to` 的槽位保持不变。当 `to` 已经能被烧炼成其他东西时，烧炼输入不会被替换，日志会指出该配方。

替换会在加载完成后执行，此时配方移除和配方屏蔽已经选定了各自的配方，因此它们仍按替换前的产物判断配方。[禁用的方块与物品](#禁用的方块与物品)和[配方锁](#配方锁)看到的是替换后的配方。

原版与 Forge 的有形状和无形状合成配方，以及熔炉配方会被改写。其他模组自定义类型中引用了被替换物品的配方保持不变，日志会对该类型记录一次并附上示例配方。日志会汇总为：`Replaced N ingredient(s) and N result(s) in N crafting and N furnace recipe(s)`，若有剩余则还会出现 `Left N recipe(s) of N type(s) alone`。

转移：一个让结果保留某个原料的数据，并从另一个原料取得部分内容的文件：

```json
{
  "recipes": { "names": ["mypack:enchant_armor"] },
  "transfer": { "from": "armor", "take": ["enchantments"], "source": "book" }
}
```

| 键       | 必需 | 值                                            | 默认值 | 作用                                                                                                                                                                                                            |
| -------- | ---- | --------------------------------------------- | ------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `from`   | 是   | `armor`、`tool`、`weapon`、物品或 `#矿物词典` | 无     | 结果完整保留其数据（包括耐久损耗）的原料。`armor`、`tool` 和 `weapon` 按物品种类匹配；物品名称或以 `#` 开头的矿物词典名按该名称匹配                                                                             |
| `source` | 是   | `book`、物品或 `#矿物词典`                    | 无     | `take` 中各部分取自的原料。`book` 为附魔书，其存储的附魔计为它的附魔                                                                                                                                            |
| `take`   | 是   | 列表                                          | 无     | 从 `source` 取得的部分：`enchantments` 合并到结果上，等级较高者胜出；结果无法接受或与其已有附魔冲突的附魔会被跳过，与铁砧相同；`name` 设置自定义名称；`damage` 设置损耗值；`nbt` 合并标签中的其余部分，不含附魔 |

合成格中第一个匹配的原料用于每一项，且两者必须位于不同的槽位。配方会被包装，因此结果槽的预览、普通点击和 shift 点击给出的结果相同，原版客户端也会从槽位更新中看到它。日志会汇总为：`Gave N crafting recipe(s) a transfer`。

配方改写：`recipe_swaps` 中的文件若含有 `template`、`edit`、`script` 之一或其中几项，且不需要 `swaps`，则按配方 JSON 改写配方。它覆盖 `recipes` 限制和 `types` 列表所指定的配方；两者都给出时，配方必须同时符合二者。在 1.12.2 上，改写只作用于来自配方文件的合成配方：原版配方、模组 `assets/<mod>/recipes` 文件夹中的配方，以及整合包自己的 `recipes` 文件夹中的配方。配方 JSON 采用 1.12.2 的写法，因此结果写作 `result.item`、`result.data` 和 `result.count`，矿物词典槽位写作 `{ "type": "forge:ore_dict", "ore": "ingotIron" }`。带子类型的物品（如染料）要求模板写出的每个物品都带有 `data`，例如 `"data": 0`；缺少它，改写后的形式无法解析，配方将保持不变。

编辑：一个文件，使每个木板配方的结果数量翻倍，并设置其 group。

```json
{
  "types": ["minecraft:crafting_shaped", "minecraft:crafting_shapeless"],
  "recipes": { "namespaces": ["minecraft"], "regex": ["_planks$"] },
  "edit": [
    { "op": "multiply", "path": "result.count", "by": 2 },
    { "op": "set", "path": "group", "value": "boards" }
  ]
}
```

模板：一个文件，把每个指定的配方替换为一个保留结果数量的无序合成配方。

```json
{
  "recipes": { "names": ["mypack:iron_rod"] },
  "template": {
    "type": "minecraft:crafting_shapeless",
    "ingredients": [{ "item": "{result.item}" }],
    "result": { "item": "mypack:rod_bundle", "count": "{result.count}" }
  }
}
```

脚本：一个文件，使每个指定的木棍配方产出 8 个。

```json
{
  "recipes": { "names": ["minecraft:stick"] },
  "script": "(function (text) { var recipe = JSON.parse(text); recipe.result.count = 8; return recipe; })"
}
```

| 键           | 必需                | 值       | 默认值 | 作用                                                                                                                                                                                                                                                                                                                                                                                                                |
| ------------ | ------------------- | -------- | ------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`   | 否                  | 模组列表 | 无     | 只有列出的每个模组都已加载时才读取该文件                                                                                                                                                                                                                                                                                                                                                                            |
| `recipes`    | 与 `types` 二选一   | 对象     | 无     | 选择哪些配方，键与 `match` 和[配方移除](#配方移除)相同：`names`（结尾的 `*` 匹配所有以该文本开头的名称）、`namespaces`、`regex`（一组针对整个配方 id（例如 `minecraft:iron_ingot`）测试的表达式，id 中任一位置匹配即算数），另有 `outputs`、`inputs`、`groups` 和 `types`。在 1.12.2 上，`inputs`、`outputs` 和 `groups` 读取已注册的配方，`recipes` 内的 `types` 会被忽略。不合法的 `regex` 会记录日志，文件被跳过 |
| `types`      | 与 `recipes` 二选一 | 列表     | 无     | 配方的 JSON `type` 字符串，末尾可加 `*` 作为前缀匹配，与替换中的 `types` 相同。未写命名空间的类型名（如原版写法）归入配方自身的命名空间，因此原版文件中的 `crafting_shaped` 即 `minecraft:crafting_shaped`                                                                                                                                                                                                          |
| `template`   | 否                  | 对象     | 无     | 配方变为该对象。每个字符串中的 `{path}` 会被替换为旧配方在该点分路径上的内容，例如 `{result.item}` 或 `{ingredients.0.item}`。只含一个占位符的字符串按原样取值，可以是数字、文本、对象或列表。较长文本中的占位符必须对应单个值，否则该配方保持不动，日志会说明原因。旧配方缺少的路径会使该配方保持不动。不是对象的模板会记录日志并忽略。模板没有条件时，保留配方原有的条件                                          |
| `edit`       | 否                  | 列表     | 无     | 按顺序对配方做出的修改，见下文                                                                                                                                                                                                                                                                                                                                                                                      |
| `script`     | 否                  | 文本     | 无     | 修改每个匹配配方的 JavaScript，见下文。不能与 `scriptFile` 同时使用                                                                                                                                                                                                                                                                                                                                                 |
| `scriptFile` | 否                  | 路径     | 无     | 相同用途，为同一命名空间下 `scripts/` 中以 `.js` 结尾的路径，见[脚本](09-control-1.md#脚本)                                                                                                                                                                                                                                                                                                                         |

| `edit` 键 | 必需                    | 值        | 默认值    | 作用                                                                                                                                                                 |
| --------- | ----------------------- | --------- | --------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `op`      | 是                      | 文本      | 无        | `set` 把 `value` 放到 `path`，路径缺失时会添加，前提是其上一级已存在。`replace` 把 `value` 放到 `path`，并且要求该路径已存在。`multiply` 把 `path` 处的数字乘以 `by` |
| `path`    | 是                      | 点分路径  | 无        | 配方 JSON 中的位置，例如 `cookingtime`、`result.count` 或 `ingredients.0.item`。路径中有空的部分会记录并跳过该修改                                                   |
| `value`   | `set` 和 `replace` 必填 | 任意 JSON | 无        | 要放入的内容。缺少 `value` 会记录并跳过该修改                                                                                                                        |
| `by`      | `multiply` 必填         | 数字      | 无        | 倍数。缺少或非数字的 `by` 会记录并跳过该修改                                                                                                                         |
| `round`   | 否                      | 文本      | `nearest` | 对整数执行 `multiply` 时：`nearest`、`down` 或 `up`。正数绝不会舍入为 0，而是变为 1。写有小数点的数字保持为小数。其他值会记录日志，并使用 `nearest`                  |

改写脚本对每个匹配的配方运行一次，在文件的 `edit` 列表和 `template` 之后运行。脚本必须求值为一个函数，因此要像示例那样用括号包起来。函数只接收配方 JSON 的文本，别无其他，返回 JSON 文本或对象，该返回值即成为配方。函数返回 null 或什么也不返回、返回的不是 JSON 对象、返回的配方无法解析，或函数失败时，配方保持脚本运行前的样子。脚本失败或运行超过 50 毫秒后，直到下一次重载才会再次调用，因此该文件的其他配方保持原样。每个文件在每次重载时，每种情况只记录一次日志：`The script of recipe rewrite file <file> <why> (first seen on <recipe>), keeping each such recipe as it was before the script`，其中 `<why>` 为 `failed: <message>`、`returned null`、`returned text that is not JSON`、`returned JSON that is not an object` 或 `returned a recipe that does not parse`。同时设置 `script` 和 `scriptFile` 的文件会记录为 `Recipe rewrite file <file> has more than one of script and scriptFile, ignoring both`；其 `edit` 列表和 `template` 仍然生效。

无法应用的修改（因 `replace` 或 `multiply` 的路径缺失，或其值不是数字）会使该配方保持不动，日志会说明是哪一个。改写后无法解析的配方保持原样，日志写着 `Left <recipe> alone, its rewritten form from <file> does not parse`。`op` 不是上述三者之一、或没有 `path` 的修改会记录日志并跳过。日志汇总为 `Edited N recipe(s) and rewrote N recipe(s) from a template`。`recipe_swaps` 中既没有 `swaps`、`template`、`edit`、`remainder`，也没有 `transfer` 的文件，会记录为没有 swaps 数组。在 `recipes` 配置中把 `swaps` 设为 `false`，会同时关闭改写和替换。由代码注册的配方、脚本模组生成的配方，以及原版的特殊配方（护甲染色、烟花、地图与书的复制、旗帜、盾牌装饰、附魔箭、修补、潜影盒染色）等，不是由任何配方文件生成的，会保持原样；若某个 `recipes` 限制指定了它们，日志会为每一个记录 `Left <recipe> alone, no recipe file made it`。在配方注册时，改写先于替换和移除运行，且每个改写文件在启动时只运行一次，因此 `before_swaps` 不会被读取。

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
  "data": { "name": "quest.stage", "atLeast": 2 },
  "worn": "mypack:miner_helmet",
  "gate": "mypack:deep_mine",
  "names": ["minecraft:diamond_pickaxe", "thermalfoundation:*"],
  "namespaces": ["tconstruct"],
  "outputs": ["minecraft:diamond_sword", "#ingotCopper"],
  "regex": ["^tconstruct:.*_pickaxe$"],
  "message": "Join the miners team to craft this",
  "tooltip": "Reserved for the miners team"
}
```

| 键                          | 必需 | 值                   | 默认值   | 作用                                                                                                                                                                                                                                                                                                               |
| --------------------------- | ---- | -------------------- | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `requires`                  | 否   | 字符串列表           | 无       | 必须存在的模组 ID、整合包命名空间或 `config:` 选项，与任何定义中的写法相同                                                                                                                                                                                                                                         |
| `advancement`               | 否   | `namespace:path`     | 无       | 玩家合成这些配方所需的进度。一个锁需要它或一项身份条件（`team`，或 `objective` 加 `scoreAtLeast`）；两者都设置时，玩家需要同时满足。两者都没有的文件会被跳过，日志会注明                                                                                                                                           |
| `names`                     | 否   | 列表                 | 无       | 要拦下的配方名称。末尾的 `*` 匹配所有以该文本开头的名称，例如 `thermalfoundation:*`                                                                                                                                                                                                                                |
| `namespaces`                | 否   | 列表                 | 无       | 这些命名空间的所有配方                                                                                                                                                                                                                                                                                             |
| `outputs`                   | 否   | 物品名称列表         | 无       | 合成其中任一物品的所有配方。以 `#` 开头的名称为矿物词典名，匹配产物属于该词典的所有配方                                                                                                                                                                                                                            |
| `inputs`                    | 否   | 物品名称列表         | 无       | 含有能匹配其中任一物品的原料的所有配方。以 `#` 开头的名称为矿物词典名                                                                                                                                                                                                                                              |
| `groups`                    | 否   | 文本列表             | 无       | 配方的 `group` 字符串为其中之一的所有配方                                                                                                                                                                                                                                                                          |
| `regex`                     | 否   | 文本列表             | 无       | Java 正则表达式，匹配配方名称的任意部分（是查找匹配，不是整体匹配；用 `^` 和 `$` 锚定）                                                                                                                                                                                                                            |
| `match`                     | 否   | `any` 或 `all`       | `any`    | `any`：任一列出的键匹配时，配方即被锁定。`all`：只有每个列出的键都匹配时才锁定；同一键内任一值匹配即可。其他值会记录一行日志且不锁定任何配方，因此该文件会被跳过                                                                                                                                                   |
| `types`                     | 否   | 列表                 | 无       | 1.12.2 没有配方类型，此键不可用。日志会对每个文件说明一次，该键被忽略。将 `match` 设为 `all` 时，列出 `types` 的文件不选中任何配方，日志也会说明                                                                                                                                                                   |
| `paths`                     | 否   | 列表                 | 无       | 1.12.2 不可用，它从配方对象读取原料。日志会对每个文件说明一次，该键被忽略                                                                                                                                                                                                                                          |
| `team`, `notTeam`           | 否   | 文本或列表           | 无       | 玩家必须所在的计分板队伍（列表时为其中之一），或玩家不得所在的队伍。`anyTeam`（`true`）要求玩家属于某个队伍；`tag` 要求具备所给出的全部计分板标签（用 `/tag` 设置），以便 `RdplApi` 阶段能打开该锁                                                                                                                 |
| `scoreOf`                   | 否   | `player` 或 `team`   | `player` | `objective` 读取的是谁的行：玩家自己的，还是玩家所在队伍的那一行（计分文件写入队伍总分的地方）                                                                                                                                                                                                                     |
| `anyTeam`, `tag`            | 否   | 布尔值、列表         | 无       | 见 `team` 行                                                                                                                                                                                                                                                                                                       |
| `objective`、`scoreAtLeast` | 否   | 文本，整数           | 无       | 玩家在该计分项上的分数至少要达到此值。两者都需要                                                                                                                                                                                                                                                                   |
| `dietAtLeast`               | 否   | 整数，1 或更大       | 无       | 玩家记住的餐食至少包含这么多种不同的食物；若 `dietCount` 为 `lifetime`，则指玩家吃过的每一种食物。需要 Food variety 文件，否则永远不会满足                                                                                                                                                                         |
| `dietCount`                 | 否   | `memory`、`lifetime` | `memory` | `dietAtLeast` 计算的内容：记住的餐食，或玩家吃过的每一种不同食物                                                                                                                                                                                                                                                   |
| `data`                      | 否   | 对象或列表           | 无       | 玩家必须满足的同步数据检查，写法与生成条件的 `data` 相同。每项检查都必须成立。对于没有 `advancement` 的锁，`data`、`worn` 和 `gate` 中的任一项也算作身份条件                                                                                                                                                       |
| `worn`                      | 否   | 物品名称             | 无       | 玩家必须穿在盔甲槽位中的物品；若安装了 Baubles，则为饰品槽位中的物品                                                                                                                                                                                                                                               |
| `gate`                      | 否   | 门 ID                | 无       | 玩家必须已解锁的 [门](06-the-world-2.md#闸门)。没有任何定义的门永远不会打开                                                                                                                                                                                                                                        |
| `message`                   | 否   | 文本                 | 无       | 在快捷栏上方显示给其合成被此锁阻止的玩家。每个玩家和每个文件最多每 2 秒显示一次。未设置该项的锁会静默阻止，与以前相同                                                                                                                                                                                              |
| `tooltip`                   | 否   | 文本                 | 无       | 当该文件通过 `outputs` 选中的物品的提示框中，玩家所在队伍或客户端持有的分数未满足该锁时，添加其中的一行。按 `names`、`namespaces`、`regex`、`inputs` 或 `groups` 选择的锁不显示提示框，因为提示框只知道物品，不知道配方。将 `match` 设为 `all` 时，列出 `outputs` 且含其他键的锁同样不显示提示框，但合成仍会被阻止 |

没有该进度的玩家，在匹配的配方上会看到空的结果格，包括工作台、物品栏的 2x2 合成格，以及配方书填充合成格时。拥有该进度的玩家照常合成。熔炉、铁砧和自动合成器不受限制。多个文件会叠加，同时匹配两个文件的配方需要两个进度都具备。未选中任何配方的文件会被跳过，日志会注明。若文件指定了整合包未定义的进度，则会锁住所有人，服务器启动时以及每次 refield 后日志都会注明此事。JEI 会对无法合成的玩家隐藏该锁阻止的合成配方，并在锁打开后重新显示；服务器会告诉安装了模组的客户端哪些配方被阻止，原版客户端则不会收到任何信息。带有 `message` 的文件还会告诉玩家原因。

## 合成规则

*合成、战利品与交易*

`<namespace>/craft_rules/*.json`

文件名由你自己选择，只读取文件夹，多个文件会叠加。改变指定的合成配方产出什么、在合成格中留下什么，以及谁可以合成，按玩家逐个生效。

```json
{
  "recipes": { "outputs": ["mypack:rune_blade"] },
  "when": { "tag": "smith", "dimensions": "minecraft:overworld", "advancement": "mypack:forge_found" },
  "result": { "copy": ["damage", "enchantments"], "from": "minecraft:iron_sword", "count": 1, "set": "{RuneMark:1b}" },
  "remainders": [
    { "ingredient": "minecraft:stick", "returns": "minecraft:coal" },
    { "ingredient": "minecraft:water_bucket", "returns": "minecraft:bucket", "slot": 1 }
  ],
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

| 键           | 必需 | 值                           | 默认值 | 作用                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| ------------ | ---- | ---------------------------- | ------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `requires`   | 否   | 字符串列表                   | 无     | 必须存在的模组 ID、整合包命名空间或 `config:` 选项，与任何定义中的写法相同                                                                                                                                                                                                                                                                                                                                                                       |
| `recipes`    | 是   | 对象                         | 无     | 规则涵盖的合成配方，所用的键与 `match` 都与[配方移除](#配方移除)相同。未选中任何配方的文件会被跳过，日志会注明                                                                                                                                                                                                                                                                                                                                   |
| `when`       | 否   | 对象                         | 无     | 合成者必须满足的条件，列出的每一项都要满足：与[配方锁](#配方锁)相同的玩家条件（`tag`、带 `scoreAtLeast` 的 `objective`、`gate` 等），另加 `advancement` 和 `dimensions`（`minecraft:the_nether` 这样的名称，或一个列表，其中任一项即可）                                                                                                                                                                                                         |
| `result`     | 否   | 对象                         | 无     | 对结果的修改：`count`（1 或更大，且不超过堆叠上限）、`copy`（`damage`、`enchantments`、`name`、`nbt` 组成的列表）配合 `from`（复制来源的原料：`armor`、`tool`、`weapon`、`book`、某个物品或 `#` 矿物词典名，与转移中的写法相同），以及 `set`（以文本形式写的 NBT，合并进结果）                                                                                                                                                                   |
| `remainders` | 否   | 对象或列表                   | 无     | 原料在合成格中留下的物品。可以是对象，每个键为物品名称或 `#` 矿物词典名，每个值为留下的物品；也可以是条目列表，每项包含 `ingredient`、`returns` 物品和可选的 `slot`。`slot` 是从 0 开始、按行计数的合成格序号，即合成库存自身的槽位编号：合成台为 0 到 8，2x2 的背包合成格为 0 到 3，因此背包中不存在 5 号槽。此时该条目只作用于该槽位。省略 `slot` 时作用于每个槽位。若槽位超出正在合成的格子范围，会记录一行日志，注明规则和槽位，并忽略该条目 |
| `deny`       | 否   | 文本                         | 无     | 玩家未满足 `when` 时显示在快捷栏上方，每个玩家和每个文件最多每 2 秒显示一次。`card:<id>` 则改为显示该卡片                                                                                                                                                                                                                                                                                                                                        |
| `script`     | 否   | 文本                         | 无     | 代替 `scriptFile` 的内联脚本文本，二者不可同时使用。运行与返回方式与 `scriptFile` 相同                                                                                                                                                                                                                                                                                                                                                           |
| `args`       | 否   | 对象                         | 无     | 脚本读取为 `args` 的值。非对象的值会被记录到日志并忽略                                                                                                                                                                                                                                                                                                                                                                                           |
| `include`    | 否   | `scripts/<name>.js` 或其列表 | 无     | 先于脚本运行的脚本文件，与脚本处于同一作用域                                                                                                                                                                                                                                                                                                                                                                                                     |
| `scriptFile` | 否   | `scripts/<name>.js`          | 无     | 为满足 `when` 的玩家运行的脚本。它可以访问 `rdpl`、`player`、`result`（结果堆叠的副本）和 `inputs`（合成格中堆叠的副本数组）。返回物品堆叠会使其成为结果，返回 `"cancel"` 会使结果槽留空，返回其他值则保留结果并记录一条错误                                                                                                                                                                                                                     |

规则可以只包含一个脚本，不带其他键，与 `recipes` 并列。`when` 同样接受相同的脚本键，返回 `"cancel"` 的合成规则脚本会拒绝该次合成。完整的脚本约定见[任意定义中的脚本](09-control-1.md#任意定义中的脚本)。

未满足 `when` 的玩家，在工作台和物品栏 2x2 合成格中，会看到匹配配方的结果槽为空，并显示 `deny`；满足条件的玩家照常合成。配方会被包装，因此普通点击与 shift 点击给出相同的结果，原版客户端也会从槽位更新中看到它。没有任何规则选中的配方保持不变。若多条规则选中同一配方，则按文件顺序应用，第一条 `when` 未满足的规则会结束检查。通过其他模组自己的合成界面、JEI 和自动化合成的，会得到修改后的结果和留下的物品，但不适用 `when`、`deny` 或脚本。不使用原版合成格更新方式的模组合成台同样会跳过 `when`、`deny` 和脚本，因此会为任何人合成该配方。规则在游戏启动构建配方时读取，因此修改后需要重启；在 `config` 中把 `recipes.swaps` 设为 `false` 即可关闭该文件夹。日志会汇总为：`Gave N crafting recipe(s) a craft rule`。

## 生成器

*合成、战利品与交易*

`<namespace>/for_each/*.json`

文件名由你自己选择，只读取文件夹，多个文件会叠加。生成器会根据模板，为它匹配到的每个物品、方块、生物、值或配方写出一份资源包文件，因此一整族的锭只需一个文件，而不必写十几个。第一个示例为两种锭各生成一个粉末物品、它的配方和模型。第二个示例则为选择器找到的每个配方生成一个新配方。

```json
{
  "for_each": { "items": ["minecraft:iron_ingot", "minecraft:gold_ingot"], "as": "ingot" },
  "files": {
    "assets/mypack/items/{ingot.path}_dust.json": {
      "variants": { "{ingot.path}_dust": { "meta": 0 } }
    },
    "assets/mypack/recipes/{ingot.path}_to_dust.json": {
      "type": "minecraft:crafting_shapeless",
      "ingredients": [{ "item": "{ingot.id}", "data": 0 }],
      "result": { "item": "mypack:{ingot.path}_dust", "data": 0 }
    },
    "assets/mypack/models/item/{ingot.path}_dust.json": {
      "parent": "item/generated",
      "textures": { "layer0": "{ingot.id}" }
    }
  }
}
```

```json
{
  "for_each": { "recipes": { "names": ["minecraft:iron_ingot_from_block"] }, "as": "r" },
  "files": {
    "assets/mypack/recipes/{r.name}_twice.json": {
      "type": "minecraft:crafting_shapeless",
      "ingredients": [
        { "item": "{r.result.id}", "data": 0 },
        { "item": "{r.result.id}", "data": 0 }
      ],
      "result": { "item": "minecraft:diamond", "data": 0 }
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

| 键                                       | 必需         | 值                           | 默认值 | 作用                                                                                                                       |
| ---------------------------------------- | ------------ | ---------------------------- | ------ | -------------------------------------------------------------------------------------------------------------------------- |
| `requires`                               | 否           | 字符串列表                   | 无     | 必须存在的模组 ID、整合包命名空间或 `config:` 选项，与任何定义中的写法相同                                                 |
| `for_each`                               | 是           | 对象                         | 无     | 要遍历的对象，在 `items`、`blocks`、`entities`、`values` 或 `recipes` 中恰好选一个，另加 `as`，即占位符的前缀              |
| `for_each.items`、`.blocks`、`.entities` | 否           | 文本列表                     | 无     | 要匹配的 ID。每一项可以是一个 ID、`id@meta` 形式、正则表达式、`namespace:*`，或表示矿物词典名的 `#oreName`                 |
| `for_each.values`                        | 否           | 对象列表                     | 无     | 每个对象匹配一次。`{as.<key>}` 读取该对象的某个键，嵌套的键用点号分隔                                                      |
| `for_each.recipes`                       | 否           | 配方选择器                   | 无     | 使用与[配方移除](#配方移除)和[配方锁](#配方锁)相同的键选择配方。选择器永远不会选中生成器产生的配方                         |
| `for_each.as`                            | 是           | 文本                         | 无     | 占位符的前缀，`{ingot.id}` 中的 `ingot`                                                                                    |
| `files`                                  | 否，配合脚本 | 对象                         | 无     | 每个键是完整的整合包路径 `assets/<namespace>/<folder>/<name>.json`，每个值是写入该路径的 JSON 模板                         |
| `script`                                 | 否           | 文本                         | 无     | 代替 `scriptFile` 的内联脚本文本，二者不可同时使用。它返回输出路径到 JSON 的对象，写法与上方示例相同                       |
| `args`                                   | 否           | 对象                         | 无     | 脚本读取为 `args` 的值。非对象的值会被记录到日志并忽略                                                                     |
| `include`                                | 否           | `scripts/<name>.js` 或其列表 | 无     | 先于脚本运行的脚本文件，与脚本处于同一作用域                                                                               |
| `scriptFile`                             | 否           | 路径                         | 无     | 代替 `script` 运行的脚本文件，运行方式与 `script` 相同，二者不可同时使用。它返回输出路径到 JSON 的对象，写法与上方示例相同 |

占位符会在每个字符串值和每个对象键中填充，因此它们既可用于文件路径，也可用于模板内的名称。

| 占位符                                                         | 可用于           | 含义                                                                                      |
| -------------------------------------------------------------- | ---------------- | ----------------------------------------------------------------------------------------- |
| `{as.id}`                                                      | 物品、方块、生物 | 完整的 ID，`minecraft:iron_ingot`                                                         |
| `{as.namespace}`、`{as.path}`                                  | 物品、方块、生物 | ID 的两部分                                                                               |
| `{as.name}`                                                    | 物品、方块、生物 | ID 中的名称部分                                                                           |
| `{as.meta}`                                                    | 物品、方块       | `id@meta` 条目中的 meta                                                                   |
| `{as.<key>}`                                                   | values           | 该对象的该键，嵌套的键用点号分隔                                                          |
| `{r.name}`、`{r.id}`、`{r.namespace}`、`{r.path}`、`{r.group}` | recipes          | 配方的名称、ID、ID 的两部分，以及它的 group。此处 `r` 代表你的 `as`                       |
| `{r.result.id}`、`{r.result.meta}`、`{r.result.count}`         | recipes          | 配方的产物                                                                                |
| `{r.ingredient}`、`{r.ingredients.N}`                          | recipes          | 第一个原料，以及第 `N` 个原料。原料显示为 `ns:item@meta`，矿物词典原料则显示为 `#oreName` |

未知的占位符会跳过该匹配项，并在日志中记录一条写明该占位符名称的错误；其他匹配项仍会写出。若配方的原料是一组互不相关的物品，则该字段会被省略，因此使用它的模板会跳过该配方。

生成器分四个阶段运行，顺序如下：

| 阶段     | 运行内容                                                                                     |
| -------- | -------------------------------------------------------------------------------------------- |
| registry | 按 ID、正则表达式或 `values` 匹配的生成器。这是唯一可以写入 `items/` 或 `blocks/` 文件的阶段 |
| tags     | 带有任何 `#` 选择器的生成器。它们看到的是配方事件时的矿物词典，包括整合包的 `oredict/` 文件  |
| recipes  | 带有 `for_each.recipes` 的生成器                                                             |
| assets   | 所有文件都是模型、贴图、方块状态、语言或声音的生成器。它们只在客户端运行                     |

tags 或 recipes 生成器若写入 `items/` 或 `blocks/`，则整体被拒绝。在 1.12.2 上，生成物品或方块的生成器中，正则表达式或 `namespace:*` 只能看到原版 ID，因为物品定义会在其他模组注册自己的物品之前加载，所以请在列表中写出其他模组的 ID。仅含资源的生成器可以看到所有模组的 ID。

1.12.2 上的配方文件只能是合成类（`minecraft:crafting_shaped`、`minecraft:crafting_shapeless`、`forge:ore_shaped` 或 `forge:ore_shapeless`）或 `furnace/` 文件。其他类型会记录为需要桥接，并被跳过。

生成的文件与整合包的普通文件一样，参与移除、替换、锁定等操作。若整合包在同一路径上手工提供了文件，则以手工文件为准，日志会注明。`/rdplserver dump generated` 会把每个生成的文件写入服务器文件夹中的 `rdpl_generated/`，这是检查模板最快的方法。

若脚本路径无法写入，即它不在 `assets/<namespace>/<folder>/<name>.json` 之下，或其所在文件夹在该阶段中不被读取，则会记录到日志，且只跳过该路径，其他路径仍会写出。

`/rdplserver reload` 会重新运行生成器。`items/`、`blocks/`、`recipes/`、`furnace/` 或 `oredict/` 中的输出若有变化，则需要重启，日志行 `Generators reload: <n> file(s) differ from startup, restart needed` 会说明有多少个文件。其他数据和资源会实时重载。`logs/rdpl.log` 中有两行记录了运行的内容：`Generators <pass> pass: <n> file(s) from <m> generator(s), <k> skipped`，以及 `Generators <file id>: for_each.recipes matched <n>`。

## 工具提示

*物品、方块与附魔*

`<namespace>/tooltips/*.json`

文件名由你自己选择，只读取文件夹，多个文件会叠加。如果已加载的语言文件中有该键，每一行就是语言键，否则按纯文本处理。物品的行加在末尾，显示为灰色；附魔的行紧跟在附魔名称下方，附魔书和附魔物品都一样。配置中的 `content.tooltips` 可关闭该文件夹。

```json
{
  "items": [
    { "item": "mypack:ruby:1", "lines": ["tooltip.mypack.ruby", "Found deep underground. Stage {data:quest.stage|0}."], "when": { "data": { "name": "quest.stage", "atLeast": 1 } } },
    { "item": "mypack:ruby_ring", "lines": ["Hums while you wear the crown."], "when": { "worn": "mypack:crown", "holds": "minecraft:diamond", "advancement": "mypack:quest/ring" } },
    { "item": "#gemRuby", "lines": ["A cut ruby of any mod."] },
    { "item": "minecraft:potion", "potion": "minecraft:healing", "lines": ["Smells of copper and honey."] },
    { "item": "mypack:relic", "clear": true, "lines": ["Nothing is known about it."] },
    { "item": "minecraft:diamond_sword", "regex": "^Attack Damage", "replace": true, "lines": ["Cuts anything."] },
    { "item": "minecraft:iron_sword", "regex": "Durability" }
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

| 键            | 必需 | 值             | 默认值  | 作用                                                                                                                                                                                                                                                                                                                                                                                                |
| ------------- | ---- | -------------- | ------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `item`        | 是   | 物品名称       | 无      | 物品，或方块对应的物品。名称后加 `:meta` 选择一个变体，`:*` 选择全部变体，`#name` 匹配该矿物词典名称下的所有物品，`*` 匹配所有物品。只有 `items` 中的条目会使用此项，且更精确的条目不会隐藏通用条目：每个匹配的条目都会添加其行                                                                                                                                                                     |
| `potion`      | 否   | 药水类型名称   | 无      | 仅用于 `items` 条目：这些行只显示在该药水类型的堆叠上，例如 `minecraft:strong_healing` 或 `minecraft:water`，这样同一种药水瓶、喷溅药水或滞留药水都可以按类型带有不同的行。省略时，该条目匹配 `item` 所匹配的任何物品。若名称不是药水类型，则跳过该条目并记入日志                                                                                                                                   |
| `enchantment` | 是   | 附魔名称       | 无      | 获得这些行的附魔                                                                                                                                                                                                                                                                                                                                                                                    |
| `lines`       | 是   | 文本列表       | 无      | 语言键或纯文本，按顺序显示。使用 `clear` 或 `regex` 的 `items` 条目可以省略此项                                                                                                                                                                                                                                                                                                                     |
| `shift`       | 否   | 布尔值         | `false` | `true`：只有玩家按住 Shift 时才显示这些行，因此物品可以附带简短提示，其余内容按需显示。`false`：始终显示                                                                                                                                                                                                                                                                                            |
| `position`    | 否   | 整数，0 或更大 | 无      | 这些行放在哪里。`0` 把它们放在物品名称的正下方，附魔条目则放在附魔名称的正下方；`1` 则再往下一行。数字超出提示末尾时，会添加到末尾。省略时，物品的行放在最后，附魔的行紧跟在名称之后。负数会被记录日志，并跳过该条目                                                                                                                                                                                |
| `replace`     | 否   | 布尔值         | `false` | `true`：条目的第一行替换 `position` 处已有的那一行，其余行加在其后。`false`：添加这些行，不删除任何内容。需要 `position`：没有它时日志会说明，并将这些行添加到末尾。当 `position` 超出提示末尾时不会替换任何内容                                                                                                                                                                                    |
| `when`        | 否   | 对象           | 无      | 仅当检查成立时才显示这些行。`data`：一项检查或一个列表，写法与[同步数据](05-creatures-and-hazards-1.md#同步数据)中相同。`worn`：查看者在盔甲槽位中穿戴的物品，若安装了 Baubles，则为饰品槽位中的物品。`holds`：双手中任一手持的物品。`advancement`：玩家已完成的进度 ID。所给出的每个键都必须成立；`worn` 或 `holds` 的物品与 `item` 一样接受 `:meta` 和 `:*`。其他任何键都会记入日志，并跳过该条目 |
| `clear`       | 否   | 布尔值         | `false` | 仅用于 `items` 条目。`true`：先去掉提示中除物品名称以外的所有行，然后照常添加该条目的行                                                                                                                                                                                                                                                                                                             |
| `regex`       | 否   | 文本           | 无      | 仅用于 `items` 条目。一个正则表达式（Java 语法）。凡是匹配到的行都会被去掉，物品名称则永远保留。`replace` 设为 `true` 时，该条目的行会改为替换第一条匹配的行，且没有匹配行时什么也不添加。使用 `regex` 时不需要 `position`。无效的模式会连同文件、物品和模式一起记入日志，并忽略该键                                                                                                                |

**清除与匹配。** `items` 条目使用 `clear` 或 `regex` 时可以省略 `lines`。已有的行会在去掉格式代码后再匹配，因此 `regex` 看到的是 `Attack Damage`，而不是 `§9+7 Attack Damage`，模式可以匹配行中的任意位置。带有 `clear` 或 `regex` 的条目会在客户端上所有普通或更高优先级的其他处理程序运行之后再运行，因此它也会移除其他模组以同样方式添加的行，以及资源包自己的行：重量、饮食、锁定、词缀和插槽行，以及同一物品其他条目的行。该条目自己的行会在移除之后添加。其他条目保持原有位置。以最低优先级添加行的模组可能排在其后运行，它的行会保留。`clear` 和 `regex` 只在客户端安装了资源包时生效，在 `vanillaClients` 开启时不生效。

**取值来自物品。** 一行可以显示所查看物品自身标签中存储的值。`{nbt:path}` 会被替换为物品自身标签中该路径上的值，在 1.12.2 上 `{item:path}` 也是如此。路径写作以点分隔的名称，若某一部分为整数，则选取列表中该位置的元素，从 0 开始计数。这在语言键和纯文本中都有效。

```json
{
  "items": [
    { "item": "mypack:ruby_ring", "lines": ["Charge {nbt:mypack.charge} of {nbt:mypack.max}", "First gem: {nbt:gems.0.id}"] }
  ]
}
```

数字没有小数部分时显示为整数，文本值显示时不带颜色代码。不存在的内容、超出列表末尾的位置，或某部分包含多个值而非单个数字或文本，都不显示任何内容。没有路径的 `{nbt:}` 和从未以 `}` 闭合的 `{nbt:` 会按原样保留在行中，其中空路径的那个会记录日志。

一行可以用 `{data:name|fallback}` 显示同步值。客户端读取的是服务器发送给它的同步值，因此未安装该模组的客户端，或开启了 `vanillaClients` 的服务器，都永远不会显示带 `when` 的条目，而是在该行中显示备用值。`worn`、`holds` 和 `advancement` 检查读取的是玩家自己客户端所知道的信息，因此客户端也需要安装该整合包；`advancement` 会在服务器告诉客户端该进度已完成后才显示。

## 语言闸门

*取决于条件的语言条目*

`<namespace>/langgates/<name>/gate.json`

语言闸门是一组语言条目，只有在其 `requires` 成立期间，资源包才会加载它们。资源包可以借此提供备用名称，条件可以是资源包选项、已安装的模组或某个文件。条目放在 `<namespace>/langgates/<name>/<lang>.lang` 里，写法与 `lang/` 中的文件相同，只写需要改动的条目；同一文件夹里的 `gate.json` 决定它们何时生效。文件夹名称随你取。

假设某个资源包有选项 `stupidNames`，希望它为 `true` 时把 `Block A` 显示为 `Stupid Block!`：

    mypack/langgates/stupid_names/gate.json
    mypack/langgates/stupid_names/en_us.lang

```json
{
  "requires": ["config:stupidNames"]
}
```

该文件夹里的 `en_us.lang` 写入改动后的条目：

    tile.mypack:block_a.name=Stupid Block!

| 键         | 必需 | 值       | 默认值   | 作用                                                                                                   |
| ---------- | ---- | -------- | -------- | ------------------------------------------------------------------------------------------------------ |
| `requires` | 否   | 文本列表 | 始终生效 | 闸门要生效，每一项都必须满足。写法与任何定义里的相同：模组 id 或资源包的命名空间、`config:` 和 `file:` |

- 文件名就是语言代码，所以 `de_de.lang` 只会改动德语。只有语言文件而没有 `gate.json` 的文件夹会被忽略，并给出警告。
- 闸门成立期间，它的条目会叠加在同一命名空间的 `lang/<lang>.lang` 之上，同一个键以闸门的条目为准。对于资源包本身没有文件的语言，闸门成立期间会补上该语言的条目。闸门不成立时，基础文件按原样读取。
- 同一个闸门的 `requires` 里每一项都必须成立。想表达“或者”，就写两个文件夹。
- 闸门按资源包的顺序生效，再按文件夹名称排序，后面的覆盖同一个键。无论基础文件在哪个资源包里，闸门都会改动它；但带 `O` 标记的资源包里的语言文件，仍然优先于普通资源包里的闸门，参见[资源包：谁优先](01-getting-started.md#资源包谁优先)。
- 原版或其他模组的键放在该命名空间下的闸门里，例如 `minecraft/langgates/<name>/en_us.lang`。它位于模组自带文件之上，因此也会改动模组的名称。
- `requires` 里的模组 id 在这里和别处一样是硬性依赖。如果文本只应在安装了某样东西时出现，请改用 `file:` 条目或资源包的命名空间。
- 语言文件在加载资源时读取，所以依赖模组或文件的闸门在那时判定，按 F3+T 会重新读取。对于 `config:` 选项，在资源包选项界面点击“完成”后，语言文件会立即重新加载，不会出现重启提示。
- 语言只在客户端读取，因此专用服务器会忽略这个文件夹。为 1.20.1、1.21.1 或 26.x 编写的资源包中的 `<lang>.json` 会像 `lang/` 里的文件一样转回 `.lang`；为 1.12.2 编写的资源包只使用 `.lang`。

## 药水、药水类型与酿造

*合成、战利品与交易*

`<namespace>/potions/*.json`

文件的路径就是效果的注册名，所以 `mypack/potions/ruby_sight.json` 会注册 `mypack:ruby_sight`，药水类型随后引用它。

```json
{
  "name": "effect.mypack.ruby_sight",
  "color": "C0304A",
  "badEffect": false,
  "beneficial": true,
  "instant": false,
  "effectiveness": 0.5,
  "icon": { "x": 0, "y": 0 },
  "iconTexture": "mypack:textures/gui/effects.png",
  "tickDamage": { "amount": 1.0, "perAmplifier": 1.0, "every": 40 },
  "breakSpeed": 0.8,
  "attributes": [
    { "attribute": "generic.movementSpeed", "uuid": "91AEAA56-376B-4498-935B-2F7F68070635", "amount": 0.2, "operation": 2 }
  ]
}
```

| 键              | 必需 | 值                   | 默认值                                    | 作用                                                                    |
| --------------- | ---- | -------------------- | ----------------------------------------- | ----------------------------------------------------------------------- |
| `name`          | 否   | 翻译键               | `effect.<namespace>.<name>`               | 玩家看到的内容                                                          |
| `color`         | 否   | 十六进制颜色         | `FFFFFF`                                  | 粒子颜色                                                                |
| `badEffect`     | 否   | 布尔值               | `false`                                   | `true`：视为有害效果，因此发酵蜘蛛眼会将其反转。`false`：不视为有害效果 |
| `beneficial`    | 否   | 布尔值               | `false`                                   | `true`：显示为增益效果。`false`：不显示为增益效果                       |
| `instant`       | 否   | 布尔值               | `false`                                   | `true`：一次性生效，而不是随时间持续。`false`：随时间持续生效           |
| `effectiveness` | 否   | 浮点数               | `0.5`                                     | 会被读取并保存，但没有任何作用：原版从不读取它                          |
| `icon`          | 否   | 含 `x` 和 `y` 的对象 | `0`、`0`                                  | 图标在贴图表中的位置                                                    |
| `iconTexture`   | 否   | 纹理路径             | RDPL 图标，设置了 `icon` 时则是原版贴图表 | 你自己的 18×18 图标                                                     |
| `attributes`    | 否   | 对象列表             | 无                                        | `attribute`、`uuid`、`amount`（`0.0`）、`operation`（`0`）              |
| `tickDamage`    | 否   | 对象                 | 无                                        | 效果持续期间以固定频率伤害实体。参见[药水行为](#药水行为)               |
| `breakSpeed`    | 否   | 浮点数，0 到 16      | `1.0`                                     | 每级的挖掘速度倍数                                                      |
| `jump`          | 否   | 浮点数，0 到 16      | `1.0`                                     | 每级的跳跃力度倍数                                                      |
| `blocksSprint`  | 否   | 布尔值               | `false`                                   | `true`：拥有该效果的玩家无法疾跑                                        |
| `noAI`          | 否   | 布尔值               | `false`                                   | `true`：拥有该效果的生物在效果结束前关闭其 AI                           |

### 药水行为

```json
{
  "tickDamage": { "amount": 1.0, "perAmplifier": 1.0, "every": 40, "halvesPerAmplifier": true,
                  "damageType": "magic", "fireImmuneMultiplier": 2.0, "ignoresHurtTime": false },
  "breakSpeed": 0.8,
  "jump": 0.75,
  "blocksSprint": true,
  "noAI": true
}
```

这些键让整合包效果拥有其自身的行为；没有这些键的效果照常工作。

`tickDamage` 每隔 `every` 刻对实体造成一次伤害，计时基于效果剩余的时间，与中毒和凋零相同。每次伤害为 `amount` 加上超过第一级的每一级所增加的 `perAmplifier`；对于火焰无法伤害的实体（烈焰人、岩浆怪、僵尸猪灵），再乘以 `fireImmuneMultiplier`。设置 `halvesPerAmplifier` 后，超过第一级的每一级都会将 `every` 减半，与中毒加速的方式相同。刚受过伤的生物会在半秒内忽略较小的伤害，因此 `every` 小于 10 时会丢失伤害，除非 `ignoresHurtTime` 为 `true`。与中毒不同，这种伤害可以致死。火焰伤害类型（`lava`、`in_fire`、`on_fire`、`hot_floor`）永远不会伤害火焰无法伤害的实体，因此 `fireImmuneMultiplier` 需要使用其他类型。

`breakSpeed` 和 `jump` 按等级逐级相乘：`0.8` 在 II 级时即为 0.8 × 0.8 = 0.64。`jump` 会缩放整个跳跃，包括跳跃提升，对玩家和生物都有效。多个此类效果会相乘。`blocksSprint` 每刻都会阻止玩家疾跑，与 `sprint` 关闭时的重负载效果相同。

`noAI` 与 `NoAI` 标签的作用相同，在效果持续期间关闭生物的 AI；玩家不受影响。效果消失或被清除后，AI 会恢复，除非生物身上仍有另一个 `noAI` 效果。原本就带有 `NoAI` 的生物会保留它。在被冻结期间，生物会带有计分板标签 `rdpl_potion_noai`，RDPL 用它来识别自己改动了什么；请不要自行添加该标签。

玩家的跳跃和疾跑由玩家自己的电脑计算，因此这些键需要客户端安装 RDPL，与整合包效果已经需要的一样。

| 键                                | 是否必需 | 值                     | 默认值  | 作用                                                                                                                                                                |
| --------------------------------- | -------- | ---------------------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `tickDamage.amount`               | 否       | 浮点数，0 到 1000      | `1.0`   | 一级时每次伤害的数值                                                                                                                                                |
| `tickDamage.perAmplifier`         | 否       | 浮点数，0 到 1000      | `0.0`   | 超过一级的每一级所增加的伤害                                                                                                                                        |
| `tickDamage.every`                | 否       | 整数（刻），1 到 72000 | `20`    | 两次伤害之间的刻数                                                                                                                                                  |
| `tickDamage.halvesPerAmplifier`   | 否       | 布尔值                 | `false` | `true`：超过一级的每一级都会将 `every` 减半；减到 0 时每刻造成一次伤害                                                                                              |
| `tickDamage.damageType`           | 否       | 伤害名称               | `magic` | `magic`、`wither`、`generic`、`lava`、`in_fire`、`on_fire`、`hot_floor`、`drown`、`fireworks`，或任何其他用于你自己伤害的名称（其死亡消息为 `death.attack.<name>`） |
| `tickDamage.fireImmuneMultiplier` | 否       | 浮点数，0 到 100       | `1.0`   | 对火焰无法伤害的实体所造成伤害的倍数                                                                                                                                |
| `tickDamage.ignoresHurtTime`      | 否       | 布尔值                 | `false` | `true`：每次伤害都会全额造成，即使紧接在另一次伤害之后                                                                                                              |
| `breakSpeed`                      | 否       | 浮点数，0 到 16        | `1.0`   | 每级的挖掘速度倍数；`0` 会停止挖掘                                                                                                                                  |
| `jump`                            | 否       | 浮点数，0 到 16        | `1.0`   | 每级的跳跃力度倍数；`0` 会停止跳跃                                                                                                                                  |
| `blocksSprint`                    | 否       | 布尔值                 | `false` | `true`：拥有该效果的玩家无法疾跑                                                                                                                                    |
| `noAI`                            | 否       | 布尔值                 | `false` | `true`：拥有该效果的生物静止不动，AI 关闭                                                                                                                           |

超出范围的数值会被记入日志，并使用默认值。

### 药水类型

*药水、药水类型与酿造*

`<namespace>/potion_types/*.json`

文件的路径就是药水类型的注册名，`potion_bottle` 物品随后在 `potionTypes` 中引用它。

```json
{
  "baseName": "ruby_sight",
  "effects": [
    { "potion": "mypack:ruby_sight", "duration": 3600, "amplifier": 0, "ambient": false, "showParticles": true }
  ]
}
```

| 键         | 必需 | 值       | 默认值         | 作用                 |
| ---------- | ---- | -------- | -------------- | -------------------- |
| `baseName` | 否   | 字符串   | 命名空间和名称 | 药水瓶据以构建的名称 |
| `effects`  | 是   | 对象列表 |                | 见下文               |

每个效果接受 `potion`（必需）、`duration`（`3600`）、`amplifier`（`0`）、`ambient`（`false`）和 `showParticles`（`true`）。

### 酿造

*药水、药水类型与酿造*

`<namespace>/brewing/*.json`

文件名由你自己选择，只读取文件夹，多个文件会叠加。

```json
{
  "brewing": [
    { "input": "minecraft:potion", "ingredient": "mypack:ruby", "output": "mypack:ruby_potion", "requires": ["mypack"] },
    { "from": "minecraft:awkward", "ingredient": "mypack:ruby", "to": "mypack:ruby_tonic" },
    { "from": "minecraft:awkward", "ingredient": "#gemRuby", "to": "minecraft:strong_healing" },
    { "from": "minecraft:awkward", "ingredient": "minecraft:ghast_tear", "to": "minecraft:regeneration", "remove": true }
  ]
}
```

每个条目要么是 `input`、`ingredient` 和 `output`，把一种物品酿造成另一种；要么是 `from`、`ingredient` 和 `to`，把一种药水类型变成另一种。无论哪种，`ingredient` 都是必需的。

| 键           | 含义                                                                                                                                                 |
| ------------ | ---------------------------------------------------------------------------------------------------------------------------------------------------- |
| `input`      | 放入药水瓶槽位的物品，与 `output` 配合使用                                                                                                           |
| `output`     | 取出的物品，与 `input` 配合使用                                                                                                                      |
| `from`       | 放入的药水类型，与 `to` 配合使用                                                                                                                     |
| `to`         | 取出的药水类型，与 `from` 配合使用                                                                                                                   |
| `ingredient` | 放入顶部槽位的物品。`#name` 接受该矿物词典条目中的任何物品                                                                                           |
| `requires`   | 必须存在的模组或整合包，用于跳过某一个配方，而不必跳过整个文件                                                                                       |
| `remove`     | `true` 时移除由 `from`、`ingredient` 和 `to`（或 `input`、`ingredient` 和 `output`）描述的配方，而不是添加配方，原版酿造配方也包括在内。默认 `false` |

只要 `content.brewing` 开启，就会读取酿造文件，无论 `content.potions` 是否开启，也无论是否允许原版客户端。输入、材料或输出中任一为已禁用物品的配方会被跳过。执行 `/rdpl reload` 后，数据包添加的配方会被取出，并按文件当前内容重新添加；数据包移除的配方则会先恢复。移除只作用于它所指定的药水类型或物品形式的酿造配方，因此被 `splash` 或 `lingering` 改变的药瓶，不属于它可以移除的酿造配方。

## 附魔

*合成、战利品与交易*

`<namespace>/enchantments/*.json`

文件的路径就是附魔的注册名，所以 `mypack/enchantments/venom_edge.json` 会注册 `mypack:venom_edge`。它可以附在 `category` 所属的物品上，以及 `items` 中列出的每个物品上；和其他附魔一样，附魔台会提供它，战利品会带有它，村民也会拿它交易。

```json
{
  "name": "enchantment.mypack.venom_edge",
  "maxLevel": 3,
  "rarity": "uncommon",
  "slots": ["mainhand"],
  "category": "weapon",
  "items": ["mypack:ruby_blade"],
  "treasure": false,
  "incompatible": ["mypack:solar_edge"],
  "minCost": { "base": 10, "perLevel": 10 },
  "maxCost": { "base": 60, "perLevel": 10 },
  "effects": [
    { "type": "apply_effect", "on": "attack", "potion": "minecraft:wither", "duration": { "base": 100, "perLevel": 60 }, "amplifier": 0 },
    { "type": "damage", "mob": "undead", "amount": { "base": 1.0, "perLevel": 0.5 }, "when": "night" },
    { "type": "attract_items", "radius": 6, "amount": { "base": 0.004, "perLevel": 0.002 } }
  ],
  "requires": ["mypack"]
}
```

| 键             | 必需 | 值                                                                                                                                         | 默认值                                        | 作用                                                                                                  |
| -------------- | ---- | ------------------------------------------------------------------------------------------------------------------------------------------ | --------------------------------------------- | ----------------------------------------------------------------------------------------------------- |
| `name`         | 否   | 翻译键                                                                                                                                     | `enchantment.<namespace>.<name>`              | 玩家看到的名称                                                                                        |
| `maxLevel`     | 否   | 1 到 255 的整数                                                                                                                            | `1`                                           | 最高等级。超出范围的值会被限制在范围内，并输出一行错误                                                |
| `rarity`       | 否   | `common`、`uncommon`、`rare`、`very_rare`                                                                                                  | `common`                                      | 附魔台和战利品选中它的频率：权重为 10、5、2 或 1                                                      |
| `slots`        | 否   | `mainhand`、`offhand`、`head`、`chest`、`legs`、`feet`、`worn` 的列表                                                                      | `["mainhand"]`                                | 物品必须手持或穿戴在哪个位置，附魔才会生效。`worn` 为 Baubles 栏位                                    |
| `category`     | 否   | `all`、`armor`、`armor_head`、`armor_chest`、`armor_legs`、`armor_feet`、`weapon`、`digger`、`fishing_rod`、`breakable`、`bow`、`wearable` | 无                                            | 可以附上它的物品种类。`weapon` 是剑，`digger` 是斧、镐和锹，`all` 表示所有物品                        |
| `items`        | 否   | 物品 ID 的列表，或 `#` 矿物词典名                                                                                                          | 无                                            | 同样可以附上它的物品；没有 `category` 时，只有这些物品可以。`#ingotGold` 表示该矿物词典名下的所有物品 |
| `treasure`     | 否   | 布尔值                                                                                                                                     | `false`                                       | `true`：只能在战利品或交易中找到，附魔台从不提供。`false`：附魔台可以提供它                           |
| `minCost`      | 否   | 含 `base` 和 `perLevel` 的对象                                                                                                             | `11` 和 `10`                                  | 该等级所需的附魔强度                                                                                  |
| `maxCost`      | 否   | 含 `base` 和 `perLevel` 的对象                                                                                                             | `minCost` 的 `base` 加 5，以及它的 `perLevel` | 该等级仍会出现的最大附魔强度                                                                          |
| `effects`      | 否   | 对象列表                                                                                                                                   | 无                                            | 附魔的作用，见下文                                                                                    |
| `incompatible` | 否   | 附魔 ID 列表                                                                                                                               | 无                                            | 在附魔台、铁砧和 `/enchant` 中，不能与此附魔同时存在于同一件物品上的附魔。在一侧列出即可              |
| `requires`     | 否   | 模组 ID 的列表                                                                                                                             | 无                                            | 列出的模组缺少任何一个时，跳过该文件                                                                  |

既没有 `category` 也没有 `items` 的文件会被跳过，并在日志中输出一行错误；没有可用栏位的文件同样如此。`items` 中的 ID 即使没有任何已安装模组提供，也没有影响。费用按 `base + perLevel * (level - 1)` 计算。

`effects` 的每一项都有一个 `type`：

| 类型            | 键                                      | 作用                                                                                                                                                                                                                                                                              |
| --------------- | --------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `protection`    | `from`、`amount`、`mode`                | 和原版的保护类附魔一样，按穿戴护甲的保护点数计算。`from` 列出 `all`、`fire`、`fall`、`explosion` 和 `projectile`（省略时为 `all`，不包括无视保护的伤害）。`mode` 为 `fraction` 时，`amount` 是减免伤害的比例（0.01 即百分之一），在穿戴的各件护甲上累加，上限为 1，不再是保护点数 |
| `damage`        | `mob`、`amount`                         | 武器造成的额外伤害，针对 `any`（默认）、`undead`、`arthropod` 或 `illager` 生物                                                                                                                                                                                                   |
| `attract_items` | `radius`、`amount`                      | 每刻将掉落物拉向持有者或穿戴者。`radius` 以方块为单位（默认 `4`，范围 0.5 至 32），`amount` 为每刻的拉力，单位为方块每刻平方（物品重力为 0.04）。尚不能被拾取的物品不受影响                                                                                                       |
| `apply_effect`  | `on`、`potion`、`duration`、`amplifier` | 给予药水效果。`on` 为 `attack`（被击中的生物获得，默认）或 `hurt`（穿戴者被击中时，攻击者获得）。`potion` 必需，`duration` 以刻为单位（`100`），`amplifier` 为 0 到 255（`0`）                                                                                                    |

`worn` 栏位的效果在物品位于 Baubles 栏位时生效，作用于穿戴者攻击或受伤时：`protection` 降低穿戴者受到的伤害（所有穿戴附魔的点数合计最多为 20，每点 4%，与原版一致），`damage` 增加穿戴者近战造成的伤害，`apply_effect` 在 `attack` 或 `hurt` 时给予其药水效果。没有 Baubles 时此栏位不起作用。下面是一枚可附在任何物品上、防御火焰的穿戴戒指：

```json
{
  "name": "enchantment.mypack.ember_ward",
  "maxLevel": 2,
  "slots": ["worn"],
  "category": "all",
  "items": ["#ingotGold"],
  "effects": [
    { "type": "protection", "from": ["fire"], "amount": { "base": 4, "perLevel": 2 } }
  ]
}
```

`amount` 和 `duration` 使用与费用相同的 `base` 和 `perLevel` 组合；除非 `mode` 为 `fraction`，`protection` 会把两者向下取整为整数点数。位于非护甲栏位的 `protection` 效果，以及指向未知药水的 `apply_effect`，都会被跳过并输出一行错误。

每个效果还可以设置 `when`：`always`（默认）、`day`（世界时间 0 至 12000）或 `night`（13000 至 23000），时间取自持有者或穿戴者所在世界的时钟。白天按世界自身的 24000 刻计算，而不是整合包自定义的昼夜长度。带有 `when` 的 `damage` 效果是针对玩家攻击的，手持该物品的怪物可能获得也可能不获得此效果。`mode` 只被 `protection` 读取，`radius` 只被 `attract_items` 读取；超出列表范围的值会被记录到日志中，并使用默认值。

附魔注册表会随世界一起保存，和自定义药水一样。移除资源包后，服务器会经过 Forge 的缺失条目提示：它要求确认，并先为世界做一份备份；专用服务器会一直等待，除非用 `-Dfml.queryResult=confirm` 启动。ID 会保持预留，不会被其他附魔占用，物品会在标签中保留它，资源包缺失期间原版会忽略它，把资源包放回后它就恢复了。

[灵魂绑定](#灵魂绑定物品)文件还可以指定一个附魔，使持有它的每个物品栈都会在死亡后留在玩家身上。

## 铁砧操作

*合成、战利品与交易*

`<namespace>/anvils/*.json`

文件名可自行决定，只读取文件夹，多个文件会叠加。每个文件对应一项操作。

将指定物品放入铁砧左槽，并把它的 `with` 物品放入右槽，铁砧便会提供附有所列附魔的左侧物品，或提供其 `result`，所需等级即所列等级；除非数量要求更多，否则两边各消耗一个，任一堆叠中剩余的部分仍留在铁砧中。取出成品时还可以获得一项进度，并且在获得该进度之前，该物品可以被限制使用：一把只有经过加工才能挥动的剑。

```json
{
  "item": "minecraft:iron_sword",
  "with": "minecraft:wooden_sword",
  "levels": 3,
  "enchantments": { "minecraft:sharpness": 2 },
  "result": { "item": "minecraft:diamond_sword", "count": 1 },
  "advancement": "mypack:sword_rite",
  "grants": "mypack:sword_rite",
  "locks": true
}
```

任何矿物词典名或 `*` 同样可用于左右两侧的物品，因此这一条可以接受任何木板和任何木棍，并在工作成果被取出之前锁定剪刀：

```json
{
  "item": "#plankWood",
  "with": "#stickWood",
  "levels": 1,
  "enchantments": { "minecraft:unbreaking": 1 },
  "grants": "mypack:plank_rite",
  "locks": true
}
```

| 键                                                                          | 必需 | 值                                 | 默认值   | 作用                                                                                                                                                                                                                                                                             |
| --------------------------------------------------------------------------- | ---- | ---------------------------------- | -------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `item`                                                                      | 是   | 物品名称，或 `{ "item", "count" }` |          | 放入左槽的物品，以及一次操作消耗多少个，默认为一个；其余留在堆叠中，供下一次使用。`{ "item": "minecraft:coal", "count": 8 }` 搭配钻石 `result`，即八个煤炭换一颗钻石。元数据写作 `minecraft:dye:4`。也可以写 `#矿物词典名`，表示该矿物词典名下的任意物品；或写 `*`，表示任意物品 |
| `with`                                                                      | 是   | 物品名称，或 `{ "item", "count" }` |          | 放入右槽的物品，以及消耗多少个，默认为一个：`{ "item": "minecraft:coal", "count": 10 }` 要求至少十个一堆，并消耗十个。铁砧不会为单独一件物品提供操作，因此每次操作都是一对物品。它与 `item` 接受相同的 `#矿物词典名`、`*` 和元数据写法                                           |
| `result`                                                                    | 否   | 物品名称，或 `{ "item", "count" }` | 左侧物品 | 取代左侧物品产出的物品及其数量，默认为一个，并保留左侧物品的标签，因此一把无法破坏的铁镐加十个煤炭，可以换回一把无法破坏的钻石镐。附魔会附加在最终产出的物品上                                                                                                                   |
| `levels`                                                                    | 否   | 整数                               | `1`      | 该操作消耗的经验等级，最少为 1                                                                                                                                                                                                                                                   |
| `enchantments`                                                              | 否   | 附魔名到等级的对象                 | 无       | 物品返还时带有的附魔。已有同等或更高等级的附魔会保持不变，若没有可提升的内容，铁砧不会给出任何结果，除非设置了 `grants`                                                                                                                                                          |
| `grants`                                                                    | 否   | `namespace:path`                   | 无       | 取出成品时获得的进度。请将其放在 `advancements/` 下，并使用 `impossible` 条件，这样其他途径就无法获得它                                                                                                                                                                          |
| `locks`                                                                     | 否   | 布尔值                             | `false`  | `true`：在玩家获得 `grants` 之前，该物品不能用来攻击任何东西，不能使用，不能对方块或实体使用，也不能用来挖掘；它进入玩家手中时，会告知玩家它在等待什么。仍然允许把它放进铁砧，这正是解锁它的方式。`false`：不锁定任何东西                                                        |
| `advancement`                                                               | 否   | `namespace:path`                   | 无       | 玩家必须先拥有的进度，工作才会提供；没有它时，结果槽保持为空。与工作所赋予的 `grants` 不同，这是工作的前提条件                                                                                                                                                                   |
| `team`、`notTeam`、`anyTeam`、`tag`、`objective`、`scoreAtLeast`、`scoreOf` | 否   | 与物品 `needs` 的键相同            | 无       | 地位键，与物品的 `needs` 相同：只向满足这些条件的玩家提供工作                                                                                                                                                                                                                    |
| `requires`                                                                  | 否   | 字符串列表                         | 无       | 必须全部存在的模组 ID、整合包命名空间或 `config:` 选项，否则跳过该文件                                                                                                                                                                                                           |

生物的铁砧工作会忽略 `advancement` 和地位键，因为生物没有进度或团队地位。

铁砧自身的修复与合并不受影响：只有当左侧是指定物品、右侧是其 `with` 时，这项规则才会响应。

带有 `collectsExperience` 的生物也会在此消耗自己的等级。当它主手持有 `item`、副手持有 `with`，且有足够的 `levels` 可付时，它会走向 16 格内的铁砧，并在 3 格内进行操作：等级从它自身扣除，就像从玩家身上扣除一样，`with` 被用掉，铁砧像在玩家手下一样磨损，成品最终出现在它的主手中。当它走过某项铁砧操作在 `with` 中指定的掉落物时，会把它捡起放入副手。`grants` 和 `locks` 只与玩家有关，因此生物不会从 `grants` 获得任何东西，也不受任何锁定限制。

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

含有 `match` 的文件会改变铁砧修复和合并所指物品的方式。省略的键保持原版做法，因此只含 `match` 的文件与原版完全一样。重命名从不受影响：它的一级花费，以及物品携带的累积惩罚，仍会加在这里设定的任何花费之上。JEI 会在“铁砧工作”分类中列出 `anvils` 文件夹里的每项铁砧工作，包括左输入、右输入、结果和等级花费。

```json
{
  "match": "minecraft:iron_sword",
  "advancement": "mypack:sword_rite",
  "repairWith": "minecraft:iron_ingot",
  "repairPerUnit": 0.5,
  "repairCost": 2,
  "combineCost": { "multiplier": 0.5 },
  "penalty": "none"
}
```

| 键                                                                          | 必需 | 值                                          | 默认值             | 作用                                                                                             |
| --------------------------------------------------------------------------- | ---- | ------------------------------------------- | ------------------ | ------------------------------------------------------------------------------------------------ |
| `match`                                                                     | 是   | 物品名称、`#` 加矿物词典名，或 `*`          |                    | 规则针对的左槽物品。物品名称优先于矿物词典名，矿物词典名优先于 `*`；同类之间以最后加载的文件为准 |
| `advancement`                                                               | 否   | `namespace:path`                            |                    | 玩家必须先拥有的进度，规则才会生效。未满足时，铁砧按原版方式响应                                 |
| `team`、`notTeam`、`anyTeam`、`tag`、`objective`、`scoreAtLeast`、`scoreOf` | 否   | 与物品 `needs` 的键相同                     |                    | 地位键，与物品的 `needs` 相同。未满足时，铁砧按原版方式响应                                      |
| `repairWith`                                                                | 否   | 物品名称、`#` 加矿物词典名，或 `*`          | 物品自身的修复材料 | 从右槽修复它的东西                                                                               |
| `repairPerUnit`                                                             | 否   | 大于 0 且不超过 1 的数                      | `0.25`             | 每个修复物品恢复的满耐久比例                                                                     |
| `repairCost`                                                                | 否   | 1 到 32767 的整数，或 `{ "multiplier": n }` | 原版               | 修复花费的等级。数字取代原版价格，大于 0 且不超过 100 的倍率按比例缩放它，四舍五入且至少为 1     |
| `combineCost`                                                               | 否   | 同 `repairCost`                             | 原版               | 合并两件该物品时的同类设定                                                                       |
| `bookCost`                                                                  | 否   | 同 `repairCost`                             | 原版               | 右槽为附魔书时的同类设定                                                                         |
| `penalty`                                                                   | 否   | `"vanilla"`、`"none"` 或 `{ "factor": n }`  | `"vanilla"`        | 累积惩罚每次使用后如何增长。原版将其翻倍再加一，`none` 保持不变，0 到 16 的系数将其相乘再加一    |
| `repair`                                                                    | 否   | 布尔值                                      | `true`             | `true`：铁砧修复它。`false`：铁砧不修复它                                                        |
| `combine`                                                                   | 否   | 布尔值                                      | `true`             | `true`：铁砧合并两件它。`false`：铁砧不合并两件它；附魔书仍可使用                                |
| `requires`                                                                  | 否   | 字符串列表                                  | 无                 | 必须全部存在的模组 ID、整合包命名空间或 `config:` 选项，否则跳过该文件                           |

## 词缀与插槽

*合成、战利品与交易*

`<namespace>/affixes/*.json`、`<namespace>/gems/*.json`

文件名可自行决定，只读取文件夹，多个文件会叠加。词缀文件指定一个物品及其可随机获得的加成，宝石文件指定一个可嵌入插槽的物品。

匹配的物品会在玩家第一次持有时随机一次，并保留随机到的结果。安装 Baubles 后，位于 Baubles 栏位中的物品同样会随机；带有 `"slot": "worn"` 的词缀或宝石，会在物品留在 Baubles 栏位期间改变穿戴者的属性，取下物品时加成随之消失。在其他任何地方它都不计入。宝石在铁砧中按宝石的等级花费嵌入其插槽。物品不能堆叠。移除数据包后，已随机出的数值仍留在物品堆上。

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

| 键        | 必需 | 值                     | 默认值 | 作用                                                             |
| --------- | ---- | ---------------------- | ------ | ---------------------------------------------------------------- |
| `item`    | 是   | 物品名称，或 `id:meta` |        | 进行随机的物品。它不能堆叠：可堆叠的物品属于错误，该文件会被跳过 |
| `rolls`   | 否   | `{ "min", "max" }`     | `1`    | 随机出多少个不同的词缀                                           |
| `sockets` | 否   | `{ "min", "max" }`     | `0`    | 随机出多少个宝石插槽                                             |
| `affixes` | 是   | 对象列表               |        | 可随机出的内容，每个条目如下。属性未知的条目会被跳过             |

一枚会随机出穿戴加成的戒指：

```json
{
  "item": "mypack:lucky_ring",
  "rolls": { "min": 1, "max": 1 },
  "affixes": [
    { "name": "Hardy", "attribute": "generic.maxHealth", "min": 2.0, "max": 4.0, "operation": 0, "slot": "worn" }
  ]
}
```

带有相同 `slot` 的宝石以同样方式通过插槽生效。物品不能堆叠。

`affixes` 的每个条目接受：

| 键          | 必需 | 值                                                                      | 默认值 | 作用                                                                     |
| ----------- | ---- | ----------------------------------------------------------------------- | ------ | ------------------------------------------------------------------------ |
| `name`      | 否   | 文本，或语言键                                                          | 无     | 物品提示框中为它显示的一行                                               |
| `attribute` | 是   | 属性名称                                                                |        | 它改变的内容，例如 `generic.attackDamage` 或 `generic.maxHealth`         |
| `min`       | 否   | 数字                                                                    | `0`    | 它增加的最小值                                                           |
| `max`       | 否   | 数字                                                                    | `min`  | 它增加的最大值。两值相同则得到精确加成，否则在两者之间随机               |
| `operation` | 否   | `0`、`1` 或 `2`                                                         | `0`    | `0` 加到属性上，`1` 乘以其基础值，`2` 乘以总值                           |
| `slot`      | 否   | `mainhand`、`offhand`、`head`、`chest`、`legs`、`feet`、`worn` 或 `any` | `any`  | 物品必须处于哪个栏位，加成才生效。`worn` 仅在物品位于 Baubles 栏位时计入 |
| `weight`    | 否   | int                                                                     | `1`    | 与其他条目相比的概率。同一物品的词缀互不相同，按权重抽取                 |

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

| 键          | 必需 | 值                                                                      | 默认值         | 作用                                                                                   |
| ----------- | ---- | ----------------------------------------------------------------------- | -------------- | -------------------------------------------------------------------------------------- |
| `item`      | 是   | 物品名称，或 `id:meta`                                                  |                | 宝石，放在铁砧的右槽                                                                   |
| `name`      | 否   | 文本，或语言键                                                          | 宝石本身的名称 | 宝石嵌入插槽后提示框所显示的内容。省略时，提示框显示玩家语言下该宝石物品自身的显示名称 |
| `attribute` | 是   | 属性名称                                                                |                | 宝石改变的内容                                                                         |
| `amount`    | 否   | 数字                                                                    | `0`            | 它增加的量                                                                             |
| `operation` | 否   | `0`、`1` 或 `2`                                                         | `0`            | 与词缀相同                                                                             |
| `slot`      | 否   | `mainhand`、`offhand`、`head`、`chest`、`legs`、`feet`、`worn` 或 `any` | `any`          | 与词缀相同，包括 `worn`                                                                |
| `levels`    | 否   | int                                                                     | `1`            | 嵌入宝石花费的经验等级，最少为 1，且始终低于铁砧的“过于昂贵”界限                       |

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
| `off`         | 否   | 布尔值         | `false`  | `true`：附魔台永远不提供它；战利品、交易和铁砧仍然可以。`false`：附魔台照常提供它 |
| `weight`      | 否   | 整数，1 或以上 | 自身的值 | 相对其他附魔被选中的频率；原版的从最稀有的 1 到 10                                |
| `minLevel`    | 否   | 整数，1 或以上 | 自身的值 | 附魔台提供的最低等级                                                              |
| `maxLevel`    | 否   | 整数，1 或以上 | 自身的值 | 附魔台提供的最高等级，可以超过该附魔自身的最高等级                                |
| `requires`    | 否   | 字符串列表     | 无       | 必须全部存在的模组 ID、整合包命名空间或 `config:` 选项，否则跳过该文件            |

### 每种物品

```json
{
  "match": "minecraft:shears",
  "enchantable": true,
  "enchantability": 10,
  "enchantments": ["minecraft:efficiency", "minecraft:unbreaking"]
}
```

| 键               | 必需 | 值                                 | 默认值           | 作用                                                                                             |
| ---------------- | ---- | ---------------------------------- | ---------------- | ------------------------------------------------------------------------------------------------ |
| `match`          | 是   | 物品名称、`#` 加矿物词典名，或 `*` |                  | 放在附魔台上的物品。物品名称优先于矿物词典名，矿物词典名优先于 `*`；同类之间以最后加载的文件为准 |
| `enchantable`    | 否   | 布尔值                             | 原版             | `true` 让附魔台接受原版拒绝的物品，`false` 则拒绝原版会接受的物品                                |
| `enchantability` | 否   | 整数，1 或以上                     | 物品自身的值     | 它接受附魔的能力：越高，抽到的附魔越强越多。原版的范围是 1 到 25；钻石工具为 10，金工具为 22     |
| `enchantments`   | 否   | 附魔名称列表                       | 适合该物品的附魔 | 附魔台可以为它抽取的仅有附魔，不论它们原本是否适合该物品                                         |
| `requires`       | 否   | 字符串列表                         | 无               | 必须全部存在的模组 ID、整合包命名空间或 `config:` 选项，否则跳过该文件                           |

被设为可附魔却没有自身附魔能力的物品，还需要 `enchantability`，否则永远抽不到任何附魔。

### 整张附魔台

```json
{
  "enchantLevels": [5, 15, 30],
  "enchantCosts": [1, 2, 3],
  "lapisCosts": [1, 2, 3],
  "shelfCap": 20,
  "shelfPower": 1.5,
  "advancement": "mypack:enchanter_rite",
  "keepLapis": true
}
```

| 键                                                                          | 必需 | 值                       | 默认值      | 作用                                                                                                                                                                                              |
| --------------------------------------------------------------------------- | ---- | ------------------------ | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `enchantLevels`                                                             | 否   | 3 个整数的列表，1 或以上 | 随机值      | 每个槽位从上到下所要求的等级，取代随机得出的等级；其附魔也按该等级抽取                                                                                                                            |
| `enchantCosts`                                                              | 否   | 3 个整数的列表，0 或以上 | `[1, 2, 3]` | 每个槽位被选中后拿走的等级                                                                                                                                                                        |
| `lapisCosts`                                                                | 否   | 3 个整数的列表，1 或以上 | `[1, 2, 3]` | 每个槽位被选中后拿走的青金石，必须放在附魔台中                                                                                                                                                    |
| `shelfCap`                                                                  | 否   | 整数，0 或以上           | `15`        | 最多计入多少个书架                                                                                                                                                                                |
| `shelfPower`                                                                | 否   | 0 到 16 的数             | `1`         | 每个书架算作多少，对总数四舍五入                                                                                                                                                                  |
| `keepLapis`                                                                 | 否   | 布尔值                   | `false`     | `true`：放入附魔台的青金石在关闭界面后仍留在台中，显示给下一位打开附魔台的玩家，附魔台被破坏时掉落。另一名玩家在别人已打开时再打开，会发现该槽位是空的。`false`：青金石不会留在台中，与原版相同。 |
| `advancement`                                                               | 否   | `namespace:path`         | 无          | 玩家必须拥有的进度，才能使用这张附魔台。未满足时，附魔点击无效                                                                                                                                    |
| `team`、`notTeam`、`anyTeam`、`tag`、`objective`、`scoreAtLeast`、`scoreOf` | 否   | 与物品 `needs` 的键相同  | 无          | 地位键，与物品的 `needs` 相同。未满足时，附魔点击无效                                                                                                                                             |
| `requires`                                                                  | 否   | 字符串列表               | 无          | 必须全部存在的模组 ID、整合包命名空间或 `config:` 选项，否则跳过该文件                                                                                                                            |

开启 Quark's Matrix Enchanting 后，Quark 自己的附魔台会保留青金石，`keepLapis` 不生效。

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

| 键                    | 必填 | 值                  | 默认值  | 作用                                                                                                                                          |
| --------------------- | ---- | ------------------- | ------- | --------------------------------------------------------------------------------------------------------------------------------------------- |
| `bedSetsSpawn`        | 否   | 布尔值              | `true`  | `true`：在床上睡觉会移动重生点。`false`：在床上睡觉不再移动玩家已有的重生点；床的界面改为显示“设置重生点”按钮。没有有效重生点的玩家仍会获得床 |
| `bedSpawnByDay`       | 否   | 布尔值              | `false` | `true`：白天使用床会把重生点设在那里，除非玩家潜行。`false`：白天使用床不会设置重生点。仅当 `bedSetsSpawn` 为 `false` 时读取                  |
| `sleepShare`          | 否   | 0 到 100 之间的整数 | `100`   | 必须入睡才能跳过夜晚的已计入玩家百分比；`0` 表示只要一人入睡即可                                                                              |
| `sleepLeavesOutBelow` | 否   | 整数 (Y)            | 无      | 站在此 Y 以下的清醒玩家不计入                                                                                                                 |
| `sleepSays`           | 否   | 语言键或文本        | 无      | 有人入睡时发给该维度玩家的文字                                                                                                                |
| `wakeSays`            | 否   | 语言键或文本        | 无      | 夜晚尚未结束时有人离开床时的文字                                                                                                              |
| `morningSays`         | 否   | 语言键或文本        | 无      | 睡觉跳过夜晚时的文字                                                                                                                          |
| `sleepSaysIn`         | 否   | `chat` 或 `bar`     | `chat`  | 三条文字显示的位置：聊天栏或动作栏                                                                                                            |

文字可使用 `%1$s` 玩家名、`%2$s` 入睡的玩家数、`%3$s` 计入的玩家数、`%4$s` 被排除的玩家数；早晨的文字会指出最后入睡的玩家之一。值可以是 RDPL 的现成键（`rdpl.sleep.asleep`、`rdpl.sleep.awake`、`rdpl.sleep.morning`）之一、整合包自己语言文件中的键，或按原样显示的纯文本。

`bedSetsSpawn` 为 `false` 时，床的界面在床不是玩家的重生点时显示“设置重生点”按钮；是重生点时显示蓝色文字；玩家还没有重生点、而这张床将成为重生点时显示红色文字；按钮移动了重生点之后显示绿色文字。用 `/spawnpoint` 设置的重生点算作玩家已有的重生点。`bedSpawnByDay` 开启时，聊天栏会提示重生点已设置。客户端没有 RDPL 的玩家没有按钮，重生点仍留在原处。

环境中的 `rules.sleep` 设为 `false` 后，该维度完全无法睡觉（[环境](06-the-world-1.md#环境)）。

## 方块掉落物

*合成、战利品与交易*

`<namespace>/block_drops/*.json`

文件名可自行决定，只读取文件夹，多个文件会叠加。

原版 1.12 的方块没有战利品表，因此资源包可以为自己的方块增加掉落，却无法改动石头、矿石或其他模组的方块。这项功能可以做到：一条规则指定一个方块，以及玩家采集它时在常规掉落之外、或取代常规掉落的内容。

```json
{
  "block": "minecraft:stone",
  "meta": 0,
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

规则可以代替其掉落物，或与之并列地运行一个脚本。下例运行一个脚本文件并附带一个参数，并加载一个共享的包含文件，不掉落任何自身的物品：

```json
{
  "block": "minecraft:stone",
  "scriptFile": "scripts/deep_stone.js",
  "args": { "tier": 2 },
  "include": ["scripts/common.js"]
}
```

| 键                                                                                                      | 必需         | 值                           | 默认值  | 作用                                                                                                                                               |
| ------------------------------------------------------------------------------------------------------- | ------------ | ---------------------------- | ------- | -------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`                                                                                              | 否           | 字符串列表                   | 无      | 必须存在的模组 ID、整合包命名空间或 `config:` 选项，与任何定义一样                                                                                 |
| `block`                                                                                                 | 是           | 方块 id                      |         | 规则所监视的方块                                                                                                                                   |
| `meta`                                                                                                  | 否           | 整数                         | `-1`    | 仅限该方块的这一元数据；`-1` 表示所有状态                                                                                                          |
| `replace`                                                                                               | 否           | 布尔值                       | `false` | 在掷出这些掉落物之前，是否先丢弃常规掉落物。`true`：丢弃。`false`：保留                                                                            |
| `advancement`                                                                                           | 否           | `namespace:path`             | 无      | 规则只对拥有该进度的玩家生效，因此同一个方块在此之前和之后可以掉落不同的东西                                                                       |
| `team`、`notTeam`、`anyTeam`、`tag`、`objective`、`scoreAtLeast`、`scoreOf`、`dietAtLeast`、`dietCount` | 否           | 与配方锁相同                 | 无      | 破坏方块的玩家需要具备的地位，检查方式与配方锁相同。没有玩家的破坏永远不满足此条件                                                                 |
| `luckAtLeast`、`luckAtMost`                                                                             | 否           | 浮点数                       | 无      | 破坏方块的玩家的幸运属性必须至少（或至多）为此值。没有玩家的破坏永远不满足此条件                                                                   |
| `once`                                                                                                  | 否           | 对象                         | 无      | 让规则对每位玩家只生效一次。`per` 必须为 `player`，`grant` 为某个进度的 id。规则只对尚未拥有该进度的玩家生效，并在规则运行后立即授予该进度。见下文 |
| `runs`                                                                                                  | 否           | 函数 ID                      | 无      | 每次规则生效时运行的函数，以破坏方块的玩家身份运行；若没有玩家破坏，则在方块位置运行。没有任何资源包提供的函数会被记录到日志中                     |
| `where`                                                                                                 | 否           | 对象                         | 无      | `dimensions`、`environments`、`seasons`、`biomes` 和 `structures`，在方块处检查。省略则表示所有地方                                                |
| `when`                                                                                                  | 否           | 对象                         | 无      | 按与卡片 `when` 相同的键判断本次破坏。缺省时不做检查                                                                                               |
| `script`                                                                                                | 否           | 文本                         | 无      | 代替 `scriptFile` 的内联脚本文本，二者不可同时使用。它可以看到 `pos`（方块位置），并同时看到 `drops` 和 `state`。返回 `"cancel"` 会清空掉落物      |
| `scriptFile`                                                                                            | 否           | `scripts/<name>.js`          | 无      | 运行方式与 `script` 相同的脚本文件，代替它使用                                                                                                     |
| `args`                                                                                                  | 否           | 对象                         | 无      | 脚本读取为 `args` 的值。非对象的值会被记录到日志并忽略                                                                                             |
| `include`                                                                                               | 否           | `scripts/<name>.js` 或其列表 | 无      | 先于脚本运行的脚本文件，与脚本处于同一作用域                                                                                                       |
| `drops`                                                                                                 | 否，配合脚本 | 掉落物列表                   |         | 玩家破坏方块时，每一项各自独立掷出                                                                                                                 |

每一项掉落物：

| 键           | 必需                    | 值                          | 默认值   | 作用                                                                                               |
| ------------ | ----------------------- | --------------------------- | -------- | -------------------------------------------------------------------------------------------------- |
| `item`       | 是，除非有 `experience` | 物品 id                     |          | 掉落什么，元数据写作 `minecraft:dye:4`                                                             |
| `experience` | 否                      | 数字或 `low-high`           |          | 取代物品，以经验球形式掉落相应经验，在范围内均匀掷出。`chance` 和 `silkTouch` 的适用方式与物品相同 |
| `count`      | 否                      | 数字或 `low-high`           | `1`      | 掉落多少，在范围内均匀掷出                                                                         |
| `chance`     | 否                      | 浮点数                      | `1.0`    | 掉落发生的概率，`0.05` 即二十次破坏出一次                                                          |
| `fortune`    | 否                      | 整数                        | `0`      | 工具上每一级时运，最多额外增加这么多                                                               |
| `silkTouch`  | 否                      | `either`、`only` 或 `never` | `either` | 掉落是否需要精准采集工具、拒绝精准采集工具，或不在乎                                               |

规则只处理玩家的采集；爆炸、活塞和生物破坏不会掷出任何东西。同一方块的多条规则会全部生效，其中任何一条的 `replace` 都会先清除常规掉落物。

`when` 同样可以包含 `script` 成员。只有脚本、没有掉落物的规则是有效的。脚本在 `runs` 函数之后运行，返回 `"cancel"` 的脚本会清空该次破坏的掉落物。完整的脚本约定见[任意定义中的脚本](09-control-1.md#任意定义中的脚本)。

**`block` 中的标签。** 在矿物词典名前面加上 `#`，例如 `"#oreIron"`，规则就会适用于矿物词典中该名下有物品的每一个方块。带冒号的名字，例如 `"#forge:ores/iron"`，若存在对应的矿物词典名，会被转换为该名。若该名在此版本上没有矿物词典名，或其下没有成员，则会记录日志并忽略此文件。`meta` 仍然适用于符合条件的方块。成员在首次需要该规则时计算，并在每次重新加载后再次计算。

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
  "replant": true,
  "age": 7,
  "advancement": "mypack:farmer"
}
```

| 键                                                                                                      | 必需 | 值           | 默认值                 | 作用                                                                                 |
| ------------------------------------------------------------------------------------------------------- | ---- | ------------ | ---------------------- | ------------------------------------------------------------------------------------ |
| `crops`                                                                                                 | 是   | 方块 ID 列表 |                        | 右键即可收获的作物方块，原版或资源包的均可。没有任何东西注册的方块会被跳过并写入日志 |
| `age`                                                                                                   | 否   | int          | 该方块允许的最大 `age` | 文件内所有作物视为成熟的年龄                                                         |
| `replant`                                                                                               | 否   | boolean      | `true`                 | `true`：作物原地回到年龄 0。`false`：掉落后被移除                                    |
| `advancement`                                                                                           | 否   | 文本         | 无                     | 玩家必须拥有的进度，此文件才会对其生效。没有它时，该文件对所有人生效                 |
| `team`、`notTeam`、`anyTeam`、`tag`、`objective`、`scoreAtLeast`、`scoreOf`、`dietAtLeast`、`dietCount` | 否   | 与配方锁相同 | 无                     | 玩家需要具备的地位，此文件才会对其生效，检查方式与配方锁相同                         |
| `requires`                                                                                              | 否   | 字符串列表   | 无                     | 必须存在的模组 ID、资源包命名空间或 `config:` 选项，与所有定义相同                   |

任何带有整数属性 `age` 的方块都可以列入。未成熟的作物、潜行的玩家、旁观者，以及缺少 `advancement` 或地位的玩家，都仍按普通右键处理。收获时会先触发方块破坏事件，因此领地、区域和脚本都可以拒绝它；它会计入方块统计，并消耗破坏方块的饥饿消耗。掉落物与破坏该作物时相同，会应用手持工具的时运以及“方块掉落”一节的所有规则；若玩家持有该作物的种子物品，重新种植时会从掉落物中取走一颗。村民的 `harvestFarmland` 任务是独立的，不受影响。

## 矿脉连锁挖掘

*合成、战利品与交易*

`<namespace>/veins/*.json`

文件名可自行决定，只读取文件夹，多个文件会叠加。

用镐子挖矿石，通常只会破坏那一个方块。这里的文件会指定一组方块和能一次挖完它们的工具：生存模式下的玩家用主手中的某个工具破坏组内方块时，与它相邻的同类方块也会由近到远一并破坏，直到达到上限。没有文件时一切照旧；想把选择权交给玩家的资源包，可以在 `requires` 中加入 `config:` 条目，做法与“资源包选项”一节相同。

```json
{
  "requires": [],
  "blocks": ["minecraft:coal_ore", { "block": "minecraft:log", "meta": 0 }],
  "tools": ["minecraft:iron_pickaxe", "minecraft:diamond_pickaxe"],
  "limit": 16,
  "hunger": 0.5,
  "advancement": "mypack:found_ore"
}
```

| 键                                                                                                      | 必需 | 值                                                                               | 默认值 | 作用                                                                                   |
| ------------------------------------------------------------------------------------------------------- | ---- | -------------------------------------------------------------------------------- | ------ | -------------------------------------------------------------------------------------- |
| `blocks`                                                                                                | 是   | 方块 ID 列表，写法与硬度分组相同：1.12.2 用 `meta`，1.20.1 及以后用 `properties` |        | 方块组。同一条矿脉只含同一种方块，组内两种不同的方块不会连在一起                       |
| `tools`                                                                                                 | 是   | 物品 ID 列表，1.12.2 中为 `modid:item:meta`                                      |        | 第一个方块被破坏时持在主手中的工具。不存在的物品会被跳过并写入日志                     |
| `limit`                                                                                                 | 否   | int，1 到 256                                                                    | `16`   | 除第一个方块外最多破坏的方块数                                                         |
| `hunger`                                                                                                | 否   | float，0 或更大                                                                  | `0.1`  | 每多破坏一个方块消耗的饥饿点数。1 点相当于 4 点消耗度。第一个方块照常消耗原版的量      |
| `advancement`                                                                                           | 否   | 文本                                                                             | 无     | 玩家必须拥有的进度，该组才对其生效。不填则对所有人生效                                 |
| `team`、`notTeam`、`anyTeam`、`tag`、`objective`、`scoreAtLeast`、`scoreOf`、`dietAtLeast`、`dietCount` | 否   | 与配方锁相同                                                                     | 无     | 玩家需要具备的地位，此组才会对其生效，检查方式与配方锁相同。假玩家永远不会触发连锁挖掘 |
| `requires`                                                                                              | 否   | 字符串列表                                                                       | 无     | 必须存在的模组 ID、资源包命名空间或 `config:` 选项，与所有定义相同                     |

相邻指面、棱或角相接，所以一个方块有 26 个邻居。只在生存模式下生效：创造和旁观模式的玩家仍只破坏一个方块。工具损坏或玩家饱食度降到 0 时停止。每个额外方块都会掉落平常的战利品，会计入手持工具的时运以及“方块掉落”一节的所有规则，并让工具磨损一次。对硬度分组保留的方块不会生效。这只是服务端的资源包数据，客户端无需任何东西。没有任何有效方块或工具的文件会被忽略并写入一行错误日志。

## 下落方块柱

*合成、战利品与交易*

`<namespace>/columns/*.json`

文件名可自行决定，只读取文件夹，多个文件会叠加。

玩家破坏一个方块时，紧贴其上方的、已列出的下落方块（沙砾、沙子）会连续一并被破坏，直到达到上限。每个方块各自触发一次破坏事件，所以领地保护等插件可以阻止它。无论手持什么，方块柱都不会消耗工具耐久，也不受时运、精准采集、熔炼和饥饿影响。

```json
{
  "blocks": ["minecraft:gravel", {"block": "minecraft:sand", "meta": 0}],
  "limit": 256,
  "includeSelf": false,
  "unlessSneaking": false,
  "alternate": {"item": "minecraft:flint", "chance": 0.1},
  "dropRules": true,
  "advancement": "mypack:found_gravel"
}
```

| 键                                                                                                      | 必需 | 值                                                                               | 默认值  | 作用                                                                                                                         |
| ------------------------------------------------------------------------------------------------------- | ---- | -------------------------------------------------------------------------------- | ------- | ---------------------------------------------------------------------------------------------------------------------------- |
| `requires`                                                                                              | 否   | 字符串列表                                                                       | 无      | 必须已加载的模组 ID，与其他地方相同。                                                                                        |
| `blocks`                                                                                                | 是   | 方块 ID 列表，写法与硬度分组相同：1.12.2 用 `meta`，1.20.1 及以后用 `properties` |         | 方块匹配，写法与矿脉连锁挖掘的 `blocks` 相同。                                                                               |
| `limit`                                                                                                 | 否   | int，1 到 256                                                                    | `256`   | 被破坏方块上方最多清除的方块数。                                                                                             |
| `includeSelf`                                                                                           | 否   | bool                                                                             | `false` | `true`：破坏列表中的方块，也会清除其上方的列表方块。`false`：只清除被破坏的方块。                                            |
| `unlessSneaking`                                                                                        | 否   | bool                                                                             | `false` | `true`：潜行的玩家只破坏这一个方块。`false`：潜行不改变破坏的范围。                                                          |
| `alternate`                                                                                             | 否   | 含 `item` 与 `chance`（0 到 1）的对象                                            | 无      | 柱中每个方块在掷骰成功时掉落 `item`，失败时掉落其自身的方块物品。不填则每个方块以时运 0 掉落平常的战利品。                   |
| `dropRules`                                                                                             | 否   | 布尔值                                                                           | `false` | `true` 时，每个柱状方块的掉落物都会经过“方块掉落物”下的每条规则，与作物收获时一样。`false`：这些规则不作用于柱状方块的掉落物 |
| `advancement`                                                                                           | 否   | 文本                                                                             | 无      | 玩家必须拥有的进度，此文件才会对其生效。没有它时，该文件对所有人生效。                                                       |
| `team`、`notTeam`、`anyTeam`、`tag`、`objective`、`scoreAtLeast`、`scoreOf`、`dietAtLeast`、`dietCount` | 否   | 与配方锁相同                                                                     | 无      | 玩家需要具备的地位，此文件才会对其生效，检查方式与配方锁相同。                                                               |

假玩家从不触发方块柱，创造模式的玩家不会获得掉落物。文件会叠加，使用第一个其方块包含被破坏方块上方那个方块的文件。加载时日志写入 `Loaded N falling column group(s)`，而指定了未注册方块或 `alternate` 有误的文件会写入一条错误日志。

## 树叶消失

*合成、战利品与交易*

`<namespace>/leaf_decay/*.json`

文件名可自行决定，只读取文件夹，一个文件写一条规则，多个文件会叠加。

当原木或其他支撑树叶的方块被移除时，周围 4 格内规则所涵盖的树叶会被标记为将要消失，并在 `minTicks` 与 `maxTicks` 之间的随机延迟后安排一次消失刻，而不必等待原版的随机刻。树叶是否真的掉落，随后由原版自身的消失判定决定：仍与原木相连的树叶会保留，玩家放置的树叶则永远不会被触碰。

```json
{
  "blocks": ["minecraft:leaves", "minecraft:leaves2"],
  "tag": ["#treeLeaves"],
  "except": {"blocks": [{"block": "minecraft:leaves2", "meta": 1}]},
  "dimensions": ["overworld"],
  "minTicks": 10,
  "maxTicks": 60
}
```

| 键           | 必需   | 值                                                                               | 默认值   | 作用                                                                                 |
| ------------ | ------ | -------------------------------------------------------------------------------- | -------- | ------------------------------------------------------------------------------------ |
| `requires`   | 否     | 字符串列表                                                                       | 无       | 必须已加载的模组 ID，与其他地方相同。                                                |
| `blocks`     | 三选一 | 方块 ID 列表，写法与硬度分组相同：1.12.2 用 `meta`，1.20.1 及以后用 `properties` |          | 规则涵盖的树叶方块，写法与下落方块柱的 `blocks` 相同。                               |
| `tag`        | 三选一 | 字符串列表                                                                       |          | 以 `#` 开头的矿物词典名称，例如 `#treeLeaves`。也接受方块 ID。名称在首次使用时读取。 |
| `all`        | 三选一 | bool                                                                             | `false`  | `true`：涵盖所有可能消失的树叶方块。`false`：不涵盖它们。                            |
| `except`     | 否     | 含 `blocks` 和 `tag` 的对象                                                      | 无       | 即使上面的键列出了，规则也不涵盖的树叶，写法相同。                                   |
| `dimensions` | 否     | 维度 ID 或名称列表                                                               | 所有维度 | 规则生效的维度，按 ID 或名称填写，例如 `-1` 或 `the_nether`。                        |
| `minTicks`   | 否     | int，1 到 1200                                                                   | `10`     | 树叶消失刻之前的最短延迟。                                                           |
| `maxTicks`   | 否     | int，1 到 1200                                                                   | `60`     | 最长延迟，不能小于 `minTicks`。                                                      |

一条规则至少需要 `blocks`、`tag`、`all` 之一；三者都没有的文件会写入一条错误日志并被忽略，`maxTicks` 小于 `minTicks` 的文件同样如此。按文件顺序，第一条涵盖该树叶与维度且未将其排除的规则决定延迟。只涵盖原版允许消失的树叶，且只在已加载的区块内。重写了 `updateTick` 的模组树叶方块，每次触发会多得到一次刻，而 Dynamic Trees 的树叶永远不会被触碰，即使文件列出了它。这是服务端的数据包内容，客户端无需任何东西；没有文件时不会有额外开销，树叶的行为与现在一样。加载时日志写入 `Loaded N leaf decay rule(s)`，而既没有指定已注册方块也没有指定标签的文件会写入 `Leaf decay <key> names no registered blocks, ignoring it`。

## 树木生长规则

*合成、战利品与交易*

`<namespace>/tree_growth/*.json`

这条规则把逐步生长的树交给并非你的树苗：原版树苗或其他模组的树苗。它与 [树苗](03-blocks-and-items-1.md#树苗) 中 `sapling` 方块的生长键相同，但不注册任何东西。文件名可自行决定，只读取文件夹，多个文件会叠加。

```json
{
  "saplings": ["minecraft:sapling:0", { "block": "minecraft:sapling", "meta": 2 }, "#treeSapling"],
  "chance": 0.2,
  "light": 9,
  "trees": [
    { "vanilla": "minecraft:sapling:2", "weight": 2 },
    { "own": true }
  ],
  "growBy": "chance",
  "bonemeal": "step"
}
```

| 键                 | 必需 | 值                 | 默认值                     | 作用                                                                                                                                                                                                                                                                |
| ------------------ | ---- | ------------------ | -------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `saplings`         | 是   | 一个目标或一个列表 |                            | 规则接受的树苗状态。目标写作 `"minecraft:sapling:0"`（方块，然后 meta）、`{ "block": "minecraft:sapling", "meta": 2 }`，或 `"#treeSapling"`，即矿物词典名称，通过方块的物品及其掉落的 meta 匹配。当两条规则匹配同一状态时，先加载的那条生效，另一条会写一条警告日志 |
| `chance`           | 否   | 0 到 1 之间的数字  | 无：由方块自己的随机刻决定 | 随机刻或生长刻计入的几率，`0.2` 即五分之一。给出时，由 RDPL 而非方块决定树苗的随机刻                                                                                                                                                                                |
| `light`            | 否   | 整数，与树苗相同   | 无：由方块自己的随机刻决定 | 给出时，由 RDPL 而非方块决定树苗的随机刻                                                                                                                                                                                                                            |
| 树苗中的其他生长键 | 否   | 与树苗相同         | 与树苗相同                 | `trees`、`steps`、`blocked`、`growBy`、`stepTicks`、`catchUp`、`catchUpLimit`、`bonemeal`、`bonemealTicks`、`bonemealChecks`、`biomes`、`needsSky`、`needsWater` 和 `waterRange` 在这里的作用与树苗相同                                                             |

不带 `trees` 时，规则只改变它的其他键所改变的内容。除 `saplings` 外没有其他键的规则会写一条警告日志，且不起任何作用。

规则从不读取 `stages`、`soil`、`log`、`leaves`、`height`、`structure` 或 `structures`：这些由方块自己的阶段、存活判定及它自己的树决定。命中你的某个 RDPL `sapling` 方块的规则会被跳过并写一条警告，因为该方块自己的 JSON 就是它的规则。命中的方块若既不能施用骨粉又不接受随机刻，则会被跳过并写一条警告，因为 RDPL 无法让它开始生长。

Dynamic Trees 的树苗始终交给 Dynamic Trees 处理。命中其中一个的规则会被跳过，日志会说明这一点。

按几率和按随机刻生长，需要 randomTickSpeed 大于 0；为 0 时，这类生长都不会发生。在 `time` 规则下，由世界生成或结构放置的树苗只从随机刻开始，因此 randomTickSpeed 为 0 时它会等待，而玩家种下的树苗仍会生长。

## 花朵扩散

*合成、战利品与交易*

`<namespace>/flower_spreads/*.json`

文件名可自行决定，只读取文件夹，多个文件会叠加。

在草上使用骨粉会长出高草以及该生物群系自带的花。此处放一个文件，就会在方块周围额外添加你指定的花，可以来自任意模组，无论玩家还是发射器使用骨粉都生效。原版的生长照常进行，这些花会加在它之上。花永远不会放在骨粉使用者无法放置的位置：拒绝其放置的领地，或 `places` 列表拒绝该花的区域，都会跳过该位置。没有文件则不会有任何变化；若整合包希望由玩家自己选择，就在 `requires` 中加入 `config:` 条目，详见整合包选项。

```json
{
  "on": ["minecraft:grass"],
  "flowers": ["minecraft:red_flower:1", {"block": "minecraft:yellow_flower"}],
  "oreDict": ["flowerCustom"],
  "everyMod": false,
  "radius": 3,
  "count": 4
}
```

| 键         | 必需 | 值                                                                               | 默认值                                                                | 作用                                                                                                                                           |
| ---------- | ---- | -------------------------------------------------------------------------------- | --------------------------------------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires` | 否   | 字符串列表                                                                       | 无                                                                    | 必须已加载的模组 ID，或 `config:` 选项，与其他地方相同。                                                                                       |
| `on`       | 否   | 方块 ID 列表，写法与硬度分组相同：1.12.2 用 `meta`，1.20.1 及以后用 `properties` | `minecraft:grass`（1.12.2），`minecraft:grass_block`（1.20.1 及以后） | 使用骨粉的方块。骨粉能催生的任何方块都可以，例如作物。                                                                                         |
| `flowers`  | 否   | 方块 ID 列表，可带 `meta` 或 `properties`                                        | 无                                                                    | 要放置的花。不带 `meta` 或 `properties` 的方块会放置其任一状态。                                                                               |
| `oreDict`  | 否   | 矿物词典名列表（仅 1.12.2）                                                      | 无                                                                    | 注册在这些矿物词典名下的每个方块都会加入花的列表。                                                                                             |
| `tag`      | 否   | 方块标签列表（1.20.1 及以后）                                                    | 无                                                                    | 这些标签中的每个方块都会加入花的列表。                                                                                                         |
| `everyMod` | 否   | bool                                                                             | `false`                                                               | `true`：加入每个模组的每种花：1.12.2 为每个花方块，1.20.1 及以后为 `minecraft:small_flowers` 标签，但不含凋零玫瑰。`false`：不额外加入每种花。 |
| `radius`   | 否   | int，1 到 8                                                                      | `3`                                                                   | 花可以在方块周围多远的圆形范围内放置。                                                                                                         |
| `count`    | 否   | int，1 到 64                                                                     | `4`                                                                   | 每次使用骨粉最多放置的花数。                                                                                                                   |

花只会放在空气中，位于所用方块地面高度之上一格，或其上下一格的位置，并且只放在该花能够存活的地方，绝不会放在所用方块正上方的方块中。花的列表在每次使用时重新读取，因此其他模组稍后填充的标签和矿物词典名同样生效。文件会叠加，使用第一个 `on` 包含该方块的文件。文件至少需要 `flowers`、`oreDict`、`tag` 或 `everyMod` 之一。加载时日志写入 `Loaded N flower spread rule(s)`；没有注册 `on` 方块或没有花来源的文件会写入错误日志并被忽略。在 1.20.1 及以后，使用 `oreDict` 的文件会写入警告，建议改用 `tag`。这是服务端数据，客户端无需任何内容。

## 搬运

*合成、战利品与交易*

`<namespace>/carries/*.json`

文件名可自行决定，只读取文件夹，多个文件会叠加。

潜行并用空的主手右击，会拿起列表中的方块或生物；潜行时右击方块，会把它放回被点击的那一面。搬运中的方块保留其方块实体数据，搬运中的生物保留其全部实体数据。搬运者以一半速度移动，动作栏会显示正在搬运的东西。所搬之物会保存在玩家数据中，重新连接后保留，死亡后也保留，除非 `onDeath` 另有设定。动作栏文字以完成的文本发送，因此没有安装该模组的客户端同样能读取。

```json
{
  "requires": ["config:enableCarrying"],
  "blocks": ["minecraft:chest", "minecraft:furnace", { "block": "mypack:crate", "meta": 2 }],
  "mobs": ["minecraft:cow", "minecraft:sheep"],
  "advancement": "mypack:strong_back",
  "onDeath": "drop",
  "includeVariants": true
}
```

| 键                                                                                                      | 必需 | 值                        | 默认值  | 作用                                                                                                                                                                                       |
| ------------------------------------------------------------------------------------------------------- | ---- | ------------------------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `advancement`                                                                                           | 否   | 文本                      | 无      | 玩家必须拥有的进度，才能拿起此文件列出的东西。没有它时，该文件对所有人生效                                                                                                                 |
| `team`、`notTeam`、`anyTeam`、`tag`、`objective`、`scoreAtLeast`、`scoreOf`、`dietAtLeast`、`dietCount` | 否   | 与配方锁相同              | 无      | 玩家需要具备的地位才能拿起此文件列出的东西，检查方式与配方锁相同。不具备者会收到常规的拒绝提示                                                                                             |
| `onDeath`                                                                                               | no   | `keep`、`drop`、`release` | `keep`  | 携带者死亡时，携带物会怎样。`keep`：它保留在玩家数据中。`drop`：方块作为物品掉落，生物则被放走。`release`：方块被放在玩家死亡的位置；如果该位置已被占用，则作为物品掉落；生物同样被放走    |
| `blocks`                                                                                                | 否   | 方块 ID 或匹配对象的列表  | 无      | 可以搬运的方块，来自原版或数据包。每个条目的写法与矿脉连锁挖掘的 `blocks` 条目相同：一个 ID、`modid:block:meta`，或带 `block` 和 `meta` 的对象。没有任何东西注册的方块会被跳过并记一行日志 |
| `mobs`                                                                                                  | 否   | 实体 ID 列表              | 无      | 可以搬运的生物，按实体 ID 指定，原版或资源包中的都可以。没有任何东西注册的 ID 会被跳过，并在日志中记一行                                                                                   |
| `includeVariants`                                                                                       | 否   | 布尔值                    | `false` | `true`：本文件中列出的生物同样涵盖以它们为基础的实体变种。`false`：只携带确切 ID 对应的生物                                                                                                |
| `requires`                                                                                              | 否   | 字符串列表                | 无      | 必须存在的模组 ID、资源包命名空间或 `config:` 选项，与所有定义相同                                                                                                                         |

只能写 ID，不能用标签。门、高大的植物和床这类两格结构无法搬运，受保护的方块和硬度低于 0 的方块也不能。拿起生物时，骑乘者会被甩下，拴绳不作特殊处理，搬运者身上不会绘制任何东西。搬运的数据在游戏升级时不会经过数据修复，方块或生物已无法解析的搬运状态会被清除，并在日志中记一行错误。带有存储界面的资源包生物，在潜行时会被拿起，而不是打开界面。

## 成对的门

*合成、战利品与交易*

`<namespace>/paired_doors/*.json`

文件名由你自定，只读取该文件夹，多个文件会叠加生效。

紧挨着另一扇门、且铰链镜像对称的门会一起移动。玩家使用其中一扇门、红石信号改变它、或生物开关它时，另一扇门会随之开关，使双开门的行为像一扇门。没有文件时不会有任何变化；若资源包希望配对由玩家选择，就在 `requires` 中加入 `config:` 条目，见资源包选项。

```json
{
  "requires": [],
  "blocks": ["minecraft:wooden_door", {"block": "mypack:gate_door"}],
  "all": false,
  "unlessSneaking": true,
  "mobs": false
}
```

| 键               | 必需 | 值                                | 默认值  | 作用                                                                                                                                                      |
| ---------------- | ---- | --------------------------------- | ------- | --------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`       | 否   | 字符串列表                        | 无      | 必须存在的模组 id、资源包命名空间或 `config:` 选项，与其他地方相同。                                                                                      |
| `blocks`         | 否   | 方块 ID 列表，或带 `block` 的对象 | 无      | 本规则覆盖的门。只能写 ID：门的元数据只保存朝向和开启状态，不保存种类，因此无法借此挑出某一种门。规则需要 `blocks` 或 `all`，否则会记录一条错误并被忽略。 |
| `all`            | 否   | 布尔值                            | `false` | `true`：所有模组的所有门都计入，无需列表。`false`：只计入列表中的门。                                                                                     |
| `unlessSneaking` | 否   | 布尔值                            | `true`  | `true`：潜行中的玩家只移动他所使用的那扇门。`false`：潜行不产生影响。                                                                                     |
| `mobs`           | 否   | 布尔值                            | `false` | `true`：由生物、命令或其他模组代码改变的门也会移动其配对门。`false`：配对门不移动，保持现有行为。                                                         |

两扇门成对的条件是：配对门紧挨着该门、铰链镜像对称且朝向相同、受同一规则覆盖、处于变化前该门所处的开关状态，并且可以用手以同样方式打开。铁门只与铁门配对，跟随红石和生物，但手动点击从不移动它。任一门上的红石信号会同时移动两扇门；被红石供电的配对门永远不会被它的配对门关上。在 1.12.2 中，所有非玩家点击且非红石的变化都视为生物变化，只有 `mobs` 为 true 时配对门才会跟随。点击只有在玩家依照声明规则可以使用两扇门时才会移动配对门；红石或生物变化只有在两扇门的声明所有者相同时才会移动它。位于 `opens` 列表拒绝该门的区域中的配对门不会被移动，无论是谁改变了第一扇门。配对门被移动时，会先为其位置触发脚本事件 `block_interact`；若脚本取消该事件，配对门保持原状。假玩家从不移动配对门，活板门和栅栏门不包括在内。加载时会记录 `Loaded N paired door rule(s)`，指向未注册方块的文件会记录一行错误并被忽略。1.12.2 没有 `tag` 键；标签从 1.20.1 开始才有。

## 发射器行为

*合成、战利品与交易*

`<namespace>/dispenser_behaviors/*.json`

文件的路径只在日志中指明它，其他地方都不读取它，因此多个文件可以叠加。

决定发射器对某个物品的处理方式。文件包含一个对象或一个对象列表，每个对象对应一个物品。

```json
[
  { "item": "mypack:bomb", "action": "shoot", "entity": "mypack:bomb", "speed": 1.4, "inaccuracy": 2.0 },
  { "item": "mypack:sapling_pod", "action": "place", "block": "minecraft:sapling:1" },
  { "item": "mypack:dust", "action": "none", "requires": ["mypack"] }
]
```

| 键           | 类型    | 默认值         | 作用                                                                                                         |
| ------------ | ------- | -------------- | ------------------------------------------------------------------------------------------------------------ |
| `item`       | 物品 id | 无             | 发射器处理的物品，写作 `namespace:name`。未知物品会在日志中用一行指出文件和 id，并跳过该条目。               |
| `action`     | 文本    | 无             | 下列动作之一。未知的动作会在日志中用一行指出文件，并跳过该条目。                                             |
| `block`      | 方块 id | 物品自身的方块 | 仅用于 `place`。放在发射器前方的方块，写作 `namespace:name` 或 `namespace:name:meta`。未知方块会跳过该条目。 |
| `entity`     | 实体 id | 无             | 仅用于 `shoot`，必填。在发射器前方生成的实体。未知的 id 或未填写，都会跳过该条目。                           |
| `speed`      | 数字    | `1.1`          | 仅用于 `shoot`。实体离开发射器的速度。                                                                       |
| `inaccuracy` | 数字    | `6.0`          | 仅用于 `shoot`。射出的实体可能偏离正前方的程度。`0` 为笔直飞行。                                             |
| `requires`   | 列表    | 无             | 必须全部已加载的资源包 id，该条目才会生效。                                                                  |

| 动作    | 发射器的行为                                                                                                 |
| ------- | ------------------------------------------------------------------------------------------------------------ |
| `drop`  | 吐出一个物品，与原版对没有对应行为的物品的处理方式相同。                                                     |
| `place` | 若正前方的位置可以被替换（例如空气），就在那里放下该方块，并消耗一个物品。否则掉落该物品。                   |
| `shoot` | 在正前方生成该实体，沿发射器所朝的方向移动，并消耗一个物品。                                                 |
| `fluid` | 在正前方放置该物品所含的流体，如同满桶，并把空容器留在格子中。若没有流体，或没有可替换的位置，则掉落该物品。 |
| `none`  | 什么也不做，并保留该物品栈。发射器会播放失败的点击声。                                                       |

该条目会替换物品原有的行为，包括资源包物品自身的行为。每次重载都会先恢复游戏原本的行为，因此移除该文件后会恢复原样。

## 活塞转换

*合成、战利品与交易*

`<namespace>/piston_conversions/*.json`

文件的路径只在日志中指明它，其他地方都不读取它，因此多个文件可以叠加。

将方块转换为另一种方块：当活塞推动它时，方块移动一格，并以新方块的形式落下。文件包含一个对象或一个对象列表，每个对象对应一种方块。

```json
[
  { "block": "minecraft:cobblestone", "becomes": "minecraft:stone" },
  { "block": "minecraft:stone:1", "becomes": "minecraft:stone:2" },
  { "block": "mypack:raw_clay", "becomes": "mypack:pressed_clay", "requires": ["mypack"] }
]
```

| 键         | 类型    | 默认值 | 作用                                                                                                                                   |
| ---------- | ------- | ------ | -------------------------------------------------------------------------------------------------------------------------------------- |
| `block`    | 方块 id | 无     | 被推动时会转换的方块。`namespace:name` 涵盖该方块的所有类型；`namespace:name:meta` 只涵盖该 meta。未知方块会记入日志一行并跳过该条目。 |
| `becomes`  | 方块 id | 无     | 方块落下后变成的方块，写作 `namespace:name` 或 `namespace:name:meta`。必填；未知方块或未填写，会记入日志一行并跳过该条目。             |
| `requires` | 列表    | 无     | 必须全部已加载的资源包 id，该条目才会生效。                                                                                            |

只有推动才会转换：粘性活塞拉回方块时，方块保持原样。带 meta 的规则优先于整个方块的规则；若两个条目指定了同一个方块，则后读取的那个生效。被活塞破坏而非移动的方块（例如花）以及活塞推动的物品不会被转换。方块在移动过程中就会显示新外观，在推动过程中保存的世界会保留新方块。在没有该资源包的服务器上，玩家会看到旧方块移动，落地后才变为新方块。每次重载都从零规则开始，因此移除该文件后转换即停止。加载时会记录 `Loaded N piston conversion(s)`。

## 世界中的物品转换

*合成、战利品与交易*

`<namespace>/item_in_fluid/*.json`、`<namespace>/burn_conversions/*.json`

文件的路径只在日志中指明它，其他地方都不读取它，因此多个文件可以叠加。

掉落物在流体中停留一段时间后，或被点燃的那一刻，会变成另一种物品。每个文件包含一条转换。

`item_in_fluid` 文件：

```json
{ "item": "minecraft:sand", "fluid": "water", "becomes": { "item": "minecraft:clay_ball", "count": 2 }, "ticks": 40 }
```

`burn_conversions` 文件：

```json
{ "item": "minecraft:log:*", "becomes": { "item": "minecraft:coal:1" }, "requires": ["mypack"] }
```

| 键         | 类型     | 默认值 | 作用                                                                                                                                                                       |
| ---------- | -------- | ------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `item`     | 物品 id  | 无     | 会被转换的掉落物，写作 `namespace:name`、`namespace:name:meta`，或用 `namespace:name:*` 表示所有 meta。未知物品会在日志中用一行指出文件和 id，并跳过该文件。               |
| `fluid`    | 流体名称 | 无     | 仅用于 `item_in_fluid`，必填。物品必须躺在其中的流体：`water`、`lava`、Forge 流体的名称或其方块的 id。静止流体与流动流体都算。与任何可放置流体都不匹配的名称会跳过该文件。 |
| `ticks`    | 数字     | `20`   | 仅用于 `item_in_fluid`。物品必须在流体中停留的游戏刻数（每秒 20 刻）。离开流体后计数重新开始。                                                                             |
| `becomes`  | 对象     | 无     | 必填。物品转换成的结果，使用下列键。                                                                                                                                       |
| `requires` | 列表     | 无     | 必须全部已加载的资源包 id，该文件才会生效。                                                                                                                                |

| `becomes` 的键 | 类型    | 默认值 | 作用                                                                                      |
| -------------- | ------- | ------ | ----------------------------------------------------------------------------------------- |
| `item`         | 物品 id | 无     | 结果物品，写作 `namespace:name` 或 `namespace:name:meta`，如需 NBT 则在其后用花括号写出。 |
| `count`        | 数字    | `1`    | 每个输入物品产出的结果数量。                                                              |

掉落物栈中的每个物品都会转换：`count` 为 2 时，16 个沙子会得到 32 个黏土球。结果会占据掉落物原来的位置，放不进一个堆叠的部分会作为更多的堆叠落在旁边。当两个文件转换同一种物品（在同一种流体中）时，先读取的那个生效。

燃烧转换会在任何火焰伤害下发生：岩浆、火方块、燃烧的流体，或已经着火的物品。结果物品不会燃烧，它会安然躺在岩浆或火中，直到被拾取、消失，或所在区块被卸载；之后它会像其他物品一样燃烧。火无法伤害的物品（带有 `fireResistant` 的物品）只会在火方块中转换，因为岩浆永远不会伤害它。

岩浆会在两刻内摧毁物品，因此针对 `lava` 的 `item_in_fluid` 文件需要 `ticks` 为 1，或输入物品带有 `fireResistant`，否则应改用燃烧转换。

在流体中所花的时间不会被保存：若物品在转换前所在区块被卸载，它会重新开始计时。两个文件夹在每次重载时都会重新读取。

## 爆炸转换

*合成、战利品与交易*

`<namespace>/explosion_conversions/*.json`

文件的路径只在日志中指明它，其他地方都不读取它，因此多个文件可以叠加。

当爆炸波及某个方块或掉落物时，将其转换为另一种东西。文件包含一个对象或一个对象列表，每个对象带有 `block` 或 `item` 之一。

```json
[
  { "block": "minecraft:stone", "becomes": "minecraft:cobblestone" },
  { "block": "minecraft:stone:1", "becomes": "minecraft:stone:2" },
  { "item": "minecraft:iron_ore", "becomes": { "item": "minecraft:iron_ingot", "count": 2 }, "requires": ["mypack"] }
]
```

| 键         | 类型           | 默认值 | 作用                                                                                                                                                                 |
| ---------- | -------------- | ------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `block`    | 方块 id        | 无     | 爆炸原本会破坏的方块。`namespace:name` 涵盖该方块的所有类型；`namespace:name:meta` 只涵盖该 meta。未知方块会记入日志一行并跳过该条目。`block` 与 `item` 只能二选一。 |
| `item`     | 物品 id        | 无     | 爆炸会波及的掉落物，写作 `namespace:name`、`namespace:name:meta`，或用 `namespace:name:*` 表示所有 meta。未知物品会记入日志一行并跳过该条目。                        |
| `becomes`  | 方块 id 或对象 | 无     | 必填。对于 `block`，为留在原位的方块，写作 `namespace:name` 或 `namespace:name:meta`。对于 `item`，则为使用下列键的对象。                                            |
| `requires` | 列表           | 无     | 必须全部已加载的资源包 id，该条目才会生效。                                                                                                                          |

| `becomes` 的键 | 类型    | 默认值 | 作用                                                                                      |
| -------------- | ------- | ------ | ----------------------------------------------------------------------------------------- |
| `item`         | 物品 id | 无     | 结果物品，写作 `namespace:name` 或 `namespace:name:meta`，如需 NBT 则在其后用花括号写出。 |
| `count`        | 数字    | `1`    | 每个输入物品产出的结果数量。                                                              |

被转换的方块不会被破坏，也不会掉落任何东西：它直接变成新方块留在原处。带 meta 的规则优先于整个方块的规则；若两个条目指定了同一个方块，则后读取的那个生效。被转换的物品会占据掉落物原来的位置，爆炸也不会伤害它。掉落物栈中的每个物品都会转换，放不进一个堆叠的部分会作为更多的堆叠落在旁边。当两个条目指定了同一个物品时，先读取的那个生效。只有服务器上的爆炸才会转换。每次重载都从零规则开始，因此移除文件后转换即停止。加载时会记录 `Loaded N explosion conversion(s)`。

---

## 战利品注入

*合成、战利品与交易*

`<namespace>/loot_injections/*.json`

此目录下的文件会向已有的战利品表（原版或模组的）添加战利品池，而不像 `loot_tables/` 中的文件那样替换整张表。文件名可自行决定，只读取文件夹，多个文件会叠加。注入的战利品池会在[战利品移除](#战利品移除)执行之后添加，因此移除永远不会将其取出。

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

| 键           | 必需                      | 值                 | 默认值 | 作用                                                                                                                                                                                                                                                              |
| ------------ | ------------------------- | ------------------ | ------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`   | 否                        | 字符串列表         | 无     | 必须存在的模组 ID、整合包命名空间或 `config:` 选项，与任何定义一样                                                                                                                                                                                                |
| `target`     | 是，除非给出 `targetType` | 字符串或字符串列表 | 无     | 该文件添加到的战利品表。每个词可以是战利品表 ID（只写名称时会补上 `minecraft:`）、`@命名空间`（该命名空间的每张表），或 `/正则/`，须与完整的 `命名空间:路径` 匹配                                                                                                 |
| `targetType` | 是，除非给出 `target`     | 字符串             | 无     | 按种类缩小范围：`chest`（`chests/`）、`block`（`blocks/`）、`entity`（`entities/`）或 `fishing`（`gameplay/fishing`）。与 `target` 同时给出时，两者都须匹配。`gift`、`barter` 和 `archaeology` 可以接受，但在此版本上不匹配任何表，并给出警告。其他值会忽略该文件 |
| `pools`      | 是                        | 战利品池对象的列表 | 无     | 普通的战利品表池，写法与 `loot_tables/` 中的文件相同。每个池都会添加到该文件所针对的每张表中。为每个注入的池指定独立的 `name`，名称已存在于表中的池会被记录并跳过                                                                                                 |
| `where`      | 否                        | 对象               | 无     | `dimensions`、`environments`、`seasons`、`biomes` 和 `structures`。会作为条件添加到该文件的每个池中，使池只在那里抽取。省略则表示所有地方                                                                                                                         |

- 在配置中把 `lootInjections` 设为 `false` 即可关闭此目录。战利品表属于服务端数据，因此只需服务端即可。
- `target` 和 `targetType` 键在[战利品移除](#战利品移除)中的作用相同。

## 战利品移除

*合成、战利品与交易*

`<namespace>/loot_removals/*.json`

此目录下的文件会编辑已有的战利品表（原版或模组的）：移除条目、改动条目的权重、数量或物品、调整战利品池，或清空该表，且不像 `loot_tables/` 中的文件那样替换整张表。一个文件可以通过 `target` 和 `targetType` 指定多张表（与[战利品注入](#战利品注入)中的键相同），同一张表的多个文件都会生效。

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

| 键           | 值                                                     | 作用                                                                                                                                                                                 |
| ------------ | ------------------------------------------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `requires`   | 字符串列表                                             | 必须存在的模组 ID、整合包命名空间或 `config:` 选项，与任何定义一样                                                                                                                   |
| `target`     | 字符串或字符串列表                                     | 该文件编辑的战利品表：战利品表 ID（只写名称时会补上 `minecraft:`）、`@命名空间`（该命名空间的每张表），或 `/正则/`，须与完整的 `命名空间:路径` 匹配。除非给出 `targetType`，否则必需 |
| `targetType` | 字符串                                                 | `chest`、`block`、`entity` 或 `fishing`：只匹配该类战利品表。与 `target` 同时给出时，两者都须匹配。`gift`、`barter` 和 `archaeology` 在此版本上不匹配任何表。其他值会忽略该文件      |
| `clear`      | 布尔值，默认 `false`                                   | `true`：移除所有战利品池。表保持为空，其他键全部被忽略。`false`：战利品池按原样保留。                                                                                                |
| `entries`    | `{pool, entry}` 或 `{pool, item 或 entry, set}` 的数组 | `{pool, entry}` 从名为 `pool` 的战利品池中移除名为 `entry` 的条目。带 `set` 的对象则改为编辑条目，见下文                                                                             |
| `items`      | 物品 ID 或物品对象的数组                               | 从所有战利品池中移除该物品的每个条目。物品对象会更精确地测试物品，见下文。                                                                                                           |
| `pools`      | 对象的数组                                             | 原地修改战利品池，见下文。                                                                                                                                                           |
| `replace`    | 对象，物品 ID 到物品 ID                                | 第一个物品的每个物品条目（在所有战利品池中）都改为第二个物品。权重、品质、函数、条件和条目名称保持不变。                                                                             |

`items` 对象可使用以下键，测试不到任何一项的条目会被忽略：

| 键                     | 值                 | 测试内容                                                            |
| ---------------------- | ------------------ | ------------------------------------------------------------------- |
| `id`                   | 物品 ID            | 物品就是该物品                                                      |
| `enchanted`、`damaged` | 布尔值             | 堆叠是否附魔或受损                                                  |
| `nbt` 或 `component`   | 对象或 NBT 字符串  | 堆叠带有这些标签。在此版本上两个键的含义相同，同时给出则忽略该条目  |
| `allOf`、`anyOf`       | 非空的物品形式列表 | 全部，或至少一个物品形式匹配。物品形式为物品 ID，或带有这些键的对象 |
| `not`                  | 一个物品形式       | 该物品形式不匹配                                                    |

带 `set` 的 `entries` 对象会改动找到的条目，且不移除任何东西。它须恰好有 `item`（该物品的每个物品条目）或 `entry`（该名称的条目）之一，`pool` 可选，省略则表示所有战利品池：

| 键（在 `set` 内） | 值                        | 作用                                                                      |
| ----------------- | ------------------------- | ------------------------------------------------------------------------- |
| `weight`          | 整数，0 到 1000000        | 条目的权重                                                                |
| `quality`         | 整数，-1000000 到 1000000 | 条目的品质                                                                |
| `count`           | 数字或 `{min, max}`       | 在条目自带函数之后添加的 `set_count` 函数。非物品条目会忽略它，并给出警告 |

`pools` 对象需要 `pool`，以及至少一个其他键：

| 键           | 值                  | 作用                                        |
| ------------ | ------------------- | ------------------------------------------- |
| `pool`       | 战利品池名称        | 要修改的战利品池，查找方式与 `entries` 相同 |
| `rolls`      | 数字或 `{min, max}` | 替换该池的抽取次数                          |
| `bonusRolls` | 数字或 `{min, max}` | 替换该池的额外抽取次数                      |
| `conditions` | 战利品条件的列表    | 替换该池的每个条件，因此 `[]` 使其没有条件  |
| `functions`  | 战利品函数的列表    | 添加到该池每个物品条目的函数之后            |

- `pool` 先按战利品池的名称匹配。若没有池使用该名称，`main` 指第一个池，`pool<N>` 指索引为 N 的池（从 0 计数）。
- `entry` 是条目的名称，除非战利品表设置了 `entryName`，否则即其物品 ID。
- 普通的 `items` 物品 ID 会忽略条目的函数，因此不论该条目会给出多少数量、损伤或 NBT，都会被移除。测试 `enchanted`、`damaged` 或 `nbt` 的 `items` 对象只能根据战利品表所掷出的堆叠来判断，因此它会从表给出的堆叠中移除相符的堆叠，而不是移除该条目。
- 同一文件中的顺序为：`entries` 移除、`items`、`replace`、带 `set` 的 `entries`，然后是 `pools`。
- 移除在 `loot_injections` 之前执行，所以被注入的池永远不会被移除。RDPL 之后再向表中添加内容的模组会保留它添加的部分。
- 没有匹配到的池、条目或物品会在 `rdpl.log` 中给出警告，因此移除某个模组后整合包仍能正常工作。
- 配置中把 `lootRemovals` 设为 `false` 即可关闭该功能。战利品表属于服务端数据，因此只需服务端即可。
- 若想按生物穿戴或手持的物品，从该生物的掉落中移除物品，请使用[生物掉落](#生物掉落)：装备不经过战利品表掉落，因此这里的 `items` 够不到它。

## 现代战利品表名称

*合成、战利品与交易*

为较新版本的 Minecraft 编写的战利品表会使用 1.12.2 没有的名称。RDPL 注册了其中九个，因此这样的表，或 `loot_tables/`、`loot_injections/` 或 `loot_removals/` 文件中的池，都会按原样读取。这些名称按较新版本的用法使用：条件用 `condition`，条目用 `type`，函数用 `function`，实体属性写在 `entity_properties` 之内。

```json
{
  "pools": [
    {
      "name": "mypack_rain_only",
      "rolls": 1,
      "conditions": [
        { "condition": "any_of", "terms": [
          { "condition": "weather_check", "raining": true },
          { "condition": "inverted", "term": { "condition": "time_check", "value": { "min": 0, "max": 12000 }, "period": 24000 } }
        ] },
        { "condition": "location_check", "offsetY": 1, "predicate": { "light": { "light": { "min": 0, "max": 7 } } } },
        { "condition": "entity_properties", "entity": "this", "properties": { "distance": { "horizontal": { "min": 0, "max": 20 } }, "slots": { "weapon.mainhand": { "item": "minecraft:bow" } } } }
      ],
      "entries": [
        { "type": "minecraft:alternatives", "children": [
          { "type": "item", "name": "mypack:rain_drop", "conditions": [ { "condition": "weather_check", "thundering": true } ] },
          { "type": "item", "name": "mypack:turnip",
            "functions": [ { "function": "toggle_tooltips", "toggles": { "minecraft:enchantments": false } } ] }
        ] }
      ]
    }
  ]
}
```

条件：

| 名称             | 键                                           | 值                        | 作用                                                                                                                                                                                                                                                                         |
| ---------------- | -------------------------------------------- | ------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `any_of`         | `terms`                                      | 条件的列表                | 至少满足一个子条件时满足                                                                                                                                                                                                                                                     |
| `all_of`         | `terms`                                      | 条件的列表                | 每个子条件都满足时满足                                                                                                                                                                                                                                                       |
| `inverted`       | `term`                                       | 一个条件                  | 子条件不满足时满足                                                                                                                                                                                                                                                           |
| `weather_check`  | `raining`、`thundering`                      | 各为布尔值，两者都可省略  | 世界的雨和雷与给定值相符时满足。省略的键不检查                                                                                                                                                                                                                               |
| `time_check`     | `value`、`period`                            | 数字或 `{min, max}`；整数 | 世界时间在 `value` 之内时满足。`period` 大于 0 时，先将时间对该周期取模，因此 `24000` 得到一天中的时刻                                                                                                                                                                       |
| `location_check` | `offsetX`、`offsetY`、`offsetZ`、`predicate` | 整数，默认 `0`；对象      | 检查被掠夺实体所在位置（没有则为击杀者所在位置）的方块，并按偏移量移动。二者都没有时永不满足。`predicate.light.light` 是方块光照等级须处于其中的数字或 `{min, max}`，`predicate.fluid.fluids` 是流体名称的列表，方块须含其中之一。`predicate` 的其他成员会被忽略，并给出警告 |

写在 `entity_properties` 条件的 `properties` 之内的实体属性：

| 名称       | 值                                                | 作用                                                                                                       |
| ---------- | ------------------------------------------------- | ---------------------------------------------------------------------------------------------------------- |
| `distance` | 含 `x`、`y`、`z`、`horizontal`、`absolute` 的对象 | 被掠夺实体与被测试实体之间的距离符合时满足。战利品表没有被掠夺实体时永不满足                               |
| `slots`    | 槽位名称到物品谓词的对象                          | 对于给出的每个名称，该名称的至少一个槽位须持有符合谓词的物品时满足。未知的槽位名称会导致该战利品表读取失败 |

槽位名称有 `weapon`（与 `weapon.mainhand` 相同）、`weapon.mainhand`、`weapon.offhand`、`weapon.*`、`armor.head`、`armor.chest`、`armor.legs`、`armor.feet`、`armor.*`、`hotbar.0` 至 `hotbar.8`、`inventory.0` 至 `inventory.26`、`enderchest.0` 至 `enderchest.26`、`villager.0` 至 `villager.7`、`horse.saddle` 和 `horse.0` 至 `horse.14`。以 `*` 结尾的名称（`hotbar.*`、`inventory.*`、`enderchest.*`、`villager.*`、`horse.*`）表示该组中的任意槽位。

以 `type` 书写的条目，可带或不带 `minecraft:`：

| 名称           | 键                                                         | 作用                                                   |
| -------------- | ---------------------------------------------------------- | ------------------------------------------------------ |
| `alternatives` | `children`、`conditions`、`weight`、`quality`、`entryName` | 提供第一个条件满足的子条目，之后的子条目都不再提供     |
| `sequence`     | `children`、`conditions`、`weight`、`quality`、`entryName` | 按顺序提供子条目，直到遇到第一个条件不满足的子条目为止 |
| `group`        | `children`、`conditions`、`weight`、`quality`、`entryName` | 提供每个条件都满足的子条目                             |

复合条目所提供的内容与其他条目一样，由战利品池抽取：每次抽取选一个，按权重从所有提供的条目中挑选。`weight` 默认为 `1`，`quality` 默认为 `0`。条目自身的 `conditions` 须先满足，子条目也可以是复合条目。

函数：

| 名称              | 键        | 值                         | 作用                                                                                                                                                                                                                                                                                                                                                                                                      |
| ----------------- | --------- | -------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `toggle_tooltips` | `toggles` | 工具提示 ID 到布尔值的对象 | `true` 显示物品工具提示的该部分，`false` 则将其隐藏，方法是改变物品的 `HideFlags`。ID 有 `minecraft:enchantments`、`minecraft:attribute_modifiers`、`minecraft:unbreakable`、`minecraft:can_destroy`、`minecraft:can_place_on`，以及 `minecraft:stored_enchantments`、`minecraft:dyed_color`、`minecraft:potion_contents`、`minecraft:jukebox_playable`，后几项共用一个标志。其他 ID 会被忽略，并给出警告 |

## 繁殖食物

*动物*

`<namespace>/breeding/*.json`

文件名由你决定，只读取该文件夹，多个文件会叠加。

```json
{
  "breeding": [
    { "entity": "minecraft:pig", "items": ["mypack:turnip"] },
    { "entity": "minecraft:chicken", "items": ["mypack:corn_kernel", "mypack:rye:0"], "temptSpeed": 1.2 }
  ]
}
```

| 键           | 必需 | 值           | 默认值 | 作用                                       |
| ------------ | ---- | ------------ | ------ | ------------------------------------------ |
| `entity`     | 是   | 实体注册名   | 无     | 动物，按其准确的注册名匹配，子类不会被匹配 |
| `items`      | 是   | 物品名称列表 | 无     | 食物。物品名称可以以 `:meta` 结尾          |
| `temptSpeed` | 否   | 数字         | `1.0`  | 动物跟随手持其中一种物品的玩家的速度       |

这些食物会追加到动物原本接受的食物之中。它们以动物自身食物的方式喂养动物：右键会让成年动物进入发情状态，并加快幼年动物的成长。马、驴、骡和羊驼必须已被驯服且已成年，与金胡萝卜相同，并且这些食物不会治疗小马，也不会让它成长。已会追随自身食物的动物（猪、鸡、牛、羊、哞菇、兔子、豹猫）也会追随手持这些物品的玩家，速度为 `temptSpeed`；其他动物不会因此开始追随。模组动物若其自身的类没有自行决定食物，则按其 ID 生效。

## 生物掉落

*合成、战利品与交易*

`<namespace>/mob_drops/*.json`

文件名可自行选择，只读取文件夹，多个文件会叠加生效。文件会在指定生物死亡时，从其掉落物中移除指定的物品，并添加物品堆，无论掉落来自战利品表还是穿戴、手持的装备。规则可以取决于击杀者手持的物品、杀死生物的伤害类型，以及该生物是否已经掉落过某件物品。没有文件时，不会移除或添加任何内容。

```json
{
  "entities": ["minecraft:skeleton", "minecraft:stray", "#water_creature", "team:Red", "tag:boss"],
  "includeVariants": false,
  "strip": ["minecraft:stone_sword", "minecraft:bow"],
  "stripTagged": false,
  "adds": [
    { "item": "minecraft:skull:0", "count": 1, "chance": 1.0, "killerHolds": ["mypack:blade", "mypack:blade2"], "damageTypes": ["fireworks"] }
  ]
}
```

添加项也可以依赖击杀的玩家，并随抢夺（Looting）等级增长：

```json
{
  "entities": ["minecraft:zombie"],
  "ranks": ["mypack:elite"],
  "where": { "dimensions": ["overworld"] },
  "adds": [
    { "item": "mypack:coin", "count": 1, "looting": 1, "playerOnly": true, "advancement": "mypack:knight", "tag": "guard", "killerWears": ["mypack:helm"], "runs": "mypack:paid" }
  ]
}
```

第二个文件让凋灵骷髅在尚未掉落头颅时才掉落专属头颅：

```json
{
  "entities": ["minecraft:wither_skeleton"],
  "strip": ["minecraft:stone_sword", "minecraft:bow"],
  "adds": [
    { "item": "minecraft:skull:1", "killerHolds": ["mypack:blade", "mypack:blade2"], "damageTypes": ["fireworks"], "unlessDropped": ["minecraft:skull:1"] },
    { "item": "mypack:fragment", "chance": 1.0, "unlessDropped": ["minecraft:skull:1"] }
  ]
}
```

文件也可以把一种掉落物换成另一种，添加项还可以依赖已经存在的掉落物、给予经验，或要求击杀者的幸运值：

```json
{
  "entities": ["minecraft:skeleton"],
  "replace": { "minecraft:bone": "mypack:old_bone", "minecraft:arrow:0": "mypack:flint_arrow" },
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

| 键                                                                                                             | 必填                    | 值                                                   | 默认值  | 作用                                                                                                                                                                                                            |
| -------------------------------------------------------------------------------------------------------------- | ----------------------- | ---------------------------------------------------- | ------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`                                                                                                     | 否                      | 字符串列表                                           | 无      | 必须存在的模组 ID、整合包命名空间或 `config:` 选项，与任何定义一样                                                                                                                                              |
| `entities`                                                                                                     | 是                      | 实体名称、种类、团队或标签的列表                     | 无      | 文件适用的生物，原版或任意模组的均可：ID；种类（`#monster`、`#creature`、`#ambient`、`#water_creature`，或 `#skeleton` 表示所有骷髅）；`team:<team>`，即计分板团队的成员；`tag:<tag>`，即带有该命令标签的实体。 |
| `includeVariants`                                                                                              | 否                      | 布尔值                                               | `false` | `true`：实体变种也算作其所基于的实体，因此 `minecraft:zombie` 的变种会采用为僵尸列出的规则。`false`：只有精确的 ID 才算                                                                                         |
| `strip`                                                                                                        | 否                      | 物品 ID 列表（`id:meta`），或 `#` 加矿物词典名称     | 无      | 从这些生物的掉落中移除                                                                                                                                                                                          |
| `stripTagged`                                                                                                  | 否                      | 布尔值                                               | `false` | `true`：带有除耐久外 NBT 的物品堆（附魔、命名等）会像 `strip` 一样从掉落物中移除。`false`：会保留                                                                                                               |
| `replace`                                                                                                      | 否                      | 对象，物品到物品                                     | 无      | 掉落物中第一个物品（`id` 或 `id:meta`；省略 meta 时匹配任意 meta）变为第二个物品，并保留其数量。若新物品有子类型，掉落物的 meta 也会保留。在 `strip` 之后、`adds` 之前运行。只含 `replace` 的文件同样有效       |
| `except`                                                                                                       | 否                      | 实体名称、种类、团队或标签的列表                     | 无      | 即使 `entities` 包含也不受此文件影响的生物，写法与 `entities` 相同                                                                                                                                              |
| `adds`                                                                                                         | 否                      | 对象列表                                             | 无      | 按顺序添加到掉落物中的物品堆                                                                                                                                                                                    |
| `adds[].item`                                                                                                  | 是，除非有 `experience` | 物品 ID，`id:meta`                                   | 无      | 要添加的物品                                                                                                                                                                                                    |
| `adds[].count`                                                                                                 | 否                      | 整数，或 `{min, max}`                                | `1`     | 物品堆数量                                                                                                                                                                                                      |
| `adds[].chance`                                                                                                | 否                      | 0 到 1 之间的小数                                    | `1.0`   | 每次击杀抽取一次                                                                                                                                                                                                |
| `adds[].killerHolds`                                                                                           | 否                      | 物品 ID 列表，或 `#` 加矿物词典名称                  | 无      | 击杀者主手持有其中之一                                                                                                                                                                                          |
| `adds[].damageTypes`                                                                                           | 否                      | 伤害来源名称列表                                     | 无      | 杀死生物的伤害为其中之一。烟花伤害为 `fireworks`，瞬间伤害和亡灵的瞬间治疗为 `magic`                                                                                                                            |
| `adds[].requireAll`                                                                                            | 否                      | 布尔值                                               | `false` | 为 `false` 时，`killerHolds` 或 `damageTypes` 满足其一即可；为 `true` 时两者都必须满足。两者都未设置时始终适用                                                                                                  |
| `adds[].unlessDropped`                                                                                         | 否                      | 物品 ID 列表（`id:meta`；省略 meta 时匹配任意 meta） | 无      | 若掉落物（包括之前的添加）中已有其中之一，则跳过该添加                                                                                                                                                          |
| `adds[].ifDropped`                                                                                             | 否                      | 物品 ID 列表（`id:meta`；省略 meta 时匹配任意 meta） | 无      | 只有掉落物（包括之前的添加）中至少已有其中之一时，添加项才生效                                                                                                                                                  |
| `adds[].experience`                                                                                            | 否                      | 数字或 `low-high`                                    | 无      | 添加项生效时，在生物处生成经验球，在范围内均匀掷出。若没有 `item`，添加项只给予经验。`chance`、击杀条件和 `runs` 的适用方式与物品相同。`count` 和 `looting` 只改变物品                                          |
| `when`                                                                                                         | 否                      | 对象                                                 | 无      | 在生物所在处判断生物：世界键与 `where` 相同，另加 `script`，它将生物视为 `entity`。需要玩家的键，如 `advancement` 或声望，不对生物检查。未满足的生物会被该文件跳过                                              |
| `ranks`                                                                                                        | 否                      | 等级名称列表                                         | 任意    | 文件只适用于这些[等级](05-creatures-and-hazards-1.md#生物等级)之一的生物。省略则表示所有生物，无论是否有等级                                                                                                    |
| `where`                                                                                                        | 否                      | 对象                                                 | 无      | `dimensions`、`environments`、`seasons`、`biomes` 和 `structures`，在生物处检查。省略则表示所有地方。在添加项中也可使用                                                                                         |
| `adds[].killerWears`                                                                                           | 否                      | 物品 ID 列表，或 `#` 矿物词典名                      | 无      | 击杀者（玩家）在护甲栏或 Baubles 栏位中穿戴其中之一。与 `killerHolds` 叠加：两者都必须满足                                                                                                                      |
| `adds[].advancement`                                                                                           | 否                      | `namespace:path`                                     | 无      | 只有玩家击杀了该生物并拥有此进度时，添加项才生效                                                                                                                                                                |
| `adds[].team`、`notTeam`、`anyTeam`、`tag`、`objective`、`scoreAtLeast`、`scoreOf`、`dietAtLeast`、`dietCount` | 否                      | 与配方锁相同                                         | 无      | 击杀的玩家需要具备的地位，检查方式与配方锁相同。非玩家的击杀永远不满足此条件                                                                                                                                    |
| `adds[].luckAtLeast`、`luckAtMost`                                                                             | 否                      | 浮点数                                               | 无      | 击杀的玩家的幸运属性必须至少（或至多）为此值。非玩家的击杀永远不满足此条件                                                                                                                                      |
| `adds[].runs`                                                                                                  | 否                      | 函数 ID                                              | 无      | 每次添加项生效时运行的函数，以击杀的玩家身份运行；若没有玩家击杀，则在生物处运行                                                                                                                                |
| `adds[].script`                                                                                                | 否                      | 文本                                                 | 无      | 代替 `adds[].scriptFile` 的内联脚本文本，二者不可同时使用。它将生物视为 `entity`，并同时看到 `drops`。返回 `"cancel"` 会清空该生物的掉落物                                                                      |
| `adds[].scriptFile`                                                                                            | 否                      | `scripts/<name>.js`                                  | 无      | 运行方式与 `adds[].script` 相同的脚本文件，代替它使用                                                                                                                                                           |
| `adds[].args`                                                                                                  | 否                      | 对象                                                 | 无      | 脚本读取为 `args` 的值。非对象的值会被记录到日志并忽略                                                                                                                                                          |
| `adds[].include`                                                                                               | 否                      | `scripts/<name>.js` 或其列表                         | 无      | 先于脚本运行的脚本文件，与脚本处于同一作用域                                                                                                                                                                    |
| `adds[].looting`                                                                                               | 否                      | 整数                                                 | `0`     | 击杀者武器上每一级抢夺附加的额外物品数量                                                                                                                                                                        |
| `adds[].playerOnly`                                                                                            | 否                      | 布尔值                                               | `false` | `true`：只有玩家击杀了该生物时添加项才生效，因此由 `/kill`、火焰或其他生物造成的击杀不会添加任何内容                                                                                                            |

- 装备只有在玩家击杀该生物，或该槽位的掉落概率大于 1 时才会掉落，因此移除骷髅剑的整合包只会在这些情况下看到剑消失。
- 先执行移除，然后按顺序执行添加，位于生物自身掉落和等级掉落之后。
- 文件还可以自带 `script` 或 `scriptFile`，它在移除和添加之后运行。返回 `"cancel"` 的脚本会清空该生物的全部掉落物。完整的脚本约定见[任意定义中的脚本](09-control-1.md#任意定义中的脚本)。
- 配置中把 `mobDrops` 设为 `false` 即可关闭该文件夹。掉落属于服务端数据，因此只需服务端即可。

## 玩家战利品

*合成、战利品与交易*

`<namespace>/player_loot/*.json`

文件名可自行决定，只读取文件夹，多个文件会叠加。

原版 1.12 没有为玩家提供战利品表，死亡时只掉落物品栏，也没有资源包可以覆盖的表名称。RDPL 添加了一个，在玩家死亡时掷出：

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
| `requires`            | 否           | 字符串列表                   | 无      | 必须存在的模组 ID、数据包命名空间或 `config:` 选项，与任何定义中的写法相同                                                                  |
| `table`               | 否，配合脚本 | 表名称                       |         | 玩家死亡时掷出的战利品表                                                                                                                    |
| `mode`                | 否           | `add` 或 `replace`           | `add`   | 该表的物品是加入物品栏，还是取代物品栏                                                                                                      |
| `rollOnKeepInventory` | 否           | 布尔值                       | `false` | `true`：在保留了物品栏的死亡中仍然掷这张表。`false`：在这类死亡中不掷                                                                       |
| `script`              | 否           | 文本                         | 无      | 代替 `scriptFile` 的内联脚本文本，二者不可同时使用。它将死亡的玩家视为 `entity`，并同时看到 `drops`。返回 `"cancel"` 会清空该次死亡的掉落物 |
| `scriptFile`          | 否           | `scripts/<name>.js`          | 无      | 运行方式与 `script` 相同的脚本文件，代替它使用                                                                                              |
| `args`                | 否           | 对象                         | 无      | 脚本读取为 `args` 的值。非对象的值会被记录到日志并忽略                                                                                      |
| `include`             | 否           | `scripts/<name>.js` 或其列表 | 无      | 先于脚本运行的脚本文件，与脚本处于同一作用域                                                                                                |
| `when`                | 否           | 对象                         | 无      | 判断死亡的玩家：与卡片的 `when` 使用相同的键，另加 `script`，它将死亡的玩家视为 `player`。未满足时会暂缓该条目                              |
| `dropLoose`           | 否           | 布尔值                       | `false` | 物品是否直接放在地上，而不是加入死亡掉落物。`true`：直接放在地上。`false`：加入死亡掉落物                                                   |
| `where`               | 否           | 对象                         | 无      | `dimensions`、`environments`、`seasons`、`biomes` 和 `structures`，与下文的 `rdpl:where` 条件相同，在玩家死亡处检查。省略则表示所有地方     |

`add` 会在物品栏之外另外掉落该表的物品，适用于击杀赏金。`replace` 会丢弃物品栏，只掉落该表掷出的内容。`replace` 条目永远不会丢弃[灵魂绑定](#灵魂绑定物品)物品。

`rollOnKeepInventory` 为 `false` 时，在 `keepInventory` 下的死亡（以及旁观者的死亡，旁观者总是保留物品栏）不会掷出任何东西。打开它则能让保留物品栏的世界里死亡依然有代价。

多个文件会叠加，各自独立判定。只要有任何一个适用条目是 `replace`，物品栏就会在掷出之前被清空一次，因此与之并存的 `add` 条目仍然会生效。

该表是按名称查找的普通战利品表：它可以放在资源包的 `loot_tables/entities/player.json`，可以是任何原版或模组的表，也可以由 `loot_injections` 触及。战利品上下文：死亡的玩家是被掠夺的实体，击杀者（如有）是击杀玩家，伤害来源已设置——`killed_by_player`、`entity_properties`、`random_chance_with_looting`、`looting_enchant` 和 `quality` 都正常工作。

有一个战利品函数是 RDPL 自有的，可用于任何带有被掠夺实体的表：`rdpl:killed_name` 会以受害者的名称为掉落物命名。`format` 决定显示名称的形式（`%s` 代表受害者，默认只显示名称），而 `tag` 则会把纯名称写入一个 NBT 字符串键，供自己读取它的物品使用。

```json
{ "item": "mypack:human_skull", "weight": 1,
  "functions": [ { "function": "rdpl:killed_name", "format": "%s's Skull" } ] }
```

以下两个战利品条件是 RDPL 自有的，可用于任何表的任何池或条目中：

```json
{ "item": "mypack:crest", "weight": 1,
  "conditions": [
    { "condition": "rdpl:standing", "advancement": "mypack:knight", "tag": "guard", "notTeam": "red" },
    { "condition": "rdpl:where", "dimensions": ["overworld"], "biomes": ["minecraft:plains"] }
  ] }
```

`loot_injections` 文件、`block_drops` 文件、`mob_drops` 文件和 `player_loot` 文件同样可以使用键相同的 `where` 对象，使注入的战利品池或规则只在该位置生效；不设置 `where` 时，则和以前一样在所有位置生效。

| 条件            | 键                                                                                                                     | 作用                                                                                                                                                                                 |
| --------------- | ---------------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `rdpl:standing` | `advancement`, `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf`, `dietAtLeast`, `dietCount` | 战利品上下文中的玩家满足该身份条件时成立，检查方式与配方锁相同：若是玩家击杀了被掉落战利品的实体，则检查击杀者；否则检查正在掷取战利品表的玩家，例如打开箱子的人。没有玩家时判定失败 |
| `rdpl:where`    | `dimensions`, `environments`, `seasons`, `biomes`, `structures`                                                        | 战利品上下文的位置满足所给出的每个键时成立。位置取被掉落战利品的实体，否则取玩家；两者都没有时，需要位置的键判定失败，但 `dimensions` 和 `seasons` 仍会检查                          |

脚本条目会在其战利品表（如果有）之后运行。返回 `"cancel"` 的脚本会清空该次死亡的掉落物，与生物掉落相同。完整的脚本约定见[任意定义中的脚本](09-control-1.md#任意定义中的脚本)。

**墓碑模组。** 掷出的物品会在任何墓碑模组读取之前加入普通死亡掉落物，因此它们会与其他物品一同进入墓碑（`replace` 则把该表的内容而不是物品栏放入墓碑）。对 Gravestone、GraveStone Mod、Corail Tombstone 以及任何依据死亡掉落列表工作的模组均适用。无需任何设置。

`dropLoose` 完全绕过掉落列表：物品直接放置在世界中，因此墓碑模组看不到它们——物品栏进入墓碑，该表的物品则散落在地上，留给击杀者。适用于属于击杀者而非受害者墓碑的战利品。没有墓碑模组时它几乎没有区别。注意：这些物品在任何下游环节取消掉落之前就已经存在，因此那些在死亡被取消后不应保留的条目，应当关闭它。

在 `data` 配置类别中将 `playerLoot` 设为 `false`，即可完全关闭该文件夹。

## 灵魂绑定物品

*合成、战利品与交易*

`<namespace>/soulbound/*.json`

文件名由你自己决定，只读取该文件夹，多个文件可以叠加。每个文件设定一种标记：由附魔、物品列表或栈自身标签中的一个布尔值决定，因此每个文件中必须恰好有 `enchantment`、`items` 和 `nbt` 中的一个。一个都没有或超过一个的文件会被记入日志并跳过。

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

| 键                                                                          | 必需   | 值                  | 默认值                                       | 作用                                                                                                                                                                                                           |
| --------------------------------------------------------------------------- | ------ | ------------------- | -------------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`                                                                  | 否     | 字符串列表          | 无                                           | 必须存在的模组 ID、数据包命名空间或 `config:` 选项，与任何定义中的写法相同                                                                                                                                     |
| `enchantment`                                                               | 三选一 | 附魔 ID             |                                              | 任何已注册的附魔：资源包自定义的、原版的或其他模组的。等级为 1 或以上的栈会被标记。未知的 ID 会记录一次日志，并在使用时跳过该文件                                                                              |
| `items`                                                                     | 三选一 | 物品 ID 列表        |                                              | 无论其标签如何都会被标记。在 1.12.2 上，`:meta` 和 `:*` 可以写在 ID 之后，与 `tooltips` 相同                                                                                                                   |
| `nbt`                                                                       | 三选一 | 标签名              |                                              | 栈自身的根标签中该布尔值为 true 时被标记                                                                                                                                                                       |
| `loseChance`                                                                | 否     | 0 到 1              | `0`                                          | 每次死亡标记消失的几率：对 `enchantment` 而言每次减一级（最后一级会移除附魔），对 `nbt` 而言是那个标志。`items` 的标记无法失去，因此该键在那里会被忽略并记录一行日志。0 表示永不，1 表示必定，中间的值不会取整 |
| `rollOnKeepInventory`                                                       | 否     | 布尔值              | `false`                                      | 在保留物品栏的死亡（keepInventory 规则或旁观者）中是否掷这个几率。`true`：掷。`false`：不掷。与 `player_loot` 的名称和默认值相同                                                                               |
| `graves`                                                                    | 否     | `player` 或 `grave` | `player`                                     | `player`：物品永远不会进入掉落列表，因此任何墓碑模组都看不到它。`grave`：它随掉落物一起走；墓碑模组取走或移除它时，它就留在模组中，否则会回到玩家身上                                                          |
| `loseFirst`                                                                 | 否     | 布尔值              | `false`                                      | `false`：本次死亡时物品返回，并且回到玩家身上时已失去标记。`true`：先掷几率，失去全部标记的物品会像其他物品一样掉落                                                                                            |
| `keepVanishing`                                                             | 否     | 布尔值              | `false`                                      | `false`：带有消失诅咒的物品仍会消失，与原版相同。`true`：标记优先                                                                                                                                              |
| `tooltip`                                                                   | 否     | 语言键或纯文本      | `rdpl.tooltip.soulbound`（显示为“灵魂绑定”） | 显示的那一行。空字符串则不显示。已加载的语言文件中有该语言键时使用语言键，否则使用纯文本，与 `tooltips` 的处理方式相同                                                                                         |
| `advancement`                                                               | 否     | `namespace:path`    | 无                                           | 死亡的玩家需要具备的进度，此标记才会保留任何物品。没有它时，标记不会对该玩家生效                                                                                                                               |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf` | 否     | 与配方锁相同        | 无                                           | 死亡的玩家需要具备的身份条件，此标记才会保留任何物品，检查方式与配方锁相同。`tag` 可接受一个名称或一个列表。对该玩家不适用的标记，在那次死亡中不会标记任何物品                                                 |
| `baubles`                                                                   | 否     | 布尔值              | `false`                                      | `true`：穿戴在 Baubles 饰品栏中的被标记物品也会被保留，并在重生时（若该栏位空闲）返回同一栏位。需要 Baubles 模组；没有它时此键不起作用                                                                         |

同一个栈上有多个标记时，只要任何一个匹配的条目成立，它就会被标记。只要任何一个匹配条目把 `graves` 设为 `player`，它就是 `player`。每个匹配的 `enchantment` 或 `nbt` 条目各自掷一次几率。匹配条目中每个不同的非空 `tooltip` 各显示一行提示。

**死亡时。** `graves` 设为 `player`（默认值）时，被标记的物品会在死亡开始时就移出物品栏，早于任何墓碑模组或掉落列表看到它，并在重生时回到玩家身上。如果另一个模组取消了这次死亡，例如图腾一类的效果，物品会被放回物品栏。

**失去标记。** `loseFirst` 为 `false` 时，失去的标记仍会保住本次死亡中的物品，但物品回到玩家身上时已没有标记。`loseFirst` 为 `true` 时，先掷几率，失去全部标记的物品会像其他物品一样掉落。

**墓碑。** `graves` 设为 `grave` 时，被标记的物品会与其他东西一起加入掉落物。被墓碑模组取走的物品留在模组中，其余的会在重生时回到玩家身上。

**keepInventory 与旁观者。** 原版在 keepInventory 死亡和旁观者死亡时会保留全部物品，因此什么也不会移动。只有 `rollOnKeepInventory` 为 true 时，这类死亡才会掷标记的几率。

**替换。** [玩家战利品](#玩家战利品)中的 `replace` 条目永远不会丢弃灵魂绑定物品。

**诅咒消失。** 原版会在玩家死亡时、掉落物产生之前销毁带有消失诅咒的物品。因此 `keepVanishing` 为 true 时，带有该诅咒的物品无论 `graves` 设为什么，都会采用玩家模式。`keepVanishing` 为 false 时，它与原版一样消失。

**条件。** 带有 `advancement` 或身份条件键的标记，会在死亡过程的每一步对死亡的玩家进行检查。提示框检查的是持有该物品的玩家，并按客户端所知的情况检查进度和计分板数据行。计分板标签不会发送给客户端，因此受 `tag` 限制的标记在客户端上不会显示提示行，但服务器仍会保留该物品。

**未覆盖的范围。** 原版物品栏之外的物品只有在 Baubles 饰品栏中才会被涉及，并且只有 `baubles` 设为 `true` 的标记才会处理它们。

**配置。** 在 `data` 配置类别中把 `soulbound` 设为 `false`，即可关闭该文件夹：不读取任何文件，不保留任何物品，也不显示提示。`vanillaClients` 为 `true` 时提示同样关闭，而且提示需要客户端安装该模组。仅在服务端安装、客户端为原版时，标记依然有效。

## 饮食多样性

*合成、战利品与交易*

`<namespace>/diets/*.json`

文件名随意，只读取文件夹，并且只有一个文件生效。如果有多个，使用最先加载的那个，其余的会写入日志并被忽略。

通常一种食物无论吃多少次，饱腹效果都一样。在这里放一个文件后，玩家最近吃过的食物中已有的食物饱腹更少，而多样的饮食饱腹更多。没有这个文件时，什么都不会改变，也不会记录任何内容。

```json
{
  "requires": [],
  "memory": 8,
  "tooltip": true,
  "repeat": [1.0, 0.5, 0.25],
  "exempt": ["minecraft:rotten_flesh", "minecraft:spider_eye", "#listAllmeatraw"],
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
| `groups`      | 否   | 字符串列表                   | 无      | 物品 ID 或 `#ore` 名称；匹配的食物按该条目计算，取第一个匹配项                                                                                                                                                                                                                      |
| `exempt`      | 否   | 文本列表                     | 无      | 物品 ID 或 `#ore` 名称；与某一项匹配的食物不受影响：不会被记住，不计入种类，其回复量也不会改变。优先于 `groups`                                                                                                                                                                     |
| `effects`     | 否   | 对象列表                     | 无      | 写在 `variety` 对象内：只要该档位是玩家达到的最高档位，每次用餐后给予的药水效果。每项含 `potion`、`duration`（单位为 tick，默认 `1200`）、`amplifier`、`ambient` 和 `showParticles`（默认 `false`）                                                                                 |
| `runs`        | 否   | 函数 ID                      | 无      | 写在 `variety` 对象内：当一餐把玩家从下方提升到该档位时，以该玩家身份运行的函数，每次越过一次                                                                                                                                                                                       |
| `script`      | 否   | 文本                         | 无      | 写在 `variety` 对象内：内联脚本文本，与 `runs` 在同一餐、每次跨越档位时运行一次。同一档位中不可与 `scriptFile` 同用                                                                                                                                                                 |
| `scriptFile`  | 否   | `scripts/<name>.js`          | 无      | 写在 `variety` 对象内：运行方式与 `script` 相同的脚本文件                                                                                                                                                                                                                           |
| `args`        | 否   | 对象                         | 无      | 写在 `variety` 对象内：脚本读取为 `args` 的值。非对象的值会被记录到日志并忽略                                                                                                                                                                                                       |
| `include`     | 否   | `scripts/<name>.js` 或其列表 | 无      | 写在 `variety` 对象内：先于脚本运行的脚本文件，与脚本处于同一作用域                                                                                                                                                                                                                 |
| `keepOnDeath` | 否   | 对象                         | 无      | 死亡后重生时，新玩家继承旧玩家的饥饿值和饱和度，分别限制在 `hunger` 和 `saturation` 的范围内；范围是 0 到 20 之间的 `[最小, 最大]` 数对，默认 `[0, 20]`。没有这个键时仍是原版的重置。只含这个键的文件不算饮食文件：它不设定饮食，也不算作唯一的饮食文件。以第一个设定该键的文件为准 |
| `tooltip`     | 否   | true 或 false                | `false` | `true`：每种食物的提示框会多显示一行：玩家是否吃过它、从未吃过它，或它不计入。客户端也需要装此包。`false`：食物提示框保持不变                                                                                                                                                       |
| `messages`    | 否   | 对象                         | —       | 用餐后动作栏文字：重复倍率低于 1 显示 `repeat`，高于 1 显示 `variety`；文字、语言键或 `""`；默认 `rdpl.diet.*`                                                                                                                                                                      |
| `requires`    | 否   | 字符串列表                   | 无      | 必须存在的模组 ID、资源包命名空间或 `config:` 选项，与所有定义相同                                                                                                                                                                                                                  |

出现无效值时，日志中会记录一条带有文件名的错误，并跳过该文件。不存在的药水在给予效果时会被跳过。如果餐食从记忆中移出，玩家跌到该档位以下后又升回，`runs` 会再次运行。`exempt` 中没有匹配任何物品的条目会在日志中记录一条带有文件名和该条目的警告，只跳过这一条，文件的其余部分照常加载。

凡是读取队伍或分数条件的地方，例如卡片的 `when`、闸门或获得红心的奖励，旁边都可以写 `dietAtLeast`（int，至少为 1）：只要玩家记住的餐食中至少有这么多种不同的食物（已应用 `groups`），它就成立。也可以在 `dietAtLeast` 旁边加上 `"dietCount": "lifetime"`，统计玩家吃过的每一种不同食物，而不只是记住的餐食；`"dietCount": "memory"` 是默认值，也就是旧的行为。没有饮食多样性文件时它永远不成立，日志会记录一条错误。

玩家吃完后，食物实际恢复的饥饿值和饱和度（已计入原版自身的上限）会乘以同一个倍率。这个倍率是 `repeat` 中与该食物已在记住的餐食里出现的次数对应的一项（一次也没有时取第 1 项），乘以已达到的最大 `distinct` 所对应的 `variety` 档位，档位在文件中的位置不限。`distinct` 是把列表截到 `memory` 之后，记住的餐食中（包括这一餐）不同食物的种类数。饥饿值的增量按半格四舍五入取整，新的饥饿值保持在 0 到 20 之间。饱和度按同一倍率变化，但不会超过新的饥饿值。在上面的示例中，连续吃的第二个苹果只恢复一半，记住的第四种不同食物则恢复 1.25 倍。

原版、模组和数据包的所有食物都会计入，包括通过 `overrides` 设置的食物。恢复 1 点或以上饥饿值的食物总会被记住，即使玩家已经吃饱、没有恢复任何数值，因此饥饿值已满时吃金苹果也会计入。不恢复饥饿值的食物，只有在这一餐提高了饥饿值或饱和度时才计入；药水和牛奶永远不计入。蛋糕也计入，每餐计一块，视为食物 `minecraft:cake`；扩展原版的模组中的蛋糕方块同样计入，`groups` 和 `exempt` 按其物品对它生效。不是食物、蛋糕或覆盖生成食物的物品，无论恢复什么，都永远不计入。`tooltip` 行遵循相同规则，因此它只会出现在蛋糕和覆盖生成的食物上，其他物品上都不显示。进食记录按玩家保存，死亡和重启后仍然保留。

金苹果这样的变体物品，每种变体算作不同的食物。

除了记住的餐食，每位玩家还有一份终身列表：玩家吃过的每种不同食物，已应用 `groups` 和 `exempt`，且不受 `memory` 裁剪。它在死亡和重启后仍然保留。存档早于该列表的玩家，会在首次读取时用记住的餐食补全一次。只有奖励或 `dietAtLeast` 中写了 `dietCount` 为 `lifetime` 时才读取该列表：即心的奖励或扣除，以及任何 `dietAtLeast`；`repeat` 和 `variety` 始终使用记住的餐食。

## 村民与交易

*合成、战利品与交易*

`<namespace>/villagers/*.json`

文件路径即职业的注册名，因此 `mypack/villagers/jeweller.json` 会注册 `mypack:jeweller`，随后交易在 `profession` 中引用它。

```json
{
  "careers": ["gem_cutter", "appraiser"],
  "texture": "mypack:textures/entity/villager/jeweller.png",
  "zombieTexture": "mypack:textures/entity/zombie_villager/jeweller.png"
}
```

| 键              | 必需 | 值       | 默认值       | 作用                                         |
| --------------- | ---- | -------- | ------------ | -------------------------------------------- |
| `careers`       | 是   | 名称列表 | 无           | 该职业提供的专业。没有任何专业的职业会被拒绝 |
| `texture`       | 否   | 纹理路径 | 原版村民     | 村民的外观                                   |
| `zombieTexture` | 否   | 纹理路径 | 原版僵尸村民 | 僵尸化之后的外观                             |

### 交易

*村民与交易*

`<namespace>/trades/*.json`

文件名可自行决定，只读取文件夹，多个文件会叠加。

```json
{
  "trades": [
    {
      "profession": "mypack:jeweller",
      "career": "gem_cutter",
      "level": 1,
      "maxUses": 12,
      "buy": { "item": "minecraft:emerald", "min": 2, "max": 4 },
      "buySecondary": { "item": "minecraft:gold_nugget", "min": 1, "max": 2 },
      "sell": { "item": "mypack:ruby", "min": 1 }
    }
  ]
}
```

| 键             | 必需 | 值       | 默认值 | 作用                              |
| -------------- | ---- | -------- | ------ | --------------------------------- |
| `profession`   | 是   | 职业名称 |        | 这是谁的交易                      |
| `career`       | 是   | 专业名称 |        | 其中的哪个专业                    |
| `level`        | 否   | 整数     | `1`    | 出现在哪个交易等级                |
| `maxUses`      | 否   | 整数     | `12`   | 锁定前可以使用的次数              |
| `buy`          | 是   | 物品组   |        | 村民要求的物品                    |
| `buySecondary` | 否   | 物品组   | 无     | 在 `buy` 之外额外要求的第二件物品 |
| `sell`         | 是   | 物品组   |        | 村民给出的物品                    |

一个物品堆叠由 `item` 加上 `min`（`1`）和 `max`（默认为 `min`）构成，因此固定价格只需写 `min`。如需索取或给出带标签的堆叠，请加入 `nbt`：

```json
{ "item": "minecraft:potion", "min": 1, "nbt": "{Potion:\"minecraft:healing\"}" }
```

| 键     | 必填 | 值                  | 默认值 | 作用                                                                                                  |
| ------ | ---- | ------------------- | ------ | ----------------------------------------------------------------------------------------------------- |
| `item` | 是   | 物品名称            |        | 物品，写作 `mod:item` 或 `mod:item:meta`                                                              |
| `min`  | 否   | 整数                | `1`    | 数量，或最低数量                                                                                      |
| `max`  | 否   | 整数                | `min`  | 最高数量                                                                                              |
| `nbt`  | 否   | NBT 文本（`{...}`） | 无     | 堆叠的标签。同样的文本也可以改为跟在物品名称之后，写作 `minecraft:potion{Potion:"minecraft:healing"}` |

凡是把名称当作堆叠读取的地方，名称后面的 `{...}` 都会设置该堆叠的标签；门禁、燃料或其他比较堆叠的检查，会接受任何至少带有这些标签的堆叠，因此同种物品的普通堆叠不算数。已不存在的堆叠名称同样会去注册表重命名中查找。

与 `trades` 并列的 `clear` 数组会移除某个专业已有的交易。文件可以只包含 `clear` 而不含 `trades`。

```json
{
  "clear": [
    { "profession": "minecraft:farmer", "career": "farmer", "level": 1 },
    { "profession": "minecraft:librarian", "requires": ["mypack:library"] },
    { "profession": "minecraft:farmer", "career": "farmer", "sells": "minecraft:bread" },
    { "profession": "minecraft:farmer", "buys": ["minecraft:wheat", "#cropPumpkin"] }
  ]
}
```

| 键                   | 必需 | 值         | 默认值 | 作用                                                         |
| -------------------- | ---- | ---------- | ------ | ------------------------------------------------------------ |
| `clear`              | 否   | 数组       | 无     | 要清空的专业，每项为一个对象                                 |
| `clear[].profession` | 是   | 职业名称   |        | 要移除谁的交易                                               |
| `clear[].career`     | 否   | 专业名称   | 全部   | 其中的哪个专业；省略时为该职业的所有专业                     |
| `clear[].level`      | 否   | `1` 到 `5` | 全部   | 要清空的交易等级；省略时为所有等级                           |
| `clear[].requires`   | 否   | 模组列表   | 无     | 仅当这些模组已加载时此项才生效，与其他地方的 `requires` 相同 |
| `clear[].sells`      | 否   | 物品选择器 | 无     | 仅移除结果物品匹配的交易；该专业的其他交易保留               |
| `clear[].buys`       | 否   | 物品选择器 | 无     | 仅移除两个价格槽位中任一与之匹配的交易；该专业的其他交易保留 |

`sells` 和 `buys` 可以是一个名称，也可以是名称列表：`mod:item`、`mod:item:meta`、表示整个模组的 `mod:*`、`#oredictname` 以及 `@tab:标签`。两者同时给出时，交易必须同时匹配两者才会被移除。带有 `sells` 或 `buys` 的清空，会在你给出的 `level` 与 `career` 范围内，从该专业已有的交易列表中移除匹配的交易，并保留其余交易。选择器若没有匹配到任何物品，会在日志中用一行指出文件和该选择器，且该条目不移除任何东西。

清空会在所有模组都已添加各自交易之后、在你的包中任何交易添加之前，移除原版和其他模组赋予该专业的交易。服务器启动时才由模组添加的交易不会被清空。已经拥有交易的村民会保留它们。清空等级 1 而没有添加任何内容，会让村民无法交易。整合包的交易现在排在同一等级其他模组交易的后面。

交易还可以取决于打开窗口的玩家。不满足条件的玩家看不到该交易，其他玩家不受影响。多个条件必须同时满足，并且每次打开窗口时都会检查。

```json
{
  "trades": [
    {
      "profession": "minecraft:farmer",
      "career": "farmer",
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

| 键                                     | 必填 | 值                   | 默认值 | 作用                                                                                                                                                                                               |
| -------------------------------------- | ---- | -------------------- | ------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `advancement`                          | 否   | `namespace:path`     | 无     | 只有获得此进度的玩家能看到该交易                                                                                                                                                                   |
| `team`                                 | 否   | 队伍名称             | 无     | 只有此计分板队伍的成员能看到该交易                                                                                                                                                                 |
| `objective`, `scoreAtLeast`            | 否   | 文本，整数           | 无     | 只有在该目标中的分数不低于此值的玩家才能看到该交易。两者都需要，没有分数的玩家不满足条件                                                                                                           |
| `notTeam`, `anyTeam`, `tag`, `scoreOf` | 否   | 与配方锁相同         | 无     | `team` 同样可接受列表。`notTeam` 会对这些队伍的成员隐藏该交易，`anyTeam`（`true`）要求玩家属于某个队伍，`tag` 要求玩家具备所给的全部计分板标签，`scoreOf` 设为 `team` 时读取玩家所在队伍的数据行   |
| `dimensions`                           | 否   | 维度 ID 或名称的列表 | 无     | 仅当村民站在其中某个维度时才提供，维度可按 ID 或名称指定，例如 `-1` 或 `the_nether`                                                                                                                |
| `environments`                         | 否   | 环境名称列表         | 无     | 仅当村民所在位置上有其中某个环境生效时才提供。这是对该交易的条件；环境中的 `trades` 列表则是另一种为村民提供其他交易的方式                                                                         |
| `seasons`                              | 否   | 季节名称列表         | 无     | 仅当村民所在维度处于其中某个季节时才提供                                                                                                                                                           |
| `priceScale`                           | 否   | 对象                 | 无     | 将 `buy` 的数量乘以 `clamp(1 + score * perPoint, min, max)` 并四舍五入，最小为 1，最大为堆叠上限。`objective` 和 `perPoint` 必填，`min` 默认为 `0.0`，`max` 默认为 `10.0`，没有分数的玩家按 0 计算 |

`priceScale` 只改变 `buy`，从不改变 `buySecondary`。游戏通过职业以及物品（`buy`、`buySecondary` 和 `sell`，连同它们的元数据）把条件交易与村民的其他交易区分开，因此请为条件交易使用该职业其他交易都不用的物品。两个数据包交易使用相同物品时，后面的那个会被跳过并写入日志。环境 `trades` 中的条件交易同样如此，它们只在该环境内比较，因此两个环境可以各自带有使用相同物品的交易。已经生成交易的村民会保留原有交易。

---

[目录](../../HOWTO.md#简体中文) · [← 上一页](03-blocks-and-items-2.md) · [下一页 →](05-creatures-and-hazards-1.md)
