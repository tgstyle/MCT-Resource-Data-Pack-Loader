[目錄](../../HOWTO.md#繁體中文) · [← 上一頁](09-control-1.md) · [下一頁 →](10-other-mods.md)

## 各群組的作用

*控制*

### 礦石

*各群組的作用*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "blockOres": true,
    "oreWhitelist": ["minecraft", "mypack"],
    "oreTypes": ["COAL", "IRON"],
    "oreTypesAreBlacklist": true,
    "blockOreDimensions": [0, -1],
    "blockOreDimensionsAreBlacklist": false,
    "prospectItems": ["minecraft:compass=iron_vein|coal_seam", "mypack:dowsing_rod=*,12"],
    "prospectItemsAreBlacklist": false,
    "prospectWear": 2,
    "prospectSlow": 2,
    "prospectDrops": false
  }
}
```

| 設定                             | 類型                | 預設            | 作用                                                                                                                                                                                                      |
| -------------------------------- | ------------------- | --------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `blockOres`                      | 布林值              | `false`         | `true`：阻止所有模組與 Minecraft 生成礦石，`oreWhitelist` 中列出的模組除外。只有經由 Forge 礦石生成事件的生成才能被攔截，這包含 Minecraft 與大多數模組，但並非全部。`false`：礦石照常生成，不阻擋任何東西 |
| `oreWhitelist`                   | 模組 id 清單        | `["minecraft"]` | `blockOres` 為 `true` 時仍允許生成礦石的模組                                                                                                                                                              |
| `oreTypes`                       | 礦石類型清單        | 無              | 阻擋所套用的礦石類型，以 Forge 名稱書寫，如 `COAL`、`IRON`。留空表示所有類型                                                                                                                              |
| `oreTypesAreBlacklist`           | 布林值              | `true`          | `true`：`oreTypes` 中的類型被阻止。`false`：只有這些類型會生成                                                                                                                                            |
| `blockOreDimensions`             | 整數清單            | 無              | 礦石阻擋所套用的維度，留空表示所有維度。範圍之外的維度完全不受影響，因此主世界維持阻擋的同時，其他模組的礦石仍會在那裡生成                                                                                |
| `blockOreDimensionsAreBlacklist` | 布林值              | `false`         | `true`：所列的維度不受礦石阻止影響。`false`：只有所列的維度受影響                                                                                                                                         |
| `prospectItems`                  | `item=entries` 清單 | 無              | 當潛行的玩家手持其中一件物品破壞方塊時，用來探勘 `vein` 型世界生成項目的物品。格式見下方段落                                                                                                              |
| `prospectItemsAreBlacklist`      | 布林值              | `false`         | `true`：每個物品的清單是它不讀取的項目。`false`：每個物品的清單是它讀取的項目                                                                                                                             |
| `prospectWear`                   | 整數                | `2`             | 一次探勘性破壞對工具造成的磨損是正常磨損的幾倍。`2`，即兩倍，是允許的最小值，沒有耐久度的物品不付出任何代價                                                                                               |
| `prospectSlow`                   | 整數                | `2`             | 手持有標記物品的潛行玩家破壞方塊所需時間是正常的幾倍。`1` 為正常速度                                                                                                                                      |
| `prospectDrops`                  | 布林值              | `false`         | `true`：在探勘模式下破壞的方塊仍會掉落並給予經驗值。`false`：樣本被消耗掉                                                                                                                                 |

**讀數。** `prospectItems` 的項目寫成 `item=entry|entry[,radius in chunks]`，或以 `item=*[,radius]` 表示所有礦脈項目，半徑預設為 8。潛行的玩家手持這類物品破壞方塊時，會針對它讀取的每個項目收到 `Possible hit on <ore> <direction> of this location, <deeper down | higher up | at about this depth>`；方向是從被破壞的方塊指向最近一處已排定礦脈的八個羅盤方位之一，絕不會給出具體座標；該方塊已位於礦脈範圍內時為 `at this location`，半徑內沒有任何已排定的礦脈時為 `No sign of anything here`。礦石的名稱取自項目的 `prospectAs`，否則取自其檔案名稱。讀數會重播生成時所做的同樣隨機判定，因此對尚未生成的土地也是準確的，有標記的物品會在其提示文字中說明它探勘的是什麼。

### 生態域

*各群組的作用*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "blockBiomes": true,
    "biomeWhitelist": ["minecraft", "mypack"],
    "biomeNames": ["minecraft:mesa", "minecraft:mesa_rock"],
    "biomeNamesAreBlacklist": true,
    "blockBiomeDimensions": [0],
    "blockBiomeDimensionsAreBlacklist": false
  }
}
```

| 設定                               | 類型           | 預設          | 作用                                                                                                                                                                                                                                     |
| ---------------------------------- | -------------- | ------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `blockBiomes`                      | 布林值         | `false`       | `true`：阻止所有生態域生成，`biomeWhitelist` 中模組的生態域除外。被阻擋的生態域會在完成的生態域地圖上被替換，這是唯一能處理海洋、蘑菇島、惡地變種、叢林、丘陵與海岸的方式。全部阻擋後，主世界會自行變成虛空世界。`false`：生態域照常生成 |
| `biomeWhitelist`                   | 模組 id 清單   | `minecraft`   | 在 `blockBiomes` 為 `true` 期間，其生態域仍會生成的模組。資源包的生態域使用該資源包的命名空間                                                                                                                                            |
| `biomeNames`                       | 生態域名稱清單 | 無            | 依名稱套用的生態域，不論歸誰所有，也不論白名單怎麼設定。可用易讀名稱（如 `Birch Forest`）、完整登錄名稱、單純路徑（如 `mesa`），或 `#` 開頭的生態域字典類型，大小寫不拘                                                                  |
| `biomeNamesAreBlacklist`           | 布林值         | `true`        | `true`：`biomeNames` 中的名稱被阻止。`false`：只有這些名稱會生成                                                                                                                                                                         |
| `blockBiomeDimensions`             | 整數清單       | `0`，即主世界 | 生態域阻擋所套用的維度。留空表示所有維度                                                                                                                                                                                                 |
| `blockBiomeDimensionsAreBlacklist` | 布林值         | `false`       | `true`：阻止會略過所列維度。`false`：只對它們生效                                                                                                                                                                                        |

`blockBiomes` 與 `biomeWhitelist` 依模組運作，`biomeNames` 搭配 `biomeNamesAreBlacklist` 則依名稱運作。被阻擋的生態域會在完成的生態域地圖上被替換，這是唯一能處理海洋、蘑菇島、惡地變種、叢林、丘陵與海岸的方式，因為它們是在模組可編輯的清單之外選定的。阻擋所有生態域後，主世界會自行變成虛空世界。`blockBiomeDimensions` 將這一切限制在特定維度，留空表示所有維度，而 `blockBiomeDimensionsAreBlacklist` 會把該清單變成排除清單。

`biomeNames`、`biomeWhitelist` 與 `flatBedrockBiomes` 除了純名稱外，也接受模式與組合項目。以下會阻擋惡地、所有名稱以 `ocean` 結尾的生態域，以及名稱中含 `ocean` 且屬於寒冷或深海的生態域：

```json
{
  "settings": {
    "biomeNames": [
      "minecraft:mesa",
      {"regex": "minecraft:.*ocean"},
      {"and": [{"regex": ".*ocean.*"}, {"or": ["#COLD", "minecraft:deep_ocean"]}]}
    ],
    "biomeNamesAreBlacklist": true
  }
}
```

| 項目                     | 符合                                                                                                                               |
| ------------------------ | ---------------------------------------------------------------------------------------------------------------------------------- |
| `{"regex": "<pattern>"}` | 完整登錄名稱（例如 `minecraft:deep_ocean`）與整個模式相符的生態域。在 `biomeWhitelist` 中，此項目比對的是生態域本身，而非其模組 id |
| `{"and": [<entries>]}`   | 內含的每個項目都符合的生態域                                                                                                       |
| `{"or": [<entries>]}`    | 內含的項目至少一個符合的生態域                                                                                                     |

`and` 或 `or` 內的項目可以是純名稱（以上述形式），也可以是另一個物件。不是有效正規表示式的模式會連同檔案、清單與模式一起記錄，該項目會被忽略。不符合任何已登錄生態域的模式也會被記錄。完整表格見參考頁。

#### 依生態域的地物與湖泊

*各群組的作用*

**生態域項目可以移除世界地物，並加入湖泊。** `settings` 中的 `biomes` 物件可以為每個生態域設定一個項目，以其 id、像 `plains` 這樣的裸路徑、友善名稱，或 `#SANDY` 這樣的 `#` 生態域類型命名。`remove_features` 列出在該項目所指定的生態域中停止生成的地物。`lakes` 會在這些生態域中加入一座由選定方塊構成的湖泊。

```json
{
  "settings": {
    "biomes": {
      "minecraft:plains": {
        "remove_features": ["minecraft:lake_water", "minecraft:tree"],
        "lakes": { "block": "minecraft:lava", "chance": 6 }
      },
      "#SANDY": {
        "remove_features": ["minecraft:cactus", "minecraft:desert_well"]
      }
    }
  }
}
```

| 鍵                | 類型    | 預設值 | 作用                                                                                                                                                    |
| ----------------- | ------- | ------ | ------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `remove_features` | id 清單 | 無     | 在該項目所指定的生態域中，取消其生成的地物。不在下方表格中的 id 會記錄一次，附上已知的 id，並被忽略                                                     |
| `lakes`           | 物件    | 無     | 在這些生態域中加入一座由 `block` 填充的湖泊，於區塊的地形裝飾結束時由原版湖泊生成器放置。有村莊的區塊不會生成湖泊，與原版的水湖相同                     |
| `lakes.block`     | 方塊 id | 無     | 湖泊填充的方塊，可以是 `minecraft:water`、`minecraft:lava` 或其他任何方塊。必填                                                                         |
| `lakes.chance`    | 整數    | `4`    | 每隔這個數量的區塊生成一座湖泊，與原版的 `waterLakeChance` 相同。`1` 表示每個區塊都有。每座湖泊是對隨機位置的一次嘗試，找不到空間的嘗試則不放置任何東西 |

| 地物 id                       | 停止生成的內容   |
| ----------------------------- | ---------------- |
| `minecraft:tree`              | 樹木             |
| `minecraft:flower`            | 花               |
| `minecraft:grass`             | 高草與蕨         |
| `minecraft:dead_bush`         | 枯灌木           |
| `minecraft:mushroom`          | 蘑菇             |
| `minecraft:big_mushroom`      | 巨型蘑菇         |
| `minecraft:reed`              | 甘蔗             |
| `minecraft:cactus`            | 仙人掌           |
| `minecraft:sand`              | 沙塊             |
| `minecraft:gravel`            | 砂礫塊           |
| `minecraft:clay`              | 黏土塊           |
| `minecraft:lily_pad`          | 睡蓮             |
| `minecraft:pumpkin`           | 南瓜塊           |
| `minecraft:desert_well`       | 沙漠水井         |
| `minecraft:ice_spike`         | 冰刺             |
| `minecraft:fossil`            | 化石             |
| `minecraft:forest_rock`       | 苔石塊           |
| `minecraft:lake_water`        | 水湖             |
| `minecraft:lake_lava`         | 岩漿湖           |
| `minecraft:dungeon`           | 地牢             |
| `minecraft:animals`           | 隨區塊生成的動物 |
| `minecraft:freeze`            | 地表冰與雪層     |
| `minecraft:nether_fire`       | 地獄火焰         |
| `minecraft:nether_glowstone`  | 地獄螢石簇       |
| `minecraft:nether_lava`       | 地獄岩漿         |
| `minecraft:nether_lava_small` | 小型地獄岩漿池   |
| `minecraft:nether_magma`      | 地獄岩漿塊       |

地物是依區塊進行地形裝飾時，區塊內某一點的生態域來判定，因此位於生態域交界處的區塊會整體跟隨那一個生態域。`minecraft:lake_water` 與 `minecraft:lake_lava` 會停止世界生成器自己產生的湖泊，但不影響 `lakes` 加入的湖泊。

### 生成器

*各群組的作用*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "blockWorldGenerators": true,
    "generatorWhitelist": ["minecraft", "mypack"],
    "blockedGenerators": ["tconstruct"],
    "blockGeneratorDimensions": [0],
    "blockGeneratorDimensionsAreBlacklist": false,
    "generatorTypes": ["ores", "lakes"],
    "generatorTypesAreBlacklist": true,
    "generatorTypeMap": ["mrtjpcore=ores", "deworldgenhandler=structures"],
    "logBlockedGenerators": true
  }
}
```

| 設定                                   | 類型                       | 預設          | 作用                                                                                                                                                                                               |
| -------------------------------------- | -------------------------- | ------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `blockWorldGenerators`                 | 布林值                     | `false`       | `true`：阻止其他模組透過自己的世界生成器生成內容，模組正是藉此加入 Forge 事件看不到的東西，例如史萊姆島、洞穴水晶之類。本模組自身的資源包生成永遠不會被阻擋。`false`：其他模組的世界生成器照常運行 |
| `generatorWhitelist`                   | 模組 id 清單               | `minecraft`   | 仍可執行自身生成器的模組                                                                                                                                                                           |
| `blockedGenerators`                    | 模組 id 或類別名稱片段清單 | 無            | 被直接阻擋的個別生成器，不論白名單如何設定                                                                                                                                                         |
| `blockGeneratorDimensions`             | 整數清單                   | `0`，即主世界 | 此項所套用的維度。留空表示所有維度                                                                                                                                                                 |
| `blockGeneratorDimensionsAreBlacklist` | 布林值                     | `false`       | `true`：阻止會略過所列維度。`false`：只對它們生效                                                                                                                                                  |
| `generatorTypes`                       | 類型清單                   | 無            | 依生成器產出的內容而非所屬者來阻擋：`ores`、`structures`、`flora`、`lakes`、`terrain`，或用於都對不上的生成器的 `unknown`                                                                          |
| `generatorTypesAreBlacklist`           | 布林值                     | `true`        | `true`：`generatorTypes` 中的類型被阻止。`false`：只有這些類型會生成                                                                                                                               |
| `generatorTypeMap`                     | `pattern=type` 清單        | 無            | 為類別名稱無法說明用途的生成器指定類型，其中 pattern 是模組 id 或生成器類別名稱的一部分。對應項目會先於內建關鍵字檢查，因此也能修正關鍵字判斷錯誤的生成器                                          |
| `logBlockedGenerators`                 | 布林值                     | `true`        | `true`：每個生成器第一次被阻止時，連同賦予它的類型一起記入日誌。`/rdplserver generators` 依模組和類型顯示累計總數。`false`：不為它寫入日誌行                                                       |

`blockWorldGenerators` 會阻止其他模組透過自己的世界生成器生成內容，模組正是藉此加入 Forge 事件看不到的東西，如史萊姆島、洞穴水晶之類。`generatorWhitelist` 保留指定的模組，`blockedGenerators` 指定個別生成器，而本模組自身的資源包生成永遠不會被阻擋。`blockGeneratorDimensions` 將範圍限制在特定維度，並可用 `blockGeneratorDimensionsAreBlacklist` 反轉該清單。

`generatorTypes` 依生成器產出的內容而非所屬模組來阻擋：`ores`、`structures`、`flora`、`lakes`、`terrain`，或用於都對不上的生成器的 `unknown`。`generatorTypesAreBlacklist` 決定方向：`true` 時，所列類型被阻擋；`false` 時，只有所列類型會生成。類型不論白名單如何設定都會生效，做法與 `oreTypes` 相同，因此你可以讓所有模組都不再添加礦石，同時保留它們的地城和樹木。

類型取自生成器的類別名稱，並與每種類型的內建關鍵字清單比對。這能正確判讀大多數模組，`NetherOreGenerator` 是 ores，`SlimeIslandGenerator` 是 structures，但名稱與用途毫無關聯的生成器，例如 ProjectRed 的 `SimpleGenHandler` 或 Draconic Evolution 的 `DEWorldGenHandler`，會被判為 `unknown`。`generatorTypeMap` 用來手動修正這些情況，每行一個 `pattern=type`，其中 pattern 是模組 id 或生成器類別名稱的一部分：

```
mrtjpcore=ores
deworldgenhandler=structures
```

對應項目會先於內建關鍵字檢查，因此也能修正關鍵字判斷錯誤的生成器。將 `logBlockedGenerators` 設為 `true` 後，每個生成器在第一次被阻擋時都會連同被判定的類型一起記錄，而 `/rdplserver generators` 會依模組與類型顯示累計總數。

### 取代

*各群組的作用*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "blockReplacements": [
      "bigreactors:oreyellorite=minecraft:stone",
      "mekanism:oreblock:0=minecraft:stone"
    ],
    "blockReplacementDimensions": [0],
    "blockReplacementDimensionsAreBlacklist": false,
    "blockReplacementMinHeight": 0,
    "blockReplacementMaxHeight": 255,
    "blockReplacementKey": "cleanup_v1"
  }
}
```

| 設定                                     | 類型               | 預設    | 作用                                                                                                              |
| ---------------------------------------- | ------------------ | ------- | ----------------------------------------------------------------------------------------------------------------- |
| `blockReplacements`                      | `block=block` 清單 | 無      | 將已存在區塊中的方塊換掉，兩側都可附帶選用的 meta。每個區塊在載入時處理一次，並在自身資料中標記，因此不會重複處理 |
| `blockReplacementDimensions`             | 整數清單           | 無      | 此項所套用的維度。留空表示所有維度                                                                                |
| `blockReplacementDimensionsAreBlacklist` | 布林值             | `false` | `true`：替換會略過所列維度。`false`：只對它們生效                                                                 |
| `blockReplacementMinHeight`              | 整數               | `0`     | 檢查的最低 y 座標                                                                                                 |
| `blockReplacementMaxHeight`              | 整數               | `255`   | 檢查的最高 y 座標                                                                                                 |
| `blockReplacementKey`                    | 字串               | `0000`  | 更改它之後，每個區塊都會重新經過一次取代                                                                          |

`blockReplacements` 將已存在區塊中的方塊換掉，每行一個 `block=block`，兩側都可附帶選用的 meta：

```
bigreactors:oreyellorite=minecraft:stone
mekanism:oreblock:0=minecraft:stone
tconstruct:ore:0=minecraft:netherrack
```

每個區塊在從磁碟載入時處理一次，並在該區塊自身的資料中標記，因此不會重複處理。首次生成的區塊不會立即清理，而是在下次載入時清理，因為生成期間相鄰的區塊仍在向其中寫入內容。位於已探索區域邊緣的區塊會被清理但不會被標記，因此待周圍的土地生成後會再清理一次。`blockReplacementDimensions` 與 `blockReplacementDimensionsAreBlacklist` 決定在何處生效，`blockReplacementMinHeight` 與 `blockReplacementMaxHeight` 決定檢查世界中的哪一段高度，而 `blockReplacementKey` 是一個字串，更改它即可讓每個區塊重新處理一遍。不論 `retrogen` 是否為 `true`，它都會執行，因為需要清理的世界通常不會想再添加新的礦脈。它只會替換方塊：模組以結構形式生成的內容無法用這種方式移除，因為被它取代的原有地形從未被記錄下來。

### 村莊

