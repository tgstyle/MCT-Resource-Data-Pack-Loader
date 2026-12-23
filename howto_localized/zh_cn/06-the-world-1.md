[目录](../../HOWTO.md#简体中文) · [← 上一页](05-creatures-and-hazards.md) · [下一页 →](06-the-world-2.md)

# 世界

## 世界模板

*世界*

`<namespace>/worldtemplates/*.json`

文件的路径就是模板的名称，配置选项 `worldTemplate` 可以指名它以直接选用。

将一个世界的形态汇集到一个文件中，这样资源包可以一次性提供整个世界。

```json
{
  "name": "Ruby World",
  "default": "void",
  "dimensions": ["minecraft:overworld"],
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
  "roles": { "ocean": "mypack:ruby_ocean" },
  "requires": ["mypack"]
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

| 键           | 必需 | 值                                               | 默认值   | 作用                                                                                                                                                                                                                                                                                                                                                                                                                 |
| ------------ | ---- | ------------------------------------------------ | -------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`       | 否   | 字符串                                           | 文件名   | 显示在日志和报告中                                                                                                                                                                                                                                                                                                                                                                                                   |
| `default`    | 否   | 生物群系名称或 `void`                            | `void`   | 填充被屏蔽移除的生物群系的内容。`void` 会留下虚空生物群系。未注册的生物群系会被记入日志，并改用虚空。`fallback` 是同一个键的另一个名字                                                                                                                                                                                                                                                                               |
| `roles`      | 否   | 角色到生物群系的对象                             | 无       | 充当特定角色的生物群系：`ocean`、`river`、`beach`、`mushroom`、`swamp`、`hills`、`mountain`、`jungle`、`forest`、`savanna`、`sandy`、`mesa`、`snowy`、`wasteland`、`plains` 和 `water`，无论文件中按什么顺序书写，都按此顺序检查，因此一个既是海洋又是雪地的被屏蔽生物群系会采用海洋角色。指名 `void` 或未注册生物群系的角色会落到下一个。角色只在模板的 `dimensions` 中生效；在其他地方，被屏蔽的生物群系会变成虚空 |
| `structures` | 否   | [结构名称](11-reference.md#值列表)到布尔值的对象 | 无       | 原版结构：`true` 让每个结构保持开启，`false` 则将其关闭                                                                                                                                                                                                                                                                                                                                                              |
| `settings`   | 否   | 对象                                             | 无       | 模板给本模组的设置项，例如 `oreWhitelist` 或 `pregenOnNewWorld`。`pregenRuns` 在预生成完成时运行，`resetRuns` 在重置时运行。两者各接受一个函数 ID，或含 `runs`、`script` 或 `scriptFile`、`args` 和 `include` 的对象，这些键均为可选。先运行函数，再运行脚本，写法见[任意定义中的脚本](09-control-1.md#任意定义中的脚本)；脚本失败会记录到日志，且不产生任何改变                                                     |
| `dimensions` | 否   | 维度 id 列表                                     | 每个维度 | 它适用于哪些维度                                                                                                                                                                                                                                                                                                                                                                                                     |
| `requires`   | 否   | 模组 id 或资源包命名空间列表                     | 无       | 除非全部存在，否则跳过该模板                                                                                                                                                                                                                                                                                                                                                                                         |

放在 `settings` 中的设置项只存在于那里：配置中没有对应的键。

哪个模板生效由 `worldTemplate` 配置选项决定。保持 `auto` 时，提供模板的最高优先级资源包胜出，遵循与其他一切相同的顺序；当不止一个资源包提供模板时，日志会列出它们全部以及生效的那一个，因为其余的都不起作用，连其设置也一样。在那里指名一个模板即可直接选用。内置了五个，可以这样指名：`void`、`vanilla`（海洋、河流、海滩、蘑菇岛、沼泽和丘陵保持为游戏自己的，其他各处为平原）、`ocean`（保留河流和海滩，其他各处为海洋）、`plains` 和 `desert`。`auto` 绝不会选用内置模板。

**同一个生物群系可以有不同的建法。** `settings` 内的 `biomes` 对象为指定的生物群系保存它自己的村庄设置，因此沙漠村庄铺砂岩街道，而平原村庄铺混凝土，两者无需分成不同的资源包。可以用生物群系 id 指名，如 `minecraft:desert`，也可以用本模组映射到生物群系标签的类型词之一（`sandy`、`snowy`、`desert`、`forest`、`jungle`、`mountain`、`ocean`、`swamp`、`hot`、`cold` 等等），或写出完整的标签，`#minecraft:is_forest`；精确 id 先于类型被检查，因此可以为某一个生物群系覆盖一条通用规则。凡是某一节中未指名的内容，都回落到其上方的普通设置。

```json
{
  "settings": {
    "villagePathBlock": "minecraft:black_concrete",
    "villageSubwayTunnelBlock": "minecraft:stone_bricks",
    "biomes": {
      "sandy": {
        "villagePathBlock": "minecraft:cut_sandstone",
        "villageSubwayTunnelBlock": "minecraft:sandstone"
      },
      "minecraft:snowy_plains": {
        "villageSubwayTunnelBlock": "minecraft:packed_ice"
      }
    }
  }
}
```

道路、桥梁、铁路、地铁、车站和下水道所用的每一个方块设置都支持这种写法，加权混合的语法在节内的用法与在节外相同。生物群系在建造每个部件时读取，而且地面每次变换生物群系的地方，方块都会重新取用，因此延伸出沙漠的道路或铁路会在边界处当场更换材料。世界加载时的一行日志会说明资源包提供了多少个节并列出其名称，开启调试后，每个生物群系还会说明它采用了哪一节，或者说它没有采用任何一节以及它本会响应什么。

## 游戏规则

*世界*

`<namespace>/gamerules/*.json`

文件名由你自己选择，只读取该文件夹，多个文件会叠加。

```json
{
  "minecraft:overworld": {
    "doFireTick": "false",
    "keepInventory": "true",
    "randomTickSpeed": "3"
  },
  "minecraft:the_nether": {
    "doFireTick": "true"
  }
}
```

每个键是这些规则所属世界的 id，`minecraft:overworld`、`minecraft:the_nether`、`minecraft:the_end`，资源包自己的，或者某个模组使用的；1.12.2 的数字 `0`、`-1` 和 `1` 仍被当作原版的这三个。值是字符串，与 `/gamerule` 命令中一样，所以写 `"false"` 而不是 `false`。这些规则应用于新世界。文件中省略的规则在该世界中使用游戏自己的默认值，而不是存档其余部分所用的值，带有该资源包的客户端读取同样的规则。维度文件则在 `gameRules` 块中携带同样的规则，那只会应用于该世界。在游戏中由管理员的 `/gamerule` 或其他模组更改的规则会随世界保存，重启后仍优先于资源包的值；把它改回资源包的值即可丢弃保存的更改。

## 生物群系

*世界*

`<namespace>/biomes/*.json`

文件的路径就是生物群系的注册名，因此 `mypack/biomes/ruby_forest.json` 注册的是 `mypack:ruby_forest`。`name` 只是向玩家显示的内容，而语言文件中的 `biome.mypack.ruby_forest` 则以每种语言说出它。

一次展示所有的键。实际的文件只写需要的那些。

```json
{
  "name": "Ruby Forest",
  "types": ["forest", "dense", "wet"],
  "temperature": 0.7,
  "rainfall": 0.8,
  "rain": true,
  "snow": false,
  "topBlock": "mypack:ruby_grass",
  "fillerBlock": "minecraft:dirt",
  "stoneBlock": "mypack:ruby_stone",
  "skyStone": "minecraft:end_stone",
  "skyIslands": 0.5,
  "skyThickness": 2.0,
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
    "strongholds": false,
    "playerSpawn": true
  },
  "villageType": "oak",
  "minHeight": 100,
  "maxHeight": 156,
  "replaces": ["minecraft:plains", "minecraft:forest"],
  "craters": { "chance": 0.1, "minRadius": 8, "maxRadius": 16, "depth": 6 },
  "requires": ["mypack"]
}
```

### 生物群系

*生物群系*

| 键          | 必需 | 值                                   | 默认值             | 作用                                                                                                                                                                                                                                                                                                                                                                               |
| ----------- | ---- | ------------------------------------ | ------------------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`      | 否   | 字符串                               | 文件名             | 向玩家显示的名称                                                                                                                                                                                                                                                                                                                                                                   |
| `types`     | 否   | 生物群系类型列表                     | 推断               | 把该生物群系写入这些类型词所代表的标签，如 `forest`、`cold`、`wet` 或 `nether`，以便其他模组找到它。省略时，类型按游戏当年推断的方式从生物群系推断：三棵树或更多则为 `forest` 或 `jungle`，否则为 `plains`，由温度和降水量得出 `hot`、`cold`、`wet` 和 `dry`，由树木数量得出 `sparse` 或 `dense`，由 `snow` 得出 `snowy`，由沙子、菌丝或陶瓦地面得出 `sandy`、`mushroom` 或 `mesa` |
| `baseBiome` | 否   | 生物群系名称                         | `minecraft:plains` | 用于复制设置的现有生物群系。不是游戏或某个模组所提供的生物群系时会被记入日志，并改用平原                                                                                                                                                                                                                                                                                           |
| `requires`  | 否   | 模组 id 或资源包命名空间列表         | 无                 | 除非全部存在，否则跳过该文件                                                                                                                                                                                                                                                                                                                                                       |
| `inherits`  | 否   | 文件名（`namespace:path` 或 `path`） | 无                 | 从另一个生物群系文件开始，只覆盖不同之处。原版生物群系请改用 `baseBiome`                                                                                                                                                                                                                                                                                                           |

在此版本中，生物群系是数据包条目，会替你写入 `worldgen/biome/` 下，而其下的地形属于噪声设置而非生物群系，这就是为什么没有 `baseHeight` 或 `heightVariation`：陆地的形状取决于气候把该生物群系放在何处，与游戏自己的生物群系一样。1.12.2 的 `id` 会被读取并忽略。

### 气候

*生物群系*

| 键            | 必需 | 值             | 默认值  | 作用                                                                                                                                                |
| ------------- | ---- | -------------- | ------- | --------------------------------------------------------------------------------------------------------------------------------------------------- |
| `temperature` | 否   | 浮点数         | `0.5`   | 低于 0.15 下雪，高于 1.0 为沙漠般的炎热                                                                                                             |
| `rainfall`    | 否   | 浮点数，0 到 1 | `0.5`   | 有多潮湿                                                                                                                                            |
| `rain`        | 否   | 布尔值         | `true`  | `true`：会出现天气。`false`：不出现天气                                                                                                             |
| `snow`        | 否   | 布尔值         | `false` | 雨是否以雪的形式落下。`true`：只有温度低于 0.15 的地方才会下雪，而这一项不会改变温度，因此较温暖的生物群系仍会下雨。`false`：雨在任何地方都保持为雨 |

### 地面与颜色

*生物群系*

| 键             | 必需 | 值                | 默认值     | 作用                                                                                          |
| -------------- | ---- | ----------------- | ---------- | --------------------------------------------------------------------------------------------- |
| `topBlock`     | 否   | 方块名称          | 草方块     | 地表方块                                                                                      |
| `fillerBlock`  | 否   | 方块名称          | 泥土       | 地表正下方                                                                                    |
| `stoneBlock`   | 否   | 方块名称          | 石头       | 地面的主体                                                                                    |
| `skyStone`     | 否   | 方块名称          | 沿用世界的 | 该生物群系中天空陆地所用的方块，取代世界的 `skyStone`。仅在世界的 `skyStone` 指定了方块时使用 |
| `skyIslands`   | 否   | 数字，-1.0 到 1.0 | 沿用世界的 | 该生物群系中天空陆地聚成岛屿的难易程度，取代世界的 `skyIslands`                               |
| `skyThickness` | 否   | 数字，0.0 到 8.0  | 沿用世界的 | 该生物群系中天空岛屿有多厚实，取代世界的 `skyThickness`                                       |
| `waterColor`   | 否   | 十六进制颜色      | `FFFFFF`   | 水的色调                                                                                      |
| `grassColor`   | 否   | 十六进制颜色      | 取自气候   | 草的色调，取代温度和降水量所给出的颜色                                                        |
| `foliageColor` | 否   | 十六进制颜色      | 取自气候   | 树叶的色调，方式相同                                                                          |
| `snowColor`    | 否   | 十六进制颜色      | 取自维度   | 地面积雪的色调，优先于维度的 `snowColor`                                                      |

### 装饰与生成

*生物群系*

| 键                  | 必需 | 值                                                                                 | 默认值           | 作用                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| ------------------- | ---- | ---------------------------------------------------------------------------------- | ---------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `decoration`        | 否   | 对象                                                                               | 基础生物群系的值 | 每区块的数量，改变基础生物群系已经放置的内容。它读取的名称有 `trees`、`flowers`、`grass`、`deadbush`、`mushrooms`、`bigmushrooms`、`reeds`、`cacti`、`sand`、`gravel`、`clay` 和 `waterlily`，以及开关 `falls`（湖泊和泉水）、`pumpkins`、`desertwells`、`ice`（冰刺和冰块地带）、`fossils` 和 `rocks`（森林巨石），其中任何大于零的值都保持基础生物群系自己的比率，零或更小则移除该特征，还有 `extratreechance`，即多一棵树的百分比几率，其中 `0` 也会移除基础生物群系所掷出的额外那棵树。对基础生物群系不放置的种类写数量不会添加任何内容；为此请写一个世界生成条目。其他任何名称都会被记入日志并忽略 |
| `spawns`            | 否   | 对象列表                                                                           | 原版列表         | 见下文                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `keepDefaultSpawns` | 否   | 布尔值                                                                             | `false`          | `true`：在你的列表之外保留原版的列表。`false`：只使用你的列表                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `spawnChance`       | 否   | 浮点数，小于 1                                                                     | `0.1`            | 陆地首次生成时，再放置另一群的可能性。只要成功，游戏就会继续掷骰，因此 1 永不停止，会一直填满世界直到没有空间。任何大于等于 0.99 的值都会被拒绝，改用 0.99                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `spawnRates`        | 否   | 由 `surfaceDay`、`surfaceNight`、`undergroundDay`、`undergroundNight` 到倍数的对象 | 无               | 敌对生物在此处多久生成一次，取代全局设置。见下                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |

生成条目接受 `entity`（必需）、`type`（默认 `creature`，取 `monster`、`creature`、`ambient` 或 `water` 之一，`water_creature` 这类名称中的下划线可有可无）、`weight`（`10`）、`min`（`1`）和 `max`（`min`）。

`spawnRates` 只涉及敌对生物，别无其他。它只接受四个键，不接受其他键：`surfaceDay` 和 `surfaceNight` 用于看得见天空的地方，`undergroundDay` 和 `undergroundNight` 用于看不见的地方。每一项都是敌对生物获准出现的频率的倍数，`1` 是普通比率，`0` 完全阻止它们，小于 1 会降低部分尝试，而大于 1 会放行游戏本会拒绝的尝试，所以 `2` 即两倍。省略某个键表示该生物群系不作决定，转而使用该时间和地点的全局设置。写在这里的其他任何内容都不是键，会被忽略，因此以生物类型命名的比率完全不起作用。

### 编辑已有的生物群系

*生物群系*

名为已存在生物群系的生物群系文件，例如为 `minecraft:plains` 准备的 `minecraft/biomes/plains.json`，并不会定义新的生物群系，而是修改已有的那个。任何已有的生物群系都可以编辑，包括其他模组的。名为 `minecraft` 或已加载模组中并不存在的生物群系的文件会被记入日志并忽略。

```json
{
  "spawns": [
    { "entity": "minecraft:ghast", "type": "monster", "weight": 5, "min": 1, "max": 2 }
  ],
  "decoration": { "trees": 0 }
}
```

| 键           | 必需 | 值       | 默认值   | 作用                                                                                                                                                                             |
| ------------ | ---- | -------- | -------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `spawns`     | 否   | 对象列表 | 无       | 加入生物群系生成列表的条目。原有的生成内容保留，此处 `keepDefaultSpawns` 不起作用。每个条目归入其实体自身的类别，无论 `type` 写的是什么                                          |
| `decoration` | 否   | 对象     | 保持原样 | 只有 `trees` 生效，且只能为 `0`，即移除该生物群系的树木特征。其他数量在此处没有写法，会被记入日志并忽略。`pumpkins`、`desertwells`、`ice`、`fossils` 和 `rocks` 用于新的生物群系 |

此处的其他键都针对新的生物群系，会被记入日志并忽略。

### 生成位置

*生物群系*

| 键            | 必需 | 值                                       | 默认值 | 作用                                                                                               |
| ------------- | ---- | ---------------------------------------- | ------ | -------------------------------------------------------------------------------------------------- |
| `placement`   | 否   | 对象                                     | 无     | 它在何处生成。见下                                                                                 |
| `villageType` | 否   | `oak`、`sandstone`、`acacia` 或 `spruce` | 无     | 站在此处的村庄用什么建造：平原、沙漠、热带草原或针叶林村庄。留空则建造平原村庄，与没有这个键时一样 |

| 键            | 必需 | 值                                          | 默认值  | 作用                                                                                                                                                                                            |
| ------------- | ---- | ------------------------------------------- | ------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `climate`     | 否   | `icy`、`cool`、`medium`、`warm` 或 `desert` | 无      | 它加入哪个气候带，即主世界自己的生物群系所依据分配的那五个。省略、`weight` 为 0 或写了此处未列出的气候时，该生物群系会被注册但永远不会被放置，除非模板的 `roles`、维度的 `biome` 或高度带要求它 |
| `weight`      | 否   | 整数                                        | `10`    | 在该气候带中与相邻生物群系相比被选中的频率                                                                                                                                                      |
| `villages`    | 否   | 布尔值                                      | `false` | `true`：允许生成村庄。`false`：不生成村庄                                                                                                                                                       |
| `strongholds` | 否   | 布尔值                                      | `false` | `true`：允许生成要塞。`false`：不生成要塞                                                                                                                                                       |
| `playerSpawn` | 否   | 布尔值                                      | `false` | `true`：世界出生点可以放在这里。`false`：不放在这里                                                                                                                                             |

### 高度带

*生物群系*

| 键          | 必需 | 值               | 默认值       | 作用                                                                                                                                                                       |
| ----------- | ---- | ---------------- | ------------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `minHeight` | 否   | 整数             | 无           | 该生物群系作为 3D 生物群系接管的最低 y。设置任一高度都会把该生物群系变成一个带：在带外，该列保持自己的生物群系，而在带内，世界的每个 4×4×4 单元格都报告为这一个            |
| `maxHeight` | 否   | 整数             | 无           | 该带的最高 y                                                                                                                                                               |
| `replaces`  | 否   | 生物群系名称列表 | 每个生物群系 | 把该带限制在自身生物群系在此列出的那些列，因此高山带可以覆盖在山地之上而不触及其他地方。该列自身的生物群系是其地表处的那一个。没有 `minHeight` 或 `maxHeight` 时它不起作用 |

### 陨石坑

*生物群系*

```json
{
  "craters": { "chance": 0.1, "minRadius": 8, "maxRadius": 16, "depth": 6 }
}
```

`craters` 对象会在该生物群系所在之处的地面压出圆形的坑，就像月球布满陨石坑一样。没有它，该生物群系就没有陨石坑。陨石坑是地形首次生成时的一部分，依据世界种子放置，已经存在的地形保持原样。陨石坑要么完整，要么不存在，绝不会被区块边界截断：村庄附近是否形成陨石坑，在其任一区块首次生成时就已决定，并保存在存档里，因此之后的每个区块都与之一致，重启后也一样。它们在该生物群系出现的每个维度中都有效，无论是主世界、下界、末地还是平坦世界，也无论是资源包自有的维度还是原版维度，并且不需要其他模组。

陨石坑中心所在的生物群系决定它是否形成以及有多大，所以靠近生物群系边缘的陨石坑会稍微伸进相邻的生物群系。坑从地面向下挖，中心最深，向边缘陡峭地升起，随后地形自身的地表处理会从坑底上方走过，所以坑底会得到该生物群系在那里铺设的草、沙或石头。平坦维度不铺设地面，所以那里的坑底就是下面的地层。在水下或岩浆中，坑会被该液体填满。陨石坑绝不会挖穿一列中最后一个固体方块。

陨石坑绝不会出现在村庄、其建筑、城市街道、地块和铁路连接（包括尚待铺设的）或[结构地图](07-generating-the-world.md#结构地图)周围 12 格以内，这样它们就能立在为其规划的地面上。

| 键          | 必需 | 值                 | 默认值 | 作用                                                               |
| ----------- | ---- | ------------------ | ------ | ------------------------------------------------------------------ |
| `chance`    | 否   | 浮点数，`0` 到 `1` | `0.1`  | 每个区块包含陨石坑中心的可能性。`0` 会关闭陨石坑                   |
| `minRadius` | 否   | 整数，`2` 到 `64`  | `8`    | 陨石坑的最小半径，单位为方块                                       |
| `maxRadius` | 否   | 整数，`2` 到 `64`  | `16`   | 最大半径，绝不低于 `minRadius`。每个陨石坑在两者之间均匀地选取半径 |
| `depth`     | 否   | 整数，`1` 到 `32`  | `6`    | 坑中心有多少个方块深。越靠近边缘越浅                               |

### 随高度变化的温度

*生物群系*

**随高度变化的温度。** 生物群系随海拔升高而变冷，这就是山顶有雪、某条线以上不下雨的原因。三个 `terrain` 键可以移动这条曲线，这对于地面远高于或远低于游戏所假定高度的维度很重要。不设置时，游戏自己的曲线保持不变，因此不去动它们的资源包什么都不会改变。

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "biomeTemperatureCenterY": 80,
    "biomeTemperatureHeightFactor": -0.00125,
    "biomeTemperatureScaleMaxY": 320
  }
}
```

| 键                             | 值     | 默认值     | 作用                                                                                       |
| ------------------------------ | ------ | ---------- | ------------------------------------------------------------------------------------------ |
| `biomeTemperatureCenterY`      | 整数   | `80`       | 曲线的度量起点高度。在此高度或以下，生物群系报告其自身未经改动的 `temperature`             |
| `biomeTemperatureHeightFactor` | 浮点数 | `-0.00125` | 高于该高度后每格温度变化多少，即游戏自己的每 40 格 0.05。负值随海拔变冷，正值变暖          |
| `biomeTemperatureScaleMaxY`    | 整数   | 无         | 曲线停止的高度，这样比游戏自身更高的世界就不会一路冷却到顶部。不设置时，曲线延伸到世界顶部 |

## 维度

*世界*

`<namespace>/dimensions/*.json`

文件的路径就是维度的 id，因此 `mypack/dimensions/verdant.json` 就是 `mypack:verdant`，传送门、闸门、游戏规则文件和 `/execute in` 所指的都是它。此版本没有数字 id，1.12.2 的 `id` 或 `suffix` 会被读取并忽略。

一次展示所有的键。实际的文件只写需要的那些。

```json
{
  "requires": ["mypack"],
  "terrain": {
    "type": "overworld",
    "minHeight": -64,
    "maxHeight": 320,
    "generatorOptions": { "seaLevel": 63, "useLavaOceans": false, "oceanFluid": "mypack:molten_ruby" },
    "structures": false
  },
  "biomes": {
    "source": "single",
    "biome": "mypack:ruby_forest",
    "biomeList": ["minecraft:plains", { "biome": "minecraft:forest", "weight": 20 }, "mypack:ruby_forest"]
  },
  "sky": {
    "hasSkyLight": true,
    "surfaceWorld": true,
    "respawn": true,
    "respawnDimension": "minecraft:overworld",
    "spawning": true,
    "nether": false,
    "beds": true,
    "waterVaporizes": false,
    "cloudHeight": 160,
    "cloudColor": "5B3E6A",
    "cloudSpeed": 2.0,
    "cloudLayers": [
      { "height": 140, "speed": 1.0, "color": "#FFFFFF" },
      { "height": 220, "speed": -3.0, "color": "#C0A0FF" }
    ],
    "groundLevel": 63,
    "movementFactor": 4.0,
    "fogColor": "20102A",
    "fogDensity": 0.4,
    "fogGroundWeight": 0.6,
    "showFog": false,
    "skyColor": "3B1E4A",
    "fixedTime": 18000,
    "sunriseColors": true,
    "ambientLight": 0.1,
    "lightSkyColor": "#FFD8A0",
    "lightBlockColor": "#A0C0FF",
    "skyFactor": 0.7,
    "starBrightness": 0.8,
    "sunBrightness": 0.5,
    "moonBrightness": 0.3,
    "heat": { "strength": 0.1, "minTemperature": 1.5, "dayOnly": true, "mode": "world", "startDistance": 32 },
    "renderSky": true,
    "renderClouds": true,
    "renderWeather": true,
    "sun": { "texture": "mypack:textures/environment/red_sun.png", "size": 18 },
    "moon": { "texture": "mypack:textures/environment/pink_moon_phases.png", "size": 20 },
    "bodies": [
      { "texture": "mypack:textures/environment/twin_moon.png", "size": 12, "angle": 150, "tilt": 20 },
      { "texture": "mypack:textures/environment/home.png", "size": 6, "angle": 20, "tilt": 40, "followsTime": false }
    ],
    "stars": { "count": 6000, "size": 0.12 }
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
    "rain": { "particle": "minecraft:rain", "sound": "minecraft:weather.rain", "volume": 0.2, "interval": 3, "color": "#88AAFF", "colorMode": "solid", "snowColor": "#FFFFFF", "angle": 30, "heading": 90, "splashUpward": true },
    "wind": { "gust": 15, "every": [200, 600], "swing": 30 }
  },
  "ambience": { "music": "mypack:music.ruby", "musicDelay": [1200, 3600], "loopSound": "mypack:ambient.ruby_wind", "ambientSound": "minecraft:ambient.cave", "soundChance": 0.0111, "particle": "minecraft:dust", "particleChance": 0.00625, "particleColor": "#FF4060" },
  "gameRules": { "doMobSpawning": "false" },
  "portal": { "frames": ["mypack:standing_gate"], "ignitedBy": "minecraft:flint_and_steel" }
}
```

### 顶层

*维度*

| 键           | 必需 | 值                                   | 默认值 | 作用                                                  |
| ------------ | ---- | ------------------------------------ | ------ | ----------------------------------------------------- |
| `gameRules`  | 否   | 对象                                 | 无     | 只在此处适用的规则                                    |
| `darkDamage` | 否   | 对象                                 | 无     | 伤害站在暗处的玩家。见[黑暗伤害](#黑暗伤害)           |
| `portal`     | 否   | 对象                                 | 无     | 开启此维度的框架。见[用框架开启维度](#用框架开启维度) |
| `requires`   | 否   | 模组 id 或资源包命名空间列表         | 无     | 除非全部存在，否则跳过该文件                          |
| `inherits`   | 否   | 文件名（`namespace:path` 或 `path`） | 无     | 从另一个维度文件开始，只覆盖不同之处                  |
| `skyEvents`  | 否   | 对象数组                             | 无     | 坠落的星星和陨石。见[天空事件](#天空事件)             |

在此版本中，维度是数据包条目：维度类型和噪声设置会替你写入资源包的命名空间下，因此原版客户端在加入时会被告知它的存在，并像前往其他任何维度一样前往那里。维度在世界下保有它自己的存档文件夹，以其 id 命名，在有人处于其中，或有 `forceload` 保持着某个区块时加载。

### 已有维度

*维度*

```json
{
  "sky": { "moon": { "texture": "mypack:textures/environment/pink_moon_phases.png" } },
  "weather": { "alwaysRain": true }
}
```

位于 `minecraft/dimensions/overworld.json`、`the_nether.json` 或 `the_end.json` 的文件，或位于另一个模组或数据包所添加维度的 id 处的文件（例如 `othermod/dimensions/caverns.json`），会修改那个维度，而不是新增一个。文件写下的每个键都在那里生效，省略的每个键都保持该维度自身的行为，因此它的关卡数据和区块保持原样，现有存档照常加载。

`terrain.type` 会更换生成器：此后生成的区块都由它生成，`generatorOptions`、`structures` 和 `biomes` 块也随之生效；没有 `terrain.type` 时，这些键会被忽略，日志中会说明，因为在此版本中维度的生物群系属于其生成器。维度类型所含的键，例如 `hasSkyLight` 或 `ambientLight`，会写入该维度自己的类型。使用游戏共享类型之一、或在文件中内联写出类型的模组维度会保持其类型不变，日志中会说明。摘要中的 `dimensions.existing` 一行列出以这种方式应用的每个文件。

只设置了 `texture` 的 `sun` 或 `moon` 会替换该维度自身天空中的图像，月亮保留其月相。设置 `bodies`、`stars`、`sun.size` 或 `moon.size` 会用 [RDPL 自己的天空](#天空渲染器)取代整个天空。

### `terrain` 块

*维度*

```json
{
  "terrain": {
    "type": "cave",
    "fillBlock": "minecraft:stone",
    "seaLevel": 32,
    "seaFluid": "minecraft:water",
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

| 键                 | 必需 | 值                                                   | 默认值            | 作用                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| ------------------ | ---- | ---------------------------------------------------- | ----------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `type`             | 否   | `overworld`、`flat`、`void`、`nether`、`end`、`cave` | `overworld`       | 由游戏的哪个生成器来构建它，其噪声设置会被复制并由下面的键修改                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `minHeight`        | 否   | 整数，16 的倍数                                      | 该类型自身的值    | 维度的底部。低于该类型自身的值时，会在地形之下形成深层世界，见[深层世界](#深层世界)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `maxHeight`        | 否   | 整数，16 的倍数                                      | 该类型自身的值    | 其顶部之上的那一格方块                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `generatorOptions` | 否   | 对象、文本或列表                                     | 无                | 对于 `overworld` 和其他类型，是一个对象，或 1.12.2 所写的该对象的文本，包含 `seaLevel`、`useLavaOceans`、`oceanFluid`（任意流体 ID，例如 `minecraft:lava`，或整合包中的流体如 `mypack:molten_ruby`，其方块会填充海平面以下的海洋和河流；它优先于 `useLavaOceans`，未加载的流体会记入日志，改由 `useLavaOceans` 决定），以及设为 false 以在此维度中省略相应内容的 `useCaves`、`useRavines`、`useDungeons`、`useLavaLakes`、`useStrongholds`、`useVillages`、`useMineShafts`、`useTemples`、`useMonuments` 和 `useMansions`，还有地形形状键 `coordinateScale`、`heightScale`、`upperLimitScale`、`lowerLimitScale`、`mainNoiseScaleX`、`mainNoiseScaleY`、`mainNoiseScaleZ`、`depthNoiseScaleX`、`depthNoiseScaleZ`、`depthNoiseScaleExponent`、`baseSize`、`stretchY`、`biomeDepthWeight`、`biomeDepthOffset`、`biomeScaleWeight` 和 `biomeScaleOffset`，它们按主世界设置中所述的方式塑造此维度的地形。矿石键（coal、iron、gold、redstone、diamond、dirt、gravel、granite、diorite 和 andesite 的 `<ore>Size`、`<ore>Count`、`<ore>MinHeight` 和 `<ore>MaxHeight`，以及 `lapisSize`、`lapisCount`、`lapisCenterHeight` 和 `lapisSpread`）以及 `dungeonChance`、`lavaLakeChance`、`waterLakeChance` 和 `useWaterLakes` 按主世界设置中所述的方式放置此维度的矿石、地牢和湖泊，只作用于此维度；`biomeSize` 和 `riverSize` 作用于整个世界，只从主世界的设置读取。对于 `flat`，是自下而上的各层，如 `"minecraft:bedrock"`、`"59*minecraft:stone"`、`"3*minecraft:dirt"`、`"minecraft:grass_block"`，这也是默认的地面，或者 1.12.2 的超平坦文本，其生物群系编号设定生物群系，其 `decoration`、`lava_lake` 和结构名称的读取方式与主世界的 `generatorOptions` 相同 |
| `structures`       | 否   | 布尔值                                               | `true`            | 原版结构是否生成。`true`：生成。`false`：不生成                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `fillBlock`        | 否   | 方块 ID                                              | `minecraft:stone` | 对于 `cave`，即组成世界的岩石。原版矿石只替换石头，换成其他方块就不会生成矿石                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `seaLevel`         | 否   | 整数，0 到 255                                       | `32`              | 对于 `cave`，低于此高度的每一处空隙都是海。`0` 则不留海                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `seaFluid`         | 否   | 流体 ID                                              | `minecraft:water` | 对于 `cave`，海所用的流体                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `dungeonAttempts`  | 否   | 整数，0 或更大                                       | `0`               | 对于 `cave`，每个区块尝试生成原版地牢的次数。大多数尝试找不到空间，什么也不放；主世界尝试 `8` 次                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |

`cave` 会构建一个封闭的世界，高 256 格：基岩封住地面和顶部，两层的厚度各自随机，为一到五格；两者之间全部是 `fillBlock`，并由 RDPL 自己的洞穴与隧道开凿出空间。`generatorOptions` 对它无效，在本线的现代版本中，`minHeight` 与 `maxHeight` 也无效。`structures` 设为 `true` 时，矿井会穿过岩层。

### `biomes` 块

*维度*

| 键          | 必需             | 值                                              | 默认值             | 作用                                                                                                                                                                                                                                                                                                                                                     |
| ----------- | ---------------- | ----------------------------------------------- | ------------------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `source`    | 否               | `inherit`、`single`、`list`                     | `inherit`          | `inherit` 无论地形类型如何都使用主世界自己的生物群系图，因此 `nether` 或 `end` 维度会在自己的地面上得到主世界的生物群系；`single` 在各处使用同一个生物群系，`list` 在任何地形类型下（包括 `flat`、`nether` 和 `end`）都把 `biomeList` 中的生物群系分布到整个维度。其他情况下 `flat` 维度只有一个生物群系，即 `single` 指定的那个或其超平坦文本所指的那个 |
| `biome`     | 使用 `single` 时 | 生物群系名称                                    | `minecraft:plains` | 是哪个生物群系                                                                                                                                                                                                                                                                                                                                           |
| `biomeList` | 当为 `list` 时   | 生物群系名称或 `{"biome", "weight"}` 对象的列表 | 无                 | `list` 唯一使用的生物群系。每个区域宽约 256 格，边界圆润而不规则，并按世界种子从列表中随机取一个生物群系，概率与其 `weight` 成正比（单写名称时为 10，与生物群系定义相同），因此权重相同时各生物群系出现频率大致相同；任意两个都可能相邻。不是已注册生物群系的名称会记入日志并被略过；若一个都不剩，该维度使用 `minecraft:plains`                         |

### `sky` 块

*维度*

| 键                 | 必需 | 值                      | 默认值  | 作用                                                                                                                                                                            |
| ------------------ | ---- | ----------------------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `hasSkyLight`      | 否   | 布尔值                  | `true`  | `true`：日光能到达这里。`false`：不能到达                                                                                                                                       |
| `surfaceWorld`     | 否   | 布尔值                  | `true`  | `true`：地图和指南针的行为与主世界相同。`false`：不相同                                                                                                                         |
| `respawn`          | 否   | 布尔值                  | `true`  | `true`：玩家在此重生。`false`：不在此重生                                                                                                                                       |
| `respawnDimension` | 否   | 维度 id                 | 无      | 他们改为在哪里重生                                                                                                                                                              |
| `spawning`         | 否   | 布尔值                  | `true`  | `true`：生物会生成。`false`：阻止一切生成，包括刷怪笼，无论 `spawning` 分组怎么说                                                                                               |
| `nether`           | 否   | 布尔值                  | `false` | `true`：在传送门和天花板方面被视为下界。`false`：不被视为下界                                                                                                                   |
| `beds`             | 否   | 布尔值                  | `true`  | `true`：床正常可用。`false`：床会爆炸                                                                                                                                           |
| `waterVaporizes`   | 否   | 布尔值                  | `false` | `true`：放置的水会蒸发：水桶和发射器产生的是蒸汽而不是水，破碎或融化的冰不留下任何东西，岩浆的流动方式与下界相同。世界中已有的水以及地形生成的水则保留。`false`：放置的水仍是水 |
| `cloudHeight`      | 否   | 整数                    | `128`   | 云所在的高度。指名此维度的 `cloudHeight` 设置，或不带维度的设置，会胜过它                                                                                                       |
| `cloudColor`       | 否   | 十六进制颜色            | 无      | 云的色调                                                                                                                                                                        |
| `cloudSpeed`       | 否   | 浮点数                  | `1.0`   | 云飘动的速度。`0` 使其静止，负值使其反向                                                                                                                                        |
| `cloudLayers`      | 否   | 对象列表                | 无      | 多个云层。见[雾、光照、云与热浪](#雾光照云与热浪)                                                                                                                               |
| `groundLevel`      | 否   | 整数                    | `63`    | 海平面，用于地平线、出生点搜索，以及传送门到达或在虚空上方坠落后落地的位置                                                                                                      |
| `movementFactor`   | 否   | 浮点数                  | `1.0`   | 与主世界的距离比。下界使用 8                                                                                                                                                    |
| `fogColor`         | 否   | 十六进制颜色或 `sample` | 无      | 正午的雾色调。夜间会像原版的雾一样变暗。`sample` 把天空与玩家周围的地面混合                                                                                                     |
| `showFog`          | 否   | 布尔值                  | `false` | `true`：浓雾，如同在下界。`false`：没有浓雾                                                                                                                                     |
| `fogDensity`       | 否   | 浮点数，0 到 1          | `0.0`   | 雾有多浓。`0` 保持原版距离，`1` 把它收紧到 8 格                                                                                                                                 |
| `fogGroundWeight`  | 否   | 浮点数，0 到 1          | `0.5`   | 在 `fogColor: sample` 下，地面相对于天空占多大比重                                                                                                                              |
| `skyColor`         | 否   | 十六进制颜色            | 无      | 正午的天空色调。夜间会变暗，雨天和雷暴时会像原版天空一样发灰                                                                                                                    |
| `fixedTime`        | 否   | 整数，单位为刻          | 无      | 锁定一天中的时间                                                                                                                                                                |
| `sunriseColors`    | 否   | 布尔值                  | `true`  | `true`：日出和日落带有色调。`false`：不带色调                                                                                                                                   |
| `ambientLight`     | 否   | 浮点数，0 到 1          | `0.0`   | 各处的最低光照                                                                                                                                                                  |
| `darkness`         | 否   | 对象                    | 无      | 去掉最低亮度，让没有照明的地方变黑。见[真正的黑暗](#真正的黑暗)                                                                                                                 |
| `nightVisionColor` | 否   | 十六进制颜色            | 无      | 玩家拥有夜视效果时，天空和雾取这种颜色，并随效果消退而渐淡。仅在客户端绘制                                                                                                      |
| `nightVisionFog`   | 否   | 布尔值                  | `true`  | `true`：`nightVisionColor` 同时为雾和天空着色。`false`：只有天空会着色，雾则像原版那样在夜视下变亮。仅在客户端绘制                                                              |
| `lightSkyColor`    | 否   | 十六进制颜色            | 无      | 日光照在方块和生物上的色调                                                                                                                                                      |
| `lightBlockColor`  | 否   | 十六进制颜色            | 无      | 火把光和其他方块光的色调                                                                                                                                                        |
| `skyFactor`        | 否   | 浮点数，0 到 1          | `1.0`   | 日光看起来有多亮。只在客户端绘制，因此生物生成不会改变                                                                                                                          |
| `starBrightness`   | 否   | 浮点数，0 到 1          | 无      | 星星有多亮                                                                                                                                                                      |
| `sunBrightness`    | 否   | 浮点数，0 到 1          | `1.0`   | 太阳绘制得有多亮                                                                                                                                                                |
| `moonBrightness`   | 否   | 浮点数，0 到 1          | `1.0`   | 月亮绘制得有多亮，配合 `bodies` 时则是每个未设置自身 `brightness` 的天体                                                                                                        |
| `heat`             | 否   | 对象                    | 无      | 覆盖在视野上的热浪闪烁。见[雾、光照、云与热浪](#雾光照云与热浪)                                                                                                                 |
| `renderSky`        | 否   | 布尔值                  | `true`  | `true`：绘制天空、太阳、月亮和星星。`false`：不绘制天空、太阳、月亮或星星，只留下雾色                                                                                           |
| `renderClouds`     | 否   | 布尔值                  | `true`  | `true`：绘制云。`false`：不绘制云                                                                                                                                               |
| `renderWeather`    | 否   | 布尔值                  | `true`  | `true`：绘制雨和雪。`false`：不绘制雨或雪                                                                                                                                       |
| `sun`              | 否   | 对象                    | 无      | 你自己的太阳。见[天空渲染器](#天空渲染器)                                                                                                                                       |
| `bodies`           | 否   | 对象列表                | 无      | 挂在天空中的行星和卫星。见[天空渲染器](#天空渲染器)                                                                                                                             |
| `stars`            | 否   | 对象                    | 无      | 你自己的星空。见[天空渲染器](#天空渲染器)                                                                                                                                       |

### 天空渲染器

*维度*

设置 `sun`、`moon`、`bodies` 或 `stars` 中的任何一个，都会把原版天空换成 RDPL 自己的，它绘制与原版相同的穹顶、日出光辉和虚空，但太阳、其他天体和星星取自资源包。它只在客户端绘制，专用服务器绝不会加载它。`renderSky: false` 仍然优先，什么都不绘制，而 `renderClouds: false` 是制作无云天空的方法。

没有 `bodies` 时，原版的月亮及其月相保持不变。有了 `bodies`，该列表就是太阳之外的一切，因此空列表就是没有月亮的天空。

```json
{
  "sky": {
    "sun": { "color": "#FFB070", "auraColor": "#FF7A30" }
  }
}
```

`sun.color` 为太阳着色，`sun.auraColor` 则在太阳周围铺上一圈柔和的光晕，也就是日晕薄雾。两者都会像太阳一样随降雨和 `sunBrightness` 淡去。它们既适用于[已有维度](#已有维度)的原版天空，也适用于 RDPL 自己的天空，还可以用[时间窗口](#time-块)在一天中的某一段时间改变它们。作为星星使用的天体，会获得与太阳相同的光晕和线条。

```json
{
  "sky": {
    "sun": { "tilt": 10, "roll": 20, "spin": 6, "flip": "horizontal" },
    "bodies": [
      { "texture": "mypack:textures/sky/ringworld.png", "size": 20, "angle": 120, "roll": 90, "spin": -12, "flip": "vertical" },
      { "texture": "mypack:textures/sky/mars.png", "size": 8, "angle": 60, "gate": "research_mars" }
    ]
  }
}
```

`roll` 让太阳、月亮或天体绕自己图片的中心旋转，从玩家看去为顺时针；`spin` 让它持续转动，每秒（游戏时间）转动这么多度，并与 `roll` 相加。图片与其运行轨迹的夹角保持不变。`tilt` 让太阳或原版月亮偏离太阳轨迹，正值偏向北方，与天体的 `bodies[].tilt` 相同。设置了 `bodies` 时，`moon` 下的键会被忽略。 在[已有维度](#已有维度)中，只要写了 `sun` 或 `moon` 的任一键，就会换成 RDPL 自己的天空，与 `sun.size` 相同。

天体或太阳可以等待研究解锁。为它设置 `gate`，即[闸门](#闸门)的名称，在该闸门为玩家开启之前，它不会出现在玩家的天空中。闸门不需要 `dimension`。环境给出的列表会替换维度的列表，闸门也一并替换。

| 键                     | 必需 | 值                               | 默认值           | 作用                                                                                                                                                                                                   |
| ---------------------- | ---- | -------------------------------- | ---------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `sun.texture`          | 否   | 纹理路径                         | 原版太阳         | 太阳的图片                                                                                                                                                                                             |
| `sun.size`             | 否   | 浮点数                           | `30`             | 在距离 100 处太阳宽度的一半。`0` 将其隐藏                                                                                                                                                              |
| `sun.color`            | 否   | 十六进制颜色                     | 白色             | 太阳的色调                                                                                                                                                                                             |
| `sun.gate`             | 否   | 闸门名称                         | 无               | 在该闸门为各玩家开启之前，隐藏其太阳。没有任何闸门使用该名称时会显示太阳，并记录一条错误                                                                                                               |
| `sun.auraColor`        | 否   | 十六进制颜色                     | 无               | 太阳周围光晕的颜色。不设置则没有光晕                                                                                                                                                                   |
| `sun.auraSize`         | 否   | 浮点数                           | `1.5`            | 太阳周围光晕的半径，为 `sun.size` 的倍数。`0` 或更小会隐藏光晕                                                                                                                                         |
| `sun.auraHorizon`      | 否   | 浮点数，单位为度                 | `0`              | 光晕消失时高出地平线的角度。太阳越接近地平线光晕越强，因此只在日出和日落前后可见。`0` 表示保持不变                                                                                                     |
| `sun.lineCount`        | 否   | 整数, 0 至 64                    | `0`              | 从太阳向外辐射的细线数量，从太阳各边的中点起均匀分布。设为 `8` 时，每个角和每条边的中点各发出一条。`0` 表示不绘制                                                                                      |
| `sun.lineStart`        | 否   | 浮点数, 0 至 1000                | `0.25`           | 线的起点位置，以 `sun.size` 的倍数表示，量至正方形的边缘。`0.25` 是原版太阳贴图的可见边缘，`1` 是贴图四边形的完整边缘                                                                                  |
| `sun.lineLength`       | 否   | 浮点数, 0 至 1000                | `3`              | 每条线从起点向外延伸的距离，以 `sun.size` 的倍数表示。线在末端逐渐淡出直至消失。线会跟随太阳的倾斜和自转，并随降雨淡出，但不会在地平线处淡出，因此太阳刚落到地平线以下时，较长的线仍可能伸到地平线之上 |
| `sun.lineWidth`        | 否   | 浮点数, 0 至 10                  | `0.02`           | 线的完整宽度，以 `sun.size` 的比例表示                                                                                                                                                                 |
| `sun.lineColor`        | 否   | 十六进制颜色                     | `#40C0C0C0`      | 线的颜色。8 位为 ARGB，6 位表示完全不透明。Alpha 决定线起点处的强度                                                                                                                                    |
| `sun.tilt`             | 否   | 浮点数，单位为度                 | `0`              | 太阳偏离其轨迹多远，向北或向南，与天体的 `bodies[].tilt` 相同                                                                                                                                          |
| `sun.roll`             | 否   | 浮点数，单位为度                 | `0`              | 让太阳图片绕自己的中心顺时针旋转                                                                                                                                                                       |
| `sun.spin`             | 否   | 浮点数，单位为度/秒              | `0`              | 让图片持续转动，与 `roll` 相加。负值则反向转动                                                                                                                                                         |
| `sun.flip`             | 否   | `horizontal`, `vertical`, `both` | 无               | 将图片左右、上下或同时翻转。不区分大小写。未知的值会写入日志，按不翻转处理                                                                                                                             |
| `moon.texture`         | 否   | 纹理路径                         | 原版月亮         | 八个月相排成的一张图，横四竖二。不设置时绘制原版月亮                                                                                                                                                   |
| `moon.size`            | 否   | 浮点数                           | `20`             | 在距离 100 处月亮宽度的一半。`0` 将其隐藏。有 `bodies` 时不起作用                                                                                                                                      |
| `moon.tilt`            | 否   | 浮点数，单位为度                 | `0`              | 原版月亮偏离其轨迹多远，与 `sun.tilt` 相同。设置 `bodies` 时忽略                                                                                                                                       |
| `moon.roll`            | 否   | 浮点数，单位为度                 | `0`              | 让月亮图片绕自己的中心顺时针旋转。设置 `bodies` 时忽略                                                                                                                                                 |
| `moon.spin`            | 否   | 浮点数，单位为度/秒              | `0`              | 让月亮图片持续转动，与 `sun.spin` 相同。设置 `bodies` 时忽略                                                                                                                                           |
| `moon.flip`            | 否   | `horizontal`, `vertical`, `both` | 无               | 将图片左右、上下或同时翻转。不区分大小写。未知的值会写入日志，按不翻转处理。设置了 `bodies` 时忽略                                                                                                     |
| `bodies[].texture`     | 是   | 纹理路径                         |                  | 天体的图片                                                                                                                                                                                             |
| `bodies[].size`        | 否   | 浮点数                           | `20`             | 在距离 100 处其宽度的一半。原版月亮为 `20`                                                                                                                                                             |
| `bodies[].angle`       | 否   | 浮点数，单位为度                 | `180`            | 它在太阳轨迹上落后于太阳多远。`180` 是原版月亮所在的位置。`followsTime` 为 `false` 时，从正上方起量，因此 `0` 是天顶，`90` 是地平线                                                                    |
| `bodies[].tilt`        | 否   | 浮点数，单位为度                 | `0`              | 它偏离太阳轨迹多远，向北或向南。`angle` 沿轨迹方向，`tilt` 垂直于轨迹                                                                                                                                  |
| `bodies[].followsTime` | 否   | 布尔值                           | `true`           | `true`：它随太阳一同转动。`false`：它静止悬挂在天空中，而不随太阳一同转动                                                                                                                              |
| `bodies[].gate`        | 否   | 闸门名称                         | 无               | 在这扇闸门为该玩家打开之前，对每位玩家隐藏此天体。没有任何闸门使用的名称会显示此天体并记录错误                                                                                                         |
| `bodies[].roll`        | 否   | 浮点数，单位为度                 | `0`              | 让它的图片绕自己的中心顺时针旋转                                                                                                                                                                       |
| `bodies[].spin`        | 否   | 浮点数，单位为度/秒              | `0`              | 让图片持续转动，与 `roll` 相加。负值则反向转动                                                                                                                                                         |
| `bodies[].flip`        | 否   | `horizontal`, `vertical`, `both` | 无               | 将图片左右、上下或同时翻转。不区分大小写。未知的值会写入日志，按不翻转处理                                                                                                                             |
| `bodies[].brightness`  | 否   | 浮点数, 0 至 1                   | `moonBrightness` | 此天体绘制时的亮度，代替 `moonBrightness`，而不是与之相乘。省略时天体使用 `moonBrightness`                                                                                                             |
| `bodies[].auraColor`   | 否   | 十六进制颜色                     | 无               | 天体周围光晕的颜色，与 [`sun.auraColor`](#天空渲染器) 相同。不设置则没有光晕                                                                                                                           |
| `bodies[].auraSize`    | 否   | 浮点数                           | `1.5`            | 光晕半径，为 `bodies[].size` 的倍数，与 `sun.auraSize` 相同。`0` 将其隐藏。没有 `bodies[].auraColor` 时无效                                                                                            |
| `bodies[].auraHorizon` | 否   | 浮点数, 度                       | `0`              | 设置后，光晕随天体高度减弱，与 `sun.auraHorizon` 相同。`0` 让光晕保持不变                                                                                                                              |
| `bodies[].lineCount`   | 否   | 整数, 0 至 64                    | `0`              | 从天体向外辐射的细线数量，与 `sun.lineCount` 相同。`0` 表示不绘制                                                                                                                                      |
| `bodies[].lineStart`   | 否   | 浮点数, 0 至 1000                | `0.25`           | 线的起点位置，以 `bodies[].size` 的倍数表示，与 `sun.lineStart` 相同                                                                                                                                   |
| `bodies[].lineLength`  | 否   | 浮点数, 0 至 1000                | `3`              | 每条线从起点向外延伸的距离，以 `bodies[].size` 的倍数表示，与 `sun.lineLength` 相同。线在末端逐渐淡出直至消失                                                                                          |
| `bodies[].lineWidth`   | 否   | 浮点数, 0 至 10                  | `0.02`           | 线的完整宽度，以 `bodies[].size` 的比例表示，与 `sun.lineWidth` 相同                                                                                                                                   |
| `bodies[].lineColor`   | 否   | 十六进制颜色                     | `#40C0C0C0`      | 线的颜色，与 `sun.lineColor` 相同。8 位为 ARGB，6 位表示完全不透明                                                                                                                                     |
| `stars.count`          | 否   | 整数                             | `1500`           | 有多少颗星星                                                                                                                                                                                           |
| `stars.size`           | 否   | 浮点数                           | `0.15`           | 最小的星星；最大的再大出三分之二                                                                                                                                                                       |

### 雾、光照、云与热浪

*维度*

这些键位于 `sky` 块中，与较早的键并列，较早的键照常工作。它们全都只在客户端绘制，因此专用服务器会忽略它们，任何存档也不会改变。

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

`fogColor: "sample"` 每秒一次读取玩家周围 33×33 格范围内最上层的方块，按一天中的时间为其地图颜色打光，再与天空颜色混合。雾会逐渐过渡到每个新的采样。`fogDensity` 可与采样得到的雾色、设定的雾色或没有雾色搭配使用。在水下、岩浆中和失明时，原版的雾保持不变。

`lightSkyColor` 和 `lightBlockColor` 为光照图着色，因此每个被照亮的方块和生物都带上这种色调。`skyFactor` 缩放日光看起来的亮度，而服务器为生物生成和作物所计算的光照等级保持不变。

没有 `cloudLayers` 时，`cloudSpeed` 改变位于 `cloudHeight` 的那一层原版云的速度。有了 `cloudLayers`，每个条目是自己的一层，而 `cloudHeight`、`cloudSpeed` 和 `cloudColor` 会补上条目所省略的内容。`renderClouds: false` 仍然一层也不绘制。

`sunBrightness` 和 `moonBrightness` 在原版的雨天淡化之外，再让太阳和月亮淡出，对原版天空和你自己的[天空渲染器](#天空渲染器)均有效。

`fogDimsSky` 让浓雾遮住天空。[你自己的天空](#天空渲染器)中的太阳、月亮、天体和星星，以及[天空盒与极光](#天空盒极光与彩虹)，会按 `fogDimsSky` 乘以当前雾的浓度而淡出，[时间窗口](#time-块)内的也包括在内；天空盒淡出时会带上雾的颜色。彩虹不会随之淡出。

`heat` 在玩家所处生物群系至少与 `minTemperature` 一样温暖时，在视野上覆盖一层波动的闪烁。沙漠是 2.0，平原是 0.8。闪烁在几秒内淡入淡出，在水下保持关闭。它需要显卡的着色器支持，并在另一个全屏着色器（如旁观视角）开启时保持关闭。

`mode` 决定闪烁落在哪里。`screen` 在屏幕下部扭曲一条固定的带状区域，无论玩家看向哪里。`world` 则跟随地形：距离小于 `startDistance` 格的地形保持清晰，闪烁向渲染距离的远端逐渐增强，也就是雾气收拢的地方，天空永远不会闪烁，无论玩家是向下、平视还是向上看。

| 键                     | 必需 | 值             | 默认值        | 作用                                                        |
| ---------------------- | ---- | -------------- | ------------- | ----------------------------------------------------------- |
| `cloudLayers[].height` | 否   | 浮点数         | `cloudHeight` | 该层所在的位置                                              |
| `cloudLayers[].speed`  | 否   | 浮点数         | `cloudSpeed`  | 它飘动的速度。`0` 使其静止，负值使其反向                    |
| `cloudLayers[].color`  | 否   | 十六进制颜色   | `cloudColor`  | 它的色调                                                    |
| `heat.strength`        | 否   | 浮点数，0 到 1 | `0.1`         | 闪烁有多强                                                  |
| `heat.minTemperature`  | 否   | 浮点数         | `1.5`         | 会出现闪烁的最低生物群系温度                                |
| `heat.dayOnly`         | 否   | 布尔值         | `true`        | `true`：闪烁随日光淡去，夜间消失。`false`：闪烁不随日光淡去 |
| `heat.mode`            | 否   | 字符串         | `screen`      | 闪烁落在哪里，`screen` 或 `world`                           |
| `heat.startDistance`   | 否   | 浮点数         | `32`          | 在 `world` 模式下，闪烁从多少格外开始                       |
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
    "birchTint": "#C0D060"
  }
}
```

`birchTint` 单独与桦树叶的颜色相乘。未设置时，桦树叶与其他树叶一样使用 `foliageTint`。

`grassTint` 与草、高草、蕨和甘蔗的颜色相乘，`foliageTint` 与树叶和藤蔓的颜色相乘。生物群系自身的颜色依然会透出来，两个键都可以用在环境的 `sky` 中，季节正是这样改变植物的。手持物品和菜单中的物品保持原色。

`snowColor` 为地面上的雪层和雪块着色。生物群系自己的 `snowColor` 优先于维度的设置，颜色也会像草一样在生物群系交界处过渡混合。

`waterFogColor` 和 `lavaFogColor` 替换镜头在水下或岩浆中看到的雾色。夜晚、深度和夜视仍会像对原版颜色那样让它变暗或变亮。

在此版本中，`waterFogColor` 会在整个维度内取代每个生物群系在其 `effects` 中设置的 `water_fog_color`。未设置该键时，原版生物群系 JSON 的 `water_fog_color` 照常生效。

`starColor` 为星星着色，对原版天空和你自己的[天空渲染器](#天空渲染器)均有效。`starTwinkle` 让星星闪烁：星星分为八组，每组按自己的节奏变暗又变亮，该值决定它们暗下去的程度；为 `1` 时，一组星星在最暗时会完全消失。

`lightningColor` 为闪电着色。

| 键               | 必需 | 值                                  | 默认值         | 作用                                                           |
| ---------------- | ---- | ----------------------------------- | -------------- | -------------------------------------------------------------- |
| `snowColor`      | 否   | 十六进制颜色                        | 白色           | 雪层和雪块的色调                                               |
| `waterFogColor`  | 否   | 十六进制颜色                        | 生物群系的颜色 | 水下的雾色                                                     |
| `lavaFogColor`   | 否   | 十六进制颜色                        | `991A00`       | 岩浆中的雾色                                                   |
| `starColor`      | 否   | 十六进制颜色                        | 白色           | 星星的色调                                                     |
| `starTwinkle`    | 否   | 浮点数，0 到 1                      | `0.0`          | 星星闪烁时变暗的程度。`0` 表示不闪烁                           |
| `grassTint`      | 否   | 十六进制颜色                        | 白色           | 与草、高草、蕨和甘蔗的颜色相乘                                 |
| `foliageTint`    | 否   | 十六进制颜色                        | 白色           | 与树叶和藤蔓的颜色相乘                                         |
| `birchTint`      | 否   | 十六进制颜色                        | `foliageTint`  | 与桦树叶的颜色相乘                                             |
| `tintMode`       | 否   | `multiply`, `overlay` 或 `absolute` | `multiply`     | 三种植物色调与植物自身颜色的结合方式：相乘、叠加，或替换其颜色 |
| `lightningColor` | 否   | 十六进制颜色                        | `737380`       | 闪电的色调                                                     |

### 天空盒、极光与彩虹

*维度*

这些键同样位于 `sky` 块中，也同样只在客户端绘制。

```json
{
  "sky": {
    "skybox": {
      "flip": "both",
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

`skybox` 把你自己的图片画在天空上，位于日出光辉、太阳、月亮和星星之后。以完整的纹理路径给出立方体的全部六个面，按立方体展开图排列：`up` 接在 `north` 的上边缘，`down` 接在它的下边缘，`west` 在它左边，`east` 在它右边，`south` 接在 `east` 之后。也可以只给出 `panorama`，用一张 2:1 的图片包住整个天空：图片左边缘朝北，沿顺时针方向经过东、南、西，最上一行在正上方，最下一行在正下方。缺少某个面又没有全景图的天空盒会被跳过，并在日志中记录一条错误。

`aurora` 在夜晚的北方低空挂起发光的光幕。光幕缓缓飘动，在日落时出现，白天和下雨时消失。`color` 是光幕底部的颜色，`topColor` 是它们在顶部淡出时的颜色。

`skybox.yaw` 从上方看让天空盒顺时针旋转，`skybox.pitch` 让它绕东西轴倾斜，`skybox.roll` 让它绕南北轴倾斜，`skybox.spin` 让它绕自己的极点持续转动，单位为每秒（游戏时间）的度数，在 `pitch` 和 `roll` 之后应用，正值与 `yaw` 一样从上方看顺时针转动。`skybox.followsTime` 设为 `true` 时，它在一天中随星星一起转动。`aurora.yaw` 从上方看让光幕顺时针旋转。彩虹、日出日落的光晕和星星不会转动。

`rainbow` 在白天雨停后于太阳对面显示一道彩虹。彩虹会在雨停后的两分钟内逐渐淡去，再次下雨会让它消失。

天空盒、极光和彩虹各自都可以等待研究解锁，与[天体](#天空渲染器)相同。为它设置 `gate`，即[闸门](#闸门)的名称，只有在该闸门为玩家开启后它才会显示。对于彩虹，可以用一个对象代替 `true`。

```json
{
  "sky": {
    "aurora": { "gate": "research_aurora" },
    "rainbow": { "gate": "research_rainbow" }
  }
}
```

原版没有任何键能给维度设置自己的天空图片、极光或彩虹，因此这些键在所有版本中的效果都相同。

```json
{
  "sky": {
    "skybox": { "panorama": "mypack:textures/sky/panorama.png" }
  }
}
```

| 键                   | 必需 | 值                               | 默认值   | 作用                                                                                         |
| -------------------- | ---- | -------------------------------- | -------- | -------------------------------------------------------------------------------------------- |
| `skybox.<face>`      | 否   | 纹理路径                         | 无       | 立方体的一个面：`up`、`down`、`north`、`east`、`south` 或 `west`。六个面都要给出             |
| `skybox.panorama`    | 否   | 纹理路径                         | 无       | 一张包住整个天空的图片，代替各个面                                                           |
| `skybox.yaw`         | 否   | 浮点数，单位为度                 | `0`      | 从上方看，让天空盒顺时针旋转                                                                 |
| `skybox.pitch`       | 否   | 浮点数，单位为度                 | `0`      | 让天空盒绕东西轴倾斜                                                                         |
| `skybox.roll`        | 否   | 浮点数，单位为度                 | `0`      | 让天空盒绕南北轴倾斜                                                                         |
| `skybox.spin`        | 否   | 浮点数，单位为度/秒              | `0`      | 让天空盒绕自己的极点持续转动，在 `pitch` 和 `roll` 之后应用                                  |
| `skybox.flip`        | 否   | `horizontal`, `vertical`, `both` | 无       | 将每个面或全景图左右、上下或同时翻转。不区分大小写。未知的值会写入日志，按不翻转处理         |
| `skybox.followsTime` | 否   | 布尔值                           | `false`  | `true`：天空盒在一天中随星星一同转动。`false`：不随星星转动                                  |
| `aurora.color`       | 否   | 十六进制颜色                     | `40FF90` | 光幕底部的颜色                                                                               |
| `aurora.topColor`    | 否   | 十六进制颜色                     | `8040FF` | 光幕顶部淡出处的颜色                                                                         |
| `aurora.yaw`         | 否   | 浮点数，单位为度                 | `0`      | 从上方看，让光幕顺时针旋转。`0` 为北方                                                       |
| `rainbow`            | 否   | 布尔值或对象                     | `false`  | `true` 或一个对象：雨后显示彩虹。`false`：不显示彩虹                                         |
| `skybox.gate`        | 否   | 闸门名称                         | 无       | 在该闸门为各玩家开启之前，隐藏其天空盒。没有任何闸门使用该名称时会显示天空盒，并记录一条错误 |
| `aurora.gate`        | 否   | 闸门名称                         | 无       | 极光同上                                                                                     |
| `rainbow.gate`       | 否   | 闸门名称                         | 无       | 彩虹同上                                                                                     |

### `physics` 块

*维度*

| 键             | 必需 | 值             | 默认值         | 作用                                            |
| -------------- | ---- | -------------- | -------------- | ----------------------------------------------- |
| `gravity`      | 否   | 浮点数，大于 0 | `1.0`          | 此处的下落加速度，为原版的倍数。`0.17` 近似月球 |
| `fallDamage`   | 否   | 浮点数，大于 0 | `1.0`          | 此处的摔落伤害，为倍数                          |
| `arrowGravity` | 否   | 浮点数，大于 0 | 跟随 `gravity` | 箭在此处下坠的快慢，为倍数                      |

这些与世界模板键 `worldGravity` 和 `worldFallDamage` 是相同的倍数，只是设置在维度上。世界模板中针对此维度的 `dimension=value` 一行仍然优先；不带维度的世界模板值只覆盖那些自己什么都没设置的维度。

### 黑暗伤害

*维度*

```json
{
  "darkDamage": { "damage": 2.0, "interval": 100, "brightness": 0.05 }
}
```

站在光照等于或低于 `brightness` 处的玩家，每隔 `interval` 刻受到一次 `damage` 伤害。创造模式和旁观模式的玩家不受影响；安装了 Grue 模组时，所有人都不受影响，改由 Grue 在黑暗中追猎。此时请把该维度的 ID 加入 Grue 自己的维度白名单。`brightness` 是玩家所处位置的光照，取值 0 到 1：`ambientLight` 为 `0` 时，`0.05` 大约相当于光照等级 2 或更低。伤害无视护甲，且只由服务器计算，所以没有安装该模组的玩家同样会受伤。

| 键                       | 必需 | 值                       | 默认值 | 作用                                                                                                 |
| ------------------------ | ---- | ------------------------ | ------ | ---------------------------------------------------------------------------------------------------- |
| `darkDamage.damage`      | 否   | 浮点数，大于 0           | `2.0`  | 每次受到的生命值伤害。`2.0` 为一颗心                                                                 |
| `darkDamage.interval`    | 否   | 整数，单位为刻，1 或以上 | `100`  | 两次伤害之间的刻数。`100` 即 5 秒                                                                    |
| `darkDamage.brightness`  | 否   | 浮点数，0 到 1           | `0.05` | 在此光照或更暗处造成伤害                                                                             |
| `darkDamage.immunity`    | 否   | 药水名称                 | 无     | 带有此效果的玩家不受黑暗伤害。与 [暴露](05-creatures-and-hazards.md#暴露设置) 的 `immunity` 相同     |
| `darkDamage.immuneItems` | 否   | 物品名称列表             | 无     | 穿戴或手持其中任意一件物品（盔甲栏、双手和 Curios 栏）的玩家不受黑暗伤害。名称也可以是 `#tag` 或 `*` |
| `darkDamage.immuneTeams` | 否   | 计分板队伍名称列表       | 无     | 这些队伍的成员不受黑暗伤害                                                                           |

### 天空事件

*维度*

```json
{
  "skyEvents": [
    { "type": "star", "chance": 0.3, "per": "player_minute", "night": true, "item": "mypack:fallen_star",
      "height": [32, 64], "sound": "mypack:star_fall", "trail": "firework" },
    { "type": "meteor", "chance": { "day": 0.004, "night": 0.007 }, "graceDays": 10, "radius": 1000,
      "keepOff": { "chunks": 14, "ticks": 12000 }, "block": "minecraft:magma_block", "trail": "flame",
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

陨石是一个呼啸下落并撞击地面的方块：它会爆炸，留下一个结构，还可能带来生物。它会落在进行判定的那位玩家 `radius` 个方块之内。如果该位置不在已加载的区域内，陨石会等待，并在该位置首次加载时撞击，因此陨石也会落在无人之处；`locateAs` 让每颗陨石都能用 `/rdplserver locate <name>` 找到，包括等待中的陨石。`keepOff` 阻止第二颗陨石落在最近一颗的附近。世界的前 `graceDays` 天不会有陨石坠落。服务器停止或其所在区域卸载时仍在空中的陨石会随世界保存，并在该区域再次加载时带着尾迹继续坠落；撞击时的行为在判定时就已决定。陨石是普通的坠落方块、粒子、爆炸和聊天文本，因此只要 `block` 是原版方块，没有该模组的玩家也能看到它们。

| 键                                  | 必需 | 值                                                   | 默认值                  | 作用                                                                              |
| ----------------------------------- | ---- | ---------------------------------------------------- | ----------------------- | --------------------------------------------------------------------------------- |
| `skyEvents[].type`                  | 是   | `star`、`meteor`                                     | 无                      | 事件的类型。其他类型的条目会被忽略                                                |
| `skyEvents[].item`                  | 是   | 物品 id                                              | 无                      | 坠落的物品。仅用于星星                                                            |
| `skyEvents[].chance`                | 否   | 浮点数，0 到 1，或 { "day": float, "night": float }  | `0.3`                   | 每次每位玩家的几率。`1` 表示每次都会发生。对象形式分别给出白天和夜晚的几率        |
| `skyEvents[].per`                   | 否   | `player_minute`                                      | `player_minute`         | 几率的判定频率：每位玩家每分钟一次                                                |
| `skyEvents[].night`                 | 否   | 布尔值                                               | `false`                 | `true` 使该事件只在夜间发生（白天的几率为 0）                                     |
| `skyEvents[].height`                | 否   | `[min, max]`，1 到 256                               | `[32, 64]`              | 星星出现时位于玩家上方的方块数，或陨石出现时位于地面上方的方块数                  |
| `skyEvents[].sound`                 | 否   | 声音 id                                              | 无                      | 星星坠落时在玩家附近播放，或陨石撞击时在其落点播放的声音                          |
| `skyEvents[].trail`                 | 否   | 粒子名称                                             | 无                      | 沿坠落路径留下的粒子，如 `firework`                                               |
| `skyEvents[].lightBlock`            | 否   | 方块 id                                              | 无                      | 仅用于星星。为发光而放在星星所在或下落的空气格中的方块，星星移动或消失时移除      |
| `skyEvents[].afterVisit.dimension`  | 否   | 维度名称或 id                                        | 无                      | 任一玩家到访该维度后，`afterVisit.chance` 取代 `chance`。给出 `afterVisit` 时必填 |
| `skyEvents[].afterVisit.chance`     | 否   | 浮点数 0 到 1，或 { "day": 浮点数, "night": 浮点数 } | 事件的值                | 到访后使用的几率。事件的 `night` 为 `true` 时，白天的值仍为零                     |
| `skyEvents[].graceDays`             | 否   | 整数，0 或更大                                       | `0`                     | 仅陨石。世界开始时不会有陨石坠落的天数                                            |
| `skyEvents[].radius`                | 否   | 整数，0 到 100000                                    | `128`                   | 仅陨石。陨石可能落在距玩家多少个方块之内                                          |
| `skyEvents[].block`                 | 否   | 方块 id                                              | `minecraft:magma_block` | 仅陨石。坠落的方块                                                                |
| `skyEvents[].keepOff.chunks`        | 否   | 整数                                                 | `0`                     | 仅陨石。此后不会有其他陨石落在距此陨石这么多个区块之内。`0` 表示关闭              |
| `skyEvents[].keepOff.ticks`         | 否   | 整数                                                 | `0`                     | 仅陨石。`keepOff.chunks` 生效的时长，以 tick 计                                   |
| `skyEvents[].structures`            | 否   | 对象数组                                             | 无                      | 仅陨石。撞击点留下的结构，按权重选取其中一个，以撞击点为中心                      |
| `skyEvents[].structures[].template` | 是   | 结构模板 id                                          | 无                      | 结构                                                                              |
| `skyEvents[].structures[].weight`   | 否   | 整数，1 或更大                                       | `1`                     | 被选中的可能性                                                                    |
| `skyEvents[].explosion`             | 否   | 浮点数，0 到 16                                      | `0`                     | 仅陨石。撞击处爆炸的强度（TNT 为 4）。`0` 表示无爆炸                              |
| `skyEvents[].summons`               | 否   | 对象数组                                             | 无                      | 仅陨石。撞击处出现的生物                                                          |
| `skyEvents[].summons[].entity`      | 是   | 实体 id                                              | 无                      | 生物                                                                              |
| `skyEvents[].summons[].min`         | 否   | 整数，0 到 64                                        | `1`                     | 出现的最少数量                                                                    |
| `skyEvents[].summons[].max`         | 否   | 整数，0 到 64                                        | `min`                   | 出现的最多数量                                                                    |
| `skyEvents[].message`               | 否   | 文本                                                 | 无                      | 仅陨石。撞击时发送给维度中每位玩家的聊天消息                                      |
| `skyEvents[].locateAs`              | 否   | 名称                                                 | 无                      | 仅陨石。`/rdplserver locate` 用来查找陨石的名称                                   |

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

`windows` 会在每天的某一段时间内改变少数几个 `sky` 和 `weather` 键：这里是夜间起雾，黎明前后雾变淡、太阳泛起红色薄雾，而下雨只发生在夜间。`from` 和 `to` 是一天中的时刻，采用通常的 24000 刻刻度，其中 0 是日出，6000 是正午，12000 是日落，18000 是午夜；它们会随 `dayLength` 伸缩，因此 13000 始终紧跟在日落之后。`from` 大于 `to` 的窗口会跨过午夜。窗口重叠时，列表中靠前的那个生效。设置了 `fixedTime` 时，一天中的时刻不会变化，所以窗口要么始终生效，要么永不生效。

窗口开始和结束时，雾和太阳的变化会在一两秒内淡入淡出。所有窗口之外，使用此维度自身的键。

| 键                                | 必需 | 值                      | 默认值       | 作用                                                                             |
| --------------------------------- | ---- | ----------------------- | ------------ | -------------------------------------------------------------------------------- |
| `dayLength`                       | 否   | 整数，单位为刻          | `24000`      | 此处一个昼夜的时长。月相仍然每 24000 刻轮转一次                                  |
| `windows[].from`                  | 是   | 整数，0 到 24000        |              | 窗口开始的时刻                                                                   |
| `windows[].to`                    | 是   | 整数，0 到 24000        |              | 窗口结束的时刻                                                                   |
| `windows[].sky.fogDensity`        | 否   | 浮点数，0 到 1          | 维度自身的值 | 窗口期间的 [`fogDensity`](#sky-块)                                               |
| `windows[].sky.fogColor`          | 否   | 十六进制颜色或 `sample` | 维度自身的值 | 窗口期间的 [`fogColor`](#sky-块)                                                 |
| `windows[].sky.sun.color`         | 否   | 十六进制颜色            | 维度自身的值 | 窗口期间的 [`sun.color`](#天空渲染器)                                            |
| `windows[].sky.sun.auraColor`     | 否   | 十六进制颜色            | 维度自身的值 | 窗口期间的 [`sun.auraColor`](#天空渲染器)                                        |
| `windows[].weather.precipitation` | 否   | `false`                 | 沿用维度的值 | `false`：窗口期间雨和雷暴会消退并保持停止                                        |
| `windows[].weather.alwaysRain`    | 否   | 布尔值                  | 维度自身的值 | `true`：窗口期间的 [`alwaysRain`](#weather-块) 生效。`false`：沿用维度自身的设置 |

窗口中的任何其他键都会被忽略并在日志中报错，在 `precipitation` 为 `false` 的维度中使用 `precipitation: true` 或 `alwaysRain: true` 也是如此。

### `weather` 块

*维度*

| 键                      | 必需 | 值                        | 默认值                   | 作用                                                                                                                                                             |
| ----------------------- | ---- | ------------------------- | ------------------------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `precipitation`         | 否   | 布尔值                    | `true`                   | `true`：此处会下雨、下雪并出现雷暴。`false`：此处永远不会下雨、下雪或出现雷暴                                                                                    |
| `lightning`             | 否   | 布尔值                    | `true`                   | `true`：降雨和雷暴伴有闪电。`false`：降雨和雷暴不会伴有闪电                                                                                                      |
| `snow`                  | 否   | 布尔值                    | `true`                   | `true`：雪会积起来。`false`：雪不会积起来                                                                                                                        |
| `freeze`                | 否   | 布尔值                    | `true`                   | `true`：水正常结冰。`false`：水永远不会结冰                                                                                                                      |
| `alwaysRain`            | 否   | 布尔值                    | `false`                  | `true`：这里一直下雨，没有放晴的时候，优先于任何 `cycle`。`false`：由 `cycle` 照常决定天气。`precipitation` 为 `false` 时不起作用                                |
| `cycle.rainTicks`       | 否   | 整数或 `[min, max]`       | `[1000, 4600]`           | 一场阵雨持续多久                                                                                                                                                 |
| `cycle.clearTicks`      | 否   | 整数或 `[min, max]`       | `[1000, 3000]`           | 两场阵雨之间的晴朗间隔持续多久                                                                                                                                   |
| `cycle.maxStrength`     | 否   | 浮点数，大于 0 且至多为 1 | `0.6`                    | 阵雨最大能达到的强度。每场阵雨的强度在此值的四分之一到全部之间浮动。雷暴期间，降雨会无视此值，增强到满强度                                                       |
| `cycle.thunderTicks`    | 否   | 整数或 `[min, max]`       | 无                       | 一场雷暴持续多久。不写则该循环永远不会出现雷暴                                                                                                                   |
| `cycle.calmTicks`       | 否   | 整数或 `[min, max]`       | `[12000, 180000]`        | 两场雷暴之间的平静期持续多久                                                                                                                                     |
| `cycle.thunderStrength` | 否   | 浮点数，大于 0 且至多为 1 | `1`                      | 雷暴的天色能暗到什么程度。只有高于 `0.9` 时才会落雷                                                                                                              |
| `rain.particle`         | 否   | 粒子 id                   | `minecraft:rain`         | 雨滴落地处溅起的粒子                                                                                                                                             |
| `rain.sound`            | 否   | 音效名称                  | `minecraft:weather.rain` | 雨声                                                                                                                                                             |
| `rain.volume`           | 否   | 浮点数                    | `0.2`                    | 雨声的音量，雨从你头顶落下时减半                                                                                                                                 |
| `rain.interval`         | 否   | 整数                      | `3`                      | 雨声播放得有多稀疏；越大越稀疏，`0` 表示每次机会都播放                                                                                                           |
| `rain.color`            | 否   | 十六进制颜色              | `#FFFFFF`                | 落下的雨的色调                                                                                                                                                   |
| `rain.snowColor`        | 否   | 十六进制颜色              | `#FFFFFF`                | 落下的雪的色调                                                                                                                                                   |
| `rain.colorMode`        | 否   | `multiply` 或 `solid`     | `multiply`               | `rain.color` 如何与雨的纹理结合：`multiply` 给灰蓝色的雨丝染色，所以明亮的颜色会变暗；`solid` 以 `rain.color` 绘制雨丝，保留其形状和透明度；夜间光照仍会使其变暗 |
| `rain.angle`            | 否   | 浮点数，0 到 180          | `0`                      | 偏离正下方的角度：`90` 为横向吹，`180` 为笔直向上飘。绘制时最多倾斜 75 度                                                                                        |
| `rain.heading`          | 否   | 浮点数，单位为度          | `0`                      | 吹向哪个方向：`0` 为南，`90` 为西，`180` 为北，`270` 为东                                                                                                        |
| `rain.splashColor`      | 否   | 十六进制颜色              | 不着色                   | 雨滴落地时水花的色调。没有它则水花不着色                                                                                                                         |
| `rain.splashUpward`     | 否   | 布尔值                    | `false`                  | `true`：向上飘的雨（`angle` 大于 `90`）仍会在地面溅起水花并发出声音。`false`：向上飘的雨不溅起水花                                                               |
| `wind.gust`             | 否   | 浮点数，0 到 90           | `15`                     | 阵风在最强时给 `angle` 增加的度数，最多到水平                                                                                                                    |
| `wind.every`            | 否   | 整数或 `[min, max]`       | `[200, 600]`             | 两阵风之间相隔的刻数                                                                                                                                             |
| `wind.swing`            | 否   | 浮点数，0 到 180          | `30`                     | 阵风让 `heading` 偏向一侧的度数                                                                                                                                  |

`wind` 块让雨一阵一阵地刮。每隔一段时间，一阵风会让雨再多倾斜最多 `gust` 度，并把方向向一侧偏转最多 `swing` 度；风势在四秒内起落，阵风每隔 `every` 刻到来。雨和雪随风倾斜，维度的环境粒子也朝雨倾斜的方向飘，无论有没有阵风。只有 `wind` 块而没有 `rain` 块时，雨使用默认值。

其他维度共用主世界的降雨。`cycle` 会让此维度拥有自己的天气：阵雨按上述时间来去，无论主世界是什么天气。写了 `thunderTicks` 后，此处也会有雷暴，按它自己的时间出现；雷暴遇上阵雨时，会让阵雨达到最大强度、使天空变暗，并且在 `lightning` 为 `true` 时带来闪电。[世界模板](#世界模板)中的 `weatherCeiling` 仍然限制雨能到达的最大高度。带有 `precipitation: false` 的[时间窗口](#time-块)会把降雨限制在一天的其余时间：已经在下的阵雨会在几秒内消退，天气会一直等到窗口结束；带有 `alwaysRain` 的窗口则让雨在它所占的那段时间里倾盆而下。

`rain` 块会改变此处雨雪的外观和声音，无论有没有 `cycle`；没有 `cycle` 时，雨雪的外观和声音与原版一致。

### `ambience` 块

*维度*

| 键               | 必需 | 值                  | 默认值           | 作用                                                                                                                                     |
| ---------------- | ---- | ------------------- | ---------------- | ---------------------------------------------------------------------------------------------------------------------------------------- |
| `music`          | 否   | 音效名称            | 无               | 在这里代替平常曲目播放的音乐，创造模式下也一样。进入时会切断正在播放的曲目                                                               |
| `musicDelay`     | 否   | 整数或 `[min, max]` | `[12000, 24000]` | 两首曲目之间安静的刻数                                                                                                                   |
| `loopSound`      | 否   | 音效名称            | 无               | 只要你在这里就循环播放的音效，进入时淡入，离开时淡出                                                                                     |
| `ambientSound`   | 否   | 音效名称            | 无               | 不时播放的音效，即生物群系的附加音效                                                                                                     |
| `soundChance`    | 否   | 0.0 到 1.0          | `0.0111`         | 每刻播放 `ambientSound` 的几率                                                                                                           |
| `particle`       | 否   | 粒子 id             | 无               | 在你周围空气中飘浮的粒子，例如 `minecraft:ash`、`minecraft:white_ash`、`minecraft:crimson_spore` 或 `minecraft:dust`                     |
| `particleChance` | 否   | 0.0 到 1.0          | `0.00625`        | 它的密度，按现代生物群系的算法：每刻在 16 格范围内尝试约 667 个位置，在 32 格范围内再尝试 667 个，每个不是完整方块的位置以此几率显示粒子 |
| `particleColor`  | 否   | 十六进制颜色        | 无               | 可着色粒子的颜色：`minecraft:dust`、`minecraft:entity_effect` 和 `minecraft:ambient_entity_effect`                                       |

`ambience` 块为维度提供自己的音乐、音效和飘浮粒子。这些键直接提供给游戏自身的生物群系效果（音乐、环境循环音、附加音效和环境粒子），所以听起来、看起来都和生物群系的一样，“粒子”设置也会同样减少它们。在这里设置的键优先于该维度的所有生物群系；省略的键保留各生物群系自己的，因此带有自身效果的原版生物群系 JSON 同样有效。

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
        "crops": 2.0, "saplings": 2.0, "animals": 2.0, "breeding": 1.5,
        "byBlock": { "minecraft:wheat": 4.0, "minecraft:melon_stem": 0.0, "#minecraft:saplings": 0.5 },
        "tooltip": "here",
        "waiver": { "blocks": ["minecraft:glass", "#minecraft:impermeable"], "within": 6, "scale": 1.0, "kinds": ["crops", "saplings"], "clear": false },
        "water": { "within": 4, "fluids": ["minecraft:water"], "scale": 0.0, "farmland": true },
        "sneak": { "chance": 0.25, "radius": 3, "height": 1, "blocks": ["minecraft:wheat", "#minecraft:saplings"], "except": ["minecraft:carrots"], "mode": "bonemeal", "ticks": 1, "hunger": 1, "cooldown": 10, "most": 64, "particles": true, "sound": false, "gameModes": ["survival", "adventure"], "items": ["#minecraft:hoes"], "equipment": { "head": "minecraft:leather_helmet" }, "enchantment": "minecraft:unbreaking", "damage": 1, "grass": false, "toggle": true }
      }
    },
    "bloodmoon": {
      "layered": true,
      "fade": 100,
      "sky": { "skyColor": "#5A1010", "fogColor": "#401010" },
      "mobs": { "entities": ["#monster"], "health": 2.0, "damage": 1.5, "speed": 1.2, "effectPool": { "chance": 0.45, "effects": [{ "potion": "minecraft:speed", "weight": 3 }, { "potion": "minecraft:strength", "weight": 3 }, { "potion": "minecraft:invisibility" }] }, "equipment": { "head": { "item": "minecraft:iron_helmet", "dropChance": 0.0 }, "mainhand": { "item": "minecraft:iron_sword" } } }
    },
    "bounty": {
      "loot": { "minecraft:entities/cow": "mypack:entities/rich_cow", "minecraft:chests/simple_dungeon": "mypack:chests/bounty" },
      "trades": [
        { "profession": "minecraft:farmer", "career": "farmer", "level": 1, "buy": { "item": "minecraft:wheat", "min": 10 }, "sell": { "item": "minecraft:emerald" } }
      ]
    },
    "longnight": {
      "rules": { "dayLength": 48000, "weather": "thunder", "difficulty": "hard", "sleep": false, "weatherSpeed": 2.0, "localDifficulty": 3.0, "wakeAt": 1000 }
    },
    "deepwinter": {
      "rules": { "snow": { "place": "any", "freeze": "any", "whenDry": true } }
    },
    "thaw": {
      "rules": { "snow": { "melt": "always", "meltChance": 0.25, "meltBlocks": ["minecraft:snow", "minecraft:ice"] } }
    },
    "siege": {
      "raids": { "every": 72000, "start": "mypack:raid", "waves": 2.0, "points": 2.0 }
    },
    "desertheat": {
      "biomes": ["minecraft:desert"],
      "sky": { "skyColor": "#E0A050", "fogColor": "#D8B070" }
    }
  }
}
```

`environments` 为维度提供可在游戏进行中切换的其他外观。每个环境是一组叠加在维度自身键之上的 `sky` 与 `ambience` 键：省略的键沿用维度的值，`sun` 或 `aurora` 这样的对象与维度的对象合并，`cloudLayers` 或 `bodies` 这样的列表则替换维度的列表。设置 `sun`、`moon`、`bodies` 或 `stars` 会启用[天空渲染器](#天空渲染器)，`renderSky`、`renderClouds` 和 `renderWeather` 可以关闭并重新打开原版渲染。环境还可以设置[时间 `windows`](#time-块)，在重叠的地方排在维度自身的窗口之前。环境中无法修改 `dayLength`：环境中的 `time.dayLength` 会被忽略并在日志中报错，对应的键见下文的 `rules.dayLength`。

`/rdplserver environment <dimension> <name>` 把维度切换到某个环境，`default` 则恢复它自己的外观；单独使用 `/rdplserver environment` 会列出每个带有环境的维度及其当前使用的环境。该命令需要权限等级 2，因此函数可以运行它：[卡片规则](08-game-modes.md#卡片)的 `runs`、计分的回合或轮次、袭击或命令方块都能这样改变天空，可以在一天中的某个时刻、某一天、玩了一段时间之后或任何其他触发时进行。维度用其 ID 指定，例如 `minecraft:overworld` 或 `mypack:mars`。当前环境随世界一起保存，所以重启后仍然保留，服务器会在每位玩家加入时、以及环境改变时向所有人发送它。[时间窗口](#time-块)仍会叠加在它之上生效。

`layered` 为 `true` 的环境不会取代正在使用的全维度环境（例如季节）：它像带 `biomes` 的环境一样在旁边启用，覆盖整个维度或自己的 `biomes`。它省略的键取自下层环境，因此只给出 `skyColor` 的血月保留季节的色调，只给出 `crops` 的保留季节的 `saplings`。`fade` 是环境启用时雾的浓度、雾的颜色和太阳颜色逐渐出现、停用时逐渐消退所用的刻数；默认值 `0` 会一次改变。

带有 `biomes` 的环境只在这些生物群系中生效。`/rdplserver environment <dimension> <name>` 会在整个维度所用的环境之外额外开启它，`/rdplserver environment <dimension> <name> off` 则再次关闭它；对整个维度所用的环境使用 `off`，会让维度恢复它自己的外观。可以同时开启多个，它们的生物群系重叠时，最后开启的那个优先。站在其某个生物群系中的玩家会看到它，其他地方的维度看起来和之前一样。每个使用中的环境都以同样的方式列出、保存和发送。

环境还可以带一个 `spawning` 块，在环境开启期间改变维度中的自然生成。其中的速率键和上限键，名称和含义与[生成](09-control-1.md#生成)相同，并会取代世界和生物群系的值。`weights` 按倍数调整某个指定生物被选中的频率：`10` 表示概率高出十倍，`0` 表示它不再自行生成。带有 `biomes` 时，该块只在这些生物群系中生效；多个环境重叠的地方，由最后开启的那个决定，与天空相同。上限和原版一样，在整个维度范围内统计该生物种类，但只在该块生效的地方限制新的生成。该块没有写出的键沿用通常的值。关闭环境会立刻结束这一切：已经生成的生物会保留。速率在世界的生成速率生效的任何地方都适用，包括刷怪笼生成的生物；上限和权重只影响自然生成，刷怪蛋和命令永远不受影响。

环境还可以带一个 `growth` 块，在环境开启期间加快或减慢该维度中的生长。`crops` 涵盖农作物、茎类、可可豆、下界疣、甘蔗、仙人掌、紫颂花，以及任何通过 Forge 作物事件生长的模组植物；`saplings` 涵盖长成树的树苗；`animals` 涵盖幼年动物长大的速度；`breeding` 涵盖繁殖过的动物多快可以再次繁殖，设为 `0` 时，喂食的动物不再产生幼崽。每个键都是 `0` 到 `100` 的倍率：`1` 为通常速度，`0.5` 为一半，`2` 为两倍，`0` 为停止。超过 1 时，每当游戏选中植物进行生长，它都会获得额外的生长机会，因此光照、土壤和水仍然起作用。骨粉、喂食和命令永远不受影响。带有 `biomes` 时，该块只在这些生物群系中生效；多个环境重叠的地方，由最后开启的那个决定，与天空相同。该块没有写出的键沿用通常的速度。关闭环境会立刻恢复通常速度；已经长出的内容保持不变。

在 `growth` 里，`byBlock` 为单个作物或树苗方块，或为一组方块，设定速度，取代 `crops` 或 `saplings` 的值：键是 `minecraft:wheat` 这样的方块 ID，或以 `#` 开头的方块标签，例如 `#minecraft:saplings`，值是 `0` 到 `100` 的数。方块 ID 优先于标签，两个标签都匹配时，先写的那个生效。`tooltip` 会在种子、树苗或作物物品上显示速度：`here` 显示持有者所在环境的速度，`year` 还会为维度的每个季节多加一行，默认的 `off` 什么也不显示。它需要客户端安装该模组，所以 `vanillaClients` 为 `true` 时什么也不会显示。`waiver` 会提高头顶有列出方块的植物的速度，比如冬季作物上方的玻璃：只要 `blocks` 中的某个方块位于植物正上方 `within` 格以内，该植物就会按 `kinds` 所列的种类，以 `scale` 而不是环境的速度生长。`clear` 设为 `true` 时，植物与列出的方块之间不能有完全不透明的方块，所以中间有一层石半砖屋顶时，这项例外就会失效。动物和繁殖从不使用 `byBlock` 和 `waiver`。

`water` 会让它覆盖的植物需要附近有列出的流体：左右 `within` 格以内、上下 `height` 层以内，只要有一个方块含有 `fluids` 中的某种流体（可以写流体 ID，或以 `#` 开头的流体标签），该植物即视为有水。`flowing` 决定流动的流体是否计入，关闭后只计算水源方块，含水的方块也同样计入。不写 `blocks` 时，它覆盖作物和茎方块（包括整合包的作物），以及树苗（包括整合包的树苗）；仙人掌、甘蔗、地狱疣、紫颂果、可可豆和其他模组的植物，只有在 `blocks` 中写明时才会被覆盖。`except` 则把方块从两者中排除。没有找到水时，速度（季节、`byBlock` 或 `waiver` 给出的速度）乘以 `scale`，所以 `scale` 为 `0` 会停止生长，`0.25` 则以四分之一的速度生长；速度已经为零的植物不会被搜索。`farmland` 和 `rain` 分别把湿润的耕地方块和落在植物上的雨当作水；开启 `waiver` 后，环境 `waiver` 适用的植物不需要水；开启 `bonemeal` 后，对没有水的被覆盖植物使用骨粉会被拒绝，且不消耗骨粉。将 `breaks` 设为 `true` 后，没有水的被覆盖植物会在下一次生长尝试时脱落并掉落战利品，而不只是停止生长；在 `waiver` 或雨下的植物，以及未加载区块中的植物，永远不会被破坏。搜索遇到未加载区块时视为找到水，所以已加载区域的边缘不会让植物停止或被破坏。RDPL 从不把原版作物变为含水状态，所以站在水里的植物不算有水。Dynamic Trees 的树苗不会被生长或 `breaks` 影响；列在 `blocks` 中的那些只受 `bonemeal` 影响。开启 `tooltip` 后，种子和树苗上会多出一行水的信息。

在 `growth` 里，`sneak` 让玩家下蹲时催生周围的植物。玩家每次在地面上开始下蹲，距离其左右 `radius` 格、上下 `height` 格以内的每株植物都有 `chance` 的概率生长，最多 `most` 株，由近到远。`mode` 为 `bonemeal` 时，植物如同被施了骨粉一样生长，不受光照影响；为 `tick` 时，它会获得 `ticks` 次随机刻（默认一次），仍受光照和其他生长规则约束，通常比骨粉慢。`mode` 为 `auto` 时，能吃骨粉的植物以骨粉方式生长，其他会随机刻的植物（甘蔗、仙人掌、成熟的茎等）获得 `ticks` 次随机刻，最多 16 次，这也是 `tick` 模式的随机刻次数上限。不设 `blocks` 时，植物为作物、茎、可可豆、下界疣和树苗，以及 `minecraft:crops` 和 `minecraft:saplings` 标签中的所有方块；`blocks` 可改用方块 ID 列表，或 `#` 加方块标签（例如 `#minecraft:saplings`）取代这一默认范围，`except` 列出即使被 `blocks` 或默认范围选中也永不生长的方块。在该环境中生长速度为 `0` 的植物（通过 `crops`、`saplings`、`byBlock` 或 `waiver` 设定）不会因下蹲而生长，其他速度不改变这一点。`hunger` 让每次生长了东西的下蹲消耗相应的饥饿值点数，直接从饥饿值中扣除，玩家饥饿值低于它时下蹲会被忽略；创造模式玩家不消耗。`cooldown` 是同一玩家两次计入的下蹲之间的最少游戏刻数，因此按住按键或快速连按不会多长出植物。`particles` 在每株生长的植物上显示骨粉火花，`sound` 添加骨粉音效，`gameModes` 限定哪些游戏模式计入，旁观者永远不计入。`items` 让下蹲只在任一手中持有匹配物品时计入，物品可以是物品 ID，也可以是 `#` 加物品标签（例如 `#minecraft:hoes`），`equipment` 只在列出的每个槽位都有匹配物品时计入，`enchantment` 还要求每件匹配物品都带有该附魔；每生长一株植物，`damage` 会从这些物品上扣除相应的耐久度，创造模式玩家的物品不扣耐久。`grass` 让副手持草方块的玩家把范围内的泥土以 `chance` 的概率变为草。`toggle` 允许每位玩家用 `/rdplserver sneak on` 和 `/rdplserver sneak off` 为自己开启或关闭此效果（不带参数则切换）；选择会被记住，只有 `toggle` 不为 `true` 时，该命令才只报告效果已关闭。`radius` 最大可达 16，范围越大开销越大，因此 `most` 仍会限制每次下蹲生长的植物数量。它只在服务器或集成服务器上生效，假玩家（以玩家身份运行的机器）永远不计入。

环境还可以带一个 `mobs` 块，在该环境开启期间改变维度中的生物，适用于血月等事件。`entities` 按 ID 指定要改变的生物，或按类别用 `#monster`、`#creature`、`#ambient`、`#water_creature` 或 `#skeleton` 指定；省略时涵盖所有怪物。`except` 指定该块不改变的生物，格式相同；只有被 `entities` 涵盖的生物才会受其影响。将 `fireImmune` 设为 `true` 后，只要该环境开启，生物便不会因阳光、火焰或岩浆而燃烧。`mobs` 也可以是此类对象的列表，每个对象带有各自的 `entities`；生物采用列表中第一个涵盖它的对象。`health`、`damage` 和 `speed` 分别乘以生物的最大生命值、近战攻击伤害和行走速度；生物当前生命值随其最大值按比例变化。`equipment` 为每个生物在其空置的槽位中放入一件物品，并设定其死亡时掉落的几率。生物采用哪个环境，由它生成或加载时所站的位置决定；每次切换环境时，所有已加载的生物都会重新判定一次。`biomes` 与重叠的处理方式和天空相同。只要该环境保持开启，生物就保留这些改变，重启后同样如此。环境关闭时，生物的生命值、伤害和速度恢复原状；如果生物仍持有环境给予的装备，该装备也会被收回。`effects` 为每个生物提供药水效果，只要该环境开启便持续生效。每项包含一个 `potion` ID 和一个 `amplifier`（0 为 I 级），且不显示粒子；已拥有该药水效果的生物保留自身的效果，不死生物不会获得再生或中毒效果。环境关闭时这些效果随之消失。`effectPool` 的作用与 `effects` 相似，但每个生物最多获得一种效果，从池中随机选取，其 `chance` 决定该生物是否获得效果。将 `vanish` 设为 `true` 后，环境关闭时，或生物在环境结束后才加载时，这些生物会像自然消失一样无掉落地消失；而永不自然消失的生物（例如用命名牌命名的生物，或拾取过物品的生物）则会保留下来并恢复正常。`targets` 列出环境开启期间生物会追击的实体 ID，可包括 `minecraft:player`，因此设置 `"targets": ["minecraft:player"]` 的狼会转而攻击玩家，眼睛变红。只有自带攻击能力的行走生物（如狼、蜘蛛或僵尸）才会执行此项，已驯服的生物则永远不会。环境关闭时生物放弃追击，狼也会恢复平静。箭矢、火球和爆炸的伤害保持不变，玩家则永远不会被改变。

环境还可以带有 `loot` 块，在环境开启期间把一张战利品表换成另一张：生物掉落、钓鱼、进度奖励，以及世界生成的箱子和运输矿车。箱子在第一次打开时才被填充，所以由那一刻开启的环境决定里面的内容。把一张表对应到 `minecraft:empty`，就什么都不会掉落。`trades` 块按[交易](04-crafting-loot-and-trade.md#交易)的格式列出交易；它提到的职业的村民，在环境开启期间会提供这些交易（最高到自己的等级）来代替自己原有的交易，环境关闭后则恢复自己的交易。每个村民两份都会保留：已完成的交易、售罄的交易和补货，会在环境回来时从原处继续，重启之后也一样。列出的每个职业都要给出 1 级交易，否则该职业的新村民没有任何交易可提供。流浪商人不会被改变。`biomes` 和重叠的处理与天空相同。

环境还可以带有 `rules` 块，在环境开启期间改变世界的运行方式。`dayLength` 像 [`time.dayLength`](#time-块) 一样拉长一天，`weather` 把天气固定为 `clear`、`rain` 或 `thunder`，`weatherSpeed` 让维度的天气来去得更快或更慢，`0` 则保持现状；没有 `weather.cycle` 时，它加快主世界的天气，其他维度与主世界共用这一天气。`difficulty` 在此处替换世界的难度，优先于 `worldDifficulty`；`localDifficulty` 设置局部难度，范围 `0` 到 `6.75`，决定生物带着盔甲生成或拾取物品的频率。将 `sleep` 设为 `false` 后无人能睡觉，已经入睡的人会醒来；`wakeAt` 设定睡过一夜后结束的时刻，与原版跳过夜晚一样，只在主世界移动时钟。`sleep`、`localDifficulty` 和 `snow` 对 `biomes` 与重叠的处理，与天空相同；其他键覆盖整个维度，因此带 `biomes` 的环境若给出这类键，会记入日志并忽略该键。关闭环境会立即恢复一切；天气在几秒内渐渐恢复。

在 `rules` 中，`snow` 决定环境开启期间雪在哪里积累、水在哪里结冰。`place` 和 `freeze` 各自取四个值之一。`default` 保留维度的 `weather.snow` 或 `weather.freeze` 以及原版的寒冷生物群系判定。`biome` 保留寒冷生物群系判定，但忽略维度 `weather` 块中的 `false`。`any` 让每个生物群系都能积雪或结冰，无论它多温暖，同样忽略那个 `false`。`never` 则禁止。雪只在下雨时积累，水在晴天也会结冰，与原版一致；仍需要露天、方块光照低于 10，并且地面能承载积雪。`whenDry` 开启后，即使不下雨，雪也会在每个玩家周围、游戏对方块进行随机刻的范围内积累，速度大致与下雨时相当。`melt: always` 会在同一范围内、每根立柱的顶部融化 `meltBlocks` 中的方块，不论光照或生物群系如何。雪层每次减少一层，冰会变成水，若维度的 `waterVaporizes` 为 `true` 则直接消失。列表中的其他方块，例如 `minecraft:snow_block`，会被移除。`meltChance` 是被检查的立柱融化的概率：设为 `1` 时，玩家附近的立柱融化的频率大致与下雨时给它加一层的频率相当，默认值比这慢十六倍。`melt: always` 时，`whenDry` 不起任何作用。任何内容都不会保存：环境关闭时，融化会停在当时的状态，已经融化或积累的部分保持不变。

环境还可以带一个 `raids` 块，在环境开启期间改变维度中的[袭击](08-game-modes.md#袭击)。给出 `every` 后，每个玩家会统计自己在环境开启的地方度过的刻数。计数达到 `every` 时，`start` 中列出的某个袭击会在该玩家身边开始，就像他带着该袭击的 `omen` 一样：在他所处的村庄中，或者在袭击带有 `anywhere` 时在他周围。若袭击无法在那里开始，计数保持满值，时钟每秒再试一次。任何开始的袭击都会把其 `reach` 范围内每个玩家的计数重置为 0，因此 `every` 是两次袭击之间的最短间隔。`waves` 和 `points` 会乘以在该环境下开始的每个袭击的波数和积分，由 `omen` 触发的和由 `/rdplserver raid` 触发的也包括在内。两者都会四舍五入，袭击至少有一波；超出袭击自身列表的末尾后，它的最后一波会再次到来。袭击会保留开始时的波数和积分，即使环境之后关闭也是如此，它们会随袭击一起保存。有 `biomes` 时，时钟按玩家所在位置判断，波数和积分按袭击的中心判断。多个环境重叠的地方，由最后开启的那个决定。没有环境给出 `every` 的地方计数暂停，计数随玩家保存，每个维度一个。

| 键                                                     | 必需               | 值                                         | 默认值                                | 作用                                                                                                                                                                                                                                                                                              |
| ------------------------------------------------------ | ------------------ | ------------------------------------------ | ------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `environments.<name>`                                  | 否                 | 对象                                       | 无                                    | 一个环境。名称为一个单词，除 `default` 外均可                                                                                                                                                                                                                                                     |
| `environments.<name>.biomes`                           | 否                 | 生物群系名称列表                           | 所有生物群系                          | 生物群系 id，例如 `minecraft:desert`，或用 `#tag` 表示生物群系标签，例如 `#minecraft:is_ocean`。这样环境只在这些生物群系中生效                                                                                                                                                                    |
| `environments.<name>.layered`                          | 否                 | true 或 false                              | `false`                               | `true`：环境启用后不占用正在使用的季节或其他全维度环境的位置，而是叠在其上。它省略的键，无论属于 `sky` 或 `ambience`、`growth` 或 `spawning`，还是整个 `mobs`、`loot`、`trades` 或 `raids` 块，都保留下层环境的值。覆盖整个维度或自己的 `biomes`。这类环境的 `rules` 遵循带 `biomes` 的环境的规则 |
| `environments.<name>.fade`                             | 否                 | 刻数的整数，0 到 1200                      | `0`                                   | 环境启用时天空出现、停用时消退所用的刻数（叠加的环境或生物群系环境在玩家看到它开始或结束时渐变）。渐变的是雾的浓度和颜色以及太阳颜色；天空的其他键都一次改变。`0` 全部一次改变                                                                                                                    |
| `environments.<name>.sky`                              | 否                 | 对象                                       | 无                                    | [`sky` 块](#sky-块)中的键，但世界加载时只设定一次的键除外：`hasSkyLight`、`surfaceWorld`、`respawn`、`respawnDimension`、`spawning`、`nether`、`beds`、`waterVaporizes`、`groundLevel`、`movementFactor`、`fixedTime` 和 `ambientLight`                                                           |
| `environments.<name>.ambience`                         | 否                 | 对象                                       | 无                                    | [`ambience` 块](#ambience-块)中的键                                                                                                                                                                                                                                                               |
| `environments.<name>.time.windows`                     | 否                 | 对象列表                                   | 无                                    | 添加在维度自身窗口之前的[时间窗口](#time-块)。此处不能设置其他 `time` 键                                                                                                                                                                                                                          |
| `environments.<name>.spawning`                         | 否                 | 对象                                       | 无                                    | [生成](09-control-1.md#生成)中的倍率和上限键，外加 `weights`                                                                                                                                                                                                                                      |
| `environments.<name>.spawning.weights`                 | 否                 | 实体 ID 到倍率的对象                       | 无                                    | 在该生物所在的每个生成列表中缩放它的权重；`0` 使它不再自然生成                                                                                                                                                                                                                                    |
| `environments.<name>.spawning.minDistance`             | 否                 | 数字，0 到 128                             | 原版的 24                             | 世界生成的生物可以出现在玩家附近的最近距离，以方块计                                                                                                                                                                                                                                              |
| `environments.<name>.growth`                           | 否                 | 对象                                       | 无                                    | `crops`、`saplings`、`animals` 和 `breeding` 的速度                                                                                                                                                                                                                                               |
| `environments.<name>.growth.crops`                     | 否                 | 数字，0 到 100                             | `1`                                   | 农作物生长速度；`0` 使其停止                                                                                                                                                                                                                                                                      |
| `environments.<name>.growth.saplings`                  | 否                 | 数字，0 到 100                             | `1`                                   | 树苗生长速度；`0` 使其停止                                                                                                                                                                                                                                                                        |
| `environments.<name>.growth.mushrooms`                 | 否                 | 数字，0 到 100                             | `1`                                   | 小蘑菇蔓延的速度；`0` 则停止蔓延                                                                                                                                                                                                                                                                  |
| `environments.<name>.growth.animals`                   | 否                 | 数字，0 到 100                             | `1`                                   | 幼年动物长大的速度；`0` 使其保持幼年                                                                                                                                                                                                                                                              |
| `environments.<name>.growth.breeding`                  | 否                 | 数字，0 到 100                             | `1`                                   | 繁殖后等待时间流逝的速度；`0` 使繁殖停止                                                                                                                                                                                                                                                          |
| `environments.<name>.growth.byBlock`                   | 否                 | 方块 ID 或 `#标签` 到数字的对象            | 无                                    | 单个作物或树苗方块，或一组方块的速度，取代 `crops` 或 `saplings`。方块 ID 优先于标签，两个标签都匹配时先写的生效                                                                                                                                                                                  |
| `environments.<name>.growth.tooltip`                   | 否                 | `"off"`、`"here"`、`"year"`                | `"off"`                               | 在种子、树苗和作物物品上显示速度：`here` 为持有者所在的环境，`year` 再为每个季节加一行                                                                                                                                                                                                            |
| `environments.<name>.growth.waiver`                    | 否                 | 对象                                       | 无                                    | 植物上方有列出的方块时，替换该植物的生长速度                                                                                                                                                                                                                                                      |
| `environments.<name>.growth.waiver.blocks`             | 有 `waiver` 时必填 | 方块 ID 或 `#标签` 的列表                  | 无                                    | 起作用的方块                                                                                                                                                                                                                                                                                      |
| `environments.<name>.growth.waiver.within`             | 否                 | 1 到 64 的整数                             | `8`                                   | 在植物上方查找多少格                                                                                                                                                                                                                                                                              |
| `environments.<name>.growth.waiver.scale`              | 否                 | 0 到 100 的数                              | `1`                                   | 例外生效时代替使用的速度                                                                                                                                                                                                                                                                          |
| `environments.<name>.growth.waiver.kinds`              | 否                 | `crops`、`saplings` 的列表                 | 两者                                  | 例外涵盖哪些种类                                                                                                                                                                                                                                                                                  |
| `environments.<name>.growth.waiver.clear`              | 否                 | `true` 或 `false`                          | `false`                               | `true` 要求植物与列出的方块之间没有完全不透明的方块；`false` 无论中间隔着什么都算数                                                                                                                                                                                                               |
| `environments.<name>.growth.water`                     | 否                 | 对象                                       | 无                                    | 让它覆盖的植物需要附近有列出的流体才能以正常速度生长                                                                                                                                                                                                                                              |
| `environments.<name>.growth.water.within`              | 否                 | 1 到 16 的整数                             | `4`                                   | 左右方向上查找的距离（格）；4 与原版耕地的范围相同                                                                                                                                                                                                                                                |
| `environments.<name>.growth.water.fluids`              | 否                 | 流体 ID 或 `#标签` 的列表                  | `["minecraft:water"]`                 | 计入的流体，例如 `minecraft:water`、`#minecraft:water` 或整合包流体的 ID；流动的流体视为水源。列表中没有可用的项时退回为水                                                                                                                                                                        |
| `environments.<name>.growth.water.kinds`               | 否                 | `crops`、`saplings` 的列表                 | 两者                                  | 哪些种类需要水                                                                                                                                                                                                                                                                                    |
| `environments.<name>.growth.water.blocks`              | 否                 | 方块 ID 或 `#标签` 的列表                  | 无                                    | 写出后，只有这些方块需要水，取代默认的集合                                                                                                                                                                                                                                                        |
| `environments.<name>.growth.water.except`              | 否                 | 方块 ID 或 `#标签` 的列表                  | 无                                    | 永远不需要水的方块                                                                                                                                                                                                                                                                                |
| `environments.<name>.growth.water.scale`               | 否                 | 0 到 1 的数字                              | `0`                                   | 没有水时的速度倍率；`0` 停止生长，`0.25` 为四分之一                                                                                                                                                                                                                                               |
| `environments.<name>.growth.water.flowing`             | 否                 | `true` 或 `false`                          | `true`                                | `true`：流动的水也计算在内。`false`：只计算水源方块，含水的方块也算作水源                                                                                                                                                                                                                         |
| `environments.<name>.growth.water.height`              | 否                 | 0 到 4 的整数                              | `1`                                   | 植物上下各查找的层数                                                                                                                                                                                                                                                                              |
| `environments.<name>.growth.water.shape`               | 否                 | `"box"` 或 `"diamond"`                     | `"box"`                               | `box` 为植物周围的方形，`diamond` 为菱形，即两个水平距离之和不超过 `within`                                                                                                                                                                                                                       |
| `environments.<name>.growth.water.farmland`            | 否                 | `true` 或 `false`                          | `false`                               | `true`：植物下方的湿润耕地方块算作水，无需搜索，前提是 `fluids` 中有水。`false`：耕地不计为水                                                                                                                                                                                                     |
| `environments.<name>.growth.water.rain`                | 否                 | `true` 或 `false`                          | `false`                               | `true`：落在植物上的雨算作水。`false`：雨不计为水                                                                                                                                                                                                                                                 |
| `environments.<name>.growth.water.bonemeal`            | 否                 | `true` 或 `false`                          | `false`                               | `true`：对没有水的被覆盖植物使用骨粉会被拒绝，且不消耗骨粉。`false`：照常使用骨粉，并照常消耗                                                                                                                                                                                                     |
| `environments.<name>.growth.water.waiver`              | 否                 | `true` 或 `false`                          | `false`                               | `true`：环境的 `waiver` 适用于该植物时，取消对水的需求。`false`：水的需求保持不变                                                                                                                                                                                                                 |
| `environments.<name>.growth.water.breaks`              | 否                 | `true` 或 `false`                          | `false`                               | `true`：没有水的被覆盖植物会在下一次生长尝试时脱落并掉落战利品；茎会留下它的果实。`false`：没有水的植物保持原样                                                                                                                                                                                   |
| `environments.<name>.growth.sneak`                     | 否                 | 对象                                       | 无                                    | 玩家下蹲时催生附近的植物；以下各键都是可选的                                                                                                                                                                                                                                                      |
| `environments.<name>.growth.sneak.chance`              | 否                 | 大于 0 且至多为 1 的数                     | `0.25`                                | 每次下蹲时一株植物生长的概率                                                                                                                                                                                                                                                                      |
| `environments.<name>.growth.sneak.radius`              | 否                 | 整数，1 到 16                              | `3`                                   | 玩家左右两侧各延伸的格数                                                                                                                                                                                                                                                                          |
| `environments.<name>.growth.sneak.height`              | 否                 | 整数，0 到 2                               | `1`                                   | 玩家脚部上方和下方延伸的格数                                                                                                                                                                                                                                                                      |
| `environments.<name>.growth.sneak.blocks`              | 否                 | 方块 ID 或 `#名称` 的列表                  | 作物和树苗                            | 会生长的植物，取代默认范围（`#名称` 为方块标签）                                                                                                                                                                                                                                                  |
| `environments.<name>.growth.sneak.except`              | 否                 | 方块 ID 或 `#名称` 的列表                  | 无                                    | 永不生长的方块                                                                                                                                                                                                                                                                                    |
| `environments.<name>.growth.sneak.mode`                | 否                 | `"bonemeal"`、`"tick"`、`"auto"`           | `"bonemeal"`                          | 骨粉生长、随机刻，或能用骨粉时用骨粉、其他情况用随机刻                                                                                                                                                                                                                                            |
| `environments.<name>.growth.sneak.ticks`               | 否                 | 整数，1 到 16                              | `1`                                   | `tick` 和 `auto` 模式下每株植物的随机刻次数                                                                                                                                                                                                                                                       |
| `environments.<name>.growth.sneak.hunger`              | 否                 | 数，0 到 20                                | `0`                                   | 每次生长了东西的下蹲所消耗的饥饿值点数；低于它时下蹲被忽略                                                                                                                                                                                                                                        |
| `environments.<name>.growth.sneak.cooldown`            | 否                 | 整数，4 到 600                             | `10`                                  | 两次计入的下蹲之间的游戏刻数                                                                                                                                                                                                                                                                      |
| `environments.<name>.growth.sneak.most`                | 否                 | 整数，1 到 256                             | `64`                                  | 每次下蹲最多生长的植物数                                                                                                                                                                                                                                                                          |
| `environments.<name>.growth.sneak.particles`           | 否                 | `true` 或 `false`                          | `true`                                | `true`：生长的植物上显示骨粉火花。`false`：不显示火花                                                                                                                                                                                                                                             |
| `environments.<name>.growth.sneak.sound`               | 否                 | `true` 或 `false`                          | `false`                               | `true`：生长的植物上播放骨粉音效。`false`：不播放音效                                                                                                                                                                                                                                             |
| `environments.<name>.growth.sneak.gameModes`           | 否                 | `survival`、`creative`、`adventure` 的列表 | 三者皆是                              | 计入下蹲的游戏模式                                                                                                                                                                                                                                                                                |
| `environments.<name>.growth.sneak.items`               | 否                 | 物品 ID 或 `#名称` 的列表                  | 无                                    | 仅当任一手中持有匹配物品时下蹲才计入（`#名称` 为物品标签）                                                                                                                                                                                                                                        |
| `environments.<name>.growth.sneak.equipment`           | 否                 | 槽位到物品 ID 或 `#名称` 的对象            | 无                                    | 列出的每个槽位（`head`、`chest`、`legs`、`feet`、`mainhand`、`offhand`）都必须有匹配物品                                                                                                                                                                                                          |
| `environments.<name>.growth.sneak.enchantment`         | 否                 | 附魔 ID                                    | 无                                    | 每件匹配物品都必须带有该附魔                                                                                                                                                                                                                                                                      |
| `environments.<name>.growth.sneak.damage`              | 否                 | 整数，0 到 64                              | `0`                                   | 每生长一株植物，从每件匹配物品上扣除的耐久度                                                                                                                                                                                                                                                      |
| `environments.<name>.growth.sneak.grass`               | 否                 | `true` 或 `false`                          | `false`                               | `true`：副手持草方块时，范围内的泥土变为草。`false`：不会变化                                                                                                                                                                                                                                     |
| `environments.<name>.growth.sneak.toggle`              | 否                 | `true` 或 `false`                          | `false`                               | `true`：玩家可以用 `/rdplserver sneak` 为自己开关此效果。`false`：玩家不能开关此效果                                                                                                                                                                                                              |
| `environments.<name>.mobs`                             | 否                 | 对象                                       | 无                                    | 在环境开启期间改变生物                                                                                                                                                                                                                                                                            |
| `environments.<name>.mobs.entities`                    | 否                 | 实体 ID 或类别的列表                       | `["#monster"]`                        | ID，如 `minecraft:zombie`，或 `#monster`、`#creature`、`#ambient`、`#water_creature` 或 `#skeleton`                                                                                                                                                                                               |
| `environments.<name>.mobs.except`                      | 否                 | 实体 ID 或类别的列表                       | 无                                    | 即使 `entities` 涵盖，本块也不改变的生物                                                                                                                                                                                                                                                          |
| `environments.<name>.mobs.fireImmune`                  | 否                 | `true` 或 `false`                          | `false`                               | `true`：环境开启期间，生物不会着火                                                                                                                                                                                                                                                                |
| `environments.<name>.mobs.health`                      | 否                 | 大于 0 的数字                              | `1`                                   | 乘以最大生命值                                                                                                                                                                                                                                                                                    |
| `environments.<name>.mobs.damage`                      | 否                 | 0 或更大的数字                             | `1`                                   | 乘以近战攻击伤害                                                                                                                                                                                                                                                                                  |
| `environments.<name>.mobs.speed`                       | 否                 | 0 或更大的数字                             | `1`                                   | 乘以行走速度；`0` 使生物停在原地                                                                                                                                                                                                                                                                  |
| `environments.<name>.mobs.equipment`                   | 否                 | 栏位到物品的对象                           | 无                                    | 栏位有 `mainhand`、`offhand`、`head`、`chest`、`legs`、`feet`；只会填入空栏位                                                                                                                                                                                                                     |
| `environments.<name>.mobs.equipment.<slot>.item`       | 是                 | 物品 ID                                    | 无                                    | 给予的物品                                                                                                                                                                                                                                                                                        |
| `environments.<name>.mobs.equipment.<slot>.dropChance` | 否                 | 数字，0 到 1                               | `0.085`                               | 生物死亡时该物品掉落的概率                                                                                                                                                                                                                                                                        |
| `environments.<name>.mobs.effects`                     | 否                 | 对象列表                                   | 无                                    | 环境开启期间生物携带的药水效果                                                                                                                                                                                                                                                                    |
| `environments.<name>.mobs.vanish`                      | 否                 | true 或 false                              | `false`                               | `true`：环境结束时生物消失，永不消失的生物除外                                                                                                                                                                                                                                                    |
| `environments.<name>.mobs.targets`                     | 否                 | 实体 id 列表                               | 无                                    | 环境开启期间生物会追捕的目标，可以是生物，或 `minecraft:player`                                                                                                                                                                                                                                   |
| `environments.<name>.mobs.effectPool`                  | 否                 | 对象                                       | 无                                    | 环境首次影响到生物时，一次性给每个生物最多一个从 `effects` 中随机选出的效果；与 `effects` 一样，持续时间与环境相同，已有该药水效果的生物保留自己的                                                                                                                                                |
| `environments.<name>.mobs.effectPool.chance`           | 否                 | 0 到 1 的数                                | `1`                                   | 生物从池中获得效果的几率。`0.45` 会让 55% 的生物没有效果                                                                                                                                                                                                                                          |
| `environments.<name>.mobs.effectPool.effects`          | 是                 | 对象列表                                   | 无                                    | 效果池。每个条目接受 `potion`（必填）、`amplifier`（0 到 255，默认 `0`）和 `weight`（从 1 起的整数，默认 `1`）；按权重比例选出一个条目                                                                                                                                                            |
| `environments.<name>.loot`                             | 否                 | 表 ID 到表 ID 的对象                       | 无                                    | 环境开启期间，把列出的每张表换成给定的表                                                                                                                                                                                                                                                          |
| `environments.<name>.trades`                           | 否                 | 交易列表                                   | 无                                    | 条目格式同[交易](04-crafting-loot-and-trade.md#交易)；列出的职业的村民只提供这些交易，最高到其等级                                                                                                                                                                                                |
| `environments.<name>.trades[].profession`              | 是                 | 职业 ID                                    | 无                                    | `career`、`level`、`buy`、`buySecondary`、`sell`、`maxUses` 的格式同[交易](04-crafting-loot-and-trade.md#交易)                                                                                                                                                                                    |
| `environments.<name>.rules`                            | 否                 | 对象                                       | 无                                    | 环境开启期间的世界规则                                                                                                                                                                                                                                                                            |
| `environments.<name>.rules.dayLength`                  | 否                 | 大于 0 的整数                              | 维度自身的值                          | 一天的长度，仅限整个维度                                                                                                                                                                                                                                                                          |
| `environments.<name>.rules.weather`                    | 否                 | 字符串                                     | 无                                    | 固定为 `clear`、`rain` 或 `thunder`，仅限整个维度                                                                                                                                                                                                                                                 |
| `environments.<name>.rules.weatherSpeed`               | 否                 | 数字，0 到 100                             | `1`                                   | 天气变化的快慢，仅限整个维度                                                                                                                                                                                                                                                                      |
| `environments.<name>.rules.thunderSpeed`               | 否                 | 0 到 100 的数字                            | `1`                                   | 雷暴之间平静期结束的速度；`0` 则不开始任何雷暴；仅作用于整个维度，因此在没有 `biomes` 的季节环境中按季节计算                                                                                                                                                                                      |
| `environments.<name>.rules.difficulty`                 | 否                 | `peaceful`…`hard`                          | 无                                    | 难度，仅限整个维度                                                                                                                                                                                                                                                                                |
| `environments.<name>.rules.localDifficulty`            | 否                 | 数字，0 到 6.75                            | 原版的值                              | 局部难度                                                                                                                                                                                                                                                                                          |
| `environments.<name>.rules.sleep`                      | 否                 | 布尔值                                     | `true`                                | `true`：玩家可以睡觉。`false`：任何人都无法睡觉                                                                                                                                                                                                                                                   |
| `environments.<name>.rules.wakeAt`                     | 否                 | 整数，0 到 23999                           | `0`                                   | 睡眠结束的时间，仅限整个维度                                                                                                                                                                                                                                                                      |
| `environments.<name>.rules.gameRules`                  | 否                 | 游戏规则到值的对象                         | 无                                    | 环境开启期间的游戏规则，仅作用于整个维度；管理员保存的 `/gamerule` 更改优先                                                                                                                                                                                                                       |
| `environments.<name>.rules.daylight`                   | 否                 | 0 到 1 的数字                              | `1`                                   | 按服务器判定的太阳亮度进行缩放；`0` 会让生物、床和传感器把白天当作黑夜，仅作用于整个维度                                                                                                                                                                                                          |
| `environments.<name>.rules.rain`                       | 否                 | `default`、`never`、`always`               | `default`                             | 环境开启期间哪里下雨；跟随 `biomes`。`never`：这里不会下雨。`always`：只要世界在下雨，这里无论什么生物群系都会下雨，且不会变成雪。天气本身不变                                                                                                                                                    |
| `environments.<name>.rules.snow`                       | 否                 | 对象                                       | 无                                    | 环境开启期间的雪和冰；跟随 `biomes`                                                                                                                                                                                                                                                               |
| `environments.<name>.rules.snow.place`                 | 否                 | `default`, `biome`, `any`, `never`         | `default`                             | 雪在哪里积累：按维度设定、仅按寒冷生物群系判定、每个生物群系、或哪里都不积                                                                                                                                                                                                                        |
| `environments.<name>.rules.snow.freeze`                | 否                 | `default`, `biome`, `any`, `never`         | `default`                             | 水在哪里结冰，同上                                                                                                                                                                                                                                                                                |
| `environments.<name>.rules.snow.whenDry`               | 否                 | 布尔值                                     | `false`                               | `true`：即使不下雨，雪也会在玩家周围积累。`false`：雪只在下雨时积累                                                                                                                                                                                                                               |
| `environments.<name>.rules.snow.melt`                  | 否                 | `never`, `always`, `warm`                  | `never`                               | `always` 会在玩家周围融化 `meltBlocks`，不论光照或生物群系。`warm` 只在计入高度和 `chill` 后温度不低于 0.15 的地方融化，因此高山顶会保留积雪                                                                                                                                                      |
| `environments.<name>.rules.snow.meltChance`            | 否                 | 大于 0、至多 1 的数字                      | `0.0625`                              | 被检查的立柱融化的概率                                                                                                                                                                                                                                                                            |
| `environments.<name>.rules.snow.meltArea`              | 否                 | `players`、`loaded`                        | `players`                             | `players` 在玩家周围融化；`loaded` 在每个已加载的区块中融化                                                                                                                                                                                                                                       |
| `environments.<name>.rules.snow.meltBlocks`            | 否                 | 方块 ID 列表                               | `["minecraft:snow", "minecraft:ice"]` | 融化的内容：雪层减少一层，冰变成水（有 `waterVaporizes` 时直接消失），其他方块被移除                                                                                                                                                                                                              |
| `environments.<name>.raids`                            | 否                 | 对象                                       | 无                                    | 改变袭击：`every`、`start`、`waves` 和 `points`                                                                                                                                                                                                                                                   |
| `environments.<name>.raids.every`                      | 否                 | 大于 0 的整数                              | 无                                    | 玩家在此度过多少刻后，袭击在其身边开始。需要 `start`                                                                                                                                                                                                                                              |
| `environments.<name>.raids.start`                      | 有 `every` 时是    | 袭击 id 或其列表                           | 无                                    | 时钟发起的袭击，或时钟从中随机选取的袭击列表                                                                                                                                                                                                                                                      |
| `environments.<name>.raids.waves`                      | 否                 | 数字，大于 0，最大 100                     | `1`                                   | 乘以袭击派出的波数                                                                                                                                                                                                                                                                                |
| `environments.<name>.raids.points`                     | 否                 | 数字，0 到 100                             | `1`                                   | 乘以获胜的袭击发放的积分                                                                                                                                                                                                                                                                          |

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
    "autumnlocal": { "biomes": ["minecraft:plains"], "sky": { "grassTint": "#E0A040", "foliageTint": "#FF0000" } },
    "winter": { "growth": { "crops": 0.0 }, "sky": { "snowColor": "#D8E8FF" } }
  }
}
```

`order` 的每一项给出一个环境名，或一组一起切换的名称列表，各项轮流生效，每项持续 `days` 天，轮完一圈后重新开始。列表中只能有一个覆盖整个维度的环境，其余的需要 `biomes`，如上面的 `autumnlocal`。`environments` 块必须位于同一个维度文件中。

一天等于主世界时钟的 24000 刻，与卡片触发器 `day` 计数的天相同，不管季节设在哪个维度。第 0 天开始第一个季节。无论维度是否已加载，服务器每秒检查一次：季节更替时，它关闭上一个季节的环境，开启下一个季节的环境，并在日志中写下 `Dimension X enters the season 'name' on day N`，名称取该项的第一个名字。它只会改动 `order` 中列出的名称。

移动时钟的命令或床也会移动季节，世界加载时进入其所在日对应的季节。手动切换的环境会保持到下一次季节更替。生物群系环境叠加在维度自身的设置上，而不是季节上，因此需要保留的色调必须在其中重复写出。`rules.weatherSpeed` 只在主世界或带有 `weather.cycle` 的维度中生效。

轨道会为一组生物群系提供各自的周期，以代替 `order`：

```json
{
  "seasons": {
    "days": 2,
    "order": ["spring", "summer", "autumn", "winter"],
    "tracks": [
      { "biomes": ["minecraft:desert", "minecraft:jungle", "minecraft:badlands", "minecraft:savanna"], "days": 4, "order": ["dry", "wet"] }
    ]
  },
  "environments": {
    "dry": { "growth": { "crops": 0.0 } },
    "wet": { "growth": { "crops": 1.5 } }
  }
}
```

`exclude` 列出生物群系，写法与 `biomes` 相同（可用名称或 `#tag`），在这些群系中季节环境不作用于植物生长，也不作用于草、树叶和桦树的着色：不会因季节（无论是其自身的、轨道的还是生物群系环境的）获得生长速度，也不会改变普通的生物群系颜色。维度自身的着色和你手动切换的环境仍然生效，天空仍照常随季节变化。季节的 `rules`、`spawning` 和 `raids` 块同样如此，除非 `excludeRules` 为 `true`：此时被排除的生物群系也不会从季节获得这些设置。`exclude` 优先于轨道中指定同一生物群系的设置。

```json
{
  "seasons": { "days": 2, "order": ["spring", "winter"], "exclude": ["#minecraft:is_ocean"], "excludeRules": true }
}
```

| 键                     | 必需              | 值                                 | 默认值      | 作用                                                                                                                                                                                                                                                           |
| ---------------------- | ----------------- | ---------------------------------- | ----------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `seasons`              | 否                | 对象                               | 无          | 按年周期开启和关闭维度的环境                                                                                                                                                                                                                                   |
| `seasons.days`         | 有 `seasons` 时是 | 大于 0 的整数                      | 无          | 每个季节持续的天数                                                                                                                                                                                                                                             |
| `seasons.start`        | 否                | 整数                               | 0           | 循环向前偏移的天数；负数则向后偏移                                                                                                                                                                                                                             |
| `seasons.clock`        | 否                | `worldTime`、`totalTime`、`ownDay` | `worldTime` | 季节以什么计算天数：主世界的时间、世界已运行的游戏刻，或一个保存的独立日计数器                                                                                                                                                                                 |
| `seasons.tracks`       | 否                | 轨道对象列表                       | 无          | 拥有各自周期的生物群系。每个轨道包含 `biomes`（必需，生物群系 ID 列表）、`days`（大于 0，默认为 `seasons.days`）和 `order`（必需，写法与 `seasons.order` 相同）。轨道所指的环境不能同时出现在 `seasons.order` 或其他轨道中；违反此规则的轨道会被记入日志并跳过 |
| `seasons.order`        | 有 `seasons` 时是 | 环境名或名称列表组成的列表         | 无          | 季节的先后顺序。列表项会让其中的环境一起切换                                                                                                                                                                                                                   |
| `seasons.exclude`      | 否                | 生物群系名称列表                   | 无          | 季节不改变生长速度，也不改变草、树叶和桦树色调的生物群系                                                                                                                                                                                                       |
| `seasons.excludeRules` | 否                | 布尔值                             | `false`     | `true`：季节的 `rules`、`spawning` 和 `raids` 同样不作用于被排除的生物群系。`false`：这些设置生效                                                                                                                                                              |

### 季节时钟

*物品*

带有 `seasonClock` 的物品就是季节时钟。它的模型通过两个谓词读取季节，右键会告诉持有者当前是哪个季节、是这个季节的第几天。

`<namespace>/items/*.json`

```json
{
  "seasonClock": { "dimension": "minecraft:overworld", "message": true },
  "variants": {
    "season_clock": {
      "maxSize": 1
    }
  }
}
```

它的模型 `assets/mypack/models/item/season_clock.json` 为四个季节各配一帧：

```json
{
  "parent": "item/generated",
  "textures": { "layer0": "mypack:item/clock_spring" },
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
| `seasonClock.dimension` | 否   | 维度 ID       | 持有者所在的维度 | 显示哪个维度的季节                                                                        |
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
    "dimension": "minecraft:overworld",
    "output": { "spring": 3, "summer": 6, "autumn": 9, "winter": 12 }
  },
  "variants": { "season_sensor": { "hardness": 1.0, "resistance": 5 } }
}
```

它的方块状态 `assets/mypack/blockstates/season_sensor.json` 为 0 到 15 的每个强度各写一项：

```json
{
  "variants": {
    "power=0": { "model": "mypack:block/season_sensor_0" },
    "power=1": { "model": "mypack:block/season_sensor_1" },
    "power=15": { "model": "mypack:block/season_sensor_15" }
  }
}
```

| 键                       | 必需           | 值                              | 默认值             | 作用                                                                                              |
| ------------------------ | -------------- | ------------------------------- | ------------------ | ------------------------------------------------------------------------------------------------- |
| `seasonSensor`           | 使用该类型时是 | 对象                            | 无                 | 按季节输出红石信号的方块                                                                          |
| `seasonSensor.dimension` | 否             | 维度 ID                         | 方块自己所在的维度 | 读取哪个维度的季节                                                                                |
| `seasonSensor.output`    | 否             | 对象，季节名对应 1 到 15 的强度 | 在各季节间平均分配 | 每个季节的强度。省略的季节得到 `(序号 + 1) * 15 / 季节数` 向下取整的值，四个季节就是 3、7、11、15 |
| `seasonSensor.others`    | 否             | 整数，0 到 15                   | 平均分配           | 为 `output` 未列出的每个季节提供的功率。`0` 表示不提供                                            |

强度就是方块状态 `power`，所以方块状态要为它的 16 个值各写一个变种。维度没有季节时，它保持为 0。`output` 里的季节以其 `order` 条目中第一个环境的名称来称呼。

### Ad Astra 行星

*维度*

`<namespace>/dimensions/*.json`

`adastra` 块写在维度文件中，会使该维度成为 Ad Astra 星球界面上的一颗行星或卫星，从而可以乘火箭前往。这需要安装 Ad Astra，没有它时此块被跳过，日志中会说明。只有资源包自己制作的维度才会使用该块，已有的维度（如 `minecraft:overworld`）不会。块之外的内容，即天空、物理、时间和天气，仍属于该维度本身，有无 Ad Astra 都以相同方式工作。`RDPLExampleAdAstra.zip`（命名空间 `rdplplanets`）中有一个可用的资源包。

```json
{
  "physics": { "gravity": 0.4 },
  "adastra": {
    "kind": "planet",
    "parent": "mypack:ember",
    "tier": 2,
    "minTier": 2,
    "reachable": true,
    "launchFrom": ["minecraft:overworld"],
    "atmosphere": {
      "breathable": false,
      "temperature": 0.6,
      "corrosive": true
    },
    "solarEnergy": 1.6,
    "exitHeight": 800,
    "landingHeight": 900,
    "fuelMultiplier": 0.9,
    "name": "cinder",
    "distance": 0.75,
    "orbitTime": 2.5
  }
}
```

| 键               | 必需       | 值                          | 默认值         | 作用                                                                                                                                                                          |
| ---------------- | ---------- | --------------------------- | -------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `kind`           | 否         | `planet`、`moon`、`station` | `planet`       | 该维度是什么。[空间站](#ad-astra-空间站) 有自己的一节。`asteroids` 会被跳过，因为 Ad Astra 没有小行星维度                                                                     |
| `parent`         | 卫星时必需 | 名称                        | 行星时为 `sol` | 行星所属的恒星系：`sol` 表示 Ad Astra 自己的太阳系，或按 id（`mypack:ember`）或在维度命名空间中按路径指定的[资源包恒星系](#ad-astra-恒星系)。卫星所绕的行星，按 id 或路径指定 |
| `tier`           | 否         | 整数                        | `1`            | 行星所需的火箭等级                                                                                                                                                            |
| `minTier`        | 否         | 整数                        | `tier`         | 可以降落的最低火箭等级。两者都设置时以此为准                                                                                                                                  |
| `reachable`      | 否         | 布尔值                      | `true`         | `true`：写入该行星，它出现在星球界面上，火箭可以前往。`false`：不写入行星，因此它不在星球界面上，火箭也不会前往。它仍会在地图上占有一席之地                                   |
| `launchFrom`     | 否         | 维度 id 列表                | 无             | 火箭可以从哪些维度出发前往此行星。不是 id 的条目会被忽略并报错                                                                                                                |
| `solarEnergy`    | 否         | 浮点数，0 或更大            | `1.0`          | 太阳能板的输出。`1.0` 为主世界的输出                                                                                                                                          |
| `exitHeight`     | 否         | 整数，大于 0                | 见下文         | 火箭离开此维度时离开的高度                                                                                                                                                    |
| `landingHeight`  | 否         | 整数，大于 0                | 见下文         | 玩家抵达的高度                                                                                                                                                                |
| `fuelMultiplier` | 否         | 浮点数，0 或更大            | `1.0`          | 火箭从此处起飞时消耗的燃料倍数                                                                                                                                                |

该块还接受[地图键](#ad-astra-地图键)，用来把此天体放到恒星系的地图上。

| `atmosphere` 键 | 必需 | 值              | 默认值  | 作用                                                                                                                                                                                                    |
| --------------- | ---- | --------------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `breathable`    | 否   | 布尔值          | `false` | 玩家能否不穿宇航服呼吸：`true` 能，`false` 需要穿宇航服                                                                                                                                                 |
| `temperature`   | 否   | 浮点数，-1 到 1 | `0`     | `0` 为 22 摄氏度，`1` 为 71，`-1` 为 -51，两者之间的值在两侧均匀分布。超出该范围时取端点值                                                                                                              |
| `corrosive`     | 否   | 布尔值          | `false` | `true`：会降酸雨。该维度的生物群系会加入 Ad Astra 的 `ad_astra:has_acid_rain` 标签，因此 `biomes.source` 必须为 `single` 或 `list`；使用其他来源时没有生物群系会加入，日志中会说明。`false`：不会降酸雨 |

重力为该维度自身的 `physics.gravity` 乘以 9.807，由 Ad Astra 应用。每颗行星或卫星还会得到一个空的轨道维度 `<namespace>:<path>_orbit`，火箭通过向上飞行到达它：没有氧气、没有重力、温度为零下 270 度，太阳能功率为 32。若某个天体无法写入（因为其维度不是资源包生成的维度，或其轨道无法生成），它就得不到行星，日志中会说明原因。

**高度。** Ad Astra 对离开行星、降落、从轨道抵达以及从轨道坠落都使用一个固定高度 600（即其 `atmosphereLeave` 设置）。省略的 `exitHeight` 或 `landingHeight` 取 600 与该维度建造上限加 280 中的较大者，使高维度的火箭保持在建造上限之上。值为 0 或更小时会记入日志，并使用默认值。隐藏只是视觉效果：`exitHeight` 大于 600 时，火箭及其乘客在 600 与出发高度之间不绘制；小于 600 时则从不隐藏。

**名称。** Ad Astra 用语言键 `planet.<namespace>.<path>` 显示行星，用 `planet.<namespace>.<path>_orbit` 显示其轨道。恒星系使用 `solar_system.<namespace>.<path>`。把它们写入资源包的语言文件。

### Ad Astra 恒星系

*维度*

`<namespace>/celestial/*.json`

此处的文件是一个恒星系，或是一颗行星、卫星或小行星带，它们位于资源包恒星系的地图上，但没有可以降落的地方。这需要安装 Ad Astra，没有它时这些文件会被忽略。可以降落的天体是带有 [`adastra` 块](#ad-astra-行星)的维度，它用同样的地图键自行定位。地图上的附加内容只绘制在资源包恒星系上。在 `sol` 周围，Ad Astra 会根据其行星数据绘制自己的太阳系，因此那里的仅地图天体不会被绘制。

```json
{
  "kind": "system",
  "name": "ember",
  "requires": ["mypack"],
  "star": {
    "icon": "ad_astra:textures/environment/sun.png",
    "relativeSize": 1.2
  }
}
```

```json
{
  "kind": "planet",
  "name": "ash",
  "parent": "mypack:ember",
  "icon": "ad_astra:textures/environment/mars.png",
  "relativeSize": 0.5,
  "distance": 1.4,
  "orbitTime": 2.5,
  "ring": "mypack:textures/gui/ash_ring.png",
  "ringSize": 2.5
}
```

```json
{
  "kind": "moon",
  "name": "clinker",
  "parent": "ash"
}
```

```json
{
  "kind": "planet",
  "name": "slag",
  "parent": "mypack:ember",
  "distance": 2.0,
  "beltWidth": 0.15,
  "ringColor": "8A8A8A"
}
```

| 键         | 必需 | 值                             | 默认值 | 作用                                                                                                   |
| ---------- | ---- | ------------------------------ | ------ | ------------------------------------------------------------------------------------------------------ |
| `kind`     | 是   | `system`、`planet`、`moon`     |        | 此文件生成什么。`subsystem` 和 `override` 会被跳过并在日志中注明，其他值则不放到地图上                 |
| `star`     | 否   | 对象                           |        | 恒星系的恒星，绘制在其中心。它接受 `icon`（默认为 Ad Astra 的太阳图片）和 `relativeSize`（默认 `1.0`） |
| `requires` | 否   | 模组 id 或资源包命名空间的列表 | 无     | 除非全部存在，否则跳过此文件                                                                           |

`system` 还接受 `name` 和 `ringColor`。行星或卫星接受下面的地图键。若其恒星系没有任何 `celestial/` 文件定义，该天体不放到地图上，日志中会说明。为 1.12.2 编写、而本版本不读取的键（`galaxy`、`galaxyImage`、`mapPosition`、`subsystem`、`scaledDistance`、`galaxyspace`、`extraplanets`）会被跳过，并在日志中注明。

### Ad Astra 地图键

*维度*

无论是 `celestial/` 文件还是维度的 `adastra` 块，每个天体都用这些键把自己放到地图上。

| 键             | 必需       | 值             | 默认值                              | 作用                                                                                                                                            |
| -------------- | ---------- | -------------- | ----------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`         | 否         | 字符串         | 文件或维度的名称                    | 除了 id 和路径之外，`parent` 还可以用它指代该天体。空名称会使该天体不放到地图上                                                                 |
| `parent`       | 卫星时必需 | 名称           | 行星为 `sol`                        | 行星所绕的恒星系，或卫星所绕的行星，可以用 id、路径或 `name` 指定。没有父级的卫星不放到地图上                                                   |
| `icon`         | 否         | 贴图路径       | Ad Astra 的火星图片，卫星为月球图片 | 地图上的图片                                                                                                                                    |
| `relativeSize` | 否         | 浮点数         | `1.0`，卫星为 `0.2667`              | 它在地图上的大小                                                                                                                                |
| `distance`     | 否         | 浮点数         | `1.0`，卫星为 `13`                  | 它绕行的距离                                                                                                                                    |
| `orbitTime`    | 否         | 浮点数         | `1.0`，卫星为 `100`                 | 地图上绕行一周所需的时间。`0` 或更小则保持静止                                                                                                  |
| `phaseShift`   | 否         | 浮点数，弧度   | `0`                                 | 它在轨道上的起始位置                                                                                                                            |
| `ring`         | 否         | 贴图路径       | 无                                  | 单独的环形图片，斜视所见，宽大于高，绘制在地图上天体的周围，一部分在其后、一部分在其前                                                          |
| `ringSize`     | 否         | 浮点数，0.1 起 | `2.5`                               | 环的宽度，为地图上天体宽度的倍数                                                                                                                |
| `ringFront`    | 否         | 文本           | `bottom`                            | `ring` 图片的哪一半从天体前方经过：`bottom`、`top`、`left` 或 `right`。其他值会记入日志，并使用 `bottom`                                        |
| `ringColor`    | 否         | 十六进制颜色   | `19E599`                            | 轨道线                                                                                                                                          |
| `beltWidth`    | 否         | 浮点数，0 起   | `0`                                 | 大于 `0` 时该天体为小行星带：一条以 `distance` 的单位计、该宽度的带，以其轨道为中心，边缘和填充颜色为 `ringColor`，不绘制天体，也没有绕行的天体 |

**小行星带。** Ad Astra 没有小行星维度，因此小行星带只绘制在地图上。给 `celestial/` 文件写上 `beltWidth`，如上面最后一个例子。`adastra` 块中写有 `"kind": "asteroids"` 的维度会被当作行星跳过，而该维度本身仍作为普通维度加载。

### Ad Astra 空间站

*维度*

`<namespace>/dimensions/*.json`

`adastra` 块中 `kind: "station"` 的维度文件，可以让玩家通过 Ad Astra 星球界面上的“+”按钮，在资源包行星或卫星的轨道上建造一座空间站。这需要安装 Ad Astra，没有它时此块被跳过，日志中会说明。

```json
{
  "adastra": {
    "kind": "station",
    "parent": "cinder",
    "tier": 2,
    "recipe": {
      "minecraft:iron_block": 8,
      "#forge:ingots/tin": 24
    },
    "structure": "ad_astra:space_station"
  }
}
```

| 键          | 必需 | 值               | 默认值                               | 作用                                                                           |
| ----------- | ---- | ---------------- | ------------------------------------ | ------------------------------------------------------------------------------ |
| `kind`      | 是   | `station`        |                                      | 使该文件成为空间站                                                             |
| `parent`    | 是   | 名称             |                                      | 它所绕的行星或卫星：资源包维度制作的、可以到达的那颗，按 id 或路径指定         |
| `tier`      | 否   | 整数             | 父行星的                             | 可以到达空间站的火箭等级                                                       |
| `minTier`   | 否   | 整数             | `tier`                               | 同上，两者都设置时以此为准                                                     |
| `recipe`    | 否   | 配料与数量的对象 | Ad Astra 的 `earth_orbit` 空间站配方 | 建造空间站的花费。配料为 `namespace:item` 或 `#namespace:tag`，数量为 1 或更多 |
| `structure` | 否   | 结构 id          | `ad_astra:space_station`             | 在轨道上建造的结构                                                             |

空间站的世界始终是 RDPL 的虚空轨道世界，建造范围为 -64 到 320，因此 `terrain` 和 `biomes` 会被忽略，并在日志中报错。空间站和行星一样是轨道：没有氧气、没有重力、温度为零下 270 度，太阳能功率为 32。该维度的键即为空间站的键，其名称取自 `planet.<namespace>.<path>`。

**空间站不做的事。**

- 空间站不会出现在 Ad Astra 的地图上。Ad Astra 把它列在所属行星的页面上。
- `recipe` 中的物品 id 只检查其格式。如果某个物品未知，Ad Astra 会在重新加载时拒绝整个配方。
- 带有元数据（`namespace:item:meta`）的配料，或单独的矿物词典名称，会被逐个键拒绝，日志中会说明。
- `showName` 和 `checklist` 不起作用。
- 被拒绝的空间站，即 `parent` 有误的，或在已有空间站的父级上再建的第二座，仍会作为普通虚空维度加载，但不会有行星条目。

**天空。** 不做设置时，空间站从 Ad Astra 获得以下天空：

| 部分     | 默认值                                                                     |
| -------- | -------------------------------------------------------------------------- |
| 太阳     | Ad Astra 的太阳，大小为 9，随昼夜在天空中移动                              |
| 父天体   | 父天体的地图 `icon`，没有则为 Ad Astra 的月球图片，大小为 80，固定在天空中 |
| 星星     | 13000 颗，亮度 0.6                                                         |
| 云       | 绘制                                                                       |
| 雾与天气 | 无                                                                         |

维度设置了任何天空外观键时，绘制的是 RDPL 的天空，而父天体由资源包通过 `sky.bodies` 自行绘制。

## 传送门与闸门

*世界*

`<namespace>/blocks/*.json`

传送门就是一个普通的方块定义，所以路径规则相同，每个变种都是一个传送门方块。

`portal` 方块带有一个 `portal` 部分：

```json
{
  "type": "portal",
  "material": "portal",
  "portal": {
    "dimension": "mypack:ruby_world",
    "returnDimension": "minecraft:overworld",
    "gate": "mypack:ruby_gate",
    "cooldown": 60,
    "platform": true,
    "platformBlock": "mypack:ruby_block",
    "sound": "block.portal.travel",
    "owned": true,
    "walkIn": false
  },
  "variants": { "ruby_portal": { "hardness": -1, "light": 11 } }
}
```

| 键                | 必需 | 值                              | 默认值                | 作用                                                                                                                                                                                                                                     |
| ----------------- | ---- | ------------------------------- | --------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `dimension`       | 是   | 维度 id                         |                       | 它把你送到哪里                                                                                                                                                                                                                           |
| `returnDimension` | 否   | 维度 id                         | `minecraft:overworld` | 返回时传送到的维度，或当 `returnTo` 为 `origin` 且出发地未知或已不存在时的备用维度                                                                                                                                                       |
| `returnTo`        | 否   | `fixed` 或 `origin`             | `fixed`               | `fixed` 总是把你送回 `returnDimension`。`origin` 把你送回来时的维度，下界与末地也算在内                                                                                                                                                  |
| `landing`         | 否   | `surface` 或 `same`             | `surface`             | `surface` 落在最高的实心方块上。`same` 落在离开时的同一高度（距离按维度缩放的方式换算），落在传送门周围挖出的一间带地板的房间里                                                                                                          |
| `sameHeight`      | 否   | `absolute` 或 `window`          | `absolute`            | 配合 `landing` 为 `same` 时：`absolute` 保持离开时的高度，并限制在抵达世界的地板与天花板之间。`window` 还会加上抵达世界的地形偏移，适用于陆地比离开的世界更高或更低的 Rubic 世界                                                         |
| `avoidStructures` | 否   | 布尔值                          | `false`               | `true`：抵达点会远离会重生的结构和地牢的位置。`false`：可能落在其中。无论哪种情况，抵达点都不会覆盖箱子、刷怪笼或不可破坏的方块，并会在其框架会覆盖时让开                                                                                |
| `torches`         | 否   | 布尔值                          | `false`               | `true`：`landing` 为 `same` 且 `platform` 为 `true` 时，房间里放两支火把。`false`：不放火把                                                                                                                                              |
| `useRange`        | 否   | 整数，单位为格                  | `0`                   | 大于 0 时，玩家必须站在传送门的高度附近，且在这么多格之内才能使用。`0` 关闭此规则                                                                                                                                                        |
| `mounted`         | 否   | 布尔值                          | `true`                | 骑乘着东西的玩家能否使用它：`true` 能，`false` 不能                                                                                                                                                                                      |
| `entities`        | 否   | `players`、`all` 或实体名称列表 | `players`             | 可以进入的对象。`players`：只有玩家。`all`：所有实体。像 `["minecraft:pig"]` 这样的列表：玩家和这些实体。玩家以外的实体忽略 `allow`、`gate` 和坐骑提示，并且在再次通过前要等待 `cooldown`                                                |
| `gate`            | 否   | 闸门名称                        | 无                    | 必须处于开启状态才能通过的闸门                                                                                                                                                                                                           |
| `cooldown`        | 否   | 整数，单位为刻                  | `60`                  | 同一名玩家再次使用前的等待时间                                                                                                                                                                                                           |
| `platform`        | 否   | 布尔值                          | `true`                | `true`：抵达时建造一个落脚平台。使用 `landing` 为 `same` 时，它就是落脚房间的地板。`false`：抵达时不建平台                                                                                                                               |
| `platformBlock`   | 否   | 方块名称                        | 石头                  | 该平台由什么方块构成                                                                                                                                                                                                                     |
| `sound`           | 否   | 音效名称                        | 无                    | 通过时播放。参见[音效名称](11-reference.md#值列表)                                                                                                                                                                                       |
| `owned`           | 否   | 布尔值                          | `true`                | `true`：只有点燃或建造它的人才能破坏它，且它免疫爆炸。`false`：任何人都可以破坏它，且它不免疫爆炸                                                                                                                                        |
| `walkIn`          | 否   | 布尔值                          | `false`               | `true`：走进方块即可传送，就像下界传送门那样。`false`：需用手使用                                                                                                                                                                        |
| `allow`           | 否   | `owner`、`team` 或 `everyone`   | `everyone`            | 谁可以使用它。`owner`：只有点燃或建造它的玩家。`team`：所有者以及所有者计分板队伍中的玩家。`everyone`：任何玩家。没有记录所有者的传送门（例如由流体点燃的）允许所有人进入。被拒绝的玩家会收到“This portal belongs to another player”提示 |

### 传送门框架

*传送门与闸门*

`<namespace>/portalframes/*.json`

文件路径就是框架的注册名，维度随后在 `frames` 中引用它。

框架只是玩家需要搭建之物的一幅图样，仅此而已：它说明哪些方块构成边框、洞口在哪里，而不说明传送门通向何处。这是有意为之，因为维度是认领框架而不是拥有框架，两个维度可以认领同一个框架。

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
| `axis`      | 否   | `vertical`、`horizontal` 或 `both` | `vertical` | 是像下界传送门那样竖立、像末地传送门那样平躺，还是两者皆可   |
| `legend`    | 是   | 单个字符到方块的对象               | 无         | 各行可以使用的方块。带状态的方块名称的读取方式与其他地方相同 |
| `rows`      | 是   | 字符串列表                         | 无         | 图样，最上面一行写在最前                                     |
| `maxWidth`  | 否   | 整数                               | `21`       | `*` 最多能拉伸到的洞口宽度                                   |
| `maxHeight` | 否   | 整数                               | `21`       | `*` 最多能拉伸到的洞口高度                                   |

有三个字符不代表方块。`.` 是传送门所在的洞口，没有洞口的框架会被拒绝。空格表示框架不关心的格子，因此 L 形的边框可以通过把角落留空来绘制。`*` 表示重复：整行只有 `*` 的行会按玩家搭建的次数重复其上一行，行内的 `*` 则以同样的方式重复它前面的字符。它可以一次也不重复，所以把图样中每个 `*` 都划掉后读出的就是能点亮的最小形态，而上文的最大值则是最大形态。不含 `*` 的图样是精确的，玩家必须原样搭建，不能多也不能少。

竖立的框架可在任一水平轴上、以任一朝向被识别，因此建造者面朝哪个方向都无关紧要。平放的框架则会在四种旋转下都被识别。

**能有多大由资源包决定。** `maxWidth` 和 `maxHeight` 是 `*` 最多能拉伸到的洞口大小，下限以上任何更小的尺寸都会被接受，所以资源包可以决定它的传送门上限是原版的 21 还是 4。下限取决于玩家：竖立的框架要求洞口至少能达到宽 1、高 2，平放的至少 1 乘 1，永远达不到这一点的图样会在加载时被拒绝并在日志中留下一行，而不会变成一个谁也走不进去的框架。

**框架能拉伸得越多，查找它的代价就越高。** 行 `*` 和列 `*` 同时存在，意味着要尝试直到两个最大值的每一种组合，因此在两个方向上都能拉伸到 21 的框架就是 441 种图样。搜索会在耗时过长时放弃而不是卡死，并在日志中说明，这就是该调低最大值或去掉一处拉伸的信号。

**没有什么能阻止框架是用打火石点燃的黑曜石，但它具有优先权。** 框架会在物品执行自己的功能之前被查找，因此这样的框架会在本应出现下界传送门的地方开启资源包的维度。若要保留原版传送门，请换一种方块或另一种点火物。

### 用框架开启维度

*传送门与闸门*

`<namespace>/dimensions/*.json`

维度通过携带一个 `portal` 部分来经由框架开启。框架与点燃它的物品一起决定了是哪个维度，因此同一种框架形状可以根据点燃它所用的物品通向多个不同的地方。

```json
{
  "portal": {
    "frames": ["mypack:standing_gate"],
    "ignitedBy": "minecraft:flint_and_steel",
    "color": "#C77DFF",
    "return": "built",
    "gate": "mypack:ruby_gate",
    "cooldown": 60,
    "platform": true,
    "landing": "same",
    "torches": true,
    "returnTo": "origin",
    "sound": "block.portal.travel"
  }
}
```

| 键                | 必需 | 值                              | 默认值                      | 作用                                                                                                                                                                             |
| ----------------- | ---- | ------------------------------- | --------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `frames`          | 是   | 框架名称列表                    | 无                          | 能开启此维度的框架                                                                                                                                                               |
| `ignitedBy`       | 否   | 物品名称                        | `minecraft:flint_and_steel` | 玩家手持什么来点燃它                                                                                                                                                             |
| `ignitedByFluid`  | 否   | 流体方块名称                    | 无                          | 停留在或流入框架开口中的流体方块会点燃传送门。同时设置了 `ignitedBy` 时，两者任一都可点燃。未填写 `ignitedBy` 时，只有流体可以点燃                                               |
| `lightGate`       | 否   | 门名称                          | 无                          | 点燃框架的玩家必须打开的门，否则框架不会被点燃。带有 `lightGate` 的维度不能由 `ignitedByFluid` 点燃，因为流体没有可检查的玩家                                                    |
| `color`           | 否   | 十六进制颜色                    | 白色                        | 传送门绘制所用的颜色                                                                                                                                                             |
| `return`          | 否   | `built`、`player` 或 `none`     | `built`                     | 是否提供返回的路：自动建好、由玩家建造，或完全不提供                                                                                                                             |
| `returnDimension` | 否   | 维度 id                         | `minecraft:overworld`       | 返回时传送到的维度，或当 `returnTo` 为 `origin` 且出发地未知或已不存在时的备用维度                                                                                               |
| `gate`            | 否   | 闸门名称                        | 无                          | 必须处于开启状态才能通过的闸门                                                                                                                                                   |
| `cooldown`        | 否   | 整数，单位为刻                  | `60`                        | 同一名玩家再次通过前的等待时间                                                                                                                                                   |
| `returnTo`        | 否   | `fixed` 或 `origin`             | `fixed`                     | `fixed` 总是把你送回 `returnDimension`。`origin` 把你送回来时的维度，下界与末地也算在内                                                                                          |
| `landing`         | 否   | `surface` 或 `same`             | `surface`                   | `same` 落在离开时的高度，位于带地板的房间里                                                                                                                                      |
| `sameHeight`      | 否   | `absolute` 或 `window`          | `absolute`                  | 配合 `landing` 为 `same` 时：`absolute` 保持离开时的高度，并限制在抵达世界的地板与天花板之间。`window` 还会加上抵达世界的地形偏移，适用于陆地比离开的世界更高或更低的 Rubic 世界 |
| `avoidStructures` | 否   | 布尔值                          | `false`                     | `true`：抵达点会远离会重生的结构和地牢的位置。`false`：可能落在其中。无论哪种情况，抵达点都不会覆盖箱子、刷怪笼或不可破坏的方块，并会在其框架会覆盖时让开                        |
| `torches`         | 否   | 布尔值                          | `false`                     | `true`：`landing` 为 `same` 且 `platform` 为 `true` 时，房间里放两支火把。`false`：不放火把                                                                                      |
| `useRange`        | 否   | 整数，单位为格                  | `0`                         | 大于 0 时，玩家必须站在传送门高度附近才能使用                                                                                                                                    |
| `mounted`         | 否   | 布尔值                          | `true`                      | `true`：骑乘着东西的玩家可以使用它。`false`：骑乘着东西的玩家不可以使用                                                                                                          |
| `entities`        | 否   | `players`、`all` 或实体名称列表 | `players`                   | 可以进入的对象。`players`：只有玩家。`all`：所有实体。像 `["minecraft:pig"]` 这样的列表：玩家和这些实体。玩家以外的实体忽略 `allow` 和 `gate`                                    |
| `platform`        | 否   | 布尔值                          | `true`                      | `true`：抵达时建造一个落脚平台。使用 `landing` 为 `same` 时，它就是落脚房间的地板。`false`：抵达时不建平台                                                                       |
| `platformBlock`   | 否   | 方块名称                        | 石头                        | 该平台由什么方块构成                                                                                                                                                             |
| `sound`           | 否   | 音效名称                        | 无                          | 通过时播放。参见[音效名称](11-reference.md#值列表)                                                                                                                               |
| `owned`           | 否   | 布尔值                          | `false`                     | `true`：只有点燃它的人才能破坏它，且它免疫爆炸。`false`：任何人都可以破坏它                                                                                                      |
| `allow`           | 否   | `owner`、`team` 或 `everyone`   | `everyone`                  | 谁可以使用它。`owner`：只有点燃它的玩家。`team`：所有者以及所有者计分板队伍中的玩家。`everyone`：任何玩家。没有记录所有者的传送门允许所有人进入                                  |

站在洞口里的方块不由资源包编写。带有 `portal` 部分的维度会得到一个属于自己的方块，以游戏自带的传送门纹理按 `color` 绘制，走进去即可传送而无需用手使用，并且不可破坏。颜色会与纹理相乘，方式和 `tintindex` 一样，所以 `#C77DFF` 保留下界的紫色，而 `#4CFFB0` 会把它变成毒绿色。若想要完全不是原版纹理的传送门，请编写你自己的普通 `portal` 方块并配上自己的纹理，需要的话可以画成[像素图](03-blocks-and-items-1.md#以像素图编写的纹理)，其中 `tint` 可以在两种颜色之间渐变。

`return` 决定另一侧会发生什么。`built` 会按玩家搭建的尺寸建起同样的框架并点燃它，这与原版的行为一致。`player` 不建造任何东西，但允许在那边点燃同样的框架，所以回家的路需要自己去找并搭建。`none` 则完全拒绝在该维度点燃这个框架，这趟旅程是单程的。

**一个框架，多个维度。** 框架与点燃它的物品这一对组合决定了维度，所以同一个 `standing_gate`，用打火石点燃和用资源包自己的点火物点燃，会开启两个不同的地方，各有自己的颜色。两个维度认领同一个框架*并且*同一个物品是资源包的错误：第二个会被拒绝并在日志中说明，而不是让其中一个悄悄胜出。

破坏框架的任何一个方块都会使传送门熄灭，与原版一样。

### 闸门

*传送门与闸门*

`<namespace>/gates/*.json`

文件路径就是闸门的注册名，传送门方块随后在 `gate` 中引用它。没有 `dimension` 的闸门也可以隐藏天空中的天体。

下面一次列出了所有键。实际的文件只写需要的那些。

```json
{
  "dimension": "mypack:ruby_world",
  "name": "The Ruby Gate",
  "scope": "player",
  "teamless": "player",
  "open": false,
  "unlock": {
    "hold": "mypack:ruby_key",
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
  "stayMinutes": 20,
  "stayReset": "day",
  "stayMessage": "%dim%: %time% left",
  "stayWarn": [60, 30, 10, 5],
  "onExpire": { "exit": true, "function": "mypack:time_up", "message": "Your time in %dim% is up" },
  "dropOnLeave": { "keep": ["mypack:ruby_key"], "enderChest": true, "message": "Loot from %dim% stays behind" },
  "portalBlocks": ["mypack:ruby_portal"],
  "requires": ["mypack"]
}
```

| 键                | 必需 | 值                           | 默认值                           | 作用                                                                                                                                                                                                                                                                                                                                                      |
| ----------------- | ---- | ---------------------------- | -------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `dimension`       | 否   | 维度 id                      | 无                               | 它守卫的维度。没有它的闸门不守卫任何维度，只锁住指定它的[传送通道](03-blocks-and-items-1.md#传送通道)                                                                                                                                                                                                                                                     |
| `name`            | 否   | 字符串                       | 文件名                           | 显示给玩家                                                                                                                                                                                                                                                                                                                                                |
| `scope`           | 否   | `player`、`global`、`team`   | `player`                         | 一次针对一名玩家、针对整个世界，还是针对开启者的整个队伍（队伍指数据包 `<namespace>/teams` 文件夹中的一方；玩家可通过列在该方的 `players` 中、使用 `/rdplserver team join <名称>`（该方将 `joinable` 设为 false 时除外）、单独使用 `/rdplserver team join` 加入 `balance` 中人数最少的一方，或经 `picks` 抽取加入，见 [队伍](08-game-modes.md#谁会加入)） |
| `teamless`        | 否   | `player`、`refuse`           | `player`                         | 作用域为 `team` 时，不属于任何队伍的玩家如何处理：单独为其解锁，或拒绝通过                                                                                                                                                                                                                                                                                |
| `open`            | 否   | 布尔值                       | `false`                          | `true`：一开始就处于开启状态。`false`：一开始处于关闭状态                                                                                                                                                                                                                                                                                                 |
| `unlock`          | 否   | 对象                         |                                  | 什么能开启它。见下文                                                                                                                                                                                                                                                                                                                                      |
| `unlockedMessage` | 否   | 字符串                       | `%dim% is now open`              | 开启时显示                                                                                                                                                                                                                                                                                                                                                |
| `blockedMessage`  | 否   | 字符串                       | `You need %item% to enter %dim%` | 拒绝时显示                                                                                                                                                                                                                                                                                                                                                |
| `safeReturn`      | 否   | 布尔值                       | `false`                          | `true`：被拦回的玩家会被安置在他们试图离开的那个世界中的安全位置：若床或已充能的重生锚仍在，就放在其旁边，否则放在该世界的出生点。`false`：被拦回的玩家不会被安置在安全位置                                                                                                                                                                               |
| `requires`        | 否   | 模组 id 或资源包命名空间列表 | 无                               | 除非全部存在，否则跳过该闸门                                                                                                                                                                                                                                                                                                                              |
| `portalBlocks`    | 否   | 方块名称列表                 | 每个传送门                       | 将该闸门限定于这些传送门方块，这样一个维度就可以同时拥有一个受守卫的传送门和一个敞开的传送门                                                                                                                                                                                                                                                              |
| `environments`    | 否   | 环境名称列表                 | 无                               | 除非玩家所在位置有其中一个 [环境](#环境) 处于激活状态，否则闸门拒绝通过；每次检查闸门时都会读取。为空或不存在时不检查。在玩家所在的维度中读取                                                                                                                                                                                                             |
| `stayMinutes`     | 否   | 整数                         | 无                               | 闸门 `dimension` 的时间预算，单位为分钟。玩家在该维度中时，时间会以秒为单位递减，并随玩家在下线和重启后保留。预算用尽时，玩家会被送出，并在预算恢复之前拒绝再次进入该维度（见 `stayReset`）。需要 `dimension`；没有它，或值为 0 或更小，日志会说明，且该闸门没有预算                                                                                      |
| `stayReset`       | 否   | `never`、`day`、`visit`      | `never`                          | 何时归还已用的时间。`never`：不归还。`day`：主世界每个新的一天开始时。`visit`：玩家每次离开该维度后，因此每次拜访都从完整预算开始。其他任何词都会记入日志，并使用 `never`                                                                                                                                                                                 |
| `stayMessage`     | 否   | 字符串                       | `%dim%: %time% left`             | 预算减少时显示在动作栏上。`%dim%` 为闸门的 `name`，`%time%` 为剩余时间，以分钟和秒表示，例如 `0:30`                                                                                                                                                                                                                                                       |
| `stayWarn`        | 否   | 整数列表                     | `[60, 30, 10, 5, 4, 3, 2, 1]`    | 显示 `stayMessage` 的剩余秒数。空列表则从不显示。不是数字的条目会被跳过                                                                                                                                                                                                                                                                                   |
| `onExpire`        | 否   | 对象                         | 无                               | 预算用尽时发生的事。见下文                                                                                                                                                                                                                                                                                                                                |
| `seasonsIn`       | 否   | 维度名称                     | 玩家所在的维度                   | 仅在 `seasons` 时生效：读取季节时钟的资源包维度，例如 `mypack:ruby_realm`。环境始终按玩家所站的位置读取                                                                                                                                                                                                                                                   |
| `dropOnLeave`     | 否   | `true` 或对象                | 无                               | 标记玩家在该维度中获得的物品，并在其离开时将其掉落。`true` 采用下方所有默认值。需要 `dimension`；没有它则日志会说明，且不标记任何物品                                                                                                                                                                                                                     |
| `when`            | 否   | 对象                         | 无                               | 与卡片的 `when` 相同的条件，在玩家尝试通过时检查。其 `script` 成员（`script` 或 `scriptFile`，附带 `args` 和 `include`）在脚本返回假值时拒绝该玩家。脚本失败时不拒绝任何人                                                                                                                                                                                |

`unlock` 接受 `hold`（必须手持的物品）、`holdIn`（`inventory`，默认值；或 `contents`：设为 `contents` 时，物品即使装在玩家所携带的背包或其他容器物品中也计入，而不仅限于散放在物品栏里）、`consume` 及 `consumeCount`（`1`）、`craft`（必须已合成过的物品）、`smelt`（从熔炉中取出的物品）、`advancement`，以及 `killed`（一个实体名称，谁击杀了一个，闸门就为谁开启，因此可以让某个 Boss 持有通往一个世界的钥匙），当一个不够时可配合 `killedCount`（`1`），按 scope 的设定逐玩家或针对整个世界统计。`killedRank`（一个生物等级名称）只统计抽到该等级的生物的击杀。加上 `killedDrops`（一个物品名称）后，被计入的击杀会把该物品放到击杀者脚边而不是开启闸门，并让计数从头开始，因此钥匙可以再次获得，并交给从未战斗过的人；对同一物品使用 `hold` 或 `consume` 来设置闸门条件，即可使它成为钥匙。`%item%`、`%mob%` 和 `%dim%` 会自动填入。怪物掉落的钥匙在这里不需要任何特殊处理：给怪物设置掉落物，再用 `hold` 或 `consume` 设置闸门条件即可。`team`，以及 `objective` 搭配 `scoreAtLeast`，会为属于该计分板队伍、且在该目标中分数不低于该值的玩家开启闸门，这与卡片的 `when` 所用的条件相同；两者也可以单独使用。条件在玩家穿过时检查，满足后闸门会像其他解锁方式一样按其作用域开启。作用域为 `team` 时，解锁归开启者的队伍所有：队伍中的每个人都能通过，包括之后加入的玩家；不属于任何队伍的玩家开启时，只对自己开放。`teamAndScore` 决定这两项如何计算：`alone`（默认）时它们单独就能开启闸门；`with` 时它们成为附加条件，只有在满足另一个解锁键之后，且玩家同时属于该队伍并达到该分数，闸门才会开启。`killedTally` 设为 `team` 时，`killedCount` 会合计击杀者所在队伍的全部击杀，而不是按每名玩家各自计算（`player`，默认）；不属于任何队伍的击杀者仍单独计数。`teamless` 设为 `refuse` 时，作用域为 `team` 的闸门会拒绝不属于任何队伍的玩家，而不是让其只为自己解锁（`player`，默认）。

| 键             | 类型                      | 默认值      | 作用                                                                                               |
| -------------- | ------------------------- | ----------- | -------------------------------------------------------------------------------------------------- |
| `hold`         | 物品 ID                   | 无          | 玩家必须手持的物品                                                                                 |
| `holdIn`       | `inventory` 或 `contents` | `inventory` | `hold` 的查找范围：`inventory` 只查玩家的物品栏，`contents` 还包括玩家携带的背包或其他容器物品内部 |
| `smelt`        | 物品 ID                   | 无          | 玩家必须从熔炉中取出的物品                                                                         |
| `craft`        | 物品 ID                   | 无          | 玩家必须合成过的物品                                                                               |
| `consume`      | 物品 ID                   | 无          | 开门时从玩家身上取走的物品                                                                         |
| `consumeCount` | 整数，1 或以上            | `1`         | 取走的 `consume` 数量                                                                              |
| `advancement`  | 进度 ID                   | 无          | 玩家必须已达成的进度                                                                               |
| `killed`       | 实体 ID                   | 无          | 击杀该实体即可开门                                                                                 |
| `killedCount`  | 整数，1 或以上            | `1`         | 需要击杀 `killed` 的数量                                                                           |
| `killedRank`   | 生物等级名称              | 无          | 只统计击杀掷出该等级的生物                                                                         |
| `killedDrops`  | 物品 ID                   | 无          | 令计入的击杀在击杀者脚下掉落该物品，而不是开门                                                     |
| `team`         | 队伍名称                  | 无          | 玩家必须所属的计分板队伍                                                                           |
| `objective`    | 计分项名称                | 无          | `scoreAtLeast` 检查的计分项                                                                        |
| `scoreAtLeast` | 整数                      | 无          | 玩家在 `objective` 中需要达到的最低分数                                                            |

`unlock` 还接受 `worn`，即玩家必须穿戴的物品名称：穿在四个护甲槽中，或在安装了 Curios 时穿在 Curios 槽中。`worn` 接受不带元数据的物品 id，数据有改动的物品只有在名称为普通物品时才计入。玩家穿着它时，闸门对其开放。默认情况下，穿着该物品穿过传送门或传送通道，也会像其他解锁方式一样，永久解锁其作用域内的闸门。将 `unlock` 中的 `each` 设为 `true` 可关闭此行为：每次都必须穿着该物品，不记住任何内容，脱下后闸门重新关闭。当 `worn` 是闸门唯一的要求时，`blockedMessage` 中的 `%item%` 会显示该物品的名称。不存在的物品名称会记录日志，此时穿戴它也无法开启闸门。没有 `worn` 的 `each` 会记录日志，且不起任何作用。

```json
{
  "dimension": "mypack:ruby_world",
  "unlock": { "worn": "minecraft:iron_helmet", "each": true }
}
```

`unlock` 还接受 `data`，即一个同步值检查或其列表，写法见[同步数据](05-creatures-and-hazards.md#同步数据)。它不会打开闸门：这是玩家每次尝试通过时都会检查的额外条件，因此即使闸门已开放，或玩家已解锁它，只要某项检查不成立，仍会用 `blockedMessage` 将其挡回。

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

**留下的战利品。** 设置 `dropOnLeave` 后，玩家在该维度中拾取、合成、熔炼或从容器中取出的物品会被标记。玩家离开该维度时，身上每件被标记的物品都会掉落在他站立的位置，并在一小段延迟后才能再次拾取，同时显示 `message`。装在潜影盒或其他物品容器中的被标记物品同样计入，载有被标记物品的船或矿车无法离开。被标记的物品在掉落前带有一个标签，因此不会与未标记的物品堆叠。开启 `keepInventory` 的玩家死亡时，被标记的物品会掉落在死亡地点。玩家携带的内容指其物品栏、护甲和双手、所乘载具上的箱子，以及 Curios 所穿戴的槽位。`dropOnLeave` 接受以下键。

| 键           | 必需 | 值           | 默认值                         | 作用                                                                                                                               |
| ------------ | ---- | ------------ | ------------------------------ | ---------------------------------------------------------------------------------------------------------------------------------- |
| `keep`       | 否   | 物品名称列表 | 无                             | 永不被标记的物品，写作 `modid:name`，无论其数据如何都与该物品匹配。不是已知物品、或没有 `modid:` 的名称会记录日志并忽略            |
| `enderChest` | 否   | 布尔值       | `true`                         | `true`：玩家离开时，末影箱中被标记的物品也会掉落。`false`：它们留在末影箱中。开启 `keepInventory` 的死亡永远不会掉落末影箱中的物品 |
| `message`    | 否   | 字符串       | `Loot from %dim% stays behind` | 至少掉落一件物品时显示在动作栏上。`%dim%` 为闸门的 `name`，`%count%` 为物品数量。留空则不显示任何内容                              |

闸门也守卫游戏自带的维度：`dimension` 为 `minecraft:the_nether` 的闸门会挡在每一个下界传送门前面。

**传送通道用的闸门。** [传送通道](03-blocks-and-items-1.md#传送通道) 在 `gate` 中指定一个闸门，在该闸门对玩家开启之前，它一直保持锁定。scope、开启规则和消息与传送门相同。给同一网络的所有传送通道填同一个闸门，就能一次锁住整个网络。若要让玩家在传送通道旁消耗物品来开启闸门，请把该传送通道方块列入 `portalBlocks`，并给闸门设置 `consume` 物品。这样的闸门没有 `dimension`，传送通道方块这样指定它：`"gate": "mypack:northgate_network"`：

```json
{
  "name": "Northgate Network",
  "scope": "player",
  "unlock": { "consume": "minecraft:emerald", "consumeCount": 3 },
  "portalBlocks": ["mypack:northgate"]
}
```

`/rdplserver gate list` 对没有维度的闸门显示 `-`。

**Ad Astra。** 在 1.20.1 和 1.21.1 上，被闸门挡住的玩家在 Ad Astra 的星球界面上看不到闸门后的行星，且拒绝在那里降落。被闸门挡住的空间站建造会被服务器拒绝，但父天体被闸门挡住时，空间站的“+”按钮仍然显示。参见 [Ad Astra 行星](#ad-astra-行星)。

## 深层世界

*世界*

主世界可以比游戏默认的更高或更深，而地形下方开辟出的空间会由它自己的生成来填充。四个 `terrain` 键可以做到这一点，和其余的键一样写在世界模板的 `settings` 块中；资源包维度则在它自己的 `terrain` 中用 `minHeight` 和 `maxHeight` 来实现同样的效果。

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "worldMinHeight": -320,
    "worldMaxHeight": 320,
    "deepStone": "mypack:slate",
    "noiseCaves": "deep"
  }
}
```

| 键               | 值                                                | 默认值 | 作用                                                                                                                                                                                                                                         |
| ---------------- | ------------------------------------------------- | ------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `worldMinHeight` | 整数，16 的倍数，最低到 -2032                     | `-64`  | 主世界最低的方块。游戏自带的底部是 -64；更低就会在原版地形之下形成一个深层世界，那里是实心的石头，直到世界生成层把它挖开，或者 `noiseCaves` 把游戏的洞穴延伸下去。只通过生成的预设应用，所以在资源包之前创建的世界会保持原有高度             |
| `worldMaxHeight` | 整数，16 的倍数，最高到 2032，且至多比底部高 4064 | `320`  | 主世界顶部之上的那个方块。游戏自带的顶部是 320；更高会在原版地形之上留出开阔的天空                                                                                                                                                           |
| `deepStone`      | 方块名称                                          | 无     | 当底部低于 -64 时，原版地形之下的世界所用的方块，例如资源包自己的深板岩。它会在 -64 以下的八层中与深板岩渐变融合，就像深板岩与石头融合那样。留空则保持石头                                                                                   |
| `noiseCaves`     | `off`、`deep` 或 `world`                          | `off`  | 当底部低于 -64 时，游戏的洞穴、隧道、面条洞穴和含水层在何处延续：`off` 让原版地形之下保持为实心深层石头，交给世界生成层去挖掘；`deep` 让它们一直延伸到底部，并把熔岩湖移到最底下的十层；`world` 在此版本上意思相同，因为原版地形本来就有它们 |

深层世界是资源包自己的世界生成条目、洞穴区域和硬度分组发挥作用的地方：条目上的 `minHeight` 和 `maxHeight` 可以一直延伸到底部。游戏自带的放置特征仍然局限于原版地形：高度从世界底部算起的特征，包括游戏的钻石和低处的红石，仍从 -64 算起，而会落到 -64 以下的放置会被省略，就像底部为 -64 的世界里那样。1.12.2 的 `deepRavines`、`oreVeins` 以及 rubic 世界本身在这里都没有对应项，因为此引擎自带的生成本来就能从底部延伸到顶部。

## 天空陆地

*世界*

当 `worldMaxHeight` 超过 320 时，原版地形上方的开阔天空可以填入它自己的陆地。`skyStone` 负责开启，游戏自带的洞穴噪声负责塑形：下方本会是洞穴的地方，在上方就是实心，于是天空聚成漂浮的岛屿。这些键写在世界模板的 `settings` 块中；`maxHeight` 超过 320 的资源包维度同样适用。

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "worldMaxHeight": 1024,
    "skyStone": "mypack:cloudstone",
    "skyShape": "islands",
    "skyIslands": 0.4,
    "skyThickness": 3.0,
    "skyHeights": [400, 900],
    "skyAnimals": false
  }
}
```

| 键             | 值                   | 默认值    | 作用                                                                                                                                                                                                        |
| -------------- | -------------------- | --------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `skyStone`     | 方块名称             | 无        | 当 `worldMaxHeight` 超过 320 时，原版地形上方的天空由什么方块构成，并由游戏自带的洞穴噪声塑成漂浮的陆地，所以下方是洞穴的地方，上方就是岛屿。其上的表层与填充层来自各生物群系的地表规则。留空则天空保持空白 |
| `skyShape`     | `islands` 或 `caves` | `islands` | 原版地形上方的天空被塑成什么：`islands` 是漂浮陆地，`caves` 是被洞穴穿透的实心岩石。仅在 `skyStone` 指定了方块时使用                                                                                        |
| `skyIslands`   | 数字，-1.0 到 1.0    | `0.5`     | 天空聚成岛屿的难易程度，从 -1（几乎连成一片）到 1（空无一物）。越低，陆地铺满的天空越多；越高，碎块越少也越小。仅在 `skyStone` 指定了方块且 `skyShape` 为 `islands` 时使用                                  |
| `skyThickness` | 数字，0.0 到 8.0     | `2.0`     | 天空岛屿有多厚实。越高，岛屿越饱满；越低，岛屿越空，边缘也逐渐薄到消失。仅在 `skyStone` 指定了方块且 `skyShape` 为 `islands` 时使用                                                                         |
| `skyHeights`   | 两个数字的列表       | 空        | 天空陆地可以到达的最低和最高方块。留空则填满原版地形上方的整个世界。仅在 `skyStone` 指定了方块时使用                                                                                                        |
| `skyAnimals`   | 布尔值               | `true`    | `true`：怪物以外的生物会在原版地形上方的天空陆地上自然生成，尤其是天空岛屿。`false`：动物、蝙蝠以及其他所有非怪物生物留在下方的地面。刷怪笼不受影响。属于 `spawning` 组的键                                 |

`skyStone` 和 `skyShape` 也可以写成列表：单独的值对所有维度生效，写成 `dimension=value` 的条目（例如 `mypack:skylands=caves`）只设置该维度。生物群系文件中的 `skyStone`、`skyIslands` 和 `skyThickness` 会改变该群系上方的天空陆地，洞穴区域中的同名键则改变区域内的天空陆地，并优先于生物群系的设置；洞穴区域只有在其 `maxHeight` 超过 320 的地方才会延伸到天空。天空陆地从不低于 320 开始，顶部也会与世界顶端保持距离。岛屿下方的游戏地面特征仍会找到下方的地面，每座岛屿也会得到其生物群系的植物、树木和动物。

[目录](../../HOWTO.md#简体中文) · [← 上一页](05-creatures-and-hazards.md) · [下一页 →](06-the-world-2.md)
