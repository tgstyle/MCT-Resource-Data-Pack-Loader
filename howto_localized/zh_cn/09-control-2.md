[目录](../../HOWTO.md#简体中文) · [← 上一页](09-control-1.md) · [下一页 →](10-other-mods.md)

## 各分组的作用

*控制*

### 矿石

*各分组的作用*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "blockOres": true,
    "oreWhitelist": ["minecraft", "mypack"],
    "oreTypes": ["COAL", "IRON"],
    "oreTypesAreBlacklist": true,
    "blockOreDimensions": [0, -1],
    "blockOreDimensionsAreBlacklist": false,
    "prospectItems": ["minecraft:compass=iron_vein|coal_seam", "mypack:dowsing_rod=*,12"],
    "prospectItemsAreBlacklist": false,
    "prospectWear": 2,
    "prospectSlow": 2,
    "prospectDrops": false
  }
}
```

| 设置                             | 类型                | 默认值          | 作用                                                                                                                                                                                                |
| -------------------------------- | ------------------- | --------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `blockOres`                      | 布尔值              | `false`         | `true`：阻止所有模组和 Minecraft 生成矿石，`oreWhitelist` 中列出的模组除外。只有经由 Forge 矿石生成事件的生成才能被干预，这包括 Minecraft 和大多数模组，但不是全部。`false`：矿石正常生成，不受阻止 |
| `oreWhitelist`                   | 模组 id 列表        | `["minecraft"]` | `blockOres` 为 `true` 时仍允许生成矿石的模组                                                                                                                                                        |
| `oreTypes`                       | 矿石类型列表        | 无              | 阻止所适用的矿石类型，写作 Forge 名称，`COAL`、`IRON`。留空表示所有类型                                                                                                                             |
| `oreTypesAreBlacklist`           | 布尔值              | `true`          | `true`：`oreTypes` 中的类型被阻止。`false`：只有这些类型会生成                                                                                                                                      |
| `blockOreDimensions`             | 整数列表            | 无              | 矿石阻止所适用的维度，留空表示所有维度。范围之外的维度完全不受影响，因此主世界保持被阻止的同时，其他模组的矿石会在那里生成                                                                          |
| `blockOreDimensionsAreBlacklist` | 布尔值              | `false`         | `true`：所列维度是被放过的那些。`false`：阻止只适用于所列维度                                                                                                                                       |
| `prospectItems`                  | `item=entries` 列表 | 无              | 当潜行的玩家手持其中一件物品破坏方块时，用来勘探 `vein` 形态的世界生成条目的物品。格式见下面的段落                                                                                                  |
| `prospectItemsAreBlacklist`      | 布尔值              | `false`         | `true`：每个物品的列表是它不读取的条目。`false`：每个物品的列表是它读取的条目                                                                                                                       |
| `prospectWear`                   | 整数                | `2`             | 一次勘探性破坏给工具造成的磨损是正常磨损的多少倍。`2`，即两倍，是允许的最小值，没有耐久度的物品不付出任何代价                                                                                       |
| `prospectSlow`                   | 整数                | `2`             | 手持带标签物品的潜行玩家破坏方块所需的时间是正常的多少倍。`1` 是正常速度                                                                                                                            |
| `prospectDrops`                  | 布尔值              | `false`         | `true`：在勘探模式下破坏的方块仍会掉落并给予经验。`false`：样本被消耗掉                                                                                                                             |

**读数。** `prospectItems` 条目写作 `item=entry|entry[,radius in chunks]`，或用 `item=*[,radius]` 表示所有矿脉条目，半径默认为 8。潜行的玩家手持这样的物品破坏方块时，会针对它读取的每个条目被告知 `Possible hit on <ore> <direction> of this location, <deeper down | higher up | at about this depth>`，其中方向是从被破坏的方块指向最近的已播种矿脉的八个罗盘方位之一，绝不会给出具体坐标；当该方块已位于矿脉的范围之内时是 `at this location`，半径内没有任何已播种的矿脉时是 `No sign of anything here`。矿石的名称取自条目的 `prospectAs`，否则取自其文件名。读数会重放生成时所做的同样的随机判定，因此对尚未生成的土地也是准确的，带标签的物品会在其工具提示中说明它勘探的是什么。

### 生物群系

*各分组的作用*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "blockBiomes": true,
    "biomeWhitelist": ["minecraft", "mypack"],
    "biomeNames": ["minecraft:mesa", "minecraft:mesa_rock"],
    "biomeNamesAreBlacklist": true,
    "blockBiomeDimensions": [0],
    "blockBiomeDimensionsAreBlacklist": false
  }
}
```

| 设置                               | 类型             | 默认值        | 作用                                                                                                                                                                                                                                                   |
| ---------------------------------- | ---------------- | ------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `blockBiomes`                      | 布尔值           | `false`       | `true`：阻止所有生物群系生成，`biomeWhitelist` 中模组的生物群系除外。被阻止的生物群系会在完成的生物群系地图上被替换，这是干预海洋、蘑菇岛、恶地变种、丛林、丘陵和海岸的唯一办法。把它们全部阻止，主世界就会自行变成虚空世界。`false`：生物群系照常生成 |
| `biomeWhitelist`                   | 模组 ID 列表     | `minecraft`   | 在 `blockBiomes` 为 `true` 期间，其生物群系仍会生成的模组。资源包的生物群系使用该资源包的命名空间                                                                                                                                                      |
| `biomeNames`                       | 生物群系名称列表 | 无            | 按名称适用的生物群系，无论归谁所有，也无论白名单如何设置。可以是 `Birch Forest` 这样的通俗名称、完整注册名、仅路径形式的 `mesa`，或 `#` 开头的生物群系字典类型，大小写不限                                                                             |
| `biomeNamesAreBlacklist`           | 布尔值           | `true`        | `true`：`biomeNames` 中的名称被阻止。`false`：只有这些名称会生成                                                                                                                                                                                       |
| `blockBiomeDimensions`             | 整数列表         | `0`，即主世界 | 生物群系阻止所适用的维度。留空表示所有维度                                                                                                                                                                                                             |
| `blockBiomeDimensionsAreBlacklist` | 布尔值           | `false`       | `true`：阻止会跳过所列维度。`false`：只对它们生效                                                                                                                                                                                                      |

`blockBiomes` 和 `biomeWhitelist` 按模组起作用，`biomeNames` 与 `biomeNamesAreBlacklist` 则按名称起作用。被阻止的生物群系会在完成的生物群系地图上被替换，这是干预海洋、蘑菇岛、恶地变种、丛林、丘陵和海岸的唯一办法，它们是在模组可以编辑的列表之外选定的。把所有生物群系都阻止，主世界就会自行变成虚空世界。`blockBiomeDimensions` 把这一切限制在特定维度，留空表示所有维度，而 `blockBiomeDimensionsAreBlacklist` 把该列表变成排除项。

`biomeNames`、`biomeWhitelist` 和 `flatBedrockBiomes` 除了普通名称外，还接受模式和组合条目。下例会屏蔽恶地，屏蔽所有名称以 `ocean` 结尾的生物群系，以及名称中含有 `ocean` 且属于寒冷或深海的生物群系：

```json
{
  "settings": {
    "biomeNames": [
      "minecraft:mesa",
      {"regex": "minecraft:.*ocean"},
      {"and": [{"regex": ".*ocean.*"}, {"or": ["#COLD", "minecraft:deep_ocean"]}]}
    ],
    "biomeNamesAreBlacklist": true
  }
}
```

| 条目                  | 匹配                                                                                                                                   |
| --------------------- | -------------------------------------------------------------------------------------------------------------------------------------- |
| `{"regex": "<模式>"}` | 完整注册名（如 `minecraft:deep_ocean`）整体匹配该模式的生物群系。在 `biomeWhitelist` 中，此条目测试的是生物群系本身，而不是它的模组 id |
| `{"and": [<条目>]}`   | 其中每个条目都匹配的生物群系                                                                                                           |
| `{"or": [<条目>]}`    | 其中至少一个条目匹配的生物群系                                                                                                         |

`and` 或 `or` 中的条目可以是上述形式的普通名称，也可以是另一个对象。无效的正则表达式会连同文件、列表和模式一起记入日志，其条目被忽略。不匹配任何已注册生物群系的模式同样会记入日志。完整表格见参考页。

#### 按生物群系设置地物与湖泊

*各分组的作用*

**生物群系条目可以移除世界地物并添加湖泊。** `settings` 中的 `biomes` 对象为每个生物群系提供一个条目，按其 id 命名，可以是 `plains` 这样的裸路径、友好名称，或 `#SANDY` 这样的 `#` 生物群系类型。`remove_features` 列出在该条目所指定的生物群系中停止生成的地物。`lakes` 会在这些生物群系中添加一个由指定方块构成的湖泊。

```json
{
  "settings": {
    "biomes": {
      "minecraft:plains": {
        "remove_features": ["minecraft:lake_water", "minecraft:tree"],
        "lakes": { "block": "minecraft:lava", "chance": 6 }
      },
      "#SANDY": {
        "remove_features": ["minecraft:cactus", "minecraft:desert_well"]
      }
    }
  }
}
```

| 键                | 类型    | 默认值 | 作用                                                                                                                                                              |
| ----------------- | ------- | ------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `remove_features` | id 列表 | 无     | 在该条目所指定的生物群系中取消生成的地物。不在下表中的 id 会连同已知的 id 一起记入日志一次，并被忽略                                                              |
| `lakes`           | 对象    | 无     | 在该条目所指定的生物群系中添加一个由 `block` 构成的湖泊，由原版湖泊生成器在区块填充完成时放置。区块中有村庄则不生成，与原版水湖相同                               |
| `lakes.block`     | 方块 id | 无     | 湖泊所填充的方块，可以是 `minecraft:water`、`minecraft:lava` 或任何其他方块。必填                                                                                 |
| `lakes.chance`    | 整数    | `4`    | 每这么多个区块中有一个区块生成湖泊，与原版的 `waterLakeChance` 相同。`1` 表示每个区块都生成。每个湖泊是对一个随机位置的一次尝试，找不到空间的尝试不会放置任何东西 |

| 地物 id                       | 停止生成的内容   |
| ----------------------------- | ---------------- |
| `minecraft:tree`              | 树木             |
| `minecraft:flower`            | 花               |
| `minecraft:grass`             | 高草与蕨         |
| `minecraft:dead_bush`         | 枯灌木           |
| `minecraft:mushroom`          | 蘑菇             |
| `minecraft:big_mushroom`      | 巨型蘑菇         |
| `minecraft:reed`              | 甘蔗             |
| `minecraft:cactus`            | 仙人掌           |
| `minecraft:sand`              | 沙块             |
| `minecraft:gravel`            | 沙砾块           |
| `minecraft:clay`              | 黏土块           |
| `minecraft:lily_pad`          | 睡莲             |
| `minecraft:pumpkin`           | 南瓜丛           |
| `minecraft:desert_well`       | 沙漠井           |
| `minecraft:ice_spike`         | 冰刺             |
| `minecraft:fossil`            | 化石             |
| `minecraft:forest_rock`       | 苔石巨砾         |
| `minecraft:lake_water`        | 水湖             |
| `minecraft:lake_lava`         | 岩浆湖           |
| `minecraft:dungeon`           | 地牢             |
| `minecraft:animals`           | 随区块生成的动物 |
| `minecraft:freeze`            | 地表冰层与积雪层 |
| `minecraft:nether_fire`       | 下界火           |
| `minecraft:nether_glowstone`  | 下界荧石簇       |
| `minecraft:nether_lava`       | 下界岩浆         |
| `minecraft:nether_lava_small` | 小型下界岩浆池   |
| `minecraft:nether_magma`      | 下界岩浆块       |

地物是依据被填充的区块中某一点所在的生物群系来判断的，因此位于生物群系边界上的区块会整体跟随那一个生物群系。`minecraft:lake_water` 和 `minecraft:lake_lava` 会停止世界生成器自行生成的湖泊，但保留由 `lakes` 添加的湖泊。

### 生成器

*各分组的作用*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "blockWorldGenerators": true,
    "generatorWhitelist": ["minecraft", "mypack"],
    "blockedGenerators": ["tconstruct"],
    "blockGeneratorDimensions": [0],
    "blockGeneratorDimensionsAreBlacklist": false,
    "generatorTypes": ["ores", "lakes"],
    "generatorTypesAreBlacklist": true,
    "generatorTypeMap": ["mrtjpcore=ores", "deworldgenhandler=structures"],
    "logBlockedGenerators": true
  }
}
```

| 设置                                   | 类型                   | 默认值        | 作用                                                                                                                                                                                                   |
| -------------------------------------- | ---------------------- | ------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `blockWorldGenerators`                 | 布尔值                 | `false`       | `true`：阻止其他模组通过它们自己的世界生成器生成内容。模组正是借此添加 Forge 事件看不到的东西，例如史莱姆岛、洞穴水晶之类。本模组自身的资源包生成永远不会被阻止。`false`：其他模组的世界生成器照常运行 |
| `generatorWhitelist`                   | 模组 ID 列表           | `minecraft`   | 仍允许运行自身生成器的模组                                                                                                                                                                             |
| `blockedGenerators`                    | 模组 ID 或类名片段列表 | 无            | 被直接阻止的单个生成器，无论白名单如何设置                                                                                                                                                             |
| `blockGeneratorDimensions`             | 整数列表               | `0`，即主世界 | 此项适用的维度。留空表示所有维度                                                                                                                                                                       |
| `blockGeneratorDimensionsAreBlacklist` | 布尔值                 | `false`       | `true`：阻止会跳过所列维度。`false`：只对它们生效                                                                                                                                                      |
| `generatorTypes`                       | 类型列表               | 无            | 按生成器产出的内容而非所属者来阻止：`ores`、`structures`、`flora`、`lakes`、`terrain`，或用于没有任何规则匹配者的 `unknown`                                                                            |
| `generatorTypesAreBlacklist`           | 布尔值                 | `true`        | `true`：`generatorTypes` 中的类型被阻止。`false`：只有这些类型会生成                                                                                                                                   |
| `generatorTypeMap`                     | `pattern=type` 列表    | 无            | 为类名无法说明用途的生成器指定类型，其中 pattern 是模组 ID 或生成器类名的一部分。映射条目先于内置关键词检查，因此也能纠正关键词判断错误的生成器                                                        |
| `logBlockedGenerators`                 | 布尔值                 | `true`        | `true`：每个生成器第一次被阻止时，连同赋予它的类型一起记入日志。`/rdplserver generators` 按模组和类型显示累计总数。`false`：不为它写入日志行                                                           |

`blockWorldGenerators` 会阻止其他模组通过它们自己的世界生成器生成内容，模组正是借此添加 Forge 事件看不到的东西，例如史莱姆岛、洞穴水晶之类。`generatorWhitelist` 保留指定的模组，`blockedGenerators` 指定单个生成器，而本模组自身的资源包生成永远不会被阻止。`blockGeneratorDimensions` 将范围限制在特定维度，并可用 `blockGeneratorDimensionsAreBlacklist` 反转该列表。

`generatorTypes` 按生成器产出的内容而非所属模组来阻止：`ores`、`structures`、`flora`、`lakes`、`terrain`，或用于没有任何规则匹配者的 `unknown`。`generatorTypesAreBlacklist` 决定方向：为 `true` 时，所列类型被阻止；为 `false` 时，只有所列类型会生成。无论白名单如何设置，类型都会生效，这与 `oreTypes` 的做法相同，因此你可以让所有模组都不再添加矿石，同时保留它们的地牢和树木。

类型取自生成器的类名，并与每种类型的内置关键词列表匹配。这样能正确识别大多数模组，`NetherOreGenerator` 是 ores，`SlimeIslandGenerator` 是 structures，但名称与用途毫无关联的生成器，例如 ProjectRed 的 `SimpleGenHandler` 或 Draconic Evolution 的 `DEWorldGenHandler`，会被判为 `unknown`。`generatorTypeMap` 用于手动修正这些情况，每行一个 `pattern=type`，其中 pattern 是模组 ID 或生成器类名的一部分：

```
mrtjpcore=ores
deworldgenhandler=structures
```

映射条目先于内置关键词检查，因此也能纠正关键词判断错误的生成器。将 `logBlockedGenerators` 设为 `true` 后，每个生成器在首次被阻止时都会连同被判定的类型一起记录，而 `/rdplserver generators` 会按模组和类型显示累计总数。

### 替换

*各分组的作用*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "blockReplacements": [
      "bigreactors:oreyellorite=minecraft:stone",
      "mekanism:oreblock:0=minecraft:stone"
    ],
    "blockReplacementDimensions": [0],
    "blockReplacementDimensionsAreBlacklist": false,
    "blockReplacementMinHeight": 0,
    "blockReplacementMaxHeight": 255,
    "blockReplacementKey": "cleanup_v1"
  }
}
```

| 设置                                     | 类型               | 默认值  | 作用                                                                                                              |
| ---------------------------------------- | ------------------ | ------- | ----------------------------------------------------------------------------------------------------------------- |
| `blockReplacements`                      | `block=block` 列表 | 无      | 将已存在区块中的方块换掉，两侧都可附带可选的 meta。每个区块在加载时处理一次，并在自身数据中标记，因此不会重复处理 |
| `blockReplacementDimensions`             | 整数列表           | 无      | 此项适用的维度。留空表示所有维度                                                                                  |
| `blockReplacementDimensionsAreBlacklist` | 布尔值             | `false` | `true`：替换会跳过所列维度。`false`：只对它们生效                                                                 |
| `blockReplacementMinHeight`              | 整数               | `0`     | 检查的最低 y 坐标                                                                                                 |
| `blockReplacementMaxHeight`              | 整数               | `255`   | 检查的最高 y 坐标                                                                                                 |
| `blockReplacementKey`                    | 字符串             | `0000`  | 修改它后，每个区块都会重新经过一次替换                                                                            |

`blockReplacements` 将已存在区块中的方块换掉，每行一个 `block=block`，两侧都可附带可选的 meta：

```
bigreactors:oreyellorite=minecraft:stone
mekanism:oreblock:0=minecraft:stone
tconstruct:ore:0=minecraft:netherrack
```

每个区块在从磁盘加载时处理一次，并在区块自身的数据中标记，因此不会重复处理。首次生成的区块不会立即清理，而是在下次加载时清理，因为生成期间相邻区块仍在向其中写入内容。位于已探索区域边缘的区块会被清理但不会被标记，因此待周围的区域生成后会再次清理。`blockReplacementDimensions` 与 `blockReplacementDimensionsAreBlacklist` 决定在何处生效，`blockReplacementMinHeight` 与 `blockReplacementMaxHeight` 决定检查世界中的哪一段高度，而 `blockReplacementKey` 是一个字符串，修改它即可让每个区块重新处理一遍。无论 `retrogen` 是否为 `true`，它都会运行，因为需要清理的世界通常不希望再添加新的矿脉。它只替换方块：模组以结构形式生成的内容无法通过这种方式去除，因为被它取代的原有地形从未被记录下来。

### 村庄