*各群組的作用*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "villageBlocks": [
      "minecraft:cobblestone=mypack:ruby_brick",
      "minecraft:cobblestone=minecraft:mossy_cobblestone,20",
      "minecraft:planks=minecraft:sandstone,100,under=minecraft:sand"
    ],
    "villagePieces": ["field1", "field2"],
    "villagePiecesAreBlacklist": true,
    "villagePlotsLeast": 12,
    "villagePlotsMost": 30,
    "villagePlotsBackRow": true,
    "villageTieStreets": true,
    "villageBlockSizes": ["32=3", "64=1"],
    "villageLayout": "mypack:downtown",
    "villageCitySpacing": 1,
    "villagePathSupportBlock": "minecraft:cobblestone",
    "villagePathBridgeBlock": "minecraft:planks",
    "villagePathBridgeBarrierBlock": "minecraft:fence",
    "villagePathBridgeBarrierHeight": 1,
    "villagePathBridgeSidewalkBlock": "minecraft:stone_slab",
    "villagePathBridgeDrop": 4,
    "villagePathBridgeFrameBlock": "minecraft:log",
    "villagePathBridgeFrameTopBlock": "minecraft:planks",
    "villagePathBridgeFrameHeight": 4,
    "villagePathBridgeFrameRun": 24,
    "villagePathBridgeFrameLeast": 24,
    "villagePathPiers": ["railed", "pilings", "boardwalk"],
    "villagePathPierCargo": ["minecraft:chest=1", "minecraft:hay_block=2,2", "empty=5"],
    "villagePathPierLoot": "resourcedatapackloader:chests/pier_cargo",
    "villagePathTunnelBlock": "minecraft:stonebrick",
    "villagePathTunnelDepth": 10,
    "villagePathTunnelLightBlock": "minecraft:glowstone",
    "villagePathTunnelLightRun": 8,
    "villageSewerBlock": "minecraft:stonebrick",
    "villageSewerDepth": 8,
    "villageSewerHeight": 3,
    "villageSewerWidth": 5,
    "villageSewerWaterBlock": "minecraft:water",
    "villageSewerWalkBlock": "minecraft:stone_slab",
    "villageSewerLightBlock": "minecraft:glowstone",
    "villageSewerLightRun": 8,
    "villageSewerLadderBlock": "minecraft:ladder",
    "villageSewerCoverBlock": "minecraft:trapdoor",
    "villageSewerMossBlock": "minecraft:mossy_cobblestone",
    "villageSewerMossChance": 25,
    "villageSewerVineBlock": "minecraft:vine",
    "villageSewerVineChance": 20,
    "villageSewerWellEntrance": true,
    "villageSubwayLines": 1,
    "villageSubwayDepth": 24,
    "villageSubwaySpacing": 64,
    "villageSubwayDirection": "ew",
    "villageSubwayWidth": 3,
    "villageSubwayTracks": 1,
    "villageSubwayTrackGap": 2,
    "villageSubwayBlock": "minecraft:rail",
    "villageSubwayTrackSeat": "auto",
    "villageSubwayBedBlock": "minecraft:gravel",
    "villageSubwayTieBlock": "minecraft:planks",
    "villageSubwayTieRun": 2,
    "villageSubwayShoulderBlock": "minecraft:cobblestone",
    "villageSubwayShoulderWidth": 1,
    "villageSubwayPowerBlock": "minecraft:golden_rail",
    "villageSubwayPowerBase": "minecraft:redstone_block",
    "villageSubwayPowerRun": 16,
    "villageSubwayTunnelBlock": "minecraft:stonebrick",
    "villageSubwayTunnelLightBlock": "minecraft:glowstone",
    "villageSubwayTunnelLightRun": 8,
    "villageSubwayClimb": 8,
    "villageSubwayTail": 48,
    "villageSubwaySurfaces": 25,
    "villageSubwayStationLength": 12,
    "villageSubwayStationRun": 96,
    "villageSubwayStationRepeat": 12,
    "villageSubwayStationFoot": 4,
    "villageSubwayPlatformWidth": 3,
    "villageSubwayPlatformBlock": "minecraft:stone_slab",
    "villageSubwayStation": "mypack:subway_station",
    "villageSubwayRailingBlock": "minecraft:iron_bars",
    "villageSubwayBenchBlock": "minecraft:oak_stairs",
    "villageSubwayBenchEndBlock": "minecraft:log",
    "villageSubwayBenchLength": 5
  }
}
```

| 設定                        | 類型                        | 預設   | 作用                                                                                                                                                                                                      |
| --------------------------- | --------------------------- | ------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villageBlocks`             | `original=replacement` 清單 | 無     | 村莊建築所用的方塊，在所有其他模組處理完之後才套用。一組方塊後可附帶機率與條件，此時它就成為一條規則；各欄位見下方表格                                                                                    |
| `villagePieces`             | 建築片段名稱清單            | 無     | 每行一個原版村莊建築片段名稱：`house1`、`house2`、`house3`、`house4garden`、`church`、`woodhut`、`hall`、`field1`、`field2`。資源包的地塊以其自身範本命名，其他模組加入的片段亦同                         |
| `villagePiecesAreBlacklist` | 布林值                      | `true` | `true`：所列片段會被阻擋；`false`：只有所列片段會生成，且白名單只會移除原版自身的片段                                                                                                                     |
| `villagePlotsLeast`         | 整數                        | `0`    | 村莊至少接受的已建地塊數，計入房屋、農田與資源包地塊，但不計道路、火把或水井。佈局小於此數的村莊會重新生長幾次，並取最大的佈局。`0` 保持原版行為                                                          |
| `villagePlotsBackRow`       | 布林值                      | `true` | `true`：村莊擴展完成後，第二輪會在每個正對著街道的地塊正後方安置一個地塊，朝向它，使用相同的抽取和相同的空間測試，這樣兩條街道之間街廓的內部會被蓋滿，而不是空著。`false`：兩條街道之間街廓的內部保持空著 |
| `villagePlotsMost`          | 整數                        | `0`    | 最多允許的數量；達到上限時村莊會直接停止生長，不再增加建築與道路。`0` 保持原版行為                                                                                                                        |
| `villageTieStreets`         | 布林值                      | `true` | `true`：無法把街道擴展到既有村莊的街區，會鋪設一條筆直的連接街道，通向與它對齊的最近的街道。`false`：這樣的街區會被拆回                                                                                   |
| `villageCitySpacing`        | 整數，0 到 256              | `0`    | `terrainAdaptation` 為 `true` 時，`1` 會讓世界中的每個街區都成為城鎮，即連綿城市。在 1.12.2 上只有 `1` 會產生變化：`0` 與其他任何數字都維持由 `structureSpacing` 排定村莊                                 |
| `villageBlockSizes`         | `size=weight` 清單          | 無     | 城市中平行街道之間的街廓有多深，依廣場位置為每個街區擲定一次。留空則讓每個街廓都取資源包所附的最大地塊                                                                                                    |
| `villageLayout`             | 字串                        | 空     | 指定一張[城市配置地圖](07-generating-the-world.md#城市配置地圖)或其加權清單，依繪製好的街道規劃來配置村莊，而不是讓它自行生長                                                                             |

村莊與其他所有結構一樣，使用相同的 `structure=value` 清單，名稱為 `villages`，因此 `structureSpacing`、`structureMinDistanceFromSpawn`、`structureBiomes` 與 `structureBiomesAreBlacklist` 都對它們有效。不是黑名單的 `structureBiomes` 清單，還會加入該結構自身清單中從未包含的任何已指名生態域，因此可以讓村莊出現在山地中，為此請以登錄名稱指定，因為只有登錄名稱才能新增。其間距有 9 的下限，因為原版會從中減去 8。`villagePieces` 屬於同一個群組，所以一個開關就涵蓋村莊位於何處以及用什麼建造的所有設定，而 `villages` 群組只涵蓋資源包加入的地塊。

`villageBlocks` 以 `original=replacement` 組合替換村莊所用的建築方塊：`minecraft:cobblestone=mypack:ruby_brick`。它在所有其他模組處理完之後才套用，因此資源包永遠優先，即使面對依生態域替換村莊材料的模組也是如此。兩側都接受單純的方塊名稱，或帶有狀態的名稱。道路則由 `villagePathBlock` 及其同類設定另行指定。

一組方塊之後可以附帶機率與條件，以逗號分隔的欄位寫出，此時它就是一條規則，而不是單純的替換。`minecraft:cobblestone=minecraft:mossy_cobblestone,20` 會讓村莊鋪設的圓石有五分之一風化；`minecraft:planks=minecraft:sandstone,100,under=minecraft:sand` 只會在房屋蓋在沙子上的地方更換地板。這一組之後的欄位可以任意順序給出，若某個項目包含無法辨識的欄位，則整筆被拒絕，而不是只套用一半。

| 欄位     | 值             | 預設  | 作用                                 |
| -------- | -------------- | ----- | ------------------------------------ |
| chance   | 整數，1 到 100 | `100` | 規則生效的機率，以百分比計           |
| `at=`    | 方塊名稱       | 無    | 僅當正在建造的位置上原本就有此方塊時 |
| `under=` | 方塊名稱       | 無    | 僅當此方塊正好位於該位置的正下方時   |

單純的組合在建築片段詢問遊戲該用什麼來建造時作答，因此會一次改變該方塊的所有牆面。規則則在方塊實際被放置的地方逐個位置判定，這正是機率與條件得以生效的原因，而且它看到的是即將被放置的方塊，也就是單純的組合處理過之後的結果。機率落在哪些位置，由世界種子碼與該位置本身算出，因此無論生成多少次，同一個世界總是風化同樣的方塊。

道路永遠不適用規則，因此坡度、橋梁與路口設計仍會讀取它們所鋪設的道路。範本地塊鋪設的是它自己的 `.nbt` 檔案，而不是依遊戲的方式建造，所以規則不會深入其中；其方塊完全由該檔案決定。不論 `terrainAdaptation` 是否開啟，單純的組合與規則都有效。

`villagePieces` 指定原版村莊建築片段，`house1`、`house2`、`house3`、`house4garden`、`church`、`woodhut`、`hall`、`field1` 與 `field2`，而 `villagePiecesAreBlacklist` 決定方向，因此你可以去掉原版的小麥田而保留房屋，也可以只列出你想要的片段。資源包地塊以其自身範本命名：可以寫完整名稱 `mypack:big_house`，也可以只寫 `big_house`，或者隨你喜好使用地塊自己的名稱。因此資源包可以附帶十個地塊，而世界範本可以去掉其中一個，不影響其餘九個。其他模組加入的片段亦同，包括 Tektopia 的房屋或 Recurrent Complex 的地塊：白名單只會移除原版自身的片段，所以列出你想要的原版片段不會悄悄刪掉別人的片段。若要去掉某個模組片段，請使用黑名單並寫出其名稱，例如 `tekhouse2` 之類。

`villagePlotsLeast` 與 `villagePlotsMost` 限定一座村莊建造多少個地塊，計入房屋、農田與資源包地塊，不計道路、火把或水井。佈局低於下限的村莊會以更大的規模重新生長，嘗試幾次後取最大的佈局，因此在局促的地形上仍可能達不到要求。達到上限時，村莊會直接停止生長：不再增加建築，也不再增加道路。任一端設為 `0`，該端就維持原版行為。

`villageTieStreets` 在未設定時預設為 `true`，它會為無法將街道延伸並接上現有村莊的街區鋪設連接街道：一條全寬的筆直街道，從該街區的某個街道末端通往與之對齊的最近現有街道，條件是該線路比道路寬度更長，不超過 112 列，不穿過任何建築片段，不緊鄰平行街道，不穿過隧道，並且平坦到足以行走。沒有它時，這樣的街區會被拆除，這使得建在崎嶇地面上的城市只剩下廣場和四條街道；有了它，街區就會併入並繼續生長。建在平地上的城市很少需要它，而它預設為 `true`，是為了讓要求大型城市的資源包能得到大型城市；若要讓建在崎嶇地面上的城市保持較小，可將其設為 `false`。

`villageBlockSizes` 以加權的 `size=weight` 項目設定城市中平行街道之間的街廓有多深：`32=3` 與 `64=1` 會讓四個街區中有三個採用 32 深的街廓，其餘採用 64。每個街區依其廣場位置擲定一次大小，因此同一個世界總是得到同樣的組合。其街道沿長度方向每隔兩個街廓加一個道路寬度就分出支路，因此 16 的街區是細密的網格，64 的街區則是粗疏的網格；兩條平行街道之間會保留相應數量的方塊，再加上相鄰街區的深度，所以 32 的街區緊鄰 64 的街區時，二者之間相隔 96。只有深度合適的地塊才會建在街區的街道旁，而在合適的地塊中，一個地塊的機率等於其權重乘以其寬度，因此深街廓偏向能填滿它們的建築，而 64 寬的地塊永遠不會面向 32 深的街廓。街道長度與廣場間距仍取決於資源包所附的最大地塊，這正是每個街區都能連通城市的原因。留空則讓每個街廓都依那個最大地塊的大小，且街道只在末端分支，與以前一樣。

`villageLayout` 指定一張[城市配置地圖](07-generating-the-world.md#城市配置地圖)，依繪製好的街道規劃來配置村莊，而不是讓它自行生長；留空則照常生長。加權清單如 `mypack:downtown=3,mypack:harbor` 會為每個村莊挑選一張地圖，沒有寫權重的項目權重為 1。挑選依村莊的位置與世界種子進行，因此同一個世界在同一地點永遠會得到同一張地圖。

#### 村莊道路

*村莊*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "villagePathBlock": "minecraft:stonebrick",
    "villagePathSupportBlock": "minecraft:gravel",
    "villagePathBridgeBlock": "minecraft:planks",
    "villagePathBridgeBarrierBlock": "minecraft:oak_fence",
    "villagePathBridgeBarrierHeight": 1,
    "villagePathBridgeSidewalkBlock": "minecraft:planks",
    "villagePathBridgeDrop": 3,
    "villagePathBridgeFrameBlock": "minecraft:stonebrick",
    "villagePathBridgeFrameTopBlock": "minecraft:stone_slab",
    "villagePathBridgeFrameHeight": 4,
    "villagePathBridgeFrameRun": 24,
    "villagePathBridgeFrameLeast": 24,
    "villagePathVergeBlock": "",
    "villagePathVergeWaterBlock": "minecraft:planks",
    "villagePathTunnelBlock": "minecraft:stonebrick",
    "villagePathTunnelDepth": 10,
    "villagePathTunnelLightBlock": "minecraft:sea_lantern",
    "villagePathTunnelLightRun": 8,
    "villageSewerBlock": "minecraft:stonebrick",
    "villageSewerDepth": 8,
    "villageSewerHeight": 3,
    "villageSewerWidth": 5,
    "villageSewerWaterBlock": "minecraft:water",
    "villageSewerWalkBlock": "minecraft:stonebrick:3",
    "villageSewerLightBlock": "minecraft:glowstone",
    "villageSewerLightRun": 8,
    "villageSewerLadderBlock": "minecraft:ladder",
    "villageSewerCoverBlock": "minecraft:iron_trapdoor",
    "villageSewerMossBlock": "minecraft:mossy_cobblestone",
    "villageSewerMossChance": 30,
    "villageSewerVineBlock": "minecraft:vine",
    "villageSewerVineChance": 20,
    "villageSewerWellEntrance": true,
    "villagePathCenterBlock": "minecraft:quartz_block",
    "villagePathCenterDash": 2,
    "villagePathLineBlock": "minecraft:stone_slab",
    "villagePathSidewalkBlock": "minecraft:stonebrick",
    "villagePathSidewalkWidth": 2,
    "villagePathExtraWidth": 1,
    "villagePathMinimumWidth": 0,
    "villagePathAlleyBlock": "minecraft:gravel",
    "villagePathAlleyChance": 25,
    "villagePathFlatRun": 6,
    "villagePathIntersects": ["mypack:crosswalk"],
    "villagePathPiers": ["railed", "pilings", "boardwalk"],
    "villagePathDeadEnds": ["barrier", "sidewalk"],
    "villagePathLampBlock": "minecraft:iron_bars",
    "villagePathLampHeight": 3,
    "villagePathLampTopBlock": "minecraft:skull:1{SkullType:3}",
    "villagePathLampSideBlock": "",
    "villagePathLampStructure": "",
    "villageWellStructure": ["mypack:plaza_spire=3", "mypack:fountain=1", "empty=1"],
    "villagePathPierCargo": ["minecraft:chest=3", "mypack:crate=2,3", "empty=4"],
    "villagePathPierLoot": "resourcedatapackloader:chests/pier_cargo"
  }
}
```

以下所有設定都只在 `terrainAdaptation` 為 `true` 時才有作用。它們預設全部為空或為零，此時原版的道路會維持原樣。

**混合方塊。** 部分方塊設定接受混合方案，而不只是單一方塊：以逗號分隔的多個方塊，每個方塊後面接一個空格與一個權重，例如 `"minecraft:stonebrick 3, minecraft:cobblestone 1"`。沒有權重的方塊算一份。每放置一個方塊，都會依世界種子碼與其位置從混合方案中擲定，因此同一個世界總是建出相同的圖案。接受混合方案的設定有 `villagePathVergeBlock`、`villagePathVergeWaterBlock`、`villagePathTunnelBlock`、`villagePathBridgeFrameBlock`、`villagePathBridgeFrameTopBlock`、`villageRailTunnelBlock`、`villageRailDeckBlock`、`villageRailSupportBlock`、`villageRailBarrierBlock`、`villageRailBridgeFrameBlock`、`villageRailBridgeFrameTopBlock`、`villageSubwayTunnelBlock`、`villageSubwayPlatformBlock`、`villageSubwayRailingBlock`、`villageSubwayBenchEndBlock` 和 `villageSewerMossBlock`。其他所有方塊設定都一律使用混合方案中的第一個方塊。

| 設定                         | 類型               | 預設                | 作用                                                                                                                                                                                                                                                                                                                                                                                                                         |
| ---------------------------- | ------------------ | ------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villagePathBlock`           | 方塊               | 空                  | 路面。留空則沿用該生態域會使用的方塊：沙地上用砂岩，惡地上用硬化黏土，泥土上用草徑                                                                                                                                                                                                                                                                                                                                           |
| `villagePathVergeBlock`      | 方塊               | 空                  | 村莊必須造地時，道路兩側以及地塊底下所填入的方塊。留空則順應地形，鋪上該生態域自身的填充方塊，並在原本會是泥土的地方於頂部鋪上草                                                                                                                                                                                                                                                                                             |
| `villagePathVergeWaterBlock` | 方塊               | `minecraft:planks`  | 該填充物位於水面上方時會變成什麼，這樣延伸到湖面上的路側就不會是一根泥土柱。它也用來裝飾留在水面上的石質門階                                                                                                                                                                                                                                                                                                                 |
| `villagePathCenterBlock`     | 方塊               | 空                  | 道路正中的中心線。留空則不畫                                                                                                                                                                                                                                                                                                                                                                                                 |
| `villagePathCenterDash`      | 數字               | `0`                 | 讓該線呈虛線：N 格線，接著 1 格路面。以世界座標為基準，因此一個道路片段的虛線會延續到下一個片段。`0` 保持實線                                                                                                                                                                                                                                                                                                                |
| `villagePathLineBlock`       | 方塊               | 空                  | 道路與人行道之間的邊線。留空則不畫                                                                                                                                                                                                                                                                                                                                                                                           |
| `villagePathSidewalkBlock`   | 方塊               | 空                  | 人行道，鋪在邊線之外，與路面齊平。留空則不鋪                                                                                                                                                                                                                                                                                                                                                                                 |
| `villagePathSidewalkWidth`   | 數字               | `2`                 | 設定 `villagePathSidewalkBlock` 之後，每條人行道的寬度                                                                                                                                                                                                                                                                                                                                                                       |
| `villagePathExtraWidth`      | 數字               | `0`                 | 在原版的 3 格之外，每側額外增加的道路格數。它會加寬道路片段本身，因此房屋會離寬闊的街道更遠                                                                                                                                                                                                                                                                                                                                  |
| `villagePathMinimumWidth`    | 數字               | `0`                 | 值得鋪設的最窄道路。無法容納完整裝飾的路段會降為光禿禿的 3 格寬小巷；窄於此寬度則完全不鋪，村莊會繞開它進行佈局。`0` 表示從不拒絕                                                                                                                                                                                                                                                                                            |
| `villagePathAlleyBlock`      | 方塊               | 空                  | 小巷的路面，小巷是太窄而無法容納線條與人行道的道路。小巷穿行於與其相交的街道的人行道之間，自身不帶人行道，且在小巷與街道相接處不畫行人穿越道。留空則以道路方塊鋪設小巷                                                                                                                                                                                                                                                       |
| `villagePathAlleyChance`     | 數字               | `0`                 | 一條道路被鋪成小巷而不是拓寬為完整街道的機率（百分比）。`0` 表示只在放不下完整街道的地方鋪小巷，實際上只會出現在擁擠的第一個街區。調高它會改變鋪設哪些道路，進而重塑整張街道圖；設為 50 時實測多出了七個分岔路口，因此調高後請檢查結果                                                                                                                                                                                       |
| `villagePathFlatRun`         | 數字               | `6`                 | 一條道路在升降一格之前保持同一高度的格數。以世界座標為基準，因此相鄰片段彼此一致。`0` 表示每格都升降，就像原版的坡道那樣                                                                                                                                                                                                                                                                                                     |
| `villagePathIntersects`      | 清單               | 無                  | 畫在路口上的設計，以資源包 `<namespace>/pathintersects/` 中的登錄鍵命名。只寫一項則所有路口畫得一樣；寫多項則依權重為每個路口挑選一項                                                                                                                                                                                                                                                                                        |
| `villagePathDeadEnds`        | 清單               | 無                  | 一條沒有長出迴轉圓環的斷頭路要如何封口，選項見下方。只寫一項則所有斷頭路封口方式相同；寫多項則依世界種子碼為每個末端擲定一項。留空則斷頭路保持敞開                                                                                                                                                                                                                                                                           |
| `villagePathLampBlock`       | 方塊或帶資料的方塊 | `minecraft:fence`   | 沿路路燈柱所用的方塊，堆疊在路緣上。留空則不立路燈柱                                                                                                                                                                                                                                                                                                                                                                         |
| `villagePathLampHeight`      | 數字               | `3`                 | 燈柱在燈頭之前有幾格高                                                                                                                                                                                                                                                                                                                                                                                                       |
| `villagePathLampTopBlock`    | 方塊或帶資料的方塊 | `minecraft:wool:15` | 燈柱頂端的燈頭。留空則保持光禿                                                                                                                                                                                                                                                                                                                                                                                               |
| `villagePathLampSideBlock`   | 方塊或帶資料的方塊 | `minecraft:torch`   | 掛在燈頭兩側、朝外的光源。留空則不掛                                                                                                                                                                                                                                                                                                                                                                                         |
| `villagePathLampStructure`   | 文字               | 空                  | 整盞燈改用結構檔案放置，取代堆疊三個燈方塊，寫成 `mypack:street_lamp`，並從該資源包的 `structures` 資料夾讀取。它以燈的位置為中心，最底層位於路緣上，其放置的方塊會被固定，不會被其他內容覆寫。留空則堆疊方塊                                                                                                                                                                                                                |
| `villageWellStructure`       | 清單               | 無                  | 作為廣場中心裝飾放置的結構檔案，取代水井，寫成加權的 `name=weight` 項目，如 `mypack:plaza_spire=3`，從該資源包的 `structures` 資料夾讀取，並依每口井的位置擲定一次，因此同一口井總是得到同一個結構。`empty=weight` 項目表示保留水井所占的份額。所選結構以水井 6×6 的佔地為中心，最底層位於廣場地面上，其下方的地面會被鋪平，並且它放置的方塊會被固定，使廣場裝飾不會動到它們。較寬的結構會向廣場環帶擴展。沒有項目則建造水井 |

