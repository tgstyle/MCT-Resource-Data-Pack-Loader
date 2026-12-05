[目錄](../../HOWTO.md#繁體中文) · [← 上一頁](06-the-world-2.md) · [下一頁 →](08-game-modes.md)

# 生成世界

## 世界生成項目

*生成世界*

`<namespace>/worldgen/*.json`

檔案路徑決定項目的名稱，而 `belt`、`field` 和 `vein` 形狀會以它為種子生成雜訊，所以重新命名檔案會改變它生成的內容。

描述會生成的東西。每個項目都是一個由**擴散**放置、並受允許位置篩選的**形狀**。

```json
{
  "block": "mypack:ruby_ore",
  "blocks": [
    { "block": "mypack:ruby_ore", "weight": 80 },
    { "block": "minecraft:magenta_wool", "weight": 20 }
  ],
  "size": 8,
  "attempts": 12,
  "replace": ["minecraft:stone"],
  "adjacent": ["minecraft:air"],
  "minHeight": 8,
  "maxHeight": 48,
  "dimensions": ["minecraft:overworld"],
  "dimensionsAreBlacklist": false,
  "biomes": ["minecraft:windswept_hills"],
  "biomeTypes": ["mountain"],
  "biomesAreBlacklist": false,
  "minTemperature": -100.0,
  "maxTemperature": 100.0,
  "minRainfall": -100.0,
  "maxRainfall": 100.0,
  "minDistanceFromSpawn": 0,
  "sparse": false,
  "retrogen": false,
  "retrogenKey": "ruby_v1",
  "caveRegions": ["dripstone"],
  "snap": "floor",
  "snapDepth": 0,
  "indicators": ["mypack:iron_rock=3", "minecraft:gravel=1", "empty=4"],
  "indicatorCount": { "min": 1, "max": 3 },
  "indicatorSpread": 2,
  "then": ["mypack:quartz_halo=2", "empty=1", { "name": "mypack:side_branch", "weight": 1, "spread": 4, "depth": 0 }],
  "thenCount": 1,
  "thenSpread": 6,
  "thenDepth": { "min": -8, "max": -2 },
  "prospectAs": "Ruby",
  "requires": ["quark"],
  "shape": { "type": "cluster" },
  "spread": { "type": "even" }
}
```

只有 `block` 是必填的；其餘都可以省略並採用預設值。一個方塊不夠時，`blocks` 會取代 `block`，下方有它自己的範例。

### 它放置什麼

*世界生成項目*

| 鍵         | 必填 | 值                   | 預設                    | 作用                                                                        |
| ---------- | ---- | -------------------- | ----------------------- | --------------------------------------------------------------------------- |
| `block`    | 是   | 方塊名稱             |                         | 放置的內容                                                                  |
| `blocks`   | 否   | 物件清單             | 無                      | 加權清單，代替單個方塊使用。見下文                                          |
| `size`     | 否   | 整數或範圍           | `8`                     | 一次嘗試放置多少個方塊，或帶半徑的形狀有多大                                |
| `attempts` | 否   | 整數或範圍           | `8`                     | 每個區塊嘗試多少次                                                          |
| `replace`  | 否   | 方塊名稱或物件的清單 | `["minecraft:stone"]`   | 它可以取代什麼。見下文                                                      |
| `adjacent` | 否   | 方塊名稱或物件的清單 | 無                      | 只有當這些之一位於緊鄰該位置的 26 個方塊之中時才放置。形式與 `replace` 相同 |
| `sparse`   | 否   | 布林值               | `false`                 | `true`：把方塊分散開，而不是緊密堆在一起。`false`：方塊緊密堆在一起         |
| `shape`    | 否   | 物件                 | `{ "type": "cluster" }` | 它呈現的形態。參見[形狀](#形狀)                                             |
| `spread`   | 否   | 物件                 | `{ "type": "even" }`    | 它被放在哪裡。參見[擴散](#擴散)                                             |

### 可生成的位置

*世界生成項目*

| 鍵                       | 必填 | 值                   | 預設       | 作用                                                                                                                                                                                                                   |
| ------------------------ | ---- | -------------------- | ---------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `minHeight`              | 否   | 整數                 | `0`        | 它會放置的最低 y 座標                                                                                                                                                                                                  |
| `maxHeight`              | 否   | 整數                 | `64`       | 它會放置的最高 y 座標                                                                                                                                                                                                  |
| `dimensions`             | 否   | 維度 id 清單         | 每個維度   | 它在哪些維度中運作                                                                                                                                                                                                     |
| `dimensionsAreBlacklist` | 否   | 布林值               | `false`    | `true`：把該清單變成需要避開的維度。`false`：該清單是允許的維度                                                                                                                                                        |
| `biomes`                 | 否   | 生態域名稱清單       | 每個生態域 | 它在哪些生態域中運作。不帶命名空間的名稱先依資源包自身的命名空間讀取，再依 `minecraft` 讀取                                                                                                                            |
| `biomeTypes`             | 否   | 生態域類型清單       | 無         | 依類型詞指定生態域，例如 `forest` 或 `nether`                                                                                                                                                                          |
| `biomesAreBlacklist`     | 否   | 布林值               | `false`    | `true`：把這些清單變成需要避開的生態域。`false`：這些清單是允許的生態域                                                                                                                                                |
| `minTemperature`         | 否   | 小數                 | `-100.0`   | 它會生成的最冷生態域                                                                                                                                                                                                   |
| `maxTemperature`         | 否   | 小數                 | `100.0`    | 它會生成的最熱生態域                                                                                                                                                                                                   |
| `minRainfall`            | 否   | 小數                 | `-100.0`   | 它會生成的最乾燥生態域                                                                                                                                                                                                 |
| `maxRainfall`            | 否   | 小數                 | `100.0`    | 它會生成的最潮濕生態域                                                                                                                                                                                                 |
| `minDistanceFromSpawn`   | 否   | 整數，單位為格       | `0`        | 距世界出生點多遠才開始生成                                                                                                                                                                                             |
| `caveRegions`            | 否   | 區域名稱清單         | 無         | 只在這些[洞穴區域](06-the-world-2.md#洞穴區域)內生成                                                                                                                                                                   |
| `snap`                   | 否   | `floor` 或 `ceiling` | 無         | 先把每次嘗試垂直移動到最近的洞穴地面或頂部                                                                                                                                                                             |
| `snapDepth`              | 否   | 整數                 | `0`        | `snap` 隨後越過表面多遠，從地面向下、從頂部向上。`0` 停留在緊貼表面的開闊空間中，`1` 是表面方塊本身，`2` 是它後面的那個。它可以覆寫什麼仍由 `replace` 決定，所以資源包可以藉此把一種方塊分層放在地面之下而不是地面之上 |

### 地表標誌與跟隨者

*世界生成項目*

| 鍵                | 必填 | 值                                | 預設       | 作用                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| ----------------- | ---- | --------------------------------- | ---------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `indicators`      | 否   | `block=weight` 清單               | 無         | 在已生成的礦脈上方的地表散落的方塊，讓玩家能知道地下有什麼；請依礦脈的內容挑選。`empty=weight` 會讓一個位置保持空白。沒有權重或權重小於 1 的項目會被記入日誌並略過，而且村莊或城市的街道與建築上不會留下任何指示方塊                                                                                                                                                                                                                                                                                                                                                                          |
| `indicatorCount`  | 否   | 整數或範圍                        | `1`        | 每條已生成的礦脈得到多少個地表位置                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `indicatorSpread` | 否   | 整數，單位為格                    | `0`        | 標誌可以落在超出礦脈範圍多遠的地方                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `then`            | 否   | 清單，內容為 `name=weight` 或物件 | 無         | 在這個項目生成之後立即從它長出、附屬於它的世界生成項目：跟隨者的原點設在這條礦脈邊緣的外側，方向由 `thenSpread` 和 `thenDepth` 決定，所以兩者相接。項目是 `name=weight`，或是帶有 `name`、`weight` 以及自己的 `spread` 和 `depth`（整數或範圍）的物件，這些會僅對該跟隨者覆寫礦脈的設定，所以一份清單可以讓鑽石尖端向下、分支向側面。單純的名稱以此資源包的命名空間讀取，`empty=weight` 不排入任何東西。跟隨者保有自己的形狀、方塊、大小和 `replace`，但略過它自己的嘗試次數、機率、高度帶和生態域篩選，而且它自己也可以帶有 `then`，要多深由資源包決定；已在同一條鏈中生成過的項目會使鏈停止 |
| `thenCount`       | 否   | 整數或範圍                        | `1`        | 每條已生成的礦脈從該清單中挑出多少個不同的跟隨者，每個項目最多一次，所以數量等於清單長度時，每一個都會長出來                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `thenSpread`      | 否   | 整數，單位為格                    | 形狀的半徑 | 跟隨者生長的方向可以向側面偏多遠，從負的這個值到正的這個值之間擲出                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `thenDepth`       | 否   | 整數或範圍                        | `0`        | 方向向下（負）或向上偏多遠。`0` 且沒有側向偏移時，跟隨者會筆直向下垂掛                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `prospectAs`      | 否   | 字串                              | 檔名       | 探勘物品在讀數中如何稱呼這個項目，例如 `Hematite`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |

### 回溯生成與需求

*世界生成項目*

| 鍵            | 必填 | 值                             | 預設       | 作用                                                          |
| ------------- | ---- | ------------------------------ | ---------- | ------------------------------------------------------------- |
| `retrogen`    | 否   | 布林值                         | `false`    | `true`：也在已存在的區塊中生成。`false`：已存在的區塊保持不變 |
| `retrogenKey` | 否   | 字串                           | 設定中的鍵 | 僅對此項目覆寫回溯生成鍵                                      |
| `requires`    | 否   | 模組 id 或資源包命名空間的清單 | 無         | 除非全部存在，否則略過該項目                                  |

### 加權方塊

*世界生成項目*

當一個項目不夠時，`blocks` 會取代 `block`。權重是相對的，所以 80 和 20 就是四比一。

```json
{
  "blocks": [
    { "block": "minecraft:magenta_wool", "weight": 80 },
    { "block": "minecraft:oak_log", "weight": 20, "properties": { "axis": "x" } }
  ]
}
```

| 鍵           | 必填 | 值               | 預設 | 作用                                                 |
| ------------ | ---- | ---------------- | ---- | ---------------------------------------------------- |
| `block`      | 是   | 方塊名稱         |      | 放置的內容                                           |
| `weight`     | 否   | 整數             | `1`  | 這一個相對於其他方塊被選中的頻率                     |
| `properties` | 否   | 屬性對應值的物件 | 無   | 依名稱指定的方塊狀態屬性，用於方塊預設狀態以外的狀態 |

即使使用了 `blocks`，檔案頂層仍然需要 `block`；把第一個項目放在那裡就很合適。

### 取代目標

*世界生成項目*

`replace` 是一個清單，每個項目採用兩種形式之一。

```json
{
  "replace": [
    "minecraft:stone",
    { "block": "minecraft:oak_log", "properties": { "axis": "y" } }
  ]
}
```

| 形式 | 範例                                                              | 匹配內容           |
| ---- | ----------------------------------------------------------------- | ------------------ |
| 名稱 | `"minecraft:stone"`                                               | 該方塊的每一種狀態 |
| 物件 | `{ "block": "minecraft:oak_log", "properties": { "axis": "y" } }` | 僅該狀態           |

末尾帶有中繼資料的 1.12.2 名稱 `minecraft:stone:3` 會匹配該方塊的每一種狀態，並在日誌中說明，因為帶中繼資料的那些方塊現在已是各自獨立的方塊：請寫 `minecraft:diorite`。使用 `"minecraft:air"` 可在開闊空間中生成。

### 相鄰方塊

*世界生成項目*

`adjacent` 接受與 `replace` 相同的形式，並在其基礎上增加第二個條件：只有當緊鄰該位置的 26 個方塊（面、稜和角）中至少有一個匹配該清單時，才會使用這個位置。省略時不做任何檢查。

```json
{
  "block": "mypack:sulfur_ore",
  "replace": ["minecraft:sandstone"],
  "adjacent": ["minecraft:air"]
}
```

這會讓硫磺只放置在砂岩已經對洞穴或地表開放的位置，並放過被埋住的砂岩。尚不存在的區塊中的鄰居會被視為不符合，而不會被讀取，所以這個檢查絕不會造成區塊生成。

每種形狀都遵守它，因為它是決定單一方塊能否被取用的一部分。`geode` 分別指定它的外殼和填充物，這兩者的放置不受此檢查影響。

只指定了未註冊方塊的項目會連同錯誤一併被略過，而不是到處生成。

### 跟隨者項目

*世界生成項目*

世界生成項目的 `then` 清單中的項目是帶權重的名稱，或是當該跟隨者需要自己的方向時使用的物件。

```json
{
  "then": [
    "mypack:quartz_halo=2",
    "empty=1",
    { "name": "mypack:side_branch", "weight": 1, "spread": 4, "depth": 0 }
  ]
}
```

| 鍵       | 必填 | 值             | 預設                  | 作用                                                             |
| -------- | ---- | -------------- | --------------------- | ---------------------------------------------------------------- |
| `name`   | 是   | 項目名稱       |                       | 從這個項目長出的世界生成項目。單純的名稱以此資源包的命名空間讀取 |
| `weight` | 否   | 整數           | `1`                   | 這個跟隨者相對於清單中其他項目的被挑中頻率                       |
| `spread` | 否   | 整數，單位為格 | 該項目的 `thenSpread` | 這個跟隨者的方向可以向側面偏多遠，僅適用於此項目                 |
| `depth`  | 否   | 整數或範圍     | 該項目的 `thenDepth`  | 這個跟隨者的方向向下（負）或向上偏多遠，僅適用於此項目           |

`name=weight` 是只含這兩項的物件的簡寫，而 `empty=weight` 不排入任何東西。由於 `spread` 和 `depth` 是逐項設定，一份清單可以讓同一條礦脈的鑽石尖端筆直向下、分支向側面。

## 形狀

*生成世界*

帶有 `type` 的 `shape` 區塊。某個類型未列出的鍵會被它忽略。

所有的鍵一次全部列出。實際的檔案只需寫出需要的那些。標示為適用於某一類型的鍵，只有該類型才會讀取。

```json
{
  "shape": {
    "type": "geode",
    "radius": 6,
    "height": 8,
    "width": 12,
    "plane": "circle",
    "slim": false,
    "hanging": false,
    "taper": "needle",
    "outline": "minecraft:obsidian",
    "fill": "minecraft:glowstone",
    "middle": "minecraft:calcite",
    "budding": "minecraft:budding_amethyst",
    "buddingChance": 0.083,
    "crystal": "minecraft:amethyst_cluster",
    "crystalChance": 0.35,
    "crack": 0.2,
    "surface": ["minecraft:grass_block"],
    "seeSky": true,
    "checkStay": true,
    "stackHeight": 1,
    "scatterX": 8,
    "scatterY": 4,
    "scatterZ": 8,
    "log": "mypack:ruby_log",
    "leaves": "mypack:ruby_leaves",
    "vines": false,
    "structure": "mypack:crypt",
    "structures": [
      { "structure": "mypack:crypt", "weight": 3 },
      "mypack:shrine"
    ],
    "integrity": 100,
    "lootTable": "minecraft:chests/simple_dungeon",
    "turns": ["none", { "turn": "half", "weight": 2 }],
    "mirrors": ["none", { "mirror": "leftright", "weight": 2 }],
    "at": [1000, -500],
    "locateAs": "Crypt",
    "field": { "type": "speckle", "spread": 0.15 },
    "threshold": 0.5,
    "fade": 0,
    "pattern": "banded",
    "density": 0.8,
    "rich": "mypack:rich_ruby_ore",
    "poor": "mypack:poor_ruby_ore",
    "richAt": 0.88,
    "poorAt": 0.4,
    "rarity": 400,
    "rarityIsPerChunk": false
  }
}
```

```json
{
  "shape": { "type": "tree", "log": "mypack:ruby_log", "leaves": "mypack:ruby_leaves", "height": { "min": 4, "max": 7 }, "surface": ["minecraft:grass_block"] }
}
```

| 類型         | 它造出什麼                                                                                                                                                                                                                                                            |
| ------------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `cluster`    | 預設的團塊，即礦脈。使用 `size`                                                                                                                                                                                                                                       |
| `largevein`  | 帶有分支、蜿蜒的長礦脈。使用 `size`                                                                                                                                                                                                                                   |
| `plate`      | 平坦的圓盤                                                                                                                                                                                                                                                            |
| `geode`      | 帶有外殼的中空空腔                                                                                                                                                                                                                                                    |
| `decoration` | 地表散布，例如花或蘑菇。使用 `size`                                                                                                                                                                                                                                   |
| `tree`       | 一整棵樹                                                                                                                                                                                                                                                              |
| `vines`      | 附著在既有事物上的藤蔓。使用 `size`                                                                                                                                                                                                                                   |
| `basin`      | 向中間加深的碗狀                                                                                                                                                                                                                                                      |
| `spire`      | 逐漸變細的柱子                                                                                                                                                                                                                                                        |
| `nodule`     | 粗糙的球                                                                                                                                                                                                                                                              |
| `vent`       | 碰到東西就停止的窄柱                                                                                                                                                                                                                                                  |
| `imprint`    | 你的 `.nbt` 範本之一。能放進一個區塊內的範本會被微調位置，使它完整落在正在建造的區塊內，而不是伸進尚未建好的鄰近區塊，不論它朝向哪個方向；比區塊更大的範本只會放在周圍地面已經存在的地方                                                                              |
| `belt`       | 橫跨數個區塊的團塊，用於石頭區域                                                                                                                                                                                                                                      |
| `field`      | 同時對每個方塊算出的礦脈，與硬度組共用它們的形狀                                                                                                                                                                                                                      |
| `vein`       | 以種子雜訊場圍繞原點算出的礦床，做法與 Immersive Geology 相同：每個區塊寫入其 24 格範圍內觸及它的每條礦脈的自己那一片，所以不會連鎖生成，而且 `/rdplserver vein` 能在陸地生成之前就告訴你礦脈會在哪裡。使用 `size`、`attempts`、`rarity` 和高度帶；`pattern` 決定外觀 |
| `spring`     | 從洞穴牆壁滲出的流體：放在上方、下方和三側都是岩石、有一側開放的位置，並設為流動                                                                                                                                                                                      |

### 大小與形態

*形狀*

| 鍵              | 適用於                                         | 值                           | 預設                           | 作用                                                                                                                             |
| --------------- | ---------------------------------------------- | ---------------------------- | ------------------------------ | -------------------------------------------------------------------------------------------------------------------------------- |
| `type`          | 全部                                           | 上述形狀之一                 | `cluster`                      | 哪種形狀                                                                                                                         |
| `radius`        | plate, geode, basin, spire, nodule, vent, belt | 整數或範圍                   | `6`，belt 為 `32`              | 它有多寬                                                                                                                         |
| `height`        | plate, geode, basin, spire, vent, tree         | 整數或範圍                   | `1`，geode 為 `8`，tree 為 `5` | 它有多高或多厚                                                                                                                   |
| `width`         | geode                                          | 整數或範圍                   | `12`                           | 腔體的整體跨度                                                                                                                   |
| `plane`         | plate, basin, spire, vent                      | `circle`, `square`           | `circle`                       | 它的佔地形狀                                                                                                                     |
| `slim`          | plate, largevein, nodule                       | 布林值                       | `false`                        | `true`：plate：薄一層。largevein：單方塊分支。nodule：空心外殼。`false`：plate 為完整厚度，largevein 保留一般分支，nodule 為實心 |
| `hanging`       | spire, vent                                    | 布林值                       | `false`                        | `true`：從頂部向下生長，而不是從地面向上生長。`false`：從地面向上生長                                                            |
| `taper`         | spire                                          | `straight`, `bell`, `needle` | `straight`                     | 寬度朝尖端如何收窄。`straight` 均勻收窄，`bell` 下方保持寬度然後驟降，`needle` 立刻變細成一根長長的尖端                          |
| `outline`       | geode                                          | 方塊名稱                     | 無                             | 外殼方塊                                                                                                                         |
| `fill`          | geode                                          | 方塊名稱                     | 無                             | 中間填充什麼。省略時，中間是空心的                                                                                               |
| `middle`        | geode                                          | 方塊名稱                     | 無                             | 位於主體與 `outline` 之間的一層殼，相當於遊戲紫水晶晶洞的方解石                                                                  |
| `budding`       | geode                                          | 方塊名稱                     | 無                             | 替換面向中空部分的主體方塊，就像紫水晶母岩那樣。需要 `fill`                                                                      |
| `buddingChance` | geode                                          | 0.0 到 1.0                   | `0.083`                        | 這些主體方塊中有多少會變成母岩                                                                                                   |
| `crystal`       | geode                                          | 方塊名稱                     | 無                             | 長在 `budding` 方塊旁邊的空腔中，就像紫水晶簇那樣                                                                                |
| `crystalChance` | geode                                          | 0.0 到 1.0                   | `0.35`                         | 這些位置中有多少會長出晶體                                                                                                       |
| `crack`         | geode                                          | 0.0 到 1.0                   | `0`                            | 晶洞被裂開的機率：從中間向外穿過每一層、位於一側的一條管道，以 `fill` 填充。遊戲的紫水晶晶洞使用 `0.95`                          |

### 放置

*形狀*

| 鍵                 | 適用於                  | 值           | 預設                | 作用                                                                                                                                                                      |
| ------------------ | ----------------------- | ------------ | ------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `surface`          | decoration、tree、spire | 方塊名稱清單 | 無                  | 它會放在什麼上面。spire：底部必須立於其上的方塊；`hanging` 為 `true` 時為底部懸掛其下的方塊                                                                               |
| `whole`            | spire、vent             | 布林值       | `false`             | `true`：僅在所有方塊都放得下的位置放置。`false`：放置放得下的方塊，跳過其餘方塊                                                                                           |
| `seeSky`           | decoration              | 布林值       | `true`              | `true`：只放置在看得見天空的位置。`false`：有無天空都可放置                                                                                                               |
| `checkStay`        | decoration              | 布林值       | `true`              | `true`：只放置在方塊能存活的位置。`false`：不做該檢查，直接放置                                                                                                           |
| `stackHeight`      | decoration              | 整數或範圍   | `1`                 | 疊放多少個                                                                                                                                                                |
| `scatterX`         | decoration、tree        | 整數         | `8`                 | 它向側面游移多遠                                                                                                                                                          |
| `scatterY`         | decoration、tree        | 整數         | `4`                 | 它在垂直方向游移多遠                                                                                                                                                      |
| `scatterZ`         | decoration、tree        | 整數         | `8`                 | 它向側面游移多遠                                                                                                                                                          |
| `rarity`           | 任何                    | 整數         | 無（belt 為 `400`） | 每隔這麼多個區塊放置一次。對 belt 而言，這會拉開各個 belt 的間距；對任何其他形狀而言，它會管控整個項目，所以每這麼多個區塊中只有一個會擲出它的 `attempts`。`field` 忽略它 |
| `rarityIsPerChunk` | 任何                    | 布林值       | `false`             | `true`：將 `rarity` 改為每個區塊得到多少次放置。`false`：`rarity` 保持原本的機率                                                                                          |

### 樹木

*形狀*

| 鍵       | 適用於 | 值       | 預設    | 作用                                        |
| -------- | ------ | -------- | ------- | ------------------------------------------- |
| `log`    | tree   | 方塊名稱 | 無      | 樹幹方塊                                    |
| `leaves` | tree   | 方塊名稱 | 無      | 樹葉方塊                                    |
| `vines`  | tree   | 布林值   | `false` | `true`：從樹葉垂掛藤蔓。`false`：不垂掛藤蔓 |

沒有 `log` 或 `leaves` 的 `tree` 什麼也不會生成，並在日誌中說明。指定 `structure`，或在 `structures` 下指定數個，會在每個位置種下該範本，而不是長出一棵樹，此時就不需要 `log` 或 `leaves`；使用範本的樹所讀取的 `turns`、`mirrors`、`integrity`、`lootTable` 和 `locateAs` 與 `imprint` 完全相同。

### 放置範本

*形狀*

| 鍵                 | 適用於        | 值                                        | 預設  | 作用                                                                                                                                                                                        |
| ------------------ | ------------- | ----------------------------------------- | ----- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `structure`        | imprint、tree | `namespace:name`                          | 無    | 要放置的範本                                                                                                                                                                                |
| `integrity`        | imprint、tree | 1 到 100                                  | `100` | 範本的方塊實際出現的百分比                                                                                                                                                                  |
| `lootTable`        | imprint、tree | `namespace:path`                          | 無    | 已放置範本內每個箱子第一次被開啟時所填入戰利品的戰利品表，其他任何接受戰利品表的容器也一樣，包括界伏盒或模組的板條箱。涵蓋 `structure` 和 `structures` 的每個項目；每個箱子擲出自己的種子碼 |
| `respawn`          | imprint       | 物件                                      | 無    | 玩家清空後，把已放置的範本恢復回來。[重生結構](#重生結構)                                                                                                                                   |
| `structures`       | imprint、tree | 清單                                      | 無    | 可在其中選擇的數個範本，每次放置一個。每個項目是 `{ "structure": "namespace:name", "weight": 3 }`，或是機率均等的單純名稱。會覆寫 `structure`                                               |
| `turns`            | imprint、tree | 清單                                      | 任意  | 它可以以哪個方向放置：`none`、`quarter`、`half`、`threequarter`。項目可以帶有 `weight`。省略時，四種的機率相等                                                                              |
| `turns[].turn`     | imprint, tree | `none`, `quarter`, `half`, `threequarter` | 無    | `turns` 的物件項目所指定的旋轉，如 `{ "turn": "half", "weight": 2 }`                                                                                                                        |
| `mirrors[].mirror` | imprint, tree | `none`, `leftright`, `frontback`          | 無    | `mirrors` 的物件項目所指定的翻轉，如 `{ "mirror": "leftright", "weight": 2 }`                                                                                                               |
| `mirrors`          | imprint, tree | 清單                                      | 無    | 同時翻轉：`none`、`leftright`、`frontback`，可帶 `weight`。要為項目指定自己的權重，寫作 `{ "mirror": "leftright", "weight": 2 }`，`turns` 的項目同理，只是改用 `turn`                       |
| `at`               | imprint       | 兩個整數，x 和 z                          | 無    | 在該區塊生成時，在地表的這些方塊座標上剛好放置一次，而不是依機率。見[位於精確位置的結構](#位於精確位置的結構)                                                                               |
| `locateAs`         | imprint, tree | 字串                                      | 無    | 把此項目放置的每個結構以該名稱註冊，讓 `/rdplserver locate <name>` 能找到最近的一個。參見[尋找已放置的結構](#尋找已放置的結構)                                                              |

對於沒有內建類型涵蓋的形狀，`imprint` 就是辦法：把它建成 `.nbt` 範本再放置，用 `structures` 加以變化，用 `turns` 和 `mirrors` 加以轉向，並用 `integrity` 把它溶解成比你畫的檔案更粗糙的東西。

### 位於精確位置的結構

*形狀*

原版結構透過 `terrain` 設定中的 `structureAt` 固定到精確位置，寫成 `structure=x,z` 項目，每行一個：`"structureAt": ["villages=1000,-500"]`。**其中的 x 和 z 是方塊座標，不是區塊座標**，結構會在包含該方塊的區塊中生成。在 `terrainAdaptation` 把村莊鋪成城市街道的情況下，被固定的村莊的水井就位於該方塊本身；當該方塊離街區邊緣只有幾個方塊遠時，則位於街區允許的最近處；其他結構，以及沒有啟用它而鋪設的村莊，則從遊戲在該區塊中本會讓它們開始的地方開始。每個想要的實例寫一個項目。它的間距、間隔、最小生成距離和平地檢查全部不再起作用，所以位置由資源包自己負責，兩個相距不到一個區塊的固定位置會在同一個區塊中放入兩個結構。結構一旦建立，就依一般規則貼合其區塊處的地面。

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "structureAt": ["villages=1000,-500"]
  }
}
```

| 設定          | 類型                         | 預設 | 作用                                                                                                                                                        |
| ------------- | ---------------------------- | ---- | ----------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `structureAt` | 清單，內容為 `structure=x,z` | 無   | 將原版結構固定在精確的位置，每個想要的實例一個項目。x 和 z 是方塊座標，結構會在包含該方塊的區塊中生成；它的間距、分隔、最小出生點距離和平地檢查全都不再適用 |

`imprint` 項目以同樣的方式固定，在其形狀中寫 `"at": [x, z]`，在該區塊生成時於地表這些座標處精確放置一次，而不是依機率放置。它可以與 `locateAs` 組合，所以被固定的結構也能被找到。

### 尋找已放置的結構

*形狀*

帶有 `"locateAs": "Crypt"` 的 `imprint` 項目會把它放置的每個結構以該名稱註冊，之後 `/rdplserver locate Crypt` 會指向最近的一個，而且該名稱會出現在 Tab 補全中；`/rdplserver goto Crypt` 會把你帶到那裡。只有已經生成的結構才能被找到，因為資源包結構是在區塊生成時依機率放置的，而不是依遊戲可以預測的網格。這些名稱保存在世界存檔中，所以重新啟動後仍然有效，在伺服器上也能用。以這種方式註冊的名稱還可以用 `gotoPlaceLevels` 賦予它自己的權限，所以資源包可以把誰能被傳送到它自己的結構，與原版結構分開決定。

### 礦場與礦脈的鍵

*形狀*

| 鍵          | 適用於      | 值                            | 預設                    | 作用                                                                                                                                                                                        |
| ----------- | ----------- | ----------------------------- | ----------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `field`     | field       | 物件                          | `{ "type": "speckle" }` | 場如何計算。與硬度組的 `field` 鍵相同，詳見[分佈場](03-blocks-and-items-2.md#分佈場)：`speckle` 搭配 `chances` 和 `spread`，或 `seeded` 搭配 `cell`、`seeds`、`reach`、`arms` 和 `armReach` |
| `threshold` | field、vein | 0.0 到 1.0                    | `0.5`（vein 為 `0.4`）  | 場在一個方塊上必須多強才會放置。越低，填得越多                                                                                                                                              |
| `fade`      | field       | 整數                          | `0`                     | 讓高度帶的頂部逐漸稀疏，而不是平整地結束：在高度範圍頂部的這麼多格內，每個方塊被放置的機率逐步變小，與引擎在 `deepStone` 與上方世界相接處所呈現的外觀相同                                   |
| `pattern`   | vein        | `default`、`banded` 或 `tube` | `default`               | 礦床的外觀：扭曲的團塊、每隔幾格堆疊的層，或在岩石中蜿蜒的中空管道                                                                                                                          |
| `density`   | vein        | 0.0 到 1.0                    | `1.0`                   | 符合條件的方塊中實際被放置的比例，逐方塊擲硬幣                                                                                                                                              |
| `rich`      | vein        | 方塊名稱                      | 無                      | 從 `richAt` 起，在場強高於 `threshold` 的範圍內放置，即礦床的核心，取代項目的方塊                                                                                                           |
| `poor`      | vein        | 方塊名稱                      | 無                      | 放置在該範圍的最低五分之二，也就是外圍，取代項目的方塊；中間是項目自己的方塊。省略任一層，就在那裡放置項目的方塊                                                                            |
| `richAt`    | vein        | 0.0 到 1.0                    | `0.88`                  | 富礦層在該範圍中的起點：`0.88` 讓富礦方塊只限於礦床最強的八分之一，數字越低，富礦核心越肥厚，`1.0` 則完全沒有富礦方塊                                                                       |
| `poorAt`    | vein        | 0.0 到 1.0                    | `0.4`                   | 項目自己的方塊開始的位置：低於此值就放置 `poor` 方塊，所以 `0.4` 給出最低五分之二的外圍，`0.0` 則沒有貧礦外圍。會限制在 `richAt` 以內                                                       |

`field` 礦脈是唯一一種由你描述而不是挑選的形狀。它執行與硬度組相同的格點，所以帶有幾條分支的 `seeded` 會給出朝鄰居伸出捲鬚的結，那是礦脈而不是團塊，而 `threshold` 決定其中多少夠堅實而可以放置：

```json
{
  "shape": {
    "type": "field",
    "threshold": 0.4,
    "field": { "type": "seeded", "cell": 10, "reach": 6.0, "arms": 3, "armReach": 5.0 }
  }
}
```

這些鍵放在它們自己的 `field` 物件中，而不是與 `type` 並列，因為形狀上的 `type` 已經寫明是 `field`。

### 帶狀區域

*形狀*

`belt` 是一個比單一區塊大得多的球體，用於石頭區域而不是礦脈。它的 `radius` 是球體的大小（預設 32），每個區塊都根據世界種子碼和項目自己的名稱，各自算出附近的球體從哪裡開始，所以無論區塊以何種方式生成，帶狀區域都會完整出現，而且絕不會向相鄰區塊寫入任何內容。

```json
{
  "shape": { "type": "belt", "radius": 32, "rarity": 400 }
}
```

belt 會忽略 `attempts` 和 `spread`，因為它是逐區塊放置而不是逐次嘗試。`minHeight` 和 `maxHeight` 是中心所在的高度帶，球體會延伸到超出該高度帶 `radius` 的地方。`replace` 決定它吃掉什麼，`biomes` 以及溫度和降雨限制是在中心檢查的，所以 belt 要嘛完整出現，要嘛完全不出現，不會在生態域邊緣被切斷。

成本隨 `radius` 的立方成長，而低 `rarity` 會使之倍增，所以請從預設值開始，緩慢提高半徑。

### 礦場

*形狀*

`field` 不在某一點放置任何東西，而是一次放置所有東西。它不是挑選一個位置再圍繞它建造形狀，而是對區塊內、在 `minHeight` 和 `maxHeight` 之間的每個方塊提出一個問題，並在答案至少達到 `threshold` 的地方放置。這個問題與硬度組所問的相同，所以兩者描述的是同樣的礦脈，資源包可以做出彼此一致的組與項目。

```json
{
  "block": "mypack:sulfur_ore",
  "replace": ["minecraft:stone"],
  "minHeight": 8,
  "maxHeight": 48,
  "shape": {
    "type": "field",
    "threshold": 0.6,
    "field": { "type": "speckle", "spread": 0.15 }
  }
}
```

| 鍵          | 必填 | 值         | 預設  | 作用                                                          |
| ----------- | ---- | ---------- | ----- | ------------------------------------------------------------- |
| `threshold` | 否   | 0.0 到 1.0 | `0.5` | 場必須多強才會放置方塊                                        |
| `field`     | 是   | 物件       | 無    | 硬度組接受的同一個物件，具有相同的 `speckle` 和 `seeded` 類型 |

低 `threshold` 會取走大部分的場並給出寬闊的礦層，高的則只取每一團的中央，給出小而分散的礦囊。使用 `speckle` 會得到許多細小的斑點，使用 `seeded` 會得到較圓的斑塊，一旦有了分支，則是之間伸出捲鬚的結。

與 belt 一樣，field 會忽略 `attempts` 和 `spread`，因為它是逐區塊詢問而不是逐次嘗試，而且絕不會寫進相鄰的區塊。它由世界種子碼和項目自己的名稱算出，所以相同的種子碼永遠給出相同的礦脈，名稱不同的兩個項目也絕不會對齊。`replace`、`adjacent`、`biomes` 和氣候限制都照常適用。

## 擴散

*生成世界*

帶有 `type` 的 `spread` 區塊。

所有的鍵一次全部列出。實際的檔案只需寫出需要的那些。標示為適用於某一類型的鍵，只有該類型才會讀取。

```json
{
  "spread": {
    "type": "centered",
    "center": 32,
    "range": 12,
    "smoothness": 3,
    "veinHeight": 24,
    "veinDiameter": 12,
    "verticalDensity": 16,
    "horizontalDensity": 32,
    "offsetMin": 0,
    "offsetMax": 2,
    "ceiling": false
  }
}
```

| 類型        | 它把東西放在哪裡                     |
| ----------- | ------------------------------------ |
| `even`      | 高度之間的任何地方，均勻分布。預設值 |
| `centered`  | 偏向某一個高度，離得越遠越稀疏       |
| `sprawl`    | 橫跨一段高度範圍的碎形礦脈           |
| `terrain`   | 跟隨地表                             |
| `cavern`    | 在洞穴地面或頂部                     |
| `submerged` | 在水或其他流體之下                   |

| 鍵                  | 適用於   | 值           | 預設           | 作用                                                                                                                                                                                    |
| ------------------- | -------- | ------------ | -------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `type`              | 全部     | 上述擴散之一 | `even`         | 哪一種擴散                                                                                                                                                                              |
| `center`            | centered | 整數         | 高度範圍的中點 | 它聚集在哪個高度周圍                                                                                                                                                                    |
| `range`             | centered | 整數         | 高度範圍的一半 | 它離該高度多遠                                                                                                                                                                          |
| `smoothness`        | centered | 1 到 8       | `2`            | 把 `range` 的多少次擲骰相加。分布帶從 `center` 向外延伸約 `range` 乘以此數的一半，所以每多一次擲骰它就更寬，其中更多礦脈聚集在 `center` 附近。預設值 `2` 時，分布帶向兩側各延伸 `range` |
| `veinHeight`        | sprawl   | 整數         | 高度範圍       | 一條礦脈有多高                                                                                                                                                                          |
| `veinDiameter`      | sprawl   | 整數         | `12`           | 一條礦脈有多寬                                                                                                                                                                          |
| `verticalDensity`   | sprawl   | 1 到 100     | `16`           | 垂直方向有多實心                                                                                                                                                                        |
| `horizontalDensity` | sprawl   | 1 到 100     | `32`           | 水平方向有多實心                                                                                                                                                                        |
| `offsetMin`         | terrain  | 整數         | `0`            | 距離地表的最低偏移                                                                                                                                                                      |
| `offsetMax`         | terrain  | 整數         | `offsetMin`    | 距離地表的最高偏移                                                                                                                                                                      |
| `ceiling`           | cavern   | 布林值       | `false`        | `true`：附著在洞穴頂部，而不是地面。`false`：附著在洞穴地面                                                                                                                             |

## 結構地圖

*生成世界*

結構地圖把多個範本在網格上組合成一座有名稱的完整建築，遠遠超出單一 `.nbt` 檔案 48 格方塊的上限。每一層都以若干行單一字元繪製，一個字元對應一個儲存格，而且每一層疊放在前一層之上，高度為一個儲存格。最多 8 層，每層 8 乘 8 個儲存格；在預設儲存格大小 32 下，每邊為 256 格方塊。

`<namespace>/structuremaps/*.json`

```json
{
  "cell": 32,
  "ground": 0,
  "spacing": 64,
  "chance": 25,
  "dimensions": ["minecraft:overworld"],
  "layers": [
    {
      "palette": { "a": "mypack:keep_base", "b": ["mypack:wall=3", "mypack:wall_broken=1"] },
      "map": ["aba",
              "b.b",
              "aba"]
    },
    {
      "palette": { "a": "mypack:keep_top" },
      "map": [".a.",
              "...",
              ".a."]
    }
  ]
}
```

```json
{
  "cell": 32,
  "at": [1000, -500],
  "layers": [
    { "palette": { "a": "mypack:keep_base" }, "map": ["a"] }
  ]
}
```

地圖還可以沉入地下，並填充其範本中的生成器和箱子：

```json
{
  "cell": 24,
  "depth": [8, 20],
  "spacing": 48,
  "chance": 30,
  "spawners": ["minecraft:zombie=3", "minecraft:skeleton=2", "mypack:angry_cow"],
  "loot": "minecraft:chests/simple_dungeon",
  "layers": [
    {
      "palette": { "a": "mypack:dungeon_rooms" },
      "map": ["aa",
              "aa"]
    }
  ]
}
```

| 設定         | 類型             | 預設  | 作用                                                                                                                                                                                                                                  |
| ------------ | ---------------- | ----- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `cell`       | 數字             | `32`  | 網格間距，以方塊計，最大 48。小於儲存格的範本放在儲存格的角落，因此滿尺寸的構件可以無縫拼接                                                                                                                                           |
| `ground`     | 數字             | `0`   | 哪一層以地表為底。位於其前的層向下挖掘，建築的地下室就是這樣來的                                                                                                                                                                      |
| `at`         | 兩個數字         | 無    | 將一份副本固定在精確的方塊座標上，方式與 `structureAt` 固定村莊相同                                                                                                                                                                   |
| `spacing`    | 數字             | `0`   | 在相隔這麼多區塊的網格上散佈副本，並依據世界種子碼加以抖動。`0` 表示不散佈，因此只有 `at` 的地圖恰好只會建造一次                                                                                                                      |
| `chance`     | 數字             | `100` | 網格點中會建造副本的百分比                                                                                                                                                                                                            |
| `depth`      | 數字，或兩個數字 | 無    | 讓建築沉入地形之下：`ground` 層的地板位於取樣地表以下這麼多格，而不是與地表齊平。兩個數字分別是最小值和最大值，每個副本依世界種子各自抽取。適用於地圖散布或以 `at` 固定的副本；由村莊或城市放置的地圖仍把其 `ground` 層的地板放在地表 |
| `spawners`   | 實體 id 清單     | 無    | 地圖範本中每個儲存時沒有生物、或只有豬的生成器所生成的生物。項目可以帶權重，如 `id=2`；儲存了豬以外其他生物的生成器會保留它。沒有任何內容註冊的 id（`vanillaClients` 為 `true` 時資源包的實體變體）不參與抽取                         |
| `loot`       | 戰利品表 id      | 無    | 地圖範本中每個儲存時既沒有戰利品表也沒有物品的箱子和陷阱箱所使用的戰利品表；儲存時帶有其中任一項的箱子維持不變                                                                                                                        |
| `respawn`    | 物件             | 無    | 玩家清空後，把建築恢復回來。[重生結構](#重生結構)                                                                                                                                                                                     |
| `dimensions` | 維度 id 清單     | 全部  | 地圖可在哪些維度建造，包括資源包自己的維度                                                                                                                                                                                            |
| `layers`     | 清單             | 無    | 各層，由下而上，每層由一個 `palette` 和一個 `map` 組成                                                                                                                                                                                |

調色盤以資源包 `<namespace>/structures/` 中的註冊鍵來指名範本。

| 值                                          | 作用                                                                                                                    |
| ------------------------------------------- | ----------------------------------------------------------------------------------------------------------------------- |
| `"a": "mypack:keep"`                        | 該層的每個 `a` 儲存格都放置這個範本                                                                                     |
| `"a": ["mypack:wall=3", "mypack:broken=1"]` | 每個 `a` 儲存格依權重從清單中擲出，根據世界種子碼和儲存格的位置，所以建築的兩份複本會不同，但同一個世界永遠建造出同一座 |
| `.`                                         | 空的儲存格，不放置任何東西                                                                                              |

每份副本會依據世界種子碼從四個朝向中抽取一個，整座建築連同其中的範本一起轉動，因此跨儲存格相接的牆體依然相接；地圖只會旋轉，絕不會鏡像。地面層以建築中央下方取樣到的地表為底，整張地圖共用這一個高度。對遊戲而言，散佈的地圖本身就是一個結構，透過為你寫好的結構集放置，因此每個區塊只建造自己所佔的那一片網格，跨越許多區塊的建築無需連鎖生成即可出現，與區塊的載入順序無關。類型為 `template` 的[村莊地塊](#村莊地塊)也可以把地圖指定為它的 `structure`，這樣複合結構就成為一座城市建築。

地圖會切入地形：範本包含的每個方塊（包括空氣）都會取代原位置上的方塊，而空的儲存格或較小範本周圍的空間則維持實心，因此要把每個房間的空氣寫進範本，並讓豎井的儲存格一直延伸到地表。

## 重生結構

*生成世界*

玩家清空之後，結構可以重新出現：箱子會重新裝滿，刷怪籠會重置，生物會回來，被破壞的牆也能重建。在結構地圖、洞穴區域、村莊地塊，或 `imprint` 世界生成條目的 `shape` 中加入一個 `respawn` 物件即可。

```json
{
  "cell": 24,
  "at": [128, -64],
  "loot": "minecraft:chests/simple_dungeon",
  "respawn": { "after": 1200, "playerDistance": 48, "loot": "emptied", "rebuild": "broken" },
  "layers": [
    {
      "palette": { "a": "mypack:crypt" },
      "map": ["a"]
    }
  ]
}
```

| 設定             | 類型       | 預設      | 作用                                                                                                                                 |
| ---------------- | ---------- | --------- | ------------------------------------------------------------------------------------------------------------------------------------ |
| `after`          | 數字       | 無        | 從一次重置到下一次的秒數，從結構建成時開始計算。至少 `10`；`0` 會關閉重生。必填                                                      |
| `playerDistance` | 數字       | `64`      | 只要有玩家在結構這麼多方塊之內，就不會重置；最多 `256`，15 秒後再試                                                                  |
| `loot`           | 文字       | `emptied` | 哪些箱子用建成時的戰利品表重新裝滿，見下文                                                                                           |
| `spawners`       | 布林值     | `true`    | `true`：把每個刷怪籠恢復為建成時的樣子，包括生物與計時。`false`：刷怪籠不予恢復                                                      |
| `mobs`           | 布林值     | `true`    | `true`：放回範本中的生物。只適用於 imprint 與洞穴區域。`false`：不放回任何生物                                                       |
| `mobCap`         | 數字       | `0`       | 重置後結構中同時存在的範本生物種類數上限，最多 `64`。`0` 表示與範本中的種類數相同                                                    |
| `rebuild`        | 文字       | `none`    | 哪些方塊會被放回，見下文                                                                                                             |
| `keepPortals`    | true/false | `false`   | `true`：重建時，結構中的傳送門方塊與傳送通道方塊都保持原樣，因此放在其中的閘門得以保留。適用於結構地圖、村莊、印記、洞穴區域與地城。 |
| `skipClaimed`    | true/false | `false`   | `true`：只要結構所覆蓋的任一區塊被玩家或隊伍認領，就不進行重置；15 秒後會再試。                                                      |

| 值                  | 作用                                                                   |
| ------------------- | ---------------------------------------------------------------------- |
| `loot: "none"`      | 箱子保持原樣                                                           |
| `loot: "emptied"`   | 只有空箱子會重新裝滿；仍有物品的箱子保留原樣                           |
| `loot: "all"`       | 每個箱子都會被清空並重新裝滿                                           |
| `rebuild: "none"`   | 不放回任何方塊                                                         |
| `rebuild: "broken"` | 只有範本方塊的位置現在是空氣或可替換的方塊時才放回，玩家的建築得以保留 |
| `rebuild: "full"`   | 每個範本方塊都會重新放置，覆蓋那裡原有的任何東西                       |

只有建成時帶有戰利品表的箱子才會重新裝滿。重置會等到結構覆蓋的每個區塊都已載入，且絕不會載入或生成區塊；位於未載入區域的結構，會在下一次有玩家走進它的範圍時重置。資源包加入 `respawn` 之前建成的結構不會被追蹤。一切都在伺服器上執行，玩家無需安裝任何東西。

## 程序化地城

*生成世界*

地城是埋在地下、有多層房間、走廊與豎井的建築。模組依世界種子規劃它，而不是從範本複製貼上，所以同一個種子會得到同一座地城。每個區塊只寫入地城屬於它的那一部分，區塊也絕不會為了完成自己的部分而載入或生成鄰近的區塊。RDPL 不附帶任何地城主題，所以資源包至少要提供一個，否則地城什麼都不會放置。地城的外觀、生物與戰利品都來自它的主題。

`<namespace>/dungeons/*.json` 為地城，`<namespace>/dungeonthemes/*.json` 為主題

### 地城檔案

```json
{
  "name": "Old Crypt",
  "themes": ["mypack:stone_crypt=3", "mypack:mossy_crypt=2", "mypack:sand_tomb"],
  "dimensions": ["minecraft:overworld"],
  "chance": 75,
  "minDistance": 600,
  "minDistanceFromSpawn": 200,
  "noOceans": true,
  "biomeTypes": ["ocean", "river"],
  "biomesAreBlacklist": true,
  "locateAs": "Crypt",
  "sizes": [
    { "name": "small", "weight": 30, "footprint": 80, "levels": [2, 5], "rooms": [10, 20] },
    { "name": "large", "weight": 25, "footprint": 144, "levels": [6, 9], "rooms": [20, 40] }
  ],
  "surfaceBuffer": 7,
  "levelHeight": [5, 8],
  "roomSize": [5, 15],
  "corridor": { "width": 3, "height": 3 },
  "loops": 25,
  "rolls": { "pillars": "some", "liquids": { "none": 5, "few": 30, "some": 50, "plenty": 20 }, "naturals": "few" },
  "roomKinds": [
    { "kind": "hall", "weight": 10 },
    { "kind": "library", "weight": 2, "maxPerDungeon": 3, "minSize": [7, 7], "height": [5, 7],
      "decor": ["shelves", "carpet", "cobweb"], "loot": "library", "mobs": "weak" }
  ],
  "entrance": { "types": ["simple=2", "spiral=2", "toproom=3"], "topRoomTemplates": ["mypack:crypt_ruin=2"], "extra": "few" },
  "boss": { "templates": ["mypack:boss_hall"], "size": [12, 12], "height": [8, 10], "mob": "boss", "loot": "boss" },
  "shafts": ["ladder=2", "spiral=2", "stairs=1"],
  "difficulty": "norm",
  "support": { "depth": 12 },
  "decay": { "base": 20, "perDepth": 25 },
  "levelRules": [
    { "fromDepth": 0.5, "theme": "mypack:deep_crypt", "lootBonus": 1 }
  ],
  "respawn": { "after": 3600, "playerDistance": 64, "loot": "emptied", "spawners": true, "rebuild": "broken" }
}
```

| 設定                     | 類型                         | 預設                             | 作用                                                                                                           |
| ------------------------ | ---------------------------- | -------------------------------- | -------------------------------------------------------------------------------------------------------------- |
| `name`                   | 文字                         | 檔名                             | 日誌中顯示的名稱                                                                                               |
| `themes`                 | `id` 或 `id=權重` 的清單     | 無，必填                         | 主題池。每處地點從中抽出一個主題。地點的生態域、維度或高度拒絕的主題會被排除。若一個也不剩，該地點就不生成地城 |
| `dimensions`             | 維度 id 清單                 | 主世界                           | 地城可以生成的維度                                                                                             |
| `dimensionsAreBlacklist` | 布林值                       | `false`                          | `true`：把 `dimensions` 改為要避開的維度清單。`false`：`dimensions` 是允許生成的維度清單                       |
| `chance`                 | 1 到 100                     | `75`                             | 有地城的地點百分比，每處地點依世界種子擲一次                                                                   |
| `minDistance`            | 0 到 100000 方塊             | `600`                            | 同一座地城（或其 `group`）的兩處地點之間的最短距離，取 x 與 z 中較大的那個                                     |
| `group`                  | 文字                         | 地城自己的 id                    | 同一群組的地城，會以群組中最大的 `minDistance` 讓各自的地點彼此分開                                            |
| `minDistanceFromSpawn`   | 0 到 100000 方塊             | `0`                              | 離世界出生點這麼近的地點會被拒絕                                                                               |
| `noOceans`               | 布林值                       | `true`                           | `true`：拒絕中心生態域為海洋的地點。`false`：允許海洋地點                                                      |
| `biomes`                 | 生態域 id 清單               | 無                               | 生態域篩選，與世界生成條目相同                                                                                 |
| `biomeTypes`             | 生態域類型清單               | 無                               | 依類型詞篩選生態域，例如 `ocean` 或 `river`。主題會加上它們自己的篩選                                          |
| `biomesAreBlacklist`     | 布林值                       | `false`                          | `true`：把 `biomes` 與 `biomeTypes` 改為要避開的生態域。`false`：它們是地城可用的生態域                        |
| `at`                     | `[x, z]`，或其清單           | 無                               | 把地城固定在精確的方塊座標。與 `at` 固定結構地圖的方式相同，會略過 `chance`、`minDistance` 與生態域篩選        |
| `locateAs`               | 文字                         | 無                               | 以此名稱登記每處地點，讓 `/locate <name>` 找得到。區塊尚未生成時也能用                                         |
| `sizes`                  | 尺寸物件清單                 | 內建的四種尺寸                   | 每處地點的尺寸抽取。見尺寸表                                                                                   |
| `shrink`                 | 0 到 100 百分比              | `0`                              | 每一層的地面比上一層窄這麼多，最窄不小於佔地的一半                                                             |
| `surfaceBuffer`          | 0 到 64 方塊                 | `7`                              | 最上層天花板與地表之間的實心覆蓋                                                                               |
| `minY`                   | 方塊 y 座標                  | 世界底部                         | 一層可以取的最低地面。放不下的層不會建造                                                                       |
| `levelHeight`            | `[min, max]`，4 到 64        | `[5, 8]`                         | 一層從地面到天花板的方塊高度。抽出的高度逐層而定。房間高度限制為它減 2                                         |
| `roomSize`               | `[min, max]`，3 到 64        | `[5, 15]`                        | 房間寬度與深度的範圍。最小值若低於走廊寬度加 2，會被提高到那個值，並在日誌中說明                               |
| `corridor`               | `{ "width", "height" }`      | `{ 3, 3 }`                       | 房間之間連接通道的尺寸。寬度為 1 到 5。高度從 2 起，最高到最低 `levelHeight` 減 2                              |
| `loops`                  | 0 到 100 百分比              | `25`                             | 房間之間除了生成樹之外的額外連接，以可能的相鄰配對數的比例計                                                   |
| `rolls`                  | 元素到程度的物件             | 無                               | 下列 13 種擲骰的程度。每座地城擲一次。未列出的擲骰為 `none`                                                    |
| `roomKinds`              | 房間類型物件清單             | 一個 `hall`                      | 有類型的房間及其權重。見房間類型                                                                               |
| `entrance`               | 物件                         | `{ "types": ["simple"] }`        | 地城如何連到地表。見入口、首領與豎井                                                                           |
| `boss`                   | 物件                         | 無                               | 首領房間。見入口、首領與豎井                                                                                   |
| `shafts`                 | `type` 或 `type=權重` 的清單 | `ladder`                         | 各層之間的連接類型：`ladder`、`spiral` 與 `stairs`                                                             |
| `difficulty`             | 預設名稱或物件               | `"norm"`                         | 有多少房間會有生物、等級如何攀升，以及刷怪籠出現的頻率。見預設表                                               |
| `support`                | 物件、`true` 或 `false`      | `{ "depth": 8 }`                 | 地板下方落在空氣或液體上時，支撐柱要往下填多深。`false` 會關閉此步驟                                           |
| `decay`                  | 物件                         | `{ "base": 15, "perDepth": 20 }` | 腐朽方塊的強度：`base` 為起始值，`perDepth` 隨深度增加。兩者皆為 0 到 100                                      |
| `levelRules`             | 清單                         | 無                               | 依深度的覆寫。見深度規則                                                                                       |
| `respawn`                | 物件                         | 無                               | 與重生結構相同的物件，適用於整座地城                                                                           |

尺寸物件設定每種尺寸的形狀。一個尺寸的鍵如下：

```json
{ "sizes": [
  { "name": "small", "weight": 30, "footprint": 80, "levels": [2, 5], "rooms": [10, 20] },
  { "name": "medium", "weight": 25, "footprint": 112, "levels": [4, 7], "rooms": [15, 30] },
  { "name": "large", "weight": 25, "footprint": 144, "levels": [6, 9], "rooms": [20, 40] },
  { "name": "vast", "weight": 20, "footprint": 176, "levels": [8, 11], "rooms": [25, 50] }
] }
```

| 鍵            | 類型                   | 預設                             | 作用                                                                                                                                                                    |
| ------------- | ---------------------- | -------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`        | 文字                   | `size` 及其位置                  | 日誌中顯示的名稱                                                                                                                                                        |
| `weight`      | 1 到 1000000           | `1`                              | 該尺寸在尺寸抽取中的比例                                                                                                                                                |
| `footprint`   | 48 到 176 方塊         | `112`                            | 各層所在正方形場地的邊長                                                                                                                                                |
| `levels`      | `[min, max]`，1 到 64  | `[4, 7]`                         | 層數，均勻抽取                                                                                                                                                          |
| `rooms`       | `[min, max]`，1 到 400 | `[15, 30]`                       | 每層的房間數，均勻抽取                                                                                                                                                  |
| `maxRoomSize` | 3 to 64                | the dungeon's `roomSize` maximum | 此尺寸中一般房間的最大寬度或深度。不能超過地城的 `roomSize` 上限；低於其下限時會被忽略。範本房間與頭目的 `size` 保留各自的尺寸，而 `minSize` 較大的房間類型會變成大廳。 |

難度預設會設定地城中生物那一面的預設值。物件可以用 `preset` 指定一個基礎，然後改動下方任何一個鍵。

```json
{ "difficulty": { "preset": "hard", "spawners": 40, "entranceMobs": false } }
```

| 預設或鍵 | 刷怪籠 | 晉升 | 最高等級 | 節點等級 | 首領等級 | 每個刷怪籠的方塊數 | 入口生物 |
| -------- | ------ | ---- | -------- | -------- | -------- | ------------------ | -------- |
| `baby`   | 30     | 0    | 0        | 0        | 0        | 371                | `false`  |
| `noob`   | 40     | 10   | 1        | 1        | 1        | 248                | `false`  |
| `norm`   | 50     | 20   | 1        | 1        | 2        | 180                | `false`  |
| `hard`   | 60     | 30   | 2        | 2        | 3        | 136                | `true`   |
| `nuts`   | 70     | 50   | 2        | 2        | 4        | 50                 | `true`   |

物件沒有寫出的鍵，取自它的預設，若未指定預設則取自 `norm`。等級從 `common` 的 0 到 `boss` 的 4。

| 設定               | 類型          | 預設     | 作用                                                                                         |
| ------------------ | ------------- | -------- | -------------------------------------------------------------------------------------------- |
| `preset`           | 預設名稱      | `norm`   | 其他鍵所改動的預設                                                                           |
| `spawners`         | 0 到 100      | 取自預設 | 有生物的房間百分比                                                                           |
| `promote`          | 0 到 100      | 取自預設 | 每一步中，房間的生物等級提高一級的機率百分比                                                 |
| `maxTier`          | 0 到 4        | 取自預設 | 晉升所能提到的最高等級。最深一層的房間都不低於它的一半（無條件捨去），其上各層會依序朝它提升 |
| `nodeTier`         | 0 到 4        | 取自預設 | 多條路徑交會的房間之最低等級                                                                 |
| `bossTier`         | 0 到 4        | 取自預設 | 晉升能把那些交會房間提升到的最高等級；首領房間則改由首領生物決定其等級                       |
| `blocksPerSpawner` | 1 到 100000   | 取自預設 | 刷怪籠的密度，以每個刷怪籠對應的地城方塊數計                                                 |
| `entranceMobs`     | true 或 false | 取自預設 | `true`：入口房間在其房間類型未設定刷怪籠數量時有生物。`false`：在這種情況下沒有生物          |

13 種擲骰各命名一項特性。程度決定該特性出現的機率，見下表。

```json
{ "rolls": { "pillars": "some", "liquids": { "none": 5, "few": 30, "some": 50, "plenty": 20 }, "naturals": "few" } }
```

| 擲骰          | 作用                                                               |
| ------------- | ------------------------------------------------------------------ |
| `outside`     | 房間可能會開出一個通往地表的坑洞                                   |
| `liquids`     | 坑洞與部分房間中的水池                                             |
| `subrooms`    | 把房間切成兩半的隔牆                                               |
| `islands`     | 立在坑洞中的小島                                                   |
| `pillars`     | 房間中的柱子                                                       |
| `symmetry`    | 柱子或水池的對稱副本                                               |
| `variability` | 房間可能從其主題中挑選另一種方塊變體                               |
| `degeneracy`  | 房間的方塊承受多少腐朽                                             |
| `complexity`  | 每個房間嘗試取得多少特性                                           |
| `vertical`    | 同一層內房間高度的變化幅度，以及房間有多常下沉一到兩格低於層地板   |
| `entrances`   | 從其他頂層房間通往地表的額外豎井，在未設定 `entrance.extra` 時使用 |
| `fences`      | 坑洞與坑洞口周圍的柵欄                                             |
| `naturals`    | 單純的箱形大廳會變成洞穴房間                                       |

| 程度     | 機率 |
| -------- | ---- |
| `none`   | 0    |
| `few`    | 10   |
| `some`   | 30   |
| `plenty` | 50   |
| `heaps`  | 90   |
| `always` | 100  |

程度也可以寫成權重物件，例如 `{ "none": 5, "few": 30 }`，依權重每座地城擲一次程度。全為零的物件是錯誤，會被忽略。

### 房間類型

房間類型決定每個房間容納什麼。沒有 `roomKinds` 的地城會得到一種普通的 `hall` 類型。

```json
{ "roomKinds": [
  { "kind": "hall", "weight": 10 },
  { "kind": "library", "weight": 2, "maxPerDungeon": 3, "minSize": [7, 7], "height": [5, 7],
    "decor": ["shelves", "carpet", "cobweb"], "loot": "library", "mobs": "weak" },
  { "kind": "shrine", "weight": 2, "templates": ["mypack:shrine_a=2", "mypack:shrine_b"], "maxPerLevel": 1 }
] }
```

| 設定                   | 類型                                             | 預設              | 作用                                                                                          |
| ---------------------- | ------------------------------------------------ | ----------------- | --------------------------------------------------------------------------------------------- |
| `kind`                 | 文字                                             | 必填              | 日誌中的名稱。`hall` 是普通房間                                                               |
| `weight`               | 1 到 1000000                                     | `1`               | 該類型在每個房間抽取中所佔的比例                                                              |
| `minLevel`, `maxLevel` | 0 到 64                                          | 任何一層          | 它可以出現的層，從頂層起算為 0                                                                |
| `maxPerDungeon`        | 0 到 100000                                      | 無                | 一座地城中該類型房間的上限。規劃時套用，所以上限會嚴格成立                                    |
| `maxPerLevel`          | 0 到 100000                                      | 無                | 一層中該類型房間的上限                                                                        |
| `minSize`              | `[x, z]`                                         | 房間寬度的最小值  | 該類型所需的最小佔地。位置太小的房間會退回 `hall`                                             |
| `height`               | `[min, max]`，3 到 64                            | 層高減 2          | 房間的內部高度                                                                                |
| `shapes`               | `type` 或 `type=weight` 的清單                   | `box`             | 房間的形狀：`box`、`pillared`、`ring`、`pit`、`cross` 或 `cave`                               |
| `templates`            | `id` 或 `id=weight` 的清單                       | 無                | 此類型的結構範本。該類型的每個房間都會抽一個。見地城中的範本                                  |
| `yOffset`              | -64 到 64                                        | `0`               | 範本的第 0 列位於層地板之上多遠                                                               |
| `turns`                | `none`、`quarter`、`half`、`threequarter` 的清單 | 任何              | 範本可以旋轉的角度，與 imprint 相同                                                           |
| `decor`                | 裝飾器名稱清單                                   | 無                | 在房間中執行的主題裝飾器。見主題裝飾器                                                        |
| `mobs`                 | 文字                                             | `common`          | 房間刷怪籠所用的主題生物等級或生成群組                                                        |
| `loot`                 | 文字                                             | `basic`           | 房間箱子所用的主題戰利品組                                                                    |
| `spawners`             | 0 到 100 百分比，或 `[min, max]`                 | 取自 `difficulty` | 每個房間的刷怪籠數。一個數字是機率，一組數對則是數量範圍                                      |
| `chests`               | 0 到 100 百分比，或 `[min, max]`                 | 取自 `difficulty` | 每個房間的箱子數，形式與 `spawners` 相同                                                      |
| `rolls`                | 物件                                             | 地城的擲骰        | 只針對此類型的程度覆寫                                                                        |
| `decay`                | 0 到 100 百分比，或 true/false                   | `0`               | 加在此類型房間腐朽強度上的百分比。在範本類型中，`true` 會讓腐朽碰到範本自己的方塊，預設則不會 |
| `node`                 | true/false                                       | `false`           | `true`：把房間標記為樞紐，會得到較高的生物等級與一個額外的箱子。`false`：一般房間             |

### 入口、首領與豎井

```json
{ "entrance": { "types": ["simple=2", "spiral=2", "toproom=3"], "topRoomTemplates": ["mypack:crypt_ruin=2", "mypack:crypt_gate"], "extra": "few" },
"boss": { "templates": ["mypack:boss_hall"], "size": [12, 12], "height": [8, 10], "mob": "boss", "loot": "boss", "count": 2, "decor": ["carpet", "lamps"] },
"shafts": ["ladder=2", "spiral=2", "stairs=1"] }
```

| 設定                        | 類型                                                 | 預設                   | 作用                                                                                |
| --------------------------- | ---------------------------------------------------- | ---------------------- | ----------------------------------------------------------------------------------- |
| `entrance.types`            | `simple`、`spiral` 或 `toproom` 的清單，可加 `=權重` | `simple`               | 地城頂端如何連到地表                                                                |
| `entrance.topRoomTemplates` | `id` 或 `id=weight` 的清單                           | 無，即程序化建築或廢墟 | 頂層房間的範本。與 `toproom` 合用                                                   |
| `entrance.extra`            | 程度（見擲骰表）                                     | `entrances` 擲骰       | 從其他頂層房間通往地表的第二個豎井的機率                                            |
| `boss.templates`            | `id` 或 `id=weight` 的清單                           | 無                     | 首領房間的範本                                                                      |
| `boss.size`                 | `[min, max]`，3 到 64                                | 無                     | 首領房間的佔地                                                                      |
| `boss.height`               | `[min, max]`，3 到 64                                | 無                     | 首領房間的內部高度                                                                  |
| `boss.mob`                  | 等級或生成群組名稱                                   | `boss`                 | 首領房間刷怪籠所用的生物                                                            |
| `boss.loot`                 | 戰利品組名稱                                         | `boss`                 | 首領房間唯一一個箱子所用的戰利品組                                                  |
| `boss.decor`                | 裝飾器名稱清單                                       | 無                     | 在首領房間執行的主題裝飾器，與房間類型中的 `decor` 相同。由範本建造的首領房間不執行 |
| `boss.count`                | 1 到 16                                              | `1`                    | 首領房間中的刷怪籠數                                                                |
| `shafts`                    | `type` 或 `type=weight` 的清單                       | `ladder`               | 兩層之間的連接類型：`ladder`、`spiral` 或 `stairs`                                  |

沒有 `boss` 的地城沒有首領房間：最底層的每個房間都是普通房間。

### 深度規則

層規則會為從某個深度往下的各層改動一些鍵。`fromDepth` 從頂層的 0.0 到底層的 1.0。對某一層而言，`fromDepth` 不大於該層深度的規則中，最後一條勝出，並逐鍵計算。

```json
{ "levelRules": [
  { "fromDepth": 0.5, "theme": "mypack:deep_crypt", "difficulty": { "spawners": 70 }, "decay": { "base": 35, "perDepth": 25 }, "lootBonus": 1 }
] }
```

| 設定         | 類型             | 預設       | 作用                                                         |
| ------------ | ---------------- | ---------- | ------------------------------------------------------------ |
| `fromDepth`  | 0.0 到 1.0       | 必填       | 規則開始的深度。沒有此鍵或超出範圍的規則會被略過             |
| `theme`      | 主題 id          | 地城的主題 | 這些層所用的主題                                             |
| `rolls`      | 物件             | 無         | 這些層的程度覆寫                                             |
| `difficulty` | 預設名稱或物件   | 無         | 這些層的難度                                                 |
| `decay`      | 物件             | 無         | 這些層的腐朽物件                                             |
| `lootBonus`  | 數字             | 無         | 加在這些層每個箱子的戰利品等級上                             |
| `roomKinds`  | 房間類型物件清單 | 無         | 這些層的房間類型。帶有此鍵的規則不會加入普通 `hall` 的預設值 |

### 主題

主題是一種外觀：地城各部分的方塊、生物、戰利品與裝飾器。主題檔案是一個物件。

```json
{
  "name": "Stone Crypt",
  "weight": 1,
  "dimensions": ["minecraft:overworld"],
  "biomeTypes": ["forest=3", "plains", "hills"],
  "notBiomeTypes": ["sandy"],
  "biomes": [],
  "notBiomes": ["minecraft:mushroom_fields"],
  "minY": 10,
  "maxY": 60,
  "blocks": {
    "walls": [ { "block": "minecraft:stone_bricks", "weight": 5 },
               { "block": "minecraft:mossy_stone_bricks", "weight": 2 } ],
    "floors": [ { "block": "minecraft:stone_bricks" } ],
    "ceilings": [ { "block": "minecraft:stone_bricks" } ],
    "pillars": [ { "block": "minecraft:stone_brick_slab" } ],
    "fencing": [ { "block": "minecraft:iron_bars" } ],
    "liquid": [ { "block": "minecraft:water" } ],
    "cave": [ { "block": "minecraft:cobblestone" } ],
    "air": [ { "block": "minecraft:air" } ],
    "support": [ { "block": "minecraft:cobblestone" } ],
    "decay": [ { "block": "minecraft:cracked_stone_bricks" }, { "block": "minecraft:cobblestone" },
               { "block": "minecraft:gravel" }, { "block": "minecraft:air" } ]
  },
  "mobs": {
    "common": ["minecraft:zombie=3", "minecraft:skeleton=3"],
    "hard": ["minecraft:cave_spider"],
    "brute": ["minecraft:creeper"],
    "elite": ["minecraft:witch"],
    "boss": ["mypack:crypt_lord"]
  },
  "spawnGroups": [
    { "name": "weak", "mobs": ["minecraft:silverfish"], "weight": 2, "minDepth": 0.0, "maxDepth": 0.4, "kinds": ["library"] }
  ],
  "loot": {
    "weak": [ { "table": "minecraft:chests/simple_dungeon", "weight": 1, "minLevel": 0, "maxLevel": 2 } ],
    "basic": [ { "table": "minecraft:chests/simple_dungeon", "minLevel": 0, "maxLevel": 6 } ],
    "treasure": [ { "table": "minecraft:chests/stronghold_corridor", "minLevel": 2, "maxLevel": 6 } ],
    "boss": [ { "table": "mypack:chests/crypt_boss" } ],
    "library": [ { "table": "mypack:chests/books" } ]
  },
  "decorators": {
    "shelves": { "type": "wallLine", "block": ["minecraft:bookshelf"], "height": 3, "gap": 4 },
    "carpet": { "type": "floorPatch", "block": ["minecraft:red_carpet"], "percent": 60 },
    "cobweb": { "type": "scatter", "block": ["minecraft:cobweb"], "on": "ceiling", "per100": 4 }
  },
  "rolls": { "degeneracy": { "none": 50, "few": 5, "some": 15, "plenty": 50, "heaps": 10 } },
  "difficulty": "norm",
  "lootLevels": 6,
  "lootBonus": 0
}
```

| 設定                                                 | 類型                         | 預設         | 作用                                                                                                                                                                                                |
| ---------------------------------------------------- | ---------------------------- | ------------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`                                               | 文字                         | 檔名         | 日誌中顯示的名稱                                                                                                                                                                                    |
| `weight`                                             | 數字                         | `1`          | 該主題在地城主題抽取中所佔的比例                                                                                                                                                                    |
| `dimensions`, `dimensionsAreBlacklist`               | id 清單、true/false          | 所有維度     | 維度篩選，與地城相同                                                                                                                                                                                |
| `biomes`, `biomeTypes`, `notBiomes`, `notBiomeTypes` | 清單，項目可為 `name=weight` | 所有生態域   | 依名稱與依類型篩選生態域，以及兩種排除。權重即該生態域的比例，因此可由多個主題組成每個生態域的主題池                                                                                                |
| `minY`, `maxY`                                       | 方塊 y 座標                  | 地城的上下限 | 地城頂層與底層地板必須落在的範圍。在此範圍內沒有房間的地點會失去該主題                                                                                                                              |
| `blocks`                                             | 清單物件                     | 必填 `walls` | 方塊系列，見下一張表。每個項目都是一個方塊物件                                                                                                                                                      |
| `mobs`                                               | 等級到清單的物件             | 無           | 每個等級的生物。見生物等級                                                                                                                                                                          |
| `spawnGroups`                                        | 清單                         | 無           | 具名的生物群組，附帶深度範圍與它們會出現的房間類型                                                                                                                                                  |
| `loot`                                               | 組到清單的物件               | 無           | 每個戰利品組的箱子項目。見戰利品組                                                                                                                                                                  |
| `lootLevels`                                         | 1 到 12                      | `6`          | 最高箱子等級。箱子等級由深度依此換算而得，再加上 `lootBonus`                                                                                                                                        |
| `lootBonus`                                          | 數字                         | `0`          | 加在主題中每個箱子等級上的值                                                                                                                                                                        |
| `swampy`                                             | true/false                   | `false`      | `true`：每個一般房間（不含入口、頭目、洞穴與坑洞房間，也不含由範本建造的房間）的地板都是主題的 `liquid` 方塊，與行走表面齊平。門階、豎井與柱子保持乾燥。`false`：地板保持乾燥。                     |
| `swampPercent`                                       | 1 到 100                     | `100`        | 與 `swampy` 一起使用。地板中液體所占的部分。`100`：整個地板，與單獨使用 `swampy` 相同。更小：分開的圓形水窪，約五格寬、一格深，其間是乾燥的地板，位置由房間的種子決定。門階、豎井與柱子始終保持乾燥 |
| `decorators`                                         | 名稱到裝飾器的物件           | 無           | 房間類型與地城的 `boss` 可在 `decor` 中指定的裝飾器。見主題裝飾器                                                                                                                                   |
| `rolls`, `difficulty`, `decay`                       | 與地城相同                   | 無           | 主題預設值。地城自己的值優先，然後才是深度規則                                                                                                                                                      |
| `append`                                             | 文字或主題 id 清單           | 無           | 讓此檔案成為這些主題的附加。見主題附加                                                                                                                                                              |

方塊物件接受 `block`（方塊 id），以及選用的 `weight`（預設為 1，且至少為 1），還有 `properties`（方塊狀態名稱到值的對照）。每座地城每個系列各挑一種方塊，而 `variability` 擲骰可讓房間挑另一種。

方塊系列與其備援如下：

| 系列       | 用於                                               | 若主題未列出               |
| ---------- | -------------------------------------------------- | -------------------------- |
| `walls`    | 房間牆壁。每個主題都必須有                         | 無，該檔案會被忽略         |
| `floors`   | 房間地板                                           | 沿用牆壁方塊               |
| `ceilings` | 房間天花板                                         | 沿用牆壁方塊               |
| `pillars`  | 柱子，以及房間的柱子部件                           | 沿用牆壁方塊               |
| `fencing`  | 坑洞與坑洞口周圍的柵欄                             | 沿用牆壁方塊               |
| `liquid`   | 水池                                               | 水                         |
| `cave`     | 洞穴房間                                           | 沿用牆壁方塊               |
| `air`      | 房間與走廊內的開放空間                             | 空氣                       |
| `support`  | 空氣或液體上方地板之下的支撐柱，以及入口之下的柱子 | 沿用地板方塊               |
| `stairs`   | 樓梯豎井                                           | 石磚樓梯                   |
| `slabs`    | 螺旋與樓梯豎井中需要半磚的地方                     | 平滑石磚半磚               |
| `decay`    | 磨損的方塊，由輕到重                               | 無，因此腐朽不放置任何東西 |

```json
{ "blocks": {
  "walls": [ { "block": "minecraft:stone_bricks", "weight": 5 }, { "block": "minecraft:mossy_stone_bricks", "weight": 2 } ],
  "decay": [ { "block": "minecraft:cracked_stone_bricks" }, { "block": "minecraft:cobblestone" }, { "block": "minecraft:air" } ]
} }
```

#### 生物等級

生物等級依下列順序排列，從 0 到 4：`common`、`hard`、`brute`、`elite` 與 `boss`。沒有生物的等級會退到下一個較低、且有生物的等級。若一個也不剩，刷怪籠就不放置。房間類型的 `mobs` 指定一個等級或一個生成群組，而 `difficulty` 決定房間往上爬多少等級。

```json
{ "mobs": { "common": ["minecraft:zombie=3", "minecraft:skeleton=3"], "hard": ["minecraft:cave_spider"] } }
```

生物項目是實體 id，可選擇在 id 之後加 `=weight`，以及可選擇的 `{nbt}` 後綴。擲骰中若沒有任何東西登記該 id，它就會被略過。

```json
{ "spawnGroups": [ { "name": "weak", "mobs": ["minecraft:silverfish"], "weight": 2, "minDepth": 0.0, "maxDepth": 0.4, "tier": "common", "kinds": ["library"] } ] }
```

| 設定                   | 類型             | 預設         | 作用                                   |
| ---------------------- | ---------------- | ------------ | -------------------------------------- |
| `name`                 | 文字             | 必填         | 房間類型的 `mobs` 用來挑選此群組的名稱 |
| `mobs`                 | 實體 id 清單     | 無           | 群組中的生物，寫法與等級相同           |
| `weight`               | 數字，至少為 1   | `1`          | 該群組在擲骰中所佔的比例               |
| `minDepth`, `maxDepth` | 0.0 到 1.0       | `0.0`、`1.0` | 群組生成的深度範圍。若寫反，兩者會對調 |
| `kinds`                | 房間類型名稱清單 | 任何         | 此群組可以生成的房間類型               |
| `tier`                 | 五種等級名稱之一 | 無           | 群組生物所屬的等級。未知的等級會被捨去 |

#### 戰利品組

每個戰利品組是一份項目清單。箱子從它的房間所指定的組取得項目，房間預設為 `basic`，首領房間則為 `boss`。`weak`、`basic`、`treasure` 與 `boss` 是內建的組，資源包也可以加入自己的組。

```json
{ "loot": { "treasure": [ { "table": "minecraft:chests/stronghold_corridor", "weight": 2, "minLevel": 2, "maxLevel": 6 } ] } }
```

| 設定       | 類型           | 預設     | 作用                                          |
| ---------- | -------------- | -------- | --------------------------------------------- |
| `table`    | 戰利品表 id    | 必填     | 箱子擲的原版或資源包戰利品表                  |
| `weight`   | 數字，至少為 1 | `1`      | 此項目在箱子等級允許的項目中所佔的比例        |
| `minLevel` | 0 或更大       | `0`      | 此項目使用的最低箱子等級                      |
| `maxLevel` | 數字           | 任何等級 | 此項目使用的最高箱子等級。不可低於 `minLevel` |

#### 主題裝飾器

裝飾器是一個物件，有 `type`、`block`（一個 id，或 id 清單），以及其類型所讀取的數字。房間類型會執行它在 `decor` 中指定的裝飾器。

```json
{ "decorators": {
  "shelves": { "type": "wallLine", "block": ["minecraft:bookshelf"], "height": 3, "gap": 4 },
  "lamps": { "type": "torchLine", "block": ["minecraft:torch"], "gap": 6, "height": 2 },
  "carpet": { "type": "floorPatch", "block": ["minecraft:red_carpet", "minecraft:blue_carpet", "minecraft:lime_carpet"], "percent": 100, "pick": "room" },
  "gallery": { "type": "painting", "art": ["minecraft:pool", "minecraft:sea", "minecraft:sunset"], "gap": 5 },
  "loot": { "type": "fill", "loot": "treasure", "per100": 3 }
} }
```

| 鍵     | 值               | 預設   | 作用                                                                                                                                                                            |
| ------ | ---------------- | ------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `pick` | `cell` 或 `room` | `cell` | 有多個項目的 `block` 清單如何使用。`cell`：每個放置的方塊各自選擇項目，因此會混在一起。`room`：每個房間選一個項目，該裝飾器在這個房間的所有方塊都用它，例如每個房間一種地毯顏色 |

| 類型         | 讀取的數字（預設）               | 放置的內容                                                                                                                                                                                                  |
| ------------ | -------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `wallLine`   | `height`（1）、`gap`（1）        | 沿牆壁排列、每段四格的方塊長條，每段高 `height`，段與段之間隔 `gap` 格                                                                                                                                      |
| `floorPatch` | `percent`（10）                  | 地板格中按該百分比放置的方塊                                                                                                                                                                                |
| `scatter`    | `per100`（3）、`on`（floor）     | 隨機放在地板、天花板或牆上的方塊，每格有 `per100` 在 100 的機率                                                                                                                                             |
| `pillarsRow` | `height`（3）、`gap`（2）        | 沿房間中線排列的一列柱子，高 `height`，間距為 `gap`                                                                                                                                                         |
| `bannerLine` | `gap`（4）、`height`（2）        | 每隔 `gap` 格掛在牆上的方塊，離地 `height` 格                                                                                                                                                               |
| `torchLine`  | `gap`（4）、`height`（2）        | 與旗幟列相同方式掛在牆上的火把                                                                                                                                                                              |
| `painting`   | `gap`（4）、`height`（2）、`art` | 每隔 `gap` 格掛在牆上的畫，離地 `height` 格。不需要 `block`。`art` 是一個畫的 id 或 id 清單，每個位置會選一幅牆面放得下的畫。省略 `art` 時使用玩家能放置的所有畫。`pick` 設為 `room` 時，每個房間只用一種畫 |
| `fill`       | `per100`（3）、`loot` 必填       | 牆壁格上的箱子，每格有 `per100` 在 100 的機率，由指定的戰利品組填入                                                                                                                                         |

沒有 `loot` 的 `fill` 會被略過；`on` 不是 `floor`、`ceiling` 或 `wall` 的 `scatter` 會被捨去，因此散放會落在地板上。

### 主題附加

附加會為一個或多個主題加入內容，而不取代它們。附加檔案有一個 `append` 鍵，它寫入的鍵會合併到每個指定的主題中。

```json
{
  "append": ["mypack:stone_crypt", "mypack:mossy_crypt"],
  "blocks": {
    "walls": [ { "block": "minecraft:mossy_stone_bricks", "weight": 4 } ],
    "remove:decay": [ { "block": "minecraft:air" } ]
  },
  "mobs": { "boss": ["mypack:crypt_lord_2"] },
  "lootBonus": 1
}
```

- 附加會在每個資源包的每個基礎主題載入之後套用，依資源鍵的順序排列，因此結果與檔案順序無關。
- 在附加中，清單鍵是加在後面的：`blocks` 系列、`mobs` 等級、`loot` 組、`decorators`、`biomes`、`biomeTypes`、`notBiomes`、`notBiomeTypes` 與 `spawnGroups`。
- 名為 `remove:` 加上其鍵的清單鍵，改為移除項目。`"remove:walls"` 依方塊 id 移除一個牆壁項目，`"remove:decorators"` 依名稱移除一個裝飾器。
- 純量鍵只有在附加寫入時才取代基礎值：`weight`、`minY`、`maxY`、`lootLevels` 與 `lootBonus`。`rolls`、`difficulty` 與 `decay` 鍵在寫入時也會取代。
- `name`、`dimensions` 與 `dimensionsAreBlacklist` 保持基礎主題的設定。
- 目標沒有指向任何資源包主題的附加，會記錄一則錯誤後略過。會讓某個主題沒有牆壁的附加不會套用。

### 放置地城

地點由世界種子選出。篩選失敗的地點會被拒絕，被拒絕的地點會略過而不重試。生態域、維度與高度篩選屬於地城本身，主題則會在它自己的 `dimensions`、生態域清單以及 `minY` 與 `maxY` 中加上自己的篩選。

- `dimensions` 與 `biomes` 篩選地城可以生成的位置，與世界生成條目相同。
- `noOceans` 拒絕中心生態域為海洋的地點，預設為 `true`。
- `minDistance` 讓同一座地城的地點彼此分開。`group` 讓數座地城共用這個間距，每座地城保留該群組中最大的 `minDistance`。
- `at` 把副本釘在精確座標，並略過 `chance`、`minDistance` 與生態域篩選。
- `locateAs` 以一個名稱為每處地點登記，供 `/locate` 使用。即使區塊尚未生成也能找到地點。

地城只佔用它入口的範圍，因此村莊會避開它。關於放置後的結構如何被找到、地圖如何配置，見[可生成的位置](#可生成的位置)與[尋找已放置的結構](#尋找已放置的結構)。

### 地城中的範本

房間類型可以指定資源包 `<namespace>/structures/` 中的 `.nbt` 範本。該類型的每個房間都會依權重抽一個範本。房間採用範本的尺寸，依房間的旋轉方向轉動；範本可以採用的旋轉在 `turns` 中列出。範本第 0 列位於層地板之上 `yOffset` 格。關於範本如何寫成與放置，見[放置範本](#放置範本)。

```json
{ "kind": "shrine", "weight": 2, "templates": ["mypack:shrine_a=2", "mypack:shrine_b"], "turns": ["none", "half"], "yOffset": 1, "maxPerLevel": 1 }
```

### 重生地城

地城採用與結構相同的 `respawn` 物件，重置適用於整座地城。地城的每個區塊片段都會被記錄為自己的重建，因此與任何結構一樣，重置會等到每個區塊都已載入。各鍵的作用見[重生結構](#重生結構)。

### 註記

- 地城一次寫入一個區塊，且沒有任何區塊會為了完成自己的部分而載入或生成鄰近的區塊。
- 同一個種子會得到同一座地城，地點的主題與尺寸都由世界種子決定。
- 層規則或生成群組中的 `depth` 是從頂層的 0.0 到底層的 1.0 之間的分數，而不是方塊數。
- 主題的 `biomeTypes` 可以是任意大小寫的類型詞，例如 `ocean`、`forest` 與 `plains`，或是生態域標籤 id，例如 `minecraft:is_forest`。

## 村莊地塊

*生成世界*

`<namespace>/villages/*.json`

檔案路徑即地塊的名稱，`villagePieces` 隨後可以指名它來保留或捨棄它。

此處的檔案會新增一種資源包的城市和村莊可以建造的構件。透過 `type` 選擇，共有兩種。

所有的鍵一次全部列出。實際的檔案只需寫出需要的那些。標示為適用於某一類型的鍵，只有該類型才會讀取。

```json
{
  "type": "farm",
  "weight": 3,
  "leastCount": 1,
  "mostCount": 4,
  "width": 7,
  "height": 4,
  "depth": 9,
  "apron": 2,
  "crops": ["simplecorn:corn", "minecraft:wheat"],
  "edge": "minecraft:oak_log",
  "soil": "minecraft:farmland",
  "water": true,
  "rowWidth": 2,
  "structure": "mypack:blacksmith_shed",
  "integrity": 100,
  "lootTable": "minecraft:chests/village/village_toolsmith",
  "villagers": 2,
  "villagerEntity": "mypack:jeweller",
  "villagerX": 1,
  "villagerY": 1,
  "villagerZ": 1,
  "ground": "minecraft:dirt",
  "requires": ["mypack"]
}
```

### 每個地塊

*村莊地塊*

| 鍵           | 適用於 | 值                           | 預設             | 作用                                                                                                                                                                                                                                           |
| ------------ | ------ | ---------------------------- | ---------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `type`       | 全部   | `farm` 或 `template`         | `farm`           | 地塊的種類                                                                                                                                                                                                                                     |
| `weight`     | 全部   | 整數                         | `3`              | 與資源包中其他地塊相比，這個地塊被選中的頻率                                                                                                                                                                                                   |
| `leastCount` | 全部   | 整數                         | `1`              | 每個街區的最少數量：街區沿街道安置地塊，數量上限在其可建造地塊中最低的 `leastCount` 與最高的 `mostCount` 之間隨機抽取，兩者在城市成長期間均加上 16，或加上 `villagePlotsLeast` 的三十二分之一（若該值更大）。位於其他地塊後方的地塊不計入      |
| `mostCount`  | 全部   | 整數                         | `4`              | 該隨機範圍的上限                                                                                                                                                                                                                               |
| `width`      | 全部   | 整數                         | `7`              | 沿街道方向的寬度                                                                                                                                                                                                                               |
| `height`     | 全部   | 整數                         | `4`              | 在地面以上清出的高度                                                                                                                                                                                                                           |
| `depth`      | 全部   | 整數                         | `9`              | 遠離街道方向的進深                                                                                                                                                                                                                             |
| `apron`      | 全部   | 整數                         | `2`              | 地塊下方的地面與街道標高相差多少仍可接受，超出則被拒絕或沿街道滑動：即其下的填土或其上隆起處削平的方塊數，且最高角與最低角之間的差也不超過此值。丘陵中的寬地塊需要更大的值。設得過高，地塊會徑直在斜坡上形成梯田，在不合適的地方會把一座山削平 |
| `ground`     | 全部   | 方塊名稱                     | `minecraft:dirt` | 在斜坡上墊在下方的材料                                                                                                                                                                                                                         |
| `requires`   | 全部   | 模組 id 或資源包命名空間清單 | 無               | 除非全部存在，否則該地塊會被排除                                                                                                                                                                                                               |

地塊是資源包自己的城市沿街道建造的內容，而且每個範本地塊還會作為房屋之一加入遊戲自帶的村莊，入口位於其正面中央。若完全沒有地塊檔案，城市會依各街區所在生態域的村莊類型，建造遊戲自帶的村莊房屋。一旦某條街道要求一個地塊，就由 `weight` 決定選中你的哪一個；`villages` 設定中的 `villagePieces` 則以 `mypack:smithy`、`smithy` 或該地塊所建造的結構來指明範本保留哪些地塊。街道本身如何鋪設、裝飾、架橋、開鑿隧道和鋪設鐵軌，由[各群組的作用](09-control-1.md#各群組的作用)下的 `village*` 設定決定。

### 農場

*村莊地塊*

`farm` 是一塊用描述而非程式碼定義的田地：一個依你要求的大小劃出的地塊，以某種方塊作邊框，內部填滿以水渠隔開的土壤行，並依方塊從你的清單中挑選作物種下。

```json
{
  "type": "farm",
  "weight": 3,
  "width": 7,
  "depth": 9,
  "crops": ["simplecorn:corn"],
  "edge": "minecraft:oak_log",
  "water": true,
  "rowWidth": 2
}
```

| 鍵         | 適用於 | 值           | 預設                 | 作用                                            |
| ---------- | ------ | ------------ | -------------------- | ----------------------------------------------- |
| `crops`    | farm   | 方塊名稱清單 | 小麥                 | 每個方塊種一株，處於隨機的生長階段              |
| `edge`     | farm   | 方塊名稱     | `minecraft:oak_log`  | 地塊四周的邊框                                  |
| `soil`     | farm   | 方塊名稱     | `minecraft:farmland` | 各列由什麼構成                                  |
| `water`    | farm   | 布林值       | `true`               | `true`：在各列之間放一條水渠。`false`：不放水渠 |
| `rowWidth` | farm   | 整數         | `2`                  | 每列土壤有多寬                                  |

### 由範本建構

*村莊地塊*

`template` 則改為放置你的一個 `.nbt` 結構，並轉向面對街道。

```json
{
  "type": "template",
  "weight": 2,
  "width": 9,
  "height": 6,
  "depth": 9,
  "structure": "mypack:blacksmith_shed",
  "orderSign": "Mine",
  "orderX": 3,
  "orderY": 1,
  "orderZ": 2
}
```

如果 `template` 的 `structure` 指向你的某張[結構地圖](#結構地圖)，就會把整個組合體當作該地塊放置。此時地塊的大小由地圖決定，也就是其佔地範圍與堆疊的層數乘以單元格，因此不會讀取 `width`、`height`、`depth` 和 `integrity`。地圖 `ground` 之前的層會向下挖成地下室，帶權重的調色盤單元格仍會依每棟建築各自抽選，所以同一張地圖蓋出的兩座塔可以不同。

```json
{
  "type": "template",
  "weight": 2,
  "structure": "mypack:castle",
  "villagers": 4
}
```

| 鍵               | 適用類型 | 值               | 預設  | 作用                                                                                       |
| ---------------- | -------- | ---------------- | ----- | ------------------------------------------------------------------------------------------ |
| `structure`      | template | `namespace:name` | 無    | 要放置的範本，或你的某張結構地圖，此時由它決定地塊的大小                                   |
| `integrity`      | template | 1 至 100         | `100` | 範本中出現的方塊所佔的百分比                                                               |
| `lootTable`      | template | `namespace:path` | 無    | 放置後的範本內每個箱子在第一次被打開時，都會依此戰利品表填充。指定了結構地圖的地塊不受影響 |
| `respawn`        | template | 物件             | 無    | 玩家清空後，把地塊恢復回來。[重生結構](#重生結構)                                          |
| `villagers`      | 全部     | 整數             | `0`   | 該地塊生成多少人                                                                           |
| `villagerEntity` | 全部     | `namespace:name` | 村民  | 誰住在那裡，例如你自己的實體變體                                                           |
| `villagerX`      | 全部     | 整數             | `1`   | 他們出現的位置，沿地塊寬度方向                                                             |
| `villagerY`      | 全部     | 整數             | `1`   | 他們出現的位置，高於地板多少                                                               |
| `villagerZ`      | 全部     | 整數             | `1`   | 他們出現的位置，進入地塊的深度                                                             |
| `orderSign`      | template | 字串             | 無    | 訂單的 `sign` 字詞，不分大小寫。地塊立起該告示牌，訂單在旁邊的箱子處開啟，僅限空閒工人     |
| `orderX`         | template | 整數             | `1`   | 告示牌所在位置，沿地塊寬度方向                                                             |
| `orderY`         | template | 整數             | `1`   | 告示牌所在位置，高於地板多少                                                               |
| `orderZ`         | template | 整數             | `1`   | 告示牌所在位置，進入地塊的深度                                                             |

## 城市配置地圖

*生成世界*

城市地圖在網格上繪製一座城市的街道規劃，一個字元對應一個儲存格，城市依據這幅繪圖佈局，而不是隨機生成。街道、廣場和地塊與隨機城市所用的構件完全相同，因此所有街道選項、橋梁、隧道、地鐵、下水道、路燈和廣場中心裝飾物都原樣適用。世界範本在 `villageLayout` 中指定地圖。

`<namespace>/citymaps/*.json`

```json
{
  "cell": 48,
  "settings": { "villagePathCenterBlock": "minecraft:red_concrete" },
  "palette": {
    "#": "street",
    "+": "plaza",
    "a": "alley",
    "T": ["mypack:tower_blue=1", "mypack:tower_gray=1"],
    "B": "mypack:block",
    "s": ["mypack:shop_blue=2", "mypack:shop_gray=1"],
    "g": "grow",
    "J": "junction",
    "b": "bulb",
    "E": { "kind": "elevated", "height": 8 },
    "W": { "kind": "street", "settings": { "villagePathExtraWidth": 8, "villagePathSidewalkWidth": 3 } }
  },
  "map": [
    "sss#BBB#sss",
    "sgs#BgB#sgs",
    "###+###+###",
    "BBB#TTT#BBB",
    "BgB#TgT#BgB",
    "###+###+###",
    "sss#BBB#sss"
  ]
}
```

| 設定       | 類型 | 預設 | 作用                                                                                                                                                   |
| ---------- | ---- | ---- | ------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `cell`     | 數字 | `48` | 網格間距，以方塊計，8 到 128。街道沿儲存格中線延伸，寬度為資源包的街道寬度，地塊則位於各自儲存格的中央，因此儲存格需要容納最寬的地塊，並留出臨街的餘地 |
| `palette`  | 物件 | 無   | 每個字元鋪設什麼，見下表                                                                                                                               |
| `map`      | 清單 | 無   | 各行，最多 64 乘 64 個儲存格。比最寬的行短的行，在其末尾之後視為開放                                                                                   |
| `settings` | 物件 | 無   | 僅用於這張地圖的城市設定，沿用世界範本所用的名稱，例如 `villagePathCenterBlock`。它們優先於範本中的設定，而生態域自己的設定仍優先於它們                |

| 值                                                                      | 作用                                                                                                                                                                                                                                                                                                                                                               |
| ----------------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `"#": "street"`                                                         | 沿某一行或某一列連續的街道儲存格會成為一條符合資源包寬度的街道。行方向與列方向的街道相交處，路口與其他路口一樣鋪設。在兩個方向上都沒有連續段的孤立街道儲存格，會沿行方向鋪成一小段短支路                                                                                                                                                                           |
| `"+": "plaza"`                                                          | 帶有中心裝飾物的廣場。連續段會穿過廣場儲存格，因此街道在廣場處相會；位於交叉口的廣場會像環島一樣，在十字路口中央立起其 `villageWellStructure` 中心裝飾物。檔案中的第一個廣場就是城市自己的中心，它把地圖固定到城市奠基的位置；沒有廣場的地圖則以該處為中心                                                                                                         |
| `"a": "alley"`                                                          | 一條狹窄的通道。建築面向它，但它不連接任何東西，仍依小巷規則處理                                                                                                                                                                                                                                                                                                   |
| `"J": "junction"`                                                       | 向兩個方向都鋪設的街道儲存格，因此即使繪圖中只有一個方向穿過，那裡也會出現一個十字路口。穿過它的支臂只有一個儲存格長                                                                                                                                                                                                                                               |
| `"b": "bulb"`                                                           | 以環形盡頭路收尾的街道儲存格。地圖中一旦有了環形儲存格，只有位於環形儲存格內的街道末端才會得到環形盡頭路；沒有任何環形儲存格的地圖，則依據世界種子碼，讓四個死巷中的三個成為環形盡頭路。環形盡頭路只會安置在其範圍內沒有地塊、其他街道、鐵路或廣場中心裝飾物的位置：它會縮小以適應空間，最小可至比街道略寬一點，若在任何尺寸下都沒有空間，該末端就保持為普通的盡頭 |
| `"E": { "kind": "elevated", "height": 8 }`                              | 抬升到橋面上的街道儲存格，橋面在其相連的抬升儲存格路段下方最高地面之上 `height` 格方塊處，範圍 2 到 64，兩端各有一條每行升高一格的坡道。路段內部的街道交叉口隨之升起，沿途的地塊仍留在地面上。若橋面或坡道會觸及鐵路或廣場中心裝飾物，該路段保持在地面高度，並在日誌中留下一行記錄。任何值都可以像這樣寫成物件，由 `kind` 指明是哪個詞                             |
| `"W": { "kind": "street", "settings": { "villagePathExtraWidth": 8 } }` | 使用自己的一組街道鍵鋪設和鋪面的街道，這些鍵優先於地圖和範本的設定。它的寬度取決於自己的 `villagePathExtraWidth`、`villagePathSidewalkWidth` 和線條，其路面、線條和人行道取決於自己的方塊鍵，因此大道或小巷都可以用專屬的標記繪製。一段連續街道採用其中第一個設定了任何鍵的儲存格的鍵。無論多寬多窄，繪製出的街道始終是街道：絕不會被當作小巷                      |
| `"T": "mypack:tower"`                                                   | 一個地塊儲存格，依該地塊定義鋪設，位於儲存格中央並面向最近的街道                                                                                                                                                                                                                                                                                                   |
| `"T": ["mypack:a=3", "mypack:b=1"]`                                     | 同上，但依據世界種子碼和儲存格的位置依權重抽取，因此同一個世界在那裡總是鋪設相同的地塊                                                                                                                                                                                                                                                                             |
| `"g": "grow"`                                                           | 交給隨機生成的佈局處理，它會填充這類儲存格，並從地圖向外擴展                                                                                                                                                                                                                                                                                                       |
| `.` 或 `open`                                                           | 開放的地面，不鋪設任何東西                                                                                                                                                                                                                                                                                                                                         |

每張地圖會依據世界種子碼從四個朝向中抽取一個並整體轉動，因此規劃圖從任何一側看都一樣。街道最先鋪設，所以若地塊會與街道或另一個地塊重疊，該地塊會保持開放並在日誌中留下一行記錄；若某個地塊名稱沒有任何資源包提供，其儲存格同樣保持開放。地圖不會改變構件的裝飾方式：街道鍵、`villageBlocks`、路燈和廣場中心裝飾物，其表現都與隨機城市一致。

## 連綿城市

*生成世界*

連綿城市沒有邊界。`villageCitySpacing` 設為 `1` 時，世界中的每個街區都是一座獨立的城鎮：一個中心有水井的廣場，以及從中延伸出去、與周圍街區的街道相接的街道。玩家走到哪裡，城市就生成到哪裡，城鎮之間沒有空曠的郊野。

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "terrainAdaptation": true,
    "villageCitySpacing": 1,
    "villageBlockSizes": ["32=3", "64=1"],
    "villagePlotsMost": 0,
    "villagePlotsBackRow": true
  }
}
```

| 設定                  | 類型                 | 預設    | 作用                                                                                                   |
| --------------------- | -------------------- | ------- | ------------------------------------------------------------------------------------------------------ |
| `terrainAdaptation`   | 布林值               | `false` | `true`：鋪設 RDPL 自己的城市街道。連綿城市需要它為 `true`。`false`：不鋪設 RDPL 自己的城市街道         |
| `villageCitySpacing`  | 整數，0 到 256       | `16`    | `1` 讓每個街區都成為一座城鎮，城市正是因此而連綿不斷。更大的數值會排定彼此分開、在各自邊界處終止的城市 |
| `villageBlockSizes`   | `size=weight` 的清單 | 空      | 平行街道之間的街廓有多深，每個街區抽取一次，因此城市會混合細密與稀疏的街網                             |
| `villagePlotsMost`    | 整數，0 或更大       | `0`     | 一個街區最多安置多少個地塊。0 表示不設上限                                                             |
| `villagePlotsBackRow` | 布林值               | `true`  | `true`：在每個正對街道的地塊後方再安置一個地塊，使每個街廓的內部也被蓋滿。`false`：每個街廓的內部留空  |

其他所有街道設定，從路面方塊到路燈、橋梁、隧道和下水道，裝點連綿城市的方式與其他城市相同。`villagePlotsLeast` 不起作用，因為每個街區本身已是一座完整的城鎮。規劃中地塊和水井合計不超過兩個的街區會留空，與任何這麼小的城市一樣。

**街道如何相接。** 每個街區都把它的主十字路口，即在水井處交叉的兩條街道，鋪在街區內的同一位置。因此相鄰街區的十字街道會連成筆直的大道，貫穿整個世界，而從每個廣場伸出的街道會與下一個街區的街道相接。無論鄰居如何佈局，街區的水井都不會移動。

**代價。** 連綿城市的每個區塊都是建成區，因此新地形在任何地方的開銷都與大城市中心相當：放置建築並為它們計算光照。快速飛行的玩家會超過生成速度，在新街區生成期間刻速率會下降。用 `pregenOnNewWorld` 或 `/rdplserver pregen` 預先生成玩家起步的區域，並保持適中的視距，可以控制住這一點，但在玩家探索新地形期間，TPS 仍會低於一般世界。存檔會隨探索過的地形增長，與任何建成區一樣。遊戲在記憶體中最多保留 1024 個街區規劃，再次需要已釋放的規劃時，會依據種子碼重新生成，與之前完全相同。

## 回溯生成

*生成世界*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "retrogen": true,
    "adoptExistingChunks": false
  }
}
```

| 設定                  | 類型   | 預設    | 作用                                                                                                                                                                                                           |
| --------------------- | ------ | ------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `retrogen`            | 布林值 | `false` | `true`：為每個標記了 `"retrogen": true` 的世界生成項目，補上在該項目出現之前儲存的區塊。`false`：已存在的區塊保持不變。無論開關與否，區塊在生成時都會被標記，因此之後設為 `true` 時只會處理比資源包更舊的區塊  |
| `adoptExistingChunks` | 布林值 | `false` | 首次遇到舊區塊時的處理方式：`true` 時，該區塊會被蓋章，視作已由這個資源包生成過，永遠不會補生成；`false` 時，它與其他區塊一樣被補生成。要填充一個既有的世界，請將 `retrogen` 設為 `true`，並將此項設為 `false` |

帶有 `"retrogen": true` 的條目會生成到你加入它之前就已儲存的區塊中。每個區塊都會記錄它已經歷過什麼，所以不會重複做任何事。

項目上的旗標只表示該項目有資格參與。補生成需要 `retrogen` 設為 `true`，資源包可以在其 `settings` 區段中設定，玩家也可以在設定檔中設定，`retrogen` 預設為 `false`。與之配合，`adoptExistingChunks` 決定首次遇到舊區塊時發生什麼：`true` 時，該區塊會被蓋章，視作已由這個資源包生成過，永遠不會補生成；`false` 時，它與其他區塊一樣被補生成。`adoptExistingChunks` 同為 `true` 時把 `retrogen` 設為 `true`，不會有任何效果，因為每個舊區塊在排入佇列之前就已被註銷。要填充一個既有的世界，請同時將 `retrogen` 設為 `true`，並將 `adoptExistingChunks` 設為 `false`。設定檔中的 `retrogenChunksPerTick` 預設為 `2`，表示每刻補生成多少個舊區塊。

```json
{
  "block": "mypack:ruby_ore",
  "size": 8,
  "attempts": 12,
  "minHeight": 8,
  "maxHeight": 48,
  "retrogen": true,
  "retrogenKey": "ruby_v1"
}
```

在設定中更改 `retrogenKey` 會使每個區塊再次符合條件，這會在舊礦脈之上再加入新礦脈，使密度加倍。這是刻意的設計，也是該鍵需要手動更改的原因。

## 預先生成

*生成世界*

提前生成世界的陸地，這樣遊玩時就沒有人需要生成區塊：沒有區塊延遲，磁碟佔用大小可預知，只需在一開始等待一次，而不是在頭一個小時裡不斷卡頓。

出生點周圍的前 12 個區塊一律會被處理，無論資源包或設定檔如何設定，因為在任何人加入之前，遊戲自己恰好就會生成這麼多。`pregenOnNewWorld` 設定再向外延伸多遠，而指令則可以手動執行一次。

`/rdplserver pregen <radius>` 會生成執行位置周圍該區塊半徑內的每一個區塊。`status` 會回報進度，`stop` 會終止它。地形由遊戲自己的區塊系統生成，每次同時處理 `pregenChunksInFlight` 個區塊，每次一個由 32 乘 32 個區塊組成的區域檔案，各區域從中心起依環狀依序處理，同一區域內的區塊沿希爾伯特曲線排列，而且每個區域完成後才開始下一個，生成的區塊已完成光照與收尾，因此之後無需再執行光照處理。

執行期間所有人都會被固定：變為旁觀者，原地不動，螢幕中央顯示一條脈動的線，進度顯示在動作列上，周圍的天空保持靜止，每個維度中的所有生物和機器都被凍結，正在生成的那個維度的時間與天氣也停在原處。每位玩家抵達時的模式會在被固定時寫入該玩家，因此執行途中儲存的存檔、當機或重新加入都不會讓任何人滯留在旁觀者模式；執行結束時會原樣歸還所取走的模式，若資源包設定了 `worldGameMode` 則歸還該模式，`hardcore` 則歸還生存模式。裝有該模組的用戶端在被固定時會看到視野起霧，之後看到標誌淡入；原版用戶端則只看到普通的固定畫面。每個維度已生成到什麼程度會儲存在世界中，因此已完成的世界不會再次執行。結束的訊息會在世界備份之前通知所有人，由主控台或指令方塊啟動的執行會把計數回報到那裡。

在資源包中，這些鍵放在[世界範本](06-the-world-1.md#世界範本)的 `settings` 區段中，與其他每個 `chunks` 鍵一樣。下面列出其中的每一項，只有 `pregenBorderLimit` 不在其中，因為它只存在於設定中：

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "pregenOnNewWorld": 63,
    "pregenDimensions": ["minecraft:overworld", "minecraft:the_nether"],
    "pregenAllDimensions": false,
    "pregenDimensionsWhenEntered": ["minecraft:the_end"],
    "pregenToBorder": false,
    "pregenResume": true,
    "pregenChunksInFlight": 32,
    "pregenRunningSays": "Building your world, %d%% done",
    "pregenFinishedSays": "Your world is ready",
    "pregenStoppedSays": "World building stopped",
    "pregenSpectatingSays": "Spectating until the world is ready",
    "pregenLogo": "center",
    "pregenBackup": true,
    "pregenBackupSays": "Pack requested world backup",
    "resetSays": "Pack requested map reset",
    "resetSendsTo": "spawn",
    "resetRuns": "",
    "resetClearsEntities": true,
    "resetClearsScores": true,
    "resetClearsInventory": true,
    "resetClearsExperience": true,
    "spawnChunkRadius": 128,
    "spawnChunkRadii": ["minecraft:overworld=64"],
    "welcomeSays": ["Welcome to Ruby World!", "minecraft:the_nether=Welcome to the Nether!"],
    "saysCard": true,
    "saysIcon": "minecraft:compass",
    "saysColor": "1E2630",
    "saysImage": "rubyworld:textures/gui/card.png",
    "saysBackground": true,
    "saysFont": "rubyworld:runes",
    "toasts": ["advancements"],
    "hiddenToasts": ["periodic_notification"]
  }
}
```

### 生成的內容

*預先生成*

`config/resourcedatapackloader-common.toml`

```toml
[chunks]
pregenBorderLimit = 8192
```

| 鍵                            | 作用                                                                                                                                                                  | 設定它的原因                                             |
| ----------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------- | -------------------------------------------------------- |
| `pregenOnNewWorld`            | 在任何人遊玩之前，圍繞出生點生成的區塊半徑。12 是下限，0 表示取這個下限而不是什麼都不生成，因為遊戲本來就會自行在出生點周圍生成 12 個區塊。調高它可以延伸得比遊戲更遠 | 設定資源包在遊戲已生成的地形之外延伸多遠                 |
| `pregenDimensions`            | 要生成哪些維度，依 id 依序列出，每個維度圍繞自己的出生點                                                                                                              | 新增地獄、終界或你自己的維度                             |
| `pregenAllDimensions`         | `true`：伺服器持有的每一個維度，主世界在前，其餘依 id 順序，而不是一份清單。`false`：只做 `pregenDimensions` 中的維度                                                 | 維度很多的資源包。每個模組的維度都算在內，所以要留意體積 |
| `pregenDimensionsWhenEntered` | 這些維度在有人首次踏入時才生成，並再次固定所有人直到完成                                                                                                              | 大多數玩家不會去的維度；從不前往的玩家無需付出任何代價   |
| `pregenToBorder`              | `true`：將每個維度填充到其世界邊界，而不是依半徑，並以邊界為中心。`false`：依 `pregenOnNewWorld` 設定的半徑，以出生點為中心進行填充                                   | 有邊界的世界                                             |
| `pregenBorderLimit`           | 邊界最多可延伸多遠，以區塊計，向任一方向，超出則拒絕執行。僅限設定檔，絕不是資源包的鍵                                                                                | 防止失控的執行；只有在清楚它所需的時間和磁碟空間時才調高 |

請在發布之前，依要發布的半徑親自從頭到尾執行一次。區塊數隨半徑的平方增長，每個方向 63 就是一萬六千個區塊，500 則超過一百萬，所以你測試世界的區域資料夾大小和實際耗時，才是擺在玩家面前的真實數字。不要發布從未執行過的半徑。

### 一次執行的行為

*預先生成*

| 鍵                     | 作用                                                                                                                                                                                                                                                                      | 設定它的原因                                           |
| ---------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------ |
| `pregenResume`         | `true`：被停止或中斷的執行從中斷處繼續。執行開始時，其維度、中心和半徑會寫入存檔，已完成的計數每十秒寫入一次，因此當機、斷電或中途離開，在下次載入時都會從中斷處約十秒之內恢復。主動停止的執行，無論是透過指令還是停滯監看程式，都保持停止狀態。`false`：執行從頭重新開始 | 伺服器上的長時間執行；小規模執行即使沒有它也能輕鬆重啟 |
| `pregenChunksInFlight` | 執行一次向遊戲請求多少個區塊。更多會讓生成執行緒更忙碌，而讓伺服器對被固定圍觀的人回應更慢                                                                                                                                                                                | 在空伺服器上調高，在有人遊玩的伺服器上調低             |

### 向玩家顯示什麼

*預先生成*

| 鍵                                                             | 作用                                                                                                                                                                                                                                                                                                                                                                                                  | 設定它的原因                                                                                             |
| -------------------------------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | -------------------------------------------------------------------------------------------------------- |
| `pregenRunningSays`, `pregenFinishedSays`, `pregenStoppedSays` | 各階段的訊息。第一條可以包含表示百分比的 `%d`，其後可以包含表示維度名稱的 `%s`，或用 `%1$d` 和 `%2$s` 以任意順序放置它們。保持預設值時，它們會使用每位玩家各自的語言                                                                                                                                                                                                                                  | 以資源包自己的口吻改寫，在生成多個維度時寫出維度名稱，或將其靜音                                         |
| `pregenSpectatingSays`                                         | 生成地形期間螢幕中央的固定提示行。保持預設值時，它會使用每位玩家各自的語言；留空則不顯示任何內容                                                                                                                                                                                                                                                                                                      | 請保持在約三十五個字元以內，否則小視窗會將其截斷                                                         |
| `pregenLogo`                                                   | 預先生成完成時標誌所在的位置：`left`, `center` 或 `right`，位於螢幕中央文字之上，顯示幾秒鐘，然後隨霧一同淡出                                                                                                                                                                                                                                                                                         | 它總會顯示；未知的詞會被當作 `center`                                                                    |
| `welcomeSays`                                                  | 綠色的問候語，每次登入以及預先生成之後都會顯示。單獨的一項是適用於所有地方的那一行；`dimension=message` 形式的項目會為該維度覆寫它，並向每個抵達該維度的人問候，例如 `"minecraft:the_nether=Welcome to the Nether!"`。維度也可以寫成 1.12.2 的 `0`, `-1` 或 `1`，在地形生成期間抵達的人不會收到問候。`=` 之後的空訊息會讓該維度靜音；空清單則不顯示任何內容。保持預設值時，它會使用每位玩家各自的語言 | 用一條單獨的行寫出你資源包的名稱；再新增各維度的行，為每個世界設定主題。請將每行保持在約三十五個字元以內 |
| `saysCard`                                                     | `true`：將這個模組發出的各行文字，即歡迎語、中途加入的玩家收到的地形生成提示、執行的結束（執行進度仍顯示在動作列上），以及威脅提示行，以卡片形式顯示在右下角，而不是顯示在聊天中。卡片滑入，停留八秒後淡出，即使開啟了介面也會顯示在其上方。`false`：這些文字改走聊天                                                                                                                                 | 當聊天欄很忙，或這些文字應當讀起來像是世界的一部分而不是閒聊時，可將其開啟                               |
| `saysIcon`                                                     | 繪製在卡片上的物品，例如 `minecraft:compass`。留空則不繪製                                                                                                                                                                                                                                                                                                                                            | 為卡片配上資源包的標誌                                                                                   |
| `saysColor`                                                    | 卡片的背景顏色，十六進位，例如 `1E2630`。留空則使用深石板色                                                                                                                                                                                                                                                                                                                                           | 與資源包的配色相配                                                                                       |
| `saysImage`                                                    | 來自資源包用戶端資源的 PNG，例如 `rubyworld:textures/gui/card.png`，拉伸後鋪滿卡片作為背景，繪製在顏色之上。留空則不繪製                                                                                                                                                                                                                                                                              | 為卡片配上一塊繪製的面板；圖片請保持寬而矮，它會被拉伸到文字所需的大小                                   |
| `saysBackground`                                               | `true`：繪製卡片的面板、邊框和顏色條，以及玩家被固定時螢幕中央歡迎語和提示後方的深色背景。`false`：只剩下文字（保留其陰影）以及 `saysImage`（若已設定）                                                                                                                                                                                                                                               | 讓文字漂浮在世界之上，或者讓繪製的 `saysImage` 獨立呈現                                                  |
| `saysFont`                                                     | 卡片文字所用的字型，以 `namespace:name` 命名，例如 `rubyworld:runes`。留空則使用 RDPL 字型 `resourcedatapackloader:rdpl`。它所指向的檔案在「卡片」一節中說明                                                                                                                                                                                                                                          | 為卡片配上資源包自己的字體                                                                               |
| `toasts`                                                       | 顯示遊戲的哪些彈出通知，即右上角的彈窗。`true` 顯示全部，`false` 全部不顯示；清單則只顯示其中列出的種類：`advancements`，`recipes` 表示已解鎖的配方，`tutorial` 表示操作指引提示，`system` 表示遊戲自己的通知，`other` 表示其餘各項未涵蓋的所有彈出通知，例如其他模組的。預設不顯示任何一種。玩家的用戶端會在加入時採用該值                                                                           | 當資源包用進度來引導玩家，而其餘提示只會礙事時，請保留 `["advancements"]`                                |
| `hiddenToasts`                                                 | 永不顯示的彈出通知，即使 `toasts` 已顯示其種類也一樣。系統彈出通知以其小寫 ID 命名，例如 `periodic_notification`；其他彈出通知則以完整類別名稱命名，包括其他模組的，例如 `net.minecraft.client.gui.components.toasts.TutorialToast`。伺服器會在每位玩家加入時傳送此清單。原版彈出通知的名稱列於本表之後。未知的系統 ID 會以錯誤記錄在 `logs/rdpl.log` 中，因此拼錯的地方會在那裡看到。                | 關閉資源包不需要的通知，例如定期通知                                                                     |

`hiddenToasts` 的原版彈出通知名稱。1.21.1 的系統 ID 有 `narrator_toggle`、`world_backup`、`pack_load_failure`、`world_access_failure`、`pack_copy_failure`、`file_drop_failure`、`periodic_notification`、`low_disk_space`、`chunk_load_failure`、`chunk_save_failure` 和 `unsecure_server_warning`。其他彈出通知為 `AdvancementToast`、`RecipeToast` 和 `TutorialToast`。

### 備份與地圖重置

*預先生成*

| 鍵                      | 作用                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                | 設定它的原因                                          |
| ----------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | ----------------------------------------------------- |
| `pregenBackup`          | 預先生成完成後，在玩家仍被固定時，`true`：將世界複製為一份原始備份。這樣生成只需付出一次代價：之後的重設，或使用同一資源包和種子碼的新世界，會還原這份副本而不是再次生成，這比預先生成兩次快得多。副本儲存在存檔之外，位於它旁邊的 `rdpl-pristine/<world>`，因此其他模組的備份不會將它一併清掃，它也不會出現在它們管理的資料夾中。若副本所對應的資源包與目前載入的不再一致，它會被丟棄，並根據手上的世界重新儲存，因此更換資源包絕不會重設成別人的地圖。`false`：不製作副本，重置或新世界會再次生成 | `false`                                               |
| `pregenBackupSays`      | 製作該副本期間向玩家顯示的螢幕中央提示行，其後附有百分比。留空則不顯示任何內容，副本會靜默製作                                                                                                                                                                                                                                                                                                                                                                                                      | `Pack requested world backup`                         |
| `resetSays`             | `/rdplserver reset` 或一輪回合結束將地圖復原期間，向玩家顯示的螢幕中央提示行。留空則靜默重設                                                                                                                                                                                                                                                                                                                                                                                                        | `Pack requested map reset`                            |
| `resetSendsTo`          | 重設時把玩家放在哪裡：`spawn`，形如 `x,y,z` 或 `x,z` 的座標（其中高度為海平面之上一格），或在任一者前加上 `dimension:` 以把他們送入另一個世界，維度可寫 id，也可寫 1.12.2 的 `0`, `-1` 或 `1`，重設就是靠它把所有人放進大廳，而不是放回競技場                                                                                                                                                                                                                                                       | `spawn`                                               |
| `resetRuns`             | 重設清除地圖之後執行的函數，以 `namespace:path` 命名。它負責重新建造競技場，因為用函數製作地圖的資源包只需再執行一次即可。留空則不執行任何內容                                                                                                                                                                                                                                                                                                                                                      | 空                                                    |
| `resetClearsEntities`   | `true`：移除所有不是玩家的實體。生物、掉落的物品和經驗值全部消失，這樣才能讓地圖恢復到起始狀態。`false`：實體保持在原處                                                                                                                                                                                                                                                                                                                                                                             | `true`                                                |
| `resetClearsScores`     | `true`：將資源包維護的每個目標重設為零，使新的比賽從零開始。隊伍本身會被保留。`false`：目標保留其分數                                                                                                                                                                                                                                                                                                                                                                                               | `true`                                                |
| `resetClearsInventory`  | `true`：清空每位玩家的物品欄，包括盔甲和副手，使一輪回合從地圖發放的物品開始，而不是從上一輪留下的物品開始。陣營的 `gives` 隨後立即再次發放。`false`：保留物品欄                                                                                                                                                                                                                                                                                                                                    | `false`                                               |
| `resetClearsExperience` | `true`：將每位玩家的經驗值重設為 0 級。`false`：保留經驗值                                                                                                                                                                                                                                                                                                                                                                                                                                          | `false`                                               |
| `resetClearsGates`      | 忘記每個隊伍的閘門解鎖與計數，使隊伍閘門重新回到鎖定狀態。只屬於單一玩家或整個世界的閘門不受影響。`false`：保留閘門。                                                                                                                                                                                                                                                                                                                                                                               | `false`                                               |
| `resetClearsCards`      | 忘記哪些每世界一次的卡片已經觸發，使它們能在下一輪再次觸發。`false`：卡片維持已用狀態。                                                                                                                                                                                                                                                                                                                                                                                                             | `false`                                               |
| `resetClearsData`       | 清空腳本保存的資料，包括世界、每位玩家與每個隊伍的資料，即 `data()`、`data(player)` 與 `teamData(name)` 所儲存的內容。`false`：保留資料。                                                                                                                                                                                                                                                                                                                                                           | `false`                                               |
| `resetClearsClaims`     | 釋放所有維度中已認領的區塊、錨點與排隊中的認領。`false`：保留認領。                                                                                                                                                                                                                                                                                                                                                                                                                                 | `false`                                               |
| `resetClearsOwnership`  | 忘記所有擁有者紀錄。請與 `resetClearsClaims` 一起使用，否則沒有擁有者的認領會指向無人。`false`：保留擁有者。                                                                                                                                                                                                                                                                                                                                                                                        | `false`                                               |
| `resetClearsEnderChest` | 清空每位玩家的終界箱。在重置期間離線的玩家，其背包、經驗與終界箱中被設為清除的部分，會在下次登入時清空，因此沒有人能保留上一輪留下的東西。`false`：保留終界箱。                                                                                                                                                                                                                                                                                                                                     | `false`                                               |
| `spawnChunkRadius`      | 距出生點多遠（以方塊計）的區塊無論是否有玩家在場都保持載入，取整到整個區塊：每個方向 `(blocks + 8) / 16`，因此預設的 `128` 保持 8。世界啟動時，在伺服器就緒之前，主世界會在此基礎上每個方向再多準備 4 個區塊的正方形範圍。`0` 表示既不準備也不保持任何區塊。RDPL 用自己的區塊票據來保持它們，因此在 1.21.1 上，只要此鍵生效，`spawnChunkRadius` 遊戲規則就不起作用                                                                                                                                  | 讓出生點的機器或農場持續運作，或用 `0` 關閉出生點區塊 |
| `spawnChunkRadii`       | 以 `dimension=blocks` 形式書寫的主世界半徑，如 `minecraft:overworld=64`，它會覆寫 `spawnChunkRadius`。只有主世界有出生點區塊，因此其他維度的項目不會改變任何東西                                                                                                                                                                                                                                                                                                                                    | 在依維度設定半徑的資源包中，設定出生區域的大小        |

---

[目錄](../../HOWTO.md#繁體中文) · [← 上一頁](06-the-world-2.md) · [下一頁 →](08-game-modes.md)