*各分组的作用*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "villageBlocks": [
      "minecraft:cobblestone=mypack:ruby_brick",
      "minecraft:cobblestone=minecraft:mossy_cobblestone,20",
      "minecraft:planks=minecraft:sandstone,100,under=minecraft:sand"
    ],
    "villagePieces": ["field1", "field2"],
    "villagePiecesAreBlacklist": true,
    "villagePlotsLeast": 12,
    "villagePlotsMost": 30,
    "villagePlotsBackRow": true,
    "villageTieStreets": true,
    "villageBlockSizes": ["32=3", "64=1"],
    "villageLayout": "mypack:downtown",
    "villageCitySpacing": 1,
    "villagePathSupportBlock": "minecraft:cobblestone",
    "villagePathBridgeBlock": "minecraft:planks",
    "villagePathBridgeBarrierBlock": "minecraft:fence",
    "villagePathBridgeBarrierHeight": 1,
    "villagePathBridgeSidewalkBlock": "minecraft:stone_slab",
    "villagePathBridgeDrop": 4,
    "villagePathBridgeFrameBlock": "minecraft:log",
    "villagePathBridgeFrameTopBlock": "minecraft:planks",
    "villagePathBridgeFrameHeight": 4,
    "villagePathBridgeFrameRun": 24,
    "villagePathBridgeFrameLeast": 24,
    "villagePathPiers": ["railed", "pilings", "boardwalk"],
    "villagePathPierCargo": ["minecraft:chest=1", "minecraft:hay_block=2,2", "empty=5"],
    "villagePathPierLoot": "resourcedatapackloader:chests/pier_cargo",
    "villagePathTunnelBlock": "minecraft:stonebrick",
    "villagePathTunnelDepth": 10,
    "villagePathTunnelLightBlock": "minecraft:glowstone",
    "villagePathTunnelLightRun": 8,
    "villageSewerBlock": "minecraft:stonebrick",
    "villageSewerDepth": 8,
    "villageSewerHeight": 3,
    "villageSewerWidth": 5,
    "villageSewerWaterBlock": "minecraft:water",
    "villageSewerWalkBlock": "minecraft:stone_slab",
    "villageSewerLightBlock": "minecraft:glowstone",
    "villageSewerLightRun": 8,
    "villageSewerLadderBlock": "minecraft:ladder",
    "villageSewerCoverBlock": "minecraft:trapdoor",
    "villageSewerMossBlock": "minecraft:mossy_cobblestone",
    "villageSewerMossChance": 25,
    "villageSewerVineBlock": "minecraft:vine",
    "villageSewerVineChance": 20,
    "villageSewerWellEntrance": true,
    "villageSubwayLines": 1,
    "villageSubwayDepth": 24,
    "villageSubwaySpacing": 64,
    "villageSubwayDirection": "ew",
    "villageSubwayWidth": 3,
    "villageSubwayTracks": 1,
    "villageSubwayTrackGap": 2,
    "villageSubwayBlock": "minecraft:rail",
    "villageSubwayTrackSeat": "auto",
    "villageSubwayBedBlock": "minecraft:gravel",
    "villageSubwayTieBlock": "minecraft:planks",
    "villageSubwayTieRun": 2,
    "villageSubwayShoulderBlock": "minecraft:cobblestone",
    "villageSubwayShoulderWidth": 1,
    "villageSubwayPowerBlock": "minecraft:golden_rail",
    "villageSubwayPowerBase": "minecraft:redstone_block",
    "villageSubwayPowerRun": 16,
    "villageSubwayTunnelBlock": "minecraft:stonebrick",
    "villageSubwayTunnelLightBlock": "minecraft:glowstone",
    "villageSubwayTunnelLightRun": 8,
    "villageSubwayClimb": 8,
    "villageSubwayTail": 48,
    "villageSubwaySurfaces": 25,
    "villageSubwayStationLength": 12,
    "villageSubwayStationRun": 96,
    "villageSubwayStationRepeat": 12,
    "villageSubwayStationFoot": 4,
    "villageSubwayPlatformWidth": 3,
    "villageSubwayPlatformBlock": "minecraft:stone_slab",
    "villageSubwayStation": "mypack:subway_station",
    "villageSubwayRailingBlock": "minecraft:iron_bars",
    "villageSubwayBenchBlock": "minecraft:oak_stairs",
    "villageSubwayBenchEndBlock": "minecraft:log",
    "villageSubwayBenchLength": 5
  }
}
```

| 设置                        | 类型                        | 默认值 | 作用                                                                                                                                                                                                      |
| --------------------------- | --------------------------- | ------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villageBlocks`             | `original=replacement` 列表 | 无     | 村庄建筑所用的方块，在所有其他模组处理完之后才应用。一对方块后可附带几率和条件，此时它就成为一条规则；各字段见下方的表格                                                                                  |
| `villagePieces`             | 建筑片段名称列表            | 无     | 每行一个原版村庄建筑片段名称：`house1`、`house2`、`house3`、`house4garden`、`church`、`woodhut`、`hall`、`field1`、`field2`。资源包的地块以其自身模板命名，其他模组添加的片段同理                         |
| `villagePiecesAreBlacklist` | 布尔值                      | `true` | `true`：所列片段被阻止。`false`：只有所列片段会生成，且白名单只会移除原版自身的片段                                                                                                                       |
| `villagePlotsLeast`         | 整数                        | `0`    | 村庄至少接受的已建地块数，计入房屋、农田和资源包地块，但不计道路、火把或水井。布局小于此数的村庄会重新生长几次，并取最大的布局。`0` 保持原版行为                                                          |
| `villagePlotsBackRow`       | 布尔值                      | `true` | `true`：村庄扩展完成后，第二轮会在每个正对着街道的地块正后方安置一个地块，朝向它，使用相同的抽取和相同的空间测试，这样两条街道之间街区的内部会被建满，而不是空着。`false`：两条街道之间街区的内部保持空着 |
| `villagePlotsMost`          | 整数                        | `0`    | 最多允许的数量；达到上限时村庄直接停止生长，不再增加建筑和道路。`0` 保持原版行为                                                                                                                          |
| `villageTieStreets`         | 布尔值                      | `true` | `true`：无法把街道扩展到既有村庄的街区群，会铺设一条笔直的连接街道，通向与它对齐的最近的街道。`false`：这样的街区群会被拆回                                                                               |
| `villageCitySpacing`        | 整数，0 到 256              | `0`    | `terrainAdaptation` 为 `true` 时，`1` 让世界中的每个街区群都成为一座城市，即连绵城市。在 1.12.2 上只有 `1` 会带来变化：`0` 和其他任何数值都按 `structureSpacing` 播种村庄                                 |
| `villageBlockSizes`         | `size=weight` 列表          | 无     | 城市中平行街道之间的街区有多深，按广场位置为每个街区掷定一次。留空则让每个街区的大小都取资源包所带的最大地块                                                                                              |
| `villageLayout`             | 字符串                      | 空     | 指定一张[城市布局地图](07-generating-the-world.md#城市布局地图)，或一组带权重的地图列表，按绘制好的街道规划来布置村庄，而不是让它自行生长                                                                 |

村庄与其他所有结构一样，使用同样的 `structure=value` 列表，名称为 `villages`，因此 `structureSpacing`、`structureMinDistanceFromSpawn`、`structureBiomes` 和 `structureBiomesAreBlacklist` 都对它们有效。非黑名单的 `structureBiomes` 列表还会加入该结构自身列表中从未包含的任何已命名生物群系，因此可以让村庄出现在山地中，为此请使用注册名称来指定，因为只有注册名称才能添加。其间距有 9 的下限，因为原版会从中减去 8。`villagePieces` 属于同一分组，所以一个开关就涵盖了村庄位于何处以及用什么建造的全部内容，而 `villages` 分组只涵盖资源包添加的地块。

`villageBlocks` 以 `original=replacement` 对的形式替换村庄所用的建筑方块：`minecraft:cobblestone=mypack:ruby_brick`。它在所有其他模组处理完之后才应用，因此资源包始终优先，即使面对那些按生物群系替换村庄材料的模组也是如此。两侧都接受纯方块名称或带状态的名称。道路由 `villagePathBlock` 及其同类设置单独指定。

一对方块之后可以附带几率和条件，以逗号分隔的字段写出，此时它就是一条规则而不是简单的替换。`minecraft:cobblestone=minecraft:mossy_cobblestone,20` 会让村庄铺设的圆石中有五分之一风化；`minecraft:planks=minecraft:sandstone,100,under=minecraft:sand` 只会在房屋建在沙子上的地方更换地板。这一对之后的字段可以按任意顺序给出，若某个条目包含无法识别的字段，则整条被拒绝，而不是只应用一半。

| 字段     | 值             | 默认值 | 作用                                 |
| -------- | -------------- | ------ | ------------------------------------ |
| chance   | 整数，1 到 100 | `100`  | 规则生效的频率，以百分之几计         |
| `at=`    | 方块名称       | 无     | 仅当正在建造的位置上原本就有此方块时 |
| `under=` | 方块名称       | 无     | 仅当此方块正好位于该位置的正下方时   |

简单的对在建筑片段询问游戏应该用什么来建造时作答，因此会一次性改变该方块的所有墙体。规则则在方块实际被放置的地方逐个位置判定，这正是几率和条件得以生效的原因，并且它看到的是即将被放置的方块，即简单的对已经处理过之后的结果。几率落在哪些位置，由世界种子和该位置本身算出，因此无论生成多少次，同一个世界总是风化同样的方块。

道路从不适用规则，因此坡度、桥梁和路口设计仍然读取它们所铺设的道路。模板地块铺设的是它自己的 `.nbt` 文件，而不是按游戏的方式建造，所以规则不会深入其中；其方块完全由该文件决定。无论 `terrainAdaptation` 是否为 `true`，简单的对和规则都有效。

`villagePieces` 指定原版村庄建筑片段，`house1`、`house2`、`house3`、`house4garden`、`church`、`woodhut`、`hall`、`field1` 和 `field2`，而 `villagePiecesAreBlacklist` 决定方向，因此你可以去掉原版的小麦农田而保留房屋，也可以只列出你想要的片段。资源包地块以其自身模板命名：可以写完整名称 `mypack:big_house`，也可以只写 `big_house`，或者按你的喜好使用地块自己的名称。因此资源包可以附带十个地块，而世界模板可以去掉其中一个，不影响其余九个。其他模组添加的片段同理，包括 Tektopia 的房屋或 Recurrent Complex 的地块：白名单只会移除原版自身的片段，所以列出你想要的原版片段不会悄悄删掉别人的片段。若要去掉某个模组片段，请使用黑名单并写出其名称，例如 `tekhouse2` 之类。

`villagePlotsLeast` 和 `villagePlotsMost` 限定一个村庄建造多少个地块，计入房屋、农田和资源包地块，不计道路、火把或水井。布局低于下限的村庄会以更大的规模重新生长，尝试几次后取最大的布局，因此在局促的地形上仍可能达不到要求。达到上限时，村庄直接停止生长：不再增加建筑，也不再增加道路。任一端设为 `0`，该端就保持原版行为。

`villageTieStreets` 未设置时默认为 `true`，它会为无法将街道延伸并接入已有村庄的街区铺设一条连接街道：一条完整宽度的笔直街道，从街区的某个街道末端通向与之对齐的最近的已有街道，条件是该线路比道路宽度更长，不超过 112 行，不穿过任何建筑片段，不紧邻平行街道，不穿过隧道，并且足够平坦可以行走。没有它时，这样的街区会被拆除，这使得建在崎岖地面上的城市只剩下广场和四条街道；有了它，街区就会并入并继续生长。建在平地上的城市很少需要它，而它默认为 `true`，是为了让要求大型城市的资源包能得到大型城市；若要让建在崎岖地面上的城市保持较小，可将其设为 `false`。

`villageBlockSizes` 以加权的 `size=weight` 条目设定城市中平行街道之间的街区有多深：`32=3` 和 `64=1` 会让四个街区中有三个采用 32 深的街区，其余采用 64。每个街区根据其广场位置掷定一次大小，因此同一个世界总是得到同样的组合。其街道沿长度方向每隔两个街区加一个道路宽度就分出支路，因此 16 的街区是细密的网格，64 的街区则是粗疏的网格；两条平行街道之间会保留相应数量的方块，再加上相邻街区的深度，所以 32 的街区紧邻 64 的街区时，二者之间相隔 96。只有深度合适的地块才会建在街区的街道旁，而在合适的地块中，一个地块的几率等于其权重乘以其宽度，因此深街区偏向能填满它们的建筑，而 64 宽的地块永远不会面向 32 深的街区。街道长度和广场间距仍取决于资源包所带的最大地块，这正是每个街区都能连通城市的原因。留空则让每个街区都按那个最大地块的大小，且街道只在末端分支，与以前一样。

`villageLayout` 指定一张[城市布局地图](07-generating-the-world.md#城市布局地图)，按绘制好的街道规划来布置村庄，而不是让它自行生长；留空则照常生长。带权重的列表（例如 `mypack:downtown=3,mypack:harbor`）会为每个村庄选出一张地图，未写权重的条目权重为 1。选择依据是村庄的位置和世界种子，因此同一个世界的同一位置总会得到同一张地图。

#### 村庄道路

*村庄*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "villagePathBlock": "minecraft:stonebrick",
    "villagePathSupportBlock": "minecraft:gravel",
    "villagePathBridgeBlock": "minecraft:planks",
    "villagePathBridgeBarrierBlock": "minecraft:oak_fence",
    "villagePathBridgeBarrierHeight": 1,
    "villagePathBridgeSidewalkBlock": "minecraft:planks",
    "villagePathBridgeDrop": 3,
    "villagePathBridgeFrameBlock": "minecraft:stonebrick",
    "villagePathBridgeFrameTopBlock": "minecraft:stone_slab",
    "villagePathBridgeFrameHeight": 4,
    "villagePathBridgeFrameRun": 24,
    "villagePathBridgeFrameLeast": 24,
    "villagePathVergeBlock": "",
    "villagePathVergeWaterBlock": "minecraft:planks",
    "villagePathTunnelBlock": "minecraft:stonebrick",
    "villagePathTunnelDepth": 10,
    "villagePathTunnelLightBlock": "minecraft:sea_lantern",
    "villagePathTunnelLightRun": 8,
    "villageSewerBlock": "minecraft:stonebrick",
    "villageSewerDepth": 8,
    "villageSewerHeight": 3,
    "villageSewerWidth": 5,
    "villageSewerWaterBlock": "minecraft:water",
    "villageSewerWalkBlock": "minecraft:stonebrick:3",
    "villageSewerLightBlock": "minecraft:glowstone",
    "villageSewerLightRun": 8,
    "villageSewerLadderBlock": "minecraft:ladder",
    "villageSewerCoverBlock": "minecraft:iron_trapdoor",
    "villageSewerMossBlock": "minecraft:mossy_cobblestone",
    "villageSewerMossChance": 30,
    "villageSewerVineBlock": "minecraft:vine",
    "villageSewerVineChance": 20,
    "villageSewerWellEntrance": true,
    "villagePathCenterBlock": "minecraft:quartz_block",
    "villagePathCenterDash": 2,
    "villagePathLineBlock": "minecraft:stone_slab",
    "villagePathSidewalkBlock": "minecraft:stonebrick",
    "villagePathSidewalkWidth": 2,
    "villagePathExtraWidth": 1,
    "villagePathMinimumWidth": 0,
    "villagePathAlleyBlock": "minecraft:gravel",
    "villagePathAlleyChance": 25,
    "villagePathFlatRun": 6,
    "villagePathIntersects": ["mypack:crosswalk"],
    "villagePathPiers": ["railed", "pilings", "boardwalk"],
    "villagePathDeadEnds": ["barrier", "sidewalk"],
    "villagePathLampBlock": "minecraft:iron_bars",
    "villagePathLampHeight": 3,
    "villagePathLampTopBlock": "minecraft:skull:1{SkullType:3}",
    "villagePathLampSideBlock": "",
    "villagePathLampStructure": "",
    "villageWellStructure": ["mypack:plaza_spire=3", "mypack:fountain=1", "empty=1"],
    "villagePathPierCargo": ["minecraft:chest=3", "mypack:crate=2,3", "empty=4"],
    "villagePathPierLoot": "resourcedatapackloader:chests/pier_cargo"
  }
}
```

以下所有内容仅在 `terrainAdaptation` 为 `true` 时才起作用。它们默认全部为空或为零，此时原版的道路保持原样。

**混合方块。** 有些方块设置接受混合方案而不是单个方块：以逗号分隔的若干方块，每个方块后跟一个空格和一个权重，例如 `"minecraft:stonebrick 3, minecraft:cobblestone 1"`。没有权重的方块计为一份。每个被放置的方块都会根据世界种子及其位置从混合方案中掷定，因此同一个世界总是建出同样的图案。接受混合方案的设置有 `villagePathVergeBlock`、`villagePathVergeWaterBlock`、`villagePathTunnelBlock`、`villagePathBridgeFrameBlock`、`villagePathBridgeFrameTopBlock`、`villageRailTunnelBlock`、`villageRailDeckBlock`、`villageRailSupportBlock`、`villageRailBarrierBlock`、`villageRailBridgeFrameBlock`、`villageRailBridgeFrameTopBlock`、`villageSubwayTunnelBlock`、`villageSubwayPlatformBlock`、`villageSubwayRailingBlock`、`villageSubwayBenchEndBlock` 和 `villageSewerMossBlock`。其他所有方块设置都始终使用混合方案中的第一个方块。

| 设置                         | 类型               | 默认值              | 作用                                                                                                                                                                                                                                                                                                                                                                                                                               |
| ---------------------------- | ------------------ | ------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villagePathBlock`           | 方块               | 空                  | 路面。留空则沿用该生物群系会使用的方块：沙地上用砂岩，恶地上用硬化粘土，泥土上用草径                                                                                                                                                                                                                                                                                                                                               |
| `villagePathVergeBlock`      | 方块               | 空                  | 当村庄必须造地时，道路两侧以及地块之下所填充的方块。留空则顺应地形，铺设该生物群系自身的填充物，并在原本会是泥土的地方在顶部铺上草                                                                                                                                                                                                                                                                                                 |
| `villagePathVergeWaterBlock` | 方块               | `minecraft:planks`  | 该填充物位于水面之上时变成什么，这样延伸到湖面上的路肩就不会是一根泥土柱。它也用来装饰留在水面上的石质门阶                                                                                                                                                                                                                                                                                                                         |
| `villagePathCenterBlock`     | 方块               | 空                  | 道路正中的中心线。留空则不画                                                                                                                                                                                                                                                                                                                                                                                                       |
| `villagePathCenterDash`      | 数字               | `0`                 | 让该线呈虚线：N 格线，然后 1 格路面。以世界坐标为基准，因此一个道路片段的虚线会延续到下一个片段。`0` 保持实线                                                                                                                                                                                                                                                                                                                      |
| `villagePathLineBlock`       | 方块               | 空                  | 道路与人行道之间的边线。留空则不画                                                                                                                                                                                                                                                                                                                                                                                                 |
| `villagePathSidewalkBlock`   | 方块               | 空                  | 人行道，铺在边线之外，与路面齐平。留空则不铺                                                                                                                                                                                                                                                                                                                                                                                       |
| `villagePathSidewalkWidth`   | 数字               | `2`                 | 设置了 `villagePathSidewalkBlock` 之后，每条人行道的宽度                                                                                                                                                                                                                                                                                                                                                                           |
| `villagePathExtraWidth`      | 数字               | `0`                 | 在原版的 3 格之外，每侧额外增加的道路格数。它会加宽道路片段本身，因此房屋会远离宽阔的街道                                                                                                                                                                                                                                                                                                                                          |
| `villagePathMinimumWidth`    | 数字               | `0`                 | 值得铺设的最窄道路。无法容纳完整装饰的路段会降为光秃秃的 3 格宽小巷；窄于此宽度则完全不铺，村庄会绕开它进行布局。`0` 表示从不拒绝                                                                                                                                                                                                                                                                                                  |
| `villagePathAlleyBlock`      | 方块               | 空                  | 小巷的路面，小巷是太窄而无法容纳线条和人行道的道路。小巷穿行于与其相交的街道的人行道之间，自己不带人行道，并且在小巷与街道相接处不画人行横道。留空则用道路方块铺设小巷                                                                                                                                                                                                                                                             |
| `villagePathAlleyChance`     | 数字               | `0`                 | 一条道路被铺成小巷而不是拓宽为完整街道的百分比几率。`0` 表示只在放不下完整街道的地方铺小巷，实际上只出现在拥挤的第一个街区。调高它会改变铺设哪些道路，从而重塑整个街道图；在 50 时实测多出了七个分叉路口，因此调高后请检查结果                                                                                                                                                                                                     |
| `villagePathFlatRun`         | 数字               | `6`                 | 一条道路在升降一格之前保持同一高度的格数。以世界坐标为基准，因此相邻片段保持一致。`0` 表示每格都升降，就像原版的坡道那样                                                                                                                                                                                                                                                                                                           |
| `villagePathIntersects`      | 列表               | 无                  | 画在路口上的设计，以资源包 `<namespace>/pathintersects/` 中的注册键命名。只写一项则所有路口都画成一样；写多项则按权重为每个路口挑选一项                                                                                                                                                                                                                                                                                            |
| `villagePathDeadEnds`        | 列表               | 无                  | 一条没有长出回车场的断头路如何封口，选项见下文。只写一项则所有断头路封口方式相同；写多项则根据世界种子为每个末端掷定一项。留空则断头路保持敞开                                                                                                                                                                                                                                                                                     |
| `villagePathLampBlock`       | 方块或带数据的方块 | `minecraft:fence`   | 沿路灯柱所用的方块，堆叠在路缘上。留空则不立灯柱                                                                                                                                                                                                                                                                                                                                                                                   |
| `villagePathLampHeight`      | 数字               | `3`                 | 灯柱在灯头之前有几格高                                                                                                                                                                                                                                                                                                                                                                                                             |
| `villagePathLampTopBlock`    | 方块或带数据的方块 | `minecraft:wool:15` | 灯柱顶端的灯头。留空则保持光秃                                                                                                                                                                                                                                                                                                                                                                                                     |
| `villagePathLampSideBlock`   | 方块或带数据的方块 | `minecraft:torch`   | 挂在灯头两侧、朝外的光源。留空则不挂                                                                                                                                                                                                                                                                                                                                                                                               |
| `villagePathLampStructure`   | 文本               | 空                  | 作为整盏灯放置的结构文件，用来代替堆叠三个灯方块，写作 `mypack:street_lamp`，并从该资源包的 `structures` 文件夹读取。它以灯的位置为中心，最底层位于路缘上，其放置的方块会被固定，不会被其他内容覆盖。留空则堆叠方块                                                                                                                                                                                                                |
| `villageWellStructure`       | 列表               | 无                  | 作为广场中心装饰物放置的结构文件，用来代替水井，写成加权的 `name=weight` 条目，如 `mypack:plaza_spire=3`，从该资源包的 `structures` 文件夹读取，并根据每口井的位置掷定一次，因此同一口井总是得到同一个结构。`empty=weight` 条目表示保留水井所占的份额。所选结构以水井 6×6 的占地为中心，最底层位于广场地面上，其下方的地面会被铺平，并且它放置的方块会被固定，使广场装饰不会动它们。更宽的结构会向广场环带扩展。没有条目则建造水井 |

