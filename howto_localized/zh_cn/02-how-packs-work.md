[目录](../../HOWTO.md#简体中文) · [← 上一页](01-getting-started.md) · [下一页 →](03-blocks-and-items-1.md)

# 资源包如何工作

## 定义如何工作

*资源包如何工作*

除了覆盖文件的那些文件夹之外，还有描述新事物的文件夹。一个定义文件把同一类的一个或多个事物归在 `variants` 之下，`variants` 里的每个键都是一个注册名：`data/mypack/blocks/ore.json` 中若有一个名为 `ruby_ore` 的变种，就会注册 `mypack:ruby_ore`。文件本身的名称只是一个分组，别无他意；一个文件可以只放一个方块，也可以放十几个共用设置的方块。

注册发生在加载器所提供的最低优先级上，所以如果某个真正的模组注册了同样的名称，模组胜出，你的文件会被忽略。这里的任何内容都无法取代模组。

当两个资源包定义了相同的 id 时，加载顺序中最后的资源包生效，日志会说明它替换了哪一个。队伍和计分目标的名称是例外：保留第一个，日志会将后来的那个记录为错误。

**界限在哪里。** 凡是需要自带方块实体、界面、物品栏或自带逐刻逻辑的内容，都需要真正的模组，只有一个例外：[容器](03-blocks-and-items-1.md#容器)类型，它自带物品栏和界面。除此之外的一切都可以做。

### 你的命名空间就是你的模组

*定义如何工作*

你选择的命名空间，在一切实际用途上都等同于模组 id。没有任何东西会被当作模组加载，它也不会出现在模组列表中，但所有读取模组 id 的地方都会读取你的命名空间：

- 注册名是 `mypack:ruby_ore`，与模组的注册名完全一样，并且会写入每个包含它们的已保存世界。
- 世界模板的 `settings` 中的矿石、生物群系和配方白名单都会匹配它，所以 `"oreWhitelist": ["mypack"]` 会保留你的矿石和方块，以及其他所有人的矿石和方块。
- `/rdpl which`、`/rdplserver oregen` 和各种报告都按它分组。
- JEI、标签以及其他模组的查询也以同样的方式看待它。

所以一开始就选定一个名称，永远不要更改。重命名命名空间会让世界中已放置的一切变成孤儿，就像模组更改自己的 id 一样，这正是 `registry_remap` 存在的原因：用来修复这种情况。

这是双向的：`requires` 既接受已安装的模组 id，也同样接受资源包命名空间，所以一个资源包可以依赖另一个，并在对方未安装时被跳过。

`requires` 中点名的模组或资源包如果未安装，该定义会被跳过：`logs/rdpl.log` 中会写入一行，说明缺少了什么，游戏则继续运行。如果你预期的某个方块没有出现在创造模式标签页中，首先应该查看的就是这行日志。

`requires` 只接受纯 id。没有版本范围语法，所以它只能表示某个模组必须存在，而不能指定哪个版本。

本模组自己的 id `resourcedatapackloader` 是保留的。在它之下定义内容会被忽略并记入日志，因为那会把本模组所注册内容的所有权据为己有。覆盖本模组自己的资源仍然可以，只是不能在那里注册内容。

下面的每张表都遵循[如何阅读表格](01-getting-started.md#如何阅读表格)中的约定。

大多数定义还接受 `requires`，这是一个由模组 id 或资源包命名空间组成的列表，这些都必须存在，否则该文件会被跳过。

### 资源包选项

*定义如何工作*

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

| 键              | 必需 | 值             | 默认值                       | 作用                                                                                                                     |
| --------------- | ---- | -------------- | ---------------------------- | ------------------------------------------------------------------------------------------------------------------------ |
| 选项名称        | 是   | 布尔值，或对象 |                              | `true` 或 `false` 即该选项的默认值：`true` 表示开始时启用，`false` 表示开始时停用。对象则携带下面的三个键                |
| 顶层的 `hide`   | 否   | 布尔值         | `false`                      | `true`：使本资源包的选项不出现在选项界面和生成的文件中，而它们仍按默认值控制内容。`false`：照常在选项界面中显示它们      |
| `default`       | 是   | 布尔值         |                              | 在用户更改之前该选项的值：`true` 表示开始时启用，`false` 表示开始时停用。没有布尔值 `default` 的对象会被忽略，并给出警告 |
| 选项内的 `hide` | 否   | 布尔值         | `false`                      | `true`：隐藏这一个选项，使其无法被切换，并保持默认值。`false`：在选项界面中显示它，可以切换                              |
| `description`   | 否   | 字符串         | 无                           | 显示在选项界面中该选项名称的下方                                                                                         |
| 顶层的 `stages` | 否   | 对象           | `{"provider": "gamestages"}` | 不是选项：它决定阶段存放在哪里。`provider` 为 `gamestages` 或 `tags`，见下方段落                                         |

资源包可以在 `assets` 和 `data` 旁边带一个 `config` 文件夹，其中是由 JSON 文件组成的、带默认值的真假选项：

    PackA.zip/config/options.json
    { "enableTestingContent": true, "enableLoserBlocks": false }

顶层带有 `"hide": true` 的文件，会使该资源包的选项不出现在选项界面和生成的文件中，而这些选项仍按默认值控制内容。有两种情况需要这样做：尚未准备好发布的内容，以及模板资源包，其中的选项只是把各个定义维系在一起的机制，而不是任何人应该去做的选择。删除该键即可发布它们。同样也可以按单个选项来做：选项对象内的 `"hide": true` 只隐藏那一个选项，所以一个已完成的资源包可以带有控制未完成内容的开关或模板闸门，而它们都不会显示出来：

    { "enablePackB": { "default": false, "hide": true } }

由于隐藏的选项无法被切换，默认值为 `true` 的隐藏选项实际上被强制为 `true`，适用于那些必须通过选项机制保持连接、但并非一种选择的内容。

选项也可以是一个带有说明的对象，说明显示在选项界面中其名称的下方：

    { "enableTestingContent": { "default": true, "description": "Registers the test blocks and items" } }

顶层的 `stages` 对象不作为选项读取。它决定 `hasStage`、`addStage`、`removeStage` 以及阶段条件所作用的阶段是什么。默认的 `gamestages` 会在安装了 GameStages 时把它们变为 GameStages 阶段，因此 GameStages 自己的命令和其他模组的阶段检查也能看到它们。`tags`，或者在没有 GameStages 的游戏中，则把它们变为玩家身上的标签。第一个设置了 `provider` 的资源包说了算：之后指定不同值的资源包会被记入日志并忽略，未知的值同样如此。根资源包不读取这一项。

启动时，资源包的选项文件会合并成一个真正的、归用户所有的配置文件，以资源包命名，即 `rdploader/config/PackA.json`，创建时带有资源包的默认值，并在资源包更新时合并，所以新选项会加进来，而不会触动用户已经设置的内容。更改在下次启动游戏时生效，但只有[条件语言条目](04-crafting-loot-and-trade.md#条件语言条目)读取的选项会在点击“完成”时生效，玩家在世界选择界面和创建世界界面上的“资源包选项”按钮处切换它们。选项只属于有名称的资源包，也就是 zip，因为生成的文件以资源包命名；`rdploader/assets` 和 `rdploader/data` 下的散装文件没有资源包名称，不带任何选项，所以如果散装内容需要开关，请把它们打成一个有名称的 zip 资源包。

如果这些文件中有某个不是有效的 JSON，它会用资源包的默认值重写，原文件则以 `<pack>.json.bak` 的名称保留在旁边，日志中也会说明。

之后，任何定义的 `requires` 列表都可以用 `config:` 条目来指定一个选项：`"requires": ["config:enableTestingContent"]` 只在该选项为 true 时才注册该内容，与缺少模组时跳过的方式完全相同。不带资源包名的名称会检查每个资源包的文件，且每个定义了它的资源包必须一致；`"config:PackA:enableTestingContent"` 则指定某一个资源包。没有任何资源包定义的选项按 false 处理，并只警告一次。

如果一个选项控制着世界创建时所用的内容，该世界会记住它，并在每次世界保存时再次记录。更改它后再次打开世界，如果这一更改使世界所持有的内容变为未注册，世界会先被备份到游戏自己的 `backups` 文件夹，与“编辑世界”界面的做法完全相同；如果该备份失败，世界不会被打开。第一个进入主世界的玩家会被告知哪些选项发生了变化，以及（如果做过备份）已经制作了副本。

`file:` 条目以游戏文件夹下某个文件或文件夹是否存在为条件，用于把内容与 RDPL 自己的资源包之外的东西挂钩，例如另一个模组的资源包：`"requires": ["file:config/StarMaker/resources/0_jackspace2_celestialpack.zip"]` 只在那个确切的文件已安装时才注册该内容。路径相对于游戏文件夹，始终使用正斜杠，且不得包含 `..`。

### 继承定义

*定义如何工作*

方块或物品定义可以用 `"inherits"` 从同类的另一个定义出发，指定任意变种的注册名，然后覆盖不同之处：

    { "inherits": "mypack:ruby_ore",
      "variants": { "sapphire_ore": { "hardness": 4.0 } } }

子定义会复制父定义的文件和所指定变种的每一项数值，文件顺序无关紧要，继承链按先父后子的顺序解析，出现循环或父定义缺失时会记入日志，子定义保持原样。子定义写出的字段会替换继承来的值；嵌套的变种属性逐项覆盖，但像 `requires` 这样的列表则是整体替换，所以请写出你想要的完整列表。方块只能从方块继承，物品只能从物品继承。

维度文件和生物群系文件同样可以继承：用 `namespace:path` 指明同类的另一个文件，若文件在自己的命名空间内，只写路径即可。维度只能继承维度，生物群系只能继承生物群系：

    { "inherits": "mypack:ruby_overworld",
      "sky": { "fogColor": "112233" } }

子文件保留父文件写下的一切，只覆盖自己写出的部分。单个值或列表会整体替换继承来的值，而顶层对象（如 `sky`、`terrain`、`weather`）则向下合并一层：子文件写出的键优先，没写的键保留父文件的，更深层嵌套的内容则整体替换。`requires` 与其他列表一样被继承，因此被关闭的模板的子文件要写 `"requires": []`。继承链、循环和缺失的父文件的处理与方块相同，父文件取自赢得该文件名的资源包中的副本。没有你自己文件的原版维度或生物群系不能作为父文件；生物群系要沿用原版设置，请改用 `baseBiome`。

### 方块与物品模板

*定义如何工作*

父定义可以是一个永远不会进入游戏的纯模板，因为继承读取的是定义文件本身，而不是已注册的内容。把模板放在一个强制为 `false` 的隐藏选项之后，它就不会注册任何东西，而它的数值仍可被继承：

`config/options.json`

```json
{
  "templates": { "default": false, "hide": true, "description": "Never on, parents only" }
}
```

`data/jacksmod/blocks/ore_template.json`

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
    "ore_template": { "hardness": 3.0, "resistance": 5.0 }
  }
}
```

`data/jacksmod/blocks/jacks_ore.json`

```json
{
  "inherits": "jacksmod:ore_template",
  "requires": [],
  "variants": {
    "jacks_ore": { "hardness": 4.0 }
  }
}
```

模板永远不会注册，而 `jacks_ore` 会带着模板的材料、声音、工具、标签页、经验掉落和抗性注册，只覆盖硬度。子定义必须写出自己的 `requires`，这里清空为空列表，否则它会继承父定义的 `requires`，并随之消失。

维度或生物群系的父文件同样可以做模板，放在同一个强制为 `false` 的选项之后即可。

## 可以覆盖的内容

*资源包如何工作*

- **模组资源文件夹中的任何内容**，包括纹理、模型、方块状态、语言文件、音效、字体、闪烁标语、指南书、手册
- **进度、战利品表、标签和函数**，在服务端生效，所以在专用服务器上也能工作
- **配方**，替换模组的配方或添加你自己的
- **结构模板**，即模组用于生成建筑的 `.nbt` 文件，位于 `<namespace>/structures/` 下
- **注册表重命名**，在模组重命名方块或物品时，让旧世界继续可用
- **配方移除**，按名称、命名空间或产物删除合成配方
- **配方替换**，在所有使用该物品的合成和烧炼配方中，把一种物品替换为另一种，参见[配方替换](04-crafting-loot-and-trade.md#配方替换)
- **禁用的方块与物品**，把任何方块或物品移出游戏，参见[禁用的方块与物品](04-crafting-loot-and-trade.md#禁用的方块与物品)
- **战利品注入**，向战利品表添加一个池，而不是替换整张表
- **战利品移除**，从战利品表中移除一个条目或物品，或清空该表，而不替换整张表
- **灵魂绑定物品**，让带有标记的物品在死亡和重生后依然保留
- **方块掉落物**，为任何方块在被破坏时的掉落物（包括经验）追加内容或替换
- **玩家战利品**，在玩家死亡时抽取一张战利品表，叠加在其所携带物品之上，或取而代之
- **现有方块、物品和药水的属性**，包括硬度、光照、堆叠上限、任意物品上的食物属性、药水的效果，参见[属性覆盖](03-blocks-and-items-2.md#属性覆盖)
- **现有生物**，游戏或模组已有的生物的属性、任务、大脑、音效、标记和生成，参见[修改现有生物](05-creatures-and-hazards.md#修改现有生物)
- **熔炉配方、燃料燃烧时间、创造模式标签页和声音事件**

在此版本中，方块掉落什么由它的战利品表决定：要改变石头的掉落物，请提供 `data/minecraft/loot_tables/blocks/stone.json`；若要在不替换的前提下追加内容，则使用战利品注入或[方块掉落物](04-crafting-loot-and-trade.md#方块掉落物)规则，后者还可以给予经验。

RDPL 适合替换一两个配方，而你自己内容的配方则应随资源包一并添加。若要在整个整合包范围内完全控制配方，KubeJS 和 CraftTweaker 是更好的选择；而这里的文件仍会完整替换原文件，所以若只想改动一种原料或去掉一个战利品条目，请使用它们。

## 服务端资源包

*资源包如何工作*

资源包可以只放在服务器上，让玩家使用纯原版客户端，但有一个限制：**其中任何内容都不得注册任何东西**。本模组接受任何远端；由资源包来决定。原版客户端使用它自带的注册表，所以向注册表添加内容的资源包必须两端都有。

| 只放服务器即可                                                                                                                                                                                                                                             | 客户端也需要该资源包                                                                                                               |
| ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------- |
| `worldgen`、`worldtemplates`、`gamerules`、`structures`、`structuremaps`、`citymaps`、`villages`、`for_each`（仅含资源的生成器，以及写入 `items`、`blocks` 或 `entities` 的生成器，还需要客户端）、`pathintersects`、`caveregions`、`biomes`、`dimensions` | `blocks`、`items`、`fluids`、`materials`、`containers`                                                                             |
| `recipes`, `recipe_removals`, `recipe_swaps`, `craft_rules`, `furnace`, `fuels`, `brewing`, `anvils`, `affixes`, `gems`, `enchanting`, `tags`, `disabled`                                                                                                  | `potions`, `potion_types`, `enchantments`, `sounds`, `tabs`, `exposures`, `tooltips`                                               |
| `loot_tables`, `loot_injections`, `loot_removals`, `mob_drops`, `player_loot`, `soulbound`, `advancements`, `functions`, `veins`, `weights`, `spawn_swaps`                                                                                                 | `entities`, `villagers`, `portalframes`, `curioslots`                                                                              |
| `gates`, `cards`, `trades`, `registry_remap`, `teams`, `scoring`, `ranks`, `starting_items`, `raids`, `hardness`, `blastplaster`                                                                                                                           | `models`, `blockstates`, `textures`, `lang`, `worldintro`, `overrides`, `entity_overrides`（客户端文件夹：没有客户端时，请不要放） |
| 整个控制层、设置和预生成                                                                                                                                                                                                                                   |                                                                                                                                    |

右列是硬性限制：原版客户端没有的方块、物品、实体类型、声音和药水效果，无法向它描述，而维度自己的传送门就是资源包的方块之一；暴露设置只会与那些内容一起加载。左列之所以可行，是因为其中的一切要么完全在服务端运行，要么以原版已能读取的数据包条目的形式传到客户端（生物群系、洞穴区域、维度类型），要么通过原版已经会说的数据包传到客户端（由服务器填充的合成结果槽、普通的进度数据包、状态消息形式的闸门拒绝提示，以及由原版游戏模式/标题/传送数据包构成的预生成等待）。

保留在服务端，仅由模组自己的客户端绘制：Boss 血条的 `background`、心形文件中的 `heartColors`、铁砧文件中的 `tooExpensive`、附魔文件中的 `enchantCosts` 与 `lapisCosts`、词缀和宝石插槽的名称，灵魂绑定的提示，配方锁的 `tooltip`，合成规则的 `hideInViewer`、`hide` 与 `tooltip`，覆盖项的 `rarity`，维度中除世界加载时一次性设置之外的 `sky` 键、其 `ambience`，以及天气的 `rain` 和 `wind`，还有环境所做的每一次 `sky` 与 `ambience` 变化，包括季节色调在内。将 `vanillaClients` 设为 `true` 时，资源包设置的每一项都会在日志中点名，该文件的其余部分仍然生效。灵魂绑定提示不记入日志，因为每个灵魂绑定文件都会有一条。

设置步骤：

1. 在配置中将 `vanillaClients` 设为 `true`（`content` 类别，需要重启）。它会强制执行右列：这些文件夹在加载时被跳过，每个被跳过的文件都会在日志中点名，所以一个误放的方块文件只会变成一行日志，而不是被拒绝的连接。
2. 无论如何都要让定义远离右列的文件夹；被跳过的文件只是累赘。当资源包引用物品时（闸门的 `hold`、`killedDrops`、配方产物、交易），只写原版或服务器上其他两端都有的模组所提供的物品。一个指明了资源包自己地面方块的生物群系会保留基础生物群系的地面，由自己的传送门开启的维度则需要那个传送门方块，所以请用命令把玩家送过去。
3. 在此版本中，实体变种本身就是独立的实体类型，所以它们属于右列：`vanillaClients` 为 `true` 时它们会被跳过，它们的生成也随之跳过，日志会点名它们。
4. 照常安装在服务器上，并装上 Blast Plaster，本模组要求它，而它同样不注册任何东西。玩家的机器上什么都不用放；对他们来说 `/rdpl` 不会存在。
5. 用一个干净的同版本原版客户端加入一次来测试。失败会很明显：连接在门口就被拒绝，而不是稍后悄悄出问题。
6. 接受三处外观缺憾：服务器添加的配方可以合成，但不会出现在配方书中；造陆期间的等待只是普通的旁观者模式等待，进度显示在动作栏上，没有本模组自己的客户端所绘制的雾和徽标；村民的对话以聊天行的形式送达，每条回复都是一行可点击的编号文字，点击后执行 `/rdplserver talk <number>`。

## 注册表重命名

*资源包如何工作*

`<namespace>/registry_remap/*.json`

文件名由你选择，只读取文件夹，多个文件会叠加。

当模组重命名它的某个方块或物品时，在重命名之前保存的世界会丢失它们。在此处放一个文件，把旧名称映射到新名称：

```json
{
  "registry": "minecraft:item",
  "mapping": { "oldmod:old_name": "newmod:new_name" }
}
```

| 键         | 必需 | 值                   | 默认值 | 作用                                                                                                                                                                                                                                                                                 |
| ---------- | ---- | -------------------- | ------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `registry` | 是   | 注册表名称           | 无     | 这些名称所属的注册表。1.12.2 的名称 `minecraft:blocks`、`minecraft:items`、`minecraft:biomes`、`minecraft:enchantments`、`minecraft:potions`、`minecraft:potiontypes`、`minecraft:soundevents`、`minecraft:entities` 和 `minecraft:villagerprofessions` 会被当作对应的现代注册表读取 |
| `mapping`  | 是   | 旧名称到新名称的对象 | 无     | 每个旧名称及其现在使用的名称                                                                                                                                                                                                                                                         |

注册表是条目所属的那一个，名称按游戏的叫法书写：`minecraft:item`、`minecraft:block`、`minecraft:entity_type` 等等。重命名可以串联，所以把 A 映射到 B，之后又把 B 映射到 C，就会把 A 直接送到 C。

## 模组 API

*资源包如何工作*

模组可以把 RDPL 内容放在自己的 jar 里，这样就不需要单独的资源包。在 jar 的根目录放一个名为 `rdploader` 的文件夹，并让它的布局与资源包完全相同：

```
thatmod.jar
  META-INF/mods.toml                (1.21.1: META-INF/neoforge.mods.toml)
  rdploader/data/thatmod/blocks/ruby_ore.json
  rdploader/assets/thatmod/textures/block/ruby_ore.png
```

模组提供的是默认值，而不是覆盖。它在资源包文件夹中的所有资源包之下加载，所以资源包作者写的任何内容都优先于它，并且模组只能提供它自己模组文件中声明的命名空间下的文件。其他命名空间下的文件会被忽略并给出警告，命名空间内部嵌套的 `rdploader` 文件夹同样如此，所以模组无法悄悄重新定义另一个模组或资源包作者的内容。

每个附带一个这样文件夹的模组，在第一次被看到时，都会在 `rdploader/config/mods.json` 中获得一个条目：

```json
{
  "thatmod": {
    "enabled": true,
    "priority": -1
  }
}
```

| 字段       | 值                | 默认值 | 作用                                                                                                                          |
| ---------- | ----------------- | ------ | ----------------------------------------------------------------------------------------------------------------------------- |
| `enabled`  | `true` 或 `false` | `true` | `true`：启用该模组的内容。`false`：关闭该模组的内容，方式与 `.disabled` 关闭资源包相同                                        |
| `priority` | `-1` 或一个数字   | `-1`   | `-1` 使该模组位于所有资源包之下；其他任何数字则把它放进与带编号资源包并列的普通[优先级](01-getting-started.md#组织资源包)顺序 |

无论 `overrideResourcePacks` 如何设置，模组资源包都不会加入资源包覆盖层级，因为只有资源包作者才能用 `O` 字母提出这一要求。日志会标出模组资源包，并从低到高列出资源包，所以没有任何东西会在不为人知的情况下加载。

## 为 1.12.2 编写的资源包

*资源包如何工作*

为 1.12.2 版本线制作的资源包会原样加载。加载器通过它的 `pack.mcmeta` 格式、通过 `assets/` 下没有与之并列 `data/` 的定义文件夹，或通过 `.lang` 文件识别这样的资源包，并将其沿用下去。zip 只会在自身内部转换一次：此版本读取方式不同的每个文件，都会写入 zip 的 `versions/1.20.1/` 文件夹（1.21.1：`versions/1.21.1/`），并已完成下面列出的所有处理；根目录中的 1.12.2 文件保持原样，所以同一个 zip 仍可在 1.12.2 上加载，如[一个 zip 适用于所有版本](01-getting-started.md#组织资源包)所述。转换会在它写入的文件夹中放一个 `port.stamp` 文件，记录 RDPL 的版本。已经带有此版本文件夹的 zip 会通过该文件夹读取；当其 `port.stamp` 指向 RDPL 的另一个版本时，转换会重新写入该文件夹，替换其中的每个文件，并在日志中逐个点名；没有 `port.stamp` 的文件夹（例如资源包作者自己写的）则永远不会再被转换。转换所替换掉的根目录 1.12.2 文件，例如 `assets/` 下的定义、`.lang` 文件、1.12.2 的方块状态和模型，以及 `textures/blocks/` 与 `textures/items/` 下的纹理，在此版本上不会被读取；只有转换原样放行的根目录文件（例如音效）仍会被读取。zip 会先写入临时文件，完整之后才替换原文件。`rdploader/assets` 下的散装文件不会被改写；每次扫描文件夹时，它们都会经由同一转换流程读取。生成器为此类资源包构建的文件，与资源包自身的文件一样进行转换；在此版本上没有对应形式的文件（例如矿石词典文件）会被丢弃并给出警告。

- 定义文件夹从 `assets/<namespace>/` 移到 `data/<namespace>/`，原版数据文件夹也随之移动：配方、战利品表、战利品注入、进度、函数和结构。
- `textures/blocks/` 和 `textures/items/` 会作为 `textures/block/` 和 `textures/item/` 提供，在模型中、在像素图中以及在文件本身中均如此。位于 `models/item/<file>/<variant>.json` 的物品模型会作为 `models/item/<variant>.json` 提供。
- 每个带元数据的 id，`minecraft:wool:14` 或 `minecraft:dye:4`，都会交给游戏自己的数据修复器处理，也就是升级 1.12.2 世界所用的同一套代码，所以得出的是它后来变成的那个方块或物品：`minecraft:red_wool`、`minecraft:lapis_lazuli`。在扁平化之后保留为属性的方块状态，`minecraft:log:1` 变为带 `axis=y` 的 `minecraft:oak_log`，会以 `properties` 对象的形式给出。资源包自己的 id 通过它自己的定义来解析：`mypack:materials:5` 变成 `meta` 为 5 的那个变种，而 `mypack:ruby_ore` 变成文件的第一个变种，因为在这里每个变种都是独立的方块。实体和生物群系名称以同样方式修复，维度编号则变成 id。
- `variants` 保留它们的键；`meta` 被丢弃，`oreDict` 通过矿物词典对约定标签的映射变成 `tags`。`oredict/*.json` 文件会按它添加或移除的每个名称变成一个物品标签文件：`-name` 形式的移除会落入该标签的 `remove` 列表，移除 `*` 则替换该标签。单独的 `creativeTab` 会采用资源包的命名空间，而 `misc` 这样的 1.12.2 原版标签页名称会变成最接近的原版标签页。
- `.lang` 文件会作为游戏所读取的 `.json` 提供，`tile.mypack:file.variant.name` 变为 `block.mypack.variant`，`item.` 同理，`itemGroup.x` 变为 `itemGroup.mypack.x`，`fluid.x` 变为两个流体键，其余一切照原样保留。
- `langgates/<name>/` 文件夹中的 `.lang` 文件以同样方式提供，所以为 1.12.2 编写的条件文件夹无需任何改动。
- 1.12.2 的方块状态完全不会被提供。取而代之的是读取它的纹理，并按生成器所查找的名称提供，即 `textures/block/<variant>.png`，在方块状态中有 `end`、`top` 或 `bottom` 的地方带有 `_top` 和 `_bottom`，所以每个变种的方块状态和模型都会像为此版本编写的资源包那样生成。
- 配方会丢掉它们的 `data` 并获得扁平化的 id，`forge:ore_shaped` 变成 `minecraft:crafting_shaped`，其中的 `ore` 原料变为 `tag`，战利品表同样会丢掉 `set_data`，进度的 `item` 与 `data` 会变成 `items`。进度的 `background` 从 `textures/blocks/` 移到 `textures/block/`。
- 配方的 1.12.2 Forge 词汇也会一并转换：`forge:ore_dict` 或 `minecraft:item` 原料类型会被丢弃，`minecraft:item_nbt` 原料变成 `forge:nbt`（1.21.1：`neoforge:components`），其 nbt 经过数据修复器处理，`minecraft:item_exists` 变成 `forge:item_exists`（1.21.1：每个条件都采用其 `neoforge` 名称，位于 `neoforge:conditions` 之下），没有命名空间的物品采用配方的命名空间，`data` 为 32767 的会变成包含每个变种的列表。模组的 `_constants.json` 中的 `#CONSTANT` 无法一并转换，日志会点名它。凡是列出物品的地方，`name:*` 都会变成该物品曾有的每个变种，而单个值则取第一个；这涉及 `recipe_removals` 的产物和 `furnace` 的移除，它们同样会被当作物品来转换。铁砧的 `item` 或 `with` 写成 `name:*` 时，会变成包含每个变种的列表，其中任何一个都可以匹配。
- 自 1.12.2 以来被重命名的战利品表，凡是资源包点名之处都会被重命名：`loot_injections` 的目标、`loot_removals` 的目标及其物品 ID、`player_loot` 的表以及 `loot_table` 条目（1.21.1：其 `value`），所以 `minecraft:entities/zombie_pigman` 变成 `minecraft:entities/zombified_piglin`。带 `inverse` 的 `killed_by_player` 变成 `inverted` 条件，带 `on_fire` 的 `entity_properties` 变成 `flags` 谓词，`generic.maxHealth` 这样的 `set_attributes` 名称变成 `generic.max_health`（1.21.1：运算采用新名称，修饰符的 `name` 变成它的 `id`）。
- 对被扁平化拆分的 1.12.2 方块的覆盖，例如 `overrides/minecraft/wool.json`，会被当作对它变成的每个方块的覆盖，即全部十六种羊毛，因为 1.12.2 一次改动了每个变种。
- 游戏规则文件的 `gameLoopFunction` 会变成 `#minecraft:tick` 函数标签，写为 `data/minecraft/tags/functions/tick.json`，因为该游戏规则已不存在。资源包自己的维度编号通过它的 `dimensions` 文件读取，所以 `dimensions/verdant.json` 中的 `"id": 7` 会使资源包点名它的每个地方都把 7 当作 `mypack:verdant`。`villageBlocks` 对的两侧都会被修复，概率保持不变，`registry_remap` 文件可以保留 1.12.2 的复数形式 `minecraft:blocks` 和 `minecraft:items`。
- 如果世界模板关闭了 1.12.2 在某个维度中拥有的每一种结构，则只有此版本才有的结构在那里也会被关闭：主世界中的 `ancient_cities`、`buried_treasures`、`ocean_ruins`、`pillager_outposts`、`ruined_portals`、`shipwrecks` 和 `trail_ruins`，以及下界中的 `nether_fossils`。只要留着一个 1.12.2 的名称开启，它们就不会被动。生成器控制键 `blockWorldGenerators` 及其同类，会被排除在转换后的模板之外，并在日志中留下一行，因为这里没有任何东西读取它们。平坦模板的 `generatorOptions` 图层的方块名称会以同样的方式修复，所以 `minecraft:grass` 变成 `minecraft:grass_block`。
- 函数会被逐行改写成此版本的命令语法。带数据值的 id 会经过同样的数据修复器，所以 `give @p minecraft:wool 1 14` 变成 `give @p minecraft:red_wool 1`，`give @p mypack:materials 1 5` 给出 `meta` 为 5 的那个变种，物品、实体和方块的 nbt 会像世界中的那样被修复（1.21.1：物品的 nbt 变成它的组件）。`testforblock`、`testfor` 和 `scoreboard players test` 变成 `execute if`，`execute <entity> <x> <y> <z> [detect ...]` 变成 `execute as ... at @s [positioned ...] [if block ...] run`，`effect` 采用 `give` 和 `clear`，`blockdata`、`entitydata` 和 `replaceitem` 变成 `data merge` 和 `item replace`，`scoreboard teams` 和 `scoreboard players tag` 变成 `team` 和 `tag`。选择器把 `score_X_min` 和 `score_X` 换成 `scores`，把 `r` 和 `rm` 换成 `distance`，把 `l` 和 `lm` 换成 `level`，把 `m` 换成 `gamemode`，把 `c` 换成 `limit` 和 `sort`，把 `rx` 和 `ry` 换成 `x_rotation` 和 `y_rotation`。附魔和效果的编号、粒子和声音名称、游戏模式和难度的编号、以秒为单位的 `weather` 持续时间，以及对另一个实体的相对 `tp`，同样会被转换。转换无法处理的行会被改成注释（在该行前加 `# `），日志会点名文件、行以及原因；函数仍会加载，只是缺少这一行，直到手动恢复为止。`block_drops` 照原样转换，其 `meta` 折算进方块名称或它的 `properties`。
- 1.12.2 的平坦世界，其地面位于 y 0，而此版本从底部 y -64 起铺设平坦世界，所以转换会把高度相应下移。当世界模板的 `worldType` 为 `flat` 或 `superflat` 时，它的 `worldSpawn` 和 `resetSendsTo` 会下移 64（若它指定了 `worldMinHeight`，则下移到该值），当资源包附带的每个世界模板都是平坦时，队伍的 `spawn`、`standIn` 的 `at` 与 `spawnBox` 的高度，以及计分文件的 `opens.lobby` 也同样下移。带有 `flat` 地形的资源包维度会下移它的 `groundLevel`，以及任何指向该维度的位置也同样处理（若它有 `minHeight`，则按该值）。函数并不说明它们在哪里运行，所以当资源包的主世界是平坦的时，其函数中的每个绝对 y 都会下移 64，包括选择器的 `y`，并且日志会说明一次；`~` 和 `^` 的高度则不动。处于普通地形上的世界保留每一个坐标，因为它的地表仍在海平面。
- 派生物品在此版本中使用 Mojang 名称来命名字段和方法，因此 `toolMaterial` 变为 `tier`，`efficiency` 变为 `speed`，`hasEffect` 变为 `isFoil`，`getItemStackDisplayName` 变为 `getName`。参见 [派生物品](03-blocks-and-items-1.md#派生物品)。
- `soulbound` 文件：此版本上 `items` 只接受裸 ID，因为 `:meta` 和 `:*` 的写法只存在于 1.12.2。`nbt` 键读取堆叠自身的根标签，在 1.21 及以上版本中即其自定义数据。

日志中，每个被转换的资源包有一行汇总，被移动、被排除或无法转换的每个文件各有一行，而此版本不再读取的每个键，仍然由遇到它的解析器点名。转换只是尽力而为，并不是一个成品资源包：请阅读这些日志行，并手动完成它们所点名的工作，首先处理它改成注释的任何命令行，以及它找不到名称的任何纹理。请在资源包根目录或单独的 zip 中进行这些修复，绝不要在转换所写入的 `versions/` 文件夹中进行：RDPL 的另一个版本会重新写入该文件夹。

---

[目录](../../HOWTO.md#简体中文) · [← 上一页](01-getting-started.md) · [下一页 →](03-blocks-and-items-1.md)
