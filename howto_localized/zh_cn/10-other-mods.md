[目录](../../HOWTO.md#简体中文) · [← 上一页](09-control-2.md) · [下一页 →](11-reference.md)

# 其他模组

## Blast Plaster 集成

*其他模组*

`<namespace>/blastplaster/*.json`

文件名由你自定，只读取该文件夹，多个文件会叠加。

Blast Plaster 负责处理爆炸之后的行为：逐方块修复弹坑、感知树木的整棵砍伐、掉落物控制。它本身只读取一份全局配置。由资源包驱动时，它会**按维度**响应，由资源包给出决定，而不是让玩家去编辑配置。没有资源包文件，或者没有安装 Blast Plaster，这里的内容都不起任何作用，该文件夹会被跳过并在日志中留下一行。

写在文件顶层的键适用于所有地方；`dimensions` 块则按 id 为某个维度覆盖它们。资源包从未提及的任何键都保持 Blast Plaster 自身配置所写的值，因此资源包只需设置自己关心的几项，其余保持不动。

下面一次性展示每个键。实际文件只写需要的那些。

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
  "blockConversions": ["minecraft:stone=minecraft:cobblestone@0.75", "#minecraft:logs=minecraft:stripped_oak_log@0.5"],
  "dimensions": {
    "minecraft:the_nether": { "explosionMode": "HEAL", "minimumTicksBeforeHeal": 200 },
    "minecraft:the_end": { "enableExplosionSmoke": false }
  }
}
```

`explosionMode` 是主开关：`HEAL` 会随时间修复弹坑，`EJECT_DROPS` 保留坑洞并掉落大约三分之一的方块（原版行为），`VISUAL_TOSS` 保留坑洞且不掉落任何东西。由资源包驱动时，默认值为 `EJECT_DROPS`（而不是 Blast Plaster 的 `HEAL`），因此未配置的安装表现得与原版一致。

| 键                                                                                                          | 值                                   | 作用                                                                                                                                                                                                                                |
| ----------------------------------------------------------------------------------------------------------- | ------------------------------------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `explosionMode`                                                                                             | `HEAL`、`EJECT_DROPS`、`VISUAL_TOSS` | 爆炸之后会发生什么                                                                                                                                                                                                                  |
| `healCreepers`、`healNonPlayerTNT`、`healWither`、`healAll`                                                 | true 或 false                        | `true`：这些爆炸会被处理。`false`：它们不受影响                                                                                                                                                                                     |
| `processPlayerIgnitedTNT`                                                                                   | true 或 false                        | `true`：玩家点燃的 TNT 与其他爆炸一同处理。`false`：不予处理                                                                                                                                                                        |
| `customEntitiesToHeal`                                                                                      | 实体名称列表                         | 其他模组造成的爆炸，以 `modid:entity` 命名                                                                                                                                                                                          |
| `healFullTrees`                                                                                             | true 或 false                        | `true`：被爆炸削去一角的树会被整棵取走或整棵恢复。`false`：树会被拦腰截断                                                                                                                                                           |
| `maxTreeSize`                                                                                               | 数字                                 | 一棵树最多可以占用多少方块，超过则不予处理                                                                                                                                                                                          |
| `minimumTicksBeforeHeal`、`randomTickVar`                                                                   | 数字                                 | 多久之后开始修复，以及修复节奏有多参差不齐                                                                                                                                                                                          |
| `overrideBlocks`                                                                                            | true 或 false                        | `true`：修复时覆盖此后在坑洞中建造的内容。`false`：修复时不触碰这些内容                                                                                                                                                             |
| `enableFakeTossedBlocks`                                                                                    | true 或 false                        | `true`：碎片从爆炸中飞出。`false`：没有碎片飞出                                                                                                                                                                                     |
| `enableExplosionFlash`                                                                                      | true 或 false                        | `true`：爆炸瞬间的明亮闪光。`false`：没有闪光                                                                                                                                                                                       |
| `explosionFlashDuration`、`explosionFlashLightLevel`、`explosionFlashParticleCount`、`explosionFlashPulses` | 数字                                 | 闪光持续多久、有多亮、喷出多少粒子，以及脉动多少次                                                                                                                                                                                  |
| `enableExplosionSmoke`                                                                                      | true 或 false                        | `true`：事后升起的烟柱。`false`：没有烟雾                                                                                                                                                                                           |
| `explosionSmokeDuration`、`explosionSmokeParticleCount`                                                     | 数字                                 | 烟雾持续多久，以及有多浓                                                                                                                                                                                                            |
| `playerTNTAlwaysDrops`、`playerTNTDropFullBlocks`                                                           | true 或 false                        | `playerTNTAlwaysDrops` `true`：玩家自己的 TNT 总是掉落真实物品并移除方块，无论爆炸模式如何；`false`：按爆炸模式处理。`playerTNTDropFullBlocks` `true`：这些掉落物是完整的方块，与精准采集相同；`false`：方块的普通掉落物            |
| `enableDropSuppression`、`dtSpecialDrops`                                                                   | true 或 false                        | `enableDropSuppression` `true`：在 `HEAL` 和 `VISUAL_TOSS` 模式下，爆炸不会生成多余的物品（种子、木棍、藤蔓）；`false`：可以生成。`dtSpecialDrops` `true`：Dynamic Trees 方块掉落普通原木和木棍；`false`：完整的 Dynamic Trees 物品 |
| `preventMobDrops`                                                                                           | true 或 false                        | `true`：被爆炸杀死的生物不掉落任何东西。`false`：仍会掉落                                                                                                                                                                           |
| `blockConversions`                                                                                          | 规则列表                             | 被炸的方块变成什么而不是原样恢复，使建筑每次爆炸磨损一级                                                                                                                                                                            |

`blockConversions` 决定被炸的方块变成什么，而不是原样恢复。一条规则写作 `<source>=<result>[@chance]`：source 是方块 id，或以 `#` 开头的方块标签；result 是方块 id，或用 `nothing` 表示留空；chance 取值 0.0 到 1.0，默认为 1.0。第一条匹配的规则生效，所以具体的规则要放在宽泛的规则之上，并且已经是某条规则结果的方块不会再被转换，因此一堵墙每次爆炸只会退化一级，而不会被磨损殆尽。

