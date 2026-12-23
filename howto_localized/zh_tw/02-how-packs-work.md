[目錄](../../HOWTO.md#繁體中文) · [← 上一頁](01-getting-started.md) · [下一頁 →](03-blocks-and-items-1.md)

# 資源包如何運作

## 定義如何運作

*資源包如何運作*

資源包的資料夾有兩種用途：一些用來描述新事物，其餘的用來取代遊戲或模組已有的檔案，後者見[可以覆寫的內容](#可以覆寫的內容)。對於第一種，路徑就是識別：位於 `assets/mypack/blocks/ruby_ore.json` 的檔案會註冊一個名為 `mypack:ruby_ore` 的方塊。

註冊發生在 Forge 提供的最低優先順序，所以如果真正的模組註冊了同名內容，就由模組勝出，你的檔案會被忽略。這裡沒有任何東西可以取代模組。

當兩個資源包定義相同的 id 時，載入順序中最後的資源包獲勝，日誌會說明它取代了哪一個。隊伍與計分目標的名稱是例外：保留第一個，日誌會將後面的那個回報為錯誤。

**界線在哪裡。** 凡是需要自己的方塊實體、GUI、物品欄或逐刻邏輯的東西，都需要真正的模組。除此之外的一切都可以做。

### 你的命名空間就是你的模組

*定義如何運作*

你選擇的命名空間，在一切實際用途上都相當於一個模組 id。它不會作為模組被載入，也永遠不會出現在模組清單中，但所有讀取模組 id 的地方都會讀取你的命名空間：

- 登錄名稱形如 `mypack:ruby_ore`，與模組的完全一樣，並且會寫入每一個包含它們的存檔。
- [世界範本](06-the-world-1.md#世界範本)的 `settings` 中的礦石、生態域、生成器與配方白名單都會比對它，因此 `"oreWhitelist": ["mypack"]` 會保留你的礦石，並擋掉其他所有人的礦石。
- `/rdpl which`、`/rdplserver oregen` 與各類報告都依它分組。
- JEI、礦物辭典與其他模組的查詢，都以同樣的方式看待它。

所以請在一開始選定一個名稱，之後永遠不要更改。重新命名命名空間會讓世界中已經放置的一切變成孤兒，就像模組更改自己的 id 一樣，而 `registry_remap` 正是用來修復這個問題的。

這是雙向的：`requires` 既接受已安裝的模組 id，也同樣接受資源包命名空間，因此一個資源包可以依賴另一個，並在後者未安裝時被跳過。

**缺少模組會讓遊戲停止，就像模組自己的依賴一樣。** 你的資源包中任何位置的 `requires` 所列出的每個模組 id，都會在任何內容載入之前，作為本模組的依賴交給 Forge。如果有一個沒有安裝，你會在用戶端或專用伺服器上看到標準的「缺少模組」畫面，列出所需的模組，期間不會生成或註冊任何東西。

缺少的*資源包*則不同。資源包命名空間不是模組，因此永遠不會觸發那項檢查，該定義會被跳過，`logs/rdpl.log` 會寫入一行說明缺少了什麼，遊戲則繼續執行。如果你預期的某個方塊沒有出現在創造模式分頁中，首先應該查看的就是那行日誌。

`requires` 只接受單純的 id。沒有版本範圍語法，所以它只能表明某個模組必須存在，而不能指定是哪個版本。

本模組自己的兩個 id，`resourcedatapackloader` 與 `resourcedatapackloader_mixin`，是保留的。在它們之下定義內容會被忽略並記入日誌，因為那等於宣稱擁有本模組所註冊的東西。覆寫本模組自己的資產仍然沒有問題，只是不能在那裡註冊內容。

下面的每個表都遵循[如何閱讀表格](01-getting-started.md#如何閱讀表格)中的慣例。

大多數定義也接受 `requires`，這是一份由模組 id 或資源包命名空間組成的清單，列出的項目必須存在，否則該檔案會被跳過。

### 資源包選項

*定義如何運作*

資源包可以在 `assets` 旁邊帶一個 `config` 資料夾，其中存放由真假選項及其預設值構成的 JSON 檔案：

    PackA.zip/config/options.json
    { "enableTestingContent": true, "enableLoserBlocks": false }

頂層帶有 `"hide": true` 的檔案，會讓該資源包的選項完全不出現在選項畫面與產生的檔案中，而這些選項仍會依預設值控制內容。有兩種情況需要這樣做：尚未準備好發布的內容，以及範本資源包，其選項只是把各定義串聯起來的機制，而不是任何人應該去做的選擇。移除該鍵即可發布它們。這也可以逐個選項使用：選項物件內部的 `"hide": true` 只會隱藏那一個選項，這樣已完成的資源包就能帶有控制未完成內容的開關，或範本閘門，而兩者都不會顯示出來：

    { "enablePackB": { "default": false, "hide": true } }

由於被隱藏的選項無法切換，預設為 true 而被隱藏的選項實際上等於強制設為 `true`，適用於必須透過選項機制保持串接、但不屬於任何人選擇的內容。

選項也可以是一個帶有說明的物件，說明會顯示在選項畫面中該選項名稱的下方：

    { "enableTestingContent": { "default": true, "description": "Registers the test blocks and items" } }

選項檔案接受的所有鍵：

```json
{
  "hide": false,
  "enableTestingContent": true,
  "enableLoserBlocks": {
    "default": false,
    "hide": true,
    "description": "Registers the loser blocks"
  },
  "stages": {
    "provider": "tags"
  }
}
```

| 鍵              | 必填 | 值             | 預設                         | 作用                                                                                                                                    |
| --------------- | ---- | -------------- | ---------------------------- | --------------------------------------------------------------------------------------------------------------------------------------- |
| 選項名稱        | 是   | 布林值，或物件 |                              | `true`：選項以 `true` 開始，內容從一開始就生效。`false`：選項以 `false` 開始，內容要等使用者切換後才會生效。物件則帶有下面三個鍵        |
| 頂層的 `hide`   | 否   | 布林值         | `false`                      | `true`：讓此資源包的選項完全不出現在選項畫面與產生的檔案中，而它們仍會依預設值控制內容。`false`：選項顯示在選項畫面中，並寫入產生的檔案 |
| `default`       | 是   | 布林值         |                              | 使用者變更之前的選項值。沒有布林值 `default` 的物件會被忽略，並產生警告                                                                 |
| 選項內的 `hide` | 否   | 布林值         | `false`                      | `true`：隱藏那一個選項，使其無法切換並保持預設值。`false`：在選項畫面中顯示該選項，且可以切換                                           |
| `description`   | 否   | 字串           | 無                           | 顯示在選項畫面中該選項名稱的下方                                                                                                        |
| 頂層的 `stages` | 否   | 物件           | `{"provider": "gamestages"}` | 不是選項：它決定階段存放在哪裡。`provider` 為 `gamestages` 或 `tags`，見下方段落                                                        |

頂層的 `stages` 物件不會被當成選項讀取。它決定 `hasStage`、`addStage`、`removeStage` 與階段條件所用的階段存放在哪裡。`gamestages` 為預設值，安裝 GameStages 時，階段就是 GameStages 的階段，因此 GameStages 自己的指令與其他模組的階段檢查也看得到。`tags`，或是沒有安裝 GameStages 的遊戲，階段則是玩家身上的標籤。由第一個設定 `provider` 的資源包決定其值；之後若有資源包指定不同的值，會寫入日誌並忽略，未知的值同樣如此。根資源包不會讀取這個設定。

啟動時，資源包的選項檔案會變成一個歸使用者所有的真正設定檔，以資源包命名，即 `rdploader/config/PackA.json`，建立時帶有資源包的預設值，並在資源包更新時合併，因此新選項會加入，而不會動到使用者已設定的內容。變更會在下次遊戲啟動時生效，只有語言閘門讀取的選項例外，按下「完成」後立即生效。選項只屬於具名的資源包，也就是 zip，因為產生的檔案是以資源包命名；`rdploader/assets` 下的散裝檔案沒有資源包名稱，也不帶選項，所以如果需要開關，請把散裝內容壓縮成具名的資源包。

如果其中一個檔案不是有效的 JSON，它會以資源包的預設值重寫，而你原本的檔案會保留在旁邊，檔名為 `<pack>.json.bak`，日誌也會說明。模組自己的設定檔在移除模組不再有的鍵之前，也會先備份：第一份副本的檔名以 `.bak` 結尾，之後的副本則在檔名中帶有日期與時間，因此第一份不會被覆寫。

任何定義的 `requires` 清單都可以用 `config:` 項目指定一個選項：`"requires": ["config:enableTestingContent"]` 只會在該選項為 true 時註冊該內容，就如同缺少模組時會跳過一樣。只寫名稱時會檢查每個資源包的檔案，且所有定義了該名稱的資源包必須一致；`"config:PackA:enableTestingContent"` 則指定單一資源包。沒有任何資源包定義的選項視為 false，並只警告一次。

`file:` 項目則以遊戲資料夾下是否存在某個檔案或資料夾作為條件，用來把內容與 RDPL 自己的資源包以外的東西連動，例如另一個模組的資源包：`"requires": ["file:config/StarMaker/resources/0_jackspace2_celestialpack.zip"]` 只會在安裝了那個確切的檔案時才註冊該內容。路徑是相對於遊戲資料夾，一律使用正斜線，且不得含有 `..`。

`class:` 項目以 Java 類別是否存在作為條件，要寫完整名稱：`"requires": ["ic2", "class:ic2.core.recipe.MachineRecipeHelper"]` 只會在找得到該類別時才註冊該內容。它能分辨兩個共用同一個模組 id 的模組，例如 IC2 與 IC2 Classic，方法是找一個只有其中一方才有的類別。查找時不會執行該類別，結果會在本次遊戲期間保留。

### 繼承定義

*定義如何運作*

方塊或物品定義可以用 `"inherits"` 從同一類型的另一個定義開始，指定任一變體的登錄名稱，然後覆寫有差異的部分：

    { "inherits": "mypack:ruby_ore",
      "variants": { "sapphire_ore": { "meta": 0, "hardness": 4.0 } } }

子定義會複製父定義檔案與所指定變體的每一項數值，檔案順序無關緊要，繼承鏈從父層開始解析，而循環或缺少父層的情況會被記入日誌，子定義則保持原樣。子定義所寫的欄位會取代繼承而來的值；巢狀的變體屬性會逐項覆寫，但 `requires` 這類清單則是整份取代，因此請寫出想要的完整清單。方塊只能繼承方塊，物品只能繼承物品。

維度和生物群系檔案以同樣方式繼承，只是按檔案而不是按變體。`"inherits"` 寫同類的另一個檔案，可以是 `namespace:path`，也可以只寫同一命名空間內的路徑，子檔案從它的副本開始：

    { "inherits": "mypack:ruby_overworld",
      "id": 13,
      "sky": { "fogColor": "112233" } }

子檔案寫出的鍵會取代繼承的值，但 `terrain`、`biomes`、`sky`、`placement` 這類頂層物件會再往下合併一層：子檔案的鍵優先，父檔案的其他鍵保留。這些鍵內部的所有內容以及每個清單都整體取代。`id` 和 `suffix` 從不繼承，所以維度子檔案仍需自己的 `id`。`requires` 與其他清單一樣被繼承，要清空請寫 `"requires": []`。繼承鏈從父級開始解析，檔案順序無關緊要，出現循環或父級缺失時會記錄到 `rdpl.log`，子檔案保持原樣。兩個包有同名檔案時，由勝出的那個包提供父級。以原版生物群系為基礎的生物群系請用 `baseBiome`；`inherits` 只能寫 RDPL 的生物群系檔案。

### 方塊與物品範本

*定義如何運作*

父定義可以是一個永遠不會進入遊戲的純範本，因為繼承讀取的是定義檔案本身，而不是已註冊的內容。把範本放在一個強制設為 `false` 的隱藏選項之後，它就不會註冊任何東西，而它的數值仍可被繼承：

`config/options.json`

```json
{
  "templates": { "default": false, "hide": true, "description": "Never on, parents only" }
}
```

`assets/jacksmod/blocks/ore_template.json`

```json
{
  "type": "ore",
  "material": "rock",
  "soundType": "stone",
  "harvestTool": "pickaxe",
  "harvestToolLevel": 2,
  "creativeTab": "jacksmod:tab",
  "expDrop": { "min": 2, "max": 5 },
  "requires": ["config:templates"],
  "variants": {
    "ore_template": { "meta": 0, "hardness": 3.0, "resistance": 5.0 }
  }
}
```

`assets/jacksmod/blocks/jacks_ore.json`

```json
{
  "inherits": "jacksmod:ore_template",
  "requires": [],
  "variants": {
    "jacks_ore": { "meta": 0, "hardness": 4.0 }
  }
}
```

範本永遠不會註冊，而 `jacks_ore` 會帶著範本的材料、音效、工具、分頁、經驗值掉落與抗性註冊，只覆寫硬度。子定義必須寫出自己的 `requires`，這裡清為空清單，因為否則它會繼承父定義的 `requires`，並隨之消失。 維度或生物群系的父級同樣可以作為範本，由同一個強制設為 `false` 的選項控制；範本維度仍需要 `id`，請給它一個沒有維度使用的值。

## 可以覆寫的內容

*資源包如何運作*

- **模組資產資料夾中的任何東西**，包括材質、模型、方塊狀態、語言檔案、音效、字型、啟動畫面標語、指南書與手冊
- **進度與戰利品表**，在伺服端處理，因此在專用伺服器上也能運作
- **配方**，取代模組的配方，或新增你自己的
- **結構範本**，即模組用於生成建築的 `.nbt` 檔案，位於 `<namespace>/structures/` 下
- **函數**，即位於 `<namespace>/functions/` 下的 `.mcfunction` 檔案
- **登錄表重新命名**，在模組更改方塊或物品名稱時，讓舊世界仍能運作
- **配方移除**，依名稱、命名空間或產出刪除合成配方
- **配方替換**，在所有使用該物品的合成和燒煉配方中，把一種物品替換為另一種，見[配方替換](04-crafting-loot-and-trade.md#配方替換)
- **停用的方塊與物品**，讓任何方塊或物品退出遊戲，見[停用的方塊與物品](04-crafting-loot-and-trade.md#停用的方塊與物品)
- **戰利品注入**，在戰利品表中加入一個池，而不是取代整張表；`requires` 為清單，列出必須存在的模組 ID、資料包命名空間或 `config:` 選項，缺少任何一項時會略過該檔案
- **戰利品移除**，從戰利品表中取出某個條目或某種物品，或清空該表，而不取代整張表
- **玩家戰利品**，在玩家死亡時擲出戰利品表，可疊加在其所攜帶的物品之上，也可取而代之
- **靈魂綁定物品**，讓帶有標記的物品在死亡和重生後依然保留
- **方塊掉落物**，在玩家破壞任何方塊時，為其增加或取代掉落的東西
- **繁殖食物**，新增動物用來繁殖的食物，對部分動物還包括可讓其跟隨的食物，見[繁殖食物](04-crafting-loot-and-trade.md#繁殖食物)
- **既有方塊、物品與藥水的屬性**，包括硬度、光照、堆疊數量、任何東西上的食物，以及藥水的效果，見[屬性覆寫](03-blocks-and-items-2.md#屬性覆寫)
- **既有的生物**，遊戲或模組已有的生物之屬性、任務、音效、旗標與生成，見[更改既有的生物](05-creatures-and-hazards-1.md#更改既有的生物)
- **礦物辭典名稱、熔爐配方、燃料燃燒時間、創造模式分頁與音效事件**

這些資料夾在設定中各有一個開關，因此模組包可以不動資源包，就把其中一項設為 `false`：

| 選項               | 類別       | 預設    | 作用                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| ------------------ | ---------- | ------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `load`             | `content`  | `true`  | `true`：註冊 `blocks/*.json` 與 `items/*.json` 中的方塊和物品。`false`：不註冊，包含它們的世界會出現缺失的方塊，且需要重新啟動                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `oreDictionary`    | `content`  | `true`  | `true`：套用 `oredict/*.json`。`false`：不套用這些檔案                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `removals`         | `recipes`  | `true`  | `true`：套用 `recipe_removals/*.json`。`false`：不套用這些檔案                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `swaps`            | `recipes`  | `true`  | `true`：套用 `recipe_swaps/*.json` 與 `craft_rules/*.json`。`false`：不套用這些檔案                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `disableOverrides` | `recipes`  | `false` | `true`：本模組不取代或新增配方，只有在另一個 coremod 與配方載入發生衝突時才需要。`false`：本模組會取代或新增配方                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `lootInjections`   | `data`     | `true`  | `true`：套用 `loot_injections/*.json`。`false`：不套用這些檔案                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `lootRemovals`     | `data`     | `true`  | `true`：套用 `loot_removals/*.json`。`false`：不套用這些檔案                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `mobDrops`         | `data`     | `true`  | `true`：套用 `mob_drops/*.json`。`false`：不套用這些檔案                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `breeding`         | `data`     | `true`  | `true`：套用 `breeding/*.json`。`false`：不套用這些檔案                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `enchanting`       | `data`     | `true`  | `true`：套用 `enchanting/*.json`。`false`：不套用這些檔案                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `affixes`          | `data`     | `true`  | `true`：套用 `affixes/*.json` 和 `gems/*.json`。`false`：不套用這些檔案                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `blockDrops`       | `data`     | `true`  | `true`：套用 `block_drops/*.json`。`false`：不套用這些檔案                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `registryRemaps`   | `data`     | `true`  | `true`：套用 `registry_remap` 檔案，讓重新命名之前儲存的世界保有其方塊與物品，而不是遺失。`false`：不套用這些檔案                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `foldersOff`       | `content`  | 空      | 要略過、不讀取其檔案的資料夾名稱，每行一個：`blastplaster`、`burn_conversions`、`carries`、`caveregions`、`citymaps`、`columns`、`command_guards`、`commands`、`dice`、`diets`、`dispenser_behaviors`、`dungeons`、`dungeonthemes`、`explosion_conversions`、`exposures`、`flower_spreads`、`for_each`、`gamerules`、`games`、`grass_seeds`、`harvests`、`hearts`、`hurt_rules`、`infusion_types`、`item_in_fluid`、`leaf_decay`、`machine_recipes`、`orders`、`packlist`、`paired_doors`、`pathintersects`、`piston_conversions`、`portalframes`、`raids`、`ranks`、`recipe_bridges`、`recipe_locks`、`schedules`、`scoring`、`scripts`、`sleeping`、`spawn_locks`、`spawn_swaps`、`starting_items`、`structuremaps`、`tabs`、`teams`、`tinker_materials`、`tree_growth`、`veins` 與 `zones`。這些是沒有各自開關的資料夾。不在此清單中的名稱會記錄在日誌中，且不會有任何作用。留空時會讀取每個資料夾；資源包有填入內容的清單資料夾，都會記錄在日誌中 |
| `load`             | `worldgen` | `true`  | `true`：在新區塊中依 `worldgen/*.json` 生成礦脈，既有區塊不會改變。`false`：不生成礦脈                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |

RDPL 適合用來取代一兩個配方，而你自己內容的配方則應該加在與它搭配的資源包中。若要在整個模組包中完整控制配方，CraftTweaker 與 GroovyScript 是更好的選擇，而這裡的檔案仍會完全取代原本的配方，所以如果要更改某一項原料或移除某一個戰利品條目，請使用它們。

## 伺服端資源包

*資源包如何運作*

資源包可以只存在於伺服器上，讓玩家使用純原版用戶端，但有一項限制：**資源包中不得註冊任何東西**。兩個模組 id 都接受任何遠端；由資源包自行決定。原版用戶端使用它隨附的登錄表來遊玩，因此對登錄表有所新增的資源包必須兩端都安裝。

| 只裝在伺服器就夠了                                                                                                                                                                                     | 用戶端也需要資源包                                                                                                     |
| ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ | ---------------------------------------------------------------------------------------------------------------------- |
| `worldgen`、`worldtemplates`、`gamerules`、`structures`、`caveregions`                                                                                                                                 | `blocks`、`items`、`fluids`、`materials`                                                                               |
| `for_each`（僅資產的生成器也需要用戶端）、`villages`、`pathintersects`、`structuremaps`、`citymaps`                                                                                                    | `potions`、`potion_types`、`enchantments`、`sounds`、`tabs`、`tooltips` （物品和附魔的提示文字行，詞綴和寶石槽的名稱） |
| `recipes`、`recipe_removals`、`recipe_swaps`、`craft_rules`、`furnace`、`fuels`、`breeding`、`brewing`、`oredict`、`disabled`、`spawn_swaps`、`soulbound`                                              | `biomes`、`dimensions`、`portalframes`                                                                                 |
| `loot_tables`、`loot_injections`、`loot_removals`、`block_drops`、`mob_drops`、`anvils`、`affixes`、`gems`、`enchanting`、`player_loot`、`advancements`、`functions`、`veins`、`weights`、`item_locks` | `villagers`                                                                                                            |
| `gates`、`cards`、`registry_remap`、`exposures`、`hardness`、`trades`（限用戶端認得的職業：原版的，或兩端都有的模組的）                                                                                | `entities`、`celestial`、`overrides`、`worldintro`、`texts`（介紹永遠不會顯示給原版用戶端）                            |
| `teams`、`scoring`、`ranks`、`starting_items`、`grass_seeds`、`dispenser_behaviors`、`piston_conversions`、`item_in_fluid`、`burn_conversions`、`explosion_conversions`                                | `models`、`blockstates`、`textures`、`lang`（用戶端資料夾，沒有用戶端時請省略）                                        |
| 整個控制層、設定與預先生成                                                                                                                                                                             |                                                                                                                        |

右側欄是硬性限制：原版用戶端被送往未知的維度時會斷線，而未知的方塊也無法描述給它。左側欄之所以可行，是因為其中的一切不是完全在伺服端執行，就是透過原版已經支援的封包傳到用戶端（由伺服器填入的合成結果欄位、一般的進度封包、狀態訊息形式的閘門拒絕提示，以及由原版遊戲模式、標題與傳送封包組成的預先生成停留）。

這些內容保留在伺服端，只由模組自己的用戶端繪製：Boss 血條的 `background`、心形檔案中的 `heartColors`、鐵砧檔案中的 `tooExpensive`、附魔檔案中的 `enchantCosts` 和 `lapisCosts`，詞綴和寶石槽的名稱，以及靈魂綁定的工具提示。停用檔案中的 `hideOnly`、配方鎖的 `tooltip`、合成規則的 `hideInViewer`、`hide` 和 `tooltip`、覆寫的 `rarity`，以及維度檔案的天空鍵，也同樣如此。把 `vanillaClients` 設為 `true` 後，資源包設定的每一項都會在日誌中列出名稱，該檔案的其餘部分仍然生效。靈魂綁定的工具提示不會在日誌中列出名稱，因為每個靈魂綁定檔案都有它。

維度檔案也會被讀取。`id` 為[既有維度](06-the-world-1.md#既有維度)的檔案會套用其伺服端鍵，例如 `keepLoaded`、`physics`、`weather`、`darkDamage`、`skyEvents`、`gameRules`、`environments` 與 `seasons`。會新增維度 id 的檔案不會被註冊，而 Galacticraft 天體會被略過，兩者都會在日誌中記錄警告。

`worldtemplates` 屬於伺服端，但有一個例外：**`rubicWorld` 不能與 `vanillaClients` 並用**。Rubic 世界由立方體構成，沒有安裝本模組的用戶端無法收到這些立方體，因此會在登入時被拒絕，或什麼都看不到。兩者同時設定時，新世界會建成一般世界而不是 rubic 世界，日誌會說明原因，免得伺服器把每位玩家都拒於門外。對於一個*已經*建成 rubic 世界的世界把 `vanillaClients` 設為 `true`，是唯一會讓遊戲直接停止的情況：把這樣的存檔當成一般世界載入會毀掉它，因此它會保持原狀，交由你決定。

設定步驟：

1. 在設定中把 `vanillaClients` 設為 `true`（`content` 類別，需要重新啟動）。它會強制執行右側欄：這些資料夾在載入時會被跳過，每個被跳過的檔案都會在日誌中列出，因此誤放的方塊檔案只會變成一行日誌，而不會造成連線被拒。
2. 即使如此，也請讓定義遠離右側的資料夾；被跳過的檔案只是多餘的負擔。當資源包引用物品時（閘門的 `hold`、`killedDrops`、配方產出、交易），請只使用原版或伺服器上其他兩端皆有的模組所提供的物品。
3. 不要使用實體變體。每一個實體變體都會註冊成獨立的實體，而原版用戶端無法生成它，因此 `vanillaClients` 會像跳過方塊一樣跳過它們，並在日誌中列出名稱；陣營的 `standIn`，或指名其中之一的生成，就因此沒有東西可做。
4. 照常安裝在伺服器上。玩家的電腦上不需要放任何東西；`/rdpl` 對他們並不存在，所以他們改用 `/rdplserver` 的形式：`/rdplserver team join`、`/rdplserver round start`、`round reset`、`round vote yes`。`opens.leaderSays` 與 `reset.voteSays` 預設指名的是 `/rdpl`，因此在提供給原版用戶端的資源包中，請改用 `/rdplserver` 來撰寫。
5. 以同一版本的乾淨原版用戶端加入一次來測試。失敗會非常明顯：連線在門口就被拒絕，而不是之後悄悄出錯。
6. 可接受的缺口：
   - 伺服器新增的配方可以合成，但不會出現在配方書中。
   - 不會顯示世界介紹。原版用戶端也不會被等待：它會立刻受到歡迎，與其他所有人一起從預先生成停留中被釋放，而且絕不會拖住 `/rdpl round start`。
   - 本模組以卡片顯示的任何內容，例如結果、領先通知或 `saysCard` 的行，都會以聊天列的形式送達，而大廳這類畫面中央的提示則以標題形式送達。
   - 村民的對話以聊天列的形式送達，每則回覆都是一行帶編號的文字，點擊即執行 `/rdplserver talk <number>`。
   - 硬度群組設定的是伺服器破壞方塊所需的時間，但用戶端的裂痕動畫仍以該方塊平常的速度進行。對用戶端也會讀取的數值進行覆寫，例如堆疊數量、耐久度、硬度或光照，在用戶端仍會顯示舊值。
   - 硬度群組的 `adventure` 挖掘無法運作：除非手持物品在自己的 `CanDestroy` 標籤中指明該方塊，否則處於冒險模式的原版用戶端永遠不會開始挖掘。
   - 被停用的方塊或物品仍會顯示在原版用戶端的創造模式分頁中，因為該分頁由用戶端自行建立；停用的其他一切都能從伺服器端運作。

## 登錄表重新命名

*資源包如何運作*

`<namespace>/registry_remap/*.json`

檔案名稱由你決定，只有資料夾會被讀取，而且多個檔案可以疊加。

當模組為其方塊或物品改名時，在改名之前儲存的世界會失去它們。在此放入一個檔案，即可將舊名稱對應到新名稱：

```json
{
  "registry": "minecraft:items",
  "mapping": { "oldmod:old_name": "newmod:new_name" }
}
```

| 鍵         | 必填 | 值         | 預設 | 作用                                                                              |
| ---------- | ---- | ---------- | ---- | --------------------------------------------------------------------------------- |
| `registry` | 是   | 登錄表名稱 |      | 這些項目所屬的登錄表，通常是 `minecraft:items` 或 `minecraft:blocks`              |
| `mapping`  | 是   | 物件       |      | 舊名稱對應到新名稱，每個被改名的項目寫一組 `"oldmod:old_name": "newmod:new_name"` |

重新命名可以串接，因此先將 A 對應到 B，之後再將 B 對應到 C，就會讓 A 直接變成 C。一個資源包寫入、但已不再登錄的物品名稱，同樣會跟著 `minecraft:items` 的重新命名走。

## 模組 API

*資源包如何運作*

模組可以在自己的 jar 內附帶 RDPL 內容，因此不需要另外的資源包。在 jar 的根目錄放一個名為 `rdploader` 的資料夾，並完全照資源包的方式配置它：

```
thatmod.jar
  mcmod.info
  rdploader/assets/thatmod/blocks/ruby_ore.json
```

模組附帶的是預設值，而不是覆寫。它的載入順序低於資源包資料夾中的每個資源包，因此資源包作者所寫的任何內容都會勝過它，而且模組只能在它自己的 `mcmod.info` 中宣告的命名空間下提供檔案，該檔案可以是單純的模組清單，也可以是帶有 `modList` 清單的物件，其中每個項目都帶有一個 `modid`。其他任何命名空間下的檔案，以及命名空間內巢狀的 `rdploader` 資料夾，都會被忽略並產生警告，因此模組無法悄悄重新定義另一個模組或資源包作者的內容。

每個附帶此資料夾的模組，在第一次被看到時，都會在 `rdploader/config/mods.json` 中獲得一個項目：

```json
{
  "thatmod": {
    "enabled": true,
    "priority": -1
  }
}
```

| 欄位       | 值                | 預設   | 作用                                                                                                                                |
| ---------- | ----------------- | ------ | ----------------------------------------------------------------------------------------------------------------------------------- |
| `enabled`  | `true` 或 `false` | `true` | `true`：該模組的內容生效。`false`：該模組的內容不生效，就像 `.disabled` 會讓資源包不生效一樣                                        |
| `priority` | `-1` 或一個數字   | `-1`   | `-1` 讓該模組位於所有資源包之下；任何其他數字則讓它進入一般的[優先順序](01-getting-started.md#整理資源包)排序，與有編號的資源包並列 |

無論 `overrideResourcePacks` 設定為何，模組資源包都不會進入資源包覆寫層級，因為只有資源包作者才能以 `O` 字母提出這項要求。日誌會標出模組資源包，並由低到高列出各資源包，因此不會有任何東西在看不見的情況下載入。

## 為 1.20.1、1.21.1 和 26.x 編寫的資源包

*資源包如何運作*

為本模組的 1.20.1、1.21.1 或 26.x 版本線製作的資源包，在這裡也能載入。載入器會依據以下特徵辨認：`pack.mcmeta` 的格式高於 3、`assets/` 旁有 `data/` 資料夾，或是有 `.json` 語言檔案與 `textures/block/` 而在 1.12.2 中沒有對應物；無論它是為哪一條版本線編寫的，都以同樣的方式轉換回來。zip 只會在自身內部轉換一次：每個 1.12.2 讀取方式不同的檔案，都會寫入 zip 的 `versions/1.12.2/` 資料夾，而根目錄的現代檔案維持原樣，因此同一個 zip 仍能在 1.20.1、1.21.1 與 26.x 上載入，如[一個 zip 適用於所有版本](01-getting-started.md#整理資源包)所述。轉換會用一個存有 RDPL 版本的 `port.stamp` 檔案標記它所寫入的資料夾。已經有 `versions/1.12.2/` 資料夾的 zip 會透過它來讀取；當它的 `port.stamp` 指名的是另一個 RDPL 版本時，轉換會重新寫入該資料夾，取代其中的每個檔案並在日誌中列出每一個，而沒有 `port.stamp` 的資料夾，例如資源包作者自己撰寫的，則永遠不會再被轉換。根目錄的檔案中，只有轉換原封不動帶過去的那些仍會被讀取，例如音效，以及 `textures/block/` 與 `textures/item/` 之外的材質。zip 會先寫入暫存檔，等完整後才取代原檔。`rdploader/assets` 與 `rdploader/data` 下的散裝檔案不會被改寫；每次掃描資料夾時，它們都會經過同樣的轉換來讀取。由產生器為此類資源包建立的語言、模型、方塊狀態與像素對應檔，會和資源包自己的檔案一樣轉換；其餘產生的 JSON 則寫成 1.12.2 檔案。

現代方塊檔案會轉換回來，每個變體都帶有一個 `meta`，順序依變體的撰寫順序，而它的標籤則變成礦物辭典名稱。高大植物的各個部件方塊與基礎方塊的轉換方式相同：每個部件都有自己的方塊狀態與模型。

```json
{
  "type": "ore",
  "creativeTab": "rdpltest",
  "variants": {
    "cluster": { "meta": 0, "hardness": 3.0 },
    "worm": { "meta": 1, "hardness": 3.0, "oreDict": ["oreTestium"] }
  }
}
```

| 現代檔案                                                                      | 1.12.2 檔案                                                                |
| ----------------------------------------------------------------------------- | -------------------------------------------------------------------------- |
| 每個定義資料夾的 `data/<ns>/<folder>/`                                        | `assets/<ns>/<folder>/`                                                    |
| `recipe/`、`loot_table/`、`advancement/`、`function/`、`structure/`（1.21.1） | `recipes/`、`loot_tables/`、`advancements/`、`functions/`、`structures/`   |
| `data/*/tags/items/`（1.21.1：`tags/item/`）                                  | `assets/<ns>/oredict/converted_tags.json`                                  |
| `data/minecraft/tags/functions/tick.json`                                     | `assets/<ns>/gamerules/converted_tick.json`，即主世界的 `gameLoopFunction` |
| `minecraft:smelting` 配方                                                     | `assets/<ns>/furnace/converted_smelting.json`                              |
| `assets/<ns>/lang/<lang>.json`                                                | `assets/<ns>/lang/<lang>.lang`                                             |
| `assets/<ns>/langgates/<name>/<lang>.json`                                    | `assets/<ns>/langgates/<name>/<lang>.lang`，`gate.json` 維持原樣           |
| `textures/block/`、`textures/item/`                                           | `textures/blocks/`、`textures/items/`                                      |
| `models/item/<variant>.json`                                                  | `models/item/<file>/<variant>.json`                                        |
| 沒有方塊狀態（現代版本線會自動產生）                                          | 每個方塊檔案各有一個自動產生的 Forge 方塊狀態，附帶其類型所需的模型        |

- 每個現代原版 id 都會透過 jar 中附帶的扁平化表轉換回來，該表由遊戲自己的資料修復器建立，因此它會變成帶有中繼資料的 1.12.2 方塊或物品：`minecraft:red_wool` 變成 `minecraft:wool:14`，帶有 `axis=x` 的 `minecraft:oak_log` 變成 `minecraft:log:4`。當某個鍵把方塊和中繼資料分開存放時，例如世界生成中的 `block` 與 `modelBlock`，中繼資料會放入 `meta` 或 `modelMeta`；`soil` 則保留整個方塊。資源包自己的 id 透過它自己的檔案來解析：`mypack:worm` 變成 `mypack:test_ore:1`。實體、生態域、戰利品表、音效、粒子與屬性的名稱以同樣的方式轉換回來，而具名的維度會變成一個數字：資源包自己的維度取其 `id`，沒有 `id` 時則取從 1000 起的一個穩定數字，日誌會指明。
- 只有在轉換程式知道某個鍵保存的是方塊、物品或實體時，名稱才會被轉換回去：其中 `item`、`output`、`repairWith`、`pullItem`、`digItem`、`keep`、`foods`、`worn`、`inputs` 與 `match` 對應物品，`block`、`fillBlock`、`spreadsOnto` 與 `ignitedByFluid` 對應方塊，`entity`、`catchers` 與 `victim` 對應實體。任何其他鍵下的原版名稱保持原樣，而每當 1.12.2 把該名稱叫做別的東西時，日誌都會指明該鍵。
- 標籤透過慣例對應的逆向變成礦物辭典名稱：`forge:gems/testium` 與 `c:gems/testium` 變成 `gemTestium`，`minecraft:logs` 變成 `logWood`。配方原料的 `tag` 變成 `forge:ore_dict` 原料，配方則變成 `forge:ore_shaped` 或 `forge:ore_shapeless`；燃料的 `tag` 變成 `oreDict`。每個配方物品都會得到一個 `data`，因為 1.12.2 會拒絕沒有它的帶子類型物品。
- 語言檔案中的 `block.mypack.worm` 變成 `tile.mypack:test_ore.worm.name`，`item.` 在 `item.` 之下以同樣方式處理，`itemGroup.mypack.tab` 變成 `itemGroup.tab`，`fluid.mypack.x` 則同時變成兩個 1.12.2 流體鍵。
- 戰利品表會失去 1.12.2 無法讀取的部分：物品的變體變成 `set_data`，數值提供器變成 `min` 與 `max`，池會得到一個 `name`，`alternatives` 與 `group` 項目會被展平，而 1.12.2 沒有的函數、條件或項目類型會被略去，並在日誌中留下一行。進度的 `items` 變成 `item` 與 `data`，`tag` 則變成 `forge:ore_dict`。
- 函數會被逐行改寫成 1.12.2 的語法：`execute as ... at @s run` 變成 `execute <entity> ~ ~ ~`，`execute if block` 變成 `detect`，`tag` 與 `team` 變成 `scoreboard players tag` 與 `scoreboard teams`，`data merge` 變成 `blockdata` 與 `entitydata`，選擇器則把 `distance`、`scores`、`limit` 與 `gamemode` 換成 `r`、`score_X_min`、`c` 與 `m`。生怪磚的 `SpawnData` 會失去它的 `entity` 包裝。轉換無法帶過去的行，例如 `bossbar` 或巨集行，會變成註解，日誌會指出檔案、行號以及原因，因此函數仍能載入。
- 資料版本高於 1343 的結構 `.nbt`，其調色盤、生怪磚、物品堆疊與實體 id 都會轉換回來；沒有 1.12.2 對應物的方塊會保持原樣，並放置空氣。
- 現代平坦世界的地面位於世界底部，而 1.12.2 的平坦世界從 y 0 開始鋪設，所以轉換會把高度上移 64（當範本寫明 `worldMinHeight` 時，則依它上移）：平坦範本的 `worldSpawn` 與 `resetSendsTo`、隊伍的出生高度、平坦維度的 `groundLevel`，以及當資源包的主世界是平坦世界時函數中的每一個絕對 y。
- 被略去的內容，每一項都會在日誌中留下一行：原版的資料驅動世界生成、維度類型、傷害類型、附魔，以及 1.12.2 沒有的其他登錄表；方塊、實體與流體標籤；除 `tick` 之外的函數標籤；切石機、鍛造與 1.12.2 沒有的其他配方類型；物品元件；只有現代世界才會生成的結構鍵；除 `till`、`path`、`bush` 與 `animals` 之外的 `behavesAs` 名稱；`jobSite`，而沒有 `careers` 的職業會得到一個以其檔案命名的 career。

日誌會為每個轉換的資源包寫一行摘要，並為每個被移動、轉換、略去或無法帶過去的檔案各寫一行，而 1.12.2 不讀取的每個鍵，仍會由遇到它的解析器指名。這次轉換只是盡力而為，並不是完成的資源包：請閱讀這些行，並手動完成它們所指出的事項，首先處理那些找不到材質的自動產生方塊狀態。請在資源包根目錄或單獨的 zip 中進行這些修正，不要在轉換所寫入的 `versions/1.12.2/` 資料夾中修正：另一個版本的 RDPL 會重新寫入該資料夾。

---

[目錄](../../HOWTO.md#繁體中文) · [← 上一頁](01-getting-started.md) · [下一頁 →](03-blocks-and-items-1.md)
