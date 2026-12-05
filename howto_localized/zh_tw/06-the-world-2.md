[目錄](../../HOWTO.md#繁體中文) · [← 上一頁](06-the-world-1.md) · [下一頁 →](07-generating-the-world.md)

## 洞穴區域

*世界*

`<namespace>/caveregions/*.json`

檔案路徑即區域的名稱，世界生成項目隨後在 `caveRegions` 中引用它。那裡的單純名稱會採用該項目自己的命名空間。

在地下繪製具名區域，是遊戲洞穴生態域在資源包中的對應物。地下被劃分為圓角的單元格，寬 `caveRegionCells` 個方塊，高 `caveRegionCellsY` 個方塊，二者都是 `terrain` 鍵，每個單元格依權重抽取一個區域，也可能一個都不抽中。區域所做的一切都由種子碼確定性地得出，所以區塊之間互相一致，而無需跨邊界寫入。

### 區域檔案

*洞穴區域*

這裡一次列出所有鍵。實際的檔案只寫需要的那些。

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

| 鍵                  | 值                           | 預設                                                         | 作用                                                                                                                                                                                                                                                 |
| ------------------- | ---------------------------- | ------------------------------------------------------------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `weight`            | 整數                         | `1`                                                          | 此區域贏得的單元格份額。`0` 將其關閉                                                                                                                                                                                                                 |
| `minHeight`         | 整數                         | 世界底部                                                     | 區域存在的高度帶的底部                                                                                                                                                                                                                               |
| `maxHeight`         | 整數                         | `48`                                                         | 該高度帶的頂部。中心位於高度帶之外的單元格永遠不會選中此區域                                                                                                                                                                                         |
| `waterLevel`        | 整數                         | 無                                                           | 把區域內的地下水位固定在這個高度，取代那裡的含水層。它保持在海平面以下，並且至少比深層熔岩高兩個方塊                                                                                                                                                 |
| `skyStone`          | 方塊                         | 無                                                           | 區域內天空陸地所用的方塊，取代生態域和世界的 `skyStone`                                                                                                                                                                                              |
| `skyIslands`        | -1.0 到 1.0                  | 沿用生態域的                                                 | 區域內天空陸地聚成島嶼的難易程度，優先於生態域和世界的 `skyIslands`                                                                                                                                                                                  |
| `skyThickness`      | 0.0 到 8.0                   | 沿用生態域的                                                 | 區域內天空島嶼有多厚實，優先於生態域和世界的 `skyThickness`                                                                                                                                                                                          |
| `dimensions`        | 維度 id 清單                 | 全部                                                         | 區域出現在哪些維度中，包括資源包自己的維度。帶 `biome` 的區域只會在生態域依氣候放置的地方顯示它：主世界、地獄，以及繼承主世界生態域的資源包維度                                                                                                      |
| `floorCover`        | 方塊                         | 無                                                           | 取代區域內洞穴地面的頂層方塊                                                                                                                                                                                                                         |
| `floorChance`       | 0.0 到 1.0                   | `1.0`                                                        | 地面有多少會被覆蓋                                                                                                                                                                                                                                   |
| `ceilingCover`      | 方塊                         | 無                                                           | 取代區域內洞穴頂部的方塊                                                                                                                                                                                                                             |
| `ceilingChance`     | 0.0 到 1.0                   | `1.0`                                                        | 頂部有多少會被覆蓋                                                                                                                                                                                                                                   |
| `coverReplace`      | 方塊清單                     | 遊戲的基礎石頭、礦石、鵝卵石、砂岩、陶土、終界石和黑曜石方塊 | 覆蓋層可以取代什麼。列出的方塊只匹配其自身：`minecraft:stone` 不會同時覆蓋安山岩、深板岩或凝灰岩，所以要把地面可能出現的每一種石頭都列出來                                                                                                           |
| `spawns`            | 清單                         | 無                                                           | 在區域內生成的生物，與生態域的 `spawns` 接受的項目相同：`entity`、`type`（monster、creature、ambient 或 water）、`weight`（`8`），以及表示群體規模的 `min`（`1`）和 `max`（`4`）。能看到天空的位置交給生態域處理，覆蓋層也是如此                     |
| `keepDefaultSpawns` | 布林值                       | `false`                                                      | `true`：在區域自己的清單之外，保留生態域原有的生成清單。`false`：區域的清單在區域內完全取代它                                                                                                                                                        |
| `structures`        | 清單                         | 無                                                           | 每個區域單元格放置一次的結構，位於單元格的中心，並貼合到洞穴地面，就像遊戲為洞穴生態域提供地標那樣。項目是 `namespace:name` 範本，或者用 `{ "structure": "...", "weight": 3 }` 在多個之間選擇                                                        |
| `structureChance`   | 0.0 到 1.0                   | `1.0`                                                        | 區域的每個單元格實際得到其結構的機率                                                                                                                                                                                                                 |
| `structureLoot`     | `namespace:path`             | 無                                                           | 已放置結構內的每個箱子首次被開啟時所用的戰利品表                                                                                                                                                                                                     |
| `respawn`           | 物件                         | 無                                                           | 玩家清空後，把已放置的結構恢復回來。[重生結構](07-generating-the-world.md#重生結構)                                                                                                                                                                  |
| `biome`             | 生態域名稱                   | 無                                                           | 區域在其體積內回報的生態域，以 3D 生態域的形式寫入。讓區域擁有自己的植被、草地和水的顏色、音樂與環境音，並讓原版的生成權重讀取它。上方的地表不受影響，因為只寫入區域所佔據的單元格。省略時，區域保留周圍原有的生態域，仍會鋪設它的覆蓋層、結構和生成 |
| `requires`          | 模組 id 或資源包命名空間清單 | 無                                                           | 除非全部存在，否則會略過該區域                                                                                                                                                                                                                       |
| `ambientSound`      | 音效名稱                     | 無                                                           | 不時向站在區域內的玩家播放的音效，就像遊戲的生態域加入自己的洞穴音效那樣。由伺服器僅傳送給該玩家                                                                                                                                                     |
| `soundChance`       | 0.0 到 1.0                   | `0.0111`                                                     | `ambientSound` 每刻播放的機率                                                                                                                                                                                                                        |
| `particle`          | 粒子名稱                     | 無                                                           | 在區域內玩家周圍顯示的粒子，是遊戲中自身不帶設定的粒子之一，例如 `minecraft:dripping_water`、`minecraft:happy_villager` 或 `minecraft:underwater`。`dripWater` 這樣的 1.12.2 名稱會隨其資源包一併轉換。只有區域內的空氣方塊才會顯示它                |
| `particleChance`    | 0.0 到 1.0                   | `0.00625`                                                    | 現代生態域的粒子密度：每刻約 667 個玩家 16 個方塊範圍內的位置，以每 10 刻一步計算，其中這一比例的位置會顯示粒子。數量上限為每 10 刻 200 個位置，所以高於約 0.03 的值沒有差別                                                                         |

### 儲存格

*洞穴區域*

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

| 設定                    | 類型           | 預設  | 作用                                                                                                                                |
| ----------------------- | -------------- | ----- | ----------------------------------------------------------------------------------------------------------------------------------- |
| `caveRegionCells`       | 整數，單位為格 | `128` | 區域儲存格的寬度                                                                                                                    |
| `caveRegionCellsY`      | 整數，單位為格 | `64`  | 區域儲存格的高度                                                                                                                    |
| `caveRegionPlainWeight` | 整數           | `4`   | 每個儲存格擲骰時，單純、無區域的地下所占的權重。越高，越多地下沒有任何區域：在只有一個權重為 1 的區域時，約五分之一的儲存格會得到它 |

地下有多少保持普通，由 `caveRegionPlainWeight` 這個 `terrain` 鍵決定，預設 `4`：只有一個權重為 1 的區域時，約五分之一的單元格會得到該區域。覆蓋層作用於頂蓋之下，所以延伸到地面之上的區域永遠不會在地表顯示。覆蓋層在每個洞穴中都有效，無論是哪種生成器挖出的。

### 區域內的地物

*洞穴區域*

地物透過一般[世界生成項目](07-generating-the-world.md#世界生成項目)上的兩個鍵與之連結。`caveRegions` 列出項目可以生成的區域，在放置的位置上檢查，所以蘑菇、水晶或其他任何東西只會出現在它們的區域內。`snap` 會先把每次嘗試垂直移到最近的洞穴表面：站立的東西用 `floor`，懸掛的東西用 `ceiling`。類似滴水石的區域不需要新的形狀：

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

`minecraft:air` 的 `replace` 很重要：已放置的形狀所覆寫的內容會對照 `replace` 檢查，其預設為石頭，所以任何建在開放洞穴空間中的東西都需要列出空氣。同一個項目搭配 `"snap": "floor"` 並且不設 `hanging`，即可長出對應的石筍。區域篩選適用於每一種已放置的形狀；`belt` 和 `field` 依自己的規則放置，會忽略它。

---

[目錄](../../HOWTO.md#繁體中文) · [← 上一頁](06-the-world-1.md) · [下一頁 →](07-generating-the-world.md)
