[目錄](../../HOWTO.md#繁體中文) · [← 上一頁](03-blocks-and-items-2.md) · [下一頁 →](05-creatures-and-hazards-1.md)

# 合成、戰利品與交易

## 停用的方塊與物品

*合成、戰利品與交易*

`<namespace>/disabled/*.json`

檔案名稱由你自行決定，只會讀取這個資料夾，多個檔案會疊加。

讓方塊和物品退出遊戲，但不取消註冊，所以世界會保留它們的 id，刪除該檔案就能讓一切恢復。原版、模組與資源包的內容一視同仁，資源包自己的方塊和物品也包括在內，被停用的方塊會連帶停用它的物品，被停用的物品也會連帶停用它的方塊。

```json
{
  "requires": ["thermalfoundation"],
  "names": ["thermalfoundation:ore", "thermalfoundation:material:128", "mekanism:salt*"],
  "namespaces": ["bigreactors"],
  "oreDict": ["oreTin"],
  "fluids": ["lava"],
  "dimensions": ["the_nether"],
  "hideOnly": false,
  "untag": ["minecraft:stick"]
}
```

| 鍵               | 必填 | 值                   | 預設    | 作用                                                                                                                                                                                                                                                                                                                                                                                 |
| ---------------- | ---- | -------------------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `names`          | 否   | 方塊與物品名稱的清單 | 無      | 要停用的內容。中繼資料作為第三部分，`"thermalfoundation:material:128"` 只停用那一個物品，`:*` 則涵蓋所有中繼資料。以 `*` 結尾的名稱會比對所有以其餘部分開頭的名稱。`"@tab:buildingBlocks"` 會比對該創造模式分頁中的每個物品，寫法是 `@tab:` 後接分頁的標籤（區分大小寫）；無法辨識的標籤會記錄一行錯誤，列出已知的標籤，且不比對任何物品                                             |
| `namespaces`     | 否   | 模組 id 的清單       | 無      | 該模組的每個方塊和物品                                                                                                                                                                                                                                                                                                                                                               |
| `oreDict`        | 否   | 礦物辭典名稱的清單   | 無      | 登錄在該名稱下的每個物品，且該名稱會被清空                                                                                                                                                                                                                                                                                                                                           |
| `hideOnly`       | 否   | `true` 或 `false`    | `false` | 設為 `true` 時，該檔案列出的內容只在 JEI 與 HEI 中隱藏，這些方塊和物品仍可合成、放置與使用                                                                                                                                                                                                                                                                                           |
| `untag`          | 否   | 方塊與物品名稱的清單 | 無      | 一次把列出的物品從所有礦物辭典名稱中移除。與被停用的不同，它們仍留在遊戲中。名稱的寫法與 `names` 相同                                                                                                                                                                                                                                                                                |
| `hideCategories` | 否   | JEI 分類 id 的清單   | 無      | 要隱藏的 JEI 配方分類，以 JEI 給該分類的 id 書寫，例如熔爐配方為 `minecraft.smelting`。列出的每個分類都會連同其配方一起從 JEI 與 HEI 中消失。無論 `hideOnly` 為何，都會從每個檔案讀取，且不影響遊戲本身。沒有任何已載入外掛註冊的 id 會記錄為錯誤，該分類照常顯示。沒有 JEI 或 HEI 時不起作用。沒有停用檔案卻要隱藏分類的資源包，會在[檢視檔](10-other-mods.md#配方檢視檔)中做這件事 |
| `fluids`         | 否   | 流體名稱的清單       | 無      | 含有這些流體的每個物品，例如裝滿的桶、儲罐物品或罐子，都會和列出的物品一樣被停用，因此無法使用、放置或撿起，流體也無法從中倒出。名稱是 1.12.2 的流體名稱，例如 `lava`；不是已註冊流體的名稱會記錄為錯誤                                                                                                                                                                              |
| `dimensions`     | 否   | 維度的清單           | 無      | 將此檔案停用的使用、放置、撿起與清掃限制在這些維度，可用 id（如 `-1`）或名稱（如 `the_nether`）指定。配方、戰利品與交易在所有地方都保持停用。沒有此項的檔案會在所有地方停用                                                                                                                                                                                                          |
| `requires`       | 否   | 模組 id 的清單       | 無      | 除非每一個模組都已載入，否則會略過該檔案。`config:` 和 `file:` 項目的作用與其他地方相同                                                                                                                                                                                                                                                                                              |

被停用的方塊或物品：

- 會從所有創造模式分頁和搜尋分頁中消失，並在 JEI 和 HEI 中隱藏
- 沒有製作它或使用它的配方：以它為產物的每個合成配方都會移除，有欄位只能放入它的合成配方也一樣，還有每個熔煉它或熔煉出它的熔爐配方。如果欄位也接受其他東西，則保留該配方，而礦物辭典欄位則會隨該名稱一併失去這個配方
- 會從每個礦物辭典名稱中移除
- 會從每一次戰利品抽取中剔除，箱子、生物和釣魚都包括在內，方塊掉落物與村民交易也一樣，掉落的該物品堆疊會消失
- 無法放置、使用、揮動或撿起，玩家嘗試時手中的堆疊會被刪除
- 無論該物品的堆疊出現在哪裡都會被刪除：玩家的物品欄和終界箱在登入時以及之後每秒刪除，玩家打開任何容器時從該容器刪除，箱子和其他物品欄則在其區塊載入時刪除，整合包的終界箱儲存則在登入時以及每次被打開或被自動化存取時刪除。清掃也涵蓋生物和實體所持有的物品，會在它們加入世界或其區塊載入時檢查：物品展示框、盔甲架與生物裝備、礦車箱子、馬和村民的物品欄，以及整合包的實體儲存，後者也會拒絕從自動化接收被停用的堆疊
- 會從已放置的世界中移除：隨著區塊載入，它的每個方塊都會變成空氣，其方塊實體也一併消失；區塊及其鄰近區塊都載入完成後會再清除一次，因此世界生成裝飾的方塊也會被清掉
- 絕不會被流體反應或硬度 `becomes` 替換放置：會放置被停用方塊的反應或替換什麼也不放，日誌會在啟動時註明

若要把已放置的方塊改換成其他東西而非直接移除，請在世界範本中為它們加上一行 `blockReplacements`，例如 `thermalfoundation:ore=minecraft:stone`，參見[取代](09-control-2.md#取代)。取代程序所替換的方塊由它負責處理。其他模組保留在自己機器內部的配方屬於該模組，不會受到影響。這些檔案只會在啟動時讀取一次，設定中的 `content.disabled` 會關閉該資料夾，這需要重新啟動。

若要清空某個礦物辭典名稱，但讓它的物品仍留在遊戲中，請改在[礦物辭典](03-blocks-and-items-2.md#礦物辭典)檔案中使用 `"-name": ["*"]`。

## 物品鎖

*合成、戰利品與交易*

`<namespace>/item_locks/*.json`

檔案名稱由你自行決定，只會讀取這個資料夾，多個檔案會疊加。在玩家取得進度之前，從該玩家的創造模式分頁、創造模式搜尋和 JEI 中隱藏物品。

```json
{
  "advancement": "mypack:deep_miner",
  "team": "miners",
  "data": { "name": "quest.stage", "atLeast": 2 },
  "worn": "mypack:miner_helmet",
  "gate": "mypack:deep_mine",
  "requires": ["thermalfoundation"],
  "names": ["minecraft:diamond_pickaxe", "thermalfoundation:material:128", "mekanism:salt*"],
  "namespaces": ["tconstruct"],
  "oreDict": ["oreTin"],
  "fluids": ["lava"],
  "recipes": true,
  "tooltip": "Reserved for the miners team"
}
```

| 鍵                                                                                                      | 必填 | 值                 | 預設    | 作用                                                                                                                                                                                                                                        |
| ------------------------------------------------------------------------------------------------------- | ---- | ------------------ | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `advancement`                                                                                           | 否   | `namespace:path`   | 無      | 玩家必須先取得的進度，之後這些物品才會對其顯示。既沒有此項也沒有下列任何條件鍵的檔案對所有人保持鎖定，指定了沒有任何整合包定義之進度的檔案也一樣；伺服器啟動時日誌會註明                                                                    |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf`, `dietAtLeast`, `dietCount` | 否   | 同配方鎖的寫法     | 無      | 玩家需具備的身分，檢查方式與配方鎖相同。設定了 `advancement` 時，玩家兩者都需要                                                                                                                                                             |
| `data`                                                                                                  | 否   | 物件或物件清單     | 無      | 玩家必須符合的同步資料檢查，寫法與生成門的 `data` 相同。每項檢查都必須成立                                                                                                                                                                  |
| `worn`                                                                                                  | 否   | 物品名稱           | 無      | 玩家必須在盔甲欄位穿著的物品，安裝 Baubles 時也可以是飾品欄位                                                                                                                                                                               |
| `gate`                                                                                                  | 否   | 閘門 id            | 無      | 玩家必須已解鎖的[閘門](06-the-world-2.md#閘門)。沒有任何定義的閘門永遠不會開啟                                                                                                                                                              |
| `names`                                                                                                 | 否   | 物品名稱的清單     | 無      | 要鎖定的內容。中繼資料作為第三部分，`"thermalfoundation:material:128"` 只鎖定那一個物品，`:*` 則涵蓋所有中繼資料。以 `*` 結尾的名稱會比對所有以其餘部分開頭的名稱。`"@tab:buildingBlocks"` 會比對該創造模式分頁中的每個物品，寫法同停用檔案 |
| `namespaces`                                                                                            | 否   | 模組 id 的清單     | 無      | 該模組的每個物品                                                                                                                                                                                                                            |
| `oreDict`                                                                                               | 否   | 礦物辭典名稱的清單 | 無      | 登錄在該名稱下的每個物品                                                                                                                                                                                                                    |
| `fluids`                                                                                                | 否   | 流體名稱的清單     | 無      | 含有這些流體的每個物品，例如裝滿的桶或儲罐物品。名稱是 1.12.2 的流體名稱，例如 `lava`                                                                                                                                                       |
| `recipes`                                                                                               | 否   | `true` 或 `false`  | `false` | `true` 也會禁止合成：產物為這些物品之一的合成配方，在該玩家的鎖關閉時會顯示空的結果格，與[配方鎖](#配方鎖)的做法相同。符合鎖條件的玩家照常合成                                                                                              |
| `tooltip`                                                                                               | 否   | 文字               | 無      | 當玩家的 `team`、`notTeam`、`anyTeam` 或分數條件不成立時，會加在上鎖物品提示框中的一行。用戶端總是知道隊伍，分數則只在計分板已傳送該目標時才知道，因此等待 `tag`、`dietAtLeast`、`data`、`worn`、`gate` 或進度的鎖不會顯示任何一行          |
| `requires`                                                                                              | 否   | 模組 id 的清單     | 無      | 除非每一個模組都已載入，否則會略過該檔案。`config:` 和 `file:` 項目的作用與其他地方相同                                                                                                                                                     |

被鎖定的物品會一直在玩家的創造模式分頁、創造模式搜尋和 JEI 中隱藏，直到該玩家取得進度並符合檔案設定的每個條件。有條件但沒有進度的檔案，條件一成立就會開啟。鎖依玩家分別生效，伺服器會告訴每個用戶端哪些鎖對該玩家已經開啟。已開啟的 JEI 清單會在下一次切換畫面時更新。鎖只改變清單所顯示的內容：使用上的限制由[配方鎖](#配方鎖)和 `anvils` 負責，而[停用的方塊與物品](#停用的方塊與物品)會讓物品對所有人退出遊戲。多個檔案會疊加，同時符合兩個檔案的物品需要兩個進度都具備。沒有選中任何物品的檔案會被略過，日誌會註明。設定中的 `content.itemLocks` 會關閉該資料夾。提示框會顯示物品在何處可見，例如玩家的物品欄；被關閉的物品仍會在創造模式分頁、搜尋和 JEI 中隱藏。

## 物品重量

*搬運與移動*

`<namespace>/weights/*.json`

檔案名稱由你自行決定，只會讀取這個資料夾，多個檔案會疊加。為物品賦予攜帶重量與負重上限，玩家的負重超過上限後，移動速度會依階段下降。沒有載入任何重量時該功能關閉，設定中的 `content.weights` 也能將其關閉。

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
    { "worn": ["mypack:strap_belt", "mypack:pack_frame:*", "#itemBelt"], "add": 25 },
    { "team": "porters", "data": { "name": "quest.stage", "atLeast": 2 }, "add": 10 }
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
  "hud": { "show": "tiers", "inventory": true, "anchor": "hotbar", "x": 0, "y": 0, "actionBar": false },
  "items": [
    { "names": ["minecraft:iron_ingot", "minecraft:gold_ingot"], "weight": 0.9 },
    { "names": ["minecraft:cobblestone", "minecraft:stone:*"], "weight": 1.5 },
    { "oreDict": ["blockIron"], "weight": 8 },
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
| `wornFactor`      | 否   | 0 或更大的數字             | `1.0`   | 盔甲與 Baubles 欄位計入的比例                                                                        |
| `creative`        | 否   | 布林值                     | `false` | 創造模式玩家是否承受負重：`true` 為承受，`false` 為不承受。旁觀者永遠不受影響                        |
| `tooltip`         | 否   | 布林值                     | `true`  | 物品提示框是否顯示重量，見下文：`true` 為顯示，`false` 為不顯示                                      |
| `hud`             | 否   | 物件                       | 見下文  | 重量條與物品欄列，見下文                                                                             |
| `items`           | 否   | 物品項目的清單             | 無      | 每個物品或分組的重量，見下文                                                                         |

`items` 是一個項目清單。每個項目都要有 `weight`（0 或更大的數字，必填；沒有它的項目會被略過，並在日誌中留下一行記錄），以及至少一種選取物品的方式：`names`（與其他地方相同的格式：`namespace:name`、`namespace:name:meta`、表示所有中繼資料的 `namespace:name:*`，以及結尾的 `*` 表示所有以其前面部分開頭的名稱；方塊的名稱依其物品計重）、`namespaces`（該模組的每個物品）或 `oreDict`（登錄在該名稱下的每個物品）。當多條規則符合同一個物品時，最具體的規則生效，順序如下：物品、方塊或覆寫檔案自身的 `weight` 鍵；帶中繼資料的 `names` 項目；`names` 項目；`oreDict`；`namespaces` 或結尾 `*` 的前綴；最後是 `default`。

`bonuses` 是一個項目清單，每個項目在其條件成立期間為上限加上 `add`。`add` 是必填的數字，可以為負。`advancement`（`namespace:path`）在玩家取得該進度後成立；`worn`（物品名稱的清單）則在其中任一物品裝備於盔甲、副手或 Baubles 欄位時成立，寫法與 `items` 下的 `names` 相同：`namespace:name:meta`、`namespace:name:*`、結尾的 `*`，以及表示礦物辭典名稱的 `#oreName`。同時設定 `advancement` 和 `worn` 的項目，只要其中一項成立即計入。`data`（同步資料檢查，寫法與生成門的 `data` 相同）以及身分鍵 `team`、`notTeam`、`anyTeam`、`tag`、`objective`、`scoreAtLeast`、`scoreOf`、`dietAtLeast` 和 `dietCount`（同配方鎖）也必須成立，且只設定這些的項目會在其成立時計入。沒有任何這些條件的項目會被略過，日誌會註明。沒有任何整合包定義的 `advancement` 會在伺服器啟動時和 refield 之後記入日誌，且該加成永遠不會生效。

`tiers` 是依 `above` 排序的階段清單，`above` 是 `limit` 的倍數（`0.75` 即 75%）。生效的是達到的最高階段，階段之間不疊加。每個階段包括：`above`（大於 0 的數字，必填）、`speed`（-1 到 0，預設 `0`，移動速度的變化，`-0.25` 即慢 25%）、`sprint`（布林值，預設 `true`，`false` 時禁止疾跑）、`jump`（布林值，預設 `true`，`false` 時禁止跳躍）、`exhaustion`（0 或更大的數字，預設 `0`，每秒額外增加的飢餓消耗）、`effects`（與食物效果相同的物件清單，玩家處於該階段期間持續生效，每 2 秒重新整理一次，粒子隱藏）、`color`（十六進位顏色，例如 `FF8800`，預設 `FFFFFF`，玩家處於該階段時重量條的顏色）、`message`（文字或語言鍵，玩家進入該階段時顯示在動作列上）。

玩家所見：`tooltip` 設為 `true` 後，物品的提示框末尾會有一行灰色文字顯示其重量；若一疊有多個，還會顯示整疊的重量。攜帶的容器會額外加一行，顯示其內容物的重量。`hud` 接受 `show`（`never`、`tiers` 或 `always`，預設 `tiers`，即到達第一個階段後才顯示重量條）和 `inventory`（布林值，預設 `true`，在物品欄視窗下方顯示一行總重與上限）。`anchor` 決定重量條的位置：`hotbar`（預設，位於快捷欄右側）、`top_left`、`top`、`top_right`、`left`、`center`、`right`、`bottom_left`、`bottom` 或 `bottom_right`。`x` 和 `y`（整數，預設 `0`）再以 GUI 像素移動它，`x` 向右、`y` 向下；不會限制範圍，因此被移出螢幕的重量條將看不見。重量條在 `limit` 乘以 `hardLimit` 時滿格（沒有 `hardLimit` 時以 `limit` 為滿格），顏色取當前階段的 `color`。開啟設定項 `vanillaClients` 時，上述內容都不會繪製。`actionBar`（布林值，預設 `false`）是原版用戶端唯一會看到的 `hud` 鍵：設為 `true` 時，每當玩家的階段改變，伺服器就會在動作列顯示一行，例如 `Steve carries 62.500 of 50.000, tier 2, speed 0.0750`，即 `/rdplserver weight` 所印出的那一行。

`hardLimit` 會拒絕讓玩家超過 `limit` 乘以 `hardLimit` 的物品。在 `pickup` 或 `both` 模式下，玩家只能撿起掉落物品堆中放得下的部分，其餘留在地上，並且動作列會提示太重了。在 `take` 或 `both` 模式下，會使玩家超過上限的點擊會被拒絕，什麼都不會移動：從箱子或其他容器中取出、合成或熔煉的產物，或者打開的隨身容器（依 `containerFactor` 比例計算，因此在 `1` 時永遠不會發生）。左鍵或 Shift 點擊依整個堆疊計重，右鍵點擊依其一半（無條件進位）計重，動作列會提示太重了。未檢查的情況：合成產物上的 Shift 點擊只計算第一次合成的重量，以及其他模組覆寫了 `canTakeStack` 卻沒有呼叫原方法的槽位，例如許多模組儲存方塊所用的 Forge `SlotItemHandler`，或 Baubles 槽位。`stackBudget` 會將每個有重量的物品的堆疊數量設為 `stackBudget` 除以其重量的結果（無條件捨去），但不會低於 `stackBudgetMin`，也不會高於物品自身的堆疊數量。擁有多個中繼資料重量的物品採用最重的那個；可損耗的物品、本來就只能堆疊為 1 的物品以及重量為 0 的物品保留其原有堆疊數量。之後 `/give` 等指令會拒絕超過新堆疊數量的數目。

計入負重的有：主物品欄與快捷欄、副手、游標上的物品堆、盔甲與 Baubles 欄位（乘以 `wornFactor`）、用 RDPL 搬運功能攜帶的方塊，以及 `countContents` 允許的隨身容器。打開的箱子、終界箱和地面上的物品不計入。`countContents` 可取 `none`（只計容器物品本身）、`rdpl`（RDPL 袋與容器物品）或 `all`（還包括其他帶有物品的隨身物品，例如界伏盒或其他模組的背包，透過物品處理器或帶有 `Items` 清單的 `BlockEntityTag` 計入，最多巢狀 3 層）。`containerFactor` 決定容器內容物計入的比例。

數值以千分之一為單位保存。總量會在拾取、丟棄、合成、熔煉、使用、放置、打開和關閉容器、登入、重生、切換維度和取得進度時更新，並且每半秒也會檢查一次。無效的數值會記錄一條指明檔案的錯誤並被忽略。管理員可以用 `/rdplserver weight [player]` 查看玩家的總重量。速度是屬性修飾符，不需要用戶端模組，因此重量在原版用戶端上也能運作。

## 熔爐配方與燃料

*合成、戰利品與交易*

`<namespace>/furnace/*.json`

檔案名稱由你自行決定，只會讀取這個資料夾，多個檔案會疊加。

新增和移除熔煉配方。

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

檔案可以帶有 `requires`，即必須存在的模組 id、包命名空間或 `config:` 選項清單；否則略過該檔案。

`add` 底下的項目：

| 鍵           | 必填 | 值       | 預設  | 作用                                                                      |
| ------------ | ---- | -------- | ----- | ------------------------------------------------------------------------- |
| `input`      | 是   | 物品名稱 | 無    | 放入什麼。以 `#` 開頭的名稱是礦物辭典名稱，會為其下的每個物品各加一個配方 |
| `output`     | 是   | 物品名稱 | 無    | 產出什麼                                                                  |
| `count`      | 否   | 整數     | `1`   | 產出多少個                                                                |
| `experience` | 否   | 數字     | `0.0` | 每次熔煉的經驗值。鐵礦石給 0.7                                            |

如果某個新增項目的輸入已經能被熔煉，該項目會被忽略，日誌會指出該輸入目前熔煉成什麼；要取代它，請在同一個檔案中移除那個配方。

`remove` 底下的項目可以是單純的物品名稱，這會移除所有產出它的配方，也可以是指明 `input`、`result` 或兩者以縮小範圍的物件。以 `#` 開頭的 `input` 是礦物辭典名稱，會移除其下每個物品的配方。兩者都沒有指明的移除項會被略過，日誌會說明這一點。

`<namespace>/fuels/*.json`

檔案名稱由你自行決定，只會讀取這個資料夾，多個檔案會疊加。

```json
{
  "fuels": [
    { "item": "mypack:ruby_coal", "burnTime": 2400 },
    { "oreDict": "gemRuby", "burnTime": 800 }
  ]
}
```

| 鍵         | 必填   | 值             | 預設 | 作用                    |
| ---------- | ------ | -------------- | ---- | ----------------------- |
| `item`     | 二擇一 | 物品名稱       | 無   | 會燃燒的物品            |
| `oreDict`  | 二擇一 | 礦物辭典名稱   | 無   | 該名稱下的一切都會燃燒  |
| `burnTime` | 是     | 整數，單位為刻 | `0`  | 煤炭是 1600，木板是 300 |

## 配方移除

*合成、戰利品與交易*

`<namespace>/recipe_removals/*.json`

檔案名稱由你決定，只會讀取資料夾，多個檔案會疊加。刪除合成配方。只要任一選擇條件符合，或在 `match` 設為 `all` 時檔案列出的每個鍵都符合，配方就會被刪除。

```json
{
  "names": ["minecraft:bow", "thermalfoundation:*"],
  "namespaces": ["tconstruct"],
  "outputs": ["minecraft:diamond_sword", "#ingotCopper"],
  "inputs": ["minecraft:string", "#plankWood"],
  "regex": ["^minecraft:.*_slab$"],
  "includeScripted": true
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

`inputs` 中的物品名稱也可以是 `@tab:` 加上創造模式分頁名稱，代表該分頁中的每個物品（`outputs` 不接受此寫法）。以下這個檔案會移除所有使用建築方塊物品的配方：

```json
{
  "inputs": ["@tab:buildingBlocks"]
}
```

| 鍵                | 必需 | 值             | 預設值  | 作用                                                                                                                                                                   |
| ----------------- | ---- | -------------- | ------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`        | 否   | 字串清單       | 無      | 必須存在的模組 id、包命名空間或 `config:` 選項，與任何定義中的寫法相同                                                                                                 |
| `includeScripted` | 否   | 布林值         | `false` | `true`：此檔案也會移除下方列出的保留配方；`false`：它們保留                                                                                                            |
| `names`           | 否   | 清單           | 無      | 要刪除的配方名稱。結尾的 `*` 符合所有以該文字開頭的名稱                                                                                                                |
| `namespaces`      | 否   | 清單           | 無      | 這些命名空間的所有配方                                                                                                                                                 |
| `outputs`         | 否   | 物品名稱清單   | 無      | 合成其中任一物品的所有配方。以 `#` 開頭的名稱為礦物辭典名，符合產出屬於該辭典的所有配方                                                                                |
| `inputs`          | 否   | 物品名稱清單   | 無      | 含有能符合其中任一物品之原料的所有配方。以 `#` 開頭的名稱為礦物辭典名                                                                                                  |
| `regex`           | 否   | 文字清單       | 無      | Java 正規表示式，符合配方名稱的任何部分（是找到符合，不是整體符合；用 `^` 和 `$` 錨定），例如 `minecraft:oak_.*`                                                       |
| `types`           | 否   | 清單           | 無      | 1.12.2 沒有配方類型，此鍵不可用。每個檔案的日誌會說明一次，該鍵會被忽略。當 `match` 設為 `all` 時，列出 `types` 的檔案不選取任何配方，日誌會說明                       |
| `paths`           | 否   | 清單           | 無      | 1.12.2 不可用，因其從配方物件讀取原料。每個檔案的日誌會說明一次，該鍵會被忽略                                                                                          |
| `groups`          | 否   | 文字清單       | 無      | 每個 `group` 字串為其中之一的配方                                                                                                                                      |
| `match`           | 否   | `any` 或 `all` | `any`   | `any`：任一列出的鍵命中時選取配方。`all`：僅當每個列出的鍵都命中時才選取；同一鍵內，其任一值即足夠。其他值會記入一行日誌，且不選取任何配方。每個檔案各自保留其 `match` |

由其他模組在本模組之後註冊的配方，以及 CraftTweaker、KubeJS 和 GroovyScript 的配方，會被保留，不會被移除，也不會被配方阻擋。設定 `includeScripted` 為 `true` 的檔案也會移除它們；配方阻擋仍會保留它們。選擇器無法讀取的配方，例如另一個模組在讀取時拋出例外的配方，會被跳過並記入一行日誌，且不會被選取。

## 配方替換

*合成、戰利品與交易*

`<namespace>/recipe_swaps/*.json`

檔案名稱由你決定，只有資料夾會被讀取，而且多個檔案可以疊加。把一種物品替換成另一種，作用於合成配方和燒煉配方，不必逐一手動修改配方。

```json
{
  "requires": ["thermalfoundation"],
  "swaps": [
    {
      "from": { "names": ["minecraft:cobblestone", "thermalfoundation:material:128"], "oreDict": ["ingotTin"] },
      "to": "minecraft:iron_ingot"
    },
    {
      "from": { "names": ["minecraft:string"] },
      "to": "thermalfoundation:material:801",
      "output": true,
      "recipes": { "names": ["minecraft:bow", "thermalfoundation:*"], "namespaces": ["tconstruct"], "regex": ["^minecraft:.*_bow$"], "inputs": ["#plankWood"] }
    }
  ]
}
```

只設定 remainder 而不設定 swaps 的檔案：

```json
{
  "recipes": { "names": ["minecraft:mushroom_stew"] },
  "remainder": [
    { "ingredient": "minecraft:potion", "returns": "minecraft:glass_bottle", "slot": 2 }
  ]
}
```

| 鍵          | 必需                                                                                   | 值                  | 預設值 | 作用                                                                                                                                                                                                                                                                                                                                                                                                |
| ----------- | -------------------------------------------------------------------------------------- | ------------------- | ------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`  | 否                                                                                     | 清單，內容為模組 id | 無     | 只有這些模組全部載入時才會讀取該檔案                                                                                                                                                                                                                                                                                                                                                                |
| `swaps`     | 是，除非檔案含有 `remainder`、`transfer`、`template`、`edit`、`script` 或 `scriptFile` | 清單                | 無     | 替換項目，依序套用                                                                                                                                                                                                                                                                                                                                                                                  |
| `transfer`  | 否                                                                                     | 物件                | 無     | 同時設定 `transfer` 與 `recipes` 物件且不設定 `swaps` 的檔案，會讓所選合成配方把格子中的資料帶到結果上，如下方「傳遞」所述                                                                                                                                                                                                                                                                          |
| `remainder` | 否                                                                                     | 清單                | 無     | 同時設定 `recipes` 物件且不設定 `swaps` 的檔案，用來指定所選合成配方在格子中留下的物品：每個項目有 `ingredient`（物品名稱或以 `#` 開頭的礦物辭典名）和 `returns` 物品，以及選填的 `slot`（從 0 起算的格子索引，與[合成規則](#合成規則)中的相同）。沒有 `slot` 時每個格子都計算。每個被消耗的 `ingredient` 都會留下 `returns`，取代它原本留下的物品。`recipes` 接受[配方移除](#配方移除)中的選擇條件 |

`swaps` 下的項目：

| 鍵         | 必需 | 值       | 預設值   | 作用                                                                                                                                                                                      |
| ---------- | ---- | -------- | -------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `from`     | 是   | 物件     | 無       | 被替換的內容：`names`（可在第三段寫中繼資料值，`:*` 符合所有中繼資料，結尾的 `*` 符合所有以該文字開頭的名稱）、`namespaces` 和 `oreDict`，其鍵與[停用的方塊與物品](#停用的方塊與物品)相同 |
| `to`       | 是   | 物品名稱 | 無       | 替換後的物品，可帶中繼資料值，例如 `thermalfoundation:material:128`。萬用字元或未知的物品會跳過該項目，日誌會說明                                                                         |
| `output`   | 否   | 布林值   | `false`  | 當 `from` 是配方的產出時，也一併替換。數量維持不變                                                                                                                                        |
| `recipes`  | 否   | 物件     | 所有配方 | 將替換限定在所選的合成配方內，鍵與 `match` 和[配方移除](#配方移除)相同。帶有 `recipes` 的項目不影響燒煉配方，因為燒煉配方沒有名稱                                                         |
| `types`    | 否   | 清單     | 無       | 1.12.2 不讀取，因為它沒有配方類型。該項目對合成與熔爐配方仍然有效，日誌會顯示 `A swap in <file> has types, which 1.12.2 does not read, ignoring it`                                       |
| `except`   | 否   | 物件     | 無       | 排除所選的配方：可用 `recipes` 的各個鍵，另有 `outputs`，即配方產物的物品名或 `#` 名稱                                                                                                    |
| `to` + NBT | 否   | 字串     | 無       | `to` 的名稱後可帶 NBT，如 `mod:sword{Tier:2}`。替換後的格子只接受帶有該 NBT 的物品，替換後的產物也帶有它。1.12.2 上不更動熔爐的輸入。在 1.21.1 和 26.x 上，每個元件必須完全一致           |
| `paths`    | 否   | 清單     | 無       | 1.12.2 不讀取。該項目對合成與熔爐配方仍然有效，日誌會顯示 `A swap in <file> has paths, which 1.12.2 does not read, ignoring it`                                                           |

只接受 `from` 物品的槽位會變成 `to`。同時接受其他物品的槽位會保留那些物品並同時接受 `to`，但會失去礦物辭典的連結，因此之後加入該名稱的物品不會在此處被取用。在創造模式分頁中隱藏的物品也會從此類槽位中移除。

在 1.12.2 上，以 `#` 開頭的 `to` 是礦物辭典名稱，替換後的格子接受該名稱下的任何物品。熔爐的輸入不變，此時 `output` 會記入日誌並忽略。1.12.2 只處理合成與熔爐配方，沒有配方類型，因此這些配方之外的內容都不會被改寫。

如果 `to` 也被自身的 `from` 比對到，它會保留：`from` 中的其他物品會被替換，只含 `to` 的欄位保持不變。當 `to` 已經會被燒煉成其他東西時，燒煉輸入不會被替換，日誌會指出該配方。

替換會在載入完成後執行，此時配方移除和配方封鎖已經選定了各自的配方，因此它們仍依替換前的產出判定配方。[停用的方塊與物品](#停用的方塊與物品)和[配方鎖](#配方鎖)看到的是替換後的配方。

原版與 Forge 的有形與無形合成配方，以及熔爐配方會被改寫。其他模組自訂類型中引用了被替換物品的配方維持不變，日誌會對該類型記錄一次並附上範例配方。日誌會彙總為：`Replaced N ingredient(s) and N result(s) in N crafting and N furnace recipe(s)`，若有剩餘則還會出現 `Left N recipe(s) of N type(s) alone`。

傳遞：讓結果保留一種原料的資料，並取得另一種原料部分資料的檔案：

```json
{
  "recipes": { "names": ["mypack:enchant_armor"] },
  "transfer": { "from": "armor", "take": ["enchantments"], "source": "book" }
}
```

| 鍵       | 必需 | 值                                              | 預設值 | 作用                                                                                                                                                                                                |
| -------- | ---- | ----------------------------------------------- | ------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `from`   | 是   | `armor`、`tool`、`weapon`、物品或 `#礦物辭典名` | 無     | 結果完整保留其資料（包括損耗值）的原料。`armor`、`tool` 與 `weapon` 依物品種類比對；物品名稱或 `#` 礦物辭典名則比對該物品                                                                           |
| `source` | 是   | `book`、物品或 `#礦物辭典名`                    | 無     | `take` 的各部分取自的原料。`book` 是附魔書，其儲存的附魔視為它的附魔                                                                                                                                |
| `take`   | 是   | 清單                                            | 無     | 取自 `source` 的部分：`enchantments` 合併到結果上，等級較高者勝出，結果無法承載或與已有附魔衝突的附魔會被略過，與鐵砧相同；`name` 設定自訂名稱；`damage` 設定損耗值；`nbt` 合併其餘的標籤，不含附魔 |

格子中第一個符合的原料會用於每一項，兩者必須是不同的格位。配方會被包裝，因此結果格的預覽、一般點擊與 shift 點擊給出的結果相同，原版用戶端也會從格位更新中看到它。日誌會彙總為：`Gave N crafting recipe(s) a transfer`。

配方改寫：`recipe_swaps` 中的檔案若含有 `template`、`edit`、`script` 之一或其中幾項，且不需要 `swaps`，就會依配方的 JSON 改寫配方。它涵蓋 `recipes` 限制與 `types` 清單所指定的配方；兩者都給出時，配方必須同時符合兩者。在 1.12.2 上，改寫只作用於來自配方檔案的合成配方：原版的配方、模組 `assets/<mod>/recipes` 中的檔案，以及整合包自己的 `recipes` 資料夾。1.12.2 的配方 JSON 格式因此是 `result.item`、`result.data` 與 `result.count`，礦物辭典格位則寫成 `{ "type": "forge:ore_dict", "ore": "ingotIron" }`。含有子類型的物品（例如染料），範本寫出的每個物品都必須帶上 `data`，例如 `"data": 0`；缺了它，改寫後的格式無法解析，該配方就會保持不動。

```json
{
  "types": ["minecraft:crafting_shaped", "minecraft:crafting_shapeless"],
  "recipes": { "namespaces": ["minecraft"], "regex": ["_planks$"] },
  "edit": [
    { "op": "multiply", "path": "result.count", "by": 2 },
    { "op": "set", "path": "group", "value": "boards" }
  ]
}
```

編輯：一個檔案，讓每個木板配方的結果數量加倍，並設定其 group。

模板：一個檔案，把每個指定的配方換成無形配方，並保留其結果數量。

```json
{
  "recipes": { "names": ["mypack:iron_rod"] },
  "template": {
    "type": "minecraft:crafting_shapeless",
    "ingredients": [{ "item": "{result.item}" }],
    "result": { "item": "mypack:rod_bundle", "count": "{result.count}" }
  }
}
```

腳本：一個檔案，讓每個指定的木棍配方產出 8 個。

```json
{
  "recipes": { "names": ["minecraft:stick"] },
  "script": "(function (text) { var recipe = JSON.parse(text); recipe.result.count = 8; return recipe; })"
}
```

| 鍵           | 必填                | 值       | 預設 | 作用                                                                                                                                                                                                                                                                                                                                                                                                                   |
| ------------ | ------------------- | -------- | ---- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`   | 否                  | 模組清單 | 無   | 只有這些模組全部載入時才會讀取該檔案                                                                                                                                                                                                                                                                                                                                                                                   |
| `recipes`    | 與 `types` 二選一   | 物件     | 無   | 挑選配方，鍵與 `match` 同 [配方移除](#配方移除)：`names`（結尾的 `*` 符合所有以該文字開頭的名稱）、`namespaces`、`regex`（一份運算式清單，對整個配方 id（例如 `minecraft:iron_ingot`）進行測試，id 中任一位置符合即算數），以及 `outputs`、`inputs`、`groups` 與 `types`。在 1.12.2 上，`inputs`、`outputs` 與 `groups` 讀取已註冊的配方，`recipes` 內的 `types` 則會被忽略。不合法的 `regex` 會記錄日誌，該檔案被略過 |
| `types`      | 與 `recipes` 二選一 | 清單     | 無   | 配方的 JSON `type` 字串，結尾可加 `*` 作為前綴，與替換項目中的 `types` 相同。沒有命名空間的寫法，如原版所用，算在配方自己的命名空間下，因此原版檔案中的 `crafting_shaped` 即 `minecraft:crafting_shaped`                                                                                                                                                                                                               |
| `template`   | 否                  | 物件     | 無   | 配方變為該物件。每個字串中的 `{path}` 會被替換為舊配方在該點分路徑上的內容，例如 `{result.item}` 或 `{ingredients.0.item}`。只含一個佔位符的字串按原樣取值，可以是數字、文字、物件或清單。較長文字中的佔位符必須對應單一值，否則該配方保持不動，日誌會說明原因。舊配方缺少的路徑會使該配方保持不動。不是物件的模板會記錄日誌並忽略。模板沒有條件時，保留配方原有的條件                                                 |
| `edit`       | 否                  | 清單     | 無   | 依序對配方做出的修改，見下文                                                                                                                                                                                                                                                                                                                                                                                           |
| `script`     | 否                  | 文字     | 無   | 修改每個符合配方的 JavaScript，見下文。不能與 `scriptFile` 同時使用                                                                                                                                                                                                                                                                                                                                                    |
| `scriptFile` | 否                  | 路徑     | 無   | 相同用途，為同一命名空間下 `scripts/` 中以 `.js` 結尾的路徑，見[腳本](09-control-1.md#腳本)                                                                                                                                                                                                                                                                                                                            |

| `edit` 鍵 | 必填                    | 值        | 預設      | 作用                                                                                                                                                                 |
| --------- | ----------------------- | --------- | --------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `op`      | 是                      | 文字      | 無        | `set` 把 `value` 放到 `path`，路徑缺失時會新增，前提是其上一層已存在。`replace` 把 `value` 放到 `path`，並且要求該路徑已存在。`multiply` 把 `path` 處的數字乘以 `by` |
| `path`    | 是                      | 點分路徑  | 無        | 配方 JSON 中的位置，例如 `cookingtime`、`result.count` 或 `ingredients.0.item`。路徑中有空的部分會記錄並略過該修改                                                   |
| `value`   | `set` 和 `replace` 必填 | 任意 JSON | 無        | 要放入的內容。缺少 `value` 會記錄並略過該修改                                                                                                                        |
| `by`      | `multiply` 必填         | 數字      | 無        | 倍數。缺少或非數字的 `by` 會記錄並略過該修改                                                                                                                         |
| `round`   | 否                      | 文字      | `nearest` | 對整數執行 `multiply` 時：`nearest`、`down` 或 `up`。正數絕不會捨入為 0，而是變為 1。寫有小數點的數字保持為小數。其他值會記錄日誌，並使用 `nearest`                  |

改寫腳本對每個符合的配方執行一次，在檔案的 `edit` 清單與 `template` 之後執行。腳本必須求值為一個函式，因此要像範例那樣用括號包起來。函式只接收配方 JSON 的文字，別無其他，回傳 JSON 文字或物件，該回傳值即成為配方。函式回傳 null 或什麼也不回傳、回傳的不是 JSON 物件、回傳的配方無法解析，或函式失敗時，配方保持腳本執行前的樣子。腳本失敗或執行超過 50 毫秒後，直到下一次重新載入前都不會再呼叫，因此該檔案的其他配方保持原樣。每個檔案在每次重新載入時，每種情況只記錄一次日誌：`The script of recipe rewrite file <file> <why> (first seen on <recipe>), keeping each such recipe as it was before the script`，其中 `<why>` 為 `failed: <message>`、`returned null`、`returned text that is not JSON`、`returned JSON that is not an object` 或 `returned a recipe that does not parse`。同時含有 `script` 與 `scriptFile` 的檔案會記錄為 `Recipe rewrite file <file> has more than one of script and scriptFile, ignoring both`；其 `edit` 清單與 `template` 仍然適用。

無法套用的修改（因 `replace` 或 `multiply` 的路徑缺失，或其值不是數字）會使該配方保持不動，日誌會說明是哪一個。改寫後無法解析的配方保持原樣，日誌寫著 `Left <recipe> alone, its rewritten form from <file> does not parse`。`op` 不是上述三者之一，或沒有 `path` 的修改會記錄日誌並略過。日誌彙總為 `Edited N recipe(s) and rewrote N recipe(s) from a template`。`recipe_swaps` 中既沒有 `swaps`、`template`、`edit`、`remainder`，也沒有 `transfer` 的檔案，會記錄為沒有 swaps 陣列。在 `recipes` 設定中把 `swaps` 設為 `false`，會同時關閉改寫與替換。不是由配方檔案產生的配方，例如模組以程式碼註冊的配方、腳本模組的配方，或原版的特殊配方（皮革護甲染色、煙火、地圖與書本複製、旗幟、盾牌圖案、藥水箭、修復、潛影盒染色），會保持原樣；若 `recipes` 限制指定了該配方，日誌會為每一個寫出 `Left <recipe> alone, no recipe file made it`。配方註冊時，改寫會先於替換與移除執行，且每個改寫檔案在啟動時只執行一次，因此不讀取 `before_swaps`。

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
  "data": { "name": "quest.stage", "atLeast": 2 },
  "worn": "mypack:miner_helmet",
  "gate": "mypack:deep_mine",
  "names": ["minecraft:diamond_pickaxe", "thermalfoundation:*"],
  "namespaces": ["tconstruct"],
  "outputs": ["minecraft:diamond_sword", "#ingotCopper"],
  "regex": ["^tconstruct:.*_pickaxe$"],
  "message": "Join the miners team to craft this",
  "tooltip": "Reserved for the miners team"
}
```

| 鍵                          | 必填 | 值                   | 預設     | 作用                                                                                                                                                                                                                                                                                                                  |
| --------------------------- | ---- | -------------------- | -------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`                  | 否   | 字串清單             | 無       | 必須存在的模組 id、包命名空間或 `config:` 選項，與任何定義中的寫法相同                                                                                                                                                                                                                                                |
| `advancement`               | 否   | `namespace:path`     | 無       | 玩家合成這些配方所需的進度。一個鎖需要它或一項身分條件（`team`，或 `objective` 加 `scoreAtLeast`）；兩者都設定時，玩家需要同時滿足。兩者都沒有的檔案會被略過，日誌會註明                                                                                                                                              |
| `names`                     | 否   | 清單                 | 無       | 要攔下的配方名稱。結尾的 `*` 會比對所有以該文字開頭的名稱，例如 `thermalfoundation:*`                                                                                                                                                                                                                                 |
| `namespaces`                | 否   | 清單                 | 無       | 這些命名空間的所有配方                                                                                                                                                                                                                                                                                                |
| `outputs`                   | 否   | 物品名稱清單         | 無       | 合成其中任一物品的所有配方。以 `#` 開頭的名稱為礦物辭典名，符合產出屬於該辭典的所有配方                                                                                                                                                                                                                               |
| `inputs`                    | 否   | 物品名稱清單         | 無       | 含有能符合其中任一物品之原料的所有配方。以 `#` 開頭的名稱為礦物辭典名                                                                                                                                                                                                                                                 |
| `groups`                    | 否   | 文字清單             | 無       | 每個 `group` 字串為其中之一的配方                                                                                                                                                                                                                                                                                     |
| `regex`                     | 否   | 文字清單             | 無       | Java 正規表示式，符合配方名稱的任何部分（是找到符合，不是整體符合；用 `^` 和 `$` 錨定）。                                                                                                                                                                                                                             |
| `match`                     | 否   | `any` 或 `all`       | `any`    | `any`：任一列出的鍵命中時，配方即被鎖定。`all`：僅當每個列出的鍵都命中時才鎖定；同一鍵內，其任一值即足夠。其他值會記入一行日誌，且不選取任何配方，因此該檔案會被略過。每個檔案各自保留其 `match`                                                                                                                      |
| `types`                     | 否   | 清單                 | 無       | 1.12.2 沒有配方類型，此鍵不可用。每個檔案的日誌會說明一次，該鍵會被忽略。當 `match` 設為 `all` 時，列出 `types` 的檔案不選取任何配方，日誌會說明                                                                                                                                                                      |
| `paths`                     | 否   | 清單                 | 無       | 1.12.2 不可用，因其從配方物件讀取原料。每個檔案的日誌會說明一次，該鍵會被忽略                                                                                                                                                                                                                                         |
| `team`, `notTeam`           | 否   | 文字或清單           | 無       | 玩家必須所在（清單時為其中之一）或不可所在的計分板隊伍。`anyTeam`（`true`）要求玩家屬於某個隊伍，`tag` 要求具備所有給定的計分板標籤（以 `/tag` 設定），使 `RdplApi` 階段能開啟此鎖                                                                                                                                    |
| `scoreOf`                   | 否   | `player` 或 `team`   | `player` | `objective` 讀取的是誰的列：玩家自己的，或玩家所屬隊伍的列，計分檔案寫入隊伍總分的地方                                                                                                                                                                                                                                |
| `anyTeam`, `tag`            | 否   | 布林值、清單         | 無       | 見 `team` 列                                                                                                                                                                                                                                                                                                          |
| `objective`、`scoreAtLeast` | 否   | 文字，整數           | 無       | 玩家在該計分項上的分數至少要達到此值。兩者都需要                                                                                                                                                                                                                                                                      |
| `dietAtLeast`               | 否   | 整數，1 以上         | 無       | 玩家記住的餐點至少包含這麼多種不同食物；若 `dietCount` 為 `lifetime`，則指玩家吃過的每種食物。需要 Food variety 檔案，否則永遠不會達成                                                                                                                                                                                |
| `dietCount`                 | 否   | `memory`、`lifetime` | `memory` | `dietAtLeast` 計算的對象：記住的餐點，或玩家吃過的每種不同食物                                                                                                                                                                                                                                                        |
| `data`                      | 否   | 物件或清單           | 無       | 玩家必須符合的同步資料檢查，寫法與生成門的 `data` 相同。每項檢查都必須成立。`data`、`worn` 和 `gate` 中任一項，也會作為沒有 `advancement` 的鎖的身分條件                                                                                                                                                              |
| `worn`                      | 否   | 物品名稱             | 無       | 玩家必須在盔甲欄位穿著的物品，安裝 Baubles 時也可以是飾品欄位                                                                                                                                                                                                                                                         |
| `gate`                      | 否   | 閘門 id              | 無       | 玩家必須已解鎖的[閘門](06-the-world-2.md#閘門)。沒有任何定義的閘門永遠不會開啟                                                                                                                                                                                                                                        |
| `message`                   | 否   | 文字                 | 無       | 顯示在快捷欄上方，給被此鎖禁止合成的玩家看。每位玩家、每個檔案每 2 秒最多一次。沒有此項的鎖會靜默禁止，與先前相同                                                                                                                                                                                                     |
| `tooltip`                   | 否   | 文字                 | 無       | 當此檔案透過 `outputs` 選取的物品，其玩家的隊伍或用戶端持有的分數未通過鎖的條件時，加在該物品提示框中的一行。以 `names`、`namespaces`、`regex`、`inputs` 或 `groups` 選取的鎖不顯示提示框，因為提示框只知道物品，不知道配方。當 `match` 設為 `all`，且鎖列出 `outputs` 與另一鍵時，同樣不顯示提示框，但合成仍會被禁止 |

沒有該進度的玩家，在符合的配方上會看到空的結果格，工作台、物品欄的 2x2 合成格以及配方書填入合成格時都是如此；擁有該進度的玩家照常合成。熔爐、鐵砧和自動合成器不受影響。多個檔案會疊加，同時符合兩個檔案的配方需要兩個進度都具備。沒有選中任何配方的檔案會被略過，日誌會註明。指定了沒有任何整合包定義之進度的檔案會禁止所有人，伺服器啟動時和 refield 之後日誌會註明。JEI 會對無法合成的玩家隱藏鎖所禁止的合成配方，並在鎖開啟時重新顯示；伺服器會告訴已安裝模組的用戶端哪些配方被禁止，原版用戶端則不會收到任何訊息。設定了 `message` 的檔案也會告訴玩家原因。

## 合成規則

*合成、戰利品與交易*

`<namespace>/craft_rules/*.json`

檔案名稱由你自行決定，只會讀取這個資料夾，多個檔案會疊加。改變指定合成配方的產出、留在格子中的物品，以及誰可以合成它，每位玩家各自計算。

```json
{
  "recipes": { "outputs": ["mypack:rune_blade"] },
  "when": { "tag": "smith", "dimensions": "minecraft:overworld", "advancement": "mypack:forge_found" },
  "result": { "copy": ["damage", "enchantments"], "from": "minecraft:iron_sword", "count": 1, "set": "{RuneMark:1b}" },
  "remainders": [
    { "ingredient": "minecraft:stick", "returns": "minecraft:coal" },
    { "ingredient": "minecraft:water_bucket", "returns": "minecraft:bucket", "slot": 1 }
  ],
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

| 鍵           | 必填 | 值                           | 預設 | 作用                                                                                                                                                                                                                                                                                                                                                                                                                      |
| ------------ | ---- | ---------------------------- | ---- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`   | 否   | 字串清單                     | 無   | 必須存在的模組 id、包命名空間或 `config:` 選項，與任何定義中的寫法相同                                                                                                                                                                                                                                                                                                                                                    |
| `recipes`    | 是   | 物件                         | 無   | 此規則涵蓋的合成配方，鍵與 `match` 和[配方移除](#配方移除)相同。沒有選取任何配方的檔案會被略過，日誌會註明                                                                                                                                                                                                                                                                                                                |
| `when`       | 否   | 物件                         | 無   | 合成者必須符合的條件，列出的每個鍵都要成立：與[配方鎖](#配方鎖)相同的玩家條件（`tag`、搭配 `scoreAtLeast` 的 `objective`、`gate` 等），另加 `advancement` 與 `dimensions`（如 `minecraft:the_nether` 這樣的名稱，或一份清單，符合其中任一即可）                                                                                                                                                                           |
| `result`     | 否   | 物件                         | 無   | 對產出的變更：`count`（1 以上，不得超過堆疊上限）、`copy`（`damage`、`enchantments`、`name`、`nbt` 的清單）搭配 `from`（它們來自的原料：`armor`、`tool`、`weapon`、`book`，或某個物品，或 `#` 礦物辭典名，與傳遞相同），以及 `set`（以文字形式寫的 NBT，合併進產出）                                                                                                                                                      |
| `remainders` | 否   | 物件                         | 無   | 原料在格子中留下的物品。可以是物件（每個鍵是物品名稱或 `#` 礦物辭典名，每個值是留下的物品），也可以是項目清單，每項包含 `ingredient`、`returns` 物品與選填的 `slot`。`slot` 是從 0 起算的格子索引，逐列計算，即合成欄位本身的槽位索引：合成台為 0 到 8，2x2 的背包合成格為 0 到 3，因此在那裡不存在槽位 5。該項目只套用到該槽位。沒有 `slot` 時套用到每個槽位。合成格以外的槽位會記錄一行，註明規則與槽位，該項目會被忽略 |
| `deny`       | 否   | 文字                         | 無   | 當玩家未通過 `when` 時顯示在快捷欄上方，每位玩家、每個檔案每 2 秒最多一次。`card:<id>` 改為顯示該卡片                                                                                                                                                                                                                                                                                                                     |
| `script`     | 否   | 文字                         | 無   | 以行內腳本文字取代 `scriptFile`，兩者不可並存。執行與回傳方式與 `scriptFile` 相同                                                                                                                                                                                                                                                                                                                                         |
| `args`       | 否   | 物件                         | 無   | 腳本以 `args` 讀取的值。不是物件的值會記錄於日誌並忽略                                                                                                                                                                                                                                                                                                                                                                    |
| `include`    | 否   | `scripts/<name>.js` 或其清單 | 無   | 會先執行的腳本檔，與腳本位於同一作用域                                                                                                                                                                                                                                                                                                                                                                                    |
| `scriptFile` | 否   | `scripts/<name>.js`          | 無   | 為符合 `when` 的玩家執行的腳本。它會看到 `rdpl`、`player`、`result`（產出堆疊的副本）與 `inputs`（格子中堆疊的副本陣列）。回傳物品堆疊即成為產出，回傳 `"cancel"` 會讓產出格保持空白，其他回傳值則保留產出並記錄錯誤                                                                                                                                                                                                      |

規則可以只含一個腳本，與 `recipes` 並列而不含其他鍵。`when` 接受同樣的腳本鍵，而合成規則的腳本若回傳 `"cancel"`，就會拒絕該次合成。完整的腳本規範見[任何定義中的腳本](09-control-1.md#任何定義中的腳本)。

沒有通過 `when` 的玩家，在工作台和物品欄的 2x2 合成格中，符合的配方會顯示為空的結果格，並顯示 `deny`；符合條件的玩家照常合成。配方會被包裝，因此一般點擊與 Shift 點擊得到相同結果，原版用戶端也能從格子更新中看到。沒有任何規則選取的配方不受影響。多條規則選取同一配方時依檔案順序套用，第一條 `when` 未通過的規則會結束檢查。透過其他模組自己的合成格、JEI 與自動化合成的，會得到變更後的產出與留下的物品，但不套用 `when`、`deny` 或腳本。未使用原版合成格更新的模組合成桌，同樣會略過 `when`、`deny` 與腳本，因此對任何人都照常合成。規則在遊戲建立配方時於啟動讀取，所以變更後需要重新啟動；將 `config` 的 `recipes.swaps` 設為 `false` 則會關閉此資料夾。日誌會彙總為：`Gave N crafting recipe(s) a craft rule`。

## 生成器

*合成、戰利品與交易*

`<namespace>/for_each/*.json`

檔案名稱由你自行決定，只會讀取這個資料夾，多個檔案會疊加。生成器會依範本寫出資料包檔案，對它所符合的每個物品、方塊、實體、值或配方各寫一次，因此一整組鐵錠只需要一個檔案，不必寫十幾個。第一個範例為兩種鐵錠製作粉末物品、它的配方與模型。第二個範例則從選取器找到的每個配方製作一個新配方。

```json
{
  "for_each": { "items": ["minecraft:iron_ingot", "minecraft:gold_ingot"], "as": "ingot" },
  "files": {
    "assets/mypack/items/{ingot.path}_dust.json": {
      "variants": { "{ingot.path}_dust": { "meta": 0 } }
    },
    "assets/mypack/recipes/{ingot.path}_to_dust.json": {
      "type": "minecraft:crafting_shapeless",
      "ingredients": [{ "item": "{ingot.id}", "data": 0 }],
      "result": { "item": "mypack:{ingot.path}_dust", "data": 0 }
    },
    "assets/mypack/models/item/{ingot.path}_dust.json": {
      "parent": "item/generated",
      "textures": { "layer0": "{ingot.id}" }
    }
  }
}
```

```json
{
  "for_each": { "recipes": { "names": ["minecraft:iron_ingot_from_block"] }, "as": "r" },
  "files": {
    "assets/mypack/recipes/{r.name}_twice.json": {
      "type": "minecraft:crafting_shapeless",
      "ingredients": [
        { "item": "{r.result.id}", "data": 0 },
        { "item": "{r.result.id}", "data": 0 }
      ],
      "result": { "item": "minecraft:diamond", "data": 0 }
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

| 鍵                                       | 必填         | 值                           | 預設 | 作用                                                                                                         |
| ---------------------------------------- | ------------ | ---------------------------- | ---- | ------------------------------------------------------------------------------------------------------------ |
| `requires`                               | 否           | 字串清單                     | 無   | 必須存在的模組 id、資料包命名空間或 `config:` 選項，與任何定義相同                                           |
| `for_each`                               | 是           | 物件                         | 無   | 要逐一處理的對象，`items`、`blocks`、`entities`、`values` 或 `recipes` 中恰好一個，加上 `as`，即佔位符的前綴 |
| `for_each.items`、`.blocks`、`.entities` | 否           | 文字清單                     | 無   | 要比對的 id。每一項可以是 id、`id@meta` 的寫法、正規表示式、`namespace:*`，或以 `#` 加礦物辭典名稱           |
| `for_each.values`                        | 否           | 物件清單                     | 無   | 每個物件比對一次。`{as.<key>}` 讀取該物件的那個鍵，巢狀鍵以點號分隔                                          |
| `for_each.recipes`                       | 否           | 配方選取器                   | 無   | 使用與[配方移除](#配方移除)和[配方鎖](#配方鎖)相同的鍵來選取配方。選取器絕不會選到生成器產生的配方           |
| `for_each.as`                            | 是           | 文字                         | 無   | 佔位符的前綴，即 `{ingot.id}` 中的 `ingot`                                                                   |
| `files`                                  | 否，有腳本時 | 物件                         | 無   | 每個鍵是完整的資料包路徑 `assets/<namespace>/<folder>/<name>.json`，每個值是寫入該路徑的 JSON 範本           |
| `script`                                 | 否           | 文字                         | 無   | 以行內腳本文字取代 `scriptFile`，兩者不可並存。它回傳輸出路徑對應 JSON 的物件，如上例所示                    |
| `args`                                   | 否           | 物件                         | 無   | 腳本以 `args` 讀取的值。不是物件的值會記錄於日誌並忽略                                                       |
| `include`                                | 否           | `scripts/<name>.js` 或其清單 | 無   | 會先執行的腳本檔，與腳本位於同一作用域                                                                       |
| `scriptFile`                             | 否           | 路徑                         | 無   | 與 `script` 相同方式執行的腳本檔，取代它，兩者不可並存。它回傳輸出路徑對應 JSON 的物件，如上例所示           |

佔位符會在每個字串值和每個物件鍵中填入，因此它們在檔案路徑與範本內的名稱中都能使用。

| 佔位符                                                         | 適用於           | 內容                                                                                         |
| -------------------------------------------------------------- | ---------------- | -------------------------------------------------------------------------------------------- |
| `{as.id}`                                                      | 物品、方塊、實體 | 完整 id，`minecraft:iron_ingot`                                                              |
| `{as.namespace}`、`{as.path}`                                  | 物品、方塊、實體 | id 的兩個部分                                                                                |
| `{as.name}`                                                    | 物品、方塊、實體 | id 的名稱部分                                                                                |
| `{as.meta}`                                                    | 物品、方塊       | `id@meta` 項目的中繼資料                                                                     |
| `{as.<key>}`                                                   | `values`         | 該物件的那個鍵，巢狀鍵以點號分隔                                                             |
| `{r.name}`、`{r.id}`、`{r.namespace}`、`{r.path}`、`{r.group}` | `recipes`        | 配方的名稱、id、id 的兩個部分，以及它的群組。此處 `r` 代表你的 `as`                          |
| `{r.result.id}`、`{r.result.meta}`、`{r.result.count}`         | `recipes`        | 配方的產出                                                                                   |
| `{r.ingredient}`、`{r.ingredients.N}`                          | `recipes`        | 第一個材料，以及第 `N` 個材料。材料以 `ns:item@meta` 的形式呈現，礦物辭典材料則為 `#oreName` |

遇到未知的佔位符時，該比對會被略過，日誌會記下它的名稱，其他比對照常寫出。若配方的材料是一組互不相關的物品，該欄位會被省略，因此使用它的範本會略過該配方。

生成器分四個階段依序執行：

| 階段     | 執行內容                                                                                        |
| -------- | ----------------------------------------------------------------------------------------------- |
| registry | 依 id、正規表示式或 `values` 比對的生成器。這是唯一可以寫入 `items/` 或 `blocks/` 檔案的階段    |
| tags     | 含有任何 `#` 選取器的生成器。它們看到的是配方事件當下的礦物辭典，並包含資料包的 `oredict/` 檔案 |
| recipes  | 含有 `for_each.recipes` 的生成器                                                                |
| assets   | 所有檔案都是模型、材質、方塊狀態、語言檔或音效的生成器。它們只在用戶端執行                      |

寫入 `items/` 或 `blocks/` 的 tags 或 recipes 生成器會整個被拒絕。在 1.12.2 上，會製作物品或方塊的生成器中，正規表示式或 `namespace:*` 只會看到原版 id，因為物品定義會在其他模組註冊自己的物品之前載入，所以請在清單中列出其他模組的 id。只製作資產的生成器則能看到所有模組的 id。

1.12.2 上的配方檔案只能是合成（`minecraft:crafting_shaped`、`minecraft:crafting_shapeless`、`forge:ore_shaped` 或 `forge:ore_shapeless`）或 `furnace/` 檔案。其他任何類型都會在日誌中記為需要橋接，並被略過。

生成的檔案與資料包的一般檔案一樣，適用於配方移除、替換、鎖定等功能。若資料包自己在相同路徑提供了檔案，則該檔案勝出，日誌會說明。`/rdplserver dump generated` 會把每個生成的檔案寫入伺服器資料夾中的 `rdpl_generated/`，這是檢查範本最快的方法。

腳本路徑若無法寫入（因為它不在 `assets/<namespace>/<folder>/<name>.json` 之下，或其資料夾在該輪中不會被讀取），會記錄於日誌，且只跳過該路徑，其他路徑照常寫入。

`/rdplserver reload` 會再次執行生成器。`items/`、`blocks/`、`recipes/`、`furnace/` 或 `oredict/` 中輸出的變更需要重新啟動，日誌行 `Generators reload: <n> file(s) differ from startup, restart needed` 會說明有多少個檔案。其他資料與資產會即時重新載入。`logs/rdpl.log` 中的兩行可以看出執行了什麼：`Generators <pass> pass: <n> file(s) from <m> generator(s), <k> skipped`，以及 `Generators <file id>: for_each.recipes matched <n>`。

## 工具提示

*物品、方塊與附魔*

`<namespace>/tooltips/*.json`

檔案名稱由你自行決定，只會讀取這個資料夾，多個檔案會疊加。如果已載入的語言檔中有該鍵，每一行就是語言鍵，否則視為純文字。物品的行加在最後，顯示為灰色；附魔的行緊接在附魔名稱下方，附魔書和附魔物品都一樣。設定中的 `content.tooltips` 可關閉這個資料夾。

```json
{
  "items": [
    { "item": "mypack:ruby:1", "lines": ["tooltip.mypack.ruby", "Found deep underground. Stage {data:quest.stage|0}."], "when": { "data": { "name": "quest.stage", "atLeast": 1 } } },
    { "item": "mypack:ruby_ring", "lines": ["Hums while you wear the crown."], "when": { "worn": "mypack:crown", "holds": "minecraft:diamond", "advancement": "mypack:quest/ring" } },
    { "item": "#gemRuby", "lines": ["A cut ruby of any mod."] },
    { "item": "minecraft:potion", "potion": "minecraft:healing", "lines": ["Smells of copper and honey."] },
    { "item": "mypack:relic", "clear": true, "lines": ["Nothing is known about it."] },
    { "item": "minecraft:diamond_sword", "regex": "^Attack Damage", "replace": true, "lines": ["Cuts anything."] },
    { "item": "minecraft:iron_sword", "regex": "Durability" }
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

| 鍵            | 必填 | 值             | 預設    | 作用                                                                                                                                                                                                                                                                                                                                                                   |
| ------------- | ---- | -------------- | ------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `item`        | 是   | 物品名稱       | 無      | 物品，或方塊的物品。名稱後加 `:meta` 選擇一個變體，`:*` 選擇全部變體，`#name` 符合該礦物辭典名稱的每個物品，`*` 符合所有物品。只有 `items` 中的項目會接受它，且較精確的項目不會蓋過一般項目：每個符合的項目都會加入它的行                                                                                                                                              |
| `potion`      | 否   | 藥水類型名稱   | 無      | 僅限 `items` 項目：只在這種藥水類型的堆疊上顯示這些行，例如 `minecraft:strong_healing` 或 `minecraft:water`，因此同一種藥水瓶、噴濺藥水或滯留藥水可依類型各自帶有行。省略時，該項目符合其 `item` 所符合的任何物品。名稱若不是藥水類型，會略過該項目並記入日誌                                                                                                          |
| `enchantment` | 是   | 附魔名稱       | 無      | 獲得這些行的附魔                                                                                                                                                                                                                                                                                                                                                       |
| `lines`       | 是   | 文字清單       | 無      | 語言鍵或純文字，依序顯示。帶有 `clear` 或 `regex` 的 `items` 項目可以省略此鍵                                                                                                                                                                                                                                                                                          |
| `shift`       | 否   | 布林值         | `false` | `true`：這些行只在玩家按住 Shift 時顯示，因此物品可以帶一句簡短提示，其餘內容按需顯示。`false`：一律顯示                                                                                                                                                                                                                                                               |
| `position`    | 否   | 整數，0 或以上 | 無      | 行的位置。`0` 放在物品名稱正下方，附魔條目則放在附魔名稱正下方；`1` 再往下一行。數字超過提示末尾時，會加在最後。省略時，物品的行放在最後，附魔的行緊接在名稱後。負數會記錄於日誌，該項目略過                                                                                                                                                                           |
| `replace`     | 否   | 布林值         | `false` | `true`：條目的第一行取代 `position` 所在的既有行，其餘行加在其後。`false`：直接加入，不移除任何內容。需要 `position`，沒有時日誌會說明，並把行加在最後。`position` 超過提示末尾時不取代任何內容                                                                                                                                                                        |
| `when`        | 否   | 物件           | 無      | 只有在檢查成立時才顯示這些行。`data`：一項檢查或清單，寫法見[同步資料](05-creatures-and-hazards-1.md#同步資料)。`worn`：玩家在盔甲欄位穿著的物品，若安裝 Baubles 則可為飾品欄位。`holds`：雙手持有的物品。`advancement`：玩家已完成的進度 id。所有給定的鍵都必須成立，`worn` 或 `holds` 的物品與 `item` 一樣接受 `:meta` 和 `:*`。其他任何鍵都會記入日誌，並略過該項目 |
| `clear`       | 否   | 布林值         | `false` | 僅限 `items` 項目。`true`：先移除提示中除物品名稱以外的每一行，然後再加入該項目的行                                                                                                                                                                                                                                                                                    |
| `regex`       | 否   | 文字           | 無      | 僅限 `items` 項目。Java 語法的正規表示式。凡有符合的行都會被移除，但永遠不會移除物品名稱。若 `replace` 為 `true`，條目的行會改為取代第一個符合的行，且沒有符合的行時不加入任何內容。使用 `regex` 時不需要 `position`。無效的表示式會連同檔案、物品與表示式一起記錄，該鍵會被忽略                                                                                       |

**清除與比對。** `items` 項目若有 `clear` 或 `regex`，可以省略 `lines`。既有的行會先移除格式代碼再比對，所以 `regex` 看到的是 `Attack Damage`，而不是 `§9+7 Attack Damage`，表示式可以比對行中的任何位置。帶有 `clear` 或 `regex` 的項目會在用戶端上所有其他一般或更高優先度的處理器執行之後才執行，因此它也會移除其他模組以此方式加入的行，以及資源包自己的行：重量、飲食、鎖定、詞綴與插槽行，以及同一物品其他項目的行。該項目自己的行會在移除之後加入。其他項目維持原有的位置。以最低優先度加入行的模組可能會在此之後執行，它的行會保留。`clear` 與 `regex` 只在安裝了資源包的用戶端上生效，並且不能與 `vanillaClients` 同時開啟。

**從物品取值。** 行中可以顯示被查看物品本身的值。`{nbt:path}` 會被物品自己標籤中該路徑的值取代，1.12.2 上 `{item:path}` 也有相同作用。路徑以句點分隔的名稱書寫，若某部分是整數，則取列表中該位置的項目，從 0 開始計算。這在語言鍵與純文字中都適用。

```json
{
  "items": [
    { "item": "mypack:ruby_ring", "lines": ["Charge {nbt:mypack.charge} of {nbt:mypack.max}", "First gem: {nbt:gems.0.id}"] }
  ]
}
```

數字沒有小數部分時顯示為整數，文字值顯示時不含顏色碼。不存在的內容、超出列表末尾的位置，或包含多個值而非單一數字或文字的部分，都不顯示任何內容。沒有路徑的 `{nbt:}`，以及未以 `}` 結束的開頭 `{nbt:`，會保持原樣寫在行中，其中空白的那種會記錄於日誌。

行中可以用 `{data:name|fallback}` 顯示同步值。用戶端讀取的是伺服器傳來的同步值，因此沒有此模組的用戶端，或開啟 `vanillaClients` 的伺服器，永遠不會顯示帶有 `when` 的項目，並會在該行顯示備用值。`worn`、`holds` 和 `advancement` 檢查讀取的是玩家自己的用戶端所知道的內容，因此用戶端也需要安裝整合包；`advancement` 則會在伺服器告知用戶端該進度已完成後顯示。

## 語言閘門

*取決於條件的語言條目*

`<namespace>/langgates/<name>/gate.json`

語言閘門是一組語言條目，只有在其 `requires` 成立期間，資源包才會載入它們。資源包可以藉此提供替代名稱，條件可以是資源包選項、已安裝的模組或某個檔案。條目放在 `<namespace>/langgates/<name>/<lang>.lang`，寫法與 `lang/` 中的檔案相同，只寫需要變動的條目；同一資料夾裡的 `gate.json` 決定它們何時生效。資料夾名稱隨你取。

假設某個資源包有選項 `stupidNames`，希望它開啟時把 `Block A` 顯示為 `Stupid Block!`：

    mypack/langgates/stupid_names/gate.json
    mypack/langgates/stupid_names/en_us.lang

```json
{
  "requires": ["config:stupidNames"]
}
```

該資料夾裡的 `en_us.lang` 寫入變動後的條目：

    tile.mypack:block_a.name=Stupid Block!

| 鍵         | 必填 | 值       | 預設     | 作用                                                                                                   |
| ---------- | ---- | -------- | -------- | ------------------------------------------------------------------------------------------------------ |
| `requires` | 否   | 文字清單 | 一律生效 | 閘門要生效，每一項都必須成立。寫法與任何定義裡的相同：模組 id 或資源包的命名空間、`config:` 和 `file:` |

- 檔名就是語言代碼，所以 `de_de.lang` 只會變動德語。只有語言檔而沒有 `gate.json` 的資料夾會被忽略，並顯示警告。
- 閘門成立期間，它的條目會疊在同一命名空間的 `lang/<lang>.lang` 之上，同一個鍵以閘門的條目為準。對於資源包本身沒有檔案的語言，閘門成立期間會補上該語言的條目。閘門不成立時，基礎檔案照原樣讀取。
- 同一個閘門的 `requires` 裡每一項都必須成立。想表達「或者」，就寫兩個資料夾。
- 閘門依資源包的順序生效，再依資料夾名稱排序，後面的會蓋過同一個鍵。不論基礎檔案在哪個資源包裡，閘門都會變動它；但帶 `O` 標記的資源包裡的語言檔，仍然優先於一般資源包裡的閘門，請見[資源包：誰優先](01-getting-started.md#資源包誰優先)。
- 原版或其他模組的鍵放在該命名空間下的閘門裡，例如 `minecraft/langgates/<name>/en_us.lang`。它位於模組自帶檔案之上，因此也會變動模組的名稱。
- `requires` 裡的模組 id 在這裡和別處一樣是硬性相依。如果文字只應在安裝了某樣東西時出現，請改用 `file:` 條目或資源包的命名空間。
- 語言檔在載入資源時讀取，所以依賴模組或檔案的閘門在那時判定，按 F3+T 會重新讀取。對於 `config:` 選項，在資源包選項畫面按下「完成」後，語言檔會立即重新載入，不會出現重新啟動的提示。
- 語言只在用戶端讀取，因此專用伺服器會忽略這個資料夾。為 1.20.1、1.21.1 或 26.x 撰寫的資源包中的 `<lang>.json` 會像 `lang/` 裡的檔案一樣轉回 `.lang`；為 1.12.2 撰寫的資源包只使用 `.lang`。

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
  "icon": { "x": 0, "y": 0 },
  "iconTexture": "mypack:textures/gui/effects.png",
  "tickDamage": { "amount": 1.0, "perAmplifier": 1.0, "every": 40 },
  "breakSpeed": 0.8,
  "attributes": [
    { "attribute": "generic.movementSpeed", "uuid": "91AEAA56-376B-4498-935B-2F7F68070635", "amount": 0.2, "operation": 2 }
  ]
}
```

| 鍵              | 必填 | 值                   | 預設                                    | 作用                                                                    |
| --------------- | ---- | -------------------- | --------------------------------------- | ----------------------------------------------------------------------- |
| `name`          | 否   | 翻譯鍵               | `effect.<namespace>.<name>`             | 玩家看到的內容                                                          |
| `color`         | 否   | 十六進位顏色         | `FFFFFF`                                | 粒子顏色                                                                |
| `badEffect`     | 否   | 布林值               | `false`                                 | `true`：視為有害效果，因此發酵蜘蛛眼會將其反轉。`false`：不視為有害效果 |
| `beneficial`    | 否   | 布林值               | `false`                                 | 顯示為增益效果                                                          |
| `instant`       | 否   | 布林值               | `false`                                 | `true`：一次性生效，而不是隨時間持續。`false`：隨時間持續生效           |
| `effectiveness` | 否   | 浮點數               | `0.5`                                   | 會被讀取並儲存，但沒有任何作用：原版從不讀取它                          |
| `icon`          | 否   | 含 `x` 和 `y` 的物件 | `0`、`0`                                | 圖示在圖集中的位置                                                      |
| `iconTexture`   | 否   | 材質路徑             | RDPL 圖示，設定了 `icon` 時則是原版圖集 | 你自己的 18 乘 18 圖示                                                  |
| `attributes`    | 否   | 物件清單             | 無                                      | `attribute`、`uuid`、`amount`（`0.0`）、`operation`（`0`）              |
| `tickDamage`    | 否   | 物件                 | 無                                      | 在效果持續期間，以固定頻率傷害生物。請見[藥水行為](#藥水行為)           |
| `breakSpeed`    | 否   | 浮點數，0 到 16      | `1.0`                                   | 每級的挖掘速度倍率                                                      |
| `jump`          | 否   | 浮點數，0 到 16      | `1.0`                                   | 每級的跳躍力道倍率                                                      |
| `blocksSprint`  | 否   | 布林值               | `false`                                 | `true`：擁有此效果的玩家無法疾跑                                        |
| `noAI`          | 否   | 布林值               | `false`                                 | `true`：擁有此效果的生物，其 AI 會關閉直到效果結束                      |

### 藥水行為

```json
{
  "tickDamage": { "amount": 1.0, "perAmplifier": 1.0, "every": 40, "halvesPerAmplifier": true,
                  "damageType": "magic", "fireImmuneMultiplier": 2.0, "ignoresHurtTime": false },
  "breakSpeed": 0.8,
  "jump": 0.75,
  "blocksSprint": true,
  "noAI": true
}
```

這些鍵賦予整合包效果自己的行為；沒有這些鍵的效果運作方式與先前相同。

`tickDamage` 每 `every` 刻傷害生物，依效果剩餘時間計算，與毒素和凋零相同。每次傷害為 `amount` 加上每高於一級的 `perAmplifier`，在火焰無法傷害的生物（烈焰人、岩漿怪、殭屍豬人）身上再乘以 `fireImmuneMultiplier`。設定 `halvesPerAmplifier` 時，每高於一級會讓 `every` 減半，如同毒素加速。剛受傷的生物會在半秒內忽略較小的傷害，因此 `every` 低於 10 時會遺失傷害，除非 `ignoresHurtTime` 為 `true`。與毒素不同，此傷害可以致死。火焰傷害類型（`lava`、`in_fire`、`on_fire`、`hot_floor`）永遠不會傷害火焰無法傷害的生物，因此 `fireImmuneMultiplier` 需要使用其他類型。

`breakSpeed` 和 `jump` 每級相乘一次：二級時的 `0.8` 為 0.8 × 0.8 = 0.64。`jump` 會縮放整個跳躍，包括跳躍提升，對玩家和生物皆然。多個此類效果會相乘。`blocksSprint` 每刻停止玩家的疾跑，與 `sprint` 關閉時的負重過重相同。

`noAI` 會關閉生物的 AI，如同 `NoAI` 標籤，持續到效果結束為止；玩家不受影響。效果消退或被清除時 AI 會恢復，除非生物上還有另一個 `noAI` 效果。原本已有 `NoAI` 的生物會保持它。在被凍結期間，生物會帶有計分板標籤 `rdpl_potion_noai`，RDPL 用它來得知自己改過什麼；請不要自行給予該標籤。

玩家的跳躍與疾跑是在玩家自己的電腦上計算的，因此這些鍵需要用戶端安裝 RDPL，如同整合包效果本來就需要的一樣。

| 鍵                                | 必填 | 值                   | 預設    | 作用                                                                                                                                                            |
| --------------------------------- | ---- | -------------------- | ------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `tickDamage.amount`               | 否   | 浮點數，0 到 1000    | `1.0`   | 一級時每次傷害的傷害值                                                                                                                                          |
| `tickDamage.perAmplifier`         | 否   | 浮點數，0 到 1000    | `0.0`   | 每高於一級增加的傷害                                                                                                                                            |
| `tickDamage.every`                | 否   | 整數刻數，1 到 72000 | `20`    | 兩次傷害之間的刻數                                                                                                                                              |
| `tickDamage.halvesPerAmplifier`   | 否   | 布林值               | `false` | `true`：每高於一級會讓 `every` 減半；降到 0 時每刻傷害一次                                                                                                      |
| `tickDamage.damageType`           | 否   | 傷害名稱             | `magic` | `magic`、`wither`、`generic`、`lava`、`in_fire`、`on_fire`、`hot_floor`、`drown`、`fireworks`，或你自訂傷害的任何其他名稱（其死亡訊息為 `death.attack.<name>`） |
| `tickDamage.fireImmuneMultiplier` | 否   | 浮點數，0 到 100     | `1.0`   | 對火焰無法傷害的生物的傷害倍率                                                                                                                                  |
| `tickDamage.ignoresHurtTime`      | 否   | 布林值               | `false` | `true`：每次傷害都完整命中，即使緊接在另一次之後                                                                                                                |
| `breakSpeed`                      | 否   | 浮點數，0 到 16      | `1.0`   | 每級的挖掘速度倍率；`0` 會停止挖掘                                                                                                                              |
| `jump`                            | 否   | 浮點數，0 到 16      | `1.0`   | 每級的跳躍力道倍率；`0` 會停止跳躍                                                                                                                              |
| `blocksSprint`                    | 否   | 布林值               | `false` | `true`：擁有此效果的玩家無法疾跑                                                                                                                                |
| `noAI`                            | 否   | 布林值               | `false` | `true`：擁有此效果的生物會靜止不動，AI 關閉                                                                                                                     |

數值超出範圍時會記錄於日誌，並使用預設值。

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

| 鍵         | 必填 | 值       | 預設           | 作用                 |
| ---------- | ---- | -------- | -------------- | -------------------- |
| `baseName` | 否   | 字串     | 命名空間和名稱 | 藥水瓶據以建立的名稱 |
| `effects`  | 是   | 物件清單 |                | 見下文               |

每個效果接受 `potion`（必填）、`duration`（`3600`）、`amplifier`（`0`）、`ambient`（`false`）和 `showParticles`（`true`）。

### 釀造

*藥水、藥水類型與釀造*

`<namespace>/brewing/*.json`

檔案名稱由你自行決定，只會讀取這個資料夾，多個檔案會疊加。

```json
{
  "brewing": [
    { "input": "minecraft:potion", "ingredient": "mypack:ruby", "output": "mypack:ruby_potion", "requires": ["mypack"] },
    { "from": "minecraft:awkward", "ingredient": "mypack:ruby", "to": "mypack:ruby_tonic" },
    { "from": "minecraft:awkward", "ingredient": "#gemRuby", "to": "minecraft:strong_healing" },
    { "from": "minecraft:awkward", "ingredient": "minecraft:ghast_tear", "to": "minecraft:regeneration", "remove": true }
  ]
}
```

每個項目要麼是 `input`、`ingredient` 和 `output`，把一種物品釀成另一種；要麼是 `from`、`ingredient` 和 `to`，把一種藥水類型變成另一種。無論哪一種，`ingredient` 都是必填。

| 鍵           | 作用                                                                                                                                                      |
| ------------ | --------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `input`      | 放入藥水瓶欄位的物品，與 `output` 搭配                                                                                                                    |
| `output`     | 釀出的物品，與 `input` 搭配                                                                                                                               |
| `from`       | 放入的藥水類型，與 `to` 搭配                                                                                                                              |
| `to`         | 釀出的藥水類型，與 `from` 搭配                                                                                                                            |
| `ingredient` | 放入最上方欄位的物品。`#name` 接受該礦物辭典項目中的任何物品                                                                                              |
| `requires`   | 必須存在的模組或整合包，使一個配方可被略過，而不必略過整個檔案                                                                                            |
| `remove`     | `true` 會移除由 `from`、`ingredient` 與 `to`，或 `input`、`ingredient` 與 `output` 所描述的配方，而不是新增一筆，原版的混合配方也包含在內。預設為 `false` |

只要 `content.brewing` 開啟，就會讀取釀造檔案，無論 `content.potions` 是否開啟，也無論是否允許原版客戶端。輸入、材料或輸出中含有停用物品的配方會被略過。執行 `/rdpl reload` 後，資料包新增的配方會被移除，並依照檔案目前的內容重新加入；它移除過的配方則會先恢復。移除只會影響其所指定之藥水類型或物品形式的混合與配方，因此被 `splash` 或 `lingering` 改變的藥瓶，不是它能移除的釀造配方。

## 附魔

*合成、戰利品與交易*

`<namespace>/enchantments/*.json`

檔案的路徑就是附魔的註冊名稱，所以 `mypack/enchantments/venom_edge.json` 會註冊 `mypack:venom_edge`。它可以附在 `category` 所屬的物品上，以及 `items` 中列出的每個物品上；和其他附魔一樣，附魔台會提供它，戰利品會帶有它，村民也會拿它交易。

```json
{
  "name": "enchantment.mypack.venom_edge",
  "maxLevel": 3,
  "rarity": "uncommon",
  "slots": ["mainhand"],
  "category": "weapon",
  "items": ["mypack:ruby_blade"],
  "treasure": false,
  "incompatible": ["mypack:solar_edge"],
  "minCost": { "base": 10, "perLevel": 10 },
  "maxCost": { "base": 60, "perLevel": 10 },
  "effects": [
    { "type": "apply_effect", "on": "attack", "potion": "minecraft:wither", "duration": { "base": 100, "perLevel": 60 }, "amplifier": 0 },
    { "type": "damage", "mob": "undead", "amount": { "base": 1.0, "perLevel": 0.5 }, "when": "night" },
    { "type": "attract_items", "radius": 6, "amount": { "base": 0.004, "perLevel": 0.002 } }
  ],
  "requires": ["mypack"]
}
```

| 鍵             | 必填 | 值                                                                                                                                         | 預設                                          | 作用                                                                                                      |
| -------------- | ---- | ------------------------------------------------------------------------------------------------------------------------------------------ | --------------------------------------------- | --------------------------------------------------------------------------------------------------------- |
| `name`         | 否   | 翻譯鍵                                                                                                                                     | `enchantment.<namespace>.<name>`              | 玩家看到的名稱                                                                                            |
| `maxLevel`     | 否   | 1 到 255 的整數                                                                                                                            | `1`                                           | 最高等級。超出範圍的值會被限制在範圍內，並輸出一行錯誤                                                    |
| `rarity`       | 否   | `common`、`uncommon`、`rare`、`very_rare`                                                                                                  | `common`                                      | 附魔台和戰利品選中它的頻率：權重為 10、5、2 或 1                                                          |
| `slots`        | 否   | `mainhand`、`offhand`、`head`、`chest`、`legs`、`feet`、`worn` 的清單                                                                      | `["mainhand"]`                                | 物品必須手持或穿戴在哪個位置，附魔才會生效。`worn` 是 Baubles 欄位                                        |
| `category`     | 否   | `all`、`armor`、`armor_head`、`armor_chest`、`armor_legs`、`armor_feet`、`weapon`、`digger`、`fishing_rod`、`breakable`、`bow`、`wearable` | 無                                            | 可以附上它的物品種類。`weapon` 是劍，`digger` 是斧、鎬和鏟。`all` 代表所有物品                            |
| `items`        | 否   | 物品 ID 的清單，或 `#` 礦石辭典名稱                                                                                                        | 無                                            | 另外可以附上它的物品；沒有 `category` 時，則只有這些物品可以。`#ingotGold` 代表該礦石辭典名稱下的所有物品 |
| `treasure`     | 否   | 布林值                                                                                                                                     | `false`                                       | `true`：只能在戰利品或交易中找到，附魔台從不提供。`false`：附魔台可以提供它                               |
| `minCost`      | 否   | 含 `base` 和 `perLevel` 的物件                                                                                                             | `11` 和 `10`                                  | 該等級所需的附魔強度                                                                                      |
| `maxCost`      | 否   | 含 `base` 和 `perLevel` 的物件                                                                                                             | `minCost` 的 `base` 加 5，以及它的 `perLevel` | 該等級仍會出現的最大附魔強度                                                                              |
| `effects`      | 否   | 物件清單                                                                                                                                   | 無                                            | 附魔的作用，見下文                                                                                        |
| `incompatible` | 否   | 附魔 ID 清單                                                                                                                               | 無                                            | 與此附魔不能同時出現在同一件物品上的附魔，會在附魔台、鐵砧與 `/enchant` 中被拒絕。只要在其中一方列出即可  |
| `requires`     | 否   | 模組 ID 的清單                                                                                                                             | 無                                            | 列出的模組缺少任何一個時，跳過該檔案                                                                      |

既沒有 `category` 也沒有 `items` 的檔案會被跳過，並在日誌中輸出一行錯誤；沒有可用欄位的檔案同樣如此。`items` 中的 ID 即使沒有任何已安裝模組提供，也沒有影響。費用依 `base + perLevel * (level - 1)` 計算。

`effects` 的每一項都有一個 `type`：

| 類型            | 鍵                                      | 作用                                                                                                                                                                                                                                                                              |
| --------------- | --------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `protection`    | `from`、`amount`、`mode`                | 和原版的保護類附魔一樣，依穿戴護甲的保護點數計算。`from` 列出 `all`、`fire`、`fall`、`explosion` 和 `projectile`（省略時為 `all`，不包含無視保護的傷害）。`mode` 為 `fraction` 時，`amount` 改為承受傷害的減免比例（0.01 為百分之一），並加總所有穿戴部位，上限為 1，而非保護點數 |
| `damage`        | `mob`、`amount`                         | 武器造成的額外傷害，針對 `any`（預設）、`undead`、`arthropod` 或 `illager` 生物                                                                                                                                                                                                   |
| `attract_items` | `radius`、`amount`                      | 每個 tick 把掉落物拉向持有者或穿戴者。`radius` 以方塊為單位（`4`，0.5 到 32），`amount` 為每個 tick 的推力，單位為每 tick 平方方塊（重力為 0.04）。尚無法撿取的物品不受影響                                                                                                       |
| `apply_effect`  | `on`、`potion`、`duration`、`amplifier` | 給予藥水效果。`on` 為 `attack`（被擊中的生物獲得，預設）或 `hurt`（穿戴者被擊中時，攻擊者獲得）。`potion` 必填，`duration` 以刻為單位（`100`），`amplifier` 為 0 到 255（`0`）                                                                                                    |

位於 Baubles 欄位中的物品，其 `worn` 欄位會在穿戴者攻擊或受傷時生效：`protection` 會降低穿戴者受到的傷害（所有穿戴附魔的點數加總最多為 20，每點 4%，與原版相同），`damage` 會增加穿戴者近戰造成的傷害，`apply_effect` 則會在 `attack` 或 `hurt` 時給予其藥水效果。沒有 Baubles 時則不起作用。以下是一枚能防禦火焰、可穿戴於任何物品上的戒指：

```json
{
  "name": "enchantment.mypack.ember_ward",
  "maxLevel": 2,
  "slots": ["worn"],
  "category": "all",
  "items": ["#ingotGold"],
  "effects": [
    { "type": "protection", "from": ["fire"], "amount": { "base": 4, "perLevel": 2 } }
  ]
}
```

`amount` 和 `duration` 使用與費用相同的 `base` 和 `perLevel` 組合，除非 `mode` 為 `fraction`，否則 `protection` 會把兩者捨去為整數點數。位於非護甲欄位的 `protection` 效果，以及指向未知藥水的 `apply_effect`，都會被跳過並輸出一行錯誤。

每個效果也可以設定 `when`：`always`（預設）、`day`（世界時間 0 到 12000）或 `night`（13000 到 23000），依持有者或穿戴者所在世界的時鐘判定。白天以該世界自身的 24000 tick 計算，而非資料包自訂的日長。帶有 `when` 的 `damage` 效果是為玩家攻擊而設計的：持有該物品的生物可能獲得，也可能不獲得。`mode` 只由 `protection` 讀取，`radius` 只由 `attract_items` 讀取；超出清單的值會被記錄，並改用預設值。

附魔註冊表會隨世界一起儲存，和自訂藥水一樣。移除資源包後，伺服器會經過 Forge 的缺失項目提示：它要求確認，並先替世界做一份備份；專用伺服器會一直等待，除非用 `-Dfml.queryResult=confirm` 啟動。ID 會保持預留，不會被其他附魔佔用，物品會在標籤中保留它，資源包缺失期間原版會忽略它，把資源包放回後它就恢復了。

[靈魂綁定](#靈魂綁定物品)檔案還可以指定一個附魔，使持有它的每個物品堆都會在死亡後留在玩家身上。

## 鐵砧操作

*合成、戰利品與交易*

`<namespace>/anvils/*.json`

檔案名稱由你自行決定，只會讀取這個資料夾，多個檔案會疊加。每個檔案對應一項操作。

將指定物品放入鐵砧左側欄位，並把它的 `with` 物品放入右側欄位，鐵砧便會交還附有所列附魔的左側物品，或交還其 `result`，所需等級即所列等級；除非數量要求更多，否則兩邊各消耗一個，任一堆疊中剩餘的部分仍留在鐵砧中。取出成品時還可以獲得一項進度，並且在獲得該進度之前，該物品可以被限制使用：一把必須經過加工才能揮動的劍。

```json
{
  "item": "minecraft:iron_sword",
  "with": "minecraft:wooden_sword",
  "levels": 3,
  "enchantments": { "minecraft:sharpness": 2 },
  "result": { "item": "minecraft:diamond_sword", "count": 1 },
  "advancement": "mypack:sword_rite",
  "grants": "mypack:sword_rite",
  "locks": true
}
```

任何礦石辭典名稱或 `*` 同樣適用於左右兩側的物品，因此這個操作會接受任何木板與任何木棍，並鎖住剪刀，直到成品被取出為止：

```json
{
  "item": "#plankWood",
  "with": "#stickWood",
  "levels": 1,
  "enchantments": { "minecraft:unbreaking": 1 },
  "grants": "mypack:plank_rite",
  "locks": true
}
```

| 鍵                                                                          | 必填 | 值                                 | 預設     | 作用                                                                                                                                                                                                                                                                                          |
| --------------------------------------------------------------------------- | ---- | ---------------------------------- | -------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `item`                                                                      | 是   | 物品名稱，或 `{ "item", "count" }` |          | 放入左側欄位的物品，以及一次操作需要多少個，預設為一個；其餘留在堆疊中，供下一次使用。`{ "item": "minecraft:coal", "count": 8 }` 搭配鑽石 `result`，就是八個煤炭換一顆鑽石。中繼資料寫作 `minecraft:dye:4`。也可以是 `#oreName`，代表登錄在該礦石辭典名稱下的任何物品，或是 `*`，代表任何物品 |
| `with`                                                                      | 是   | 物品名稱，或 `{ "item", "count" }` |          | 放入右側欄位的物品，以及消耗多少個，預設為一個：`{ "item": "minecraft:coal", "count": 10 }` 要求至少十個一疊，並消耗十個。鐵砧不會對單獨一件物品作出回應，因此每項操作都是一對物品。它與 `item` 接受相同的 `#oreName`、`*` 與中繼資料寫法                                                     |
| `result`                                                                    | 否   | 物品名稱，或 `{ "item", "count" }` | 左側物品 | 取代左側物品產出的物品及其數量，預設為一個，並保留左側物品的標籤，因此一把不會損壞的鐵鎬加十個煤炭，可以換回一把不會損壞的鑽石鎬。附魔會加在最終產出的物品上                                                                                                                                  |
| `levels`                                                                    | 否   | 整數                               | `1`      | 該操作消耗的經驗等級，最少為 1                                                                                                                                                                                                                                                                |
| `enchantments`                                                              | 否   | 附魔名稱對應等級的物件             | 無       | 物品交還時帶有的附魔。已有同等或更高等級的附魔會維持不變，若沒有可提升的內容，鐵砧不會給出任何結果，除非設定了 `grants`                                                                                                                                                                       |
| `grants`                                                                    | 否   | `namespace:path`                   | 無       | 取出成品時獲得的進度。請將其放在 `advancements/` 底下，並使用 `impossible` 條件，這樣其他途徑就無法獲得它                                                                                                                                                                                     |
| `locks`                                                                     | 否   | 布林值                             | `false`  | `true`：在玩家獲得 `grants` 之前，該物品不能拿來攻擊任何東西、不能使用、不能對方塊或實體使用，也不能用來挖掘；它進入玩家手中時，會告知玩家它在等待什麼。仍然允許把它放進鐵砧，這正是解鎖它的方式。`false`：不鎖定任何東西                                                                     |
| `advancement`                                                               | 否   | `namespace:path`                   | 無       | 玩家必須先擁有的進度，才會提供此操作，沒有它時結果欄位會保持空白。與操作所能獲得的 `grants` 不同，這是操作本身的必要條件                                                                                                                                                                      |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf` | 否   | 與物品 `needs` 的鍵相同            | 無       | 狀態鍵，與物品的 `needs` 相同：只有符合條件的玩家才會被提供此操作                                                                                                                                                                                                                             |
| `requires`                                                                  | 否   | 字串清單                           | 無       | 必須全部存在的模組 ID、資料包命名空間或 `config:` 選項，否則略過該檔案                                                                                                                                                                                                                        |

生物的鐵砧操作會忽略 `advancement` 與狀態鍵，因為生物沒有進度或團隊狀態。

鐵砧本身的修復與合併不受影響：只有當左側是指定物品、右側是其 `with` 時，這項規則才會回應。

帶有 `collectsExperience` 的生物也會在此消耗自己的等級。當它主手持有 `item`、副手持有 `with`，且有足夠的 `levels` 可支付時，它會走向 16 格內的鐵砧，並在 3 格內進行操作：等級會從它自身扣除，就像從玩家身上扣除一樣，`with` 被用掉，鐵砧的磨損方式與玩家使用時相同，成品最終出現在它的主手中。當它走過某項鐵砧操作在 `with` 中指定的掉落物時，會把它撿起放入副手。`grants` 和 `locks` 只與玩家有關，因此生物不會從 `grants` 獲得任何東西，也不受任何鎖定限制。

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

含有 `match` 的檔案會改變鐵砧修復與合併所指物品的方式。省略的鍵維持原版做法，所以只含 `match` 的檔案與原版完全一樣。改名從不受影響：它的一級花費以及物品攜帶的累積懲罰，仍會加在這裡設定的任何花費之上。JEI 會在 Anvil Work 分類中列出 `anvils` 資料夾中的每項鐵砧操作，並顯示左側輸入、右側輸入、結果與等級花費。

```json
{
  "match": "minecraft:iron_sword",
  "advancement": "mypack:sword_rite",
  "repairWith": "minecraft:iron_ingot",
  "repairPerUnit": 0.5,
  "repairCost": 2,
  "combineCost": { "multiplier": 0.5 },
  "penalty": "none"
}
```

| 鍵                                                                          | 必填 | 值                                          | 預設               | 作用                                                                                             |
| --------------------------------------------------------------------------- | ---- | ------------------------------------------- | ------------------ | ------------------------------------------------------------------------------------------------ |
| `match`                                                                     | 是   | 物品名稱、`#` 加礦物辭典名，或 `*`          |                    | 規則針對的左欄物品。物品名稱優先於礦物辭典名，礦物辭典名優先於 `*`；同類之間以最後載入的檔案為準 |
| `advancement`                                                               | 否   | `namespace:path`                            |                    | 玩家在此規則生效前必須擁有的進度。未滿足時，鐵砧的反應與原版相同                                 |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf` | 否   | 與物品 `needs` 的鍵相同                     |                    | 狀態鍵，與物品的 `needs` 相同。未滿足時，鐵砧的反應與原版相同                                    |
| `repairWith`                                                                | 否   | 物品名稱、`#` 加礦物辭典名，或 `*`          | 物品自身的修復材料 | 從右欄修復它的東西                                                                               |
| `repairPerUnit`                                                             | 否   | 大於 0 且不超過 1 的數                      | `0.25`             | 每個修復物品恢復的滿耐久比例                                                                     |
| `repairCost`                                                                | 否   | 1 到 32767 的整數，或 `{ "multiplier": n }` | 原版               | 修復花費的等級。數字取代原版價格，大於 0 且不超過 100 的倍率按比例縮放它，四捨五入且至少為 1     |
| `combineCost`                                                               | 否   | 同 `repairCost`                             | 原版               | 合併兩件該物品時的同類設定                                                                       |
| `bookCost`                                                                  | 否   | 同 `repairCost`                             | 原版               | 右欄為附魔書時的同類設定                                                                         |
| `penalty`                                                                   | 否   | `"vanilla"`、`"none"` 或 `{ "factor": n }`  | `"vanilla"`        | 累積懲罰每次使用後如何增長。原版將其加倍再加一，`none` 維持不變，0 到 16 的係數將其相乘再加一    |
| `repair`                                                                    | 否   | 布林值                                      | `true`             | `true`：鐵砧修復它。`false`：鐵砧不修復它                                                        |
| `combine`                                                                   | 否   | 布林值                                      | `true`             | `true`：鐵砧合併兩件它。`false`：鐵砧不合併兩件它；附魔書仍可使用                                |
| `requires`                                                                  | 否   | 字串清單                                    | 無                 | 必須全部存在的模組 ID、資料包命名空間或 `config:` 選項，否則略過該檔案                           |

## 詞綴與插槽

*合成、戰利品與交易*

`<namespace>/affixes/*.json`、`<namespace>/gems/*.json`

檔案名稱由你自行決定，只會讀取這些資料夾，多個檔案會疊加。詞綴檔案指定一個物品及其可隨機獲得的加成，寶石檔案指定一個可嵌入插槽的物品。

符合的物品會在玩家第一次持有時隨機一次，並保留隨機到的結果。裝有 Baubles 時，位於 Baubles 欄位中的物品也會隨機出數值，而 `"slot": "worn"` 的詞綴或寶石，會在物品留在 Baubles 欄位期間改變穿戴者的屬性，取出時加成即被移除。除此之外，它在任何地方都不計算。寶石依其等級花費，在鐵砧中嵌入插槽。物品不能堆疊。移除資料包後，已隨機出的數值仍留在物品堆上。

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

| 鍵        | 必填 | 值                     | 預設 | 作用                                                             |
| --------- | ---- | ---------------------- | ---- | ---------------------------------------------------------------- |
| `item`    | 是   | 物品名稱，或 `id:meta` |      | 進行隨機的物品。它不能堆疊：可堆疊的物品屬於錯誤，該檔案會被跳過 |
| `rolls`   | 否   | `{ "min", "max" }`     | `1`  | 隨機出多少個不同的詞綴                                           |
| `sockets` | 否   | `{ "min", "max" }`     | `0`  | 隨機出多少個寶石插槽                                             |
| `affixes` | 是   | 物件清單               |      | 可隨機出的內容，每個項目如下。屬性未知的項目會被跳過             |

一枚會隨機出穿戴加成的戒指：

```json
{
  "item": "mypack:lucky_ring",
  "rolls": { "min": 1, "max": 1 },
  "affixes": [
    { "name": "Hardy", "attribute": "generic.maxHealth", "min": 2.0, "max": 4.0, "operation": 0, "slot": "worn" }
  ]
}
```

`slot` 設定相同的寶石，會以同樣方式透過插槽生效。該物品不能堆疊。

`affixes` 的每個項目接受：

| 鍵          | 必填 | 值                                                                      | 預設  | 作用                                                                         |
| ----------- | ---- | ----------------------------------------------------------------------- | ----- | ---------------------------------------------------------------------------- |
| `name`      | 否   | 文字，或語言鍵                                                          | 無    | 物品提示框中為它顯示的一行                                                   |
| `attribute` | 是   | 屬性名稱                                                                |       | 它改變的內容，例如 `generic.attackDamage` 或 `generic.maxHealth`             |
| `min`       | 否   | 數字                                                                    | `0`   | 它增加的最小值                                                               |
| `max`       | 否   | 數字                                                                    | `min` | 它增加的最大值。兩值相同則得到精確加成，否則在兩者之間隨機                   |
| `operation` | 否   | `0`、`1` 或 `2`                                                         | `0`   | `0` 加到屬性上，`1` 乘以其基礎值，`2` 乘以總值                               |
| `slot`      | 否   | `mainhand`、`offhand`、`head`、`chest`、`legs`、`feet`、`worn` 或 `any` | `any` | 物品必須處於哪個欄位，加成才會生效。`worn` 只在物品位於 Baubles 欄位時才計算 |
| `weight`    | 否   | int                                                                     | `1`   | 與其他項目相比的機率。同一物品的詞綴互不相同，按權重抽取                     |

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

| 鍵          | 必填 | 值                                                                      | 預設           | 作用                                                                                   |
| ----------- | ---- | ----------------------------------------------------------------------- | -------------- | -------------------------------------------------------------------------------------- |
| `item`      | 是   | 物品名稱，或 `id:meta`                                                  |                | 寶石，放在鐵砧的右格                                                                   |
| `name`      | 否   | 文字，或語言鍵                                                          | 寶石本身的名稱 | 寶石嵌入插槽後提示框所顯示的內容。省略時，提示框會以玩家語言顯示寶石物品本身的顯示名稱 |
| `attribute` | 是   | 屬性名稱                                                                |                | 寶石改變的內容                                                                         |
| `amount`    | 否   | 數字                                                                    | `0`            | 它增加的量                                                                             |
| `operation` | 否   | `0`、`1` 或 `2`                                                         | `0`            | 與詞綴相同                                                                             |
| `slot`      | 否   | `mainhand`、`offhand`、`head`、`chest`、`legs`、`feet`、`worn` 或 `any` | `any`          | 與詞綴相同，包含 `worn`                                                                |
| `levels`    | 否   | int                                                                     | `1`            | 嵌入寶石花費的經驗等級，最少為 1，且始終低於鐵砧的「過於昂貴」界線                     |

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

| 鍵            | 必填 | 值             | 預設     | 作用                                                                   |
| ------------- | ---- | -------------- | -------- | ---------------------------------------------------------------------- |
| `enchantment` | 是   | 附魔名稱       |          | 檔案針對哪個附魔                                                       |
| `off`         | 否   | 布林值         | `false`  | 為 `true` 時附魔台永遠不提供它；戰利品、交易與鐵砧仍然可以             |
| `weight`      | 否   | 整數，1 或以上 | 自身的值 | 相對其他附魔被選中的頻率；原版的從最稀有的 1 到 10                     |
| `minLevel`    | 否   | 整數，1 或以上 | 自身的值 | 附魔台提供的最低等級                                                   |
| `maxLevel`    | 否   | 整數，1 或以上 | 自身的值 | 附魔台提供的最高等級，可以超過該附魔自身的最高等級                     |
| `requires`    | 否   | 字串清單       | 無       | 必須全部存在的模組 ID、資料包命名空間或 `config:` 選項，否則略過該檔案 |

### 每種物品

```json
{
  "match": "minecraft:shears",
  "enchantable": true,
  "enchantability": 10,
  "enchantments": ["minecraft:efficiency", "minecraft:unbreaking"]
}
```

| 鍵               | 必填 | 值                                 | 預設             | 作用                                                                                             |
| ---------------- | ---- | ---------------------------------- | ---------------- | ------------------------------------------------------------------------------------------------ |
| `match`          | 是   | 物品名稱、`#` 加礦物辭典名，或 `*` |                  | 放在附魔台上的物品。物品名稱優先於礦物辭典名，礦物辭典名優先於 `*`；同類之間以最後載入的檔案為準 |
| `enchantable`    | 否   | 布林值                             | 原版             | `true` 讓附魔台接受原版拒絕的物品，`false` 則拒絕原版會接受的物品                                |
| `enchantability` | 否   | 整數，1 或以上                     | 物品自身的值     | 它接受附魔的能力：越高，抽到的附魔越強越多。原版的範圍是 1 到 25；鑽石工具為 10，金工具為 22     |
| `enchantments`   | 否   | 附魔名稱清單                       | 適合該物品的附魔 | 附魔台可以為它抽取的僅有附魔，不論它們原本是否適合該物品                                         |
| `requires`       | 否   | 字串清單                           | 無               | 必須全部存在的模組 ID、資料包命名空間或 `config:` 選項，否則略過該檔案                           |

被設為可附魔卻沒有自身附魔能力的物品，還需要 `enchantability`，否則永遠抽不到任何附魔。

### 整張附魔台

```json
{
  "enchantLevels": [5, 15, 30],
  "enchantCosts": [1, 2, 3],
  "lapisCosts": [1, 2, 3],
  "shelfCap": 20,
  "shelfPower": 1.5,
  "advancement": "mypack:enchanter_rite",
  "keepLapis": true
}
```

| 鍵                                                                          | 必填 | 值                       | 預設        | 作用                                                                                                                                                                                                                      |
| --------------------------------------------------------------------------- | ---- | ------------------------ | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `enchantLevels`                                                             | 否   | 3 個整數的清單，1 或以上 | 隨機值      | 每個欄位由上到下所要求的等級，取代隨機得出的等級；其附魔也依該等級抽取                                                                                                                                                    |
| `enchantCosts`                                                              | 否   | 3 個整數的清單，0 或以上 | `[1, 2, 3]` | 每個欄位被選中後拿走的等級                                                                                                                                                                                                |
| `lapisCosts`                                                                | 否   | 3 個整數的清單，1 或以上 | `[1, 2, 3]` | 每個欄位被選中後拿走的青金石，必須放在附魔台中                                                                                                                                                                            |
| `shelfCap`                                                                  | 否   | 整數，0 或以上           | `15`        | 最多計入多少個書架                                                                                                                                                                                                        |
| `shelfPower`                                                                | 否   | 0 到 16 的數             | `1`         | 每個書架算作多少，對總數四捨五入                                                                                                                                                                                          |
| `keepLapis`                                                                 | 否   | 布林值                   | `false`     | 為 `true` 時，放入附魔台的青金石在關閉介面後仍留在台中，顯示給下一位打開附魔台的玩家，附魔台被破壞時掉落。另一名玩家在別人已打開時再打開，會發現該欄位是空的。`false`：附魔台不保留青金石，關閉介面時青金石會退還給玩家。 |
| `advancement`                                                               | 否   | `namespace:path`         | 無          | 玩家使用此附魔台所必須擁有的進度。未滿足時，附魔點擊不會有任何反應                                                                                                                                                        |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf` | 否   | 與物品 `needs` 的鍵相同  | 無          | 狀態鍵，與物品的 `needs` 相同。未滿足時，附魔點擊不會有任何反應                                                                                                                                                           |
| `requires`                                                                  | 否   | 字串清單                 | 無          | 必須全部存在的模組 ID、資料包命名空間或 `config:` 選項，否則略過該檔案                                                                                                                                                    |

開啟 Quark's Matrix Enchanting 後，Quark 自己的附魔台會保留青金石，`keepLapis` 不生效。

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

| 鍵                    | 必填 | 值                  | 預設值  | 作用                                                                                                                                  |
| --------------------- | ---- | ------------------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------- |
| `bedSetsSpawn`        | 否   | 布林值              | `true`  | `false` 時，在床上睡覺不再移動玩家已有的重生點；床的介面改為顯示「設定重生點」按鈕。沒有有效重生點的玩家仍會獲得床                    |
| `bedSpawnByDay`       | 否   | 布林值              | `false` | `true` 時，白天使用床會把重生點設在那裡，除非玩家潛行。`false`：白天使用床不會在那裡設定重生點。僅當 `bedSetsSpawn` 為 `false` 時讀取 |
| `sleepShare`          | 否   | 0 到 100 之間的整數 | `100`   | 必須入睡才能跳過夜晚的計入玩家百分比；`0` 表示只要一人入睡即可                                                                        |
| `sleepLeavesOutBelow` | 否   | 整數 (Y)            | 無      | 站在此 Y 以下的清醒玩家不計入                                                                                                         |
| `sleepSays`           | 否   | 語言鍵或文字        | 無      | 有人入睡時發給該維度玩家的文字                                                                                                        |
| `wakeSays`            | 否   | 語言鍵或文字        | 無      | 夜晚尚未結束時有人離開床的文字                                                                                                        |
| `morningSays`         | 否   | 語言鍵或文字        | 無      | 睡覺跳過夜晚時的文字                                                                                                                  |
| `sleepSaysIn`         | 否   | `chat` 或 `bar`     | `chat`  | 三條文字顯示的位置：聊天或動作列                                                                                                      |

文字可使用 `%1$s` 玩家名稱、`%2$s` 入睡的玩家數、`%3$s` 計入的玩家數、`%4$s` 被排除的玩家數；早晨的文字會指出最後入睡的玩家之一。值可以是 RDPL 現成的鍵（`rdpl.sleep.asleep`、`rdpl.sleep.awake`、`rdpl.sleep.morning`）之一、整合包自己語言檔中的鍵，或照原樣顯示的純文字。

`bedSetsSpawn` 為 `false` 時，床的介面在床不是玩家的重生點時顯示「設定重生點」按鈕；是重生點時顯示藍色文字；玩家還沒有重生點、而這張床將成為重生點時顯示紅色文字；按鈕移動重生點之後顯示綠色文字。用 `/spawnpoint` 設定的重生點算作玩家已有的重生點。`bedSpawnByDay` 為 `true` 時，聊天會提示重生點已設定。客戶端沒有 RDPL 的玩家沒有按鈕，重生點仍留在原處。

環境中的 `rules.sleep` 設為 `false` 時，該維度完全無法睡覺（[環境](06-the-world-1.md#環境)）。

## 方塊掉落物

*合成、戰利品與交易*

`<namespace>/block_drops/*.json`

檔案名稱由你自行決定，只會讀取這個資料夾，多個檔案會疊加。

原版 1.12 的方塊沒有戰利品表，因此資源包可以為自己的方塊增加掉落物，卻無法更動石頭、礦石或其他模組的方塊。這項功能可以做到：一條規則指定一個方塊，以及玩家採集它時，在一般掉落物之外或取代一般掉落物的內容。

```json
{
  "block": "minecraft:stone",
  "meta": 0,
  "replace": false,
  "advancement": "mypack:deep_miner",
  "luckAtLeast": 1,
  "drops": [
    { "item": "minecraft:diamond", "count": "1-2", "chance": 0.05, "fortune": 1, "silkTouch": "never" },
    { "item": "minecraft:emerald", "silkTouch": "only" },
    { "experience": "2-4", "chance": 0.5 }
  ]
}
```

規則也可以執行腳本，與一般掉落物並列，或以腳本取代其內容。此規則執行一個帶有引數與共用引入檔的腳本檔，自身不擲出任何掉落物：

```json
{
  "block": "minecraft:stone",
  "scriptFile": "scripts/deep_stone.js",
  "args": { "tier": 2 },
  "include": ["scripts/common.js"]
}
```

| 鍵                                                                                                      | 必填         | 值                           | 預設    | 作用                                                                                                                                              |
| ------------------------------------------------------------------------------------------------------- | ------------ | ---------------------------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`                                                                                              | 否           | 字串清單                     | 無      | 必須存在的模組 ID、資料包命名空間或 `config:` 選項，與任何定義相同                                                                                |
| `block`                                                                                                 | 是           | 方塊 id                      |         | 規則所監看的方塊                                                                                                                                  |
| `meta`                                                                                                  | 否           | 整數                         | `-1`    | 僅限該方塊的這個中繼資料；`-1` 表示所有狀態                                                                                                       |
| `replace`                                                                                               | 否           | 布林值                       | `false` | `true`：在擲出這些掉落物之前，先丟棄常規掉落物。`false`：常規掉落物與這些掉落物一併保留                                                           |
| `advancement`                                                                                           | 否           | `namespace:path`             | 無      | 規則只對擁有該進度的玩家生效，因此同一個方塊在取得進度之前和之後可以掉落不同的東西                                                                |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf`, `dietAtLeast`, `dietCount` | 否           | 與配方鎖定相同               | 無      | 破壞方塊的玩家所需的狀態，依配方鎖定的方式檢查。沒有玩家的破壞永遠不會符合此條件                                                                  |
| `luckAtLeast`, `luckAtMost`                                                                             | 否           | 小數                         | 無      | 玩家的幸運（Luck）屬性必須至少或至多為此值。沒有玩家的破壞永遠不會符合此條件                                                                      |
| `once`                                                                                                  | 否           | 物件                         | 無      | 讓規則對每位玩家只生效一次。`per` 必須是 `player`，`grant` 為進度的 ID。規則只對尚未取得 `grant` 進度的玩家生效，並在規則執行後授予該進度。見下文 |
| `runs`                                                                                                  | 否           | 函數 ID                      | 無      | 每次規則生效時執行的函數，執行者為破壞方塊的玩家；沒有玩家時則在方塊處執行。沒有任何整合包提供的函數會記錄於日誌                                  |
| `where`                                                                                                 | 否           | 物件                         | 無      | `dimensions`、`environments`、`seasons`、`biomes` 與 `structures`，於方塊處檢查。省略則表示所有地方皆適用                                         |
| `when`                                                                                                  | 否           | 物件                         | 無      | 依與卡片 `when` 相同的鍵判斷這次破壞；省略時不做檢查                                                                                              |
| `script`                                                                                                | 否           | 文字                         | 無      | 以行內腳本文字取代 `scriptFile`，兩者不可並存。它會看到方塊的位置 `pos`，並與 `drops` 與 `state` 並列。回傳 `"cancel"` 會清除掉落物               |
| `scriptFile`                                                                                            | 否           | `scripts/<name>.js`          | 無      | 與 `script` 相同方式執行的腳本檔，取代它                                                                                                          |
| `args`                                                                                                  | 否           | 物件                         | 無      | 腳本以 `args` 讀取的值。不是物件的值會記錄於日誌並忽略                                                                                            |
| `include`                                                                                               | 否           | `scripts/<name>.js` 或其清單 | 無      | 會先執行的腳本檔，與腳本位於同一作用域                                                                                                            |
| `drops`                                                                                                 | 無腳本時必填 | 掉落物清單                   |         | 玩家破壞方塊時，每一項各自獨立擲出                                                                                                                |

每一項掉落物：

| 鍵           | 必填                    | 值                          | 預設     | 作用                                                                                                     |
| ------------ | ----------------------- | --------------------------- | -------- | -------------------------------------------------------------------------------------------------------- |
| `item`       | 是，除非有 `experience` | 物品 id                     |          | 掉落什麼，中繼資料寫作 `minecraft:dye:4`                                                                 |
| `experience` | 否                      | 數字或 `low-high`           |          | 取代物品，以經驗球的形式掉落相應的經驗值，在範圍內均勻擲出。`chance` 和 `silkTouch` 的適用方式與物品相同 |
| `count`      | 否                      | 數字或 `low-high`           | `1`      | 掉落多少，在範圍內均勻擲出                                                                               |
| `chance`     | 否                      | 浮點數                      | `1.0`    | 掉落發生的機率，`0.05` 即破壞二十次出現一次                                                              |
| `fortune`    | 否                      | 整數                        | `0`      | 工具上每一級幸運，最多額外增加這麼多                                                                     |
| `silkTouch`  | 否                      | `either`、`only` 或 `never` | `either` | 掉落是否需要絲綢之觸工具、是否拒絕這類工具，或是不在意                                                   |

規則只處理玩家的採集；爆炸、活塞和生物破壞不會擲出任何東西。同一方塊的多條規則會全部生效，其中任何一條的 `replace` 都會先清除一般掉落物。

`when` 也接受 `script` 成員。只含腳本、沒有掉落物的規則是合法的。腳本會在 `runs` 函數之後執行，回傳 `"cancel"` 的腳本會清除該次破壞的掉落物。完整的腳本規範見[任何定義中的腳本](09-control-1.md#任何定義中的腳本)。

**方塊中的標籤。** 在礦物辭典名稱前面加上 `#`，例如 `"#oreIron"`，規則就會套用到礦物辭典中帶有該名稱物品的每一個方塊。含有冒號的名稱，例如 `"#forge:ores/iron"`，會在存在對應的礦物辭典名稱時轉換為它。若該版本沒有此礦物辭典名稱，或名稱下沒有任何成員，會記錄於日誌並忽略該檔案。`meta` 仍然套用於相符的方塊。成員在首次需要規則時計算，重新載入後再計算一次。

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
  "replant": true,
  "age": 7,
  "advancement": "mypack:farmer"
}
```

| 鍵                                                                                                      | 必填 | 值             | 預設                   | 作用                                                                                 |
| ------------------------------------------------------------------------------------------------------- | ---- | -------------- | ---------------------- | ------------------------------------------------------------------------------------ |
| `crops`                                                                                                 | 是   | 方塊 ID 清單   |                        | 右鍵即可收穫的作物方塊，原版或資源包的皆可。沒有任何東西註冊的方塊會被略過並寫入日誌 |
| `age`                                                                                                   | 否   | int            | 該方塊允許的最大 `age` | 檔案內所有作物視為成熟的年齡                                                         |
| `replant`                                                                                               | 否   | boolean        | `true`                 | `true`：作物原地回到年齡 0。`false`：掉落後作物被移除                                |
| `advancement`                                                                                           | 否   | 文字           | 無                     | 玩家讓此檔案對其生效所需擁有的進度。沒有它，此檔案對所有人生效                       |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf`, `dietAtLeast`, `dietCount` | 否   | 與配方鎖定相同 | 無                     | 玩家讓此檔案對其生效所需的狀態，依配方鎖定的方式檢查                                 |
| `requires`                                                                                              | 否   | 字串清單       | 無                     | 必須存在的模組 ID、資源包命名空間或 `config:` 選項，與所有定義相同                   |

任何帶有整數 `age` 屬性的方塊都可以列入。未成熟的作物、潛行的玩家、旁觀者，以及不具備 `advancement` 或狀態條件的玩家，仍依一般右鍵處理。收穫會先觸發方塊破壞事件，因此領地、區域與腳本都可以拒絕它；它同樣會計入方塊破壞的統計，並消耗破壞方塊所需的飢餓值。掉落物與破壞該作物時相同，會套用手持工具的時運以及「方塊掉落」下的所有規則；重新種植時，若掉落物中有該作物的種子，就會取出一顆。村民的 `harvestFarmland` 任務是獨立的，維持不變。

## 礦脈連鎖挖掘

*合成、戰利品與交易*

`<namespace>/veins/*.json`

檔案名稱由你自行決定，只會讀取這個資料夾，多個檔案會疊加。

用鎬子挖礦石，通常只會破壞那一個方塊。這裡的檔案會指定一組方塊和能一次挖完它們的工具：生存模式下的玩家用主手中的某個工具破壞組內方塊時，與它相鄰的同類方塊也會由近到遠一併破壞，直到達到上限。沒有檔案時一切照舊；想把選擇權交給玩家的資源包，可以在 `requires` 中加入 `config:` 項目，做法與「資源包選項」一節相同。

```json
{
  "requires": [],
  "blocks": ["minecraft:coal_ore", { "block": "minecraft:log", "meta": 0 }],
  "tools": ["minecraft:iron_pickaxe", "minecraft:diamond_pickaxe"],
  "limit": 16,
  "hunger": 0.5,
  "advancement": "mypack:found_ore"
}
```

| 鍵                                                                                                      | 必填 | 值                                                                               | 預設  | 作用                                                                              |
| ------------------------------------------------------------------------------------------------------- | ---- | -------------------------------------------------------------------------------- | ----- | --------------------------------------------------------------------------------- |
| `blocks`                                                                                                | 是   | 方塊 ID 清單，寫法與硬度群組相同：1.12.2 用 `meta`，1.20.1 及以後用 `properties` |       | 方塊組。同一條礦脈只含同一種方塊，組內兩種不同的方塊不會連在一起                  |
| `tools`                                                                                                 | 是   | 物品 ID 清單，1.12.2 中為 `modid:item:meta`                                      |       | 第一個方塊被破壞時持在主手中的工具。不存在的物品會被略過並寫入日誌                |
| `limit`                                                                                                 | 否   | int，1 到 256                                                                    | `16`  | 除第一個方塊外最多破壞的方塊數                                                    |
| `hunger`                                                                                                | 否   | float，0 或更大                                                                  | `0.1` | 每多破壞一個方塊消耗的飢餓點數。1 點相當於 4 點消耗度。第一個方塊照常消耗原版的量 |
| `advancement`                                                                                           | 否   | 文字                                                                             | 無    | 玩家必須擁有的進度，該組才對其生效。不填則對所有人生效                            |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf`, `dietAtLeast`, `dietCount` | 否   | 與配方鎖定相同                                                                   | 無    | 玩家讓此群組對其生效所需的狀態，依配方鎖定的方式檢查。假玩家永遠不會連鎖挖掘      |
| `requires`                                                                                              | 否   | 字串清單                                                                         | 無    | 必須存在的模組 ID、資源包命名空間或 `config:` 選項，與所有定義相同                |

相鄰指面、稜或角相接，所以一個方塊有 26 個鄰居。只在生存模式下生效：創造和旁觀模式的玩家仍只破壞一個方塊。工具損壞或玩家飽食度降到 0 時停止。每個額外方塊都會掉落平常的戰利品，會計入手持工具的幸運以及「方塊掉落」一節的所有規則，並讓工具磨損一次。對硬度群組保留的方塊不會生效。這只是伺服器端的資源包資料，客戶端無需任何東西。沒有任何有效方塊或工具的檔案會被忽略並寫入一行錯誤日誌。

## 下落方塊柱

*合成、戰利品與交易*

`<namespace>/columns/*.json`

檔案名稱由你自行決定，只會讀取這個資料夾，多個檔案會疊加。

玩家破壞一個方塊時，緊貼其上方、已列出的下落方塊（沙礫、沙子）會連續一併被破壞，直到達到上限。每個方塊各自觸發一次破壞事件，所以領地保護等外掛可以阻止它。無論手持什麼，方塊柱都不會消耗工具耐久，也不受幸運、絲綢之觸、熔煉和飢餓影響。

```json
{
  "blocks": ["minecraft:gravel", {"block": "minecraft:sand", "meta": 0}],
  "limit": 256,
  "includeSelf": false,
  "unlessSneaking": false,
  "alternate": {"item": "minecraft:flint", "chance": 0.1},
  "dropRules": true,
  "advancement": "mypack:found_gravel"
}
```

| 鍵                                                                                                      | 必填 | 值                                                                               | 預設    | 作用                                                                                                                             |
| ------------------------------------------------------------------------------------------------------- | ---- | -------------------------------------------------------------------------------- | ------- | -------------------------------------------------------------------------------------------------------------------------------- |
| `requires`                                                                                              | 否   | 字串清單                                                                         | 無      | 必須已載入的模組 ID，與其他地方相同。                                                                                            |
| `blocks`                                                                                                | 是   | 方塊 ID 清單，寫法與硬度群組相同：1.12.2 用 `meta`，1.20.1 及以後用 `properties` |         | 方塊比對，寫法與礦脈連鎖挖掘的 `blocks` 相同。                                                                                   |
| `limit`                                                                                                 | 否   | int，1 到 256                                                                    | `256`   | 被破壞方塊上方最多清除的方塊數。                                                                                                 |
| `includeSelf`                                                                                           | 否   | bool                                                                             | `false` | `true`：破壞清單中的方塊也會清除其上方的清單方塊。`false`：只清除被破壞的那一個方塊。                                            |
| `unlessSneaking`                                                                                        | 否   | bool                                                                             | `false` | `true`：潛行的玩家只破壞這一個方塊。`false`：潛行與否沒有差別。                                                                  |
| `alternate`                                                                                             | 否   | 含 `item` 與 `chance`（0 到 1）的物件                                            | 無      | 柱中每個方塊在擲骰成功時掉落 `item`，失敗時掉落其自身的方塊物品。不填則每個方塊以幸運 0 掉落平常的戰利品。                       |
| `dropRules`                                                                                             | 否   | 布林值                                                                           | `false` | `true` 時，每個柱狀方塊的掉落物都會經過「方塊掉落物」下的每條規則，與作物收穫相同。`false`：這些規則不會套用於柱狀方塊的掉落物。 |
| `advancement`                                                                                           | 否   | 文字                                                                             | 無      | 玩家讓此檔案對其生效所需擁有的進度。沒有它，此檔案對所有人生效。                                                                 |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf`, `dietAtLeast`, `dietCount` | 否   | 與配方鎖定相同                                                                   | 無      | 玩家讓此檔案對其生效所需的狀態，依配方鎖定的方式檢查。                                                                           |

假玩家從不觸發方塊柱，創造模式的玩家不會獲得掉落物。檔案會疊加，使用第一個其方塊包含被破壞方塊上方那個方塊的檔案。載入時日誌寫入 `Loaded N falling column group(s)`，而指定了未註冊方塊或 `alternate` 有誤的檔案會寫入一條錯誤日誌。

## 樹葉消失

*合成、戰利品與交易*

`<namespace>/leaf_decay/*.json`

檔案名稱由你自行決定，只會讀取這個資料夾，一個檔案寫一條規則，多個檔案會疊加。

當原木或其他支撐樹葉的方塊被移除時，周圍 4 格內規則所涵蓋的樹葉會被標記為將要消失，並在 `minTicks` 與 `maxTicks` 之間的隨機延遲後安排一次消失刻，而不必等待原版的隨機刻。樹葉是否真的掉落，之後由原版自身的消失判定決定：仍與原木相連的樹葉會保留，玩家放置的樹葉則永遠不會被觸碰。

```json
{
  "blocks": ["minecraft:leaves", "minecraft:leaves2"],
  "tag": ["#treeLeaves"],
  "except": {"blocks": [{"block": "minecraft:leaves2", "meta": 1}]},
  "dimensions": ["overworld"],
  "minTicks": 10,
  "maxTicks": 60
}
```

| 鍵           | 必填   | 值                                                                               | 預設     | 作用                                                                                 |
| ------------ | ------ | -------------------------------------------------------------------------------- | -------- | ------------------------------------------------------------------------------------ |
| `requires`   | 否     | 字串清單                                                                         | 無       | 必須已載入的模組 ID，與其他地方相同。                                                |
| `blocks`     | 三選一 | 方塊 ID 清單，寫法與硬度群組相同：1.12.2 用 `meta`，1.20.1 及以後用 `properties` |          | 規則涵蓋的樹葉方塊，寫法與下落方塊柱的 `blocks` 相同。                               |
| `tag`        | 三選一 | 字串清單                                                                         |          | 以 `#` 開頭的礦物辭典名稱，例如 `#treeLeaves`。也接受方塊 ID。名稱在首次使用時讀取。 |
| `all`        | 三選一 | bool                                                                             | `false`  | 為 true 時，涵蓋所有可能消失的樹葉方塊。                                             |
| `except`     | 否     | 含 `blocks` 和 `tag` 的物件                                                      | 無       | 即使上面的鍵列出了，規則也不涵蓋的樹葉，寫法相同。                                   |
| `dimensions` | 否     | 維度 ID 或名稱清單                                                               | 所有維度 | 規則生效的維度，以 ID 或名稱填寫，例如 `-1` 或 `the_nether`。                        |
| `minTicks`   | 否     | int，1 到 1200                                                                   | `10`     | 樹葉消失刻之前的最短延遲。                                                           |
| `maxTicks`   | 否     | int，1 到 1200                                                                   | `60`     | 最長延遲，不能小於 `minTicks`。                                                      |

一條規則至少需要 `blocks`、`tag`、`all` 之一；三者都沒有的檔案會寫入一條錯誤日誌並被忽略，`maxTicks` 小於 `minTicks` 的檔案同樣如此。依檔案順序，第一條涵蓋該樹葉與維度且未將其排除的規則決定延遲。只涵蓋原版允許消失的樹葉，且只在已載入的區塊內。覆寫了 `updateTick` 的模組樹葉方塊，每次觸發會多得到一次刻，而 Dynamic Trees 的樹葉永遠不會被觸碰，即使檔案列出了它。這是伺服器端的資料包內容，客戶端不需要任何東西；沒有檔案時不會有額外開銷，樹葉的行為與現在一樣。載入時日誌寫入 `Loaded N leaf decay rule(s)`，而既沒有指定已註冊方塊也沒有指定標籤的檔案會寫入 `Leaf decay <key> names no registered blocks, ignoring it`。

## 樹木生長規則

*合成、戰利品與交易*

`<namespace>/tree_growth/*.json`

一條規則會把樹木生長交給並非你的樹苗：原版樹苗或其他模組的樹苗。它與[樹苗](03-blocks-and-items-1.md#樹苗)一節中 `sapling` 方塊的生長鍵相同，且不註冊任何東西。檔案名稱由你自行決定，只會讀取這個資料夾，多個檔案會疊加。

```json
{
  "saplings": ["minecraft:sapling:0", { "block": "minecraft:sapling", "meta": 2 }, "#treeSapling"],
  "chance": 0.2,
  "light": 9,
  "trees": [
    { "vanilla": "minecraft:sapling:2", "weight": 2 },
    { "own": true }
  ],
  "growBy": "chance",
  "bonemeal": "step"
}
```

| 鍵                     | 必填 | 值                | 預設                       | 作用                                                                                                                                                                                                                                                                |
| ---------------------- | ---- | ----------------- | -------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `saplings`             | 是   | 一個目標或清單    |                            | 規則接受的樹苗狀態。目標寫成 `"minecraft:sapling:0"`（方塊，再接 meta）、`{ "block": "minecraft:sapling", "meta": 2 }`，或 `"#treeSapling"`，即礦物辭典名稱，依方塊的物品及其掉落物的 meta 比對。當兩條規則比對到同一個狀態時，先載入的那條生效，另一條寫入一條警告 |
| `chance`               | 否   | `0` 到 `1` 的數字 | 無：由方塊自己的隨機刻決定 | 隨機刻或生長刻計入的機率，`0.2` 即五分之一。給定時，RDPL 會取代方塊自己決定樹苗的隨機刻                                                                                                                                                                             |
| `light`                | 否   | 整數，同樹苗一節  | 無：由方塊自己的隨機刻決定 | 給定時，RDPL 會取代方塊自己決定樹苗的隨機刻                                                                                                                                                                                                                         |
| 樹苗一節中的其他生長鍵 | 否   | 同樹苗一節        | 同樹苗一節                 | `trees`、`steps`、`blocked`、`growBy`、`stepTicks`、`catchUp`、`catchUpLimit`、`bonemeal`、`bonemealTicks`、`bonemealChecks`、`biomes`、`needsSky`、`needsWater` 與 `waterRange` 在這裡的作用與樹苗相同                                                             |

沒有 `trees` 時，規則只改變它其他鍵所改變的部分。除了 `saplings` 之外沒有其他鍵的規則，會寫入一條警告且不做任何事。

規則從不讀取 `stages`、`soil`、`log`、`leaves`、`height`、`structure` 或 `structures`：由方塊自己的階段、生存判定與自己的樹決定這些。若規則指向你的某個 RDPL `sapling` 方塊，該規則會被跳過並寫入一條警告，因為該方塊自己的 JSON 就是它的規則。被比對到、既不能用骨粉、也不接受隨機刻的方塊會被跳過並寫入一條警告，因為 RDPL 無法讓它開始生長。

Dynamic Trees 樹苗永遠交給 Dynamic Trees 處理。指向它們的規則會被跳過，日誌也會說明。

以機率與隨機刻生長，需要 randomTickSpeed 大於 0；為 0 時，這類生長都不會發生。由世界生成或結構放置、並在 `time` 規則下的樹苗，只會從隨機刻開始，因此在 randomTickSpeed 為 0 時它會等待，而玩家種下的樹苗仍會生長。

## 花朵擴散

*合成、戰利品與交易*

`<namespace>/flower_spreads/*.json`

檔案名稱由你自行決定，只會讀取這個資料夾，多個檔案會疊加。

在草上使用骨粉會長出高草以及該生態域自帶的花。這裡的檔案會在方塊周圍加上你指定的花，可以來自任何模組，無論是玩家還是發射器使用骨粉都會生效。原版的生長照常進行，這些花會加在它之上。花永遠不會放在使用骨粉者無法放置的位置上：拒絕其放置的領地，或 `places` 清單排除該花的區域，都會略過該位置。沒有檔案時不會有任何變化；若整合包希望由玩家自己選擇，就在 `requires` 中加入 `config:` 項目，詳見資源包選項。

```json
{
  "on": ["minecraft:grass"],
  "flowers": ["minecraft:red_flower:1", {"block": "minecraft:yellow_flower"}],
  "oreDict": ["flowerCustom"],
  "everyMod": false,
  "radius": 3,
  "count": 4
}
```

| 鍵         | 必填 | 值                                                                               | 預設                                                                  | 作用                                                                                                                    |
| ---------- | ---- | -------------------------------------------------------------------------------- | --------------------------------------------------------------------- | ----------------------------------------------------------------------------------------------------------------------- |
| `requires` | 否   | 字串清單                                                                         | 無                                                                    | 必須已載入的模組 ID，或 `config:` 選項，與其他地方相同。                                                                |
| `on`       | 否   | 方塊 ID 清單，寫法與硬度群組相同：1.12.2 用 `meta`，1.20.1 及以後用 `properties` | `minecraft:grass`（1.12.2），`minecraft:grass_block`（1.20.1 及以後） | 使用骨粉的方塊。骨粉能催生的任何方塊都可以，例如作物。                                                                  |
| `flowers`  | 否   | 方塊 ID 清單，可帶 `meta` 或 `properties`                                        | 無                                                                    | 要放置的花。不帶 `meta` 或 `properties` 的方塊會放置其任一狀態。                                                        |
| `oreDict`  | 否   | 礦物辭典名稱清單（僅 1.12.2）                                                    | 無                                                                    | 註冊在這些礦物辭典名稱下的每個方塊都會加入花的清單。                                                                    |
| `tag`      | 否   | 方塊標籤清單（1.20.1 及以後）                                                    | 無                                                                    | 這些標籤中的每個方塊都會加入花的清單。                                                                                  |
| `everyMod` | 否   | bool                                                                             | `false`                                                               | 為 true 時，加入每個模組的每種花：1.12.2 為每個花方塊，1.20.1 及以後為 `minecraft:small_flowers` 標籤，但不含凋零玫瑰。 |
| `radius`   | 否   | int，1 到 8                                                                      | `3`                                                                   | 花可以在方塊周圍多遠的圓形範圍內放置。                                                                                  |
| `count`    | 否   | int，1 到 64                                                                     | `4`                                                                   | 每次使用骨粉最多放置的花數。                                                                                            |

花只會放在空氣中，位於所用方塊地面高度之上一格，或其上下一格的位置，並且只放在該花能夠存活的地方，絕不會放在所用方塊正上方的方塊中。花的清單在每次使用時重新讀取，因此其他模組稍後填入的標籤和礦物辭典名稱同樣生效。檔案會疊加，使用第一個 `on` 包含該方塊的檔案。檔案至少需要 `flowers`、`oreDict`、`tag` 或 `everyMod` 之一。載入時日誌寫入 `Loaded N flower spread rule(s)`；沒有註冊 `on` 方塊或沒有花來源的檔案會寫入錯誤日誌並被忽略。在 1.20.1 及以後，使用 `oreDict` 的檔案會寫入警告，建議改用 `tag`。這是伺服器端資料，客戶端無需任何內容。

## 搬運

*合成、戰利品與交易*

`<namespace>/carries/*.json`

檔案名稱由你自行決定，只會讀取這個資料夾，多個檔案會疊加。

潛行並以空的主手右鍵，會拿起清單中的方塊或生物；潛行時右鍵方塊，會把它放回被點擊的那一面。搬運中的方塊保留其方塊實體資料，搬運中的生物保留其全部實體資料。搬運者以一半速度移動，動作列會顯示正在搬運的東西。所搬之物會在重新連線後保留於玩家資料中，死亡後也會保留，除非 `onDeath` 另有設定。動作列訊息以完成的文字送出，因此沒有安裝此模組的客戶端也能讀取。

```json
{
  "requires": ["config:enableCarrying"],
  "blocks": ["minecraft:chest", "minecraft:furnace", { "block": "mypack:crate", "meta": 2 }],
  "mobs": ["minecraft:cow", "minecraft:sheep"],
  "advancement": "mypack:strong_back",
  "onDeath": "drop",
  "includeVariants": true
}
```

| 鍵                                                                                                      | 必填 | 值                        | 預設    | 作用                                                                                                                                                                                       |
| ------------------------------------------------------------------------------------------------------- | ---- | ------------------------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `advancement`                                                                                           | 否   | 文字                      | 無      | 玩家撿取此檔案所列物品所需擁有的進度。沒有它，此檔案對所有人生效                                                                                                                           |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf`, `dietAtLeast`, `dietCount` | 否   | 與配方鎖定相同            | 無      | 玩家撿取此檔案所列物品所需的狀態，依配方鎖定的方式檢查。缺少它的玩家會收到一般的拒絕訊息                                                                                                   |
| `onDeath`                                                                                               | 否   | `keep`、`drop`、`release` | `keep`  | 攜帶者死亡時，所攜帶的內容如何處理。`keep`：留在玩家的資料中。`drop`：方塊以物品掉落，生物則被放走。`release`：方塊放在玩家死亡的位置；若該位置已被占用，則以物品掉落，生物同樣被放走      |
| `blocks`                                                                                                | 否   | 方塊 ID 或比對物件的列表  | 無      | 可以搬運的方塊，來自原版或資料包。每個條目的寫法與礦脈連鎖挖掘的 `blocks` 條目相同：一個 ID、`modid:block:meta`，或帶 `block` 和 `meta` 的物件。沒有任何東西註冊的方塊會被跳過並記一行日誌 |
| `mobs`                                                                                                  | 否   | 實體 ID 清單              | 無      | 可以搬運的生物，依實體 ID 指定，原版或資源包中的都可以。沒有任何東西註冊的 ID 會被略過，並在記錄檔中記一行                                                                                 |
| `includeVariants`                                                                                       | 否   | 布林值                    | `false` | `true`：此檔案中列出的生物，也涵蓋以其為基礎的實體變體。`false`：只搬運完全相符的 ID。                                                                                                     |
| `requires`                                                                                              | 否   | 字串清單                  | 無      | 必須存在的模組 ID、資源包命名空間或 `config:` 選項，與所有定義相同                                                                                                                         |

只能寫 ID，不能用標籤。門、高大的植物和床這類兩格結構無法搬運，受保護的方塊和硬度低於 0 的方塊也不能。拿起生物時，騎乘者會被甩下，拴繩不作特殊處理，搬運者身上不會繪製任何東西。搬運的資料在遊戲升級時不會經過資料修復，方塊或生物已無法解析的搬運狀態會被清除，並在記錄檔中記一行錯誤。帶有儲存介面的資源包生物，在潛行時會被拿起，而不是開啟介面。

## 成對的門

*合成、戰利品與交易*

`<namespace>/paired_doors/*.json`

檔名由你自定，只讀取該資料夾，多個檔案會疊加生效。

緊挨著另一扇門、且鉸鏈鏡像對稱的門會一起移動。玩家使用其中一扇門、紅石訊號改變它、或生物開關它時，另一扇門會隨之開關，使雙開門的行為像一扇門。沒有檔案時不會有任何變化；若資源包希望配對由玩家選擇，就在 `requires` 中加入 `config:` 項目，見資源包選項。

```json
{
  "requires": [],
  "blocks": ["minecraft:wooden_door", {"block": "mypack:gate_door"}],
  "all": false,
  "unlessSneaking": true,
  "mobs": false
}
```

| 鍵               | 必填 | 值                                | 預設    | 作用                                                                                                                                                        |
| ---------------- | ---- | --------------------------------- | ------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`       | 否   | 字串清單                          | 無      | 必須存在的模組 id、資源包命名空間或 `config:` 選項，與其他地方相同。                                                                                        |
| `blocks`         | 否   | 方塊 ID 清單，或帶 `block` 的物件 | 無      | 本規則涵蓋的門。只能寫 ID：門的中繼資料只保存朝向和開啟狀態，不保存種類，因此無法藉此挑出某一種門。規則需要 `blocks` 或 `all`，否則會記錄一條錯誤並被忽略。 |
| `all`            | 否   | 布林值                            | `false` | 為 true 時，所有模組的所有門都計入，無需清單。                                                                                                              |
| `unlessSneaking` | 否   | 布林值                            | `true`  | `true`：潛行中的玩家只移動他所使用的那扇門。`false`：潛行與否沒有差別。                                                                                     |
| `mobs`           | 否   | 布林值                            | `false` | `true`：由生物、指令或其他模組程式碼改變的門也會移動其配對門。`false`：維持現有行為，此類門只會移動自己。                                                   |

兩扇門成對的條件是：配對門緊挨著該門、鉸鏈鏡像對稱且朝向相同、受同一規則涵蓋、處於變化前該門所處的開關狀態，並且可以用手以同樣方式開啟。鐵門只與鐵門配對，跟隨紅石和生物，但手動點擊從不移動它。任一門上的紅石訊號會同時移動兩扇門；被紅石供電的配對門永遠不會被它的配對門關上。在 1.12.2 中，所有非玩家點擊、非紅石的變化都視為生物變化，只有 `mobs` 為 true 時配對門才會跟隨。點擊只有在玩家依宣告規則可以使用兩扇門時才會移動配對門；紅石或生物變化只有在兩扇門的宣告擁有者相同時才會移動它。位於某個區域且該區域的 `opens` 清單拒絕此門的配對門，不會被移動，無論是誰改變了第一扇門。配對門在被移動之前，會為其位置觸發腳本事件 `block_interact`，若腳本取消該事件，配對門就維持原狀。假玩家從不移動配對門，活板門和柵欄門不包括在內。載入時會記錄 `Loaded N paired door rule(s)`，指向未註冊方塊的檔案會記錄一行錯誤並被忽略。1.12.2 沒有 `tag` 鍵；標籤從 1.20.1 開始才有。

## 發射器行為

*合成、戰利品與交易*

`<namespace>/dispenser_behaviors/*.json`

檔案的路徑只在記錄中標示它，其他地方不會讀取，所以多個檔案會疊加。

決定發射器對物品的處理方式。檔案包含一個物件或物件清單，每個物件對應一種物品。

```json
[
  { "item": "mypack:bomb", "action": "shoot", "entity": "mypack:bomb", "speed": 1.4, "inaccuracy": 2.0 },
  { "item": "mypack:sapling_pod", "action": "place", "block": "minecraft:sapling:1" },
  { "item": "mypack:dust", "action": "none", "requires": ["mypack"] }
]
```

| 鍵           | 類型    | 預設值         | 作用                                                                                                       |
| ------------ | ------- | -------------- | ---------------------------------------------------------------------------------------------------------- |
| `item`       | 物品 id | 無             | 發射器處理的物品，寫成 `命名空間:名稱`。找不到的物品會記錄一行，包含檔案名稱與 id，該項會被略過。          |
| `action`     | 文字    | 無             | 以下動作之一。無法辨識的動作會記錄一行，包含檔案名稱，並略過該項。                                         |
| `block`      | 方塊 id | 物品自己的方塊 | 僅限 `place`。放在發射器前方的方塊，寫成 `命名空間:名稱` 或 `命名空間:名稱:meta`。找不到的方塊會略過該項。 |
| `entity`     | 實體 id | 無             | 僅限 `shoot`，必填。在發射器前方生成的實體。無法辨識或未設定的 id 會略過該項。                             |
| `speed`      | 數字    | `1.1`          | 僅限 `shoot`。實體離開發射器的速度。                                                                       |
| `inaccuracy` | 數字    | `6.0`          | 僅限 `shoot`。射出的實體可以偏離正前方的程度。`0` 會直線飛行。                                             |
| `requires`   | 清單    | 無             | 此項要生效時必須全部載入的資源包 id。                                                                      |

| 動作    | 發射器的行為                                                                                                   |
| ------- | -------------------------------------------------------------------------------------------------------------- |
| `drop`  | 吐出一個物品，與原版對沒有行為的物品相同。                                                                     |
| `place` | 若前方的位置可以被取代（例如空氣），就在那裡放置方塊，並消耗一個物品。否則掉落該物品。                         |
| `shoot` | 在前方生成實體，沿發射器面向的方向移動，並消耗一個物品。                                                       |
| `fluid` | 在前方放置物品所含的流體，如同裝滿的桶，並將空容器留在格子中。若沒有流體，或沒有可以取代的位置，則掉落該物品。 |
| `none`  | 不做任何事，並保留該堆物品。發射器會播放失敗的點擊聲。                                                         |

此項會取代物品原有的任何行為，包括資源包物品自己的行為。每次重新載入都會先還原遊戲原本的行為，所以拿掉檔案後就會恢復。

## 活塞轉換

*合成、戰利品與交易*

`<namespace>/piston_conversions/*.json`

檔案的路徑只在記錄中標示它，其他地方不會讀取，所以多個檔案會疊加。

在活塞推動方塊時，把它轉換成另一個方塊：方塊移動一格，並以新方塊的樣子落下。檔案包含一個物件或物件清單，每個物件對應一種方塊。

```json
[
  { "block": "minecraft:cobblestone", "becomes": "minecraft:stone" },
  { "block": "minecraft:stone:1", "becomes": "minecraft:stone:2" },
  { "block": "mypack:raw_clay", "becomes": "mypack:pressed_clay", "requires": ["mypack"] }
]
```

| 鍵         | 類型    | 預設值 | 作用                                                                                                                                  |
| ---------- | ------- | ------ | ------------------------------------------------------------------------------------------------------------------------------------- |
| `block`    | 方塊 id | 無     | 會被推動轉換的方塊。`命名空間:名稱` 涵蓋該種方塊的所有狀態；`命名空間:名稱:meta` 只涵蓋該中繼資料。找不到的方塊會記錄一行並略過該項。 |
| `becomes`  | 方塊 id | 無     | 方塊落下後變成的方塊，寫成 `命名空間:名稱` 或 `命名空間:名稱:meta`。必填；找不到的方塊或未設定時，會記錄一行並略過該項。              |
| `requires` | 清單    | 無     | 此項要生效時必須全部載入的資源包 id。                                                                                                 |

只有推動會觸發轉換：黏性活塞拉回方塊時，方塊保持原狀。帶有中繼資料的規則優先於整種方塊的規則；若兩個項目指定同一方塊，最後讀到的那個生效。活塞會破壞而不是移動的方塊（例如花）以及被推著走的物品不會被轉換。方塊在移動時就會顯示新的外觀，在推動途中儲存的世界會保留新方塊。在玩家沒有該資源包的伺服器上，他們會看到舊方塊移動，落下後才看到新方塊。每次重新載入都會從沒有規則開始，所以拿掉檔案後轉換就會停止。載入時會記錄 `Loaded N piston conversion(s)`。

## 世界中的物品轉換

*合成、戰利品與交易*

`<namespace>/item_in_fluid/*.json`、`<namespace>/burn_conversions/*.json`

檔案的路徑只在記錄中標示它，其他地方不會讀取，所以多個檔案會疊加。

掉落的物品會在流體中停留一段時間後變成另一個物品，或在著火的那一刻變成另一個物品。每個檔案包含一個轉換。

`item_in_fluid` 檔案：

```json
{ "item": "minecraft:sand", "fluid": "water", "becomes": { "item": "minecraft:clay_ball", "count": 2 }, "ticks": 40 }
```

`burn_conversions` 檔案：

```json
{ "item": "minecraft:log:*", "becomes": { "item": "minecraft:coal:1" }, "requires": ["mypack"] }
```

| 鍵         | 類型     | 預設值 | 作用                                                                                                                                                                 |
| ---------- | -------- | ------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `item`     | 物品 id  | 無     | 會轉換的掉落物品，寫成 `命名空間:名稱`、`命名空間:名稱:meta`，或 `命名空間:名稱:*`（所有中繼資料）。找不到的物品會記錄一行（包含檔案名稱與 id），並略過該檔案。      |
| `fluid`    | 流體名稱 | 無     | 僅限 `item_in_fluid`，必填。物品必須泡在其中的流體：`water`、`lava`、Forge 流體的名稱或其方塊的 id。流動與靜止的流體都算。與任何可放置流體都不符的名稱會略過該檔案。 |
| `ticks`    | 數字     | `20`   | 僅限 `item_in_fluid`。物品必須停留在流體中的遊戲刻數（每秒 20 刻）。離開流體後會從頭計算。                                                                           |
| `becomes`  | 物件     | 無     | 必填。物品轉換成的結果，使用以下的鍵。                                                                                                                               |
| `requires` | 清單     | 無     | 此檔案要生效時必須全部載入的資源包 id。                                                                                                                              |

| `becomes` 的鍵 | 類型    | 預設值 | 作用                                                                                     |
| -------------- | ------- | ------ | ---------------------------------------------------------------------------------------- |
| `item`         | 物品 id | 無     | 結果物品，寫成 `命名空間:名稱` 或 `命名空間:名稱:meta`；需要時在後面加上大括號內的 NBT。 |
| `count`        | 數字    | `1`    | 每個輸入物品產生的結果數量。                                                             |

掉落堆中的每個物品都會轉換：16 個沙子、`count` 為 2，會得到 32 個黏土球。結果物品佔據原掉落物的位置，放不進一組的部分會以更多組的形式掉落在旁邊。當兩個檔案在同一流體中轉換同一物品時，先讀到的那個生效。

燃燒轉換會在任何火焰傷害發生時觸發：岩漿、火焰方塊、燃燒的流體，或已經著火的物品。結果物品不會燒毀。它會在岩漿或火焰中完好無損地躺著，直到被撿起、消失，或其區塊卸載；之後就會像其他物品一樣燒毀。火焰傷不到的物品（有 `fireResistant` 的）只會在火焰方塊中轉換，因為岩漿對它沒有傷害。

岩漿會在兩刻內摧毀物品，所以 `lava` 的 `item_in_fluid` 檔案需要 `ticks` 為 1、一個有 `fireResistant` 的輸入，或改用燃燒轉換。

在流體中停留的時間不會被儲存：若物品在轉換前其區塊就卸載了，它會重新開始計時。這兩個資料夾在每次重新載入時都會重新讀取。

## 爆炸轉換

*合成、戰利品與交易*

`<namespace>/explosion_conversions/*.json`

檔案的路徑只在記錄中標示它，其他地方不會讀取，所以多個檔案會疊加。

爆炸波及到方塊或掉落物時，將其轉換成另一個。檔案包含一個物件或物件清單，每個物件有 `block` 或 `item` 其中之一。

```json
[
  { "block": "minecraft:stone", "becomes": "minecraft:cobblestone" },
  { "block": "minecraft:stone:1", "becomes": "minecraft:stone:2" },
  { "item": "minecraft:iron_ore", "becomes": { "item": "minecraft:iron_ingot", "count": 2 }, "requires": ["mypack"] }
]
```

| 鍵         | 類型          | 預設值 | 作用                                                                                                                                                                  |
| ---------- | ------------- | ------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `block`    | 方塊 id       | 無     | 爆炸原本會炸毀的方塊。`命名空間:名稱` 涵蓋該種方塊的所有狀態；`命名空間:名稱:meta` 只涵蓋該中繼資料。找不到的方塊會記錄一行並略過該項。`block` 與 `item` 只能二選一。 |
| `item`     | 物品 id       | 無     | 爆炸波及到的掉落物品，寫成 `命名空間:名稱`、`命名空間:名稱:meta`，或 `命名空間:名稱:*`（所有中繼資料）。找不到的物品會記錄一行並略過該項。                            |
| `becomes`  | 方塊 id／物件 | 無     | 必填。對 `block` 而言，是留在原位的方塊，寫成 `命名空間:名稱` 或 `命名空間:名稱:meta`。對 `item` 而言，是下方鍵的物件。                                               |
| `requires` | 清單          | 無     | 此項要生效時必須全部載入的資源包 id。                                                                                                                                 |

| `becomes` 的鍵 | 類型    | 預設值 | 作用                                                                                     |
| -------------- | ------- | ------ | ---------------------------------------------------------------------------------------- |
| `item`         | 物品 id | 無     | 結果物品，寫成 `命名空間:名稱` 或 `命名空間:名稱:meta`；需要時在後面加上大括號內的 NBT。 |
| `count`        | 數字    | `1`    | 每個輸入物品產生的結果數量。                                                             |

被轉換的方塊不會被破壞，也不掉落任何東西：它直接在原位變成新方塊。帶有中繼資料的規則優先於整種方塊的規則；若兩個項目指定同一方塊，最後讀到的那個生效。被轉換的物品佔據掉落物的位置，爆炸不會傷害它。堆中的每個物品都會轉換，放不進一組的部分會以更多組的形式掉落在旁邊。當兩個項目指定同一物品時，先讀到的那個生效。只有伺服器上的爆炸會轉換。每次重新載入都會從沒有規則開始，所以拿掉檔案後轉換就會停止。載入時會記錄 `Loaded N explosion conversion(s)`。

---

## 戰利品注入

*合成、戰利品與交易*

`<namespace>/loot_injections/*.json`

此目錄下的檔案會向既有的戰利品表（原版或模組的）加入池，不像 `loot_tables/` 中的檔案那樣取代該表。檔名由你自行決定，只會讀取此資料夾，多個檔案會疊加生效。注入的池會在[戰利品移除](#戰利品移除)執行之後才加入，因此移除永遠不會把它拿掉。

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

| 鍵           | 必填                      | 值                 | 預設 | 作用                                                                                                                                                                                                                                                                |
| ------------ | ------------------------- | ------------------ | ---- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`   | 否                        | 字串清單           | 無   | 必須存在的模組 ID、資料包命名空間或 `config:` 選項，與任何定義相同                                                                                                                                                                                                  |
| `target`     | 是，除非給了 `targetType` | 字串或字串清單     | 無   | 此檔案要加入的戰利品表。每個詞可為一個表 ID（只寫名稱時會補上 `minecraft:`）、`@namespace` 代表該命名空間的每張表，或 `/regex/`，必須比對整個 `namespace:path`                                                                                                      |
| `targetType` | 是，除非給了 `target`     | 字串               | 無   | 依種類縮小範圍：`chest`（`chests/`）、`block`（`blocks/`）、`entity`（`entities/`）或 `fishing`（`gameplay/fishing`）。同時給了 `target` 時，兩者都必須符合。`gift`、`barter` 與 `archaeology` 可接受，但在此版本中不會符合任何表，並會出現警告。其他值會忽略此檔案 |
| `pools`      | 是                        | 戰利品池物件的清單 | 無   | 一般的戰利品表池，寫法與 `loot_tables/` 中的檔案相同。每個池都會加入此檔案所指定的每張表。請替每個注入的池設定獨立的 `name`，因為名稱已存在於表中的池會被記錄並略過                                                                                                 |
| `where`      | 否                        | 物件               | 無   | `dimensions`、`environments`、`seasons`、`biomes` 與 `structures`。會作為條件加到此檔案的每個池上，使池只在該處擲出。省略則表示所有地方皆適用                                                                                                                       |

- 設定中的 `lootInjections` 設為 `false` 可關閉此資料夾。戰利品表屬於伺服器資料，因此只需伺服器即可。
- `target` 與 `targetType` 鍵在[戰利品移除](#戰利品移除)中的作用相同。

## 戰利品移除

*合成、戰利品與交易*

`<namespace>/loot_removals/*.json`

此目錄下的檔案會編輯既有的戰利品表（原版或模組的）：取出條目、變更其權重、數量或物品、調整某個池，或清空整張表，不像 `loot_tables/` 中的檔案那樣取代整張表。一個檔案可以用 `target` 與 `targetType`（與[戰利品注入](#戰利品注入)相同的鍵）指定多張表，同一張表的多個檔案都會生效。

```json
{
  "target": "minecraft:chests/simple_dungeon",
  "entries": [
    { "pool": "main", "entry": "minecraft:saddle" },
    { "pool": "main", "item": "minecraft:golden_apple", "set": { "weight": 1, "quality": 0, "count": { "min": 1, "max": 2 } } }
  ],
  "items": [
    "minecraft:golden_apple",
    { "id": "minecraft:diamond_sword", "enchanted": true, "not": { "nbt": { "display": { "Name": "Keepsake" } } } }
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

| 鍵           | 值                                                     | 作用                                                                                                                                                                          |
| ------------ | ------------------------------------------------------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`   | 字串清單                                               | 必須存在的模組 ID、資料包命名空間或 `config:` 選項，與任何定義相同                                                                                                            |
| `target`     | 字串或字串清單，除非給了 `targetType` 否則必填         | 此檔案要編輯的戰利品表：表 ID（只寫名稱時會補上 `minecraft:`）、`@namespace` 代表該命名空間的每張表，或 `/regex/`，必須比對整個 `namespace:path`                              |
| `targetType` | 字串                                                   | 只限該種類的表：`chest`、`block`、`entity` 或 `fishing`。同時給了 `target` 時，兩者都必須符合。`gift`、`barter` 與 `archaeology` 在此版本中不會符合任何表。其他值會忽略此檔案 |
| `clear`      | 布林值，預設 `false`                                   | `true`：移除所有池。表保持為空，其他所有鍵都會被忽略。`false`：池照寫法保留。                                                                                                 |
| `entries`    | `{pool, entry}` 或 `{pool, item 或 entry, set}` 的陣列 | `{pool, entry}` 從名為 `pool` 的池中移除名為 `entry` 的條目。含有 `set` 的物件會改為編輯條目，見下方                                                                          |
| `items`      | 物品 ID 或物品物件的陣列                               | 移除每個池中該物品的每個條目。物件會更精細地測試物品，見下方                                                                                                                  |
| `pools`      | 物件的陣列                                             | 就地變更某個池，見下方                                                                                                                                                        |
| `replace`    | 物件，物品 ID 對物品 ID                                | 每個池中第一個物品的每個物品條目，都改為第二個物品。權重、品質、函式、條件與條目名稱保持不變                                                                                  |

`items` 物件可使用以下的鍵，若條目沒有測試其中任何一個，則會被忽略：

| 鍵                     | 值                 | 測試內容                                                             |
| ---------------------- | ------------------ | -------------------------------------------------------------------- |
| `id`                   | 物品 ID            | 物品是這一個                                                         |
| `enchanted`, `damaged` | 布林值             | 堆疊是否（或不是）附魔或損壞                                         |
| `nbt` 或 `component`   | 物件或 NBT 字串    | 堆疊帶有這些標籤。兩個鍵在此版本中意義相同，同時給出兩者會忽略該條目 |
| `allOf`, `anyOf`       | 非空的物品形式清單 | 每一個（或至少一個）形式符合。形式為物品 ID，或帶有這些鍵的物件      |
| `not`                  | 一種物品形式       | 該形式不符合                                                         |

帶有 `set` 的 `entries` 物件會變更它找到的條目，且不移除任何東西。它需要 `item`（該物品的每個物品條目）或 `entry`（該名稱的條目）二者之一，`pool` 可省略，省略則表示每個池：

| 鍵（在 `set` 內） | 值                        | 作用                                                                      |
| ----------------- | ------------------------- | ------------------------------------------------------------------------- |
| `weight`          | 整數，0 到 1000000        | 條目的權重                                                                |
| `quality`         | 整數，-1000000 到 1000000 | 條目的品質                                                                |
| `count`           | 數字或 `{min, max}`       | 在條目自身函式之後加入的 `set_count` 函式。非物品條目會忽略它，並出現警告 |

`pools` 物件需要 `pool`，以及其他鍵之中至少一個：

| 鍵           | 值                  | 作用                                           |
| ------------ | ------------------- | ---------------------------------------------- |
| `pool`       | 池名稱              | 要變更的池，找法與 `entries` 相同              |
| `rolls`      | 數字或 `{min, max}` | 取代池的擲出次數                               |
| `bonusRolls` | 數字或 `{min, max}` | 取代池的額外擲出次數                           |
| `conditions` | 戰利品條件清單      | 取代池的每個條件，因此 `[]` 會使池沒有任何條件 |
| `functions`  | 戰利品函式清單      | 加在池中每個物品條目的函式之後                 |

- `pool` 先依池的名稱比對。若沒有池使用該名稱，`main` 指第一個池，`pool<N>` 指索引為 N 的池（從 0 計數）。
- `entry` 是條目的名稱，除非戰利品表設定了 `entryName`，否則即其物品 ID。
- 單純的 `items` ID 會忽略條目的函式，因此不論該條目會給出多少數量、損傷或 NBT，都會被移除。測試 `enchanted`、`damaged` 或 `nbt` 的 `items` 物件只能依戰利品表擲出的堆疊來判斷，所以它是從表所給出的內容中移除相符的堆疊，而不是移除整個條目。
- 在同一檔案中，順序為 `entries` 移除、`items`、`replace`、帶有 `set` 的 `entries`，然後是 `pools`。
- 移除在 `loot_injections` 之前執行，所以被注入的池永遠不會被移除。RDPL 之後再向表中加入內容的模組會保留它加入的部分。
- 沒有比對到的池、條目或物品會在 `rdpl.log` 中給出警告，因此移除某個模組後整合包仍能正常運作。
- 設定中的 `lootRemovals` 可關閉此功能。戰利品表屬於伺服器資料，因此只需伺服器即可。
- 若想依生物穿戴或手持的物品，從該生物的掉落中移除物品，請使用[生物掉落](#生物掉落)：裝備不經過戰利品表掉落，因此這裡的 `items` 碰不到它。

## 現代戰利品表名稱

*合成、戰利品與交易*

為較新的 Minecraft 版本撰寫的戰利品表，會使用 1.12.2 沒有的名稱。RDPL 註冊了其中九個，因此這樣的表，或 `loot_tables/`、`loot_injections/` 或 `loot_removals/` 檔案中的池，都會照寫法讀取。這些名稱的用法與較新版本相同：條件以 `condition` 指定，條目以 `type` 指定，函式以 `function` 指定，實體屬性則寫在 `entity_properties` 之內。

```json
{
  "pools": [
    {
      "name": "mypack_rain_only",
      "rolls": 1,
      "conditions": [
        { "condition": "any_of", "terms": [
          { "condition": "weather_check", "raining": true },
          { "condition": "inverted", "term": { "condition": "time_check", "value": { "min": 0, "max": 12000 }, "period": 24000 } }
        ] },
        { "condition": "location_check", "offsetY": 1, "predicate": { "light": { "light": { "min": 0, "max": 7 } } } },
        { "condition": "entity_properties", "entity": "this", "properties": { "distance": { "horizontal": { "min": 0, "max": 20 } }, "slots": { "weapon.mainhand": { "item": "minecraft:bow" } } } }
      ],
      "entries": [
        { "type": "minecraft:alternatives", "children": [
          { "type": "item", "name": "mypack:rain_drop", "conditions": [ { "condition": "weather_check", "thundering": true } ] },
          { "type": "item", "name": "mypack:turnip",
            "functions": [ { "function": "toggle_tooltips", "toggles": { "minecraft:enchantments": false } } ] }
        ] }
      ]
    }
  ]
}
```

條件：

| 名稱             | 鍵                                           | 值                        | 作用                                                                                                                                                                                                                                                                      |
| ---------------- | -------------------------------------------- | ------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `any_of`         | `terms`                                      | 條件清單                  | 至少一個子條件成立時成立                                                                                                                                                                                                                                                  |
| `all_of`         | `terms`                                      | 條件清單                  | 每個子條件都成立時成立                                                                                                                                                                                                                                                    |
| `inverted`       | `term`                                       | 一個條件                  | 子條件不成立時成立                                                                                                                                                                                                                                                        |
| `weather_check`  | `raining`、`thundering`                      | 各為布林值，兩者皆可省略  | 世界的雨與雷符合給定值時成立。省略的鍵不檢查                                                                                                                                                                                                                              |
| `time_check`     | `value`、`period`                            | 數字或 `{min, max}`；整數 | 世界時間落在 `value` 之內時成立。`period` 大於 0 時，時間會先對該週期取模，因此 `24000` 會得到一天中的時刻                                                                                                                                                                |
| `location_check` | `offsetX`、`offsetY`、`offsetZ`、`predicate` | 整數，預設 `0`；物件      | 檢查被掠奪實體位置上的方塊，沒有實體時則檢查擊殺者的位置，並依偏移量移動。兩者皆無時永不成立。`predicate.light.light` 是光照等級必須落在其中的數字或 `{min, max}`，`predicate.fluid.fluids` 是流體名稱清單，方塊必須含其中之一。其他 `predicate` 成員會被忽略，並出現警告 |

實體屬性，寫在 `entity_properties` 條件的 `properties` 之內：

| 名稱       | 值                                               | 作用                                                                                                 |
| ---------- | ------------------------------------------------ | ---------------------------------------------------------------------------------------------------- |
| `distance` | 物件，含 `x`、`y`、`z`、`horizontal`、`absolute` | 被掠奪實體與受測實體之間的距離符合時成立。若表沒有被掠奪實體，則永不成立                             |
| `slots`    | 槽位名稱對物品判定的物件                         | 每個給定的名稱，都至少有一個該名稱的槽位持有符合判定的物品時成立。未知的槽位名稱會使戰利品表讀取失敗 |

槽位名稱為 `weapon`（與 `weapon.mainhand` 相同）、`weapon.mainhand`、`weapon.offhand`、`weapon.*`、`armor.head`、`armor.chest`、`armor.legs`、`armor.feet`、`armor.*`、`hotbar.0` 到 `hotbar.8`、`inventory.0` 到 `inventory.26`、`enderchest.0` 到 `enderchest.26`、`villager.0` 到 `villager.7`、`horse.saddle`，以及 `horse.0` 到 `horse.14`。名稱結尾的 `*`（`hotbar.*`、`inventory.*`、`enderchest.*`、`villager.*`、`horse.*`）表示該群組中的任何槽位。

條目以 `type` 撰寫，可帶或不帶 `minecraft:`：

| 名稱           | 鍵                                                         | 作用                                             |
| -------------- | ---------------------------------------------------------- | ------------------------------------------------ |
| `alternatives` | `children`、`conditions`、`weight`、`quality`、`entryName` | 提供第一個條件成立的子條目，之後的子條目不再提供 |
| `sequence`     | `children`、`conditions`、`weight`、`quality`、`entryName` | 依序提供子條目，直到第一個條件不成立的子條目為止 |
| `group`        | `children`、`conditions`、`weight`、`quality`、`entryName` | 提供每個條件成立的子條目                         |

複合條目所提供的內容，與池中其他條目一樣擲出：每次擲出依權重，在所有提供的內容中挑選一個。`weight` 預設為 `1`，`quality` 預設為 `0`。條目自身的 `conditions` 必須先成立，子條目也可以是複合條目。

函式：

| 名稱              | 鍵        | 值                         | 作用                                                                                                                                                                                                                                                                                                                                                                                                |
| ----------------- | --------- | -------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `toggle_tooltips` | `toggles` | 工具提示 ID 對布林值的物件 | `true` 顯示物品工具提示的該部分，`false` 隱藏，方法是變更物品的 `HideFlags`。ID 為 `minecraft:enchantments`、`minecraft:attribute_modifiers`、`minecraft:unbreakable`、`minecraft:can_destroy`、`minecraft:can_place_on`，以及 `minecraft:stored_enchantments`、`minecraft:dyed_color`、`minecraft:potion_contents`、`minecraft:jukebox_playable`，後者共用同一個旗標。其他 ID 會被忽略，並出現警告 |

## 繁殖食物

*動物*

`<namespace>/breeding/*.json`

檔名由你自行決定，只讀取資料夾，多個檔案會疊加生效。

```json
{
  "breeding": [
    { "entity": "minecraft:pig", "items": ["mypack:turnip"] },
    { "entity": "minecraft:chicken", "items": ["mypack:corn_kernel", "mypack:rye:0"], "temptSpeed": 1.2 }
  ]
}
```

| Key          | Required | Value        | Default | 作用                                         |
| ------------ | -------- | ------------ | ------- | -------------------------------------------- |
| `entity`     | 是       | 實體註冊名稱 | 無      | 動物，以其確切的註冊名稱指定。不會比對子類別 |
| `items`      | 是       | 物品名稱清單 | 無      | 食物。物品名稱可以 `:meta` 結尾              |
| `temptSpeed` | no       | number       | `1.0`   | 玩家手持這些物品時，動物跟隨的速度。         |

這些食物會加在動物原本接受的食物之上。它們餵食動物的方式與其自身食物相同：右鍵會讓成年動物進入戀愛模式，並加速幼年動物成長。馬、驢、騾與羊駝必須已馴服且已成年，與金胡蘿蔔相同，而且食物不會治療或讓小馬駒長大。原本就會跟隨自身食物的動物（豬、雞、牛、綿羊、哞菇、兔子、豹貓）在玩家手持這些物品時，也會以 `temptSpeed` 跟隨；其他動物則不會開始跟隨。模組動物依其 ID 生效，除非其自身的類別自行決定食物。

## 生物掉落

*合成、戰利品與交易*

`<namespace>/mob_drops/*.json`

檔案名稱可自行選擇，只讀取資料夾，多個檔案會疊加生效。檔案會在指定生物死亡時，從其掉落物中移除指定的物品，並加入物品堆，無論掉落來自戰利品表還是穿戴、手持的裝備。規則可以取決於擊殺者手持的物品、殺死生物的傷害類型，以及該生物是否已掉落過某件物品。沒有檔案時，不會移除或加入任何內容。

```json
{
  "entities": ["minecraft:skeleton", "minecraft:stray", "#water_creature", "team:Red", "tag:boss"],
  "includeVariants": false,
  "strip": ["minecraft:stone_sword", "minecraft:bow"],
  "stripTagged": false,
  "adds": [
    { "item": "minecraft:skull:0", "count": 1, "chance": 1.0, "killerHolds": ["mypack:blade", "mypack:blade2"], "damageTypes": ["fireworks"] }
  ]
}
```

一個新增項目也可以依擊殺的玩家而定，並隨搶奪（Looting）等級增加：

```json
{
  "entities": ["minecraft:zombie"],
  "ranks": ["mypack:elite"],
  "where": { "dimensions": ["overworld"] },
  "adds": [
    { "item": "mypack:coin", "count": 1, "looting": 1, "playerOnly": true, "advancement": "mypack:knight", "tag": "guard", "killerWears": ["mypack:helm"], "runs": "mypack:paid" }
  ]
}
```

第二個檔案讓凋零骷髏在尚未掉落頭顱時才掉落專屬頭顱：

```json
{
  "entities": ["minecraft:wither_skeleton"],
  "strip": ["minecraft:stone_sword", "minecraft:bow"],
  "adds": [
    { "item": "minecraft:skull:1", "killerHolds": ["mypack:blade", "mypack:blade2"], "damageTypes": ["fireworks"], "unlessDropped": ["minecraft:skull:1"] },
    { "item": "mypack:fragment", "chance": 1.0, "unlessDropped": ["minecraft:skull:1"] }
  ]
}
```

一個檔案可以把一個掉落物換成另一個，新增項目也可以依已存在的掉落物而定、給予經驗，或要求擊殺者的幸運值：

```json
{
  "entities": ["minecraft:skeleton"],
  "replace": { "minecraft:bone": "mypack:old_bone", "minecraft:arrow:0": "mypack:flint_arrow" },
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

| 鍵                                                                                                             | 必填 | 值                                                   | 預設值  | 作用                                                                                                                                                                                                              |
| -------------------------------------------------------------------------------------------------------------- | ---- | ---------------------------------------------------- | ------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`                                                                                                     | 否   | 字串清單                                             | 無      | 必須存在的模組 ID、資料包命名空間或 `config:` 選項，與任何定義相同                                                                                                                                                |
| `entities`                                                                                                     | 是   | 實體名稱、種類、團隊或標籤的清單                     | 無      | 檔案適用的生物，原版或任意模組皆可：ID、種類（`#monster`、`#creature`、`#ambient`、`#water_creature`，或 `#skeleton` 代表所有骨架種類）、`team:<team>` 代表計分板團隊成員，`tag:<tag>` 代表具有該指令標籤的實體。 |
| `includeVariants`                                                                                              | 否   | 布林值                                               | `false` | `true`：實體變種也視為其所依據的實體，因此 `minecraft:zombie` 的變種會套用殭屍的規則。`false`：只計算完全相同的 ID                                                                                                |
| `strip`                                                                                                        | 否   | 物品 ID 列表（`id:meta`），或 `#` 加礦物辭典名稱     | 無      | 從這些生物的掉落中移除                                                                                                                                                                                            |
| `stripTagged`                                                                                                  | 否   | 布林值                                               | `false` | `true`：帶有除耐久外 NBT 的物品堆（附魔、命名等）會從掉落物中移除，與 `strip` 相同。`false`：會保留                                                                                                               |
| `replace`                                                                                                      | 否   | 物件，物品到物品                                     | 無      | 第一個物品（`id` 或 `id:meta`；沒有 meta 時任何 meta 都符合）的每個掉落物，改為第二個物品，並保留數量。新物品有子類型時，掉落物的 meta 也會保留。在 `strip` 之後、`adds` 之前執行。只有 `replace` 的檔案也合法    |
| `except`                                                                                                       | 否   | 實體名稱、種類、團隊或標籤的清單                     | 無      | 即使 `entities` 包含也不受此檔案影響的生物，寫法與 `entities` 相同                                                                                                                                                |
| `adds`                                                                                                         | 否   | 物件列表                                             | 無      | 依序加入掉落物中的物品堆                                                                                                                                                                                          |
| `adds[].item`                                                                                                  | 是   | 物品 ID，`id:meta`                                   | 無      | 要加入的物品                                                                                                                                                                                                      |
| `adds[].count`                                                                                                 | 否   | 整數，或 `{min, max}`                                | `1`     | 物品堆數量                                                                                                                                                                                                        |
| `adds[].chance`                                                                                                | 否   | 0 到 1 之間的小數                                    | `1.0`   | 每次擊殺抽取一次                                                                                                                                                                                                  |
| `adds[].killerHolds`                                                                                           | 否   | 物品 ID 列表，或 `#` 加礦物辭典名稱                  | 無      | 擊殺者主手持有其中之一                                                                                                                                                                                            |
| `adds[].damageTypes`                                                                                           | 否   | 傷害來源名稱列表                                     | 無      | 殺死生物的傷害為其中之一。煙火傷害為 `fireworks`，瞬間傷害和亡靈的瞬間治療為 `magic`                                                                                                                              |
| `adds[].requireAll`                                                                                            | 否   | 布林值                                               | `false` | 為 `false` 時，`killerHolds` 或 `damageTypes` 滿足其一即可；為 `true` 時兩者都必須滿足。兩者都未設定時始終適用                                                                                                    |
| `adds[].unlessDropped`                                                                                         | 否   | 物品 ID 列表（`id:meta`；省略 meta 時匹配任意 meta） | 無      | 若掉落物（包括之前的加入）中已有其中之一，則跳過該加入                                                                                                                                                            |
| `adds[].ifDropped`                                                                                             | 否   | 物品 ID 列表（`id:meta`；省略 meta 時匹配任意 meta） | 無      | 只有掉落物（包括之前的加入）中至少含有其中之一時，此新增項目才會生效                                                                                                                                              |
| `adds[].experience`                                                                                            | 否   | 數字或 `low-high`                                    | 無      | 新增項目生效時，於生物處生成經驗球，在範圍內平均擲出。沒有 `item` 時，此新增項目只給經驗。`chance`、擊殺條件與 `runs` 的作用與物品相同。`count` 與 `looting` 只改變物品                                           |
| `when`                                                                                                         | 否   | 物件                                                 | 無      | 依生物所在位置判斷：與 `where` 相同的世界鍵，另加 `script`，它會以 `entity` 看見生物。需要玩家條件的鍵，如 `advancement` 或身分，不會檢查生物。未通過的生物會被此檔案略過                                         |
| `ranks`                                                                                                        | 否   | 階級名稱清單                                         | 任何    | 此檔案只適用於這些[階級](05-creatures-and-hazards-1.md#生物等級)之一的生物。省略則適用於所有生物，無論是否有階級                                                                                                  |
| `where`                                                                                                        | 否   | 物件                                                 | 無      | `dimensions`、`environments`、`seasons`、`biomes` 與 `structures`，於生物處檢查。省略則表示所有地方皆適用。在 add 中同樣可用                                                                                      |
| `adds[].killerWears`                                                                                           | 否   | 物品 ID 或 `#` 礦石辭典名稱的清單                    | 無      | 擊殺者（玩家）在盔甲欄或 Baubles 欄穿戴其中之一。與 `killerHolds` 合併計算：兩者都必須成立                                                                                                                        |
| `adds[].advancement`                                                                                           | 否   | `namespace:path`                                     | 無      | 只有玩家擊殺該生物且擁有此進度時，此新增項目才會生效                                                                                                                                                              |
| `adds[].team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf`, `dietAtLeast`, `dietCount` | 否   | 與配方鎖定相同                                       | 無      | 擊殺玩家所需的狀態，依配方鎖定的方式檢查。非玩家的擊殺永遠不會符合此條件                                                                                                                                          |
| `adds[].luckAtLeast`, `luckAtMost`                                                                             | 否   | 小數                                                 | 無      | 擊殺玩家的幸運（Luck）屬性必須至少或至多為此值。非玩家的擊殺永遠不會符合此條件                                                                                                                                    |
| `adds[].runs`                                                                                                  | 否   | 函式 ID                                              | 無      | 每次此新增項目生效時執行的函式；以擊殺的玩家身分執行，若沒有玩家擊殺，則於生物處執行                                                                                                                              |
| `adds[].script`                                                                                                | 否   | 文字                                                 | 無      | 以行內腳本文字取代 `adds[].scriptFile`，兩者不可並存。它會看到 `entity`（生物），並與 `drops` 並列。回傳 `"cancel"` 會清除生物的掉落物                                                                            |
| `adds[].scriptFile`                                                                                            | 否   | `scripts/<name>.js`                                  | 無      | 與 `adds[].script` 相同方式執行的腳本檔，取代它                                                                                                                                                                   |
| `adds[].args`                                                                                                  | 否   | 物件                                                 | 無      | 腳本以 `args` 讀取的值。不是物件的值會記錄於日誌並忽略                                                                                                                                                            |
| `adds[].include`                                                                                               | 否   | `scripts/<name>.js` 或其清單                         | 無      | 會先執行的腳本檔，與腳本位於同一作用域                                                                                                                                                                            |
| `adds[].looting`                                                                                               | 否   | 整數                                                 | `0`     | 擊殺者武器上每一級搶奪所額外新增的物品數                                                                                                                                                                          |
| `adds[].playerOnly`                                                                                            | 否   | 布林值                                               | `false` | `true`：只有玩家擊殺生物時此新增項目才會生效，因此 `/kill`、火焰或其他生物的擊殺不會新增任何東西                                                                                                                  |

- 裝備只有在玩家擊殺該生物，或該槽位的掉落機率大於 1 時才會掉落，因此移除骷髏劍的整合包只會在這些情況下看到劍消失。
- 先執行移除，接著依序執行加入，位於生物自身掉落和等級掉落之後。
- 檔案本身也可以帶有 `script` 或 `scriptFile`，在移除與新增之後執行。其中回傳 `"cancel"` 的腳本會清除該生物的全部掉落物。完整的腳本規範見[任何定義中的腳本](09-control-1.md#任何定義中的腳本)。
- 設定中的 `mobDrops` 可關閉此資料夾。掉落屬於伺服器資料，因此只需伺服器即可。

## 玩家戰利品

*合成、戰利品與交易*

`<namespace>/player_loot/*.json`

檔案名稱由你自行決定，只會讀取這個資料夾，多個檔案會疊加。

原版 1.12 沒有為玩家提供戰利品表，死亡時只會掉落物品欄，也沒有資源包可以覆寫的表名稱。RDPL 新增了一個，在玩家死亡時擲出：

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

| 鍵                    | 必填         | 值                           | 預設    | 作用                                                                                                                                          |
| --------------------- | ------------ | ---------------------------- | ------- | --------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`            | 否           | 字串清單                     | 無      | 必須存在的模組 ID、資料包命名空間或 `config:` 選項，與任何定義中的寫法相同                                                                    |
| `table`               | 否，有腳本時 | 表名稱                       |         | 玩家死亡時擲出的戰利品表                                                                                                                      |
| `mode`                | 否           | `add` 或 `replace`           | `add`   | 該表的物品是加入物品欄，還是取代物品欄                                                                                                        |
| `rollOnKeepInventory` | 否           | 布林值                       | `false` | 在保留物品欄的死亡中，該表是否仍會擲出：`true` 會擲出，`false` 不會                                                                           |
| `script`              | 否           | 文字                         | 無      | 以行內腳本文字取代 `scriptFile`，兩者不可並存。它會看到玩家死亡者 `entity`，並與 `drops` 並列。回傳 `"cancel"` 會清除該次死亡的掉落物         |
| `scriptFile`          | 否           | `scripts/<name>.js`          | 無      | 與 `script` 相同方式執行的腳本檔，取代它                                                                                                      |
| `args`                | 否           | 物件                         | 無      | 腳本以 `args` 讀取的值。不是物件的值會記錄於日誌並忽略                                                                                        |
| `include`             | 否           | `scripts/<name>.js` 或其清單 | 無      | 會先執行的腳本檔，與腳本位於同一作用域                                                                                                        |
| `when`                | 否           | 物件                         | 無      | 判斷死亡的玩家：與卡片的 `when` 相同的鍵，另加 `script`，它會以 `player` 看見死亡的玩家。未通過時會暫停此項目                                 |
| `dropLoose`           | 否           | 布林值                       | `false` | 物品是否直接放在地面上，而不是加入死亡掉落物：`true` 為直接放置，`false` 為加入死亡掉落物                                                     |
| `where`               | 否           | 物件                         | 無      | `dimensions`、`environments`、`seasons`、`biomes` 與 `structures`，與下方的 `rdpl:where` 條件相同，於玩家死亡處檢查。省略則表示所有地方皆適用 |

`add` 會在物品欄之外另外掉落該表的物品，適用於擊殺賞金。`replace` 會捨棄物品欄，只掉落該表擲出的內容。`replace` 條目永遠不會丟棄[靈魂綁定](#靈魂綁定物品)物品。

將 `rollOnKeepInventory` 設為 `false` 時，`keepInventory` 下的死亡（以及一律保留物品欄的旁觀者死亡）不會擲出任何東西。設為 `true` 則能讓保留物品欄的世界中，死亡依然有代價。

多個檔案會疊加，各自獨立判定。只要有任何一個適用的項目是 `replace`，物品欄就會在擲出之前被清空一次，因此與之並存的 `add` 項目仍然會生效。

該表是依名稱查找的一般戰利品表：它可以放在資源包的 `loot_tables/entities/player.json`，可以是任何原版或模組的表，也可以由 `loot_injections` 觸及。戰利品情境：死亡的玩家是被掠奪的實體，擊殺者（如有）是擊殺玩家，傷害來源已設定。`killed_by_player`、`entity_properties`、`random_chance_with_looting`、`looting_enchant` 和 `quality` 都正常運作。

有一個戰利品函式是 RDPL 自有的，可用於任何帶有被掠奪實體的表：`rdpl:killed_name` 會以受害者的名稱為掉落物命名。`format` 決定顯示名稱的形式（`%s` 代表受害者，預設只顯示名稱），而 `tag` 則會把純名稱寫入一個 NBT 字串鍵，供自行讀取它的物品使用。

```json
{ "item": "mypack:human_skull", "weight": 1,
  "functions": [ { "function": "rdpl:killed_name", "format": "%s's Skull" } ] }
```

RDPL 自有兩種戰利品條件，可用於任何戰利品表的任一池或項目中：

```json
{ "item": "mypack:crest", "weight": 1,
  "conditions": [
    { "condition": "rdpl:standing", "advancement": "mypack:knight", "tag": "guard", "notTeam": "red" },
    { "condition": "rdpl:where", "dimensions": ["overworld"], "biomes": ["minecraft:plains"] }
  ] }
```

`loot_injections` 檔案、`block_drops` 檔案、`mob_drops` 檔案和 `player_loot` 檔案也接受鍵相同的 `where` 物件，讓注入的戰利品池或規則只在該地點生效。沒有 `where` 時，與以前一樣，適用於所有地方。

| 條件            | 鍵                                                                                                                     | 作用                                                                                                                                                               |
| --------------- | ---------------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `rdpl:standing` | `advancement`, `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf`, `dietAtLeast`, `dietCount` | 戰利品情境中的玩家符合身分條件時成立，檢查方式與配方鎖相同：若由玩家擊殺被掠奪的實體，則檢查擊殺者；否則檢查抽取該戰利品表的玩家，例如打開箱子的人。沒有玩家時失敗 |
| `rdpl:where`    | `dimensions`, `environments`, `seasons`, `biomes`, `structures`                                                        | 戰利品情境中的地點落在所有給定的鍵之內時成立。地點是被掠奪的實體，否則為玩家；兩者皆無時，需要位置的鍵失敗，但 `dimensions` 和 `seasons` 仍會檢查                  |

腳本項目會在其戰利品表之後執行（若有戰利品表），而回傳 `"cancel"` 的腳本會清除該次死亡的掉落物，與生物掉落相同。完整的腳本規範見[任何定義中的腳本](09-control-1.md#任何定義中的腳本)。

**墓碑模組。** 擲出的物品會在任何墓碑模組讀取之前，先加入一般死亡掉落物，因此它們會與其他物品一同進入墓碑（`replace` 則會把該表的內容而非物品欄放入墓碑）。適用於 Gravestone、GraveStone Mod、Corail Tombstone，以及任何依據死亡掉落清單運作的模組。無須任何設定。

`dropLoose` 完全繞過掉落清單：物品直接放置在世界中，因此墓碑模組看不到它們，物品欄進入墓碑，該表的物品則散落在地上，留給擊殺者。適用於屬於擊殺者而非受害者墓碑的戰利品。沒有墓碑模組時，它幾乎沒有差別。注意：這些物品在任何下游環節取消掉落之前就已經存在，因此那些在死亡被取消後不應保留的項目，應當關閉它。

在 `data` 設定類別中將 `playerLoot` 設為 `false`，即可完全關閉該資料夾。

## 靈魂綁定物品

*合成、戰利品與交易*

`<namespace>/soulbound/*.json`

檔案名稱由你自行決定，只讀取該資料夾，多個檔案可以疊加。每個檔案設定一種標記：由附魔、物品清單或堆疊自身標籤中的一個布林值決定，因此每個檔案中必須恰好有 `enchantment`、`items` 和 `nbt` 其中之一。一個都沒有或超過一個的檔案會被記入日誌並略過。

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

| 鍵                                                                          | 必需   | 值                  | 預設值                                         | 作用                                                                                                                                                                                                               |
| --------------------------------------------------------------------------- | ------ | ------------------- | ---------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `requires`                                                                  | 否     | 字串清單            | 無                                             | 必須存在的模組 ID、資料包命名空間或 `config:` 選項，與任何定義中的寫法相同                                                                                                                                         |
| `enchantment`                                                               | 三選一 | 附魔 ID             |                                                | 任何已註冊的附魔：資源包自訂的、原版的或其他模組的。等級為 1 以上的堆疊會被標記。未知的 ID 會記錄一次日誌，並在使用時略過該檔案                                                                                    |
| `items`                                                                     | 三選一 | 物品 ID 清單        |                                                | 無論其標籤為何都會被標記。在 1.12.2 上，`:meta` 和 `:*` 可以寫在 ID 之後，與 `tooltips` 相同                                                                                                                       |
| `nbt`                                                                       | 三選一 | 標籤名稱            |                                                | 堆疊自身的根標籤中該布林值為 true 時被標記                                                                                                                                                                         |
| `loseChance`                                                                | 否     | 0 到 1              | `0`                                            | 每次死亡標記消失的機率：對 `enchantment` 而言每次減一級（最後一級會移除附魔），對 `nbt` 而言是那個旗標。`items` 的標記無法失去，因此該鍵在那裡會被忽略並記錄一行日誌。0 表示永不，1 表示必定，中間的值不會四捨五入 |
| `rollOnKeepInventory`                                                       | 否     | 布林值              | `false`                                        | 在保留物品欄的死亡（keepInventory 規則或旁觀者）中：`true` 擲這個機率，`false` 略過它。與 `player_loot` 的名稱和預設值相同                                                                                         |
| `graves`                                                                    | 否     | `player` 或 `grave` | `player`                                       | `player`：物品永遠不會進入掉落清單，因此任何墓碑模組都看不到它。`grave`：它隨掉落物一起走；墓碑模組取走或移除它時，它就留在模組中，否則會回到玩家身上                                                              |
| `loseFirst`                                                                 | 否     | 布林值              | `false`                                        | `false`：本次死亡時物品返回，並且回到玩家身上時已失去標記。`true`：先擲機率，失去全部標記的物品會像其他物品一樣掉落                                                                                                |
| `keepVanishing`                                                             | 否     | 布林值              | `false`                                        | `false`：帶有消失詛咒的物品仍會消失，與原版相同。`true`：標記優先                                                                                                                                                  |
| `tooltip`                                                                   | 否     | 語言鍵或純文字      | `rdpl.tooltip.soulbound`（顯示為「靈魂綁定」） | 顯示的那一行。空字串則不顯示。已載入的語言檔案中有該語言鍵時使用語言鍵，否則使用純文字，與 `tooltips` 的處理方式相同                                                                                               |
| `advancement`                                                               | 否     | `namespace:path`    | 無                                             | 瀕死的玩家需具備此進度，標記才會保留任何東西。沒有此進度，標記就不會套用到該玩家                                                                                                                                   |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf` | 否     | 同配方鎖            | 無                                             | 瀕死的玩家需具備此身分，標記才會保留任何東西，檢查方式與配方鎖相同。`tag` 可接受一個名稱或一個清單。對該玩家不適用的標記，在該次死亡時不會標記任何東西                                                             |
| `baubles`                                                                   | 否     | 布林值              | `false`                                        | `true`：裝備在 Baubles 欄位中的已標記物品也會保留，並在重生時若該欄位空著，就回到同一欄位。需要 Baubles；沒有它時此鍵不起作用                                                                                      |

同一個堆疊上有多個標記時，只要任何一個符合的條目成立，它就會被標記。只要任何一個符合條目把 `graves` 設為 `player`，它就是 `player`。每個符合的 `enchantment` 或 `nbt` 條目各自擲一次機率。符合條目中每個不同的非空 `tooltip` 各顯示一行提示。

**死亡時。** `graves` 設為 `player`（預設值）時，被標記的物品會在死亡開始時就移出物品欄，早於任何墓碑模組或掉落清單看到它，並在重生時回到玩家身上。如果另一個模組取消了這次死亡，例如圖騰一類的效果，物品會被放回物品欄。

**失去標記。** `loseFirst` 為 `false` 時，失去的標記仍會保住本次死亡中的物品，但物品回到玩家身上時已沒有標記。`loseFirst` 為 `true` 時，先擲機率，失去全部標記的物品會像其他物品一樣掉落。

**墓碑。** `graves` 設為 `grave` 時，被標記的物品會與其他東西一起加入掉落物。被墓碑模組取走的物品留在模組中，其餘的會在重生時回到玩家身上。

**keepInventory 與旁觀者。** 原版在 keepInventory 死亡和旁觀者死亡時會保留全部物品，因此什麼也不會移動。只有 `rollOnKeepInventory` 為 true 時，這類死亡才會擲標記的機率。

**替換。** [玩家戰利品](#玩家戰利品)中的 `replace` 條目永遠不會丟棄靈魂綁定物品。

**詛咒消失。** 原版會在玩家死亡時、掉落物產生之前銷毀帶有消失詛咒的物品。因此 `keepVanishing` 為 true 時，帶有該詛咒的物品無論 `graves` 設為什麼，都會採用玩家模式。`keepVanishing` 為 false 時，它與原版一樣消失。

**條件。** 帶有 `advancement` 或身分鍵的標記，會在死亡過程的每一步對瀕死的玩家進行檢查。提示框檢查的是持有該堆疊的玩家，並依用戶端所知的進度和計分板資料列進行檢查。計分板標籤不會傳送到用戶端，因此以 `tag` 設定閘門的標記在用戶端不會顯示提示行，但伺服器仍會保留該物品。

**未涵蓋的範圍。** 原版物品欄之外的物品，只有在 Baubles 飾品欄中，且標記的 `baubles` 設為 `true` 時才會受到影響。

**設定。** 在 `data` 設定類別中把 `soulbound` 設為 `false`，即可關閉該資料夾：不讀取任何檔案，不保留任何物品，也不顯示提示。`vanillaClients` 為 `true` 時提示同樣關閉，而且提示需要用戶端安裝該模組。僅在伺服端安裝、用戶端為原版時，標記依然有效。

## 飲食多樣性

*合成、戰利品與交易*

`<namespace>/diets/*.json`

檔名隨意，只讀取資料夾，而且只有一個檔案生效。如果有多個，使用最先載入的那個，其餘的會寫入日誌並被忽略。

通常一種食物無論吃多少次，飽足效果都一樣。在這裡放一個檔案後，玩家最近吃過的食物中已有的食物飽足較少，而多樣的飲食飽足較多。沒有這個檔案時，什麼都不會改變，也不會記錄任何內容。

```json
{
  "requires": [],
  "memory": 8,
  "tooltip": true,
  "repeat": [1.0, 0.5, 0.25],
  "exempt": ["minecraft:rotten_flesh", "minecraft:spider_eye", "#listAllmeatraw"],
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
| `groups`      | 否   | 字串清單                     | 無      | 物品 ID 或 `#ore` 名稱；符合的食物按該項目計算，取第一個符合項                                                                                                                                                                                                                      |
| `exempt`      | 否   | 文字列表                     | 無      | 物品 ID 或 `#ore` 名稱；與某一項相符的食物不受影響：不會被記住，不計入種類，其回復量也不會改變。優先於 `groups`                                                                                                                                                                     |
| `effects`     | 否   | 物件列表                     | 無      | 寫在 `variety` 物件內：只要該檔位是玩家達到的最高檔位，每次用餐後給予的藥水效果。每項含 `potion`、`duration`（單位為 tick，預設 `1200`）、`amplifier`、`ambient` 和 `showParticles`（預設 `false`）                                                                                 |
| `runs`        | 否   | 函數 ID                      | 無      | 寫在 `variety` 物件內：當一餐把玩家從下方提升到該檔位時，以該玩家身分執行的函數，每次越過一次                                                                                                                                                                                       |
| `script`      | 否   | 文字                         | 無      | 寫在 `variety` 物件內：行內腳本文字，與同一餐上的 `runs` 一併執行，每次越過一次。同一檔位中不可與 `scriptFile` 並存                                                                                                                                                                 |
| `scriptFile`  | 否   | `scripts/<name>.js`          | 無      | 寫在 `variety` 物件內：與 `script` 相同方式執行的腳本檔                                                                                                                                                                                                                             |
| `args`        | 否   | 物件                         | 無      | 寫在 `variety` 物件內：腳本以 `args` 讀取的值。不是物件的值會記錄於日誌並忽略                                                                                                                                                                                                       |
| `include`     | 否   | `scripts/<name>.js` 或其清單 | 無      | 寫在 `variety` 物件內：會先執行的腳本檔，與腳本位於同一作用域                                                                                                                                                                                                                       |
| `keepOnDeath` | 否   | 物件                         | 無      | 死亡後重生時，新玩家承接舊玩家的飢餓值與飽和度，分別限制在 `hunger` 和 `saturation` 的範圍內；範圍是 0 到 20 之間的 `[最小, 最大]` 數對，預設 `[0, 20]`。沒有這個鍵時仍是原版的重置。只含這個鍵的檔案不算飲食檔案：它不設定飲食，也不算作唯一的飲食檔案。以第一個設定該鍵的檔案為準 |
| `tooltip`     | 否   | true 或 false                | `false` | `true`：每種食物的提示框會多顯示一行：玩家是否吃過它、從未吃過它，或它不計入。`false`：食物提示框維持原樣。客戶端也需要安裝此包                                                                                                                                                     |
| `messages`    | 否   | 物件                         | —       | 用餐後動作列文字：重複倍率低於 1 顯示 `repeat`，高於 1 顯示 `variety`；文字、語言鍵或 `""`；預設 `rdpl.diet.*`                                                                                                                                                                      |
| `requires`    | 否   | 字串清單                     | 無      | 必須存在的模組 ID、資源包命名空間或 `config:` 選項，與所有定義相同                                                                                                                                                                                                                  |

出現無效值時，日誌中會記錄一條帶有檔名的錯誤，並跳過該檔案。不存在的藥水在給予效果時會被略過。如果餐食從記憶中移出，玩家跌到該檔位以下後又升回，`runs` 會再次執行。`exempt` 中沒有相符任何物品的項目會在日誌中記錄一條帶有檔名和該項目的警告，只略過這一項，檔案的其餘部分照常載入。

凡是讀取隊伍或分數條件的地方，例如卡片的 `when`、閘門或獲得紅心的獎勵，旁邊都可以寫 `dietAtLeast`（int，至少為 1）：只要玩家記住的餐食中至少有這麼多種不同的食物（已套用 `groups`），它就成立。也可以在 `dietAtLeast` 旁邊加上 `"dietCount": "lifetime"`，統計玩家吃過的每一種不同食物，而不只是記住的餐食；`"dietCount": "memory"` 是預設值，也就是舊的行為。沒有飲食多樣性檔案時它永遠不成立，日誌會記錄一則錯誤。

玩家吃完後，食物實際恢復的飢餓值和飽和度（已計入原版自身的上限）會乘以同一個倍率。這個倍率是 `repeat` 中與該食物已在記住的餐食裡出現的次數對應的一項（一次也沒有時取第 1 項），乘以已達到的最大 `distinct` 所對應的 `variety` 檔位，檔位在檔案中的位置不限。`distinct` 是把清單截到 `memory` 之後，記住的餐食中（包括這一餐）不同食物的種類數。飢餓值的增量按半格四捨五入取整，新的飢餓值保持在 0 到 20 之間。飽和度按同一倍率變化，但不會超過新的飢餓值。在上面的範例中，連續吃的第二個蘋果只恢復一半，記住的第四種不同食物則恢復 1.25 倍。

原版、模組和資料包的所有食物都會計入，包括透過 `overrides` 設定的食物。能恢復 1 點或以上飢餓值的食物一定會被記錄，即使玩家已經吃飽、沒有恢復任何數值，因此飢餓值已滿時吃金蘋果也會計入。不恢復飢餓值的食物，只有在這一餐提高了飢餓值或飽和度時才會計入；藥水和牛奶永遠不計入。蛋糕也會計入，每餐算一片，視為食物 `minecraft:cake`，從原版蛋糕延伸的模組蛋糕方塊也一樣；`groups` 和 `exempt` 會依其物品套用到它。不是食物、蛋糕或覆寫產生之食物的物品，無論恢復多少，都不會計入。提示行遵循相同規則，因此只會在蛋糕和覆寫產生的食物上顯示，其他地方都不顯示。進食記錄按玩家保存，死亡和重新啟動後仍會保留。

金蘋果這樣的變體物品，每種變體算作不同的食物。

除了記住的餐食，每位玩家還有一份終身列表：玩家吃過的每種不同食物，已套用 `groups` 和 `exempt`，且不受 `memory` 裁剪。它在死亡和重新啟動後仍然保留。存檔早於該列表的玩家，會在首次讀取時用記住的餐食補全一次。只有獎勵或 `dietAtLeast` 中寫了 `dietCount` 為 `lifetime` 時才讀取該列表：即心的獎勵或扣除，以及任何 `dietAtLeast`；`repeat` 和 `variety` 始終使用記住的餐食。

## 村民與交易

*合成、戰利品與交易*

`<namespace>/villagers/*.json`

檔案的路徑就是職業的註冊名稱，因此 `mypack/villagers/jeweller.json` 會註冊 `mypack:jeweller`，隨後交易會在 `profession` 中引用它。

```json
{
  "careers": ["gem_cutter", "appraiser"],
  "texture": "mypack:textures/entity/villager/jeweller.png",
  "zombieTexture": "mypack:textures/entity/zombie_villager/jeweller.png"
}
```

| 鍵              | 必填 | 值       | 預設         | 作用                                         |
| --------------- | ---- | -------- | ------------ | -------------------------------------------- |
| `careers`       | 是   | 名稱清單 | 無           | 該職業提供的專業。沒有任何專業的職業會被拒絕 |
| `texture`       | 否   | 材質路徑 | 原版村民     | 村民的外觀                                   |
| `zombieTexture` | 否   | 材質路徑 | 原版殭屍村民 | 殭屍化之後的外觀                             |

### 交易

*村民與交易*

`<namespace>/trades/*.json`

檔案名稱由你自行決定，只會讀取這個資料夾，多個檔案會疊加。

```json
{
  "trades": [
    {
      "profession": "mypack:jeweller",
      "career": "gem_cutter",
      "level": 1,
      "maxUses": 12,
      "buy": { "item": "minecraft:emerald", "min": 2, "max": 4 },
      "buySecondary": { "item": "minecraft:gold_nugget", "min": 1, "max": 2 },
      "sell": { "item": "mypack:ruby", "min": 1 }
    }
  ]
}
```

| 鍵             | 必填 | 值       | 預設 | 作用                              |
| -------------- | ---- | -------- | ---- | --------------------------------- |
| `profession`   | 是   | 職業名稱 |      | 這是誰的交易                      |
| `career`       | 是   | 專業名稱 |      | 其中的哪個專業                    |
| `level`        | 否   | 整數     | `1`  | 出現在哪個交易等級                |
| `maxUses`      | 否   | 整數     | `12` | 鎖定前可以使用的次數              |
| `buy`          | 是   | 物品堆疊 |      | 村民要求的物品                    |
| `buySecondary` | 否   | 物品堆疊 | 無   | 在 `buy` 之外額外要求的第二件物品 |
| `sell`         | 是   | 物品堆疊 |      | 村民給出的物品                    |

物品堆疊由 `item`、`min`（預設為 `1`）和 `max`（預設為 `min`）組成，因此固定價格只需寫 `min`。若要要求或給出帶標籤的堆疊，請加上 `nbt`：

```json
{ "item": "minecraft:potion", "min": 1, "nbt": "{Potion:\"minecraft:healing\"}" }
```

| 鍵     | 必填 | 值                  | 預設  | 作用                                                                                                |
| ------ | ---- | ------------------- | ----- | --------------------------------------------------------------------------------------------------- |
| `item` | 是   | 物品名稱            |       | 物品，格式為 `mod:item` 或 `mod:item:meta`                                                          |
| `min`  | 否   | 整數                | `1`   | 數量，或最低數量                                                                                    |
| `max`  | 否   | 整數                | `min` | 最高數量                                                                                            |
| `nbt`  | 否   | NBT 文字（`{...}`） | 無    | 堆疊的標籤。同樣的文字也可以改接在物品名稱後面，例如 `minecraft:potion{Potion:"minecraft:healing"}` |

凡是將名稱讀取為堆疊的地方，名稱後的 `{...}` 會設定堆疊的標籤；閘門、燃料或其他比較堆疊的檢查，會接受至少具有這些標籤的任何堆疊，因此該物品的普通堆疊不算數。堆疊中已不存在的名稱，同樣會查詢註冊表的更名紀錄。

與 `trades` 並列的 `clear` 陣列會移除某個專業已有的交易。檔案可以只包含 `clear` 而不含 `trades`。

```json
{
  "clear": [
    { "profession": "minecraft:farmer", "career": "farmer", "level": 1 },
    { "profession": "minecraft:librarian", "requires": ["mypack:library"] },
    { "profession": "minecraft:farmer", "career": "farmer", "sells": "minecraft:bread" },
    { "profession": "minecraft:farmer", "buys": ["minecraft:wheat", "#cropPumpkin"] }
  ]
}
```

| 鍵                   | 必填 | 值         | 預設 | 作用                                                             |
| -------------------- | ---- | ---------- | ---- | ---------------------------------------------------------------- |
| `clear`              | 否   | 陣列       | 無   | 要清空的專業，每項為一個物件                                     |
| `clear[].profession` | 是   | 職業名稱   |      | 要移除誰的交易                                                   |
| `clear[].career`     | 否   | 專業名稱   | 全部 | 其中的哪個專業；省略時為該職業的所有專業                         |
| `clear[].level`      | 否   | `1` 到 `5` | 全部 | 要清空的交易等級；省略時為所有等級                               |
| `clear[].requires`   | 否   | 模組列表   | 無   | 僅當這些模組已載入時此項才生效，與其他地方的 `requires` 相同     |
| `clear[].sells`      | 否   | 物品選擇器 | 無   | 只移除交易結果物品符合的交易；該專業的其他交易保留               |
| `clear[].buys`       | 否   | 物品選擇器 | 無   | 只移除兩個價格欄任一符合的物品為價格的交易；該專業的其他交易保留 |

`sells` 與 `buys` 接受一個名稱或一個名稱清單：`mod:item`、`mod:item:meta`、`mod:*`（整個模組）、`#oredictname` 與 `@tab:Label`。兩者同時設定時，交易必須兩者都符合才會被移除。使用 `sells` 或 `buys` 的清空，只會在指定的 `level` 與 `career` 範圍內，從該專業已有的交易清單中移除符合的交易，其餘保留。沒有符合任何物品的選擇器會記錄一行，註明檔案與選擇器，該項不會移除任何東西。

清空會在所有模組都已加入各自交易之後、在你的包中任何交易加入之前，移除原版和其他模組賦予該專業的交易。伺服器啟動時才由模組加入的交易不會被清空。已經擁有交易的村民會保留它們。清空等級 1 而沒有加入任何內容，會讓村民無法交易。整合包的交易現在排在同一等級其他模組交易的後面。

交易也可以取決於開啟視窗的玩家。不符合條件的玩家看不到該交易，其他玩家不受影響。多個條件必須同時成立，而且每次開啟視窗時都會檢查。

```json
{
  "trades": [
    {
      "profession": "minecraft:farmer",
      "career": "farmer",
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

| 鍵                                     | 必填 | 值                   | 預設值 | 作用                                                                                                                                                                                               |
| -------------------------------------- | ---- | -------------------- | ------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `advancement`                          | 否   | `namespace:path`     | 無     | 只有獲得此進度的玩家能看到該交易                                                                                                                                                                   |
| `team`                                 | 否   | 隊伍名稱             | 無     | 只有此計分板隊伍的成員能看到該交易                                                                                                                                                                 |
| `objective`, `scoreAtLeast`            | 否   | 文字，整數           | 無     | 只有在該目標中的分數不低於此值的玩家才能看到該交易。兩者都需要，沒有分數的玩家不符合條件                                                                                                           |
| `notTeam`, `anyTeam`, `tag`, `scoreOf` | 否   | 同配方鎖             | 無     | `team` 也接受清單。`notTeam` 會對這些隊伍的成員隱藏該交易；`anyTeam`（`true`）要求玩家屬於某個隊伍；`tag` 要求具備所有給定的計分板標籤；將 `scoreOf` 設為 `team` 時，會讀取玩家所屬隊伍的資料列    |
| `dimensions`                           | 否   | 維度 ID 或名稱的清單 | 無     | 僅在村民位於其中一個維度時才提供，可用 ID 或名稱指定，例如 `-1` 或 `the_nether`                                                                                                                    |
| `environments`                         | 否   | 環境名稱清單         | 無     | 僅在村民所在位置有其中一個環境生效時才提供。這是交易的條件；環境的 `trades` 清單則是另一種給村民其他交易的方式                                                                                     |
| `seasons`                              | 否   | 季節名稱清單         | 無     | 僅在村民所在維度處於其中一個季節時才提供                                                                                                                                                           |
| `priceScale`                           | 否   | 物件                 | 無     | 將 `buy` 的數量乘以 `clamp(1 + score * perPoint, min, max)` 並四捨五入，最小為 1，最大為堆疊上限。`objective` 和 `perPoint` 必填，`min` 預設為 `0.0`，`max` 預設為 `10.0`，沒有分數的玩家按 0 計算 |

`priceScale` 只改變 `buy`，絕不改變 `buySecondary`。遊戲是透過職業以及物品（`buy`、`buySecondary` 和 `sell`，包括其中繼資料）來區分條件交易與村民其他交易的，因此請指定該職業其他交易都未使用過的物品。若兩筆資料包交易使用相同物品，後者會被略過並寫入日誌。同樣的規則也適用於環境 `trades` 中的條件交易，它們只在該環境內比較，因此兩個環境可各自帶有使用相同物品的交易。已生成交易的村民會保留原有的交易。

---

[目錄](../../HOWTO.md#繁體中文) · [← 上一頁](03-blocks-and-items-2.md) · [下一頁 →](05-creatures-and-hazards-1.md)
