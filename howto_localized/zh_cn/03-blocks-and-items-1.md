[目录](../../HOWTO.md#简体中文) · [← 上一页](02-how-packs-work.md) · [下一页 →](03-blocks-and-items-2.md)

# 方块与物品

## 方块

*方块与物品*

`<namespace>/blocks/*.json`

文件的路径就是方块的注册名，所以 `mypack/blocks/ruby_ore.json` 注册的是 `mypack:ruby_ore`。`variants` 内部的键命名的是该方块的各个元数据值；它们本身并不是方块。

下面一次性展示每一个键。真实的文件只写它需要的那些。标明适用于某一类型的键，只由该类型读取。

```json
{
  "inherits": "mypack:ore_template",
  "type": "ore",
  "material": "rock",
  "soundType": "stone",
  "mapColor": "red",
  "harvestTool": "pickaxe",
  "harvestToolLevel": 2,
  "silkHarvest": true,
  "opensWith": "mypack:ruby_key",
  "openSound": "block.chest.open",
  "expDrop": { "min": 3, "max": 7 },
  "creativeTab": "mypack:tab",
  "renderLayer": "solid",
  "opaque": true,
  "fullCube": true,
  "lightOpacity": 255,
  "slipperiness": 0.6,
  "flammability": 0,
  "fireSpread": 0,
  "enchantPower": 0.0,
  "explosionResistanceDivisor": 1.0,
  "modelBlock": "minecraft:stone",
  "modelMeta": 0,
  "itemModel": "state",
  "tint": "biome",
  "plantTypes": ["plains", "crop"],
  "behavesAs": ["till", "path"],
  "bounds": [0.0, 0.0, 0.0, 1.0, 1.0, 1.0],
  "collision": [0.0, 0.0, 0.0, 1.0, 0.875, 1.0],
  "speedFactor": 1.0,
  "jumpFactor": 1.0,
  "requires": ["mypack"],
  "particle": "colored",
  "particleColor": "C0304A",
  "smoke": true,
  "leafSapling": "mypack:ruby_sapling",
  "leafSaplingChance": 5,
  "seed": "mypack:ruby_seed",
  "produce": "mypack:ruby_fruit",
  "maxAge": 7,
  "growth": { "stages": 8 },
  "sapling": { "log": "mypack:ruby_log", "leaves": "mypack:ruby_leaves" },
  "portal": { "dimension": 12 },
  "needsOxygen": true,
  "container": { "rows": 3, "columns": 9 },
  "bell": { "swing": true, "sound": "minecraft:block.note.bell", "resonateSound": "minecraft:block.note.chime" },
  "contactDamage": { "amount": 1.0, "damageType": "hot_floor", "every": 20, "skipsFireImmune": true, "sneakSafe": false },
  "particles": [ { "type": "flame", "chance": 0.2, "count": 1, "spread": 0.5 } ],
  "randomTick": { "becomes": "mypack:cooled_rock", "chance": 0.05, "sound": "minecraft:block.fire.extinguish" },
  "detector": "gate_sensor",
  "detectorOnPlace": true,
  "variants": {
    "ruby_ore": {
      "meta": 0,
      "hardness": 3.0,
      "resistance": 5.0,
      "light": 0,
      "harvestLevel": 2,
      "rarity": "rare",
      "maxSize": 64,
      "oreDict": ["oreRuby"],
      "drops": [
        { "block": "mypack:ruby", "amount": { "min": 1, "max": 2 }, "bonusChance": [1, 2] }
      ]
    },
    "deep_ruby_ore": {
      "meta": 1,
      "hardness": 4.5,
      "resistance": 8.0,
      "light": 3,
      "contactDamage": { "amount": 0 }
    }
  }
}
```

### 类型

*方块*

| 类型         | 你会得到什么                                                                                                                                           |
| ------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `basic`      | 普通方块。缺少 `type` 时使用                                                                                                                           |
| `ore`        | 掉落自身以外的东西，受时运和精准采集影响                                                                                                               |
| `falling`    | 像沙子或沙砾那样下落                                                                                                                                   |
| `slab`       | 下半、上半和双层，两个可以在手中合并                                                                                                                   |
| `stairs`     | 转角和斜坡由系统为你处理                                                                                                                               |
| `fence`      | 与相邻方块连接，也与其他模组的栅栏连接                                                                                                                 |
| `pane`       | 像玻璃板那样连接                                                                                                                                       |
| `wall`       | 像圆石墙那样连接，带有立柱形状                                                                                                                         |
| `door`       | 两格高，可用手开关，也响应红石。只使用一个变种，因为其余元数据承载铰链、朝向以及是否打开                                                               |
| `trapdoor`   | 位于方块顶部或底部的铰链翻板，可用手或红石开关。一个变种，元数据承载朝向、上下半以及是否打开                                                           |
| `fence_gate` | 栅栏线中的一扇门，可用手或红石开关，遇到墙时会降低。一个变种                                                                                           |
| `banner`     | 立在柱子上或靠在墙上的旗帜，有十六种站立朝向，承载你自己的图案。会再注册一个名为 `<name>_wall` 的方块，用于悬挂的那种                                  |
| `ladder`     | 可攀爬，靠墙放置                                                                                                                                       |
| `torch`      | 墙上与地面放置，带有粒子                                                                                                                               |
| `portway`    | 会把自己加入使用者的站点列表，并打开一个菜单，可前往其中任意一个站点，包括其他维度。方块实体只保存名称                                                 |
| `bell`       | 像村庄自 1.14 起拥有的那种钟：从侧面使用时、被红石触发时或被投射物击中时会响，在框架中摆动，并让附近的袭击者发光。一个变种，元数据承载朝向以及悬挂方式 |
| `log`        | 朝向你所放置的那一面旋转，并在矿物词典中注册为 `logWood`，使砍树和 Blast Plaster 把它视为树干                                                          |
| `pillar`     | 与 `log` 一样会朝向放置时所对的面旋转，但不会注册到矿物词典，因此砍树功能和 Blast Plaster 不会处理它                                                   |
| `carpet`     | 和原版地毯一样的薄层，高度为方块的十六分之一。不能放在空气上，下方方块消失时会破碎并掉落物品                                                           |
| `leaves`     | 会凋零，可用剪刀采集，可染色，并掉落树苗，且在矿物词典中注册为 `treeLeaves`                                                                            |
| `sapling`    | 长成一棵树，或长成你的某个结构                                                                                                                         |
| `crop`       | 经历多个阶段生长，掉落种子和产物物品；有 `tall` 时为多格高                                                                                             |
| `flower`     | 站在土壤上的单格植物；有 `tall` 时为多格高，整株一次放置                                                                                               |
| `cane`       | 像甘蔗或仙人掌那样向上成柱生长                                                                                                                         |
| `vine`       | 攀爬并悬挂在方块的侧面                                                                                                                                 |
| `portal`     | 把走进去的一切送往另一个维度                                                                                                                           |
| `container`  | 持有一个玩家可以打开的物品栏，大小不限，并能在首次打开时用战利品表填充自己。绘制成普通方块或箱子，取决于资源包的要求                                   |

### 文件键

*方块*

| 键                           | 必需                                | 值                                                | 默认值                                                                                         | 作用                                                                                                                                                                                                                                                                                                                      |
| ---------------------------- | ----------------------------------- | ------------------------------------------------- | ---------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `variants`                   | 是，除非 `compressable` 指定了 `of` | 变种名称到变种的对象                              |                                                                                                | 每个元数据值一个条目。键在方块状态、模型路径和语言键中命名该值。注册名来自文件自己的路径                                                                                                                                                                                                                                  |
| `type`                       | 否                                  | 上述类型之一                                      | `basic`                                                                                        | 方块采取哪种形态                                                                                                                                                                                                                                                                                                          |
| `material`                   | 否                                  | [方块材料](11-reference.md#值列表)之一            | `rock`; `banner`: `wood`                                                                       | 挖掘行为、活塞、火和液体                                                                                                                                                                                                                                                                                                  |
| `soundType`                  | 否                                  | [音效类型](11-reference.md#值列表)之一            | `stone`；`log` 为 `wood`，`leaves` 和 `crop` 为 `plant`，`stairs` 和 `wall` 取 `modelBlock` 的 | 脚步声、破坏和放置                                                                                                                                                                                                                                                                                                        |
| `mapColor`                   | 否                                  | [地图颜色](11-reference.md#值列表)之一            | 取自材料                                                                                       | 它在地图上的样子                                                                                                                                                                                                                                                                                                          |
| `harvestTool`                | 否                                  | `pickaxe`、`axe`、`shovel`                        | `pickaxe`                                                                                      | 用哪种工具采集                                                                                                                                                                                                                                                                                                            |
| `harvestToolLevel`           | 否                                  | 整数，0 或更大                                    | `0`                                                                                            | 0 为木，1 为石，2 为铁，3 为钻石，更高的数值用于材料 `harvestLevel` 更高的工具                                                                                                                                                                                                                                            |
| `silkHarvest`                | 否                                  | 布尔值                                            | `true`                                                                                         | `true`：精准采集返回方块本身。`false`：不返回                                                                                                                                                                                                                                                                             |
| `opensWith`                  | 否                                  | 物品 id                                           | 无                                                                                             | 使该方块成为一个锁箱：破坏它会掉落方块本身，而用指定物品右键会消耗一个、播放该方块的破坏音效、发放变种的 `drops` 列表并移除该方块。其他任何点击都会显示来自语言文件的动作栏文字 `tile.<pack>:<block>.<variant>.locked`                                                                                                    |
| `openSound`                  | 否                                  | 音效名称                                          | 破坏音效                                                                                       | 锁箱打开时播放的、代替其破坏音效的声音                                                                                                                                                                                                                                                                                    |
| `expDrop`                    | 否                                  | 带有 `min` 和 `max` 的对象                        | 无                                                                                             | 不用精准采集破坏时掉落的经验                                                                                                                                                                                                                                                                                              |
| `creativeTab`                | 否                                  | 标签页名称                                        | 无                                                                                             | 它出现在哪个标签页中                                                                                                                                                                                                                                                                                                      |
| `renderLayer`                | 否                                  | `solid`、`cutout`、`cutout_mipped`、`translucent` | 视类型而定                                                                                     | 如何绘制。默认值：`pane` 以及 `leaves` 为 `cutout_mipped`，`sapling`、`flower`、`cane`、`vine`、`ladder`、`torch`、`door`、`trapdoor`、`bell` 为 `cutout`，`portal` 为 `translucent`，其余为 `solid`（`opaque` 为 false 时为 `cutout`）。自行提供的模型同样适用；你设置的值优先                                           |
| `opaque`                     | 否                                  | 布尔值                                            | `true`                                                                                         | `true`：完全遮挡视线和光线。`false`：视线和光线穿过它；`sapling`、`flower`、`crop`、`cane`、`vine` 默认为 `false`                                                                                                                                                                                                         |
| `fullCube`                   | 否                                  | 布尔值                                            | 与 `opaque` 相同                                                                               | `true`：填满它的整个空间。`false`：不填满                                                                                                                                                                                                                                                                                 |
| `lightOpacity`               | 否                                  | 0 到 255                                          | 不透明时为 `255`，否则为 `0`                                                                   | 它吸收多少光                                                                                                                                                                                                                                                                                                              |
| `slipperiness`               | 否                                  | 浮点数                                            | `0.6`                                                                                          | 冰是 `0.98`                                                                                                                                                                                                                                                                                                               |
| `flammability`               | 否                                  | 整数                                              | `0`                                                                                            | 火烧毁它的难易程度                                                                                                                                                                                                                                                                                                        |
| `fireSpread`                 | 否                                  | 整数                                              | `0`                                                                                            | 火从它蔓延的难易程度                                                                                                                                                                                                                                                                                                      |
| `enchantPower`               | 否                                  | 数字，0 到 15                                     | `0`                                                                                            | 方块站在附魔台周围的环中时，会为附魔台增加多少力量，与书架的作用相同。书架为 `1`；附魔台总共最多读取 15 点力量                                                                                                                                                                                                            |
| `explosionResistanceDivisor` | 否                                  | 浮点数                                            | `1.0`                                                                                          | 对每个变种面对爆炸的 `resistance` 做除法                                                                                                                                                                                                                                                                                  |
| `modelBlock`                 | 否                                  | 方块名称                                          | `minecraft:stone`                                                                              | 当你的方块没有模型时借用其模型的方块                                                                                                                                                                                                                                                                                      |
| `modelMeta`                  | 否                                  | 整数                                              | `0`                                                                                            | 该模型的哪个变种                                                                                                                                                                                                                                                                                                          |
| `itemModel`                  | 否                                  | `state`、`item`                                   | `state`                                                                                        | `state` 跟随方块状态，`item` 寻找它自己的文件                                                                                                                                                                                                                                                                             |
| `tint`                       | 否                                  | `biome`、`none`，或十六进制颜色                   | 无                                                                                             | 需要模型中有 `tintindex` 才会显示                                                                                                                                                                                                                                                                                         |
| `plantTypes`                 | 否                                  | [植物类型](11-reference.md#值列表)的列表          | 无                                                                                             | 什么可以种在它上面                                                                                                                                                                                                                                                                                                        |
| `behavesAs`                  | 否                                  | `till`、`path`、`bush`、`animals` 的列表          | 无                                                                                             | 要采用的原版行为                                                                                                                                                                                                                                                                                                          |
| `blocksSpawns`               | 否                                  | 包含 `radius`、`mobs`、`entities` 的对象          | 无                                                                                             | 阻止该方块 `radius` 范围内的自然生成怪物。参见 [生成与天气屏蔽](#生成与天气屏蔽)                                                                                                                                                                                                                                          |
| `blocksWeather`              | 否                                  | 包含 `radius` 的对象                              | 无                                                                                             | 该方块 `radius` 范围内的柱子中，雨和雪停止下落。参见 [生成与天气屏蔽](#生成与天气屏蔽)                                                                                                                                                                                                                                    |
| `bounds`                     | 否                                  | 六个数字的列表，0 到 1                            | 完整方块                                                                                       | 准星瞄准的轮廓，写作 `[x1, y1, z1, x2, y2, z2]`；除非 `collision` 另行设置，它也是碰撞箱                                                                                                                                                                                                                                  |
| `collision`                  | 否                                  | `false`，或六个数字的列表，0 到 1                 | 方块自身的碰撞箱                                                                               | 实体撞上并能站立其上的碰撞箱，写作 `[x1, y1, z1, x2, y2, z2]`。`false`：实体直接穿过。无效的箱体或数值会被记入日志并忽略                                                                                                                                                                                                  |
| `speedFactor`                | 否                                  | 数字，0 或更大                                    | `1`                                                                                            | 实体在方块上每停留一刻，其速度就乘以该值。小于 `1` 会减速，大于 `1` 会加速                                                                                                                                                                                                                                                |
| `jumpFactor`                 | 否                                  | 数字，0 或更大                                    | `1`                                                                                            | 乘以从该方块上起跳的怪物或玩家的跳跃高度。`0` 会禁止跳跃。史莱姆和被骑乘的马不受其影响                                                                                                                                                                                                                                    |
| `requires`                   | 否                                  | 模组 id 或资源包命名空间的列表                    | 无                                                                                             | 除非全部存在，否则该文件会被跳过                                                                                                                                                                                                                                                                                          |
| `particle`                   | 仅限火把                            | `none`、`flame`、`colored`                        | `flame`                                                                                        | 火把上方的粒子；如需为任意方块设置粒子，请见 `particles`                                                                                                                                                                                                                                                                  |
| `particleColor`              | 仅限 torch                          | 十六进制颜色                                      | `FFFFFF`                                                                                       | 当 `particle` 为 `colored` 时使用                                                                                                                                                                                                                                                                                         |
| `smoke`                      | 仅限 torch                          | 布尔值                                            | `true`                                                                                         | `true`：冒烟。`false`：不冒烟                                                                                                                                                                                                                                                                                             |
| `contactDamage`              | 否                                  | 对象                                              | 无                                                                                             | 伤害站在该方块上的生物。参见[接触伤害与粒子](#接触伤害与粒子)                                                                                                                                                                                                                                                             |
| `particles`                  | 否                                  | 对象列表                                          | 无                                                                                             | 方块自身释放的粒子，适用于任何类型。参见[接触伤害与粒子](#接触伤害与粒子)                                                                                                                                                                                                                                                 |
| `randomTick`                 | 否                                  | 对象                                              | 无                                                                                             | 方块在自身的随机刻时变成另一个方块。`becomes` 是变成的方块状态（必填），`chance` 是每次随机刻的几率（`0` 到 `1`，默认 `1`），`sound` 是变化时在方块处播放的声音（默认无）。世界的 `randomTickSpeed` 必须大于 0。适用于普通方块及以其为基础的类型，不适用于植物、流体或其他有自身刻的类型。带 `spreadsOnto` 的方块照旧蔓延 |
| `detector`                   | 否                                  | 名称，如 `gate_sensor`                            | 无                                                                                             | 让方块报告红石变化。方块获得一个 `powered` 方块状态，随红石能量到达或离开而开启或关闭，并触发 `detector_change` 事件。仅适用于 `basic`、`ore` 和 `container` 方块，最多 8 个变体（meta 0 到 7）。否则 RDPL 会记录错误并忽略 `detector`，保留变体                                                                          |
| `detectorOnPlace`            | 否                                  | 布尔值                                            | `false`                                                                                        | 仅与 `detector` 一同使用。`true`：放置方块时也会触发 `detector_change`，无论是否通电。`false`：仅在之后其红石信号变化时触发                                                                                                                                                                                               |
| `leafSapling`                | 仅限 leaves                         | 方块名称                                          | 无                                                                                             | 它们掉落的树苗                                                                                                                                                                                                                                                                                                            |
| `leafSaplingChance`          | 仅限 leaves                         | 整数                                              | `5`                                                                                            | 被破坏的树叶掉落树苗的百分比几率，0 到 100。越高掉落得越频繁，每一级时运再增加 2                                                                                                                                                                                                                                          |
| `seed`                       | 仅限 crop                           | 物品名称                                          | `minecraft:wheat_seeds`                                                                        | 用于种植它的物品，以及未成熟作物掉落的东西                                                                                                                                                                                                                                                                                |
| `produce`                    | 仅限 crop                           | 物品名称                                          | `minecraft:wheat`                                                                              | 收获得到什么                                                                                                                                                                                                                                                                                                              |
| `maxAge`                     | 仅限 crop                           | 整数                                              | `7`                                                                                            | 有多少个生长阶段                                                                                                                                                                                                                                                                                                          |
| `growth`                     | 仅限植物                            | 对象                                              | 无                                                                                             | 见[生长](#生长)                                                                                                                                                                                                                                                                                                           |
| `tall`                       | crop、flower                        | 对象                                              | 无                                                                                             | 多格高。见[高大植物](#高大植物)                                                                                                                                                                                                                                                                                           |
| `sapling`                    | 仅限 sapling                        | 对象                                              | 无                                                                                             | 见[树苗](#树苗)                                                                                                                                                                                                                                                                                                           |
| `needsOxygen`                | crop、flower、sapling、leaves       | 布尔值                                            | `true`                                                                                         | `true`：使用 GalaxySpace 时，`crop`、`flower`、`sapling` 或 `leaves` 在没有氧气的地方会枯萎。`false`：不会因缺氧而枯萎。见[氧气](#氧气)                                                                                                                                                                                   |
| `portal`                     | 仅限 portal                         | 对象                                              | 无                                                                                             | 见[传送门与闸门](06-the-world-2.md#传送门与闸门)                                                                                                                                                                                                                                                                          |
| `container`                  | 仅限 container                      | 对象                                              | 无                                                                                             | 见[容器](#容器)                                                                                                                                                                                                                                                                                                           |
| `portway`                    | 仅限 portway                        | 对象                                              | 无                                                                                             | 见[传送通道](#传送通道)                                                                                                                                                                                                                                                                                                   |
| `bell`                       | 仅限 bell                           | 对象                                              | 无                                                                                             | 见[钟](#钟)                                                                                                                                                                                                                                                                                                               |
| `tagged`                     | 否                                  | `true` 或 `false`                                 | `true`                                                                                         | 仅用于 `log`：设为 `false` 时，方块不会加入矿物词典名称 `logWood`，`pillar` 就是这样做的                                                                                                                                                                                                                                  |
| `weight`                     | 否                                  | 0 或更大的数字                                    | 无                                                                                             | 方块物品的携带重量，单位与重量文件相同。优先于所有重量文件条目。见[物品重量](04-crafting-loot-and-trade.md#物品重量)                                                                                                                                                                                                      |

具有 `detector` 的方块会将红石变化报告给脚本，即[`detector_change` 事件](09-control-1.md#脚本事件)。其 `powered` 状态随世界保存，因此重启不会丢失。两种状态都使用方块状态文件已指定的变体绘制，且模型相同，所以方块状态无需 `powered` 变体。紧挨着电源放置的检测器会记录为已通电但不触发事件，除非 `detectorOnPlace` 为 `true`。为已放置的方块添加 `detector` 后，它们以未通电状态加载，并会在下一次邻居更新时报告。若检测器仍通电时从资源包中移除 `detector`，该方块会以无名占位变体加载，因此请先断开检测器的电源，再移除该键。

### 接触伤害与粒子

*方块*

```json
{
  "type": "basic",
  "material": "rock",
  "contactDamage": { "amount": 2.0, "damageType": "hot_floor", "every": 20, "skipsFireImmune": true, "sneakSafe": false },
  "particles": [
    { "type": "flame", "chance": 0.2, "count": 1, "spread": 0.5 },
    { "type": "smoke", "chance": 0.1, "count": 1, "spread": 0.4 }
  ],
  "variants": {
    "ember": { "meta": 0 },
    "cinder": { "meta": 1, "contactDamage": { "amount": 0 }, "particles": [] }
  }
}
```

所有方块类型都可以使用这两个键，流体除外（流体请使用它们的 `creatures` 键）。`contactDamage` 会伤害站在该方块上的生物，与原版岩浆的效果一样：每隔 `every` 游戏刻，每个生物都会受到 `amount` 点 `damageType` 伤害。潜行的玩家同样会受伤，除非 `sneakSafe` 为 `true`，原版岩浆即是如此。物品和其他非生物实体不会受伤。`particles` 会在方块附近的每个客户端上，每秒数次为每个条目绘制粒子：以给定的 `chance` 概率，在距离方块中心 `spread` 格以内、顶面上方的随机位置，生成 `count` 个 `type` 类型的粒子。变种自身的 `contactDamage` 或 `particles` 会替换文件中的对应设置。压缩层两者都不复制。

| 键                              | 必填 | 取值                     | 默认值      | 含义                                                                                                         |
| ------------------------------- | ---- | ------------------------ | ----------- | ------------------------------------------------------------------------------------------------------------ |
| `contactDamage.amount`          | 否   | 浮点数，0 到 1000        | `1.0`       | 每次伤害的数值；`0` 表示无伤害                                                                               |
| `contactDamage.damageType`      | 否   | 文本                     | `hot_floor` | 伤害来源：`hot_floor`、`in_fire`、`on_fire`、`lava`、`drown`、`magic`、`wither`、`generic`，或你自定义的名称 |
| `contactDamage.every`           | 否   | 整数（游戏刻），1 或更大 | `20`        | 两次伤害之间的游戏刻数                                                                                       |
| `contactDamage.skipsFireImmune` | 否   | `true` 或 `false`        | `true`      | `true`：具有防火能力的生物不会受到伤害                                                                       |
| `contactDamage.sneakSafe`       | 否   | `true` 或 `false`        | `false`     | `true`：潜行的玩家不会受到伤害                                                                               |
| `particles[].type`              | 是   | 粒子名称                 |             | 粒子，使用心形样式的 `particle` 键所接受的名称；需要参数的粒子会被跳过                                       |
| `particles[].chance`            | 否   | 浮点数，0 到 1           | `0.2`       | 游戏每次刷新该方块动画时，产生一次粒子的概率                                                                 |
| `particles[].count`             | 否   | 整数，1 到 16            | `1`         | 每次产生的粒子数                                                                                             |
| `particles[].spread`            | 否   | 浮点数，0 到 4           | `0.5`       | 粒子出现在距中心多远、距顶面多高的范围内                                                                     |

### 压缩层

*方块*

`compressable` 会在方块文件中元数据最低的变种之上堆叠层。该变种为第 0 层，每个文件只生成一组层。第 1 到 16 层使用 `<name>_compressed` 的元数据 0 到 15，第 17 到 20 层使用 `<name>_compressed_2` 的元数据。硬度和爆炸抗性随层数增加，每一层都掉落自身，工具和音效取自基础方块。

每一层还会获得矿物词典名称 `compressed<Name><n>x`，其纹理比低一层暗，并带有逐层增大的边框。会燃烧的基础方块让每一层的燃烧时间是低一层的十倍。

`container` 方块或具有 `detector` 的方块不能作为基底，因为压缩层是不具备这两者的普通方块。RDPL 会记录一条错误，并且不为其生成任何压缩层。

没有自己方块的文件可以改用 `item` 压缩一个物品。此时第 0 层是 RDPL 生成的方块：用九个该物品合成它，它又可以合成回九个。它使用 `<name>_compressed` 的元数据 0，因此这个方块保存第 0 到 15 层，`<name>_compressed_2` 保存其余层。它的纹理是物品本身的纹理，背景使用物品的颜色并加深。与 Additional Compression 一样，第 0 层硬度为 6，燃烧时间是单个物品的十倍；第 0 层的矿物词典名称从 `compressed<Name>1x` 开始，因此以物品命名的文件会得到与 Additional Compression 相同的名称。

要自己绘制各层，请在 RDPL 原本会绘制的位置放入一张 PNG：`assets/<namespace>/textures/blocks/<name>_compressed_<n>.png`，其中 `<namespace>` 是文件的命名空间，`<n>` 是层编号。RDPL 只绘制资源包中没有提供的层，因此你可以替换一层或全部层。若想保留 RDPL 的变暗效果和边框，但以另一幅图为起点，请改为给文件设置 `texture`，每一层都会由它生成。

```json
{
  "compressable": { "of": "minecraft:cobblestone", "layers": 9 }
}
```

```json
{
  "compressable": { "item": "minecraft:flint", "layers": 3 }
}
```

```json
{
  "type": "basic",
  "variants": {
    "slate": { "meta": 0 }
  },
  "compressable": { "layers": 9 }
}
```

```json
{
  "compressable": { "of": "minecraft:cobblestone", "layers": 3, "weight": "scaled" }
}
```

| 键        | 必需                         | 值                                   | 默认值         | 作用                                                                                                                                                                                                                                                  |
| --------- | ---------------------------- | ------------------------------------ | -------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `layers`  | 是，有 `item` 时可省略       | 1 到 20                              |                | 在第 0 层之上构建的层数。有 `item` 时，省略它只得到 X 的方块。之后调小不会移除已放置的方块，它们的元数据会缩到剩下的最高层                                                                                                                            |
| `of`      | 仅无 `variants` 和 `item` 时 | `id` 或 `id:meta`，元数据 0 到 15    | 无             | 没有 `variants` 的文件中要压缩的方块，可以是其他模组或原版方块，也可以是资源包定义的方块                                                                                                                                                              |
| `item`    | 仅无 `variants` 和 `of` 时   | `id` 或 `id:meta`，元数据 0 到 32766 | 无             | 没有 `variants` 的文件中要压缩的物品，可以是其他模组或原版物品。第 0 层，即 X 的方块，是 RDPL 用其中九个生成的普通方块，它是压缩层所依托的底层，正如圆石之于 `of`，且不计入 `layers`                                                                  |
| `texture` | 否                           | 纹理路径                             | 基础模型的纹理 | 用于构建各层的基础纹理，代替 RDPL 从基础方块或物品模型中读取的纹理。`item` 的元数据非 0 时需要                                                                                                                                                        |
| `recipes` | 否                           | 布尔值                               | `true`         | `true`：添加合成配方 `<name>_compress_<n>` 与 `<name>_decompress_<n>`：第 n-1 层的 9 个按 3x3 排列合成第 n 层的 1 个，反向则 1 个合成 9 个。对于 `item`，`_compress_0` 与 `_decompress_0` 将 9 个物品合成第 0 层，反向亦然。`false`：两种配方都不添加 |
| `weight`  | 否                           | `none` 或 `scaled`                   | `none`         | `scaled` 让每一层的权重逐级乘以 9：第一层为它所代表的 9 个物品的权重，再往上的一层则再乘以 9。基础权重即[物品重量](04-crafting-loot-and-trade.md#物品重量)系统为基础方块或物品给出的权重，包括默认权重。`none` 则让各层保持默认权重                   |

### 变种键

*方块*

| 键              | 必需 | 值                                   | 默认值       | 作用                                                                            |
| --------------- | ---- | ------------------------------------ | ------------ | ------------------------------------------------------------------------------- |
| `meta`          | 是   | 0 到 15                              |              | 该变种所占用的元数据值                                                          |
| `hardness`      | 否   | 浮点数                               | `1.0`        | 破坏它需要多久。黑曜石是 `50`，`-1` 表示不可破坏                                |
| `resistance`    | 否   | 浮点数                               | `5.0`        | 爆炸抗性                                                                        |
| `light`         | 否   | 0 到 15                              | `0`          | 发出的光                                                                        |
| `harvestLevel`  | 否   | 整数，0 或更大                       | `0`          | 为该变种覆盖工具等级。超过 3 时，只有材料 `harvestLevel` 同样高的工具才能挖掘它 |
| `rarity`        | 否   | `common`、`uncommon`、`rare`、`epic` | `common`     | 工具提示中的名称颜色                                                            |
| `maxSize`       | 否   | 1 到 64                              | `64`         | 堆叠上限                                                                        |
| `oreDict`       | 否   | 矿物词典名称的列表                   | 无           | 该变种所注册的矿物词典名称                                                      |
| `drops`         | 否   | 掉落物列表                           | 掉落自身     | 破坏它会得到什么                                                                |
| `contactDamage` | 否   | 对象                                 | 文件中的值   | 为该变种替换文件中的 `contactDamage`；写 `{ "amount": 0 }` 即可关闭             |
| `particles`     | 否   | 对象列表                             | 文件中的设置 | 为该变种替换文件中的 `particles`；`[]` 表示关闭粒子                             |
| `container`     | 否   | 含 `rows` 和 `columns` 的对象        | 文件的值     | 用于容器方块，该变体自己的大小。参见[容器](#容器)                               |

**元数据是永久的。** 变种所占用的数字会写入每一个包含它的存档。之后重新编号或重新排序变种，会把已放置的方块变成别的东西。请把新变种添加在末尾，并且永远不要重用数字。

`basic` 方块可以容纳十六个变种；`slab` 八个；`log` 和 `leaves` 四个，因为轴向和凋零标志需要各自的位；单状态类型只容纳一个。

### 掉落物

*方块*

```json
{
  "drops": [
    { "block": "mypack:ruby", "meta": 0, "amount": { "min": 1, "max": 3 }, "chance": 100, "guaranteed": true, "bonusChance": [1, 2, 3] },
    { "block": "minecraft:coal", "amount": 1, "chance": 25 },
    { "block": "minecraft:diamond", "weight": 1 },
    { "block": "minecraft:emerald", "weight": 4 },
    { "entity": "minecraft:silverfish", "amount": { "min": 1, "max": 2 }, "chance": 15 }
  ]
}
```

| 键            | 必需   | 值             | 默认值                                  | 作用                                                                                                                                                                               |
| ------------- | ------ | -------------- | --------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `block`       | 二选一 | 方块或物品名称 |                                         | 掉落什么                                                                                                                                                                           |
| `entity`      | 二选一 | 实体名称       |                                         | 方块破坏时放出的实体，代替物品                                                                                                                                                     |
| `meta`        | 否     | 整数           | `0`                                     | 它的哪个变种                                                                                                                                                                       |
| `amount`      | 否     | 整数或范围     | `1`                                     | 数量                                                                                                                                                                               |
| `chance`      | 否     | 0 到 100       | `100`；`guaranteed` 为 `false` 时为 `0` | 该掉落究竟发生的频率                                                                                                                                                               |
| `weight`      | 否     | 整数           | `0`                                     | 大于零时，该条目加入一个恰好产出一个掉落物的池。见下文                                                                                                                             |
| `bonusChance` | 否     | 整数列表       | 无                                      | 百分比几率列表，每个时运等级一个，从没有时运开始。每个值是该掉落物再出现一次（同样数量）的几率，与 `chance` 用同一次判定，所以最多只会多出一份。最后一个条目也适用于更高的时运等级 |
| `guaranteed`  | 否     | 布尔值         | `true`                                  | `chance` 的旧式简写。`true` 为 `100`，`false` 为 `0`                                                                                                                               |

每个没有 `weight` 的条目都独立判定，所以有三个这样条目的方块可能三个全掉，也可能一个都不掉。给条目加上 `weight`，它们就不再独立：它们组成一个池，每次方块破坏时恰好选中其中一个，几率与权重成比例。上面的例子中，钻石和绿宝石以一比四共用一个池，所以两者之一一定会掉出，其中绿宝石占五分之四，而红宝石和煤炭各自单独判定，银鱼又是另一回事。物品和实体分别入池，因此带权重的物品与带权重的实体不会互相竞争。

指定了 `entity` 的条目会在方块所在的位置放出一个实体，朝向随机，并且生物会按当地难度获得其通常的生成处理，所以它出现时带有它本来会有的装备和效果。`amount` 决定数量，`chance` 决定频率，`weight` 把它放入实体池。它在方块破坏时发生，无论是怎么破坏的，所以爆炸或活塞放出它们的效果与镐子无异。`meta`、`bonusChance` 和时运对实体没有意义，会被忽略。

同时指定了 `block` 和 `entity` 的掉落使用实体，并在日志中说明。

### 生长

*方块*

适用于 `crop`、`flower`、`cane` 和 `vine`。

```json
{
  "growth": {
    "stages": 8,
    "spread": 1,
    "maxHeight": 3,
    "drop": "mypack:reed",
    "dropCount": 1,
    "chance": 4,
    "produceCount": { "min": 0, "max": 2 },
    "needsSky": false,
    "needsWater": true,
    "waterRange": 2,
    "damage": false,
    "damageAmount": 1.0,
    "breaksNeighbors": false
  }
}
```

| 键                | 必需 | 值                                | 默认值  | 作用                                                                                                                                                                                                             |
| ----------------- | ---- | --------------------------------- | ------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `stages`          | 否   | 整数                              | `16`    | 完成之前的生长阶段数                                                                                                                                                                                             |
| `spread`          | 否   | 整数                              | `0`     | 仅限 `vine`。`0` 或 `1` 会关闭向侧面的蔓延。高于此值时，只有当侧面两格、上下一格范围内（含它自己）同种藤蔓的数量少于这个数，藤蔓才会向侧面蔓延一格，所以数字越大，它长得越密。它永远不会蔓延到比下一格更远的地方 |
| `maxHeight`       | 否   | 整数                              | `3`     | 仅限 cane。柱子能长多高                                                                                                                                                                                          |
| `drop`            | 否   | 物品名称                          | 无      | 破坏时掉落什么                                                                                                                                                                                                   |
| `dropCount`       | 否   | 整数                              | `1`     | 数量                                                                                                                                                                                                             |
| `chance`          | 否   | 整数，1 或更大                    | `1`     | 仅适用于作物。随机刻只有每这么多次中的一次会进入原版自身的生长判定，因此它是乘在该判定上，而不是替代它。`4` 会让作物生长得约为未设置该键时的四分之一快。小于 1 的值按 1 计算。骨粉会忽略此设置                   |
| `produceCount`    | 否   | 整数，或 `{ "min": 0, "max": 2 }` | `1`     | 仅适用于作物。完全成熟的作物每次收获时掷骰，决定掉落多少个作物物品。`min` 为 0 时可能什么都不掉。种子不变。配合 `tall` 与 `produceFrom: all` 时，每个成熟的部分都会各自掷骰                                      |
| `needsSky`        | 否   | 布尔值                            | `false` | `true`：只在能看到天空的地方生长。`false`：不需要天空                                                                                                                                                            |
| `needsWater`      | 否   | 布尔值                            | `false` | `true`：只在水附近生长。`false`：不需要水                                                                                                                                                                        |
| `waterRange`      | 否   | 整数                              | `1`     | 那片水可以有多远                                                                                                                                                                                                 |
| `damage`          | 否   | 布尔值                            | `false` | `true`：伤害接触它的一切。`false`：不造成伤害                                                                                                                                                                    |
| `damageAmount`    | 否   | 浮点数，单位为半颗心              | `1.0`   | 伤害有多大                                                                                                                                                                                                       |
| `breaksNeighbors` | 否   | 布尔值                            | `false` | `true`：像仙人掌一样，破坏放在它旁边的方块。`false`：不破坏                                                                                                                                                      |

### 高大植物

*方块*

`tall` 对象可以让作物或花朵长成多格高。作物会随着年龄增长逐格向上长出各个部件，花朵则像原版的双格植物那样整株一次放置。

```json
{
  "type": "crop",
  "seed": "mypack:corn_seed",
  "produce": "mypack:corn_cob",
  "maxAge": 7,
  "opaque": false,
  "tall": {
    "parts": 3,
    "rise": [3, 5],
    "produceFrom": "all",
    "regrow": true
  }
}
```

| 键            | 必需 | 值                                                         | 默认值                                     | 作用                                                                                                                                                                                                                                                     |
| ------------- | ---- | ---------------------------------------------------------- | ------------------------------------------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `tall`        | 否   | 对象                                                       | 无                                         | 存在：长成后植物有 `parts` 格高。不存在：只有一格                                                                                                                                                                                                        |
| `parts`       | 否   | 整数 `2` 到 `4`                                            | `3`                                        | 总共几格高。除基础方块外，还会注册 `<name>_part1` 到 `<name>_part<parts - 1>`。超出范围的值会被截到范围内                                                                                                                                                |
| `rise`        | 否   | `parts - 1` 个整数的列表，每个为 `1` 到 `maxAge`，严格递增 | 第 `n` 个部件为 `ceil(maxAge * n / parts)` | 仅限作物。第 `n` 个部件出现时基础方块的年龄。列表不合法时日志里会报错，并使用默认值                                                                                                                                                                      |
| `produceFrom` | 否   | `base` 或 `all`                                            | `base`                                     | 仅限作物。`base`：只有基础方块掉落产物和种子，部件什么都不掉。`all`：每个已完全长成的部件也各掉落一个产物                                                                                                                                                |
| `regrow`      | 否   | 布尔值                                                     | `false`                                    | 仅限作物。`false`：破坏任一部件会毁掉整株植物。`true`：破坏基础方块之上的第 `n` 个部件，会移除第 `n` 个及以上的部件，并把基础方块的年龄设为 `rise[n-1] - 1`，让它们重新长出。砍断绝不会破坏基础方块，所以要配合 `produceFrom: all`，否则砍断不会得到产物 |

`opaque: false` 是必需的，因为没有它的内容作物会自己掉落，而且各个部件读取的是同一个方块文件。`seed` 和 `produce` 含义不变，基础方块站在什么上面仍由 `growth.soil` 和种子物品的 `soil` 决定。部件不需要土壤和光照。

**每种类型对 `tall` 的反应各不相同。**

| 类型                      | 带 `tall` 时                                                                                                                                                       |
| ------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `crop`                    | 各个部件随基础方块的年龄升起，年龄由 `rise` 给出                                                                                                                   |
| `flower`                  | 所有部件一次放置，`rise`、`regrow` 和 `produceFrom` 会被忽略，并在日志里给出警告。放置时上方需要有空位，与原版双格植物相同，否则放置失败。基础方块的物品只掉落一次 |
| `cane`、`vine`、`sapling` | 不支持：`tall` 会被忽略并给出警告。甘蔗和藤蔓本来就会长成一列，高度到 `growth.maxHeight`，树苗则长成树                                                             |

**作物如何生长。** 只有基础方块会 tick，它的光照、土壤和生长条件与没有 `tall` 时一样取自环境。年龄变化时，无论来自 tick 还是骨粉，都会在第一个上方方块被占用的部件之前停下，并在之后的 tick 里再试。基础方块的年龄一达到某个部件的 `rise` 年龄，该部件就会被设置或放置。因区块边缘或命令而丢失的部件，会在基础方块的下一次 tick 时回来。由世界生成或命令放置、年龄已长成的基础方块，也以同样方式得到它的部件。

**如何破坏。** 部件只能站在基础方块或其下方的部件上。无论原因如何，破坏部件下方的任何东西都会使它掉落，每个部件按各自的规则只掉落一次。`regrow` 为 `false` 时，玩家破坏某个部件也会破坏基础方块；以其他方式丢失的部件由基础方块重新长出。创造模式破坏不掉落任何东西。对任一部件使用骨粉，作用于基础方块。

**碰撞箱与外观。** 部件没有碰撞。基础方块在第一个 `rise` 年龄之前保持原版按年龄变化的作物碰撞箱，之后是完整方块，而部件是向内缩进两像素的完整方块。对部件使用中键取方块得到种子，花朵则得到基础方块的物品。每个部件都有自己的方块状态和模型，见[按类型划分的方块状态](#按类型划分的方块状态)；茎画在基础方块和中间部件上，穗画在顶端。

### 蔓延

*方块*

适用于 `basic` 和 `ore` 方块。方块只要写明自己蔓延到哪些方块上，就会像草蔓延到泥土上那样工作。

```json
{
  "spreadsOnto": ["minecraft:dirt", "minecraft:dirt:1"]
}
```

| 键            | 必需 | 值           | 默认值 | 作用                                         |
| ------------- | ---- | ------------ | ------ | -------------------------------------------- |
| `spreadsOnto` | 否   | 方块名称列表 | 无     | 它蔓延到的方块。列表中的第一个是它变回的方块 |

该方块会受到随机刻，规则与原版草一致。头顶光照为 9 或更高时，它每刻尝试四次，目标位置在左右各一格以内、从下方三格到上方一格之间随机选取。如果该位置是列表中的方块，位置上方的光照为 4 或更高，且其上方的方块遮挡的光不超过 2，该位置就会变成此方块。头顶光照低于 4 且上方方块遮挡的光超过 2 时，它变回列表中的第一个方块。`minecraft:dirt` 只表示普通泥土；元数据写在第三段，所以 `minecraft:dirt:1` 是粗泥土。

### 树苗

*方块*

下面一次性展示每一个键。真实的文件只写它需要的那些。

```json
{
  "sapling": {
    "soil": ["minecraft:grass", "minecraft:dirt"],
    "stages": 3,
    "chance": 5,
    "light": 9,
    "log": "mypack:ruby_log",
    "leaves": "mypack:ruby_leaves",
    "height": 5,
    "structure": "mypack:ruby_tree"
  }
}
```

`structure` 会用你的某个模板取代生成的树，这是建造生成器做不到的东西的办法，而方块中的其他部分都不需要再写。改在 `structures` 下列出多个，树苗每次生长时就会从中选一个，这样一片树林就不会总是同一棵树：

```json
{
  "sapling": {
    "structures": [
      { "structure": "mypack:ruby_tree", "weight": 3 },
      "mypack:tall_ruby_tree"
    ]
  }
}
```

| 键           | 必需 | 值               | 默认值             | 作用                                                                                                                                            |
| ------------ | ---- | ---------------- | ------------------ | ----------------------------------------------------------------------------------------------------------------------------------------------- |
| `soil`       | 否   | 方块名称列表     | 无                 | 它能在什么上生长                                                                                                                                |
| `stages`     | 否   | 整数             | `2`                | 变成树之前的生长阶段数                                                                                                                          |
| `chance`     | 否   | 整数             | `7`                | 每个随机刻 N 分之一                                                                                                                             |
| `light`      | 否   | 0 到 15          | `9`                | 所需的光照等级                                                                                                                                  |
| `log`        | 否   | 方块名称         | `minecraft:log`    | 树干方块                                                                                                                                        |
| `leaves`     | 否   | 方块名称         | `minecraft:leaves` | 树叶方块                                                                                                                                        |
| `height`     | 否   | 整数             | `4`                | 树干高度                                                                                                                                        |
| `structure`  | 否   | `namespace:name` | 无                 | 长成这个模板，而不是生成的树                                                                                                                    |
| `structures` | 否   | 列表             | 无                 | 可长成的多个模板，每次生长时选择一个。每个条目写作 `{ "structure": "namespace:name", "weight": 3 }`，或写裸名称表示几率均等。会覆盖 `structure` |

**逐步生长的树。** 给树苗一个 `trees` 列表后，它不再一次性掉下整棵树。在完成自身的阶段后，它会开始长一棵树，每次长几格，直到你列出的最终形状。下面每个键都是可选的，没有 `trees` 时它们都不会被读取，树苗的行为与上面一样。有 `trees` 时，`structure` 与 `structures` 会被忽略，加载时日志会写一条警告。

```json
{
  "sapling": {
    "stages": 2,
    "chance": 5,
    "light": 9,
    "trees": [
      { "structure": "mypack:oak_tall", "weight": 3, "turns": ["none", "half"], "mirrors": ["none", "leftright"] },
      { "vanilla": "minecraft:sapling:2", "weight": 1 },
      { "own": true, "weight": 1, "inSteps": true }
    ],
    "steps": 0,
    "blocked": "wait",
    "growBy": "time",
    "stepTicks": 1200,
    "catchUp": "world",
    "catchUpLimit": 0,
    "bonemeal": "step",
    "bonemealTicks": 600,
    "bonemealChecks": false,
    "biomes": ["minecraft:forest"],
    "needsSky": false,
    "needsWater": false,
    "waterRange": 1
  }
}
```

| 键               | 必需                           | 值                      | 默认值                                               | 作用                                                                                                                                                                                                                                       |
| ---------------- | ------------------------------ | ----------------------- | ---------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `trees`          | 否                             | 树形条目列表            | 无                                                   | 树苗可以长成的最终形状，每个可带可选的 `weight`（整数，1 或以上，默认 1）。树开始生长时选出一个。见下方树形条目                                                                                                                            |
| `steps`          | 否                             | `0`，或 4 到 64         | `0`                                                  | 树从开始到完整大小要走的步数。`0` 根据选中形状的高度和宽度算出，取值在 4 到 64 之间。其他超出 4 到 64 的值会被限制到该范围，并写一条警告日志。`stages` 是树开始前树苗自己的阶段，`steps` 是之后树的生长                                    |
| `blocked`        | 否                             | `wait`、`reset`、`drop` | `wait`                                               | 某一步没有空间放置树干原木时怎么办。`wait` 在下次机会时再试。`reset` 清除树已放置的全部内容，并把树苗重置回第 0 阶段。`drop` 清除全部内容，并把树苗以物品形式掉落                                                                          |
| `growBy`         | 否                             | `chance`、`time`        | `chance`                                             | `chance` 每当一次生长刻通过 `chance` 且条件满足时长一步。`time` 在条件满足期间，每 `stepTicks` 个游戏刻长一步                                                                                                                              |
| `stepTicks`      | 与 `growBy` 为 `time` 一同使用 | 整数，1 或以上          | 无                                                   | 定时模式下每步的刻数。树苗自己的阶段也计算在内，因此从种下到完整的树，所需刻数为 `stepTicks` 乘以阶段数再加上 `steps`。`growBy` 为 `time` 却缺少它时，树苗改为按几率生长，加载时写一条错误日志                                             |
| `catchUp`        | 否                             | `world`、`pause`        | `world`                                              | 区块卸载时的定时模式。`world` 在区块重新加载时计入这段时间，并按加载时的条件判定。`pause` 则不计入                                                                                                                                         |
| `catchUpLimit`   | 否                             | 整数，0 或以上          | `0`（无上限）                                        | 一次区块加载最多补上的步数。超出的已积累时间会被丢弃                                                                                                                                                                                       |
| `bonemeal`       | 否                             | `step`、`time`、`off`   | 树苗：和以前一样每次使用一个阶段；生长中的树：`step` | `step` 每次使用给一步，可以是树苗的一个阶段或树的一个生长步，不做几率判定。`time` 把 `bonemealTicks` 加到时钟上；在几率模式下等同于 `step`。`off` 让骨粉不起作用，也不会被消耗，对树苗和树都适用。潜行生长（Sneak grow）的骨粉模式跟随此键 |
| `bonemealTicks`  | 否                             | 整数，0 或以上          | `0`                                                  | `bonemeal` 为 `time` 时，每次使用增加的刻数                                                                                                                                                                                                |
| `bonemealChecks` | 否                             | 布尔值                  | `false`                                              | `true`：骨粉的一步也需要满足条件，且空间始终会检查。`false`：不需要，只检查空间                                                                                                                                                            |
| `biomes`         | 否                             | 生物群系 ID 列表        | 任意生物群系                                         | 树只在这些生物群系中生长                                                                                                                                                                                                                   |
| `needsSky`       | 否                             | 布尔值                  | `false`                                              | 与植物相同。`true`：生长的顶端必须能看到天空。`false`：不需要                                                                                                                                                                              |
| `needsWater`     | 否                             | 布尔值                  | `false`                                              | 与植物相同。`true`：树根附近必须有水。`false`：不需要                                                                                                                                                                                      |
| `waterRange`     | 否                             | 整数                    | `1`                                                  | 从树根向外查找水的距离                                                                                                                                                                                                                     |

`light`、`biomes`、`needsSky` 和 `needsWater` 是两种模式下都生效的条件。`chance` 只在 `growBy` 为 `chance` 时读取；在树苗上，它保持“N 分之一”的含义，每个生长步与一个阶段以相同的 N 分之一几率通过。水与生物群系在树根处检查。光照与天空在生长的顶端读取，因此树自己的树冠永远不会遮住它。树苗方块原有的水源规则在它仍是树苗时依然适用。

在定时模式下，卸载的树会在其区块加载时，按当时的条件补上错过的时间。卸载期间发生的夜晚或干旱不会被另外扣除。在 `time` 模式下生长的树，即使 randomTickSpeed 为 0 也会继续生长；但由世界生成或结构放置的树苗只从随机刻开始，因此 randomTickSpeed 为 0 时它会等待。

`structure` 模板的树干必须站在它的中心列上，即模板宽度与深度的中点，向下取整。树会绕这一列旋转与镜像，因此树干在每次旋转后都留在树苗原来的位置。模板中若没有距该列一格以内的原木，或者根本没有原木，则会整体一次放置。

骨粉可作用于树干的任意原木，包括 2x2 树干的每一列以及其上的每根原木，而不只是底部。它遵循 `bonemeal` 设置，并让树生长一步。

2x2 的定时树苗会长成一棵树：方块中第一个到达时间的树苗长出巨型树，其余三个则被它消耗掉。

如果你编辑了模板或 `trees` 列表，或移除了树苗，已经从它生长出来的树会停止生长；方块保留在原处，日志会说明原因。在两次检查之间，由 `/setblock` 等命令放在树的位置上的同种方块，会被视为树的一部分。

超过 4096 个方块，或超出以起点为中心、宽 48、高 64、深 48 方块的框的形状，会一次性整体生长，并输出一行日志。该框向左右各延伸 24 格，向下 16 格，向上 47 格。

每个树形条目是 `structure`、`vanilla` 或 `own` 之一：

```json
{
  "trees": [
    { "structure": "mypack:oak_tall", "weight": 3, "turns": [{ "turn": "half", "weight": 2 }, "none"], "mirrors": ["none", "frontback"] },
    { "vanilla": "minecraft:sapling:5" },
    { "own": true, "inSteps": true }
  ]
}
```

| 字段               | 值                                       | 默认值                                                                                                             | 作用                                                                                                              |
| ------------------ | ---------------------------------------- | ------------------------------------------------------------------------------------------------------------------ | ----------------------------------------------------------------------------------------------------------------- |
| `structure`        | 模板的 `namespace:name`                  | 无                                                                                                                 | 最终形状是该模板，以树苗为中心放置（与上面的 `structure` 相同），然后绕其中心列镜像与旋转。树干必须站在该列上     |
| `turns`、`mirrors` | 列表，与印记的 `turns` 和 `mirrors` 相同 | 仅 `none`                                                                                                          | 树开始生长时选定一次。只有 `structure` 条目会读取它们；在其他条目中，它们会写一条警告日志                         |
| `vanilla`          | `minecraft:sapling:<meta>`               | 无                                                                                                                 | 最终形状是原版该树苗在此处会长出的树，使用原版自己的几率和 2x2 规则。来自其他模组的 ID 是错误，该条目会被丢弃     |
| `own`              | `true`                                   | 无                                                                                                                 | 最终形状是匹配的树苗自己长出的树。你的方块使用它生成的树；原版树苗使用它自己的树，与 `vanilla` 相同               |
| `inSteps`          | 布尔值                                   | 对 `structure`、`vanilla` 为 `true`，`own` 用于原版或 RDPL 树苗时也为 `true`；`own` 用于其他模组的树苗时为 `false` | `true` 分步生长树。`false` 在树开始生长时整体放置该形状，因此模组的树会按照模组设计的样子生长，除非你选择启用分步 |
| `weight`           | 整数，1 或以上                           | `1`                                                                                                                | 它在选取中所占的份额                                                                                              |

### 氧气

*方块*

```json
{
  "type": "flower",
  "needsOxygen": false
}
```

将 GalaxySpace 的 `enableOxygenForPlantsAndFoods` 设为 `true` 后，在没有氧气的世界里，`crop`、`flower` 或 `sapling` 会枯萎成枯死的灌木或消失，`leaves` 则会枯干。凡是周围没有密封房间或氧气泡维持空气的地方都会如此，在极热或极冷的世界里，没有温控的地方也一样；`"needsOxygen": false` 会让该方块免受影响，使它在那里像在主世界一样存活。

## 容器

*方块与物品*

`<namespace>/blocks/*.json`

```json
{
  "type": "container",
  "material": "wood",
  "creativeTab": "decorations",
  "container": {
    "rows": 6,
    "columns": 9,
    "lootTable": "minecraft:chests/simple_dungeon",
    "chestModel": true,
    "guiTexture": "mypack:textures/gui/crate.png",
    "guiWidth": 176,
    "guiHeight": 222,
    "bauble": "body"
  },
  "variants": [ { "name": "crate", "hardness": 2.5 } ]
}
```

携带的容器物品可以通过其变种改变大小，即使用变种自己的 `container` 对象：

```json
{
  "container": { "rows": 3, "columns": 9, "bauble": "body" },
  "variants": {
    "small":  { "meta": 0 },
    "medium": { "meta": 1, "container": { "rows": 4 } },
    "large":  { "meta": 2, "container": { "rows": 6, "columns": 11 } }
  }
}
```

整合包可以用 `blacklist` 阻止某些物品放入容器，并用 `uses` 设置携带的容器可以被打开的次数：

```json
{
  "container": { "rows": 3, "blacklist": ["minecraft:tnt", "minecraft:shulker_box", "#oreDiamond"] }
}
```

```json
{
  "container": { "rows": 3, "ender": true, "enderOwner": "team", "tooltip": true, "uses": 100, "wornOut": "break" }
}
```

| 设置              | 类型         | 默认值   | 作用                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| ----------------- | ------------ | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `rows`            | 整数         | `3`      | 槽位的行数，1 到 9                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `columns`         | 整数         | `9`      | 每行的槽位数，1 到 12                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `lootTable`       | 文本         | 空       | 第一次有任何东西接触其内容物时（玩家打开、漏斗、比较器或将其破坏）会向方块中投放的战利品表，与地牢箱子的填充方式完全一致。玩家自己放置的容器不会触发。留空则保持空容器                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `chestModel`      | 布尔值或文本 | `false`  | `true`：渲染为带可开合箱盖的箱子，使用原版箱子贴图；形如 `mypack:blocks/strongbox_chest` 的纹理名称则改用你自己的箱子贴图表，放置的方块和物品都适用。请给方块状态指定模型 `resourcedatapackloader:pack_chest`，并在 `texture` 下写上同一个名称，这样你手中的物品也是箱子的形状。带箱子模型的方块还会像原版箱子一样把 `opaque` 默认设为 `false`，因此光线不会在该方块处被截断，箱子也不会被画得发暗。`false`：渲染为你自己模型的普通方块。                                                                                                                                                                                                                                 |
| `facing`          | 布尔值       | `false`  | `true`：放置的方块会将正面（模型的北面）朝向玩家。在 1.12.2 上，你的 blockstate 文件必须写出各个变体，例如 `"facing": {"north": {}, "east": {"y": 90}, "south": {"y": 180}, "west": {"y": 270}}`；在之后的版本上，由生成的 blockstate 旋转模型，你自己的 blockstate 文件也可以写 `facing`。结构旋转时它也会随之旋转。仅用于方块；用在物品上，或与 `chestModel`、`shulkerModel` 同用时，会输出错误信息                                                                                                                                                                                                                                                                     |
| `shulkerModel`    | 布尔值或文本 | `false`  | `true`：绘制为潜影盒，箱盖会随开启而抬起并转动，开关音效与原版潜影盒相同，并使用原版紫色的贴图。填入如 `minecraft:entity/shulker/shulker_red` 这样的贴图名称，或你自己按原版布局制作的贴图表，则改为绘制该贴图，对放置的方块和物品同样适用。与原版潜影盒一样，箱体朝向放置时所贴靠的那一面，因此在地面上竖立，在天花板上倒挂，在墙面上侧放；通过命令或结构以其他方式放下的，则竖立。请在方块状态中指定模型 `resourcedatapackloader:pack_shulker`，并在 `texture` 中填入同一名称，这样手中的物品也是箱子的形状。与 `chestModel` 一样，它默认 `opaque` 为 `false`。同时设置两者时会绘制为箱子，忽略 `shulkerModel`，并输出一行错误信息。`false`：按 `chestModel` 的设置绘制 |
| `guiTexture`      | 文本         | 空       | 界面使用你自己的背景图片。留空则根据行数和列数所需的大小，用原版箱子界面拼出一张                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `guiWidth`        | 整数         | 无       | 该图片的宽度，使用 `guiTexture` 时必需                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `guiHeight`       | 整数         | 无       | 该图片的高度，使用 `guiTexture` 时必需                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `keepContents`    | 布尔值       | `false`  | `true`：破坏方块时，它会作为一个物品掉落，并保留里面的全部内容，就像潜影盒一样；放置该物品后，内容会原样放回。无论用什么工具破坏，还是被爆炸摧毁，掉落的都是方块本身而不是 `drops` 列表，铁砧改的名字也会保留，且不可堆叠；创造模式玩家破坏空的方块时什么也不掉落。物品的提示框会显示里面装有几组物品。它不能放进其他由包定义的容器或随身携带的容器，漏斗也无法把它送进带有 `keepContents` 的方块，因此不会出现嵌套；原本已在里面的容器物品会在方块被破坏时掉出来。仅适用于方块。`false`：内容物照旧散落一地                                                                                                                                                              |
| `ender`           | 布尔值       | `false`  | `true`：打开玩家自己的存储，代替容器自身的槽位，如同末影箱。所有设置了 `ender` 的容器（无论是方块还是物品，无论拿在手中还是装备在 Baubles 槽位中）打开的都是同一份存储，而每位玩家放入的东西只属于他自己，除非 `enderOwner` 指定了另一份存储。该存储随世界保存，每位玩家在所有维度中各一份，死亡后依然保留；它最多可容纳 108 格，容器显示其中前 `rows` × `columns` 格，因此较小的容器会把其余格子藏起来，但不会丢失。其上的 `lootTable` 和 `keepContents` 会被忽略，并会输出一行错误信息说明此事。除非 `enderAutomation` 设为 `true`，否则漏斗或管道无法向其中放入物品。`false`：容器使用自己的槽位                                                                       |
| `contentsLine`    | 布尔值       | `false`  | 仅适用于物品：`true` 会为物品添加一行提示，`Holds 3 stacks`，统计其中装有的组数，与带有 `keepContents` 的方块已有的做法一样。`false` 时物品上不显示这一行                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `enderChest`      | 布尔值       | `false`  | `true`：在设有 `ender`、最多 27 格、`enderOwner` 为 `player` 且没有 `enderAutomation` 的容器上，所有者在线时会打开其原版末影箱，代替玩家自己的存储。在其他任何容器上会记入日志并忽略。`false`：打开玩家自己的存储                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `enderAutomation` | 布尔值       | `false`  | `true`：仅对带有 `ender` 的方块有效。此时漏斗、管道和比较器会使用放置该方块的玩家的存储进行工作，无论该玩家是否在线：它们会向其中放入物品、取出物品，并读取其在前 `rows` × `columns` 格中的填充程度。打开该方块的人仍然只看到自己的存储。由非玩家放置的方块，或在旧版本中于此选项设为 `true` 之前放置的方块，没有所有者，在被破坏并重新放置之前，对自动化保持关闭。若未设置 `ender`，此时 `true` 会被忽略并输出一行错误信息。`false`：漏斗、管道和比较器不会接触该存储                                                                                                                                                                                                    |
| `enderOwner`      | 文本         | `player` | 在 `ender` 容器上，决定打开哪一份存储。`player`：打开者本人的存储。`team`：打开者所在队伍共享的一份存储。`placer`：放置该方块的玩家的存储，对所有人都相同。若没有队伍，或没有放置者（例如手持的物品），则打开打开者自己的存储。在没有 `ender` 的容器上会记入日志并忽略                                                                                                                                                                                                                                                                                                                                                                                                    |
| `tooltip`         | 布尔值       | `false`  | `true`：物品会获得关于该容器的灰色工具提示行，包括其打开的末影存储属于谁、它放置为或清洗为什么、剩余使用次数以及 Baubles 槽位，每项仅在适用时显示。`false`：没有这些行                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `bauble`          | 文本         | 空       | 仅限物品：可佩戴它的 Baubles 槽位，可选 `amulet`、`ring`、`belt`、`trinket`、`head`、`body` 或 `charm`。背包通常使用 `body` 或 `charm`。未安装 Baubles 时此项被忽略，物品的其余功能照常工作。每个名称对应 Baubles 标签页中的一个格子，所以要求 `body` 的物品只适合那个格子；`ring` 是两个戒指格子，`trinket` 则适合所有格子。Baubles 是软依赖：它存在时本模组在其之后加载，不存在时照常运行，因此指定槽位的资源包在从未听说过 Baubles 的服务器上也是安全的。                                                                                                                                                                                                              |
| `blacklist`       | 文本列表     | 无       | 不能放入的物品，写作物品名称（可带可选的 meta）或 `#` 矿物词典名称。点击、Shift 点击和漏斗都会拒绝它们。保存内容的容器物品和潜影盒类方块本来就始终被拒绝。                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `uses`            | 整数         | `0`      | 对于携带的容器物品，表示它可以被打开的次数。每次打开消耗一次；达到上限后，它会留在物品栏中，并拒绝打开。进度条显示剩余次数。`0` 表示无限制。方块会忽略此设置，并输出一行错误信息                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `wornOut`         | 文本         | `keep`   | 随身携带的容器在 `uses` 用完时会怎样：`keep` 保留并拒绝打开，`break` 在最后一次打开时被用掉。末影存储中的内容永远不会丢失                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |

在物品上，变种可以携带自己的 `container` 对象。变种中的键会替换物品的键；变种未填写的部分保持物品所设定的值。大小、模型、`ender` 以及其余设置都会按每个堆叠，从其变种中读取，因此同一物品可以以多种大小出售。没有 `container` 的变种使用物品的设置。存放的物品保存在堆叠的数据中，按格子编号存放，因此堆叠改为更大的变种后，其内容会保留。

放置的容器方块可以按变体改变大小。这里方块为 3×9，`big` 变体为 6×9，`wide` 变体为 3×12：

```json
{
  "container": { "rows": 3, "columns": 9 },
  "variants": {
    "small": { "meta": 0 },
    "big":   { "meta": 1, "container": { "rows": 6 } },
    "wide":  { "meta": 2, "container": { "columns": 12 } }
  }
}
```

| 键        | 类型 | 默认值   | 作用                                                              |
| --------- | ---- | -------- | ----------------------------------------------------------------- |
| `rows`    | int  | 方块的值 | 放置时该变体的行数，1 到 9；超出的值会被截到此范围并输出一行错误  |
| `columns` | int  | 方块的值 | 放置时该变体的列数，1 到 12；超出的值会被截到此范围并输出一行错误 |

方块变体只能改变大小；其他键会被报告为未知。没有 `container` 的变体沿用方块的大小，没有 `container` 的方块会忽略它并输出一行错误。大小在容器被放置、打开、升级或由携带的物品放下时读取，因此携带容器的 `placesAs` 必须与方块的至少一个变体大小相同，并且只有大小相符的变体才会由该物品放置。如果变体比被升级的容器小，则拒绝升级到该变体。

**九行乘十二列是上限**，这是 Iron Chest 提供的最大尺寸，也是一个界面所能容纳的最大值。要求更大的资源包会被截到该上限，并输出一行错误说明。关于最高的情况有一点警告：九行的界面高 276 像素，而 1080 显示器在 GUI 缩放 `auto` 下只有 270，因此顶部和底部各被裁掉三像素——缩放设为 3 即可完整显示。Iron Chest 能放下九行，是因为它自带更紧凑的贴图；想要同样效果的资源包可以设置 `guiTexture` 并自己绘制。

**界面是绘制出来的，而不是随包提供的。** 九列及以下、六行及以下的容器直接使用原版箱子界面，看起来与该尺寸的箱子完全一样。更大的则在绘制时由同一张图片拼装而成——顶边、按需重复的一行槽位，以及带有玩家自身物品栏的底部——因此资源包可以要求任何原版界面都不涵盖的尺寸，而无需自带图片。`guiTexture` 会在资源包想要自己外观的地方覆盖以上所有内容，此时 `guiWidth` 和 `guiHeight` 必须给出其大小，否则会改用绘制的版本，并输出一行错误说明。

**方块的行为。** 它在存档和重新加载后保留内容，被破坏时掉落内容，通过红石比较器反映其装满程度，并且可以像箱子一样在铁砧中改名。`chestModel` 会赋予它箱子的开启音效和箱盖动画，`shulkerModel` 则赋予它潜影盒的音效和抬起的箱盖；两者都不设置时，方块使用你自己的 `modelBlock` 所指定的模型绘制，因此板条箱、木桶或柜子都可以。

**末影容器每个玩家只有一个存储。** 将已经装有物品的容器的 `ender` 设为 `true`，这些物品会留在原处：物品会将其隐藏，`ender` 为 `false` 时重新显示；方块则在被破坏时掉落它们。存储中的内容不会随物品一起移动，因此末影背包可以丢弃、丢失或交易，而其中的内容不会随之而去。没有 `enderAutomation` 时，漏斗仍然可以取出方块在 `ender` 设为 `true` 前所装的东西，比较器读取的是这些残留物，而不是存储。将 `enderAutomation` 设为 `true` 后，方块会记住放置它的玩家，漏斗或管道移动的一切都会进出该玩家的存储，也就是他的袋子和其他末影方块所打开的同一个存储。

**给箱子上色。** 箱子贴图表就是一张普通纹理，所以像素图无需画一个像素就能给原版贴图表重新着色：`extends` 它并给出一个 `tint`，然后在 `chestModel` 中以及模型的 `texture` 中写上该像素图的名称。

```json
{
  "extends": "minecraft:textures/entity/chest/normal",
  "tint": {
    "from": "#241A12",
    "to": "#D8BC80"
  }
}
```

放置的方块和你手中的物品读取的是同一个名称，所以两者一致。只在其中一处写上这个名称，另一处就仍是原版的棕色。

**为潜影盒上色。** 每种原版颜色都已经是一张贴图，即 `minecraft:entity/shulker/shulker_<color>`，对应十六种染料名称（`light_blue`，浅灰色为 `silver`），因此十六种颜色就是十六个容器文件，每个文件都在 `shulkerModel` 中以及模型的 `texture` 中指定自己的贴图。原版没有的颜色，可以用一张像素映射来实现，它 `extends` `minecraft:textures/entity/shulker/shulker_white` 并附带 `tint`，与箱子的重新上色方式相同。贴图属于整个方块，而不属于它的某个 `variants`。潜影盒在存档、重新加载以及容器升级后都会保持其朝向的那一面；破坏后再放置，则会按原版的方式朝向新的方向。

**容器物品可以佩戴。** 给它 `bauble`，在安装了 Baubles 的情况下，它会进入对应的槽位，并且无需摘下就能用按键打开——默认是 `V`，可在控制设置的 Resource Data Pack Loader 下重新绑定。`B` 是 Baubles 为自己的标签页绑定的键，所以两者不共用按键。在已打开一个佩戴的容器时再次按下，会切换到你佩戴的下一个并循环，因此同时佩戴多个时都能打开。该按键只在存在 Baubles 时才出现，而物品的其他一切，包括右键和它的物品栏，无论有没有 Baubles 都能工作。Baubles 没有自己的背包槽位；`body` 和 `charm` 是背包通常使用的两个。

**携带物品的附加功能。** 带有 `container` 的物品还可以被清洗、放置为方块、改名，并显示在佩戴者身上。所有设置都是可选的，没有它们的物品行为与之前相同。这四项都只适用于物品；用在方块上时会被忽略，并输出一行错误信息。

```json
{
  "bauble": "body",
  "container": {
    "rows": 3,
    "columns": 9,
    "washesTo": "mypack:backpack",
    "placesAs": "mypack:backpack_block",
    "rename": true,
    "wornModel": true
  },
  "variants": { "backpack_red": { "meta": 1, "maxSize": 1 } }
}
```

| 设置        | 类型   | 默认值  | 作用                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| ----------- | ------ | ------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `washesTo`  | 文本   | 空      | 用装有水的炼药锅右键点击，并使用该物品时，它会变成此处指定的物品，写作 `modid:item` 或 `modid:item:meta`，并保留其中的内容、名称以及保存在其上的其他所有数据。炼药锅中的水减少一级，与皮革护甲相同，创造模式下也是如此。两个物品都需要相同的 `rows`、`columns` 和 `ender`，否则会输出错误信息，且不会进行清洗。潜行时跳过此操作。留空：炼药锅不做任何事                                                                                                                                                                                                                                                               |
| `placesAs`  | 文本   | 空      | 潜行并用该物品右键点击方块，即可将其放置为此处指定的容器方块 `modid:block`，并保留其中的所有内容和名称，同时消耗该物品。堆叠自身的 meta 决定使用编号相同的方块变种。方块需要 `keepContents`（若为 `ender`，则物品也需要 `ender`），并且需要相同的 `rows` 和 `columns`，否则会输出错误信息，物品也无法放置。破坏该方块时，会以内容掉落本物品，代替方块自身的物品。物品的损耗（`uses`）会保留在放置的方块上，并随掉落的物品一同返回：每次打开方块消耗一次使用次数（创造模式不消耗），达到上限时按 `wornOut` 处理，其中 `break` 会移除方块且不掉落物品，只掉落其中存放的内容。不潜行时，物品照常打开。留空：物品无法放置 |
| `rename`    | 布尔值 | `false` | `true`：物品的界面标题栏会出现一个小的 `Aa` 按钮。点击后打开文本界面；点击完成会为物品命名（最多 35 个字符，与铁砧相同），并以新名称在标题中重新打开界面；名称为空时则清除名称。对手持、佩戴在 Baubles 槽位中或位于 `ender` 中的物品均有效。需要客户端安装本模组，未安装的客户端看不到该按钮。`false`：没有按钮                                                                                                                                                                                                                                                                                                       |
| `wornModel` | 布尔值 | `false` | `true`，并设置了 `bauble`：物品在 Baubles 槽位中佩戴时，会用其自身的物品模型绘制在佩戴者背上，对所有玩家可见，包括第三人称视角下的自己。只绘制佩戴的第一件此类物品，佩戴者隐身时则不绘制。需要客户端安装本模组，未安装的客户端在背上看不到任何东西，其他方面不变。`false`：不绘制                                                                                                                                                                                                                                                                                                                                     |

**战利品表在首次使用时填充**，而不是在方块被放置时，这正是它在结构中有用的原因：第一个打开的人得到那次掷取，而先接触它的漏斗或比较器同样会触发投放。同一张战利品表也可以被印记形状或村庄地块上的 `lootTable` 使用，因此资源包可以通过世界生成放置这些容器并以同样的方式补给它们。

**任何物品都可以佩戴。** `bauble` 不只是容器的键，也是物品的键，所以戒指、护身符或挂坠不需要容器。物品放入对应的 Baubles 槽位后，`wornEffects` 和 `wornAttributes` 会作用于佩戴者。护甲物品完全不需要 `bauble`：它在自己的护甲槽位中佩戴时，同样这两个键即会生效，无需安装 Baubles 也可以。

```json
{
  "bauble": "ring",
  "wornEffects": [
    { "potion": "minecraft:speed", "amplifier": 1, "ambient": true }
  ],
  "wornAttributes": [
    { "attribute": "maxHealth", "amount": 10.0, "operation": 0 }
  ],
  "variants": { "ring": { "meta": 0, "maxSize": 1 } }
}
```

`wornEffects` 中的每一项接受 `potion`、`amplifier`、`ambient` 和 `showParticles`，其中 `showParticles` 在这里为 `false`。它没有 `duration`：效果在物品佩戴期间持续维持，摘下后 1 到 2 秒内消失。`wornAttributes` 中的每一项接受 `attribute`、`amount` 和 `operation`，其中 `0` 为相加，`1` 为乘以基础值，`2` 为乘以总值，修改会随物品摘下而移除。没有 `uuid`：修改按物品命名，所以同时佩戴两件相同的物品时共用同一个修改，不会叠加。效果每秒读取一次，Baubles 槽位中的属性也是如此；`armor` 物品上的属性会在穿上时立即生效，摘下时立即移除，并像其他护甲属性一样显示在工具提示中。两者都不会随玩家保存。手持的护甲物品，或用命令放入错误槽位的护甲物品，不会产生任何效果。生物穿戴该护甲时会获得属性，但不会获得效果。摘下生命值加成后，佩戴者的生命值会降到新的上限。现代版整合包可以添加的 Curios 槽位类型在这里没有对应项，因为 Baubles 的槽位是固定的，所以这个版本不会读取 `curioslots` 文件夹。

### 升级容器

*items*

`<namespace>/items/*.json`

```json
{
  "type": "container_upgrade",
  "creativeTab": "tools",
  "upgrade": {
    "paths": [
      { "fromBlock": "mypack:wood_chest", "toBlock": "mypack:iron_chest" },
      { "fromBlock": "mypack:copper_chest", "toBlock": "mypack:iron_chest" },
      { "fromBlock": "othermod:crate", "toBlock": "mypack:iron_chest:2", "contents": "slots", "linked": "half", "fewerSlots": "fit", "state": "named" },
      { "fromBlock": "mypack:big_barrel", "toBlock": "mypack:steel_barrel", "contents": "nbt", "advancement": "mypack:story/smith", "gate": "mypack:forge_access" }
    ],
    "consume": true,
    "unopenedLoot": "refuse"
  },
  "variants": [ { "name": "iron_chest_kit" } ]
}
```

携带的容器物品可以沿着由物品名称组成的路径升级：

```json
{ "fromItem": "mypack:backpack:0", "toItem": "mypack:backpack:1" }
```

| 设置           | 类型     | 默认值   | 作用                                                                                                                                   |
| -------------- | -------- | -------- | -------------------------------------------------------------------------------------------------------------------------------------- |
| `paths`        | 对象列表 | 无       | 此物品可以进行的改变，每项由一个 `fromBlock` 和一个 `toBlock` 组成。使用第一个 `fromBlock` 匹配的条目                                  |
| `fromBlock`    | 文本     | 无       | 物品作用的容器方块                                                                                                                     |
| `toBlock`      | 文本     | 无       | 变成的容器方块。槽位数不能少于原容器                                                                                                   |
| `fromItem`     | 文本     | 无       | 路径所作用的携带容器物品，写作物品名称，可带可选的 meta，例如 `mypack:backpack:0`。与 `toItem` 配合使用，代替 `fromBlock` 和 `toBlock` |
| `toItem`       | 文本     | 无       | 它变成的容器物品，写法相同。槽位数不能少于原容器                                                                                       |
| `consume`      | 布尔值   | `true`   | `true`：每次升级消耗一个物品。`false`：不消耗任何物品。创造模式的玩家不会消耗                                                          |
| `unopenedLoot` | 文本     | `refuse` | 如何处理战利品尚未投放的容器。`refuse` 会让玩家先打开它；`carry` 会把等待中的战利品表一并移过去，于是在较大的容器第一次被打开时投放    |

`paths` 中的每一项还可以设置下列内容，它们决定内容如何移动。

| 路径设置      | 类型     | 默认值      | 作用                                                                                                                                                                                                                                                                         |
| ------------- | -------- | ----------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `advancement` | 文本     | 空          | 玩家使用此路径必须已获得的进度。未获得时，动作栏会给出提示，并保留物品                                                                                                                                                                                                       |
| `gate`        | 闸门名称 | 空          | 玩家使用此路径时必须打开的[闸门](06-the-world-2.md#闸门)。闸门关闭时会拒绝玩家使用此路径，并保留物品                                                                                                                                                                         |
| `contents`    | 文本     | `container` | 路径移动什么。`container` 是此加载器两个容器之间的改变；`slots` 通过物品栏移动物品，因此适用于任何模组的任何存储方块；`nbt` 原样保留方块实体保存的数据，适用于保存方式相同的两个方块。`toBlock` 的槽位规则对 `container` 生效，对 `slots` 也生效，除非 `fewerSlots` 为 `fit` |
| `linked`      | 文本     | `refuse`    | 在 `slots` 路径上，如何处理双箱或与另一个方块共用存储的方块。`refuse` 会拒绝；`half` 只升级被点击的那个方块。`nbt` 路径总是拒绝                                                                                                                                              |
| `fewerSlots`  | 文本     | `refuse`    | 在 `slots` 路径上，是否允许槽位比旧方块所显示的更少的目标。`refuse` 会拒绝；`fit` 把物品放进现有的槽位，如果放不下仍会拒绝                                                                                                                                                   |
| `strict`      | 布尔值   | `true`      | `true`：在 `slots` 路径上，拒绝无法精确移动的内容：流体（包括方块仅保存在数据中的燃料），以及槽位显示的物品与其保存的物品不一致的方块。`false`：移动槽位所显示的内容                                                                                                         |
| `state`       | 文本     | `carry`     | 在 `slots` 或 `nbt` 路径上，新方块的状态。`carry` 在新方块拥有对应属性时保留旧方块的朝向、轴、旋转和含水状态；`named` 使用 `toBlock` 中写明的状态，名称后的数字即元数据，如 `mypack:iron_chest:2`。带数字的 `toBlock` 总是按所写的使用                                       |

**保留的内容。** 每个物品都留在原来的槽位编号中，朝向、自定义名称和锁也一同保留。列数更多的目标会以不同的排列显示同样的物品，因为槽位按从左到右、从上到下计数。对已有内容的容器，目标上设置的战利品表会被忽略。

**如何手持。** 将物品拿在主手，右键点击容器。副手中的物品只有在潜行且主手为空时才有效。

**升级携带的容器。** `fromItem` 和 `toItem` 为携带的容器物品而非放置的方块设置路径，写作物品名称加可选的 meta，例如 `mypack:backpack:1`。将升级物品拿在主手，容器物品拿在副手，或将其佩戴在 Baubles 槽位中，然后右键点击。请朝向非容器方块的方向，否则点击会被该容器方块拦截。升级冷却期间，副手中的容器会改为打开。物品会原地变化，并保留其内容、名称和附魔。若目标的格子数较少，或容器处于打开状态，则会拒绝升级。一条路径只能设置 `fromBlock` 和 `toBlock`，或设置 `fromItem` 和 `toItem`，二者择一。

合成台无需编写代码即可完成相同的升级：由旧容器与套件组成的有序合成配方会产出新容器，并且该配方中的 `transfer` 会把旧堆叠的数据（包括其内容）保留到产物上：

```json
{
  "recipes": { "names": ["mypack:backpack_upgrade"] },
  "transfer": { "from": "mypack:backpack:0", "source": "mypack:kit", "take": ["name"] }
}
```

**何时拒绝。** 物品会保留，并由动作栏说明原因：容器不对、目标更小、有别人正打开着它、战利品尚未投放，或是玩家无权改动的位置。原版箱子和其他模组的存储照常打开。

**其他存储。** `slots` 路径通过物品栏取出物品，再放入新方块，所以旧方块可以是原版箱子、木桶或其他模组的存储，新方块也一样。`nbt` 路径把保存的数据原样带过去。这只在保存方式相同的两个方块之间才安全，因此升级会先试一下新方块，如果它留不住所给的内容就会拒绝。在某条路径上不起作用的键会写进日志：`container` 路径上的 `linked`、`fewerSlots`、`strict` 和 `state`，`nbt` 路径上的 `linked` 和 `fewerSlots`。

**玩家会看到什么。** 拒绝会显示在动作栏，物品会保留：“有人正在使用该容器”“两个方块共用此存储空间”（用于没有 `linked: half` 的双箱）和“里面有无法移动的物品”。最后一条用于严格路径遇到流体、方块里的内容无法全部取出或放回，以及目标装不下原有内容的情况。战利品尚未投放的容器在任何路径上都会被拒绝，除非 `unopenedLoot` 为 `carry`。带走等待中的战利品表，要求目标同样保存战利品表，并且在 `slots` 路径上，该方块里还不能有物品。

**日志会说什么。** 加载物品时，日志会指出永远无法生效的路径：不是容器的 `fromBlock` 或 `toBlock`（在 `container` 路径上）、变成自身的方块、槽位更少的 `toBlock`（在此加载器自己的容器之间）、不保存任何内容的方块、由两个方块组成因而永远无法生效的方块，以及未知的方块（该条目会被跳过）。没有 `fromBlock` 或没有 `toBlock` 的路径会被跳过。

## 钟

*方块*

`<namespace>/blocks/*.json`

```json
{
  "type": "bell",
  "material": "iron",
  "soundType": "metal",
  "renderLayer": "cutout",
  "creativeTab": "decorations",
  "bell": {
    "swing": true,
    "sound": "minecraft:block.note.bell",
    "resonateSound": "minecraft:block.note.chime"
  },
  "variants": { "village_bell": { "meta": 0, "hardness": 5.0, "resistance": 30 } }
}
```

以及它的方块状态，`assets/mypack/blockstates/village_bell.json`：

```json
{
  "forge_marker": 1,
  "defaults": { "model": "mypack:bell_floor" },
  "variants": {
    "inventory": [{ "model": "mypack:bell_item" }],
    "body": [{ "model": "mypack:bell_body" }],
    "facing": { "north": { "y": 0 }, "east": { "y": 90 }, "south": { "y": 180 }, "west": { "y": 270 } },
    "attachment": {
      "floor": { "model": "mypack:bell_floor" },
      "ceiling": { "model": "mypack:bell_ceiling" },
      "single_wall": { "model": "mypack:bell_wall" },
      "double_wall": { "model": "mypack:bell_between_walls" }
    }
  }
}
```

| 设置            | 类型     | 默认值                       | 作用                                                                                                                |
| --------------- | -------- | ---------------------------- | ------------------------------------------------------------------------------------------------------------------- |
| `swing`         | 布尔值   | `true`                       | `true`：用单独的模型文件绘制摆动的部分，并在钟响时让它摆动。`false`：完全用方块状态中的模型绘制整只钟，没有任何动画 |
| `sound`         | 音效名称 | `minecraft:block.note.bell`  | 钟响时播放。留空则无声                                                                                              |
| `resonateSound` | 音效名称 | `minecraft:block.note.chime` | 因附近有袭击者而使钟产生共鸣时播放。留空则共鸣无声                                                                  |

**它的悬挂方式与游戏自 1.14 起的钟相同。** 放在方块顶部时立在地面上，朝向你面对的方向；放在方块下方时从天花板悬挂；靠在墙上时挂在那面墙上，若对侧也是实心方块则挂在两面墙之间。支撑它的东西消失时它会掉落，而两墙之间的钟在其中一面墙消失时会变成单墙钟。这四种情况下它的碰撞箱都与原版一致，因此不读取 `bounds`。

**什么会敲响它。** 使用钟身的侧面、横梁以下的部分：地面钟是横梁所跨越的两个面，墙上的钟是紧邻墙的两个面，天花板钟则是任意一侧。顶部、底部以及钟身以上的任何位置都没有作用。红石信号在接通时敲响一次，箭、雪球或任何其他弹射物击中手能够触及的一侧时也会敲响它。钟身会向远离被击中一侧的方向摆动两秒半；红石则让它沿钟所面朝的方向摆动。

**敲响之后会发生什么。** 32 格以内的村民听到后会进入室内十五秒，前往其村庄所知的最近的门。当 32 格内有袭击者时，钟在敲响后四分之一秒产生共鸣，两秒后，48 格内的每个袭击者都会发光三秒，并在钟旁其所在的一侧出现彩色粒子。袭击者指的是[袭击](08-game-modes.md#袭击)派出的任何生物，以及游戏自带的灾厄村民和女巫。这种类型的钟对每一场袭击来说都是村庄之钟：每一波到来时它都会响，无需在该袭击的 `bell` 中指名。

**模型。** 钟没有 `blocks` 属性，因此它的方块状态以 `facing` 和 `attachment` 为键。`swing` 为 `true` 时，这些模型只绘制框架，而摆动的部分是另一个名为 `body` 的条目，在其静止位置的方块空间中建模；它绕着向内半格、向上四分之三格的那个点倾斜，与原版相同。`inventory` 条目是物品，框架和钟身合在一起。`swing` 为 `false` 时没有 `body` 条目，四个框架模型也会把钟绘制出来。

**摆动由客户端绘制。** 钟响会作为方块事件传达给玩家，因此专用服务器会让所有装有本模组的玩家看到钟在摆动，而没有本模组的玩家只能听到钟声。音效、共鸣和发光都在服务器上发生。

## 传送通道

*方块*

`<namespace>/blocks/*.json`

```json
{
  "type": "portway",
  "material": "rock",
  "soundType": "stone",
  "creativeTab": "decorations",
  "portway": {
    "activateSound": "minecraft:block.beacon.activate",
    "travelSound": "minecraft:block.portal.travel",
    "names": ["北门", "旧磨坊", "蕨谷"],
    "allow": [],
    "deny": [-1],
    "crossDimension": true,
    "gate": "",
    "network": "",
    "global": false,
    "tall": false,
    "facing": false,
    "activateParticle": "minecraft:portal",
    "travelParticle": "minecraft:portal",
    "carry": { "mount": false, "leashed": false, "pets": false, "crossDimension": true },
    "cost": {
      "xp": { "amount": 0, "perBlocks": 500, "dimension": 3, "max": 3, "points": false },
      "item": { "id": "minecraft:emerald", "amount": 1, "perBlocks": 0, "dimension": 0, "max": 0 },
      "health": { "amount": 0, "perBlocks": 0, "dimension": 0, "max": 0 },
      "hunger": { "amount": 0, "perBlocks": 0, "dimension": 0, "max": 0 },
      "cooldown": 30
    },
    "menu": { "order": "nearest", "previous": "minecraft:arrow", "next": "minecraft:arrow", "page": "minecraft:paper", "sort": "minecraft:compass", "locked": "minecraft:barrier" }
  },
  "variants": { "portway": { "meta": 0, "hardness": 5.0, "resistance": 30 } }
}
```

| 设置               | 类型         | 默认值                            | 作用                                                                                                                                                                                                                                                                                                                                                                                                               |
| ------------------ | ------------ | --------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `activateSound`    | 音效名称     | `minecraft:block.beacon.activate` | 玩家把它加入列表时，在传送通道处播放。留空则不播放                                                                                                                                                                                                                                                                                                                                                                 |
| `travelSound`      | 音效名称     | `minecraft:block.portal.travel`   | 玩家传送时，在两端播放。留空则不播放                                                                                                                                                                                                                                                                                                                                                                               |
| `names`            | 文本列表     | 空                                | 已放置传送通道的名称。每个传送通道按自己的位置从列表中取一个名称，每次都相同，除非它以别的方式命名。列表只有一项时，所有传送通道同名                                                                                                                                                                                                                                                                               |
| `allow`            | 维度 ID 列表 | 空                                | 此传送通道仅在这些维度中生效，并只列出这些维度的传送通道。留空表示允许所有维度                                                                                                                                                                                                                                                                                                                                     |
| `deny`             | 维度 ID 列表 | 空                                | 此传送通道在这些维度中不生效，也不列出这些维度的传送通道。优先于 `allow`                                                                                                                                                                                                                                                                                                                                           |
| `crossDimension`   | 真或假       | `true`                            | `true`：菜单列出每个维度的传送通道。`false`：菜单只列出同一维度的传送通道                                                                                                                                                                                                                                                                                                                                          |
| `gate`             | 闸门名称     | 空                                | 玩家激活此传送通道、打开它的菜单并前往它，需要先打开的[闸门](06-the-world-2.md#闸门)。闸门未打开时，站点显示为已锁定。给同一网络的所有传送通道指定同一个闸门，就能把整个网络一起锁上。留空表示不需要                                                                                                                                                                                                               |
| `network`          | 文本         | 空                                | 此传送通道所属的组。传送通道只列出并只能前往自己网络中的传送通道，其余的菜单不会列出。留空表示共用的默认网络                                                                                                                                                                                                                                                                                                       |
| `global`           | 真、假或文本 | `false`                           | 设为 `true` 时，每位玩家无需激活就能在菜单中看到此传送通道。设为 `"toggle"` 时，它保留自己的 `scope`，放置者或管理员可以在菜单中把它切换为全局，再切换回来，参见切换范围。否则玩家只能看到自己激活过的                                                                                                                                                                                                             |
| `scope`            | 文本         | `player`                          | 决定谁共享站点：`player` 每位玩家各有一份列表，`team` 让队伍全员共享任一成员激活的站点（队伍指数据包 `<namespace>/teams` 文件夹中的一方；玩家可通过列在该方的 `players` 中、使用 `/rdpl team join <名称>`（该方将 `joinable` 设为 false 时除外）、单独使用 `/rdpl team join` 加入 `balance` 中人数最少的一方，或经 `picks` 抽取加入，见 [队伍](08-game-modes.md#谁会加入)），`global` 同上。没有队伍时使用个人列表 |
| `tall`             | 真或假       | `false`                           | `true`：像门一样高两格。`false`：一格高。见[高度与朝向](#高度与朝向)                                                                                                                                                                                                                                                                                                                                               |
| `facing`           | 真或假       | `false`                           | `true`：朝向放置它的玩家，到达的旅行者出现在它朝向的那一侧。`false`：它不转向，旅行者到达时不考虑它的朝向。见[高度与朝向](#高度与朝向)                                                                                                                                                                                                                                                                             |
| `activateParticle` | 粒子名称     | 空                                | 玩家把它加入列表时，在传送通道处显示的粒子，例如 `minecraft:portal`。留空则不显示                                                                                                                                                                                                                                                                                                                                  |
| `travelParticle`   | 粒子名称     | 空                                | 在玩家出发处和到达处显示的粒子。留空则不显示                                                                                                                                                                                                                                                                                                                                                                       |
| `carry`            | 对象         | 无                                | 随玩家一同前往的东西。见[随行](#随行)                                                                                                                                                                                                                                                                                                                                                                              |
| `cost`             | 对象         | 免费                              | 一次传送的费用，见下方表格                                                                                                                                                                                                                                                                                                                                                                                         |
| `menu`             | 对象         | 见[菜单](#菜单)                   | 传送菜单的初始排序方式和按钮图标，见下方的菜单表格                                                                                                                                                                                                                                                                                                                                                                 |

### 费用

```json
{
  "cost": {
    "xp": { "amount": 1, "perBlocks": 250, "dimension": 3, "max": 5 },
    "item": { "id": "minecraft:emerald", "amount": 1, "from": "ender" },
    "cooldown": 30
  }
}
```

`cost` 对象为每种费用设一个条目，全部可省略。全部省略则传送免费。

| 部分       | 扣除内容                                       | 玩家不足时             |
| ---------- | ---------------------------------------------- | ---------------------- |
| `xp`       | 经验等级，设了 `points` 则为经验点数           | 拒绝传送               |
| `item`     | 由 `id` 指定的物品，取自主物品栏               | 拒绝传送               |
| `health`   | 半颗心，不会让玩家的生命低于 1                 | 扣除剩余部分，从不拒绝 |
| `hunger`   | 饥饿值点数                                     | 扣除剩余部分，从不拒绝 |
| `cooldown` | 两次传送之间的秒数，直接填数字，按玩家分别计算 | 时间未到之前拒绝传送   |

| 键          | 类型     | 默认值      | 作用                                                                                                    |
| ----------- | -------- | ----------- | ------------------------------------------------------------------------------------------------------- |
| `amount`    | 整数     | `0`         | 每次传送的固定费用                                                                                      |
| `perBlocks` | 整数     | `0`         | 距离每满（含不足）`perBlocks` 格就加 1。`0` 表示不加。跨维度传送的距离按 `0` 计算                       |
| `dimension` | 整数     | `0`         | 传送跨越维度时加上                                                                                      |
| `max`       | 整数     | `0`         | 该部分的最高费用。`0` 表示不设上限                                                                      |
| `points`    | 真或假   | `false`     | 仅用于 `xp`。`true`：按经验点数而不是等级计价。`false`：按等级计价                                      |
| `id`        | 物品名称 | 空          | 仅用于 `item`。用来支付的物品的注册名                                                                   |
| `from`      | 文本     | `inventory` | 仅适用于 `item`。`inventory` 从主物品栏取用。`ender` 还会从玩家的末影箱，以及其拥有的末影存储方块中取用 |

**冷却。** 冷却从玩家到达时开始。它以允许下一次传送的游戏时刻保存在玩家身上，因此重启后依然有效，每个站点的提示框会显示剩余秒数。`/rdplserver portway cooldown` 可以设置或清除它。

### 使用传送通道

**使用。** 右键点击传送通道，会把这个站点（维度和位置）加入该玩家自己的列表。列表保存在玩家身上。已经记录过的站点会有提示。随后打开传送菜单。尚未打开该传送通道 `gate` 的玩家，或身处传送通道所排除维度中的玩家，会收到提示，菜单不会打开。

**切换范围。** 对于 `"global": "toggle"` 的传送通道，菜单底部的范围按钮会让这一个传送通道在自己的 `scope`（`player` 或 `team`）与全局之间切换。只有放置它的玩家和管理员能看到这个按钮；没有玩家放置的传送通道（例如世界生成、结构模板或 `/setblock` 生成的）只对管理员生效。服务器会检查每一次点击。切换免费，没有冷却。列表保留已经学到的内容，既不复制也不清空，切回时会把该传送通道从全局列表中移除。`allow`、`deny` 和 `crossDimension` 限制、`network`、闸门和费用照旧适用于该站点。这个选择保存在传送通道的方块实体中，不随掉落的物品带走。在传送通道物品上，以及 `scope` 已经是 `global` 的传送通道上，`"toggle"` 会被忽略并给出警告。

### 站点名称

**名称。** 传送通道会显示它拥有的第一项：自己的名称、`names` 中的名称，或者它的维度和位置。它在放置前物品曾在铁砧上改名，或者结构模板或 `/setblock` 给它的方块实体写入了字符串 `Name` 时，才有自己的名称。取自 `names` 的名称从不保存，所以修改列表会让已放置的传送通道改名。没有改名界面。

**占位符与同名站点。** `names` 中的名称可以包含 `{biome}`，它会变成传送通道所在生物群系的名称，例如 `Dark Forest`。玩家菜单中两个站点同名时，每个名称后面会附上各自的位置，例如 `北门 (12, 64, -30)`，维度不同时还会附上维度。

### 菜单

**菜单。** 列出该玩家的站点：自己的、全局的和团队的站点合并为一个列表，按玩家用排序按钮选定的顺序排列：按距离（当前维度在前，由近到远，然后其他维度按 ID）、按名称从 A 到 Z（没有名称的站点排在最后，按位置）或按最新发现（在此版本之前发现的站点排在最后）。被 `allow`、`deny` 或 `crossDimension` 排除的站点不会出现，属于其他 `network` 的站点也不会出现。其 `gate` 或其维度被玩家尚未打开的[闸门](06-the-world-2.md#闸门)封住的站点，会显示为标有已锁定的屏障，选择它会给出拒绝提示。每个站点的提示框会列出这次传送对该玩家的费用和剩余的冷却秒数。

**分页与遗忘。** 每页显示 45 个站点。最下一行依次是上一页箭头、排序按钮、页码、下一页箭头，以及在 `"global": "toggle"` 的传送通道上的范围按钮，各自所在的列由 `slots` 决定。点击排序按钮会切换到下一种排序；它的提示框显示当前排序，以及点击后会选中的排序。玩家的选择保存在玩家身上，重新登录、死亡和切换维度后仍然保留；在他选择之前，由菜单的 `order` 决定。按住 Shift 点击玩家自己的站点，玩家就会忘掉它。全局站点和玩家当前所在的传送通道不受影响。站点数量没有上限，菜单会按需增加页数。

**搜索。** 菜单右上角的输入框会随玩家输入过滤列表，依据站点名称；没有名称的站点则依据维度和位置，不区分大小写。输入框为空时显示所有站点。新的搜索会回到第一页，并保留所选排序。右键点击输入框可清空。搜索内容不会被保存。

```json
{ "menu": { "order": "name", "previous": "minecraft:spectral_arrow", "next": "minecraft:spectral_arrow", "page": "minecraft:book", "sort": "minecraft:clock", "locked": "mypack:sealed_rune", "scope": "minecraft:ender_pearl", "slots": { "previous": 1, "sort": 3, "page": 4, "next": 7, "scope": 5 } } }
```

| 键       | 类型     | 默认值                | 说明                                                                                                                  |
| -------- | -------- | --------------------- | --------------------------------------------------------------------------------------------------------------------- |
| order    | 文本     | `nearest`             | 玩家选定之前看到的排序方式：`nearest`、`name` 或 `newest`                                                             |
| previous | 物品名称 | `minecraft:arrow`     | 上一页按钮的图标                                                                                                      |
| next     | 物品名称 | `minecraft:arrow`     | 下一页按钮的图标                                                                                                      |
| page     | 物品名称 | `minecraft:paper`     | 页码的图标                                                                                                            |
| sort     | 物品名称 | `minecraft:compass`   | 排序按钮的图标                                                                                                        |
| locked   | 物品名称 | `minecraft:barrier`   | 玩家尚未解锁的站点的图标                                                                                              |
| scope    | 物品名称 | `minecraft:ender_eye` | 范围按钮的图标，只显示在 `"global": "toggle"` 的传送通道上                                                            |
| slots    | 对象     | 见下文                | 底部一行中每个按钮所在的列，取值 0 到 8，键为 `previous`、`sort`、`page`、`next` 和 `scope`。默认值为 0、2、4、8 和 6 |

任何物品都可以，包括包内自带的物品。不是物品的 ID 只会记录一次日志，并显示默认值。菜单会从打开它的传送通道或移动物品获取这些值。

**列位。** 每个按钮在每一页都保持自己的列，暂时无法使用的按钮（例如第一页上的上一页箭头）会让它的列留空。不是 0 到 8 之间整数的列会被记录日志，并使用该按钮的默认值。按钮按 previous、sort、page、next、scope 的顺序占用列。当某个按钮的列已被占用时，若它的默认列空着，就移到默认列；否则移到从左数第一个空着的列，并记录日志。范围按钮只在 `"global": "toggle"` 的传送通道上计入。

**传送。** 选择一个站点后，玩家会被传送到目标传送通道旁一处两格高的空位：如果设了 `facing`，先试它朝向的那一侧，再试其他侧面，然后是顶部（`tall` 时在两格以上），最后取最近的空位。骑乘者会下坐骑，玩家到达时没有累积的坠落距离和动量。出发和到达两处都会播放传送音效并显示 `travelParticle`。费用在传送前检查，玩家到达后才会扣除。创造模式和旁观模式的玩家不付费，也无需等待。如果目标方块已不存在、不再是传送通道，或其所在维度已不存在，该站点会从列表中移除，并告知玩家。

**在结构中。** 传送通道的方块实体保存名称；对于 `"toggle"` 的传送通道，还保存切换后的范围（`Global`）和放置者（`Placer`）。因此保存在结构 `.nbt` 模板中（结构地图、村庄部件、已放置的结构）的传送通道与玩家放置的传送通道运作方式相同。从模板放置的传送通道会保留保存的范围，但不保留放置者，因此只有管理员能切换它。全局传送通道会在加载或被激活时加入共享列表，被破坏时移出。

### 随行

```json
{ "carry": { "mount": true, "leashed": true, "pets": true, "crossDimension": false } }
```

| 键               | 类型   | 默认值  | 作用                                                                                     |
| ---------------- | ------ | ------- | ---------------------------------------------------------------------------------------- |
| `mount`          | 真或假 | `false` | `true`：玩家操控的坐骑一同前往，玩家会重新骑上它。`false`：坐骑留下，玩家独自到达        |
| `leashed`        | 真或假 | `false` | `true`：10 格内被拴在玩家身上的生物一同前往，并重新被拴住。`false`：被拴住的生物留在原地 |
| `pets`           | 真或假 | `false` | `true`：玩家驯服的、没有坐下也没有被拴住的宠物一同前往。`false`：宠物留在原地            |
| `crossDimension` | 真或假 | `true`  | `true`：上述选项携带的内容也会进入其他维度。`false`：跨维度不带任何东西                  |

每次传送都会让玩家下坐骑，骑在玩家身上的其他东西则会留下。

### 高度与朝向

```json
{
  "type": "portway",
  "portway": { "tall": true, "facing": true },
  "variants": { "portway": { "meta": 0 } }
}
```

`tall` 会让传送通道像门一样高两格。放置时上方需要有空间，上下两半会一起放下，破坏任意一半都会同时移除两半，并只掉落一个传送通道。站点是下半部分，使用上半部分与使用下半部分相同。`facing` 会让它朝向放置它的玩家，随结构模板旋转和镜像，到达的旅行者出现在它朝向的那一侧，并面朝同一个方向。

方块把朝向和上下半部分存在元数据里，所以只要设置了其中任何一个，它就只用一个变体，`variants` 中的其他变体会被忽略。它的方块状态照常由 `blocks` 指定，有朝向时再加上 `facing`（`north`、`east`、`south`、`west`），是高方块时再加上 `half`（`lower`、`upper`）。结构模板会像保存门一样保存高传送通道的两半。如果资源包为高传送通道自带方块状态，就还要在其中为物品加上变体 `inventory`，因为物品使用的正是这个变体，而 RDPL 不会从资源包的方块状态推导物品模型。

### 传送物品

*items*

`<namespace>/items/*.json`

```json
{
  "type": "portway",
  "creativeTab": "tools",
  "portway": {
    "network": "",
    "allow": [],
    "deny": [],
    "crossDimension": true,
    "cost": { "cooldown": 60 },
    "carry": { "pets": true },
    "travelSound": "minecraft:block.portal.travel",
    "travelParticle": "minecraft:portal",
    "consume": true,
    "bind": true
  }
}
```

| 键        | 类型   | 默认值  | 作用                                                                    |
| --------- | ------ | ------- | ----------------------------------------------------------------------- |
| `consume` | 真或假 | `false` | `true`：玩家到达后消耗一个该物品。创造模式不会消耗。`false`：该物品保留 |
| `bind`    | 真或假 | `false` | `true`：物品绑定到某一个传送通道，而不是打开菜单。`false`：物品打开菜单 |

`portway` 对象也接受传送通道方块中适用于一次传送的键：`network`、`crossDimension`、`allow`、`deny`、`gate`、`cost`、`menu`、`carry`、`travelSound` 和 `travelParticle`。没有 `bind` 时，使用该物品会打开列出其网络所有站点的菜单。由于玩家不在任何传送通道旁，不会有“此处”的标记，距离从玩家算起。物品离开那只手时菜单会关闭。有 `bind` 时，潜行使用该物品点击其网络中玩家已知的传送通道，或点击玩家已打开其 `gate` 的全局传送通道，就会绑定，提示框会显示它的名称。之后在空中使用该物品，会经过菜单所做的全部检查，然后前往已绑定的传送通道。未绑定的物品会提示这一点。如果已绑定的传送通道不存在了，绑定会被清除，该站点也会被遗忘。

## 模型、方块状态与纹理

*方块与物品*

定义一个方块或物品就会注册它。它*看起来*如何，仍然是一组普通的资源文件，位于 Minecraft 已在使用的相同文件夹中、采用相同的格式，只是放在你自己的命名空间下。

```
assets/mypack/blockstates/ruby_ore.json
assets/mypack/models/block/ruby_ore.json
assets/mypack/models/item/ruby/ruby.json
assets/mypack/textures/blocks/ruby_ore.png
assets/mypack/lang/en_us.lang
```

### 为变种命名

*模型、方块状态与纹理*

每个拥有多个变种的方块都会获得一个名为 `blocks` 的属性，其取值就是定义中的变种名称。因此注册 `ruby_ore` 和 `deep_ruby_ore` 的方块文件需要一个包含这两个变种的方块状态：

```json
{
  "variants": {
    "blocks=ruby_ore": { "model": "mypack:ruby_ore" },
    "blocks=deep_ruby_ore": { "model": "mypack:deep_ruby_ore" }
  }
}
```

只有一个变种的方块同样保留 `blocks` 属性，所以它的键仍然是 `blocks=<name>`，但这只限于确实带有该属性的类型。有十二种类型把全部元数据都用在了形状上，只有一个变种，也不带 `blocks` 属性，因此它们只以自己的属性为键。[按类型划分的方块状态](#按类型划分的方块状态)说明了哪些是哪些。

方块若有自己的属性，则按状态列出的顺序用逗号连接，例如 `blocks=ruby_log,axis=y`、`blocks=ruby_slab,half=bottom`、`blocks=ruby_wall,up=true,north=true`。楼梯方块没有 `blocks` 属性，所以它只以 `facing=east,half=bottom,shape=straight` 为键。有两个属性是特意省略的：墙自己的变种属性，以及树叶方块的 `check_decay` 和 `decayable`，所以树叶只需要 `blocks=ruby_leaves`。旗帜完全没有变种属性，站立时以 `rotation=0` 到 `15` 为键，挂在墙上时以 `facing=north` 为键，详见[旗帜](#旗帜)。

### 按类型划分的方块状态

*模型、方块状态与纹理*

方块状态文件必须包含什么，由两件事决定：该类型是否带有 `blocks` 属性，以及它自己有哪些属性。

| 类型                      | 注册内容                                         | 方块状态属性                                                                                                      | 变种数 |
| ------------------------- | ------------------------------------------------ | ----------------------------------------------------------------------------------------------------------------- | ------ |
| `basic`、`ore`、`falling` | 一个方块                                         | `blocks`                                                                                                          | 16     |
| `container`               | 一个方块                                         | `blocks`                                                                                                          | 16     |
| `flower`                  | 一个方块                                         | `blocks`                                                                                                          | 16     |
| `portal`                  | 一个方块                                         | `blocks`                                                                                                          | 16     |
| `portway`                 | 一个方块                                         | `blocks`，若方块设置了 `facing` 则加上 `facing`，若设置了 `tall` 则加上 `half`（`lower`、`upper`）                | 1      |
| `fence`、`pane`           | 一个方块                                         | `blocks`、`north`、`east`、`south`、`west`                                                                        | 16     |
| `wall`                    | 一个方块                                         | `blocks`、`up`、`north`、`east`、`south`、`west`                                                                  | 16     |
| `slab`                    | 两个，`<name>` 和 `<name>_double`                | 半砖是 `blocks` 和 `half`；双层砖只有 `blocks`                                                                    | 8      |
| `log`, `pillar`           | 一个方块                                         | `blocks`、`axis`，取值为 `x`、`y`、`z` 或 `none`                                                                  | 4      |
| `carpet`                  | 一个方块                                         | `blocks`；模型为原版的 `block/carpet`，纹理以 `wool` 传入                                                         | 16     |
| `leaves`                  | 一个方块                                         | `blocks`                                                                                                          | 4      |
| `stairs`                  | 一个方块                                         | `facing`、`half`、`shape`                                                                                         | 1      |
| `door`                    | 一个方块                                         | `facing`、`half`、`hinge`、`open`                                                                                 | 1      |
| `trapdoor`                | 一个方块                                         | `facing`、`half`、`open`                                                                                          | 1      |
| `fence_gate`              | 一个方块                                         | `facing`、`in_wall`、`open`                                                                                       | 1      |
| `banner`                  | 两个，`<name>` 和 `<name>_wall`                  | 站立的是 `rotation`，`0` 到 `15`；墙上的是 `facing`                                                               | 1      |
| `ladder`、`torch`         | 一个方块                                         | `facing`，火把在四面墙之外再加上 `up`                                                                             | 1      |
| `bell`                    | 一个方块                                         | `facing` 和 `attachment`（取值为 `floor`、`ceiling`、`single_wall` 或 `double_wall`），外加摆动部分的 `body` 条目 | 1      |
| `crop`                    | 一个方块                                         | `age`，始终是 `0` 到 `7`，无论 `maxAge` 是多少                                                                    | 1      |
| 带 `tall` 的 `crop`       | `<name>` 和 `<name>_part1` 到 `_part<parts - 1>` | 每个方块都是 `age`，始终是 `0` 到 `7`                                                                             | 1      |
| 带 `tall` 的 `flower`     | `<name>` 和 `<name>_part1` 到 `_part<parts - 1>` | 每个方块都是 `blocks`                                                                                             | 16     |
| `cane`                    | 一个方块                                         | `age`，`0` 到 `15`                                                                                                | 1      |
| `sapling`                 | 一个方块                                         | `stage`，`0` 到比 `stages` 小一                                                                                   | 1      |
| `vine`                    | 一个方块                                         | `up`、`north`、`east`、`south`、`west`，并且只能使用多部件                                                        | 1      |

有四个属性会替你去掉，所以书写键时不要带它们：门和栅栏门上的 `powered`、墙上的 `variant`，以及树叶上的 `check_decay` 和 `decayable`。

无论 `maxAge` 是多少，作物都保留原版的八个 `age` 值，因为 `maxAge` 只决定它能长到多大，所以它的方块状态总是写 `age=0` 到 `age=7`。高大作物的部件方块遵循同一规则：每个 `<name>_part1`、`<name>_part2` 等都有自己的方块状态，写 `age=0` 到 `age=7`，模型命名为 `<name>_part<n>_stage<age>`。见[高大植物](#高大植物)。

有两种类型会注册第二个方块。半砖的 `<name>_double` 需要自己的方块状态，以 `blocks` 为键、不带 `half`，并且它永远不会有自己的物品。旗帜的 `<name>_wall` 见[旗帜](#旗帜)。

**藤蔓是唯一不能使用 Forge 格式的类型**，因为 `forge_marker` 不支持多部件，所以它的方块状态是普通的原版 `multipart` 列表，纹理直接写进模型里。

**Forge 格式更短，示例资源包用的就是它。** 原版方块状态把每一种组合都写成独立的键，楼梯就有四十个。有了 `"forge_marker": 1`，文件只需把每个属性列出一次，由游戏自行组合，于是同样的四十个状态只需十一个条目：

```json
{
  "forge_marker": 1,
  "defaults": {
    "model": "stairs",
    "textures": {
      "bottom": "mypack:blocks/ruby_brick",
      "top": "mypack:blocks/ruby_brick",
      "side": "mypack:blocks/ruby_brick"
    },
    "uvlock": true
  },
  "variants": {
    "inventory": [{}],
    "facing": { "east": { "y": 0 }, "south": { "y": 90 }, "west": { "y": 180 }, "north": { "y": 270 } },
    "half": { "bottom": {}, "top": { "x": 180 } },
    "shape": {
      "straight": {},
      "inner_left": { "model": "inner_stairs" },
      "inner_right": { "model": "inner_stairs" },
      "outer_left": { "model": "outer_stairs" },
      "outer_right": { "model": "outer_stairs" }
    }
  }
}
```

`defaults` 会合并进每个条目，像 `stairs` 这样的裸模型名表示 `minecraft:block/stairs`，而 `inventory` 是你手中物品所用的模型。三个楼梯父模型 `stairs`、`inner_stairs` 和 `outer_stairs` 接受 `bottom`、`top` 和 `side` 纹理。

**连接型的类型为每个方向添加一个子模型。** 栅栏、玻璃板或墙的每个方向都有一个布尔值，`true` 会把另一个模型粘到立柱上，而不是替换它：

```json
{
  "forge_marker": 1,
  "defaults": {
    "model": "fence_post",
    "textures": { "texture": "mypack:blocks/ruby_planks" },
    "uvlock": true
  },
  "variants": {
    "blocks": {
      "oak": { "textures": { "texture": "mypack:blocks/ruby_planks" } },
      "birch": { "textures": { "texture": "mypack:blocks/pale_planks" } }
    },
    "north": { "true": { "submodel": { "north": { "model": "fence_side", "uvlock": true } } }, "false": {} },
    "east": { "true": { "submodel": { "east": { "model": "fence_side", "y": 90, "uvlock": true } } }, "false": {} },
    "south": { "true": { "submodel": { "south": { "model": "fence_side", "y": 180, "uvlock": true } } }, "false": {} },
    "west": { "true": { "submodel": { "west": { "model": "fence_side", "y": 270, "uvlock": true } } }, "false": {} }
  }
}
```

父模型有：带 `texture` 的 `fence_post` 和 `fence_side`；带 `wall` 的 `wall_post` 和 `wall_side`，无立柱的情形再加 `block`；以及带 `pane` 和 `edge` 的 `pane_post`、`pane_side`、`pane_side_alt`、`pane_noside` 和 `pane_noside_alt`。它们每一个都需要 `"uvlock": true`。

其余类型只用一个父模型。`cube_all` 接受一个 `all`，是 `basic`、`ore`、`falling` 或 `leaves` 方块所需要的。`cube_column` 接受 `end` 和 `side`，用于 `log`，并按 `axis` 旋转。`cross` 接受一个 `cross`，是 `flower`、`cane` 或 `sapling` 所需要的；`crop` 则使用它自己的各阶段模型。半砖需要两个自己的模型，下半和上半，因为它是作为形状而不是立方体绘制的。

**示例资源包是实际可用的参考。** [RDPLExamplePack.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExamplePack.zip) 为上表中的每种类型都附带了定义、方块状态和模型，原版格式和 Forge 格式各一份，所以遇到不明显的形状，直接复制比自己琢磨更快。

### 物品模型

*模型、方块状态与纹理*

默认情况下，物品使用方块状态为该变种给出的模型，因此无需再做任何事。在方块上设置 `"itemModel": "item"` 会让它转而查找自己的文件，位于 `models/item/<block>/<variant>.json`。

物品则总是采用后一种方式，因为每个资源包物品都有子类型：

```
assets/mypack/models/item/ruby/ruby.json
assets/mypack/models/item/ruby/polished_ruby.json
```

路径是物品的注册名，后面跟着变种名称。

流体完全不需要模型，会根据 `still` 和 `flow` 纹理自动生成一个。

### 门、活板门与栅栏门

*模型、方块状态与纹理*

这三者都把全部元数据用在它们所取的形状上，因此各自都是单一变种，在你编写文件之前有几点值得了解。

**它们不带 `blocks` 属性**，所以它们的方块状态只以形状为键：门是 `facing=east,half=lower,hinge=left,open=false`，活板门是 `facing=north,half=bottom,open=false`，栅栏门是 `facing=south,in_wall=false,open=false`。这样一共是 32 个键，16 个加 16 个。

**门和栅栏门省略了 `powered`。** 两者实际上都有这个属性，否则它们的方块状态会因为一个看不出任何变化的轴而翻倍。它会替你去掉，就像游戏对自己的门和栅栏门所做的那样，所以书写键时不要带它。活板门从来没有这个属性。

**让模型指向接受纹理的父模型**，而不是已完成的原版模型：

| 类型         | 父模型                                                                                               |
| ------------ | ---------------------------------------------------------------------------------------------------- |
| `door`       | `block/door_bottom`、`block/door_bottom_rh`、`block/door_top`、`block/door_top_rh`                   |
| `trapdoor`   | `block/trapdoor_bottom`、`block/trapdoor_top`、`block/trapdoor_open`                                 |
| `fence_gate` | `block/fence_gate_closed`、`block/fence_gate_open`、`block/wall_gate_closed`、`block/wall_gate_open` |

门接受两张纹理，`bottom` 和 `top`；另外两种接受一张，`texture`。两个门上半部分的模型都会用 `bottom` 来贴上边缘，所以要在全部四个文件里都声明这两张，尽管上半部分的看起来只需要一张。栅栏门的变种需要 `"uvlock": true`，与游戏自己的一样。

**它们的纹理会用到每一个像素，这一点最容易让人栽跟头。** 门的宽面映射为 `[0, 0, 16, 16]`，即整张图片，而它的窄边以及顶面和底面取自同一个正方形：侧面取第 0 到 3 列，顶面和底面取第 13 到 16 列。活板门也一样，平面取整张图片，四条边缘取自第 13 到 16 行。

所以不要留下空白边距。若你以为形状比文件窄而清空某一边的几列，就会在面的正中间切出一条缝，并且完全丢失顶面和底面。应当把门框或门梃画进这些边缘像素里，它们看起来就像方块自身边缘上的饰边。

**它们的物品因类型而异。** 门的物品是平面精灵图，即 `item/generated` 覆在它自己的 `textures/items/<name>.png` 之上，因为手中的门是作为图片而不是形状绘制的。活板门和栅栏门的物品则以方块模型为父模型，分别是下半部分和关闭的门，这也是游戏对自己的同类物品的做法。

三者都接受你给出的任何 `material`。栅栏门建立在一个会把自身固定为木质的方块之上，所以本模组在注册时把材料设回你指定的，这样石质栅栏门就像它所声称的石头那样用镐挖掘。

### 旗帜

*模型、方块状态与纹理*

旗帜是唯一一种方块形状与模型部件形状各行其道的类型，因此值得完整地讲清楚。

**它会注册两个方块。** 一个定义会给你以自己名称命名的站立旗帜，以及另一个名为 `<name>_wall` 的方块，用于悬挂的旗帜。两者都需要方块状态；只有站立的那个有物品，由该物品决定放置哪一个：点击方块顶部时放置站立的，点击侧面时放置墙上的。你永远不会直接放置墙上的方块，它也不需要自己的物品。

**站立的那个需要 Forge 方块状态。** 它的属性是 `rotation`，取值 `0` 到 `15`，因为旗帜是以十六分之一而不是四分之一圈来转动的。原版方块状态无法表达这一点：它的 `y` 要经过 `ModelRotation`，而后者只接受 0、90、180 和 270，遇到其他值就会抛出异常。Forge 的格式接受任意角度，所以这十六个条目写成变换：

```json
{
  "forge_marker": 1,
  "defaults": { "model": "mypack:my_banner" },
  "variants": {
    "rotation": {
      "0": { "transform": { "rotation": { "y": 0 } } },
      "1": { "transform": { "rotation": { "y": -22.5 } } }
    }
  }
}
```

……依此类推直到 `15`，每一项再多转 `-22.5` 度。符号与游戏自己的旗帜一致，它们按旋转值的负数转动。请把模型建成朝南，因为玩家面朝南放置旗帜时，旗帜最终指向的就是那里。墙上的方块是普通的原版方块状态，带有常规的四个 `facing` 条目，分别为 0、90、180 和 270，因为它没有任何小数角度。

**从现代版移植的整合包会自动获得以下内容。** 当现代版中的旗帜没有 1.12.2 方块状态时，移植工具会生成上面所示含十六个 `rotation` 条目的站立式方块状态、含四个 `facing` 条目的 `<name>_wall` 方块状态，以及由旗帜贴图生成的扁平物品模型，并在移植日志中注明。你自己提供的方块状态则保持不变。

**模型几乎有两个方块高。** 旗帜在放置和碰撞上只占一个方块，但它的绘制范围远远超出这个方块，止于自身方块顶部的模型看起来会显得矮小。原版的比例以十六分之一方块为单位，值得原样照搬：

| 部件     | 起点   | 终点    |
| -------- | ------ | ------- |
| 旗杆     | `0`    | `28`    |
| 横杆     | `28`   | `29.33` |
| 旗布     | `2.67` | `29.33` |
| 旗布宽度 | `1.33` | `14.67` |
| 墙上旗布 | `-13`  | `13.67` |

所以站立的旗帜一直延伸到 `29.33`，接近两个方块，而墙上的旗帜则垂在承载它的方块*下方*十三个十六分之一处。模型元素的范围可以从 `-16` 到 `32`，所以两者都放得下。墙上的形式没有旗杆或横杆，只有旗布。

**旗布的高度是宽度的两倍，你的纹理也必须如此。** 该面是 `13.33` 乘 `26.67`。把正方形纹理映射上去，图案就会被压缩到一半高度。方块纹理本身不能是宽度两倍的高度，因为任何非正方形的纹理都会被当作动画读取，所以变通的办法是使用更大的正方形贴图表，把旗布放在其中一部分：一个 32×32 的文件，把旗布放在 16×32 的区域里，以 `"uv": [0, 0, 8, 16]` 寻址，旁边的空间放旗杆和横杆的条带。UV 坐标无论文件分辨率如何，始终从 0 到 16，所以同样的数字在任何尺寸下都适用。

**它的物品需要自己的模型。** 继承了这么高的模型的物品，在通常的方块缩放下会冲出它的格子，所以请给 `models/item/<name>.json` 一个自己的 `display` 块，把缩放调小，并把整体平移回画面之内。

**它没有颜色或图案。** 资源包旗帜没有方块实体，因此没有任何东西承载原版旗帜保存在方块实体中的图层列表。图案就是纹理，就像门的外观就是它的纹理一样，一个定义就是一面旗帜。给它染色并叠加图案，是资源包无法做到的。

**它采用你给出的 `material`。** 它所建立的方块会把自身固定为木质，所以本模组在注册时把材料设回你指定的，这样石质旗帜就像它所声称的石头那样用镐挖掘。

### 以像素图编写的纹理

*模型、方块状态与纹理*

纹理可以是 JSON 文件而不是 PNG。把它放在 PNG 本应在的位置，并在整个名称后加上 `.json`，这样 `textures/blocks/panel.png.json` 就能响应所有对 `textures/blocks/panel.png` 的请求。其他一切都不变：模型仍然像以往一样指向 `mypack:blocks/panel`，贴图表、mipmap 和动画 `.mcmeta` 全都有效，因为游戏收到的仍然是 PNG。压缩层是 RDPL 在内存中根据基础纹理生成的像素图，资源包中位于该层纹理路径的 PNG 会替代生成的图。

```json
{
  "extends": "mypack:textures/blocks/panel_template",
  "size": "16x16",
  "palette": { "s": "#EDE9E2", "d": "#C6C1B5", "e": "#9E988C", "p": "#F6F4EF" },
  "tint": { "from": "#626669", "to": "#DBDFE2" },
  "notes": {
    "s": "the flat surface",
    "d": "shadow inside the border",
    "e": "the outer edge",
    "p": "the raised panel"
  },
  "rows": [
    "eeeeeeeeeeeeeeee",
    "edddddddddddddde",
    "edssssssssssssde",
    "edspppppppppssde",
    "edspppppppppssde",
    "edspppppppppssde",
    "edspppppppppssde",
    "edssssssssssssde",
    "edssssssssssssde",
    "edspppppppppssde",
    "edspppppppppssde",
    "edspppppppppssde",
    "edspppppppppssde",
    "edssssssssssssde",
    "edddddddddddddde",
    "eeeeeeeeeeeeeeee"
  ]
}
```

| 键        | 必需       | 值                       | 默认值 | 作用                                                 |
| --------- | ---------- | ------------------------ | ------ | ---------------------------------------------------- |
| `size`    | 是，或继承 | `widthxheight`           |        | 横向和纵向各有多少像素                               |
| `rows`    | 是，或继承 | 文本列表                 |        | 每行像素一个字符串，每个像素一个字符，从上往下       |
| `palette` | 是，或继承 | 对象                     |        | 字符到颜色的映射，`#RRGGBB` 或 `#AARRGGBB`           |
| `extends` | 否         | 另一个像素图             |        | 本像素图所基于的那一张                               |
| `tint`    | 否         | 含 `from` 和 `to` 的对象 |        | 沿两种颜色之间的渐变，给所有继承来的内容重新着色     |
| `notes`   | 否         | 对象                     |        | 字符到说明其用途的一行文字的映射，会被继承，绝不绘制 |

**无需声明名称。** 文件自身的路径就是它的名称，与 PNG 完全一样，所以位于 `assets/mypack/textures/blocks/panel.png.json` 的像素图在模型中就是 `mypack:blocks/panel`，位于 `assets/mypack/textures/items/gem.png.json` 的像素图在物品模型中就是 `mypack:items/gem`。没有什么东西会专门指向像素图；方块或物品像往常一样指定它的纹理，永远不会知道自己得到的是两者中的哪一种。这也意味着方块和物品文件夹仍然各自独立，就像 PNG 那样：`textures/blocks/gem.png.json` 和 `textures/items/gem.png.json` 是两张不同的纹理，并作为两个不同的文件缓存。

**尺寸随你定**，每边最多 4096，两边不必相等。`16x16` 是普通的方块面，`16x32` 则是门的一半或动画所需要的那种高条带。尺寸是经过检查而不是猜测的：每行像素给一行、横向每个像素给一个字符，否则该像素图会被拒绝，日志会指出是哪一行以及发现了什么。调色板中没有颜色的字符会保持透明，所以 `.` 或空格就是一个洞。

**模板才是关键。** `extends` 指定另一个像素图，写成 `namespace:path`，或同一资源包内的裸路径，继承它的文件会继承其 `size`、`rows` 和 `palette`。它自己写出的内容优先，而且不必全部写出，所以一个完整的变种可以只是寥寥几种颜色：

```json
{
  "extends": "mypack:textures/blocks/panel.png",
  "palette": { "s": "#AA7EB1", "d": "#8B6292", "e": "#6B4A72", "p": "#C5A1CB" }
}
```

这就是一张完整的第二纹理：同样的形状，换成紫珀色，并且如果模板中的形状日后被重绘，所有变种都会随之更新。变种也可以改为给出自己的 `rows` 并保留模板的调色板，这是相反的做法，即相同的颜色配上不同的图案。继承最多嵌套八层，循环会被检测并报告，而指定了无人提供的模板的像素图会被报告，而不是画成空白。

**两张纹理中哪一张是模板**，取决于哪一张包含更多的区分，而不是哪一张先画出来。变种为每个字符给出一种颜色，所以模板中称为同一字符的每个像素在变种中都是同一种颜色。因此，画在石头上的矿石不能继承石头的 `rows`：石头把斑点位置都称为普通石头，而变种无论怎么写都无法把一个字符拆成两个。反过来就行得通。让矿石做模板，石头的色调和矿石的色调就各自有自己的字符，第二种矿石只需四种颜色：

```json
{
  "extends": "mypack:textures/blocks/ore_template",
  "palette": { "4": "#768291", "5": "#5E6977", "6": "#66717F", "7": "#848F9D" }
}
```

确实想要不同图案的变种会像上面那样给出自己的 `rows`，然后只继承调色板。当颜色才是重点而形状无关紧要时，这样做是值得的；当形状才是重点时，就把形状放进模板，让变种去指定颜色。

**模板完全不必是一张纹理。** 只有当路径以 `.png` 结尾时，像素图才会提供给游戏，所以位于 `textures/blocks/ore_template.json` 的模板对游戏是不可见的，只为被继承而存在，而位于 `textures/blocks/ore_template.png.json` 的则还会响应对 `ore_template.png` 的请求。给共享的形状起名时不带 `.png`，就不会有东西意外地请求它。

**模板也可以是真实的图片而不是像素图。** 把 `extends` 指向任何资源包或游戏本身提供的 PNG，调色板的含义就变了：键成为该图片中已有的颜色，值是要替换进去的颜色。不做任何描摹，也不写 `rows`，所以资源包可以就地为原版或模组纹理重新着色：

```json
{
  "extends": "minecraft:textures/blocks/coal_ore.png",
  "palette": {
    "#3F3F3F": "#C4353F",
    "#343434": "#8E2029",
    "#373737": "#A32A33",
    "#454545": "#DE5F68"
  }
}
```

这就是用原版自己的石头做成的红宝石矿石：四种斑点色调被替换，其他每个像素保持原样。图片中不存在的颜色只会永远匹配不上，尺寸来自图片，除非你自己指定，而指定的尺寸必须与之一致。

`extends` 优先使用像素图：它先在该路径查找像素图，只有在没有资源包提供时才退而使用图片。既不是像素图也不是图片的名称会被报告，而不是画成空白。基于图片的构建是客户端的工作，因为读取的是游戏自己的资源，所以专用服务器从不执行。

**模板可以着色而不必重绘。** `tint` 给出两种颜色，并沿它们之间的渐变给地图所继承的一切重新着色。每个继承来的颜色，其亮度就是它在该渐变上的位置，因此黑色落在 `from`，白色落在 `to`，两者之间的每一种色调按比例混合。透明度保持不变。这样，一张灰度模板加两种颜色就是一个完整的变种：

```json
{
  "extends": "mypack:textures/items/materials/ingot.png",
  "tint": { "from": "#626669", "to": "#DBDFE2" }
}
```

`from` 可以省略，此时它是黑色，着色就变成普通的相乘，与渲染时的 `tintindex` 形式相同。区别在于，这种着色是一次性画进 PNG 并缓存的，所以每帧零开销，并且能作用于没有任何东西着色的纹理，但它也无法像 `grass` 或 `foliage` 那样跟随生物群系变化。

模板仍然是一张普通的像素图：打开看看，它画出来就是它本来的灰色。两种颜色都接受 `#RRGGBB`、`#AARRGGBB` 或以 `0x` 开头的形式，两者都不是的值会让该像素图不被绘制，而不是画成错误的颜色。着色与其他内容一样会被继承，沿继承链向下第一个出现的生效，所以变种自己的着色优先于它所继承的那个。它也适用于图片模板，此时在调色板的颜色替换之后运行。

**着色是两种颜色之间的渐变**，所以只适合色调落在同一条渐变上的纹理。拥有两个无关区域的形状，比如矿石的石头与斑点，就不属于此类，需要把调色板完整写出来。

**弄清模板中各字符的含义**是继承模板时比较棘手的部分，这正是上面 `notes` 块的用途：字符到一行简短说明的映射，与调色板一样被继承，绝不绘制。给模板的字符加上标注，继承它的人就知道该覆盖哪些。

`/rdpl pixelmap <namespace:path>` 随后会报告一张像素图实际生成的结果，这是编写变种而不必打开继承链上每个文件的可靠办法：

```
oretest:textures/blocks/ruby_ore.png is 16x16
  built from oretest:textures/blocks/ruby_ore.png.json
  built from oretest:textures/blocks/gem_ore.png.json
  rows come from oretest:textures/blocks/gem_ore.png.json
  1  #C4353F  17 pixel(s)  set by ruby_ore.png.json  ore body, most of every lump
  2  #8E2029   8 pixel(s)  set by ruby_ore.png.json  ore shadow, the darkest tone
  a  #747474  86 pixel(s)  set by gem_ore.png.json   stone, the commonest tone
```

每个字符都会列出其颜色、覆盖多少像素、链上哪个文件设定了它，以及该文件说它的用途是什么。路径可以用简短写法 `mypack:blocks/panel`，也可以写全。显示为 0 像素的字符，是调色板中给出了名称而 `rows` 从未使用的字符，这通常是某一行里的拼写错误。

**绘制出的图片保存在磁盘上**，位于 `rdploader/pixelmap-cache`，每个命名空间一个文件夹，文件以纹理名称命名，末尾带有其来源的哈希值。该哈希涵盖整条继承链，即像素图本身和它之上的每一个模板，所以编辑一个模板会改变继承自它的每个变种的标记，它们都会被重绘。一张像素图被重绘时，它较旧的文件会被清除。

每次扫描资源包时，该文件夹也会被检查一遍，凡是不再有任何资源包提供其像素图的图片都会被删除，留下的空文件夹也一并删除。重命名纹理、移除资源包、删除像素图，它缓存的图片都会随之消失，而不是永远留在那里。删除整个文件夹只会损失重新绘制它们的时间，并且扫描资源包时会跳过它，所以它绝不会被误认为资源包。

PNG 永远优先。如果 `panel.png` 和 `panel.png.json` 同时存在，就使用 PNG，像素图永远不会被绘制，所以生成的纹理日后可以被手绘的替换，而无需更改任何指向它的内容。

**没有人需要手写这些文件。** 仓库在 [`pixelmap/`](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/tree/1.12.2-1.0-Release/pixelmap) 中提供了整个往返流程的脚本：`png_to_pixelmap.py` 把一张 PNG 转为像素图，`convert_pack.py` 对资源包内的每张纹理执行此操作，而 `verify_pack.py` 绘制已转换资源包的像素图并与它们的来源 PNG 比较，这样在把原件收起之前就能确信转换是可靠的。

### 值得留意的陷阱

*模型、方块状态与纹理*

**指向裸原版模型的方块状态也会继承原版的纹理。** `normal_torch`、`ladder`、`wooden_door_*` 和 `wheat_stage*` 都自带纹理，所以指向它们的方块无论你在方块状态里写什么，得到的都是原版的外观。`cube_all`、`cross` 和 `block/crop` 这样的父模型则从方块状态中获取纹理，表现正常，[门、活板门与栅栏门](#门活板门与栅栏门)下列出的门、活板门和栅栏门的父模型也是如此。

**`forge_marker: 1` 不支持多部件。** 藤蔓的方块状态必须是普通的原版多部件，纹理直接写进模型，而不是从外部传入。

**名称来自语言文件，而且一个方块需要两个名称。** 在 `lang/en_us.lang` 给出名称之前，方块或物品显示的都是原始键。你手持并放置的物品，其键是方块的注册名后面跟着变种名，`tile.mypack:ruby_ore.ruby_ore.name=Ruby Ore`，大多数资源包记得的就是这个。方块本身的键只是注册名，`tile.mypack:ruby_ore.name=Ruby Ore`，任何向已放置方块询问名称的地方读取的都是它——容器界面的标题栏就是其中之一。两个都要写，否则物品在手中显示正常，而它所打开的界面却是空白标题。

**单变种类型的名称要写两次。** 可以容纳多个变种的方块，其键如上所述只是注册名。而把全部元数据用于形状的方块，则在后面再加上变种名称，所以在 `blocks/my_door.json` 中定义、只有一个名为 `my_door` 的变种的门，其键是 `tile.mypack:my_door.my_door.name=My Door`。这涵盖了 `door`、`trapdoor`、`fence_gate`、`banner`、`stairs`、`ladder`、`torch`、`crop`、`cane`、`sapling` 和 `vine`。这类类型若有自己的物品，比如门和旗帜，则同样的键还要在 `item.` 而不是 `tile.` 之下再写一遍。

## 让原版正确对待你的方块

*方块与物品*

原版在十几个地方是按身份来检查自己的方块的，所以显然应该能用的资源包方块往往不起作用。有两个键可以解决这个问题。

```json
{
  "material": "ground",
  "plantTypes": ["plains", "crop"],
  "behavesAs": ["till", "path"],
  "variants": { "ruby_grass": { "meta": 0, "hardness": 0.6 } }
}
```

**`plantTypes`** 列出你的方块所支持的 Forge 植物类型，这样树苗、作物和花就可以种在上面。

**`behavesAs`** 让原版把你的方块当作它自己的某种方块来对待：

| 值        | 作用                                                                              |
| --------- | --------------------------------------------------------------------------------- |
| `till`    | 锄头可以把它变成耕地                                                              |
| `path`    | 锹可以把它变成草径                                                                |
| `bush`    | 花、草和树苗可以种在上面并留在上面，与泥土相同。等同于 `plantTypes` 中的 `plains` |
| `animals` | 动物在有光照时会在上面生成，与在草方块上一样                                      |

### 生成与天气屏蔽

方块可以阻止周围的怪物自然生成，阻止天气落到周围的地面上，或两者兼用。

```json
{
  "blocksSpawns": { "radius": 48, "mobs": "hostile", "entities": ["minecraft:zombie", "minecraft:skeleton"] },
  "blocksWeather": { "radius": 32 },
  "variants": { "ward_stone": { "meta": 0, "hardness": 2.0 } }
}
```

**`blocksSpawns`** 会在方块周围的立方体范围内阻止自然生成，向各个方向延伸 `radius` 格，包括上方和下方。刷怪笼、刷怪蛋、命令和繁殖仍然有效。放置方块后立即生效，破坏后停止。

| 键         | 值                          | 默认      | 作用                                                         |
| ---------- | --------------------------- | --------- | ------------------------------------------------------------ |
| `radius`   | 1 到 128                    | 32        | 方块的作用距离                                               |
| `mobs`     | `hostile`、`passive`、`all` | `hostile` | 阻止哪些生物：怪物、其他生物，或全部                         |
| `entities` | 实体 ID 列表                | 无        | 只阻止这些，仍受 `mobs` 限制。无法识别的 ID 会记入日志并忽略 |

**`blocksWeather`** 会阻止雨和雪落到 `radius` 格水平范围内的每一根柱子上，不论高度。那里不会积雪（包括季节性雪），水不会结冰，炼药锅不会被注满，闪电也不会劈中。安装了 RDPL 的玩家在那里看不到下雨或下雪，也听不到雨声。地面上已有的雪仍会融化。拥有自己天气渲染器的维度仍会在那里绘制雨。

| 键       | 值       | 默认 | 作用               |
| -------- | -------- | ---- | ------------------ |
| `radius` | 1 到 128 | 32   | 水平方向覆盖的格数 |

[目录](../../HOWTO.md#简体中文) · [← 上一页](02-how-packs-work.md) · [下一页 →](03-blocks-and-items-2.md)
