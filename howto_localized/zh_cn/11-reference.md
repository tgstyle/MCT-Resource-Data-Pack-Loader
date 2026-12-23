[目录](../../HOWTO.md#简体中文) · [← 上一页](10-other-mods.md)

# 参考

## 值列表

*参考*

这些是解析器接受的名称，凡是上面的表格写着“材料之一”等字样的地方都适用。任何无法识别的内容都会被记入日志并替换为默认值。

### 接受的名称

*值列表*

**方块材料。** `air`、`grass`、`ground`、`wood`、`rock`、`iron`、`anvil`、`water`、`lava`、`leaves`、`plants`、`vine`、`sponge`、`cloth`、`fire`、`sand`、`circuits`、`carpet`、`glass`、`redstone_light`、`tnt`、`coral`、`ice`、`packed_ice`、`snow`、`crafted_snow`、`cactus`、`clay`、`gourd`、`dragon_egg`、`portal`、`cake`、`web`、`piston`、`barrier`、`structure_void`。

**音效类型。** `wood`、`ground`、`plant`、`stone`、`metal`、`glass`、`cloth`、`sand`、`snow`、`ladder`、`anvil`、`slime`。

**地图颜色。** `air`、`grass`、`sand`、`cloth`、`tnt`、`ice`、`iron`、`foliage`、`snow`、`clay`、`dirt`、`stone`、`water`、`wood`、`quartz`、`adobe`、`magenta`、`light_blue`、`yellow`、`lime`、`pink`、`gray`、`silver`、`cyan`、`purple`、`blue`、`brown`、`green`、`red`、`black`、`gold`、`diamond`、`lapis`、`emerald`、`obsidian`、`netherrack`。

**渲染层。** `solid`、`cutout`、`cutout_mipped`、`translucent`。留空时，方块会按其类型选择合适的一种。

**稀有度。** `common`、`uncommon`、`rare`、`epic`。

**火把粒子。** `none`、`flame`、`colored`。`colored` 使用 `particleColor`。

**工具类别。** `pickaxe`、`axe`、`shovel`、`sword`。

**盔甲栏位。** `head` 或 `helmet`，`chest` 或 `chestplate`，`legs` 或 `leggings`，`feet` 或 `boots`。

**着色。** `biome`、`none`，或六位十六进制颜色。定义中任何地方的颜色都是十六进制，开头的 `#` 可有可无。

**物品选择器。** 凡列表接受物品名称的地方（禁用或锁定文件、配方文件的 `inputs`、提示列表），`"@tab:<label>"` 代表创造模式物品栏中标签为 `<label>` 的那个标签页里的所有物品，例如 `"@tab:buildingBlocks"` 或 `"@tab:tools"`。标签区分大小写。标签未知时，日志会记录一条错误，列出该选择器和所有已知标签，且不会选中任何物品。

**行为**，用于 `behavesAs`。`till`、`path`、`bush`、`animals`。

**植物类型**，用于 `plantTypes`。`plains`、`desert`、`beach`、`cave`、`water`、`nether`、`crop`。

**结构**，用于世界模板，以及 `structures` 分组自己的列表。`villages`、`mineshafts`、`strongholds`、`temples`、`monuments`、`mansions`、`netherbridges`、`endcities`、`caves`、`ravines`，以及 `reccomplex`，它会关闭 Recurrent Complex 自行生成的一切（其天然结构及其装饰替代物），而世界中已经存在的东西不受触动。另有八个名称指的是填充步骤所放置的内容，而不是某个结构生成器：`dungeons`、`waterlakes`、`lavalakes`、`netherlava`、`fire`、`glowstone`、`ice` 和 `animals`。

**生物类型**，用于生物群系的生成与倍率。`creature`、`monster`、`ambient`、`water_creature`。

**角色**，用于世界模板的 `roles`。`ocean`、`river`、`beach`、`mushroom`、`swamp`、`hills`、`mountain`、`jungle`、`forest`、`savanna`、`sandy`、`mesa`、`snowy`、`wasteland`、`plains`、`water`。每个名称指的是在屏蔽移除了本来会填补该角色的生物群系之后，仍然填补该角色的一个生物群系。

**矿石类型**，用于 `oreTypes`。`COAL`、`IRON`、`GOLD`、`REDSTONE`、`DIAMOND`、`LAPIS`、`EMERALD`、`QUARTZ`、`DIRT`、`GRAVEL`、`DIORITE`、`GRANITE`、`ANDESITE`、`SILVERFISH`、`CUSTOM`。

### 生物群系列表条目

*值列表*

`biomeNames`、`biomeWhitelist` 和 `flatBedrockBiomes` 的每个条目都是普通名称，或下列对象之一。

```json
["minecraft:mesa", {"regex": ".*ocean.*"}, {"and": [{"regex": ".*ocean.*"}, {"or": ["#COLD", "minecraft:deep_ocean"]}]}]
```

| 形式                  | 匹配                                                       |
| --------------------- | ---------------------------------------------------------- |
| `"name"`              | 友好名称、完整注册名、裸路径或 `#` 字典类型                |
| `{"regex": "<模式>"}` | 完整注册名（如 `minecraft:ocean`）整体匹配该模式的生物群系 |
| `{"and": [<条目>]}`   | 其中每个条目都匹配的生物群系                               |
| `{"or": [<条目>]}`    | 其中至少一个条目匹配的生物群系                             |

### 世界设置

*值列表*

下面这些 `terrain` 键，一同写在世界模板的 `settings` 块中：

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "worldName": "Ruby World",
    "worldSpawn": "0,72,0",
    "worldBorder": 4096,
    "worldTime": 6000,
    "weatherCeiling": ["0=128"],
    "cloudHeight": ["0=384"]
  }
}
```

| 设置             | 类型                 | 默认值 | 作用                                                                                                                                        |
| ---------------- | -------------------- | ------ | ------------------------------------------------------------------------------------------------------------------------------------------- |
| `worldName`      | 字符串               | 空     | 预填创建世界界面的名称框，存档文件夹随之而定。它只在名称框仍保持游戏默认值时才填入，并且与种子和游戏模式不同，之后不会再次应用              |
| `worldSpawn`     | `x,z` 或 `x,y,z`     | 空     | 每个新世界的出生位置，仅在创建时应用。不带 y 时，采用该世界类型地面高度处的地表                                                             |
| `worldBorder`    | 整数，单位为格       | `0`    | 每个新世界所得到的边界直径，即 `/worldborder set` 所接受的数值。`0` 表示不动边界                                                            |
| `worldTime`      | 整数，单位为刻       | `-1`   | 主世界被锁定的时间，单位为刻，即 /time set 接受的数值，所以 18000 是午夜。时钟会停住、永不走动，新世界和已有世界都一样。`-1` 让时间照常流逝 |
| `weatherCeiling` | `dimension=y` 的列表 | 无     | 降雨和降雪所能到达的最高 y。单独写一个数字适用于每个维度                                                                                    |
| `cloudHeight`    | `dimension=y` 的列表 | 无     | 云绘制所在的 y。单独写一个数字适用于每个维度，留空则保持游戏自己的高度                                                                      |

**`worldName`**（`terrain` 分组）预填创建世界界面的名称框；存档文件夹照常随之而定。它只在名称框仍保持游戏默认值时才填入，所以玩家键入的名称永远不会被覆盖，并且与种子和游戏模式不同，之后不会再次应用，创建时框里是什么，名称就是什么。

**`worldSpawn`**（`terrain` 分组）：`x,z` 或 `x,y,z`。仅在创建时应用。不带 y 时，采用该世界类型地面高度处的地表。非整数条目会被报告并忽略。这在超平坦世界上尤其相关：原版的出生点搜索在海平面寻找草方块，在层叠结构上永远找不到，可能会游荡数百格，而 `worldSpawn` 把它固定下来。

**`worldBorder`**（`terrain` 分组）：以格为单位的边界直径，即 `/worldborder set` 所接受的数值。在创建时应用；`0`（默认）表示不动边界；之后仍可通过命令移动。配置中的 `worldBorderLimit` 限制资源包可以请求的范围，请求更大的会被拒绝并记入日志，而不是被截断，所以资源包无法给服务器塞一个管理员并未同意的边界。

**`worldTime`**（`terrain` 分组）：`/time set` 所接受的刻数值（`18000` 为午夜，`6000` 为正午）。锁定主世界的时钟；一切读取时间的东西（生物生成、睡觉）看到的都是被锁定的值。`-1`（默认）让时间照常流逝。它是自定义维度 `fixedTime` 在主世界上的对应项，且独立于 `doDaylightCycle`。

**`cloudHeight`**（`terrain` 分组）：云绘制所在的 y。单独写一个数字适用于每个维度；`dimension=y` 行（`0=384`）按维度覆盖。拥有高大建筑的资源包会设置它，使天际线立于云层之下，而不是穿过云层，并且在 rubic 世界上它是绝对的 y，所以被抬高的上限正是放置云层之处的上方。留空（默认）则保持游戏自己的高度，主世界为 128，在 rubic 世界上随 `terrainOffset` 上移。

**`weatherCeiling`**（`terrain` 分组）：降雨和降雪所能到达的最高 y。单独写一个数字适用于每个维度；`dimension=y` 行（`0=128`）按维度覆盖。在它之上，雨不下落，雪不堆积，炼药锅不会被灌满，闪电不会落下，也不绘制任何降水；在它之下，天气不变。留空（默认）表示没有上限。冰取决于温度而不是降水，所以它在该线之上仍会形成。

### 世界物理

*值列表*

**世界物理**：四个 `terrain` 键，每个都是原版的倍率（`1.0` = 不变），每个都可以只写一个值适用于所有维度，或用 `dimension=value` 覆盖：

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "worldGravity": ["0.17", "0=1.0"],
    "worldFallDamage": ["0.17"],
    "worldJumpStrength": ["1.0"],
    "worldTerminalVelocity": ["1.0"]
  }
}
```

| 设置                    | 缩放对象                                                             | 备注                                                                                             |
| ----------------------- | -------------------------------------------------------------------- | ------------------------------------------------------------------------------------------------ |
| `worldGravity`          | 玩家、生物、掉落物、下落的方块、箭、投掷物、TNT 和经验球的下落加速度 | `0.17` 近似月球；跳跃弧线和弹射物射程会自动随之变化                                              |
| `worldFallDamage`       | 摔落伤害                                                             | 低重力维度通常需要把它调到匹配                                                                   |
| `worldJumpStrength`     | 跳跃速度                                                             | 以同样的方式缩放跳跃力度。它乘以的是跳跃的速度，所以高度的增长比数值更快：1.5 大约让跳跃高度翻倍 |
| `worldTerminalVelocity` | 最大下落速度，以原版上限的比例表示                                   | 鞘翅飞行不受影响                                                                                 |

四项全部留空（默认）则保持原版物理。在 Galacticraft 维度上，重力键会缩放 Galacticraft 自己的重力。

### 世界接缝

*值列表*

**世界接缝**——将维度纵向堆叠：实体从世界底部或顶部离开时，会在相同的 x 和 z 坐标处进入下方或上方的维度。

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "worldBelow": ["0=-1"],
    "worldAbove": ["-1=0"],
    "worldSeamEntities": true,
    "worldSeamBedrock": false
  }
}
```

| 设置                | 值                                               | 默认值  | 作用                                                                      |
| ------------------- | ------------------------------------------------ | ------- | ------------------------------------------------------------------------- |
| `worldBelow`        | `dimension=target` 行，或对所有维度生效的单个 id | 无      | 掉出世界底部后进入的维度                                                  |
| `worldAbove`        | 同上                                             | 无      | 升出已生成的顶部后进入的维度，指的是下界的顶层岩石，而不是其建筑高度上限  |
| `worldSeamEntities` | 布尔值                                           | `true`  | `true`：物品、生物和其他实体也能穿越。`false`：仅限玩家穿越               |
| `worldSeamBedrock`  | 布尔值                                           | `false` | `true`：在接缝边界保留基岩。`false`：边界处不会生成基岩，因此可以挖出通路 |

两个列表都为空（默认）时，所有世界保持封闭。世界最外层的方块层就是它的入口：进入最底层会将你送往下方，进入最顶层则会将你送回上方。到达位置会避开入口层，向下穿越时落在入口内侧三层处，向上穿越时落在一层处，因此不会被直接弹回。向下进入时，还会把到达点上方直至入口的各层全部打通，使入口从下方始终可见，也可作为返回的通路。

破坏入口层中的方块后，另一侧的世界会透过缺口显现：地板下方会出现下方维度的天空，天花板上方会出现上方维度的天空。这仅在客户端、渲染距离内绘制，对世界本身不做任何改动。动量会被保留。

玩家的每次穿越都会被记住。向下穿越会标记该洞口，之后在其附近向上返回时，会落在上次该洞口让你落脚的位置，因此你经常使用的竖井总是把你送回同一个已知地点，而不是新的地方。首次返回时会确定落点：若该处下方有地面则落在该处，否则从接缝处起逐层向外寻找最近的可站立空间，再不然就在洞口旁边的边缘上凿出一个小空腔，因为笔直向下挖出的竖井本身还没有落脚的平台。在附近没有你自己的洞口处向上穿越，只会在那里生成一个新的落点。从下方到达时若附近任何地方都找不到可站立的位置，则退回到该列的地表。若该处位于岩石内部，脚部和头部的空间会被清出，并以正确的方式破坏这些方块，使其掉落，容器也包括在内。

通过为每个维度单独设置各自的行，可以将多个维度串联堆叠，骑乘者与坐骑则分别穿越。

闸门对玩家生效。尚未解锁目标维度的玩家会收到该闸门的拒绝消息，并被送回最后站立过的地面，或接缝附近的一处平台；接缝不会放置任何方块，因此无法通过向下掉落来刷取被锁定的竖井。物品和生物自身不带闸门：将 `worldSeamEntities` 设为 `true` 时，无论是谁丢下的它们都能穿越，关闭时它们会从敞开的地板掉落并消失，与任何洞口一样。`worldSeamBedrock` 则改为封住地板，而保留基岩的资源包需要自行提供通路，通常是通过[属性覆盖](03-blocks-and-items-2.md#属性覆盖)，给 `minecraft:bedrock` 设置一个正的 `hardness`。在接缝设置之前已生成的区块会保留其已有的基岩。

**Rubic 世界**——`rubicWorld`、`worldMinHeight`、`worldMaxHeight`、`rubicWorldDimensions`、`rubicWorldDimensionsAreBlacklist` 和 `terrainOffset` 同样是 `terrain` 键：参见 [Rubic 世界](06-the-world-2.md#rubic-世界)。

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
| `key`      | 是   | 按键名称   | 无     | 被按下的键，如 `key.keyboard.g`                                                                                                                   |
| `name`     | 是   | 文本       | 无     | 控制界面中的标签；语言键会被翻译                                                                                                                  |
| `category` | 否   | 文本       | `RDPL` | 控制界面中的分组                                                                                                                                  |
| `runs`     | 否   | 文本       | 无     | 按下时为玩家开始                                                                                                                                  |
| `cooldown` | 否   | 整数，刻   | `0`    | 两次按下之间的最短间隔                                                                                                                            |
| `command`  | 否   | 小写名称   | 无     | 执行相同动作的包命令；需要函数形式的 `runs`                                                                                                       |
| `when`     | 否   | 对象       | 无     | 客户端可以检测的条件；条件未满足时按键不发送任何内容。只能由服务器检测的键会使整个文件被忽略。与卡牌的 [When](08-game-modes.md#时机) 使用相同的键 |

重新加载时会应用已更改的按键或类别，并保留玩家已重新绑定的按键。新增的键位会立即出现。被移除或重命名的键位会留在控制界面中，直到游戏重启前都不起作用，日志会对此提示一次。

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
| 显示 | `screen`                              | `none`、`any` 或界面类名                                                                           | any                  | 允许哪种界面处于打开状态                                                                    |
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
{ "event": "block_highlight", "filter": { "dimension": "0" }, "color": "#3366FF", "alpha": 0.5, "sound": "minecraft:block.note.pling" }
```

| 键           | 必需                | 值                                                                                                                                                     | 默认值    | 作用                                            |
| ------------ | ------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------ | --------- | ----------------------------------------------- |
| `requires`   | 否                  | 字符串列表                                                                                                                                             | 无        | 必须存在的模组、命名空间或 `config:` 选项       |
| `event`      | 是                  | `client_start`、`client_login`、`client_logout`、`client_tick`、`debug_text`、`block_highlight`、`tooltip`、`screen_open`、`key_press`、`client_event` | 无        | 事件类型                                        |
| `every`      | 否                  | 整数刻，至少为 1                                                                                                                                       | `20`      | 仅用于 `client_tick`                            |
| `filter`     | 否                  | `dimension`；`tooltip` 另有 `item`，`block_highlight` 另有 `block` 和 `item`                                                                           | 全部      | 限定哪些事件会触发                              |
| `when`       | 否                  | 对象                                                                                                                                                   | 无        | 客户端能够检查的条件；其他键会使该条目被拒绝    |
| `show`       | 否                  | HUD 文件 ID 列表                                                                                                                                       | 无        | 要显示的 HUD 元素                               |
| `hide`       | 否                  | HUD 文件 ID 列表                                                                                                                                       | 无        | 要隐藏的 HUD 元素                               |
| `sound`      | 否                  | 声音事件 ID                                                                                                                                            | 无        | 要播放的声音                                    |
| `volume`     | 否                  | 数字                                                                                                                                                   | `1.0`     | 声音的音量                                      |
| `pitch`      | 否                  | 数字                                                                                                                                                   | `1.0`     | 声音的音调                                      |
| `line`       | `debug_text` 必需   | 含 `{name}` 的文本                                                                                                                                     | 无        | 添加的 F3 行                                    |
| `side`       | 否                  | `left` 或 `right`                                                                                                                                      | `left`    | 该行所在的 F3 列                                |
| `color`      | 否                  | 十六进制颜色                                                                                                                                           | `#000000` | `block_highlight` 的方框颜色                    |
| `alpha`      | 否                  | 0 到 1                                                                                                                                                 | `0.4`     | `block_highlight` 方框的透明度                  |
| `script`     | 否                  | 文本                                                                                                                                                   | 无        | 内联 JavaScript，不可与 `scriptFile` 同用       |
| `scriptFile` | 否                  | `scripts/` 下的路径，以 `.js` 结尾                                                                                                                     | 无        | 同一命名空间的脚本文件                          |
| `key`        | `key_press` 必需    | 键位 ID                                                                                                                                                | 无        | 条目所监听的键位                                |
| `class`      | `client_event` 必需 | 事件类的完整名称                                                                                                                                       | 无        | 要监听的事件类                                  |
| `bus`        | 否                  | `forge`、`terrain_gen`、`ore_gen`                                                                                                                      | `forge`   | 该类所发布到的事件总线，仅用于 `client_event`   |
| `subclasses` | 否                  | 布尔值                                                                                                                                                 | `false`   | 也针对继承 `class` 的类运行                     |
| `priority`   | 否                  | `highest`、`high`、`normal`、`low`、`lowest`                                                                                                           | `low`     | 监听器在事件总线上的位置，仅用于 `client_event` |