**完全原版的外观：** `EJECT_DROPS`，并将 `healFullTrees`、`enableFakeTossedBlocks`、`enableExplosionFlash`、`enableExplosionSmoke`、`preventMobDrops` 和 `playerTNTAlwaysDrops` 全部设为 `false`。每个键都支持按维度设置。

**原版客户端**看不到任何异常。闪光是唯一会放置方块的功能，因此设置了 `vanillaClients` 时它会被强制设为 `false`；其余一切都是纯客户端也能理解的粒子和物品。

不属于资源包键的内容：Blast Plaster 的调试日志，以及它的原木与树叶配对（树木的识别必须在整个游戏中只有一个答案）。这两项都保留在 Blast Plaster 自己的配置中。

## 配方查看器文件

*其他模组*

`data/<namespace>/viewer/*.json`（RDPL 客户端）

文件名由你决定，只读取该文件夹，多个文件会叠加生效。查看器文件让配方查看器显示什么，而不改变游戏本身：它可以添加说明页，隐藏物品、流体、配方和整个分类，添加物品堆叠，区分同一物品的不同变体，指定催化剂，并把物品归入分组。它适用于 JEI、REI 和 EMI，没有其中任何一个时不起作用；键之后的表格说明每个查看器读取哪些内容。

```json
{
  "info": [ { "items": ["mypack:rune_blade"], "text": "mypack.info.rune_blade" } ],
  "hide_recipes": { "names": ["minecraft:crafting_table"], "types": ["minecraft:fuel"] },
  "add_items": ["minecraft:diamond_sword{tier:2}"],
  "hide_items": ["minecraft:bedrock", "#c:ingots/copper"],
  "hide_fluids": ["lava"],
  "subtypes": { "minecraft:diamond_sword": ["tier"] },
  "catalysts": [ { "category": "minecraft:smelting", "items": ["mypack:forge"] } ],
  "remove_catalysts": [ { "category": "minecraft:smelting", "items": ["minecraft:furnace"] } ],
  "hide_info": ["minecraft:clay"],
  "category_order": ["minecraft:smelting", "minecraft:crafting"],
  "add_fluids": ["minecraft:water"],
  "hide_ingredients": [ { "type": "mezz.jei.api.neoforge.NeoForgeTypes.FLUID_STACK", "entries": ["minecraft:lava"] } ],
  "groups": [ { "id": "mypack:runes", "name": "mypack.group.runes", "items": ["mypack:rune_blade"] } ]
}
```

