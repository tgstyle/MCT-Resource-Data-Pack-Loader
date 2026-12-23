[目录](../../HOWTO.md#简体中文) · [← 上一页](10-other-mods.md)

# 参考

## 值列表

*参考*

### 接受的名称

*值列表*

上面各表中凡是写到“材料之一”等处，解析器接受的就是这些名称。无法识别的内容会被记录到日志，并替换为默认值。

**方块材料。** `air`、`grass`、`ground`、`wood`、`rock`、`iron`、`anvil`、`water`、`lava`、`leaves`、`plants`、`vine`、`sponge`、`cloth`、`fire`、`sand`、`circuits`、`carpet`、`glass`、`redstone_light`、`tnt`、`coral`、`ice`、`packed_ice`、`snow`、`crafted_snow`、`cactus`、`clay`、`gourd`、`dragon_egg`、`portal`、`cake`、`web`、`piston`、`barrier`、`structure_void`。游戏本身已不再有材料；每个名称的作用都与 1.12.2 中该材料相同：它决定地图颜色、方块是否需要工具才能掉落物品、活塞如何对待它、熔岩是否会将其点燃、流动的液体是否会将其冲走，以及放置的方块是否会取代它。

**音效类型。** `wood`、`ground`、`plant`、`stone`、`metal`、`glass`、`cloth`、`sand`、`snow`、`ladder`、`anvil`、`slime`。

**地图颜色。** `air`、`grass`、`sand`、`cloth`、`tnt`、`ice`、`iron`、`foliage`、`snow`、`clay`、`dirt`、`stone`、`water`、`wood`、`quartz`、`adobe`、`magenta`、`light_blue`、`yellow`、`lime`、`pink`、`gray`、`silver`、`cyan`、`purple`、`blue`、`brown`、`green`、`red`、`black`、`gold`、`diamond`、`lapis`、`emerald`、`obsidian`、`netherrack`。

**渲染层。** `solid`、`cutout`、`cutout_mipped`、`translucent`。留空时，方块会按其类型自行选择。

**稀有度。** `common`、`uncommon`、`rare`、`epic`。

**火把粒子。** `none`、`flame`、`colored`。`colored` 使用 `particleColor`。

**工具类别。** `pickaxe`、`axe`、`shovel`、`hoe`、`sword`。

**盔甲槽位。** `head` 或 `helmet`，`chest` 或 `chestplate`，`legs` 或 `leggings`，`feet` 或 `boots`。

**染色。** `biome`、`none`，或六位十六进制颜色。定义中任何位置的颜色都是十六进制，开头的 `#` 可有可无。

**物品选择器。** 凡列表接受物品名称之处（禁用或锁定文件、配方文件的 `inputs`、提示列表），`"@tab:<id>"` 代表创造模式标签页中带有该 id 的每件物品，例如 `"@tab:building_blocks"` 或 `"@tab:minecraft:tools_and_utilities"`。没有命名空间则视为 `minecraft`。遇到未知的标签页时，会记录一条错误，其中写明该选择器和已知的标签页，且不选择任何物品。

用于 `behavesAs` 的**行为**。`till`、`path`、`bush`、`animals`。

用于 `plantTypes` 的**植物类型**。`plains`、`desert`、`beach`、`cave`、`water`、`nether`、`crop`。仅限 1.20.1；1.21.1 会读取该键但忽略它。

**生物群系类型**，即在表格写到“生物群系类型列表”的各处代表生物群系标签的词，用于 `biomeTypes`、生物群系的 `types`、模板的 `roles` 以及 `biomes` 部分：`ocean`、`deepocean`、`beach`、`river`、`mountain`、`mesa`、`hills`、`coniferous`、`jungle`、`forest`、`savanna`、`overworld`、`nether`、`end`、`hot`、`cold`、`sparse`、`dense`、`wet`、`dry`、`spooky`、`dead`、`lush`、`mushroom`、`magical`、`rare`、`plateau`、`modified`、`water`、`desert`、`plains`、`swamp`、`sandy`、`snowy`、`wasteland`、`void`。原版的词对应 `minecraft:is_*` 标签，其余的对应约定标签，在 1.20.1 上是 `forge:is_*`，在 1.21.1 上是 `c:is_*`。写全的标签，如 `minecraft:is_forest` 或 `#minecraft:is_forest`，则按原样采用。大小写无关，因此 1.12.2 的 `FOREST` 仍然可以读取。

世界模板 `roles` 的**角色**。上面的任一生物群系类型词：每个词指定一个生物群系，在屏蔽移除了带有该标签的生物群系之后，由它来填补，因此 `"ocean": "mypack:ruby_ocean"` 会让红宝石海洋出现在原本海洋被屏蔽的任何地方。

世界模板 `structures` 以及 `structures` 分组自身列表中的**结构**：1.12.2 的名称 `villages`、`mineshafts`、`strongholds`、`temples`、`monuments`、`mansions`、`netherbridges` 和 `endcities`，或者游戏或模组提供的任何结构集，如 `pillager_outposts`、`ancient_cities`、`trail_ruins`、`shipwrecks`、`ocean_ruins`、`ruined_portals`、`nether_fossils`、`buried_treasures`、`desert_pyramids`、`jungle_temples`、`igloos`、`swamp_huts`、`woodland_mansions`、`ocean_monuments`、`nether_complexes`、`end_cities`。1.12.2 的名称会被读作它所代表的那些结构集，因此 `temples` 即沙漠神殿、丛林神庙、雪屋和沼泽小屋合在一起。1.12.2 的填充名称也会被读取，对应于它们在本版本世界中所代表的部分：`caves` 为洞穴雕刻器（噪声洞穴是 `noiseCaves`），`ravines` 为峡谷，`dungeons` 为刷怪房，`lavalakes` 为熔岩湖，`netherlava` 为下界敞开的熔岩泉，`fire` 为下界的火焰斑块，`glowstone` 为其荧石，`ice` 为冰冻的顶层，`animals` 为生成区块时放置的动物。`waterlakes` 可以接受但不起作用，因为本版本没有水湖。

用于生物群系生成和比率的**生物类型**。`creature`、`monster`、`ambient`、`water`。实体变种的生成还可以按名称使用本版本的其他列表，例如 `water_ambient` 或 `underground_water_creature`。

用于 `oreTypes` 的**矿石类型**。`COAL`、`IRON`、`COPPER`、`GOLD`、`REDSTONE`、`DIAMOND`、`LAPIS`、`EMERALD`、`QUARTZ`、`DIRT`、`GRAVEL`、`DIORITE`、`GRANITE`、`ANDESITE`、`TUFF`、`CLAY`、`SILVERFISH`，`CUSTOM` 用于任何其他矿石。

实体变种 `immuneTo` 的**伤害类型**，不论大小写，带不带下划线均可。1.12.2 的名称，各自涵盖当时所涵盖的内容：`inFire`（营火也算）、`onFire`（无人发射的火球也算）、`lava`、`hotFloor`、`inWall`（世界边界也算）、`cramming`、`drown`、`starve`、`cactus`、`fall`、`flyIntoWall`、`outOfWorld`（`/kill` 也算）、`generic`、`magic`、`indirectMagic`、`wither`、`anvil`、`fallingBlock`、`dragonBreath`、`fireworks`、`lightningBolt`、`thorns`、`arrow`、`fireball`、`thrown`，`mob` 用于生物的攻击、羊驼的唾沫、潜影贝的子弹或凋灵的头颅，`player` 用于玩家的攻击，`explosion` 用于无人引爆的爆炸，例如床，`explosion.player` 用于由生物或玩家引爆的爆炸，如苦力怕或点燃的 TNT。本版本自己的伤害也有名称：`fire` 指两种燃烧中的任一种，另有 `lightning`、`void`、`freeze`、`dryOut` 和 `sweetBerry`。其他任何内容都会被读作伤害类型 id，如 `minecraft:sonic_boom` 或某个模组自己的类型。

实体变种的 `sounds`、上锁箱的 `openSound` 和传送门的 `sound` 所用的**音效名称**：任何已注册的音效事件，无论是游戏的、模组的，还是资源包通过 `sounds` 添加的。1.12.2 的名称会被读作该音效现在的名称，因此 `entity.endermen.scream` 会播放 `entity.enderman.scream`，`block.cloth.step` 会播放 `block.wool.step`，`entity.small_slime.squish` 会播放 `entity.slime.squish_small`，`record.cat` 会播放 `music_disc.cat`。本版本取消的四种鹦鹉模仿音，即末影人、北极熊、狼和僵尸猪人，不会播放任何声音。

### 生物群系列表条目

*值列表*

`biomeNames`、`biomeWhitelist` 和 `flatBedrockBiomes` 的每个条目都是普通名称，或以下对象之一。

```json
["minecraft:badlands", "#minecraft:is_ocean", {"regex": ".*ocean.*"}, {"and": [{"regex": ".*ocean.*"}, {"or": ["#minecraft:is_deep_ocean", "minecraft:cold_ocean"]}]}]
```

| 形式                     | 匹配                                                                              |
| ------------------------ | --------------------------------------------------------------------------------- |
| `"name"`                 | 友好名称或完整的注册名                                                            |
| `"#tag"`                 | 位于生物群系标签中的生物群系，如 `#minecraft:is_ocean`，或生物群系类型词 `#ocean` |
| `{"regex": "<pattern>"}` | 完整注册名（如 `minecraft:ocean`）与整个模式相匹配的生物群系                      |
| `{"and": [<entries>]}`   | 内部每个条目都匹配的生物群系                                                      |
| `{"or": [<entries>]}`    | 内部至少一个条目匹配的生物群系                                                    |

## 键位、HUD 与客户端事件键

*参考*

这五类在客户端上运行的包文件的键。各自的规则见[键位文件](09-control-1.md#键位文件)、[模组名称文件](09-control-1.md#模组名称文件)、[HUD 文件](09-control-1.md#hud-文件)、[客户端事件](09-control-1.md#客户端事件)和[配方查看器文件](10-other-mods.md#配方查看器文件)。

### 键位键

```json
{ "key": "key.keyboard.g", "name": "Open the guild board", "category": "My Pack", "runs": "mypack:board/open", "cooldown": 20, "command": "board" }
```

| 键         | 必需 | 值         | 默认值 | 作用                                                                                                                                              |
| ---------- | ---- | ---------- | ------ | ------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires` | 否   | 字符串列表 | 无     | 必须存在的模组、命名空间或 `config:` 选项                                                                                                         |
| `key`      | 是   | 按键名称   | 无     | 被按下的键，如 `key.keyboard.g` 或 `key.mouse.left`                                                                                               |
| `name`     | 是   | 文本       | 无     | 控制界面中的标签；语言键会被翻译                                                                                                                  |
| `category` | 否   | 文本       | `RDPL` | 控制界面中的分组                                                                                                                                  |
| `runs`     | 否   | 文本       | 无     | 按下时为玩家开始                                                                                                                                  |
| `cooldown` | 否   | 整数，刻   | `0`    | 两次按下之间的最短间隔                                                                                                                            |
| `command`  | 否   | 小写名称   | 无     | 执行相同动作的包命令；需要函数形式的 `runs`。在 `/reload` 或重启后出现                                                                            |
| `when`     | 否   | 对象       | 无     | 客户端可以检测的条件；条件未满足时按键不发送任何内容。只能由服务器检测的键会使整个文件被忽略。与卡牌的 [When](08-game-modes.md#时机) 使用相同的键 |

重新加载会应用已更改的按键或类别，并保留玩家已重新绑定的按键。新增或重命名的键位需要重启游戏。被删除或重命名的键位会留在控制界面中直到游戏重启，且不起作用，日志会提示一次。

### 模组名称键

```json
{ "mod": "immersiveengineering", "name": "Immersive Engineering (Pack Edition)", "description": "Tuned for this pack." }
```

| 键            | 必需   | 值         | 默认值 | 作用                                       |
| ------------- | ------ | ---------- | ------ | ------------------------------------------ |
| `requires`    | 否     | 字符串列表 | 无     | 必须存在的模组、命名空间或 `config:` 选项  |
| `mod`         | 是     | 模组 ID    | 无     | 要改名的已加载模组；未加载的模组会被忽略   |
| `name`        | 二选一 | 文本       | 无     | 模组列表以及 JEI 和 HWYLA 提示行中的新名称 |
| `description` | 二选一 | 文本       | 无     | 模组列表中的新描述                         |

### HUD 键

```json
{ "anchor": "top_right", "offset": [-8, 8], "show": { "synced": "mana", "above": 0 }, "parts": [ { "type": "text", "text": "{mana} / {mana_max}" } ] }
```

| 位置 | 键                                    | 值                                                                                                 | 默认值               | 作用                                                                                        |
| ---- | ------------------------------------- | -------------------------------------------------------------------------------------------------- | -------------------- | ------------------------------------------------------------------------------------------- |
| 文件 | `requires`                            | 字符串列表                                                                                         | 无                   | 必须存在的模组、命名空间或 `config:` 选项                                                   |
| 文件 | `anchor`                              | `top_left`、`top`、`top_right`、`left`、`center`、`right`、`bottom_left`、`bottom`、`bottom_right` | `top_left`           | 该行在屏幕上的位置                                                                          |
| 文件 | `offset`                              | `[x, y]`                                                                                           | `[0, 0]`             | 将该行从其锚点移动，单位为像素                                                              |
| 文件 | `show`                                | 对象                                                                                               | 始终显示             | 该行何时显示                                                                                |
| 文件 | `parts`                               | 列表                                                                                               | 无                   | 部件，从左到右绘制                                                                          |
| 显示 | `synced`                              | 同步值名称                                                                                         | 无                   | 下面各键所检查的同步值                                                                      |
| 显示 | `is`、`isNot`                         | 文本、数字或 true/false                                                                            | 无                   | 等于，或不等于                                                                              |
| 显示 | `atLeast`、`atMost`、`above`、`below` | 数字                                                                                               | 无                   | 数值界限；`above` 和 `below` 为严格比较                                                     |
| 显示 | `set`                                 | 布尔值                                                                                             | `true`               | `false` 仅在该值未设置时显示                                                                |
| 显示 | `data`                                | 一项检查或列表                                                                                     | 无                   | 与同步数据中的检查相同                                                                      |
| 显示 | `stage`、`notStage`                   | 阶段名称或列表                                                                                     | 无                   | 在持有或不持有这些阶段时显示                                                                |
| 显示 | `holds`                               | 物品 ID、`#` 标签或 `*`                                                                            | 无                   | 当某只手持有匹配的物品时显示                                                                |
| 显示 | `screen`                              | `none`、`any`，或界面类名                                                                          | `any`                | 允许哪种界面处于打开状态                                                                    |
| show | `when`                                | 对象                                                                                               | 无                   | 卡牌的 [When](08-game-modes.md#时机) 键中客户端可以检测的部分；仅限服务器的键会被记录并忽略 |
| 部件 | `type`                                | `text`、`icon`、`bar`、`item`、`rectangle`、`gradient`、`line`、`script`                           | 无                   | 要绘制的部件                                                                                |
| 部件 | `script`、`scriptFile`                | JavaScript，或 `scripts/` 下的路径                                                                 | 无                   | `script` 部件运行的内容，见 [HUD 脚本](09-control-1.md#hud-脚本)                            |
| 部件 | `text`                                | 含 `{name}` 的文本                                                                                 | 空                   | 文本部件的文字                                                                              |
| 部件 | `texture`                             | `namespace:path`                                                                                   | 无                   | icon 或 rectangle 的图片                                                                    |
| 部件 | `item`                                | 物品 ID                                                                                            | 无                   | item 部件的物品                                                                             |
| 部件 | `value`、`max`                        | 数字或 `{name}`                                                                                    | `0`、`100`           | 进度条的填充值，相对于 `max`                                                                |
| 部件 | `color`                               | 十六进制颜色                                                                                       | `#FFFFFF`            | 进度条填充、矩形或线条的颜色                                                                |
| 部件 | `back`                                | 十六进制颜色                                                                                       | `#000000`            | 进度条的背景                                                                                |
| 部件 | `from`、`to`                          | 渐变的十六进制颜色                                                                                 | `#FFFFFF`、`#000000` | 渐变的起点和终点                                                                            |
| 部件 | `to`                                  | 线条的 `[x, y]`                                                                                    | 无                   | 线条的终点，相对于该部件                                                                    |
| 部件 | `direction`                           | `vertical` 或 `horizontal`                                                                         | `vertical`           | 渐变的走向                                                                                  |
| 部件 | `width`、`height`                     | 整数像素                                                                                           | 视类型而定           | 部件的尺寸                                                                                  |
| 部件 | `x`、`y`、`alpha`                     | 整数像素；0 到 1                                                                                   | `0`、`1`             | 微调位置及透明度                                                                            |

部件可以像同步值一样读取以下内置名称：`screen_width`、`screen_height`、`mouse_x`、`mouse_y`、`weight`（携带的重量）、`weight_max`、`season`（文本）、`day` 和 `hunger`。与其同名的同步值永远不会显示出来，`show` 的 `synced` 和 `data` 检查也看不到这些内置值。

### 客户端事件键

```json
{ "event": "block_highlight", "filter": { "dimension": "0" }, "color": "#3366FF", "alpha": 0.5, "sound": "minecraft:block.note_block.pling" }
```

| 键           | 必需                | 值                                                                                                                                                     | 默认值    | 作用                                                          |
| ------------ | ------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------ | --------- | ------------------------------------------------------------- |
| `requires`   | 否                  | 字符串列表                                                                                                                                             | 无        | 必须存在的模组、命名空间或 `config:` 选项                     |
| `event`      | 是                  | `client_start`、`client_login`、`client_logout`、`client_tick`、`debug_text`、`block_highlight`、`tooltip`、`screen_open`、`key_press`、`client_event` | 无        | 事件类型                                                      |
| `every`      | 否                  | 整数刻，至少为 1                                                                                                                                       | `20`      | 仅用于 `client_tick`                                          |
| `filter`     | 否                  | `dimension`；`tooltip` 另有 `item`，`block_highlight` 另有 `block` 和 `item`                                                                           | 全部      | 哪些事件计入                                                  |
| `when`       | 否                  | 对象                                                                                                                                                   | 无        | 客户端能够检查的条件；其他键会使该条目被拒绝                  |
| `show`       | 否                  | HUD 文件 ID 列表                                                                                                                                       | 无        | 要显示的 HUD 元素                                             |
| `hide`       | 否                  | HUD 文件 ID 列表                                                                                                                                       | 无        | 要隐藏的 HUD 元素                                             |
| `sound`      | 否                  | 声音事件 ID                                                                                                                                            | 无        | 要播放的声音，以 UI 分类播放，不带位置                        |
| `volume`     | 否                  | 数字                                                                                                                                                   | `1.0`     | 声音的音量                                                    |
| `pitch`      | 否                  | 数字                                                                                                                                                   | `1.0`     | 声音的音调                                                    |
| `line`       | `debug_text` 必需   | 含 `{name}` 的文本                                                                                                                                     | 无        | 添加的 F3 行                                                  |
| `side`       | 否                  | `left` 或 `right`                                                                                                                                      | `left`    | 该行所在的 F3 列                                              |
| `color`      | 否                  | 十六进制颜色                                                                                                                                           | `#000000` | `block_highlight` 的方框颜色                                  |
| `alpha`      | 否                  | 0 到 1                                                                                                                                                 | `0.4`     | `block_highlight` 方框的透明度                                |
| `script`     | 否                  | 文本                                                                                                                                                   | 无        | 内联 JavaScript，不可与 `scriptFile` 同用                     |
| `scriptFile` | 否                  | `scripts/` 下的路径，以 `.js` 结尾                                                                                                                     | 无        | 同一命名空间的脚本文件                                        |
| `key`        | `key_press` 必需    | 键位 ID                                                                                                                                                | 无        | 条目所监听的键位                                              |
| `class`      | `client_event` 必需 | 事件类的完整名称                                                                                                                                       | 无        | 要监听的事件类                                                |
| `bus`        | 否                  | `forge`                                                                                                                                                | `forge`   | 该类所发布到的事件总线，仅接受 `forge`，仅用于 `client_event` |
| `subclasses` | 否                  | 布尔值                                                                                                                                                 | `false`   | 也针对继承 `class` 的类运行                                   |
| `priority`   | 否                  | `highest`、`high`、`normal`、`low`、`lowest`                                                                                                           | `low`     | 监听器在事件总线上的位置，仅用于 `client_event`               |

客户端事件的 `when` 键若客户端无法读取，则会使该条目被拒绝：`structures`、`caveRegions`、`gate`、`portway`、`network`、`via`，以及计分和幸运键。带有 `script` 的 `when` 同样会被拒绝。`hud_draw` 是类型为 `script` 的 HUD 文件部件，不是此处的事件类型；`screen_close` 加载时会被拒绝。脚本参见：[客户端事件](09-control-1.md#客户端事件)。

### 查看器键

```json
{ "info": [ { "items": ["mypack:rune_blade"], "text": "mypack.info.rune_blade" } ], "hide_recipes": { "names": ["minecraft:crafting_table"], "types": ["minecraft:fuel"], "anyCategory": false }, "add_items": ["minecraft:diamond_sword{tier:2}"], "subtypes": { "minecraft:diamond_sword": ["tier"] } }
```

| 键               | 必需 | 值                                                           | 默认值  | 作用                                                                                                                                                                                                               |
| ---------------- | ---- | ------------------------------------------------------------ | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `requires`       | 否   | 字符串列表                                                   | 无      | 必须存在的模组、命名空间或 `config:` 选项                                                                                                                                                                          |
| `info`           | 否   | 带 `items` 与 `text` 的对象列表                              | 无      | 为列出的物品在 JEI 中提供的说明页；`text` 为语言键。`items` 中不接受 `*`                                                                                                                                           |
| `hide_recipes`   | 否   | 配方选择器，外加作为 JEI 分类 id 的 `types` 和 `anyCategory` | 无      | 隐藏选择器选中的合成配方，以及 `types` 中的每个分类。`anyCategory`：为 `true` 时，`inputs` 和 `outputs` 会应用于每个 JEI 分类的配方，且只判断物品堆；`names`、`regex`、`namespaces` 和 `groups` 仍然只选择合成配方 |
| `anyCategory`    | 否   | `true` 或 `false`，位于 `hide_recipes` 内                    | `false` | 见 `hide_recipes`                                                                                                                                                                                                  |
| `add_items`      | 否   | 物品 id 列表，允许 `{nbt}`                                   | 无      | 添加到 JEI 物品列表的物品堆叠；仅因自定义数据而不同的需要 `subtypes`                                                                                                                                               |
| `hide_items`     | 否   | 方块和物品名称列表，允许 `#tag` 或 `*`                       | 无      | 从 JEI 物品列表中隐藏的物品；`*` 表示所有物品                                                                                                                                                                      |
| `withPlacedForm` | 否   | `true` 或 `false`                                            | `false` | `true` 还会为 `hide_items` 中的每个物品隐藏其放置后的形式                                                                                                                                                          |
| `hide_fluids`    | 否   | 流体 id 列表                                                 | 无      | 从 JEI 中隐藏的流体                                                                                                                                                                                                |
| `subtypes`       | 否   | 对象，物品 id 到自定义数据键列表                             | 无      | 使某物品的堆叠被计为不同条目的自定义数据键                                                                                                                                                                         |
| `catalysts`      | 否   | 带 `category` 与 `items` 的对象列表                          | 无      | 作为 JEI 某个分类催化剂显示的物品                                                                                                                                                                                  |
| `groups`         | 否   | 对象列表                                                     | 无      | JEI 下不支持：记录一次且不显示                                                                                                                                                                                     |
| `drops`          | 否   | `true` 或 `false`                                            | `false` | 为 `true` 时，会为 `mob_drops` 或 `block_drops` 文件给出的每个物品添加一个 JEI 说明页，列出其掉落来源。专用服务器上的玩家会看到来自客户端自身资源包的说明页                                                        |
| `categories`     | 否   | 类别对象列表                                                 | 无      | 添加你自己的 JEI 类别，见下文                                                                                                                                                                                      |

自定义类别：

```json
{ "categories": [ { "id": "ritual", "title": "mypack.jei.ritual", "icon": "minecraft:torch", "rows": [ { "inputs": ["minecraft:iron_ingot", "minecraft:redstone"], "outputs": ["mypack:rune_blade"], "text": "mypack.jei.ritual.night" } ], "catalysts": ["minecraft:crafting_table"] } ] }
```

| 位置     | 键          | 必填 | 值               | 默认值 | 作用                                                                                                            |
| -------- | ----------- | ---- | ---------------- | ------ | --------------------------------------------------------------------------------------------------------------- |
| category | `id`        | 是   | 文本             | 无     | 为类别命名，在 JEI 中即 `resourcedatapackloader:viewer_<id>`；只能使用小写字母、数字，以及 `/`、`.`、`_` 和 `-` |
| 类别     | `title`     | 否   | 语言键或文本     | id     | 标签页的标题                                                                                                    |
| 类别     | `icon`      | 否   | 物品 id          | 无     | 标签页的图标                                                                                                    |
| 类别     | `rows`      | 是   | 行对象列表       | 无     | 每行一个配方                                                                                                    |
| 类别     | `catalysts` | 否   | 物品 id 列表     | 无     | 显示为该类别催化剂的物品                                                                                        |
| 行       | `inputs`    | 是   | 1 到 9 个物品 id | 无     | 放入的物品                                                                                                      |
| 行       | `outputs`   | 是   | 1 到 9 个物品 id | 无     | 产出的物品                                                                                                      |
| 行       | `text`      | 否   | 语言键或文本     | 无     | 与配方一同显示的一行文字                                                                                        |

没有 `id` 或没有可用行的类别会被跳过；没有 inputs 和 outputs 的行，或其中任一超过 9 个的行同样会被跳过，日志会说明原因。资源包中每种世界内转化方式，JEI 还会得到一个类别：`resourcedatapackloader:item_in_fluid`、`resourcedatapackloader:burn`、`resourcedatapackloader:explosion` 和 `resourcedatapackloader:piston`，无需查看器文件。带有 `when` 或脚本的转化会被标记为有条件。

## 文件夹列表

*参考*

每个文件夹的完整路径及其所述章节的链接，都在 [文件放在哪里](01-getting-started.md#文件放在哪里) 中。

## 命令

*参考*

### 你自己的命令

*命令*

`/rdpl` 在你自己的机器上运行，不需要任何权限，因为它所触及的一切都归你所有。重载会重新扫描你拥有的文件夹并刷新你自己的资源；它不会触及任何服务器，因此服务器上的副本要改用 `/rdplserver reload` 来重载。在单人游戏中，两者是同一台机器，所以 `/rdpl reload` 也会重新应用你的 [属性覆盖](03-blocks-and-items-2.md#属性覆盖) 并重新编排你的队伍。

| 命令                                                                                                       | 等级       | 作用                                                                                                                                  |
| ---------------------------------------------------------------------------------------------------------- | ---------- | ------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdpl list`                                                                                               | 无         | 每个已加载的资源包、其优先级及其内容。点击资源包可查找其中的文件                                                                      |
| `/rdpl which <namespace:path>`                                                                             | 无         | 由哪个资源包提供指定文件，以及它遮蔽了哪些资源包                                                                                      |
| `/rdpl reload`                                                                                             | 无         | 重新扫描文件夹并重载一切，包括游戏自身的资源重载                                                                                      |
| `/rdpl reload <group>`                                                                                     | 无         | 只重载一类内容：`textures`、`models`、`languages`、`sounds` 或 `shaders`                                                              |
| `/rdpl unused`                                                                                             | 无         | 你的资源包中尚无任何东西请求过的文件，通常是路径拼写错误                                                                              |
| `/rdpl config unused`                                                                                      | 无         | `rdploader/config` 中已没有任何已安装资源包定义的选项文件                                                                             |
| `/rdpl config prune`                                                                                       | 无         | 删除这些文件                                                                                                                          |
| `/rdpl pixelmap <namespace:path>`                                                                          | 无         | [像素图](03-blocks-and-items-1.md#以像素图编写的纹理) 的最终结果，逐字符显示                                                          |
| `/rdpl biome`、`biome list`、`biome list all`                                                              | 无         | 每个可以生成的生物群系及其 id；`all` 包括那些无法生成的                                                                               |
| `/rdpl biome here`                                                                                         | 无         | 你所在的生物群系：其名称、id 和编号                                                                                                   |
| `/rdpl biome find <name>`                                                                                  | 服务器的   | 已关联。原样传给 `/rdplserver`，由它来决定，参见下表                                                                                  |
| `/rdpl dumpregistry`                                                                                       | 服务器的   | 已链接。将每个方块和物品的 ID 连同方块状态和默认组件写入服务器文件夹中的 `rdpl-registry.txt`                                          |
| `/rdpl team`                                                                                               | 无         | 资源包设置的各个阵营，各以自己的颜色显示，你所在的阵营，以及每个阵营的领队                                                            |
| `/rdpl team join [name]`                                                                                   | 无         | 加入一个阵营。只提供资源包保持开放的阵营；由生物组成的阵营不能加入。省略名称时，会被分配到按 `balance` 接纳玩家的阵营中人数最少的一方 |
| `/rdpl team leave`                                                                                         | 无         | 离开你所在的阵营                                                                                                                      |
| `/rdpl team vote <player>`                                                                                 | 无         | 在资源包以投票选出领队时，为你所在阵营的领队投票。平票则无人担任领队                                                                  |
| `/rdpl team claim`                                                                                         | 无         | 在资源包允许认领、且阵营中无人担任领队时，成为你所在阵营的领队                                                                        |
| `/rdpl team members [side]`                                                                                | 服务器的   | 已链接。各方的玩家，或所指定那一方的玩家                                                                                              |
| `/rdpl round end`                                                                                          | 服务器设定 | 与服务器命令联动。通过正常的结束流程结束当前回合，并触发 `round_end`。需要管理员权限                                                  |
| `/rdpl round scores`                                                                                       | 服务器的   | 已链接。本回合各方的分数                                                                                                              |
| `/rdpl intro [player] [now]`                                                                               | 服务器的   | 已链接。在玩家下次加入时重播介绍，或加上 `now` 立即重播。其他玩家需要管理员权限                                                       |
| `/rdpl locate`、`goto`、`vein`、`gate`、`pregen`、`intro`、`team`、`round`、`dimensions`、`oregen`、`game` | 服务器的   | 已关联。原样传给 `/rdplserver`，由它来决定，参见下表                                                                                  |

**哪些服务器子命令已关联，其余为何没有。** `locate`、`goto`、`vein`、`gate`、`pregen`、`intro`、`team`、`round`、`dimensions`、`oregen` 和 `game` 只可能指服务器的，因为只有服务器了解世界、其中的玩家和回合，所以 `/rdpl` 把它们移交出去。在单人游戏中，这些命令之后的 Tab 补全提供的是 `/rdplserver` 会提供的内容；在服务器上，`goto` 提供原版结构名称。其余的 `reload`、`list`、`which`、`unused`、`config`、`pixelmap` 和 `biome` 保持各自的含义，即针对你的资源包和你的客户端。已关联的命令由服务器自己的权限检查来裁决，因此客户端既无法作弊，也不会被告知伪造的答案。

**日常编辑：** F3+T 重载纹理、模型和语言文件，`/reload` 重载服务器的数据。当你*添加*或*删除*文件时请使用 `/rdpl reload`，因为这会改变文件夹所包含的内容。

### 服务器命令

*命令*

在专用服务器上，`/rdplserver` 对服务器自己的文件夹副本执行同样的操作。“等级”一列是发送者所需的权限等级：`3` 为管理员，`2` 还允许命令方块，`0` 为任何玩家，`4` 高于管理员，没有人能达到。

#### 资源包与文件

*服务器命令*

| 命令                                    | 等级 | 作用                                                                                                   |
| --------------------------------------- | ---- | ------------------------------------------------------------------------------------------------------ |
| `/rdplserver reload`                    | 3    | 重新扫描服务器的文件夹并重载一切，然后再次编排队伍和目标                                               |
| `/rdplserver list`                      | 3    | 服务器加载的每个资源包、其优先级及其内容                                                               |
| `/rdplserver which <namespace:path>`    | 3    | 由哪个资源包提供指定文件，以及它遮蔽了哪些资源包                                                       |
| `/rdplserver unused`                    | 3    | 服务器资源包中尚无任何东西请求过的文件                                                                 |
| `/rdplserver config unused`             | 3    | `rdploader/config` 中已没有任何已安装资源包定义的选项文件                                              |
| `/rdplserver config prune`              | 3    | 删除这些文件                                                                                           |
| `/rdplserver dumpregistry`              | 3    | 将每个方块和物品的 ID 连同方块状态和默认组件写入服务器文件夹中的 `rdpl-registry.txt`，并回复路径和数量 |
| `/rdplserver pixelmap <namespace:path>` | 3    | 像素图的最终结果                                                                                       |

`/rdplserver reload` 现在也会重新加载生成锁和配方锁。

#### 世界与生成

*服务器命令*

| 命令                                      | 等级 | 作用                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| ----------------------------------------- | ---- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdplserver oregen`                      | 3    | 被屏蔽的矿石生成的累计总数，按模组和类型统计                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `/rdplserver generators`                  | 3    | 被屏蔽的世界生成器的累计总数，按模组和类型统计                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `/rdplserver biome list [all]`            | 3    | 服务器上每个可以生成的生物群系，带其编号、id 和名称；`all` 包括那些无法生成的                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `/rdplserver biome`                       | 3    | 你所在的生物群系以及资源包对它的处理：其 id、编号和名称，`blockBiomes` 是否为 `true`、当前启用的是哪个世界模板，以及地面、其下的方块和 y 40 处的石头                                                                                                                                                                                                                                                                                                                                                                                   |
| `/rdplserver biome here [player]`         | 3    | 你或所指定玩家所在的生物群系：其名称、id 和编号。控制台需要指明玩家                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `/rdplserver biome find <name>`           | 3    | 6400 格范围内最近的、与该 id 或显示名称相匹配的生物群系会生成的地点：其坐标以及与运行命令处的距离。没有那么近的，或名称不匹配任何生物群系时会如实告知。`/rdpl biome find` 会转发给它                                                                                                                                                                                                                                                                                                                                                   |
| `/rdplserver dimensions`                  | 3    | 每个维度，包括资源包添加的                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `/rdplserver vein <entry> [radius]`       | 3    | `vein` 形态的世界生成条目在运行命令处周围该区块数（1 到 64，默认 8）范围内播下矿脉的位置，由近及远，无论这些区块是否已经存在。`/rdpl vein` 会转发给它                                                                                                                                                                                                                                                                                                                                                                                  |
| `/rdplserver tree <x> <y> <z> [grow [n]]` | 3    | 不带 `grow` 时，打印该基座或树苗处（或该树放置的任意方块处）正在生长的树的信息：其规则或树苗、选中的形状及其旋转和镜像、已完成的步数与总步数、最终形状的高和宽、阶段、模式、距下一步的进度、年龄、上次未能生长的原因、它拥有且已丢失的方块数，以及脱离树干的散落原木数（健全时为 0）。已被砍倒的树会说明它还需释放多少片树叶。若该处没有树，则输出 `no tree at x y z`。`grow n`（默认 1，最多 64）会立即运行 n 步，树苗阶段优先，不进行几率、光照或条件检查；空间仍会检查。在带有 `trees` 且尚无树的匹配树苗上，第一次 `grow` 会启动它 |

#### 闸门命令

*服务器命令*

| 命令                                      | 等级 | 作用                                   |
| ----------------------------------------- | ---- | -------------------------------------- |
| `/rdplserver gate`、`gate list`           | 3    | 每个闸门、其维度、其范围，以及是否开启 |
| `/rdplserver gate check <player>`         | 3    | 玩家通过了哪些闸门                     |
| `/rdplserver gate grant <player> <gate>`  | 3    | 为玩家开启一个闸门                     |
| `/rdplserver gate revoke <player> <gate>` | 3    | 再把它关上                             |

#### 同步数据命令

*服务器命令*

`<target>` 为 `world`，或一名玩家：可以是名称，也可以是选出一名玩家的选择器。`<name>` 为该值的名称。每条命令都会在聊天中回复；被规则拒绝的设置会在聊天和日志中说明。

| 命令                                                  | 等级 | 作用                                                                                                                                                  |
| ----------------------------------------------------- | ---- | ----------------------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdplserver data set <target> <name> <value>`        | 2    | 按声明时的类型设置已声明的值。文本可以包含空格                                                                                                        |
| `/rdplserver data set <target> <name> <type> <value>` | 2    | 设置一个写明类型的值，类型为 `text`、`number` 或 `bool`。没有文件的名称需要类型，有文件的名称则使用其自身的类型。布尔值为 `true`、`false`、`1` 或 `0` |
| `/rdplserver data add <target> <name> <amount>`       | 2    | 在数字值上加上一个数字，从其默认值或 0 开始。不是数字的值会被拒绝                                                                                     |
| `/rdplserver data remove <target> <name>`             | 2    | 移除该值，于是重新显示其默认值；若没有默认值，则什么也不显示                                                                                          |
| `/rdplserver data get <target> <name>`                | 2    | 说明读取的结果：对玩家而言依次为其自身的值、世界的值、默认值；对世界而言依次为其值、默认值                                                            |
| `/rdplserver data list [target]`                      | 2    | 列出为某个目标设置的值，省略时列出世界的值。默认值不列出                                                                                              |
| `/rdplserver data team <team> set <name> <value>`     | 2    | 为队伍设置一个已声明的值，类型与声明时相同。队伍不存在时会被拒绝                                                                                      |

#### 传送通道命令

*服务器命令*

| 命令                                                          | 等级 | 作用                                                                                     |
| ------------------------------------------------------------- | ---- | ---------------------------------------------------------------------------------------- |
| `/rdplserver portway list <player>`                           | 2    | 玩家列表中的站点                                                                         |
| `/rdplserver portway grant <player> <x> <y> <z> [dimension]`  | 2    | 把该位置的传送通道加入玩家的列表。不写维度则取执行者所在维度                             |
| `/rdplserver portway forget <player> <x> <y> <z> [dimension]` | 2    | 从玩家列表中移除一个站点                                                                 |
| `/rdplserver portway forget <player> all`                     | 2    | 清空玩家的列表                                                                           |
| `/rdplserver portway forget <player> network <name>`          | 2    | 移除某一个网络的站点                                                                     |
| `/rdplserver portway send <player> <x> <y> <z> [dimension]`   | 2    | 把玩家传送到该位置的传送通道，带上随行对象、音效、粒子和到达触发，不检查闸门、消耗和冷却 |
| `/rdplserver portway cooldown <player> <seconds>`             | 2    | 设置玩家下次行程前需要等待的时间，`0` 表示清除                                           |

#### 预生成命令

*服务器命令*

| 命令                          | 等级 | 作用                                                                                         |
| ----------------------------- | ---- | -------------------------------------------------------------------------------------------- |
| `/rdplserver pregen <radius>` | 3    | 生成运行命令处周围该区块数范围内的每个区块。参见 [预生成](07-generating-the-world.md#预生成) |
| `/rdplserver pregen status`   | 3    | 一次运行进行到了哪里                                                                         |
| `/rdplserver pregen stop`     | 3    | 结束它                                                                                       |

#### 玩家、队伍与回合

*服务器命令*

| 命令                                                                                     | 等级 | 作用                                                                                                                                                                                                                                                                                           |
| ---------------------------------------------------------------------------------------- | ---- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdplserver intro [player]`、`intro now`、`intro <player> now`                          | 0    | 让世界介绍在下次加入时再次播放，或加 `now` 时立即播放，方式与脚本调用 `rdpl.playIntro()` 相同。不指定玩家时即你自己，任何玩家都可以运行；指定其他玩家需要权限等级 3。`now` 对使用原版客户端的玩家、正在阅读介绍的玩家，或没有为其准备页面的玩家不起作用。没有任何资源包提供介绍时会被拒绝      |
| `/rdplserver sneak [on\|off]`                                                            | 0    | 在环境设有 `growth.sneak.toggle` 的地方，为你自己开启或关闭潜行生长（不带参数则切换）；其他地方只会提示效果已关闭。任何玩家都可以运行                                                                                                                                                          |
| `/rdplserver team`、`team join [name]`、`team leave`、`team vote <player>`、`team claim` | 0    | 资源包编排的阵营以及加入和离开它们的方式，仅在资源包编排阵营时提供，参见 [队伍](08-game-modes.md#队伍)                                                                                                                                                                                         |
| `/rdplserver round start`、`round reset`、`round vote yes`、`round vote no`              | 0    | 开始资源包在大厅中等候的回合，重置正在进行的回合或发起投票，并在其中投票，具体按资源包的计分规则而定，且只有玩家才能开始回合；仅在资源包记分时才向玩家提供，参见 [计分](08-game-modes.md#计分)                                                                                                 |
| `/rdplserver card <rule> [players]`                                                      | 2    | 把[卡片规则](08-game-modes.md#卡片)显示给指定的玩家，或显示给你自己，按其 id 或文件名指定。`when`、`repeat` 和 `cooldown` 会被跳过                                                                                                                                                             |
| `/rdplserver card <rule> [players] key=value...`                                         | 2    | 与上方的命令相同，每个 `key=value` 都会替换卡片标题和行中的 `{key}`。紧跟在没有 `=` 的配对之后的词，属于该配对的值                                                                                                                                                                             |
| `/rdplserver talk <number>`                                                              | 0    | 在已打开的对话中按编号选择一条回复。原版客户端中可点击的回复会运行它。[对话](08-game-modes.md#对话)                                                                                                                                                                                            |
| `/rdplserver talk open <players> <dialog> <npc>`                                         | 2    | 为指定的玩家打开对话，并以指定的实体作为说话者，对话可按 ID 或文件名指定。说话者必须与玩家在同一世界，且相距不超过 8 格。[对话](08-game-modes.md#对话)                                                                                                                                         |
| `/rdplserver raid <袭击> [玩家 或 x y z]`                                                | 3    | 在指定玩家处、指定位置，或两者都不填时在你自己处开始指定的[袭击](08-game-modes.md#袭击)，无需村庄。若 `reach` 范围内已有另一场袭击正在进行则被拒绝                                                                                                                                             |
| `/rdplserver raid <袭击> base [玩家]`                                                    | 3    | 在某玩家的基地处开始指定的袭击，不填玩家则为你自己的基地，选址方式见[袭击基地与玩家](08-game-modes.md#袭击基地与玩家)。若没有符合条件的基地，或该玩家基地上已有袭击正在进行，则被拒绝                                                                                                          |
| `/rdplserver raid <袭击> player <玩家>`                                                  | 3    | 在指定玩家所在之处开始指定的袭击，无论其身在何处。若该玩家已有袭击正在进行则被拒绝                                                                                                                                                                                                             |
| `/rdplserver season <dimension> [name]`                                                  | 2    | 显示该维度当前的[季节](06-the-world.md#季节)，以及它的天数和在一年中的位置。给出名称时，会把该维度的时钟移到该季节的第一天：使用 `ownDay` 的维度只改变自己的天数，使用 `worldTime` 的维度会移动主世界的天数，从而带动使用该时钟的所有维度，使用 `totalTime` 的维度则会拒绝，因为该时钟无法移动 |
| `/rdplserver team members [side]`                                                        | 0    | 各方的玩家，或所指定那一方的玩家，以该方的颜色显示。无人的一方会说明这一点                                                                                                                                                                                                                     |
| `/rdplserver round scores`                                                               | 0    | 本回合各方的分数，每方一行并使用其颜色，列出本回合的每个计分项                                                                                                                                                                                                                                 |
| `/rdplserver locks [player]`                                                             | 3    | 显示该玩家可以打开哪些[物品锁](04-crafting-loot-and-trade.md#物品锁)分组，以及有多少配方被[配方锁](04-crafting-loot-and-trade.md#配方锁)挡住（按名称列出前十个）。未定义任何锁时会说明这一点                                                                                                   |
| `/rdplserver weight [player]`                                                            | 3    | 显示该玩家携带的重量、上限、等级和移动速度，或说明物品重量已关闭                                                                                                                                                                                                                               |
| `/rdplserver weight held`                                                                | 3    | 显示主手物品的重量：单个的重量、整组的重量，以及当它是会计入其内容物的容器时，仅该物品本身的重量                                                                                                                                                                                               |
| `/rdplserver scriptdata list world`                                                      | 3    | 列出世界的[脚本数据](09-control-1.md#脚本)的键。为空时会说明这一点                                                                                                                                                                                                                             |
| `/rdplserver scriptdata list player <player>`                                            | 3    | 列出该在线玩家脚本数据的键                                                                                                                                                                                                                                                                     |
| `/rdplserver scriptdata list team <team>`                                                | 3    | 列出该队伍脚本数据的键。队伍必须是资源包定义的队伍                                                                                                                                                                                                                                             |
| `/rdplserver scriptdata get <world, player <player> or team <team>> <key>`               | 3    | 显示某个键的值：文本、数字，或 true 或 false。该键未设置时会被拒绝                                                                                                                                                                                                                             |
| `/rdplserver scriptdata remove <world, player <player> or team <team>> <key>`            | 3    | 移除一个键。该键未设置时会被拒绝                                                                                                                                                                                                                                                               |
| `/rdplserver scriptdata clear <world, player <player> or team <team>>`                   | 3    | 移除该范围内的所有键                                                                                                                                                                                                                                                                           |
| `/rdplserver diet <player> [get]`                                                        | 3    | 打印该玩家饮食记忆中不同食物的数量，以及其吃过的食物总数。没有资源包定义 [饮食](04-crafting-loot-and-trade.md#饮食多样性) 时命令会被拒绝                                                                                                                                                       |
| `/rdplserver diet <player> reset`                                                        | 3    | 将该玩家吃过的食物清空至初始状态，然后打印新的计数                                                                                                                                                                                                                                             |
| `/rdplserver hearts <player> [get]`                                                      | 3    | 打印该玩家当前的心数和最大生命值                                                                                                                                                                                                                                                               |
| `/rdplserver hearts <player> reset`                                                      | 3    | 将该玩家的心数计数器恢复为回合重置时的初始心数：损失计数器保留，其余清空。然后打印新的心数                                                                                                                                                                                                     |
| `/rdplserver exposure <player> [get]`                                                    | 3    | 打印每个[暴露](05-creatures-and-hazards.md#暴露设置)，以及该玩家的当前等级和最高等级。没有资源包定义暴露时命令会被拒绝                                                                                                                                                                         |
| `/rdplserver exposure <player> reset`                                                    | 3    | 清除该玩家的每个暴露等级和伤害计时器。仍站在暴露源中的玩家会在下次扫描时重新获得等级                                                                                                                                                                                                           |
| `/rdplserver schedule list`                                                              | 3    | 列出每个[计划](05-creatures-and-hazards.md#计划任务)的 id、所运行的函数，以及下次运行的时间：先显示还有多少刻，`at` 计划之后每天一次，已运行过的单次计划则不再运行。id 为文件中的 `id`，若没有则为文件名                                                                                       |
| `/rdplserver schedule run <id>`                                                          | 3    | 立即以服务器身份运行该计划的函数，不论其条件如何，且计时器保持不变                                                                                                                                                                                                                             |
| `/rdplserver portal list <player>`                                                       | 2    | 玩家在每个维度记住的传送门，以及玩家点亮过的每个已加载维度中的传送门                                                                                                                                                                                                                           |
| `/rdplserver portal forget <player> [dimension\|all]`                                    | 2    | 使玩家忘记该维度记住的传送门；不带参数或带 `all` 时则忘记每个维度的，使下次穿越时从头寻找或建造。玩家必须在线                                                                                                                                                                                  |
| `/rdplserver portway global list`                                                        | 2    | 所有玩家都知道的站点，即设置了 `global` 的传送通道                                                                                                                                                                                                                                             |
| `/rdplserver portway global forget <x> <y> <z> [dimension]`                              | 2    | 从共享的全局列表中移除一个站点；可用 `all` 和 `network <name>` 代替位置                                                                                                                                                                                                                        |
| `/rdplserver portway team <name> list`                                                   | 2    | 队伍共享的站点                                                                                                                                                                                                                                                                                 |
| `/rdplserver environment [<维度> <名称>]`                                                | 2    | 把维度切换到它的某个[环境](06-the-world.md#环境)，或用 `default` 恢复它自己的外观。不带参数时，列出每个带有环境的维度及其当前使用的环境                                                                                                                                                        |
| `/rdplserver reset`                                                                      | 3    | 像回合结束时那样把地图恢复原状：所有人被留在原地，实体被清扫，分数被清除，运行 `resetRuns`，玩家被送到 `resetSendsTo` 后释放，并以开局倒计时开启一个回合，如 [预生成](07-generating-the-world.md#预生成) 下的重置设置所述。不会从 `/rdpl` 转发                                                 |
| `/rdplserver ownership sweep [dimension]`                                                | 3    | 每个游戏刻加载一个已保存的区块，使已消失阵营的方块释放或移除也能到达无人访问的区块。不带维度时遍历所有维度，然后重新统计每个所有者持有的方块数，并忘记已消失且一个方块也不持有的所有者；带维度时只遍历该维度，且不重新统计。重启后从停止处继续                                                 |
| `/rdplserver ownership status`                                                           | 3    | 扫描进行到哪里                                                                                                                                                                                                                                                                                 |
| `/rdplserver ownership cancel`                                                           | 3    | 停止扫描                                                                                                                                                                                                                                                                                       |
| `/rdplserver claim`                                                                      | 0    | 按 `claimWho` 的设置，为你的队伍或你自己声明你所站的区块。需要 `methods` 中有 `command`，等级由 `commandLevel` 决定                                                                                                                                                                            |
| `/rdplserver claim <radius>`                                                             | 0    | 以你为中心、该区块数为半径的正方形内，声明每一个空闲区块，上限为 `commandRadius`。已被占用的区块会被跳过并在回复中计数；若正方形会超过上限，则整条命令被拒绝                                                                                                                                   |
| `/rdplserver claim for <team or player>`                                                 | 2    | 为另一支队伍或玩家声明你所站的区块，并跳过上限、`mustTouch`、`minDistance` 和 `spawnRadius`。除命令本身的等级外，还需要 `opLevel`                                                                                                                                                              |
| `/rdplserver unclaim`                                                                    | 0    | 若你所站的区块属于你，则取消其声明。管理员可借此释放其他所有者的区块                                                                                                                                                                                                                           |
| `/rdplserver unclaim <radius>`                                                           | 0    | 释放以你为中心、该区块数为半径的正方形内你的区块                                                                                                                                                                                                                                               |
| `/rdplserver unclaim all`                                                                | 0    | 释放你的队伍或你本人持有的每一个区块                                                                                                                                                                                                                                                           |
| `/rdplserver claims`                                                                     | 0    | 按维度和区块列出你的声明，合并为连续区段，并附上数量和上限                                                                                                                                                                                                                                     |
| `/rdplserver claims <team or player>`                                                    | 2    | 列出另一所有者的声明。需要 `opLevel`                                                                                                                                                                                                                                                           |

#### 前往各处

*服务器命令*

| 命令                                | 等级                 | 作用                                                                                                                                                                                                                |
| ----------------------------------- | -------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdplserver locate <name>`         | 3                    | 资源包以该 `locateAs` 名称放置的最近的结构                                                                                                                                                                          |
| `/rdplserver goto <structure>`      | `gotoLevel`, `3`     | 带你前往最近的一处尚无人去过的地方，沿途查找而不生成陆地。资源包用 `locateAs` 注册的地点则是放置的最近一处，无论是否有人去过。`temple` 指所有零散的特征结构：沙漠神殿、丛林神庙、女巫小屋和雪屋。在造陆期间会被拒绝 |
| `/rdplserver goto <structure> next` | `gotoNextLevel`, `3` | 带你继续前往本次会话中尚未带你去过的最近一处，无论以前是否有人去过。离你八个区块以内的会被跳过；对于资源包的地点，则是 128 格以外最近的一处                                                                         |
| `/rdplserver goto <structure> back` | `gotoBackLevel`, `3` | 带你前往上一处，沿着本次会话把你送去过的地点向后退                                                                                                                                                                  |
| `/rdplserver goto <biome>`          | `gotoLevel`, `3`     | 带你前往该生物群系最近的地点，以 id 指定，例如 `minecraft:river`，并落在其地表；`next` 与 `back` 的用法与结构相同。函数或命令方块以 2 级权限即可运行任何 `goto`                                                     |

#### 游戏

*服务器命令*

| 命令                                                       | 等级         | 作用                                                                                                       |
| ---------------------------------------------------------- | ------------ | ---------------------------------------------------------------------------------------------------------- |
| `/rdplserver game coin`                                    | 0            | 抛一枚硬币。正面计为 1，反面计为 0                                                                         |
| `/rdplserver game die <sides>`                             | 0            | 掷一个 2 到 1000 面的骰子                                                                                  |
| `/rdplserver game die <name>`                              | 0            | 按权重掷一个[资源包骰子](08-game-modes.md#骰子与牌堆)                                                      |
| `/rdplserver game dice <roll>`                             | 0            | 掷最多 100 个骰子并求和，如 `2d6`、`d20` 或 `3d8-2`。每个骰子都会显示                                      |
| `/rdplserver game advantage [roll]`、`disadvantage [roll]` | 0            | 掷两次，取较大的总数或较小的总数。未指定时为 `1d20`                                                        |
| `/rdplserver game pick player`                             | 0            | 随机选一名在线玩家                                                                                         |
| `/rdplserver game pick team [team]`                        | 0            | 随机选一支计分板队伍，或所指定队伍的一名在线成员                                                           |
| `/rdplserver game deck draw <name>`                        | 0            | 从资源包牌堆的剩余牌中抽一张                                                                               |
| `/rdplserver game deck left <name>`                        | 0            | 牌堆还剩多少张牌                                                                                           |
| `/rdplserver game deck shuffle <name>`                     | 2            | 把所有牌放回                                                                                               |
| `/rdplserver game teamroll [roll]`                         | 0            | 发送者一方的每个人各掷一次，最高者胜，平局抽签决定。没有队伍时只有发送者自己掷                             |
| `/rdplserver game tiebreak [objective]`                    | 2            | 从某个目标并列第一的各方中抽出一方：指定的目标，否则是第一个带 `tiebreak` 的计分目标，再否则是第一个       |
| `/rdplserver game board list`                              | 0            | 世界中的每副棋盘，及其游戏、位置和状态                                                                     |
| `/rdplserver game board start <game> <board> [x y z]`      | 2            | 在发送者所站的位置或给定的位置摆出一副棋盘，并摆好棋子                                                     |
| `/rdplserver game board end <board>`                       | 2            | 移除一副棋盘及其棋子                                                                                       |
| `/rdplserver game board show <board>`                      | 0            | 以字母逐行显示局面，以及每一方的执掌者、其用时和轮到谁走                                                   |
| `/rdplserver game board move <board> <from> <to> [piece]`  | 0            | 按格子名称走子，例如 `e2 e4`，并给出升变成的棋子                                                           |
| `/rdplserver game board resign <board>`                    | 0            | 认输                                                                                                       |
| `/rdplserver game board draw <board>`                      | 0            | 提出和棋，或接受对方的提议                                                                                 |
| `/rdplserver game board takeback <board>`                  | 0            | 请求撤回上一步，或同意对方的请求                                                                           |
| `/rdplserver game board ai <board> <side> <level>`         | 2            | 让电脑以 1 到 4 级执掌一方，或用 0 交还                                                                    |
| `/rdplserver game <roll> store <objective>`                | 与该掷骰相同 | 把该次掷骰的数值写入发送者在该计分项上自己的分数                                                           |
| `/rdplserver game <roll> audience <who>`                   | 与该掷骰相同 | 为该次掷骰覆盖资源包的默认受众，说明见表格下方                                                             |
| `/rdplserver game last [count]`                            | 0            | 最近的掷骰，最新的在前：10 次，或给定的次数，最多 50                                                       |
| `/rdplserver ender <player> list`                          | 3            | 列出该玩家[末影箱](03-blocks-and-items-1.md#容器)中的槽位，无论其是否在线                                  |
| `/rdplserver ender <player> give`                          | 3            | 将主手中的物品堆放入该玩家的末影箱，先与相同的堆叠合并，若没有空间则会说明这一点                           |
| `/rdplserver ender <player> take <slot>`                   | 3            | 将该槽位（从 1 开始计数）中的堆叠移入你的物品栏；放不下的部分留在槽位中                                    |
| `/rdplserver ender <player> clear [slot]`                  | 3            | 清空该槽位；不指定槽位时清空整个末影箱                                                                     |
| `/rdplserver game pass`                                    | 0            | 当计分文件设置了轮流行动时，提前结束发送者所在阵营的行动。从命令方块或控制台执行时，结束当前正在行动的阵营 |

任何掷骰都可以以 `store <objective>` 结尾，把结果数字写入发送者自己在该目标中的分数；也可以以 `audience <who>` 结尾，取代资源包的默认值：`self`、`team`（发送者一方，没有队伍时只有发送者）、`all`、`radius <格数>`（同一世界中该距离内的玩家）或 `silent`，后者只写日志。`/rdpl game` 会转交给它。

### 谁可以使用 goto

*命令*

**开放 `goto`。** `/rdplserver` 的每个部分都需要管理员，即等级 3，唯独 `intro`、`team` 和 `round` 例外，任何玩家都可以运行它们，与 1.12.2 一致；`game` 的各部分则有[各自的等级](#谁可以使用-game)。三种 `goto` 形式是资源包可以决定的唯一一项：每一种都带有自己的权限等级，资源包可以将其调低，与另外两种以及命令的其余部分互不影响。想让玩家使用 `reset` 的资源包，可以把它放在命令方块或函数里，那样它以等级 3 运行。

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "gotoLevel": 3,
    "gotoNextLevel": 2,
    "gotoBackLevel": 3,
    "gotoPlaceLevels": ["Crypt=2", "Stronghold=0", "Mansion=4"],
    "locateLevel": 3
  }
}
```

`locateLevel` 位于同一设置组，决定谁可以执行原版的 `/locate`。默认值 `2` 就是原版的等级，因此在资源包设置它之前不会有任何变化。`0` 让任何玩家都能执行，`3` 只留给管理员，`4` 则限定为 4 级管理员。

| 设置              | 它管辖什么                         |
| ----------------- | ---------------------------------- |
| `locateLevel`     | 原版的 `/locate`                   |
| `gotoLevel`       | `goto <structure>`                 |
| `gotoNextLevel`   | `goto <structure> next`            |
| `gotoBackLevel`   | `goto <structure> back`            |
| `gotoPlaceLevels` | 某一个指名的地点，三种形式全部适用 |

该值是发送者所需的权限等级。默认为 `3`（管理员）。`2` 还允许命令方块，因此资源包可以把跳转放在按钮或压力板上，而不必暴露 `/rdplserver` 的其余部分。`0` 向任何玩家开放。这三项设置彼此独立：例如，让 `next` 对命令方块开放以便进行村庄游览，而 `back` 仍仅限管理员。低于 0 的值按 0 计，高于 4 的按 4 计，并且无论设置如何，管理员总会被提供 `goto` 本身。

`gotoPlaceLevels` 针对单个地点覆盖这三项设置，写成 `name=level` 条目，如上面的示例。name 就是你在 `goto` 之后输入的内容：`village` 或 `mansion` 这类原版名称，或在 `imprint` 条目上用 `locateAs` 注册的名称。匹配时忽略大小写。等级 `4` 高于管理员，会对所有人关闭该地点，这是在 `goto` 其余部分开放的同时隐藏某一个地点的办法。传送通道不是 `goto` 的地点：传送通道之间的传送遵循传送通道自身的键，`gotoPlaceLevels` 对其不适用。

一个条目为该地点的全部三种形式设定同一个等级。未列出的地点回退到上面的三项设置，而未注册的名称永远不会匹配。Tab 补全遵循同样的规则，因此在 `goto` 之后，发送者只会看到自己实际可以被带去的地点。

这些设置位于 `commands` 分组中，因此配置中的 `control.commands` 决定资源包是否可以设置它们，那里设为 `off` 则无论资源包如何请求，一切都保持为管理员级别。

### 谁可以使用 game

*命令*

`game` 的每个部分都有自己的等级：每种掷骰为 0，`deck shuffle`、`tiebreak`、`board start`、`board end` 和 `board ai` 为 2。`gameLevels` 以 `part=level` 条目更改其中任意一个，部分即 `game` 之后的内容。

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "gameLevels": ["coin=0", "deck draw=0", "deck shuffle=3", "tiebreak=4"]
  }
}
```

| 设置         | 它管辖什么                                                                                                                                                                                              |
| ------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `gameLevels` | `game` 的一个部分：`coin`、`die`、`dice`、`advantage`、`disadvantage`、`pick`、`deck draw`、`deck shuffle`、`deck left`、`teamroll`、`tiebreak`、`last`、`pass`，或 `board` 加其动作，例如 `board move` |

等级刻度与 `goto` 相同，`4` 会对所有人关闭某个部分。Tab 补全只提供发送者可以使用的部分。`gameLevels` 与 `goto` 的设置一起位于 `commands` 组中。

### 资源包命令

*命令*

`<namespace>/commands/*.json`

文件名可自行选择，多个文件会叠加。每个文件添加一条斜杠命令，`permission` 允许的任何人都可以输入。该命令带有类型化参数，使用时运行一个函数。函数以输入命令的玩家身份运行，其中的命令使用权限等级 2 且不输出聊天信息；若命令来自控制台或命令方块，则以服务器身份运行。命令在服务器注册命令时添加。

```json
{
  "name": "giveruby",
  "permission": 2,
  "args": [
    { "name": "who", "type": "player", "optional": true },
    { "name": "count", "type": "int", "optional": true, "default": "1" },
    { "name": "note", "type": "text", "optional": true }
  ],
  "runs": "mypack:giveruby"
}
```

以及函数 `mypack/functions/giveruby.mcfunction`：

```
$give $(who) mypack:ruby $(count)
$say Gave $(count) ruby to $(who): $(note)
```

| 键                | 必需                                | 值                   | 默认值   | 作用                                                                                                                           |
| ----------------- | ----------------------------------- | -------------------- | -------- | ------------------------------------------------------------------------------------------------------------------------------ |
| `name`            | 否                                  | 文本                 | 文件名   | 斜杠后输入的词，只能包含小写字母、数字和下划线。其他内容会记入日志，并忽略该文件。与其他命令已用的名称重复时同样忽略           |
| `runs`            | `runs`、`script`、`scriptFile` 之一 | 函数 ID              | 无       | 要运行的函数。三者都没有的文件会被忽略，日志中会说明。提供该函数的资源包不存在时，每次使用该命令都会记入日志                   |
| `permission`      | 否                                  | 整数 `0` 至 `4`      | `2`      | 所需的权限等级。`0` 允许所有玩家使用，`2` 同时允许命令方块使用，`3` 为管理员。超出 `0` 至 `4` 范围的数字会记入日志，并改用 `2` |
| `args`            | 否                                  | 对象列表             | 无       | 参数，按输入的顺序排列。见下文                                                                                                 |
| `requires`        | 否                                  | 模组 id 列表         | 无       | 除非每一个都已加载，否则跳过该文件。`config:` 和 `file:` 条目的作用与其他任何地方相同                                          |
| `script`          | `runs`、`script`、`scriptFile` 之一 | 文本                 | 无       | 代替函数运行的内联 JavaScript。                                                                                                |
| `scriptFile`      | `runs`、`script`、`scriptFile` 之一 | 路径                 | 无       | `scripts/` 下同一命名空间中以 `.js` 结尾的路径。                                                                               |
| `side`            | 否                                  | `server` 或 `client` | `server` | `client` 会创建一个在玩家自己的游戏中运行的命令，见下文                                                                        |
| `show`、`hide`    | 否                                  | HUD 文件 id 列表     | 无       | 仅限 `side` 为 `client`：要显示或隐藏的 HUD 元素                                                                               |
| `sound`           | 否                                  | 声音事件 id          | 无       | 仅限 `side` 为 `client`：要播放的声音                                                                                          |
| `volume`、`pitch` | 否                                  | 数字                 | `1.0`    | 仅限 `side` 为 `client`：声音的播放方式                                                                                        |

命令文件必须恰好包含 `runs`、`script` 和 `scriptFile` 中的一项，但带有 `show`、`hide` 或 `sound` 的客户端命令除外，它不需要其中任何一项。三者都没有的文件会被忽略，同时包含多项的文件也会被忽略，日志会注明。脚本命令会将每个参数作为同名变量提供：`int` 为整数，`number` 为小数，其余为文本；参数未填写或不是数字时为空。参数不得命名为 `rdpl` 或 `sender`，因为脚本同样会获得这两个变量。`sender.reply(text)` 回复使用该命令的人，`sender.getName()` 为其名字，`sender.isPlayer()` 表示其是否为玩家，`sender.player()` 为该玩家，否则为空。脚本失败、无法编译或超过运行时限时，命令会回复 `The command /<name> failed; the server log names the script`，且该脚本不会因此被关闭。

```json
{
  "name": "greet",
  "permission": 0,
  "args": [{ "name": "who", "type": "player", "optional": true }],
  "scriptFile": "scripts/greet.js"
}
```

```js
sender.reply("Hello " + who);
```

每个参数：

| 键         | 必需 | 值                                          | 默认值   | 作用                                                                                                                                                                                                                        |
| ---------- | ---- | ------------------------------------------- | -------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`     | 是   | 文本                                        |          | 函数使用的名称，即 `$(name)`，只能包含小写字母、数字和下划线。没有可用名称的参数，或与另一参数同名的参数，会记入日志并被略去                                                                                                |
| `type`     | 否   | `player`、`int`、`number`、`string`、`text` | `string` | `player` 为在线玩家的名字，支持 Tab 补全。`int` 为整数，`number` 为任意数字，`string` 为一个词。`text` 为该行的其余部分（包括空格），只能作为最后一个参数，否则记入日志并改为 `string`。未知类型会记入日志，并使用 `string` |
| `optional` | 否   | 布尔值                                      | `false`  | `true`：玩家可以不填。写在可选参数之后的必需参数会记入日志，并同样改为可选                                                                                                                                                  |
| `default`  | 否   | 文本                                        | 空       | 可选参数未填时函数获得的值。未填的 `player` 参数为输入命令的玩家；控制台则显示错误的用法信息，并忽略 `default`                                                                                                              |

输入的参数过少，或最后一个参数不是 `text` 而输入过多时，会显示用法行，例如 `/giveruby [who] [count] [note]`，必需参数用尖括号括起，可选参数用方括号括起。以 `@` 开头，或包含 `{ } " \` 之一、或换行符的 `string` 或 `text` 值会被拒绝并显示用法行，因此玩家无法借此把选择器或额外的命令文本夹带进函数。`number` 以纯数字的形式传入。参数是真正的命令参数，因此玩家在输入时即可看到它们，不合适的值会在函数运行前被拒绝。函数以宏的形式接收这些参数：使用参数的每一行都要以 `$` 开头，例如 `$say Welcome $(who)`，`$(who)` 会被替换为对应的值。没有 `$` 的行按原样运行，`$(name)` 保持原样。参数代入后无法解析的函数会记录日志，且不运行任何内容。

客户端命令在玩家自己的游戏中运行，因此任何人都可以使用，`permission` 不对其做限制。它不能使用 `runs`。与服务器命令同名的客户端命令在重新加载后会从 Tab 补全中消失，直到服务器重新发送其命令为止。

```json
{ "name": "bars", "side": "client", "hide": ["mypack:mana"], "sound": "minecraft:block.note_block.pling" }
```

带有脚本时，脚本先运行，运行于客户端的脚本对象 `rdpl` 中，并提供 `player` 和参数，因此可以使用 `rdpl.chat(text)`、`rdpl.stage(tag)`、`rdpl.season()` 和 `rdpl.weight()`。结果为 `"cancel"` 时，跳过该文件的 `show`、`hide` 和 `sound`。服务器命令若使用了 `show`、`hide`、`sound`、`volume` 或 `pitch` 中的任何一项，会被记入日志并忽略。在 `vanillaClients` 下没有客户端命令。

### 命令守卫

*命令*

`<namespace>/command_guards/*.json`

文件名由你自定，只读取该文件夹，多个文件会叠加。守卫会在某个条件成立时阻止玩家使用某个命令，无论该命令来自游戏还是其他模组。启动时读取一次，`/rdplserver reload` 时会再次读取。

```json
{
  "guard": "home",
  "unless": { "advancement": "mypack:first_camp" },
  "message": "Build a camp before you use /home"
}
```

| 键        | 必需 | 值           | 默认值             | 作用                                                                                                                                                     |
| --------- | ---- | ------------ | ------------------ | -------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `guard`   | 是   | 命令名       |                    | 要阻止的命令，不带斜杠，例如 `home` 或 `tp`。该命令的别名同样生效。没有名称的文件会被忽略。`rdpl` 和 `rdplserver` 不能设置守卫，该文件会被忽略并记入日志 |
| `when`    | 否   | 对象         | 始终               | 仅当这些条件成立时，守卫才阻止该命令。与卡片的[时机](08-game-modes.md#时机)使用相同的键                                                                  |
| `unless`  | 否   | 对象         | 无                 | 仅当这些条件成立时，守卫才放行该命令，否则阻止。与 `when` 使用相同的键                                                                                   |
| `message` | 否   | 语言键或文本 | 原版的未知命令文本 | 显示给被阻止玩家的红色文字。不含空格且包含点号的文本会被当作语言键读取，其他内容按原样显示                                                               |

当 `when` 成立或未设置，且 `unless` 不成立或未设置时，命令会被阻止。两者都没有的文件会对所有人阻止该命令，并在日志中发出警告。空的 `when` 或 `unless` 会记入日志并被忽略。守卫只作用于玩家：控制台和命令方块永远不会被阻止，日志会记录每次阻止对应的文件、命令和玩家。第一个阻止命令的守卫才会显示消息。对于 `unless`，应填写玩家使用该命令必须满足的条件；对于 `when`，应填写命令被关闭时的条件。

## 须知

*参考*

- KubeJS 和 CraftTweaker 在 RDPL 之后运行，因此它们的改动仍然优先。
- 配方、战利品表、进度和函数在这里都是游戏自己的数据文件，所以 `/reload` 会采纳对其的编辑，而 `/rdpl reload` 会采纳新文件。配方替换和合成规则随配方一同读取，因此 `/reload` 也会采纳对它们的修改。
- 当两个资源包对同一事物使用相同名称时，最后一个资源包胜出，日志会写着 `<kind> '<name>' from <later> replaces the one from <earlier>, the last pack wins`。
- 取消事件的 `mod_event` 或 `hook` 脚本条目会阻止其后的条目运行，与其他所有脚本事件一样。`stopOnCancel` 位于 `scripts` 配置类别中：`false` 会运行全部条目，并在其中任一条目取消时才取消。
- 已经生成的结构会一直保持加载，直到你离开世界。
- 文件名的大小写很重要。如果你的文件大小写与游戏所请求的不一致，RDPL 仍会加载它，但会发出警告，因为在 Linux 上它根本找不到。
- 在 `rdploader` 中放入 `pack.png` 可为资源包设置图标。没有它则显示 RDPL 的图标。
- 可以用 `config/resourcedatapackloader-common.toml` 中的 `rootDirectory` 选项移动或重命名该文件夹。绝对路径同样可用，且需要重启。
- 指向某个完整原版模型的模型也会继承原版的纹理。`cube_all` 和 `cross` 这类父模型从指向它们的模型获取纹理，没有问题。
- 只要 `tweaks` 类别中的 `privacy` 为 `true`（默认即为 `true`），游戏的遥测就是关闭的：不发送也不记录任何遥测事件。当 `privacy` 为 `false` 时，游戏会照常发送遥测。
- 加入未强制安全聊天的服务器时，安全聊天警告提示默认经由 `hiddenToasts` 隐藏，因此不会显示任何内容。其 id `unsecure_server_warning` 会在服务器列表到达之前出现，所以由每位玩家自己的 `hiddenToasts` 设置决定它。
- 更改后的资源包选项由其所更改的世界记住；当更改使世界所持有的内容变为未注册时，世界会在再次打开之前备份到游戏的 `backups` 文件夹，若备份失败则保持关闭。

## 出现问题时

*参考*

**请先查看 `logs/rdpl.log`。** RDPL 所做的一切都记录在那里，而不是主日志。进度、战利品表、配方、函数、结构和每一项内容都会连同其来源资源包一并记录，任何格式错误的内容都会连同原因一起记录。

**错误会报告给管理员。** 当资源包在加载或运行时引发错误（文件无法解析、脚本运行失败、配方或战利品表格式有误），每位在线的管理员（权限等级 2 或更高）都会收到一条聊天消息："<pack> 出现错误，详情请查看 rdpl.log"。离线的管理员会在下次登录时收到。每个资源包在每次重载时只报告一次，同样的消息也会在服务器启动后不久写入 `logs/latest.log`。消息说明该查看哪个资源包，`rdpl.log` 则说明具体的错误是什么。

**纹理和其他资源则不同。** 它们被请求得太频繁，无法逐个写入日志，因此改由 `/rdpl unused` 列出你的资源包中尚无任何东西请求过的文件。请在游戏加载完毕后运行它。路径正确的文件一定会被请求，所以列出的内容通常是拼写错误，但请记住有些文件只在需要时才加载，例如你所玩语言之外的其他语言。

**内部没有 `assets` 或 `data` 目录的 zip 会被跳过，** `rdploader` 中的任何文件夹也一样，日志会说明这一点。顶层是一个把它们包起来的文件夹的 zip，同样会被跳过。

**`/rdpl which minecraft:textures/block/stone.png`** 会准确告诉你是哪个资源包在提供某个文件，以及它遮蔽了什么。

**为 1.12.2 编写的资源包会通过前向移植来读取。** 参见 [为 1.12.2 编写的资源包](02-how-packs-work.md#为-1122-编写的资源包)；日志会指明它移动、略去或无法延续的每一个文件。

## 额外功能：原版调整

*参考*

对原版行为的小幅调整，各自在 `tweaks` 配置类别中开关。

| 选项                   | 默认值  | 作用                                                                                                                      |
| ---------------------- | ------- | ------------------------------------------------------------------------------------------------------------------------- |
| `promptLeafDecay`      | `true`  | `true`：失去树木的树叶会在一秒内凋落，而不是等待随机刻。`false`：树叶等待随机刻，与原版一致                               |
| `lenientPaths`         | `true`  | `true`：可以在方块下方制作土径，并且在其上方放置方块时土径仍会保留。`false`：在其上方放置方块时土径会变回泥土，与原版一致 |
| `unbreakableSpawners`  | `false` | `true`：刷怪笼无法被挖掘或炸毁。创造模式仍可将其移除。需要重启。`false`：刷怪笼可以被挖掘和炸毁，与原版一致               |
| `experimentalWarning`  | `false` | `true`：在创建或打开世界时显示游戏的实验性设置警告。`false`：该警告按你已点击继续来处理                                   |
| `privacy`              | `true`  | `true`：关闭游戏的遥测；参见 [须知](#须知)。`false`：遥测保持游戏原有设置                                                 |
| `hideRecipeBookButton` | `false` | `true`：从物品栏和工作台界面移除配方书按钮，并让面板在这些界面中保持关闭。`false`：按钮和面板保持游戏原样                 |
| `darkSplash`           | `true`  | `true`：带有资源包加载器徽标的深色加载界面；游戏的“单色徽标”选项会在下次启动时设为 `true`。`false`：加载界面为游戏自带的  |

另有四项位于 `content` 类别而不是 `tweaks`：

| 选项                         | 默认值 | 作用                                                                                                               |
| ---------------------------- | ------ | ------------------------------------------------------------------------------------------------------------------ |
| `cactusMaxHeight`            | `3`    | 原版仙人掌能长多高                                                                                                 |
| `caneMaxHeight`              | `3`    | 原版甘蔗能长多高                                                                                                   |
| `fluidRules`                 | `true` | `true`：读取 `fluid_rules/*.json`，为原版水和岩浆附加反应。`false`：不读取这些文件，也不为原版水或岩浆附加任何反应 |
| `fluidReactionsPerChunk`     | `16`   | 一个区块每个刻可消耗的反应点数。方块改变消耗 1，函数消耗 4，爆炸消耗 16                                            |
| `fluidReactionsPerDimension` | `256`  | 一个维度每个刻可消耗的反应点数，由其所有区块共享                                                                   |
| `fluidWatched`               | `4096` | 每个维度最多监视的流体接触数，用于被预算推迟的反应，或设置为按间隔重新检查的反应                                   |
| `shovelPaths`                | `true` | `true`：铲子把标记为 `behavesAs` path 的方块变成土径，潜行则将其还原。`false`：铲子不制作土径                      |
| `hoeTilling`                 | `true` | `true`：锄头耕地标记为 `behavesAs` till 的方块。`false`：锄头不耕地                                                |

**这些都不会影响资源包。** 这些选项只改变 Minecraft 自己的仙人掌、甘蔗、树叶和土径。你的资源包以 `"type": "cane"` 定义的方块带有自己的 `growth` 部分，会长到你给定的任何高度，无论还安装了什么。

### 不可破坏的刷怪笼

*额外功能：原版调整*

`unbreakableSpawners` 让刷怪笼方块拥有基岩的数值：不可破坏的硬度和没有任何东西能扛过的爆炸抗性。无论镐子多好，玩家都无法挖掘它，苦力怕、TNT，以及会 `explodes` 的资源包实体也都无法将其摧毁。创造模式仍可将其移除，就像仍可移除基岩一样，因此资源包作者永远不会被锁在自己的建筑之外。它需要重启，因为方块的数值是在其注册时设定的。

**它针对的是方块，而不是刷怪笼。** 没有针对单个刷怪笼的开关。该选项更改的是 `minecraft:spawner` 本身，因此会一次性影响世界中的每一个刷怪笼：放置刷怪笼的原版结构、模组放置的任何一个，以及你自己的资源包放置的任何一个。你的某个 `.nbt` 模板中的刷怪笼，由 `imprint` 条目放置，就是一个自带方块实体的普通刷怪笼方块，因此只要 `unbreakableSpawners` 为 `true`，它就受到保护。

## 未延续的键

*参考*

1.12.2 资源包可以写、但本版本不读取的内容，以及原因。写了这些键的资源包仍会加载；这些键不起作用。标有 *尚未延续* 的行是在该部分移植之后才加入 1.12.2 的，仍有待延续。其余各行在此引擎上都无法或无须延续。标有 *自 26.3 起* 的行是 26.3 资源包可以写、但旧格式无法容纳的内容，标有 *至 26.3 为止* 的行是旧版资源包可以写、但 26.3 无法容纳的内容，标有 *自 26.4.1 起* 的行是 26.4.1 资源包可以写、但 26.3 及更早的格式无法容纳的内容，标有 *至 26.4.1 为止* 的行是旧版资源包可以写、但 26.4.1 无法容纳的内容；日志会在每一项被丢弃时指明。本表会随各条线的推进而保持更新。

`<namespace>/blocks/*.json`

```json
{
  "type": "basic",
  "meta": 0,
  "oreDict": "oreRuby",
  "modelMeta": 0,
  "variants": { "ruby_ore": { "hardness": 3.0 } }
}
```

`<namespace>/biomes/*.json`

```json
{
  "id": 5,
  "baseHeight": 0.2,
  "heightVariation": 0.1
}
```

`<namespace>/dimensions/*.json`

```json
{
  "id": 7,
  "suffix": "_ruby",
  "keepLoaded": true
}
```

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "rubicWorld": true,
    "rubicHeightLimit": 512,
    "regionCacheLimit": 64,
    "deepRavines": true,
    "oreVeins": true,
    "readCofhWorldFiles": true,
    "loadingScreenPercent": true,
    "disableOptimizations": true,
    "fixTinkersModelErrors": true,
    "modernChestPlacement": false
  }
}
```

`<namespace>/entities/*.json`

```json
{
  "entity": "minecraft:cow",
  "galacticraft": true
}
```

`<namespace>/overrides/<target>/<name>.json`

```json
{
  "harvestTool": "shears"
}
```

`<namespace>/villagers/*.json`

```json
{
  "careers": ["farmer"]
}
```

`<namespace>/trades/*.json`

```json
{
  "trades": [
    { "profession": "minecraft:farmer", "career": "farmer", "buy": { "item": "minecraft:wheat" }, "sell": { "item": "minecraft:emerald" } }
  ]
}
```

`<namespace>/gamerules/*.json`

```json
{
  "minecraft:overworld": { "gameLoopFunction": "mypack:tick" }
}
```

`<namespace>/biomes/*.json`

```json
{
  "placement": { "villageSpawn": true }
}
```

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "oreDictionary": true,
    "disableOverrides": false,
    "tolerateMissingInAdvancements": true,
    "terrainWorldTypes": ["default"],
    "terrainWorldTypesAreBlacklist": false,
    "pregenKeepLoaded": true,
    "pregenPauseAbove": 90,
    "pregenMillisPerRound": 50,
    "pregenRelightSays": "Relighting",
    "hurryWritesAbove": 100,
    "rubicWorldDimensions": ["minecraft:overworld"],
    "rubicWorldDimensionsAreBlacklist": false,
    "verticalCubeLoadDistance": 8,
    "cubeGCInterval": 20,
    "cubeGenMillisPerRound": 20,
    "cubesSentPerTick": 25
  }
}
```

| 键                                                                                                                                                                  | 位置                                                                                          | 原因                                                                                                                                                                                                                                   |
| ------------------------------------------------------------------------------------------------------------------------------------------------------------------- | --------------------------------------------------------------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `meta`                                                                                                                                                              | 方块、物品、世界生成、方块掉落物                                                              | 自“扁平化”以来 id 不再带有元数据。移植时会让每个 `name:meta` 经过游戏的数据修复器，并丢弃该键                                                                                                                                          |
| `oreDict`                                                                                                                                                           | 方块、物品、熔炉、燃料、实体存储过滤器                                                        | 矿物词典已不复存在。移植时会把它转换为约定标签上的 `tags`，燃料或存储过滤器条目中的则转换为 `tag`                                                                                                                                      |
| `galacticraft`                                                                                                                                                      | 实体变种                                                                                      | 本版本没有 Galacticraft，因此变种没有火箭等级、燃料箱、货物或有效载荷可供设置                                                                                                                                                          |
| `oreDictionary`                                                                                                                                                     | 设置                                                                                          | 矿物词典已不复存在，因此没有可关闭的矿物词典文件。标签承担了它的工作，移植时会根据资源包的 `oreDict` 写出这些标签                                                                                                                      |
| `modelMeta`                                                                                                                                                         | 方块                                                                                          | 模型按变种生成，因此没有可用于映射它们的元数据                                                                                                                                                                                         |
| `disableOverrides`、`tolerateMissingInAdvancements`                                                                                                                 | 设置                                                                                          | 数据包通过在同一名称下提供一个配方或进度来替换原版的配方或进度                                                                                                                                                                         |
| `#CONSTANT` 物品名称                                                                                                                                                | 配方                                                                                          | 配方常量存在于 1.12.2 模组的 `_constants.json` 中，没有资源包携带它，本版本也没有任何模组带有它。请写出该常量所代表的物品或标签                                                                                                        |
| `harvestTool` 为 `pickaxe`、`axe`、`shovel`、`hoe` 和 `sword` 之外的值                                                                                              | 属性覆盖                                                                                      | 这里的工具通过方块标签挖掘，而只有这五种有标签。1.12.2 模组自创的工具类别没有标签可写，因此该方块的工具保持不变，并且日志会说明                                                                                                        |
| `careers`                                                                                                                                                           | 村民                                                                                          | 自 1.14 起就没有职业分支了，因此每个职业分支都变成一个独立的村民文件                                                                                                                                                                   |
| `career`                                                                                                                                                            | 交易、实体                                                                                    | 没有职业分支；请直接写出职业本身。指明了原版 1.12.2 职业及其职业分支的交易，会转到该职业分支所变成的职业                                                                                                                               |
| `gameLoopFunction`                                                                                                                                                  | 游戏规则                                                                                      | 该游戏规则已不存在；`#minecraft:tick` 函数标签会每刻运行一个函数，移植时会写出一个                                                                                                                                                     |
| `id`                                                                                                                                                                | 生物群系、维度                                                                                | 生物群系和维度以其资源位置识别，绝不用数字                                                                                                                                                                                             |
| `suffix`、`keepLoaded`                                                                                                                                              | 维度                                                                                          | 存档文件夹跟随维度的名称。只有主世界有出生点区块，因此必须保持加载的维度要使用 `forceload`                                                                                                                                             |
| `baseHeight`、`heightVariation`                                                                                                                                     | 生物群系                                                                                      | 地形高度属于噪声设置，而不属于生物群系                                                                                                                                                                                                 |
| `placement.villageSpawn`                                                                                                                                            | 生物群系                                                                                      | 村民随村庄结构本身一同生成                                                                                                                                                                                                             |
| `rubicWorld`、`rubicWorldDimensions`、`rubicWorldDimensionsAreBlacklist`、`verticalCubeLoadDistance`、`cubeGCInterval`、`cubeGenMillisPerRound`、`cubesSentPerTick` | Rubic 世界                                                                                    | Rubic 世界是 1.12.2 中突破 256 格世界的办法。在这里，维度的 `minHeight` 和 `maxHeight` 决定其大小，由区块系统对其进行流式加载                                                                                                          |
| `rubicHeightLimit`                                                                                                                                                  | Rubic 世界                                                                                    | Rubic 世界的高度上限随之而去；维度的 `minHeight` 和 `maxHeight` 改为决定其大小，没有单独的上限可供提高                                                                                                                                 |
| `regionCacheLimit`                                                                                                                                                  | Rubic 世界                                                                                    | 它对 Rubic 世界自身已打开的区域文件所做的缓存，随 Rubic 世界一同消失；这里的区块系统自行管理其文件                                                                                                                                     |
| `deepRavines`、`oreVeins`                                                                                                                                           | 深层世界                                                                                      | 引擎自身的地形已经延伸到 y 0 以下，并带有自己的峡谷和大型矿脉                                                                                                                                                                          |
| 自定义 `generatorOptions` 中编号大于 39 的 `fixedBiome`                                                                                                             | 设置                                                                                          | 它所指的生物群系，本版本无法映射                                                                                                                                                                                                       |
| `terrainWorldTypes`、`terrainWorldTypesAreBlacklist`                                                                                                                | 设置                                                                                          | 世界类型在这里就是世界预设，而世界模板会指定它自己的                                                                                                                                                                                   |
| 超平坦文本中的 `lake` 和 `dungeon`                                                                                                                                  | 设置、维度                                                                                    | 自 1.18 起游戏就没有水湖了，只有主世界的 waterLakeChance 能把它们带回来。平坦世界上的刷怪房随 `decoration` 而来，而不会单独出现                                                                                                        |
| 作为 `flat` 或 `void` 维度 `biomes` 来源的 `inherit`                                                                                                                | 维度                                                                                          | 平坦生成器只容纳一个生物群系，因此这样的维度采用其超平坦文本所指明的那一个，或平原                                                                                                                                                     |
| `flatBedrockDimensions` 或 `voidWorldDimensions` 中另一个模组在代码中创建的维度                                                                                     | 设置                                                                                          | 基岩和虚空会写入生成的世界预设、资源包自己的维度文件，以及对于其他模组在 `data/<命名空间>/dimension` 下的维度文件中定义的维度，为该文件生成的覆盖。其他模组在代码中创建的维度无法触及：RDPL 会记录一条带其名称的警告，并保持其地形不变 |
| 作为 `worldType` 的模组世界类型，或 `debug_all_block_states`                                                                                                        | 设置                                                                                          | 世界类型现在是世界预设，而塑造出的世界建立在游戏自己的默认、大型生物群系、放大或平坦噪声之上。调试世界没有可供塑造的地形                                                                                                               |
| `pregenKeepLoaded`、`pregenPauseAbove`、`pregenMillisPerRound`、`pregenRelightSays`、`hurryWritesAbove`                                                             | 预生成                                                                                        | 它们用于调节 1.12.2 的区块写入器和重新照明流程。这里的区块系统在造陆的同时完成光照，并按自己的节奏写入                                                                                                                                 |
| `readCofhWorldFiles`                                                                                                                                                | 设置                                                                                          | CoFH World 及其自有的文件格式在此引擎上并不存在。像 1.12.2 已经推荐的那样，把这些文件转译成资源包，仍然是通行之道                                                                                                                      |
| `villagePathLamp*` 中的 `name:meta`                                                                                                                                 | 村庄                                                                                          | id 不带元数据，因此灯方块要用方括号写出其状态，花括号中的方块数据仍可读取                                                                                                                                                              |
| 指明 `shears` 或模组工具类别的 `harvestTool`                                                                                                                        | 方块                                                                                          | 这里的工具读取的是方块标签而不是类别名称，因此没有任何东西响应类别名称。请在变种的 `tags` 下写出该模组工具自己的方块标签                                                                                                               |
| `creativeTab` 中另一个模组的标签页名称                                                                                                                              | 方块、物品、流体                                                                              | 标签页现在由其 id 识别，因此单纯的名称会被读作资源包自己的标签页。请用 id 指明该模组的标签页，例如 `modid:main`                                                                                                                        |
| `modernChestPlacement`                                                                                                                                              | 原版调整                                                                                      | 自 1.13 起游戏就是这样合并箱子的：仅当两个箱子朝向相同时，箱子才会与旁边的单个箱子相连，潜行则使其保持单个                                                                                                                             |
| `loadingScreenPercent`                                                                                                                                              | 设置                                                                                          | 游戏自己的世界加载界面已经显示出生点区域准备好了多少                                                                                                                                                                                   |
| `disableOptimizations`                                                                                                                                              | 设置                                                                                          | 它用于停用 1.12.2 的预生成和生成优化，这些优化是为那个引擎编写的，在这里没有对应之物                                                                                                                                                   |
| `fixTinkersModelErrors`                                                                                                                                             | 设置                                                                                          | 它用于压制 1.12.2 版本的 Tinkers' Construct 和 Construct's Armory 为每件工具、部件和盔甲写入日志的模型错误。该修复深入到那些版本之中，因此在这里无可作用                                                                               |
| `achievement.` 条件                                                                                                                                                 | 计分、函数                                                                                    | 成就变成了进度，而进度不保留可供计数的分数。`stat.` 条件会被读作它所变成的统计信息                                                                                                                                                     |
| `toggledownfall`、`stats`                                                                                                                                           | 函数                                                                                          | 这些命令已不存在。`weather` 指明要设置的天气，`execute store` 保存命令的结果                                                                                                                                                           |
| `gamerule gameLoopFunction`，以及资源包自创的游戏规则                                                                                                               | 函数                                                                                          | 存在哪些游戏规则由游戏决定。移植时会把游戏规则文件的 `gameLoopFunction` 转换为 `#minecraft:tick` 标签，但设置它的命令行会保留，留待你来移除                                                                                            |
| 数据值为 `-1` 或 `*`、现在变成了多个方块或物品的名称                                                                                                                | 函数：`clear`、`testforblock`、`execute ... detect`、`fill ... replace`、`clone ... filtered` | 现在一次检测只指向一个方块或物品。请写出所指的那一个，或使用 `#minecraft:wool` 之类的标签                                                                                                                                              |
| 写成 `name=value` 对、但并非该方块完整 1.12.2 状态的方块状态，以及另一个模组的方块或物品上的数据值                                                                  | 函数                                                                                          | 数据修复器只认识完整的 1.12.2 状态，而另一个模组的元数据没有可对应的扁平化名称                                                                                                                                                         |
| `footstep` 和 `take` 粒子、`locate Temple`、带多个目标的 `spreadplayers`                                                                                            | 函数                                                                                          | 这些粒子已不存在，神殿现在是四种结构，而 `spreadplayers` 只接受一个目标参数                                                                                                                                                            |
| `debug_functions`                                                                                                                                                   | 噪声设置，*自 26.3 起*                                                                        | 26.2 及更早版本没有调试密度函数，因此该列表会被丢弃                                                                                                                                                                                    |
| `aquifers` 中的 `exclusion` 和 `surface_level`                                                                                                                      | 噪声设置，*自 26.3 起*                                                                        | 26.2 及更早版本把两者都内置了，因此资源包自己的会被丢弃                                                                                                                                                                                |
| 指明了 `noise_router` 气候轴之外任何内容的 `spawn_target` 条目                                                                                                      | 噪声设置，*自 26.3 起*                                                                        | 较早的出生目标只涵盖五个气候轴，因此该条目会被丢弃                                                                                                                                                                                     |
| 通过 `material_rule` 放置的矿脉                                                                                                                                     | 噪声设置，*自 26.3 起*                                                                        | 26.2 无法通过材料规则放置矿脉，因此它们会被丢弃                                                                                                                                                                                        |
| 洞穴雕刻器自己的 `count`、`thickness`、`weird_thickness_bias` 或 `start_vertical_radius_multiplier`                                                                 | 雕刻器，*自 26.3 起*                                                                          | 26.2 无法设置它们，因此使用原版主世界或下界的洞穴形状                                                                                                                                                                                  |
| 作为修饰器的 `creature_world_gen_spawn_probability`，以及追加到其维度值上的属性                                                                                     | 生物群系，*自 26.3 起*                                                                        | 26.2 只接受普通数值：保留默认生成几率，并且生物群系自己的值会取代维度的值                                                                                                                                                              |
| 不相同的 x 和 z 偏移，以及设为 false 的 `normalize`                                                                                                                 | 放置特征、噪声，*自 26.3 起*                                                                  | 26.2 以同一个量扩散两个轴，因此两者都使用 x 偏移，并且总是对噪声进行归一化                                                                                                                                                             |
| 26.2 没有的特征类型，或由 26.2 没有的方块构建的 26.3 特征                                                                                                           | 特征、生物群系，*自 26.3 起*                                                                  | 这样的特征不放置任何东西，而生物群系会略去没有 26.2 对应物的 26.3 放置特征                                                                                                                                                             |
| `straw_bed_rule`，以及床规则中的 `destroy_on_leave`                                                                                                                 | 环境属性，*自 26.3 起*                                                                        | 26.2 两种规则都没有，因此两者都会被丢弃                                                                                                                                                                                                |
| 陶罐装饰物中带数量或组件的物品                                                                                                                                      | 数据文件、函数，*自 26.3 起*                                                                  | 26.2 读取的是普通物品，因此数量和组件会被丢弃                                                                                                                                                                                          |
| `compute`、`posteffect`、`item fill`、`item override` 和 `execute if slots`，以及 `swing` 的动画                                                                    | 函数，*自 26.3 起*                                                                            | 26.2 没有这些命令，因此该行会被丢弃；`swing` 行会保留并作普通挥动                                                                                                                                                                      |
| 不是 `up` 的 `shade_direction_override`，以及 `trim_overrides`                                                                                                      | 模型、装备资产，*自 26.3 起*                                                                  | 26.2 对这样的元素按常规着色，并从纹饰材料的 `override_armor_assets` 读取各装备的纹饰调色板                                                                                                                                             |
| 酿造出的物品上的组件，以及用于酿造的物品标签或列表                                                                                                                  | 酿造配方，*自 26.3 起*                                                                        | 26.2 的酿造配方两者都无法指明：组件会被丢弃，而从标签或列表酿造的配方则整条丢弃                                                                                                                                                        |
| 实体装备谓词中的 `saddle`                                                                                                                                           | 谓词、进度，*自 26.4.1 起*                                                                    | 26.3 没有鞍座槽位的测试，因此该键会被丢弃，并且日志会指明文件                                                                                                                                                                          |
| `minecraft:tooltip_display` 中设为 false 的 `split_lines`                                                                                                           | 物品组件，*自 26.4.1 起*                                                                      | 26.3 总是拆分行，因此该键会被丢弃，日志会指明它                                                                                                                                                                                        |
| 方块谓词 `minecraft:matching_fluids` 中指明流体状态时的 `state`                                                                                                     | 放置特征、谓词，*自 26.4.1 起*                                                                | 26.3 只匹配流体本身，因此状态会被丢弃，日志会指明它                                                                                                                                                                                    |
| `from_coordinate` 或 `to_coordinate` 为锚点对象而非普通数字的 `minecraft:gradient`                                                                                  | 密度函数，*自 26.4.1 起*                                                                      | 26.3 只读取数字，因此锚点会按主世界边界解析（最低方块 -64，高 384，海平面 63），日志会指明文件和锚点                                                                                                                                   |
| `minecraft:straight_trunk_placer` 中不为 1 的 `trunk_width`                                                                                                         | 特征，*自 26.4.1 起*                                                                          | 26.3 的树干始终宽一格，因此该键会被丢弃，日志会指明它                                                                                                                                                                                  |
| 单一、特征或列表池元素中的 `corner_constraint`                                                                                                                      | 拼图池，*自 26.4.1 起*                                                                        | 26.3 没有拐角约束，因此该键会被丢弃，日志会指明它                                                                                                                                                                                      |
| 爆炸效果中省略的粒子或声音、声音变体中省略的声音，以及硫磺立方体的 `hit_sound` 或 `push_sound`                                                                      | 附魔、生物声音变体，*自 26.4.1 起*                                                            | 26.3 需要它们被写明：缺失的爆炸粒子会变为原版爆炸粒子，缺失的声音则无声，日志会逐一指明                                                                                                                                                |
| `minecraft:dispense_behavior` 组件，以及 `block_sound_set/` 和 `dispense_behavior/` 数据文件夹                                                                      | 物品组件、数据文件，*自 26.4.1 起*                                                            | 26.3 没有它们，因此组件会被丢弃，日志会逐一指明文件夹；这些文件夹保留在资源包中，26.3 从不读取它们                                                                                                                                     |
| `base_block` 不是滴水石的 `minecraft:large_speleothem`、`minecraft:speleothem_cluster` 中并非默认值的 `placement_options`，以及 `minecraft:crevasse`                | 特征，*自 26.4.1 起*                                                                          | 26.3 只构建滴水石和默认值，多出的部分会被丢弃；裂隙特征会变为一个不放置任何东西的特征，日志会逐一指明                                                                                                                                  |
| `swimmable` 流体标签                                                                                                                                                | 标签，*自 26.4.1 起*                                                                          | 26.3 不读取它，因此该文件在那里没有作用，日志会指明它                                                                                                                                                                                  |
| 硫磺立方体原型中的 `location_based_effects`                                                                                                                         | 生物，*自 26.4.1 起*                                                                          | 26.3 没有此列表，因此非空时会被丢弃                                                                                                                                                                                                    |
| 26.2 没有对应形式的数值提供器，以及不为 0 的回退值                                                                                                                  | 战利品表、谓词、物品修饰器，*自 26.3 起*                                                      | 该提供器变为 0，缺失的分数或存储的数字回退为 0                                                                                                                                                                                         |
| 除 `blocks` 和 `state` 之外的方块条件测试、26.2 只读取一个的 id 集合、谓词或物品修饰器的标签、指向具名结构的探险家地图                                              | 战利品表、谓词、物品修饰器，*自 26.3 起*                                                      | 该测试被丢弃，只保留第一个 id，标签被读作它所指的那一个 id，并且地图指向宝藏结构                                                                                                                                                       |
| `spawn_target` 中的 `depth` 和 `offset`，以及内联写成、指向某个 `noise_router` 轴的生成目标                                                                         | 噪声设置，*至 26.3 为止*                                                                      | 26.3 的生成目标两者都无法容纳，因此它们会被丢弃                                                                                                                                                                                        |
| `ore_veins_enabled`，以及 `noise_router` 中的 `vein_toggle`、`vein_ridged` 和 `vein_gap`                                                                            | 噪声设置，*至 26.3 为止*                                                                      | 26.3 不通过噪声路由器生成矿脉，因此它们会被丢弃                                                                                                                                                                                        |
| `replaceable` 和 `lava_level`                                                                                                                                       | 雕刻器，*至 26.3 为止*                                                                        | 26.3 将两者都交给噪声设置处理，因此雕刻器自己的设置会被丢弃                                                                                                                                                                            |
| 噪声沿 y 方向的偏移，以及负的倍频振幅                                                                                                                               | 密度函数、噪声，*至 26.3 为止*                                                                | 26.3 的噪声无法沿 y 方向偏移，并改用振幅的绝对值                                                                                                                                                                                       |
| `override_armor_assets`，以及 `map_color` 色调                                                                                                                      | 纹饰材料、物品模型，*至 26.3 为止*                                                            | 26.3 从每个装备资产的 `trim_overrides` 读取各装备的纹饰调色板，并移除了 `map_color`，因此该色调使用其默认颜色                                                                                                                          |
| `temperature`                                                                                                                                                       | 流体，*至 26.4.1 为止*                                                                        | 26.4.1 的流体没有温度，因此该键会被丢弃，并且每种流体记录一条警告                                                                                                                                                                      |
| `default_block`，位于不是石头的噪声设置文件中                                                                                                                       | 噪声设置，*至 26.4.1 为止*                                                                    | 26.4.1 没有默认方块，因此该键会被移除，由材料规则决定什么填充实心地面；日志会指明方块                                                                                                                                                  |
| `viscosity`                                                                                                                                                         | 流体，*至 26.4.1 为止*                                                                        | 26.4.1 的流体没有自己的黏度；它仍决定流体扩散的速度，此外无人读取                                                                                                                                                                      |
| `isWaterLike`                                                                                                                                                       | 流体，*至 26.4.1 为止*                                                                        | 26.4.1 的流体没有此属性，因此该键不起作用                                                                                                                                                                                              |
| `density` 的大小                                                                                                                                                    | 流体，*至 26.4.1 为止*                                                                        | 26.4.1 的流体没有密度，只保留其正负号，负密度仍会使流体上升                                                                                                                                                                            |

[目录](../../HOWTO.md#简体中文) · [← 上一页](10-other-mods.md)
