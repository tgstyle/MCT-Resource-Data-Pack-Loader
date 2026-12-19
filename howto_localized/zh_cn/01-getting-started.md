[目录](../../HOWTO.md#简体中文) · [← 上一页](00-resource-data-pack-loader.md) · [下一页 →](02-how-packs-work.md)

# 快速入门

## 它是什么

*快速入门*

Resource Data Pack Loader（RDPL）读取唯一的一个文件夹 `rdploader`，并完成三项工作：

- **覆盖。** 文件夹中的文件会替换游戏或模组本来会加载的那个文件。无需开关，无需按世界单独设置，玩家什么都不用启用。
- **新内容。** 用 JSON 定义注册方块、物品、流体、生物群系、维度、药水和村民。无需 Java，无需 jar。
- **控制。** 阻止矿石、生物群系、结构或配方的生成，把基岩压平，设置生成率，让主世界变成虚空，设置世界默认值。

## 文件放在哪里

*快速入门*

一个资源包有两个根目录，与原版资源包相同。`assets/` 存放客户端绘制和播放的内容：模型、方块状态、纹理、语言文件、音效以及世界介绍的文本。`data/` 存放其余一切：本模组读取的每一种定义，以及资源包所替换的原版数据文件。本指南中的每个路径都从命名空间起写，所以对于命名空间为 `mypack` 的资源包，`<namespace>/blocks/*.json` 在磁盘上就是 `data/mypack/blocks/ruby_ore.json`，`<namespace>/models/` 则是 `assets/mypack/models/`。每一节都会在标题下重复写出自己的路径。

`data/` 之下：

| 路径                                         | 存放内容                                                                                                                                         |
| -------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------ |
| `<namespace>/blocks/*.json`                  | 方块定义。[方块](03-blocks-and-items-1.md#方块)                                                                                                  |
| `<namespace>/curioslots/*.json`              | 可佩戴物品的 Curios 槽位类型。[Curios 槽位类型](03-blocks-and-items-1.md#curios-槽位类型)                                                        |
| `<namespace>/items/*.json`                   | 物品定义。[物品](03-blocks-and-items-1.md#物品)                                                                                                  |
| `<namespace>/fluids/*.json`                  | 流体，附带一个方块和一个桶。[流体](03-blocks-and-items-2.md#流体)                                                                                |
| `<namespace>/fluid_rules/*.json`             | 为原版水和岩浆附加反应。[水和岩浆的规则](03-blocks-and-items-2.md#水和岩浆的规则)                                                                |
| `<namespace>/materials/*.json`               | 工具与盔甲材料。[材料、标签页、音效、标签](03-blocks-and-items-2.md#材料标签页音效标签)                                                          |
| `<namespace>/tabs/*.json`                    | 创造模式标签页。[材料、标签页、音效、标签](03-blocks-and-items-2.md#材料标签页音效标签)                                                          |
| `<namespace>/sounds/*.json`                  | 声音事件。[材料、标签页、音效、标签](03-blocks-and-items-2.md#材料标签页音效标签)                                                                |
| `<namespace>/biomes/*.json`                  | 生物群系定义。[生物群系](06-the-world.md#生物群系)                                                                                               |
| `<namespace>/worldgen/*.json`                | 生成什么，以及在哪里生成。[世界生成条目](07-generating-the-world.md#世界生成条目)                                                                |
| `<namespace>/caveregions/*.json`             | 绘制在地下的命名区域。[洞穴区域](06-the-world.md#洞穴区域)                                                                                       |
| `<namespace>/dimensions/*.json`              | 维度定义。[维度](06-the-world.md#维度)                                                                                                           |
| `<namespace>/worldtemplates/*.json`          | 把整个世界的设置写在一个文件里。[世界模板](06-the-world.md#世界模板)                                                                             |
| `<namespace>/worldintro/*.json`              | 玩家进入世界时显示的页面。[世界介绍](08-game-modes.md#世界介绍)                                                                                  |
| `<namespace>/gates/*.json`                   | 传送门与维度的条件。[传送门与闸门](06-the-world.md#传送门与闸门)                                                                                 |
| `<namespace>/gamerules/*.json`               | 新世界的游戏规则。[游戏规则](06-the-world.md#游戏规则)                                                                                           |
| `<namespace>/teams/*.json`                   | 原版记分板上的阵营，以及谁会加入。[队伍](08-game-modes.md#队伍)                                                                                  |
| `<namespace>/scoring/*.json`                 | 目标、积分以及一场比赛如何结束。[计分](08-game-modes.md#计分)                                                                                    |
| `<namespace>/raids/*.json`                   | 玩家把不祥之兆带进村庄时，向村庄袭来的波次。[袭击](08-game-modes.md#袭击)                                                                        |
| `<namespace>/entities/*.json`                | 基于已有实体构建的实体变种。[实体变种](05-creatures-and-hazards.md#实体变种)                                                                     |
| `<namespace>/hardness/*.json`                | 一组方块的挖掘时间与爆破倍率。[硬度分组](03-blocks-and-items-2.md#硬度分组)                                                                      |
| `<namespace>/affixes/*.json`                 | 物品在玩家第一次持有时随机出的属性加成与插槽。[词缀与插槽](04-crafting-loot-and-trade.md#词缀与插槽)                                             |
| `<namespace>/gems/*.json`                    | 铁砧为换取属性加成而嵌入插槽的物品。[词缀与插槽](04-crafting-loot-and-trade.md#词缀与插槽)                                                       |
| `<namespace>/anvils/*.json`                  | 铁砧附加在指定物品上的附魔、由此获得的进度，以及在此之前的锁定。[铁砧操作](04-crafting-loot-and-trade.md#铁砧操作)                               |
| `<namespace>/enchanting/*.json`              | 附魔台提供什么、要求什么、拿走什么：按附魔、按物品以及整体。 [附魔台](04-crafting-loot-and-trade.md#附魔台)                                      |
| `<namespace>/sleeping/*.json`                | 床是否设置重生点，需要多少玩家睡觉才能跳过夜晚，以及玩家入睡、醒来和天亮时显示的文字。 [睡眠](04-crafting-loot-and-trade.md#睡眠)                |
| `<namespace>/cards/*.json`                   | 由触发器显示的屏幕卡片，以及本模组自己发出的消息。[卡片](08-game-modes.md#卡片)                                                                  |
| `<namespace>/dialogs/*.json`                 | 与实体变种配合的分支对话：文本节点，以及前进、运行函数或显示卡片的回复。[对话](08-game-modes.md#对话)                                            |
| `<namespace>/dice/*.json`                    | 资源包的带权重骰子、卡牌牌堆、谁能听到掷骰，以及结果的文字。[骰子与牌堆](08-game-modes.md#骰子与牌堆)                                            |
| `<namespace>/games/*.json`                   | 以生物为棋子的棋盘游戏：棋盘、棋子及其走法，以及结果的奖励。[棋盘游戏](08-game-modes.md#棋盘游戏)                                                |
| `<namespace>/ranks/*.json`                   | 生物生成时可以抽取的随机层级：额外生命值、伤害、效果、掉落物和名称标签。[生物等级](05-creatures-and-hazards.md#生物等级)                         |
| `<namespace>/hearts/*.json`                  | 玩家通过进度、多样饮食或队伍分数获得的额外心数，随玩家一起保存，也可以再失去。[最大生命值奖励](05-creatures-and-hazards.md#最大生命值奖励)       |
| `<namespace>/orders/*.json`                  | 实体变种在箱子处为玩家完成的工作。[工作订单](05-creatures-and-hazards.md#工作订单)                                                               |
| `<namespace>/exposures/*.json`               | 使靠近指定方块、携带指定物品或身处指定维度、生物群系、结构、洞穴区域或高度的玩家受到影响的危险。[暴露设置](05-creatures-and-hazards.md#暴露设置) |
| `<namespace>/overrides/<target>/<name>.json` | 就地修改已有方块、物品和药水类型的属性。[属性覆盖](03-blocks-and-items-2.md#属性覆盖)                                                            |
| `<namespace>/villages/*.json`                | 城市或村庄可以建造的地块。[村庄地块](07-generating-the-world.md#村庄地块)                                                                        |
| `<namespace>/pathintersects/*.json`          | 绘制在村庄道路交汇处的图案。[村庄道路](09-control-1.md#村庄道路)                                                                                 |
| `<namespace>/structuremaps/*.json`           | 在网格上组合成一座大型建筑的模板。[结构地图](07-generating-the-world.md#结构地图)                                                                |
| `<namespace>/citymaps/*.json`                | 一张手绘的街道规划图，城市依据它布局，而不是随机生成。[城市布局地图](07-generating-the-world.md#城市布局地图)                                    |
| `<namespace>/portalframes/*.json`            | 玩家可以搭建并点燃的框架。[传送门框架](06-the-world.md#传送门框架)                                                                               |
| `<namespace>/blastplaster/*.json`            | Blast Plaster 在爆炸之后的行为，按维度区分。[Blast Plaster 集成](10-other-mods.md#blast-plaster-集成)                                            |
| `<namespace>/structures/*.nbt`               | 模板，用于树苗、`imprint` 和模组覆盖。[可以覆盖的内容](02-how-packs-work.md#可以覆盖的内容)                                                      |
| `<namespace>/recipes/*.json`                 | 合成配方，新增或替换。[可以覆盖的内容](02-how-packs-work.md#可以覆盖的内容)                                                                      |
| `<namespace>/recipe_removals/*.json`         | 按名称、命名空间或产物删除的配方。[可以覆盖的内容](02-how-packs-work.md#可以覆盖的内容)                                                          |
| `<namespace>/recipe_swaps/*.json`            | 在合成和烧炼配方中将一种物品替换为另一种。[配方替换](04-crafting-loot-and-trade.md#配方替换)                                                     |
| `<namespace>/zones/*.json`                   | 玩家不得破坏、放置、使用、打开或飞行的固定区域。[区域规则](08-game-modes.md#区域规则)                                                            |
| `<namespace>/schedules/*.json`               | 以服务器身份按计时器运行一次或反复运行的函数。[计划任务](05-creatures-and-hazards.md#计划任务)                                                   |
| `<namespace>/commands/*.json`                | 带类型参数的自定义斜杠命令，运行函数或脚本。[资源包命令](11-reference.md#资源包命令)                                                             |
| `<namespace>/syncdata/*.json`                | 为每位玩家和整个世界保存的命名值，由卡片、对话框、命令和脚本设置与显示。[同步数据](05-creatures-and-hazards.md#同步数据)                         |
| `<namespace>/command_guards/*.json`          | 在条件成立之前阻止玩家执行另一条命令。[命令守卫](11-reference.md#命令守卫)                                                                       |
| `<namespace>/scripts/events/*.json`          | 游戏事件触发时运行的脚本，例如放置方块或玩家登录。[脚本](09-control-1.md#脚本)                                                                   |
| `<namespace>/scripts/registries/*.json`      | 游戏注册东西时运行的脚本，用于向注册表添加对象。[注册表脚本](09-control-1.md#注册表脚本)                                                         |
| `<namespace>/item_locks/*.json`              | 玩家获得进度之前，在其列表中隐藏的物品。[物品锁](04-crafting-loot-and-trade.md#物品锁)                                                           |
| `<namespace>/weights/*.json`                 | 物品重量、负重上限与负重阶段。[物品重量](04-crafting-loot-and-trade.md#物品重量)                                                                 |
| `<namespace>/recipe_locks/*.json`            | 玩家获得进度之前保持锁定的配方。[配方锁](04-crafting-loot-and-trade.md#配方锁)                                                                   |
| `<namespace>/craft_rules/*.json`             | 指定的合成配方产出什么、留下什么，以及谁可以合成。[合成规则](04-crafting-loot-and-trade.md#合成规则)                                             |
| `<namespace>/for_each/*.json`                | 按模板写出资源包文件的生成器，每个匹配项写一份。[生成器](04-crafting-loot-and-trade.md#生成器)                                                   |
| `<namespace>/spawn_locks/*.json`             | 条件满足之前不会生成的生物。[生成锁](05-creatures-and-hazards.md#生成锁)                                                                         |
| `<namespace>/spawn_swaps/*.json`             | 以其他东西生成的生物，以及旁边额外的副本。[生成替换](05-creatures-and-hazards.md#生成替换)                                                       |
| `<namespace>/hurt_rules/*.json`              | 生物伤害另一个生物时会被取消，或运行一个函数。[伤害规则](05-creatures-and-hazards.md#伤害规则)                                                   |
| `<namespace>/disabled/*.json`                | 被移出游戏的方块和物品。[禁用的方块与物品](04-crafting-loot-and-trade.md#禁用的方块与物品)                                                       |
| `<namespace>/furnace/*.json`                 | 新增和移除的熔炉配方。[熔炉配方与燃料](04-crafting-loot-and-trade.md#熔炉配方与燃料)                                                             |
| `<namespace>/tooltips/*.json`                | 额外的工具提示行。[工具提示](04-crafting-loot-and-trade.md#工具提示)                                                                             |
| `<namespace>/fuels/*.json`                   | 燃烧时间。[熔炉配方与燃料](04-crafting-loot-and-trade.md#熔炉配方与燃料)                                                                         |
| `<namespace>/brewing/*.json`                 | 酿造台配方。[药水、药水类型与酿造](04-crafting-loot-and-trade.md#药水药水类型与酿造)                                                             |
| `<namespace>/potions/*.json`                 | 药水效果。[药水、药水类型与酿造](04-crafting-loot-and-trade.md#药水药水类型与酿造)                                                               |
| `<namespace>/potion_types/*.json`            | 由这些效果构成的瓶装药水。[药水、药水类型与酿造](04-crafting-loot-and-trade.md#药水药水类型与酿造)                                               |
| `<namespace>/enchantments/*.json`            | 自定义附魔。[附魔](04-crafting-loot-and-trade.md#附魔)                                                                                           |
| `<namespace>/villagers/*.json`               | 村民职业。[村民与交易](04-crafting-loot-and-trade.md#村民与交易)                                                                                 |
| `<namespace>/trades/*.json`                  | 职业收购与出售的物品。[村民与交易](04-crafting-loot-and-trade.md#村民与交易)                                                                     |
| `<namespace>/loot_tables/*.json`             | 被替换的战利品表。[可以覆盖的内容](02-how-packs-work.md#可以覆盖的内容)                                                                          |
| `<namespace>/loot_injections/*.json`         | 加入已有战利品表的一个池。[可以覆盖的内容](02-how-packs-work.md#可以覆盖的内容)                                                                  |
| `<namespace>/loot_removals/*.json`           | 从已有战利品表中移除的条目，或整张被清空的表。[可以覆盖的内容](02-how-packs-work.md#可以覆盖的内容)                                              |
| `<namespace>/block_drops/*.json`             | 为资源包并不拥有的方块新增或替换的掉落物。[方块掉落物](04-crafting-loot-and-trade.md#方块掉落物)                                                 |
| `<namespace>/harvests/*.json`                | 右键即可收获并补种的作物。[右键收获](04-crafting-loot-and-trade.md#右键收获)                                                                     |
| `<namespace>/veins/*.json`                   | 工具一次挖完的方块组，可设上限和饥饿消耗。[矿脉连锁挖掘](04-crafting-loot-and-trade.md#矿脉连锁挖掘)                                             |
| `<namespace>/carries/*.json`                 | 玩家潜行时可以拿起并放回的方块和生物。[搬运](04-crafting-loot-and-trade.md#搬运)                                                                 |
| `<namespace>/breeding/*.json`                | 能让动物繁殖并引诱动物的食物。[繁殖食物](05-creatures-and-hazards.md#繁殖食物)                                                                   |
| `<namespace>/mob_drops/*.json`               | 从指定生物的掉落中移除或添加的物品。[生物掉落](04-crafting-loot-and-trade.md#生物掉落)                                                           |
| `<namespace>/player_loot/*.json`             | 玩家死亡时抽取的战利品表。[玩家战利品](04-crafting-loot-and-trade.md#玩家战利品)                                                                 |
| `<namespace>/soulbound/*.json`               | 玩家死亡后仍留在身上的物品。[灵魂绑定物品](04-crafting-loot-and-trade.md#灵魂绑定物品)                                                           |
| `<namespace>/diets/*.json`                   | 让重复吃同一种食物饱腹更少、饮食多样则饱腹更多的规则。 [饮食多样性](04-crafting-loot-and-trade.md#饮食多样性)                                    |
| `<namespace>/columns/*.json`                 | 玩家破坏方块时，其上方连续的下落方块会一并被破坏。 [下落方块柱](04-crafting-loot-and-trade.md#下落方块柱)                                        |
| `<namespace>/leaf_decay/*.json`              | 与发生变化的方块相邻的树叶会在较短的计时后消失。[树叶消失](04-crafting-loot-and-trade.md#树叶消失)                                               |
| `<namespace>/tree_growth/*.json`             | 原版与其他模组的树苗，每次只让树长出几格。 [树木生长规则](04-crafting-loot-and-trade.md#树木生长规则)                                            |
| `<namespace>/flower_spreads/*.json`          | 在草或其他方块上使用骨粉时，其周围额外放置的花。[花朵扩散](04-crafting-loot-and-trade.md#花朵扩散)                                               |
| `<namespace>/paired_doors/*.json`            | 铰链镜像对称的相邻门会随之开关。[成对的门](04-crafting-loot-and-trade.md#成对的门)                                                               |
| `<namespace>/piston_conversions/*.json`      | 被活塞推动时会变成另一种方块的方块。[活塞转换](04-crafting-loot-and-trade.md#活塞转换)                                                           |
| `<namespace>/item_in_fluid/*.json`           | 掉落在流体中一段时间后会变成另一种物品的掉落物。[世界中的物品转换](04-crafting-loot-and-trade.md#世界中的物品转换)                               |
| `<namespace>/burn_conversions/*.json`        | 着火时会变成另一种物品的掉落物。[世界中的物品转换](04-crafting-loot-and-trade.md#世界中的物品转换)                                               |
| `<namespace>/dispenser_behaviors/*.json`     | 发射器对物品的处理方式。[发射器行为](04-crafting-loot-and-trade.md#发射器行为)                                                                   |
| `<namespace>/explosion_conversions/*.json`   | 被爆炸变成其他东西的方块和掉落物。[爆炸转换](04-crafting-loot-and-trade.md#爆炸转换)                                                             |
| `<namespace>/wandering_traders/*.json`       | 添加到流浪商人或从中移除的交易。[流浪商人](04-crafting-loot-and-trade.md#流浪商人)                                                               |
| `<namespace>/compostables/*.json`            | 堆肥桶会接受的物品，以及每种物品提高堆肥等级的几率。[堆肥物](03-blocks-and-items-2.md#堆肥物)                                                    |
| `<namespace>/grass_seeds/*.json`             | 破坏草时可能掉落的种子。[草种子](03-blocks-and-items-2.md#草种子)                                                                                |
| `<namespace>/advancements/*.json`            | 进度。[可以覆盖的内容](02-how-packs-work.md#可以覆盖的内容)                                                                                      |
| `<namespace>/functions/*.mcfunction`         | 函数文件。[可以覆盖的内容](02-how-packs-work.md#可以覆盖的内容)                                                                                  |
| `<namespace>/tags/<kind>/*.json`             | 标签，使用游戏自身的格式。[材料、标签页、音效、标签](03-blocks-and-items-2.md#材料标签页音效标签)                                                |
| `<namespace>/registry_remap/*.json`          | 把旧名称映射到新名称。[注册表重命名](02-how-packs-work.md#注册表重命名)                                                                          |

`assets/` 之下：

| 路径                                                                                            | 存放内容                                                                              |
| ----------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------------------- |
| `<namespace>/models/`, `<namespace>/blockstates/`, `<namespace>/textures/`, `<namespace>/lang/` | 常规的资源文件夹。[模型、方块状态与纹理](03-blocks-and-items-1.md#模型方块状态与纹理) |
| `<namespace>/langgates/<name>/`                                                                 | 仅在条件成立时才加载的语言条目。[语言门控](04-crafting-loot-and-trade.md#语言门控)    |
| `<namespace>/sounds.json`                                                                       | 游戏读取的声音索引，与 `data/` 下的 `sounds/` 定义并列                                |
| `<namespace>/texts/*.txt`                                                                       | 纯文本文件，供世界介绍使用。[世界介绍](08-game-modes.md#世界介绍)                     |

**1.21.1** 以单数形式命名原版数据文件夹：`loot_table/`、`recipe/`、`advancement/`、`function/`、`structure/`、`tags/item/`、`tags/block/`。资源包在此处两种写法都可以；上面的复数名称会按其单数对应项读取，所以同一个资源包可用于两个版本。

## 如何阅读表格

*快速入门*

每个文件都是标准 JSON。一个典型的世界生成条目：

```json
{
  "blocks": [
    { "block": "minecraft:magenta_wool", "weight": 80 },
    { "block": "mypack:ruby_ore", "weight": 20 }
  ],
  "size": { "min": 4, "max": 12 },
  "attempts": 12,
  "maxTemperature": 0.5,
  "sparse": true,
  "replace": ["minecraft:stone", "minecraft:andesite"],
  "dimensions": ["minecraft:overworld", "minecraft:the_nether"]
}
```

本文档中的键表会说明一个键是否必需、它存放什么，以及省略时的默认值。无法识别的值会被记入日志并替换为默认值，不会导致游戏崩溃。全文使用的值类型：

| 表中写作                             | 你应写成                                                                                                                                                         |
| ------------------------------------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| 整数                                 | `8`                                                                                                                                                              |
| 整数，单位为刻                       | `100`（20 刻 = 1 秒）                                                                                                                                            |
| 整数或范围                           | `8`，或 `{ "min": 4, "max": 12 }`，在两者之间随机取值                                                                                                            |
| 0 到 15、1 到 100 等                 | 位于该范围内的整数                                                                                                                                               |
| 浮点数                               | `0.5`                                                                                                                                                            |
| 布尔值                               | `true` 或 `false`                                                                                                                                                |
| 字符串                               | `"words in quotes"`                                                                                                                                              |
| 方块名称、物品名称                   | `"minecraft:stone"`。方块状态就是名称加上并列的 `properties`：`{ "block": "minecraft:oak_log", "properties": { "axis": "x" } }`                                  |
| `namespace:name`                     | `"mypack:ruby_ore"`                                                                                                                                              |
| 生物群系名称、音效名称、标签页名称   | 同样的带引号的 `namespace:name` 形式                                                                                                                             |
| 维度 id                              | `"minecraft:overworld"`、`"minecraft:the_nether"`、`"minecraft:the_end"`，或资源包自己的 `"mypack:verdant"`。1.12.2 的数字 `0`、`-1` 和 `1` 仍会被当作这三个维度 |
| 十六进制颜色                         | 六位十六进制数字，`"A0C8FF"`，`#` 可有可无                                                                                                                       |
| 纹理路径                             | `"mypack:block/ruby_ore"`                                                                                                                                        |
| 整数列表                             | `[4, 12]`                                                                                                                                                        |
| 方块名称列表                         | `["minecraft:stone", "minecraft:andesite"]`                                                                                                                      |
| 生物群系名称列表                     | `["minecraft:windswept_hills", "mypack:ruby_hills"]`                                                                                                             |
| 生物群系类型列表                     | `["mountain", "forest"]`，即[值列表](11-reference.md#值列表)中列出的类型词，每个词代表一个生物群系标签                                                           |
| 模组 id 或资源包命名空间列表         | `["quark", "mypack"]`                                                                                                                                            |
| 对象列表                             | `[{ "potion": "minecraft:strength", "amplifier": 1 }]`，键以该对象自己的表为准                                                                                   |
| 对象                                 | `{ "type": "cluster" }`，键以其自己的表为准                                                                                                                      |
| 角色到生物群系、变种名称到变种的对象 | 键是前者，值是后者：`{ "ocean": "mypack:ruby_ocean" }`                                                                                                           |

大多数定义还接受 `requires`，这是一个由模组 id 或资源包命名空间组成的列表，这些都必须存在，否则该文件会被跳过。

## 唯一的规则

*快速入门*

打开 jar，找到你想修改的文件，从 `assets` 或 `data` 起复制它的路径：

```
assets/minecraft/textures/block/iron_ore.png                 (in the Minecraft jar)
rdploader/assets/minecraft/textures/block/iron_ore.png       (your override)

data/minecraft/loot_tables/blocks/iron_ore.json              (in the Minecraft jar)
rdploader/data/minecraft/loot_tables/blocks/iron_ore.json    (your override)
```

`assets` 或 `data` 之后的路径始终与 jar 内的路径完全一致。没有任何重命名或移动。

## 组织资源包

*快速入门*

散装文件可放在 `rdploader/assets/<namespace>/` 和 `rdploader/data/<namespace>/` 下。也可以打成 zip 来分组。`rdploader` 中的文件夹永远不会被当作资源包：它会被跳过，并在日志中给出警告，所以请先把资源包压缩成 zip 再放进去。压缩时，请选中其中的内容再压缩，而不是压缩包含它们的文件夹：如果 zip 的顶层是一个包着 `assets` 或 `data` 的文件夹，它会被跳过，日志中会说明。

```
rdploader/assets/minecraft/textures/block/iron_ore.png
rdploader/MyTextures.zip
```

**放错文件夹的资源包。** 启动时，在读取 `rdploader` 之前，RDPL 会检查游戏的 `resourcepacks` 文件夹以及每个世界的 `datapacks` 文件夹（在专用服务器上，是 `level-name` 所指的世界），并把找到的每个 RDPL 资源包 zip 移入 `rdploader`。如果 zip 中包含 RDPL 定义文件，例如 `data/<namespace>/blocks/`，或者对 1.12.2 的资源包而言，`assets/<namespace>/blocks/`，它就是 RDPL 资源包。普通的资源包或数据包保持原位。如果 `rdploader` 中已有同名 zip，则该 zip 留在原处；文件夹形式的 RDPL 资源包也一样；两种情况都会给出警告。每一次移动都会写入 `logs/rdpl.log`。游戏会自行把被移走的资源包从资源包列表或世界的数据包中去掉，此后 RDPL 从 `rdploader` 加载它。

**优先级。** 当两个资源包含有同一个文件时，在名称前加上 `RDPL` 和一个数字；数字越大，加载得越晚，也就越优先：

```
rdploader/RDPL0 BaseTextures.zip
rdploader/RDPL1 SeasonalTextures.zip
rdploader/RDPL9 ModFixes.zip
```

不区分大小写；数字后面的空格、连字符或下划线可有可无；该前缀不会出现在显示名称中。没有前缀的资源包最先加载，并会输给任何带数字的资源包。优先级也决定世界生成条目的顺序，当一个资源包铺设的方块会被另一个资源包替换时，这一点很重要。

**同一资源包内。** 命名空间按字母顺序加载；每个命名空间内，先加载版本文件夹中的文件，再加载资源包其余部分的文件，最后加载 RDPL 从面向其他游戏版本的资源包转换而来的文件，各自按路径排序。两个文件不会共用同一路径，因此大多数内容在同一资源包内不会冲突。会冲突的是在文件内部命名的内容：队伍、计分目标和骰子保留第一个定义并记录一条错误，而游戏规则、右键收获规则、Blast Plaster 设置和注册表重命名保留最后一个。游戏仅以其路径命名，因此同一路径出现在两个命名空间中时，保留第一个。

**禁用资源包** 的方法是在其名称末尾加上 `.disabled`。

**一个 zip 适用于所有版本。** 一个 zip 可以为它所支持的每个 Minecraft 版本携带一个 `versions/<version>/` 文件夹：`versions/1.12.2/`、`versions/1.20.1/`、`versions/1.21.1/`，在 26.x 上则是其运行的确切版本，`versions/26.1.2/`、`versions/26.2/`、`versions/26.3/` 或 `versions/26.4.1/`。每个文件夹的布局都与该版本资源包的根目录相同，包括 `pack.mcmeta`。运行中版本的文件夹下的文件，会取代它所对应的根目录文件，并按本版本读取的路径读入：在 1.20.1 上，1.12.2 根目录中的 `assets/mypack/blocks/ruby_ore.json` 会被 `versions/1.20.1/data/mypack/blocks/ruby_ore.json` 取代，`assets/mypack/textures/blocks/ruby_ore.png` 会被 `versions/1.20.1/assets/mypack/textures/block/ruby_ore.png` 取代。在 1.21.1 和 26.x 上，原版数据文件夹改用单数名称，因此根目录的 `recipes/` 文件会被 `recipe/` 下的文件取代。根目录由所有版本共用，其他版本的文件夹永远不会被读取。运行中版本的文件夹一旦存在，无论是转换写入的还是资源包作者放入的，根目录就不再被转换：本版本原样读取的根目录文件（如声音）仍会加载，而为其他版本编写、需要移动或重写的根目录文件则全部跳过，因此取代它们的内容应放进版本文件夹。把所有版本读取方式相同的内容放在根目录，只把有差异的内容放进版本文件夹，一个 zip 就能在这四个版本上加载。

**资源包在版本之间转换。** 加载为另一条版本线编写的资源包时，会在第一次加载时以同样的方式转换它，并把改动的内容写入它自己的 `versions/<version>/` 文件夹，如上所述；这是加载时自动发生的，包括 `/rdpl reload` 或 `/rdplserver reload` 触发的那次加载，没有专门的命令。每一对版本都能双向转换，所以 1.12.2、1.20.1、1.21.1 或 26.x 的资源包可以在其他任何版本上加载。26.3 的资源包同样可以在每条版本线上加载，在较旧的版本上按 26.2 的格式读取，较旧的资源包也可以在 26.3 上加载。26.4.1 的资源包同样可以在每条版本线上加载，在较旧的版本上按 26.3 的格式读取，较旧的资源包也可以在 26.4.1 上加载。一方有而另一方无法容纳的内容会被丢弃，日志会逐一列出：从 26.3 向下转换时，被丢弃的包括调试用密度函数、资源包自己的含水层排除和地表高度，以及 26.2 没有的命令；向上转换到 26.3 时，包括生成目标的 `depth` 和 `offset`，以及噪声路由器的矿脉键；从 26.4.1 向下转换时，被丢弃的包括实体谓词中的 `saddle` 测试、树干宽度和发射行为组件；向上转换到 26.4.1 时，包括流体的温度和密度大小。[未延续的键](11-reference.md#未延续的键)列出了全部内容。

zip 根目录下的 `pack.mcmeta` 受欢迎但并非必需：本模组会把每个资源包以它自己的一个条目呈现给游戏，并采用游戏所期望的资源包格式，所以资源包永远不会因为格式编号而过时。在它旁边放一个 `pack.png`，就能给该文件夹的条目设置图标。没有的话，该条目显示 RDPL 图标。

### 带括号的文件夹

```
assets/mypack/blocks/(ores)/ruby_ore.json    registers mypack:ruby_ore
assets/mypack/textures/(ores)/ruby.png       is found as textures/ruby.png
```

括号括起来的文件夹只决定文件的排序，不改变它们的 id。它会从 id 或查找路径中去掉，适用于 `assets/` 或 `data/` 之下、命名空间之上的任意路径。

| 情况                            | 结果                                                                                                                                                                 |
| ------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `(ores)`                        | 从路径中去掉                                                                                                                                                         |
| `(ores`, `a(b)`, `()`, `(a)(b)` | 作为普通文件夹保留在路径中，日志里会有一条警告；不允许括号的 id 会丢弃该文件                                                                                         |
| 名为 `(ruby).json` 的文件       | 只有文件夹会被处理，所以文件名保持不变                                                                                                                               |
| 两个文件落到同一路径            | 日志记录一个错误，保留第一个。文件按写出的路径排序，`(` 排在数字、字母、`_`、`-` 和 `.` 之前，因此 `blocks/(ores)/x.json` 优先于 `blocks/x.json`，`(a)` 优先于 `(b)` |
| 没有 `pack_format` 的包         | 格式从文件夹名读取，所以显示格式的文件夹不要加括号                                                                                                                   |

## 资源包：谁优先

*快速入门*

默认情况下，RDPL 的文件位于玩家所选资源包之上，所以资源包无法覆盖它们。在 `RDPL` 前缀之后加上 `O` 或 `N`，可以按资源包单独决定：

```
rdploader/RDPLO Branding        always wins; resource packs cannot touch it
rdploader/RDPLN BaseTextures    a resource pack can override it
rdploader/RDPL1O Seasonal       priority and override combined
```

没有字母的资源包遵循 `overrideResourcePacks` 配置选项。`/rdpl list` 会标出那些进行覆盖的资源包。该字母必须是前缀的结尾（其后跟空格、连字符、下划线，或什么都没有），所以 `RDPLOverhaul` 是一个名为 `Overhaul` 的资源包，而不是带 `O` 标记的。

同样的层级也适用于数据包。标有 `N` 的资源包位于世界自己 `datapacks` 文件夹中携带的数据包之下，标有 `O` 的则位于其上。

### 资源包列表

`assets/<namespace>/packlist/` 下的文件决定游戏的资源包列表如何处理每个客户端资源包，包括 RDPL 自带的资源包。没有这个文件时，列表的行为与以前一样。

```json
{
  "defaultPacks": ["Faithful.zip"],
  "reloadFailures": 2,
  "packs": {
    "Faithful.zip": { "title": "Faithful", "description": "Shipped with this pack", "compatible": true, "position": "bottom" },
    "Branding.zip": { "hidden": true },
    "Core.zip": { "required": true, "fixedPosition": true, "position": "top" },
    "RDPL": { "title": "My Pack Content" }
  }
}
```

资源包用其 ID 标识：即 `resourcepacks` 中的文件名（可带或不带 `file/`），RDPL 自带的资源包为 `RDPL` 和 `RDPL (overriding)`，游戏自带的为 `vanilla`。资源包按资源包顺序合并，因此靠后的资源包会按每个键和每个 ID 覆盖前面的设置；靠后的 `defaultPacks` 会整体替换前面的。更改会在下次启动游戏时生效。

| 文件键           | 类型 | 默认值 | 作用                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| ---------------- | ---- | ------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `defaultPacks`   | 列表 | 空     | 游戏首次启动且没有选中任何资源包时启用的资源包。RDPL 会在 `rdploader/config/packlist.seen` 中记录它已经检查过。                                                                                                                                                                                                                                                                                                                                                    |
| `reloadFailures` | 数字 | 0      | 一次会话中资源重载失败达到此次数后，选择会变为 `defaultPacks`，而不是空。0 表示保持游戏的行为。在 26.1.2 上，核心着色器编译失败的资源包会在启动时使客户端崩溃，早于任何回退机制运行；这是原版的一个 bug，26.2 已修复。在界面中选择这样的资源包，即可在所有版本上恢复正常。如果重载失败后保留的资源包也失败，那么让这些资源包保持开启的规则会在本次会话中停止，游戏会在标题界面结束，且不会留下损坏的资源包；只要该资源包仍为必需，重载失败会在每次重启时重复出现。 |
| `packs`          | 对象 | 空     | 按资源包 ID 设置的选项，见下文。                                                                                                                                                                                                                                                                                                                                                                                                                                   |

| 资源包键        | 类型              | 默认值  | 作用                                                                                                                                        |
| --------------- | ----------------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------- |
| `title`         | 文本或语言键      | -       | 替换列表中显示的名称。                                                                                                                      |
| `description`   | 文本或语言键      | -       | 替换列表中显示的描述。                                                                                                                      |
| `compatible`    | true 或 false     | `false` | `true`：不显示不兼容警告，游戏也不会因格式原因把该资源包从选择中移除。`false`：显示不兼容警告，游戏可能会因格式原因把该资源包从选择中移除。 |
| `hidden`        | true 或 false     | `false` | `true`：资源包保持启用且不在列表中显示。这同时使其成为必需项。`false`：资源包显示在列表中，可以开启或关闭。                                 |
| `required`      | true 或 false     | `false` | `true`：资源包始终启用，无法关闭。`false`：资源包可以开启或关闭。                                                                           |
| `position`      | `top` 或 `bottom` | -       | 启用时资源包所处的位置。与 `fixedPosition` 同用时，表示它所固定的位置。                                                                     |
| `fixedPosition` | true 或 false     | `false` | `true`：资源包不能移动或越过。由于游戏不保存固定的资源包，这同时使其成为必需项。`false`：资源包可以像其他资源包一样移动和越过。             |

RDPL 自带的资源包和游戏自带的资源包始终保持启用；`required: false` 无法关闭其中任何一个。在 1.12.2 上，`vanilla` 只接受 `title`、`description` 和 `hidden`，因为游戏自带的资源包在那里不是列表中可选的项目。RDPL 自带资源包的位置只由 `N` 和 `O` 层级决定，因此 `RDPL` 或 `RDPL (overriding)` 上的 `position` 不起作用，并会作为错误记入日志。

---

[目录](../../HOWTO.md#简体中文) · [← 上一页](00-resource-data-pack-loader.md) · [下一页 →](02-how-packs-work.md)