客户端事件的 `when` 键若客户端无法读取，则会使该条目被拒绝：`structures`、`caveRegions`、`gate`、`portway`、`network`、`via`，以及计分和幸运键。带有 `script` 的 `when` 同样会被拒绝。`hud_draw` 是类型为 `script` 的 HUD 文件部件，不是此处的事件类型；`screen_close` 加载时会被拒绝。脚本参见：[客户端事件](09-control-1.md#客户端事件)。

### 查看器键

```json
{ "info": [ { "items": ["mypack:rune_blade"], "text": "mypack.info.rune_blade" } ], "hide_recipes": { "names": ["minecraft:crafting_table"], "types": ["minecraft.fuel"], "anyCategory": false }, "add_items": ["minecraft:diamond_sword{tier:2}"], "subtypes": { "minecraft:diamond_sword": ["tier"] } }
```

| 键                 | 必需 | 值                                                             | 默认值  | 作用                                                                                                                                                                                             |
| ------------------ | ---- | -------------------------------------------------------------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `requires`         | 否   | 字符串列表                                                     | 无      | 必须存在的模组、命名空间或 `config:` 选项                                                                                                                                                        |
| `info`             | 否   | 含 `items` 与 `text` 的对象列表                                | 无      | 为所列物品在 JEI 中显示的说明页面；`text` 为语言键                                                                                                                                               |
| `hide_recipes`     | 否   | 配方选择器，另加以 JEI 类别 ID 表示的 `types` 和 `anyCategory` | 无      | 隐藏选择器选中的合成配方，以及 `types` 中的每个类别。`anyCategory` 为 `true` 时，将 `inputs` 和 `outputs` 应用于所有 JEI 类别的配方；`names`、`regex`、`namespaces` 和 `groups` 仍只选择合成配方 |
| `anyCategory`      | 否   | `true` 或 `false`，位于 `hide_recipes` 内                      | `false` | 见 `hide_recipes`                                                                                                                                                                                |
| `add_items`        | 否   | 物品 id 列表，允许 `{nbt}`                                     | 无      | 添加到 JEI 物品列表中的物品堆叠；仅 NBT 不同的堆叠需要 `subtypes`                                                                                                                                |
| `hide_items`       | 否   | 方块和物品名称列表，允许 `#ore` 或 `*`                         | 无      | 从 JEI 物品列表中隐藏的物品；`*` 表示所有物品                                                                                                                                                    |
| `withPlacedForm`   | 否   | `true` 或 `false`                                              | `false` | `true` 还会为 `hide_items` 中的每个物品隐藏其放置后的形式                                                                                                                                        |
| `hide_fluids`      | 否   | 流体名称列表                                                   | 无      | 从 JEI 配料列表中隐藏的流体                                                                                                                                                                      |
| `subtypes`         | 否   | 对象，物品 id 到 NBT 键列表                                    | 无      | 用来区分物品堆叠条目的 NBT 键                                                                                                                                                                    |
| `catalysts`        | 否   | 含 `category` 与 `items` 的对象列表                            | 无      | 作为 JEI 类别催化剂显示的物品                                                                                                                                                                    |
| `remove_catalysts` | 否   | 含 `category` 与 `items` 的对象列表                            | 无      | 从某 JEI 类别的催化剂中移除的物品，包括其他模组添加的                                                                                                                                            |
| `hide_info`        | 否   | 方块和物品名称列表，允许 `#ore`                                | 无      | 隐藏列出其中任一物品的每个 JEI 说明页面                                                                                                                                                          |
| `category_order`   | 否   | JEI 类别 id 列表                                               | 无      | 将列出的类别按此顺序排在最前；未列出的类别保持原有顺序排在其后                                                                                                                                   |
| `add_fluids`       | 否   | 流体名称列表                                                   | 无      | 添加到 JEI 配料列表的流体，每种 1000 mB                                                                                                                                                          |
| `add_ingredients`  | 否   | 含 `type` 与 `entries` 的对象列表                              | 无      | 恢复另一 JEI 配料类型（气体、要素、附魔）的配料                                                                                                                                                  |
| `hide_ingredients` | 否   | 含 `type` 与 `entries` 的对象列表                              | 无      | 隐藏另一 JEI 配料类型的配料                                                                                                                                                                      |
| `groups`           | 否   | 对象列表                                                       | 无      | JEI 不支持：只记一次日志，不会显示                                                                                                                                                               |
| `drops`            | 否   | `true` 或 `false`                                              | `false` | `true` 会为 `mob_drops` 或 `block_drops` 文件所给出的每个物品添加一个 JEI 信息页，列出其掉落来源                                                                                                 |
| `categories`       | 否   | 类别对象列表                                                   | 无      | 添加你自己的 JEI 类别，见下文                                                                                                                                                                    |

自定义类别：

```json
{ "categories": [ { "id": "ritual", "title": "mypack.jei.ritual", "icon": "minecraft:torch", "rows": [ { "inputs": ["minecraft:iron_ingot", "minecraft:redstone"], "outputs": ["mypack:rune_blade"], "text": "mypack.jei.ritual.night" } ], "catalysts": ["minecraft:crafting_table"] } ] }
```

| 位置 | 键          | 必填 | 值               | 默认值 | 作用                                                             |
| ---- | ----------- | ---- | ---------------- | ------ | ---------------------------------------------------------------- |
| 类别 | `id`        | 是   | 文本             | 无     | 为类别命名，在 JEI 中显示为 `resourcedatapackloader:viewer_<id>` |
| 类别 | `title`     | 否   | 语言键或文本     | id     | 标签页的标题                                                     |
| 类别 | `icon`      | 否   | 物品 id          | 无     | 标签页的图标                                                     |
| 类别 | `rows`      | 是   | 行对象列表       | 无     | 每行一个配方                                                     |
| 类别 | `catalysts` | 否   | 物品 id 列表     | 无     | 显示为该类别催化剂的物品                                         |
| 行   | `inputs`    | 是   | 1 到 9 个物品 id | 无     | 放入的物品                                                       |
| 行   | `outputs`   | 是   | 1 到 9 个物品 id | 无     | 产出的物品                                                       |
| 行   | `text`      | 否   | 语言键或文本     | 无     | 与配方一同显示的一行文字                                         |

没有 `id` 或没有可用行的类别会被跳过；没有 inputs 和 outputs 的行，或其中任一超过 9 个的行同样会被跳过，日志会说明原因。资源包中每种世界内转化方式，JEI 还会得到一个类别：`resourcedatapackloader:item_in_fluid`、`resourcedatapackloader:burn`、`resourcedatapackloader:explosion` 和 `resourcedatapackloader:piston`，无需查看器文件。带有 `when` 或脚本的转化会被标记为有条件。

## 配方桥

*参考*

RDPL 内置的配方桥、每个桥的 `add` 调用所接受的参数、未提供桥的机器，以及桥可能写出的日志行。资源包如何使用桥，见 [机器配方](04-crafting-loot-and-trade.md#机器配方)。

### 内置的桥

*配方桥*

Immersive Engineering、Mekanism 以及下列模组的桥。每个桥都以其 ID 在 `machine_recipes` 文件中被指定，其参数名即 `add` 条目的键。带 `?` 的名称为可选。

| 桥 ID                                         | 模组                  | add 参数                                                                                                                                                                                                             |
| --------------------------------------------- | --------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `ie:alloy_furnace`                            | Immersive Engineering | `output`, `input0`, `input1`, `time`                                                                                                                                                                                 |
| `ie:diesel_fuel`                              | Immersive Engineering | `fuel`, `burnTime`                                                                                                                                                                                                   |
| `ie:drill_fuel`                               | Immersive Engineering | `fuel`                                                                                                                                                                                                               |
| `ie:thermoelectric`                           | Immersive Engineering | `source`, `kelvin`                                                                                                                                                                                                   |
| `ie:thermoelectric_item`                      | Immersive Engineering | `source`（带 `item` 的对象）, `kelvin`                                                                                                                                                                               |
| `ie:arc_furnace`                              | Immersive Engineering | `output`, `input`, `slag`, `time`, `energy`, `additives`, `specialRecipeType?`                                                                                                                                       |
| `ie:blast_fuel`                               | Immersive Engineering | `fuel`, `burnTime`                                                                                                                                                                                                   |
| `ie:blast_furnace`                            | Immersive Engineering | `output`, `input`, `time`, `slag`                                                                                                                                                                                    |
| `ie:blueprint`                                | Immersive Engineering | `category`, `output`, `inputs`                                                                                                                                                                                       |
| `ie:bottling_machine`                         | Immersive Engineering | `output`, `input`, `fluid`                                                                                                                                                                                           |
| `ie:coke_oven`                                | Immersive Engineering | `output`, `input`, `time`, `creosote`                                                                                                                                                                                |
| `ie:crusher`                                  | Immersive Engineering | `output`, `input`, `energy`                                                                                                                                                                                          |
| `ie:excavator`                                | Immersive Engineering | `name`, `weight`, `failChance`, `ores`, `chances`, `whitelist?`, `blacklist?`                                                                                                                                        |
| `ie:fermenter`                                | Immersive Engineering | `fluidOutput`, `itemOutput`, `input`, `energy`                                                                                                                                                                       |
| `ie:metal_press`                              | Immersive Engineering | `output`, `input`, `mold`, `energy`, `inputSize?`                                                                                                                                                                    |
| `ie:mixer`                                    | Immersive Engineering | `fluidOutput`, `fluidInput`, `itemInputs`, `energy`                                                                                                                                                                  |
| `ie:refinery`                                 | Immersive Engineering | `output`, `input0`, `input1`, `energy`                                                                                                                                                                               |
| `ie:squeezer`                                 | Immersive Engineering | `fluidOutput`, `itemOutput`, `input`, `energy`                                                                                                                                                                       |
| `mekanism:chemical_infuser`                   | Mekanism              | `left`, `right`, `output`                                                                                                                                                                                            |
| `mekanism:combiner`                           | Mekanism              | `input`, `extra?`, `output`                                                                                                                                                                                          |
| `mekanism:gas_conversion`                     | Mekanism              | `item?`, `ore?`, `gas`, `amount`                                                                                                                                                                                     |
| `mekanism:crusher`                            | Mekanism              | `input`, `output`                                                                                                                                                                                                    |
| `mekanism:crystallizer`                       | Mekanism              | `input`, `output`                                                                                                                                                                                                    |
| `mekanism:dissolution`                        | Mekanism              | `input`, `output`                                                                                                                                                                                                    |
| `mekanism:enrichment`                         | Mekanism              | `input`, `output`                                                                                                                                                                                                    |
| `mekanism:injection`                          | Mekanism              | `input`, `gas`, `output`                                                                                                                                                                                             |
| `mekanism:metallurgic_infuser`                | Mekanism              | `infuse`, `amount`, `input`, `output`                                                                                                                                                                                |
| `mekanism:osmium_compressor`                  | Mekanism              | `input`, `gas?`, `output`                                                                                                                                                                                            |
| `mekanism:oxidizer`                           | Mekanism              | `input`, `output`                                                                                                                                                                                                    |
| `mekanism:prc`                                | Mekanism              | `solid`, `fluid`, `gas`, `outSolid`, `outGas`, `energy`, `ticks`                                                                                                                                                     |
| `mekanism:purification`                       | Mekanism              | `input`, `gas?`, `output`                                                                                                                                                                                            |
| `mekanism:sawmill`                            | Mekanism              | `input`, `primary`, `secondary?`, `chance?`                                                                                                                                                                          |
| `mekanism:separator`                          | Mekanism              | `fluid`, `energy`, `left`, `right`                                                                                                                                                                                   |
| `mekanism:smelter`                            | Mekanism              | `input`, `output`                                                                                                                                                                                                    |
| `mekanism:solar_neutron`                      | Mekanism              | `input`, `output`                                                                                                                                                                                                    |
| `mekanism:thermal_evaporation`                | Mekanism              | `input`, `output`                                                                                                                                                                                                    |
| `mekanism:washer`                             | Mekanism              | `input`, `output`                                                                                                                                                                                                    |
| `actuallyadditions:atomic_reconstructor`      | Actually Additions    | `input`, `output`, `energyUse`                                                                                                                                                                                       |
| `actuallyadditions:ball_of_fur`               | Actually Additions    | `output`, `chance`                                                                                                                                                                                                   |
| `actuallyadditions:compost`                   | Actually Additions    | `input`, `inputDisplay`, `output`, `outputDisplay`                                                                                                                                                                   |
| `actuallyadditions:crusher`                   | Actually Additions    | `input`, `outputOne`, `outputTwo`, `outputTwoChance`                                                                                                                                                                 |
| `actuallyadditions:empowerer`                 | Actually Additions    | `input`, `output`, `modifier1`, `modifier2`, `modifier3`, `modifier4`, `energyPerStand`, `time`, `particleColor?`                                                                                                    |
| `actuallyadditions:nether_lens`               | Actually Additions    | `output`, `weight`                                                                                                                                                                                                   |
| `actuallyadditions:oil_generator`             | Actually Additions    | `fluidName`, `genAmount`, `genTime`                                                                                                                                                                                  |
| `actuallyadditions:stone_lens`                | Actually Additions    | `output`, `weight`                                                                                                                                                                                                   |
| `actuallyadditions:treasure_chest`            | Actually Additions    | `output`, `chance`, `minAmount`, `maxAmount`                                                                                                                                                                         |
| `immersivepetroleum:distillation`             | Immersive Petroleum   | `fluidOutputs`, `itemOutputs`, `input`, `energy`, `time`, `chances`                                                                                                                                                  |
| `immersivepetroleum:lubricant`                | Immersive Petroleum   | `lubricant`, `amount`                                                                                                                                                                                                |
| `immersivepetroleum:motorboat_fuel`           | Immersive Petroleum   | `fuel`, `mbPerTick`                                                                                                                                                                                                  |
| `immersivepetroleum:portable_generator_fuel`  | Immersive Petroleum   | `fuel`, `fluxPerTick`, `mbPerTick`                                                                                                                                                                                   |
| `immersivepetroleum:reservoir`                | Immersive Petroleum   | `name`, `fluid`, `minSize`, `maxSize`, `replenishRate`, `weight`, `dimensionWhitelist?`, `dimensionBlacklist?`, `biomeWhitelist?`, `biomeBlacklist?`                                                                 |
| `immersivetech:boiler_liquid`                 | Immersive Technology  | `fluidInput`, `time`, `heatPerTick`, `targetHeat`                                                                                                                                                                    |
| `immersivetech:boiler_solid`                  | Immersive Technology  | `itemInput`, `heatPerTick`, `targetHeat`                                                                                                                                                                             |
| `immersivetech:boiler_tank`                   | Immersive Technology  | `fluidOutput`, `fluidInput`, `time`, `requiredHeat`                                                                                                                                                                  |
| `immersivetech:cooling_tower`                 | Immersive Technology  | `fluidOutput0`, `fluidOutput1`, `fluidOutput2`, `fluidInput0`, `fluidInput1`, `time`                                                                                                                                 |
| `immersivetech:distiller`                     | Immersive Technology  | `fluidOutput`, `fluidInput`, `itemOutput`, `energy`, `time`, `chance`                                                                                                                                                |
| `immersivetech:electrolytic_crucible_battery` | Immersive Technology  | `fluidOutput0`, `fluidOutput1`, `fluidOutput2`, `itemOutput`, `fluidInput0`, `energy`, `time`                                                                                                                        |
| `immersivetech:gas_turbine`                   | Immersive Technology  | `fluidOutput`, `fluidInput`, `time`, `torque?`                                                                                                                                                                       |
| `immersivetech:heat_exchanger`                | Immersive Technology  | `fluidOutput0`, `fluidOutput1`, `fluidInput0`, `fluidInput1`, `energy`, `time`                                                                                                                                       |
| `immersivetech:high_pressure_steam_turbine`   | Immersive Technology  | `fluidOutput`, `fluidInput`, `time`, `torque?`                                                                                                                                                                       |
| `immersivetech:melting_crucible`              | Immersive Technology  | `fluidOutput`, `itemInput`, `time`, `requiredTemp?`                                                                                                                                                                  |
| `immersivetech:pressurized_fluid`             | Immersive Technology  | `fluid`                                                                                                                                                                                                              |
| `immersivetech:radiator`                      | Immersive Technology  | `fluidOutput`, `fluidInput`, `time`                                                                                                                                                                                  |
| `immersivetech:solar_tower`                   | Immersive Technology  | `fluidOutput`, `fluidInput`, `time`, `requiredTemp?`                                                                                                                                                                 |
| `immersivetech:steam_turbine`                 | Immersive Technology  | `fluidOutput`, `fluidInput`, `time`, `torque?`                                                                                                                                                                       |
| `tconstruct:alloy`                            | Tinkers' Construct    | `result`, `inputs`                                                                                                                                                                                                   |
| `tconstruct:casting_basin`                    | Tinkers' Construct    | `output`, `cast?`, `fluid`, `amount`, `time?`, `consumesCast?`, `switchOutputs?`                                                                                                                                     |
| `tconstruct:casting_table`                    | Tinkers' Construct    | `output`, `cast?`, `fluid`, `amount`, `time?`, `consumesCast?`, `switchOutputs?`                                                                                                                                     |
| `tconstruct:drying`                           | Tinkers' Construct    | `input`, `output`, `time`                                                                                                                                                                                            |
| `tconstruct:drying_ore`                       | Tinkers' Construct    | `input`, `output`, `time`                                                                                                                                                                                            |
| `tconstruct:entity_melting`                   | Tinkers' Construct    | `entity`, `fluid`                                                                                                                                                                                                    |
| `tconstruct:entity_melting_key`               | Tinkers' Construct    | `entity`, `fluid`                                                                                                                                                                                                    |
| `tconstruct:melting`                          | Tinkers' Construct    | `input`, `fluid`, `amount`, `temperature?`                                                                                                                                                                           |
| `tconstruct:melting_ore`                      | Tinkers' Construct    | `input`, `fluid`, `amount`, `temperature?`                                                                                                                                                                           |
| `tconstruct:smeltery_fuel`                    | Tinkers' Construct    | `fluid`, `duration`                                                                                                                                                                                                  |
| `industrialforegoing:bioreactor`              | Industrial Foregoing  | `input`, `nbt?`                                                                                                                                                                                                      |
| `industrialforegoing:extractor`               | Industrial Foregoing  | `input`, `output`, `breakChance?`                                                                                                                                                                                    |
| `industrialforegoing:fluid_dictionary`        | Industrial Foregoing  | `input`, `output`, `ratio`                                                                                                                                                                                           |
| `industrialforegoing:ore_fermenter`           | Industrial Foregoing  | `input`, `output`                                                                                                                                                                                                    |
| `industrialforegoing:ore_sieve`               | Industrial Foregoing  | `input`, `output`, `sieveItem`                                                                                                                                                                                       |
| `industrialforegoing:ore_washer`              | Industrial Foregoing  | `ore`, `input`, `output`                                                                                                                                                                                             |
| `industrialforegoing:protein_reactor`         | Industrial Foregoing  | `input`, `nbt?`                                                                                                                                                                                                      |
| `industrialforegoing:sludge_refiner`          | Industrial Foregoing  | `output`, `weight`                                                                                                                                                                                                   |
| `industrialforegoing:straw`                   | Industrial Foregoing  | `fluid`, `name`, `potion`, `duration`, `amplifier`                                                                                                                                                                   |
| `industrialforegoing:laser_drill`             | Industrial Foregoing  | `output`, `lens`, `weight`, `minY`, `maxY`, `whitelist?`, `blacklist?`                                                                                                                                               |
| `chisel:carving`                              | Chisel                | `group`, `output?`, `order?`, `sound?`                                                                                                                                                                               |
| `draconicevolution:fusion`                    | Draconic Evolution    | `output`, `catalyst`, `ingredients`, `energy`, `tier?`                                                                                                                                                               |
| `draconicevolution:energy_core`               | Draconic Evolution    | `tier`, `inner?`, `outer?`                                                                                                                                                                                           |
| `appliedenergistics2:charger`                 | Applied Energistics 2 | `item`, `rate`                                                                                                                                                                                                       |
| `appliedenergistics2:grinder`                 | Applied Energistics 2 | `input`, `output`, `turns?`, `optional?`, `optional_chance?`, `second_optional?`, `second_chance?`                                                                                                                   |
| `appliedenergistics2:inscriber`               | Applied Energistics 2 | `type`, `input`, `output`, `top?`, `bottom?`                                                                                                                                                                         |
| `appliedenergistics2:attunement`              | Applied Energistics 2 | `item` 或 `mod` 或 `capability`, `tunnel`                                                                                                                                                                            |
| `appliedenergistics2:cannon`                  | Applied Energistics 2 | `item`, `weight`                                                                                                                                                                                                     |
| `appliedenergistics2:spatial`                 | Applied Energistics 2 | `class`                                                                                                                                                                                                              |
| `forestry:bee_product`                        | Forestry              | `species`, `output`, `chance`                                                                                                                                                                                        |
| `forestry:bee_specialty`                      | Forestry              | `species`, `output`, `chance`                                                                                                                                                                                        |
| `forestry:bee_mutation`                       | Forestry              | `output`, `first`, `second`, `chance`, `secret?`, `temperature?`, `maxTemperature?`, `humidity?`, `maxHumidity?`, `time?`                                                                                            |
| `forestry:bronze_engine_fuel`                 | Forestry              | `fluid`, `powerPerCycle`, `burnDuration`, `dissipationMultiplier`                                                                                                                                                    |
| `forestry:carpenter`                          | Forestry              | `packagingTime`, `liquid?`, `box`, `product`, `materials`                                                                                                                                                            |
| `forestry:centrifuge`                         | Forestry              | `timePerItem`, `resource`, `products`                                                                                                                                                                                |
| `forestry:charcoal_wall`                      | Forestry              | `block`, `amount`                                                                                                                                                                                                    |
| `forestry:charcoal_wall_state`                | Forestry              | `state`, `amount`                                                                                                                                                                                                    |
| `forestry:copper_engine_fuel`                 | Forestry              | `fuel`, `powerPerCycle`, `burnDuration`                                                                                                                                                                              |
| `forestry:fabricator`                         | Forestry              | `plan`, `molten`, `result`, `pattern`                                                                                                                                                                                |
| `forestry:fabricator_smelting`                | Forestry              | `resource`, `molten`, `meltingPoint`                                                                                                                                                                                 |
| `forestry:fermenter`                          | Forestry              | `resource`, `fermentationValue`, `modifier`, `output`, `liquid?`                                                                                                                                                     |
| `forestry:fermenter_fuel`                     | Forestry              | `item`, `fermentPerCycle`, `burnDuration`                                                                                                                                                                            |
| `forestry:generator_fuel`                     | Forestry              | `fuel`, `eu`, `rate`                                                                                                                                                                                                 |
| `forestry:hygroregulator`                     | Forestry              | `resource`, `transferTime`, `tempChange`, `humidChange`                                                                                                                                                              |
| `forestry:moistener`                          | Forestry              | `resource`, `product`, `timePerItem`                                                                                                                                                                                 |
| `forestry:moistener_resource`                 | Forestry              | `item`, `product`, `stage`, `moistenerValue`                                                                                                                                                                         |
| `forestry:rain_substrate`                     | Forestry              | `item`, `duration?`, `speed`                                                                                                                                                                                         |
| `forestry:squeezer`                           | Forestry              | `timePerItem`, `resources`, `liquid`, `remnants?`, `chance?`                                                                                                                                                         |
| `forestry:squeezer_container`                 | Forestry              | `container`, `time`, `remnants`, `chance`                                                                                                                                                                            |
| `forestry:still`                              | Forestry              | `timePerUnit`, `input`, `output`                                                                                                                                                                                     |
| `ic2:macerator`                               | IndustrialCraft 2     | `input`, `metadata`, `replace`, `outputs`                                                                                                                                                                            |
| `ic2:extractor`                               | IndustrialCraft 2     | `input`, `metadata`, `replace`, `outputs`                                                                                                                                                                            |
| `ic2:compressor`                              | IndustrialCraft 2     | `input`, `metadata`, `replace`, `outputs`                                                                                                                                                                            |
| `ic2:centrifuge`                              | IndustrialCraft 2     | `input`, `metadata`, `replace`, `outputs`                                                                                                                                                                            |
| `ic2:block_cutter`                            | IndustrialCraft 2     | `input`, `metadata`, `replace`, `outputs`                                                                                                                                                                            |
| `ic2:blast_furnace`                           | IndustrialCraft 2     | `input`, `metadata`, `replace`, `outputs`                                                                                                                                                                            |
| `ic2:metal_former_extruding`                  | IndustrialCraft 2     | `input`, `metadata`, `replace`, `outputs`                                                                                                                                                                            |
| `ic2:metal_former_cutting`                    | IndustrialCraft 2     | `input`, `metadata`, `replace`, `outputs`                                                                                                                                                                            |
| `ic2:metal_former_rolling`                    | IndustrialCraft 2     | `input`, `metadata`, `replace`, `outputs`                                                                                                                                                                            |
| `ic2:ore_washing`                             | IndustrialCraft 2     | `input`, `metadata`, `replace`, `outputs`                                                                                                                                                                            |
| `ic2:canner_bottle`                           | IndustrialCraft 2     | `container`, `fill`, `output`                                                                                                                                                                                        |
| `ic2:canner_enrich`                           | IndustrialCraft 2     | `fluid`, `additive`, `output`                                                                                                                                                                                        |
| `ic2:fermenter`                               | IndustrialCraft 2     | `input`, `inputAmount`, `heat`, `output`, `outputAmount`                                                                                                                                                             |
| `ic2:electrolyzer`                            | IndustrialCraft 2     | `input`, `inputAmount`, `euPerTick`, `ticksNeeded`, `outputs`                                                                                                                                                        |
| `ic2:semi_fluid_generator`                    | IndustrialCraft 2     | `fluidName`, `energyPerMb`, `energyPerTick`                                                                                                                                                                          |
| `ic2:fluid_heat_generator`                    | IndustrialCraft 2     | `fluidName`, `amount`, `heat`                                                                                                                                                                                        |
| `ic2:liquid_heatup`                           | IndustrialCraft 2     | `fluidName`, `fluidOutput`, `huPerMB`                                                                                                                                                                                |
| `ic2:liquid_cooldown`                         | IndustrialCraft 2     | `fluidName`, `fluidOutput`, `huPerMB`                                                                                                                                                                                |
| `ic2:matter_amplifier`                        | IndustrialCraft 2     | `input`, `amplification`, `metadata`, `replace`                                                                                                                                                                      |
| `ic2:recycler_blacklist`                      | IndustrialCraft 2     | `input`                                                                                                                                                                                                              |
| `ic2:recycler_whitelist`                      | IndustrialCraft 2     | `input`                                                                                                                                                                                                              |
| `ic2:scrapbox_drops`                          | IndustrialCraft 2     | `drop`, `weight`                                                                                                                                                                                                     |
| `ic2classic:macerator`                        | IC2 Classic           | `id`, `input`, `output`, `xp?`                                                                                                                                                                                       |
| `ic2classic:compressor`                       | IC2 Classic           | `id`, `input`, `output`, `xp?`                                                                                                                                                                                       |
| `ic2classic:extractor`                        | IC2 Classic           | `id`, `input`, `output`, `xp?`                                                                                                                                                                                       |
| `ic2classic:sawmill`                          | IC2 Classic           | `id`, `input`, `output`, `xp?`                                                                                                                                                                                       |
| `ic2classic:massfab_amplifier`                | IC2 Classic           | `input`, `amplification`, `id`                                                                                                                                                                                       |
| `ic2classic:recycler`                         | IC2 Classic           | `id`, `input`, `output`                                                                                                                                                                                              |
| `ic2classic:electrolyzer_charge`              | IC2 Classic           | `id`, `input`, `output`, `energy`                                                                                                                                                                                    |
| `ic2classic:electrolyzer_both`                | IC2 Classic           | `id`, `input`, `output`, `energy`                                                                                                                                                                                    |
| `ic2classic:electrolyzer_discharge`           | IC2 Classic           | `id`, `input`, `output`, `energy`                                                                                                                                                                                    |
| `ic2classic:fluid_generator`                  | IC2 Classic           | `fluid`, `burnTicks`, `euPerTick`                                                                                                                                                                                    |
| `ic2classic:rare_earth`                       | IC2 Classic           | `value`, `items`                                                                                                                                                                                                     |
| `ic2classic:scrapbox`                         | IC2 Classic           | `drop`, `chance`                                                                                                                                                                                                     |
| `ic2classic:canner`                           | IC2 Classic           | `container`, `input`, `output`, `amount?`                                                                                                                                                                            |
| `ic2classic:canner_fuel`                      | IC2 Classic           | `item`, `amount`, `multiplier?`                                                                                                                                                                                      |
| `extrautils2:furnace`                         | Extra Utilities 2     | `input`, `output`, `energy?`, `time?`                                                                                                                                                                                |
| `extrautils2:crusher`                         | Extra Utilities 2     | `input`, `output`, `secondary?`, `chance?`, `energy?`, `time?`                                                                                                                                                       |
| `extrautils2:enchanter`                       | Extra Utilities 2     | `input`, `output`, `lapis`, `energy`, `gem`, `time?`                                                                                                                                                                 |
| `extrautils2:resonator`                       | Extra Utilities 2     | `input`, `output`, `energy`, `ownerTag`, `requirementText?`, `rainbow?`                                                                                                                                              |
| `extrautils2:generator_tnt`                   | Extra Utilities 2     | `input`, `energy`, `rate`                                                                                                                                                                                            |
| `extrautils2:generator_pink`                  | Extra Utilities 2     | `input`, `energy`, `rate`                                                                                                                                                                                            |
| `extrautils2:generator_netherstar`            | Extra Utilities 2     | `input`, `energy`, `rate`                                                                                                                                                                                            |
| `extrautils2:generator_ender`                 | Extra Utilities 2     | `input`, `energy`, `rate`                                                                                                                                                                                            |
| `extrautils2:generator_dragon`                | Extra Utilities 2     | `input`, `energy`, `rate`                                                                                                                                                                                            |
| `extrautils2:generator_ice`                   | Extra Utilities 2     | `input`, `energy`, `rate`                                                                                                                                                                                            |
| `extrautils2:generator_death`                 | Extra Utilities 2     | `input`, `energy`, `rate`                                                                                                                                                                                            |
| `extrautils2:generator_lava`                  | Extra Utilities 2     | `energy`, `rate`, `fluid`, `amount`                                                                                                                                                                                  |
| `extrautils2:generator_redstone`              | Extra Utilities 2     | `energy`, `rate`, `item`, `count`, `fluid`, `amount`                                                                                                                                                                 |
| `extrautils2:generator_slime`                 | Extra Utilities 2     | `energy`, `rate`, `item`, `count`, `item2`                                                                                                                                                                           |
| `extrautils2:grid_power`                      | Extra Utilities 2     | `generator`, `multiplier`, `scaling`, `basePower`                                                                                                                                                                    |
| `botania:apothecary`                          | Botania               | `output`, `inputs`                                                                                                                                                                                                   |
| `botania:brew`                                | Botania               | `brew`（内含 `incense?` 和 `bloodPendant?`）                                                                                                                                                                         |
| `botania:brew_recipe`                         | Botania               | `brew`, `inputs`                                                                                                                                                                                                     |
| `botania:elven_trade`                         | Botania               | `outputs`, `inputs`                                                                                                                                                                                                  |
| `botania:flower_menu`                         | Botania               | `key`                                                                                                                                                                                                                |
| `botania:flowers`                             | Botania               | `key`, `class`, `mod?`, `mini?`                                                                                                                                                                                      |
| `botania:knowledge`                           | Botania               | `id`, `color`, `autoUnlock`                                                                                                                                                                                          |
| `botania:lexicon_category`                    | Botania               | `name`, `icon`, `priority`                                                                                                                                                                                           |
| `botania:lexicon_entry`                       | Botania               | `name`, `category`, `icon?`, `priority?`, `knowledge?`                                                                                                                                                               |
| `botania:lexicon_page`                        | Botania               | `entry`, `type`, `name`, `index?`, `resource?`, `recipe?`, `output?`, `brew?`, `bottom?`                                                                                                                             |
| `botania:lexicon_mapping`                     | Botania               | `stack`, `entry`, `page`                                                                                                                                                                                             |
| `botania:magnet_block`                        | Botania               | `block`, `meta`                                                                                                                                                                                                      |
| `botania:magnet_item`                         | Botania               | `item`                                                                                                                                                                                                               |
| `botania:mana_alchemy`                        | Botania               | `output`, `input`, `mana`                                                                                                                                                                                            |
| `botania:mana_conjuration`                    | Botania               | `output`, `input`, `mana`                                                                                                                                                                                            |
| `botania:mana_infusion`                       | Botania               | `output`, `input`, `mana`, `catalyst?`                                                                                                                                                                               |
| `botania:orechid`                             | Botania               | `ore`, `weight`                                                                                                                                                                                                      |
| `botania:orechid_ignem`                       | Botania               | `ore`, `weight`                                                                                                                                                                                                      |
| `botania:pure_daisy`                          | Botania               | `input`, `output`, `time?`                                                                                                                                                                                           |
| `botania:rune_altar`                          | Botania               | `output`, `mana`, `inputs`                                                                                                                                                                                           |
| `botaniatweaks:agglomeration_multiblock`      | Botania Tweaks        | `inputs`, `output`, `mana?`, `colorStart?`, `colorEnd?`, `center?`, `edge?`, `corner?`, `all?`, `checker?`, `centerReplacement?`, `edgeReplacement?`, `cornerReplacement?`, `allReplacement?`, `checkerReplacement?` |
| `botaniatweaks:agglomeration_page`            | Botania Tweaks        | `entry`、`name`、`index?`，以及 `agglomeration_multiblock` 的全部键                                                                                                                                                  |
| `astralsorcery:altar`                         | Astral Sorcery        | `tier`, `id`, `output`, `rows`, `key`, `starlight?`, `constellation?`, `outer?`, `attunement_slots`, `constellation_slots`, `trait_slots`                                                                            |
| `astralsorcery:chalice_interaction`           | Astral Sorcery        | `probability`, `fluid1`, `fluid2`, `action`                                                                                                                                                                          |
| `astralsorcery:fountain`                      | Astral Sorcery        | `fluid`, `rarity`, `guaranteedAmount`, `additionalRandomAmount`                                                                                                                                                      |
| `astralsorcery:grindstone`                    | Astral Sorcery        | `recipe` (`input?`, `inputOre?`, `output`, `chance`, `doubleChance`)                                                                                                                                                 |
| `astralsorcery:infusion`                      | Astral Sorcery        | `output`, `input`, `consumptionChance?`, `chalices?`                                                                                                                                                                 |
| `astralsorcery:infusion_low`                  | Astral Sorcery        | `output`, `input`, `consumptionChance?`, `chalices?`                                                                                                                                                                 |
| `astralsorcery:light_transmutation`           | Astral Sorcery        | `transmutation`, `constellation?`                                                                                                                                                                                    |
| `astralsorcery:lightwell`                     | Astral Sorcery        | `catalyst`, `fluid`, `productionMultiplier`, `shatterMultiplier`, `color`                                                                                                                                            |
| `astralsorcery:constellation_map_effect`      | Astral Sorcery        | `constellation`, `enchantments`, `potions`                                                                                                                                                                           |
| `astralsorcery:aevitas_ore_perk`              | Astral Sorcery        | `ore`, `weight`                                                                                                                                                                                                      |
| `astralsorcery:mineralis_ritual`              | Astral Sorcery        | `ore`, `weight`                                                                                                                                                                                                      |
| `astralsorcery:treasure_shrine`               | Astral Sorcery        | `ore`, `weight`                                                                                                                                                                                                      |
| `astralsorcery:perk_void_trash_replacement`   | Astral Sorcery        | `ore`, `weight`                                                                                                                                                                                                      |
| `astralsorcery:research`                      | Astral Sorcery        | `op?`, `name`, `tab`, `x`, `z`, `icon?`, `texture?`, `pages`, `connections?`, `from`, `to`                                                                                                                           |
| `astralsorcery:constellation`                 | Astral Sorcery        | `type`, `name`, `color?`, `stars?`, `connections`, `phases?`, `signature?`, `constellation`                                                                                                                          |
| `astralsorcery:stage_level_cap`               | Astral Sorcery        | `stage`, `levelCap`                                                                                                                                                                                                  |
| `astralsorcery:stage_constellation`           | Astral Sorcery        | `stage`, `constellation`                                                                                                                                                                                             |
| `astralsorcery:perk_tree`                     | Astral Sorcery        | `op`, `perk`, `x`, `y`, `to`, `connect`, `modifiers`, `multiplier`, `cap?`, `xp?`                                                                                                                                    |
| `armorplus:workbench`                         | ArmorPlus             | `pattern`, `key`, `ingredients`, `output`, `mirrored?`                                                                                                                                                               |
| `armorplus:high_tech_bench`                   | ArmorPlus             | `pattern`, `key`, `ingredients`, `output`, `mirrored?`                                                                                                                                                               |
| `armorplus:ulti_tech_bench`                   | ArmorPlus             | `pattern`, `key`, `ingredients`, `output`, `mirrored?`                                                                                                                                                               |
| `armorplus:champion_bench`                    | ArmorPlus             | `pattern`, `key`, `ingredients`, `output`, `mirrored?`                                                                                                                                                               |
| `armorplus:lava_infuser`                      | ArmorPlus             | `input`, `output`, `xp?`                                                                                                                                                                                             |
| `avaritia:extreme_crafting`                   | Avaritia              | `pattern`, `key`, `ingredients`, `output`, `mirrored?`                                                                                                                                                               |
| `avaritia:compressor`                         | Avaritia              | `name`, `output`, `cost`, `absolute?`, `ingredients`                                                                                                                                                                 |
| `extendedcrafting:table`                      | Extended Crafting     | `pattern`, `key`, `ingredients`, `output`, `mirrored?`, `tier?`                                                                                                                                                      |
| `extendedcrafting:ender`                      | Extended Crafting     | `pattern`, `key`, `ingredients`, `output`, `mirrored?`, `time?`                                                                                                                                                      |
| `extendedcrafting:compression`                | Extended Crafting     | `output`, `input`, `inputCount`, `catalyst`, `consumeCatalyst?`, `powerCost`, `powerRate?`                                                                                                                           |
| `extendedcrafting:combination`                | Extended Crafting     | `output`, `cost`, `perTick?`, `input`, `pedestals`                                                                                                                                                                   |
| `betterwithmods:anvil`                        | Better With Mods      | `pattern`, `key`, `ingredients`, `output`, `mirrored?`                                                                                                                                                               |
| `pyrotech:campfire`                           | Pyrotech              | `name`, `output`, `input`, `ticks`                                                                                                                                                                                   |
| `pyrotech:anvil`                              | Pyrotech              | `name`, `output`, `input`, `hits`, `type`, `tier`, `inherit?`                                                                                                                                                        |
| `pyrotech:barrel`                             | Pyrotech              | `name`, `output`, `inputs`, `fluid`, `time`                                                                                                                                                                          |
| `pyrotech:chopping_block`                     | Pyrotech              | `name`, `output`, `input`, `chops?`, `quantities?`, `inherit?`                                                                                                                                                       |
| `pyrotech:compacting_bin`                     | Pyrotech              | `name`, `output`, `input`, `amount`, `toolUses?`, `inherit?`                                                                                                                                                         |
| `pyrotech:compost_bin`                        | Pyrotech              | `name`, `output`, `input`, `value?`                                                                                                                                                                                  |
| `pyrotech:crude_drying_rack`                  | Pyrotech              | `name`, `output`, `input`, `time`, `inherit?`                                                                                                                                                                        |
| `pyrotech:drying_rack`                        | Pyrotech              | `name`, `output`, `input`, `time`, `inherit?`                                                                                                                                                                        |
| `pyrotech:pit_kiln`                           | Pyrotech              | `name`, `output`, `input`, `time`, `failureChance`, `failureItems`, `inherit?`                                                                                                                                       |
| `pyrotech:soaking_pot`                        | Pyrotech              | `name`, `output`, `input`, `fluid`, `campfire`, `time`                                                                                                                                                               |
| `pyrotech:tanning_rack`                       | Pyrotech              | `name`, `output`, `input`, `rainFailureItem?`, `time`                                                                                                                                                                |
| `pyrotech:stone_kiln`                         | Pyrotech              | `name`, `output`, `input`, `time`, `failureChance`, `failureItems`, `inherit?`                                                                                                                                       |
| `pyrotech:brick_kiln`                         | Pyrotech              | `name`, `output`, `input`, `time`, `failureChance`, `failureItems`                                                                                                                                                   |
| `pyrotech:stone_oven`                         | Pyrotech              | `name`, `output`, `input`, `time?`, `inherit?`                                                                                                                                                                       |
| `pyrotech:brick_oven`                         | Pyrotech              | `name`, `output`, `input`, `time?`                                                                                                                                                                                   |
| `pyrotech:stone_crucible`                     | Pyrotech              | `name`, `output`, `input`, `time`, `inherit?`                                                                                                                                                                        |
| `pyrotech:brick_crucible`                     | Pyrotech              | `name`, `output`, `input`, `time`                                                                                                                                                                                    |
| `pyrotech:stone_sawmill`                      | Pyrotech              | `name`, `output`, `input`, `time`, `blade`, `woodChips`, `inherit?`                                                                                                                                                  |
| `pyrotech:brick_sawmill`                      | Pyrotech              | `name`, `output`, `input`, `time`, `blade`, `woodChips`                                                                                                                                                              |
| `pyrotech:worktable`                          | Pyrotech              | `name`, `recipe`, `tool?`, `toolDamage?`, `stages?`                                                                                                                                                                  |
| `pyrotech:worktable_blacklist`                | Pyrotech              | `recipe`                                                                                                                                                                                                             |
| `pyrotech:worktable_whitelist`                | Pyrotech              | `recipe`                                                                                                                                                                                                             |
| `pyrotech:pit_burn`                           | Pyrotech              | `name`, `output`, `inputMatcher`, `burnStages`, `totalBurnTimeTicks`, `fluidProduced?`, `failureChance`, `failureItems`, `requiresRefractoryBlocks`, `fluidLevelAffectsFailureChance`                                |
| `pyrotech:bloomery`                           | Pyrotech              | `name`, `output`, `input`, `burnTimeTicks?`, `experience?`, `failureChance?`, `bloomYieldMin?`, `bloomYieldMax?`, `slagCount`, `slagItem`, `failureItems`, `anvilTiers`, `langKey?`, `bloom?`, `inherit?`            |
| `pyrotech:wither_forge`                       | Pyrotech              | 与 `pyrotech:bloomery` 的键相同                                                                                                                                                                                      |
| `pyrotech:bloomery_anvil`                     | Pyrotech              | `name`, `output`, `input`, `hits`, `type`, `tiers`                                                                                                                                                                   |
| `pyrotech:wither_forge_anvil`                 | Pyrotech              | `name`, `output`, `input`, `hits`, `type`, `tiers`                                                                                                                                                                   |
| `pyrotech:mechanical_compacting_bin`          | Pyrotech              | `name`, `output`, `input`, `amount`, `toolUses`                                                                                                                                                                      |
| `pyrotech:stages`                             | Pyrotech              | `target`，设备名称；`stages`，阶段名称或 `and`、`or`、`not` 树                                                                                                                                                       |
| `pyrotech:lists`                              | Pyrotech              | `target`，八个列表名之一；`item`                                                                                                                                                                                     |
| `pyrotech:biome_speed`                        | Pyrotech              | `target`，`drying_rack` 或 `crude_drying_rack`；`biome`；`speed`                                                                                                                                                     |
| `pyrotech:fuel_modifier`                      | Pyrotech              | `target`，`bloomery` 或 `wither_forge`；`fuel`；`value`                                                                                                                                                              |
| `advancedmortars:mortar`                      | Advanced Mortars      | `types`, `output`, `duration`, `secondaryOutput?`, `secondaryChance?`, `inputs`                                                                                                                                      |
| `advancedrocketry:arc_furnace`                | Advanced Rocketry     | `inputs?`, `fluidInputs?`, `outputs?`, `fluidOutputs?`, `time`, `power`, `outputSize?`                                                                                                                               |
| `advancedrocketry:centrifuge`                 | Advanced Rocketry     | 与 `advancedrocketry:arc_furnace` 的键相同                                                                                                                                                                           |
| `advancedrocketry:chemical_reactor`           | Advanced Rocketry     | 与 `advancedrocketry:arc_furnace` 的键相同                                                                                                                                                                           |
| `advancedrocketry:crystallizer`               | Advanced Rocketry     | 与 `advancedrocketry:arc_furnace` 的键相同                                                                                                                                                                           |
| `advancedrocketry:cutting_machine`            | Advanced Rocketry     | 与 `advancedrocketry:arc_furnace` 的键相同                                                                                                                                                                           |
| `advancedrocketry:electrolyser`               | Advanced Rocketry     | 与 `advancedrocketry:arc_furnace` 的键相同                                                                                                                                                                           |
| `advancedrocketry:laser_etcher`               | Advanced Rocketry     | 与 `advancedrocketry:arc_furnace` 的键相同                                                                                                                                                                           |
| `advancedrocketry:lathe`                      | Advanced Rocketry     | 与 `advancedrocketry:arc_furnace` 的键相同                                                                                                                                                                           |
| `advancedrocketry:plate_press`                | Advanced Rocketry     | 与 `advancedrocketry:arc_furnace` 的键相同                                                                                                                                                                           |
| `advancedrocketry:precision_assembler`        | Advanced Rocketry     | 与 `advancedrocketry:arc_furnace` 的键相同                                                                                                                                                                           |
| `advancedrocketry:rolling_machine`            | Advanced Rocketry     | 与 `advancedrocketry:arc_furnace` 的键相同                                                                                                                                                                           |
| `aether:accessory`                            | The Aether            | `item`, `type`                                                                                                                                                                                                       |
| `aether:enchanter`                            | The Aether            | `input`, `output`, `time`                                                                                                                                                                                            |
| `aether:enchanter_fuel`                       | The Aether            | `fuel`, `time`                                                                                                                                                                                                       |
| `aether:freezer`                              | The Aether            | `input`, `output`, `time`                                                                                                                                                                                            |
| `aether:freezer_fuel`                         | The Aether            | `fuel`, `time`                                                                                                                                                                                                       |
| `alchemistry:atomizer`                        | Alchemistry           | `reversible?`, `input`, `output`                                                                                                                                                                                     |
| `alchemistry:combiner`                        | Alchemistry           | `output`, `inputs`, `gamestage?`                                                                                                                                                                                     |
| `alchemistry:dissolver`                       | Alchemistry           | `input`, `reversible?`, `outputs`                                                                                                                                                                                    |
| `alchemistry:electrolyzer`                    | Alchemistry           | `input`, `electrolyte?`, `consumption?`, `outputs`, `chances?`                                                                                                                                                       |
| `alchemistry:evaporator`                      | Alchemistry           | `input`, `output`                                                                                                                                                                                                    |
| `alchemistry:liquifier`                       | Alchemistry           | `input`, `output`                                                                                                                                                                                                    |
| `arcanearchives:gem_cutting_table`            | Arcane Archives       | `recipe`，一个含 `name`、`result` 和 `ingredients` 的对象，`ingredients` 为含 `stack` 的对象列表，`stack` 为物品或 `#ore` 名称，可带可选的 `* amount`                                                                |
| `arcaneworld:ritual_arena`                    | Arcane World          | `name`, `key`, `entity`, `ingredients`                                                                                                                                                                               |
| `arcaneworld:ritual_command`                  | Arcane World          | `name`, `key`, `commands`, `ingredients`；仅可添加                                                                                                                                                                   |
| `arcaneworld:ritual_create_item`              | Arcane World          | `name`, `key`, `result`, `ingredients`                                                                                                                                                                               |
| `arcaneworld:ritual_dragon_breath`            | Arcane World          | `name`, `key`, `ingredients`                                                                                                                                                                                         |
| `arcaneworld:ritual_dungeon`                  | Arcane World          | `name`, `key`, `ingredients`                                                                                                                                                                                         |
| `arcaneworld:ritual_summon`                   | Arcane World          | `name`, `key`, `entity`, `ingredients`                                                                                                                                                                               |
| `arcaneworld:ritual_time`                     | Arcane World          | `name`, `key`, `time`, `ingredients`                                                                                                                                                                                 |
| `arcaneworld:ritual_weather`                  | Arcane World          | `name`, `key`, `weather`, `ingredients`                                                                                                                                                                              |
| `atum:kiln`                                   | Atum                  | `name`, `input`, `output`, `experience`                                                                                                                                                                              |
| `atum:kiln_ore`                               | Atum                  | `name`, `input`, `output`, `experience`                                                                                                                                                                              |
| `atum:quern`                                  | Atum                  | `name`, `input`, `output`, `rotations`                                                                                                                                                                               |
| `atum:quern_ore`                              | Atum                  | `name`, `input`, `output`, `rotations`                                                                                                                                                                               |
| `atum:spinning_wheel`                         | Atum                  | `name`, `input`, `output`, `rotations`                                                                                                                                                                               |
| `atum:spinning_wheel_ore`                     | Atum                  | `name`, `input`, `output`, `rotations`                                                                                                                                                                               |
| `betterwithaddons:drying_box`                 | Better With Addons    | `input`, `output`                                                                                                                                                                                                    |
| `betterwithaddons:fire_net`                   | Better With Addons    | `outputs`, `input`, `sand?`                                                                                                                                                                                          |
| `betterwithaddons:infuser`                    | Better With Addons    | `recipe`, `spirits`                                                                                                                                                                                                  |
| `betterwithaddons:lure_tree`                  | Better With Addons    | `stack`, `amount`                                                                                                                                                                                                    |
| `betterwithaddons:packing`                    | Better With Addons    | `output`, `jeiOutput?`, `input`；需要 Better With Mods 的 CondensedOutputs 模块                                                                                                                                      |
| `betterwithaddons:rotting`                    | Better With Addons    | `match`, `time`, `baseName`, `rotted`                                                                                                                                                                                |
| `betterwithaddons:sand_net`                   | Better With Addons    | `outputs`, `input`, `sand?`                                                                                                                                                                                          |
| `betterwithaddons:soaking_box`                | Better With Addons    | `input`, `output`                                                                                                                                                                                                    |
| `betterwithaddons:spindle`                    | Better With Addons    | `outputs`, `input`, `consumesSpindle`；需要 Better With Mods 的 CondensedOutputs 模块                                                                                                                                |
| `betterwithaddons:tatara`                     | Better With Addons    | `input`, `output`                                                                                                                                                                                                    |
| `betterwithaddons:transmutation`              | Better With Addons    | `input`, `spirits`, `output`                                                                                                                                                                                         |
| `betterwithaddons:water_net`                  | Better With Addons    | `outputs`, `input`, `sand?`                                                                                                                                                                                          |
| `thebetweenlands:animator`                    | The Betweenlands      | `input`, `fuel`, `life`, `result`                                                                                                                                                                                    |
| `thebetweenlands:compost`                     | The Betweenlands      | `amount`, `time`, `input`                                                                                                                                                                                            |
| `thebetweenlands:crab_pot_bubbler`            | The Betweenlands      | `output`, `input`                                                                                                                                                                                                    |
| `thebetweenlands:crab_pot_silt`               | The Betweenlands      | `output`, `input`                                                                                                                                                                                                    |
| `thebetweenlands:druid_altar`                 | The Betweenlands      | `input1`, `input2`, `input3`, `input4`, `output`                                                                                                                                                                     |
| `thebetweenlands:pestle_mortar`               | The Betweenlands      | `output`, `input`                                                                                                                                                                                                    |
| `thebetweenlands:purifier`                    | The Betweenlands      | `output`, `input`                                                                                                                                                                                                    |
| `thebetweenlands:smoking_rack`                | The Betweenlands      | `output`, `time`, `input`                                                                                                                                                                                            |
| `thebetweenlands:steeping_pot`                | The Betweenlands      | `output`, `fluid`, `input`                                                                                                                                                                                           |
| `quarryplus:workbench`                        | Quarry Plus           | `name`, `output`, `energy`, `inputs`                                                                                                                                                                                 |
| `astralsorcery:light_transmutation_block`     | Astral Sorcery        | `input`, `output`, `inputDisplay`, `outputDisplay?`, `cost`, `constellation?`                                                                                                                                        |
| `astralsorcery:lightwell_nocolor`             | Astral Sorcery        | `catalyst`, `fluid`, `productionMultiplier`, `shatterMultiplier`                                                                                                                                                     |
| `betterwithaddons:lure_tree_blacklist`        | Better With Addons    | `entity`                                                                                                                                                                                                             |
| `betterwithmods:cauldron`                     | Better With Mods      | `input`, `output`, `heat?`, `ignoreHeat?`, `priority?`                                                                                                                                                               |
| `betterwithmods:crucible`                     | Better With Mods      | `input`, `output`, `heat?`, `ignoreHeat?`, `priority?`                                                                                                                                                               |
| `betterwithmods:heat`                         | Better With Mods      | `input`, `heat`                                                                                                                                                                                                      |
| `betterwithmods:hopper`                       | Better With Mods      | `name`, `input`, `output?`, `inWorldItemOutput?`                                                                                                                                                                     |
| `betterwithmods:hopper_filters`               | Better With Mods      | `name`, `filter`, `filtered?`                                                                                                                                                                                        |
| `betterwithmods:kiln`                         | Better With Mods      | `input`, `output`, `heat?`, `ignoreHeat?`                                                                                                                                                                            |
| `betterwithmods:mill`                         | Better With Mods      | `input`, `output`, `sound?`, `ticks?`, `priority?`                                                                                                                                                                   |
| `betterwithmods:saw`                          | Better With Mods      | `input`, `output`                                                                                                                                                                                                    |
| `betterwithmods:turntable`                    | Better With Mods      | `input`, `output?`, `outputBlock?`, `rotations?`                                                                                                                                                                     |
| `bloodmagic:alchemy_array_catalyst`           | Blood Magic           | 无（仅可移除）                                                                                                                                                                                                       |
| `bloodmagic:tranquility_block`                | Blood Magic           | `block`, `tranquility`                                                                                                                                                                                               |
| `enderio:sagmill_grinding`                    | Ender IO              | `input`, `duration`, `chance?`, `power?`, `grinding?`                                                                                                                                                                |
| `forestry:fermenter_ore`                      | Forestry              | `resource`, `fermentationValue?`, `modifier?`, `output`, `liquid?`                                                                                                                                                   |
| `ic2classic:canner_effect`                    | IC2 Classic           | `item`, `effect`                                                                                                                                                                                                     |
| `ic2classic:canner_repair`                    | IC2 Classic           | `item`, `meta?`, `input`, `amount?`, `effect`                                                                                                                                                                        |
| `inspirations:anvil_breaking`                 | Inspirations          | 不可添加                                                                                                                                                                                                             |
| `inspirations:anvil_smashing`                 | Inspirations          | `input`, `output`                                                                                                                                                                                                    |
| `inspirations:anvil_smashing_blocks`          | Inspirations          | `input`, `output`                                                                                                                                                                                                    |
| `inspirations:cauldron_brewing`               | Inspirations          | `inputPotion`, `input`, `outputPotion`                                                                                                                                                                               |
| `inspirations:cauldron_dye`                   | Inspirations          | `input`, `dye`, `output`, `levels`                                                                                                                                                                                   |
| `inspirations:cauldron_fill`                  | Inspirations          | `input`, `fluidInput`, `amount`, `output`, `boiling?`, `sound`                                                                                                                                                       |
| `inspirations:cauldron_mix`                   | Inspirations          | `fluidInput`, `secondFluidInput`, `output`                                                                                                                                                                           |
| `inspirations:cauldron_potion`                | Inspirations          | `input`, `inputPotion`, `output`, `levels`, `boiling?`                                                                                                                                                               |
| `inspirations:cauldron_standard`              | Inspirations          | `input`, `fluidInput`, `output`, `boiling?`, `levels`, `sound`                                                                                                                                                       |
| `inspirations:cauldron_transform`             | Inspirations          | `input`, `fluidInput`, `fluidOutput`, `boiling?`, `levels`                                                                                                                                                           |
| `integrateddynamics:drying_basin`             | Integrated Dynamics   | `input?`, `input_fluid?`, `input_amount?`, `output?`, `output_fluid?`, `output_amount?`, `duration?`                                                                                                                 |
| `integrateddynamics:mechanical_drying_basin`  | Integrated Dynamics   | `input?`, `input_fluid?`, `input_amount?`, `output?`, `output_fluid?`, `output_amount?`, `duration?`                                                                                                                 |
| `integrateddynamics:mechanical_squeezer`      | Integrated Dynamics   | `input`, `outputs?`, `fluid?`, `amount?`, `duration?`                                                                                                                                                                |
| `integrateddynamics:squeezer`                 | Integrated Dynamics   | `input`, `outputs?`, `fluid?`, `amount?`                                                                                                                                                                             |
| `lazyae2:aggregator`                          | LazyAE2               | `inputs`, `output`                                                                                                                                                                                                   |
| `lazyae2:centrifuge`                          | LazyAE2               | `input`, `output`                                                                                                                                                                                                    |
| `lazyae2:energizer`                           | LazyAE2               | `input`, `output`, `energy`                                                                                                                                                                                          |
| `lazyae2:etcher`                              | LazyAE2               | `input`, `top?`, `bottom?`, `output`                                                                                                                                                                                 |
| `lightningcraft:crusher`                      | LightningCraft        | `input`, `output`                                                                                                                                                                                                    |
| `lightningcraft:infusion`                     | LightningCraft        | `center`, `inputs?`, `output`, `le?`, `nbt_sensitive?`                                                                                                                                                               |
| `lightningcraft:transformation`               | LightningCraft        | `inputs`, `output`                                                                                                                                                                                                   |
| `magneticraft:crushing_table`                 | Magneticraft          | `input`, `output`                                                                                                                                                                                                    |
| `magneticraft:gasification_unit`              | Magneticraft          | `input`, `output?`, `fluidOutput?`, `duration`, `minTemperature?`                                                                                                                                                    |
| `magneticraft:grinder`                        | Magneticraft          | `input`, `output`, `secondary?`, `chance?`, `ticks`                                                                                                                                                                  |
| `magneticraft:hydraulic_press`                | Magneticraft          | `input`, `output`, `ticks`, `mode?`                                                                                                                                                                                  |
| `magneticraft:oil_heater`                     | Magneticraft          | `fluidInput`, `fluidOutput`, `duration`, `minTemperature?`                                                                                                                                                           |
| `magneticraft:refinery`                       | Magneticraft          | `fluidInput`, `fluidOutput`, `fluidOutput2?`, `fluidOutput3?`, `duration`                                                                                                                                            |
| `magneticraft:sieve`                          | Magneticraft          | `input`, `outputs`, `duration`                                                                                                                                                                                       |
| `magneticraft:sluice_box`                     | Magneticraft          | `input`, `outputs`                                                                                                                                                                                                   |
| `magneticraft:thermopile`                     | Magneticraft          | `state`, `temperature?`, `conductivity?`                                                                                                                                                                             |
| `mysticalagriculture:reprocessor`             | Mystical Agriculture  | `output`, `input`                                                                                                                                                                                                    |
| `naturesaura:altar`                           | Nature's Aura         | `name?`, `input`, `output`, `catalyst?`, `aura`, `time`                                                                                                                                                              |
| `naturesaura:offering`                        | Nature's Aura         | `name?`, `input`, `catalyst`, `output`                                                                                                                                                                               |
| `naturesaura:ritual`                          | Nature's Aura         | `name?`, `sapling`, `output`, `time`, `input`                                                                                                                                                                        |
| `naturesaura:spawning`                        | Nature's Aura         | `name?`, `entity`, `aura`, `time`, `input`                                                                                                                                                                           |
| `pneumaticcraft:amadron_periodic`             | PneumaticCraft        | `input?`, `fluid_input?`, `output?`, `fluid_output?`                                                                                                                                                                 |
| `pneumaticcraft:amadron_static`               | PneumaticCraft        | `input?`, `fluid_input?`, `output?`, `fluid_output?`                                                                                                                                                                 |
| `pneumaticcraft:assembly_drill`               | PneumaticCraft        | `input`, `output`                                                                                                                                                                                                    |
| `pneumaticcraft:assembly_laser`               | PneumaticCraft        | `input`, `output`                                                                                                                                                                                                    |
| `pneumaticcraft:explosion`                    | PneumaticCraft        | `input`, `output`, `loss_rate?`                                                                                                                                                                                      |
| `pneumaticcraft:heat_frame_cooling`           | PneumaticCraft        | `input`, `output`                                                                                                                                                                                                    |
| `pneumaticcraft:liquid_fuel`                  | PneumaticCraft        | `fluid_input`, `pressure`                                                                                                                                                                                            |
| `pneumaticcraft:plastic_mixer`                | PneumaticCraft        | `fluid_input`, `output`, `meta?`, `required_temperature?`, `allow_melting?`, `allow_solidifying?`, `use_dye?`                                                                                                        |
| `pneumaticcraft:pressure_chamber`             | PneumaticCraft        | `inputs`, `pressure`, `outputs`                                                                                                                                                                                      |
| `pneumaticcraft:refinery`                     | PneumaticCraft        | `temperature?`, `input`, `outputs`                                                                                                                                                                                   |
| `pneumaticcraft:thermopneumatic`              | PneumaticCraft        | `input?`, `fluid_input`, `fluid_output`, `pressure?`, `required_temperature?`                                                                                                                                        |
| `pneumaticcraft:xp_fluid`                     | PneumaticCraft        | `fluid_input`, `ratio`                                                                                                                                                                                               |
| `primaltech:clay_kiln`                        | Primal Tech           | `input`, `output`, `cookTime?`                                                                                                                                                                                       |
| `primaltech:stone_anvil`                      | Primal Tech           | `input`, `output`                                                                                                                                                                                                    |
| `primaltech:water_saw`                        | Primal Tech           | `input`, `output`, `choppingTime?`                                                                                                                                                                                   |
| `primaltech:wooden_basin`                     | Primal Tech           | `inputs`, `fluid`, `amount?`, `output`                                                                                                                                                                               |
| `prodigytech:atomic_reshaper`                 | ProdigyTech           | `input`, `outputs`, `weights?`, `time?`, `primordium`                                                                                                                                                                |
| `prodigytech:dampener`                        | ProdigyTech           | `input`, `power`                                                                                                                                                                                                     |
| `prodigytech:explosion_furnace`               | ProdigyTech           | `input`, `reagent?`, `output`, `power`, `craft_per_reagent?`                                                                                                                                                         |
| `prodigytech:explosive`                       | ProdigyTech           | `input`, `power`                                                                                                                                                                                                     |
| `prodigytech:heat_sawmill`                    | ProdigyTech           | `input`, `output`, `time?`, `secondary?`, `chance?`                                                                                                                                                                  |
| `prodigytech:magnetic_reassembler`            | ProdigyTech           | `input`, `output`, `time?`                                                                                                                                                                                           |
| `prodigytech:ore_refinery`                    | ProdigyTech           | `input`, `output`, `time?`, `secondary?`, `chance?`                                                                                                                                                                  |
| `prodigytech:primordialis_reactor`            | ProdigyTech           | `input`                                                                                                                                                                                                              |
| `prodigytech:rotary_grinder`                  | ProdigyTech           | `input`, `output`, `time?`                                                                                                                                                                                           |
| `prodigytech:solderer`                        | ProdigyTech           | `pattern`, `input?`, `output`, `gold`, `time?`                                                                                                                                                                       |
| `prodigytech:zorra_bow`                       | ProdigyTech           | `enchantment`, `level`                                                                                                                                                                                               |
| `prodigytech:zorra_sword`                     | ProdigyTech           | `enchantment`, `level`                                                                                                                                                                                               |
| `projecte:entity_randomizer_mobs`             | ProjectE              | `entity`                                                                                                                                                                                                             |
| `projecte:entity_randomizer_peacefuls`        | ProjectE              | `entity`                                                                                                                                                                                                             |
| `projecte:world_transmutation`                | ProjectE              | `input`, `output`, `alt?`                                                                                                                                                                                            |
| `randomthings:anvil`                          | Random Things         | `first`, `second`, `output`, `cost`                                                                                                                                                                                  |
| `randomthings:imbuing`                        | Random Things         | `main`, `inputs`, `output`                                                                                                                                                                                           |
| `roots:animal_harvest`                        | Roots                 | `name?`, `entity`                                                                                                                                                                                                    |
| `roots:animal_harvest_fish`                   | Roots                 | `name?`, `output`, `weight`                                                                                                                                                                                          |
| `roots:bark_carving`                          | Roots                 | `name?`, `input`, `output`                                                                                                                                                                                           |
| `roots:chrysopoeia`                           | Roots                 | `name?`, `input`, `output`                                                                                                                                                                                           |
| `roots:fey_crafter`                           | Roots                 | `name?`, `output`, `xp?`, `inputs`                                                                                                                                                                                   |
| `roots:flower_generation`                     | Roots                 | `name?`, `flower`, `allowedSoils?`                                                                                                                                                                                   |
| `roots:life_essence`                          | Roots                 | `entity`                                                                                                                                                                                                             |
| `roots:modifiers`                             | Roots                 | `modifier?`, `spell?`, `disable_all?`                                                                                                                                                                                |
| `roots:mortar`                                | Roots                 | `name?`, `output`, `inputs`, `red1?`, `green1?`, `blue1?`, `red2?`, `green2?`, `blue2?`, `generate?`                                                                                                                 |
| `roots:moss`                                  | Roots                 | `input`, `output`                                                                                                                                                                                                    |
| `roots:pacifist`                              | Roots                 | `name?`, `entity`                                                                                                                                                                                                    |
| `roots:pyre`                                  | Roots                 | `name?`, `output`, `xp?`, `inputs`, `burnTime?`                                                                                                                                                                      |
| `roots:rituals`                               | Roots                 | `ritual?`, `recipe?`, `disabled?`, `properties?`, `disable_all?`                                                                                                                                                     |
| `roots:runic_shear_block`                     | Roots                 | `name?`, `state`, `replacement`, `output`, `display?`                                                                                                                                                                |
| `roots:runic_shear_entity`                    | Roots                 | `name?`, `entity`, `output`, `cooldown?`                                                                                                                                                                             |
| `roots:spells`                                | Roots                 | `spell?`, `recipe?`, `disabled?`, `properties?`, `sound?`, `costs?`, `clear_costs?`, `disable_all?`                                                                                                                  |
| `roots:summon_creature`                       | Roots                 | `name?`, `entity`, `inputs`                                                                                                                                                                                          |
| `roots:transmutation`                         | Roots                 | `name?`, `start`, `state?`, `output?`, `condition?`                                                                                                                                                                  |
| `rustic:alchemy`                              | Rustic                | `inputs`, `output?`, `effect?`, `fluid?`, `amount?`, `time?`, `advanced?`, `modifier?`, `bottle?`                                                                                                                    |
| `rustic:brewing_barrel`                       | Rustic                | `output`, `input`                                                                                                                                                                                                    |
| `rustic:crushing_tub`                         | Rustic                | `input`, `fluid`, `amount`, `byproduct?`                                                                                                                                                                             |
| `rustic:evaporating_basin`                    | Rustic                | `fluid`, `amount`, `output`, `time?`                                                                                                                                                                                 |
| `silentgems:chaos_altar`                      | Silent's Gems         | `output`, `cost`, `catalyst?`, `input`                                                                                                                                                                               |
| `tcomplement:high_oven`                       | Tinkers' Complement   | `input`, `output`, `amount`, `temperature?`, `time?`                                                                                                                                                                 |
| `tcomplement:high_oven_fuel`                  | Tinkers' Complement   | `input`, `time?`, `rate?`                                                                                                                                                                                            |
| `tcomplement:high_oven_heating`               | Tinkers' Complement   | `input`, `output`, `temperature?`, `time?`                                                                                                                                                                           |
| `tcomplement:high_oven_mixing`                | Tinkers' Complement   | `input`, `input_amount`, `output`, `output_amount`, `temperature?`, `time?`, `oxidizer?`, `oxidizer_chance?`, `reducer?`, `reducer_chance?`, `purifier?`, `purifier_chance?`                                         |
| `tcomplement:melter`                          | Tinkers' Complement   | `input`, `output`, `amount`, `temperature?`, `time?`                                                                                                                                                                 |
| `tcomplement:melter_blacklist`                | Tinkers' Complement   | `input`                                                                                                                                                                                                              |
| `techreborn:alloy_smelter`                    | Tech Reborn           | `input`, `output`, `time`, `perTick`                                                                                                                                                                                 |
| `techreborn:assembling_machine`               | Tech Reborn           | `input`, `output`, `time`, `perTick`                                                                                                                                                                                 |
| `techreborn:blast_furnace`                    | Tech Reborn           | `input`, `output`, `time?`, `perTick?`, `neededHeat?`                                                                                                                                                                |
| `techreborn:centrifuge`                       | Tech Reborn           | `input`, `output`, `time`, `perTick`                                                                                                                                                                                 |
| `techreborn:chemical_reactor`                 | Tech Reborn           | `input`, `output`, `time`, `perTick`                                                                                                                                                                                 |
| `techreborn:compressor`                       | Tech Reborn           | `input`, `output`, `time`, `perTick`                                                                                                                                                                                 |
| `techreborn:distillation_tower`               | Tech Reborn           | `input`, `output`, `time?`, `perTick?`, `oreDict?`                                                                                                                                                                   |
| `techreborn:extractor`                        | Tech Reborn           | `input`, `output`, `time`, `perTick`                                                                                                                                                                                 |
| `techreborn:fluid_replicator`                 | Tech Reborn           | `fluidOutput`, `matter?`, `time?`, `perTick?`                                                                                                                                                                        |
| `techreborn:fuel_diesel_generator`            | Tech Reborn           | `fluidInput`, `energy`, `perTick`                                                                                                                                                                                    |
| `techreborn:fuel_gas_turbine`                 | Tech Reborn           | `fluidInput`, `energy`, `perTick`                                                                                                                                                                                    |
| `techreborn:fuel_plasma_generator`            | Tech Reborn           | `fluidInput`, `energy`, `perTick`                                                                                                                                                                                    |
| `techreborn:fuel_semi_fluid_generator`        | Tech Reborn           | `fluidInput`, `energy`, `perTick`                                                                                                                                                                                    |
| `techreborn:fuel_thermal_generator`           | Tech Reborn           | `fluidInput`, `energy`, `perTick`                                                                                                                                                                                    |
| `techreborn:fusion_reactor`                   | Tech Reborn           | `input`, `output`, `start?`, `time?`, `perTick?`, `size?`                                                                                                                                                            |
| `techreborn:grinder`                          | Tech Reborn           | `input`, `output`, `time`, `perTick`                                                                                                                                                                                 |
| `techreborn:implosion_compressor`             | Tech Reborn           | `input`, `output`, `time?`, `perTick?`                                                                                                                                                                               |
| `techreborn:industrial_electrolyzer`          | Tech Reborn           | `input`, `output`, `time?`, `perTick?`, `oreDict?`                                                                                                                                                                   |
| `techreborn:industrial_grinder`               | Tech Reborn           | `input`, `output`, `fluidInput`, `time?`, `perTick?`, `oreDict?`                                                                                                                                                     |
| `techreborn:industrial_sawmill`               | Tech Reborn           | `input`, `output`, `fluidInput`, `time?`, `perTick?`, `oreDict?`                                                                                                                                                     |
| `techreborn:plate_bending_machine`            | Tech Reborn           | `input`, `output`, `time`, `perTick`                                                                                                                                                                                 |
| `techreborn:rolling_machine`                  | Tech Reborn           | `pattern?`, `key?`, `ingredients?`, `output`, `mirrored?`                                                                                                                                                            |
| `techreborn:scrapbox`                         | Tech Reborn           | `output`, `time?`, `perTick?`                                                                                                                                                                                        |
| `techreborn:solid_canning_machine`            | Tech Reborn           | `input`, `output`, `time`, `perTick`                                                                                                                                                                                 |
| `techreborn:vacuum_freezer`                   | Tech Reborn           | `input`, `output`, `time?`, `perTick?`                                                                                                                                                                               |
| `techreborn:wire_mill`                        | Tech Reborn           | `input`, `output`, `time`, `perTick`                                                                                                                                                                                 |
| `thaumcraft:arcane_shaped`                    | Thaumcraft            | `output`, `pattern`, `mirrored?`, `key?`, `vis?`, `crystals?`, `research?`, `name?`, `replace?`                                                                                                                      |
| `thaumcraft:arcane_shapeless`                 | Thaumcraft            | `output`, `inputs`, `vis?`, `crystals?`, `research?`, `name?`, `replace?`                                                                                                                                            |
| `thaumcraft:aspect`                           | Thaumcraft            | `tag`, `chatColor?`, `blend?`, `components?`, `image?`                                                                                                                                                               |
| `thaumcraft:crucible`                         | Thaumcraft            | `output`, `catalyst`, `aspects`, `research?`, `name?`                                                                                                                                                                |
| `thaumcraft:dust_trigger_block`               | Thaumcraft            | `research`, `block`, `output`                                                                                                                                                                                        |
| `thaumcraft:dust_trigger_ore`                 | Thaumcraft            | `research`, `ore`, `output`                                                                                                                                                                                          |
| `thaumcraft:entity_aspects`                   | Thaumcraft            | `entity`, `strip?`, `aspects?`                                                                                                                                                                                       |
| `thaumcraft:infusion`                         | Thaumcraft            | `output`, `instability?`, `aspects?`, `main`, `inputs`, `research?`, `name?`                                                                                                                                         |
| `thaumcraft:loot_bag_common`                  | Thaumcraft            | `item`, `weight`                                                                                                                                                                                                     |
| `thaumcraft:loot_bag_rare`                    | Thaumcraft            | `item`, `weight`                                                                                                                                                                                                     |
| `thaumcraft:loot_bag_uncommon`                | Thaumcraft            | `item`, `weight`                                                                                                                                                                                                     |
| `thaumcraft:object_aspects`                   | Thaumcraft            | `object`, `strip?`, `aspects?`                                                                                                                                                                                       |
| `thaumcraft:research_category`                | Thaumcraft            | `key`, `researchKey?`, `formula?`, `icon`, `background`, `background2?`, `location?`                                                                                                                                 |
| `thaumcraft:scannable`                        | Thaumcraft            | `item?`, `block?`, `entity?`, `material?`, `enchantment?`, `potion?`, `inherited?`, `nbt?`, `research?`                                                                                                              |
| `thaumcraft:smelting_bonus`                   | Thaumcraft            | `input`, `output`, `chance?`                                                                                                                                                                                         |
| `thaumcraft:warp`                             | Thaumcraft            | `item`, `amount`                                                                                                                                                                                                     |
| `theaurorian:moonlight_forge`                 | The Aurorian          | `input1`, `input2`, `output`                                                                                                                                                                                         |
| `theaurorian:scrapper`                        | The Aurorian          | `input`, `output`                                                                                                                                                                                                    |
| `thebetweenlands:steeping_pot_accepted`       | The Betweenlands      | `stack`                                                                                                                                                                                                              |
| `thebetweenlands:steeping_pot_fluid`          | The Betweenlands      | `fluidOutput`, `meta?`, `fluid`, `input`                                                                                                                                                                             |
| `thermalexpansion:arcana`                     | Thermal Expansion     | `input`                                                                                                                                                                                                              |
| `thermalexpansion:bio_fuel`                   | Thermal Expansion     | `input`                                                                                                                                                                                                              |
| `thermalexpansion:brewer`                     | Thermal Expansion     | `energy?`, `input`, `inputFluid`, `outputFluid`                                                                                                                                                                      |
| `thermalexpansion:centrifuge`                 | Thermal Expansion     | `energy?`, `input`, `output`, `chance`, `fluid?`                                                                                                                                                                     |
| `thermalexpansion:centrifuge_mobs`            | Thermal Expansion     | `entity`, `xp?`, `energy?`, `output`, `chance`, `fluid?`, or `input`, `output`, `chance`, `energy?`, `fluid?`                                                                                                        |
| `thermalexpansion:charger`                    | Thermal Expansion     | `energy?`, `input`, `output`                                                                                                                                                                                         |
| `thermalexpansion:compactor_all`              | Thermal Expansion     | `input`, `output`, `energy?`, `mode?`                                                                                                                                                                                |
| `thermalexpansion:compactor_coin`             | Thermal Expansion     | `input`, `output`, `energy?`, `mode?`                                                                                                                                                                                |
| `thermalexpansion:compactor_gear`             | Thermal Expansion     | `input`, `output`, `energy?`, `mode?`                                                                                                                                                                                |
| `thermalexpansion:compactor_plate`            | Thermal Expansion     | `input`, `output`, `energy?`, `mode?`                                                                                                                                                                                |
| `thermalexpansion:crucible`                   | Thermal Expansion     | `energy?`, `input`, `output`                                                                                                                                                                                         |
| `thermalexpansion:enchanter`                  | Thermal Expansion     | `energy?`, `primaryInput`, `secondaryInput`, `output`, `experience?`, `type?`                                                                                                                                        |
| `thermalexpansion:factorizer`                 | Thermal Expansion     | `input`, `output`, `reverse?`                                                                                                                                                                                        |
| `thermalexpansion:factorizer_reverse`         | Thermal Expansion     | `input`, `output`, `reverse?`                                                                                                                                                                                        |
| `thermalexpansion:fertilizer`                 | Thermal Expansion     | `input`                                                                                                                                                                                                              |
| `thermalexpansion:flux`                       | Thermal Expansion     | `input`                                                                                                                                                                                                              |
| `thermalexpansion:food`                       | Thermal Expansion     | `input`                                                                                                                                                                                                              |
| `thermalexpansion:fossil_fuel`                | Thermal Expansion     | `input`                                                                                                                                                                                                              |
| `thermalexpansion:furnace`                    | Thermal Expansion     | `energy?`, `input`, `output`                                                                                                                                                                                         |
| `thermalexpansion:furnace_pyrolysis`          | Thermal Expansion     | `energy?`, `input`, `output`, `creosote?`                                                                                                                                                                            |
| `thermalexpansion:insolator`                  | Thermal Expansion     | `energy?`, `primary`, `secondary`, `output`, `water?`, `byproduct?`, `chance?`, `type?`                                                                                                                              |
| `thermalexpansion:pulverizer`                 | Thermal Expansion     | `energy?`, `input`, `output`, `secondary?`, `chance?`                                                                                                                                                                |
| `thermalexpansion:reactant`                   | Thermal Expansion     | `reactant`, `fluid`, `energy?`                                                                                                                                                                                       |
| `thermalexpansion:reactant_elemental`         | Thermal Expansion     | `reactant`, `fluid`, `energy`                                                                                                                                                                                        |
| `thermalexpansion:reactant_fluid_elemental`   | Thermal Expansion     | `input`                                                                                                                                                                                                              |
| `thermalexpansion:refinery`                   | Thermal Expansion     | `energy?`, `input`, `output`, `item?`, `chance?`                                                                                                                                                                     |
| `thermalexpansion:refinery_potion`            | Thermal Expansion     | `energy?`, `input`, `output`, `item?`, `chance?`                                                                                                                                                                     |
| `thermalexpansion:sawmill`                    | Thermal Expansion     | `energy?`, `input`, `output`, `secondary?`, `chance?`                                                                                                                                                                |
| `thermalexpansion:smelter`                    | Thermal Expansion     | `energy?`, `primaryInput`, `secondaryInput`, `primaryOutput`, `secondaryOutput?`, `secondaryChance?`                                                                                                                 |
| `thermalexpansion:transposer_extract`         | Thermal Expansion     | `energy?`, `input`, `output?`, `fluid`, `chance?`, `reversible?`                                                                                                                                                     |
| `thermalexpansion:transposer_fill`            | Thermal Expansion     | `energy?`, `input`, `output?`, `fluid`, `chance?`, `reversible?`                                                                                                                                                     |
| `woot:anvil`                                  | Woot                  | `output`, `base`, `inputs`, `preserveBase?`                                                                                                                                                                          |
| `woot:drops`                                  | Woot                  | `name`, `tag?`, `output`, `chance`, `size`                                                                                                                                                                           |
| `woot:mob_config`                             | Woot                  | `name`, `tag?`, `value`, `key`                                                                                                                                                                                       |
| `woot:policy`                                 | Woot                  | `list`, `value`, `tag?`                                                                                                                                                                                              |
| `woot:spawning`                               | Woot                  | `name`, `tag?`, `items?`, `fluids?`                                                                                                                                                                                  |

bloomery 或 wither forge 的配方需要在 `pyrotech:bloomery_anvil` 或 `pyrotech:wither_forge_anvil` 中有另一条相同 `name` 的条目，否则其海绵铁块无法被锤打。移除配方时须从两个桥中都移除。`inherit: true` 的 bloomery 条目还会添加 wither forge 配方及其砧配方，否则不复制任何内容。`fluidProduced` 和 `langKey` 总是要写出：流体或文本，或用 `null` 表示无（`langKey` 为 `null` 时取输入的键）。工作台桥添加配方时不需要工具，`mirrored: false` 可使有序配方不匹配其镜像。

`inherit` 成员默认为 `false`，设置后会把配方同样加入后续的各级，与 CraftTweaker 的 `inherit` 相同。副本命名为 `<namespace>:<source machine>/<name>`，因此晾晒架配方 `rdpl:x` 在石窑中为 `rdpl:drying_rack/x`，在砖窑中为 `rdpl:stone_oven/drying_rack/x`。只有花岗岩砧的配方会被传递（到铁质和黑曜石砧），铁质砧的配方只传到黑曜石砧。bloomery 配方还会获得其 wither forge 砧配方，锤击次数取自 Pyrotech 配置。砧板配方会变成四个石制锯木厂配方，每个刀刃等级一个，命名为 `pyrotech:chopping_block/<name>_tier_0` 至 `_tier_3`，并各自复制到砖制锯木厂；两个整合包以相同路径添加砧板配方会冲突。Pyrotech 模块关闭的等级会被跳过。

`ic2:` 桥只在实验版 IndustrialCraft 2 下加载，`ic2classic:` 桥只在 IndustrialCraft 2 Classic 下加载：二者都使用模组 ID `ic2`，而每个桥都指明只有其中一种版本才有的类（见 [资源包选项](02-how-packs-work.md#资源包选项)）。`ic2:scrapbox_drops` 的废料箱掉落没有 refresh，移除后剩余掉落保留其旧的概率范围。`extrautils2:furnace` 的内置配方与原版冶炼一致，因此对该桥的 `remove` 永远不会匹配它们；请通过原版冶炼移除，只用该桥添加仅限熔炉的配方。

### 未提供桥的机器

*配方桥*

这些机器没有桥，原因如下。

| 类别                                                                                                 | 没有桥的原因                                                          |
| ---------------------------------------------------------------------------------------------------- | --------------------------------------------------------------------- |
| Immersive Engineering 导线与工作台配方                                                               | 它们位于原版合成注册表中，无需桥                                      |
| Mekanism 环境气体                                                                                    | 原料是维度 ID，因此没有可命名的物品或气体                             |
| IndustrialCraft 2 Recycler 配方                                                                      | 该机器不持有配方，只有有桥的两个列表                                  |
| IndustrialCraft 2 流体容器的清空与填充                                                               | IndustrialCraft 2 没有存放它们的存储，由机器自行计算                  |
| IndustrialCraft 2 熔炉                                                                               | 它读取原版熔炉配方，因此无需桥                                        |
| IndustrialCraft 2 高级合成                                                                           | 它们是原版合成注册表中的工作台配方                                    |
| IndustrialCraft 2 Classic 熔炉                                                                       | 它读取原版熔炉配方，因此无需桥                                        |
| IndustrialCraft 2 Classic 高级合成                                                                   | 它们是原版合成注册表中的工作台配方                                    |
| IndustrialCraft 2 Classic 新的罐头效果                                                               | 效果是代码；桥只能给物品赋予已存在的效果 ID                           |
| IndustrialCraft 2 Classic 矿石与传送器注册表                                                         | 它们是扫描器数值表和方块实体类列表，而非机器配方                      |
| Ender IO 附魔台自定义书与青金石                                                                      | 该配方检查固定的书和青金石，而 RDPL 没有可修改它的已编译 Ender IO 类  |
| Extra Utilities 2 熔炉、生存和超频发电机                                                             | 它们燃烧原版燃料时间，该时间由 Forge 燃料处理器改变                   |
| Extra Utilities 2 药水、附魔和烹饪发电机                                                             | 每个都根据物品堆计算产出，因此没有可修改的列表                        |
| Ice and Fire 闪电锻炉                                                                                | Ice and Fire 1.12.2 没有为它保留配方列表                              |
| Arcane World 自定义仪式                                                                              | 仪式是代码，不是数据                                                  |
| Industrial Foregoing 稻草                                                                            | 每个稻草处理器都是代码                                                |
| Botania Lexicon 知识类型名称                                                                         | 名称是客户端语言键 `botania.knowledge.<id>`，由资源包的语言文件设置   |
| ModTweaker 的 Lexicon 页面类型，没有配方存储（如 Botania Lexicon 的 `addPageCrafting` 一类辅助函数） | 已由 `botania:lexicon_page` 覆盖，不需要单独的桥                      |
| CraftTweaker 的 `consumeCenter`、`consumeEdge`、`consumeCorner`                                      | 替换为 `minecraft:air` 效果相同                                       |
| GroovyScript 闭包：Roots `functionMap`、Roots 谓词或在脚本中构建的世界条件                           | 闭包是代码；列表、状态以及 `above`/`below` 形式已涵盖数据能表达的内容 |
| JEI `add_ingredients` 中 JEI 未注册的气体、要素或其他类型                                            | 没有通用方法能从文本构建此类配料；`hide_ingredients` 涵盖每种类型     |
| Roots 修饰符成本                                                                                     | 成本是一个没有扁平 JSON 形式的 CostType 对象                          |

### 桥的日志行

*配方桥*

每一行都会指明与之相关的文件或桥。大多数表示 RDPL 忽略了该行指明的条目、调用或桥；标为信息的行仅供参考。

| 日志行                                                                                                                                  | 含义                                                                                                                                                                      |
| --------------------------------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `Recipe bridge <id> needs an id like ie:crusher, ignoring it`                                                                           | 桥文件没有 `id`                                                                                                                                                           |
| `<file> needs class, add and list, ignoring it`                                                                                         | 桥文件缺少三个必需键中的一个                                                                                                                                              |
| `<file> sets machine without an adapter, ignoring it`                                                                                   | 给出了 `machine` 键却没有 `adapter`                                                                                                                                       |
| `<file> sets adapter with class, add, list, refresh or inherit, ignoring it`                                                            | `adapter` 桥同时给出了 `class`、`add`、`list`、`refresh` 或 `inherit`                                                                                                     |
| `<file> names the adapter <name>, which this RDPL does not have or whose mod is not loaded, ignoring it`                                | 适配器名称未知，或其模组未加载                                                                                                                                            |
| `<file> names an adapter and needs machine, ignoring it`                                                                                | `adapter` 桥没有 `machine`                                                                                                                                                |
| `The enderio_xml adapter has no machine <machine>, it knows <list>`                                                                     | `machine` 不是 `alloying`、`sagmilling`、`enchanting`、`slicing`、`fermenting`、`grinding`、`soulbinding`、`tanking`、`fuel` 或 `coolant` 之一                            |
| `Recipe bridge machine <machine> (enderio_xml): could not <what>: <cause>`                                                              | Ender IO 拒绝了列表、移除或新增的配方；该条目被跳过                                                                                                                       |
| `Machine recipes <file>: <reason>, skipping it`                                                                                         | `enderio_xml` 条目的数量错误、物品或附魔不存在、矿物名称为空，或概率无效                                                                                                  |
| `Recipe bridge <id>: the class <class> was not found, ignoring it`                                                                      | 已加载的模组中没有该 `class`                                                                                                                                              |
| `Recipe bridge <id>: the class <class> cannot be used on this side, it needs <mod>`                                                     | 该类需要当前一侧没有的模组                                                                                                                                                |
| `<file> needs list.field, ignoring it`                                                                                                  | `list` 没有 `field`                                                                                                                                                       |
| `<file>: <part> needs exactly one of method and new, ignoring it`                                                                       | 某个调用同时写了 `method` 和 `new`，或两者都没写                                                                                                                          |
| `<file>: then needs a method, ignoring the bridge's <part>`                                                                             | `then` 条目没有 `method`，或写的是 `new`                                                                                                                                  |
| `<file>: argument <n> '<text>' is not name:kind, ignoring the bridge's <part>`                                                          | `args` 条目不是 `name:kind` 格式                                                                                                                                          |
| `<file>: <arg> is <value>, which is not <kind>, skipping it`                                                                            | 机器条目的值与其参数类型不符                                                                                                                                              |
| `Recipe bridge <id>: adding entry <n> of <file> failed: <message>`                                                                      | 添加该条目时，添加调用抛出了异常                                                                                                                                          |
| `Recipe bridge <id>: refresh failed: <message>`                                                                                         | `refresh` 调用抛出了异常                                                                                                                                                  |
| `Recipe bridge <id>: list path <field> stops at <get> (no such method), ignoring it`                                                    | 字段上不存在 `get` 方法                                                                                                                                                   |
| `Recipe bridge <id>: list.field resolves to <class>, which is not a List, Map, Multimap or array, ignoring it`                          | 该字段不是 RDPL 能读取的列表类型                                                                                                                                          |
| `Recipe bridge <id>: a map store with new needs list.key, ignoring it`                                                                  | 映射存储通过 `new` 添加，却没有 `key`                                                                                                                                     |
| `Recipe bridge <id>: an array store cannot grow, ignoring the add`                                                                      | 数组存储已满，因此跳过此次添加                                                                                                                                            |
| `Recipe bridge <id>: an array store cannot shrink, ignoring the removal`                                                                | 此次移除会使数组存储缩小，因此跳过                                                                                                                                        |
| `Recipe bridge <id>: cannot read <class> at <path>, so it is never matched`                                                             | 无法读取条目的原料或产物路径，因此它永远不会匹配                                                                                                                          |
| `<file> has a remove object with no usable input or output text, ignoring it`                                                           | `remove` 对象中没有可用于匹配的原料或产物文本                                                                                                                             |
| `Machine recipes <file> needs a bridge id like ie:crusher, ignoring it`                                                                 | `machine_recipes` 文件没有 `bridge`                                                                                                                                       |
| `Machine recipes <file> skipped, bridge <id> needs <mod>`                                                                               | 信息：该桥的 `requires` 模组缺失                                                                                                                                          |
| `Machine recipes <file> name the bridge <id>, which no pack or loaded mod provides, ignoring it`                                        | 没有任何资源包或已加载的模组提供该桥                                                                                                                                      |
| `Machine recipes <file>: a remove entry names no input, output or shape, skipping it`                                                   | `remove` 条目既未指定 `input`、`output`，也未指定 `shape`                                                                                                                 |
| `Recipe bridge <id> in <file> is already defined by <file>, ignoring it`                                                                | 两个资源包定义了相同的桥 ID                                                                                                                                               |
| `Parsing error in shipped recipe bridge <id>, ignoring it: <message>`                                                                   | RDPL 内置的桥文件无法解析                                                                                                                                                 |
| `Could not read the recipe bridges shipped with RDPL: <message>`                                                                        | 无法读取 RDPL 内置的配方桥                                                                                                                                                |
| `Left <n> entry(ies) of bridge <id> alone, they name a replaced item where RDPL cannot rewrite it`                                      | 信息：替换时保持该桥中若干条目不变                                                                                                                                        |
| `Recipe bridge <id>: list.by key needs list.field to resolve to a Map, but it resolves to <class>, ignoring it`                         | `list.by` 设在了不是映射的字段上                                                                                                                                          |
| `Recipe bridge <id>: list.kind forge_registry needs list.field to resolve to a Forge registry, but it resolves to <class>, ignoring it` | `list.kind` 设在了不是 Forge 注册表的字段上                                                                                                                               |
| `Recipe bridge <id>: the Forge registry has no names, ids and owners tables this RDPL can edit, ignoring it`                            | Forge 注册表内部的名称、ID 与所属表找不到，因此无法编辑                                                                                                                   |
| `Recipe bridge <id>: registering <entry> in the Forge registry failed: <message>`                                                       | 注册表拒绝了添加的对象                                                                                                                                                    |
| `Recipe bridge <id>: putting <name> back into the Forge registry failed: <message>`                                                     | 重载时无法把已移除的注册表条目放回                                                                                                                                        |
| `Recipe bridge <id>: list.sort needs a List store, ignoring it`                                                                         | `list.sort` 设在了不是列表的存储上                                                                                                                                        |
| `Recipe bridge <id>: list.sort path <path> does not give a number on <class>, ignoring the sort`                                        | 排序路径的终点不是数字，因此保持原有顺序                                                                                                                                  |
| `Recipe bridge list.entries class <class> was not found, reading every entry`                                                           | `entries` 所指的类未加载，因此桥接读取存储中的每个条目                                                                                                                    |
| `<file> sets list.by with list.kind, ignoring it`                                                                                       | `list` 同时设置了 `by` 和 `kind`                                                                                                                                          |
| `<file> sets refresh_with without refresh, ignoring it`                                                                                 | 桥给出了 `refresh_with`，却没有 `refresh` 调用                                                                                                                            |
| `Machine recipes <file>: remove all does not work on the adapter bridge <id>, ignoring it`                                              | `{ "all": true }` 用在了带 `adapter` 的桥上                                                                                                                               |
| `The <adapter> adapter has no machine <machine>, it knows [<list>]`                                                                     | 对于 `appliedenergistics2_native`、`chisel_native`、`draconicevolution_native`、`industrialforegoing_native`、`ic2classic_native` 或 `extrautils2_native`，`machine` 未知 |
| `Recipe bridge machine <machine> (<adapter>): could not <what>: <cause>`                                                                | 与 `enderio_xml` 的同名行相同，模组拒绝或调用失败时每个适配器都会写出                                                                                                     |
| `<where>: <why>, skipping it`                                                                                                           | Applied Energistics 2、Chisel、Draconic Evolution 或 Industrial Foregoing 适配器的条目被拒绝，例如分组已存在或高度无效                                                    |
| `Tinkers material in <file> needs a lowercase id with no spaces, got '<id>', skipping it`                                               | `tinker_materials` 条目的 `id` 有误                                                                                                                                       |
| `Tinkers material <id> in <file> already exists, skipping it`                                                                           | Tinkers 已有该 ID 的材料                                                                                                                                                  |
| `Tinkers material <id> in <file> names the fluid <fluid>, which is not registered, skipping the material`                               | 材料的 `fluid` 不是已注册的流体                                                                                                                                           |
| `Tinkers refused material <id> from <file>, see the Tinkers log`                                                                        | Tinkers 未接受该材料                                                                                                                                                      |
| `Tinkers material <id> in <file> names the unknown trait <trait>, skipping the trait`                                                   | `traits` 中有一个名称不是 Tinkers 特质；其余特质照常生效                                                                                                                  |
| `Mekanism infusion type in <file> needs a name and a texture, skipping it`                                                              | `infusion_types` 条目缺少 `name` 或 `texture`                                                                                                                             |
| `Mekanism infusion type <name> in <file> already exists, skipping it`                                                                   | Mekanism 已有该名称的类型                                                                                                                                                 |
| `Mekanism infusion type <name> in <file>: could not register it: <cause>`                                                               | Mekanism 拒绝了该类型                                                                                                                                                     |
| `Mekanism infusion type <name> in <file> has an item without a known item or an amount of 1 or more, skipping it`                       | `items` 的某个条目物品未知，或 `amount` 无效；类型本身仍会注册                                                                                                            |
| `Mekanism infusion types: Mekanism has no class <class>, so no infusion type is registered`                                             | 这一侧的 Mekanism 缺少注入 API 类，因此没有注册任何注入类型                                                                                                               |

## 文件夹列表

*参考*

每个文件夹的完整路径及其所述章节的链接，都在 [文件放在哪里](01-getting-started.md#文件放在哪里) 中。

## 命令

*参考*

### 你自己的命令

*命令*

`/rdpl` 在你自己的机器上运行，不需要任何权限，因为它所触及的一切都属于你。重载会重新扫描你所拥有的文件夹，将你的[属性覆盖](03-blocks-and-items-2.md#属性覆盖)重新应用到你自己的方块和物品副本上，并刷新你自己的资源；它不会触及任何服务器，因此服务器上的副本要用 `/rdplserver reload` 来重载。在单人游戏中两者是同一台机器，所以 `/rdpl reload` 也会重载集成服务器的战利品表、进度和函数，与原版自己的重载相同。它可以在任何服务器上使用，无论服务器是否安装了本模组。

| 命令                                                                                          | 等级       | 作用                                                                                                                                                 |
| --------------------------------------------------------------------------------------------- | ---------- | ---------------------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdpl list`                                                                                  | 无         | 列出每个已加载的资源包、其优先级及其包含的内容。点击某个资源包可查找其中的文件                                                                       |
| `/rdpl which <namespace:path>`                                                                | 无         | 显示某个文件由哪个资源包提供，以及它覆盖了哪些资源包                                                                                                 |
| `/rdpl reload`                                                                                | 无         | 重新扫描文件夹，重新应用你的属性覆盖并刷新你自己的资源。它不会联系服务器，因此服务器的副本需用 `/rdplserver reload` 重新加载；它不会重新运行配方文件 |
| `/rdpl reload <group>`                                                                        | 无         | 只重载一类内容：`textures`、`models`、`languages`、`sounds` 或 `shaders`                                                                             |
| `/rdpl unused`                                                                                | 无         | 你的资源包中目前尚无任何内容请求过的文件，通常是路径写错了                                                                                           |
| `/rdpl config unused`                                                                         | 无         | `rdploader/config` 中已没有任何已安装资源包定义的选项文件                                                                                            |
| `/rdpl config prune`                                                                          | 无         | 删除这些文件                                                                                                                                         |
| `/rdpl pixelmap <namespace:path>`                                                             | 无         | 一个[像素图](03-blocks-and-items-1.md#以像素图编写的纹理)最终解析成了什么，逐字符显示                                                                |
| `/rdpl biome list`                                                                            | 无         | 所有可生成的生物群系及其 id                                                                                                                          |
| `/rdpl biome list all`                                                                        | 无         | 同上，另外包括没有任何东西能生成的生物群系                                                                                                           |
| `/rdpl biome here`                                                                            | 无         | 你当前所在的生物群系                                                                                                                                 |
| `/rdpl dumpregistry`                                                                          | 服务器的   | 已链接。将每个方块和物品的 ID 连同元数据和默认 NBT 写入服务器文件夹中的 `rdpl-registry.txt`                                                          |
| `/rdpl biome find <name>`                                                                     | 服务器的   | 已链接。转交给 `/rdplserver biome find`，因为只有服务器一侧知道种子                                                                                  |
| `/rdpl team`                                                                                  | 无         | 资源包设置的各个阵营，各以自己的颜色显示，你所在的阵营，以及每个阵营的领队                                                                           |
| `/rdpl team join [name]`                                                                      | 无         | 加入一个阵营。只提供资源包保持开放的阵营；由生物组成的阵营不能加入。省略名称时，会被分配到按 `balance` 接纳玩家的阵营中人数最少的一方                |
| `/rdpl team leave`                                                                            | 无         | 离开你所在的阵营                                                                                                                                     |
| `/rdpl team vote <player>`                                                                    | 无         | 在资源包以投票选出领队时，为你所在阵营的领队投票。平票则无人担任领队                                                                                 |
| `/rdpl team claim`                                                                            | 无         | 在资源包允许认领、且阵营中无人担任领队时，成为你所在阵营的领队                                                                                       |
| `/rdpl round start`                                                                           | 无         | 开始回合，适用于资源包将其保持在大厅中的情况（`opens.by`）。适用于阵营领队或管理员                                                                   |
| `/rdpl round reset`                                                                           | 无         | 重置正在进行的回合，或按资源包的 `reset` 允许的方式发起重置投票。适用于阵营领队、资源包允许其发起投票的阵营中的玩家，或管理员                        |
| `/rdpl round vote yes`、`no`                                                                  | 无         | 在进行中的回合重置投票里投票。适用于已加入阵营的玩家                                                                                                 |
| `/rdpl team members [side]`                                                                   | 无         | 与服务器命令联动。每一方的玩家，或指定一方的玩家                                                                                                     |
| `/rdpl team join <side> <player>`                                                             | 服务器设定 | 与服务器命令联动。立即将一名玩家加入一方，并触发 `team_join`。需要管理员权限                                                                         |
| `/rdpl round end`                                                                             | 服务器设定 | 与服务器命令联动。通过正常的结束流程结束当前回合，并触发 `round_end`。需要管理员权限                                                                 |
| `/rdpl round scores`                                                                          | 无         | 与服务器命令联动。每一方本回合的得分                                                                                                                 |
| `/rdpl intro [player] [now]`                                                                  | 无         | 与服务器命令联动。在下次加入时重播开场动画，或加上 `now` 立即播放。为其他玩家操作需要管理员权限                                                      |
| `/rdpl oregen`、`generators`、`gate`、`dimensions`、`pregen`、`intro`、`goto`、`vein`、`game` | 服务器的   | 已链接。原样转交给 `/rdplserver`，由其决定，因此请参见下表                                                                                           |

**哪些服务器子命令被链接，其余的为何没有。** 只有当客户端对某个名称没有自己的含义时，服务器子命令才会获得转发：`oregen`、`generators`、`gate`、`dimensions`、`pregen`、`intro`、`goto`、`vein`、`team` 和 `game` 只可能指服务器的命令，所以 `/rdpl` 将它们转交过去。客户端同样拥有的六个——`reload`、`list`、`which`、`unused`、`config` 和 `biome`——保留其针对你的资源包和客户端的含义，转发它们会使这些含义丧失。`biome find` 是共用名称中唯一本就属于服务器的部分，因为只有服务器知道世界种子，所以只转发这一种形式，而 `biome list` 和 `biome here` 仍留在你这边。这也决定了权限：由服务器自己的管理员检查来裁定，客户端既无法绕过，也无法被告知伪造的答案。

**`/rdpl` 也能通向服务器命令。** `/rdpl` 自己不处理的任何内容，即 `oregen`、`generators`、`gate`、`dimensions`、`pregen`、`intro`、`goto`、`vein`、`team` 和 `game`，都会被直接转交给 `/rdplserver`，并出现在 Tab 补全中，因此在单人游戏中只需输入一个命令。它们被原样转交，服务器照常裁定，权限也一并适用，所以输入较短的名称不会开放任何额外权限。两者都有的子命令 `reload`、`list`、`which`、`unused`、`biome` 和 `config` 仍归 `/rdpl`，指的是客户端自己的资源包。`biome find` 是共用名称中的唯一例外：只有服务器知道世界种子，所以这种形式会被转交，而 `biome list` 和 `biome here` 由你自己的客户端回答。

**日常编辑：** 在大型整合包中，`/rdpl reload textures` 比 F3+T 快得多。F3+T 仍然可用，并会重载所有内容。当你*添加*或*删除*文件时请使用普通的 `/rdpl reload`，因为这会改变文件夹所包含的内容。

### 服务器命令

*命令*

在专用服务器上，`/rdplserver` 对服务器自己的文件夹副本执行同样的操作。“等级”一列是发送者所需的权限等级：`3` 为管理员，`2` 还允许命令方块，`0` 为任何玩家，`4` 高于管理员，任何人都无法使用。只有 `intro`、`team`、`card`、`data` 和三种 `goto` 形式对管理员以下的发送者开放，而 `goto` 是资源包可以调整的那一个。

#### 资源包与文件

*服务器命令*

| 命令                                                                          | 等级 | 作用                                                                                                                                                                                                       |
| ----------------------------------------------------------------------------- | ---- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdplserver reload`                                                          | 3    | 重新扫描服务器的文件夹，并重载下表列出的文件夹                                                                                                                                                             |
| `/rdplserver list`                                                            | 3    | 列出服务器加载的每个资源包、其优先级及其包含的内容                                                                                                                                                         |
| `/rdplserver which <namespace:path>`                                          | 3    | 显示某个文件由哪个资源包提供，以及它覆盖了哪些资源包                                                                                                                                                       |
| `/rdplserver unused`                                                          | 3    | 服务器的资源包中尚无任何内容请求过的文件                                                                                                                                                                   |
| `/rdplserver config unused`                                                   | 3    | `rdploader/config` 中已没有任何已安装资源包定义的选项文件                                                                                                                                                  |
| `/rdplserver config prune`                                                    | 3    | 删除这些文件                                                                                                                                                                                               |
| `/rdplserver dumpregistry`                                                    | 3    | 将每个方块和物品的 ID 连同元数据、变体和默认 NBT 写入服务器文件夹中的 `rdpl-registry.txt`，并回复路径和数量                                                                                                |
| `/rdplserver weight [player]`                                                 | 3    | 打印玩家携带的重量、上限、阶段和移动速度，或说明物品重量已关闭                                                                                                                                             |
| `/rdplserver weight held`                                                     | 3    | 显示主手物品的重量：单个的重量、整组的重量，以及当它是会计入其内容物的容器时，仅该物品本身的重量                                                                                                           |
| `/rdplserver locks [player]`                                                  | 3    | 显示该玩家可以打开哪些[物品锁](04-crafting-loot-and-trade.md#物品锁)分组，以及有多少配方被[配方锁](04-crafting-loot-and-trade.md#配方锁)挡住（按名称列出前十个）。未定义任何锁时会说明这一点               |
| `/rdplserver ender <player> list`                                             | 3    | 列出该玩家[末影箱](03-blocks-and-items-1.md#容器)中的槽位，无论其是否在线                                                                                                                                  |
| `/rdplserver ender <player> give`                                             | 3    | 将主手中的物品堆放入该玩家的末影箱，先与相同的堆叠合并，若没有空间则会说明这一点                                                                                                                           |
| `/rdplserver ender <player> take <slot>`                                      | 3    | 将该槽位（从 1 开始计数）中的堆叠移入你的物品栏；放不下的部分留在槽位中                                                                                                                                    |
| `/rdplserver ender <player> clear [slot]`                                     | 3    | 清空该槽位；不指定槽位时清空整个末影箱                                                                                                                                                                     |
| `/rdplserver scriptdata list world`                                           | 3    | 列出世界的[脚本数据](09-control-1.md#脚本)的键。为空时会说明这一点                                                                                                                                         |
| `/rdplserver scriptdata list player <player>`                                 | 3    | 列出该在线玩家脚本数据的键                                                                                                                                                                                 |
| `/rdplserver scriptdata list team <team>`                                     | 3    | 列出该队伍脚本数据的键。队伍必须是资源包定义的队伍                                                                                                                                                         |
| `/rdplserver scriptdata get <world, player <player> or team <team>> <key>`    | 3    | 显示某个键的值：文本、数字，或 true 或 false。该键未设置时会被拒绝                                                                                                                                         |
| `/rdplserver scriptdata remove <world, player <player> or team <team>> <key>` | 3    | 移除一个键。该键未设置时会被拒绝                                                                                                                                                                           |
| `/rdplserver scriptdata clear <world, player <player> or team <team>>`        | 3    | 移除该范围内的所有键                                                                                                                                                                                       |
| `/rdplserver diet <player> [get]`                                             | 3    | 打印该玩家饮食记忆中不同食物的数量，以及其吃过的食物总数。没有资源包定义 [饮食](04-crafting-loot-and-trade.md#饮食多样性) 时命令会被拒绝                                                                   |
| `/rdplserver diet <player> reset`                                             | 3    | 将该玩家吃过的食物清空至初始状态，然后打印新的计数                                                                                                                                                         |
| `/rdplserver hearts <player> [get]`                                           | 3    | 打印该玩家当前的心数和最大生命值                                                                                                                                                                           |
| `/rdplserver hearts <player> reset`                                           | 3    | 将该玩家的心数计数器恢复为回合重置时的初始心数：损失计数器保留，其余清空。然后打印新的心数                                                                                                                 |
| `/rdplserver exposure <player> [get]`                                         | 3    | 打印每个[暴露](05-creatures-and-hazards-2.md#暴露设置)，以及该玩家的当前等级和最高等级。没有资源包定义暴露时命令会被拒绝                                                                                   |
| `/rdplserver exposure <player> reset`                                         | 3    | 清除该玩家的每个暴露等级和伤害计时器。仍站在暴露源中的玩家会在下次扫描时重新获得等级                                                                                                                       |
| `/rdplserver schedule list`                                                   | 3    | 列出每个[计划](05-creatures-and-hazards-1.md#计划任务)的 id、所运行的函数，以及下次运行的时间：先显示还有多少刻，`at` 计划之后每天一次，已运行过的单次计划则不再运行。id 为文件中的 `id`，若没有则为文件名 |
| `/rdplserver schedule run <id>`                                               | 3    | 立即以服务器身份运行该计划的函数，不论其条件如何，且计时器保持不变                                                                                                                                         |

`/rdplserver reload` 会先重新扫描文件夹，然后重新加载本表中的文件夹，并增加、移除和重新排列[资源包命令](#资源包命令)。其他内容都在服务器启动时读取一次，因此修改后需要重启。配方文件在游戏启动构建配方时应用。在 `reload` 配置类别中将 `recipes` 设为 `true` 后，`/rdplserver reload` 还会重新运行合成配方、熔炉和矿物词典的编辑，并保持其他模组或脚本添加的配方不变；服务器上的玩家需要重新登录，才能在配方书和 JEI 中看到更改。该选项默认为 `false`，此时只会重新读取 `recipe_locks`、`recipe_bridges`，以及启动时已有 `craft_rules` 的配方的 `craft_rules`。除 `/rdplserver reload` 之外的其他重载，包括 `/reload` 和 `/rdpl reload`，都不会重新运行配方文件。

| 文件夹                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    | 在 `/rdplserver reload` 时重载                                                                                                                                   |
| --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `advancements`、`loot_tables`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             | 是，游戏会重载其自身的副本                                                                                                                                       |
| `config`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  | 是，在重新扫描时读取                                                                                                                                             |
| `teams`、`scoring`、`dice`、`games`、`cards`、`dialogs`、`hearts`、`diets`、`scripts`、`syncdata`、`zones`、`hurt_rules`、`schedules`、`spawn_locks`、`spawn_swaps`、`item_locks`、`recipe_locks`、`recipe_bridges`、`machine_recipes`、`weights`、`overrides`、`entity_overrides`、`brewing`、`commands`                                                                                                                                                                                                                                                                                                                                                 | 是，每一项都会在重载时再次加载                                                                                                                                   |
| `loot_injections`、`loot_removals`、`block_drops`、`player_loot`、`soulbound`、`columns`、`veins`、`paired_doors`、`carries`、`harvests`、`flower_spreads`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                | 是，每一个都会在重新扫描后再次读取                                                                                                                               |
| `blocks`、`items`、`fluids`、`fluid_rules`、`materials`、`tabs`、`sounds`、`potions`、`potion_types`、`enchantments`、`fuels`、`functions`、`worldgen`、`worldtemplates`、`gates`、`exposures`、`caveregions`、`dimensions`、`celestial`、`portalframes`、`worldintro`、`structures`、`villages`、`structuremaps`、`citymaps`、`pathintersects`、`dungeons`、`dungeonthemes`、`blastplaster`、`gamerules`、`raids`、`biomes`、`entities`、`villagers`、`trades`、`tooltips`、`langgates`、`registry_remap`、`disabled`、`hardness`、`mob_drops`、`anvils`、`affixes`、`gems`、`enchanting`、`sleeping`、`leaf_decay`、`orders`、`ranks`、`command_guards` | 否，这些在启动时读取，需要重启                                                                                                                                   |
| `recipes`、`recipe_swaps`、`craft_rules`、`recipe_removals`、`furnace`、`oredict`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         | 仅当 `reload` 配置类别中的 `recipes` 为 `true` 时可重载；否则需要重启，但启动时已有 `craft_rules` 的配方例外                                                     |
| `for_each`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                | 是，生成器会再次运行。它们写入的 `items`、`blocks`、`recipes`、`furnace` 或 `oredict` 文件若有变化，则需要重启；见[生成器](04-crafting-loot-and-trade.md#生成器) |

#### 世界与生成

*服务器命令*

| 命令                                      | 等级 | 作用                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| ----------------------------------------- | ---- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdplserver oregen`                      | 3    | 被阻止的矿石生成的累计总数，按模组和类型统计                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `/rdplserver generators`                  | 3    | 被阻止的世界生成器的累计总数，按模组和类型统计                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `/rdplserver biome`                       | 3    | 服务器上所有可生成的生物群系                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `/rdplserver biome list [all]`            | 3    | 同上，并附带每个生物群系的 id；`all` 还包括无法生成的那些                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `/rdplserver biome here`                  | 3    | 你当前所在的生物群系，然后是所在的洞穴区域（或 `none`）及该处的结构。控制台不站在任何地方，因此在控制台中会改为要求提供一名玩家                                                                                                                                                                                                                                                                                                                                                                                                        |
| `/rdplserver biome here <player>`         | 3    | 该玩家所在的生物群系、洞穴区域和结构，这是控制台和脚本所需要的形式                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `/rdplserver biome find <name>`           | 3    | 某个生物群系最近的生成位置，查找时不会生成区块                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `/rdplserver dimensions`                  | 3    | 所有维度，包括资源包添加的维度。每个维度都附带第二行特性（重力、坠落伤害、箭矢重力、昼长、降雨、降雪）、其环境及正在使用的环境、季节与日期，以及其文件是否覆盖已有维度，或该维度是否为资源包自有                                                                                                                                                                                                                                                                                                                                       |
| `/rdplserver vein <entry> [radius]`       | 3    | 在执行命令处周围该区块数（1 到 64，默认 8）范围内，某个 `vein` 形式的世界生成条目的矿脉种子所在位置，由近到远，无论这些区块是否已存在。`/rdpl vein` 会转交给它                                                                                                                                                                                                                                                                                                                                                                         |
| `/rdplserver tree <x> <y> <z> [grow [n]]` | 3    | 不带 `grow` 时，打印该基座或树苗处（或该树放置的任意方块处）正在生长的树的信息：其规则或树苗、选中的形状及其旋转和镜像、已完成的步数与总步数、最终形状的高和宽、阶段、模式、距下一步的进度、年龄、上次未能生长的原因、它拥有且已丢失的方块数，以及脱离树干的散落原木数（健全时为 0）。已被砍倒的树会说明它还需释放多少片树叶。若该处没有树，则输出 `no tree at x y z`。`grow n`（默认 1，最多 64）会立即运行 n 步，树苗阶段优先，不进行几率、光照或条件检查；空间仍会检查。在带有 `trees` 且尚无树的匹配树苗上，第一次 `grow` 会启动它 |

#### 闸门命令

*服务器命令*

| 命令                                      | 等级 | 作用                   |
| ----------------------------------------- | ---- | ---------------------- |
| `/rdplserver gate list`                   | 3    | 所有闸门及其是否已开启 |
| `/rdplserver gate check <player>`         | 3    | 某玩家已通过哪些闸门   |
| `/rdplserver gate grant <player> <gate>`  | 3    | 为某玩家开启一个闸门   |
| `/rdplserver gate revoke <player> <gate>` | 3    | 再将其关闭             |

#### 同步数据命令

*服务器命令*

`<target>` 为 `world`，或一名玩家：可以是名称，也可以是选出一名玩家的选择器。`<team>` 为计分板队伍名称。`<name>` 为该值的名称。每条命令都会在聊天中回复；被规则拒绝的设置会在聊天和日志中说明。

| 命令                                                     | 等级 | 作用                                                                                                                                                  |
| -------------------------------------------------------- | ---- | ----------------------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdplserver data set <target> <name> <value>`           | 2    | 按声明时的类型设置已声明的值。文本可以包含空格                                                                                                        |
| `/rdplserver data set <target> <name> <type> <value>`    | 2    | 设置一个写明类型的值，类型为 `text`、`number` 或 `bool`。没有文件的名称需要类型，有文件的名称则使用其自身的类型。布尔值为 `true`、`false`、`1` 或 `0` |
| `/rdplserver data add <target> <name> <amount>`          | 2    | 在数字值上加上一个数字，从其默认值或 0 开始。不是数字的值会被拒绝                                                                                     |
| `/rdplserver data remove <target> <name>`                | 2    | 移除该值，于是重新显示其默认值；若没有默认值，则什么也不显示                                                                                          |
| `/rdplserver data get <target> <name>`                   | 2    | 说明读取的结果：对玩家而言依次为其自身的值、其队伍的值、世界的值、默认值；对世界而言依次为其值、默认值                                                |
| `/rdplserver data list [target]`                         | 2    | 列出为某个目标设置的值，省略时列出世界的值。默认值不列出                                                                                              |
| `/rdplserver data team <team> set <name> <value>`        | 2    | 为队伍设置一个已声明的值，类型与声明时相同。队伍不存在时会被拒绝                                                                                      |
| `/rdplserver data team <team> set <name> <type> <value>` | 2    | 为队伍设置一个值并指定其类型，与玩家的设置方式相同                                                                                                    |
| `/rdplserver data team <team> add <name> <amount>`       | 2    | 为队伍的数值累加一个数字，起点为其默认值或 0                                                                                                          |
| `/rdplserver data team <team> remove <name>`             | 2    | 移除队伍的值，其成员随即重新显示世界的值、默认值，或不显示任何值。对已不存在的队伍同样有效                                                            |
| `/rdplserver data team <team> get <name>`                | 2    | 说明队伍自身的值，然后是默认值                                                                                                                        |
| `/rdplserver data team <team> list`                      | 2    | 列出为队伍设置的值，默认值不列出                                                                                                                      |

#### 传送通道命令

*服务器命令*

| 命令                                                             | 等级 | 作用                                                                                                                                                                     |
| ---------------------------------------------------------------- | ---- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `/rdplserver portway list <player>`                              | 2    | 玩家列表中的站点                                                                                                                                                         |
| `/rdplserver portway grant <player> <x> <y> <z> [dimension]`     | 2    | 将该位置的传送通道加入其 `scope` 所指定的列表：全局传送通道加入全局列表，`team` 类传送通道加入该玩家的队伍列表，其他则加入玩家自己的列表。省略维度时使用执行者所在的维度 |
| `/rdplserver portway forget <player> <x> <y> <z> [dimension]`    | 2    | 从玩家的列表中移除一个站点                                                                                                                                               |
| `/rdplserver portway forget <player> all`                        | 2    | 清空玩家的列表                                                                                                                                                           |
| `/rdplserver portway forget <player> network <name>`             | 2    | 移除某个网络的站点                                                                                                                                                       |
| `/rdplserver portway global list`                                | 2    | 所有玩家都知道的站点，即设置了 `global` 的传送通道                                                                                                                       |
| `/rdplserver portway global forget <x> <y> <z> [dimension]`      | 2    | 从共享的全局列表中移除一个站点；可用 `all` 和 `network <name>` 代替位置                                                                                                  |
| `/rdplserver portway team <name> list`                           | 2    | 队伍共享的站点                                                                                                                                                           |
| `/rdplserver portway team <name> forget <x> <y> <z> [dimension]` | 2    | 从队伍列表中移除一个站点；`all` 和 `network <name>` 可代替位置使用                                                                                                       |
| `/rdplserver portway send <player> <x> <y> <z> [dimension]`      | 2    | 把玩家送到该位置的传送通道，带上随行内容、音效、粒子和到达卡片，不检查闸门、费用和冷却                                                                                   |
| `/rdplserver portway cooldown <player> <seconds>`                | 2    | 设置玩家在下一次传送前必须等待的时间。`0` 表示清除                                                                                                                       |

#### 预生成命令

*服务器命令*

| 命令                                  | 等级 | 作用                                                                                        |
| ------------------------------------- | ---- | ------------------------------------------------------------------------------------------- |
| `/rdplserver pregen <radius>`         | 3    | 生成执行命令处周围该区块数范围内的每个区块。参见[预生成](07-generating-the-world.md#预生成) |
| `/rdplserver pregen <radius> relight` | 3    | 仅对已存在的陆地运行光照处理                                                                |
| `/rdplserver pregen status`           | 3    | 一次运行的进度                                                                              |
| `/rdplserver pregen stop`             | 3    | 结束它                                                                                      |

#### 玩家、队伍与回合

*服务器命令*

| 命令                                                                                     | 等级 | 作用                                                                                                                                                                                                                                                                                                                                                                                                            |
| ---------------------------------------------------------------------------------------- | ---- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdplserver intro [player] [now]`                                                       | 0    | 让世界开场动画在下次加入时再次播放；加上 `now` 则立即播放，方式与脚本调用 `rdpl.playIntro()` 相同。不指定玩家时即为你自己，任何玩家都可以运行。指定其他玩家需要等级 3。对于原版客户端上的玩家、已在阅读开场动画的玩家，或没有为其准备页面的玩家，`now` 不起作用                                                                                                                                                 |
| `/rdplserver sneak [on\|off]`                                                            | 0    | 在环境设有 `growth.sneak.toggle` 的地方，为你自己开启或关闭潜行生长（不带参数则切换）；其他地方只会提示效果已关闭。任何玩家都可以运行                                                                                                                                                                                                                                                                           |
| `/rdplserver team`、`team join [name]`、`team leave`、`team vote <player>`、`team claim` | 0    | 与上文的 `/rdpl team` 各形式相同，那些命令会转交到这里                                                                                                                                                                                                                                                                                                                                                          |
| `/rdplserver round start`                                                                | 0    | 与 `/rdpl round start` 相同，该命令会转交到这里                                                                                                                                                                                                                                                                                                                                                                 |
| `/rdplserver round reset`、`round vote yes`、`round vote no`                             | 0    | 与上文的 `/rdpl round` 各形式相同，那些命令会转交到这里                                                                                                                                                                                                                                                                                                                                                         |
| `/rdplserver card <rule> [players]`                                                      | 2    | 按 id 或文件名，向指定的玩家或你自己显示一条[卡片规则](08-game-modes.md#卡片)。`when`、`repeat` 和 `cooldown` 会被跳过                                                                                                                                                                                                                                                                                          |
| `/rdplserver card <rule> [players] key=value...`                                         | 2    | 与上方的命令相同，每个 `key=value` 都会替换卡片标题和行中的 `{key}`。紧跟在没有 `=` 的配对之后的词，属于该配对的值                                                                                                                                                                                                                                                                                              |
| `/rdplserver talk <number>`                                                              | 0    | 在已打开的对话中按编号选择一条回复。原版客户端中可点击的回复会运行它。[对话](08-game-modes.md#对话)                                                                                                                                                                                                                                                                                                             |
| `/rdplserver talk open <players> <dialog> <npc>`                                         | 2    | 为指定的玩家打开对话，并以指定的实体作为说话者，对话可按 ID 或文件名指定。说话者必须与玩家在同一世界，且相距不超过 8 格。[对话](08-game-modes.md#对话)                                                                                                                                                                                                                                                          |
| `/rdplserver team members [side]`                                                        | 0    | 每一方的玩家，或指定一方的玩家，以该方的颜色显示。没有人的一方会说明这一点。与 `/rdpl team members` 相同，后者会转交给它                                                                                                                                                                                                                                                                                        |
| `/rdplserver team join <side> <player>`                                                  | 3    | 立即将该玩家加入该方，使用与玩家自己的 `team join` 相同的加入流程，因此会触发 `team_join`。即使回合正在进行，也会立即加入。未知的一方或被资源包关闭的一方会被拒绝                                                                                                                                                                                                                                               |
| `/rdplserver team set <player> [side]`                                                   | 3    | 立即将该玩家放到该方，使用与 `team join <side> <player>` 相同的加入流程，因此会为其离开的一方触发 `team_leave`，并为新的一方触发 `team_join`。未指定一方时，玩家会加入能使两方平衡的较小一方。未知的一方或被资源包关闭的一方会被拒绝                                                                                                                                                                            |
| `/rdplserver team remove <player>`                                                       | 3    | 将该玩家移出其所在的一方，触发 `team_leave`。玩家不在任何一方时会说明这一点                                                                                                                                                                                                                                                                                                                                     |
| `/rdplserver round end`                                                                  | 3    | 通过正常的结束流程结束正在进行的回合，因此会结算分数、显示结果并触发 `round_end`。没有回合在进行，或大厅中有回合时会被拒绝                                                                                                                                                                                                                                                                                      |
| `/rdplserver round scores`                                                               | 0    | 每个阵营本回合的分数，每个阵营一行并以其颜色显示，列出本回合的每一个计分目标。与 `/rdpl round scores` 相同，本命令会把请求转交给后者                                                                                                                                                                                                                                                                            |
| `/rdplserver raid list`                                                                  | 3    | 所有维度中正在进行的袭击，列出每场袭击的名称、目标类型、维度、位置和当前波次                                                                                                                                                                                                                                                                                                                                    |
| `/rdplserver raid stop [raid\|player]`                                                   | 3    | 停止正在进行的袭击。不指定参数时停止全部；指定袭击时只停止该袭击；指定玩家时停止针对该玩家或其基地的袭击。被停止的袭击既不算胜利，也不算失败                                                                                                                                                                                                                                                                    |
| `/rdplserver raid <袭击> [玩家 或 x y z]`                                                | 3    | 在指定玩家处、指定位置，或两者都不填时在你自己处开始指定的[袭击](08-game-modes.md#袭击)，无需村庄。若 `reach` 范围内已有另一场袭击正在进行则被拒绝                                                                                                                                                                                                                                                              |
| `/rdplserver raid <袭击> base [玩家]`                                                    | 3    | 在某玩家的基地处开始指定的袭击，不填玩家则为你自己的基地，选址方式见[袭击基地与玩家](08-game-modes.md#袭击基地与玩家)。若没有符合条件的基地，或该玩家基地上已有袭击正在进行，则被拒绝                                                                                                                                                                                                                           |
| `/rdplserver raid <袭击> player <玩家>`                                                  | 3    | 在指定玩家所在之处开始指定的袭击，无论其身在何处。若该玩家已有袭击正在进行则被拒绝                                                                                                                                                                                                                                                                                                                              |
| `/rdplserver environment [<维度> <名称>]`                                                | 2    | 把维度切换到它的某个[环境](06-the-world-1.md#环境)，或用 `default` 恢复它自己的外观。不带参数时，列出每个带有环境的维度及其当前使用的环境                                                                                                                                                                                                                                                                       |
| `/rdplserver season <dimension> [name]`                                                  | 2    | 显示该维度当前的[季节](06-the-world-1.md#季节)、它所处的天数以及在一年中的位置。给出名称时，会把该维度的时钟拨到该季节的第一天：使用 `ownDay` 的维度只改变它自己的天数；使用 `worldTime` 的维度会改变主世界的天数，因此该时钟上的所有维度一并变化；使用 `totalTime` 的维度则拒绝执行，因为该时间无法设置。不带参数的 `/rdplserver environment` 还会在每行末尾附上该维度的季节和天数。环境的变化会在一秒之内生效 |
| `/rdplserver portal list <player>`                                                       | 2    | 玩家在每个维度记住的传送门，以及玩家点亮过的每个已加载维度中的传送门                                                                                                                                                                                                                                                                                                                                            |
| `/rdplserver portal forget <player> [dimension\|all]`                                    | 2    | 使玩家忘记该维度记住的传送门；不带参数或带 `all` 时则忘记每个维度的，使下次穿越时从头寻找或建造。玩家必须在线                                                                                                                                                                                                                                                                                                   |
| `/rdplserver reset`                                                                      | 3    | 让地图恢复到一个回合结束时的样子：所有人被拦住，实体被清扫，分数被清零，运行 `resetRuns`，玩家被送到 `resetSendsTo` 并被释放，并以起始计数开启一个回合，如[预生成](07-generating-the-world.md#预生成)下的重置设置所述。不会从 `/rdpl` 转交                                                                                                                                                                      |
| `/rdplserver ownership sweep [dimension]`                                                | 3    | 每个 tick 加载一个已保存的区块，使已消失阵营的方块释放或移除也能到达无人访问的区块。不带维度时遍历所有维度，然后重新统计每个所有者持有的方块数，并忘记已消失且一个方块也不持有的所有者；带维度时只遍历该维度，且不重新统计。重启后从停止处继续                                                                                                                                                                  |
| `/rdplserver ownership status`                                                           | 3    | 扫描进行到哪里                                                                                                                                                                                                                                                                                                                                                                                                  |
| `/rdplserver ownership cancel`                                                           | 3    | 停止扫描                                                                                                                                                                                                                                                                                                                                                                                                        |
| `/rdplserver claim`                                                                      | 0    | 按 `claimWho` 的设置，为你的队伍或你自己声明你所站的区块。需要 `methods` 中有 `command`，等级由 `commandLevel` 决定                                                                                                                                                                                                                                                                                             |
| `/rdplserver claim <radius>`                                                             | 0    | 以你为中心、该区块数为半径的正方形内，声明每一个空闲区块，上限为 `commandRadius`。已被占用的区块会被跳过并在回复中计数；若正方形会超过上限，则整条命令被拒绝                                                                                                                                                                                                                                                    |
| `/rdplserver claim for <team or player>`                                                 | 2    | 为另一支队伍或玩家声明你所站的区块，并跳过上限、`mustTouch`、`minDistance` 和 `spawnRadius`。除命令本身的等级外，还需要 `opLevel`                                                                                                                                                                                                                                                                               |
| `/rdplserver unclaim`                                                                    | 0    | 若你所站的区块属于你，则取消其声明。管理员可借此释放其他所有者的区块                                                                                                                                                                                                                                                                                                                                            |
| `/rdplserver unclaim <radius>`                                                           | 0    | 释放以你为中心、该区块数为半径的正方形内你的区块                                                                                                                                                                                                                                                                                                                                                                |
| `/rdplserver unclaim all`                                                                | 0    | 释放你的队伍或你本人持有的每一个区块                                                                                                                                                                                                                                                                                                                                                                            |
| `/rdplserver claims`                                                                     | 0    | 按维度和区块列出你的声明，合并为连续区段，并附上数量和上限                                                                                                                                                                                                                                                                                                                                                      |
| `/rdplserver claims <team or player>`                                                    | 2    | 列出另一所有者的声明。需要 `opLevel`                                                                                                                                                                                                                                                                                                                                                                            |

#### 前往各处

*服务器命令*

| 命令                                | 等级                 | 作用                                                                                                                                                                             |
| ----------------------------------- | -------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdplserver goto <structure>`      | `gotoLevel`、`3`     | 带你前往最近一个还没有人去过的该结构，查找时不会在途中生成陆地                                                                                                                   |
| `/rdplserver goto <structure> next` | `gotoNextLevel`、`3` | 带你继续前往你在本次会话中尚未被带去过的最近一个，无论它之前是否有人去过                                                                                                         |
| `/rdplserver goto <structure> back` | `gotoBackLevel`、`3` | 带你前往它之前的那一个，沿着本次会话把你送去过的地方向回退                                                                                                                       |
| `/rdplserver goto <biome>`          | `gotoLevel`、`3`     | 带你前往该生物群系最近的地点，以 ID 指定，例如 `minecraft:river`，并落在其地表；`next` 与 `back` 的用法与结构相同。命令方块或控制台无论权限等级如何设置，始终可以运行任何 `goto` |

#### 游戏

*服务器命令*

| 命令                                                       | 等级     | 作用                                                                                                       |
| ---------------------------------------------------------- | -------- | ---------------------------------------------------------------------------------------------------------- |
| `/rdplserver game coin`                                    | 0        | 抛一枚硬币。正面计为 1，反面计为 0                                                                         |
| `/rdplserver game die <sides>`                             | 0        | 掷一个 2 到 1000 面的骰子                                                                                  |
| `/rdplserver game die <name>`                              | 0        | 按权重掷一个[资源包骰子](08-game-modes.md#骰子与牌堆)                                                      |
| `/rdplserver game dice <roll>`                             | 0        | 掷最多 100 个骰子并求和，如 `2d6`、`d20` 或 `3d8-2`。每个骰子都会显示                                      |
| `/rdplserver game advantage [roll]`、`disadvantage [roll]` | 0        | 掷两次，取较大的总数或较小的总数。未指定时为 `1d20`                                                        |
| `/rdplserver game pick player`                             | 0        | 随机选一名在线玩家                                                                                         |
| `/rdplserver game pick team [team]`                        | 0        | 随机选一支计分板队伍，或所指定队伍的一名在线成员                                                           |
| `/rdplserver game deck draw <name>`                        | 0        | 从资源包牌堆的剩余牌中抽一张                                                                               |
| `/rdplserver game deck left <name>`                        | 0        | 牌堆还剩多少张牌                                                                                           |
| `/rdplserver game deck shuffle <name>`                     | 2        | 把所有牌放回                                                                                               |
| `/rdplserver game teamroll [roll]`                         | 0        | 发送者一方的每个人各掷一次，最高者胜，平局抽签决定。没有队伍时只有发送者自己掷                             |
| `/rdplserver game tiebreak [objective]`                    | 2        | 从某个目标并列第一的各方中抽出一方：指定的目标，否则是第一个带 `tiebreak` 的计分目标，再否则是第一个       |
| `/rdplserver game board list`                              | 0        | 世界中的每副棋盘，及其游戏、位置和状态                                                                     |
| `/rdplserver game board start <game> <board> [x y z]`      | 2        | 在发送者所站的位置或给定的位置摆出一副棋盘，并摆好棋子                                                     |
| `/rdplserver game board end <board>`                       | 2        | 移除一副棋盘及其棋子                                                                                       |
| `/rdplserver game board show <board>`                      | 0        | 以字母逐行显示局面，以及每一方的执掌者、其用时和轮到谁走                                                   |
| `/rdplserver game board move <board> <from> <to> [piece]`  | 0        | 按格子名称走子，例如 `e2 e4`，并给出升变成的棋子                                                           |
| `/rdplserver game board resign <board>`                    | 0        | 认输                                                                                                       |
| `/rdplserver game board draw <board>`                      | 0        | 提出和棋，或接受对方的提议                                                                                 |
| `/rdplserver game board takeback <board>`                  | 0        | 请求撤回上一步，或同意对方的请求                                                                           |
| `/rdplserver game board ai <board> <side> <level>`         | 2        | 让电脑以 1 到 4 级执掌一方，或用 0 交还                                                                    |
| `/rdplserver game last [count]`                            | 0        | 最近的掷骰，最新的在前：10 次，或给定的次数，最多 50                                                       |
| `/rdplserver game pass`                                    | 0        | 当计分文件设置了轮流行动时，提前结束发送者所在阵营的行动。从命令方块或控制台执行时，结束当前正在行动的阵营 |
| `/rdplserver game <roll> store <objective>`                | 同该掷骰 | 把掷骰结果写入发送者自己在该计分项上的分数                                                                 |
| `/rdplserver game <roll> audience <who>`                   | 同该掷骰 | 改变谁会得知这次掷骰，取值见下文                                                                           |

任何掷骰都可以以 `store <objective>` 结尾，把结果数字写入发送者自己在该目标中的分数；也可以以 `audience <who>` 结尾，取代资源包的默认值：`self`、`team`（发送者一方，没有队伍时只有发送者）、`all`、`radius <blocks>`（同一世界中该距离内的玩家）或 `silent`，后者只写日志。`/rdpl game` 会转交给它。

### 谁可以使用 goto

*命令*

**开放 `goto`。** `/rdplserver` 的每一部分都需要管理员，即 3 级，只有 `intro` 和 `team` 除外，它们是玩家自己的命令，始终为 0 级；还有 `card`，它是 2 级，这样命令方块就能显示卡片；`game` 的各部分则有[各自的等级](#谁可以使用-game)。三种 `goto` 形式是资源包唯一可以决定的部分：每种都带有自己的权限等级，资源包可以将其调低，彼此之间以及与命令的其余部分之间互不影响。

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

| 设置              | 所控制的内容                     |
| ----------------- | -------------------------------- |
| `locateLevel`     | 原版的 `/locate`                 |
| `gotoLevel`       | `goto <structure>`               |
| `gotoNextLevel`   | `goto <structure> next`          |
| `gotoBackLevel`   | `goto <structure> back`          |
| `gotoPlaceLevels` | 某一个指定地点，对三种形式都生效 |

该值是发送者所需的权限等级。默认为 `3`（管理员）。`2` 还允许协管员，`0` 则对任何玩家开放。无论等级如何设置，命令方块或控制台始终可以运行 `goto`，因此资源包可以把传送放在按钮或压力板上，而不会暴露 `/rdplserver` 的其余部分。这三项设置相互独立：例如，可以让 `next` 对协管员开放以便进行村庄巡游，而 `back` 仍仅限管理员。

由于 `intro` 对所有人开放，任何玩家都能触及 `/rdplserver` 本身，所以其他每个子命令都会自行检查是否为管理员，并以消息拒绝。Tab 补全与此一致：非管理员会看到 `intro`，在资源包设置了阵营时看到 `team`，一旦某个等级允许他们使用，还会看到 `goto`。

`gotoPlaceLevels` 以 `name=level` 条目为单个地点覆盖这三项设置，如上例所示。名称就是你在 `goto` 之后输入的内容：可以是原版的名称，如 `Village` 或 `Mansion`，也可以是在印记条目上以 `locateAs` 注册的名称。匹配时忽略大小写。等级 `4` 高于管理员，会对所有人关闭该地点——这是在其余 `goto` 开放的同时隐藏某一个地点的办法。传送通道不是 `goto` 的地点：传送通道之间的传送遵循传送通道自身的键，`gotoPlaceLevels` 对其不适用。

一个条目为该地点的三种形式设置同一个等级。未列出的地点回落到上面的三项设置，未注册的名称则永远不会匹配。

Tab 补全遵循相同的规则，因此在 `goto` 之后，发送者只会看到他们实际可以被带去的地点。

这些设置位于 `commands` 组中，所以配置中的 `control.commands` 决定了资源包是否能设置它们，而该项为 `off` 时，无论资源包要求什么，一切都保持为管理员等级。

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

| 设置         | 管辖什么                                                                                                                                                                                                |
| ------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `gameLevels` | `game` 的一个部分：`coin`、`die`、`dice`、`advantage`、`disadvantage`、`pick`、`deck draw`、`deck shuffle`、`deck left`、`teamroll`、`tiebreak`、`last`、`pass`，或 `board` 加其动作，例如 `board move` |

等级刻度与 `goto` 相同，`4` 会对所有人关闭某个部分。Tab 补全只提供发送者可以使用的部分。`gameLevels` 与 `goto` 的设置一起位于 `commands` 组中。

### 资源包命令

*命令*

`<namespace>/commands/*.json`

文件名由你自定，多个文件会叠加。每个文件添加一条斜杠命令，任何被 `permission` 允许的人都可以输入，命令带有类型化的参数，使用时运行一个函数。函数以输入命令的玩家身份运行，其中的命令以权限等级 2 执行且不输出聊天内容；若命令来自控制台或命令方块，则以服务器身份运行。命令在服务器启动时添加，之后 `/rdplserver reload` 会添加、修改和移除它们，因此新增、修改或删除的文件只需重新加载即可。若某个命令的文件已不存在，它会回复 `The command /<name> is no longer defined by any pack`。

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
give $(who) mypack:ruby $(count)
say Gave $(count) ruby to $(who): $(note)
```

| 键                | 必需                                  | 值                   | 默认值   | 作用                                                                                                                           |
| ----------------- | ------------------------------------- | -------------------- | -------- | ------------------------------------------------------------------------------------------------------------------------------ |
| `name`            | 否                                    | 文本                 | 文件名   | 斜杠后输入的词，只能包含小写字母、数字和下划线。其他内容会记入日志，并忽略该文件。与其他命令已用的名称重复时同样忽略           |
| `runs`            | `runs`、`script` 或 `scriptFile` 之一 | 函数 ID              | 无       | 要运行的函数。三者都没有的文件会被忽略，日志中会说明。提供该函数的资源包不存在时，每次使用该命令都会记入日志                   |
| `permission`      | 否                                    | 整数 `0` 至 `4`      | `2`      | 所需的权限等级。`0` 允许所有玩家使用，`2` 同时允许命令方块使用，`3` 为管理员。超出 `0` 至 `4` 范围的数字会记入日志，并改用 `2` |
| `args`            | 否                                    | 对象列表             | 无       | 参数，按输入的顺序排列。见下文                                                                                                 |
| `requires`        | 否                                    | 模组 id 列表         | 无       | 除非每一个都已加载，否则跳过该文件。`config:` 和 `file:` 条目的作用与其他任何地方相同                                          |
| `script`          | `runs`、`script` 或 `scriptFile` 之一 | 文本                 | 无       | 代替函数运行的内联 JavaScript。                                                                                                |
| `scriptFile`      | `runs`、`script` 或 `scriptFile` 之一 | 路径                 | 无       | `scripts/` 下同一命名空间中以 `.js` 结尾的路径。                                                                               |
| `side`            | 否                                    | `server` 或 `client` | `server` | `client` 会创建一个在玩家自己的游戏中运行的命令，见下文                                                                        |
| `show`、`hide`    | 否                                    | HUD 文件 id 列表     | 无       | 仅限 `side` 为 `client`：要显示或隐藏的 HUD 元素                                                                               |
| `sound`           | 否                                    | 声音事件 id          | 无       | 仅限 `side` 为 `client`：要播放的声音                                                                                          |
| `volume`、`pitch` | 否                                    | 数字                 | `1.0`    | 仅限 `side` 为 `client`：声音的播放方式                                                                                        |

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

输入的参数过少，或在最后一个参数不是 `text` 时输入过多，都会显示用法行，例如 `/giveruby [who] [count] [note]`，其中必需参数用尖括号，可选参数用方括号。值为 `string` 或 `text` 且以 `@` 开头，或包含 `{ } " \` 之一或换行的，会被用法行拒绝，因此玩家无法将选择器或额外的命令文本混入函数。`number` 以纯数字形式传入。函数运行前，其中每个 `$(name)` 都会替换为参数值，逐行进行；以 `$` 开头的行会去掉该 `$`。命令没有对应参数的 `$(name)` 保持原样，并在命令加载时记入日志。代入数值后无法解析的函数会记入日志，且不运行任何内容。

客户端命令在玩家自己的游戏中运行，因此任何人都可以使用，`permission` 不对其加以限制。它不能使用 `runs`。

```json
{ "name": "bars", "side": "client", "hide": ["mypack:mana"], "sound": "minecraft:block.note.pling" }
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

| 键        | 必需 | 值           | 默认值       | 作用                                                                                                                                                     |
| --------- | ---- | ------------ | ------------ | -------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `guard`   | 是   | 命令名       |              | 要阻止的命令，不带斜杠，例如 `home` 或 `tp`。该命令的别名同样生效。没有名称的文件会被忽略。`rdpl` 和 `rdplserver` 不能设置守卫，该文件会被忽略并记入日志 |
| `when`    | 否   | 对象         | 始终         | 仅当这些条件成立时，守卫才阻止该命令。与卡片的[时机](08-game-modes.md#时机)使用相同的键                                                                  |
| `unless`  | 否   | 对象         | 无           | 仅当这些条件成立时，守卫才放行该命令，否则阻止。与 `when` 使用相同的键                                                                                   |
| `message` | 否   | 语言键或文本 | 原版权限错误 | 以红色显示给被阻止的玩家。不含空格且含点号的文本视为语言键，其余则原样显示                                                                               |

当 `when` 成立或未设置，且 `unless` 不成立或未设置时，命令会被阻止。两者都没有的文件会对所有人阻止该命令，并在日志中发出警告。空的 `when` 或 `unless` 会记入日志并被忽略。守卫只作用于玩家：控制台和命令方块永远不会被阻止，日志会记录每次阻止对应的文件、命令和玩家。第一个阻止命令的守卫才会显示消息。对于 `unless`，应填写玩家使用该命令必须满足的条件；对于 `when`，应填写命令被关闭时的条件。

## 须知

*参考*

- CraftTweaker 和 GroovyScript 在 RDPL 之后运行，因此它们的改动仍然优先。
- 配方在启动时加载，因此修改配方需要重启，除非 `reload` 配置类别中的 `recipes` 为 `true` 且你使用 `/rdplserver reload`。`/reload` 和 `/rdpl reload` 从不重新运行配方文件。
- 当两个资源包对同一事物使用相同名称时，最后一个资源包胜出，日志会写着 `<kind> '<name>' from <later> replaces the one from <earlier>, the last pack wins`。
- 取消事件的 `mod_event` 或 `hook` 脚本条目会阻止其后的条目运行，与其他所有脚本事件一样。`stopOnCancel` 位于 `scripts` 配置类别中：`false` 会运行全部条目，并在其中任一条目取消时才取消。
- 保存在世界自身数据文件夹中的函数仍然优先于资源包中的函数，该世界自己的进度也是如此。
- 已经生成的结构会一直保持加载，直到你离开该世界。
- 文件名区分大小写。如果你文件的大小写与游戏请求的不一致，RDPL 仍会加载它，但会发出警告，因为在 Linux 上它根本找不到。配置的 `packs` 类别中的 `warnOnCaseMismatch` 可关闭这个警告。
- 在 `rdploader` 中放入一个 `pack.png`，即可为资源包设置图标。没有的话会显示 RDPL 的图标。
- 可以通过 `config/mct_resourcedatapackloader_mixin.cfg` 中的 `rootDirectory` 选项移动或重命名该文件夹。也可以使用绝对路径，需要重启。
- 引用裸原版模型的方块状态也会继承原版的纹理。`cube_all` 和 `cross` 这类父模型从方块状态获取纹理，没有问题。
- `forge_marker: 1` 不支持 multipart，所以藤蔓的方块状态必须是普通的原版 multipart，并把纹理写在模型里。
- Forge 加载画面以深色绘制，并以本模组的标志取代 Forge 的标志。`client` 配置类别中的 `darkSplash` 可恢复 Forge 自己的颜色；无论如何，在 `config/splash.properties` 中手动设置的颜色都不会被改动，且需要重启。

## 出现问题时

*参考*

**首先检查 `logs/rdpl.log`。** RDPL 所做的一切都记录在那里，而不是主日志中。进度、战利品表、配方、函数、结构以及每一项内容都会连同其来源的资源包一并记录，任何格式有误的内容都会连同原因一起记录。

**错误会报告给管理员。** 当资源包在加载或运行时引发错误（文件无法解析、脚本运行失败、配方或战利品表格式有误），每位在线的管理员（权限等级 2 或更高）都会收到一条聊天消息："<pack> 出现错误，详情请查看 rdpl.log"。离线的管理员会在下次登录时收到。每个资源包在每次重载时只报告一次，同样的消息也会在服务器启动后不久写入 `logs/latest.log`。消息说明该查看哪个资源包，`rdpl.log` 则说明具体的错误是什么。

**纹理和其他资源则不同。** 它们被请求得太频繁，无法逐一记录，因此改由 `/rdpl unused` 列出你的资源包中尚无任何内容请求过的文件。请在游戏加载完毕后运行。路径正确的文件一定会被请求，所以列出的任何文件通常都是拼写错误，但要记住有些文件只在需要时才加载，例如你所玩语言之外的其他语言。

**内部没有 `assets` 目录的 zip 会被跳过，** `rdploader` 中的任何文件夹也一样，日志会对此作出说明。

**`/rdpl which minecraft:textures/blocks/stone.png`** 会准确告诉你是哪个资源包在提供某个文件，以及它覆盖了什么。

**想看每个资源包提供了什么，** 可在配置的 `packs` 类别中把 `logContents` 设为 `true`。日志随后会列出找到的每个资源包，以及它提供的各类文件数量。默认为 `false`。

**请求名称里带 `#` 的文件**，通常意味着模型里有一个没人填的纹理变量。同一类别中的 `traceUnresolvedVariables` 会在首次出现这种请求时记录一份堆栈跟踪，并指出是谁发出的请求。默认为 `false`。

**如果你怀疑是世界生成的加速优化在作怪，** 配置 `worldgen` 类别中的 `disableOptimizations` 会停用所有预生成和生成优化，让你确认其中是否有一项是原因。默认为 `false`，需要重启。

## 额外功能：原版调整

*参考*

对原版行为的小改动，每一项都在 `tweaks` 配置类别中开关。

| 选项                   | 默认值  | 作用                                                                                      |
| ---------------------- | ------- | ----------------------------------------------------------------------------------------- |
| `promptLeafDecay`      | `true`  | `true`：失去树干的树叶会在一秒内凋落，而不是等待随机刻。`false`：树叶等待随机刻           |
| `lenientPaths`         | `true`  | `true`：可以在方块下方制作草径，并且在其上方放置方块时草径仍会保留。`false`：遵循原版规则 |
| `unbreakableSpawners`  | `false` | `true`：刷怪笼无法被挖掘或炸毁。`false`：可以像平常一样被挖掘和炸毁                       |
| `modernChestPlacement` | `true`  | `true`：箱子的并排方式与 1.13 及之后相同。`false`：箱子保持 1.12.2 的摆放方式             |

另外一些位于 `content` 类别而不是 `tweaks`：

| 选项                         | 默认值 | 作用                                                                                                  |
| ---------------------------- | ------ | ----------------------------------------------------------------------------------------------------- |
| `cactusMaxHeight`            | `3`    | 原版仙人掌最高能长多高                                                                                |
| `caneMaxHeight`              | `3`    | 原版甘蔗最高能长多高                                                                                  |
| `fluidRules`                 | `true` | `true`：读取 `fluid_rules/*.json`，为原版水和岩浆附加反应。`false`：不读取这些文件                    |
| `fluidReactionsPerChunk`     | `16`   | 一个区块每个刻可消耗的反应点数。方块改变消耗 1，函数消耗 4，爆炸消耗 16                               |
| `fluidReactionsPerDimension` | `256`  | 一个维度每个刻可消耗的反应点数，由其所有区块共享                                                      |
| `fluidWatched`               | `4096` | 每个维度最多监视的流体接触数，用于被预算推迟的反应，或设置为按间隔重新检查的反应                      |
| `shovelPaths`                | `true` | `true`：铲子把标记为 `behavesAs` path 的方块变成土径，潜行则将其还原。`false`：铲子不会用它们制作土径 |
| `shovelPathBecomes`          | 空     | 铲子把这些方块变成什么，填方块名。留空则为草径                                                        |
| `shovelPathReverts`          | 空     | 潜行用铲子时把草径还原成什么，填方块名。留空则为泥土                                                  |
| `hoeTilling`                 | `true` | `true`：锄头耕地标记为 `behavesAs` till 的方块。`false`：锄头不耕作它们                               |
| `hoeTillsInto`               | 空     | 锄头把这些方块变成什么，填方块名。留空则为耕地                                                        |

另有两项位于其他类别：

| 选项                    | 默认值  | 作用                                                                                                                                                                                                                                  |
| ----------------------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `hideRecipeBookButton`  | `false` | 位于 `client` 类别。`true`：移除物品栏和工作台界面上的配方书按钮，并让配方书面板保持关闭，即使它之前是打开的。`false`：按钮保留                                                                                                       |
| `loadingScreenPercent`  | `true`  | 位于 `client` 类别。`true`：在世界加载界面显示出生区域的百分比，这样首次加载较慢时会显示进度，而不是一直停在“Building terrain”。`false`：不显示百分比                                                                                 |
| `fixTinkersModelErrors` | `false` | 位于 `compat` 类别。`true`：屏蔽匠魂（Tinkers' Construct）和 Construct's Armory 为每件工具、部件和护甲输出的“Could not load material model”与“Could not load multimodel”错误。不会改变所用的模型，需要重启。`false`：照常输出这些错误 |

**这些会让位于 Universal Tweaks**，因为它修改的是相同的原版方块。具体何时让位，参见 [Universal Tweaks](10-other-mods.md#universal-tweaks)。

**这一切都不会影响资源包。** 这些选项只改变 Minecraft 自己的仙人掌、甘蔗、树叶和草径。你的资源包以 `"type": "cane"` 定义的方块带有自己的 `growth` 部分，无论安装了什么其他内容，它都会长到你设定的高度。`lenientPaths` 还会为使用 `behavesAs` 的资源包方块解除同样的限制，Universal Tweaks 不会触及这一点，因此这一半无论如何都保持开启。

### 不可破坏的刷怪笼

*额外功能：原版调整*

`unbreakableSpawners` 让刷怪笼方块拥有基岩的数值：不可破坏的硬度，以及无物能够幸免的爆炸抗性。无论镐子多好，玩家都无法挖掘它，苦力怕、TNT 或会 `explodes` 的资源包实体也无法将其炸毁。创造模式仍然可以移除它们，正如仍可移除基岩一样，因此资源包作者永远不会被锁在自己的建筑之外。它需要重启，因为这些数值是在游戏完成加载时一次性设定的。

**它针对的是方块，而不是刷怪笼本身。** 没有针对单个刷怪笼的开关。该选项改变的是 `minecraft:mob_spawner` 本身，因此会一次性影响世界中的每一个刷怪笼：放置刷怪笼的四种原版结构、任何模组放置的刷怪笼，以及你自己的资源包放置的刷怪笼。

最后一点就是自定义结构的答案。位于你某个 `.nbt` 模板中、由 `imprint` 条目放置的刷怪笼，是带有自己的方块实体的普通刷怪笼方块，所以选项一开启它就被涵盖了。照常在结构里放置一个刷怪笼，在模板的方块实体数据中设定它刷出什么，再将 `unbreakableSpawners` 设为 `true`，你地牢里的那一个就和原版的一样不可破坏。资源包里无需为此添加任何内容，也没有办法只保护你自己的而让世界中其余的保持可破坏。

### 箱子放置

*额外功能：原版调整*

`modernChestPlacement` 让箱子和陷阱箱的放置方式与 1.13 及之后相同。

- 箱子只会与其正左侧或正右侧的单个箱子相连，并且只有两者朝向相同时才会如此。位于另一个箱子前方或后方的箱子绝不会与其相连。
- 潜行可使新箱子保持单个，除非点击的是单个箱子的侧面：这时它会与该箱子相连，并转向与其相同的朝向。
- 箱子可以紧挨着大箱子放置，并保持为单个，因此可以沿墙摆出一排箱子。

每个箱子都会记住它的搭档，所以已放置的箱子在重载后仍保持成对或单个，漏斗或管道只会填充它所接触的那个箱子，破坏其中一半会使另一半变为单个。在该选项设为 `true` 之前放置的箱子，或由世界生成和结构放置的箱子，仍像 1.12 一直以来那样配对。没有安装 RDPL 的客户端仍会把两个相接的单箱绘制成一个大箱子，不过打开时它们是分开的。

## 额外功能：修复 JEI 插件冲突

*参考*

有些模组会在提供配方的模组完成初始化之前就查询 JEI 的配方注册表，这会使日志里充斥着数以百计无害但烦人的错误，并可能悄悄破坏某个模组的 JEI 集成。RDPL 会自动检测到这种情况并纠正通知顺序。它适用于 Just Enough Items 和 Had Enough Items。如果两者都没有安装，则什么也不会发生。

## 额外功能：减少启动错误

*参考*

- 引用了没有任何模组实际注册过的物品的配方，通常是在模组自己的配置中被禁用的内容，会被跳过，而不是抛出解析错误。数量只会记录一次。（`skipMissingItems`）
- 奖励某个后来被脚本移除的配方的进度仍会加载，而不是失败。它们只是永远不会解锁该配方，整组情况会汇总成一行。（`tolerateMissingInAdvancements`）

[目录](../../HOWTO.md#简体中文) · [← 上一页](10-other-mods.md)
