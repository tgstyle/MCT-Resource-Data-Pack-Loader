[目录](../../HOWTO.md#简体中文) · [← 上一页](02-how-packs-work.md) · [下一页 →](03-blocks-and-items-2.md)

# 方块与物品

## 方块

*方块与物品*

`<namespace>/blocks/*.json`

`variants` 里的每个键都是一个方块，注册在资源包的命名空间之下：一个包含 `ruby_ore` 和 `deep_ruby_ore` 的文件会注册 `mypack:ruby_ore` 和 `mypack:deep_ruby_ore`，共用文件在 `variants` 之外写出的每项设置。文件本身的名称只是一个分组。

一次展示每个键。真正的文件只写它需要的那些。标明为某一类型专用的键，只会被该类型读取。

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
  "explosionResistanceDivisor": 1.0,
  "modelBlock": "minecraft:stone",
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
  "growth": { "stages": 8, "growth": 10 },
  "sapling": { "log": "mypack:ruby_log", "leaves": "mypack:ruby_leaves" },
  "portal": { "dimension": "mypack:ruby_world" },
  "container": { "rows": 3, "columns": 9 },
  "bell": { "swing": true, "sound": "minecraft:block.note_block.bell" },
  "randomTick": { "becomes": "mypack:cooled_rock", "chance": 0.05, "sound": "minecraft:block.fire.extinguish" },
  "detector": "gate_sensor",
  "detectorOnPlace": true,
  "variants": {
    "ruby_ore": {
      "hardness": 3.0,
      "resistance": 5.0,
      "light": 0,
      "harvestLevel": 2,
      "rarity": "rare",
      "maxSize": 64,
      "tags": ["forge:ores/ruby", "forge:ores"],
      "drops": [
        { "block": "mypack:ruby", "amount": { "min": 1, "max": 2 }, "bonusChance": [1, 2] }
      ]
    },
    "deep_ruby_ore": {
      "hardness": 4.5,
      "resistance": 8.0,
      "light": 3
    }
  }
}
```

### 类型

*方块*

| 类型         | 你得到什么                                                                                                                                                  |
| ------------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `basic`      | 普通方块。`type` 缺失时使用                                                                                                                                 |
| `ore`        | 掉落自身以外的东西，并支持时运和精准采集                                                                                                                    |
| `falling`    | 像沙子或沙砾那样下落                                                                                                                                        |
| `slab`       | 下半、上半和双层，手持两个可以合并                                                                                                                          |
| `stairs`     | 转角和斜坡自动处理                                                                                                                                          |
| `fence`      | 与相邻方块连接，也与其他模组的栅栏连接                                                                                                                      |
| `pane`       | 像玻璃板那样连接                                                                                                                                            |
| `wall`       | 像圆石墙那样连接，带有墙柱形状                                                                                                                              |
| `door`       | 两格高，可手动开启，并响应红石                                                                                                                              |
| `trapdoor`   | 位于方块顶部或底部的带铰链的活板，可手动或用红石开启                                                                                                        |
| `fence_gate` | 栅栏线中的一扇门，可手动或用红石开启，并在与墙相接处降低                                                                                                    |
| `banner`     | 立在柱子上或挂在墙上的旗帜，有十六种站立朝向，带有你自己的图案                                                                                              |
| `ladder`     | 可攀爬，贴着墙放置                                                                                                                                          |
| `torch`      | 墙面和地面放置，带有粒子。按原样发出该变种的 `light`，所以 `0` 的火把不发光                                                                                 |
| `portway`    | 会把自己加入使用者的站点列表，并打开一个菜单，可前往其中任意一个站点，可设置限制、消耗和闸门。高度为一格或两格，可朝向玩家。带有方块实体                    |
| `bell`       | 与游戏中村庄里的钟一样：侧面使用、被红石触发或被抛射物击中时会响，在框架中摆动，并使附近的袭击者发光。它的方块状态记录朝向以及悬挂方式                      |
| `log`        | 朝向放置时所贴的那一面旋转，并带有 `minecraft:logs` 标签，使砍树和 Blast Plaster 把它当作树干                                                               |
| `pillar`     | 朝放置的那一面旋转，与 `log` 相同，但不带 `minecraft:logs` 标签，所以砍树和 Blast Plaster 不会处理它                                                        |
| `carpet`     | 厚度为一格的十六分之一的薄层，与原版地毯相同。不能放在空气上方，下方方块消失时它会被破坏并掉落                                                              |
| `leaves`     | 会腐烂、可用剪刀剪取、会着色并掉落树苗，并带有 `minecraft:leaves` 标签。保持 `opaque` 时，它们绘制为实心，如同快速树叶；设置 `"opaque": false` 可以透视它们 |
| `sapling`    | 长成一棵树，或长成你的某个结构                                                                                                                              |
| `crop`       | 分阶段生长，掉落种子和产物物品；文件中省略哪一项，就用小麦种子和小麦代替；有 `tall` 时为多格高                                                              |
| `flower`     | 站在土壤上的单格植物；有 `tall` 时为多格高，整株一次放置                                                                                                    |
| `cane`       | 像甘蔗或仙人掌那样向上成列生长                                                                                                                              |
| `vine`       | 攀附并悬挂在方块的侧面。带 `growth` 时，它向下生长直到 `maxHeight`，带 `spread` 时还会向侧面延伸到相邻的墙上；没有 `growth` 时，它保持放置时的样子          |
| `portal`     | 把走进去的东西送往另一个维度                                                                                                                                |
| `container`  | 持有玩家可以打开的物品栏，大小任意，并可在第一次被打开时用战利品表自行填充。绘制为普通方块或箱子，由资源包要求而定。没有 `container` 对象时，它是三行九列   |

### 文件键

*方块*

| 键                              | 必需                                | 值                                                | 默认值                                                                                           | 作用                                                                                                                                                                                                                                                                                                                                                        |
| ------------------------------- | ----------------------------------- | ------------------------------------------------- | ------------------------------------------------------------------------------------------------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `variants`                      | 是，除非 `compressable` 指定了 `of` | 变种名称到变种的对象                              |                                                                                                  | 每个条目一个方块。键就是它的注册名，并决定它的方块状态、模型、纹理和语言键的名称                                                                                                                                                                                                                                                                            |
| `type`                          | 否                                  | 上述类型之一                                      | `basic`                                                                                          | 方块采用哪种形态                                                                                                                                                                                                                                                                                                                                            |
| `material`                      | 否                                  | [方块材料](11-reference.md#值列表)之一            | `rock`; `banner`: `wood`                                                                         | 方块的表现与该材料在 1.12.2 中一致：徒手破坏时是否掉落东西、活塞如何对待它、熔岩是否会将其点燃、流动的液体是否会将其冲走，以及放置的方块是否会替换它。`log` 始终是 `wood`，`leaves` 始终是 `leaves`，`vine` 是 `vine`，`torch` 或 `ladder` 是 `circuits`，`crop` 是 `plants`，而 `stairs` 和 `wall` 的表现与其 `modelBlock` 相同                            |
| `soundType`                     | 否                                  | [音效类型](11-reference.md#值列表)之一            | `stone`；`log` 为 `wood`，`leaves` 和 `crop` 为 `plant`，`stairs` 和 `wall` 为其 `modelBlock` 的 | 脚步声、破坏声和放置声                                                                                                                                                                                                                                                                                                                                      |
| `mapColor`                      | 否                                  | [地图颜色](11-reference.md#值列表)之一            | 取自材料                                                                                         | 它在地图上的外观                                                                                                                                                                                                                                                                                                                                            |
| `harvestTool`                   | 否                                  | `pickaxe`, `axe`, `shovel`, `hoe`, `sword`        | `pickaxe`                                                                                        | 用哪种工具采集它，系统会替你写入游戏的 `mineable` 标签；`sword` 会写入 `resourcedatapackloader:mineable/sword`，资源包自己的 `sword` 工具可以挖掘它。对于掉落物，只有在需要工具的材料上才有影响。与 1.12.2 一样，镐也能以全速挖掘 `rock`、`iron` 和 `anvil`，斧能以全速挖掘 `wood`、`plants` 和 `vine`。任何其他名称，例如 `shears`，都会被记入日志并被忽略 |
| `harvestToolLevel`              | 否                                  | 0 到 4                                            | `0`                                                                                              | 0 木、1 石、2 铁、3 钻石、4 下界合金，系统会替你写入 `needs_*_tool` 标签。`basic`、`ore`、`container`、`portal`、`fence`、`pane`、`log`、`falling`、`slab` 或 `wall` 方块会忽略它，并采用变种的 `harvestLevel`，与 1.12.2 一样                                                                                                                              |
| `silkHarvest`                   | 否                                  | 布尔值                                            | `true`                                                                                           | 精准采集是否返回方块本身。`true`：返回。`false`：不返回，方块的掉落与没有精准采集时相同                                                                                                                                                                                                                                                                     |
| `opensWith`                     | 否                                  | 物品 id                                           | 无                                                                                               | 使该方块成为一个锁箱：破坏它会掉落方块本身，用指定的物品右键会消耗一个，播放该方块的破坏声，发放该变种的 `drops` 列表，并移除该方块。其他任何点击都会在动作栏显示语言文件中的 `block.<pack>.<block>.locked` 一行                                                                                                                                            |
| `openSound`                     | 否                                  | 音效名称                                          | 其破坏声                                                                                         | 锁箱被打开时播放的声音，取代它的破坏声。1.12.2 的名称仍可读取，参见[音效名称](11-reference.md#值列表)                                                                                                                                                                                                                                                       |
| `expDrop`                       | 否                                  | 带 `min` 和 `max` 的对象                          | 无                                                                                               | 玩家破坏该方块、或收集经验的资源包生物挖掘它时掉落的经验；活塞、水和爆炸不会掉落经验。只有在 `silkHarvest` 为 `true` 时，精准采集才会使其消失                                                                                                                                                                                                               |
| `creativeTab`                   | 否                                  | 标签页名称                                        | 无                                                                                               | 它出现在哪个标签页中，参见[创造模式标签页](03-blocks-and-items-2.md#创造模式标签页)                                                                                                                                                                                                                                                                         |
| `renderLayer`                   | 否                                  | `solid`, `cutout`, `cutout_mipped`, `translucent` | 视类型而定                                                                                       | 它如何绘制。默认值：`pane` 以及 `leaves` 为 `cutout_mipped`，`sapling`、`flower`、`crop`、`cane`、`vine`、`ladder`、`torch`、`door`、`trapdoor`、`bell` 为 `cutout`，`portal` 为 `translucent`，其余为 `solid`（`opaque` 为 false 时为 `cutout`）。自行提供的模型同样适用；你设置的值优先                                                                   |
| `opaque`                        | 否                                  | 布尔值                                            | `true`                                                                                           | `true`：它完全阻挡视线和光线。`false`：它不阻挡。带箱子模型的容器默认为 `false`；`sapling`、`flower`、`crop`、`cane`、`vine` 也默认为 `false`                                                                                                                                                                                                               |
| `fullCube`                      | 否                                  | 布尔值                                            | 与 `opaque` 相同                                                                                 | `true`：它填满整个空间。`false`：它不填满                                                                                                                                                                                                                                                                                                                   |
| `lightOpacity`                  | 否                                  | 0 到 255                                          | 不透明时为 `255`，否则为 `0`                                                                     | 它吸收多少光：15 或更高会挡住全部光线，`0` 则让阳光直接穿过。`slab` 保持游戏自己的值，箱子模型的容器则让光线透过                                                                                                                                                                                                                                            |
| `slipperiness`                  | 否                                  | 浮点数                                            | `0.6`                                                                                            | 冰是 `0.98`                                                                                                                                                                                                                                                                                                                                                 |
| `flammability`                  | 否                                  | 整数                                              | `0`                                                                                              | 火焰烧毁它的难易程度                                                                                                                                                                                                                                                                                                                                        |
| `fireSpread`                    | 否                                  | 整数                                              | `0`                                                                                              | 火焰从它蔓延出去的难易程度                                                                                                                                                                                                                                                                                                                                  |
| `enchantPower`                  | 否                                  | 数字，0 到 15                                     | `0`                                                                                              | 方块站在附魔台周围的环中时，会为附魔台增加多少力量，与书架的作用相同。书架为 `1`；附魔台总共最多读取 15 点力量                                                                                                                                                                                                                                              |
| `explosionResistanceDivisor`    | 否                                  | 浮点数                                            | `1.0`                                                                                            | 用来除每个变种的 `resistance`，以得到其抗爆炸能力                                                                                                                                                                                                                                                                                                           |
| `modelBlock`                    | 否                                  | 方块名称                                          | `minecraft:stone`                                                                                | 当你的方块没有自带纹理和模型时，借用其模型的方块                                                                                                                                                                                                                                                                                                            |
| `itemModel`                     | 否                                  | `state`, `item`                                   | `state`                                                                                          | `state` 跟随方块状态，`item` 查找它自己的文件，即 `models/item/<name>.json`                                                                                                                                                                                                                                                                                 |
| `tint`                          | 否                                  | `biome`、`none`，或十六进制颜色                   | 无                                                                                               | 需要模型中有 `tintindex` 才会显示                                                                                                                                                                                                                                                                                                                           |
| `plantTypes`                    | 否                                  | [植物类型](11-reference.md#值列表)列表            | 无                                                                                               | 可以种在它上面的东西                                                                                                                                                                                                                                                                                                                                        |
| `needsOxygen`                   | 否                                  | `true`, `false`                                   | `true`                                                                                           | 默认为 true；false 可让该方块在没有氧气的 Ad Astra 星球上继续存活                                                                                                                                                                                                                                                                                           |
| `behavesAs`                     | 否                                  | `till`、`path`、`bush`、`animals` 的列表          | 无                                                                                               | 要采用的原版行为                                                                                                                                                                                                                                                                                                                                            |
| `blocksSpawns`                  | 否                                  | 包含 `radius`、`mobs`、`entities` 的对象          | 无                                                                                               | 阻止该方块 `radius` 范围内的自然生成怪物。参见 [生成与天气屏蔽](#生成与天气屏蔽)                                                                                                                                                                                                                                                                            |
| `blocksWeather`                 | 否                                  | 包含 `radius` 的对象                              | 无                                                                                               | 该方块 `radius` 范围内的柱子中，雨和雪停止下落。参见 [生成与天气屏蔽](#生成与天气屏蔽)                                                                                                                                                                                                                                                                      |
| `bounds`                        | 否                                  | 六个数字的列表，0 到 1                            | 完整方块                                                                                         | 瞄准时显示的轮廓，写作 `[x1, y1, z1, x2, y2, z2]`；除非 `collision` 另有设置，碰撞箱也与之相同                                                                                                                                                                                                                                                              |
| `collision`                     | 否                                  | `false`，或六个数字的列表，0 到 1                 | 方块自身的碰撞箱                                                                                 | 实体撞上并站立其上的箱体，写作 `[x1, y1, z1, x2, y2, z2]`。`false`：实体直接穿过。无效的箱体或数值会输出日志并被忽略                                                                                                                                                                                                                                        |
| `speedFactor`                   | 否                                  | 数字，0 或更大                                    | `1`                                                                                              | 实体每在方块上停留一个 tick，速度乘以该值。小于 `1` 减速，大于 `1` 加速                                                                                                                                                                                                                                                                                     |
| `jumpFactor`                    | 否                                  | 数字，0 或更大                                    | `1`                                                                                              | 乘以从该方块上起跳的怪物或玩家的跳跃高度。`0` 则无法起跳                                                                                                                                                                                                                                                                                                    |
| `requires`                      | 否                                  | 模组 id 或资源包命名空间列表                      | 无                                                                                               | 除非全部存在，否则该文件会被跳过                                                                                                                                                                                                                                                                                                                            |
| `particle`                      | 仅火把                              | `none`, `flame`, `colored`                        | `flame`                                                                                          | 火把上方的粒子                                                                                                                                                                                                                                                                                                                                              |
| `particleColor`                 | 仅火把                              | 十六进制颜色                                      | `FFFFFF`                                                                                         | 当 `particle` 为 `colored` 时使用                                                                                                                                                                                                                                                                                                                           |
| `smoke`                         | 仅火把                              | 布尔值                                            | `true`                                                                                           | `true`：它冒烟。`false`：它不冒烟                                                                                                                                                                                                                                                                                                                           |
| `leafSapling`                   | 仅树叶                              | 方块名称                                          | 无                                                                                               | 它们掉落的树苗                                                                                                                                                                                                                                                                                                                                              |
| `leafSaplingChance`             | 仅树叶                              | 整数                                              | `5`                                                                                              | 树叶被破坏时掉落树苗的几率（百分比，0 到 100）。越高掉落得越频繁，每级时运增加 2                                                                                                                                                                                                                                                                            |
| `seed`                          | 仅作物                              | 物品名称                                          | `minecraft:wheat_seeds`                                                                          | 用来种植它的物品，也是未成熟作物掉落的东西                                                                                                                                                                                                                                                                                                                  |
| `produce`                       | 仅作物                              | 物品名称                                          | `minecraft:wheat`                                                                                | 收获得到的东西                                                                                                                                                                                                                                                                                                                                              |
| `maxAge`                        | 仅作物                              | 整数                                              | `7`                                                                                              | 有多少个生长阶段                                                                                                                                                                                                                                                                                                                                            |
| `growth`                        | 仅植物                              | 对象                                              | 无                                                                                               | 参见[生长](#生长)                                                                                                                                                                                                                                                                                                                                           |
| `tall`                          | crop、flower                        | 对象                                              | 无                                                                                               | 多格高。见[高大植物](#高大植物)                                                                                                                                                                                                                                                                                                                             |
| `sapling`                       | 仅树苗                              | 对象                                              | 无                                                                                               | 参见[树苗](#树苗)                                                                                                                                                                                                                                                                                                                                           |
| `portal`                        | 仅传送门                            | 对象                                              | 无                                                                                               | 参见[传送门与闸门](06-the-world-1.md#传送门与闸门)                                                                                                                                                                                                                                                                                                          |
| `container`                     | 仅容器                              | 对象                                              | 无                                                                                               | 参见[容器](#容器)                                                                                                                                                                                                                                                                                                                                           |
| `portway`                       | 仅限 portway                        | 对象                                              | 无                                                                                               | 见[传送通道](#传送通道)                                                                                                                                                                                                                                                                                                                                     |
| `bell`                          | 仅钟                                | 对象                                              | 无                                                                                               | 参见[钟](#钟)                                                                                                                                                                                                                                                                                                                                               |
| `tagged`                        | 否                                  | `true` 或 `false`                                 | `true`                                                                                           | 仅适用于 `log`：设为 `false` 时，该方块不会进入 `minecraft:logs` 标签，`pillar` 即是如此                                                                                                                                                                                                                                                                    |
| `weight`                        | 否                                  | 0 或更大的数字                                    | 无                                                                                               | 方块物品的携带重量，单位与重量文件相同。优先于所有重量文件条目。见[物品重量](04-crafting-loot-and-trade.md#物品重量)                                                                                                                                                                                                                                        |
| `contactDamage`                 | 否                                  | 对象                                              | 无                                                                                               | 伤害站在方块上的生物，与原版岩浆一样：每 `every` 刻（`20`，至少为 1）造成一次 `amount` 点（`1.0`，0 及以上）的 `damageType`（`hot_floor`）伤害。流体改用其 `creatures` 键                                                                                                                                                                                   |
| `contactDamage.skipsFireImmune` | 否                                  | 布尔值                                            | `true`                                                                                           | `true` 时免除免疫火焰的生物受到的伤害。`false` 时它们也会受伤                                                                                                                                                                                                                                                                                               |
| `contactDamage.sneakSafe`       | 否                                  | 布尔值                                            | `false`                                                                                          | `true` 时潜行的玩家免受伤害。`false` 时他们也会受伤                                                                                                                                                                                                                                                                                                         |
| `randomTick`                    | 否                                  | 对象                                              | 无                                                                                               | 方块在自身的随机刻时变成另一个方块。`becomes` 是变成的方块状态（必填），`chance` 是每次随机刻的几率（`0` 到 `1`，默认 `1`），`sound` 是变化时在方块处播放的声音（默认无）。世界的 `randomTickSpeed` 必须大于 0。适用于普通方块及以其为基础的类型，不适用于植物、流体或其他有自身刻的类型。带 `spreadsOnto` 的方块照旧蔓延                                   |
| `detector`                      | 否                                  | 名称，如 `gate_sensor`                            | 无                                                                                               | 让方块报告红石变化。方块获得一个 `powered` 方块状态，随红石能量到达或离开而开启或关闭，并触发 `detector_change` 事件。仅适用于 `basic`、`ore` 和 `container` 方块。否则 RDPL 会记录错误并忽略 `detector`                                                                                                                                                    |
| `detectorOnPlace`               | 否                                  | 布尔值                                            | `false`                                                                                          | 仅与 `detector` 一同使用。`true`：放置方块时也会触发 `detector_change`，无论是否通电。`false`：仅在之后其红石信号变化时触发                                                                                                                                                                                                                                 |

具有 `detector` 的方块会把红石变化报告给脚本，即[`detector_change` 事件](09-control-1.md#脚本事件)。其 `powered` 状态随世界保存，因此重启不会丢失。两种状态都使用方块状态文件已指定的变体绘制，模型也相同，所以方块状态无需 `powered` 变体。紧挨着电源放置的检测器会记录为已通电但不触发事件，除非 `detectorOnPlace` 为 `true`。给已放置的方块添加 `detector` 后，它们以未通电状态加载，并在下一次邻居更新时报告。从资源包中移除 `detector` 后，每个检测器都会以普通方块加载，不再保留其 `powered` 状态。

### 压缩层

*方块*

`compressable` 会在方块文件的第一个变种之上堆叠层。该变种为第 0 层，每个文件只生成一组层。第 n 层是它自己的方块 `<name>_compressed_<n>`，n 为 1 到 20。硬度和爆炸抗性随层数增加，每一层都掉落自身，工具和音效取自基础方块。

每一层还会获得物品与方块标签 `c:compressed/<name>/<n>x`，其纹理比低一层暗，并带有逐层增大的边框。会燃烧的基础方块让每一层的燃烧时间是低一层的十倍。燃烧时间上限为 2147483647。

`container` 方块或具有 `detector` 的方块不能作为基底，因为压缩层是不具备这两者的普通方块。RDPL 会记录一条错误，并且不为其生成任何压缩层。

没有自己方块的文件可以改用 `item` 压缩一个物品。此时第 0 层是 RDPL 生成的方块 `<name>_compressed_0`：九个该物品可以合成它，它也能合成回九个。它的纹理是物品自己的纹理，衬以物品颜色的底色并加深。与 Additional Compression 一样，第 0 层的硬度为 6，燃烧时间是一个物品的十倍，标签从第 0 层的 `1x` 开始。

要自己绘制各层，请在 RDPL 原本会绘制的位置放入一张 PNG：`assets/<namespace>/textures/block/<name>_compressed_<n>.png`，其中 `<namespace>` 是文件的命名空间，`<n>` 是层编号。RDPL 只绘制资源包中没有提供的层，因此你可以替换一层或全部层。若想保留 RDPL 的变暗效果和边框，但以另一幅图为起点，请改为给文件设置 `texture`，每一层都会由它生成。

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
    "slate": { "hardness": 2.0 }
  },
  "compressable": { "layers": 9 }
}
```