道路由中間向外裝飾：先是中心線，接著是路面，再是邊線，最後是人行道。放不下的寬度會退而求其次，而不是溢出，因此狹窄的路段會先悄悄失去人行道，然後才失去路面。

`villagePathBlock` 及其同類設定優先於 `villageBlocks`。被指定的道路方塊會原樣使用，而對應表只會改動道路本來會自行選擇的內容。把它們留空，由對應表決定，資源包就能藉此保留與生態域相符的路面，同時又為其重新上色。

**燈方塊帶有資料。** 三個燈方塊接受單純的名稱、帶中繼資料的名稱，或在大括號中帶方塊實體資料的名稱，例如 `minecraft:skull:1{SkullType:3}`。大括號中的內容會以 NBT 讀取，並在方塊放置之後套用到方塊實體上，其他模組的燈就是藉此保留它所需的設定。錯誤的 NBT 會被回報並忽略，而不會妨礙燈的建造。

**斷頭路。** 一條沒有長出迴轉圓環的斷頭路，會由 `villagePathDeadEnds` 封口，依世界種子碼為每個末端擲定一種樣式。未設定其方塊的樣式會退出擲定，因此在 `villagePathBridgeBarrierBlock` 指定方塊之前，`barrier` 不會封住任何東西，而小巷的末端永遠不會採用 `sidewalk`。

| 值         | 作用                                                              |
| ---------- | ----------------------------------------------------------------- |
| `sidewalk` | 以人行道方塊鋪滿末端那一列                                        |
| `barrier`  | 沿末端那一列立起護欄方塊，高度為 `villagePathBridgeBarrierHeight` |

**路口設計。** `villagePathIntersects` 指定資源包附帶的檔案，每個檔案都是一幅小圖，描繪兩條道路相交處要畫什麼，以單一字元組成的列來繪製，一個字元對應一個方塊。

`<namespace>/pathintersects/*.json`

檔案的路徑就是該設計的登錄鍵，`villagePathIntersects` 隨後用它來指定設計。

```json
{
  "name": "Crosswalk",
  "weight": 3,
  "legend": { "w": "minecraft:quartz_block", "y": "minecraft:wool@4" },
  "mouth": ["wwww", "....", "wwww"],
  "corner": ["yy.", "y..", "..."]
}
```

| 鍵       | 值                     | 預設     | 作用                                                                                                                                   |
| -------- | ---------------------- | -------- | -------------------------------------------------------------------------------------------------------------------------------------- |
| `name`   | 字串                   | 檔案名稱 | 日誌中使用的名稱                                                                                                                       |
| `weight` | 整數，1 以上           | `1`      | 列出多個設計時，該設計在路口中所占的份額                                                                                               |
| `legend` | 單一字元對應方塊的物件 | 無       | 各列中除下列角色字元之外還可使用的字元。已經是角色字元的字元會被拒絕，並記入一行日誌                                                   |
| `mouth`  | 字串清單               | 無       | 畫在每個入口上的列，位於相交道路之外。第一列最靠近路口，其餘的向外延伸。字元沿道路橫向排列，若某列比道路寬度短則重複                   |
| `corner` | 字串清單               | 無       | 畫在路口內部的列。第一列最靠近相交道路的邊緣，而在一列之中，第一個字元最靠近道路自身的邊緣，向內依序排列。圖案沒有涵蓋到的格子保持不變 |

有五個字元是角色而不是方塊，因此它們會跟隨道路已有的裝飾：`r` 是路面，`l` 是邊線，`s` 是人行道，`.` 讓方塊完全維持原樣，`c` 為保留字元，畫成路面。資源包從未設定其方塊的角色會退回為路面，而任何其他字元都會在 `legend` 中查找，同樣退回為路面。

路口採用哪個設計，由世界種子碼和路口自身的位置算出，因此同一個世界總是畫出相同的路口。設計只在三條或更多街道相交處繪製，即路口或水井廣場；兩條街道相交只會呈現為一個普通的彎角。

#### 村莊橋梁與碼頭

*村莊*

| 設定                             | 類型 | 預設                                       | 作用                                                                                                                                                                   |
| -------------------------------- | ---- | ------------------------------------------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villagePathSupportBlock`        | 方塊 | 空                                         | 地面為裸露岩石處的路面本身，以及水上道路底下的橋墩和橋腳。留空則沿用原版的礫石，沙漠村莊則用砂岩                                                                       |
| `villagePathBridgeBlock`         | 方塊 | 空                                         | 道路跨越水面所用的方塊。留空則沿用原版的木板                                                                                                                           |
| `villagePathBridgeBarrierBlock`  | 方塊 | 空                                         | 沿橋面兩側邊緣堆疊的護欄。留空則不建                                                                                                                                   |
| `villagePathBridgeBarrierHeight` | 數字 | `1`                                        | 這些護欄有幾格高                                                                                                                                                       |
| `villagePathBridgeSidewalkBlock` | 方塊 | 空                                         | 道路跨水處人行道的橋面鋪裝。留空則沿用一般人行道方塊過橋                                                                                                               |
| `villagePathBridgeDrop`          | 數字 | `0`                                        | 道路的坡度必須高出地面多少格，其下的落差才會架橋而不是填實。`0` 讓道路留在地面上：它們只在水上架橋，別處不架。`3` 是鐵路棧橋所遵循的規則。這會改變坡度，而不僅僅是裝飾 |
| `villagePathBridgeFrameBlock`    | 方塊 | 空                                         | 長橋上方的框架：橋面兩側各立一根柱子，頂部橫一根梁。每個框架都有一根橋墩一路通到橋面下的地面，且在它所在的那一列不會立路燈柱。留空則不建                               |
| `villagePathBridgeFrameTopBlock` | 方塊 | 空                                         | 該框架頂部的橫梁。留空則使用 `villagePathBridgeFrameBlock`                                                                                                             |
| `villagePathBridgeFrameHeight`   | 數字 | `4`                                        | 框架在橋面上方留出多少格淨空，橫梁位於其上一格                                                                                                                         |
| `villagePathBridgeFrameRun`      | 數字 | `24`                                       | 當橋長到足以容納多個框架時，相鄰框架相隔多少列                                                                                                                         |
| `villagePathBridgeFrameLeast`    | 數字 | `24`                                       | 能得到框架的最短橋段。更短的橋保持樸素                                                                                                                                 |
| `villagePathPiers`               | 清單 | 無                                         | 在水上終止的道路所用的碼頭樣式，選項見下方。架橋的末段會變成碼頭；寫多項則為每個碼頭擲定一種樣式。留空則這樣的橋仍是普通的橋                                           |
| `villagePathPierCargo`           | 清單 | 無                                         | 擺放在碼頭欄杆內側的貨物，寫成加權項目，選項見下方。每個碼頭每隔一列就在兩側各擲定一次該清單，因此權重決定碼頭顯得多擁擠。留空則碼頭上空無一物                         |
| `villagePathPierLoot`            | 文字 | `resourcedatapackloader:chests/pier_cargo` | 帶物品欄的貨物所填入的戰利品表，在第一次被開啟時擲定。留空則這類貨物是空的                                                                                             |

**平整的橋面。** 每座橋從頭到尾都位於同一高度，不論兩岸高低如何；兩側的道路會以坡道與之銜接。

**乾地落差。** 道路會把低窪處填實，只在水上架橋，除非 `villagePathBridgeDrop` 指定了高度：坡度高出地面超過該格數的那一列，會改為在橋腳上鋪設橋面，就像鐵路棧橋跨越溝壑那樣。它改變的是坡度而不是裝飾，因此啟用它所佈局的村莊，與未啟用的不一樣。

**橋上框架。** 一段至少有 `villagePathBridgeFrameLeast` 列的架橋路段，在 `villagePathBridgeFrameBlock` 指定了方塊之後，會在橋面上方設置框架：每側一根柱子，頂部一根橫梁，其下有 `villagePathBridgeFrameHeight` 格淨空。長橋上會立多個框架，相隔 `villagePathBridgeFrameRun` 列，並以該路段的中點為中心對稱分布，因此同一座橋總是帶著同樣的框架。另一條道路穿過該橋的那一列保持敞開，而碼頭完全不帶框架，突堤不算橋。

**碼頭。** 一條延伸到水面上並止於空處的道路，在 `villagePathPiers` 至少指定一種樣式之後，會成為碼頭，而不是通向虛無的橋。寫多項則依世界種子碼和碼頭的末端為每個碼頭擲定一種樣式，因此同一個世界總是建出相同的碼頭。不論樣式為何，每個碼頭都立在以支撐方塊製成的樁上，樁每隔四列打到橋面兩側邊緣下方的河床。橋面是橋方塊，欄杆和立柱是護欄方塊，樁是支撐方塊。

| 值          | 作用                                                         |
| ----------- | ------------------------------------------------------------ |
| `railed`    | 保留完整的橋面，樸素無線條也無人行道帶，並以護欄方塊封住遠端 |
| `pilings`   | 每隔四列把兩側的護欄改為立柱，立在同樣的支撐之上             |
| `boardwalk` | 把橋面收窄到道路的核心寬度                                   |

**碼頭貨物。** `villagePathPierCargo` 在碼頭上擺放貨物。每隔一列在兩側各擲定一次該清單，位置在欄杆內側一欄，這樣橋面中央留出可供行走的空地，從不擠占帶欄杆的末端列，也不會讓兩件貨物並排擺放，因為兩個相鄰的箱子會合併成一個大型箱子。只有一疊中的每個方塊都放得下時才會擺放，而在不同高度寫兩次同一個方塊，就是讓碼頭出現大小混雜的貨堆的辦法。

| 值                          | 作用                                   |
| --------------------------- | -------------------------------------- |
| `<block>=<weight>`          | 一個方塊及其所占位置的份額，擺放一格高 |
| `<block>=<weight>,<height>` | 同上，但堆疊指定的格數，範圍 1 到 8    |
| `empty=<weight>`            | 橋面上保持空著的份額                   |

帶有戰利品物品欄的方塊，包括箱子，會從 `villagePathPierLoot` 填入，在玩家第一次開啟時擲定，方式與原版箱子相同。內建的戰利品表是容易取得的海上打撈物。資源包可以在 `resourcedatapackloader` 命名空間下附帶自己的 `loot_tables/chests/pier_cargo.json` 來取代它，也可以指定自己的戰利品表。

#### 村莊隧道

*村莊*

| 設定                          | 類型 | 預設 | 作用                                                                                                                                                                                                                   |
| ----------------------------- | ---- | ---- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villagePathTunnelBlock`      | 方塊 | 空   | 道路穿過山丘時用來襯砌的方塊，而不是把山丘切開：鑿孔兩側的牆壁及其上方的頂板。留空則不鑿隧道，道路像以前一樣切開山丘                                                                                                   |
| `villagePathTunnelDepth`      | 數字 | `10` | 路面之上必須有多少地面，一段路才會被鑿穿而不是切開。埋得這麼深的隆起如果連續十二列或更多，就會維持水平並鑿穿，其較淺的引道則被切開；更短的土包像以前一樣被切開。只有在 `villagePathTunnelBlock` 指定了方塊之後才會計入 |
| `villagePathTunnelLightBlock` | 方塊 | 空   | 沿隧道頂板中心線嵌入的光源。留空則不設燈                                                                                                                                                                               |
| `villagePathTunnelLightRun`   | 數字 | `8`  | 這些燈之間相隔多少格。以世界座標為基準，因此一個道路片段的燈會延續到下一個片段；太短而碰不到這些位置的隧道，會在正中間點一盞燈                                                                                         |

**隧道。** 沒有隧道方塊時，遇到山丘的道路會爬上去，每列最多升一格，並且在短隆起上最深只切入兩格。一旦 `villagePathTunnelBlock` 指定了方塊，高出道路 `villagePathTunnelDepth` 或更多且至少持續十二列的隆起就會被鑿穿：道路在整個隆起處維持較高一側的高度，每一列只要其上有那麼多地面，就會被鑿出四格高的孔洞，牆壁和頂板使用襯砌方塊，而洞口之前較淺的幾列則作為引道被切開。遇到的是一面看不到另一側的山壁，而不是能望過去的山丘時，道路同樣不會爬升：它維持抵達時的高度並尋找山的另一側，最遠搜尋到該片段原本終點之外 98 列。若在這個範圍內找到，且其間的地面沒有其他片段，該片段就會被延長，從對側洞口出來，因此隧道總是能穿通。若找不到，道路就停在山腳，永不進入山中。整條街道一併穿行而過，車道、線條和人行道皆然，並由 `villagePathTunnelLightBlock` 每隔 `villagePathTunnelLightRun` 格從頂板照明，而路燈柱與路側裝飾則止於洞口。路口永遠不會被鑿穿，因此相交的街道總是在露天與這條路相接。道路將要鑿穿的路段旁不安置任何地塊，也沒有街道從中分出，因此房屋永遠不會面向隧道，也不會有路口切入隧道；找不到其他空間安置地塊的街區，會在那裡少鋪幾條街道。

#### 村莊下水道

*村莊*

| 設定                       | 類型     | 預設              | 作用                                                                                                                                                                                                                                                            |
| -------------------------- | -------- | ----------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villageSewerBlock`        | 方塊名稱 | 無                | 村莊街道與小巷底下的下水道所用的襯砌方塊：地板、兩側牆壁與頂板。留空則不挖下水道                                                                                                                                                                                |
| `villageSewerDepth`        | 數字     | `8`               | 下水道地板位於街道自身路面之下多深。下水道跟隨其所在的街道，因此上坡的街道底下是上坡的下水道                                                                                                                                                                    |
| `villageSewerHeight`       | 數字     | `3`               | 步道上方有幾格淨空                                                                                                                                                                                                                                              |
| `villageSewerWidth`        | 數字     | `5`               | 下水道橫向的寬度，含兩側的牆壁在內。偶數會被向上進位，讓水渠保持在正中                                                                                                                                                                                          |
| `villageSewerWaterBlock`   | 方塊名稱 | `minecraft:water` | 填滿中間水渠的方塊。留空則水渠是乾的                                                                                                                                                                                                                            |
| `villageSewerWalkBlock`    | 方塊名稱 | 無                | 水渠兩側步道的鋪面。留空則踩在襯砌方塊上                                                                                                                                                                                                                        |
| `villageSewerLightBlock`   | 方塊名稱 | 無                | 嵌入水渠上方頂板作為光源的方塊。留空則不設燈                                                                                                                                                                                                                    |
| `villageSewerLightRun`     | 數字     | `8`               | 這些燈之間相隔多少格。以世界座標為基準，因此一個道路片段的燈會延續到下一個片段                                                                                                                                                                                  |
| `villageSewerLadderBlock`  | 方塊名稱 | 無                | 用來攀爬人孔豎井的方塊，沿豎井從街道設置到下水道步道。留空則豎井保持敞開                                                                                                                                                                                        |
| `villageSewerCoverBlock`   | 方塊名稱 | 無                | 蓋住人孔的方塊，與路面齊平地嵌在東西向街道上，位於每條街道或小巷與它相接之處，以及該街道穿過下水道環路的廣場上。常見的選擇是木製地板門：鐵製的會接收紅石訊號，玩家無法徒手開啟，等於把下水道對他們封閉。留空則井口保持敞開                                      |
| `villageSewerMossBlock`    | 方塊名稱 | 無                | 零星混入襯砌的第二種方塊，例如在普通石頭中混入長苔的石頭。留空則整條下水道只用一種方塊襯砌                                                                                                                                                                      |
| `villageSewerMossChance`   | 0 到 100 | `25`              | 襯砌方塊中有百分之幾會變成第二種方塊。依方塊位置從世界種子碼擲定，因此同一條下水道總是呈現相同的樣子                                                                                                                                                            |
| `villageSewerVineBlock`    | 方塊名稱 | 無                | 零星掛在下水道牆壁內側的方塊，例如藤蔓。它會攀附其所靠的那面牆。留空則什麼也不掛                                                                                                                                                                                |
| `villageSewerVineChance`   | 0 到 100 | `20`              | 牆邊的格子中有百分之幾帶有它。依方塊位置從世界種子碼擲定，因此同一條下水道總是掛著相同的東西                                                                                                                                                                    |
| `villageSewerWellEntrance` | 布林值   | `true`            | `true`：在水井周圍的廣場環下方建一圈下水道環路，每條街道的下水道都穿過它，並在東西向街道穿過環路的每一側，於廣場上各設一個檢修孔通向環路，這樣各條下水道便成為一個相連的系統，並在城鎮中心有一個入口。`false`：每條街道的下水道止於水井處，廣場上沒有下去的通道 |

**下水道。** 指定 `villageSewerBlock` 後，會在每條街道與小巷底下、該街道自身路面之下 `villageSewerDepth` 格處挖一條下水道。它不是自成一體的網路：它跟隨道路，因此街道通往哪裡，下水道就通往哪裡，街道轉彎它也轉彎，街道爬升它也爬升，兩條下水道會在十字路口底下相遇，因為其上方的街道相遇；街道或小巷止於另一條道路處，它的下水道會繼續穿到那條路底下與另一條相接。迴轉圓環的圓端和架在橋上的那一列都不帶下水道。其剖面是一層襯砌的地板，中間是一條填入 `villageSewerWaterBlock` 的水渠，兩側是鋪有 `villageSewerWalkBlock` 的步道，上方有 `villageSewerHeight` 格淨空和一層襯砌的頂板，橫向寬 `villageSewerWidth`，含兩側的牆壁。`villageSewerLightBlock` 每隔 `villageSewerLightRun` 格在水渠上方的頂板中嵌入一盞燈。下水道升高時絕不會高到干擾其上方的街道，而道路與世界底部之間沒有空間的路段會被略過，而不是硬擠進去。

#### 村莊鐵路

*村莊*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "villageRailLines": 1,
    "villageRailSpacing": 48,
    "villageRailDirection": "ew",
    "villageRailWidth": 3,
    "villageRailBlock": "minecraft:rail",
    "villageRailTrackSeat": "auto",
    "villageRailBedBlock": "minecraft:gravel",
    "villageRailTieBlock": "minecraft:planks:1",
    "villageRailTieRun": 2,
    "villageRailTracks": 2,
    "villageRailTrackGap": 2,
    "villageRailShoulderBlock": "minecraft:gravel",
    "villageRailShoulderWidth": 1,
    "villageRailPowerBlock": "minecraft:golden_rail",
    "villageRailPowerBase": "minecraft:redstone_block",
    "villageRailTunnelLightBlock": "minecraft:glowstone",
    "villageRailTunnelLightRun": 8,
    "villageRailPowerRun": 16,
    "villageRailSupportBlock": "minecraft:log",
    "villageRailDeckBlock": "minecraft:planks",
    "villageRailBarrierBlock": "minecraft:oak_fence",
    "villageRailBridgeFrameBlock": "minecraft:stonebrick",
    "villageRailBridgeFrameTopBlock": "minecraft:stone_slab",
    "villageRailBridgeFrameHeight": 4,
    "villageRailBridgeFrameRun": 24,
    "villageRailBridgeFrameLeast": 24,
    "villageRailTunnelBlock": "minecraft:stonebrick",
    "villageRailTunnelDepth": 6,
    "villageRailClimb": 8,
    "villageRailTail": 48,
    "villageSubwayLines": 0,
    "villageSubwayDepth": 24,
    "villageSubwaySpacing": 64,
    "villageSubwayDirection": "any",
    "villageSubwayWidth": 5,
    "villageSubwayBlock": "",
    "villageSubwayTrackSeat": "auto",
    "villageSubwayBedBlock": "minecraft:gravel",
    "villageSubwayTieBlock": "minecraft:planks:1",
    "villageSubwayTieRun": 2,
    "villageSubwayTracks": 2,
    "villageSubwayTrackGap": 2,
    "villageSubwayShoulderBlock": "",
    "villageSubwayShoulderWidth": 1,
    "villageSubwayPowerBlock": "",
    "villageSubwayPowerBase": "minecraft:redstone_block",
    "villageSubwayPowerRun": 16,
    "villageSubwayTunnelBlock": "minecraft:stonebrick",
    "villageSubwayTunnelLightBlock": "minecraft:glowstone",
    "villageSubwayTunnelLightRun": 8,
    "villageSubwayClimb": 8,
    "villageSubwayTail": 48,
    "villageSubwayStationLength": 16,
    "villageSubwayStationRun": 0,
    "villageSubwayPlatformWidth": 3,
    "villageSubwayPlatformBlock": "minecraft:stonebrick:1",
    "villageSubwayStation": "mypack:subway_station",
    "villageSubwayStationFoot": 4,
    "villageSubwayStationRepeat": 12,
    "villageSubwayRailingBlock": "minecraft:iron_bars",
    "villageSubwayBenchBlock": "minecraft:oak_stairs",
    "villageSubwayBenchEndBlock": "minecraft:log",
    "villageSubwayBenchLength": 5,
    "villageSubwaySurfaces": 25
  }
}
```