一条道路从中间向外装饰：先是中心线，然后是路面，再是边线，最后是人行道。放不下的宽度会回退而不是溢出，因此狭窄的路段会先悄悄失去人行道，然后才失去路面。

`villagePathBlock` 及其同类设置优先于 `villageBlocks`。被指定的道路方块按原样使用，而映射只改动道路本来会自行选择的内容。将它们留空，由映射来决定，资源包就能借此保留与生物群系相符的路面，同时又为其重新着色。

**灯方块带有数据。** 三个灯方块接受纯名称、带元数据的名称，或在花括号中带方块实体数据的名称，例如 `minecraft:skull:1{SkullType:3}`。花括号中的内容按 NBT 读取，并在方块放置之后应用到方块实体上，其他模组的灯就是借此保留它所需的设置。错误的 NBT 会被报告并忽略，而不会妨碍灯的建造。

**断头路。** 一条没有长出回车场的断头路由 `villagePathDeadEnds` 封口，根据世界种子为每个末端掷定一种样式。未设置其方块的样式会退出掷定，因此在 `villagePathBridgeBarrierBlock` 指定方块之前，`barrier` 不会封住任何东西，而小巷的末端永远不会采用 `sidewalk`。

| 值         | 作用                                                              |
| ---------- | ----------------------------------------------------------------- |
| `sidewalk` | 用人行道方块铺满末端那一行                                        |
| `barrier`  | 沿末端那一行立起栅栏方块，高度为 `villagePathBridgeBarrierHeight` |

**路口设计。** `villagePathIntersects` 指定资源包附带的文件，每个文件都是一幅小图，描绘两条道路相交处要画什么，以单个字符组成的行来绘制，一个字符对应一个方块。

`<namespace>/pathintersects/*.json`

文件的路径就是该设计的注册键，`villagePathIntersects` 随后用它来指定设计。

```json
{
  "name": "Crosswalk",
  "weight": 3,
  "legend": { "w": "minecraft:quartz_block", "y": "minecraft:wool@4" },
  "mouth": ["wwww", "....", "wwww"],
  "corner": ["yy.", "y..", "..."]
}
```

| 键       | 值                   | 默认值 | 作用                                                                                                                               |
| -------- | -------------------- | ------ | ---------------------------------------------------------------------------------------------------------------------------------- |
| `name`   | 字符串               | 文件名 | 日志中使用的名称                                                                                                                   |
| `weight` | 整数，1 及以上       | `1`    | 列出多个设计时，该设计在路口中所占的份额                                                                                           |
| `legend` | 单个字符到方块的对象 | 无     | 行中除下列角色字符之外还可使用的字符。已经是角色字符的字符会被拒绝，并记入一行日志                                                 |
| `mouth`  | 字符串列表           | 无     | 画在每个入口上的行，位于相交道路之外。第一行最靠近路口，其余的向外延伸。字符沿道路横向排列，若某行比道路宽度短则重复               |
| `corner` | 字符串列表           | 无     | 画在路口内部的行。第一行最靠近相交道路的边缘，而在一行之中，第一个字符最靠近道路自身的边缘，向内依次排列。图案未覆盖的格子保持不变 |

有五个字符是角色而不是方块，因此它们会跟随道路已有的装饰：`r` 是路面，`l` 是边线，`s` 是人行道，`.` 让方块完全保持原样，`c` 为保留字符，画成路面。资源包从未设置其方块的角色会回退为路面，而任何其他字符都会在 `legend` 中查找，同样回退为路面。

路口采用哪个设计，由世界种子和路口自身的位置算出，因此同一个世界总是画出同样的路口。设计只在三条或更多街道相交处绘制，即路口或水井广场；两条街道相交只会呈现为一个普通的弯角。

#### 村庄桥梁与码头

*村庄*

| 设置                             | 类型 | 默认值                                     | 作用                                                                                                                                                                   |
| -------------------------------- | ---- | ------------------------------------------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villagePathSupportBlock`        | 方块 | 空                                         | 地面为裸露岩石处的路面本身，以及水上道路之下的桥墩和桥腿。留空则沿用原版的砾石，沙漠村庄则用砂岩                                                                       |
| `villagePathBridgeBlock`         | 方块 | 空                                         | 道路跨越水面所用的方块。留空则沿用原版的木板                                                                                                                           |
| `villagePathBridgeBarrierBlock`  | 方块 | 空                                         | 沿桥面两侧边缘堆叠的栏杆。留空则不建                                                                                                                                   |
| `villagePathBridgeBarrierHeight` | 数字 | `1`                                        | 这些栏杆有几格高                                                                                                                                                       |
| `villagePathBridgeSidewalkBlock` | 方块 | 空                                         | 道路跨水处人行道的桥面铺装。留空则沿用普通人行道方块过桥                                                                                                               |
| `villagePathBridgeDrop`          | 数字 | `0`                                        | 道路的坡度必须高出地面多少格，其下的落差才会架桥而不是填实。`0` 让道路留在地面上：它们只在水上架桥，别处不架。`3` 是铁路栈桥所遵循的规则。这会改变坡度，而不仅仅是装饰 |
| `villagePathBridgeFrameBlock`    | 方块 | 空                                         | 长桥上方的框架：桥面两侧各立一根柱子，顶部横一根梁。每个框架都有一根桥墩一直通到桥面下的地面，且在它所在的那一行不会立灯柱。留空则不建                                 |
| `villagePathBridgeFrameTopBlock` | 方块 | 空                                         | 该框架顶部的横梁。留空则使用 `villagePathBridgeFrameBlock`                                                                                                             |
| `villagePathBridgeFrameHeight`   | 数字 | `4`                                        | 框架在桥面上方留出多少格净空，横梁位于其上一格                                                                                                                         |
| `villagePathBridgeFrameRun`      | 数字 | `24`                                       | 当桥长到足以容纳多个框架时，相邻框架相隔多少行                                                                                                                         |
| `villagePathBridgeFrameLeast`    | 数字 | `24`                                       | 能得到框架的最短桥段。更短的桥保持朴素                                                                                                                                 |
| `villagePathPiers`               | 列表 | 无                                         | 在水上终止的道路所用的码头样式，选项见下文。架桥的末段会变成码头；写多项则为每个码头掷定一种样式。留空则这样的桥仍是普通的桥                                           |
| `villagePathPierCargo`           | 列表 | 无                                         | 摆放在码头栏杆内侧的货物，写成加权条目，选项见下文。每个码头每隔一行就在两侧各掷定一次该列表，因此权重决定码头显得多拥挤。留空则码头上空无一物                         |
| `villagePathPierLoot`            | 文本 | `resourcedatapackloader:chests/pier_cargo` | 带物品栏的货物所填充的战利品表，在首次被打开时掷定。留空则这类货物是空的                                                                                               |

**平整的桥面。** 每座桥从头到尾都位于同一高度，无论两岸高低如何；两侧的道路会通过坡道与之衔接。

**干燥的落差。** 道路会把洼地填实，只在水上架桥，除非 `villagePathBridgeDrop` 指定了一个高度：坡度高出地面超过该格数的那一行，会改为在桥腿上铺设桥面，就像铁路栈桥跨越沟壑那样。它改变的是坡度而不是装饰，因此启用它所布置的村庄与未启用的不一样。

**桥上框架。** 一段至少有 `villagePathBridgeFrameLeast` 行的架桥路段，在 `villagePathBridgeFrameBlock` 指定了方块之后，会在桥面上方设置框架：每侧一根柱子，顶部一根横梁，其下有 `villagePathBridgeFrameHeight` 格净空。长桥上会立多个框架，相隔 `villagePathBridgeFrameRun` 行，并以该路段的中点为中心对称分布，因此同一座桥总是带着同样的框架。另一条道路穿过该桥的那一行保持敞开，而码头完全不带框架，栈道不是桥。

**码头。** 一条延伸到水面上并止于空处的道路，在 `villagePathPiers` 至少指定一种样式之后，会成为码头而不是通向无处的桥。写多项则根据世界种子和码头的末端为每个码头掷定一种样式，因此同一个世界总是建出同样的码头。无论样式如何，每个码头都立在支撑方块制成的桩上，桩每隔四行打到桥面两侧的河床。桥面是桥方块，栏杆和立柱是栏杆方块，桩是支撑方块。

| 值          | 作用                                                         |
| ----------- | ------------------------------------------------------------ |
| `railed`    | 保留完整的桥面，朴素无线条也无人行道带，并用栏杆方块封住远端 |
| `pilings`   | 每隔四行把两侧的栏杆改为立柱，立在同样的支撑之上             |
| `boardwalk` | 把桥面收窄到道路的核心宽度                                   |

**码头货物。** `villagePathPierCargo` 在码头上摆放货物。每隔一行在两侧各掷定一次该列表，位置在栏杆内侧一列，这样桥面中央留出可供行走的空地，从不挤占带栏杆的末端行，也不会让两件货物并排摆放，因为两个相邻的箱子会合并成一个大箱子。只有一叠中的每个方块都放得下时才会摆放，而在不同高度写两次同一个方块，就是让码头上出现大小混杂的货堆的办法。

| 值                          | 作用                                   |
| --------------------------- | -------------------------------------- |
| `<block>=<weight>`          | 一个方块及其所占位置的份额，摆放一格高 |
| `<block>=<weight>,<height>` | 同上，但堆叠指定的格数，范围 1 到 8    |
| `empty=<weight>`            | 桥面上保持空着的份额                   |

带有战利品物品栏的方块，包括箱子，会从 `villagePathPierLoot` 填充，在玩家首次打开时掷定，方式与原版箱子相同。内置的战利品表是容易获得的海上打捞物。资源包可以在 `resourcedatapackloader` 命名空间下附带自己的 `loot_tables/chests/pier_cargo.json` 来替换它，也可以指定自己的战利品表。

#### 村庄隧道

*村庄*

| 设置                          | 类型 | 默认值 | 作用                                                                                                                                                                                                                   |
| ----------------------------- | ---- | ------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villagePathTunnelBlock`      | 方块 | 空     | 道路穿过山丘时用来衬砌的方块，而不是把山丘切开：钻孔两侧的墙壁及其上方的顶板。留空则不挖隧道，道路像以前一样切开山丘                                                                                                   |
| `villagePathTunnelDepth`      | 数字 | `10`   | 路面之上必须有多少地面，一段路才会被钻通而不是切开。埋得这么深的隆起如果连续十二行或更多，就会保持水平并钻通，其较浅的引道则被切开；更短的土包像以前一样被切开。只有在 `villagePathTunnelBlock` 指定了方块之后才会计入 |
| `villagePathTunnelLightBlock` | 方块 | 空     | 沿隧道顶板中心线嵌入的光源。留空则不设灯                                                                                                                                                                               |
| `villagePathTunnelLightRun`   | 数字 | `8`    | 这些灯之间相隔多少格。以世界坐标为基准，因此一个道路片段的灯会延续到下一个片段；太短而够不到这些位置的隧道，会在正中间点一盏灯                                                                                         |

**隧道。** 没有隧道方块时，遇到山丘的道路会爬上去，每行最多升一格，并且在短隆起上最深只切入两格。一旦 `villagePathTunnelBlock` 指定了方块，高出道路 `villagePathTunnelDepth` 或更多且至少持续十二行的隆起就会被钻通：道路在整个隆起处保持较高一侧的高度，每一行只要其上有那么多地面，就会被钻出四格高的孔洞，墙壁和顶板使用衬砌方块，而洞口之前较浅的几行则作为引道被切开。遇到的是一面无法看到另一侧的山壁而不是山丘时，道路同样不会爬升：它保持抵达时的高度并寻找山的另一侧，最远搜寻到该片段原本终点之外 98 行。若在这个范围内找到，且其间的地面没有其他片段，该片段就会被延长，从对侧洞口出来，因此隧道总是能穿通。若找不到，道路就停在山脚，永不进入山中。整条街道穿行而过，车道、线条和人行道一概如此，并由 `villagePathTunnelLightBlock` 每隔 `villagePathTunnelLightRun` 格从顶板照明，而灯柱和路肩装饰则止于洞口。路口永远不会被钻通，因此相交的街道总是在露天与这条路相接。道路将要钻通的路段旁不安置任何地块，也没有街道从中分出，因此房屋永远不会面向隧道，也不会有路口切入隧道；找不到其他空间安置地块的街区，会在那里少铺几条街道。

#### 村庄下水道

*村庄*

| 设置                       | 类型     | 默认值            | 作用                                                                                                                                                                                                                                                        |
| -------------------------- | -------- | ----------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villageSewerBlock`        | 方块名称 | 无                | 村庄街道和小巷之下的下水道所用的衬砌方块：地板、两侧墙壁和顶板。留空则不挖下水道                                                                                                                                                                            |
| `villageSewerDepth`        | 数字     | `8`               | 下水道地板位于街道自身路面之下多深。下水道跟随其所在的街道，因此上坡的街道下面是上坡的下水道                                                                                                                                                                |
| `villageSewerHeight`       | 数字     | `3`               | 人行通道上方有几格净空                                                                                                                                                                                                                                      |
| `villageSewerWidth`        | 数字     | `5`               | 下水道横向的宽度，含两侧的墙壁在内。偶数会被向上取整，以便水渠保持在正中                                                                                                                                                                                    |
| `villageSewerWaterBlock`   | 方块名称 | `minecraft:water` | 填充中间水渠的内容。留空则水渠是干的                                                                                                                                                                                                                        |
| `villageSewerWalkBlock`    | 方块名称 | 无                | 水渠两侧人行道的铺面。留空则踩在衬砌方块上                                                                                                                                                                                                                  |
| `villageSewerLightBlock`   | 方块名称 | 无                | 嵌入水渠上方顶板作为光源的方块。留空则不设灯                                                                                                                                                                                                                |
| `villageSewerLightRun`     | 数字     | `8`               | 这些灯之间相隔多少格。以世界坐标为基准，因此一个道路片段的灯会延续到下一个片段                                                                                                                                                                              |
| `villageSewerLadderBlock`  | 方块名称 | 无                | 用来攀爬检修井竖井的方块，沿竖井从街道设置到下水道人行道。留空则竖井保持敞开                                                                                                                                                                                |
| `villageSewerCoverBlock`   | 方块名称 | 无                | 盖住检修井的方块，与路面齐平地嵌在东西向街道上，位于每个街道或小巷与它相接之处，以及该街道穿过下水道环路的广场上。通常的选择是木质活板门：铁质的会接收红石信号，玩家无法徒手打开，等于把下水道对他们关闭。留空则井口保持敞开                                |
| `villageSewerMossBlock`    | 方块名称 | 无                | 零星混入衬砌的第二种方块，例如在普通石头中混入苔石。留空则整个下水道只用一种方块衬砌                                                                                                                                                                        |
| `villageSewerMossChance`   | 0 到 100 | `25`              | 衬砌方块中有百分之几会变成第二种方块。按方块位置根据世界种子掷定，因此同一条下水道总是呈现相同的样子                                                                                                                                                        |
| `villageSewerVineBlock`    | 方块名称 | 无                | 零星挂在下水道墙壁内侧的方块，例如藤蔓。它会攀附其所靠的那面墙。留空则什么也不挂                                                                                                                                                                            |
| `villageSewerVineChance`   | 0 到 100 | `20`              | 墙边的格子中有百分之几带有它。按方块位置根据世界种子掷定，因此同一条下水道总是挂着同样的东西                                                                                                                                                                |
| `villageSewerWellEntrance` | 布尔值   | `true`            | `true`：在井周围的广场环下方建一圈下水道环路，每条街道的下水道都穿过它，并在东西向街道穿过环路的每一侧，于广场上各设一个检修井通向环路，这样各条下水道便成为一个相连的系统，并在城镇中心有一个入口。`false`：每条街道的下水道止于井处，广场上没有下去的通道 |

**下水道。** 指定 `villageSewerBlock` 后，会在每条街道和小巷之下、该街道自身路面之下 `villageSewerDepth` 格处挖一条下水道。它不是自成一体的网络：它跟随道路，因此街道通向哪里，下水道就通向哪里，街道转弯它也转弯，街道爬升它也爬升，两条下水道在十字路口之下相遇，因为其上方的街道相遇；街道或小巷止于另一条道路处，它的下水道会继续穿到那条路之下与另一条相接。回车场的圆端和架在桥上的那一行都不带下水道。其截面是一层衬砌的地板，中间是一条填充了 `villageSewerWaterBlock` 的水渠，两侧是铺有 `villageSewerWalkBlock` 的人行道，上方有 `villageSewerHeight` 格净空和一层衬砌的顶板，横向宽 `villageSewerWidth`，含两侧的墙壁。`villageSewerLightBlock` 每隔 `villageSewerLightRun` 格在水渠上方的顶板中嵌入一盏灯。下水道从不会升得高到干扰其上方的街道，而道路与世界底部之间没有空间的路段会被跳过，而不是硬挤进去。

#### 村庄铁路

*村庄*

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
    "villageRailTieBlock": "minecraft:planks:1",
    "villageRailTieRun": 2,
    "villageRailTracks": 2,
    "villageRailTrackGap": 2,
    "villageRailShoulderBlock": "minecraft:gravel",
    "villageRailShoulderWidth": 1,
    "villageRailPowerBlock": "minecraft:golden_rail",
    "villageRailPowerBase": "minecraft:redstone_block",
    "villageRailTunnelLightBlock": "minecraft:glowstone",
    "villageRailTunnelLightRun": 8,
    "villageRailPowerRun": 16,
    "villageRailSupportBlock": "minecraft:log",
    "villageRailDeckBlock": "minecraft:planks",
    "villageRailBarrierBlock": "minecraft:oak_fence",
    "villageRailBridgeFrameBlock": "minecraft:stonebrick",
    "villageRailBridgeFrameTopBlock": "minecraft:stone_slab",
    "villageRailBridgeFrameHeight": 4,
    "villageRailBridgeFrameRun": 24,
    "villageRailBridgeFrameLeast": 24,
    "villageRailTunnelBlock": "minecraft:stonebrick",
    "villageRailTunnelDepth": 6,
    "villageRailClimb": 8,
    "villageRailTail": 48,
    "villageSubwayLines": 0,
    "villageSubwayDepth": 24,
    "villageSubwaySpacing": 64,
    "villageSubwayDirection": "any",
    "villageSubwayWidth": 5,
    "villageSubwayBlock": "",
    "villageSubwayTrackSeat": "auto",
    "villageSubwayBedBlock": "minecraft:gravel",
    "villageSubwayTieBlock": "minecraft:planks:1",
    "villageSubwayTieRun": 2,
    "villageSubwayTracks": 2,
    "villageSubwayTrackGap": 2,
    "villageSubwayShoulderBlock": "",
    "villageSubwayShoulderWidth": 1,
    "villageSubwayPowerBlock": "",
    "villageSubwayPowerBase": "minecraft:redstone_block",
    "villageSubwayPowerRun": 16,
    "villageSubwayTunnelBlock": "minecraft:stonebrick",
    "villageSubwayTunnelLightBlock": "minecraft:glowstone",
    "villageSubwayTunnelLightRun": 8,
    "villageSubwayClimb": 8,
    "villageSubwayTail": 48,
    "villageSubwayStationLength": 16,
    "villageSubwayStationRun": 0,
    "villageSubwayPlatformWidth": 3,
    "villageSubwayPlatformBlock": "minecraft:stonebrick:1",
    "villageSubwayStation": "mypack:subway_station",
    "villageSubwayStationFoot": 4,
    "villageSubwayStationRepeat": 12,
    "villageSubwayRailingBlock": "minecraft:iron_bars",
    "villageSubwayBenchBlock": "minecraft:oak_stairs",
    "villageSubwayBenchEndBlock": "minecraft:log",
    "villageSubwayBenchLength": 5,
    "villageSubwaySurfaces": 25
  }
}
```

