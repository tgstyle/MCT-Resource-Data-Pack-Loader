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

本指南中的每個路徑都從 `assets/` 起算，因此對於命名空間為 `mypack` 的資源包，`<namespace>/blocks/*.json` 在磁碟上就是 `assets/mypack/blocks/ruby_ore.json`。每個章節都會在標題下方重複列出自己的路徑，並說明該路徑對應到什麼。

| 路徑                                                                                            | 內容                                                                                                                                             |
| ----------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------ |
| `<namespace>/blocks/*.json`                                                                     | 方塊定義。[方塊](03-blocks-and-items-1.md#方塊)                                                                                                  |
| `<namespace>/items/*.json`                                                                      | 物品定義。[物品](03-blocks-and-items-2.md#物品)                                                                                                  |
| `<namespace>/fluids/*.json`                                                                     | 附帶方塊與桶的流體。[流體](03-blocks-and-items-2.md#流體)                                                                                        |
| `<namespace>/fluid_rules/*.json`                                                                | 為原版水與岩漿附加反應。[水與岩漿的規則](03-blocks-and-items-2.md#水與岩漿的規則)                                                                |
| `<namespace>/materials/*.json`                                                                  | 工具與盔甲的材料。[材料、分頁、音效、礦物辭典](03-blocks-and-items-2.md#材料分頁音效礦物辭典)                                                    |
| `<namespace>/tabs/*.json`                                                                       | 創造模式分頁。[材料、分頁、音效、礦物辭典](03-blocks-and-items-2.md#材料分頁音效礦物辭典)                                                        |
| `<namespace>/sounds/*.json`                                                                     | 音效事件。[材料、分頁、音效、礦物辭典](03-blocks-and-items-2.md#材料分頁音效礦物辭典)                                                            |
| `<namespace>/oredict/*.json`                                                                    | 礦物辭典名稱。[材料、分頁、音效、礦物辭典](03-blocks-and-items-2.md#材料分頁音效礦物辭典)                                                        |
| `<namespace>/biomes/*.json`                                                                     | 生態域定義。[生態域](06-the-world-1.md#生態域)                                                                                                   |
| `<namespace>/worldgen/*.json`                                                                   | 生成什麼，以及在哪裡生成。[世界生成項目](07-generating-the-world.md#世界生成項目)                                                                |
| `<namespace>/caveregions/*.json`                                                                | 繪製在地下的具名區域。[洞穴區域](06-the-world-2.md#洞穴區域)                                                                                     |
| `<namespace>/dimensions/*.json`                                                                 | 維度定義。[維度](06-the-world-1.md#維度)                                                                                                         |
| `<namespace>/celestial/*.json`                                                                  | Galacticraft 星圖上的星系與天體。[Galacticraft 天體](06-the-world-1.md#galacticraft-天體)                                                        |
| `<namespace>/worldtemplates/*.json`                                                             | 將整個世界的設定放進一個檔案。[世界範本](06-the-world-1.md#世界範本)                                                                             |
| `<namespace>/worldintro/*.json`                                                                 | 玩家進入世界時顯示的頁面。[世界介紹](08-game-modes.md#世界介紹)                                                                                  |
| `<namespace>/gates/*.json`                                                                      | 傳送門與維度的條件。[傳送門與閘門](06-the-world-2.md#傳送門與閘門)                                                                               |
| `<namespace>/gamerules/*.json`                                                                  | 新世界的遊戲規則。[遊戲規則](06-the-world-1.md#遊戲規則)                                                                                         |
| `<namespace>/teams/*.json`                                                                      | 原版計分板上的陣營，以及加入陣營的對象。[隊伍](08-game-modes.md#隊伍)                                                                            |
| `<namespace>/scoring/*.json`                                                                    | 目標、積分，以及比賽如何結束。[計分](08-game-modes.md#計分)                                                                                      |
| `<namespace>/raids/*.json`                                                                      | 玩家把不祥之兆帶進村莊時，前來突襲村莊的各波敵人。[突襲](08-game-modes.md#突襲)                                                                  |
| `<namespace>/entities/*.json`                                                                   | 以既有實體為基礎建立的實體變體。[實體變體](05-creatures-and-hazards-1.md#實體變體)                                                               |
| `<namespace>/hardness/*.json`                                                                   | 針對一組方塊的挖掘時間與爆炸倍率。[硬度群組](03-blocks-and-items-2.md#硬度群組)                                                                  |
| `<namespace>/ranks/*.json`                                                                      | 生物生成時可以抽取的隨機層級：額外生命值、傷害、效果、掉落物和名稱標籤。[生物等級](05-creatures-and-hazards-1.md#生物等級)                       |
| `<namespace>/hearts/*.json`                                                                     | 玩家透過進度、多樣的飲食或隊伍分數獲得的額外心數，隨玩家一起儲存，也可以再失去。[最大生命值獎勵](05-creatures-and-hazards-1.md#最大生命值獎勵)   |
| `<namespace>/orders/*.json`                                                                     | 實體變體在箱子旁為玩家完成的工作。[工作訂單](05-creatures-and-hazards-2.md#工作訂單)                                                             |
| `<namespace>/exposures/*.json`                                                                  | 讓靠近指定方塊、攜帶指定物品或位於指定維度、生態域、結構、洞穴區域或高度的玩家受到曝露的危險。[曝露設定](05-creatures-and-hazards-2.md#曝露設定) |
| `<namespace>/enchanting/*.json`                                                                 | 附魔台提供什麼、要求什麼、拿走什麼：依附魔、依物品以及整體。 [附魔台](04-crafting-loot-and-trade.md#附魔台)                                      |
| `<namespace>/sleeping/*.json`                                                                   | 床是否設定重生點，需要多少玩家睡覺才能跳過夜晚，以及玩家入睡、醒來和天亮時顯示的文字。 [睡眠](04-crafting-loot-and-trade.md#睡眠)                |
| `<namespace>/overrides/<target>/<name>.json`                                                    | 就地修改既有方塊、物品與藥水類型的屬性。[屬性覆寫](03-blocks-and-items-2.md#屬性覆寫)                                                            |
| `<namespace>/villages/*.json`                                                                   | 村莊可以興建的地塊。[村莊地塊](07-generating-the-world.md#村莊地塊)                                                                              |
| `<namespace>/pathintersects/*.json`                                                             | 繪製在村莊道路交會處的圖樣。[村莊道路](09-control-2.md#村莊道路)                                                                                 |
| `<namespace>/structuremaps/*.json`                                                              | 在網格上組合成一棟大型建築的範本。[結構地圖](07-generating-the-world.md#結構地圖)                                                                |
| `<namespace>/citymaps/*.json`                                                                   | 手繪的街道配置，村莊依此規劃而非自行生長。[城市配置地圖](07-generating-the-world.md#城市配置地圖)                                                |
| `<namespace>/portalframes/*.json`                                                               | 玩家可以建造並點燃的框架。[傳送門框架](06-the-world-2.md#傳送門框架)                                                                             |
| `<namespace>/blastplaster/*.json`                                                               | Blast Plaster 在爆炸後依維度執行的動作。[Blast Plaster 整合](10-other-mods.md#blast-plaster-整合)                                                |
| `<namespace>/structures/*.nbt`                                                                  | 供樹苗、`imprint` 與模組覆寫使用的範本。[可以覆寫的內容](02-how-packs-work.md#可以覆寫的內容)                                                    |
| `<namespace>/recipes/*.json`                                                                    | 合成配方，新增或取代。[可以覆寫的內容](02-how-packs-work.md#可以覆寫的內容)                                                                      |
| `<namespace>/recipe_removals/*.json`                                                            | 依名稱、命名空間或產出刪除的配方。[可以覆寫的內容](02-how-packs-work.md#可以覆寫的內容)                                                          |
| `<namespace>/recipe_swaps/*.json`                                                               | 在合成和燒煉配方中將一種物品替換為另一種。[配方替換](04-crafting-loot-and-trade.md#配方替換)                                                     |
| `<namespace>/recipe_bridges/*.json`                                                             | RDPL 如何連到另一個模組的機器配方清單。[機器配方](04-crafting-loot-and-trade.md#機器配方)                                                        |
| `<namespace>/machine_recipes/*.json`                                                            | 透過橋接加入或移除的機器配方。[機器配方](04-crafting-loot-and-trade.md#機器配方)                                                                 |
| `<namespace>/tinker_materials/*.json`                                                           | 加入 Tinkers' Construct 的材料。[Tinkers' Construct 材料](10-other-mods.md#tinkers-construct-材料)                                               |
| `<namespace>/infusion_types/*.json`                                                             | 加入 Mekanism 的注入類型。[Mekanism 注入類型](10-other-mods.md#mekanism-注入類型)                                                                |
| `<namespace>/recipe_locks/*.json`                                                               | 玩家取得進度之前保持鎖定的配方。[配方鎖](04-crafting-loot-and-trade.md#配方鎖)                                                                   |
| `<namespace>/craft_rules/*.json`                                                                | 指定的合成配方產出什麼、留下什麼，以及誰可以合成。[合成規則](04-crafting-loot-and-trade.md#合成規則)                                             |
| `<namespace>/for_each/*.json`                                                                   | 從範本寫出資料包檔案的生成器，每個符合的項目寫一次。[生成器](04-crafting-loot-and-trade.md#生成器)                                               |
| `<namespace>/spawn_locks/*.json`                                                                | 條件滿足之前不會生成的生物。[生成鎖](05-creatures-and-hazards-1.md#生成鎖)                                                                       |
| `<namespace>/spawn_swaps/*.json`                                                                | 生成時把生物替換成其他生物，並可額外生成更多個體。[生成替換](05-creatures-and-hazards-1.md#生成替換)                                             |
| `<namespace>/hurt_rules/*.json`                                                                 | 生物傷害其他生物時被取消，或執行一個函數。[傷害規則](05-creatures-and-hazards-1.md#傷害規則)                                                     |
| `<namespace>/zones/*.json`                                                                      | 玩家不可破壞、放置、使用、開啟或飛行的固定區域。[區域規則](08-game-modes.md#區域規則)                                                            |
| `<namespace>/schedules/*.json`                                                                  | 以伺服器身分依計時器執行一次或反覆執行的函數。[排程](05-creatures-and-hazards-1.md#排程)                                                         |
| `<namespace>/scripts/events/*.json`                                                             | 遊戲事件觸發時執行的腳本，例如方塊被放置或玩家登入。[腳本](09-control-1.md#腳本)                                                                 |
| `<namespace>/scripts/registries/*.json`                                                         | 遊戲登錄物件時執行的腳本，用來把物件加入登錄表。[登錄表腳本](09-control-1.md#登錄表腳本)                                                         |
| `<namespace>/commands/*.json`                                                                   | 整合包新增的指令，由函數或腳本執行。[資料包指令](11-reference.md#資料包指令)                                                                     |
| `<namespace>/syncdata/*.json`                                                                   | 為每位玩家與整個世界保存的具名值，由卡片、對話、指令與腳本設定與顯示。[同步資料](05-creatures-and-hazards-1.md#同步資料)                         |
| `<namespace>/command_guards/*.json`                                                             | 在條件成立之前，阻擋玩家執行另一個指令。[指令防護](11-reference.md#指令防護)                                                                     |
| `<namespace>/item_locks/*.json`                                                                 | 玩家取得進度之前，在其清單中隱藏的物品。[物品鎖](04-crafting-loot-and-trade.md#物品鎖)                                                           |
| `<namespace>/weights/*.json`                                                                    | 物品重量、負重上限與負重階段。[物品重量](04-crafting-loot-and-trade.md#物品重量)                                                                 |
| `<namespace>/disabled/*.json`                                                                   | 退出遊戲的方塊與物品。[停用的方塊與物品](04-crafting-loot-and-trade.md#停用的方塊與物品)                                                         |
| `<namespace>/furnace/*.json`                                                                    | 新增與移除的熔爐配方。[熔爐配方與燃料](04-crafting-loot-and-trade.md#熔爐配方與燃料)                                                             |
| `<namespace>/tooltips/*.json`                                                                   | 額外的工具提示行。[工具提示](04-crafting-loot-and-trade.md#工具提示)                                                                             |
| `<namespace>/fuels/*.json`                                                                      | 燃燒時間。[熔爐配方與燃料](04-crafting-loot-and-trade.md#熔爐配方與燃料)                                                                         |
| `<namespace>/brewing/*.json`                                                                    | 釀造台配方。[藥水、藥水類型與釀造](04-crafting-loot-and-trade.md#藥水藥水類型與釀造)                                                             |
| `<namespace>/potions/*.json`                                                                    | 藥水效果。[藥水、藥水類型與釀造](04-crafting-loot-and-trade.md#藥水藥水類型與釀造)                                                               |
| `<namespace>/potion_types/*.json`                                                               | 以這些效果組成的瓶裝藥水。[藥水、藥水類型與釀造](04-crafting-loot-and-trade.md#藥水藥水類型與釀造)                                               |
| `<namespace>/enchantments/*.json`                                                               | 自訂附魔。[附魔](04-crafting-loot-and-trade.md#附魔)                                                                                             |
| `<namespace>/villagers/*.json`                                                                  | 村民職業。[村民與交易](04-crafting-loot-and-trade.md#村民與交易)                                                                                 |
| `<namespace>/trades/*.json`                                                                     | 各職業買進與賣出的東西。[村民與交易](04-crafting-loot-and-trade.md#村民與交易)                                                                   |
| `<namespace>/loot_tables/*.json`                                                                | 戰利品表，取代原有的。[可以覆寫的內容](02-how-packs-work.md#可以覆寫的內容)                                                                      |
| `<namespace>/loot_injections/*.json`                                                            | 依戰利品表、命名空間、比對模式或種類，加入既有戰利品表的多個池。[戰利品注入](04-crafting-loot-and-trade.md#戰利品注入)                           |
| `<namespace>/mob_drops/*.json`                                                                  | 從生物掉落物中移除的物品，以及額外加入的物品堆。[生物掉落](04-crafting-loot-and-trade.md#生物掉落)                                               |
| `<namespace>/loot_removals/*.json`                                                              | 從既有戰利品表中移除或改寫的條目，或直接清空整張表。[戰利品移除](04-crafting-loot-and-trade.md#戰利品移除)                                       |
| `<namespace>/breeding/*.json`                                                                   | 動物用來繁殖的額外食物。[繁殖食物](04-crafting-loot-and-trade.md#繁殖食物)                                                                       |
| `<namespace>/block_drops/*.json`                                                                | 資源包並不擁有的方塊所額外增加或取代的掉落物。[方塊掉落物](04-crafting-loot-and-trade.md#方塊掉落物)                                             |
| `<namespace>/anvils/*.json`                                                                     | 鐵砧為指定物品附加的附魔、由此獲得的進度，以及在此之前的鎖定。[鐵砧操作](04-crafting-loot-and-trade.md#鐵砧操作)                                 |
| `<namespace>/affixes/*.json`                                                                    | 物品在玩家第一次持有時隨機出的屬性加成與插槽。[詞綴與插槽](04-crafting-loot-and-trade.md#詞綴與插槽)                                             |
| `<namespace>/gems/*.json`                                                                       | 鐵砧為換取屬性加成而嵌入插槽的物品。[詞綴與插槽](04-crafting-loot-and-trade.md#詞綴與插槽)                                                       |
| `<namespace>/cards/*.json`                                                                      | 由觸發器顯示的螢幕卡片，以及本模組自己說出的訊息。[卡片](08-game-modes.md#卡片)                                                                  |
| `<namespace>/dialogs/*.json`                                                                    | 與實體變體配合的分支對話：文字節點，以及前進、執行函式或顯示卡片的回覆。[對話](08-game-modes.md#對話)                                            |
| `<namespace>/dice/*.json`                                                                       | 帶有加權面的資源包骰子、牌組、誰能聽到擲骰結果，以及結果的措辭。[骰子與牌組](08-game-modes.md#骰子與牌組)                                        |
| `<namespace>/games/*.json`                                                                      | 以生物作棋子進行的桌上遊戲：棋盤、棋子與其走法，以及結果的獎勵。[桌上遊戲](08-game-modes.md#桌上遊戲)                                            |
| `<namespace>/veins/*.json`                                                                      | 工具一次挖完的方塊組，可設上限和飢餓消耗。[礦脈連鎖挖掘](04-crafting-loot-and-trade.md#礦脈連鎖挖掘)                                             |
| `<namespace>/harvests/*.json`                                                                   | 右鍵即可收穫並補種的作物。[右鍵收穫](04-crafting-loot-and-trade.md#右鍵收穫)                                                                     |
| `<namespace>/carries/*.json`                                                                    | 玩家潛行時可以拿起並放回的方塊和生物。[搬運](04-crafting-loot-and-trade.md#搬運)                                                                 |
| `<namespace>/player_loot/*.json`                                                                | 玩家死亡時擲出的戰利品表。[玩家戰利品](04-crafting-loot-and-trade.md#玩家戰利品)                                                                 |
| `<namespace>/soulbound/*.json`                                                                  | 玩家死亡後仍留在身上的物品。[靈魂綁定物品](04-crafting-loot-and-trade.md#靈魂綁定物品)                                                           |
| `<namespace>/diets/*.json`                                                                      | 讓重複吃同一種食物飽足較少、飲食多樣則飽足較多的規則。 [飲食多樣性](04-crafting-loot-and-trade.md#飲食多樣性)                                    |
| `<namespace>/columns/*.json`                                                                    | 玩家破壞方塊時，其上方連續的下落方塊會一併被破壞。 [下落方塊柱](04-crafting-loot-and-trade.md#下落方塊柱)                                        |
| `<namespace>/leaf_decay/*.json`                                                                 | 被移除原木周圍的樹葉會在較短的計時後消失。 [樹葉消失](04-crafting-loot-and-trade.md#樹葉消失)                                                    |
| `<namespace>/tree_growth/*.json`                                                                | 原版與其他模組的樹苗，每次會長出幾格的樹。[樹木生長規則](04-crafting-loot-and-trade.md#樹木生長規則)                                             |
| `<namespace>/flower_spreads/*.json`                                                             | 在草或其他方塊上使用骨粉時，其周圍額外放置的花。[花朵擴散](04-crafting-loot-and-trade.md#花朵擴散)                                               |
| `<namespace>/paired_doors/*.json`                                                               | 緊貼在門旁、鉸鏈鏡像對稱的另一扇門會隨之開關。[成對的門](04-crafting-loot-and-trade.md#成對的門)                                                 |
| `<namespace>/grass_seeds/*.json`                                                                | 割除高草時掉落的種子，可以新增或移除。[草種子](03-blocks-and-items-2.md#草種子)                                                                  |
| `<namespace>/dispenser_behaviors/*.json`                                                        | 發射器對物品的處理方式：掉落、放置、射出、倒出，或什麼都不做。[發射器行為](04-crafting-loot-and-trade.md#發射器行為)                             |
| `<namespace>/piston_conversions/*.json`                                                         | 被活塞推動時會變成其他方塊的方塊。[活塞轉換](04-crafting-loot-and-trade.md#活塞轉換)                                                             |
| `<namespace>/item_in_fluid/*.json`                                                              | 掉落的物品在流體中停留一段時間後，會變成其他物品。[世界中的物品轉換](04-crafting-loot-and-trade.md#世界中的物品轉換)                             |
| `<namespace>/burn_conversions/*.json`                                                           | 掉落的物品在火焰或岩漿中不會燒毀，而是變成其他物品。[世界中的物品轉換](04-crafting-loot-and-trade.md#世界中的物品轉換)                           |
| `<namespace>/explosion_conversions/*.json`                                                      | 爆炸時方塊與掉落物不會被炸毀，而是變成其他方塊或物品。[爆炸轉換](04-crafting-loot-and-trade.md#爆炸轉換)                                         |
| `<namespace>/advancements/*.json`                                                               | 進度。[可以覆寫的內容](02-how-packs-work.md#可以覆寫的內容)                                                                                      |
| `<namespace>/functions/*.mcfunction`                                                            | 函數檔案。[可以覆寫的內容](02-how-packs-work.md#可以覆寫的內容)                                                                                  |
| `<namespace>/registry_remap/*.json`                                                             | 將舊名稱對應到新名稱。[登錄表重新命名](02-how-packs-work.md#登錄表重新命名)                                                                      |
| `<namespace>/texts/*.txt`                                                                       | 純文字檔案，供世界介紹使用。[世界介紹](08-game-modes.md#世界介紹)                                                                                |
| `<namespace>/langgates/<name>/gate.json`                                                        | 僅在資源包的條件成立時才載入的語言條目。[語言閘門](04-crafting-loot-and-trade.md#語言閘門)                                                       |
| `<namespace>/models/`、`<namespace>/blockstates/`、`<namespace>/textures/`、`<namespace>/lang/` | 一般的資產資料夾。[模型、方塊狀態與材質](03-blocks-and-items-1.md#模型方塊狀態與材質)                                                            |

## 如何閱讀表格

*開始使用*

每個檔案都是標準 JSON。以下是一個具代表性的世界生成項目：

```json
{
  "blocks": [
    { "block": "minecraft:wool", "weight": 80, "properties": { "color": "magenta" } },
    { "block": "mypack:ruby_ore", "weight": 20 }
  ],
  "size": { "min": 4, "max": 12 },
  "attempts": 12,
  "maxTemperature": 0.5,
  "sparse": true,
  "replace": ["minecraft:stone", "minecraft:andesite"],
  "dimensions": [0, -1]
}
```

本指南中的鍵表會說明某個鍵是否必填、它存放什麼，以及省略時的預設值。無法辨識的值會被記入日誌並以預設值取代，不會使遊戲當機。全文使用的值類型如下：

| 當表格寫的是                                           | 你要寫的是                                                                 |
| ------------------------------------------------------ | -------------------------------------------------------------------------- |
| 整數                                                   | `8`                                                                        |
| 整數，刻                                               | `100`（20 刻 = 1 秒）                                                      |
| 整數或範圍                                             | `8`，或以 `{ "min": 4, "max": 12 }` 在兩者之間隨機取值                     |
| 0 到 15、1 到 100 等                                   | 落在該範圍內的整數                                                         |
| 小數                                                   | `0.5`                                                                      |
| 布林值                                                 | `true` 或 `false`                                                          |
| 字串                                                   | `"words in quotes"`                                                        |
| 方塊名稱、物品名稱                                     | `"minecraft:stone"`，中繼資料作為第三段：`"minecraft:stone:3"`             |
| `namespace:name`                                       | `"mypack:ruby_ore"`                                                        |
| 生態域名稱、音效名稱、分頁名稱                         | 同樣是加引號的 `namespace:name` 形式                                       |
| 十六進位顏色                                           | 六位十六進位數字，`"A0C8FF"`，`#` 可有可無                                 |
| 材質路徑                                               | `"mypack:blocks/ruby_ore"`                                                 |
| 整數清單                                               | `[0, -1]`                                                                  |
| 方塊名稱清單                                           | `["minecraft:stone", "minecraft:andesite"]`                                |
| 生態域名稱清單                                         | `["minecraft:extreme_hills", "mypack:ruby_hills"]`                         |
| 辭典類型清單                                           | `["MOUNTAIN", "FOREST"]`                                                   |
| 模組 id 或資源包命名空間清單                           | `["quark", "mypack"]`                                                      |
| 物件清單                                               | `[{ "potion": "minecraft:strength", "amplifier": 1 }]`，鍵依該物件自己的表 |
| 物件                                                   | `{ "type": "cluster" }`，鍵依其自己的表                                    |
| 由角色對應到生態域的物件，或由變體名稱對應到變體的物件 | 鍵是前者，值是後者：`{ "ocean": "mypack:ruby_ocean" }`                     |

大多數定義也接受 `requires`，這是一份由模組 id 或資源包命名空間組成的清單，列出的項目必須存在，否則該檔案會被跳過。

## 唯一的規則

*開始使用*

打開 jar，找到你想修改的檔案，並從 `assets` 起複製它的路徑：

```
assets/minecraft/textures/blocks/iron_ore.png        (in the Minecraft jar)
rdploader/assets/minecraft/textures/blocks/iron_ore.png    (your override)
```

`assets` 之後的路徑一律與 jar 內的路徑完全相同。沒有任何東西會被改名或移動。

## 整理資源包

*開始使用*

散裝檔案可在 `rdploader/assets/<namespace>/` 下運作。也可以把檔案分組，做成 zip。`rdploader` 中的資料夾永遠不會被視為資源包：它會被跳過，並在日誌中留下警告，因此請先把資源包壓縮成 zip 再放進去。

```
rdploader/assets/minecraft/textures/blocks/iron_ore.png
rdploader/MyTextures.zip
```

**放錯資料夾的資源包。** 啟動時，在讀取 `rdploader` 之前，RDPL 會檢查遊戲的 `resourcepacks` 資料夾，並把找到的每個 RDPL 資源包 zip 移進 `rdploader`。當 zip 內含 RDPL 定義檔案時，它就是 RDPL 資源包，例如 `assets/<namespace>/blocks/`，或者對於現代資源包而言是 `data/<namespace>/blocks/`。一般的資源包會留在原處。若 `rdploader` 已有同名的 zip，該 zip 會留在原處，位於資料夾中的 RDPL 資源包也一樣；兩者都會產生警告。每一次移動都會寫入 `logs/rdpl.log`。被移動的資源包不再顯示在資源包清單中，之後 RDPL 會從 `rdploader` 載入它。

**優先順序。** 當兩個資源包含有相同的檔案時，請在名稱前加上 `RDPL` 與一個數字作為前綴；數字越大載入得越晚，也就越優先：

```
rdploader/RDPL0 BaseTextures.zip
rdploader/RDPL1 SeasonalTextures.zip
rdploader/RDPL9 ModFixes.zip
```

不分大小寫；數字之後的空格、連字號或底線可有可無；前綴不會顯示在顯示名稱中。沒有前綴的資源包最先載入，並且會輸給任何有編號的資源包。優先順序也會決定世界生成項目的順序，當一個資源包鋪下的方塊被另一個取代時，這一點就很重要。

**同一個資源包內部。** 命名空間依字母順序載入；每個命名空間內，先載入版本資料夾中的檔案，再載入資源包其餘部分的檔案，各自依路徑排序。兩個檔案不會有相同的路徑，所以大多數內容在同一個資源包內不會衝突。檔案內部命名的內容則可能衝突：隊伍與計分目標保留第一個定義並記錄一則錯誤，而骰子、牌組、遊戲規則、創造模式分頁、收穫規則、Blast Plaster 設定與登錄表重新命名則保留最後一個。遊戲僅以路徑命名，因此同一路徑出現在兩個命名空間中時，保留第一個。

**停用資源包**的方法是在其名稱後加上 `.disabled`。

**一個 zip 適用於所有版本。** zip 可以為其支援的每個 Minecraft 版本各帶一個 `versions/<version>/` 資料夾：`versions/1.12.2/`、`versions/1.20.1/`、`versions/1.21.1/`，在 26.x 上則是它所執行的確切版本，`versions/26.1.2/`、`versions/26.2/` 或 `versions/26.3/`。每個資料夾的配置都與該版本資源包的根目錄相同，包括 `pack.mcmeta`。執行中版本的資料夾下的檔案，會取代它所對應的根目錄檔案，並依本版本讀取的路徑讀入：在 1.20.1 上，1.12.2 根目錄中的 `assets/mypack/blocks/ruby_ore.json` 會被 `versions/1.20.1/data/mypack/blocks/ruby_ore.json` 取代，`assets/mypack/textures/blocks/ruby_ore.png` 會被 `versions/1.20.1/assets/mypack/textures/block/ruby_ore.png` 取代。在 1.21.1 和 26.x 上，原版資料夾改用單數名稱，因此根目錄的 `recipes/` 檔案會被 `recipe/` 底下的檔案取代。根目錄由所有版本共用，其他版本的資料夾永遠不會被讀取。執行中版本的資料夾一旦存在，不論是轉換寫入還是資源包作者放入，根目錄就不再被轉換：本版本原樣讀取的根目錄檔案（如音效）仍會載入，而為其他版本撰寫、需要移動或重寫的根目錄檔案則全部略過，因此取代它們的內容應放進版本資料夾。把所有版本讀取方式相同的內容放在根目錄，只把有差異的部分放進版本資料夾，一個 zip 就能在全部四條線上載入。

**資源包可在版本之間轉換。** 載入為另一條版本線編寫的資源包時，會在第一次載入時以同樣的方式轉換，並將變更的內容寫入它自己的 `versions/<version>/` 資料夾，如上所述；這會在載入時自動發生，包括由 `/rdpl reload` 或 `/rdplserver reload` 觸發的那次載入，不需要另外的指令。任意兩個版本之間都可以雙向轉換，因此 1.12.2、1.20.1、1.21.1 或 26.x 的資源包都能在其他任何一條線上載入。26.3 的資源包同樣能在每條線上載入，在較舊的線上透過 26.2 格式讀取，而較舊的資源包也能在 26.3 上載入。一方有而另一方容納不了的內容會被捨棄，日誌會逐一指明：從 26.3 向下轉換時，被捨棄的包括除錯密度函數、資源包自己的含水層排除與地表高度，以及 26.2 沒有的指令；向上轉換到 26.3 時，被捨棄的包括生成目標的 `depth` 與 `offset`，以及雜訊路由器的礦脈鍵。在 1.12.2 上，現代資源包的原版世界生成內容（例如其生態域、地物與雜訊設定）以及其 `neoforge` 資料夾也會被略去，因為 1.12.2 對這兩者都沒有對應物。

### 帶括號的資料夾

```
assets/mypack/blocks/(ores)/ruby_ore.json    registers mypack:ruby_ore
assets/mypack/textures/(ores)/ruby.png       is found as textures/ruby.png
```

括號括起來的資料夾只決定檔案的排序，不改變它們的 id。它會從 id 或查找路徑中去掉，適用於 `assets/` 之下、命名空間之上的任意路徑。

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

| 檔案鍵           | 類型 | 預設值 | 作用                                                                                                              |
| ---------------- | ---- | ------ | ----------------------------------------------------------------------------------------------------------------- |
| `defaultPacks`   | 清單 | 空     | 遊戲第一次啟動且沒有選取任何資源包時啟用的資源包。RDPL 會在 `rdploader/config/packlist.seen` 中記下它已經檢查過。 |
| `reloadFailures` | 數字 | 0      | 一次工作階段中資源重新載入失敗達到此次數後，選取會改為 `defaultPacks`，而不是空。0 則保留遊戲的行為。             |
| `packs`          | 物件 | 空     | 依資源包 ID 設定的選項，見下文。                                                                                  |

| 資源包鍵        | 類型              | 預設值  | 作用                                                                                                                                         |
| --------------- | ----------------- | ------- | -------------------------------------------------------------------------------------------------------------------------------------------- |
| `title`         | 文字或語言鍵      | -       | 取代清單所顯示的名稱。                                                                                                                       |
| `description`   | 文字或語言鍵      | -       | 取代清單所顯示的描述。                                                                                                                       |
| `compatible`    | true 或 false     | `false` | `true`：不顯示不相容警告，遊戲也不會因格式而把該資源包移出選取。`false`：遊戲會警告格式不符的資源包，並可能把它移出選取。                    |
| `hidden`        | true 或 false     | false   | `true`：資源包保持啟用且不列在清單中，同時使其成為必要項。`false`：資源包列在清單中，可以開啟或關閉。                                        |
| `required`      | true 或 false     | `false` | `true`：資源包永遠啟用，無法關閉。`false`：玩家可以在選單中開啟或關閉該資源包。                                                              |
| `position`      | `top` 或 `bottom` | -       | 啟用時資源包所落的位置。與 `fixedPosition` 併用時，即為它固定的位置。                                                                        |
| `fixedPosition` | true 或 false     | `false` | `true`：資源包不能移動或越過。由於遊戲不儲存固定的資源包，這同時使其成為必要項。`false`：資源包可以移動或越過，`position` 只決定它落在哪裡。 |

RDPL 自己的資源包與遊戲自己的資源包永遠保持啟用；`required: false` 無法關閉其中任何一個。在 1.12.2 上，`vanilla` 只接受 `title`、`description` 與 `hidden`，因為遊戲自己的資源包在那裡不是清單中可選的項目。RDPL 自己資源包的位置只由 `N` 和 `O` 層級決定，因此 `RDPL` 或 `RDPL (overriding)` 上的 `position` 不起作用，並會作為錯誤記入日誌。

---

[目錄](../../HOWTO.md#繁體中文) · [← 上一頁](00-resource-data-pack-loader.md) · [下一頁 →](02-how-packs-work.md)