| 键        | 必需                         | 值                                 | 默认值         | 作用                                                                                                                                                                                                                                                |
| --------- | ---------------------------- | ---------------------------------- | -------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `layers`  | 是                           | 1 到 20                            |                | 在第 0 层之上构建的层数。之后调小不会移除已放置的方块；被移除层的 ID 会被读取为剩下的最高层                                                                                                                                                         |
| `of`      | 仅无 `variants` 和 `item` 时 | `id`，例如 `minecraft:cobblestone` | 无             | 没有 `variants` 的文件中要压缩的方块，可以是其他模组或原版方块，也可以是资源包定义的方块                                                                                                                                                            |
| `item`    | 仅无 `variants` 和 `of` 时   | `id`，例如 `minecraft:flint`       | 无             | 没有 `variants` 的文件中要压缩的物品，可以是其他模组或原版物品。第 0 层是由九个该物品制成的 RDPL 方块                                                                                                                                               |
| `texture` | 否                           | 纹理路径                           | 基础模型的纹理 | 用于构建各层的基础纹理，代替 RDPL 从基础方块或物品模型中读取的纹理                                                                                                                                                                                  |
| `recipes` | 否                           | 布尔值                             | `true`         | `true` 添加合成配方 `<name>_compress_<n>` 与 `<name>_decompress_<n>`：第 n-1 层的 9 个按 3x3 排列合成第 n 层的 1 个，反向则 1 个合成 9 个。`item` 的 `_compress_0` 与 `_decompress_0` 则用九个物品合成第 0 层，反向亦然。`false` 则两组配方都不添加 |

### 变种键

*方块*