一条铁路线是一段笔直的轨道，沿一条轴线横贯整个村庄，并在两端越过最后一个建筑片段继续延伸。它在第一条街道之前铺设，因此城镇围绕它生长：线路上不会有房屋，街道只能笔直穿过它，并且没有任何东西从它分出。与道路一样，它需要 `terrainAdaptation`。`villageRailLines` 默认为 `0`，即不铺设，村庄保持原样。

| 设置                             | 类型                 | 默认值 | 作用                                                                                                                                                                                                                                |
| -------------------------------- | -------------------- | ------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villageRailLines`               | 数字                 | `0`    | 每个村庄有多少条线路穿过。`0` 表示不铺                                                                                                                                                                                              |
| `villageRailSpacing`             | 数字                 | `48`   | 同一村庄中，一条线路的路基与下一条之间至少相隔多少格空地。`1` 让它们仅隔一格，资源包就是这样建出平行线路的车场的                                                                                                                    |
| `villageRailDirection`           | 文本                 | `any`  | 线路的走向：`ew` 为东西向，`ns` 为南北向，`any` 为每个村庄随机掷定。`e`、`w`、`n` 和 `s` 的含义与之相同                                                                                                                             |
| `villageRailWidth`               | 数字                 | `3`    | 路基的最小宽度。`3` 在正中承载一条轨道，`5` 承载两条；要求的轨道数超出该宽度所能容纳时，路基会加宽以容纳它们                                                                                                                        |
| `villageRailTracks`              | 数字                 | `0`    | 同一路基承载多少条轨道，并排铺设，彼此相隔 `villageRailTrackGap`。**路基会加宽以容纳全部轨道**，所以三条轨道共用一个路基，而不会变成三条线路。`0` 表示宽度不足五格的路基铺一条轨道，更宽的铺两条                                    |
| `villageRailTrackGap`            | 数字                 | `2`    | 路基上的轨道彼此相隔多少格，以中心到中心计。允许的最小值 `2` 会在它们之间留一格路基，这样可以避免它们像相邻的铁轨那样互相弯向对方                                                                                                   |
| `villageRailBlock`               | 方块                 | 空     | 轨道。留空则铺设原版铁轨，矿车可在其上行驶；任何其他方块都按原样铺设                                                                                                                                                                |
| `villageRailTrackSeat`           | `auto`、`on` 或 `in` | `auto` | 轨道的位置。`auto` 把铁轨方块放在路基上，而把任何其他方块与路基表面齐平地嵌入；`on` 始终铺在路基上；`in` 始终嵌入路基。资源包若要用铁块或台阶来做出铁轨的样子，而不是矿车铁轨，就把轨道嵌入路基，这样平交道口会与路面齐平地穿过路面 |
| `villageRailBedBlock`            | 方块                 | 空     | 轨道之下的路基。留空则铺砾石                                                                                                                                                                                                        |
| `villageRailTieBlock`            | 方块                 | 空     | 每隔 `villageRailTieRun` 行横铺在路基上的枕木。留空则铺木板                                                                                                                                                                         |
| `villageRailTieRun`              | 数字                 | `2`    | 枕木相隔多少行                                                                                                                                                                                                                      |
| `villageRailShoulderBlock`       | 方块                 | 空     | 装饰路基最外侧的几列，是轨道旁的维护小路，相当于铁路对应道路人行道的设施。留空则不铺                                                                                                                                                |
| `villageRailShoulderWidth`       | 数字                 | `1`    | 该路肩每侧有几列宽，加在 `villageRailWidth` 之外                                                                                                                                                                                    |
| `villageRailPowerBlock`          | 方块                 | 空     | 每隔 `villageRailPowerRun` 行嵌入线路的动力轨道。留空则使用原版动力铁轨；不是铁轨的方块则直接铺在那里                                                                                                                               |
| `villageRailPowerBase`           | 方块                 | 空     | 动力轨道之下用来给它供能的方块。留空则使用红石块                                                                                                                                                                                    |
| `villageRailPowerRun`            | 数字                 | `0`    | 每隔这么多行，在原版铁轨轨道中嵌入一根位于红石块上的动力铁轨，让矿车持续行驶。`0` 表示不设置动力轨道，且任何非原版铁轨的轨道都会忽略它                                                                                              |
| `villageRailSupportBlock`        | 方块                 | 空     | 栈桥之下的立柱。留空则使用原木                                                                                                                                                                                                      |
| `villageRailDeckBlock`           | 方块                 | 空     | 栈桥承载路基的桥面。留空则使用木板                                                                                                                                                                                                  |
| `villageRailBarrierBlock`        | 方块                 | 空     | 沿栈桥桥面两侧边缘的栏杆。留空则不立                                                                                                                                                                                                |
| `villageRailBridgeFrameBlock`    | 方块                 | 空     | 长栈桥上方的框架：桥面两侧各立一根柱子，顶部横一根梁。每个带框架的行，其支撑柱也一直通到路基。留空则不建                                                                                                                            |
| `villageRailBridgeFrameTopBlock` | 方块                 | 空     | 该框架顶部的横梁。留空则使用 `villageRailBridgeFrameBlock`                                                                                                                                                                          |
| `villageRailBridgeFrameHeight`   | 数字                 | `4`    | 框架在桥面上方留出多少格净空，横梁位于其上一格                                                                                                                                                                                      |
| `villageRailBridgeFrameRun`      | 数字                 | `24`   | 当栈桥长到足以容纳多个框架时，相邻框架相隔多少行                                                                                                                                                                                    |
| `villageRailBridgeFrameLeast`    | 数字                 | `24`   | 能得到框架的最短栈桥。更短的栈桥保持朴素                                                                                                                                                                                            |
| `villageRailTunnelBlock`         | 方块                 | 空     | 线路穿过山丘时衬砌墙壁和顶板的方块。留空则不挖隧道，所有山丘都被切开                                                                                                                                                                |
| `villageRailTunnelDepth`         | 数字                 | `6`    | 路基之上必须有多少地面，一段路才会被钻通而不是切开。需要 `villageRailTunnelBlock`                                                                                                                                                   |
| `villageRailTunnelLightBlock`    | 方块                 | 空     | 沿铁路隧道顶板中心线嵌入的光源。留空则不设灯                                                                                                                                                                                        |
| `villageRailTunnelLightRun`      | 数字                 | `8`    | 这些隧道灯之间相隔多少格，以世界坐标为基准，使各片段保持一致                                                                                                                                                                        |
| `villageRailClimb`               | 数字                 | `8`    | 线路每升降一格，要先水平延伸多少行。`1` 表示与道路一样陡                                                                                                                                                                            |
| `villageRailTail`                | 数字                 | `48`   | 线路在两端越过村庄最后一个建筑片段后继续延伸多远                                                                                                                                                                                    |

**线路走向。** 各线路平行，沿 `villageRailDirection` 指定的轴线延伸，并依次从水井广场向外隔开，先一侧再另一侧，每条线路的路基与下一条的路基之间至少保留 `villageRailSpacing` 格地面。线路从不穿过广场或地块：它在第一条街道之前铺设，因此村庄的每条街道和每座房屋都围绕它布置，待村庄布局完成后，它会被修剪为已生长的村庄加上两端各 `villageRailTail` 的长度。

**坡度。** 铁路不像道路那样爬升。它的路基跟随经过长距离平滑后的地面，最多每隔 `villageRailClimb` 行变化一格高度。地面下陷超过三格的地方，线路改走栈桥，在每四行一根的 `villageRailSupportBlock` 立柱上铺 `villageRailDeckBlock`，无论是跨水还是跨沟壑都是如此。地面升高的地方，线路被切开，或者在路基之上的地面达到 `villageRailTunnelDepth` 深且持续十二行或更多时，用 `villageRailTunnelBlock` 钻通。整条线路沿线在路基之上保留四格净空。栈桥从头到尾位于同一高度，其两侧的路基通过坡道与该高度衔接；当保持栈桥水平与爬升速率相冲突时，以水平为准，其旁的坡道可能比 `villageRailClimb` 所说的更早升降。一段至少有 `villageRailBridgeFrameLeast` 行的栈桥，在 `villageRailBridgeFrameBlock` 指定了方块之后会设置桥上框架，相隔 `villageRailBridgeFrameRun` 行，并以栈桥中点为中心对称分布，每个带框架的行，其支撑柱也随之一直通到路基。道路穿过线路的那一行保持敞开。

**交叉口。** 街道笔直地穿过线路，并在路基两侧各延伸出七格或更多。将止于线路上或这七格之内的街道，在坡度允许时会继续穿越过去，否则就在距路基七格处停下；将起始于线路上或沿着线路延伸的街道则被拒绝。在交叉口，是街道迁就线路的坡度，而不是反过来，并在两侧以其自身可行走的坡度坡道升降到该高度。路面保持原样，轨道在其上高出一格穿过，因此矿车可以穿过道路，村民也可以穿过轨道。钻通山丘的线路根本不会被穿越：街道从隧道上方经过。

**门阶。** 在 `terrainAdaptation` 为 `true` 时，村庄建筑不会在自身范围之外放置楼梯方块：原版在门前放置的门阶楼梯会被省去，因为道路临街面和地块围裙自会把地面延伸到门口。

**轨道。** `villageRailBlock` 为空时，轨道是沿线路方向的原版铁轨，而 `villageRailPowerRun` 每隔若干行就在红石块上设一根动力铁轨，让矿车能行驶整条线路。资源包若想用铁块、栏杆或其他任何东西，只需指定它们，线路就会按原样用该方块来装饰。

#### 村庄地铁

*村庄*

| 设置                            | 类型   | 默认值 | 作用                                                                                                                                 |
| ------------------------------- | ------ | ------ | ------------------------------------------------------------------------------------------------------------------------------------ |
| `villageSubwayLines`            | 数字   | `0`    | 一个村庄挖多少条地下铁路线。0 表示不挖，也不进行任何随机判定，因此村庄的布局与没有地铁时完全相同                                     |
| `villageSubwayDepth`            | 数字   | `24`   | 路基位于地表之下多深。线路的坡度依据其上方的地面来定，因此它在该深度跟随地势起伏，而不是水平延伸                                     |
| `villageSubwaySpacing`          | 数字   | `64`   | 一个村庄的各条地铁线路彼此保持多远的间距                                                                                             |
| `villageSubwayDirection`        | 字符串 | `any`  | 地铁线路的走向：`ew` 为东西向，`ns` 为南北向，`any` 为每个村庄随机掷定                                                               |
| `villageSubwayWidth`            | 数字   | `3`    | 路基有多宽，不含路肩                                                                                                                 |
| `villageSubwayTracks`           | 数字   | `0`    | 路基承载多少条平行轨道。0 表示宽度允许多少就铺多少                                                                                   |
| `villageSubwayTrackGap`         | 数字   | `2`    | 平行轨道彼此相隔多远                                                                                                                 |
| `villageSubwayBlock`            | 方块   | 空     | 轨道方块。留空则铺设原版铁轨                                                                                                         |
| `villageSubwayTrackSeat`        | 字符串 | `auto` | 轨道是放在路基上、嵌入路基，还是用 `auto` 由方块自行决定                                                                             |
| `villageSubwayBedBlock`         | 方块   | 空     | 构成路基的方块。留空则使用砾石                                                                                                       |
| `villageSubwayTieBlock`         | 方块   | 空     | 横铺在路基上作为枕木的方块。留空则使用木板                                                                                           |
| `villageSubwayTieRun`           | 数字   | `2`    | 枕木相隔多少格                                                                                                                       |
| `villageSubwayShoulderBlock`    | 方块   | 空     | 路基两侧的方块。留空则不设路肩                                                                                                       |
| `villageSubwayShoulderWidth`    | 数字   | `1`    | 该路肩有多宽                                                                                                                         |
| `villageSubwayPowerBlock`       | 方块   | 空     | 动力轨道方块。留空则使用原版动力铁轨                                                                                                 |
| `villageSubwayPowerBase`        | 方块   | 空     | 设在动力轨道之下用来驱动它的方块。留空则使用红石块                                                                                   |
| `villageSubwayPowerRun`         | 数字   | `0`    | 动力轨道相隔多少格。0 表示不设置                                                                                                     |
| `villageSubwayTunnelBlock`      | 方块   | 空     | 衬砌钻孔的方块：两侧的墙壁及其上方的顶板。留空则钻孔及其车站都不加衬砌                                                               |
| `villageSubwayTunnelLightBlock` | 方块   | 空     | 嵌入隧道顶板作为光源的方块。留空则不设灯                                                                                             |
| `villageSubwayTunnelLightRun`   | 数字   | `8`    | 这些灯之间相隔多少格，以世界坐标为基准，使各片段保持一致                                                                             |
| `villageSubwayClimb`            | 数字   | `8`    | 一条线路要延伸多少格，才可以升降一格                                                                                                 |
| `villageSubwayTail`             | 数字   | `48`   | 线路在越过村庄自身的建筑片段之后，延伸多远才停止                                                                                     |
| `villageSubwaySurfaces`         | 数字   | `25`   | 一条地铁线路在一端爬升到地表，并从那里作为普通铁路继续延伸的百分比几率，身后是隧道，前方是露天轨道。`0` 让每条地铁在全长上都埋在地下 |

**爬出地面。** `villageSubwaySurfaces` 是一条线路不再从头到尾埋在地下，而是在一端爬升到地表，并从那里作为普通铁路继续延伸的百分比几率，身后是隧道，前方是露天轨道。爬升遵循 `villageSubwayClimb`，即每经过那么多行升一格，因此深度为 `villageSubwayDepth` 的线路仅坡道就要花去深度乘以爬升率那么多行，并且在其后还需要相当长的一段距离才名副其实；两者都没有空间的线路就只会留在地下。在带有车站的短线路上，调高 `villageSubwayClimb` 才能为两者腾出空间。

#### 地铁站

*村庄*

| 设置                         | 类型 | 默认值                 | 作用                                                                                                                                                                                                                                                                                                   |
| ---------------------------- | ---- | ---------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `villageSubwayStationLength` | 数字 | `0`                    | 车站大厅有多少格长，以线路最靠近水井的那一行为中心。0 表示完全不建车站                                                                                                                                                                                                                                 |
| `villageSubwayStationRun`    | 数字 | `0`                    | 沿线路在水井处的车站之后，其余车站相隔多少格。每个车站都会沿线稍微滑动，寻找能容纳它的地面，找不到的地方就不建。0 表示只建那一个                                                                                                                                                                       |
| `villageSubwayStationRepeat` | 数字 | `12`                   | 车站建筑中有多少层重复，使一份建筑适用于任何深度：竖井以这一段的整份副本增长，而走廊吸收多出的部分。它必须是楼梯的整数圈，否则各段楼梯无法衔接。`0` 表示从不扩展建筑                                                                                                                                   |
| `villageSubwayStationFoot`   | 数字 | `4`                    | 车站建筑底部有多少层只铺设一次，位于重复部分之前。地板和通向站台的门洞就在这里                                                                                                                                                                                                                         |
| `villageSubwayPlatformWidth` | 数字 | `3`                    | 大厅在路基两侧各向外拓宽多远以构成站台                                                                                                                                                                                                                                                                 |
| `villageSubwayPlatformBlock` | 方块 | 空                     | 站台地板所用的方块。留空则用隧道衬砌铺地板                                                                                                                                                                                                                                                             |
| `villageSubwayStation`       | 文本 | 空                     | 每个车站所依据的结构文件，写作 `mypack:subway_station`，并从该资源包的 `structures` 文件夹读取。其方块按建造时的样子铺设，以海绵代表隧道衬砌，其空气格会被挖空，因此地下所立的就是这份建筑本身，而不是对它的描述。只有当此项指定了能加载的建筑时，线路才会有车站：留空，或名称无法加载，则完全不建车站 |
| `villageSubwayRailingBlock`  | 方块 | `minecraft:iron_bars`  | 围在车站楼梯顶部、与街道相通处的方块，防止有人走进井里。留空则楼梯顶部不设栏杆                                                                                                                                                                                                                         |
| `villageSubwayBenchBlock`    | 方块 | `minecraft:oak_stairs` | 设在车站站台上以及楼梯顶部旁的长椅的座位。楼梯方块会被转向背离线路，看起来就是长椅；任何方块都可以。留空则不设长椅                                                                                                                                                                                     |
| `villageSubwayBenchEndBlock` | 方块 | `minecraft:log`        | 车站长椅两端的扶手。留空则座位两端光秃                                                                                                                                                                                                                                                                 |
| `villageSubwayBenchLength`   | 数字 | `5`                    | 车站长椅有多长，含扶手在内。`0` 表示不设长椅                                                                                                                                                                                                                                                           |

**车站。** 在设置了 `villageSubwayStationLength` 且 `villageSubwayStation` 指定了能加载的建筑之后，地铁线路会在最靠近水井之处得到一个车站，并沿线每隔 `villageSubwayStationRun` 格再有一个。其中每一个都会向两侧滑动几格，寻找地面能容纳的位置，避开已被占用的车站，附近找不到可行位置时就直接不建，因此线路上永远不会有没有出入口的大厅。大厅是向两侧各拓宽 `villageSubwayPlatformWidth` 的路基，地板铺 `villageSubwayPlatformBlock`，墙壁和顶板采用隧道衬砌，并由隧道自身的 `villageSubwayTunnelLightBlock` 和 `villageSubwayTunnelLightRun` 照明。从站台出发，一条走廊通向一个楼梯井，楼梯井爬升到道路旁边的街道上，绝不在道路之下，也绝不穿过水井广场或房屋；爬升过长而无法直行时，走廊会先沿大厅折返。街道层的楼梯顶部围着一圈 `villageSubwayRailingBlock` 栏杆，靠近的一端留作入口敞开，而站台上以及楼梯顶部旁各有一张长椅，座位为 `villageSubwayBenchBlock`，扶手为 `villageSubwayBenchEndBlock`，长度为 `villageSubwayBenchLength`。

**手工建造车站。** `villageSubwayStation` 指定每个车站所依据的结构文件，没有它就不建任何车站。资源包借此附带某人亲手建造的造型，而不是靠设置描述出来的造型。在世界中把它建好，用任意方块标记该结构，导出，然后随资源包一起放置：其方块按建造时的样子铺设，以海绵代表隧道衬砌，其空气格会被挖空。一份建筑可适用于任何深度，因为它的中间部分会重复——`villageSubwayStationFoot` 层在底部只铺设一次，包含地板和通向站台的门洞，然后把接下来的 `villageSubwayStationRepeat` 层整份堆叠上去，直到建筑到达街道。该段必须是楼梯的整数圈，否则两份副本衔接处的各段楼梯无法对接。建筑自带通向街道的出口。

#### 铁路连接

*村庄*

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
    "villageRailLinkPlatformBlock": "minecraft:stonebrick"
  }
}
```

