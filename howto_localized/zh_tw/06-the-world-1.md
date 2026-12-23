[目錄](../../HOWTO.md#繁體中文) · [← 上一頁](05-creatures-and-hazards.md) · [下一頁 →](06-the-world-2.md)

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
  "dimensions": ["minecraft:overworld"],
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
  "roles": { "ocean": "mypack:ruby_ocean" },
  "requires": ["mypack"]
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

| 鍵           | 必填 | 值                                               | 預設     | 作用                                                                                                                                                                                                                                                                                                                                                                                                         |
| ------------ | ---- | ------------------------------------------------ | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `name`       | 否   | 字串                                             | 檔案名稱 | 顯示在日誌和報告中                                                                                                                                                                                                                                                                                                                                                                                           |
| `default`    | 否   | 生態域名稱或 `void`                              | `void`   | 填充被封鎖移除的生態域的內容。`void` 會留下虛空生態域。未登錄的生態域會被記入日誌，並改用虛空。`fallback` 是同一個鍵的另一個名字                                                                                                                                                                                                                                                                             |
| `roles`      | 否   | 角色到生態域的物件                               | 無       | 充當特定角色的生態域：`ocean`、`river`、`beach`、`mushroom`、`swamp`、`hills`、`mountain`、`jungle`、`forest`、`savanna`、`sandy`、`mesa`、`snowy`、`wasteland`、`plains` 和 `water`，無論檔案中依什麼順序書寫，都依此順序檢查，因此一個既是海洋又是雪地的被封鎖生態域會採用海洋角色。指名 `void` 或未登錄生態域的角色會落到下一個。角色只在範本的 `dimensions` 中生效；在其他地方，被封鎖的生態域會變成虛空 |
| `structures` | 否   | [結構名稱](11-reference.md#值清單)到布林值的物件 | 無       | `true`：每個原版結構保持開啟。`false`：關閉它                                                                                                                                                                                                                                                                                                                                                                |
| `settings`   | 否   | 物件                                             | 無       | 範本為本模組所設定的設定，例如 `oreWhitelist` 或 `pregenOnNewWorld`。`pregenRuns` 在預生成完成時執行，`resetRuns` 在重設時執行。兩者都接受函式 ID，或含有 `runs`、`script` 或 `scriptFile`、`args` 與 `include` 的物件，皆為選填。先執行函式，再依[任何定義中的腳本](09-control-1.md#任何定義中的腳本)執行腳本；腳本失敗時會記入日誌，且不改變任何內容                                                       |
| `dimensions` | 否   | 維度 id 清單                                     | 每個維度 | 它適用於哪些維度                                                                                                                                                                                                                                                                                                                                                                                             |
| `requires`   | 否   | 模組 id 或資源包命名空間清單                     | 無       | 除非全部存在，否則會略過該範本                                                                                                                                                                                                                                                                                                                                                                               |

只放在 `settings` 中的設定只存在於那裡，設定檔沒有它的鍵。

哪個範本生效由 `worldTemplate` 設定選項決定。保持 `auto` 時，提供範本的最高優先順序資源包勝出，遵循與其他一切相同的順序；當不止一個資源包提供範本時，日誌會列出它們全部以及生效的那一個，因為其餘的都不起作用，連其設定也一樣。在那裡指名一個範本即可直接選用。內建了五個，可以這樣指名：`void`、`vanilla`（海洋、河流、海灘、蘑菇地、沼澤和丘陵保持為遊戲自己的，其他各處為平原）、`ocean`（保留河流和海灘，其他各處為海洋）、`plains` 和 `desert`。`auto` 絕不會選用內建範本。

**同一個生態域可以有不同的建法。** `settings` 內的 `biomes` 物件為指定的生態域保存它自己的村莊設定，因此沙漠村莊鋪砂岩街道，而平原村莊鋪混凝土，兩者無需分成不同的資源包。可以用生態域 id 指名，如 `minecraft:desert`，也可以用本模組對應到生態域標籤的類型詞之一（`sandy`、`snowy`、`desert`、`forest`、`jungle`、`mountain`、`ocean`、`swamp`、`hot`、`cold` 等等），或寫出完整的標籤，`#minecraft:is_forest`；精確 id 先於類型被檢查，因此可以為某一個生態域覆寫一條通用規則。凡是某一節中未指名的內容，都回落到其上方的一般設定。

```json
{
  "settings": {
    "villagePathBlock": "minecraft:black_concrete",
    "villageSubwayTunnelBlock": "minecraft:stone_bricks",
    "biomes": {
      "sandy": {
        "villagePathBlock": "minecraft:cut_sandstone",
        "villageSubwayTunnelBlock": "minecraft:sandstone"
      },
      "minecraft:snowy_plains": {
        "villageSubwayTunnelBlock": "minecraft:packed_ice"
      }
    }
  }
}
```

道路、橋梁、鐵路、地鐵、車站或下水道所接受的每個方塊設定都適用於此，並且加權混合語法在區段內部與在外部同樣有效。生態域是在建造每個片段時讀取的，而在地面生態域發生變化的地方，方塊會重新選取，因此跨出沙漠的道路或鐵路會在邊界處當場更換材料。世界載入時的一行日誌會說明資源包附帶了多少個區段並列出它們的名稱，開啟除錯後，每個生態域還會說明它採用了哪個區段，或者說明它沒有採用任何區段以及它本會對應哪個區段。

## 遊戲規則

*世界*

`<namespace>/gamerules/*.json`

檔案名稱由你決定，只有資料夾會被讀取，而且多個檔案可以疊加。

```json
{
  "minecraft:overworld": {
    "doFireTick": "false",
    "keepInventory": "true",
    "randomTickSpeed": "3"
  },
  "minecraft:the_nether": {
    "doFireTick": "true"
  }
}
```

每個鍵是這些規則所屬世界的 id，`minecraft:overworld`、`minecraft:the_nether`、`minecraft:the_end`，資源包自己的，或者某個模組使用的；1.12.2 的數字 `0`、`-1` 和 `1` 仍被當作原版的這三個。值是字串，與 `/gamerule` 指令中一樣，所以寫 `"false"` 而不是 `false`。這些規則套用於新世界。檔案中省略的規則在該世界中使用遊戲自己的預設值，而不是存檔其餘部分所用的值，帶有該資源包的用戶端讀取同樣的規則。維度檔案則在 `gameRules` 區段中帶有同樣的規則，那只會套用於該世界。在遊戲中由管理員的 `/gamerule` 或其他模組更改的規則會隨世界儲存，重新啟動後仍優先於資源包的值；把它改回資源包的值即可捨棄儲存的變更。

## 生態域

*世界*

`<namespace>/biomes/*.json`

檔案的路徑就是生態域的登錄名稱，因此 `mypack/biomes/ruby_forest.json` 登錄的是 `mypack:ruby_forest`。`name` 只是向玩家顯示的內容，而語言檔案中的 `biome.mypack.ruby_forest` 則以每種語言說出它。

這裡一次列出所有鍵。實際的檔案只寫需要的那些。

```json
{
  "name": "Ruby Forest",
  "types": ["forest", "dense", "wet"],
  "temperature": 0.7,
  "rainfall": 0.8,
  "rain": true,
  "snow": false,
  "topBlock": "mypack:ruby_grass",
  "fillerBlock": "minecraft:dirt",
  "stoneBlock": "mypack:ruby_stone",
  "skyStone": "minecraft:end_stone",
  "skyIslands": 0.5,
  "skyThickness": 2.0,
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
    "strongholds": false,
    "playerSpawn": true
  },
  "villageType": "oak",
  "minHeight": 100,
  "maxHeight": 156,
  "replaces": ["minecraft:plains", "minecraft:forest"],
  "craters": { "chance": 0.1, "minRadius": 8, "maxRadius": 16, "depth": 6 },
  "requires": ["mypack"]
}
```

### 該生態域

*生態域*

| 鍵          | 必填 | 值                                 | 預設               | 作用                                                                                                                                                                                                                                                                                                                                                                             |
| ----------- | ---- | ---------------------------------- | ------------------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`      | 否   | 字串                               | 檔案名稱           | 向玩家顯示的名稱                                                                                                                                                                                                                                                                                                                                                                 |
| `types`     | 否   | 生態域類型清單                     | 推斷               | 把該生態域寫入這些類型詞所代表的標籤，如 `forest`、`cold`、`wet` 或 `nether`，以便其他模組找到它。省略時，類型依遊戲當年推斷的方式從生態域推斷：三棵樹或更多則為 `forest` 或 `jungle`，否則為 `plains`，由溫度和降雨量得出 `hot`、`cold`、`wet` 和 `dry`，由樹木數量得出 `sparse` 或 `dense`，由 `snow` 得出 `snowy`，由沙子、菌絲土或陶土地面得出 `sandy`、`mushroom` 或 `mesa` |
| `baseBiome` | 否   | 生態域名稱                         | `minecraft:plains` | 用於複製設定的現有生態域。不是遊戲或某個模組所提供的生態域時會被記入日誌，並改用平原                                                                                                                                                                                                                                                                                             |
| `requires`  | 否   | 模組 id 或資源包命名空間清單       | 無                 | 除非全部存在，否則會略過該檔案                                                                                                                                                                                                                                                                                                                                                   |
| `inherits`  | 否   | 檔名（`namespace:path` 或 `path`） | 無                 | 從另一個生態域檔案開始，只覆寫不同之處。原版生態域請改用 `baseBiome`                                                                                                                                                                                                                                                                                                             |

在此版本中，生態域是資料包項目，會替你寫入 `worldgen/biome/` 下，而其下的地形屬於雜訊設定而非生態域，這就是為什麼沒有 `baseHeight` 或 `heightVariation`：陸地的形狀取決於氣候把該生態域放在何處，與遊戲自己的生態域一樣。1.12.2 的 `id` 會被讀取並忽略。

### 氣候

*生態域*

| 鍵            | 必填 | 值           | 預設    | 作用                                                                                                                                  |
| ------------- | ---- | ------------ | ------- | ------------------------------------------------------------------------------------------------------------------------------------- |
| `temperature` | 否   | 小數         | `0.5`   | 低於 0.15 下雪，高於 1.0 為沙漠般的炎熱                                                                                               |
| `rainfall`    | 否   | 小數，0 到 1 | `0.5`   | 有多潮濕                                                                                                                              |
| `rain`        | 否   | 布林值       | `true`  | 是否會出現天氣：`true` 會，`false` 則此處永遠沒有天氣                                                                                 |
| `snow`        | 否   | 布林值       | `false` | 雨是否以雪的形式落下：`true` 會，`false` 維持下雨。只有溫度低於 0.15 的地方才會下雪，而這一項不會改變溫度，因此較溫暖的生態域仍會下雨 |

### 地面與顏色

*生態域*

| 鍵             | 必填 | 值                | 預設       | 作用                                                                                        |
| -------------- | ---- | ----------------- | ---------- | ------------------------------------------------------------------------------------------- |
| `topBlock`     | 否   | 方塊名稱          | 草地       | 地表方塊                                                                                    |
| `fillerBlock`  | 否   | 方塊名稱          | 泥土       | 地表正下方                                                                                  |
| `stoneBlock`   | 否   | 方塊名稱          | 石頭       | 地面的主體                                                                                  |
| `skyStone`     | 否   | 方塊名稱          | 沿用世界的 | 該生態域中天空陸地所用的方塊，取代世界的 `skyStone`。僅在世界的 `skyStone` 指定了方塊時使用 |
| `skyIslands`   | 否   | 數字，-1.0 到 1.0 | 沿用世界的 | 該生態域中天空陸地聚成島嶼的難易程度，取代世界的 `skyIslands`                               |
| `skyThickness` | 否   | 數字，0.0 到 8.0  | 沿用世界的 | 該生態域中天空島嶼有多厚實，取代世界的 `skyThickness`                                       |
| `waterColor`   | 否   | 十六進位色碼      | `FFFFFF`   | 水的色調                                                                                    |
| `grassColor`   | 否   | 十六進位色碼      | 取自氣候   | 草的色調，取代溫度和降雨量所給出的顏色                                                      |
| `foliageColor` | 否   | 十六進位色碼      | 取自氣候   | 樹葉的色調，方式相同                                                                        |
| `snowColor`    | 否   | 十六進位色碼      | 取自維度   | 地面積雪的色調，優先於維度的 `snowColor`                                                    |

### 裝飾與生成

*生態域*

| 鍵                  | 必填 | 值                                                                                 | 預設           | 作用                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| ------------------- | ---- | ---------------------------------------------------------------------------------- | -------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `decoration`        | 否   | 物件                                                                               | 基礎生態域的值 | 每區塊的數量，改變基礎生態域已經放置的內容。它讀取的名稱有 `trees`、`flowers`、`grass`、`deadbush`、`mushrooms`、`bigmushrooms`、`reeds`、`cacti`、`sand`、`gravel`、`clay` 和 `waterlily`，以及開關 `falls`（湖泊和泉水）、`pumpkins`、`desertwells`、`ice`（冰刺和冰塊地帶）、`fossils` 和 `rocks`（森林巨石），其中任何大於零的值都保持基礎生態域自己的比率，零或更小則移除該地物，還有 `extratreechance`，即多一棵樹的百分比機率，其中 `0` 也會移除基礎生態域所擲出的額外那棵樹。對基礎生態域不放置的種類寫數量不會新增任何內容；為此請寫一個世界生成項目。其他任何名稱都會被記入日誌並忽略 |
| `spawns`            | 否   | 物件清單                                                                           | 原版清單       | 見下文                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `keepDefaultSpawns` | 否   | 布林值                                                                             | `false`        | `true`：在你的清單之外保留原版的清單。`false`：只使用你的清單                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `spawnChance`       | 否   | 小數，小於 1                                                                       | `0.1`          | 陸地首次生成時，再放置另一群的機率。只要成功，遊戲就會繼續擲骰，因此 1 永不停止，會一直填滿世界直到沒有空間。任何大於等於 0.99 的值都會被拒絕，改用 0.99                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `spawnRates`        | 否   | 由 `surfaceDay`、`surfaceNight`、`undergroundDay`、`undergroundNight` 到倍數的物件 | 無             | 敵對生物在此處多久生成一次，取代全域設定。見下文                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |

生成項目接受 `entity`（必填）、`type`（預設 `creature`，取 `monster`、`creature`、`ambient` 或 `water` 之一，`water_creature` 這類名稱中的底線可有可無）、`weight`（`10`）、`min`（`1`）和 `max`（`min`）。

`spawnRates` 只針對敵對生物，不涉及其他任何東西。它只接受四個鍵，沒有其他鍵：`surfaceDay` 與 `surfaceNight` 用於看得見天空的地方，`undergroundDay` 與 `undergroundNight` 用於看不見天空的地方。每個值都是敵對生物允許出現頻率的倍率，`1` 為一般頻率，`0` 完全阻止生成，小於 1 會減少部分嘗試，大於 1 則放行遊戲原本會拒絕的嘗試，因此 `2` 表示兩倍。省略某個鍵，表示該生態域不做決定，改用該時間與地點的全域設定。此處寫入的其他任何內容都不是鍵，會被忽略，因此以生物類型命名的頻率完全不會有作用。

### 編輯既有的生態域

*生態域*

以既有生態域命名的生態域檔案，例如 `minecraft/biomes/plains.json` 對應 `minecraft:plains`，不會定義新的生態域，而是改變既有的生態域。任何既有的生態域都可以編輯，包括其他模組的。以 `minecraft` 或已載入模組中不存在的生態域命名的檔案，會被記錄並忽略。

```json
{
  "spawns": [
    { "entity": "minecraft:ghast", "type": "monster", "weight": 5, "min": 1, "max": 2 }
  ],
  "decoration": { "trees": 0 }
}
```

| 鍵           | 必填 | 值       | 預設     | 作用                                                                                                                                                                     |
| ------------ | ---- | -------- | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `spawns`     | 否   | 物件清單 | 無       | 加入生態域生成清單的項目。生態域原有的生成內容保留，`keepDefaultSpawns` 在此沒有作用。項目會進入其生物自己的類別，無論 `type` 寫什麼                                     |
| `decoration` | 否   | 物件     | 維持原樣 | 只有 `trees` 適用，且只能設為 `0`，會移除生態域的樹木地物。其他數量在此沒有寫法，會被記錄並忽略。`pumpkins`、`desertwells`、`ice`、`fossils` 與 `rocks` 是給新生態域用的 |

其他所有鍵都是給新生態域用的，在此會被記錄並忽略。

### 生成位置

*生態域*

| 鍵            | 必填 | 值                                       | 預設 | 作用                                                                                           |
| ------------- | ---- | ---------------------------------------- | ---- | ---------------------------------------------------------------------------------------------- |
| `placement`   | 否   | 物件                                     | 無   | 它在何處生成。見下文                                                                           |
| `villageType` | 否   | `oak`、`sandstone`、`acacia` 或 `spruce` | 無   | 站在此處的村莊用什麼建造：平原、沙漠、莽原或針葉林村莊。留空則建造平原村莊，與沒有這個鍵時一樣 |

| 鍵            | 必填 | 值                                          | 預設    | 作用                                                                                                                                                                                        |
| ------------- | ---- | ------------------------------------------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `climate`     | 否   | `icy`、`cool`、`medium`、`warm` 或 `desert` | 無      | 它加入哪個氣候帶，即主世界自己的生態域所依據分配的那五個。省略、`weight` 為 0 或寫了此處未列出的氣候時，該生態域會被登錄但永遠不會被放置，除非範本的 `roles`、維度的 `biome` 或高度帶要求它 |
| `weight`      | 否   | 整數                                        | `10`    | 在該氣候帶中與相鄰生態域相比被選中的頻率                                                                                                                                                    |
| `villages`    | 否   | 布林值                                      | `false` | `true`：允許生成村莊。`false`：不生成村莊                                                                                                                                                   |
| `strongholds` | 否   | 布林值                                      | `false` | `true`：允許生成要塞。`false`：不生成要塞                                                                                                                                                   |
| `playerSpawn` | 否   | 布林值                                      | `false` | `true`：世界出生點可以放在這裡。`false`：不放在這裡                                                                                                                                         |

### 高度帶

*生態域*

| 鍵          | 必填 | 值             | 預設       | 作用                                                                                                                                                                       |
| ----------- | ---- | -------------- | ---------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `minHeight` | 否   | 整數           | 無         | 該生態域作為 3D 生態域接管的最低 y。設定任一高度都會把該生態域變成一個帶：在帶外，該縱列保持自己的生態域，而在帶內，世界的每個 4×4×4 單元格都回報為這一個                  |
| `maxHeight` | 否   | 整數           | 無         | 該帶的最高 y                                                                                                                                                               |
| `replaces`  | 否   | 生態域名稱清單 | 每個生態域 | 把該帶限制在自身生態域在此列出的那些縱列，因此高山帶可以覆蓋在山地之上而不觸及其他地方。該縱列自身的生態域是其地表處的那一個。沒有 `minHeight` 或 `maxHeight` 時它不起作用 |

### 隕石坑

*生態域*

```json
{
  "craters": { "chance": 0.1, "minRadius": 8, "maxRadius": 16, "depth": 6 }
}
```

`craters` 物件會在該生態域所在之處的地面壓出圓形的坑，就像月球布滿隕石坑一樣。沒有它，該生態域就沒有隕石坑。隕石坑是地形首次生成時的一部分，依據世界種子放置，已經存在的地形維持原樣。隕石坑要麼完整，要麼不存在，絕不會被區塊邊界截斷：村莊附近是否形成隕石坑，在其任一區塊首次生成時就已決定，並儲存在存檔裡，因此之後的每個區塊都與之一致，重新啟動後也一樣。它們在該生態域出現的每個維度中都有效，無論是主世界、地獄、終界還是平坦世界，也無論是資源包自有的維度還是原版維度，而且不需要其他模組。

隕石坑中心所在的生態域決定它是否形成以及有多大，所以靠近生態域邊緣的隕石坑會稍微伸進相鄰的生態域。坑從地面向下挖，中心最深，向邊緣陡峭地升起，隨後地形自身的地表處理會從坑底上方走過，所以坑底會得到該生態域在那裡鋪設的草、沙或石頭。平坦維度不鋪設地面，所以那裡的坑底就是下面的地層。在水下或熔岩中，坑會被該液體填滿。隕石坑絕不會挖穿一列中最後一個固體方塊。

隕石坑絕不會出現在村莊、其建築、城市街道、地塊和鐵路連接（包括尚待鋪設的）或[結構地圖](07-generating-the-world.md#結構地圖)周圍 12 格以內，這樣它們就能立在為其規劃的地面上。

| 鍵          | 必填 | 值                 | 預設  | 作用                                                               |
| ----------- | ---- | ------------------ | ----- | ------------------------------------------------------------------ |
| `chance`    | 否   | 浮點數，`0` 到 `1` | `0.1` | 每個區塊包含隕石坑中心的可能性。`0` 會關閉隕石坑                   |
| `minRadius` | 否   | 整數，`2` 到 `64`  | `8`   | 隕石坑的最小半徑，單位為方塊                                       |
| `maxRadius` | 否   | 整數，`2` 到 `64`  | `16`  | 最大半徑，絕不低於 `minRadius`。每個隕石坑在兩者之間均勻地選取半徑 |
| `depth`     | 否   | 整數，`1` 到 `32`  | `6`   | 坑中心有多少個方塊深。越靠近邊緣越淺                               |

### 隨高度變化的溫度

*生態域*

**隨高度變化的溫度。** 生態域隨海拔升高而變冷，這就是山頂有雪、某條線以上不下雨的原因。三個 `terrain` 鍵可以移動這條曲線，這對於地面遠高於或遠低於遊戲所假定高度的維度很重要。不設定時，遊戲自己的曲線保持不變，因此不去動它們的資源包什麼都不會改變。

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "biomeTemperatureCenterY": 80,
    "biomeTemperatureHeightFactor": -0.00125,
    "biomeTemperatureScaleMaxY": 320
  }
}
```

| 鍵                             | 值   | 預設       | 作用                                                                                       |
| ------------------------------ | ---- | ---------- | ------------------------------------------------------------------------------------------ |
| `biomeTemperatureCenterY`      | 整數 | `80`       | 曲線的度量起點高度。在此高度或以下，生態域回報其自身未經改動的 `temperature`               |
| `biomeTemperatureHeightFactor` | 小數 | `-0.00125` | 高於該高度後每格溫度變化多少，即遊戲自己的每 40 格 0.05。負值隨海拔變冷，正值變暖          |
| `biomeTemperatureScaleMaxY`    | 整數 | 無         | 曲線停止的高度，這樣比遊戲自身更高的世界就不會一路冷卻到頂部。不設定時，曲線延伸到世界頂部 |

## 維度

*世界*

`<namespace>/dimensions/*.json`

檔案的路徑就是維度的 id，因此 `mypack/dimensions/verdant.json` 就是 `mypack:verdant`，傳送門、閘門、遊戲規則檔案和 `/execute in` 所指的都是它。此版本沒有數字 id，1.12.2 的 `id` 或 `suffix` 會被讀取並忽略。

這裡一次列出所有鍵。實際的檔案只寫需要的那些。

```json
{
  "requires": ["mypack"],
  "terrain": {
    "type": "overworld",
    "minHeight": -64,
    "maxHeight": 320,
    "generatorOptions": { "seaLevel": 63, "useLavaOceans": false, "oceanFluid": "mypack:molten_ruby" },
    "structures": false
  },
  "biomes": {
    "source": "single",
    "biome": "mypack:ruby_forest",
    "biomeList": ["minecraft:plains", { "biome": "minecraft:forest", "weight": 20 }, "mypack:ruby_forest"]
  },
  "sky": {
    "hasSkyLight": true,
    "surfaceWorld": true,
    "respawn": true,
    "respawnDimension": "minecraft:overworld",
    "spawning": true,
    "nether": false,
    "beds": true,
    "waterVaporizes": false,
    "cloudHeight": 160,
    "cloudColor": "5B3E6A",
    "cloudSpeed": 2.0,
    "cloudLayers": [
      { "height": 140, "speed": 1.0, "color": "#FFFFFF" },
      { "height": 220, "speed": -3.0, "color": "#C0A0FF" }
    ],
    "groundLevel": 63,
    "movementFactor": 4.0,
    "fogColor": "20102A",
    "fogDensity": 0.4,
    "fogGroundWeight": 0.6,
    "showFog": false,
    "skyColor": "3B1E4A",
    "fixedTime": 18000,
    "sunriseColors": true,
    "ambientLight": 0.1,
    "lightSkyColor": "#FFD8A0",
    "lightBlockColor": "#A0C0FF",
    "skyFactor": 0.7,
    "starBrightness": 0.8,
    "sunBrightness": 0.5,
    "moonBrightness": 0.3,
    "heat": { "strength": 0.1, "minTemperature": 1.5, "dayOnly": true, "mode": "world", "startDistance": 32 },
    "renderSky": true,
    "renderClouds": true,
    "renderWeather": true,
    "sun": { "texture": "mypack:textures/environment/red_sun.png", "size": 18 },
    "moon": { "texture": "mypack:textures/environment/pink_moon_phases.png", "size": 20 },
    "bodies": [
      { "texture": "mypack:textures/environment/twin_moon.png", "size": 12, "angle": 150, "tilt": 20 },
      { "texture": "mypack:textures/environment/home.png", "size": 6, "angle": 20, "tilt": 40, "followsTime": false }
    ],
    "stars": { "count": 6000, "size": 0.12 }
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
    "rain": { "particle": "minecraft:rain", "sound": "minecraft:weather.rain", "volume": 0.2, "interval": 3, "color": "#88AAFF", "colorMode": "solid", "snowColor": "#FFFFFF", "angle": 30, "heading": 90, "splashUpward": true },
    "wind": { "gust": 15, "every": [200, 600], "swing": 30 }
  },
  "ambience": { "music": "mypack:music.ruby", "musicDelay": [1200, 3600], "loopSound": "mypack:ambient.ruby_wind", "ambientSound": "minecraft:ambient.cave", "soundChance": 0.0111, "particle": "minecraft:dust", "particleChance": 0.00625, "particleColor": "#FF4060" },
  "gameRules": { "doMobSpawning": "false" },
  "portal": { "frames": ["mypack:standing_gate"], "ignitedBy": "minecraft:flint_and_steel" }
}
```

### 頂層

*維度*

| 鍵           | 必填 | 值                                 | 預設 | 作用                                                  |
| ------------ | ---- | ---------------------------------- | ---- | ----------------------------------------------------- |
| `gameRules`  | 否   | 物件                               | 無   | 只在此處適用的規則                                    |
| `darkDamage` | 否   | 物件                               | 無   | 傷害站在暗處的玩家。見[黑暗傷害](#黑暗傷害)           |
| `portal`     | 否   | 物件                               | 無   | 開啟此維度的框架。見[用框架開啟維度](#用框架開啟維度) |
| `requires`   | 否   | 模組 id 或資源包命名空間清單       | 無   | 除非全部存在，否則會略過該檔案                        |
| `inherits`   | 否   | 檔名（`namespace:path` 或 `path`） | 無   | 從另一個維度檔案開始，只覆寫不同之處                  |
| `skyEvents`  | 否   | 物件陣列                           | 無   | 墜落的流星與隕石。參見 [天空事件](#天空事件)          |

在此版本中，維度是資料包項目：維度類型和雜訊設定會替你寫入資源包的命名空間下，因此原版用戶端在加入時會被告知它的存在，並像前往其他任何維度一樣前往那裡。維度在世界下保有它自己的存檔資料夾，以其 id 命名，在有人處於其中，或有 `forceload` 保持著某個區塊時載入。

### 既有維度

*維度*

```json
{
  "sky": { "moon": { "texture": "mypack:textures/environment/pink_moon_phases.png" } },
  "weather": { "alwaysRain": true }
}
```

位於 `minecraft/dimensions/overworld.json`、`the_nether.json` 或 `the_end.json` 的檔案，或位於另一個模組或資料包所新增維度的 id 處的檔案（例如 `othermod/dimensions/caverns.json`），會修改那個維度，而不是新增一個。檔案寫下的每個鍵都在那裡生效，省略的每個鍵都保持該維度自身的行為，因此它的關卡資料和區塊保持原樣，現有存檔照常載入。

`terrain.type` 會更換生成器：此後生成的區塊都由它生成，`generatorOptions`、`structures` 和 `biomes` 區段也隨之生效；沒有 `terrain.type` 時，這些鍵會被忽略，日誌中會說明，因為在此版本中維度的生態域屬於其生成器。維度類型所含的鍵，例如 `hasSkyLight` 或 `ambientLight`，會寫入該維度自己的類型。使用遊戲共用類型之一、或在檔案中內嵌寫出類型的模組維度會保持其類型不變，日誌中會說明。摘要中的 `dimensions.existing` 一行列出以這種方式套用的每個檔案。

只設定 `texture` 的 `sun` 或 `moon`，會替換該維度原本天空中的圖片，月亮則保留其月相。設定 `bodies`、`stars`、`sun.size` 或 `moon.size` 會把整個天空換成 [RDPL 自己的天空](#天空渲染器)。

### `terrain` 區段

*維度*

```json
{
  "terrain": {
    "type": "cave",
    "fillBlock": "minecraft:stone",
    "seaLevel": 32,
    "seaFluid": "minecraft:water",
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

| 鍵                 | 必填 | 值                                                   | 預設              | 作用                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| ------------------ | ---- | ---------------------------------------------------- | ----------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `type`             | 否   | `overworld`、`flat`、`void`、`nether`、`end`、`cave` | `overworld`       | 由遊戲的哪個生成器來建構它，其雜訊設定會被複製並由下面的鍵修改                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `minHeight`        | 否   | 整數，16 的倍數                                      | 該類型自身的值    | 維度的底部。低於該類型自身的值時，會在地形之下形成深層世界，見[深層世界](#深層世界)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `maxHeight`        | 否   | 整數，16 的倍數                                      | 該類型自身的值    | 其頂部之上的那一格方塊                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `generatorOptions` | 否   | 物件、文字或清單                                     | 無                | 對於 `overworld` 和其他類型，是一個物件，或 1.12.2 所寫的該物件的文字，包含 `seaLevel`、`useLavaOceans`、`oceanFluid`（任何流體 ID，例如 `minecraft:lava`，或資料包中的流體如 `mypack:molten_ruby`，其方塊會填充海平面以下的海洋與河流；它優先於 `useLavaOceans`，未載入的流體會記入日誌，改由 `useLavaOceans` 決定），以及設為 false 以在此維度中省略相應內容的 `useCaves`、`useRavines`、`useDungeons`、`useLavaLakes`、`useStrongholds`、`useVillages`、`useMineShafts`、`useTemples`、`useMonuments` 和 `useMansions`，還有地形形狀鍵 `coordinateScale`、`heightScale`、`upperLimitScale`、`lowerLimitScale`、`mainNoiseScaleX`、`mainNoiseScaleY`、`mainNoiseScaleZ`、`depthNoiseScaleX`、`depthNoiseScaleZ`、`depthNoiseScaleExponent`、`baseSize`、`stretchY`、`biomeDepthWeight`、`biomeDepthOffset`、`biomeScaleWeight` 和 `biomeScaleOffset`，它們依主世界設定中所述的方式塑造此維度的地形。礦石鍵（coal、iron、gold、redstone、diamond、dirt、gravel、granite、diorite 和 andesite 的 `<ore>Size`、`<ore>Count`、`<ore>MinHeight` 和 `<ore>MaxHeight`，以及 `lapisSize`、`lapisCount`、`lapisCenterHeight` 和 `lapisSpread`）以及 `dungeonChance`、`lavaLakeChance`、`waterLakeChance` 和 `useWaterLakes` 依主世界設定中所述的方式放置此維度的礦石、地城和湖泊，只作用於此維度；`biomeSize` 和 `riverSize` 作用於整個世界，只從主世界的設定讀取。對於 `flat`，是由下而上的各層，如 `"minecraft:bedrock"`、`"59*minecraft:stone"`、`"3*minecraft:dirt"`、`"minecraft:grass_block"`，這也是預設的地面，或者 1.12.2 的超平坦文字，其生態域編號設定生態域，其 `decoration`、`lava_lake` 和結構名稱的讀取方式與主世界的 `generatorOptions` 相同 |
| `structures`       | 否   | 布林值                                               | `true`            | 原版結構是否生成：`true` 會生成，`false` 不生成                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `fillBlock`        | 否   | 方塊 ID                                              | `minecraft:stone` | 對於 `cave`，即組成世界的岩石。原版礦石只替換石頭，換成其他方塊就不會生成礦石                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `seaLevel`         | 否   | 整數，0 到 255                                       | `32`              | 對於 `cave`，低於此高度的每一處空隙都是海。`0` 則不留海                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `seaFluid`         | 否   | 流體 ID                                              | `minecraft:water` | 對於 `cave`，海所用的流體                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `dungeonAttempts`  | 否   | int，0 或更大                                        | `0`               | 對 `cave` 而言，每個區塊嘗試生成原版地牢的次數。大多數嘗試找不到空間因而不生成任何東西；主世界會嘗試 `8` 次                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |

`cave` 會建造一個封閉的世界，高 256 格：基岩封住地面與頂部，兩層的厚度各自隨機，為一到五格；兩者之間全是 `fillBlock`，並由 RDPL 自己的洞穴與隧道開鑿出空間。`generatorOptions` 對它無效，在本線的現代版本中 `minHeight` 與 `maxHeight` 也無效。將 `structures` 設為 `true` 時，礦坑會穿過岩層。

### `biomes` 區段

*維度*

| 鍵          | 必填             | 值                                            | 預設               | 作用                                                                                                                                                                                                                                                                                                                                           |
| ----------- | ---------------- | --------------------------------------------- | ------------------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `source`    | 否               | `inherit`、`single`、`list`                   | `inherit`          | `inherit` 無論地形類型如何都使用主世界自己的生態域圖，因此 `nether` 或 `end` 維度會在自己的地面上得到主世界的生態域；`single` 在各處使用同一個生態域，`list` 在任何地形類型下（包括 `flat`、`nether` 和 `end`）都把 `biomeList` 中的生態域分布到整個維度。其他情況下 `flat` 維度只有一個生態域，即 `single` 指定的那個或其超平坦文字所指的那個 |
| `biome`     | 使用 `single` 時 | 生態域名稱                                    | `minecraft:plains` | 是哪個生態域                                                                                                                                                                                                                                                                                                                                   |
| `biomeList` | 使用 `list` 時   | 生態域名稱或 `{"biome", "weight"}` 物件的清單 | 無                 | `list` 唯一使用的生態域。每個區域寬約 256 格，邊界圓潤而不規則，並依世界種子碼從清單中隨機取一個生態域，機率與其 `weight` 成正比（單寫名稱時為 10，與生態域定義相同），因此權重相同時各生態域出現頻率大致相同；任意兩個都可能相鄰。不是已登錄生態域的名稱會記入日誌並被略過；若一個都不剩，該維度使用 `minecraft:plains`                       |

### `sky` 區段

*維度*

| 鍵                 | 必填 | 值                      | 預設    | 作用                                                                                                                                                                        |
| ------------------ | ---- | ----------------------- | ------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `hasSkyLight`      | 否   | 布林值                  | `true`  | 日光是否能照入：`true` 能，`false` 不能                                                                                                                                     |
| `surfaceWorld`     | 否   | 布林值                  | `true`  | 地圖與指南針是否如主世界般運作：`true` 會，`false` 不會                                                                                                                     |
| `respawn`          | 否   | 布林值                  | `true`  | 玩家是否在此重生：`true` 會，`false` 不會                                                                                                                                   |
| `respawnDimension` | 否   | 維度 id                 | 無      | 他們改為在哪裡重生                                                                                                                                                          |
| `spawning`         | 否   | 布林值                  | `true`  | 生物是否生成：`true` 會生成，`false` 會阻止一切生成，包括生怪磚，無論 `spawning` 群組怎麼說                                                                                 |
| `nether`           | 否   | 布林值                  | `false` | `true`：在傳送門與天花板方面視為地獄。`false`：不視為地獄                                                                                                                   |
| `beds`             | 否   | 布林值                  | `true`  | `true`：床照常運作。`false`：床會爆炸                                                                                                                                       |
| `waterVaporizes`   | 否   | 布林值                  | `false` | `true`：放置的水會蒸發：水桶與發射器產生蒸氣而不是水，破壞或融化的冰不留下任何東西，熔岩的流動方式與地獄相同。世界中既有的水或由地形產生的水則保留。`false`：放置的水仍是水 |
| `cloudHeight`      | 否   | 整數                    | `128`   | 雲所在的高度。指名此維度的 `cloudHeight` 設定，或不帶維度的設定，會勝過它                                                                                                   |
| `cloudColor`       | 否   | 十六進位顏色            | 無      | 雲的色調                                                                                                                                                                    |
| `cloudSpeed`       | 否   | 浮點數                  | `1.0`   | 雲飄移的速度。`0` 使其靜止，負值則反向                                                                                                                                      |
| `cloudLayers`      | 否   | 清單，內容為物件        | 無      | 多個雲層。見[霧、光照、雲與熱浪](#霧光照雲與熱浪)                                                                                                                           |
| `groundLevel`      | 否   | 整數                    | `63`    | 海平面，用於地平線、出生點搜尋，以及傳送門抵達或在虛空上方墜落後落地的位置                                                                                                  |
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
| `nightVisionFog`   | 否   | boolean                 | `true`  | `true`：`nightVisionColor` 同時為霧與天空上色。`false`：只有天空會套用，霧則會像原版一樣在夜視下變亮。僅在客戶端繪製                                                        |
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

```json
{
  "sky": {
    "sun": { "color": "#FFB070", "auraColor": "#FF7A30" }
  }
}
```

`sun.color` 為太陽著色，`sun.auraColor` 則在太陽周圍鋪上一圈柔和的光暈，也就是日暈薄霧。兩者都會像太陽一樣隨降雨和 `sunBrightness` 淡去。它們既適用於[既有維度](#既有維度)的原版天空，也適用於 RDPL 自己的天空，還可以用[時間窗口](#time-區段)在一天中的某一段時間改變它們。作為星星使用的天體，會獲得與太陽相同的光暈和線條。

```json
{
  "sky": {
    "sun": { "tilt": 10, "roll": 20, "spin": 6, "flip": "horizontal" },
    "bodies": [
      { "texture": "mypack:textures/sky/ringworld.png", "size": 20, "angle": 120, "roll": 90, "spin": -12, "flip": "vertical" },
      { "texture": "mypack:textures/sky/mars.png", "size": 8, "angle": 60, "gate": "research_mars" }
    ]
  }
}
```

`roll` 讓太陽、月亮或天體繞自己圖片的中心旋轉，從玩家看去為順時針；`spin` 讓它持續轉動，每秒（遊戲時間）轉動這麼多度，並與 `roll` 相加。圖片與其運行軌道的夾角保持不變。`tilt` 讓太陽或原版月亮偏離太陽軌道，正值偏向北方，與天體的 `bodies[].tilt` 相同。設定了 `bodies` 時，`moon` 下的鍵會被忽略。 在[既有維度](#既有維度)中，只要寫了 `sun` 或 `moon` 的任一鍵，就會換成 RDPL 自己的天空，與 `sun.size` 相同。

天體可以等待研究解鎖。為它設定 `gate`，也就是[閘門](#閘門)的名稱，在該閘門為玩家開啟之前，它不會出現在玩家的天空中。閘門不需要 `dimension`。環境給出的清單會取代維度的清單，連同閘門一起取代。

| 鍵                     | 必填 | 值                               | 預設             | 作用                                                                                                                                                                                                   |
| ---------------------- | ---- | -------------------------------- | ---------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `sun.texture`          | 否   | 材質路徑                         | 原版太陽         | 太陽的圖片                                                                                                                                                                                             |
| `sun.size`             | 否   | 浮點數                           | `30`             | 太陽在距離 100 處寬度的一半。`0` 會隱藏它                                                                                                                                                              |
| `sun.color`            | 否   | 十六進位顏色                     | 白色             | 太陽的色調                                                                                                                                                                                             |
| `sun.gate`             | 否   | 閘門名稱                         | 無               | 在此閘門為每位玩家開啟之前，對每位玩家隱藏太陽。沒有任何閘門使用的名稱會顯示太陽並記錄錯誤                                                                                                             |
| `sun.auraColor`        | 否   | 十六進位顏色                     | 無               | 太陽周圍光暈的顏色。不設定則沒有光暈                                                                                                                                                                   |
| `sun.auraSize`         | 否   | 浮點數                           | `1.5`            | 太陽周圍光暈的半徑，為 `sun.size` 的倍數。`0` 或更小會隱藏光暈                                                                                                                                         |
| `sun.auraHorizon`      | 否   | 浮點數，度                       | `0`              | 光暈消失時高出地平線的角度。太陽越接近地平線光暈越強，因此只在日出和日落前後可見。`0` 表示維持不變                                                                                                     |
| `sun.lineCount`        | 否   | 整數, 0 至 64                    | `0`              | 從太陽向外輻射的細線數量，從太陽各邊的中點起均勻分布。設為 `8` 時，每個角和每條邊的中點各發出一條。`0` 表示不繪製                                                                                      |
| `sun.lineStart`        | 否   | 浮點數, 0 至 1000                | `0.25`           | 線的起點位置，以 `sun.size` 的倍數表示，量至正方形的邊緣。`0.25` 是原版太陽貼圖的可見邊緣，`1` 是貼圖四邊形的完整邊緣                                                                                  |
| `sun.lineLength`       | 否   | 浮點數, 0 至 1000                | `3`              | 每條線從起點向外延伸的距離，以 `sun.size` 的倍數表示。線在末端逐漸淡出直至消失。線會跟隨太陽的傾斜和自轉，並隨降雨淡出，但不會在地平線處淡出，因此太陽剛落到地平線以下時，較長的線仍可能伸到地平線之上 |
| `sun.lineWidth`        | 否   | 浮點數, 0 至 10                  | `0.02`           | 線的完整寬度，以 `sun.size` 的比例表示                                                                                                                                                                 |
| `sun.lineColor`        | 否   | 十六進位顏色                     | `#40C0C0C0`      | 線的顏色。8 位為 ARGB，6 位表示完全不透明。Alpha 決定線起點處的強度                                                                                                                                    |
| `sun.tilt`             | 否   | 浮點數，度                       | `0`              | 太陽偏離其軌道多遠，往北或往南，與天體的 `bodies[].tilt` 相同                                                                                                                                          |
| `sun.roll`             | 否   | 浮點數，度                       | `0`              | 讓太陽圖片繞自己的中心順時針旋轉                                                                                                                                                                       |
| `sun.spin`             | 否   | 浮點數，度/秒                    | `0`              | 讓圖片持續轉動，與 `roll` 相加。負值則反向轉動                                                                                                                                                         |
| `sun.flip`             | 否   | `horizontal`, `vertical`, `both` | 無               | 將圖片左右、上下或同時翻轉。不區分大小寫。未知的值會寫入日誌，視為不翻轉                                                                                                                               |
| `moon.texture`         | 否   | 材質路徑                         | 原版月亮         | 八個月相排成的一張圖，橫四直二。不設定時繪製原版月亮                                                                                                                                                   |
| `moon.size`            | 否   | 浮點數                           | `20`             | 月亮在距離 100 處寬度的一半。`0` 會隱藏它。與 `bodies` 並用時省略                                                                                                                                      |
| `moon.tilt`            | 否   | 浮點數，度                       | `0`              | 原版月亮偏離其軌道多遠，與 `sun.tilt` 相同。設定 `bodies` 時忽略                                                                                                                                       |
| `moon.roll`            | 否   | 浮點數，度                       | `0`              | 讓月亮圖片繞自己的中心順時針旋轉。設定 `bodies` 時忽略                                                                                                                                                 |
| `moon.spin`            | 否   | 浮點數，度/秒                    | `0`              | 讓月亮圖片持續轉動，與 `sun.spin` 相同。設定 `bodies` 時忽略                                                                                                                                           |
| `moon.flip`            | 否   | `horizontal`, `vertical`, `both` | 無               | 將圖片左右、上下或同時翻轉。不區分大小寫。未知的值會寫入日誌，視為不翻轉。設定 `bodies` 時忽略                                                                                                         |
| `bodies[].texture`     | 是   | 材質路徑                         |                  | 天體的圖片                                                                                                                                                                                             |
| `bodies[].size`        | 否   | 浮點數                           | `20`             | 在距離 100 處寬度的一半。原版月亮為 `20`                                                                                                                                                               |
| `bodies[].angle`       | 否   | 浮點數，度                       | `180`            | 它在太陽軌道上位於太陽後方多遠。`180` 是原版月亮所在的位置。`followsTime` 設為 `false` 時，從正上方起算，因此 `0` 是天頂，`90` 是地平線                                                                |
| `bodies[].tilt`        | 否   | 浮點數，度                       | `0`              | 它偏離太陽軌道多遠，往北或往南。`angle` 沿著軌道，`tilt` 橫跨軌道                                                                                                                                      |
| `bodies[].followsTime` | 否   | 布林值                           | `true`           | `true`：它隨太陽轉動。`false`：它靜止懸掛在天空中，而不隨太陽轉動                                                                                                                                      |
| `bodies[].gate`        | 否   | 閘門名稱                         | 無               | 在這座閘門為該玩家開啟之前，對每位玩家隱藏此天體。沒有任何閘門使用的名稱會顯示此天體並記錄錯誤                                                                                                         |
| `bodies[].roll`        | 否   | 浮點數，度                       | `0`              | 讓它的圖片繞自己的中心順時針旋轉                                                                                                                                                                       |
| `bodies[].spin`        | 否   | 浮點數，度/秒                    | `0`              | 讓圖片持續轉動，與 `roll` 相加。負值則反向轉動                                                                                                                                                         |
| `bodies[].flip`        | 否   | `horizontal`, `vertical`, `both` | 無               | 將圖片左右、上下或同時翻轉。不區分大小寫。未知的值會寫入日誌，視為不翻轉                                                                                                                               |
| `bodies[].brightness`  | 否   | 浮點數, 0 至 1                   | `moonBrightness` | 此天體繪製時的亮度，代替 `moonBrightness`，而不是與之相乘。省略時天體使用 `moonBrightness`                                                                                                             |
| `bodies[].auraColor`   | 否   | 十六進位顏色                     | 無               | 天體周圍光暈的顏色，與 [`sun.auraColor`](#天空渲染器) 相同。不設定就沒有光暈                                                                                                                           |
| `bodies[].auraSize`    | 否   | 浮點數                           | `1.5`            | 光暈半徑，為 `bodies[].size` 的倍數，與 `sun.auraSize` 相同。`0` 會隱藏它。沒有 `bodies[].auraColor` 時無效                                                                                            |
| `bodies[].auraHorizon` | 否   | 浮點數, 度                       | `0`              | 設定後，光暈隨天體高度減弱，與 `sun.auraHorizon` 相同。`0` 讓光暈保持不變                                                                                                                              |
| `bodies[].lineCount`   | 否   | 整數, 0 至 64                    | `0`              | 從天體向外輻射的細線數量，與 `sun.lineCount` 相同。`0` 表示不繪製                                                                                                                                      |
| `bodies[].lineStart`   | 否   | 浮點數, 0 至 1000                | `0.25`           | 線的起點位置，以 `bodies[].size` 的倍數表示，與 `sun.lineStart` 相同                                                                                                                                   |
| `bodies[].lineLength`  | 否   | 浮點數, 0 至 1000                | `3`              | 每條線從起點向外延伸的距離，以 `bodies[].size` 的倍數表示，與 `sun.lineLength` 相同。線在末端逐漸淡出直至消失                                                                                          |
| `bodies[].lineWidth`   | 否   | 浮點數, 0 至 10                  | `0.02`           | 線的完整寬度，以 `bodies[].size` 的比例表示，與 `sun.lineWidth` 相同                                                                                                                                   |
| `bodies[].lineColor`   | 否   | 十六進位顏色                     | `#40C0C0C0`      | 線的顏色，與 `sun.lineColor` 相同。8 位為 ARGB，6 位表示完全不透明                                                                                                                                     |
| `stars.count`          | 否   | 整數                             | `1500`           | 星星的數量                                                                                                                                                                                             |
| `stars.size`           | 否   | 浮點數                           | `0.15`           | 最小的星星；最大的比它再大三分之二                                                                                                                                                                     |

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

`fogDimsSky` 讓濃霧遮住天空。[你自己的天空](#天空渲染器)中的太陽、月亮、天體與星星，以及[天空盒與極光](#天空盒極光與彩虹)，會依當下生效的霧濃度乘以 `fogDimsSky` 而淡出，包括[時間視窗](#time-區段)設定的霧在內；天空盒淡出時會轉為霧的顏色。彩虹不會隨之淡出。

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
    "birchTint": "#C0D060"
  }
}
```

`birchTint` 單獨與樺樹葉的顏色相乘。未設定時，樺樹葉與其他樹葉一樣使用 `foliageTint`。

`grassTint` 與草、高草、蕨和甘蔗的顏色相乘，`foliageTint` 與樹葉和藤蔓的顏色相乘。生態域自身的顏色依然會透出來，兩個鍵都可以用在環境的 `sky` 中，季節正是這樣改變植物的。手持物品和選單中的物品維持原色。

`snowColor` 為地面上的雪層與雪方塊染色。生態域自己的 `snowColor` 優先於維度的，而且顏色會像草那樣在生態域邊界上混合。

`waterFogColor` 與 `lavaFogColor` 取代攝影機在水下或熔岩中看到的霧色。夜晚、深度與夜視仍會像對原版顏色一樣使其變暗或變亮。

在此版本中，`waterFogColor` 會在整個維度內取代每個生態域在其 `effects` 中設定的 `water_fog_color`。未設定該鍵時，原版生態域 JSON 的 `water_fog_color` 照常生效。

`starColor` 為星星染色，不論在原版天空，還是你自己於[天空渲染器](#天空渲染器)中設定的天空。`starTwinkle` 讓星星閃爍：星星分成八組，每組以自己的節奏變暗與變亮，其值是變暗的深度，因此值為 `1` 時，一組星星在最暗處會完全淡出。

`lightningColor` 為閃電染色。

| 鍵               | 必填 | 值                                  | 預設          | 作用                                                           |
| ---------------- | ---- | ----------------------------------- | ------------- | -------------------------------------------------------------- |
| `snowColor`      | 否   | 十六進位色碼                        | 白色          | 雪層和雪塊的色調                                               |
| `waterFogColor`  | 否   | 十六進位色碼                        | 生態域的顏色  | 水下的霧色                                                     |
| `lavaFogColor`   | 否   | 十六進位色碼                        | `991A00`      | 熔岩中的霧色                                                   |
| `starColor`      | 否   | 十六進位色碼                        | 白色          | 星星的色調                                                     |
| `starTwinkle`    | 否   | 小數，0 到 1                        | `0.0`         | 星星閃爍時變暗的程度。`0` 表示不閃爍                           |
| `grassTint`      | 否   | 十六進位顏色                        | 白色          | 與草、高草、蕨和甘蔗的顏色相乘                                 |
| `foliageTint`    | 否   | 十六進位顏色                        | 白色          | 與樹葉和藤蔓的顏色相乘                                         |
| `birchTint`      | 否   | 十六進位顏色                        | `foliageTint` | 與樺樹葉的顏色相乘                                             |
| `tintMode`       | 否   | `multiply`, `overlay` 或 `absolute` | `multiply`    | 三種植物染色與植物本身顏色的結合方式：相乘、疊加，或取代其顏色 |
| `lightningColor` | 否   | 十六進位色碼                        | `737380`      | 閃電的色調                                                     |

### 天空盒、極光與彩虹

*維度*

這些鍵同樣位於 `sky` 區段，同樣只在用戶端繪製。

```json
{
  "sky": {
    "skybox": {
      "flip": "both",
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

`skybox` 把你自己的圖片畫在天空上，位於日出光暈、太陽、月亮與星星之後。以完整的材質路徑提供立方體的全部六個面，依立方體展開圖排列：`up` 接在 `north` 的上緣，`down` 接在其下緣，`west` 在其左側，`east` 在其右側，`south` 則在 `east` 之後。或者只提供 `panorama`，以一張 2:1 的圖片環繞整個天空：它的左緣面向北方，順時針經過東、南、西方，最上一列是正上方，最下一列是正下方。缺少某個面又沒有 panorama 的天空盒會被略過，並在日誌中記錄錯誤。

`aurora` 在夜間於北方天空低處懸掛發光的簾幕。它們緩慢起伏，隨日落淡入，白天與下雨時消失。`color` 是簾幕底部的顏色，`topColor` 則是它們在頂部漸變成的顏色。

`skybox.yaw` 從上方看讓天空盒順時針旋轉，`skybox.pitch` 讓它繞東西軸傾斜，`skybox.roll` 讓它繞南北軸傾斜，`skybox.spin` 讓它繞自己的極點持續轉動，單位為每秒（遊戲時間）的度數，在 `pitch` 和 `roll` 之後套用，正值與 `yaw` 一樣從上方看順時針轉動。將 `skybox.followsTime` 設為 `true` 後，它在一天中隨星星一起轉動。`aurora.yaw` 從上方看讓光幕順時針旋轉。彩虹、日出日落的光暈和星星不會轉動。

`rainbow` 在白天雨停之後，於太陽的對側顯示彩虹。它會在雨結束後的兩分鐘內淡出，新的陣雨會將其清除。

天空盒、極光與彩虹各自都可以等待研究解鎖，與[天體](#天空渲染器)相同。為它設定 `gate`，也就是[閘門](#閘門)的名稱，它只會在該閘門為玩家開啟後才顯示。對於彩虹，請以物件代替 `true`。

```json
{
  "sky": {
    "aurora": { "gate": "research_aurora" },
    "rainbow": { "gate": "research_rainbow" }
  }
}
```

原版沒有任何鍵能為維度提供專屬的天空圖片、極光或彩虹，因此它們在每個版本上的運作方式相同。

```json
{
  "sky": {
    "skybox": { "panorama": "mypack:textures/sky/panorama.png" }
  }
}
```

| 鍵                   | 必填 | 值                               | 預設     | 作用                                                                                           |
| -------------------- | ---- | -------------------------------- | -------- | ---------------------------------------------------------------------------------------------- |
| `skybox.<face>`      | 否   | 材質路徑                         | 無       | 立方體的一個面：`up`、`down`、`north`、`east`、`south` 或 `west`。六個面都要提供               |
| `skybox.panorama`    | 否   | 材質路徑                         | 無       | 環繞整個天空的一張圖片，用來取代各個面                                                         |
| `skybox.yaw`         | 否   | 浮點數，度                       | `0`      | 從上方看，讓天空盒順時針旋轉                                                                   |
| `skybox.pitch`       | 否   | 浮點數，度                       | `0`      | 讓天空盒繞東西軸傾斜                                                                           |
| `skybox.roll`        | 否   | 浮點數，度                       | `0`      | 讓天空盒繞南北軸傾斜                                                                           |
| `skybox.spin`        | 否   | 浮點數，度/秒                    | `0`      | 讓天空盒繞自己的極點持續轉動，在 `pitch` 和 `roll` 之後套用                                    |
| `skybox.flip`        | 否   | `horizontal`, `vertical`, `both` | 無       | 將每個面或全景圖左右、上下或同時翻轉。不區分大小寫。未知的值會寫入日誌，視為不翻轉             |
| `skybox.followsTime` | 否   | 布林值                           | `false`  | `true`：天空盒在一天中隨星星一同轉動。`false`：它不轉動                                        |
| `aurora.color`       | 否   | 十六進位顏色                     | `40FF90` | 簾幕底部的顏色                                                                                 |
| `aurora.topColor`    | 否   | 十六進位顏色                     | `8040FF` | 頂部的顏色，簾幕在此淡出                                                                       |
| `aurora.yaw`         | 否   | 浮點數，度                       | `0`      | 從上方看，讓光幕順時針旋轉。`0` 為北方                                                         |
| `rainbow`            | 否   | 布林值或物件                     | `false`  | `true` 或物件：雨後顯示彩虹。`false`：不顯示彩虹                                               |
| `skybox.gate`        | 否   | 閘門名稱                         | 無       | 在此閘門為每位玩家開啟之前，對每位玩家隱藏天空盒。沒有任何閘門使用的名稱會顯示天空盒並記錄錯誤 |
| `aurora.gate`        | 否   | 閘門名稱                         | 無       | 極光同樣適用                                                                                   |
| `rainbow.gate`       | 否   | 閘門名稱                         | 無       | 彩虹同樣適用                                                                                   |

### `physics` 區段

*維度*

| 鍵             | 必填 | 值             | 預設           | 作用                                            |
| -------------- | ---- | -------------- | -------------- | ----------------------------------------------- |
| `gravity`      | 否   | 浮點數，大於 0 | `1.0`          | 此處的下落加速度，為原版的倍率。`0.17` 近似月球 |
| `fallDamage`   | 否   | 浮點數，大於 0 | `1.0`          | 此處的摔落傷害，為倍率                          |
| `arrowGravity` | 否   | 浮點數，大於 0 | 跟隨 `gravity` | 箭在此處的下墜速度，為倍率                      |

這些與範本鍵 `worldGravity` 和 `worldFallDamage` 是相同的倍數，只是設定在維度上。世界範本中針對此維度的 `dimension=value` 一行仍然優先；不帶維度的世界範本值只覆蓋那些自己什麼都沒設定的維度。

### 黑暗傷害

*維度*

```json
{
  "darkDamage": { "damage": 2.0, "interval": 100, "brightness": 0.05 }
}
```

站在光照等於或低於 `brightness` 處的玩家，每隔 `interval` 刻受到一次 `damage` 傷害。創造模式和旁觀模式的玩家不受影響；安裝了 Grue 模組時，所有人都不受影響，改由 Grue 在黑暗中追獵。此時請把該維度的 ID 加入 Grue 自己的維度白名單。`brightness` 是玩家所處位置的光照，取值 0 到 1：`ambientLight` 為 `0` 時，`0.05` 大約相當於光照等級 2 或更低。傷害無視護甲，且只由伺服器計算，所以沒有安裝該模組的玩家同樣會受傷。

| 鍵                       | 必填 | 值                       | 預設   | 作用                                                                                                 |
| ------------------------ | ---- | ------------------------ | ------ | ---------------------------------------------------------------------------------------------------- |
| `darkDamage.damage`      | 否   | 浮點數，大於 0           | `2.0`  | 每次受到的生命值傷害。`2.0` 為一顆心                                                                 |
| `darkDamage.interval`    | 否   | 整數，單位為刻，1 或以上 | `100`  | 兩次傷害之間的刻數。`100` 即 5 秒                                                                    |
| `darkDamage.brightness`  | 否   | 浮點數，0 到 1           | `0.05` | 在此光照或更暗處造成傷害                                                                             |
| `darkDamage.immunity`    | 否   | 藥水名稱                 | 無     | 擁有此效果的玩家不會受到黑暗傷害。與 [曝露](05-creatures-and-hazards.md#曝露設定) 的 `immunity` 相同 |
| `darkDamage.immuneItems` | 否   | 物品名稱清單             | 無     | 穿戴或手持其中任一物品（盔甲欄、雙手與 Curios 欄）的玩家不會受到黑暗傷害。名稱也可以是 `#tag` 或 `*` |
| `darkDamage.immuneTeams` | 否   | 計分板隊伍名稱清單       | 無     | 這些隊伍的成員不會受到黑暗傷害                                                                       |

### 天空事件

*維度*

```json
{
  "skyEvents": [
    { "type": "star", "chance": 0.3, "per": "player_minute", "night": true, "item": "mypack:fallen_star",
      "height": [32, 64], "sound": "mypack:star_fall", "trail": "firework" },
    { "type": "meteor", "chance": { "day": 0.004, "night": 0.007 }, "graceDays": 10, "radius": 1000,
      "keepOff": { "chunks": 14, "ticks": 12000 }, "block": "minecraft:magma_block", "trail": "flame",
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

隕石是一個劃過天空並墜落撞擊的方塊：它會爆炸、留下一個結構，還可能帶來生物。它會落在擲骰所針對的玩家 `radius` 個方塊範圍內。若該地點不在已載入的土地上，隕石會等待，並在該地點首次載入時撞擊，因此隕石也會落在無人之處；`locateAs` 讓每顆隕石都能用 `/rdplserver locate <name>` 找到，包括等待中的隕石。`keepOff` 防止第二顆隕石落在近期隕石的附近。世界的前 `graceDays` 天不會有隕石墜落。伺服器停止時，或其區域卸載時仍在空中的隕石，會隨世界儲存，並在該區域再次載入時繼續墜落、帶著軌跡；撞擊時的行為在擲骰時就已決定。隕石只是一般的墜落方塊、粒子、爆炸和聊天文字，只要 `block` 是原版方塊，沒有模組的玩家也能看見。

| 鍵                                  | 必填 | 值                                                    | 預設                    | 作用                                                                              |
| ----------------------------------- | ---- | ----------------------------------------------------- | ----------------------- | --------------------------------------------------------------------------------- |
| `skyEvents[].type`                  | 是   | `star`、`meteor`                                      | 無                      | 事件的種類。其他類型的項目會被忽略                                                |
| `skyEvents[].item`                  | 是   | 物品 id                                               | 無                      | 墜落的物品。僅適用於星星                                                          |
| `skyEvents[].chance`                | 否   | 浮點數，0 到 1，或 { "day": 浮點數, "night": 浮點數 } | `0.3`                   | 每位玩家每次的機率。`1` 表示每次都會發生。物件形式則分別給出白天和夜晚的機率      |
| `skyEvents[].per`                   | 否   | `player_minute`                                       | `player_minute`         | 機率擲骰的頻率：每位玩家每分鐘一次                                                |
| `skyEvents[].night`                 | 否   | 布林值                                                | `false`                 | `true` 讓事件只在夜晚發生（白天機率為 0）                                         |
| `skyEvents[].height`                | 否   | `[min, max]`，1 到 256                                | `[32, 64]`              | 星星出現的位置距玩家上方的方塊數，或隕石出現的位置距地面上方的方塊數              |
| `skyEvents[].sound`                 | 否   | 音效 id                                               | 無                      | 星星墜落時在玩家附近播放，或隕石撞擊處播放的音效                                  |
| `skyEvents[].trail`                 | 否   | 粒子名稱                                              | 無                      | 沿墜落路徑留下的粒子，如 `firework`                                               |
| `skyEvents[].lightBlock`            | 否   | 方塊 id                                               | 無                      | 僅用於星星。為發光而放在星星所在或落下的空氣格中的方塊，星星移動或消失時移除      |
| `skyEvents[].afterVisit.dimension`  | 否   | 維度名稱或 id                                         | 無                      | 任一玩家造訪該維度後，`afterVisit.chance` 取代 `chance`。給出 `afterVisit` 時必填 |
| `skyEvents[].afterVisit.chance`     | 否   | 浮點數 0 到 1，或 { "day": 浮點數, "night": 浮點數 }  | 事件的值                | 造訪後使用的機率。事件的 `night` 為 `true` 時，白天的值仍為零                     |
| `skyEvents[].graceDays`             | 否   | 整數，0 或以上                                        | `0`                     | 僅適用於隕石。世界開始時不會有隕石墜落的天數                                      |
| `skyEvents[].radius`                | 否   | 整數，0 到 100000                                     | `128`                   | 僅適用於隕石。隕石可能落下的位置距玩家的方塊數                                    |
| `skyEvents[].block`                 | 否   | 方塊 id                                               | `minecraft:magma_block` | 僅適用於隕石。墜落的方塊                                                          |
| `skyEvents[].keepOff.chunks`        | 否   | 整數                                                  | `0`                     | 僅適用於隕石。其他隕石不會落在距此隕石這麼多區塊之內的位置。`0` 表示關閉          |
| `skyEvents[].keepOff.ticks`         | 否   | 整數                                                  | `0`                     | 僅適用於隕石。`keepOff.chunks` 持續生效的時間，以 tick 計                         |
| `skyEvents[].structures`            | 否   | 物件陣列                                              | 無                      | 僅適用於隕石。撞擊處留下的結構，依權重挑選一個，以撞擊點為中心                    |
| `skyEvents[].structures[].template` | 是   | 結構範本 id                                           | 無                      | 結構                                                                              |
| `skyEvents[].structures[].weight`   | 否   | 整數，1 或以上                                        | `1`                     | 被挑中的機率                                                                      |
| `skyEvents[].explosion`             | 否   | 浮點數，0 到 16                                       | `0`                     | 僅適用於隕石。撞擊處爆炸的強度（TNT 為 4）。`0` 表示沒有爆炸                      |
| `skyEvents[].summons`               | 否   | 物件陣列                                              | 無                      | 僅適用於隕石。在撞擊處出現的生物                                                  |
| `skyEvents[].summons[].entity`      | 是   | 實體 id                                               | 無                      | 生物                                                                              |
| `skyEvents[].summons[].min`         | 否   | 整數，0 到 64                                         | `1`                     | 最少出現的數量                                                                    |
| `skyEvents[].summons[].max`         | 否   | 整數，0 到 64                                         | `min`                   | 最多出現的數量                                                                    |
| `skyEvents[].message`               | 否   | 文字                                                  | 無                      | 僅適用於隕石。撞擊時發送給該維度中每位玩家的聊天訊息                              |
| `skyEvents[].locateAs`              | 否   | 名稱                                                  | 無                      | 僅適用於隕石。`/rdplserver locate` 尋找隕石時使用的名稱                           |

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

`windows` 會在每天的某一段時間內改變少數幾個 `sky` 和 `weather` 鍵：這裡是夜間起霧，黎明前後霧變淡、太陽泛起紅色薄霧，而下雨只發生在夜間。`from` 和 `to` 是一天中的時刻，採用慣用的 24000 刻刻度，其中 0 是日出，6000 是正午，12000 是日落，18000 是午夜；它們會隨 `dayLength` 伸縮，因此 13000 一律緊接在日落之後。`from` 大於 `to` 的窗口會跨過午夜。窗口重疊時，清單中靠前的那個生效。設定了 `fixedTime` 時，一天中的時刻不會變動，所以窗口要麼一直生效，要麼永不生效。

窗口開始和結束時，霧和太陽的變化會在一兩秒內淡入淡出。所有窗口之外，使用此維度本身的鍵。

| 鍵                                | 必填 | 值                      | 預設         | 作用                                                                               |
| --------------------------------- | ---- | ----------------------- | ------------ | ---------------------------------------------------------------------------------- |
| `dayLength`                       | 否   | 整數，刻                | `24000`      | 此處一個完整晝夜的長度。月相仍然每 24000 刻轉一圈                                  |
| `windows[].from`                  | 是   | 整數，0 到 24000        |              | 窗口開始的時刻                                                                     |
| `windows[].to`                    | 是   | 整數，0 到 24000        |              | 窗口結束的時刻                                                                     |
| `windows[].sky.fogDensity`        | 否   | 浮點數，0 到 1          | 維度本身的值 | 窗口期間的 [`fogDensity`](#sky-區段)                                               |
| `windows[].sky.fogColor`          | 否   | 十六進位顏色或 `sample` | 維度本身的值 | 窗口期間的 [`fogColor`](#sky-區段)                                                 |
| `windows[].sky.sun.color`         | 否   | 十六進位顏色            | 維度本身的值 | 窗口期間的 [`sun.color`](#天空渲染器)                                              |
| `windows[].sky.sun.auraColor`     | 否   | 十六進位顏色            | 維度本身的值 | 窗口期間的 [`sun.auraColor`](#天空渲染器)                                          |
| `windows[].weather.precipitation` | 否   | `false`                 | 沿用維度的值 | `false`：視窗期間降雨與風暴會逐漸停止，且不再出現                                  |
| `windows[].weather.alwaysRain`    | 否   | 布林值                  | 維度本身的值 | `true`：窗口期間的 [`alwaysRain`](#weather-區段) 生效。`false`：套用維度本身的設定 |

視窗中的任何其他鍵都會被忽略並在日誌中報錯，在 `precipitation` 為 `false` 的維度中使用 `precipitation: true` 或 `alwaysRain: true` 也是如此。

### `weather` 區段

*維度*

| 鍵                      | 必填 | 值                    | 預設                     | 作用                                                                                                                                                               |
| ----------------------- | ---- | --------------------- | ------------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `precipitation`         | 否   | 布林值                | `true`                   | `true`：此處會下雨、下雪與有風暴。`false`：此處永遠不會下雨、下雪或有風暴                                                                                          |
| `lightning`             | 否   | 布林值                | `true`                   | `true`：雨與風暴帶閃電。`false`：雨與風暴不帶閃電                                                                                                                  |
| `snow`                  | 否   | 布林值                | `true`                   | `true`：雪會堆積。`false`：雪永遠不會堆積                                                                                                                          |
| `freeze`                | 否   | 布林值                | `true`                   | `true`：水會結冰。`false`：水永遠不會結冰                                                                                                                          |
| `alwaysRain`            | 否   | 布林值                | `false`                  | `true`：此處一直下雨、沒有晴朗時段，優先於任何 `cycle`。`false`：由 `cycle` 照常設定天氣。`precipitation` 為 `false` 時則省略                                      |
| `cycle.rainTicks`       | 否   | 整數或 `[min, max]`   | `[1000, 4600]`           | 一場陣雨持續的時間                                                                                                                                                 |
| `cycle.clearTicks`      | 否   | 整數或 `[min, max]`   | `[1000, 3000]`           | 陣雨之間的乾燥時段持續的時間                                                                                                                                       |
| `cycle.maxStrength`     | 否   | 浮點數，大於 0 至 1   | `0.6`                    | 陣雨最強的程度。每場陣雨會在此值的四分之一到全部之間變化。雷暴期間，降雨會無視此值，增強到滿強度                                                                   |
| `cycle.thunderTicks`    | 否   | 整數或 `[min, max]`   | 無                       | 雷暴持續的時間。沒有它，循環永遠不會有風暴                                                                                                                         |
| `cycle.calmTicks`       | 否   | 整數或 `[min, max]`   | `[12000, 180000]`        | 風暴之間的平靜期持續的時間                                                                                                                                         |
| `cycle.thunderStrength` | 否   | 浮點數，大於 0 至 1   | `1`                      | 風暴有多暗。只有高於 `0.9` 才會落雷                                                                                                                                |
| `rain.particle`         | 否   | 粒子 id               | `minecraft:rain`         | 雨滴落地處濺起的粒子                                                                                                                                               |
| `rain.sound`            | 否   | 音效名稱              | `minecraft:weather.rain` | 雨聲                                                                                                                                                               |
| `rain.volume`           | 否   | 浮點數                | `0.2`                    | 雨聲的音量，雨落在你頭頂上方時減半                                                                                                                                 |
| `rain.interval`         | 否   | 整數                  | `3`                      | 音效播放的稀疏程度；越高越稀疏，`0` 則每次機會都播放                                                                                                               |
| `rain.color`            | 否   | 十六進位顏色          | `#FFFFFF`                | 落雨的色調                                                                                                                                                         |
| `rain.snowColor`        | 否   | 十六進位顏色          | `#FFFFFF`                | 落雪的色調                                                                                                                                                         |
| `rain.colorMode`        | 否   | `multiply` 或 `solid` | `multiply`               | `rain.color` 如何與雨的紋理結合：`multiply` 會為灰藍色的雨絲染色，所以明亮的顏色會變暗；`solid` 以 `rain.color` 繪製雨絲，保留其形狀與透明度；夜間光照仍會使其變暗 |
| `rain.angle`            | 否   | 浮點數，0 到 180      | `0`                      | 偏離正下方的度數：`90` 為橫向吹，`180` 為直直向上升。繪製時最多傾斜 75 度                                                                                          |
| `rain.heading`          | 否   | 浮點數，度            | `0`                      | 吹向哪個方向：`0` 南，`90` 西，`180` 北，`270` 東                                                                                                                  |
| `rain.splashColor`      | 否   | 十六進位顏色          | 不著色                   | 雨滴落地時水花的色調。沒有它則水花不著色                                                                                                                           |
| `rain.splashUpward`     | 否   | 布林值                | `false`                  | `true`：上升的雨（`angle` 超過 `90`）仍會在地面濺起並播放聲音。`false`：上升的雨不會濺起                                                                           |
| `wind.gust`             | 否   | 浮點數，0 到 90       | `15`                     | 陣風在高峰時加到 `angle` 的度數，永遠不會超過水平                                                                                                                  |
| `wind.every`            | 否   | 整數或 `[min, max]`   | `[200, 600]`             | 一陣風到下一陣風之間的刻數                                                                                                                                         |
| `wind.swing`            | 否   | 浮點數，0 到 180      | `30`                     | 陣風把 `heading` 向任一側擺動的度數                                                                                                                                |

`wind` 區段讓雨帶有陣風。不時有一陣風使雨最多再多傾斜 `gust` 度，並把風向最多往一側擺動 `swing` 度，在四秒內升起並消退；陣風每隔 `every` 刻出現一次。雨與雪會隨之傾斜，維度的環境粒子也會順著雨傾斜的方向飄動，不論有沒有陣風。有 `wind` 區段但沒有 `rain` 區段時，雨使用其預設值。

其他維度共用主世界的雨。`cycle` 讓這個維度擁有自己的天氣：陣雨依上述時間來去，不論主世界在做什麼。有 `thunderTicks` 時也會有風暴，依其自己的時間；風暴遇上陣雨時，會讓陣雨達到最強、使天空變暗，並且在 `lightning` 設為 `true` 時帶來閃電。[世界範本](#世界範本)中的 `weatherCeiling` 仍然限制雨能到達多高。帶有 `precipitation: false` 的[時間視窗](#time-區段)會把降雨限制在一天的其餘時間：已經在下的陣雨會在幾秒內消退，天氣會一直等到視窗結束；帶有 `alwaysRain` 的視窗則讓雨在它所占的那段時間裡傾盆而下。

`rain` 區段會改變此處雨雪的外觀和聲音，無論有沒有 `cycle`；沒有 `cycle` 時，雨雪的外觀和聲音與原版一致。

### `ambience` 區段

*維度*

| 鍵               | 必填 | 值                  | 預設             | 作用                                                                                                                                         |
| ---------------- | ---- | ------------------- | ---------------- | -------------------------------------------------------------------------------------------------------------------------------------------- |
| `music`          | 否   | 音效名稱            | 無               | 在此處取代一般曲目播放的音樂，創造模式也一樣。抵達時會截斷舊曲目                                                                             |
| `musicDelay`     | 否   | 整數或 `[min, max]` | `[12000, 24000]` | 兩首曲目之間的安靜刻數                                                                                                                       |
| `loopSound`      | 否   | 音效名稱            | 無               | 你在此處期間持續循環的音效，抵達時淡入，離開時淡出                                                                                           |
| `ambientSound`   | 否   | 音效名稱            | 無               | 不時播放的音效，即生態域的附加音效                                                                                                           |
| `soundChance`    | 否   | 0.0 到 1.0          | `0.0111`         | 每刻播放 `ambientSound` 的機率                                                                                                               |
| `particle`       | 否   | 粒子 id             | 無               | 在你周圍空氣中飄浮的粒子，例如 `minecraft:ash`、`minecraft:white_ash`、`minecraft:crimson_spore` 或 `minecraft:dust`                         |
| `particleChance` | 否   | 0.0 到 1.0          | `0.00625`        | 其密度，計算方式與現代生態域相同：每刻嘗試 16 格方塊內約 667 個位置，以及 32 格方塊內再多 667 個，每個不是完整方塊的位置，都以此機率顯示粒子 |
| `particleColor`  | 否   | 十六進位色碼        | 無               | 可著色粒子的顏色：`minecraft:dust`、`minecraft:entity_effect` 和 `minecraft:ambient_entity_effect`                                           |

`ambience` 區段為維度提供自己的音樂、音效和飄浮粒子。這些鍵直接提供給遊戲自身的生態域效果（音樂、環境循環音、附加音效和環境粒子），所以聽起來、看起來都和生態域的一樣，「粒子」影像設定也會同樣減少它們。在這裡設定的鍵優先於該維度的所有生態域；省略的鍵保留各生態域自己的，因此帶有自身效果的原版生態域 JSON 同樣有效。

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
        "crops": 2.0, "saplings": 2.0, "animals": 2.0, "breeding": 1.5,
        "byBlock": { "minecraft:wheat": 4.0, "minecraft:melon_stem": 0.0, "#minecraft:saplings": 0.5 },
        "tooltip": "here",
        "waiver": { "blocks": ["minecraft:glass", "#minecraft:impermeable"], "within": 6, "scale": 1.0, "kinds": ["crops", "saplings"], "clear": false },
        "water": { "within": 4, "fluids": ["minecraft:water"], "scale": 0.0, "farmland": true },
        "sneak": { "chance": 0.25, "radius": 3, "height": 1, "blocks": ["minecraft:wheat", "#minecraft:saplings"], "except": ["minecraft:carrots"], "mode": "bonemeal", "ticks": 1, "hunger": 1, "cooldown": 10, "most": 64, "particles": true, "sound": false, "gameModes": ["survival", "adventure"], "items": ["#minecraft:hoes"], "equipment": { "head": "minecraft:leather_helmet" }, "enchantment": "minecraft:unbreaking", "damage": 1, "grass": false, "toggle": true }
      }
    },
    "bloodmoon": {
      "layered": true,
      "fade": 100,
      "sky": { "skyColor": "#5A1010", "fogColor": "#401010" },
      "mobs": { "entities": ["#monster"], "health": 2.0, "damage": 1.5, "speed": 1.2, "effectPool": { "chance": 0.45, "effects": [{ "potion": "minecraft:speed", "weight": 3 }, { "potion": "minecraft:strength", "weight": 3 }, { "potion": "minecraft:invisibility" }] }, "equipment": { "head": { "item": "minecraft:iron_helmet", "dropChance": 0.0 }, "mainhand": { "item": "minecraft:iron_sword" } } }
    },
    "bounty": {
      "loot": { "minecraft:entities/cow": "mypack:entities/rich_cow", "minecraft:chests/simple_dungeon": "mypack:chests/bounty" },
      "trades": [
        { "profession": "minecraft:farmer", "career": "farmer", "level": 1, "buy": { "item": "minecraft:wheat", "min": 10 }, "sell": { "item": "minecraft:emerald" } }
      ]
    },
    "longnight": {
      "rules": { "dayLength": 48000, "weather": "thunder", "difficulty": "hard", "sleep": false, "weatherSpeed": 2.0, "localDifficulty": 3.0, "wakeAt": 1000 }
    },
    "deepwinter": {
      "rules": { "snow": { "place": "any", "freeze": "any", "whenDry": true } }
    },
    "thaw": {
      "rules": { "snow": { "melt": "always", "meltChance": 0.25, "meltBlocks": ["minecraft:snow", "minecraft:ice"] } }
    },
    "siege": {
      "raids": { "every": 72000, "start": "mypack:raid", "waves": 2.0, "points": 2.0 }
    },
    "desertheat": {
      "biomes": ["minecraft:desert"],
      "sky": { "skyColor": "#E0A050", "fogColor": "#D8B070" }
    }
  }
}
```

`environments` 讓維度提供其他外觀，可在遊戲進行中切換。每個環境都是一組疊加在維度自身鍵之上的 `sky` 與 `ambience` 鍵：省略的鍵沿用維度的值，`sun` 或 `aurora` 這類物件會與維度的物件合併，`cloudLayers` 或 `bodies` 這類清單則會取代維度的清單。設定 `sun`、`moon`、`bodies` 或 `stars` 會啟用[天空渲染器](#天空渲染器)，而 `renderSky`、`renderClouds` 與 `renderWeather` 則可關閉並再次開啟原版渲染。環境還可以提供[時間 `windows`](#time-區段)，重疊時會優先於維度自身的時間視窗。環境中無法在此改變 `dayLength`：環境中的 `time.dayLength` 會被忽略並在日誌中記錄錯誤，下方的 `rules.dayLength` 才是用於此的鍵。

`/rdplserver environment <dimension> <name>` 把維度切換到某個環境，`default` 則恢復它自己的外觀；單獨使用 `/rdplserver environment` 會列出每個有環境的維度以及它目前使用的環境。此指令需要權限等級 2，因此函式可以執行它：[卡片規則](08-game-modes.md#卡片)的 `runs`、計分的回合或輪次、突襲或指令方塊都能這樣改變天空，可以在一天中的某個時刻、某一天、玩了一段時間之後或任何其他觸發時進行。維度以其 ID 指定，例如 `minecraft:overworld` 或 `mypack:mars`。使用中的環境會隨世界一起儲存，因此重新啟動後仍會保留，伺服器會在每位玩家加入時、以及環境改變時向所有人傳送它。[時間窗口](#time-區段)仍會疊加在它之上生效。

`layered` 為 `true` 的環境不會取代正在使用的全維度環境（例如季節）：它像帶 `biomes` 的環境一樣在旁邊啟用，覆蓋整個維度或自己的 `biomes`。它省略的鍵取自下層環境，因此只給出 `skyColor` 的血月保留季節的色調，只給出 `crops` 的保留季節的 `saplings`。`fade` 是環境啟用時霧的濃度、霧的顏色與太陽顏色逐漸出現、停用時逐漸消退所用的刻數；預設值 `0` 會一次改變。

帶有 `biomes` 的環境只在這些生態域中生效。`/rdplserver environment <dimension> <name>` 會在整個維度所用的環境之外額外開啟它，`/rdplserver environment <dimension> <name> off` 則再次關閉它；對整個維度所用的環境使用 `off`，會讓維度恢復它自己的外觀。可以同時開啟多個，它們的生態域重疊時，最後開啟的那個優先。站在其某個生態域中的玩家會看到它，其他地方的維度看起來和之前一樣。每個使用中的環境都以同樣的方式列出、儲存和傳送。

環境還可以帶一個 `spawning` 區段，在環境開啟期間改變維度中的自然生成。其中的速率鍵與上限鍵，名稱和含義與[生成](09-control-1.md#生成)相同，並會取代世界與生態域的值。`weights` 依倍數調整某個指定生物被選中的頻率：`10` 表示機率高出十倍，`0` 表示它不再自行生成。帶有 `biomes` 時，該區段只在這些生態域中生效；多個環境重疊的地方，由最後開啟的那個決定，與天空相同。上限和原版一樣，在整個維度範圍內統計該生物種類，但只在該區段生效的地方限制新的生成。該區段沒有寫出的鍵沿用通常的值。關閉環境會立刻結束這一切：已經生成的生物會保留。速率在世界的生成速率生效的任何地方都適用，包括生怪磚生成的生物；上限和權重只影響自然生成，生怪蛋與指令永遠不受影響。

環境還可以帶一個 `growth` 區段，在環境開啟期間加快或減慢該維度中的生長。`crops` 涵蓋農作物、莖類、可可豆、地獄疣、甘蔗、仙人掌、歌萊花，以及任何透過 Forge 作物事件生長的模組植物；`saplings` 涵蓋長成樹的樹苗；`animals` 涵蓋幼年動物長大的速度；`breeding` 涵蓋繁殖過的動物多快可以再次繁殖，設為 `0` 時，餵食的動物不再產生幼崽。每個鍵都是 `0` 到 `100` 的倍率：`1` 為一般速度，`0.5` 為一半，`2` 為兩倍，`0` 為停止。超過 1 時，每當遊戲選中植物進行生長，它都會獲得額外的生長機會，因此光照、土壤和水仍然有作用。骨粉、餵食和指令永遠不受影響。帶有 `biomes` 時，該區段只在這些生態域中生效；多個環境重疊的地方，由最後開啟的那個決定，與天空相同。該區段沒有寫出的鍵沿用一般速度。關閉環境會立刻恢復一般速度；已經長出的內容維持不變。

在 `growth` 裡，`byBlock` 為單一作物或樹苗方塊，或為一組方塊，設定速度，取代 `crops` 或 `saplings` 的值：鍵是 `minecraft:wheat` 這樣的方塊 ID，或是以 `#` 開頭的方塊標籤，例如 `#minecraft:saplings`，值是 `0` 到 `100` 的數字。方塊 ID 優先於標籤，兩個標籤都符合時，先寫的那個生效。`tooltip` 會在種子、樹苗或作物物品上顯示速度：`here` 顯示持有者所在環境的速度，`year` 還會為維度的每個季節多加一行，預設的 `off` 什麼也不顯示。這需要客戶端安裝此模組，所以將 `vanillaClients` 設為 `true` 時不會顯示任何內容。`waiver` 會提高頭上有列出方塊的植物的速度，例如冬季作物上方的玻璃：只要 `blocks` 中的某個方塊位在植物正上方 `within` 格以內，該植物就會依 `kinds` 所列的種類，以 `scale` 而不是環境的速度生長。將 `clear` 設為 `true` 後，植物與列出的方塊之間不能有完全不透明的方塊，所以中間有一層石半磚屋頂時，這項例外就會失效。動物和繁殖從不使用 `byBlock` 和 `waiver`。

`water` 會讓它覆蓋的植物需要附近有列出的流體：左右 `within` 格以內、上下 `height` 層以內，只要有一個方塊含有 `fluids` 中的某種流體（可以寫流體 ID，或以 `#` 開頭的流體標籤），該植物即視為有水。`flowing` 為 `true` 時流動的流體也計入，為 `false` 時只計算水源方塊，含水的方塊也同樣計入。不寫 `blocks` 時，它覆蓋作物和莖方塊（包括整合包的作物），以及樹苗（包括整合包的樹苗）；仙人掌、甘蔗、地獄疣、紫頌果、可可豆和其他模組的植物，只有在 `blocks` 中寫明時才會被覆蓋。`except` 則把方塊從兩者中排除。沒有找到水時，速度（季節、`byBlock` 或 `waiver` 給出的速度）乘以 `scale`，所以 `scale` 為 `0` 會停止生長，`0.25` 則以四分之一的速度生長；速度已經為零的植物不會被搜尋。`farmland` 和 `rain` 分別把濕潤的耕地方塊和落在植物上的雨當作水；`waiver` 為 `true` 時，環境 `waiver` 適用的植物不需要水，為 `false` 時仍需要水；`bonemeal` 為 `true` 時，對沒有水的被覆蓋植物使用骨粉會被拒絕，且不消耗骨粉，為 `false` 時照常使用。`breaks` 為 `true` 時，沒有水的被覆蓋植物會在下一次生長嘗試時脫落並掉落戰利品，而不只是停止生長；為 `false` 時它們只是停止生長。在 `waiver` 或雨下的植物，以及未載入區塊中的植物，永遠不會被破壞。搜尋遇到未載入區塊時視為找到水，所以已載入區域的邊緣不會讓植物停止或被破壞。RDPL 從不把原版作物變為含水狀態，所以站在水裡的植物不算有水。Dynamic Trees 的樹苗不會被生長或 `breaks` 影響；列在 `blocks` 中的那些只受 `bonemeal` 影響。`tooltip` 為 `true` 時，種子和樹苗上會多出一行水的資訊。

在 `growth` 裡，`sneak` 讓玩家蹲下時催生周圍的植物。玩家每次在地面上開始蹲下，距離其左右 `radius` 格、上下 `height` 格以內的每株植物都有 `chance` 的機率生長，最多 `most` 株，由近到遠。`mode` 為 `bonemeal` 時，植物如同被施了骨粉一樣生長，不受光照影響；為 `tick` 時，它會獲得 `ticks` 次隨機刻（預設一次），仍受光照和其他生長規則約束，通常比骨粉慢。`mode` 為 `auto` 時，能吃骨粉的植物以骨粉方式生長，其他會隨機刻的植物（甘蔗、仙人掌、成熟的莖等）獲得 `ticks` 次隨機刻，最多 16 次，這也是 `tick` 模式的隨機刻次數上限。不設 `blocks` 時，植物為作物、莖、可可豆、下界疣和樹苗，以及 `minecraft:crops` 和 `minecraft:saplings` 標籤中的所有方塊；`blocks` 可改用方塊 ID 列表，或 `#` 加方塊標籤（例如 `#minecraft:saplings`）取代這一預設範圍，`except` 列出即使被 `blocks` 或預設範圍選中也永不生長的方塊。在該環境中生長速度為 `0` 的植物（透過 `crops`、`saplings`、`byBlock` 或 `waiver` 設定）不會因蹲下而生長，其他速度不改變這一點。`hunger` 讓每次生長了東西的蹲下消耗相應的飢餓值點數，直接從飢餓值中扣除，玩家飢餓值低於它時蹲下會被忽略；創造模式玩家不消耗。`cooldown` 是同一玩家兩次計入的蹲下之間的最少遊戲刻數，因此按住按鍵或快速連按不會多長出植物。`particles` 在每株生長的植物上顯示骨粉火花，`sound` 加入骨粉音效，`gameModes` 限定哪些遊戲模式計入，旁觀者永遠不計入。`items` 讓蹲下只在任一手中持有匹配物品時計入，物品可以是物品 ID，也可以是 `#` 加物品標籤（例如 `#minecraft:hoes`），`equipment` 只在列出的每個槽位都有匹配物品時計入，`enchantment` 還要求每件匹配物品都帶有該附魔；每生長一株植物，`damage` 會從這些物品上扣除相應的耐久度，創造模式玩家的物品不扣耐久。`grass` 讓副手持草方塊的玩家把範圍內的泥土以 `chance` 的機率變為草。`toggle` 允許每位玩家用 `/rdplserver sneak on` 和 `/rdplserver sneak off` 為自己開啟或關閉此效果（不帶參數則切換）；選擇會被記住，只有 `toggle` 不為 `true` 時，該命令才只回報效果已關閉。`radius` 最大可達 16，範圍越大開銷越大，因此 `most` 仍會限制每次蹲下生長的植物數量。它只在伺服器或整合伺服器上生效，假玩家（以玩家身分運作的機器）永遠不計入。

環境還可以帶一個 `mobs` 區段，在該環境開啟期間改變維度中的生物，適合血月之類的事件。`entities` 依 ID 指定要改變的生物，或依類別以 `#monster`、`#creature`、`#ambient`、`#water_creature` 或 `#skeleton` 指定；省略時涵蓋所有怪物。`except` 以同樣的形式列出該區段不改變的生物，且只有被 `entities` 涵蓋的生物才會受其影響。`fireImmune` 設為 `true` 時，只要該環境開啟，生物就不會因陽光、火焰或岩漿而著火。`mobs` 也可以是此類物件的清單，每個物件有各自的 `entities`；生物會採用清單中第一個涵蓋它的物件。`health`、`damage` 和 `speed` 分別乘以生物的最大生命值、近戰攻擊傷害和行走速度；生物的目前生命值會隨最大值一起變化。`equipment` 會在生物空著的欄位放入一件物品，並指定它死亡時掉落的機率。生物採用哪個環境，取決於它生成或載入時所站的位置，而且每次切換環境時，所有已載入的生物都會重新判定一次；`biomes` 和重疊的處理方式與天空相同。只要該環境保持開啟，生物就保留這些改變，重新啟動後也一樣。環境關閉時，生物的生命值、傷害和速度恢復原樣，環境給予的裝備如果還在生物身上，就會被收回。`effects` 會在環境開啟期間為每個生物提供藥水效果，每個效果包含一個 `potion` id 與一個 `amplifier`（0 為一級），且不顯示粒子；已有該藥水效果的生物會保留自己的效果，不死生物則不會獲得再生或中毒。環境關閉時效果即消失。`effectPool` 的作用與 `effects` 類似，但每個生物最多只會獲得一種效果，從池中隨機挑選，而 `chance` 決定生物是否會獲得效果。`vanish` 設為 `true` 時，環境關閉時，或生物在環境結束後才載入時，生物會像消失一樣不掉落物品而直接消失；永遠不會消失的生物，例如用命名牌命名或撿過物品的生物，則會保留並恢復正常。`targets` 列出環境開啟期間生物會追獵的實體 id，包括 `minecraft:player`，因此設定 `"targets": ["minecraft:player"]` 的狼會把玩家當作目標並露出紅眼。只有具備自身攻擊能力的行走生物，例如狼、蜘蛛或殭屍，才會執行此設定，且已馴服的生物永遠不會。環境關閉時，生物會放棄追獵，狼也會平靜下來。箭、火球和爆炸的傷害不變，玩家也永遠不會被改變。

環境還可以帶有 `loot` 區段，在環境開啟期間把一張戰利品表換成另一張：生物掉落、釣魚、進度獎勵，以及世界生成的箱子和運輸礦車。箱子在第一次打開時才被填充，所以由那一刻開啟的環境決定裡面的內容。把一張表對應到 `minecraft:empty`，就什麼都不會掉落。`trades` 區段按[交易](04-crafting-loot-and-trade.md#交易)的格式列出交易；它提到的職業的村民，在環境開啟期間會提供這些交易（最高到自己的等級）來取代自己原有的交易，環境關閉後則恢復自己的交易。每個村民兩份都會保留：已完成的交易、售罄的交易和補貨，會在環境回來時從原處繼續，重新啟動之後也一樣。列出的每個職業都要給出 1 級交易，否則該職業的新村民沒有任何交易可提供。流浪商人不會被改變。`biomes` 和重疊的處理與天空相同。

環境還可以帶有 `rules` 區段，在環境開啟期間改變世界的運作方式。`dayLength` 像 [`time.dayLength`](#time-區段) 一樣拉長一天，`weather` 把天氣固定為 `clear`、`rain` 或 `thunder`，`weatherSpeed` 讓維度的天氣來去得更快或更慢，`0` 則維持現狀；沒有 `weather.cycle` 時，它會加快主世界的天氣，其他維度與主世界共用這一天氣。`difficulty` 在此處取代世界的難度，優先於 `worldDifficulty`；`localDifficulty` 設定局部難度，範圍 `0` 到 `6.75`，決定生物帶著盔甲生成或撿取物品的頻率。`sleep` 為 `false` 時無人能睡覺，已經入睡的人會醒來；`wakeAt` 設定睡過一夜後結束的時刻，與原版跳過夜晚一樣，只在主世界移動時鐘。`sleep`、`localDifficulty` 和 `snow` 對 `biomes` 與重疊的處理，與天空相同；其他鍵涵蓋整個維度，因此帶 `biomes` 的環境若給出這類鍵，會記入日誌並忽略該鍵。關閉環境會立即恢復一切；天氣在幾秒內逐漸恢復。

在 `rules` 中，`snow` 決定環境開啟期間雪在哪裡積累、水在哪裡結冰。`place` 和 `freeze` 各自取四個值之一。`default` 保留維度的 `weather.snow` 或 `weather.freeze` 以及原版的寒冷生物群系判定。`biome` 保留寒冷生物群系判定，但忽略維度 `weather` 區塊中的 `false`。`any` 讓每個生物群系都能積雪或結冰，無論它多溫暖，同樣忽略那個 `false`。`never` 則禁止。雪只在下雨時積累，水在晴天也會結冰，與原版一致；仍需要露天、方塊光照低於 10，並且地面能承載積雪。`whenDry` 開啟後，即使不下雨，雪也會在每位玩家周圍、遊戲對方塊進行隨機刻的範圍內積累，速度大致與下雨時相當。`melt: always` 會在同一範圍內、每根立柱的頂部融化 `meltBlocks` 中的方塊，不論光照或生物群系如何。雪層每次減少一層，冰會變成水，若維度的 `waterVaporizes` 設為 `true` 則直接消失。列表中的其他方塊，例如 `minecraft:snow_block`，會被移除。`meltChance` 是被檢查的立柱融化的機率：設為 `1` 時，玩家附近的立柱融化的頻率大致與下雨時給它加一層的頻率相當，預設值比這慢十六倍。`melt: always` 時，`whenDry` 不起任何作用。任何內容都不會儲存：環境關閉時，融化會停在當時的狀態，已經融化或積累的部分保持不變。

環境還可以帶一個 `raids` 區塊，在環境開啟期間改變維度中的[突襲](08-game-modes.md#突襲)。給出 `every` 後，每位玩家會統計自己在環境開啟的地方度過的刻數。計數達到 `every` 時，`start` 中列出的某個突襲會在該玩家身邊開始，就像他帶著該突襲的 `omen` 一樣：在他所處的村莊中，或者在突襲帶有 `anywhere` 時在他周圍。若突襲無法在那裡開始，計數保持滿值，時鐘每秒再試一次。任何開始的突襲都會把其 `reach` 範圍內每位玩家的計數重置為 0，因此 `every` 是兩次突襲之間的最短間隔。`waves` 和 `points` 會乘以在該環境下開始的每個突襲的波數和積分，由 `omen` 觸發的和由 `/rdplserver raid` 觸發的也包括在內。兩者都會四捨五入，突襲至少有一波；超出突襲自身清單的末尾後，它的最後一波會再次到來。突襲會保留開始時的波數和積分，即使環境之後關閉也是如此，它們會隨突襲一起儲存。有 `biomes` 時，時鐘按玩家所在位置判斷，波數和積分按突襲的中心判斷。多個環境重疊的地方，由最後開啟的那個決定。沒有環境給出 `every` 的地方計數暫停，計數隨玩家儲存，每個維度一個。

| 鍵                                                     | 必填               | 值                                         | 預設                                  | 作用                                                                                                                                                                                                                                                                                                |
| ------------------------------------------------------ | ------------------ | ------------------------------------------ | ------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `environments.<name>`                                  | 否                 | 物件                                       | 無                                    | 一個環境。名稱為一個單字，除 `default` 外皆可                                                                                                                                                                                                                                                       |
| `environments.<name>.biomes`                           | 否                 | 生態域名稱清單                             | 所有生態域                            | 生態域 id，例如 `minecraft:desert`，或用 `#tag` 表示生態域標籤，例如 `#minecraft:is_ocean`。這樣環境只在這些生態域中生效                                                                                                                                                                            |
| `environments.<name>.layered`                          | 否                 | true 或 false                              | `false`                               | `true`：環境啟用後不占用正在使用的季節或其他全維度環境的位置，而是疊在其上。它省略的鍵，無論屬於 `sky` 或 `ambience`、`growth` 或 `spawning`，還是整個 `mobs`、`loot`、`trades` 或 `raids` 區塊，都保留下層環境的值。覆蓋整個維度或自己的 `biomes`。這類環境的 `rules` 遵循帶 `biomes` 的環境的規則 |
| `environments.<name>.fade`                             | 否                 | 刻數的整數，0 到 1200                      | `0`                                   | 環境啟用時天空出現、停用時消退所用的刻數（疊加的環境或生態域環境在玩家看到它開始或結束時漸變）。漸變的是霧的濃度與顏色以及太陽顏色；天空的其他鍵都一次改變。`0` 全部一次改變                                                                                                                        |
| `environments.<name>.sky`                              | 否                 | 物件                                       | 無                                    | [`sky` 區段](#sky-區段)中的鍵，但世界載入時只設定一次的鍵除外：`hasSkyLight`、`surfaceWorld`、`respawn`、`respawnDimension`、`spawning`、`nether`、`beds`、`waterVaporizes`、`groundLevel`、`movementFactor`、`fixedTime` 與 `ambientLight`                                                         |
| `environments.<name>.ambience`                         | 否                 | 物件                                       | 無                                    | [`ambience` 區段](#ambience-區段)中的鍵                                                                                                                                                                                                                                                             |
| `environments.<name>.time.windows`                     | 否                 | 物件清單                                   | 無                                    | 加在維度自身之前的[時間視窗](#time-區段)。此處不得設定其他 `time` 鍵                                                                                                                                                                                                                                |
| `environments.<name>.spawning`                         | 否                 | 物件                                       | 無                                    | [生成](09-control-1.md#生成)中的倍率和上限鍵，外加 `weights`                                                                                                                                                                                                                                        |
| `environments.<name>.spawning.weights`                 | 否                 | 實體 ID 對應倍率的物件                     | 無                                    | 在該生物所在的每個生成清單中縮放它的權重；`0` 使它不再自然生成                                                                                                                                                                                                                                      |
| `environments.<name>.spawning.minDistance`             | 否                 | 數字，0 到 128                             | 原版的 24                             | 世界生成的生物可以出現在距玩家最近的位置，以方塊計                                                                                                                                                                                                                                                  |
| `environments.<name>.growth`                           | 否                 | 物件                                       | 無                                    | `crops`、`saplings`、`animals` 與 `breeding` 的速度                                                                                                                                                                                                                                                 |
| `environments.<name>.growth.crops`                     | 否                 | 數字，0 到 100                             | `1`                                   | 農作物生長速度；`0` 使其停止                                                                                                                                                                                                                                                                        |
| `environments.<name>.growth.saplings`                  | 否                 | 數字，0 到 100                             | `1`                                   | 樹苗生長速度；`0` 使其停止                                                                                                                                                                                                                                                                          |
| `environments.<name>.growth.mushrooms`                 | 否                 | 數字，0 到 100                             | `1`                                   | 小蘑菇擴散的速度；`0` 表示停止                                                                                                                                                                                                                                                                      |
| `environments.<name>.growth.animals`                   | 否                 | 數字，0 到 100                             | `1`                                   | 幼年動物長大的速度；`0` 使其維持幼年                                                                                                                                                                                                                                                                |
| `environments.<name>.growth.breeding`                  | 否                 | 數字，0 到 100                             | `1`                                   | 繁殖後等待時間流逝的速度；`0` 使繁殖停止                                                                                                                                                                                                                                                            |
| `environments.<name>.growth.byBlock`                   | 否                 | 方塊 ID 或 `#標籤` 對應數字的物件          | 無                                    | 單一作物或樹苗方塊，或一組方塊的速度，取代 `crops` 或 `saplings`。方塊 ID 優先於標籤；兩個標籤都符合時先寫的生效                                                                                                                                                                                    |
| `environments.<name>.growth.tooltip`                   | 否                 | `"off"`、`"here"`、`"year"`                | `"off"`                               | 在種子、樹苗和作物物品上顯示速度：`here` 為持有者所在的環境，`year` 再為每個季節加一行                                                                                                                                                                                                              |
| `environments.<name>.growth.waiver`                    | 否                 | 物件                                       | 無                                    | 植物上方有列出的方塊時，取代該植物的生長速度                                                                                                                                                                                                                                                        |
| `environments.<name>.growth.waiver.blocks`             | 有 `waiver` 時必填 | 方塊 ID 或 `#標籤` 的清單                  | 無                                    | 會計入的方塊                                                                                                                                                                                                                                                                                        |
| `environments.<name>.growth.waiver.within`             | 否                 | 1 到 64 的整數                             | `8`                                   | 在植物上方尋找多少格                                                                                                                                                                                                                                                                                |
| `environments.<name>.growth.waiver.scale`              | 否                 | 0 到 100 的數字                            | `1`                                   | 例外生效時代替使用的速度                                                                                                                                                                                                                                                                            |
| `environments.<name>.growth.waiver.kinds`              | 否                 | `crops`、`saplings` 的清單                 | 兩者                                  | 例外涵蓋哪些種類                                                                                                                                                                                                                                                                                    |
| `environments.<name>.growth.waiver.clear`              | 否                 | `true` 或 `false`                          | `false`                               | `true` 要求植物與列出的方塊之間沒有完全不透明的方塊；`false` 無論中間隔著什麼都算數                                                                                                                                                                                                                 |
| `environments.<name>.growth.water`                     | 否                 | 物件                                       | 無                                    | 讓它覆蓋的植物需要附近有列出的流體才能以正常速度生長                                                                                                                                                                                                                                                |
| `environments.<name>.growth.water.within`              | 否                 | 1 到 16 的整數                             | `4`                                   | 左右方向上查找的距離（格）；4 與原版耕地的範圍相同                                                                                                                                                                                                                                                  |
| `environments.<name>.growth.water.fluids`              | 否                 | 流體 ID 或 `#標籤` 的列表                  | `["minecraft:water"]`                 | 計入的流體，例如 `minecraft:water`、`#minecraft:water` 或整合包流體的 ID；流動的流體視為水源。列表中沒有可用的項目時退回為水                                                                                                                                                                        |
| `environments.<name>.growth.water.kinds`               | 否                 | `crops`、`saplings` 的列表                 | 兩者                                  | 哪些種類需要水                                                                                                                                                                                                                                                                                      |
| `environments.<name>.growth.water.blocks`              | 否                 | 方塊 ID 或 `#標籤` 的列表                  | 無                                    | 寫出後，只有這些方塊需要水，取代預設的集合                                                                                                                                                                                                                                                          |
| `environments.<name>.growth.water.except`              | 否                 | 方塊 ID 或 `#標籤` 的列表                  | 無                                    | 永遠不需要水的方塊                                                                                                                                                                                                                                                                                  |
| `environments.<name>.growth.water.scale`               | 否                 | 0 到 1 的數字                              | `0`                                   | 沒有水時的速度倍率；`0` 停止生長，`0.25` 為四分之一                                                                                                                                                                                                                                                 |
| `environments.<name>.growth.water.flowing`             | 否                 | `true` 或 `false`                          | `true`                                | `true` 時流動的水也算作水。`false` 時只計算水源方塊，含水的方塊算作水源                                                                                                                                                                                                                             |
| `environments.<name>.growth.water.height`              | 否                 | 0 到 4 的整數                              | `1`                                   | 植物上下各查找的層數                                                                                                                                                                                                                                                                                |
| `environments.<name>.growth.water.shape`               | 否                 | `"box"` 或 `"diamond"`                     | `"box"`                               | `box` 為植物周圍的方形，`diamond` 為菱形，即兩個水平距離之和不超過 `within`                                                                                                                                                                                                                         |
| `environments.<name>.growth.water.farmland`            | 否                 | `true` 或 `false`                          | `false`                               | `true` 時，植物下方的濕潤耕地方塊算作水，前提是 `fluids` 中有水，且不需搜尋。`false`：耕地從不算作水                                                                                                                                                                                                |
| `environments.<name>.growth.water.rain`                | 否                 | `true` 或 `false`                          | `false`                               | `true` 時，落在植物上的雨算作水。`false`：雨不算作水                                                                                                                                                                                                                                                |
| `environments.<name>.growth.water.bonemeal`            | 否                 | `true` 或 `false`                          | `false`                               | `true` 時，對沒有水的被覆蓋植物使用骨粉會被拒絕，且不消耗骨粉。`false`：照常對它使用骨粉                                                                                                                                                                                                            |
| `environments.<name>.growth.water.waiver`              | 否                 | `true` 或 `false`                          | `false`                               | `true` 時，環境的 `waiver` 適用於該植物時不需要水。`false`：仍需要水                                                                                                                                                                                                                                |
| `environments.<name>.growth.water.breaks`              | 否                 | `true` 或 `false`                          | `false`                               | `true` 時，沒有水的被覆蓋植物會在下一次生長嘗試時脫落並掉落戰利品；莖會留下它的果實。`false`：沒有水的植物不受影響                                                                                                                                                                                  |
| `environments.<name>.growth.sneak`                     | 否                 | 物件                                       | 無                                    | 玩家蹲下時催生附近的植物；以下各鍵都是選填的                                                                                                                                                                                                                                                        |
| `environments.<name>.growth.sneak.chance`              | 否                 | 大於 0 且至多為 1 的數                     | `0.25`                                | 每次蹲下時一株植物生長的機率                                                                                                                                                                                                                                                                        |
| `environments.<name>.growth.sneak.radius`              | 否                 | 整數，1 到 16                              | `3`                                   | 玩家左右兩側各延伸的格數                                                                                                                                                                                                                                                                            |
| `environments.<name>.growth.sneak.height`              | 否                 | 整數，0 到 2                               | `1`                                   | 玩家腳部上方和下方延伸的格數                                                                                                                                                                                                                                                                        |
| `environments.<name>.growth.sneak.blocks`              | 否                 | 方塊 ID 或 `#名稱` 的列表                  | 作物和樹苗                            | 會生長的植物，取代預設範圍（`#名稱` 為方塊標籤）                                                                                                                                                                                                                                                    |
| `environments.<name>.growth.sneak.except`              | 否                 | 方塊 ID 或 `#名稱` 的列表                  | 無                                    | 永不生長的方塊                                                                                                                                                                                                                                                                                      |
| `environments.<name>.growth.sneak.mode`                | 否                 | `"bonemeal"`、`"tick"`、`"auto"`           | `"bonemeal"`                          | 骨粉生長、隨機刻，或能用骨粉時用骨粉、其他情況用隨機刻                                                                                                                                                                                                                                              |
| `environments.<name>.growth.sneak.ticks`               | 否                 | 整數，1 到 16                              | `1`                                   | `tick` 和 `auto` 模式下每株植物的隨機刻次數                                                                                                                                                                                                                                                         |
| `environments.<name>.growth.sneak.hunger`              | 否                 | 數，0 到 20                                | `0`                                   | 每次生長了東西的蹲下所消耗的飢餓值點數；低於它時蹲下被忽略                                                                                                                                                                                                                                          |
| `environments.<name>.growth.sneak.cooldown`            | 否                 | 整數，4 到 600                             | `10`                                  | 兩次計入的蹲下之間的遊戲刻數                                                                                                                                                                                                                                                                        |
| `environments.<name>.growth.sneak.most`                | 否                 | 整數，1 到 256                             | `64`                                  | 每次蹲下最多生長的植物數                                                                                                                                                                                                                                                                            |
| `environments.<name>.growth.sneak.particles`           | 否                 | `true` 或 `false`                          | `true`                                | `true`：生長的植物上顯示骨粉火花。`false`：不顯示火花                                                                                                                                                                                                                                               |
| `environments.<name>.growth.sneak.sound`               | 否                 | `true` 或 `false`                          | `false`                               | `true`：生長的植物上播放骨粉音效。`false`：不播放音效                                                                                                                                                                                                                                               |
| `environments.<name>.growth.sneak.gameModes`           | 否                 | `survival`、`creative`、`adventure` 的列表 | 三者皆是                              | 計入蹲下的遊戲模式                                                                                                                                                                                                                                                                                  |
| `environments.<name>.growth.sneak.items`               | 否                 | 物品 ID 或 `#名稱` 的列表                  | 無                                    | 僅當任一手中持有匹配物品時蹲下才計入（`#名稱` 為物品標籤）                                                                                                                                                                                                                                          |
| `environments.<name>.growth.sneak.equipment`           | 否                 | 槽位到物品 ID 或 `#名稱` 的物件            | 無                                    | 列出的每個槽位（`head`、`chest`、`legs`、`feet`、`mainhand`、`offhand`）都必須有匹配物品                                                                                                                                                                                                            |
| `environments.<name>.growth.sneak.enchantment`         | 否                 | 附魔 ID                                    | 無                                    | 每件匹配物品都必須帶有該附魔                                                                                                                                                                                                                                                                        |
| `environments.<name>.growth.sneak.damage`              | 否                 | 整數，0 到 64                              | `0`                                   | 每生長一株植物，從每件匹配物品上扣除的耐久度                                                                                                                                                                                                                                                        |
| `environments.<name>.growth.sneak.grass`               | 否                 | `true` 或 `false`                          | `false`                               | `true`：副手持草方塊時，範圍內的泥土變為草。`false`：不會                                                                                                                                                                                                                                           |
| `environments.<name>.growth.sneak.toggle`              | 否                 | `true` 或 `false`                          | `false`                               | `true`：玩家可以用 `/rdplserver sneak` 為自己開關此效果。`false`：玩家無法切換此效果                                                                                                                                                                                                                |
| `environments.<name>.mobs`                             | 否                 | 物件                                       | 無                                    | 在環境開啟期間改變生物                                                                                                                                                                                                                                                                              |
| `environments.<name>.mobs.entities`                    | 否                 | 實體 ID 或類別的清單                       | `["#monster"]`                        | ID，如 `minecraft:zombie`，或 `#monster`、`#creature`、`#ambient`、`#water_creature`、`#skeleton`                                                                                                                                                                                                   |
| `environments.<name>.mobs.except`                      | 否                 | 實體 ID 或類別的清單                       | 無                                    | 即使 `entities` 涵蓋，該區段也不改變的生物                                                                                                                                                                                                                                                          |
| `environments.<name>.mobs.fireImmune`                  | 否                 | 布林值                                     | `false`                               | `true`：環境開啟期間生物不會著火                                                                                                                                                                                                                                                                    |
| `environments.<name>.mobs.health`                      | 否                 | 大於 0 的數字                              | `1`                                   | 乘以最大生命值                                                                                                                                                                                                                                                                                      |
| `environments.<name>.mobs.damage`                      | 否                 | 0 或更大的數字                             | `1`                                   | 乘以近戰攻擊傷害                                                                                                                                                                                                                                                                                    |
| `environments.<name>.mobs.speed`                       | 否                 | 0 或更大的數字                             | `1`                                   | 乘以行走速度；`0` 使生物停在原地                                                                                                                                                                                                                                                                    |
| `environments.<name>.mobs.equipment`                   | 否                 | 欄位對應物品的物件                         | 無                                    | 欄位有 `mainhand`、`offhand`、`head`、`chest`、`legs`、`feet`；只會填入空欄位                                                                                                                                                                                                                       |
| `environments.<name>.mobs.equipment.<slot>.item`       | 是                 | 物品 ID                                    | 無                                    | 給予的物品                                                                                                                                                                                                                                                                                          |
| `environments.<name>.mobs.equipment.<slot>.dropChance` | 否                 | 數字，0 到 1                               | `0.085`                               | 生物死亡時該物品掉落的機率                                                                                                                                                                                                                                                                          |
| `environments.<name>.mobs.effects`                     | 否                 | 物件清單                                   | 無                                    | 環境開啟期間，生物攜帶的藥水效果                                                                                                                                                                                                                                                                    |
| `environments.<name>.mobs.vanish`                      | 否                 | true 或 false                              | `false`                               | `true`：環境結束時生物會消失，除非這些生物永不消失                                                                                                                                                                                                                                                  |
| `environments.<name>.mobs.targets`                     | 否                 | 實體 id 清單                               | 無                                    | 環境開啟期間，生物會追獵的生物或 `minecraft:player`                                                                                                                                                                                                                                                 |
| `environments.<name>.mobs.effectPool`                  | 否                 | 物件                                       | 無                                    | 環境首次影響到生物時，一次性給每個生物最多一個從 `effects` 中隨機選出的效果；與 `effects` 一樣，持續時間與環境相同，已有該藥水效果的生物保留自己的                                                                                                                                                  |
| `environments.<name>.mobs.effectPool.chance`           | 否                 | 0 到 1 的數                                | `1`                                   | 生物從池中獲得效果的機率。`0.45` 會讓 55% 的生物沒有效果                                                                                                                                                                                                                                            |
| `environments.<name>.mobs.effectPool.effects`          | 是                 | 物件清單                                   | 無                                    | 效果池。每個項目接受 `potion`（必填）、`amplifier`（0 到 255，預設 `0`）與 `weight`（從 1 起的整數，預設 `1`）；依權重比例選出一個項目                                                                                                                                                              |
| `environments.<name>.loot`                             | 否                 | 表 ID 到表 ID 的物件                       | 無                                    | 環境開啟期間，把列出的每張表換成指定的表                                                                                                                                                                                                                                                            |
| `environments.<name>.trades`                           | 否                 | 交易列表                                   | 無                                    | 項目格式同[交易](04-crafting-loot-and-trade.md#交易)；所列職業的村民只提供這些交易，最高到其等級                                                                                                                                                                                                    |
| `environments.<name>.trades[].profession`              | 是                 | 職業 ID                                    | 無                                    | `career`、`level`、`buy`、`buySecondary`、`sell`、`maxUses` 的格式同[交易](04-crafting-loot-and-trade.md#交易)                                                                                                                                                                                      |
| `environments.<name>.rules`                            | 否                 | 物件                                       | 無                                    | 環境開啟期間的世界規則                                                                                                                                                                                                                                                                              |
| `environments.<name>.rules.dayLength`                  | 否                 | 大於 0 的整數                              | 維度自身的值                          | 一天的長度，僅限整個維度                                                                                                                                                                                                                                                                            |
| `environments.<name>.rules.weather`                    | 否                 | 字串                                       | 無                                    | 固定為 `clear`、`rain` 或 `thunder`，僅限整個維度                                                                                                                                                                                                                                                   |
| `environments.<name>.rules.weatherSpeed`               | 否                 | 數字，0 到 100                             | `1`                                   | 天氣變化的快慢，僅限整個維度                                                                                                                                                                                                                                                                        |
| `environments.<name>.rules.thunderSpeed`               | 否                 | 0 到 100 之間的數字                        | `1`                                   | 雷雨之間的平靜期消退的速度；`0` 則不會開始平靜期；只作用於整個維度，因此在沒有 `biomes` 的季節環境中是每個季節各自計算                                                                                                                                                                              |
| `environments.<name>.rules.difficulty`                 | 否                 | `peaceful`…`hard`                          | 無                                    | 難易度，僅限整個維度                                                                                                                                                                                                                                                                                |
| `environments.<name>.rules.localDifficulty`            | 否                 | 數字，0 到 6.75                            | 原版的值                              | 局部難易度                                                                                                                                                                                                                                                                                          |
| `environments.<name>.rules.sleep`                      | 否                 | 布林值                                     | `true`                                | `true`：玩家可以睡覺。`false`：任何人都無法睡覺                                                                                                                                                                                                                                                     |
| `environments.<name>.rules.wakeAt`                     | 否                 | 整數，0 到 23999                           | `0`                                   | 睡眠結束的時間，僅限整個維度                                                                                                                                                                                                                                                                        |
| `environments.<name>.rules.gameRules`                  | 否                 | 遊戲規則對應值的物件                       | 無                                    | 環境開啟期間的遊戲規則，只作用於整個維度；管理員儲存的 `/gamerule` 變更優先                                                                                                                                                                                                                         |
| `environments.<name>.rules.daylight`                   | 否                 | 0 到 1 之間的數字                          | `1`                                   | 依伺服器判定的太陽亮度進行縮放；`0` 會讓白天對生物、床與感測器而言都視為夜晚，只作用於整個維度                                                                                                                                                                                                      |
| `environments.<name>.rules.rain`                       | 否                 | `default`、`never`、`always`               | `default`                             | 環境開啟期間哪裡下雨；跟隨 `biomes`。`never`：這裡不會下雨。`always`：只要世界在下雨，這裡無論什麼生態域都會下雨，且不會變成雪。天氣本身不變                                                                                                                                                        |
| `environments.<name>.rules.snow`                       | 否                 | 物件                                       | 無                                    | 環境開啟期間的雪和冰；跟隨 `biomes`                                                                                                                                                                                                                                                                 |
| `environments.<name>.rules.snow.place`                 | 否                 | `default`, `biome`, `any`, `never`         | `default`                             | 雪在哪裡積累：按維度設定、僅按寒冷生物群系判定、每個生物群系、或哪裡都不積                                                                                                                                                                                                                          |
| `environments.<name>.rules.snow.freeze`                | 否                 | `default`, `biome`, `any`, `never`         | `default`                             | 水在哪裡結冰，同上                                                                                                                                                                                                                                                                                  |
| `environments.<name>.rules.snow.whenDry`               | 否                 | 布林值                                     | `false`                               | `true`：即使不下雨，雪也會在玩家周圍積累。`false`：雪只在下雨時積累                                                                                                                                                                                                                                 |
| `environments.<name>.rules.snow.melt`                  | 否                 | `never`, `always`, `warm`                  | `never`                               | `always` 會在玩家周圍融化 `meltBlocks`，不論光照或生物群系。`warm` 只在計入高度和 `chill` 後溫度不低於 0.15 的地方融化，因此高山頂會保留積雪                                                                                                                                                        |
| `environments.<name>.rules.snow.meltChance`            | 否                 | 大於 0、至多 1 的數字                      | `0.0625`                              | 被檢查的機率                                                                                                                                                                                                                                                                                        |
| `environments.<name>.rules.snow.meltArea`              | 否                 | `players`、`loaded`                        | `players`                             | `players` 會在玩家周圍融化；`loaded` 會在每個已載入的區塊中融化                                                                                                                                                                                                                                     |
| `environments.<name>.rules.snow.meltBlocks`            | 否                 | 方塊 ID 清單                               | `["minecraft:snow", "minecraft:ice"]` | 融化的內容：雪層減少一層，冰變成水（有 `waterVaporizes` 時直接消失），其他方塊被移除                                                                                                                                                                                                                |
| `environments.<name>.raids`                            | 否                 | 物件                                       | 無                                    | 改變突襲：`every`、`start`、`waves` 和 `points`                                                                                                                                                                                                                                                     |
| `environments.<name>.raids.every`                      | 否                 | 大於 0 的整數                              | 無                                    | 玩家在此度過多少刻後，突襲在其身邊開始。需要 `start`                                                                                                                                                                                                                                                |
| `environments.<name>.raids.start`                      | 有 `every` 時是    | 突襲 id 或其清單                           | 無                                    | 時鐘發起的突襲，或時鐘從中隨機選取的突襲清單                                                                                                                                                                                                                                                        |
| `environments.<name>.raids.waves`                      | 否                 | 數字，大於 0，最大 100                     | `1`                                   | 乘以突襲派出的波數                                                                                                                                                                                                                                                                                  |
| `environments.<name>.raids.points`                     | 否                 | 數字，0 到 100                             | `1`                                   | 乘以獲勝的突襲發放的積分                                                                                                                                                                                                                                                                            |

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
    "autumnlocal": { "biomes": ["minecraft:plains"], "sky": { "grassTint": "#E0A040", "foliageTint": "#FF0000" } },
    "winter": { "growth": { "crops": 0.0 }, "sky": { "snowColor": "#D8E8FF" } }
  }
}
```

`order` 的每一項給出一個環境名稱，或一組一起切換的名稱清單，各項輪流生效，每項持續 `days` 天，輪完一圈後重新開始。清單中只能有一個涵蓋整個維度的環境，其餘的需要 `biomes`，如上面的 `autumnlocal`。`environments` 區塊必須位於同一個維度檔案中。

一天等於主世界時鐘的 24000 刻，與卡片觸發器 `day` 計算的天相同，不論季節設在哪個維度。第 0 天開始第一個季節。無論維度是否已載入，伺服器每秒檢查一次：季節更替時，它關閉上一個季節的環境，開啟下一個季節的環境，並在日誌中寫下 `Dimension X enters the season 'name' on day N`，名稱取該項的第一個名字。它只會更動 `order` 中列出的名稱。

移動時鐘的指令或床也會移動季節，世界載入時進入其所在日對應的季節。手動切換的環境會保持到下一次季節更替。生態域環境疊加在維度自身的設定上，而不是季節上，因此需要保留的色調必須在其中重複寫出。`rules.weatherSpeed` 只在主世界或帶有 `weather.cycle` 的維度中生效。

一條軌道可讓一組生態域擁有自己的循環，取代 `order`：

```json
{
  "seasons": {
    "days": 2,
    "order": ["spring", "summer", "autumn", "winter"],
    "tracks": [
      { "biomes": ["minecraft:desert", "minecraft:jungle", "minecraft:badlands", "minecraft:savanna"], "days": 4, "order": ["dry", "wet"] }
    ]
  },
  "environments": {
    "dry": { "growth": { "crops": 0.0 } },
    "wet": { "growth": { "crops": 1.5 } }
  }
}
```

`exclude` 列出生態域（可用名稱或 `#標籤`，寫法與 `biomes` 相同）。在這些生態域中，季節環境不套用於植物生長，也不套用於草地、植被與樺樹的染色：不論來自季節本身、軌道或生態域環境，都不提供季節的生長速度，顏色則維持生態域原本的顏色。維度自身的染色，以及你手動切換的環境仍會生效，天空也照常隨季節變化。季節的 `rules`、`spawning` 與 `raids` 區塊同樣適用，除非 `excludeRules` 為 `true`：此時被排除的生態域也不會從季節取得這些區塊。`exclude` 優先於軌道中指定同一生態域的設定。

```json
{
  "seasons": { "days": 2, "order": ["spring", "winter"], "exclude": ["#minecraft:is_ocean"], "excludeRules": true }
}
```

| 鍵                     | 必填              | 值                                 | 預設        | 作用                                                                                                                                                                                                                                                   |
| ---------------------- | ----------------- | ---------------------------------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `seasons`              | 否                | 物件                               | 無          | 依年週期開啟和關閉維度的環境                                                                                                                                                                                                                           |
| `seasons.days`         | 有 `seasons` 時是 | 大於 0 的整數                      | 無          | 每個季節持續的天數                                                                                                                                                                                                                                     |
| `seasons.start`        | 否                | 整數                               | 0           | 循環向前偏移的天數；負數則向後偏移                                                                                                                                                                                                                     |
| `seasons.clock`        | 否                | `worldTime`、`totalTime`、`ownDay` | `worldTime` | 季節以什麼來計算天數：主世界的時間、世界已運行的刻數，或其專屬的已儲存天數計數器                                                                                                                                                                       |
| `seasons.tracks`       | 否                | 軌道物件的清單                     | 無          | 擁有自己循環的生態域。每條軌道都有 `biomes`（必填，生態域 id 的清單）、`days`（大於 0，預設為 `seasons.days`）與 `order`（必填，與 `seasons.order` 相同）。軌道所指定的環境不得同時出現在 `seasons.order` 或其他軌道中；違反此規定的軌道會被記錄並略過 |
| `seasons.order`        | 有 `seasons` 時是 | 環境名稱或名稱清單組成的清單       | 無          | 季節的先後順序。清單項目會讓其中的環境一起切換                                                                                                                                                                                                         |
| `seasons.exclude`      | 否                | 生態域名稱清單                     | 無          | 季節不改變作物生長速度，也不改變草、樹葉與樺木色調的生態域                                                                                                                                                                                             |
| `seasons.excludeRules` | 否                | 布林值                             | `false`     | `true`：季節的 `rules`、`spawning` 與 `raids` 同樣不套用於被排除的生態域。`false`：則會套用                                                                                                                                                            |

### 季節時鐘

*物品*

帶有 `seasonClock` 的物品就是季節時鐘。它的模型透過兩個謂詞讀取季節，按右鍵會告訴持有者目前是哪個季節、是這個季節的第幾天。

`<namespace>/items/*.json`

```json
{
  "seasonClock": { "dimension": "minecraft:overworld", "message": true },
  "variants": {
    "season_clock": {
      "maxSize": 1
    }
  }
}
```

它的模型 `assets/mypack/models/item/season_clock.json` 為四個季節各配一格畫面：

```json
{
  "parent": "item/generated",
  "textures": { "layer0": "mypack:item/clock_spring" },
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
| `seasonClock.dimension` | 否   | 維度 ID       | 持有者所在的維度 | 顯示哪個維度的季節                                                                              |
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
    "dimension": "minecraft:overworld",
    "output": { "spring": 3, "summer": 6, "autumn": 9, "winter": 12 }
  },
  "variants": { "season_sensor": { "hardness": 1.0, "resistance": 5 } }
}
```

它的方塊狀態 `assets/mypack/blockstates/season_sensor.json` 為 0 到 15 的每個強度各寫一項：

```json
{
  "variants": {
    "power=0": { "model": "mypack:block/season_sensor_0" },
    "power=1": { "model": "mypack:block/season_sensor_1" },
    "power=15": { "model": "mypack:block/season_sensor_15" }
  }
}
```

| 鍵                       | 必填           | 值                                | 預設               | 作用                                                                                                  |
| ------------------------ | -------------- | --------------------------------- | ------------------ | ----------------------------------------------------------------------------------------------------- |
| `seasonSensor`           | 使用該類型時是 | 物件                              | 無                 | 依季節輸出紅石訊號的方塊                                                                              |
| `seasonSensor.dimension` | 否             | 維度註冊名稱                      | 方塊自己所在的維度 | 讀取哪個維度的季節                                                                                    |
| `seasonSensor.output`    | 否             | 物件，季節名稱對應 1 到 15 的強度 | 在各季節間平均分配 | 每個季節的強度。省略的季節會得到 `(序號 + 1) * 15 / 季節數` 無條件捨去的值，四個季節就是 3、7、11、15 |
| `seasonSensor.others`    | 否             | int，0 到 15                      | 平均分布           | `output` 未列出之各季節的強度。`0` 則表示它們都不給予                                                 |

強度就是方塊狀態 `power`，所以方塊狀態要為它的 16 個值各寫一個變體。維度沒有季節時，它維持為 0。`output` 裡的季節以其 `order` 項目中第一個環境的名稱來稱呼。

### Ad Astra 行星

*維度*

`<namespace>/dimensions/*.json`

`adastra` 區塊放在維度檔案中，會讓該維度成為 Ad Astra 行星畫面上的行星或衛星，火箭因此能飛到那裡。這需要安裝 Ad Astra，沒有它就不起作用：區塊會被略過，並在日誌中說明。只有資源包自己製作的維度才能使用這個區塊，既有的維度（例如 `minecraft:overworld`）不行。區塊之外的部分，也就是天空、物理、時間與天氣，仍屬於該維度本身，有沒有 Ad Astra 都以相同方式運作。`RDPLExampleAdAstra.zip`（命名空間 `rdplplanets`）內含一個可運作的資源包。

```json
{
  "physics": { "gravity": 0.4 },
  "adastra": {
    "kind": "planet",
    "parent": "mypack:ember",
    "tier": 2,
    "minTier": 2,
    "reachable": true,
    "launchFrom": ["minecraft:overworld"],
    "atmosphere": {
      "breathable": false,
      "temperature": 0.6,
      "corrosive": true
    },
    "solarEnergy": 1.6,
    "exitHeight": 800,
    "landingHeight": 900,
    "fuelMultiplier": 0.9,
    "name": "cinder",
    "distance": 0.75,
    "orbitTime": 2.5
  }
}
```

| 鍵               | 必填     | 值                          | 預設         | 作用                                                                                                                                                                       |
| ---------------- | -------- | --------------------------- | ------------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `kind`           | 否       | `planet`、`moon`、`station` | `planet`     | 維度是什麼。[太空站](#ad-astra-太空站)有自己的段落。`asteroids` 會被略過，因為 Ad Astra 沒有小行星維度                                                                     |
| `parent`         | 衛星必填 | 名稱                        | 行星為 `sol` | 行星所在的恆星系：Ad Astra 自己的太陽系寫 `sol`，或以 id（`mypack:ember`）或維度命名空間內的路徑指向[資源包恆星系](#ad-astra-恆星系)。衛星則填它所繞行的行星，用 id 或路徑 |
| `tier`           | 否       | 整數                        | `1`          | 抵達此行星所需的火箭等級                                                                                                                                                   |
| `minTier`        | 否       | 整數                        | `tier`       | 可以降落的最低火箭等級。兩者都設定時，以此為準                                                                                                                             |
| `reachable`      | 否       | 布林值                      | `true`       | `true`：行星會被寫入，並出現在行星畫面上，火箭可以飛往那裡。`false`：不寫入行星，所以它不在行星畫面上，也沒有火箭會飛往那裡。它仍會佔據地圖上的位置                        |
| `launchFrom`     | 否       | 維度 id 清單                | 無           | 除了本維度外，可以從哪些維度發射火箭前往此行星。不是 id 的項目會被忽略，並記錄錯誤                                                                                         |
| `solarEnergy`    | 否       | 浮點數，0 或以上            | `1.0`        | 太陽能板的輸出。`1.0` 與主世界相同                                                                                                                                         |
| `exitHeight`     | 否       | 整數，大於 0                | 見下方       | 火箭離開此維度時所在的高度                                                                                                                                                 |
| `landingHeight`  | 否       | 整數，大於 0                | 見下方       | 玩家抵達時的高度                                                                                                                                                           |
| `fuelMultiplier` | 否       | 浮點數，0 或以上            | `1.0`        | 火箭從此處發射時燃燒的燃料倍率                                                                                                                                             |

這個區塊也接受[地圖鍵](#ad-astra-地圖鍵)，用來把天體放到恆星系的地圖上。

| `atmosphere` 鍵 | 必填 | 值              | 預設    | 作用                                                                                                                                                                                                    |
| --------------- | ---- | --------------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `breathable`    | 否   | 布林值          | `false` | 玩家不穿太空服是否能呼吸：`true` 能，`false` 需要太空服                                                                                                                                                 |
| `temperature`   | 否   | 浮點數，-1 到 1 | `0`     | `0` 為攝氏 22 度，`1` 為 71 度，`-1` 為攝氏 -51 度，中間的值平均分布於兩側。超出範圍時停在端點                                                                                                          |
| `corrosive`     | 否   | 布林值          | `false` | `true`：會降下酸雨。維度的生態域會加入 Ad Astra 的 `ad_astra:has_acid_rain` 標籤，因此 `biomes.source` 必須是 `single` 或 `list`；使用其他來源時沒有任何生態域會加入，並在日誌中說明。`false`：不降酸雨 |

重力是維度自己的 `physics.gravity` 乘以 9.807，由 Ad Astra 套用。每顆行星或衛星還會有一個空的軌道維度，名為 `<namespace>:<path>_orbit`，火箭往上飛即可抵達：沒有氧氣、沒有重力、-270 度，太陽能功率為 32。無法寫入的天體（因為它的維度不是資源包生成的，或它的軌道無法建立）不會獲得行星，並在日誌中說明原因。

**高度。** Ad Astra 對離開行星、降落、從軌道抵達以及墜出軌道使用一個固定高度 600（其 `atmosphereLeave` 設定）。未寫的 `exitHeight` 或 `landingHeight` 取 600 與該維度建造上限加 280 中的較大者，讓高大的維度保持火箭在建造上限之上。值為 0 或以下時會記錄在日誌中，並改用預設值。隱藏只限於視覺：`exitHeight` 高於 600 時，火箭與乘客在 600 到發射高度之間不繪出；低於 600 時則從不隱藏。

**名稱。** Ad Astra 以語言鍵 `planet.<namespace>.<path>` 顯示行星，以 `planet.<namespace>.<path>_orbit` 顯示其軌道。恆星系使用 `solar_system.<namespace>.<path>`。把它們放進資源包的語言檔。

### Ad Astra 恆星系

*維度*

`<namespace>/celestial/*.json`

這裡的檔案是一個恆星系，或是位於資源包恆星系地圖上、但沒有可降落地點的行星、衛星或小行星帶。這需要安裝 Ad Astra，沒有它就不起作用：這些檔案會被忽略。可以降落的天體是帶有 [`adastra` 區塊](#ad-astra-行星)的維度，它以相同的地圖鍵自行定位。地圖上新增的內容只畫在資源包的恆星系上。Ad Astra 在 `sol` 周圍會依自己的行星資料畫出它的太陽系，所以那裡的僅地圖天體不會被畫出。

```json
{
  "kind": "system",
  "name": "ember",
  "requires": ["mypack"],
  "star": {
    "icon": "ad_astra:textures/environment/sun.png",
    "relativeSize": 1.2
  }
}
```

```json
{
  "kind": "planet",
  "name": "ash",
  "parent": "mypack:ember",
  "icon": "ad_astra:textures/environment/mars.png",
  "relativeSize": 0.5,
  "distance": 1.4,
  "orbitTime": 2.5,
  "ring": "mypack:textures/gui/ash_ring.png",
  "ringSize": 2.5
}
```

```json
{
  "kind": "moon",
  "name": "clinker",
  "parent": "ash"
}
```

```json
{
  "kind": "planet",
  "name": "slag",
  "parent": "mypack:ember",
  "distance": 2.0,
  "beltWidth": 0.15,
  "ringColor": "8A8A8A"
}
```

| 鍵         | 必填 | 值                             | 預設 | 作用                                                                                           |
| ---------- | ---- | ------------------------------ | ---- | ---------------------------------------------------------------------------------------------- |
| `kind`     | 是   | `system`、`planet`、`moon`     |      | 此檔案製作什麼。`subsystem` 與 `override` 會被略過並在日誌中註記，其他值則不放上地圖           |
| `star`     | 否   | 物件                           |      | 恆星系的恆星，畫在中心。包含 `icon`（預設為 Ad Astra 的太陽圖）與 `relativeSize`（預設 `1.0`） |
| `requires` | 否   | 模組 id 或資源包命名空間的清單 | 無   | 除非全部都存在，否則略過此檔案                                                                 |

`system` 另外接受 `name` 與 `ringColor`。行星與衛星接受下方的地圖鍵。沒有任何 `celestial/` 檔案定義其恆星系的天體會被移出地圖，並在日誌中說明。1.12.2 寫的鍵而本版本不讀取（`galaxy`、`galaxyImage`、`mapPosition`、`subsystem`、`scaledDistance`、`galaxyspace`、`extraplanets`）會被略過，並在日誌中註記。

### Ad Astra 地圖鍵

*維度*

每個天體，無論是 `celestial/` 檔案還是維度的 `adastra` 區塊，都用這些鍵把自己放上地圖。

| 鍵             | 必填     | 值               | 預設                              | 作用                                                                                                                                                |
| -------------- | -------- | ---------------- | --------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`         | 否       | 字串             | 檔案或維度的名稱                  | `parent` 可以用它指定此天體，與其 id 和路徑並列。空名稱會讓天體不放上地圖                                                                           |
| `parent`       | 衛星必填 | 名稱             | 行星為 `sol`                      | 行星所繞的恆星系，或衛星所繞的行星，可用 id、路徑或 `name` 指定。沒有 parent 的衛星不放上地圖                                                       |
| `icon`         | 否       | 材質路徑         | Ad Astra 的火星圖，衛星則為月球圖 | 地圖上的圖片                                                                                                                                        |
| `relativeSize` | 否       | 浮點數           | `1.0`，衛星為 `0.2667`            | 它在地圖上的大小                                                                                                                                    |
| `distance`     | 否       | 浮點數           | `1.0`，衛星為 `13`                | 它繞行的距離                                                                                                                                        |
| `orbitTime`    | 否       | 浮點數           | `1.0`，衛星為 `100`               | 地圖上繞行一圈所需的時間。`0` 或以下則靜止不動                                                                                                      |
| `phaseShift`   | 否       | 浮點數，弧度     | `0`                               | 它在軌道上從何處開始                                                                                                                                |
| `ring`         | 否       | 材質路徑         | 無                                | 只有環的圖片，以傾斜角度觀看，寬度大於高度，在地圖上畫於天體的前後兩側                                                                              |
| `ringSize`     | 否       | 浮點數，0.1 以上 | `2.5`                             | 環的寬度，為天體在地圖上寬度的倍數                                                                                                                  |
| `ringFront`    | 否       | 文字             | `bottom`                          | `ring` 圖片的哪一半經過天體前方：`bottom`、`top`、`left` 或 `right`。其他值會記錄在日誌中，並改用 `bottom`                                          |
| `ringColor`    | 否       | 十六進位顏色     | `19E599`                          | 軌道線                                                                                                                                              |
| `beltWidth`    | 否       | 浮點數，0 以上   | `0`                               | 大於 `0` 時天體即為小行星帶：寬度為此值（以 `distance` 的單位）、以其軌道為中心的一條帶，邊緣與填色使用 `ringColor`，不畫天體，也沒有任何東西繞行它 |

**小行星帶。** Ad Astra 沒有小行星維度，所以小行星帶只畫在地圖上。在 `celestial/` 檔案中寫入 `beltWidth`，如上面最後一個例子。`adastra` 區塊寫 `"kind": "asteroids"` 的維度會被當作行星略過，維度本身仍以一般維度載入。

### Ad Astra 太空站

*維度*

`<namespace>/dimensions/*.json`

`adastra` 區塊中 `kind: "station"` 的維度檔案，讓玩家可以透過 Ad Astra 行星畫面上的「+」按鈕，在資源包行星或衛星的軌道上建造太空站。這需要安裝 Ad Astra，沒有它就不起作用：區塊會被略過，並在日誌中說明。

```json
{
  "adastra": {
    "kind": "station",
    "parent": "cinder",
    "tier": 2,
    "recipe": {
      "minecraft:iron_block": 8,
      "#forge:ingots/tin": 24
    },
    "structure": "ad_astra:space_station"
  }
}
```

| 鍵          | 必填 | 值               | 預設                                 | 作用                                                                         |
| ----------- | ---- | ---------------- | ------------------------------------ | ---------------------------------------------------------------------------- |
| `kind`      | 是   | `station`        |                                      | 讓此檔案成為太空站                                                           |
| `parent`    | 是   | 名稱             |                                      | 它所繞行的行星或衛星：資源包製作、可抵達的天體，用 id 或路徑指定             |
| `tier`      | 否   | 整數             | 母行星的                             | 能抵達太空站的火箭等級                                                       |
| `minTier`   | 否   | 整數             | `tier`                               | 同上，兩者都設定時以此為準                                                   |
| `recipe`    | 否   | 材料與數量的物件 | Ad Astra 的 `earth_orbit` 太空站配方 | 建造太空站的成本。材料是 `namespace:item` 或 `#namespace:tag`，數量為 1 以上 |
| `structure` | 否   | 結構 id          | `ad_astra:space_station`             | 在軌道上建造的結構                                                           |

太空站的世界永遠是 RDPL 的虛空軌道世界，建造範圍為 -64 到 320，所以 `terrain` 與 `biomes` 會被忽略，並在日誌中記為錯誤。太空站與行星的軌道一樣：沒有氧氣、沒有重力、-270 度，太陽能功率為 32。此維度的鍵就是太空站的鍵，名稱取自 `planet.<namespace>.<path>`。

**太空站不做的事。**

- 太空站不會出現在 Ad Astra 的地圖上。Ad Astra 把它列在行星的頁面上。
- `recipe` 中的物品 id 只檢查格式。若物品未知，Ad Astra 會在重新載入時拒絕整個配方。
- 帶有中繼資料（`namespace:item:meta`）或單純礦物辭典名稱的材料，會被逐個鍵拒絕，並在日誌中說明。
- `showName` 與 `checklist` 沒有作用。
- 被拒絕的太空站（`parent` 無效，或母行星已有一個太空站）仍會以一般的虛空維度載入，且沒有行星項目。

**天空。** 若不設定，Ad Astra 會給太空站以下的天空：

| 部分     | 預設                                                                       |
| -------- | -------------------------------------------------------------------------- |
| 太陽     | Ad Astra 的太陽，大小 9，隨時間在天空中移動                                |
| 母天體   | 母行星在地圖上的 `icon`，沒有則為 Ad Astra 的月球圖，大小 80，固定在天空中 |
| 星星     | 13000 顆，亮度 0.6                                                         |
| 雲       | 繪出                                                                       |
| 霧、天氣 | 無                                                                         |

當維度設定任何天空外觀鍵時，改畫 RDPL 的天空，並由資源包透過 `sky.bodies` 自行畫出母天體。

## 傳送門與閘門

*世界*

`<namespace>/blocks/*.json`

傳送門就是一個普通的方塊定義，所以路徑規則相同，每個變體都是一個傳送門方塊。

`portal` 方塊帶有一個 `portal` 區段：

```json
{
  "type": "portal",
  "material": "portal",
  "portal": {
    "dimension": "mypack:ruby_world",
    "returnDimension": "minecraft:overworld",
    "gate": "mypack:ruby_gate",
    "cooldown": 60,
    "platform": true,
    "platformBlock": "mypack:ruby_block",
    "sound": "block.portal.travel",
    "owned": true,
    "walkIn": false
  },
  "variants": { "ruby_portal": { "hardness": -1, "light": 11 } }
}
```

| 鍵                | 必填 | 值                              | 預設                  | 作用                                                                                                                                                                                                                                 |
| ----------------- | ---- | ------------------------------- | --------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `dimension`       | 是   | 維度 id                         |                       | 它把你送到哪裡                                                                                                                                                                                                                       |
| `returnDimension` | 否   | 維度 id                         | `minecraft:overworld` | 返回時傳送到的維度，或在 `returnTo` 為 `origin` 且出發地未知或已不存在時的備用維度                                                                                                                                                   |
| `returnTo`        | 否   | `fixed` 或 `origin`             | `fixed`               | `fixed` 總是把你送回 `returnDimension`。`origin` 把你送回來時的維度，地獄與終界也算在內                                                                                                                                              |
| `landing`         | 否   | `surface` 或 `same`             | `surface`             | `surface` 落在最高的實心方塊上。`same` 落在離開時的同一高度（距離按維度縮放的方式換算），落在傳送門周圍挖出的一間帶地板的房間裡                                                                                                      |
| `sameHeight`      | 否   | `absolute` 或 `window`          | `absolute`            | 搭配 `landing` `same` 時：`absolute` 會保留你離開時的高度，並限制在抵達世界的地板與天花板之內。`window` 會另外加上抵達世界的地形偏移，適用於陸地比你離開的世界更高或更低的 Rubic 世界                                                |
| `avoidStructures` | 否   | boolean                         | `false`               | `true`：抵達點會遠離可重生的結構與地牢位置。`false`：可能落在其中。無論如何，抵達點都不會覆蓋箱子、刷怪方塊或無法破壞的方塊，並且在其傳送門框架會被覆蓋時移開                                                                        |
| `torches`         | 否   | 布林值                          | `false`               | `true`：`landing` 為 `same` 且 `platform` 為 `true` 時，房間裡放兩支火把。`false`：不放火把                                                                                                                                          |
| `useRange`        | 否   | 整數，單位為格                  | `0`                   | 大於 0 時，玩家必須站在傳送門的高度附近，且在這麼多格之內才能使用。`0` 關閉此規則                                                                                                                                                    |
| `mounted`         | 否   | 布林值                          | `true`                | `true`：騎乘著東西的玩家能使用它。`false`：騎乘著東西的玩家不能使用它                                                                                                                                                                |
| `entities`        | 否   | `players`、`all` 或實體名稱清單 | `players`             | 可以走入的對象。`players`：只有玩家。`all`：所有實體。像 `["minecraft:pig"]` 這樣的清單：玩家與這些實體。玩家以外的實體會忽略 `allow`、`gate` 與騎乘訊息，並在再次通過前等待 `cooldown`                                              |
| `gate`            | 否   | 閘門名稱                        | 無                    | 必須處於開啟狀態才能通過的閘門                                                                                                                                                                                                       |
| `cooldown`        | 否   | 整數，單位為刻                  | `60`                  | 同一名玩家再次使用前的等待時間                                                                                                                                                                                                       |
| `platform`        | 否   | 布林值                          | `true`                | `true`：抵達時建造一個落腳平台。若 `landing` 為 `same`，它就是著陸室的地板。`false`：抵達時不建造平台                                                                                                                                |
| `platformBlock`   | 否   | 方塊名稱                        | 石頭                  | 該平台由什麼方塊構成                                                                                                                                                                                                                 |
| `sound`           | 否   | 音效名稱                        | 無                    | 通過時播放。參見[音效名稱](11-reference.md#值清單)                                                                                                                                                                                   |
| `owned`           | 否   | 布林值                          | `true`                | `true`：只有點燃或建造它的人可以破壞它，且免疫爆炸。`false`：任何人都可以破壞它，且不免疫爆炸                                                                                                                                        |
| `walkIn`          | 否   | 布林值                          | `false`               | 走進方塊即可傳送，就像地獄傳送門那樣。`true`：走進方塊即可傳送，就像地獄傳送門那樣。`false`：需用手使用                                                                                                                              |
| `allow`           | 否   | `owner`、`team` 或 `everyone`   | `everyone`            | 誰可以使用。`owner`：只有點燃或建造它的玩家。`team`：擁有者以及擁有者計分板隊伍中的玩家。`everyone`：任何玩家。沒有記錄擁有者的傳送門，例如以流體點燃的，允許所有人使用。被拒絕的玩家會看到「This portal belongs to another player」 |

### 傳送門框架

*傳送門與閘門*

`<namespace>/portalframes/*.json`

檔案路徑即框架的註冊名稱，維度隨後在 `frames` 中引用它。

框架只是玩家需要搭建的圖樣，僅此而已：它說明哪些方塊構成邊緣、洞口在哪裡，卻不說明傳送門通往何處。這是刻意的設計，因為維度是認領框架而非擁有框架，兩個維度可以認領同一個框架。

```json
{
  "name": "Standing Gate",
  "axis": "vertical",
  "legend": { "q": "minecraft:quartz_block", "r": "mypack:ruby_block" },
  "rows": [
    "rqqqqr",
    "q....q",
    "*",
    "rqqqqr"
  ],
  "maxWidth": 6,
  "maxHeight": 9
}
```

| 鍵          | 必填 | 值                                 | 預設       | 作用                                                         |
| ----------- | ---- | ---------------------------------- | ---------- | ------------------------------------------------------------ |
| `name`      | 否   | 字串                               | 檔名       | 日誌中使用的名稱                                             |
| `axis`      | 否   | `vertical`、`horizontal` 或 `both` | `vertical` | 是像地獄傳送門那樣豎立、像終界傳送門那樣平放，還是兩者皆可   |
| `legend`    | 是   | 單一字元對應方塊的物件             | 無         | 各列可以使用的方塊。帶狀態的方塊名稱與其他地方的讀取方式相同 |
| `rows`      | 是   | 字串清單                           | 無         | 圖樣，從最上面一列開始繪製                                   |
| `maxWidth`  | 否   | 整數                               | `21`       | `*` 最寬可拉伸出的洞口寬度                                   |
| `maxHeight` | 否   | 整數                               | `21`       | `*` 最高可拉伸出的洞口高度                                   |

有三個字元不是方塊。`.` 是傳送門所在的洞口，沒有洞口的框架會被拒絕。空格表示框架不在意的格子，因此要畫 L 形的邊框，把角落留空即可。`*` 表示重複：只有 `*` 的一列會依玩家實際搭建的數量重複其上一列，列內的 `*` 則以同樣方式重複它前面的字元。它也可以重複零次，所以把所有 `*` 劃掉後讀到的圖樣就是能夠點亮的最小形態，而上表的最大值則是最大形態。不含 `*` 的圖樣是精確的，玩家必須照樣搭建，不能多也不能少。

豎立的框架不論沿哪條水平軸、朝哪個方向搭建都能被辨識，所以建造者面朝哪個方向都無所謂。平放的框架則四個旋轉方向都能辨識。

**框架能有多大由資源包決定。** `maxWidth` 和 `maxHeight` 是 `*` 能拉伸到的最大洞口，小於它、直到下限之間的任何尺寸都會被接受，因此資源包可以決定它的傳送門最大是原版的 21，還是只有 4。下限是一名玩家的大小：豎立的框架要求洞口至少寬 1、高 2，平放的至少 1 乘 1，永遠達不到這個尺寸的圖樣會在載入時被拒絕並在日誌中留下一行，而不會變成一個沒人能走過去的框架。

**框架能拉伸得越多，尋找的成本就越高。** 列 `*` 與欄 `*` 同時存在，代表要嘗試兩個最大值之內的所有組合，所以兩個方向都能拉伸到 21 的框架就是 441 種圖樣。搜尋會放棄而不是當掉，並在日誌中說明，這就是該調低某個最大值或去掉一處拉伸的訊號。

**沒有任何機制阻止框架使用以打火石點燃的黑曜石，但框架會優先生效。** 框架的偵測發生在物品執行自身作用之前，所以這樣的框架會在原本應出現地獄傳送門的位置開啟資源包的維度。若想保留原版傳送門，請換一種方塊或另一種點火器。

### 用框架開啟維度

*傳送門與閘門*

`<namespace>/dimensions/*.json`

維度透過攜帶 `portal` 區段來經由框架開啟。框架與點燃它的物品共同決定維度，所以同一種框架形狀會因點燃方式不同而通往不同的地方。

```json
{
  "portal": {
    "frames": ["mypack:standing_gate"],
    "ignitedBy": "minecraft:flint_and_steel",
    "color": "#C77DFF",
    "return": "built",
    "gate": "mypack:ruby_gate",
    "cooldown": 60,
    "platform": true,
    "landing": "same",
    "torches": true,
    "returnTo": "origin",
    "sound": "block.portal.travel"
  }
}
```

| 鍵                | 必填 | 值                              | 預設                        | 作用                                                                                                                                                                                  |
| ----------------- | ---- | ------------------------------- | --------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `frames`          | 是   | 框架名稱清單                    | 無                          | 開啟該維度的框架                                                                                                                                                                      |
| `ignitedBy`       | 否   | 物品名稱                        | `minecraft:flint_and_steel` | 玩家手持何物來點燃框架                                                                                                                                                                |
| `ignitedByFluid`  | 否   | fluid block name                | 無                          | 停留在或流入框架開口的流體方塊會點燃傳送門。同時設定 `ignitedBy` 時，兩者任一都能點燃。省略 `ignitedBy` 時，只有流體能點燃                                                            |
| `lightGate`       | 否   | 閘門名稱                        | 無                          | 點燃框架的玩家必須能打開此閘門，否則框架不會點燃。設有 `lightGate` 的維度無法由 `ignitedByFluid` 點燃，因為流體沒有可供檢查的玩家                                                     |
| `color`           | 否   | 十六進位色碼                    | 白色                        | 傳送門繪製所用的顏色                                                                                                                                                                  |
| `return`          | 否   | `built`、`player` 或 `none`     | `built`                     | 是否提供返程：自動建造、由玩家建造，或完全不提供                                                                                                                                      |
| `returnDimension` | 否   | 維度 id                         | `minecraft:overworld`       | 返回時傳送到的維度，或在 `returnTo` 為 `origin` 且出發地未知或已不存在時的備用維度                                                                                                    |
| `gate`            | 否   | 閘門名稱                        | 無                          | 必須處於開啟狀態才能通過的閘門                                                                                                                                                        |
| `cooldown`        | 否   | 整數，單位為刻                  | `60`                        | 同一名玩家再次通過前的冷卻時間                                                                                                                                                        |
| `returnTo`        | 否   | `fixed` 或 `origin`             | `fixed`                     | `fixed` 永遠把你送回 `returnDimension`。`origin` 把你送回來時的維度，地獄與終界也算在內                                                                                               |
| `landing`         | 否   | `surface` 或 `same`             | `surface`                   | `surface` 落在最高的實心方塊上。`same` 落在離開時的高度，依維度距離的縮放方式換算，位於帶地板的房間裡                                                                                 |
| `sameHeight`      | 否   | `absolute` 或 `window`          | `absolute`                  | 搭配 `landing` `same` 時：`absolute` 會保留你離開時的高度，並限制在抵達世界的地板與天花板之內。`window` 會另外加上抵達世界的地形偏移，適用於陸地比你離開的世界更高或更低的 Rubic 世界 |
| `avoidStructures` | 否   | boolean                         | `false`                     | `true`：抵達點會遠離可重生的結構與地牢位置。`false`：可能落在其中。無論如何，抵達點都不會覆蓋箱子、刷怪方塊或無法破壞的方塊，並且在其傳送門框架會被覆蓋時移開                         |
| `torches`         | 否   | 布林值                          | `false`                     | `true`：`landing` 為 `same` 且 `platform` 為 `true` 時，房間裡放兩支火把。`false`：不放火把                                                                                           |
| `useRange`        | 否   | 整數，單位為格                  | `0`                         | 大於 0 時，玩家必須站在傳送門高度附近才能使用                                                                                                                                         |
| `mounted`         | 否   | 布林值                          | `true`                      | `true`：騎乘著東西的玩家能使用它。`false`：騎乘著東西的玩家不能使用它                                                                                                                 |
| `entities`        | 否   | `players`、`all` 或實體名稱清單 | `players`                   | 可以走入的對象。`players`：只有玩家。`all`：所有實體。像 `["minecraft:pig"]` 這樣的清單：玩家與這些實體。玩家以外的實體會忽略 `allow` 與 `gate`                                       |
| `platform`        | 否   | 布林值                          | `true`                      | `true`：抵達時建造著陸平台。`false`：抵達時不建造平台                                                                                                                                 |
| `platformBlock`   | 否   | 方塊名稱                        | 石頭                        | 該平台的組成方塊                                                                                                                                                                      |
| `sound`           | 否   | 音效名稱                        | 無                          | 通過時播放。參見[音效名稱](11-reference.md#值清單)                                                                                                                                    |
| `owned`           | 否   | 布林值                          | `false`                     | `true`：只有點燃它的人可以破壞它，且免疫爆炸。`false`：任何人都可以破壞它                                                                                                             |
| `allow`           | 否   | `owner`、`team` 或 `everyone`   | `everyone`                  | 誰可以使用。`owner`：只有點燃它的玩家。`team`：擁有者以及擁有者計分板隊伍中的玩家。`everyone`：任何玩家。沒有記錄擁有者的傳送門允許所有人使用                                         |

站在洞口裡的方塊不由資源包編寫。帶有 `portal` 區段的維度會得到一個屬於自己的方塊，以遊戲自帶的傳送門材質依 `color` 繪製，走進去即可傳送而無需用手使用，並且不可破壞。顏色會與材質相乘，方式和 `tintindex` 一樣，所以 `#C77DFF` 保留地獄的紫色，而 `#4CFFB0` 會把它變成毒綠色。若想要完全不是原版材質的傳送門，請編寫你自己的普通 `portal` 方塊並配上自己的材質，需要的話可以畫成[像素圖](03-blocks-and-items-1.md#以像素圖編寫的材質)，其中 `tint` 可以在兩種顏色之間漸變。

`return` 決定另一側會發生什麼。`built` 會依玩家搭建的尺寸立起同樣的框架並將其點亮，這與原版的行為一致。`player` 不會建造任何東西，但允許在那邊點亮同樣的框架，因此回家的路需要自己去找並自己搭。`none` 則完全拒絕在該維度中點亮該框架，這趟旅程只能單程。

**一個框架，多個維度。** 框架與點燃它的物品這一組合決定了維度，所以同一個 `standing_gate`，用打火石點燃與用資源包自己的點火器點燃，會開啟兩個不同的地方，各有各的顏色。兩個維度認領同一個框架*且*同一個物品是資源包的錯誤：第二個會被拒絕並在日誌中說明，而不是悄悄讓其中一個勝出。

破壞框架的任何一個方塊都會使傳送門熄滅，與原版一樣。

### 閘門

*傳送門與閘門*

`<namespace>/gates/*.json`

檔案路徑即閘門的註冊名稱，傳送門隨後在 `gate` 中引用它。沒有 `dimension` 的閘門也可以隱藏天空中的天體。

這裡一次列出所有鍵。實際的檔案只寫需要的那些。

```json
{
  "dimension": "mypack:ruby_world",
  "name": "The Ruby Gate",
  "scope": "player",
  "teamless": "player",
  "open": false,
  "unlock": {
    "hold": "mypack:ruby_key",
    "consume": "mypack:ruby",
    "consumeCount": 4,
    "craft": "mypack:ruby_pickaxe",
    "advancement": "mypack:story/ruby",
    "killed": "minecraft:wither",
    "killedCount": 2,
    "killedDrops": "mypack:ruby_key",
    "killedTally": "player",
    "team": "red",
    "objective": "quests",
    "scoreAtLeast": 5,
    "teamAndScore": "alone",
    "data": { "name": "quest.stage", "atLeast": 2 }
  },
  "unlockedMessage": "%dim% is now open",
  "blockedMessage": "You need %item% to enter %dim%",
  "safeReturn": true,
  "stayMinutes": 20,
  "stayReset": "day",
  "stayMessage": "%dim%: %time% left",
  "stayWarn": [60, 30, 10, 5],
  "onExpire": { "exit": true, "function": "mypack:time_up", "message": "Your time in %dim% is up" },
  "dropOnLeave": { "keep": ["mypack:ruby_key"], "enderChest": true, "message": "Loot from %dim% stays behind" },
  "portalBlocks": ["mypack:ruby_portal"],
  "requires": ["mypack"]
}
```

| 鍵                | 必填 | 值                           | 預設                             | 作用                                                                                                                                                                                                                                                                                                                                                      |
| ----------------- | ---- | ---------------------------- | -------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `dimension`       | 否   | 維度 id                      | 無                               | 它守衛的維度。沒有它的閘門不守衛任何維度，只鎖住指定它的[傳送通道](03-blocks-and-items-1.md#傳送通道)                                                                                                                                                                                                                                                     |
| `name`            | 否   | 字串                         | 檔案名稱                         | 顯示給玩家                                                                                                                                                                                                                                                                                                                                                |
| `scope`           | 否   | `player`、`global`、`team`   | `player`                         | 一次針對一名玩家、針對整個世界，還是針對開啟者的整個隊伍（隊伍指資料包 `<namespace>/teams` 資料夾中的一方；玩家可透過列在該方的 `players` 中、使用 `/rdplserver team join <名稱>`（該方將 `joinable` 設為 false 時除外）、單獨使用 `/rdplserver team join` 加入 `balance` 中人數最少的一方，或經 `picks` 抽取加入，見 [隊伍](08-game-modes.md#誰會加入)） |
| `teamless`        | 否   | `player`、`refuse`           | `player`                         | 範圍為 `team` 時，不屬於任何隊伍的玩家如何處理：單獨為其解鎖，或拒絕通過                                                                                                                                                                                                                                                                                  |
| `open`            | 否   | 布林值                       | `false`                          | `true`：一開始就處於開啟狀態。`false`：一開始處於關閉狀態                                                                                                                                                                                                                                                                                                 |
| `unlock`          | 否   | 物件                         |                                  | 什麼能開啟它。見下文                                                                                                                                                                                                                                                                                                                                      |
| `unlockedMessage` | 否   | 字串                         | `%dim% is now open`              | 開啟時顯示                                                                                                                                                                                                                                                                                                                                                |
| `blockedMessage`  | 否   | 字串                         | `You need %item% to enter %dim%` | 拒絕時顯示                                                                                                                                                                                                                                                                                                                                                |
| `safeReturn`      | 否   | 布林值                       | `false`                          | `true`：被擋回的玩家會被安置在他們試圖離開的那個世界中的安全位置：若床或已充能的重生錨仍在，就放在其旁邊，否則放在該世界的出生點                                                                                                                                                                                                                          |
| `requires`        | 否   | 模組 id 或資源包命名空間清單 | 無                               | 除非全部存在，否則會略過該閘門                                                                                                                                                                                                                                                                                                                            |
| `portalBlocks`    | 否   | 方塊名稱清單                 | 每個傳送門                       | 將該閘門限定於這些傳送門方塊，這樣一個維度就可以同時擁有一個受守衛的傳送門和一個敞開的傳送門                                                                                                                                                                                                                                                              |
| `environments`    | 否   | 環境名稱清單                 | 無                               | 除非玩家所在位置有其中一個 [環境](#環境) 生效，否則閘門會拒絕通過。每次檢查閘門時都會讀取。空白或不存在：不檢查。在玩家所在的維度中讀取                                                                                                                                                                                                                   |
| `stayMinutes`     | 否   | 整數                         | 無                               | 在閘門的 `dimension` 中可停留的時間，以分鐘計。玩家在該維度中時逐秒倒數，並隨玩家保存於登出與重新啟動之間。用盡後玩家會被送出，且在額度恢復之前（見 `stayReset`），再次進入該維度的嘗試會被擋回。需要 `dimension`；沒有 `dimension`，或值為 0 以下，日誌會說明，且該閘門沒有額度                                                                          |
| `stayReset`       | 否   | `never`、`day`、`visit`      | `never`                          | 已用時間何時恢復。`never`：不恢復。`day`：每個新的主世界日開始時。`visit`：每次玩家離開該維度後，因此每次造訪都以完整額度開始。其他任何字都會寫入日誌，並改用 `never`                                                                                                                                                                                     |
| `stayMessage`     | 否   | 字串                         | `%dim%: %time% left`             | 額度減少時顯示在動作列上。`%dim%` 為閘門的 `name`，`%time%` 為剩餘的分與秒，例如 `0:30`                                                                                                                                                                                                                                                                   |
| `stayWarn`        | 否   | 整數列表                     | `[60, 30, 10, 5, 4, 3, 2, 1]`    | 剩餘秒數達到這些值時顯示 `stayMessage`。空列表表示永不顯示。不是數字的項目會被略過                                                                                                                                                                                                                                                                        |
| `onExpire`        | 否   | 物件                         | 無                               | 額度用盡時會發生什麼。見下方                                                                                                                                                                                                                                                                                                                              |
| `seasonsIn`       | 否   | dimension name               | 玩家所在的維度                   | 僅與 `seasons` 搭配使用：讀取季節時鐘的資料包維度，例如 `mypack:ruby_realm`。環境一律依玩家所站之處讀取                                                                                                                                                                                                                                                   |
| `dropOnLeave`     | 否   | `true` 或物件                | 無                               | 標記玩家在該維度中取得的物品，並在其離開時丟棄。`true` 採用下方所有預設值。需要 `dimension`；沒有 `dimension` 時日誌會說明，且不標記任何東西                                                                                                                                                                                                              |
| `when`            | 否   | 物件                         | 無                               | 與卡片 `when` 相同寫法的條件，於玩家嘗試通過時檢查。其 `script` 成員（`script` 或 `scriptFile`，搭配 `args` 與 `include`）在腳本回傳假值時拒絕玩家通過。執行失敗的腳本不會拒絕任何人                                                                                                                                                                      |

`unlock` 接受 `hold`（必須持有的物品）、`holdIn`（`inventory`，預設值；或 `contents`：設為 `contents` 時，該物品即使位於玩家攜帶的袋子或其他容器物品中也會計入，而不只是散放在物品欄中）、`consume` 搭配 `consumeCount`（`1`）、`craft`（必須已合成過的物品）、`smelt`（從熔爐取出的物品）、`advancement`，以及 `killed`（實體名稱，誰擊殺一隻，閘門就為誰開啟，所以頭目可以掌握通往一個世界的鑰匙）搭配 `killedCount`（`1`，一隻不夠時使用），依範圍設定按每名玩家或整個世界累計。`killedRank`（生物等級名稱）只計入抽到該等級的生物的擊殺。加上 `killedDrops`（物品名稱）後，計入的擊殺會把該物品放在擊殺者腳邊，而不是開啟閘門，並且重新開始計數，所以鑰匙可以再次取得，並交給從未參與戰鬥的人；對同一個物品設定 `hold` 或 `consume` 的條件，即可讓它成為鑰匙。`%item%`、`%mob%` 和 `%dim%` 會自動填入。生物掉落的鑰匙在這裡不需要任何特殊處理：讓生物掉落該物品，再以 `hold` 或 `consume` 設定條件即可。`team`，以及 `objective` 搭配 `scoreAtLeast`，會為屬於該計分板隊伍、且在該目標中分數不低於該值的玩家開啟閘門，這與卡片的 `when` 所用的條件相同；兩者也可以單獨使用。條件在玩家穿過時檢查，符合後閘門會像其他解鎖方式一樣依其範圍開啟。範圍為 `team` 時，解鎖歸開啟者的隊伍所有：隊伍中的每個人都能通過，包括之後加入的玩家；不屬於任何隊伍的玩家開啟時，只對自己開放。`teamAndScore` 決定這兩項如何計算：`alone`（預設）時它們單獨就能開啟閘門；`with` 時它們成為附加條件，只有在滿足另一個解鎖鍵之後，且玩家同時屬於該隊伍並達到該分數，閘門才會開啟。`killedTally` 設為 `team` 時，`killedCount` 會合計擊殺者所屬隊伍的全部擊殺，而不是依每名玩家各自計算（`player`，預設）；不屬於任何隊伍的擊殺者仍單獨計數。`teamless` 設為 `refuse` 時，範圍為 `team` 的閘門會拒絕不屬於任何隊伍的玩家，而不是讓其只為自己解鎖（`player`，預設）。

| 鍵             | 類型                      | 預設        | 作用                                                                                               |
| -------------- | ------------------------- | ----------- | -------------------------------------------------------------------------------------------------- |
| `hold`         | 物品 ID                   | 無          | 玩家必須手持的物品                                                                                 |
| `holdIn`       | `inventory` 或 `contents` | `inventory` | `hold` 的查找範圍：`inventory` 只看玩家的物品欄，`contents` 也包含玩家攜帶的袋子或其他容器物品內部 |
| `smelt`        | 物品 ID                   | 無          | 玩家必須從熔爐中取出的物品                                                                         |
| `craft`        | 物品 ID                   | 無          | 玩家必須已合成過的物品                                                                             |
| `consume`      | 物品 ID                   | 無          | 從玩家身上取走、用來開啟閘門的物品                                                                 |
| `consumeCount` | 整數，1 以上              | `1`         | `consume` 被取走的數量                                                                             |
| `advancement`  | 成就 ID                   | 無          | 玩家必須已達成的成就                                                                               |
| `killed`       | 實體 id                   | 無          | 擊殺會開啟閘門的實體                                                                               |
| `killedCount`  | int，1 或更大             | `1`         | 需要擊殺 `killed` 的次數                                                                           |
| `killedRank`   | 生物等級名稱              | 無          | 只計入擊殺已擲出此等級生物的次數                                                                   |
| `killedDrops`  | 物品 id                   | 無          | 讓計入的擊殺改為在擊殺者腳邊掉落此物品，而不是開啟閘門                                             |
| `team`         | 隊伍名稱                  | 無          | 玩家必須所屬的計分板隊伍                                                                           |
| `objective`    | 目標名稱                  | 無          | `scoreAtLeast` 所檢查的計分板目標                                                                  |
| `scoreAtLeast` | 整數                      | 無          | 玩家在 `objective` 中可有的最低分數                                                                |

`unlock` 也接受 `worn`，即玩家必須穿戴的物品名稱：位於四個護甲槽中，或在安裝了 Curios 時位於 Curios 槽中。`worn` 接受不帶元資料的物品 id，資料有變動的物品只有在名稱是普通物品時才計入。玩家穿戴該物品期間，閘門即為其開啟。預設情況下，穿戴該物品時走過傳送門或傳送通道，也會像其他解鎖方式一樣，為其範圍永久解鎖閘門。將 `unlock` 中的 `each` 設為 `true` 可關閉此行為：每次都必須穿戴該物品，不記住任何狀態，脫下後閘門會再次關閉。當 `worn` 是閘門唯一的要求時，`blockedMessage` 中的 `%item%` 會顯示該物品的名稱。不存在的物品名稱會記錄日誌，此時穿戴它也無法開啟閘門。沒有 `worn` 的 `each` 會記錄日誌，且不產生任何作用。

```json
{
  "dimension": "mypack:ruby_world",
  "unlock": { "worn": "minecraft:iron_helmet", "each": true }
}
```

`unlock` 也接受 `data`，即一個同步值檢查或其列表，寫法與[同步資料](05-creatures-and-hazards.md#同步資料)相同。它不會開啟閘門：它是每次玩家嘗試通過時都會再次檢查的額外條件，因此即使閘門已開啟，或玩家已經解鎖，只要檢查失敗，仍會以 `blockedMessage` 把玩家擋回。

**時間額度。** `onExpire` 接受以下的鍵。其腳本成員的用法與[任何定義中的腳本](09-control-1.md#任何定義中的腳本)相同。

```json
{
  "onExpire": {
    "exit": true,
    "function": "mypack:time_up",
    "scriptFile": "scripts/time_up.js",
    "args": { "grace": 60 },
    "include": ["scripts/lib/gates.js"]
  }
}
```

| 鍵           | 必填 | 值                              | 預設                       | 作用                                                                                                                                                                                                               |
| ------------ | ---- | ------------------------------- | -------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `exit`       | 否   | 布林值                          | `true`                     | `true`：把玩家送回其床邊，或主世界的世界出生點。玩家會先下載具，載具箱子中的物品也會一起帶走。`false`：不移動玩家。移動失敗時日誌會發出警告                                                                        |
| `function`   | 否   | 函式 ID                         | 無                         | 在訊息之後，以該玩家身分執行此函式                                                                                                                                                                                 |
| `script`     | 否   | JavaScript 文字                 | 無                         | 行內腳本，於時間額度用盡時以該玩家身分執行，在訊息與 `function` 之前。回傳 `"cancel"` 的腳本會讓玩家留在該次停留的剩餘時間內：不會被送出，訊息與 `function` 都不會執行。執行失敗的腳本會寫入日誌，且不產生任何改變 |
| `scriptFile` | 否   | 位於 `scripts/` 下的 `.js` 檔案 | 無                         | 與 `script` 相同地執行，但來源是資源包中的檔案。`script` 與 `scriptFile` 二擇一，不可兩者都給                                                                                                                      |
| `args`       | 否   | 物件                            | 無                         | 以 `args` 傳給腳本                                                                                                                                                                                                 |
| `include`    | 否   | 檔案或檔案清單                  | 無                         | 位於 `scripts/` 下的 `.js` 檔案，先於腳本執行，與腳本位於同一範圍                                                                                                                                                  |
| `message`    | 否   | 字串                            | `Your time in %dim% is up` | 時間額度用盡時顯示在動作列上，玩家在額度用盡時每次嘗試進入也會再次顯示。`%dim%` 為閘門的 `name`。留空則不顯示任何東西                                                                                              |

**留下的戰利品。** 設定 `dropOnLeave` 後，玩家在該維度中拾取、合成、熔煉或從容器中取出的物品會被標記。玩家離開該維度時，身上每件被標記的物品都會掉落在他站立的位置，並在一小段延遲後才能再次拾取，同時顯示 `message`。裝在潛影盒或其他物品容器中的被標記物品同樣計入，載有被標記物品的船或礦車無法離開。被標記的物品在掉落前帶有一個標籤，因此不會與未標記的物品堆疊。開啟 `keepInventory` 的玩家死亡時，被標記的物品會掉落在死亡地點。玩家攜帶的內容指其物品欄、護甲和雙手、所乘載具上的箱子，以及 Curios 所穿戴的槽位。`dropOnLeave` 接受以下的鍵。

| 鍵           | 必填 | 值           | 預設值                         | 作用                                                                                                                     |
| ------------ | ---- | ------------ | ------------------------------ | ------------------------------------------------------------------------------------------------------------------------ |
| `keep`       | 否   | 物品名稱列表 | 無                             | 永不被標記的物品，寫作 `modid:name`，無論其資料如何都與該物品相符。不是已知物品、或沒有 `modid:` 的名稱會記錄日誌並忽略  |
| `enderChest` | 否   | 布林值       | `true`                         | `true`：離開時，玩家終界箱中被標記的物品也會被丟棄。`false`：它們留在箱中。開啟 `keepInventory` 的死亡永遠不會丟棄終界箱 |
| `message`    | 否   | 字串         | `Loot from %dim% stays behind` | 至少丟棄一件物品時顯示在動作列上。`%dim%` 為閘門的 `name`，`%count%` 為物品數量。留空則不顯示任何東西                    |

閘門也守衛遊戲自帶的維度：`dimension` 為 `minecraft:the_nether` 的閘門會擋在每一個地獄傳送門前面。

**傳送通道用的閘門。** [傳送通道](03-blocks-and-items-1.md#傳送通道) 在 `gate` 中指定一個閘門，在該閘門對玩家開啟之前，它一直保持鎖定。scope、開啟規則與訊息和傳送門相同。給同一網路的所有傳送通道填同一個閘門，就能一次鎖住整個網路。若要讓玩家在傳送通道旁消耗物品來開啟閘門，請把該傳送通道方塊列入 `portalBlocks`，並給閘門設定 `consume` 物品。這樣的閘門沒有 `dimension`，傳送通道方塊這樣指定它：`"gate": "mypack:northgate_network"`：

```json
{
  "name": "Northgate Network",
  "scope": "player",
  "unlock": { "consume": "minecraft:emerald", "consumeCount": 3 },
  "portalBlocks": ["mypack:northgate"]
}
```

`/rdplserver gate list` 對沒有維度的閘門顯示 `-`。

**Ad Astra。** 在 1.20.1 與 1.21.1 上，閘門擋住的玩家在 Ad Astra 行星畫面中看不到閘門後的行星，而那裡的降落會被拒絕。被閘門擋住的太空站建造會被伺服器拒絕，但母行星被閘門擋住時，太空站的「+」按鈕仍會顯示。見 [Ad Astra 行星](#ad-astra-行星)。

## 深層世界

*世界*

主世界可以比遊戲預設的更高或更深，而地形下方開闢出的空間會由它自己的生成來填充。四個 `terrain` 鍵可以做到這一點，和其餘的鍵一樣寫在世界範本的 `settings` 區段中；資源包維度則在它自己的 `terrain` 中用 `minHeight` 和 `maxHeight` 來實現同樣的效果。

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "worldMinHeight": -320,
    "worldMaxHeight": 320,
    "deepStone": "mypack:slate",
    "noiseCaves": "deep"
  }
}
```

| 鍵               | 值                                                | 預設  | 作用                                                                                                                                                                                                                                         |
| ---------------- | ------------------------------------------------- | ----- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `worldMinHeight` | 整數，16 的倍數，最低到 -2032                     | `-64` | 主世界最低的方塊。遊戲自帶的底部是 -64；更低就會在原版地形之下形成一個深層世界，那裡是實心的石頭，直到世界生成層把它挖開，或者 `noiseCaves` 把遊戲的洞穴延伸下去。只透過生成的預設組合套用，所以在資源包之前建立的世界會保持原有高度         |
| `worldMaxHeight` | 整數，16 的倍數，最高到 2032，且至多比底部高 4064 | `320` | 主世界頂部之上的那個方塊。遊戲自帶的頂部是 320；更高會在原版地形之上留出開闊的天空                                                                                                                                                           |
| `deepStone`      | 方塊名稱                                          | 無    | 當底部低於 -64 時，原版地形之下的世界所用的方塊，例如資源包自己的深板岩。它會在 -64 以下的八層中與深板岩漸變融合，就像深板岩與石頭融合那樣。留空則保持石頭                                                                                   |
| `noiseCaves`     | `off`、`deep` 或 `world`                          | `off` | 當底部低於 -64 時，遊戲的洞穴、隧道、麵條洞穴和含水層在何處延續：`off` 讓原版地形之下保持為實心深層石頭，交給世界生成層去挖掘；`deep` 讓它們一直延伸到底部，並把熔岩湖移到最底下的十層；`world` 在此版本上意思相同，因為原版地形本來就有它們 |

深層世界是資源包自己的世界生成項目、洞穴區域和硬度群組發揮作用的地方：項目上的 `minHeight` 和 `maxHeight` 可以一直延伸到底部。遊戲自帶的放置地物仍然侷限於原版地形：高度從世界底部算起的地物，包括遊戲的鑽石和低處的紅石，仍從 -64 算起，而會落到 -64 以下的放置會被省略，就像底部為 -64 的世界裡那樣。1.12.2 的 `deepRavines`、`oreVeins` 以及 Rubic 世界本身在這裡都沒有對應項，因為此引擎自帶的生成本來就能從底部延伸到頂部。

## 天空陸地

*世界*

當 `worldMaxHeight` 超過 320 時，原版地形上方的開闊天空可以填入它自己的陸地。`skyStone` 負責開啟，遊戲自帶的洞穴雜訊負責塑形：下方本會是洞穴的地方，在上方就是實心，於是天空聚成漂浮的島嶼。這些鍵寫在世界範本的 `settings` 區段中；`maxHeight` 超過 320 的資源包維度同樣適用。

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "worldMaxHeight": 1024,
    "skyStone": "mypack:cloudstone",
    "skyShape": "islands",
    "skyIslands": 0.4,
    "skyThickness": 3.0,
    "skyHeights": [400, 900],
    "skyAnimals": false
  }
}
```

| 鍵             | 值                   | 預設      | 作用                                                                                                                                                                                                      |
| -------------- | -------------------- | --------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `skyStone`     | 方塊名稱             | 無        | 當 `worldMaxHeight` 超過 320 時，原版地形上方的天空由什麼方塊構成，並由遊戲自帶的洞穴雜訊塑成漂浮的陸地，所以下方是洞穴的地方，上方就是島嶼。其上的表層與填充層來自各生態域的地表規則。留空則天空保持空白 |
| `skyShape`     | `islands` 或 `caves` | `islands` | 原版地形上方的天空被塑成什麼：`islands` 是漂浮陸地，`caves` 是被洞穴穿透的實心岩石。僅在 `skyStone` 指定了方塊時使用                                                                                      |
| `skyIslands`   | 數字，-1.0 到 1.0    | `0.5`     | 天空聚成島嶼的難易程度，從 -1（幾乎連成一片）到 1（空無一物）。越低，陸地鋪滿的天空越多；越高，碎塊越少也越小。僅在 `skyStone` 指定了方塊且 `skyShape` 為 `islands` 時使用                                |
| `skyThickness` | 數字，0.0 到 8.0     | `2.0`     | 天空島嶼有多厚實。越高，島嶼越飽滿；越低，島嶼越空，邊緣也逐漸薄到消失。僅在 `skyStone` 指定了方塊且 `skyShape` 為 `islands` 時使用                                                                       |
| `skyHeights`   | 兩個數字的清單       | 空        | 天空陸地可以到達的最低和最高方塊。留空則填滿原版地形上方的整個世界。僅在 `skyStone` 指定了方塊時使用                                                                                                      |
| `skyAnimals`   | 布林值               | `true`    | `true`：怪物以外的生物會在原版地形上方的天空陸地上自然生成，尤其是天空島嶼。`false`：保留動物、蝙蝠以及其他所有非怪物生物留在下方的地面。生怪磚不受影響。屬於 `spawning` 群組的鍵                         |

`skyStone` 和 `skyShape` 也可以寫成清單：單獨的值對所有維度生效，寫成 `dimension=value` 的項目（例如 `mypack:skylands=caves`）只設定該維度。生態域檔案中的 `skyStone`、`skyIslands` 和 `skyThickness` 會改變該生態域上方的天空陸地，洞穴區域中的同名鍵則改變區域內的天空陸地，並優先於生態域的設定；洞穴區域只有在其 `maxHeight` 超過 320 的地方才會延伸到天空。天空陸地從不低於 320 開始，頂部也會與世界頂端保持距離。島嶼下方的遊戲地面地物仍會找到下方的地面，每座島嶼也會得到其生態域的植物、樹木和動物。

[目錄](../../HOWTO.md#繁體中文) · [← 上一頁](05-creatures-and-hazards.md) · [下一頁 →](06-the-world-2.md)