鐵路線是一段筆直的軌道，沿單一軸線橫貫整個村莊，並在兩端越過最後一個片段繼續延伸。它在第一條街道之前鋪設，因此城鎮會圍繞它生長：線路上不會有房屋，街道只能筆直穿過它，也沒有任何東西從它分出。和道路一樣，它需要 `terrainAdaptation`。`villageRailLines` 預設為 `0`，即不鋪設，村莊維持原樣。

| 設定                             | 類型                 | 預設   | 作用                                                                                                                                                                                                                            |
| -------------------------------- | -------------------- | ------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villageRailLines`               | 數字                 | `0`    | 每座村莊有多少條線路穿過。`0` 表示不鋪                                                                                                                                                                                          |
| `villageRailSpacing`             | 數字                 | `48`   | 同一座村莊中，一條線路的路基與下一條之間至少相隔多少格空地。`1` 讓它們僅隔一格，資源包就是這樣建出平行線路的車場的                                                                                                              |
| `villageRailDirection`           | 文字                 | `any`  | 線路的走向：`ew` 為東西向，`ns` 為南北向，`any` 為每座村莊隨機擲定。`e`、`w`、`n` 和 `s` 的含義與之相同                                                                                                                         |
| `villageRailWidth`               | 數字                 | `3`    | 路基的最小寬度。`3` 在正中承載一條軌道，`5` 承載兩條；要求的軌道數超出該寬度所能容納時，路基會加寬以容納它們                                                                                                                    |
| `villageRailTracks`              | 數字                 | `0`    | 同一個路基承載多少條軌道，並排鋪設，彼此相隔 `villageRailTrackGap`。**路基會加寬以容納全部軌道**，所以三條軌道共用一個路基，而不會變成三條線路。`0` 表示寬度不足五格的路基鋪一條軌道，更寬的鋪兩條                              |
| `villageRailTrackGap`            | 數字                 | `2`    | 路基上的軌道彼此相隔多少格，以中心到中心計。允許的最小值 `2` 會在它們之間留一格路基，這樣可以避免它們像相鄰的鐵軌那樣互相彎向對方                                                                                               |
| `villageRailBlock`               | 方塊                 | 空     | 軌道。留空則鋪設原版鐵軌，礦車可在其上行駛；任何其他方塊都會原樣鋪設                                                                                                                                                            |
| `villageRailTrackSeat`           | `auto`、`on` 或 `in` | `auto` | 軌道的位置。`auto` 把鐵軌方塊放在路基上，而把任何其他方塊與路基表面齊平地嵌入；`on` 一律鋪在路基上；`in` 一律嵌入路基。資源包若要用鐵塊或半磚做出鐵軌的樣子，而不是礦車鐵軌，就把軌道嵌入路基，這樣平交道會與路面齊平地穿過路面 |
| `villageRailBedBlock`            | 方塊                 | 空     | 軌道底下的路基。留空則鋪礫石                                                                                                                                                                                                    |
| `villageRailTieBlock`            | 方塊                 | 空     | 每隔 `villageRailTieRun` 列橫鋪在路基上的枕木。留空則鋪木板                                                                                                                                                                     |
| `villageRailTieRun`              | 數字                 | `2`    | 枕木相隔多少列                                                                                                                                                                                                                  |
| `villageRailShoulderBlock`       | 方塊                 | 空     | 裝飾路基最外側的幾欄，是軌道旁的維護小路，相當於鐵路版的道路人行道。留空則不鋪                                                                                                                                                  |
| `villageRailShoulderWidth`       | 數字                 | `1`    | 該路肩每側有幾欄寬，加在 `villageRailWidth` 之外                                                                                                                                                                                |
| `villageRailPowerBlock`          | 方塊                 | 空     | 每隔 `villageRailPowerRun` 列嵌入線路的動力軌道。留空則使用原版動力鐵軌；不是鐵軌的方塊則直接鋪在那裡                                                                                                                           |
| `villageRailPowerBase`           | 方塊                 | 空     | 動力軌道底下用來供能的方塊。留空則使用紅石方塊                                                                                                                                                                                  |
| `villageRailPowerRun`            | 數字                 | `0`    | 每隔這麼多列，在原版鐵軌軌道中嵌入一根位於紅石方塊上的動力鐵軌，讓礦車持續行駛。`0` 表示不設動力軌道，且任何非原版鐵軌的軌道都會忽略它                                                                                          |
| `villageRailSupportBlock`        | 方塊                 | 空     | 棧橋底下的立柱。留空則使用原木                                                                                                                                                                                                  |
| `villageRailDeckBlock`           | 方塊                 | 空     | 棧橋承載路基的橋面。留空則使用木板                                                                                                                                                                                              |
| `villageRailBarrierBlock`        | 方塊                 | 空     | 沿棧橋橋面兩側邊緣的護欄。留空則不立                                                                                                                                                                                            |
| `villageRailBridgeFrameBlock`    | 方塊                 | 空     | 長棧橋上方的框架：橋面兩側各立一根柱子，頂部橫一根梁。每個帶框架的列，其支撐柱也一路通到路基。留空則不建                                                                                                                        |
| `villageRailBridgeFrameTopBlock` | 方塊                 | 空     | 該框架頂部的橫梁。留空則使用 `villageRailBridgeFrameBlock`                                                                                                                                                                      |
| `villageRailBridgeFrameHeight`   | 數字                 | `4`    | 框架在橋面上方留出多少格淨空，橫梁位於其上一格                                                                                                                                                                                  |
| `villageRailBridgeFrameRun`      | 數字                 | `24`   | 當棧橋長到足以容納多個框架時，相鄰框架相隔多少列                                                                                                                                                                                |
| `villageRailBridgeFrameLeast`    | 數字                 | `24`   | 能得到框架的最短棧橋。更短的棧橋保持樸素                                                                                                                                                                                        |
| `villageRailTunnelBlock`         | 方塊                 | 空     | 線路穿過山丘時襯砌牆壁與頂板的方塊。留空則不鑿隧道，所有山丘都被切開                                                                                                                                                            |
| `villageRailTunnelDepth`         | 數字                 | `6`    | 路基之上必須有多少地面，一段路才會被鑿穿而不是切開。需要 `villageRailTunnelBlock`                                                                                                                                               |
| `villageRailTunnelLightBlock`    | 方塊                 | 空     | 沿鐵路隧道頂板中心線嵌入的光源。留空則不設燈                                                                                                                                                                                    |
| `villageRailTunnelLightRun`      | 數字                 | `8`    | 這些隧道燈之間相隔多少格，以世界座標為基準，使各片段彼此一致                                                                                                                                                                    |
| `villageRailClimb`               | 數字                 | `8`    | 線路每升降一格，要先水平延伸多少列。`1` 表示與道路一樣陡                                                                                                                                                                        |
| `villageRailTail`                | 數字                 | `48`   | 線路在兩端越過村莊最後一個片段後繼續延伸多遠                                                                                                                                                                                    |

**線路走向。** 各線路平行，沿 `villageRailDirection` 指定的軸線延伸，並依次從水井廣場向外隔開，先一側再另一側，每條線路的路基與下一條的路基之間至少保留 `villageRailSpacing` 格地面。線路絕不穿過廣場或地塊：它在第一條街道之前鋪設，因此村莊的每條街道與每棟房屋都圍繞它安置，待村莊佈局完成後，它會被修剪為已生長的村莊加上兩端各 `villageRailTail` 的長度。

**坡度。** 鐵路不像道路那樣爬升。它的路基跟隨經過長距離平滑後的地面，最多每隔 `villageRailClimb` 列變化一格高度。地面下陷超過三格的地方，線路改走棧橋，在每四列一根的 `villageRailSupportBlock` 立柱上鋪 `villageRailDeckBlock`，不論是跨水還是跨溝壑都一樣。地面升高的地方，線路會被切開，或者在路基之上的地面達到 `villageRailTunnelDepth` 深且持續十二列或更多時，以 `villageRailTunnelBlock` 鑿穿。整條線路沿線在路基之上保留四格淨空。棧橋從頭到尾位於同一高度，其兩側的路基以坡道與該高度銜接；當維持棧橋水平與爬升速率互相衝突時，以水平為準，其旁的坡道可能比 `villageRailClimb` 所說的更早升降。一段至少有 `villageRailBridgeFrameLeast` 列的棧橋，在 `villageRailBridgeFrameBlock` 指定了方塊之後會設置橋上框架，相隔 `villageRailBridgeFrameRun` 列，並以棧橋中點為中心對稱分布，每個帶框架的列，其支撐柱也隨之一路通到路基。道路穿過線路的那一列保持敞開。

**交叉口。** 街道筆直地穿過線路，並在路基兩側各延伸出七格或更多。將止於線路上或這七格之內的街道，在坡度允許時會繼續穿越過去，否則就在距路基七格處停下；將起始於線路上或沿著線路延伸的街道則被拒絕。在交叉口，是街道遷就線路的坡度，而不是反過來，並在兩側以其自身可行走的坡度以坡道升降到該高度。路面保持原樣，軌道在其上高出一格穿過，因此礦車可以穿過道路，村民也可以穿過軌道。鑿穿山丘的線路根本不會被穿越：街道從隧道上方經過。

**門階。** 在 `terrainAdaptation` 為 `true` 時，村莊建築不會在自身範圍之外放置樓梯方塊：原版在門前放置的門階樓梯會被省去，因為道路臨街面和地塊前的鋪面自會把地面延伸到門口。

**軌道。** `villageRailBlock` 為空時，軌道是沿線路方向轉向的原版鐵軌，而 `villageRailPowerRun` 每隔若干列就在紅石方塊上設一根動力鐵軌，讓礦車能行駛整條線路。資源包若想用鐵塊、鐵柵欄或其他任何東西，只需指定它們，線路就會原樣以該方塊來裝飾。

#### 村莊地鐵

*村莊*

| 設定                            | 類型 | 預設   | 作用                                                                                                                                     |
| ------------------------------- | ---- | ------ | ---------------------------------------------------------------------------------------------------------------------------------------- |
| `villageSubwayLines`            | 數字 | `0`    | 一座村莊挖多少條地下鐵路線。0 表示不挖，也不進行任何擲定，因此村莊的佈局與沒有地鐵時完全相同                                             |
| `villageSubwayDepth`            | 數字 | `24`   | 路基位於地表之下多深。線路的坡度依據其上方的地面來定，因此它在該深度跟隨地勢起伏，而不是水平延伸                                         |
| `villageSubwaySpacing`          | 數字 | `64`   | 一座村莊的各條地鐵線路彼此保持多遠的間距                                                                                                 |
| `villageSubwayDirection`        | 字串 | `any`  | 地鐵線路的走向：`ew` 為東西向，`ns` 為南北向，或 `any` 為每座村莊隨機擲定                                                                |
| `villageSubwayWidth`            | 數字 | `3`    | 路基有多寬，不含路肩                                                                                                                     |
| `villageSubwayTracks`           | 數字 | `0`    | 路基承載多少條平行軌道。0 表示寬度允許多少就鋪多少                                                                                       |
| `villageSubwayTrackGap`         | 數字 | `2`    | 平行軌道彼此相隔多遠                                                                                                                     |
| `villageSubwayBlock`            | 方塊 | 空     | 軌道方塊。留空則鋪設原版鐵軌                                                                                                             |
| `villageSubwayTrackSeat`        | 字串 | `auto` | 軌道是放在路基上、嵌入路基，還是以 `auto` 讓方塊自行決定                                                                                 |
| `villageSubwayBedBlock`         | 方塊 | 空     | 構成路基的方塊。留空則使用礫石                                                                                                           |
| `villageSubwayTieBlock`         | 方塊 | 空     | 橫鋪在路基上作為枕木的方塊。留空則使用木板                                                                                               |
| `villageSubwayTieRun`           | 數字 | `2`    | 枕木相隔多少格                                                                                                                           |
| `villageSubwayShoulderBlock`    | 方塊 | 空     | 路基兩側的方塊。留空則不設路肩                                                                                                           |
| `villageSubwayShoulderWidth`    | 數字 | `1`    | 該路肩有多寬                                                                                                                             |
| `villageSubwayPowerBlock`       | 方塊 | 空     | 動力軌道方塊。留空則使用原版動力鐵軌                                                                                                     |
| `villageSubwayPowerBase`        | 方塊 | 空     | 設在動力軌道底下用來驅動它的方塊。留空則使用紅石方塊                                                                                     |
| `villageSubwayPowerRun`         | 數字 | `0`    | 動力軌道相隔多少格。0 表示不設置                                                                                                         |
| `villageSubwayTunnelBlock`      | 方塊 | 空     | 襯砌鑿孔的方塊：兩側的牆壁及其上方的頂板。留空則鑿孔及其車站都不加襯砌                                                                   |
| `villageSubwayTunnelLightBlock` | 方塊 | 空     | 嵌入隧道頂板作為光源的方塊。留空則不設燈                                                                                                 |
| `villageSubwayTunnelLightRun`   | 數字 | `8`    | 這些燈之間相隔多少格，以世界座標為基準，使各片段彼此一致                                                                                 |
| `villageSubwayClimb`            | 數字 | `8`    | 一條線路要延伸多少格，才可以升降一格                                                                                                     |
| `villageSubwayTail`             | 數字 | `48`   | 線路在越過村莊自身的片段之後，延伸多遠才停止                                                                                             |
| `villageSubwaySurfaces`         | 數字 | `25`   | 一條地鐵線路在一端爬升到地表，並從那裡作為普通鐵路繼續延伸的機率（百分比），身後是隧道，前方是露天軌道。`0` 讓每條地鐵在全長上都埋在地下 |

**爬出地面。** `villageSubwaySurfaces` 是一條線路不再從頭到尾埋在地下，而是在一端爬升到地表，並從那裡作為普通鐵路繼續延伸的機率（百分比），身後是隧道，前方是露天軌道。爬升遵循 `villageSubwayClimb`，即每經過那麼多列升一格，因此深度為 `villageSubwayDepth` 的線路，僅坡道就要花去深度乘以爬升率那麼多列，並且在其後還需要相當長的一段距離才名副其實；兩者都沒有空間的線路就只會留在地下。在帶有車站的短線路上，調高 `villageSubwayClimb` 才能為兩者騰出空間。

#### 地鐵站

*村莊*

| 設定                         | 類型 | 預設                   | 作用                                                                                                                                                                                                                                                                                                   |
| ---------------------------- | ---- | ---------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `villageSubwayStationLength` | 數字 | `0`                    | 車站大廳有多少格長，以線路最靠近水井的那一列為中心。0 表示完全不建車站                                                                                                                                                                                                                                 |
| `villageSubwayStationRun`    | 數字 | `0`                    | 沿線路在水井處的車站之後，其餘車站相隔多少格。每個車站都會沿線稍微滑動，尋找能容納它的地面，找不到的地方就不建。0 表示只建那一個                                                                                                                                                                       |
| `villageSubwayStationRepeat` | 數字 | `12`                   | 車站建築中有多少層重複，使一份建築適用於任何深度：豎井以這一段的整份副本增長，而走廊吸收多出的部分。它必須是樓梯的整數圈，否則各段樓梯無法銜接。`0` 表示從不擴展建築                                                                                                                                   |
| `villageSubwayStationFoot`   | 數字 | `4`                    | 車站建築底部有多少層只鋪設一次，位於重複部分之前。地板和通向月台的門洞就在這裡                                                                                                                                                                                                                         |
| `villageSubwayPlatformWidth` | 數字 | `3`                    | 大廳在路基兩側各向外拓寬多遠以構成月台                                                                                                                                                                                                                                                                 |
| `villageSubwayPlatformBlock` | 方塊 | 空                     | 月台地板所用的方塊。留空則用隧道襯砌鋪地板                                                                                                                                                                                                                                                             |
| `villageSubwayStation`       | 文字 | 空                     | 每個車站所依據的結構檔案，寫成 `mypack:subway_station`，並從該資源包的 `structures` 資料夾讀取。其方塊依建造時的樣子鋪設，以海綿代表隧道襯砌，其空氣格會被挖空，因此地下所立的就是這份建築本身，而不是對它的描述。只有當此項指定了能載入的建築時，線路才會有車站：留空，或名稱無法載入，則完全不建車站 |
| `villageSubwayRailingBlock`  | 方塊 | `minecraft:iron_bars`  | 圍在車站樓梯頂部、與街道相通處的方塊，避免有人走進井裡。留空則樓梯頂部不設欄杆                                                                                                                                                                                                                         |
| `villageSubwayBenchBlock`    | 方塊 | `minecraft:oak_stairs` | 設在車站月台上以及樓梯頂部旁的長椅座位。樓梯方塊會被轉向背離線路，看起來就是長椅；任何方塊都可以。留空則不設長椅                                                                                                                                                                                       |
| `villageSubwayBenchEndBlock` | 方塊 | `minecraft:log`        | 車站長椅兩端的扶手。留空則座位兩端光禿                                                                                                                                                                                                                                                                 |
| `villageSubwayBenchLength`   | 數字 | `5`                    | 車站長椅有多長，含扶手在內。`0` 表示不設長椅                                                                                                                                                                                                                                                           |

**車站。** 設定了 `villageSubwayStationLength` 且 `villageSubwayStation` 指定了能載入的建築之後，地鐵線路會在最靠近水井之處得到一個車站，並沿線每隔 `villageSubwayStationRun` 格再有一個。其中每一個都會向兩側滑動幾格，尋找地面能容納的位置，避開已被占用的車站，附近找不到可行位置時就直接不建，因此線路上永遠不會有沒有出入口的大廳。大廳是向兩側各拓寬 `villageSubwayPlatformWidth` 的路基，地板鋪 `villageSubwayPlatformBlock`，牆壁和頂板採用隧道襯砌，並由隧道自身的 `villageSubwayTunnelLightBlock` 和 `villageSubwayTunnelLightRun` 照明。從月台出發，一條走廊通向一個樓梯井，樓梯井爬升到道路旁邊的街道上，絕不在道路底下，也絕不穿過水井廣場或房屋；爬升過長而無法直行時，走廊會先沿大廳折返。街道層的樓梯頂部圍著一圈 `villageSubwayRailingBlock` 欄杆，靠近的一端留作入口敞開，而月台上以及樓梯頂部旁各有一張長椅，座位為 `villageSubwayBenchBlock`，扶手為 `villageSubwayBenchEndBlock`，長度為 `villageSubwayBenchLength`。

**手工建造車站。** `villageSubwayStation` 指定每個車站所依據的結構檔案，沒有它就不建任何車站。資源包藉此附帶某人親手建造的造型，而不是靠設定描述出來的造型。在世界中把它建好，用任意方塊標記該結構，匯出，然後隨資源包一起放置：其方塊依建造時的樣子鋪設，以海綿代表隧道襯砌，其空氣格會被挖空。一份建築可適用於任何深度，因為它的中間部分會重複：`villageSubwayStationFoot` 層在底部只鋪設一次，包含地板和通向月台的門洞，然後把接下來的 `villageSubwayStationRepeat` 層整份堆疊上去，直到建築抵達街道。該段必須是樓梯的整數圈，否則兩份副本銜接處的各段樓梯無法對接。建築自帶通往街道的出口。

#### 鐵路連結

*村莊*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "villageRailLines": 1,
    "villageRailLinks": true,
    "villageRailLinkLeast": 128,
    "villageRailLinkMost": 1024,
    "villageRailLinkBridgeMost": 96,
    "villageRailLinkTunnelMost": 192,
    "villageRailLinkStation": "both",
    "villageRailLinkStationLength": 16,
    "villageRailLinkPlatformWidth": 3,
    "villageRailLinkPlatformBlock": "minecraft:stonebrick"
  }
}
```