铁路连接把相邻的村庄连成一个网络。村庄在村庄网格（`structureSpacing`）中每个单元格建立一个，而连接沿着两个单元格之间的接缝铺设：每个村庄的第一条线路越过其尾端继续延伸成为支线，笔直地通向接缝，并与沿接缝铺设的干线成直角相接。干线从一条支线延伸到另一条，从不越过任何一端。它需要 `villageRailLines`，在没有地面线路的资源包中则需要 `villageSubwayLines`，并且 `villageRailLinks` 默认为 `false`。

| 设置                           | 类型       | 默认值  | 作用                                                                                                         |
| ------------------------------ | ---------- | ------- | ------------------------------------------------------------------------------------------------------------ |
| `villageRailLinks`             | true/false | `false` | `true`：连接第一条线路隔着接缝相对的相邻村庄。`false`：相邻村庄不以铁路相连                                  |
| `villageRailLinkLeast`         | 数字       | `128`   | 所铺连接的最短长度，支线加干线再加支线，以格计                                                               |
| `villageRailLinkMost`          | 数字       | `1024`  | 所铺连接的最长长度，支线加干线再加支线，以格计                                                               |
| `villageRailLinkBridgeMost`    | 数字       | `96`    | 一条连接可能需要的最长桥梁。需要跨越更宽的水面或更深的落差的连接不会铺设                                     |
| `villageRailLinkTunnelMost`    | 数字       | `192`   | 在 `villageRailTunnelBlock` 会钻隧道的情况下，一条连接可能需要的最长隧道。需要钻得更远的连接不会铺设         |
| `villageRailLinkStation`       | 文本       | `both`  | 每条支线在干线之前的车站：`both` 在线路两侧各铺一个站台，`one` 在驶向干线的列车左侧铺一个站台，`none` 则不建 |
| `villageRailLinkStationLength` | 数字       | `16`    | 车站站台有多少行长。`0` 表示不建车站                                                                         |
| `villageRailLinkPlatformWidth` | 数字       | `3`     | 每个站台有多少格宽                                                                                           |
| `villageRailLinkPlatformBlock` | 方块       | 空      | 建造站台所用的方块。留空则使用石砖                                                                           |

**哪些村庄会连接。** 只有当两个村庄位于相邻的单元格中，它们的第一条线路沿着穿过其间接缝的轴线延伸，并且整条连接沿轨道从井到井测得的长度介于 `villageRailLinkLeast` 与 `villageRailLinkMost` 格之间时，两个村庄才会连接。决定的每一部分都由种子和这两个村庄的位置算出，因此无论先生成哪个村庄或区块，结果都相同。无法完整建成的连接根本不会铺设，绝不会只建一半：需要比设置所允许更长的桥或隧道、越过世界边界、撞上林地府邸、让两个村庄比 `structureSeparation` 所允许的更近，或使交汇处太靠近单元格的角落，都属于这种情况。干线只会铺向确实已建立的村庄：当 `structureMost` 之类的上限阻止了邻村，或邻村长得太小而无法保留时，干线的两半都不会建，越过该村庄自身尾端的支线也不会建。固定位置的村庄以同样的方式连接，每个单元格一个；含有两个固定村庄的单元格，两者都不连接。其他村庄在生长时会避开连接的支线和干线，就像它们彼此避让那样。

**坡度。** 支线和干线都是铁路线，其坡度、架桥、挖隧道和交叉的处理与村庄线路完全相同，使用上文的 `villageRailClimb` 以及栈桥和隧道设置。支线与干线相接处，两者都保持水平，其旁的车站也是如此。

**交汇处。** 支线只与干线靠近的那条轨道相接。该轨道在支线中线与之相遇处断开，支线的左轨道向左弯入，右轨道向右弯入，而远侧的轨道笔直穿过。以两条轨道、干线在上方、支线从下方而来为例：

```
xxxxxxx
ooooooo
xxxxxxx
oooxooo
xxoxoxx
 xoxox
```

`x` 是路基，`o` 是轨道。当两条支线会在相距几格之内抵达时，第二个村庄的第一条线路会移过去与第一条对齐，两者改在十字路口相接：每条支线只按上述方式并入各自靠近的轨道，干线的两条轨道都在支线中心处断开，并且没有任何铁轨与另一条交叉：

```
 xoxox
xxoxoxx
oooxooo
xxxxxxx
oooxooo
xxoxoxx
 xoxox
```

单轨干线没有第二条轨道可以给另一条支线，因此支线会在单轨上迎头相遇的连接不会铺设。在单轨的情况下，支线的轨道向左弯入干线轨道，而弯道之外的干线轨道则止于其上。这些弯道的形状是固定设置的，因此原版铁轨只在绘制的交汇处转弯，别处不会。

**车站。** 支线在交汇处之前的最后几行是车站：由 `villageRailLinkPlatformBlock` 制成、与铁轨齐平的站台，外侧边缘围以 `villageSubwayRailingBlock` 栏杆，每个站台的中段设一张 `villageSubwayBenchBlock` 长椅。

**地铁。** 在只有地铁线路的资源包中，连接承载村庄的第一条地铁线路。该线路从地下爬升向干线，坡道长 `villageSubwayDepth` 乘以 `villageSubwayClimb` 行，并在地表到达车站和交汇处；这类村庄只在一侧连接，即连接较短的那一侧，而干线是依据 `villageRail` 设置建造的地面铁路。当某条支线没有空间容纳该坡道及其车站时，干线则改为下沉到地铁：整条连接，包括支线和干线，都留在 `villageSubwayDepth` 的地下，依据 `villageSubway` 设置建造，并在没有车站的情况下于同样的交汇处相接。

#### 村庄装饰

*村庄*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "villageDecor": ["mypack:street_flowers=2", "mypack:street_tree=1", "empty=3"],
    "villageDecorSpacing": 3
  }
}
```

| 设置                  | 类型               | 默认值 | 作用                                                                                                                                                 |
| --------------------- | ------------------ | ------ | ---------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villageDecor`        | `name=weight` 列表 | 无     | 沿村庄道路的路肩散布本资源包自己的世界生成内容。名称是世界生成注册键，权重是该条目在各位置中所占的份额，而 `empty=weight` 是保持空白的位置所占的份额 |
| `villageDecorSpacing` | 整数，1 到 16      | `3`    | 沿村庄道路每一侧的装饰位置之间的间隔，单位为方块。限制在 1 到 16 之间。比间距更宽的模板可能会挤到相邻的模板                                          |

`villageDecor` 沿村庄道路的路肩散布资源包自己的世界生成内容，这能避免村庄看起来只是几座房屋立在光秃秃的草地上。每个条目写作 `name=weight`：名称是世界生成注册键，例如 `mypack:street_flowers`，权重是该条目在各位置中所占的份额。名称 `empty` 表示保持空白的位置所占的份额，这一项最需要设对，因为没有它的列表会填满每个路肩上的每个位置，村庄就会变成一座苗圃而不是一条街道。

道路每一侧每隔 `villageDecorSpacing` 个方块就是一个位置，默认是三个，按世界坐标计数，因此间距会从一个道路片段延续到下一个片段。比间距更宽的模板可能会挤到相邻的模板。位于村庄任何片段之内、道路本身之上、门前，或者地面不是立在坚实之物上的开阔空气处的位置，都会被跳过。每个位置上长出什么，由世界种子和该位置本身算出，因此同一个世界总是以同样的方式散布。

该名称指向 `<namespace>/worldgen/*.json` 中一个普通的世界生成条目，因此 `decoration`、`tree` 或 `imprint` 都可以，且各自保留自己的方块、大小和散布方式。这里只用到该条目的形态：它的生物群系、维度、高度和稀有度是它在整个世界中自行播撒的方式，而村庄并不参考它们，所以专为路肩编写的条目最好不要用于别处。路肩是立在地面上的开阔空气，因此这样的条目需要把 `replace` 设为 `minecraft:air`；从未写出 `replace` 的条目会被赋予通常的默认值 `minecraft:stone`，在这里悄悄地什么也不放。

在 `terrainAdaptation` 为 `true` 期间，一个位置上长出的任何东西都会被固定下来，免受村庄自身整理的影响，因此立在路肩上的树不会在下一个区块被装饰时再被砍掉。`terrainAdaptation` 为 `false` 时，没有整理需要抵御，散布的效果相同。

#### 按生物群系划分的村庄设置

*村庄*

**一个生物群系可以有不同的建法。** `settings` 中的 `biomes` 对象为某个指定的生物群系保存它自己的村庄设置，因此沙漠村庄可以铺砂岩街道，而平原村庄铺混凝土，二者无需成为不同的资源包。生物群系可以用 ID 指定，例如 `minecraft:desert`，也可以用 Forge 生物群系类型指定，例如 `SANDY`、`SNOWY`、`MESA`、`JUNGLE` 等；精确的 ID 先于类型被查看，因此可以为某一个生物群系覆盖一条通用规则。某个分节中未提及的所有内容，都回退为其上方的普通设置。

```json
{
  "settings": {
    "villagePathBlock": "minecraft:concrete:15",
    "villageSubwayTunnelBlock": "minecraft:stonebrick",
    "biomes": {
      "SANDY": {
        "villagePathBlock": "minecraft:sandstone:2",
        "villageSubwayTunnelBlock": "minecraft:sandstone"
      },
      "minecraft:icy_plains": {
        "villageSubwayTunnelBlock": "minecraft:packed_ice"
      }
    }
  }
}
```

道路、桥梁、铁路、地铁、车站或下水道所接受的每个方块设置都适用于此，并且加权混合语法在分节内部与在外部同样有效。生物群系是在建造每个片段时读取的，而在地面生物群系发生变化的地方，方块会重新选取，因此跨出沙漠的道路或铁路会在边界处当场更换材料。世界加载时的一行日志会说明资源包附带了多少个分节并列出它们的名称，开启调试后，每个生物群系还会说明它采用了哪个分节，或者说明它没有采用任何分节以及它本会对应哪个分节。

### Blast Plaster

*各分组的作用*

爆炸之后会发生什么，由 `<namespace>/blastplaster/*.json` 决定。`default` 交由资源包决定；`global` 忽略资源包文件，让本模组自身的默认值覆盖 Blast Plaster 的配置；`off` 则把控制权完全交还给 Blast Plaster 自己的配置。

### 结构

*各分组的作用*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "structureSpacing": ["temples=24", "monuments=40", "mineshafts=200"],
    "structureSeparation": ["monuments=12"],
    "structureMinDistanceFromSpawn": ["strongholds=1000"],
    "structureBiomes": ["temples=minecraft:desert,SANDY"],
    "structureBiomesAreBlacklist": false,
    "structureSpawns": ["temples=minecraft:witch:1:1:1", "monuments="],
    "structureSpawners": ["dungeons=minecraft:zombie,minecraft:husk"],
    "structureAt": ["villages=1000,-500"],
    "structureMost": ["villages=100"]
  }
}
```

| 设置                            | 类型                                         | 默认值  | 作用                                                                                                                                                 |
| ------------------------------- | -------------------------------------------- | ------- | ---------------------------------------------------------------------------------------------------------------------------------------------------- |
| `structureSpacing`              | `structure=chunks` 的列表                    | 原版    | 结构按多大间距播种。适用于神殿、海底神殿、林地府邸、末地城和要塞；对 `mineshafts` 而言，该数字表示每这么多个区块出现一个，因为原版就是这样放置它们的 |
| `structureSeparation`           | `structure=chunks` 的列表                    | 原版    | 同类结构之间最近允许多近。适用于海底神殿、林地府邸、末地城、要塞和村庄；对村庄而言，它是相邻两个村庄之间至少相隔的区块数，无论网格本来允许多近       |
| `structureMinDistanceFromSpawn` | `structure=blocks` 的列表                    | 原版    | 结构距离世界出生点多远才开始生成                                                                                                                     |
| `structureBiomes`               | `structure=biome,biome` 的列表               | 原版    | 结构在哪些生物群系中生成，可用注册名或生物群系字典类型指定。适用于除末地城以外的所有结构，因为在此版本中末地只有一个生物群系                         |
| `structureBiomesAreBlacklist`   | `structure=true` 或 `structure=false` 的列表 | `false` | 每个结构的生物群系列表的方向                                                                                                                         |
| `structureSpawns`               | `structure=entity:weight:least:most` 的列表  | 原版    | 无论周围生物群系如何规定，结构都会生成的生物。只有神殿、海底神殿和下界要塞设有这样的列表；等号后留空一行会让该结构不再生成任何自身的生物             |
| `structureSpawners`             | `structure=entity` 的列表                    | 原版    | 原版结构内的刷怪笼生成什么，用逗号分隔则每个刷怪笼随机选一个。会放置刷怪笼的有四种：地牢、废弃矿井、下界要塞和要塞                                   |
| `structureAt`                   | `structure=x,z` 的列表                       | 无      | 把结构固定在精确的位置。参见[位于精确位置的结构](07-generating-the-world.md#位于精确位置的结构)                                                      |
| `structureMost`                 | `structure=count` 的列表                     | 无      | 一个维度最多可容纳多少个某种结构。只有村庄读取它，且用 `structureAt` 固定的村庄无论如何都会建立                                                      |

可以按名称关闭原版结构，并按维度分别设置。放置由四个写成 `structure=value` 的列表控制，每行一条：`structureSpacing` 决定播种间距，`structureSeparation` 决定同类结构最近能多近，`structureMinDistanceFromSpawn` 决定从多远开始出现，`structureBiomes` 与 `structureBiomesAreBlacklist` 决定允许出现在哪里。

```
temples=24
monuments=40
mineshafts=200
```

```
temples=minecraft:desert,SANDY
monuments=minecraft:deep_ocean
```

并非每种结构都理解每项设置。间距适用于神殿、海底神殿、林地府邸、末地城和要塞；对 `mineshafts` 而言，该数字表示每这么多个区块出现一个而非网格，因为原版就是这样放置它们的。间隔适用于海底神殿、林地府邸、末地城、要塞和村庄；对村庄而言，它是相邻两个村庄之间至少相隔的区块数，无论网格本来允许多近。`structureMost` 限制一个维度最多可容纳多少个某种结构，例如 `villages=100`：一旦建立了这么多个，无论网格会把下一个放在哪里，都不再建立新的，而用 `structureAt` 固定的村庄则无论如何都会建立。只有村庄读取它。生物群系设置适用于除末地城以外的所有结构，因为在此版本中末地只有一个生物群系，无从选择。末地城仍然在网格内自行挑选位置：它们只会坐落在地表达到 y60 的外岛上，所以提高间距能让它们变稀疏，却无法把一座末地城放到虚空之上。下界要塞位于原版没有公开的固定网格上，因此只有生物群系列表和出生点距离列表对它们有效。村庄保留自己的 `villageSpacing`、`villageBiomes` 等设置。

`structureSpawns` 替换结构所生成的生物，无论周围生物群系如何规定，写成 `structure=namespace:entity:weight:least:most`，以逗号分隔：

```
netherbridges=minecraft:blaze:10:2:3,minecraft:wither_skeleton:8:5:5
temples=minecraft:witch:1:1:1
monuments=
```

在此版本中，只有神殿、海底神殿和下界要塞设有这样的列表；村庄的村民由建筑部件自身放置，而废弃矿井、要塞和末地城则改用刷怪笼和已放置的生物。像上面的 monuments 那样，等号后留空，会让该结构不再生成任何自身的生物。

`structureSpawners` 指定原版结构内的刷怪笼生成什么，写成 `structure=namespace:entity`，以逗号分隔则每个刷怪笼随机选一个：

```
dungeons=minecraft:zombie,minecraft:husk
mineshafts=minecraft:cave_spider
netherbridges=minecraft:wither_skeleton
strongholds=minecraft:silverfish
```

有四种原版结构会放置刷怪笼：地牢房间、废弃矿井走廊、下界要塞王座和要塞传送门房间。每一种都单独生效，所以其他模组放置的刷怪笼不会被触及。地牢通常从各模组通过 Forge 添加的列表中挑选，因此在此处指定它们也会接管这一选择。

间距决定结构在何处播种，所以在已存在的世界里修改它，已有的结构保持原样，新的结构则会放在另一套网格上。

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
    "skyAnimals": false,
    "threatItems": ["minecraft:diamond_sword=5,1", "minecraft:diamond=1,16,batch"],
    "threatLevels": [10, 25, 50],
    "threatMost": -1,
    "threatSpawnRate": 2.0,
    "threatNotice": 16.0,
    "threatSays": ["1=Something out there has taken notice of you.", "0=The world loses interest in you."]
  }
}
```

| 设置                          | 类型                      | 默认值 | 作用                                                                                                                                                                 |
| ----------------------------- | ------------------------- | ------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `surfaceDayMonsterRate`       | 浮点数                    | `1.0`  | 白天地表敌对生物生成的倍率，`1.0` 即原版，因此可以关闭白天地表的生成而不影响洞穴                                                                                     |
| `surfaceNightMonsterRate`     | 浮点数                    | `1.0`  | 夜间地表的同类倍率                                                                                                                                                   |
| `undergroundDayMonsterRate`   | 浮点数                    | `1.0`  | 白天地下的同类倍率                                                                                                                                                   |
| `undergroundNightMonsterRate` | 浮点数                    | `1.0`  | 夜间地下的同类倍率                                                                                                                                                   |
| `monsterCap`                  | 整数                      | `-1`   | 同时可加载多少敌对生物。原版为 70，`-1` 表示保持不变                                                                                                                 |
| `creatureCap`                 | 整数                      | `-1`   | 被动动物的同类上限。原版为 10                                                                                                                                        |
| `ambientCap`                  | 整数                      | `-1`   | 蝙蝠之类生物的同类上限。原版为 15                                                                                                                                    |
| `waterCreatureCap`            | 整数                      | `-1`   | 鱿鱼的同类上限。原版为 5                                                                                                                                             |
| `monsterSpawnLight`           | 整数                      | `-1`   | 在原版检查之外，敌对生物生成所能容忍的最高方块光照。`0` 是现代版本的规则，火把可以完全保护一个洞穴；`-1` 保留原版的随机判定                                          |
| `skyAnimals`                  | 布尔值                    | `true` | `true`：被动生物会在 rubic 世界于其地形窗口之上生成的陆地上定居，尤其是上方的空岛。`false`：动物和蝙蝠只留在下方的地面上。刷怪笼不受这两项影响                       |
| `threatItems`                 | `item=level,count` 的列表 | 无     | 会提高携带者威胁分数的物品，末尾可带可选的 `,each` 或 `,batch`：默认的 `each` 对持有的每一个都加上该等级，最多计到 `count` 个；`batch` 则每持有整整 `count` 个加一次 |
| `threatLevels`                | 整数列表                  | 无     | 进入各个档位的分数，递增，所以 `10, 25, 50` 构成三个档位。留空则关闭威胁等级                                                                                         |
| `threatMost`                  | 整数                      | `-1`   | 分数上限。`-1` 表示不设上限                                                                                                                                          |
| `threatSpawnRate`             | 浮点数                    | `1.0`  | 在最高档位携带者 128 格范围内，在其他倍率之上缩放敌对生物的生成，较低档位按比例分得一部分                                                                            |
| `threatNotice`                | 浮点数，单位为格          | `0.0`  | 敌对生物（包括原版的）能在多远的额外距离外发现最高档位的携带者，同样按比例分摊给较低档位                                                                             |
| `threatSays`                  | `band=message` 的列表     | 无     | 玩家自身档位变化时以黄色显示的话，档位 `0` 是降回第一档以下时的那一句                                                                                                |

