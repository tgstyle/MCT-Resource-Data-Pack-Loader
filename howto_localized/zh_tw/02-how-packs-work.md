[目錄](../../HOWTO.md#繁體中文) · [← 上一頁](01-getting-started.md) · [下一頁 →](03-blocks-and-items-1.md)

# 資源包如何運作

## 定義如何運作

*資源包如何運作*

除了覆寫檔案的資料夾之外，還有描述新事物的資料夾。一個定義檔案會把同類的一個或多個事物歸在 `variants` 之下，`variants` 內的每個鍵都是一個登錄名稱：`data/mypack/blocks/ore.json` 中帶有名為 `ruby_ore` 的變體，就會登錄 `mypack:ruby_ore`。檔案本身的名稱只是分組，沒有其他作用；一個檔案可以只放一個方塊，也可以放一打共用設定的方塊。

登錄發生在載入器所提供的最低優先順序，所以如果真正的模組登錄了相同名稱，就以模組為準，你的檔案會被忽略。這裡的任何東西都無法取代模組。

當兩個資源包定義相同的 id 時，載入順序中最後的資源包獲勝，日誌會說明它取代了哪一個。隊伍與計分目標的名稱是例外：保留第一個，日誌會將後面的那個回報為錯誤。

**界線在哪裡。** 任何需要自己的方塊實體、畫面、物品欄或逐刻邏輯的東西，都需要真正的模組，唯一的例外是[容器](03-blocks-and-items-1.md#容器)類型，它自帶物品欄與畫面。除此之外的一切都可以做。

### 你的命名空間就是你的模組

*定義如何運作*

你選擇的命名空間，在一切實際用途上都相當於一個模組 id。它不會作為模組被載入，也永遠不會出現在模組清單中，但所有讀取模組 id 的地方都會讀取你的命名空間：

- 登錄名稱形如 `mypack:ruby_ore`，與模組的完全一樣，並且會寫入每一個包含它們的存檔。
- 在[世界範本](06-the-world-1.md#世界範本)的 `settings` 中，礦石、生態域與配方白名單會與它比對，所以 `"oreWhitelist": ["mypack"]` 會保留你的礦石，並擋下其他人的方塊。
- `/rdpl which`、`/rdplserver oregen` 與各類報告都依它分組。
- JEI、標籤與其他模組的查詢，也以同樣方式看待它。

所以請在一開始選定一個名稱，之後永遠不要更改。重新命名命名空間會讓世界中已經放置的一切變成孤兒，就像模組更改自己的 id 一樣，而 `registry_remap` 正是用來修復這個問題的。

這是雙向的：`requires` 既接受已安裝的模組 id，也同樣接受資源包命名空間，因此一個資源包可以依賴另一個，並在後者未安裝時被跳過。

`requires` 中指定的模組或資源包若未安裝，就會跳過該定義：一行日誌會寫入 `logs/rdpl.log`，指出缺少了什麼，遊戲則繼續進行。如果預期的方塊沒有出現在創造模式分頁中，那行日誌就是第一個該看的地方。

`requires` 只接受單純的 id。沒有版本範圍語法，所以它只能表明某個模組必須存在，而不能指定是哪個版本。

模組自己的 id `resourcedatapackloader` 是保留的。在它之下定義內容會被忽略並記入日誌，因為那會宣稱擁有本模組所登錄的東西。覆寫本模組自己的資產仍然可以，只是不能在那裡登錄內容。

下面的每個表都遵循[如何閱讀表格](01-getting-started.md#如何閱讀表格)中的慣例。

大多數定義也接受 `requires`，這是一份由模組 id 或資源包命名空間組成的清單，列出的項目必須存在，否則該檔案會被跳過。

### 資源包選項

*定義如何運作*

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

| 鍵              | 必填 | 值             | 預設                         | 作用                                                                                                                  |
| --------------- | ---- | -------------- | ---------------------------- | --------------------------------------------------------------------------------------------------------------------- |
| 選項名稱        | 是   | 布林值，或物件 |                              | `true` 或 `false` 即為該選項的預設值：`true` 表示一開始即啟用，`false` 表示一開始即停用。物件則帶有下面三個鍵         |
| 頂層的 `hide`   | 否   | 布林值         | `false`                      | `true` 讓此資源包的選項完全不出現在選項畫面與產生的檔案中，而它們仍會依預設值控制內容。`false` 則照常在選項畫面中顯示 |
| `default`       | 是   | 布林值         |                              | 使用者變更之前的選項值：`true` 一開始即啟用，`false` 一開始即停用。沒有布林值 `default` 的物件會被忽略，並產生警告    |
| 選項內的 `hide` | 否   | 布林值         | `false`                      | `true` 隱藏那一個選項，使其無法切換並保持預設值。`false` 則在選項畫面中顯示它，可以切換                               |
| `description`   | 否   | 字串           | 無                           | 顯示在選項畫面中該選項名稱的下方                                                                                      |
| 頂層的 `stages` | 否   | 物件           | `{"provider": "gamestages"}` | 不是選項：它決定階段存放在哪裡。`provider` 為 `gamestages` 或 `tags`，見下方段落                                      |

資源包可以在 `assets` 與 `data` 旁帶一個 `config` 資料夾，內含 JSON 檔案，列出真假選項及其預設值：

    PackA.zip/config/options.json
    { "enableTestingContent": true, "enableLoserBlocks": false }

頂層帶有 `"hide": true` 的檔案，會讓該資源包的選項完全不出現在選項畫面與產生的檔案中，而這些選項仍會依預設值控制內容。有兩種情況需要這樣做：尚未準備好發布的內容，以及範本資源包，其選項只是把各定義串聯起來的機制，而不是任何人應該去做的選擇。移除該鍵即可發布它們。這也可以逐個選項使用：選項物件內部的 `"hide": true` 只會隱藏那一個選項，這樣已完成的資源包就能帶有控制未完成內容的開關，或範本閘門，而兩者都不會顯示出來：

    { "enablePackB": { "default": false, "hide": true } }

由於被隱藏的選項無法切換，預設為 `true` 而被隱藏的選項實際上等於強制設為 `true`，適用於必須透過選項機制保持串接、但不屬於任何人選擇的內容。

選項也可以是一個帶有說明的物件，說明會顯示在選項畫面中該選項名稱的下方：

    { "enableTestingContent": { "default": true, "description": "Registers the test blocks and items" } }

頂層的 `stages` 物件不會被當成選項讀取。它決定 `hasStage`、`addStage`、`removeStage` 以及條件式階段所使用的階段是什麼。`gamestages` 為預設值，安裝 GameStages 時會讓它們成為 GameStages 的階段，因此 GameStages 自己的指令與其他模組的階段檢查也看得到。`tags`，或是沒有安裝 GameStages 的遊戲，則會讓它們成為玩家身上的標籤。第一個設定 `provider` 的資源包決定其值；之後若有資源包指定不同的值，會被記錄並忽略，未知的值同樣如此。根資源包不會讀取這個設定。

啟動時，資源包的選項檔案會變成一份使用者自己擁有的真正設定檔，以資源包命名，即 `rdploader/config/PackA.json`，以資源包的預設值建立，並在資源包更新時合併，使新選項到來時不會動到使用者已經設定的內容。變更會在下次啟動遊戲時生效，但只有[條件式語言條目](04-crafting-loot-and-trade.md#條件式語言條目)讀取的選項會在按下「完成」時生效，玩家則在選取世界與建立世界畫面上的「資源包選項」按鈕中切換。選項只屬於有名稱的資源包，也就是 zip，因為產生的檔案以資源包命名；`rdploader/assets` 與 `rdploader/data` 下的散裝檔案沒有資源包名稱，也不帶選項，所以散裝內容若需要開關，就請把它壓成有名稱的資源包。

如果其中一個檔案不是有效的 JSON，它會以資源包的預設值重寫，你原本的檔案則以 `<pack>.json.bak` 之名保留在旁邊，日誌也會說明此事。

任何定義的 `requires` 清單都可以用 `config:` 項目指定一個選項：`"requires": ["config:enableTestingContent"]` 只會在該選項為 true 時註冊該內容，就如同缺少模組時會跳過一樣。只寫名稱時會檢查每個資源包的檔案，且所有定義了該名稱的資源包必須一致；`"config:PackA:enableTestingContent"` 則指定單一資源包。沒有任何資源包定義的選項視為 false，並只警告一次。

控制世界建立時所用內容的選項，會被該世界記住，每次世界儲存時重新記錄。更改它並再次開啟世界時，若這項更改讓世界中的內容變成未登錄，會先備份世界到遊戲自己的 `backups` 資料夾，做法與編輯世界畫面完全相同；若備份失敗，世界就不會開啟。第一位進入主世界的玩家會被告知哪些選項改變了，以及（若有備份的話）已建立副本。

`file:` 項目則以遊戲資料夾下是否存在某個檔案或資料夾作為條件，用來把內容與 RDPL 自己的資源包以外的東西連動，例如另一個模組的資源包：`"requires": ["file:config/StarMaker/resources/0_jackspace2_celestialpack.zip"]` 只會在安裝了那個確切的檔案時才註冊該內容。路徑是相對於遊戲資料夾，一律使用正斜線，且不得含有 `..`。

### 繼承定義

*定義如何運作*

方塊或物品定義可以用 `"inherits"` 從同一類型的另一個定義開始，指定任一變體的登錄名稱，然後覆寫有差異的部分：

    { "inherits": "mypack:ruby_ore",
      "variants": { "sapphire_ore": { "hardness": 4.0 } } }

子定義會複製父定義檔案與所指定變體的每一項數值，檔案順序無關緊要，繼承鏈從父層開始解析，而循環或缺少父層的情況會被記入日誌，子定義則保持原樣。子定義所寫的欄位會取代繼承而來的值；巢狀的變體屬性會逐項覆寫，但 `requires` 這類清單則是整份取代，因此請寫出想要的完整清單。方塊只能繼承方塊，物品只能繼承物品。

維度檔案和生態域檔案同樣可以繼承：用 `namespace:path` 指明同類的另一個檔案，若檔案在自己的命名空間內，只寫路徑即可。維度只能繼承維度，生態域只能繼承生態域：

    { "inherits": "mypack:ruby_overworld",
      "sky": { "fogColor": "112233" } }

子檔案保留父檔案寫下的一切，只覆寫自己寫出的部分。單一值或清單會整體取代繼承來的值，而頂層物件（如 `sky`、`terrain`、`weather`）則向下合併一層：子檔案寫出的鍵優先，沒寫的鍵保留父檔案的，更深層巢狀的內容則整體取代。`requires` 與其他清單一樣會被繼承，因此被關閉的範本的子檔案要寫 `"requires": []`。繼承鏈、循環和缺少的父檔案的處理與方塊相同，父檔案取自贏得該檔名的資源包中的副本。沒有你自己檔案的原版維度或生態域不能作為父檔案；生態域要沿用原版設定，請改用 `baseBiome`。

### 方塊與物品範本

*定義如何運作*

父定義可以是一個永遠不會進入遊戲的純範本，因為繼承讀取的是定義檔案本身，而不是已註冊的內容。把範本放在一個強制設為 `false` 的隱藏選項之後，它就不會註冊任何東西，而它的數值仍可被繼承：

`config/options.json`

```json
{
  "templates": { "default": false, "hide": true, "description": "Never on, parents only" }
}
```

`data/jacksmod/blocks/ore_template.json`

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
    "ore_template": { "hardness": 3.0, "resistance": 5.0 }
  }
}
```

`data/jacksmod/blocks/jacks_ore.json`

```json
{
  "inherits": "jacksmod:ore_template",
  "requires": [],
  "variants": {
    "jacks_ore": { "hardness": 4.0 }
  }
}
```

範本永遠不會註冊，而 `jacks_ore` 會帶著範本的材料、音效、工具、分頁、經驗值掉落與抗性註冊，只覆寫硬度。子定義必須寫出自己的 `requires`，這裡清為空清單，因為否則它會繼承父定義的 `requires`，並隨之消失。

維度或生態域的父檔案同樣可以做範本，放在同一個強制設為 `false` 的選項之後即可。

## 可以覆寫的內容

*資源包如何運作*

- **模組資產資料夾中的任何東西**，包括材質、模型、方塊狀態、語言檔案、音效、字型、啟動畫面標語、指南書與手冊
- **進度、戰利品表、標籤與函數**，在伺服端生效，所以專用伺服器上同樣有效
- **配方**，取代模組的配方，或新增你自己的
- **結構範本**，即模組用於生成建築的 `.nbt` 檔案，位於 `<namespace>/structures/` 下
- **登錄表重新命名**，在模組更改方塊或物品名稱時，讓舊世界仍能運作
- **配方移除**，依名稱、命名空間或產出刪除合成配方
- **配方替換**，在所有使用該物品的合成和燒煉配方中，把一種物品替換為另一種，見[配方替換](04-crafting-loot-and-trade.md#配方替換)
- **停用的方塊與物品**，讓任何方塊或物品退出遊戲，見[停用的方塊與物品](04-crafting-loot-and-trade.md#停用的方塊與物品)
- **戰利品注入**，在戰利品表中加入一個池，而不是取代整張表
- **戰利品移除**，在戰利品表中移除一個條目或物品，或清空該表，而不是取代整張表
- **靈魂綁定物品**，讓帶有標記的物品在死亡和重生後依然保留
- **方塊掉落物**，新增或取代任何方塊被破壞時掉落的內容，經驗值也包括在內
- **玩家戰利品**，在玩家死亡時擲出戰利品表，可疊加在其所攜帶的物品之上，也可取而代之
- **既有方塊、物品與藥水的屬性**，包括硬度、光照、堆疊數量、任何東西上的食物，以及藥水的效果，見[屬性覆寫](03-blocks-and-items-2.md#屬性覆寫)
- **既有的生物**，遊戲或模組已有的生物之屬性、任務、大腦、音效、旗標與生成，見[更改既有的生物](05-creatures-and-hazards.md#更改既有的生物)
- **熔爐配方、燃料燃燒時間、創造模式分頁與音效事件**

在此版本中，方塊掉落什麼取決於它的戰利品表：要改變石頭掉落什麼，就附上 `data/minecraft/loot_tables/blocks/stone.json`；若要在不取代的前提下加入內容，則用戰利品注入或[方塊掉落物](04-crafting-loot-and-trade.md#方塊掉落物)規則，後者也可以給予經驗值。

RDPL 適合取代一兩個配方，而你自己內容的配方則應加在隨附的資源包中。若要對整個模組包做完整的配方控制，KubeJS 與 CraftTweaker 是更好的選擇；這裡的檔案仍會完全取代原檔，所以只想更改一個材料或刪掉一個戰利品項目時，請用那些工具。

## 伺服端資源包

*資源包如何運作*

資源包可以只放在伺服器上，玩家使用純原版用戶端，但有一項限制：**資源包中不得登錄任何東西**。本模組接受任何遠端；由資源包決定。原版用戶端使用的是自己附帶的登錄表，所以會往其中新增內容的資源包必須兩邊都有。

| 只放伺服器即可                                                                                                                                                                                                                                             | 用戶端也需要資源包                                                                                                               |
| ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------- |
| `worldgen`、`worldtemplates`、`gamerules`、`structures`、`structuremaps`、`citymaps`、`villages`、`for_each`（僅含資源的生成器，以及寫入 `items`、`blocks` 或 `entities` 的生成器，還需要用戶端）、`pathintersects`、`caveregions`、`biomes`、`dimensions` | `blocks`、`items`、`fluids`、`materials`、`containers`                                                                           |
| `recipes`、`recipe_removals`、`recipe_swaps`、`craft_rules`、`furnace`、`fuels`、`brewing`、`anvils`、`affixes`、`gems`、`enchanting`、`tags`、`disabled`                                                                                                  | `potions`、`potion_types`、`enchantments`、`sounds`、`tabs`、`exposures`、`tooltips`                                             |
| `loot_tables`、`loot_injections`、`loot_removals`、`mob_drops`、`player_loot`、`soulbound`、`advancements`、`functions`、`veins`、`weights`、`spawn_swaps`                                                                                                 | `entities`、`villagers`、`portalframes`、`curioslots`                                                                            |
| `gates`、`cards`、`trades`、`registry_remap`、`teams`、`scoring`、`ranks`、`starting_items`、`raids`、`hardness`、`blastplaster`                                                                                                                           | `models`、`blockstates`、`textures`、`lang`、`worldintro`、`overrides`、`entity_overrides`（用戶端資料夾：沒有用戶端時就不要放） |
| 整個控制層、設定與預先生成                                                                                                                                                                                                                                 |                                                                                                                                  |

右側欄是硬性限制：原版用戶端沒有的方塊、物品、實體類型、音效與藥水效果，無法向它描述，而維度自己的傳送門是資源包的方塊之一；曝露設定只會與那些內容一起載入。左側欄之所以可行，是因為其中的一切要嘛完全在伺服端執行，要嘛以原版本來就會讀取的資料包項目傳到用戶端（生態域、洞穴區域、維度類型），要嘛透過原版本來就能溝通的封包傳達（由伺服器填入的合成結果格、一般的進度封包、閘門拒絕時的狀態訊息，以及由原版遊戲模式、標題與傳送封包構成的預先生成停留）。

保留在伺服端，僅由模組自己的用戶端繪製：Boss 血條的 `background`、心形檔案中的 `heartColors`、鐵砧檔案中的 `tooExpensive`、附魔檔案中的 `enchantCosts` 與 `lapisCosts`、詞綴與寶石插槽的名稱，靈魂綁定的提示，配方鎖的 `tooltip`，合成規則的 `hideInViewer`、`hide` 與 `tooltip`，覆寫項的 `rarity`，維度中除世界載入時一次性設定之外的 `sky` 鍵、其 `ambience`，以及天氣的 `rain` 與 `wind`，還有環境所做的每一次 `sky` 與 `ambience` 變化，包括季節色調在內。`vanillaClients` 設為 `true` 時，資源包設定的每一項都會在日誌中列出，該檔案的其餘部分仍然有效。靈魂綁定提示不會記入日誌，因為每個靈魂綁定檔案都會有這條提示。

設定步驟：

1. 在設定中把 `vanillaClients` 設為 `true`（`content` 類別，需要重新啟動）。它會強制執行右側欄：這些資料夾在載入時會被跳過，每個被跳過的檔案都會在日誌中列出，因此誤放的方塊檔案只會變成一行日誌，而不會造成連線被拒。
2. 無論如何都不要把定義放進右側的資料夾；被跳過的檔案只是累贅。資源包引用物品的地方（閘門的 `hold`、`killedDrops`、配方產出、交易），只能指定原版或伺服器上其他兩邊都有的模組所提供的物品。指定了資源包自己地面方塊的生態域，會保留基礎生態域的地面；由自己的傳送門開啟的維度需要那個傳送門方塊，所以請用指令把玩家送過去。
3. 在此版本中，實體變體本身就是獨立的實體類型，所以屬於右側欄：`vanillaClients` 設為 `true` 時它們會被跳過，其生成也一併跳過，日誌會指出它們。
4. 照常安裝在伺服器上，連同 Blast Plaster，這是本模組所需要的，它同樣不登錄任何東西。玩家的機器上什麼都不用放；`/rdpl` 對他們並不存在。
5. 用同一版本的乾淨原版用戶端加入一次來測試。失敗會很明顯：連線在門口就被拒絕，而不是之後悄悄壞掉。
6. 接受三處外觀缺口：伺服器新增的配方可以合成，但不會出現在配方書中；造陸期間的停留只是普通的旁觀者停留，進度顯示在動作列上，沒有本模組自己的用戶端所繪製的霧與標誌；村民的對話以聊天行的形式送達，每條回覆都是一行可點擊的編號文字，點擊後執行 `/rdplserver talk <number>`。

## 登錄表重新命名

*資源包如何運作*

`<namespace>/registry_remap/*.json`

檔案名稱由你決定，只有資料夾會被讀取，而且多個檔案可以疊加。

當模組為其方塊或物品改名時，在改名之前儲存的世界會失去它們。在此放入一個檔案，即可將舊名稱對應到新名稱：

```json
{
  "registry": "minecraft:item",
  "mapping": { "oldmod:old_name": "newmod:new_name" }
}
```

| 鍵         | 必填 | 值                       | 預設 | 作用                                                                                                                                                                                                                                                                                     |
| ---------- | ---- | ------------------------ | ---- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `registry` | 是   | 登錄表名稱               | 無   | 這些名稱所屬的登錄表。1.12.2 的名稱 `minecraft:blocks`、`minecraft:items`、`minecraft:biomes`、`minecraft:enchantments`、`minecraft:potions`、`minecraft:potiontypes`、`minecraft:soundevents`、`minecraft:entities` 與 `minecraft:villagerprofessions` 會被當作其對應的現代登錄表來讀取 |
| `mapping`  | 是   | 舊名稱對應到新名稱的物件 | 無   | 每個舊名稱，以及它現在的名稱                                                                                                                                                                                                                                                             |

登錄表指的是該項目所屬的那一個，以遊戲稱呼它的方式命名：`minecraft:item`、`minecraft:block`、`minecraft:entity_type` 等。重新命名可以串接，所以先把 A 對應到 B、之後再把 B 對應到 C，會讓 A 直接變成 C。

## 模組 API

*資源包如何運作*

模組可以在自己的 jar 內附帶 RDPL 內容，因此不需要另外的資源包。在 jar 的根目錄放一個名為 `rdploader` 的資料夾，並完全照資源包的方式配置它：

```
thatmod.jar
  META-INF/mods.toml                （1.21.1：META-INF/neoforge.mods.toml）
  rdploader/data/thatmod/blocks/ruby_ore.json
  rdploader/assets/thatmod/textures/block/ruby_ore.png
```

模組附帶的內容是預設值，不是覆寫。它載入時位於資源包資料夾中的每個資源包之下，所以資源包作者寫的任何內容都優先於它；而且模組只能在自己的模組檔案中宣告的命名空間下提供檔案。其他命名空間下的檔案會被忽略並產生警告，命名空間內嵌套的 `rdploader` 資料夾也一樣，因此模組無法悄悄重新定義其他模組或資源包作者的內容。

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
| `enabled`  | `true` 或 `false` | `true` | `true`：該模組的內容開啟。`false`：關閉該模組的內容，就像 `.disabled` 會關閉資源包一樣                                              |
| `priority` | `-1` 或一個數字   | `-1`   | `-1` 讓該模組位於所有資源包之下；任何其他數字則讓它進入一般的[優先順序](01-getting-started.md#整理資源包)排序，與有編號的資源包並列 |

無論 `overrideResourcePacks` 設定為何，模組資源包都不會進入資源包覆寫層級，因為只有資源包作者才能以 `O` 字母提出這項要求。日誌會標出模組資源包，並由低到高列出各資源包，因此不會有任何東西在看不見的情況下載入。

## 為 1.12.2 編寫的資源包

*資源包如何運作*

為 1.12.2 版本線製作的資源包可以直接載入。載入器會依其 `pack.mcmeta` 格式、`assets/` 下沒有 `data/` 與之並列的定義資料夾，或 `.lang` 檔案來辨識，並將它轉換到此版本。zip 只會在其自身內部轉換一次：此版本讀法不同的每個檔案，都會寫進 zip 的 `versions/1.20.1/` 資料夾（1.21.1：`versions/1.21.1/`），下列各項皆已處理完成，而根目錄的 1.12.2 檔案維持原樣，所以同一個 zip 仍可在 1.12.2 上載入，如[一個 zip 通用所有版本](01-getting-started.md#整理資源包)所述。轉換程式會在它寫出的資料夾中放一個 `port.stamp` 檔案，記錄 RDPL 的版本。已有此版本資料夾的 zip，會透過該資料夾讀取；當其 `port.stamp` 記載的是另一個 RDPL 版本時，轉換程式會重新寫出該資料夾，取代其中每個檔案並在日誌中逐一指出；沒有 `port.stamp` 的資料夾，例如資源包作者自己寫的，則永遠不會再被轉換。轉換程式取代掉的根目錄 1.12.2 檔案，例如 `assets/` 下的定義、`.lang` 檔案、1.12.2 的方塊狀態與模型，以及 `textures/blocks/` 與 `textures/items/` 下的材質，在此版本上不會被讀取；只有轉換程式原樣放行的根目錄檔案，例如音效，仍會被讀取。zip 會先寫成暫存檔，完整寫完後才取代原檔。`rdploader/assets` 下的散裝檔案不會被改寫；每次掃描資料夾時，都會透過同一個轉換程式讀取它們。生成器為此類資源包建出的檔案，會和資源包自己的檔案一樣被轉換；在此版本沒有對應形式的檔案（例如礦物字典檔案），會被丟棄並發出警告。

- 定義資料夾從 `assets/<namespace>/` 移到 `data/<namespace>/`，原版資料資料夾也隨之一起移動：配方、戰利品表、戰利品注入、進度、函數與結構。
- `textures/blocks/` 與 `textures/items/` 會以 `textures/block/` 與 `textures/item/` 提供，無論是在模型、像素圖還是檔案本身之中。位於 `models/item/<file>/<variant>.json` 的物品模型，則以 `models/item/<variant>.json` 提供。
- 每個帶中繼資料的 id，`minecraft:wool:14` 或 `minecraft:dye:4`，都會經過遊戲自己的資料修正器，也就是升級 1.12.2 世界所用的同一份程式碼，因此會變成它後來成為的方塊或物品：`minecraft:red_wool`、`minecraft:lapis_lazuli`。在扁平化之後以屬性形式保留下來的方塊狀態，`minecraft:log:1` 變成 `minecraft:oak_log` 並帶 `axis=y`，會以 `properties` 物件輸出。資源包自己的 id 則透過它自己的定義解析：`mypack:materials:5` 變成 `meta` 為 5 的那個變體，`mypack:ruby_ore` 則是檔案的第一個變體，因為在此每個變體都是獨立的方塊。實體與生態域名稱以同樣方式修正，維度編號則變成 id。
- `variants` 保留其鍵；`meta` 會被捨棄，`oreDict` 則透過礦物辭典對應到慣例標籤的方式，變成 `tags`。`oredict/*.json` 檔案會依其加入或移除的每個名稱，各變成一個物品標籤檔案：`-name` 形式的移除會落進標籤的 `remove` 清單，移除 `*` 則取代該標籤。單獨寫的 `creativeTab` 會採用資源包的命名空間，1.12.2 原版分頁標籤如 `misc` 則變成最接近的原版分頁。
- `.lang` 檔案會以遊戲讀取的 `.json` 提供，`tile.mypack:file.variant.name` 變成 `block.mypack.variant`，`item.` 同理，`itemGroup.x` 變成 `itemGroup.mypack.x`，`fluid.x` 同時變成兩個流體鍵，其餘一律照原樣。
- `langgates/<name>/` 資料夾中的 `.lang` 檔案以相同方式提供，所以為 1.12.2 編寫的條件資料夾不需要任何更動。
- 1.12.2 的方塊狀態完全不會被提供。改為讀取它的材質，並以產生器尋找的名稱提供，即 `textures/block/<variant>.png`，若方塊狀態中有 `end`、`top` 或 `bottom`，則加上 `_top` 與 `_bottom`，於是方塊狀態與模型會為每個變體產生，就像為在此編寫的資源包所做的一樣。
- 配方會失去 `data` 並換成扁平化後的 id，`forge:ore_shaped` 變成 `minecraft:crafting_shaped`，其 `ore` 材料變成 `tag`；戰利品表以同樣方式失去 `set_data`；進度的 `item` 帶 `data` 時則變成 `items`。進度的 `background` 從 `textures/blocks/` 移到 `textures/block/`。
- 配方的 1.12.2 Forge 詞彙也會一併轉換：`forge:ore_dict` 或 `minecraft:item` 材料類型會被捨棄，`minecraft:item_nbt` 材料變成 `forge:nbt`（1.21.1：`neoforge:components`），其 nbt 經過資料修正器處理，`minecraft:item_exists` 變成 `forge:item_exists`（1.21.1：每個條件都改用其 `neoforge` 名稱，置於 `neoforge:conditions` 下），沒有命名空間的物品會採用該配方的命名空間，`data` 為 32767 則變成包含每個變體的清單。模組 `_constants.json` 中的 `#CONSTANT` 無法一併轉換，日誌會指出它。凡是清單列出物品之處，`name:*` 會變成該物品曾有的每個變體，單一值則取第一個；這涵蓋 `recipe_removals` 的產出與 `furnace` 的移除，它們同樣以物品來轉換。鐵砧的 `item` 或 `with` 寫成 `name:*` 時，會變成包含每個變體的清單，其中任何一個都符合。
- 自 1.12.2 以來改名的戰利品表，在資源包指定它們的任何地方都會被改名：`loot_injections` 的目標、`loot_removals` 的目標及其物品 ID、`player_loot` 的表，以及 `loot_table` 項目（1.21.1：其 `value`），因此 `minecraft:entities/zombie_pigman` 變成 `minecraft:entities/zombified_piglin`。帶 `inverse` 的 `killed_by_player` 變成 `inverted` 條件，帶 `on_fire` 的 `entity_properties` 變成 `flags` 謂詞，`set_attributes` 的名稱如 `generic.maxHealth` 變成 `generic.max_health`（1.21.1：運算採用新名稱，修飾器的 `name` 變成其 `id`）。
- 對被扁平化拆開的 1.12.2 方塊所做的覆寫，例如 `overrides/minecraft/wool.json`，會被當作對它變成的每個方塊的覆寫，也就是全部十六種羊毛，因為 1.12.2 是一次更改所有變體。
- 遊戲規則檔案的 `gameLoopFunction` 會變成 `#minecraft:tick` 函數標籤，寫成 `data/minecraft/tags/functions/tick.json`，因為這項遊戲規則已不存在。資源包自己的維度編號會透過它的 `dimensions` 檔案讀取，所以 `dimensions/verdant.json` 中的 `"id": 7` 會讓資源包在任何指定處都把 7 當成 `mypack:verdant`。`villageBlocks` 配對的兩側都會被修正，機率保留，`registry_remap` 檔案則可以繼續使用 1.12.2 的複數 `minecraft:blocks` 與 `minecraft:items`。
- 世界範本若關閉了 1.12.2 在某個維度中有的每種結構，也會一併關閉只有此版本才有的結構：主世界的 `ancient_cities`、`buried_treasures`、`ocean_ruins`、`pillager_outposts`、`ruined_portals`、`shipwrecks` 與 `trail_ruins`，以及地獄的 `nether_fossils`。只要有一個 1.12.2 名稱保持開啟，其餘就不動。產生器控制鍵 `blockWorldGenerators` 及其同類，會在轉換後的範本中被省略並在日誌留下一行，因為這裡沒有東西讀取它們。平坦範本 `generatorOptions` 圖層中的方塊名稱會以同樣方式修正，因此 `minecraft:grass` 變成 `minecraft:grass_block`。
- 函數會逐行改寫成此版本的指令語法。帶資料值的 id 會通過同樣的資料修正器，所以 `give @p minecraft:wool 1 14` 變成 `give @p minecraft:red_wool 1`，`give @p mypack:materials 1 5` 則給予 `meta` 為 5 的那個變體，物品、實體與方塊 nbt 的修正方式與世界相同（1.21.1：物品的 nbt 變成它的元件）。`testforblock`、`testfor` 與 `scoreboard players test` 變成 `execute if`，`execute <entity> <x> <y> <z> [detect ...]` 變成 `execute as ... at @s [positioned ...] [if block ...] run`，`effect` 採用 `give` 與 `clear`，`blockdata`、`entitydata` 與 `replaceitem` 變成 `data merge` 與 `item replace`，`scoreboard teams` 與 `scoreboard players tag` 變成 `team` 與 `tag`。選擇器以 `scores` 取代 `score_X_min` 與 `score_X`，以 `distance` 取代 `r` 與 `rm`，以 `level` 取代 `l` 與 `lm`，以 `gamemode` 取代 `m`，以 `limit` 與 `sort` 取代 `c`，以 `x_rotation` 與 `y_rotation` 取代 `rx` 與 `ry`。附魔與效果編號、粒子與音效名稱、遊戲模式與難度編號、以秒為單位的 `weather` 持續時間，以及對另一個實體的相對 `tp`，也都會一併轉換。轉換程式無法處理的行會被改成註解（行首加 `# `），日誌會指出檔案、行號與原因；函數仍會載入，只是少了該行，直到以手動方式還原。`block_drops` 照原樣轉換，其 `meta` 併入方塊名稱或其 `properties`。
- 1.12.2 的平坦世界地板位於 y 0，而此版本從底部 y -64 開始鋪設平坦世界，所以轉換程式會把高度一併下移。世界範本的 `worldType` 為 `flat` 或 `superflat` 時，其 `worldSpawn` 與 `resetSendsTo` 會下移 64（若範本指定了 `worldMinHeight`，則下移到該值），而當資源包附帶的每個世界範本都是平坦時，隊伍的 `spawn`、`standIn` 的 `at` 與 `spawnBox` 高度，以及計分檔案的 `opens.lobby` 也一樣下移。使用 `flat` 地形的資源包維度會下移它的 `groundLevel`，任何指定該維度的位置也同樣處理（若有 `minHeight`，則以其為準）。函數不會說明自己在哪裡執行，所以當資源包的主世界是平坦時，函數中的每個絕對 y 都會下移 64，包括選擇器的 `y`，日誌會說明一次；`~` 與 `^` 高度則不動。採用一般地形的世界保留所有座標，因為它的地表仍在海平面。
- 衍生物品在此版本中以 Mojang 名稱來命名欄位與方法，因此 `toolMaterial` 變為 `tier`，`efficiency` 變為 `speed`，`hasEffect` 變為 `isFoil`，`getItemStackDisplayName` 變為 `getName`。參見 [衍生物品](03-blocks-and-items-1.md#衍生物品)。
- `soulbound` 檔案：此版本上 `items` 只接受裸 ID，因為 `:meta` 和 `:*` 的寫法只存在於 1.12.2。`nbt` 鍵讀取堆疊自身的根標籤，在 1.21 及以上版本中即其自訂資料。

日誌會為每個轉換的資源包寫一行摘要，並為它搬動、省略或無法轉換的每個檔案各寫一行，而此版本不再讀取的每個鍵，仍會由遇到它的剖析器指出。轉換是盡力而為，並不是完成品：請閱讀那些行，並手動完成它們所指出的部分，先從任何被改成註解的指令行與任何找不到名稱的材質開始。這些修正請做在資源包根目錄或另一個 zip 中，不要做在轉換程式寫出的 `versions/` 資料夾裡：另一個版本的 RDPL 會重新寫出該資料夾。

---

[目錄](../../HOWTO.md#繁體中文) · [← 上一頁](01-getting-started.md) · [下一頁 →](03-blocks-and-items-1.md)