鐵路連結把相鄰的村莊連成一個網路。村莊在村莊網格（`structureSpacing`）中每個單元格建立一座，而連結沿著兩個單元格之間的接縫鋪設：每座村莊的第一條線路越過其尾端繼續延伸成為支線，筆直地通向接縫，並與沿接縫鋪設的幹線成直角相接。幹線從一條支線延伸到另一條，絕不越過任何一端。它需要 `villageRailLines`，在沒有地面線路的資源包中則需要 `villageSubwayLines`，並且 `villageRailLinks` 預設為 `false`。

| 設定                           | 類型       | 預設    | 作用                                                                                                         |
| ------------------------------ | ---------- | ------- | ------------------------------------------------------------------------------------------------------------ |
| `villageRailLinks`             | true/false | `false` | `true`：連結第一條線路隔著接縫相對的相鄰村莊。`false`：相鄰村莊不以鐵路連結                                  |
| `villageRailLinkLeast`         | 數字       | `128`   | 所鋪連結的最短長度，支線加幹線再加支線，以格計                                                               |
| `villageRailLinkMost`          | 數字       | `1024`  | 所鋪連結的最長長度，支線加幹線再加支線，以格計                                                               |
| `villageRailLinkBridgeMost`    | 數字       | `96`    | 一條連結可能需要的最長橋梁。需要跨越更寬的水面或更深的落差的連結不會鋪設                                     |
| `villageRailLinkTunnelMost`    | 數字       | `192`   | 在 `villageRailTunnelBlock` 會鑿隧道的情況下，一條連結可能需要的最長隧道。需要鑿得更遠的連結不會鋪設         |
| `villageRailLinkStation`       | 文字       | `both`  | 每條支線在幹線之前的車站：`both` 在線路兩側各鋪一個月台，`one` 在駛向幹線的列車左側鋪一個月台，`none` 則不建 |
| `villageRailLinkStationLength` | 數字       | `16`    | 車站月台有多少列長。`0` 表示不建車站                                                                         |
| `villageRailLinkPlatformWidth` | 數字       | `3`     | 每個月台有多少格寬                                                                                           |
| `villageRailLinkPlatformBlock` | 方塊       | 空      | 建造月台所用的方塊。留空則使用石磚                                                                           |

**哪些村莊會連結。** 只有當兩座村莊位於相鄰的單元格中，它們的第一條線路沿著穿過其間接縫的軸線延伸，並且整條連結沿軌道從井到井測得的長度介於 `villageRailLinkLeast` 與 `villageRailLinkMost` 格之間時，兩座村莊才會連結。判定的每一部分都由種子碼和這兩座村莊的位置算出，因此無論先生成哪座村莊或區塊，結果都相同。無法完整建成的連結根本不會鋪設，絕不會只建一半：需要比設定所允許更長的橋或隧道、越過世界邊界、撞上林地府邸、讓兩座村莊比 `structureSeparation` 所允許的更近，或使交匯處太靠近單元格的角落，都屬於這種情況。幹線只會鋪向確實已建立的村莊：當 `structureMost` 之類的上限擋下了鄰村，或鄰村長得太小而無法保留時，幹線的兩半都不會建，越過該村莊自身尾端的支線也不會建。固定位置的村莊以同樣的方式連結，每個單元格一座；含有兩座固定村莊的單元格，兩者都不連結。其他村莊在生長時會避開連結的支線與幹線，就像它們彼此避讓那樣。

**坡度。** 支線與幹線都是鐵路線，其坡度、架橋、鑿隧道與交叉的處理與村莊線路完全相同，使用上文的 `villageRailClimb` 以及棧橋和隧道設定。支線與幹線相接處，兩者都保持水平，其旁的車站也是如此。

**交匯處。** 支線只與幹線靠近的那條軌道相接。該軌道在支線中線與之相遇處斷開，支線的左軌道向左彎入，右軌道向右彎入，而遠側的軌道筆直穿過。以兩條軌道、幹線在上方、支線從下方而來為例：

```
xxxxxxx
ooooooo
xxxxxxx
oooxooo
xxoxoxx
 xoxox
```

`x` 是路基，`o` 是軌道。當兩條支線會在相距幾格之內抵達時，第二座村莊的第一條線路會移過去與第一條對齊，兩者改在十字路口相接：每條支線只依上述方式併入各自靠近的軌道，幹線的兩條軌道都在支線中心處斷開，並且沒有任何鐵軌與另一條交叉：

```
 xoxox
xxoxoxx
oooxooo
xxxxxxx
oooxooo
xxoxoxx
 xoxox
```

單軌幹線沒有第二條軌道可以給另一條支線，因此支線會在單軌上迎頭相遇的連結不會鋪設。在單軌的情況下，支線的軌道向左彎入幹線軌道，而彎道之外的幹線軌道則止於其上。這些彎道的形狀是固定設定的，因此原版鐵軌只在繪製的交匯處轉彎，別處不會。

**車站。** 支線在交匯處之前的最後幾列是車站：由 `villageRailLinkPlatformBlock` 製成、與鐵軌齊平的月台，外側邊緣圍以 `villageSubwayRailingBlock` 欄杆，每個月台的中段設一張 `villageSubwayBenchBlock` 長椅。

**地鐵。** 在只有地鐵線路的資源包中，連結承載村莊的第一條地鐵線路。該線路從地下爬升向幹線，坡道長 `villageSubwayDepth` 乘以 `villageSubwayClimb` 列，並在地表抵達車站和交匯處；這類村莊只在一側連結，即連結較短的那一側，而幹線是依據 `villageRail` 設定建造的地面鐵路。當某條支線沒有空間容納該坡道及其車站時，幹線則改為下沉到地鐵：整條連結，包括支線和幹線，都留在 `villageSubwayDepth` 的地下，依據 `villageSubway` 設定建造，並在沒有車站的情況下於同樣的交匯處相接。

#### 村莊裝飾

*村莊*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "villageDecor": ["mypack:street_flowers=2", "mypack:street_tree=1", "empty=3"],
    "villageDecorSpacing": 3
  }
}
```

| 設定                  | 類型               | 預設 | 作用                                                                                                                                                 |
| --------------------- | ------------------ | ---- | ---------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villageDecor`        | `name=weight` 清單 | 無   | 沿村莊道路的路側散布本資源包自己的世界生成內容。名稱是世界生成登錄鍵，權重是該項目在各位置中所占的份額，而 `empty=weight` 是保持空白的位置所占的份額 |
| `villageDecorSpacing` | 整數，1 到 16      | `3`  | 沿村莊道路每一側的裝飾位置之間的間隔，單位為格。限制在 1 到 16 之間。比間距更寬的範本可能會擠到相鄰的範本                                            |

`villageDecor` 沿村莊道路的路側散布資源包自己的世界生成內容，這能避免村莊看起來只是幾棟房屋立在光禿禿的草地上。每個項目寫成 `name=weight`：名稱是世界生成登錄鍵，例如 `mypack:street_flowers`，權重是該項目在各位置中所占的份額。名稱 `empty` 表示保持空白的位置所占的份額，這一項最需要設對，因為沒有它的清單會填滿每個路側上的每個位置，村莊就會變成一座苗圃而不是一條街道。

道路每一側每隔 `villageDecorSpacing` 個方塊就是一個位置，預設是三個，依世界座標計數，因此間距會從一個道路片段延續到下一個片段。比間距更寬的範本可能會擠到相鄰的範本。位於村莊任何片段之內、道路本身之上、門前，或者地面不是立在堅實之物上的開闊空氣處的位置，都會被略過。每個位置上長出什麼，由世界種子碼和該位置本身算出，因此同一個世界總是以同樣的方式散布。

該名稱指向 `<namespace>/worldgen/*.json` 中一個普通的世界生成項目，因此 `decoration`、`tree` 或 `imprint` 都可以，且各自保留自己的方塊、大小和散布方式。這裡只用到該項目的形態：它的生態域、維度、高度和稀有度是它在整個世界中自行播撒的方式，而村莊並不參考它們，所以專為路側編寫的項目最好不要用於別處。路側是立在地面上的開闊空氣，因此這樣的項目需要把 `replace` 設為 `minecraft:air`；從未寫出 `replace` 的項目會被賦予通常的預設值 `minecraft:stone`，在這裡悄悄地什麼也不放。

在 `terrainAdaptation` 為 `true` 期間，一個位置上長出的任何東西都會被固定下來，免受村莊自身整理的影響，因此立在路側的樹不會在下一個區塊被裝飾時再被砍掉。`terrainAdaptation` 為 `false` 時，沒有整理需要抵禦，散布的效果相同。

#### 依生態域區分的村莊設定

*村莊*

**一個生態域可以有不同的建法。** `settings` 中的 `biomes` 物件為某個指定的生態域保存它自己的村莊設定，因此沙漠村莊可以鋪砂岩街道，而平原村莊鋪混凝土，二者無需成為不同的資源包。生態域可以用 id 指定，例如 `minecraft:desert`，也可以用 Forge 生態域類型指定，例如 `SANDY`、`SNOWY`、`MESA`、`JUNGLE` 等；精確的 id 先於類型被查看，因此可以為某一個生態域覆寫一條通用規則。某個區段中未提及的所有內容，都退回為其上方的一般設定。

```json
{
  "settings": {
    "villagePathBlock": "minecraft:concrete:15",
    "villageSubwayTunnelBlock": "minecraft:stonebrick",
    "biomes": {
      "SANDY": {
        "villagePathBlock": "minecraft:sandstone:2",
        "villageSubwayTunnelBlock": "minecraft:sandstone"
      },
      "minecraft:icy_plains": {
        "villageSubwayTunnelBlock": "minecraft:packed_ice"
      }
    }
  }
}
```

道路、橋梁、鐵路、地鐵、車站或下水道所接受的每個方塊設定都適用於此，並且加權混合語法在區段內部與在外部同樣有效。生態域是在建造每個片段時讀取的，而在地面生態域發生變化的地方，方塊會重新選取，因此跨出沙漠的道路或鐵路會在邊界處當場更換材料。世界載入時的一行日誌會說明資源包附帶了多少個區段並列出它們的名稱，開啟除錯後，每個生態域還會說明它採用了哪個區段，或者說明它沒有採用任何區段以及它本會對應哪個區段。

### Blast Plaster

*各群組的作用*

爆炸之後會發生什麼，由 `<namespace>/blastplaster/*.json` 決定。`default` 交由資源包決定；`global` 忽略資源包檔案，讓本模組自身的預設值覆蓋 Blast Plaster 的設定；`off` 則把控制權完全交還給 Blast Plaster 自己的設定。

### 結構

*各群組的作用*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "structureSpacing": ["temples=24", "monuments=40", "mineshafts=200"],
    "structureSeparation": ["monuments=12"],
    "structureMinDistanceFromSpawn": ["strongholds=1000"],
    "structureBiomes": ["temples=minecraft:desert,SANDY"],
    "structureBiomesAreBlacklist": false,
    "structureSpawns": ["temples=minecraft:witch:1:1:1", "monuments="],
    "structureSpawners": ["dungeons=minecraft:zombie,minecraft:husk"],
    "structureAt": ["villages=1000,-500"],
    "structureMost": ["villages=100"]
  }
}
```

| 設定                            | 類型                                       | 預設    | 作用                                                                                                                                                 |
| ------------------------------- | ------------------------------------------ | ------- | ---------------------------------------------------------------------------------------------------------------------------------------------------- |
| `structureSpacing`              | `structure=chunks` 清單                    | 原版    | 結構以多大間距排定。適用於神殿、海底神殿、林地府邸、終界城和要塞；對 `mineshafts` 而言，該數字表示每這麼多個區塊出現一個，因為原版就是這樣放置它們的 |
| `structureSeparation`           | `structure=chunks` 清單                    | 原版    | 同類結構之間最近允許多近。適用於海底神殿、林地府邸、終界城、要塞和村莊；對村莊而言，它是相鄰兩座村莊之間至少相隔的區塊數，不論網格本來允許多近       |
| `structureMinDistanceFromSpawn` | `structure=blocks` 清單                    | 原版    | 結構距離世界出生點多遠才開始生成                                                                                                                     |
| `structureBiomes`               | `structure=biome,biome` 清單               | 原版    | 結構在哪些生態域中生成，可用登錄名稱或生態域字典類型指定。適用於除終界城以外的所有結構，因為在此版本中終界只有一個生態域                             |
| `structureBiomesAreBlacklist`   | `structure=true` 或 `structure=false` 清單 | `false` | 每個結構的生態域清單的方向                                                                                                                           |
| `structureSpawns`               | `structure=entity:weight:least:most` 清單  | 原版    | 不論周圍生態域如何規定，結構都會生成的生物。只有神殿、海底神殿和地獄要塞設有這樣的清單；等號後留空一行會讓該結構不再生成任何自身的生物               |
| `structureSpawners`             | `structure=entity` 清單                    | 原版    | 原版結構內的生怪磚生成什麼，以逗號分隔則每個生怪磚隨機選一個。會放置生怪磚的有四種：地城、廢棄礦坑、地獄要塞和要塞                                   |
| `structureAt`                   | `structure=x,z` 清單                       | 無      | 把結構固定在精確的位置。參見[位於精確位置的結構](07-generating-the-world.md#位於精確位置的結構)                                                      |
| `structureMost`                 | `structure=count` 清單                     | 無      | 一個維度最多可容納多少個某種結構。只有村莊讀取它，且用 `structureAt` 固定的村莊不論如何都會建立                                                      |

可以依名稱關閉原版結構，並依維度分別設定。放置由四個寫成 `structure=value` 的清單控制，每行一條：`structureSpacing` 決定排定間距，`structureSeparation` 決定同類結構最近能多近，`structureMinDistanceFromSpawn` 決定從多遠開始出現，`structureBiomes` 與 `structureBiomesAreBlacklist` 決定允許出現在哪裡。

```
temples=24
monuments=40
mineshafts=200
```

```
temples=minecraft:desert,SANDY
monuments=minecraft:deep_ocean
```

並非每種結構都理解每項設定。間距適用於神殿、海底神殿、林地府邸、終界城和要塞；對 `mineshafts` 而言，該數字表示每這麼多個區塊出現一個，而非網格，因為原版就是這樣放置它們的。間隔適用於海底神殿、林地府邸、終界城、要塞和村莊；對村莊而言，它是相鄰兩座村莊之間至少相隔的區塊數，不論網格本來允許多近。`structureMost` 限制一個維度最多可容納多少個某種結構，例如 `villages=100`：一旦建立了這麼多座，不論網格會把下一座放在哪裡，都不再建立新的，而用 `structureAt` 固定的村莊則不論如何都會建立。只有村莊讀取它。生態域設定適用於除終界城以外的所有結構，因為在此版本中終界只有一個生態域，無從選擇。終界城仍然在網格內自行挑選位置：它們只會坐落在地表達到 y60 的外島上，所以提高間距能讓它們變稀疏，卻無法把一座終界城放到虛空之上。地獄要塞位於原版沒有公開的固定網格上，因此只有生態域清單和出生點距離清單對它們有效。村莊保留自己的 `villageSpacing`、`villageBiomes` 等設定。

`structureSpawns` 取代結構所生成的生物，不論周圍生態域如何規定，寫成 `structure=namespace:entity:weight:least:most`，以逗號分隔：

```
netherbridges=minecraft:blaze:10:2:3,minecraft:wither_skeleton:8:5:5
temples=minecraft:witch:1:1:1
monuments=
```

在此版本中，只有神殿、海底神殿和地獄要塞設有這樣的清單；村莊的村民由建築片段自身放置，而廢棄礦坑、要塞和終界城則改用生怪磚和已放置的生物。如上方 monuments 那一行，等號後留空，會讓該結構不再生成任何自身的生物。

`structureSpawners` 指定原版結構內的生怪磚生成什麼，寫成 `structure=namespace:entity`，以逗號分隔則每個生怪磚隨機選一個：

```
dungeons=minecraft:zombie,minecraft:husk
mineshafts=minecraft:cave_spider
netherbridges=minecraft:wither_skeleton
strongholds=minecraft:silverfish
```

有四種原版結構會放置生怪磚：地城房間、廢棄礦坑走廊、地獄要塞王座和要塞傳送門房間。每一種都單獨生效，所以其他模組放置的生怪磚不會被觸及。地城通常從各模組透過 Forge 加入的清單中挑選，因此在此處指定它們也會接管這一選擇。

間距決定結構在何處排定，所以在已存在的世界裡修改它，已有的結構保持原樣，新的結構則會放在另一套網格上。

### 生成

*各群組的作用*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "surfaceDayMonsterRate": 0.0,
    "surfaceNightMonsterRate": 1.0,
    "undergroundDayMonsterRate": 1.0,
    "undergroundNightMonsterRate": 1.0,
    "monsterCap": 40,
    "creatureCap": 10,
    "ambientCap": 15,
    "waterCreatureCap": 5,
    "monsterSpawnLight": 0,
    "skyAnimals": false,
    "threatItems": ["minecraft:diamond_sword=5,1", "minecraft:diamond=1,16,batch"],
    "threatLevels": [10, 25, 50],
    "threatMost": -1,
    "threatSpawnRate": 2.0,
    "threatNotice": 16.0,
    "threatSays": ["1=Something out there has taken notice of you.", "0=The world loses interest in you."]
  }
}
```

| 設定                          | 類型                    | 預設   | 作用                                                                                                                                                                 |
| ----------------------------- | ----------------------- | ------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `surfaceDayMonsterRate`       | 浮點數                  | `1.0`  | 白天地表敵對生物生成的倍率，`1.0` 即原版，因此可以關閉白天地表的生成而不影響洞穴                                                                                     |
| `surfaceNightMonsterRate`     | 浮點數                  | `1.0`  | 夜間地表的同類倍率                                                                                                                                                   |
| `undergroundDayMonsterRate`   | 浮點數                  | `1.0`  | 白天地下的同類倍率                                                                                                                                                   |
| `undergroundNightMonsterRate` | 浮點數                  | `1.0`  | 夜間地下的同類倍率                                                                                                                                                   |
| `monsterCap`                  | 整數                    | `-1`   | 同時可載入多少敵對生物。原版為 70，`-1` 表示保持不變                                                                                                                 |
| `creatureCap`                 | 整數                    | `-1`   | 被動動物的同類上限。原版為 10                                                                                                                                        |
| `ambientCap`                  | 整數                    | `-1`   | 蝙蝠之類生物的同類上限。原版為 15                                                                                                                                    |
| `waterCreatureCap`            | 整數                    | `-1`   | 魷魚的同類上限。原版為 5                                                                                                                                             |
| `monsterSpawnLight`           | 整數                    | `-1`   | 在原版檢查之外，敵對生物生成所能容忍的最高方塊光照。`0` 是現代版本的規則，火把可以完全保護一個洞穴；`-1` 保留原版的隨機判定                                          |
| `skyAnimals`                  | 布林值                  | `true` | `true`：被動生物會在 Rubic 世界於其地形視窗之上生成的陸地上定居，尤其是上方的空島。`false`：動物和蝙蝠只留在下方的地面上。生怪磚不受這兩項影響                       |
| `threatItems`                 | `item=level,count` 清單 | 無     | 會提高攜帶者威脅分數的物品，末尾可帶選用的 `,each` 或 `,batch`：預設的 `each` 對持有的每一個都加上該等級，最多計到 `count` 個；`batch` 則每持有整整 `count` 個加一次 |
| `threatLevels`                | 整數清單                | 無     | 進入各個檔位的分數，遞增，所以 `10, 25, 50` 構成三個檔位。留空則關閉威脅等級                                                                                         |
| `threatMost`                  | 整數                    | `-1`   | 分數上限。`-1` 表示不設上限                                                                                                                                          |
| `threatSpawnRate`             | 浮點數                  | `1.0`  | 在最高檔位攜帶者 128 格範圍內，在其他倍率之上縮放敵對生物的生成，較低檔位按比例分得一部分                                                                            |
| `threatNotice`                | 浮點數，單位為格        | `0.0`  | 敵對生物（包括原版的）能在多遠的額外距離外發現最高檔位的攜帶者，同樣按比例分攤給較低檔位                                                                             |
| `threatSays`                  | `band=message` 清單     | 無     | 玩家自身檔位變化時以黃色顯示的訊息，檔位 `0` 是降回第一檔以下時的那一句                                                                                              |