各生物群系的生物生成倍率与上限。敌对生物的生成由 `surfaceDayMonsterRate`、`surfaceNightMonsterRate`、`undergroundDayMonsterRate` 和 `undergroundNightMonsterRate` 缩放，每个都是倍率，`1.0` 即原版，因此可以关闭白天地表的生成而不影响洞穴。上限包括 `monsterCap`、被动动物的 `creatureCap`、蝙蝠之类的 `ambientCap` 以及鱿鱼的 `waterCreatureCap`；原版分别为 70、10、15 和 5，`-1` 表示保持不变。`monsterSpawnLight` 在原版检查之外限制敌对生物生成所能容忍的方块光照：`0` 是现代版本的规则，火把可以完全保护一个洞穴，默认的 `-1` 保留原版的随机判定。`skyAnimals` 决定被动生物是否会在 rubic 世界于其地形窗口之上生成的陆地上定居，尤其是上方的空岛：默认的 `true` 让原版的畜群出现在顶层方块所在之处，`false` 则让动物和蝙蝠只留在下方的地面上。刷怪笼不受这两项影响。

威胁等级会给每位玩家所携带的东西打分，并让世界做出回应。`threatItems` 列出计分的物品，写成 `item=level,count` 条目，末尾可带可选的 `,each` 或 `,batch`：默认的 `each` 对持有的每一个都加上该等级，最多计到 `count` 个；`batch` 则每持有整整 `count` 个加一次该等级，只算完整的批次。超过物品堆叠上限的 count 会被截到堆叠上限，所以一整组就是一条条目所能计的最大数量，物品还可以带元数据，例如 `minecraft:dye:4`。每个持有物品的已加载实体都是携带者，不只是玩家：玩家的主物品栏、盔甲和副手、掉落的物品堆、任何带物品栏的实体（如驮运箱子的骡子或运输矿车），以及其他任何生物手持和穿戴的物品，因此一片区域会在躺在、骑行在或走动在那里的东西周围保持危险。创造模式和旁观模式的玩家得分为零。`threatLevels` 是进入各个档位的分数，递增，所以 `[10, 25, 50]` 构成三个档位，`threatMost` 限制分数上限，`-1` 表示不设上限。分数每五秒计算一次。`threatSpawnRate` 在最高档位携带者 128 格范围内，在其他倍率之上缩放敌对生物的生成，较低档位按比例分得变化量的一部分：`2.0` 在最高档翻倍，在三档中的第一档则增加三分之一。`threatNotice` 是敌对生物（包括原版的）能在多远的额外距离外发现最高档位的携带者，同样按比例分摊给较低档位。`threatSays` 是玩家自身档位变化时以黄色显示的话，写成 `band=message` 条目，档位 `0` 是降回第一档以下时的那一句。实体变种可以设置 `threatLeast`，使其只在 128 格内有携带者处于该档位或更高档位时才自然生成。两个列表中任何一个留空都会关闭威胁等级。

### 安置结构

*各分组的作用*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "structureAdaptation": ["villages=beard_thin", "mansions=bury", "monuments=none"]
  }
}
```

| 设置                  | 类型                    | 默认值                                       | 作用                                                                                                                                                |
| --------------------- | ----------------------- | -------------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------- |
| `structureAdaptation` | `structure=mode` 的列表 | 村庄和林地府邸为 `beard_thin`，其余为 `none` | 地形对哪些结构进行适应以及如何适应，涵盖村庄、要塞、废弃矿井、海底神殿和林地府邸。模式有 `none`、`bury`、`beard_thin`、`beard_box` 和 `encapsulate` |

`structureAdaptation` 决定地形对哪些结构进行适应以及如何适应，写成 `structure=mode` 条目，如 `"mansions=bury"`、`"monuments=none"`，涵盖村庄、要塞、废弃矿井、海底神殿和林地府邸，使用现代版本采用的五种模式：`none`、`bury`、`beard_thin`、`beard_box` 和 `encapsulate`。除非另行指定，村庄和林地府邸为 `beard_thin`，其余一律为 `none`。神殿目前不能指定，因为它们只在建造时才放置自身，地形来不及对其做出适应。

### 安置村庄

*各分组的作用*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "terrainAdaptation": true
  }
}
```

| 设置                | 类型   | 默认值  | 作用                                                                                                                                                                      |
| ------------------- | ------ | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `terrainAdaptation` | 布尔值 | `false` | `true`：重新设计村庄如何选择地面并坐落其上：平整的道路、安置好的建筑、堆起的环形土台，以及本节描述的其他一切。它所铺设的内容是永久的。`false`：村庄照常选择地面并坐落其上 |

**它所铺设的内容是永久的。** 它在世界生成时就重塑地形，所以它写入存档的一切都会留在那里。旧版本生成的村庄不会被新版本重新访问或修复，因此用同一个种子在两个不同版本的模组上生成的两个世界并不会一致，世界里的村庄只是那些区块生成当天的一份快照。

`terrainAdaptation` 重新设计村庄如何选择地面并坐落其上，其思路移植自现代版本安置结构的方式，并在此基础上更进一步。村庄只会建立在地面起伏不超过十格的区块上，且绝不会距离另一座村庄不到八个区块；没有这种区块的区域则完全不会建立村庄。水井坐落在其占地所接触到的最低地面上，整座村庄随之移动，其余一切都以此为基准找平。

道路在铺设时就被整平：路面跟随道路宽度范围内最低的天然地面，凸起被削平，凹陷被填上，坡度每级不超过一格，较短的沟壑用木板桥跨过。路面材质跟随其所经过的地面：泥土上是草径，沙子上是砂岩，恶地上是硬化黏土，石头和沙砾上是沙砾，水面上是木板，所以沙漠村庄得到的是砂岩街道而非土路，道路也不再在地面不是草地的地方消失。两条道路相交时，它们在两者中较低的坡度处会合，因为只有双方都能到达的高度，才不会在二者之间留下台阶。

每座建筑坐落在其所临道路之上一格处，该高度取自已铺好的道路，或在道路尚未建造时根据道路将要整平到的地面预测，因此它的门前台阶落在路面上，门则位于台阶之后。如果某座建筑占地的任何一部分之下需要超过两格的人造地面，它就不会建在那里：它会沿着自己的道路滑动最多十二格，寻找最浅的落脚处，如果找不到就整个舍弃，所以建在崎岖地面上的村庄会变得更稀疏，而不是悬空架在那里。建筑周围的一圈在下坡一侧被垫高，在上坡一侧被削低，再往外一圈则又浅一格。

农田保持原版自己的地面高度。路灯立柱立在它们所照亮的道路的坡度上，而不是路旁的路肩上，在道路高出路边之处，其下会填上地面；原版自己的火把柱不再出现在布局中，因为这些路灯取而代之。每座建筑下方的地面会向下填到最近的承托面，使用与其所在之处相同的材质，墙壁和门洞从山坡中开凿出来，屋顶上的泥土被清走，结构中任何一棵树都会被整棵砍倒，树叶随木头一同消失，而仍属于某根留存树枝的每一片树叶则保持不动。林地府邸和零散的特征结构（神殿、小屋、冰屋）在放置之前也要满足同样的平地标准。

它在地形生成时就重塑地形本身，因此以 `true` 生成的世界与以 `false` 生成的不同，现代版本也带有同样的警告，而且除非资源包要求，否则它为 `false`。

### 基岩

*各分组的作用*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "flatBedrock": true,
    "flatBedrockRetrogen": false,
    "flatBedrockRetrogenKey": "0000",
    "bedrockLayers": 1,
    "flatBedrockRoof": true,
    "flatBedrockFiller": "minecraft:stone",
    "flatBedrockFillers": ["-1=minecraft:netherrack", "1=minecraft:end_stone"],
    "flatBedrockDimensions": [0, -1],
    "flatBedrockDimensionsAreBlacklist": false,
    "flatBedrockBiomes": ["minecraft:plains"],
    "flatBedrockBiomeTypes": ["MOUNTAIN"],
    "flatBedrockBiomesAreBlacklist": true
  }
}
```

| 设置                                | 类型                     | 默认值             | 作用                                                                                                                                        |
| ----------------------------------- | ------------------------ | ------------------ | ------------------------------------------------------------------------------------------------------------------------------------------- |
| `flatBedrock`                       | 布尔值                   | `false`            | `true`：用平整的层替换世界底部参差不齐的基岩。除非 `flatBedrockRetrogen` 为 `true`，否则只对新区块生效。`false`：基岩保持参差不齐           |
| `flatBedrockRetrogen`               | 布尔值                   | `false`            | `true`：也平整已存在区块中的基岩。每个区块只处理一次并记住这一点，且无法撤销：原来的形态没有记录在任何地方。`false`：已存在的区块保留其基岩 |
| `flatBedrockRetrogenKey`            | 文本                     | `0000`             | 修改它可让所有区块重新符合铲平条件。已存在的区块只有在 `flatBedrockRetrogen` 设为 `true` 时才会被处理                                       |
| `bedrockLayers`                     | 整数                     | `1`                | 保留多少层基岩                                                                                                                              |
| `flatBedrockRoof`                   | 布尔值                   | `false`            | `true`：在维度有基岩顶盖的地方（如下界顶部）也将其平整。`false`：基岩顶盖保持参差不齐                                                       |
| `flatBedrockFiller`                 | 方块                     | 空                 | 用什么替换被移除的基岩。留空则按维度选择：石头、下界岩、末地石                                                                              |
| `flatBedrockFillers`                | `dimension=block` 的列表 | 下界和末地的默认值 | 按维度指定的填充物，对所列维度覆盖 `flatBedrockFiller`                                                                                      |
| `flatBedrockDimensions`             | 整数列表                 | `0`，主世界        | 在哪些维度中铲平。留空表示所有维度                                                                                                          |
| `flatBedrockDimensionsAreBlacklist` | 布尔值                   | `false`            | `true`：平整会跳过列出的维度。`false`：只对它们生效                                                                                         |
| `flatBedrockBiomes`                 | 生物群系名称列表         | 无                 | 在哪些生物群系中铲平，可用通俗名称、完整注册名、仅路径形式，或 `#` 开头的生物群系字典类型指定，大小写不限。留空表示所有生物群系             |
| `flatBedrockBiomeTypes`             | 字典类型列表             | 无                 | 与 `flatBedrockBiomes` 并用的、需要铲平的生物群系字典类型。`OCEAN`、`RIVER`、`MOUNTAIN` 等等                                                |
| `flatBedrockBiomesAreBlacklist`     | 布尔值                   | `false`            | `true`：平整会跳过列出的生物群系。`false`：只对它们生效                                                                                     |

`flatBedrock` 用平整的层替换参差不齐的那一层，可按维度和生物群系分别设置，填充方块由你选择。`flatBedrockRetrogen` 对已存在的区块也这样做。它无法撤销，原来的图案没有在任何地方记录。`bedrockLayers` 设定保留多少层，`flatBedrockRoof` 在维度有基岩顶时也处理顶部，`flatBedrockFiller` 是替换被移除基岩的方块，留空则按维度选择，也可以改用 `flatBedrockFillers` 为每个维度指定一种。作用于哪些维度和生物群系由 `flatBedrockDimensions`、`flatBedrockBiomes` 和 `flatBedrockBiomeTypes` 决定，`flatBedrockDimensionsAreBlacklist` 和 `flatBedrockBiomesAreBlacklist` 则把这些列表变成排除列表。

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

实体是服务器最大的开销，而其中大多数离任何玩家都很远。`slowDistantEntities` 让 `slowDistance` 格内没有玩家的区块每 `slowRate` 个刻只更新一刻，所以其中的东西仍然会移动、漂浮、燃烧和消失，只是节奏更慢。没有任何东西会被完全搁置不更新。

| 键                    | 必需 | 值                                          | 默认值                | 作用                                                                                         |
| --------------------- | ---- | ------------------------------------------- | --------------------- | -------------------------------------------------------------------------------------------- |
| `slowDistantEntities` | 否   | 布尔值                                      | `true`                | `true`：减慢任何东西。`false`：不减慢任何东西                                                |
| `slowedKinds`         | 否   | `items`、`experience`、`projectiles` 的列表 | `{items, experience}` | 哪些种类被减少刻更新。任何能自行思考的东西总是改为被减慢，且不在此处列出。机器永远不会被减慢 |
| `slowDistance`        | 否   | 整数，64 及以上                             | `192`                 | 距离最近的玩家多远，区块才会被减慢                                                           |
| `slowRate`            | 否   | 整数，1 到 20                               | `4`                   | 被减慢的区块每这么多刻获得一刻更新。`1` 表示不减慢任何东西                                   |
| `neverSlowed`         | 否   | 实体名称列表                                | 无                    | 无论离得多远都不受影响                                                                       |
| `slowRecheck`         | 否   | 整数，1 到 100                              | `20`                  | 多久重新计算一次到最近玩家的距离                                                             |

任何能自行思考的东西，每一只生物、动物、村民和傀儡，无论来自哪个模组，都与其余的区别对待，且完全不在 `slowedKinds` 中列出。它们永远不会被减少刻更新，因为玩家可以看着它们行走。取而代之的是，它们每一刻都照常更新，但思考的频率降低：负责决定下一步做什么的那部分思维（这也是它最耗费资源的部分）每 `slowRate` 刻才询问一次，而不是每三刻一次。它照样移动、下落、溺水、燃烧和寻路，与原本完全一样，只是在没有人靠近时更少改变主意。没有什么可看到的，没有卡顿，也没有追赶，而且玩家走近时，它在进入视野之前就已恢复到平常的状态。因为无法被察觉，所以这不是一个可选项：只要减慢功能开启，它就会发生。

被减少刻更新的东西仍以正常的速度老化。掉落物和经验球各自带有一个决定何时消失的计数器，在被减慢的区块不处理的那一刻，该计数器照样向前推进。所以掉落物仍然在地上停留五分钟而不是二十分钟。减少的只是它每刻所做的事，绝不是它能存在多久。

被某种东西刻意保持加载的区块永远不会被减慢，无论离得多远。那些就是区块加载器所维持的区块，而维持它们的全部意义在于其中的东西继续运转，所以主人不在时仍在运转的农场会按它建造时的速度工作。世界出生点周围的区块不属于此类，因为没有任何东西要求保留它们，所以它们和其他地方一样被减慢。

整个区块要么一起被减慢，要么一起不被减慢，所以其中的东西仍然表现得合乎情理：掉落物落在同一堆里，生物仍然跟随身旁的那一只。每位玩家都只为自己计算，所以独自在外的人无论身在何处，周围都有安静的空间。被骑乘、被命名、被驯服、被拴住、发光、被阻止消失、带有效果，或已在追逐玩家的东西，无论离得多远都不受影响，所有机器也一样。它适用于每个世界，包括模组添加的世界。

### 观察区块处理

*各分组的作用*

将 `worldgenDebug` 设为 `true` 后，每一百轮会输出一行，说明世界如何花费区块处理的工作量：新生成了多少区块，有多少区块在被放走之后又要取回，其中多少是从磁盘读取而不是从仍在等待写入的队列中取出，打开了多少区域文件以及它们被同时全部关闭了多少次，以及任一时刻持有区块数和未完成写入数的最大值。它是为判断生成陆地的时间是花在生成上，还是花在把同一块地面取回上而写的，所以值得在大规模预生成之前开启，之后关闭。

随后还有三行：一行是把区块写回存储，一行是区块的光照计算，一行把陆地本身的生成拆分为地面、游戏附加其上的装饰，以及各个模组附加其上的装饰，并列出最慢的五个名称。这样，一个卡顿的世界就可以被解读为四项独立的开销，而不是一项，并且能指出具体是哪个模组，而不必靠猜。

### 提前造陆

*各分组的作用*

篇幅大到有自己独立的一节，参见[预生成](07-generating-the-world.md#预生成)。

### 等待轮到的方块

*各分组的作用*

水的蔓延、熔岩的冷却和作物的生长，都是方块等待一段时间后才做某件事，而游戏把它们全都放在同一个堆里。每次写出一个区块时，它都要从头到尾遍历整个堆，寻找属于该区块的那几个，所以世界里这类方块越多，每次写入就越慢，无论正在写入的区块本身有没有这样的方块。现在它们按所在区块排序，而一旦堆发生变化或回合推进，这个排序就被丢弃并重做，所以写出一个区块时只需查看与它有关的那一小撮。

### 为区块内的方块扩充空间

*各分组的作用*

区块以切片形式保存，每个切片都持有其中方块种类的一个列表，起初有容纳十六种的空间。超过十六种就意味着要建一个更大的列表，并把切片中四千个方块逐一复制过去，到三十二种时再来一次，到六十四种时又来一次。含有几种石头和矿石的地面会越过所有这些门槛，所以为了一点点空间要做四遍。现在它在第一次空间用尽时就直接跳到这些尺寸中最大的一个，也就是一次复制取代四次，代价是每个切片多出几千字节，而这些空间转眼就会被用上。

### 准备待写入的区块

*各分组的作用*

区块在写出之前，要先转换成写到磁盘上的形式，这需要遍历它的每一个方块，并按名称在一张表里逐个查找。地面是由大段相同的东西构成的，所以同一块石头的同一次查找要做上成千上万遍，现在只需把上一次的答案保留下来，在下一个方块相同时直接复用。这不是一个可以关闭的功能，因为没有什么需要权衡的：无论怎样，答案都是一样的。

### 写出区块

*各分组的作用*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "hurryWritesAbove": 100
  }
}
```

| 设置               | 类型             | 默认值 | 作用                                                                                                                             |
| ------------------ | ---------------- | ------ | -------------------------------------------------------------------------------------------------------------------------------- |
| `hurryWritesAbove` | 整数，单位为区块 | `100`  | 等待写入的已完成区块达到多少时，写入线程不再在每写完一个后休息百分之一秒，而是尽可能快地写。`0` 让它始终保持休息，与游戏本身一致 |

游戏在自己的线程上一次写出一个已完成的区块，每写完一个就休息百分之一秒。这使它无论磁盘多快都被限制在每秒约一百个区块，在有人游玩时绰绰有余，但在批量造陆时远远不够，于是未写入的区块就堆积在内存里。`hurryWritesAbove` 规定等待的区块数达到多少时，它不再休息，而是尽可能快地写。`100` 是默认值，与游戏本身开始压住生成的那个临界点一致；`0` 让它始终保持休息，与游戏本身一致。在等待数量较少时什么都不会改变，而这正是游玩中的每一个寻常时刻。

每次清理运行时，都会即时为它写一行，指明运行的是哪个清扫器、耗时多久、清理前后持有多少，以及当时游戏拥有多少空间。如果这个空间发生变化，会特别说明，因为空间的增长本身就是这类停顿中最长的那些的成因：启动时空间少于最终所需的游戏，会在与它正在做的事毫无关系的时刻反复停下来扩充。启动时就给它允许的最大空间，可以完全避免这一点。

最后一行说明自上次查看以来丢弃了多少工作废料、清理它花了多长时间、共清扫了多少次，以及游戏当前持有它被允许的空间中的多少。造陆本身就会丢弃大量东西，因为每个区块在写出之前都被转换成全新的数组，而这种清理发生在回合之间而不是回合之中，所以它表现为一次卡顿，而不是体现在上面任何一项计数的耗时里。

### 出生点区块

*各分组的作用*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "spawnChunkRadius": 128,
    "spawnChunkRadii": ["0=64", "7=0"]
  }
}
```

