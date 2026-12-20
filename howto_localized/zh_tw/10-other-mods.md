[目錄](../../HOWTO.md#繁體中文) · [← 上一頁](09-control-2.md) · [下一頁 →](11-reference.md)

# 其他模組

## Blast Plaster 整合

*其他模組*

`<namespace>/blastplaster/*.json`

檔案名稱由你決定，只有資料夾會被讀取，而且多個檔案可以疊加。

Blast Plaster 負責處理爆炸後的行為：逐方塊修復彈坑、考量樹木結構的砍伐、掉落物控制。單獨使用時，它讀取一份全域設定。由資源包驅動時，它會**依維度**作答，由資源包附上決定，而不是要求玩家去編輯設定檔。沒有資源包檔案，或沒有安裝 Blast Plaster，這裡的一切都不起作用，該資料夾會被略過，並在日誌中留下一行。

寫在檔案最上層的鍵會套用到所有地方；`dimensions` 區段則依維度 id 為單一維度覆寫它們。資源包沒有指名的任何項目，都保留 Blast Plaster 自己設定檔所寫的內容，所以資源包只設定它在意的那幾項，其餘不去動。

這裡一次列出所有鍵。實際的檔案只寫需要的那些。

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

`explosionMode` 是主要的開關：`HEAL` 會隨時間修復彈坑，`EJECT_DROPS` 會留下坑洞並掉落大約三分之一的方塊（原版行為），`VISUAL_TOSS` 會留下坑洞且什麼都不掉落。由資源包驅動時，預設值是 `EJECT_DROPS`（而不是 Blast Plaster 的 `HEAL`），所以未設定的安裝行為與原版相同。

| 鍵                                                                                                          | 值                                   | 作用                                                                                                                                                                                                                                            |
| ----------------------------------------------------------------------------------------------------------- | ------------------------------------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `explosionMode`                                                                                             | `HEAL`、`EJECT_DROPS`、`VISUAL_TOSS` | 爆炸之後會發生什麼                                                                                                                                                                                                                              |
| `healCreepers`、`healNonPlayerTNT`、`healWither`、`healAll`                                                 | true 或 false                        | `true`：這些爆炸會被處理。`false`：它們不予處理                                                                                                                                                                                                 |
| `processPlayerIgnitedTNT`                                                                                   | true 或 false                        | `true`：玩家點燃的 TNT 與其餘的一起處理。`false`：不予處理                                                                                                                                                                                      |
| `customEntitiesToHeal`                                                                                      | 實體名稱清單                         | 來自其他模組的爆炸，寫成 `modid:entity`                                                                                                                                                                                                         |
| `healFullTrees`                                                                                             | true 或 false                        | `true`：被爆炸削到的樹會整棵被取走或復原，而不是被攔腰截斷。`false`：會被攔腰截斷                                                                                                                                                               |
| `maxTreeSize`                                                                                               | 數字                                 | 一棵樹最多可佔用多少方塊，超過就放著不管                                                                                                                                                                                                        |
| `minimumTicksBeforeHeal`、`randomTickVar`                                                                   | 數字                                 | 多久之後才開始修復，以及修復的步調有多不規則                                                                                                                                                                                                    |
| `overrideBlocks`                                                                                            | true 或 false                        | `true`：修復時覆蓋坑洞裡後來蓋上的東西。`false`：修復時保留坑洞裡後來蓋上的東西原樣                                                                                                                                                             |
| `enableFakeTossedBlocks`                                                                                    | true 或 false                        | `true`：從爆炸中飛出的碎片。`false`：沒有碎片飛出                                                                                                                                                                                               |
| `enableExplosionFlash`                                                                                      | true 或 false                        | `true`：爆炸瞬間的明亮閃光。`false`：沒有閃光                                                                                                                                                                                                   |
| `explosionFlashDuration`、`explosionFlashLightLevel`、`explosionFlashParticleCount`、`explosionFlashPulses` | 數字                                 | 閃光持續多久、燃燒得多亮、噴出多少粒子，以及脈動幾次                                                                                                                                                                                            |
| `enableExplosionSmoke`                                                                                      | true 或 false                        | `true`：事後升起的煙柱。`false`：沒有煙                                                                                                                                                                                                         |
| `explosionSmokeDuration`、`explosionSmokeParticleCount`                                                     | 數字                                 | 煙霧停留多久，以及有多濃                                                                                                                                                                                                                        |
| `playerTNTAlwaysDrops`、`playerTNTDropFullBlocks`                                                           | true 或 false                        | `playerTNTAlwaysDrops` `true`：玩家自己的 TNT 一律掉落真正的物品並移除方塊，不論爆炸模式為何；`false`：依爆炸模式處理。`playerTNTDropFullBlocks` `true`：掉落完整的方塊，如同精準採集；`false`：掉落方塊的一般掉落物                            |
| `enableDropSuppression`、`dtSpecialDrops`                                                                   | true 或 false                        | `enableDropSuppression` `true`：在 `HEAL` 與 `VISUAL_TOSS` 模式中，爆炸不會生成零星物品（種子、木棍、藤蔓）；`false`：可能生成這些物品。`dtSpecialDrops` `true`：Dynamic Trees 方塊只掉落普通原木與木棍；`false`：掉落完整的 Dynamic Trees 物品 |
| `preventMobDrops`                                                                                           | true 或 false                        | `true`：被爆炸炸死的生物不掉落物品。`false`：仍會掉落物品                                                                                                                                                                                       |
| `blockConversions`                                                                                          | 規則清單                             | 被炸到的方塊會變成什麼，而不是照原樣回來，讓建築每炸一次就磨損一級                                                                                                                                                                              |

`blockConversions` 決定被炸到的方塊變成什麼，而不是照原樣回來。一條規則寫成 `<source>=<result>[@chance]`：來源是方塊 id，或前面加 `#` 的方塊標籤；結果是方塊 id，或寫 `nothing` 讓該空間保持空著；機率介於 0.0 到 1.0，預設為 1.0。第一條符合的規則勝出，所以具體的規則要放在寬泛的規則之上，而已經是某條規則結果的方塊永遠不會再被轉換，如此一面牆每次爆炸只會磨損一級，而不會被磨到什麼都不剩。

**完全原版的外觀：** `EJECT_DROPS`，加上 `healFullTrees`、`enableFakeTossedBlocks`、`enableExplosionFlash`、`enableExplosionSmoke`、`preventMobDrops` 和 `playerTNTAlwaysDrops` 全部設為 `false`。每個鍵都可以依維度設定。

**原版用戶端**看不到任何異樣。閃光是唯一會放置方塊的功能，所以 `vanillaClients` 設為 `true` 時它會被強制關閉；其餘全是原版用戶端看得懂的粒子和物品。

不是資源包鍵的項目：Blast Plaster 的除錯日誌，以及它把原木對應到樹葉的配對（樹木的辨識在整個遊戲中必須只有一個答案）。兩者都留在 Blast Plaster 自己的設定檔中。

## 配方檢視檔

*其他模組*

`data/<namespace>/viewer/*.json`（RDPL 用戶端）

檔案名稱由你自行決定，只會讀取這個資料夾，多個檔案會疊加。檢視檔只改變配方檢視器的顯示，不改變遊戲本身：它會加入說明頁、隱藏物品、流體、配方與整個分類、加入物品堆、區分同一物品的不同變體、指定催化劑，並把物品收進群組。它適用於 JEI、REI 與 EMI，沒有其中任何一個時不起作用；鍵下方的表格說明每個檢視器讀取什麼。

```json
{
  "info": [ { "items": ["mypack:rune_blade"], "text": "mypack.info.rune_blade" } ],
  "hide_recipes": { "names": ["minecraft:crafting_table"], "types": ["minecraft:fuel"] },
  "add_items": ["minecraft:diamond_sword{tier:2}"],
  "hide_items": ["minecraft:bedrock", "#forge:ingots/copper"],
  "hide_fluids": ["lava"],
  "subtypes": { "minecraft:diamond_sword": ["tier"] },
  "catalysts": [ { "category": "minecraft:smelting", "items": ["mypack:forge"] } ],
  "remove_catalysts": [ { "category": "minecraft:smelting", "items": ["minecraft:furnace"] } ],
  "hide_info": ["minecraft:clay"],
  "category_order": ["minecraft:smelting", "minecraft:crafting"],
  "add_fluids": ["minecraft:water"],
  "hide_ingredients": [ { "type": "mezz.jei.api.forge.ForgeTypes.FLUID_STACK", "entries": ["minecraft:lava"] } ],
  "groups": [ { "id": "mypack:runes", "name": "mypack.group.runes", "items": ["mypack:rune_blade"] } ]
}
```

| 鍵                 | 作用                                                                                                                                                                                                                                                                                                                                                                               |
| ------------------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`         | 必須存在的模組、命名空間或 `config:` 選項，與其他資源包檔案相同                                                                                                                                                                                                                                                                                                                    |
| `info`             | 每一項列出 `items` 與 `text`。`text` 是語言鍵，繪製頁面時會從資源包的 `assets/<namespace>/lang` 翻譯。寫成 `#name` 的物品代表該物品標籤中的每個物品                                                                                                                                                                                                                                |
| `hide_recipes`     | 配方選擇器的鍵（`names`、`namespaces`、`regex`、`inputs`、`outputs`、`groups`、`paths`、`match`）依配方 id 隱藏合成配方，其他配方則依分類隱藏。`types` 列出 `minecraft:fuel` 這類的 id，並連同其配方一起隱藏每一個分類；下方的表格說明每個檢視器接受哪一種 id。沒有任何已載入外掛註冊的 id 會被記錄，該分類照常顯示                                                                |
| `add_items`        | 加入物品清單的物品堆，寫成物品 id 加上可選的 `{nbt}`，例如 `minecraft:diamond_sword{tier:2}`。JEI 每個物品只顯示一項，所以只與原物品差在 NBT 上的物品堆，要在 `subtypes` 中列出該物品的那些鍵才會顯示。無法辨識的物品會被記錄並略過                                                                                                                                                |
| `hide_items`       | 從物品清單中隱藏的物品。名稱寫法與停用檔案的 `names` 相同，`#name` 代表物品標籤。物品仍留在遊戲中                                                                                                                                                                                                                                                                                  |
| `hide_fluids`      | 從 JEI 中隱藏的流體，依流體 id 指定，例如 `minecraft:lava`。沒有命名空間的名稱會當作 `minecraft`。不是已註冊流體的名稱會被記錄並略過                                                                                                                                                                                                                                               |
| `subtypes`         | 一個物件，從物品 id 對應到頂層 NBT 鍵的清單。該物品的堆疊若在所列的值上不同，會在 JEI 中有各自的項目與配方查詢                                                                                                                                                                                                                                                                     |
| `catalysts`        | 每一項指定 JEI 的 `category` 分類 id，以及作為其催化劑顯示的 `items`，讓該分類的配方頁顯示這些催化劑，查詢它們時也會找到該分類                                                                                                                                                                                                                                                     |
| `groups`           | 每一項有 `id`、一個為語言鍵的 `name`，以及寫法與 `hide_items` 相同的 `items`。REI 會把群組顯示為可收合的項目。JEI 與 EMI 沒有物品群組的 API，所以列出群組的檔案會被記錄，群組不會顯示                                                                                                                                                                                              |
| `remove_catalysts` | 每一項指定一個 JEI `category` id，即檢視器自己的分類，例如 `minecraft:smelting`，以及要從其催化劑中移除的 `items`，不論是哪個模組加入的；分類本身保留。名稱的寫法與 `hide_items` 相同。沒有任何外掛註冊的 id 不會符合任何項目                                                                                                                                                      |
| `hide_info`        | 物品的寫法與 `hide_items` 相同。JEI 的說明分類（`jei.information`）中，凡列出其中任一物品的說明頁都會隱藏，不論是哪個模組加入的                                                                                                                                                                                                                                                    |
| `category_order`   | 分類 id，即檢視器自己的分類，例如 `minecraft:smelting`。列出的分類依此順序排在最前面，其餘分類依原本的順序接在後面。多個檔案依載入順序疊加                                                                                                                                                                                                                                         |
| `add_fluids`       | 加入成分清單的流體，依流體 id 指定，例如 `minecraft:water`，每種 1000 mB。沒有命名空間的名稱會當作 `minecraft`。不是已註冊流體的 id 會寫入日誌並略過                                                                                                                                                                                                                               |
| `add_ingredients`  | 每一項有 `type` 與 `entries`。`type` 是 JEI 的靜態欄位，寫成 `package.Class.FIELD`，例如 `mezz.jei.api.constants.VanillaTypes.ITEM_STACK`；也可以是 REI 或 EMI 的成分類型 id，例如 `minecraft:item` 或 `minecraft:fluid`。`entries` 為註冊表 id，結尾加 `*` 代表萬用字元。它只會找回同一次載入中被檢視器檔案隱藏的內容，不會找回其他模組隱藏的。找不到的類型或項目會寫入日誌並略過 |
| `hide_ingredients` | 與 `add_ingredients` 的項目相同；符合的成分會從檢視器隱藏，成分仍保留在遊戲中。JEI 的流體類型為 `mezz.jei.api.forge.ForgeTypes.FLUID_STACK`，每種流體的 id 如 `minecraft:lava`                                                                                                                                                                                                     |

各檢視器讀取的內容：

| 鍵                 | JEI                          | REI                                                                                                                | EMI                                                                               |
| ------------------ | ---------------------------- | ------------------------------------------------------------------------------------------------------------------ | --------------------------------------------------------------------------------- |
| `info`             | 是                           | 是                                                                                                                 | 是                                                                                |
| `hide_recipes`     | 是，`types` 接受 JEI 分類 id | 是，`types` 接受配方類型 id 或 REI 分類 id；JEI 原版 id 如 `minecraft:fuel` 對應到 REI 的 `minecraft:plugins/fuel` | 是，依選擇器的鍵或 `types` 作用於遊戲配方管理器的配方；`types` 也接受 EMI 分類 id |
| `add_items`        | 是                           | 是                                                                                                                 | 是                                                                                |
| `hide_items`       | 是                           | 是                                                                                                                 | 是                                                                                |
| `hide_fluids`      | 是                           | 是                                                                                                                 | 是                                                                                |
| `subtypes`         | 是                           | 是                                                                                                                 | 是                                                                                |
| `catalysts`        | 是                           | 是                                                                                                                 | 是，`category` 接受 EMI 分類 id                                                   |
| `groups`           | 否                           | 是，以可收合的項目顯示                                                                                             | 否，記錄為不支援                                                                  |
| `remove_catalysts` | 是                           | 是                                                                                                                 | 是，在所有外掛註冊完成後才套用，所以之後才由模組加入的工作站會保留                |
| `hide_info`        | 是                           | 是                                                                                                                 | 是                                                                                |
| `category_order`   | 是                           | 是，排在 REI 分類順序最前面，僅在本次工作階段有效；REI 只在自己儲存時才寫入它的設定                                | 是                                                                                |
| `add_fluids`       | 是                           | 是                                                                                                                 | 是                                                                                |
| `add_ingredients`  | 與 `hide_ingredients` 相同   | 與 `hide_ingredients` 相同；同一項目若同時被加入與隱藏，加入優先                                                   | 與 `hide_ingredients` 相同                                                        |
| `hide_ingredients` | 是                           | 是，類型為 `minecraft:item`、`minecraft:fluid` 或任何 REI 成分類型 id                                              | 是，適用於物品與流體；其他類型會記錄並略過                                        |

每次檢視器啟動時都會讀取這些檔案，因此變更要在檢視器重新啟動後才會顯示。

---

[目錄](../../HOWTO.md#繁體中文) · [← 上一頁](09-control-2.md) · [下一頁 →](11-reference.md)
