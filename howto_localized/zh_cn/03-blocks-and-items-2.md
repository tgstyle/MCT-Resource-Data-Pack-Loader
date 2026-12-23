[目录](../../HOWTO.md#简体中文) · [← 上一页](03-blocks-and-items-1.md) · [下一页 →](04-crafting-loot-and-trade.md)

## 物品

*方块与物品*

`<namespace>/items/*.json`

文件的路径就是物品的注册名，所以 `mypack/items/ruby.json` 会注册 `mypack:ruby`。`variants` 内的键为该物品的各个元数据值命名，每个键对应的模型位于 `models/item/ruby/<key>.json`。

下面一次性展示了所有的键。实际的文件只写需要的那些。标明了适用于某一类型的键，只有该类型才会读取。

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
  "sleepingBag": true,
  "container": "minecraft:glass_bottle",
  "crop": "mypack:ruby_crop",
  "soil": "minecraft:farmland",
  "potionTypes": ["mypack:ruby_tonic"],
  "rocket": "mypack:supply_rocket",
  "attackReach": 5.0,
  "sweep": { "shape": "arc", "reach": 4.0, "angle": 90.0, "damage": 0.5 },
  "combo": { "window": 40, "steps": [{ "damage": 1.0 }, { "damage": 1.5 }] },
  "fireSeconds": 10,
  "finisher": { "targets": ["minecraft:skeleton"], "health": 1.0, "damage": 150.0, "damageType": "fireworks", "push": { "horizontal": 2.0, "vertical": 4.0 } },
  "chargeLeap": { "minTicks": 10, "maxTicks": 40, "upward": 1.25, "forward": 1.0, "cooldown": 40, "onGround": true },
  "landingSlam": { "radius": 6, "damage": 32, "minAirTicks": 5, "fullAirTicks": 35, "potion": "mypack:astral_erosion", "duration": 160, "amplifier": 0, "knockback": 3.0, "lift": 0.5, "particles": "explosion_large", "sound": "entity.generic.explode" },
  "fallImmune": true,
  "explosionResistance": 0.1,
  "knockbackResistance": 0.6,
  "attractItems": { "radius": 6.0, "strength": 0.004 },
  "heldSound": "mypack:beam_hum",
  "onHit": [{ "potion": "minecraft:slowness", "duration": 160, "amplifier": 0, "chance": 1.0, "radius": 1.5, "extraDamage": 4.0, "swept": true, "particles": "snowball", "sound": "block.glass.break" }],
  "unbreakable": false,
  "noBlockBreak": false,
  "rollStore": "dice_total",
  "locates": "Village",
  "passesTurn": false,
  "bauble": "ring",
  "wornEffects": [{ "potion": "minecraft:night_vision", "amplifier": 0, "ambient": false, "showParticles": false }],
  "wornAttributes": [{ "attribute": "generic.maxHealth", "amount": 2.0, "operation": 0 }],
  "needs": { "advancement": "mypack:story/ruby", "team": "miners" },
  "requires": ["mypack"],
  "variants": {
    "ruby_apple": {
      "meta": 0,
      "maxSize": 64,
      "rarity": "rare",
      "healAmount": 6,
      "saturation": 0.8,
      "oreDict": ["foodRuby"],
      "potion": "minecraft:speed,600,1",
      "potions": [{ "potion": "minecraft:regeneration", "duration": 100, "amplifier": 0, "chance": 50 }]
    },
    "dried_ruby_apple": { "meta": 1, "healAmount": 3, "saturation": 0.4 }
  }
}
```

### 物品类型

*物品*

| 类型                | 得到什么                                                                                                  |
| ------------------- | --------------------------------------------------------------------------------------------------------- |
| `basic`             | 普通物品。缺少 `type` 时使用                                                                              |
| `food`              | 食用，带有饥饿值和饱和度                                                                                  |
| `drink`             | 饮用而不是食用，返还一个空容器                                                                            |
| `tool`              | 由材料制成的镐、斧、锹或剑                                                                                |
| `armor`             | 由材料制成的头盔、胸甲、护腿或靴子                                                                        |
| `seed`              | 种下你的某种作物                                                                                          |
| `potion`            | 使用时施加你的药水效果                                                                                    |
| `portway`           | 前往传送通道：打开列出所有站点的菜单，或前往已绑定的那个。见[传送通道](03-blocks-and-items-1.md#传送通道) |
| `potion_bottle`     | 容纳你的药水类型，并在创造模式标签页中显示它们                                                            |
| `container_upgrade` | 把已放置的容器变成更大的容器，并保留其中的内容。见[升级容器](03-blocks-and-items-1.md#升级容器)           |
| `rocket`            | 在发射台上放置你的某个 Galacticraft 火箭变种                                                              |
| `record`            | 在唱片机中播放的音乐唱片。它的 `jukebox` 键见下文                                                         |
| `bow`               | 一把有自己耐久、修复材料、箭伤害、箭速、拉弓时间和散布的弓。它的各个键写在下方                            |

`potion_bottle` 用 `potionTypes` 列出它能容纳的内容，这是一个药水类型名称数组，如 `["mypack:ruby_tonic"]`。列表为空的物品不会注册任何东西，日志会说明这一点。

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

`rocket` 用 `rocket` 指定它所放置的实体变种。它需要 Galacticraft，没有 Galacticraft 或没有 `rocket` 时不会注册任何东西，日志会说明这一点。参见实体变种中的 Galacticraft 火箭。

`record` 是一张音乐唱片。它的 `jukebox` 对象指定歌曲名称，以及它在唱片机中的行为。

```json
{
  "type": "record",
  "jukebox": {
    "sound": "mypack:song_one",
    "ticks": 2400,
    "comparator": 7
  }
}
```

| 键                   | 必需 | 值             | 默认值               | 作用                                                                                                                                    |
| -------------------- | ---- | -------------- | -------------------- | --------------------------------------------------------------------------------------------------------------------------------------- |
| `jukebox.sound`      | 是   | 声音 id        | 无                   | 唱片机播放的歌曲。缺少它时会记录错误，且该物品不会注册                                                                                  |
| `jukebox.ticks`      | 否   | 整数，1 或更大 | 歌曲永远不会自行结束 | 歌曲的长度，以游戏刻计。1.12.2 忽略它，因为 1.12.2 的唱片机从不结束一首歌                                                               |
| `jukebox.comparator` | 否   | 0 到 15        | 见下文               | 比较器从装有该唱片的唱片机读取的信号等级。省略时，1.12.2 保留原版等级，1.20.1 及更高版本则为 1。超出 0 到 15 的值会记录日志，并视为省略 |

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

带有 `locates` 的普通物品就是定位指南针。右键会查找该名称最近的地点并让物品指向那里，持有者会得知指针停在了哪里。名称可以是像 `Village` 这样的原版结构、像 `minecraft:river` 这样的生物群系 ID，或用 `locateAs` 注册的名称。该物品的堆叠上限为 1，`cooldown` 决定它在多长时间内拒绝再次搜索。

`<namespace>/items/*.json`

```json
{
  "locates": "Village",
  "cooldown": 100,
  "variants": {
    "seeker": {
      "meta": 0,
      "maxSize": 1
    }
  }
}
```

目标保存在物品堆中，因此物品会一直指向它，直到下一次右键，在其他维度则会旋转。指针由物品自己的模型绘制，使用与原版指南针相同的 `angle` 覆盖，每帧一项：

`assets/mypack/models/item/seeker/seeker.json`

```json
{
  "parent": "item/generated",
  "textures": {
    "layer0": "mypack:items/seeker_16"
  },
  "overrides": [
    { "predicate": { "angle": 0.0 }, "model": "mypack:item/seeker_16" },
    { "predicate": { "angle": 0.03125 }, "model": "mypack:item/seeker_17" },
    { "predicate": { "angle": 0.0625 }, "model": "mypack:item/seeker_18" }
  ]
}
```

带有 `sleepingBag` 的普通物品就是睡袋。夜里右键单击实心方块的顶面，持有者会躺在上方的方块上。使用条件与床相同：必须是夜晚，所在维度允许睡觉，且八格内没有敌对生物。所有玩家都入睡时会跳过夜晚，与床一样。醒来不会改变重生点，睡袋也会留在物品栏中。`cooldown` 可防止它被连续使用。

### 物品文件键

*物品*

`<namespace>/items/*.json`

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
  ]
}
```

```json
{
  "locates": "Village",
  "locatesEye": true,
  "locatesSound": "minecraft:entity.endereye.launch",
  "locatesRange": 2000,
  "variants": {
    "seeker": { "meta": 0, "maxSize": 1 }
  }
}
```

以 `#` 开头的 `locates` 名称是标签，但本版本没有结构标签，因此该物品会在没有 `locates` 的情况下注册，并在日志中说明。

| 键                    | 必需              | 值                                                           | 默认值               | 作用                                                                                                                                                                                                                                                                                                                                                                                                              |
| --------------------- | ----------------- | ------------------------------------------------------------ | -------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `variants`            | 是                | 变种名称到变种的对象                                         |                      | 每个元数据值一个条目。键为该值在方块状态、模型路径和语言键中命名。注册名来自文件自身的路径                                                                                                                                                                                                                                                                                                                        |
| `type`                | 否                | 上述类型之一                                                 | `basic`              | 物品采用的类型                                                                                                                                                                                                                                                                                                                                                                                                    |
| `creativeTab`         | 否                | 标签页名称                                                   | 无                   | 它出现在哪个标签页中                                                                                                                                                                                                                                                                                                                                                                                              |
| `material`            | tool、armor       | 材料名称                                                     | 无                   | 它由你的哪种材料制成                                                                                                                                                                                                                                                                                                                                                                                              |
| `toolClass`           | 工具              | `pickaxe`、`axe`、`shovel`、`sword`、`hoe`                   | 无                   | 工具的种类。`hoe` 是由该材料制成的原版锄头：它的耕地方式与游戏原版锄头相同，且 `attackSpeed` 不适用于它                                                                                                                                                                                                                                                                                                           |
| `durability`          | 弓                | 整数，0 或更大                                               | `384`                | 弓损坏前可以射击的次数。参见[物品类型](#物品类型)                                                                                                                                                                                                                                                                                                                                                                 |
| `repair`              | 弓                | 物品 ID 或 `#` 矿物词典名称                                  | 无                   | 用于修复弓的物品。参见[物品类型](#物品类型)                                                                                                                                                                                                                                                                                                                                                                       |
| `damage`              | 弓                | 浮点数                                                       | `1.0`                | 乘以箭矢的伤害。参见[物品类型](#物品类型)                                                                                                                                                                                                                                                                                                                                                                         |
| `velocity`            | 弓                | 浮点数                                                       | `1.0`                | 乘以箭矢的速度。参见[物品类型](#物品类型)                                                                                                                                                                                                                                                                                                                                                                         |
| `drawTime`            | 弓                | 浮点数                                                       | `1.0`                | 缩放满拉所需的时间。参见[物品类型](#物品类型)                                                                                                                                                                                                                                                                                                                                                                     |
| `inaccuracy`          | 弓                | 浮点数                                                       | `1.0`                | 箭矢偏离目标的程度。参见[物品类型](#物品类型)                                                                                                                                                                                                                                                                                                                                                                     |
| `ammo`                | 弓                | 物品 ID 列表                                                 | 任意箭矢             | 为弓装填的物品。参见[物品类型](#物品类型)                                                                                                                                                                                                                                                                                                                                                                         |
| `slot`                | armor             | `head`、`chest`、`legs`、`feet`                              | 无                   | 穿戴的位置。`helmet`、`chestplate`、`leggings` 和 `boots` 也可以                                                                                                                                                                                                                                                                                                                                                  |
| `eat`                 | `food`            | 布尔值                                                       | `false`              | `true`：使用食用动画。`false`：不使用                                                                                                                                                                                                                                                                                                                                                                             |
| `alwaysEdible`        | `food`            | 布尔值                                                       | `false`              | `true`：饥饿值已满时也可食用。`false`：仅在饥饿时可食用，与原版相同                                                                                                                                                                                                                                                                                                                                               |
| `useDuration`         | drink、potion     | 整数，单位为刻                                               | `32`                 | 对 `drink` 和 `potion` 而言，是喝下它所需的时间，单位为刻（20 刻 = 1 秒）。其他类型会忽略它                                                                                                                                                                                                                                                                                                                       |
| `attackReach`         | 否                | 浮点数，格                                                   | `3.0`                | 用主手物品攻击时能打到的距离。对生物右键时同样适用。参见[武器](#武器)                                                                                                                                                                                                                                                                                                                                             |
| `sweep`               | 否                | 对象                                                         | 无                   | 同时伤害满力度一击周围的其他生物。参见[武器](#武器)                                                                                                                                                                                                                                                                                                                                                               |
| `combo`               | 否                | 对象                                                         | 无                   | 间隔不超过 `window` 刻的连续攻击依次走过 `steps`。参见[武器](#武器)                                                                                                                                                                                                                                                                                                                                               |
| `fireSeconds`         | 否                | 整数，0 或更大                                               | `0`                  | 命中的攻击会让目标着火，持续指定的秒数。参见[武器](#武器)                                                                                                                                                                                                                                                                                                                                                         |
| `fireSkips`           | 否                | 实体 ID 或种类列表                                           | 无                   | 命中时永远不会被点燃的生物，比如 `finisher` 已经处理过的那些。参见[武器](#武器)                                                                                                                                                                                                                                                                                                                                   |
| `finisher`            | 否                | 对象                                                         | 无                   | 对列出的生物追加的一次补刀，在游戏自身的攻击之后、刻结束时造成。参见[武器](#武器)                                                                                                                                                                                                                                                                                                                                 |
| `chargeLeap`          | 否                | 对象                                                         | 无                   | 按住使用键再松开，即可把玩家发射出去。参见 [武器](#武器)                                                                                                                                                                                                                                                                                                                                                          |
| `landingSlam`         | 否                | 对象                                                         | 无                   | 在空中滞留足够久后落地，会造成伤害并影响附近的一切。参见 [武器](#武器)                                                                                                                                                                                                                                                                                                                                            |
| `fallImmune`          | 否                | 布尔值                                                       | `false`              | 仅适用于护甲。在 `feet` 部位设为 `true`：穿戴者不受摔落伤害。放在其他部位或其他类型上会输出错误，该键被忽略                                                                                                                                                                                                                                                                                                       |
| `explosionResistance` | 否                | 浮点数，0 到 1                                               | `0`                  | 仅适用于护甲。减免的爆炸伤害比例，`0.1` 即百分之十。将所穿戴护甲的数值相加，上限为 `1`。在护甲值计算之前扣除                                                                                                                                                                                                                                                                                                      |
| `knockbackResistance` | 否                | 浮点数，0 到 1                                               | `0`                  | 仅适用于护甲。穿戴于对应部位时增加的击退抗性，`0.6` 即百分之六十，`1` 即完全不受击退。它会叠加到穿戴者原有的通用击退抗性上，脱下后即失效                                                                                                                                                                                                                                                                          |
| `attractItems`        | 否                | 对象                                                         | 无                   | 每刻将掉落物拉向持有者：护甲在穿戴时生效，其他物品在主手持有时生效。见下文                                                                                                                                                                                                                                                                                                                                        |
| `heldSound`           | 否                | 声音名称                                                     | 无                   | 玩家任一只手拿着物品时为其循环播放的声音，例如光剑的嗡鸣，换下或收起物品后立即停止。只有持有者能听到，音量全开且没有方向。除了指明文件的条目外，`sounds.json` 不需要其他条目                                                                                                                                                                                                                                      |
| `onHit`               | 否                | 对象数组                                                     | 无                   | 每个条目在攻击命中时施加一种药水效果和/或范围伤害。参见 [武器](#武器)                                                                                                                                                                                                                                                                                                                                             |
| `unbreakable`         | 否                | `true` 或 `false`                                            | `false`              | 物品不会磨损，也不显示耐久条                                                                                                                                                                                                                                                                                                                                                                                      |
| `noBlockBreak`        | 否                | `true` 或 `false`                                            | `false`              | 主手持有该物品挥动时不会破坏方块，与创造模式的剑相同                                                                                                                                                                                                                                                                                                                                                              |
| `attackSpeed`         | 否                | 浮点数                                                       | 视工具类别而定       | 对 `tool` 而言，是攻击速度属性，剑的值是 `-2.4`                                                                                                                                                                                                                                                                                                                                                                   |
| `cooldown`            | 否                | 整数，单位为刻                                               | `0`                  | 对 `food`、`drink` 和 `potion` 而言，物品被消耗后多长时间内拒绝再次使用，之后运行 `runs` 和 `script`；对带 `rolls` 的物品而言，两次掷骰之间的间隔；对带 `runs` 的物品而言，距下一次右键之前的间隔，以原版物品冷却的扫光显示                                                                                                                                                                                       |
| `container`           | 食物、饮品        | 物品名称                                                     | 无                   | 整组物品中最后一个被消耗时留下并交还的物品，例如瓶子或碗                                                                                                                                                                                                                                                                                                                                                          |
| `crop`                | seed              | 方块名称                                                     | 无                   | 它种下的作物                                                                                                                                                                                                                                                                                                                                                                                                      |
| `soil`                | seed              | 方块名称                                                     | `minecraft:farmland` | 它可以种在什么上面                                                                                                                                                                                                                                                                                                                                                                                                |
| `portway`             | portway           | 对象                                                         | 无                   | 传送物品的设置：适用于一次传送的[传送通道键](03-blocks-and-items-1.md#传送通道)，加上 `consume` 和 `bind`。见[传送物品](03-blocks-and-items-1.md#传送物品)                                                                                                                                                                                                                                                        |
| `upgrade`             | container_upgrade | 对象                                                         | 无                   | 容器升级物品的设置：`paths`、`consume` 和 `unopenedLoot`。见[升级容器](03-blocks-and-items-1.md#升级容器)                                                                                                                                                                                                                                                                                                         |
| `rocket`              | rocket            | `namespace:name`                                             | 无                   | 它放置的实体变种                                                                                                                                                                                                                                                                                                                                                                                                  |
| `rolls`               | 否                | `coin`、`d6`、`2d6+1`、一个骰子或一个牌堆                    | 无                   | 在普通物品上，右键会像 `/rdplserver game` 那样掷骰，并告知资源包的默认听众。参见[骰子与牌堆](08-game-modes.md#骰子与牌堆)                                                                                                                                                                                                                                                                                         |
| `rollStore`           | 否                | 目标名称                                                     | 无                   | 用于带 `rolls` 的物品：每次使用时，把投掷总和作为持有者的分数记入这个计分板目标。目标不存在时，投掷会被拒绝并在聊天栏提示一行                                                                                                                                                                                                                                                                                     |
| `bauble`              | 否                | `amulet`, `ring`, `belt`, `trinket`, `head`, `body`, `charm` | 无                   | 物品可佩戴的 Baubles 槽位，适用于任何类型的物品。未安装 Baubles 时会被忽略                                                                                                                                                                                                                                                                                                                                        |
| `wornEffects`         | 否                | 效果列表                                                     | 无                   | 物品位于其 Baubles 槽位期间持续作用于佩戴者的药水效果，写作 `potion`、`amplifier`、`ambient` 和 `showParticles`                                                                                                                                                                                                                                                                                                   |
| `wornAttributes`      | 否                | 属性修改列表                                                 | 无                   | 物品位于其 Baubles 槽位期间持续作用于佩戴者的属性修改，写作 `attribute`、`amount` 和 `operation`                                                                                                                                                                                                                                                                                                                  |
| `locates`             | 否                | `Village`, `minecraft:river`                                 | 无                   | 对普通物品而言，右键会查找该名称最近的地点，并像指南针一样让物品指向那里。名称可以是原版结构或生物群系，也可以是用 `locateAs` 注册的名称。该物品的堆叠上限为 1。参见上方的定位指南针段落                                                                                                                                                                                                                          |
| `locatesEye`          | 否                | 布尔值                                                       | `false`              | `true`：对可以 `locates` 的物品，右键找到地点时，还会从持有者处朝该地点抛出一个末影之眼，飞行方式与原版末影之眼相同                                                                                                                                                                                                                                                                                               |
| `locatesSound`        | 否                | 声音事件 ID                                                  | 无                   | 对可以 `locates` 的物品，每次右键时播放给持有者的声音，例如 `minecraft:entity.endereye.launch`                                                                                                                                                                                                                                                                                                                    |
| `locatesRange`        | 否                | 整数，格                                                     | `0`                  | 对可以 `locates` 的物品，地点可以距离持有者多远，按与持有者的水平距离计算。超出此距离的地点视为未找到。`0` 表示不设限制                                                                                                                                                                                                                                                                                           |
| `passesTurn`          | 否                | 布尔值                                                       | `false`              | `true`：对普通物品，右键会像 `/rdplserver game pass` 那样结束持有者的行动。`false`：不会。参见[轮流行动](08-game-modes.md#轮流行动)                                                                                                                                                                                                                                                                               |
| `sleepingBag`         | 否                | 布尔值                                                       | `false`              | `true`：对普通物品而言，在方块顶面右键会让持有者躺下睡觉，像床一样跳过夜晚。它从不设置重生点，也不会被消耗。仅在允许睡觉的地方生效。与 `locates`、`rolls` 或 `passesTurn` 同时设置时被忽略。`false`：右键不会让持有者躺下                                                                                                                                                                                         |
| `firework`            | 否                | 对象                                                         | 无                   | 对任何类型的物品，右键会发射或引爆烟花。见[烟花](#烟花)                                                                                                                                                                                                                                                                                                                                                           |
| `runs`                | 否                | 函数 ID                                                      | 无                   | 在空中或方块上右键时，以持有者身份在服务器上运行该函数。适用于普通物品；若物品带有 `rolls`、`locates`、`passesTurn` 或 `sleepingBag`，则在其固定用法之后运行；工具、护甲和容器物品保留各自的右键行为。食物、饮品和药水在被消耗后运行该函数，返回 "cancel" 的脚本会跳过冷却。没有任何资源包提供的函数会被记录到日志，且不会运行。不设置时，右键的行为与以前相同                                                    |
| `script`              | 否                | 文本                                                         | 无                   | 右键时运行的脚本，见[脚本](09-control-1.md#脚本)。可以与 `runs` 同时设置。结果为 `"cancel"` 的脚本会跳过该物品的冷却                                                                                                                                                                                                                                                                                              |
| `needs`               | 否                | 对象                                                         | 无                   | 玩家必须满足的条件，才能使用该物品。不满足的玩家无法右键或用该物品攻击，并会被告知暂时无法使用。键为 `advancement`，以及门的 `unlock` 中的身份键：`team`、`notTeam`、`anyTeam`、`tag`、`objective`（配合 `scoreAtLeast`）和 `scoreOf`。参见上方示例                                                                                                                                                               |
| `scriptFile`          | 否                | 路径                                                         | 无                   | 同上，但为 `scripts/` 下以 `.js` 结尾的路径，见[脚本](09-control-1.md#脚本)                                                                                                                                                                                                                                                                                                                                       |
| `requires`            | 否                | 模组 id 或资源包命名空间的列表                               | 无                   | 除非全部存在，否则跳过该文件                                                                                                                                                                                                                                                                                                                                                                                      |
| `weight`              | 否                | 0 或更大的数字                                               | 无                   | 该物品（若为方块则为其物品）的携带重量，单位与重量文件相同。优先于所有重量文件条目。见[物品重量](04-crafting-loot-and-trade.md#物品重量)                                                                                                                                                                                                                                                                          |
| `fireResistant`       | 否                | 布尔值                                                       | `false`              | `true`：掉落的该物品不会在火或岩浆中烧毁                                                                                                                                                                                                                                                                                                                                                                          |
| `rarity`              | 否                | `common`、`uncommon`、`rare`、`epic` 或聊天颜色              | `common`             | 设置物品的稀有度，它决定物品名称的颜色。`gold` 或 `dark_purple` 之类的颜色也可以使用。优先于所有变体自身的 `rarity`。未知名称会记录错误，并使物品变为 `common`                                                                                                                                                                                                                                                    |
| `rarityWhen`          | 否                | 对象列表                                                     | 无                   | 取决于堆叠的稀有度。每个条目都有一个按上文方式书写的 `rarity`，以及 `nbt`（堆叠的数据必须包含的 SNBT）、`damage`（堆叠的元数据），或二者兼有。第一个匹配的条目优先于 `rarity`                                                                                                                                                                                                                                     |
| `glint`               | 否                | 布尔值                                                       | 不变                 | `true`：物品始终显示附魔光效。`false`：物品从不显示，即使已附魔                                                                                                                                                                                                                                                                                                                                                   |
| `enchantability`      | 否                | 整数，0 或更大                                               | 不变                 | 附魔台为该物品给出的附魔的质量，适用于任何类型的物品。金为 22                                                                                                                                                                                                                                                                                                                                                     |
| `full3d`              | 否                | 布尔值                                                       | 不变                 | `true`：像工具或剑一样持握。`false`：像普通物品一样持握                                                                                                                                                                                                                                                                                                                                                           |
| `attributes`          | 否                | 对象                                                         | 无                   | 叠加到物品自身属性上的属性修饰符，例如 `{"generic.attackDamage": 4}`。完整写法 `{"attackDamage": {"amount": 4, "operation": 0, "slot": "mainhand"}}` 还可设置 `operation`（`0` 到 `2`）和 `slot`：`mainhand`、`offhand`、`feet`、`legs`、`chest` 或 `head`。未指定 `slot` 时使用物品的自然槽位：护甲为其护甲槽，盾牌为副手，其他为主手。修饰符叠加在物品自身属性上，因此 `+4` 攻击力的铁剑显示为 `1 + 5 + 4 = 10` |
| `repair`              | 否                | `false`，或物品 id、`ns:id:meta`、`#ore` 或 `*`              | 无                   | `false` 拒绝在铁砧上修复，但两件相同物品仍可合并。字符串即为修复该物品的材料，花费为原版成本。`true` 或空字符串会输出错误并保持修复规则不变。物品自身的 `repair` 优先于任何铁砧规则文件，且在铁砧功能关闭时同样生效。对于 `bow`，字符串仍为弓自身的修复材料，与之前相同                                                                                                                                           |

`attractItems` 接受 `radius`（单位为格，`4.0`，0.5 到 32）和 `strength`（每刻把物品推向你的力度，单位为格每刻平方，`0.004`，0.0001 到 0.2；重力为 0.04）。暂时无法拾取的物品不受影响。两个带 `attractItems` 的部件各自拉取，因此效果叠加。键设置的值超出范围时，日志会报错并使用默认值。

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
    "detonate": "mypack:popcorn_burst",
    "burst": [
      { "particle": "mypack:popcorn", "count": 60, "speed": 0.35, "pattern": "fountain", "sound": "minecraft:entity.firework.blast" },
      { "texture": "mypack:particle/popcorn", "count": 20, "pattern": "sphere" },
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
| `consume`    | 否   | 布尔值                   | `true`   | `true`：每次发射消耗一个物品。创造模式从不消耗。`false`：不消耗任何物品                                                                                                                                                                                                                                                                                              |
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
| `particle` | 没有 `texture` 时为是     | 物品名称                                 | 无                                  | 粒子显示其图标的物品。除非设置了 `texture`，否则缺少时该条目会被略去，并在日志里报错                                                                                                                                   |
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
  "result": { "item": "mypack:popcorn_rocket", "count": 3 },
  "paper": { "item": "minecraft:paper" },
  "powder": { "item": "minecraft:gunpowder" },
  "star": { "item": "mypack:popcorn_star" },
  "maxPowder": 3
}
```

```json
{
  "type": "resourcedatapackloader:firework_star",
  "result": { "item": "mypack:popcorn_star" },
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

| 键          | 是否必需 | 值                                       | 默认值                          | 作用                                                                                                        |
| ----------- | -------- | ---------------------------------------- | ------------------------------- | ----------------------------------------------------------------------------------------------------------- |
| `type`      | 是       | `resourcedatapackloader:firework_rocket` | 无                              | 配方类型                                                                                                    |
| `result`    | 否       | 含 `item` 和 `count` 的物品对象          | `minecraft:fireworks`，数量 `3` | 合成出的火箭                                                                                                |
| `paper`     | 否       | 物品对象                                 | `minecraft:paper`               | 合成格中唯一接受的纸                                                                                        |
| `powder`    | 否       | 物品对象                                 | `minecraft:gunpowder`           | 飞行时长：合成格中火药的数量，从 `1` 到 `maxPowder`                                                         |
| `star`      | 否       | 物品对象                                 | `minecraft:firework_charge`     | 合成格中每个烟花之星都会根据其 `Explosion` 加入对应的原版爆炸效果，没有的则不增加任何效果。烟花之星数量不限 |
| `maxPowder` | 否       | 整数，`1` 到 `3`                         | `3`                             | 合成格最多接受的火药数量                                                                                    |

**烟花之星配方的键**

| 键                    | 是否必需 | 值                                                       | 默认值                                                         | 作用                                                                                                             |
| --------------------- | -------- | -------------------------------------------------------- | -------------------------------------------------------------- | ---------------------------------------------------------------------------------------------------------------- |
| `type`                | 是       | `resourcedatapackloader:firework_star`                   | 无                                                             | 配方类型                                                                                                         |
| `result`              | 否       | 含 `item` 和 `count` 的物品对象                          | `minecraft:firework_charge`，数量 `1`                          | 合成出的烟花之星                                                                                                 |
| `powder`              | 否       | 物品对象                                                 | `minecraft:gunpowder`                                          | 合成格中恰好一个火药会制作出新的烟花之星。没有火药时，合成格会让结果物品中的一个烟花之星褪色：其染料成为褪色颜色 |
| `shapes`              | 否       | 含 `ingredient` 和 `shape` 的对象列表                    | 火焰弹 `large_ball`，金粒 `star`，头颅 `creeper`，羽毛 `burst` | 形状。列出 `shapes` 后会替换原版列表。合成格中最多一个形状物品                                                   |
| `shapes[].ingredient` | 是       | 物品对象                                                 | 无                                                             | 提供该形状的物品                                                                                                 |
| `shapes[].shape`      | 是       | `small_ball`、`large_ball`、`star`、`creeper` 或 `burst` | 无                                                             | 它提供的原版形状                                                                                                 |
| `flicker`             | 否       | 物品对象                                                 | `minecraft:glowstone_dust`                                     | 添加原版闪烁效果。合成格中最多一个                                                                               |
| `trail`               | 否       | 物品对象                                                 | `minecraft:diamond`                                            | 添加原版拖尾效果。合成格中最多一个                                                                               |

合成格中的染料与原版一样决定颜色。资源包的烟花之星物品显示与原版烟花之星相同的颜色和形状提示。若一种材料同时匹配两个键（例如既是火药又是烟花之星的物品），则只匹配最先检查的键，因此火药与烟花之星的材料重叠不受支持。

**触发方式是右键。** 投掷和攻击不是触发方式，因为没有物品键能表示它们。`cooldown` 是普通的物品键，在发射后生效。带 `explosions` 的火箭对附近生物造成的伤害与原版火箭完全相同，列表为空时不造成伤害。鞘翅加速不在此范围内。

### 派生物品

*物品*

`<namespace>/items/*.json`

派生物品是一个独立的真正物品，其行为取自另一个物品。用 `item` 指定基础物品，写法与实体变种用 `entity` 指定基础实体相同：该文件会得到基础物品的类和字段的一份副本，并以自己的注册名注册。基础物品保持不变。之后可以用 `set` 修改字段，用 `returns` 让方法返回固定值，并用 `addTo` 把该物品加入模组的某个集合。以方块物品为基础时会记录日志并跳过：请用派生方块复制其方块，见下文。该物品的模型与其他物品一样，取自 `assets/<ns>/models/item/<name>.json`。

```json
{
  "item": "minecraft:iron_pickaxe",
  "name": "Tempered Pickaxe",
  "set": {
    "maxDamage": 2000,
    "efficiency": 9.0,
    "toolMaterial": { "set": { "enchantability": 30 } }
  },
  "returns": {
    "hasEffect": true,
    "getRarity": "EPIC"
  }
}
```

| 键            | 必需 | 值                                 | 默认值 | 作用                                                                                                      |
| ------------- | ---- | ---------------------------------- | ------ | --------------------------------------------------------------------------------------------------------- |
| `item`        | 是   | `<mod>:<item>`                     |        | 要复制的物品。派生物品加载时它必须已经注册，因此对于提供它的模组请使用 `requires`                         |
| `set`         | 否   | 点分字段路径到值的对象             | 无     | 写入副本的字段。见下方的 `set`                                                                            |
| `returns`     | 否   | 方法名到常量的对象                 | 无     | 让副本的方法返回一个常量。见下方的 `returns`                                                              |
| `calls`       | 否   | 方法名到脚本的对象                 | 无     | 游戏调用某个方法时运行脚本。见下方的 `calls`                                                              |
| `addTo`       | 否   | `<fully.qualified.Class>.<member>` | 无     | 把新物品加入另一个类的静态集合。见下方的 `addTo`                                                          |
| `name`        | 否   | 文本                               | 无     | 显示名称，与实体变种相同。`returns` 中针对 `getItemStackDisplayName` 的设置优先于它，并会在日志中给出警告 |
| `creativeTab` | 否   | 标签页名称                         | 无     | 它出现在哪个标签页中                                                                                      |
| `requires`    | 否   | 模组 ID 的数组                     | 无     | 列出的模组未加载时，该物品会被略去                                                                        |
| `inherits`    | 否   | 父物品文件                         | 无     | 继承父级的键。子级的 `set` 会整体替换父级的 `set`，而不是合并                                             |

以下键在派生物品上保持其通常的含义：`bauble`、`wornEffects`、`wornAttributes`、`attackReach`、`sweep`、`combo`、`fireSeconds`、`fireSkips`、`onHit`、`unbreakable`、`noBlockBreak`、`finisher`、`landingSlam`、`cooldown`、`firework`、`runs`、`script`、`scriptFile` 和 `needs`。带有 `cooldown`、`firework`、`runs`、`script`、`scriptFile` 或 `needs` 的派生物品会在空中或方块上右键时运行它们，位于基础物品自身用法之后；返回 `"cancel"` 的脚本会跳过冷却。

以下键在派生物品上不起作用，因为它们属于副本所没有的 RDPL 物品类。每个出现的键都会记录一次日志并被忽略：`type`、`variants`、`rolls`、`rollStore`、`locates`、`sleepingBag`、`container`、`containerItem`、`upgrade`、`portway`、`eat`、`alwaysEdible`、`useDuration`、`material`、`toolClass`、`slot`、`crop`、`soil`、`potionTypes`、`attackSpeed`、`rocket` 和 `passesTurn`。它们的效果（如果有）已经在基础物品中，或者你可以用 `set` 和 `returns` 自行编写。

#### 字段与方法的命名

字段和方法使用可读的原版名称来书写，而不是混淆后的名称：`maxDamage`、`efficiency`、`getRarity`。系统先在基础物品的类中查找该名称，然后依次在其上层的每个父类中查找，并使用第一个匹配项。

有多个参数列表的方法，必须在括号中写明参数类型，使用简单类名且不加空格：`getItemStackDisplayName(ItemStack)`，两个参数则写作 `name(type,type)`。如果只有一个方法使用该名称，直接写名称即可。名称有歧义时，日志会列出所有可选项。与任何方法都不匹配的名称会记录日志，并跳过该条目。

#### `set`

`set` 是一个对象，键为点分的字段路径，值为要写入的数值。`"maxDamage": 2000` 会在副本上写入字段 `maxDamage`。`"toolMaterial.enchantability": 30` 会进入 `toolMaterial` 所持有的对象并在其中写入。静态字段永远不会被写入，因为那样所有物品都会共享这一改动。

| JSON 值              | 字段类型                                          | 说明                                               |
| -------------------- | ------------------------------------------------- | -------------------------------------------------- |
| 数字                 | `int`、`long`、`short`、`byte`、`float`、`double` | 整数类型只接受整数，且值必须在该类型的范围内       |
| `true`、`false`      | `boolean`                                         |                                                    |
| 字符串               | `String`、`char`                                  | `char` 接受只含一个字符的字符串                    |
| 字符串               | 枚举                                              | 常量名，大小写均可                                 |
| 字符串               | `ResourceLocation`                                | `mod:name`                                         |
| 字符串               | `ItemStack`                                       | 以资源包其他地方书写堆叠的方式来写。不能为空       |
| 字符串               | 注册表条目，如 `Item`、`Block`、`Potion`          | 注册名。必须已经注册                               |
| 数组                 | 数组，或 `List`、`Set`、`Collection`              | 每个元素都遵循本表。集合字段会被整体替换，从不追加 |
| 对象                 | 其他任何对象                                      | 嵌套对象，见下文                                   |
| 字符串 `<ns>:<item>` | 其他任何对象                                      | 复用该派生物品在同一路径上构建的对象，见下文       |

**嵌套对象。** `set` 下的 JSON 对象与文件本身有相同的三个键：`set`、`returns` 和 `addTo`。它修改的是字段所持对象的一份副本，因此基础物品以及与之共享该对象的其他一切都保持原样。这是写时复制：只有你所写路径上的对象会被复制，其他字段仍指向与基础物品相同的对象。

工具材料或盔甲材料会被复制为一个新的枚举常量，并保留修复物品。其他任何枚举作为嵌套对象都会被拒绝，来自 `java.` 包的对象同样如此。不会深入数组和集合：路径无法穿过它们，集合字段则由 JSON 数组整体替换。

在对象的位置上写入字符串 `"<ns>:<item>"`，会复用该派生物品在同一路径上的对象。这样两个派生物品可以共享同一种材料，且被指名的那个会先构建。

**构造函数已经复制的内容。** `ItemTool`、`ItemSword` 和 `ItemArmor` 在构造函数中只读取一次材料，并把数值保存在自己的字段里。修改嵌套材料不会改变这些数值。请直接在物品上设置它们：`maxDamage`、`efficiency`、`attackDamage`、`damageReduceAmount`、`toughness`，以及 `toolClasses` 中的采集等级。嵌套材料只会改变之后才读取的内容：附魔能力、修复物品和工具材料名称。

#### `returns`

`returns` 是一个对象，键为方法名，值为该方法现在返回的常量。副本会覆盖该方法并返回这个值。数字、布尔值和字符串直接写入。枚举写其常量名；物品堆叠或注册表条目则以字符串形式写出其名称。它们会在所有物品注册完成后再查找，因此可以指向一个之后才加载的物品。到最后仍未注册的名称会记录日志，基础行为保持不变。

当方法是静态的、final 的、私有的、位于基础物品包之外的包级私有方法，或没有返回值时，该方法会被拒绝，并略去该条目。类型不符的常量同样会被拒绝。`returns` 下的嵌套对象仅适用于无参数的方法：它是该方法返回值的副本，修改方式与嵌套的 `set` 对象相同，而方法返回的就是这份副本。

#### `calls`

`calls` 在游戏调用某个方法时运行脚本，而不是返回常量。键的写法与 `returns` 相同，方法重载时写明参数类型。每个值都是一个脚本，写法与其他 RDPL 脚本相同：内联代码用 `script`，`scripts/` 下的文件用 `scriptFile`。

```json
{
  "item": "minecraft:iron_pickaxe",
  "name": "Script Pick",
  "calls": {
    "onItemRightClick": { "scriptFile": "scripts/items/pick_use.js" },
    "getDestroySpeed(ItemStack,IBlockState)": { "script": "args[0].getCount() > 0 ? 12.5 : 1" }
  }
}
```

| 名称   | 脚本获得的内容                                                             |
| ------ | -------------------------------------------------------------------------- |
| `self` | 物品本身                                                                   |
| `args` | 方法参数组成的 JavaScript 数组，按顺序排列                                 |
| `rdpl` | 脚本 API。其世界为参数中的世界（若有），否则为主世界；其玩家为参数中的玩家 |

脚本的最后一个值成为方法的结果，并转换为返回类型：数字类型为数字，布尔类型为 `true` 或 `false`，对象则为该类的对象，物品堆叠、枚举或注册表条目则为字符串，与 `returns` 的读取方式相同。以无值（`undefined`）结束、失败或返回错误类型值的脚本，会让基础方法运行，并且每个方法只记录一次日志。这里允许没有返回值的方法：脚本代替它运行，只有脚本失败时才运行基础方法。

脚本只在逻辑服务器上运行。在客户端上调用方法时，运行基础方法。以下方法会被拒绝，并略去该条目：静态、final、私有，或位于基础物品包之外的包级私有方法。同一方法同时出现在 `returns` 和 `calls` 中时，`calls` 优先，并会在日志中说明。

#### `addTo`

`addTo` 的写法为 `<fully.qualified.Class>.<member>`。成员可以是静态的 `Collection` 字段，也可以是不带参数的静态 getter，并写上空括号，例如 `com.example.Registry.items()`。所有物品注册完成后，若新物品尚未在该集合中，则将其加入；并且只有当集合的元素类型接受该物品时才会加入。当模组自行维护一份物品列表时使用它，这样副本就会被与原物品同样对待。

#### 副本不会获得的内容

副本是一个独立的对象，只复制了基础物品的字段，因此以下内容不会被带过去：

- 同一性检查，如 `== ModItems.X`，以及 `getClass` 比较。检测基础物品的代码无法识别该副本。
- 以基础物品为键的注册：它的模型、颜色处理器、矿物词典条目、JEI 子类型和配方。请为副本单独提供。
- 构造函数的副作用，例如基础物品构造函数所做的注册。
- 未在 `set` 中指名的字段。可变字段仍与基础物品共享，因此一方的列表或映射就是另一方的同一个列表或映射。

带子类型的基础物品会保留它们，并在元数据 0 处使用一个模型。如果副本是单一物品，请在 `set` 中设置 `"hasSubtypes": false`。

#### 顺序与 requires

以另一个派生物品为基础，或复用了另一个派生物品对象的派生物品，会在它之后构建。若派生物品之间形成循环依赖，它们全部都会记录日志并被略去。`requires` 不满足的派生物品会被跳过，因此来自其他模组的基础物品需要相同的 `requires`。已注册的物品名称会被跳过。

有三种情况会整体略去该物品：基础物品不存在、基础物品是方块物品（此时请改用派生方块），或基础类是 final 的。由无法访问 RDPL 的类加载器加载的类同样会被略去。

#### 示例：将属性保存在字段中的模组物品

有些模组把物品的数值保存在普通字段中，或保存在物品持有的材料里。派生物品会复制带有这些字段的物品，因此变体无需任何代码。复制物品，并用 `set` 写入需要的字段。下面的名称只是示例：`othermod`、`power_blade` 和字段名代表真实模组中的名称。

`data/mypack/items/power_blade_plus.json`

```json
{
  "item": "othermod:power_blade",
  "requires": ["othermod"],
  "name": "Power Blade+",
  "set": {
    "maxDamage": 3000,
    "attackDamage": 9.0,
    "toolMaterial": "DIAMOND",
    "repairStack": "othermod:steel_ingot:0"
  }
}
```

| 条目           | 变化内容                                             |
| -------------- | ---------------------------------------------------- |
| `maxDamage`    | 整数字段                                             |
| `attackDamage` | 小数字段                                             |
| `toolMaterial` | 保存工具材料的字段。这是枚举，所以字符串是常量名     |
| `repairStack`  | `ItemStack` 字段，写作 `mod:item` 或 `mod:item:meta` |

基础物品保留自己的数值。将副本的图标放在 `assets/mypack/textures/items/power_blade_plus.png`，模型放在 `assets/mypack/models/item/power_blade_plus.json`。副本不会继承基础物品的任何配方或矿物词典条目，因此需要为它单独添加。

#### 派生方块

`<namespace>/blocks/*.json`

派生方块是一个独立的真正方块，其行为取自另一个方块。它的用法与派生物品相同，只是以 `block` 代替 `item`：该文件会得到基础方块的类和字段的一份副本，并以自己的注册名注册，基础方块保持不变。`blocks/` 下带有 `block` 键的文件会被读作派生方块。该方块使用基础方块的方块状态和模型进行渲染；派生方块的物品是基础方块物品的副本，使用相同的注册名，并显示基础物品的模型。没有物品的基础方块所对应的派生方块也没有物品。

```json
{
  "block": "minecraft:stone",
  "name": "Hard Stone",
  "set": { "blockHardness": 12.0, "blockResistance": 60.0, "lightValue": 4 }
}
```

| 键            | 必需 | 值                                 | 默认值 | 作用                                                                          |
| ------------- | ---- | ---------------------------------- | ------ | ----------------------------------------------------------------------------- |
| `block`       | 是   | `<mod>:<block>`                    |        | 要复制的方块。它必须在派生方块加载时已注册，因此对提供它的模组使用 `requires` |
| `set`         | 否   | 点分字段路径到值的对象             | 无     | 写入副本的字段，写法与派生物品上的 `set` 相同                                 |
| `returns`     | 否   | 方法名到常量的对象                 | 无     | 让副本的方法返回一个常量，写法与派生物品上的 `returns` 相同                   |
| `calls`       | 否   | 方法名到脚本的对象                 | 无     | 游戏调用副本的某个方法时运行脚本，写法与派生物品上的 `calls` 相同             |
| `addTo`       | 否   | `<fully.qualified.Class>.<member>` | 无     | 把新方块加入另一个类的静态集合，写法与派生物品上的 `addTo` 相同               |
| `name`        | 否   | 文本                               | 无     | 显示名称。`returns` 中针对 `getLocalizedName()` 的设置优先于它                |
| `creativeTab` | 否   | 标签页名称                         | 无     | 方块出现的标签页                                                              |
| `requires`    | 否   | 模组 ID 数组                       | 无     | 列出的模组未加载时略去该方块                                                  |
| `inherits`    | 否   | 父方块文件                         | 无     | 继承父级的键。子级的 `set` 会整体替换父级的 `set`，而不是合并                 |

字段与方法的命名、嵌套对象，以及副本不会获得的内容的规则，与上面的派生物品相同。注册名已被占用的方块会被跳过。派生方块不需要自己的模型文件，基础方块的配方或矿物词典条目也不会被复制。

资源包中 `container` 或检测器方块的副本，行为与其基底相同，但容器链接不会被继承：它们仍属于基底。检测器副本会触发基底的检测器名称。日志会对这两点发出警告。

`calls` 在派生方块上按方块类的运行时名称指定方法，方法重载时写明参数类型，每个值都是脚本，与派生物品上完全相同。下面的方块在被右键点击时显示提示，并通过脚本设置自己的硬度。

```json
{
  "block": "minecraft:stone",
  "name": "Script Stone",
  "calls": {
    "onBlockActivated": { "script": "rdpl.actionbar('Clicked'); true" },
    "getBlockHardness(IBlockState,World,BlockPos)": { "script": "4.5" }
  }
}
```

| 名称   | 脚本获得的内容                                                                                                   |
| ------ | ---------------------------------------------------------------------------------------------------------------- |
| `self` | 派生方块本身                                                                                                     |
| `args` | 方法参数组成的 JavaScript 数组，按顺序排列                                                                       |
| `rdpl` | 脚本 API。世界取自参数中的世界（`World`，或本身就是世界的 `IBlockAccess`），没有则取主世界；玩家取自参数中的玩家 |

结果会转换为方法的返回类型。返回 `undefined`、失败或返回错误类型值的脚本，会让基础方法运行，与派生物品相同。脚本只在逻辑服务器上运行；在客户端上的调用会运行基础方法。

#### 日志消息

`{}` 代表日志填入的名称或数值。对于派生方块，写有 `Derived item {}` 的各行改为 `Derived block {}`。

| 消息                                                                                                                      | 含义                                                               |
| ------------------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------ |
| `Derived item {} names no item to copy, ignoring it`                                                                      | `item` 缺失或不是物品名称                                          |
| `The {} of derived item {} is not an object, so it is treated as empty`                                                   | `set` 或 `returns` 不是对象                                        |
| `The derived item {} sets {}, which needs an RDPL item class, so the key is ignored`                                      | 派生物品上有上表中的某个键                                         |
| `An item named {} is already registered, skipping the pack definition`                                                    | 注册名已被占用                                                     |
| `Derived item {} is based on {}, which nothing registers, leaving it out`                                                 | 基础物品不存在，为其模组添加 `requires`                            |
| `Derived item {} is based on {}, a block item; make a derived block from its block instead, leaving it out`               | 基础物品是方块物品                                                 |
| `Derived item {} is based on {}, a final class, so it cannot be copied`                                                   | 基础类是 final 的                                                  |
| `Derived item {} is based on {}, which is loaded by a class loader that cannot see RDPL, so it cannot be copied`          | 基础类来自 RDPL 无法访问的类加载器                                 |
| `Could not make a class for derived item {}`                                                                              | 副本的类定义失败，堆栈跟踪紧随其后                                 |
| `Derived item {} could not be made, leaving it out`                                                                       | 其他错误导致该物品无法生成，堆栈跟踪紧随其后                       |
| `Derived items depend on each other in a loop, {}{}, leaving them out`                                                    | 基础或复用对象形成循环，其中每个物品都被略去                       |
| `Derived item {} gives both a name and returns for {}, the returns wins`                                                  | 同时设置了 `name` 和 `returns` 中的 `getItemStackDisplayName`      |
| `{} has no field named {}`                                                                                                | `set` 中的某个路径没有对应字段                                     |
| `{} has no method named {}`                                                                                               | `returns` 或 `calls` 中的某个名称与任何方法都不匹配                |
| `{} has several methods named {} ({}), name one with its parameter types`                                                 | 重载方法需要写成 `name(type,type)`                                 |
| `Derived item {} returns a constant for {} twice, leaving the second out`                                                 | 两个 `returns` 键指向同一个方法                                    |
| `Derived item {} returns a constant for {}, which {}, leaving it out`                                                     | 方法被拒绝：它是静态的、final 的、私有的、包级私有的，或没有返回值 |
| `Derived item {} returns {} for {}, which is {}, leaving it out`                                                          | 常量的类型与方法不符                                               |
| `Derived item {} returns {}, which is not registered, the base behavior stays`                                            | `returns` 中的物品堆叠或注册表条目指向从未注册的内容               |
| `Derived item {} returns an object for {}, which takes arguments, and only methods without arguments can, leaving it out` | 在带参数的方法上使用了嵌套对象                                     |
| `Derived item {} returns an object for {}, which has no object to copy, leaving it out`                                   | 没有可复制的源对象                                                 |
| `Derived item {} calls a script for {}, which {}, leaving it out`                                                         | 方法被拒绝：它是静态的、final 的、私有的或包级私有的               |
| `Derived item {} calls {} without a valid script or scriptFile, leaving it out`                                           | `calls` 的值不是只含一个 `script` 或 `scriptFile` 的对象           |
| `Derived item {} gives {} in both returns and calls, the calls wins`                                                      | 同一方法同时出现在 `returns` 和 `calls` 中，只运行脚本             |
| `Derived item {} calls a script for {} twice, leaving the second out`                                                     | 两个 `calls` 键指向同一方法                                        |
| `Derived item {} calls a script for {}, but its script failed, so the base behavior runs`                                 | 脚本无法编译或抛出错误，每个方法记录一次                           |
| `Derived item {} calls a script for {}, but its script returned {}, which is not a {}, so the base behavior runs`         | 返回值无法转换为方法的返回类型，每个方法记录一次                   |
| `Derived item {} returns an object for {}, which returns nothing to copy, leaving it out`                                 | 方法在基础物品上返回了 null                                        |
| `Derived item {} could not read {} to copy it, leaving it out: {}`                                                        | 在基础物品上调用该方法失败                                         |
| `Derived item {} could not set {}, leaving it out: {}`                                                                    | 写入字段失败，原因紧随其后                                         |
| `Derived item {} sets below {}, which holds nothing, leaving it out`                                                      | 路径经过一个为 null 的字段                                         |
| `Derived item {} sets {}, but static fields are shared by every item, not written, leaving it out`                        | 路径终止于静态字段                                                 |
| `Derived item {} sets {} to an object, but it holds nothing to copy, leaving it out`                                      | 嵌套对象所在的字段为 null                                          |
| `{} sets {} to {}, which is {}, leaving it out`                                                                           | 值与字段类型不符，见值表                                           |
| `Derived item {} sets {} to the object of {}, which is no derived item that built a {} there, leaving it out`             | 被复用的对象在该路径上不存在                                       |
| `Derived item {} reaches {} through an array or collection, but paths do not go through arrays, leaving it out`           | 路径或嵌套对象穿入了数组或集合                                     |
| `Derived item {} changes {}, a {}, which cannot be copied, leaving it out`                                                | 作为嵌套对象的、非材料的枚举，或 `java.` 对象                      |
| `Derived item {} has an unknown key {} under {}, ignoring it`                                                             | 嵌套对象中有 `set`、`returns` 和 `addTo` 之外的键                  |
| `The {} of {} in derived item {} is not an object, so it is treated as empty`                                             | 嵌套的 `set` 或 `returns` 不是对象                                 |
| `Could not make a material named {} for derived item {}`                                                                  | 工具或盔甲材料的副本创建失败                                       |
| `Derived item {} adds itself to {}, which is not written <Class>.<member>, leaving it out`                                | `addTo` 缺少类和成员                                               |
| `Derived item {} adds itself to {}, which is no static field or static getter without arguments, leaving it out`          | 找不到该成员                                                       |
| `Derived item {} adds itself to {}, which holds no collection, leaving it out`                                            | 该成员不是集合                                                     |
| `Derived item {} adds itself to {}, which holds {}, not {}, leaving it out`                                               | 集合的元素类型不接受该物品                                         |
| `Derived item {} could not be added to {}: {}`                                                                            | `addTo` 失败，例如类不存在                                         |
| `Registered {} derived item(s) from packs`                                                                                | 汇总行，含制作的物品数量                                           |
| `Derived block {} is based on {}, which nothing registers, leaving it out`                                                | 基础方块不存在，为其模组添加 `requires`                            |
| `A block named {} is already registered, skipping the pack definition`                                                    | 方块的注册名已被占用                                               |
| `An item named {} is already registered, the derived block keeps no item of its own`                                      | 派生方块的注册名已被物品占用                                       |
| `Derived block {} has no item, because its base {} has no block item, leaving it out`                                     | 基础方块没有物品，因此派生方块也没有物品                           |
| `Registered {} derived block(s) from packs`                                                                               | 汇总行，含制作的方块数量                                           |

### 物品变种键

*物品*

| 键           | 必需        | 值                                   | 默认值   | 作用                                                                                                                                                             |
| ------------ | ----------- | ------------------------------------ | -------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `meta`       | 是          | 0 到 15                              |          | 该变种占用的元数据值                                                                                                                                             |
| `maxSize`    | 否          | 1 到 64                              | `64`     | 堆叠上限                                                                                                                                                         |
| `rarity`     | 否          | `common`、`uncommon`、`rare`、`epic` | `common` | 工具提示中的名称颜色                                                                                                                                             |
| `healAmount` | 食物、饮品  | 整数，单位为半个鸡腿                 | `0`      | 恢复的饥饿值                                                                                                                                                     |
| `saturation` | 食物、饮品  | 浮点数                               | `0.0`    | 恢复的饱和度                                                                                                                                                     |
| `oreDict`    | 否          | 矿物词典名称列表                     | 无       | 该变种注册所使用的矿物词典名称                                                                                                                                   |
| `potion`     | food、drink | `potion,duration,amplifier`          | 无       | 该变种被食用或饮用时施加的效果。第四部分 `true` 使其变为环境效果。有益效果会在工具提示中注明                                                                     |
| `potions`    | 食物、饮品  | 对象列表                             | 无       | 食用或饮用此变种时施加的若干效果，每个效果包含 `potion`（效果名）、`duration`（刻，`200`）、`amplifier`（`0`）和 `chance`（百分比，`100`；每个条目各自独立判定） |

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
      { "damage": 3.0, "sweep": { "shape": "circle", "reach": 3.0 } },
      { "damage": 2.0, "sweep": { "shape": "line", "reach": 6.0, "width": 1.5 } }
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

`fireSeconds` 让物品每次命中时使目标着火指定的秒数，以整秒为单位，`0` 或更大。`fireSkips` 按 ID 或种类列出它永远不会点燃的生物（如在骷髅上使用 finisher 时的 `"fireSkips": ["#skeleton"]`），写在 `finisher.targets` 中；若没有 `fireSeconds`，它不起任何作用，日志会说明这一点。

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

`finisher` 会在游戏自身的攻击命中之后追加一次补刀。游戏的攻击保持完整：击退、横扫和耐久损耗照常发生，击杀仍计入玩家，因此经验和玩家击杀掉落照常。服务端刻结束时，每个仍存活的目标会清除受伤冷却，承受 `finisher` 的 `health` 和 `damage`，并被推开。到那时已死亡、已卸载或已被移除的目标会被跳过。

```json
{
  "finisher": {
    "targets": ["minecraft:skeleton", "minecraft:stray", "minecraft:wither_skeleton"],
    "health": 1.0,
    "damage": 150.0,
    "damageType": "fireworks",
    "push": { "horizontal": 2.0, "vertical": 4.0 }
  }
}
```

| 键           | 必填 | 值                                       | 默认值    | 作用                                                                                                                        |
| ------------ | ---- | ---------------------------------------- | --------- | --------------------------------------------------------------------------------------------------------------------------- |
| `targets`    | 是   | 实体 ID 列表                             |           | 接受补刀的生物。骷髅需要逐个列出 ID；`#monster`、`#creature`、`#ambient`、`#water_creature` 和 `#skeleton` 这类种类也可以用 |
| `health`     | 否   | 大于 0 的小数                            | 无        | 先把目标的生命值设为该值                                                                                                    |
| `damage`     | 否   | 大于 0 的小数                            | 无        | 然后造成这一固定伤害，且无攻击者                                                                                            |
| `damageType` | 否   | 伤害来源名称                             | `generic` | 该伤害的来源：`lava`、`in_fire`、`on_fire`、`drown`、`magic`、`wither`、`hot_floor`、`generic`、`fireworks`，或任意其他名称 |
| `push`       | 否   | `{ "horizontal": 0.0, "vertical": 0.0 }` | `0`、`0`  | 随机的横向冲量，最大为 `horizontal`（左右任一方向），以及向上的冲量，最大为 `vertical`，各自取值范围为 0 到 64              |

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

## 流体

*方块与物品*

`<namespace>/fluids/*.json`

文件的路径就是流体的注册名，除非 `name` 覆盖了它。

```json
{
  "name": "molten_ruby",
  "still": "mypack:blocks/molten_ruby_still",
  "flow": "mypack:blocks/molten_ruby_flow",
  "color": "C0304A",
  "bucket": true,
  "luminosity": 12,
  "density": 2000,
  "temperature": 1500,
  "viscosity": 4000,
  "gaseous": false,
  "creativeTab": "mypack:tab",
  "rarity": "rare",
  "overlay": "mypack:blocks/molten_ruby_overlay",
  "fillSound": "minecraft:item.bucket.fill_lava",
  "emptySound": "minecraft:item.bucket.empty_lava",
  "isFinite": false,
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

| 键            | 必需 | 值                                   | 默认值       | 作用                                                                                                                                                                                                                                                                                 |
| ------------- | ---- | ------------------------------------ | ------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `name`        | 否   | 字符串                               | 文件名       | 流体的注册名                                                                                                                                                                                                                                                                         |
| `still`       | 否   | 纹理路径                             | 原版静止的水 | 静止流体的纹理                                                                                                                                                                                                                                                                       |
| `flow`        | 否   | 纹理路径                             | 原版流动的水 | 流动流体的纹理                                                                                                                                                                                                                                                                       |
| `color`       | 否   | 十六进制颜色                         | 无           | 应用于这些纹理的着色                                                                                                                                                                                                                                                                 |
| `bucket`      | 否   | 布尔值                               | `true`       | `true`：为它注册一个桶。`false`：不注册桶                                                                                                                                                                                                                                            |
| `luminosity`  | 否   | 0 到 15                              | `0`          | 发出的光                                                                                                                                                                                                                                                                             |
| `density`     | 否   | 整数                                 | `1000`       | 负值会像气体一样向上浮                                                                                                                                                                                                                                                               |
| `temperature` | 否   | 整数，单位为开尔文                   | `300`        | 水是 300，岩浆是 1300                                                                                                                                                                                                                                                                |
| `viscosity`   | 否   | 整数                                 | `1000`       | 流动得有多慢。水是 1000，岩浆是 6000                                                                                                                                                                                                                                                 |
| `gaseous`     | 否   | 布尔值                               | `false`      | `true`：当作气体处理。`false`：不当作气体处理                                                                                                                                                                                                                                        |
| `creativeTab` | 否   | 标签页名称                           | 无           | 桶所在的标签页。流体的方块也放入同一标签页；此处指定的、没有任何文件定义的标签页会被创建                                                                                                                                                                                             |
| `rarity`      | 否   | `common`、`uncommon`、`rare`、`epic` | `common`     | 流体的稀有度                                                                                                                                                                                                                                                                         |
| `overlay`     | 否   | 纹理路径                             | 无           | 绘制在流体上、紧贴实心面（如玻璃）的一侧的纹理                                                                                                                                                                                                                                       |
| `fillSound`   | 否   | 音效名称                             | 桶的装满音效 | 舀取流体时播放。若音效不存在，会记入日志并使用默认音效                                                                                                                                                                                                                               |
| `emptySound`  | 否   | 音效名称                             | 桶的倒空音效 | 倒出流体时播放，回退规则相同                                                                                                                                                                                                                                                         |
| `isFinite`    | 否   | 布尔值                               | `false`      | `true`：世界中的该流体具有固定的量，它会扩散并变薄，而不是从源头流出。在 `block` 设置中，`potions`、`quantaPerBlock` 和流动速度适用，但 [流动](#流动)、[生物](#生物)、[掉落物](03-blocks-and-items-1.md#掉落物)和[反应](#反应)下的其他规则不适用于它。`false`：普通流体              |
| `block`       | 否   | 对象或 `false`                       |              | `false`：流体在世界中没有方块，见下文。对象：流体方块。`material`（`water`）、`flammability`（`0`）、`fireSpread`（`0`）、`quantaPerBlock`（`0`）、`potions`（无，一个效果列表，施加给站在其中的任何事物，每个写作 `potion,duration,amplifier`，可选的第四部分 `true` 表示环境效果） |
| `requires`    | 否   | 模组 id 或资源包命名空间的列表       | 无           | 除非全部存在，否则跳过该文件                                                                                                                                                                                                                                                         |

设为 `"block": false` 的流体在世界中没有方块。它用于储罐、配方和桶，且其桶无法被倾倒。省略 `block`，或写成对象，其行为与之前相同。

```json
{
  "name": "mist",
  "block": false,
  "still": "mypack:blocks/mist_still",
  "flow": "mypack:blocks/mist_flow"
}
```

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
      { "dimensions": ["minecraft:the_nether"], "flowTicks": 4, "spread": 7, "infinite": true },
      { "dimensions": ["overworld"], "environments": ["storm"], "flowTicks": 20 }
    ]
  }
}
```

| 键            | 必需 | 值             | 默认值                | 作用                                                                                                                                                                                                                                                                            |
| ------------- | ---- | -------------- | --------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `flowTicks`   | 否   | 整数，1 或更大 | 取自 `viscosity`      | 两次流动步之间的刻数。仅对流动生效，优先于 `viscosity`                                                                                                                                                                                                                          |
| `spread`      | 否   | 整数，1 到 15  | 取自 `quantaPerBlock` | 源向两侧能到达的方块数。优先于 `quantaPerBlock`。新版本停在 7 并记录一条警告                                                                                                                                                                                                    |
| `infinite`    | 否   | 布尔值         | `false`               | `true`：流动方块旁边有两个源，且其外侧是固体或源时，会生成新的源。`false`：不会发生                                                                                                                                                                                             |
| `byDimension` | 否   | 行列表         | 无                    | 第一个 `dimensions` 匹配、并且设置了 `environments` 时其也匹配的行生效。每行必须有 `dimensions`，可以设置 `environments`、`flowTicks`、`spread` 和 `infinite`。省略的键回退到流体的值                                                                                           |
| `rain`        | 否   | 对象           | 无（关闭）            | 在露天且所在群系会下雨时，雨落在该流体的流动方块上会将其变为源方块。成员与流体规则文件中的 `rain` 相同（`biomes`、`dimensions`、`chance`、`maxLevel`、`minHeight`、`maxHeight`、`seaLevel`、`inClaims`），`maxLevel` 最高为 15。仅对 `material` 为 `water` 或 `lava` 的流体有效 |
| `infiniteIn`  | 否   | 对象           | 无                    | `biomes` 和/或 `dimensions`：在这些生物群系或维度中，流动方块旁的两个源即使在 `infinite` 为 `false` 时也会生成新的源。它是对 `infinite` 的补充，从不取消它                                                                                                                      |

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
      { "touching": "minecraft:dirt", "becomes": "minecraft:coarse_dirt", "dimensions": ["the_nether"], "environments": ["storm"] },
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
| `explosion`      | 否   | 对象                                                  | 无       | 爆炸。`power`（大于 0 的浮点数，必需）、`fire`（`false`）、`grief`（`true`）、`at`（`touching` 或 `self`，默认 `touching`）。将 `grief` 设为 `false` 时会伤害实体但不破坏方块                                                                                                    |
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
  ],
  "infinite": {
    "biomes": ["minecraft:ocean", "#RIVER"],
    "dimensions": ["overworld"]
  },
  "rain": {
    "biomes": ["minecraft:plains", "#RIVER"],
    "chance": 160,
    "maxLevel": 4,
    "seaLevel": true
  }
}
```

整合包自己的流体无需此文件来处理自身接触。它自己的 `reactions` 已经指定了它所接触的原版流体。

使用 `rain` 时，雨会把浅水变成源。每当原版在玩家附近已加载的区块中为雪或炼药锅选择一列，且该处正在下雨时，该列顶部的流动水如果暴露在天空下，就可能变成源。若多个文件都包含 `rain`，则由第一个与该列匹配的文件决定。

这些规则与 `vanillaClients` 一起工作。它们只是服务器端状态，因此普通客户端不需要整合包中的任何内容。指向服务器未注册方块的规则会连同其错误一起被丢弃。

| 键                    | 必需 | 值             | 默认值       | 作用                                                                                                                                                         |
| --------------------- | ---- | -------------- | ------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `infinite`            | 否   | 对象           | 无（原版）   | `fluid` 必须是 `minecraft:water`。流动方块旁边的两个源只会在列出的地点生成第三个源，其他地方永远不会。省略此键则各处都使用原版规则。岩浆文件会忽略它并报错。 |
| `infinite.biomes`     | 否   | 文本列表       | 任意生物群系 | 生物群系 ID，或 `#` 加上 BiomeDictionary 类型，例如 `#OCEAN`。                                                                                               |
| `infinite.dimensions` | 否   | 文本列表       | 任意维度     | 与 `byDimension` 的名称相同。两个列表都给出时，地点必须同时符合两者。                                                                                        |
| `rain`                | 否   | 对象           | 无（关闭）   | `fluid` 必须是 `minecraft:water`。流动的水在被雨淋到时变成源，如上所述。岩浆文件会忽略它并报错，其中未知的键会丢弃该条目并报错。                             |
| `rain.biomes`         | 否   | 文本列表       | 任意生物群系 | 与 `infinite.biomes` 相同。                                                                                                                                  |
| `rain.dimensions`     | 否   | 文本列表       | 任意维度     | 与 `infinite.dimensions` 相同。                                                                                                                              |
| `rain.chance`         | 否   | 整数，1 或更大 | 160          | 每这么多个被选中的列中转换一个。越小越快；1 会转换每个被选中的列。                                                                                           |
| `rain.maxLevel`       | 否   | 整数，1 到 7   | 4            | 等级 1 到此等级的流动水会被转换。等级 1 紧邻源，7 是最薄的边缘。下落的水永远不会被转换。                                                                     |
| `rain.minHeight`      | 否   | 整数           | 无           | 水方块可以位于的最低 Y。                                                                                                                                     |
| `rain.maxHeight`      | 否   | 整数           | 无           | 水方块可以位于的最高 Y。                                                                                                                                     |
| `rain.seaLevel`       | 否   | true 或 false  | false        | `true`：只有位于世界海平面或以下的水会转换。`false`：水在任何高度都会转换。                                                                                  |
| `rain.inClaims`       | 否   | true 或 false  | true         | `true`：领地内的水会转换。`false`：领地内的水永远不会转换。                                                                                                  |

### 版本说明

- **作用距离。** 1.12.2 允许的 `spread` 最大为 15。新版本停在 7，并记录一条警告，因为其流体水位只有 8 个档位。
- **岩浆中的物品。** 在 1.12.2 上，掉落在岩浆材质流体中的物品会燃烧并弹跳，并伴随燃烧音效。在新版本上它不会弹跳。
- **下沉的物品。** 在 1.12.2 和 26.1.2 上，未设置任何键时，掉落物会在流体中下沉。在 1.20.1、1.21.1 和 26.2 上它会缓慢上浮。设置 `buoyancy` 可使所有版本一致。
- **运动键。** `drag`、`drift` 和 `buoyancy` 由模组在每个版本上应用，而非由游戏自身的流体代码应用。`push` 在 1.12.2 上也由模组应用，在新版本上则设置流体的流向。使用不同整合包的客户端会出现回弹，与任何不匹配的内容一样。
- **熔岩流体与移动。** 在 1.12.2 上，熔岩流体以熔岩物理移动生物，但一旦有了替代燃烧的生物或物品键，则像在陆地上一样移动。在新版本上，除水以外的任何流体中，生物都以水的物理移动。
- **流体中的视野。** 头部在流体中时，岩浆材质会把视野雾化到约 1 个方块，其他材质则约为 20 个方块。当 `drown` 为 `true`，或水材质下省略了 `drown` 时，会绘制水下覆盖层。

## 材料、标签页、音效、矿物词典

*方块与物品*

`<namespace>/materials/*.json`

文件的路径就是材料的名称，工具或盔甲物品随后在 `material` 中引用它。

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

| 键               | 是否必需 | 值                      | 默认值                  | 作用                                                                                                             |
| ---------------- | -------- | ----------------------- | ----------------------- | ---------------------------------------------------------------------------------------------------------------- |
| `harvestLevel`   | 否       | 整数，0 或更大          | `1`                     | 工具等级。0 木、1 石、2 铁、3 钻石；更高等级可以挖掘模组或资源包中要求更高等级的方块                             |
| `durability`     | 否       | 整数                    | `250`                   | 损坏前的使用次数                                                                                                 |
| `efficiency`     | 否       | 浮点数                  | `6.0`                   | 挖掘速度。钻石是 8                                                                                               |
| `damage`         | 否       | 浮点数                  | `2.0`                   | 攻击伤害加成                                                                                                     |
| `enchantability` | 否       | 整数                    | `14`                    | 附魔的优劣程度。金是 22                                                                                          |
| `repairItem`     | 否       | 物品名称，或 `#oreName` | 无                      | 在铁砧中用于修复的物品。以 `#` 开头的值是矿物词典名称，因此登记在该名称下的任意物品都可用于修复（`#netherStar`） |
| `reduction`      | 否       | 四个整数的列表          |                         | 护甲值，顺序为靴子、护腿、胸甲、头盔                                                                             |
| `toughness`      | 否       | 浮点数                  | `0.0`                   | 盔甲韧性，与钻石相同                                                                                             |
| `equipSound`     | 否       | 音效名                  | `item.armor.equip_iron` | 穿上盔甲时的音效                                                                                                 |
| `armorTexture`   | 否       | 纹理前缀                | 文件名                  | 穿戴时的盔甲纹理                                                                                                 |
| `requires`       | 否       | 字符串列表              | 无                      | 必须全部存在的模组 ID、资源包命名空间或 `config:` 选项，否则跳过该文件                                           |

### 创造模式标签页

*材料、标签页、音效、矿物词典*

`<namespace>/tabs/*.json`

除非 `label` 覆盖了它，文件路径即为标签页的名称；方块、物品和流体通过 `creativeTab` 引用它。

```json
{ "label": "rubypack", "icon": "mypack:ruby" }
```

| 键         | 是否必需 | 值         | 默认值 | 作用                                                                                             |
| ---------- | -------- | ---------- | ------ | ------------------------------------------------------------------------------------------------ |
| `label`    | 否       | 字符串     | 文件名 | 标签页的 ID：方块和物品在 `creativeTab` 中引用它，显示的名称来自语言文件中的 `itemGroup.<label>` |
| `icon`     | 否       | 物品名称   | 无     | 标签页上显示的物品                                                                               |
| `requires` | 否       | 字符串列表 | 无     | 必须全部存在的模组 ID、资源包命名空间或 `config:` 选项，否则跳过该文件                           |

标签页只在服务器启动时读取一次，因此修改后需要重启。`/rdpl reload` 和 `/rdplserver reload` 都不会重新读取它们。

### 音效

*材料、标签页、音效、矿物词典*

`<namespace>/sounds/*.json`

文件名由你自己选择，只读取文件夹，多个文件会叠加。

这里的文件会注册一个以文件名命名的音效事件，文件内容不会被读取。音频来自资源包自己的原版格式 `assets/<namespace>/sounds.json`，所以两者都要附带。

音效只在服务器启动时读取一次，因此修改后需要重启。`/rdpl reload` 和 `/rdplserver reload` 都不会重新读取它们。

### 矿物词典

*材料、标签页、音效、矿物词典*

`<namespace>/oredict/*.json`

文件名由你自己选择，只读取文件夹，多个文件会叠加。

为已经存在的物品添加矿物词典名称。每个键是一个矿物词典名称，其值是注册在该名称下的物品，因此文件本身没有固定的键。资源包自己的方块和物品则改在变种的 `oreDict` 中指定它们的名称。

以 `-` 开头的键表示移除：`"-ingotCopper": ["thermalfoundation:material:128"]` 会把该物品从这个名称中移除，而 `["*"]` 会清空这个名称。使用该名称的配方会立即停止匹配该物品，这正是目的所在。没有任何东西注册的名称会被拒绝并报错，名称并不包含的物品也一样。对所有元数据都注册的条目，如原版注册 `plankWood` 的方式，无论你指定哪个元数据，都会被整体移除，日志会说明这一点；也可以用 `:*` 来指定，这样写意思更明确。

**按模式复制。** 含有 `tag` 键的文件不列出名称。它会把注册名与某个模式匹配的每个物品，加入同一个矿物词典名称，因此整合包无需逐一列出成员即可填满该名称。该文件的其他键不会被读取为矿物词典名称。

```json
{
  "tag": "logWoodAll",
  "matches": "^minecraft:log2?$",
  "from": "logWood"
}
```

| 键         | 必需 | 值           | 默认值 | 作用                                                                                                                                                                                       |
| ---------- | ---- | ------------ | ------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `tag`      | 是   | 矿物词典名称 |        | 接收物品的名称。带冒号的名称，例如 `forge:ingots/copper`，若存在对应的矿物词典名称，会转换为该名称。否则日志会说明此版本没有该矿物词典名称，并忽略该文件                                   |
| `matches`  | 是   | 正则表达式   |        | Java 模式，对每个物品的注册名（写作 `namespace:path`）做搜索匹配，因此除非以 `^` 开头或以 `$` 结尾，否则可以匹配名称中的任何位置。没有模式，或模式不是有效表达式的文件会被忽略，日志会说明 |
| `from`     | 否   | 矿物词典名称 | 无     | 仅从已注册在该名称下的物品中复制，并保留它们在此处的元数据。省略时，会测试游戏中的每个物品，每个匹配项都会以所有元数据加入 `tag`。`from` 名称若没有成员，会记录错误，且不复制任何内容      |
| `requires` | 否   | 字符串列表   | 无     | 必须全部存在的模组 ID、资源包命名空间或 `config:` 选项，否则跳过该文件                                                                                                                     |

复制在每个模组注册完物品之后、上述普通文件应用之后运行一次。未匹配到任何物品的模式会记录为警告，该文件不做任何事。配置中的 `content.oreDictionary` 会关闭整个文件夹。

```json
{
  "_note": "ruby equivalents",
  "gemRuby": ["mypack:ruby", "mypack:polished_ruby:1"],
  "oreRuby": ["mypack:ruby_ore", "minecraft:redstone_ore"]
}
```

| 键                | 是否必需 | 值           | 默认值 | 作用                                                        |
| ----------------- | -------- | ------------ | ------ | ----------------------------------------------------------- |
| 矿物词典名称      | 是       | 物品名称列表 |        | 注册在该名称下的物品。元数据作为第三部分，`"mypack:ruby:1"` |
| 以 `_` 开头的名称 | 否       | 任意内容     |        | 被跳过，所以文件可以给自己留一条备注                        |

矿物词典只在服务器启动时读取一次，因此修改后需要重启。`/rdpl reload` 和 `/rdplserver reload` 都不会重新读取它。

## 属性覆盖

*方块与物品*

`<namespace>/overrides/<target>/<name>.json`

路径指明目标：`overrides/` 之后的所有内容就是被更改的方块、物品或药水类型的命名空间和名称。

在其他任何地方，资源包要么替换一个文件，要么添加一个。覆盖两者都不是：它更改一个已经存在的方块、物品或药水类型的属性，无论是原版还是模组的，而不触碰它的任何文件。路径指明目标，所以 `overrides/minecraft/stone.json` 更改 `minecraft:stone`，`overrides/tconstruct/<name>.json` 以同样的方式更改该模组的方块。

覆盖文件可以用选择器代替路径：`"items": [...]`、`"blocks": [...]` 或 `"fluids": [...]`。使用选择器时，路径不再指明目标，只用于为文件命名。物品键会作用于所有被选中的物品，方块键作用于所有被选中的方块，[流体键](#流体属性)作用于所有被选中的流体。物品和方块条目采用物品选择器的形式：id、`ns:*`、`ns:id:meta`、`#ore` 和 `@tab:<name>`。`effects` 只能使用路径，在选择器文件中会被忽略并报错。`weight` 按每个物品自身的 id 匹配，因此对选择器同样有效。

```json
{
  "items": ["mypack:*", "minecraft:iron_sword"],
  "fireResistant": true,
  "rarity": "rare"
}
```

下面一次性展示了所有的键。实际的文件只写需要的那些。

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
  "blocksSpawns": { "radius": 48, "mobs": "hostile" },
  "blocksWeather": { "radius": 32 },
  "randomTick": { "becomes": "minecraft:obsidian", "chance": 0.05 },
  "collision": false,
  "speedFactor": 0.4,
  "jumpFactor": 1.8,
  "creativeTab": "decorations",
  "harvestLevels": { "pickaxe": 3, "shovel": 2 },
  "rarityWhen": [ { "nbt": "{charged:1b}", "rarity": "epic" } ],
  "glint": true,
  "full3d": true,
  "maxStackSize": 16,
  "maxDamage": 250,
  "containerItem": "minecraft:bucket",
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

每个键都是可选的，文件只更改它所指名的内容，所以位于 `overrides/minecraft/stone.json` 的文件只包含 `hardness`、`light` 和 `soundType`，就能让石头几乎瞬间挖开、发光，并且听起来像玻璃。一个文件可以同时带有方块、物品和药水的键。当目标是方块时，这些键生效：

| 键              | 值                               | 作用                                                                                                                                                                      |
| --------------- | -------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `hardness`      | 浮点数                           | 挖掘时间，与方块定义接受的数值相同                                                                                                                                        |
| `resistance`    | 浮点数                           | 爆炸抗性                                                                                                                                                                  |
| `slipperiness`  | 浮点数                           | `0.6` 是普通地面，`0.98` 是冰                                                                                                                                             |
| `light`         | `0` 到 `15`                      | 发出的光                                                                                                                                                                  |
| `lightOpacity`  | `0` 到 `255`                     | 方块阻挡多少光                                                                                                                                                            |
| `soundType`     | 音效类型之一                     | 脚步、放置和破坏的音效                                                                                                                                                    |
| `harvestTool`   | 工具类别                         | 用什么挖掘它；`harvestToolLevel`，默认 `0`，设定等级                                                                                                                      |
| `flammability`  | 整数                             | 它多容易被烧掉；`fireSpread`，默认 `5`，火多容易蔓延到它                                                                                                                  |
| `blocksSpawns`  | 对象                             | 使该方块阻止其周围的自然生成，其 `radius`、`mobs` 和 `entities` 与方块定义中的[生成屏蔽](03-blocks-and-items-1.md#生成与天气屏蔽)相同。方块自身定义设置的屏蔽会被此项替换 |
| `blocksWeather` | 对象                             | 使该方块阻挡其周围的雨和雪，其 `radius` 与方块定义中的[天气屏蔽](03-blocks-and-items-1.md#生成与天气屏蔽)相同。方块自身定义设置的屏蔽会被此项替换                         |
| `randomTick`    | 对象                             | 方块在随机刻时变成另一种方块，其 `becomes`、`chance` 和 `sound` 与方块定义中的[`randomTick`](03-blocks-and-items-1.md#文件键)相同。若方块自身有随机刻，它仍会先运行       |
| `collision`     | `false` 或六个 0 到 1 之间的数字 | 替换实体碰撞的箱体，写法与方块定义中的[`collision`](03-blocks-and-items-1.md#文件键)相同。`false` 让实体直接穿过。适用于自行构建碰撞箱的方块，如栅栏、楼梯和玻璃板        |
| `speedFactor`   | 数字，0 或更大                   | 实体在该方块上时，其速度每刻乘以该值，与方块定义中的[`speedFactor`](03-blocks-and-items-1.md#文件键)相同                                                                  |
| `jumpFactor`    | 数字，0 或更大                   | 乘以从该方块上起跳的怪物或玩家的跳跃高度，与方块定义中的[`jumpFactor`](03-blocks-and-items-1.md#文件键)相同                                                               |
| `creativeTab`   | 标签页名称                       | 将方块移至该标签页                                                                                                                                                        |

### 物品属性

*属性覆盖*

当目标是物品时，这些键生效：

| 键               | 值                                              | 作用                                                                                                                                                                                                                                                          |
| ---------------- | ----------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `maxStackSize`   | `1` 到 `64`                                     | 堆叠上限                                                                                                                                                                                                                                                      |
| `maxDamage`      | 整数                                            | 耐久度                                                                                                                                                                                                                                                        |
| `containerItem`  | 物品名称                                        | 留在合成网格中，就像桶那样                                                                                                                                                                                                                                    |
| `food`           | 对象                                            | 使物品可食用，见下文                                                                                                                                                                                                                                          |
| `weight`         | 0 或更大的数字                                  | 该物品（若为方块则为其物品）的携带重量，单位与重量文件相同。优先于所有重量文件条目。见[物品重量](04-crafting-loot-and-trade.md#物品重量)                                                                                                                      |
| `fireResistant`  | `true` 或 `false`                               | 掉落的该物品不会在火或岩浆中烧毁。替换物品文件中该项的值，仅对此键生效                                                                                                                                                                                        |
| `rarity`         | `common`、`uncommon`、`rare`、`epic` 或聊天颜色 | 仅对此键替换物品文件中的 `rarity`。优先于所有变体自身的 `rarity`。未知名称会记录错误，并使物品变为 `common`                                                                                                                                                   |
| `rarityWhen`     | 对象列表                                        | 按堆叠的数据或元数据决定稀有度，写法与[物品文件](#物品文件键)中的相同。这些条目会先于物品自身的条目尝试                                                                                                                                                       |
| `glint`          | `true` 或 `false`                               | 强制开启或关闭附魔光效                                                                                                                                                                                                                                        |
| `full3d`         | `true` 或 `false`                               | 像工具一样持握（`true`），或像普通物品一样持握（`false`）                                                                                                                                                                                                     |
| `enchantability` | 整数，0 或更大                                  | 附魔台为其给出的附魔的质量，适用于任何物品。金为 22                                                                                                                                                                                                           |
| `creativeTab`    | 标签页名称                                      | 将物品移至该标签页                                                                                                                                                                                                                                            |
| `harvestLevels`  | 工具类别到等级的对象                            | 为其列出的每个工具类别设置物品的采集等级，例如 `pickaxe`                                                                                                                                                                                                      |
| `attributes`     | 对象                                            | 替换物品文件中的 `attributes`，仅对此键生效。写法与物品文件相同：`{"generic.attackDamage": 4}`，或完整写法，包含 `amount`、`operation`（`0` 到 `2`）和 `slot`（`mainhand`、`offhand`、`feet`、`legs`、`chest` 或 `head`）。未指定 `slot` 时使用物品的自然槽位 |
| `repair`         | `false`，或物品 id、`ns:id:meta`、`#ore` 或 `*` | 替换物品文件中的 `repair`，仅对此键生效。`false` 拒绝在铁砧上修复。`true` 或空字符串会输出错误并保持修复规则不变                                                                                                                                              |

既是方块又是物品的名称，而每个可放置方块的物品都是这样，可以从一个文件中同时接受两组键：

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

放在 `overrides/minecraft/planks.json`，这会让木板的破坏速度和泥土差不多，并且可以被吃掉。`food` 接受 `heal`（`1`）、`saturation`（`0.6`）、`alwaysEdible`（`false`；`true` 允许在饥饿条已满时进食）和 `effects`，其条目的写法与药水类型完全相同。已经是食物的物品会接受新的 `heal`、`saturation` 和 `alwaysEdible`；对这类物品使用 `effects` 不受支持，日志会说明这一点。当可食用的物品会放置方块时，要对着天空进食，因为对着方块会把它放下：这是原版的使用顺序，不是缺陷。

### 流体属性

*属性覆盖*

包含 `fluids` 列表的文件会修改已经存在的流体。该列表包含流体名称，或用 `*` 表示所有流体；以下键仅在此类文件中生效：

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

| 键                | 值                                     | 作用                                         |
| ----------------- | -------------------------------------- | -------------------------------------------- |
| `temperature`     | 整数，开尔文                           | 流体的温度                                   |
| `density`         | 整数                                   | 负值会使其上浮                               |
| `viscosity`       | 整数                                   | 流动的缓慢程度                               |
| `luminosity`      | `0` 至 `15`                            | 发出的光照                                   |
| `gaseous`         | `true` 或 `false`                      | 是否被视为气体                               |
| `color`           | 十六进制颜色                           | 流体的着色                                   |
| `rarity`          | `common`、`uncommon`、`rare` 或 `epic` | 流体的稀有度                                 |
| `unlocalizedName` | 文本                                   | 流体显示的名称，从语言键 `fluid.<text>` 读取 |

### 药水类型效果

*属性覆盖*

文件顶层的 `effects` 会直接重写药水类型的效果列表：

```json
{
  "effects": [
    { "potion": "minecraft:levitation", "duration": 200, "amplifier": 0 }
  ]
}
```

放在 `overrides/minecraft/swiftness.json`，迅捷药水现在会赋予飘浮效果。每个条目接受 `potion`（必需）、`duration`（`3600`）、`amplifier`（`0`）、`ambient`（`false`）和 `showParticles`（`true`），与 `potion_types/` 中相同，并且列表不能为空。

### 其他模组、重载与限制

*属性覆盖*

由其他模组拥有的目标应当在 `requires` 中带上该模组，这样当该模组未安装时，文件会被悄悄跳过，而不是被报告为缺失目标：

```json
{
  "requires": ["tconstruct"],
  "hardness": 1.0
}
```

覆盖是实时的。原始值会在第一次更改之前被记住，所以禁用资源包并运行 `/rdpl reload` 就能让一切恢复原样，无需重启；每次进入世界时也会如此。每个目标一个文件：当两个资源包覆盖同一样东西时，较晚的资源包的文件会整个替换较早的那个，日志会说明这一点。

这也包括 `randomTick`：由重载添加或移除的规则会立即生效，对已加载的区块和新生成的区块都是如此。

有两个值得了解的限制。自身代码会计算某个属性的方块或物品会忽略背后的字段，所以覆盖虽然生效，却什么也不会改变；原版只在楼梯的爆炸抗性上这样做，但模组可以在任何地方这样做。而且被改为可食用的物品只对没有自己右键行为的物品有效：使用时本来就会做某件事的物品会继续做那件事。

覆盖需要资源包同时存在于客户端和服务器上，因为挖掘速度、光照和进食都发生在玩家的画面上，所以它们不适用于服务端资源包。`content` 配置类别中的 `overrides` 会完全关闭该文件夹。

**`/rdplserver reload` 会重新加载的内容。** 以下文件夹会在运行中的世界里重新读取：`anvils`、`affixes`、`enchanting`、`sleeping`、`hardness`（分组，而非替换方块的世界生成阶段）、`raids`、`ranks`、`fluids`（原版流体规则）、`orders`、`disabled`（隐藏或禁止的物品和方块，不包括已移除的配方）、`dungeons`、`dungeonthemes`、`structuremaps`、`exposures`、`gates`、`intro`、`weights` 以及生物掉落物。只有在资源包更改后条件才成立的处理器会在重载末尾注册。清空 `weights` 会立即清除所有客户端上的重量显示。

**仍需重启才能生效的内容。** `materials`、`tabs`、`sounds`、`oredict`、容器、传送门和升级方块与物品文件、`entities`（实体变种）、交易门的数据、世界生成中的硬度方块替换、禁用文件已移除的配方以及已填充的生成器、`worldgen` 下的所有内容，以及 `celestial`、`dimensions` 和 station 文件。修改其中任何一项并重载不会有任何效果，直到服务器重新启动。

## 硬度分组

*方块与物品*

`<namespace>/hardness/*.json`

文件的路径只在日志中为分组命名，没有其他东西读取它，所以多个文件会叠加。

给一组方块一个挖掘时间倍率，按每个方块位置掷取。方块本身永远不会被更改：不注册任何东西，不向世界写入任何东西，而不带该资源包打开的世界就是普通的原版。

```json
{
  "blocks": ["minecraft:stone:0"],
  "except": [{ "block": "minecraft:stone", "properties": { "variant": "andesite" } }],
  "miningTime": { "min": 1.0, "max": 20.0 },
  "blastResistance": { "min": 1.0, "max": 4.0 },
  "buckets": 10,
  "minHeight": 0,
  "maxHeight": 255,
  "unbreakable": false,
  "field": { "type": "speckle", "spread": 0.15 },
  "keeps": false,
  "adventure": { "tools": ["minecraft:iron_pickaxe"], "teams": ["red"], "players": [], "entities": ["mypack:digger"] },
  "advancement": "mypack:deep_miner",
  "team": "red",
  "dimensions": ["overworld"], "dimensionsAreBlacklist": false,
  "environments": ["storm"],
  "becomes": { "advancement": "mypack:deep_miner", "block": "mypack:rich_ore" },
  "requires": ["mypack"]
}
```

### 挖掘与爆破

*硬度分组*

| 键                | 必需 | 值                               | 默认值  | 作用                                                                                                                                                                                                     |
| ----------------- | ---- | -------------------------------- | ------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `blocks`          | 是   | 方块名称或对象的列表             |         | 该分组。与世界生成的 `replace` 相同的三种形式                                                                                                                                                            |
| `except`          | 否   | 方块名称或对象的列表             | 无      | 从分组中取出，无论 `blocks` 怎么写                                                                                                                                                                       |
| `miningTime`      | 否   | 数字，或含 `min` 和 `max` 的对象 | `1.0`   | 方块需要多少倍的时间才能破坏，对玩家和 `digs` 生物都一样                                                                                                                                                 |
| `blastResistance` | 否   | 数字，或含 `min` 和 `max` 的对象 | `1.0`   | 乘以方块的爆炸抗性                                                                                                                                                                                       |
| `buckets`         | 否   | 1 到 256                         | `10`    | 范围被划分成多少级                                                                                                                                                                                       |
| `minHeight`       | 否   | 整数                             | `0`     | 低于此高度，掷取结果为最硬的一级                                                                                                                                                                         |
| `maxHeight`       | 否   | 整数                             | `255`   | 高于此高度，掷取结果为最硬的一级                                                                                                                                                                         |
| `unbreakable`     | 否   | 布尔值                           | `false` | `true`：无论 `miningTime` 如何设置，生存或冒险模式下的玩家和任何 `digs` 生物都无法挖掉该分组的方块。创造模式仍可挖掉它们，爆炸仍以 `blastResistance` 为准。`false`：它们按 `miningTime` 设定的速度被挖掉 |
| `field`           | 否   | 对象                             | 见下文  | 掷取结果聚集成的形状                                                                                                                                                                                     |
| `requires`        | 否   | 模组 id 或资源包命名空间的列表   | 无      | 除非全部存在，否则跳过该文件                                                                                                                                                                             |

单个数字会让分组中的每个方块都得到相同的倍率，不做任何掷取。`min` 和 `max` 则按位置掷取：分布场为空的地方取 `max`，团块中心取 `min`，两者之间的级数由 `buckets` 决定。

### 冒险挖掘与解锁

*硬度分组*

| 键            | 必需 | 值               | 默认值  | 作用                                                                                                                                                                                                                                                                                                                             |
| ------------- | ---- | ---------------- | ------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `keeps`       | 否   | 布尔值           | `false` | `true`：方块被挖掉后仍留在原处：掉落物、经验、工具损耗和破坏音效都会发生，而方块仍然在那里可以再次挖掘，因此该分组成为一条无穷无尽的矿脉，节奏由 `miningTime` 决定。`block_break` 脚本事件会在任何掉落之前首先触发，取消它的脚本会停止挖掘，且不产生任何掉落。创造模式照常将其移除。`false`：方块被挖掉后照常移除                |
| `adventure`   | 否   | 对象             | 无      | 谁可以在冒险模式下破坏该分组，否则冒险模式下什么都破坏不了。`tools` 列出手中必须持有其一的物品，留空表示持有任何东西均可；`teams`、`players` 和 `entities` 指明是谁，队伍和玩家用名称，生物用其实体 id（用于 `digs` 任务），三者都为空则表示任何持有该工具的人。生存和创造模式不受影响                                           |
| `advancement` | 否   | `namespace:path` | 无      | 只有玩家获得该进度之后，该分组才对其生效。两个分组可以指定同一个方块，一个带进度，一个不带，已解锁的那个优先；没有该进度的玩家得到普通分组，若没有普通分组则是原版。生物不持有进度，所以带进度限制的分组永远不会作用于 `digs` 任务，而爆炸抗性和纹理掷取不属于任何玩家，来自普通分组                                             |
| `becomes`     | 否   | 对象             | 无      | 任何玩家一旦获得 `advancement`，该分组的方块就会在全世界范围内变成另一种方块：`{ "advancement": "mypack:deep_miner", "block": "mypack:rich_ore" }`。每个已加载的区块会立即被扫描，之后加载的区块会在载入时被扫描，之后生成的区块会在其矿石放置之后立即被扫描，所以旧方块会彻底消失。给新方块一个自己的分组，可以改变它的挖掘方式 |

### 适用对象与范围

*硬度分组*

| 键                                                                                                      | 是否必需 | 值           | 默认值  | 作用                                                                                                                                                                                                                                |
| ------------------------------------------------------------------------------------------------------- | -------- | ------------ | ------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `team`、`notTeam`、`anyTeam`、`tag`、`objective`、`scoreAtLeast`、`scoreOf`、`dietAtLeast`、`dietCount` | 否       | 与配方锁相同 | 无      | 玩家需要具备的身份，分组才会对其生效；检查方式与配方锁相同，同时设置 `advancement` 时两者都要满足。生物没有身份，因此此类分组永远不会到达 `digs` 任务                                                                               |
| `dimensions`                                                                                            | 否       | 维度名称列表 | 任意    | 该分组只在这些维度中生效；当 `dimensionsAreBlacklist` 为 `true` 时，则在这些维度之外的所有维度中生效。名称与流体的 `byDimension` 相同，也可以使用数字 id。挖掘速度、爆炸抗性和材质抽取都跟随它，在其他维度中 `becomes` 不会改动方块 |
| `dimensionsAreBlacklist`                                                                                | 否       | 布尔值       | `false` | `true`：该列表是需要避开的维度。`false`：该列表是唯一使用的维度                                                                                                                                                                     |
| `environments`                                                                                          | 否       | 环境名称列表 | 任意    | 只有在方块所处位置激活了其中一个环境时，该分组才会计入。若同时设置了 `dimensions`，两者都必须匹配。挖掘速度、爆炸抗性和纹理随机选取都随之而定                                                                                       |

爆炸抗性和纹理随机选取不属于任何玩家，因此带有玩家条件的分组永远不会为它们提供加成。

### 分布场

*硬度分组*

掷取并不是对每个方块完全独立进行的，否则硬与软就成了纯粹的杂点，没有任何形状可言。`field` 决定它采取什么形状，而 `type` 在达成这一点的两种方式中择一。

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

每个方块各自抽取自己的级数，相隔一面的方块可以把较弱的一级传给它。这样得到密集、细粒的斑点，大多数只有一个方块，偶尔在它们相接处出现较大的一片。在这一点上，它更接近本模组所借鉴的那个模组中的挖掘手感。

```json
{
  "field": {
    "type": "speckle",
    "chances": [30, 30, 20, 20, 10, 10, 10, 10, 50],
    "spread": 0.15
  }
}
```

| 键        | 必需 | 值                   | 默认值                                 | 作用                                                           |
| --------- | ---- | -------------------- | -------------------------------------- | -------------------------------------------------------------- |
| `chances` | 否   | 整数列表，每千分之几 | `[30, 30, 20, 20, 10, 10, 10, 10, 50]` | 方块从每一级起步的频率，最软的在最后。剩下的部分就是最硬的一级 |
| `spread`  | 否   | 0.0 到 1.0           | `0.15`                                 | 一级传给相邻方块的频率，弱一级或弱三级                         |

该列表按最软的在最后来读取，所以最后一项是最软的一级，第一项比最硬的高一级。上面的数字加起来是千分之 190，所以大约十个方块中有八个不会抽到自己的一级，起点就是最硬的一级。`spread` 会把其中一些提高，结果是略多于十分之七的方块仍停在最硬的一级，其余散布在较软的各级中。

#### seeded

*分布场*

种子位于由世界和位置算出的格点上，方块的级数取决于它离最近的一个种子有多近。这样得到数量更少、更大、更圆并且相互连接的斑块，并且它可以长出臂。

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

| 键         | 必需 | 值               | 默认值 | 作用                     |
| ---------- | ---- | ---------------- | ------ | ------------------------ |
| `cell`     | 否   | 整数，单位为格   | `8`    | 种子之间相距多远         |
| `seeds`    | 否   | 1 到 4           | `1`    | 每个单元中的种子数       |
| `reach`    | 否   | 浮点数，单位为格 | `3.0`  | 一个种子的影响延伸多远   |
| `arms`     | 否   | 0 到 6           | `0`    | 从每个种子向外辐射的臂数 |
| `armReach` | 否   | 浮点数，单位为格 | `0.0`  | 臂延伸多远               |

不写 `arms` 时斑块是圆的。给种子加上臂，就把它变成带卷须的结，而相邻结的臂会相互伸向对方，这就成了矿脉而不是团块。让 `reach` 保持在 `cell` 的一半以上，否则斑块无法相接，你得到的就是彼此之间空无一物的独立圆球。

### 显示方式

*硬度分组*

倍率本身是看不见的。想让玩家看出哪些方块坚硬，就给方块一个方块状态，每一级一个变种，权重全部相等，从最硬的开始列出：

```json
{
  "variants": {
    "normal": [
      { "model": "mypack:stone_step0", "weight": 1 },
      { "model": "mypack:stone_step1", "weight": 1 }
    ]
  }
}
```

Minecraft 本来就会根据方块的位置挑选变种，而硬度分组把级数交给它，这样纹理和倍率始终一致。

有三件事必须做对，而且出错时没有一件会自己提示。

**恰好 `buckets` 个条目，权重全部相同。** 级数被当作列表中的位置使用，所以长度不同的列表，或权重不同的列表，会悄悄指向错误的纹理。

**模型名称前不要带 `block/`。** 方块状态会自己加上 `block/`，所以 `"model": "mypack:step_stone"` 读取的是 `models/block/step_stone.json` 处的文件。写成 `mypack:block/step_stone` 则会去找 `models/block/block/step_stone.json`，而那里什么都没有，该条目会被悄无声息地丢弃。

**与游戏所请求的键相同。** 并不是每个方块都按其属性的读法来设键。原版石头把一切都放在 `normal` 之下，而不是 `variant=stone`，所以只写 `variant=stone` 的覆盖会被合并进去，然后再也没有人看它。两个键都写是安全的，因为合并是按键进行的，而且资源包的优先级高于之前的内容。

将 `worldgenDebug` 设为 `true` 后，每个硬度分组在进入世界时都会与其烘焙好的模型核对，指出方块状态的名称、剩下多少个变种、每个变种最终得到什么纹理，以及游戏为此合并了哪些资源包。这是找出上述三个问题中任何一个的最快办法，当覆盖某个共享方块状态改变了该分组从未提及的某个状态时，它也会发出警告。

### 它不涉及的范围

*硬度分组*

只有玩家自己的挖掘会被更改。破坏方块的机器直接读取方块的硬度，不受影响。玩家放置的方块与其他任何方块一样被掷取，因为掷取属于位置而不属于方块，而被带到别处的方块则采用新位置所给出的值。

## 草种子

*方块与物品*

`<namespace>/grass_seeds/*.json`

文件的路径只在日志中指明它，其他地方都不读取它，因此多个文件可以叠加。

更改破坏高草时可能掉落的种子。资源包可以把自己的种子加入列表，也可以把某个种子（包括原版的）从中移除。

```json
{
  "add": [ { "item": "mypack:rice", "weight": 10 } ],
  "remove": ["minecraft:wheat_seeds"],
  "requires": ["mypack"]
}
```

| 键             | 类型           | 默认值 | 作用                                                                                                            |
| -------------- | -------------- | ------ | --------------------------------------------------------------------------------------------------------------- |
| `add`          | 列表           | 无     | 要添加的种子。每个条目是带有下列键的对象。                                                                      |
| `add[].item`   | 物品 id        | 无     | 种子物品，写作 `namespace:name` 或 `namespace:name:meta`。未知物品会在日志中用一行指出文件和 id，并跳过该条目。 |
| `add[].weight` | 数字           | `10`   | 该种子相对列表中其他种子的出现概率。原版小麦种子的权重为 10。不会低于 1。                                       |
| `remove`       | 物品 id 的列表 | 无     | 要从列表中移除的种子物品，原版的也包括在内。没有匹配任何条目的 `remove` 会在日志中注明未匹配到任何内容。        |
| `requires`     | 列表           | 无     | 必须全部已加载的资源包 id，文件才会生效。                                                                       |

每个文件的移除先执行，然后是所有文件的添加，因此在一个文件中被移除、在另一个文件中被添加的种子依然存在。每次重载前，列表都会恢复为游戏自身的列表，所以移除资源包后会恢复小麦种子。

---

[目录](../../HOWTO.md#简体中文) · [← 上一页](03-blocks-and-items-1.md) · [下一页 →](04-crafting-loot-and-trade.md)