| 设置               | 类型                      | 默认值 | 作用                                                                                                                                                                                                                                                                 |
| ------------------ | ------------------------- | ------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `spawnChunkRadius` | 整数，单位为格            | `128`  | 距离世界出生点多远（以格计）的区块无论是否有人在场都保持加载。B 格会从出生点区块向每个方向保持 `r = (B + 8) / 16` 个区块，共 `(2r+1)²` 个，世界在启动时会在其周围准备 `(2r+9)²` 个区块。`128` 就是游戏的做法，保持 289 个、准备 625 个，`0` 则不保持也不准备任何区块 |
| `spawnChunkRadii`  | `dimension=blocks` 的列表 | 无     | 一次为一个维度设定半径，对所列维度覆盖 `spawnChunkRadius`                                                                                                                                                                                                            |

游戏会让世界出生点周围的区块无论是否有人在场都保持加载，好让各模组有一个始终在更新的地方。它在每个方向上是 128 格，约 289 个区块，而且在游戏中无法调整。`spawnChunkRadius` 设定这个距离。`128` 就是游戏的做法，也是默认值，较小的数字保持较小的锚点，`0` 则完全不保持，于是出生点区域和其他地方一样被卸载。`spawnChunkRadii` 一次为一个维度设定半径，写成 `dimension=blocks`，每行一条，对所列维度覆盖 `spawnChunkRadius`。

只有被注册为保持其出生点的维度才会保持，在游戏本身中那只有主世界，下界和末地从来不保持，所以对它们设置此项不会有任何改变。模组添加的维度只有在该模组提出要求时才保持，而这样做的模组往往带着一份资源包根本不想要的、多出来的 289 个区块。世界是否保持加载是另一回事，此项不会触及：被模组标记为保持加载的维度在 `0` 时仍然保持加载，只是不再保持区块。大多数把出生点当作锚点的模组想要的是那里有点什么，而不是 289 个区块的量，所以一个小数字通常能让它们继续工作，而 `0` 则不行。

### 虚空世界

*各分组的作用*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "voidWorld": true,
    "voidPlatformBlock": "minecraft:stone",
    "voidPlatformSize": 5,
    "voidPlatformHeight": 64,
    "voidWorldDimensions": [0],
    "voidWorldDimensionsAreBlacklist": false
  }
}
```

| 设置                              | 类型           | 默认值            | 作用                                                                                                                    |
| --------------------------------- | -------------- | ----------------- | ----------------------------------------------------------------------------------------------------------------------- |
| `voidWorld`                       | 布尔值         | `false`           | `true`：生成一个空世界，在出生点放一个平台，并阻止生物、动物、结构以及模组本来会在那里生成的一切。`false`：世界照常生成 |
| `voidPlatformBlock`               | 方块           | `minecraft:stone` | 平台由什么构成                                                                                                          |
| `voidPlatformSize`                | 整数，单位为格 | `9`               | 平台有多宽，向下取整为奇数，使它以出生点为中心                                                                          |
| `voidPlatformHeight`              | 整数           | `64`              | 平台位于世界底部之上多高的位置                                                                                          |
| `voidWorldDimensions`             | 整数列表       | `0`，主世界       | 哪些维度被清空。只有主世界会得到平台                                                                                    |
| `voidWorldDimensionsAreBlacklist` | 布尔值         | `false`           | `true`：列出的维度是不受影响的那些。`false`：只有列出的维度受影响                                                       |

`voidWorld` 生成一个空世界，在出生点放一个平台，并阻止生物、动物、结构以及模组本来会在那里生成的一切。平台的方块、大小和高度是 `voidPlatformBlock`、`voidPlatformSize` 和 `voidPlatformHeight`；大小向下取整为奇数格，使平台以出生点为中心。`voidWorldDimensions` 选择清空哪些世界，默认只有主世界，`voidWorldDimensionsAreBlacklist` 则把该列表变成要保持原样的那些。下界和末地的清空方式与主世界相同，无论它们是此版本自己构建的，还是被某个模组替换后的版本。只有主世界会得到平台，所以通往被清空的下界或末地的通道，需要资源包自己提供。被清空的末地也没有末影龙、末影水晶和基岩喷泉，因为构建它们的战斗根本没有开始。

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

| 设置          | 类型   | 默认值 | 作用                                                                                                                                            |
| ------------- | ------ | ------ | ----------------------------------------------------------------------------------------------------------------------------------------------- |
| `dragonFight` | 布尔值 | `true` | `true`：整件事会发生：末影龙、它的血条、末影水晶、它所站立的喷泉，以及玩家用末地水晶发起的重生。属于 `structures` 分组。`false`：以上都不会发生 |

`dragonFight` 属于 `structures` 分组，决定整件事是否发生：末影龙、它的血条、末影水晶、它所站立的喷泉，以及玩家用末地水晶发起的重生。被清空的末地除非资源包要求，否则不含这些，而普通的末地除非资源包另有规定，否则就有这些，所以无论哪种情况，`dragonFight` 都值得设置。

### 地形

*各分组的作用*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "worldType": "biomesop",
    "worldTypeExceptions": ["flat", "debug_all_block_states"],
    "worldSeed": "Hollow Ridge",
    "generatorOptions": "3;minecraft:bedrock,59*minecraft:stone,3*minecraft:dirt,minecraft:grass;1",
    "terrainWorldTypes": ["default", "customized"],
    "terrainWorldTypesAreBlacklist": false
  }
}
```

| 设置                            | 类型         | 默认值                           | 作用                                                                                                                                                                                                                                                                                                           |
| ------------------------------- | ------------ | -------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `worldType`                     | 字符串       | 空                               | 每个新世界所采用的世界类型，无论在创建它的界面上选了什么：`default`、`largebiomes`、`amplified`、`customized`，或模组添加的某个类型。专用服务器会在世界加载之前把它作为 `level-type` 写入 `server.properties`，除非 `level-type` 已经指定了某个 `worldTypeExceptions` 中的类型。留空则把选择权交给创建世界的人 |
| `worldTypeExceptions`           | 世界类型列表 | `flat`、`debug_all_block_states` | `worldType` 放行的那些选项                                                                                                                                                                                                                                                                                     |
| `worldSeed`                     | 字符串       | 空                               | 每个新世界所采用的种子，按键入时的写法书写：数字原样使用，其他内容则按游戏的方式转换成数字。专用服务器会在世界加载之前把它作为 `level-seed` 写入 `server.properties`                                                                                                                                           |
| `terrainWorldTypes`             | 世界类型列表 | 无                               | 地形设置究竟应用于哪些世界类型。留空表示所有类型                                                                                                                                                                                                                                                               |
| `terrainWorldTypesAreBlacklist` | 布尔值       | `false`                          | `true`：所列的世界类型是被保持原样的那些。`false`：只对所列的世界类型生效                                                                                                                                                                                                                                      |

`worldType` 决定新世界属于哪种世界，无论在创建它的界面上选了什么，`default`、`largebiomes`、`amplified`、`customized`，或模组添加的某个类型，例如 `biomesop` 或 `realistic`。围绕某一种世界类型构建的资源包在此指定它，每个新世界就都以这种方式创建。留空（默认）则把选择权交给创建世界的人。已存在的世界保持它被创建时的类型，而没有任何东西提供的名称会被记入日志并忽略。`worldTypeExceptions` 指定被放行的选项，起初是超平坦和调试世界，因为想要统一世界类型的资源包很少打算夺走正在测试的人手中的超平坦，并且创建世界的人在进入世界后会在聊天中被告知一次：该资源包选择了其类型。这条消息由配置文件通过 `tellWorldType` 决定，而不是由资源包决定，所以游玩的人可以为自己关闭它，任何资源包都无法把它重新打开。更改类型时，创建世界时所用的设置会被丢弃，因为它们是为之前选择的类型写的。

`worldSeed` 决定每个新世界所采用的种子，无论在创建它的界面上键入了什么。它按键入时的写法书写：数字原样使用，其他内容则按游戏把一个词转换成数字的方式转换，所以 `Hollow Ridge` 和 `-4172144997902289642` 都可以，且总是得到同一个世界。留空（默认）则把选择权交给创建世界的人。已存在的世界保持它被创建时的种子，所以这只决定新世界得到什么。围绕某一张地图构建的资源包在此指定它的种子，用该资源包创建的每个世界就都是那张地图。

`generatorOptions` 塑造主世界本身，包括海平面、熔岩海洋和每一种地形噪声，格式与自定义世界类型所写的相同。它在世界创建时应用，此后不再应用，所以已存在的世界保持原样。已经带有自身选项的世界保留这些选项，日志会指出所使用的字符串。专用服务器会在世界加载之前把它们作为 `generator-settings` 写入 `server.properties`。

自带设置而从不查看世界设置的世界类型，例如 Quark 的 realistic，会得到合并进它自己设置中的资源包设置，所以除非资源包要求别的，它原本被构建出的形态得以保留。

`terrainWorldTypes` 指定设置究竟应用于哪些世界类型，`default`、`customized`、`biomesop`、`realistic` 等等，`terrainWorldTypesAreBlacklist` 则把它变成要保持原样的列表。留空（默认）表示所有世界类型。塑造普通世界、却想让某个模组的世界类型保持该模组原样的资源包，在此指定它即可：不合并任何内容，不交出任何东西，该模组自己的自定义界面也保持开启。名称与世界创建时所用的世界类型进行匹配，所以指定一个此处没有提供的名称，只是永远不会匹配，不会产生任何代价。

下面关于 Biomes O' Plenty 的一切，只有在安装了该模组时才会发生，因为这项工作由仅在其存在时才加载的兼容代码完成。没有它就没有 `biomesop` 世界类型可选，指定了它的资源包会得到世界实际创建时所用的世界类型。

在 Biomes O' Plenty 世界上，同样的设置会被转换成该模组所读取的措辞，所以资源包不需要另备一份。`biomeSize` 变成它的五种大小之一，噪声和缩放设置原样传递，凡是它从不读取的内容都会被省略，并在日志中留一行说明。该模组读取的内容远少于自定义世界类型，并且完全不从它的设置中读取海平面、洞穴、湖泊或结构开关，所以这些会被直接交给它，资源包设置它们的方式与任何其他世界相同。

有两件事它自行决定。河流出自它自己的图层，没有设置，所以 `riverSize` 在那里毫无意义。而海洋、山脉和区域究竟位于何处，也出自它的图层，只能通过 `landScheme`、`tempScheme`、`rainScheme` 和 `biomeSize` 影响，所以资源包是以该模组的方式而不是自定义世界类型的方式塑造那个世界。单一生物群系的世界仍然可以由资源包制作：屏蔽所有生物群系，并把你想要的那个设为模板的 `default`，这在它的世界类型上与在任何其他世界类型上的效果相同。

资源包所做的其他一切，包括屏蔽生物群系和矿石、替换方块、平整基岩、结构放置、它自己的世界生成，从来都不经过那个字符串，在任何世界类型上的效果都相同。

#### generatorOptions 的键

*每个键及其默认值*

主世界的 `generatorOptions` 是一个写成字符串的 JSON 对象，其中的引号需要转义。它没有写出的键保持此处列出的默认值。它适用于维度的 `overworld` 地形类型和 `customized` 世界类型；超平坦预设保留自己的格式，本表不涉及。

```json
{
  "settings": {
    "worldType": "customized",
    "generatorOptions": "{\"seaLevel\":40,\"oceanFluid\":\"mypack:molten_ruby\"}"
  }
}
```

同样的键写成普通 JSON，每个键都带默认值：

```json
{
  "coordinateScale": 684.412,
  "heightScale": 684.412,
  "upperLimitScale": 512.0,
  "lowerLimitScale": 512.0,
  "depthNoiseScaleX": 200.0,
  "depthNoiseScaleZ": 200.0,
  "depthNoiseScaleExponent": 0.5,
  "mainNoiseScaleX": 80.0,
  "mainNoiseScaleY": 160.0,
  "mainNoiseScaleZ": 80.0,
  "baseSize": 8.5,
  "stretchY": 12.0,
  "seaLevel": 63,
  "useLavaOceans": false,
  "oceanFluid": "",
  "useWaterLakes": true,
  "waterLakeChance": 4,
  "useLavaLakes": true,
  "lavaLakeChance": 80,
  "useCaves": true,
  "useRavines": true,
  "useDungeons": true,
  "dungeonChance": 8,
  "useStrongholds": true,
  "useVillages": true,
  "useMineShafts": true,
  "useTemples": true,
  "useMonuments": true,
  "useMansions": true,
  "biomeDepthWeight": 1.0,
  "biomeDepthOffset": 0.0,
  "biomeScaleWeight": 1.0,
  "biomeScaleOffset": 0.0,
  "fixedBiome": -1,
  "biomeSize": 4,
  "riverSize": 4,
  "dirtSize": 33,
  "dirtCount": 10,
  "dirtMinHeight": 0,
  "dirtMaxHeight": 256,
  "gravelSize": 33,
  "gravelCount": 8,
  "gravelMinHeight": 0,
  "gravelMaxHeight": 256,
  "graniteSize": 33,
  "graniteCount": 10,
  "graniteMinHeight": 0,
  "graniteMaxHeight": 80,
  "dioriteSize": 33,
  "dioriteCount": 10,
  "dioriteMinHeight": 0,
  "dioriteMaxHeight": 80,
  "andesiteSize": 33,
  "andesiteCount": 10,
  "andesiteMinHeight": 0,
  "andesiteMaxHeight": 80,
  "coalSize": 17,
  "coalCount": 20,
  "coalMinHeight": 0,
  "coalMaxHeight": 128,
  "ironSize": 9,
  "ironCount": 20,
  "ironMinHeight": 0,
  "ironMaxHeight": 64,
  "goldSize": 9,
  "goldCount": 2,
  "goldMinHeight": 0,
  "goldMaxHeight": 32,
  "redstoneSize": 8,
  "redstoneCount": 8,
  "redstoneMinHeight": 0,
  "redstoneMaxHeight": 16,
  "diamondSize": 8,
  "diamondCount": 1,
  "diamondMinHeight": 0,
  "diamondMaxHeight": 16,
  "lapisSize": 7,
  "lapisCount": 1,
  "lapisCenterHeight": 16,
  "lapisSpread": 16
}
```

