[目錄](../../HOWTO.md#繁體中文) · [下一頁 →](01-getting-started.md)

# Resource Data Pack Loader

**一個資料夾，即可覆寫 Minecraft 或任何模組提供的內容，以 JSON 定義新內容，並控制世界的生成方式；在每個世界、用戶端與伺服器上皆能生效，不需要玩家開啟任何開關。**

十五個可直接運作的範例。將其中任何一個直接放進 `rdploader`，看看每個檔案是怎麼寫的。

- [RDPLExamplePack.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExamplePack.zip) 涵蓋大部分功能：方塊、物品、生態域、一個維度、一個世界範本，以及所有世界生成形狀。
- [RDPLExampleOrePackVoid.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExampleOrePackVoid.zip) 將主世界變成一片空無一物的虛空，世界生成的內容懸浮在半空中，每個高度帶各有一種形狀，方便單獨觀察每一種。
- [RDPLExampleVeinShapes.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExampleVeinShapes.zip) 在一般的主世界中放入三種礦脈，每種對應一種礦脈樣式（單純、條帶狀與管狀），各有富礦、普通與貧礦三個等級，並在其上方的地表放置幾個標記方塊，供你據此探勘。
- [RDPLExampleVeinShapesVoid.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExampleVeinShapesVoid.zip) 將同樣的三種礦脈樣式懸浮在空無一物的虛空中，讓每種形狀都能完整看清。
- [RDPLExampleDeepWorld.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExampleDeepWorld.zip) 將主世界變成 rubic 世界，在原版世界之下生成 256 格方塊的世界、之上生成 128 格：包括深層石頭混合、現代雜訊洞穴、峽谷、條帶狀礦脈、三個可向下探索的洞穴區域，以及由同一套雜訊切割而成、懸在頭頂的浮空島。
- [RDPLExampleContainers.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExampleContainers.zip) 新增附有物品欄的方塊與隨身物品，格數從三格到允許的最大值各種尺寸齊備，並附有戰利品表、以原版材質圖染色而成的箱子模型、全部以像素圖繪製的材質，以及兩個可在 Baubles 中配戴的小袋。
- [RDPLExampleMegaCity32.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExampleMegaCity32.zip) 產生一個超平坦世界，其中有一座刻意打造得極其龐大的村莊，擴展到一千個地塊並固定在原點；街道裝飾成混凝土道路、人行道、虛線中線與路燈，街道下方有下水道，更下方是兩條附車站的地鐵線，另有一條穿過城鎮的鐵路，建築則由四種尺寸、三種外觀的結構地圖組合而成，而不是原版房屋。
- [RDPLExampleMegaCity64.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExampleMegaCity64.zip) 是同一座城市，建在一個頂部高度為 512、雲層抬升到 384 的 rubic 世界上，因此高塔比街道高出 256 格，而且每個街區會隨機取 16、32 或 64 的方塊深度，讓粗網格與細網格混合在一起。這座城市沒有邊界：世界中的每個街區都是一座獨立的城鎮，無論走到哪裡，街道都會一路延伸下去。
- [RDPLExampleCityCustomMap.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExampleCityCustomMap.zip) 以一張城市地圖來繪製同一座城市，而不是隨機生成：一張每格 48 個方塊的字元網格，搭配調色盤指明街道、廣場、小巷與依權重挑選的建築，因此街區配置由手工排定。
- [MCTKamikazeDemo.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/MCTKamikazeDemo.zip) 讓四個陣營在永夜籠罩的基岩競技場中互相對抗：每一方都是真正的原版計分板隊伍，其生物在生成時加入；每擊殺一隻其他陣營的生物，本方就得分；每回合兩分鐘，結束時顯示結算畫面，三個回合構成一場比賽。
- [RDPLExampleRaid.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExampleRaid.zip) 將一個平坦世界布置在一座村莊周圍，村莊的水井是一座鐘亭，玩家加入時會獲得不祥之兆：共五波敵人，包括原版的災厄村民、一名女巫，以及資源包自帶的掠奪者、突襲隊長、擲斧者與劫毀獸；不祥之兆與村莊英雄是資源包自帶的效果，並配有像素圖圖示，另有一種能讓不祥之兆重新出現的飲品，以及結束突襲的函數。
- [RDPLExampleGalacticraft.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExampleGalacticraft.zip) 需要 Galacticraft，會在星圖上加入一個自己的星系，其中有一顆搭乘二級火箭即可抵達的行星，擁有自己的天空、重力、晝長、天氣與大氣；還有一顆只能觀賞、無法降落的行星，並且在搭配 GalaxySpace 時，於天倉五周圍多出一顆冰凍行星。
- [RDPLExampleGameHall.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExampleGameHall.zip) 將一個平坦世界變成遊戲大廳：資源包自帶的加權骰子、一副會自動重新洗牌的生物牌，以及一副在洗牌前一直為空的命運牌、一個右鍵即可擲出 2d6 的骰盅、與莊家輪流擲骰、平手時以抽牌決勝的骰子對決，以及以生物作棋子、與電腦對弈的西洋棋和跳棋。
- [RDPLExampleColony.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExampleColony.zip) 會在關閉介紹後自動建起一座工作場地，讓村民工人承擔每一種工作訂單：作業範圍隨鎬子提升的礦工、把砍下的木頭留在身上的伐木工、始終保持固定小麥庫存的農夫，以及搬運鵝卵石的搬運工；每個訂單都可透過告示牌、工具、雇用或庫存箱來開啟。
- [RDPLExampleScripts.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExampleScripts.zip) 在一座小神龕上展示了每一種腳本寫法：六個事件的事件項目，各自帶有內嵌腳本與檔案腳本；每一種過濾器；`every`；會被腳本取消的事件；兩件使用時執行腳本的物品；以及 `rdpl` 所能觸及的大部分內容，從儲存的資料與階段，到分數、卡片和一座結構。
---

## 目錄

**開始使用**
- [它是什麼](01-getting-started.md#它是什麼)
- [檔案放在哪裡](01-getting-started.md#檔案放在哪裡)
- [如何閱讀表格](01-getting-started.md#如何閱讀表格)
- [唯一的規則](01-getting-started.md#唯一的規則)
- [整理資源包](01-getting-started.md#整理資源包)
  - [帶括號的資料夾](01-getting-started.md#帶括號的資料夾)
- [資源包：誰優先](01-getting-started.md#資源包誰優先)
  - [資源包清單](01-getting-started.md#資源包清單)

**資源包如何運作**
- [定義如何運作](02-how-packs-work.md#定義如何運作)
- [可以覆寫的內容](02-how-packs-work.md#可以覆寫的內容)
- [伺服端資源包](02-how-packs-work.md#伺服端資源包)
- [登錄表重新命名](02-how-packs-work.md#登錄表重新命名)
- [模組 API](02-how-packs-work.md#模組-api)
- [為 1.20.1、1.21.1 和 26.x 編寫的資源包](02-how-packs-work.md#為-12011211-和-26x-編寫的資源包)

**方塊與物品**
- [方塊](03-blocks-and-items-1.md#方塊)
- [高大植物](03-blocks-and-items-1.md#高大植物)
- [容器](03-blocks-and-items-1.md#容器)
- [鐘](03-blocks-and-items-1.md#鐘)
- [傳送通道](03-blocks-and-items-1.md#傳送通道)
- [模型、方塊狀態與材質](03-blocks-and-items-1.md#模型方塊狀態與材質)
- [依類型區分的方塊狀態](03-blocks-and-items-1.md#依類型區分的方塊狀態)
- [讓原版正確對待你的方塊](03-blocks-and-items-1.md#讓原版正確對待你的方塊)
- [物品](03-blocks-and-items-2.md#物品)
  - [衍生物品](03-blocks-and-items-2.md#衍生物品)
- [煙火](03-blocks-and-items-2.md#煙火)
- [流體](03-blocks-and-items-2.md#流體)
- [材料、分頁、音效、礦物辭典](03-blocks-and-items-2.md#材料分頁音效礦物辭典)
- [屬性覆寫](03-blocks-and-items-2.md#屬性覆寫)
- [硬度群組](03-blocks-and-items-2.md#硬度群組)
- [草種子](03-blocks-and-items-2.md#草種子)

**合成、戰利品與交易**
- [停用的方塊與物品](04-crafting-loot-and-trade.md#停用的方塊與物品)
- [物品鎖](04-crafting-loot-and-trade.md#物品鎖)
- [物品重量](04-crafting-loot-and-trade.md#物品重量)
- [熔爐配方與燃料](04-crafting-loot-and-trade.md#熔爐配方與燃料)
- [配方移除](04-crafting-loot-and-trade.md#配方移除)
- [配方替換](04-crafting-loot-and-trade.md#配方替換)
- [機器配方](04-crafting-loot-and-trade.md#機器配方)
- [配方鎖](04-crafting-loot-and-trade.md#配方鎖)
- [合成規則](04-crafting-loot-and-trade.md#合成規則)
- [生成器](04-crafting-loot-and-trade.md#生成器)
- [工具提示](04-crafting-loot-and-trade.md#工具提示)
- [語言閘門](04-crafting-loot-and-trade.md#語言閘門)
- [藥水、藥水類型與釀造](04-crafting-loot-and-trade.md#藥水藥水類型與釀造)
- [附魔](04-crafting-loot-and-trade.md#附魔)
- [鐵砧操作](04-crafting-loot-and-trade.md#鐵砧操作)
- [詞綴與插槽](04-crafting-loot-and-trade.md#詞綴與插槽)
- [附魔台](04-crafting-loot-and-trade.md#附魔台)
- [睡眠](04-crafting-loot-and-trade.md#睡眠)
- [方塊掉落物](04-crafting-loot-and-trade.md#方塊掉落物)
- [繁殖食物](04-crafting-loot-and-trade.md#繁殖食物)
- [右鍵收穫](04-crafting-loot-and-trade.md#右鍵收穫)
- [礦脈連鎖挖掘](04-crafting-loot-and-trade.md#礦脈連鎖挖掘)
- [下落方塊柱](04-crafting-loot-and-trade.md#下落方塊柱)
- [樹葉消失](04-crafting-loot-and-trade.md#樹葉消失)
- [樹木生長規則](04-crafting-loot-and-trade.md#樹木生長規則)
- [花朵擴散](04-crafting-loot-and-trade.md#花朵擴散)
- [搬運](04-crafting-loot-and-trade.md#搬運)
- [成對的門](04-crafting-loot-and-trade.md#成對的門)
- [發射器行為](04-crafting-loot-and-trade.md#發射器行為)
- [活塞轉換](04-crafting-loot-and-trade.md#活塞轉換)
- [世界中的物品轉換](04-crafting-loot-and-trade.md#世界中的物品轉換)
- [爆炸轉換](04-crafting-loot-and-trade.md#爆炸轉換)
- [戰利品注入](04-crafting-loot-and-trade.md#戰利品注入)
- [戰利品移除](04-crafting-loot-and-trade.md#戰利品移除)
- [現代戰利品表名稱](04-crafting-loot-and-trade.md#現代戰利品表名稱)
- [生物掉落](04-crafting-loot-and-trade.md#生物掉落)
- [玩家戰利品](04-crafting-loot-and-trade.md#玩家戰利品)
- [靈魂綁定物品](04-crafting-loot-and-trade.md#靈魂綁定物品)
- [飲食多樣性](04-crafting-loot-and-trade.md#飲食多樣性)
- [村民與交易](04-crafting-loot-and-trade.md#村民與交易)

**生物與危險**
- [實體變體](05-creatures-and-hazards-1.md#實體變體)
- [更改既有的生物](05-creatures-and-hazards-1.md#更改既有的生物)
- [實體類型](05-creatures-and-hazards-1.md#實體類型)
- [生物等級](05-creatures-and-hazards-1.md#生物等級)
- [最大生命值獎勵](05-creatures-and-hazards-1.md#最大生命值獎勵)
- [工作訂單](05-creatures-and-hazards-2.md#工作訂單)
- [曝露設定](05-creatures-and-hazards-2.md#曝露設定)

**世界**
- [世界範本](06-the-world-1.md#世界範本)
- [遊戲規則](06-the-world-1.md#遊戲規則)
- [生態域](06-the-world-1.md#生態域)
- [維度](06-the-world-1.md#維度)
- [Galacticraft 天體](06-the-world-1.md#galacticraft-天體)
- [傳送門與閘門](06-the-world-2.md#傳送門與閘門)
- [Rubic 世界](06-the-world-2.md#rubic-世界)
- [深層世界](06-the-world-2.md#深層世界)
- [洞穴區域](06-the-world-2.md#洞穴區域)

**生成世界**
- [世界生成項目](07-generating-the-world.md#世界生成項目)
- [形狀](07-generating-the-world.md#形狀)
- [擴散](07-generating-the-world.md#擴散)
- [結構地圖](07-generating-the-world.md#結構地圖)
- [重生結構](07-generating-the-world.md#重生結構)
- [程序化地城](07-generating-the-world.md#程序化地城)
- [村莊地塊](07-generating-the-world.md#村莊地塊)
- [城市配置地圖](07-generating-the-world.md#城市配置地圖)
- [連綿城市](07-generating-the-world.md#連綿城市)
- [回溯生成](07-generating-the-world.md#回溯生成)
- [預先生成](07-generating-the-world.md#預先生成)

**遊戲模式**
- [世界介紹](08-game-modes.md#世界介紹)
- [隊伍](08-game-modes.md#隊伍)
- [計分](08-game-modes.md#計分)
- [突襲](08-game-modes.md#突襲)
- [卡片](08-game-modes.md#卡片)
- [對話](08-game-modes.md#對話)
- [骰子與牌組](08-game-modes.md#骰子與牌組)
- [桌上遊戲](08-game-modes.md#桌上遊戲)

**控制**
- [腳本](09-control-1.md#腳本)
- [控制層](09-control-1.md#控制層)
- [各群組的作用](09-control-2.md#各群組的作用)

**其他模組**
- [Universal Tweaks](10-other-mods.md#universal-tweaks)
- [Mo' Villages](10-other-mods.md#mo-villages)
- [CoFH World](10-other-mods.md#cofh-world)
- [Lost Cities](10-other-mods.md#lost-cities)
- [Blast Plaster 整合](10-other-mods.md#blast-plaster-整合)
- [Tinkers' Construct 材料](10-other-mods.md#tinkers-construct-材料)
- [Mekanism 注入類型](10-other-mods.md#mekanism-注入類型)
- [墓碑模組](10-other-mods.md#墓碑模組)
- [配方檢視檔](10-other-mods.md#配方檢視檔)

**參考資料**
- [值清單](11-reference.md#值清單)
- [按鍵綁定、HUD 與用戶端事件的鍵](11-reference.md#按鍵綁定hud-與用戶端事件的鍵)
- [配方橋接](11-reference.md#配方橋接)
- [資料夾清單](11-reference.md#資料夾清單)
- [指令](11-reference.md#指令)
- [須知](11-reference.md#須知)
- [遇到問題時](11-reference.md#遇到問題時)
- [額外功能：原版調整](11-reference.md#額外功能原版調整)
- [額外功能：修正 JEI 外掛程式衝突](11-reference.md#額外功能修正-jei-外掛程式衝突)
- [額外功能：減少啟動錯誤](11-reference.md#額外功能減少啟動錯誤)

---

[目錄](../../HOWTO.md#繁體中文) · [下一頁 →](01-getting-started.md)