| 键                 | 作用                                                                                                                                                                                                                                                                                                                                                              |
| ------------------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`         | 必须存在的模组、命名空间或 `config:` 选项，与其他整合包文件相同                                                                                                                                                                                                                                                                                                   |
| `info`             | 每一项列出 `items` 和 `text`。`text` 是语言键，绘制页面时从整合包的 `assets/<namespace>/lang` 中翻译。写作 `#name` 的物品表示该物品标签中的每个物品                                                                                                                                                                                                               |
| `hide_recipes`     | 配方选择器的各键（`names`、`namespaces`、`regex`、`inputs`、`outputs`、`groups`、`paths`、`match`）按配方 id 隐藏合成配方，其他配方则按其分类隐藏。`types` 列出 `minecraft:fuel` 这样的 id，并连同其配方隐藏其中的每一个；键之后的表格说明每个查看器接受哪种 id。没有任何已加载插件注册的 id 会被记录，该分类照常显示                                             |
| `add_items`        | 添加到物品列表的物品堆叠，写作物品 id，可选带 `{nbt}`，如 `minecraft:diamond_sword{tier:2}`。NBT 成为物品数据，游戏没有对应组件的键保留为自定义数据。JEI 每个物品只显示一项，因此仅因自定义数据而与普通物品不同的堆叠，只有 `subtypes` 为该物品列出这些键时才会显示。未知物品会被记录并跳过                                                                       |
| `hide_items`       | 从物品列表中隐藏的物品。名称写法与禁用文件的 `names` 相同，`#name` 表示物品标签。物品仍保留在游戏中                                                                                                                                                                                                                                                               |
| `hide_fluids`      | 从 JEI 中隐藏的流体，按流体 id 指定，如 `minecraft:lava`；不带命名空间的名称视为 `minecraft`。不是已注册流体的名称会被记录并跳过                                                                                                                                                                                                                                  |
| `subtypes`         | 从物品 id 到顶层自定义数据键列表的对象。该物品的堆叠若所列数值不同，则在 JEI 中各自拥有条目和配方查询                                                                                                                                                                                                                                                             |
| `catalysts`        | 每一项指定 JEI 的 `category` id 和作为其催化剂显示的 `items`，使该分类的配方页面显示这些物品，搜索这些物品时也能找到该分类                                                                                                                                                                                                                                        |
| `groups`           | 每一项有一个 `id`、一个作为语言键的 `name`，以及与 `hide_items` 相同写法的 `items`。REI 会在物品列表中把它们显示为可折叠的条目。JEI 和 EMI 没有物品分组的接口，因此列出分组的文件会被记录，分组也不会显示                                                                                                                                                         |
| `remove_catalysts` | 每一项指定一个 JEI 的 `category` id（查看器自有的，如 `minecraft:smelting`），以及要从其催化剂中移除的 `items`，无论由哪个模组添加；该分类保留。名称写法与 `hide_items` 相同。没有任何插件注册的 id 不匹配任何内容                                                                                                                                                |
| `hide_info`        | 写法与 `hide_items` 相同的物品。信息分类中列出其中任一物品的每个说明页都会被隐藏，无论由哪个模组添加                                                                                                                                                                                                                                                              |
| `category_order`   | 分类 id，查看器自有的，如 `minecraft:smelting`。列出的分类按此顺序排在最前，其余分类按各自的常规顺序排在后面。多个文件按加载顺序叠加                                                                                                                                                                                                                              |
| `add_fluids`       | 按流体 id 添加到配料列表的流体，如 `minecraft:water`，每种 1000 mB。不带命名空间的名称视为 `minecraft`。不是已注册流体的 id 会被记录并跳过                                                                                                                                                                                                                        |
| `add_ingredients`  | 每一项有 `type` 和 `entries`。`type` 是写作 `package.Class.FIELD` 的 JEI 静态字段，如 `mezz.jei.api.constants.VanillaTypes.ITEM_STACK`，或 REI、EMI 的配料类型 id，如 `minecraft:item` 或 `minecraft:fluid`。`entries` 为注册表 id，末尾可加 `*` 作通配符。它只恢复同一次加载中被查看器文件隐藏的内容，不恢复其他模组隐藏的内容；未找到的类型或条目会被记录并跳过 |
| `hide_ingredients` | 写法与 `add_ingredients` 相同，匹配的配料会从查看器中隐藏，配料仍保留在游戏中。JEI 的流体类型为 `mezz.jei.api.neoforge.NeoForgeTypes.FLUID_STACK`，每种流体写其 id，如 `minecraft:lava`                                                                                                                                                                           |

