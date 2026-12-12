[目錄](../../HOWTO.md#繁體中文) · [← 上一頁](05-creatures-and-hazards-1.md) · [下一頁 →](06-the-world-1.md)

## 工作訂單

*生物與危險*

`<namespace>/orders/*.json`

檔案名稱由你自行決定，只會讀取這個資料夾，多個檔案會疊加。一個檔案包含一份 `orders` 清單，旁邊還有三項作用於整個資源包的設定；由第一個設定它的檔案決定。

訂單是一項工作，由列為其接單者的實體變體為玩家完成：它們在訂單範圍內挖掘指定的方塊，或從其他箱子裡搬來指定的物品，再把所得放進訂單的箱子。每種開啟訂單的方式都能在原版用戶端上使用：

- **告示牌。** 在箱子上或箱子旁放一塊告示牌，在第一行寫上訂單的 `sign` 字詞。訂單就在該箱子處開啟，告示牌第二行顯示還需要多少物品。破壞告示牌或箱子會取消訂單。
- **工具。** 不潛行時，用訂單 `tool` 種類的工具對工人按右鍵。工人會收下工具，它原本拿著的工具會還給你，然後它會在自身範圍內最近的箱子處執行該訂單。
- **庫存箱。** 在鐵砧中把箱子改名為 `stockName` 並放下。它第一列的每個物品都會補滿一疊：工人從資源包中第一個 `haul` 訂單範圍內的其他箱子裡取來，沿用該訂單的接單者、優先順序和範圍。
- **村莊地塊。** 指定了 `orderSign` 的地塊會自己立起告示牌。箱子必須在告示牌正下方或旁邊，而且地塊的模板必須包含它。訂單 `takers` 所指的任何空閒工人（沒有被任何玩家僱用、也不在任何隊伍裡的工人）都可以接手，訂單也會像其他訂單一樣產生空閒工人。因為沒有玩家開啟它，所以不發放積分、戰利品或函數；設定 `standing` 可讓它保持開啟。字詞與任何訂單都不相符的告示牌，會在其區塊載入時記錄一則錯誤。在旋轉後的結構地圖地塊上，告示牌相對於整張地圖的佔地範圍放置，因此若部件小於其單元格，告示牌會偏移單元格大小減去部件寬度的距離。

```json
{
  "stockName": "Stock",
  "hire": "minecraft:emerald",
  "spawnCap": 1,
  "orders": [
    {
      "job": "mine",
      "blocks": "oreIron",
      "sign": "Mine",
      "tool": "pickaxe",
      "areaByTier": [8, 16, 24, 32],
      "limit": 64,
      "workers": 2,
      "priority": 1,
      "speed": 1.5,
      "wins": "mypack:ore_done",
      "points": 5,
      "loot": "mypack:miner_reward",
      "takers": ["mypack:miner", "team:Red", "tag:digger"]
    },
    {
      "job": "farm",
      "blocks": "cropWheat",
      "sign": "Farm",
      "tool": "hoe",
      "standing": 64,
      "area": 12,
      "takers": ["mypack:farmer"]
    },
    {
      "job": "haul",
      "blocks": "logWood",
      "sign": "Haul",
      "deliver": "chest",
      "takers": ["mypack:porter"]
    }
  ]
}
```

另外兩個訂單。第一個會讓工人遠離開啟者不得挖掘的土地。第二個只對獲得某項進度且屬於某隊伍的玩家開放，且只在冬季與主世界中開放。不符合條件的玩家會看到「你還不能開啟那個訂單」，訂單維持關閉。

```json
{
  "orders": [
    {
      "job": "mine",
      "blocks": "oreIron",
      "sign": "Mine",
      "tool": "pickaxe",
      "claims": "owner",
      "takers": ["mypack:miner"]
    },
    {
      "job": "gather",
      "blocks": "logWood",
      "sign": "Chop",
      "advancement": "mypack:foresters_guild",
      "anyTeam": true,
      "seasons": ["winter"],
      "dimensions": ["0"],
      "takers": ["mypack:logger"]
    }
  ]
}
```

`orders` 旁邊的設定：

| 鍵          | 必填 | 值       | 預設    | 作用                                                                                                                             |
| ----------- | ---- | -------- | ------- | -------------------------------------------------------------------------------------------------------------------------------- |
| `stockName` | 否   | 字串     | `Stock` | 讓放下的箱子成為庫存箱的名稱，不分大小寫。留空則關閉庫存箱                                                                       |
| `hire`      | 否   | 物品名稱 | 無      | 雇用閒置工人：不潛行時手持此物品對它按右鍵，它就歸你，物品會被消耗。閒置工人不屬於任何玩家或隊伍。中繼資料寫作 `minecraft:dye:4` |
| `spawnCap`  | 否   | 整數     | `1`     | 沒有工人前來時，一個訂單最多可在其箱子處生成多少工人。`0` 表示不生成                                                             |

訂單的鍵：

```json
{
  "job": "gather",
  "blocks": "oreIron",
  "wins": {
    "runs": "mypack:ore_done",
    "scriptFile": "scripts/ore_done.js",
    "args": { "bonus": 2 },
    "include": [ "scripts/lib/common.js" ]
  }
}
```

| 鍵                                                                                                            | 必填            | 值                                 | 預設     | 作用                                                                                                                                                                                                                                                             |
| ------------------------------------------------------------------------------------------------------------- | --------------- | ---------------------------------- | -------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `job`                                                                                                         | 是              | `gather`、`mine`、`farm` 或 `haul` |          | `gather` 和 `mine` 挖掘 `blocks` 指定的方塊（以方塊本身或其掉落物比對），只要有一面暴露在空氣或非完整方塊旁。`farm` 收穫成熟作物，並用其自身的種子補種。`haul` 把 `blocks` 指定的物品從其他箱子和容器搬進訂單的箱子                                              |
| `blocks`                                                                                                      | 是，`farm` 除外 | 礦物辭典名稱                       | 無       | 訂單想要的東西，例如 `oreIron`、`logWood` 或 `cropWheat`，不分大小寫。在 `farm` 訂單上，它只收穫會掉落該物品的作物                                                                                                                                               |
| `area`                                                                                                        | 否              | 整數                               | `16`     | 工作從箱子起延伸多遠，按每條軸的方塊數計                                                                                                                                                                                                                         |
| `areaByTier`                                                                                                  | 否              | 整數清單                           | 無       | 依工人工具的挖掘等級決定範圍：第一項用於無工具或等級 0，之後每級一項，超出清單的等級都用最後一項。會覆寫 `area`                                                                                                                                                  |
| `deliver`                                                                                                     | 否              | `chest` 或 `self`                  | `chest`  | `chest` 把收集到的東西送進訂單的箱子。`self` 把它留在工人自己的儲存空間裡，訂單在收集時計數                                                                                                                                                                      |
| `limit`                                                                                                       | 否              | 整數                               | `64`     | 訂單關閉前需要多少物品                                                                                                                                                                                                                                           |
| `standing`                                                                                                    | 否              | 整數                               | `0`      | 大於 `0` 時訂單永不關閉：它讓箱子裡保持這麼多物品，少了就工作。此時不會讀取 `limit`                                                                                                                                                                              |
| `wins`                                                                                                        | 否              | 函式 ID 或物件                     | 無       | 訂單完成時，以每位獲得獎勵的玩家身分執行：開啟訂單的玩家，或為隊伍開啟時該隊伍的每位線上成員。可接受函式 ID，或上方範例的物件形式，見控制章的任何定義中的腳本                                                                                                    |
| `points`                                                                                                      | 否              | 整數                               | `0`      | 訂單完成時記給每位獲得獎勵的玩家的點數，計入每個把 `points.order` 設為 `true` 的計分項。永不完成的訂單不支付任何點數                                                                                                                                             |
| `loot`                                                                                                        | 否              | 戰利品表                           | 無       | 訂單完成時，為每位獲得獎勵的玩家各抽取一次的戰利品表。物品進入其物品欄，物品欄已滿時掉落在其腳下                                                                                                                                                                 |
| `workers`                                                                                                     | 否              | 整數                               | `1`      | 同時處理該訂單的最多工人數                                                                                                                                                                                                                                       |
| `priority`                                                                                                    | 否              | 整數                               | `0`      | 閒置工人先接優先順序最高的開放訂單，其次是最近的                                                                                                                                                                                                                 |
| `takers`                                                                                                      | 是              | 清單                               |          | 誰可以處理它：變體名稱、`team:<team>` 表示計分板隊伍的任一成員，或 `tag:<tag>` 表示帶有該標籤的任一實體                                                                                                                                                          |
| `sign`                                                                                                        | 否              | 字串                               | 無       | 告示牌第一行上開啟該訂單的字詞，不分大小寫                                                                                                                                                                                                                       |
| `speed`                                                                                                       | 否              | 數字                               | `1`      | 乘上工人的挖掘速度。`2` 比拿同樣工具的玩家快一倍                                                                                                                                                                                                                 |
| `claims`                                                                                                      | 否              | `ignore` 或 `owner`                | `ignore` | `owner` 會讓工人跳過開啟訂單的玩家不得破壞的每個方塊或箱子：位於該玩家不是成員的認領範圍內，或區域的 `break` 規則拒絕破壞該方塊的地方。開啟者離線的認領視為關閉；由村莊地塊開啟的訂單沒有開啟者，因此會跳過所有被認領的方塊。`ignore` 則適用於方塊所在的任何地方 |
| `advancement`                                                                                                 | 否              | 進度名稱                           | 無       | 玩家獲得此進度後，才能開啟訂單（透過告示牌、工具或庫存箱）                                                                                                                                                                                                       |
| `team`, `objective` and `scoreAtLeast`, `dietAtLeast` and `dietCount`, `tag`, `notTeam`, `anyTeam`, `scoreOf` | 否              | 與配方鎖相同                       | 無       | 開啟者所需的身分條件，判定方式與配方鎖相同                                                                                                                                                                                                                       |
| `gate`                                                                                                        | 否              | 閘門鍵                             | 無       | 開啟者必須已解鎖此閘門                                                                                                                                                                                                                                           |
| `data`                                                                                                        | 否              | 玩家資料檢查                       | 無       | 開啟者必須符合的玩家資料，寫法與生成閘門的 `data` 相同                                                                                                                                                                                                           |
| `seasons` 與 `dimensions`                                                                                     | 否              | 列表                               | 無       | 訂單只會在這些季節與這些維度中開啟                                                                                                                                                                                                                               |
| `tool`                                                                                                        | 否              | 工具種類                           | 無       | 透過按右鍵把此訂單交給工人的工具種類，例如 `pickaxe`、`axe`、`shovel` 或 `hoe`。工具無法採集某方塊的工人會回箱子取一把這種工具                                                                                                                                   |

**工人如何工作。** 被接單者點名的變體，或在任一接單者是隊伍或標籤時的所有變體，閒置時每秒尋找一次工作。它會接下箱子位於自身範圍外加 32 格以內的最佳開放訂單，以租約持有，停止工作時租約失效，儲存和重新載入後租約仍然保留。挖掘耗時與手持工人工具的玩家相同，效率計入在內，幸運影響掉落；絲綢之觸則不計入。挖到的東西在變體有 `storage` 物品時放進其中，否則放進副手，絕不掉在地上。拿不下時，它會走到箱子把所有東西放進去。每挖一個方塊都會磨損工具，工具損壞的工人會回箱子取一把同種類的新工具，沒有則休息一分鐘。工人死亡時會掉落工具和手中的物品，其儲存內容像往常一樣只會灑出一次。`mobGriefing` 不會阻止它，因為這項工作是玩家要求的。

**誰為誰工作。** 開啟訂單的玩家在計分板隊伍中時，只有該隊伍的工人會接單。否則訂單歸該玩家所有，而工人歸第一個給它工作的玩家，無論是透過工具、透過 `hire`，或接下該玩家的訂單；此後它只處理該玩家的訂單。被隊伍中的玩家雇用或遞給工具的閒置工人會加入該隊伍。

**在箱子處生成。** 一個訂單十秒沒有工人時，會在其箱子旁生成一個它的變體接單者，每個訂單最多 `spawnCap` 個。生成的工人屬於訂單的隊伍或玩家。

## 曝露設定

*生物與危險*

`<namespace>/exposures/*.json`

檔案路徑即為危害的名稱，其死亡訊息取自語言鍵 `death.attack.rdpl.<file name>`。

由資源包定義的危害：指定的方塊、物品、維度、生態域、結構、洞穴區域、高度與季節，會讓站在這些方塊附近、攜帶這些物品或身處這些維度的玩家受到曝露，曝露分為多個等級，每個等級會施加效果與週期性傷害。危害也可以從附近的生物與玩家身上感染，或隨雨水降下（[傳染與天氣](#傳染與天氣)）。一個檔案定義一種危害，多種危害可同時運作。各鍵的預設值是 Immersive World 輻射所用的數值。

```json
{
  "blocks": [ "mypack:nuclear_waste=2", "mypack:uranium_ore" ],
  "items": [ "mypack:nuclear_waste", "#oreUranium=2" ],
  "dimensions": [ "-1" ],
  "biomes": [ "minecraft:desert=2", "#SANDY" ],
  "structures": [ "Village", "mypack:ruin=2" ],
  "caveRegions": [ "mypack:glowcave=2" ],
  "heights": [ "-64:0=2", "200:=1" ],
  "seasons": [ "summer", "winter=2" ],
  "seasonDimension": "mypack:skylands",
  "immunity": "mypack:antirad",
  "immuneItems": [ "mypack:hazmat_helmet", "#itemHazmat" ],
  "immuneTeams": [ "scientists" ],
  "onClear": "mypack:rad/clear",
  "scanInterval": 20,
  "range": 10,
  "sourcesForNextLevel": 4,
  "skipsCreative": true,
  "levels": [
    { "effect": "mypack:radiation_1", "onEnter": "mypack:rad/low", "damage": 4.0, "damageInterval": 160,
      "effects": [ { "potion": "minecraft:nausea", "duration": 0, "amplifier": 0, "ambient": false, "showParticles": false },
                   { "potion": "minecraft:hunger" } ] },
    { "effect": "mypack:radiation_2", "onEnter": "mypack:rad/high", "damage": 8.0, "damageInterval": 120,
      "effects": [ { "potion": "minecraft:nausea", "amplifier": 1 }, { "potion": "minecraft:hunger", "amplifier": 1 } ] }
  ]
}
```

`onClear` 與每個等級的 `onEnter` 也接受物件形式，此處兩者都示範：

```json
{
  "onClear": {
    "runs": "mypack:rad/clear",
    "scriptFile": "scripts/rad_clear.js",
    "args": { "sound": "mypack:geiger_off" }
  },
  "levels": [
    { "effect": "mypack:radiation_1", "onEnter": { "include": [ "scripts/lib/rad.js" ], "scriptFile": "scripts/rad_low.js" } }
  ]
}
```

| 鍵                    | 必填     | 值                                                | 預設             | 作用                                                                                                                                                                                                      |
| --------------------- | -------- | ------------------------------------------------- | ---------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `blocks`              | 十一選一 | 清單，內容為 `block` 或 `block=level`             |                  | 讓附近站立的玩家受到曝露的方塊。未寫等級時為 1                                                                                                                                                            |
| `items`               | 十一選一 | 清單，內容為 `item` 或 `item=level`               |                  | 讓在背包、副手、盔甲欄與 Baubles 欄中攜帶或穿戴這些物品的玩家受到曝露。名稱也可以是 `#ore`、`*`，或物品名稱在其他地方使用的任何形式                                                                       |
| `dimensions`          | 十一選一 | 清單，內容為 `dim` 或 `dim=level`                 |                  | 讓身處其中的任何玩家受到曝露的維度 id，或資源包維度檔案的 `namespace:name`                                                                                                                                |
| `biomes`              | 十一選一 | 清單，內容為 `biome` 或 `biome=level`             |                  | 讓站在其中的任何玩家受到曝露的生態域。`#` 代表 BiomeDictionary 的類型                                                                                                                                     |
| `environments`        | 十一選一 | 清單，內容為 `environment` 或 `environment=level` |                  | 開啟期間，讓該維度內任何玩家受到曝露的環境，名稱依維度檔案的寫法。`default` 也適用。未寫等級時為 1                                                                                                        |
| `structures`          | 十一選一 | 清單，內容為 `structure` 或 `structure=level`     |                  | 讓位於其內部的玩家受到曝露的結構。資源包結構會在 `range` 格範圍內生效                                                                                                                                     |
| `caveRegions`         | 十一選一 | 清單，內容為 `region` 或 `region=level`           |                  | 讓位於其中的玩家受到曝露的洞穴區域。只寫名稱時，採用本檔案的命名空間                                                                                                                                      |
| `heights`             | 十一選一 | 清單，內容為 `from:to=level`                      |                  | 讓位於其中的玩家受到曝露的 Y 軸高度區間。任一側留空則表示不設限                                                                                                                                           |
| `seasons`             | 十一選一 | 清單，內容為 `season` 或 `season=level`           |                  | 資源包維度季節循環中的季節，季節生效期間讓任何玩家受到曝露，名稱與維度的 `seasons.order` 中的相同。不寫等級時為 1。沒有季節的維度永遠不會符合                                                             |
| `seasonDimension`     | no       | dimension id or `namespace:name`                  | the player's own | `seasons` 所讀取季節循環的維度。省略此項則讀取玩家所在的維度                                                                                                                                              |
| `levels`              | 是       | 清單，內容為等級                                  |                  | 嚴重程度的階梯，第一項為等級 1。玩家取得任一來源所達到的最高等級                                                                                                                                          |
| `immunity`            | 否       | 藥水名稱                                          | 無               | 帶有此效果的對象完全不會受到曝露                                                                                                                                                                          |
| `immuneItems`         | 否       | 物品名稱清單                                      | 無               | 穿戴或手持其中任一物品（盔甲欄、雙手與 Baubles 欄）的實體完全不會受到曝露，與 `immunity` 相同。名稱也可以是 `#ore` 或 `*`。每個護甲部位指定一件即可，任一件都足夠。無法辨識的物品名稱會記錄為錯誤並略過。 |
| `immuneTeams`         | 否       | 計分板隊伍名稱清單                                | 無               | 這些隊伍的成員（套件中的隊伍檔案或 `/scoreboard teams`）不會受到曝露。無法辨識的隊伍名稱永遠不會符合。                                                                                                    |
| `onClear`             | 否       | 函式 ID 或物件                                    | 無               | 玩家的等級降到 0 時以該玩家身分執行，包括切換到創造模式時。可接受函式 ID，或上方範例的物件形式，見控制章的任何定義中的腳本。                                                                              |
| `scanInterval`        | 否       | 刻                                                | `20`             | 檢查周圍環境與物品欄的頻率                                                                                                                                                                                |
| `range`               | 否       | 方塊                                              | `10`             | 方塊曝露的影響範圍，球形                                                                                                                                                                                  |
| `sourcesForNextLevel` | 否       | 整數                                              | `0`              | 附近同一等級的來源達到此數量，就會使該等級再升高一級。`0` 表示關閉此功能                                                                                                                                  |
| `skipsCreative`       | 否       | 布林值                                            | `true`           | `true`：創造模式和旁觀模式的玩家不受影響。`false`：他們也會受影響                                                                                                                                         |

### 等級

*曝露設定*

每個等級：

| 鍵               | 必填 | 值               | 預設  | 作用                                                                                                                            |
| ---------------- | ---- | ---------------- | ----- | ------------------------------------------------------------------------------------------------------------------------------- |
| `effect`         | 是   | 藥水名稱         |       | 標記玩家處於該等級的效果。此效果的存在會觸發傷害，因此應使用資源包為此定義的效果                                                |
| `damage`         | 否   | 半顆心           | `0`   | 該等級持續期間，每隔 `damageInterval` 刻造成一次傷害。無視護甲                                                                  |
| `damageInterval` | 否   | 刻               | `160` | 該傷害的施加頻率                                                                                                                |
| `effects`        | 否   | 清單，內容為效果 | 無    | 一併施加的額外效果，格式與藥水類型相同。未設定 `duration` 時，持續時間隨掃描視窗                                                |
| `onEnter`        | 否   | 函式 ID 或物件   | 無    | 每當等級變為此等級時以該玩家身分執行，無論等級升高或降低。可接受函式 ID，或上方範例所示的物件形式，見控制章的任何定義中的腳本。 |

首次檢查在玩家加入後不顯示任何卡片：在等級 0 找到的玩家不受影響，因此不會執行 `onClear`；在高於 0 的等級找到的玩家，則會執行該等級的 `onEnter`。

免疫有三種形式，任一種都會讓攜帶者不受曝露：`immunity` 藥水、穿戴或手持的 `immuneItems` 之一，或屬於 `immuneTeams` 中的某個隊伍。等級變化時會執行新等級的 `onEnter`（函式 ID 或物件形式）；等級降到 0 時則執行 `onClear`。函式以權限等級 2 執行，@s 為該玩家，並且在該等級的標記效果套用之後執行。加入後的第一次檢查只設定起始等級而不觸發，因此進入時已處於曝露狀態的玩家在等級變化前不會執行任何內容；重生會保留等級。同一變化也會觸發 `exposure_level` 卡牌觸發器。

等級效果會比下一次掃描略晚結束，因此玩家離開後效果會自行消退。因曝露傷害而死亡時，訊息取自 `death.attack.rdpl.<file name>`，由資源包的語言檔案提供。

在玩家腳下成立的來源，每次掃描都會重新檢查，因此玩家一離開，曝露就立即結束。

### 傳染與天氣

*曝露設定*

另外兩種來源，寫在同一個檔案中。帶原者與受到曝露的帶有者會把危害傳給周圍的感染對象，而雨或雷雨會讓被淋到的玩家受到曝露。

```json
{
  "carriers": [ "minecraft:zombie_villager=2" ],
  "contagious": true,
  "catchers": [ "minecraft:player", "minecraft:villager" ],
  "contagionRange": 4,
  "contagionChance": 0.1,
  "contagionDuration": 1200,
  "weather": [ "rain", "thunder=2" ],
  "weatherDimensions": [ "0" ],
  "levels": [ { "effect": "mypack:sickness_1", "damage": 1.0 }, { "effect": "mypack:sickness_2", "damage": 2.0, "damageInterval": 80 } ]
}
```

| 鍵                  | 必填   | 值                                      | 預設               | 作用                                                                                              |
| ------------------- | ------ | --------------------------------------- | ------------------ | ------------------------------------------------------------------------------------------------- |
| `carriers`          | 十選一 | 清單，內容為 `entity` 或 `entity=level` |                    | 一律以該等級傳播危害的生物，或 `minecraft:player`。未指定等級則為 1                               |
| `contagious`        | 否     | 布林值                                  | `false`            | `true`：任何受到曝露的對象都會以其所處等級傳播危害。`false`：不會傳播                             |
| `catchers`          | 否     | 清單，內容為實體名稱                    | `minecraft:player` | 可被感染的對象。生物只會從帶原者與帶有者身上感染，不會從方塊、物品或天氣感染                      |
| `contagionRange`    | 否     | 方塊                                    | `4`                | 帶原者或帶有者的影響範圍，球形                                                                    |
| `contagionChance`   | 否     | `0` 到 `1`                              | `0.1`              | 每次掃描帶原者或帶有者時，範圍內每個感染對象被感染的機率                                          |
| `contagionDuration` | 否     | 刻                                      | `1200`             | 被感染的危害維持所感染等級的時間。再次感染會重新計時                                              |
| `weather`           | 十選一 | 清單，內容為 `kind` 或 `kind=level`     |                    | `rain` 讓被雨淋到的玩家受到曝露：頭頂為開闊天空，且位於會下雨的生態域。`thunder` 在暴風雨期間計算 |
| `weatherDimensions` | 否     | 清單，內容為 `dim`                      | 所有維度           | 天氣會造成曝露的維度 id，或資源包維度檔案的 `namespace:name`                                      |
| `inDimensions`      | no     | list of `dim`                           | every dimension    | 資料包維度檔案的維度 id 或 `namespace:name`。設定後，該檔案只會在這些維度中向玩家呈現             |

被感染的危害在掃描中算作多一個來源，與其他來源一樣取最高等級，`immunity` 同樣能防護。除非 `contagionRange` 與 `contagionChance` 都大於 `0`，且檔案列出 `carriers` 或設定 `contagious`，否則不會有任何傳播；而且只有在某個檔案這樣設定時，才會去檢查生物。

---

[目錄](../../HOWTO.md#繁體中文) · [← 上一頁](05-creatures-and-hazards-1.md) · [下一頁 →](06-the-world-1.md)
