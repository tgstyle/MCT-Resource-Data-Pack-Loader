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

| 键                                                                                                          | 值                                   | 作用                                                                                                                                                                                                                                     |
| ----------------------------------------------------------------------------------------------------------- | ------------------------------------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `explosionMode`                                                                                             | `HEAL`、`EJECT_DROPS`、`VISUAL_TOSS` | 爆炸之后会发生什么                                                                                                                                                                                                                       |
| `healCreepers`、`healNonPlayerTNT`、`healWither`、`healAll`                                                 | true 或 false                        | `true`：这些爆炸会被处理。`false`：它们交由游戏自身的爆炸处理                                                                                                                                                                            |
| `processPlayerIgnitedTNT`                                                                                   | true 或 false                        | `true`：玩家点燃的 TNT 与其他爆炸一同处理。`false`：它交由游戏自身的爆炸处理                                                                                                                                                             |
| `customEntitiesToHeal`                                                                                      | 实体名称列表                         | 其他模组造成的爆炸，以 `modid:entity` 命名                                                                                                                                                                                               |
| `healFullTrees`                                                                                             | true 或 false                        | `true`：被爆炸削去一角的树会被整棵取走或整棵恢复，而不是被拦腰截断。`false`：被削去一角的树会被拦腰截断                                                                                                                                  |
| `maxTreeSize`                                                                                               | 数字                                 | 一棵树最多可以占用多少方块，超过则不予处理                                                                                                                                                                                               |
| `minimumTicksBeforeHeal`、`randomTickVar`                                                                   | 数字                                 | 多久之后开始修复，以及修复节奏有多参差不齐                                                                                                                                                                                               |
| `overrideBlocks`                                                                                            | true 或 false                        | `true`：修复时覆盖此后在坑洞中建造的内容。`false`：修复时保留此后在坑洞中建造的内容                                                                                                                                                      |
| `enableFakeTossedBlocks`                                                                                    | true 或 false                        | `true`：从爆炸中飞出的碎片。`false`：没有碎片飞出                                                                                                                                                                                        |
| `enableExplosionFlash`                                                                                      | true 或 false                        | `true`：爆炸瞬间的明亮闪光。`false`：没有闪光                                                                                                                                                                                            |
| `explosionFlashDuration`、`explosionFlashLightLevel`、`explosionFlashParticleCount`、`explosionFlashPulses` | 数字                                 | 闪光持续多久、有多亮、喷出多少粒子，以及脉动多少次                                                                                                                                                                                       |
| `enableExplosionSmoke`                                                                                      | true 或 false                        | `true`：事后升起的烟柱。`false`：没有烟雾                                                                                                                                                                                                |
| `explosionSmokeDuration`、`explosionSmokeParticleCount`                                                     | 数字                                 | 烟雾持续多久，以及有多浓                                                                                                                                                                                                                 |
| `playerTNTAlwaysDrops`、`playerTNTDropFullBlocks`                                                           | true 或 false                        | `playerTNTAlwaysDrops` 为 `true`：玩家自己的 TNT 总会掉落真实物品并移除方块，无论爆炸模式如何；`false`：依爆炸模式而定。`playerTNTDropFullBlocks` 为 `true`：这些掉落物是完整方块，与精准采集一致；`false`：方块的普通掉落物             |
| `enableDropSuppression`、`dtSpecialDrops`                                                                   | true 或 false                        | `enableDropSuppression` 为 `true`：在修复和抛射模式下，爆炸不会生成零散物品（种子、木棍、藤蔓）；`false`：这些物品可能生成。`dtSpecialDrops` 为 `true`：Dynamic Trees 的方块只掉落普通原木和木棍；`false`：掉落完整的 Dynamic Trees 物品 |
| `preventMobDrops`                                                                                           | true 或 false                        | `true`：被爆炸杀死的生物不掉落物品。`false`：它们仍会掉落，与原版一致                                                                                                                                                                    |
| `blockConversions`                                                                                          | 规则列表                             | 被炸的方块变成什么而不是原样恢复，使建筑每次爆炸磨损一级                                                                                                                                                                                 |

`blockConversions` 决定被炸的方块变成什么，而不是原样恢复。一条规则写作 `<source>=<result>[@chance]`：source 是方块 id，或以 `#` 开头的方块标签；result 是方块 id，或用 `nothing` 表示留空；chance 取值 0.0 到 1.0，默认为 1.0。第一条匹配的规则生效，所以具体的规则要放在宽泛的规则之上，并且已经是某条规则结果的方块不会再被转换，因此一堵墙每次爆炸只会退化一级，而不会被磨损殆尽。

**完全原版的外观：** `EJECT_DROPS`，并将 `healFullTrees`、`enableFakeTossedBlocks`、`enableExplosionFlash`、`enableExplosionSmoke`、`preventMobDrops` 和 `playerTNTAlwaysDrops` 全部设为 `false`。每个键都支持按维度设置。

**原版客户端**看不到任何异常。闪光是唯一会放置方块的功能，因此把 `vanillaClients` 设为 `true` 时它会被强制为 `false`；其余一切都是纯客户端也能理解的粒子和物品。

不属于资源包键的内容：Blast Plaster 的调试日志，以及它的原木与树叶配对（树木的识别必须在整个游戏中只有一个答案）。这两项都保留在 Blast Plaster 自己的配置中。

---

[目录](../../HOWTO.md#简体中文) · [← 上一页](09-control-2.md) · [下一页 →](11-reference.md)