各查看器读取的内容：

| 键                 | JEI                          | REI                                                                                                                | EMI                                                                                       |
| ------------------ | ---------------------------- | ------------------------------------------------------------------------------------------------------------------ | ----------------------------------------------------------------------------------------- |
| `info`             | 是                           | 是                                                                                                                 | 是                                                                                        |
| `hide_recipes`     | 是，`types` 接受 JEI 分类 id | 是，`types` 接受配方类型 id 或 REI 分类 id；JEI 的原版 id 如 `minecraft:fuel` 对应 REI 的 `minecraft:plugins/fuel` | 是，针对游戏配方管理器中的配方，按选择器的键或 `types` 选取；`types` 同样接受 EMI 分类 id |
| `add_items`        | 是                           | 是                                                                                                                 | 是                                                                                        |
| `hide_items`       | 是                           | 是                                                                                                                 | 是                                                                                        |
| `hide_fluids`      | 是                           | 是                                                                                                                 | 是                                                                                        |
| `subtypes`         | 是                           | 是                                                                                                                 | 是                                                                                        |
| `catalysts`        | 是                           | 是                                                                                                                 | 是，`category` 接受 EMI 分类 id                                                           |
| `groups`           | 否                           | 是，以可折叠条目显示                                                                                               | 否，记为不支持                                                                            |
| `remove_catalysts` | 是                           | 是                                                                                                                 | 是，在所有插件注册之后应用，因此之后由其他模组添加的工作台会保留                          |
| `hide_info`        | 是                           | 是                                                                                                                 | 是                                                                                        |
| `category_order`   | 是                           | 是，在 REI 的分类顺序中排在最前，仅对本次会话有效；只有 REI 保存时才写入其自身配置                                 | 是                                                                                        |
| `add_fluids`       | 是                           | 是                                                                                                                 | 是                                                                                        |
| `add_ingredients`  | 同 `hide_ingredients`        | 同 `hide_ingredients`；同一条目若同时被添加和隐藏，添加优先                                                        | 同 `hide_ingredients`                                                                     |
| `hide_ingredients` | 是                           | 是，类型为 `minecraft:item`、`minecraft:fluid` 或任何 REI 配料类型 id                                              | 是，适用于物品和流体；其他类型会被记录并跳过                                              |

每次配方查看器启动时都会读取这些文件，因此更改要在查看器重启后才会显示。

---

[目录](../../HOWTO.md#简体中文) · [← 上一页](09-control-2.md) · [下一页 →](11-reference.md)
