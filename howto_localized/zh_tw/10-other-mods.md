[目錄](../../HOWTO.md#繁體中文) · [← 上一頁](09-control-2.md) · [下一頁 →](11-reference.md)

# 其他模組

## Universal Tweaks

*其他模組*

Universal Tweaks 與本模組的數項原版調整重疊。在重疊之處，本模組會退讓（每次都會記錄，並指出略過了什麼），而不是讓兩個模組去修改同一個方法。

| 重疊的項目        | 本模組何時讓步                            |
| ----------------- | ----------------------------------------- |
| `promptLeafDecay` | Universal Tweaks 開啟了 `Fast Leaf Decay` |
| `lenientPaths`    | Universal Tweaks 開啟了 `Lenient Paths`   |
| `cactusMaxHeight` | 已安裝 Universal Tweaks                   |
| `caneMaxHeight`   | 已安裝 Universal Tweaks                   |
| 地獄傳送門返回    | 已安裝 Universal Tweaks                   |

前兩項會從 `config/Universal Tweaks - Tweaks.cfg` 讀取 Universal Tweaks 自己的開關，所以在那裡把其中一項關掉，就會把那項工作交還給本模組。高度這一對沒有這種開關可讀，只有 `Cactus Size` 和 `Sugar Cane Size`，所以只要有 Universal Tweaks 存在，本模組就會讓步，你要改在那裡設定高度。

**地獄傳送門返回**：本模組會記錄你進入地獄的位置，並讓你回到那裡，而不是採用原版的最近傳送門搜尋。Universal Tweaks 有自己的處理方式，所以只要安裝了它，這項就會被完全略過。

**這一切都不會影響資源包。** 上面所說的一切，都是針對 Minecraft 自己的仙人掌、甘蔗、樹葉、小徑和傳送門。你的資源包所定義的方塊帶有它們自己的行為，而 `portals/*.json` 下的資源包傳送門是另一套系統，Universal Tweaks 完全看不到。

## Mo' Villages

*其他模組*

Mo' Villages 新增村莊生態域，並替換村莊的材料，這兩件事資源包也都可以設定。與 Universal Tweaks 的重疊不同，這裡是資源包擁有最後決定權。

| 重疊的項目                | 會發生什麼事                                                                                                                                     |
| ------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------ |
| 村莊的 `structureSpacing` | Mo' Villages 在本模組提出要求之後，會依 `villageDistance` 設定自己的間距。如果資源包指定了間距，本模組會把資源包的數字放回去，並在日誌中說明一次 |
| `villageBlocks`           | Mo' Villages 依生態域替換村莊材料，並把替換標記為最終結果。資源包的對應表會在那之後套用，所以資源包優先                                          |
| 村莊的 `structureBiomes`  | Mo' Villages 把它的生態域加進遊戲自己的清單中。資源包的白名單仍然決定什麼能留下                                                                  |

這裡沒有任何東西需要開啟。如果資源包沒有指定間距，也沒有指定方塊對應表，Mo' Villages 就會維持原樣，任它隨意運作。

兩者同時安裝時，有兩件事值得知道。Mo' Villages 也會設定 `minTownSeparation`，這在 1.12 中完全沒有作用：這個欄位寫入一次後，遊戲和本模組都從不讀取。另外，村莊的方塊是由 Mo' Villages 在 `villageBlocks` 執行之前依生態域決定的，所以同時對應原本的方塊和 Mo' Villages 替換成的方塊，就能涵蓋任一種村莊，也就是 `minecraft:cobblestone=...` 和 `minecraft:brick_block=...` 一起寫。

## CoFH World

*其他模組*

需要 CoFH World 的模組在沒有它的情況下也能載入，這項需求會被自動移除，但真正呼叫其 API 而會當機的模組除外。

它們自己的生成於是不會發生，因為讀取它們 `assets/<modid>/world/*.json` 的正是 CoFH World。資源包應當負責補上這一塊。

若不這麼做，`readCofhWorldFiles` 會直接從模組 jar 中讀取這些檔案，並透過本模組來生成它們。它預設為 `false`，而且在安裝了真正的 CoFH World 時會退讓，由後者照常生成。每個會產出東西的 CoFH 生成器和分佈都會被轉換，對應到上面的形狀與分佈方式。這些形狀是本模組自己的幾何，所以湖或尖塔看起來不會完全一樣。加權的結構清單、旋轉與鏡像表、忽略方塊清單，以及石筍的錐度全都會一併帶過來。錐度是依形狀而非公式來比對，所以尖塔的輪廓很接近，但並不完全相同。

把這些檔案轉寫成資源包是受支援的做法，也是改變它們所生成內容的唯一途徑。

## Lost Cities

*其他模組*

Lost Cities 用自己的生成器取代主世界生成器，所以任何接在一般生成器上的東西，在它的世界裡都會失效。只在安裝了 Lost Cities 時才載入的相容程式碼，會帶過來三樣東西：

- `generatorOptions` 塑造城市之間與城市之下的陸地。Lost Cities 只讀取雜訊設定，所以地面高度、水位、洞穴、湖泊和結構開關都來自它自己的設定檔，`seaLevel` 在它的世界裡不起作用；日誌中的摘要也會這麼說。`terrainWorldTypes` 像對待其他類型一樣管控它，以 `lostcities` 來比對。
- 虛空世界可以運作，完全封鎖生態域清單所造成的虛空世界也包括在內。城市和陸地都不見了，而平台和出生點的行為與其他地方相同。
- 資源包生態域的 `stoneBlock` 會取代其下的石頭，Lost Cities 擁有的每一種地貌類型都適用，包括一般、浮空、太空和洞窟。

城市本身不是本模組可以更動的。它們有多大、多常見，建築由什麼構成，地面和水位，這一切都在 `config/lostcities` 下 Lost Cities 自己的設定檔裡，它的建築 JSON 則透過同一處的 `assets` 設定來處理。提供 Lost Cities 世界的資源包，會把這些檔案一併附上，就像附上任何其他模組的設定一樣。

把 `worldType` 設為 `lostcities`，會讓每個新世界都成為 Lost Cities 世界，就像讓它成為 `biomesop` 或 `realistic` 一樣。強制指定類型會捨棄世界原本會帶有的設定，所以世界會落在 Lost Cities 的預設設定檔上，而 `config/lostcities/general.cfg` 中的 `defaultProfile` 指明那是哪一個。反過來說，強制指定其他類型的資源包，會讓選了 Lost Cities 的玩家失去它，所以打算讓這個選擇保持開放的資源包，要把 `lostcities` 加進 `worldTypeExceptions`。

其他一切本來就沒經過生成器，運作方式與任何地方都相同：資源包的世界生成、礦石與生態域封鎖、結構間距與生成器、平整基岩、回溯生成、預先生成，以及它的兩個箱子戰利品表，都會像其他戰利品表一樣覆寫與注入。

## Blast Plaster 整合

*其他模組*

`<namespace>/blastplaster/*.json`

檔案名稱由你決定，只會讀取這個資料夾，而且多個檔案會疊加。

Blast Plaster（本模組的相依項目）負責處理爆炸後的行為：逐個方塊修復彈坑、能辨識樹木的砍伐、掉落物控制。它本身只讀取一份全域設定。由資源包驅動時，它會**依維度**回應，由資源包提供決定，而不是要玩家去編輯設定檔。村莊的伐樹也沿用它的樹木幾何，這就是為什麼新道路上方的樹會整棵倒下。沒有資源包檔案時，Blast Plaster 的行為與單獨安裝時完全相同。

寫在檔案最上層的鍵會套用到所有地方；`dimensions` 區段則依維度 id 為單一維度覆寫它們。資源包沒有指名的任何項目，都保留 Blast Plaster 自己設定檔所寫的內容，所以資源包只設定它在意的那幾項，其餘不去動。

一次列出所有的鍵。實際的檔案只會寫它需要的那些。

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
  "blockConversions": ["minecraft:stone=minecraft:cobblestone@0.75", "#logWood=minecraft:log:0@0.5"],
  "dimensions": {
    "-1": { "explosionMode": "HEAL", "minimumTicksBeforeHeal": 200 },
    "1": { "enableExplosionSmoke": false }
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

`blockConversions` 決定被炸到的方塊會變成什麼，而不是照原樣回來。規則的寫法是 `<source>=<result>[@chance]`：來源是方塊 id、帶有 meta 的方塊 id（`minecraft:log:1`），或前面加 `#` 的礦物字典名稱；結果是方塊 id、帶有 meta 的方塊 id，或是 `nothing`，表示讓該處留空；機率從 0.0 到 1.0，預設為 1.0。第一條符合的規則優先，所以具體的規則要放在廣泛的規則之上，而已經是某條規則結果的方塊，不會再被轉換，所以一面牆每炸一次只會退一級，而不是磨損到什麼都不剩。

**完全原版的外觀：** `EJECT_DROPS`，加上 `healFullTrees`、`enableFakeTossedBlocks`、`enableExplosionFlash`、`enableExplosionSmoke`、`preventMobDrops` 和 `playerTNTAlwaysDrops` 全部關閉。每個鍵都可以依維度設定。

**原版用戶端**看不到任何異樣。閃光是唯一會放置方塊的功能，所以 `vanillaClients` 設為 `true` 時它會被強制關閉；其餘全是原版用戶端看得懂的粒子和物品。

不是資源包鍵的項目：Blast Plaster 的除錯日誌，以及它把原木對應到樹葉的配對（樹木的辨識在整個遊戲中必須只有一個答案）。兩者都留在 Blast Plaster 自己的設定檔中。

## Tinkers' Construct 材料

*其他模組*

`<namespace>/tinker_materials/*.json`

檔案名稱由你決定，只會讀取這個資料夾，而且多個檔案會疊加。檔案會把材料加入 Tinkers' Construct，或是它的 Antique 版本，並在啟動時於 Tinkers 完成載入之前讀取，所以部件的鑄造，以及 Tinkers 依材料的流體建立的熔爐配方，都會包含這些材料。`requires` 不符合的檔案會被略過。

```json
{
  "requires": ["tconstruct"],
  "materials": [
    {
      "id": "ruby",
      "color": "#E0115F",
      "head": { "durability": 300, "speed": 6.0, "attack": 3.0, "level": 2 },
      "handle": { "modifier": 1.1, "durability": 50 },
      "extra": { "durability": 80 },
      "bow": { "drawSpeed": 1.0, "range": 1.0, "damage": 0.0 },
      "traits": ["dense"],
      "ore": "ingotRuby",
      "fluid": "ruby"
    }
  ]
}
```

| 鍵         | 必填 | 值           | 預設 | 作用                                                                                                                       |
| ---------- | ---- | ------------ | ---- | -------------------------------------------------------------------------------------------------------------------------- |
| `requires` | 否   | 文字清單     | 無   | 必須存在的模組 id、資料包命名空間或 `config:` 選項                                                                         |
| `id`       | 是   | 文字         | 無   | 材料的 id，小寫且不含空格。Tinkers 已有的 id 會被記錄並略過                                                                |
| `color`    | 否   | `#RRGGBB`    | 白色 | 材料在工具渲染中的顏色                                                                                                     |
| `head`     | 否   | 物件         | 無   | 頭部數值：`durability`（預設 100）、`speed`（1.0）、`attack`（1.0），以及挖掘等級 `level`（0）。省略時，此材料不會製作頭部 |
| `handle`   | 否   | 物件         | 無   | 柄的數值：`modifier` 為耐久倍率（1.0），以及 `durability`（0）。省略時，此材料不會製作柄                                   |
| `extra`    | 否   | 物件         | 無   | 額外部件的數值：`durability`（0）。省略時，此材料不會製作額外部件                                                          |
| `bow`      | 否   | 物件         | 無   | 弓的數值：`drawSpeed`（1.0）、`range`（1.0）與 `damage`（0.0）。省略時，此材料不會製作弓的部件                             |
| `traits`   | 否   | 文字清單     | 無   | 材料預設具有的 Tinkers 特性 id。未知的特性會被記錄並略過，其餘特性照常套用                                                 |
| `ore`      | 否   | 礦物字典名稱 | 無   | 材料的錠狀物品，以及為它顯示的物品。請填完整名稱，例如 `ingotRuby`                                                         |
| `fluid`    | 否   | 流體名稱     | 無   | 已註冊的流體，讓材料可以鑄造。未註冊的流體會略過整個材料                                                                   |

材料顯示的名稱是語言鍵 `material.<id>`，由資料包自己的語言檔提供。RDPL 不會為錠狀物新增熔爐熔化配方；部件的鑄造配方由 Tinkers 直接依流體建立。流體必須在 RDPL 讀取檔案之前註冊，資料包提供的流體符合這點，但這一點尚未在實際執行中確認。`vanillaClients` 設為 `true` 時，這裡的內容都不會註冊，與其他加入遊戲的內容相同。

## Mekanism 注入類型

*其他模組*

`<namespace>/infusion_types/*.json`

檔案名稱由你決定，只會讀取這個資料夾，而且多個檔案會疊加。檔案會把注入類型加入 Mekanism，也就是冶金注入機接受的注入種類，並可以讓物品成為某種注入的來源。類型在啟動時註冊，早於方塊材質的拼接，所以圖示會直接從資料包取得，不需要其他步驟。模組自己的配方橋接會以名稱取用新類型，就像 `mekanism:metallurgic_infuser` 透過 `infuse` 做的那樣。

```json
{
  "requires": ["mekanism"],
  "types": [
    {
      "name": "sapphire",
      "texture": "mypack:blocks/infuse/sapphire",
      "items": [ { "item": "mypack:sapphire_dust", "amount": 10 } ]
    }
  ]
}
```

| 鍵         | 必填 | 值       | 預設 | 作用                                                                                                                                                            |
| ---------- | ---- | -------- | ---- | --------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires` | 否   | 文字清單 | 無   | 必須存在的模組 id、資料包命名空間或 `config:` 選項                                                                                                              |
| `name`     | 是   | 文字     | 無   | 類型的名稱。Mekanism 已有的名稱會被記錄並略過                                                                                                                   |
| `texture`  | 是   | 資源位置 | 無   | 圖示，即 `textures/` 之下的路徑。`mypack:blocks/infuse/sapphire` 對應 `assets/mypack/textures/blocks/infuse/sapphire.png`，是 16 乘 16 的圖片。只有用戶端需要它 |
| `items`    | 否   | 物件清單 | 無   | 計為此注入的物品。每個項目都有 `item`（寫法與其他資料包資料夾相同）和 `amount`（1 以上）。錯誤的物品或數量會被記錄，並略過該項                                  |

遊戲中類型的名稱是語言鍵 `infuse.<name>`，由資料包的語言檔提供。伺服器也需要這個檔案，因為儲存的機器或物品會記下類型名稱，Mekanism 載入時會依此名稱查找。單一類型的錯誤會被記錄，不會阻止其他類型。

## 墓碑模組

*其他模組*

不需要任何設定。`player_loot` 物品會在任何墓碑模組讀取之前，併入一般的死亡掉落物，所以它們會跟著物品欄一起進入墓碑，Gravestone、GraveStone Mod、Corail Tombstone 以及其他任何讀取死亡掉落清單的模組都適用。每個項目中的 `dropLoose` 會繞過掉落清單，讓物品散落在地上給擊殺者，而不是進入墓碑。鍵以及 `dropLoose` 的注意事項：[玩家戰利品](04-crafting-loot-and-trade.md#玩家戰利品)。

## 配方檢視檔

*其他模組*

`<namespace>/viewer/*.json`（RDPL 用戶端）

檔案名稱由你決定，只會讀取這個資料夾，而且多個檔案會疊加。檢視檔用來調整 JEI 的顯示內容，不會改變遊戲本身：它可以加入說明頁、隱藏物品、流體、配方與整個分類、加入物品堆、區分同一物品的不同變體，並指定催化劑。沒有安裝 JEI 時，它不會產生任何作用。Had Enough Items（HEI）採用 JEI 的外掛機制，因此也會讀取這些檔案。

```json
{
  "info": [ { "items": ["mypack:rune_blade"], "text": "mypack.info.rune_blade" } ],
  "hide_recipes": { "names": ["minecraft:crafting_table"], "types": ["minecraft.fuel"] },
  "add_items": ["minecraft:diamond_sword{tier:2}"],
  "hide_items": ["minecraft:bedrock", "#ingotCopper"],
  "hide_fluids": ["lava"],
  "subtypes": { "minecraft:diamond_sword": ["tier"] },
  "catalysts": [ { "category": "minecraft.smelting", "items": ["mypack:forge"] } ]
}
```

| 鍵             | 作用                                                                                                                                                                                                                                                                                                       |
| -------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`     | 必須存在的模組、命名空間或 `config:` 選項，與每個資源包檔案一樣                                                                                                                                                                                                                                            |
| `info`         | 每一項包含 `items` 與 `text`。`text` 是語言鍵，繪製頁面時會由資源包的 `assets/<namespace>/lang` 翻譯。寫成 `#名稱` 的物品，代表該礦物辭典名稱下的所有物品                                                                                                                                                  |
| `hide_recipes` | 配方選擇器的鍵（`names`、`namespaces`、`regex`、`inputs`、`outputs`、`groups`、`match`）依 id 隱藏合成配方；JEI 只提供合成配方的 id，其他配方則依分類隱藏。`types` 列出要隱藏的 JEI 分類 id，例如 `minecraft.fuel`，會連同該分類的所有配方一併隱藏。沒有任何已載入外掛註冊的 id 會寫入日誌，該分類照常顯示 |
| `add_items`    | 加入物品清單的物品堆，寫成物品 id，可選擇加上 `{nbt}`，例如 `minecraft:diamond_sword{tier:2}`。JEI 每個物品只顯示一項，因此只有 NBT 不同的物品堆，必須在 `subtypes` 中為該物品列出那些 NBT 鍵才會出現。未知的物品會寫入日誌並略過                                                                          |
| `hide_items`   | 從物品清單隱藏的物品。名稱的寫法與停用檔的 `names` 相同，`#名稱` 代表礦物辭典名稱。這些物品仍留在遊戲中                                                                                                                                                                                                    |
| `hide_fluids`  | 從 JEI 隱藏的流體，以流體名稱書寫，例如 `lava`。不是已註冊流體的名稱會寫入日誌並略過                                                                                                                                                                                                                       |
| `subtypes`     | 物件，將物品 id 對應到頂層 NBT 鍵的清單。同一物品的堆疊只要所列鍵的值不同，就會在 JEI 中各自有獨立的項目與配方查詢                                                                                                                                                                                         |
| `catalysts`    | 每一項指定一個 JEI `category` id，以及要作為其催化劑顯示的 `items`，讓該分類的配方頁顯示這些物品，查詢這些物品時也會找到該分類                                                                                                                                                                             |
| `groups`       | JEI 沒有物品群組的 API，因此帶有群組的檔案每次重新載入都會寫入一次日誌，群組不會顯示                                                                                                                                                                                                                       |

檢視檔會由 `/rdpl reload` 重新讀取，因為 JEI 每當資源重新載入時都會自行重新啟動；F3+T 也會做同樣的事。

---

[目錄](../../HOWTO.md#繁體中文) · [← 上一頁](09-control-2.md) · [下一頁 →](11-reference.md)
