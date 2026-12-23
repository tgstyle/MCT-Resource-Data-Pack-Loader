[目錄](../../HOWTO.md#繁體中文) · [← 上一頁](05-creatures-and-hazards-2.md) · [下一頁 →](06-the-world-2.md)

# 世界

## 世界範本

*世界*

`<namespace>/worldtemplates/*.json`

檔案路徑即為範本名稱，設定選項 `worldTemplate` 可以直接指定此名稱來選用它。

把世界的形態集中在一個檔案裡，讓資源包一次提供完整的世界。

```json
{
  "name": "Ruby World",
  "default": "void",
  "dimensions": [0],
  "settings": {
    "voidWorld": true,
    "flatBedrock": true,
    "blockBiomes": true
  },
  "structures": {
    "villages": false,
    "mineshafts": false,
    "strongholds": true
  },
  "roles": { "ocean": "mypack:ruby_ocean" }
}
```

```json
{
  "settings": {
    "pregenRuns": {
      "runs": "mypack:ruby_pregen_done",
      "scriptFile": "scripts/after_pregen.js",
      "args": { "announce": true }
    },
    "resetRuns": "mypack:ruby_reset"
  }
}
```

| 鍵           | 必填 | 值                                                 | 預設     | 作用                                                                                                                                                                                                                                                                                                                                                   |
| ------------ | ---- | -------------------------------------------------- | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `name`       | 否   | 字串                                               | 檔案名稱 | 顯示在日誌與報告中                                                                                                                                                                                                                                                                                                                                     |
| `default`    | 否   | 生態域名稱或 `void`                                | `void`   | 填補被封鎖移除之生態域的內容                                                                                                                                                                                                                                                                                                                           |
| `roles`      | 否   | 角色對應生態域的物件                               | 無       | 擔任特定角色的生態域，例如海洋或河流                                                                                                                                                                                                                                                                                                                   |
| `structures` | 否   | [結構名稱](11-reference.md#值清單)對應布林值的物件 | 無       | 值為 `true` 或 `false` 的原版結構                                                                                                                                                                                                                                                                                                                      |
| `settings`   | 否   | 物件                                               | 無       | 範本為本模組所設定的設定，例如 `oreWhitelist` 或 `pregenOnNewWorld`。`pregenRuns` 在預生成完成時執行，`resetRuns` 在重設時執行。兩者都接受函式 ID，或含有 `runs`、`script` 或 `scriptFile`、`args` 與 `include` 的物件，皆為選填。先執行函式，再依[任何定義中的腳本](09-control-1.md#任何定義中的腳本)執行腳本；腳本失敗時會記入日誌，且不改變任何內容 |
| `dimensions` | 否   | 清單，內容為 id 或名稱                             | 所有維度 | 依 id 或資源包維度檔案的 `namespace:name` 指定適用的維度                                                                                                                                                                                                                                                                                               |
| `gameRules`  | 否   | 物件，鍵為維度 id、值為規則                        | 無       | 每個維度 id 的遊戲規則，寫法與 [遊戲規則](#遊戲規則) 相同，放在 `gamerules` 檔案之下。只有範本的 `dimensions` 清單涵蓋的維度才會計入                                                                                                                                                                                                                   |

只放在 `settings` 中的設定只存在於那裡，設定檔沒有它的鍵。頂層中不在表內的鍵，以及 `settings` 中不是設定的名稱，都會以警告記錄，而且會對資源包附帶的每個範本檢查，不只是目前啟用的範本，因此拼寫錯誤會立即顯現。當 `control` 群組為 `global` 或 `off` 時，記錄會說明目前啟用範本的設定不會為它讀取。

目前啟用哪個範本，由設定選項 `worldTemplate` 決定。保持 `auto` 時，由提供範本的最高優先順序資源包勝出，其順序與其他所有內容相同。在該選項指定範本，則直接選用它。

## 遊戲規則

*世界*

`<namespace>/gamerules/*.json`

檔案名稱由你決定，只會讀取資料夾，多個檔案會疊加。

```json
{
  "0": {
    "doWeatherCycle": "false",
    "keepInventory": "true",
    "randomTickSpeed": "3"
  },
  "-1": {
    "doMobSpawning": "true"
  }
}
```

每個鍵是規則所屬世界的 id：`0` 為主世界，`-1` 為地獄，`1` 為終界，其他則是模組為自己的維度所用的 id。值為字串，與 `/gamerule` 指令相同，因此寫成 `"false"` 而不是 `false`。這些規則會套用到新世界。維度檔案則改以 `gameRules` 區段攜帶相同的規則，且只會套用於該世界。在遊戲中由管理員的 `/gamerule` 或其他模組更改的規則會隨世界儲存，重新啟動後仍優先於資源包的值；把它改回資源包的值即可捨棄儲存的變更。世界範本的 `gameRules` 位於這些檔案之下，維度檔案的 `gameRules` 則位於其上。環境的 `rules.gameRules` 在環境開啟期間會疊加在上述所有規則之上；管理員的 `/gamerule` 變更則優先於所有資源包的值，並在環境切換時保留，即使改回資源包的值也一樣，直到資源包不再於該維度上疊加該規則為止。

## 生態域

*世界*

`<namespace>/biomes/*.json`

檔案路徑即為生態域的登錄名稱，因此 `mypack/biomes/ruby_forest.json` 會登錄 `mypack:ruby_forest`。`name` 只是顯示給玩家看的名稱。

一次列出所有鍵。實際的檔案只需寫入用得到的鍵。

```json
{
  "name": "Ruby Forest",
  "id": 200,
  "types": ["FOREST", "DENSE", "WET"],
  "temperature": 0.7,
  "rainfall": 0.8,
  "rain": true,
  "snow": false,
  "baseHeight": 0.15,
  "heightVariation": 0.25,
  "topBlock": "mypack:ruby_grass",
  "fillerBlock": "minecraft:dirt",
  "stoneBlock": "mypack:ruby_stone",
  "baseBiome": "minecraft:forest",
  "waterColor": "8040A0",
  "grassColor": "6BA33C",
  "foliageColor": "4E8B2A",
  "snowColor": "E8F0FF",
  "decoration": {
    "trees": 10,
    "extratreechance": 10,
    "flowers": 4,
    "grass": 5,
    "deadbush": 0,
    "mushrooms": 1,
    "bigmushrooms": 0,
    "reeds": 10,
    "cacti": 0,
    "sand": 3,
    "gravel": 1,
    "clay": 1,
    "waterlily": 0,
    "falls": 1
  },
  "spawns": [
    { "entity": "minecraft:sheep", "type": "creature", "weight": 12, "min": 2, "max": 4 }
  ],
  "keepDefaultSpawns": false,
  "spawnChance": 0.1,
  "spawnRates": { "surfaceDay": 0.0, "surfaceNight": 0.5, "undergroundDay": 2.0, "undergroundNight": 2.0 },
  "placement": {
    "climate": "warm",
    "weight": 8,
    "villages": true,
    "villageSpawn": true,
    "strongholds": false,
    "playerSpawn": true
  },
  "villageType": "oak",
  "minHeight": 100,
  "maxHeight": 156,
  "replaces": ["minecraft:plains", "minecraft:forest"],
  "skyStone": "minecraft:end_stone",
  "skyIslands": 0.2,
  "skyThickness": 2.0,
  "craters": { "chance": 0.1, "minRadius": 8, "maxRadius": 16, "depth": 6 },
  "requires": ["mypack"]
}
```

### 該生態域

*生態域*

| 鍵          | 必填 | 值                                   | 預設     | 作用                                                                                                                                                         |
| ----------- | ---- | ------------------------------------ | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `name`      | 否   | 字串                                 | 檔案名稱 | 顯示給玩家的名稱                                                                                                                                             |
| `id`        | 否   | 整數                                 | 自動指派 | 固定的生態域 id。只有需要它保持穩定時才設定                                                                                                                  |
| `inherits`  | 否   | 檔案名稱（`ns:path` 或 `path`）      | 無       | 從另一個生物群系檔案開始，再覆寫不同之處。原版生物群系請改用 `baseBiome`                                                                                     |
| `types`     | 否   | 清單，內容為字典類型                 | 推測     | 以這些類型登錄生態域，例如 `FOREST`、`COLD`、`WET` 或 `NETHER`，讓其他模組能找到它。省略時，Forge 會依生態域的樹木數量、高度、溫度、降雨量與地面方塊盡量推測 |
| `baseBiome` | 否   | 生態域名稱                           | 無       | 要複製設定的既有生態域                                                                                                                                       |
| `requires`  | 否   | 清單，內容為模組 id 或資源包命名空間 | 無       | 除非全部都存在，否則會跳過此檔案                                                                                                                             |

### 氣候

*生態域*

| 鍵            | 必填 | 值             | 預設    | 作用                                                  |
| ------------- | ---- | -------------- | ------- | ----------------------------------------------------- |
| `temperature` | 否   | 浮點數         | `0.5`   | 低於 0.15 會下雪，高於 1.0 則如沙漠般炎熱             |
| `rainfall`    | 否   | 浮點數，0 到 1 | `0.5`   | 潮濕程度                                              |
| `rain`        | 否   | 布林值         | `true`  | 是否會出現天氣：`true` 會，`false` 則此處永遠沒有天氣 |
| `snow`        | 否   | 布林值         | `false` | `true`：降雨時以雪的形式落下。`false`：不會           |

### 地面與顏色

*生態域*

| 鍵                | 必填 | 值           | 預設       | 作用                                     |
| ----------------- | ---- | ------------ | ---------- | ---------------------------------------- |
| `baseHeight`      | 否   | 浮點數       | `0.1`      | 地形高度。海平面為 0，平原為 0.125       |
| `heightVariation` | 否   | 浮點數       | `0.2`      | 起伏程度                                 |
| `topBlock`        | 否   | 方塊名稱     | 草方塊     | 表面方塊                                 |
| `fillerBlock`     | 否   | 方塊名稱     | 泥土       | 表面正下方的方塊                         |
| `stoneBlock`      | 否   | 方塊名稱     | 石頭       | 地面的主體                               |
| `waterColor`      | 否   | 十六進位顏色 | `FFFFFF`   | 水的色調                                 |
| `grassColor`      | 否   | 十六進位顏色 | 依氣候     | 草的色調，取代由溫度與降雨量得出的顏色   |
| `foliageColor`    | 否   | 十六進位顏色 | 依氣候     | 樹葉的色調，作法相同                     |
| `snowColor`       | 否   | 十六進位顏色 | 維度的設定 | 地面積雪的色調，優先於維度的 `snowColor` |

### 裝飾與生成

*生態域*

| 鍵                  | 必填 | 值                                                                                     | 預設     | 作用                                                                                                                                                                                                                                                                                                 |
| ------------------- | ---- | -------------------------------------------------------------------------------------- | -------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `decoration`        | 否   | 物件                                                                                   | 原版數量 | 每個區塊的數量。可讀取的名稱有 `trees`、`flowers`、`grass`、`deadbush`、`mushrooms`、`bigmushrooms`、`reeds`、`cacti`、`sand`、`gravel`、`clay` 與 `waterlily`，另外還有 `falls`（大於零表示會生成湖泊與泉水），以及 `extratreechance`（多生成一棵樹的百分比機率）。其他任何名稱都會記錄到日誌並忽略 |
| `spawns`            | 否   | 清單，內容為物件                                                                       | 原版清單 | 見下文                                                                                                                                                                                                                                                                                               |
| `keepDefaultSpawns` | 否   | 布林值                                                                                 | `false`  | `true`：在你的清單之外保留原版的清單。`false`：只使用你的清單                                                                                                                                                                                                                                        |
| `spawnChance`       | 否   | 浮點數，小於 1                                                                         | `0.1`    | 土地初次生成時，再放置另一群生物的機率。只要成功，遊戲就會持續擲骰，因此 1 永遠不會停止，會一直填到世界沒有空間為止。大於或等於 0.99 的值會被拒絕，改用 0.99                                                                                                                                         |
| `spawnRates`        | 否   | 物件，將 `surfaceDay`、`surfaceNight`、`undergroundDay`、`undergroundNight` 對應到倍率 | 無       | 此處敵對生物的生成頻率，取代全域設定。見下文                                                                                                                                                                                                                                                         |

生成項目包含 `entity`（必填）、`type`（`creature`，為[生物類型](11-reference.md#值清單)之一）、`weight`（`10`）、`min`（`1`）與 `max`（`min`）。

`spawnRates` 只針對敵對生物，不涉及其他任何東西。它只接受四個鍵，沒有其他鍵：`surfaceDay` 與 `surfaceNight` 用於看得見天空的地方，`undergroundDay` 與 `undergroundNight` 用於看不見天空的地方。每個值都是敵對生物允許出現頻率的倍率，`1` 為一般頻率，`0` 完全阻止生成，小於 1 會減少部分嘗試，大於 1 則放行遊戲原本會拒絕的嘗試，因此 `2` 表示兩倍。省略某個鍵，表示該生態域不做決定，改用該時間與地點的全域設定。此處寫入的其他任何內容都不是鍵，會被忽略，因此以生物類型命名的頻率完全不會有作用。

### 編輯既有的生態域

*生態域*

以已註冊生態域命名的生態域檔案，例如 `minecraft/biomes/plains.json` 對應 `minecraft:plains`，不會定義新的生態域，而是改變既有的生態域。任何已註冊的生態域都可以編輯，包括其他模組的。以 `minecraft` 或已載入模組中未註冊的生態域命名的檔案，會寫入日誌並忽略。

```json
{
  "spawns": [
    { "entity": "minecraft:ghast", "type": "monster", "weight": 5, "min": 1, "max": 2 }
  ],
  "decoration": { "trees": 0 }
}
```

| 鍵           | 必填 | 值       | 預設值   | 作用                                                                                                                                                          |
| ------------ | ---- | -------- | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `spawns`     | 否   | 物件清單 | 無       | 加入生態域生成清單的項目。生態域原有的生成內容保留，`keepDefaultSpawns` 在此沒有作用                                                                          |
| `decoration` | 否   | 物件     | 維持原樣 | 設定它指定的每區塊數量，名稱與新生態域相同。未指定的數量保留原值。`pumpkins`、`desertwells`、`ice`、`fossils` 與 `rocks` 只用於新生態域，在此會寫入日誌並忽略 |

其他所有鍵都是給新生態域用的，在此會寫入日誌並忽略。

### 生成位置

*生態域*

| 鍵            | 必填 | 值                                       | 預設 | 作用                                                           |
| ------------- | ---- | ---------------------------------------- | ---- | -------------------------------------------------------------- |
| `placement`   | 否   | 物件                                     | 無   | 生成的位置。見下文                                             |
| `villageType` | 否   | `oak`、`sandstone`、`acacia` 或 `spruce` | 無   | 位於此處的村莊使用的建材。留空則使用橡木建造，與沒有此鍵時相同 |

`placement`：

| 鍵             | 必填 | 值     | 預設    | 作用                                            |
| -------------- | ---- | ------ | ------- | ----------------------------------------------- |
| `climate`      | 否   | 字串   | 無      | 它所加入的原版氣候群組                          |
| `weight`       | 否   | 整數   | `10`    | 與相鄰生態域相比被選中的頻率                    |
| `villages`     | 否   | 布林值 | `false` | `true`：可以生成村莊。`false`：不生成村莊       |
| `villageSpawn` | 否   | 布林值 | `true`  | `true`：村民可以在其中生成。`false`：不會       |
| `strongholds`  | 否   | 布林值 | `false` | `true`：可以生成要塞。`false`：不生成要塞       |
| `playerSpawn`  | 否   | 布林值 | `false` | `true`：世界出生點可以設在這裡。`false`：不可以 |

### 高度帶與空島

*生態域*

| 鍵             | 必填 | 值                     | 預設       | 作用                                                                                                                                                                                                                    |
| -------------- | ---- | ---------------------- | ---------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `minHeight`    | 否   | 整數                   | 無         | 此生態域作為 3D 生態域接管的最低 y 值。設定任一高度，就會把生態域變成一個高度帶：帶外的直行保有自己的生態域，帶內世界中每個 4 乘 4 乘 4 的單元都會回報此生態域。僅限 Rubic 世界，且在造陸時套用，因此既有的土地保持原狀 |
| `maxHeight`    | 否   | 整數                   | 無         | 該高度帶的最高 y 值                                                                                                                                                                                                     |
| `replaces`     | 否   | 清單，內容為生態域名稱 | 所有生態域 | 把高度帶限制在其自身生態域在此列出的直行，因此高山帶可以只覆蓋山地，不影響其他地方                                                                                                                                      |
| `skyStone`     | 否   | 方塊名稱               | 世界設定   | 此生態域適用處，空島表面之下所用的方塊。在高度帶上，`topBlock` 與 `fillerBlock` 會用它塗出島嶼表面，因此高度帶是讓一段天空擁有自己島嶼的方法                                                                            |
| `skyIslands`   | 否   | 浮點數，`-1` 到 `1`    | 世界設定   | 此生態域適用處的島嶼門檻。越低則聚集越多陸地                                                                                                                                                                            |
| `skyThickness` | 否   | 浮點數，`0` 到 `8`     | 世界設定   | 此生態域適用處島嶼的堅實程度                                                                                                                                                                                            |

### 隕石坑

*生態域*

```json
{
  "craters": { "chance": 0.1, "minRadius": 8, "maxRadius": 16, "depth": 6 }
}
```

`craters` 物件會在該生態域所在之處的地面壓出圓形的坑，就像月球布滿隕石坑一樣。沒有它，該生態域就沒有隕石坑。隕石坑是地形首次生成時的一部分，依據世界種子放置，已經存在的地形維持原樣。隕石坑要麼完整，要麼不存在，絕不會被區塊邊界截斷：村莊附近是否形成隕石坑，在其任一區塊首次生成時就已決定，並儲存在存檔裡，因此之後的每個區塊都與之一致，重新啟動後也一樣。它們在該生態域出現的每個維度中都有效，無論是主世界、地獄、終界還是平坦世界，也無論是資源包自有的維度還是原版維度，而且不需要其他模組。

隕石坑中心所在的生態域決定它是否形成以及有多大，所以靠近生態域邊緣的隕石坑會稍微伸進相鄰的生態域。坑從地面向下挖，中心最深，向邊緣陡峭地升起，隨後地形自身的地表處理會從坑底上方走過。當該處理像主世界那樣鋪設生態域的地面時，由該生態域的 `topBlock` 和 `fillerBlock` 覆蓋坑底；地獄、終界和平坦維度不鋪設地面，所以那裡的坑底就是下面的石頭或地層。在水下或熔岩中，坑會被該液體填滿。隕石坑絕不會挖穿一列中最後一個固體方塊。

隕石坑絕不會出現在村莊、其道路、城市街道和鐵路連接（包括尚待鋪設的）或[結構地圖](07-generating-the-world.md#結構地圖)周圍 12 格以內，這樣它們就能立在為其規劃的地面上。這適用於原版、Biomes O' Plenty 和 Realistic Terrain Generation 生成器的村莊。

| 鍵          | 必填 | 值                 | 預設  | 作用                                                               |
| ----------- | ---- | ------------------ | ----- | ------------------------------------------------------------------ |
| `chance`    | 否   | 浮點數，`0` 到 `1` | `0.1` | 每個區塊包含隕石坑中心的可能性。`0` 會關閉隕石坑                   |
| `minRadius` | 否   | 整數，`2` 到 `64`  | `8`   | 隕石坑的最小半徑，單位為方塊                                       |
| `maxRadius` | 否   | 整數，`2` 到 `64`  | `16`  | 最大半徑，絕不低於 `minRadius`。每個隕石坑在兩者之間均勻地選取半徑 |
| `depth`     | 否   | 整數，`1` 到 `32`  | `6`   | 坑中心有多少個方塊深。越靠近邊緣越淺                               |

### 隨高度變化的溫度

*生態域*

**隨高度變化的溫度。** 生態域越高越冷，這讓山頂積雪，並在某條線以上不再下雨。三個 `terrain` 鍵可以移動這條曲線，這在 Rubic 世界很重要，因為那裡的地面可能遠高於或遠低於遊戲預設的高度。預設值就是遊戲原本的行為，因此資源包若不去動它們，就不會有任何改變。

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "biomeTemperatureCenterY": 64,
    "biomeTemperatureHeightFactor": -0.001667,
    "biomeTemperatureScaleMaxY": 256
  }
}
```

| 鍵                             | 值     | 預設        | 作用                                                                                                           |
| ------------------------------ | ------ | ----------- | -------------------------------------------------------------------------------------------------------------- |
| `biomeTemperatureCenterY`      | 整數   | `64`        | 曲線的高度基準。等於或低於此高度時，生態域直接回報自己的 `temperature`                                         |
| `biomeTemperatureHeightFactor` | 浮點數 | `-0.001667` | 在該高度以上每增加一格方塊，溫度的變化量，即遊戲本身每 30 格方塊 0.05 的比率。負值使溫度隨海拔降低，正值則升高 |
| `biomeTemperatureScaleMaxY`    | 整數   | `256`       | 曲線停止的高度，因此比遊戲本身更高的世界不會一路降溫到頂端                                                     |

## 維度

*世界*

`<namespace>/dimensions/*.json`

檔案路徑為維度的 `suffix` 命名，其預設為 `DIM_<name>`。維度本身是依其 `id` 找到的，所以其他所有地方引用的都是這個數字。

一次列出所有鍵。實際的檔案只需寫入用得到的鍵。

```json
{
  "id": 12,
  "suffix": "DIM_ruby",
  "keepLoaded": false,
  "requires": ["mypack"],
  "terrain": {
    "type": "overworld",
    "generatorOptions": "",
    "structures": false
  },
  "biomes": {
    "source": "single",
    "biome": "mypack:ruby_forest",
    "biomeList": ["minecraft:plains", "minecraft:forest", "mypack:ruby_forest"]
  },
  "sky": {
    "hasSkyLight": true,
    "surfaceWorld": true,
    "respawn": true,
    "respawnDimension": 0,
    "spawning": true,
    "nether": false,
    "beds": true,
    "waterVaporizes": false,
    "cloudHeight": 160,
    "cloudColor": "5B3E6A",
    "groundLevel": 63,
    "movementFactor": 4.0,
    "fogColor": "20102A",
    "showFog": false,
    "skyColor": "3B1E4A",
    "fixedTime": 18000,
    "sunriseColors": true,
    "ambientLight": 0.1,
    "starBrightness": 0.8,
    "renderSky": true,
    "renderClouds": true,
    "renderWeather": true,
    "sun": { "texture": "mypack:textures/environment/red_sun.png", "size": 18 },
    "moon": { "texture": "mypack:textures/environment/pink_moon_phases.png", "size": 20 },
    "bodies": [
      { "texture": "mypack:textures/environment/twin_moon.png", "size": 12, "angle": 150, "tilt": 20, "body": "ash" },
      { "texture": "mypack:textures/environment/home.png", "size": 6, "angle": 20, "tilt": 40, "followsTime": false }
    ],
    "stars": { "count": 6000, "size": 0.12 },
    "cloudSpeed": 2.0,
    "cloudLayers": [
      { "height": 140, "speed": 1.0, "color": "#FFFFFF" },
      { "height": 220, "speed": -3.0, "color": "#C0A0FF" }
    ],
    "fogDensity": 0.4,
    "fogGroundWeight": 0.6,
    "lightSkyColor": "#FFD8A0",
    "lightBlockColor": "#A0C0FF",
    "skyFactor": 0.7,
    "sunBrightness": 0.5,
    "moonBrightness": 0.3,
    "heat": { "strength": 0.1, "minTemperature": 1.5, "dayOnly": true, "mode": "world", "startDistance": 32 }
  },
  "physics": { "gravity": 0.4, "fallDamage": 0.5, "arrowGravity": 0.3 },
  "darkDamage": { "damage": 2.0, "interval": 100, "brightness": 0.05 },
  "time": { "dayLength": 36000 },
  "weather": {
    "precipitation": true,
    "lightning": true,
    "snow": false,
    "freeze": false,
    "alwaysRain": false,
    "cycle": { "rainTicks": [1000, 4600], "clearTicks": [1000, 3000], "maxStrength": 0.6, "thunderTicks": [3600, 15600], "calmTicks": [12000, 60000], "thunderStrength": 1.0 },
    "rain": { "particle": "droplet", "sound": "minecraft:weather.rain", "volume": 0.2, "interval": 3, "color": "#88AAFF", "colorMode": "solid", "snowColor": "#FFFFFF", "angle": 30, "heading": 90, "splashUpward": false },
    "wind": { "gust": 15, "every": [200, 600], "swing": 30 }
  },
  "ambience": { "music": "mypack:music.ruby", "musicDelay": [1200, 3600], "loopSound": "mypack:ambient.ruby_wind", "ambientSound": "minecraft:ambient.cave", "soundChance": 0.0111, "particle": "reddust", "particleChance": 0.00625, "particleColor": "#FF4060" },
  "gameRules": { "doMobSpawning": "false" }
}
```

### 頂層

*維度*

| 鍵           | 必填 | 值                                   | 預設         | 作用                                                |
| ------------ | ---- | ------------------------------------ | ------------ | --------------------------------------------------- |
| `id`         | 是   | 整數                                 |              | 維度 id。不可與其他模組衝突                         |
| `suffix`     | 否   | 字串                                 | `DIM_<name>` | 存檔資料夾                                          |
| `inherits`   | 否   | 檔案名稱（`ns:path` 或 `path`）      | 無           | 從另一個維度檔案開始，再覆寫不同之處                |
| `keepLoaded` | 否   | 布林值                               | `false`      | `true`：無人在其中時仍保持載入。`false`：不保持載入 |
| `gameRules`  | 否   | 物件                                 | 無           | 只在此處適用的規則                                  |
| `darkDamage` | 否   | 物件                                 | 無           | 傷害站在暗處的玩家。見[黑暗傷害](#黑暗傷害)         |
| `skyEvents`  | no   | array of objects                     | none         | 墜落的流星與隕石。參見 [天空事件](#天空事件)        |
| `requires`   | 否   | 清單，內容為模組 id 或資源包命名空間 | 無           | 除非全部都存在，否則會跳過此檔案                    |

### 既有維度

*維度*

```json
{
  "id": 0,
  "sky": { "moon": { "texture": "mypack:textures/environment/pink_moon_phases.png" } },
  "weather": { "alwaysRain": true }
}
```

`id` 為已存在之維度的檔案，例如主世界的 `0`、地獄的 `-1`、終界的 `1`，或其他模組登錄的維度，會修改該維度而不是新增維度。檔案寫入的每個鍵都會套用在該維度上，省略的每個鍵則保留該維度自己的行為，因此其層級資料與區塊維持原樣，既有存檔也能繼續載入。

載入 Galacticraft 時，它及其附加模組加入地圖的行星與衛星也算作既有，儘管 Galacticraft 只在世界啟動時才登錄它們，所以 `-28` 會改變月球。太空站的維度類型只會改變該類型的每個太空站，不影響其他站點：`-27` 涵蓋主世界的太空站，保持載入的太空站則是 `-26`，需要自己的檔案。單一太空站自己的 id 是依世界分配的，因此無法指定，而太空站類型檔案中的 `keepLoaded` 不會有任何作用。

`terrain.type` 會替換生成器，因此之後生成的區塊都來自它，`generatorOptions` 與 `structures` 也隨之套用（對 `overworld` 而言，`generatorOptions` 是 [generatorOptions 的鍵](09-control-2.md#generatoroptions-的鍵)的 JSON 物件；超平坦預設組合維持自己的格式）；沒有 `terrain.type` 時，這兩者會被略過，日誌會說明。`biomes` 區段會改變之後生成的區塊的生態域。`suffix` 會被忽略，因為存檔資料夾仍是該維度自己的。摘要的 `dimensions.existing` 行會列出以此方式套用的每個檔案。

只設定 `texture` 的 `sun` 或 `moon`，會替換該維度原本天空中的圖片，月亮則保留其月相。將 `bodies`、`stars`、`sun.size`、`moon.size` 或 `moon.phases` 設為 `false`，會把整個天空換成 [RDPL 自己的天空](#天空渲染器)。

### `terrain` 區段

*維度*

```json
{
  "id": 14,
  "terrain": {
    "type": "cave",
    "fillBlock": "minecraft:stone",
    "seaLevel": 32,
    "seaFluid": "minecraft:water",
    "waterLakeChance": 10,
    "lavaLakeChance": 10,
    "dungeonAttempts": 8,
    "structures": true
  },
  "biomes": { "source": "single", "biome": "mypack:deep_caves" },
  "sky": {
    "hasSkyLight": false,
    "surfaceWorld": false,
    "renderSky": false,
    "renderClouds": false,
    "renderWeather": false
  },
  "weather": { "precipitation": false }
}
```

| 鍵                 | 必填 | 值                                                   | 預設              | 作用                                                                                                         |
| ------------------ | ---- | ---------------------------------------------------- | ----------------- | ------------------------------------------------------------------------------------------------------------ |
| `type`             | 否   | `overworld`、`flat`、`void`、`nether`、`end`、`cave` | `overworld`       | 由哪個生成器建造                                                                                             |
| `generatorOptions` | 否   | 字串                                                 | 無                | 生成器字串：`overworld` 為[這些鍵](09-control-2.md#generatoroptions-的鍵)的 JSON，`flat` 則為超平坦預設組合  |
| `structures`       | 否   | 布林值                                               | `true`            | 原版結構是否生成：`true` 會生成，`false` 不生成                                                              |
| `fillBlock`        | 否   | 方塊 ID                                              | `minecraft:stone` | 對於 `cave`，即組成世界的岩石。原版礦石只替換石頭，換成其他方塊就不會生成礦石                                |
| `seaLevel`         | 否   | 整數，0 到 255                                       | `32`              | 對於 `cave`，低於此高度的每一處空隙都是海。`0` 則不留海                                                      |
| `seaFluid`         | 否   | 流體 ID                                              | `minecraft:water` | 對於 `cave`，海所用的流體                                                                                    |
| `waterLakeChance`  | 否   | 整數，0 或以上                                       | `0`               | 僅適用於 `cave`：每個區塊出現水湖的機率。`10` 表示十分之一，`1` 表示每個區塊都會出現，`0` 表示不產生         |
| `lavaLakeChance`   | 否   | 整數，0 或以上                                       | `0`               | 僅適用於 `cave`，同樣是岩漿湖的機率。是單純的每 N 個區塊一次，與 `generatorOptions` 的 `lavaLakeChance` 不同 |
| `dungeonAttempts`  | no   | int, 0 or more                                       | `0`               | 對 `cave` 而言，每個區塊嘗試生成原版地牢的次數。大多數嘗試找不到空間因而不生成任何東西；主世界會嘗試 `8` 次  |

`cave` 會建造一個封閉的世界，高 256 格：基岩封住地面與頂部，兩層的厚度各自隨機，為一到五格；兩者之間全是 `fillBlock`，並由 RDPL 自己的洞穴與隧道開鑿出空間。`generatorOptions` 對它無效。`structures` 設為 `true` 時，礦坑會穿過岩層。

湖泊與地牢會在生態域自身的裝飾之前放置，而世界範本的 `waterlakes`、`lavalakes` 與 `dungeons` [結構設定](#世界範本) 仍可將它們關閉。鐘乳石與石筍不需要地形鍵：兩個 `spire` [世界生成項目](07-generating-the-world.md#世界生成項目)，其 `dimensions` 指向該洞穴，一個設為 `"snap": "ceiling"` 與 `"hanging": true`，另一個設為 `"snap": "floor"`，兩者都帶 `"replace": ["minecraft:air"]`，並以 `attempts` 作為每個區塊的數量，如 [滴石範例](06-the-world-2.md#洞穴區域) 所示。

### `biomes` 區段

*維度*

| 鍵          | 必填             | 值                          | 預設               | 作用                                                                                                                                    |
| ----------- | ---------------- | --------------------------- | ------------------ | --------------------------------------------------------------------------------------------------------------------------------------- |
| `source`    | 否               | `inherit`、`single`、`list` | `inherit`          | `inherit` 使用一般的生態域地圖，`single` 在各處使用同一個生態域，`list` 則像一般生態域地圖那樣，把 `biomeList` 中的生態域分佈到整個維度 |
| `biome`     | 當為 `single` 時 | 生態域名稱                  | `minecraft:plains` | 是哪個生態域                                                                                                                            |
| `biomeList` | 當為 `list` 時   | 清單，內容為生態域名稱      | 無                 | `list` 唯一使用的生態域，其區域的大小與多樣性與一般地圖相當                                                                             |

### `sky` 區段

*維度*

| 鍵                 | 必填 | 值                      | 預設    | 作用                                                                                                                                                                        |
| ------------------ | ---- | ----------------------- | ------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `hasSkyLight`      | 否   | 布林值                  | `true`  | 日光是否能照入：`true` 能，`false` 不能                                                                                                                                     |
| `surfaceWorld`     | 否   | 布林值                  | `true`  | 地圖與指南針是否如主世界般運作：`true` 會，`false` 不會                                                                                                                     |
| `respawn`          | 否   | 布林值                  | `true`  | 玩家是否在此重生：`true` 會，`false` 不會                                                                                                                                   |
| `respawnDimension` | 否   | 整數                    | 無      | 改為在哪裡重生                                                                                                                                                              |
| `spawning`         | 否   | 布林值                  | `true`  | `true`：生物生成。`false`：不生成                                                                                                                                           |
| `nether`           | 否   | 布林值                  | `false` | `true`：在傳送門與天花板方面視為地獄。`false`：不視為地獄                                                                                                                   |
| `beds`             | 否   | 布林值                  | `true`  | `true`：床照常運作。`false`：床會爆炸                                                                                                                                       |
| `waterVaporizes`   | 否   | 布林值                  | `false` | `true`：放置的水會蒸發：水桶與發射器產生蒸氣而不是水，破壞或融化的冰不留下任何東西，熔岩的流動方式與地獄相同。世界中既有的水或由地形產生的水則保留。`false`：放置的水仍是水 |
| `cloudHeight`      | 否   | 整數                    | `128`   | 雲所在的高度                                                                                                                                                                |
| `cloudColor`       | 否   | 十六進位顏色            | 無      | 雲的色調                                                                                                                                                                    |
| `cloudSpeed`       | 否   | 浮點數                  | `1.0`   | 雲飄移的速度。`0` 使其靜止，負值則反向                                                                                                                                      |
| `cloudLayers`      | 否   | 清單，內容為物件        | 無      | 多個雲層。見[霧、光照、雲與熱浪](#霧光照雲與熱浪)                                                                                                                           |
| `groundLevel`      | 否   | 整數                    | `63`    | 海平面，用於地平線與出生點搜尋                                                                                                                                              |
| `movementFactor`   | 否   | 浮點數                  | `1.0`   | 與主世界的距離比例。地獄使用 8                                                                                                                                              |
| `fogColor`         | 否   | 十六進位顏色或 `sample` | 無      | 正午的霧色調。夜間會像原版的霧一樣變暗。`sample` 會把天空與玩家周圍的地面混合                                                                                               |
| `showFog`          | 否   | 布林值                  | `false` | `true`：濃霧，如同在地獄。`false`：沒有濃霧                                                                                                                                 |
| `fogDensity`       | 否   | 浮點數，0 到 1          | `0.0`   | 霧的濃度。`0` 維持原版距離，`1` 會收縮到 8 格方塊                                                                                                                           |
| `fogGroundWeight`  | 否   | 浮點數，0 到 1          | `0.5`   | 搭配 `fogColor: sample` 時，地面相對於天空所占的比重                                                                                                                        |
| `skyColor`         | 否   | 十六進位顏色            | 無      | 正午的天空色調。夜間會變暗，雨天與雷雨時會像原版天空一樣變灰                                                                                                                |
| `fixedTime`        | 否   | 整數，刻                | 無      | 鎖定一天中的時間                                                                                                                                                            |
| `sunriseColors`    | 否   | 布林值                  | `true`  | 日出與日落是否染色：`true` 會，`false` 不會                                                                                                                                 |
| `ambientLight`     | 否   | 浮點數，0 到 1          | `0.0`   | 各處的最低光照                                                                                                                                                              |
| `darkness`         | 否   | 物件                    | 無      | 移除最低光照，讓沒有照明的地方變黑。見[真正的黑暗](#真正的黑暗)                                                                                                             |
| `nightVisionColor` | 否   | 十六進位色碼            | 無      | 玩家擁有夜視效果時，天空和霧取這種顏色，並隨效果消退而漸淡。僅在用戶端繪製                                                                                                  |
| `nightVisionFog`   | no   | boolean                 | `true`  | `true`：`nightVisionColor` 同時為霧與天空上色。`false`：只有天空會套用，霧則會像原版一樣在夜視下變亮。僅在客戶端繪製                                                        |
| `lightSkyColor`    | 否   | 十六進位顏色            | 無      | 方塊與生物上日光的色調                                                                                                                                                      |
| `lightBlockColor`  | 否   | 十六進位顏色            | 無      | 火把光與其他方塊光源的色調                                                                                                                                                  |
| `skyFactor`        | 否   | 浮點數，0 到 1          | `1.0`   | 日光看起來的亮度。僅在用戶端繪製，因此不會改變生物生成                                                                                                                      |
| `starBrightness`   | 否   | 浮點數，0 到 1          | 無      | 星星的亮度                                                                                                                                                                  |
| `sunBrightness`    | 否   | 浮點數，0 到 1          | `1.0`   | 繪製出的太陽亮度                                                                                                                                                            |
| `moonBrightness`   | 否   | 浮點數，0 到 1          | `1.0`   | 繪製出的月亮亮度，搭配 `bodies` 時，則是每個未設定自身 `brightness` 的天體的亮度                                                                                            |
| `heat`             | 否   | 物件                    | 無      | 覆蓋在畫面上的熱浪扭曲。見[霧、光照、雲與熱浪](#霧光照雲與熱浪)                                                                                                             |
| `renderSky`        | 否   | 布林值                  | `true`  | `true`：繪製天空、太陽、月亮與星星。`false`：不繪製它們，只留下霧色                                                                                                         |
| `renderClouds`     | 否   | 布林值                  | `true`  | `true`：繪製雲。`false`：不繪製雲                                                                                                                                           |
| `renderWeather`    | 否   | 布林值                  | `true`  | `true`：繪製雨與雪。`false`：不繪製雨或雪                                                                                                                                   |
| `sun`              | 否   | 物件                    | 無      | 你自己的太陽。見[天空渲染器](#天空渲染器)                                                                                                                                   |
| `bodies`           | 否   | 清單，內容為物件        | 無      | 懸掛在天空中的行星與衛星。見[天空渲染器](#天空渲染器)                                                                                                                       |
| `stars`            | 否   | 物件                    | 無      | 你自己的星空。見[天空渲染器](#天空渲染器)                                                                                                                                   |

### 天空渲染器

*維度*

設定 `sun`、`moon`、`bodies` 或 `stars` 中的任何一個，就會把原版天空換成 RDPL 自己的天空；它繪製的穹頂、日出光暈與虛空和原版相同，但太陽、其他天體與星星取自資源包。它只在用戶端繪製，專用伺服器永遠不會載入它。`renderSky: false` 仍然優先，什麼都不繪製，而 `renderClouds: false` 就是製作沒有雲的天空的方法。

沒有 `bodies` 時，保留原版的月亮及其月相。有 `bodies` 時，清單就是太陽以外的所有天體，因此空清單就是沒有月亮的天空。

天體可以等待研究解鎖。為它設定 `gate`，也就是[閘門](06-the-world-2.md#閘門)的名稱，在該閘門為玩家開啟之前，它不會出現在玩家的天空中。閘門不需要 `dimension`。環境給出的清單會取代維度的清單，連同閘門一起取代。

```json
{
  "sky": {
    "sun": { "color": "#FFB070", "auraColor": "#FF7A30", "tilt": 10, "roll": 20, "spin": 6, "flip": "horizontal" },
    "bodies": [
      { "texture": "mypack:textures/environment/mars.png", "gate": "research_mars" }
    ]
  }
}
```

`roll` 讓太陽、月亮或天體繞自己圖片的中心旋轉，從玩家看去為順時針；`spin` 讓它持續轉動，每秒（遊戲時間）轉動這麼多度，並與 `roll` 相加。圖片與其運行軌道的夾角保持不變。`tilt` 讓太陽或原版月亮偏離太陽軌道，正值偏向北方，與天體的 `bodies[].tilt` 相同。天體的環不會隨圖片轉動，AsmodeusCore 自帶天空中的太陽也不會轉動。設定了 `bodies` 時，`moon` 下的鍵會被忽略。

`sun.color` 為太陽上色，`sun.auraColor` 則在太陽周圍鋪上一層柔和的光暈，也就是太陽霧靄。兩者都會像太陽一樣隨雨和 `sunBrightness` 淡去。它們在[既有維度](#既有維度)的原版天空、AsmodeusCore 的主世界天空和 [Galacticraft 天體](#galacticraft-天體)上都有效，在 RDPL 自己的天空中也一樣，而且[時間視窗](#time-區段)可以在一天中的某段時間改變它們。作為星星使用的天體，會獲得與太陽相同的光暈和線條。

| 鍵                     | 必填 | 值                                 | 預設             | 作用                                                                                                                                                                                                   |
| ---------------------- | ---- | ---------------------------------- | ---------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `sun.texture`          | 否   | 材質路徑                           | 原版太陽         | 太陽的圖片                                                                                                                                                                                             |
| `sun.size`             | 否   | 浮點數                             | `30`             | 太陽在距離 100 處寬度的一半。`0` 會隱藏它                                                                                                                                                              |
| `sun.color`            | 否   | 十六進位顏色                       | 白色             | 太陽的色調                                                                                                                                                                                             |
| `sun.gate`             | 否   | 閘門名稱                           | 無               | 在此閘門為每位玩家開啟之前，對每位玩家隱藏太陽。沒有任何閘門使用的名稱會顯示太陽並記錄錯誤                                                                                                             |
| `sun.auraColor`        | 否   | 十六進位顏色                       | 無               | 太陽周圍光暈的顏色。不設定就沒有光暈                                                                                                                                                                   |
| `sun.auraSize`         | 否   | 浮點數                             | `1.5`            | 光暈半徑，為 `sun.size` 的倍數。`0` 會隱藏它。沒有 `sun.auraColor` 時無效                                                                                                                              |
| `sun.auraHorizon`      | 否   | 浮點數, 度                         | `0`              | 設定後，光暈會隨太陽高度減弱：在地平線處最強，高出地平線該度數時消失。`0` 讓光暈保持不變                                                                                                               |
| `sun.lineCount`        | 否   | 整數, 0 至 64                      | `0`              | 從太陽向外輻射的細線數量，從太陽各邊的中點起均勻分布。設為 `8` 時，每個角和每條邊的中點各發出一條。`0` 表示不繪製                                                                                      |
| `sun.lineStart`        | 否   | 浮點數, 0 至 1000                  | `0.25`           | 線的起點位置，以 `sun.size` 的倍數表示，量至正方形的邊緣。`0.25` 是原版太陽貼圖的可見邊緣，`1` 是貼圖四邊形的完整邊緣                                                                                  |
| `sun.lineLength`       | 否   | 浮點數, 0 至 1000                  | `3`              | 每條線從起點向外延伸的距離，以 `sun.size` 的倍數表示。線在末端逐漸淡出直至消失。線會跟隨太陽的傾斜和自轉，並隨降雨淡出，但不會在地平線處淡出，因此太陽剛落到地平線以下時，較長的線仍可能伸到地平線之上 |
| `sun.lineWidth`        | 否   | 浮點數, 0 至 10                    | `0.02`           | 線的完整寬度，以 `sun.size` 的比例表示                                                                                                                                                                 |
| `sun.lineColor`        | 否   | 十六進位顏色                       | `#40C0C0C0`      | 線的顏色。8 位為 ARGB，6 位表示完全不透明。Alpha 決定線起點處的強度                                                                                                                                    |
| `moon.texture`         | 否   | 材質路徑                           | 原版月亮         | 月亮的圖片：包含八個月相的圖集，橫四格、縱兩格，如同原版的 `moon_phases.png`，除非 `moon.phases` 為 `false`                                                                                            |
| `moon.phases`          | 否   | 布林值                             | `true`           | `true` 會把月亮的圖片讀取為包含八個月相的圖集，橫四格、縱兩格。`false` 則把整張圖片每晚都畫成一個月亮，並將該維度改用 [RDPL 自己的天空](#天空渲染器)                                                   |
| `moon.size`            | 否   | 浮點數                             | `20`             | 月亮在距離 100 處寬度的一半。`0` 會隱藏它。與 `bodies` 並用時省略                                                                                                                                      |
| `bodies[].texture`     | 是   | 材質路徑                           |                  | 天體的圖片                                                                                                                                                                                             |
| `bodies[].size`        | 否   | 浮點數                             | `20`             | 在距離 100 處寬度的一半。原版月亮為 `20`                                                                                                                                                               |
| `bodies[].angle`       | 否   | 浮點數，度                         | `180`            | 它在太陽軌道上位於太陽後方多遠。`180` 是原版月亮所在的位置。`followsTime` 為 `false` 時，從正上方起算，因此 `0` 是天頂，`90` 是地平線                                                                  |
| `bodies[].tilt`        | 否   | 浮點數，度                         | `0`              | 它偏離太陽軌道多遠，往北或往南。`angle` 沿著軌道，`tilt` 橫跨軌道                                                                                                                                      |
| `bodies[].body`        | 否   | 名稱                               | 無               | 資源包的天體，以名稱或檔案名稱指定。若它設定了 `ring`，同樣的環會繪製在此天體周圍，位於其後方與前方                                                                                                    |
| `sun.tilt`             | 否   | 浮點數，度                         | `0`              | 太陽偏離其軌道多遠，往北或往南，與天體的 `bodies[].tilt` 相同                                                                                                                                          |
| `sun.roll`             | 否   | 浮點數，度                         | `0`              | 讓太陽圖片繞自己的中心順時針旋轉                                                                                                                                                                       |
| `sun.spin`             | 否   | 浮點數，度/秒                      | `0`              | 讓圖片持續轉動，與 `roll` 相加。負值則反向轉動                                                                                                                                                         |
| `sun.flip`             | 否   | `horizontal`、`vertical` 或 `both` | 無               | 將圖片鏡像：`horizontal` 為左右翻轉，`vertical` 為上下翻轉，`both` 為兩個方向都翻轉。不分大小寫。其他任何值會記錄一則警告，並以不鏡像繪製                                                              |
| `moon.tilt`            | 否   | 浮點數，度                         | `0`              | 原版月亮偏離其軌道多遠，與 `sun.tilt` 相同。設定 `bodies` 時忽略                                                                                                                                       |
| `moon.roll`            | 否   | 浮點數，度                         | `0`              | 讓月亮圖片繞自己的中心順時針旋轉。設定 `bodies` 時忽略                                                                                                                                                 |
| `moon.spin`            | 否   | 浮點數，度/秒                      | `0`              | 讓月亮圖片持續轉動，與 `sun.spin` 相同。設定 `bodies` 時忽略                                                                                                                                           |
| `moon.flip`            | 否   | `horizontal`、`vertical` 或 `both` | 無               | 像 `sun.flip` 一樣鏡像月亮的圖片。與 `bodies` 並用時省略                                                                                                                                               |
| `bodies[].roll`        | 否   | 浮點數，度                         | `0`              | 讓它的圖片繞自己的中心順時針旋轉。`body` 指定的環保持不變                                                                                                                                              |
| `bodies[].spin`        | 否   | 浮點數，度/秒                      | `0`              | 讓圖片持續轉動，與 `roll` 相加。負值則反向轉動                                                                                                                                                         |
| `bodies[].flip`        | 否   | `horizontal`、`vertical` 或 `both` | 無               | 像 `sun.flip` 一樣鏡像其圖片。`body` 提供的光環維持不變                                                                                                                                                |
| `bodies[].followsTime` | 否   | 布林值                             | `true`           | `true`：它隨太陽轉動。`false`：它靜止懸掛在天空中，而不隨太陽轉動                                                                                                                                      |
| `bodies[].gate`        | 否   | 閘門名稱                           | 無               | 在這座閘門為該玩家開啟之前，對每位玩家隱藏此天體。沒有任何閘門使用的名稱會顯示此天體並記錄錯誤                                                                                                         |
| `bodies[].brightness`  | 否   | 浮點數, 0 至 1                     | `moonBrightness` | 此天體繪製時的亮度，代替 `moonBrightness`，而不是與之相乘。省略時天體使用 `moonBrightness`                                                                                                             |
| `bodies[].auraColor`   | 否   | 十六進位顏色                       | 無               | 天體周圍光暈的顏色，與 [`sun.auraColor`](#天空渲染器) 相同。不設定就沒有光暈                                                                                                                           |
| `bodies[].auraSize`    | 否   | 浮點數                             | `1.5`            | 光暈半徑，為 `bodies[].size` 的倍數，與 `sun.auraSize` 相同。`0` 會隱藏它。沒有 `bodies[].auraColor` 時無效                                                                                            |
| `bodies[].auraHorizon` | 否   | 浮點數, 度                         | `0`              | 設定後，光暈隨天體高度減弱，與 `sun.auraHorizon` 相同。`0` 讓光暈保持不變                                                                                                                              |
| `bodies[].lineCount`   | 否   | 整數, 0 至 64                      | `0`              | 從天體向外輻射的細線數量，與 `sun.lineCount` 相同。`0` 表示不繪製                                                                                                                                      |
| `bodies[].lineStart`   | 否   | 浮點數, 0 至 1000                  | `0.25`           | 線的起點位置，以 `bodies[].size` 的倍數表示，與 `sun.lineStart` 相同                                                                                                                                   |
| `bodies[].lineLength`  | 否   | 浮點數, 0 至 1000                  | `3`              | 每條線從起點向外延伸的距離，以 `bodies[].size` 的倍數表示，與 `sun.lineLength` 相同。線在末端逐漸淡出直至消失                                                                                          |
| `bodies[].lineWidth`   | 否   | 浮點數, 0 至 10                    | `0.02`           | 線的完整寬度，以 `bodies[].size` 的比例表示，與 `sun.lineWidth` 相同                                                                                                                                   |
| `bodies[].lineColor`   | 否   | 十六進位顏色                       | `#40C0C0C0`      | 線的顏色，與 `sun.lineColor` 相同。8 位為 ARGB，6 位表示完全不透明                                                                                                                                     |
| `stars.count`          | 否   | 整數                               | `1500`           | 星星的數量                                                                                                                                                                                             |
| `stars.size`           | 否   | 浮點數                             | `0.15`           | 最小的星星；最大的比它再大三分之二                                                                                                                                                                     |

### 霧、光照、雲與熱浪

*維度*

這些鍵位於 `sky` 區段，與較舊的鍵並列，舊的鍵運作如常。它們都只在用戶端繪製，因此專用伺服器會忽略，也不會改變任何存檔。

```json
{
  "sky": {
    "fogColor": "sample",
    "fogDensity": 0.4,
    "fogGroundWeight": 0.6,
    "lightSkyColor": "#FFD8A0",
    "lightBlockColor": "#A0C0FF",
    "skyFactor": 0.7,
    "cloudSpeed": 2.0,
    "cloudLayers": [
      { "height": 140, "speed": 1.0, "color": "#FFFFFF" },
      { "height": 220, "speed": -3.0, "color": "#C0A0FF" }
    ],
    "sunBrightness": 0.5,
    "moonBrightness": 0.3,
    "heat": { "strength": 0.1, "minTemperature": 1.5, "dayOnly": true, "mode": "world", "startDistance": 32 },
    "fogDimsSky": 0.8
  }
}
```

`fogColor: "sample"` 每秒讀取一次玩家周圍 33 乘 33 方塊範圍內的頂層方塊，依一天中的時間為它們的地圖顏色打光，再與天空顏色混合。霧會逐漸趨近每一次新的取樣。`fogDensity` 可與取樣的霧色、指定的霧色或未設定霧色搭配使用。在水下、熔岩中與失明時，仍維持原版的霧。

`lightSkyColor` 與 `lightBlockColor` 會為光照貼圖染色，因此每個被照亮的方塊與生物都會帶上該色調。`skyFactor` 縮放日光看起來的亮度，而伺服器用於生成與作物的光照等級維持不變。

沒有 `cloudLayers` 時，`cloudSpeed` 改變位於 `cloudHeight` 的那個原版雲層的速度。有 `cloudLayers` 時，每一項都是獨立的雲層，`cloudHeight`、`cloudSpeed` 與 `cloudColor` 會補上項目省略的部分。`renderClouds: false` 仍然不繪製任何雲。

`sunBrightness` 與 `moonBrightness` 在原版的雨天淡化之外，再讓太陽與月亮淡出，不論是在原版天空，還是在你自己於[天空渲染器](#天空渲染器)中設定的天空。

`fogDimsSky` 讓濃霧能遮住天空。太陽、月亮、天體與星星（來自[你自己的天空](#天空渲染器)），以及[天空盒與極光](#天空盒極光與彩虹)，會依 `fogDimsSky` 乘以當時霧的濃度而淡出，包括[時間視窗](#time-區段)所設定者在內；天空盒淡出時會帶上霧的顏色。彩虹不會隨之淡出。

`heat` 在玩家所在生態域的溫度不低於 `minTemperature` 時，在畫面上覆蓋一層波浪狀的熱浪扭曲。沙漠為 2.0，平原為 0.8。扭曲會在幾秒內淡入淡出，在水下則維持關閉。它需要顯示卡的著色器支援，並且在其他全螢幕著色器（例如旁觀者視角）開啟時保持關閉。

`mode` 決定扭曲出現的位置。`screen` 會扭曲橫跨螢幕下半部的固定帶狀區域，不論玩家看向何處。`world` 則跟隨地形：比 `startDistance` 個方塊更近的地形保持清晰，扭曲朝著霧收攏的視距遠端逐漸增強，而天空永遠不會扭曲，不論玩家向下、平視或向上看。

| 鍵                     | 必填 | 值             | 預設          | 作用                                                        |
| ---------------------- | ---- | -------------- | ------------- | ----------------------------------------------------------- |
| `cloudLayers[].height` | 否   | 浮點數         | `cloudHeight` | 該雲層所在的位置                                            |
| `cloudLayers[].speed`  | 否   | 浮點數         | `cloudSpeed`  | 飄移的速度。`0` 使其靜止，負值則反向                        |
| `cloudLayers[].color`  | 否   | 十六進位顏色   | `cloudColor`  | 它的色調                                                    |
| `heat.strength`        | 否   | 浮點數，0 到 1 | `0.1`         | 熱浪扭曲的強度                                              |
| `heat.minTemperature`  | 否   | 浮點數         | `1.5`         | 會產生扭曲的最低生態域溫度                                  |
| `heat.dayOnly`         | 否   | 布林值         | `true`        | `true`：扭曲隨日光淡出，夜晚消失。`false`：扭曲不隨日光淡出 |
| `heat.mode`            | 否   | 字串           | `screen`      | 扭曲出現的位置，`screen` 或 `world`                         |
| `heat.startDistance`   | 否   | 浮點數         | `32`          | 在 `world` 模式下，扭曲從多少格方塊外開始                   |
| `fogDimsSky`           | 否   | 浮點數，0 至 1 | `0`           | 霧淡化天空的程度。`0` 則不做任何改變                        |

### 真正的黑暗

*維度*

```json
{
  "id": 0,
  "sky": {
    "darkness": {
      "mode": "moon",
      "moonLight": [0.0, 0.025, 0.05, 0.075, 0.1],
      "grayNight": false,
      "gamma": 0.0
    }
  }
}
```

`darkness` 移除遊戲在各處加入的最低光照，因此沒有火把的洞穴或房間會一片漆黑，只看得到方塊光與天空光。不寫這個鍵，維度看起來和平常一樣。它適用於 RDPL 自己的維度，也可以透過[既有維度](#既有維度)的檔案用於主世界、地獄、終界與其他模組的維度；沒有這種檔案的維度維持原本的光照。它只在用戶端繪製，因此伺服器為生物生成與作物生長計算的光照等級不變。

`mode` 決定夜間天空光如何處理。`full` 把夜間天空光也降到零。`block` 保留原版的夜間天空光，只移除方塊光的下限。`moon` 依月亮決定夜間天空光：`moonLight` 列出月亮可見 0、25、50、75、100% 時的五個值，從 `0`（全黑）到 `1`（和白天一樣亮），因此設為 `0` 時新月之夜完全黑暗。

在地獄，`darkness` 也會移除地獄本身較高的光照下限，除非檔案設定了 `ambientLight`，此時由它決定。在終界，讓一切都略微可見的均勻微光會保留；把 `endGlow` 設為 `false` 時，它也會被移除。夜視仍然能照亮黑暗。

在 `block` 與 `moon` 模式下，`grayNight` 把受天空光照的地方畫成灰色，而不是原版夜晚的淡藍色；在 `block` 模式下還會稍微調亮。在 `full` 模式下，玩家有夜視效果時也會顯示同樣的灰色。`gamma` 在玩家位於該維度時把亮度設定鎖定為這個值，視訊設定中的滑桿會顯示它且無法拖動。

| 鍵                   | 必填 | 值                       | 預設                             | 作用                                                                           |
| -------------------- | ---- | ------------------------ | -------------------------------- | ------------------------------------------------------------------------------ |
| `darkness.mode`      | 否   | 字串                     | `full`                           | `full`、`block` 或 `moon`，見上文                                              |
| `darkness.moonLight` | 否   | 5 個浮點數的清單，0 到 1 | `[0.0, 0.075, 0.15, 0.225, 0.3]` | `moon` 模式下，月亮為 0、25、50、75、100% 時的夜間天空光                       |
| `darkness.grayNight` | 否   | 布林值                   | `false`                          | `true`：在 `block` 與 `moon` 模式下讓夜間天空光變灰。`false`：夜間天空光不變灰 |
| `darkness.endGlow`   | 否   | 布林值                   | `true`                           | `true`：保留終界的均勻微光。`false`：移除它                                    |
| `darkness.gamma`     | 否   | 浮點數，0 到 1           | 無                               | 在該維度鎖定亮度設定                                                           |

### 雪、流體、星星與閃電

*維度*

這些鍵同樣位於 `sky` 區段，同樣只在用戶端繪製。

```json
{
  "sky": {
    "snowColor": "#C8E0FF",
    "waterFogColor": "#103040",
    "lavaFogColor": "#802000",
    "starColor": "#FFE0A0",
    "starTwinkle": 0.5,
    "lightningColor": "#A080FF",
    "grassTint": "#A0FF80",
    "foliageTint": "#E0A040",
    "birchTint": "#C0D060",
    "tintMode": "multiply"
  }
}
```

`birchTint` 單獨為樺樹葉著色。若未設定，樺樹葉會和其他樹葉一樣採用 `foliageTint`。

`grassTint` 與草、高草、蕨和甘蔗的顏色相乘，`foliageTint` 與樹葉和藤蔓的顏色相乘。預設的 `tintMode` 下，生態域自身的顏色依然會透出來，兩個鍵都可以用在環境的 `sky` 中，季節正是這樣改變植物的。手持物品和選單中的物品維持原色。

`tintMode` 決定 `grassTint`、`foliageTint` 和 `birchTint` 如何與植物本身的顏色結合。預設的 `multiply` 會將它們相乘，因此生態域的顏色仍會透出來。`overlay` 保留生態域的明暗，但會將其拉向色調，中灰色 `#808080` 則讓它大致維持原樣。`absolute` 在每個生態域中都直接繪上色調本身的顏色，材質的陰影除外；樺樹葉和雲杉葉原版是以固定顏色繪製的，也會採用它，因此 `absolute` 的 `birchTint` 會讓樺樹葉有自己的顏色。未設定的色調在每種模式下都保留植物本身的顏色。

`snowColor` 為地面上的雪層與雪方塊染色。生態域自己的 `snowColor` 優先於維度的，而且顏色會像草那樣在生態域邊界上混合。

`waterFogColor` 與 `lavaFogColor` 取代攝影機在水下或熔岩中看到的霧色。夜晚、深度與夜視仍會像對原版顏色一樣使其變暗或變亮。

`starColor` 為星星染色，不論在原版天空，還是你自己於[天空渲染器](#天空渲染器)中設定的天空。`starTwinkle` 讓星星閃爍：星星分成八組，每組以自己的節奏變暗與變亮，其值是變暗的深度，因此值為 `1` 時，一組星星在最暗處會完全淡出。

`lightningColor` 為閃電染色。

| 鍵               | 必填 | 值                                  | 預設          | 作用                                                           |
| ---------------- | ---- | ----------------------------------- | ------------- | -------------------------------------------------------------- |
| `snowColor`      | 否   | 十六進位顏色                        | 白色          | 雪層與雪方塊的色調                                             |
| `waterFogColor`  | 否   | 十六進位顏色                        | `050533`      | 水下的霧色                                                     |
| `lavaFogColor`   | 否   | 十六進位顏色                        | `991A00`      | 熔岩中的霧色                                                   |
| `starColor`      | 否   | 十六進位顏色                        | 白色          | 星星的色調                                                     |
| `starTwinkle`    | 否   | 浮點數，0 到 1                      | `0.0`         | 星星閃爍時變暗的深度。`0` 使其穩定不變                         |
| `grassTint`      | 否   | 十六進位顏色                        | 白色          | 依 `tintMode` 與草、高草、蕨和甘蔗的顏色相乘                   |
| `foliageTint`    | 否   | 十六進位顏色                        | 白色          | 依 `tintMode` 與樹葉和藤蔓的顏色相乘                           |
| `birchTint`      | 否   | 十六進位顏色                        | `foliageTint` | 依 `tintMode` 與樺樹葉的顏色相乘                               |
| `tintMode`       | no   | `multiply`, `overlay` or `absolute` | `multiply`    | 三種植物染色與植物本身顏色的結合方式：相乘、疊加，或取代其顏色 |
| `lightningColor` | 否   | 十六進位顏色                        | `737380`      | 閃電的色調                                                     |

### 天空盒、極光與彩虹

*維度*

這些鍵同樣位於 `sky` 區段，同樣只在用戶端繪製。

```json
{
  "sky": {
    "skybox": {
      "up": "mypack:textures/sky/up.png",
      "down": "mypack:textures/sky/down.png",
      "north": "mypack:textures/sky/north.png",
      "east": "mypack:textures/sky/east.png",
      "south": "mypack:textures/sky/south.png",
      "west": "mypack:textures/sky/west.png",
      "yaw": 90
    },
    "aurora": {
      "color": "#40FF90",
      "topColor": "#8040FF",
      "yaw": 90
    },
    "rainbow": true
  }
}
```

`skybox.yaw` 從上方看讓天空盒順時針旋轉，`skybox.pitch` 讓它繞東西軸傾斜，`skybox.roll` 讓它繞南北軸傾斜，`skybox.spin` 讓它繞自己的極點持續轉動，單位為每秒（遊戲時間）的度數，在 `pitch` 和 `roll` 之後套用，正值與 `yaw` 一樣從上方看順時針轉動。把 `skybox.followsTime` 設為 `true` 後，它在一天中隨星星一起轉動。`aurora.yaw` 從上方看讓光幕順時針旋轉。彩虹、日出日落的光暈和星星不會轉動。

用一張環繞整個天空的圖片取代六個面：

```json
{
  "sky": {
    "skybox": {
      "panorama": "mypack:textures/sky/panorama.png"
    }
  }
}
```

`skybox` 把你自己的圖片畫在天空上，位於日出光暈、太陽、月亮與星星之後。以完整的材質路徑提供立方體的全部六個面，依立方體展開圖排列：`up` 接在 `north` 的上緣，`down` 接在其下緣，`west` 在其左側，`east` 在其右側，`south` 則在 `east` 之後。或者只提供 `panorama`，以一張 2:1 的圖片環繞整個天空：它的左緣面向北方，順時針經過東、南、西方，最上一列是正上方，最下一列是正下方。缺少某個面又沒有 panorama 的天空盒會被略過，並在日誌中記錄錯誤。

`aurora` 在夜間於北方天空低處懸掛發光的簾幕。它們緩慢起伏，隨日落淡入，白天與下雨時消失。`color` 是簾幕底部的顏色，`topColor` 則是它們在頂部漸變成的顏色。

`rainbow` 在白天雨停之後，於太陽的對側顯示彩虹。它會在雨結束後的兩分鐘內淡出，新的陣雨會將其清除。

天空盒、極光與彩虹各自都可以等待研究解鎖，與[天體](#天空渲染器)相同。為它設定 `gate`，也就是[閘門](06-the-world-2.md#閘門)的名稱，它只會在該閘門為玩家開啟後才顯示。對於彩虹，請以物件代替 `true`。

```json
{
  "sky": {
    "aurora": { "gate": "research_aurora" },
    "rainbow": { "gate": "research_rainbow" }
  }
}
```

原版沒有任何鍵能為維度提供專屬的天空圖片、極光或彩虹，因此它們在每個版本上的運作方式相同。

| 鍵                   | 必填 | 值                                 | 預設     | 作用                                                                                                                                        |
| -------------------- | ---- | ---------------------------------- | -------- | ------------------------------------------------------------------------------------------------------------------------------------------- |
| `skybox.<face>`      | 否   | 材質路徑                           | 無       | 立方體的一個面：`up`、`down`、`north`、`east`、`south` 或 `west`。六個面都要提供                                                            |
| `skybox.panorama`    | 否   | 材質路徑                           | 無       | 環繞整個天空的一張圖片，用來取代各個面                                                                                                      |
| `skybox.yaw`         | 否   | 浮點數，度                         | `0`      | 從上方看，讓天空盒順時針旋轉                                                                                                                |
| `skybox.pitch`       | 否   | 浮點數，度                         | `0`      | 讓天空盒繞東西軸傾斜                                                                                                                        |
| `skybox.roll`        | 否   | 浮點數，度                         | `0`      | 讓天空盒繞南北軸傾斜                                                                                                                        |
| `skybox.spin`        | 否   | 浮點數，度/秒                      | `0`      | 讓天空盒繞自己的極點持續轉動，在 `pitch` 和 `roll` 之後套用                                                                                 |
| `skybox.flip`        | 否   | `horizontal`、`vertical` 或 `both` | 無       | 以同樣方式鏡像整個天空盒：`horizontal` 為左右翻轉，`vertical` 為上下翻轉，`both` 為兩個方向都翻轉。其他任何值會記錄一則警告，並以不鏡像繪製 |
| `skybox.followsTime` | 否   | 布林值                             | `false`  | `true`：天空盒在一天中隨星星一同轉動。`false`：它不轉動                                                                                     |
| `aurora.color`       | 否   | 十六進位顏色                       | `40FF90` | 簾幕底部的顏色                                                                                                                              |
| `aurora.topColor`    | 否   | 十六進位顏色                       | `8040FF` | 頂部的顏色，簾幕在此淡出                                                                                                                    |
| `aurora.yaw`         | 否   | 浮點數，度                         | `0`      | 從上方看，讓光幕順時針旋轉。`0` 為北方                                                                                                      |
| `rainbow`            | 否   | 布林值或物件                       | `false`  | `true` 或物件：雨後顯示彩虹。`false`：不顯示彩虹                                                                                            |
| `skybox.gate`        | 否   | 閘門名稱                           | 無       | 在此閘門為每位玩家開啟之前，對每位玩家隱藏天空盒。沒有任何閘門使用的名稱會顯示天空盒並記錄錯誤                                              |
| `aurora.gate`        | 否   | 閘門名稱                           | 無       | 極光同樣適用                                                                                                                                |
| `rainbow.gate`       | 否   | 閘門名稱                           | 無       | 彩虹同樣適用                                                                                                                                |

### `physics` 區段

*維度*

| 鍵             | 必填 | 值             | 預設           | 作用                                            |
| -------------- | ---- | -------------- | -------------- | ----------------------------------------------- |
| `gravity`      | 否   | 浮點數，大於 0 | `1.0`          | 此處的下落加速度，為原版的倍率。`0.17` 近似月球 |
| `fallDamage`   | 否   | 浮點數，大於 0 | `1.0`          | 此處的摔落傷害，為倍率                          |
| `arrowGravity` | 否   | 浮點數，大於 0 | 跟隨 `gravity` | 箭在此處的下墜速度，為倍率                      |

這些與[世界物理](11-reference.md#世界物理)中的倍率相同，只是設定在維度上。世界範本中針對此維度的 `dimension=value` 行仍然優先；沒有維度的世界範本裸值，只涵蓋未自行設定任何內容的維度。在 [Galacticraft 天體](#galacticraft-天體)上，則由 Galacticraft 套用它們。

### 黑暗傷害

*維度*

```json
{
  "darkDamage": { "damage": 2.0, "interval": 100, "brightness": 0.05, "immunity": "minecraft:night_vision", "immuneItems": [ "mypack:miner_helmet", "#itemLamp" ], "immuneTeams": [ "miners" ] }
}
```

站在光照等於或低於 `brightness` 處的玩家，每隔 `interval` 刻受到一次 `damage` 傷害。創造模式和旁觀模式的玩家不受影響；安裝了 Grue 模組時，所有人都不受影響，改由 Grue 在黑暗中追獵。此時請把該維度的 ID 加入 Grue 自己的維度白名單。`brightness` 是玩家所處位置的光照，取值 0 到 1：`ambientLight` 為 `0` 時，`0.05` 大約相當於光照等級 2 或更低。傷害無視護甲，且只由伺服器計算，所以沒有安裝該模組的玩家同樣會受傷。

| 鍵                       | 必填 | 值                       | 預設   | 作用                                                                                                   |
| ------------------------ | ---- | ------------------------ | ------ | ------------------------------------------------------------------------------------------------------ |
| `darkDamage.damage`      | 否   | 浮點數，大於 0           | `2.0`  | 每次受到的生命值傷害。`2.0` 為一顆心                                                                   |
| `darkDamage.interval`    | 否   | 整數，單位為刻，1 或以上 | `100`  | 兩次傷害之間的刻數。`100` 即 5 秒                                                                      |
| `darkDamage.brightness`  | 否   | 浮點數，0 到 1           | `0.05` | 在此光照或更暗處造成傷害                                                                               |
| `darkDamage.immunity`    | 否   | 藥水名稱                 | 無     | 擁有此效果的玩家不會受到黑暗傷害。與 [曝露](05-creatures-and-hazards-2.md#曝露設定) 的 `immunity` 相同 |
| `darkDamage.immuneItems` | 否   | 物品名稱清單             | 無     | 穿戴或手持其中任一物品（盔甲欄、雙手與 Baubles 欄）的玩家不會受到黑暗傷害。名稱也可以是 `#ore` 或 `*`  |
| `darkDamage.immuneTeams` | 否   | 計分板隊伍名稱清單       | 無     | 這些隊伍的成員不會受到黑暗傷害                                                                         |

### 天空事件

*維度*

```json
{
  "skyEvents": [
    { "type": "star", "chance": 0.3, "per": "player_minute", "night": true, "item": "mypack:fallen_star",
      "height": [32, 64], "sound": "mypack:star_fall", "trail": "fireworksSpark" },
    { "type": "meteor", "chance": { "day": 0.004, "night": 0.007 }, "graceDays": 10, "radius": 1000,
      "keepOff": { "chunks": 14, "ticks": 12000 }, "block": "minecraft:magma", "trail": "flame",
      "structures": [ { "template": "mypack:meteor_small", "weight": 3 }, { "template": "mypack:meteor_big", "weight": 1 } ],
      "explosion": 4.0, "summons": [ { "entity": "minecraft:zombie", "min": 1, "max": 3 } ],
      "message": "A meteor has struck the ground!", "sound": "mypack:meteor_impact", "locateAs": "meteor",
      "afterVisit": { "dimension": "mypack:ruby", "chance": { "day": 0.01, "night": 0.02 } } }
  ]
}
```

星星可以用 `lightBlock` 帶來光亮，例如 `{ "type": "star", "item": "mypack:fallen_star", "lightBlock": "mypack:star_light" }`：只要該事件落下的星星還躺在維度中或正在落下，大約每秒兩次，會在它所在的空氣格放入該方塊，星星一移動或被撿起就移除。請把 `lightBlock` 做成有 `light` 等級、沒有碰撞的隱形方塊（`opaque` 與 `fullCube` 為 false，`lightOpacity` 為 0，`bounds` 較小）。遊戲只在執行期間記得被照亮的格子，因此重新啟動後殘留的光方塊會一直留著，直到有東西把它移除；可以給該方塊一個變成 `minecraft:air` 的 `randomTick`（方塊鍵，例如 `chance` 為 `0.5`），讓它自行消失。隕石不需要此鍵，因為它落下的 `block` 本身就可以是有 `light` 等級的方塊。

`afterVisit` 在任一玩家去過指定維度之後（從世界開始以來的任何時候）更換機率：維度是名稱或 id，與 `dimensions` 清單相同，其 `chance` 與事件的一樣有兩種形式（一個數，或 `day` 與 `night`）；省略則保持事件的值。在此之前使用事件自己的 `chance`。

每分鐘，每位玩家都有 `chance` 的機率看見一顆星星墜落：`item` 所指的物品會在 16 到 48 個方塊外、高於他們 `height` 個方塊的位置出現，並帶著粒子軌跡落到地面，任何人都可以撿起。星星是普通的掉落物，軌跡是普通的粒子，因此沒有模組的玩家也能看見。每位玩家在該維度中都會擲骰一次，而且只有在該維度（或其[環境](#環境)）列出此事件時才會擲骰。墜落的星星是一般物品，因此會和其他掉落物一樣隨世界儲存；重新啟動後它仍會躺在墜落的位置，但不再顯示軌跡。

隕石是一個劃過天空並墜落撞擊的方塊：它會爆炸、留下一個結構，還可能帶來生物。它會落在擲骰所針對的玩家 `radius` 個方塊範圍內。若該地點不在已載入的土地上，隕石會等待，並在該地點首次載入時撞擊，因此隕石也會落在無人之處；`locateAs` 讓每顆隕石都能用 `/locate <name>` 找到，包括等待中的隕石。`keepOff` 防止第二顆隕石落在近期隕石的附近。世界的前 `graceDays` 天不會有隕石墜落。伺服器停止時，或其區域卸載時仍在空中的隕石，會隨世界儲存，並在該區域再次載入時繼續墜落、帶著軌跡；撞擊時的行為在擲骰時就已決定。隕石只是一般的墜落方塊、粒子、爆炸和聊天文字，只要 `block` 是原版方塊，沒有模組的玩家也能看見。

| Key                                 | Required | Value                                                 | Default           | 作用                                                                              |
| ----------------------------------- | -------- | ----------------------------------------------------- | ----------------- | --------------------------------------------------------------------------------- |
| `skyEvents[].type`                  | 是       | `star`、`meteor`                                      | 無                | 事件的種類。其他類型的項目會被忽略                                                |
| `skyEvents[].item`                  | 是       | 物品 id                                               | 無                | 墜落的物品。僅適用於星星                                                          |
| `skyEvents[].chance`                | 否       | 浮點數，0 到 1，或 { "day": 浮點數, "night": 浮點數 } | `0.3`             | 每位玩家每次的機率。`1` 表示每次都會發生。物件形式則分別給出白天和夜晚的機率      |
| `skyEvents[].per`                   | 否       | `player_minute`                                       | `player_minute`   | 機率擲骰的頻率：每位玩家每分鐘一次                                                |
| `skyEvents[].night`                 | 否       | 布林值                                                | `false`           | `true` 讓事件只在夜晚發生（白天機率為 0）                                         |
| `skyEvents[].height`                | 否       | `[min, max]`，1 到 256                                | `[32, 64]`        | 星星出現的位置距玩家上方的方塊數，或隕石出現的位置距地面上方的方塊數              |
| `skyEvents[].sound`                 | 否       | 音效 id                                               | 無                | 星星墜落時在玩家附近播放，或隕石撞擊處播放的音效                                  |
| `skyEvents[].trail`                 | 否       | 粒子名稱                                              | 無                | 沿墜落路徑留下的粒子，如 `fireworksSpark`                                         |
| `skyEvents[].lightBlock`            | 否       | 方塊 id                                               | 無                | 僅用於星星。為發光而放在星星所在或落下的空氣格中的方塊，星星移動或消失時移除      |
| `skyEvents[].afterVisit.dimension`  | 否       | 維度名稱或 id                                         | 無                | 任一玩家造訪該維度後，`afterVisit.chance` 取代 `chance`。給出 `afterVisit` 時必填 |
| `skyEvents[].afterVisit.chance`     | 否       | 浮點數 0 到 1，或 { "day": 浮點數, "night": 浮點數 }  | 事件的值          | 造訪後使用的機率。事件的 `night` 為 `true` 時，白天的值仍為零                     |
| `skyEvents[].graceDays`             | 否       | 整數，0 或以上                                        | `0`               | 僅適用於隕石。世界開始時不會有隕石墜落的天數                                      |
| `skyEvents[].radius`                | 否       | 整數，0 到 100000                                     | `128`             | 僅適用於隕石。隕石可能落下的位置距玩家的方塊數                                    |
| `skyEvents[].block`                 | 否       | 方塊 id                                               | `minecraft:magma` | 僅適用於隕石。墜落的方塊                                                          |
| `skyEvents[].keepOff.chunks`        | 否       | 整數                                                  | `0`               | 僅適用於隕石。其他隕石不會落在距此隕石這麼多區塊之內的位置。`0` 表示關閉          |
| `skyEvents[].keepOff.ticks`         | 否       | 整數                                                  | `0`               | 僅適用於隕石。`keepOff.chunks` 持續生效的時間，以 tick 計                         |
| `skyEvents[].structures`            | 否       | 物件陣列                                              | 無                | 僅適用於隕石。撞擊處留下的結構，依權重挑選一個，以撞擊點為中心                    |
| `skyEvents[].structures[].template` | 是       | 結構範本 id                                           | 無                | 結構                                                                              |
| `skyEvents[].structures[].weight`   | 否       | 整數，1 或以上                                        | `1`               | 被挑中的機率                                                                      |
| `skyEvents[].explosion`             | 否       | 浮點數，0 到 16                                       | `0`               | 僅適用於隕石。撞擊處爆炸的強度（TNT 為 4）。`0` 表示沒有爆炸                      |
| `skyEvents[].summons`               | 否       | 物件陣列                                              | 無                | 僅適用於隕石。在撞擊處出現的生物                                                  |
| `skyEvents[].summons[].entity`      | 是       | 實體 id                                               | 無                | 生物                                                                              |
| `skyEvents[].summons[].min`         | 否       | 整數，0 到 64                                         | `1`               | 最少出現的數量                                                                    |
| `skyEvents[].summons[].max`         | 否       | 整數，0 到 64                                         | `min`             | 最多出現的數量                                                                    |
| `skyEvents[].message`               | 否       | 文字                                                  | 無                | 僅適用於隕石。撞擊時發送給該維度中每位玩家的聊天訊息                              |
| `skyEvents[].locateAs`              | 否       | 名稱                                                  | 無                | 僅適用於隕石。`/locate` 尋找隕石時使用的名稱                                      |

### `time` 區段

*維度*

```json
{
  "time": {
    "dayLength": 36000,
    "windows": [
      { "from": 13000, "to": 23000, "sky": { "fogDensity": 0.6, "fogColor": "#9AA4B0" } },
      { "from": 23000, "to": 2000, "sky": { "fogDensity": 0.35, "sun": { "color": "#FF9050", "auraColor": "#FF5020" } } },
      { "from": 2000, "to": 13000, "weather": { "precipitation": false } }
    ]
  }
}
```

`windows` 會在每天的某段時間內改變少數幾個 `sky` 與 `weather` 鍵：這裡是夜裡起霧，黎明前後霧變淡、太陽泛著朦朧的紅色，而且只在夜裡下雨。`from` 與 `to` 是一天中的時刻，採用慣用的 24000 刻刻度，0 是日出，6000 是正午，12000 是日落，18000 是午夜；它們會隨 `dayLength` 伸縮，所以 13000 一律緊接在日落之後。`from` 大於 `to` 的視窗會跨過午夜。視窗重疊時，清單中排在前面的那個生效。有 `fixedTime` 時一天中的時刻永遠不動，所以視窗不是一直生效，就是永遠不生效。

霧與太陽的變化會在視窗開始與結束時，用一兩秒淡入淡出。所有視窗之外，使用維度自己的鍵。

| 鍵                                | 必填 | 值                      | 預設         | 作用                                                                                                                     |
| --------------------------------- | ---- | ----------------------- | ------------ | ------------------------------------------------------------------------------------------------------------------------ |
| `dayLength`                       | 否   | 整數，刻                | `24000`      | 此處一個完整晝夜的長度。月相仍然每 24000 刻轉一圈                                                                        |
| `windows[].from`                  | 是   | 整數，0 到 24000        |              | 視窗開始的時刻                                                                                                           |
| `windows[].to`                    | 是   | 整數，0 到 24000        |              | 視窗結束的時刻                                                                                                           |
| `windows[].sky.fogDensity`        | 否   | 浮點數，0 到 1          | 維度本身的值 | 視窗期間的 [`fogDensity`](#sky-區段)                                                                                     |
| `windows[].sky.fogColor`          | 否   | 十六進位顏色或 `sample` | 維度本身的值 | 視窗期間的 [`fogColor`](#sky-區段)                                                                                       |
| `windows[].sky.sun.color`         | 否   | 十六進位顏色            | 維度本身的值 | 視窗期間的 [`sun.color`](#天空渲染器)                                                                                    |
| `windows[].sky.sun.auraColor`     | 否   | 十六進位顏色            | 維度本身的值 | 視窗期間的 [`sun.auraColor`](#天空渲染器)                                                                                |
| `windows[].weather.precipitation` | 否   | `false`                 | 沿用維度的值 | `false`：視窗期間降雨與風暴會逐漸停止，且不再出現                                                                        |
| `windows[].weather.alwaysRain`    | 否   | 布林值                  | 維度本身的值 | `true`：視窗期間的 [`alwaysRain`](#weather-區段) 為 `true`。`false`：視窗期間的 [`alwaysRain`](#weather-區段) 為 `false` |

視窗裡的其他任何鍵都會被忽略並在日誌中報錯；在 `precipitation` 為 `false` 的維度裡寫 `precipitation: true` 或 `alwaysRain: true` 也一樣。

### `weather` 區段

*維度*

| 鍵                      | 必填 | 值                    | 預設                     | 作用                                                                                                                                                               |
| ----------------------- | ---- | --------------------- | ------------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `precipitation`         | 否   | 布林值                | `true`                   | `true`：天氣依週期設定運行。`false`：此處永遠不會下雨、下雪或有風暴                                                                                                |
| `lightning`             | 否   | 布林值                | `true`                   | `true`：雨與風暴帶閃電。`false`：雨與風暴不帶閃電                                                                                                                  |
| `snow`                  | 否   | 布林值                | `true`                   | `true`：雪會堆積。`false`：雪永遠不會堆積                                                                                                                          |
| `freeze`                | 否   | 布林值                | `true`                   | `true`：寒冷的地方水會結冰。`false`：水永遠不會結冰                                                                                                                |
| `alwaysRain`            | 否   | 布林值                | `false`                  | `true`：此處一直下雨、沒有晴朗時段，優先於任何 `cycle`。`false`：由 `cycle` 照常設定天氣。`precipitation` 為 `false` 時則省略                                      |
| `cycle.rainTicks`       | 否   | 整數或 `[min, max]`   | `[1000, 4600]`           | 一場陣雨持續的時間                                                                                                                                                 |
| `cycle.clearTicks`      | 否   | 整數或 `[min, max]`   | `[1000, 3000]`           | 陣雨之間的乾燥時段持續的時間                                                                                                                                       |
| `cycle.maxStrength`     | 否   | 浮點數，大於 0 至 1   | `0.6`                    | 陣雨最強的程度。每場陣雨會在此值的四分之一到全部之間變化。雷暴期間，降雨會忽略此值，增強到滿強度                                                                   |
| `cycle.thunderTicks`    | 否   | 整數或 `[min, max]`   | 無                       | 雷暴持續的時間。沒有它，循環永遠不會有風暴                                                                                                                         |
| `cycle.calmTicks`       | 否   | 整數或 `[min, max]`   | `[12000, 180000]`        | 風暴之間的平靜期持續的時間                                                                                                                                         |
| `cycle.thunderStrength` | 否   | 浮點數，大於 0 至 1   | `1`                      | 風暴有多暗。只有高於 `0.9` 才會落雷                                                                                                                                |
| `rain.particle`         | 否   | 粒子名稱              | `droplet`                | 雨落地處濺起的東西                                                                                                                                                 |
| `rain.sound`            | 否   | 音效名稱              | `minecraft:weather.rain` | 雨聲                                                                                                                                                               |
| `rain.volume`           | 否   | 浮點數                | `0.2`                    | 雨聲的音量，雨落在你頭頂上方時減半                                                                                                                                 |
| `rain.interval`         | 否   | 整數                  | `3`                      | 音效播放的稀疏程度；越高越稀疏，`0` 則每次機會都播放                                                                                                               |
| `rain.color`            | 否   | 十六進位顏色          | `#FFFFFF`                | 落雨的色調                                                                                                                                                         |
| `rain.snowColor`        | 否   | 十六進位顏色          | `#FFFFFF`                | 落雪的色調                                                                                                                                                         |
| `rain.colorMode`        | 否   | `multiply` 或 `solid` | `multiply`               | `rain.color` 如何與雨的紋理結合：`multiply` 會為灰藍色的雨絲染色，所以明亮的顏色會變暗；`solid` 以 `rain.color` 繪製雨絲，保留其形狀與透明度；夜間光照仍會使其變暗 |
| `rain.angle`            | 否   | 浮點數，0 到 180      | `0`                      | 偏離正下方的度數：`90` 為橫向吹，`180` 為直直向上升。繪製時最多傾斜 75 度                                                                                          |
| `rain.heading`          | 否   | 浮點數，度            | `0`                      | 吹向哪個方向：`0` 南，`90` 西，`180` 北，`270` 東                                                                                                                  |
| `rain.splashColor`      | 否   | 十六進位顏色          | 不著色                   | 雨滴落地時水花的色調。沒有它則水花不著色                                                                                                                           |
| `rain.splashUpward`     | 否   | 布林值                | `false`                  | `true`：上升的雨（`angle` 超過 `90`）仍會在地面濺起並播放聲音。`false`：上升的雨不會濺起，也不播放聲音                                                             |
| `wind.gust`             | 否   | 浮點數，0 到 90       | `15`                     | 陣風在高峰時加到 `angle` 的度數，永遠不會超過水平                                                                                                                  |
| `wind.every`            | 否   | 整數或 `[min, max]`   | `[200, 600]`             | 一陣風到下一陣風之間的刻數                                                                                                                                         |
| `wind.swing`            | 否   | 浮點數，0 到 180      | `30`                     | 陣風把 `heading` 向任一側擺動的度數                                                                                                                                |

`wind` 區段讓雨帶有陣風。不時有一陣風使雨最多再多傾斜 `gust` 度，並把風向最多往一側擺動 `swing` 度，在四秒內升起並消退；陣風每隔 `every` 刻出現一次。雨與雪會隨之傾斜，維度的環境粒子也會順著雨傾斜的方向飄動，不論有沒有陣風。有 `wind` 區段但沒有 `rain` 區段時，雨使用其預設值。

其他維度共用主世界的雨。`cycle` 讓這個維度擁有自己的天氣：陣雨依上述時間來去，不論主世界在做什麼。有 `thunderTicks` 時也會有風暴，依其自己的時間；風暴遇上陣雨時，會讓陣雨達到最強、使天空變暗，並且在 `lightning` 為 `true` 時帶來閃電。[世界範本](#世界範本)中的 `weatherCeiling` 仍然限制雨能到達多高。帶有 `precipitation: false` 的[時間視窗](#time-區段)會把雨限制在一天的其餘時間：正在下的陣雨會在幾秒內消退，天氣則等到視窗結束；帶有 `alwaysRain` 的視窗會讓雨在它所佔的那段時間裡傾盆而下。

`rain` 區段改變此處雨與雪的外觀與聲音，不論有沒有 `cycle`；沒有它時，外觀與聲音與原版相同。它在 Galacticraft 的行星或衛星上運作方式相同。

### `ambience` 區段

*維度*

| 鍵               | 必填 | 值                  | 預設             | 作用                                                                                                                                         |
| ---------------- | ---- | ------------------- | ---------------- | -------------------------------------------------------------------------------------------------------------------------------------------- |
| `music`          | 否   | 音效名稱            | 無               | 在此處取代一般曲目播放的音樂，創造模式也一樣。抵達時會截斷舊曲目                                                                             |
| `musicDelay`     | 否   | 整數或 `[min, max]` | `[12000, 24000]` | 兩首曲目之間的安靜刻數                                                                                                                       |
| `loopSound`      | 否   | 音效名稱            | 無               | 你在此處期間持續循環的音效，抵達時淡入，離開時淡出                                                                                           |
| `ambientSound`   | 否   | 音效名稱            | 無               | 偶爾播放的音效，如同現代生態域自行添加的那樣。由伺服器只傳送給該玩家                                                                         |
| `soundChance`    | 否   | 0.0 到 1.0          | `0.0111`         | 每刻播放 `ambientSound` 的機率                                                                                                               |
| `particle`       | 否   | 粒子名稱            | 無               | 飄浮在你周圍空氣中的粒子，為遊戲的粒子名稱之一，例如 `depthsuspend`、`townaura`、`reddust` 或 `mobSpellAmbient`                              |
| `particleChance` | 否   | 0.0 到 1.0          | `0.00625`        | 其密度，計算方式與現代生態域相同：每刻嘗試 16 格方塊內約 667 個位置，以及 32 格方塊內再多 667 個，每個不是完整方塊的位置，都以此機率顯示粒子 |
| `particleColor`  | 否   | 十六進位顏色        | 無               | 接受色調的粒子的色調：`reddust`、`mobSpell` 與 `mobSpellAmbient`                                                                             |

`ambience` 區段賦予維度自己的音樂、聲音與飄浮粒子，就像現代生態域那樣。「粒子」視訊設定會像對原版粒子那樣使其變稀疏，而遊戲的洞穴音效仍會播放。

### 環境

*維度*

```json
{
  "environments": {
    "storm": {
      "sky": { "skyColor": "#4A5260", "fogColor": "#5A6070", "fogDensity": 0.5, "cloudColor": "#3A3F48", "lightSkyColor": "#B0B8D0" },
      "ambience": { "loopSound": "minecraft:weather.rain" }
    },
    "aurora": {
      "sky": { "aurora": { "color": "#40FF90" }, "starBrightness": 1.0 }
    },
    "swarm": {
      "spawning": { "surfaceNightMonsterRate": 4.0, "undergroundNightMonsterRate": 4.0, "monsterCap": 210, "weights": { "minecraft:zombie": 10, "minecraft:creeper": 0 } }
    },
    "harvest": {
      "growth": {
        "crops": 2.0, "saplings": 2.0, "mushrooms": 2.0, "grass": 2.0, "animals": 2.0, "breeding": 2.0,
        "byBlock": { "minecraft:wheat": 4.0, "minecraft:melon_stem": 0.0, "#treeSapling": 0.5 },
        "tooltip": "here",
        "waiver": { "blocks": ["minecraft:glass", "#blockGlass"], "within": 6, "scale": 1.0, "kinds": ["crops", "saplings"], "clear": false },
        "water": { "within": 4, "fluids": ["minecraft:water"], "scale": 0.0, "farmland": true },
        "sneak": { "chance": 0.25, "radius": 3, "height": 1, "blocks": ["minecraft:wheat", "#treeSapling"], "except": ["minecraft:carrots"], "mode": "bonemeal", "ticks": 1, "hunger": 1, "cooldown": 10, "most": 64, "particles": true, "sound": false, "gameModes": ["survival", "adventure"], "items": ["minecraft:wooden_hoe"], "equipment": { "head": "minecraft:leather_helmet" }, "enchantment": "minecraft:unbreaking", "damage": 1, "grass": false, "toggle": true }
      }
    },
    "bloodmoon": {
      "layered": true,
      "fade": 100,
      "sky": { "skyColor": "#5A1010", "fogColor": "#401010" },
      "mobs": [
        { "entities": ["minecraft:skeleton"], "effectPool": { "chance": 0.45, "effects": [{ "potion": "minecraft:speed", "weight": 3 }, { "potion": "minecraft:strength", "weight": 3 }, { "potion": "minecraft:regeneration", "weight": 2 }, { "potion": "minecraft:invisibility" }] } },
        { "entities": ["#monster", "minecraft:zombie"], "except": ["minecraft:husk"], "health": 2.0, "damage": 1.5, "speed": 1.2, "fireImmune": true, "vanish": true, "effects": [{ "potion": "minecraft:resistance", "amplifier": 1 }], "equipment": { "head": { "item": "minecraft:iron_helmet", "dropChance": 0.0 }, "mainhand": { "item": "minecraft:iron_sword" } } },
        { "entities": ["minecraft:wolf"], "targets": ["minecraft:player"] }
      ]
    },
    "bounty": {
      "loot": { "minecraft:entities/cow": "mypack:entities/rich_cow", "minecraft:chests/simple_dungeon": "mypack:chests/bounty" },
      "trades": [{ "profession": "minecraft:farmer", "career": "farmer", "level": 1, "buy": { "item": "minecraft:wheat", "min": 10 }, "sell": { "item": "minecraft:emerald" } }]
    },
    "longnight": {
      "rules": { "dayLength": 48000, "weather": "thunder", "difficulty": "hard", "sleep": false, "weatherSpeed": 2.0, "localDifficulty": 4.0, "wakeAt": 1000 }
    },
    "eclipse": {
      "rules": { "daylight": 0.0 },
      "spawning": { "minDistance": 16 }
    },
    "deepwinter": {
      "rules": { "snow": { "place": "any", "freeze": "any", "whenDry": true } }
    },
    "thaw": {
      "rules": { "snow": { "melt": "always", "meltChance": 0.25, "meltBlocks": ["minecraft:snow_layer", "minecraft:ice"] } }
    },
    "spring": {
      "rules": { "snow": { "chill": 0.7, "melt": "always", "meltArea": "loaded", "meltChance": 4 }, "thunderSpeed": 2.0 }
    },
    "siege": {
      "raids": { "every": 72000, "start": "mypack:raid", "waves": 2.0, "points": 2.0 }
    },
    "desertheat": {
      "biomes": ["minecraft:desert"],
      "sky": { "skyColor": "#E0A050", "fogColor": "#D8B070" }
    },
    "market": {
      "structures": ["Village", "plot:mypack:smithy"],
      "spawning": { "monsterCap": 0 }
    }
  }
}
```

`environments` 讓維度提供其他外觀，可在遊戲進行中切換。每個環境都是一組疊加在維度自身鍵之上的 `sky` 與 `ambience` 鍵：省略的鍵沿用維度的值，`sun` 或 `aurora` 這類物件會與維度的物件合併，`cloudLayers` 或 `bodies` 這類清單則會取代維度的清單。設定 `sun`、`moon`、`bodies` 或 `stars` 會啟用[天空渲染器](#天空渲染器)，而 `renderSky`、`renderClouds` 與 `renderWeather` 則可關閉並再次開啟原版渲染。環境還可以提供[時間 `windows`](#time-區段)，重疊時會優先於維度自身的時間視窗。環境中無法在此改變 `dayLength`：環境中的 `time.dayLength` 會被忽略並在日誌中記錄錯誤，下方的 `rules.dayLength` 才是用於此的鍵。

`/rdplserver environment <dimension> <name>` 把維度切換到某個環境，`default` 則恢復它自己的外觀；單獨使用 `/rdplserver environment` 會列出每個有環境的維度以及它目前使用的環境。此指令需要權限等級 2，因此函式可以執行它：[卡片規則](08-game-modes.md#卡片)的 `runs`、計分的回合或輪次、突襲或指令方塊都能這樣改變天空，可以在一天中的某個時刻、某一天、玩了一段時間之後或任何其他觸發時進行。維度以其 `id` 中的數字指定。使用中的環境會隨世界一起儲存，因此重新啟動後仍會保留，伺服器會在每位玩家加入時、以及環境改變時向所有人傳送它。[時間窗口](#time-區段)仍會疊加在它之上生效。

`layered` 為 `true` 的環境不會取代正在使用的全維度環境（例如季節）：它像帶 `biomes` 的環境一樣在旁邊啟用，覆蓋整個維度或自己的 `biomes`。它省略的鍵取自下層環境，因此只給出 `skyColor` 的血月保留季節的色調，只給出 `crops` 的保留季節的 `saplings`。`fade` 是環境啟用時霧的濃度、霧的顏色與太陽顏色逐漸出現、停用時逐漸消退所用的刻數；預設值 `0` 會一次改變。

帶有 `biomes` 的環境只在這些生態域中生效。`/rdplserver environment <dimension> <name>` 會在整個維度所用的環境之外額外開啟它，`/rdplserver environment <dimension> <name> off` 則再次關閉它；對整個維度所用的環境使用 `off`，會讓維度恢復它自己的外觀。可以同時開啟多個，它們的生態域重疊時，最後開啟的那個優先。站在其某個生態域中的玩家會看到它，其他地方的維度看起來和之前一樣。每個使用中的環境都以同樣的方式列出、儲存和傳送。

環境也可以指定 `structures`，可與 `biomes` 並用或取代 `biomes`，寫法與[卡片規則](08-game-modes.md#卡片)的 `structures` 相同：`Village`、`Temple` 等遊戲內建結構、資源包自訂的結構名稱，或資源包村莊地塊的 `plot:<id>`。此時它只涵蓋位於其中某個結構內的地點；若同時設定 `biomes` 與 `structures`，則只涵蓋同時符合兩者的地點。方塊的判定結果只計算一次，並保留到世界的村莊改變或伺服器重新啟動為止。只有伺服器端的鍵（`spawning`、`growth`、`mobs`、`loot`、`trades`、`rules` 與 `raids`）會依 `structures` 生效；這類環境的 `sky` 和 `ambience` 不依地點顯示，因為客戶端不知道結構的位置。

環境還可以帶一個 `spawning` 區段，在環境開啟期間改變維度中的自然生成。其中的速率鍵與上限鍵，名稱和含義與[生成](09-control-2.md#生成)相同，並會取代世界與生態域的值。`weights` 依倍數調整某個指定生物被選中的頻率：`10` 表示機率高出十倍，`0` 表示它不再自行生成。帶有 `biomes` 時，該區段只在這些生態域中生效；多個環境重疊的地方，由最後開啟的那個決定，與天空相同。上限和原版一樣，在整個維度範圍內統計該生物種類，但只在該區段生效的地方限制新的生成。該區段沒有寫出的鍵沿用通常的值。關閉環境會立刻結束這一切：已經生成的生物會保留。速率在世界的生成速率生效的任何地方都適用，包括生怪磚生成的生物；上限和權重只影響自然生成，生怪蛋與指令永遠不受影響。

環境還可以帶一個 `growth` 區段，在環境開啟期間加快或減慢維度中的生長。`crops` 涵蓋農作物、南瓜與西瓜的莖、可可豆、地獄疣、甘蔗、仙人掌、歌萊花，以及任何透過 Forge 作物生長事件生長的模組植物；`saplings` 涵蓋長成樹的樹苗；`animals` 決定幼年動物長大的速度；`breeding` 決定繁殖過的動物多久後能再次繁殖，設為 `0` 時，餵食的動物不再生出幼崽。每個值都是 `0` 到 `100` 的倍數：`1` 是通常速度，`0.5` 是一半，`2` 是兩倍，`0` 表示停止。大於 1 時，遊戲每次選中某株植物生長，它都會獲得額外的生長機會，因此光照、土壤和水仍然有影響。骨粉、餵食與指令永遠不受影響。帶有 `biomes` 時，該區段只在這些生態域中生效；多個環境重疊的地方，由最後開啟的那個決定，與天空相同。該區段沒有寫出的鍵沿用通常的速度。關閉環境會立刻恢復通常速度；已經長出的部分保持不變。

在 `growth` 裡，`byBlock` 為單一作物或樹苗方塊，或為一組方塊，設定速度，取代 `crops` 或 `saplings` 的值：鍵是 `minecraft:wheat` 這樣的方塊 ID，或用 `#名稱` 表示礦物辭典名稱，例如 `#treeSapling`，值是 `0` 到 `100` 的數字。方塊 ID 優先於 `#名稱`，兩個 `#名稱` 都符合時，先寫的那個生效。`#名稱` 在第一次用到時才查找，對應該礦物辭典條目裡物品所屬的方塊。種子的名稱，例如 `#cropWheat`，會對應到它所種下的作物。`tooltip` 會在種子、樹苗或作物物品上顯示速度：`here` 顯示持有者所在環境的速度，`year` 還會替維度的每個季節多加一行，預設的 `off` 什麼也不顯示。`waiver` 會提高頭上有列出方塊的植物的速度，例如冬季作物上方的玻璃：只要 `blocks` 中的某個方塊位在植物正上方 `within` 格以內，該植物就會依 `kinds` 所列的種類，以 `scale` 而不是環境的速度生長。開啟 `clear` 後，植物與列出的方塊之間不能有完全不透明的方塊，所以中間有一層石半磚屋頂時，這項例外就會失效。動物和繁殖從不使用 `byBlock` 和 `waiver`。

`water` 會讓它覆蓋的植物需要附近有列出的流體。不寫 `blocks` 時，它覆蓋每個作物方塊和莖方塊（包括整合包的作物），以及每個樹苗方塊（包括整合包的樹苗）；仙人掌、甘蔗、地獄疣、紫頌果、可可豆和其他模組的植物，只有在 `blocks` 中寫明時才會被覆蓋，`except` 則可以把方塊再排除在外。當 `fluids` 中的某種流體位於植物左右 `within` 格以內、上下 `height` 層以內的方塊時，該植物即視為有水。流體依 Forge 的流體名稱查找，所以 `mymod:molten` 查找的是流體 `molten`；流動的水視為水源，`flowing: false` 則只計算水源方塊。`shape` 為 `box` 或 `diamond`。沒有找到水時，植物的速度（來自環境、`byBlock` 或 `waiver`）會乘以 `scale`：預設的 `0` 讓它停止生長，`0.25` 則讓它以四分之一的速度生長。`farmland` 會把植物下方的濕潤耕地方塊當作水，`rain` 則把落在植物上的雨當作水；開啟 `waiver` 後，處於環境自身 `waiver` 覆蓋下的植物不需要水。開啟 `bonemeal` 後，對沒有水的被覆蓋植物使用骨粉會被拒絕，骨粉也不會被消耗。開啟 `breaks` 後，沒有水的被覆蓋植物會在遊戲下一次選中它生長時脫落並掉落戰利品，而不只是停止生長。未載入區塊中的植物既不會被拖慢，也不會被破壞。RDPL 從不把原版作物變為含水狀態，所以站在水裡的植物不算有水。Dynamic Trees 的樹苗依它們自己的程式碼生長，因此 `water` 從不改變它們的生長，也從不破壞它們；列在 `blocks` 中的樹苗只受 `bonemeal` 影響。`tooltip` 設為 `true` 後，手持的種子或樹苗會顯示持有者所在位置是否找到水。

在 `growth` 裡，`sneak` 讓玩家蹲下時催生周圍的植物。玩家每次在地面上開始蹲下，距離其左右 `radius` 格、上下 `height` 格以內的每株植物都有 `chance` 的機率生長，最多 `most` 株，由近到遠。`mode` 為 `bonemeal` 時，植物如同被施了骨粉一樣生長，不受光照影響；為 `tick` 時，它會獲得 `ticks` 次隨機刻（預設一次），仍受光照和其他生長規則約束，通常比骨粉慢。`mode` 為 `auto` 時，能吃骨粉的植物以骨粉方式生長，其他會隨機刻的植物（甘蔗、仙人掌、成熟的莖等）獲得 `ticks` 次隨機刻，最多 16 次，這也是 `tick` 模式的隨機刻次數上限。不設 `blocks` 時，植物為作物、莖、可可豆、下界疣和樹苗（包括 Dynamic Trees 的樹苗）；`blocks` 可改用方塊 ID 列表或 `#名稱`（礦物辭典名稱，例如 `#treeSapling`）取代這一預設範圍，`except` 列出即使被 `blocks` 或預設範圍選中也永不生長的方塊。在該環境中生長速度為 `0` 的植物（透過 `crops`、`saplings`、`byBlock` 或 `waiver` 設定）不會因蹲下而生長，其他速度不改變這一點。`hunger` 讓每次生長了東西的蹲下消耗相應的飢餓值點數，直接從飢餓值中扣除，玩家飢餓值低於它時蹲下會被忽略；創造模式玩家不消耗。`cooldown` 是同一玩家兩次計入的蹲下之間的最少遊戲刻數，因此按住按鍵或快速連按不會多長出植物。`particles` 在每株生長的植物上顯示骨粉火花，`sound` 加入草的音效（1.12.2 沒有骨粉音效），`gameModes` 限定哪些遊戲模式計入，旁觀者永遠不計入。`items` 讓蹲下只在任一手中持有匹配物品時計入，`equipment` 只在列出的每個槽位都有匹配物品時計入，`enchantment` 還要求每件匹配物品都帶有該附魔；每生長一株植物，`damage` 會從這些物品上扣除相應的耐久度，創造模式玩家的物品不扣耐久。`grass` 讓副手持草方塊的玩家把範圍內的泥土以 `chance` 的機率變為草。`toggle` 允許每位玩家用 `/rdplserver sneak on` 和 `/rdplserver sneak off` 為自己開啟或關閉此效果（不帶參數則切換）；選擇會被記住，只有 `toggle` 不為 `true` 時，該命令才只回報效果已關閉。`radius` 最大可達 16，範圍越大開銷越大，因此 `most` 仍會限制每次蹲下生長的植物數量。它只在伺服器或整合伺服器上生效，假玩家（以玩家身分運作的機器）永遠不計入。

環境還可以帶一個 `mobs` 區段，在該環境開啟期間改變維度中的生物，適合血月之類的事件。`entities` 依 ID 指定要改變的生物，或依類別以 `#monster`、`#creature`、`#ambient`、`#water_creature` 或 `#skeleton` 指定；省略時涵蓋所有怪物。`except` 以同樣的形式列出該區段不改變的生物，且只有被 `entities` 涵蓋的生物才會受其影響。`fireImmune` 設為 `true` 時，只要該環境開啟，生物就不會因陽光、火焰或岩漿而著火。`mobs` 也可以是此類物件的清單，每個物件有各自的 `entities`；生物會採用清單中第一個涵蓋它的物件。`health`、`damage` 和 `speed` 分別乘以生物的最大生命值、近戰攻擊傷害和行走速度；生物的目前生命值會隨最大值一起變化。`equipment` 會在生物空著的欄位放入一件物品，並指定它死亡時掉落的機率。生物採用哪個環境，取決於它生成或載入時所站的位置，而且每次切換環境時，所有已載入的生物都會重新判定一次；`biomes` 和重疊的處理方式與天空相同。只要該環境保持開啟，生物就保留這些改變，重新啟動後也一樣。環境關閉時，生物的生命值、傷害和速度恢復原樣，環境給予的裝備如果還在生物身上，就會被收回。`effects` 會在環境開啟期間為每個生物提供藥水效果，每個效果包含一個 `potion` id 與一個 `amplifier`（0 為一級），且不顯示粒子；已有該藥水效果的生物會保留自己的效果，不死生物則不會獲得再生或中毒。環境關閉時效果即消失。`effectPool` 的作用與 `effects` 類似，但每個生物最多只會獲得一種效果，從池中隨機挑選，而 `chance` 決定生物是否會獲得效果。`vanish` 設為 `true` 時，環境關閉時，或生物在環境結束後才載入時，生物會像消失一樣不掉落物品而直接消失；永遠不會消失的生物，例如用命名牌命名或撿過物品的生物，則會保留並恢復正常。`targets` 列出環境開啟期間生物會追獵的實體 id，包括 `minecraft:player`，因此設定 `"targets": ["minecraft:player"]` 的狼會把玩家當作目標並露出紅眼。只有具備自身攻擊能力的行走生物，例如狼、蜘蛛或殭屍，才會執行此設定，且已馴服的生物永遠不會。環境關閉時，生物會放棄追獵，狼也會平靜下來。箭、火球和爆炸的傷害不變，玩家也永遠不會被改變。

環境還可以帶有 `loot` 區段，在環境開啟期間把一張戰利品表換成另一張：生物掉落、釣魚、進度獎勵，以及世界生成的箱子和運輸礦車。箱子在第一次打開時才被填充，所以由那一刻開啟的環境決定裡面的內容。把一張表對應到 `minecraft:empty`，就什麼都不會掉落。`trades` 區段按[交易](04-crafting-loot-and-trade.md#交易)的格式列出交易；它提到的職業的村民，在環境開啟期間會提供這些交易（最高到自己的等級）來取代自己原有的交易，環境關閉後則恢復自己的交易。每個村民兩份都會保留：已完成的交易、售罄的交易和補貨，會在環境回來時從原處繼續，重新啟動之後也一樣。列出的每個職業都要給出 1 級交易，否則該職業的新村民沒有任何交易可提供。流浪商人不會被改變。`biomes` 和重疊的處理與天空相同。

環境還可以帶一個 `rules` 區段，在環境開啟期間改變世界的運作方式。`dayLength` 會像 [`time.dayLength`](#time-區段) 一樣拉長白天；`weather` 把天氣固定為 `clear`、`rain` 或 `thunder`；`weatherSpeed` 讓該維度的天氣來去得更快或更慢，`0` 表示維持原狀；`thunderSpeed` 只調整雷雨之間的平靜期，因此 `2` 會讓暴風雨約為原本兩倍的頻率，`0` 則使任何暴風雨都無法開始，而已經在進行中的暴風雨會照常進行。把它放在每個季節的環境中，可讓每個季節有自己的雷雨：涵蓋整個維度的季節環境會為該季節設定它，而受 `biomes` 限制的季節環境則無法設定。若沒有 `weather.cycle`，它會加快主世界的天氣，其他維度共用主世界的天氣。`difficulty` 在此處取代世界的難度，優先於 `worldDifficulty`；`localDifficulty` 設定局部難度，範圍 `0` 到 `6.75`，決定怪物以盔甲生成或撿起物品的頻率。`sleep` 設為 `false` 時，任何人都無法睡覺，已經睡著的人會醒來；`wakeAt` 設定一夜睡眠結束的時間，它只在主世界移動時鐘，如同原版的跳過功能。`daylight` 決定伺服器將太陽視為多亮，範圍 `0` 到 `1`：設為 `0` 時，伺服器把白天視為夜晚，因此不死生物不再燃燒，怪物會在地表生成，床可以使用，而日光感測器會降到夜間的輸出。若要讓床保持關閉，請在同一個 `rules` 中將 `sleep` 設為 `false`。玩家看到的天空不變；若要讓它變暗，請使用環境的 `sky` 鍵。`sleep`、`localDifficulty` 和 `snow` 對 `biomes` 和重疊的處理與天空相同；其餘的鍵涵蓋整個維度，因此帶有 `biomes` 的環境若設定了其中一個，會在記錄中留下紀錄並忽略該鍵。若維度的 `precipitation` 為 `false`，其 `weather` 設為 `rain` 或 `thunder` 也會被記錄並忽略。關閉環境會立即還原一切；天氣則會在幾秒內逐漸恢復。

在 `rules` 中，`snow` 決定環境開啟期間雪在何處堆積、水在何處結冰。`place` 和 `freeze` 各自取四個值之一。`default` 保留維度的 `weather.snow` 或 `weather.freeze`，以及原版的寒冷生態域判定。`biome` 保留寒冷生態域判定，但忽略維度 `weather` 區塊中的 `false`。`any` 讓每個生態域都能積雪或結冰，無論多溫暖，同樣忽略那個 `false`。`never` 則停止。`chill` 會在高度降溫（如原版）之後，再把每個生態域的溫度降低該數值，供雪和冰使用，因此模組生態域即使未列出也能在冬天下雪。原版在溫度低於 0.15 時下雪：平原為 0.8，森林 0.7，針葉林 0.25，因此 `chill` 為 0.7 時平原會下雪，而 0.5 時只有該處的高地會下雪。之後雪花會取代雨落下。較大的 `chill` 也會使沙漠和其他乾燥生態域下雪。雪仍只會在下雨時堆積，水在晴天也會結冰，如原版一樣；仍需要露天、方塊光照低於 10，以及雪能停留的地面。`whenDry` 為 `true` 時，即使不下雨，雪也會在每位玩家周圍、遊戲會對方塊進行隨機刻的範圍內堆積，速率大致與下雨時相當。`melt: always` 會在同一範圍內，不論光照或生態域如何，融化每根立柱頂部的 `meltBlocks` 方塊。雪層每次減少一層，冰會變成水，若維度的 `waterVaporizes` 為 `true` 則會消失。清單中的其他方塊，例如 `minecraft:snow`，會被移除。`meltArea: loaded` 時，融化會涵蓋維度中每個已載入的區塊，無論玩家是否在附近，取代玩家周圍的區域；它永遠不會融化與未載入區塊相鄰的立柱。`meltChance` 決定立柱融化的速度：設為 `1` 時，大約與下雨為它增加一層的頻率相當，設為 `16` 時則為該頻率的十六倍，預設值則為 `1` 時速率的十六分之一。`melt: always` 時，`whenDry` 不起作用。不會有任何內容被儲存：環境關閉時，融化會停在當下，已融化或已堆積的部分保持不變。

環境還可以帶一個 `skyEvents` 清單，在環境開啟期間取代該維度的[天空事件](#天空事件)；空清單則會將其關閉。

環境還可以帶一個 `raids` 區塊，在環境開啟期間改變維度中的[突襲](08-game-modes.md#突襲)。給出 `every` 後，每位玩家會統計自己在環境開啟的地方度過的刻數。計數達到 `every` 時，`start` 中列出的某個突襲會在該玩家身邊開始，就像他帶著該突襲的 `omen` 一樣：在他所處的村莊中，或者在突襲帶有 `anywhere` 時在他周圍。若突襲無法在那裡開始，計數保持滿值，時鐘每秒再試一次。任何開始的突襲都會把其 `reach` 範圍內每位玩家的計數重置為 0，因此 `every` 是兩次突襲之間的最短間隔。`waves` 和 `points` 會乘以在該環境下開始的每個突襲的波數和積分，由 `omen` 觸發的和由 `/rdplserver raid` 觸發的也包括在內。兩者都會四捨五入，突襲至少有一波；超出突襲自身清單的末尾後，它的最後一波會再次到來。突襲會保留開始時的波數和積分，即使環境之後關閉也是如此，它們會隨突襲一起儲存。有 `biomes` 時，時鐘按玩家所在位置判斷，波數和積分按突襲的中心判斷。多個環境重疊的地方，由最後開啟的那個決定。沒有環境給出 `every` 的地方計數暫停，計數隨玩家儲存，每個維度一個。

| 鍵                                                     | 必填               | 值                                         | 預設                                        | 作用                                                                                                                                                                                                                                                                                                |
| ------------------------------------------------------ | ------------------ | ------------------------------------------ | ------------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `environments.<name>`                                  | 否                 | 物件                                       | 無                                          | 一個環境。名稱為一個單字，除 `default` 外皆可                                                                                                                                                                                                                                                       |
| `environments.<name>.biomes`                           | 否                 | 生態域名稱清單                             | 所有生態域                                  | 生態域名稱，例如 `minecraft:desert`，或 `#TYPE` 表示 Forge 生態域類型，例如 `#SNOWY`。這樣環境只在這些生態域中生效                                                                                                                                                                                  |
| `environments.<name>.layered`                          | 否                 | true 或 false                              | `false`                                     | `true`：環境啟用後不占用正在使用的季節或其他全維度環境的位置，而是疊在其上。它省略的鍵，無論屬於 `sky` 或 `ambience`、`growth` 或 `spawning`，還是整個 `mobs`、`loot`、`trades` 或 `raids` 區塊，都保留下層環境的值。覆蓋整個維度或自己的 `biomes`。這類環境的 `rules` 遵循帶 `biomes` 的環境的規則 |
| `environments.<name>.fade`                             | 否                 | 刻數的整數，0 到 1200                      | `0`                                         | 環境啟用時天空出現、停用時消退所用的刻數（疊加的環境或生態域環境在玩家看到它開始或結束時漸變）。漸變的是霧的濃度與顏色以及太陽顏色；天空的其他鍵都一次改變。`0` 全部一次改變                                                                                                                        |
| `environments.<name>.sky`                              | 否                 | 物件                                       | 無                                          | [`sky` 區段](#sky-區段)中的鍵，但世界載入時只設定一次的鍵除外：`hasSkyLight`、`surfaceWorld`、`respawn`、`respawnDimension`、`spawning`、`nether`、`beds`、`waterVaporizes`、`groundLevel`、`movementFactor`、`fixedTime` 與 `ambientLight`                                                         |
| `environments.<name>.ambience`                         | 否                 | 物件                                       | 無                                          | [`ambience` 區段](#ambience-區段)中的鍵                                                                                                                                                                                                                                                             |
| `environments.<name>.time.windows`                     | 否                 | 物件清單                                   | 無                                          | 加在維度自身之前的[時間視窗](#time-區段)。此處不得設定其他 `time` 鍵                                                                                                                                                                                                                                |
| `environments.<name>.spawning`                         | 否                 | 物件                                       | 無                                          | [生成](09-control-2.md#生成)中的速率鍵和上限鍵，加上 `weights` 和 `minDistance`                                                                                                                                                                                                                     |
| `environments.<name>.spawning.weights`                 | 否                 | 實體 ID 對應倍數的物件                     | 無                                          | 調整該生物在其所在的每個生成清單中的權重；`0` 表示它不會自然生成                                                                                                                                                                                                                                    |
| `environments.<name>.spawning.minDistance`             | 否                 | 數字，0 到 128                             | 原版的 24                                   | 世界生成的生物可以出現在距玩家最近的位置，以方塊計                                                                                                                                                                                                                                                  |
| `environments.<name>.growth`                           | 否                 | 物件                                       | 無                                          | `crops`、`saplings`、`mushrooms`、`grass`、`animals` 與 `breeding` 的速度                                                                                                                                                                                                                           |
| `environments.<name>.growth.crops`                     | 否                 | 數字，0 到 100                             | `1`                                         | 農作物生長速度；`0` 表示停止                                                                                                                                                                                                                                                                        |
| `environments.<name>.growth.saplings`                  | 否                 | 數字，0 到 100                             | `1`                                         | 樹苗生長速度；`0` 表示停止                                                                                                                                                                                                                                                                          |
| `environments.<name>.growth.mushrooms`                 | 否                 | 數字，0 到 100                             | `1`                                         | 小蘑菇擴散的速度；`0` 表示停止                                                                                                                                                                                                                                                                      |
| `environments.<name>.growth.grass`                     | 否                 | 數字，0 到 100                             | `1`                                         | 草方塊擴散到泥土上的速度；`0` 表示停止。黑暗中的草仍會變回泥土。高草沒有自己的生長速度，只能用骨粉擴散，因此由 `grass` 涵蓋                                                                                                                                                                         |
| `environments.<name>.growth.animals`                   | 否                 | 數字，0 到 100                             | `1`                                         | 幼年動物長大的速度；`0` 表示一直保持幼年                                                                                                                                                                                                                                                            |
| `environments.<name>.growth.breeding`                  | 否                 | 數字，0 到 100                             | `1`                                         | 繁殖後等待時間流逝的速度；`0` 表示無法繁殖                                                                                                                                                                                                                                                          |
| `environments.<name>.growth.byBlock`                   | 否                 | 方塊 ID 或 `#名稱` 對應數值的物件          | 無                                          | 單一作物或樹苗方塊，或一組方塊的速度，取代 `crops` 或 `saplings`。方塊 ID 優先於 `#名稱`；兩個 `#名稱` 都符合時先寫的生效；`#名稱` 是礦物辭典名稱                                                                                                                                                   |
| `environments.<name>.growth.tooltip`                   | 否                 | `"off"`、`"here"`、`"year"`                | `"off"`                                     | 在種子、樹苗和作物物品上顯示速度：`here` 為持有者所在的環境，`year` 再為每個季節加一行                                                                                                                                                                                                              |
| `environments.<name>.growth.waiver`                    | 否                 | 物件                                       | 無                                          | 植物上方有列出的方塊時，取代該植物的生長速度                                                                                                                                                                                                                                                        |
| `environments.<name>.growth.waiver.blocks`             | 有 `waiver` 時必填 | 方塊 ID 或 `#名稱` 的清單                  | 無                                          | 會計入的方塊                                                                                                                                                                                                                                                                                        |
| `environments.<name>.growth.waiver.within`             | 否                 | 1 到 64 的整數                             | `8`                                         | 在植物上方尋找多少格                                                                                                                                                                                                                                                                                |
| `environments.<name>.growth.waiver.scale`              | 否                 | 0 到 100 的數字                            | `1`                                         | 例外生效時代替使用的速度                                                                                                                                                                                                                                                                            |
| `environments.<name>.growth.waiver.kinds`              | 否                 | `crops`、`saplings` 的清單                 | 兩者                                        | 例外涵蓋哪些種類                                                                                                                                                                                                                                                                                    |
| `environments.<name>.growth.waiver.clear`              | 否                 | `true` 或 `false`                          | `false`                                     | `true` 要求植物與列出的方塊之間沒有完全不透明的方塊；`false` 無論中間隔著什麼都算數                                                                                                                                                                                                                 |
| `environments.<name>.growth.sneak`                     | 否                 | 物件                                       | 無                                          | 玩家蹲下時催生附近的植物；以下各鍵都是選填的                                                                                                                                                                                                                                                        |
| `environments.<name>.growth.sneak.chance`              | 否                 | 大於 0 且至多為 1 的數                     | `0.25`                                      | 每次蹲下時一株植物生長的機率                                                                                                                                                                                                                                                                        |
| `environments.<name>.growth.sneak.radius`              | 否                 | 整數，1 到 16                              | `3`                                         | 玩家左右兩側各延伸的格數                                                                                                                                                                                                                                                                            |
| `environments.<name>.growth.sneak.height`              | 否                 | 整數，0 到 2                               | `1`                                         | 玩家腳部上方和下方延伸的格數                                                                                                                                                                                                                                                                        |
| `environments.<name>.growth.sneak.blocks`              | 否                 | 方塊 ID 或 `#名稱` 的列表                  | 作物和樹苗                                  | 會生長的植物，取代預設範圍（`#名稱` 為礦物辭典名稱）                                                                                                                                                                                                                                                |
| `environments.<name>.growth.sneak.except`              | 否                 | 方塊 ID 或 `#名稱` 的列表                  | 無                                          | 永不生長的方塊                                                                                                                                                                                                                                                                                      |
| `environments.<name>.growth.sneak.mode`                | 否                 | `"bonemeal"`、`"tick"`、`"auto"`           | `"bonemeal"`                                | 骨粉生長、隨機刻，或能用骨粉時用骨粉、其他情況用隨機刻                                                                                                                                                                                                                                              |
| `environments.<name>.growth.sneak.ticks`               | 否                 | 整數，1 到 16                              | `1`                                         | `tick` 和 `auto` 模式下每株植物的隨機刻次數                                                                                                                                                                                                                                                         |
| `environments.<name>.growth.sneak.hunger`              | 否                 | 數，0 到 20                                | `0`                                         | 每次生長了東西的蹲下所消耗的飢餓值點數；低於它時蹲下被忽略                                                                                                                                                                                                                                          |
| `environments.<name>.growth.sneak.cooldown`            | 否                 | 整數，4 到 600                             | `10`                                        | 兩次計入的蹲下之間的遊戲刻數                                                                                                                                                                                                                                                                        |
| `environments.<name>.growth.sneak.most`                | 否                 | 整數，1 到 256                             | `64`                                        | 每次蹲下最多生長的植物數                                                                                                                                                                                                                                                                            |
| `environments.<name>.growth.sneak.particles`           | 否                 | `true` 或 `false`                          | `true`                                      | `true`：生長的植物上顯示骨粉火花。`false`：不顯示火花                                                                                                                                                                                                                                               |
| `environments.<name>.growth.sneak.sound`               | 否                 | `true` 或 `false`                          | `false`                                     | `true`：生長的植物上播放草的音效（1.12.2 沒有骨粉音效）。`false`：不播放音效                                                                                                                                                                                                                        |
| `environments.<name>.growth.sneak.gameModes`           | 否                 | `survival`、`creative`、`adventure` 的列表 | 三者皆是                                    | 計入蹲下的遊戲模式                                                                                                                                                                                                                                                                                  |
| `environments.<name>.growth.sneak.items`               | 否                 | 物品 ID 或 `#名稱` 的列表                  | 無                                          | 僅當任一手中持有匹配物品時蹲下才計入（`#名稱` 為物品標籤）                                                                                                                                                                                                                                          |
| `environments.<name>.growth.sneak.equipment`           | 否                 | 槽位到物品 ID 或 `#名稱` 的物件            | 無                                          | 列出的每個槽位（`head`、`chest`、`legs`、`feet`、`mainhand`、`offhand`）都必須有匹配物品                                                                                                                                                                                                            |
| `environments.<name>.growth.sneak.enchantment`         | 否                 | 附魔 ID                                    | 無                                          | 每件匹配物品都必須帶有該附魔                                                                                                                                                                                                                                                                        |
| `environments.<name>.growth.sneak.damage`              | 否                 | 整數，0 到 64                              | `0`                                         | 每生長一株植物，從每件匹配物品上扣除的耐久度                                                                                                                                                                                                                                                        |
| `environments.<name>.growth.sneak.grass`               | 否                 | `true` 或 `false`                          | `false`                                     | `true`：副手持草方塊時，範圍內的泥土變為草。`false`：不會                                                                                                                                                                                                                                           |
| `environments.<name>.growth.sneak.toggle`              | 否                 | `true` 或 `false`                          | `false`                                     | `true`：玩家可以用 `/rdplserver sneak` 為自己開關此效果。`false`：玩家無法切換此效果                                                                                                                                                                                                                |
| `environments.<name>.growth.water`                     | 否                 | 物件                                       | 無                                          | 讓作物和樹苗需要附近有列出的流體；沒有這一項時什麼都不會改變                                                                                                                                                                                                                                        |
| `environments.<name>.growth.water.within`              | 否                 | 1 到 16 的整數                             | `4`                                         | 左右方向上查找流體的格數                                                                                                                                                                                                                                                                            |
| `environments.<name>.growth.water.fluids`              | 否                 | 流體 ID 的列表                             | `["minecraft:water"]`                       | 計入的流體，依 Forge 流體名稱；流動的水視為水源。沒有可用的流體時退回為水                                                                                                                                                                                                                           |
| `environments.<name>.growth.water.kinds`               | 否                 | `crops`、`saplings` 的列表                 | 兩者                                        | 哪些種類需要水                                                                                                                                                                                                                                                                                      |
| `environments.<name>.growth.water.blocks`              | 否                 | 方塊 ID 或 `#名稱` 的列表                  | 作物、莖和樹苗                              | 寫出後，只有這些方塊需要水，取代通常的作物、莖和樹苗                                                                                                                                                                                                                                                |
| `environments.<name>.growth.water.except`              | 否                 | 方塊 ID 或 `#名稱` 的列表                  | 無                                          | 永遠不需要水的方塊                                                                                                                                                                                                                                                                                  |
| `environments.<name>.growth.water.scale`               | 否                 | 0 到 1 的數字                              | `0`                                         | 沒有找到水時乘以速度；`0` 表示停止生長                                                                                                                                                                                                                                                              |
| `environments.<name>.growth.water.flowing`             | 否                 | `true` 或 `false`                          | `true`                                      | `true`：流動的流體方塊也計算在內。`false`：只計算流體的水源方塊                                                                                                                                                                                                                                     |
| `environments.<name>.growth.water.height`              | 否                 | 0 到 4 的整數                              | `1`                                         | 植物上下各查找多少層                                                                                                                                                                                                                                                                                |
| `environments.<name>.growth.water.shape`               | 否                 | `"box"`、`"diamond"`                       | `"box"`                                     | `box` 在植物周圍查找方形區域，`diamond` 查找菱形區域                                                                                                                                                                                                                                                |
| `environments.<name>.growth.water.farmland`            | 否                 | `true` 或 `false`                          | `false`                                     | `true` 時，植物下方的濕潤耕地方塊算作水，前提是 `fluids` 中有水。`false`：濕潤耕地不算作水                                                                                                                                                                                                          |
| `environments.<name>.growth.water.rain`                | 否                 | `true` 或 `false`                          | `false`                                     | `true` 時，落在植物上的雨算作水。`false`：雨不算作水                                                                                                                                                                                                                                                |
| `environments.<name>.growth.water.bonemeal`            | 否                 | `true` 或 `false`                          | `false`                                     | `true` 時，對沒有水的被覆蓋植物使用骨粉會被拒絕，且不消耗骨粉。`false`：照常對它使用骨粉                                                                                                                                                                                                            |
| `environments.<name>.growth.water.waiver`              | 否                 | `true` 或 `false`                          | `false`                                     | `true` 時，環境的 `waiver` 適用於該植物時不需要水。`false`：仍需要水                                                                                                                                                                                                                                |
| `environments.<name>.growth.water.breaks`              | 否                 | `true` 或 `false`                          | `false`                                     | `true` 時，沒有水的被覆蓋植物會在遊戲下一次選中它生長時脫落，並掉落戰利品。`false`：沒有水的被覆蓋植物不受影響                                                                                                                                                                                      |
| `environments.<name>.mobs`                             | 否                 | 物件或物件清單                             | 無                                          | 環境開啟期間改變生物                                                                                                                                                                                                                                                                                |
| `environments.<name>.mobs.entities`                    | 否                 | 實體 ID 或類別的清單                       | `["#monster"]`                              | ID，如 `minecraft:zombie`，或 `#monster`、`#creature`、`#ambient`、`#water_creature`、`#skeleton`                                                                                                                                                                                                   |
| `environments.<name>.mobs.except`                      | 否                 | 實體 ID 或類別的清單                       | 無                                          | 即使 `entities` 涵蓋，該區段也不改變的生物                                                                                                                                                                                                                                                          |
| `environments.<name>.mobs.fireImmune`                  | 否                 | 布林值                                     | `false`                                     | `true`：環境開啟期間生物不會著火                                                                                                                                                                                                                                                                    |
| `environments.<name>.mobs.health`                      | 否                 | 大於 0 的數字                              | `1`                                         | 乘以最大生命值                                                                                                                                                                                                                                                                                      |
| `environments.<name>.mobs.damage`                      | 否                 | 0 或更大的數字                             | `1`                                         | 乘以近戰攻擊傷害                                                                                                                                                                                                                                                                                    |
| `environments.<name>.mobs.speed`                       | 否                 | 0 或更大的數字                             | `1`                                         | 乘以行走速度；`0` 讓生物原地不動                                                                                                                                                                                                                                                                    |
| `environments.<name>.mobs.equipment`                   | 否                 | 欄位對應物品的物件                         | 無                                          | 欄位為 `mainhand`、`offhand`、`head`、`chest`、`legs`、`feet`；只填充空欄位                                                                                                                                                                                                                         |
| `environments.<name>.mobs.equipment.<slot>.item`       | 是                 | 物品 ID                                    | 無                                          | 給予的物品                                                                                                                                                                                                                                                                                          |
| `environments.<name>.mobs.equipment.<slot>.dropChance` | 否                 | 數字，0 到 1                               | `0.085`                                     | 生物死亡時物品掉落的機率                                                                                                                                                                                                                                                                            |
| `environments.<name>.mobs.effects`                     | 否                 | 物件清單                                   | 無                                          | 環境開啟期間，生物攜帶的藥水效果                                                                                                                                                                                                                                                                    |
| `environments.<name>.mobs.effects[].potion`            | 是                 | 藥水 id                                    | 無                                          | 效果，例如 `minecraft:resistance`                                                                                                                                                                                                                                                                   |
| `environments.<name>.mobs.effects[].amplifier`         | 否                 | 0 到 255 之間的整數                        | `0`                                         | 效果等級減一                                                                                                                                                                                                                                                                                        |
| `environments.<name>.mobs.effectPool`                  | 否                 | 物件                                       | 無                                          | 環境首次影響到生物時，一次性給每個生物最多一個從 `effects` 中隨機選出的效果；與 `effects` 一樣，持續時間與環境相同，已有該藥水效果的生物保留自己的                                                                                                                                                  |
| `environments.<name>.mobs.effectPool.chance`           | 否                 | 0 到 1 的數                                | `1`                                         | 生物從池中獲得效果的機率。`0.45` 會讓 55% 的生物沒有效果                                                                                                                                                                                                                                            |
| `environments.<name>.mobs.effectPool.effects`          | 是                 | 物件清單                                   | 無                                          | 效果池。每個項目接受 `potion`（必填）、`amplifier`（0 到 255，預設 `0`）與 `weight`（從 1 起的整數，預設 `1`）；依權重比例選出一個項目                                                                                                                                                              |
| `environments.<name>.mobs.vanish`                      | 否                 | true 或 false                              | `false`                                     | `true`：環境結束時生物會消失，除非這些生物永不消失                                                                                                                                                                                                                                                  |
| `environments.<name>.mobs.targets`                     | 否                 | 實體 id 清單                               | 無                                          | 環境開啟期間，生物會追獵的生物或 `minecraft:player`                                                                                                                                                                                                                                                 |
| `environments.<name>.loot`                             | 否                 | 表 ID 到表 ID 的物件                       | 無                                          | 環境開啟期間，把列出的每張表換成指定的表                                                                                                                                                                                                                                                            |
| `environments.<name>.trades`                           | 否                 | 交易列表                                   | 無                                          | 項目格式同[交易](04-crafting-loot-and-trade.md#交易)；所列職業的村民只提供這些交易，最高到其等級                                                                                                                                                                                                    |
| `environments.<name>.trades[].profession`              | 是                 | 職業 ID                                    | 無                                          | `career`、`level`、`buy`、`buySecondary`、`sell`、`maxUses` 的格式同[交易](04-crafting-loot-and-trade.md#交易)                                                                                                                                                                                      |
| `environments.<name>.rules`                            | 否                 | 物件                                       | 無                                          | 環境開啟期間的世界規則                                                                                                                                                                                                                                                                              |
| `environments.<name>.rules.dayLength`                  | 否                 | 大於 0 的整數                              | 維度自身的值                                | 一天的長度，僅限整個維度                                                                                                                                                                                                                                                                            |
| `environments.<name>.rules.weather`                    | 否                 | 字串                                       | 無                                          | 固定為 `clear`、`rain` 或 `thunder`，僅限整個維度                                                                                                                                                                                                                                                   |
| `environments.<name>.rules.weatherSpeed`               | 否                 | 數字，0 到 100                             | `1`                                         | 天氣變化的快慢，僅限整個維度                                                                                                                                                                                                                                                                        |
| `environments.<name>.rules.thunderSpeed`               | 否                 | 0 到 100 之間的數字                        | `1`                                         | 雷雨之間的平靜期消退的速度；`0` 則不會開始平靜期；只作用於整個維度，因此在沒有 `biomes` 的季節環境中是每個季節各自計算                                                                                                                                                                              |
| `environments.<name>.rules.difficulty`                 | 否                 | `peaceful`…`hard`                          | 無                                          | 難易度，僅限整個維度                                                                                                                                                                                                                                                                                |
| `environments.<name>.rules.localDifficulty`            | 否                 | 數字，0 到 6.75                            | 原版的值                                    | 局部難易度                                                                                                                                                                                                                                                                                          |
| `environments.<name>.rules.sleep`                      | 否                 | 布林值                                     | `true`                                      | `true`：玩家可以睡覺。`false`：任何人都無法睡覺                                                                                                                                                                                                                                                     |
| `environments.<name>.rules.wakeAt`                     | 否                 | 整數，0 到 23999                           | `0`                                         | 睡眠結束的時間，僅限整個維度                                                                                                                                                                                                                                                                        |
| `environments.<name>.rules.gameRules`                  | 否                 | 遊戲規則對應值的物件                       | 無                                          | 環境開啟期間的遊戲規則，只作用於整個維度；管理員儲存的 `/gamerule` 變更優先                                                                                                                                                                                                                         |
| `environments.<name>.rules.daylight`                   | 否                 | 0 到 1 之間的數字                          | `1`                                         | 依伺服器判定的太陽亮度進行縮放；`0` 會讓白天對生物、床與感測器而言都視為夜晚，只作用於整個維度                                                                                                                                                                                                      |
| `environments.<name>.rules.rain`                       | 否                 | `default`、`never`、`always`               | `default`                                   | 環境開啟期間哪裡下雨；跟隨 `biomes`。`never`：這裡不會下雨。`always`：只要世界在下雨，這裡無論什麼生態域都會下雨，且不會變成雪。天氣本身不變                                                                                                                                                        |
| `environments.<name>.rules.snow`                       | 否                 | 物件                                       | 無                                          | 環境開啟期間的雪和冰；跟隨 `biomes`                                                                                                                                                                                                                                                                 |
| `environments.<name>.rules.snow.place`                 | 否                 | `default`, `biome`, `any`, `never`         | `default`                                   | 雪在哪裡積累：按維度設定、僅按寒冷生物群系判定、每個生物群系、或哪裡都不積                                                                                                                                                                                                                          |
| `environments.<name>.rules.snow.freeze`                | 否                 | `default`, `biome`, `any`, `never`         | `default`                                   | 水在哪裡結冰，同上                                                                                                                                                                                                                                                                                  |
| `environments.<name>.rules.snow.whenDry`               | 否                 | 布林值                                     | `false`                                     | `true`：即使不下雨，雪也會在玩家周圍積累。`false`：雪只在下雨時積累                                                                                                                                                                                                                                 |
| `environments.<name>.rules.snow.melt`                  | 否                 | `never`, `always`, `warm`                  | `never`                                     | `always` 會在玩家周圍融化 `meltBlocks`，不論光照或生物群系。`warm` 只在計入高度和 `chill` 後溫度不低於 0.15 的地方融化，因此高山頂會保留積雪                                                                                                                                                        |
| `environments.<name>.rules.snow.meltChance`            | 否                 | 大於 0、至多 16 的數字                     | `0.0625`                                    | 立柱融化的速度；`1` 為降雨落雪的速率                                                                                                                                                                                                                                                                |
| `environments.<name>.rules.snow.meltArea`              | 否                 | `players`、`loaded`                        | `players`                                   | `players` 會在玩家周圍融化；`loaded` 會在每個已載入的區塊中融化                                                                                                                                                                                                                                     |
| `environments.<name>.rules.snow.chill`                 | 否                 | 0 到 2.5 之間的數字                        | `0`                                         | 降低每個生態域對雪與冰的溫度，高度計算方式與原版相同                                                                                                                                                                                                                                                |
| `environments.<name>.rules.snow.meltBlocks`            | 否                 | 方塊 ID 清單                               | `["minecraft:snow_layer", "minecraft:ice"]` | 融化的內容：雪層減少一層，冰變成水（有 `waterVaporizes` 時直接消失），其他方塊被移除                                                                                                                                                                                                                |
| `environments.<name>.raids`                            | 否                 | 物件                                       | 無                                          | 改變突襲：`every`、`start`、`waves` 和 `points`                                                                                                                                                                                                                                                     |
| `environments.<name>.raids.every`                      | 否                 | 大於 0 的整數                              | 無                                          | 玩家在此度過多少刻後，突襲在其身邊開始。需要 `start`                                                                                                                                                                                                                                                |
| `environments.<name>.raids.start`                      | 有 `every` 時是    | 突襲 id 或其清單                           | 無                                          | 時鐘發起的突襲，或時鐘從中隨機選取的突襲清單                                                                                                                                                                                                                                                        |
| `environments.<name>.raids.waves`                      | 否                 | 數字，大於 0，最大 100                     | `1`                                         | 乘以突襲派出的波數                                                                                                                                                                                                                                                                                  |
| `environments.<name>.raids.points`                     | 否                 | 數字，0 到 100                             | `1`                                         | 乘以獲勝的突襲發放的積分                                                                                                                                                                                                                                                                            |

環境中的任何其他鍵，或上面列出的 `sky` 鍵，都會被忽略並在記錄中留下錯誤。以資源包已不再定義的環境儲存的世界，會恢復維度自身的外觀。

### 季節

*維度*

季節就是環境，`seasons` 依年週期開啟和關閉維度的環境。

```json
{
  "seasons": {
    "days": 2,
    "order": ["spring", "summer", ["autumn", "autumnlocal"], "winter"]
  },
  "environments": {
    "spring": { "growth": { "crops": 1.5 } },
    "summer": { "rules": { "weather": "clear" } },
    "autumn": { "sky": { "grassTint": "#E0A040", "foliageTint": "#FF8020" } },
    "autumnlocal": { "biomes": ["plains"], "sky": { "grassTint": "#E0A040", "foliageTint": "#FF0000" } },
    "winter": { "growth": { "crops": 0.0 }, "sky": { "snowColor": "#D8E8FF" } }
  }
}
```

生態域可以用 `tracks` 形成各自的循環，而 `exclude` 會讓某些生態域不受季節影響：

```json
{
  "seasons": {
    "days": 2,
    "order": ["spring", "summer", "autumn", "winter"],
    "tracks": [
      { "biomes": ["#SANDY", "#JUNGLE", "#MESA", "#SAVANNA"], "days": 4, "order": ["dry", "wet"] }
    ],
    "exclude": ["#OCEAN", "#RIVER", "#MUSHROOM"]
  },
  "environments": {
    "dry": { "growth": { "crops": 0.0, "byBlock": { "minecraft:wheat": 1.0, "minecraft:melon_stem": 1.0 } } },
    "wet": { "growth": { "crops": 1.5 } }
  }
}
```

`order` 的每一項給出一個環境名稱，或一組一起切換的名稱清單，各項輪流生效，每項持續 `days` 天，輪完一圈後重新開始。清單中只能有一個涵蓋整個維度的環境，其餘的需要 `biomes`，如上面的 `autumnlocal`。`environments` 區塊必須位於同一個維度檔案中。

`start` 是循環向前偏移的整數天數，預設為 `0`：設為 `"start": 2` 且 `"days": 2` 時，世界的第 0 天已位於 `order` 的第二項，年度進度也隨之位移。負數則向後偏移。

```json
{
  "seasons": { "days": 2, "start": 2, "order": ["spring", "summer"] }
}
```

`clock` 決定季節以什麼來計算天數。`worldTime` 為預設值，即主世界的時鐘，因此指令或床只要改變時間，也會改變季節。`totalTime` 計算世界已運行的刻數，`/time set` 與睡覺都不會改變它。`ownDay` 使用 RDPL 隨世界一起儲存、每個維度各一份的專屬天數計數器：主世界每次跨日時它前進一天；`/time set` 或 `/time add` 跳過數天時不會改變它，但睡過的一夜會計為一天。尚無計數器的世界會從當天開始計算。

```json
{
  "seasons": { "days": 2, "clock": "ownDay", "order": ["spring", "summer", "autumn", "winter"] }
}
```

一天等於主世界時鐘的 24000 刻，與卡片觸發器 `day` 計算的天相同，不論季節設在哪個維度。第 0 天開始第一個季節。無論維度是否已載入，伺服器每秒檢查一次：季節更替時，它關閉上一個季節的環境，開啟下一個季節的環境，並在日誌中寫下 `Dimension X enters the season 'name' on day N`，名稱取該項的第一個名字。它只會更動 `order` 中列出的名稱。

移動時鐘的指令或床也會移動季節，世界載入時進入其所在日對應的季節。使用 ownDay 時，季節由儲存的計數器決定，世界載入時也會進入該季節。手動切換的環境會保持到下一次季節更替。生態域環境疊加在維度自身的設定上，而不是季節上，因此需要保留的色調必須在其中重複寫出。`rules.weatherSpeed` 只在主世界或帶有 `weather.cycle` 的維度中生效。

| 鍵                        | 必填              | 值                                 | 預設           | 作用                                                                                          |
| ------------------------- | ----------------- | ---------------------------------- | -------------- | --------------------------------------------------------------------------------------------- |
| `seasons`                 | 否                | 物件                               | 無             | 依年週期開啟和關閉維度的環境                                                                  |
| `seasons.days`            | 有 `seasons` 時是 | 大於 0 的整數                      | 無             | 每個季節持續的天數                                                                            |
| `seasons.start`           | 否                | 整數                               | 0              | 循環向前偏移的天數；負數則向後偏移                                                            |
| `seasons.clock`           | 否                | `worldTime`、`totalTime`、`ownDay` | `worldTime`    | 季節以什麼來計算天數：主世界的時間、世界已運行的刻數，或其專屬的已儲存天數計數器              |
| `seasons.order`           | 有 `seasons` 時是 | 環境名稱或名稱清單組成的清單       | 無             | 季節的先後順序。清單項目會讓其中的環境一起切換                                                |
| `seasons.tracks`          | 否                | 物件清單                           | 無             | 具有各自循環的生態域，取代 `order`                                                            |
| `seasons.tracks[].biomes` | 有 track 時必填   | 生態域名稱清單                     | 無             | 生態域名稱，例如 `minecraft:desert`，或 Forge 生態域類型的 `#TYPE`。此 track 只涵蓋這些生態域 |
| `seasons.tracks[].days`   | 否                | 大於 0 的整數                      | `seasons.days` | track 中每個季節持續的天數                                                                    |
| `seasons.tracks[].order`  | 有 track 時必填   | 環境名稱清單，或名稱清單的清單     | 無             | track 中依序輪替的季節。每個名稱都是沒有 `biomes`、且沒有其他 order 或 track 指定的環境       |
| `seasons.exclude`         | 否                | 生態域名稱清單                     | 無             | 季節不改變作物生長速度，也不改變草、樹葉與樺木色調的生態域                                    |
| `seasons.excludeRules`    | 否                | 布林值                             | `false`        | `true`：季節的 `rules`、`spawning` 與 `raids` 同樣不套用於被排除的生態域。`false`：則會套用   |

track 會為其指定的生態域提供各自的循環，取代主要的 `order`：track 的各項輪流進行，每項持續 track 的 `days` 天，不受主循環影響，且 track 環境只涵蓋 track 的生態域。其名稱必須是同一個維度檔案中、沒有自身 `biomes` 的環境，且不得出現在主 `order` 或其他 track 中。track 環境只會在維度的其他環境區塊沒有自身設定的部分保留原樣：在其生態域中，它會整體取代該季節的 `growth`、`rules`、`sky` 等設定，因此沒有 `rules` 的 track 環境不會在那裡帶來季節性的降雪；有 `growth` 的則會把作物限制在其列出的植物，如同上方的 `byBlock`。若兩個環境涵蓋同一生態域，則最後開啟的那個生效，天空設定亦然。track 與 `order` 依相同的時鐘運作；季節時鐘、感測器、`year` 提示與 `season` 卡片設定只讀取 `order`。

`exclude` 列出生態域（以名稱或 `#TYPE` 指定，與 `biomes` 相同），在這些生態域中季節環境不套用於植物生長，也不套用於草、樹葉與樺木色調：無論是季節環境本身、track 或生態域環境的季節，都不會提供生長速度加成，並且只使用一般的生態域顏色。維度自身的色調，以及手動切換的環境仍會生效，天空仍依季節如常運作。季節的 `rules`、`spawning` 與 `raids` 區段仍會生效，除非 `excludeRules` 為 `true`：此時被排除的生態域也不會從季節取得其中任何一項。`exclude` 優先於同一生態域被 track 指定的情況。

```json
{
  "seasons": { "days": 2, "order": ["spring", "winter"], "exclude": ["#OCEAN"], "excludeRules": true }
}
```

### 季節時鐘

*物品*

帶有 `seasonClock` 的物品就是季節時鐘。它的模型透過兩個謂詞讀取季節，按右鍵會告訴持有者目前是哪個季節、是這個季節的第幾天。

`<namespace>/items/*.json`

```json
{
  "seasonClock": { "dimension": "rdpl:overworldlike", "message": true },
  "variants": {
    "clock": {
      "meta": 0,
      "maxSize": 1
    }
  }
}
```

它的模型 `assets/mypack/models/item/season_clock.json` 為四個季節各配一格畫面：

```json
{
  "parent": "item/generated",
  "textures": { "layer0": "mypack:items/clock_spring" },
  "overrides": [
    { "predicate": { "rdpl:year": 0.25 }, "model": "mypack:item/clock_summer" },
    { "predicate": { "rdpl:year": 0.5 }, "model": "mypack:item/clock_autumn" },
    { "predicate": { "rdpl:year": 0.75 }, "model": "mypack:item/clock_winter" }
  ]
}
```

| 鍵                      | 必填 | 值            | 預設             | 作用                                                                                            |
| ----------------------- | ---- | ------------- | ---------------- | ----------------------------------------------------------------------------------------------- |
| `seasonClock`           | 否   | `true` 或物件 | 無               | 讓物品成為季節時鐘。`true` 讀取持有者所在的維度                                                 |
| `seasonClock.dimension` | 否   | 維度註冊名稱  | 持有者所在的維度 | 顯示哪個維度的季節                                                                              |
| `seasonClock.message`   | 否   | 布林值        | `true`           | `true`：按右鍵會告訴持有者目前的季節和這是該季節的第幾天。`false`：按右鍵不會告訴持有者任何資訊 |

| 謂詞          | 值            | 作用                                                                               |
| ------------- | ------------- | ---------------------------------------------------------------------------------- |
| `rdpl:year`   | 0 到 1 的小數 | 一年過了多少：季節序號加上該季節已過天數的比例，再除以季節數。維度沒有季節時為 0   |
| `rdpl:season` | 從 0 起的整數 | 季節序號，`order` 的第一項為 0。可以依季節而不是依比例挑選畫面。維度沒有季節時為 0 |

覆寫在謂詞達到其值時生效，符合條件的最後一項勝出，所以要由小到大排列，與定位指南針使用 `angle` 的做法相同。維度沒有季節時，訊息會這樣告訴持有者。

### 季節感測器

*方塊*

類型為 `seasonSensor` 的方塊會依維度的季節輸出紅石訊號，比較器讀到的也是同一個數。它每 100 刻查看一次時鐘。

`<namespace>/blocks/*.json`

```json
{
  "type": "seasonSensor",
  "material": "rock",
  "creativeTab": "redstone",
  "seasonSensor": {
    "dimension": "rdpl:overworldlike",
    "output": { "spring": 3, "summer": 6, "autumn": 9, "winter": 12 }
  },
  "variants": { "season_sensor": { "meta": 0, "hardness": 1.0, "resistance": 5 } }
}
```

在冬季輸出 15、其他每個季節輸出 0 的感測器，是包可為四季各建一個的四種之一：

```json
{ "seasonSensor": { "output": { "winter": 15 }, "others": 0 } }
```

它的方塊狀態 `assets/mypack/blockstates/season_sensor.json` 為 0 到 15 的每個強度各寫一項：

```json
{
  "variants": {
    "power=0": { "model": "mypack:season_sensor_0" },
    "power=1": { "model": "mypack:season_sensor_1" },
    "power=15": { "model": "mypack:season_sensor_15" }
  }
}
```

| 鍵                       | 必填           | 值                                | 預設               | 作用                                                                                                                                           |
| ------------------------ | -------------- | --------------------------------- | ------------------ | ---------------------------------------------------------------------------------------------------------------------------------------------- |
| `seasonSensor`           | 使用該類型時是 | 物件                              | 無                 | 依季節輸出紅石訊號的方塊                                                                                                                       |
| `seasonSensor.dimension` | 否             | 維度註冊名稱                      | 方塊自己所在的維度 | 讀取哪個維度的季節                                                                                                                             |
| `seasonSensor.output`    | 否             | 物件，季節名稱對應 1 到 15 的強度 | 在各季節間平均分配 | 每個季節的強度。省略的季節會得到 `others` 的值；若未設定 `others`，則得到 `(序號 + 1) * 15 / 季節數` 無條件捨去的值，四個季節就是 3、7、11、15 |
| `seasonSensor.others`    | 否             | 0 到 15 之間的數字                | 在各季節間平均分配 | `output` 未列出的每個季節的強度。`0` 會讓感測器只在所列的季節中開啟                                                                            |

強度就是方塊狀態 `power`，所以方塊狀態要為它的 16 個值各寫一個變體。變體名稱必須正好是 `power=0` 到 `power=15`：此方塊沒有其他屬性，因此不需要 `blocks=` 或 `variant=` 部分。沒有季節的維度會讓它維持為 0。`output` 裡的季節以其 `order` 項目中第一個環境的名稱來稱呼。

## Galacticraft 天體

*世界*

`<namespace>/celestial/*.json` 與 `<namespace>/dimensions/*.json` 的 `galacticraft` 區段

安裝 Galacticraft 後，資源包可以把自己的星系、行星、衛星、小行星帶與太空站放上 Galacticraft 星圖，並讓資源包維度成為火箭可以飛往的地方。沒有 Galacticraft 時，這一切都會被跳過：`celestial/` 檔案被忽略，帶有 `galacticraft` 區段的維度不會被登錄，日誌會說明。

天體在地圖上的名稱取自資源包的語言檔案，使用 Galacticraft 所用的鍵：`solarsystem.<name>`、`star.<name>`、`planet.<name>`、`moon.<name>`，太空站則為 `satellite.<name>`。子星系使用 `planet.<name>`，小行星帶在恆星周圍使用 `planet.<name>`，在行星、子星系或衛星周圍則使用 `moon.<name>`。銀河系使用 `galaxy.<name>`，顯示在銀河系清單中，以及其星系的上方。

### 星系與僅地圖天體

*Galacticraft 天體*

`<namespace>/celestial/*.json`

這裡的檔案是一個星系、一個子星系，或是出現在地圖上但無處可降落的行星或衛星。

```json
{
  "kind": "system",
  "name": "ember",
  "galaxy": "milky_way",
  "galaxyImage": "mypack:textures/gui/ember_galaxy.png",
  "requires": ["mypack"],
  "mapPosition": [0.9, -0.5],
  "star": {
    "name": "ember",
    "icon": "galacticraftcore:textures/gui/celestialbodies/sun.png",
    "relativeSize": 1.2
  }
}
```

```json
{
  "kind": "planet",
  "name": "ash",
  "parent": "ember",
  "icon": "galacticraftcore:textures/gui/celestialbodies/mercury.png",
  "relativeSize": 0.5,
  "distance": 1.4,
  "orbitTime": 2.5,
  "ring": "mypack:textures/gui/ash_ring.png",
  "ringSize": 2.5,
  "tier": 3
}
```

```json
{
  "kind": "subsystem",
  "name": "kindle",
  "parent": "ember",
  "relativeSize": 0.6,
  "distance": 2.2,
  "orbitTime": 6,
  "galaxyspace": { "starType": "dwarf", "starColor": "red" }
}
```

```json
{
  "kind": "moon",
  "name": "clinker",
  "parent": "kindle"
}
```

| 鍵            | 必填     | 值                                      | 預設         | 作用                                                                                                                |
| ------------- | -------- | --------------------------------------- | ------------ | ------------------------------------------------------------------------------------------------------------------- |
| `kind`        | 是       | `system`、`planet`、`subsystem`、`moon` |              | 檔案要建立的東西                                                                                                    |
| `galaxy`      | 否       | 字串，`a-z`、`0-9` 與 `_`               | `milky_way`  | 星系所屬的銀河系。尚未被任何星系用過的名稱會開啟一個新的銀河系，擁有自己的地圖                                      |
| `galaxyImage` | 否       | 材質路徑                                | 銀河系的圖片 | 銀河系在銀河系清單中的圖塊。由該銀河系的第一個星系決定；僅在安裝 GalaxySpace 時讀取                                 |
| `mapPosition` | 星系必填 | `[x, y]` 或 `[x, y, z]`                 |              | 星系在銀河地圖上的位置。Galacticraft 會將數值乘以 500，太陽的外軌道約為 0.33，因此近距離的星系應使用小於 1 的數值。 |
| `star`        | 否       | [地圖鍵](#地圖鍵)的物件                 |              | 星系的恆星，畫在其中心                                                                                              |
| `requires`    | 否       | 清單，內容為模組 id 或資源包命名空間    | 無           | 除非全部都存在，否則會跳過此檔案                                                                                    |

這裡的行星、子星系或衛星採用[地圖鍵](#地圖鍵)，其 `tier` 預設為 `0`。它們在所有星系之後才放上地圖，先子星系，再行星，最後衛星，因此每個天體都可以環繞同一資源包中的天體運行。

安裝 GalaxySpace 後，AsmodeusCore 的銀河地圖會列出每個含有星系的銀河系並在它們之間切換，一次只繪製一個銀河系，因此 `mapPosition` 只在自己的銀河系內有意義。位於火箭出發地以外之銀河系中的天體，需要最高的火箭等級。Galacticraft 自己的地圖沒有銀河系切換功能：不論星系屬於哪個銀河系，它都一起繪製，銀河系只會顯示為星系上方的名稱。

衛星或小行星帶可以把另一顆衛星指定為 `parent`。它在銀河地圖上環繞那顆衛星運行，其軌道環以該衛星為中心，並在選取那顆衛星時顯示，就像選取行星時會顯示它的衛星一樣。它所指定的衛星可以來自任何 `celestial/` 檔案或維度，順序不限。

子星系是環繞星系之恆星運行的第二顆恆星。Galacticraft 把它視為行星，所以它像行星一樣運行，但地圖以太陽圖示繪製它，其等級永遠是 `-1`，且它沒有維度，因此沒有火箭能飛往那裡。只有衛星或小行星帶可以把它指定為 `parent`；這樣做的行星或太空站不會出現在地圖上，日誌會說明原因。安裝 GalaxySpace 後，AsmodeusCore 的地圖把它視為恆星，並在它周圍繪製其 `galaxyspace` `starColor` 的光暈。

### 地圖鍵

*Galacticraft 天體*

每個天體，不論是 `celestial/` 檔案、星系的 `star` 或維度的 `galacticraft` 區段，都用這些鍵把自己放在地圖上。

`<namespace>/celestial/*.json`

```json
{
  "kind": "planet",
  "name": "ash",
  "parent": "ember",
  "icon": "galacticraftcore:textures/gui/celestialbodies/mercury.png",
  "relativeSize": 0.5,
  "distance": 1.4,
  "scaledDistance": 1.4,
  "orbitTime": 2.5,
  "phaseShift": 1.2,
  "ring": "mypack:textures/gui/ash_ring.png",
  "ringSize": 2.5,
  "ringColor": "19E599",
  "tier": 3
}
```

| 鍵               | 必填             | 值                     | 預設                                                | 作用                                                                                                                                                                                                                                                |
| ---------------- | ---------------- | ---------------------- | --------------------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`           | 否               | 字串                   | 檔案名稱                                            | 天體的名稱，其語言鍵與每一個 `parent` 都使用它                                                                                                                                                                                                      |
| `parent`         | 衛星或太空站必填 | 名稱                   | 行星、子星系或小行星帶為 `sol`                      | 行星或子星系所環繞的星系，衛星所環繞的行星、子星系或衛星，太空站所環繞的行星或衛星，或小行星帶所環繞的星系、行星、子星系或衛星                                                                                                                      |
| `icon`           | 否               | 材質路徑               | Galacticraft 的火星、月球、太陽、小行星或太空站圖示 | 地圖上的圖片                                                                                                                                                                                                                                        |
| `relativeSize`   | 否               | 浮點數                 | `1.0`，衛星或太空站為 `0.2667`                      | 它在地圖上的大小                                                                                                                                                                                                                                    |
| `distance`       | 否               | 浮點數                 | `1.0`，衛星為 `13`，太空站為 `9`                    | 環繞的距離有多遠                                                                                                                                                                                                                                    |
| `scaledDistance` | 否               | 浮點數                 | `distance`                                          | 對 RDPL 天體而言不會產生任何看得見的變化。Galacticraft 的地圖只按 `distance` 放置和排列天體。唯一讀取它的是 AsmodeusCore，它用兩者之間的差值，在環顏色為其自身標記值之一的天體周圍繪製一圈環帶，而十六進位的 `ringColor` 永遠不可能是這些標記值之一 |
| `orbitTime`      | 否               | 浮點數，年             | `1.0`，衛星為 `100`，太空站為 `20`                  | 在地圖上繞行一圈所需的時間。負值為反向運行                                                                                                                                                                                                          |
| `phaseShift`     | 否               | 浮點數，弧度           | `0`，太空站則相互錯開                               | 在軌道上的起始位置。沒有此鍵的太空站，會從環繞同一行星的最後一座太空站（包含其衛星的太空站）之後 2.4 弧度處開始，因此沒有兩座會位於同一位置                                                                                                         |
| `spin`           | 否               | 浮點數，單位為每秒度數 | `0`                                                 | 讓圖示在地圖上繞其中心順時針旋轉，與天空天體的 `spin` 一致。負值則反向旋轉。`ring` 不會隨之轉動                                                                                                                                                     |
| `ring`           | 否               | 材質路徑               | 無                                                  | 僅限行星或衛星。只含環的圖片，以傾斜視角呈現且寬大於高，繪製在地圖上天體的周圍，位於其後方與前方，GalaxySpace 繪製土星就是如此。烘焙進 `icon` 的環會把行星擠進圖示的方形裡。指定此天體的[天空天體](#sky-區段)會顯示同樣的環                         |
| `ringSize`       | 否               | 浮點數                 | `2.5`                                               | 環的寬度，為天體在地圖上寬度的倍數                                                                                                                                                                                                                  |
| `ringFront`      | 否               | 字串                   | `bottom`                                            | `ring`（光環）圖片的哪一半從天體前面經過：`bottom`、`top`、`left` 或 `right`，另一半畫在天體後面。預設值適合寬大於高的斜置光環；接近直立、高大於寬的光環取 `left` 或 `right`，這樣圖片就能完整畫出。其他任何值都會記入記錄檔，並改用 `bottom`       |
| `ringColor`      | 否               | 十六進位顏色           | `19E599`                                            | 軌道線，在地圖繪製軌道線之處                                                                                                                                                                                                                        |
| `tier`           | 否               | 整數                   | 維度為 `1`，太空站取其母天體的，其餘為 `0`          | 地圖顯示它所需的火箭等級。安裝 GalaxySpace 時，AsmodeusCore 的地圖改依距離算出等級，環繞另一顆恆星的天體需要最高等級，除非 `config/AsmodeusCore/core.conf` 中的 `enableNewTierSystem` 已設為 `false`                                                |

### `galacticraft` 區段

*Galacticraft 天體*

`<namespace>/dimensions/*.json`

維度檔案中的 `galacticraft` 區段，會讓該維度自成一個行星或衛星，或成為[小行星帶](#小行星帶)或[太空站](#太空站)。區段之外的所有內容，包括天空、物理、時間與天氣，仍屬於該維度，不論有沒有 Galacticraft 都以同樣方式運作；區段只放 Galacticraft 會讀取的內容。

```json
{
  "id": 71,
  "sky": { "skyColor": "3A1A10", "sun": { "size": 18 } },
  "physics": { "gravity": 0.4, "fallDamage": 0.5 },
  "weather": {
    "cycle": { "maxStrength": 0.5 },
    "rain": { "particle": "smoke", "sound": "minecraft:block.lava.extinguish", "volume": 0.04, "interval": 20 }
  },
  "galacticraft": {
    "kind": "planet",
    "name": "cinder",
    "parent": "ember",
    "distance": 0.75,
    "tier": 2,
    "minTier": 2,
    "reachable": true,
    "landing": "balloons",
    "landingHeight": 700,
    "arrival": "departure",
    "exitHeight": 1000,
    "rocketGui": "mypack:textures/gui/cinder_rocket_gui.png",
    "checklist": ["equip_oxygen_suit", "thermal_padding"],
    "atmosphere": {
      "gases": ["CO2", "NITROGEN"],
      "breathable": false,
      "corrosive": true,
      "temperature": 3.0,
      "wind": 0.3,
      "density": 0.4
    },
    "meteorFrequency": 10,
    "fuelMultiplier": 0.9,
    "soundReduction": 2.5,
    "solarEnergy": 1.6,
    "netherPortals": false,
    "dungeon": { "spacing": 704, "chest": "mypack:chests/cinder_dungeon" }
  }
}
```

此區段採用[地圖鍵](#地圖鍵)，另外還有：

| 鍵                | 必填 | 值                                       | 預設                          | 作用                                                                                                                           |
| ----------------- | ---- | ---------------------------------------- | ----------------------------- | ------------------------------------------------------------------------------------------------------------------------------ |
| `kind`            | 否   | `planet`、`moon`、`asteroids`、`station` | `planet`                      | 維度是什麼                                                                                                                     |
| `reachable`       | 否   | 布林值                                   | `true`                        | `true`：火箭可以抵達它。`false`：它在地圖上，但沒有火箭會前往                                                                  |
| `minTier`         | 否   | 整數                                     | `tier`                        | 可降落的最低火箭等級                                                                                                           |
| `landing`         | 否   | `lander`、`parachute`、`balloons`        | `lander`                      | 玩家降落的方式。`balloons` 需要 Galacticraft Planets，沒有它時就是著陸艇。Galacticraft 的 `disableLander` 會強制為 `parachute` |
| `landingHeight`   | 否   | 浮點數                                   | `900`，降落傘為 `250`         | 玩家抵達時的高度                                                                                                               |
| `arrival`         | 否   | `departure`、`spawn`                     | `departure`                   | 降落在火箭起飛處的上方，或此維度出生點的上方                                                                                   |
| `exitHeight`      | 否   | 浮點數                                   | `-1`                          | 離開此維度的火箭在哪個高度離開。大於 `0` 時設定該高度；`-1` 沿用標準的 `1200`，在 Rubic 世界則是世界上限高度加 `944`           |
| `rocketGui`       | 否   | 材質路徑                                 | Galacticraft 主世界所用的那張 | 飛行畫面                                                                                                                       |
| `checklist`       | 否   | 清單，內容為字串                         | 無                            | 發射前顯示的 Galacticraft 檢查清單鍵                                                                                           |
| `meteorFrequency` | 否   | 浮點數                                   | 取自 `density`                | 流星墜落的稀有程度，每名玩家附近大約每 750 刻乘以此數值發生一次。`0` 會停止流星                                                |
| `fuelMultiplier`  | 否   | 浮點數                                   | `1.0`                         | 從這裡出發的火箭消耗的燃料                                                                                                     |
| `soundReduction`  | 否   | 浮點數                                   | 取自 `density`                | 這種空氣中聲音變小的程度                                                                                                       |
| `solarEnergy`     | 否   | 浮點數                                   | `1.0`                         | 太陽能板在此處的輸出                                                                                                           |
| `netherPortals`   | 否   | 布林值                                   | `false`                       | `true`：地獄傳送門會在此點燃。`false`：不會在此點燃                                                                            |

| `atmosphere` 鍵 | 必填 | 值                                                                                          | 預設                           | 作用                                                            |
| --------------- | ---- | ------------------------------------------------------------------------------------------- | ------------------------------ | --------------------------------------------------------------- |
| `gases`         | 否   | 清單，內容為 `NITROGEN`、`OXYGEN`、`CO2`、`WATER`、`METHANE`、`HYDROGEN`、`HELIUM`、`ARGON` | 無                             | 空氣。無即為真空，而火需要 `OXYGEN`                             |
| `breathable`    | 否   | 布林值                                                                                      | 有氧氣且無 CO2                 | `true`：玩家不穿太空服也能呼吸。`false`：需要穿太空服           |
| `corrosive`     | 否   | 布林值                                                                                      | `false`                        | `true`：在沒有護盾控制器時侵蝕護甲。`false`：不侵蝕護甲         |
| `temperature`   | 否   | 浮點數                                                                                      | `0`                            | Galacticraft 的熱等級。低於 0 為冷，高於 0 為熱；隔熱墊可以應對 |
| `wind`          | 否   | 浮點數                                                                                      | 有氣體時為 `1.0`，沒有則為 `0` | 使旗幟飄動並驅動風力發電                                        |
| `density`       | 否   | 浮點數                                                                                      | `1.0`                          | 空氣有多濃。它決定流星與音效的預設值                            |

| `dungeon` 鍵 | 必填 | 值         | 預設 | 作用                                    |
| ------------ | ---- | ---------- | ---- | --------------------------------------- |
| `spacing`    | 否   | 整數，方塊 | `0`  | Galacticraft 地城之間的距離。`0` 為沒有 |
| `chest`      | 否   | 戰利品表   | 無   | 其箱子中的戰利品                        |

Galacticraft 只在自己的地形中建造地城，因此 `dungeon` 只在有東西執行 Galacticraft 地城生成器的地方才有意義；RDPL 地形則不會。

雨在行星上的外觀與聲音，由維度自己的 [`weather.rain`](#weather-區段) 區段決定，如上方範例所示。

**由誰登錄維度。** 可到達之天體的維度由 Galacticraft 登錄，因此火箭與多人遊戲的用戶端都看得到；帶有 `reachable: false` 的則由 RDPL 登錄。如果天體無法被放置，原因是其母天體未知或名稱已被占用，該維度不會被登錄，日誌會說明原因。

### 小行星帶

*Galacticraft 天體*

`<namespace>/dimensions/*.json`

`galacticraft` 區段帶有 `kind: "asteroids"` 的維度是小行星帶：Galacticraft 自己的小行星場，在空無一物的虛空中生成。它需要 Galacticraft Planets 以及類型為 `void` 的 `terrain`；缺少任一項，該維度都不會被登錄，日誌會說明原因。

```json
{
  "id": 73,
  "terrain": { "type": "void" },
  "sky": {
    "skyColor": "000000",
    "fogColor": "000000",
    "starBrightness": 1.0,
    "renderClouds": false,
    "sunriseColors": false,
    "sun": { "size": 6 }
  },
  "physics": { "gravity": 0.1 },
  "time": { "dayLength": 24000 },
  "galacticraft": {
    "kind": "asteroids",
    "name": "slag",
    "parent": "ember",
    "distance": 1.75,
    "tier": 3,
    "landing": "lander",
    "landingHeight": 500,
    "arrival": "spawn",
    "dungeon": { "spacing": 704, "chest": "mypack:chests/slag_dungeon" },
    "beltWidth": 0.15
  }
}
```

小行星帶的 `parent` 是星系、行星、子星系或衛星。環繞星系時，它在地圖上如行星般呈現；環繞行星、子星系或衛星時，則如衛星般呈現。它採用 [`galacticraft` 區段](#galacticraft-區段)的所有鍵，下列這些除外，小行星帶會忽略它們：

| 鍵              | 在小行星帶中                                                             |
| --------------- | ------------------------------------------------------------------------ |
| `landing`       | 玩家抵達時位於最近小行星上的進入艙中，與 Galacticraft 自己的小行星帶相同 |
| `landingHeight` | 進入艙自行決定高度                                                       |
| `arrival`       | 進入艙挑選小行星                                                         |
| `dungeon`       | 資源包的小行星帶沒有廢棄基地                                             |

小行星帶另外還有一個自己的鍵，Galacticraft 的地圖與 AsmodeusCore 的地圖都會繪製：

| 鍵          | 必填 | 值     | 預設 | 作用                                                                                                                                                                                                                                 |
| ----------- | ---- | ------ | ---- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `beltWidth` | 否   | 浮點數 | `0`  | 小行星帶的區域在地圖上畫得多寬，單位與 `distance` 相同，以其軌道為中心，邊緣與填色使用 `ringColor`。`0` 則畫出單純的軌道線。Galacticraft 自己的小行星帶畫得是其距離的 0.08 倍寬。AsmodeusCore 的地圖只在其區域顯示開啟時才顯示該區域 |

天空、重力、時間與天氣是維度自己的鍵，與任何資源包行星相同。其中五項在小行星帶中的預設值不同，以配合 Galacticraft 自己的設定：

| 鍵                                   | 沒有它時                                                                         |
| ------------------------------------ | -------------------------------------------------------------------------------- |
| `sky.fogColor`                       | `000000`，因此霧與地平線是黑色                                                   |
| `sky.renderClouds`                   | `false`                                                                          |
| `sky.sunriseColors`                  | `false`，小行星帶沒有日落                                                        |
| `sky.sun`, `sky.bodies`, `sky.stars` | 繪製 Galacticraft 自己的小行星天空：一顆小小的白色太陽、沒有月亮，以及密集的星空 |
| `time.dayLength`                     | 沒有白天：太陽靜止在地平線上，永遠是白天                                         |

設定 `sun`、`bodies` 或 `stars` 中的任何一個，就會改畫資源包的天空，而 `sky.renderSky` 為 `false` 時仍然什麼都不畫。設定 `time.dayLength`（即使是 `24000`）或 `sky.fixedTime`，會讓小行星帶擁有自己的一天。

### 太空站

*Galacticraft 天體*

`<namespace>/dimensions/*.json`

`galacticraft` 區段帶有 `kind: "station"` 的維度檔案，讓玩家能透過 Galacticraft 自己的地圖按鈕與它自己的軌道維度，在火箭可抵達的任一行星或衛星（包括其他模組的）的軌道上建造太空站，前提是它還沒有自己的太空站。檔案描述的是太空站的種類，而不是單一太空站：玩家建造的每座太空站都是獨立的維度，由 Galacticraft 建立並保存。

```json
{
  "id": 80,
  "sky": {
    "skyColor": "000000",
    "starBrightness": 1.0,
    "renderSky": true,
    "renderClouds": true,
    "renderWeather": true,
    "sun": { "size": 12 }
  },
  "time": { "dayLength": 12000 },
  "galacticraft": {
    "kind": "station",
    "name": "cinder_station",
    "parent": "cinder",
    "tier": 2,
    "checklist": ["equip_oxygen_suit", "equip_parachute"],
    "showName": true,
    "recipe": {
      "ingotTin": 32,
      "ingotIron": 24,
      "minecraft:wool:14": 8
    }
  }
}
```

| 鍵          | 必填 | 值                 | 預設                          | 作用                                                                                                                                                                                                                                               |
| ----------- | ---- | ------------------ | ----------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `kind`      | 是   | `station`          |                               | 讓檔案成為太空站                                                                                                                                                                                                                                   |
| `parent`    | 是   | 名稱               |                               | 它環繞的行星或衛星：任何可抵達、且沒有自己太空站的天體，包括其他模組的。衛星的太空站在地圖上環繞該衛星，並在選取該衛星時顯示                                                                                                                       |
| `tier`      | 否   | 整數               | 母天體的                      | 到達太空站所需的火箭等級                                                                                                                                                                                                                           |
| `showName`  | 否   | 布林值             | `false`                       | `true`：地圖在 Galacticraft 寫 `Station: <owner>` 之處，會把每座太空站列在此檔案的 `name` 之下；擁有者那一行仍保留。擁有者重新命名的太空站會保留擁有者取的名稱。`false`：地圖只顯示 Galacticraft 的 `Station: <owner>` 那一行，不加此檔案的 `name` |
| `recipe`    | 否   | 成分對應數量的物件 | Galacticraft 自己的太空站配方 | 建造一座的花費。成分是礦物辭典名稱、`modid:item` 或 `modid:item:meta`                                                                                                                                                                              |
| `checklist` | 否   | 清單，內容為字串   | 無                            | 發射前顯示的 Galacticraft 檢查清單鍵                                                                                                                                                                                                               |

其餘[地圖鍵](#地圖鍵)決定太空站在地圖上的位置。`galacticraft` 區段中沒有其他內容適用：太空站採用 Galacticraft 自己的太空站空氣、重力與抵達方式。

在區段之外，除了 `physics` 以外，太空站只讀取下列維度鍵，沒有其他：

| 鍵                                                              | 沒有它時                                |
| --------------------------------------------------------------- | --------------------------------------- |
| `id`                                                            | 必填。太空站使用此 id 以及下一個 id     |
| `sky.skyColor`, `sky.fogColor`                                  | Galacticraft 的軌道顏色                 |
| `sky.starBrightness`                                            | Galacticraft 的軌道星星                 |
| `sky.sun`, `sky.bodies`, `sky.stars`                            | Galacticraft 的軌道天空，下方是其母天體 |
| `sky.renderSky`, `sky.renderClouds`, `sky.renderWeather`        | `true`                                  |
| `time.dayLength`                                                | `24000`                                 |
| `physics.gravity`、`physics.fallDamage`、`physics.arrowGravity` | 套用於檔案中的每個太空站，見下文        |

`physics` 列是「沒有其他」的唯一例外：物理程式會透過太空站的檔案查找其維度，因此由該檔案建造的每個太空站都會取得其 `physics` 數值。

**Id。** `id` 與 `id + 1` 是維度類型 id，不是太空站的維度；兩者都必須未被占用。每座建造的太空站在建造當下取得下一個空閒的維度 id，Galacticraft 把該 id、擁有者與太空站名稱保存在世界存檔中，因此太空站在重新啟動後仍在同一個 id。它的存檔資料夾屬於 Galacticraft，為 `DIM_SPACESTATION<id>`。

**每個天體一種太空站。** 已有太空站的行星或衛星，不論來自另一個資源包或另一個模組，都保留原有的太空站：第二個不會被登錄，日誌會說明。

### GalaxySpace 與 ExtraPlanets

*Galacticraft 天體*

`<namespace>/celestial/*.json` 與 `<namespace>/dimensions/*.json` 的 `galacticraft` 區段

兩個 Galacticraft 附加模組會讀取比 Galacticraft 更多的天體資訊。`galaxyspace` 物件可放在 `celestial/` 的行星或衛星、星系的 `star` 或維度的 `galacticraft` 區段中，安裝 GalaxySpace 時生效。`extraplanets` 物件只能放在維度的 `galacticraft` 區段中，安裝 ExtraPlanets 時生效。沒有該附加模組時，其物件不起作用，日誌會針對該天體說明一次，該天體仍會作為普通的 Galacticraft 天體建立。行星可以環繞 GalaxySpace 的星系，例如 `tauceti`、`barnards`、`acentauri` 或 `proxima`，不論有沒有這些物件。

```json
{
  "id": 72,
  "physics": { "gravity": 0.7 },
  "time": { "dayLength": 48000 },
  "galacticraft": {
    "name": "frost",
    "parent": "tauceti",
    "distance": 1.4,
    "tier": 5,
    "atmosphere": { "gases": ["NITROGEN", "METHANE"], "temperature": -2.5 },
    "galaxyspace": {
      "pressure": 30,
      "radiation": true,
      "class": "iceworld",
      "orbitEccentricity": [1.2, 0.9],
      "orbitOffset": [0.5, 0],
      "thermalVariation": 0.4,
      "solarWind": 0.8,
      "weather": "frozen_storm",
      "weatherFrequency": 2.0,
      "freezeBlocks": false
    },
    "extraplanets": {
      "pressure": 40,
      "radiation": 12,
      "temperatureDay": -60,
      "temperatureNight": -80,
      "lander": "general"
    }
  }
}
```

```json
{
  "kind": "system",
  "name": "ember",
  "mapPosition": [0.9, -0.5],
  "star": {
    "name": "ember",
    "galaxyspace": { "starType": "subgiant", "starColor": "orange", "auraColor": "#FF7A30", "habitableZone": [1.2, 0.6] }
  }
}
```

維度的 `gravity` 與 `dayLength` 也是 GalaxySpace 為該天體顯示並使用的內容；它們不需要自己的鍵。

| `galaxyspace` 鍵    | 必填 | 值                                                                                               | 預設               | 作用                                                                                                                                   |
| ------------------- | ---- | ------------------------------------------------------------------------------------------------ | ------------------ | -------------------------------------------------------------------------------------------------------------------------------------- |
| `pressure`          | 否   | 浮點數                                                                                           | `0`                | 氣壓。高於 `10` 會引起噁心，高於 `25` 會緩速，高於 `35` 會失明，高於 `45` 會造成傷害，除非 GalaxySpace 的護甲或其設定阻止              |
| `radiation`         | 否   | 布林值                                                                                           | `false`            | `true`：玩家在開闊天空下的日光中站立時會累積太陽輻射，除非其護甲能屏蔽。`false`：不會累積太陽輻射                                      |
| `class`             | 否   | `selena`、`desert`、`terra`、`oceanide`、`gasgiant`、`icegiant`、`asteroid`、`titan`、`iceworld` | 無                 | GalaxySpace 地圖與指南書顯示的行星類別                                                                                                 |
| `orbitEccentricity` | 否   | `[x, y]`                                                                                         | `[0, 0]`           | 沿各軸拉伸 GalaxySpace 地圖所繪的軌道。`0` 或更小則讓該軸保持圓形                                                                      |
| `orbitOffset`       | 否   | `[x, y]`                                                                                         | `[0, 0]`           | 移動該軌道的中心                                                                                                                       |
| `freezeBlocks`      | 否   | 布林值                                                                                           | `true`             | `true`：放置在密封空氣之外的 GalaxySpace 液態甲烷與氦氫，在強熱下變成火，在強寒下消失；水永遠不會改變。`false`：這些流體不會改變       |
| `thermalVariation`  | 否   | 浮點數                                                                                           | `0`                | 熱等級在正午與午夜之間的擺動幅度，為 `atmosphere.temperature` 的比例，若該值為 `0` 則直接以此數值為幅度。需要 GalaxySpace 的進階熱系統 |
| `solarWind`         | 否   | 浮點數                                                                                           | 恆星大小的平方     | 此處 GalaxySpace 太陽風板的輸出                                                                                                        |
| `weather`           | 否   | `dust_storm`、`frozen_storm`、`lightning_storm`、`meteoric_rain`                                 | 無                 | 來來去去的風暴。沙塵暴會傷害站在開闊天空下的人，流星雨會落下流星，雷暴會落雷                                                           |
| `weatherFrequency`  | 否   | 浮點數                                                                                           | `1`                | 雷暴的稀有度：每 (數值 × 100) 次檢查約落雷一次，數值越大越稀有；低於 0.01 則不會發生。僅當 `weather` 為 `LIGHTNING_STORM` 時生效       |
| `starType`          | 否   | `subdwarf`、`dwarf`、`subgiant`、`giant`、`supergiant`、`hypergiant`、`blackhole`                | 無                 | 恆星的類型，顯示在 GalaxySpace 地圖上                                                                                                  |
| `starColor`         | 否   | `brown`、`red`、`orange`、`yellow`、`white`、`lightblue`、`blue`，或 `M1` 到 `O3` 的類別         | 無                 | 恆星的顏色等級，顯示在 GalaxySpace 地圖上                                                                                              |
| `auraColor`         | 否   | 十六進位顏色                                                                                     | `starColor` 的顏色 | GalaxySpace 地圖上恆星周圍光暈的顏色，取代 `starColor` 的顏色                                                                          |
| `habitableZone`     | 否   | `[distance, width]`                                                                              | `[0, 0]`           | GalaxySpace 地圖上標示為可居住的恆星周圍帶狀區域                                                                                       |

`starType`、`starColor`、`auraColor` 與 `habitableZone` 只在星系的 `star` 或子星系中讀取，`orbitEccentricity` 與 `orbitOffset` 在子星系中也會讀取；其餘僅在行星或衛星中讀取。GalaxySpace 以每個行星為單位繪製其風暴，因此資源包的風暴會起作用，但不會顯示自己的天空。

| `extraplanets` 鍵  | 必填 | 值                                                             | 預設                                | 作用                                                                                                       |
| ------------------ | ---- | -------------------------------------------------------------- | ----------------------------------- | ---------------------------------------------------------------------------------------------------------- |
| `pressure`         | 否   | 整數，`0` 到 `100`                                             | 無                                  | ExtraPlanets 氣壓。大於 `0` 會傷害沒有 ExtraPlanets 太空衣的玩家，並顯示在其 HUD 上                        |
| `radiation`        | 否   | 整數，`0` 到 `100`                                             | ExtraPlanets 對其他附加模組的預設值 | ExtraPlanets 輻射，會在太空衣等級未涵蓋的玩家身上累積                                                      |
| `temperatureDay`   | 否   | 浮點數                                                         | `atmosphere.temperature`            | 白天的熱等級，採 ExtraPlanets 的刻度，大約從 `-140` 到 `100`。需要 ExtraPlanets 的第 3 與第 4 階隔熱墊選項 |
| `temperatureNight` | 否   | 浮點數                                                         | `temperatureDay`                    | 夜間的熱等級                                                                                               |
| `lander`           | 否   | `general`、`jupiter`、`saturn`、`mercury`、`neptune`、`uranus` | Galacticraft 的著陸艇               | 玩家降落時乘坐的 ExtraPlanets 著陸艇，在 `landing` 為 `lander` 時                                          |

### 修改其他模組的天體

*Galacticraft 天體*

`<namespace>/celestial/*.json`

`kind` 為 `override` 的檔案不是新增天體，而是修改 Galacticraft 或其他模組已經註冊的天體在地圖上的外觀。它在所有模組載入完畢後才套用，因此也能作用於較晚完成設定的 Galacticraft 自帶行星。沒有 Galacticraft 時，該檔案會被略過。

```json
{
  "kind": "override",
  "body": "star.sol",
  "requires": ["galaxyspace"],
  "icon": "mypack:textures/gui/celestialbodies/sun.png",
  "galaxyspace": { "starType": "giant", "starColor": "orange", "auraColor": "#FF7A30" }
}
```

```json
{
  "kind": "override",
  "body": "planet.saturn",
  "ring": "mypack:textures/gui/saturn_ring.png",
  "ringSize": 3
}
```

| 鍵            | 必填 | 值                             | 預設                 | 作用                                                                                                                                  |
| ------------- | ---- | ------------------------------ | -------------------- | ------------------------------------------------------------------------------------------------------------------------------------- |
| `kind`        | 是   | `override`                     |                      | 使該檔案成為對既有天體的修改                                                                                                          |
| `body`        | 是   | 翻譯鍵                         |                      | 要修改的天體，採用 Galacticraft 的鍵格式，例如 `star.sol` 或 `planet.saturn`                                                          |
| `icon`        | 否   | 紋理路徑                       | 天體自帶的           | 地圖上的圖片                                                                                                                          |
| `ring`        | 否   | 紋理路徑                       | 天體自帶的（如果有） | 僅限行星或衛星。只含光環的圖片，格式與地圖的 `ring` 鍵相同。它會取代天體已有的任何光環                                                |
| `ringSize`    | 否   | 浮點數                         | `2.5`                | 光環的寬度，為天體在地圖上寬度的倍數                                                                                                  |
| `ringFront`   | 否   | 字串                           | `bottom`             | `ring`（光環）圖片的哪一半從天體前面經過，與地圖鍵 `ringFront` 相同                                                                   |
| `galaxyspace` | 否   | 物件                           |                      | `starType`、`starColor` 與 `auraColor`，讀取方式與 [GalaxySpace 與 ExtraPlanets](#galaxyspace-與-extraplanets) 相同。需要 GalaxySpace |
| `requires`    | 否   | 模組 ID 或資源包命名空間的清單 | 無                   | 除非全部存在，否則略過該檔案                                                                                                          |

`body` 是天體名稱的鍵：系統主恆星為 `star.<name>`，其餘為 `planet.<name>`、`moon.<name>` 或 `satellite.<name>`。Galacticraft 自帶的天體是 `star.sol`、`planet.overworld`、`planet.mercury`、`planet.venus`、`planet.mars`、`planet.jupiter`、`planet.saturn`、`planet.uranus`、`planet.neptune`、`planet.asteroids`（Asteroids 模組）、`moon.moon` 與 `satellite.spacestation.overworld`。不區分大小寫，因此 `planet.saturn` 也會匹配 ExtraPlanets 的 `Saturn`。每個帶有該鍵的天體都會被修改，沒有匹配任何天體的鍵會記錄為錯誤。恆星的 `starType` 與 `starColor` 只取代這兩個值，GalaxySpace 為它保存的其餘內容（例如適居帶）保持不變。

天體的名稱和資訊面板的文字不在這裡設定。它們來自 lang 鍵 `<type>.<name>` 與 `gui.message.<name>.<line>.<0 or 1>.name`，其中 line 是 `daynightcycle`、`surfacegravity`、`surfacecomposition`、`atmosphere` 或 `meansurfacetemp`。資源包中的 lang 檔會像覆蓋其他內容一樣覆蓋它們。與 `body` 不同，lang 鍵會保留模組註冊該天體時使用的大小寫：ExtraPlanets 的水星是 `planet.Mercury`。

各處顯示的內容：

| 修改   | Galacticraft 地圖 | GalaxySpace 地圖                | ExtraPlanets 地圖                |
| ------ | ----------------- | ------------------------------- | -------------------------------- |
| `icon` | 是                | 是，星系清單讀取主恆星的圖示    | 是                               |
| 光暈   | 否                | 是                              | 否                               |
| 光環   | 是                | 是，取代 GalaxySpace 繪製的光環 | 是，取代 ExtraPlanets 繪製的光環 |

override 有幾樣東西不會改動：GalaxySpace 和 ExtraPlanets 地圖上天體的描述（它們根據自己的資料推算）、始終不可見的黑洞光暈，以及軌道線的顏色。光環不能被移除，只能被取代。玩家在其他模組的維度內看到的天空由該模組繪製，因此只有與該模組自身紋理資源路徑相同的資源包檔案才能影響它。

[目錄](../../HOWTO.md#繁體中文) · [← 上一頁](05-creatures-and-hazards-2.md) · [下一頁 →](06-the-world-2.md)