| 键              | 必需     | 值                                   | 默认值     | 作用                                                                                                                                                           |
| --------------- | -------- | ------------------------------------ | ---------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `hardness`      | 否       | 浮点数                               | `1.0`      | 破坏它需要多长时间。黑曜石是 `50`，`-1` 表示不可破坏                                                                                                           |
| `resistance`    | 否       | 浮点数                               | `5.0`      | 按 1.12.2 的读法确定的爆炸抗性：方块保留该数值的五分之三，所以 `10` 得到石头的 `6`                                                                             |
| `light`         | 否       | 0 到 15                              | `0`        | 发出的光                                                                                                                                                       |
| `harvestLevel`  | 否       | 0 到 4                               | `0`        | `basic`、`ore`、`container`、`portal`、`fence`、`pane`、`log`、`falling`、`slab` 或 `wall` 方块的工具等级，取代文件的 `harvestToolLevel`。其他类型采用文件的值 |
| `rarity`        | 否       | `common`, `uncommon`, `rare`, `epic` | `common`   | 工具提示中名称的颜色                                                                                                                                           |
| `maxSize`       | 否       | 1 到 64                              | `64`       | 堆叠上限                                                                                                                                                       |
| `tags`          | 否       | 标签 id 列表                         | 无         | 该变种被写入的方块和物品标签，例如 1.20.1 上的 `forge:ores/ruby` 或 1.21.1 上的 `c:ores/ruby`。标签文件会替你生成                                              |
| `drops`         | 否       | 掉落物列表                           | 掉落自身   | 破坏它得到什么                                                                                                                                                 |
| `contactDamage` | 否       | 对象                                 | 文件中的值 | 为该变种替换文件中的 `contactDamage`；写 `{ "amount": 0 }` 即可关闭                                                                                            |
| `container`     | 否       | 含 `rows` 和 `columns` 的对象        | 文件的值   | 用于容器方块，该变体自己的大小。参见[容器](#容器)                                                                                                              |
| `portal`        | 仅传送门 | 对象                                 | 文件的     | 该变种自己的传送门，取代文件的传送门，写法见[传送门与闸门](06-the-world-1.md#传送门与闸门)。文件本身仍然需要有它自己的一个                                     |

**名称是永久的。** 变种的键会写入每个包含它的已保存世界。之后重命名它，会把已放置的方块变成空气，除非用[注册表重命名](02-how-packs-work.md#注册表重命名)把旧名称映射到新名称。一个文件可以包含任意多个变种；每个都是独立的方块，而 1.12.2 资源包中的 `meta` 键会被忽略，并在日志中留下一条说明。

### 掉落物

*方块*

```json
{
  "drops": [
    { "block": "mypack:ruby", "amount": { "min": 1, "max": 3 }, "chance": 100, "guaranteed": true, "bonusChance": [1, 2, 3] },
    { "block": "minecraft:coal", "amount": 1, "chance": 25 },
    { "block": "minecraft:diamond", "weight": 1 },
    { "block": "minecraft:emerald", "weight": 4 },
    { "entity": "minecraft:silverfish", "amount": { "min": 1, "max": 2 }, "chance": 15 }
  ]
}
```

| 键            | 必需   | 值             | 默认值                                  | 作用                                                                                                                                                                                     |
| ------------- | ------ | -------------- | --------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `block`       | 二选一 | 方块或物品名称 |                                         | 掉落什么                                                                                                                                                                                 |
| `entity`      | 二选一 | 实体名称       |                                         | 方块被破坏时放出的实体，取代物品                                                                                                                                                         |
| `amount`      | 否     | 整数或范围     | `1`                                     | 多少个                                                                                                                                                                                   |
| `chance`      | 否     | 0 到 100       | `100`；`guaranteed` 为 `false` 时为 `0` | 该掉落究竟发生的频率                                                                                                                                                                     |
| `weight`      | 否     | 整数           | `0`                                     | 大于零时，该条目加入一个恰好产出一个掉落物的池。见下文                                                                                                                                   |
| `bonusChance` | 否     | 整数列表       | 无                                      | 几率（百分比）列表，每个时运等级一个条目，从无时运开始。每个值是掉落物再多出一次、数量相同的几率，与 `chance` 用同一次骰子判定，所以最多只会多出一份。最后一个条目也适用于更高的时运等级 |
| `guaranteed`  | 否     | 布尔值         | `true`                                  | `chance` 的旧式简写。`true` 为 `100`，`false` 为 `0`                                                                                                                                     |

每个没有 `weight` 的条目都是独立判定的，所以有三个这样条目的方块，可能三个都掉落，也可能一个都不掉。给条目加上 `weight`，它们就不再独立：它们组成一个池，每次方块被破坏时恰好从中选出一个，几率与权重成比例。上面的例子里，钻石和绿宝石以一比四共用一个池，所以两者之一一定会掉出来，并且五次中有四次是绿宝石，而红宝石和煤炭是各自单独判定的，那只蠹虫则又是另外一回事。物品和实体分别成池，所以带权重的物品和带权重的实体彼此不竞争。

指定了 `entity` 的条目，会在方块所在的位置放出一个，朝向随机，并且生物会按当地难度获得它通常的生成处理，所以它出现时带有它本该有的装备和效果。`amount` 决定数量，`chance` 决定频率，`weight` 把它放进实体池。它发生在方块被破坏的那一刻，无论是怎么破坏的，所以爆炸或活塞放出它们的效果与镐一样。`bonusChance` 和时运对实体毫无意义，会被忽略。

同时指定 `block` 和 `entity` 的掉落会使用实体，并在日志中说明。

这些掉落物会写入一张生成的战利品表，即资源包命名空间下的 `loot_tables/blocks/<name>.json`；如果资源包在该路径下自带了一张，则方块使用资源包的文件，不会读取 `drops`。

### 生长

*方块*

适用于 `crop`、`flower`、`cane` 和 `vine`。

```json
{
  "growth": {
    "stages": 8,
    "spread": 1,
    "maxHeight": 3,
    "soil": ["minecraft:sand", "minecraft:red_sand"],
    "drop": "mypack:reed",
    "dropCount": 1,
    "needsSky": false,
    "needsWater": true,
    "waterRange": 2,
    "damage": false,
    "damageAmount": 1.0,
    "breaksNeighbors": false
  }
}
```

| 键                | 必需 | 值                                | 默认值         | 作用                                                                                                                                                                                                      |
| ----------------- | ---- | --------------------------------- | -------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `produceCount`    | 否   | 整数，或 `{ "min": 0, "max": 2 }` | `1`            | 仅适用于作物。完全长成的作物每次收获时掉落多少个作物物品，每次收获时各自掷骰决定。`min` 为 0 时可能什么都不掉。种子不受影响。配合 `tall` 与 `produceFrom: all` 时，每个成熟的部分也各自掷骰               |
| `stages`          | 否   | 整数                              | `16`           | 完全长成前的生长阶段数。藤蔓在每个随机刻内有 1/该数值 的机会尝试生长                                                                                                                                      |
| `spread`          | 否   | 整数                              | `0`            | 仅限藤蔓。`0` 或 `1` 会关闭向侧面的扩散。大于这个值时，只有当侧面两格、上下一格范围内（含它自身）的同种藤蔓少于这个数量时，藤蔓才会向侧面扩散一格，所以数值越大，长得越密。它延伸的范围不会超过下一个方块 |
| `maxHeight`       | 否   | 整数                              | `3`            | 用于甘蔗类（`cane`）和藤蔓（`vine`）。柱体能长多高，或藤蔓向下垂多远；`1` 的藤蔓既不生长也不扩散                                                                                                          |
| `soil`            | 否   | 方块名称列表                      | 该类型的常规值 | 它所立足的方块                                                                                                                                                                                            |
| `drop`            | 否   | 物品名称                          | 无             | 用于甘蔗类（`cane`）和藤蔓（`vine`）。被破坏时掉落的物品；花朵掉落其自身                                                                                                                                  |
| `dropCount`       | 否   | 整数                              | `1`            | 用于甘蔗类（`cane`）和藤蔓（`vine`）。掉落数量                                                                                                                                                            |
| `needsSky`        | 否   | 布尔值                            | `false`        | `true`：只在能看到天空的地方生长。`false`：不需要天空                                                                                                                                                     |
| `needsWater`      | 否   | 布尔值                            | `false`        | `true`：只在水附近生长。`false`：不需要水                                                                                                                                                                 |
| `waterRange`      | 否   | 整数                              | `1`            | 水最远可以离多远                                                                                                                                                                                          |
| `damage`          | 否   | 布尔值                            | `false`        | `true`：伤害接触它的一切。`false`：不造成伤害                                                                                                                                                             |
| `damageAmount`    | 否   | 浮点数，半颗心                    | `1.0`          | 伤害多少                                                                                                                                                                                                  |
| `breaksNeighbors` | 否   | 布尔值                            | `false`        | `true`：像仙人掌一样，破坏放在它旁边的方块。`false`：不破坏                                                                                                                                               |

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

**碰撞箱与外观。** 部件没有碰撞。基础方块在第一个 `rise` 年龄之前保持原版按年龄变化的作物碰撞箱，之后是完整方块，而部件是向内缩进两像素的完整方块。对部件使用中键取方块得到种子，花朵则得到基础方块的物品。各部件本身就是独立的方块，其方块状态和模型由[模型、方块状态与纹理](#模型方块状态与纹理)中所列的纹理生成：作物用 `<name>_part<n>_stage<age>`，按 `age` 绘制；花朵用 `<name>_part<n>`；缺少时都回退到基础方块的纹理。茎画在基础方块和中间部件上，穗画在顶端。

### 蔓延

*方块*

适用于 `basic` 和 `ore` 方块。方块只要写明自己蔓延到哪些方块上，就会像草蔓延到泥土上那样工作。

```json
{
  "spreadsOnto": ["minecraft:dirt", "minecraft:coarse_dirt"]
}
```

| 键            | 必需 | 值           | 默认值 | 作用                                         |
| ------------- | ---- | ------------ | ------ | -------------------------------------------- |
| `spreadsOnto` | 否   | 方块名称列表 | 无     | 它蔓延到的方块。列表中的第一个是它变回的方块 |

该方块会受到随机刻，规则与原版草一致。头顶光照为 9 或更高时，它每刻尝试四次，目标位置在左右各一格以内、从下方三格到上方一格之间随机选取。如果该位置是列表中的方块，位置上方的光照为 4 或更高，且其上方的方块遮挡的光不超过 2，该位置就会变成此方块。头顶光照低于 4 且上方方块遮挡的光超过 2 时，它变回列表中的第一个方块。`minecraft:dirt` 只表示普通泥土，`minecraft:coarse_dirt` 是粗泥土。

### 树苗

*方块*

一次性展示所有键。实际文件只写需要的键。

```json
{
  "sapling": {
    "soil": ["minecraft:grass_block", "minecraft:dirt"],
    "stages": 3,
    "chance": 5,
    "light": 9,
    "log": "mypack:ruby_log",
    "leaves": "mypack:ruby_leaves",
    "height": 5,
    "vines": false,
    "structure": "mypack:ruby_tree"
  }
}
```

`structure` 会用你的某个模板取代生成的树，这是构造生成器做不出的东西的方法，方块中其余的内容都无需再写。若改在 `structures` 下列出多个，树苗每次生长时会从中选一个，这样一片树林就不会总是同一棵树：

```json
{
  "sapling": {
    "structures": [
      { "structure": "mypack:ruby_tree", "weight": 3 },
      { "structure": "mypack:ruby_tree_tall", "weight": 1 }
    ]
  }
}
```

| 键           | 必需 | 值               | 默认值                 | 作用                                                                                                                                          |
| ------------ | ---- | ---------------- | ---------------------- | --------------------------------------------------------------------------------------------------------------------------------------------- |
| `soil`       | 否   | 方块名称列表     | 无                     | 它能在什么方块上生长                                                                                                                          |
| `stages`     | 否   | 整数             | `2`                    | 长成树之前的生长阶段数                                                                                                                        |
| `chance`     | 否   | 整数             | `7`                    | 每个随机刻有 1/N 的几率                                                                                                                       |
| `light`      | 否   | 0 到 15          | `9`                    | 所需的光照等级                                                                                                                                |
| `log`        | 否   | 方块名称         | `minecraft:oak_log`    | 树干方块                                                                                                                                      |
| `leaves`     | 否   | 方块名称         | `minecraft:oak_leaves` | 树叶方块                                                                                                                                      |
| `height`     | 否   | 整数             | `4`                    | 树干高度                                                                                                                                      |
| `vines`      | 否   | 布尔值           | `false`                | `true`：从树叶上垂下藤蔓。`false`：不垂下藤蔓                                                                                                 |
| `structure`  | 否   | `namespace:name` | 无                     | 长成这个模板，而不是生成的树                                                                                                                  |
| `structures` | 否   | 列表             | 无                     | 多个可长成的模板，每次生长时选其一。每个条目写作 `{ "structure": "namespace:name", "weight": 3 }`，或只写名称表示几率相等。会覆盖 `structure` |

**逐步生长的树。** 给树苗一个 `trees` 列表后，它不再一次性掉下整棵树。在完成自身的阶段后，它会开始长一棵树，每次长几格，直到你列出的最终形状。下面每个键都是可选的，没有 `trees` 时它们都不会被读取，树苗的行为与上面一样。有 `trees` 时，`structure` 与 `structures` 会被忽略，加载时日志会写一条警告。

```json
{
  "sapling": {
    "stages": 2,
    "chance": 5,
    "light": 9,
    "trees": [
      { "structure": "mypack:oak_tall", "weight": 3, "turns": ["none", "half"], "mirrors": ["none", "leftright"] },
      { "vanilla": "minecraft:birch_sapling", "weight": 1 },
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
    { "vanilla": "minecraft:dark_oak_sapling" },
    { "own": true, "inSteps": true }
  ]
}
```

| 字段               | 值                                       | 默认值                                                                                                             | 作用                                                                                                              |
| ------------------ | ---------------------------------------- | ------------------------------------------------------------------------------------------------------------------ | ----------------------------------------------------------------------------------------------------------------- |
| `structure`        | 模板的 `namespace:name`                  | 无                                                                                                                 | 最终形状是该模板，以树苗为中心放置（与上面的 `structure` 相同），然后绕其中心列镜像与旋转。树干必须站在该列上     |
| `turns`、`mirrors` | 列表，与印记的 `turns` 和 `mirrors` 相同 | 仅 `none`                                                                                                          | 树开始生长时选定一次。只有 `structure` 条目会读取它们；在其他条目中，它们会写一条警告日志                         |
| `vanilla`          | `minecraft:<name>_sapling`               | 无                                                                                                                 | 最终形状是原版该树苗在此处会长出的树，使用原版自己的几率和 2x2 规则。来自其他模组的 ID 是错误，该条目会被丢弃     |
| `own`              | `true`                                   | 无                                                                                                                 | 最终形状是匹配的树苗自己长出的树。你的方块使用它生成的树；原版树苗使用它自己的树，与 `vanilla` 相同               |
| `inSteps`          | 布尔值                                   | 对 `structure`、`vanilla` 为 `true`，`own` 用于原版或 RDPL 树苗时也为 `true`；`own` 用于其他模组的树苗时为 `false` | `true` 分步生长树。`false` 在树开始生长时整体放置该形状，因此模组的树会按照模组设计的样子生长，除非你选择启用分步 |
| `weight`           | 整数，1 或以上                           | `1`                                                                                                                | 它在选取中所占的份额                                                                                              |

## 容器

*方块与物品*

`<namespace>/blocks/*.json`、`<namespace>/items/*.json`

```json
{
  "type": "container",
  "material": "wood",
  "creativeTab": "mypack:tab",
  "container": {
    "rows": 6,
    "columns": 9,
    "lootTable": "minecraft:chests/simple_dungeon",
    "chestModel": true,
    "guiTexture": "mypack:textures/gui/crate.png",
    "guiWidth": 176,
    "guiHeight": 222
  },
  "variants": { "crate": { "hardness": 2.5 } }
}
```

`<namespace>/items/*.json`

```json
{
  "type": "container",
  "container": {
    "rows": 2,
    "columns": 9,
    "curioSlot": "belt"
  },
  "variants": { "pouch": { "maxSize": 1 } }
}
```

```json
{
  "container": { "rows": 3, "ender": true, "enderOwner": "team", "tooltip": true, "uses": 100, "wornOut": "break" }
}
```

| 设置              | 类型         | 默认值   | 作用                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| ----------------- | ------------ | -------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `rows`            | 整数         | `3`      | 槽位的行数，1 到 9                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `columns`         | 整数         | `9`      | 每行的槽位数，1 到 12                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `lootTable`       | 文本         | 空       | 第一次有任何东西接触其内容物时（玩家打开、漏斗、比较器或将其破坏）会向方块中投放的战利品表，与地牢箱子的填充方式完全一致。玩家自己放置的容器不会触发。留空则保持空容器                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `chestModel`      | 布尔值或文本 | `false`  | `true`：绘制为带有可开启盖子的箱子，使用原版箱子的贴图；像 `mypack:entity/chest/strongbox` 这样的纹理名称则改用你自己的箱子贴图表，放置的方块和物品都是如此。`false`：绘制为用你自己纹理绘制的普通方块。箱子模型方块还会像原版箱子一样将 `opaque` 默认为 `false`，这样光线不会在方块处被截断，箱子也不会被画得发暗                                                                                                                                                                                                                                                                                                    |
| `facing`          | 布尔值       | `false`  | `true`：放置的方块会将正面（模型的北面）朝向玩家。在 1.12.2 上，你的 blockstate 文件必须写出各个变体，例如 `"facing": {"north": {}, "east": {"y": 90}, "south": {"y": 180}, "west": {"y": 270}}`；在之后的版本上，由生成的 blockstate 旋转模型，你自己的 blockstate 文件也可以写 `facing`。结构旋转时它也会随之旋转。仅用于方块；用在物品上，或与 `chestModel`、`shulkerModel` 同用时，会输出错误信息                                                                                                                                                                                                                 |
| `shulkerModel`    | 布尔值或文本 | `false`  | `true`：绘制为潜影盒，盖子随开启而抬起并转动，使用原版潜影盒的开关音效和紫色原版图样；像 `minecraft:entity/shulker/shulker_red` 这样的纹理名称，或按原版排版的你自己的图集，则改用该纹理，放置的方块和物品都是如此。与原版潜影盒一样，箱子朝向所贴着的方块的那一面：放在地上时竖立，挂在天花板上时倒悬，贴墙时侧放。与 `chestModel` 一样，`opaque` 默认为 `false`。两者都设置时绘制为箱子并忽略 `shulkerModel`，同时输出一行错误信息说明。`false` 时按 `chestModel` 的设置绘制                                                                                                                                        |
| `guiTexture`      | 文本         | 空       | 界面所用的你自己的背景图片。留空则按行列所需的尺寸，用原版箱子界面拼出一个                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `guiWidth`        | 整数         | 无       | 界面的宽度，从该图片的左上角起，按 256 乘 256 的贴图表读取，使用 `guiTexture` 时必需                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `guiHeight`       | 整数         | 无       | 界面的高度，使用 `guiTexture` 时必需                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `keepContents`    | 布尔值       | `false`  | `true`：破坏方块时，它会作为一个物品掉落，并保留里面的全部内容，就像潜影盒一样；放置该物品后，内容会原样放回。无论用什么工具破坏，还是被爆炸摧毁，掉落的都是方块本身而不是 `drops` 列表，铁砧改的名字也会保留，且不可堆叠；创造模式玩家破坏空的方块时什么也不掉落。物品的提示框会显示里面装有几组物品。它不能放进其他由包定义的容器或随身携带的容器，漏斗也无法把它送进带有 `keepContents` 的方块，因此不会出现嵌套；原本已在里面的容器物品会在方块被破坏时掉出来。仅适用于方块。`false`：内容物照旧散落一地                                                                                                          |
| `ender`           | 布尔值       | `false`  | `true`：打开玩家自己的存储，代替容器自身的格子，就像末影箱一样。所有设置了 `ender` 的容器，无论是方块还是物品，无论是手持还是佩戴在 Curios 槽位中，打开的都是同一个存储，而每个玩家放入的东西只属于他自己，除非 `enderOwner` 指定了另一个存储。存储随世界保存，每个玩家在所有维度中各有一个，死亡后依然保留；最多容纳 108 格，容器显示前 `rows` × `columns` 格，因此较小的容器会把其余格子藏起来，但不会丢失。`lootTable` 和 `keepContents` 在此会被忽略，并输出一条错误日志说明；只有 `enderAutomation` 为 `true`，漏斗或管道才能向其中放入物品。`false`：容器保留自己的格子                                         |
| `enderAutomation` | 布尔值       | `false`  | 仅用于设置了 `ender` 的方块。`true`：漏斗、管道和比较器会使用放置该方块的玩家的存储，无论该玩家是否在线：它们向其中放入物品、取出物品，并读取其装满的程度，作用于前 `rows` × `columns` 格。打开该方块的人仍然只看到自己的存储。由非玩家放置的方块，或在旧版本中于设为 `true` 之前放置的方块，没有所有者，在被破坏并重新放置之前，都不会接受自动化操作。未设置 `ender` 时，它会被忽略并输出一条错误日志。`false`：漏斗、管道和比较器无法接触该存储                                                                                                                                                                     |
| `contentsLine`    | 布尔值       | `false`  | 仅适用于物品：`true` 会为物品添加一行提示，`Holds 3 stacks`，统计其中装有的组数，与带有 `keepContents` 的方块已有的做法一样。`false` 时物品上不显示这一行                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `enderChest`      | 布尔值       | `false`  | `true`：在设有 `ender`、最多 27 格、`enderOwner` 为 `player` 且没有 `enderAutomation` 的容器上，所有者在线时会打开其原版末影箱，代替玩家自己的存储。在其他任何容器上会记入日志并忽略。`false`：打开玩家自己的存储                                                                                                                                                                                                                                                                                                                                                                                                     |
| `enderOwner`      | 文本         | `player` | 在 `ender` 容器上，决定打开哪一份存储。`player`：打开者本人的存储。`team`：打开者所在队伍共享的一份存储。`placer`：放置该方块的玩家的存储，对所有人都相同。若没有队伍，或没有放置者（例如手持的物品），则打开打开者自己的存储。在没有 `ender` 的容器上会记入日志并忽略                                                                                                                                                                                                                                                                                                                                                |
| `tooltip`         | 布尔值       | `false`  | `true`：物品会获得关于该容器的灰色提示行，内容包括它打开的末影存储属于谁、它放置为或冲洗成什么、剩余次数，以及 Curios 槽位；每行仅在适用时显示。开启 `vanillaClients` 时，一行都不显示。`false`：不显示这些行                                                                                                                                                                                                                                                                                                                                                                                                         |
| `blacklist`       | 文本列表     | 无       | 不能放入的物品，写作物品 id，或 `#` 开头的物品标签。点击、潜行点击和漏斗都会拒绝它们。会保留内容的容器物品和潜影盒式物品本身就一直会被拒绝                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `uses`            | 整数         | `0`      | 对于携带的容器物品，表示它可以被打开的次数。每次打开消耗一次；达到上限后，它会留在物品栏中，并拒绝打开。进度条显示剩余次数。`0` 表示无限制。方块会忽略此设置，并输出一行错误信息                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `wornOut`         | 文本         | `keep`   | 随身携带的容器在 `uses` 用完时会怎样：`keep` 保留并拒绝打开，`break` 在最后一次打开时被用掉。末影存储中的内容永远不会丢失                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `washesTo`        | 文本         | 空       | 用该物品右键盛有水的炼药锅，它会变成这里写的物品 `modid:item`，并保留其中的内容、名称以及保存在其上的其他所有数据。与皮革护甲一样，炼药锅的水会减少一级，创造模式下也是如此。两件物品必须有相同的 `rows`、`columns` 和 `ender`，否则会输出一行错误信息，且不会清洗任何东西。潜行时跳过此操作。留空：炼药锅不做任何事                                                                                                                                                                                                                                                                                                  |
| `placesAs`        | 文本         | 空       | 潜行并用该物品右键点击方块，即可将其放置为此处指定的容器方块 `modid:block`，并保留其中的所有内容和名称，同时消耗该物品。堆叠自身的 meta 决定使用编号相同的方块变种。方块需要 `keepContents`（若为 `ender`，则物品也需要 `ender`），并且需要相同的 `rows` 和 `columns`，否则会输出错误信息，物品也无法放置。破坏该方块时，会以内容掉落本物品，代替方块自身的物品。物品的损耗（`uses`）会保留在放置的方块上，并随掉落的物品一同返回：每次打开方块消耗一次使用次数（创造模式不消耗），达到上限时按 `wornOut` 处理，其中 `break` 会移除方块且不掉落物品，只掉落其中存放的内容。不潜行时，物品照常打开。留空：物品无法放置 |
| `rename`          | 布尔值       | `false`  | `true`：物品的界面标题栏会出现一个小的 `Aa` 按钮。点击后打开文本界面；点击完成即可为物品命名（最多 35 个字符，与铁砧相同），并重新打开界面，标题中显示新名称；名称留空则清除。手持、佩戴在 Curios 槽位中或位于 `ender` 中的物品均可使用。客户端需要安装此模组，没有安装的客户端看不到该按钮。`false`：没有按钮                                                                                                                                                                                                                                                                                                        |
| `wornModel`       | 布尔值       | `false`  | `true` 且设置了 `curioSlot`：物品佩戴在 Curios 槽位中时，会以它自己的物品模型绘制在佩戴者的背后，对所有玩家可见，包括第三人称视角下的你自己。只绘制佩戴的第一件此类物品，佩戴者隐身时则什么都不绘制。客户端需要安装此模组，没有安装的客户端背后什么也看不到，其他内容也不变。`false`：不绘制任何东西                                                                                                                                                                                                                                                                                                                  |
| `curioSlot`       | 文本         | 空       | 仅用于物品：它可以佩戴的 Curios 槽位，`back`、`belt`、`body`、`charm`、`head`、`necklace`、`ring` 或其他模组添加的任何槽位。背包通常使用 `back`。未安装 Curios 时会被忽略，物品的其余功能照常工作。1.12.2 的键 `bauble` 会按此键读取，并采用 Baubles 的名称：`amulet` 变为 `necklace`，`ring` 提供两个戒指槽，`belt`、`head`、`body` 和 `charm` 保持原名，`trinket` 适用于以上所有槽位。其他任何名称都会让物品无法佩戴，并输出一条错误日志                                                                                                                                                                            |

放置的容器方块可以按变体改变大小。这里方块为 3×9，`big` 变体为 6×9，`wide` 变体为 3×12：

```json
{
  "container": { "rows": 3, "columns": 9 },
  "variants": {
    "small": {},
    "big": { "container": { "rows": 6 } },
    "wide": { "container": { "columns": 12 } }
  }
}
```

| 键        | 类型 | 默认值   | 作用                                                              |
| --------- | ---- | -------- | ----------------------------------------------------------------- |
| `rows`    | int  | 方块的值 | 放置时该变体的行数，1 到 9；超出的值会被截到此范围并输出一行错误  |
| `columns` | int  | 方块的值 | 放置时该变体的列数，1 到 12；超出的值会被截到此范围并输出一行错误 |

方块变体只能改变大小；其他键会被报告为未知。没有 `container` 的变体沿用方块的大小，没有 `container` 的方块会忽略它并输出一行错误。大小在容器被放置、打开、升级或由携带的物品放下时读取，因此携带容器的 `placesAs` 必须与方块的至少一个变体大小相同，并且只有大小相符的变体才会由该物品放置。如果变体比被升级的容器小，则拒绝升级到该变体。

**九行乘十二列是上限**，也是一个界面能容纳的最大值。资源包要求更大时会被裁到这个上限，并输出一条错误日志说明。关于最高的尺寸有一点提醒：九行的界面高 276 像素，而 1080 显示器在 GUI 缩放为 `auto` 时只有 270，因此顶部和底部各被裁掉三像素；缩放设为 3 时可完整显示。

**界面是绘制出来的，而不是随包附带的。** 九列及以内、六行及以内的容器直接使用原版箱子界面，看起来与该尺寸的箱子完全相同。更大的尺寸则在绘制时由同一张图片拼装而成：顶边、按需重复的一行槽位，以及带有玩家自身物品栏的底部，因此资源包可以要求原版界面未涵盖的尺寸，而无需附带自己的图片。`guiTexture` 会在资源包想要自己外观的地方覆盖以上所有内容，此时 `guiWidth` 和 `guiHeight` 必须说明它有多大，否则会改用绘制出的界面，并输出一条错误日志。

**方块的行为。** 它在存档和重新加载后保留其内容物，破坏时将其掉落，用比较器读取时按装满程度输出信号，并保留创建时的行数和列数，因此之后在资源包中修改它们，不会影响已在世界中的容器。容器物品或容器方块不能放进容器里。`chestModel` 还会赋予它箱子的开启音效和盖子动画；`chestModel` 为 `false` 时，方块像其他方块一样用自己的纹理绘制，因此板条箱、木桶或柜子都可以做。

**末影容器每个玩家只有一个存储。** 将已经装有物品的容器的 `ender` 设为 `true`，这些物品会留在原处：物品会将其隐藏，`ender` 为 `false` 时重新显示；方块则在被破坏时掉落它们。存储中的内容不会随物品一起移动，因此末影背包可以丢弃、丢失或交易，而其中的内容不会随之而去。没有 `enderAutomation` 时，漏斗仍然可以取出方块在 `ender` 设为 `true` 前所装的东西，比较器读取的是这些残留物，而不是存储。将 `enderAutomation` 设为 `true` 后，方块会记住放置它的玩家，漏斗或管道移动的一切都会进出该玩家的存储，也就是他的袋子和其他末影方块所打开的同一个存储。

**给箱子上色。** 箱子贴图表是普通纹理，因此像素图无需绘制任何像素就能为原版箱子重新着色：对它 `extends` 并给出 `tint`，再在 `chestModel` 中写这张图的名称。

```json
{
  "extends": "minecraft:textures/entity/chest/normal",
  "tint": {
    "from": "#241A12",
    "to": "#D8BC80"
  }
}
```

**容器物品是一个小袋**，即类型为 `container` 的物品，携带同样的 `container` 块，含 `rows` 和 `columns`；右键打开，并且在转手时仍保留其内容物。没有 `container` 对象时，它只有一行九格。给它 `curioSlot`，在安装了 Curios 的情况下，它会放入该槽位，并且可以用一个按键在不取下的情况下打开，默认是 `V`，可在控制设置中的 Resource Data Pack Loader 下重新绑定。已打开一个佩戴的容器时再次按下，会切换到你佩戴的下一个并循环，因此同时佩戴多个时都能打开。该按键只在有 Curios 时出现，而物品的其他一切（右键和它的物品栏）无论有没有 Curios 都能工作。小袋的可佩戴性会自动写入该槽位的 Curios 标签。

**战利品表在首次使用时填充**，而不是在方块放置时，这使它在结构中很有用：第一个打开它的人获得这次投放，而先接触它的漏斗或比较器同样会触发投放。同一张表也可以用于印记形状或村庄地块上的 `lootTable`，因此资源包可以通过世界生成放置这些容器，并以同样的方式为它们补充物品。

**任何物品都可以佩戴。** `curioSlot` 不只是容器的键，也是物品的键，所以戒指、项链或护身符不需要容器。物品会进入该 Curios 槽位，在槽位中期间，`wornEffects` 和 `wornAttributes` 会作用于佩戴者。1.12.2 的键 `bauble` 会按 `curioSlot` 读取。

```json
{
  "curioSlot": "ring",
  "wornEffects": [
    { "potion": "minecraft:speed", "amplifier": 1, "ambient": true }
  ],
  "wornAttributes": [
    { "attribute": "maxHealth", "amount": 10.0, "operation": 0 }
  ],
  "variants": { "ring": { "maxSize": 1 } }
}
```

`wornEffects` 中的每一项接受 `potion`、`amplifier`、`ambient` 和 `showParticles`，其中 `showParticles` 在这里为 `false`。它没有 `duration`：效果在物品佩戴期间持续维持，摘下后 1 到 2 秒内消失。`wornAttributes` 中的每一项接受 `attribute`、`amount` 和 `operation`，其中 `0` 为相加，`1` 为乘以基础值，`2` 为乘以总值，修改会随物品摘下而移除。没有 `uuid`：修改按物品命名，所以同时佩戴两件相同的物品时共用同一个修改，不会叠加。两者每秒读取一次，不会随玩家保存。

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
      { "fromBlock": "othermod:crate", "toBlock": "mypack:iron_chest[facing=north]", "contents": "slots", "linked": "half", "fewerSlots": "fit", "state": "named" },
      { "fromBlock": "mypack:big_barrel", "toBlock": "mypack:steel_barrel", "contents": "nbt" }
    ],
    "consume": true,
    "unopenedLoot": "refuse"
  },
  "variants": [ { "name": "iron_chest_kit" } ]
}
```

| 设置           | 类型     | 默认值   | 作用                                                                                                                                |
| -------------- | -------- | -------- | ----------------------------------------------------------------------------------------------------------------------------------- |
| `paths`        | 对象列表 | 无       | 此物品可以进行的改变，每项由一个 `fromBlock` 和一个 `toBlock` 组成。使用第一个 `fromBlock` 匹配的条目                               |
| `fromBlock`    | 文本     | 无       | 物品作用的容器方块                                                                                                                  |
| `fromItem`     | 文本     | 无       | 路径所作用的随身携带容器物品，写作物品 id，例如 `mypack:backpack`。与 `toItem` 一起使用，替代 `fromBlock` 和 `toBlock`              |
| `toItem`       | 文本     | 无       | 它变成的容器物品，写法相同。槽位数不能少于原容器                                                                                    |
| `toBlock`      | 文本     | 无       | 变成的容器方块。槽位数不能少于原容器                                                                                                |
| `consume`      | 布尔值   | `true`   | `true`：每次升级消耗一个物品。`false`：不消耗任何物品。创造模式的玩家不会消耗                                                       |
| `unopenedLoot` | 文本     | `refuse` | 如何处理战利品尚未投放的容器。`refuse` 会让玩家先打开它；`carry` 会把等待中的战利品表一并移过去，于是在较大的容器第一次被打开时投放 |

`paths` 中的每一项还可以设置下列内容，它们决定内容如何移动。

| 路径设置      | 类型     | 默认值      | 作用                                                                                                                                                                                                                                                                         |
| ------------- | -------- | ----------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `contents`    | 文本     | `container` | 路径移动什么。`container` 是此加载器两个容器之间的改变；`slots` 通过物品栏移动物品，因此适用于任何模组的任何存储方块；`nbt` 原样保留方块实体保存的数据，适用于保存方式相同的两个方块。`toBlock` 的槽位规则对 `container` 生效，对 `slots` 也生效，除非 `fewerSlots` 为 `fit` |
| `linked`      | 文本     | `refuse`    | 在 `slots` 路径上，如何处理双箱或与另一个方块共用存储的方块。`refuse` 会拒绝；`half` 只升级被点击的那个方块。`nbt` 路径总是拒绝                                                                                                                                              |
| `fewerSlots`  | 文本     | `refuse`    | 在 `slots` 路径上，是否允许槽位比旧方块所显示的更少的目标。`refuse` 会拒绝；`fit` 把物品放进现有的槽位，如果放不下仍会拒绝                                                                                                                                                   |
| `strict`      | 布尔值   | `true`      | `true`：在 `slots` 路径上，拒绝无法精确移动的内容：流体（包括方块仅保存在数据中的燃料），以及槽位显示的物品与其保存的物品不一致的方块。`false`：移动槽位所显示的内容                                                                                                         |
| `state`       | 文本     | `carry`     | 在 `slots` 或 `nbt` 路径上，新方块的状态。`carry` 在新方块拥有对应属性时保留旧方块的朝向、轴、旋转和含水状态；`named` 使用 `toBlock` 中写明的状态，名称后的方括号即其属性，如 `mypack:iron_chest[facing=north]`。带方括号的 `toBlock` 总是按所写的使用                       |
| `advancement` | 文本     | 空          | 玩家使用此路径必须已获得的进度。未获得时，动作栏会给出提示，并保留物品                                                                                                                                                                                                       |
| `gate`        | 闸门名称 | 空          | 玩家使用此路径时必须打开的[闸门](06-the-world-1.md#闸门)。闸门关闭时会拒绝玩家使用此路径，并保留物品                                                                                                                                                                         |

**保留的内容。** 每个物品都留在原来的槽位编号中，朝向、自定义名称和锁也一同保留。列数更多的目标会以不同的排列显示同样的物品，因为槽位按从左到右、从上到下计数。对已有内容的容器，目标上设置的战利品表会被忽略。路径只按方块 ID 匹配，不看元数据。目标方块采用默认状态，并复制朝向。

**如何手持。** 将物品拿在主手，右键点击容器。副手中的物品只有在潜行且主手为空时才有效。在冒险模式下会打开容器界面，套件保留，不会互换。

**何时拒绝。** 物品会保留，并由动作栏说明原因：容器不对、目标更小、有别人正打开着它、战利品尚未投放，或是玩家无权改动的位置。原版箱子和其他模组的存储照常打开。

**其他存储。** `slots` 路径通过物品栏取出物品，再放入新方块，所以旧方块可以是原版箱子、木桶或其他模组的存储，新方块也一样。`nbt` 路径把保存的数据原样带过去。这只在保存方式相同的两个方块之间才安全，因此升级会先试一下新方块，如果它留不住所给的内容就会拒绝。在某条路径上不起作用的键会写进日志：`container` 路径上的 `linked`、`fewerSlots`、`strict` 和 `state`，`nbt` 路径上的 `linked` 和 `fewerSlots`。

**玩家会看到什么。** 拒绝会显示在动作栏，物品会保留：“有人正在使用该容器”“两个方块共用此存储空间”（用于没有 `linked: half` 的双箱）和“里面有无法移动的物品”。最后一条用于严格路径遇到流体、方块里的内容无法全部取出或放回，以及目标装不下原有内容的情况。战利品尚未投放的容器在任何路径上都会被拒绝，除非 `unopenedLoot` 为 `carry`。带走等待中的战利品表，要求目标同样保存战利品表，并且在 `slots` 路径上，该方块里还不能有物品。

**日志会说什么。** 加载物品时，日志会指出永远无法生效的路径：不是容器的 `fromBlock` 或 `toBlock`（在 `container` 路径上）、变成自身的方块、槽位更少的 `toBlock`（在此加载器自己的容器之间）、不保存任何内容的方块、由两个方块组成因而永远无法生效的方块，以及未知的方块（该条目会被跳过）。没有 `fromBlock` 或没有 `toBlock` 的路径会被跳过。

## Curios 槽位类型

*物品*

`<namespace>/curioslots/*.json`

```json
{
  "size": 2,
  "order": 5,
  "icon": "mypack:slot/gem",
  "cosmetic": true,
  "dropRule": "ALWAYS_KEEP",
  "renderToggle": true,
  "entities": ["minecraft:player"]
}
```

这里的文件会添加一种 Curios 槽位类型，或改写 Curios 已有的类型，物品在 `curioSlot` 中写它的名称。文件名就是槽位的 id，所以 `gem.json` 就是 `gem` 槽位。玩家看到的名称来自 lang 键 `curios.identifier.gem`，空槽图标是 `assets/<namespace>/textures/slot/<name>.png` 处的纹理。1.12.2 版本没有这个文件夹，因为 Baubles 的槽位是固定的。

| 键             | 必需 | 值                                                 | 默认值             | 作用                                                      |
| -------------- | ---- | -------------------------------------------------- | ------------------ | --------------------------------------------------------- |
| `size`         | 否   | 整数                                               | `1`                | 槽位有多少格                                              |
| `order`        | 否   | 整数                                               | Curios 自带值      | 槽位在 Curios 界面中的位置，数值小的在前                  |
| `icon`         | 否   | `namespace:name`                                   | 无                 | 空格图标，取自该命名空间的 `textures/slot/<name>.png`     |
| `cosmetic`     | 否   | 布尔值                                             | `false`            | `true`：为槽位的每一格添加一个外观格。`false`：不添加     |
| `dropRule`     | 否   | `DEFAULT`, `ALWAYS_DROP`, `ALWAYS_KEEP`, `DESTROY` | Curios 自带值      | 佩戴者死亡时其中的物品如何处理                            |
| `renderToggle` | 否   | 布尔值                                             | Curios 自带值      | `true`：槽位带有隐藏所佩戴物品的按钮。`false`：没有该按钮 |
| `entities`     | 否   | 实体 id 列表                                       | `minecraft:player` | 哪些实体获得该槽位                                        |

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
    "sound": "minecraft:block.note_block.bell",
    "resonateSound": "minecraft:block.note_block.chime"
  },
  "variants": { "village_bell": { "hardness": 5.0, "resistance": 30 } }
}
```

以及它的方块状态 `assets/mypack/blockstates/village_bell.json`，以 `attachment` 和 `facing` 为键：

```json
{
  "variants": {
    "attachment=floor,facing=north": { "model": "mypack:block/village_bell_floor" },
    "attachment=floor,facing=east": { "model": "mypack:block/village_bell_floor", "y": 90 },
    "attachment=floor,facing=south": { "model": "mypack:block/village_bell_floor", "y": 180 },
    "attachment=floor,facing=west": { "model": "mypack:block/village_bell_floor", "y": 270 },
    "attachment=ceiling,facing=north": { "model": "mypack:block/village_bell_ceiling" },
    "attachment=ceiling,facing=east": { "model": "mypack:block/village_bell_ceiling", "y": 90 },
    "attachment=ceiling,facing=south": { "model": "mypack:block/village_bell_ceiling", "y": 180 },
    "attachment=ceiling,facing=west": { "model": "mypack:block/village_bell_ceiling", "y": 270 },
    "attachment=single_wall,facing=east": { "model": "mypack:block/village_bell_wall" },
    "attachment=single_wall,facing=south": { "model": "mypack:block/village_bell_wall", "y": 90 },
    "attachment=single_wall,facing=west": { "model": "mypack:block/village_bell_wall", "y": 180 },
    "attachment=single_wall,facing=north": { "model": "mypack:block/village_bell_wall", "y": 270 },
    "attachment=double_wall,facing=east": { "model": "mypack:block/village_bell_between_walls" },
    "attachment=double_wall,facing=south": { "model": "mypack:block/village_bell_between_walls", "y": 90 },
    "attachment=double_wall,facing=west": { "model": "mypack:block/village_bell_between_walls", "y": 180 },
    "attachment=double_wall,facing=north": { "model": "mypack:block/village_bell_between_walls", "y": 270 }
  }
}
```

| 设置            | 类型     | 默认值                             | 作用                                                                                                                |
| --------------- | -------- | ---------------------------------- | ------------------------------------------------------------------------------------------------------------------- |
| `swing`         | 布尔值   | `true`                             | `true`：用单独的模型文件绘制摆动的部分，并在钟响时让它摆动。`false`：完全用方块状态中的模型绘制整只钟，没有任何动画 |
| `sound`         | 音效名称 | `minecraft:block.note_block.bell`  | 钟响时播放。留空则无声                                                                                              |
| `resonateSound` | 音效名称 | `minecraft:block.note_block.chime` | 因附近有袭击者而共鸣时播放。留空则共鸣无声                                                                          |

**它的悬挂方式与游戏自带的钟相同。** 放在方块顶部时立在地面上，朝向你面对的方向；放在方块下方时挂在天花板上；靠着墙放置时挂在那面墙上，而当对侧也是实心方块时则挂在两面墙之间。支撑它的方块消失时它会掉落，而两面墙之间的钟在其中一面墙消失后会变成单墙钟。四种形态的碰撞箱都遵循原版，因此不读取 `bounds`。

**什么能敲响它。** 使用钟体的侧面，位于横梁下方：地面钟是其横梁所跨的两个面，墙钟是紧贴墙的两个侧面，天花板钟则是任意一侧。顶部、底部和钟体以上的任何位置都没有效果。红石信号在接通的瞬间敲响一次，箭、雪球或任何其他投射物击中手能够碰到的一侧时也会敲响。钟体会从被击中的一侧摆开，持续两秒半；红石则让它沿钟所朝的方向摆动。

**敲钟的效果。** 32 格内的村民听到后会跑回家躲藏十五秒，与游戏自带的钟让它们躲藏的方式一样。当 32 格内有袭击者时，钟会在敲响后四分之一秒共鸣，两秒后 48 格内的每个袭击者会发光三秒，并在钟旁各自所站的一侧产生彩色粒子。袭击者包括[袭击](08-game-modes.md#袭击)派出的一切，以及游戏自带的灾厄村民和女巫。这种类型的钟对每场袭击来说都是村庄钟：每一波到来时它都会响，无需在该袭击的 `bell` 中指名。

**模型。** 钟以 `attachment` 和 `facing` 为键，共十六种状态，`powered` 不在键中。`swing` 为 `true` 时，这些模型只绘制框架，而摆动部分是单独的模型文件 `<namespace>:block/<name>_body`：模组按该路径加载它并由渲染器绘制，因此这个名称不是你能选的，也不会出现在方块状态中。它建模在钟体所处的方块空间中，并绕着向内半格、向上四分之三格的点倾斜，与原版相同。`swing` 设为 `false` 时没有钟体模型，十六个框架模型绘制完整的钟。为手持而写的物品模型把框架和钟体一起绘制，所以钟在手中显示为完整的；若想以别的方式绘制，请附带 `models/item/<name>.json`。

**摆动由客户端绘制。** 敲钟以方块事件的形式传达给玩家，因此专用服务器会让每个装有本模组的玩家看到钟摆动，而没有本模组的玩家只会听到钟声。音效、共鸣和发光都发生在服务端。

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
    "deny": ["minecraft:the_nether"],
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
  "variants": { "portway": { "hardness": 5.0, "resistance": 30 } }
}
```

| 设置               | 类型         | 默认值                            | 作用                                                                                                                                                                                                                                                                                                                                                                                                                           |
| ------------------ | ------------ | --------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `activateSound`    | 音效名称     | `minecraft:block.beacon.activate` | 玩家把它加入列表时，在传送通道处播放。留空则不播放                                                                                                                                                                                                                                                                                                                                                                             |
| `travelSound`      | 音效名称     | `minecraft:block.portal.travel`   | 玩家传送时，在两端播放。留空则不播放                                                                                                                                                                                                                                                                                                                                                                                           |
| `names`            | 文本列表     | 空                                | 已放置传送通道的名称。每个传送通道按自己的位置从列表中取一个名称，每次都相同，除非它以别的方式命名。列表只有一项时，所有传送通道同名                                                                                                                                                                                                                                                                                           |
| `allow`            | 维度 ID 列表 | 空                                | 此传送通道仅在这些维度中生效，并只列出这些维度的传送通道。留空表示允许所有维度                                                                                                                                                                                                                                                                                                                                                 |
| `deny`             | 维度 ID 列表 | 空                                | 此传送通道在这些维度中不生效，也不列出这些维度的传送通道。优先于 `allow`                                                                                                                                                                                                                                                                                                                                                       |
| `crossDimension`   | 真或假       | `true`                            | `true`：菜单列出每个维度的传送通道。`false`：菜单只列出同一维度的传送通道                                                                                                                                                                                                                                                                                                                                                      |
| `gate`             | 闸门名称     | 空                                | 玩家激活此传送通道、打开它的菜单并前往它，需要先打开的[闸门](06-the-world-1.md#闸门)。闸门未打开时，站点显示为已锁定。给同一网络的所有传送通道指定同一个闸门，就能把整个网络一起锁上。留空表示不需要                                                                                                                                                                                                                           |
| `network`          | 文本         | 空                                | 此传送通道所属的组。传送通道只列出并只能前往自己网络中的传送通道，其余的菜单不会列出。留空表示共用的默认网络                                                                                                                                                                                                                                                                                                                   |
| `global`           | 真、假或文本 | `false`                           | 设为 `true` 时，每位玩家无需激活就能在菜单中看到此传送通道。设为 `"toggle"` 时，它保留自己的 `scope`，放置者或管理员可以在菜单中把它切换为全局，再切换回来，参见切换范围。否则玩家只能看到自己激活过的                                                                                                                                                                                                                         |
| `scope`            | 文本         | `player`                          | 决定谁共享站点：`player` 每位玩家各有一份列表，`team` 让队伍全员共享任一成员激活的站点（队伍指数据包 `<namespace>/teams` 文件夹中的一方；玩家可通过列在该方的 `players` 中、使用 `/rdplserver team join <名称>`（该方将 `joinable` 设为 false 时除外）、单独使用 `/rdplserver team join` 加入 `balance` 中人数最少的一方，或经 `picks` 抽取加入，见 [队伍](08-game-modes.md#谁会加入)），`global` 同上。没有队伍时使用个人列表 |
| `tall`             | 真或假       | `false`                           | `true`：像门一样高两格。`false`：一格高。见[高度与朝向](#高度与朝向)                                                                                                                                                                                                                                                                                                                                                           |
| `facing`           | 真或假       | `false`                           | `true`：朝向放置它的玩家，到达的旅行者出现在它朝向的那一侧。`false`：到达的旅行者从任意空闲的一侧出现。见[高度与朝向](#高度与朝向)                                                                                                                                                                                                                                                                                             |
| `activateParticle` | 粒子名称     | 空                                | 玩家把它加入列表时，在传送通道处显示的粒子，例如 `minecraft:portal`。留空则不显示                                                                                                                                                                                                                                                                                                                                              |
| `travelParticle`   | 粒子名称     | 空                                | 在玩家出发处和到达处显示的粒子。留空则不显示                                                                                                                                                                                                                                                                                                                                                                                   |
| `carry`            | 对象         | 无                                | 随玩家一同前往的东西。见[随行](#随行)                                                                                                                                                                                                                                                                                                                                                                                          |
| `cost`             | 对象         | 免费                              | 一次传送的费用，见下方表格                                                                                                                                                                                                                                                                                                                                                                                                     |
| `menu`             | 对象         | 见[菜单](#菜单)                   | 传送菜单的初始排序方式和按钮图标，见下方的菜单表格                                                                                                                                                                                                                                                                                                                                                                             |

### 费用

```json
{
  "cost": {
    "xp": { "amount": 1, "perBlocks": 250, "dimension": 3, "max": 5 },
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

| 键          | 类型     | 默认值  | 作用                                                                              |
| ----------- | -------- | ------- | --------------------------------------------------------------------------------- |
| `amount`    | 整数     | `0`     | 每次传送的固定费用                                                                |
| `perBlocks` | 整数     | `0`     | 距离每满（含不足）`perBlocks` 格就加 1。`0` 表示不加。跨维度传送的距离按 `0` 计算 |
| `dimension` | 整数     | `0`     | 传送跨越维度时加上                                                                |
| `max`       | 整数     | `0`     | 该部分的最高费用。`0` 表示不设上限                                                |
| `points`    | 真或假   | `false` | 仅用于 `xp`。`true`：按经验点数而不是等级计价。`false`：按等级计价                |
| `id`        | 物品名称 | 空      | 仅用于 `item`。用来支付的物品的注册名                                             |

**冷却。** 冷却从玩家到达时开始。它以允许下一次传送的游戏时刻保存在玩家身上，因此重启后依然有效，每个站点的提示框会显示剩余秒数。`/rdplserver portway cooldown` 可以设置或清除它。

### 使用传送通道

**使用。** 右键点击传送通道，会把这个站点（维度和位置）加入该玩家自己的列表。列表保存在玩家身上。已经记录过的站点会有提示。随后打开传送菜单。尚未打开该传送通道 `gate` 的玩家，或身处传送通道所排除维度中的玩家，会收到提示，菜单不会打开。

**切换范围。** 对于 `"global": "toggle"` 的传送通道，菜单底部的范围按钮会让这一个传送通道在自己的 `scope`（`player` 或 `team`）与全局之间切换。只有放置它的玩家和管理员能看到这个按钮；没有玩家放置的传送通道（例如世界生成、结构模板或 `/setblock` 生成的）只对管理员生效。服务器会检查每一次点击。切换免费，没有冷却。列表保留已经学到的内容，既不复制也不清空，切回时会把该传送通道从全局列表中移除。`allow`、`deny` 和 `crossDimension` 限制、`network`、闸门和费用照旧适用于该站点。这个选择保存在传送通道的方块实体中，不随掉落的物品带走。在传送通道物品上，以及 `scope` 已经是 `global` 的传送通道上，`"toggle"` 会被忽略并给出警告。

### 站点名称

**名称。** 传送通道会显示它拥有的第一项：自己的名称、`names` 中的名称，或者它的维度和位置。它在放置前物品曾在铁砧上改名，或者结构模板或 `/setblock` 给它的方块实体写入了字符串 `Name` 时，才有自己的名称。取自 `names` 的名称从不保存，所以修改列表会让已放置的传送通道改名。没有改名界面。

**占位符与同名站点。** `names` 中的名称可以包含 `{biome}`，它会变成传送通道所在生物群系的名称，例如 `Dark Forest`。玩家菜单中两个站点同名时，每个名称后面会附上各自的位置，例如 `北门 (12, 64, -30)`，维度不同时还会附上维度。

### 菜单

**菜单。** 列出该玩家的站点：自己的、全局的和团队的站点合并为一个列表，按玩家用排序按钮选定的顺序排列：按距离（当前维度在前，由近到远，然后其他维度按 ID）、按名称从 A 到 Z（没有名称的站点排在最后，按位置）或按最新发现（在此版本之前发现的站点排在最后）。被 `allow`、`deny` 或 `crossDimension` 排除的站点不会出现，属于其他 `network` 的站点也不会出现。其 `gate` 或其维度被玩家尚未打开的[闸门](06-the-world-1.md#闸门)封住的站点，会显示为标有已锁定的屏障，选择它会给出拒绝提示。每个站点的提示框会列出这次传送对该玩家的费用和剩余的冷却秒数。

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
  "variants": { "portway": { "hardness": 5.0 } }
}
```

`tall` 会让传送通道像门一样高两格。放置时上方需要有空间，上下两半会一起放下，破坏任意一半都会同时移除两半，并只掉落一个传送通道。站点是下半部分，使用上半部分与使用下半部分相同。`facing` 会让它朝向放置它的玩家，随结构模板旋转和镜像，到达的旅行者出现在它朝向的那一侧，并面朝同一个方向。

方块状态按 `facing`（`north`、`east`、`south`、`west`，有朝向时）和 `half`（`lower`、`upper`，高的传送通道时）取值，按此顺序用逗号分隔，例如 `facing=north,half=lower`。资源包没有提供方块状态时，RDPL 会代为生成。结构模板会像门一样保存高传送通道的两半。如果资源包为高传送通道自带方块状态，就还要为物品提供 `models/item/<name>.json`，因为 RDPL 不会从资源包的方块状态推导物品模型。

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

| 键        | 类型   | 默认值  | 作用                                                                            |
| --------- | ------ | ------- | ------------------------------------------------------------------------------- |
| `consume` | 真或假 | `false` | `true`：玩家到达后消耗一个该物品。创造模式不会消耗。`false`：该物品保留         |
| `bind`    | 真或假 | `false` | `true`：物品绑定到某一个传送通道，而不是打开菜单。`false`：使用该物品会打开菜单 |

`portway` 对象也接受传送通道方块中适用于一次传送的键：`network`、`crossDimension`、`allow`、`deny`、`gate`、`cost`、`menu`、`carry`、`travelSound` 和 `travelParticle`。没有 `bind` 时，使用该物品会打开列出其网络所有站点的菜单。由于玩家不在任何传送通道旁，不会有“此处”的标记，距离从玩家算起。物品离开那只手时菜单会关闭。有 `bind` 时，潜行使用该物品点击其网络中玩家已知的传送通道，或点击玩家已打开其 `gate` 的全局传送通道，就会绑定，提示框会显示它的名称。之后在空中使用该物品，会经过菜单所做的全部检查，然后前往已绑定的传送通道。未绑定的物品会提示这一点。如果已绑定的传送通道不存在了，绑定会被清除，该站点也会被遗忘。

## 模型、方块状态与纹理

*方块与物品*

定义一个方块或物品就是注册它。它*看起来*如何则由一组资源文件决定，这些文件放在与游戏相同的文件夹中，格式也与游戏相同，位于你自己的命名空间之下，而在这个版本上，其中大部分都会自动为你写好。

```
assets/mypack/textures/block/ruby_ore.png
assets/mypack/textures/item/ruby.png
assets/mypack/lang/en_us.json
```

**附带一张纹理，其余的都会生成。** 对于资源包没有附带方块状态的每个方块，模组会写出该类型所需的方块状态和模型，指向 `textures/block/<name>.png`，其中 `<name>` 是变种的键；对于没有 `models/item/<name>.json` 的每个物品，则生成指向 `textures/item/<name>.png` 的物品模型。既没有纹理也没有自己模型的方块会借用 `modelBlock` 的外观，默认是石头，因此永远不会渲染成紫黑色方块。附带你自己的 `blockstates/<name>.json`，模组就不会为该方块生成任何东西而使用你的；`models/item/<name>.json` 同理。

| 类型                                                          | 它查找的纹理文件                                                                  | 生成自                                                                                                                                                                                                           |
| ------------------------------------------------------------- | --------------------------------------------------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `basic`、`ore`、`falling`、`portway`                          | `<name>`，资源包附带时，顶面和底面使用 `<name>_top` 和 `<name>_bottom`            | `cube_all`，或存在顶部或底部纹理时的 `cube_bottom_top`                                                                                                                                                           |
| `flower`、`sapling`、`cane`、`leaves`、不带箱子的 `container` | `<name>`                                                                          | `cube_all`、`cross` 或 `leaves`                                                                                                                                                                                  |
| `log`, `pillar`                                               | 侧面用 `<name>`，两端用 `<name>_top`                                              | `cube_column`                                                                                                                                                                                                    |
| `carpet`                                                      | `<name>`                                                                          | 游戏原版的 `carpet`，纹理使用 `wool`，永远不是完整方块                                                                                                                                                           |
| `slab`                                                        | `<name>`                                                                          | `slab`、`slab_top` 和一个 `cube_all` 的双层                                                                                                                                                                      |
| `stairs`                                                      | `<name>`                                                                          | `stairs`、`inner_stairs`、`outer_stairs`，全部四十种状态都写出                                                                                                                                                   |
| `fence`                                                       | `<name>`                                                                          | 以 multipart 形式的 `fence_post` 和 `fence_side`，以及手持用的 `fence_inventory`                                                                                                                                 |
| `wall`                                                        | `<name>`                                                                          | 以 multipart 形式的墙柱和墙侧模板，以及手持用的 `wall_inventory`                                                                                                                                                 |
| `pane`                                                        | 玻璃板用 `<name>`，边缘用 `<name>_top`                                            | 以 multipart 形式的五个玻璃板模板                                                                                                                                                                                |
| `door`                                                        | `<name>_top` 和 `<name>_bottom`，或用 `<name>` 同时表示两者                       | 八个门模型及其三十二种状态                                                                                                                                                                                       |
| `trapdoor`                                                    | `<name>`                                                                          | 三个可定向的活板门模型                                                                                                                                                                                           |
| `fence_gate`                                                  | `<name>`                                                                          | 四个栅栏门模型，关闭与开启，贴墙与不贴墙                                                                                                                                                                         |
| `ladder`、`vine`、`torch`                                     | `<name>`                                                                          | 游戏自带的各自模板                                                                                                                                                                                               |
| `bell`                                                        | `<name>`                                                                          | 游戏自带的钟框架，分别为 `<name>_floor`、`<name>_ceiling`、`<name>_wall` 和 `<name>_between_walls`，模组的 `pack_bell_body` 作为 `<name>_body`，以及覆盖这些模型的十六个 `attachment` 和 `facing` 状态的方块状态 |
| `crop`                                                        | `<name>_stage0` 直到 `<name>_stage<maxAge>`，或用 `<name>` 表示全部               | 每个阶段一个 `crop` 模型，`age=0` 到 `7` 映射到它们                                                                                                                                                              |
| 带 `tall` 的 `crop`                                           | 每个部件为 `<name>_part<n>_stage0` 直到 `<name>_part<n>_stage7`，或基础方块的纹理 | 每个部件方块上每个年龄一个 `crop` 模型，`age=0` 到 `7` 映射到它们                                                                                                                                                |
| 带 `tall` 的 `flower`                                         | `<name>_part<n>`，或基础方块的纹理                                                | 每个部件方块上一个 `cross` 模型                                                                                                                                                                                  |
| `portal`                                                      | `<name>`，或下界传送门的纹理                                                      | 对于 `fullCube` 方块（如 1.12.2 中的传送门方块）为 `cube_all`；对于不是的（例如某个维度的框架传送门），则是每个轴一个的三个传送门半砖                                                                            |
| `banner`                                                      | 它自己的贴图表，见[旗帜](#旗帜)                                                   | 游戏的旗帜模型                                                                                                                                                                                                   |
| 带有 `chestModel` 的 `container`                              | `chestModel` 中指定的箱子贴图表                                                   | 模组的 `pack_chest` 模型                                                                                                                                                                                         |

所有纹理都在 `textures/block/` 下查找，名称就是变种的键，因此注册为 `ruby_ore` 的方块需要 `textures/block/ruby_ore.png`，其他什么都不用写。物品以平面形式绘制的方块，即门、梯子、火把、树苗、花、甘蔗类（`cane`）、藤蔓或玻璃板，手持时在 `textures/item/<name>.png` 存在时使用它，不存在时使用其方块纹理。

**物品**使用 `textures/item/<name>.png` 和生成的 `item/generated` 模型，工具则使用 `item/handheld`。附带 `models/item/<name>.json` 可以用别的方式绘制。

**流体**完全不需要模型；会根据 `still` 和 `flow` 纹理生成一个。

**有多个变种的方块就是多个方块。** `variants` 下的每个键都单独注册，因此各自有自己的方块状态、模型和纹理，并以该键命名。没有携带 `blocks` 属性的共享方块状态，方块状态中也无需说明它是哪个变种：`blockstates/ruby_ore.json` 属于红宝石矿石，`blockstates/deep_ruby_ore.json` 属于深层的那个。

### 编写你自己的内容

*模型、方块状态与纹理*

所有生成的内容都可以替换。资源包附带的方块状态原样使用，采用游戏自己的格式：以方块属性为键的原版 `variants`，或 `multipart`。属性是游戏对每种类型自带的：原木用 `axis`，半砖用 `type`，楼梯用 `facing`、`half` 和 `shape`，门用 `facing`、`half`、`hinge` 和 `open`，活板门用 `facing`、`half` 和 `open`，栅栏门用 `facing`、`in_wall` 和 `open`，作物和甘蔗类（`cane`）用 `age`，树苗用 `stage`，栅栏或玻璃板用 `north`、`east`、`south`、`west`，墙和藤蔓则再加 `up`，立式旗帜用 `rotation`，墙上的旗帜用 `facing`，传送门用 `axis`，portway 上设置了 `facing` 的用 `facing`，设置了 `tall` 的用 `half`，钟用 `attachment` 和 `facing`，其 `powered` 不在键中。`basic`、`ore`、`falling`、`leaves`、`flower` 或 `container` 方块，或两者都不设置的 portway，只有一种状态，键为 `""`。

模型应指向接受纹理的父模型，而不是已完成的原版模型：`cube_all` 接受 `all`；`cube_column` 接受 `end` 和 `side`；`cross` 接受 `cross`；楼梯的父模型接受 `bottom`、`top` 和 `side`；`fence_post` 和 `fence_side` 接受 `texture`；`template_wall_post` 和 `template_wall_side` 接受 `wall`；玻璃板模板接受 `pane` 和 `edge`；门的父模型接受 `top` 和 `bottom`；`template_orientable_trapdoor_*` 和 `template_fence_gate*` 接受 `texture`；`template_torch` 接受 `torch`；`crop` 接受 `crop`；`vine` 和 `ladder` 接受以各自名称命名的纹理。指向已完成的原版模型（例如 `oak_door_bottom_left`）的模型会连带继承原版的纹理，无论方块状态怎么写。

### 旗帜

*模型、方块状态与纹理*

旗帜是唯一一种方块的形状与模型的形状分道扬镳的类型，因此值得完整说明。

**它会注册两个方块。** 一个定义会给你以自己名称命名的立式旗帜，以及名为 `<name>_wall` 的第二个方块用于悬挂的旗帜。两者都需要方块状态；只有立式的会得到物品，由该物品决定放置两者中的哪一个：点击方块顶部时放立式的，点击侧面时放墙式的。你永远不会直接放置墙式方块，它也不需要自己的物品。

**立式旗帜以十六分之一圈转动。** 它的属性是 `rotation`，从 `0` 到 `15`，因为旗帜是按十六分之一圈而不是四分之一圈转动的。方块状态自带的 `y` 只接受 0、90、180 和 270，因此每个 `rotation` 都指向一个自己的小模型，该模型以你的旗帜模型为父模型，并用 `transform` 转动它：

```json
{
  "variants": {
    "rotation=0": { "model": "mypack:block/my_banner_rotation_0" },
    "rotation=1": { "model": "mypack:block/my_banner_rotation_1" }
  }
}
```

```json
{
  "parent": "mypack:block/my_banner",
  "transform": { "rotation": { "y": -22.5 }, "origin": "center" }
}
```

……依此类推直到 `15`，每个都再多转 `-22.5` 度。符号与游戏自带的旗帜一致，它们按 `rotation` 的负值转动。请把模型建成朝南，因为玩家面朝南放置的旗帜最终就朝向那里。墙式方块是普通的方块状态，有常规的四个 `facing` 条目，分别为 0、90、180 和 270，因为它没有任何小数的部分。转换 1.12.2 资源包时，其 Forge 方块状态正是被转换成这种形式。

**模型几乎有两个方块高。** 旗帜在放置和碰撞上只占一个方块，但绘制时远远超出这个范围，止于自身方块顶部的模型会显得发育不良。原版的比例（以十六分之一方块为单位）值得原样照抄：

| 部分     | 起     | 止      |
| -------- | ------ | ------- |
| 旗杆     | `0`    | `28`    |
| 横杆     | `28`   | `29.33` |
| 布面     | `2.67` | `29.33` |
| 布面宽度 | `1.33` | `14.67` |
| 墙上布面 | `-13`  | `13.67` |

因此立式旗帜高达 `29.33`，差不多两个方块，而墙上的旗帜会垂到承托它的方块*下方*十三个十六分之一处。模型元素可以从 `-16` 延伸到 `32`，所以两者都放得下。墙式没有旗杆和横杆，只有布面。

**布面的高度是宽度的两倍，你的纹理也必须如此。** 那个面是 `13.33` 乘 `26.67`。把方形纹理映射上去，图案会被压成一半高度。方块纹理本身不能做成高度为宽度两倍，因为任何非方形的纹理都会被当作动画读取，所以绕开的办法是用一张更大的方形贴图表，把布面放在其中一部分：一个 32×32 的文件，将布面放在一个 16×32 的区域里，以 `"uv": [0, 0, 8, 16]` 寻址，旗杆和横杆的条带放在旁边的空位中。无论文件分辨率如何，UV 坐标始终是 0 到 16，因此同样的数字在任何尺寸下都适用。

**它的物品需要一个自己的模型。** 继承了这么高的模型的物品，在通常的方块缩放下会冲出它的物品栏格子，因此请在 `models/item/<name>.json` 中给出自己的 `display` 块，把缩放调小，并把整体平移回框内。

**没有方块状态时，它从贴图表绘制。** 资源包没有为某个旗帜附带方块状态时，会得到一个生成的方块状态，游戏的旗帜渲染器会按原版旗帜的形状，从 `textures/entity/banner/<name>.png` 的贴图表绘制它，布局与原版旗帜一致。这是此版本新增的功能；立式和墙式方块各自由自己的方块状态决定。

**它上面没有颜色和图案。** 资源包旗帜不像原版旗帜那样带有图层列表。设计就是纹理，就像门的外观就是它的纹理一样，一个定义就是一面旗帜。给它染色并在上面叠加图案，是资源包做不到的。

**它使用你给定的 `material`。** 石质旗帜像它自称的石头一样，用镐开采。

### 以像素图编写的纹理

*模型、方块状态与纹理*

纹理可以是 JSON 文件而不是 PNG。把它放在 PNG 本应在的位置，并在整个名称后加上 `.json`，这样 `textures/block/panel.png.json` 就能响应对 `textures/block/panel.png` 的所有请求。其他一切都不变：模型照旧指向 `mypack:block/panel`，图集、mipmap 和动画 `.mcmeta` 都能工作，因为游戏收到的仍然是 PNG。示例资源包一个 PNG 都没有附带；其中的每张纹理都是一张像素图。压缩层是 RDPL 在内存中根据基础纹理生成的像素图，资源包中位于该层纹理路径的 PNG 会替代生成的图。

```json
{
  "extends": "mypack:textures/block/panel_template",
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

| 键        | 必需       | 值                       | 默认值 | 作用                                                   |
| --------- | ---------- | ------------------------ | ------ | ------------------------------------------------------ |
| `size`    | 是，或继承 | `widthxheight`           |        | 横向和纵向各有多少像素                                 |
| `rows`    | 是，或继承 | 文本列表                 |        | 每行像素一个字符串，每个像素一个字符，从上往下         |
| `palette` | 是，或继承 | 对象                     |        | 字符到颜色的映射，`#RRGGBB` 或 `#AARRGGBB`             |
| `extends` | 否         | 另一张像素图             |        | 这张图的起点所基于的图                                 |
| `tint`    | 否         | 含 `from` 和 `to` 的对象 |        | 沿着两种颜色之间的渐变，为所有继承来的内容重新着色     |
| `notes`   | 否         | 对象                     |        | 字符到一行说明其用途的文字的映射，会被继承，且从不绘制 |

**无需声明名称。** 文件自身的路径就是它的名称，与 PNG 完全一样，所以位于 `assets/mypack/textures/block/panel.png.json` 的图在模型中就是 `mypack:block/panel`，位于 `assets/mypack/textures/item/gem.png.json` 的图在物品模型中就是 `mypack:item/gem`。没有任何东西专门指向像素图；方块或物品照常指定它的纹理，并且永远不知道得到的是哪一种。这也意味着方块和物品文件夹保持分开，与 PNG 一样：`textures/block/gem.png.json` 和 `textures/item/gem.png.json` 是两张不同的纹理，并作为两个不同的文件缓存。

**尺寸随意**，每边最大 4096，且两边不必相等。`16x16` 是普通的方块面，`16x32` 是门的半扇或动画所需的那类高条。尺寸是经过检查而不是猜测的：每行像素给一行，每个像素给一个横向字符，否则这张图会被拒绝，日志会指出是哪一行以及发现了什么。调色板中没有颜色的字符会留作透明，因此 `.` 或空格就是一个洞。

**模板才是关键。** `extends` 指定另一张像素图，写作 `namespace:path` 或同一资源包中的裸路径，继承它的文件会继承它的 `size`、`rows` 和 `palette`。自己写出的任何内容都优先，而且不必全部写出，因此一个完整的变种可以只是几种颜色：

```json
{
  "extends": "mypack:textures/block/panel.png",
  "palette": { "s": "#AA7EB1", "d": "#8B6292", "e": "#6B4A72", "p": "#C5A1CB" }
}
```

这就是一张完整的第二纹理：同样的形状，紫珀色的，而且如果模板中的形状日后被重绘，每个变种都会随之变化。变种也可以反过来给出自己的 `rows` 并保留模板的调色板，即相同的颜色配不同的图案。继承最多可达八层，循环会被捕获并报告，指向没有任何资源包提供的模板的图会被报告，而不是画成空白。

**两张纹理中哪张是模板**，取决于哪张包含更多区别，而不是哪张先画的。变种给每个字符一种颜色，因此模板中称为同一个字符的每个像素在变种中都会是同一种颜色。因此，画在石头上的矿石不能继承石头的 `rows`：石头把矿点的位置称为普通石头，而变种所能写的任何内容都无法把一个字符拆成两个。反过来就行得通。让矿石做模板，这样石头的色调和矿石的色调各自拥有自己的字符，于是第二种矿石只需四种颜色：

```json
{
  "extends": "mypack:textures/block/ore_template",
  "palette": { "4": "#768291", "5": "#5E6977", "6": "#66717F", "7": "#848F9D" }
}
```

真正想要不同图案的变种应像前面那样给出自己的 `rows`，此时只继承调色板。当颜色才是重点而形状无关紧要时，这样做是值得的；当形状才是重点时，把形状放进模板，让变种去指定颜色。

**模板根本不必是纹理。** 只有当路径以 `.png` 结尾时，像素图才会被提供给游戏，因此位于 `textures/block/ore_template.json` 的模板对游戏是不可见的，纯粹为被继承而存在，而位于 `textures/block/ore_template.png.json` 的则还会响应对 `ore_template.png` 的请求。给共享的形状取名时不带 `.png`，就没有任何东西会意外请求到它。

**模板也可以是一张真实的图像而不是图。** 让 `extends` 指向任何资源包或游戏本身提供的 PNG，调色板的含义就变了：键变成该图像中已有的颜色，值是要换上去的颜色。不做描摹，也不写 `rows`，因此资源包可以就地为原版或模组的纹理重新着色：

```json
{
  "extends": "minecraft:textures/block/coal_ore.png",
  "palette": {
    "#3F3F3F": "#C4353F",
    "#343434": "#8E2029",
    "#373737": "#A32A33",
    "#454545": "#DE5F68"
  }
}
```

这就是在原版自己的石头里的红宝石矿石：四种矿点色调被换掉，其他每个像素保持原样。图像中不存在的颜色只是永远匹配不上，尺寸取自该图像，除非你另行指定，而指定的尺寸必须与之相符。

`extends` 优先使用像素图：它先在该路径查找像素图，只有在没有资源包提供时才退回到图像。两者都不是的名称会被报告，而不是画成空白。基于图像构建属于客户端的工作，因为读取的是游戏自己的资源，所以专用服务器从不执行这件事。

**模板可以着色而不必重绘。** `tint` 指定两种颜色，并沿它们之间的渐变为这张图继承的一切重新着色。每个继承来的颜色的亮度就是它在渐变上的位置，因此黑色落在 `from`，白色落在 `to`，两者之间的每个色调按比例混合。透明度保持不变。这样，一张灰度模板加两种颜色就是一个完整的变种：

```json
{
  "extends": "mypack:textures/item/materials/ingot.png",
  "tint": { "from": "#626669", "to": "#DBDFE2" }
}
```

`from` 可以省略，此时它是黑色，着色就变成普通的相乘，形态与渲染时的 `tintindex` 相同。区别在于这种着色只绘制进 PNG 一次并缓存，因此每帧零开销，并且能作用于没有任何东西为其着色的纹理，但它也无法像 `grass` 或 `foliage` 那样跟随生物群系变化。

模板仍然是一张普通的图：打开它看，它就是它本来的灰色。两种颜色都接受 `#RRGGBB`、`#AARRGGBB` 或以 `0x` 开头的写法，两者都不是的值会让这张图不被绘制，而不是画成错误的颜色。着色与其他内容一样会被继承，继承链上第一个出现的生效，因此变种自己的着色胜过它所继承的。它对图像模板同样有效，此时在调色板的颜色替换之后运行。

**着色是两种颜色之间的渐变**，所以只适合色调落在一条渐变上的纹理。有两个互不相关区域的形状，比如矿石的石头与矿点，就不是这种情况，需要把调色板写全。

**了解模板的字符各是什么意思**是继承模板时的麻烦事，这正是上面的 `notes` 块的用途：字符到一行简短说明的映射，与调色板一样被继承，且从不绘制。给模板的字符加上标注，继承它的人就知道该覆盖哪些。

`/rdpl pixelmap <namespace:path>` 随后会报告一张图实际上生成的结果，这是编写变种时无需逐个打开继承链上的文件的可靠方式：

```
oretest:textures/block/ruby_ore.png is 16x16
  built from oretest:textures/block/ruby_ore.png.json
  built from oretest:textures/block/gem_ore.png.json
  rows come from oretest:textures/block/gem_ore.png.json
  1  #C4353F  17 pixel(s)  set by ruby_ore.png.json  ore body, most of every lump
  2  #8E2029   8 pixel(s)  set by ruby_ore.png.json  ore shadow, the darkest tone
  a  #747474  86 pixel(s)  set by gem_ore.png.json   stone, the commonest tone
```

每个字符都会列出它的颜色、覆盖的像素数、继承链中哪个文件设置了它，以及该文件说明它的用途。路径可以写成简短形式 `mypack:block/panel`，也可以写全。显示为 0 像素的字符，是调色板里提到而 `rows` 从未用到的，这通常是某一行里的笔误。

**绘制出的图像保存在磁盘上**，位于 `rdploader/pixelmap-cache`，每个命名空间一个文件夹，文件以纹理命名，末尾带有其来源的哈希。哈希涵盖整条继承链，即这张图本身及其上方的每个模板，因此编辑模板会改变每个继承它的变种的戳记，它们都会被重新绘制。一张图被重绘时，它较旧的文件会被清除。

每次扫描资源包时也会检查该文件夹，任何其像素图已不被任何资源包提供的图像都会被删除，连同留下的空文件夹。重命名纹理、移除资源包、删除像素图，它缓存的图像也会随之消失，而不是永远留在那里。删除整个文件夹的代价只是重新绘制它们的时间，而且扫描资源包时会跳过它，所以它永远不会被误认为是资源包。

PNG 永远优先。如果 `panel.png` 和 `panel.png.json` 都存在，就提供 PNG，而像素图从不绘制，因此生成的纹理日后可以被手绘的取代，而无需改动任何指向它的内容。

**没有人需要手写这些文件。** 仓库在 `pixelmap/` 中附带了整个往返流程所需的脚本：`png_to_pixelmap.py` 把一张 PNG 转成一张像素图，`convert_pack.py` 对资源包里的每张纹理执行这一操作，`verify_pack.py` 则绘制转换后资源包的像素图并与它们所源自的 PNG 比较，这样在把原件收起之前就可以信任转换结果。

### 值得留意的陷阱

*模型、方块状态与纹理*

**指向已完成原版模型的模型，也会继承原版的纹理。** `torch`、`ladder`、`oak_door_bottom_left` 和 `wheat_stage0` 都自带纹理，因此指向其中之一的模型，无论你在旁边放什么，得到的都是原版的外观。`cube_all`、`cross` 和 `crop` 这类父模型从指定它们的模型中获取纹理，行为正常，门、活板门和栅栏门的模板也是如此。

**名称来自语言文件。** 方块或物品在 `lang/en_us.json` 给出名称之前会显示原始键，而这些键是游戏自己的：方块及放置它的物品用 `block.mypack.ruby_ore`，物品用 `item.mypack.ruby`，创造模式标签页用 `itemGroup.mypack.tab`，流体用 `fluid_type.mypack.molten_ruby` 和 `fluid.mypack.molten_ruby`，药水效果用 `effect.mypack.ruby_sight`，实体变种用 `entity.mypack.angry_cow`，生物群系用 `biome.mypack.ruby_forest`。每个只有一个名称；在这个版本上，没有任何键需要写两遍。

## 让原版正确对待你的方块

*方块与物品*

原版在十几个地方是按身份检查自己的方块的，因此资源包中显然应该起作用的方块往往并不起作用。有两个键可以解决。

```json
{
  "material": "ground",
  "plantTypes": ["plains", "crop"],
  "behavesAs": ["till", "path"],
  "variants": { "ruby_grass": { "hardness": 0.6 } }
}
```

**`plantTypes`** 列出你的方块所支持的植物类型，这样树苗、作物和花就能种在它上面：`plains`、`desert`、`beach`、`cave`、`water`、`nether` 和 `crop`。**1.21.1** 完全没有植物类型；在那里 `behavesAs` 中的 `bush` 起到 `plains` 原来的作用，其余由植物自己的 `soil` 列表决定，该键会被读取但忽略。

**`behavesAs`** 让原版把你的方块当作它自己的某个方块来对待：

| 值        | 作用                                                                                |
| --------- | ----------------------------------------------------------------------------------- |
| `till`    | 锄头可将其变为耕地，或变为配置中 `hoeTillsInto` 所指定的方块                        |
| `path`    | 锹可将其变为土径，或变为 `shovelPathBecomes` 所指定的方块                           |
| `bush`    | 花、草和树苗可以种在它上面并留在上面，与泥土相同。等同于 `plantTypes` 中的 `plains` |
| `animals` | 动物像在草方块上那样，在有光照时于其上生成                                          |

### 生成与天气屏蔽

方块可以阻止周围的怪物自然生成，阻止天气落到周围的地面上，或两者兼用。

```json
{
  "blocksSpawns": { "radius": 48, "mobs": "hostile", "entities": ["minecraft:zombie", "minecraft:skeleton"] },
  "blocksWeather": { "radius": 32 },
  "variants": { "ward_stone": { "hardness": 2.0 } }
}
```

**`blocksSpawns`** 会在方块周围的立方体范围内阻止自然生成，向各个方向延伸 `radius` 格，包括上方和下方。刷怪笼、刷怪蛋、命令和繁殖仍然有效。放置方块后立即生效，破坏后停止。

| 键         | 值                          | 默认      | 作用                                                                                                          |
| ---------- | --------------------------- | --------- | ------------------------------------------------------------------------------------------------------------- |
| `radius`   | 1 到 128                    | 32        | 方块的作用距离                                                                                                |
| `mobs`     | `hostile`、`passive`、`all` | `hostile` | 阻止哪些生物：怪物、其他生物，或全部                                                                          |
| `entities` | 实体 ID 或类别的列表        | 无        | 只阻止这些，仍受 `mobs` 限制。无法识别的 ID 会记入日志并忽略。`#monster` 这样的类别会阻止该类别中的所有实体。 |

**`blocksWeather`** 会阻止雨和雪落到 `radius` 格水平范围内的每一根柱子上，不论高度。那里不会积雪（包括季节性雪），水不会结冰，炼药锅不会被注满，闪电也不会劈中。安装了 RDPL 的玩家在那里看不到下雨或下雪，也听不到雨声。地面上已有的雪仍会融化。拥有自己天气渲染器的维度仍会在那里绘制雨。

| 键       | 值       | 默认 | 作用               |
| -------- | -------- | ---- | ------------------ |
| `radius` | 1 到 128 | 32   | 水平方向覆盖的格数 |

## 物品

*方块与物品*

`<namespace>/items/*.json`

`variants` 中的每个键都是一个物品，注册在资源包的命名空间之下，因此包含 `ruby_apple` 和 `dried_ruby_apple` 的文件会注册 `mypack:ruby_apple` 和 `mypack:dried_ruby_apple`；文件自己的名称只是一种分组。除非资源包附带了 `models/item/<name>.json`，否则每个物品的模型都由 `textures/item/<name>.png` 生成。

一次性展示所有键。实际文件只写需要的键。标明某个类型的键只由该类型读取。

```json
{
  "inherits": "mypack:food_template",
  "type": "food",
  "creativeTab": "mypack:tab",
  "material": "mypack:ruby",
  "toolClass": "pickaxe",
  "slot": "head",
  "eat": true,
  "alwaysEdible": false,
  "useDuration": 32,
  "attackSpeed": -2.4,
  "cooldown": 40,
  "rolls": "d6",
  "rollStore": "dice_total",
  "locates": "Village",
  "passesTurn": false,
  "attackReach": 3.0,
  "sweep": { "shape": "box", "damage": 0.5 },
  "combo": { "window": 30, "steps": [ { "damage": 1.0 }, { "damage": 2.0 } ] },
  "fireSeconds": 5,
  "finisher": { "targets": ["minecraft:skeleton"], "damage": 20.0 },
  "curioSlot": "ring",
  "wornEffects": [ { "potion": "minecraft:speed", "amplifier": 1 } ],
  "wornAttributes": [ { "attribute": "maxHealth", "amount": 10.0, "operation": 0 } ],
  "sleepingBag": true,
  "container": "minecraft:glass_bottle",
  "crop": "mypack:ruby_crop",
  "soil": "minecraft:farmland",
  "potionTypes": ["mypack:ruby_tonic"],
  "requires": ["mypack"],
  "variants": {
    "ruby_apple": {
      "maxSize": 64,
      "rarity": "rare",
      "healAmount": 6,
      "saturation": 0.8,
      "tags": ["forge:foods"],
      "potion": "minecraft:speed,600,1"
    },
    "dried_ruby_apple": { "healAmount": 3, "saturation": 0.4 }
  }
}
```

### 物品类型

*物品*

| 类型            | 你得到什么                                                                        |
| --------------- | --------------------------------------------------------------------------------- |
| `basic`         | 普通物品。缺少 `type` 时使用                                                      |
| `food`          | 可食用，带有饥饿值和饱和度                                                        |
| `drink`         | 饮用而不是食用，并返还一个空容器                                                  |
| `tool`          | 由材料制成的镐、斧、锹、锄或剑                                                    |
| `armor`         | 由材料制成的头盔、胸甲、护腿或靴子                                                |
| `seed`          | 种下你的某种作物                                                                  |
| `potion`        | 使用时施加你的药水效果                                                            |
| `potion_bottle` | 盛放你的药水类型，并在创造模式标签页中显示它们                                    |
| `portway`       | 前往传送通道：打开列出所有站点的菜单，或前往已绑定的那个。见[传送通道](#传送通道) |
| `container`     | 小袋：手持或佩戴的物品栏，见[容器](#容器)                                         |
| `bow`           | 一把有自己耐久、修复材料、箭伤害、箭速、拉弓时间和散布的弓。它的各个键写在下方    |

`potion_bottle` 用 `potionTypes` 列出它能盛放的内容，这是一个药水类型名称的数组，如 `["mypack:ruby_tonic"]`。列表为空的物品不会注册任何内容，日志会说明这一点。

```json
{
  "type": "potion_bottle",
  "potionTypes": ["mypack:ruby_tonic"],
  "splash": "mypack:splash_bottle",
  "lingering": "mypack:lingering_bottle"
}
```

| 键          | 含义                                                                                                        |
| ----------- | ----------------------------------------------------------------------------------------------------------- |
| `splash`    | 物品名称，例如另一个 `potion_bottle` 或 `minecraft:splash_potion`。酿造台中的火药会把这个瓶子变成它。默认无 |
| `lingering` | 物品名称，龙息会把 `splash` 形式变成它，因此需要 `splash`。默认无                                           |

带有 `locates` 的普通物品就是定位指南针。右键会查找该名称最近的地点并让物品指向那里，持有者会得知指针停在了哪里。名称可以是像 `Village` 这样的原版结构、像 `minecraft:river` 这样的生物群系 ID，或用 `locateAs` 注册的名称。该物品的堆叠上限为 1，`cooldown` 决定它在多长时间内拒绝再次搜索。

`<namespace>/items/*.json`

```json
{
  "locates": "Village",
  "locatesEye": true,
  "locatesSound": "minecraft:entity.ender_eye.launch",
  "locatesRange": 2000,
  "variants": {
    "seeker": { "meta": 0, "maxSize": 1 }
  }
}
```

以 `#` 开头的 `locates` 名称是结构标签：物品会找到该标签中最近的结构。

目标保存在物品堆中，因此物品会一直指向它，直到下一次右键，在其他维度则会旋转。指针由物品自己的模型绘制，使用与原版指南针相同的 `angle` 覆盖，每帧一项：

`assets/mypack/models/item/seeker.json`

```json
{
  "parent": "item/generated",
  "textures": {
    "layer0": "mypack:item/seeker_16"
  },
  "overrides": [
    { "predicate": { "angle": 0.0 }, "model": "mypack:item/seeker_16" },
    { "predicate": { "angle": 0.03125 }, "model": "mypack:item/seeker_17" },
    { "predicate": { "angle": 0.0625 }, "model": "mypack:item/seeker_18" }
  ]
}
```

带有 `sleepingBag` 的普通物品就是睡袋。夜里右键单击实心方块的顶面，持有者会躺在上方的方块上。使用条件与床相同：必须是夜晚，所在维度允许睡觉，且八格内没有敌对生物。所有玩家都入睡时会跳过夜晚，与床一样。醒来不会改变重生点，睡袋也会留在物品栏中。`cooldown` 可防止它被连续使用。

### 音乐唱片

*物品*

```json
{
  "type": "record",
  "jukebox": { "sound": "mypack:song", "ticks": 2400, "comparator": 5 }
}
```

| 键                   | 类型           | 默认值 | 作用                                                                        |
| -------------------- | -------------- | ------ | --------------------------------------------------------------------------- |
| `jukebox`            | 对象           | 无     | `record` 物品必需。没有它，或没有 `jukebox.sound`，该物品就不会注册任何内容 |
| `jukebox.sound`      | 声音名称       | 无     | 唱片机播放的曲目                                                            |
| `jukebox.ticks`      | 整数，1 及以上 | 无     | 曲目长度（以刻计）。不写时，曲目不会自行结束                                |
| `jukebox.comparator` | 整数，-1 到 15 | `-1`   | 唱片播放期间唱片机输出的红石信号强度。`-1` 输出强度 1                       |

### 物品文件键

*物品*

```json
{
  "runs": "mypack:ping",
  "cooldown": 100,
  "glint": true,
  "full3d": true,
  "rarity": "gold",
  "rarityWhen": [
    { "nbt": "{charged:1b}", "rarity": "epic" },
    { "damage": 2, "rarity": "dark_purple" }
  ],
  "variants": {
    "commlink": {}
  }
}
```

| 键                    | 必需            | 值                                              | 默认值               | 作用                                                                                                                                                                                                                                                                                                                                                                                                         |
| --------------------- | --------------- | ----------------------------------------------- | -------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `variants`            | 是              | 变种名称到变种的对象                            |                      | 每个条目一个物品。键是它的注册名，并命名它的模型、纹理和语言键                                                                                                                                                                                                                                                                                                                                               |
| `type`                | 否              | 上述类型之一                                    | `basic`              | 物品采用哪种类型                                                                                                                                                                                                                                                                                                                                                                                             |
| `creativeTab`         | 否              | 标签页名称                                      | 无                   | 它出现在哪个标签页，见[创造模式标签页](03-blocks-and-items-2.md#创造模式标签页)                                                                                                                                                                                                                                                                                                                              |
| `material`            | `tool`、`armor` | 材料名称                                        | 无                   | 它由你的哪种材料制成                                                                                                                                                                                                                                                                                                                                                                                         |
| `toolClass`           | `tool`          | `pickaxe`、`axe`、`shovel`、`sword`             | 无                   | 它是哪种工具。`sword` 是 1.12.2 的工具而不是原版的剑：它造成 3 加上材料 `damage` 的伤害，能开采 `harvestTool` 为 `sword` 的方块，可使用挖掘类附魔，既不会横扫也不能砍蜘蛛网                                                                                                                                                                                                                                  |
| `slot`                | `armor`         | `head`、`chest`、`legs`、`feet`                 | 无                   | 穿戴的位置。`helmet`、`chestplate`、`leggings` 和 `boots` 也可使用                                                                                                                                                                                                                                                                                                                                           |
| `eat`                 | `food`          | 布尔值                                          | `false`              | `true`：使用食用动画。`false`：不使用                                                                                                                                                                                                                                                                                                                                                                        |
| `alwaysEdible`        | `food`          | 布尔值                                          | `false`              | `true`：饥饿值已满时也可食用。`false`：仅在饥饿时可食用，与原版相同                                                                                                                                                                                                                                                                                                                                          |
| `useDuration`         | drink, potion   | 整数，单位为刻                                  | `32`                 | 用于 `drink` 和 `potion`：喝下它需要多长时间，单位为刻（20 刻 = 1 秒）。其他类型会忽略它                                                                                                                                                                                                                                                                                                                     |
| `attackReach`         | 否              | 浮点数，格                                      | `3.0`                | 用主手物品攻击时能打到的距离。对生物右键时同样适用。参见[武器](#武器)                                                                                                                                                                                                                                                                                                                                        |
| `sweep`               | 否              | 对象                                            | 无                   | 同时伤害满力度一击周围的其他生物。参见[武器](#武器)                                                                                                                                                                                                                                                                                                                                                          |
| `combo`               | 否              | 对象                                            | 无                   | 间隔不超过 `window` 刻的连续攻击依次走过 `steps`。参见[武器](#武器)                                                                                                                                                                                                                                                                                                                                          |
| `fireSeconds`         | 否              | 整数，0 或更大                                  | `0`                  | 使被击中的生物着火这么多秒。参见[武器](#武器)                                                                                                                                                                                                                                                                                                                                                                |
| `fireSkips`           | 否              | 实体 ID 或种类的列表                            | 无                   | 被命中时不会被点燃的生物，例如 `finisher` 已经处理的那些。参见 [武器](#武器)                                                                                                                                                                                                                                                                                                                                 |
| `finisher`            | 否              | 对象                                            | 无                   | 对列出的生物，在游戏自身的攻击之后额外施加一次终结打击。参见[武器](#武器)                                                                                                                                                                                                                                                                                                                                    |
| `chargeLeap`          | 否              | 对象                                            | 无                   | 按住使用键再松开，即可把玩家发射出去。参见 [武器](#武器)                                                                                                                                                                                                                                                                                                                                                     |
| `landingSlam`         | 否              | 对象                                            | 无                   | 在空中滞留足够久后落地，会造成伤害并影响附近的一切。参见 [武器](#武器)                                                                                                                                                                                                                                                                                                                                       |
| `onHit`               | 否              | 对象数组                                        | 无                   | 每个条目在攻击命中时施加一种药水效果和/或范围伤害。参见 [武器](#武器)                                                                                                                                                                                                                                                                                                                                        |
| `unbreakable`         | 否              | `true` 或 `false`                               | `false`              | 物品不会磨损，也不显示耐久条                                                                                                                                                                                                                                                                                                                                                                                 |
| `noBlockBreak`        | 否              | 布尔值                                          | `false`              | 主手持该物品挥击时不会破坏任何方块，与创造模式的剑相同                                                                                                                                                                                                                                                                                                                                                       |
| `attackSpeed`         | 否              | 浮点数                                          | 视工具类别而定       | 用于 `tool`，即攻击速度属性，例如剑为 `-2.4`                                                                                                                                                                                                                                                                                                                                                                 |
| `cooldown`            | 否              | 整数，单位为刻                                  | `0`                  | 用于 `food`、`drink` 和 `potion`，物品被消耗后多长时间内拒绝再次使用；对带 `rolls` 的物品而言，两次掷骰之间的间隔；对带 `runs` 的物品，即下一次右键前需等待的时间，以原版物品冷却的扫动显示                                                                                                                                                                                                                  |
| `container`           | `drink`         | 物品名称                                        | 无                   | 留下的东西，例如瓶子。在 `container` 物品上，这个键改为小袋自己的设置，见[容器](#容器)                                                                                                                                                                                                                                                                                                                       |
| `crop`                | `seed`          | 方块名称                                        | 无                   | 它种下的作物                                                                                                                                                                                                                                                                                                                                                                                                 |
| `soil`                | `seed`          | 方块名称                                        | `minecraft:farmland` | 它可以种在什么方块上                                                                                                                                                                                                                                                                                                                                                                                         |
| `rolls`               | 否              | `coin`、`d6`、`2d6+1`、一个骰子或一个牌堆       | 无                   | 在普通物品上，右键会像 `/rdplserver game` 那样掷骰，并告知资源包的默认听众。参见[骰子与牌堆](08-game-modes.md#骰子与牌堆)                                                                                                                                                                                                                                                                                    |
| `rollStore`           | 否              | 目标名称                                        | 无                   | 用于带 `rolls` 的物品：每次使用时，把投掷总和作为持有者的分数记入这个计分板目标。目标不存在时，投掷会被拒绝并在聊天栏提示一行                                                                                                                                                                                                                                                                                |
| `locates`             | 否              | `Village`, `minecraft:river`                    | 无                   | 对普通物品而言，右键会查找该名称最近的地点，并像指南针一样让物品指向那里。名称可以是原版结构或生物群系，也可以是用 `locateAs` 注册的名称。该物品的堆叠上限为 1。参见上方的定位指南针段落                                                                                                                                                                                                                     |
| `locatesEye`          | 否              | 布尔值                                          | `false`              | `true`：对带 `locates` 的物品，右键找到地点时，还会从持有者处朝它抛出一个末影之眼，飞行方式与原版末影之眼相同                                                                                                                                                                                                                                                                                                |
| `locatesSound`        | 否              | 声音事件 ID                                     | 无                   | 对带 `locates` 的物品，每次右键时播放给持有者的声音，例如 `minecraft:entity.ender_eye.launch`                                                                                                                                                                                                                                                                                                                |
| `locatesRange`        | 否              | 整数，单位为格                                  | `0`                  | 对带 `locates` 的物品，地点可以离持有者多远，按平面距离计算。超出此距离的地点视为未找到。`0` 表示不设限制                                                                                                                                                                                                                                                                                                    |
| `passesTurn`          | 否              | 布尔值                                          | `false`              | `true`：在普通物品上，右键会像 `/rdplserver game pass` 那样结束持有者阵营的行动。`false`：不会。参见[轮流行动](08-game-modes.md#轮流行动)                                                                                                                                                                                                                                                                    |
| `portway`             | portway         | 对象                                            | 无                   | 传送物品的设置：适用于一次传送的[传送通道键](#传送通道)，加上 `consume` 和 `bind`。见[传送物品](#传送物品)                                                                                                                                                                                                                                                                                                   |
| `sleepingBag`         | 否              | 布尔值                                          | `false`              | `true`：对普通物品，右键方块顶面会让持有者躺下睡觉，并像床一样跳过夜晚。不会改变重生点，也不会被消耗。仅在允许睡觉的地方有效。若同时有 `locates`、`rolls` 或 `passesTurn` 则忽略。`false`：不会让持有者躺下                                                                                                                                                                                                  |
| `curioSlot`           | 否              | Curios 槽位名                                   | 无                   | 物品可佩戴的 Curios 槽位，适用于任何类型的物品。未安装 Curios 时会被忽略                                                                                                                                                                                                                                                                                                                                     |
| `wornEffects`         | 否              | 效果列表                                        | 无                   | 物品位于其 Curios 槽位期间持续作用于佩戴者的药水效果，写作 `potion`、`amplifier`、`ambient` 和 `showParticles`                                                                                                                                                                                                                                                                                               |
| `wornAttributes`      | 否              | 属性修改列表                                    | 无                   | 物品位于其 Curios 槽位期间持续作用于佩戴者的属性修改，写作 `attribute`、`amount` 和 `operation`                                                                                                                                                                                                                                                                                                              |
| `needs`               | 否              | 对象                                            | 无                   | 玩家必须满足什么条件才能使用该物品。不满足的玩家无法用该物品右键或攻击，并会被告知现在还不能使用。其键为 `advancement`，以及闸门 `unlock` 中的身份类键：`team`、`notTeam`、`anyTeam`、`tag`、搭配 `scoreAtLeast` 的 `objective`，以及 `scoreOf`                                                                                                                                                              |
| `fallImmune`          | 否              | 布尔值                                          | `false`              | 仅适用于护甲。在 `feet` 部位设为 `true`：穿戴者不受摔落伤害。放在其他部位或其他类型上会输出错误，该键被忽略                                                                                                                                                                                                                                                                                                  |
| `explosionResistance` | 否              | 浮点数，0 到 1                                  | `0`                  | 仅适用于护甲。减免的爆炸伤害比例，`0.1` 即百分之十。将所穿戴护甲的数值相加，上限为 `1`。在护甲值计算之前扣除                                                                                                                                                                                                                                                                                                 |
| `knockbackResistance` | 否              | 浮点数，0 到 1                                  | `0`                  | 仅适用于护甲。护甲在其所属部位穿戴时增加的击退抗性，`0.6` 即百分之六十，`1` 为完全免疫。叠加到穿戴者的通用击退抗性上，脱下护甲后即失效                                                                                                                                                                                                                                                                       |
| `attractItems`        | 否              | 对象                                            | 无                   | 每刻把掉落物吸向持有者：护甲在穿戴时生效，其他物品在主手中时生效                                                                                                                                                                                                                                                                                                                                             |
| `heldSound`           | 否              | 声音名称                                        | 无                   | 玩家任一只手拿着物品时为其循环播放的声音，例如光剑的嗡鸣，换下或收起物品后立即停止。只有持有者能听到，音量全开且没有方向。除了指明文件的条目外，`sounds.json` 不需要其他条目                                                                                                                                                                                                                                 |
| `firework`            | 否              | 对象                                            | 无                   | 对任何类型的物品，右键会发射或引爆烟花。见[烟花](#烟花)                                                                                                                                                                                                                                                                                                                                                      |
| `runs`                | 否              | 函数 ID                                         | 无                   | 对普通物品，无论在空中还是对着方块右键，都会以持有者的身份、在服务器上、在持有者处运行此函数。它在物品有 `rolls`、`locates`、`passesTurn` 或 `sleepingBag` 时，于这些固定用途之后运行。没有任何资源包提供的函数会记录到日志，且不运行任何东西。不设置时，右键的行为与以前相同                                                                                                                                |
| `script`              | 否              | 文本                                            | 无                   | 右键时运行的脚本，见[脚本](09-control-1.md#脚本)。可以与 `runs` 一起设置。结果为 `"cancel"` 的脚本会跳过物品的冷却时间                                                                                                                                                                                                                                                                                       |
| `scriptFile`          | 否              | 路径                                            | 无                   | 同上，写作 `scripts/` 下以 `.js` 结尾的路径，见[脚本](09-control-1.md#脚本)                                                                                                                                                                                                                                                                                                                                  |
| `requires`            | 否              | 模组 id 或资源包命名空间列表                    | 无                   | 除非全部存在，否则跳过该文件                                                                                                                                                                                                                                                                                                                                                                                 |
| `weight`              | 否              | 0 或更大的数字                                  | 无                   | 该物品（若为方块则为其物品）的携带重量，单位与重量文件相同。优先于所有重量文件条目。见[物品重量](04-crafting-loot-and-trade.md#物品重量)                                                                                                                                                                                                                                                                     |
| `fireResistant`       | 否              | 布尔值                                          | `false`              | `true`：掉落的该物品不会在火或岩浆中烧毁                                                                                                                                                                                                                                                                                                                                                                     |
| `rarity`              | 否              | `common`、`uncommon`、`rare`、`epic` 或聊天颜色 | `common`             | 设置物品的稀有度，决定其名称的颜色。`gold` 或 `dark_purple` 之类的颜色也可以使用。优先于所有变体自身的 `rarity`。未知名称会记录错误，并使物品变为 `common`                                                                                                                                                                                                                                                   |
| `rarityWhen`          | 否              | 对象列表                                        | 无                   | 取决于堆叠的稀有度。每个条目都有一个按上文方式书写的 `rarity`，以及 `nbt`（堆叠的 `minecraft:custom_data` 必须包含的 SNBT）、`damage`（堆叠的伤害值），或二者兼有。第一个匹配的条目优先于 `rarity`。已带 `minecraft:rarity` 组件的堆叠保持该组件的设定                                                                                                                                                       |
| `glint`               | 否              | 布尔值                                          | 不变                 | `true`：物品始终显示附魔光效。`false`：即使已附魔，也从不显示                                                                                                                                                                                                                                                                                                                                                |
| `enchantability`      | 否              | 整数，0 或更大                                  | 不变                 | 附魔台为该物品提供的附魔的好坏程度，适用于任何类型的物品。金为 22。`0` 会阻止附魔台为其附魔。附魔台只提供适合该物品的附魔                                                                                                                                                                                                                                                                                    |
| `full3d`              | 否              | 布尔值                                          | 按 `type`            | `true`：像工具或剑一样持握。`false`：像普通物品一样持握。它决定生成模型的父模型，因此包内自带物品模型时不起作用                                                                                                                                                                                                                                                                                              |
| `attributes`          | 否              | 对象                                            | 无                   | 叠加到物品自身属性上的属性修饰符，例如 `{"attackDamage": 4}`。长写法 `{"attackDamage": {"amount": 4, "operation": 0, "slot": "mainhand"}}` 还可设置 `operation`（`0` 为相加，`1` 乘以基础值，`2` 乘以总和）和 `slot`：`mainhand`、`offhand`、`feet`、`legs`、`chest` 或 `head`。不写 slot 时使用物品的自然部位：护甲为其护甲部位，其余为主手。修饰符叠加到物品自身的属性上，带有自身属性修饰符的堆叠保持不变 |
| `repair`              | 否              | `false`，或物品 id、`#tag` 或 `*`               | 无                   | `false` 拒绝在铁砧上修复，但两件相同物品仍可合并。字符串即该物品的修复材料，按原版花费计算。`true` 或空字符串会输出错误并保持修复规则不变。物品自身的 `repair` 优先于任何铁砧规则文件。在 `bow` 上，字符串仍是弓自身的修复材料，与以前相同                                                                                                                                                                   |

### 烟花

*物品*

任何物品，无论其 `type` 是什么，只要带有 `firework` 对象，右键就会发射火箭。火箭是原版的，所以它的飞行、原版爆炸和伤害都照常工作，物品自己的粒子爆发则叠加在其上。

```json
{
  "type": "basic",
  "cooldown": 20,
  "firework": {
    "mode": "launch",
    "on": "both",
    "flight": 2,
    "consume": true,
    "explosions": [
      { "shape": "large_ball", "colors": ["FFD060", "FFFFFF"], "fade": ["806040"], "trail": false, "twinkle": true }
    ],
    "dispense": true,
    "burst": [
      { "particle": "mypack:popcorn", "count": 60, "speed": 0.35, "pattern": "fountain", "sound": "minecraft:entity.firework_rocket.blast" },
      { "particle": "mypack:kernel", "speed": 0.3, "delay": 4, "pattern": "points", "points": [[0, 1, 0], [0.7, 0.7, 0], [-0.7, 0.7, 0]] }
    ]
  }
}
```

```json
{
  "firework": {
    "mode": "launch",
    "explosions": [],
    "detonate": {
      "runs": "mypack:popcorn_burst",
      "scriptFile": "scripts/popcorn.js",
      "args": { "kernels": 12 },
      "include": ["scripts/lib/popcorn.js"]
    }
  }
}
```

| 键           | 必需 | 值                       | 默认值   | 作用                                                                                                                                                                                                                                                                                                                                                                 |
| ------------ | ---- | ------------------------ | -------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `firework`   | 否   | 对象                     | 无       | 右键使用该物品会发射或引爆烟花                                                                                                                                                                                                                                                                                                                                       |
| `replaceUse` | 否   | 布尔值                   | `false`  | `false`：自带右键功能的物品（食物、饮品、工具、`rolls`、`locates` 等）保留原功能，烟花只在潜行时发射。没有自带用途的物品，普通点击即发射。`true`：普通点击总是发射，物品自带的用途丢失                                                                                                                                                                               |
| `mode`       | 否   | `launch` 或 `burst`      | `launch` | `launch`：火箭按 `flight` 升空后爆炸。`burst`：火箭在目标处立即爆炸                                                                                                                                                                                                                                                                                                  |
| `on`         | 否   | `block`、`air` 或 `both` | `block`  | `block`：右键方块，火箭像原版那样立在被点击的面上。`air`：在空中右键，火箭从视线方向 2 格处出发。`both`：两者皆可                                                                                                                                                                                                                                                    |
| `flight`     | 否   | 整数 `0` 到 `3`          | `1`      | 飞行时间与原版相同，`1` 约为一秒                                                                                                                                                                                                                                                                                                                                     |
| `consume`    | 否   | 布尔值                   | `true`   | `true`：每次发射消耗一个物品。`false`：不消耗任何物品。创造模式从不消耗                                                                                                                                                                                                                                                                                              |
| `dispense`   | 否   | 布尔值                   | `true`   | `true`：发射器把该物品当作火箭发射：`launch` 从它朝向的一侧发射，`burst` 在前方方块处爆炸。`false`：发射器照旧把物品丢出，与没有 `firework` 时相同                                                                                                                                                                                                                   |
| `explosions` | 否   | 列表                     | 无       | 原版爆炸，每项使用下面的键。空列表表示没有原版爆炸，也没有原版伤害                                                                                                                                                                                                                                                                                                   |
| `detonate`   | 否   | 函数 ID 或对象           | 无       | 每次引爆时在服务器上、火箭所在位置运行的函数。同一时刻会触发 `firework_burst` 脚本事件。没有任何资源包提供的函数会记录到日志，且不运行任何东西。对象形式可包含 `runs`、`script` 或 `scriptFile`、`args` 和 `include`，均为可选，见[任意定义中的脚本](09-control-1.md#任意定义中的脚本)。先运行函数，再运行脚本，并绑定 `pos`。脚本失败会记录到日志，且不产生任何改变 |
| `burst`      | 否   | 对象或对象列表           | 无       | 物品自己的爆发：火箭引爆时从其位置抛出的物品粒子。单个对象视为只有一项的列表                                                                                                                                                                                                                                                                                         |

**`explosions` 条目的键**

| 键                 | 必需 | 值                                                       | 默认值                     | 作用                                                |
| ------------------ | ---- | -------------------------------------------------------- | -------------------------- | --------------------------------------------------- |
| `shape`            | 否   | `small_ball`、`large_ball`、`star`、`creeper` 或 `burst` | `small_ball`               | 该次爆炸的原版形状                                  |
| `colors`、`fade`   | 否   | 十六进制颜色列表                                         | `colors` 为白色，`fade` 无 | 颜色以及渐变到的颜色，与原版染料相同                |
| `trail`、`twinkle` | 否   | 布尔值                                                   | `false`                    | `true`：添加原版的拖尾与闪烁。`false`：两者都不添加 |

**`burst` 条目的键**

| 键         | 必需                      | 值                                       | 默认值                              | 作用                                                                                                                                                                                                                   |
| ---------- | ------------------------- | ---------------------------------------- | ----------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `particle` | 是                        | 物品名称                                 | 无                                  | 粒子显示其图标的物品。缺少时该条目会被略去，并在日志里报错                                                                                                                                                             |
| `texture`  | 否                        | 材质路径                                 | 无                                  | 用材质而非物品绘制的粒子：`mypack:particle/popcorn` 对应 `assets/mypack/textures/particle/popcorn.png`。需要客户端安装 RDPL，没有它的客户端看不到此条目产生的粒子。同时设置 `particle` 和 `texture` 时，使用 `texture` |
| `count`    | 否                        | 整数 `1` 到 `200`                        | `40`                                | 粒子数量                                                                                                                                                                                                               |
| `speed`    | 否                        | 浮点数                                   | `0.3`                               | 粒子速度，单位为格每 tick                                                                                                                                                                                              |
| `pattern`  | 否                        | `sphere`、`ring`、`fountain` 或 `points` | `sphere`                            | `sphere`：各个方向。`ring`：水平的平面圆环。`fountain`：向上的锥形。`points`：使用 `points` 列表                                                                                                                       |
| `points`   | 使用 `pattern: points` 时 | `[x, y, z]` 的列表                       | 无                                  | 每个点一个粒子，沿该方向抛出，并按 `speed` 缩放。`count` 被忽略。没有可用的点时该条目会被略去                                                                                                                          |
| `spread`   | 否                        | 浮点数 `0` 到 `1`                        | `0`                                 | 加到每个方向上的随机抖动                                                                                                                                                                                               |
| `delay`    | 否                        | 整数 `0` 到 `40`                         | `0`                                 | 该条目在引爆后多少 tick 触发，位置为火箭爆炸处                                                                                                                                                                         |
| `sound`    | 否                        | 音效名称                                 | `explosions` 为空时为爆炸声，否则无 | 服务器在引爆处播放的音效。原版爆炸自带它自己的音效                                                                                                                                                                     |

**任何形状都是数据。** `points` 图案采用你写下的方向，所以爱心、字母或一圈玉米粒都不需要代码。形状需要多少条目就给多少，并用 `delay` 让它们一个接一个地绘出。

```json
{
  "type": "basic",
  "firework": {
    "mode": "launch",
    "on": "block",
    "explosions": [],
    "burst": [
      { "particle": "mypack:kernel", "count": 30, "speed": 0.25, "pattern": "sphere" },
      {
        "particle": "mypack:corn_cob",
        "speed": 0.3,
        "delay": 10,
        "pattern": "points",
        "points": [[0, 0.6, 0], [0.35, 0.95, 0], [0.7, 0.85, 0], [0.85, 0.5, 0], [0.6, 0.05, 0], [0.3, -0.3, 0], [0, -0.6, 0], [-0.3, -0.3, 0], [-0.6, 0.05, 0], [-0.85, 0.5, 0], [-0.7, 0.85, 0], [-0.35, 0.95, 0]]
      }
    ]
  }
}
```

**合成烟花**

资源包可以把火箭和烟花之星作为各自独立的合成配方。这些配方是动态的，因此两者都不在配方书或 JEI 中。通过合成得到的火箭使用合成格中的飞行时长和原版爆炸效果发射，而不是物品 `firework` 对象中的 `flight` 和 `explosions`；其自身的 `burst` 条目仍来自该对象。没有烟花之星的合成火箭没有原版爆炸效果，与原版一样不会添加 `explosions`。

```json
{
  "type": "resourcedatapackloader:firework_rocket",
  "result": { "id": "mypack:popcorn_rocket", "count": 3 },
  "paper": { "item": "minecraft:paper" },
  "powder": { "item": "minecraft:gunpowder" },
  "star": { "item": "mypack:popcorn_star" },
  "maxPowder": 3
}
```

```json
{
  "type": "resourcedatapackloader:firework_star",
  "result": { "id": "mypack:popcorn_star" },
  "powder": { "item": "minecraft:gunpowder" },
  "shapes": [
    { "ingredient": { "item": "mypack:kernel" }, "shape": "large_ball" },
    { "ingredient": { "item": "mypack:corn_cob" }, "shape": "star" }
  ],
  "flicker": { "item": "minecraft:glowstone_dust" },
  "trail": { "item": "minecraft:diamond" }
}
```

**烟花火箭配方的键**

| 键          | 是否必需 | 值                                       | 默认值                                | 作用                                                                                                        |
| ----------- | -------- | ---------------------------------------- | ------------------------------------- | ----------------------------------------------------------------------------------------------------------- |
| `type`      | 是       | `resourcedatapackloader:firework_rocket` | 无                                    | 配方类型                                                                                                    |
| `result`    | 否       | 含 `id` 和 `count` 的物品对象            | `minecraft:firework_rocket`，数量 `3` | 合成出的火箭                                                                                                |
| `paper`     | 否       | 物品对象                                 | `minecraft:paper`                     | 合成格中唯一接受的纸                                                                                        |
| `powder`    | 否       | 物品对象                                 | `minecraft:gunpowder`                 | 飞行时长：合成格中火药的数量，从 `1` 到 `maxPowder`                                                         |
| `star`      | 否       | 物品对象                                 | `minecraft:firework_star`             | 合成格中每个烟花之星都会根据其 `Explosion` 加入对应的原版爆炸效果，没有的则不增加任何效果。烟花之星数量不限 |
| `maxPowder` | 否       | 整数，`1` 到 `3`                         | `3`                                   | 合成格最多接受的火药数量                                                                                    |

**烟花之星配方的键**

| 键                    | 是否必需 | 值                                                       | 默认值                                                         | 作用                                                                                                             |
| --------------------- | -------- | -------------------------------------------------------- | -------------------------------------------------------------- | ---------------------------------------------------------------------------------------------------------------- |
| `type`                | 是       | `resourcedatapackloader:firework_star`                   | 无                                                             | 配方类型                                                                                                         |
| `result`              | 否       | 含 `id` 和 `count` 的物品对象                            | `minecraft:firework_star`，数量 `1`                            | 合成出的烟花之星                                                                                                 |
| `powder`              | 否       | 物品对象                                                 | `minecraft:gunpowder`                                          | 合成格中恰好一个火药会制作出新的烟花之星。没有火药时，合成格会让结果物品中的一个烟花之星褪色：其染料成为褪色颜色 |
| `shapes`              | 否       | 含 `ingredient` 和 `shape` 的对象列表                    | 火焰弹 `large_ball`，金粒 `star`，头颅 `creeper`，羽毛 `burst` | 形状。列出 `shapes` 后会替换原版列表。合成格中最多一个形状物品                                                   |
| `shapes[].ingredient` | 是       | 物品对象                                                 | 无                                                             | 提供该形状的物品                                                                                                 |
| `shapes[].shape`      | 是       | `small_ball`、`large_ball`、`star`、`creeper` 或 `burst` | 无                                                             | 它提供的原版形状                                                                                                 |
| `flicker`             | 否       | 物品对象                                                 | `minecraft:glowstone_dust`                                     | 添加原版闪烁效果。合成格中最多一个                                                                               |
| `trail`               | 否       | 物品对象                                                 | `minecraft:diamond`                                            | 添加原版拖尾效果。合成格中最多一个                                                                               |

合成格中的染料与原版一样决定颜色。资源包的烟花之星物品显示与原版烟花之星相同的颜色和形状提示。若一种材料同时匹配两个键（例如既是火药又是烟花之星的物品），则只匹配最先检查的键，因此火药与烟花之星的材料重叠不受支持。

**触发方式是右键。** 投掷和攻击不是触发方式，因为没有物品键能表示它们。`cooldown` 是普通的物品键，在发射后生效。带 `explosions` 的火箭对附近生物造成的伤害与原版火箭完全相同，列表为空时不造成伤害。鞘翅加速不在此范围内。

### 物品变种键

*物品*

| 键           | 必需            | 值                                   | 默认值   | 作用                                                                                                                                                                            |
| ------------ | --------------- | ------------------------------------ | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `maxSize`    | 否              | 1 到 64                              | `64`     | 堆叠上限                                                                                                                                                                        |
| `rarity`     | 否              | `common`、`uncommon`、`rare`、`epic` | `common` | 工具提示中名称的颜色                                                                                                                                                            |
| `healAmount` | `food`          | 整数，半个鸡腿                       | `0`      | 恢复的饥饿值                                                                                                                                                                    |
| `saturation` | `food`          | 浮点数                               | `0.0`    | 恢复的饱和度                                                                                                                                                                    |
| `tags`       | 否              | 标签 id 列表                         | 无       | 该变种写入的物品标签；标签文件会为你生成                                                                                                                                        |
| `potion`     | `food`、`drink` | `potion,duration,amplifier`          | 无       | 该变种被食用或饮用时施加的效果。第四个部分 `true` 使其成为环境效果。有益效果在工具提示中以绿色显示名称，等级高于 0 时后面跟着罗马数字的等级，并且它所赋予的任何效果都不显示粒子 |
| `potions`    | 食物、饮品      | 对象列表                             | 无       | 食用或饮用此变种时施加的若干效果，每个效果包含 `potion`（效果名）、`duration`（刻，`200`）、`amplifier`（`0`）和 `chance`（百分比，`100`；每个条目各自独立判定）                |

### 武器

*物品*

物品可以比游戏默认的 `3.0` 格打得更远，也可以伤害目标周围的生物，或者依次走完一套连击。这些键写在物品文件里，放在 `attackSpeed` 旁边。示例省略了其余的键。

```json
{
  "attackReach": 8.0,
  "sweep": { "shape": "arc", "reach": 4.0, "angle": 90.0, "damage": 0.5 },
  "combo": {
    "window": 40,
    "steps": [
      { "damage": 1.0 },
      { "damage": 1.5 },
      { "damage": 2.0, "sweep": { "shape": "line", "reach": 5.0, "width": 2.0 } },
      { "damage": 3.0, "sweep": { "shape": "circle", "reach": 3.0 } }
    ]
  }
}
```

`attackReach` 是用主手物品攻击时能打到的距离，单位为格，必须大于 `0` 且不超过 `64`。对生物右键时同样适用。创造模式额外的触及距离会在此基础上叠加，而方块仍然只能触及游戏允许的距离。

当一击以满力度命中，也就是超过攻击冷却的 90% 时，`sweep` 会伤害目标周围的其他生物。它有以下键：

| 键       | 必需 | 值                             | 默认值 | 作用                                 |
| -------- | ---- | ------------------------------ | ------ | ------------------------------------ |
| `shape`  | 否   | `box`, `arc`, `line`, `circle` | `box`  | 选取生物的形状，见下文               |
| `reach`  | 否   | 浮点数，0.1 到 64              | `3.0`  | 形状延伸多远，单位为格               |
| `angle`  | 否   | 浮点数，1 到 360               | `90.0` | 对 `arc` 而言，扇形的张角，单位为度  |
| `width`  | 否   | 浮点数，0.1 到 64              | `1.0`  | 对 `line` 而言，条带的宽度，单位为格 |
| `damage` | 否   | 浮点数，0 到 10                | `0.5`  | 每个生物承受的那一击伤害的比例       |

- `box` 是游戏自带的横扫：目标旁边、与玩家相距不超过物品 `attackReach` 的生物（没有则为 `3.0`）。其余的键会被忽略。
- `arc` 是玩家前方的扇形，张角为 `angle` 度，长 `reach` 格，针对与玩家大致等高的生物。
- `line` 是沿玩家视线延伸的条带，宽 `width` 格，长 `reach` 格。
- `circle` 是与玩家相距不超过 `reach` 格、大致等高的所有生物，无论在前方还是后方。

`combo` 让间隔不超过 `window` 刻的连续攻击依次走过 `steps`，每击一步，走完最后一步后重新开始：

| 键       | 必需 | 值                       | 默认值 | 作用                               |
| -------- | ---- | ------------------------ | ------ | ---------------------------------- |
| `window` | 否   | 整数，单位为刻，至少为 1 | `30`   | 仍算作连击的两次攻击之间的最长间隔 |
| `steps`  | 是   | 步骤列表                 |        | 每击一步。至少一步                 |

每一步有以下键：

| 键       | 必需 | 值               | 默认值         | 作用                                       |
| -------- | ---- | ---------------- | -------------- | ------------------------------------------ |
| `damage` | 否   | 浮点数，0 到 100 | `1.0`          | 在计算护甲之前，对这一击的伤害相乘         |
| `sweep`  | 否   | 对象             | 物品的 `sweep` | 仅在这一击替换物品的 `sweep`，键与上文相同 |

只有满力度的一击才会推进连击并触发横扫。力度较弱的一击会重置连击，既得不到该步的伤害，也不会横扫。进度按玩家保存在内存中，不会写入存档。退出游戏、换用其他物品或超过 `window` 都会将其重置。横扫不会伤害玩家、目标、盟友、旁观者和标记盔甲架，每个生物承受的是经过该步倍率之后的那一击乘以 `damage`。基础伤害不高于目标上一次所受伤害的一击，会在该步倍率生效之前被伤害冷却丢弃，因此某一步无法将其提高；这只在攻击速度为 2 或更高时才有影响。

`fireSeconds` 让物品每次命中时使目标燃烧所设的秒数，以整秒计，`0` 或更大。`fireSkips` 列出它永不点燃的生物，按 id 或种类填写（例如对骷髅使用 finisher 时为 `"fireSkips": ["#skeleton"]`），写在 `finisher.targets` 中；没有 `fireSeconds` 时它不做任何事，日志会说明。

`finisher` 会在同一刻结束时再施加一次打击，此时游戏自身的攻击已完整命中，包括击退、横扫和耐久损耗。它只作用于此时仍然存活的目标，并且仅限于 `targets` 列出的生物：

```json
{
  "fireSeconds": 150,
  "finisher": {
    "targets": ["minecraft:skeleton", "minecraft:stray", "minecraft:wither_skeleton", "minecraft:bogged"],
    "health": 1.0,
    "damage": 150.0,
    "damageType": "fireworks",
    "push": { "horizontal": 2.0, "vertical": 4.0 }
  }
}
```

| 键           | 必填 | 值                                   | 默认值    | 作用                                                                                                             |
| ------------ | ---- | ------------------------------------ | --------- | ---------------------------------------------------------------------------------------------------------------- |
| `targets`    | 是   | 实体 ID 列表                         |           | 接受终结打击的生物。每个生物都按 ID 列出；种类 `#monster`、`#creature`、`#ambient`、`#water_creature` 也可以使用 |
| `health`     | 否   | 大于 0 的浮点数                      | 无        | 先将目标的生命值设为此值                                                                                         |
| `damage`     | 否   | 大于 0 的浮点数                      | 无        | 然后造成这么多伤害，没有攻击者                                                                                   |
| `damageType` | 否   | 伤害类型名称                         | `generic` | 该伤害的类型。不带命名空间的名称视为 `minecraft:`，因此整合包自定义的伤害类型也可以使用                          |
| `push`       | 否   | `{ "horizontal": 0, "vertical": 0 }` | 无        | 随机向两侧推动，最多 `horizontal`（任一方向），向上推动最多 `vertical`，两者的取值范围都是 0 到 100              |

玩家自己的攻击保持不变，因此被终结打击击杀的生物仍算作玩家击杀：会给予经验和玩家击杀掉落，并且 [生物掉落](04-crafting-loot-and-trade.md#生物掉落) 中的 `damageTypes` 条目会看到终结打击的伤害类型。在该刻结束前死亡或离开世界的目标会被跳过。

```json
{
  "onHit": [
    { "potion": "minecraft:slowness", "duration": 160, "amplifier": 0, "chance": 1.0, "radius": 1.5, "extraDamage": 4.0, "swept": true, "particles": "snowball", "sound": "block.glass.break" }
  ]
}
```

`onHit` 列出每次命中时都要掷骰的效果。每个条目在每次攻击中各自掷一次 `chance`。药水施加给目标；`radius` 大于 0 时，它还会施加给距目标该格数之内的每个生物，但绝不包括玩家、队友、旁观者或标记盔甲架。`extraDamage` 加在目标身上的那一击上，并分别对这些生物造成伤害，因此目标不会被打两次。范围伤害不会再次触发该物品。`swept` 还会把药水施加给被 `sweep` 所伤害的每个生物。

| 键            | 必需 | 值                   | 默认值  | 含义                                                                                    |
| ------------- | ---- | -------------------- | ------- | --------------------------------------------------------------------------------------- |
| `potion`      | 否   | 药水 ID              | 无      | 要施加的效果。只造成伤害时可以省略；既没有 `potion` 也没有 `extraDamage` 的条目会被跳过 |
| `duration`    | 否   | 整数（刻），1 或更多 | `100`   | 效果持续的时间                                                                          |
| `amplifier`   | 否   | 整数，0 或更多       | `0`     | 效果等级减一                                                                            |
| `chance`      | 否   | 浮点数，0 到 1       | `1.0`   | 每次命中的几率                                                                          |
| `radius`      | 否   | 浮点数，0 到 16      | `0`     | `0` 表示只作用于目标                                                                    |
| `extraDamage` | 否   | 浮点数，0 到 100     | `0`     | 加在这一击上，并对半径内的每个生物造成伤害                                              |
| `swept`       | 否   | `true` 或 `false`    | `false` | 同时把药水施加给被 `sweep` 所伤害的生物                                                 |
| `particles`   | 否   | 粒子名称             | 无      | 施加在每个受影响生物身上的粒子，所有客户端都能看到                                      |
| `sound`       | 否   | 声音 ID              | 无      | 在目标处播放一次                                                                        |

`unbreakable` 会移除物品的耐久度，因此它永远不会磨损，也不显示耐久条。`noBlockBreak` 使主手持有该物品时不会破坏方块，生存和创造模式下均如此。两者都对 RDPL 物品和派生物品生效。

```json
{
  "chargeLeap": { "minTicks": 10, "maxTicks": 40, "upward": 1.25, "forward": 1.0, "cooldown": 40, "onGround": true },
  "landingSlam": { "radius": 6, "damage": 32, "minAirTicks": 5, "fullAirTicks": 35, "potion": "mypack:astral_erosion", "duration": 160, "amplifier": 0, "knockback": 3.0, "lift": 0.5, "particles": "explosion_large", "sound": "entity.generic.explode" }
}
```

`chargeLeap` 作用于 `tool` 物品。按住使用键蓄力，松开后玩家会朝所面对的方向冲出，冲力随蓄力时长增加（最多到 `maxTicks`）；在 `minTicks` 之前松开则什么也不发生。蓄力时行走会减速，与拉弓相同。`landingSlam` 作用于任何带有武器键的物品：物品在主手中时会统计滞空时间；滞空至少 `minAirTicks` 后落地时，`radius` 格内的每个生物（玩家、队友、旁观者和标记盔甲架除外）都会受到伤害，伤害为 `damage` 乘以滞空时间与 `fullAirTicks` 之比（至多为 1），并获得药水效果、被推开并抬起。普通跳跃的滞空约为 12 刻，因此除非希望每次跳跃都重击，否则应让 `minAirTicks` 高于此值。两个键相互独立。

| 键                         | 必需 | 值                   | 默认值 | 含义                                                            |
| -------------------------- | ---- | -------------------- | ------ | --------------------------------------------------------------- |
| `chargeLeap.minTicks`      | 否   | 整数，0 或更多       | `10`   | 松开前需要蓄力的刻数，松开后才会冲出                            |
| `chargeLeap.maxTicks`      | 否   | 整数，1 或更多       | `40`   | 满力冲出所需的蓄力刻数；低于 `minTicks` 时会被提高到 `minTicks` |
| `chargeLeap.upward`        | 否   | 浮点数，0 到 8       | `1.25` | 满力时的向上速度                                                |
| `chargeLeap.forward`       | 否   | 浮点数，0 到 8       | `1.0`  | 满力时的向前速度                                                |
| `chargeLeap.cooldown`      | 否   | 整数（刻），0 或更多 | `0`    | 冲出后物品的冷却时间                                            |
| `chargeLeap.onGround`      | 否   | `true` 或 `false`    | `true` | 只有站在地面上时才能开始蓄力和冲出                              |
| `landingSlam.radius`       | 否   | 浮点数，0.5 到 32    | `6`    | 玩家周围的格数                                                  |
| `landingSlam.damage`       | 否   | 浮点数，0 到 1000    | `0`    | 满滞空时间时的伤害                                              |
| `landingSlam.minAirTicks`  | 否   | 整数，1 或更多       | `5`    | 触发重击所需的滞空时间                                          |
| `landingSlam.fullAirTicks` | 否   | 整数，1 或更多       | `35`   | 造成满伤害所需的滞空时间；低于 `minAirTicks` 时会被提高到它     |
| `landingSlam.potion`       | 否   | 药水 ID              | 无     | 施加给每个被击中生物的效果                                      |
| `landingSlam.duration`     | 否   | 整数（刻），1 或更多 | `100`  | 效果的持续时间                                                  |
| `landingSlam.amplifier`    | 否   | 整数，0 或更多       | `0`    | 效果等级减一                                                    |
| `landingSlam.knockback`    | 否   | 浮点数，0 到 16      | `0`    | 从玩家处推开；击退抗性会减弱它                                  |
| `landingSlam.lift`         | 否   | 浮点数，0 到 4       | `0`    | 对每个生物施加的向上推力                                        |
| `landingSlam.particles`    | 否   | 粒子名称             | 无     | 玩家脚下的粒子，所有客户端都能看到                              |
| `landingSlam.sound`        | 否   | 声音 ID              | 无     | 在玩家脚下播放一次                                              |

`bow` 是你自己的弓。每个键都是可选的，一个都不写的弓就是原版的弓。

```json
{
  "type": "bow",
  "durability": 2500,
  "repair": "mypack:tektite_gem_cluster",
  "damage": 1.35,
  "velocity": 1.5,
  "drawTime": 0.3,
  "inaccuracy": 0.5,
  "ammo": ["minecraft:arrow"]
}
```

| 键           | 必需 | 值                             | 默认值 | 作用                                                                                                   |
| ------------ | ---- | ------------------------------ | ------ | ------------------------------------------------------------------------------------------------------ |
| `durability` | 否   | 整数，0 或更多                 | `384`  | 射击多少次后损坏。`0` 永不磨损                                                                         |
| `repair`     | 否   | 物品 ID，或 `#` 加矿物词典名称 | 无     | 在铁砧中用来修复它的物品。像 `#gemRuby` 这样的矿物词典名称可接受该词典名下的任何物品                   |
| `damage`     | 否   | 浮点数，0 或更多               | `1.0`  | 乘以箭的基础伤害。力量附魔照原版叠加在其上                                                             |
| `velocity`   | 否   | 浮点数，0 或更多               | `1.0`  | 乘以箭的速度。箭越快，伤害也越高，与原版相同                                                           |
| `drawTime`   | 否   | 浮点数，0.05 或更多            | `1.0`  | 按比例缩放满拉弓所需的 20 刻。`0.5` 则为 10 刻。拉弓动画随之变化，因此模型的 `pull` 值仍在 0 到 1 之间 |
| `inaccuracy` | 否   | 浮点数，0 或更多               | `1.0`  | 箭偏离的程度。`0` 则笔直飞行                                                                           |
| `ammo`       | 否   | 物品 ID 列表                   | 任意箭 | 只有这些物品能装入弓。不是箭的物品会射出普通箭，并作为普通箭被拾取                                     |

在其他类型物品上使用的弓键会被记入日志并忽略。模型由你决定：与原版弓的模型一样，给它加上常用的 `pull` 与 `pulling` 覆盖即可。

### 派生物品

*物品*

`<namespace>/items/*.json`

派生物品是一个独立的真正物品，其行为取自另一个物品。用 `item` 指定基础物品，写法与实体变种用 `entity` 指定基础实体相同：该文件会得到基础物品的类和字段的一份副本，并以自己的注册名注册。基础物品保持不变。之后可以用 `components` 修改物品的属性数据，用 `set` 修改真正的字段，用 `returns` 让方法返回固定值，并用 `addTo` 把该物品加入模组的某个集合。它只适用于物品：以方块物品为基础时会记录日志并略去，没有派生方块。该物品的模型与其他物品一样，取自 `assets/<ns>/models/item/<name>.json`。

```json
{
  "item": "minecraft:iron_pickaxe",
  "name": "Tempered Pickaxe",
  "components": {
    "minecraft:max_damage": 2000,
    "minecraft:rarity": "epic",
    "minecraft:enchantment_glint_override": true
  },
  "set": {
    "toolMaterial": { "set": { "enchantability": 30 } }
  },
  "returns": {
    "hasEffect": true
  }
}
```

| 键            | 必需 | 值                                 | 默认值 | 作用                                                                                                                           |
| ------------- | ---- | ---------------------------------- | ------ | ------------------------------------------------------------------------------------------------------------------------------ |
| `item`        | 是   | `<mod>:<item>`                     |        | 要复制的物品。派生物品加载时它必须已经注册，因此对于提供它的模组请使用 `requires`                                              |
| `components`  | 否   | 组件名到值的对象                   | 无     | 修改物品的属性数据。见下方的 `components`                                                                                      |
| `set`         | 否   | 点分字段路径到值的对象             | 无     | 写入副本的真正字段。见下方的 `set`                                                                                             |
| `returns`     | 否   | 方法名到常量的对象                 | 无     | 让副本的方法返回一个常量。见下方的 `returns`                                                                                   |
| `calls`       | 否   | 方法名到脚本的对象                 | 无     | 方法被调用时运行一段脚本。见下方的 `calls`                                                                                     |
| `addTo`       | 否   | `<fully.qualified.Class>.<member>` | 无     | 把新物品加入另一个类的静态集合。见下方的 `addTo`                                                                               |
| `name`        | 否   | 文本                               | 无     | 显示名称，与实体变种相同。它会成为 `minecraft:item_name` 组件。`returns` 中针对 `getName` 的设置优先于它，并会在日志中给出警告 |
| `creativeTab` | 否   | 标签页名称                         | 无     | 它出现在哪个标签页中                                                                                                           |
| `requires`    | 否   | 模组 ID 的数组                     | 无     | 列出的模组未加载时，该物品会被略去                                                                                             |
| `inherits`    | 否   | 父物品文件                         | 无     | 继承父级的键。子级的 `components`、`set` 或 `returns` 会整体替换父级的同名对象，而不是合并                                     |

这些键在派生物品上保持其通常的含义：`curioSlot`（及其旧名 `bauble`）、`wornEffects`、`wornAttributes`、`weight`、`attackReach`、`sweep`、`combo`、`fireSeconds`、`fireSkips`、`onHit`、`unbreakable`、`noBlockBreak`、`finisher`、`landingSlam`、`cooldown`、`firework`、`runs`、`script`、`scriptFile` 和 `needs`。带有 `cooldown`、`firework`、`runs`、`script`、`scriptFile` 或 `needs` 的派生物品会在空中或方块上右键时运行它们，位于基础物品自身用法之后；返回 `"cancel"` 的脚本会跳过冷却。

以下键在派生物品上不起作用，因为它们属于副本所没有的 RDPL 物品类。每个出现的键都会记录一次日志并被忽略：`type`、`variants`、`runs`、`script`、`cooldown`、`rolls`、`rollStore`、`locates`、`locator`、`sleepingBag`、`firework`、`container`、`upgrade`、`portway`、`eat`、`alwaysEdible`、`useDuration`、`material`、`toolClass`、`slot`、`crop`、`soil`、`potionTypes`、`attackSpeed`、`rocket`、`passesTurn`、`record`、`seasonClock` 和 `holds`。它们的效果（如果有）已经在基础物品中，或者你可以用 `components`、`set` 和 `returns` 自行编写。

#### 字段与方法的命名

字段和方法使用原版名称来书写，例如 `tier`、`isFoil`、`getEnchantmentValue`。系统先在基础物品的类中查找该名称，然后依次在其上层的每个父类中查找，并使用第一个匹配项。对于方法，接口中的默认方法最后才会被查找。

有多个参数列表的方法，必须在括号中写明参数类型，使用简单类名且不加空格：`getName(ItemStack)`，两个参数则写作 `name(type,type)`。如果只有一个方法使用该名称，直接写名称即可。名称有歧义时，日志会列出所有可选项。与任何方法都不匹配的名称会记录日志，并略去该条目。

为了让为其他版本编写的资源包依然可以读取，以下旧名称会被当作别名接受：

| 位置      | 别名                    | 读作                                  |
| --------- | ----------------------- | ------------------------------------- |
| `set`     | `toolMaterial`          | `tier`                                |
| `set`     | `enchantability`        | 工具等级内的 `enchantmentValue`       |
| `set`     | `maxUses`               | 工具等级内的 `uses`                   |
| `set`     | `efficiency`            | 工具等级内的 `speed`                  |
| `returns` | `hasEffect`             | `isFoil(ItemStack)`                   |
| `returns` | `getItemEnchantability` | `getEnchantmentValue()`               |
| `returns` | `getContainerItem`      | `getCraftingRemainingItem(ItemStack)` |

#### `components`

1.21.1 的物品大多数数值并不是字段，而是数据组件：承受多少伤害、稀有度、是否有附魔光效、能否附魔、工具能采集什么。`components` 是一个对象，键为组件名，值为该组件的数值。每个值都由该组件自己的编解码器读取，因此写法与数据包物品或 `/give` 命令中的写法完全相同，即 JSON 格式。`"minecraft:max_damage": 2000` 设定工具可承受的耐久，而 `"minecraft:tool": { ... }` 则会整体写入一个工具组件及其规则。组件名就是注册的组件名，模组注册的组件同样适用。

各组件的初始值来自基础物品，此处写的每一项都会替换其中的一个。值为 `null` 时会从副本中移除该组件，例如 `"minecraft:tool": null` 可以做出一个挖掘速度不比徒手快的镐子。组件名若不是带有编解码器的组件，或其编解码器不接受该值，则会以编解码器自己的信息记录日志，并略去该条目，其余条目照常生效。

工具和盔甲的属性在构建物品时就已读入组件，因此修改 `tier` 对象并不会改变它们。应当改为在 `components` 中写入 `minecraft:max_damage`、`minecraft:tool`、`minecraft:attribute_modifiers` 等。

#### `set`

`set` 只用于真正的字段：是一个对象，键为点分的字段路径，值为要写入的数值。`"tier": ...` 会在副本上写入字段 `tier`。`"tier.enchantmentValue": 30` 会进入 `tier` 所持有的对象并在其中写入。静态字段永远不会被写入，因为那样所有物品都会共享这一改动。凡是属于组件的内容都应写在 `components` 中，而不是这里。

| JSON 值              | 字段类型                                          | 说明                                                                            |
| -------------------- | ------------------------------------------------- | ------------------------------------------------------------------------------- |
| 数字                 | `int`、`long`、`short`、`byte`、`float`、`double` | 整数类型只接受整数，且值必须在该类型的范围内                                    |
| `true`、`false`      | `boolean`                                         |                                                                                 |
| 字符串               | `String`、`char`                                  | `char` 接受只含一个字符的字符串                                                 |
| 字符串               | 枚举                                              | 常量名，大小写均可                                                              |
| 字符串               | 工具等级（tier）                                  | 原版等级名，不带冒号：`wood`、`stone`、`iron`、`gold`、`diamond` 或 `netherite` |
| 字符串               | `ResourceLocation`                                | `mod:name`                                                                      |
| 字符串               | `Component`                                       | 纯文本，按原样显示                                                              |
| 字符串               | `ItemStack`                                       | 以资源包其他地方书写堆叠的方式来写。不能为空                                    |
| 字符串               | 注册表条目，如 `Item`、`Block`、`Potion`          | 注册名。必须已经注册。这些类型的 `Holder<T>` 和 `Supplier<T>` 字段同样适用      |
| 数组                 | 数组，或 `List`、`Set`、`Collection`              | 每个元素都遵循本表。集合字段会被整体替换，从不追加                              |
| 对象                 | 其他任何对象                                      | 嵌套对象，见下文                                                                |
| 字符串 `<ns>:<item>` | 其他任何对象                                      | 复用该派生物品在同一路径上构建的对象，见下文                                    |
| 字符串 `#<ns>:<tag>` | `TagKey` 字段                                     | 该字段所属注册表的标签，例如物品标签 `#c:ingots/iron`                           |

字符串可以指定的注册表包括物品、方块、流体、实体类型、药水效果、药水、音效、属性、盔甲材料、乐器、粒子类型和附魔。附魔要等世界运行后才会查找。

**嵌套对象。** `set` 下的 JSON 对象与文件本身有相同的三个键：`set`、`returns` 和 `addTo`。它修改的是字段所持对象的一份副本，因此基础物品以及与之共享该对象的其他一切都保持原样。这是写时复制：只有你所写路径上的对象会被复制，其他字段仍指向与基础物品相同的对象。

工具等级会被复制为一个新的等级，并保留修复材料。它的字段包括 `uses`、`speed`、`attackDamageBonus` 和 `enchantmentValue`。`tier` 字段也接受普通的等级名，因此 `"tier": "netherite"` 无需复制即可设置它。只有在需要新数值时，才把等级写成对象。其他任何枚举作为嵌套对象都会被拒绝，来自 `java.` 包的对象同样如此。不会深入数组和集合：路径无法穿过它们，集合字段则由 JSON 数组整体替换。

记录类（record）不会作为对象被复制，但点分路径可以穿过它：记录会以新值重新构建并放回原处。`"set": { "someRecord.size": 3 }` 即是如此。若名称不是该记录的字段，则会记录日志。

在对象的位置上写入字符串 `"<ns>:<item>"`，会复用该派生物品在同一路径上的对象。这样两个派生物品可以共享同一个工具等级，且被指名的那个会先构建。

#### `returns`

`returns` 是一个对象，键为方法名，值为该方法现在返回的常量。副本会覆盖该方法并返回这个值。数字、布尔值和字符串直接写入。`Component` 写纯文本，枚举写其常量名，物品堆叠或注册表条目则以字符串形式写出其名称。它们会在所有物品注册完成后再查找，因此可以指向一个之后才加载的物品。到最后仍未注册的名称会记录日志，基础行为保持不变。

当方法是静态的、final 的、私有的、位于基础物品包之外的包级私有方法，或没有返回值时，该方法会被拒绝，并略去该条目。类型不符的常量同样会被拒绝。`returns` 下的嵌套对象仅适用于无参数的方法：它是该方法返回值的副本，修改方式与嵌套的 `set` 对象相同，而方法返回的就是这份副本。

#### `calls`

`calls` 会在游戏调用某个方法时运行一段脚本，而不是返回常量。键的写法与 `returns` 相同，方法名有重载时写明参数类型。每个值都是一段与其他 RDPL 脚本相同的脚本：内联代码用 `script`，位于 `scripts/` 下的文件用 `scriptFile`。

```json
{
  "item": "minecraft:iron_pickaxe",
  "name": "Script Pick",
  "calls": {
    "use": { "scriptFile": "scripts/items/pick_use.js" },
    "getDestroySpeed(ItemStack,BlockState)": { "script": "args[0].getCount() > 0 ? 12.5 : 1" }
  }
}
```

| 名称   | 脚本能拿到的内容                                                             |
| ------ | ---------------------------------------------------------------------------- |
| `self` | 物品本身                                                                     |
| `args` | 方法参数按顺序组成的 JavaScript 数组                                         |
| `rdpl` | 脚本 API。其世界为参数中的世界（如果有），否则为主世界；其玩家为参数中的玩家 |

脚本结束时的值会成为方法的结果，并按返回类型进行转换：数字类型给出数字，布尔类型给出 `true` 或 `false`，对象类型给出正确类的对象，物品堆叠、枚举或注册表条目则给出字符串，与 `returns` 的读取方式相同。脚本以 `undefined` 结束、运行失败，或返回类型不对的值时，基础方法照常运行，日志会对每个方法记录一次。没有返回值的方法在这里同样允许：由脚本代替它运行，只有脚本失败时才运行基础方法。

脚本只在逻辑服务端上运行。若方法是在客户端被调用的，则运行基础方法。静态、final、私有或位于基础包之外的包级私有方法会被拒绝，并略去该条目。同一方法若同时出现在 `returns` 和 `calls` 中，则 `calls` 优先，日志会对此说明。

#### `addTo`

`addTo` 的写法为 `<fully.qualified.Class>.<member>`。成员可以是静态的 `Collection` 字段，也可以是不带参数的静态 getter，并写上空括号，例如 `com.example.Registry.items()`。所有物品注册完成后，若新物品尚未在该集合中，则将其加入；并且只有当集合的元素类型接受该物品时才会加入。当模组自行维护一份物品列表时使用它，这样副本就会被与原物品同样对待。在嵌套的 `set` 对象中，同名的键会把该对象（例如一个工具等级）加入某个集合。

#### 副本不会获得的内容

副本是一个独立的对象，只复制了基础物品的字段，因此以下内容不会被带过去：

- 同一性检查，如 `== Items.IRON_PICKAXE`，以及 `getClass` 比较。检测基础物品的代码无法识别该副本。
- 以基础物品为键的注册：它的模型、颜色处理器、标签、JEI 条目和配方。请为副本单独提供。
- 构造函数的副作用，例如基础物品构造函数所做的注册。
- 未在 `set` 中指名的字段。可变字段仍与基础物品共享，因此一方的列表或映射就是另一方的同一个列表或映射。

#### 顺序与 requires

以另一个派生物品为基础，或复用了另一个派生物品对象的派生物品，会在它之后构建。若派生物品之间形成循环依赖，它们全部都会记录日志并被略去。`requires` 不满足的派生物品会被跳过，因此来自其他模组的基础物品需要相同的 `requires`。已注册的物品名称会被跳过。

有三种情况会整体略去该物品：基础物品不存在、基础物品是方块物品，或基础类是 final 的。

#### 示例：自定义钻头

Immersive Engineering 把每个钻头头部的数值保存在一个对象 `perms` 中，该对象由头部物品持有。派生物品会在写入前先复制这个对象，因此自定义的钻头头部无需代码或脚本。复制 IE 的钢制头部，再设置你想要的数值。钻头接受任何是钻头头部的物品，所以新头部可以像 IE 自带的头部一样装入钻机。

`data/mypack/items/drillhead_tungsten.json` 是物品文件：

```json
{
  "item": "immersiveengineering:drillhead_steel",
  "requires": ["immersiveengineering"],
  "name": "Tungsten Drill Head",
  "set": {
    "perms.drillSize": 5,
    "perms.drillDepth": 2,
    "perms.drillSpeed": 14.0,
    "perms.drillAttack": 9.0,
    "perms.maxDamage": 20000,
    "perms.texture": "mypack:item/drill_tungsten",
    "perms.repairMaterial": "#c:ingots/iron",
    "perms.drillLevel": "netherite"
  }
}
```

资源包除物品文件外还需要两个纹理文件。两者都是对 IE 纹理的重新着色，因此资源包不附带 PNG。

`assets/mypack/textures/item/drillhead_tungsten.png.json` 是头部的图标。物品像资源包中的任何物品一样从该纹理获取模型。

```json
{
  "extends": "immersiveengineering:textures/item/drillhead_steel.png",
  "tint": { "from": "#2A0A3A", "to": "#E8A0FF" }
}
```

`assets/mypack/textures/item/drill_tungsten.png.json` 是钻头在头部上绘制的纹理。

```json
{
  "extends": "immersiveengineering:textures/item/drill_diesel.png",
  "tint": { "from": "#2A0A3A", "to": "#E8A0FF" }
}
```

各条目的作用：

| 条目                   | 改变的内容                                                                      |
| ---------------------- | ------------------------------------------------------------------------------- |
| `perms.drillSize`      | 钻头破坏区域的宽度和高度，以方块计                                              |
| `perms.drillDepth`     | 向下破坏的方块数                                                                |
| `perms.drillSpeed`     | 挖掘速度                                                                        |
| `perms.drillAttack`    | 攻击伤害                                                                        |
| `perms.maxDamage`      | 头部损坏前可承受的磨损量                                                        |
| `perms.texture`        | 钻头为此头部绘制的纹理：`textures/` 下的 `mod:path`，不含文件夹和 `.png`        |
| `perms.repairMaterial` | 可修复该头部的物品。以 `#` 开头的字符串是物品标签                               |
| `perms.drillLevel`     | 挖掘等级，原版等级名：`wood`、`stone`、`iron`、`gold`、`diamond` 或 `netherite` |

`perms` 是头部物品的一个字段，因此 `set` 会进入其中并先将其复制。IE 的钢制头部保留自己的数值。

头部的提示显示 5x5x2、等级 `netherite`、速度 14、攻击 9 和耐久 20000，钻头会绘制新纹理。若要改变等级本身，写入普通的等级名。`perms.drillLevel` 下的对象会复制出一个带有你数值的等级，但提示仍显示其来源等级的名称，例如 `diamond`。

给自己头部和装有它的钻机：

```
/give @s mypack:drillhead_tungsten
/give @s immersiveengineering:drill[immersiveengineering:items=[{slot:0,item:{id:"mypack:drillhead_tungsten",count:1}}]]
```

副本不会获得 IE 钢制头部的配方，因此请为新头部另行提供配方。

#### 派生方块

`<namespace>/blocks/*.json`

派生方块是一个真正的新方块，其行为来自另一个方块。它的写法与派生物品相同，只是把 `item` 换成 `block`：该文件会得到基础方块的类及其字段的副本，使用自己的注册名，基础方块保持不变。`blocks/` 中带有 `block` 键的文件会被读作派生方块。副本拥有自己的方块状态，其属性和默认状态与基础方块相同；除非基础方块指定了掉落表名，否则使用自己的掉落表名。系统还会生成方块状态、物品模型和掉落表，因此它的外观与基础方块一致，并会掉落它自己。

```json
{
  "block": "minecraft:stone",
  "set": { "properties.destroyTime": 12.0, "explosionResistance": 60.0 }
}
```

| 键            | 必需 | 值                                 | 默认值 | 作用                                                                                                                               |
| ------------- | ---- | ---------------------------------- | ------ | ---------------------------------------------------------------------------------------------------------------------------------- |
| `block`       | 是   | `<mod>:<block>`                    |        | 要复制的方块。派生方块加载时它必须已经注册，因此对于提供它的模组请使用 `requires`                                                  |
| `set`         | 否   | 点分字段路径到值的对象             | 无     | 写入副本的字段，写法与派生物品上的 `set` 相同。它在构建方块状态之前应用                                                            |
| `returns`     | 否   | 方法名到常量的对象                 | 无     | 让副本的方法返回一个常量，写法与派生物品上的 `returns` 相同                                                                        |
| `calls`       | 否   | 方法名到脚本的对象                 | 无     | 游戏调用副本的某个方法时运行一段脚本，写法与派生物品上的 `calls` 相同，例如 `useWithoutItem`。脚本不返回任何值时，基础行为照常运行 |
| `name`        | 否   | 文本                               | 无     | 方块及其物品的显示名称。对方块而言，`returns` 中针对 `getName` 的设置优先                                                          |
| `creativeTab` | 否   | 标签页名称                         | 无     | 列出该方块物品的创造模式标签页                                                                                                     |
| `addTo`       | 否   | `<fully.qualified.Class>.<member>` | 无     | 把新方块加入另一个类的静态集合，写法与派生物品上的 `addTo` 相同                                                                    |
| `requires`    | 否   | 模组 ID 的数组                     | 无     | 列出的模组未加载时，该方块会被略去                                                                                                 |
| `inherits`    | 否   | 父方块文件                         | 无     | 继承父级的键。子级的 `set` 会整体替换父级的同名对象，而不是合并                                                                    |

字段和方法的名称、嵌套对象，以及副本不会获得的内容，其规则与上面的派生物品相同。已注册的方块名会被略去。对于派生方块，下面日志表中写着 `Derived item {}` 的行改为 `Derived block {}`。

资源包中 `container` 或检测器方块的副本，行为与其基底相同，但容器链接不会被继承：它们仍属于基底。检测器副本会触发基底的检测器名称。日志会对这两点发出警告。

#### 日志消息

`{}` 代表日志填入的名称或数值。

| 消息                                                                                                                      | 含义                                                               |
| ------------------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------ |
| `Derived item {} names no item to copy, ignoring it`                                                                      | `item` 缺失或不是物品名称                                          |
| `The {} of derived item {} is not an object, so it is treated as empty`                                                   | `set`、`returns`、`calls` 或 `components` 不是对象                 |
| `The derived item {} sets {}, which needs an RDPL item class, so the key is ignored`                                      | 派生物品上有上表中的某个键                                         |
| `An item named {} is already registered, skipping the pack definition`                                                    | 注册名已被占用                                                     |
| `Derived item {} is based on {}, which nothing registers, leaving it out`                                                 | 基础物品不存在，为其模组添加 `requires`                            |
| `Derived item {} is based on {}, a block item, and derived blocks are not supported, leaving it out`                      | 基础物品是方块物品                                                 |
| `A block named {} is already registered, skipping the pack definition`                                                    | 派生方块的注册名已被占用                                           |
| `An item named {} is already registered, the derived block keeps no item of its own`                                      | 方块物品的注册名已被占用，因此该方块没有自己的物品                 |
| `Derived block {} has no item, because its base {} has no block item, leaving it out`                                     | 基础方块没有可复制的物品，因此派生方块也没有物品                   |
| `Derived block {} could not make its item, leaving it out`                                                                | 某个错误中断了方块物品的创建，随后是堆栈跟踪                       |
| `Derived block {} found no blockstate of {} to copy, so it draws as the missing model`                                    | 无法读取基础方块的方块状态文件                                     |
| `Registered {} derived block(s) from packs`                                                                               | 汇总行，含制作的派生方块数量                                       |
| `Derived item {} is based on {}, a final class, so it cannot be copied`                                                   | 基础类是 final 的                                                  |
| `Could not make a class for derived item {}`                                                                              | 副本的类定义失败，堆栈跟踪紧随其后                                 |
| `Derived item {} could not be made, leaving it out`                                                                       | 其他错误导致该物品无法生成，堆栈跟踪紧随其后                       |
| `Derived items depend on each other in a loop, {}{}, leaving them out`                                                    | 基础或复用对象形成循环，其中每个物品都被略去                       |
| `Derived item {} gives both a name and returns for {}, the returns wins`                                                  | 同时设置了 `name` 和 `returns` 中的 `getName`                      |
| `Derived item {} could not take its components, the base components stay: {}`                                             | 应用物品的 `components` 失败，原因紧随其后                         |
| `Derived item {} sets the component {}, which is no component with a codec, leaving it out`                               | `components` 中的名称不是注册的组件，或该组件没有编解码器          |
| `Derived item {} sets the component {} to {}, which is {}, leaving it out`                                                | 组件的编解码器拒绝了该值，其自身的信息紧随其后                     |
| `{} has no field named {}`                                                                                                | `set` 中的某个路径没有对应字段                                     |
| `{} has no method named {}`                                                                                               | `returns` 或 `calls` 中的某个名称与任何方法都不匹配                |
| `{} has several methods named {} ({}), name one with its parameter types`                                                 | 重载方法需要写成 `name(type,type)`                                 |
| `Derived item {} returns a constant for {} twice, leaving the second out`                                                 | 两个 `returns` 键指向同一个方法                                    |
| `Derived item {} returns a constant for {}, which {}, leaving it out`                                                     | 方法被拒绝：它是静态的、final 的、私有的、包级私有的，或没有返回值 |
| `Derived item {} returns {} for {}, which is {}, leaving it out`                                                          | 常量的类型与方法不符                                               |
| `Derived item {} returns {}, which is not registered, the base behavior stays`                                            | `returns` 中的物品堆叠或注册表条目指向从未注册的内容               |
| `Derived item {} returns an object for {}, which takes arguments, and only methods without arguments can, leaving it out` | 在带参数的方法上使用了嵌套对象                                     |
| `Derived item {} returns an object for {}, which has no object to copy, leaving it out`                                   | 没有可复制的源对象                                                 |
| `Derived item {} returns an object for {}, which returns nothing to copy, leaving it out`                                 | 方法在基础物品上返回了 null                                        |
| `Derived item {} calls a script for {}, which {}, leaving it out`                                                         | 该方法被拒绝：它是静态、final、私有或包级私有的                    |
| `Derived item {} calls {} without a valid script or scriptFile, leaving it out`                                           | `calls` 的值不是只含一个 `script` 或 `scriptFile` 的对象           |
| `Derived item {} gives {} in both returns and calls, the calls wins`                                                      | 同一方法同时出现在 `returns` 和 `calls` 中，只运行脚本             |
| `Derived item {} calls a script for {} twice, leaving the second out`                                                     | 两个 `calls` 键指向同一方法                                        |
| `Derived item {} calls a script for {}, but its script failed, so the base behavior runs`                                 | 脚本未能编译或抛出错误，每个方法记录一次                           |
| `Derived item {} calls a script for {}, but its script returned {}, which is not a {}, so the base behavior runs`         | 返回值无法转换为方法的返回类型，每个方法记录一次                   |
| `Derived item {} could not read {} to copy it, leaving it out: {}`                                                        | 在基础物品上调用该方法失败                                         |
| `Derived item {} could not set {}, leaving it out: {}`                                                                    | 写入字段失败，原因紧随其后                                         |
| `Derived item {} sets below {}, which holds nothing, leaving it out`                                                      | 路径经过一个为 null 的字段                                         |
| `Derived item {} sets {}, but static fields are shared by every item, not written, leaving it out`                        | 路径终止于静态字段                                                 |
| `Derived item {} sets {} to an object, but it holds nothing to copy, leaving it out`                                      | 嵌套对象所在的字段为 null                                          |
| `{} sets {} to {}, which is {}, leaving it out`                                                                           | 值与字段类型不符，见值表                                           |
| `Derived item {} sets {} to the object of {}, which is no derived item that built a {} there, leaving it out`             | 被复用的对象在该路径上不存在                                       |
| `Derived item {} reaches {} through an array or collection, but paths do not go through arrays, leaving it out`           | 路径或嵌套对象穿入了数组或集合                                     |
| `Derived item {} changes {}, a {}, which cannot be copied, leaving it out`                                                | 作为嵌套对象的枚举、记录，或 `java.` 对象                          |
| `Derived item {} sets {}, but there is no field named {} there, leaving it out`                                           | 穿过记录的路径中，有一个名称不是该记录的字段                       |
| `Derived item {} sets {}, but paths do not go through {}, leaving it out`                                                 | 路径穿入了不含记录的记录字段                                       |
| `Derived item {} has an unknown key {} under {}, ignoring it`                                                             | 嵌套对象中有 `set`、`returns` 和 `addTo` 之外的键                  |
| `The {} of {} in derived item {} is not an object, so it is treated as empty`                                             | 嵌套的 `set` 或 `returns` 不是对象                                 |
| `Could not make a material named {} for derived item {}`                                                                  | 工具等级的副本创建失败                                             |
| `Derived item {} adds itself to {}, which is not written <Class>.<member>, leaving it out`                                | `addTo` 缺少类和成员                                               |
| `Derived item {} adds itself to {}, which is no static field or static getter without arguments, leaving it out`          | 找不到该成员                                                       |
| `Derived item {} adds itself to {}, which holds no collection, leaving it out`                                            | 该成员不是集合                                                     |
| `Derived item {} adds itself to {}, which holds {}, not {}, leaving it out`                                               | 集合的元素类型不接受该物品                                         |
| `Derived item {} could not be added to {}: {}`                                                                            | `addTo` 失败，例如类不存在                                         |
| `{} sets {} to {}, which is not a tag of a known registry, leaving it out`                                                | `#` 字符串出现在标签字段上，但注册表无法构建它所指的标签           |
| `Registered {} derived item(s) from packs`                                                                                | 汇总行，含制作的物品数量                                           |

[目录](../../HOWTO.md#简体中文) · [← 上一页](02-how-packs-work.md) · [下一页 →](03-blocks-and-items-2.md)
