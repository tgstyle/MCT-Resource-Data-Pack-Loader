[目录](../../HOWTO.md#简体中文) · [← 上一页](03-blocks-and-items-1.md) · [下一页 →](04-crafting-loot-and-trade.md)

## 流体

*方块与物品*

`<namespace>/fluids/*.json`

文件的路径是流体方块的注册名。`name` 命名流体本身、它的桶及其语言键，除非文件另行设置，否则就是文件的路径。

```json
{
  "name": "molten_ruby",
  "still": "mypack:block/molten_ruby_still",
  "flow": "mypack:block/molten_ruby_flow",
  "color": "C0304A",
  "bucket": true,
  "luminosity": 12,
  "density": 2000,
  "temperature": 1500,
  "viscosity": 4000,
  "gaseous": false,
  "creativeTab": "mypack:tab",
  "rarity": "rare",
  "overlay": "mypack:block/molten_ruby_overlay",
  "fillSound": "minecraft:item.bucket.fill_lava",
  "emptySound": "minecraft:item.bucket.empty_lava",
  "requires": ["mypack"],
  "block": {
    "material": "lava",
    "flammability": 0,
    "fireSpread": 0,
    "quantaPerBlock": 8,
    "potions": ["minecraft:wither,200,0"]
  }
}
```

| 键            | 必需 | 值                                                             | 默认值       | 作用                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| ------------- | ---- | -------------------------------------------------------------- | ------------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`        | 否   | 字符串                                                         | 文件名       | 流体及其桶（`<name>_bucket`）的注册名；方块保留文件的路径                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `still`       | 否   | 纹理路径                                                       | 原版静止的水 | 静止流体的纹理                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `flow`        | 否   | 纹理路径                                                       | 原版流动的水 | 流动流体的纹理                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `color`       | 否   | 十六进制颜色                                                   | 无           | 施加在这些纹理上的色调。在默认的水纹理上，它会乘以 1.12.2 水的蓝色，因此为 1.12.2 选的颜色在这里看起来一样                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `bucket`      | 否   | 布尔值                                                         | `true`       | `true`：为它注册一个桶。`false`：不注册                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `luminosity`  | 否   | 0 到 15                                                        | `0`          | 发出的光                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `density`     | 否   | 整数                                                           | `1000`       | 负值会像气体一样向上浮                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `temperature` | 否   | 整数，开尔文                                                   | `300`        | 水是 300，熔岩是 1300                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `viscosity`   | 否   | 整数                                                           | `1000`       | 流动得有多慢：流体每隔 viscosity / 200 刻前进一次。水是 1000，熔岩是 6000                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `gaseous`     | 否   | 布尔值                                                         | `false`      | `true`：视为气体。`false`：不视为气体                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `creativeTab` | 否   | 标签页名称                                                     | 无           | 桶出现的标签页                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `rarity`      | 否   | `common`、`uncommon`、`rare`、`epic` 或聊天颜色名称，如 `gold` | `common`     | 流体的稀有度，其他模组会读取它；桶的名称不会随之改变。未知名称会记录 "Unknown rarity"，并使用 `common`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `overlay`     | 否   | 纹理路径                                                       | 无           | 绘制在流体一侧、紧贴实心面（如玻璃）的纹理。RDPL 不会为它添加图集条目：请将其放在 `textures/block/` 下，或将其加入包内的方块图集                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `fillSound`   | 否   | 音效名称                                                       | 桶的装满音效 | 舀取流体时播放。若音效不存在，会记录日志并使用默认音效                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `emptySound`  | 否   | 音效名称                                                       | 桶的倒空音效 | 倒出流体时播放，回退规则相同                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `isFinite`    | 否   | 布尔值                                                         | 无           | 在此版本中无效果，并会记录警告                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `block`       | 否   | 对象                                                           |              | 流体方块。`material`（`water`）：`water` 可以游泳和溺水，能让船漂浮，扑灭着火的生物，使耕地保持湿润，并在下界倒入时蒸发；`lava` 会点燃站在其中的一切，不能游泳或溺水，并使用熔岩桶的音效；任何其他材料都不具备以上这些。`flammability`（`0`）和 `fireSpread`（`0`）：火焰吞噬该方块并从它蔓延的难易程度。`quantaPerBlock`（`0`，按 8 读取）：它从源头流出多远，如 1.12.2 一样比该数字少一格；这里的流体能到达 1、2、3 或 7 格，因此 4 和 5 流 3 格，6 及以上流 7 格。`potions`（无，一个施加给站在其中的一切的效果列表，每个写作 `potion,duration,amplifier`，可加第四个部分 `true` 表示环境效果） |
| `requires`    | 否   | 模组 id 或资源包命名空间列表                                   | 无           | 除非全部存在，否则跳过该文件                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |

### 流动

流动键位于 `block` 中，与 `material` 并列。省略的键保留流体自身的值，因此一个没有这些键的流体，流动方式与现在相同。

```json
{
  "name": "acid",
  "block": {
    "material": "lava",
    "flowTicks": 10,
    "spread": 5,
    "infinite": false,
    "byDimension": [
      { "dimensions": ["minecraft:the_nether"], "flowTicks": 4, "spread": 7, "infinite": true }
    ]
  }
}
```

| 键            | 必需 | 值             | 默认值                | 作用                                                                                                                                                       |
| ------------- | ---- | -------------- | --------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `flowTicks`   | 否   | 整数，1 或更大 | 取自 `viscosity`      | 两次流动步之间的刻数。仅对流动生效，优先于 `viscosity`                                                                                                     |
| `spread`      | 否   | 整数，1 到 15  | 取自 `quantaPerBlock` | 源向两侧能到达的方块数。优先于 `quantaPerBlock`。新版本停在 7 并记录一条警告                                                                               |
| `infinite`    | 否   | 布尔值         | `false`               | `true`：流动方块旁边有两个源，且其外侧是固体或源时，会生成新的源。`false`：不会发生                                                                        |
| `infiniteIn`  | 否   | 对象           | 无                    | `biomes` 和/或 `dimensions`：在这些生物群系或维度中，流动方块旁的两个源即使在 `infinite` 为 `false` 时也会生成新的源。它是对 `infinite` 的补充，从不取消它 |
| `byDimension` | 否   | 行列表         | 无                    | 第一个 `dimensions` 匹配的行生效。每行必须有 `dimensions`，可设置 `flowTicks`、`spread`、`infinite`。省略的键回退到流体的值                                |

### 生物

生物键位于 `block.creatures` 中，作用于流体内的活体实体。省略的键保留流体材质目前的效果。

```json
{
  "block": {
    "creatures": { "damage": 2.0, "damageEvery": 20, "damageType": "magic", "fireSeconds": 0, "drown": true, "swim": true, "push": 0.007, "drag": 0.6 }
  }
}
```

| 键            | 必需 | 值               | 默认值                        | 作用                                                                                                                                                                                 |
| ------------- | ---- | ---------------- | ----------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `damage`      | 否   | 浮点数           | 无，岩浆材质上为 4            | 每个 `damageEvery` 刻造成的伤害。在岩浆材质上设置 `damage` 或 `fireSeconds` 会关闭内置的岩浆灼烧，此后只由这些键决定                                                                 |
| `damageEvery` | 否   | 整数，1 或更大   | `20`                          | 两次伤害之间的刻数，按实体自身的刻计数                                                                                                                                               |
| `damageType`  | 否   | 字符串           | `generic`                     | `lava`、`in_fire`、`on_fire`、`drown`、`magic`、`wither`、`hot_floor` 或 `generic`。1.12.2 上其他名称会创建同名的伤害来源。新版本接受伤害类型 ID，未知 ID 会记录错误并使用 `generic` |
| `fireSeconds` | 否   | 整数，0 或更大   | `0`，岩浆上为 15              | 使实体着火这么多秒。免疫火焰的实体会跳过                                                                                                                                             |
| `drown`       | 否   | 布尔值           | 水上为 `true`，否则为 `false` | `true`：头部在流体中时空气会减少，空气条会显示。`false`：不会                                                                                                                        |
| `swim`        | 否   | 布尔值           | 水上为 `true`，否则为 `false` | `true`：游泳动作。同时像水一样熄灭火焰并清除坠落距离。`false`：这些都不会发生                                                                                                        |
| `push`        | 否   | 浮点数，0 或更大 | 水上为水流推力，否则关闭      | 按此比例沿流向推动实体。`0` 表示关闭                                                                                                                                                 |
| `drag`        | 否   | 浮点数，0 到 1   | 无                            | 每刻将实体的移动乘以此值。`0.6` 在任何版本上都会带来类似岩浆的迟缓感                                                                                                                 |

### 掉落物

物品键位于 `block.items` 中，作用于躺在流体中的掉落物。省略的键保留流体材质目前的效果。

```json
{
  "block": {
    "items": { "burn": false, "dissolve": 0.02, "immune": ["minecraft:gold_ingot"], "drift": 0.02, "buoyancy": 0.05 }
  }
}
```

| 键         | 必需 | 值             | 默认值                          | 作用                                                         |
| ---------- | ---- | -------------- | ------------------------------- | ------------------------------------------------------------ |
| `burn`     | 否   | 布尔值         | 岩浆上为 `true`，否则为 `false` | `true`：灼烧伤害，直到物品被销毁。`false`：没有灼烧伤害      |
| `dissolve` | 否   | 浮点数，0 到 1 | `0`                             | 每次检查时物品被销毁的几率。物品每移动一刻检查一次           |
| `immune`   | 否   | 物品 ID 列表   | 无                              | 燃烧和溶解不影响的物品。漂移和浮力仍会移动它们               |
| `drift`    | 否   | 浮点数         | 无                              | 沿流向的额外推力。静止的流体没有流向，因此在那里漂移不起作用 |
| `buoyancy` | 否   | 浮点数         | 无                              | 每刻加到向上的运动上。`0.05` 可以胜过重力                    |

在 26.1.2 上，未设置任何键时，掉落物会在流体中下沉。参见「版本说明」。

### 反应

反应位于 `block.reactions` 中，是一组规则的列表。规则会查找与流体接触的方块或流体，找到后改变某些东西。规则按列表顺序尝试，每次检查最多触发一条规则。未通过 `chance` 的规则会把机会交给下一条规则。

```json
{
  "block": {
    "reactions": [
      { "touching": "minecraft:water", "source": "minecraft:obsidian", "flowing": "minecraft:cobblestone", "sound": "minecraft:block.lava.extinguish", "particles": "minecraft:large_smoke" },
      { "touching": "minecraft:dirt", "becomes": "minecraft:coarse_dirt" },
      { "touching": "minecraft:tnt", "explosion": { "power": 4, "fire": false, "grief": true, "at": "touching" }, "source": "minecraft:air", "flowing": "minecraft:air" },
      { "touching": ["#minecraft:logs", "minecraft:hay_block"], "becomes": "minecraft:air", "chance": 0.1, "interval": 200, "drops": false }
    ]
  }
}
```

这些示例中的方块 ID 使用的是新版本的名称。

```json
{
  "touching": "minecraft:water",
  "becomes": "minecraft:cobblestone",
  "function": {
    "runs": "mypack:steam_puff",
    "scriptFile": "scripts/steam.js",
    "args": { "volume": 0.4 }
  }
}
```

| 键               | 必需 | 值                                                    | 默认值   | 作用                                                                                                                                                                                                                                                                             |
| ---------------- | ---- | ----------------------------------------------------- | -------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `touching`       | 是   | 方块 ID、流体 ID、`#标签`，或这些值的列表             | 无       | 规则查找的方块或流体。流体 ID 同时匹配其源和流动方块。不指向任何内容的条目会记录一条错误，没有可用条目的规则会被丢弃                                                                                                                                                             |
| `faces`          | 否   | `down`、`up`、`north`、`south`、`west`、`east` 的列表 | 全部六面 | 流体的哪些面计入。按此顺序使用第一个匹配的面                                                                                                                                                                                                                                     |
| `chance`         | 否   | 浮点数，0 到 1                                        | `1`      | 每次检查时掷骰。未通过时，下一条规则会尝试                                                                                                                                                                                                                                       |
| `interval`       | 否   | 整数，20 或更大                                       | 关闭     | 每隔这么多刻重新检查一次持续存在的接触。没有它，静止的水池不会产生任何反应。见下方说明                                                                                                                                                                                           |
| `becomes`        | 否   | 方块状态                                              | 无       | 被接触的方块变成什么                                                                                                                                                                                                                                                             |
| `drops`          | 否   | 布尔值                                                | `false`  | `true`：当 `becomes` 替换方块时，被接触的方块掉落物品。`false`：不掉落                                                                                                                                                                                                           |
| `source`         | 否   | 方块状态                                              | 无       | 此位置为源时变成什么。`minecraft:air` 会消耗流体                                                                                                                                                                                                                                 |
| `flowing`        | 否   | 方块状态                                              | 无       | 此位置为流动状态时变成什么                                                                                                                                                                                                                                                       |
| `explosion`      | 否   | 对象                                                  | 无       | 爆炸。`power`（大于 0 的浮点数，必需）、`fire`（`false`）、`grief`（`true`）、`at`（`touching` 或 `self`，默认 `touching`）。`grief` 为 `false` 时会伤害实体但不破坏方块                                                                                                         |
| `sound`          | 否   | 声音 ID                                               | 无       | 在该位置播放                                                                                                                                                                                                                                                                     |
| `particles`      | 否   | 粒子名称                                              | 无       | 由服务器在该位置发送                                                                                                                                                                                                                                                             |
| `function`       | 否   | 函数 ID 或对象                                        | 无       | 在该位置、其所在维度上以权限等级 2 运行，无输出。对象形式可包含 `runs`、`script` 或 `scriptFile`、`args` 和 `include`，均为可选，见[任意定义中的脚本](09-control-1.md#任意定义中的脚本)。先运行函数，再运行脚本，并绑定 `pos` 和 `state`。脚本失败会记录到日志，且不产生任何改变 |
| `dimensions`     | 否   | 维度名称列表                                          | 任意     | 该规则仅在这些维度中尝试。名称与 `byDimension` 相同                                                                                                                                                                                                                              |
| `environments`   | 否   | 环境名称列表                                          | 任意     | 该规则仅在流体所处的环境为其中之一时尝试。同时设置了 `dimensions` 时，两者都必须匹配                                                                                                                                                                                             |
| `respectsClaims` | 否   | 布尔值                                                | `false`  | `true`：该反应不会在已声明的区块内放置任何东西。                                                                                                                                                                                                                                 |

没有 `becomes`、`source`、`flowing`、`explosion`、`sound`、`particles` 或 `function` 中任何一个的规则会被丢弃并记录错误。

除非规则设置了 `interval`，静止的水池不会产生反应。没有它时，规则会在流体流动、被放置或邻居改变时检查，这对于紧贴水池放置的方块已经足够。有了 `interval`，服务器会通过随机刻找到持续存在的接触，并将其加入监视列表，每隔 `interval` 刻重新检查一次，直到接触消失。世界加载时已经存在的接触，平均约在 1365 刻（68 秒）后被找到。随机刻需要玩家在附近，`randomTickSpeed` 为 0 时查找会停止。监视列表不会被保存，因此重启后会重新开始查找。

反应使用一个每刻重置的预算。默认每个区块 16 点、每个维度 256 点，两者都在配置中设置。方块改变消耗 1，函数消耗 4，爆炸消耗 16。超出预算的检查会在下一刻再次尝试。消耗超过整个预算的反应，会在尚未消耗任何预算的区块中单独运行。监视列表已满（默认每个维度 4096）时，该检查会被丢弃，并且每个会话记录一条警告。配置可以提高或降低这些上限。

以 `#` 开头的名称是标签。在新版本中，它们匹配方块标签，例如 `#minecraft:logs`。1.12.2 没有方块标签，因此在那里 `#` 会被当作矿物词典名称来读取，一张小表会把有对应的原版标签映射过去，例如 `#minecraft:logs` 对应 `logWood`。未知的 `#` 会记录错误，并且不匹配任何东西。

### 水和岩浆的规则

`<namespace>/fluid_rules/*.json`

此文件在不使用 Mixin 的情况下，为原版水或岩浆附加反应。`fluid` 键指定流体（`minecraft:water` 或 `minecraft:lava`），`reactions` 接受与上方反应表相同的列表。原版流体上的规则没有 `interval`，因为 RDPL 对这些流体没有可用的计时器。规则在接触产生或改变时触发。原版自身的水与岩浆混合先运行，整合包无法阻止。

```json
{
  "fluid": "minecraft:water",
  "reactions": [
    { "touching": "mypack:iron_grate", "becomes": "mypack:rusty_grate", "chance": 0.25 }
  ]
}
```

水的文件还可以让原版水变成无限水。设置 `infinite` 后，流动方块旁的两个水源方块只会在列出的地方生成第三个水源：

```json
{
  "fluid": "minecraft:water",
  "infinite": {
    "biomes": ["minecraft:swamp", "#minecraft:is_jungle"],
    "dimensions": ["minecraft:overworld"]
  },
  "rain": {
    "biomes": ["minecraft:plains", "#minecraft:is_river"],
    "chance": 160,
    "maxLevel": 4,
    "seaLevel": true
  }
}
```

整合包自己的流体无需此文件来处理自身接触。它自己的 `reactions` 已经指定了它所接触的原版流体。

使用 `rain` 时，雨会把浅水变成水源。每当原版在玩家附近已加载的区块中为雪或炼药锅选取一列，且该处正在下雨时，该列顶部露天的流动水就可能变成水源。多个文件含有 `rain` 时，第一个匹配该列的文件生效。

这些规则与 `vanillaClients` 一起工作。它们只是服务器端状态，因此普通客户端不需要整合包中的任何内容。指向服务器未注册方块的规则会连同其错误一起被丢弃。

| 键                    | 必需 | 值             | 默认值       | 作用                                                                                                                                                       |
| --------------------- | ---- | -------------- | ------------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `infinite`            | 否   | 对象           | 无（原版）   | `fluid` 必须是 `minecraft:water`。流动方块旁的两个水源只在列出的地方生成第三个，其他地方永远不会。省略该键时为原版规则，处处适用。岩浆文件会忽略它并报错。 |
| `infinite.biomes`     | 否   | 文本列表       | 任意生物群系 | 生物群系 ID，或 `#` 加上生物群系标签。                                                                                                                     |
| `infinite.dimensions` | 否   | 文本列表       | 任意维度     | 与 `byDimension` 的名称相同。两个列表都给出时，位置必须同时符合两者。                                                                                      |
| `rain`                | 否   | 对象           | 无（关闭）   | `fluid` 必须是 `minecraft:water`。在其上下雨时，把流动水变成水源，如上所述。岩浆文件会忽略它并报错；其中出现未知键时，该条目会连同错误一起被丢弃。         |
| `rain.biomes`         | 否   | 文本列表       | 任意生物群系 | 与 `infinite.biomes` 相同。                                                                                                                                |
| `rain.dimensions`     | 否   | 文本列表       | 任意维度     | 与 `infinite.dimensions` 相同。                                                                                                                            |
| `rain.chance`         | 否   | 整数，1 或更大 | 160          | 每这么多个被选中的列中有一个会转换。越小越快；1 表示每个被选中的列都转换。                                                                                 |
| `rain.maxLevel`       | 否   | 整数，1 到 7   | 4            | 等级从 1 到此等级的流动水会转换。等级 1 紧邻水源，7 是最薄的边缘。下落的水永远不会转换。                                                                   |
| `rain.minHeight`      | 否   | 整数           | 无           | 水方块可以位于的最低 Y。                                                                                                                                   |
| `rain.maxHeight`      | 否   | 整数           | 无           | 水方块可以位于的最高 Y。                                                                                                                                   |
| `rain.seaLevel`       | 否   | true 或 false  | false        | `true`：只有位于世界海平面或以下的水会转换。`false`：水在任何高度都会转换。                                                                                |
| `rain.inClaims`       | 否   | true 或 false  | true         | `true`：领地内的水会转换。`false`：领地内的水永远不会转换。                                                                                                |

`waterSourceConversion` 游戏规则仍然适用于列表允许的地方。每个相邻水源都会检查该位置。

### 版本说明

- **作用距离。** 1.12.2 允许的 `spread` 最大为 15。新版本停在 7，并记录一条警告，因为其流体水位只有 8 个档位。
- **岩浆中的物品。** 在 1.12.2 上，掉落在岩浆材质流体中的物品会燃烧并弹跳，并伴随燃烧音效。在新版本上它不会弹跳。
- **下沉的物品。** 在 1.12.2 和 26.1.2 上，未设置任何键时，掉落物会在流体中下沉。在 1.20.1、1.21.1 和 26.2 上它会缓慢上浮。设置 `buoyancy` 可使所有版本一致。
- **运动键。** `drag`、`drift` 和 `buoyancy` 由模组在每个版本上应用，而非由游戏自身的流体代码应用。`push` 在 1.12.2 上也由模组应用，在新版本上则设置流体的流向。使用不同整合包的客户端会出现回弹，与任何不匹配的内容一样。
- **熔岩流体与移动。** 在 1.12.2 上，熔岩流体以熔岩物理移动生物，但一旦有了替代燃烧的生物或物品键，则像在陆地上一样移动。在新版本上，除水以外的任何流体中，生物都以水的物理移动。
- **流体中的视野。** 头部在流体中时，岩浆材质会把视野雾化到约 1 个方块，其他材质则约为 20 个方块。当 `drown` 为 `true`，或水材质下省略了 `drown` 时，会绘制水下覆盖层。

## 材料、标签页、音效、标签

*方块与物品*

`<namespace>/materials/*.json`

文件的路径就是材料的名称，工具或盔甲物品随后在 `material` 中指定它。

```json
{
  "harvestLevel": 3,
  "durability": 1200,
  "efficiency": 9.0,
  "damage": 3.5,
  "enchantability": 18,
  "repairItem": "mypack:ruby",
  "reduction": [3, 6, 8, 3],
  "toughness": 2.0,
  "equipSound": "item.armor.equip_diamond",
  "armorTexture": "mypack:ruby"
}
```

| 键               | 必需 | 值                | 默认值                  | 作用                                                                                                                                          |
| ---------------- | ---- | ----------------- | ----------------------- | --------------------------------------------------------------------------------------------------------------------------------------------- |
| `harvestLevel`   | 否   | 0 到 4            | `1`                     | 工具等级。0 木，1 石，2 铁，3 钻石，4 下界合金                                                                                                |
| `durability`     | 否   | 整数              | `250`                   | 损坏前的使用次数                                                                                                                              |
| `efficiency`     | 否   | 浮点数            | `6.0`                   | 挖掘速度。钻石是 8                                                                                                                            |
| `damage`         | 否   | 浮点数            | `2.0`                   | 攻击伤害加成                                                                                                                                  |
| `enchantability` | 否   | 整数              | `14`                    | 附魔的优质程度。金是 22                                                                                                                       |
| `repairItem`     | 否   | 物品名称或 `#tag` | 无                      | 在铁砧中修复由它制成的工具所用的物品。以 `#` 开头的值是物品标签，例如 `#forge:nether_stars`。由它制成的盔甲不通过这种方式修复，与 1.12.2 一致 |
| `reduction`      | 否   | 四个整数的列表    | `[2, 5, 6, 2]`          | 护甲值，顺序为靴子、护腿、胸甲、头盔                                                                                                          |
| `toughness`      | 否   | 浮点数            | `0.0`                   | 盔甲韧性，如钻石所具有的                                                                                                                      |
| `equipSound`     | 否   | 音效名称          | `item.armor.equip_iron` | 穿上盔甲时的音效                                                                                                                              |
| `armorTexture`   | 否   | 纹理前缀          | 文件名                  | 穿戴的盔甲纹理，从该命名空间下的 `textures/models/armor/<name>_layer_1.png` 和 `_layer_2.png` 读取                                            |

### 创造模式标签页

*材料、标签页、音效、标签*

`<namespace>/tabs/*.json`

方块、物品和桶在 `creativeTab` 中指定它们的标签页。完整的 id，如 `mypack:rubypack` 或 `minecraft:combat`，按原样使用。裸名称按 1.12.2 读取标签页名称的方式读取：`buildingBlocks` 对应 `minecraft:building_blocks`，`decorations` 对应 `minecraft:functional_blocks`，`redstone` 对应 `minecraft:redstone_blocks`，`transportation` 和 `tools` 对应 `minecraft:tools_and_utilities`，`misc` 和 `materials` 对应 `minecraft:ingredients`，`food` 和 `brewing` 对应 `minecraft:food_and_drinks`，`combat` 对应 `minecraft:combat`，其他任何裸名称都是指定它的文件所在命名空间中的标签页 `<namespace>:<name>`。没有任何文件声明的标签页会为你创建，标题取自 `itemGroup.<namespace>.<name>`，并显示其中的第一个物品。除非 `label` 覆盖，否则标签页文件的路径就是标签页的名称。

```json
{ "label": "rubypack", "icon": "mypack:ruby" }
```

| 键         | 必需 | 值         | 默认值 | 作用                                                                                                         |
| ---------- | ---- | ---------- | ------ | ------------------------------------------------------------------------------------------------------------ |
| `label`    | 否   | 字符串     | 文件名 | 标签页的 id：方块和物品在 `creativeTab` 中指定它，显示的名称来自语言文件中的 `itemGroup.<namespace>.<label>` |
| `icon`     | 否   | 物品名称   | 无     | 标签页上显示的物品                                                                                           |
| `requires` | 否   | 字符串列表 | 无     | 必须全部存在的模组 ID、资源包命名空间或 `config:` 选项，否则跳过该文件                                       |

### 音效

*材料、标签页、音效、标签*

`<namespace>/sounds/*.json`

文件名由你自己选择，只读取文件夹，并且多个文件会叠加。

这里的文件会注册一个以文件名命名的音效事件，文件内容不会被读取。音频来自资源包自己的原版格式 `assets/<namespace>/sounds.json`，所以两者都要附带，索引放在 `assets` 下，事件放在 `data` 下。

### 标签

*材料、标签页、音效、标签*

`<namespace>/tags/<kind>/*.json`

标签采用游戏自己的格式，放在游戏自己的文件夹中，资源包像数据包那样附带它们：`tags/items/ores/ruby.json`（1.21.1：`tags/item/`）中写 `{ "values": ["mypack:ruby_ore"] }`，就把这个矿石放进 `mypack:ores/ruby`，而 `data/forge/tags/items/ores/ruby.json`（1.21.1：`data/c/...`）下的文件会添加到每个模组都读取的共享约定标签中。资源包自己的方块和物品改为在变种的 `tags` 中指定它们的标签，文件会为你写好；`harvestTool` 和 `harvestToolLevel` 以同样的方式写出 `mineable` 和 `needs_*_tool` 标签。

1.12.2 的矿物词典已被标签取代。它的名称对应到约定标签：`oreRuby` 在 1.20.1 上是 `forge:ores/ruby`，在 1.21.1 上是 `c:ores/ruby`，`ingotCopper` 是 `ingots/copper`，`gemRuby` 是 `gems/ruby`，`dustX` 是 `dusts/x`，`nuggetX` 是 `nuggets/x`，`blockX` 是 `storage_blocks/x`，而 `logWood`、`plankWood` 和 `stickWood` 是游戏自己的 `minecraft:logs`、`minecraft:planks` 和约定的 `rods/wooden`。标签文件的 `"remove": [...]` 从标签中移除单个条目，`"replace": true` 加上空的 `"values": []` 则清空它，因此来自较低资源包或某个模组的标签可以被削减或清空。若要一次性把物品从所有标签中移除并彻底退出游戏，请使用[禁用的方块与物品](04-crafting-loot-and-trade.md#禁用的方块与物品)。

**按模式复制。** `<namespace>/tag_copies/item/*.json`（物品标签）或 `<namespace>/tag_copies/block/*.json`（方块标签）中的文件不列出名称（`tag_copies` 下其他位置的文件会被跳过并记录一行日志，文件名可以自由选择）。它把 id 匹配某个模式的每个物品或方块加入同一个标签，因此资源包无需逐一列出成员即可填满一个标签。`tag` 和 `from` 是标签 id，前面允许加 `#`（`#mypack:rubies`），`from` 不是合法 id 的文件会被记录并跳过。日志中会写 "Tag copy"。

```json
{
  "tag": "mypack:all_logs",
  "matches": "^minecraft:(oak|birch)_log$",
  "from": "minecraft:logs"
}
```

| 键        | 必需 | 值         | 默认值 | 作用                                                                                                                                                                                            |
| --------- | ---- | ---------- | ------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `tag`     | 是   | 标签 id    |        | 接收这些物品或方块的标签                                                                                                                                                                        |
| `matches` | 是   | 正则表达式 |        | Java 模式，对每个物品或方块的 id（写作 `namespace:path`）进行搜索匹配，因此除非以 `^` 开头或以 `$` 结尾，否则可匹配 id 中的任意位置。没有模式或模式不是合法表达式的文件会被忽略，并在日志中说明 |
| `from`    | 否   | 标签 id    | 无     | 只从该标签中已有的成员里复制。省略时，会测试游戏中的每个物品或方块，每个匹配项都加入 `tag`。没有成员的 `from` 标签会记录错误，且不复制任何内容                                                  |

复制只运行一次，在每个模组都注册完物品、并且上面的普通文件都已应用之后进行。匹配不到任何内容的模式会记录为警告，该文件不做任何事。

## 属性覆盖

*方块与物品*

`<namespace>/overrides/<target>/<name>.json`

路径指明目标：`overrides/` 之后的一切是被修改的方块、物品或药水类型的命名空间和名称。

覆盖文件可以用选择器代替路径：`"items": [...]`、`"blocks": [...]` 或 `"fluids": [...]`。使用选择器时，路径不再指明目标，只用来为文件命名。物品键会作用于所有被选中的物品，方块键会作用于所有被选中的方块，[流体键](#流体属性)会作用于所有被选中的流体。`items` 和 `blocks` 的条目为物品或方块的 id、`ns:*`、`#tag` 和 `@tab:<name>`；`fluids` 的条目为流体 id、路径或 `*`。`effects` 只能使用路径，在选择器文件中会被忽略并输出错误。`weight` 以每个物品自身的 id 为准，因此同样适用于选择器。

```json
{
  "items": ["mypack:*", "minecraft:iron_sword"],
  "fireResistant": true,
  "rarity": "rare"
}
```

在其他地方，资源包要么替换一个文件，要么添加一个。覆盖两者都不是：它修改一个已存在的方块、物品或药水类型的属性，无论是原版的还是模组的，而不触碰它的任何文件。路径指明目标，因此 `overrides/minecraft/stone.json` 修改 `minecraft:stone`，`overrides/tconstruct/<name>.json` 以同样的方式修改该模组的方块。

一次性展示所有键。实际文件只写需要的键。

```json
{
  "requires": ["tconstruct"],
  "hardness": 0.1,
  "resistance": 3.0,
  "slipperiness": 0.98,
  "light": 10,
  "lightOpacity": 0,
  "soundType": "glass",
  "harvestTool": "pickaxe",
  "harvestToolLevel": 2,
  "flammability": 5,
  "fireSpread": 5,
  "randomTick": { "becomes": "minecraft:obsidian", "chance": 0.05 },
  "collision": false,
  "speedFactor": 0.4,
  "jumpFactor": 1.8,
  "maxStackSize": 16,
  "maxDamage": 250,
  "containerItem": "minecraft:bucket",
  "creativeTab": "decorations",
  "harvestLevels": { "pickaxe": 3, "shovel": 2 },
  "rarityWhen": [ { "nbt": "{charged:1b}", "rarity": "epic" } ],
  "glint": true,
  "enchantability": 22,
  "food": {
    "heal": 4,
    "saturation": 0.3,
    "alwaysEdible": true,
    "effects": [
      { "potion": "minecraft:speed", "duration": 200, "amplifier": 1, "ambient": false, "showParticles": true }
    ]
  },
  "effects": [
    { "potion": "minecraft:levitation", "duration": 200, "amplifier": 0, "ambient": false, "showParticles": true }
  ]
}
```

### 方块属性

*属性覆盖*

每个键都是可选的，文件只修改它所指名的内容，因此位于 `overrides/minecraft/stone.json` 且只含 `hardness`、`light` 和 `soundType` 的文件，会让石头几乎瞬间挖开、发光，并且听起来像玻璃。一个文件可同时携带方块、物品和药水的键。当目标是方块时，以下这些适用：

| 键             | 值                                           | 作用                                                                                                                                                                  |
| -------------- | -------------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `hardness`     | 浮点数                                       | 挖掘时间，与方块定义所接受的数值相同。若没有 `resistance`，它还会像 1.12.2 那样把爆炸抗性至少提高到同样的数值                                                         |
| `resistance`   | 浮点数                                       | 按 1.12.2 的读法读取的爆炸抗性：方块保留该数值的五分之三，因此 `10` 得到石头的 `6`                                                                                    |
| `slipperiness` | 浮点数                                       | `0.6` 是普通地面，`0.98` 是冰                                                                                                                                         |
| `light`        | `0` 到 `15`                                  | 发出的光                                                                                                                                                              |
| `lightOpacity` | `0` 到 `15`                                  | 方块阻挡多少光                                                                                                                                                        |
| `soundType`    | 音效类型之一                                 | 脚步、放置和破坏的音效                                                                                                                                                |
| `harvestTool`  | `pickaxe`、`axe`、`shovel`、`hoe` 或 `sword` | 用什么能快速挖掘它，写入工具标签；`harvestToolLevel`（默认 `0`）设置等级：1 石，2 铁，3 钻石，4 及以上下界合金。没有合适工具时方块是否掉落，保持方块原有的设定        |
| `flammability` | 整数                                         | 它烧毁的难易程度；`fireSpread`（默认 `5`）为火焰蔓延到它的难易程度                                                                                                    |
| `randomTick`   | 对象                                         | 方块在随机刻时变成另一种方块，其 `becomes`、`chance` 和 `sound` 与方块定义中的[`randomTick`](03-blocks-and-items-1.md#文件键)相同。方块自身的随机刻若存在，仍会先执行 |
| `collision`    | `false` 或六个 0 到 1 之间的数字             | 替换实体碰撞的箱体，写法与方块定义中的[`collision`](03-blocks-and-items-1.md#文件键)相同。`false` 让实体直接穿过。适用于自行构建碰撞箱的方块，如栅栏、楼梯和玻璃板    |
| `speedFactor`  | 数字，0 或更大                               | 实体在该方块上时，其速度每刻乘以该值，与方块定义中的[`speedFactor`](03-blocks-and-items-1.md#文件键)相同。替换方块自身的值，例如灵魂沙的                              |
| `jumpFactor`   | 数字，0 或更大                               | 乘以从该方块上起跳的怪物或玩家的跳跃高度，与方块定义中的[`jumpFactor`](03-blocks-and-items-1.md#文件键)相同。替换方块自身的值，例如蜂蜜块的                           |
| `creativeTab`  | 标签页名称                                   | 将方块移至该标签页，名称与[创造模式标签页](#创造模式标签页)中的写法相同                                                                                               |

### 物品属性

*属性覆盖*

`overrides/minecraft/iron_pickaxe.json`，一把铁镐，可挖掘镐类标签中的任何方块，速度为 6，并算作这些方块的正确工具：

```json
{
  "tool": { "speed": 6.0, "minesWith": "#minecraft:mineable/pickaxe" }
}
```

| 键               | 值                                                             | 作用                                                                                                                                                                                                                                                  |
| ---------------- | -------------------------------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `maxStackSize`   | `1` 到 `64`                                                    | 堆叠上限                                                                                                                                                                                                                                              |
| `maxDamage`      | 整数                                                           | 耐久度                                                                                                                                                                                                                                                |
| `tool`           | 对象                                                           | 使物品能挖掘某个方块标签中的方块，并以设定的速度算作这些方块的正确工具：`speed`（大于 0）和 `minesWith`，即方块标签，例如 `#minecraft:mineable/pickaxe`。不需要原版工具数据                                                                           |
| `containerItem`  | 物品名称                                                       | 留在合成网格中，就像桶那样                                                                                                                                                                                                                            |
| `food`           | 对象                                                           | 使物品可食用，见下文                                                                                                                                                                                                                                  |
| `weight`         | 0 或更大的数字                                                 | 该物品（若为方块则为其物品）的携带重量，单位与重量文件相同。优先于所有重量文件条目。见[物品重量](04-crafting-loot-and-trade.md#物品重量)                                                                                                              |
| `fireResistant`  | `true` 或 `false`                                              | 掉落的该物品不会在火或岩浆中烧毁。替换物品文件中该项的值，仅对此键生效                                                                                                                                                                                |
| `rarity`         | `common`、`uncommon`、`rare`、`epic` 或聊天颜色名称，如 `gold` | 仅对此键替换物品的稀有度。优先于所有变体自身的 `rarity`。未知名称会记录错误，并使物品变为 `common`                                                                                                                                                    |
| `rarityWhen`     | 对象列表                                                       | 按堆叠的数据或伤害值决定稀有度。每个条目都需要 `rarity`（取值同上）以及 `nbt`（堆叠的数据必须包含的 SNBT）、`damage`（精确的伤害值），或二者兼有。第一个匹配的条目生效，且这些条目先于物品自身的条目尝试                                              |
| `glint`          | `true` 或 `false`                                              | 强制开启或关闭附魔光效                                                                                                                                                                                                                                |
| `full3d`         | `true` 或 `false`                                              | 在覆盖中不起作用，并会记录警告。在物品文件中，它只决定生成模型的父模型，前提是包内没有该物品自己的模型                                                                                                                                                |
| `enchantability` | 整数，0 或更大                                                 | 附魔台为其提供的附魔的好坏程度，适用于任何物品。金为 22。`0` 会移除可附魔性                                                                                                                                                                           |
| `creativeTab`    | 标签页名称                                                     | 将物品移至该标签页，名称与[创造模式标签页](#创造模式标签页)中的写法相同                                                                                                                                                                               |
| `harvestLevels`  | 工具类别到等级的对象                                           | 物品在其列出的每种工具上的采集等级，如 `pickaxe`、`axe`、`shovel`、`hoe` 或 `sword`。等级的计算方式与 `harvestToolLevel` 相同                                                                                                                         |
| `attributes`     | 对象                                                           | 替换物品文件中的 `attributes`，仅对此键生效。写法与物品文件相同：`{"attackDamage": 4}`，或完整写法，包含 `amount`、`operation`（`0` 到 `2`）和 `slot`（`mainhand`、`offhand`、`feet`、`legs`、`chest` 或 `head`）。未指定 `slot` 时使用物品的自然槽位 |
| `repair`         | `false`，或物品 id、`#tag` 或 `*`                              | 替换物品文件中的 `repair`，仅对此键生效。`false` 拒绝在铁砧上修复。`true` 或空字符串会输出错误并保持修复规则不变                                                                                                                                      |

既是方块又是物品的名称，而每个可放置方块的物品都是如此，可以在一个文件中同时使用这两组键：

```json
{
  "hardness": 0.2,
  "food": {
    "heal": 4,
    "saturation": 0.3,
    "alwaysEdible": true,
    "effects": [
      { "potion": "minecraft:speed", "duration": 200, "amplifier": 1 }
    ]
  }
}
```

在 `overrides/minecraft/oak_planks.json` 处，这会让木板的破坏速度与泥土差不多，并且可以被食用。`food` 接受 `heal`（`1`）、`saturation`（`0.6`）、`alwaysEdible`（`false`；`true` 允许在饥饿值已满时进食）和 `effects`，后者的条目写法与药水类型完全相同。本来就是食物的物品接受新的 `heal`、`saturation` 和 `alwaysEdible`；对这类物品使用 `effects` 不受支持，日志会说明。当可食用的物品会放置方块时，要对着天空进食，因为对着方块会把它放下：这是原版的使用顺序，不是缺陷。

### 流体属性

*属性覆盖*

包含 `fluids` 列表的文件会修改已经存在的流体。该列表包含流体 id、路径，或用 `*` 表示所有流体；以下键仅在此类文件中生效：

```json
{
  "fluids": ["water", "lava"],
  "temperature": 400,
  "density": 1200,
  "viscosity": 2000,
  "luminosity": 5,
  "gaseous": false,
  "color": "3366FF",
  "rarity": "uncommon",
  "unlocalizedName": "mypack.brine"
}
```

| 键                | 值                                                             | 作用                                                                                                                                    |
| ----------------- | -------------------------------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------- |
| `temperature`     | 整数，开尔文                                                   | 流体的温度                                                                                                                              |
| `density`         | 整数                                                           | 流体的密度，气体为负值。它不会使流动向上                                                                                                |
| `viscosity`       | 整数                                                           | 流动的缓慢程度。流动速度只会在其他模组的流体上改变，即每 viscosity / 200 刻流动一次；对资源包的流体、水或岩浆，只改变其他模组读取的数值 |
| `luminosity`      | `0` 到 `15`                                                    | 发出的光照。原版水和岩浆的方块保留各自的光照                                                                                            |
| `gaseous`         | `true` 或 `false`                                              | 设置密度的正负，`true` 时为负                                                                                                           |
| `color`           | 十六进制颜色                                                   | 流体的着色。它绝不会改变世界中水或岩浆的颜色                                                                                            |
| `rarity`          | `common`、`uncommon`、`rare`、`epic` 或聊天颜色名称，如 `gold` | 流体的稀有度，其他模组会读取它；桶的名称不会随之改变。未知名称会记录 "Unknown rarity"，并使用 `common`                                  |
| `unlocalizedName` | 文本                                                           | 流体显示的名称，从语言键 `fluid.<text>` 读取                                                                                            |

### 药水类型效果

*属性覆盖*

文件顶层的 `effects` 会彻底重写药水类型的效果列表：

```json
{
  "effects": [
    { "potion": "minecraft:levitation", "duration": 200, "amplifier": 0 }
  ]
}
```

在 `overrides/minecraft/swiftness.json` 处，迅捷药水现在会赋予飘浮。每个条目接受 `potion`（必需）、`duration`（`3600`）、`amplifier`（`0`）、`ambient`（`false`）和 `showParticles`（`true`），与 `potion_types/` 中相同，且列表不可为空。

### 其他模组、重载与限制

*属性覆盖*

由其他模组拥有的目标应在 `requires` 中带上该模组，这样当模组未安装时文件会被静默跳过，而不是被报告为缺少目标：

```json
{
  "requires": ["tconstruct"],
  "hardness": 1.0
}
```

覆盖是实时的。原始值会在第一次修改之前被记住，因此禁用资源包并运行 `/rdplserver reload` 会把一切恢复原状，无需重启；每次进入世界时也会发生同样的事。每个目标一个文件：当两个资源包覆盖同一样东西时，较后的资源包的文件会整体替换较早的那个，日志会说明这一点。

这也包括 `randomTick`：由重载添加或移除的规则会立即生效，对已加载的区块和新生成的区块都是如此。

有两个值得了解的限制。自身代码会计算某个属性的方块或物品会忽略其背后的字段，因此覆盖会生效但什么也不会改变；原版只在楼梯的爆炸抗性上这样做，但模组可以在任何地方这样做。另外，使其可食用的物品只对没有自己右键行为的物品有效：使用时已有作用的物品会继续那样做。

覆盖要求客户端和服务器都装有该资源包，因为挖掘速度、光照和进食都发生在玩家的画面上，所以它们不适用于服务端资源包。`content` 配置类别中的 `overrides` 会完全关闭该文件夹。

## 硬度分组

*方块与物品*

`<namespace>/hardness/*.json`

文件的路径在日志中命名该分组，其他地方都不读取它，因此多个文件会叠加。

给一组方块一个挖掘时间倍率，按每个方块位置随机决定。方块本身从不改变：不注册任何东西，不向世界写入任何东西，不带该资源包打开的世界就是普通的原版世界。

```json
{
  "blocks": ["minecraft:stone"],
  "except": [{ "block": "minecraft:oak_log", "properties": { "axis": "y" } }],
  "miningTime": { "min": 1.0, "max": 20.0 },
  "blastResistance": { "min": 1.0, "max": 4.0 },
  "buckets": 10,
  "minHeight": -64,
  "maxHeight": 319,
  "field": { "type": "speckle", "spread": 0.15 },
  "keeps": false,
  "adventure": { "tools": ["minecraft:iron_pickaxe"], "teams": ["red"], "players": [], "entities": ["mypack:digger"] },
  "advancement": "mypack:deep_miner",
  "becomes": { "advancement": "mypack:deep_miner", "block": "mypack:rich_ore" },
  "requires": ["mypack"]
}
```

### 挖掘与爆破

*硬度分组*

| 键                | 必需 | 值                               | 默认值   | 作用                                                                                                                                                                                                     |
| ----------------- | ---- | -------------------------------- | -------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `blocks`          | 是   | 方块名称或对象的列表             |          | 该分组。与世界生成的 `replace` 形式相同                                                                                                                                                                  |
| `except`          | 否   | 方块名称或对象的列表             | 无       | 从该分组中剔除，无论 `blocks` 怎么写                                                                                                                                                                     |
| `miningTime`      | 否   | 数字，或含 `min` 和 `max` 的对象 | `1.0`    | 方块需要多少倍的时间才能破坏，对玩家和 `digs` 生物同样适用                                                                                                                                               |
| `blastResistance` | 否   | 数字，或含 `min` 和 `max` 的对象 | `1.0`    | 乘以方块的爆炸抗性                                                                                                                                                                                       |
| `buckets`         | 否   | 1 到 256                         | `10`     | 范围被划分成多少级                                                                                                                                                                                       |
| `minHeight`       | 否   | 整数                             | 世界底部 | 低于此高度，随机结果取最硬的一级                                                                                                                                                                         |
| `maxHeight`       | 否   | 整数                             | 世界顶部 | 高于此高度，随机结果取最硬的一级                                                                                                                                                                         |
| `unbreakable`     | 否   | 布尔值                           | `false`  | `true`：无论 `miningTime` 如何设置，生存或冒险模式下的玩家和任何 `digs` 生物都无法挖掉该分组的方块。创造模式仍可挖掉它们，爆炸仍以 `blastResistance` 为准。`false`：它们按 `miningTime` 设定的速度被挖掉 |
| `field`           | 否   | 对象                             | 见下文   | 随机结果聚成团的形状                                                                                                                                                                                     |
| `requires`        | 否   | 模组 id 或资源包命名空间列表     | 无       | 除非全部存在，否则跳过该文件                                                                                                                                                                             |

单个数字让分组中的每个方块得到相同的倍率，不做任何随机。`min` 和 `max` 则按位置随机：分布场为空的地方取 `max`，团块中央取 `min`，两者之间的各级由 `buckets` 决定。

### 冒险挖掘与解锁

*硬度分组*

| 键            | 必需 | 值               | 默认值  | 作用                                                                                                                                                                                                                                                                                             |
| ------------- | ---- | ---------------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `keeps`       | 否   | 布尔值           | `false` | `true`：方块被挖掉后仍留在原处：掉落物、经验、工具损耗和破坏音效都会发生，而方块仍然在那里可以再次挖掘，因此该分组成为一条无穷无尽的矿脉，节奏由 `miningTime` 决定。创造模式照常将其移除。`false`：方块被挖掉后照常移除                                                                          |
| `adventure`   | 否   | 对象             | 无      | 谁可以在冒险模式下破坏该分组，否则在冒险模式下什么都不能破坏。`tools` 列出必须手持其中之一的物品，留空表示手持任何东西均可；`teams`、`players` 和 `entities` 说明是谁，队伍用名称，玩家用名字，生物用其实体 id（用于 `digs` 任务），三者都为空表示任何持有该工具的人。生存模式和创造模式不受影响 |
| `advancement` | 否   | `namespace:path` | 无      | 玩家只有获得该进度后，该分组才对其生效。两个分组可以指定同一个方块，一个带进度，一个不带，已解锁的那个优先；没有该进度的玩家得到普通分组，若没有则是原版。生物没有进度，因此带条件的分组永远不会作用于 `digs` 任务，而不属于任何玩家的爆炸抗性和纹理随机，则来自普通分组                         |
| `becomes`     | 否   | 对象             | 无      | 一旦任何玩家获得 `advancement`，该分组的方块就在全世界范围内变成另一种方块：`{ "advancement": "mypack:deep_miner", "block": "mypack:rich_ore" }`。每个已加载的区块会立刻被清扫，之后加载或生成的区块会在进入时被清扫，因此旧方块就此永远消失。给新方块一个自己的分组，可以改变它的挖掘方式       |

### 分布场

*硬度分组*

每个方块并不是完全独立地掷骰，否则硬与软就会变成毫无形状的纯噪点。`field` 决定它呈现什么形状，`type` 则在两种实现方式之间选择。

```json
{
  "field": { "type": "speckle" }
}
```

| 键     | 必需 | 值                    | 默认值    | 作用                   |
| ------ | ---- | --------------------- | --------- | ---------------------- |
| `type` | 否   | `speckle` 或 `seeded` | `speckle` | 使用下面两种中的哪一种 |

#### speckle

*分布场*

每个方块各自抽取一个档位，相隔一面的方块还可以把一个更弱的档位传给它。这样得到的是密集而细碎的斑点，大多只有单个方块，相遇处偶尔会出现较大的斑块。在这两种方式中，它更接近本模组所借鉴的那个模组里的挖掘手感。

```json
{
  "field": {
    "type": "speckle",
    "chances": [30, 30, 20, 20, 10, 10, 10, 10, 50],
    "spread": 0.15
  }
}
```

| 键        | 必需 | 值                     | 默认值                                 | 作用                                                                   |
| --------- | ---- | ---------------------- | -------------------------------------- | ---------------------------------------------------------------------- |
| `chances` | 否   | 整数列表，单位为千分比 | `[30, 30, 20, 20, 10, 10, 10, 10, 50]` | 方块从每个档位起步的频率，最软的档位排在最后。剩余的部分都是最硬的档位 |
| `spread`  | 否   | 0.0 到 1.0             | `0.15`                                 | 一个档位传给相邻方块的频率，传过去的档位会弱一档或三档                 |

列表按最软档位在最后的顺序读取，因此最后一项是最软的档位，第一项比最硬档位高一档。按上面的数值，各档概率合计为千分之 190，因此每五个方块中约有四个自身就处于最硬档位，邻近方块传来的软化会让其中少数变软，其余的散布其中。

#### seeded

*分布场*

种子分布在由世界和位置推算出的晶格上，方块的档位取决于它离最近一颗种子有多近。这样得到的斑块更少、更大、更圆，彼此相连，还能长出分支。

```json
{
  "field": {
    "type": "seeded",
    "cell": 8,
    "seeds": 1,
    "reach": 3.0,
    "arms": 0,
    "armReach": 0.0
  }
}
```

| 键         | 必需 | 值               | 默认值 | 作用                       |
| ---------- | ---- | ---------------- | ------ | -------------------------- |
| `cell`     | 否   | 整数，单位为格   | `8`    | 种子之间相隔多远           |
| `seeds`    | 否   | 1 到 4           | `1`    | 每个单元格中的种子数       |
| `reach`    | 否   | 浮点数，单位为格 | `3.0`  | 一颗种子的影响范围         |
| `arms`     | 否   | 0 到 6           | `0`    | 从每颗种子向外辐射的分支数 |
| `armReach` | 否   | 浮点数，单位为格 | `0.0`  | 分支延伸的距离             |

不写 `arms` 时，斑块是圆形的。给种子加上分支，它就变成带触须的结，相邻结的分支会彼此伸向对方，形成的是矿脉而不是团块。请让 `reach` 大于 `cell` 的一半，否则斑块无法相接，只会得到彼此之间空无一物的独立圆球。

### 显示方式

*硬度分组*

倍率本身是看不见的。要让玩家看出哪些方块更坚硬，请给该方块写一个方块状态文件，每个桶对应一个变种，权重全部相等，按从最硬到最软的顺序排列：

```json
{
  "variants": {
    "": [
      { "model": "mypack:block/stone_step0", "weight": 1 },
      { "model": "mypack:block/stone_step1", "weight": 1 }
    ]
  }
}
```

Minecraft 本来就会根据方块的位置挑选变种，而硬度分组把桶交给它来选，因此纹理与倍率始终一致。示例资源包的红宝石石头正是这样做的。

有三件事必须做对，而且做错时都不会有任何提示。

**恰好 `buckets` 个条目，且权重全部相同。** 桶编号被当作列表中的位置使用，所以长度不同的列表，或权重不一致的列表，会悄悄指向错误的纹理。

**模型名前面要加 `block/`。** 在此版本上，方块状态要写出模型文件的完整名称，所以 `"model": "mypack:block/stone_step0"` 读取的是 `models/block/stone_step0.json`；而裸写的 `mypack:stone_step0` 会去找并不存在的 `models/stone_step0.json`，该条目会被默默丢弃。

**键要与游戏查询的键一致。** 只有一种状态的方块，键写作 `""`，原版石头就是这样。带属性的方块，键由它的所有属性组成，所以覆盖原木时需要 `axis=x`、`axis=y` 和 `axis=z`，各自带一个列表。

打开 `worldgenDebug` 后，进入世界时会把每个硬度分组与其烘焙后的模型逐一核对，指出方块状态的名称、保留下来的变种数量、每个变种最终使用的纹理，以及游戏为此合并了哪些资源包。这是排查上面三个问题最快的办法；如果覆盖共享的方块状态改动了该分组从未提及的某个状态，它也会发出警告。

### 它不涉及的范围

*硬度分组*

只有玩家自己的挖掘会被改变。会破坏方块的机器直接读取方块的硬度，不受影响。玩家放置的方块与其他方块一样会被掷骰，因为这次掷骰属于位置而不是方块本身，被带到别处的方块则采用新位置所规定的值。

## 堆肥物

*方块与物品*

`<namespace>/compostables/*.json`

文件路径会在日志中给出，除此之外没有其他读取方式，因此多个文件会叠加生效。

更改堆肥桶接受哪些物品，以及每种物品提升堆肥等级的可能性。资源包可以添加自己的物品，也可以移除原版的物品。每次读取资源包时，加载器都会重写堆肥桶的表，因此堆肥桶及所有向其中投放物品的部分都使用该结果；移除资源包后，原版的表会恢复原样。

```json
{
  "add": [
    { "item": "mypack:husk", "chance": 0.65 },
    { "item": "#minecraft:flowers", "chance": 0.65 }
  ],
  "remove": ["minecraft:poisonous_potato"],
  "requires": ["mypack"]
}
```

| 键             | 类型           | 默认值 | 作用                                                                                                                       |
| -------------- | -------------- | ------ | -------------------------------------------------------------------------------------------------------------------------- |
| `add`          | 列表           | 无     | 可用于堆肥的物品。每个条目都是带下列键的对象。                                                                             |
| `add[].item`   | 物品 ID 或标签 | 无     | 物品，写作 `namespace:name`；或物品标签，写作 `#namespace:name`。未知物品会记录一行日志（包含文件名和 ID），并跳过该条目。 |
| `add[].chance` | 数字           | 无     | 一件物品使堆肥桶升一级的概率，范围为 0 到 1。没有 `chance` 或超出 0 到 1 范围的条目，会记录一行日志并被跳过。              |
| `remove`       | 物品列表       | 无     | 从表中移除的物品或 `#` 标签，包括原版的物品。未知物品会记录一行日志并被跳过。                                              |
| `requires`     | 列表           | 无     | 文件生效前必须全部加载的资源包 ID。                                                                                        |

两个条目指定同一物品时，后读取的那个生效。加载时会记录 `Loaded N compostable(s) and M compostable removal(s)`。移除文件后，下次读取资源包时其条目也会随之移除。

## 草种子

*方块与物品*

`<namespace>/grass_seeds/*.json`

文件路径会在日志中给出，除此之外没有其他读取方式，因此多个文件会叠加生效。

更改破坏草方块时可能掉落的种子。资源包可以向列表中添加自己的种子，也可以移除原版的某种种子。加载器会编辑 `minecraft:blocks/grass` 与 `minecraft:blocks/tall_grass` 战利品表：凡是掉落小麦种子的表，现在会从一个带权重的列表中挑选一种种子，表自身的概率、时运加成与爆炸规则仍然作用于这次挑选。被世界自带数据包替换的表，则保持该数据包写入的样子。

```json
{
  "add": [ { "item": "mypack:rice", "weight": 10 } ],
  "remove": ["minecraft:wheat_seeds"],
  "requires": ["mypack"]
}
```

| 键             | 类型         | 默认值 | 作用                                                                                           |
| -------------- | ------------ | ------ | ---------------------------------------------------------------------------------------------- |
| `add`          | 列表         | 无     | 要添加的种子。每个条目都是带下列键的对象。                                                     |
| `add[].item`   | 物品 ID      | 无     | 种子物品，写作 `namespace:name`。未知物品会记录一行日志（包含文件名和 ID），并跳过该条目。     |
| `add[].weight` | 数字         | `10`   | 该种子在列表中相对于其他种子的可能性。原版小麦种子的权重为 10，不会低于 1。                    |
| `remove`       | 物品 ID 列表 | 无     | 从列表中移除的种子物品。列表原本只有小麦种子；无法匹配任何种子的 `remove` 会记录一行日志说明。 |
| `requires`     | 列表         | 无     | 文件生效前必须全部加载的资源包 ID。                                                            |

所有文件的移除会先执行，然后执行所有文件的添加，因此在一个文件中被移除、在另一个文件中被添加的种子依然存在。表会在每次加载时从游戏自身的表重新构建，因此移除资源包即可恢复小麦种子。加载时会记录 `Loaded N grass seed(s)`。

---

[目录](../../HOWTO.md#简体中文) · [← 上一页](03-blocks-and-items-1.md) · [下一页 →](04-crafting-loot-and-trade.md)
