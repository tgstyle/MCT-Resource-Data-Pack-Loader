[目錄](../../HOWTO.md#繁體中文) · [← 上一頁](00-resource-data-pack-loader.md) · [下一頁 →](02-how-packs-work.md)

# 開始使用

## 它是什麼

*開始使用*

Resource Data Pack Loader（RDPL）會讀取單一資料夾 `rdploader`，並負責三項工作：

- **覆寫。** 資料夾中的檔案會取代遊戲或模組原本會載入的檔案。不需要切換開關，不需要逐個世界設定，也不需要玩家啟用任何東西。
- **新內容。** 以 JSON 定義來註冊方塊、物品、流體、生態域、維度、藥水與村民。不需要 Java，也不需要 jar。
- **控制。** 可阻止礦石、生態域、結構或配方生成，壓平基岩，設定生成率，讓主世界變成虛空，並設定世界預設值。

## 檔案放在哪裡

*開始使用*

資源包有兩個根目錄，與原版資源包相同。`assets/` 存放用戶端繪製和播放的內容：模型、方塊狀態、材質、語言檔案、音效，以及世界介紹的文字。`data/` 存放其餘一切：本模組讀取的每一種定義，以及資源包所取代的原版資料檔案。本指南中的每個路徑都從命名空間起寫，所以對於命名空間為 `mypack` 的資源包，`<namespace>/blocks/*.json` 在磁碟上就是 `data/mypack/blocks/ruby_ore.json`，`<namespace>/models/` 則是 `assets/mypack/models/`。每個章節都會在標題下方重複列出自己的路徑。

`data/` 之下：

| 路徑                                         | 內容                                                                                                                                           |
| -------------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------- |
| `<namespace>/blocks/*.json`                  | 方塊定義。[方塊](03-blocks-and-items-1.md#方塊)                                                                                                |
| `<namespace>/curioslots/*.json`              | 可配戴物品的 Curios 欄位類型。[Curios 欄位類型](03-blocks-and-items-1.md#curios-欄位類型)                                                      |
| `<namespace>/items/*.json`                   | 物品定義。[物品](03-blocks-and-items-1.md#物品)                                                                                                |
| `<namespace>/fluids/*.json`                  | 附帶方塊與桶的流體。[流體](03-blocks-and-items-2.md#流體)                                                                                      |
| `<namespace>/fluid_rules/*.json`             | 為原版水與岩漿附加反應。[水與岩漿的規則](03-blocks-and-items-2.md#水與岩漿的規則)                                                              |
| `<namespace>/materials/*.json`               | 工具與盔甲的材料。[材料、分頁、音效、標籤](03-blocks-and-items-2.md#材料分頁音效標籤)                                                          |
| `<namespace>/tabs/*.json`                    | 創造模式分頁。[材料、分頁、音效、標籤](03-blocks-and-items-2.md#材料分頁音效標籤)                                                              |
| `<namespace>/sounds/*.json`                  | 音效事件。[材料、分頁、音效、標籤](03-blocks-and-items-2.md#材料分頁音效標籤)                                                                  |
| `<namespace>/biomes/*.json`                  | 生態域定義。[生態域](06-the-world.md#生態域)                                                                                                   |
| `<namespace>/worldgen/*.json`                | 生成什麼，以及在哪裡生成。[世界生成項目](07-generating-the-world.md#世界生成項目)                                                              |
| `<namespace>/caveregions/*.json`             | 繪製在地下的具名區域。[洞穴區域](06-the-world.md#洞穴區域)                                                                                     |
| `<namespace>/dimensions/*.json`              | 維度定義。[維度](06-the-world.md#維度)                                                                                                         |
| `<namespace>/worldtemplates/*.json`          | 將整個世界的設定放進一個檔案。[世界範本](06-the-world.md#世界範本)                                                                             |
| `<namespace>/worldintro/*.json`              | 玩家進入世界時顯示的頁面。[世界介紹](08-game-modes.md#世界介紹)                                                                                |
| `<namespace>/gates/*.json`                   | 傳送門與維度的條件。[傳送門與閘門](06-the-world.md#傳送門與閘門)                                                                               |
| `<namespace>/gamerules/*.json`               | 新世界的遊戲規則。[遊戲規則](06-the-world.md#遊戲規則)                                                                                         |
| `<namespace>/teams/*.json`                   | 原版計分板上的陣營，以及加入陣營的對象。[隊伍](08-game-modes.md#隊伍)                                                                          |
| `<namespace>/scoring/*.json`                 | 目標、積分，以及比賽如何結束。[計分](08-game-modes.md#計分)                                                                                    |
| `<namespace>/raids/*.json`                   | 玩家把不祥之兆帶進村莊時，前來突襲村莊的各波敵人。[突襲](08-game-modes.md#突襲)                                                                |
| `<namespace>/entities/*.json`                | 以既有實體為基礎建立的實體變體。[實體變體](05-creatures-and-hazards.md#實體變體)                                                               |
| `<namespace>/hardness/*.json`                | 針對一組方塊的挖掘時間與爆炸倍率。[硬度群組](03-blocks-and-items-2.md#硬度群組)                                                                |
| `<namespace>/affixes/*.json`                 | 物品在玩家第一次持有時隨機出的屬性加成與插槽。[詞綴與插槽](04-crafting-loot-and-trade.md#詞綴與插槽)                                           |
| `<namespace>/gems/*.json`                    | 鐵砧為換取屬性加成而嵌入插槽的物品。[詞綴與插槽](04-crafting-loot-and-trade.md#詞綴與插槽)                                                     |
| `<namespace>/anvils/*.json`                  | 鐵砧對指定物品施加的附魔、由此獲得的進度，以及在此之前的鎖定。[鐵砧操作](04-crafting-loot-and-trade.md#鐵砧操作)                               |
| `<namespace>/enchanting/*.json`              | 附魔台提供什麼、要求什麼、拿走什麼：依附魔、依物品以及整體。 [附魔台](04-crafting-loot-and-trade.md#附魔台)                                    |
| `<namespace>/sleeping/*.json`                | 床是否設定重生點，需要多少玩家睡覺才能跳過夜晚，以及玩家入睡、醒來和天亮時顯示的文字。 [睡眠](04-crafting-loot-and-trade.md#睡眠)              |
| `<namespace>/cards/*.json`                   | 由觸發器顯示的螢幕卡片，以及本模組自己發出的訊息。[卡片](08-game-modes.md#卡片)                                                                |
| `<namespace>/dialogs/*.json`                 | 與實體變體配合的分支對話：文字節點，以及前進、執行函式或顯示卡片的回覆。[對話](08-game-modes.md#對話)                                          |
| `<namespace>/dice/*.json`                    | 資源包的加權骰面骰子、牌組、誰能聽到擲骰結果，以及結果的文字。[骰子與牌組](08-game-modes.md#骰子與牌組)                                        |
| `<namespace>/games/*.json`                   | 以生物為棋子的桌上遊戲：棋盤、棋子及其走法，以及結果的獎勵。[桌上遊戲](08-game-modes.md#桌上遊戲)                                              |
| `<namespace>/ranks/*.json`                   | 生物生成時可以抽取的隨機層級：額外生命值、傷害、效果、掉落物和名稱標籤。[生物等級](05-creatures-and-hazards.md#生物等級)                       |
| `<namespace>/hearts/*.json`                  | 玩家透過進度、多樣飲食或隊伍分數獲得的額外心數，隨玩家一起儲存，也可以再失去。[最大生命值獎勵](05-creatures-and-hazards.md#最大生命值獎勵)     |
| `<namespace>/orders/*.json`                  | 實體變體在箱子旁為玩家完成的工作。[工作訂單](05-creatures-and-hazards.md#工作訂單)                                                             |
| `<namespace>/exposures/*.json`               | 讓靠近指定方塊、攜帶指定物品或位於指定維度、生態域、結構、洞穴區域或高度的玩家受到曝露的危險。[曝露設定](05-creatures-and-hazards.md#曝露設定) |
| `<namespace>/overrides/<target>/<name>.json` | 就地修改既有方塊、物品與藥水類型的屬性。[屬性覆寫](03-blocks-and-items-2.md#屬性覆寫)                                                          |
| `<namespace>/villages/*.json`                | 城市或村莊可以興建的地塊。[村莊地塊](07-generating-the-world.md#村莊地塊)                                                                      |
| `<namespace>/pathintersects/*.json`          | 繪製在村莊道路交會處的圖樣。[村莊道路](09-control-1.md#村莊道路)                                                                               |
| `<namespace>/structuremaps/*.json`           | 在網格上組合成一棟大型建築的範本。[結構地圖](07-generating-the-world.md#結構地圖)                                                              |
| `<namespace>/citymaps/*.json`                | 手繪的街道配置，城市依此規劃而非隨機生成。[城市配置地圖](07-generating-the-world.md#城市配置地圖)                                              |
| `<namespace>/portalframes/*.json`            | 玩家可以建造並點燃的框架。[傳送門框架](06-the-world.md#傳送門框架)                                                                             |
| `<namespace>/blastplaster/*.json`            | Blast Plaster 在爆炸後依維度執行的動作。[Blast Plaster 整合](10-other-mods.md#blast-plaster-整合)                                              |
| `<namespace>/structures/*.nbt`               | 供樹苗、`imprint` 與模組覆寫使用的範本。[可以覆寫的內容](02-how-packs-work.md#可以覆寫的內容)                                                  |
| `<namespace>/recipes/*.json`                 | 合成配方，新增或取代。[可以覆寫的內容](02-how-packs-work.md#可以覆寫的內容)                                                                    |
| `<namespace>/recipe_removals/*.json`         | 依名稱、命名空間或產出刪除的配方。[可以覆寫的內容](02-how-packs-work.md#可以覆寫的內容)                                                        |
| `<namespace>/recipe_swaps/*.json`            | 在合成和燒煉配方中將一種物品替換為另一種。[配方替換](04-crafting-loot-and-trade.md#配方替換)                                                   |
| `<namespace>/zones/*.json`                   | 玩家不可破壞、放置、使用、開啟或飛行的固定區域。[區域規則](08-game-modes.md#區域規則)                                                          |
| `<namespace>/schedules/*.json`               | 以伺服器身分依計時器執行一次或反覆執行的函數。[排程](05-creatures-and-hazards.md#排程)                                                         |
| `<namespace>/commands/*.json`                | 帶型別參數的自訂斜線指令，執行函式或腳本。[資料包指令](11-reference.md#資料包指令)                                                             |
| `<namespace>/syncdata/*.json`                | 為每位玩家與整個世界保存的具名值，由卡片、對話、指令與腳本設定與顯示。[同步資料](05-creatures-and-hazards.md#同步資料)                         |
| `<namespace>/command_guards/*.json`          | 在條件成立之前，阻擋玩家執行另一個指令。[指令防護](11-reference.md#指令防護)                                                                   |
| `<namespace>/scripts/events/*.json`          | 遊戲事件觸發時執行的腳本，例如方塊被放置或玩家登入。[腳本](09-control-1.md#腳本)                                                               |
| `<namespace>/scripts/registries/*.json`      | 遊戲登錄物件時執行的腳本，用來把物件加入登錄表。[登錄表腳本](09-control-1.md#登錄表腳本)                                                       |
| `<namespace>/item_locks/*.json`              | 玩家取得進度之前，在其清單中隱藏的物品。[物品鎖](04-crafting-loot-and-trade.md#物品鎖)                                                         |
| `<namespace>/weights/*.json`                 | 物品重量、負重上限與負重階段。[物品重量](04-crafting-loot-and-trade.md#物品重量)                                                               |
| `<namespace>/recipe_locks/*.json`            | 玩家取得進度之前保持鎖定的配方。[配方鎖](04-crafting-loot-and-trade.md#配方鎖)                                                                 |
| `<namespace>/craft_rules/*.json`             | 指定的合成配方產出什麼、留下什麼，以及誰可以合成。[合成規則](04-crafting-loot-and-trade.md#合成規則)                                           |
| `<namespace>/for_each/*.json`                | 從範本寫出資料包檔案的生成器，每個符合的項目寫一次。[生成器](04-crafting-loot-and-trade.md#生成器)                                             |
| `<namespace>/spawn_locks/*.json`             | 條件滿足之前不會生成的生物。[生成鎖](05-creatures-and-hazards.md#生成鎖)                                                                       |
| `<namespace>/spawn_swaps/*.json`             | 以其他東西生成的生物，以及旁邊額外的副本。[生成替換](05-creatures-and-hazards.md#生成替換)                                                     |
| `<namespace>/hurt_rules/*.json`              | 生物傷害其他生物時被取消，或執行一個函數。[傷害規則](05-creatures-and-hazards.md#傷害規則)                                                     |
| `<namespace>/disabled/*.json`                | 退出遊戲的方塊與物品。[停用的方塊與物品](04-crafting-loot-and-trade.md#停用的方塊與物品)                                                       |
| `<namespace>/furnace/*.json`                 | 新增與移除的熔爐配方。[熔爐配方與燃料](04-crafting-loot-and-trade.md#熔爐配方與燃料)                                                           |
| `<namespace>/tooltips/*.json`                | 額外的工具提示行。[工具提示](04-crafting-loot-and-trade.md#工具提示)                                                                           |
| `<namespace>/fuels/*.json`                   | 燃燒時間。[熔爐配方與燃料](04-crafting-loot-and-trade.md#熔爐配方與燃料)                                                                       |
| `<namespace>/brewing/*.json`                 | 釀造台配方。[藥水、藥水類型與釀造](04-crafting-loot-and-trade.md#藥水藥水類型與釀造)                                                           |
| `<namespace>/potions/*.json`                 | 藥水效果。[藥水、藥水類型與釀造](04-crafting-loot-and-trade.md#藥水藥水類型與釀造)                                                             |
| `<namespace>/potion_types/*.json`            | 由這些效果構成的瓶裝藥水。[藥水、藥水類型與釀造](04-crafting-loot-and-trade.md#藥水藥水類型與釀造)                                             |
| `<namespace>/enchantments/*.json`            | 自訂附魔。[附魔](04-crafting-loot-and-trade.md#附魔)                                                                                           |
| `<namespace>/villagers/*.json`               | 村民職業。[村民與交易](04-crafting-loot-and-trade.md#村民與交易)                                                                               |
| `<namespace>/trades/*.json`                  | 職業收購與販售的物品。[村民與交易](04-crafting-loot-and-trade.md#村民與交易)                                                                   |
| `<namespace>/loot_tables/*.json`             | 被取代的戰利品表。[可以覆寫的內容](02-how-packs-work.md#可以覆寫的內容)                                                                        |
| `<namespace>/loot_injections/*.json`         | 加入既有戰利品表的一個池。[可以覆寫的內容](02-how-packs-work.md#可以覆寫的內容)                                                                |
| `<namespace>/loot_removals/*.json`           | 從既有戰利品表中移除的條目，或整張被清空的表。[可以覆寫的內容](02-how-packs-work.md#可以覆寫的內容)                                            |
| `<namespace>/block_drops/*.json`             | 為資源包並不擁有的方塊新增或取代的掉落物。[方塊掉落物](04-crafting-loot-and-trade.md#方塊掉落物)                                               |
| `<namespace>/harvests/*.json`                | 右鍵即可收穫並補種的作物。[右鍵收穫](04-crafting-loot-and-trade.md#右鍵收穫)                                                                   |
| `<namespace>/veins/*.json`                   | 工具一次挖完的方塊組，可設上限和飢餓消耗。[礦脈連鎖挖掘](04-crafting-loot-and-trade.md#礦脈連鎖挖掘)                                           |
| `<namespace>/carries/*.json`                 | 玩家潛行時可以拿起並放回的方塊和生物。[搬運](04-crafting-loot-and-trade.md#搬運)                                                               |
| `<namespace>/breeding/*.json`                | 可讓動物繁殖並引誘動物的食物。[繁殖食物](05-creatures-and-hazards.md#繁殖食物)                                                                 |
| `<namespace>/mob_drops/*.json`               | 從指定生物的掉落中移除或新增的物品。[生物掉落](04-crafting-loot-and-trade.md#生物掉落)                                                         |
| `<namespace>/player_loot/*.json`             | 玩家死亡時抽取的戰利品表。[玩家戰利品](04-crafting-loot-and-trade.md#玩家戰利品)                                                               |
| `<namespace>/diets/*.json`                   | 讓重複吃同一種食物飽足較少、飲食多樣則飽足較多的規則。 [飲食多樣性](04-crafting-loot-and-trade.md#飲食多樣性)                                  |
| `<namespace>/soulbound/*.json`               | 玩家死亡後仍留在身上的物品。[靈魂綁定物品](04-crafting-loot-and-trade.md#靈魂綁定物品)                                                         |
| `<namespace>/columns/*.json`                 | 玩家破壞方塊時，其上方連續的下落方塊會一併被破壞。 [下落方塊柱](04-crafting-loot-and-trade.md#下落方塊柱)                                      |
| `<namespace>/leaf_decay/*.json`              | 與發生變化的方塊相鄰的樹葉會在較短的計時後消失。[樹葉消失](04-crafting-loot-and-trade.md#樹葉消失)                                             |
| `<namespace>/tree_growth/*.json`             | 原版與其他模組的樹苗，每次會長出幾格的樹。[樹木生長規則](04-crafting-loot-and-trade.md#樹木生長規則)                                           |
| `<namespace>/flower_spreads/*.json`          | 在草或其他方塊上使用骨粉時，其周圍額外放置的花。[花朵擴散](04-crafting-loot-and-trade.md#花朵擴散)                                             |
| `<namespace>/paired_doors/*.json`            | 鉸鏈鏡像對稱的相鄰門會隨之開關。[成對的門](04-crafting-loot-and-trade.md#成對的門)                                                             |
| `<namespace>/piston_conversions/*.json`      | 被活塞推動時會變成另一種方塊的方塊。[活塞轉換](04-crafting-loot-and-trade.md#活塞轉換)                                                         |
| `<namespace>/item_in_fluid/*.json`           | 掉落物浸泡在流體中後會變成另一種物品。[世界中的物品轉換](04-crafting-loot-and-trade.md#世界中的物品轉換)                                       |
| `<namespace>/burn_conversions/*.json`        | 掉落物著火時會變成另一種物品。[世界中的物品轉換](04-crafting-loot-and-trade.md#世界中的物品轉換)                                               |
| `<namespace>/dispenser_behaviors/*.json`     | 發射器對物品的處理方式。[發射器行為](04-crafting-loot-and-trade.md#發射器行為)                                                                 |
| `<namespace>/explosion_conversions/*.json`   | 爆炸會把方塊和掉落物變成其他東西。[爆炸轉換](04-crafting-loot-and-trade.md#爆炸轉換)                                                           |
| `<namespace>/wandering_traders/*.json`       | 加入或移除流浪商人的交易。[流浪商人](04-crafting-loot-and-trade.md#流浪商人)                                                                   |
| `<namespace>/compostables/*.json`            | 堆肥桶會接受的物品，以及每種物品提升堆肥等級的機率。[可堆肥物](03-blocks-and-items-2.md#可堆肥物)                                              |
| `<namespace>/grass_seeds/*.json`             | 打破草時可能掉落的種子。[從草取得的種子](03-blocks-and-items-2.md#從草取得的種子)                                                              |
| `<namespace>/advancements/*.json`            | 進度。[可以覆寫的內容](02-how-packs-work.md#可以覆寫的內容)                                                                                    |
| `<namespace>/functions/*.mcfunction`         | 函數檔案。[可以覆寫的內容](02-how-packs-work.md#可以覆寫的內容)                                                                                |
| `<namespace>/tags/<kind>/*.json`             | 標籤，使用遊戲自己的格式。[材料、分頁、音效、標籤](03-blocks-and-items-2.md#材料分頁音效標籤)                                                  |
| `<namespace>/registry_remap/*.json`          | 將舊名稱對應到新名稱。[登錄表重新命名](02-how-packs-work.md#登錄表重新命名)                                                                    |

`assets/` 之下：

| 路徑                                                                                            | 內容                                                                                  |
| ----------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------------------- |
| `<namespace>/models/`、`<namespace>/blockstates/`、`<namespace>/textures/`、`<namespace>/lang/` | 一般的資產資料夾。[模型、方塊狀態與材質](03-blocks-and-items-1.md#模型方塊狀態與材質) |
| `<namespace>/langgates/<name>/`                                                                 | 僅在條件成立時才載入的語言條目。[語言門控](04-crafting-loot-and-trade.md#語言門控)    |
| `<namespace>/sounds.json`                                                                       | 遊戲讀取的音效索引，與 `data/` 下的 `sounds/` 定義並列                                |
| `<namespace>/texts/*.txt`                                                                       | 純文字檔案，供世界介紹使用。[世界介紹](08-game-modes.md#世界介紹)                     |

**1.21.1** 以單數形式命名原版資料資料夾：`loot_table/`、`recipe/`、`advancement/`、`function/`、`structure/`、`tags/item/`、`tags/block/`。資源包在此處兩種寫法都可以；上面的複數名稱會按其單數對應項讀取，所以同一個資源包可用於兩個版本。

## 如何閱讀表格

*開始使用*

每個檔案都是標準 JSON。以下是一個具代表性的世界生成項目：

```json
{
  "blocks": [
    { "block": "minecraft:magenta_wool", "weight": 80 },
    { "block": "mypack:ruby_ore", "weight": 20 }
  ],
  "size": { "min": 4, "max": 12 },
  "attempts": 12,
  "maxTemperature": 0.5,
  "sparse": true,
  "replace": ["minecraft:stone", "minecraft:andesite"],
  "dimensions": ["minecraft:overworld", "minecraft:the_nether"]
}
```

本指南中的鍵表會說明某個鍵是否必填、它存放什麼，以及省略時的預設值。無法辨識的值會被記入日誌並以預設值取代，不會使遊戲當機。全文使用的值類型如下：

| 表格寫的是                                             | 你要寫成                                                                                                                                                         |
| ------------------------------------------------------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| 整數                                                   | `8`                                                                                                                                                              |
| 整數，刻                                               | `100`（20 刻 = 1 秒）                                                                                                                                            |
| 整數或範圍                                             | `8`，或以 `{ "min": 4, "max": 12 }` 在兩者之間隨機取值                                                                                                           |
| 0 到 15、1 到 100 等                                   | 落在該範圍內的整數                                                                                                                                               |
| 浮點數                                                 | `0.5`                                                                                                                                                            |
| 布林值                                                 | `true` 或 `false`                                                                                                                                                |
| 字串                                                   | `"words in quotes"`                                                                                                                                              |
| 方塊名稱、物品名稱                                     | `"minecraft:stone"`。方塊狀態就是名稱旁邊並列 `properties`：`{ "block": "minecraft:oak_log", "properties": { "axis": "x" } }`                                    |
| `namespace:name`                                       | `"mypack:ruby_ore"`                                                                                                                                              |
| 生態域名稱、音效名稱、分頁名稱                         | 同樣是加引號的 `namespace:name` 形式                                                                                                                             |
| 維度 id                                                | `"minecraft:overworld"`、`"minecraft:the_nether"`、`"minecraft:the_end"`，或資源包自己的 `"mypack:verdant"`。1.12.2 的數字 `0`、`-1` 和 `1` 仍會被當作這三個維度 |
| 十六進位顏色                                           | 六位十六進位數字，`"A0C8FF"`，`#` 可有可無                                                                                                                       |
| 材質路徑                                               | `"mypack:block/ruby_ore"`                                                                                                                                        |
| 整數清單                                               | `[4, 12]`                                                                                                                                                        |
| 方塊名稱清單                                           | `["minecraft:stone", "minecraft:andesite"]`                                                                                                                      |
| 生態域名稱清單                                         | `["minecraft:windswept_hills", "mypack:ruby_hills"]`                                                                                                             |
| 生態域類型清單                                         | `["mountain", "forest"]`，即[值清單](11-reference.md#值清單)中列出的類型詞，每個詞代表一個生態域標籤                                                             |
| 模組 id 或資源包命名空間清單                           | `["quark", "mypack"]`                                                                                                                                            |
| 物件清單                                               | `[{ "potion": "minecraft:strength", "amplifier": 1 }]`，鍵依該物件自己的表                                                                                       |
| 物件                                                   | `{ "type": "cluster" }`，鍵依其自己的表                                                                                                                          |
| 由角色對應到生態域的物件，或由變體名稱對應到變體的物件 | 鍵是前者，值是後者：`{ "ocean": "mypack:ruby_ocean" }`                                                                                                           |

大多數定義也接受 `requires`，這是一份由模組 id 或資源包命名空間組成的清單，列出的項目必須存在，否則該檔案會被跳過。

## 唯一的規則

*開始使用*

打開 jar，找到你想更改的檔案，並從 `assets` 或 `data` 起複製它的路徑：

```
assets/minecraft/textures/block/iron_ore.png                 （位於 Minecraft jar 中）
rdploader/assets/minecraft/textures/block/iron_ore.png       （你的覆寫）

data/minecraft/loot_tables/blocks/iron_ore.json              （位於 Minecraft jar 中）
rdploader/data/minecraft/loot_tables/blocks/iron_ore.json    （你的覆寫）
```

`assets` 或 `data` 之後的路徑，永遠與 jar 內的路徑完全相同。沒有任何東西被改名或搬動。

## 整理資源包

*開始使用*

散裝檔案可放在 `rdploader/assets/<namespace>/` 與 `rdploader/data/<namespace>/` 下運作。也可以用 zip 打包成一組。`rdploader` 中的資料夾永遠不會被當成資源包：它會被跳過，並在日誌中留下警告，所以請先把資源包壓成 zip 再放進去。壓縮時，請選取內容後壓縮，而不是壓縮包住它們的資料夾：最上層是單一資料夾、裡面才包著 `assets` 或 `data` 的 zip 會被跳過，日誌會說明。

```
rdploader/assets/minecraft/textures/block/iron_ore.png
rdploader/MyTextures.zip
```

**放錯資料夾的資源包。** 啟動時，在讀取 `rdploader` 之前，RDPL 會巡視遊戲的 `resourcepacks` 資料夾與每個世界的 `datapacks` 資料夾（專用伺服器上則是 `level-name` 所指的世界），並把找到的每個 RDPL 資源包 zip 移到 `rdploader`。zip 內含 RDPL 定義檔案，例如 `data/<namespace>/blocks/`，或在 1.12.2 資源包中為 `assets/<namespace>/blocks/`，即視為 RDPL 資源包。一般的資源包或資料包則留在原處。`rdploader` 中已有同名的 zip 時，該 zip 會留在原位，資料夾形式的 RDPL 資源包也一樣；兩者都會有警告。每次搬移都會寫入 `logs/rdpl.log`。遊戲會自行把被搬走的資源包從資源包清單或世界的資料包中移除，此後 RDPL 從 `rdploader` 載入它。

**優先順序。** 當兩個資源包含有相同的檔案時，請在名稱前加上 `RDPL` 與一個數字作為前綴；數字越大載入得越晚，也就越優先：

```
rdploader/RDPL0 BaseTextures.zip
rdploader/RDPL1 SeasonalTextures.zip
rdploader/RDPL9 ModFixes.zip
```

不分大小寫；數字之後的空格、連字號或底線可有可無；前綴不會顯示在顯示名稱中。沒有前綴的資源包最先載入，並且會輸給任何有編號的資源包。優先順序也會決定世界生成項目的順序，當一個資源包鋪下的方塊被另一個取代時，這一點就很重要。

**同一資源包內。** 命名空間依字母順序載入；每個命名空間內，先載入版本資料夾中的檔案，再載入資源包其餘部分的檔案，最後載入 RDPL 從針對其他遊戲版本的資源包轉換而來的檔案，各自依路徑排序。兩個檔案不會使用同一路徑，因此大多數內容在同一資源包內不會衝突。會衝突的是在檔案內部命名的內容：隊伍、計分目標與骰子保留第一個定義並記錄一則錯誤，而遊戲規則、右鍵收穫規則、Blast Plaster 設定與登錄表重新命名則保留最後一個。遊戲僅以其路徑命名，因此同一路徑出現在兩個命名空間中時，保留第一個。

**停用資源包**的方法是在其名稱後加上 `.disabled`。

**一個 zip 通用所有版本。** zip 可以為其支援的每個 Minecraft 版本各帶一個 `versions/<version>/` 資料夾：`versions/1.12.2/`、`versions/1.20.1/`、`versions/1.21.1/`，在 26.x 上則是它實際執行的確切版本 `versions/26.1.2/`、`versions/26.2/`、`versions/26.3/` 或 `versions/26.4.1/`。每個資料夾的配置都像該版本資源包的根目錄，包含 `pack.mcmeta`。執行中版本的資料夾下的檔案，會取代它所對應的根目錄檔案，並依本版本讀取的路徑讀入：在 1.20.1 上，1.12.2 根目錄中的 `assets/mypack/blocks/ruby_ore.json` 會被 `versions/1.20.1/data/mypack/blocks/ruby_ore.json` 取代，`assets/mypack/textures/blocks/ruby_ore.png` 會被 `versions/1.20.1/assets/mypack/textures/block/ruby_ore.png` 取代。在 1.21.1 和 26.x 上，原版資料夾改用單數名稱，因此根目錄的 `recipes/` 檔案會被 `recipe/` 底下的檔案取代。根目錄由所有版本共用，其他版本的資料夾永遠不會被讀取。執行中版本的資料夾一旦存在，不論是轉換寫入還是資源包作者放入，根目錄就不再被轉換：本版本原樣讀取的根目錄檔案（如音效）仍會載入，而為其他版本撰寫、需要移動或重寫的根目錄檔案則全部略過，因此取代它們的內容應放進版本資料夾。把各版本讀法相同的內容放在根目錄，只把有差異的部分放進版本資料夾，一個 zip 就能在這四個版本上載入。

**資源包會在版本之間轉換。** 載入為不同版本線編寫的資源包時，第一次會以相同方式轉換，並把變更寫入其自己的 `versions/<version>/` 資料夾，如上所述；這在載入時自動發生，包括 `/rdpl reload` 或 `/rdplserver reload` 觸發的載入，不需要專屬指令。每一對版本都可雙向轉換，因此 1.12.2、1.20.1、1.21.1 或 26.x 的資源包可以在其他任一版本上載入。26.3 的資源包同樣可以在每條版本線上載入，在較舊的版本上會以 26.2 的格式讀取，較舊的資源包也可以在 26.3 上載入。26.4.1 的資源包同樣可以在每條版本線上載入，在較舊的版本上會以 26.3 的格式讀取，較舊的資源包也可以在 26.4.1 上載入。一方有而另一方無法容納的內容會被捨棄，日誌會指出每一項捨棄：從 26.3 向下轉換時，被捨棄的包括除錯用密度函數、資源包自己的含水層排除與地表高度，以及 26.2 沒有的指令；向上轉換到 26.3 時，則包括生成目標的 `depth` 與 `offset`，以及雜訊路由器的礦脈鍵；從 26.4.1 向下轉換時，被捨棄的包括實體謂詞中的 `saddle` 測試、樹幹寬度，以及發射行為組件；向上轉換到 26.4.1 時，則包括流體的溫度與密度大小。[未沿用的鍵](11-reference.md#未沿用的鍵)列出全部內容。

根目錄的 `pack.mcmeta` 有最好，但並非必要：本模組會以自己的單一項目，將每個資源包呈現給遊戲，並附上遊戲預期的資源包格式，因此資源包永遠不會因格式編號而過時。在它旁邊放一個 `pack.png`，即可為該資料夾的項目提供圖示；沒有的話，該項目會顯示 RDPL 圖示。

### 帶括號的資料夾

```
assets/mypack/blocks/(ores)/ruby_ore.json    registers mypack:ruby_ore
assets/mypack/textures/(ores)/ruby.png       is found as textures/ruby.png
```

括號括起來的資料夾只決定檔案的排序，不改變它們的 id。它會從 id 或查找路徑中去掉，適用於 `assets/` 或 `data/` 之下、命名空間之上的任意路徑。

| 情況                            | 結果                                                                                                                                                                 |
| ------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `(ores)`                        | 從路徑中去掉                                                                                                                                                         |
| `(ores`, `a(b)`, `()`, `(a)(b)` | 作為一般資料夾保留在路徑中，日誌裡會有一條警告；不允許括號的 id 會捨棄該檔案                                                                                         |
| 名為 `(ruby).json` 的檔案       | 只有資料夾會被處理，所以檔名保持不變                                                                                                                                 |
| 兩個檔案落到同一路徑            | 日誌記錄一個錯誤，保留第一個。檔案依寫出的路徑排序，`(` 排在數字、字母、`_`、`-` 和 `.` 之前，因此 `blocks/(ores)/x.json` 優先於 `blocks/x.json`，`(a)` 優先於 `(b)` |
| 沒有 `pack_format` 的包         | 格式從資料夾名稱讀取，所以顯示格式的資料夾不要加括號                                                                                                                 |

## 資源包：誰優先

*開始使用*

預設情況下，RDPL 檔案位於玩家所選資源包之上，因此資源包無法覆寫它們。在 `RDPL` 前綴之後加上 `O` 或 `N`，即可逐個 RDPL 包決定：

```
rdploader/RDPLO Branding        永遠優先；資源包無法更動它
rdploader/RDPLN BaseTextures    資源包可以覆寫它
rdploader/RDPL1O Seasonal       優先順序與覆寫合併使用
```

沒有字母的 RDPL 包遵循設定選項 `overrideResourcePacks`。`/rdpl list` 會標出具有覆寫權的 RDPL 包。字母必須位於前綴末尾（其後接空格、連字號、底線或什麼都沒有），因此 `RDPLOverhaul` 是一個名為 `Overhaul` 的 RDPL 包，而不是帶有 `O` 旗標。

相同的層級也適用於資料包。標記為 `N` 的 RDPL 包位於世界自己的 `datapacks` 資料夾所帶資料包之下，標記為 `O` 的則位於它們之上。

### 資源包清單

`assets/<namespace>/packlist/` 底下的檔案決定遊戲的資源包清單如何處理每個用戶端資源包，包括 RDPL 自己的資源包。沒有這個檔案時，清單的行為與過去相同。

```json
{
  "defaultPacks": ["Faithful.zip"],
  "reloadFailures": 2,
  "packs": {
    "Faithful.zip": { "title": "Faithful", "description": "Shipped with this pack", "compatible": true, "position": "bottom" },
    "Branding.zip": { "hidden": true },
    "Core.zip": { "required": true, "fixedPosition": true, "position": "top" },
    "RDPL": { "title": "My Pack Content" }
  }
}
```

資源包以其 ID 指定：即 `resourcepacks` 中的檔名（可帶或不帶 `file/`），RDPL 自己的資源包為 `RDPL` 與 `RDPL (overriding)`，遊戲自己的資源包則為 `vanilla`。資源包依其順序合併，因此較後面的資源包會依每個鍵與每個 ID 覆寫前面的設定；較後面的 `defaultPacks` 會整個取代前面的。變更會在下次啟動遊戲時生效。

| 檔案鍵           | 類型 | 預設值 | 作用                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| ---------------- | ---- | ------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `defaultPacks`   | 清單 | 空     | 遊戲第一次啟動且沒有選取任何資源包時啟用的資源包。RDPL 會在 `rdploader/config/packlist.seen` 中記下它已經檢查過。                                                                                                                                                                                                                                                                                                                                                                    |
| `reloadFailures` | 數字 | 0      | 一次工作階段中資源重新載入失敗達到此次數後，選取會改為 `defaultPacks`，而不是空。0 則保留遊戲的行為。在 26.1.2 上，核心著色器編譯失敗的資源包會在啟動時讓用戶端當機，早於任何備援機制執行；這是原版的錯誤，26.2 已修正。在畫面中選取這樣的資源包，即可在所有版本上恢復正常。如果重新載入失敗後保留的資源包也失敗，那麼讓這些資源包保持開啟的規則會在本次工作階段中停止，遊戲會在標題畫面結束，且不會留下損壞的資源包；只要該資源包仍為必要，重新載入失敗會在每次重新啟動時重複出現。 |
| `packs`          | 物件 | 空     | 依資源包 ID 設定的選項，見下文。                                                                                                                                                                                                                                                                                                                                                                                                                                                     |

| 資源包鍵        | 類型              | 預設值  | 作用                                                                                                                            |
| --------------- | ----------------- | ------- | ------------------------------------------------------------------------------------------------------------------------------- |
| `title`         | 文字或語言鍵      | -       | 取代清單所顯示的名稱。                                                                                                          |
| `description`   | 文字或語言鍵      | -       | 取代清單所顯示的描述。                                                                                                          |
| `compatible`    | true 或 false     | `false` | `true`：不顯示不相容警告，遊戲也不會因格式而把該資源包移出選取。`false`：顯示不相容警告，遊戲可能會因格式而把該資源包移出選取。 |
| `hidden`        | true 或 false     | `false` | `true`：資源包保持啟用且不列在清單中。這同時使其成為必要項。`false`：資源包列在清單中，可以開啟或關閉。                         |
| `required`      | true 或 false     | `false` | `true`：資源包永遠啟用，無法關閉。`false`：資源包可以開啟或關閉。                                                               |
| `position`      | `top` 或 `bottom` | -       | 啟用時資源包所落的位置。與 `fixedPosition` 併用時，即為它固定的位置。                                                           |
| `fixedPosition` | true 或 false     | `false` | `true`：資源包不能移動或越過。由於遊戲不儲存固定的資源包，這同時使其成為必要項。`false`：資源包可以像其他資源包一樣移動與越過。 |

RDPL 自己的資源包與遊戲自己的資源包永遠保持啟用；`required: false` 無法關閉其中任何一個。在 1.12.2 上，`vanilla` 只接受 `title`、`description` 與 `hidden`，因為遊戲自己的資源包在那裡不是清單中可選的項目。RDPL 自己資源包的位置只由 `N` 和 `O` 層級決定，因此 `RDPL` 或 `RDPL (overriding)` 上的 `position` 不起作用，並會作為錯誤記入日誌。

---

[目錄](../../HOWTO.md#繁體中文) · [← 上一頁](00-resource-data-pack-loader.md) · [下一頁 →](02-how-packs-work.md)