| 键                        | 类型   | 默认值    | 作用                                                                                                                                                                                                                                                                       |
| ------------------------- | ------ | --------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `coordinateScale`         | 浮点数 | `684.412` | 主地形噪声的水平缩放                                                                                                                                                                                                                                                       |
| `heightScale`             | 浮点数 | `684.412` | 主地形噪声的垂直缩放                                                                                                                                                                                                                                                       |
| `upperLimitScale`         | 浮点数 | `512.0`   | 从上方限制地形的噪声缩放                                                                                                                                                                                                                                                   |
| `lowerLimitScale`         | 浮点数 | `512.0`   | 从下方限制地形的噪声缩放                                                                                                                                                                                                                                                   |
| `depthNoiseScaleX`        | 浮点数 | `200.0`   | 深度噪声沿 x 轴的缩放                                                                                                                                                                                                                                                      |
| `depthNoiseScaleZ`        | 浮点数 | `200.0`   | 深度噪声沿 z 轴的缩放                                                                                                                                                                                                                                                      |
| `depthNoiseScaleExponent` | 浮点数 | `0.5`     | 没有效果：游戏的深度噪声会忽略它，所以改动它不会有任何变化。保留它，是为了让带有它的自定义世界字符串按原样被读取                                                                                                                                                           |
| `mainNoiseScaleX`         | 浮点数 | `80.0`    | 主噪声沿 x 轴被拉伸的程度                                                                                                                                                                                                                                                  |
| `mainNoiseScaleY`         | 浮点数 | `160.0`   | 主噪声沿 y 轴被拉伸的程度                                                                                                                                                                                                                                                  |
| `mainNoiseScaleZ`         | 浮点数 | `80.0`    | 主噪声沿 z 轴被拉伸的程度                                                                                                                                                                                                                                                  |
| `baseSize`                | 浮点数 | `8.5`     | 地形的基础高度                                                                                                                                                                                                                                                             |
| `stretchY`                | 浮点数 | `12.0`    | 地形在垂直方向被拉伸的程度                                                                                                                                                                                                                                                 |
| `seaLevel`                | 整数   | `63`      | 海洋填充到的 Y 高度                                                                                                                                                                                                                                                        |
| `useLavaOceans`           | 布尔值 | `false`   | `true`：用熔岩代替水填充海洋。`false`：海洋用水填充                                                                                                                                                                                                                        |
| `oceanFluid`              | 字符串 | 空        | 构成海洋、河流和海平面以下填充物的流体，可以是任意流体 ID，例如 `minecraft:lava`，或整合包中的流体，如 `mypack:molten_ruby`；它必须有流体方块。留空则用水，`useLavaOceans` 为 true 时用熔岩；此键优先于 `useLavaOceans`。未加载的流体会记入日志，改由 `useLavaOceans` 决定 |
| `useWaterLakes`           | 布尔值 | `true`    | `true`：生成水湖。`false`：不生成                                                                                                                                                                                                                                          |
| `waterLakeChance`         | 整数   | `4`       | 水湖的几率，为几分之一；数值越大越稀有                                                                                                                                                                                                                                     |
| `useLavaLakes`            | 布尔值 | `true`    | `true`：生成熔岩湖。`false`：不生成                                                                                                                                                                                                                                        |
| `lavaLakeChance`          | 整数   | `80`      | 熔岩湖的几率，为几分之一；数值越大越稀有                                                                                                                                                                                                                                   |
| `useCaves`                | 布尔值 | `true`    | `true`：生成洞穴。`false`：不生成                                                                                                                                                                                                                                          |
| `useRavines`              | 布尔值 | `true`    | `true`：生成峡谷。`false`：不生成                                                                                                                                                                                                                                          |
| `useDungeons`             | 布尔值 | `true`    | `true`：生成地牢。`false`：不生成                                                                                                                                                                                                                                          |
| `dungeonChance`           | 整数   | `8`       | 每个区块的地牢尝试次数                                                                                                                                                                                                                                                     |
| `useStrongholds`          | 布尔值 | `true`    | `true`：生成要塞。`false`：不生成                                                                                                                                                                                                                                          |
| `useVillages`             | 布尔值 | `true`    | `true`：生成村庄。`false`：不生成                                                                                                                                                                                                                                          |
| `useMineShafts`           | 布尔值 | `true`    | `true`：生成废弃矿井。`false`：不生成                                                                                                                                                                                                                                      |
| `useTemples`              | 布尔值 | `true`    | `true`：生成神殿、雪屋和女巫小屋。`false`：不生成                                                                                                                                                                                                                          |
| `useMonuments`            | 布尔值 | `true`    | `true`：生成海底神殿。`false`：不生成                                                                                                                                                                                                                                      |
| `useMansions`             | 布尔值 | `true`    | `true`：生成林地府邸。`false`：不生成                                                                                                                                                                                                                                      |
| `biomeDepthWeight`        | 浮点数 | `1.0`     | 每个生物群系自身基础高度的权重                                                                                                                                                                                                                                             |
| `biomeDepthOffset`        | 浮点数 | `0.0`     | 加到每个生物群系基础高度上的偏移                                                                                                                                                                                                                                           |
| `biomeScaleWeight`        | 浮点数 | `1.0`     | 每个生物群系自身高度起伏的权重                                                                                                                                                                                                                                             |
| `biomeScaleOffset`        | 浮点数 | `0.0`     | 加到每个生物群系高度起伏上的偏移                                                                                                                                                                                                                                           |
| `fixedBiome`              | 整数   | `-1`      | 每一列所用的生物群系数字 ID；-1 表示不指定                                                                                                                                                                                                                                 |
| `biomeSize`               | 整数   | `4`       | 生物群系大小，以缩放步数计，通常为 4，大型生物群系为 6                                                                                                                                                                                                                     |
| `riverSize`               | 整数   | `4`       | 河流大小，以缩放步数计                                                                                                                                                                                                                                                     |
| `dirtSize`                | 整数   | `33`      | 泥土：矿脉大小（方块数）                                                                                                                                                                                                                                                   |
| `dirtCount`               | 整数   | `10`      | 泥土：每个区块的矿脉数                                                                                                                                                                                                                                                     |
| `dirtMinHeight`           | 整数   | `0`       | 泥土：最低 Y 高度                                                                                                                                                                                                                                                          |
| `dirtMaxHeight`           | 整数   | `256`     | 泥土：最高 Y 高度                                                                                                                                                                                                                                                          |
| `gravelSize`              | 整数   | `33`      | 沙砾：矿脉大小（方块数）                                                                                                                                                                                                                                                   |
| `gravelCount`             | 整数   | `8`       | 沙砾：每个区块的矿脉数                                                                                                                                                                                                                                                     |
| `gravelMinHeight`         | 整数   | `0`       | 沙砾：最低 Y 高度                                                                                                                                                                                                                                                          |
| `gravelMaxHeight`         | 整数   | `256`     | 沙砾：最高 Y 高度                                                                                                                                                                                                                                                          |
| `graniteSize`             | 整数   | `33`      | 花岗岩：矿脉大小（方块数）                                                                                                                                                                                                                                                 |
| `graniteCount`            | 整数   | `10`      | 花岗岩：每个区块的矿脉数                                                                                                                                                                                                                                                   |
| `graniteMinHeight`        | 整数   | `0`       | 花岗岩：最低 Y 高度                                                                                                                                                                                                                                                        |
| `graniteMaxHeight`        | 整数   | `80`      | 花岗岩：最高 Y 高度                                                                                                                                                                                                                                                        |
| `dioriteSize`             | 整数   | `33`      | 闪长岩：矿脉大小（方块数）                                                                                                                                                                                                                                                 |
| `dioriteCount`            | 整数   | `10`      | 闪长岩：每个区块的矿脉数                                                                                                                                                                                                                                                   |
| `dioriteMinHeight`        | 整数   | `0`       | 闪长岩：最低 Y 高度                                                                                                                                                                                                                                                        |
| `dioriteMaxHeight`        | 整数   | `80`      | 闪长岩：最高 Y 高度                                                                                                                                                                                                                                                        |
| `andesiteSize`            | 整数   | `33`      | 安山岩：矿脉大小（方块数）                                                                                                                                                                                                                                                 |
| `andesiteCount`           | 整数   | `10`      | 安山岩：每个区块的矿脉数                                                                                                                                                                                                                                                   |
| `andesiteMinHeight`       | 整数   | `0`       | 安山岩：最低 Y 高度                                                                                                                                                                                                                                                        |
| `andesiteMaxHeight`       | 整数   | `80`      | 安山岩：最高 Y 高度                                                                                                                                                                                                                                                        |
| `coalSize`                | 整数   | `17`      | 煤炭：矿脉大小（方块数）                                                                                                                                                                                                                                                   |
| `coalCount`               | 整数   | `20`      | 煤炭：每个区块的矿脉数                                                                                                                                                                                                                                                     |
| `coalMinHeight`           | 整数   | `0`       | 煤炭：最低 Y 高度                                                                                                                                                                                                                                                          |
| `coalMaxHeight`           | 整数   | `128`     | 煤炭：最高 Y 高度                                                                                                                                                                                                                                                          |
| `ironSize`                | 整数   | `9`       | 铁：矿脉大小（方块数）                                                                                                                                                                                                                                                     |
| `ironCount`               | 整数   | `20`      | 铁：每个区块的矿脉数                                                                                                                                                                                                                                                       |
| `ironMinHeight`           | 整数   | `0`       | 铁：最低 Y 高度                                                                                                                                                                                                                                                            |
| `ironMaxHeight`           | 整数   | `64`      | 铁：最高 Y 高度                                                                                                                                                                                                                                                            |
| `goldSize`                | 整数   | `9`       | 金：矿脉大小（方块数）                                                                                                                                                                                                                                                     |
| `goldCount`               | 整数   | `2`       | 金：每个区块的矿脉数                                                                                                                                                                                                                                                       |
| `goldMinHeight`           | 整数   | `0`       | 金：最低 Y 高度                                                                                                                                                                                                                                                            |
| `goldMaxHeight`           | 整数   | `32`      | 金：最高 Y 高度                                                                                                                                                                                                                                                            |
| `redstoneSize`            | 整数   | `8`       | 红石：矿脉大小（方块数）                                                                                                                                                                                                                                                   |
| `redstoneCount`           | 整数   | `8`       | 红石：每个区块的矿脉数                                                                                                                                                                                                                                                     |
| `redstoneMinHeight`       | 整数   | `0`       | 红石：最低 Y 高度                                                                                                                                                                                                                                                          |
| `redstoneMaxHeight`       | 整数   | `16`      | 红石：最高 Y 高度                                                                                                                                                                                                                                                          |
| `diamondSize`             | 整数   | `8`       | 钻石：矿脉大小（方块数）                                                                                                                                                                                                                                                   |
| `diamondCount`            | 整数   | `1`       | 钻石：每个区块的矿脉数                                                                                                                                                                                                                                                     |
| `diamondMinHeight`        | 整数   | `0`       | 钻石：最低 Y 高度                                                                                                                                                                                                                                                          |
| `diamondMaxHeight`        | 整数   | `16`      | 钻石：最高 Y 高度                                                                                                                                                                                                                                                          |
| `lapisSize`               | 整数   | `7`       | 青金石：矿脉大小（方块数）                                                                                                                                                                                                                                                 |
| `lapisCount`              | 整数   | `1`       | 青金石：每个区块的矿脉数                                                                                                                                                                                                                                                   |
| `lapisCenterHeight`       | 整数   | `16`      | 青金石矿脉居中的 Y 高度                                                                                                                                                                                                                                                    |
| `lapisSpread`             | 整数   | `16`      | 青金石矿脉在中心上下的分布范围                                                                                                                                                                                                                                             |

### 服务器

*各分组的作用*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "worldGameMode": "creative",
    "worldDifficulty": ["normal", "-1=hard"],
    "worldLanCommands": false,
    "worldForceGameMode": true,
    "worldPvp": false,
    "worldFlight": true,
    "worldSpawnProtection": 0,
    "worldNether": false,
    "worldCommandBlocks": true,
    "worldIdleTimeout": 30,
    "worldMotd": "Ruby World",
    "worldMaxSize": 10000,
    "worldStructures": true,
    "worldSpawnMonsters": true,
    "worldSpawnAnimals": true,
    "worldSpawnNpcs": false,
    "worldViewDistance": 12,
    "worldBuildHeight": 256
  }
}
```

`control.server` 决定这个分组：资源包可以设置的 `server.properties` 中的行，以及游戏模式、难度和对局域网开放的世界上的命令。在专用服务器上，资源包在此设置的每个值都会在服务器启动时写入 `server.properties`，所以该文件会写明当前生效的内容，服务器已经读取过的那些也会同时被设置。单人世界采用集成服务器所拥有的值，各行说明如下。留空，或数字取 `-1`，则保留服务器自身的值，而当 `control.server` 为 `off` 时，每一行都保持服务器原有的样子。

| 设置                   | 类型                                                           | 默认值 | 作用                                                                                                                                                                                                                                                                                                         |
| ---------------------- | -------------------------------------------------------------- | ------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `worldGameMode`        | `survival`、`hardcore`、`creative`、`adventure` 或 `spectator` | 空     | 每个新世界开始时所处的模式，仅在单人游戏中于创建时应用。专用服务器每次启动时都会把每个世界设为其 `server.properties` 中的模式，所以在那里，资源包的模式会在世界加载之前写入 `server.properties`（`gamemode` 和 `hardcore`）。`hardcore` 是生存模式加上全存档范围的极限模式标志，而 `creative` 同时会启用作弊 |
| `worldLanCommands`     | 布尔值                                                         | `true` | `true`：将单人世界对局域网开放的玩家，可以让所有加入者使用命令。`false`：使“对局域网开放”界面的“允许作弊”按钮变灰并固定为 `false`，无论以何种方式请求（包括 `/publish`），世界都不带命令开放                                                                                                                 |
| `worldDifficulty`      | 列表                                                           | 无     | 把难度锁定为 `peaceful`、`easy`、`normal` 或 `hard`。单独写一个难度适用于每个维度，而 `dimension=difficulty` 行则为那一个维度覆盖它。专用服务器会把主世界的难度作为 `difficulty` 写入 `server.properties`                                                                                                    |
| `worldForceGameMode`   | 布尔值                                                         | 空     | `true`：加入的玩家每次都被放回服务器的游戏模式，即 `force-gamemode` 行。对局域网开放的单人世界也采用它。`false`：加入的玩家不会被放回服务器的游戏模式                                                                                                                                                        |
| `worldPvp`             | 布尔值                                                         | 空     | `true`：玩家之间可以互相伤害，即 `pvp` 一行。单人世界同样采用。`false`：玩家之间不能互相伤害                                                                                                                                                                                                                 |
| `worldFlight`          | 布尔值                                                         | 空     | `true`：在生存模式中飞行的玩家被放过而不是被踢出，即 `allow-flight` 行。单人世界也采用它。`false`：在生存模式中飞行的玩家会被踢出                                                                                                                                                                            |
| `worldSpawnProtection` | 整数，-1 或更大                                                | `-1`   | 出生点周围多少格内只有管理员可以建造，即 `spawn-protection` 行，0 表示没有。只有专用服务器会保护其出生点                                                                                                                                                                                                     |
| `worldNether`          | 布尔值                                                         | 空     | `true`：可以进入下界，即 `allow-nether` 一行。`false`：在单人世界中同样会将其关闭                                                                                                                                                                                                                            |
| `worldCommandBlocks`   | 布尔值                                                         | 空     | `true`：命令方块运行，即 `enable-command-block` 行。单人世界本来就会运行它们，`false` 时命令方块不运行，单人世界也不例外                                                                                                                                                                                     |
| `worldIdleTimeout`     | 整数，-1 或更大                                                | `-1`   | 玩家闲置多少分钟后被踢出，即 `player-idle-timeout` 行，0 表示永不。单人世界也采用它                                                                                                                                                                                                                          |
| `worldMotd`            | 文本                                                           | 空     | 服务器列表中显示在服务器名称下方的那一行，即 `motd` 行。对局域网开放的单人世界会用它取代房主和世界名称显示                                                                                                                                                                                                   |
| `worldMaxSize`         | 整数，-1 到 29999984                                           | `-1`   | 世界边界最远可以延伸到距中心多少格，即 `max-world-size` 行。单人世界也采用它                                                                                                                                                                                                                                 |
| `worldStructures`      | 布尔值                                                         | 空     | `true`：新世界生成结构，即 `generate-structures` 一行，也是世界选择界面上的“生成结构”选项。仅在创建世界时应用于该世界。`false`：新世界不生成结构                                                                                                                                                             |
| `worldSpawnMonsters`   | 布尔值                                                         | 空     | `true`：敌对生物生成，即 `spawn-monsters` 一行。`false`：在单人世界中同样会阻止其生成                                                                                                                                                                                                                        |
| `worldSpawnAnimals`    | 布尔值                                                         | 空     | `true`：动物生成，即 `spawn-animals` 一行。`false`：在单人世界中同样会阻止其生成                                                                                                                                                                                                                             |
| `worldSpawnNpcs`       | 布尔值                                                         | 空     | `true`：村民生成，即 `spawn-npcs` 一行。`false`：在单人世界中同样会阻止其生成                                                                                                                                                                                                                                |
| `worldViewDistance`    | 整数，-1 到 32                                                 | `-1`   | 专用服务器向每位玩家发送多少个区块远的世界，即 `view-distance` 行。单人世界则遵循渲染距离                                                                                                                                                                                                                    |
| `worldBuildHeight`     | 整数，-1 到 256                                                | `-1`   | 方块可以放置的最高 y，即 `max-build-height` 行，取整为 64 到 256 之间 16 的倍数。单人世界也采用它                                                                                                                                                                                                            |

**`worldGameMode`**（`server` 分组）：`survival`、`hardcore`、`creative`、`adventure` 或 `spectator`。仅在创建世界时应用；已存在的世界不受影响，之后更改模式也不会被干预。`hardcore` 是生存模式加上原版的全存档极限模式标志；`creative` 同时会启用作弊，就像创建界面的复选框那样。创建界面打开时已预选该模式（以及资源包的种子）；玩家可以在那里更改，但资源包会在创建时把它设回去。`adventure` 和 `spectator` 在该界面上不提供，而是在世界创建时直接应用。

**`worldLanCommands`**（`server` 分组）：`true`（默认）让“对局域网开放”界面保持原版的样子。`false` 会让它的“允许作弊”按钮变灰并保持关闭，所以对局域网开放世界的玩家无法把命令交给所有加入的人。无论是谁请求，包括 `/publish`，世界在服务端也都不带命令地开放。它只管辖对局域网开放；专用服务器不受影响。

**`worldDifficulty`**（`server` 分组）：`peaceful`、`easy`、`normal` 或 `hard`。单独写一个值适用于每个维度；`dimension=difficulty` 行（`-1=hard`）按维度覆盖。该锁定对暂停菜单同样有效。留空（默认）则把难度留给玩家。

### 日志记录

*各分组的作用*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "logBlockedOres": true,
    "logBlockedBiomes": true,
    "logBlockedGenerators": true,
    "logBlockedRecipes": true,
    "logBlockReplacements": true
  }
}
```

| 设置                   | 类型   | 默认值 | 作用                                                                                          |
| ---------------------- | ------ | ------ | --------------------------------------------------------------------------------------------- |
| `logBlockedOres`       | 布尔值 | `true` | `true`：每个模组和矿石类型第一次被拒之门外时记入日志。`false`：不记录任何内容                 |
| `logBlockedBiomes`     | 布尔值 | `true` | `true`：按模组统计并记录哪些生物群系被阻止。`false`：不记录此类统计                           |
| `logBlockedGenerators` | 布尔值 | `true` | `true`：记录每个模组和每个生成器第一次被屏蔽的情况。`false`：不记录                           |
| `logBlockedRecipes`    | 布尔值 | `true` | `true`：按模组记录被屏蔽数量的日志。`false`：不记录任何内容                                   |
| `logBlockReplacements` | 布尔值 | `true` | `true`：每次替换第一次发生时记入日志，世界追赶完成时再记一个总数。`false`：不为它记录任何内容 |

`logBlockedOres`、`logBlockedBiomes`、`logBlockedRecipes` 和 `logBlockReplacements` 各自记录某样东西第一次被拒绝的情况，这样你就能看到屏蔽规则究竟拦下了什么，而不必从缺少了什么去猜。当某条规则似乎毫无作用或作用过头时，它们是最先该开启的东西。

资源包记录错误时，管理员会在聊天中收到通知。模组配置还可以让他们同时收到警告通知：

| 选项              | 类别    | 默认值  | 作用                                                                                                                  |
| ----------------- | ------- | ------- | --------------------------------------------------------------------------------------------------------------------- |
| `tellOpsWarnings` | `packs` | `false` | `true`：管理员还会收到一次通知，告知哪些资源包记录了警告，通知时机为其加入服务器时或警告被记录时。`false`：仅通知错误 |

### 配方

*各分组的作用*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "blockRecipes": true,
    "recipeWhitelist": ["minecraft", "mypack"],
    "blockedRecipeMods": ["tconstruct"],
    "blockFurnaceRecipes": true,
    "furnaceWhitelist": ["minecraft", "mypack"],
    "blockedFurnaceMods": ["tconstruct"],
    "recipeMatch": "recipe"
  }
}
```

| 设置                  | 类型                         | 默认值      | 作用                                                                                                                                                                                                                                                        |
| --------------------- | ---------------------------- | ----------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `blockRecipes`        | 布尔值                       | `false`     | `true`：移除除 `recipeWhitelist` 中模组之外的所有合成配方。白名单默认只有 `minecraft`，所以原版配方保留，其他所有模组的配方都会被移除；请列出你自己资源包的命名空间以保留其配方。CraftTweaker 和 GroovyScript 添加的配方始终保留。`false`：合成配方保持不变 |
| `recipeWhitelist`     | 模组 id 列表                 | `minecraft` | 合成配方得以保留的模组                                                                                                                                                                                                                                      |
| `blockedRecipeMods`   | 模组 id 列表                 | 无          | 其合成配方被彻底移除的模组，无论白名单如何规定                                                                                                                                                                                                              |
| `blockFurnaceRecipes` | 布尔值                       | `false`     | `true`：对熔炉配方同样处理，模组按产出的物品读取。`false`：不移除任何熔炉配方                                                                                                                                                                               |
| `furnaceWhitelist`    | 模组 id 列表                 | `minecraft` | 熔炉配方得以保留的模组                                                                                                                                                                                                                                      |
| `blockedFurnaceMods`  | 模组 id 列表                 | 无          | 其熔炉配方被彻底移除的模组                                                                                                                                                                                                                                  |
| `recipeMatch`         | `recipe`、`output` 或 `both` | `recipe`    | 屏蔽合成配方时从哪里读取模组 id：配方自身的名称、它所产出的物品，或二者皆可，二者皆可时任一匹配就屏蔽，任一在白名单中就放过                                                                                                                                 |

`blockRecipes` 和 `blockFurnaceRecipes` 移除除各自白名单中的模组之外的一切。两个白名单默认都只有 `minecraft`，所以原版配方保留，其他所有模组的配方都会被移除；请列出你自己资源包的命名空间以保留其配方。CraftTweaker 和 GroovyScript 添加的配方始终保留，无论白名单如何规定。白名单是 `recipeWhitelist` 和 `furnaceWhitelist`；`blockedRecipeMods` 和 `blockedFurnaceMods` 则反其道而行，无论白名单如何规定，都移除所指定模组的配方。`recipeMatch` 决定屏蔽合成配方时从哪里读取模组 id：默认的 `recipe` 使用配方自身的名称，`output` 使用它所产出的物品，`both` 则在任一匹配时屏蔽，在任一位于白名单中时放过。

#### 重新加载配方

*各分组的作用*

配方通常在启动时读取一次。模组配置中有一项设置，可让 `/rdplserver reload` 再次读取它们：

| 选项      | 类别     | 默认值  | 作用                                                                                                                                       |
| --------- | -------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------ |
| `recipes` | `reload` | `false` | `true`：`/rdplserver reload` 还会重新运行合成配方、熔炉和矿物词典的更改。其他模组或脚本添加的配方不受影响。`false`：以上任何更改都需要重启 |

整体替换某个配方的文件仍需重启，日志会注明该文件。玩家需要重新登录，才能在配方书和 JEI 中看到更改后的配方。

还有少数内容同样需要重启：带有 `kind` 的实体类型，以及带有 `container` 的方块或物品定义。日志会注明每一项被添加、更改或移除的内容。生成器会在资源包扫描完成后立即重新运行；安装了该模组的服务器玩家会自行刷新他们自己这一侧。开启 `vanillaClients` 时，玩家则不会自行刷新。

---

[目录](../../HOWTO.md#简体中文) · [← 上一页](09-control-1.md) · [下一页 →](10-other-mods.md)
