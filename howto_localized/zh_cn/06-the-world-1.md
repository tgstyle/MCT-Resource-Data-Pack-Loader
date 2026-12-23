[目录](../../HOWTO.md#简体中文) · [← 上一页](05-creatures-and-hazards-2.md) · [下一页 →](06-the-world-2.md)

# 世界

## 世界模板

*世界*

`<namespace>/worldtemplates/*.json`

文件路径就是模板的名称，配置选项 `worldTemplate` 可以通过该名称直接选中它。

将一个世界的形态汇集到一个文件中，这样资源包可以一次性提供整个世界。

```json
{
  "name": "Ruby World",
  "default": "void",
  "dimensions": [0],
  "settings": {
    "voidWorld": true,
    "flatBedrock": true,
    "blockBiomes": true
  },
  "structures": {
    "villages": false,
    "mineshafts": false,
    "strongholds": true
  },
  "roles": { "ocean": "mypack:ruby_ocean" }
}
```

```json
{
  "settings": {
    "pregenRuns": {
      "runs": "mypack:ruby_pregen_done",
      "scriptFile": "scripts/after_pregen.js",
      "args": { "announce": true }
    },
    "resetRuns": "mypack:ruby_reset"
  }
}
```

| 键           | 必需 | 值                                               | 默认值   | 作用                                                                                                                                                                                                                                                                                                                                                             |
| ------------ | ---- | ------------------------------------------------ | -------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`       | 否   | 字符串                                           | 文件名   | 显示在日志和报告中                                                                                                                                                                                                                                                                                                                                               |
| `default`    | 否   | 生物群系名称或 `void`                            | `void`   | 填充被屏蔽移除的生物群系                                                                                                                                                                                                                                                                                                                                         |
| `roles`      | 否   | 角色到生物群系的对象                             | 无       | 承担特定角色的生物群系，例如海洋或河流                                                                                                                                                                                                                                                                                                                           |
| `structures` | 否   | [结构名称](11-reference.md#值列表)到布尔值的对象 | 无       | 设为 `true` 或 `false` 的原版结构                                                                                                                                                                                                                                                                                                                                |
| `settings`   | 否   | 对象                                             | 无       | 模板给本模组的设置项，例如 `oreWhitelist` 或 `pregenOnNewWorld`。`pregenRuns` 在预生成完成时运行，`resetRuns` 在重置时运行。两者各接受一个函数 ID，或含 `runs`、`script` 或 `scriptFile`、`args` 和 `include` 的对象，这些键均为可选。先运行函数，再运行脚本，写法见[任意定义中的脚本](09-control-1.md#任意定义中的脚本)；脚本失败会记录到日志，且不产生任何改变 |
| `dimensions` | 否   | ID 或名称的列表                                  | 所有维度 | 适用于哪些维度，按数字维度 id 或资源包维度文件的 `namespace:name` 指定                                                                                                                                                                                                                                                                                           |
| `gameRules`  | 否   | 维度 id 到规则的对象                             | 无       | 按维度 id 给出的游戏规则，与 [游戏规则](#游戏规则) 相同，放在 `gamerules` 文件之下。只有模板的 `dimensions` 列表涵盖的维度才会计入                                                                                                                                                                                                                               |

放在 `settings` 中的设置项只存在于那里：配置中没有对应的键。顶层中不在表中的键，以及 `settings` 中不是设置项的名称，都会记录为警告，对资源包附带的每个模板都适用，而不仅是当前启用的模板，因此拼写错误会立即显现。当 `control` 组为 `global` 或 `off` 时，日志会说明不读取当前启用模板的设置。

当前启用哪个模板由配置选项 `worldTemplate` 决定。保持为 `auto` 时，提供模板的最高优先级资源包胜出，遵循与其他一切相同的顺序。在那里写出模板名称则直接选中它。

## 游戏规则

*世界*

`<namespace>/gamerules/*.json`

文件名由你自己决定，只有文件夹会被读取，多个文件会叠加。

```json
{
  "0": {
    "doWeatherCycle": "false",
    "keepInventory": "true",
    "randomTickSpeed": "3"
  },
  "-1": {
    "doMobSpawning": "true"
  }
}
```

每个键是规则所属世界的 id：`0` 为主世界，`-1` 为下界，`1` 为末地，模组自有的维度则使用各自的 id。值是字符串，与 `/gamerule` 命令中一样，所以写 `"false"` 而不是 `false`。这些规则应用于新世界。维度文件可以在 `gameRules` 块中携带同样的规则，那只会应用于该世界。在游戏中由管理员的 `/gamerule` 或其他模组更改的规则会随世界保存，重启后仍优先于资源包的值；把它改回资源包的值即可丢弃保存的更改。世界模板的 `gameRules` 位于这些文件之下，维度文件的 `gameRules` 位于它们之上。环境的 `rules.gameRules` 在其开启期间覆盖以上所有内容；管理员的 `/gamerule` 更改优先于所有资源包的值，并会在环境切换后保留，即使将其改回资源包的值也是如此，直到资源包不再把该规则覆盖到此维度上为止。

## 生物群系

*世界*

`<namespace>/biomes/*.json`

文件路径就是生物群系的注册名，所以 `mypack/biomes/ruby_forest.json` 注册为 `mypack:ruby_forest`。`name` 只是展示给玩家看的名称。

下面一次性展示了所有键。真实的文件只写需要的那些。

```json
{
  "name": "Ruby Forest",
  "id": 200,
  "types": ["FOREST", "DENSE", "WET"],
  "temperature": 0.7,
  "rainfall": 0.8,
  "rain": true,
  "snow": false,
  "baseHeight": 0.15,
  "heightVariation": 0.25,
  "topBlock": "mypack:ruby_grass",
  "fillerBlock": "minecraft:dirt",
  "stoneBlock": "mypack:ruby_stone",
  "baseBiome": "minecraft:forest",
  "waterColor": "8040A0",
  "grassColor": "6BA33C",
  "foliageColor": "4E8B2A",
  "snowColor": "E8F0FF",
  "decoration": {
    "trees": 10,
    "extratreechance": 10,
    "flowers": 4,
    "grass": 5,
    "deadbush": 0,
    "mushrooms": 1,
    "bigmushrooms": 0,
    "reeds": 10,
    "cacti": 0,
    "sand": 3,
    "gravel": 1,
    "clay": 1,
    "waterlily": 0,
    "falls": 1
  },
  "spawns": [
    { "entity": "minecraft:sheep", "type": "creature", "weight": 12, "min": 2, "max": 4 }
  ],
  "keepDefaultSpawns": false,
  "spawnChance": 0.1,
  "spawnRates": { "surfaceDay": 0.0, "surfaceNight": 0.5, "undergroundDay": 2.0, "undergroundNight": 2.0 },
  "placement": {
    "climate": "warm",
    "weight": 8,
    "villages": true,
    "villageSpawn": true,
    "strongholds": false,
    "playerSpawn": true
  },
  "villageType": "oak",
  "minHeight": 100,
  "maxHeight": 156,
  "replaces": ["minecraft:plains", "minecraft:forest"],
  "skyStone": "minecraft:end_stone",
  "skyIslands": 0.2,
  "skyThickness": 2.0,
  "craters": { "chance": 0.1, "minRadius": 8, "maxRadius": 16, "depth": 6 },
  "requires": ["mypack"]
}
```

### 生物群系

*生物群系*

| 键          | 必需 | 值                            | 默认值   | 作用                                                                                                                                                                               |
| ----------- | ---- | ----------------------------- | -------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`      | 否   | 字符串                        | 文件名   | 显示给玩家的名称                                                                                                                                                                   |
| `id`        | 否   | 整数                          | 自动分配 | 固定的生物群系 id。只有需要它保持稳定时才设置                                                                                                                                      |
| `inherits`  | 否   | 文件名（`ns:path` 或 `path`） | 无       | 从另一个生物群系文件开始，再覆盖不同之处。原版生物群系请改用 `baseBiome`                                                                                                           |
| `types`     | 否   | 字典类型列表                  | 推测得出 | 将该生物群系注册到这些类型之下，例如 `FOREST`、`COLD`、`WET` 或 `NETHER`，以便其他模组能找到它。省略时，Forge 会根据该生物群系的树木数量、高度、温度、降水量和地面方块做出最佳推测 |
| `baseBiome` | 否   | 生物群系名称                  | 无       | 复制其设置的现有生物群系                                                                                                                                                           |
| `requires`  | 否   | 模组 id 或资源包命名空间列表  | 无       | 除非全部存在，否则跳过该文件                                                                                                                                                       |

### 气候

*生物群系*

| 键            | 必需 | 值             | 默认值  | 作用                                      |
| ------------- | ---- | -------------- | ------- | ----------------------------------------- |
| `temperature` | 否   | 浮点数         | `0.5`   | 低于 0.15 会下雪，高于 1.0 则如沙漠般炎热 |
| `rainfall`    | 否   | 浮点数，0 到 1 | `0.5`   | 有多湿润                                  |
| `rain`        | 否   | 布尔值         | `true`  | `true`：会出现天气。`false`：不出现天气   |
| `snow`        | 否   | 布尔值         | `false` | `true`：降水以雪的形式落下。`false`：不会 |

### 地面与颜色

*生物群系*

| 键                | 必需 | 值           | 默认值   | 作用                                     |
| ----------------- | ---- | ------------ | -------- | ---------------------------------------- |
| `baseHeight`      | 否   | 浮点数       | `0.1`    | 地形高度。海平面为 0，平原为 0.125       |
| `heightVariation` | 否   | 浮点数       | `0.2`    | 起伏有多大                               |
| `topBlock`        | 否   | 方块名称     | 草方块   | 表层方块                                 |
| `fillerBlock`     | 否   | 方块名称     | 泥土     | 表层正下方的方块                         |
| `stoneBlock`      | 否   | 方块名称     | 石头     | 地面的主体                               |
| `waterColor`      | 否   | 十六进制颜色 | `FFFFFF` | 水的色调                                 |
| `grassColor`      | 否   | 十六进制颜色 | 取自气候 | 草的色调，取代由温度和降水量得出的颜色   |
| `foliageColor`    | 否   | 十六进制颜色 | 取自气候 | 树叶的色调，方式相同                     |
| `snowColor`       | 否   | 十六进制颜色 | 取自维度 | 地面积雪的色调，优先于维度的 `snowColor` |

### 装饰与生成

*生物群系*

| 键                  | 必需 | 值                                                                                     | 默认值   | 作用                                                                                                                                                                                                                                                                                             |
| ------------------- | ---- | -------------------------------------------------------------------------------------- | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `decoration`        | 否   | 对象                                                                                   | 原版数量 | 每个区块的数量。读取的名称有 `trees`、`flowers`、`grass`、`deadbush`、`mushrooms`、`bigmushrooms`、`reeds`、`cacti`、`sand`、`gravel`、`clay` 和 `waterlily`，另外还有 `falls`（大于零表示会生成湖泊和泉水）以及 `extratreechance`（多生成一棵树的百分比概率）。其他任何名称都会被记入日志并忽略 |
| `spawns`            | 否   | 对象列表                                                                               | 原版列表 | 见下文                                                                                                                                                                                                                                                                                           |
| `keepDefaultSpawns` | 否   | 布尔值                                                                                 | `false`  | `true`：在你的列表之外保留原版的列表。`false`：只使用你的列表                                                                                                                                                                                                                                    |
| `spawnChance`       | 否   | 浮点数，小于 1                                                                         | `0.1`    | 土地初次生成时再放置一群生物的可能性。只要成功，游戏就会一直继续判定，所以 1 永远不会停止，会一直生成直到没有空间。大于或等于 0.99 的值会被拒绝，改用 0.99                                                                                                                                       |
| `spawnRates`        | 否   | 由 `surfaceDay`、`surfaceNight`、`undergroundDay`、`undergroundNight` 到倍率组成的对象 | 无       | 此处敌对生物的生成频率，取代全局设置。见下文                                                                                                                                                                                                                                                     |

生成条目接受 `entity`（必需）、`type`（`creature`，即某个[生物类型](11-reference.md#值列表)）、`weight`（`10`）、`min`（`1`）和 `max`（`min`）。

`spawnRates` 只针对敌对生物，别无其他。它只接受四个键，没有别的：`surfaceDay` 和 `surfaceNight` 用于能看见天空的地方，`undergroundDay` 和 `undergroundNight` 用于看不见天空的地方。每一项都是敌对生物获准出现频率的倍率，`1` 为正常频率，`0` 完全阻止它们，小于 1 会让一部分尝试失效，大于 1 则会放行游戏本来会拒绝的尝试，所以 `2` 就是两倍的数量。省略某个键表示该生物群系不做决定，改用对应时间和地点的全局设置。写在这里的其他任何内容都不是键，会被忽略，所以以生物类型命名的频率完全不起作用。

### 编辑已有的生物群系

*生物群系*

与已注册的生物群系同名的文件，例如 `minecraft/biomes/plains.json` 对应 `minecraft:plains`，不会定义新的生物群系，而是修改已经存在的那个。任何已注册的生物群系都可以编辑，包括其他模组的。文件位于 `minecraft` 或某个已加载模组的命名空间下，但对应的生物群系并未注册时，会被记入日志并忽略。

```json
{
  "spawns": [
    { "entity": "minecraft:ghast", "type": "monster", "weight": 5, "min": 1, "max": 2 }
  ],
  "decoration": { "trees": 0 }
}
```

| 键           | 必需 | 值       | 默认值   | 作用                                                                                                                                                                    |
| ------------ | ---- | -------- | -------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `spawns`     | 否   | 对象列表 | 无       | 添加到生物群系生成列表中的条目。生物群系原有的生成项保留，此处 `keepDefaultSpawns` 不起作用                                                                             |
| `decoration` | 否   | 对象     | 保持原样 | 设置其所列出的每区块数量，名称与新生物群系相同。未列出的数量保持原值。`pumpkins`、`desertwells`、`ice`、`fossils` 和 `rocks` 只用于新生物群系，在此处会被记入日志并忽略 |

其他所有键都只用于新生物群系，在此处会被记入日志并忽略。

### 生成位置

*生物群系*

| 键            | 必需 | 值                                       | 默认值 | 作用                                                             |
| ------------- | ---- | ---------------------------------------- | ------ | ---------------------------------------------------------------- |
| `placement`   | 否   | 对象                                     | 无     | 它在哪里生成。见下文                                             |
| `villageType` | 否   | `oak`、`sandstone`、`acacia` 或 `spruce` | 无     | 建在这里的村庄用什么材料建造。留空则用橡木建造，与没有此键时相同 |

`placement`：

| 键             | 必需 | 值     | 默认值  | 作用                                                  |
| -------------- | ---- | ------ | ------- | ----------------------------------------------------- |
| `climate`      | 否   | 字符串 | 无      | 加入哪个原版气候分组                                  |
| `weight`       | 否   | 整数   | `10`    | 相对于相邻生物群系被选中的频率                        |
| `villages`     | 否   | 布尔值 | `false` | `true`：可以生成村庄。`false`：不生成村庄             |
| `villageSpawn` | 否   | 布尔值 | `true`  | `true`：村民可以在其中生成。`false`：不生成村民       |
| `strongholds`  | 否   | 布尔值 | `false` | `true`：可以生成要塞。`false`：不生成要塞             |
| `playerSpawn`  | 否   | 布尔值 | `false` | `true`：世界出生点可以设在这里。`false`：不能设在这里 |

### 高度带与空岛

*生物群系*

| 键             | 必需 | 值                  | 默认值       | 作用                                                                                                                                                                                                                                            |
| -------------- | ---- | ------------------- | ------------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `minHeight`    | 否   | 整数                | 无           | 该生物群系作为 3D 生物群系接管的最低 y 值。设置任一高度都会把该生物群系变成一个高度带：此范围之外的柱体保留其自身的生物群系，范围之内世界的每个 4×4×4 单元都会报告为这个生物群系。仅限 Rubic 世界，并且在土地生成时应用，所以已有的土地保持原样 |
| `maxHeight`    | 否   | 整数                | 无           | 该高度带的最高 y 值                                                                                                                                                                                                                             |
| `replaces`     | 否   | 生物群系名称列表    | 所有生物群系 | 将高度带限制在自身生物群系在此列出的柱体上，这样高山带可以只覆盖山地而不涉及其他地方                                                                                                                                                            |
| `skyStone`     | 否   | 方块名称            | 世界设置     | 在该生物群系适用的位置，空岛表层之下所用的方块。在高度带上，`topBlock` 和 `fillerBlock` 会用它来铺设岛屿表面，所以高度带是让某一段天空拥有专属空岛的方法                                                                                        |
| `skyIslands`   | 否   | 浮点数，`-1` 到 `1` | 世界设置     | 该生物群系适用的位置的岛屿阈值。越低，聚集的陆地越多                                                                                                                                                                                            |
| `skyThickness` | 否   | 浮点数，`0` 到 `8`  | 世界设置     | 该生物群系适用的位置岛屿的坚实程度                                                                                                                                                                                                              |

### 陨石坑

*生物群系*

```json
{
  "craters": { "chance": 0.1, "minRadius": 8, "maxRadius": 16, "depth": 6 }
}
```

`craters` 对象会在该生物群系所在之处的地面压出圆形的坑，就像月球布满陨石坑一样。没有它，该生物群系就没有陨石坑。陨石坑是地形首次生成时的一部分，依据世界种子放置，已经存在的地形保持原样。陨石坑要么完整，要么不存在，绝不会被区块边界截断：村庄附近是否形成陨石坑，在其任一区块首次生成时就已决定，并保存在存档里，因此之后的每个区块都与之一致，重启后也一样。它们在该生物群系出现的每个维度中都有效，无论是主世界、下界、末地还是平坦世界，也无论是资源包自有的维度还是原版维度，并且不需要其他模组。

陨石坑中心所在的生物群系决定它是否形成以及有多大，所以靠近生物群系边缘的陨石坑会稍微伸进相邻的生物群系。坑从地面向下挖，中心最深，向边缘陡峭地升起，随后地形自身的地表处理会从坑底上方走过。当该处理像主世界那样铺设生物群系的地面时，由该生物群系的 `topBlock` 和 `fillerBlock` 覆盖坑底；下界、末地和平坦维度不铺设地面，所以那里的坑底就是下面的石头或地层。在水下或岩浆中，坑会被该液体填满。陨石坑绝不会挖穿一列中最后一个固体方块。

陨石坑绝不会出现在村庄、其道路、城市街道和铁路连接（包括尚待铺设的）或[结构地图](07-generating-the-world.md#结构地图)周围 12 格以内，这样它们就能立在为其规划的地面上。这适用于原版、Biomes O' Plenty 和 Realistic Terrain Generation 生成器的村庄。

| 键          | 必需 | 值                 | 默认值 | 作用                                                               |
| ----------- | ---- | ------------------ | ------ | ------------------------------------------------------------------ |
| `chance`    | 否   | 浮点数，`0` 到 `1` | `0.1`  | 每个区块包含陨石坑中心的可能性。`0` 会关闭陨石坑                   |
| `minRadius` | 否   | 整数，`2` 到 `64`  | `8`    | 陨石坑的最小半径，单位为方块                                       |
| `maxRadius` | 否   | 整数，`2` 到 `64`  | `16`   | 最大半径，绝不低于 `minRadius`。每个陨石坑在两者之间均匀地选取半径 |
| `depth`     | 否   | 整数，`1` 到 `32`  | `6`    | 坑中心有多少个方块深。越靠近边缘越浅                               |

### 随高度变化的温度

*生物群系*

**随高度变化的温度。** 生物群系随海拔升高而变冷，这正是山顶有雪、某条线以上不再下雨的原因。三个 `terrain` 键可以移动这条曲线，这在 Rubic 世界中很重要，因为那里的地面可能远高于或远低于游戏所假定的高度。默认值就是游戏本身的做法，所以不改动它们的资源包不会产生任何变化。

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "biomeTemperatureCenterY": 64,
    "biomeTemperatureHeightFactor": -0.001667,
    "biomeTemperatureScaleMaxY": 256
  }
}
```

| 键                             | 值     | 默认值      | 作用                                                                                      |
| ------------------------------ | ------ | ----------- | ----------------------------------------------------------------------------------------- |
| `biomeTemperatureCenterY`      | 整数   | `64`        | 曲线的起算高度。在此高度或更低处，生物群系报告其自身未经改动的 `temperature`              |
| `biomeTemperatureHeightFactor` | 浮点数 | `-0.001667` | 在该高度之上每升高一格，温度变化多少，即游戏自身的每 30 格 0.05。负值随海拔变冷，正值变暖 |
| `biomeTemperatureScaleMaxY`    | 整数   | `256`       | 曲线终止的高度，这样比游戏本身更高的世界不会一直冷到顶部                                  |

## 维度

*世界*

`<namespace>/dimensions/*.json`

`suffix` 以文件路径作为该维度的名称，其默认值是 `DIM_<名称>`。维度本身通过其 `id` 来识别，所以其他一切引用的都是那个数字。

下面一次性展示了所有键。真实的文件只写需要的那些。

```json
{
  "id": 12,
  "suffix": "DIM_ruby",
  "keepLoaded": false,
  "requires": ["mypack"],
  "terrain": {
    "type": "overworld",
    "generatorOptions": "",
    "structures": false
  },
  "biomes": {
    "source": "single",
    "biome": "mypack:ruby_forest",
    "biomeList": ["minecraft:plains", "minecraft:forest", "mypack:ruby_forest"]
  },
  "sky": {
    "hasSkyLight": true,
    "surfaceWorld": true,
    "respawn": true,
    "respawnDimension": 0,
    "spawning": true,
    "nether": false,
    "beds": true,
    "waterVaporizes": false,
    "cloudHeight": 160,
    "cloudColor": "5B3E6A",
    "groundLevel": 63,
    "movementFactor": 4.0,
    "fogColor": "20102A",
    "showFog": false,
    "skyColor": "3B1E4A",
    "fixedTime": 18000,
    "sunriseColors": true,
    "ambientLight": 0.1,
    "starBrightness": 0.8,
    "renderSky": true,
    "renderClouds": true,
    "renderWeather": true,
    "sun": { "texture": "mypack:textures/environment/red_sun.png", "size": 18 },
    "moon": { "texture": "mypack:textures/environment/pink_moon_phases.png", "size": 20 },
    "bodies": [
      { "texture": "mypack:textures/environment/twin_moon.png", "size": 12, "angle": 150, "tilt": 20, "body": "ash" },
      { "texture": "mypack:textures/environment/home.png", "size": 6, "angle": 20, "tilt": 40, "followsTime": false }
    ],
    "stars": { "count": 6000, "size": 0.12 },
    "cloudSpeed": 2.0,
    "cloudLayers": [
      { "height": 140, "speed": 1.0, "color": "#FFFFFF" },
      { "height": 220, "speed": -3.0, "color": "#C0A0FF" }
    ],
    "fogDensity": 0.4,
    "fogGroundWeight": 0.6,
    "lightSkyColor": "#FFD8A0",
    "lightBlockColor": "#A0C0FF",
    "skyFactor": 0.7,
    "sunBrightness": 0.5,
    "moonBrightness": 0.3,
    "heat": { "strength": 0.1, "minTemperature": 1.5, "dayOnly": true, "mode": "world", "startDistance": 32 }
  },
  "physics": { "gravity": 0.4, "fallDamage": 0.5, "arrowGravity": 0.3 },
  "darkDamage": { "damage": 2.0, "interval": 100, "brightness": 0.05 },
  "time": { "dayLength": 36000 },
  "weather": {
    "precipitation": true,
    "lightning": true,
    "snow": false,
    "freeze": false,
    "alwaysRain": false,
    "cycle": { "rainTicks": [1000, 4600], "clearTicks": [1000, 3000], "maxStrength": 0.6, "thunderTicks": [3600, 15600], "calmTicks": [12000, 60000], "thunderStrength": 1.0 },
    "rain": { "particle": "droplet", "sound": "minecraft:weather.rain", "volume": 0.2, "interval": 3, "color": "#88AAFF", "colorMode": "solid", "snowColor": "#FFFFFF", "angle": 30, "heading": 90, "splashUpward": false },
    "wind": { "gust": 15, "every": [200, 600], "swing": 30 }
  },
  "ambience": { "music": "mypack:music.ruby", "musicDelay": [1200, 3600], "loopSound": "mypack:ambient.ruby_wind", "ambientSound": "minecraft:ambient.cave", "soundChance": 0.0111, "particle": "reddust", "particleChance": 0.00625, "particleColor": "#FF4060" },
  "gameRules": { "doMobSpawning": "false" }
}
```

### 顶层

*维度*

| 键           | 必需 | 值                            | 默认值       | 作用                                                |
| ------------ | ---- | ----------------------------- | ------------ | --------------------------------------------------- |
| `id`         | 是   | 整数                          |              | 维度 id。不得与其他模组冲突                         |
| `suffix`     | 否   | 字符串                        | `DIM_<名称>` | 存档文件夹                                          |
| `inherits`   | 否   | 文件名（`ns:path` 或 `path`） | 无           | 从另一个维度文件开始，再覆盖不同之处                |
| `keepLoaded` | 否   | 布尔值                        | `false`      | `true`：无人在其中时仍保持加载。`false`：不保持加载 |
| `gameRules`  | 否   | 对象                          | 无           | 仅在此处适用的规则                                  |
| `darkDamage` | 否   | 对象                          | 无           | 伤害站在暗处的玩家。见[黑暗伤害](#黑暗伤害)         |
| `skyEvents`  | 否   | 对象数组                      | 无           | 坠落的星星和陨石。见[天空事件](#天空事件)           |
| `requires`   | 否   | 模组 id 或资源包命名空间列表  | 无           | 除非全部存在，否则跳过该文件                        |

### 已有维度

*维度*

```json
{
  "id": 0,
  "sky": { "moon": { "texture": "mypack:textures/environment/pink_moon_phases.png" } },
  "weather": { "alwaysRain": true }
}
```

如果文件的 `id` 是已经存在的维度，例如主世界的 `0`、下界的 `-1`、末地的 `1`，或另一个模组注册的维度，它就修改那个维度，而不是新增一个。文件写下的每个键都在那里生效，省略的每个键都保持该维度自身的行为，因此它的关卡数据和区块保持原样，现有存档照常加载。

加载了 Galacticraft 时，它及其附属模组在地图上添加的行星和卫星也算作已存在，尽管 Galacticraft 只在世界启动时才注册它们，所以 `-28` 会改变月球。太空站的维度类型只改变该类型的每个太空站，不影响其他站点：`-27` 涵盖主世界的太空站，保持加载的太空站则是 `-26`，需要单独的文件。单个太空站自己的 id 按世界分配，因此无法指定，而太空站类型文件中的 `keepLoaded` 不起任何作用。

`terrain.type` 会更换生成器：此后生成的区块都由它生成，`generatorOptions` 和 `structures` 也随之生效（对 `overworld` 而言，`generatorOptions` 是 [generatorOptions 的键](09-control-2.md#generatoroptions-的键)所组成的 JSON 对象；超平坦预设保留自己的格式）；没有 `terrain.type` 时，这两个键会被忽略，日志中会说明。`biomes` 块会改变此后生成的区块的生物群系。`suffix` 会被忽略，因为存档文件夹仍是该维度自己的。摘要中的 `dimensions.existing` 一行列出以这种方式应用的每个文件。

只设置了 `texture` 的 `sun` 或 `moon` 会替换该维度自身天空中的纹理，月亮保留其月相。将 `bodies`、`stars`、`sun.size`、`moon.size` 或 `moon.phases` 设为 `false` 会用 [RDPL 自己的天空](#天空渲染器)取代整个天空。

### `terrain` 块

*维度*

```json
{
  "id": 14,
  "terrain": {
    "type": "cave",
    "fillBlock": "minecraft:stone",
    "seaLevel": 32,
    "seaFluid": "minecraft:water",
    "waterLakeChance": 10,
    "lavaLakeChance": 10,
    "dungeonAttempts": 8,
    "structures": true
  },
  "biomes": { "source": "single", "biome": "mypack:deep_caves" },
  "sky": {
    "hasSkyLight": false,
    "surfaceWorld": false,
    "renderSky": false,
    "renderClouds": false,
    "renderWeather": false
  },
  "weather": { "precipitation": false }
}
```

| 键                 | 必需 | 值                                                   | 默认值            | 作用                                                                                                        |
| ------------------ | ---- | ---------------------------------------------------- | ----------------- | ----------------------------------------------------------------------------------------------------------- |
| `type`             | 否   | `overworld`、`flat`、`void`、`nether`、`end`、`cave` | `overworld`       | 由哪种生成器构建                                                                                            |
| `generatorOptions` | 否   | 字符串                                               | 无                | 生成器字符串：`overworld` 用[这些键](09-control-2.md#generatoroptions-的键)组成的 JSON，`flat` 用超平坦预设 |
| `structures`       | 否   | 布尔值                                               | `true`            | 原版结构是否生成。`true`：生成。`false`：不生成                                                             |
| `fillBlock`        | 否   | 方块 ID                                              | `minecraft:stone` | 对于 `cave`，即组成世界的岩石。原版矿石只替换石头，换成其他方块就不会生成矿石                               |
| `seaLevel`         | 否   | 整数，0 到 255                                       | `32`              | 对于 `cave`，低于此高度的每一处空隙都是海。`0` 则不留海                                                     |
| `seaFluid`         | 否   | 流体 ID                                              | `minecraft:water` | 对于 `cave`，海所用的流体                                                                                   |
| `waterLakeChance`  | 否   | 整数，0 或更大                                       | `0`               | 对于 `cave`，每个区块中出现水湖的几率：`10` 为十分之一，`1` 为每个区块都有。`0` 则不生成                    |
| `lavaLakeChance`   | 否   | 整数，0 或更大                                       | `0`               | 对于 `cave`，岩浆湖的几率同样计算，为普通的 1/N，与 `generatorOptions` 的 `lavaLakeChance` 不同             |
| `dungeonAttempts`  | 否   | 整数，0 或更大                                       | `0`               | 对于 `cave`，每个区块尝试生成原版地牢的次数。大多数尝试找不到空间，什么也不放；主世界尝试 `8` 次            |

`cave` 会构建一个封闭的世界，高 256 格：基岩封住地面和顶部，两层的厚度各自随机，为一到五格；两者之间全部是 `fillBlock`，并由 RDPL 自己的洞穴与隧道开凿出空间。`generatorOptions` 对它无效。将 `structures` 设为 `true` 后，矿井会穿过岩层。

湖泊和地牢在群系自身的装饰之前生成，世界模板中的 `waterlakes`、`lavalakes` 和 `dungeons` [结构设置](#世界模板) 仍可将其关闭。钟乳石和石笋不需要地形键：使用两个 `spire` [世界生成条目](07-generating-the-world.md#世界生成条目)，其 `dimensions` 指定该洞穴，一个带 `"snap": "ceiling"` 和 `"hanging": true`，另一个带 `"snap": "floor"`，两者都带 `"replace": ["minecraft:air"]`，并以 `attempts` 作为每个区块的数量，如 [滴水石示例](06-the-world-2.md#洞穴区域) 所示。

### `biomes` 块

*维度*

| 键          | 必需             | 值                          | 默认值             | 作用                                                                                                                                            |
| ----------- | ---------------- | --------------------------- | ------------------ | ----------------------------------------------------------------------------------------------------------------------------------------------- |
| `source`    | 否               | `inherit`、`single`、`list` | `inherit`          | `inherit` 使用常规生物群系地图，`single` 在所有地方使用同一个生物群系，`list` 像常规生物群系地图那样，把 `biomeList` 中的生物群系分布到整个维度 |
| `biome`     | 当为 `single` 时 | 生物群系名称                | `minecraft:plains` | 具体是哪个生物群系                                                                                                                              |
| `biomeList` | 当为 `list` 时   | 生物群系名称列表            | 无                 | `list` 唯一使用的生物群系，区域大小和多样性与常规地图相当                                                                                       |

### `sky` 块

*维度*

| 键                 | 必需 | 值                      | 默认值  | 作用                                                                                                                                                                            |
| ------------------ | ---- | ----------------------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `hasSkyLight`      | 否   | 布尔值                  | `true`  | `true`：日光能到达这里。`false`：不能到达                                                                                                                                       |
| `surfaceWorld`     | 否   | 布尔值                  | `true`  | `true`：地图和指南针的行为与主世界相同。`false`：不相同                                                                                                                         |
| `respawn`          | 否   | 布尔值                  | `true`  | `true`：玩家在此重生。`false`：不在此重生                                                                                                                                       |
| `respawnDimension` | 否   | 整数                    | 无      | 玩家改为在哪里重生                                                                                                                                                              |
| `spawning`         | 否   | 布尔值                  | `true`  | `true`：生物会生成。`false`：不会生成                                                                                                                                           |
| `nether`           | 否   | 布尔值                  | `false` | `true`：在传送门和天花板方面按下界处理。`false`：不按下界处理                                                                                                                   |
| `beds`             | 否   | 布尔值                  | `true`  | `true`：床正常可用。`false`：床会爆炸                                                                                                                                           |
| `waterVaporizes`   | 否   | 布尔值                  | `false` | `true`：放置的水会蒸发：水桶和发射器产生的是蒸汽而不是水，破碎或融化的冰不留下任何东西，岩浆的流动方式与下界相同。世界中已有的水以及地形生成的水则保留。`false`：放置的水仍是水 |
| `cloudHeight`      | 否   | 整数                    | `128`   | 云所在的高度                                                                                                                                                                    |
| `cloudColor`       | 否   | 十六进制颜色            | 无      | 云的色调                                                                                                                                                                        |
| `cloudSpeed`       | 否   | 浮点数                  | `1.0`   | 云飘动的速度。`0` 使其静止，负值使其反向                                                                                                                                        |
| `cloudLayers`      | 否   | 对象列表                | 无      | 多个云层。见[雾、光照、云与热浪](#雾光照云与热浪)                                                                                                                               |
| `groundLevel`      | 否   | 整数                    | `63`    | 海平面，用于地平线和出生点搜索                                                                                                                                                  |
| `movementFactor`   | 否   | 浮点数                  | `1.0`   | 与主世界的距离比例。下界使用 8                                                                                                                                                  |
| `fogColor`         | 否   | 十六进制颜色或 `sample` | 无      | 正午的雾色调。夜间会像原版的雾一样变暗。`sample` 会将天空与玩家周围的地面混合                                                                                                   |
| `showFog`          | 否   | 布尔值                  | `false` | `true`：浓雾，如同在下界。`false`：没有浓雾                                                                                                                                     |
| `fogDensity`       | 否   | 浮点数，0 到 1          | `0.0`   | 雾有多浓。`0` 保持原版的距离，`1` 将其收拢到 8 格                                                                                                                               |
| `fogGroundWeight`  | 否   | 浮点数，0 到 1          | `0.5`   | 当 `fogColor: sample` 时，地面相对于天空占多大比重                                                                                                                              |
| `skyColor`         | 否   | 十六进制颜色            | 无      | 正午的天空色调。夜间会变暗，雨天和雷暴时会像原版的天空一样变灰                                                                                                                  |
| `fixedTime`        | 否   | 整数，单位为刻          | 无      | 锁定一天中的时间                                                                                                                                                                |
| `sunriseColors`    | 否   | 布尔值                  | `true`  | `true`：日出和日落带有色调。`false`：不带色调                                                                                                                                   |
| `ambientLight`     | 否   | 浮点数，0 到 1          | `0.0`   | 各处的最低亮度                                                                                                                                                                  |
| `darkness`         | 否   | 对象                    | 无      | 去掉最低亮度，让没有照明的地方变黑。见[真正的黑暗](#真正的黑暗)                                                                                                                 |
| `nightVisionColor` | 否   | 十六进制颜色            | 无      | 玩家拥有夜视效果时，天空和雾取这种颜色，并随效果消退而渐淡。仅在客户端绘制                                                                                                      |
| `nightVisionFog`   | 否   | 布尔值                  | `true`  | `true`：`nightVisionColor` 同时为雾和天空着色。`false`：只有天空会着色，雾则像原版那样在夜视下变亮。仅在客户端绘制                                                              |
| `lightSkyColor`    | 否   | 十六进制颜色            | 无      | 方块和生物上日光的色调                                                                                                                                                          |
| `lightBlockColor`  | 否   | 十六进制颜色            | 无      | 火把光和其他方块光的色调                                                                                                                                                        |
| `skyFactor`        | 否   | 浮点数，0 到 1          | `1.0`   | 日光看起来有多亮。仅在客户端绘制，所以生物生成不会改变                                                                                                                          |
| `starBrightness`   | 否   | 浮点数，0 到 1          | 无      | 星星有多亮                                                                                                                                                                      |
| `sunBrightness`    | 否   | 浮点数，0 到 1          | `1.0`   | 太阳绘制得有多亮                                                                                                                                                                |
| `moonBrightness`   | 否   | 浮点数，0 到 1          | `1.0`   | 月亮绘制得有多亮，配合 `bodies` 时则是每个未设置自身 `brightness` 的天体                                                                                                        |
| `heat`             | 否   | 对象                    | 无      | 视野上的热浪扭曲。见[雾、光照、云与热浪](#雾光照云与热浪)                                                                                                                       |
| `renderSky`        | 否   | 布尔值                  | `true`  | `true`：绘制天空、太阳、月亮和星星。`false`：不绘制天空、太阳、月亮或星星，只留下雾色                                                                                           |
| `renderClouds`     | 否   | 布尔值                  | `true`  | `true`：绘制云。`false`：不绘制云                                                                                                                                               |
| `renderWeather`    | 否   | 布尔值                  | `true`  | `true`：绘制雨和雪。`false`：不绘制雨或雪                                                                                                                                       |
| `sun`              | 否   | 对象                    | 无      | 你自己的太阳。见[天空渲染器](#天空渲染器)                                                                                                                                       |
| `bodies`           | 否   | 对象列表                | 无      | 悬挂在天空中的行星和卫星。见[天空渲染器](#天空渲染器)                                                                                                                           |
| `stars`            | 否   | 对象                    | 无      | 你自己的星空。见[天空渲染器](#天空渲染器)                                                                                                                                       |

### 天空渲染器

*维度*

只要设置了 `sun`、`moon`、`bodies` 或 `stars` 中的任何一个，就会用 RDPL 自己的天空取代原版天空。它绘制与原版相同的天穹、日出光辉和虚空，但太阳、其他天体和星星取自资源包。它只在客户端绘制，专用服务器从不加载它。`renderSky: false` 依然优先，什么都不绘制，而 `renderClouds: false` 则是做出无云天空的办法。

没有 `bodies` 时，保留原版的月亮及其月相。有了 `bodies`，该列表就是太阳之外的一切，所以空列表就是没有月亮的天空。

天体或太阳可以等待研究解锁。为它设置 `gate`，即[闸门](06-the-world-2.md#闸门)的名称，在该闸门为玩家开启之前，它不会出现在玩家的天空中。闸门不需要 `dimension`。环境给出的列表会替换维度的列表，闸门也一并替换。

```json
{
  "sky": {
    "sun": { "color": "#FFB070", "auraColor": "#FF7A30", "tilt": 10, "roll": 20, "spin": 6, "flip": "horizontal" },
    "bodies": [
      { "texture": "mypack:textures/environment/mars.png", "gate": "research_mars" }
    ]
  }
}
```

`roll` 让太阳、月亮或天体绕自己图片的中心旋转，从玩家看去为顺时针；`spin` 让它持续转动，每秒（游戏时间）转动这么多度，并与 `roll` 相加。图片与其运行轨迹的夹角保持不变。`tilt` 让太阳或原版月亮偏离太阳轨迹，正值偏向北方，与天体的 `bodies[].tilt` 相同。天体的环不会随图片转动，AsmodeusCore 自带天空中的太阳也不会转动。设置了 `bodies` 时，`moon` 下的键会被忽略。

`sun.color` 为太阳着色，`sun.auraColor` 则在太阳周围铺上一层柔和的光晕，即太阳雾霭。两者都会像太阳一样随雨和 `sunBrightness` 淡去。它们在[已有维度](#已有维度)的原版天空、AsmodeusCore 的主世界天空和 [Galacticraft 天体](#galacticraft-天体)上都有效，在 RDPL 自己的天空中也一样，并且[时间窗口](#time-块)可以在一天的某一段时间内改变它们。作为星星使用的天体，会获得与太阳相同的光晕和线条。

| 键                     | 必需 | 值                                 | 默认值           | 作用                                                                                                                                                                                                   |
| ---------------------- | ---- | ---------------------------------- | ---------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `sun.texture`          | 否   | 纹理路径                           | 原版太阳         | 太阳的图像                                                                                                                                                                                             |
| `sun.size`             | 否   | 浮点数                             | `30`             | 在距离 100 处太阳宽度的一半。`0` 将其隐藏                                                                                                                                                              |
| `sun.color`            | 否   | 十六进制颜色                       | 白色             | 太阳的色调                                                                                                                                                                                             |
| `sun.gate`             | 否   | 闸门名称                           | 无               | 在该闸门为各玩家开启之前，隐藏其太阳。没有任何闸门使用该名称时会显示太阳，并记录一条错误                                                                                                               |
| `sun.auraColor`        | 否   | 十六进制颜色                       | 无               | 太阳周围光晕的颜色。不设置则没有光晕                                                                                                                                                                   |
| `sun.auraSize`         | 否   | 浮点数                             | `1.5`            | 光晕半径，为 `sun.size` 的倍数。`0` 将其隐藏。没有 `sun.auraColor` 时无效                                                                                                                              |
| `sun.auraHorizon`      | 否   | 浮点数, 度                         | `0`              | 设置后，光晕随太阳高度减弱：在地平线处最强，高出地平线该度数时消失。`0` 让光晕保持不变                                                                                                                 |
| `sun.lineCount`        | 否   | 整数, 0 至 64                      | `0`              | 从太阳向外辐射的细线数量，从太阳各边的中点起均匀分布。设为 `8` 时，每个角和每条边的中点各发出一条。`0` 表示不绘制                                                                                      |
| `sun.lineStart`        | 否   | 浮点数, 0 至 1000                  | `0.25`           | 线的起点位置，以 `sun.size` 的倍数表示，量至正方形的边缘。`0.25` 是原版太阳贴图的可见边缘，`1` 是贴图四边形的完整边缘                                                                                  |
| `sun.lineLength`       | 否   | 浮点数, 0 至 1000                  | `3`              | 每条线从起点向外延伸的距离，以 `sun.size` 的倍数表示。线在末端逐渐淡出直至消失。线会跟随太阳的倾斜和自转，并随降雨淡出，但不会在地平线处淡出，因此太阳刚落到地平线以下时，较长的线仍可能伸到地平线之上 |
| `sun.lineWidth`        | 否   | 浮点数, 0 至 10                    | `0.02`           | 线的完整宽度，以 `sun.size` 的比例表示                                                                                                                                                                 |
| `sun.lineColor`        | 否   | 十六进制颜色                       | `#40C0C0C0`      | 线的颜色。8 位为 ARGB，6 位表示完全不透明。Alpha 决定线起点处的强度                                                                                                                                    |
| `moon.texture`         | 否   | 纹理路径                           | 原版月亮         | 月亮的图像：由八个月相组成的贴图表，横四竖二，与原版的 `moon_phases.png` 相同，除非 `moon.phases` 为 `false`                                                                                           |
| `moon.phases`          | 否   | 布尔值                             | `true`           | `true` 将月亮的图像读取为由八个月相组成的贴图表，横四竖二。`false` 则每晚把整张图像画成一个月亮，并将该维度改用 RDPL 自己的天空                                                                        |
| `moon.size`            | 否   | 浮点数                             | `20`             | 在距离 100 处月亮宽度的一半。`0` 将其隐藏。有 `bodies` 时不起作用                                                                                                                                      |
| `bodies[].texture`     | 是   | 纹理路径                           |                  | 该天体的图像                                                                                                                                                                                           |
| `bodies[].size`        | 否   | 浮点数                             | `20`             | 在距离 100 处其宽度的一半。原版月亮为 `20`                                                                                                                                                             |
| `bodies[].angle`       | 否   | 浮点数，单位为度                   | `180`            | 它在太阳之后沿太阳轨迹落后多远。`180` 是原版月亮所在的位置。将 `followsTime` 设为 `false` 时，从正上方起算，所以 `0` 是天顶，`90` 是地平线                                                             |
| `bodies[].tilt`        | 否   | 浮点数，单位为度                   | `0`              | 它偏离太阳轨迹多远，向北或向南。`angle` 沿轨迹方向，`tilt` 垂直于轨迹                                                                                                                                  |
| `bodies[].body`        | 否   | 名称                               | 无               | 包中的天体，用名称或文件名指定。若它设置了 `ring`，则在这个天体周围绘制同样的光环，分别位于其后方和前方                                                                                                |
| `sun.tilt`             | 否   | 浮点数，单位为度                   | `0`              | 太阳偏离其轨迹多远，向北或向南，与天体的 `bodies[].tilt` 相同                                                                                                                                          |
| `sun.roll`             | 否   | 浮点数，单位为度                   | `0`              | 让太阳图片绕自己的中心顺时针旋转                                                                                                                                                                       |
| `sun.spin`             | 否   | 浮点数，单位为度/秒                | `0`              | 让图片持续转动，与 `roll` 相加。负值则反向转动                                                                                                                                                         |
| `sun.flip`             | 否   | `horizontal`、`vertical` 或 `both` | 无               | 将图片镜像：`horizontal` 为左右翻转，`vertical` 为上下翻转，`both` 为两个方向都翻转。不区分大小写。其他任何值会记录一条警告，并按不镜像绘制                                                            |
| `moon.tilt`            | 否   | 浮点数，单位为度                   | `0`              | 原版月亮偏离其轨迹多远，与 `sun.tilt` 相同。设置 `bodies` 时忽略                                                                                                                                       |
| `moon.roll`            | 否   | 浮点数，单位为度                   | `0`              | 让月亮图片绕自己的中心顺时针旋转。设置 `bodies` 时忽略                                                                                                                                                 |
| `moon.spin`            | 否   | 浮点数，单位为度/秒                | `0`              | 让月亮图片持续转动，与 `sun.spin` 相同。设置 `bodies` 时忽略                                                                                                                                           |
| `moon.flip`            | 否   | `horizontal`、`vertical` 或 `both` | 无               | 像 `sun.flip` 一样镜像月亮的图片。有 `bodies` 时不起作用                                                                                                                                               |
| `bodies[].roll`        | 否   | 浮点数，单位为度                   | `0`              | 让它的图片绕自己的中心顺时针旋转。`body` 指定的环保持不变                                                                                                                                              |
| `bodies[].spin`        | 否   | 浮点数，单位为度/秒                | `0`              | 让图片持续转动，与 `roll` 相加。负值则反向转动                                                                                                                                                         |
| `bodies[].flip`        | 否   | `horizontal`、`vertical` 或 `both` | 无               | 像 `sun.flip` 一样镜像其图片。`body` 提供的光环保持不变                                                                                                                                                |
| `bodies[].followsTime` | 否   | 布尔值                             | `true`           | `true`：它随太阳一同转动。`false`：它静止悬挂在天空中，而不随太阳一同转动                                                                                                                              |
| `bodies[].gate`        | 否   | 闸门名称                           | 无               | 在这扇闸门为该玩家打开之前，对每位玩家隐藏此天体。没有任何闸门使用的名称会显示此天体并记录错误                                                                                                         |
| `bodies[].brightness`  | 否   | 浮点数, 0 至 1                     | `moonBrightness` | 此天体绘制时的亮度，代替 `moonBrightness`，而不是与之相乘。省略时天体使用 `moonBrightness`                                                                                                             |
| `bodies[].auraColor`   | 否   | 十六进制颜色                       | 无               | 天体周围光晕的颜色，与 [`sun.auraColor`](#天空渲染器) 相同。不设置则没有光晕                                                                                                                           |
| `bodies[].auraSize`    | 否   | 浮点数                             | `1.5`            | 光晕半径，为 `bodies[].size` 的倍数，与 `sun.auraSize` 相同。`0` 将其隐藏。没有 `bodies[].auraColor` 时无效                                                                                            |
| `bodies[].auraHorizon` | 否   | 浮点数, 度                         | `0`              | 设置后，光晕随天体高度减弱，与 `sun.auraHorizon` 相同。`0` 让光晕保持不变                                                                                                                              |
| `bodies[].lineCount`   | 否   | 整数, 0 至 64                      | `0`              | 从天体向外辐射的细线数量，与 `sun.lineCount` 相同。`0` 表示不绘制                                                                                                                                      |
| `bodies[].lineStart`   | 否   | 浮点数, 0 至 1000                  | `0.25`           | 线的起点位置，以 `bodies[].size` 的倍数表示，与 `sun.lineStart` 相同                                                                                                                                   |
| `bodies[].lineLength`  | 否   | 浮点数, 0 至 1000                  | `3`              | 每条线从起点向外延伸的距离，以 `bodies[].size` 的倍数表示，与 `sun.lineLength` 相同。线在末端逐渐淡出直至消失                                                                                          |
| `bodies[].lineWidth`   | 否   | 浮点数, 0 至 10                    | `0.02`           | 线的完整宽度，以 `bodies[].size` 的比例表示，与 `sun.lineWidth` 相同                                                                                                                                   |
| `bodies[].lineColor`   | 否   | 十六进制颜色                       | `#40C0C0C0`      | 线的颜色，与 `sun.lineColor` 相同。8 位为 ARGB，6 位表示完全不透明                                                                                                                                     |
| `stars.count`          | 否   | 整数                               | `1500`           | 星星的数量                                                                                                                                                                                             |
| `stars.size`           | 否   | 浮点数                             | `0.15`           | 最小的星星；最大的星星比它再大三分之二                                                                                                                                                                 |

### 雾、光照、云与热浪

*维度*

这些键与较早的键一起位于 `sky` 块中，较早的键仍照常工作。它们全部只在客户端绘制，所以专用服务器会忽略它们，也不会改变任何存档。

```json
{
  "sky": {
    "fogColor": "sample",
    "fogDensity": 0.4,
    "fogGroundWeight": 0.6,
    "lightSkyColor": "#FFD8A0",
    "lightBlockColor": "#A0C0FF",
    "skyFactor": 0.7,
    "cloudSpeed": 2.0,
    "cloudLayers": [
      { "height": 140, "speed": 1.0, "color": "#FFFFFF" },
      { "height": 220, "speed": -3.0, "color": "#C0A0FF" }
    ],
    "sunBrightness": 0.5,
    "moonBrightness": 0.3,
    "heat": { "strength": 0.1, "minTemperature": 1.5, "dayOnly": true, "mode": "world", "startDistance": 32 },
    "fogDimsSky": 0.8
  }
}
```

`fogColor: "sample"` 每秒一次读取玩家周围 33×33 格范围内的顶层方块，根据一天中的时间为它们的地图颜色打光，并与天空颜色混合。雾会逐渐过渡到每次新的采样。`fogDensity` 可以配合采样得到的雾色、设定的雾色或没有雾色使用。在水下、岩浆中以及失明时，保持原版的雾。

`lightSkyColor` 和 `lightBlockColor` 为光照贴图着色，所以每个被照亮的方块和生物都会带上这种色调。`skyFactor` 缩放日光看起来的亮度，而服务器用于生物生成和作物的光照等级保持不变。

没有 `cloudLayers` 时，`cloudSpeed` 改变位于 `cloudHeight` 处那一层原版云的速度。有了 `cloudLayers`，每个条目就是独立的一层，条目省略的内容由 `cloudHeight`、`cloudSpeed` 和 `cloudColor` 补上。`renderClouds: false` 仍然不绘制任何云。

`sunBrightness` 和 `moonBrightness` 在原版雨天淡化效果之上，让太阳和月亮淡出，对原版天空和你自己的天空（来自[天空渲染器](#天空渲染器)）都有效。

`fogDimsSky` 可以让浓雾遮住天空。[你自己的天空](#天空渲染器)中的太阳、月亮、天体和星星，以及[天空盒与极光](#天空盒极光与彩虹)，会按 `fogDimsSky` 乘以当前生效的雾密度而淡出，包括[时间窗口](#time-块)内的部分；天空盒淡出时会呈现雾的颜色。彩虹不随之淡出。

`heat` 在玩家所处生物群系的温度不低于 `minTemperature` 时，在视野上叠加波浪状的热浪扭曲。沙漠为 2.0，平原为 0.8。扭曲会在几秒内淡入淡出，在水下保持关闭。它需要显卡支持着色器，并且在另一个全屏着色器（例如旁观者视角）开启时保持关闭。

`mode` 决定热浪扭曲落在哪里。`screen` 在屏幕下部扭曲一条固定的带状区域，无论玩家看向哪里。`world` 则跟随地形：距离小于 `startDistance` 格的地形保持清晰，热浪扭曲向渲染距离的远端逐渐增强，也就是雾气收拢的地方，天空永远不会出现热浪扭曲，无论玩家是向下、平视还是向上看。

| 键                     | 必需 | 值             | 默认值        | 作用                                                        |
| ---------------------- | ---- | -------------- | ------------- | ----------------------------------------------------------- |
| `cloudLayers[].height` | 否   | 浮点数         | `cloudHeight` | 该层所在的高度                                              |
| `cloudLayers[].speed`  | 否   | 浮点数         | `cloudSpeed`  | 它飘动的速度。`0` 使其静止，负值使其反向                    |
| `cloudLayers[].color`  | 否   | 十六进制颜色   | `cloudColor`  | 它的色调                                                    |
| `heat.strength`        | 否   | 浮点数，0 到 1 | `0.1`         | 热浪扭曲有多强                                              |
| `heat.minTemperature`  | 否   | 浮点数         | `1.5`         | 会产生热浪的最低生物群系温度                                |
| `heat.dayOnly`         | 否   | 布尔值         | `true`        | `true`：闪烁随日光淡去，夜间消失。`false`：闪烁不随日光淡去 |
| `heat.mode`            | 否   | 字符串         | `screen`      | 热浪扭曲落在哪里，`screen` 或 `world`                       |
| `heat.startDistance`   | 否   | 浮点数         | `32`          | 在 `world` 模式下，热浪扭曲从多少格外开始                   |
| `fogDimsSky`           | 否   | 浮点数，0 到 1 | `0`           | 雾淡化天空的程度。`0` 表示不作用                            |

### 真正的黑暗

*维度*

```json
{
  "id": 0,
  "sky": {
    "darkness": {
      "mode": "moon",
      "moonLight": [0.0, 0.025, 0.05, 0.075, 0.1],
      "grayNight": false,
      "gamma": 0.0
    }
  }
}
```

`darkness` 去掉游戏在各处添加的最低亮度，所以没有火把的洞穴或房间一片漆黑，只能看到方块光和天空光。不写这个键，维度看起来和往常一样。它适用于 RDPL 自己的维度，也可以通过[已有维度](#已有维度)的文件用于主世界、下界、末地和其他模组的维度；没有这种文件的维度保持原来的亮度。它只在客户端绘制，所以服务器为生物生成和作物生长计算的亮度等级不变。

`mode` 决定夜间天空光如何处理。`full` 把夜间天空光也降到零。`block` 保留原版的夜间天空光，只去掉方块光的下限。`moon` 按月亮决定夜间天空光：`moonLight` 列出月亮可见 0、25、50、75、100% 时的五个值，从 `0`（全黑）到 `1`（和白天一样亮），因此设为 `0` 时新月之夜完全黑暗。

在下界，`darkness` 也会去掉下界自己更高的亮度下限，除非文件设置了 `ambientLight`，此时由它决定。在末地，让一切都略微可见的均匀微光会保留；把 `endGlow` 设为 `false` 时，它也会被去掉。夜视仍然能照亮黑暗。

在 `block` 和 `moon` 模式下，`grayNight` 把受天空光照的地方画成灰色，而不是原版夜晚的淡蓝色；在 `block` 模式下还会稍微调亮一些。在 `full` 模式下，玩家有夜视效果时也会显示同样的灰色。`gamma` 在玩家处于该维度时把亮度设置锁定为这个值，视频设置中的滑块会显示它且无法拖动。

| 键                   | 必需 | 值                       | 默认值                           | 作用                                                                 |
| -------------------- | ---- | ------------------------ | -------------------------------- | -------------------------------------------------------------------- |
| `darkness.mode`      | 否   | 字符串                   | `full`                           | `full`、`block` 或 `moon`，见上文                                    |
| `darkness.moonLight` | 否   | 5 个浮点数的列表，0 到 1 | `[0.0, 0.075, 0.15, 0.225, 0.3]` | `moon` 模式下，月亮为 0、25、50、75、100% 时的夜间天空光             |
| `darkness.grayNight` | 否   | 布尔值                   | `false`                          | `true`：在 `block` 和 `moon` 模式下让夜间天空光变灰。`false`：不变灰 |
| `darkness.endGlow`   | 否   | 布尔值                   | `true`                           | `true`：保留末地的均匀微光。`false`：去掉它                          |
| `darkness.gamma`     | 否   | 浮点数，0 到 1           | 无                               | 在该维度锁定亮度设置                                                 |

### 雪、流体、星星与闪电

*维度*

这些键同样位于 `sky` 块中，同样只在客户端绘制。

```json
{
  "sky": {
    "snowColor": "#C8E0FF",
    "waterFogColor": "#103040",
    "lavaFogColor": "#802000",
    "starColor": "#FFE0A0",
    "starTwinkle": 0.5,
    "lightningColor": "#A080FF",
    "grassTint": "#A0FF80",
    "foliageTint": "#E0A040",
    "birchTint": "#C0D060",
    "tintMode": "multiply"
  }
}
```

`birchTint` 单独与桦树叶的颜色相乘。未设置时，桦树叶与其他树叶一样使用 `foliageTint`。

`grassTint` 与草、高草、蕨和甘蔗的颜色相乘，`foliageTint` 与树叶和藤蔓的颜色相乘。默认的 `tintMode` 下，生物群系自身的颜色依然会透出来，两个键都可以用在环境的 `sky` 中，季节正是这样改变植物的。手持物品和菜单中的物品保持原色。

`tintMode` 决定 `grassTint`、`foliageTint` 和 `birchTint` 如何与植物自身的颜色结合。默认的 `multiply` 将它们相乘，因此生物群系的颜色仍会透出来。`overlay` 保留生物群系的明暗，但会将其拉向染色；中灰色 `#808080` 基本保持原样。`absolute` 在每个生物群系中都直接使用染色颜色本身，贴图的明暗除外；原版以固定颜色绘制的桦树叶和云杉叶也会采用它，因此 `absolute` 模式下的 `birchTint` 会赋予桦树自己的颜色。未设置的染色在任何模式下都保留植物自身的颜色。

`snowColor` 为地面上的雪层和雪块着色。生物群系自己的 `snowColor` 优先于维度的设置，颜色也会像草一样在生物群系交界处过渡混合。

`waterFogColor` 和 `lavaFogColor` 替换镜头在水下或岩浆中看到的雾色。夜晚、深度和夜视仍会像对原版颜色那样让它变暗或变亮。

`starColor` 为星星着色，对原版天空和你自己的[天空渲染器](#天空渲染器)均有效。`starTwinkle` 让星星闪烁：星星分为八组，每组按自己的节奏变暗又变亮，该值决定它们暗下去的程度；为 `1` 时，一组星星在最暗时会完全消失。

`lightningColor` 为闪电着色。

| 键               | 必需 | 值                                  | 默认值        | 作用                                                           |
| ---------------- | ---- | ----------------------------------- | ------------- | -------------------------------------------------------------- |
| `snowColor`      | 否   | 十六进制颜色                        | 白色          | 雪层和雪块的色调                                               |
| `waterFogColor`  | 否   | 十六进制颜色                        | `050533`      | 水下的雾色                                                     |
| `lavaFogColor`   | 否   | 十六进制颜色                        | `991A00`      | 岩浆中的雾色                                                   |
| `starColor`      | 否   | 十六进制颜色                        | 白色          | 星星的色调                                                     |
| `starTwinkle`    | 否   | 浮点数，0 到 1                      | `0.0`         | 星星闪烁时变暗的程度。`0` 表示不闪烁                           |
| `grassTint`      | 否   | 十六进制颜色                        | 白色          | 按 `tintMode` 与草、高草、蕨和甘蔗的颜色相乘                   |
| `foliageTint`    | 否   | 十六进制颜色                        | 白色          | 按 `tintMode` 与树叶和藤蔓的颜色相乘                           |
| `birchTint`      | 否   | 十六进制颜色                        | `foliageTint` | 按 `tintMode` 与桦树叶的颜色相乘                               |
| `tintMode`       | 否   | `multiply`, `overlay` or `absolute` | `multiply`    | 三种植物色调与植物自身颜色的结合方式：相乘、叠加，或替换其颜色 |
| `lightningColor` | 否   | 十六进制颜色                        | `737380`      | 闪电的色调                                                     |

### 天空盒、极光与彩虹

*维度*

这些键同样位于 `sky` 块中，也同样只在客户端绘制。

```json
{
  "sky": {
    "skybox": {
      "up": "mypack:textures/sky/up.png",
      "down": "mypack:textures/sky/down.png",
      "north": "mypack:textures/sky/north.png",
      "east": "mypack:textures/sky/east.png",
      "south": "mypack:textures/sky/south.png",
      "west": "mypack:textures/sky/west.png",
      "yaw": 90
    },
    "aurora": {
      "color": "#40FF90",
      "topColor": "#8040FF",
      "yaw": 90
    },
    "rainbow": true
  }
}
```

`skybox.yaw` 从上方看让天空盒顺时针旋转，`skybox.pitch` 让它绕东西轴倾斜，`skybox.roll` 让它绕南北轴倾斜，`skybox.spin` 让它绕自己的极点持续转动，单位为每秒（游戏时间）的度数，在 `pitch` 和 `roll` 之后应用，正值与 `yaw` 一样从上方看顺时针转动。将 `skybox.followsTime` 设为 `true` 后，它在一天中随星星一起转动。`aurora.yaw` 从上方看让光幕顺时针旋转。彩虹、日出日落的光晕和星星不会转动。

用一张环绕整个天空的图片代替六个面：

```json
{
  "sky": {
    "skybox": {
      "panorama": "mypack:textures/sky/panorama.png"
    }
  }
}
```

`skybox` 把你自己的图片画在天空上，位于日出霞光、太阳、月亮和星星之后。以完整的纹理路径给出立方体的全部六个面，按立方体展开图排列：`up` 接在 `north` 的上边缘，`down` 接在它的下边缘，`west` 在它左边，`east` 在它右边，`south` 接在 `east` 之后。也可以只给出 `panorama`，用一张 2:1 的图片包住整个天空：图片左边缘朝北，沿顺时针方向经过东、南、西，最上一行在正上方，最下一行在正下方。缺少某个面又没有全景图的天空盒会被跳过，并在日志中记录一条错误。

`aurora` 在夜晚的北方低空挂起发光的光幕。光幕缓缓飘动，在日落时出现，白天和下雨时消失。`color` 是光幕底部的颜色，`topColor` 是它们在顶部淡出时的颜色。

`rainbow` 在白天雨停后于太阳对面显示一道彩虹。彩虹会在雨停后的两分钟内逐渐淡去，再次下雨会让它消失。

天空盒、极光和彩虹各自都可以等待研究解锁，与[天体](#天空渲染器)相同。为它设置 `gate`，即[闸门](06-the-world-2.md#闸门)的名称，只有在该闸门为玩家开启后它才会显示。对于彩虹，可以用一个对象代替 `true`。

```json
{
  "sky": {
    "aurora": { "gate": "research_aurora" },
    "rainbow": { "gate": "research_rainbow" }
  }
}
```

原版没有任何键能给维度设置自己的天空图片、极光或彩虹，因此这些键在所有版本中的效果都相同。

| 键                   | 必需 | 值                                 | 默认值   | 作用                                                                                                                                        |
| -------------------- | ---- | ---------------------------------- | -------- | ------------------------------------------------------------------------------------------------------------------------------------------- |
| `skybox.<face>`      | 否   | 纹理路径                           | 无       | 立方体的一个面：`up`、`down`、`north`、`east`、`south` 或 `west`。六个面都要给出                                                            |
| `skybox.panorama`    | 否   | 纹理路径                           | 无       | 一张包住整个天空的图片，代替各个面                                                                                                          |
| `skybox.yaw`         | 否   | 浮点数，单位为度                   | `0`      | 从上方看，让天空盒顺时针旋转                                                                                                                |
| `skybox.pitch`       | 否   | 浮点数，单位为度                   | `0`      | 让天空盒绕东西轴倾斜                                                                                                                        |
| `skybox.roll`        | 否   | 浮点数，单位为度                   | `0`      | 让天空盒绕南北轴倾斜                                                                                                                        |
| `skybox.spin`        | 否   | 浮点数，单位为度/秒                | `0`      | 让天空盒绕自己的极点持续转动，在 `pitch` 和 `roll` 之后应用                                                                                 |
| `skybox.flip`        | 否   | `horizontal`、`vertical` 或 `both` | 无       | 以同样方式镜像整个天空盒：`horizontal` 为左右翻转，`vertical` 为上下翻转，`both` 为两个方向都翻转。其他任何值会记录一条警告，并按不镜像绘制 |
| `skybox.followsTime` | 否   | 布尔值                             | `false`  | `true`：天空盒在一天中随星星一同转动。`false`：不随星星转动                                                                                 |
| `aurora.color`       | 否   | 十六进制颜色                       | `40FF90` | 光幕底部的颜色                                                                                                                              |
| `aurora.topColor`    | 否   | 十六进制颜色                       | `8040FF` | 光幕顶部淡出处的颜色                                                                                                                        |
| `aurora.yaw`         | 否   | 浮点数，单位为度                   | `0`      | 从上方看，让光幕顺时针旋转。`0` 为北方                                                                                                      |
| `rainbow`            | 否   | 布尔值或对象                       | `false`  | `true` 或一个对象：雨后显示彩虹。`false`：不显示彩虹                                                                                        |
| `skybox.gate`        | 否   | 闸门名称                           | 无       | 在该闸门为各玩家开启之前，隐藏其天空盒。没有任何闸门使用该名称时会显示天空盒，并记录一条错误                                                |
| `aurora.gate`        | 否   | 闸门名称                           | 无       | 极光同上                                                                                                                                    |
| `rainbow.gate`       | 否   | 闸门名称                           | 无       | 彩虹同上                                                                                                                                    |

### `physics` 块

*维度*

| 键             | 必需 | 值             | 默认值         | 作用                                              |
| -------------- | ---- | -------------- | -------------- | ------------------------------------------------- |
| `gravity`      | 否   | 浮点数，大于 0 | `1.0`          | 这里的下落加速度，作为原版的倍数。`0.17` 接近月球 |
| `fallDamage`   | 否   | 浮点数，大于 0 | `1.0`          | 这里的摔落伤害，作为倍数                          |
| `arrowGravity` | 否   | 浮点数，大于 0 | 跟随 `gravity` | 箭在这里下坠的速度，作为倍数                      |

这些与[世界物理](11-reference.md#世界物理)中的倍数相同，只是设置在维度上。世界模板中针对该维度的 `dimension=value` 行仍然优先；不带维度的世界模板值只涵盖自己没有任何设置的维度。在 [Galacticraft 天体](#galacticraft-天体)上，由 Galacticraft 应用它们。

### 黑暗伤害

*维度*

```json
{
  "darkDamage": { "damage": 2.0, "interval": 100, "brightness": 0.05, "immunity": "minecraft:night_vision", "immuneItems": [ "mypack:miner_helmet", "#itemLamp" ], "immuneTeams": [ "miners" ] }
}
```

站在光照等于或低于 `brightness` 处的玩家，每隔 `interval` 刻受到一次 `damage` 伤害。创造模式和旁观模式的玩家不受影响；安装了 Grue 模组时，所有人都不受影响，改由 Grue 在黑暗中追猎。此时请把该维度的 ID 加入 Grue 自己的维度白名单。`brightness` 是玩家所处位置的光照，取值 0 到 1：`ambientLight` 为 `0` 时，`0.05` 大约相当于光照等级 2 或更低。伤害无视护甲，且只由服务器计算，所以没有安装该模组的玩家同样会受伤。

| 键                       | 必需 | 值                       | 默认值 | 作用                                                                                                  |
| ------------------------ | ---- | ------------------------ | ------ | ----------------------------------------------------------------------------------------------------- |
| `darkDamage.damage`      | 否   | 浮点数，大于 0           | `2.0`  | 每次受到的生命值伤害。`2.0` 为一颗心                                                                  |
| `darkDamage.interval`    | 否   | 整数，单位为刻，1 或以上 | `100`  | 两次伤害之间的刻数。`100` 即 5 秒                                                                     |
| `darkDamage.brightness`  | 否   | 浮点数，0 到 1           | `0.05` | 在此光照或更暗处造成伤害                                                                              |
| `darkDamage.immunity`    | 否   | 药水名称                 | 无     | 带有此效果的玩家不受黑暗伤害。与 [暴露](05-creatures-and-hazards-2.md#暴露设置) 的 `immunity` 相同    |
| `darkDamage.immuneItems` | 否   | 物品名称列表             | 无     | 穿戴或手持其中任意一件物品（盔甲栏、双手和 Baubles 栏）的玩家不受黑暗伤害。名称也可以是 `#ore` 或 `*` |
| `darkDamage.immuneTeams` | 否   | 计分板队伍名称列表       | 无     | 这些队伍的成员不受黑暗伤害                                                                            |

### 天空事件

*维度*

```json
{
  "skyEvents": [
    { "type": "star", "chance": 0.3, "per": "player_minute", "night": true, "item": "mypack:fallen_star",
      "height": [32, 64], "sound": "mypack:star_fall", "trail": "fireworksSpark" },
    { "type": "meteor", "chance": { "day": 0.004, "night": 0.007 }, "graceDays": 10, "radius": 1000,
      "keepOff": { "chunks": 14, "ticks": 12000 }, "block": "minecraft:magma", "trail": "flame",
      "structures": [ { "template": "mypack:meteor_small", "weight": 3 }, { "template": "mypack:meteor_big", "weight": 1 } ],
      "explosion": 4.0, "summons": [ { "entity": "minecraft:zombie", "min": 1, "max": 3 } ],
      "message": "A meteor has struck the ground!", "sound": "mypack:meteor_impact", "locateAs": "meteor",
      "afterVisit": { "dimension": "mypack:ruby", "chance": { "day": 0.01, "night": 0.02 } } }
  ]
}
```

星星可以用 `lightBlock` 带来光亮，例如 `{ "type": "star", "item": "mypack:fallen_star", "lightBlock": "mypack:star_light" }`：只要该事件落下的星星还躺在维度中或正在下落，大约每秒两次，会在它所在的空气格放入该方块，星星一移动或被拾取就移除。请把 `lightBlock` 做成有 `light` 等级、没有碰撞的隐形方块（`opaque` 和 `fullCube` 为 false，`lightOpacity` 为 0，`bounds` 较小）。游戏只在运行期间记得被照亮的格子，因此重启后残留的光方块会一直留着，直到有东西把它移除；可以给该方块一个变成 `minecraft:air` 的 `randomTick`（方块键，例如 `chance` 为 `0.5`），让它自行消失。陨石不需要此键，因为它下落的 `block` 本身就可以是有 `light` 等级的方块。

`afterVisit` 在任一玩家去过指定维度之后（从世界开始以来的任何时候）更换几率：维度是名称或 id，与 `dimensions` 列表相同，其 `chance` 与事件的一样有两种形式（一个数，或 `day` 和 `night`）；省略则保持事件的值。在此之前使用事件自己的 `chance`。

每分钟，每位玩家都有 `chance` 的几率看到一颗星星坠落：类型为 `item` 的物品会在 16 到 48 个方块外出现，位于他们上方 `height` 个方块处，然后带着粒子尾迹落到地面，任何人都可以捡起。星星是普通的掉落物，尾迹是普通的粒子，因此没有该模组的玩家也能看到它们。每位玩家在维度中都会进行一次判定，且仅当该维度（或其[环境](#环境)）列出此事件时才会进行。坠落的星星是普通物品，因此会像其他掉落物一样随世界保存；重启后它仍停留在坠落的位置，但不再显示尾迹。

陨石是一个呼啸下落并撞击地面的方块：它会爆炸，留下一个结构，还可能带来生物。它会落在进行判定的那位玩家 `radius` 个方块之内。如果该位置不在已加载的区域内，陨石会等待，并在该位置首次加载时撞击，因此陨石也会落在无人之处；`locateAs` 让每颗陨石都能用 `/locate <name>` 找到，包括等待中的陨石。`keepOff` 阻止第二颗陨石落在最近一颗的附近。世界的前 `graceDays` 天不会有陨石坠落。服务器停止或其所在区域卸载时仍在空中的陨石会随世界保存，并在该区域再次加载时带着尾迹继续坠落；撞击时的行为在判定时就已决定。陨石是普通的坠落方块、粒子、爆炸和聊天文本，因此只要 `block` 是原版方块，没有该模组的玩家也能看到它们。

| 键                                  | 必需 | 值                                                   | 默认值            | 作用                                                                              |
| ----------------------------------- | ---- | ---------------------------------------------------- | ----------------- | --------------------------------------------------------------------------------- |
| `skyEvents[].type`                  | 是   | `star`、`meteor`                                     | 无                | 事件的类型。其他类型的条目会被忽略                                                |
| `skyEvents[].item`                  | 是   | 物品 id                                              | 无                | 坠落的物品。仅用于星星                                                            |
| `skyEvents[].chance`                | 否   | 浮点数，0 到 1，或 { "day": float, "night": float }  | `0.3`             | 每次每位玩家的几率。`1` 表示每次都会发生。对象形式分别给出白天和夜晚的几率        |
| `skyEvents[].per`                   | 否   | `player_minute`                                      | `player_minute`   | 几率的判定频率：每位玩家每分钟一次                                                |
| `skyEvents[].night`                 | 否   | 布尔值                                               | `false`           | `true` 使该事件只在夜间发生（白天的几率为 0）                                     |
| `skyEvents[].height`                | 否   | `[min, max]`，1 到 256                               | `[32, 64]`        | 星星出现时位于玩家上方的方块数，或陨石出现时位于地面上方的方块数                  |
| `skyEvents[].sound`                 | 否   | 声音 id                                              | 无                | 星星坠落时在玩家附近播放，或陨石撞击时在其落点播放的声音                          |
| `skyEvents[].trail`                 | 否   | 粒子名称                                             | 无                | 沿坠落路径留下的粒子，如 `fireworksSpark`                                         |
| `skyEvents[].lightBlock`            | 否   | 方块 id                                              | 无                | 仅用于星星。为发光而放在星星所在或下落的空气格中的方块，星星移动或消失时移除      |
| `skyEvents[].afterVisit.dimension`  | 否   | 维度名称或 id                                        | 无                | 任一玩家到访该维度后，`afterVisit.chance` 取代 `chance`。给出 `afterVisit` 时必填 |
| `skyEvents[].afterVisit.chance`     | 否   | 浮点数 0 到 1，或 { "day": 浮点数, "night": 浮点数 } | 事件的值          | 到访后使用的几率。事件的 `night` 为 `true` 时，白天的值仍为零                     |
| `skyEvents[].graceDays`             | 否   | 整数，0 或更大                                       | `0`               | 仅陨石。世界开始时不会有陨石坠落的天数                                            |
| `skyEvents[].radius`                | 否   | 整数，0 到 100000                                    | `128`             | 仅陨石。陨石可能落在距玩家多少个方块之内                                          |
| `skyEvents[].block`                 | 否   | 方块 id                                              | `minecraft:magma` | 仅陨石。坠落的方块                                                                |
| `skyEvents[].keepOff.chunks`        | 否   | 整数                                                 | `0`               | 仅陨石。此后不会有其他陨石落在距此陨石这么多个区块之内。`0` 表示关闭              |
| `skyEvents[].keepOff.ticks`         | 否   | 整数                                                 | `0`               | 仅陨石。`keepOff.chunks` 生效的时长，以 tick 计                                   |
| `skyEvents[].structures`            | 否   | 对象数组                                             | 无                | 仅陨石。撞击点留下的结构，按权重选取其中一个，以撞击点为中心                      |
| `skyEvents[].structures[].template` | 是   | 结构模板 id                                          | 无                | 结构                                                                              |
| `skyEvents[].structures[].weight`   | 否   | 整数，1 或更大                                       | `1`               | 被选中的可能性                                                                    |
| `skyEvents[].explosion`             | 否   | 浮点数，0 到 16                                      | `0`               | 仅陨石。撞击处爆炸的强度（TNT 为 4）。`0` 表示无爆炸                              |
| `skyEvents[].summons`               | 否   | 对象数组                                             | 无                | 仅陨石。撞击处出现的生物                                                          |
| `skyEvents[].summons[].entity`      | 是   | 实体 id                                              | 无                | 生物                                                                              |
| `skyEvents[].summons[].min`         | 否   | 整数，0 到 64                                        | `1`               | 出现的最少数量                                                                    |
| `skyEvents[].summons[].max`         | 否   | 整数，0 到 64                                        | `min`             | 出现的最多数量                                                                    |
| `skyEvents[].message`               | 否   | 文本                                                 | 无                | 仅陨石。撞击时发送给维度中每位玩家的聊天消息                                      |
| `skyEvents[].locateAs`              | 否   | 名称                                                 | 无                | 仅陨石。`/locate` 用来查找陨石的名称                                              |

### `time` 块

*维度*

```json
{
  "time": {
    "dayLength": 36000,
    "windows": [
      { "from": 13000, "to": 23000, "sky": { "fogDensity": 0.6, "fogColor": "#9AA4B0" } },
      { "from": 23000, "to": 2000, "sky": { "fogDensity": 0.35, "sun": { "color": "#FF9050", "auraColor": "#FF5020" } } },
      { "from": 2000, "to": 13000, "weather": { "precipitation": false } }
    ]
  }
}
```

`windows` 会在每天的某一段时间内改变少数几个 `sky` 和 `weather` 键：这里是夜里起雾，黎明前后雾变淡、太阳泛着朦胧的红色，并且只在夜里下雨。`from` 和 `to` 是一天中的时刻，采用通常的 24000 刻刻度，0 是日出，6000 是正午，12000 是日落，18000 是午夜；它们会随 `dayLength` 伸缩，所以 13000 始终紧接在日落之后。`from` 大于 `to` 的窗口会跨过午夜。窗口重叠时，列表中靠前的那个生效。有 `fixedTime` 时一天中的时刻永远不动，所以窗口要么一直生效，要么永远不生效。

雾和太阳的变化会在窗口开始和结束时用一两秒淡入淡出。所有窗口之外，使用维度自己的键。

| 键                                | 必需 | 值                      | 默认值       | 作用                                                                                                                 |
| --------------------------------- | ---- | ----------------------- | ------------ | -------------------------------------------------------------------------------------------------------------------- |
| `dayLength`                       | 否   | 整数，单位为刻          | `24000`      | 这里一个昼夜持续多久。月相仍然每 24000 刻转一圈                                                                      |
| `windows[].from`                  | 是   | 整数，0 到 24000        |              | 窗口开始的时刻                                                                                                       |
| `windows[].to`                    | 是   | 整数，0 到 24000        |              | 窗口结束的时刻                                                                                                       |
| `windows[].sky.fogDensity`        | 否   | 浮点数，0 到 1          | 维度自身的值 | 窗口期间的 [`fogDensity`](#sky-块)                                                                                   |
| `windows[].sky.fogColor`          | 否   | 十六进制颜色或 `sample` | 维度自身的值 | 窗口期间的 [`fogColor`](#sky-块)                                                                                     |
| `windows[].sky.sun.color`         | 否   | 十六进制颜色            | 维度自身的值 | 窗口期间的 [`sun.color`](#天空渲染器)                                                                                |
| `windows[].sky.sun.auraColor`     | 否   | 十六进制颜色            | 维度自身的值 | 窗口期间的 [`sun.auraColor`](#天空渲染器)                                                                            |
| `windows[].weather.precipitation` | 否   | `false`                 | 沿用维度的值 | `false`：窗口期间雨和雷暴会消退并保持停止                                                                            |
| `windows[].weather.alwaysRain`    | 否   | 布尔值                  | 维度自身的值 | `true`：窗口期间的 [`alwaysRain`](#weather-块) 为 `true`。`false`：窗口期间的 [`alwaysRain`](#weather-块) 为 `false` |

窗口里的其他任何键都会被忽略并在日志中报错；在 `precipitation` 为 `false` 的维度里写 `precipitation: true` 或 `alwaysRain: true` 也一样。

### `weather` 块

*维度*

| 键                      | 必需 | 值                    | 默认值                   | 作用                                                                                                                                                             |
| ----------------------- | ---- | --------------------- | ------------------------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `precipitation`         | 否   | 布尔值                | `true`                   | `true`：天气按周期设定运行。`false`：这里永远不会下雨、下雪或有风暴                                                                                              |
| `lightning`             | 否   | 布尔值                | `true`                   | `true`：降雨和雷暴伴有闪电。`false`：降雨和雷暴不会伴有闪电                                                                                                      |
| `snow`                  | 否   | 布尔值                | `true`                   | `true`：雪会积起来。`false`：雪不会积起来                                                                                                                        |
| `freeze`                | 否   | 布尔值                | `true`                   | `true`：寒冷的地方水会结冰。`false`：水永远不会结冰                                                                                                              |
| `alwaysRain`            | 否   | 布尔值                | `false`                  | `true`：这里一直下雨，没有放晴的时候，优先于任何 `cycle`。`false`：由 `cycle` 照常决定天气。`precipitation` 为 `false` 时不起作用                                |
| `cycle.rainTicks`       | 否   | 整数或 `[min, max]`   | `[1000, 4600]`           | 一场阵雨持续多久                                                                                                                                                 |
| `cycle.clearTicks`      | 否   | 整数或 `[min, max]`   | `[1000, 3000]`           | 两场阵雨之间的晴天持续多久                                                                                                                                       |
| `cycle.maxStrength`     | 否   | 浮点数，大于 0 至 1   | `0.6`                    | 阵雨最强能到多大。每场阵雨的强度在此值的四分之一到全部之间浮动。雷暴期间，降雨会忽略此值，增强到满强度                                                           |
| `cycle.thunderTicks`    | 否   | 整数或 `[min, max]`   | 无                       | 一场雷暴持续多久。没有它，该周期永远不会出现雷暴                                                                                                                 |
| `cycle.calmTicks`       | 否   | 整数或 `[min, max]`   | `[12000, 180000]`        | 两场雷暴之间的平静期持续多久                                                                                                                                     |
| `cycle.thunderStrength` | 否   | 浮点数，大于 0 至 1   | `1`                      | 雷暴会变得多暗。只有高于 `0.9` 时才会落雷                                                                                                                        |
| `rain.particle`         | 否   | 粒子名称              | `droplet`                | 雨落地处溅起什么                                                                                                                                                 |
| `rain.sound`            | 否   | 音效名称              | `minecraft:weather.rain` | 雨的声音                                                                                                                                                         |
| `rain.volume`           | 否   | 浮点数                | `0.2`                    | 它的音量，雨落在你头顶上方时减半                                                                                                                                 |
| `rain.interval`         | 否   | 整数                  | `3`                      | 声音播放得有多稀疏；越大越稀疏，`0` 则每次机会都播放                                                                                                             |
| `rain.color`            | 否   | 十六进制颜色          | `#FFFFFF`                | 落下的雨的色调                                                                                                                                                   |
| `rain.snowColor`        | 否   | 十六进制颜色          | `#FFFFFF`                | 落下的雪的色调                                                                                                                                                   |
| `rain.colorMode`        | 否   | `multiply` 或 `solid` | `multiply`               | `rain.color` 如何与雨的纹理结合：`multiply` 给灰蓝色的雨丝染色，所以明亮的颜色会变暗；`solid` 以 `rain.color` 绘制雨丝，保留其形状和透明度；夜间光照仍会使其变暗 |
| `rain.angle`            | 否   | 浮点数，0 到 180      | `0`                      | 与竖直向下的夹角度数：`90` 为横向吹，`180` 为笔直向上。绘制时最多倾斜 75 度                                                                                      |
| `rain.heading`          | 否   | 浮点数，单位为度      | `0`                      | 风吹的方向：`0` 为南，`90` 为西，`180` 为北，`270` 为东                                                                                                          |
| `rain.splashColor`      | 否   | 十六进制颜色          | 不着色                   | 雨滴落地时水花的色调。没有它则水花不着色                                                                                                                         |
| `rain.splashUpward`     | 否   | 布尔值                | `false`                  | `true`：向上飘的雨（`angle` 大于 `90`）仍会在地面溅起水花并发出声音。`false`：向上飘的雨不溅水花，也不发出声音                                                   |
| `wind.gust`             | 否   | 浮点数，0 到 90       | `15`                     | 阵风在最强时给 `angle` 增加的度数，最多到水平                                                                                                                    |
| `wind.every`            | 否   | 整数或 `[min, max]`   | `[200, 600]`             | 两阵风之间相隔的刻数                                                                                                                                             |
| `wind.swing`            | 否   | 浮点数，0 到 180      | `30`                     | 阵风让 `heading` 偏向一侧的度数                                                                                                                                  |

`wind` 块让雨一阵一阵地刮。每隔一段时间，一阵风会让雨再多倾斜最多 `gust` 度，并把方向向一侧偏转最多 `swing` 度；风势在四秒内起落，阵风每隔 `every` 刻到来。雨和雪随风倾斜，维度的环境粒子也朝雨倾斜的方向飘，无论有没有阵风。只有 `wind` 块而没有 `rain` 块时，雨使用默认值。

其他维度共用主世界的雨。`cycle` 为这个维度提供它自己的天气：阵雨按上述时间来去，不管主世界在做什么。有了 `thunderTicks`，它也会出现雷暴，按它自己的时间；雷暴遇上阵雨时，会使阵雨达到最大强度、让天空变暗，并在 `lightning` 设为 `true` 时带来闪电。[世界模板](#世界模板)中的 `weatherCeiling` 仍然限制雨能到达的高度。带有 `precipitation: false` 的[时间窗口](#time-块)会把雨限制在一天的其余时间：正在下的阵雨会在几秒内消退，天气则等到窗口结束；带有 `alwaysRain` 的窗口会让雨在它所占的那段时间里倾盆而下。

`rain` 块改变这里雨和雪的外观与声音，无论有没有 `cycle`；没有时它们的外观和声音与原版相同。它在 Galacticraft 的行星或卫星上的作用方式相同。

### `ambience` 块

*维度*

| 键               | 必需 | 值                  | 默认值           | 作用                                                                                                                                     |
| ---------------- | ---- | ------------------- | ---------------- | ---------------------------------------------------------------------------------------------------------------------------------------- |
| `music`          | 否   | 音效名称            | 无               | 在这里代替平常曲目播放的音乐，创造模式下也一样。进入时会切断正在播放的曲目                                                               |
| `musicDelay`     | 否   | 整数或 `[min, max]` | `[12000, 24000]` | 两首曲目之间安静的刻数                                                                                                                   |
| `loopSound`      | 否   | 音效名称            | 无               | 只要你在这里就循环播放的音效，进入时淡入，离开时淡出                                                                                     |
| `ambientSound`   | 否   | 音效名称            | 无               | 不时播放的音效，就像现代生物群系添加自己的音效那样。由服务器只发送给那名玩家                                                             |
| `soundChance`    | 否   | 0.0 到 1.0          | `0.0111`         | 每刻播放 `ambientSound` 的几率                                                                                                           |
| `particle`       | 否   | 粒子名称            | 无               | 在你周围空气中飘浮的粒子，游戏的粒子名称之一，例如 `depthsuspend`、`townaura`、`reddust` 或 `mobSpellAmbient`                            |
| `particleChance` | 否   | 0.0 到 1.0          | `0.00625`        | 它的密度，按现代生物群系的算法：每刻在 16 格范围内尝试约 667 个位置，在 32 格范围内再尝试 667 个，每个不是完整方块的位置以此几率显示粒子 |
| `particleColor`  | 否   | 十六进制颜色        | 无               | 可着色粒子的颜色：`reddust`、`mobSpell` 和 `mobSpellAmbient`                                                                             |

`ambience` 块为维度提供自己的音乐、音效和飘浮粒子，就像现代生物群系那样。视频设置中的“粒子”选项会像减少原版粒子一样减少它们，游戏的洞穴音效照常播放。

### 环境

*维度*

```json
{
  "environments": {
    "storm": {
      "sky": { "skyColor": "#4A5260", "fogColor": "#5A6070", "fogDensity": 0.5, "cloudColor": "#3A3F48", "lightSkyColor": "#B0B8D0" },
      "ambience": { "loopSound": "minecraft:weather.rain" }
    },
    "aurora": {
      "sky": { "aurora": { "color": "#40FF90" }, "starBrightness": 1.0 }
    },
    "swarm": {
      "spawning": { "surfaceNightMonsterRate": 4.0, "undergroundNightMonsterRate": 4.0, "monsterCap": 210, "weights": { "minecraft:zombie": 10, "minecraft:creeper": 0 } }
    },
    "harvest": {
      "growth": {
        "crops": 2.0, "saplings": 2.0, "mushrooms": 2.0, "grass": 2.0, "animals": 2.0, "breeding": 2.0,
        "byBlock": { "minecraft:wheat": 4.0, "minecraft:melon_stem": 0.0, "#treeSapling": 0.5 },
        "tooltip": "here",
        "waiver": { "blocks": ["minecraft:glass", "#blockGlass"], "within": 6, "scale": 1.0, "kinds": ["crops", "saplings"], "clear": false },
        "water": { "within": 4, "fluids": ["minecraft:water"], "scale": 0.0, "farmland": true },
        "sneak": { "chance": 0.25, "radius": 3, "height": 1, "blocks": ["minecraft:wheat", "#treeSapling"], "except": ["minecraft:carrots"], "mode": "bonemeal", "ticks": 1, "hunger": 1, "cooldown": 10, "most": 64, "particles": true, "sound": false, "gameModes": ["survival", "adventure"], "items": ["minecraft:wooden_hoe"], "equipment": { "head": "minecraft:leather_helmet" }, "enchantment": "minecraft:unbreaking", "damage": 1, "grass": false, "toggle": true }
      }
    },
    "bloodmoon": {
      "layered": true,
      "fade": 100,
      "sky": { "skyColor": "#5A1010", "fogColor": "#401010" },
      "mobs": [
        { "entities": ["minecraft:skeleton"], "effectPool": { "chance": 0.45, "effects": [{ "potion": "minecraft:speed", "weight": 3 }, { "potion": "minecraft:strength", "weight": 3 }, { "potion": "minecraft:regeneration", "weight": 2 }, { "potion": "minecraft:invisibility" }] } },
        { "entities": ["#monster", "minecraft:zombie"], "except": ["minecraft:husk"], "health": 2.0, "damage": 1.5, "speed": 1.2, "fireImmune": true, "vanish": true, "effects": [{ "potion": "minecraft:resistance", "amplifier": 1 }], "equipment": { "head": { "item": "minecraft:iron_helmet", "dropChance": 0.0 }, "mainhand": { "item": "minecraft:iron_sword" } } },
        { "entities": ["minecraft:wolf"], "targets": ["minecraft:player"] }
      ]
    },
    "bounty": {
      "loot": { "minecraft:entities/cow": "mypack:entities/rich_cow", "minecraft:chests/simple_dungeon": "mypack:chests/bounty" },
      "trades": [{ "profession": "minecraft:farmer", "career": "farmer", "level": 1, "buy": { "item": "minecraft:wheat", "min": 10 }, "sell": { "item": "minecraft:emerald" } }]
    },
    "longnight": {
      "rules": { "dayLength": 48000, "weather": "thunder", "difficulty": "hard", "sleep": false, "weatherSpeed": 2.0, "localDifficulty": 4.0, "wakeAt": 1000 }
    },
    "eclipse": {
      "rules": { "daylight": 0.0 },
      "spawning": { "minDistance": 16 }
    },
    "deepwinter": {
      "rules": { "snow": { "place": "any", "freeze": "any", "whenDry": true } }
    },
    "thaw": {
      "rules": { "snow": { "melt": "always", "meltChance": 0.25, "meltBlocks": ["minecraft:snow_layer", "minecraft:ice"] } }
    },
    "spring": {
      "rules": { "snow": { "chill": 0.7, "melt": "always", "meltArea": "loaded", "meltChance": 4 }, "thunderSpeed": 2.0 }
    },
    "siege": {
      "raids": { "every": 72000, "start": "mypack:raid", "waves": 2.0, "points": 2.0 }
    },
    "desertheat": {
      "biomes": ["minecraft:desert"],
      "sky": { "skyColor": "#E0A050", "fogColor": "#D8B070" }
    },
    "market": {
      "structures": ["Village", "plot:mypack:smithy"],
      "spawning": { "monsterCap": 0 }
    }
  }
}
```

`environments` 为维度提供可在游戏进行中切换的其他外观。每个环境是一组叠加在维度自身键之上的 `sky` 与 `ambience` 键：省略的键沿用维度的值，`sun` 或 `aurora` 这样的对象与维度的对象合并，`cloudLayers` 或 `bodies` 这样的列表则替换维度的列表。设置 `sun`、`moon`、`bodies` 或 `stars` 会启用[天空渲染器](#天空渲染器)，`renderSky`、`renderClouds` 和 `renderWeather` 可以关闭并重新打开原版渲染。环境还可以设置[时间 `windows`](#time-块)，在重叠的地方排在维度自身的窗口之前。环境中无法修改 `dayLength`：环境中的 `time.dayLength` 会被忽略并在日志中报错，对应的键见下文的 `rules.dayLength`。

`/rdplserver environment <dimension> <name>` 把维度切换到某个环境，`default` 则恢复它自己的外观；单独使用 `/rdplserver environment` 会列出每个带有环境的维度及其当前使用的环境。该命令需要权限等级 2，因此函数可以运行它：[卡片规则](08-game-modes.md#卡片)的 `runs`、计分的回合或轮次、袭击或命令方块都能这样改变天空，可以在一天中的某个时刻、某一天、玩了一段时间之后或任何其他触发时进行。维度用其 `id` 中的数字指定。当前环境随世界一起保存，所以重启后仍然保留，服务器会在每位玩家加入时、以及环境改变时向所有人发送它。[时间窗口](#time-块)仍会叠加在它之上生效。

`layered` 为 `true` 的环境不会取代正在使用的全维度环境（例如季节）：它像带 `biomes` 的环境一样在旁边启用，覆盖整个维度或自己的 `biomes`。它省略的键取自下层环境，因此只给出 `skyColor` 的血月保留季节的色调，只给出 `crops` 的保留季节的 `saplings`。`fade` 是环境启用时雾的浓度、雾的颜色和太阳颜色逐渐出现、停用时逐渐消退所用的刻数；默认值 `0` 会一次改变。

带有 `biomes` 的环境只在这些生物群系中生效。`/rdplserver environment <dimension> <name>` 会在整个维度所用的环境之外额外开启它，`/rdplserver environment <dimension> <name> off` 则再次关闭它；对整个维度所用的环境使用 `off`，会让维度恢复它自己的外观。可以同时开启多个，它们的生物群系重叠时，最后开启的那个优先。站在其某个生物群系中的玩家会看到它，其他地方的维度看起来和之前一样。每个使用中的环境都以同样的方式列出、保存和发送。

环境还可以指定 `structures`，既可与 `biomes` 并列，也可代替它，条目与[卡片规则](08-game-modes.md#卡片)的 `structures` 相同：`Village`、`Temple` 以及其他游戏结构、资源包自己的结构名称，或资源包中村庄地块的 `plot:<id>`。此时它只涵盖位于这些结构之一内部的位置；若同时指定 `biomes` 和 `structures`，则只涵盖同时满足两者的位置。某个方块的判定结果只计算一次，并保留到世界的村庄发生变化或服务器重启为止。此类环境中，只有服务器端的键（`spawning`、`growth`、`mobs`、`loot`、`trades`、`rules` 和 `raids`）会跟随 `structures`；由于客户端不知道结构，此类环境的 `sky` 和 `ambience` 不会按位置显示。

环境还可以带一个 `spawning` 块，在环境开启期间改变维度中的自然生成。其中的速率键和上限键，名称和含义与[生成](09-control-2.md#生成)相同，并会取代世界和生物群系的值。`weights` 按倍数调整某个指定生物被选中的频率：`10` 表示概率高出十倍，`0` 表示它不再自行生成。带有 `biomes` 时，该块只在这些生物群系中生效；多个环境重叠的地方，由最后开启的那个决定，与天空相同。上限和原版一样，在整个维度范围内统计该生物种类，但只在该块生效的地方限制新的生成。该块没有写出的键沿用通常的值。关闭环境会立刻结束这一切：已经生成的生物会保留。速率在世界的生成速率生效的任何地方都适用，包括刷怪笼生成的生物；上限和权重只影响自然生成，刷怪蛋和命令永远不受影响。

环境还可以带一个 `growth` 块，在环境开启期间加快或减慢维度中的生长。`crops` 涵盖农作物、南瓜和西瓜的茎、可可豆、下界疣、甘蔗、仙人掌、紫颂花，以及任何通过 Forge 作物生长事件生长的模组植物；`saplings` 涵盖长成树的树苗；`animals` 决定幼年动物长大的速度；`breeding` 决定繁殖过的动物多久后能再次繁殖，设为 `0` 时，喂食的动物不再生出幼崽。每个值都是 `0` 到 `100` 的倍数：`1` 是通常速度，`0.5` 是一半，`2` 是两倍，`0` 表示停止。大于 1 时，游戏每次选中某株植物生长，它都会获得额外的生长机会，因此光照、土壤和水仍然有影响。骨粉、喂食和命令永远不受影响。带有 `biomes` 时，该块只在这些生物群系中生效；多个环境重叠的地方，由最后开启的那个决定，与天空相同。该块没有写出的键沿用通常的速度。关闭环境会立刻恢复通常速度；已经长出的部分保持不变。

在 `growth` 里，`byBlock` 为单个作物或树苗方块，或为一组方块，设定速度，取代 `crops` 或 `saplings` 的值：键是 `minecraft:wheat` 这样的方块 ID，或用 `#名称` 表示矿物词典名称，例如 `#treeSapling`，值是 `0` 到 `100` 的数。方块 ID 优先于 `#名称`，两个 `#名称` 都匹配时，先写的那个生效。`#名称` 在第一次用到时才查找，对应该矿物词典条目里物品所属的方块。种子的名称，例如 `#cropWheat`，会对应到它所种下的作物。`tooltip` 会在种子、树苗或作物物品上显示速度：`here` 显示持有者所在环境的速度，`year` 还会为维度的每个季节多加一行，默认的 `off` 什么也不显示。`waiver` 会提高头顶有列出方块的植物的速度，比如冬季作物上方的玻璃：只要 `blocks` 中的某个方块位于植物正上方 `within` 格以内，该植物就会按 `kinds` 所列的种类，以 `scale` 而不是环境的速度生长。将 `clear` 设为 `true` 后，植物与列出的方块之间不能有完全不透明的方块，所以中间有一层石半砖屋顶时，这项例外就会失效。动物和繁殖从不使用 `byBlock` 和 `waiver`。

`water` 会让它覆盖的植物需要附近有列出的流体。不写 `blocks` 时，它覆盖每个作物方块和茎方块（包括整合包的作物），以及每个树苗方块（包括整合包的树苗）；仙人掌、甘蔗、地狱疣、紫颂果、可可豆和其他模组的植物，只有在 `blocks` 中写明时才会被覆盖，`except` 则可以把方块再排除在外。当 `fluids` 中的某种流体位于植物左右 `within` 格以内、上下 `height` 层以内的方块时，该植物即视为有水。流体按 Forge 的流体名称查找，所以 `mymod:molten` 查找的是流体 `molten`；流动的水视为水源，`flowing: false` 则只计算水源方块。`shape` 为 `box` 或 `diamond`。没有找到水时，植物的速度（来自环境、`byBlock` 或 `waiver`）会乘以 `scale`：默认的 `0` 让它停止生长，`0.25` 则让它以四分之一的速度生长。`farmland` 会把植物下方的湿润耕地方块当作水，`rain` 则把落在植物上的雨当作水；将 `waiver` 设为 `true` 后，处于环境自身 `waiver` 覆盖下的植物不需要水。将 `bonemeal` 设为 `true` 后，对没有水的被覆盖植物使用骨粉会被拒绝，骨粉也不会被消耗。将 `breaks` 设为 `true` 后，没有水的被覆盖植物会在游戏下一次选中它生长时脱落并掉落战利品，而不只是停止生长。未加载区块中的植物既不会被拖慢，也不会被破坏。RDPL 从不把原版作物变为含水状态，所以站在水里的植物不算有水。Dynamic Trees 的树苗按它们自己的代码生长，因此 `water` 从不改变它们的生长，也从不破坏它们；列在 `blocks` 中的树苗只受 `bonemeal` 影响。将 `tooltip` 设为 `true` 后，手持的种子或树苗会显示持有者所在位置是否找到水。

在 `growth` 里，`sneak` 让玩家下蹲时催生周围的植物。玩家每次在地面上开始下蹲，距离其左右 `radius` 格、上下 `height` 格以内的每株植物都有 `chance` 的概率生长，最多 `most` 株，由近到远。`mode` 为 `bonemeal` 时，植物如同被施了骨粉一样生长，不受光照影响；为 `tick` 时，它会获得 `ticks` 次随机刻（默认一次），仍受光照和其他生长规则约束，通常比骨粉慢。`mode` 为 `auto` 时，能吃骨粉的植物以骨粉方式生长，其他会随机刻的植物（甘蔗、仙人掌、成熟的茎等）获得 `ticks` 次随机刻，最多 16 次，这也是 `tick` 模式的随机刻次数上限。不设 `blocks` 时，植物为作物、茎、可可豆、下界疣和树苗（包括 Dynamic Trees 的树苗）；`blocks` 可改用方块 ID 列表或 `#名称`（矿物词典名称，例如 `#treeSapling`）取代这一默认范围，`except` 列出即使被 `blocks` 或默认范围选中也永不生长的方块。在该环境中生长速度为 `0` 的植物（通过 `crops`、`saplings`、`byBlock` 或 `waiver` 设定）不会因下蹲而生长，其他速度不改变这一点。`hunger` 让每次生长了东西的下蹲消耗相应的饥饿值点数，直接从饥饿值中扣除，玩家饥饿值低于它时下蹲会被忽略；创造模式玩家不消耗。`cooldown` 是同一玩家两次计入的下蹲之间的最少游戏刻数，因此按住按键或快速连按不会多长出植物。`particles` 在每株生长的植物上显示骨粉火花，`sound` 添加草的音效（1.12.2 没有骨粉音效），`gameModes` 限定哪些游戏模式计入，旁观者永远不计入。`items` 让下蹲只在任一手中持有匹配物品时计入，`equipment` 只在列出的每个槽位都有匹配物品时计入，`enchantment` 还要求每件匹配物品都带有该附魔；每生长一株植物，`damage` 会从这些物品上扣除相应的耐久度，创造模式玩家的物品不扣耐久。`grass` 让副手持草方块的玩家把范围内的泥土以 `chance` 的概率变为草。`toggle` 允许每位玩家用 `/rdplserver sneak on` 和 `/rdplserver sneak off` 为自己开启或关闭此效果（不带参数则切换）；选择会被记住，只有 `toggle` 不为 `true` 时，该命令才只报告效果已关闭。`radius` 最大可达 16，范围越大开销越大，因此 `most` 仍会限制每次下蹲生长的植物数量。它只在服务器或集成服务器上生效，假玩家（以玩家身份运行的机器）永远不计入。

环境还可以带一个 `mobs` 块，在该环境开启期间改变维度中的生物，适用于血月等事件。`entities` 按 ID 指定要改变的生物，或按类别用 `#monster`、`#creature`、`#ambient`、`#water_creature` 或 `#skeleton` 指定；省略时涵盖所有怪物。`except` 指定该块不改变的生物，格式相同；只有被 `entities` 涵盖的生物才会受其影响。将 `fireImmune` 设为 `true` 后，只要该环境开启，生物便不会因阳光、火焰或岩浆而燃烧。`mobs` 也可以是此类对象的列表，每个对象带有各自的 `entities`；生物采用列表中第一个涵盖它的对象。`health`、`damage` 和 `speed` 分别乘以生物的最大生命值、近战攻击伤害和行走速度；生物当前生命值随其最大值按比例变化。`equipment` 为每个生物在其空置的槽位中放入一件物品，并设定其死亡时掉落的几率。生物采用哪个环境，由它生成或加载时所站的位置决定；每次切换环境时，所有已加载的生物都会重新判定一次。`biomes` 与重叠的处理方式和天空相同。只要该环境保持开启，生物就保留这些改变，重启后同样如此。环境关闭时，生物的生命值、伤害和速度恢复原状；如果生物仍持有环境给予的装备，该装备也会被收回。`effects` 为每个生物提供药水效果，只要该环境开启便持续生效。每项包含一个 `potion` ID 和一个 `amplifier`（0 为 I 级），且不显示粒子；已拥有该药水效果的生物保留自身的效果，不死生物不会获得再生或中毒效果。环境关闭时这些效果随之消失。`effectPool` 的作用与 `effects` 相似，但每个生物最多获得一种效果，从池中随机选取，其 `chance` 决定该生物是否获得效果。将 `vanish` 设为 `true` 后，环境关闭时，或生物在环境结束后才加载时，这些生物会像自然消失一样无掉落地消失；而永不自然消失的生物（例如用命名牌命名的生物，或拾取过物品的生物）则会保留下来并恢复正常。`targets` 列出环境开启期间生物会追击的实体 ID，可包括 `minecraft:player`，因此设置 `"targets": ["minecraft:player"]` 的狼会转而攻击玩家，眼睛变红。只有自带攻击能力的行走生物（如狼、蜘蛛或僵尸）才会执行此项，已驯服的生物则永远不会。环境关闭时生物放弃追击，狼也会恢复平静。箭矢、火球和爆炸的伤害保持不变，玩家则永远不会被改变。

环境还可以带有 `loot` 块，在环境开启期间把一张战利品表换成另一张：生物掉落、钓鱼、进度奖励，以及世界生成的箱子和运输矿车。箱子在第一次打开时才被填充，所以由那一刻开启的环境决定里面的内容。把一张表对应到 `minecraft:empty`，就什么都不会掉落。`trades` 块按[交易](04-crafting-loot-and-trade.md#交易)的格式列出交易；它提到的职业的村民，在环境开启期间会提供这些交易（最高到自己的等级）来代替自己原有的交易，环境关闭后则恢复自己的交易。每个村民两份都会保留：已完成的交易、售罄的交易和补货，会在环境回来时从原处继续，重启之后也一样。列出的每个职业都要给出 1 级交易，否则该职业的新村民没有任何交易可提供。流浪商人不会被改变。`biomes` 和重叠的处理与天空相同。

环境还可以带一个 `rules` 块，在环境开启期间改变世界的运行方式。`dayLength` 会像 [`time.dayLength`](#time-块) 一样拉长一天；`weather` 把天气固定为 `clear`、`rain` 或 `thunder`；`weatherSpeed` 让该维度的天气来去得更快或更慢，`0` 表示保持现状；`thunderSpeed` 只作用于雷暴之间的平静期，因此 `2` 让雷暴大约多出一倍，`0` 则不会开始任何雷暴，而正在进行的雷暴会照常结束。把它放在每个季节的环境中，可以让每个季节有自己的雷暴频率：覆盖整个维度的季节环境会为该季节设定它，而受 `biomes` 限制的季节环境则不能设定它。没有 `weather.cycle` 时，它会加快主世界的天气，其他维度共用主世界的天气。`difficulty` 在此处替换世界的难度，优先于 `worldDifficulty`；`localDifficulty` 设定局部难度，范围 `0` 到 `6.75`，决定怪物带着盔甲生成或拾取物品的频率。将 `sleep` 设为 `false` 后任何人都无法睡觉，已经睡着的人会醒来；`wakeAt` 设定一夜睡眠结束的时间，只在主世界移动时钟，和原版的跳过一样。`daylight` 决定服务器把太阳的亮度视为多少，范围 `0` 到 `1`：为 `0` 时服务器把白天当作黑夜，因此亡灵不再燃烧，怪物会在地表生成，床可以使用，日光传感器降至夜间输出。若要让床保持关闭，请在同一 `rules` 中将 `sleep` 设为 `false`。玩家看到的天空不变；如需变暗，请使用环境的 `sky` 键。`sleep`、`localDifficulty` 和 `snow` 对 `biomes` 和重叠的处理与天空相同；其余的键作用于整个维度，所以带 `biomes` 的环境若给出这些键，会在日志中记录并忽略该键。在 `precipitation` 为 `false` 的维度中，`weather` 设为 `rain` 或 `thunder` 同样会被记录并忽略。关闭环境会一次性恢复所有内容；天气会在几秒内逐渐恢复。

在 `rules` 中，`snow` 决定环境开启期间雪在哪里积累、水在哪里结冰。`place` 和 `freeze` 各自取四个值之一。`default` 保留维度的 `weather.snow` 或 `weather.freeze` 以及原版的寒冷生物群系判定。`biome` 保留寒冷生物群系判定，但忽略维度 `weather` 块中的 `false`。`any` 让每个生物群系都能积雪或结冰，无论它多温暖，同样忽略那个 `false`。`never` 则禁止。`chill` 会在高度按原版降低温度之后，再按该值降低每个生物群系在积雪和结冰时的温度，因此模组生物群系即使未被列出，也会在冬天降雪。原版在温度低于 0.15 时降雪：平原为 0.8，森林为 0.7，针叶林为 0.25，因此 `chill` 为 0.7 时平原会降雪，而为 0.5 时平原只在高处降雪。之后下落的是雪花而非雨。较大的 `chill` 也会让沙漠和其他干燥生物群系降雪。雪仍只在下雨时积累，水在晴天也会结冰，与原版一致；仍需要露天、方块光照低于 10，并且地面能承载积雪。`whenDry` 开启后，即使不下雨，雪也会在每个玩家周围、游戏对方块进行随机刻的范围内积累，速度大致与下雨时相当。`melt: always` 会在同一范围内、每根立柱的顶部融化 `meltBlocks` 中的方块，不论光照或生物群系如何。雪层每次减少一层，冰会变成水，若维度的 `waterVaporizes` 为 `true` 则直接消失。列表中的其他方块，例如 `minecraft:snow`，会被移除。`meltArea: loaded` 时，融化范围覆盖维度中每个已加载的区块，无论附近有没有玩家，以此取代玩家周围的范围；它绝不会融化与未加载区块相邻的立柱。`meltChance` 决定立柱融化的速度：设为 `1` 时，大致与下雨给它增加一层的频率相同，设为 `16` 时则快十六倍；默认值比 `1` 慢十六倍。`melt: always` 时，`whenDry` 不起任何作用。任何内容都不会保存：环境关闭时，融化会停在当时的状态，已经融化或积累的部分保持不变。

环境还可以带一个 `skyEvents` 列表，在环境开启期间替换该维度的[天空事件](#天空事件)；空列表则会关闭它们。

环境还可以带一个 `raids` 块，在环境开启期间改变维度中的[袭击](08-game-modes.md#袭击)。给出 `every` 后，每个玩家会统计自己在环境开启的地方度过的刻数。计数达到 `every` 时，`start` 中列出的某个袭击会在该玩家身边开始，就像他带着该袭击的 `omen` 一样：在他所处的村庄中，或者在袭击带有 `anywhere` 时在他周围。若袭击无法在那里开始，计数保持满值，时钟每秒再试一次。任何开始的袭击都会把其 `reach` 范围内每个玩家的计数重置为 0，因此 `every` 是两次袭击之间的最短间隔。`waves` 和 `points` 会乘以在该环境下开始的每个袭击的波数和积分，由 `omen` 触发的和由 `/rdplserver raid` 触发的也包括在内。两者都会四舍五入，袭击至少有一波；超出袭击自身列表的末尾后，它的最后一波会再次到来。袭击会保留开始时的波数和积分，即使环境之后关闭也是如此，它们会随袭击一起保存。有 `biomes` 时，时钟按玩家所在位置判断，波数和积分按袭击的中心判断。多个环境重叠的地方，由最后开启的那个决定。没有环境给出 `every` 的地方计数暂停，计数随玩家保存，每个维度一个。

| 键                                                     | 必需               | 值                                         | 默认值                                      | 作用                                                                                                                                                                                                                                                                                              |
| ------------------------------------------------------ | ------------------ | ------------------------------------------ | ------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `environments.<name>`                                  | 否                 | 对象                                       | 无                                          | 一个环境。名称为一个单词，除 `default` 外均可                                                                                                                                                                                                                                                     |
| `environments.<name>.biomes`                           | 否                 | 生物群系名称列表                           | 所有生物群系                                | 生物群系名称，例如 `minecraft:desert`，或 `#TYPE` 表示 Forge 生物群系类型，例如 `#SNOWY`。这样环境只在这些生物群系中生效                                                                                                                                                                          |
| `environments.<name>.layered`                          | 否                 | true 或 false                              | `false`                                     | `true`：环境启用后不占用正在使用的季节或其他全维度环境的位置，而是叠在其上。它省略的键，无论属于 `sky` 或 `ambience`、`growth` 或 `spawning`，还是整个 `mobs`、`loot`、`trades` 或 `raids` 块，都保留下层环境的值。覆盖整个维度或自己的 `biomes`。这类环境的 `rules` 遵循带 `biomes` 的环境的规则 |
| `environments.<name>.fade`                             | 否                 | 刻数的整数，0 到 1200                      | `0`                                         | 环境启用时天空出现、停用时消退所用的刻数（叠加的环境或生物群系环境在玩家看到它开始或结束时渐变）。渐变的是雾的浓度和颜色以及太阳颜色；天空的其他键都一次改变。`0` 全部一次改变                                                                                                                    |
| `environments.<name>.sky`                              | 否                 | 对象                                       | 无                                          | [`sky` 块](#sky-块)中的键，但世界加载时只设定一次的键除外：`hasSkyLight`、`surfaceWorld`、`respawn`、`respawnDimension`、`spawning`、`nether`、`beds`、`waterVaporizes`、`groundLevel`、`movementFactor`、`fixedTime` 和 `ambientLight`                                                           |
| `environments.<name>.ambience`                         | 否                 | 对象                                       | 无                                          | [`ambience` 块](#ambience-块)中的键                                                                                                                                                                                                                                                               |
| `environments.<name>.time.windows`                     | 否                 | 对象列表                                   | 无                                          | 添加在维度自身窗口之前的[时间窗口](#time-块)。此处不能设置其他 `time` 键                                                                                                                                                                                                                          |
| `environments.<name>.spawning`                         | 否                 | 对象                                       | 无                                          | [生成](09-control-2.md#生成)中的速率键和上限键，加上 `weights` 和 `minDistance`                                                                                                                                                                                                                   |
| `environments.<name>.spawning.weights`                 | 否                 | 实体 ID 到倍数的对象                       | 无                                          | 调整该生物在其所在的每个生成列表中的权重；`0` 表示它不会自然生成                                                                                                                                                                                                                                  |
| `environments.<name>.spawning.minDistance`             | 否                 | 数字，0 到 128                             | 原版的 24                                   | 世界生成的生物可以出现在玩家附近的最近距离，以方块计                                                                                                                                                                                                                                              |
| `environments.<name>.growth`                           | 否                 | 对象                                       | 无                                          | `crops`、`saplings`、`mushrooms`、`grass`、`animals` 和 `breeding` 的速度                                                                                                                                                                                                                         |
| `environments.<name>.growth.crops`                     | 否                 | 数字，0 到 100                             | `1`                                         | 农作物生长速度；`0` 表示停止                                                                                                                                                                                                                                                                      |
| `environments.<name>.growth.saplings`                  | 否                 | 数字，0 到 100                             | `1`                                         | 树苗生长速度；`0` 表示停止                                                                                                                                                                                                                                                                        |
| `environments.<name>.growth.mushrooms`                 | 否                 | 数字，0 到 100                             | `1`                                         | 小蘑菇蔓延的速度；`0` 则停止蔓延                                                                                                                                                                                                                                                                  |
| `environments.<name>.growth.grass`                     | 否                 | 数字，0 到 100                             | `1`                                         | 草方块向泥土上蔓延的速度；`0` 则停止。黑暗中的草仍会变回泥土。高草没有自己的生长速度，它只能通过骨粉蔓延，因此由 `grass` 涵盖                                                                                                                                                                     |
| `environments.<name>.growth.animals`                   | 否                 | 数字，0 到 100                             | `1`                                         | 幼年动物长大的速度；`0` 表示一直保持幼年                                                                                                                                                                                                                                                          |
| `environments.<name>.growth.breeding`                  | 否                 | 数字，0 到 100                             | `1`                                         | 繁殖后等待时间流逝的速度；`0` 表示无法繁殖                                                                                                                                                                                                                                                        |
| `environments.<name>.growth.byBlock`                   | 否                 | 方块 ID 或 `#名称` 到数值的对象            | 无                                          | 单个作物或树苗方块，或一组方块的速度，取代 `crops` 或 `saplings`。方块 ID 优先于 `#名称`；两个 `#名称` 都匹配时先写的生效；`#名称` 是矿物词典名称                                                                                                                                                 |
| `environments.<name>.growth.tooltip`                   | 否                 | `"off"`、`"here"`、`"year"`                | `"off"`                                     | 在种子、树苗和作物物品上显示速度：`here` 为持有者所在的环境，`year` 再为每个季节加一行                                                                                                                                                                                                            |
| `environments.<name>.growth.waiver`                    | 否                 | 对象                                       | 无                                          | 植物上方有列出的方块时，替换该植物的生长速度                                                                                                                                                                                                                                                      |
| `environments.<name>.growth.waiver.blocks`             | 有 `waiver` 时必填 | 方块 ID 或 `#名称` 的列表                  | 无                                          | 起作用的方块                                                                                                                                                                                                                                                                                      |
| `environments.<name>.growth.waiver.within`             | 否                 | 1 到 64 的整数                             | `8`                                         | 在植物上方查找多少格                                                                                                                                                                                                                                                                              |
| `environments.<name>.growth.waiver.scale`              | 否                 | 0 到 100 的数                              | `1`                                         | 例外生效时代替使用的速度                                                                                                                                                                                                                                                                          |
| `environments.<name>.growth.waiver.kinds`              | 否                 | `crops`、`saplings` 的列表                 | 两者                                        | 例外涵盖哪些种类                                                                                                                                                                                                                                                                                  |
| `environments.<name>.growth.waiver.clear`              | 否                 | `true` 或 `false`                          | `false`                                     | `true` 要求植物与列出的方块之间没有完全不透明的方块；`false` 无论中间隔着什么都算数                                                                                                                                                                                                               |
| `environments.<name>.growth.sneak`                     | 否                 | 对象                                       | 无                                          | 玩家下蹲时催生附近的植物；以下各键都是可选的                                                                                                                                                                                                                                                      |
| `environments.<name>.growth.sneak.chance`              | 否                 | 大于 0 且至多为 1 的数                     | `0.25`                                      | 每次下蹲时一株植物生长的概率                                                                                                                                                                                                                                                                      |
| `environments.<name>.growth.sneak.radius`              | 否                 | 整数，1 到 16                              | `3`                                         | 玩家左右两侧各延伸的格数                                                                                                                                                                                                                                                                          |
| `environments.<name>.growth.sneak.height`              | 否                 | 整数，0 到 2                               | `1`                                         | 玩家脚部上方和下方延伸的格数                                                                                                                                                                                                                                                                      |
| `environments.<name>.growth.sneak.blocks`              | 否                 | 方块 ID 或 `#名称` 的列表                  | 作物和树苗                                  | 会生长的植物，取代默认范围（`#名称` 为矿物词典名称）                                                                                                                                                                                                                                              |
| `environments.<name>.growth.sneak.except`              | 否                 | 方块 ID 或 `#名称` 的列表                  | 无                                          | 永不生长的方块                                                                                                                                                                                                                                                                                    |
| `environments.<name>.growth.sneak.mode`                | 否                 | `"bonemeal"`、`"tick"`、`"auto"`           | `"bonemeal"`                                | 骨粉生长、随机刻，或能用骨粉时用骨粉、其他情况用随机刻                                                                                                                                                                                                                                            |
| `environments.<name>.growth.sneak.ticks`               | 否                 | 整数，1 到 16                              | `1`                                         | `tick` 和 `auto` 模式下每株植物的随机刻次数                                                                                                                                                                                                                                                       |
| `environments.<name>.growth.sneak.hunger`              | 否                 | 数，0 到 20                                | `0`                                         | 每次生长了东西的下蹲所消耗的饥饿值点数；低于它时下蹲被忽略                                                                                                                                                                                                                                        |
| `environments.<name>.growth.sneak.cooldown`            | 否                 | 整数，4 到 600                             | `10`                                        | 两次计入的下蹲之间的游戏刻数                                                                                                                                                                                                                                                                      |
| `environments.<name>.growth.sneak.most`                | 否                 | 整数，1 到 256                             | `64`                                        | 每次下蹲最多生长的植物数                                                                                                                                                                                                                                                                          |
| `environments.<name>.growth.sneak.particles`           | 否                 | `true` 或 `false`                          | `true`                                      | `true`：生长的植物上显示骨粉火花。`false`：不显示火花                                                                                                                                                                                                                                             |
| `environments.<name>.growth.sneak.sound`               | 否                 | `true` 或 `false`                          | `false`                                     | `true`：生长的植物上播放草的音效（1.12.2 没有骨粉音效）。`false`：不播放声音                                                                                                                                                                                                                      |
| `environments.<name>.growth.sneak.gameModes`           | 否                 | `survival`、`creative`、`adventure` 的列表 | 三者皆是                                    | 计入下蹲的游戏模式                                                                                                                                                                                                                                                                                |
| `environments.<name>.growth.sneak.items`               | 否                 | 物品 ID 或 `#名称` 的列表                  | 无                                          | 仅当任一手中持有匹配物品时下蹲才计入（`#名称` 为物品标签）                                                                                                                                                                                                                                        |
| `environments.<name>.growth.sneak.equipment`           | 否                 | 槽位到物品 ID 或 `#名称` 的对象            | 无                                          | 列出的每个槽位（`head`、`chest`、`legs`、`feet`、`mainhand`、`offhand`）都必须有匹配物品                                                                                                                                                                                                          |
| `environments.<name>.growth.sneak.enchantment`         | 否                 | 附魔 ID                                    | 无                                          | 每件匹配物品都必须带有该附魔                                                                                                                                                                                                                                                                      |
| `environments.<name>.growth.sneak.damage`              | 否                 | 整数，0 到 64                              | `0`                                         | 每生长一株植物，从每件匹配物品上扣除的耐久度                                                                                                                                                                                                                                                      |
| `environments.<name>.growth.sneak.grass`               | 否                 | `true` 或 `false`                          | `false`                                     | `true`：副手持草方块时，范围内的泥土变为草。`false`：不会变化                                                                                                                                                                                                                                     |
| `environments.<name>.growth.sneak.toggle`              | 否                 | `true` 或 `false`                          | `false`                                     | `true`：玩家可以用 `/rdplserver sneak` 为自己开关此效果。`false`：玩家不能开关此效果                                                                                                                                                                                                              |
| `environments.<name>.growth.water`                     | 否                 | 对象                                       | 无                                          | 让作物和树苗需要附近有列出的流体；没有这一项时什么都不会改变                                                                                                                                                                                                                                      |
| `environments.<name>.growth.water.within`              | 否                 | 1 到 16 的整数                             | `4`                                         | 左右方向上查找流体的格数                                                                                                                                                                                                                                                                          |
| `environments.<name>.growth.water.fluids`              | 否                 | 流体 ID 的列表                             | `["minecraft:water"]`                       | 计入的流体，按 Forge 流体名称；流动的水视为水源。没有可用的流体时退回为水                                                                                                                                                                                                                         |
| `environments.<name>.growth.water.kinds`               | 否                 | `crops`、`saplings` 的列表                 | 两者                                        | 哪些种类需要水                                                                                                                                                                                                                                                                                    |
| `environments.<name>.growth.water.blocks`              | 否                 | 方块 ID 或 `#名称` 的列表                  | 作物、茎和树苗                              | 写出后，只有这些方块需要水，取代通常的作物、茎和树苗                                                                                                                                                                                                                                              |
| `environments.<name>.growth.water.except`              | 否                 | 方块 ID 或 `#名称` 的列表                  | 无                                          | 永远不需要水的方块                                                                                                                                                                                                                                                                                |
| `environments.<name>.growth.water.scale`               | 否                 | 0 到 1 的数                                | `0`                                         | 没有找到水时乘以速度；`0` 表示停止生长                                                                                                                                                                                                                                                            |
| `environments.<name>.growth.water.flowing`             | 否                 | `true` 或 `false`                          | `true`                                      | `true`：流动的流体方块也计算在内。`false`：只计算流体的水源方块                                                                                                                                                                                                                                   |
| `environments.<name>.growth.water.height`              | 否                 | 0 到 4 的整数                              | `1`                                         | 植物上下各查找多少层                                                                                                                                                                                                                                                                              |
| `environments.<name>.growth.water.shape`               | 否                 | `"box"`、`"diamond"`                       | `"box"`                                     | `box` 在植物周围查找方形区域，`diamond` 查找菱形区域                                                                                                                                                                                                                                              |
| `environments.<name>.growth.water.farmland`            | 否                 | `true` 或 `false`                          | `false`                                     | `true` 时，植物下方的湿润耕地方块算作水，前提是 `fluids` 中有水。`false`：湿润耕地不计算在内                                                                                                                                                                                                      |
| `environments.<name>.growth.water.rain`                | 否                 | `true` 或 `false`                          | `false`                                     | `true`：落在植物上的雨算作水。`false`：雨不计为水                                                                                                                                                                                                                                                 |
| `environments.<name>.growth.water.bonemeal`            | 否                 | `true` 或 `false`                          | `false`                                     | `true`：对没有水的被覆盖植物使用骨粉会被拒绝，且不消耗骨粉。`false`：照常使用骨粉，并照常消耗                                                                                                                                                                                                     |
| `environments.<name>.growth.water.waiver`              | 否                 | `true` 或 `false`                          | `false`                                     | `true`：环境的 `waiver` 适用于该植物时，取消对水的需求。`false`：水的需求保持不变                                                                                                                                                                                                                 |
| `environments.<name>.growth.water.breaks`              | 否                 | `true` 或 `false`                          | `false`                                     | `true` 时，没有水的被覆盖植物会在游戏下一次选中它生长时脱落，并掉落战利品。`false`：没有水的被覆盖植物保持不变                                                                                                                                                                                    |
| `environments.<name>.mobs`                             | 否                 | 对象或对象列表                             | 无                                          | 环境开启期间改变生物                                                                                                                                                                                                                                                                              |
| `environments.<name>.mobs.entities`                    | 否                 | 实体 ID 或类别的列表                       | `["#monster"]`                              | ID，如 `minecraft:zombie`，或 `#monster`、`#creature`、`#ambient`、`#water_creature` 或 `#skeleton`                                                                                                                                                                                               |
| `environments.<name>.mobs.except`                      | 否                 | 实体 ID 或类别的列表                       | 无                                          | 即使 `entities` 涵盖，本块也不改变的生物                                                                                                                                                                                                                                                          |
| `environments.<name>.mobs.fireImmune`                  | 否                 | `true` 或 `false`                          | `false`                                     | `true`：环境开启期间，生物不会着火                                                                                                                                                                                                                                                                |
| `environments.<name>.mobs.health`                      | 否                 | 大于 0 的数字                              | `1`                                         | 乘以最大生命值                                                                                                                                                                                                                                                                                    |
| `environments.<name>.mobs.damage`                      | 否                 | 0 或更大的数字                             | `1`                                         | 乘以近战攻击伤害                                                                                                                                                                                                                                                                                  |
| `environments.<name>.mobs.speed`                       | 否                 | 0 或更大的数字                             | `1`                                         | 乘以行走速度；`0` 让生物原地不动                                                                                                                                                                                                                                                                  |
| `environments.<name>.mobs.equipment`                   | 否                 | 槽位到物品的对象                           | 无                                          | 槽位为 `mainhand`、`offhand`、`head`、`chest`、`legs`、`feet`；只填充空槽位                                                                                                                                                                                                                       |
| `environments.<name>.mobs.equipment.<slot>.item`       | 是                 | 物品 ID                                    | 无                                          | 给予的物品                                                                                                                                                                                                                                                                                        |
| `environments.<name>.mobs.equipment.<slot>.dropChance` | 否                 | 数字，0 到 1                               | `0.085`                                     | 生物死亡时物品掉落的几率                                                                                                                                                                                                                                                                          |
| `environments.<name>.mobs.effects`                     | 否                 | 对象列表                                   | 无                                          | 环境开启期间生物携带的药水效果                                                                                                                                                                                                                                                                    |
| `environments.<name>.mobs.effects[].potion`            | 是                 | 药水 id                                    | 无                                          | 效果，例如 `minecraft:resistance`                                                                                                                                                                                                                                                                 |
| `environments.<name>.mobs.effects[].amplifier`         | 否                 | 0 到 255 的整数                            | `0`                                         | 效果等级减一                                                                                                                                                                                                                                                                                      |
| `environments.<name>.mobs.effectPool`                  | 否                 | 对象                                       | 无                                          | 环境首次影响到生物时，一次性给每个生物最多一个从 `effects` 中随机选出的效果；与 `effects` 一样，持续时间与环境相同，已有该药水效果的生物保留自己的                                                                                                                                                |
| `environments.<name>.mobs.effectPool.chance`           | 否                 | 0 到 1 的数                                | `1`                                         | 生物从池中获得效果的几率。`0.45` 会让 55% 的生物没有效果                                                                                                                                                                                                                                          |
| `environments.<name>.mobs.effectPool.effects`          | 是                 | 对象列表                                   | 无                                          | 效果池。每个条目接受 `potion`（必填）、`amplifier`（0 到 255，默认 `0`）和 `weight`（从 1 起的整数，默认 `1`）；按权重比例选出一个条目                                                                                                                                                            |
| `environments.<name>.mobs.vanish`                      | 否                 | true 或 false                              | `false`                                     | `true`：环境结束时生物消失，永不消失的生物除外                                                                                                                                                                                                                                                    |
| `environments.<name>.mobs.targets`                     | 否                 | 实体 id 列表                               | 无                                          | 环境开启期间生物会追捕的目标，可以是生物，或 `minecraft:player`                                                                                                                                                                                                                                   |
| `environments.<name>.loot`                             | 否                 | 表 ID 到表 ID 的对象                       | 无                                          | 环境开启期间，把列出的每张表换成给定的表                                                                                                                                                                                                                                                          |
| `environments.<name>.trades`                           | 否                 | 交易列表                                   | 无                                          | 条目格式同[交易](04-crafting-loot-and-trade.md#交易)；列出的职业的村民只提供这些交易，最高到其等级                                                                                                                                                                                                |
| `environments.<name>.trades[].profession`              | 是                 | 职业 ID                                    | 无                                          | `career`、`level`、`buy`、`buySecondary`、`sell`、`maxUses` 的格式同[交易](04-crafting-loot-and-trade.md#交易)                                                                                                                                                                                    |
| `environments.<name>.rules`                            | 否                 | 对象                                       | 无                                          | 环境开启期间的世界规则                                                                                                                                                                                                                                                                            |
| `environments.<name>.rules.dayLength`                  | 否                 | 大于 0 的整数                              | 维度自身的值                                | 一天的长度，仅限整个维度                                                                                                                                                                                                                                                                          |
| `environments.<name>.rules.weather`                    | 否                 | 字符串                                     | 无                                          | 固定为 `clear`、`rain` 或 `thunder`，仅限整个维度                                                                                                                                                                                                                                                 |
| `environments.<name>.rules.weatherSpeed`               | 否                 | 数字，0 到 100                             | `1`                                         | 天气变化的快慢，仅限整个维度                                                                                                                                                                                                                                                                      |
| `environments.<name>.rules.thunderSpeed`               | 否                 | 0 到 100 的数字                            | `1`                                         | 雷暴之间平静期结束的速度；`0` 则不开始任何雷暴；仅作用于整个维度，因此在没有 `biomes` 的季节环境中按季节计算                                                                                                                                                                                      |
| `environments.<name>.rules.difficulty`                 | 否                 | `peaceful`…`hard`                          | 无                                          | 难度，仅限整个维度                                                                                                                                                                                                                                                                                |
| `environments.<name>.rules.localDifficulty`            | 否                 | 数字，0 到 6.75                            | 原版的值                                    | 局部难度                                                                                                                                                                                                                                                                                          |
| `environments.<name>.rules.sleep`                      | 否                 | 布尔值                                     | `true`                                      | `true`：玩家可以睡觉。`false`：任何人都无法睡觉                                                                                                                                                                                                                                                   |
| `environments.<name>.rules.wakeAt`                     | 否                 | 整数，0 到 23999                           | `0`                                         | 睡眠结束的时间，仅限整个维度                                                                                                                                                                                                                                                                      |
| `environments.<name>.rules.gameRules`                  | 否                 | 游戏规则到值的对象                         | 无                                          | 环境开启期间的游戏规则，仅作用于整个维度；管理员保存的 `/gamerule` 更改优先                                                                                                                                                                                                                       |
| `environments.<name>.rules.daylight`                   | 否                 | 0 到 1 的数字                              | `1`                                         | 按服务器判定的太阳亮度进行缩放；`0` 会让生物、床和传感器把白天当作黑夜，仅作用于整个维度                                                                                                                                                                                                          |
| `environments.<name>.rules.rain`                       | 否                 | `default`、`never`、`always`               | `default`                                   | 环境开启期间哪里下雨；跟随 `biomes`。`never`：这里不会下雨。`always`：只要世界在下雨，这里无论什么生物群系都会下雨，且不会变成雪。天气本身不变                                                                                                                                                    |
| `environments.<name>.rules.snow`                       | 否                 | 对象                                       | 无                                          | 环境开启期间的雪和冰；跟随 `biomes`                                                                                                                                                                                                                                                               |
| `environments.<name>.rules.snow.place`                 | 否                 | `default`, `biome`, `any`, `never`         | `default`                                   | 雪在哪里积累：按维度设定、仅按寒冷生物群系判定、每个生物群系、或哪里都不积                                                                                                                                                                                                                        |
| `environments.<name>.rules.snow.freeze`                | 否                 | `default`, `biome`, `any`, `never`         | `default`                                   | 水在哪里结冰，同上                                                                                                                                                                                                                                                                                |
| `environments.<name>.rules.snow.whenDry`               | 否                 | 布尔值                                     | `false`                                     | `true`：即使不下雨，雪也会在玩家周围积累。`false`：雪只在下雨时积累                                                                                                                                                                                                                               |
| `environments.<name>.rules.snow.melt`                  | 否                 | `never`, `always`, `warm`                  | `never`                                     | `always` 会在玩家周围融化 `meltBlocks`，不论光照或生物群系。`warm` 只在计入高度和 `chill` 后温度不低于 0.15 的地方融化，因此高山顶会保留积雪                                                                                                                                                      |
| `environments.<name>.rules.snow.meltChance`            | 否                 | 大于 0、至多 16 的数字                     | `0.0625`                                    | 立柱融化的速度；`1` 为降雨积雪的速率                                                                                                                                                                                                                                                              |
| `environments.<name>.rules.snow.meltArea`              | 否                 | `players`、`loaded`                        | `players`                                   | `players` 在玩家周围融化；`loaded` 在每个已加载的区块中融化                                                                                                                                                                                                                                       |
| `environments.<name>.rules.snow.chill`                 | 否                 | 0 到 2.5 的数字                            | `0`                                         | 降低每个生物群系的温度，使其出现雪和冰，高度的计算方式与原版相同                                                                                                                                                                                                                                  |
| `environments.<name>.rules.snow.meltBlocks`            | 否                 | 方块 ID 列表                               | `["minecraft:snow_layer", "minecraft:ice"]` | 融化的内容：雪层减少一层，冰变成水（有 `waterVaporizes` 时直接消失），其他方块被移除                                                                                                                                                                                                              |
| `environments.<name>.raids`                            | 否                 | 对象                                       | 无                                          | 改变袭击：`every`、`start`、`waves` 和 `points`                                                                                                                                                                                                                                                   |
| `environments.<name>.raids.every`                      | 否                 | 大于 0 的整数                              | 无                                          | 玩家在此度过多少刻后，袭击在其身边开始。需要 `start`                                                                                                                                                                                                                                              |
| `environments.<name>.raids.start`                      | 有 `every` 时是    | 袭击 id 或其列表                           | 无                                          | 时钟发起的袭击，或时钟从中随机选取的袭击列表                                                                                                                                                                                                                                                      |
| `environments.<name>.raids.waves`                      | 否                 | 数字，大于 0，最大 100                     | `1`                                         | 乘以袭击派出的波数                                                                                                                                                                                                                                                                                |
| `environments.<name>.raids.points`                     | 否                 | 数字，0 到 100                             | `1`                                         | 乘以获胜的袭击发放的积分                                                                                                                                                                                                                                                                          |

环境中的任何其他键，或上面列出的 `sky` 键，都会被忽略并在日志中记录错误。用资源包已不再定义的环境保存的世界，会恢复维度自身的外观。

### 季节

*维度*

季节就是环境，`seasons` 按年周期开启和关闭维度的环境。

```json
{
  "seasons": {
    "days": 2,
    "order": ["spring", "summer", ["autumn", "autumnlocal"], "winter"]
  },
  "environments": {
    "spring": { "growth": { "crops": 1.5 } },
    "summer": { "rules": { "weather": "clear" } },
    "autumn": { "sky": { "grassTint": "#E0A040", "foliageTint": "#FF8020" } },
    "autumnlocal": { "biomes": ["plains"], "sky": { "grassTint": "#E0A040", "foliageTint": "#FF0000" } },
    "winter": { "growth": { "crops": 0.0 }, "sky": { "snowColor": "#D8E8FF" } }
  }
}
```

生物群系可以通过 `tracks` 拥有自己的循环，而 `exclude` 可以让某些生物群系不受季节影响：

```json
{
  "seasons": {
    "days": 2,
    "order": ["spring", "summer", "autumn", "winter"],
    "tracks": [
      { "biomes": ["#SANDY", "#JUNGLE", "#MESA", "#SAVANNA"], "days": 4, "order": ["dry", "wet"] }
    ],
    "exclude": ["#OCEAN", "#RIVER", "#MUSHROOM"]
  },
  "environments": {
    "dry": { "growth": { "crops": 0.0, "byBlock": { "minecraft:wheat": 1.0, "minecraft:melon_stem": 1.0 } } },
    "wet": { "growth": { "crops": 1.5 } }
  }
}
```

`order` 的每一项给出一个环境名，或一组一起切换的名称列表，各项轮流生效，每项持续 `days` 天，轮完一圈后重新开始。列表中只能有一个覆盖整个维度的环境，其余的需要 `biomes`，如上面的 `autumnlocal`。`environments` 块必须位于同一个维度文件中。

`start` 是循环向前偏移的整数天数，默认为 `0`：当 `"start": 2` 且 `"days": 2` 时，世界的第 0 天已位于 `order` 的第二个条目中，年度进度也随之偏移。负数则向后偏移。

```json
{
  "seasons": { "days": 2, "start": 2, "order": ["spring", "summer"] }
}
```

`clock` 决定季节以什么为单位计算天数。默认的 `worldTime` 是主世界的时钟，因此移动时间的命令或床也会移动季节。`totalTime` 统计世界已运行的游戏刻，`/time set` 和睡觉都不会改变它。`ownDay` 使用 RDPL 与世界一同保存的独立日计数器，每个维度一个：主世界每过一天它就增加一；`/time set` 或 `/time add` 跨越数天的跳转不会改变它，而睡过的一整夜只计为一天。尚未有计数器的世界会从当前日开始计数。

```json
{
  "seasons": { "days": 2, "clock": "ownDay", "order": ["spring", "summer", "autumn", "winter"] }
}
```

一天等于主世界时钟的 24000 刻，与卡片触发器 `day` 计数的天相同，不管季节设在哪个维度。第 0 天开始第一个季节。无论维度是否已加载，服务器每秒检查一次：季节更替时，它关闭上一个季节的环境，开启下一个季节的环境，并在日志中写下 `Dimension X enters the season 'name' on day N`，名称取该项的第一个名字。它只会改动 `order` 中列出的名称。

使用默认时钟时，移动时间的命令或床也会移动季节，世界加载时进入其所在日对应的季节。使用 ownDay 时，季节由保存的计数器决定，世界加载时也进入该季节。手动切换的环境会保持到下一次季节更替。生物群系环境叠加在维度自身的设置上，而不是季节上，因此需要保留的色调必须在其中重复写出。`rules.weatherSpeed` 只在主世界或带有 `weather.cycle` 的维度中生效。

| 键                        | 必需              | 值                                 | 默认值         | 作用                                                                                               |
| ------------------------- | ----------------- | ---------------------------------- | -------------- | -------------------------------------------------------------------------------------------------- |
| `seasons`                 | 否                | 对象                               | 无             | 按年周期开启和关闭维度的环境                                                                       |
| `seasons.days`            | 有 `seasons` 时是 | 大于 0 的整数                      | 无             | 每个季节持续的天数                                                                                 |
| `seasons.start`           | 否                | 整数                               | 0              | 循环向前偏移的天数；负数则向后偏移                                                                 |
| `seasons.clock`           | 否                | `worldTime`、`totalTime`、`ownDay` | `worldTime`    | 季节以什么计算天数：主世界的时间、世界已运行的游戏刻，或一个保存的独立日计数器                     |
| `seasons.order`           | 有 `seasons` 时是 | 环境名或名称列表组成的列表         | 无             | 季节的先后顺序。列表项会让其中的环境一起切换                                                       |
| `seasons.tracks`          | 否                | 对象列表                           | 无             | 拥有自身循环的生物群系，代替 `order`                                                               |
| `seasons.tracks[].biomes` | 有轨道时必填      | 生物群系名称列表                   | 无             | 生物群系名称，例如 `minecraft:desert`，或表示 Forge 生物群系类型的 `#TYPE`。轨道只覆盖这些生物群系 |
| `seasons.tracks[].days`   | 否                | 大于 0 的整数                      | `seasons.days` | 轨道上每个季节持续的天数                                                                           |
| `seasons.tracks[].order`  | 有轨道时必填      | 环境名称列表，或名称列表的列表     | 无             | 轨道上依次轮换的季节。每个名称都是一个没有 `biomes` 的环境，且没有其他 order 或轨道使用它          |
| `seasons.exclude`         | 否                | 生物群系名称列表                   | 无             | 季节不改变生长速度，也不改变草、树叶和桦树色调的生物群系                                           |
| `seasons.excludeRules`    | 否                | 布尔值                             | `false`        | `true`：季节的 `rules`、`spawning` 和 `raids` 同样不作用于被排除的生物群系。`false`：这些设置生效  |

轨道会为它列出的生物群系提供独立于主 `order` 的循环：轨道的条目轮流出现，每个持续轨道的 `days`，与主循环的变化无关，而轨道环境只覆盖轨道的生物群系。轨道的名称必须是同一维度文件中没有自身 `biomes` 的环境，且不得出现在主 `order` 或其他轨道中。轨道环境只在没有自身设置的地方才不影响维度的其他环境方块：在其生物群系中，它会整体替换该季节的 `growth`、`rules`、`sky` 等设置，因此没有 `rules` 的轨道环境不会在那里带来季节性降雪，而带有 `growth` 的轨道环境会把作物限制为它列出的植物，正如上文的 `byBlock`。当两个环境覆盖同一生物群系时，后开启的那个生效，与天空相同。轨道遵循与 `order` 相同的时钟；季节时钟、传感器、`year` 工具提示和 `season` 卡片设置只读取 `order`。

`exclude` 列出生物群系（按名称，或像 `biomes` 那样用 `#TYPE` 指定）。在这些生物群系中，季节环境不作用于植物生长，也不作用于草、树叶和桦树的着色：无论季节来自其自身、轨道还是生物群系环境，都不会带来生长速度的变化，颜色也只是普通的生物群系颜色。维度自身的着色以及手动切换的环境仍然生效，天空仍照常随季节变化。季节的 `rules`、`spawning` 和 `raids` 块同样照常生效，除非 `excludeRules` 为 `true`：此时被排除的生物群系同样不会从季节中获得这些设置。`exclude` 优先于同一生物群系被轨道指定的情况。

```json
{
  "seasons": { "days": 2, "order": ["spring", "winter"], "exclude": ["#OCEAN"], "excludeRules": true }
}
```

### 季节时钟

*物品*

带有 `seasonClock` 的物品就是季节时钟。它的模型通过两个谓词读取季节，右键会告诉持有者当前是哪个季节、是这个季节的第几天。

`<namespace>/items/*.json`

```json
{
  "seasonClock": { "dimension": "rdpl:overworldlike", "message": true },
  "variants": {
    "clock": {
      "meta": 0,
      "maxSize": 1
    }
  }
}
```

它的模型 `assets/mypack/models/item/season_clock.json` 为四个季节各配一帧：

```json
{
  "parent": "item/generated",
  "textures": { "layer0": "mypack:items/clock_spring" },
  "overrides": [
    { "predicate": { "rdpl:year": 0.25 }, "model": "mypack:item/clock_summer" },
    { "predicate": { "rdpl:year": 0.5 }, "model": "mypack:item/clock_autumn" },
    { "predicate": { "rdpl:year": 0.75 }, "model": "mypack:item/clock_winter" }
  ]
}
```

| 键                      | 必需 | 值            | 默认值           | 作用                                                                                      |
| ----------------------- | ---- | ------------- | ---------------- | ----------------------------------------------------------------------------------------- |
| `seasonClock`           | 否   | `true` 或对象 | 无               | 让物品成为季节时钟。`true` 读取持有者所在的维度                                           |
| `seasonClock.dimension` | 否   | 维度注册名    | 持有者所在的维度 | 显示哪个维度的季节                                                                        |
| `seasonClock.message`   | 否   | 布尔值        | `true`           | `true`：右键会告诉持有者当前季节和这是该季节的第几天。`false`：右键不会告诉持有者任何信息 |

| 谓词          | 值            | 作用                                                                               |
| ------------- | ------------- | ---------------------------------------------------------------------------------- |
| `rdpl:year`   | 0 到 1 的小数 | 一年过去了多少：季节序号加上该季节已过天数的比例，再除以季节数。维度没有季节时为 0 |
| `rdpl:season` | 从 0 起的整数 | 季节序号，`order` 的第一项为 0。可以按季节而不是按比例挑选帧。维度没有季节时为 0   |

覆盖在谓词达到其值时生效，满足条件的最后一项胜出，所以要从小到大排列，和定位指南针用 `angle` 的做法一样。维度没有季节时，消息会这样告诉持有者。

### 季节传感器

*方块*

类型为 `seasonSensor` 的方块会按维度的季节输出红石信号，比较器读到的也是同一个数。它每 100 刻查看一次时钟。

`<namespace>/blocks/*.json`

```json
{
  "type": "seasonSensor",
  "material": "rock",
  "creativeTab": "redstone",
  "seasonSensor": {
    "dimension": "rdpl:overworldlike",
    "output": { "spring": 3, "summer": 6, "autumn": 9, "winter": 12 }
  },
  "variants": { "season_sensor": { "meta": 0, "hardness": 1.0, "resistance": 5 } }
}
```

一个在冬季给出 15、其他季节给出 0 的传感器，是资源包可以为四个季节分别构建的四种之一：

```json
{ "seasonSensor": { "output": { "winter": 15 }, "others": 0 } }
```

它的方块状态 `assets/mypack/blockstates/season_sensor.json` 为 0 到 15 的每个强度各写一项：

```json
{
  "variants": {
    "power=0": { "model": "mypack:season_sensor_0" },
    "power=1": { "model": "mypack:season_sensor_1" },
    "power=15": { "model": "mypack:season_sensor_15" }
  }
}
```

| 键                       | 必需           | 值                              | 默认值             | 作用                                                                                                                                   |
| ------------------------ | -------------- | ------------------------------- | ------------------ | -------------------------------------------------------------------------------------------------------------------------------------- |
| `seasonSensor`           | 使用该类型时是 | 对象                            | 无                 | 按季节输出红石信号的方块                                                                                                               |
| `seasonSensor.dimension` | 否             | 维度注册名                      | 方块自己所在的维度 | 读取哪个维度的季节                                                                                                                     |
| `seasonSensor.output`    | 否             | 对象，季节名对应 1 到 15 的强度 | 在各季节间平均分配 | 每个季节的强度。省略的季节取 `others` 的值；若未设置 `others`，则取 `(序号 + 1) * 15 / 季节数` 向下取整的值，四个季节就是 3、7、11、15 |
| `seasonSensor.others`    | 否             | 0 到 15 的数字                  | 在各季节间平均分配 | 每个未被 `output` 列出的季节的强度。`0` 使传感器只在其列出的季节中开启                                                                 |

强度就是方块状态 `power`，所以方块状态要为它的 16 个值各写一个变种。变种名称必须正好是 `power=0` 到 `power=15`：该方块没有其他属性，因此不需要 `blocks=` 或 `variant=` 部分。维度没有季节时，它保持为 0。`output` 里的季节以其 `order` 条目中第一个环境的名称来称呼。

## Galacticraft 天体

*世界*

`<namespace>/celestial/*.json` 以及 `<namespace>/dimensions/*.json` 的 `galacticraft` 块

安装了 Galacticraft 后，资源包可以把自己的星系、行星、卫星、小行星带和空间站放到 Galacticraft 的星图上，并让资源包维度成为火箭可以飞往的地点。没有 Galacticraft 时这一切都会被跳过：`celestial/` 文件被忽略，带有 `galacticraft` 块的维度不会被注册，日志中会有说明。

天体在地图上的名称来自资源包的语言文件，使用 Galacticraft 所用的键：`solarsystem.<名称>`、`star.<名称>`、`planet.<名称>`、`moon.<名称>`，空间站则是 `satellite.<名称>`。子星系使用 `planet.<名称>`；围绕恒星的小行星带使用 `planet.<名称>`，围绕行星、子星系或卫星的则使用 `moon.<名称>`。银河系使用 `galaxy.<名称>`，显示在银河系列表中和其星系上方。

### 星系与仅地图天体

*Galacticraft 天体*

`<namespace>/celestial/*.json`

这里的文件是一个星系、一个子星系，或一颗位于地图上却无处可降落的行星或卫星。

```json
{
  "kind": "system",
  "name": "ember",
  "galaxy": "milky_way",
  "galaxyImage": "mypack:textures/gui/ember_galaxy.png",
  "requires": ["mypack"],
  "mapPosition": [0.9, -0.5],
  "star": {
    "name": "ember",
    "icon": "galacticraftcore:textures/gui/celestialbodies/sun.png",
    "relativeSize": 1.2
  }
}
```

```json
{
  "kind": "planet",
  "name": "ash",
  "parent": "ember",
  "icon": "galacticraftcore:textures/gui/celestialbodies/mercury.png",
  "relativeSize": 0.5,
  "distance": 1.4,
  "orbitTime": 2.5,
  "ring": "mypack:textures/gui/ash_ring.png",
  "ringSize": 2.5,
  "tier": 3
}
```

```json
{
  "kind": "subsystem",
  "name": "kindle",
  "parent": "ember",
  "relativeSize": 0.6,
  "distance": 2.2,
  "orbitTime": 6,
  "galaxyspace": { "starType": "dwarf", "starColor": "red" }
}
```

```json
{
  "kind": "moon",
  "name": "clinker",
  "parent": "kindle"
}
```

| 键            | 必需     | 值                                      | 默认值       | 作用                                                                                                                |
| ------------- | -------- | --------------------------------------- | ------------ | ------------------------------------------------------------------------------------------------------------------- |
| `kind`        | 是       | `system`、`planet`、`subsystem`、`moon` |              | 该文件创建什么                                                                                                      |
| `galaxy`      | 否       | 字符串，`a-z`、`0-9` 和 `_`             | `milky_way`  | 星系所属的银河系。尚无星系用过的名称会新建一个银河系，拥有自己的地图                                                |
| `galaxyImage` | 否       | 纹理路径                                | 银河系的图片 | 银河系在银河系列表中的图块。由该银河系的第一个星系决定；仅在装有 GalaxySpace 时读取                                 |
| `mapPosition` | 星系必需 | `[x, y]` 或 `[x, y, z]`                 |              | 该星系在银河系地图上的位置。Galacticraft 将该值乘以 500，太阳的外轨道约为 0.33，因此近距离的星系应使用小于 1 的值。 |
| `star`        | 否       | [地图键](#地图键)对象                   |              | 星系的恒星，绘制在中心                                                                                              |
| `requires`    | 否       | 模组 id 或资源包命名空间列表            | 无           | 除非全部存在，否则跳过该文件                                                                                        |

这里的行星、子星系或卫星接受[地图键](#地图键)，其 `tier` 默认值为 `0`。它们在所有星系之后才放到地图上，先是子星系，再是行星，最后是卫星，所以每个天体都可以围绕同一资源包中的天体运行。

装有 GalaxySpace 时，AsmodeusCore 的银河系地图会列出每个含有星系的银河系并在它们之间切换，一次只绘制一个银河系，因此 `mapPosition` 只在其所属银河系内有效。位于火箭出发银河系之外的另一个银河系中的天体需要最高的火箭等级。Galacticraft 自带的地图不能切换银河系：它把所有星系画在一起，不论属于哪个银河系，银河系只显示为星系上方的名称。

卫星或小行星带可以把另一颗卫星指定为 `parent`。它在星系地图上围绕该卫星运行，轨道以该卫星为中心，并在选中该卫星时显示，就像选中行星时显示其卫星一样。被指定的卫星可以来自任何 `celestial/` 文件或维度，顺序不限。

子星系是围绕星系恒星运行的第二颗恒星。Galacticraft 把它当作行星，所以它像行星一样运行，但地图用太阳图标绘制它，它的 `tier` 始终为 `-1`，而且它没有维度，所以火箭无法飞往那里。只有卫星或小行星带可以把它作为 `parent`；这样做的行星或空间站不会放到地图上，日志会说明原因。装有 GalaxySpace 时，AsmodeusCore 的地图把它当作恒星，并在它周围绘制其 `galaxyspace` `starColor` 的光晕。

### 地图键

*Galacticraft 天体*

每个天体，无论是 `celestial/` 文件、星系的 `star` 还是维度的 `galacticraft` 块，都用这些键把自己放到地图上。

`<namespace>/celestial/*.json`

```json
{
  "kind": "planet",
  "name": "ash",
  "parent": "ember",
  "icon": "galacticraftcore:textures/gui/celestialbodies/mercury.png",
  "relativeSize": 0.5,
  "distance": 1.4,
  "scaledDistance": 1.4,
  "orbitTime": 2.5,
  "phaseShift": 1.2,
  "ring": "mypack:textures/gui/ash_ring.png",
  "ringSize": 2.5,
  "ringColor": "19E599",
  "tier": 3
}
```

| 键               | 必需             | 值                     | 默认值                                              | 作用                                                                                                                                                                                                                                                |
| ---------------- | ---------------- | ---------------------- | --------------------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`           | 否               | 字符串                 | 文件名                                              | 天体的名称，其语言键和每个 `parent` 都使用它                                                                                                                                                                                                        |
| `parent`         | 卫星或空间站必需 | 名称                   | 行星、子星系或带为 `sol`                            | 行星或子星系所围绕的星系、卫星所围绕的行星、子星系或卫星、空间站所围绕的行星或卫星，或小行星带所围绕的星系、行星、子星系或卫星                                                                                                                      |
| `icon`           | 否               | 纹理路径               | Galacticraft 的火星、月球、太阳、小行星或空间站图标 | 地图上的图像                                                                                                                                                                                                                                        |
| `relativeSize`   | 否               | 浮点数                 | `1.0`，卫星或空间站为 `0.2667`                      | 它在地图上的大小                                                                                                                                                                                                                                    |
| `distance`       | 否               | 浮点数                 | `1.0`，卫星为 `13`，空间站为 `9`                    | 它的环绕距离有多远                                                                                                                                                                                                                                  |
| `scaledDistance` | 否               | 浮点数                 | `distance`                                          | 对 RDPL 天体而言不会产生任何看得见的变化。Galacticraft 的地图只按 `distance` 放置和排列天体。唯一读取它的是 AsmodeusCore，它用两者之间的差值，在环颜色为其自身标记值之一的天体周围绘制一圈环带，而十六进制的 `ringColor` 永远不可能是这些标记值之一 |
| `orbitTime`      | 否               | 浮点数，单位为年       | `1.0`，卫星为 `100`，空间站为 `20`                  | 在地图上绕轨道一圈需要多久。负值为逆向运行                                                                                                                                                                                                          |
| `phaseShift`     | 否               | 浮点数，单位为弧度     | `0`，空间站错开分布                                 | 它在轨道上的起点。未设置的空间站，起点比围绕同一行星的上一个空间站（包括其卫星的空间站）晚 2.4 弧度，这样没有两个空间站会占同一位置                                                                                                                 |
| `spin`           | 否               | 浮点数，单位为每秒度数 | `0`                                                 | 让图标在地图上绕其中心顺时针旋转，与天空天体的 `spin` 一致。负值则反向旋转。`ring` 不会随之转动                                                                                                                                                     |
| `ring`           | 否               | 纹理路径               | 无                                                  | 仅限行星或卫星。只含光环的图片，倾斜视角、宽大于高，由地图绘制在天体周围，分别位于其后方和前方，与 GalaxySpace 绘制土星的方式相同。烘焙进 `icon` 的光环会把行星挤压进图标的方形里。名称指向该天体的[天空天体](#sky-块)会显示同样的光环              |
| `ringSize`       | 否               | 浮点数                 | `2.5`                                               | 光环宽度，为该天体在地图上宽度的倍数                                                                                                                                                                                                                |
| `ringFront`      | 否               | 字符串                 | `bottom`                                            | `ring` 图片的哪一半从天体前面经过：`bottom`、`top`、`left` 或 `right`，另一半画在天体后面。默认值适合宽大于高的斜置光环；接近竖直、高大于宽的光环取 `left` 或 `right`，这样图片就能完整画出。其他任何值都会记入日志，并改用 `bottom`                |
| `ringColor`      | 否               | 十六进制颜色           | `19E599`                                            | 地图上绘制轨道线时使用的颜色                                                                                                                                                                                                                        |
| `tier`           | 否               | 整数                   | 维度为 `1`，空间站取其父天体的等级，其他为 `0`      | 地图显示它所需的火箭等级。安装 GalaxySpace 时，AsmodeusCore 的地图改为根据距离推算等级，围绕另一颗恒星的天体需要最高等级，除非 `config/AsmodeusCore/core.conf` 中 `enableNewTierSystem` 设为 `false`                                                |

### `galacticraft` 块

*Galacticraft 天体*

`<namespace>/dimensions/*.json`

维度文件中的 `galacticraft` 块会让该维度成为自己的行星或卫星，或者成为[小行星带](#小行星带)或[空间站](#空间站)。块之外的一切，即天空、物理、时间和天气，仍属于该维度，不论有没有 Galacticraft 都以同样方式工作；该块只存放 Galacticraft 读取的内容。

```json
{
  "id": 71,
  "sky": { "skyColor": "3A1A10", "sun": { "size": 18 } },
  "physics": { "gravity": 0.4, "fallDamage": 0.5 },
  "weather": {
    "cycle": { "maxStrength": 0.5 },
    "rain": { "particle": "smoke", "sound": "minecraft:block.lava.extinguish", "volume": 0.04, "interval": 20 }
  },
  "galacticraft": {
    "kind": "planet",
    "name": "cinder",
    "parent": "ember",
    "distance": 0.75,
    "tier": 2,
    "minTier": 2,
    "reachable": true,
    "landing": "balloons",
    "landingHeight": 700,
    "arrival": "departure",
    "exitHeight": 1000,
    "rocketGui": "mypack:textures/gui/cinder_rocket_gui.png",
    "checklist": ["equip_oxygen_suit", "thermal_padding"],
    "atmosphere": {
      "gases": ["CO2", "NITROGEN"],
      "breathable": false,
      "corrosive": true,
      "temperature": 3.0,
      "wind": 0.3,
      "density": 0.4
    },
    "meteorFrequency": 10,
    "fuelMultiplier": 0.9,
    "soundReduction": 2.5,
    "solarEnergy": 1.6,
    "netherPortals": false,
    "dungeon": { "spacing": 704, "chest": "mypack:chests/cinder_dungeon" }
  }
}
```

该块接受[地图键](#地图键)，另外还有：

| 键                | 必需 | 值                                       | 默认值                    | 作用                                                                                                                           |
| ----------------- | ---- | ---------------------------------------- | ------------------------- | ------------------------------------------------------------------------------------------------------------------------------ |
| `kind`            | 否   | `planet`、`moon`、`asteroids`、`station` | `planet`                  | 该维度是什么                                                                                                                   |
| `reachable`       | 否   | 布尔值                                   | `true`                    | `true`：火箭能够到达。`false`：它在地图上，但没有火箭前往                                                                      |
| `minTier`         | 否   | 整数                                     | `tier`                    | 允许降落的最低火箭等级                                                                                                         |
| `landing`         | 否   | `lander`、`parachute`、`balloons`        | `lander`                  | 玩家如何降落。`balloons` 需要 Galacticraft Planets，没有它时就是着陆器。Galacticraft 的 `disableLander` 会强制使用 `parachute` |
| `landingHeight`   | 否   | 浮点数                                   | `900`，降落伞为 `250`     | 玩家抵达时所处的高度                                                                                                           |
| `arrival`         | 否   | `departure`、`spawn`                     | `departure`               | 降落在火箭起飞位置的上方，还是该维度出生点的上方                                                                               |
| `exitHeight`      | 否   | 浮点数                                   | `-1`                      | 离开该维度的火箭在多高处离开此维度。大于 `0` 时设定该高度；`-1` 沿用标准值 `1200`，在 Rubic 世界中则是上限高度加 `944`         |
| `rocketGui`       | 否   | 纹理路径                                 | Galacticraft 的主世界界面 | 飞行界面                                                                                                                       |
| `checklist`       | 否   | 字符串列表                               | 无                        | 发射前显示的 Galacticraft 检查清单键                                                                                           |
| `meteorFrequency` | 否   | 浮点数                                   | 取自 `density`            | 流星坠落得有多稀少，每名玩家附近大约每隔此数乘以 750 刻一次。`0` 使其停止                                                      |
| `fuelMultiplier`  | 否   | 浮点数                                   | `1.0`                     | 从这里出发的火箭消耗的燃料                                                                                                     |
| `soundReduction`  | 否   | 浮点数                                   | 取自 `density`            | 这里的空气中声音减弱多少                                                                                                       |
| `solarEnergy`     | 否   | 浮点数                                   | `1.0`                     | 太阳能板在这里的输出                                                                                                           |
| `netherPortals`   | 否   | 布尔值                                   | `false`                   | `true`：下界传送门能在这里点燃。`false`：不能点燃                                                                              |

| `atmosphere` 键 | 必需 | 值                                                                                    | 默认值                         | 作用                                                                  |
| --------------- | ---- | ------------------------------------------------------------------------------------- | ------------------------------ | --------------------------------------------------------------------- |
| `gases`         | 否   | `NITROGEN`、`OXYGEN`、`CO2`、`WATER`、`METHANE`、`HYDROGEN`、`HELIUM`、`ARGON` 的列表 | 无                             | 空气成分。没有则为真空，而火焰需要 `OXYGEN`                           |
| `breathable`    | 否   | 布尔值                                                                                | 有氧气且无 CO2                 | `true`：玩家无需太空服即可呼吸。`false`：需要太空服                   |
| `corrosive`     | 否   | 布尔值                                                                                | `false`                        | `true`：没有护盾控制器时会腐蚀护甲。`false`：不腐蚀护甲               |
| `temperature`   | 否   | 浮点数                                                                                | `0`                            | Galacticraft 的热等级。低于 0 为寒冷，高于 0 为炎热；由保温衬垫来应对 |
| `wind`          | 否   | 浮点数                                                                                | 有气体时为 `1.0`，没有时为 `0` | 使旗帜飘动并驱动风力发电                                              |
| `density`       | 否   | 浮点数                                                                                | `1.0`                          | 空气有多稠密。它决定流星和声音的默认值                                |

| `dungeon` 键 | 必需 | 值               | 默认值 | 作用                                      |
| ------------ | ---- | ---------------- | ------ | ----------------------------------------- |
| `spacing`    | 否   | 整数，单位为方块 | `0`    | Galacticraft 地牢之间的距离。`0` 表示没有 |
| `chest`      | 否   | 战利品表         | 无     | 它们箱子中的战利品                        |

Galacticraft 只在它自己的地形中建造地牢，所以 `dungeon` 只在有东西运行 Galacticraft 的地牢生成器的地方才有意义；RDPL 地形不会。

行星上的雨看起来和听起来如何，由该维度自己的 [`weather.rain`](#weather-块) 块决定，如上面的示例所示。

**由谁注册维度。** 可到达天体的维度由 Galacticraft 注册，所以火箭和多人游戏客户端能看到它；带有 `reachable: false` 的则由 RDPL 注册。如果天体无法被放置，原因是其父天体未知或名称已被占用，则该维度不会被注册，日志中会说明原因。

### 小行星带

*Galacticraft 天体*

`<namespace>/dimensions/*.json`

`galacticraft` 块带有 `kind: "asteroids"` 的维度是小行星带：即 Galacticraft 自己的小行星场，生成在空旷的虚空中。它需要 Galacticraft Planets，以及类型为 `void` 的 `terrain`；缺少任何一项，该维度都不会被注册，日志中会说明原因。

```json
{
  "id": 73,
  "terrain": { "type": "void" },
  "sky": {
    "skyColor": "000000",
    "fogColor": "000000",
    "starBrightness": 1.0,
    "renderClouds": false,
    "sunriseColors": false,
    "sun": { "size": 6 }
  },
  "physics": { "gravity": 0.1 },
  "time": { "dayLength": 24000 },
  "galacticraft": {
    "kind": "asteroids",
    "name": "slag",
    "parent": "ember",
    "distance": 1.75,
    "tier": 3,
    "landing": "lander",
    "landingHeight": 500,
    "arrival": "spawn",
    "dungeon": { "spacing": 704, "chest": "mypack:chests/slag_dungeon" },
    "beltWidth": 0.15
  }
}
```

小行星带的 `parent` 是一个星系、一颗行星、一个子星系或一颗卫星。围绕星系时，它在地图上与行星一样，围绕行星、子星系或卫星时则与卫星一样。它接受 [`galacticraft` 块](#galacticraft-块)的所有键，下面这些除外，小行星带会忽略它们：

| 键              | 在小行星带中                                                           |
| --------------- | ---------------------------------------------------------------------- |
| `landing`       | 玩家在最近的小行星上的进入舱中抵达，与 Galacticraft 自己的小行星带相同 |
| `landingHeight` | 进入舱自行决定高度                                                     |
| `arrival`       | 进入舱挑选小行星                                                       |
| `dungeon`       | 资源包的小行星带没有废弃基地                                           |

小行星带还有一个自己的键，Galacticraft 的地图和 AsmodeusCore 的地图都会绘制它：

| 键          | 必需 | 值     | 默认值 | 作用                                                                                                                                                                                                                                 |
| ----------- | ---- | ------ | ------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `beltWidth` | 否   | 浮点数 | `0`    | 小行星带区域在地图上绘制的宽度，单位与 `distance` 相同，以其轨道为中心，边线和填充使用 `ringColor`。`0` 只绘制普通的轨道线。Galacticraft 自己的小行星带绘制宽度为其距离的 0.08 倍。AsmodeusCore 的地图只在开启区域显示时才显示该区域 |

天空、重力、时间和天气是该维度自己的键，与任何资源包行星一样。其中五项在小行星带中的默认值不同，以与 Galacticraft 自己的保持一致：

| 键                                   | 未设置时                                                                   |
| ------------------------------------ | -------------------------------------------------------------------------- |
| `sky.fogColor`                       | `000000`，所以雾和地平线是黑色的                                           |
| `sky.renderClouds`                   | `false`                                                                    |
| `sky.sunriseColors`                  | `false`，小行星带没有日落                                                  |
| `sky.sun`、`sky.bodies`、`sky.stars` | 绘制 Galacticraft 自己的小行星天空：一颗小小的白色太阳，没有月亮，星空密集 |
| `time.dayLength`                     | 没有白天：太阳静止在地平线上，永远是白天                                   |

设置 `sun`、`bodies` 或 `stars` 中的任何一个，就会改为绘制资源包的天空，而 `sky.renderSky` 设为 `false` 时仍然什么都不绘制。设置 `time.dayLength`（即使设为 `24000`）或 `sky.fixedTime`，会让小行星带拥有自己的昼夜。

### 空间站

*Galacticraft 天体*

`<namespace>/dimensions/*.json`

`galacticraft` 块带有 `kind: "station"` 的维度文件，允许玩家通过 Galacticraft 自己的地图按钮和它自己的轨道维度，在火箭可到达的任意行星或卫星（包括其他模组的）的轨道上建造空间站，前提是它还没有自己的空间站。该文件是空间站的种类，而不是某一个空间站：玩家建造的每个空间站都是一个独立的维度，由 Galacticraft 创建并保管。

```json
{
  "id": 80,
  "sky": {
    "skyColor": "000000",
    "starBrightness": 1.0,
    "renderSky": true,
    "renderClouds": true,
    "renderWeather": true,
    "sun": { "size": 12 }
  },
  "time": { "dayLength": 12000 },
  "galacticraft": {
    "kind": "station",
    "name": "cinder_station",
    "parent": "cinder",
    "tier": 2,
    "checklist": ["equip_oxygen_suit", "equip_parachute"],
    "showName": true,
    "recipe": {
      "ingotTin": 32,
      "ingotIron": 24,
      "minecraft:wool:14": 8
    }
  }
}
```

| 键          | 必需 | 值               | 默认值                        | 作用                                                                                                                                                                                                                                     |
| ----------- | ---- | ---------------- | ----------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `kind`      | 是   | `station`        |                               | 使该文件成为空间站                                                                                                                                                                                                                       |
| `parent`    | 是   | 名称             |                               | 它所围绕的行星或卫星：任何可到达、且没有自己空间站的天体，包括其他模组的。卫星的空间站在地图上围绕该卫星运行，并在选中该卫星时显示                                                                                                       |
| `tier`      | 否   | 整数             | 父天体的等级                  | 能到达该空间站的火箭等级                                                                                                                                                                                                                 |
| `showName`  | 否   | 布尔值           | `false`                       | `true`：地图在 Galacticraft 写 `Station: <owner>` 的位置，把每个空间站列在该文件的 `name` 之下；所有者那一行保留。被所有者重命名的空间站保留所有者的名称。`false`：地图只显示 Galacticraft 的 `Station: <owner>` 行，不加该文件的 `name` |
| `recipe`    | 否   | 材料到数量的对象 | Galacticraft 自己的空间站配方 | 建造一个需要什么。材料是矿物词典名称、`modid:item` 或 `modid:item:meta`                                                                                                                                                                  |
| `checklist` | 否   | 字符串列表       | 无                            | 发射前显示的 Galacticraft 检查清单键                                                                                                                                                                                                     |

其他[地图键](#地图键)用于把空间站放到地图上。`galacticraft` 块中的其他内容都不适用：空间站使用 Galacticraft 自己的空间站空气、重力和抵达方式。

除 `physics` 外，空间站在方块之外只读取这些维度键，别无其他：

| 键                                                              | 未设置时                                  |
| --------------------------------------------------------------- | ----------------------------------------- |
| `id`                                                            | 必需。空间站占用这个 id 和下一个 id       |
| `sky.skyColor`、`sky.fogColor`                                  | Galacticraft 的轨道颜色                   |
| `sky.starBrightness`                                            | Galacticraft 的轨道星星                   |
| `sky.sun`、`sky.bodies`、`sky.stars`                            | Galacticraft 的轨道天空，下方是它的父天体 |
| `sky.renderSky`、`sky.renderClouds`、`sky.renderWeather`        | `true`                                    |
| `time.dayLength`                                                | `24000`                                   |
| `physics.gravity`, `physics.fallDamage`, `physics.arrowGravity` | 应用于该文件中的每个空间站，见下文        |

`physics` 行是“别无其他”的唯一例外：物理代码通过空间站所在的文件查找其维度，因此由该文件建造的每个空间站都会获得其 `physics` 值。

**Id。** `id` 和 `id + 1` 是维度类型 id，而不是空间站的维度；两者都必须空闲。每个建成的空间站在建造的那一刻获得下一个空闲的维度 id，Galacticraft 会把该 id、所有者和空间站的名称保存在世界存档中，所以重启后空间站仍在同一个 id 上。它的存档文件夹由 Galacticraft 决定，为 `DIM_SPACESTATION<id>`。

**每个天体一种空间站。** 已经有空间站的行星或卫星，无论来自另一个资源包还是另一个模组，都保留原来的空间站：第二个不会被注册，日志中会有说明。

### GalaxySpace 与 ExtraPlanets

*Galacticraft 天体*

`<namespace>/celestial/*.json` 以及 `<namespace>/dimensions/*.json` 的 `galacticraft` 块

两个 Galacticraft 附属模组会读取比 Galacticraft 更多的天体信息。`galaxyspace` 对象可以写在 `celestial/` 的行星或卫星、星系的 `star` 或维度的 `galacticraft` 块中，安装了 GalaxySpace 时生效。`extraplanets` 对象只能写在维度的 `galacticraft` 块中，安装了 ExtraPlanets 时生效。没有对应的附属模组时，其对象不起作用，日志会为该天体说明一次，而天体仍作为普通的 Galacticraft 天体创建。行星可以围绕 GalaxySpace 的星系运行，例如 `tauceti`、`barnards`、`acentauri` 或 `proxima`，无论有没有这些对象。

```json
{
  "id": 72,
  "physics": { "gravity": 0.7 },
  "time": { "dayLength": 48000 },
  "galacticraft": {
    "name": "frost",
    "parent": "tauceti",
    "distance": 1.4,
    "tier": 5,
    "atmosphere": { "gases": ["NITROGEN", "METHANE"], "temperature": -2.5 },
    "galaxyspace": {
      "pressure": 30,
      "radiation": true,
      "class": "iceworld",
      "orbitEccentricity": [1.2, 0.9],
      "orbitOffset": [0.5, 0],
      "thermalVariation": 0.4,
      "solarWind": 0.8,
      "weather": "frozen_storm",
      "weatherFrequency": 2.0,
      "freezeBlocks": false
    },
    "extraplanets": {
      "pressure": 40,
      "radiation": 12,
      "temperatureDay": -60,
      "temperatureNight": -80,
      "lander": "general"
    }
  }
}
```

```json
{
  "kind": "system",
  "name": "ember",
  "mapPosition": [0.9, -0.5],
  "star": {
    "name": "ember",
    "galaxyspace": { "starType": "subgiant", "starColor": "orange", "auraColor": "#FF7A30", "habitableZone": [1.2, 0.6] }
  }
}
```

维度的 `gravity` 和 `dayLength` 同时也是 GalaxySpace 为该天体显示和使用的值；它们不需要专门的键。

| `galaxyspace` 键    | 必需 | 值                                                                                               | 默认值         | 作用                                                                                                                                        |
| ------------------- | ---- | ------------------------------------------------------------------------------------------------ | -------------- | ------------------------------------------------------------------------------------------------------------------------------------------- |
| `pressure`          | 否   | 浮点数                                                                                           | `0`            | 气压。高于 `10` 会导致反胃，高于 `25` 会导致缓慢，高于 `35` 会导致失明，高于 `45` 会造成伤害，除非 GalaxySpace 的护甲或其配置阻止了这些效果 |
| `radiation`         | 否   | 布尔值                                                                                           | `false`        | `true`：玩家在开阔天空下的日光中会累积太阳辐射，除非护甲能屏蔽。`false`：不累积太阳辐射                                                     |
| `class`             | 否   | `selena`、`desert`、`terra`、`oceanide`、`gasgiant`、`icegiant`、`asteroid`、`titan`、`iceworld` | 无             | GalaxySpace 地图和指南书中显示的行星类别                                                                                                    |
| `orbitEccentricity` | 否   | `[x, y]`                                                                                         | `[0, 0]`       | 沿每个轴拉伸 GalaxySpace 地图绘制的轨道。`0` 或更小则使该轴保持圆形                                                                         |
| `orbitOffset`       | 否   | `[x, y]`                                                                                         | `[0, 0]`       | 移动该轨道的中心                                                                                                                            |
| `freezeBlocks`      | 否   | 布尔值                                                                                           | `true`         | `true`：放置在密封空气之外的 GalaxySpace 液态甲烷和氦氢，在强热下变成火，在强寒下消失；水从不改变。`false`：这些流体不改变                  |
| `thermalVariation`  | 否   | 浮点数                                                                                           | `0`            | 热等级在正午与午夜之间摆动多大，按 `atmosphere.temperature` 的比例计算，当它为 `0` 时则直接摆动这个数值。需要 GalaxySpace 的高级热系统      |
| `solarWind`         | 否   | 浮点数                                                                                           | 恒星大小的平方 | GalaxySpace 太阳风板在这里的输出                                                                                                            |
| `weather`           | 否   | `dust_storm`、`frozen_storm`、`lightning_storm`、`meteoric_rain`                                 | 无             | 时来时去的风暴。沙尘暴会伤害站在开阔天空下的任何人，流星雨会落下流星，雷暴会落雷                                                            |
| `weatherFrequency`  | 否   | 浮点数                                                                                           | `1`            | 雷暴的稀有度：每 (数值 × 100) 次检查约落雷一次，数值越大越稀有；低于 0.01 则不会发生。仅当 `weather` 为 `LIGHTNING_STORM` 时生效            |
| `starType`          | 否   | `subdwarf`、`dwarf`、`subgiant`、`giant`、`supergiant`、`hypergiant`、`blackhole`                | 无             | 恒星的类型，显示在 GalaxySpace 地图上                                                                                                       |
| `starColor`         | 否   | `brown`、`red`、`orange`、`yellow`、`white`、`lightblue`、`blue`，或 `M1` 到 `O3` 的类别         | 无             | 恒星的颜色类别，显示在 GalaxySpace 地图上                                                                                                   |
| `auraColor`         | 否   | 十六进制颜色                                                                                     | 同 `starColor` | 恒星在 GalaxySpace 地图上的光晕颜色，取代 `starColor` 给出的颜色                                                                            |
| `habitableZone`     | 否   | `[distance, width]`                                                                              | `[0, 0]`       | GalaxySpace 地图标记为宜居的恒星周围区带                                                                                                    |

`starType`、`starColor`、`auraColor` 和 `habitableZone` 只在星系的 `star` 或子星系中读取，`orbitEccentricity` 和 `orbitOffset` 也在子星系中读取；其余的只在行星或卫星中读取。GalaxySpace 按行星绘制它的风暴，所以资源包的风暴会起作用，但不会显示它自己的天空。

| `extraplanets` 键  | 必需 | 值                                                             | 默认值                              | 作用                                                                                                         |
| ------------------ | ---- | -------------------------------------------------------------- | ----------------------------------- | ------------------------------------------------------------------------------------------------------------ |
| `pressure`         | 否   | 整数，`0` 到 `100`                                             | 无                                  | ExtraPlanets 的气压。大于 `0` 时，会伤害没有 ExtraPlanets 太空服的玩家，并显示在其 HUD 上                    |
| `radiation`        | 否   | 整数，`0` 到 `100`                                             | ExtraPlanets 对其他附属模组的默认值 | ExtraPlanets 的辐射，在其太空服等级无法防护的玩家身上累积                                                    |
| `temperatureDay`   | 否   | 浮点数                                                         | `atmosphere.temperature`            | 白天的热等级，采用 ExtraPlanets 的刻度，大约从 `-140` 到 `100`。需要 ExtraPlanets 的 3 级和 4 级保温衬垫选项 |
| `temperatureNight` | 否   | 浮点数                                                         | `temperatureDay`                    | 夜间的热等级                                                                                                 |
| `lander`           | 否   | `general`、`jupiter`、`saturn`、`mercury`、`neptune`、`uranus` | Galacticraft 的着陆器               | 在 `landing` 为 `lander` 时，玩家乘坐降落的 ExtraPlanets 着陆器                                              |

### 修改其他模组的天体

*Galacticraft 天体*

`<namespace>/celestial/*.json`

`kind` 为 `override` 的文件不是新增天体，而是修改 Galacticraft 或其他模组已经注册的天体在地图上的外观。它在所有模组加载完毕后才应用，因此也能作用于较晚完成设置的 Galacticraft 自带行星。没有 Galacticraft 时，该文件会被跳过。

```json
{
  "kind": "override",
  "body": "star.sol",
  "requires": ["galaxyspace"],
  "icon": "mypack:textures/gui/celestialbodies/sun.png",
  "galaxyspace": { "starType": "giant", "starColor": "orange", "auraColor": "#FF7A30" }
}
```

```json
{
  "kind": "override",
  "body": "planet.saturn",
  "ring": "mypack:textures/gui/saturn_ring.png",
  "ringSize": 3
}
```

| 键            | 必需 | 值                             | 默认值               | 作用                                                                                                                                  |
| ------------- | ---- | ------------------------------ | -------------------- | ------------------------------------------------------------------------------------------------------------------------------------- |
| `kind`        | 是   | `override`                     |                      | 使该文件成为对已有天体的修改                                                                                                          |
| `body`        | 是   | 翻译键                         |                      | 要修改的天体，采用 Galacticraft 的键格式，例如 `star.sol` 或 `planet.saturn`                                                          |
| `icon`        | 否   | 纹理路径                       | 天体自带的           | 地图上的图片                                                                                                                          |
| `ring`        | 否   | 纹理路径                       | 天体自带的（如果有） | 仅限行星或卫星。只含光环的图片，格式与地图的 `ring` 键相同。它会取代天体已有的任何光环                                                |
| `ringSize`    | 否   | 浮点数                         | `2.5`                | 光环的宽度，为天体在地图上宽度的倍数                                                                                                  |
| `ringFront`   | 否   | 字符串                         | `bottom`             | `ring` 图片的哪一半从天体前面经过，与地图键 `ringFront` 相同                                                                          |
| `galaxyspace` | 否   | 对象                           |                      | `starType`、`starColor` 和 `auraColor`，读取方式与 [GalaxySpace 与 ExtraPlanets](#galaxyspace-与-extraplanets) 相同。需要 GalaxySpace |
| `requires`    | 否   | 模组 ID 或资源包命名空间的列表 | 无                   | 除非全部存在，否则跳过该文件                                                                                                          |

`body` 是天体名称的键：系统主恒星为 `star.<name>`，其余为 `planet.<name>`、`moon.<name>` 或 `satellite.<name>`。Galacticraft 自带的天体是 `star.sol`、`planet.overworld`、`planet.mercury`、`planet.venus`、`planet.mars`、`planet.jupiter`、`planet.saturn`、`planet.uranus`、`planet.neptune`、`planet.asteroids`（Asteroids 模块）、`moon.moon` 和 `satellite.spacestation.overworld`。不区分大小写，因此 `planet.saturn` 也会匹配 ExtraPlanets 的 `Saturn`。每个带有该键的天体都会被修改，没有匹配任何天体的键会记录为错误。恒星的 `starType` 和 `starColor` 只替换这两个值，GalaxySpace 为它保存的其余内容（例如宜居带）保持不变。

天体的名称和信息面板的文字不在这里设置。它们来自 lang 键 `<type>.<name>` 和 `gui.message.<name>.<line>.<0 or 1>.name`，其中 line 是 `daynightcycle`、`surfacegravity`、`surfacecomposition`、`atmosphere` 或 `meansurfacetemp`。资源包中的 lang 文件会像覆盖其他内容一样覆盖它们。与 `body` 不同，lang 键会保留模组注册该天体时使用的大小写：ExtraPlanets 的水星是 `planet.Mercury`。

各处显示的内容：

| 修改   | Galacticraft 地图 | GalaxySpace 地图                | ExtraPlanets 地图                |
| ------ | ----------------- | ------------------------------- | -------------------------------- |
| `icon` | 是                | 是，星系列表读取主恒星的图标    | 是                               |
| 光晕   | 否                | 是                              | 否                               |
| 光环   | 是                | 是，取代 GalaxySpace 绘制的光环 | 是，取代 ExtraPlanets 绘制的光环 |

override 有几样东西不会改动：GalaxySpace 和 ExtraPlanets 地图上天体的描述（它们根据自己的数据推算）、始终不可见的黑洞光晕，以及轨道线的颜色。光环不能被移除，只能被替换。玩家在其他模组的维度内看到的天空由该模组绘制，因此只有与该模组自身纹理资源路径相同的资源包文件才能影响它。

[目录](../../HOWTO.md#简体中文) · [← 上一页](05-creatures-and-hazards-2.md) · [下一页 →](06-the-world-2.md)
