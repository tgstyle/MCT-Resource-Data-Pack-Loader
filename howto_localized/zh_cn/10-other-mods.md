[目录](../../HOWTO.md#简体中文) · [← 上一页](09-control-2.md) · [下一页 →](11-reference.md)

# 其他模组

## Universal Tweaks

*其他模组*

Universal Tweaks 与本模组的若干原版调整有重叠。在重叠之处，本模组会退让（每次都记入日志，指明跳过了什么），而不是让两个模组去编辑同一个方法。

| 重叠的内容        | 本模组何时退让                            |
| ----------------- | ----------------------------------------- |
| `promptLeafDecay` | Universal Tweaks 开启了 `Fast Leaf Decay` |
| `lenientPaths`    | Universal Tweaks 开启了 `Lenient Paths`   |
| `cactusMaxHeight` | 安装了 Universal Tweaks                   |
| `caneMaxHeight`   | 安装了 Universal Tweaks                   |
| 下界传送门返回    | 安装了 Universal Tweaks                   |

前两项从 `config/Universal Tweaks - Tweaks.cfg` 中读取 Universal Tweaks 自己的开关，所以在那里关闭其中一项，就把这项工作交还给本模组。高度这一对没有可读取的开关，只有 `Cactus Size` 和 `Sugar Cane Size`，所以只要存在 Universal Tweaks，本模组就一律退让，你需要改在那里设置高度。

**下界传送门返回**：本模组会记录你进入下界的位置并把你送回那里，而不是采用原版对最近传送门的搜索。Universal Tweaks 有自己的处理方式，所以安装它时这一项会被完全跳过。

**以上内容都不会影响资源包。** 上面所说的一切都是关于 Minecraft 自己的仙人掌、甘蔗、树叶、小径和传送门。你的资源包所定义的方块自带它们自己的行为，而 `portals/*.json` 下的资源包传送门是 Universal Tweaks 从未见过的独立系统。

## Mo' Villages

*其他模组*

Mo' Villages 添加村庄生物群系并替换村庄材料，这两件事资源包同样可以设置。与 Universal Tweaks 的重叠不同，这里由资源包保留最终决定权。

| 重叠的内容                | 会发生什么                                                                                                                               |
| ------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------- |
| 村庄的 `structureSpacing` | Mo' Villages 在本模组询问之后，根据 `villageDistance` 设定自己的间距。如果资源包指定了间距，本模组会把它的数字改回去，并在日志中说明一次 |
| `villageBlocks`           | Mo' Villages 按生物群系替换村庄材料，并把这次替换标记为最终。资源包的映射在那之后才应用，所以资源包胜出                                  |
| 村庄的 `structureBiomes`  | Mo' Villages 把它的生物群系加入游戏自己的列表。资源包的白名单仍然决定哪些得以保留                                                        |

这里没有任何东西需要开启。如果资源包既没有指定间距也没有指定方块映射，本模组不做干预，由 Mo' Villages 自行处理。

两个模组都安装时，有两点值得知道。Mo' Villages 也会设置 `minTownSeparation`，这在 1.12 中完全不起作用：该字段只被写入一次，游戏和本模组都从不读取。另外，村庄的方块在 `villageBlocks` 运行之前就已由 Mo' Villages 按生物群系决定，所以同时映射原方块和 Mo' Villages 替换成的方块，就能无论哪种情况都捕获到村庄，即同时写 `minecraft:cobblestone=...` 和 `minecraft:brick_block=...`。

## CoFH World

*其他模组*

要求 CoFH World 的模组可以在没有它的情况下加载，这项要求会被自动移除，但真正调用其 API 而会崩溃的模组除外。

这样一来它们自己的生成不会发生，因为读取它们 `assets/<modid>/world/*.json` 的正是 CoFH World。资源包需要自行弥补这一点。

否则，`readCofhWorldFiles` 会直接从模组 jar 中读取这些文件，并通过本模组生成它们。它默认为 `false`，并在安装了真正的 CoFH World 时退让，那时生成照常进行。每一个会产出东西的 CoFH 生成器和分布都会被转换，映射到上面的形状和扩散上。这些形状是本模组自己的几何，所以湖泊或尖塔看起来不会完全相同。加权结构列表、旋转与镜像表、忽略方块列表以及石笋的收束都会一并沿用。收束是按形状而不是按公式匹配的，所以尖塔的轮廓接近但不完全相同。

把这些文件翻译成资源包是受支持的途径，也是改变它们所生成内容的唯一方式。

## Lost Cities

*其他模组*

Lost Cities 用自己的生成器取代了主世界生成器，所以任何接入普通生成器的东西在它的世界上都会失效。仅在安装了 Lost Cities 时才加载的兼容代码带来了三样东西：

- `generatorOptions` 塑造城市之间和城市之下的陆地。Lost Cities 只读取噪声设置，所以地面高度、水位、洞穴、湖泊和结构开关都出自它自己的配置档案，`seaLevel` 在它的世界上不起作用；日志中的摘要会这样说明。`terrainWorldTypes` 像对待其他类型一样对它进行限制，以 `lostcities` 匹配。
- 虚空世界可以工作，包括由完全屏蔽的生物群系列表所带来的那种。城市和陆地都消失了，平台和出生点的表现与其他任何地方相同。
- 资源包生物群系的 `stoneBlock` 会替换其下方的石头，适用于 Lost Cities 拥有的每一种地貌类型：普通、浮空、太空和洞穴。

城市本身不归本模组改动。它们有多大、多常见，建筑由什么构成，地面和水位，这一切都在 Lost Cities 自己位于 `config/lostcities` 下的配置档案文件中，它的建筑 JSON 也通过同一处自己的 `assets` 设置加载。携带 Lost Cities 世界的资源包要把这些文件一并带上，就像携带任何其他模组的配置一样。

把 `worldType` 设为 `lostcities`，会让每个新世界都成为 Lost Cities 世界，与让它成为 `biomesop` 或 `realistic` 的方式相同。强制指定类型会丢弃世界原本会带有的设置，所以世界会落在 Lost Cities 的默认配置档案上，而 `config/lostcities/general.cfg` 中的 `defaultProfile` 指明那是哪一个。反过来，强制指定另一种类型的资源包，会让选择了 Lost Cities 的玩家用不上它，所以打算把这一选择留给玩家的资源包，应把 `lostcities` 加入 `worldTypeExceptions`。

其余一切从一开始就没有经过生成器，与其他地方的工作方式相同：资源包的世界生成、矿石和生物群系屏蔽、结构间距和刷怪笼、平整基岩、回溯生成、预生成，以及它的两张箱子战利品表，都像其他战利品表一样可以覆盖和注入。

## Blast Plaster 集成

*其他模组*

`<namespace>/blastplaster/*.json`

文件名由你自己选择，只读取这个文件夹，多个文件会叠加。

Blast Plaster（本模组的依赖）负责爆炸后的行为：逐方块修复弹坑、感知树木的砍伐、掉落物控制。它自身只读取一份全局配置。由资源包驱动时，它按**维度**作答，由资源包提供决定，而不是要求玩家去编辑配置。村庄的树木砍伐也复用它的树木几何，这就是为什么新道路上方的树会整棵倒下。没有资源包文件时，Blast Plaster 的行为与单独安装时完全一样。

写在文件顶层的键适用于所有地方；`dimensions` 块按维度 id 为某一个维度覆盖它们。资源包从未提及的任何内容都保持 Blast Plaster 自己配置所说的样子，所以资源包只需设置它在意的那几项，其余不动。

每个键一次全部展示。真实的文件只写其中需要的那些。

```json
{
  "explosionMode": "EJECT_DROPS",
  "healCreepers": true,
  "healNonPlayerTNT": true,
  "healWither": true,
  "healAll": false,
  "processPlayerIgnitedTNT": false,
  "customEntitiesToHeal": ["icbmclassic:missile"],
  "healFullTrees": true,
  "maxTreeSize": 400,
  "minimumTicksBeforeHeal": 200,
  "randomTickVar": 20,
  "overrideBlocks": false,
  "enableFakeTossedBlocks": true,
  "enableExplosionFlash": true,
  "explosionFlashDuration": 10,
  "explosionFlashLightLevel": 15,
  "explosionFlashParticleCount": 40,
  "explosionFlashPulses": 2,
  "enableExplosionSmoke": true,
  "explosionSmokeDuration": 100,
  "explosionSmokeParticleCount": 30,
  "playerTNTAlwaysDrops": false,
  "playerTNTDropFullBlocks": false,
  "enableDropSuppression": true,
  "dtSpecialDrops": true,
  "preventMobDrops": false,
  "blockConversions": ["minecraft:stone=minecraft:cobblestone@0.75", "#logWood=minecraft:log:0@0.5"],
  "dimensions": {
    "-1": { "explosionMode": "HEAL", "minimumTicksBeforeHeal": 200 },
    "1": { "enableExplosionSmoke": false }
  }
}
```

`explosionMode` 是首要开关：`HEAL` 随时间推移恢复弹坑，`EJECT_DROPS` 留下坑洞并掉落大约三分之一的方块（原版行为），`VISUAL_TOSS` 留下坑洞且不掉落任何东西。由资源包驱动时，默认值是 `EJECT_DROPS`（而不是 Blast Plaster 的 `HEAL`），所以未经配置的安装表现得与原版一样。

| 键                                                                                                          | 值                                   | 作用                                                                                                                                                                                                                                |
| ----------------------------------------------------------------------------------------------------------- | ------------------------------------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `explosionMode`                                                                                             | `HEAL`、`EJECT_DROPS`、`VISUAL_TOSS` | 爆炸之后会发生什么                                                                                                                                                                                                                  |
| `healCreepers`、`healNonPlayerTNT`、`healWither`、`healAll`                                                 | true 或 false                        | `true`：这些爆炸会被处理。`false`：它们不受影响                                                                                                                                                                                     |
| `processPlayerIgnitedTNT`                                                                                   | true 或 false                        | `true`：玩家点燃的 TNT 与其他爆炸一同处理。`false`：不予处理                                                                                                                                                                        |
| `customEntitiesToHeal`                                                                                      | 实体名称列表                         | 来自其他模组的爆炸，写成 `modid:entity`                                                                                                                                                                                             |
| `healFullTrees`                                                                                             | true 或 false                        | `true`：被爆炸削去一角的树会被整棵取走或整棵恢复。`false`：树会被拦腰截断                                                                                                                                                           |
| `maxTreeSize`                                                                                               | 数字                                 | 一棵树最多可以占用多少方块，超过则放过它                                                                                                                                                                                            |
| `minimumTicksBeforeHeal`, `randomTickVar`                                                                   | 数字                                 | 多久之后才开始修复，以及它的节奏有多参差不齐                                                                                                                                                                                        |
| `overrideBlocks`                                                                                            | true 或 false                        | `true`：修复时覆盖此后在坑洞中建造的内容。`false`：修复时保留在坑洞中原有建造的内容                                                                                                                                                 |
| `enableFakeTossedBlocks`                                                                                    | true 或 false                        | `true`：从爆炸中飞出的碎片。`false`：没有碎片飞出                                                                                                                                                                                   |
| `enableExplosionFlash`                                                                                      | true 或 false                        | `true`：爆炸瞬间的明亮闪光。`false`：没有闪光                                                                                                                                                                                       |
| `explosionFlashDuration`, `explosionFlashLightLevel`, `explosionFlashParticleCount`, `explosionFlashPulses` | 数字                                 | 闪光持续多久、燃烧得多亮、抛出多少粒子，以及脉冲多少次                                                                                                                                                                              |
| `enableExplosionSmoke`                                                                                      | true 或 false                        | `true`：事后升起的烟柱。`false`：没有烟雾                                                                                                                                                                                           |
| `explosionSmokeDuration`, `explosionSmokeParticleCount`                                                     | 数字                                 | 烟持续多久，以及它有多浓                                                                                                                                                                                                            |
| `playerTNTAlwaysDrops`、`playerTNTDropFullBlocks`                                                           | true 或 false                        | `playerTNTAlwaysDrops` `true`：玩家自己的 TNT 总是掉落真实物品并移除方块，无论爆炸模式如何；`false`：按爆炸模式处理。`playerTNTDropFullBlocks` `true`：这些掉落物是完整的方块，与精准采集相同；`false`：方块的普通掉落物            |
| `enableDropSuppression`、`dtSpecialDrops`                                                                   | true 或 false                        | `enableDropSuppression` `true`：在 `HEAL` 和 `VISUAL_TOSS` 模式下，爆炸不会生成多余的物品（种子、木棍、藤蔓）；`false`：可以生成。`dtSpecialDrops` `true`：Dynamic Trees 方块掉落普通原木和木棍；`false`：完整的 Dynamic Trees 物品 |
| `preventMobDrops`                                                                                           | true 或 false                        | `true`：被爆炸杀死的生物不掉落物品。`false`：它们仍会掉落物品                                                                                                                                                                       |
| `blockConversions`                                                                                          | 规则列表                             | 被炸的方块变成什么而不是原样回来，使建筑每炸一次就磨损一级                                                                                                                                                                          |

`blockConversions` 决定被炸的方块变成什么，而不是原样回来。一条规则写成 `<source>=<result>[@chance]`：来源是方块 id、带元数据的方块 id（`minecraft:log:1`），或以 `#` 开头的矿物词典名称；结果是方块 id、带元数据的方块 id，或表示让空间留空的 `nothing`；几率从 0.0 到 1.0，默认为 1.0。第一条匹配的规则胜出，所以具体的规则要写在宽泛的规则之上，而已经是某条规则结果的方块不会再被转换，所以一堵墙每炸一次只退一级，而不会被磨得什么也不剩。

**完全原版的外观：** `EJECT_DROPS`，并且 `healFullTrees`、`enableFakeTossedBlocks`、`enableExplosionFlash`、`enableExplosionSmoke`、`preventMobDrops` 和 `playerTNTAlwaysDrops` 全部关闭。每个键都可以按维度设置。

**原版客户端**看不到任何异常。闪光是唯一会放置方块的功能，所以把 `vanillaClients` 设为 `true` 时它会被强制为 `false`；其余一切都是普通客户端能理解的粒子和物品。

不属于资源包键的：Blast Plaster 的调试日志，以及它的原木与树叶配对（树木的识别必须在整个游戏中只有一个答案）。这两项都保留在 Blast Plaster 自己的配置中。

## Tinkers' Construct 材料

*其他模组*

`<namespace>/tinker_materials/*.json`

文件名可以自己选，只读取该文件夹，多个文件会叠加。文件为 Tinkers' Construct（或其 Antique 版本）添加材料，并在 Tinkers 完成加载之前于启动时读取，因此部件的浇铸，以及 Tinkers 根据材料流体构建的冶炼配方，都会包含它们。`requires` 不满足的文件会被跳过。

```json
{
  "requires": ["tconstruct"],
  "materials": [
    {
      "id": "ruby",
      "color": "#E0115F",
      "head": { "durability": 300, "speed": 6.0, "attack": 3.0, "level": 2 },
      "handle": { "modifier": 1.1, "durability": 50 },
      "extra": { "durability": 80 },
      "bow": { "drawSpeed": 1.0, "range": 1.0, "damage": 0.0 },
      "traits": ["dense"],
      "ore": "ingotRuby",
      "fluid": "ruby"
    }
  ]
}
```

| 键         | 必需 | 值           | 默认值 | 作用                                                                                                                 |
| ---------- | ---- | ------------ | ------ | -------------------------------------------------------------------------------------------------------------------- |
| `requires` | 否   | 文本列表     | 无     | 必须存在的模组 ID、整合包命名空间或 `config:` 选项                                                                   |
| `id`       | 是   | 文本         | 无     | 材料的 ID，小写且不含空格。Tinkers 已有的 ID 会记录日志并跳过                                                        |
| `color`    | 否   | `#RRGGBB`    | 白色   | 工具渲染中材料的颜色                                                                                                 |
| `head`     | 否   | 对象         | 无     | 头部属性：`durability`（默认 100）、`speed`（1.0）、`attack`（1.0）和 `level`，即挖掘等级（0）。不写则该材料没有头部 |
| `handle`   | 否   | 对象         | 无     | 手柄属性：`modifier`，即耐久倍率（1.0），以及 `durability`（0）。不写则该材料没有手柄                                |
| `extra`    | 否   | 对象         | 无     | 额外部件属性：`durability`（0）。不写则该材料没有额外部件                                                            |
| `bow`      | 否   | 对象         | 无     | 弓的属性：`drawSpeed`（1.0）、`range`（1.0）和 `damage`（0.0）。不写则该材料没有弓部件                               |
| `traits`   | 否   | 文本列表     | 无     | 材料默认具有的 Tinkers 特质 ID。未知特质会记录日志并跳过，其余特质仍然生效                                           |
| `ore`      | 否   | 矿物词典名称 | 无     | 材料的锭物品，也是其显示的物品。写完整名称，如 `ingotRuby`                                                           |
| `fluid`    | 否   | 流体名称     | 无     | 使材料可浇铸的已注册流体。未注册的流体会跳过整个材料                                                                 |

材料显示的名称是语言键 `material.<id>`，由资源包自己的语言文件提供。RDPL 不为锭添加熔炼配方，部件的浇铸配方由 Tinkers 根据流体自己构建。流体必须在 RDPL 读取文件之前注册，资源包中的流体满足这一点，但这一点尚未在实际运行中验证。`vanillaClients` 设为 `true` 时，这里的内容都不会注册，与其他向游戏添加内容的设置一致。

## Mekanism 灌注类型

*其他模组*

`<namespace>/infusion_types/*.json`

文件名可以自己选，只读取该文件夹，多个文件会叠加。文件为 Mekanism 添加灌注类型，即金属灌注器接受的灌注种类，并可使某些物品成为其来源。类型在启动时注册，早于方块纹理拼接，因此图标无需其他步骤即可从资源包中取得。模组自带的配方桥通过名称引用新类型，例如 `mekanism:metallurgic_infuser` 通过 `infuse` 引用它。

```json
{
  "requires": ["mekanism"],
  "types": [
    {
      "name": "sapphire",
      "texture": "mypack:blocks/infuse/sapphire",
      "items": [ { "item": "mypack:sapphire_dust", "amount": 10 } ]
    }
  ]
}
```

| 键         | 必需 | 值       | 默认值 | 作用                                                                                                                                                              |
| ---------- | ---- | -------- | ------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires` | 否   | 文本列表 | 无     | 必须存在的模组 ID、整合包命名空间或 `config:` 选项                                                                                                                |
| `name`     | 是   | 文本     | 无     | 类型的名称。Mekanism 已有的名称会记录日志并跳过                                                                                                                   |
| `texture`  | 是   | 资源位置 | 无     | 图标，写作 `textures/` 下的路径。`mypack:blocks/infuse/sapphire` 即 `assets/mypack/textures/blocks/infuse/sapphire.png`，是一张 16 乘 16 的图片。只有客户端需要它 |
| `items`    | 否   | 对象列表 | 无     | 算作该灌注类型的物品。每个对象有 `item`（写法与其他资源包文件夹相同）和 `amount`（1 或更大）。物品或数量有误会记录日志，并跳过该物品                              |

类型在游戏中的名称是语言键 `infuse.<name>`，由资源包的语言文件提供。服务器同样需要此文件，因为已保存的机器或物品会写明其类型，Mekanism 加载时按该名称查找。某个类型出错只会记录日志，不影响其他类型。

## 墓碑模组

*其他模组*

无需任何设置。`player_loot` 物品会在任何墓碑模组读取之前加入普通的死亡掉落物，所以它们会与物品栏一同进入墓碑，适用于 Gravestone、GraveStone Mod、Corail Tombstone 以及任何读取死亡掉落列表的模组。逐条而言，`dropLoose` 会绕过掉落列表，使物品散落在地上留给击杀者，而不是进入墓碑。键以及 `dropLoose` 的注意事项：[玩家战利品](04-crafting-loot-and-trade.md#玩家战利品)。

## 配方查看器文件

*其他模组*

`<namespace>/viewer/*.json`（RDPL 客户端）

文件名由你自己选择，只读取这个文件夹，多个文件会叠加。查看器文件让配方查看器显示什么，而不改变游戏本身：它可以添加说明页面，隐藏物品、流体、配方和整个类别，添加物品堆叠，区分同一物品的不同变体，并指定催化剂。它需要 JEI 才有作用；Had Enough Items 接受 JEI 插件，因此也会读取这些文件。

```json
{
  "info": [ { "items": ["mypack:rune_blade"], "text": "mypack.info.rune_blade" } ],
  "hide_recipes": { "names": ["minecraft:crafting_table"], "types": ["minecraft.fuel"] },
  "add_items": ["minecraft:diamond_sword{tier:2}"],
  "hide_items": ["minecraft:bedrock", "#ingotCopper"],
  "hide_fluids": ["lava"],
  "subtypes": { "minecraft:diamond_sword": ["tier"] },
  "catalysts": [ { "category": "minecraft.smelting", "items": ["mypack:forge"] } ]
}
```

| 键             | 作用                                                                                                                                                                                                                                                                                                          |
| -------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`     | 必须存在的模组、命名空间或 `config:` 选项，与每个包文件一样                                                                                                                                                                                                                                                   |
| `info`         | 每一项列出 `items` 和 `text`。文本是语言键，绘制页面时从资源包的 `assets/<namespace>/lang` 翻译。写成 `#name` 的物品代表该矿物词典名称下的所有物品                                                                                                                                                            |
| `hide_recipes` | 配方选择器的键（`names`、`namespaces`、`regex`、`inputs`、`outputs`、`groups`、`match`）按 id 隐藏合成配方；JEI 只提供合成配方的 id，因此其他配方只能按类别隐藏。本行的 `types` 列出 JEI 类别 id，如 `minecraft.fuel`，并连同其配方隐藏其中的每一个。没有任何已加载插件注册的 id 会记入日志，该类别仍照常显示 |
| `add_items`    | 添加到物品列表中的物品堆叠，写成物品 id，可带可选的 `{nbt}`，如 `minecraft:diamond_sword{tier:2}`。JEI 每个物品只显示一个条目，因此仅因 NBT 与普通物品不同的物品堆叠，只有当 `subtypes` 为其物品列出了这些 NBT 键时才会显示。未知物品会记入日志并跳过                                                         |
| `hide_items`   | 从物品列表中隐藏的物品。名称的写法与禁用文件的 `names` 相同，`#name` 取矿物词典名称。物品仍保留在游戏中                                                                                                                                                                                                       |
| `hide_fluids`  | 从 JEI 中隐藏的流体，按流体名称，如 `lava`。不是已注册流体的名称会记入日志并跳过                                                                                                                                                                                                                              |
| `subtypes`     | 一个对象，从物品 id 到顶层 NBT 键的列表。该物品中所列的值不同的堆叠，会在 JEI 中拥有各自的条目和各自的配方查询                                                                                                                                                                                                |
| `catalysts`    | 每一项指定一个 JEI `category` id 以及作为其催化剂显示的 `items`，使该类别的配方页面显示它们，且对它们的查询能找到该类别                                                                                                                                                                                       |
| `groups`       | JEI 没有物品分组的 API，因此列出分组的文件每次重载时只记一次日志，分组不会显示                                                                                                                                                                                                                                |

每次 `/rdpl reload` 都会重新读取这些文件，因为 JEI 会在资源重新加载时自行重启；F3+T 的效果相同。

---

[目录](../../HOWTO.md#简体中文) · [← 上一页](09-control-2.md) · [下一页 →](11-reference.md)