各生態域的生物生成倍率與上限。敵對生物的生成由 `surfaceDayMonsterRate`、`surfaceNightMonsterRate`、`undergroundDayMonsterRate` 和 `undergroundNightMonsterRate` 縮放，每個都是倍率，`1.0` 即原版，因此可以關閉白天地表的生成而不影響洞穴。上限包括 `monsterCap`、被動動物的 `creatureCap`、蝙蝠之類的 `ambientCap` 以及魷魚的 `waterCreatureCap`；原版分別為 70、10、15 和 5，`-1` 表示保持不變。`monsterSpawnLight` 在原版檢查之外限制敵對生物生成所能容忍的方塊光照：`0` 是現代版本的規則，火把可以完全保護一個洞穴，預設的 `-1` 保留原版的隨機判定。`skyAnimals` 決定被動生物是否會在 Rubic 世界於其地形視窗之上生成的陸地上定居，尤其是上方的空島：預設的 `true` 讓原版的畜群出現在頂層方塊所在之處，`false` 則讓動物和蝙蝠只留在下方的地面上。生怪磚不受這兩項影響。

威脅等級會為每位玩家所攜帶的物品計分，並讓世界對此作出反應。`threatItems` 列出計分的物品，格式為 `item=level,count` 項目，結尾可加上選用的 `,each` 或 `,batch`：預設的 `each` 會為每一件持有物加上該等級，但最多只計 `count` 件；`batch` 則是每持有滿 `count` 件才加一次該等級，只計完整的批次。若 count 超過物品的堆疊上限，會被截至堆疊上限，因此一整組就是單一項目最多能計的數量。物品可以附帶中繼資料，例如 `minecraft:dye:4`。任何持有物品的已載入實體都是攜帶者，不只是玩家：包括玩家的主物品欄、盔甲與副手，安裝了 Baubles 時還包括 Baubles 提供的欄位，掉落的物品堆，任何具有物品欄的實體（例如裝有箱子的騾或箱子礦車），以及其他生物手持與穿戴的裝備。因此，一個區域會在躺著、騎乘或行走於其中的東西周圍保持危險。創造模式與旁觀模式的玩家不計分。`threatLevels` 是進入各個檔位所需的分數，依序遞增，所以 `[10, 25, 50]` 會構成三個檔位；`threatMost` 限制分數上限，`-1` 則表示不設上限。分數每五秒計算一次。`threatSpawnRate` 會在最高檔位攜帶者的 128 格範圍內，於其他倍率之上調整敵對生物的生成，較低檔位則按比例分得變化量的一部分：`2.0` 會讓最高檔位的生成量加倍，而在三個檔位中的第一檔則增加三分之一。`threatNotice` 表示敵對生物（包括原版生物）在最高檔位攜帶者身上能多遠的額外距離外察覺到他們，同樣按比例分配給較低檔位。`threatSays` 是玩家自身檔位改變時以黃色顯示的文字，格式為 `band=message` 項目，檔位 `0` 則是降到第一檔以下時顯示的訊息。實體變體可以設定 `threatLeast`，使其只有在 128 格內有攜帶者位於該檔位或更高檔位時才會自然生成。兩個清單中只要有一個留空，威脅等級就會關閉。

### 安置結構

*各群組的作用*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "structureAdaptation": ["villages=beard_thin", "mansions=bury", "monuments=none"]
  }
}
```

| 設定                  | 類型                  | 預設                                         | 作用                                                                                                                                            |
| --------------------- | --------------------- | -------------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------- |
| `structureAdaptation` | `structure=mode` 清單 | 村莊和林地府邸為 `beard_thin`，其餘為 `none` | 地形要適應哪些結構以及如何適應，涵蓋村莊、要塞、廢棄礦坑、海底神殿和林地府邸。模式有 `none`、`bury`、`beard_thin`、`beard_box` 和 `encapsulate` |

`structureAdaptation` 決定地形要適應哪些結構以及如何適應，寫成 `structure=mode` 項目，例如 `"mansions=bury"`、`"monuments=none"`，涵蓋村莊、要塞、廢棄礦坑、海底神殿和林地府邸，並使用現代版本採用的五種模式：`none`、`bury`、`beard_thin`、`beard_box` 和 `encapsulate`。除非另行指定，村莊和林地府邸為 `beard_thin`，其餘一律為 `none`。神殿目前還不能指定，因為神殿只在建造時才放置自己，地形來不及對它做出適應。

### 安置村莊

*各群組的作用*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "terrainAdaptation": true
  }
}
```

| 設定                | 類型   | 預設    | 作用                                                                                                                                                                      |
| ------------------- | ------ | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `terrainAdaptation` | 布林值 | `false` | `true`：重新設計村莊如何選擇地面並坐落其上：整平的道路、安置妥當的建築、堆高的環形土台，以及本節描述的其他一切。它鋪設的內容是永久的。`false`：村莊照常選擇地面並坐落其上 |

**它鋪設的內容是永久的。** 它在世界生成時就重塑地形，所以它寫進存檔的一切都會留在那裡。舊版本生成的村莊不會被新版本重新處理或修復，因此用同一個種子碼、在兩個不同版本的模組上生成的兩個世界並不會一致，世界裡的村莊只是那些區塊生成當天的一份快照。

`terrainAdaptation` 重新設計村莊如何選擇地面並坐落其上，其概念移植自現代版本安置結構的方式，並在此基礎上更進一步。村莊只會建立在地面起伏不超過十格的區塊上，且絕不會距離另一座村莊不到八個區塊；沒有這種區塊的區域則完全不會建立村莊。水井坐落在其佔地所碰到的最低地面上，整座村莊隨之移動，其餘一切都以此為基準整平。

道路在鋪設時就會整平：路面跟隨道路寬度範圍內最低的天然地面，凸起處被削平，凹陷處被填上，坡度每一步不超過一格，較短的溝壑則用木板橋跨過。路面材料跟隨所經過的地面：泥土上是草徑，沙子上是砂岩，惡地上是硬化黏土，石頭和礫石上是礫石，水面上是木板，所以沙漠村莊得到的是砂岩街道而不是土路，道路也不再於地面不是草地的地方消失。兩條道路相交時，會在兩者中較低的坡度處會合，因為只有雙方都能到達的高度，才不會在兩者之間留下台階。

每棟建築坐落在其所臨道路之上一格處，這個高度取自已鋪好的道路，或在道路尚未建造時，根據道路將要整平到的地面來預測，因此門前的台階落在路面上，門則位於台階之後。如果某棟建築佔地的任何一部分之下需要超過兩格的人造地面，它就不會建在那裡：它會沿著自己的道路滑動最多十二格，尋找最淺的落腳處，找不到就整棟捨棄，所以建在崎嶇地面上的村莊會變得更稀疏，而不是懸空架在那裡。建築周圍的一圈在下坡一側被墊高，在上坡一側被削低，再往外一圈則又淺一格。

農田保持原版自己的地面高度。路燈柱立在它所照亮的道路的坡度上，而不是路旁的路肩，在道路高出路邊之處，其下會填上地面；原版自己的火把柱不會出現在配置中，因為這些路燈取而代之。每棟建築下方的地面會向下填到最近的承托面，使用與其所在之處相同的材料，牆壁和門洞從山坡中開鑿出來，屋頂上的泥土被清走，結構中的任何一棵樹都會被整棵砍倒，樹葉隨木頭一同消失，但仍屬於某根留存樹枝的每一片樹葉則保持不動。林地府邸和零散的地物（神殿、小屋、冰屋）在放置之前，也要先通過同樣的平地標準。

它在地形生成時就重塑地形本身，因此以 `true` 生成的世界與以 `false` 生成的世界不同，現代版本也帶有同樣的警告，而且除非資源包要求，否則它是 `false`。

### 基岩

*各群組的作用*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "flatBedrock": true,
    "flatBedrockRetrogen": false,
    "flatBedrockRetrogenKey": "0000",
    "bedrockLayers": 1,
    "flatBedrockRoof": true,
    "flatBedrockFiller": "minecraft:stone",
    "flatBedrockFillers": ["-1=minecraft:netherrack", "1=minecraft:end_stone"],
    "flatBedrockDimensions": [0, -1],
    "flatBedrockDimensionsAreBlacklist": false,
    "flatBedrockBiomes": ["minecraft:plains"],
    "flatBedrockBiomeTypes": ["MOUNTAIN"],
    "flatBedrockBiomesAreBlacklist": true
  }
}
```

| 設定                                | 類型                   | 預設               | 作用                                                                                                                                        |
| ----------------------------------- | ---------------------- | ------------------ | ------------------------------------------------------------------------------------------------------------------------------------------- |
| `flatBedrock`                       | 布林值                 | `false`            | `true`：用平整的層取代世界底部參差不齊的基岩。除非 `flatBedrockRetrogen` 為 `true`，否則只對新區塊生效。`false`：基岩保持參差不齊           |
| `flatBedrockRetrogen`               | 布林值                 | `false`            | `true`：也平整已存在區塊中的基岩。每個區塊只處理一次並記住這一點，且無法復原：原本的形態沒有記錄在任何地方。`false`：已存在的區塊保留其基岩 |
| `flatBedrockRetrogenKey`            | 文字                   | `0000`             | 修改它可讓所有區塊重新符合整平條件。已存在的區塊只有在 `flatBedrockRetrogen` 設為 `true` 時才會被處理                                       |
| `bedrockLayers`                     | 整數                   | `1`                | 保留多少層基岩                                                                                                                              |
| `flatBedrockRoof`                   | 布林值                 | `false`            | `true`：在維度有基岩頂蓋之處（如地獄頂部）也將其平整。`false`：基岩頂蓋保持參差不齊                                                         |
| `flatBedrockFiller`                 | 方塊                   | 空                 | 用什麼取代被移除的基岩。留空則依維度選擇：石頭、地獄石、終界石                                                                              |
| `flatBedrockFillers`                | `dimension=block` 清單 | 地獄和終界的預設值 | 依維度指定的填充物，對所列維度覆寫 `flatBedrockFiller`                                                                                      |
| `flatBedrockDimensions`             | 整數清單               | `0`，主世界        | 在哪些維度中整平。留空表示所有維度                                                                                                          |
| `flatBedrockDimensionsAreBlacklist` | 布林值                 | `false`            | `true`：平整會跳過所列的維度。`false`：只對它們生效                                                                                         |
| `flatBedrockBiomes`                 | 生態域名稱清單         | 無                 | 要整平基岩的生態域，可用易讀名稱、完整登錄名稱、單純路徑或 `#` 開頭的生態域字典類型，大小寫不拘。留空表示所有生態域                         |
| `flatBedrockBiomeTypes`             | 字典類型清單           | 無                 | 與 `flatBedrockBiomes` 並用、需要整平的生態域字典類型。`OCEAN`、`RIVER`、`MOUNTAIN` 等等                                                    |
| `flatBedrockBiomesAreBlacklist`     | 布林值                 | `false`            | `true`：平整會跳過所列的生態域。`false`：只對它們生效                                                                                       |

`flatBedrock` 用平整的層取代參差不齊的那一層，可依維度和生態域分別設定，填充方塊由你選擇。`flatBedrockRetrogen` 對已存在的區塊也這樣做。它無法復原，原本的樣式沒有記錄在任何地方。`bedrockLayers` 設定保留多少層，`flatBedrockRoof` 在維度有基岩頂時也處理頂部，`flatBedrockFiller` 是取代被移除基岩的方塊，留空則依維度選擇，也可以改用 `flatBedrockFillers` 為每個維度各指定一種。作用於哪些維度和生態域，由 `flatBedrockDimensions`、`flatBedrockBiomes` 和 `flatBedrockBiomeTypes` 決定，`flatBedrockDimensionsAreBlacklist` 和 `flatBedrockBiomesAreBlacklist` 則把這些清單變成排除清單。

### 遠處緩慢更新刻

*各群組的作用*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "slowDistantEntities": true,
    "slowedKinds": ["items", "experience", "projectiles"],
    "slowDistance": 192,
    "slowRate": 4,
    "neverSlowed": ["minecraft:armor_stand"],
    "slowRecheck": 20
  }
}
```

實體是伺服器最大的開銷，而其中大多數離任何玩家都很遠。`slowDistantEntities` 讓 `slowDistance` 格內沒有玩家的區塊，每 `slowRate` 刻只更新一刻，所以其中的東西仍然會移動、漂浮、燃燒和消失，只是步調較慢。沒有任何東西會被完全擱置而不更新。

| 鍵                    | 必填 | 值                                          | 預設                  | 作用                                                                                       |
| --------------------- | ---- | ------------------------------------------- | --------------------- | ------------------------------------------------------------------------------------------ |
| `slowDistantEntities` | 否   | 布林值                                      | `true`                | `true`：會減慢任何東西。`false`：什麼都不減慢                                              |
| `slowedKinds`         | 否   | `items`、`experience`、`projectiles` 的清單 | `{items, experience}` | 哪些種類會減少更新刻。任何能自行思考的東西一律改為被減慢，不在此處列出。機器永遠不會被減慢 |
| `slowDistance`        | 否   | 整數，64 以上                               | `192`                 | 距離最近的玩家多遠，區塊才會被減慢                                                         |
| `slowRate`            | 否   | 整數，1 到 20                               | `4`                   | 被減慢的區塊每這麼多刻獲得一刻更新。`1` 表示不減慢任何東西                                 |
| `neverSlowed`         | 否   | 實體名稱清單                                | 無                    | 無論離得多遠都不受影響                                                                     |
| `slowRecheck`         | 否   | 整數，1 到 100                              | `20`                  | 多久重新計算一次到最近玩家的距離                                                           |

任何能自行思考的東西，每一隻生物、動物、村民和魔像，無論來自哪個模組，都與其餘的區別對待，且完全不列在 `slowedKinds` 中。它們永遠不會被減少更新刻，因為玩家看得到它們行走。取而代之的是，它們每一刻都照常更新，但思考的頻率降低：負責決定下一步要做什麼的那部分思維（這也是最耗費資源的部分），每 `slowRate` 刻才詢問一次，而不是每三刻一次。它照樣移動、下墜、溺水、燃燒和尋路，與原本完全一樣，只是在沒有人靠近時比較少改變主意。沒有什麼可看到的，沒有一步一頓，也沒有補趕，而且玩家走近時，它在進入視野之前就已恢復成平常的狀態。因為無法被察覺，所以這不是一個可選項：只要減慢功能開啟，它就會發生。

被減少更新刻的東西仍以正常的速度老化。掉落物和經驗球各自帶有一個決定何時消失的計數器，在被減慢的區塊不處理的那一刻，該計數器照樣往前推進。所以掉落物仍然在地上停留五分鐘，而不是二十分鐘。減少的只是它每刻所做的事，絕不是它能存在多久。

被某種東西刻意保持載入的區塊永遠不會被減慢，無論離得多遠。那些就是區塊載入器所維持的區塊，而維持它們的全部意義，就在於其中的東西繼續運轉，所以主人不在時仍在運作的農場，會依它建造時的速度工作。世界出生點周圍的區塊不屬於此類，因為沒有任何東西要求保留它們，所以它們和其他地方一樣會被減慢。

整個區塊要麼一起被減慢，要麼一起不被減慢，所以其中的東西仍然表現得合乎情理：掉落物落在同一堆裡，生物仍然跟隨身旁的那一隻。每位玩家都只為自己計算，所以獨自在外的人無論身在何處，周圍都有一片安靜的空間。被騎乘、被命名、被馴服、被拴住、發光、被阻止消失、帶有效果，或已經在追逐玩家的東西，無論離得多遠都不受影響，所有機器也一樣。它適用於每個世界，包括模組新增的世界。

### 觀察區塊處理

*各群組的作用*

`worldgenDebug` 設為 `true` 後，每一百輪會輸出一行，說明世界如何花費區塊處理的工作量：新生成了多少區塊，有多少區塊在被放掉之後又得取回，其中有多少是從磁碟讀取，而不是從仍在等待寫入的佇列中取出，開啟了多少區域檔案以及它們被同時全部關閉了幾次，還有任一時刻持有區塊數與未完成寫入數的最大值。它是為了判斷生成陸地的時間究竟花在生成上，還是花在把同一塊地面取回上而寫的，所以值得在大規模預先生成之前開啟，之後再關閉。

隨後還有三行：一行是把區塊寫回儲存空間，一行是區塊的光照計算，一行則把陸地本身的生成拆分為地面、遊戲附加其上的裝飾，以及各個模組附加其上的裝飾，並列出最慢的五個名稱。這樣，一個卡頓的世界就可以被解讀為四項獨立的開銷，而不是一項，並且能指出具體是哪個模組，而不必靠猜。

### 提前造陸

*各群組的作用*

篇幅大到有自己獨立的一節，請見[預先生成](07-generating-the-world.md#預先生成)。

### 等待輪到的方塊

*各群組的作用*

水的蔓延、熔岩的冷卻和作物的生長，都是方塊等待一段時間後才做某件事，而遊戲把它們全都放在同一個堆裡。每次寫出一個區塊時，遊戲都要從頭到尾走訪整個堆，尋找屬於該區塊的那幾個，所以世界裡這類方塊越多，每次寫入就越慢，不論正在寫入的區塊本身有沒有這樣的方塊。現在它們依所在區塊排序，而一旦堆發生變化或回合推進，這個排序就會被丟棄並重做，所以寫出一個區塊時只需查看與它有關的那一小撮。

### 為區塊內的方塊擴充空間

*各群組的作用*

區塊是以切片來保存的，每個切片持有一份其中方塊種類的清單，起初只有容納十六種的空間。超過十六種，就得建一份更大的清單，並把切片中四千個方塊逐一複製過去，到三十二種時再來一次，六十四種時又一次。含有幾種石頭和礦石的地面全都會超過這些大小，所以為了一點空間，要重複做四次。現在第一次空間不足時，就直接跳到這些大小中最大的一個，這樣只需複製一次而不是四次，代價是每個切片多佔幾 KB，而這些切片本來就會在轉眼間用到。

### 準備待寫入的區塊

*各群組的作用*

區塊在寫出之前，要先轉換成寫到磁碟上的形式，這需要走訪它的每一個方塊，並依名稱在一張表裡逐一查找。地面是由大段相同的東西構成的，所以同一塊石頭的同一次查找要做上成千上萬遍，現在只需把上一次的答案保留下來，在下一個方塊相同時直接重複使用。這不是一個可以關閉的功能，因為沒有什麼需要權衡的：不論怎樣，答案都是一樣的。

### 寫出區塊

*各群組的作用*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "hurryWritesAbove": 100
  }
}
```

| 設定               | 類型             | 預設  | 作用                                                                                                                               |
| ------------------ | ---------------- | ----- | ---------------------------------------------------------------------------------------------------------------------------------- |
| `hurryWritesAbove` | 整數，單位為區塊 | `100` | 等待寫入的已完成區塊達到多少時，寫入執行緒不再於每寫完一個後休息百分之一秒，而是盡可能快地寫。`0` 讓它始終保持休息，與遊戲本身一致 |

遊戲在自己的執行緒上一次寫出一個已完成的區塊，每寫完一個就休息百分之一秒。這使它不論磁碟多快，都被限制在每秒約一百個區塊，在有人遊玩時綽綽有餘，但在大量造陸時遠遠不夠，於是未寫入的區塊就堆積在記憶體裡。`hurryWritesAbove` 規定等待的區塊數達到多少時，它不再休息，而是盡可能快地寫。`100` 是預設值，與遊戲本身開始壓住生成的那個臨界點一致；`0` 讓它始終保持休息，與遊戲本身一致。在等待數量較少時什麼都不會改變，而這正是遊玩中的每一個尋常時刻。

