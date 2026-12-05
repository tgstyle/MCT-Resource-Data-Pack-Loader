[目录](../../HOWTO.md#简体中文) · [← 上一页](06-the-world-1.md) · [下一页 →](07-generating-the-world.md)

## 洞穴区域

*世界*

`<namespace>/caveregions/*.json`

文件路径就是区域的名称，世界生成条目随后在 `caveRegions` 中引用它。其中的裸名称取该条目自己的命名空间。

在地下绘制具名区域，是游戏洞穴生物群系在资源包中的对应物。地下被划分为圆角的单元格，宽 `caveRegionCells` 个方块，高 `caveRegionCellsY` 个方块，二者都是 `terrain` 键，每个单元格按权重抽取一个区域，也可能一个都不抽中。区域所做的一切都由种子确定性地得出，所以区块之间互相一致，而无需跨边界写入。

### 区域文件

*洞穴区域*

下面一次列出了所有键。实际的文件只写需要的那些。

```json
{
  "weight": 3,
  "minHeight": -56,
  "maxHeight": 16,
  "waterLevel": 0,
  "skyStone": "minecraft:end_stone",
  "skyIslands": 0.5,
  "skyThickness": 2.0,
  "dimensions": ["minecraft:overworld"],
  "biome": "minecraft:mushroom_fields",
  "floorCover": "minecraft:mycelium",
  "floorChance": 0.8,
  "ceilingCover": "minecraft:brown_mushroom_block",
  "ceilingChance": 0.3,
  "coverReplace": ["minecraft:stone", "mypack:slate"],
  "keepDefaultSpawns": false,
  "spawns": [
    { "entity": "minecraft:mooshroom", "type": "creature", "weight": 12, "min": 2, "max": 4 }
  ],
  "structures": [
    { "structure": "mypack:cave_shrine", "weight": 3 },
    "mypack:cave_well"
  ],
  "structureChance": 0.5,
  "structureLoot": "minecraft:chests/simple_dungeon",
  "ambientSound": "minecraft:block.water.ambient",
  "soundChance": 0.02,
  "particle": "minecraft:dripping_water",
  "particleChance": 0.002,
  "requires": ["mypack"]
}
```

| 键                  | 值                           | 默认值                                                     | 作用                                                                                                                                                                                                                                                       |
| ------------------- | ---------------------------- | ---------------------------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `weight`            | 整数                         | `1`                                                        | 此区域赢得的单元格份额。`0` 将其关闭                                                                                                                                                                                                                       |
| `minHeight`         | 整数                         | 世界底部                                                   | 区域存在的高度带的底部                                                                                                                                                                                                                                     |
| `maxHeight`         | 整数                         | `48`                                                       | 该高度带的顶部。中心位于高度带之外的单元格永远不会选中此区域                                                                                                                                                                                               |
| `waterLevel`        | 整数                         | 无                                                         | 把区域内的地下水位固定在这个高度，取代那里的含水层。它保持在海平面以下，并且至少比深层熔岩高两个方块                                                                                                                                                       |
| `skyStone`          | 方块                         | 无                                                         | 区域内天空陆地所用的方块，取代生物群系和世界的 `skyStone`                                                                                                                                                                                                  |
| `skyIslands`        | -1.0 到 1.0                  | 沿用生物群系的                                             | 区域内天空陆地聚成岛屿的难易程度，优先于生物群系和世界的 `skyIslands`                                                                                                                                                                                      |
| `skyThickness`      | 0.0 到 8.0                   | 沿用生物群系的                                             | 区域内天空岛屿有多厚实，优先于生物群系和世界的 `skyThickness`                                                                                                                                                                                              |
| `dimensions`        | 维度 id 列表                 | 全部                                                       | 区域出现在哪些维度中，包括资源包自己的维度。带 `biome` 的区域只会在生物群系按气候放置的地方显示它：主世界、下界，以及继承主世界生物群系的资源包维度                                                                                                        |
| `floorCover`        | 方块                         | 无                                                         | 替换区域内洞穴地面的顶层方块                                                                                                                                                                                                                               |
| `floorChance`       | 0.0 到 1.0                   | `1.0`                                                      | 地面有多少会被覆盖                                                                                                                                                                                                                                         |
| `ceilingCover`      | 方块                         | 无                                                         | 替换区域内洞穴顶部的方块                                                                                                                                                                                                                                   |
| `ceilingChance`     | 0.0 到 1.0                   | `1.0`                                                      | 顶部有多少会被覆盖                                                                                                                                                                                                                                         |
| `coverReplace`      | 方块列表                     | 游戏的基础石头、矿石、圆石、砂岩、陶瓦、末地石和黑曜石方块 | 覆盖层可以替换什么。列出的方块只匹配其自身：`minecraft:stone` 不会同时覆盖安山岩、深板岩或凝灰岩，所以要把地面可能出现的每一种石头都列出来                                                                                                                 |
| `spawns`            | 列表                         | 无                                                         | 在区域内生成的生物，与生物群系的 `spawns` 接受的条目相同：`entity`、`type`（monster、creature、ambient 或 water）、`weight`（`8`），以及表示群体规模的 `min`（`1`）和 `max`（`4`）。能看到天空的位置交给生物群系处理，覆盖层也是如此                       |
| `keepDefaultSpawns` | 布尔值                       | `false`                                                    | `true`：在区域自己的列表之外保留生物群系原有的生成列表。`false`：区域的列表在区域内完全取代它                                                                                                                                                              |
| `structures`        | 列表                         | 无                                                         | 每个区域单元格放置一次的结构，位于单元格的中心，并贴合到洞穴地面，就像游戏为洞穴生物群系提供地标那样。条目是 `namespace:name` 模板，或者用 `{ "structure": "...", "weight": 3 }` 在多个之间选择                                                            |
| `structureChance`   | 0.0 到 1.0                   | `1.0`                                                      | 区域的每个单元格实际得到其结构的几率                                                                                                                                                                                                                       |
| `structureLoot`     | `namespace:path`             | 无                                                         | 已放置结构内的每个箱子首次被打开时所用的战利品表                                                                                                                                                                                                           |
| `respawn`           | 对象                         | 无                                                         | 玩家清空后，把已放置的结构恢复回来。[重生结构](07-generating-the-world.md#重生结构)                                                                                                                                                                        |
| `biome`             | 生物群系名称                 | 无                                                         | 区域在其体积内上报的生物群系，以 3D 生物群系的形式写入。让区域拥有自己的植被、草地和水的颜色、音乐与环境音，并让原版的生成权重读取它。上方的地表不受影响，因为只写入区域所占据的单元格。省略时，区域保留周围原有的生物群系，仍会铺设它的覆盖层、结构和生成 |
| `requires`          | 模组 id 或资源包命名空间列表 | 无                                                         | 除非全部存在，否则跳过该区域                                                                                                                                                                                                                               |
| `ambientSound`      | 音效名称                     | 无                                                         | 不时向站在区域内的玩家播放的音效，就像游戏的生物群系添加自己的洞穴音效那样。由服务器仅发送给该玩家                                                                                                                                                         |
| `soundChance`       | 0.0 到 1.0                   | `0.0111`                                                   | `ambientSound` 每刻播放的几率                                                                                                                                                                                                                              |
| `particle`          | 粒子名称                     | 无                                                         | 在区域内玩家周围显示的粒子，是游戏中自身不带设置的粒子之一，例如 `minecraft:dripping_water`、`minecraft:happy_villager` 或 `minecraft:underwater`。`dripWater` 这样的 1.12.2 名称会随其资源包一并转换。只有区域内的空气方块才会显示它                      |
| `particleChance`    | 0.0 到 1.0                   | `0.00625`                                                  | 现代生物群系的粒子密度：每刻约 667 个玩家 16 个方块范围内的位置，按每 10 刻一步统计，其中这一比例的位置会显示粒子。数量上限为每 10 刻 200 个位置，所以高于约 0.03 的值没有区别                                                                             |

### 单元格

*洞穴区域*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "caveRegionCells": 128,
    "caveRegionCellsY": 64,
    "caveRegionPlainWeight": 4
  }
}
```

| 设置                    | 类型           | 默认值 | 作用                                                                                                                                    |
| ----------------------- | -------------- | ------ | --------------------------------------------------------------------------------------------------------------------------------------- |
| `caveRegionCells`       | 整数，单位为格 | `128`  | 一个区域单元格有多宽                                                                                                                    |
| `caveRegionCellsY`      | 整数，单位为格 | `64`   | 一个区域单元格有多高                                                                                                                    |
| `caveRegionPlainWeight` | 整数           | `4`    | 每个单元格抽取时，普通、无区域的地下所占的权重。越高，地下没有任何区域的部分越多：只有一个权重为 1 的区域时，约五分之一的单元格会得到它 |

地下有多少保持普通，由 `caveRegionPlainWeight` 这个 `terrain` 键决定，默认 `4`：只有一个权重为 1 的区域时，约五分之一的单元格会得到该区域。覆盖层作用于顶盖之下，所以延伸到地面之上的区域永远不会在地表显示。覆盖层在每个洞穴中都有效，无论是哪种生成器挖出的。

### 区域内的特征

*洞穴区域*

特征通过普通[世界生成条目](07-generating-the-world.md#世界生成条目)上的两个键与区域联系起来。`caveRegions` 列出某个条目可以在哪些区域中生成，在放置位置处检查，所以蘑菇、晶体或其他任何东西都只会出现在它们的区域内。`snap` 会先把每次尝试竖直移动到最近的洞穴表面：`floor` 用于立着的东西，`ceiling` 用于悬挂的东西。类似滴水石的区域不需要任何新形状：

```json
{
  "block": "mypack:stone_spike",
  "attempts": { "min": 4, "max": 8 },
  "minHeight": -60,
  "maxHeight": 40,
  "caveRegions": ["dripstone"],
  "snap": "ceiling",
  "replace": ["minecraft:air"],
  "shape": { "type": "spire", "radius": 1, "height": { "min": 2, "max": 6 }, "taper": "needle", "hanging": true }
}
```

`minecraft:air` 的 `replace` 很重要：已放置形状所覆盖的内容会按 `replace` 检查，其默认值是石头，所以任何建在开阔洞穴空间中的东西都需要列出空气。同一个条目改为 `"snap": "floor"` 且不带 `hanging`，就会长出与之对应的石笋。区域过滤对每一种放置形状都有效；`belt` 和 `field` 按各自的规则放置，会忽略它。

---

[目录](../../HOWTO.md#简体中文) · [← 上一页](06-the-world-1.md) · [下一页 →](07-generating-the-world.md)
