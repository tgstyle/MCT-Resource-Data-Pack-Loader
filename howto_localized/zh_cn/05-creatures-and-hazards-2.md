[目录](../../HOWTO.md#简体中文) · [← 上一页](05-creatures-and-hazards-1.md) · [下一页 →](06-the-world-1.md)

## 工作订单

*生物与危险*

`<namespace>/orders/*.json`

文件名随意，只读取文件夹，多个文件会叠加。一个文件包含一个 `orders` 列表，旁边还有三个作用于整个包的设置；由第一个设置它的文件决定。

订单是一项工作，由列为其接单者的实体变种为玩家完成：它们在订单范围内挖掘指定的方块，或从其他箱子里搬来指定的物品，再把所得放进订单的箱子。每种开启订单的方式都能在原版客户端上使用：

- **告示牌。** 在箱子上或箱子旁放一块告示牌，在第一行写上订单的 `sign` 词。订单就在该箱子处开启，告示牌第二行显示还需要多少物品。破坏告示牌或箱子会取消订单。
- **工具。** 不潜行时用订单 `tool` 种类的工具右键点击工人。工人收下工具，它原本拿着的工具会还给你，然后它在自身范围内最近的箱子处执行该订单。
- **库存箱。** 在铁砧中把箱子改名为 `stockName` 并放下。它第一行的每个物品都会补满一组：工人从包中第一个 `haul` 订单范围内的其他箱子里取来，沿用该订单的接单者、优先级和范围。
- **村庄地块。** 指定了 `orderSign` 的地块会自己立起告示牌。箱子必须在告示牌正下方或旁边，并且地块的模板必须包含它。订单 `takers` 所指的任何空闲工人（没有被任何玩家雇用、也不在任何队伍里的工人）都可以接手，订单也会像其他订单一样生成空闲工人。因为没有玩家开启它，所以不发放积分、战利品或函数；设置 `standing` 可让它保持开启。词与任何订单都不匹配的告示牌，会在其区块加载时记录一条错误。在旋转后的结构地图地块上，告示牌相对于整张地图的占地范围放置，因此若部件小于其单元格，告示牌会偏移单元格大小减去部件宽度的距离。

```json
{
  "stockName": "Stock",
  "hire": "minecraft:emerald",
  "spawnCap": 1,
  "orders": [
    {
      "job": "mine",
      "blocks": "oreIron",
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
      "blocks": "cropWheat",
      "sign": "Farm",
      "tool": "hoe",
      "standing": 64,
      "area": 12,
      "takers": ["mypack:farmer"]
    },
    {
      "job": "haul",
      "blocks": "logWood",
      "sign": "Haul",
      "deliver": "chest",
      "takers": ["mypack:porter"]
    }
  ]
}
```

另有两个订单。第一个会让工人远离开启者无权挖掘的土地。第二个只对已获得某个进度且属于某支队伍的玩家开放，并且只在冬季、主世界中开放。不符合条件的玩家会看到 "You cannot open that order yet"，订单保持关闭。

```json
{
  "orders": [
    {
      "job": "mine",
      "blocks": "oreIron",
      "sign": "Mine",
      "tool": "pickaxe",
      "claims": "owner",
      "takers": ["mypack:miner"]
    },
    {
      "job": "gather",
      "blocks": "logWood",
      "sign": "Chop",
      "advancement": "mypack:foresters_guild",
      "anyTeam": true,
      "seasons": ["winter"],
      "dimensions": ["0"],
      "takers": ["mypack:logger"]
    }
  ]
}
```

`orders` 旁边的设置：

| 键          | 必需 | 值       | 默认值  | 作用                                                                                                                         |
| ----------- | ---- | -------- | ------- | ---------------------------------------------------------------------------------------------------------------------------- |
| `stockName` | 否   | 字符串   | `Stock` | 让放下的箱子成为库存箱的名称，不区分大小写。留空则关闭库存箱                                                                 |
| `hire`      | 否   | 物品名称 | 无      | 雇用空闲工人：不潜行时手持此物品右键点击它，它就归你，物品被消耗。空闲工人不属于任何玩家或队伍。元数据写作 `minecraft:dye:4` |
| `spawnCap`  | 否   | 整数     | `1`     | 没有工人前来时，一个订单最多可在其箱子处生成多少工人。`0` 不生成                                                             |

订单键：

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

| 键                                                                                                            | 必需            | 值                                 | 默认值   | 作用                                                                                                                                                                                                                                                           |
| ------------------------------------------------------------------------------------------------------------- | --------------- | ---------------------------------- | -------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `job`                                                                                                         | 是              | `gather`、`mine`、`farm` 或 `haul` |          | `gather` 和 `mine` 挖掘 `blocks` 指定的方块（以方块本身或其掉落物匹配），只要有一面暴露在空气或非完整方块旁。`farm` 收获成熟作物，并用其自身的种子补种。`haul` 把 `blocks` 指定的物品从其他箱子和容器搬进订单的箱子                                            |
| `blocks`                                                                                                      | 是，`farm` 除外 | 矿物词典名                         | 无       | 订单想要的东西，例如 `oreIron`、`logWood` 或 `cropWheat`，不区分大小写。在 `farm` 订单上，它只收获会掉落该物品的作物                                                                                                                                           |
| `area`                                                                                                        | 否              | 整数                               | `16`     | 工作从箱子起延伸多远，按每条轴的方块数计                                                                                                                                                                                                                       |
| `areaByTier`                                                                                                  | 否              | 整数列表                           | 无       | 按工人工具的挖掘等级决定范围：第一项用于无工具或等级 0，之后每级一项，超出列表的等级都用最后一项。会覆盖 `area`                                                                                                                                                |
| `deliver`                                                                                                     | 否              | `chest` 或 `self`                  | `chest`  | `chest` 把收集到的东西送进订单的箱子。`self` 把它留在工人自己的存储里，订单在收集时计数                                                                                                                                                                        |
| `limit`                                                                                                       | 否              | 整数                               | `64`     | 订单关闭前需要多少物品                                                                                                                                                                                                                                         |
| `standing`                                                                                                    | 否              | 整数                               | `0`      | 大于 `0` 时订单永不关闭：它让箱子里保持这么多物品，少了就工作。此时不读取 `limit`                                                                                                                                                                              |
| `wins`                                                                                                        | 否              | 函数 ID 或对象                     | 无       | 订单完成时，以每位获得奖励的玩家身份运行：开启订单的玩家，或为队伍开启时该队伍的每位在线成员。接受函数 ID，或上方的对象形式，见控制章节的任意定义中的脚本                                                                                                      |
| `points`                                                                                                      | 否              | 整数                               | `0`      | 订单完成时记给每位获得奖励的玩家的点数，计入每个将 `points.order` 设为 `true` 的计分项。永不完成的订单不支付任何点数                                                                                                                                           |
| `loot`                                                                                                        | 否              | 战利品表                           | 无       | 订单完成时，为每位获得奖励的玩家各抽取一次的战利品表。物品进入其物品栏，物品栏已满时掉落在其脚下                                                                                                                                                               |
| `workers`                                                                                                     | 否              | 整数                               | `1`      | 同时处理该订单的最多工人数                                                                                                                                                                                                                                     |
| `priority`                                                                                                    | 否              | 整数                               | `0`      | 空闲工人先接优先级最高的开放订单，其次是最近的                                                                                                                                                                                                                 |
| `takers`                                                                                                      | 是              | 列表                               |          | 谁可以处理它：变种名、`team:<team>` 表示计分板队伍的任意成员，或 `tag:<tag>` 表示带有该标签的任意实体                                                                                                                                                          |
| `sign`                                                                                                        | 否              | 字符串                             | 无       | 告示牌第一行上开启该订单的词，不区分大小写                                                                                                                                                                                                                     |
| `speed`                                                                                                       | 否              | 数字                               | `1`      | 乘以工人的挖掘速度。`2` 比拿同样工具的玩家快一倍                                                                                                                                                                                                               |
| `claims`                                                                                                      | 否              | `ignore` 或 `owner`                | `ignore` | `owner` 会让工人跳过开启订单的玩家无权破坏的每个方块或箱子：位于该玩家不是成员的领地内，或区域的 `break` 规则拒绝破坏该方块之处。开启者离线的领地视为关闭；由村庄地块开启的订单没有开启者，因此会跳过所有已被领地占用的方块。`ignore` 适用于方块所在的任何位置 |
| `advancement`                                                                                                 | 否              | 进度名称                           | 无       | 玩家只有获得该进度后，才能开启订单（通过告示牌、工具或存货箱）                                                                                                                                                                                                 |
| `team`, `objective` and `scoreAtLeast`, `dietAtLeast` and `dietCount`, `tag`, `notTeam`, `anyTeam`, `scoreOf` | 否              | 与配方锁相同                       | 无       | 开启订单的玩家所需的身份，检查方式与配方锁相同                                                                                                                                                                                                                 |
| `gate`                                                                                                        | 否              | 闸门键                             | 无       | 开启订单的玩家必须已解锁该闸门                                                                                                                                                                                                                                 |
| `data`                                                                                                        | 否              | 数据检查                           | 无       | 开启订单的玩家必须满足的玩家数据，写法与生成闸门的 `data` 相同                                                                                                                                                                                                 |
| `seasons` and `dimensions`                                                                                    | 否              | 列表                               | 无       | 订单只在这些季节和这些维度中开放                                                                                                                                                                                                                               |
| `tool`                                                                                                        | 否              | 工具种类                           | 无       | 通过右键把此订单交给工人的工具种类，例如 `pickaxe`、`axe`、`shovel` 或 `hoe`。工具无法采集某方块的工人会回箱子取一把这种工具                                                                                                                                   |

**工人如何工作。** 被接单者点名的变种，或在任一接单者是队伍或标签时的所有变种，空闲时每秒寻找一次工作。它接下箱子位于自身范围外加 32 格以内的最佳开放订单，以租约持有，停止工作时租约失效，保存和重新载入后租约仍然保留。挖掘耗时与手持工人工具的玩家相同，计入效率，时运影响掉落；精准采集不计入。挖到的东西在变种有 `storage` 物品栏时放进其中，否则放进副手，绝不掉在地上。拿不下时，它走到箱子把所有东西放进去。每挖一个方块都会磨损工具，工具损坏的工人会回箱子取一把同种类的新工具，没有则休息一分钟。工人死亡时会掉落工具和手中的物品，其存储像往常一样只洒出一次。`mobGriefing` 不会阻止它，因为这项工作是玩家要求的。

**谁为谁工作。** 开启订单的玩家在计分板队伍中时，只有该队伍的工人会接单。否则订单归该玩家所有，而工人归第一个给它工作的玩家——通过工具、通过 `hire`，或接下该玩家的订单；此后它只处理该玩家的订单。被队伍中的玩家雇用或递给工具的空闲工人会加入该队伍。

**在箱子处生成。** 一个订单十秒没有工人时，会在其箱子旁生成一个它的变种接单者，每个订单最多 `spawnCap` 个。生成的工人属于订单的队伍或玩家。

## 暴露设置

*生物与危险*

`<namespace>/exposures/*.json`

文件路径就是该危险源的名称，其死亡消息来自语言键 `death.attack.rdpl.<文件名>`。

由资源包定义的危险源：指定的方块、物品、维度、生物群系、结构、洞穴区域、高度和季节，会使站在这些方块附近、携带这些物品或身处这些维度的玩家受到暴露，分为若干等级，每个等级施加效果和周期性伤害。危险源也可以从附近的生物和玩家身上传染，或随雨水落下（[传染与天气](#传染与天气)）。一个文件定义一个危险源；多个危险源并行运作。各个键的默认值取自 Immersive World 的辐射所用的数值。

```json
{
  "blocks": [ "mypack:nuclear_waste=2", "mypack:uranium_ore" ],
  "items": [ "mypack:nuclear_waste", "#oreUranium=2" ],
  "dimensions": [ "-1" ],
  "biomes": [ "minecraft:desert=2", "#SANDY" ],
  "structures": [ "Village", "mypack:ruin=2" ],
  "caveRegions": [ "mypack:glowcave=2" ],
  "heights": [ "-64:0=2", "200:=1" ],
  "seasons": [ "summer", "winter=2" ],
  "seasonDimension": "mypack:skylands",
  "immunity": "mypack:antirad",
  "immuneItems": [ "mypack:hazmat_helmet", "#itemHazmat" ],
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

`onClear` 和每个等级的 `onEnter` 同样可以写成对象形式，这里同时给出两者的示例：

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

| 键                    | 必需     | 值                                          | 默认值       | 作用                                                                                                                                                                                                            |
| --------------------- | -------- | ------------------------------------------- | ------------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `blocks`              | 十一选一 | `block` 或 `block=level` 的列表             |              | 会让站在附近的玩家受到暴露的方块。不写等级则为 1                                                                                                                                                                |
| `items`               | 十一选一 | `item` 或 `item=level` 的列表               |              | 会让在物品栏、副手、盔甲栏和 Baubles 栏中携带或穿戴它们的玩家受到暴露。名称也可以是 `#ore`、`*`，或物品名称在其他地方允许的任何形式                                                                             |
| `dimensions`          | 十一选一 | `dim` 或 `dim=level` 的列表                 |              | 会让身处其中的任何玩家受到暴露的数字维度 id，或资源包维度文件的 `namespace:name`                                                                                                                                |
| `biomes`              | 十一选一 | `biome` 或 `biome=level` 的列表             |              | 会让站在其中的任何玩家受到暴露的生物群系。`#` 表示 BiomeDictionary 类型                                                                                                                                         |
| `environments`        | 十一选一 | `environment` 或 `environment=level` 的列表 |              | 启用期间让该维度中任何玩家受到暴露的环境，名称与维度文件中的相同。`default` 也算。不写等级时为 1                                                                                                                |
| `structures`          | 十一选一 | `structure` 或 `structure=level` 的列表     |              | 会让身处其内部的玩家受到暴露的结构。资源包结构在 `range` 个方块范围内生效                                                                                                                                       |
| `caveRegions`         | 十一选一 | `region` 或 `region=level` 的列表           |              | 会让身处其中的玩家受到暴露的洞穴区域。只写名称时使用本文件的命名空间                                                                                                                                            |
| `heights`             | 十一选一 | `from:to=level` 的列表                      |              | 会让身处其中的玩家受到暴露的 Y 轴区间。某一侧留空表示没有限制                                                                                                                                                   |
| `seasons`             | 十一选一 | `season` 或 `season=level` 的列表           |              | 资源包维度季节循环中的季节，在其生效期间会让任何玩家受到暴露，名称与维度的 `seasons.order` 中的相同。不写等级时为 1。没有季节的维度永远不会匹配                                                                 |
| `seasonDimension`     | 否       | 维度 ID 或 `namespace:name`                 | 玩家所在维度 | 读取其季节循环 `seasons` 的维度。留空则读取玩家所在的维度                                                                                                                                                       |
| `levels`              | 是       | 等级列表                                    |              | 严重程度的阶梯，第一项为 1 级。玩家获得任一来源所达到的最高等级                                                                                                                                                 |
| `immunity`            | 否       | 药水名称                                    | 无           | 持有该效果的玩家完全不受暴露                                                                                                                                                                                    |
| `immuneItems`         | 否       | 物品名称列表                                | 无           | 穿戴或手持其中任意一件物品（盔甲栏、双手和 Baubles 栏）的实体完全不会受到暴露，与 `immunity` 相同。名称也可以是 `#ore` 或 `*`。每个护甲部位指定一件即可，任意一件都足够。无法识别的物品名会记录为错误并被忽略。 |
| `immuneTeams`         | 否       | 计分板队伍名称列表                          | 无           | 这些队伍的成员（包内的队伍文件或 `/scoreboard teams`）不会受到曝露。无法识别的队伍名永远不会匹配。                                                                                                              |
| `onClear`             | 否       | 函数 ID 或对象                              | 无           | 玩家的等级降到 0 时以该玩家身份运行，包括切换到创造模式时。接受函数 ID，或上方所示的对象形式，见控制章节的任意定义中的脚本。                                                                                    |
| `scanInterval`        | 否       | 整数，单位为刻                              | `20`         | 多久检查一次周围环境和物品栏                                                                                                                                                                                    |
| `range`               | 否       | 方块                                        | `10`         | 方块的暴露范围有多远，按球形计算                                                                                                                                                                                |
| `sourcesForNextLevel` | 否       | 整数                                        | `0`          | 附近有这么多个同一等级的来源时，会将该等级再提高一级。`0` 表示关闭此功能                                                                                                                                        |
| `skipsCreative`       | 否       | 布尔值                                      | `true`       | `true`：创造模式和旁观模式的玩家不受影响。`false`：他们同样受影响                                                                                                                                               |

### 等级

*暴露设置*

每个等级：

| 键               | 必需 | 值             | 默认值 | 作用                                                                                                                                        |
| ---------------- | ---- | -------------- | ------ | ------------------------------------------------------------------------------------------------------------------------------------------- |
| `effect`         | 是   | 药水名称       |        | 在玩家身上标记该等级的效果。伤害由它是否存在来驱动，所以它应当是资源包为此专门定义的效果                                                    |
| `damage`         | 否   | 半颗心         | `0`    | 该等级持续期间，每隔 `damageInterval` 刻造成一次的伤害。无视护甲                                                                            |
| `damageInterval` | 否   | 整数，单位为刻 | `160`  | 该伤害多久生效一次                                                                                                                          |
| `effects`        | 否   | 效果列表       | 无     | 同时附加的额外效果，结构与药水类型所用的相同。没有 `duration` 时，它们跟随扫描窗口                                                          |
| `onEnter`        | 否   | 函数 ID 或对象 | 无     | 每当等级变为此等级时以该玩家身份运行，无论等级升高还是降低。接受函数 ID，或上方所示的对象形式（见暴露一节），见控制章节的任意定义中的脚本。 |

玩家加入后的第一次检查不显示卡片：在等级 0 找到的玩家不受影响，因此不会运行 `onClear`；在高于 0 的等级找到的玩家则会运行该等级的 `onEnter`。

免疫有三种形式，任一形式都会使携带者不受曝露：`immunity` 药水、穿戴或手持的 `immuneItems` 之一，或属于 `immuneTeams` 中的某个队伍。等级变化时会运行新等级的 `onEnter`（函数 ID 或对象形式）；等级降到 0 时则运行 `onClear`。函数以权限等级 2 运行，@s 为该玩家，并且在该等级的标记效果应用之后运行。加入后的第一次检查只设定起始等级而不触发，因此进入时已处于曝露状态的玩家在等级变化前不会运行任何内容；重生会保留等级。同一变化还会触发 `exposure_level` 卡牌触发器。

等级效果的持续时间略长于下一次扫描，所以玩家走开后它们会自行消退。因暴露伤害而死亡时，死亡消息读取自 `death.attack.rdpl.<文件名>`，由资源包的语言文件提供。

只要在玩家脚下成立的来源，每次扫描都会重新检查，所以玩家一离开，暴露就立刻结束。

### 传染与天气

*暴露设置*

在同一个文件中还可以写两种来源。携带者和受暴露的持有者会把危险源传给周围的感染对象，而雨或雷暴会让被淋到的玩家受到暴露。

```json
{
  "carriers": [ "minecraft:zombie_villager=2" ],
  "contagious": true,
  "catchers": [ "minecraft:player", "minecraft:villager" ],
  "contagionRange": 4,
  "contagionChance": 0.1,
  "contagionDuration": 1200,
  "weather": [ "rain", "thunder=2" ],
  "weatherDimensions": [ "0" ],
  "levels": [ { "effect": "mypack:sickness_1", "damage": 1.0 }, { "effect": "mypack:sickness_2", "damage": 2.0, "damageInterval": 80 } ]
}
```

| 键                  | 必需     | 值                                | 默认值             | 作用                                                                                              |
| ------------------- | -------- | --------------------------------- | ------------------ | ------------------------------------------------------------------------------------------------- |
| `carriers`          | 十一选一 | `entity` 或 `entity=level` 的列表 |                    | 始终以该等级传播危险源的生物或 `minecraft:player`。不写等级则为 1                                 |
| `contagious`        | 否       | 布尔值                            | `false`            | `true`：任何受到暴露的对象都会以其所处的等级传播危险。`false`：危险不会传播                       |
| `catchers`          | 否       | 实体名称列表                      | `minecraft:player` | 谁会被感染。生物只会从携带者和持有者身上感染，绝不会从方块、物品或天气感染                        |
| `contagionRange`    | 否       | 方块                              | `4`                | 携带者或持有者的传播范围有多远，按球形计算                                                        |
| `contagionChance`   | 否       | `0` 到 `1`                        | `0.1`              | 每次扫描携带者或持有者时，范围内每个感染对象被感染的概率                                          |
| `contagionDuration` | 否       | 整数，单位为刻                    | `1200`             | 被感染的危险源会以所感染的等级持续多久。再次感染会让时间重新开始                                  |
| `weather`           | 十一选一 | `kind` 或 `kind=level` 的列表     |                    | `rain` 会让被雨淋到的玩家受到暴露：头顶是开阔天空，且所在生物群系会下雨。`thunder` 在风暴期间生效 |
| `weatherDimensions` | 否       | `dim` 列表                        | 所有维度           | 天气会造成暴露的数字维度 id，或资源包维度文件的 `namespace:name`                                  |
| `inDimensions`      | 否       | `dim` 列表                        | 每个维度           | 维度 ID，或整合包维度文件的 `namespace:name`。设置后，该文件只会在这些维度中使玩家受到暴露        |

被感染的危险源在扫描中算作又一个来源，与其他来源一样取最高等级，`immunity` 同样可以抵御它。只有当 `contagionRange` 和 `contagionChance` 都大于 `0`，并且文件写了 `carriers` 或设置了 `contagious` 时才会传播，而且只有存在这样的文件时才会检查生物。

---

[目录](../../HOWTO.md#简体中文) · [← 上一页](05-creatures-and-hazards-1.md) · [下一页 →](06-the-world-1.md)