每次清理執行時，都會即時為它寫一行，指明執行的是哪個清掃器、耗時多久、清理前後持有多少，以及當時遊戲擁有多少空間。如果這個空間發生變化，會特別說明，因為空間的增長本身就是這類停頓中最長的那些的成因：啟動時空間少於最終所需的遊戲，會在與它正在做的事毫無關係的時刻反覆停下來擴充。啟動時就給它允許的最大空間，可以完全避免這一點。

最後一行說明自上次查看以來丟棄了多少工作廢料、清理它花了多長時間、共清掃了幾次，以及遊戲目前持有它被允許的空間中的多少。造陸本身就會丟棄大量東西，因為每個區塊在寫出之前都會被轉換成全新的陣列，而這種清理發生在回合之間而不是回合之中，所以它表現為一次卡頓，而不是體現在上面任何一項計數的耗時裡。

### 出生點區塊

*各群組的作用*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "spawnChunkRadius": 128,
    "spawnChunkRadii": ["0=64", "7=0"]
  }
}
```

| 設定               | 類型                    | 預設  | 作用                                                                                                                                                                                                                                                                   |
| ------------------ | ----------------------- | ----- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `spawnChunkRadius` | 整數，單位為格          | `128` | 距離世界出生點多遠（以方塊計）的區塊，不論是否有人在場都保持載入。B 格會從出生點區塊向每個方向保持 `r = (B + 8) / 16` 個區塊，共 `(2r+1)²` 個，世界啟動時會在其周圍準備 `(2r+9)²` 個區塊。`128` 就是遊戲的做法，保持 289 個、準備 625 個，`0` 則不保持也不準備任何區塊 |
| `spawnChunkRadii`  | `dimension=blocks` 清單 | 無    | 一次為一個維度設定半徑，對所列維度覆寫 `spawnChunkRadius`                                                                                                                                                                                                              |

遊戲會讓世界出生點周圍的區塊不論是否有人在場都保持載入，好讓各模組有一個始終在更新的地方。它在每個方向上是 128 格，約 289 個區塊，而且在遊戲中無法調整。`spawnChunkRadius` 設定這個距離。`128` 就是遊戲的做法，也是預設值，較小的數字保持較小的錨點，`0` 則完全不保持，於是出生點區域和其他地方一樣會被卸載。`spawnChunkRadii` 一次為一個維度設定半徑，寫成 `dimension=blocks`，每行一條，對所列維度覆寫 `spawnChunkRadius`。

只有被註冊為保持其出生點的維度才會保持，在遊戲本身中那只有主世界，地獄和終界從來不保持，所以對它們設定此項不會有任何改變。模組新增的維度只有在該模組提出要求時才會保持，而這樣做的模組往往帶著一份資源包根本不想要的、多出來的 289 個區塊。世界是否保持載入是另一回事，此項不會觸及：被模組標記為保持載入的維度在 `0` 時仍然保持載入，只是不再保持區塊。大多數把出生點當作錨點的模組想要的是那裡有點什麼，而不是 289 個區塊的量，所以一個小數字通常能讓它們繼續運作，而 `0` 則不行。

### 虛空世界

*各群組的作用*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "voidWorld": true,
    "voidPlatformBlock": "minecraft:stone",
    "voidPlatformSize": 5,
    "voidPlatformHeight": 64,
    "voidWorldDimensions": [0],
    "voidWorldDimensionsAreBlacklist": false
  }
}
```

| 設定                              | 類型           | 預設              | 作用                                                                                                                    |
| --------------------------------- | -------------- | ----------------- | ----------------------------------------------------------------------------------------------------------------------- |
| `voidWorld`                       | 布林值         | `false`           | `true`：生成一個空世界，在出生點放一個平台，並阻止生物、動物、結構以及模組本來會在那裡生成的一切。`false`：世界照常生成 |
| `voidPlatformBlock`               | 方塊           | `minecraft:stone` | 平台由什麼構成                                                                                                          |
| `voidPlatformSize`                | 整數，單位為格 | `9`               | 平台有多寬，向下取整為奇數，使它以出生點為中心                                                                          |
| `voidPlatformHeight`              | 整數           | `64`              | 平台位於世界底部之上多高的位置                                                                                          |
| `voidWorldDimensions`             | 整數清單       | `0`，主世界       | 哪些維度被清空。只有主世界會得到平台                                                                                    |
| `voidWorldDimensionsAreBlacklist` | 布林值         | `false`           | `true`：所列的維度是保持原樣的那些。`false`：只有所列的維度受影響                                                       |

`voidWorld` 生成一個空世界，在出生點放一個平台，並阻止生物、動物、結構以及模組本來會在那裡生成的一切。平台的方塊、大小和高度是 `voidPlatformBlock`、`voidPlatformSize` 和 `voidPlatformHeight`；大小向下取整為奇數格，使平台以出生點為中心。`voidWorldDimensions` 選擇清空哪些世界，預設只有主世界，`voidWorldDimensionsAreBlacklist` 則把該清單變成要保持原樣的那些。地獄和終界的清空方式與主世界相同，不論它們是此版本自己建構的，還是被某個模組取代後的版本。只有主世界會得到平台，所以通往被清空的地獄或終界的通道，需要資源包自己提供。被清空的終界也沒有終界龍、終界水晶和基岩噴泉，因為建構它們的戰鬥根本沒有開始。

### 終界龍

*各群組的作用*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "dragonFight": true
  }
}
```

| 設定          | 類型   | 預設   | 作用                                                                                                                                            |
| ------------- | ------ | ------ | ----------------------------------------------------------------------------------------------------------------------------------------------- |
| `dragonFight` | 布林值 | `true` | `true`：整件事會發生：終界龍、它的血條、終界水晶、它所站立的噴泉，以及玩家用終界水晶發起的重生。屬於 `structures` 分組。`false`：這些都不會發生 |

`dragonFight` 屬於 `structures` 分組，決定整件事是否發生：終界龍、它的血條、終界水晶、它所站立的噴泉，以及玩家用終界水晶發起的重生。被清空的終界除非資源包要求，否則不含這些，而一般的終界除非資源包另有規定，否則就有這些，所以不論哪種情況，`dragonFight` 都值得設定。

### 地形

*各群組的作用*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "worldType": "biomesop",
    "worldTypeExceptions": ["flat", "debug_all_block_states"],
    "worldSeed": "Hollow Ridge",
    "generatorOptions": "3;minecraft:bedrock,59*minecraft:stone,3*minecraft:dirt,minecraft:grass;1",
    "terrainWorldTypes": ["default", "customized"],
    "terrainWorldTypesAreBlacklist": false
  }
}
```

| 設定                            | 類型         | 預設                             | 作用                                                                                                                                                                                                                                                                                                           |
| ------------------------------- | ------------ | -------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `worldType`                     | 字串         | 空                               | 每個新世界所採用的世界類型，不論在建立它的畫面上選了什麼：`default`、`largebiomes`、`amplified`、`customized`，或模組新增的某個類型。專用伺服器會在世界載入之前把它作為 `level-type` 寫入 `server.properties`，除非 `level-type` 已經指定了某個 `worldTypeExceptions` 中的類型。留空則把選擇權交給建立世界的人 |
| `worldTypeExceptions`           | 世界類型清單 | `flat`、`debug_all_block_states` | `worldType` 放行的那些選項                                                                                                                                                                                                                                                                                     |
| `worldSeed`                     | 字串         | 空                               | 每個新世界所採用的種子碼，依輸入時的寫法書寫：數字原樣使用，其他內容則依遊戲的方式轉換成數字。專用伺服器會在世界載入之前把它作為 `level-seed` 寫入 `server.properties`                                                                                                                                         |
| `terrainWorldTypes`             | 世界類型清單 | 無                               | 地形設定究竟套用於哪些世界類型。留空表示所有類型                                                                                                                                                                                                                                                               |
| `terrainWorldTypesAreBlacklist` | 布林值       | `false`                          | `true`：所列的世界類型是被保持原樣的那些。`false`：只對所列的世界類型生效                                                                                                                                                                                                                                      |

`worldType` 決定新世界屬於哪一種世界，不論在建立它的畫面上選了什麼，`default`、`largebiomes`、`amplified`、`customized`，或模組新增的某個類型，例如 `biomesop` 或 `realistic`。圍繞某一種世界類型打造的資源包在此指定它，每個新世界就都以這種方式建立。留空（預設）則把選擇權交給建立世界的人。已存在的世界保持它被建立時的類型，而沒有任何東西提供的名稱會被記入日誌並忽略。`worldTypeExceptions` 指定被放行的選項，起初是超平坦和除錯世界，因為想要統一世界類型的資源包，很少打算從正在測試的人手中奪走超平坦，並且建立世界的人在進入世界後，會在聊天中被告知一次：該資源包選擇了它的類型。這則訊息由設定檔透過 `tellWorldType` 決定，而不是由資源包決定，所以遊玩的人可以為自己關閉它，任何資源包都無法把它重新打開。更改類型時，建立世界時所用的設定會被捨棄，因為它們是為之前選擇的類型寫的。

`worldSeed` 決定每個新世界所採用的種子碼，不論在建立它的畫面上輸入了什麼。它依輸入時的寫法書寫：數字原樣使用，其他內容則依遊戲把一個詞轉換成數字的方式轉換，所以 `Hollow Ridge` 和 `-4172144997902289642` 都可以，而且總是得到同一個世界。留空（預設）則把選擇權交給建立世界的人。已存在的世界保持它被建立時的種子碼，所以這只決定新世界會得到什麼。圍繞某一張地圖打造的資源包，在此指定它的種子碼，用該資源包建立的每個世界就都是那張地圖。

`generatorOptions` 塑造主世界本身，包括海平面、熔岩海洋和每一種地形雜訊，格式與自訂世界類型所寫的相同。它在世界建立時套用，此後不再套用，所以已存在的世界保持原樣。已經帶有自身選項的世界會保留這些選項，日誌會指出所使用的字串。專用伺服器會在世界載入之前，把它們作為 `generator-settings` 寫入 `server.properties`。

自帶設定而從不查看世界設定的世界類型，例如 Quark 的 realistic，會得到合併進它自己設定中的資源包設定，所以除非資源包要求別的，它原本被打造出的形態得以保留。

`terrainWorldTypes` 指定設定究竟套用於哪些世界類型，`default`、`customized`、`biomesop`、`realistic` 等等，`terrainWorldTypesAreBlacklist` 則把它變成要保持原樣的清單。留空（預設）表示所有世界類型。塑造一般世界、卻想讓某個模組的世界類型保持該模組原樣的資源包，在此指定它即可：不合併任何內容，不交出任何東西，該模組自己的自訂畫面也保持開啟。名稱會與世界建立時所用的世界類型進行比對，所以指定一個此處沒有提供的名稱，只是永遠不會符合，不會產生任何代價。

下面關於 Biomes O' Plenty 的一切，只有在安裝了該模組時才會發生，因為這項工作由僅在它存在時才載入的相容程式碼完成。沒有它就沒有 `biomesop` 世界類型可選，指定了它的資源包會得到世界實際建立時所用的世界類型。

在 Biomes O' Plenty 世界上，同樣的設定會被轉換成該模組所讀取的措辭，所以資源包不需要另備一份。`biomeSize` 變成它的五種大小之一，雜訊和縮放設定原樣傳遞，凡是它從不讀取的內容都會被省略，並在日誌中留一行說明。該模組讀取的內容遠少於自訂世界類型，而且完全不從它的設定中讀取海平面、洞穴、湖泊或結構開關，所以這些會被直接交給它，資源包設定它們的方式與任何其他世界相同。

有兩件事它自行決定。河流出自它自己的圖層，沒有設定，所以 `riverSize` 在那裡毫無意義。而海洋、山脈和區域究竟位於何處，也出自它的圖層，只能透過 `landScheme`、`tempScheme`、`rainScheme` 和 `biomeSize` 影響，所以資源包是以該模組的方式，而不是自訂世界類型的方式，來塑造那個世界。單一生態域的世界仍然可以由資源包製作：封鎖所有生態域，並把你想要的那個設為範本的 `default`，這在它的世界類型上與在任何其他世界類型上的效果相同。

資源包所做的其他一切，包括封鎖生態域和礦石、取代方塊、整平基岩、結構放置、它自己的世界生成，從來都不經過那個字串，在任何世界類型上的效果都相同。

#### generatorOptions 的鍵

*每個鍵及其預設值*

主世界的 `generatorOptions` 是一個寫成字串的 JSON 物件，其中的引號需要跳脫。它沒有寫出的鍵保持此處列出的預設值。它適用於維度的 `overworld` 地形類型和 `customized` 世界類型；超平坦預設組合保留自己的格式，本表不涵蓋。

```json
{
  "settings": {
    "worldType": "customized",
    "generatorOptions": "{\"seaLevel\":40,\"oceanFluid\":\"mypack:molten_ruby\"}"
  }
}
```

同樣的鍵寫成一般 JSON，每個鍵都帶預設值：

```json
{
  "coordinateScale": 684.412,
  "heightScale": 684.412,
  "upperLimitScale": 512.0,
  "lowerLimitScale": 512.0,
  "depthNoiseScaleX": 200.0,
  "depthNoiseScaleZ": 200.0,
  "depthNoiseScaleExponent": 0.5,
  "mainNoiseScaleX": 80.0,
  "mainNoiseScaleY": 160.0,
  "mainNoiseScaleZ": 80.0,
  "baseSize": 8.5,
  "stretchY": 12.0,
  "seaLevel": 63,
  "useLavaOceans": false,
  "oceanFluid": "",
  "useWaterLakes": true,
  "waterLakeChance": 4,
  "useLavaLakes": true,
  "lavaLakeChance": 80,
  "useCaves": true,
  "useRavines": true,
  "useDungeons": true,
  "dungeonChance": 8,
  "useStrongholds": true,
  "useVillages": true,
  "useMineShafts": true,
  "useTemples": true,
  "useMonuments": true,
  "useMansions": true,
  "biomeDepthWeight": 1.0,
  "biomeDepthOffset": 0.0,
  "biomeScaleWeight": 1.0,
  "biomeScaleOffset": 0.0,
  "fixedBiome": -1,
  "biomeSize": 4,
  "riverSize": 4,
  "dirtSize": 33,
  "dirtCount": 10,
  "dirtMinHeight": 0,
  "dirtMaxHeight": 256,
  "gravelSize": 33,
  "gravelCount": 8,
  "gravelMinHeight": 0,
  "gravelMaxHeight": 256,
  "graniteSize": 33,
  "graniteCount": 10,
  "graniteMinHeight": 0,
  "graniteMaxHeight": 80,
  "dioriteSize": 33,
  "dioriteCount": 10,
  "dioriteMinHeight": 0,
  "dioriteMaxHeight": 80,
  "andesiteSize": 33,
  "andesiteCount": 10,
  "andesiteMinHeight": 0,
  "andesiteMaxHeight": 80,
  "coalSize": 17,
  "coalCount": 20,
  "coalMinHeight": 0,
  "coalMaxHeight": 128,
  "ironSize": 9,
  "ironCount": 20,
  "ironMinHeight": 0,
  "ironMaxHeight": 64,
  "goldSize": 9,
  "goldCount": 2,
  "goldMinHeight": 0,
  "goldMaxHeight": 32,
  "redstoneSize": 8,
  "redstoneCount": 8,
  "redstoneMinHeight": 0,
  "redstoneMaxHeight": 16,
  "diamondSize": 8,
  "diamondCount": 1,
  "diamondMinHeight": 0,
  "diamondMaxHeight": 16,
  "lapisSize": 7,
  "lapisCount": 1,
  "lapisCenterHeight": 16,
  "lapisSpread": 16
}
```

