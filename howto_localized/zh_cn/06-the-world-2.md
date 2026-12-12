[目录](../../HOWTO.md#简体中文) · [← 上一页](06-the-world-1.md) · [下一页 →](07-generating-the-world.md)

## 传送门与闸门

*世界*

`<namespace>/blocks/*.json`

传送门就是一个普通的方块定义，因此适用同样的路径规则：文件路径即方块的注册名。

`portal` 方块带有一个 `portal` 部分：

```json
{
  "type": "portal",
  "material": "portal",
  "portal": {
    "dimension": 12,
    "returnDimension": 0,
    "gate": "mypack:ruby_gate",
    "cooldown": 60,
    "platform": true,
    "platformBlock": "mypack:ruby_block",
    "sound": "block.portal.travel",
    "owned": true,
    "walkIn": true,
    "allow": "team",
    "entities": ["minecraft:pig"]
  },
  "variants": { "ruby_portal": { "meta": 0, "hardness": -1, "light": 11 } }
}
```

| 键                | 必需 | 值                              | 默认值     | 作用                                                                                                                                                                                                                                     |
| ----------------- | ---- | ------------------------------- | ---------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `dimension`       | 是   | 整数                            |            | 传送到的维度                                                                                                                                                                                                                             |
| `returnDimension` | 否   | 整数                            | `0`        | 返回时传送到的维度，或在 `returnTo` 为 `origin` 而出发地已不存在时作为备用维度                                                                                                                                                           |
| `returnTo`        | 否   | `fixed` 或 `origin`             | `fixed`    | `fixed` 总是把你送回 `returnDimension`。`origin` 把你送回来时的维度，下界与末地也算在内                                                                                                                                                  |
| `gate`            | 否   | 闸门名称                        | 无         | 必须处于开启状态才能通过的闸门                                                                                                                                                                                                           |
| `cooldown`        | 否   | 整数，单位为刻                  | `60`       | 同一玩家再次使用前的冷却时间                                                                                                                                                                                                             |
| `landing`         | 否   | `surface` 或 `same`             | `surface`  | `surface` 落在最高的实心方块上。`same` 落在离开时的同一高度（距离按维度缩放的方式换算），落在传送门周围挖出的一间带地板的房间里                                                                                                          |
| `sameHeight`      | 否   | `absolute` 或 `window`          | `absolute` | 配合 `landing` 为 `same` 时：`absolute` 保持离开时的高度，并限制在抵达世界的地板与天花板之间。`window` 还会加上抵达世界的地形偏移，适用于陆地比离开的世界更高或更低的 Rubic 世界                                                         |
| `avoidStructures` | 否   | 布尔值                          | `false`    | `true`：抵达点会远离会重生的结构和地牢的位置。`false`：可能落在其中。无论哪种情况，抵达点都不会覆盖箱子、刷怪笼或不可破坏的方块，并会在其框架会覆盖时让开                                                                                |
| `torches`         | 否   | 布尔值                          | `false`    | `landing` 为 `same` 且 `platform` 为 `true` 时，在落脚房间的四角放两支火把。`false`：不放火把                                                                                                                                            |
| `useRange`        | 否   | 整数，单位为格                  | `0`        | 大于 0 时，玩家必须站在传送门的高度附近，且在这么多格之内才能使用。`0` 关闭此规则                                                                                                                                                        |
| `mounted`         | 否   | 布尔值                          | `true`     | 骑乘着东西的玩家能否使用它：`true` 能，`false` 不能                                                                                                                                                                                      |
| `platform`        | 否   | 布尔值                          | `true`     | `true`：抵达时建造一个落脚平台。`false`：抵达时不建平台                                                                                                                                                                                  |
| `platformBlock`   | 否   | 方块名称                        | 石头       | 该平台的组成方块                                                                                                                                                                                                                         |
| `sound`           | 否   | 音效名称                        | 无         | 通过时播放                                                                                                                                                                                                                               |
| `owned`           | 否   | 布尔值                          | `true`     | `true`：只有点燃或建造它的人才能破坏它，且它免疫爆炸。`false`：任何人都可以破坏它，且它不免疫爆炸                                                                                                                                        |
| `walkIn`          | 否   | 布尔值                          | `false`    | `true`：走进方块即可传送，就像下界传送门那样。`false`：需用手使用                                                                                                                                                                        |
| `allow`           | 否   | `owner`、`team` 或 `everyone`   | `everyone` | 谁可以使用它。`owner`：只有点燃或建造它的玩家。`team`：所有者以及所有者计分板队伍中的玩家。`everyone`：任何玩家。没有记录所有者的传送门（例如由流体点燃的）允许所有人进入。被拒绝的玩家会收到“This portal belongs to another player”提示 |
| `entities`        | 否   | `players`、`all` 或实体名称列表 | `players`  | 可以进入的对象。`players`：只有玩家。`all`：所有实体。像 `["minecraft:pig"]` 这样的列表：玩家和这些实体。玩家以外的实体忽略 `allow`、`gate` 和坐骑提示，并且在再次通过前要等待 `cooldown`                                                |

### 传送门框架

*传送门与闸门*

`<namespace>/portalframes/*.json`

文件路径即框架的注册名，维度随后在 `frames` 中引用它。

框架只是玩家需要搭建的图样，仅此而已：它说明哪些方块构成边缘、洞口在哪里，却不说明传送门通向何处。这是有意为之，因为维度是认领框架而不是拥有框架，两个维度可以认领同一个框架。

```json
{
  "name": "Standing Gate",
  "axis": "vertical",
  "legend": { "q": "minecraft:quartz_block", "r": "mypack:ruby_block" },
  "rows": [
    "rqqqqr",
    "q....q",
    "*",
    "rqqqqr"
  ],
  "maxWidth": 6,
  "maxHeight": 9
}
```

| 键          | 必需 | 值                                 | 默认值     | 作用                                                         |
| ----------- | ---- | ---------------------------------- | ---------- | ------------------------------------------------------------ |
| `name`      | 否   | 字符串                             | 文件名     | 日志中使用的名称                                             |
| `axis`      | 否   | `vertical`、`horizontal` 或 `both` | `vertical` | 是像下界传送门那样竖立、像末地传送门那样平放，还是两者皆可   |
| `legend`    | 是   | 单个字符到方块的对象               | 无         | 各行可以使用的方块。带状态的方块名称与其他地方的读取方式相同 |
| `rows`      | 是   | 字符串列表                         | 无         | 图样，从最上面一行开始绘制                                   |
| `maxWidth`  | 否   | 整数                               | `21`       | `*` 最宽可拉伸出的洞口宽度                                   |
| `maxHeight` | 否   | 整数                               | `21`       | `*` 最高可拉伸出的洞口高度                                   |

有三个字符不是方块。`.` 是传送门所在的洞口，没有洞口的框架会被拒绝。空格表示框架不关心的格子，因此要画 L 形的边框，把角落留空即可。`*` 表示重复：只有 `*` 的一行会按玩家实际搭建的数量重复其上一行，行内的 `*` 则以同样方式重复它前面的字符。它也可以重复零次，所以把所有 `*` 划掉后读到的图样就是能够点亮的最小形态，而上文的最大值则是最大形态。不含 `*` 的图样是精确的，玩家必须原样搭建，不能多也不能少。

竖立的框架可以在任一水平轴上、以任一朝向被找到，所以建造者面朝哪个方向都无所谓。平放的框架则可在四个旋转方向上被找到。

**框架能有多大由资源包决定。** `maxWidth` 和 `maxHeight` 是 `*` 能拉伸到的最大洞口，小于它、直到下限之间的任何尺寸都会被接受，因此资源包可以决定它的传送门最大是原版的 21，还是只有 4。下限由玩家决定：竖立的框架要求洞口至少宽 1、高 2，平放的至少 1 乘 1，永远达不到这个尺寸的图样会在加载时被拒绝并在日志中留下一行，而不会变成一个没人能走过去的框架。

**框架能拉伸得越多，查找的代价就越高。** 行 `*` 与列 `*` 同时存在，意味着要尝试两个最大值之内的所有组合，所以两个方向都能拉伸到 21 的框架就是 441 种图样。搜索会放弃而不是卡死，并在日志中说明，这就是该降低某个最大值或去掉一处拉伸的信号。

**没有什么能阻止框架使用由打火石点燃的黑曜石，但它优先生效。** 框架的查找发生在物品执行自身作用之前，所以这样的框架会在本应出现下界传送门的位置开启资源包的维度。若想保留原版传送门，请换一种方块或另一种点火器。

### 用框架开启维度

*传送门与闸门*

`<namespace>/dimensions/*.json`

维度通过携带 `portal` 部分来经由框架开启。框架与点燃它的物品共同决定维度，所以同一种框架形状会因点燃方式不同而通向不同的地方。

```json
{
  "id": 12,
  "portal": {
    "frames": ["mypack:standing_gate"],
    "ignitedBy": "minecraft:flint_and_steel",
    "ignitedByFluid": "minecraft:water",
    "color": "#C77DFF",
    "return": "built",
    "gate": "mypack:ruby_gate",
    "lightGate": "mypack:ruby_gate",
    "allow": "team",
    "entities": "all",
    "cooldown": 60,
    "landing": "same",
    "torches": true,
    "returnTo": "origin",
    "platform": true,
    "sound": "block.portal.travel"
  }
}
```

| 键                | 必需 | 值                              | 默认值                      | 作用                                                                                                                                            |
| ----------------- | ---- | ------------------------------- | --------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------- |
| `frames`          | 是   | 框架名称列表                    | 无                          | 开启该维度的框架                                                                                                                                |
| `ignitedBy`       | 否   | 物品名称                        | `minecraft:flint_and_steel` | 玩家手持何物来点燃框架                                                                                                                          |
| `ignitedByFluid`  | 否   | 流体方块名称                    | 无                          | 流入框架开口处或停留在其中的流体方块会点亮传送门。同时设置了 `ignitedBy` 时，两者任一都可点亮。省略 `ignitedBy` 时，只有流体能点亮              |
| `color`           | 否   | 十六进制颜色                    | 白色                        | 传送门绘制所用的颜色                                                                                                                            |
| `return`          | 否   | `built`、`player` 或 `none`     | `built`                     | 是否提供返程：自动建造、由玩家建造，或完全不提供                                                                                                |
| `returnDimension` | 否   | 整数                            | `0`                         | 返回时传送到的维度，或出发地已不存在时的备用维度                                                                                                |
| `returnTo`        | 否   | `fixed` 或 `origin`             | `fixed`                     | `origin` 把你送回来时的维度，下界与末地也算在内                                                                                                 |
| `gate`            | 否   | 闸门名称                        | 无                          | 必须处于开启状态才能通过的闸门                                                                                                                  |
| `lightGate`       | 否   | 门名称                          | 无                          | 点燃框架的玩家必须打开的门，否则框架不会被点燃。带有 `lightGate` 的维度不能由 `ignitedByFluid` 点燃，因为流体没有可检查的玩家                   |
| `cooldown`        | 否   | 整数，单位为刻                  | `60`                        | 同一玩家再次通过前的冷却时间                                                                                                                    |
| `landing`         | 否   | `surface` 或 `same`             | `surface`                   | `same` 落在离开时的高度，位于带地板的房间里                                                                                                     |
| `sameHeight`      | 否   | `absolute` 或 `window`          | `absolute`                  | 配合 `landing` 的 `same` 使用：`absolute` 保持你离开时的高度，并限制在抵达世界的地板与天花板之间。`window` 还会加上其地形偏移                   |
| `avoidStructures` | 否   | 布尔值                          | `false`                     | `true`：抵达点会远离重生结构和地牢遗址。抵达框架绝不会覆盖箱子、刷怪笼或不可破坏的方块，而是会让开                                              |
| `torches`         | 否   | 布尔值                          | `false`                     | `landing` 为 `same` 且 `platform` 为 `true` 时，房间里放两支火把。`false`：房间里不放火把                                                       |
| `useRange`        | 否   | 整数，单位为格                  | `0`                         | 大于 0 时，玩家必须站在传送门高度附近才能使用                                                                                                   |
| `mounted`         | 否   | 布尔值                          | `true`                      | `true`：骑乘着东西的玩家可以使用它。`false`：骑乘着东西的玩家不可以使用                                                                         |
| `platform`        | 否   | 布尔值                          | `true`                      | `true`：抵达时建造一个落脚平台。`false`：抵达时不建平台                                                                                         |
| `platformBlock`   | 否   | 方块名称                        | 石头                        | 该平台的组成方块                                                                                                                                |
| `sound`           | 否   | 音效名称                        | 无                          | 通过时播放                                                                                                                                      |
| `owned`           | 否   | 布尔值                          | `false`                     | `true`：只有点燃它的人才能破坏它，且它免疫爆炸。`false`：任何人都可以破坏它                                                                     |
| `allow`           | 否   | `owner`、`team` 或 `everyone`   | `everyone`                  | 谁可以使用它。`owner`：只有点燃它的玩家。`team`：所有者以及所有者计分板队伍中的玩家。`everyone`：任何玩家。没有记录所有者的传送门允许所有人进入 |
| `entities`        | 否   | `players`、`all` 或实体名称列表 | `players`                   | 可以进入的对象。`players`：只有玩家。`all`：所有实体。像 `["minecraft:pig"]` 这样的列表：玩家和这些实体。玩家以外的实体忽略 `allow` 和 `gate`   |

洞口中的方块不需要资源包来编写。带有 `portal` 部分的维度会获得一个专属方块，名为 `<namespace>:portal_<dimension>`，使用游戏自带的传送门纹理并按 `color` 着色，走进去即可传送而无需手动使用，且不可破坏。颜色会与纹理相乘，原理与 `tintindex` 相同，所以 `#C77DFF` 保留了下界的紫色，而 `#4CFFB0` 会让它变成毒绿色。若想要完全不是原版纹理的传送门，请自行编写一个普通的 `portal` 方块，配上自己的模型，以及用[像素图](03-blocks-and-items-1.md#以像素图编写的纹理)绘制的纹理，其中 `tint` 可以在两种颜色之间渐变。

`return` 决定另一侧会发生什么。`built` 会按玩家搭建的尺寸立起同样的框架并将其点亮，这与原版的行为一致。`player` 不会建造任何东西，但允许在那边点亮同样的框架，因此回家的路需要自己去找并自己搭。`none` 则完全拒绝在该维度中点亮该框架，这趟旅程只能单程。

**一个框架，多个维度。** 框架与点燃它的物品这一组合决定了维度，所以同一个 `standing_gate`，用打火石点燃与用资源包自己的点火器点燃，会开启两个不同的地方，各有各的颜色。`ignitedByFluid` 同理：两个维度不能用同一种流体认领同一个框架。两个维度认领同一个框架*且*同一个物品是资源包的错误：第二个会被拒绝并在日志中说明，而不是悄悄让其中一个胜出。

破坏框架的任何一个方块都会使传送门熄灭，与原版一样。

### 闸门

*传送门与闸门*

`<namespace>/gates/*.json`

文件路径即闸门的注册名，传送门随后在 `gate` 中引用它。

没有 `dimension` 的闸门也能隐藏天体，而在 1.12.2 中，闸门之后的星球会在 Galacticraft 的星球地图上被拒绝。

此处一次性展示所有键。实际文件只写需要的键。

```json
{
  "dimension": 12,
  "name": "The Ruby Gate",
  "scope": "player",
  "teamless": "player",
  "open": false,
  "unlock": {
    "hold": "mypack:ruby_key",
    "holdIn": "contents",
    "consume": "mypack:ruby",
    "consumeCount": 4,
    "craft": "mypack:ruby_pickaxe",
    "advancement": "mypack:story/ruby",
    "killed": "minecraft:wither",
    "killedCount": 2,
    "killedDrops": "mypack:ruby_key",
    "killedTally": "player",
    "team": "red",
    "objective": "quests",
    "scoreAtLeast": 5,
    "teamAndScore": "alone",
    "data": { "name": "quest.stage", "atLeast": 2 }
  },
  "unlockedMessage": "%dim% is now open",
  "blockedMessage": "You need %item% to enter %dim%",
  "safeReturn": true,
  "unmanned": "global",
  "stayMinutes": 20,
  "stayReset": "day",
  "stayMessage": "%dim%: %time% left",
  "stayWarn": [60, 30, 10, 5],
  "onExpire": { "exit": true, "function": "mypack:time_up", "message": "Your time in %dim% is up" },
  "dropOnLeave": { "keep": ["mypack:ruby_key"], "enderChest": true, "message": "Loot from %dim% stays behind" },
  "environments": ["mypack:ruby_calm"],
  "seasons": ["summer", "autumn"],
  "seasonsIn": "mypack:ruby_realm",
  "stations": true,
  "portalBlocks": ["mypack:ruby_portal"],
  "requires": ["mypack"]
}
```

发往发射控制器且没有人乘坐的火箭（包括货运火箭）由 `unmanned` 判定；有玩家乘坐的火箭则由该玩家判定。

| 键                | 必需 | 值                             | 默认值                           | 作用                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| ----------------- | ---- | ------------------------------ | -------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `dimension`       | 否   | 整数                           | 无                               | 它守卫的维度。没有该键的闸门不守卫任何维度，只锁住指定它的[传送通道](03-blocks-and-items-1.md#传送通道)                                                                                                                                                                                                                                                                                                                                         |
| `name`            | 否   | 字符串                         | 文件名                           | 显示给玩家                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `scope`           | 否   | `player`、`global`、`team`     | `player`                         | 一次针对一名玩家、针对整个世界，还是针对开启者的整个队伍（队伍指数据包 `<namespace>/teams` 文件夹中的一方；玩家可通过列在该方的 `players` 中、使用 `/rdpl team join <名称>`（该方将 `joinable` 设为 false 时除外）、单独使用 `/rdpl team join` 加入 `balance` 中人数最少的一方，或经 `picks` 抽取加入，见 [队伍](08-game-modes.md#谁会加入)）                                                                                                   |
| `teamless`        | 否   | `player`、`refuse`             | `player`                         | 作用域为 `team` 时，不属于任何队伍的玩家如何处理：单独为其解锁，或拒绝通过                                                                                                                                                                                                                                                                                                                                                                      |
| `open`            | 否   | 布尔值                         | `false`                          | `true`：一开始就处于开启状态。`false`：一开始处于关闭状态                                                                                                                                                                                                                                                                                                                                                                                       |
| `unlock`          | 否   | 对象                           |                                  | 开启它的条件。见下文                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `unlockedMessage` | 否   | 字符串                         | `%dim% is now open`              | 开启时显示                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `blockedMessage`  | 否   | 字符串                         | `You need %item% to enter %dim%` | 被拒绝时显示                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `safeReturn`      | 否   | 布尔值                         | `false`                          | `true`：被封锁的返程仍会降落在安全的地方，而不是被拒绝。`false`：被封锁的返程会被拒绝                                                                                                                                                                                                                                                                                                                                                           |
| `unmanned`        | 否   | `allow`、`refuse`、`global`    | `allow`                          | 没有玩家乘坐的火箭飞入此闸门的 `dimension` 时会得到的结果：`allow` 放行，`refuse` 总是将其送回，`global` 则除非闸门对整个世界开放（`open`，或以作用域 `global` 开启；在 `player` 或 `team` 闸门上等同于 `open`）才将其送回。被送回的火箭会像载人火箭一样损失。Galacticraft、Extra Planets 和 GalaxySpace 的火箭（包括 Tier 6、多座位和自定义货运火箭）都按此方式判定。参见 [Galacticraft 火箭](05-creatures-and-hazards-1.md#galacticraft-火箭) |
| `requires`        | 否   | 模组 id 或资源包命名空间的列表 | 无                               | 除非全部存在，否则跳过该闸门                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `portalBlocks`    | 否   | 方块名称列表                   | 所有传送门                       | 将闸门限制在这些传送门方块上，因此同一个维度可以既有受守卫的闸门，也有敞开的闸门                                                                                                                                                                                                                                                                                                                                                                |
| `stayMinutes`     | 否   | 整数                           | 无                               | 闸门 `dimension` 的时间预算，单位为分钟。玩家在该维度中时，时间会以秒为单位递减，并随玩家在下线和重启后保留。预算用尽时，玩家会被送出，并在预算恢复之前拒绝再次进入该维度（见 `stayReset`）。需要 `dimension`；没有它，或值为 0 或更小，日志会说明，且该闸门没有预算                                                                                                                                                                            |
| `stayReset`       | 否   | `never`、`day`、`visit`        | `never`                          | 何时归还已用的时间。`never`：不归还。`day`：主世界每个新的一天开始时。`visit`：玩家每次离开该维度后，因此每次拜访都从完整预算开始。其他任何词都会记入日志，并使用 `never`                                                                                                                                                                                                                                                                       |
| `stayMessage`     | 否   | 字符串                         | `%dim%: %time% left`             | 预算减少时显示在动作栏上。`%dim%` 为闸门的 `name`，`%time%` 为剩余时间，以分钟和秒表示，例如 `0:30`                                                                                                                                                                                                                                                                                                                                             |
| `stayWarn`        | 否   | 整数列表                       | `[60, 30, 10, 5, 4, 3, 2, 1]`    | 显示 `stayMessage` 的剩余秒数。空列表则从不显示。不是数字的条目会被跳过                                                                                                                                                                                                                                                                                                                                                                         |
| `onExpire`        | 否   | 对象                           | 无                               | 预算用尽时发生的事。见下文                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `environments`    | 否   | 环境名称列表                   | 无                               | 除非玩家所在位置有其中一个 [环境](06-the-world-1.md#环境) 处于激活状态，否则闸门拒绝通过；每次检查闸门时都会读取。为空或不存在时不检查。在玩家所在的维度中读取                                                                                                                                                                                                                                                                                  |
| `seasons`         | 否   | 季节名称列表                   | 无                               | 除非当前季节是其中之一，否则闸门拒绝通过。为空或不存在时不检查。在玩家所在的维度中读取，或在 `seasonsIn` 指定的维度中读取                                                                                                                                                                                                                                                                                                                       |
| `seasonsIn`       | 否   | 维度名称                       | 玩家所在的维度                   | 仅在 `seasons` 时生效：读取季节时钟的资源包维度，例如 `mypack:ruby_realm`。环境始终按玩家所站的位置读取                                                                                                                                                                                                                                                                                                                                         |
| `stations`        | 否   | 布尔值                         | `false`                          | `true`：闸门同时守护其 `dimension` 的 [空间站](06-the-world-1.md#空间站)，这些空间站的维度 id 在建造空间站时生成。`false`：只守护其自身的维度。需要 `dimension` 和 Galacticraft                                                                                                                                                                                                                                                                 |
| `dropOnLeave`     | 否   | `true` 或对象                  | 无                               | 标记玩家在该维度中获得的物品，并在其离开时将其掉落。`true` 采用下方所有默认值。需要 `dimension`；没有它则日志会说明，且不标记任何物品                                                                                                                                                                                                                                                                                                           |
| `when`            | 否   | 对象                           | 无                               | 与卡片的 `when` 相同的条件，在玩家尝试通过时检查。其 `script` 成员（`script` 或 `scriptFile`，附带 `args` 和 `include`）在脚本返回假值时拒绝该玩家。脚本失败时不拒绝任何人                                                                                                                                                                                                                                                                      |

`unlock` 接受 `hold`（必须手持的物品）、`holdIn`（`inventory`，默认值；或 `contents`：使用 `contents` 时，玩家携带的袋子或其他容器物品中的物品也会计入，而不仅是散放在背包里的物品）、`consume` 及其 `consumeCount`（`1`）、`craft`（必须合成过的物品）、`smelt`（从熔炉中取出的物品）、`pickup`（从地面捡起的物品）、`use`（在空中或方块上右键使用的物品）、`advancement`，以及 `killed`（一个实体名称、`#monster` 这样的类别、`team:<team>` 或 `tag:<tag>`，例如 `"killed": "tag:boss"`；谁击杀了该实体，闸门就为谁开启，因此一个首领可以掌管通往某个世界的钥匙）及其 `killedCount`（`1`，一只不够时使用），按作用域所定的方式按玩家或整个世界统计。`killedRank`（生物等级的名称）只统计击杀该等级生物的次数，单独使用时不需要 `killed`，即可统计任何该等级生物的击杀。添加 `killedDrops`（一个物品名称）后，被计入的击杀会在击杀者脚边放下该物品，而不是开启闸门，并且计数重新开始，因此钥匙可以再次获得，并交给从未参与战斗的人；对同一物品使用 `hold` 或 `consume` 设置闸门，即可让它成为钥匙。`%item%`、`%mob%` 和 `%dim%` 会自动填入。生物掉落的钥匙在这里无需特殊处理：让生物掉落该物品，再用 `hold` 或 `consume` 设置闸门即可。`team`，以及与 `scoreAtLeast` 搭配的 `objective`，会为属于该计分板队伍、且在该目标中的分数不低于该值的玩家开启闸门，条件与卡片的 `when` 相同；两者也可以单独使用。`notTeam`、`anyTeam`、`tag` 和 `scoreOf` 在此同样适用，与配方锁中一样：`team` 可以是一个名称或列表，`notTeam` 指定玩家不能所在的队伍，`anyTeam`（`true`）要求玩家属于某个队伍，`tag` 要求给出的每个计分板标签，将 `scoreOf` 设为 `team` 时读取玩家所在队伍的那一行。这些条件在玩家穿过时检查，之后闸门会像其他解锁一样按其作用域开启。作用域为 `team` 时，解锁归开启者所在的队伍：队伍中的每个人都能通过，包括之后加入的玩家；不属于任何队伍的玩家则只为自己解锁。`teamAndScore` 决定这两者如何计算：`alone`（默认）时它们可以单独开启闸门；`with` 时它们成为附加条件，只有在满足另一个解锁键，且玩家也在该队伍并达到该分数之后，闸门才会开启。`killedTally` 设为 `team` 时，击杀者所在队伍的击杀会合计计入 `killedCount`，而不是按每名玩家各自计算（默认 `player`）；不属于任何队伍的击杀者仍单独计数。`teamless` 设为 `refuse` 时，作用域为 `team` 的闸门会拒绝不属于任何队伍的玩家，而不是让其只为自己解锁（默认 `player`）。

`unlock` 还接受 `worn`，即玩家必须穿戴的物品名称：盔甲槽中的物品，或安装了 Baubles 时其任一槽中的物品。不带元数据的名称视为元数据 0。带元数据的名称（如 `"mypack:ruby_ring:1"`）需要该元数据，`:*` 则接受任何元数据。玩家穿戴着它时，闸门对其开放。默认情况下，穿戴着该物品走过传送门或传送通道，也会像其他解锁一样，在其范围内永久解锁闸门。将 `unlock` 中的 `each` 设为 `true` 可关闭此行为：每次都必须穿戴该物品，不会记住任何东西，脱下后闸门即重新关闭。当 `worn` 是闸门唯一的要求时，`blockedMessage` 中的 `%item%` 会显示该物品的名称。不存在的物品名称会记入日志，此时穿戴该物品也无法打开闸门。没有 `worn` 的 `each` 会记入日志，且不起作用。

```json
{
  "dimension": 12,
  "unlock": { "worn": "minecraft:iron_helmet", "each": true }
}
```

`unlock` 还接受 `data`，即一个同步值检查或其列表，写法见[同步数据](05-creatures-and-hazards-1.md#同步数据)。它不会打开闸门：这是玩家每次尝试通过时都会检查的额外条件，因此即使闸门已开放，或玩家已解锁它，只要某项检查不成立，仍会用 `blockedMessage` 将其挡回。

**时间预算。** `onExpire` 接受以下键。其中的脚本成员写法与[任意定义中的脚本](09-control-1.md#任意定义中的脚本)相同。

```json
{
  "onExpire": {
    "exit": true,
    "function": "mypack:time_up",
    "scriptFile": "scripts/time_up.js",
    "args": { "grace": 60 },
    "include": ["scripts/lib/gates.js"]
  }
}
```

| 键           | 必需 | 值                         | 默认值                     | 作用                                                                                                                                                                                                             |
| ------------ | ---- | -------------------------- | -------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `exit`       | 否   | 布尔值                     | `true`                     | `true`：将玩家送回主世界中的床或世界出生点。他们会先离开任何载具，载具箱子中的物品也会随之带走。`false`：玩家不会被移动。移动失败时日志会发出警告                                                                |
| `function`   | 否   | 函数 ID                    | 无                         | 在消息之后以该玩家的身份运行此函数                                                                                                                                                                               |
| `script`     | 否   | JavaScript 文本            | 无                         | 预算用尽时以玩家身份运行的内联脚本，在消息和 `function` 之前运行。返回 `"cancel"` 的脚本会让玩家在该次停留的剩余时间内留在原地：不会被送出，消息和 `function` 也都不运行。脚本失败会记录到日志，且不产生任何改变 |
| `scriptFile` | 否   | `scripts/` 下的 `.js` 文件 | 无                         | 与 `script` 的运行方式相同，从资源包中的文件读取。`script` 与 `scriptFile` 二者只能给一个                                                                                                                        |
| `args`       | 否   | 对象                       | 无                         | 以 `args` 的形式传给脚本                                                                                                                                                                                         |
| `include`    | 否   | 文件或文件列表             | 无                         | `scripts/` 下先于脚本运行的 `.js` 文件，与脚本处于同一作用域                                                                                                                                                     |
| `message`    | 否   | 字符串                     | `Your time in %dim% is up` | 时间预算耗尽时显示在动作栏上；玩家在预算已用完时每次尝试进入，都会再次显示。`%dim%` 为闸门的 `name`。留空则不显示任何内容                                                                                        |

**留下的战利品。** 使用 `dropOnLeave` 时，玩家在该维度中拾取、合成、熔炼或从容器中取出的物品会被标记。玩家离开该维度时，身上每件被标记的物品都会掉落在其站立处，并有短暂延迟后才能再次拾取，同时显示 `message`。装在潜影盒或其他物品容器中的被标记物品同样计入，携带被标记物品的船或矿车无法离开。被标记的物品在被丢弃前带有一个标签，因此不会与未标记的物品堆叠。开启 `keepInventory` 的玩家死亡时，被标记的物品会掉落在死亡处。玩家携带的物品指其物品栏、盔甲和双手，其所骑载具上的箱子，以及安装了 Baubles 时 Baubles 所装备的槽位。`dropOnLeave` 接受以下键。

| 键           | 必需 | 值           | 默认值                         | 作用                                                                                                                               |
| ------------ | ---- | ------------ | ------------------------------ | ---------------------------------------------------------------------------------------------------------------------------------- |
| `keep`       | 否   | 物品名称列表 | 无                             | 永远不会被标记的物品，写作 `modid:name`，且无论伤害值如何都会匹配该物品。不是已知物品或没有 `modid:` 的名称会记入日志并被忽略      |
| `enderChest` | 否   | 布尔值       | `true`                         | `true`：玩家离开时，末影箱中被标记的物品也会掉落。`false`：它们留在末影箱中。开启 `keepInventory` 的死亡永远不会掉落末影箱中的物品 |
| `message`    | 否   | 字符串       | `Loot from %dim% stays behind` | 至少掉落一件物品时显示在动作栏上。`%dim%` 为闸门的 `name`，`%count%` 为物品数量。留空则不显示任何内容                              |

**传送通道用的闸门。** [传送通道](03-blocks-and-items-1.md#传送通道)在 `gate` 中指定一个闸门，在该闸门对玩家打开之前一直对其锁定，范围、解锁规则和提示信息与传送门相同。给同一网络的所有传送通道指定同一个闸门，就能把整个网络当作一体锁上。要通过在传送通道处消耗物品来打开闸门，请把该传送通道方块列入 `portalBlocks`，并给闸门设置 `consume` 物品。下面这个闸门没有 `dimension`，传送通道方块用 `"gate": "mypack:northgate_network"` 指定它：

```json
{
  "name": "Northgate Network",
  "scope": "player",
  "unlock": { "consume": "minecraft:emerald", "consumeCount": 3 },
  "portalBlocks": ["mypack:northgate"]
}
```

`/rdplserver gate list` 对没有维度的闸门显示 `-`。

## Rubic 世界

*世界*

`terrain` 设置中的 `rubicWorld` 会把维度的世界重建为 16×16×16 的立方体，而不是 256 格高的区块柱，因此它的地板和天花板可以位于资源包指定的任何位置。地形生成本身没有改变：原版的生成器和其他模组的世界生成照常运行，产生相同的陆地，只是在它的上方和下方多了世界。

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "rubicWorld": true,
    "worldMinHeight": -1024,
    "worldMaxHeight": 1024,
    "rubicWorldDimensions": [0, -1],
    "rubicWorldDimensionsAreBlacklist": false,
    "terrainOffset": 0
  }
}
```

所有键都位于 `terrain` 分组中，与其他键一样写在世界模板的 `settings` 块里：

| 键                                 | 值                     | 默认值  | 作用                                                                                                                                                      |
| ---------------------------------- | ---------------------- | ------- | --------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `rubicWorld`                       | 布尔值                 | `false` | `true`：启用 Rubic 世界。`false`：不启用                                                                                                                  |
| `worldMinHeight`                   | 整数，16 的倍数        | `-64`   | 世界地板                                                                                                                                                  |
| `worldMaxHeight`                   | 整数，16 的倍数        | `320`   | 世界天花板                                                                                                                                                |
| `rubicWorldDimensions`             | 整数列表               | 空      | 哪些维度变为 Rubic。为空表示每个维度                                                                                                                      |
| `rubicWorldDimensionsAreBlacklist` | 布尔值                 | `false` | `true`：将该列表视为需要排除的维度。`false`：列表中的维度会生成 Rubic 世界                                                                                |
| `terrainOffset`                    | 整数，非负的 16 的倍数 | `0`     | 将整个原版地形窗口向上平移。适用于普通的分层预设：设为 `272` 的平坦世界，其地表约在 y 275，高于原版的天花板。预设要求的装饰和结构仍然在其未平移的高度生成 |

**高度。** `worldMinHeight` 必须低于 `worldMaxHeight`，两者都必须是 16 的倍数，并且都要在配置中 `rubicHeightLimit` 允许的范围内（默认上下各 `4096` 格；仅限配置，绝不是资源包的键）。否则会被拒绝并在日志中留下一行，世界将以 `-64` 到 `320` 创建。高度是有代价的：每 16 格就是每根区块柱中多出的一个立方体，所以内存、磁盘和预生成时间都随之增长，`rubicHeightLimit` 的配置注释中给出了具体数字。

**地形窗口。** 维度自身的生成器保持自己的高度，主世界为 256 格，而 `terrainOffset` 平移的正是这个窗口。`worldMinHeight` 和 `worldMaxHeight` 只会在窗口的周围增加空间，绝不会在窗口内部。抬高天花板并不会抬高陆地，只是增加天空；降低地板也不会加深生成器挖出的洞穴，只是增加深层世界。海平面同样位于窗口之内，所以它会随 `terrainOffset` 一起移动，并且由世界类型决定，而不是由任何 Rubic 键决定。要让地表在世界中更高，请提高 `terrainOffset`。要在其上方或下方留出更多空间，请调整高度。窗口之外的每个立方体仍然会在每根区块柱中生成并计算光照，所以更高的天花板无论上面有没有东西填充，都要花费预生成时间，而一旦 `skyStone` 填充了它，还要额外占用内存和磁盘。

**平移后的窗口对其他模组的影响。** 填充（population）在区块柱上运行，所以其他模组注册的每个生成器仍然在每个区块中运行一次，坐标不做任何换算。改变的是它自己的计算落在哪里。通过最高固体方块或降水高度向世界询问地面位置的生成器会跟随平移后的地形：这两者都能识别 Rubic，涵盖了树木、花朵和大多数装饰。计算绝对高度的生成器，包括常见的 y 低于 64 的随机矿石模式，仍会在那个高度写入，而平移之后那里是远在陆地之下的填充物或深层世界。海平面同样不会被平移，所以拿它做判断的生成器读到的是未平移的数值。这些写入还会落在填充所保持加载的立方体之外，并在区块柱填充期间引入它们自己的立方体。较大的 `terrainOffset` 适合自己描述生成过程的资源包，而不适合叠加在另一个资源包的世界生成之上。若只是想要空间，向下更划算：窗口下方是一个完整的生成器，有它自己的石头、洞穴、矿脉、含水层和地牢，并且地表仍保持在其他所有生成器所假定的高度；而窗口上方的空间是需要资源包自己去布置的景观。

**Galacticraft 着陆。** 在 Rubic 世界中，Galacticraft 登陆器、降落伞和降落箱抵达的高度（900、250 和 220 格）会被 `terrainOffset` 抬高；这些高度以及维度自身的 `landingHeight` 都会被限制在世界顶部以下 8 格，因此玩家永远不会落在世界之上，或偏移后的地形窗口之内。

**每个存档决定一次。** 维度是否为 Rubic 以及它的高度是多少，会在它第一次加载时写入存档，此后固定不变：即使移除了资源包，Rubic 世界仍然是 Rubic，并且它的高度之后无法更改。主世界以外的维度采用主世界的高度。已有的 Anvil 陆地不会被转换：Rubic 把陆地保存在它自己的 `region2d`/`region3d` 文件中，所以已经以 Anvil 形式生成过的维度会重新开始它的地形。请只为新世界启用它。

**排除维度。** 未列入 `rubicWorldDimensions` 的维度在同一个存档中保留它普通的 Anvil 世界，Rubic 与 Anvil 维度可以自由混用。对于那些其生成器写入区块内部结构而不是走普通填充流程的维度，这是正确的做法。与该列表无关，如果某个世界的服务端类被另一个模组替换了，它会被跳过，并在日志中留下一行说明。

**窗口之外的空间。** 生成器自身的范围保持其通常的形态，Rubic 世界在其周围增加的空间，会用该范围终止处的方块填充：主世界下方是石头，上方是空气。顶部以基岩封住的维度，尤其是下界，被视为封闭的，所以它上方的空间保持为空，而不是塞满屋顶之下的下界岩。屋顶本身不受影响。`deepStone` 指定窗口下方空间的方块，`skyStone` 指定窗口上方空间的方块。

**CubicChunks。** 不支持同时运行两者。安装了 CubicChunks 而资源包要求 `rubicWorld` 时，加载会停止并给出提示：请移除 CubicChunks，或者从资源包中去掉 `rubicWorld`，让 CubicChunks 来创建世界。

### 将世界迁移到 CubicChunks 及迁回

*Rubic 世界*

**文件名。** Rubic 世界把它的区块柱保存在 `region2d/<x>.<z>.2rdr` 中，把它的立方体保存在 `region3d/<x>.<y>.<z>.3rdr` 中。对于其区域文件放不下的条目，会放入它旁边的一个文件夹，该文件夹以文件名加上 `.ext` 命名。在这些名称出现之前创建的世界使用 `.2dr` 和 `.3dr`：模组会在维度加载时自行重命名这些文件和文件夹，每个维度在日志中留下一行，所以旧世界无需手动处理。

**打开的区域文件。** 配置 `chunks` 类别中的 `regionCacheLimit` 限制 Rubic 世界同时保持打开的区域文件数量，最大 `8192`。每个打开的文件大约占用 16 kB 内存和一个文件句柄，而玩家在常见的视距下会用到约三十个，因此繁忙的世界需要几百个。模组会在 64 与该上限之间自行调节：堆内存宽裕时多保持一些，吃紧时就放掉一些文件，并且从不会要求超过机器所允许的打开文件上限的四分之一。默认值 `0` 把上限交给模组决定。

**打开 CubicChunks 世界。** 当资源包要求 `rubicWorld`，而正在打开的世界被标记为 CubicChunks 世界时，模组会在做任何事之前先询问，方式与 Forge 询问缺失的注册表条目相同：单人游戏中是一个确认界面，专用服务器上则是一条控制台消息，用 `/fml confirm` 或 `/fml cancel` 回答，或者提前用 `-Dfml.queryResult=confirm` 回答。选择确认后，Forge 的世界备份会以 zip 形式写入 saves 文件夹，世界就地转换为 Rubic 世界，然后继续加载。选择拒绝后，加载停止，世界不会有任何改动。

**转换器。** 同样的转换及其逆向转换，也可以在游戏之外运行。仓库附带了 [`scripts/convert_rubic_world.py`](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/tree/1.12.2-1.0-Release/scripts)，它可以把 Rubic 世界转换为 CubicChunks 世界，或把 CubicChunks 世界转换为 Rubic 世界。它只需要 Python 3，别无其他。请先关闭游戏并备份世界，然后先看一遍试运行的结果，再正式运行。

```
python3 scripts/convert_rubic_world.py to-cubic "saves/My World" --dry-run
python3 scripts/convert_rubic_world.py to-cubic "saves/My World"
```

| 参数             | 作用                                  |
| ---------------- | ------------------------------------- |
| `to-cubic`       | Rubic 世界变为 CubicChunks 世界       |
| `to-rubic`       | CubicChunks 世界变为 Rubic 世界       |
| `<world folder>` | 存档文件夹，即包含 `level.dat` 的那个 |
| `--dry-run`      | 打印每一处改动，但不做任何改动        |

**它会改动什么。** 在每个维度中，区域文件及其 `.ext` 文件夹采用另一方的名称（Rubic 为 `.2rdr` 和 `.3rdr`，CubicChunks 为 `.2dr` 和 `.3dr`），`data/rdplRubicData.dat` 变为 `data/cubicChunksData.dat`，或者反过来，高度保持不变，存储格式和兼容生成器按另一个模组的命名方式命名。最后，`level.dat` 和 `level.dat_old` 中的标记在 `isRubicWorld` 与 `isCubicWorld` 之间互换。立方体和区块柱本身不会被重写。

**它会拒绝什么。** `level.dat` 标记与所要求方向不符的世界、另一个模组所没有的存储格式或兼容生成器，以及目标已存在的重命名。拒绝不会改变任何东西，被中断的运行可以重复执行。

**不会延续的内容。** 转换后的世界只保留两个模组都能理解的内容。资源包定义的方块和维度在纯 CubicChunks 下并不存在，并且每个模组都会为对方保存的立方体重新计算光照。

### 立方体流式加载

*Rubic 世界*

**立方体流式加载。** 五个 `chunks` 键决定立方体如何送达玩家，以及何时再次释放。它们只在 Rubic 世界中起作用，默认值就是该子系统调校时所用的数值，所以不去动它们的资源包不会付出任何代价。

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "verticalCubeLoadDistance": 8,
    "cubesSentPerTick": 649,
    "cubeGenMillisPerRound": 50,
    "cubeGCInterval": 200,
    "forcedColumnCubeRange": [-4, 12]
  }
}
```

| 键                         | 值                     | 默认值 | 作用                                                                                                                                                                                          |
| -------------------------- | ---------------------- | ------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `verticalCubeLoadDistance` | 整数，单位为立方体     | `8`    | 区块加载票据在玩家上方和下方各保持多少个立方体。同名的视频设置滑块是客户端自己的视距，由游玩的人而不是资源包设定                                                                              |
| `cubesSentPerTick`         | 整数，单位为立方体     | `649`  | 一刻内最多可向玩家发送多少个立方体。调高它会更快填满视野范围，也会让每刻的数据包更大；数据包仍会在 1024 个立方体或 512 KB 处拆分，以先到者为准                                                |
| `cubeGenMillisPerRound`    | 整数，单位为毫秒       | `50`   | 一刻最多可以花多长时间生成玩家正在等待的立方体                                                                                                                                                |
| `cubeGCInterval`           | 整数，单位为刻         | `200`  | 无人注视的立方体多久被释放一次                                                                                                                                                                |
| `forcedColumnCubeRange`    | 两个整数，单位为立方体 | 未设置 | 区块加载票据为某一列强制加载时，在没有玩家注视该列期间保持的最低和最高立方体 Y 值，例如服务器重启后或其所有者不在时的 FTB 区块加载器。未设置时该处不保持任何立方体。每个票据最多 400 个立方体 |

**客户端。** 视频设置中新增了一个垂直渲染距离滑块，是渲染距离在垂直方向上的对应项（即配置中的 `verticalCubeLoadDistance`，由游玩的人决定）。`terrain` 分组中的其余所有内容，包括预生成、世界物理、出生点和边界，对 Rubic 世界依然照常适用。

## 深层世界

*世界*

另外九个 `terrain` 键会用现代风格的生成来填充 Rubic 世界在原版地形窗口周围开辟出的空间。它们只在 Rubic 世界中起作用：

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "rubicWorld": true,
    "worldMinHeight": -64,
    "worldMaxHeight": 1024,
    "deepStone": "mypack:slate",
    "skyStone": "minecraft:end_stone",
    "skyShape": "islands",
    "skyIslands": 0.05,
    "skyThickness": 3.0,
    "skyHeights": [400, 800],
    "noiseCaves": "world",
    "deepRavines": true,
    "oreVeins": ["minecraft:iron_ore,,mypack:slate@1,-56,20"]
  }
}
```

| 键             | 值                                       | 默认值    | 作用                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| -------------- | ---------------------------------------- | --------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `deepStone`    | `namespace:block`，元数据写作 `@meta`    | 无        | 窗口下方世界所用的方块，例如资源包自己的深板岩。它在窗口最低的八层中与窗口的石头渐变过渡，就像现代版本混合深板岩那样                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `skyStone`     | `namespace:block`，元数据写作 `@meta`    | 无        | 窗口上方世界在其表面之下所用的方块，由雕刻下方深层世界的同一种噪声塑造成漂浮的陆地，所以那里是洞穴的地方，这里就是岛屿。留空则窗口上方的空间保持为空，一如既往。陆地带有该区块柱自己的地表，即取自生物群系的顶层方块及其下的三层，所以主世界的岛屿读起来是草方块覆盖泥土再覆盖这种方块。生物群系或洞穴区域可以指定自己的 `skyStone`、`skyIslands` 和 `skyThickness`，这样一个高度带或一个区域就带有自己的岛屿，按区块柱解析，区域优先于高度带，高度带优先于生物群系。这些岛屿本身也会被装饰：窗口上方的每个立方体都会针对该立方体内的表面运行生物群系自己的特征，所以树木、草、花、蘑菇、芦苇和各类斑块会落在岛上，而不是像原版那样沿区块柱向下散布；而那里的生物群系高度带会按自己的数量进行装饰。生物群系自己的附加内容也会在那里运行，而不只是共用的那些：沙漠水井、丛林西瓜、黑森林的茂密树冠和蘑菇、针叶林巨石、冰雪生物群系上的冰刺，以及各生物群系放置的高大花草。岛屿绝不会由会掉落的方块构成：生物群系的表面本应是沙子或沙砾的地方，岛屿使用砂岩，其他情况则使用它自己的 `skyStone`，因为没有什么能在半空中托住一个会掉落的方块。兽群以同样的方式按立方体放置，所以动物在陆地生成的同时就出现在岛上。表层深度随噪声在一到四格填充方块之间变化，所以岛屿的边缘不是均匀的一层壳，并且这层壳是沿坡面测量而不是笔直向下，所以陡峭的坡面会保留它的土壤，而不会薄到消失。表面遵循天空自身报告的任何生物群系，依次是洞穴区域、按高度分带的生物群系，然后是下方的区块柱，所以在天空区域中指定 `minecraft:mesa`，就能在任何高度得到由带状黏土构成的岛屿，与地面上的条带相同；指定沙漠则得到它的沙子，并因为没有什么能在半空中托住会掉落的方块而变为砂岩。动物会在其上定居，这可以用 `spawning` 分组中的 `skyAnimals` 关闭。天空中有多少会变成陆地由 `skyIslands` 决定，其默认值 0.5 是一片群岛：在生成的世界上，窗口上方大约八分之七的立方体是空的，最满的一层接近三分之一，所以天空是用来飞越的，而不是用来行走的。把它降到 0.2 附近，这个高度带就会闭合成起伏的天花板，上面立着丘陵，中间约五分之四是实心的，这可以用来建造，但已经不再是岛屿。岛屿在 `worldMaxHeight` 之下八格处停止，所以顶部不会被平切在天花板上，树木和植物上方也有空间；`caves` 则和以前一样填满到天花板。每个 Rubic 维度都有自己的窗口，所以这会填充每个窗口的上方：在窗口高 128 的下界，那就是基岩屋顶之上的空间，而打开天花板的接缝会清除屋顶本身 |
| `skyShape`     | `islands` 或 `caves`                     | `islands` | 窗口上方的世界被塑造成什么形态。`islands` 是漂浮的陆地。`caves` 是被洞穴贯穿的实心岩石，即把深层世界自己的处理方式翻转向上，实心比例约为 86%，与深层世界的岩石与洞穴之比相同。两种情况下都不会有任何东西被淹没，因为窗口之上不会查询含水层。仅当 `skyStone` 指定了方块时才会读取                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `skyIslands`   | 数字，`-1` 到 `1`                        | `0.5`     | 天空聚集成岛屿的难易程度。越低，岛屿铺开在越多的天空中，其下的阴影也越深；越高，则岛屿越少越小。默认值使得大约八分之七的立方体为空，峰值接近三分之一；在 `0.2` 附近，这个带会闭合成带丘陵的天花板，中间约五分之四是实心的。仅当 `skyStone` 指定了方块且 `skyShape` 为 `islands` 时才会读取                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `skyThickness` | 数字，`0` 到 `8`                         | `2.0`     | 岛屿有多厚实。越高，岛屿越饱满；越低，岛屿越空心，边缘也薄到消失。仅当 `skyStone` 指定了方块且 `skyShape` 为 `islands` 时才会读取                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `skyHeights`   | 两个整数，先最低后最高                   | 无        | 岛屿所能达到的最低和最高方块，从窗口底部起算，与 `oreVeins` 的高度计算方式相同。留空则填满窗口上方的整个世界，在很高的世界中，这是一大片天空。仅当 `skyStone` 指定了方块时才会读取                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `noiseCaves`   | `off`、`deep`、`world`                   | `off`     | 现代风格的噪声洞穴：奶酪洞穴、意面隧道、靠近地表的洞口，以及大型洞室中的石柱。`deep` 只在窗口下方雕刻，`world` 则雕刻整个世界                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `deepRavines`  | 布尔值                                   | `false`   | 在窗口下方的世界中切出原版风格的峡谷，即又长又陡的深谷。峡谷穿过深层世界自己的流体时会采用它们：在熔岩线以下充满熔岩，在其上方则保留含水层的水或其压力墙，所以它绝不会把切开的地方排干。现代版本只在窗口内部雕刻峡谷，所以除非为 `true`，深层世界没有峡谷。`false`：窗口下方不切出峡谷                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `oreVeins`     | `ore,extra,filler,lowest,highest` 的列表 | 无        | 大型带状矿脉，主要是 `filler` 方块，其中散布着 `ore`，并有很小的几率出现 `extra`，后者可以留空。高度从窗口底部起算，所以负数会到达深层世界                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |

水和熔岩在那里表现得合乎情理。大量熔岩填满最低的几层，其上的洞穴带有局部含水层，采用现代版本使用的同一套采样点与压力机制，移植自 26.1.2，所以一潭潭静水位于各自的水位，凡两个水位相遇或水与熔岩相遇之处，都有由噪声塑造的深层石头墙。在海洋之下，洞穴会向海平面方向淹没，就像现代版本把含水层与地表联系起来那样。

**按维度设置。** `deepStone`、`noiseCaves`、`skyStone`、`skyShape`、`deepRavines` 和 `oreVeins` 各自既可以接受单个值也可以接受列表，写作 `dimension=value` 的列表条目只对该维度生效。只要有任何条目指明了某个维度，这些条目就完全决定该维度的取值，未指明维度的条目在那里被忽略，所以只写 `"1="` 而后面什么都没有，就是为该维度关闭这个键。没有写维度的值会作用于除末地以外的每个 Rubic 维度，末地保持虚空，除非资源包点名指定：填满末地就等于终结末地，而且被填满的末地还会使原版的末地折跃门搜索失效，因为它会从 1024 格处向回走，只要还不断遇到含方块的区块就会一直走下去。点名指定它，你就会得到你所要求的。

将 `noiseCaves` 设为 `true` 后，深层世界还会生成现代风格的怪物房间，窗口下方每根区块柱约尝试四次，距离世界地板不到六格的地方不会生成，所以地牢刷怪笼及其箱子战利品会像现代版本那样出现在深层洞穴中。

`world` 范围还会废除两项会与重做后的洞穴冲突的原版遗留行为。原版在 y 10 以下的洞穴中倾倒的熔岩改由含水层判定，所以旧的熔岩窗口消失了；而原版的地下水湖，包括地表池塘，也不再生成，就像现代版本取消了它们一样；含水层自己的水池取而代之。

`deep` 范围保持原版的带不变，包括熔岩窗口，只封住两者相接的接缝。窗口最低一层上的熔岩或水，如果正下方有一个敞开的深层洞穴，就会变成深层石头，这样窗口就不会向下方的洞穴排空。

## 洞穴区域

*世界*

`<namespace>/caveregions/*.json`

文件路径即区域的名称，世界生成条目随后在 `caveRegions` 中引用它。其中的裸名称取该条目自己的命名空间。

在地下绘制具名区域，是现代洞穴生物群系在资源包中的对应物。地下被划分为圆角的单元格，宽 `caveRegionCells` 格、高 `caveRegionCellsY` 格，两者都是 `terrain` 键，每个单元格按权重掷出一个区域，或者不掷出区域。区域所做的一切都确定性地来自种子，所以区块之间彼此一致，而无需跨边界写入。

### 区域文件

*洞穴区域*

此处一次性展示所有键。实际文件只写需要的键。

```json
{
  "weight": 3,
  "minHeight": -56,
  "maxHeight": 16,
  "dimensions": [0],
  "biome": "minecraft:mushroom_island",
  "floorCover": "minecraft:mycelium",
  "floorChance": 0.8,
  "ceilingCover": "minecraft:brown_mushroom_block",
  "ceilingChance": 0.3,
  "coverReplace": ["minecraft:stone", "mypack:slate"],
  "waterLevel": -24,
  "keepDefaultSpawns": false,
  "spawns": [
    { "entity": "minecraft:mooshroom", "type": "creature", "weight": 12, "min": 2, "max": 4 }
  ],
  "structures": [
    { "structure": "mypack:cave_shrine", "weight": 3 },
    "mypack:cave_well"
  ],
  "structureChance": 0.5,
  "structureLoot": "mypack:chests/cave_shrine",
  "skyStone": "minecraft:sandstone",
  "skyIslands": 0.2,
  "skyThickness": 2.0,
  "ambientSound": "minecraft:block.water.ambient",
  "soundChance": 0.02,
  "particle": "dripWater",
  "particleChance": 0.002
}
```

| 键                  | 值               | 默认值           | 作用                                                                                                                                                                                                                                                                                               |
| ------------------- | ---------------- | ---------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `weight`            | 整数             | `1`              | 该区域赢得的单元格份额。`0` 表示关闭它                                                                                                                                                                                                                                                             |
| `minHeight`         | 整数             | 世界地板         | 区域所存在的高度带的底部                                                                                                                                                                                                                                                                           |
| `maxHeight`         | 整数             | `48`             | 该高度带的顶部。中心位于高度带之外的单元格绝不会选中该区域                                                                                                                                                                                                                                         |
| `dimensions`        | id 或名称列表    | 全部             | 区域出现在哪些维度中，按 id 或资源包维度文件的 `namespace:name` 指定                                                                                                                                                                                                                               |
| `floorCover`        | 方块             | 无               | 替换区域内洞穴地面的顶层方块                                                                                                                                                                                                                                                                       |
| `floorChance`       | 0.0 到 1.0       | `1.0`            | 地面有多大比例被覆盖                                                                                                                                                                                                                                                                               |
| `ceilingCover`      | 方块             | 无               | 替换区域内的洞穴天花板方块                                                                                                                                                                                                                                                                         |
| `ceilingChance`     | 0.0 到 1.0       | `1.0`            | 天花板有多大比例被覆盖                                                                                                                                                                                                                                                                             |
| `coverReplace`      | 方块列表         | 任何类石头的方块 | 覆盖物可以替换什么                                                                                                                                                                                                                                                                                 |
| `waterLevel`        | 整数             | 无               | 固定区域内每个含水层采样点的水位，使其洞穴淹没到这个高度。水位会被限制在熔岩地面之上两格到海平面之下一格之间（y 62，再加上任何 `terrainOffset`），所以更高的值淹得也不会比这更高。区域与干燥洞穴相接处的墙，由与现代含水层相同的压力噪声塑造，并且水绝不会碰到熔岩地面。需要开启 `noiseCaves`      |
| `spawns`            | 列表             | 无               | 在区域内生成的生物，条目与生物群系的 `spawns` 所接受的相同：`entity`、`type`（monster、creature、ambient 或 water）、`weight`，以及表示群体大小的 `min` 和 `max`。在地形窗口之下，能看见天空的位置交给生物群系处理，覆盖物也是如此；在窗口之上，唯一的陆地就是天空生成的陆地，该列表也适用于露天处 |
| `keepDefaultSpawns` | 布尔值           | `false`          | `true`：在区域自己的列表之外保留生物群系原有的生成列表。`false`：区域的列表在区域内完全取代它                                                                                                                                                                                                      |
| `structures`        | 列表             | 无               | 每个区域单元格放置一次的结构，位于单元格的中心，并吸附到洞穴地面，就像现代版本给洞穴生物群系配上地标那样。条目是 `namespace:name` 模板，或用 `{ "structure": "...", "weight": 3 }` 在多个之间选择                                                                                                  |
| `structureChance`   | 0.0 到 1.0       | `1.0`            | 区域中每个单元格实际得到其结构的几率                                                                                                                                                                                                                                                               |
| `structureLoot`     | `namespace:path` | 无               | 已放置结构内的每个箱子在第一次被打开时所用的战利品表                                                                                                                                                                                                                                               |
| `respawn`           | 对象             | 无               | 玩家清空后，把已放置的结构恢复回来。[重生结构](07-generating-the-world.md#重生结构)                                                                                                                                                                                                                |
| `biome`             | 生物群系名称     | 无               | 区域在其体积内报告的生物群系，以 3D 生物群系的形式写入立方体。赋予区域自己的树叶、草和水的颜色、音乐和环境音效，并让原版的生成权重读取它。其上方的地表不受影响，因为只有区域所占据的单元格会被写入                                                                                                 |
| `skyStone`          | 方块             | 世界设置         | 此区域内天空岛屿在其表面之下所用的方块，所以一个区域可以带有自己的岛屿                                                                                                                                                                                                                             |
| `skyIslands`        | `-1` 到 `1`      | 世界设置         | 区域内的岛屿阈值。越低，聚集的陆地越多                                                                                                                                                                                                                                                             |
| `skyThickness`      | `0` 到 `8`       | 世界设置         | 区域岛屿有多厚实                                                                                                                                                                                                                                                                                   |
| `ambientSound`      | 音效名称         | 无               | 不时向站在区域内的玩家播放的音效，就像现代生物群系添加它们自己的洞穴音效那样。由服务器只发送给那名玩家                                                                                                                                                                                             |
| `soundChance`       | 0.0 到 1.0       | `0.0111`         | `ambientSound` 每刻播放的几率                                                                                                                                                                                                                                                                      |
| `particle`          | 粒子名称         | 无               | 在区域内的玩家周围显示的粒子，是游戏的粒子名称之一，例如 `dripWater`、`happyVillager` 或 `depthsuspend`。只有区域内的空气会显示它                                                                                                                                                                  |
| `particleChance`    | 0.0 到 1.0       | `0.00625`        | 现代生物群系的粒子密度：每刻在 16 格范围内约 667 个位置，按每 10 刻一步统计，其中这一比例的位置会显示粒子。统计数量上限为每 10 刻 200 个位置，所以高于约 0.03 的值不会再有区别                                                                                                                     |

### 单元格

*洞穴区域*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "caveRegionCells": 128,
    "caveRegionCellsY": 64,
    "caveRegionPlainWeight": 4
  }
}
```

| 设置                    | 类型           | 默认值 | 作用                                                                                                                                      |
| ----------------------- | -------------- | ------ | ----------------------------------------------------------------------------------------------------------------------------------------- |
| `caveRegionCells`       | 整数，单位为格 | `128`  | 区域单元格有多宽                                                                                                                          |
| `caveRegionCellsY`      | 整数，单位为格 | `64`   | 区域单元格有多高                                                                                                                          |
| `caveRegionPlainWeight` | 整数           | `4`    | 每个单元格掷骰时，普通的、无区域的地下所占的权重。越高，没有任何区域的地下就越多：在只有一个权重为 1 的区域时，约五分之一的单元格会得到它 |

地下有多少保持普通，由 `terrain` 键 `caveRegionPlainWeight` 决定，默认 `4`：在只有一个权重为 1 的区域时，约五分之一的单元格会得到该区域。覆盖物在顶部有遮盖时才生效，所以延伸到地面以上的区域绝不会出现在地表；在地形窗口之上，它们也适用于露天处，因为那里的一切都是天空生成所造的陆地。覆盖物适用于每个洞穴，无论是哪个生成器雕刻的；`waterLevel` 是唯一需要噪声洞穴的键，因为洪水是在雕刻洞穴时放置的。

### 区域内的特征

*洞穴区域*

特征通过普通[世界生成条目](07-generating-the-world.md#世界生成条目)上的两个键与之关联。`caveRegions` 列出条目可以在哪些区域中生成，在放置的位置上检查，所以蘑菇、水晶或其他任何东西只会出现在它们的区域内。`snap` 会先把每次尝试在垂直方向上移到最近的洞穴表面：站立的东西用 `floor`，悬挂的东西用 `ceiling`。类似滴水石的区域不需要新的形状：

```json
{
  "block": "mypack:stone_spike",
  "attempts": { "min": 4, "max": 8 },
  "minHeight": -60,
  "maxHeight": 40,
  "caveRegions": ["dripstone"],
  "snap": "ceiling",
  "replace": ["minecraft:air"],
  "shape": { "type": "spire", "radius": 1, "height": { "min": 2, "max": 6 }, "taper": "needle", "hanging": true }
}
```

`replace` 中的 `minecraft:air` 很重要：已放置的形状所覆盖的内容会对照 `replace` 检查，其默认值是石头，所以任何建在开阔洞穴空间里的东西都需要列出空气。同样的条目改用 `"snap": "floor"` 且不带 `hanging`，就会长出与之对应的石笋。区域过滤适用于每一种放置的形状；`belt` 和 `field` 按它们自己的规则放置，会忽略它。

---

[目录](../../HOWTO.md#简体中文) · [← 上一页](06-the-world-1.md) · [下一页 →](07-generating-the-world.md)
