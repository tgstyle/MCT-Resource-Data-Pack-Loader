[目錄](../../HOWTO.md#繁體中文) · [← 上一頁](03-blocks-and-items-2.md) · [下一頁 →](05-creatures-and-hazards.md)

# 合成、戰利品與交易

## 停用的方塊與物品

*合成、戰利品與交易*

`<namespace>/disabled/*.json`

檔案名稱由你決定，只有資料夾會被讀取，而且多個檔案可以疊加。

讓方塊和物品退出遊戲，但不取消註冊，所以世界會保留它們的 id，刪除該檔案就能讓一切恢復。原版、模組與資源包的內容一視同仁，資源包自己的方塊和物品也包括在內，被停用的方塊會連帶停用它的物品，被停用的物品也會連帶停用它的方塊。

```json
{
  "requires": ["thermal"],
  "names": ["thermal:tin_ore", "thermal:deepslate_tin_ore", "mekanism:salt*"],
  "namespaces": ["bigreactors"],
  "tags": ["forge:ores/tin"],
  "hideOnly": false,
  "untag": ["minecraft:stick"],
  "fluids": ["minecraft:water"]
}
```

| 鍵               | 必填 | 值                   | 預設    | 作用                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| ---------------- | ---- | -------------------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `names`          | 否   | 方塊與物品名稱的清單 | 無      | 要停用的內容。以 `*` 結尾的名稱會匹配所有以其餘部分開頭的名稱                                                                                                                                                                                                                                                                                                                                                                        |
| `namespaces`     | 否   | 模組 id 清單         | 無      | 該模組的所有方塊與物品                                                                                                                                                                                                                                                                                                                                                                                                               |
| `tags`           | 否   | 標籤名稱的清單       | 無      | 該名稱的物品標籤中的所有物品，以及方塊標籤中的所有方塊，且這兩個標籤隨後都會被清空。允許在前面加 `#`                                                                                                                                                                                                                                                                                                                                 |
| `hideOnly`       | 否   | `true` 或 `false`    | `false` | 設為 `true` 時，此檔案列出的內容只在 JEI 中隱藏。這些方塊與物品仍可合成、放置與使用                                                                                                                                                                                                                                                                                                                                                  |
| `untag`          | 否   | 方塊與物品名稱清單   | 無      | 載入時，將列出的物品從所有物品標籤中移除。它們仍留在遊戲中，不同於被停用的物品。名稱寫法與 `names` 相同                                                                                                                                                                                                                                                                                                                              |
| `hideCategories` | 否   | JEI 配方類型 id 列表 | 無      | 要隱藏的 JEI 配方分類，依 JEI 賦予該分類的 id 指定，例如熔爐配方的 `minecraft:smelting`。列出的每個分類及其配方都會從 JEI 與 HEI 中消失。每個檔案都會讀取，與 `hideOnly` 的值無關，且對遊戲本身沒有任何影響。不是合法 id、或沒有任何已載入外掛註冊的 id，會記錄為錯誤（"Disabled file hides JEI category"），該分類照常顯示。沒有 JEI 或 HEI 時不起作用。沒有停用檔案、只想隱藏分類的包，請改用[檢視檔](10-other-mods.md#配方檢視檔) |
| `fluids`         | 否   | 流體名稱清單         | 無      | 載入時，將列出的流體從所有流體標籤中移除。它們仍留在遊戲中                                                                                                                                                                                                                                                                                                                                                                           |
| `requires`       | 否   | 模組 id 清單         | 無      | 除非列出的模組全部已載入，否則會略過該檔案。`config:` 與 `file:` 項目的作用和其他各處相同                                                                                                                                                                                                                                                                                                                                            |

被停用的方塊或物品：

- 從所有創造模式分頁與搜尋分頁中消失，並在 JEI 中隱藏
- 沒有以它為產物或原料的配方：以它為結果的所有類型的配方都會被移除，包括合成、烹飪、切石與鍛造，只有它能填入的欄位所在的配方也一併移除。欄位還能放其他東西的配方會保留，而標籤欄位則隨標籤一起失去它
- 從所有物品標籤與方塊標籤中移除，改為列在 `resourcedatapackloader:disabled` 中
- 從所有戰利品抽取中剔除，包括箱子、生物與釣魚，也從方塊掉落物以及村民與流浪商人的交易中剔除，掉落出來的該物品堆疊會消失
- 無法放置、使用、揮動或撿起，玩家嘗試時手中的堆疊會被刪除
- 無論該物品的堆疊出現在哪裡都會被刪除：玩家的物品欄和終界箱在登入時以及之後每秒刪除，玩家打開任何容器時從該容器刪除，箱子和其他物品欄則在其區塊載入時刪除
- 會從已放置的世界中移除：隨著區塊載入，它的每個方塊都會變成空氣，其方塊實體也一併消失

若想把已放置的方塊換成別的東西而不是直接移除，請在世界範本中替它們寫一行 `blockReplacements`，例如 `thermal:tin_ore=minecraft:stone`，參見[取代](09-control-1.md#取代)。被取代流程換掉的方塊交由該流程處理。其他模組保存在自己機器內部的配方屬於那個模組，這裡無法觸及。從創造模式分頁與 JEI 中隱藏是在用戶端進行的，因此原版用戶端仍會列出該物品。設定中的 `content.disabled` 可以關閉這個資料夾。

若要清空一個標籤但讓其中的物品繼續留在遊戲中，請改用帶有 `"replace": true` 且 `"values": []` 為空的標籤檔案，參見[標籤](03-blocks-and-items-2.md#標籤)。

## 物品鎖

*合成、戰利品與交易*

`<namespace>/item_locks/*.json`

檔案名稱由你自行決定，只會讀取這個資料夾，多個檔案會疊加。在玩家取得進度之前，從該玩家的創造模式分頁、創造模式搜尋和 JEI 中隱藏物品。

```json
{
  "advancement": "mypack:deep_miner",
  "requires": ["thermalfoundation"],
  "names": ["minecraft:diamond_pickaxe", "mekanism:salt*"],
  "namespaces": ["tconstruct"],
  "tags": ["c:ingots/tin"]
}
```

| 鍵            | 必填 | 值               | 預設 | 作用                                                                                                                                             |
| ------------- | ---- | ---------------- | ---- | ------------------------------------------------------------------------------------------------------------------------------------------------ |
| `advancement` | 是   | `namespace:path` | 無   | 玩家必須取得的進度，之後這些物品才會對其顯示。沒有該進度的檔案對所有人保持鎖定，指定了沒有任何包定義的進度的檔案也一樣；日誌會在伺服器啟動時註明 |
| `names`       | 否   | 物品名稱的清單   | 無   | 要鎖定的內容。以 `*` 結尾的名稱會比對所有以其餘部分開頭的名稱                                                                                    |
| `namespaces`  | 否   | 模組 id 的清單   | 無   | 該模組的每個物品                                                                                                                                 |
| `tags`        | 否   | 物品標籤的清單   | 無   | 該標籤中的每個物品                                                                                                                               |
| `requires`    | 否   | 模組 id 的清單   | 無   | 除非每一個模組都已載入，否則會略過該檔案。`config:` 和 `file:` 項目的作用與其他地方相同                                                          |

被鎖定的物品會一直在玩家的創造模式分頁、創造模式搜尋和 JEI 中隱藏，直到該玩家取得進度。鎖依玩家分別生效，伺服器會告訴每個用戶端哪些鎖對該玩家已經開啟。鎖只改變清單所顯示的內容：使用上的限制由[配方鎖](#配方鎖)和 `anvils` 負責，而[停用的方塊與物品](#停用的方塊與物品)會讓物品對所有人退出遊戲。多個檔案會疊加，同時符合兩個檔案的物品需要兩個進度都具備。沒有選中任何物品的檔案會被略過，日誌會註明。設定中的 `content.itemLocks` 會關閉該資料夾。

## 物品重量

*搬運與移動*

`<namespace>/weights/*.json`

檔案名稱由你自行決定，只會讀取這個資料夾，多個檔案會疊加。為物品賦予攜帶重量與負重上限，玩家的負重超過上限後，移動速度會依階段下降。沒有載入任何重量時該功能關閉，設定中的 `content.weights` 設為 `false` 時，不論資源包載入什麼，都不計算重量。

```json
{
  "requires": ["thermalfoundation"],
  "unit": "kg",
  "default": 0.5,
  "limit": 120,
  "hardLimit": 1.25,
  "stackBudget": 64,
  "bonuses": [
    { "advancement": "mypack:pack_mule", "add": 40 },
    { "worn": ["mypack:strap_belt"], "add": 25 }
  ],
  "tiers": [
    { "above": 0.75, "speed": -0.10, "color": "FFFF00" },
    { "above": 1.0, "speed": -0.25, "sprint": false, "exhaustion": 0.01, "message": "mypack.weight.heavy",
      "effects": [ { "potion": "minecraft:mining_fatigue", "amplifier": 0 } ] },
    { "above": 1.25, "speed": -0.60, "sprint": false, "jump": false }
  ],
  "containerFactor": 1.0,
  "countContents": "rdpl",
  "wornFactor": 1.0,
  "creative": false,
  "tooltip": true,
  "hud": { "show": "tiers", "inventory": true, "anchor": "hotbar", "x": 0, "y": 0 },
  "items": [
    { "names": ["minecraft:iron_ingot", "minecraft:gold_ingot"], "weight": 0.9 },
    { "names": ["minecraft:cobblestone", "minecraft:stone_*"], "weight": 1.5 },
    { "tags": ["c:storage_blocks/iron"], "weight": 8 },
    { "namespaces": ["mypack"], "weight": 1 },
    { "names": ["minecraft:feather"], "weight": 0 }
  ]
}
```

| 鍵                | 必填 | 值                         | 預設    | 作用                                                                                                 |
| ----------------- | ---- | -------------------------- | ------- | ---------------------------------------------------------------------------------------------------- |
| `requires`        | 否   | 模組 id 的清單             | 無      | 除非每一個模組都已載入，否則略過此檔案。`config:` 和 `file:` 項目的作用與其他地方相同                |
| `unit`            | 否   | 字串                       | `""`    | 數字的單位標籤，例如 `kg`。最後一個設定它的檔案生效                                                  |
| `default`         | 否   | 0 或更大的數字             | `0`     | 沒有任何項目指定的物品的重量。`0` 會讓未指定的物品不計重量                                           |
| `limit`           | 否   | 大於 0 的數字              | 無      | 負重上限。沒有時只統計重量，不做限制                                                                 |
| `hardLimit`       | 否   | 大於 0 的數字              | 無      | 以 `limit` 的倍數表示的硬性上限（`1.1` 即 110%）。超過上限後，`hardLimitMode` 指定的取得方式會被拒絕 |
| `hardLimitMode`   | 否   | `pickup`、`take` 或 `both` | `both`  | 硬性上限拒絕哪種取得物品的方式，見下文                                                               |
| `stackBudget`     | 否   | 大於 0 的數字              | 無      | 將每個有重量的物品的堆疊數量降低為此值除以該物品重量的結果，見下文                                   |
| `stackBudgetMin`  | 否   | 1 到 64 的整數             | `1`     | `stackBudget` 設定的最低堆疊數量                                                                     |
| `bonuses`         | 否   | 加成項目的清單             | 無      | 每個項目在其條件成立時為上限增加對應數值，見下文                                                     |
| `tiers`           | 否   | 階段項目的清單             | 無      | 負重階段，見下文                                                                                     |
| `containerFactor` | 否   | 0 或更大的數字             | `1.0`   | 隨身容器中內容物計入的比例。容器自身的重量總是完全計入                                               |
| `countContents`   | 否   | `none`、`rdpl` 或 `all`    | `rdpl`  | 哪些隨身容器計入其內容物，見下文                                                                     |
| `wornFactor`      | 否   | 0 或更大的數字             | `1.0`   | 盔甲與 Curios 欄位計入的比例                                                                         |
| `creative`        | 否   | 布林值                     | `false` | `true`：創造模式玩家承受負重。`false`：不承受。旁觀者永遠不受影響                                    |
| `tooltip`         | 否   | 布林值                     | `true`  | `true`：物品提示框顯示重量，見下文。`false`：不顯示                                                  |
| `hud`             | 否   | 物件                       | 見下文  | 重量條與物品欄列，見下文                                                                             |
| `items`           | 否   | 物品項目的清單             | 無      | 每個物品或分組的重量，見下文                                                                         |

`items` 是一個項目清單。每個項目都要有 `weight`（0 或更大的數字，必填；沒有它的項目會被略過，並在日誌中留下一行記錄），以及至少一種選取物品的方式：`names`（與其他地方相同的格式：`namespace:name`，以及結尾的 `*` 表示所有以其前面部分開頭的名稱；方塊的名稱依其物品計重）、`namespaces`（該模組的每個物品）或 `tags`（物品標籤中的每個物品，寫作 `namespace:path`，不帶 `#`）。當多條規則符合同一個物品時，最具體的規則生效，順序如下：物品、方塊或覆寫檔案自身的 `weight` 鍵；`names` 項目；`tags`；`namespaces` 或結尾 `*` 的前綴；最後是 `default`。`oreDict` 鍵在此處不會被讀取，並會在日誌中記錄一條警告。

`bonuses` 是一個項目清單，每個項目在其條件成立期間為上限加上 `add`。`add` 是必填的數字，可以為負。`advancement`（`namespace:path`）在玩家取得該進度後成立，`worn`（物品名稱的清單）則在其中任一物品裝備於盔甲、副手或 Curios 欄位時成立。兩個條件都沒有的項目會被略過，並在日誌中註明。

`tiers` 是依 `above` 排序的階段清單，`above` 是 `limit` 的倍數（`0.75` 即 75%）。生效的是達到的最高階段，階段之間不疊加。每個階段包括：`above`（大於 0 的數字，必填）、`speed`（-1 到 0，預設 `0`，移動速度的變化，`-0.25` 即慢 25%）、`sprint`（布林值，預設 `true`，`false` 時禁止疾跑）、`jump`（布林值，預設 `true`，`false` 時禁止跳躍）、`exhaustion`（0 或更大的數字，預設 `0`，每秒額外增加的飢餓消耗）、`effects`（與食物效果相同的物件清單，玩家處於該階段期間持續生效，每 2 秒重新整理一次，粒子隱藏）、`color`（十六進位顏色，例如 `FF8800`，預設 `FFFFFF`，玩家處於該階段時重量條的顏色）、`message`（文字或語言鍵，玩家進入該階段時顯示在動作列上）。

玩家所見：`tooltip` 為 `true` 時，物品的提示框末尾會有一行灰色文字顯示其重量；若一疊有多個，還會顯示整疊的重量。攜帶的容器會額外加一行，顯示其內容物的重量。`hud` 接受 `show`（`never`、`tiers` 或 `always`，預設 `tiers`，即到達第一個階段後才顯示重量條）和 `inventory`（布林值，預設 `true`，在物品欄視窗下方顯示一行總重與上限）。`anchor`（`hotbar`、`top_left`、`top`、`top_right`、`left`、`center`、`right`、`bottom_left`、`bottom` 或 `bottom_right`，預設 `hotbar`）決定重量條的位置：快捷欄右側，或畫面的角落、邊緣、正中。`x` 和 `y`（整數，預設 `0`）再從該位置向右、向下偏移，負值則向左、向上。重量條在 `limit` 乘以 `hardLimit` 時滿格（沒有 `hardLimit` 時以 `limit` 為滿格），顏色取當前階段的 `color`。開啟設定項 `vanillaClients` 時，上述內容都不會繪製。

| 鍵              | 值      | 預設    | 作用                                                                     |
| --------------- | ------- | ------- | ------------------------------------------------------------------------ |
| `hud.actionBar` | boolean | `false` | `true`：玩家每次進入新的等級，動作列就會顯示其重量、上限、等級與移動速度 |

`hardLimit` 會拒絕讓玩家超過 `limit` 乘以 `hardLimit` 的物品。在 `pickup` 或 `both` 模式下，玩家只能撿起掉落物品堆中放得下的部分，其餘留在地上，並且動作列會提示太重了。在 `take` 或 `both` 模式下，會使玩家超過上限的點擊會被拒絕，什麼都不會移動：從箱子或其他容器中取出、合成或熔煉的產物，或者打開的隨身容器（依 `containerFactor` 比例計算，因此在 `1` 時永遠不會發生）。左鍵或 Shift 點擊依整個堆疊計重，右鍵點擊依其一半（無條件進位）計重，動作列會提示太重了。未檢查的情況：合成產物上的 Shift 點擊只計算第一次合成的重量，以及其他模組覆寫了 `mayPickup` 卻沒有呼叫原方法的槽位，例如許多模組儲存方塊所用的 NeoForge `SlotItemHandler`。`stackBudget` 會將每個有重量的物品的堆疊數量設為 `stackBudget` 除以其重量的結果（無條件捨去），但不會低於 `stackBudgetMin`，也不會高於物品自身的堆疊數量。擁有多個中繼資料重量的物品採用最重的那個；可損耗的物品、本來就只能堆疊為 1 的物品以及重量為 0 的物品保留其原有堆疊數量。之後 `/give` 等指令會拒絕超過新堆疊數量的數目。

計入負重的有：主物品欄與快捷欄、副手、游標上的物品堆、盔甲與 Curios 欄位（乘以 `wornFactor`）、用 RDPL 搬運功能攜帶的方塊，以及 `countContents` 允許的隨身容器。打開的箱子、終界箱和地面上的物品不計入。`countContents` 可取 `none`（只計容器物品本身）、`rdpl`（RDPL 袋與容器物品）或 `all`（還包括其他帶有物品的隨身物品，例如界伏盒或其他模組的背包，透過物品處理器、物品的方塊實體資料（帶有 `Items` 清單），或容器、捆綁包組件計入，最多巢狀 3 層）。`containerFactor` 決定容器內容物計入的比例。

數值以千分之一為單位保存。總量會在拾取、丟棄、合成、熔煉、使用、放置、打開和關閉容器、登入、重生、切換維度和取得進度時更新，並且每半秒也會檢查一次。無效的數值會記錄一條指明檔案的錯誤並被忽略。管理員可以用 `/rdplserver weight [player]` 查看玩家的總重量。速度是屬性修飾符，不需要用戶端模組，因此重量在原版用戶端上也能運作。

## 熔爐配方與燃料

*合成、戰利品與交易*

`<namespace>/furnace/*.json`

檔案名稱由你決定，只有資料夾會被讀取，而且多個檔案可以疊加。

新增與移除熔爐配方。移除時也會一併去掉對應的高爐、煙燻爐與營火配方，因為 1.12.2 把所有烹飪配方都放在同一份熔爐清單裡；新增則只新增熔爐配方。

```json
{
  "remove": [
    "minecraft:iron_ingot",
    { "input": "minecraft:gold_ore" },
    { "input": "minecraft:iron_ore", "result": "minecraft:iron_ingot" }
  ],
  "add": [
    { "input": "mypack:ruby_ore", "output": "mypack:ruby", "count": 2, "experience": 1.0 }
  ]
}
```

`add` 底下的項目：

| 鍵           | 必填 | 值       | 預設  | 作用                                                                                                               |
| ------------ | ---- | -------- | ----- | ------------------------------------------------------------------------------------------------------------------ |
| `input`      | 是   | 物品名稱 | 無    | 放入什麼                                                                                                           |
| `output`     | 是   | 物品名稱 | 無    | 產出什麼                                                                                                           |
| `count`      | 否   | 整數     | `1`   | 產出多少個                                                                                                         |
| `experience` | 否   | 數字     | `0.0` | 每燒煉一個物品獲得的經驗值，最多一點：1.0 或更高時，每取出一個物品給一點，所以 `count` 為 2 就給兩點。鐵礦石給 0.7 |

如果某個輸入已經有配方可以燒煉，那麼針對它的新增會被忽略，日誌會指出擋路的那條配方，這與 1.12.2 一致；要取代它，請在同一檔案或更早的檔案中先把那條配方移除。

`remove` 底下的項目可以是單純的物品名稱，這會移除所有產出它的配方，也可以是指明 `input`、`result` 或兩者以縮小範圍的物件。兩者都沒有指明的移除項會被略過，日誌會說明這一點。

檔案依載入順序生效，每個檔案先執行移除再執行新增。因此後面檔案中的移除也會去掉更早檔案所做的新增，但永遠影響不到排在它之後的新增。新增的配方算作其產物所屬模組的熔爐配方，所以 `blockFurnaceRecipes` 和 `blockedFurnaceMods` 會像對待其他配方一樣封鎖它。

`<namespace>/fuels/*.json`

檔案名稱由你決定，只有資料夾會被讀取，而且多個檔案可以疊加。

```json
{
  "fuels": [
    { "item": "mypack:ruby_coal", "burnTime": 2400 },
    { "tag": "forge:gems/ruby", "burnTime": 800 }
  ]
}
```

| 鍵         | 必填   | 值             | 預設 | 作用                       |
| ---------- | ------ | -------------- | ---- | -------------------------- |
| `item`     | 二選一 | 物品名稱       | 無   | 會燃燒的物品               |
| `tag`      | 二選一 | 標籤 id        | 無   | 該標籤中的所有物品都會燃燒 |
| `burnTime` | 是     | 整數，單位為刻 | `0`  | 煤炭是 1600，木板是 300    |

## 配方移除

*合成、戰利品與交易*

`<namespace>/recipe_removals/*.json`

檔案名稱由你決定，只會讀取資料夾，多個檔案會疊加。刪除配方。只要任一選擇條件符合某個配方，或在 `match` 設為 `all` 時檔案列出的每個鍵都符合它，它就會被刪除。相同的鍵也會用於所有指定配方的檔案：移除、替換的 `recipes` 與 `except` 物件、改寫、剩餘物、轉移，以及配方鎖。

```json
{
  "names": ["minecraft:bow", "thermal:*"],
  "namespaces": ["tconstruct"],
  "outputs": ["minecraft:diamond_sword", "#c:ingots/copper"],
  "inputs": ["minecraft:string", "#minecraft:planks"],
  "regex": ["^minecraft:.*_slab$"],
  "types": ["minecraft:smelting", "create:milling"],
  "groups": ["planks"]
}
```

當 `match` 設為 `all` 時，檔案只會刪除符合其列出的每個鍵的配方。此例會刪除以線為原料的弓：

```json
{
  "match": "all",
  "outputs": ["minecraft:bow"],
  "inputs": ["minecraft:string"]
}
```

使用 `all` 時，列出的 `types` 即為其他鍵所判定的配方類型，因此這一項會刪除每種類型中被指定的配方：

```json
{
  "match": "all",
  "types": ["*"],
  "names": ["mypack:old_gear", "mypack:old_tools"]
}
```

| 鍵                | 必需 | 值             | 預設值  | 作用                                                                                                                                                                                                                                                              |
| ----------------- | ---- | -------------- | ------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`        | 否   | 字串清單       | 無      | 必須存在的模組 id、包命名空間或 `config:` 選項，與任何定義中的寫法相同                                                                                                                                                                                            |
| `includeScripted` | 否   | 布林值         | `false` | `true`：此檔案也會刪除下方列出的保留配方，並對每種配方類型判定每個鍵；`false`：保留這些配方                                                                                                                                                                       |
| `names`           | 否   | 清單           | 無      | 要刪除的配方名稱。結尾的 `*` 符合所有以該文字開頭的名稱                                                                                                                                                                                                           |
| `namespaces`      | 否   | 清單           | 無      | 這些命名空間的所有配方                                                                                                                                                                                                                                            |
| `outputs`         | 否   | 物品名稱清單   | 無      | 合成其中任一物品的所有配方。以 `#` 開頭的名稱是物品標籤，符合產出屬於該標籤的所有配方                                                                                                                                                                             |
| `inputs`          | 否   | 物品名稱清單   | 無      | 含有能符合其中任一物品之原料的所有配方。以 `#` 開頭的名稱是物品標籤                                                                                                                                                                                               |
| `regex`           | 否   | 文字清單       | 無      | Java 正規表示式，符合配方名稱的任何部分（是找到符合，不是整體符合；用 `^` 和 `$` 錨定），例如 `minecraft:oak_.*`                                                                                                                                                  |
| `types`           | 否   | 清單           | 無      | 配方類型 id，例如 `minecraft:smelting`，不可用序列化器 id（如 `minecraft:crafting_shaped`）。無論哪個模組註冊了該類型，該類型的所有配方都會被刪除。結尾的 `*` 符合所有以其前面文字開頭的類型，因此 `create:*` 是 Create 的所有類型，單獨的 `*` 是所有類型         |
| `groups`          | 否   | 文字清單       | 無      | 每個 `group` 字串為其中之一的配方                                                                                                                                                                                                                                 |
| `paths`           | 否   | 路徑清單       | 無      | 用於食材或產物位於不尋常 JSON 鍵下的配方類型。每個路徑都是從配方 JSON 頂層起算的點分路徑，例如 `ingredients.0.item` 或 `results.0.id`；`inputs` 與 `outputs` 也會讀取其中找到的物品，因此沒有其中之一時，`paths` 不會選取任何配方。路徑中有空段時會記錄日誌並略過 |
| `match`           | 否   | `any` 或 `all` | `any`   | `any`：任一列出的鍵命中時選取配方。`all`：僅當每個列出的鍵都命中時才選取；同一鍵內，其任一值即足夠。其他值會記入一行日誌，且不選取任何配方。每個檔案各自保留其 `match`                                                                                            |

`names`、`namespaces`、`regex`、`outputs`、`inputs`、`groups` 與 `paths` 只判定合成配方；`types` 判定每一種配方類型。指定物品標籤的選擇條件會在標籤載入完成後生效，比配方晚一步。由 KubeJS 等腳本產生的配方會被保留；帶有 `includeScripted` 且設為 `true` 的檔案也會一併刪除這些配方。選擇條件無法讀取的配方會被略過並記錄一行日誌，`Recipe <recipe> cannot be read by a recipe selector, skipping it: <reason>`，且不會被選取。沒有選擇條件可讀取之物品、標籤或 id 的配方類型會記錄一次日誌，而 `paths` 即是讓它可讀的方法。

## 配方替換

*合成、戰利品與交易*

`<namespace>/recipe_swaps/*.json`

檔案名稱由你決定，只有資料夾會被讀取，而且多個檔案可以疊加。把一種物品替換成另一種，作用於合成配方和燒煉配方，不必逐一手動修改配方。

```json
{
  "requires": ["thermal"],
  "swaps": [
    {
      "from": { "names": ["minecraft:cobblestone", "thermal:tin_ingot"], "tags": ["c:ingots/tin"] },
      "to": "minecraft:iron_ingot"
    },
    {
      "from": { "names": ["minecraft:string"] },
      "to": "thermal:cured_rubber",
      "output": true,
      "recipes": { "names": ["minecraft:bow", "thermal:*"], "namespaces": ["tconstruct"], "outputs": ["minecraft:crossbow"] },
      "except": { "types": ["minecraft:smelting"] }
    }
  ]
}
```

只設定 remainder 而不設定 swaps 的檔案：

```json
{
  "recipes": { "names": ["minecraft:mushroom_stew"] },
  "remainder": [
    { "ingredient": "minecraft:potion", "returns": "minecraft:glass_bottle" }
  ]
}
```

| 鍵          | 必需                                                                                 | 值                  | 預設值 | 作用                                                                                                                                                                                                                                                                                     |
| ----------- | ------------------------------------------------------------------------------------ | ------------------- | ------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`  | 否                                                                                   | 清單，內容為模組 id | 無     | 只有這些模組全部載入時才會讀取該檔案                                                                                                                                                                                                                                                     |
| `swaps`     | 是，除非檔案有 `remainder`、`transfer`、`template`、`edit`、`script` 或 `scriptFile` | 清單                | 無     | 替換項目，依序套用                                                                                                                                                                                                                                                                       |
| `remainder` | 否                                                                                   | 清單                | 無     | 同時設定 `recipes` 物件且不設定 `swaps` 的檔案，用來指定所選合成配方在格子中留下的物品：每個項目有 `ingredient`（物品名稱或以 `#` 開頭的物品標籤）和 `returns` 物品。每個被消耗的 `ingredient` 都會留下 `returns`，取代它原本留下的物品。`recipes` 接受[配方移除](#配方移除)中的選擇條件 |
| `transfer`  | 否                                                                                   | 物件                | 無     | 同時設定 `transfer` 與 `recipes` 物件且不設定 `swaps` 的檔案，會讓所選合成配方把格子中的資料帶到結果上，如下方「傳遞」所述                                                                                                                                                               |

`swaps` 下的項目：

| 鍵         | 必需 | 值                  | 預設值   | 作用                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| ---------- | ---- | ------------------- | -------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `from`     | 是   | 物件                | 無       | 被替換的內容：`names`（結尾的 `*` 符合所有以該文字開頭的名稱）、`namespaces` 和 `tags`，其鍵與[停用的方塊與物品](#停用的方塊與物品)相同                                                                                                                                                                                                                                                                                                                   |
| `to`       | 是   | 物品名稱或 `#` 標籤 | 無       | 替換後的物品，例如 `minecraft:iron_ingot`，或以 `#` 寫的物品標籤，例如 `#c:ingots/iron`。使用標籤時，配方中放置被替換物品的每個格子都會變成該標籤，因此任何成員都可接受。標籤不能作為配方的產出：若 `output` 或結果路徑會以標籤取代產出，則該產出保持不變，日誌會說明。`to` 不是有效的物品或標籤名稱時會跳過該項目，標籤不存在時也一樣                                                                                                                    |
| `output`   | 否   | 布林值              | `false`  | `true`：當 `from` 是配方的產出時，也一併替換。`false`：只在 `from` 是材料時替換。數量維持不變，舊產出的元件會被捨棄                                                                                                                                                                                                                                                                                                                                       |
| `recipes`  | 否   | 物件                | 所有配方 | 將替換限定在其選擇條件所挑出的合成配方內，鍵與 `match` 同 [配方移除](#配方移除)。`recipes.types` 為配方類型 id，例如 `minecraft:smelting`。列出 `types` 的範圍也會涵蓋這些類型的配方，搜尋時透過其 JSON 進行。帶有 `recipes` 的項目不影響燒煉配方，除非其範圍列出該類型                                                                                                                                                                                   |
| `types`    | 否   | 配方類型列表        | 無       | 替換還會涉及的配方類型，依配方的 JSON `type` 字串指定，例如 `minecraft:smoking` 或某個模組自己的類型。結尾的 `*` 比對所有以其前面文字開頭的類型，因此 `create:*` 是 Create 的所有類型，單獨的 `*` 是所有類型。`*` 出現在其他位置，或名稱不合法，會記錄並略過。列出類型的配方透過其 JSON 搜尋，而不是依類型解析                                                                                                                                            |
| `except`   | 否   | 物件                | 無       | 排除所選的配方。可用的鍵與 `recipes` 相同，包括 `types`                                                                                                                                                                                                                                                                                                                                                                                                   |
| `to` + NBT | 否   | 字串                | 無       | `to` 的名稱後可帶 NBT，如 `mod:sword{Tier:2}`。替換後的格子只接受帶有該 NBT 的物品，替換後的產物也帶有它。1.12.2 上不更動熔爐的輸入。在 1.21.1 和 26.x 上，每個元件必須完全一致                                                                                                                                                                                                                                                                           |
| `paths`    | 否   | 路徑列表            | 無       | 需要 `types`。將這些類型的配方中的搜尋限定在這些位置，每個位置都是從配方 JSON 頂層開始的點分路徑，例如 `ingredients.0.item` 或 `results.0.id`。配方中缺少的路徑會悄悄略過。路徑中有空的部分會記錄並略過。沒有 `types` 的路徑會記錄為 `has paths but no types, ignoring its paths`。任一部分含有 `result` 或 `output` 的路徑會被視為產物，即使 `output` 為 `false` 也會被替換。省略時搜尋配方的每個部分，鍵中含有 `result` 或 `output` 的部分遵循 `output` |

替換後無法解析的配方會保持原樣，日誌寫著 `Left <recipe> alone, its swapped form does not parse`。在替換項目中，`recipes.types` 與 `except.types` 為配方類型 id，而替換本身的 `types` 為配方的 JSON `type` 字串；改寫檔頂層的 `types` 同樣是 JSON `type` 字串。

只接受 `from` 物品的槽位會變成 `to`。同時接受其他物品的槽位會保留那些物品並同時接受 `to`，但會失去其標籤，因此之後加入該標籤的物品不會在此處被取用。`from` 物品會作用於以包含它的標籤書寫的槽位，`from` 標籤則會作用於指定了其中某個物品的槽位。

寫成 `#tag` 的 `to` 是標籤替換，而不是物品替換。原本接受被替換物品的每個槽位改為接受該標籤；同時接受其他物品的槽位保留那些物品，並加入該標籤。本身就寫成標籤的槽位保持不動，日誌會說明。

如果 `to` 也被自身的 `from` 比對到，它會保留：`from` 中的其他物品會被替換，只含 `to` 的欄位保持不變。當 `to` 已經是另一個同類配方的輸入時（熔爐、高爐、燻爐或營火），燒煉輸入不會被替換，日誌會指出該配方。

替換會在載入時改寫配方檔案，因此每次 `/reload` 都會重新執行。配方移除和配方封鎖依替換前的產出判定配方，與 1.12.2 一致；[停用的方塊與物品](#停用的方塊與物品)、[熔爐檔案](#熔爐配方與燃料)和[配方鎖](#配方鎖)看到的是替換後的配方。

合成與燒煉配方，以及 `types` 中指定類型的每個配方，都會被改寫。其他類型且指向被替換物品的配方維持不變，日誌會以一個範例配方說明其類型一次。日誌隨後統計：`Replaced N ingredient(s) and N result(s) in N recipe(s)`，若有任何配方被留下，還會顯示 `Left N recipe(s) alone`。由腳本模組產生的配方不會被改寫，日誌會說明。

傳遞：讓結果保留一種原料的完整資料，並取得另一種原料部分資料的檔案：

```json
{
  "recipes": { "names": ["mypack:enchant_armor"] },
  "transfer": { "from": "armor", "take": ["enchantments"], "source": "book" }
}
```

| 鍵       | 必需 | 值                                        | 預設值 | 作用                                                                                                                                                                                            |
| -------- | ---- | ----------------------------------------- | ------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `from`   | 是   | `armor`、`tool`、`weapon`、物品或 `#標籤` | 無     | 結果完整保留其資料（包括損耗值）的原料。`armor` 比對可穿戴於盔甲格的物品，`tool` 比對鎬、斧、鏟、鋤或剪刀，`weapon` 比對劍或弓；物品名稱或 `#` 物品標籤則比對該物品                             |
| `source` | 是   | `book`、物品或 `#標籤`                    | 無     | `take` 的各部分取自的原料。`book` 是附魔書，其儲存的附魔視為它的附魔                                                                                                                            |
| `take`   | 是   | 清單                                      | 無     | 取自 `source` 的部分：`enchantments` 合併到結果上，等級較高者勝出，結果無法承載或與已有附魔衝突的附魔會被略過，與鐵砧相同；`name` 設定自訂名稱；`damage` 設定損耗值；`nbt` 合併該物品的自訂資料 |

格子中第一個符合的原料會用於每一項，兩者必須是不同的格位。配方會被包裝，因此結果格的預覽、一般點擊與 shift 點擊給出的結果相同，原版用戶端看到的是它所包住的那個配方。日誌會統計：`Gave N crafting recipe(s) a transfer`。

配方改寫：`recipe_swaps` 中的檔案若含有 `template`、`edit`、`script` 或 `scriptFile`，可單獨使用或任意組合，會依配方的 JSON 改寫配方，且不需要 `swaps`。它涵蓋 `recipes` 限制與 `types` 清單所指定的配方；兩者都給出時，配方必須同時符合兩者。只有 `script` 或 `scriptFile` 而沒有 `swaps` 的檔案會被接受。檔案若同時有 `swaps`，這些替換仍會套用，腳本也會照常執行。

```json
{
  "types": ["minecraft:smelting", "minecraft:blasting"],
  "recipes": { "namespaces": ["minecraft"], "regex": ["_ore$"] },
  "edit": [
    { "op": "multiply", "path": "cookingtime", "by": 0.5, "round": "down" },
    { "op": "set", "path": "experience", "value": 1.0 }
  ]
}
```

```json
{
  "recipes": { "names": ["mypack:iron_rod"] },
  "template": {
    "type": "minecraft:crafting_shapeless",
    "ingredients": [{ "item": "{result.id}" }],
    "result": { "id": "mypack:rod_bundle", "count": "{result.count}" }
  }
}
```

```json
{
  "recipes": { "names": ["minecraft:stick"] },
  "script": "(function (text) { var recipe = JSON.parse(text); recipe.result.count = 8; return recipe; })"
}
```

| Key            | Required            | Value        | Default | What it does                                                                                                                                                                                                                                                                                                                                                                                                      |
| -------------- | ------------------- | ------------ | ------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`     | 否                  | 模組 id 列表 | 無      | 只有列出的每個模組都已載入時才讀取該檔案                                                                                                                                                                                                                                                                                                                                                                          |
| `recipes`      | 與 `types` 二選一   | 物件         | 無      | 挑選配方，鍵與 `match` 同 [配方移除](#配方移除)：`names`（結尾的 `*` 符合所有以該文字開頭的名稱）、`namespaces`，以及 `regex`，即一份對整個配方 id（例如 `minecraft:iron_ingot`）進行測試的運算式清單，id 中任一位置符合即算數。此外還有 `outputs`、`inputs`、`groups`、`types` 與 `paths`。`recipes.types` 為配方類型 id，而下方檔案層級的 `types` 為配方的 JSON `type`。不合法的 `regex` 會記錄日誌，檔案被略過 |
| `types`        | 與 `recipes` 二選一 | 清單         | 無      | 配方的 JSON `type` 字串，結尾可加 `*` 作為前綴比對，與替換的 `types` 相同                                                                                                                                                                                                                                                                                                                                         |
| `template`     | 否                  | 物件         | 無      | 配方變為該物件。每個字串中的 `{path}` 會被替換為舊配方在該點分路徑上的內容，例如 `{result.id}` 或 `{ingredients.0.item}`。只含一個佔位符的字串按原樣取值，可以是數字、文字、物件或清單。較長文字中的佔位符必須對應單一值，否則該配方保持不動，日誌會說明原因。舊配方缺少的路徑會使該配方保持不動。不是物件的模板會記錄日誌並忽略。模板沒有條件時，保留配方原有的條件                                              |
| `edit`         | 否                  | 清單         | 無      | 依序對配方做出的修改，見下文                                                                                                                                                                                                                                                                                                                                                                                      |
| `script`       | 否                  | 文字         | 無      | 修改每個符合配方的 JavaScript，見下文。不能與 `scriptFile` 同時使用                                                                                                                                                                                                                                                                                                                                               |
| `scriptFile`   | 否                  | 路徑         | 無      | 相同用途，為同一命名空間下 `scripts/` 中以 `.js` 結尾的路徑，見[腳本](09-control-1.md#腳本)                                                                                                                                                                                                                                                                                                                       |
| `before_swaps` | 否                  | 布林值       | `false` | `true`：改寫在物品替換之前執行。`false`：在其之後執行                                                                                                                                                                                                                                                                                                                                                             |

| `edit` 鍵 | 必填                    | 值        | 預設      | 作用                                                                                                                                                                 |
| --------- | ----------------------- | --------- | --------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `op`      | 是                      | 文字      | 無        | `set` 把 `value` 放到 `path`，路徑缺失時會新增，前提是其上一層已存在。`replace` 把 `value` 放到 `path`，並且要求該路徑已存在。`multiply` 把 `path` 處的數字乘以 `by` |
| `path`    | 是                      | 點分路徑  | 無        | 配方 JSON 中的位置，例如 `cookingtime`、`result.count` 或 `ingredients.0.item`。路徑中有空的部分會記錄並略過該修改                                                   |
| `value`   | `set` 和 `replace` 必填 | 任意 JSON | 無        | 要放入的內容。缺少 `value` 會記錄並略過該修改                                                                                                                        |
| `by`      | `multiply` 必填         | 數字      | 無        | 倍數。缺少或非數字的 `by` 會記錄並略過該修改                                                                                                                         |
| `round`   | 否                      | 文字      | `nearest` | 對整數執行 `multiply` 時：`nearest`、`down` 或 `up`。正數絕不會捨入為 0，而是變為 1。寫有小數點的數字保持為小數。其他值會記錄日誌，並使用 `nearest`                  |

改寫腳本對每個符合的配方執行一次，在檔案的 `edit` 清單與 `template` 之後執行。腳本必須求值為一個函式，因此要像範例那樣用括號包起來。函式只接收配方 JSON 的文字，別無其他，回傳 JSON 文字或物件，該回傳值即成為配方。函式回傳 null 或什麼也不回傳、回傳的不是 JSON 物件、回傳的配方無法解析，或函式失敗時，配方保持腳本執行前的樣子。腳本失敗或執行超過 50 毫秒後，直到下一次重新載入前都不會再呼叫，因此該檔案的其他配方保持原樣。每個檔案在每次重新載入時，每種情況只記錄一次日誌： `The script of recipe rewrite file <file> <why> (first seen on <recipe>), keeping each such recipe as it was before the script`, with `<why>` being `failed: <message>`, `returned null`, `returned text that is not JSON`, `returned JSON that is not an object` or `returned a recipe that does not parse`. A file with both `script` and `scriptFile` is logged as `Recipe rewrite file <file> has more than one of script and scriptFile, ignoring both`; its `edit` list and `template` still apply.

無法套用的修改（因 `replace` 或 `multiply` 的路徑缺失，或其值不是數字）會使該配方保持不動，日誌會說明是哪一個。改寫後無法解析的配方保持原樣，日誌寫著 `Left <recipe> alone, its rewritten form from <file> does not parse`。`op` 不是上述三者之一、或沒有 `path` 的修改會記錄日誌並略過。日誌彙總為 `Edited N recipe(s) and rewrote N recipe(s) from a template`。`recipe_swaps` 中既沒有 `swaps`、`template`、`edit`、`remainder`，也沒有 `transfer` 的檔案，會記錄為沒有 swaps 陣列。在 `recipes` 設定中把 `swaps` 設為 `false`，會同時關閉改寫與替換。由腳本模組產生的配方不會被改寫，日誌會說明這一點。

## 配方鎖

*合成、戰利品與交易*

`<namespace>/recipe_locks/*.json`

檔案名稱由你自行決定，只會讀取這個資料夾，多個檔案會疊加。在玩家取得進度之前，讓合成配方保持鎖定。

```json
{
  "advancement": "mypack:deep_miner",
  "team": "miners",
  "objective": "kills",
  "scoreAtLeast": 5,
  "names": ["minecraft:diamond_pickaxe", "thermalfoundation:*"],
  "namespaces": ["tconstruct"],
  "outputs": ["minecraft:diamond_sword", "#c:ingots/copper"],
  "regex": ["^tconstruct:.*_pickaxe$"],
  "inputs": ["#minecraft:planks"],
  "groups": ["planks"],
  "match": "any",
  "tooltip": "Reserved for the miners team"
}
```

| 鍵                          | 必填 | 值               | 預設  | 作用                                                                                                                                                                                                                                   |
| --------------------------- | ---- | ---------------- | ----- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `advancement`               | 否   | `namespace:path` | 無    | 玩家合成這些配方所需的進度。一個鎖需要它或一項身分條件（`team`，或 `objective` 加 `scoreAtLeast`）；兩者都設定時，玩家需要同時滿足。兩者都沒有的檔案會被略過，日誌會註明                                                               |
| `team`                      | 否   | 文字             | 無    | 玩家必須所在的計分板隊伍                                                                                                                                                                                                               |
| `objective`、`scoreAtLeast` | 否   | 文字，整數       | 無    | 玩家在該計分項上的分數至少要達到此值。兩者都需要                                                                                                                                                                                       |
| `names`                     | 否   | 清單             | 無    | 要攔下的配方名稱。結尾的 `*` 會比對所有以該文字開頭的名稱，例如 `thermalfoundation:*`                                                                                                                                                  |
| `namespaces`                | 否   | 清單             | 無    | 這些命名空間的所有配方                                                                                                                                                                                                                 |
| `outputs`                   | 否   | 物品名稱清單     | 無    | 合成其中任一物品的所有配方。以 `#` 開頭的名稱是物品標籤，符合產出屬於該標籤的所有配方                                                                                                                                                  |
| `inputs`                    | 否   | 物品名清單       | 無    | 含有任一此類物品可作為食材之配方的所有配方。以 `#` 開頭的名稱為物品標籤                                                                                                                                                                |
| `groups`                    | 否   | 文字清單         | 無    | 每個 `group` 字串為其中之一的配方                                                                                                                                                                                                      |
| `types`                     | 否   | 清單             | 無    | 配方類型 id，例如 `minecraft:smelting`，不可用序列化器 id。結尾的 `*` 符合所有以其前面文字開頭的類型                                                                                                                                   |
| `paths`                     | 否   | 路徑清單         | 無    | 用於食材或產物位於不尋常 JSON 鍵下的配方類型，與 [配方移除](#配方移除) 相同；它會擴充 `inputs` 與 `outputs`，單獨使用時不選取任何配方                                                                                                  |
| `match`                     | 否   | `any` 或 `all`   | `any` | `any`：任一列出的鍵命中時，配方即被鎖定。`all`：僅當每個列出的鍵都命中時才鎖定；同一鍵內，其任一值即足夠。其他值會記入一行日誌，且不選取任何配方，因此該檔案會被略過。每個檔案各自保留其 `match`                                       |
| `tooltip`                   | 否   | 文字             | 無    | 加在此檔案透過 `outputs` 所選物品之工具提示中的一行，當玩家的隊伍或客戶端持有的某個分數未通過此鎖時顯示。工具提示只知道物品，不知道配方，因此將 `match` 設為 `all` 時，只有列出 `outputs` 而沒有其他鍵的鎖會顯示它，不過合成仍會被阻擋 |
| `regex`                     | 否   | 文字清單         | 無    | Java 正規表示式，符合配方名稱的任何部分（是找到符合，不是整體符合；用 `^` 和 `$` 錨定）。                                                                                                                                              |

沒有該進度的玩家，在符合的配方上會看到空的結果格，工作台、物品欄的 2x2 合成格以及配方書填入合成格時都是如此；擁有該進度的玩家照常合成。熔爐、鐵砧和自動合成器不受影響。多個檔案會疊加，同時符合兩個檔案的配方需要兩個進度都具備。沒有選中任何配方的檔案會被略過，日誌會註明。

## 合成規則

*合成、戰利品與交易*

`<namespace>/craft_rules/*.json`

檔案名稱由你自行決定，只會讀取這個資料夾，多個檔案會疊加。改變指定合成配方的產出、留在格子中的物品，以及誰可以合成它，每位玩家各自計算。

```json
{
  "recipes": { "outputs": ["mypack:rune_blade"] },
  "when": { "tag": "smith", "dimensions": "minecraft:overworld", "advancement": "mypack:forge_found" },
  "result": { "copy": ["damage", "enchantments"], "from": "minecraft:iron_sword", "count": 1, "set": "{RuneMark:1b}" },
  "remainders": { "minecraft:stick": "minecraft:coal" },
  "deny": "Only smiths can craft this",
  "scriptFile": "scripts/rune_craft.js"
}
```

規則本身也可以單獨執行一個腳本，`when` 中同樣可以放腳本。此例中，`when` 的腳本會收到 `rank` 引數，而產出腳本會先載入一份共用檔案：

```json
{
  "recipes": { "outputs": ["mypack:rune_blade"] },
  "when": { "scriptFile": "scripts/smith_only.js", "args": { "rank": 2 } },
  "scriptFile": "scripts/rune_craft.js",
  "include": ["scripts/rune_common.js"]
}
```

| 鍵           | 必填 | 值                           | 預設 | 作用                                                                                                                                                                                                                                                                                                                                                                                                         |
| ------------ | ---- | ---------------------------- | ---- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `requires`   | 否   | 字串清單                     | 無   | 必須存在的模組 id、包命名空間或 `config:` 選項，與任何定義中的寫法相同                                                                                                                                                                                                                                                                                                                                       |
| `recipes`    | 是   | 物件                         | 無   | 此規則涵蓋的合成配方，鍵與 `match` 和[配方移除](#配方移除)相同。沒有選取任何配方的檔案會被略過，日誌會註明                                                                                                                                                                                                                                                                                                   |
| `when`       | 否   | 物件                         | 無   | 合成者必須符合的條件，列出的每個鍵都要成立：玩家條件 `team`、`notTeam`、`anyTeam`、`tag`、搭配 `scoreAtLeast` 的 `objective`、`scoreOf`、搭配 `dietCount` 的 `dietAtLeast`、`data`、`worn` 與 `gate`，另加 `advancement` 與 `dimensions`（如 `minecraft:the_nether` 這樣的名稱，或一份清單，符合其中任一即可）                                                                                               |
| `result`     | 否   | 物件                         | 無   | 對產出的變更：`count`（1 以上，不得超過堆疊上限）、`copy`（`damage`、`enchantments`、`name`、`nbt` 的清單，其中 `nbt` 即物品的自訂資料）搭配 `from`（它們來自的原料：`armor`、`tool`、`weapon`、`book`，或某個物品或 `#` 物品標籤，與[配方替換](#配方替換)中的 `transfer` 相同），以及 `set`（以文字形式寫的 NBT，轉為資料組件：無法辨認的鍵進入 `custom_data`，並與產出自身的資料合併，其他組件則整個取代） |
| `remainders` | 否   | 物件                         | 無   | 原料在格子中留下的物品：每個鍵是物品名稱或 `#` 物品標籤，每個值是留下的物品                                                                                                                                                                                                                                                                                                                                  |
| `deny`       | 否   | 文字                         | 無   | 當玩家未通過 `when` 時顯示在快捷欄上方，每位玩家、每個檔案每 2 秒最多一次。`card:<id>` 改為顯示該卡片                                                                                                                                                                                                                                                                                                        |
| `script`     | 否   | 文字                         | 無   | 以行內腳本文字取代 `scriptFile`，兩者不可並存。執行與回傳方式與 `scriptFile` 相同                                                                                                                                                                                                                                                                                                                            |
| `args`       | 否   | 物件                         | 無   | 腳本以 `args` 讀取的值。不是物件的值會記錄於日誌並忽略                                                                                                                                                                                                                                                                                                                                                       |
| `include`    | 否   | `scripts/<name>.js` 或其清單 | 無   | 會先執行的腳本檔，與腳本位於同一作用域                                                                                                                                                                                                                                                                                                                                                                       |
| `scriptFile` | 否   | `scripts/<name>.js`          | 無   | 為符合 `when` 的玩家執行的腳本。它會看到 `rdpl`、`player`、`result`（產出堆疊的副本）與 `inputs`（格子中堆疊的副本陣列）。回傳物品堆疊即成為產出，回傳 `"cancel"` 會讓產出格保持空白，其他回傳值則保留產出並記錄錯誤                                                                                                                                                                                         |

規則可以只含一個腳本，與 `recipes` 並列而不含其他鍵。`when` 接受同樣的腳本鍵，而合成規則的腳本若回傳 `"cancel"`，就會拒絕該次合成。完整的腳本規範見[任何定義中的腳本](09-control-1.md#任何定義中的腳本)。

沒有通過 `when` 的玩家，在工作台和物品欄的 2x2 合成格中，符合的配方會顯示為空的結果格，並顯示 `deny`；符合條件的玩家照常合成。配方會被包裝，因此一般點擊與 Shift 點擊得到相同結果，原版用戶端也能從格子更新中看到。只有一般的有序或無序合成配方才能套用變更產出的部分；在其他合成配方上，`when`、`deny`、腳本與 `remainders` 仍然套用，並且日誌會註明該配方。沒有任何規則選取的配方不受影響。多條規則選取同一配方時依檔案順序套用，第一條 `when` 未通過的規則會結束檢查。透過其他模組自己的合成格與 JEI 及自動化合成的，會得到變更後的產出與留下的物品，但不套用 `when`、`deny` 或腳本。未使用原版合成格更新的模組合成桌，同樣會略過 `when`、`deny` 與腳本，因此對任何人都照常合成。規則與配方一同讀取，所以 `/reload` 會套用變更；將 `config` 的 `recipes.swaps` 設為 `false` 則會關閉此資料夾。日誌會彙總為：`Gave N crafting recipe(s) a craft rule`。

## 生成器

*合成、戰利品與交易*

`<namespace>/for_each/*.json`

檔案名稱由你自己選擇，只讀取資料夾，多個檔案會疊加。生成器會根據範本，為它比對到的每個物品、方塊、生物、值或配方寫出一份資源包檔案，因此一整族的錠只需一個檔案，而不必寫十幾個。第一個範例為兩種錠各生成一個粉末物品、它的配方和模型。第二個範例則為選擇器找到的每個配方生成一個新配方。

```json
{
  "for_each": { "items": ["minecraft:iron_ingot", "minecraft:gold_ingot"], "as": "ingot" },
  "files": {
    "data/mypack/items/{ingot.path}_dust.json": {
      "variants": { "{ingot.path}_dust": { "tags": ["mypack:dusts"] } }
    },
    "data/mypack/recipe/{ingot.path}_to_dust.json": {
      "type": "minecraft:crafting_shapeless",
      "ingredients": ["{ingot.id}"],
      "result": { "id": "mypack:{ingot.path}_dust", "count": 1 }
    },
    "assets/mypack/models/item/{ingot.path}_dust.json": {
      "parent": "minecraft:item/generated",
      "textures": { "layer0": "minecraft:item/{ingot.path}" }
    },
    "assets/mypack/items/{ingot.path}_dust.json": {
      "model": { "type": "minecraft:model", "model": "mypack:item/{ingot.path}_dust" }
    }
  }
}
```

```json
{
  "for_each": { "recipes": { "names": ["minecraft:iron_ingot_from_iron_block"] }, "as": "r" },
  "files": {
    "data/mypack/recipe/{r.name}_twice.json": {
      "type": "minecraft:crafting_shapeless",
      "ingredients": ["{r.ingredient}", "{r.ingredient}"],
      "result": { "id": "minecraft:diamond", "count": 1 }
    }
  }
}
```

生成器也可以用腳本取代模板來建立檔案。腳本每次比對執行一次，並將其讀取為 `match`，其中的鍵與佔位符所用的相同，因此 `{ingot.name}` 即 `match.name`。腳本回傳輸出路徑與其 JSON，`args` 與 `include` 的用法與任何定義中相同：

```json
{
  "for_each": { "items": ["minecraft:iron_ingot", "minecraft:gold_ingot"], "as": "ingot" },
  "scriptFile": "scripts/ingot_files.js",
  "args": { "prefix": "mypack" },
  "include": ["scripts/names.js"]
}
```

| 鍵                                       | 必填               | 值                           | 預設 | 作用                                                                                                                                                                  |
| ---------------------------------------- | ------------------ | ---------------------------- | ---- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`                               | 否                 | 字串清單                     | 無   | 必須存在的模組 id、資料包命名空間或 `config:` 選項，與任何定義相同                                                                                                    |
| `for_each`                               | 是                 | 物件                         | 無   | 要迴圈的對象，`items`、`blocks`、`entities`、`values` 或 `recipes` 中恰好一個，加上 `as`，即佔位符的前綴                                                              |
| `for_each.items`、`.blocks`、`.entities` | 否                 | 文字列表                     | 無   | 要比對的 ID。每一項可以是一個 ID、正規表示式、`namespace:*`，或僅用於 `items` 的物品標籤 `#namespace:tag`。`blocks` 或 `entities` 下的 `#` 條目會記錄一則錯誤並被略過 |
| `for_each.values`                        | 否                 | 物件清單                     | 無   | 每個物件比對一次。`{as.<key>}` 讀取該物件的那個鍵，巢狀鍵以點號分隔                                                                                                   |
| `for_each.recipes`                       | 否                 | 配方選擇器                   | 無   | 使用與配方移除和配方鎖相同的鍵選擇配方。選擇器永遠不會選中生成器產生的配方                                                                                            |
| `for_each.as`                            | 是                 | 文字                         | 無   | 佔位符的前綴，即 `{ingot.id}` 中的 `ingot`                                                                                                                            |
| `files`                                  | 否（有 script 時） | 物件                         | 無   | 每個鍵是完整的資源包路徑，即 `data/<namespace>/<folder>/<name>.json` 或 `assets/<namespace>/<folder>/<name>.json`，每個值是寫入該路徑的 JSON 範本                     |
| `script`                                 | 否                 | 文字                         | 無   | 以行內腳本文字取代 `scriptFile`，兩者不可並存。它回傳輸出路徑對應 JSON 的物件，如上例所示                                                                             |
| `args`                                   | 否                 | 物件                         | 無   | 腳本以 `args` 讀取的值。不是物件的值會記錄於日誌並忽略                                                                                                                |
| `include`                                | 否                 | `scripts/<name>.js` 或其清單 | 無   | 會先執行的腳本檔，與腳本位於同一作用域                                                                                                                                |
| `scriptFile`                             | 否                 | 路徑                         | 無   | 與 `script` 相同方式執行的腳本檔，取代它，兩者不可並存。它回傳輸出路徑對應 JSON 的物件，如上例所示                                                                    |

佔位符會在每個字串值和每個物件鍵中填入，因此它們在檔案路徑與範本內的名稱中都能使用。

| 佔位符                                                         | 適用於           | 內容                                                                                      |
| -------------------------------------------------------------- | ---------------- | ----------------------------------------------------------------------------------------- |
| `{as.id}`                                                      | 物品、方塊、實體 | 完整 id，`minecraft:iron_ingot`                                                           |
| `{as.namespace}`、`{as.path}`                                  | 物品、方塊、實體 | id 的兩個部分                                                                             |
| `{as.name}`                                                    | 物品、方塊、實體 | id 的名稱部分                                                                             |
| `{as.<key>}`                                                   | values           | 該物件的那個鍵，巢狀鍵以點號分隔                                                          |
| `{r.name}`、`{r.id}`、`{r.namespace}`、`{r.path}`、`{r.group}` | recipes          | 配方的名稱、id、id 的兩個部分，以及它的群組。此處 `r` 代表你的 `as`                       |
| `{r.result.id}`、`{r.result.count}`                            | recipes          | 配方的結果                                                                                |
| `{r.ingredient}`、`{r.ingredients.N}`                          | recipes          | 第一個原料，以及編號為 `N` 的原料，與配方中的寫法相同：物品 ID，或標籤的 `#namespace:tag` |

未知的佔位符會使該比對被略過，並在日誌中記錄一則指出該佔位符的錯誤；其他比對仍會寫出。若某個配方的原料是多個物品的列表，則該欄位會被省略，因此使用該欄位的範本會略過該配方。

生成器分四個階段依序執行：

| 階段     | 執行內容                                                                                                                                  |
| -------- | ----------------------------------------------------------------------------------------------------------------------------------------- |
| registry | 依 ID、正規表示式或 `values` 比對，並寫入 `data/` 下任意內容的生成器。這是唯一可以寫入 `items/` 或 `blocks/` 檔案的階段。在遊戲啟動時執行 |
| tags     | 帶有任何 `#` 選擇器的生成器。它們看到的是正在執行的資料重新載入中的物品標籤，包括整合包的標籤                                             |
| recipes  | 帶有 `for_each.recipes` 的生成器。它們看到的是正在執行的資料重新載入中的每個配方，在 tags 階段之後執行                                    |
| assets   | 所有檔案都位於 `assets/` 下的生成器。僅在用戶端執行，在所有模組註冊完成之後執行                                                           |

tags 或 recipes 生成器若寫入 `items/` 或 `blocks/`，則整體被拒絕。在會生成物品或方塊的生成器中，正規表示式或 `namespace:*` 只能看到原版 ID，因為物品定義會在其他模組註冊自己的物品之前載入，所以請在列表中寫出其他模組的 ID。僅含資源的生成器可以看到所有模組的 ID。

tags 與 recipes 階段生成的配方會直接加入執行它們的那次重新載入的配方中，因此配方移除、替換與鎖定都能看到它們。這兩個階段寫出的其他檔案（例如標籤或戰利品表）會加入生成的檔案，並在下一次重新載入時生效。所有配方類型都可以使用，因為每個配方都是 JSON。

生成的檔案與資料包的一般檔案一樣，適用於配方移除、替換、鎖定等功能。若資料包自己在相同路徑提供了檔案，則該檔案勝出，日誌會說明。`/rdplserver dump generated` 會把每個生成的檔案寫入伺服器資料夾中的 `rdpl_generated/`，這是檢查範本最快的方法。

腳本路徑若不在 `data/<namespace>/<folder>/<name>.json` 或 `assets/<namespace>/<folder>/<name>.json` 之下，或其資料夾不在該次處理中被讀取，使該處理無法寫入，則會被記錄，且只跳過該路徑；其他路徑仍會寫入。

`/rdplserver reload` 會再次執行生成器。對 `items/` 或 `blocks/` 中輸出的變更需要重新啟動，日誌行 `Generators reload: <n> file(s) differ from startup, restart needed` 會說明有多少個檔案。其他資料與資源會即時重新載入。`logs/rdpl.log` 中還有兩行記錄執行情況：`Generators <pass> pass: <n> file(s) from <m> generator(s), <k> skipped`，以及 `Generators <file id>: for_each.recipes matched <n>`。

## 工具提示

*物品、方塊與附魔*

`<namespace>/tooltips/*.json`

檔案名稱由你自行決定，只會讀取這個資料夾，多個檔案會疊加。如果已載入的語言檔中有該鍵，每一行就是語言鍵，否則視為純文字。物品的行加在最後，顯示為灰色；附魔的行緊接在附魔名稱下方，附魔書和附魔物品都一樣。設定中的 `content.tooltips` 可關閉這個資料夾。

```json
{
  "items": [
    { "item": "mypack:relic", "clear": true, "lines": ["Nothing is known about it."] },
    { "item": "minecraft:diamond_sword", "regex": "^Attack Damage", "replace": true, "lines": ["Cuts anything."] },
    { "item": "minecraft:iron_sword", "regex": "Durability" },
    { "item": "mypack:ruby", "lines": ["tooltip.mypack.ruby", "Found deep underground. Stage {data:quest.stage|0}."], "when": { "data": { "name": "quest.stage", "atLeast": 1 } } }
  ],
  "enchantments": [
    { "enchantment": "minecraft:sharpness", "lines": ["Extra damage to every mob."] }
  ]
}
```

| 鍵             | 必填 | 值       | 預設 | 作用                 |
| -------------- | ---- | -------- | ---- | -------------------- |
| `items`        | 否   | 物件清單 | 無   | 加到物品和方塊的行   |
| `enchantments` | 否   | 物件清單 | 無   | 加在附魔名稱下方的行 |

`items` 或 `enchantments` 中的每個項目接受以下鍵。

| 鍵            | 必填 | 值             | 預設    | 作用                                                                                                                                                                                            |
| ------------- | ---- | -------------- | ------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `item`        | 是   | 物品名稱       | 無      | 物品，或方塊對應的物品                                                                                                                                                                          |
| `enchantment` | 是   | 附魔名稱       | 無      | 獲得這些行的附魔                                                                                                                                                                                |
| `lines`       | 是   | 文字清單       | 無      | 語言鍵或純文字，依序顯示。帶有 `clear` 或 `regex` 的 `items` 條目可以省略它                                                                                                                     |
| `shift`       | 否   | 布林值         | `false` | `true`：這些行只在玩家按住 Shift 時顯示，因此物品可以帶一句簡短提示，其餘內容按需顯示。`false`：一律顯示                                                                                        |
| `position`    | 否   | 整數，0 或以上 | 無      | 行的位置。`0` 放在物品名稱正下方，附魔條目則放在附魔名稱正下方；`1` 再往下一行。數字超過提示末尾時，會加在最後。省略時，物品的行放在最後，附魔的行緊接在名稱後。負數會記錄於日誌，該項目略過    |
| `replace`     | 否   | 布林值         | `false` | `true`：條目的第一行取代 `position` 所在的既有行，其餘行加在其後。`false`：直接加入，不移除任何內容。需要 `position`，沒有時日誌會說明，並把行加在最後。`position` 超過提示末尾時不取代任何內容 |
| `when`        | 否   | 物件           | 無      | 只有條件成立時才顯示這些行。只讀取 `data`，可以是一項檢查或一個列表，寫法同[同步資料](05-creatures-and-hazards.md#同步資料)；其他鍵會記錄於日誌，並略過該條目                                   |

| `clear`       | 否   | 布林值         | `false` | 僅限 `items` 條目。`true`：先移除提示中除物品名稱以外的每一行，然後照常加入條目的行                                                                                                                                                                                             |
| `regex`       | no       | text             | none    | An `items` entry only. A regular expression (Java syntax). Every line it finds a match in is dropped, never the item's name. With `replace` set to `true` the entry's lines take the place of the first matching line instead, and nothing is added when no line matches. `position` is not needed with `regex`. An invalid pattern is logged with the file, the item and the pattern, and the key is ignored |

**清除與比對。** 具有 `clear` 或 `regex` 的 `items` 條目可以省略 `lines`。現有的行會在去除格式碼後比對，因此 `regex` 看到的是 `Attack Damage`，而不是帶顏色的 `+7 Attack Damage`，且模式可以比對該行中的任何位置。清單包含每一行，包括屬性與附魔的行。具有 `clear` 或 `regex` 的條目，會在用戶端上所有其他一般或更高優先度的處理器執行之後才執行，因此它也會移除其他模組以此方式加入的行，以及資源包自己的行：權重、飲食、鎖定、詞綴與插槽的行，以及同一物品其他條目的行。條目自己的行會在掉落之後加入。其他條目維持原本的位置。以最低優先度加入行的模組可能在此之後執行，它的行則會保留。`clear` 與 `regex` 只在有此資源包的用戶端上生效，且在 `vanillaClients` 開啟時不生效。提示被隱藏的物品（`minecraft:tooltip_display` 搭配 `hide_tooltip`）沒有可比對的行，而 bundle 或地圖提示的圖片部分不算一行。

行中可以用 `{data:name|fallback}` 顯示同步值。用戶端讀取的是伺服器傳來的同步值，因此沒有此模組的用戶端，或開啟 `vanillaClients` 的伺服器，永遠不會顯示帶有 `when` 的條目，並會在行中顯示備用內容。

**物品中的值。** 一行可以顯示所查看物品中儲存的值。`{nbt:path}` 會被替換為物品 `minecraft:custom_data` 中該路徑上的值；`{item:component.path}` 以資料組件 id（例如 `minecraft:damage` 或 `minecraft:enchantments`）開頭，接著一個點，再接該組件中以儲存形式書寫的路徑。未知的組件，或路徑在其中不存在時，不顯示任何內容。路徑寫作以點分隔的名稱，若某一部分是整數，則從 0 開始計數，選取清單中對應的位置。這在語言鍵和一般文字中同樣有效。

```json
{
  "items": [
    { "item": "mypack:ruby_ring", "lines": ["Charge {nbt:mypack.charge} of {nbt:mypack.max}", "First gem: {nbt:gems.0.id}"] }
  ]
}
```

數字沒有小數部分時顯示為整數，文字值顯示時不含顏色碼。不存在的內容、超出列表末尾的位置，或包含多個值而非單一數字或文字的部分，都不顯示任何內容。沒有路徑的 `{nbt:}`，以及未以 `}` 結束的開頭 `{nbt:`，會保持原樣寫在行中，其中空白的那種會記錄於日誌。

## 語言門控

*名稱與文字*

`<namespace>/langgates/<name>/`

語言門控只在條件成立期間才加入語言條目，這樣資源包可以替方塊準備一個替代名稱，讓玩家自己選擇要顯示哪一個。一個門控是 `assets/<namespace>/langgates/` 底下的一個資料夾，裡面放一個 `gate.json`，以及每個語言代碼一個檔案。檔名與 `lang/` 中的檔案相同，內容只包含該門控要更動的條目。資料夾名稱由你自己決定。

`assets/mypack/langgates/stupid_names/gate.json`：

```json
{ "requires": ["config:stupidNames"] }
```

`assets/mypack/langgates/stupid_names/en_us.json`：

```json
{ "block.mypack.block_a": "Stupid Block!" }
```

| 鍵         | 必填 | 值       | 預設     | 作用                                                                                                 |
| ---------- | ---- | -------- | -------- | ---------------------------------------------------------------------------------------------------- |
| `requires` | 否   | 文字清單 | 一律生效 | 每一項都成立，門控才會生效。與任何定義裡的條目相同：`config:` 選項、`file:` 路徑、模組或資源包的名稱 |

條件成立的門控會疊在該語言的條目之上，不成立的門控什麼也不改：沒有任何門控成立時，語言檔案原樣提供。即使該代碼沒有語言檔案，門控也能運作，這時只剩它自己的條目。多個門控依資源包順序疊加，再依資料夾名稱排序，後面的優先。兩個資料夾列出同一個條目，結果是「或」，任何一個成立都可以生效；而同一個 `gate.json` 裡的 `requires` 則必須全部成立。無論門控放在哪個資源包裡，它都會疊在語言檔案之上；不過覆蓋層資源包裡的語言檔案，仍然優先於一般資源包裡的門控。

針對遊戲本身或其他模組文字的門控，放在對應的命名空間底下，例如 `assets/minecraft/langgates/<name>/`，它會疊在模組自帶的語言檔案之上。`requires` 裡寫模組 ID，會讓資源包要求安裝該模組。如果條目只應在某個模組碰巧存在時才生效，請改用 `file:` 條目或資源包命名空間。

語言檔案只由用戶端讀取，所以專用伺服器從不讀取門控，由每位玩家自己的選項決定。更改了門控讀取的選項後，在選項畫面按下「完成」，語言會立即重新載入，不會出現需要重新啟動的提示。其他條件在每次載入資源時讀取，所以按 `F3+T` 就能生效。

## 藥水、藥水類型與釀造

*合成、戰利品與交易*

`<namespace>/potions/*.json`

檔案的路徑就是效果的註冊名稱，所以 `mypack/potions/ruby_sight.json` 會註冊 `mypack:ruby_sight`，藥水類型隨後會引用它。

```json
{
  "name": "effect.mypack.ruby_sight",
  "color": "C0304A",
  "badEffect": false,
  "beneficial": true,
  "instant": false,
  "effectiveness": 0.5,
  "iconTexture": "mypack:textures/effect/ruby_sight.png",
  "attributes": [
    { "attribute": "minecraft:generic.movement_speed", "uuid": "91AEAA56-376B-4498-935B-2F7F68070635", "amount": 0.2, "operation": 2 }
  ]
}
```

`<namespace>/potions/*.json`

```json
{
  "color": "C0304A",
  "icon": { "x": 2, "y": 1 }
}
```

| 鍵              | 必填 | 值           | 預設                              | 作用                                                                                                                                            |
| --------------- | ---- | ------------ | --------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`          | 否   | 翻譯鍵       | `effect.<namespace>.<name>`       | 玩家看到的名稱                                                                                                                                  |
| `color`         | 否   | 十六進位色碼 | `FFFFFF`                          | 粒子顏色                                                                                                                                        |
| `badEffect`     | 否   | 布林值       | `false`                           | `true`：視為有害效果，因此發酵蜘蛛眼會將其反轉。`false`：不視為有害效果                                                                         |
| `beneficial`    | 否   | 布林值       | `false`                           | `true`：顯示為增益效果。`false`：不是                                                                                                           |
| `instant`       | 否   | 布林值       | `false`                           | `true`：一次性生效，而不是隨時間持續。`false`：隨時間持續生效                                                                                   |
| `effectiveness` | 否   | 浮點數       | `0.5`                             | 可以接受，但在所有版本線上都不起作用：此版本從不讀取它，1.12.2 原版也從不讀取 `Potion.effectiveness`                                            |
| `attributes`    | 否   | 物件清單     | 無                                | `attribute`（遊戲中的 id，例如 `minecraft:generic.movement_speed`）、`uuid`（1.12.2 會讀取，此版本忽略）、`amount`（`0.0`）、`operation`（`0`） |
| `icon`          | 否   | 物件         | 無                                | `x` 和 `y`，即圖示在 1.12.2 狀態圖集中的欄與列，不寫則各為 `0`。僅在沒有 `iconTexture` 時讀取                                                   |
| `iconTexture`   | 否   | 材質路徑     | RDPL 圖示，設定了 `icon` 時則為無 | 資源包自帶的圖片，例如 `mypack:textures/effect/rage.png`，整張繪製為圖示                                                                        |

效果的圖示是材質 `assets/<namespace>/textures/mob_effect/<name>.png`，與遊戲自帶的一樣是 18 x 18，資源包在該處提供的檔案永遠優先。否則，`iconTexture` 指向資源包自帶的圖片，會被整張複製到該處；單獨寫 `icon` 則依圖示在 1.12.2 狀態圖集中的位置挑選原版效果的圖示，`x` 向右、`y` 向下，均從 0 起算，例如跳躍提升是 `{ "x": 2, "y": 1 }`；兩者都沒寫的效果會顯示 RDPL 圖示。

### 藥水行為

*藥水*

| 設定                              | 值                | 預設    | 作用                                                                                                                   |
| --------------------------------- | ----------------- | ------- | ---------------------------------------------------------------------------------------------------------------------- |
| `breakSpeed`                      | 浮點數，0 到 16   | `1.0`   | 每級的挖掘速度倍率；`0` 會停止挖掘                                                                                     |
| `blocksSprint`                    | 布林值            | `false` | `true`：擁有此效果的玩家無法疾跑                                                                                       |
| `tickDamage`                      | 物件              | 無      | 效果持續期間，以固定速率傷害生物，並由 `amount`（`1.0`）、`every`（`20` 刻）與 `damageType`（`magic`），以及下列鍵設定 |
| `tickDamage.perAmplifier`         | 浮點數，0 到 1000 | `0.0`   | 每高於 I 級一級所增加的傷害                                                                                            |
| `tickDamage.halvesPerAmplifier`   | 布林值            | `false` | `true`：每高於 I 級一級，`every` 減半；減到 0 時每刻都會造成傷害                                                       |
| `tickDamage.fireImmuneMultiplier` | 浮點數，0 到 100  | `1.0`   | 對火焰無法傷害之生物的傷害倍率                                                                                         |
| `tickDamage.ignoresHurtTime`      | 布林值            | `false` | `true`：每次攻擊都會完整命中，即使緊接在另一次攻擊之後也一樣                                                           |

### 藥水類型

*藥水、藥水類型與釀造*

`<namespace>/potion_types/*.json`

檔案的路徑就是藥水類型的註冊名稱，`potion_bottle` 物品隨後會在 `potionTypes` 中引用它。

```json
{
  "baseName": "ruby_sight",
  "effects": [
    { "potion": "mypack:ruby_sight", "duration": 3600, "amplifier": 0, "ambient": false, "showParticles": true }
  ]
}
```

| 鍵         | 必填 | 值       | 預設           | 作用                                                                                                                                                                                                                                           |
| ---------- | ---- | -------- | -------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `baseName` | 否   | 字串     | 命名空間與名稱 | 為藥水命名：語言鍵 `item.minecraft.potion.effect.<baseName>`，其他形態則把 `potion` 換成 `splash_potion`、`lingering_potion` 或 `tipped_arrow`。盛放它的 `potion_bottle` 顯示相同的名稱，1.12.2 資源包的 `potion.effect.<baseName>` 鍵會被轉換 |
| `effects`  | 是   | 物件清單 |                | 見下文                                                                                                                                                                                                                                         |

每個效果接受 `potion`（必填）、`duration`（`3600`）、`amplifier`（`0`）、`ambient`（`false`）和 `showParticles`（`true`）。

### 釀造

*藥水、藥水類型與釀造*

`<namespace>/brewing/*.json`

檔案名稱由你決定，只有資料夾會被讀取，而且多個檔案可以疊加。

```json
{
  "brewing": [
    { "input": "minecraft:potion", "ingredient": "mypack:ruby", "output": "mypack:ruby_potion", "requires": ["mypack"] },
    { "from": "minecraft:awkward", "ingredient": "mypack:ruby", "to": "mypack:ruby_tonic" }
  ]
}
```

每個項目要麼是 `input`、`ingredient` 和 `output`，把一種物品釀成另一種；要麼是 `from`、`ingredient` 和 `to`，把一種藥水類型變成另一種。無論哪一種，`ingredient` 都是必填，項目也接受 `requires`，這樣就能略過某一個配方，而不必略過整個檔案。

## 附魔

*合成、戰利品與交易*

`<namespace>/enchantments/*.json`

檔案的路徑就是附魔的註冊名稱，所以 `mypack/enchantments/venom_edge.json` 會註冊 `mypack:venom_edge`。它可以附在 `category` 所屬的物品上，以及 `items` 中列出的每個物品上；和其他附魔一樣，附魔台會提供它，戰利品會帶有它，村民也會拿它交易。

也可以用[靈魂綁定](#靈魂綁定物品)檔案把附魔設為標記，使持有它的堆疊在死亡後留在玩家身上。

```json
{
  "name": "enchantment.mypack.venom_edge",
  "maxLevel": 3,
  "rarity": "uncommon",
  "slots": ["mainhand"],
  "category": "weapon",
  "items": ["mypack:ruby_blade"],
  "treasure": false,
  "minCost": { "base": 10, "perLevel": 10 },
  "maxCost": { "base": 60, "perLevel": 10 },
  "effects": [
    { "type": "apply_effect", "on": "attack", "potion": "minecraft:wither", "duration": { "base": 100, "perLevel": 60 }, "amplifier": 0 },
    { "type": "damage", "mob": "undead", "amount": { "base": 1.0, "perLevel": 0.5 } }
  ],
  "requires": ["mypack"]
}
```

| 鍵             | 必填 | 值                                                                                                                                  | 預設                                          | 作用                                                                                                     |
| -------------- | ---- | ----------------------------------------------------------------------------------------------------------------------------------- | --------------------------------------------- | -------------------------------------------------------------------------------------------------------- |
| `name`         | 否   | 翻譯鍵                                                                                                                              | `enchantment.<namespace>.<name>`              | 玩家看到的名稱                                                                                           |
| `maxLevel`     | 否   | 1 到 255 的整數                                                                                                                     | `1`                                           | 最高等級。超出範圍的值會被限制在範圍內，並輸出一行錯誤                                                   |
| `rarity`       | 否   | `common`、`uncommon`、`rare`、`very_rare`                                                                                           | `common`                                      | 附魔台和戰利品選中它的頻率（權重為 10、5、2 或 1），以及它為鐵砧費用增加的數值（1、2、4 或 8）           |
| `slots`        | 否   | `mainhand`、`offhand`、`head`、`chest`、`legs`、`feet` 的清單                                                                       | `["mainhand"]`                                | 物品必須手持或穿戴在哪個位置，附魔才會生效                                                               |
| `category`     | 否   | `armor`、`armor_head`、`armor_chest`、`armor_legs`、`armor_feet`、`weapon`、`digger`、`fishing_rod`、`breakable`、`bow`、`wearable` | 無                                            | 可以附上它的物品種類。`weapon` 是劍，`digger` 是斧、鎬和鏟                                               |
| `items`        | 否   | 物品 ID 的清單                                                                                                                      | 無                                            | 另外可以附上它的物品；沒有 `category` 時，只有這些物品可以                                               |
| `treasure`     | 否   | 布林值                                                                                                                              | `false`                                       | `true`：只能在戰利品或交易中找到，附魔台從不提供。`false`：附魔台可以提供它                              |
| `minCost`      | 否   | 含 `base` 和 `perLevel` 的物件                                                                                                      | `11` 和 `10`                                  | 該等級所需的附魔強度                                                                                     |
| `maxCost`      | 否   | 含 `base` 和 `perLevel` 的物件                                                                                                      | `minCost` 的 `base` 加 5，以及它的 `perLevel` | 該等級仍會出現的最大附魔強度                                                                             |
| `incompatible` | 否   | 附魔 ID 清單                                                                                                                        | 無                                            | 與此附魔不能同時出現在同一件物品上的附魔，會在附魔台、鐵砧與 `/enchant` 中被拒絕。只要在其中一方列出即可 |
| `effects`      | 否   | 物件清單                                                                                                                            | 無                                            | 附魔的作用，見下文                                                                                       |
| `requires`     | 否   | 模組 ID 的清單                                                                                                                      | 無                                            | 列出的模組缺少任何一個時，跳過該檔案                                                                     |

既沒有 `category` 也沒有 `items` 的檔案會被跳過，並在日誌中輸出一行錯誤；沒有可用欄位的檔案同樣如此。`items` 中的 ID 即使沒有任何已安裝模組提供，也沒有影響。費用依 `base + perLevel * (level - 1)` 計算。

`effects` 的每一項都有一個 `type`：

| 類型           | 鍵                                      | 作用                                                                                                                                                                           |
| -------------- | --------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `protection`   | `from`、`amount`                        | 和原版的保護類附魔一樣，依穿戴護甲的保護點數計算。`from` 列出 `all`、`fire`、`fall`、`explosion` 和 `projectile`（省略時為 `all`，不包含無視保護的傷害）                       |
| `damage`       | `mob`、`amount`                         | 武器造成的額外傷害，針對 `any`（預設）、`undead`、`arthropod` 或 `illager` 生物                                                                                                |
| `apply_effect` | `on`、`potion`、`duration`、`amplifier` | 給予藥水效果。`on` 為 `attack`（被擊中的生物獲得，預設）或 `hurt`（穿戴者被擊中時，攻擊者獲得）。`potion` 必填，`duration` 以刻為單位（`100`），`amplifier` 為 0 到 255（`0`） |

`amount` 和 `duration` 使用與費用相同的 `base` 和 `perLevel` 組合，`protection` 會把兩者無條件捨去為整數點數。位於非護甲欄位的 `protection` 效果，以及指向未知藥水的 `apply_effect`，都會被跳過並輸出一行錯誤。

每個檔案都會在伺服器上轉換為一個原版附魔項目，所以原版用戶端不需要資源包裡的任何內容。原版透過附魔註冊表讀取物品的附魔：資源包被移除後，如果世界載入了點名其附魔的物品，日誌會輸出「Tried to load invalid item」，原版會丟棄該項目或整個物品堆疊。這是原版資料包的行為，把資源包放回後也不會恢復任何內容。

## 鐵砧操作

*合成、戰利品與交易*

`<namespace>/anvils/*.json`

檔案名稱由你自行決定，只會讀取這個資料夾，多個檔案會疊加。每個檔案對應一項操作。

將指定物品放入鐵砧左側欄位，並把它的 `with` 物品放入右側欄位，鐵砧便會交還附有所列附魔的左側物品，或交還其 `result`，所需等級即所列等級；除非數量要求更多，否則兩邊各消耗一個，任一堆疊中剩餘的部分仍留在鐵砧中。取出成品時還可以獲得一項進度，並且在獲得該進度之前，該物品可以被限制使用：一把必須經過加工才能揮動的劍。

```json
{
  "item": "minecraft:iron_sword",
  "with": "minecraft:wooden_sword",
  "result": "minecraft:golden_sword",
  "levels": 3,
  "enchantments": { "minecraft:sharpness": 2 },
  "grants": "mypack:sword_rite",
  "locks": true
}
```

| 鍵             | 必填 | 值                                               | 預設     | 作用                                                                                                                                                                                                      |
| -------------- | ---- | ------------------------------------------------ | -------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `item`         | 是   | 物品名稱、物品名稱清單，或 `{ "item", "count" }` |          | 放入左欄的內容（清單中任意一種物品均可），以及一項操作消耗多少個，預設一個；堆疊中剩下的留給下一次。`{ "item": "minecraft:coal", "count": 8 }` 配上鑽石 `result`，就是八個煤炭換一顆鑽石                  |
| `with`         | 是   | 物品名稱、物品名稱清單，或 `{ "item", "count" }` |          | 放入右欄的內容（清單中任意一種物品均可），以及消耗多少個，預設一個：`{ "item": "minecraft:coal", "count": 10 }` 要求至少一疊十個並消耗十個。鐵砧不會為單獨一件物品給出結果，所以每項操作都是一對          |
| `result`       | 否   | 物品名稱，或 `{ "item", "count" }`               | 左側物品 | 取代左側物品交出的內容及其數量，預設一個，並保留左側物品的標籤，所以一把不可破壞的鐵鎬加十個煤炭可以換回一把不可破壞的鑽石鎬。附魔會加在最終交出的那件物品上                                              |
| `levels`       | 否   | 整數                                             | `1`      | 這項操作花費的經驗等級，至少為 1                                                                                                                                                                          |
| `enchantments` | 否   | 附魔名稱到等級的物件                             | 無       | 物品交還時帶有的附魔。已經有同等或更高等級的附魔會保持不變，沒有任何可提升之處時鐵砧不會給出結果，除非設定了 `grants`                                                                                     |
| `grants`       | 否   | `namespace:path`                                 | 無       | 取出成果時獲得的進度。請把它放在 `advancements/` 下，並使用 `impossible` 條件，這樣其他途徑就無法獲得它                                                                                                   |
| `locks`        | 否   | 布林值                                           | `false`  | `true`：在玩家獲得 `grants` 之前，該物品不能用來攻擊任何東西、不能使用，也不能用來挖掘；它進入玩家手中時，會告知玩家它在等待什麼。仍然允許把它放進鐵砧，這正是解鎖它的方式。`false`：該物品永遠不會被鎖定 |

鐵砧本身的修復與合併不受影響：只有當左側是指定物品、右側是其 `with` 時，這項規則才會回應。

帶有 `collectsExperience` 的生物也會在這裡花費自己的等級。當它主手拿著 `item`、副手拿著 `with`，並且有足夠的 `levels` 可付時，它會走向水平 16 格、上下 4 格範圍內的鐵砧、開裂的鐵砧或損壞的鐵砧，進入 3 格以內後進行一次操作：等級從它自己身上扣除，與玩家被扣除的方式相同，`with` 被消耗，鐵砧像玩家使用時那樣磨損，成果最終落在它的主手上。當它走過某個鐵砧操作在 `with` 中指明的掉落物時，會把它撿起放入副手。`grants` 和 `locks` 只與玩家有關，所以生物不會從 `grants` 中獲得任何東西，也不受任何鎖定的限制。

### 過於昂貴

含有 `tooExpensive` 的檔案會挪動鐵砧放棄的那個點。花費達到這麼多等級或更多的操作會顯示「過於昂貴！」，除創造模式外無法取出；單純改名的花費仍最多比它少一級。它可以單獨放在一個檔案裡，也可以和某項操作放在一起，最後載入的檔案生效。

```json
{
  "tooExpensive": 60
}
```

| 鍵             | 必填 | 值               | 預設 | 作用                             |
| -------------- | ---- | ---------------- | ---- | -------------------------------- |
| `tooExpensive` | 是   | 整數，1 到 32767 | `40` | 鐵砧操作變得過於昂貴時的等級花費 |

### 鐵砧規則

含有 `match` 的檔案會改變鐵砧修復與合併所指物品的方式。省略的鍵維持原版做法，所以只含 `match` 的檔案與原版完全一樣。改名從不受影響：它的一級花費以及物品攜帶的累積懲罰，仍會加在這裡設定的任何花費之上。

```json
{
  "match": "minecraft:iron_sword",
  "repairWith": "minecraft:iron_ingot",
  "repairPerUnit": 0.5,
  "repairCost": 2,
  "combineCost": { "multiplier": 0.5 },
  "penalty": "none"
}
```

| 鍵              | 必填 | 值                                          | 預設               | 作用                                                                                          |
| --------------- | ---- | ------------------------------------------- | ------------------ | --------------------------------------------------------------------------------------------- |
| `match`         | 是   | 物品名稱、`#tag` 或 `*`                     |                    | 規則針對的左欄物品。物品名稱優先於標籤，標籤優先於 `*`；同類之間以最後載入的檔案為準          |
| `repairWith`    | 否   | 物品名稱、`#tag` 或 `*`                     | 物品自身的修復材料 | 從右欄修復它的東西                                                                            |
| `repairPerUnit` | 否   | 大於 0 且不超過 1 的數                      | `0.25`             | 每個修復物品恢復的滿耐久比例                                                                  |
| `repairCost`    | 否   | 1 到 32767 的整數，或 `{ "multiplier": n }` | 原版               | 修復花費的等級。數字取代原版價格，大於 0 且不超過 100 的倍率按比例縮放它，四捨五入且至少為 1  |
| `combineCost`   | 否   | 同 `repairCost`                             | 原版               | 合併兩件該物品時的同類設定                                                                    |
| `bookCost`      | 否   | 同 `repairCost`                             | 原版               | 右欄為附魔書時的同類設定                                                                      |
| `penalty`       | 否   | `"vanilla"`、`"none"` 或 `{ "factor": n }`  | `"vanilla"`        | 累積懲罰每次使用後如何增長。原版將其加倍再加一，`none` 維持不變，0 到 16 的係數將其相乘再加一 |
| `repair`        | 否   | 布林值                                      | `true`             | `true`：鐵砧修復它。`false`：鐵砧不修復它                                                     |
| `combine`       | 否   | 布林值                                      | `true`             | `true`：鐵砧合併兩件它。`false`：鐵砧不合併兩件它；附魔書仍可使用                             |

## 詞綴與插槽

*合成、戰利品與交易*

`<namespace>/affixes/*.json`、`<namespace>/gems/*.json`

檔案名稱由你自行決定，只會讀取這些資料夾，多個檔案會疊加。詞綴檔案指定一個物品及其可隨機獲得的加成，寶石檔案指定一個可嵌入插槽的物品。

符合的物品會在玩家第一次持有時隨機一次，並保留隨機到的結果。寶石在鐵砧中按寶石的等級花費嵌入其插槽。物品不能堆疊。移除資料包後，已隨機出的數值仍留在物品堆上。

將帶有空插槽的已隨機物品放在鐵砧左格、寶石放在右格時，鐵砧會交還物品，寶石嵌入第一個空插槽並加上寶石的加成，同時消耗一顆寶石。沒有空插槽的物品不會得到任何結果，寶石也不會再被取出。物品的提示框按 `name` 顯示每個詞綴，接著顯示每個插槽是空的還是嵌有寶石。

```json
{
  "item": "minecraft:diamond_sword",
  "rolls": { "min": 1, "max": 2 },
  "sockets": { "min": 0, "max": 3 },
  "affixes": [
    { "name": "Keen", "attribute": "generic.attackDamage", "min": 1.0, "max": 3.0, "operation": 0, "slot": "mainhand", "weight": 3 }
  ]
}
```

| 鍵        | 必填 | 值                 | 預設 | 作用                                                             |
| --------- | ---- | ------------------ | ---- | ---------------------------------------------------------------- |
| `item`    | 是   | 物品名稱           |      | 進行隨機的物品。它不能堆疊：可堆疊的物品屬於錯誤，該檔案會被跳過 |
| `rolls`   | 否   | `{ "min", "max" }` | `1`  | 隨機出多少個不同的詞綴                                           |
| `sockets` | 否   | `{ "min", "max" }` | `0`  | 隨機出多少個寶石插槽                                             |
| `affixes` | 是   | 物件清單           |      | 可隨機出的內容，每個項目如下。屬性未知的項目會被跳過             |

`affixes` 的每個項目接受：

| 鍵          | 必填 | 值                                                              | 預設  | 作用                                                             |
| ----------- | ---- | --------------------------------------------------------------- | ----- | ---------------------------------------------------------------- |
| `name`      | 否   | 文字，或語言鍵                                                  | 無    | 物品提示框中為它顯示的一行                                       |
| `attribute` | 是   | 屬性名稱                                                        |       | 它改變的內容，例如 `generic.attackDamage` 或 `generic.maxHealth` |
| `min`       | 否   | 數字                                                            | `0`   | 它增加的最小值                                                   |
| `max`       | 否   | 數字                                                            | `min` | 它增加的最大值。兩值相同則得到精確加成，否則在兩者之間隨機       |
| `operation` | 否   | `0`、`1` 或 `2`                                                 | `0`   | `0` 加到屬性上，`1` 乘以其基礎值，`2` 乘以總值                   |
| `slot`      | 否   | `mainhand`、`offhand`、`head`、`chest`、`legs`、`feet` 或 `any` | `any` | 物品必須處於哪個欄位，加成才生效                                 |
| `weight`    | 否   | int                                                             | `1`   | 與其他項目相比的機率。同一物品的詞綴互不相同，按權重抽取         |

```json
{
  "item": "minecraft:emerald",
  "name": "Emerald",
  "attribute": "generic.maxHealth",
  "amount": 2.0,
  "operation": 0,
  "slot": "any",
  "levels": 1
}
```

| 鍵          | 必填 | 值                                                              | 預設   | 作用                                                               |
| ----------- | ---- | --------------------------------------------------------------- | ------ | ------------------------------------------------------------------ |
| `item`      | 是   | 物品名稱                                                        |        | 寶石，放在鐵砧的右格                                               |
| `name`      | 否   | 文字，或語言鍵                                                  | 該物品 | 寶石嵌入插槽後提示框所顯示的內容                                   |
| `attribute` | 是   | 屬性名稱                                                        |        | 寶石改變的內容                                                     |
| `amount`    | 否   | 數字                                                            | `0`    | 它增加的量                                                         |
| `operation` | 否   | `0`、`1` 或 `2`                                                 | `0`    | 與詞綴相同                                                         |
| `slot`      | 否   | `mainhand`、`offhand`、`head`、`chest`、`legs`、`feet` 或 `any` | `any`  | 與詞綴相同                                                         |
| `levels`    | 否   | int                                                             | `1`    | 嵌入寶石花費的經驗等級，最少為 1，且始終低於鐵砧的「過於昂貴」界線 |

## 附魔台

*合成、戰利品與交易*

`<namespace>/enchanting/*.json`

檔名隨你定，只讀取資料夾，多個檔案會疊加。含有 `enchantment` 的檔案塑造一個附魔，含有 `match` 的檔案塑造一種物品，其他檔案則設定整張附魔台。省略的鍵維持原版做法，所以只含 `enchantment` 或 `match` 的檔案什麼也不改變。設定中 `data` 類別的 `enchanting` 會關閉整個資料夾。

### 每個附魔

```json
{
  "enchantment": "minecraft:sharpness",
  "weight": 30,
  "minLevel": 2,
  "maxLevel": 4
}
```

| 鍵            | 必填 | 值             | 預設     | 作用                                                                              |
| ------------- | ---- | -------------- | -------- | --------------------------------------------------------------------------------- |
| `enchantment` | 是   | 附魔名稱       |          | 檔案針對哪個附魔                                                                  |
| `off`         | 否   | 布林值         | `false`  | `true`：附魔台永遠不提供它；戰利品、交易與鐵砧仍然可以。`false`：附魔台可以提供它 |
| `weight`      | 否   | 整數，1 或以上 | 自身的值 | 相對其他附魔被選中的頻率；原版的從最稀有的 1 到 10                                |
| `minLevel`    | 否   | 整數，1 或以上 | 自身的值 | 附魔台提供的最低等級                                                              |
| `maxLevel`    | 否   | 整數，1 或以上 | 自身的值 | 附魔台提供的最高等級，可以超過該附魔自身的最高等級                                |

附魔台只提供 `#minecraft:in_enchanting_table` 標籤中的附魔，所以資源包新增的附魔也必須在該標籤中；`off` 可以在不動標籤的情況下排除一個。

### 每種物品

```json
{
  "match": "minecraft:shears",
  "enchantable": true,
  "enchantability": 10,
  "enchantments": ["minecraft:efficiency", "minecraft:unbreaking"]
}
```

| 鍵               | 必填 | 值                      | 預設             | 作用                                                                                         |
| ---------------- | ---- | ----------------------- | ---------------- | -------------------------------------------------------------------------------------------- |
| `match`          | 是   | 物品名稱、`#tag` 或 `*` |                  | 放在附魔台上的物品。物品名稱優先於標籤，標籤優先於 `*`；同類之間以最後載入的檔案為準         |
| `enchantable`    | 否   | 布林值                  | 原版             | `true` 讓附魔台接受原版拒絕的物品，`false` 則拒絕原版會接受的物品                            |
| `enchantability` | 否   | 整數，1 或以上          | 物品自身的值     | 它接受附魔的能力：越高，抽到的附魔越強越多。原版的範圍是 1 到 25；鑽石工具為 10，金工具為 22 |
| `enchantments`   | 否   | 附魔名稱清單            | 適合該物品的附魔 | 附魔台可以為它抽取的僅有附魔，不論它們原本是否適合該物品                                     |

被設為可附魔卻沒有自身附魔能力的物品，還需要 `enchantability`，否則永遠抽不到任何附魔。

### 整張附魔台

```json
{
  "enchantLevels": [5, 15, 30],
  "enchantCosts": [1, 2, 3],
  "lapisCosts": [1, 2, 3],
  "shelfCap": 20,
  "shelfPower": 1.5,
  "keepLapis": true
}
```

| 鍵              | 必填 | 值                       | 預設        | 作用                                                                                                                                                                                          |
| --------------- | ---- | ------------------------ | ----------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `enchantLevels` | 否   | 3 個整數的清單，1 或以上 | 隨機值      | 每個欄位由上到下所要求的等級，取代隨機得出的等級；其附魔也依該等級抽取                                                                                                                        |
| `enchantCosts`  | 否   | 3 個整數的清單，0 或以上 | `[1, 2, 3]` | 每個欄位被選中後拿走的等級                                                                                                                                                                    |
| `lapisCosts`    | 否   | 3 個整數的清單，1 或以上 | `[1, 2, 3]` | 每個欄位被選中後拿走的青金石，必須放在附魔台中                                                                                                                                                |
| `shelfCap`      | 否   | 整數，0 或以上           | `15`        | 最多計入多少個書架                                                                                                                                                                            |
| `shelfPower`    | 否   | 0 到 16 的數             | `1`         | 每個書架算作多少，對總數四捨五入                                                                                                                                                              |
| `keepLapis`     | 否   | 布林值                   | `false`     | `true`：放入附魔台的青金石在關閉介面後仍留在台中，顯示給下一位打開附魔台的玩家，附魔台被破壞時掉落。另一名玩家在別人已打開時再打開，會發現該欄位是空的。`false`：青金石不會留下，與原版相同。 |

介面仍在欄位旁及其提示中繪製原版的一、二、三；附魔台檢查與拿走的數量以檔案為準。

## 睡眠

`<namespace>/sleeping/*.json` 設定整個伺服器上床與跳過夜晚的運作方式。檔名由整合包自行決定；多個檔案會疊加，後面的檔案設定的鍵生效，沒有填寫的鍵保持原版。

```json
{
  "bedSetsSpawn": false,
  "bedSpawnByDay": true,
  "sleepShare": 50,
  "sleepLeavesOutBelow": 54,
  "sleepSays": "rdpl.sleep.asleep",
  "wakeSays": "rdpl.sleep.awake",
  "morningSays": "rdpl.sleep.morning",
  "sleepSaysIn": "chat"
}
```

| 鍵                    | 必填 | 值                  | 預設值  | 作用                                                                                                                                                      |
| --------------------- | ---- | ------------------- | ------- | --------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `bedSetsSpawn`        | 否   | 布林值              | `true`  | `true`：在床上睡覺會移動玩家已有的重生點。`false`：在床上睡覺不再移動玩家已有的重生點；床的介面改為顯示「設定重生點」按鈕。沒有有效重生點的玩家仍會獲得床 |
| `bedSpawnByDay`       | 否   | 布林值              | `false` | `true`：白天使用床會把重生點設在那裡，除非玩家潛行。`false`：不會。僅當 `bedSetsSpawn` 為 `false` 時讀取                                                  |
| `sleepShare`          | 否   | 0 到 100 之間的整數 | `100`   | 必須入睡才能跳過夜晚的計入玩家百分比；`0` 表示只要一人入睡即可                                                                                            |
| `sleepLeavesOutBelow` | 否   | 整數 (Y)            | 無      | 站在此 Y 以下的清醒玩家不計入                                                                                                                             |
| `sleepSays`           | 否   | 語言鍵或文字        | 無      | 有人入睡時發給該維度玩家的文字                                                                                                                            |
| `wakeSays`            | 否   | 語言鍵或文字        | 無      | 夜晚尚未結束時有人離開床的文字                                                                                                                            |
| `morningSays`         | 否   | 語言鍵或文字        | 無      | 睡覺跳過夜晚時的文字                                                                                                                                      |
| `sleepSaysIn`         | 否   | `chat` 或 `bar`     | `chat`  | 三條文字顯示的位置：聊天或動作列                                                                                                                          |

文字可使用 `%1$s` 玩家名稱、`%2$s` 入睡的玩家數、`%3$s` 計入的玩家數、`%4$s` 被排除的玩家數；早晨的文字會指出最後入睡的玩家之一。值可以是 RDPL 現成的鍵（`rdpl.sleep.asleep`、`rdpl.sleep.awake`、`rdpl.sleep.morning`）之一、整合包自己語言檔中的鍵，或照原樣顯示的純文字。

將 `bedSetsSpawn` 設為 `false` 時，床的介面在床不是玩家的重生點時顯示「設定重生點」按鈕；是重生點時顯示藍色文字；玩家還沒有重生點、而這張床將成為重生點時顯示紅色文字；按鈕移動重生點之後顯示綠色文字。用 `/spawnpoint` 設定的重生點算作玩家已有的重生點。`bedSpawnByDay` 開啟時，原版自己的提示行會說明重生點已設定。客戶端沒有 RDPL 的玩家沒有按鈕，重生點仍留在原處。

`sleepShare` 會在伺服器啟動時於每個維度設定 `playersSleepingPercentage` 遊戲規則；若某維度自己的 `gamerules` 檔案列出了該規則，則保留其值，而管理員以 `/gamerule` 設定的值會在下次啟動時被改回，前提是該鍵已設定。`sleepLeavesOutBelow` 是 RDPL 自己的計數，因此原版動作列中的入睡人數仍顯示原版的數字。

環境中的 `rules.sleep` 設為 `false` 時，該維度完全無法睡覺（[環境](06-the-world.md#環境)）。

## 方塊掉落物

*合成、戰利品與交易*

`<namespace>/block_drops/*.json`

檔案名稱由你決定，只有資料夾會被讀取，而且多個檔案可以疊加。

方塊的戰利品表決定它掉落什麼，但提供戰利品表會整個接管原有的表，而且戰利品表無法給出經驗值。這裡的一條規則指定一個方塊，以及破壞它時在常規掉落物之外或取而代之的掉落內容，包括經驗值，同時不動到該方塊自己的戰利品表。

```json
{
  "block": "minecraft:stone",
  "replace": false,
  "advancement": "mypack:deep_miner",
  "drops": [
    { "item": "minecraft:diamond", "count": "1-2", "chance": 0.05, "fortune": 1, "silkTouch": "never" },
    { "item": "minecraft:emerald", "silkTouch": "only" },
    { "experience": "2-4", "chance": 0.5 }
  ]
}
```

`<namespace>/block_drops/*.json`

```json
{
  "block": "minecraft:wheat",
  "properties": { "age": "7" },
  "drops": [
    { "item": "minecraft:gold_nugget", "chance": 0.1 }
  ]
}
```

一條規則可以用腳本取代掉落物，也可以與掉落物並行執行。這一條會以參數和共用的 include 執行一個腳本檔，且本身不掉落任何東西：

```json
{
  "block": "minecraft:stone",
  "scriptFile": "scripts/deep_stone.js",
  "args": { "tier": 2 },
  "include": ["scripts/common.js"]
}
```

| 鍵            | 必填         | 值                           | 預設    | 作用                                                                                                                                              |
| ------------- | ------------ | ---------------------------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------- |
| `block`       | 是           | 方塊 id                      |         | 規則所監看的方塊                                                                                                                                  |
| `properties`  | 否           | 屬性到值的物件               | 無      | 只匹配帶有這些值的狀態，例如原木上的 `{ "axis": "x" }`；不寫則匹配所有狀態。1.12.2 的 `meta` 不會被讀取                                           |
| `replace`     | 否           | 布林值                       | `false` | `true`：在擲出這些掉落物之前，先丟棄常規掉落物。`false`：保留常規掉落物                                                                           |
| `advancement` | 否           | `namespace:path`             | 無      | 該規則只對擁有這項進度的玩家生效，因此同一個方塊可以在此之前掉落一種東西，在此之後掉落另一種                                                      |
| `once`        | 否           | 物件                         | 無      | 讓規則對每位玩家只生效一次。`per` 必須是 `player`，`grant` 為進度的 ID。規則只對尚未取得 `grant` 進度的玩家生效，並在規則執行後授予該進度。見下文 |
| `runs`        | 否           | 函數 ID                      | 無      | 每次規則生效時執行的函數，執行者為破壞方塊的玩家；沒有玩家時則在方塊處執行。沒有任何整合包提供的函數會記錄於日誌                                  |
| `when`        | 否           | 物件                         | 無      | 依與卡片 `when` 相同的鍵判斷這次破壞；省略時不做檢查                                                                                              |
| `script`      | 否           | 文字                         | 無      | 行內腳本文字，用來取代 `scriptFile`，兩者不可同時使用。它會看到方塊的位置 `pos`，並可讀取旁邊的 `drops` 與 `state`。回傳 `"cancel"` 會清除掉落物  |
| `scriptFile`  | 否           | `scripts/<name>.js`          | 無      | 以與 `script` 相同的方式執行的腳本檔，用來取代它                                                                                                  |
| `args`        | 否           | 物件                         | 無      | 腳本讀取的 `args` 值。非物件的值會被記錄並忽略                                                                                                    |
| `include`     | 否           | `scripts/<name>.js` 或其清單 | 無      | 會先執行的腳本檔案，與該腳本位於同一範圍                                                                                                          |
| `drops`       | 否，有腳本時 | 掉落物清單                   |         | 方塊被破壞時，每一項各自單獨擲骰                                                                                                                  |

每一項掉落物：

| 鍵           | 必填                    | 值                          | 預設     | 作用                                                                                                                                                                                                           |
| ------------ | ----------------------- | --------------------------- | -------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `item`       | 是，除非有 `experience` | 物品 id                     |          | 掉落什麼                                                                                                                                                                                                       |
| `experience` | 否                      | 數字或 `low-high`           |          | 取代物品，以經驗球的形式給出這麼多經驗值，在範圍內均勻擲出。`chance` 和 `silkTouch` 的適用方式與物品相同                                                                                                       |
| `count`      | 否                      | 數字或 `low-high`           | `1`      | 數量多少，在範圍內均勻擲出                                                                                                                                                                                     |
| `chance`     | 否                      | 小數                        | `1.0`    | 掉落發生的機率，`0.05` 表示每二十次破壞掉一次                                                                                                                                                                  |
| `fortune`    | 否                      | 整數                        | `0`      | 工具上每一級幸運，最多額外增加這麼多個                                                                                                                                                                         |
| `silkTouch`  | 否                      | `either`、`only` 或 `never` | `either` | 該掉落物是需要絲綢之觸的收穫、拒絕絲綢之觸，還是不在意。當玩家用絲綢之觸工具破壞一個依 1.12.2 的判斷方式可被絲綢之觸採集的方塊時，即視為絲綢之觸採集：沒有方塊實體的完整方塊，或玻璃片、鐵柵欄、蜘蛛網與終界箱 |

規則會看到每一次會掉落方塊戰利品的破壞，與 1.12.2 相同：玩家的破壞，以及爆炸、活塞、流動的水、生物，還有正在挖穿該方塊的資源包生物，這些情況會擲出每一條沒有 `advancement` 的規則。當爆炸削減方塊自己的掉落物時，這裡每個擲出的物品以相同的機率保留；經驗值不會被削減。同一個方塊的多條規則全部生效，其中任何一條的 `replace` 都會先清除常規掉落物。

`when` 也可以帶有 `script` 成員。只有腳本、沒有掉落物的規則也是有效的。腳本會在 `runs` 函式之後執行；若腳本回傳 `"cancel"`，就會清除該次破壞的掉落物。完整的腳本規範請見[任何定義中的腳本](09-control-1.md#任何定義中的腳本)。

**`block` 中的標籤。** `block` 也可以是以 `#` 書寫的方塊標籤，例如 `"#minecraft:logs"`。標籤規則可選地帶有 `properties` 物件，將其限定為具有這些方塊狀態值的方塊，與單一方塊的規則相同。標籤 id 不合法會記錄日誌，該檔案被忽略。成員在首次需要該規則時確定，並在每次重新載入後重新確定。

**每位玩家一次。** `once` 讓獎勵每位玩家只發放一次，並以進度記住誰已經領取過。`per`（必須為 `player`）與 `grant` 都是必填，缺少任一項或 `once` 不是物件時，該檔案會被忽略並記錄於日誌。這項規則只計算伺服器上的真實玩家，不適用於爆炸、機器或假玩家，且僅在該玩家尚未取得 `grant` 進度時生效。規則掉落物品並執行函數後，玩家會取得該進度，因此下一次破壞不會有任何效果。若沒有任何整合包提供該進度，日誌會說明規則已略過，且永遠不會生效。`once` 可與 `advancement` 併用，後者同樣必須成立。

```json
{
  "block": "minecraft:dirt",
  "replace": true,
  "once": { "per": "player", "grant": "mypack:first_dirt" },
  "runs": "mypack:first_dirt",
  "drops": [ { "item": "minecraft:diamond" } ]
}
```

## 右鍵收穫

*合成、戰利品與交易*

`<namespace>/harvests/*.json`

檔案名稱由你自行決定，只會讀取這個資料夾，多個檔案會疊加。

右鍵點擊成熟的作物通常沒有任何效果。這裡的檔案會讓所列作物在成熟時可由玩家右鍵收穫：作物掉落平常的戰利品，並立即在原地以年齡 0 重新種下，一次點擊就取代了破壞方塊再補種的兩個步驟。沒有檔案時一切照舊；想把選擇權交給玩家的資源包，可以在 `requires` 中加入 `config:` 項目，做法與「資源包選項」一節相同。

```json
{
  "requires": ["config:enableRightClickHarvest"],
  "crops": ["minecraft:wheat", "minecraft:carrots", "minecraft:potatoes", "minecraft:beetroots", "minecraft:nether_wart"],
  "replant": true
}
```

`<namespace>/harvests/*.json`

```json
{
  "crops": ["minecraft:beetroots", "minecraft:nether_wart"],
  "age": 3,
  "replant": true
}
```

| 鍵         | 必填 | 值           | 預設                   | 作用                                                                                 |
| ---------- | ---- | ------------ | ---------------------- | ------------------------------------------------------------------------------------ |
| `crops`    | 是   | 方塊 ID 清單 |                        | 右鍵即可收穫的作物方塊，原版或資源包的皆可。沒有任何東西註冊的方塊會被略過並寫入日誌 |
| `age`      | 否   | int          | 該方塊允許的最大 `age` | 檔案內所有作物視為成熟的年齡                                                         |
| `replant`  | 否   | boolean      | `true`                 | `true`：作物原地回到年齡 0。`false`：掉落後被移除                                    |
| `requires` | 否   | 字串清單     | 無                     | 必須存在的模組 ID、資源包命名空間或 `config:` 選項，與所有定義相同                   |

任何帶有整數屬性 `age` 的方塊都可以列入。未成熟的作物、潛行的玩家和旁觀者仍依一般右鍵處理。掉落與破壞該作物時相同，會計入手持工具的幸運以及「方塊掉落」一節的所有規則；重新種下時，若掉落物中有一顆該作物的種子，就會從中扣除一顆。村民的 `harvestFarmland` 任務是獨立的，不受影響。

## 礦脈連鎖挖掘

*合成、戰利品與交易*

`<namespace>/veins/*.json`

檔案名稱由你自行決定，只會讀取這個資料夾，多個檔案會疊加。

用鎬子挖礦石，通常只會破壞那一個方塊。這裡的檔案會指定一組方塊和能一次挖完它們的工具：生存模式下的玩家用主手中的某個工具破壞組內方塊時，與它相鄰的同類方塊也會由近到遠一併破壞，直到達到上限。沒有檔案時一切照舊；想把選擇權交給玩家的資源包，可以在 `requires` 中加入 `config:` 項目，做法與「資源包選項」一節相同。

```json
{
  "requires": [],
  "blocks": ["minecraft:coal_ore", { "block": "minecraft:oak_log", "properties": { "axis": "y" } }],
  "tools": ["minecraft:iron_pickaxe", "minecraft:diamond_pickaxe"],
  "limit": 16,
  "hunger": 0.5,
  "advancement": "mypack:found_ore"
}
```

| 鍵            | 必填 | 值                                                                               | 預設  | 作用                                                                              |
| ------------- | ---- | -------------------------------------------------------------------------------- | ----- | --------------------------------------------------------------------------------- |
| `blocks`      | 是   | 方塊 ID 清單，寫法與硬度群組相同：1.12.2 用 `meta`，1.20.1 及以後用 `properties` |       | 方塊組。同一條礦脈只含同一種方塊，組內兩種不同的方塊不會連在一起                  |
| `tools`       | 是   | 物品 ID 清單，1.12.2 中為 `modid:item:meta`                                      |       | 第一個方塊被破壞時持在主手中的工具。不存在的物品會被略過並寫入日誌                |
| `limit`       | 否   | int，1 到 256                                                                    | `16`  | 除第一個方塊外最多破壞的方塊數                                                    |
| `hunger`      | 否   | float，0 或更大                                                                  | `0.1` | 每多破壞一個方塊消耗的飢餓點數。1 點相當於 4 點消耗度。第一個方塊照常消耗原版的量 |
| `advancement` | 否   | 文字                                                                             | 無    | 玩家必須擁有的進度，該組才對其生效。不填則對所有人生效                            |
| `requires`    | 否   | 字串清單                                                                         | 無    | 必須存在的模組 ID、資源包命名空間或 `config:` 選項，與所有定義相同                |

相鄰指面、稜或角相接，所以一個方塊有 26 個鄰居。只在生存模式下生效：創造和旁觀模式的玩家仍只破壞一個方塊。工具損壞或玩家飽食度降到 0 時停止。每個額外方塊都會掉落平常的戰利品，會計入手持工具的幸運以及「方塊掉落」一節的所有規則，並讓工具磨損一次。對硬度群組保留的方塊不會生效。這只是伺服器端的資源包資料，客戶端無需任何東西。沒有任何有效方塊或工具的檔案會被忽略並寫入一行錯誤日誌。

## 下落方塊柱

*合成、戰利品與交易*

`<namespace>/columns/*.json`

檔案名稱由你自行決定，只會讀取這個資料夾，多個檔案會疊加。

玩家破壞一個方塊時，緊貼其上方、已列出的下落方塊（沙礫、沙子）會連續一併被破壞，直到達到上限。每個方塊各自觸發一次破壞事件，所以領地保護等外掛可以阻止它。無論手持什麼，方塊柱都不會消耗工具耐久，也不受幸運、絲綢之觸、熔煉和飢餓影響。

```json
{
  "blocks": ["minecraft:gravel", {"block": "minecraft:sand"}, "minecraft:red_sand"],
  "limit": 256,
  "includeSelf": false,
  "unlessSneaking": false,
  "alternate": {"item": "minecraft:flint", "chance": 0.1}
}
```

| 鍵               | 必填 | 值                                                                               | 預設    | 作用                                                                                                                             |
| ---------------- | ---- | -------------------------------------------------------------------------------- | ------- | -------------------------------------------------------------------------------------------------------------------------------- |
| `requires`       | 否   | 字串清單                                                                         | 無      | 必須已載入的模組 ID，與其他地方相同。                                                                                            |
| `blocks`         | 是   | 方塊 ID 清單，寫法與硬度群組相同：1.12.2 用 `meta`，1.20.1 及以後用 `properties` |         | 方塊比對，寫法與礦脈連鎖挖掘的 `blocks` 相同。                                                                                   |
| `limit`          | 否   | int，1 到 256                                                                    | `256`   | 被破壞方塊上方最多清除的方塊數。                                                                                                 |
| `includeSelf`    | 否   | bool                                                                             | `false` | `true`：破壞清單中的方塊也會清除其上方的清單方塊。`false`：不會。                                                                |
| `unlessSneaking` | 否   | bool                                                                             | `false` | `true`：潛行的玩家只破壞這一個方塊。`false`：潛行不改變會破壞的方塊。                                                            |
| `dropRules`      | 否   | 布林值                                                                           | `false` | `true` 時，每個柱狀方塊的掉落物都會經過「方塊掉落物」下的每條規則，與作物收穫相同。`false`：這些規則不會套用於柱狀方塊的掉落物。 |
| `alternate`      | 否   | 含 `item` 與 `chance`（0 到 1）的物件                                            | 無      | 柱中每個方塊在擲骰成功時掉落 `item`，失敗時掉落其自身的方塊物品。不填則每個方塊以幸運 0 掉落平常的戰利品。                       |

假玩家從不觸發方塊柱，創造模式的玩家不會獲得掉落物。檔案會疊加，使用第一個其方塊包含被破壞方塊上方那個方塊的檔案。載入時日誌寫入 `Loaded N falling column group(s)`，而指定了未註冊方塊或 `alternate` 有誤的檔案會寫入一條錯誤日誌。

## 樹葉消失

*合成、戰利品與交易*

`<namespace>/leaf_decay/*.json`

檔案名稱由你自行決定，只會讀取這個資料夾，一個檔案寫一條規則，多個檔案會疊加。

當緊鄰樹葉的方塊發生變化，例如原木被移除時，該樹葉會在 `minTicks` 與 `maxTicks` 之間的隨機延遲後被排定一次消失刻，而不必等待原版的隨機刻。樹葉是否真的掉落，接著由原版自身的消失判定決定：仍與原木相連的樹葉會保留，標記為持久化的樹葉（例如玩家放置的）則永遠不會被觸碰。

```json
{
  "blocks": ["minecraft:oak_leaves", "minecraft:birch_leaves"],
  "tag": ["minecraft:leaves"],
  "except": {"blocks": ["minecraft:azalea_leaves"]},
  "dimensions": ["minecraft:overworld"],
  "minTicks": 10,
  "maxTicks": 60
}
```

| 鍵           | 必填   | 值                                                                      | 預設     | 作用                                                                                |
| ------------ | ------ | ----------------------------------------------------------------------- | -------- | ----------------------------------------------------------------------------------- |
| `requires`   | 否     | 字串清單                                                                | 無       | 必須已載入的模組 ID，與其他地方相同。                                               |
| `blocks`     | 三選一 | 方塊 ID 清單，或帶有 `block` 和 `properties` 的物件（用於指定一個狀態） |          | 規則涵蓋的樹葉方塊，寫法與下落方塊柱的 `blocks` 相同。1.12.2 的 `meta` 不會被讀取。 |
| `tag`        | 三選一 | 方塊標籤 ID 清單，例如 `minecraft:leaves`，不帶 `#`                     |          | 規則涵蓋的方塊所屬的方塊標籤。這些 ID 在規則載入時讀取。                            |
| `all`        | 三選一 | bool                                                                    | `false`  | `true`：所有可能消失的樹葉方塊都會被涵蓋。`false`：不會。                           |
| `except`     | 否     | 含 `blocks` 和 `tag` 的物件                                             | 無       | 即使上面的鍵列出了，規則也不涵蓋的樹葉，寫法相同。                                  |
| `dimensions` | 否     | 維度 ID 清單，例如 `minecraft:overworld` 或 `minecraft:the_nether`      | 所有維度 | 規則生效的維度。                                                                    |
| `minTicks`   | 否     | int，1 到 1200                                                          | `10`     | 樹葉消失刻之前的最短延遲。                                                          |
| `maxTicks`   | 否     | int，1 到 1200                                                          | `60`     | 最長延遲，不能小於 `minTicks`。                                                     |

一條規則至少需要 `blocks`、`tag`、`all` 之一；三者都沒有的檔案會寫入一條錯誤日誌並被忽略，`maxTicks` 小於 `minTicks` 的檔案同樣如此。依檔案順序，第一條涵蓋該樹葉與維度且未將其排除的規則決定延遲。只涵蓋原版允許消失的樹葉，且只作用於世界會進行刻更新的位置。Dynamic Trees 的樹葉永遠不會被觸碰，即使檔案列出了它。這是伺服器端的資料包內容，客戶端不需要任何東西；沒有檔案時不會有額外負擔，樹葉的行為與現在一樣。第一個 `leaf_decay` 檔案需要重新啟動。載入時日誌寫入 `Loaded N leaf decay rule(s)`。`blocks` 中沒有已註冊方塊、且 `tag` 沒有給出有效 ID 的檔案會寫入 `Leaf decay <key> names no registered blocks, ignoring it`，而無效的 `tag` 會記錄為已跳過。

## 樹木生長規則

*合成、戰利品與交易*

`<namespace>/tree_growth/*.json`

一條規則會把樹木生長交給並非你的樹苗：原版樹苗或其他模組的樹苗。它與[樹苗](03-blocks-and-items-1.md#樹苗)一節中 `sapling` 方塊的生長鍵相同，且不註冊任何東西。檔案名稱由你自行決定，只會讀取這個資料夾，多個檔案會疊加。

```json
{
  "saplings": ["minecraft:oak_sapling", { "block": "minecraft:birch_sapling" }, "#minecraft:saplings"],
  "chance": 0.2,
  "light": 9,
  "trees": [
    { "vanilla": "minecraft:birch_sapling", "weight": 2 },
    { "own": true }
  ],
  "growBy": "chance",
  "bonemeal": "step"
}
```

| 鍵                     | 必填 | 值                | 預設                       | 作用                                                                                                                                                                                                     |
| ---------------------- | ---- | ----------------- | -------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `saplings`             | 是   | 一個目標或清單    |                            | 規則接受的樹苗狀態。目標寫成 `"minecraft:oak_sapling"`、`{ "block": "minecraft:birch_sapling" }`，或方塊標籤 `"#minecraft:saplings"`。當兩條規則比對到同一個狀態時，先載入的那條生效，另一條寫入一條警告 |
| `chance`               | 否   | `0` 到 `1` 的數字 | 無：由方塊自己的隨機刻決定 | 隨機刻或生長刻計入的機率，`0.2` 即五分之一。給定時，RDPL 會取代方塊自己決定樹苗的隨機刻                                                                                                                  |
| `light`                | 否   | 整數，同樹苗一節  | 無：由方塊自己的隨機刻決定 | 給定時，RDPL 會取代方塊自己決定樹苗的隨機刻                                                                                                                                                              |
| 樹苗一節中的其他生長鍵 | 否   | 同樹苗一節        | 同樹苗一節                 | `trees`、`steps`、`blocked`、`growBy`、`stepTicks`、`catchUp`、`catchUpLimit`、`bonemeal`、`bonemealTicks`、`bonemealChecks`、`biomes`、`needsSky`、`needsWater` 與 `waterRange` 在這裡的作用與樹苗相同  |

沒有 `trees` 時，規則只改變它其他鍵所改變的部分。除了 `saplings` 之外沒有其他鍵的規則，會寫入一條警告且不做任何事。

規則從不讀取 `stages`、`soil`、`log`、`leaves`、`height`、`structure` 或 `structures`：由方塊自己的階段、生存判定與自己的樹決定這些。若規則指向你的某個 RDPL `sapling` 方塊，該規則會被跳過並寫入一條警告，因為該方塊自己的 JSON 就是它的規則。被比對到、既不能用骨粉、也不接受隨機刻的方塊會被跳過並寫入一條警告，因為 RDPL 無法讓它開始生長。

Dynamic Trees 樹苗永遠交給 Dynamic Trees 處理。指向它們的規則會被跳過，日誌也會說明。

以機率與隨機刻生長，需要 randomTickSpeed 大於 0；為 0 時，這類生長都不會發生。由世界生成或結構放置、並在 `time` 規則下的樹苗，只會從隨機刻開始，因此在 randomTickSpeed 為 0 時它會等待，而玩家種下的樹苗仍會生長。

## 花朵擴散

*合成、戰利品與交易*

`<namespace>/flower_spreads/*.json`

檔案名稱由你自行決定，只會讀取這個資料夾，多個檔案會疊加。

在草上使用骨粉會長出高草以及該生態域自帶的花。這裡放一個檔案，就會在方塊周圍額外加上你指定的花，可以來自任意模組，無論是玩家還是發射器使用骨粉都生效。原版的生長照常進行，這些花會加在它之上。沒有檔案則不會有任何變化；若整合包希望由玩家自己選擇，就在 `requires` 中加入 `config:` 項目，詳見資源包選項。

```json
{
  "on": ["minecraft:grass_block"],
  "flowers": ["minecraft:blue_orchid", {"block": "minecraft:dandelion"}],
  "tag": ["minecraft:small_flowers"],
  "everyMod": false,
  "radius": 3,
  "count": 4
}
```

| 鍵         | 必填 | 值                                                                               | 預設                                                                  | 作用                                                                                                                                         |
| ---------- | ---- | -------------------------------------------------------------------------------- | --------------------------------------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires` | 否   | 字串清單                                                                         | 無                                                                    | 必須已載入的模組 ID，或 `config:` 選項，與其他地方相同。                                                                                     |
| `on`       | 否   | 方塊 ID 清單，寫法與硬度群組相同：1.12.2 用 `meta`，1.20.1 及以後用 `properties` | `minecraft:grass`（1.12.2），`minecraft:grass_block`（1.20.1 及以後） | 使用骨粉的方塊。骨粉能催生的任何方塊都可以，例如作物。                                                                                       |
| `flowers`  | 否   | 方塊 ID 清單，可帶 `meta` 或 `properties`                                        | 無                                                                    | 要放置的花。不帶 `meta` 或 `properties` 的方塊會放置其任一狀態。                                                                             |
| `oreDict`  | 否   | 礦物辭典名稱清單（僅 1.12.2）                                                    | 無                                                                    | 註冊在這些礦物辭典名稱下的每個方塊都會加入花的清單。                                                                                         |
| `tag`      | 否   | 方塊標籤清單（1.20.1 及以後）                                                    | 無                                                                    | 這些標籤中的每個方塊都會加入花的清單。                                                                                                       |
| `everyMod` | 否   | bool                                                                             | `false`                                                               | `true`：加入每個模組的每種花：1.12.2 為每個花方塊，1.20.1 及以後為 `minecraft:small_flowers` 標籤，但不含凋零玫瑰。`false`：只加入列出的花。 |
| `radius`   | 否   | int，1 到 8                                                                      | `3`                                                                   | 花可以在方塊周圍多遠的圓形範圍內放置。                                                                                                       |
| `count`    | 否   | int，1 到 64                                                                     | `4`                                                                   | 每次使用骨粉最多放置的花數。                                                                                                                 |

花只會放在空氣中，位於所用方塊地面高度之上一格，或其上下一格的位置，並且只放在該花能夠存活的地方，絕不會放在所用方塊正上方的方塊中。花的清單在每次使用時重新讀取，因此其他模組稍後填入的標籤和礦物辭典名稱同樣生效。檔案會疊加，使用第一個 `on` 包含該方塊的檔案。檔案至少需要 `flowers`、`oreDict`、`tag` 或 `everyMod` 之一。載入時日誌寫入 `Loaded N flower spread rule(s)`；沒有註冊 `on` 方塊或沒有花來源的檔案會寫入錯誤日誌並被忽略。在 1.20.1 及以後，使用 `oreDict` 的檔案會寫入警告，建議改用 `tag`。這是伺服器端資料，客戶端無需任何內容。

## 搬運

*合成、戰利品與交易*

`<namespace>/carries/*.json`

檔案名稱由你自行決定，只會讀取這個資料夾，多個檔案會疊加。

潛行並以空的主手右鍵，會拿起清單中的方塊或生物；潛行時右鍵方塊，會把它放回被點擊的那一面。搬運中的方塊保留其方塊實體資料，搬運中的生物保留其全部實體資料。搬運者以一半速度移動，動作列會顯示正在搬運的東西，所搬之物在死亡和重新連線後仍保存在玩家資料裡。

```json
{
  "requires": ["config:enableCarrying"],
  "blocks": ["minecraft:chest", "minecraft:furnace", { "block": "minecraft:barrel", "properties": { "facing": "up" } }],
  "mobs": ["minecraft:cow", "minecraft:sheep"]
}
```

| 鍵                | 必填 | 值                        | 預設    | 作用                                                                                                                                                                                  |
| ----------------- | ---- | ------------------------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `blocks`          | 否   | 方塊 ID 或比對物件的列表  | 無      | 可以搬運的方塊，來自原版或資料包。每個條目的寫法與礦脈連鎖挖掘的 `blocks` 條目相同：一個 ID，或帶 `block` 和 `properties` 的物件。沒有任何東西註冊的方塊會被跳過並記一行日誌          |
| `mobs`            | 否   | 實體 ID 清單              | 無      | 可以搬運的生物，依實體 ID 指定，原版或資源包中的都可以。沒有任何東西註冊的 ID 會被略過，並在記錄檔中記一行                                                                            |
| `onDeath`         | 否   | `keep`、`drop`、`release` | `keep`  | 攜帶者死亡時，所攜帶的內容如何處理。`keep`：留在玩家的資料中。`drop`：方塊以物品掉落，生物則被放走。`release`：方塊放在玩家死亡的位置；若該位置已被占用，則以物品掉落，生物同樣被放走 |
| `includeVariants` | 否   | 布林值                    | `false` | `true`：此檔案中列出的生物，也涵蓋以其為基礎的實體變體。`false`：只搬運完全相符的 ID。                                                                                                |
| `requires`        | 否   | 字串清單                  | 無      | 必須存在的模組 ID、資源包命名空間或 `config:` 選項，與所有定義相同                                                                                                                    |

只能寫 ID，不能用標籤。門、高大的植物和床這類兩格結構無法搬運，受保護的方塊和硬度低於 0 的方塊也不能。拿起生物時，騎乘者會被甩下，拴繩不作特殊處理，搬運者身上不會繪製任何東西。搬運的資料在遊戲升級時不會經過資料修復，方塊或生物已無法解析的搬運狀態會被清除，並在記錄檔中記一行錯誤。帶有儲存介面的資源包生物，在潛行時會被拿起，而不是開啟介面。

## 成對的門

*合成、戰利品與交易*

`<namespace>/paired_doors/*.json`

檔名由你自訂，只讀取該資料夾，多個檔案會疊加生效。

緊貼著另一扇門、且鉸鏈鏡像對稱的門會一起移動。玩家使用其中一扇門、紅石訊號改變它、或生物開關它時，另一扇門會隨之開關，使雙開門的行為像一扇門。沒有檔案時不會有任何變化；若資源包希望配對由玩家選擇，就在 `requires` 中加入 `config:` 項目，見資源包選項。

```json
{
  "requires": [],
  "blocks": ["minecraft:oak_door", {"block": "mypack:gate_door"}],
  "tag": ["minecraft:wooden_doors"],
  "all": false,
  "unlessSneaking": true,
  "mobs": false
}
```

| 鍵               | 必填 | 值                                | 預設    | 作用                                                                                                                                                                     |
| ---------------- | ---- | --------------------------------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `requires`       | 否   | 字串清單                          | 無      | 必須存在的模組 id、資源包命名空間或 `config:` 選項，與其他地方相同。                                                                                                     |
| `blocks`         | 否   | 方塊 ID 清單，或帶 `block` 的物件 | 無      | 本規則涵蓋的門。只能寫 ID：門的方塊狀態只保存朝向、鉸鏈和開啟狀態，不保存種類，因此無法藉此挑出某一種門。規則需要 `blocks`、`tag` 或 `all`，否則會記錄一條錯誤並被忽略。 |
| `tag`            | 否   | 方塊標籤 ID 清單                  | 無      | 本規則涵蓋的門所屬的方塊標籤。不是有效標籤 ID 的標籤會記錄一條錯誤並被略過。                                                                                             |
| `all`            | 否   | 布林值                            | `false` | `true`：所有模組的所有門都計入，無需清單。`false`：只有列出的門會計入。                                                                                                  |
| `unlessSneaking` | 否   | 布林值                            | `true`  | `true`：潛行中的玩家只移動他所使用的那扇門。`false`：潛行中的玩家也會移動配對門。                                                                                        |
| `mobs`           | 否   | 布林值                            | `false` | `true`：由生物、指令或其他模組程式碼改變的門也會移動其配對門。`false`：維持現有行為。                                                                                    |

兩扇門成對的條件是：配對門緊貼著該門、鉸鏈鏡像對稱且朝向相同、受同一規則涵蓋、處於變化前該門所處的開關狀態，並且可以用手以同樣方式開啟。無法用手開啟的門，例如鐵門，只與同種的門配對，並跟隨紅石和生物，但手動點擊從不移動它。任一門上的紅石訊號會同時移動兩扇門；被紅石供電的配對門永遠不會被它的配對門關上。除玩家點擊和紅石之外的變化都視為生物變化，只有 `mobs` 為 true 時配對門才會跟隨。點擊只有在玩家依宣告規則可以使用兩扇門時才會移動配對門；紅石或生物變化只有在兩扇門的宣告擁有者相同時才會移動它。假玩家從不移動配對門，活板門和柵欄門不包括在內。載入時會記錄 `Loaded N paired door rule(s)`，指向未註冊方塊且沒有有效標籤的檔案會記錄一行錯誤並被忽略。

## 活塞轉換

*合成、戰利品與交易*

`<namespace>/piston_conversions/*.json`

檔名由你自訂，只讀取該資料夾，多個檔案會疊加生效。

活塞推動方塊時，會把該方塊轉換成另一種方塊：方塊移動一格，落地時以新方塊的樣子出現。檔案包含一個物件或物件清單，每個物件對應一種方塊。

```json
[
  { "block": "minecraft:cobblestone", "becomes": "minecraft:stone" },
  { "block": { "block": "minecraft:oak_log", "properties": { "axis": "x" } }, "becomes": "minecraft:stripped_oak_log[axis=x]" },
  { "block": "mypack:raw_clay", "becomes": "mypack:pressed_clay", "requires": ["mypack"] }
]
```

| 鍵         | 必填 | 值                                           | 預設 | 作用                                                                                                                                                                                                  |
| ---------- | ---- | -------------------------------------------- | ---- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `block`    | 是   | 方塊 ID，或帶 `block` 與 `properties` 的物件 | 無   | 被推動時會轉換的方塊。ID 涵蓋該方塊的所有狀態；帶 `properties` 的物件只涵蓋具有那些值的狀態。未知方塊會記錄一行並略過該項。1.12.2 的 `命名空間:名稱:meta` ID 會記錄一條警告，並涵蓋該方塊的所有狀態。 |
| `becomes`  | 是   | 方塊 ID，需要時加上 `[property=value,...]`   | 無   | 方塊落地後變成的樣子；未指定的狀態保留方塊的預設值。未知或未給出的方塊會記錄一行並略過該項。                                                                                                          |
| `requires` | 否   | 字串清單                                     | 無   | 必須存在的模組 ID、資源包命名空間或 `config:` 選項，與其他地方相同。                                                                                                                                  |

只有推動會觸發轉換：黏性活塞拉回方塊時，方塊保持原狀。帶 `properties` 的規則優先於整種方塊的規則；若兩個項目指定同一方塊或狀態，最後讀到的那個生效。活塞會破壞而非移動的方塊（例如花），以及被推著走的物品，都不會被轉換。方塊在移動時就會顯示新的外觀，推動途中儲存的世界會保留新方塊。在玩家沒有該資源包的伺服器上，他們會看到舊方塊移動，落地後才看到新方塊。每次重新載入都會從沒有規則開始，所以拿掉檔案後轉換就會停止。載入時會記錄 `Loaded N piston conversion(s)`，其中 N 計入規則涵蓋的每種完整方塊，以及每個單獨的方塊狀態。

## 玩家戰利品

*合成、戰利品與交易*

`<namespace>/player_loot/*.json`

檔案名稱由你決定，只有資料夾會被讀取，而且多個檔案可以疊加。

遊戲沒有替玩家提供專屬的戰利品表：死亡時只掉落物品欄，也沒有資源包可以覆寫的表名。RDPL 新增了一張，在玩家死亡時擲出：

```json
{
  "table": "mypack:entities/player",
  "mode": "add",
  "rollOnKeepInventory": false,
  "dropLoose": false
}
```

一個項目也可以只有腳本，沒有戰利品表，它同樣會接收自己的引數與引入檔：

```json
{
  "scriptFile": "scripts/death_toll.js",
  "args": { "toll": 5 },
  "include": ["scripts/common.js"]
}
```

| 鍵                    | 必填         | 值                           | 預設    | 作用                                                                                                                                  |
| --------------------- | ------------ | ---------------------------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------- |
| `table`               | 否，有腳本時 | 表名稱                       |         | 玩家死亡時擲出的戰利品表                                                                                                              |
| `mode`                | 否           | `add` 或 `replace`           | `add`   | 該表的物品是加入物品欄，還是取代物品欄                                                                                                |
| `rollOnKeepInventory` | 否           | 布林值                       | `false` | `true`：在保留物品欄的死亡中仍擲出該表。`false`：這類死亡不擲該表。                                                                   |
| `script`              | 否           | 文字                         | 無      | 以行內腳本文字取代 `scriptFile`，兩者不可並存。它會看到玩家死亡者 `entity`，並與 `drops` 並列。回傳 `"cancel"` 會清除該次死亡的掉落物 |
| `scriptFile`          | 否           | `scripts/<name>.js`          | 無      | 與 `script` 相同方式執行的腳本檔，取代它                                                                                              |
| `args`                | 否           | 物件                         | 無      | 腳本以 `args` 讀取的值。不是物件的值會記錄於日誌並忽略                                                                                |
| `include`             | 否           | `scripts/<name>.js` 或其清單 | 無      | 會先執行的腳本檔，與腳本位於同一作用域                                                                                                |
| `when`                | 否           | 物件                         | 無      | 判斷死亡的玩家：與卡片的 `when` 相同的鍵，另加 `script`，它會以 `player` 看見死亡的玩家。未通過時會暫停此項目                         |
| `dropLoose`           | 否           | 布林值                       | `false` | `true`：物品直接放在地面上，而不是加入死亡掉落物。`false`：物品加入死亡掉落物                                                         |

`add` 會把表中的物品與物品欄一起掉落，適合擊殺懸賞。`replace` 會丟棄物品欄，只掉落表中擲出的內容，但永遠不會丟棄[靈魂綁定](#靈魂綁定物品)物品。

`rollOnKeepInventory` 為 `false` 時，`keepInventory` 下的死亡（以及一律保留物品欄的旁觀者死亡）不會擲出任何東西。設為 `true` 則能讓保留物品欄的世界中，死亡依然有代價。

多個檔案會疊加，各自獨立判定。只要有任何一個適用的項目是 `replace`，物品欄就會在擲出之前被清空一次，因此與之並存的 `add` 項目仍然會生效。

這張表是一張依名稱查找的普通戰利品表：它可以放在資源包的 `loot_tables/entities/player.json`，可以是任何原版或模組的表，也可以由 `loot_injections` 觸及。戰利品上下文：死亡的玩家是被掠奪的實體，擊殺者（如果有）是擊殺的玩家，傷害來源也已設定，因此 `killed_by_player`、`entity_properties`、`random_chance_with_enchanted_bonus` 等等都能正常運作。

有一個戰利品函式是 RDPL 自有的，可用於任何帶有被掠奪實體的表：`rdpl:killed_name` 會以受害者的名稱為掉落物命名。`format` 決定顯示名稱的形式（`%s` 代表受害者，預設只顯示名稱），而 `tag` 則會把純名稱寫入一個 NBT 字串鍵，供自行讀取它的物品使用。

```json
{ "item": "mypack:human_skull", "weight": 1,
  "functions": [ { "function": "rdpl:killed_name", "format": "%s's Skull" } ] }
```

**墓碑模組。** 擲出的物品會在任何墓碑模組讀取之前加入一般的死亡掉落物，所以它們會與其他物品一起進入墓碑（`replace` 會讓表的內容而不是物品欄進入墓碑）。無需任何設定。

`dropLoose` 完全繞過掉落物清單：物品會被直接放進世界，所以墓碑模組永遠看不到它們；物品欄進入墓碑，表中的物品則散落在地上留給擊殺者。適用於屬於擊殺者而不是受害者墓碑的戰利品。沒有墓碑模組時，它幾乎沒有差別。注意：這些物品在下游任何環節取消掉落之前就已經存在，所以凡是在死亡被取消後不應保留的項目，都應當關閉它。

腳本項目會在其戰利品表之後執行（若有戰利品表），而回傳 `"cancel"` 的腳本會清除該次死亡的掉落物，與生物掉落相同。完整的腳本規範見[任何定義中的腳本](09-control-1.md#任何定義中的腳本)。

在 `data` 設定類別中將 `playerLoot` 設為 `false`，即可完全關閉該資料夾。

## 靈魂綁定物品

*合成、戰利品與交易*

`<namespace>/soulbound/*.json`

資料夾在 1.12.2 上是 `assets/`，在現代版本上是 `data/`，與 `player_loot` 相同。檔名由你自己決定，多個檔案可以疊加，每個檔案只設定一種標記。一個檔案中恰好要有 `enchantment`、`items` 和 `nbt` 中的一個；一個都沒有或超過一個的檔案會被記入日誌並跳過。

```json
{
  "enchantment": "mypack:binding_soul",
  "loseChance": 0.25,
  "rollOnKeepInventory": false,
  "graves": "player",
  "loseFirst": false,
  "keepVanishing": false,
  "tooltip": "Soulbound"
}
```

```json
{ "items": ["minecraft:elytra", "mypack:ruby_blade"], "tooltip": "mypack.tooltip.bound" }
```

```json
{ "nbt": "mypack_soulbound", "loseChance": 0.1 }
```

| 鍵                    | 必填   | 值                  | 預設                                           | 作用                                                                                                                                                                                                           |
| --------------------- | ------ | ------------------- | ---------------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `enchantment`         | 三選一 | 附魔 ID             |                                                | 任何已註冊的附魔：資源包自訂的、原版的或其他模組的。等級為 1 或以上的堆疊會被標記。未知的 ID 會記錄一次日誌，並在使用時跳過該檔案                                                                              |
| `items`               | 三選一 | 物品 ID 清單        |                                                | 無論其標籤如何都會標記這些物品。在 1.12.2 上，ID 後面可以寫 `:meta` 和 `:*`，與 `tooltips` 相同；現代版本只寫裸 ID                                                                                             |
| `nbt`                 | 三選一 | 標籤名              |                                                | 堆疊自身的根標籤中該布林值為 true 時被標記。在 26.x 上，它就是堆疊的自訂資料 `minecraft:custom_data`                                                                                                           |
| `loseChance`          | 否     | 0 到 1              | `0`                                            | 每次死亡標記消失的機率：對 `enchantment` 而言每次減一級（最後一級會移除附魔），對 `nbt` 而言是那個旗標。`items` 的標記無法失去，因此該鍵在那裡會被忽略並記錄一行日誌。0 表示永不，1 表示必定，中間的值不會取整 |
| `rollOnKeepInventory` | 否     | 布林值              | `false`                                        | `true`：在保留物品欄的死亡（keepInventory 規則或旁觀者）中擲這個機率。`false`：這類死亡不擲機率。與 `player_loot` 的名稱和預設值相同                                                                           |
| `graves`              | 否     | `player` 或 `grave` | `player`                                       | `player`：物品永遠不會進入掉落清單，因此任何墓碑模組都看不到它。`grave`：它隨掉落物一起走；取走或移除它的墓碑模組會保留它，否則它回到玩家身上                                                                  |
| `loseFirst`           | 否     | 布林值              | `false`                                        | `false`：本次死亡時物品返回，並且回到玩家身上時已失去標記。`true`：先擲機率，失去全部標記的物品會像其他物品一樣掉落                                                                                            |
| `keepVanishing`       | 否     | 布林值              | `false`                                        | `false`：帶有消失詛咒的物品仍會消失，與原版相同。`true`：標記優先，並且這樣的物品總是採用 `player` 模式，因為原版會在掉落物產生之前銷毀帶詛咒的物品                                                            |
| `baubles`             | 否     | 布林值              | `false`                                        | `true`：有標記、配戴在 Curios 欄位中的物品也會被保留，並在重生時若該欄位空著，便回到同一欄位。本行的欄位皆為 Curios 欄位，1.12.2 稱之為 Baubles。需要 Curios；沒有它，此鍵不會有任何作用。                     |
| `tooltip`             | 否     | 語言鍵或純文字      | `rdpl.tooltip.soulbound`（顯示為「靈魂綁定」） | 顯示的那一行。空字串則不顯示。已載入的語言檔案中有該語言鍵時使用語言鍵，否則使用純文字，與 `tooltips` 相同                                                                                                     |

同一個堆疊上有多個標記時，只要任何一個符合的條目成立，它就會被標記。只要任何一個符合條目把 `graves` 設為 `player`，它就是 `player`。每個符合的 `enchantment` 或 `nbt` 條目各自擲一次機率。符合條目中每個不同的非空 `tooltip` 各顯示一行。

**每次死亡。** `graves` 設為 `player`（預設值）時，被標記的物品會在死亡開始時移出物品欄，早於任何其他讀取它的東西，因此任何墓碑模組和掉落清單都看不到它。如果另一個模組取消了這次死亡，例如圖騰一類的效果，物品會被放回物品欄。

**keepInventory。** 在 keepInventory 規則下以及旁觀者的死亡中，原版會保留一切，因此不會移出任何標記的物品，也不會擲機率，除非 `rollOnKeepInventory` 為 `true`。

**墓碑。** `player` 物品會被擋在掉落物之外，並在重生時返回。`grave` 物品隨掉落物一起走：取走它的墓碑模組會保留它，留在掉落物中的則在重生時回到玩家身上。

**替換。** `player_loot` 中 `replace` 模式的表永遠不會丟棄靈魂綁定物品。

**消失。** 帶有消失詛咒且 `keepVanishing` 設為 `true` 的物品總是採用 `player` 模式，因為原版會在掉落物產生之前銷毀帶詛咒的物品。`keepVanishing` 設為 `false` 時，它與原版一樣消失。

**未覆蓋的範圍。** 原版物品欄之外的物品，例如 Curios 欄位等，不受此功能影響。

**data.soulbound。** `data` 設定類別中有 `soulbound`（預設 `true`，與 `playerLoot` 並列）。設為 `false` 時不讀取任何檔案，也不保留任何物品，並且不繪製提示。`vanillaClients` 為 `true` 時提示同樣關閉。僅在伺服端安裝、用戶端為原版時，標記依然有效；提示則需要用戶端安裝該模組。

## 飲食多樣性

*合成、戰利品與交易*

`<namespace>/diets/*.json`

檔名隨意，只讀取資料夾，而且只有一個檔案生效。如果有多個，使用最先載入的那個，其餘的會寫入日誌並被忽略。

通常一種食物無論吃多少次，飽足效果都一樣。在這裡放一個檔案後，玩家最近吃過的食物中已有的食物飽足較少，而多樣的飲食飽足較多。沒有這個檔案時，什麼都不會改變，也不會記錄任何內容。

```json
{
  "memory": 8,
  "tooltip": true,
  "repeat": [1.0, 0.5, 0.25],
  "exempt": ["minecraft:rotten_flesh", "minecraft:spider_eye", "#c:foods/raw_meat"],
  "variety": [ { "distinct": 4, "multiplier": 1.25, "effects": [ { "potion": "minecraft:regeneration", "duration": 200 } ] },
               { "distinct": 7, "multiplier": 1.5, "effects": [ { "potion": "minecraft:resistance" } ], "runs": "mypack:diet/well_fed" } ],
  "keepOnDeath": { "hunger": [4, 20], "saturation": [0, 20] }
}
```

| 鍵            | 必填 | 值                           | 預設    | 作用                                                                                                                                                                                                                                                                                |
| ------------- | ---- | ---------------------------- | ------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `memory`      | 否   | int ≥ 1                      | `10`    | 每位玩家記住的餐數，最早的一餐最先被忘掉                                                                                                                                                                                                                                            |
| `repeat`      | 否   | float ≥ 0 的清單             | `[1.0]` | 同一種食物第 1 次、第 2 次、第 3 次出現在記住的餐食中時的倍率，最後一項會一直重複                                                                                                                                                                                                   |
| `variety`     | 否   | 物件清單                     | 無      | 每個物件含有 `distinct`（int ≥ 1）和 `multiplier`（float ≥ 0）：記住的餐食中達到這麼多種不同的食物後，恢復量乘以 `multiplier`                                                                                                                                                       |
| `groups`      | 否   | 字串清單                     | 無      | 物品 ID 或以 `#` 開頭的物品標籤；符合的食物按該項目計算，取第一個符合項                                                                                                                                                                                                             |
| `exempt`      | 否   | 文字列表                     | 無      | 物品 ID 或以 `#` 開頭的物品標籤；與某一項相符的食物不受影響：不會被記住，不計入種類，其回復量也不會改變。優先於 `groups`                                                                                                                                                            |
| `effects`     | 否   | 物件列表                     | 無      | 寫在 `variety` 物件內：只要該檔位是玩家達到的最高檔位，每次用餐後給予的藥水效果。每項含 `potion`（效果 ID）、`duration`（單位為 tick，預設 `1200`）、`amplifier`、`ambient` 和 `showParticles`（預設 `false`）                                                                      |
| `runs`        | 否   | 函數 ID                      | 無      | 寫在 `variety` 物件內：當一餐把玩家從下方提升到該檔位時，以該玩家身分執行的函數，每次越過一次                                                                                                                                                                                       |
| `script`      | 否   | 文字                         | 無      | 寫在 `variety` 物件內：行內腳本文字，與同一餐上的 `runs` 一併執行，每次越過一次。同一檔位中不可與 `scriptFile` 並存                                                                                                                                                                 |
| `scriptFile`  | 否   | `scripts/<name>.js`          | 無      | 寫在 `variety` 物件內：與 `script` 相同方式執行的腳本檔                                                                                                                                                                                                                             |
| `args`        | 否   | 物件                         | 無      | 寫在 `variety` 物件內：腳本以 `args` 讀取的值。不是物件的值會記錄於日誌並忽略                                                                                                                                                                                                       |
| `include`     | 否   | `scripts/<name>.js` 或其清單 | 無      | 寫在 `variety` 物件內：會先執行的腳本檔，與腳本位於同一作用域                                                                                                                                                                                                                       |
| `keepOnDeath` | 否   | 物件                         | 無      | 死亡後重生時，新玩家承接舊玩家的飢餓值與飽和度，分別限制在 `hunger` 和 `saturation` 的範圍內；範圍是 0 到 20 之間的 `[最小, 最大]` 數對，預設 `[0, 20]`。沒有這個鍵時仍是原版的重置。只含這個鍵的檔案不算飲食檔案：它不設定飲食，也不算作唯一的飲食檔案。以第一個設定該鍵的檔案為準 |
| `tooltip`     | 否   | true 或 false                | `false` | `true`：每種食物的提示框會多顯示一行：玩家是否吃過它、從未吃過它，或它不計入。客戶端也需要安裝此包。`false`：食物提示框維持原樣                                                                                                                                                     |
| `messages`    | 否   | 物件                         | —       | 用餐後動作列文字：重複倍率低於 1 顯示 `repeat`，高於 1 顯示 `variety`；文字、語言鍵或 `""`；預設 `rdpl.diet.*`                                                                                                                                                                      |

出現無效值時，日誌中會記錄一條帶有檔名的錯誤，並跳過該檔案。不存在的效果會在給予時被略過。如果餐食從記憶中移出，玩家跌到該檔位以下後又升回，`runs` 會再次執行。`exempt` 中沒有相符任何物品的項目會在日誌中記錄一條帶有檔名和該項目的警告，只略過這一項，檔案的其餘部分照常載入。

凡是讀取隊伍或分數條件的地方，例如卡片的 `when`、閘門或獲得紅心的獎勵，旁邊都可以寫 `dietAtLeast`（int，至少為 1）：只要玩家記住的餐食中至少有這麼多種不同的食物（已套用 `groups`），它就成立。也可以在 `dietAtLeast` 旁邊加上 `"dietCount": "lifetime"`，統計玩家吃過的每一種不同食物，而不只是記住的餐食；`"dietCount": "memory"` 是預設值，也就是舊的行為。沒有飲食多樣性檔案時它永遠不成立，日誌會記錄一則錯誤。

玩家吃完後，食物實際恢復的飢餓值和飽和度（已計入原版自身的上限）會乘以同一個倍率。這個倍率是 `repeat` 中與該食物已在記住的餐食裡出現的次數對應的一項（一次也沒有時取第 1 項），乘以已達到的最大 `distinct` 所對應的 `variety` 檔位，檔位在檔案中的位置不限。`distinct` 是把清單截到 `memory` 之後，記住的餐食中（包括這一餐）不同食物的種類數。飢餓值的增量按半格四捨五入取整，新的飢餓值保持在 0 到 20 之間。飽和度按同一倍率變化，但不會超過新的飢餓值。在上面的範例中，連續吃的第二個蘋果只恢復一半，記住的第四種不同食物則恢復 1.25 倍。

原版、模組和資料包的所有食物都適用，包括在 `overrides` 中定義的食物。能恢復 1 點或以上飢餓值的食物總會被記住，即使玩家已經吃飽、沒有恢復任何數值，所以飢餓值已滿時吃金蘋果也會計入。不恢復飢餓值的食物，只有這一餐提高了飢餓值或飽和度時才計入；藥水和牛奶永遠不計入。像蛋糕這樣不是透過使用物品來吃的不在此列。進食記錄按玩家儲存，死亡和重新啟動後仍然保留。

除了記住的餐食，每位玩家還有一份終身列表：玩家吃過的每種不同食物，已套用 `groups` 和 `exempt`，且不受 `memory` 裁剪。它在死亡和重新啟動後仍然保留。存檔早於該列表的玩家，會在首次讀取時用記住的餐食補全一次。只有獎勵或 `dietAtLeast` 中寫了 `dietCount` 為 `lifetime` 時才讀取該列表：即心的獎勵或扣除，以及任何 `dietAtLeast`；`repeat` 和 `variety` 始終使用記住的餐食。

`consume_seconds` 為 0 的食物吃下時沒有可攔截的使用事件，因此不計入。

## 村民與交易

*合成、戰利品與交易*

`<namespace>/villagers/*.json`

檔案的路徑就是職業的註冊名稱，因此 `mypack/villagers/jeweller.json` 會註冊 `mypack:jeweller`，隨後交易會在 `profession` 中引用它。

```json
{
  "jobSite": "mypack:gem_bench",
  "workSound": "minecraft:entity.villager.work_toolsmith"
}
```

| 鍵          | 必填 | 值       | 預設 | 作用                                                                                                                                                                                                 |
| ----------- | ---- | -------- | ---- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `jobSite`   | 否   | 方塊名稱 | 無   | 村民認領以擔任該職業的方塊，就像鍛造台讓村民成為工具匠那樣。不寫時，沒有任何方塊會分配這個職業：與 1.12.2 一樣，生成或繁殖出的村民會被隨機分配到它，一直保持，而且沒有可工作的方塊，因此永遠不會補貨 |
| `workSound` | 否   | 音效名稱 | 無   | 它在該方塊處工作時播放的聲音                                                                                                                                                                         |

職業分支（career）是 1.12.2 的概念，遊戲已不再有：一個職業就是一套交易，所以原先有兩個職業分支的資源包要提供兩個村民檔案。村民的外觀是普通材質，放在 `assets/<namespace>/textures/entity/villager/profession/<name>.png` 和 `textures/entity/zombie_villager/profession/<name>.png`，與遊戲存放自己材質的位置完全相同。一筆交易如果同時寫了原版 1.12.2 的職業和它的 `career`，例如 `minecraft:smith` 配 `armor`，就會歸入該職業分支後來變成的職業，這裡是 `minecraft:armorer`。1.12.2 檔案中的 `texture` 和 `zombieTexture`，即資源包自帶的整張外觀，在資源包於這兩個路徑上沒有內容時會被複製過去，外觀會繪製在村民自己的外觀之上。

### 交易

*村民與交易*

`<namespace>/trades/*.json`

檔案名稱由你決定，只有資料夾會被讀取，而且多個檔案可以疊加。

```json
{
  "trades": [
    {
      "profession": "mypack:jeweller",
      "level": 1,
      "maxUses": 12,
      "xp": 2,
      "buy": { "item": "minecraft:emerald", "min": 2, "max": 4 },
      "buySecondary": { "item": "minecraft:paper", "min": 1 },
      "sell": { "item": "mypack:ruby", "min": 1 }
    }
  ]
}
```

| 鍵             | 必填 | 值       | 預設 | 作用                                                                             |
| -------------- | ---- | -------- | ---- | -------------------------------------------------------------------------------- |
| `profession`   | 是   | 職業名稱 |      | 這是誰的交易。原版 1.12.2 名稱連同它的 `career` 也會被讀取，見上文               |
| `level`        | 否   | 整數     | `1`  | 它出現在哪個交易等級，1 到 5。更高的等級併入 5 級，即村民所能達到的最高級        |
| `buy`          | 是   | 物品堆疊 | 無   | 村民收取的物品，按物品堆疊的寫法書寫（見下文）。沒有收購或出售物品的交易會被略過 |
| `buySecondary` | 否   | 物品堆疊 | 無   | 村民在 `buy` 之外收取的第二件物品，寫法相同                                      |
| `sell`         | 是   | 物品堆疊 | 無   | 村民給出的物品，按物品堆疊的寫法書寫（見下文）                                   |
| `maxUses`      | 否   | 整數     | `12` | 鎖定之前可以使用的次數                                                           |
| `xp`           | 否   | 整數     | `2`  | 每次交易村民獲得的、用於升級的經驗值                                             |

檔案也可以清空交易，可以附帶也可以不附帶 `trades` 清單。

```json
{
  "clear": [
    { "profession": "minecraft:farmer", "career": "shepherd", "level": 1 },
    { "profession": "minecraft:cleric" }
  ],
  "trades": []
}
```

| 鍵                   | 必填 | 值         | 預設 | 作用                                                                   |
| -------------------- | ---- | ---------- | ---- | ---------------------------------------------------------------------- |
| `clear`              | 否   | 清單       | 無   | 要清空交易清單的職業                                                   |
| `clear[].profession` | 是   | 職業名稱   |      | 要清空哪個職業的交易。原版 1.12.2 名稱連同它的 `career` 也會被讀取     |
| `clear[].career`     | 否   | 文字       | 全部 | 清空該職業中的哪個 1.12.2 職業分支                                     |
| `clear[].level`      | 否   | 整數       | 全部 | 要清空的交易等級，`1` 到 `5`。超出範圍的等級會記入日誌，該項目會被略過 |
| `clear[].requires`   | 否   | 文字清單   | 無   | 與交易相同的門檻：只有當所列的每個模組或資源包都存在時，該項目才生效   |
| `clear[].sells`      | 否   | 物品選擇器 | 無   | 只移除結果物品相符的交易；其餘保留                                     |
| `clear[].buys`       | 否   | 物品選擇器 | 無   | 只移除任一價格欄位中有相符物品的交易；其餘保留                         |

`sells` 與 `buys` 接受一個名稱或名稱清單：`mod:item`、代表整個模組的 `mod:*`，以及 `@tab:Label`。物品標籤（`#tag`）在這裡不會比對到任何東西，因為建立交易時標籤尚未載入，該條目會記錄一則警告。兩者同時給定時，交易必須同時符合兩者才會被移除。使用 `sells` 或 `buys` 的清除會讀取原版與模組附帶的交易檔，移除相符的交易並保留其餘；其他資料包加入這些清單的交易不會被讀取。比對不到任何物品的選擇器會記錄一行，寫明檔案與選擇器，且該條目不移除任何東西。

清空會移除原版與模組在其自身資料中為每個職業、每個等級提供的交易清單，之後再加上你資源包中的交易。世界 datapacks 資料夾中加入交易的資料包仍會照常加入交易。沒有職業分支的 1.12.2 式職業涵蓋其職業分支所轉化成的所有職業，因此 `minecraft:farmer` 會清空 farmer、fisherman、shepherd 與 fletcher。已有交易的村民會保留它們。清空 1 級卻不加入任何內容，會留下一位無法交易的村民。

物品堆疊由 `item` 加上 `min`（`1`）和 `max`（預設為 `min`）構成，因此固定價格只需寫 `min`。

交易也可以取決於開啟視窗的玩家。不符合條件的玩家看不到該交易，其他玩家不受影響。多個條件必須同時成立，而且每次開啟視窗時都會檢查。

```json
{
  "trades": [
    {
      "profession": "minecraft:farmer",
      "level": 1,
      "advancement": "mypack:ready",
      "team": "red",
      "objective": "rep",
      "scoreAtLeast": 5,
      "priceScale": { "objective": "rep", "perPoint": -0.1, "min": 0.5, "max": 2.0 },
      "buy": { "item": "minecraft:clay_ball", "min": 10 },
      "sell": { "item": "minecraft:emerald" }
    }
  ]
}
```

| 鍵                          | 必填 | 值                 | 預設值   | 作用                                                                                                                                                                                               |
| --------------------------- | ---- | ------------------ | -------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `advancement`               | 否   | `namespace:path`   | 無       | 只有獲得此進度的玩家能看到該交易                                                                                                                                                                   |
| `notTeam`                   | 否   | 文字或清單         | 無       | 交易對這些計分板隊伍的成員隱藏                                                                                                                                                                     |
| `anyTeam`                   | 否   | 布林值             | `false`  | `true`：只有位於某個計分板隊伍中的玩家能看到該交易                                                                                                                                                 |
| `team`                      | 否   | 隊伍名稱           | 無       | 只有此計分板隊伍的成員能看到該交易                                                                                                                                                                 |
| `scoreOf`                   | 否   | `player` 或 `team` | `player` | 讀取 `objective` 的是哪一列：玩家自己的那一列，或玩家所屬隊伍的那一列                                                                                                                              |
| `objective`, `scoreAtLeast` | 否   | 文字，整數         | 無       | 只有在該目標中的分數不低於此值的玩家才能看到該交易。兩者都需要，沒有分數的玩家不符合條件                                                                                                           |
| `priceScale`                | 否   | 物件               | 無       | 將 `buy` 的數量乘以 `clamp(1 + score * perPoint, min, max)` 並四捨五入，最小為 1，最大為堆疊上限。`objective` 和 `perPoint` 必填，`min` 預設為 `0.0`，`max` 預設為 `10.0`，沒有分數的玩家按 0 計算 |

`priceScale` 只改變 `buy`，絕不改變 `buySecondary`，縮放後的價格仍會疊加遊戲本身的需求和聲望調整。遊戲透過職業和物品（`buy`、`buySecondary` 和 `sell`）把條件交易與村民的其他交易區分開，所以請為它指定該職業其他交易都沒有用過的物品。兩個資料包交易使用相同的物品時，後一個會被跳過並寫入日誌。已經生成交易的村民會保留原有交易。

---

## 流浪商人

*合成、戰利品與交易*

`<namespace>/wandering_traders/*.json`

檔名由你自訂，只讀取該資料夾，多個檔案會疊加生效。

流浪商人有兩個交易池，一般池與稀有池。檔案可以把交易加到任一池中，也可以先移除交易，做法與村民交易檔案相同。

```json
{
  "clear": [
    { "sells": "minecraft:sea_pickle" },
    { "rare": true, "buys": "minecraft:emerald" }
  ],
  "trades": [
    { "sell": { "item": "minecraft:diamond" }, "buy": { "item": "minecraft:emerald", "min": 8, "max": 12 }, "maxUses": 4, "rare": true },
    { "sell": { "item": "minecraft:bread", "min": 2 }, "buy": { "item": "minecraft:wheat", "min": 6 } }
  ]
}
```

| 鍵                      | 必填 | 值         | 預設    | 作用                                                        |
| ----------------------- | ---- | ---------- | ------- | ----------------------------------------------------------- |
| `trades`                | 否   | 清單       | 無      | 加入流浪商人的交易                                          |
| `trades[].sell`         | 是   | 物品堆疊   |         | 商人給出的物品：`item`、`min`、`max`、`nbt`，與村民交易相同 |
| `trades[].buy`          | 是   | 物品堆疊   |         | 第一個價格物品，寫法與 `sell` 相同                          |
| `trades[].buySecondary` | 否   | 物品堆疊   | 無      | 第二個價格物品，寫法與 `sell` 相同                          |
| `trades[].maxUses`      | 否   | 整數       | `12`    | 鎖定之前可以使用的次數                                      |
| `trades[].xp`           | 否   | 整數       | `2`     | 每次交易玩家獲得的經驗值                                    |
| `trades[].rare`         | 否   | 布林值     | `false` | `true`：交易加入稀有池；`false`：加入一般池                 |
| `trades[].requires`     | 否   | 模組清單   | 無      | 除非全部已載入，否則略過該交易                              |
| `clear`                 | 否   | 清單       | 無      | 移除交易的項目，可與 `trades` 並用，也可代替它              |
| `clear[].rare`          | 否   | 布林值     | 兩者    | `true`：只限稀有池；`false`：只限一般池；省略：兩者都包括   |
| `clear[].requires`      | 否   | 模組清單   | 無      | 除非全部存在，否則略過該項目                                |
| `clear[].sells`         | 否   | 物品選擇器 | 無      | 只移除結果物品相符的交易；其餘保留                          |
| `clear[].buys`          | 否   | 物品選擇器 | 無      | 只移除任一價格欄位中有相符物品的交易；其餘保留              |

一般池是商人的常見與購買交易組，稀有池則是其不常見的交易組。清除會移除原版與模組在各自資料中附帶的交易，資源包的交易則在其後加入。`sells` 與 `buys` 接受一個名稱或名稱清單，與村民清除相同：物品標籤（`#tag`）在這裡不會比對到任何東西並會記錄一則警告，比對不到任何物品的選擇器會記錄一行，且該條目不移除任何東西。其他資料包加入流浪商人清單的交易，不會被 `sells` 與 `buys` 讀取。村民條件如 `advancement` 或 `team` 不適用於流浪商人。遊戲無法從空的池中挑出稀有交易，因此若清除會讓稀有池變空，而又沒有加入稀有交易，則稀有交易會保留，並有一行錯誤指出相關檔案。一般池可以留空。

---

## 戰利品注入

*合成、戰利品與交易*

`data/<namespace>/loot_injections/*.json`

這個資料夾中的檔案會為既有的戰利品表加入池，無論是原版或模組的表，且不會像 `loot_table/` 中的檔案那樣取代整張表。檔名由你自己決定，只讀取資料夾，多個檔案會疊加。注入的池會在 [戰利品移除](#戰利品移除) 執行之後加入，因此移除永遠不會把它拿掉。

```json
{
  "target": ["minecraft:chests/simple_dungeon", "@mymod", "/minecraft:chests/village/.*/"],
  "targetType": "chest",
  "where": { "dimensions": ["overworld"] },
  "pools": [
    {
      "name": "mypack_extra",
      "rolls": 1,
      "entries": [
        { "type": "item", "name": "mypack:turnip", "weight": 3 }
      ]
    }
  ]
}
```

| 鍵           | 必填                      | 值               | 預設 | 作用                                                                                                                                                                                                                                                                                                                                  |
| ------------ | ------------------------- | ---------------- | ---- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`   | 否                        | 字串清單         | 無   | 必須存在的模組 ID、資源包命名空間或 `config:` 選項，與任何定義相同。                                                                                                                                                                                                                                                                  |
| `target`     | 是，除非給了 `targetType` | 字串或字串清單   | 無   | 此檔案要加入的戰利品表。每個詞可為一個表 ID（只寫名稱時會補上 `minecraft:`）、`@namespace` 代表該命名空間的每張表，或 `/regex/`，必須比對整個 `namespace:path`。                                                                                                                                                                      |
| `targetType` | 是，除非給了 `target`     | 字串             | 無   | 依種類縮小範圍：`chest`（`chests/`）、`block`（`blocks/`）、`entity`（`entities/`）、`fishing`（`gameplay/fishing`）、`gift`（`gameplay/hero_of_the_village/` 與 `gameplay/cat_morning_gift`）、`barter`（`gameplay/piglin_bartering`）或 `archaeology`（`archaeology/`）。同時給了 `target` 時，兩者都必須符合。其他值會忽略此檔案。 |
| `pools`      | 是                        | 戰利品池物件清單 | 無   | 一般的戰利品表池，寫法與 `loot_table/` 中的檔案相同。每個池都會加入此檔案所指的每張表。請替每個注入的池指定自己的 `name`，因為名稱已存在於表中的池會被記錄並略過。                                                                                                                                                                    |
| `where`      | 否                        | 物件             | 無   | `dimensions`、`environments`、`seasons`、`biomes` 與 `structures`。會作為條件加到此檔案的每個池上，使池只在該處擲出。省略則表示所有地方皆適用。                                                                                                                                                                                       |

- 在 `data` 設定類別中將 `lootInjections` 設為 `false` 即可關閉此資料夾。戰利品表屬於伺服器資料，因此只需要伺服器即可。
- `target` 與 `targetType` 鍵在 [戰利品移除](#戰利品移除) 中的運作方式相同。

## 戰利品移除

*合成、戰利品與交易*

`data/<namespace>/loot_removals/*.json`

此資料夾中的檔案會編輯既有的戰利品表，無論是原版或模組的表：它會移除條目、改變其權重、數量或物品、調整某個池，或清空整張表，而不像 `loot_tables/` 中的檔案那樣取代整張表。一個檔案可以用 `target` 與 `targetType` 指定多張表（與 [戰利品注入](#戰利品注入) 的鍵相同），同一張表的多個檔案都會生效。

```json
{
  "target": "minecraft:chests/simple_dungeon",
  "entries": [
    { "pool": "main", "entry": "minecraft:saddle" },
    { "pool": "main", "item": "minecraft:golden_apple", "set": { "weight": 1, "quality": 0, "count": { "min": 1, "max": 2 } } }
  ],
  "items": [
    "minecraft:golden_apple",
    { "id": "minecraft:diamond_sword", "enchanted": true, "not": { "component": { "minecraft:custom_name": "Keepsake" } } }
  ],
  "pools": [
    { "pool": "main", "rolls": { "min": 1, "max": 3 }, "bonusRolls": 0, "conditions": [], "functions": [] }
  ],
  "replace": { "minecraft:saddle": "minecraft:lead" }
}
```

```json
{ "targetType": "entity", "target": "@nyx", "clear": true }
```

| 鍵           | 類型                                                   | 含義                                                                                                                                                                               |
| ------------ | ------------------------------------------------------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`   | 字串清單                                               | 必須存在的模組 ID、資源包命名空間或 `config:` 選項，與任何定義相同。                                                                                                               |
| `target`     | 字串或字串清單                                         | 此檔案要編輯的戰利品表：表 ID（只寫名稱時會補上 `minecraft:`）、`@namespace` 代表該命名空間的每張表，或與整個 `namespace:path` 比對的 `/regex/`。除非給了 `targetType`，否則必填。 |
| `targetType` | 字串                                                   | `chest`、`block`、`entity`、`fishing`、`gift`、`barter` 或 `archaeology`：只限該種類的表。同時給了 `target` 時，兩者都必須符合。其他值會忽略此檔案。                               |
| `clear`      | 布林值，預設 `false`                                   | `true`：移除每個池。表保持空白，其他鍵都會被忽略。`false`：池依寫法保留。                                                                                                          |
| `entries`    | `{pool, entry}` 或 `{pool, item 或 entry, set}` 的陣列 | `{pool, entry}` 會移除名為 `pool` 的池中名為 `entry` 的條目。帶 `set` 的物件則改為編輯條目，見下文。                                                                               |
| `items`      | 物品 ID 或物件的陣列                                   | 移除所有池中該物品的每個條目。物件會更細緻地測試物品，見下文。                                                                                                                     |
| `pools`      | 物件陣列                                               | 原地修改池，見下文。                                                                                                                                                               |
| `replace`    | 物件，物品 ID 對物品 ID                                | 第一種物品在最上層的每個物品條目，改為給出第二種物品。權重、品質與條件保持不變，數量與函式也保持不變，但舊物品的元件不會帶過去。                                                   |

`items` 物件可用以下的鍵，測試不到任何一個鍵的條目會被忽略：

| 鍵                     | 值                 | 測試內容                                                                                          |
| ---------------------- | ------------------ | ------------------------------------------------------------------------------------------------- |
| `id`                   | 物品 ID            | 物品是此物品                                                                                      |
| `enchanted`、`damaged` | 布林值             | 堆疊是否已附魔或受損（或不是）                                                                    |
| `component`            | 元件 id 對值的物件 | 物品堆會以完全相同的值攜帶這些資料元件。`nbt` 會被拒絕，並出現一則指出應改用 `component` 的錯誤。 |
| `allOf`、`anyOf`       | 非空的物品形式清單 | 全部或至少一項符合。形式是物品 ID，或帶有這些鍵的物件。                                           |
| `not`                  | 一種物品形式       | 該形式不符合。                                                                                    |

`entries` 物件帶 `set` 時會改變找到的條目，而不移除任何東西。它需要恰好一個 `item`（該物品的每個物品條目）或 `entry`（名為此的條目），`pool` 可省略，省略則為每個池：

| 鍵（在 `set` 內） | 值                        | 作用                                                                          |
| ----------------- | ------------------------- | ----------------------------------------------------------------------------- |
| `weight`          | 整數，0 至 1000000        | 條目的權重                                                                    |
| `quality`         | 整數，-1000000 至 1000000 | 條目的品質                                                                    |
| `count`           | 數字或 `{min, max}`       | 在條目自身函式之後加上一個 `set_count` 函式。非物品條目會忽略它，並出現警告。 |

`pools` 物件需要 `pool` 與其他鍵中至少一個：

| 鍵           | 值                  | 作用                                                         |
| ------------ | ------------------- | ------------------------------------------------------------ |
| `pool`       | 池名稱              | 要修改的池，查找方式與 `entries` 相同。                      |
| `rolls`      | 數字或 `{min, max}` | 取代池的擲出次數。                                           |
| `bonusRolls` | 數字或 `{min, max}` | 取代池的額外擲出次數。                                       |
| `conditions` | 戰利品條件清單      | 取代池的每個條件，因此 `[]` 會使其沒有任何條件。             |
| `functions`  | 戰利品函式清單      | 加在池中每個物品條目的函式之後，因此會排在池自身函式的後面。 |

- `pool` 先比對池的名稱。若沒有池使用該名稱，則 `main` 指第一個池，`pool<N>` 指索引為 N 的池（從 0 開始計數）。
- 條目沒有名稱，因此 `entry` 比對條目所給出的內容：物品 ID、標籤 ID 或戰利品表 ID。1.12.2 的資源包若用自訂 `entryName` 指定條目，則必須改用物品 ID。
- `items` 會忽略條目的函式，因此無論數量、傷害或元件為何，都會移除該條目。會給出該物品的 `tag` 條目會保留，所以請在 `entry` 中寫出該標籤。
- 同一個檔案中的順序為：先移除 `entries`，接著是 `items`、`replace`，再來是帶 `set` 的 `entries`，最後是 `pools`。
- 失去所有子項的 `alternatives`、`group` 或 `sequence` 條目也會被移除。
- 移除會在 `loot_injections` 之前執行，因此被注入的池永遠不會被移除。RDPL 之後再向表中加入內容的模組會保留它所加入的部分。
- 沒有比對到任何池、條目或物品時，會在 `rdpl.log` 中給出警告，因此移除某個模組後資源包仍能正常運作。
- 設定中的 `lootRemovals` 設為 `false` 即可關閉此功能。戰利品表屬於伺服器端資料，只需伺服器即可。
- 戰利品表對生物裝備的掉落沒有影響。若要阻止生物掉落它穿戴或持有的裝備，請使用[生物掉落](#生物掉落)。

## 生物掉落

*合成、戰利品與交易*

`<namespace>/mob_drops/*.json`

此資料夾中的檔案會改變具名生物死亡時的掉落。它會從掉落物中移除物品，無論這些物品來自戰利品表，還是來自生物穿戴和手持的裝備；也可以依擊殺者手持的物品或致死傷害的類型新增物品堆。它適用於任何生物，包括原版生物和其他模組的生物，這是實體變體的 `dropChance` 做不到的。多個檔案會疊加生效。先執行所有移除，然後依檔案順序執行每次新增，因此 `unlessDropped` 檢查能看到其前面的新增。

```json
{
  "entities": ["minecraft:wither_skeleton"],
  "strip": ["minecraft:stone_sword", "minecraft:bow"],
  "stripTagged": false,
  "adds": [
    { "item": "minecraft:wither_skeleton_skull", "killerHolds": ["mypack:blade"], "damageTypes": ["fireworks"], "unlessDropped": ["minecraft:wither_skeleton_skull"] },
    { "item": "mypack:fragment", "count": { "min": 1, "max": 2 }, "chance": 0.5, "unlessDropped": ["minecraft:wither_skeleton_skull"] }
  ]
}
```

檔案可以把一種掉落物換成另一種，新增項目也可以依賴已有的掉落物、給出經驗值，或要求擊殺者的幸運值：

```json
{
  "entities": ["minecraft:skeleton"],
  "replace": { "minecraft:bone": "mypack:old_bone", "minecraft:arrow": "mypack:flint_arrow" },
  "adds": [
    { "item": "mypack:marrow", "ifDropped": ["mypack:old_bone"], "luckAtLeast": 1 },
    { "experience": "3-6", "playerOnly": true, "luckAtMost": 0 }
  ]
}
```

生物掉落檔可以用 `when` 腳本判斷生物，而新增項目也能以引數執行自己的腳本：

```json
{
  "entities": ["minecraft:zombie"],
  "when": { "dimensions": ["overworld"], "scriptFile": "scripts/night_only.js" },
  "adds": [
    { "item": "mypack:coin", "count": 1, "scriptFile": "scripts/coin.js", "args": { "value": 5 }, "include": ["scripts/common.js"] }
  ]
}
```

| 鍵                                                                                                             | 必填 | 值                               | 預設值  | 作用                                                                                                                                                                                                  |
| -------------------------------------------------------------------------------------------------------------- | ---- | -------------------------------- | ------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `entities`                                                                                                     | 是   | 實體 ID 或種類列表               |         | 該檔案適用的生物，依註冊表 ID 或種類比對（`#monster`、`#creature`、`#ambient`、`#water_creature`）                                                                                                    |
| `strip`                                                                                                        | 否   | 物品 ID 或 `#標籤` 列表          | 無      | 從這些生物的掉落物中移除                                                                                                                                                                              |
| `stripTagged`                                                                                                  | 否   | 布林值                           | `false` | `true`：帶有除傷害外其他元件（附魔、命名）的物品堆會從這些生物的掉落物中移除。`false`：這類物品堆會保留                                                                                               |
| `except`                                                                                                       | 否   | 實體名稱、種類、團隊或標籤的清單 | 無      | 即使 `entities` 包含也不受此檔案影響的生物，寫法與 `entities` 相同                                                                                                                                    |
| `requires`                                                                                                     | 否   | 字串清單                         | 無      | 必須存在的模組 ID、資料包命名空間或 `config:` 選項，與任何定義相同                                                                                                                                    |
| `includeVariants`                                                                                              | 否   | 布林值                           | `false` | `true`：實體變種也視為其所依據的實體，因此 `minecraft:zombie` 的變種會套用殭屍的規則。`false`：只計算完全相同的 ID                                                                                    |
| `replace`                                                                                                      | 否   | 物件，物品 ID 對物品 ID          | 無      | 第一種物品的每個掉落物都會變成第二種物品，保留數量並採用新物品的預設元件。會在 `strip` 之後、`adds` 之前執行。只含 `replace` 的檔案也有效。                                                           |
| `when`                                                                                                         | 否   | 物件                             | 無      | 依生物所在位置判斷：與 `where` 相同的世界鍵，另加 `script`，它會以 `entity` 看見生物。需要玩家條件的鍵，如 `advancement` 或身分，不會檢查生物。未通過的生物會被此檔案略過                             |
| `ranks`                                                                                                        | 否   | 階級名稱清單                     | 任何    | 此檔案只適用於這些[階級](05-creatures-and-hazards.md#生物等級)之一的生物。省略則適用於所有生物，無論是否有階級                                                                                        |
| `where`                                                                                                        | 否   | 物件                             | 無      | `dimensions`、`environments`、`seasons`、`biomes` 與 `structures`，於生物處檢查。省略則表示所有地方皆適用。在 add 中同樣可用                                                                          |
| `adds`                                                                                                         | 否   | 物件列表                         | 無      | 新增到掉落物中的物品堆                                                                                                                                                                                |
| `adds[].item`                                                                                                  | 是   | 物品 ID                          |         | 要新增的物品                                                                                                                                                                                          |
| `adds[].count`                                                                                                 | 否   | 整數，或 `{min, max}`            | `1`     | 物品堆的數量                                                                                                                                                                                          |
| `adds[].chance`                                                                                                | 否   | 0 到 1 之間的數                  | `1.0`   | 每次擊殺擲一次                                                                                                                                                                                        |
| `adds[].killerHolds`                                                                                           | 否   | 物品 ID 或 `#標籤` 列表          | 無      | 擊殺者主手持有其中之一                                                                                                                                                                                |
| `adds[].damageTypes`                                                                                           | 否   | 傷害類型 ID 列表                 | 無      | 致死傷害屬於其中之一。不帶命名空間的名稱視為 `minecraft:`，因此 `fireworks` 是煙火傷害，模組的傷害類型也能比對                                                                                        |
| `adds[].requireAll`                                                                                            | 否   | 布林值                           | `false` | `true`：給出的每一項都必須滿足。`false`：`killerHolds` 或 `damageTypes` 滿足其一即可。兩者都未給出時，該新增始終生效                                                                                  |
| `adds[].unlessDropped`                                                                                         | 否   | 物品 ID 或 `#標籤` 列表          | 無      | 若掉落物（包括之前的新增）中已有其中之一，則跳過此新增                                                                                                                                                |
| `adds[].killerWears`                                                                                           | 否   | 物品 ID 或 `#標籤` 列表          | 無      | 擊殺者（玩家）在盔甲欄或 Curios 欄穿戴其中之一。與 `killerHolds` 合併計算：兩者都必須成立                                                                                                             |
| `adds[].advancement`                                                                                           | 否   | `namespace:path`                 | 無      | 只有玩家擊殺該生物且擁有此進度時，此新增項目才會生效                                                                                                                                                  |
| `adds[].team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf`, `dietAtLeast`, `dietCount` | 否   | 與配方鎖定相同                   | 無      | 擊殺玩家所需的狀態，依配方鎖定的方式檢查。非玩家的擊殺永遠不會符合此條件                                                                                                                              |
| `adds[].ifDropped`                                                                                             | 否   | 物品 ID 清單                     | 無      | 只有掉落物（包括之前的新增）中至少有其中之一時，此新增項目才會生效                                                                                                                                    |
| `adds[].experience`                                                                                            | 否   | 數字或 `low-high`                | 無      | 加入條目適用時，在生物位置生成的經驗球，於範圍內平均擲出，且經驗球可能被拆分。沒有 `item` 時，此加入項只給予經驗。`chance`、擊殺條件與 `runs` 的套用方式與物品相同。`count` 與 `looting` 只影響物品。 |
| `adds[].luckAtLeast`、`luckAtMost`                                                                             | 否   | 浮點數                           | 無      | 擊殺的玩家的幸運屬性必須至少或至多為此值。非玩家的擊殺永遠不會符合                                                                                                                                    |
| `adds[].runs`                                                                                                  | 否   | 函式 ID                          | 無      | 每次此新增項目生效時執行的函式；以擊殺的玩家身分執行，若沒有玩家擊殺，則於生物處執行                                                                                                                  |
| `adds[].script`                                                                                                | 否   | 文字                             | 無      | 以行內腳本文字取代 `adds[].scriptFile`，兩者不可並存。它會看到 `entity`（生物），並與 `drops` 並列。回傳 `"cancel"` 會清除生物的掉落物                                                                |
| `adds[].scriptFile`                                                                                            | 否   | `scripts/<name>.js`              | 無      | 與 `adds[].script` 相同方式執行的腳本檔，取代它                                                                                                                                                       |
| `adds[].args`                                                                                                  | 否   | 物件                             | 無      | 腳本以 `args` 讀取的值。不是物件的值會記錄於日誌並忽略                                                                                                                                                |
| `adds[].include`                                                                                               | 否   | `scripts/<name>.js` 或其清單     | 無      | 會先執行的腳本檔，與腳本位於同一作用域                                                                                                                                                                |
| `adds[].looting`                                                                                               | 否   | 整數                             | `0`     | 擊殺者武器上每一級搶奪所額外新增的物品數                                                                                                                                                              |
| `adds[].playerOnly`                                                                                            | 否   | 布林值                           | `false` | `true`：只有玩家擊殺生物時此新增項目才會生效，因此 `/kill`、火焰或其他生物的擊殺不會新增任何東西                                                                                                      |

只有玩家擊殺生物，或物品的掉落機率大於 1 時，生物才會掉落穿戴和手持的裝備，因此移除裝備只在這種擊殺中可見。在 `data` 設定類別中將 `mobDrops` 設為 `false`，即可關閉此資料夾。掉落物屬於伺服器端資料，只需伺服器即可。

檔案也可以帶有自己的 `script` 或 `scriptFile`，會在移除與新增之後執行。其中回傳 `"cancel"` 的腳本會清除該生物的所有掉落物。完整的腳本規範請見[任何定義中的腳本](09-control-1.md#任何定義中的腳本)。

## 發射器行為

*合成、戰利品與交易*

`<namespace>/dispenser_behaviors/*.json`

檔案的路徑只在記錄中標示它，其他地方不會讀取，所以多個檔案會疊加生效。

決定發射器如何處理物品。檔案包含一個物件或物件清單，每個物件對應一個物品。

```json
[
  { "item": "mypack:bomb", "action": "shoot", "entity": "mypack:bomb", "speed": 1.4, "inaccuracy": 2.0 },
  { "item": "mypack:sapling_pod", "action": "place", "block": "minecraft:oak_sapling" },
  { "item": "mypack:dust", "action": "none", "requires": ["mypack"] }
]
```

| 鍵           | 類型    | 預設值         | 作用                                                                                                                  |
| ------------ | ------- | -------------- | --------------------------------------------------------------------------------------------------------------------- |
| `item`       | 物品 ID | 無             | 發射器處理的物品，寫成 `命名空間:名稱`。找不到的物品會記錄一行（包含檔案名稱與 ID），並略過該項。                     |
| `action`     | 文字    | 無             | 以下動作之一。無法辨識的動作會記錄一行（包含檔案名稱），並略過該項。                                                  |
| `block`      | 方塊 ID | 物品自己的方塊 | 僅限 `place`。放在發射器前方的方塊，寫成 `命名空間:名稱`，需要時加上 `[property=value,...]`。找不到的方塊會略過該項。 |
| `entity`     | 實體 ID | 無             | 僅限 `shoot`，必填。在發射器前方生成的實體。找不到的 ID，或未設定，會略過該項。                                       |
| `speed`      | 數字    | `1.1`          | 僅限 `shoot`。實體離開發射器的速度。                                                                                  |
| `inaccuracy` | 數字    | `6.0`          | 僅限 `shoot`。射出的實體可以偏離正前方的程度。`0` 會直線飛行。                                                        |
| `requires`   | 清單    | 無             | 必須存在的模組 ID、資源包命名空間或 `config:` 選項，與其他地方相同。                                                  |

| 動作    | 發射器的行為                                                                                                 |
| ------- | ------------------------------------------------------------------------------------------------------------ |
| `drop`  | 吐出一個物品，與原版對沒有行為的物品相同。                                                                   |
| `place` | 若前方的位置可以被取代（例如空氣），就在那裡放置方塊，並消耗一個物品。否則掉落該物品。                       |
| `shoot` | 在前方生成實體，沿發射器面向的方向移動，並消耗一個物品。                                                     |
| `fluid` | 在前方放置物品所含的流體，如同裝滿的桶，並將空容器留在格子中。若沒有流體，或沒有可取代的位置，則掉落該物品。 |
| `none`  | 不做任何事，並保留該堆物品。發射器會播放失敗的點擊聲。                                                       |

此項會取代物品原有的任何行為，包括資源包物品自己的行為。每次重新載入都會先還原遊戲原本的行為，所以拿掉檔案後就會恢復。載入時會記錄 `Loaded N dispenser behavior(s)`。

## 世界中的物品轉換

*合成、戰利品與交易*

`<namespace>/item_in_fluid/*.json`、`<namespace>/burn_conversions/*.json`

檔案的路徑只在記錄中標示它，其他地方不會讀取，所以多個檔案會疊加生效。

掉落的物品會在流體中停留一段時間後轉換，或在著火的瞬間轉換成另一個物品。每個檔案包含一個轉換。

`item_in_fluid` 檔案：

```json
{ "item": "minecraft:sand", "fluid": "water", "becomes": { "item": "minecraft:clay_ball", "count": 2 }, "ticks": 40 }
```

`burn_conversions` 檔案：

```json
{ "item": "minecraft:oak_log", "becomes": { "item": "minecraft:charcoal" }, "requires": ["mypack"] }
```

| 鍵         | 類型     | 預設值 | 作用                                                                                                                                                                     |
| ---------- | -------- | ------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `item`     | 物品 ID  | 無     | 會轉換的掉落物品，寫成 `命名空間:名稱`。找不到的物品會記錄一行（包含檔案名稱與 ID），並略過該檔案。                                                                      |
| `fluid`    | 流體名稱 | 無     | 僅限 `item_in_fluid`，必填。物品必須泡在其中的流體：`water`、`lava`、其他模組的流體名稱，或其方塊的 ID。靜止與流動的流體都算。與任何可放置流體都不符的名稱會略過該檔案。 |
| `ticks`    | 數字     | `20`   | 僅限 `item_in_fluid`。物品必須停留在流體中的遊戲刻數（每秒 20 刻）。離開流體後計數會重新開始。                                                                           |
| `becomes`  | 物件     | 無     | 必填。物品轉換成的結果，使用以下的鍵。                                                                                                                                   |
| `requires` | 清單     | 無     | 必須存在的模組 ID、資源包命名空間或 `config:` 選項，與其他地方相同。                                                                                                     |

| `becomes` 的鍵 | 類型    | 預設值 | 作用                                              |
| -------------- | ------- | ------ | ------------------------------------------------- |
| `item`         | 物品 id | 無     | 結果，寫作 `namespace:name`，需要時後面再接元件。 |
| `count`        | 數字    | `1`    | 每個輸入物品產生的結果數量。                      |

掉落堆中的每個物品都會轉換：16 個沙子、`count` 為 2，會得到 32 個黏土球。結果物品佔據原掉落物的位置，放不進一組的部分會以更多組的形式掉落在旁邊。當兩個檔案在同一流體中轉換同一物品時，先讀到的那個生效。

燃燒轉換會在任何火焰傷害下發生：熔岩、火焰方塊，或燃燒中的流體，或已經著火的物品。結果不會燒毀，它會在熔岩或火中無損地待著，直到被撿起或消失；即使存檔後重新載入，它仍不會受火傷害。能抵抗火焰傷害的物品（例如下界合金裝備）永遠不會進行燃燒轉換，因為熔岩與火焰方塊都不會傷害它。

熔岩會在幾個 tick 內摧毀物品，因此針對 `lava` 的 `item_in_fluid` 檔案需要 `ticks` 為 1、輸入能抵抗火焰傷害，或者改用燃燒轉換。

物品在流體中停留的時間會隨物品一起儲存。兩個資料夾在每次重新載入時都會再讀取一次。載入時，每個有內容的資料夾都會記錄一行：`Loaded N item in fluid conversion(s)` 與 `Loaded N burn conversion(s)`。

## 爆炸轉換

*合成、戰利品與交易*

`<namespace>/explosion_conversions/*.json`

檔案的路徑只在記錄中標示它，其他地方不會讀取，所以多個檔案會疊加生效。

爆炸波及到方塊或掉落物時，會將其轉換成另一個。檔案包含一個物件或物件清單，每個物件都有 `block` 或 `item` 其中之一。

```json
[
  { "block": "minecraft:stone", "becomes": "minecraft:cobblestone" },
  { "block": { "block": "minecraft:oak_log", "properties": { "axis": "x" } }, "becomes": "minecraft:stripped_oak_log[axis=x]" },
  { "item": "minecraft:raw_iron", "becomes": { "item": "minecraft:iron_ingot", "count": 2 }, "requires": ["mypack"] }
]
```

| 鍵         | 類型                                         | 預設值 | 作用                                                                                                                                                      |
| ---------- | -------------------------------------------- | ------ | --------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `block`    | 方塊 ID，或帶 `block` 與 `properties` 的物件 | 無     | 爆炸原本會炸毀的方塊。ID 涵蓋該方塊的所有狀態；帶 `properties` 的物件只涵蓋具有那些值的狀態。未知方塊會記錄一行並略過該項。`block` 與 `item` 只能二選一。 |
| `item`     | 物品 ID                                      | 無     | 爆炸波及到的掉落物品，寫成 `命名空間:名稱`。未知物品會記錄一行並略過該項。                                                                                |
| `becomes`  | 方塊 ID／物件                                | 無     | 必填。對 `block` 而言，是留在原位的方塊，寫成 `命名空間:名稱`，需要時加上 `[property=value,...]`。對 `item` 而言，是下方鍵的物件。                        |
| `requires` | 清單                                         | 無     | 必須存在的模組 ID、資源包命名空間或 `config:` 選項，與其他地方相同。                                                                                      |

| `becomes` 的鍵 | 類型    | 預設值 | 作用                                              |
| -------------- | ------- | ------ | ------------------------------------------------- |
| `item`         | 物品 id | 無     | 結果，寫作 `namespace:name`，需要時後面再接元件。 |
| `count`        | 數字    | `1`    | 每個輸入物品產生的結果數量。                      |

被轉換的方塊不會被破壞，也不掉落任何東西：它會直接在原位變成新方塊。帶 `properties` 的規則優先於整種方塊的規則；若兩個項目指定同一方塊或狀態，最後讀到的那個生效。被轉換的物品佔據掉落物的位置，爆炸不會傷害它。堆中的每個物品都會轉換，放不進一組的部分會以更多組的形式掉落在旁邊。當兩個項目指定同一物品時，先讀到的那個生效。只有伺服器上的爆炸會轉換。每次重新載入都會從沒有規則開始，所以拿掉檔案後轉換就會停止。載入時會記錄 `Loaded N explosion conversion(s)`。

[目錄](../../HOWTO.md#繁體中文) · [← 上一頁](03-blocks-and-items-2.md) · [下一頁 →](05-creatures-and-hazards.md)