| 鍵                        | 類型   | 預設      | 作用                                                                                                                                                                                                                                                                           |
| ------------------------- | ------ | --------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `coordinateScale`         | 浮點數 | `684.412` | 主地形雜訊的水平縮放                                                                                                                                                                                                                                                           |
| `heightScale`             | 浮點數 | `684.412` | 主地形雜訊的垂直縮放                                                                                                                                                                                                                                                           |
| `upperLimitScale`         | 浮點數 | `512.0`   | 從上方限制地形的雜訊縮放                                                                                                                                                                                                                                                       |
| `lowerLimitScale`         | 浮點數 | `512.0`   | 從下方限制地形的雜訊縮放                                                                                                                                                                                                                                                       |
| `depthNoiseScaleX`        | 浮點數 | `200.0`   | 深度雜訊沿 x 軸的縮放                                                                                                                                                                                                                                                          |
| `depthNoiseScaleZ`        | 浮點數 | `200.0`   | 深度雜訊沿 z 軸的縮放                                                                                                                                                                                                                                                          |
| `depthNoiseScaleExponent` | 浮點數 | `0.5`     | 沒有效果：遊戲的深度雜訊會忽略它，所以改動它不會有任何變化。保留它，是為了讓帶有它的自訂世界字串照原樣被讀取                                                                                                                                                                   |
| `mainNoiseScaleX`         | 浮點數 | `80.0`    | 主雜訊沿 x 軸被拉伸的程度                                                                                                                                                                                                                                                      |
| `mainNoiseScaleY`         | 浮點數 | `160.0`   | 主雜訊沿 y 軸被拉伸的程度                                                                                                                                                                                                                                                      |
| `mainNoiseScaleZ`         | 浮點數 | `80.0`    | 主雜訊沿 z 軸被拉伸的程度                                                                                                                                                                                                                                                      |
| `baseSize`                | 浮點數 | `8.5`     | 地形的基礎高度                                                                                                                                                                                                                                                                 |
| `stretchY`                | 浮點數 | `12.0`    | 地形在垂直方向被拉伸的程度                                                                                                                                                                                                                                                     |
| `seaLevel`                | 整數   | `63`      | 海洋填充到的 y 高度                                                                                                                                                                                                                                                            |
| `useLavaOceans`           | 布林值 | `false`   | `true`：用熔岩取代水來填充海洋。`false`：海洋以水填充                                                                                                                                                                                                                          |
| `oceanFluid`              | 字串   | 空        | 構成海洋、河流與海平面以下填充物的流體，可以是任何流體 ID，例如 `minecraft:lava`，或資料包中的流體，如 `mypack:molten_ruby`；它必須有流體方塊。留空則使用水，`useLavaOceans` 為 true 時使用熔岩；此鍵優先於 `useLavaOceans`。未載入的流體會記入日誌，改由 `useLavaOceans` 決定 |
| `useWaterLakes`           | 布林值 | `true`    | `true`：生成水湖。`false`：不生成水湖                                                                                                                                                                                                                                          |
| `waterLakeChance`         | 整數   | `4`       | 水湖的機率，為幾分之一；數值越大越稀有                                                                                                                                                                                                                                         |
| `useLavaLakes`            | 布林值 | `true`    | `true`：生成熔岩湖。`false`：不生成熔岩湖                                                                                                                                                                                                                                      |
| `lavaLakeChance`          | 整數   | `80`      | 熔岩湖的機率，為幾分之一；數值越大越稀有                                                                                                                                                                                                                                       |
| `useCaves`                | 布林值 | `true`    | `true`：生成洞穴。`false`：不生成洞穴                                                                                                                                                                                                                                          |
| `useRavines`              | 布林值 | `true`    | `true`：生成峽谷。`false`：不生成峽谷                                                                                                                                                                                                                                          |
| `useDungeons`             | 布林值 | `true`    | `true`：生成地城。`false`：不生成地城                                                                                                                                                                                                                                          |
| `dungeonChance`           | 整數   | `8`       | 每個區塊的地城嘗試次數                                                                                                                                                                                                                                                         |
| `useStrongholds`          | 布林值 | `true`    | `true`：生成要塞。`false`：不生成要塞                                                                                                                                                                                                                                          |
| `useVillages`             | 布林值 | `true`    | `true`：生成村莊。`false`：不生成村莊                                                                                                                                                                                                                                          |
| `useMineShafts`           | 布林值 | `true`    | `true`：生成廢棄礦坑。`false`：不生成廢棄礦坑                                                                                                                                                                                                                                  |
| `useTemples`              | 布林值 | `true`    | `true`：生成神殿、冰屋和女巫小屋。`false`：不生成                                                                                                                                                                                                                              |
| `useMonuments`            | 布林值 | `true`    | `true`：生成海底神殿。`false`：不生成海底神殿                                                                                                                                                                                                                                  |
| `useMansions`             | 布林值 | `true`    | `true`：生成林地府邸。`false`：不生成林地府邸                                                                                                                                                                                                                                  |
| `biomeDepthWeight`        | 浮點數 | `1.0`     | 每個生態域自身基礎高度的權重                                                                                                                                                                                                                                                   |
| `biomeDepthOffset`        | 浮點數 | `0.0`     | 加到每個生態域基礎高度上的偏移                                                                                                                                                                                                                                                 |
| `biomeScaleWeight`        | 浮點數 | `1.0`     | 每個生態域自身高度起伏的權重                                                                                                                                                                                                                                                   |
| `biomeScaleOffset`        | 浮點數 | `0.0`     | 加到每個生態域高度起伏上的偏移                                                                                                                                                                                                                                                 |
| `fixedBiome`              | 整數   | `-1`      | 每一列所用的生態域數字 id；-1 表示不指定                                                                                                                                                                                                                                       |
| `biomeSize`               | 整數   | `4`       | 生態域大小，以縮放步數計，一般為 4，大型生態域為 6                                                                                                                                                                                                                             |
| `riverSize`               | 整數   | `4`       | 河流大小，以縮放步數計                                                                                                                                                                                                                                                         |
| `dirtSize`                | 整數   | `33`      | 泥土：礦脈大小（方塊數）                                                                                                                                                                                                                                                       |
| `dirtCount`               | 整數   | `10`      | 泥土：每個區塊的礦脈數                                                                                                                                                                                                                                                         |
| `dirtMinHeight`           | 整數   | `0`       | 泥土：最低 y 高度                                                                                                                                                                                                                                                              |
| `dirtMaxHeight`           | 整數   | `256`     | 泥土：最高 y 高度                                                                                                                                                                                                                                                              |
| `gravelSize`              | 整數   | `33`      | 礫石：礦脈大小（方塊數）                                                                                                                                                                                                                                                       |
| `gravelCount`             | 整數   | `8`       | 礫石：每個區塊的礦脈數                                                                                                                                                                                                                                                         |
| `gravelMinHeight`         | 整數   | `0`       | 礫石：最低 y 高度                                                                                                                                                                                                                                                              |
| `gravelMaxHeight`         | 整數   | `256`     | 礫石：最高 y 高度                                                                                                                                                                                                                                                              |
| `graniteSize`             | 整數   | `33`      | 花崗岩：礦脈大小（方塊數）                                                                                                                                                                                                                                                     |
| `graniteCount`            | 整數   | `10`      | 花崗岩：每個區塊的礦脈數                                                                                                                                                                                                                                                       |
| `graniteMinHeight`        | 整數   | `0`       | 花崗岩：最低 y 高度                                                                                                                                                                                                                                                            |
| `graniteMaxHeight`        | 整數   | `80`      | 花崗岩：最高 y 高度                                                                                                                                                                                                                                                            |
| `dioriteSize`             | 整數   | `33`      | 閃長岩：礦脈大小（方塊數）                                                                                                                                                                                                                                                     |
| `dioriteCount`            | 整數   | `10`      | 閃長岩：每個區塊的礦脈數                                                                                                                                                                                                                                                       |
| `dioriteMinHeight`        | 整數   | `0`       | 閃長岩：最低 y 高度                                                                                                                                                                                                                                                            |
| `dioriteMaxHeight`        | 整數   | `80`      | 閃長岩：最高 y 高度                                                                                                                                                                                                                                                            |
| `andesiteSize`            | 整數   | `33`      | 安山岩：礦脈大小（方塊數）                                                                                                                                                                                                                                                     |
| `andesiteCount`           | 整數   | `10`      | 安山岩：每個區塊的礦脈數                                                                                                                                                                                                                                                       |
| `andesiteMinHeight`       | 整數   | `0`       | 安山岩：最低 y 高度                                                                                                                                                                                                                                                            |
| `andesiteMaxHeight`       | 整數   | `80`      | 安山岩：最高 y 高度                                                                                                                                                                                                                                                            |
| `coalSize`                | 整數   | `17`      | 煤炭：礦脈大小（方塊數）                                                                                                                                                                                                                                                       |
| `coalCount`               | 整數   | `20`      | 煤炭：每個區塊的礦脈數                                                                                                                                                                                                                                                         |
| `coalMinHeight`           | 整數   | `0`       | 煤炭：最低 y 高度                                                                                                                                                                                                                                                              |
| `coalMaxHeight`           | 整數   | `128`     | 煤炭：最高 y 高度                                                                                                                                                                                                                                                              |
| `ironSize`                | 整數   | `9`       | 鐵：礦脈大小（方塊數）                                                                                                                                                                                                                                                         |
| `ironCount`               | 整數   | `20`      | 鐵：每個區塊的礦脈數                                                                                                                                                                                                                                                           |
| `ironMinHeight`           | 整數   | `0`       | 鐵：最低 y 高度                                                                                                                                                                                                                                                                |
| `ironMaxHeight`           | 整數   | `64`      | 鐵：最高 y 高度                                                                                                                                                                                                                                                                |
| `goldSize`                | 整數   | `9`       | 金：礦脈大小（方塊數）                                                                                                                                                                                                                                                         |
| `goldCount`               | 整數   | `2`       | 金：每個區塊的礦脈數                                                                                                                                                                                                                                                           |
| `goldMinHeight`           | 整數   | `0`       | 金：最低 y 高度                                                                                                                                                                                                                                                                |
| `goldMaxHeight`           | 整數   | `32`      | 金：最高 y 高度                                                                                                                                                                                                                                                                |
| `redstoneSize`            | 整數   | `8`       | 紅石：礦脈大小（方塊數）                                                                                                                                                                                                                                                       |
| `redstoneCount`           | 整數   | `8`       | 紅石：每個區塊的礦脈數                                                                                                                                                                                                                                                         |
| `redstoneMinHeight`       | 整數   | `0`       | 紅石：最低 y 高度                                                                                                                                                                                                                                                              |
| `redstoneMaxHeight`       | 整數   | `16`      | 紅石：最高 y 高度                                                                                                                                                                                                                                                              |
| `diamondSize`             | 整數   | `8`       | 鑽石：礦脈大小（方塊數）                                                                                                                                                                                                                                                       |
| `diamondCount`            | 整數   | `1`       | 鑽石：每個區塊的礦脈數                                                                                                                                                                                                                                                         |
| `diamondMinHeight`        | 整數   | `0`       | 鑽石：最低 y 高度                                                                                                                                                                                                                                                              |
| `diamondMaxHeight`        | 整數   | `16`      | 鑽石：最高 y 高度                                                                                                                                                                                                                                                              |
| `lapisSize`               | 整數   | `7`       | 青金石：礦脈大小（方塊數）                                                                                                                                                                                                                                                     |
| `lapisCount`              | 整數   | `1`       | 青金石：每個區塊的礦脈數                                                                                                                                                                                                                                                       |
| `lapisCenterHeight`       | 整數   | `16`      | 青金石礦脈的中心所在的 y 高度                                                                                                                                                                                                                                                  |
| `lapisSpread`             | 整數   | `16`      | 青金石礦脈在中心上下延伸的範圍                                                                                                                                                                                                                                                 |

### 伺服器

*各群組的作用*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "worldGameMode": "creative",
    "worldDifficulty": ["normal", "-1=hard"],
    "worldLanCommands": false,
    "worldForceGameMode": true,
    "worldPvp": false,
    "worldFlight": true,
    "worldSpawnProtection": 0,
    "worldNether": false,
    "worldCommandBlocks": true,
    "worldIdleTimeout": 30,
    "worldMotd": "Ruby World",
    "worldMaxSize": 10000,
    "worldStructures": true,
    "worldSpawnMonsters": true,
    "worldSpawnAnimals": true,
    "worldSpawnNpcs": false,
    "worldViewDistance": 12,
    "worldBuildHeight": 256
  }
}
```

`control.server` 決定這個分組：資源包可以設定的 `server.properties` 各行，以及遊戲模式、難易度，和對區域網路開放的世界中的指令。在專用伺服器上，資源包在此設定的每個值，都會在伺服器啟動時寫入 `server.properties`，所以該檔案寫明了目前生效的內容，伺服器已經讀取過的那些值也會一併設定到它身上。單人世界則取用整合伺服器所擁有的內容，各列的說明中有寫明。留空，或數字寫 `-1`，則保留伺服器本身的值，而 `control.server` 設為 `off` 時，每一行都維持伺服器原有的樣子。

| 設定                   | 類型                                                           | 預設   | 作用                                                                                                                                                                                                                                                                                              |
| ---------------------- | -------------------------------------------------------------- | ------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `worldGameMode`        | `survival`、`hardcore`、`creative`、`adventure` 或 `spectator` | 空     | 每個新世界起始的模式，在單人遊戲中只在建立時套用。專用伺服器每次啟動都會把每個世界設為其 `server.properties` 中的模式，所以在那裡，資源包的模式會在世界載入之前寫入 `server.properties`（`gamemode` 和 `hardcore`）。`hardcore` 是生存模式加上整個存檔的極限模式旗標，`creative` 還會一併啟用作弊 |
| `worldLanCommands`     | 布林值                                                         | `true` | `true`：將單人世界開放給區域網路的玩家，可以讓所有加入的人使用指令。`false` 會讓「開放區域網路」畫面的「允許作弊」按鈕變灰並固定在關閉，無論如何要求，包括 `/publish`，世界開放時都不帶指令                                                                                                       |
| `worldDifficulty`      | 清單                                                           | 無     | 把難易度鎖定為 `peaceful`、`easy`、`normal` 或 `hard`。單獨寫一個難易度會涵蓋每個維度，而 `dimension=difficulty` 這一行則會為該維度覆寫它。專用伺服器會把主世界的難易度作為 `difficulty` 寫入 `server.properties`                                                                                 |
| `worldForceGameMode`   | 布林值                                                         | 空     | `true`：加入的玩家每次都被放回伺服器的遊戲模式，也就是 `force-gamemode` 那一行。對區域網路開放的單人世界也會採用它。`false`：加入的玩家不會被放回伺服器的遊戲模式                                                                                                                                 |
| `worldPvp`             | 布林值                                                         | 空     | `true`：玩家之間可以互相傷害，即 `pvp` 那一行。單人世界也會採用。`false`：玩家之間不能互相傷害                                                                                                                                                                                                    |
| `worldFlight`          | 布林值                                                         | 空     | `true`：在生存模式中飛行的玩家會被放過而不是被踢出，也就是 `allow-flight` 那一行。單人世界也會採用它。`false`：在生存模式中飛行的玩家會被踢出                                                                                                                                                     |
| `worldSpawnProtection` | 整數，-1 以上                                                  | `-1`   | 出生點周圍多少格內只有管理員可以建造，也就是 `spawn-protection` 那一行，0 表示沒有。只有專用伺服器會保護它的出生點                                                                                                                                                                                |
| `worldNether`          | 布林值                                                         | 空     | `true`：可以進入地獄，即 `allow-nether` 那一行。`false` 在單人世界中也會將它關閉                                                                                                                                                                                                                  |
| `worldCommandBlocks`   | 布林值                                                         | 空     | `true`：指令方塊會執行，也就是 `enable-command-block` 那一行。單人世界本來就會執行它們，而 `false` 在那裡也會讓它們停止                                                                                                                                                                           |
| `worldIdleTimeout`     | 整數，-1 以上                                                  | `-1`   | 玩家閒置多少分鐘後會被踢出，也就是 `player-idle-timeout` 那一行，0 表示永不。單人世界也會採用它                                                                                                                                                                                                   |
| `worldMotd`            | 文字                                                           | 空     | 在伺服器清單中顯示於伺服器名稱下方的那一行，也就是 `motd` 那一行。對區域網路開放的單人世界會用它取代擁有者和世界名稱來顯示                                                                                                                                                                        |
| `worldMaxSize`         | 整數，-1 到 29999984                                           | `-1`   | 世界邊界最遠可以延伸到距離中心多遠（以方塊計），也就是 `max-world-size` 那一行。單人世界也會採用它                                                                                                                                                                                                |
| `worldStructures`      | 布林值                                                         | 空     | `true`：新世界生成結構，即 `generate-structures` 那一行，以及世界畫面上的「生成結構」選項。只在世界建立時套用到世界。`false`：新世界不生成結構                                                                                                                                                    |
| `worldSpawnMonsters`   | 布林值                                                         | 空     | `true`：敵對生物生成，即 `spawn-monsters` 那一行。`false` 在單人世界中也會阻止它們                                                                                                                                                                                                                |
| `worldSpawnAnimals`    | 布林值                                                         | 空     | `true`：動物生成，即 `spawn-animals` 那一行。`false` 在單人世界中也會阻止它們                                                                                                                                                                                                                     |
| `worldSpawnNpcs`       | 布林值                                                         | 空     | `true`：村民生成，即 `spawn-npcs` 那一行。`false` 在單人世界中也會阻止它們                                                                                                                                                                                                                        |
| `worldViewDistance`    | 整數，-1 到 32                                                 | `-1`   | 專用伺服器向每位玩家傳送世界的範圍有多少個區塊，也就是 `view-distance` 那一行。單人世界則依照彩現距離                                                                                                                                                                                             |
| `worldBuildHeight`     | 整數，-1 到 256                                                | `-1`   | 方塊可以放置的最高 y，也就是 `max-build-height` 那一行，會調整為 64 到 256 之間 16 的倍數。單人世界也會採用它                                                                                                                                                                                     |

**`worldGameMode`**（`server` 分組）：`survival`、`hardcore`、`creative`、`adventure` 或 `spectator`。只在建立世界時套用；已存在的世界不受影響，之後更改模式也不會被動到。`hardcore` 是生存模式加上原版整個存檔的極限模式旗標；`creative` 還會一併啟用作弊，就像建立畫面上的核取方塊那樣。建立畫面開啟時會預先選好該模式（以及資源包的種子碼）；玩家可以在那裡更改，但資源包會在建立時把它改回來。`adventure` 和 `spectator` 不會出現在該畫面上，而是在世界建立時直接套用。

**`worldLanCommands`**（`server` 分組）：`true`（預設）讓「對區域網路開放」畫面維持原版的樣子。`false` 會讓其中的「允許作弊」按鈕變灰並保持關閉，所以對區域網路開放世界的玩家，無法把指令交給每個加入的人。不論是什麼要求指令，包括 `/publish`，世界在伺服器端也都會在沒有指令的情況下開放。它只管轄對區域網路開放這件事；專用伺服器不受影響。

**`worldDifficulty`**（`server` 分組）：`peaceful`、`easy`、`normal` 或 `hard`。單獨寫一個值會涵蓋每個維度；`dimension=difficulty` 這幾行（`-1=hard`）則依維度個別覆寫。這個鎖定在暫停選單中同樣有效。留空（預設）則把難易度交給玩家決定。

### 日誌記錄

*各群組的作用*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "logBlockedOres": true,
    "logBlockedBiomes": true,
    "logBlockedGenerators": true,
    "logBlockedRecipes": true,
    "logBlockReplacements": true
  }
}
```

| 設定                   | 類型   | 預設   | 作用                                                                                      |
| ---------------------- | ------ | ------ | ----------------------------------------------------------------------------------------- |
| `logBlockedOres`       | 布林值 | `true` | `true`：每個模組和礦石類型第一次被阻止時記入日誌。`false`：不記錄任何內容                 |
| `logBlockedBiomes`     | 布林值 | `true` | `true`：依模組統計並記錄哪些生態域被阻止。`false`：不記錄任何內容                         |
| `logBlockedGenerators` | 布林值 | `true` | `true`：在每個模組和生成器第一次被封鎖時記錄。`false`：不記錄任何東西                     |
| `logBlockedRecipes`    | 布林值 | `true` | `true`：記錄每個模組被封鎖數量的統計。`false`：不記錄任何內容                             |
| `logBlockReplacements` | 布林值 | `true` | `true`：每次替換第一次發生時記入日誌，世界追上進度時再記一個總數。`false`：不記錄任何內容 |

`logBlockedOres`、`logBlockedBiomes`、`logBlockedRecipes` 和 `logBlockReplacements` 各自會在某樣東西第一次被擋下時記錄，讓你能看到封鎖規則實際攔到了什麼，而不必憑缺少的東西去猜。當某條規則似乎什麼都沒做，或做得太多時，它們是最先該開啟的東西。

資源包記錄錯誤時，操作員會在聊天中收到通知。模組設定也可以讓他們同時收到警告的通知：

| 選項              | 類別    | 預設    | 作用                                                                                                    |
| ----------------- | ------- | ------- | ------------------------------------------------------------------------------------------------------- |
| `tellOpsWarnings` | `packs` | `false` | `true`：操作員也會被告知一次哪些資源包記錄了警告，於其加入時，或警告一被記錄便通知。`false`：只通知錯誤 |

### 配方

*各群組的作用*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "blockRecipes": true,
    "recipeWhitelist": ["minecraft", "mypack"],
    "blockedRecipeMods": ["tconstruct"],
    "blockFurnaceRecipes": true,
    "furnaceWhitelist": ["minecraft", "mypack"],
    "blockedFurnaceMods": ["tconstruct"],
    "recipeMatch": "recipe"
  }
}
```

| 設定                  | 類型                         | 預設        | 作用                                                                                                                                                                                                                                                                      |
| --------------------- | ---------------------------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `blockRecipes`        | 布林值                       | `false`     | `true`：移除所有合成配方，只保留 `recipeWhitelist` 中模組的配方。白名單預設只有 `minecraft`，所以原版配方會保留，其他所有模組的配方都會被移除；要列出你自己資源包的命名空間，才能保留它的配方。CraftTweaker 和 GroovyScript 新增的配方一律保留。`false`：合成配方維持原樣 |
| `recipeWhitelist`     | 模組 id 清單                 | `minecraft` | 合成配方得以保留的模組                                                                                                                                                                                                                                                    |
| `blockedRecipeMods`   | 模組 id 清單                 | 無          | 合成配方被直接移除的模組，不論白名單怎麼寫                                                                                                                                                                                                                                |
| `blockFurnaceRecipes` | 布林值                       | `false`     | `true`：對熔爐配方做同樣的事，模組依產出的物品判定。`false`：不移除任何熔爐配方                                                                                                                                                                                           |
| `furnaceWhitelist`    | 模組 id 清單                 | `minecraft` | 熔爐配方得以保留的模組                                                                                                                                                                                                                                                    |
| `blockedFurnaceMods`  | 模組 id 清單                 | 無          | 熔爐配方被直接移除的模組                                                                                                                                                                                                                                                  |
| `recipeMatch`         | `recipe`、`output` 或 `both` | `recipe`    | 封鎖合成配方時，從哪裡判讀模組 id：配方本身的名稱、它所製作的物品，或兩者皆可，兩者皆可時只要任一符合就封鎖，只要任一在白名單中就放過                                                                                                                                     |

`blockRecipes` 和 `blockFurnaceRecipes` 會移除所有東西，只留下白名單中的模組。兩個白名單預設都只有 `minecraft`，所以原版配方會保留，其他所有模組的配方都會被移除；要列出你自己資源包的命名空間，才能保留它的配方。CraftTweaker 和 GroovyScript 新增的配方，不論白名單怎麼寫都一律保留。白名單是 `recipeWhitelist` 和 `furnaceWhitelist`；`blockedRecipeMods` 和 `blockedFurnaceMods` 則反過來，不論白名單怎麼寫，都會移除所指名模組的配方。`recipeMatch` 決定封鎖合成配方時，從哪裡判讀模組 id：`recipe`（預設）使用配方本身的名稱，`output` 使用它所製作的物品，`both` 則是任一符合就封鎖，任一在白名單中就放過。

#### 重新載入配方

*各群組的作用*

配方通常只在啟動時讀取一次。模組設定中有一項設定，可讓 `/rdplserver reload` 重新執行讀取：

| 選項      | 類別     | 預設    | 作用                                                                                                                                             |
| --------- | -------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------ |
| `recipes` | `reload` | `false` | `true`：`/rdplserver reload` 也會重新執行合成配方、熔爐與礦石字典的變更。其他模組或腳本新增的配方不會被更動。`false`：上述任何變更都需要重新啟動 |

取代整個配方的檔案仍需要重新啟動，日誌會記下其名稱。玩家需要重新登入，才能在配方書與 JEI 中看到更改後的配方。

另有幾項也要等待重新啟動：帶有 `kind` 的實體類型，以及帶有 `container` 的方塊或物品定義。日誌會記下每一個被新增、改變或移除的項目。生成器會在資源包掃描完成後立即再次執行，伺服器上安裝了本模組的玩家會自行重新整理自己那一側。開啟 `vanillaClients` 時，他們則不會。

---

[目錄](../../HOWTO.md#繁體中文) · [← 上一頁](09-control-1.md) · [下一頁 →](10-other-mods.md)
