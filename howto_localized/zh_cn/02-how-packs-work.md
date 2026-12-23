[目录](../../HOWTO.md#简体中文) · [← 上一页](01-getting-started.md) · [下一页 →](03-blocks-and-items-1.md)

# 资源包如何工作

## 定义如何工作

*资源包如何工作*

资源包的文件夹有两种用途：一些用来描述新事物，其余的用来替换游戏或模组已有的文件，后者见[可以覆盖的内容](#可以覆盖的内容)。对于第一种，路径就是标识：位于 `assets/mypack/blocks/ruby_ore.json` 的文件会注册一个名为 `mypack:ruby_ore` 的方块。

注册发生在 Forge 提供的最低优先级，所以如果真正的模组注册了同名内容，模组获胜，你的文件会被忽略。这里没有任何东西可以取代模组。

当两个资源包定义了相同的 id 时，加载顺序中最后的资源包生效，日志会说明它替换了哪一个。队伍和计分目标的名称是例外：保留第一个，日志会将后来的那个记录为错误。

**界线在哪里。** 凡是需要自己的方块实体、GUI、物品栏或逐刻逻辑的东西，都需要真正的模组。除此之外的一切都可以做。

### 你的命名空间就是你的模组

*定义如何工作*

你选择的命名空间，在一切实际用途上都相当于一个模组 id。它不会作为模组被加载，也永远不会出现在模组列表中，但所有读取模组 id 的地方都会读取你的命名空间：

- 注册名形如 `mypack:ruby_ore`，与模组的完全一样，并且会写入每一个包含它们的存档。
- [世界模板](06-the-world-1.md#世界模板)的 `settings` 中的矿石、生物群系、生成器和配方白名单都会匹配它，因此 `"oreWhitelist": ["mypack"]` 会保留你的矿石，并屏蔽其他所有人的矿石。
- `/rdpl which`、`/rdplserver oregen` 和各类报告都按它分组。
- JEI、矿物词典和其他模组的查询以同样的方式看待它。

所以在一开始选定一个名称，之后永远不要更改。重命名命名空间会使世界中已经放置的一切变成孤儿，就像模组更改自己的 id 一样，这正是 `registry_remap` 用来修复的问题。

这是双向的：`requires` 既接受已安装的模组 id，也同样接受资源包命名空间，因此一个资源包可以依赖另一个，并在后者未安装时被跳过。

**缺少模组会让游戏停止，就像模组自己的依赖一样。** 你的资源包中任何位置的 `requires` 所列出的每个模组 id，都会在任何内容加载之前，作为本模组的依赖交给 Forge。如果有一个没有安装，你会在客户端或专用服务器上看到标准的“缺少模组”界面，列出所需的模组，期间不会生成或注册任何东西。

缺少的*资源包*则不同。资源包命名空间不是模组，因此永远不会触发那项检查，该定义会被跳过，`logs/rdpl.log` 会写入一行说明缺少了什么，游戏继续运行。如果你期望的某个方块没有出现在创造模式标签页中，首先应该查看的就是那行日志。

`requires` 只接受裸 id。没有版本范围语法，所以它只能说明某个模组必须存在，而不能说明是哪个版本。

本模组自己的两个 id，`resourcedatapackloader` 和 `resourcedatapackloader_mixin`，是保留的。在它们之下定义内容会被忽略并记入日志，因为那会宣称拥有本模组所注册的东西。覆盖本模组自己的资源仍然没有问题，只是不能在那里注册内容。

下面的每个表都遵循[如何阅读表格](01-getting-started.md#如何阅读表格)中的约定。

大多数定义还接受 `requires`，这是一个由模组 id 或资源包命名空间组成的列表，列出的内容必须存在，否则该文件会被跳过。

### 资源包选项

*定义如何工作*

资源包可以在 `assets` 旁边带一个 `config` 文件夹，其中存放由真/假选项及其默认值构成的 JSON 文件：

    PackA.zip/config/options.json
    { "enableTestingContent": true, "enableLoserBlocks": false }

顶层带有 `"hide": true` 的文件，会让该资源包的选项完全不出现在选项界面和生成的文件中，而这些选项仍会按默认值控制内容。有两种情况需要这样做：尚未准备好发布的内容，以及模板资源包，其选项只是把各定义串联起来的机制，而不是任何人应该去做的选择。去掉该键即可发布它们。这也可以逐个选项使用：选项对象内部的 `"hide": true` 只隐藏那一个选项，这样已完成的资源包可以带有一个控制未完成内容的开关，或模板闸门，而两者都不会显示出来：

    { "enablePackB": { "default": false, "hide": true } }

由于隐藏的选项无法被切换，默认值为 `true` 的隐藏选项实际上会被强制为 `true`，适用于必须通过选项机制接入、但并不是一项选择的内容。

选项也可以是带有描述的对象，描述会显示在选项界面中该名称的下方：

    { "enableTestingContent": { "default": true, "description": "Registers the test blocks and items" } }

选项文件接受的每个键：

```json
{
  "hide": false,
  "enableTestingContent": true,
  "enableLoserBlocks": {
    "default": false,
    "hide": true,
    "description": "Registers the loser blocks"
  },
  "stages": {
    "provider": "tags"
  }
}
```

| 键                | 必需 | 值             | 默认值                       | 作用                                                                                                                                  |
| ----------------- | ---- | -------------- | ---------------------------- | ------------------------------------------------------------------------------------------------------------------------------------- |
| 选项名称          | 是   | 布尔值，或对象 |                              | `true`：该选项一开始为 `true`，内容从一开始就生效。`false`：一开始为 `false`，内容保持不生效，直到用户切换。对象则带有下面三个键      |
| 顶层的 `hide`     | 否   | 布尔值         | `false`                      | `true`：让该资源包的选项完全不出现在选项界面和生成的文件中，而它们仍按默认值控制内容。`false`：选项显示在选项界面中，并写入生成的文件 |
| `default`         | 是   | 布尔值         |                              | 用户更改之前该选项的值。没有布尔值 `default` 的对象会被忽略，并给出警告                                                               |
| 选项内部的 `hide` | 否   | 布尔值         | `false`                      | `true`：隐藏这一个选项，因此它无法被切换，保持其默认值。`false`：在选项界面中显示该选项，可以切换                                     |
| `description`     | 否   | 字符串         | 无                           | 显示在选项界面中该选项名称的下方                                                                                                      |
| 顶层的 `stages`   | 否   | 对象           | `{"provider": "gamestages"}` | 不是选项：它决定阶段存放在哪里。`provider` 为 `gamestages` 或 `tags`，见下方段落                                                      |

顶层的 `stages` 对象不作为选项读取。它决定 `hasStage`、`addStage`、`removeStage` 以及阶段条件所用的阶段存放在哪里。默认的 `gamestages` 在安装了 GameStages 时，会把它们存为 GameStages 阶段，因此 GameStages 自带的命令和其他模组的阶段检查也能看到它们。设为 `tags`，或游戏中没有 GameStages 时，则把它们存为玩家身上的标签。第一个设置了 `provider` 的资源包说了算：之后指定不同值的资源包会被记入日志并忽略，未知的值同样如此。根资源包不读取这一项。

启动时，资源包的选项文件会合并成一个以资源包命名、归用户所有的真实配置文件，即 `rdploader/config/PackA.json`，它按资源包的默认值创建，并在资源包更新时合并，因此新增选项会加入，而不会触及用户已经设置的内容。更改在下次启动游戏时生效，只有语言闸门读取的选项例外，点击“完成”后立即生效。选项只属于有名称的资源包，也就是 zip，因为生成的文件以资源包命名；`rdploader/assets` 下的散装文件没有资源包名称，也不带选项，所以如果散装内容需要开关，请把它打包进一个有名称的资源包 zip。

若其中某个文件不是有效的 JSON，它会以资源包的默认值重写，你原来的文件会以 `<pack>.json.bak` 的名称保留在旁边，日志中也会说明。模组自己的配置文件在删除模组已不再使用的键之前同样会备份：第一份副本以 `.bak` 结尾，之后的副本名称中带有日期和时间，因此不会覆盖第一份。

任何定义的 `requires` 列表都可以用 `config:` 条目指定一个选项：`"requires": ["config:enableTestingContent"]` 仅在该选项为 true 时才注册该内容，效果与缺少模组而跳过它完全相同。不带资源包名的写法会检查每个资源包的文件，并且所有定义了它的资源包必须一致；`"config:PackA:enableTestingContent"` 则指定某一个资源包。没有任何资源包定义的选项视为 false，并且只警告一次。

`file:` 条目以游戏文件夹下某个文件或文件夹是否存在作为条件，用于把内容与 RDPL 自身资源包之外的东西挂钩，比如另一个模组的资源包：`"requires": ["file:config/StarMaker/resources/0_jackspace2_celestialpack.zip"]` 仅在恰好安装了该文件时才注册内容。路径相对于游戏文件夹，始终使用正斜杠，且不能包含 `..`。

`class:` 条目以某个完整类名的 Java 类是否存在作为条件：`"requires": ["ic2", "class:ic2.core.recipe.MachineRecipeHelper"]` 仅在能找到该类时才注册内容。它用一个只有其中一个模组才有的类，来区分两个共用同一模组 ID 的模组，比如 IC2 与 IC2 Classic。查找类时不会运行它，结果在本次会话中保存。

### 继承定义

*定义如何工作*

方块或物品定义可以用 `"inherits"` 从同类的另一个定义出发，指定任意变种的注册名，然后覆盖不同的部分：

    { "inherits": "mypack:ruby_ore",
      "variants": { "sapphire_ore": { "meta": 0, "hardness": 4.0 } } }

子定义会复制父级文件和所指定变种的每一项数值，文件顺序无关紧要，链条按先父后子的顺序解析，出现循环或缺少父级时会记入日志，并保持子定义原样。子定义写出的字段会替换继承来的值；嵌套的变种属性逐项覆盖，但像 `requires` 这样的列表是整体替换，所以要写出完整想要的列表。方块只能继承方块，物品只能继承物品。

维度和生物群系文件以同样方式继承，只是按文件而不是按变体。`"inherits"` 写同类的另一个文件，可以是 `namespace:path`，也可以只写同一命名空间内的路径，子文件从它的副本开始：

    { "inherits": "mypack:ruby_overworld",
      "id": 13,
      "sky": { "fogColor": "112233" } }

子文件写出的键会替换继承的值，但 `terrain`、`biomes`、`sky`、`placement` 这类顶层对象会再往下合并一层：子文件的键优先，父文件的其他键保留。这些键内部的所有内容以及每个列表都整体替换。`id` 和 `suffix` 从不继承，所以维度子文件仍需自己的 `id`。`requires` 与其他列表一样被继承，要清空请写 `"requires": []`。继承链从父级开始解析，文件顺序无关紧要，出现循环或父级缺失时会记录到 `rdpl.log`，子文件保持原样。两个包有同名文件时，由胜出的那个包提供父级。基于原版生物群系的生物群系请用 `baseBiome`；`inherits` 只能写 RDPL 的生物群系文件。

### 方块与物品模板

*定义如何工作*

父级可以是一个永远不会进入游戏的纯模板，因为继承读取的是定义文件本身，而不是已注册的内容。把模板放在一个强制为 `false` 的隐藏选项之后，它就不会注册任何东西，而它的数值仍可被继承：

`config/options.json`

```json
{
  "templates": { "default": false, "hide": true, "description": "Never on, parents only" }
}
```

`assets/jacksmod/blocks/ore_template.json`

```json
{
  "type": "ore",
  "material": "rock",
  "soundType": "stone",
  "harvestTool": "pickaxe",
  "harvestToolLevel": 2,
  "creativeTab": "jacksmod:tab",
  "expDrop": { "min": 2, "max": 5 },
  "requires": ["config:templates"],
  "variants": {
    "ore_template": { "meta": 0, "hardness": 3.0, "resistance": 5.0 }
  }
}
```

`assets/jacksmod/blocks/jacks_ore.json`

```json
{
  "inherits": "jacksmod:ore_template",
  "requires": [],
  "variants": {
    "jacks_ore": { "meta": 0, "hardness": 4.0 }
  }
}
```

模板永远不会注册，而 `jacks_ore` 会带着模板的材料、音效、工具、标签页、经验掉落和抗性注册，只覆盖硬度。子定义必须写出自己的 `requires`，这里清空为空列表，否则它会继承父级的 `requires`，并随父级一同消失。 维度或生物群系的父级同样可以作为模板，由同一个强制为 `false` 的选项控制；模板维度仍需要 `id`，请给它一个没有维度使用的值。

## 可以覆盖的内容

*资源包如何工作*

- **模组 assets 文件夹中的任何内容**，包括纹理、模型、方块状态、语言文件、音效、字体、闪烁标语、指南书、手册
- **进度与战利品表**，在服务端处理，因此在专用服务器上同样有效
- **配方**，替换模组的配方或添加你自己的
- **结构模板**，即模组用于生成建筑的 `.nbt` 文件，位于 `<namespace>/structures/` 下
- **函数**，即位于 `<namespace>/functions/` 下的 `.mcfunction` 文件
- **注册表重命名**，在模组重命名方块或物品时让旧世界继续可用
- **配方移除**，按名称、命名空间或产物删除合成配方
- **配方替换**，在所有使用该物品的合成和烧炼配方中，把一种物品替换为另一种，参见[配方替换](04-crafting-loot-and-trade.md#配方替换)
- **禁用的方块与物品**，把任何方块或物品移出游戏，见[禁用的方块与物品](04-crafting-loot-and-trade.md#禁用的方块与物品)
- **战利品注入**，向战利品表添加一个战利品池，而不是替换整张表；文件可以带有 `requires`，即必须存在的模组 ID、包命名空间或 `config:` 选项列表，否则跳过该文件
- **战利品移除**，从战利品表中取出某个条目或某种物品，或清空该表，而不替换整张表
- **玩家战利品**，在玩家死亡时抽取一张战利品表，叠加在其携带的物品之上，或取而代之
- **灵魂绑定物品**，让带有标记的物品在死亡和重生后依然保留
- **方块掉落物**，增加或替换任何方块在被玩家破坏时的掉落物
- **繁殖食物**，添加动物用于繁殖的食物，以及部分动物会跟随的食物，参见[繁殖食物](04-crafting-loot-and-trade.md#繁殖食物)
- **现有方块、物品和药水的属性**，包括硬度、光照、堆叠上限、任意物品的食物属性、药水的效果，见[属性覆盖](03-blocks-and-items-2.md#属性覆盖)
- **现有生物**，游戏或模组已有的生物的属性、任务、音效、标记和生成，见[修改现有生物](05-creatures-and-hazards-1.md#修改现有生物)
- **矿物词典名称、熔炉配方、燃料燃烧时间、创造模式标签页和音效事件**

这些文件夹各自在配置中都有一个开关，整合包可以把其中任何一个设为 `false`，而无需改动资源包：

| 选项               | 类别       | 默认值  | 作用                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| ------------------ | ---------- | ------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `load`             | `content`  | `true`  | `true`：注册 `blocks/*.json` 和 `items/*.json` 中的方块和物品。`false`：不注册，包含它们的世界会出现缺失的方块，需要重启                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `oreDictionary`    | `content`  | `true`  | `true`：应用 `oredict/*.json`。`false`：不应用这些文件                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `removals`         | `recipes`  | `true`  | `true`：应用 `recipe_removals/*.json`。`false`：不应用这些文件                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `swaps`            | `recipes`  | `true`  | `true`：应用 `recipe_swaps/*.json` 和 `craft_rules/*.json`。`false`：不应用这些文件                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `disableOverrides` | `recipes`  | `false` | `true`：本模组不替换或添加配方，仅在另一个核心模组与配方加载冲突时才需要。`false`：本模组替换或添加配方                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `lootInjections`   | `data`     | `true`  | `true`：应用 `loot_injections/*.json`。`false`：不应用这些文件                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `lootRemovals`     | `data`     | `true`  | `true`：应用 `loot_removals/*.json`。`false`：不应用这些文件                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `mobDrops`         | `data`     | `true`  | `true`：应用 `mob_drops/*.json`。`false`：不应用这些文件                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `breeding`         | `data`     | `true`  | `true`：应用 `breeding/*.json`。`false`：不应用这些文件                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `enchanting`       | `data`     | `true`  | `true`：应用 `enchanting/*.json`。`false`：不应用这些文件                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `affixes`          | `data`     | `true`  | `true`：应用 `affixes/*.json` 和 `gems/*.json`。`false`：不应用这些文件                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `blockDrops`       | `data`     | `true`  | `true`：应用 `block_drops/*.json`。`false`：不应用这些文件                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `registryRemaps`   | `data`     | `true`  | `true`：应用 registry_remap 文件，使在重命名之前保存的世界保留其方块和物品，而不会丢失。`false`：不应用这些文件                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `foldersOff`       | `content`  | 留空    | 要跳过的文件夹名称，每行一个，这些文件夹中的文件不会被读取：`blastplaster`、`burn_conversions`、`carries`、`caveregions`、`citymaps`、`columns`、`command_guards`、`commands`、`dice`、`diets`、`dispenser_behaviors`、`dungeons`、`dungeonthemes`、`explosion_conversions`、`exposures`、`flower_spreads`、`for_each`、`gamerules`、`games`、`grass_seeds`、`harvests`、`hearts`、`hurt_rules`、`infusion_types`、`item_in_fluid`、`leaf_decay`、`machine_recipes`、`orders`、`packlist`、`paired_doors`、`pathintersects`、`piston_conversions`、`portalframes`、`raids`、`ranks`、`recipe_bridges`、`recipe_locks`、`schedules`、`scoring`、`scripts`、`sleeping`、`spawn_locks`、`spawn_swaps`、`starting_items`、`structuremaps`、`tabs`、`teams`、`tinker_materials`、`tree_growth`、`veins` 和 `zones`。这些都是没有自己开关的文件夹。不在此列表中的名称会记录在日志中，且不起任何作用。留空则读取所有文件夹；列出的每个文件夹中若整合包有内容，都会记录在日志中 |
| `load`             | `worldgen` | `true`  | `true`：在新区块中生成 `worldgen/*.json` 里的矿脉，已存在的区块不会改变。`false`：不生成矿脉                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |

RDPL 适合替换一两个配方，而你自己内容的配方应当添加在随附的资源包中。若要对整个整合包的配方进行全面控制，CraftTweaker 和 GroovyScript 是更好的选择；这里的文件仍会完全替换原文件，所以如果只想更改一种原料或去掉一条战利品条目，请使用它们。

## 服务端资源包

*资源包如何工作*

资源包可以只放在服务器上，让玩家使用纯原版客户端，但有一个约束：**其中任何内容都不能注册任何东西**。两个模组 id 都接受任何远端；由资源包自己决定。原版客户端使用它自带的注册表进行游戏，所以向注册表添加内容的资源包必须两端都有。

| 只放服务端就够                                                                                                                                                                                         | 客户端也需要该资源包                                                                                                   |
| ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ | ---------------------------------------------------------------------------------------------------------------------- |
| `worldgen`、`worldtemplates`、`gamerules`、`structures`、`caveregions`                                                                                                                                 | `blocks`、`items`、`fluids`、`materials`                                                                               |
| `for_each`（仅资源的生成器也需要客户端）、`villages`、`pathintersects`、`structuremaps`、`citymaps`                                                                                                    | `potions`、`potion_types`、`enchantments`、`sounds`、`tabs`、`tooltips` （物品和附魔的提示文字行，词缀和宝石槽的名称） |
| `recipes`、`recipe_removals`、`recipe_swaps`、`craft_rules`、`furnace`、`fuels`、`breeding`、`brewing`、`oredict`、`disabled`、`spawn_swaps`、`soulbound`                                              | `biomes`、添加新维度的 `dimensions`、`portalframes`                                                                    |
| `loot_tables`、`loot_injections`、`loot_removals`、`block_drops`、`mob_drops`、`anvils`、`affixes`、`gems`、`enchanting`、`player_loot`、`advancements`、`functions`、`veins`、`weights`、`item_locks` | `villagers`                                                                                                            |
| `gates`、`cards`、`registry_remap`、`exposures`、`hardness`、`trades`（用于客户端已知的职业：原版的，或两端都有的模组的）                                                                              | `entities`、`celestial`、`overrides`、`worldintro`、`texts`（介绍永远不会显示给原版客户端）                            |
| `teams`、`scoring`、`ranks`、`starting_items`、`grass_seeds`、`dispenser_behaviors`、`piston_conversions`、`item_in_fluid`、`burn_conversions`、`explosion_conversions`                                | `models`、`blockstates`、`textures`、`lang`（客户端文件夹，没有客户端时请不要放）                                      |
| 整个控制层、设置和预生成                                                                                                                                                                               |                                                                                                                        |

右栏是硬性限制：原版客户端被送往未知维度时会断开连接，而未知方块也无法向它描述。左栏之所以可行，是因为其中的一切要么完全在服务端运行，要么通过原版本就能理解的数据包传到客户端（由服务端填充的合成结果槽、普通的进度数据包、状态消息形式的闸门拒绝提示，以及由原版游戏模式/标题/传送数据包构成的预生成等候）。

这些内容保留在服务端，仅由模组自己的客户端绘制：Boss 血条的 `background`、心形文件中的 `heartColors`、铁砧文件中的 `tooExpensive`、附魔文件中的 `enchantCosts` 和 `lapisCosts`、词缀和宝石槽的名称，以及灵魂绑定的工具提示。禁用文件中的 `hideOnly`、配方锁的 `tooltip`、合成规则的 `hideInViewer`、`hide` 和 `tooltip`、覆盖的 `rarity` 以及维度文件的天空键也同样如此。将 `vanillaClients` 设为 `true` 后，资源包设置的每一项都会在日志中被点名，该文件的其余部分仍然生效。灵魂绑定的工具提示不会在日志中点名，因为每个灵魂绑定文件都有它。

也会读取维度文件。`id` 为[已有维度](06-the-world-1.md#已有维度)的文件会应用其服务端键，例如 `keepLoaded`、`physics`、`weather`、`darkDamage`、`skyEvents`、`gameRules`、`environments` 和 `seasons`。会添加新维度 id 的文件不会被注册，而 Galacticraft 天体会被跳过，两者都会在日志中给出警告。

`worldtemplates` 属于服务端，只有一个例外：**`rubicWorld` 不能与 `vanillaClients` 一起使用**。rubic 世界由立方体构成，没有该模组的客户端无法接收它们，因此它会在登录时被拒之门外，或什么也看不到。两者同时设置时，新世界会按普通世界而非 rubic 世界创建，并且日志会说明原因，而不是留下一个把每位玩家都拒之门外的服务器。对一个*已经*作为 rubic 世界创建的世界将 `vanillaClients` 设为 `true`，是唯一会让游戏直接停止的情况：把这样的存档按普通世界加载会毁掉它，所以它会原封不动，留给你决定。

设置步骤：

1. 在配置中将 `vanillaClients` 设为 `true`（`content` 类别，需要重启）。它会强制执行右栏的限制：这些文件夹在加载时被跳过，每个被跳过的文件都会在日志中点名，因此一个误放的方块文件会变成一行日志，而不是一次被拒绝的连接。
2. 无论如何都要让定义远离右栏的文件夹；被跳过的文件只是累赘。当资源包引用物品时（闸门的 `hold`、`killedDrops`、配方产物、交易），只写原版或服务器上其他两端都有的模组所提供的物品。
3. 不要加入实体变种。每一个都会注册成独立的实体，而原版客户端没有办法生成它，所以 `vanillaClients` 会像跳过方块一样跳过它们，并在日志中点名；某个队伍的 `standIn`，或指定了其中之一的生成，随后就没有东西可生成了。
4. 照常安装在服务器上。玩家的机器上不需要放任何东西；他们没有 `/rdpl`，所以改用 `/rdplserver` 形式：`/rdplserver team join`、`/rdplserver round start`、`round reset`、`round vote yes`。`opens.leaderSays` 和 `reset.voteSays` 默认写的是 `/rdpl`，因此在供原版客户端使用的资源包中，请改用 `/rdplserver` 来措辞。
5. 用同一版本的一个干净原版客户端加入进行测试。失败是明显的：连接会在门口就被拒绝，而不是之后悄悄出问题。
6. 可接受的缺憾：
   - 服务端添加的配方可以合成，但不会出现在配方书中。
   - 世界介绍不会显示。原版客户端也不会被等待：它会立即受到欢迎，与其他所有人一起从预生成等候中放行，并且永远不会拖延 `/rdpl round start`。
   - 本模组显示为卡片的任何内容，例如结果、主导者通知或 `saysCard` 的行，会以聊天行的形式送达，而像大厅那样的屏幕中央提示则以标题形式送达。
   - 村民的对话以聊天行的形式送达，每条回复都是一行带编号的文字，点击即执行 `/rdplserver talk <number>`。
   - 硬度分组设置服务器破坏方块所需的时间，但客户端的裂纹动画仍按该方块通常的速度进行。对于客户端也会读取的数值（如堆叠上限、耐久度、硬度或光照）的覆盖，客户端那边仍会显示旧值。
   - 硬度分组的 `adventure` 挖掘不起作用：除非手持物品在自己的 `CanDestroy` 标签中写明了该方块，否则处于冒险模式的原版客户端永远不会开始挖掘。
   - 被禁用的方块或物品仍会出现在原版客户端的创造模式标签页中，因为这是客户端自己构建的；禁用的其他一切都可以通过服务器实现。

## 注册表重命名

*资源包如何工作*

`<namespace>/registry_remap/*.json`

文件名由你自己选择，只有文件夹会被读取，并且多个文件可以叠加。

当模组重命名它的某个方块或物品时，在重命名之前保存的世界会丢失它们。在这里放一个文件，把旧名称映射到新名称：

```json
{
  "registry": "minecraft:items",
  "mapping": { "oldmod:old_name": "newmod:new_name" }
}
```

| 键         | 必需 | 值         | 默认值 | 作用                                                                            |
| ---------- | ---- | ---------- | ------ | ------------------------------------------------------------------------------- |
| `registry` | 是   | 注册表名称 |        | 这些条目所属的注册表，通常是 `minecraft:items` 或 `minecraft:blocks`            |
| `mapping`  | 是   | 对象       |        | 旧名称到新名称，每个被重命名的条目写一对 `"oldmod:old_name": "newmod:new_name"` |

重命名可以串联，所以先把 A 映射到 B、之后又把 B 映射到 C，会让 A 直接指向 C。整合包中写入、但已不再注册的物品名称，同样会跟随 `minecraft:items` 的重命名。

## 模组 API

*资源包如何工作*

模组可以在自己的 jar 内附带 RDPL 内容，因此不需要单独的资源包。在 jar 的根目录放一个名为 `rdploader` 的文件夹，布局与资源包完全相同：

```
thatmod.jar
  mcmod.info
  rdploader/assets/thatmod/blocks/ruby_ore.json
```

模组附带的是默认值，而不是覆盖。它的加载优先级低于资源包文件夹中的每一个资源包，因此资源包作者写的任何内容都会胜过它，并且模组只能提供它在自己的 `mcmod.info`（可以是简单的模组列表，也可以是带有 `modList` 列表的对象，每个条目带一个 `modid`）中声明的命名空间下的文件。其他命名空间下的文件会被忽略并给出警告，命名空间内部嵌套的 `rdploader` 文件夹也一样，因此模组无法悄悄重新定义另一个模组或资源包作者的内容。

每个附带此类内容的模组，在首次被发现时都会在 `rdploader/config/mods.json` 中得到一个条目：

```json
{
  "thatmod": {
    "enabled": true,
    "priority": -1
  }
}
```

| 字段       | 值                | 默认值 | 作用                                                                                                                              |
| ---------- | ----------------- | ------ | --------------------------------------------------------------------------------------------------------------------------------- |
| `enabled`  | `true` 或 `false` | `true` | `true`：启用该模组的内容。`false`：该模组的内容设为 `false`，方式与 `.disabled` 关闭资源包相同                                    |
| `priority` | `-1` 或一个数字   | `-1`   | `-1` 使该模组位于所有资源包之下；任何其他数字会让它进入普通的[优先级](01-getting-started.md#组织资源包)顺序，与带编号的资源包并列 |

无论 `overrideResourcePacks` 如何设置，模组资源包都永远不会进入资源包覆盖层，因为只有资源包作者才能用 `O` 字母提出这一要求。日志会标出模组资源包，并按从低到高的顺序列出资源包，因此没有任何东西会在不被看见的情况下加载。

## 为 1.20.1、1.21.1 和 26.x 编写的资源包

*资源包如何工作*

为本模组 1.20.1、1.21.1 或 26.x 线编写的资源包也能在此加载。加载器通过以下特征识别它：`pack.mcmeta` 的格式版本高于 3，`assets/` 旁边有 `data/` 文件夹，或者存在没有 1.12.2 对应文件的 `.json` 语言文件和 `textures/block/`。无论它是为哪一条线编写的，都会以同样的方式向回转换。zip 只在其自身内部转换一次：每个 1.12.2 读取方式不同的文件都会写入 zip 的 `versions/1.12.2/` 文件夹，根目录的现代文件保持原样，因此同一个 zip 仍可在 1.20.1、1.21.1 和 26.x 上加载，正如[一个 zip 适用于所有版本](01-getting-started.md#组织资源包)所描述的那样。转换会在其写入的文件夹中放置一个 `port.stamp` 文件作为标记，内容为 RDPL 的版本号。已有 `versions/1.12.2/` 文件夹的 zip 会通过该文件夹读取；若其 `port.stamp` 指定的是另一个 RDPL 版本，转换会重新写入该文件夹，替换其中的每个文件，并在日志中逐一列出。没有 `port.stamp` 的文件夹（例如资源包作者自己编写的）则永远不会再次转换。根目录中的文件，只有那些转换原样保留的（例如 `textures/block/` 和 `textures/item/` 之外的音效和纹理）仍会被读取。zip 会先写入临时文件，待完整后才替换原文件。`rdploader/assets` 和 `rdploader/data` 下的散装文件不会被改写；每次扫描该文件夹时，它们都会经过同样的转换读取。由生成器为此类资源包生成的语言、模型、方块状态和像素映射文件，会像资源包自身的文件一样转换；其他生成的 JSON 则写为 1.12.2 文件。

现代的方块文件转回来后，每个变种都会带有一个 `meta`，顺序即变种的书写顺序，其标签则变成矿物词典名称。高大植物的各个部件方块与基础方块的转换方式相同：每个部件都有自己的方块状态和模型。

```json
{
  "type": "ore",
  "creativeTab": "rdpltest",
  "variants": {
    "cluster": { "meta": 0, "hardness": 3.0 },
    "worm": { "meta": 1, "hardness": 3.0, "oreDict": ["oreTestium"] }
  }
}
```

| 现代文件                                                                      | 1.12.2 文件                                                                |
| ----------------------------------------------------------------------------- | -------------------------------------------------------------------------- |
| 每个定义文件夹对应 `data/<ns>/<folder>/`                                      | `assets/<ns>/<folder>/`                                                    |
| `recipe/`、`loot_table/`、`advancement/`、`function/`、`structure/`（1.21.1） | `recipes/`、`loot_tables/`、`advancements/`、`functions/`、`structures/`   |
| `data/*/tags/items/`（1.21.1：`tags/item/`）                                  | `assets/<ns>/oredict/converted_tags.json`                                  |
| `data/minecraft/tags/functions/tick.json`                                     | `assets/<ns>/gamerules/converted_tick.json`，即主世界的 `gameLoopFunction` |
| `minecraft:smelting` 配方                                                     | `assets/<ns>/furnace/converted_smelting.json`                              |
| `assets/<ns>/lang/<lang>.json`                                                | `assets/<ns>/lang/<lang>.lang`                                             |
| `assets/<ns>/langgates/<name>/<lang>.json`                                    | `assets/<ns>/langgates/<name>/<lang>.lang`，`gate.json` 保持原样           |
| `textures/block/`、`textures/item/`                                           | `textures/blocks/`、`textures/items/`                                      |
| `models/item/<variant>.json`                                                  | `models/item/<file>/<variant>.json`                                        |
| 没有方块状态（在现代线上自动生成）                                            | 为每个方块文件生成一个 Forge 方块状态，并附带其类型所需的模型              |

- 每个现代原版 id 都会通过 jar 中附带的扁平化表向回转换，该表由游戏自己的数据修复器构建，因此它会变成带有元数据的 1.12.2 方块或物品：`minecraft:red_wool` 变成 `minecraft:wool:14`，带有 `axis=x` 的 `minecraft:oak_log` 变成 `minecraft:log:4`。当某个键把方块和元数据分开存放时，例如世界生成中的 `block` 和 `modelBlock`，元数据会放入 `meta` 或 `modelMeta`；`soil` 则保留整个方块。资源包自己的 id 通过它自己的文件来解析：`mypack:worm` 变成 `mypack:test_ore:1`。实体、生物群系、战利品表、音效、粒子和属性的名称以同样的方式向回转换，而被命名的维度会变成一个数字：资源包自己的维度取其 `id`，没有 `id` 时则取从 1000 起的一个稳定数字，日志会指明。
- 只有在转换器知道某个键保存的是方块、物品或实体时，名称才会被向回转换：其中 `item`、`output`、`repairWith`、`pullItem`、`digItem`、`keep`、`foods`、`worn`、`inputs` 和 `match` 对应物品，`block`、`fillBlock`、`spreadsOnto` 和 `ignitedByFluid` 对应方块，`entity`、`catchers` 和 `victim` 对应实体。任何其他键下的原版名称保持原样，而每当 1.12.2 把该名称称为别的东西时，日志都会指明该键。
- 标签通过约定映射的逆向变成矿物词典名称：`forge:gems/testium` 和 `c:gems/testium` 变成 `gemTestium`，`minecraft:logs` 变成 `logWood`。配方原料的 `tag` 变成 `forge:ore_dict` 原料，配方则变成 `forge:ore_shaped` 或 `forge:ore_shapeless`；燃料的 `tag` 变成 `oreDict`。每个配方物品都会得到一个 `data`，因为 1.12.2 拒绝没有它的带子类型物品。
- 语言文件中的 `block.mypack.worm` 变成 `tile.mypack:test_ore.worm.name`，`item.` 在 `item.` 之下以同样方式处理，`itemGroup.mypack.tab` 变成 `itemGroup.tab`，`fluid.mypack.x` 则同时变成两个 1.12.2 流体键。
- 战利品表会丢失 1.12.2 无法读取的部分：物品的变种变成 `set_data`，数值提供器变成 `min` 和 `max`，池会得到一个 `name`，`alternatives` 和 `group` 条目被展平，而 1.12.2 没有的函数、条件或条目类型会被略去，并在日志中留下一行。进度的 `items` 变成 `item` 和 `data`，`tag` 变成 `forge:ore_dict`。
- 函数会被逐行改写成 1.12.2 的语法：`execute as ... at @s run` 变成 `execute <entity> ~ ~ ~`，`execute if block` 变成 `detect`，`tag` 和 `team` 变成 `scoreboard players tag` 和 `scoreboard teams`，`data merge` 变成 `blockdata` 和 `entitydata`，选择器则把 `distance`、`scores`、`limit` 和 `gamemode` 换成 `r`、`score_X_min`、`c` 和 `m`。刷怪笼的 `SpawnData` 会失去它的 `entity` 包装。转换无法携带的行，例如 `bossbar` 或宏行，会变成注释，日志会指出文件、行以及原因，因此函数仍能加载。
- 数据版本高于 1343 的结构 `.nbt` 会把它的调色板、刷怪笼、物品堆叠和实体 id 向回转换；没有 1.12.2 对应物的方块保持原样，并放置空气。
- 现代平坦世界的地面位于世界底部，而 1.12.2 的平坦世界从 y 0 开始铺设，所以转换会把高度上移 64（当模板写明 `worldMinHeight` 时，则按它上移）：平坦模板的 `worldSpawn` 和 `resetSendsTo`、队伍的出生高度、平坦维度的 `groundLevel`，以及当资源包的主世界是平坦世界时函数中的每一个绝对 y。
- 被略去的内容，每一项都会在日志中留下一行：原版的数据驱动世界生成、维度类型、伤害类型、附魔以及 1.12.2 没有的其他注册表；方块、实体和流体标签；除 `tick` 之外的函数标签；切石机、锻造和 1.12.2 没有的其他配方类型；物品组件；只有现代世界才会生成的结构键；除 `till`、`path`、`bush` 和 `animals` 之外的 `behavesAs` 名称；`jobSite`，以及没有 `careers` 的职业会得到一个以其文件命名的 career。

日志会为每个转换的资源包写一行摘要，并为每个被移动、转换、略去或无法携带的文件写一行，而 1.12.2 不读取的每个键，仍会由遇到它的解析器点名。这次转换只是尽力而为，并不是一个完成的资源包：请阅读这些行，并手动完成它们所指出的事项，首先处理那些找不到纹理的自动生成方块状态。请在资源包根目录或单独的 zip 中进行这些修复，不要在转换所写入的 `versions/1.12.2/` 文件夹中修复：另一个版本的 RDPL 会重新写入该文件夹。

---

[目录](../../HOWTO.md#简体中文) · [← 上一页](01-getting-started.md) · [下一页 →](03-blocks-and-items-1.md)
